/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.EntityGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.BlockPosUtil;
import org.rusherhack.client.BlockPosUtil2;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.accessors.world.IMixinClientLevel;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.ACTIVEMACROMode;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.Mode25_2;
import org.rusherhack.client.impl.SEQUENTIALVANILLAMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventDirectionBlockPos;
import org.rusherhack.client.impl.events.game.StringBufferUtil3;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoSurround
extends ToggleableModule {
    private final EnumSetting<ACTIVEMACROMode> enumSetting;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private Vec3 Vec3;
    private final BooleanSetting booleanSetting_2;
    private int intValue;
    private final BooleanSetting booleanSetting_3;
    private int intValue_1;
    private final BooleanSetting booleanSetting_4;
    private BlockHitResult BlockHitResult;
    private final NumberSetting<Float> numberSetting;
    private final NumberSetting<Integer> numberSetting_1;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final Timer timer;
    private final BooleanSetting booleanSetting_7;
    private final Timer timer_1;
    private final BooleanSetting booleanSetting_8;
    private final BooleanSetting booleanSetting_9;
    private BlockPos BlockPos;
    private final BooleanSetting booleanSetting_10;
    private final NumberSetting<Integer> numberSetting_2;
    private SortedSet<BlockPos> sortedSet;
    public static AutoSurround autoSurround;
    private final BooleanSetting booleanSetting_11;
    private final NumberSetting<Float> numberSetting_3;
    private final BooleanSetting booleanSetting_12;
    private final BooleanSetting booleanSetting_13;
    private final BooleanSetting booleanSetting_14;
    private final EnumSetting<SEQUENTIALVANILLAMode> enumSetting_1;
    private final BooleanSetting booleanSetting_15;
    private final EnumSetting<Mode25_2> enumSetting_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_666;
    private static /* synthetic */ CallSite siteCS_667;
    private static /* synthetic */ CallSite siteCS_668;
    private static /* synthetic */ CallSite siteCS_670;
    private static /* synthetic */ CallSite siteCS_671;
    private static /* synthetic */ CallSite siteCS_672;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(priority=-4)
    private void setEventUpdate(EventUpdate var1_2) {
        block100: {
            block99: {
                block98: {
                    block97: {
                        block70: {
                            block72: {
                                block94: {
                                    block93: {
                                        block89: {
                                            block90: {
                                                block92: {
                                                    block91: {
                                                        block85: {
                                                            block86: {
                                                                block88: {
                                                                    block87: {
                                                                        block84: {
                                                                            block81: {
                                                                                block82: {
                                                                                    block83: {
                                                                                        block80: {
                                                                                            block76: {
                                                                                                block79: {
                                                                                                    block77: {
                                                                                                        block78: {
                                                                                                            block75: {
                                                                                                                block74: {
                                                                                                                    block73: {
                                                                                                                        var2_3 = AutoSurround.longValue ^ 127445968774202L;
                                                                                                                        var4_4 = AutoTotem.getIntArray_18();
                                                                                                                        v0 = this;
                                                                                                                        this = var1_2;
                                                                                                                        var1_2 = v0;
                                                                                                                        v1 = ((Boolean)var1_2.booleanSetting.getValue()).booleanValue();
                                                                                                                        if (var4_4 != null) break block73;
                                                                                                                        if (v1 == 0) break block74;
                                                                                                                        v2 = Globals.Minecraft;
                                                                                                                        if (var4_4 != null) break block75;
                                                                                                                        var13_5 = v2;
                                                                                                                        var16_6 = var13_5.player;
                                                                                                                        cfr_temp_0 = (double)((LivingEntity)var16_6).method_6032() - 0.0;
                                                                                                                        v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                                                                                    }
                                                                                                                    if (v1 <= 0) {
                                                                                                                        var1_2.toggle();
                                                                                                                        return;
                                                                                                                    }
                                                                                                                }
                                                                                                                v2 = Globals.Minecraft;
                                                                                                            }
                                                                                                            var94_7 = v2;
                                                                                                            this = ((IMixinClientLevel)var94_7.level).invokeGetBlockStatePredictionHandler();
                                                                                                            var1_2.intValue = this.method_41937().method_41942();
                                                                                                            this.close();
                                                                                                            v3 /* !! */  = var1_2.enumSetting.getValue();
                                                                                                            v4 = ACTIVEMACROMode.ACTIVE;
                                                                                                            if (var4_4 != null) break block76;
                                                                                                            if (v3 /* !! */  != v4) break block77;
                                                                                                            v5 = PlayerUtils.getInput().hasHorizontalInput();
                                                                                                            if (var4_4 != null) break block78;
                                                                                                            if (v5) {
                                                                                                                var1_2.timer.reset();
                                                                                                            }
                                                                                                            v3 /* !! */  = var1_2;
                                                                                                            if (var4_4 != null) break block79;
                                                                                                            v5 = v3 /* !! */ .timer.ticksPassed((Integer)v3 /* !! */ .numberSetting_2.getValue());
                                                                                                        }
                                                                                                        if (!v5) {
                                                                                                            var1_2.sortedSet.clear();
                                                                                                            return;
                                                                                                        }
                                                                                                    }
                                                                                                    v6 = var1_2;
                                                                                                    if (var4_4 != null) break block80;
                                                                                                    v3 /* !! */  = v6.enumSetting.getValue();
                                                                                                }
                                                                                                v4 = ACTIVEMACROMode.UNTIL_MOVE;
                                                                                            }
                                                                                            if (v3 /* !! */  != v4) break block81;
                                                                                            v6 = var1_2;
                                                                                        }
                                                                                        if (var4_4 != null) break block82;
                                                                                        if ((double)Vec3Util.calcFloat(v6.Vec3) > 0.9) break block83;
                                                                                        var19_8 = Globals.Minecraft;
                                                                                        var22_9 = var19_8.player;
                                                                                        cfr_temp_1 = ((Entity)var22_9).method_18798().y - 0.0;
                                                                                        v7 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                                                        if (var4_4 != null) break block84;
                                                                                        if (v7 <= 0) break block81;
                                                                                    }
                                                                                    v6 = var1_2;
                                                                                }
                                                                                v6.toggle();
                                                                                return;
                                                                            }
                                                                            var27_10 = 3 & 5;
                                                                            var26_11 = var27_10;
                                                                            var25_12 = net.minecraft.world.item.Items.OBSIDIAN;
                                                                            v7 = InventoryUtils.findItem(var25_12, var26_11, var27_10);
                                                                        }
                                                                        v8 = var0_1 = v7;
                                                                        if (var4_4 != null) break block85;
                                                                        3477427746897536871L ^ var2_3;
                                                                        if (v8 >= 36) break block86;
                                                                        v9 = var1_2;
                                                                        if (var4_4 != null) break block87;
                                                                        if (v9.enumSetting.getValue() != ACTIVEMACROMode.MACRO) break block88;
                                                                        v10 = var1_2;
                                                                        v9 = v10;
                                                                        7219313209889655961L ^ var2_3;
                                                                        v10.sendNotification(NotificationType.ERROR, "You have no obsidian in your hotbar!");
                                                                    }
                                                                    v9.toggle();
                                                                }
                                                                return;
                                                            }
                                                            v8 = (int)((Boolean)var1_2.booleanSetting_2.getValue()).booleanValue();
                                                        }
                                                        if (var4_4 != null) break block89;
                                                        if (v8 != 0) break block90;
                                                        v8 = var0_1;
                                                        if (var4_4 != null) break block89;
                                                        7494698218716564200L ^ var2_3;
                                                        if (v8 == InventoryUtils.getSelectedHotbarSlot() + 36) break block90;
                                                        v8 = var0_1;
                                                        if (var4_4 != null) break block89;
                                                        7398068596626436542L ^ var2_3;
                                                        if (v8 == 45) break block90;
                                                        v11 = var1_2;
                                                        if (var4_4 != null) break block91;
                                                        if (v11.enumSetting.getValue() != ACTIVEMACROMode.MACRO) break block92;
                                                        v12 = var1_2;
                                                        v11 = v12;
                                                        7565679842000778278L ^ var2_3;
                                                        v12.sendNotification(NotificationType.ERROR, "You are not holding obsidian!");
                                                    }
                                                    v11.toggle();
                                                }
                                                return;
                                            }
                                            var1_2.sortedSet = super.getSortedSet();
                                            var1_2.BlockPos = null;
                                            var1_2.BlockHitResult = null;
                                            v8 = (int)AutoTotem.autoTotem.isEnabled_1070();
                                        }
                                        if (var4_4 == null) {
                                            if (v8 != 0) {
                                                return;
                                            }
                                            v8 = (int)super.isEnabled_1268();
                                        }
                                        if (var4_4 != null) break block93;
                                        if (v8 != 0) {
                                            super.doVoid_630();
                                            return;
                                        }
                                        v13 = var1_2;
                                        if (var4_4 != null) break block94;
                                        v8 = (int)((Boolean)v13.booleanSetting_6.getValue()).booleanValue();
                                    }
                                    if (v8 != 0) {
                                        v13 = var1_2;
                                        if (var4_4 == null) {
                                            if (super.isEnabled_1280()) {
                                                var30_13 = Globals.Minecraft;
                                                var33_14 = var30_13.player;
                                                var5_15 = (double)((Entity)var33_14).method_31477() + 0.5;
                                                var36_17 = Globals.Minecraft;
                                                var39_18 = var36_17.player;
                                                var7_19 = (double)((Entity)var39_18).method_31479() + 0.5;
                                                var42_21 = Globals.Minecraft;
                                                var45_22 = var42_21.player;
                                                var9_23 = ((Entity)var45_22).method_23317() - var5_15;
                                                var48_25 = Globals.Minecraft;
                                                var51_26 = var48_25.player;
                                                var11_27 = ((Entity)var51_26).method_23321() - var7_19;
                                                v14 = var9_23;
                                                while (true) {
                                                    if (!(Math.abs(v14) >= 0.2)) {
                                                        v15 = Math.abs(var11_27);
                                                        v16 = 0.2;
                                                        if (var4_4 == null && var4_4 == null) {
                                                            if (!(v15 >= v16)) ** break;
                                                        }
                                                    } else {
                                                        var54_40 = Globals.Minecraft;
                                                        var57_41 = Globals.Minecraft;
                                                        var60_42 = var57_41.player;
                                                        var63_43 = Globals.Minecraft;
                                                        var66_29 = var63_43.player;
                                                        var69_30 = Globals.Minecraft;
                                                        var72_31 = var69_30.player;
                                                        var80_35 = ((Entity)var72_31).method_23321() + MathUtils.clamp(-var11_27, -0.1, 0.1);
                                                        var78_34 = ((Entity)var66_29).method_23318();
                                                        var76_33 = ((Entity)var60_42).method_23317() + MathUtils.clamp(-var9_23, -0.1, 0.1);
                                                        var75_32 = var54_40.player;
                                                        ((Entity)var75_32).method_5814(var76_33, var78_34, var80_35);
                                                        var84_36 = Globals.Minecraft;
                                                        var87_37 = var84_36.player;
                                                        var9_23 = ((Entity)var87_37).method_23317() - var5_15;
                                                        var90_38 = Globals.Minecraft;
                                                        var93_39 = var90_38.player;
                                                        v15 = ((Entity)var93_39).method_23321();
                                                        v16 = var7_19;
                                                    }
                                                    var11_27 = v15 - v16;
                                                    v14 = var9_23;
                                                }
                                            } else {
                                                ** GOTO lbl-1000
                                            }
                                        }
                                    } else lbl-1000:
                                    // 4 sources

                                    {
                                        v13 = var1_2;
                                    }
                                }
                                v17 = var5_16 = v13.sortedSet.iterator();
                                while (v17.hasNext()) {
                                    block96: {
                                        block95: {
                                            block71: {
                                                var6_44 = (BlockPos)var5_16.next();
                                                v18 /* !! */  = super.calcclass_3965_3(var6_44);
                                                if (var4_4 != null) break block70;
                                                if (v18 /* !! */  == null && !BlockPosUtil.calcBool_178(var6_44)) {
                                                    var8_45 = Direction.values();
                                                    var9_24 = var8_45.length;
                                                    v19 = 3 ^ 3;
                                                    while (v19 < var9_24) {
                                                        var11_28 = var8_45[var10_46];
                                                        var12_47 = var6_44.method_10093(var11_28);
                                                        if (var4_4 == null) {
                                                            v20 = super.calcclass_3965_3(var12_47);
                                                            if (var4_4 != null) break block71;
                                                            if (v20 != null) {
                                                                v20 = var7_20;
                                                                break block71;
                                                            }
                                                        }
                                                        v19 = ++var10_46;
                                                    }
                                                }
                                                v20 = var7_20;
                                            }
                                            if (v20 == null) {
                                                v17 = var5_16;
                                                continue;
                                            }
                                            v21 = var1_2;
                                            v21.BlockPos = var6_44;
                                            v21.BlockHitResult = var7_20;
                                            v22 = (Boolean)var1_2.booleanSetting_7.getValue();
                                            if (var4_4 != null) break block95;
                                            if (!v22) {
                                                v23 = var1_2;
                                                break block72;
                                            }
                                            v24 = var1_2;
                                            if (var4_4 != null) break block96;
                                            v22 = (Boolean)v24.booleanSetting_3.getValue();
                                        }
                                        if (v22) {
                                            v25 = var1_2;
                                            super.doclass_3965_1(v25.BlockHitResult, var0_1);
                                        }
                                        v24 = var1_2;
                                    }
                                    super.doclass_3965(v24.BlockHitResult, var0_1);
                                    v17 = var5_16;
                                }
                                v23 = var1_2;
                            }
                            v18 /* !! */  = v23.BlockHitResult;
                        }
                        if (var4_4 == null) {
                            if (v18 /* !! */  == null) {
                                v26 = var1_2;
                                if (var4_4 == null) {
                                    if (v26.enumSetting.getValue() == ACTIVEMACROMode.MACRO) {
                                        var1_2.toggle();
                                    }
                                    v26 = var1_2;
                                }
                                super.doVoid_630();
                                return;
                            }
                            v18 /* !! */  = var1_2.booleanSetting_7.getValue();
                        }
                        v27 = (Boolean)v18 /* !! */ ;
                        if (var4_4 != null) break block97;
                        if (v27) {
                            return;
                        }
                        v28 = (Boolean)var1_2.booleanSetting_3.getValue();
                        if (var4_4 != null) break block98;
                        v27 = v28;
                    }
                    if (v27) {
                        v29 = var1_2;
                        super.doclass_3965_1(v29.BlockHitResult, var0_1);
                    }
                    v30 = var1_2;
                    if (var4_4 != null) break block99;
                    v28 = v30.enumSetting_1.getValue();
                }
                if (v28 != SEQUENTIALVANILLAMode.VANILLA) break block100;
                v30 = var1_2;
            }
            super.doclass_3965(v30.BlockHitResult, var0_1);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean isEnabled_1268() {
        long l = longValue ^ 0x20F2CB4B44B0L;
        AutoSurround autoSurround = iterator;
        Iterator iterator = autoSurround.sortedSet.iterator();
        int[] nArray = AutoTotem.getIntArray_18();
        block0: while (true) {
            Iterator iterator2 = iterator;
            while (true) {
                boolean bl = iterator2.hasNext();
                do {
                    if (!bl) return true;
                    BlockPos class_23382 = (BlockPos)iterator.next();
                    boolean bl2 = BlockPosUtil.calcBool_178(class_23382);
                    if (nArray != null) return bl2;
                    if (bl2) continue block0;
                    bl = BlockPosUtil.calcBool_176(class_23382);
                } while (nArray != null);
                if (nArray != null) boolean bl3;
                return bl3;
                if (bl) return false;
                iterator2 = iterator;
            }
            break;
        }
    }

    private void setclass_2338(BlockPos class_23382) {
        AutoSurround autoSurround;
        int n;
        block14: {
            Object object;
            AutoSurround autoSurround2;
            block13: {
                BlockHitResult class_39652;
                AutoSurround autoSurround3;
                int[] nArray;
                block10: {
                    block11: {
                        block9: {
                            int n2;
                            int n3;
                            block12: {
                                int n4;
                                long l;
                                block8: {
                                    l = longValue ^ 0x418251C53C38L;
                                    nArray = AutoTotem.getIntArray_18();
                                    autoSurround2 = this;
                                    boolean bl = 3 >> 1;
                                    boolean bl2 = bl;
                                    Item class_17922 = net.minecraft.world.item.Items.OBSIDIAN;
                                    n4 = n = InventoryUtils.findItem(class_17922, bl2, bl);
                                    if (nArray != null) break block8;
                                    long cfr_ignored_0 = 0x6802B639432DD2EAL ^ l;
                                    if (n4 < 36) break block9;
                                    autoSurround3 = autoSurround2;
                                    if (nArray != null) break block10;
                                    n4 = ((Boolean)autoSurround3.booleanSetting_2.getValue()).booleanValue() ? 1 : 0;
                                }
                                if (n4 != 0) break block11;
                                n3 = n;
                                long cfr_ignored_1 = 0x6802B639432DD2EAL ^ l;
                                n2 = InventoryUtils.getSelectedHotbarSlot() + 36;
                                if (nArray != null) break block12;
                                if (n3 == n2) break block11;
                                n3 = n;
                                long cfr_ignored_2 = 0x1520B170AD83DE59L ^ l;
                                n2 = 45;
                            }
                            if (n3 == n2) break block11;
                        }
                        return;
                    }
                    autoSurround3 = autoSurround2;
                }
                object = class_39652 = autoSurround3.calcclass_3965_3(class_23382);
                if (nArray != null) break block13;
                if (object == null) {
                    return;
                }
                autoSurround = autoSurround2;
                AutoSurround autoSurround4 = autoSurround2;
                autoSurround4.BlockPos = class_23382;
                autoSurround4.BlockHitResult = class_39652;
                if (nArray != null) break block14;
                object = autoSurround.booleanSetting_3.getValue();
            }
            if (((Boolean)object).booleanValue()) {
                AutoSurround autoSurround5 = autoSurround2;
                autoSurround5.doclass_3965_1(autoSurround5.BlockHitResult, n);
            }
            autoSurround = autoSurround2;
        }
        autoSurround.doclass_3965(autoSurround.BlockHitResult, n);
    }

    /*
     * Exception decompiling
     */
    private SortedSet<BlockPos> getSortedSet() {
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

    private static /* synthetic */ double lambda$getSurroundPositions$10(Player class_16572, BlockPos class_23382) {
        long l = longValue ^ 0x3FB5AC25D8C2L;
        Player class_16573 = class_16572;
        class_16572 = class_23382;
        class_23382 = class_16573;
        Vec3 VanillaChestLoot = net.minecraft.world.phys.Vec3.method_24953((Vec3i)class_16572);
        BlockPos class_23383 = class_23382;
        return ((Entity)class_23383).method_5707(VanillaChestLoot);
    }

    public boolean isEnabled_1271() {
        long l = longValue ^ 0x7209E890FD3CL;
        int[] nArray = AutoTotem.getIntArray_18();
        boolean bl = this.isToggled();
        if (nArray == null) {
            if (bl && this.BlockPos != null) {
                return (3 & 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public void onDisable() {
        block3: {
            int n;
            block5: {
                int[] nArray;
                block4: {
                    Object object;
                    block2: {
                        long l = longValue ^ 0x25D08F33986EL;
                        nArray = AutoTotem.getIntArray_18();
                        Minecraft class_3102 = Globals.Minecraft;
                        object = class_3102.player;
                        if (nArray != null) break block2;
                        if (object == null) break block3;
                        object = this.booleanSetting_10.getValue();
                    }
                    n = ((Boolean)object).booleanValue();
                    if (nArray != null) break block4;
                    if (n == 0) break block3;
                    n = this.intValue_1;
                }
                if (nArray != null) break block5;
                if (n == -1) break block3;
                n = this.intValue_1;
            }
            InventoryUtils.setHotbarSlot(n);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_79(BlockPos var1_1, boolean var2_2) {
        var3_3 = AutoSurround.longValue ^ 57285537106791L;
        var6_4 = this;
        var1_1 = Shapes.method_1077().method_1096((double)var1_1.method_10263(), (double)var1_1.method_10264(), (double)var1_1.method_10260());
        var5_5 = AutoTotem.getIntArray_18();
        var32_6 = Globals.Minecraft;
        var37_7 = var1_1.method_1107();
        var36_8 = null;
        var35_9 = var32_6.level;
        var7_10 = ((EntityGetter)var35_9).method_8335((Entity)var36_8, var37_7).iterator();
        block0: while (true) {
            v0 = var7_10;
            block1: while (true) {
                v1 = v0.hasNext();
                do {
                    block12: {
                        if (v1 == 0) return true;
                        this = (Entity)var7_10.next();
                        v2 = this instanceof EndCrystal;
                        if (var5_5 != null) return v2;
                        if (var5_5 == null) {
                            if (v2) {
                                v0 = var7_10;
                                continue block1;
                            }
                            var9_12 = this;
                            v2 = ((Entity)var9_12).method_31481();
                        }
                        if (var5_5 == null) {
                            if (v2) continue block0;
                            var12_13 = this;
                            v2 = ((Entity)var12_13).blocksBuilding;
                        }
                        if (var5_5 == null) {
                            if (!v2) {
                                v0 = var7_10;
                                continue block1;
                            }
                            v2 = var2_2;
                        }
                        if (var5_5 != null) break block12;
                        if (!v2) ** GOTO lbl-1000
                        v3 = this;
                        if (var5_5 != null) ** GOTO lbl52
                        var15_14 = Globals.Minecraft;
                        var19_16 = var15_14.player;
                        var18_15 = v3;
                        v2 = ((Entity)var18_15).equals((Object)var19_16);
                    }
                    ** if (!v2) goto lbl-1000
lbl-1000:
                    // 1 sources

                    {
                        var22_17 = this;
                        var25_18 = this;
                        var28_19 = this;
                        var8_11 = ((IMixinEntity)this).getDimensions().method_30231((double)((double)((Entity)var22_17).method_31477() + 0.5), (double)((Entity)var25_18).method_23318(), (double)((double)((Entity)var28_19).method_31479() + 0.5));
                        v4 = var1_1;
                        ** GOTO lbl55
                    }
lbl-1000:
                    // 2 sources

                    {
                        v3 = this;
lbl52:
                        // 2 sources

                        var31_20 = v3;
                        var8_11 = ((Entity)var31_20).method_5829();
                        v4 = var1_1;
                    }
lbl55:
                    // 2 sources

                    if (Shapes.method_1074((VoxelShape)v4, (VoxelShape)Shapes.method_1078((AABB)var8_11), (BooleanOp)BooleanOp.AND)) ** break;
                    continue block0;
                    v1 = 3 ^ 3;
                } while (var5_5 != null);
                break;
            }
            break;
        }
        return (boolean)v1;
    }

    @Subscribe(stage=Stage.POST)
    private void setStringBufferUtil3(StringBufferUtil3 object) {
        block9: {
            Object object2;
            block8: {
                Object object3;
                Object object4;
                int[] nArray;
                block6: {
                    block7: {
                        block5: {
                            boolean bl;
                            block4: {
                                long l = longValue ^ 0x341C55B34E10L;
                                nArray = AutoTotem.getIntArray_18();
                                AutoSurround autoSurround = object4;
                                object4 = object;
                                object = autoSurround;
                                bl = (Boolean)((AutoSurround)object).booleanSetting_7.getValue();
                                if (nArray != null) break block4;
                                if (!bl) break block5;
                                object3 = object4;
                                if (nArray != null) break block6;
                                Object object5 = object3;
                                BlockState class_26802 = ((StringBufferUtil3)object5).getclass_2680();
                                bl = ((BlockBehaviour.class_4971)class_26802).method_26215();
                            }
                            if (bl) break block7;
                        }
                        return;
                    }
                    object3 = object4;
                }
                object4 = ((EventDirectionBlockPos)object3).getclass_2338();
                object2 = object;
                if (nArray != null) break block8;
                if (!((AutoSurround)object2).sortedSet.contains(object4)) break block9;
                object2 = object;
            }
            super.setclass_2338((BlockPos)object4);
        }
    }

    @Subscribe(stage=Stage.POST)
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block18: {
            Object object2;
            block21: {
                Object object3;
                block19: {
                    int[] nArray;
                    block20: {
                        boolean bl;
                        block15: {
                            Object object4;
                            block17: {
                                block16: {
                                    block7: {
                                        Object object5;
                                        block9: {
                                            block8: {
                                                Object object6;
                                                int n;
                                                block12: {
                                                    block13: {
                                                        block11: {
                                                            int n2;
                                                            int n3;
                                                            block14: {
                                                                int n4;
                                                                long l;
                                                                block10: {
                                                                    Object object7;
                                                                    l = longValue ^ 0x6E664C58A911L;
                                                                    nArray = AutoTotem.getIntArray_18();
                                                                    AutoSurround autoSurround = object7;
                                                                    object7 = object;
                                                                    object = autoSurround;
                                                                    bl = (Boolean)((AutoSurround)object).booleanSetting_7.getValue();
                                                                    if (nArray != null) break block7;
                                                                    if (bl) break block8;
                                                                    object5 = object;
                                                                    if (nArray != null) break block9;
                                                                    if (((AutoSurround)object5).enumSetting_1.getValue() != SEQUENTIALVANILLAMode.SEQUENTIAL) break block8;
                                                                    object5 = object;
                                                                    if (nArray != null) break block9;
                                                                    if (((AutoSurround)object5).BlockHitResult == null) break block8;
                                                                    boolean bl2 = 4 ^ 5;
                                                                    boolean bl3 = bl2;
                                                                    Item class_17922 = net.minecraft.world.item.Items.OBSIDIAN;
                                                                    n4 = n = InventoryUtils.findItem(class_17922, bl3, bl2);
                                                                    if (nArray != null) break block10;
                                                                    long cfr_ignored_0 = 0x680299DD5EB047C3L ^ l;
                                                                    if (n4 < 36) break block11;
                                                                    object6 = object;
                                                                    if (nArray != null) break block12;
                                                                    n4 = ((Boolean)((AutoSurround)object6).booleanSetting_2.getValue()).booleanValue() ? 1 : 0;
                                                                }
                                                                if (n4 != 0) break block13;
                                                                n3 = n;
                                                                long cfr_ignored_1 = 0x680299DD5EB047C3L ^ l;
                                                                n2 = InventoryUtils.getSelectedHotbarSlot() + 36;
                                                                if (nArray != null) break block14;
                                                                if (n3 == n2) break block13;
                                                                n3 = n;
                                                                long cfr_ignored_2 = 0x15209E94B01E4B70L ^ l;
                                                                n2 = 45;
                                                            }
                                                            if (n3 == n2) break block13;
                                                        }
                                                        return;
                                                    }
                                                    object6 = object;
                                                }
                                                super.doclass_3965(((AutoSurround)object6).BlockHitResult, n);
                                            }
                                            object5 = object;
                                        }
                                        bl = super.isEnabled_1268();
                                    }
                                    if (nArray != null) break block15;
                                    if (bl) break block16;
                                    object4 = ((AutoSurround)object).BlockPos;
                                    if (nArray != null) break block17;
                                    if (object4 != null) break block18;
                                }
                                object4 = ((AutoSurround)object).booleanSetting_10.getValue();
                            }
                            object3 = (Boolean)object4;
                            if (nArray != null) break block19;
                            bl = (Boolean)object3;
                        }
                        if (!bl) break block20;
                        object3 = object;
                        if (nArray != null) break block19;
                        if (((AutoSurround)object3).intValue_1 != -1) {
                            InventoryUtils.setHotbarSlot(((AutoSurround)object).intValue_1);
                            ((AutoSurround)object).intValue_1 = -1;
                        }
                    }
                    object2 = object;
                    if (nArray != null) break block21;
                    object3 = ((AutoSurround)object2).enumSetting.getValue();
                }
                if (object3 != ACTIVEMACROMode.MACRO) break block18;
                object2 = object;
            }
            ((ToggleableModule)object2).toggle();
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doVoid_630() {
        block35: {
            block36: {
                block34: {
                    block33: {
                        var1_1 = AutoSurround.longValue ^ 100443388139401L;
                        var3_2 = AutoTotem.getIntArray_18();
                        var6_3 = this;
                        v0 = var6_3.enumSetting.getValue();
                        if (var3_2 != null) break block33;
                        if (v0 == ACTIVEMACROMode.MACRO) break block34;
                        v0 = var6_3.enumSetting_2.getValue();
                    }
                    if (var3_2 != null) break block35;
                    if (v0 != Mode25_2.OFF) break block36;
                }
                return;
            }
            v0 = var6_3.enumSetting_2.getValue();
        }
        switch (((Mode25_2)v0).ordinal()) {
            case 1: {
                var14_4 = Globals.Minecraft;
                var18_5 = MobEffects.WEAKNESS;
                var17_6 = var14_4.player;
                var7_7 = ((LivingEntity)var17_6).method_6112(var18_5);
                var21_9 = Globals.Minecraft;
                var25_10 = MobEffects.STRENGTH;
                var24_11 = var21_9.player;
                var5_12 = ((LivingEntity)var24_11).method_6112(var25_10);
                v1 = var7_7;
                if (var3_2 != null) ** GOTO lbl30
                if (v1 == null) ** GOTO lbl44
                v1 = var5_12;
lbl30:
                // 2 sources

                if (var3_2 != null) ** GOTO lbl33
                if (v1 == null) ** GOTO lbl38
                v1 = var7_7;
lbl33:
                // 2 sources

                var28_14 = v1;
                v2 = var28_14.method_5578();
                if (var3_2 != null) ** GOTO lbl42
                var31_15 = var5_12;
                if (v2 < var31_15.method_5578()) ** GOTO lbl44
lbl38:
                // 2 sources

                var34_16 = Globals.Minecraft;
                var37_17 = var34_16.player;
                var40_18 = ((LivingEntity)var37_17).method_6047();
                v2 = (int)ItemUtils.isSword(var40_18);
lbl42:
                // 2 sources

                if (v2 == 0) {
                    return;
                }
lbl44:
                // 4 sources

                this = null;
                block4: for (Entity var8_21 : WorldUtils.getEntities((Predicate<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$doAntiCity$9(net.minecraft.world.entity.Entity ), (Lnet/minecraft/Entity;)Z)())) {
                    var9_23 = (EndCrystal)var8_21;
                    v3 = var6_3;
                    if (var3_2 != null) ** GOTO lbl59
                    v4 = (Boolean)v3.booleanSetting_1.getValue();
                    if (var3_2 != null) ** GOTO lbl92
                    if (v4) ** GOTO lbl58
                    v5 = var6_3.sortedSet;
                    if (var3_2 != null) ** GOTO lbl60
                    var43_30 = var9_23;
                    if (!v5.contains(((Entity)var43_30).method_24515().method_10074())) ** GOTO lbl58
                    v6 = this = var9_23;
                    ** GOTO lbl89
lbl58:
                    // 2 sources

                    v3 = var6_3;
lbl59:
                    // 2 sources

                    v5 = v3.sortedSet;
lbl60:
                    // 2 sources

                    var10_25 = v5.iterator();
                    block5: while (true) {
                        v7 = var10_25.hasNext();
                        block6: while (v7) {
                            var11_27 = AutoSurround.plainSite_670((BlockPos)var10_25.next(), (boolean)(3 ^ 3), 695521466678258984L, var1_1);
                            var12_28 = var11_27.length;
                            while (true) {
                                v8 = 3 >> 2;
                                while (v8 < var12_28) {
                                    var46_31 = var9_23;
                                    v7 = var11_27[var13_29].equals((Object)((Entity)var46_31).method_24515());
                                    if (var3_2 != null) continue block6;
                                    if (var3_2 != null) continue;
                                    if (v7) {
                                        v9 = var9_23;
                                        continue block5;
                                    }
                                    v8 = ++var13_29;
                                }
                                v9 = this;
                                if (v9 == null) continue block5;
                                break;
                            }
                        }
                        continue block4;
                        break;
                    }
                    {
                        if (var3_2 != null) ** continue;
                        if (var3_2 == null) continue block4;
                        break;
                    }
                }
                v6 = this;
lbl89:
                // 2 sources

                if (v6 == null) {
                    return;
                }
                v4 = (Boolean)var6_3.booleanSetting_3.getValue();
lbl92:
                // 2 sources

                if (var3_2 != null) ** GOTO lbl95
                if (!v4) ** GOTO lbl127
                v4 = (Boolean)var6_3.booleanSetting_7.getValue();
lbl95:
                // 2 sources

                if (var3_2 != null) ** GOTO lbl124
                if (!v4) ** GOTO lbl116
                var50_32 = 5 >> 2;
                var49_33 = this;
                var4_19 = RotationUtils.getRotations(BlockHitResultUtil.calcclass_243_4((Entity)var49_33, var50_32));
                var53_34 = Globals.Minecraft;
                var56_35 = var53_34.player;
                var59_36 = Globals.Minecraft;
                var62_37 = var59_36.player;
                var65_38 = Globals.Minecraft;
                var68_39 = var65_38.player;
                var72_40 = new ServerboundMovePlayerPacket.class_2831((float)var4_19[2 & 5], (float)var4_19[2 ^ 3], ((Entity)var62_37).method_24828(), ((Entity)var68_39).horizontalCollision);
                var71_41 = var56_35.connection;
                ((ClientCommonPacketListenerImpl)var71_41).method_52787((Packet)var72_40);
                ** GOTO lbl127
lbl116:
                // 1 sources

                var77_42 = ((Float)var6_3.numberSetting_3.getValue()).floatValue();
                var76_43 = this;
                var75_44 = RusherHackAPI.getRotationManager();
                var75_44.updateRotation((Entity)var76_43, var77_42);
                if (var3_2 != null) ** GOTO lbl136
                var81_45 = this;
                var80_46 = RusherHackAPI.getRotationManager();
                v4 = var80_46.isLookingAt((Entity)var81_45);
lbl124:
                // 2 sources

                if (!v4) {
                    return;
                }
lbl127:
                // 4 sources

                var84_47 = Globals.Minecraft;
                var89_48 = this;
                var88_49 = var84_47.player;
                var87_50 = Globals.Minecraft.gameMode;
                var87_50.method_2918((Player)var88_49, (Entity)var89_48);
                var92_51 = Globals.Minecraft;
                var96_52 = InteractionHand.MAIN_HAND;
                var95_53 = var92_51.player;
                var95_53.method_6104(var96_52);
lbl136:
                // 2 sources

                return;
            }
            case 2: {
                var101_54 = 3 & 5;
                var100_55 = var101_54;
                var99_56 = net.minecraft.world.item.Items.OBSIDIAN;
                v10 = var7_8 = InventoryUtils.findItem(var99_56, var100_55, var101_54);
                if (var3_2 != null) ** GOTO lbl154
                7494742813852088667L ^ var1_1;
                if (v10 < 36) ** GOTO lbl173
                v10 = (int)((Boolean)var6_3.booleanSetting_2.getValue()).booleanValue();
lbl154:
                // 2 sources

                if (var3_2 != null) ** GOTO lbl157
                if (v10 != 0) ** GOTO lbl174
                v10 = var7_8;
lbl157:
                // 2 sources

                7494742813852088667L ^ var1_1;
                v11 = InventoryUtils.getSelectedHotbarSlot() + 36;
                if (var3_2 != null) ** GOTO lbl172
                if (v10 == v11) ** GOTO lbl174
                v10 = var7_8;
                1522405415050982888L ^ var1_1;
                v11 = 45;
lbl172:
                // 2 sources

                if (v10 == v11) ** GOTO lbl174
lbl173:
                // 2 sources

                return;
lbl174:
                // 3 sources

                var5_13 = null;
                block9: for (BlockPos var4_20 : var6_3.sortedSet) {
                    var8_22 = new ArrayList<BlockPos>(Arrays.asList(AutoSurround.plainSite_671(var4_20, 5 >> 3, 695521466678258984L, var1_1)));
                    v12 = (BlockHitResult)var6_3.booleanSetting_1.getValue();
                    do {
                        v13 = (Boolean)v12;
                        if (var3_2 == null && v13) {
                            v13 = var8_22.add(var4_20.method_10084());
                        }
                        for (BlockPos var10_26 : var8_22) {
                            v14 = var6_3.calcclass_3965_3(var10_26);
                            while (v14 != null) {
                                v14 = var5_13;
                                if (var3_2 != null) continue;
                                ** GOTO lbl192
                            }
                        }
                        v14 = var5_13;
lbl192:
                        // 2 sources

                        if (v14 == null) continue block9;
                        v12 = var5_13;
                    } while (var3_2 != null);
                    ** GOTO lbl197
                }
                v12 = var5_13;
lbl197:
                // 2 sources

                if (v12 == null) {
                    return;
                }
                var6_3.doclass_3965(var5_13, var7_8);
            }
        }
    }

    @Override
    public void onEnable() {
        block0: {
            long l = longValue ^ 0xA7C71109D4FL;
            AutoSurround autoSurround = this;
            this.sortedSet.clear();
            this.BlockPos = null;
            autoSurround.BlockHitResult = null;
            autoSurround.intValue_1 = -1;
            Minecraft class_3102 = Globals.Minecraft;
            if (class_3102.player == null) break block0;
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer class_7462 = MonsterRoomFeature.player;
            this.Vec3 = ((Entity)class_7462).method_73189();
        }
    }

    @Subscribe(stage=Stage.POST)
    private void setEventEntityRemove(EventEntity$Remove class_2338Array) {
        int n;
        AutoSurround autoSurround;
        int[] nArray;
        long l;
        block15: {
            AutoSurround autoSurround2;
            block14: {
                BlockPos class_23382;
                AutoSurround autoSurround3;
                block12: {
                    block13: {
                        block11: {
                            Object object;
                            block10: {
                                l = longValue ^ 0x7B412247E420L;
                                nArray = AutoTotem.getIntArray_18();
                                autoSurround = autoSurround3;
                                if (!((Boolean)autoSurround.booleanSetting_7.getValue()).booleanValue()) {
                                    return;
                                }
                                BlockPos[] class_2338Array2 = class_2338Array;
                                autoSurround3 = ((EventEntity)class_2338Array2).getEntity();
                                object = autoSurround3;
                                if (nArray != null) break block10;
                                if (!(object instanceof EndCrystal)) break block11;
                                object = autoSurround3;
                            }
                            class_2338Array = (EndCrystal)object;
                            EndCrystal class_15112 = class_2338Array;
                            class_23382 = ((Entity)class_15112).method_24515();
                            if (nArray != null) break block12;
                            if (!(Vec3Util.calcFloat_5((Vec3i)class_23382) > 3.0f)) break block13;
                        }
                        return;
                    }
                    BlockPos[] class_2338Array3 = class_2338Array;
                    class_23382 = ((Entity)class_2338Array3).method_24515();
                }
                autoSurround3 = class_23382;
                autoSurround2 = autoSurround;
                if (nArray != null) break block14;
                if (!autoSurround2.sortedSet.contains(autoSurround3)) break block15;
                autoSurround2 = autoSurround;
            }
            autoSurround2.setclass_2338((BlockPos)autoSurround3);
            return;
        }
        class_2338Array = AutoSurround.plainSite_672(autoSurround3, (4 ^ 5) != 0, -5039566407193616767L, l);
        int n2 = class_2338Array.length;
        int n3 = n = 5 >> 3;
        while (n3 < n2) {
            BlockPos class_23383 = class_2338Array[n];
            n3 = autoSurround.sortedSet.contains(class_23383) ? 1 : 0;
            if (nArray != null) continue;
            if (n3 != 0) {
                n3 = BlockPosUtil.calcBool_178(class_23383) ? 1 : 0;
                if (nArray != null) continue;
                if (n3 == 0) {
                    autoSurround.setclass_2338(class_23383);
                }
            }
            n3 = ++n;
        }
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x26C9AF97E5CL;
        return this.enumSetting.getDisplayValue();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doclass_3965(BlockHitResult var1_1, int var2_2) {
        block32: {
            block31: {
                block29: {
                    block30: {
                        block28: {
                            block27: {
                                block25: {
                                    block26: {
                                        block21: {
                                            block22: {
                                                block24: {
                                                    block23: {
                                                        var3_3 = AutoSurround.longValue ^ 91563559892859L;
                                                        var5_4 = AutoTotem.getIntArray_18();
                                                        var6_5 = this;
                                                        v0 = ((Boolean)var6_5.booleanSetting_7.getValue()).booleanValue();
                                                        if (var5_4 != null) break block21;
                                                        if (v0 != 0) break block22;
                                                        v0 = (int)RusherHackAPI.getRotationManager().isLookingAt(var1_1);
                                                        if (var5_4 != null) break block23;
                                                        if (v0 == 0) break block24;
                                                        v1 = var6_5;
                                                        v0 = (int)v1.timer_1.ticksPassed((Integer)v1.numberSetting_1.getValue());
                                                    }
                                                    if (var5_4 != null) break block21;
                                                    if (v0 != 0) break block22;
                                                }
                                                return;
                                            }
                                            v0 = var2_2;
                                        }
                                        1522396668365952282L ^ var3_3;
                                        this = v0 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                                        v2 = var6_5;
                                        if (var5_4 != null) break block25;
                                        if (v2.intValue_1 == -1) break block26;
                                        v2 = var6_5;
                                        if (var5_4 != null) break block25;
                                        if (!((Boolean)v2.booleanSetting_12.getValue()).booleanValue()) break block27;
                                    }
                                    v2 = var6_5;
                                }
                                v2.intValue_1 = InventoryUtils.getSelectedHotbarSlot();
                            }
                            v3 /* !! */  = this;
                            if (var5_4 == null) {
                                if (v3 /* !! */  == InteractionHand.MAIN_HAND) {
                                    7494734140183337385L ^ var3_3;
                                    InventoryUtils.setHotbarSlot(var2_2 - 36);
                                }
                                v3 /* !! */  = var6_5.booleanSetting_3.getValue();
                            }
                            v4 = (Boolean)v3 /* !! */ ;
                            if (var5_4 != null) break block28;
                            if (!v4) break block29;
                            v5 = var6_5;
                            if (var5_4 != null) break block30;
                            v4 = (Boolean)v5.booleanSetting_7.getValue();
                        }
                        if (!v4) break block29;
                        v5 = var6_5;
                    }
                    v5.doclass_3965_1(var1_1, var2_2);
                }
                v6 = (Boolean)var6_5.booleanSetting_7.getValue();
                if (var5_4 != null) ** GOTO lbl73
                if (!v6) ** GOTO lbl-1000
                v6 = (Boolean)var6_5.booleanSetting_13.getValue();
                if (var5_4 == null) {
                    ** if (!v6) goto lbl-1000
                }
                ** GOTO lbl78
lbl-1000:
                // 2 sources

                {
                    v6 = true;
lbl73:
                    // 2 sources

                    v7 = var6_5;
                    ** GOTO lbl79
                }
lbl-1000:
                // 1 sources

                {
                    v6 = false;
lbl78:
                    // 2 sources

                    v7 = var6_5;
                }
lbl79:
                // 2 sources

                var11_6 = v7.intValue;
                var10_7 = v6;
                var9_8 = 3 >> 1;
                var8_9 = this;
                var7_10 = var1_1;
                HolderUtil.calcBool_168(var7_10, (InteractionHand)var8_9, var9_8, var10_7, var11_6);
                var6_5.timer_1.reset();
                v8 = ((Boolean)var6_5.booleanSetting_12.getValue()).booleanValue();
                if (var5_4 != null) break block31;
                if (v8 == 0) break block32;
                v8 = -1;
            }
            InventoryUtils.setHotbarSlot(var6_5.intValue_1);
            var6_5.intValue_1 = v8;
        }
    }

    public AutoSurround() {
        long l = longValue ^ 0x5B510B5AEB9DL;
        long cfr_ignored_0 = 0x5F3BF6FAAC6F313CL ^ l;
        long cfr_ignored_1 = 0x1883D645850180AEL ^ l;
        super("AutoSurround", "Automatically surrounds your feet with obsidian", ModuleCategory.COMBAT);
        AutoSurround autoSurround = this;
        long cfr_ignored_2 = 0x45619286A593F5CFL ^ l;
        this.enumSetting = new EnumSetting<ACTIVEMACROMode>("Mode", ACTIVEMACROMode.ACTIVE).onChange(object -> {
            block0: {
                long l = longValue ^ 0x6A160441A257L;
                AutoSurround autoSurround = object2;
                Object object2 = object;
                object = autoSurround;
                Minecraft class_3102 = Globals.Minecraft;
                if (class_3102.player == null) break block0;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer class_7462 = MonsterRoomFeature.player;
                ((AutoSurround)object).Vec3 = ((Entity)class_7462).method_73189();
            }
        });
        AutoSurround autoSurround2 = this;
        long cfr_ignored_3 = 0x7E7700575BF1DACCL ^ l;
        long cfr_ignored_4 = 0x49EEF20410F8A622L ^ l;
        long cfr_ignored_5 = 0x74C34E5B9C073935L ^ l;
        this.numberSetting_2 = new NumberSetting<Integer>("MoveDelay", 10, 3 & 4, 20).setVisibility(() -> {
            long l = longValue ^ 0x52AB764859E8L;
            if (this.enumSetting.getValue() == ACTIVEMACROMode.ACTIVE) {
                return 3 >> 1;
            }
            return false;
        });
        AutoSurround autoSurround3 = this;
        long cfr_ignored_6 = 0x2A8677D16AE66E3BL ^ l;
        long cfr_ignored_7 = 0x5190E04A7CFFE2D2L ^ l;
        autoSurround3.booleanSetting_6 = new BooleanSetting("Center", "Centers the player", 3 >> 2);
        AutoSurround autoSurround4 = this;
        long cfr_ignored_8 = 0x4037560C73C51EF5L ^ l;
        autoSurround3.booleanSetting_5 = new BooleanSetting("Strict", (3 & 5) != 0);
        AutoSurround autoSurround5 = this;
        long cfr_ignored_9 = 0x72BBB1396E1A7413L ^ l;
        long cfr_ignored_10 = 0x604950F2DD391AAEL ^ l;
        autoSurround4.booleanSetting_11 = new BooleanSetting("Dynamic", "Widen surround if necessary", 3 >> 1).setVisibility(() -> {
            boolean bl;
            block4: {
                block5: {
                    boolean bl2;
                    block2: {
                        block3: {
                            long l = longValue ^ 0x48EB24D12EFCL;
                            int[] nArray = AutoTotem.getIntArray_18();
                            bl2 = (Boolean)this.booleanSetting_6.getValue();
                            if (nArray != null) break block2;
                            if (!bl2) break block3;
                            bl = (Boolean)this.booleanSetting_5.getValue();
                            if (nArray != null) break block4;
                            if (!bl) break block5;
                        }
                        bl2 = true;
                    }
                    return bl2;
                }
                bl = false;
            }
            return bl;
        });
        AutoSurround autoSurround6 = this;
        AutoSurround autoSurround7 = this;
        long cfr_ignored_11 = 0x5043214839354A8BL ^ l;
        long cfr_ignored_12 = 0x3262110BFD417B11L ^ l;
        autoSurround7.booleanSetting_7 = new BooleanSetting("Instant", "Instantly place surround blocks", 5 >> 3);
        AutoSurround autoSurround8 = this;
        long cfr_ignored_13 = 0x965AC840E87E42EL ^ l;
        long cfr_ignored_14 = 0x265C3719A190E275L ^ l;
        autoSurround6.booleanSetting_9 = new BooleanSetting("Grim", "Grim bypass for instant rotations", (3 & 4) != 0);
        AutoSurround autoSurround9 = this;
        long cfr_ignored_15 = 0x126C0EC2873FD52EL ^ l;
        autoSurround8.booleanSetting_13 = new BooleanSetting("Sync", (3 ^ 3) != 0);
        AutoSurround autoSurround10 = this;
        long cfr_ignored_16 = 0x3D2AB2FBD82B5AF7L ^ l;
        long cfr_ignored_17 = 0xB7A13E7B757E58DL ^ l;
        autoSurround6.numberSetting_1 = new NumberSetting<Integer>("PlaceDelay", 2 & 5, 2 & 5, 20).setVisibility(() -> {
            long l = longValue ^ 0x500CEDEE2125L;
            int[] nArray = AutoTotem.getIntArray_18();
            boolean bl = (Boolean)this.booleanSetting_7.getValue();
            if (nArray == null) {
                if (!bl) {
                    return (3 & 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        AutoSurround autoSurround11 = this;
        AutoSurround autoSurround12 = this;
        long cfr_ignored_18 = 0x79C3FD2A4C91E636L ^ l;
        autoSurround12.booleanSetting_15 = new BooleanSetting("StrictDir", (4 ^ 5) != 0);
        AutoSurround autoSurround13 = this;
        long cfr_ignored_19 = 0x458305CD0AAB7B2AL ^ l;
        autoSurround11.booleanSetting_4 = new BooleanSetting("Raytrace", 5 >> 3);
        AutoSurround autoSurround14 = this;
        long cfr_ignored_20 = 0x6D3180DDFD809F7BL ^ l;
        autoSurround13.booleanSetting_3 = new BooleanSetting("Rotate", (2 ^ 3) != 0);
        AutoSurround autoSurround15 = this;
        long cfr_ignored_21 = 0x67F8A061A6970CC6L ^ l;
        autoSurround11.numberSetting_3 = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0).setVisibility(() -> {
            long l = longValue ^ 0x9A1CE7DC3FEL;
            int[] nArray = AutoTotem.getIntArray_18();
            boolean bl = (Boolean)this.booleanSetting_7.getValue();
            if (nArray == null) {
                if (!bl) {
                    return (4 ^ 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        AutoSurround autoSurround16 = this;
        long cfr_ignored_22 = 0x5DDC6D7AD0037A0FL ^ l;
        long cfr_ignored_23 = 0x182109CA9CCB72A5L ^ l;
        this.enumSetting_1 = new EnumSetting<SEQUENTIALVANILLAMode>("Timing", "Rotation timing method used for placements", SEQUENTIALVANILLAMode.VANILLA).setVisibility(() -> {
            long l = longValue ^ 0x7DA00CF75B1DL;
            int[] nArray = AutoTotem.getIntArray_18();
            boolean bl = (Boolean)this.booleanSetting_7.getValue();
            if (nArray == null) {
                if (!bl) {
                    return (4 ^ 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        AutoSurround autoSurround17 = this;
        long cfr_ignored_24 = 0x68490D138D589AEL ^ l;
        long cfr_ignored_25 = 0x306B53EEB6BA05F1L ^ l;
        autoSurround17.booleanSetting_2 = new BooleanSetting("Swap", "Automatically swaps to obsidian", 5 >> 2);
        AutoSurround autoSurround18 = this;
        long cfr_ignored_26 = 0x757C8FB753471485L ^ l;
        long cfr_ignored_27 = 0x29E369B05555A6F7L ^ l;
        autoSurround17.booleanSetting_12 = new BooleanSetting("Silent", "Swap server side only", (3 & 5) != 0);
        AutoSurround autoSurround19 = this;
        long cfr_ignored_28 = 0xBF00B40BC323665L ^ l;
        long cfr_ignored_29 = 0x5A80A978808535B2L ^ l;
        autoSurround18.booleanSetting_10 = new BooleanSetting("Return", "Returns to the previous item you were holding", 3 >> 1).setVisibility(() -> {
            long l = longValue ^ 0x3D2DF50790D3L;
            int[] nArray = AutoTotem.getIntArray_18();
            boolean bl = (Boolean)this.booleanSetting_12.getValue();
            if (nArray == null) {
                if (!bl) {
                    return (2 ^ 3) != 0;
                }
                bl = false;
            }
            return bl;
        });
        AutoSurround autoSurround20 = this;
        long cfr_ignored_30 = 0x683EE4EB1EF3DC9DL ^ l;
        this.enumSetting_2 = new EnumSetting<Mode25_2>("AntiCity", Mode25_2.OFF).setVisibility(() -> {
            long l = longValue ^ 0x6F9C49A29D8L;
            if (this.enumSetting.getValue() != ACTIVEMACROMode.MACRO) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        AutoSurround autoSurround21 = this;
        long cfr_ignored_31 = 0x60610332DA1BDA46L ^ l;
        this.booleanSetting_1 = new BooleanSetting("AntiFacePlace", (2 & 5) != 0).setVisibility(() -> {
            block5: {
                Object t;
                block4: {
                    long l = longValue ^ 0x27DFAAC2955DL;
                    int[] nArray = AutoTotem.getIntArray_18();
                    t = this.enumSetting.getValue();
                    if (nArray != null) break block4;
                    if (t == ACTIVEMACROMode.MACRO) break block5;
                    t = this.enumSetting_2.getValue();
                }
                if (t != Mode25_2.OFF) {
                    return 5 >> 2;
                }
            }
            return false;
        });
        AutoSurround autoSurround22 = this;
        AutoSurround autoSurround23 = this;
        AutoSurround autoSurround24 = this;
        long cfr_ignored_32 = 0x134A45A5863B4E27L ^ l;
        autoSurround24.booleanSetting = new BooleanSetting("DisableOnDeath", (3 & 5) != 0);
        AutoSurround autoSurround25 = this;
        long cfr_ignored_33 = 0x708FE8E287A434CAL ^ l;
        autoSurround23.booleanSetting_14 = new BooleanSetting("Render", (4 ^ 5) != 0);
        AutoSurround autoSurround26 = this;
        long cfr_ignored_34 = 0xB2510E579D1ACBBL ^ l;
        long cfr_ignored_35 = 0x7F63690CFCA1A2B4L ^ l;
        autoSurround25.colorSetting = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, 50)).setThemeSync((4 ^ 5) != 0);
        AutoSurround autoSurround27 = this;
        long cfr_ignored_36 = 0x1D00143A9B4170B7L ^ l;
        long cfr_ignored_37 = 0x619A28E39BC38F60L ^ l;
        autoSurround23.numberSetting = new NumberSetting<Float>("Width", "Width of outline", Float.valueOf(2.0f), Float.valueOf(0.1f), Float.valueOf(3.0f));
        AutoSurround autoSurround28 = this;
        long cfr_ignored_38 = 0x6B6E3B2E6F30A8A2L ^ l;
        long cfr_ignored_39 = 0x7BB2EE1812B2470L ^ l;
        autoSurround23.booleanSetting_8 = new BooleanSetting("DepthTest", "Hide hidden sides", 3 >> 2);
        AutoSurround autoSurround29 = this;
        autoSurround23.timer_1 = new Timer();
        AutoSurround autoSurround30 = this;
        autoSurround23.timer = new Timer();
        AutoSurround autoSurround31 = this;
        autoSurround22.sortedSet = new TreeSet<BlockPos>();
        this.intValue_1 = -1;
        autoSurround22.Vec3 = net.minecraft.world.phys.Vec3.ZERO;
        AutoSurround.autoSurround = this;
        long cfr_ignored_40 = 0x555DB7F069E01F68L ^ l;
        AutoSurround autoSurround32 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(autoSurround32, "isActive", autoSurround32::isEnabled_1271);
        AutoSurround autoSurround33 = this;
        this.booleanSetting_6.setHidden((3 & 5) != 0);
        autoSurround33.booleanSetting_11.setHidden((3 & 5) != 0);
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[3 ^ 3] = this.booleanSetting_5;
        autoSurround33.booleanSetting_6.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = this.booleanSetting_9;
        settingArray2[2 ^ 3] = this.booleanSetting_13;
        this.booleanSetting_7.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 >> 2] = this.numberSetting_3;
        settingArray3[2 ^ 3] = this.enumSetting_1;
        this.booleanSetting_3.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[2];
        settingArray4[2 & 5] = this.booleanSetting_12;
        settingArray4[4 ^ 5] = this.booleanSetting_10;
        this.booleanSetting_2.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 ^ 3] = this.colorSetting;
        settingArray5[3 >> 1] = this.numberSetting;
        settingArray5[2] = this.booleanSetting_8;
        this.booleanSetting_14.addSubSettings(settingArray5);
        long cfr_ignored_41 = 0x7D78F66086D2A6B0L ^ l;
        Setting[] settingArray6 = new Setting[14];
        settingArray6[3 & 4] = this.enumSetting;
        settingArray6[4 ^ 5] = this.numberSetting_2;
        settingArray6[2] = this.booleanSetting_6;
        settingArray6[3] = this.booleanSetting_11;
        settingArray6[4] = this.booleanSetting_7;
        settingArray6[5] = this.numberSetting_1;
        long cfr_ignored_42 = 0xBA3D35430B7C852L ^ l;
        settingArray6[6] = this.booleanSetting_15;
        long cfr_ignored_43 = 0x38675657A66CEA46L ^ l;
        settingArray6[7] = this.booleanSetting_4;
        long cfr_ignored_44 = 0x2F3C2B7838F39AB9L ^ l;
        settingArray6[8] = this.booleanSetting_3;
        long cfr_ignored_45 = 0x351755C623058F31L ^ l;
        settingArray6[9] = this.booleanSetting_2;
        long cfr_ignored_46 = 0x29D32A8348057848L ^ l;
        settingArray6[10] = this.enumSetting_2;
        long cfr_ignored_47 = 0x50D433720E249A9L ^ l;
        settingArray6[11] = this.booleanSetting_1;
        long cfr_ignored_48 = 0x7A89AC048F7DDBAL ^ l;
        settingArray6[12] = this.booleanSetting;
        long cfr_ignored_49 = 0x57E1256AA23706E3L ^ l;
        settingArray6[13] = this.booleanSetting_14;
        this.registerSettings(settingArray6);
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        IRenderer3D iRenderer3D;
        long l = longValue ^ 0x5D06D7793240L;
        int[] nArray = AutoTotem.getIntArray_18();
        AutoSurround autoSurround = iterator;
        Iterator iterator = object;
        object = autoSurround;
        if (!((Boolean)((AutoSurround)object).booleanSetting_14.getValue()).booleanValue()) {
            return;
        }
        IRenderer3D iRenderer3D2 = iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
        iRenderer3D2.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
        iRenderer3D2.setLineWidth(((Float)((AutoSurround)object).numberSetting.getValue()).floatValue());
        iRenderer3D.setDepthTest((Boolean)((AutoSurround)object).booleanSetting_8.getValue());
        Iterator iterator2 = iterator = ((AutoSurround)object).sortedSet.iterator();
        while (iterator2.hasNext()) {
            BlockPos class_23382;
            block8: {
                boolean bl;
                block6: {
                    block7: {
                        class_23382 = (BlockPos)iterator.next();
                        bl = BlockPosUtil.calcBool_178(class_23382);
                        if (nArray != null) break block6;
                        if (bl) break block7;
                        bl = BlockPosUtil.calcBool_176(class_23382);
                        if (nArray != null) break block6;
                        if (bl) break block8;
                    }
                    bl = class_23382.equals((Object)((AutoSurround)object).BlockPos);
                }
                if (!bl) {
                    iterator2 = iterator;
                    continue;
                }
            }
            BlockPos class_23383 = class_23382;
            iRenderer3D.drawBox(class_23383, class_23383.equals((Object)((AutoSurround)object).BlockPos), 5 >> 2, ((AutoSurround)object).colorSetting.getValueRGB());
            iterator2 = iterator;
        }
        iRenderer3D.end();
    }

    private void doclass_3965_1(BlockHitResult class_39652, int n) {
        block6: {
            boolean bl;
            Object object;
            long l;
            block9: {
                AutoSurround autoSurround;
                block10: {
                    block8: {
                        int[] nArray;
                        block7: {
                            l = longValue ^ 0x2D2EC6D7563L;
                            autoSurround = object;
                            int[] nArray2 = AutoTotem.getIntArray_18();
                            RusherHackAPI.getRotationManager().updateRotation(class_39652, ((Float)autoSurround.numberSetting_3.getValue()).floatValue());
                            nArray = nArray2;
                            if (!((Boolean)autoSurround.booleanSetting_7.getValue()).booleanValue()) break block6;
                            IServerState iServerState = RusherHackAPI.getServerState();
                            object = RotationUtils.getRotations(class_39652.method_17784());
                            bl = RusherHackAPI.getRotationManager().isLookingAt(class_39652);
                            if (nArray == null) {
                                if (bl) {
                                    return;
                                }
                                Minecraft class_3102 = Globals.Minecraft;
                                LocalPlayer class_7462 = class_3102.player;
                                double d = iServerState.getPlayerX() - ((Entity)class_7462).method_23317();
                                bl = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                            }
                            if (nArray != null) break block7;
                            if (bl) break block8;
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                            double d = iServerState.getPlayerZ() - ((Entity)ChatTypeDecoration).method_23321();
                            bl = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                        }
                        if (nArray != null) break block9;
                        if (!bl) break block10;
                    }
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    LocalPlayer class_7464 = SaveAllCommand.player;
                    Minecraft class_3105 = Globals.Minecraft;
                    LocalPlayer class_7465 = class_3105.player;
                    Minecraft SaveOffCommand = Globals.Minecraft;
                    LocalPlayer class_7466 = SaveOffCommand.player;
                    Minecraft SaveOnCommand = Globals.Minecraft;
                    LocalPlayer class_7467 = SaveOnCommand.player;
                    Minecraft NetherFortressStructure = Globals.Minecraft;
                    LocalPlayer class_7468 = NetherFortressStructure.player;
                    Minecraft class_3109 = Globals.Minecraft;
                    LocalPlayer MessageSignature = class_3109.player;
                    ServerboundMovePlayerPacket.class_2830 class_28302 = new ServerboundMovePlayerPacket.class_2830(((Entity)class_7465).method_23317(), ((Entity)class_7466).method_23318(), ((Entity)class_7467).method_23321(), (float)object[3 & 4], (float)object[3 >> 1], ((Entity)class_7468).method_24828(), ((Entity)MessageSignature).horizontalCollision);
                    ClientPacketListener TrapezoidHeight = class_7464.connection;
                    ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28302);
                    return;
                }
                bl = (Boolean)autoSurround.booleanSetting_9.getValue();
            }
            if (bl) {
                ((IMixinMultiPlayerGameMode)Globals.Minecraft.gameMode).invokeEnsureHasSentCarriedItem();
                Minecraft class_31010 = Globals.Minecraft;
                LocalPlayer class_74610 = class_31010.player;
                long cfr_ignored_2 = 0x1520F220102B9702L ^ l;
                ServerboundUseItemPacket class_28862 = new ServerboundUseItemPacket(n < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND, 0, (float)object[5 >> 3], (float)object[2 ^ 3]);
                ClientPacketListener VeryBiasedToBottomHeight = class_74610.connection;
                ((ClientCommonPacketListenerImpl)VeryBiasedToBottomHeight).method_52787((Packet)class_28862);
                return;
            }
            Minecraft class_31011 = Globals.Minecraft;
            LocalPlayer class_74611 = class_31011.player;
            Minecraft class_31012 = Globals.Minecraft;
            LocalPlayer class_74612 = class_31012.player;
            Minecraft class_31013 = Globals.Minecraft;
            LocalPlayer class_74613 = class_31013.player;
            ServerboundMovePlayerPacket.class_2831 class_28312 = new ServerboundMovePlayerPacket.class_2831((float)object[2 & 5], (float)object[2 ^ 3], ((Entity)class_74612).method_24828(), ((Entity)class_74613).horizontalCollision);
            ClientPacketListener NoopRenderer = class_74611.connection;
            ((ClientCommonPacketListenerImpl)NoopRenderer).method_52787((Packet)class_28312);
        }
    }

    private boolean isEnabled_1280() {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x4859A1501558L;
                        int[] nArray = AutoTotem.getIntArray_18();
                        bl2 = (Boolean)this.booleanSetting_5.getValue();
                        if (nArray != null) break block2;
                        if (!bl2) break block3;
                        bl = PlayerUtils.isStuck();
                        if (nArray != null) break block4;
                        if (bl) break block5;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$doAntiCity$9(Entity class_12972) {
        return class_12972 instanceof EndCrystal;
    }

    private BlockHitResult calcclass_3965_3(BlockPos object) {
        long l = longValue ^ 0x3038648E2589L;
        AutoSurround autoSurround = autoSurround2;
        AutoSurround autoSurround2 = object;
        object = autoSurround;
        double d = PlayerUtils.getBlockReach();
        boolean bl = (Boolean)object.booleanSetting_4.getValue();
        boolean bl2 = (Boolean)object.booleanSetting_15.getValue();
        AutoSurround autoSurround3 = autoSurround2;
        return HolderUtil.calcclass_3965_11((BlockPos)autoSurround3, bl2, bl, d);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoSurround.longValue = VectorUtil.calcUtil3_2(7095938308642226824L, 1960994864830877979L, MethodHandles.lookup().lookupClass()).calcLong_10(141215521815228L);
                        AutoSurround.listOfObject = new Object[302];
                        AutoSurround.listOfString_2 = new String[302];
                        AutoSurround.doVoid_631();
                        AutoSurround.map = new HashMap<K, V>(13);
                        var11 = AutoSurround.longValue ^ 132754476054559L;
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
                        var20_3 = new String[39];
                        var18_4 = 0;
                        var17_5 = "\u008d\u0016;3\u00eb\u0003a\u00f7I\u00edK\u0015\u008f\u0083s\u00158\u00af\u0098\u009b\u000b\fp\u001f\u0083Y\u0082\u008f\u00d1\u0084\u00a15\u0004\u00cau\u00cc\n\u00b27\u00fb\u00c3\u00b0\u0001t\u009a\u00f5\u00e4W\nLW\u00b3\u00c8P\u00c4\u0012d\u00c3(\u00ad\u00b9\u00b6\u00e5\u00efSc\u00f2\u00e2\u0005\u00b9s\u0011u\u0010\u00f4oyU5\u00a5\u00a5P\"\u009b\u00f7\u009b\u00fdT\u008b\u009b g\u00b8\u00b0\u00cd\u000e\u0092\u00d2E\u00c4\u0002\u0004@\\\u00f8/o\b%\u00dfr\u00ff\u00bduK\u00ad\u00c6 X\u0018\u00ae\u00d2\u009d\u0010A\u00da4;\u00e45\u00ee\u00a2Sp\u00f3\u008b\u00ea\u00c6\u0013\u00a1('\u00f0\u00f6=k7\u0081\u0004\"\u00cbt\u00ec\u009d\u00ddcQE\u00d7\u00121\u008b_2\u0014\u00d4\u001d\u00f9\u00d6\fb\u001a\u00a2\u0089\u00c5\u0091\u009f\t\u00d9\u00c7R o9\u00ab\u00cb\u00c0D\u00b0\u008d\u009cB$i\u00f3s\u00ac\u0002\u00e9\u00d1\u0007\u00c0\f\u00e5\u0096\u001fK\\K\u00e2`\u00c7\u00af\u00b3\u0010sUt\u00b7\u0012\u0000\u00c4\u00cd\u00e1\u00f1f\u00a4\u00d7K\u00db\u00c0\u0010\u00d6G\u0090FZ\u00f8 Z\b\u00e3:CF\u00d3\u0007\u00eb(\b7\u00e0B\u0018\u00a1r<\u00e7\u0098\u00ba\u007f\u00ee1n7\fV\u0019Z\u00b5\u009a\u00c8=B\u00d6Z\u00e9\u00eb7\u00f4\u0007\u008c\u00d8\u001f\u001f\u009c\u0097\u00af\u00a40\u008e\u00c3\u00c6`;I$B\u00b6\u00aa\fg\u00cd0\u0081\u0019J\u00c8\u00a5T\u00ec'\u008a\u0081i\u00c1\u0011e\u00ebZk\u00e3+\u00a2n\u00d8#s\u0016\u00fc\u00b4+\b\u0015\u00d1I\u0099\u009b \u00d1zOI<\rj\u00c4\u00b6\u00ad>=;\u00bd.\u00a5t\bi\u00c5K\u0083\u009b%'o\u00a7W\u00d4\r;d \u0011\u00b1\u00a1\u00f7C\u00b1,\u001d\u009ck\u00b4\u00e7\u008c^g\u00f2\u0015\u0095\u00ea\u009d\b\u0003\u00c4f\u0085p48\u00d6Hc5P,3\u0006\u0095\u0087\u00c7a'\u00d78CIu\u0010a\u00f9Q\u00b5\u00be\u00ac\u009f\u00c8{\u00a1V\u00c2\u00c9u/)Gh\t\u0080\u0013\u00d9p3\u009c3$0\u00e7\u008f\u0096.v\u00971\u0010\u00a9\u009e'Ca8]\u009a\u00e1\u000e\u00f3\u00b2D&\b\u00d6\u001e\u00ecT!\u0017\u00cd \u00b2\u00e1[u\u00c5\u00f1\u00c68\u00a1\u00bd\u00d5hc\u0098\u00a6q\u0097#\u00c8{V\u00ba~w\u000e\u0094v\u00f3\u0096\u00fa\u008b:\u0088\u00b6,X!9o\u0094\u00dd\u00b5\u0087n\u00f8a\t\u00f4\u0014\u001f\u00a2=\u009bW\u0005\u0093G\u00d7\u0088P\u0014=\u00db\u001d =J+3\u00ee\u0095\u00d6+%d/\u001b\u000fv\u00c1\u000e\u00bf\u0087\u008c\u00860\u00c2\u0085.\u00a9`[\\DzE\u00d8\u0010\u00a8O\u001f\u0090H\u00e8>X\u00c8\u0082h3\u00f1\u00fa\u00a2_\u0010*\u00033\u00a5Y~\u00cb7\u0018\u0088\u00c5\u0080\tC\u00ae7\u0010d\u00cb\u00fe\u00f4\u00d0\u00de\u000e\u00f9\u000e-]\u00c2\u0000\b\u00bf\u00108pH%\u00e2bX\u00f9\\\u00ec\u009d\u00bb\u00a2+*\u00b2\u0081a\u00f0\u00d1y\u00c8\u00aewV\u00b8-5\u00bb)Rd\u001bY#\u00d1a\u00c1\u00dfl\u00b7\u00d8O\u00a1\u001e\u009a\u00ff\u0084\u0088\u008b&&Q\u00ca]\u00ff\u00eb\u0010\u00ec\u0014\u00c0L\u00e4_\u00ec&\u00af\"\u001c+\u0000\u00a7\u0091\u00bd@\u00e0\u00e2\u00a7Z\u00c6\u00b9yB\u001b\u00ea\u001a \u00c2I\u001dWk\t\u0092\u00de\u00cf\u009cHf\u0000\u0002\u00c8- 6R\u0002EmtzE%\u001c\u00dcg63y-R-6\u00f0\u0087\u00c0\u00fd\u00dey\u008f\u00f4k\u00f1Z\u00b4j\u008fh\u00a1\u0010\u00c8g\u00f6\u00dc\u007f\u00cf0\\J\u0081x\u00a6\u0082\u00df\u0012gP\u0003\u00bc\u00ef\u00a5\u00f0q\u0015\u00cf\u00d7\u00a3\u0093\u0011!\u00adl\u00a1\u0012W\u00c8\u00e7\u00a9?\u0011\u00ecD\u0010\u0015\u00ee\u0080\rJ\u00ee9b'$\u00f9ZU\u00db\u00d6z\u0090\u00d7\u00b4\u00b2\u00ee\u0093\u00ed\u00cf\u00f4\u00a3\u00e8\u00ff\u00ae\u00e0]\u00b3\u00dfu\u00e0\u00bc\u0098\u00d4S\u000f\u00bc\u00d0\u00d7\u009ad\u0004\u00e2\u008e\u0003\u00c7C\n\u0004g\u0010G\u0001Q\u00b5\u00a2oI\u00dd\u00dd\u00ecaU\u00af\u00ecVg\u0010\u00fc\u00f8\u0093\u0002G'\u0085\u00bb\"\u0081\u00c5\u00b2Cq\u0082\u0003\u0010K\u00a6\u00fb\u00d0\u00e3\u00bd\u008f9\u009a\u007f\u0080X\u008dq\u0007\u00dd \u00edg\u00f7\u00d4\u0085\u00dd\u0094\u00f4!\u00de\u00cb\u008a\u000b\u0092/\u00b0\u00fe\rNo\u0086m\u00c8j\u00ce\u0089\u00c4\u000e\u00ef/\u0019] \u00ac\u0084%\u0089\u00bd\u00cd*S_\u0007\u009e\u000e\u00f7\u0095\u00fe\u00cb\u00a4Y\u00bey\b\"\u00a4\u00fea\u00b6M\u0094\u00f4*c\u0015\u00107\u00d6m\u0006\u00b5\u00bfM\u0080\f\u00f18\u00d6\u00d3\u00bf<\u00c1(:VC\"\u0010\u00b4i\u00c3\u00f0\u00c7]\u008d\u00e2\u0083e\u001e\u0082\u009c\u001e\u00a7cL\u0098b\u0090\u00f5uW\u0016\u00d3\u00d9\u0005\u0088\u00fd\u00f6\u009bU\u00f6\r\u00d1(\u00c6\u00dc\u00f018.hW\u00d8pg\u0092h\u00b4 \u00f9\u00ca=\u001f,y2\u00b4\u00ed\u0013mO\u0088\u000f\u0011\u00c9\u0086\u00b8\u0015i\u00a6\u00f8\u0089\u00e2\u00f0 z\u00ad\u00a8\u00a5\n\u00de?]w+T\u001a]\u0087\u0093\u00f4\u00a3t~\u00a2p\u000e\u00d2\u0098\u00bc\u00ef\u00b0>\u00cbEF\u00bbH\u001a\u0086\u00b2\u00f9KVk\u008d\u00d9\u00a7\u00f6\u00fb\u001d\u00e8\u0083}\u0016\u00d1[\u00e2E\u00ad\u00e5\u00f4\u008b\u0019D\u001f/\u0093\u009b\u00bb\u00c5h\u00e0\u00bc\u00cdjpA\u00ebvrs\u0081+\u008d\u00dc(\u00d5\u00e6\u00b3<nm\u00f4M\u009d\u00be\u0011\n\\\rE'\u00aaRs\u0097<\u00b7\u0011\u0010\u0007\u0019:a\u00d6\u00ca\u00ca\u00d3\f`\u00e3\u00b5e\u00f5\u00ca\u008f8\u00cf\u00ed\u0091\u00da\u0019\u0092/,f\u0090\u0091\\\u00be`\u0093\u00f8\u0006\u00f85\u009b\u00c5\u0086\u00ce\u00caS\u00beW\u001c_\u00a0\u009f\u0001\u00b7\u0098\u008e@\u0094\u00cea\u00c4$%\r\u00f2\u00c8*k\u0014 9z\u00c4\u00aa\f\u008cG\u0010\u00a8j\u00b0[\u00a2\u00a4)\u00fb\u0094D\u0018\u00fd)e\u00b2X";
                        var19_6 = "\u008d\u0016;3\u00eb\u0003a\u00f7I\u00edK\u0015\u008f\u0083s\u00158\u00af\u0098\u009b\u000b\fp\u001f\u0083Y\u0082\u008f\u00d1\u0084\u00a15\u0004\u00cau\u00cc\n\u00b27\u00fb\u00c3\u00b0\u0001t\u009a\u00f5\u00e4W\nLW\u00b3\u00c8P\u00c4\u0012d\u00c3(\u00ad\u00b9\u00b6\u00e5\u00efSc\u00f2\u00e2\u0005\u00b9s\u0011u\u0010\u00f4oyU5\u00a5\u00a5P\"\u009b\u00f7\u009b\u00fdT\u008b\u009b g\u00b8\u00b0\u00cd\u000e\u0092\u00d2E\u00c4\u0002\u0004@\\\u00f8/o\b%\u00dfr\u00ff\u00bduK\u00ad\u00c6 X\u0018\u00ae\u00d2\u009d\u0010A\u00da4;\u00e45\u00ee\u00a2Sp\u00f3\u008b\u00ea\u00c6\u0013\u00a1('\u00f0\u00f6=k7\u0081\u0004\"\u00cbt\u00ec\u009d\u00ddcQE\u00d7\u00121\u008b_2\u0014\u00d4\u001d\u00f9\u00d6\fb\u001a\u00a2\u0089\u00c5\u0091\u009f\t\u00d9\u00c7R o9\u00ab\u00cb\u00c0D\u00b0\u008d\u009cB$i\u00f3s\u00ac\u0002\u00e9\u00d1\u0007\u00c0\f\u00e5\u0096\u001fK\\K\u00e2`\u00c7\u00af\u00b3\u0010sUt\u00b7\u0012\u0000\u00c4\u00cd\u00e1\u00f1f\u00a4\u00d7K\u00db\u00c0\u0010\u00d6G\u0090FZ\u00f8 Z\b\u00e3:CF\u00d3\u0007\u00eb(\b7\u00e0B\u0018\u00a1r<\u00e7\u0098\u00ba\u007f\u00ee1n7\fV\u0019Z\u00b5\u009a\u00c8=B\u00d6Z\u00e9\u00eb7\u00f4\u0007\u008c\u00d8\u001f\u001f\u009c\u0097\u00af\u00a40\u008e\u00c3\u00c6`;I$B\u00b6\u00aa\fg\u00cd0\u0081\u0019J\u00c8\u00a5T\u00ec'\u008a\u0081i\u00c1\u0011e\u00ebZk\u00e3+\u00a2n\u00d8#s\u0016\u00fc\u00b4+\b\u0015\u00d1I\u0099\u009b \u00d1zOI<\rj\u00c4\u00b6\u00ad>=;\u00bd.\u00a5t\bi\u00c5K\u0083\u009b%'o\u00a7W\u00d4\r;d \u0011\u00b1\u00a1\u00f7C\u00b1,\u001d\u009ck\u00b4\u00e7\u008c^g\u00f2\u0015\u0095\u00ea\u009d\b\u0003\u00c4f\u0085p48\u00d6Hc5P,3\u0006\u0095\u0087\u00c7a'\u00d78CIu\u0010a\u00f9Q\u00b5\u00be\u00ac\u009f\u00c8{\u00a1V\u00c2\u00c9u/)Gh\t\u0080\u0013\u00d9p3\u009c3$0\u00e7\u008f\u0096.v\u00971\u0010\u00a9\u009e'Ca8]\u009a\u00e1\u000e\u00f3\u00b2D&\b\u00d6\u001e\u00ecT!\u0017\u00cd \u00b2\u00e1[u\u00c5\u00f1\u00c68\u00a1\u00bd\u00d5hc\u0098\u00a6q\u0097#\u00c8{V\u00ba~w\u000e\u0094v\u00f3\u0096\u00fa\u008b:\u0088\u00b6,X!9o\u0094\u00dd\u00b5\u0087n\u00f8a\t\u00f4\u0014\u001f\u00a2=\u009bW\u0005\u0093G\u00d7\u0088P\u0014=\u00db\u001d =J+3\u00ee\u0095\u00d6+%d/\u001b\u000fv\u00c1\u000e\u00bf\u0087\u008c\u00860\u00c2\u0085.\u00a9`[\\DzE\u00d8\u0010\u00a8O\u001f\u0090H\u00e8>X\u00c8\u0082h3\u00f1\u00fa\u00a2_\u0010*\u00033\u00a5Y~\u00cb7\u0018\u0088\u00c5\u0080\tC\u00ae7\u0010d\u00cb\u00fe\u00f4\u00d0\u00de\u000e\u00f9\u000e-]\u00c2\u0000\b\u00bf\u00108pH%\u00e2bX\u00f9\\\u00ec\u009d\u00bb\u00a2+*\u00b2\u0081a\u00f0\u00d1y\u00c8\u00aewV\u00b8-5\u00bb)Rd\u001bY#\u00d1a\u00c1\u00dfl\u00b7\u00d8O\u00a1\u001e\u009a\u00ff\u0084\u0088\u008b&&Q\u00ca]\u00ff\u00eb\u0010\u00ec\u0014\u00c0L\u00e4_\u00ec&\u00af\"\u001c+\u0000\u00a7\u0091\u00bd@\u00e0\u00e2\u00a7Z\u00c6\u00b9yB\u001b\u00ea\u001a \u00c2I\u001dWk\t\u0092\u00de\u00cf\u009cHf\u0000\u0002\u00c8- 6R\u0002EmtzE%\u001c\u00dcg63y-R-6\u00f0\u0087\u00c0\u00fd\u00dey\u008f\u00f4k\u00f1Z\u00b4j\u008fh\u00a1\u0010\u00c8g\u00f6\u00dc\u007f\u00cf0\\J\u0081x\u00a6\u0082\u00df\u0012gP\u0003\u00bc\u00ef\u00a5\u00f0q\u0015\u00cf\u00d7\u00a3\u0093\u0011!\u00adl\u00a1\u0012W\u00c8\u00e7\u00a9?\u0011\u00ecD\u0010\u0015\u00ee\u0080\rJ\u00ee9b'$\u00f9ZU\u00db\u00d6z\u0090\u00d7\u00b4\u00b2\u00ee\u0093\u00ed\u00cf\u00f4\u00a3\u00e8\u00ff\u00ae\u00e0]\u00b3\u00dfu\u00e0\u00bc\u0098\u00d4S\u000f\u00bc\u00d0\u00d7\u009ad\u0004\u00e2\u008e\u0003\u00c7C\n\u0004g\u0010G\u0001Q\u00b5\u00a2oI\u00dd\u00dd\u00ecaU\u00af\u00ecVg\u0010\u00fc\u00f8\u0093\u0002G'\u0085\u00bb\"\u0081\u00c5\u00b2Cq\u0082\u0003\u0010K\u00a6\u00fb\u00d0\u00e3\u00bd\u008f9\u009a\u007f\u0080X\u008dq\u0007\u00dd \u00edg\u00f7\u00d4\u0085\u00dd\u0094\u00f4!\u00de\u00cb\u008a\u000b\u0092/\u00b0\u00fe\rNo\u0086m\u00c8j\u00ce\u0089\u00c4\u000e\u00ef/\u0019] \u00ac\u0084%\u0089\u00bd\u00cd*S_\u0007\u009e\u000e\u00f7\u0095\u00fe\u00cb\u00a4Y\u00bey\b\"\u00a4\u00fea\u00b6M\u0094\u00f4*c\u0015\u00107\u00d6m\u0006\u00b5\u00bfM\u0080\f\u00f18\u00d6\u00d3\u00bf<\u00c1(:VC\"\u0010\u00b4i\u00c3\u00f0\u00c7]\u008d\u00e2\u0083e\u001e\u0082\u009c\u001e\u00a7cL\u0098b\u0090\u00f5uW\u0016\u00d3\u00d9\u0005\u0088\u00fd\u00f6\u009bU\u00f6\r\u00d1(\u00c6\u00dc\u00f018.hW\u00d8pg\u0092h\u00b4 \u00f9\u00ca=\u001f,y2\u00b4\u00ed\u0013mO\u0088\u000f\u0011\u00c9\u0086\u00b8\u0015i\u00a6\u00f8\u0089\u00e2\u00f0 z\u00ad\u00a8\u00a5\n\u00de?]w+T\u001a]\u0087\u0093\u00f4\u00a3t~\u00a2p\u000e\u00d2\u0098\u00bc\u00ef\u00b0>\u00cbEF\u00bbH\u001a\u0086\u00b2\u00f9KVk\u008d\u00d9\u00a7\u00f6\u00fb\u001d\u00e8\u0083}\u0016\u00d1[\u00e2E\u00ad\u00e5\u00f4\u008b\u0019D\u001f/\u0093\u009b\u00bb\u00c5h\u00e0\u00bc\u00cdjpA\u00ebvrs\u0081+\u008d\u00dc(\u00d5\u00e6\u00b3<nm\u00f4M\u009d\u00be\u0011\n\\\rE'\u00aaRs\u0097<\u00b7\u0011\u0010\u0007\u0019:a\u00d6\u00ca\u00ca\u00d3\f`\u00e3\u00b5e\u00f5\u00ca\u008f8\u00cf\u00ed\u0091\u00da\u0019\u0092/,f\u0090\u0091\\\u00be`\u0093\u00f8\u0006\u00f85\u009b\u00c5\u0086\u00ce\u00caS\u00beW\u001c_\u00a0\u009f\u0001\u00b7\u0098\u008e@\u0094\u00cea\u00c4$%\r\u00f2\u00c8*k\u0014 9z\u00c4\u00aa\f\u008cG\u0010\u00a8j\u00b0[\u00a2\u00a4)\u00fb\u0094D\u0018\u00fd)e\u00b2X".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = AutoSurround.calcString_537(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00e5\u00f0\u0098\u009eu\u00db\u00a2U\u00ba\u00e0H\u0017V\u0098\u008a\u009e\u00a0i<)M\u00cf\u00a5\u00b9\u0018\u00c2\u00dcZ\u00cc\u00f3\u00a1\u00b7S\u00c8\u00b0Zw[t\u0016\u00f3\u008f\t\u00e2\u00b0\u0000\u00c7cj";
                            var19_6 = "\u00e5\u00f0\u0098\u009eu\u00db\u00a2U\u00ba\u00e0H\u0017V\u0098\u008a\u009e\u00a0i<)M\u00cf\u00a5\u00b9\u0018\u00c2\u00dcZ\u00cc\u00f3\u00a1\u00b7S\u00c8\u00b0Zw[t\u0016\u00f3\u008f\t\u00e2\u00b0\u0000\u00c7cj".length();
                            var16_7 = 24;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = AutoSurround.calcString_537(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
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
                AutoSurround.listOfString = var20_3;
                AutoSurround.listOfString_1 = new String[39];
                AutoSurround.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[17];
                var3_13 = 0;
                var4_14 = "R\u00e5aj\u00f4\u0004\u00f3u\u00e7|\u0001)\u0005\"y,\u00dd@\u0013o\u00f5\u00a8\u00a7\u00dc1\u00e1*\u00b3\u0016\u00995<^.\u00fb\u00e9\u0012\u00b6\u00cbN\u0096\b\u00e3e\u0081\u007f\u00aa!\u00c7Z>\u00ee\u00c5\u0098\u00c7\u00ae\u0091\u0007\u000f\u00f1\u00edb\u00d5\u008du\u0013L\u00b5a\u00f0q\u00be\u00d2S\u0001ol\u00f2\u00b0E\u00df\u00d1\u00a8\u00d7\"\u00ea\u00b4v9\u00b7\n\u00e9\u0014\u00ab\u00da*-)\u00c8p\u00e5\u008b\u00de\u00af\u00fa\u00c7\u00d54\u0016\n\u00b4\u0011\u00cc\u00f5\u0016\u00ac\u007fzn\u00e6";
                var5_15 = "R\u00e5aj\u00f4\u0004\u00f3u\u00e7|\u0001)\u0005\"y,\u00dd@\u0013o\u00f5\u00a8\u00a7\u00dc1\u00e1*\u00b3\u0016\u00995<^.\u00fb\u00e9\u0012\u00b6\u00cbN\u0096\b\u00e3e\u0081\u007f\u00aa!\u00c7Z>\u00ee\u00c5\u0098\u00c7\u00ae\u0091\u0007\u000f\u00f1\u00edb\u00d5\u008du\u0013L\u00b5a\u00f0q\u00be\u00d2S\u0001ol\u00f2\u00b0E\u00df\u00d1\u00a8\u00d7\"\u00ea\u00b4v9\u00b7\n\u00e9\u0014\u00ab\u00da*-)\u00c8p\u00e5\u008b\u00de\u00af\u00fa\u00c7\u00d54\u0016\n\u00b4\u0011\u00cc\u00f5\u0016\u00ac\u007fzn\u00e6".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "6\u000fy\u00bfZ\u0011x\u00e4\u00bf\u000e>-a[\u0099{";
                    var5_15 = "6\u000fy\u00bfZ\u0011x\u00e4\u00bf\u000e>-a[\u0099{".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        AutoSurround.listOfLong = var6_12;
        AutoSurround.listOfInteger = new Integer[17];
        AutoSurround.listOfString[0] = "\"\u008d\u009b\u0080\u00b8%k\u00e1";
        AutoSurround.listOfString[5] = "x\u008a\u00d19T\u00d6\u00f4\u0082hd\u00a1{\\\u00abd\u00c3a\u00d2\u0083\u0087\u00ce\u00b9\"G";
        AutoSurround.listOfString[22] = "\u00edDaz-\n\u00b5)";
        AutoSurround.listOfString[24] = "8\u00be\u00a2N\u00e6\u00deb_";
        AutoSurround.listOfString[25] = "S\u00df0\u00be\u00a4t\u00b8\u00e3";
        AutoSurround.listOfString[32] = "-.\u00d5\u00c9\u009aM\u00ca\u00a9\u00ba'd\u0093\u0090(\u00ca\u0088";
        AutoSurround.listOfString_2[6] = "java/lang/Boolean";
        AutoSurround.listOfString_2[7] = "java/lang/Integer";
        AutoSurround.listOfString_2[11] = "java/lang/Void";
        AutoSurround.listOfString_2[15] = "java/lang/Float";
        AutoSurround.listOfString_2[18] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_288(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_537(byte[] byArray) {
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

    private static String calcString_538(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x414B;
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
            AutoSurround.listOfString_1[n2] = AutoSurround.calcString_537(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_744(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoSurround.calcString_538(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_836(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_746(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4EC5;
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
            AutoSurround.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_747(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoSurround.calcInt_746(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_837(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_748(long l, long l2) {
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
            case 0 -> 8;
            case 1 -> 51;
            case 2 -> 0;
            case 3 -> 29;
            case 4 -> 22;
            case 5 -> 34;
            case 6 -> 25;
            case 7 -> 61;
            case 8 -> 23;
            case 9 -> 37;
            case 10 -> 14;
            case 11 -> 45;
            case 12 -> 60;
            case 13 -> 13;
            case 14 -> 58;
            case 15 -> 62;
            case 16 -> 6;
            case 17 -> 55;
            case 18 -> 24;
            case 19 -> 42;
            case 20 -> 39;
            case 21 -> 18;
            case 22 -> 12;
            case 23 -> 17;
            case 24 -> 3;
            case 25 -> 49;
            case 26 -> 47;
            case 27 -> 59;
            case 28 -> 4;
            case 29 -> 27;
            case 30 -> 11;
            case 31 -> 2;
            case 32 -> 57;
            case 33 -> 43;
            case 34 -> 53;
            case 35 -> 46;
            case 36 -> 16;
            case 37 -> 48;
            case 38 -> 33;
            case 39 -> 38;
            case 40 -> 7;
            case 41 -> 50;
            case 42 -> 40;
            case 43 -> 5;
            case 44 -> 31;
            case 45 -> 30;
            case 46 -> 36;
            case 47 -> 63;
            case 48 -> 10;
            case 49 -> 54;
            case 50 -> 20;
            case 51 -> 15;
            case 52 -> 52;
            case 53 -> 19;
            case 54 -> 44;
            case 55 -> 9;
            case 56 -> 35;
            case 57 -> 32;
            case 58 -> 21;
            case 59 -> 41;
            case 60 -> 56;
            case 61 -> 26;
            case 62 -> 28;
            default -> 1;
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
        AutoSurround.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_631() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "jBe\u0013HFjBrODIp\trQD\\wx&\t\u0013";
        objectArray[1] = "\b|\u0006\ra&\b|\u0011Qm)\u00127\u0011Om<\u0015F@\u0017?";
        objectArray[2] = "?$wBg2#>u\u001e}&3=>\u000fy.58dB|* :>\u025e";
        objectArray[3] = ">V8#\u001ex\"L:\u007f\u0004l2Oqn\u0003\u007f4\n,h\u0018y8J8#.b>H:l\u0002^4P+d\u0002j";
        objectArray[4] = "\u0011-={\\W\r7?'FC\u001d4t6BK\u001b1.{OR\u0017q/!GN\rq\u0013;XG\u0010+5'Ww\n66&";
        objectArray[5] = "\u001dZ($\u000fS\u001dZ?x\u0003\\\u0007\u0011?f\u0003I\u0000`m=[\b";
        objectArray[6] = Boolean.TYPE;
        AutoSurround.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = Integer.TYPE;
        AutoSurround.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = "J\fO/QyV\u0016MsKmF\u0015\u0006bL~@P[dWxL\u0010O/piQ\nAoD";
        objectArray[9] = "\u001fr\u0000cq\"\u0014}\u0011,\u0010,\u001fv\u0015v";
        objectArray[10] = "q\u0016P\u0005\u001a?o\u001eJJg%i\u0003C\u0000g/o";
        objectArray[11] = Void.TYPE;
        AutoSurround.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "\u0018E\u0016w^\u0000\u0018E\u0001+R\u000f\u0002\u000e\u00015R\u001a\u0005\u007fQh\u0003";
        objectArray[13] = "\u0016*qSJO\u0016*f\u000fF@\faf\u0011FU\u000b\u00103N\u001f";
        objectArray[14] = "\"n\u0001\u0013b\u000f>t\u0003Ox\u001b.wH^|\u0013(r\u0012\u0013R";
        objectArray[15] = Float.TYPE;
        AutoSurround.listOfString_2[15] = "java/lang/Float";
        objectArray[16] = "Uv?>pfUv(b|iO=(|||HL|\"-=";
        objectArray[17] = "aSm\u0006,ij\\|I@jd^~\u0006l";
        objectArray[18] = Double.TYPE;
        AutoSurround.listOfString_2[18] = "java/lang/Double";
        objectArray[19] = "9{\r^j+%a\u000f\u0002p?5bD\u0013t73g\u001e^q3&eD\u01dd";
        objectArray[20] = "\u0005?";
        objectArray[21] = ",\u0012R0^\u00010\bPlD\u0015 \u000b\u001b}C\u0006&N@jE\u00180NawA\u00111";
        objectArray[22] = "WP\b[\u0000\u001aWP\u001f\u0007\f\u0015M\u001b\u001f\u0019\f\u0000JjOL[F";
        objectArray[23] = "I3qC\u0004WI3f\u001f\bXSxf\u0001\bMT\t7^Z\u0006";
        objectArray[24] = "?\u0006V\"4$#\u001cT~.03\u001f\u001fo*85\u001aE\"'!9ZDeh&9\u001aUc1\u007f\u0007\u001d_h)&\u0013\u001b_x#?$<Pb\"=5\u0006sm54";
        objectArray[25] = "m`\u000fs[\u0010fo\u001e<&\buh\u0017u";
        objectArray[26] = "X\u0010z*UzD\nxvOnT\t3gH}RLnaS{^\fz*baB\u000fNaS{^\fz";
        objectArray[27] = "\u000fA#L\u0013W\u000fA4\u0010\u001fX\u0015\n4\u000e\u001fM\u0012{fZN\f";
        objectArray[28] = "\u0010e=D]y\f\u007f?\u0018Gm\u001c|t\t@~\u001a94\u0005[e\u0019~9\u000b[e\u0010yt$@x\u0016q3\tNx\u0016x4>V|\u001a";
        objectArray[29] = "\u0000]a(.\f\u001cGct4\u0018\fD(e0\u0010\nAr(=\t\u0006\u0001`c=\r\u001a]c(1\u0016\u000bZjcr4\u0000Ksj9";
        objectArray[30] = ":{$r?U&a&.%A6bm?!I0g7r,P<'%9,T {&r O1|/9ct:n$0(A7e&\u0011\"D e&";
        objectArray[31] = "F[d1\u0014bZAfm\u000evJB-|\n~LGw1\u03d5";
        objectArray[32] = "\u0000[q/LS\u001cAssVG\fB8bRO\nGb/WK\u001fE8\u04a4";
        objectArray[33] = "k\u0003r\u00028.w\u0019p^\":g\u001a;O&2a\u001fa\u0002#6t\u001d;A";
        objectArray[34] = "QWRc\u001f\nMMP?\u0005\u001e]N\u001b.\u0001\u0016[KAc\f\u000fW\u000b@9\u0004\u0013M\u000bZ/\u0007\u001a]QFc=\u0013_\\P?$\u0011NPA";
        objectArray[35] = "i;=aLdi;*=@ksp*#@~t\u0001{|\u0014=";
        objectArray[36] = "44\u0000/N|\u0002\u0011\u0000/Y \u000e\u001e\u001adY>\u000e\u000b\u001d\u0015\baZHU";
        objectArray[37] = "0-/Y\u001f\u0013,7-\u0005\u0005\u0007<4f\u0014\u0001\u000f:1<Y\f\u00166q)\u0014\u000e\u0003,,'\u0005\u001eH(0:\u001b\tH\u0016\u0012!\u000f\u0004\b\u001c3!\u0012\u0003\u0012\u0013:>\u0012\u0001";
        objectArray[38] = "$lY1\u0019\u0012/cH~z\u001f:e";
        objectArray[39] = "+3`\u0011(\u000b7)bM2\u001f'*)\\5\f!orK3\u00127oJ^.\u0016\u00115nS)";
        objectArray[40] = "~:_Tuz`2E\u001b\u0012{q)HA4}";
        objectArray[41] = "I'>\u000f=JB(/@ZHW#/\u000ba";
        objectArray[42] = "{?\fx}.g%\u000e$g:w&E5c2q#\u001fxf6d!E\u0097";
        objectArray[43] = "So};\u0016\u000fSojg\u001a\u0000I$jy\u001a\u0015NU8 J";
        objectArray[44] = "1ekhU]-\u007fi4OI=|\"%KA;yxhFX79y2ND-9\\*FQ;eY2ND-";
        objectArray[45] = "\u000f\u00013\n\n3\u0013\u001b1V\u0010'\u0003\u0018zG\u0014/\u0005\u001d \n\u00196\t]\u0013H\u0017$\u0001\u001f'";
        objectArray[46] = "\\O@\u000f`;@UBSz/PV\tB}<V\u0013TDf:ZS@\u000f\\;^_BSA+GINOu";
        objectArray[47] = "iD@=;^iDWa7Qs\u000fW\u007f7Dt~\u0005!o\u0000";
        objectArray[48] = "\u0015g:S3w\u0015g-\u000f?x\u000f,-\u0011?m\b]\u007fKk)";
        objectArray[49] = "q\u00127\u000fj\u001fo\u001a-@\u0007\u0005v\u0003 \u001c%\u001et\u0001";
        objectArray[50] = ";j1\u0010\u001a\u0001%b+_R\u0001?h3\u0018[\u001a\u007f_(5[\u00013g\"7A\u001a2\u007f.\u001eZ";
        objectArray[51] = "kU)Z?UwO+\u0006%AgL`\u0017!IaI:Z\u0573";
        objectArray[52] = "i;2\n\n@_\u001e2\n\u001d\u001cS\u0011(A\u001d\u0002S\u0004/0L]\u0001Og";
        objectArray[53] = "r\u001cUt|nn\u0006W(fz~\u0005\u001c9brx\u0000Ft\u00c4";
        objectArray[54] = "j<f\u0001Hyv&d]Rmf%/LVe` u\u0001Sau\"/JLik:r\u0001]mh+/\u055b";
        objectArray[55] = ",p\b6(V,p\u001fj$Y6;\u001ft$L1JN.}\u000f";
        objectArray[56] = "DI`$]wXSbxGcHP)iCkNUs$Fo[W)oYgEOt$HcF^)\u00e6";
        objectArray[57] = "{|>#\u007f+{|)\u007fs$a7)as1fFx>*p";
        objectArray[58] = "R~d\\\u0005iNdf\u0000\u001f}^g-\u0011\u001buXbw\\\u0016lT\"p\u000b\u0004hXa-;%sImw\u001b\u0018rpmm\u0013\u0010yO";
        objectArray[59] = "T\u001a =\u001b\u0018H\u0000\"a\u0001\fX\u0003ip\u0005\u0004^\u00063=\b\u001dRF4j\u001a\u0019^\u0005iZ:\bI\u001e\"a:\u0019Z\u001c\"";
        objectArray[60] = "A9\u001b~\u0013^A9\f\"\u001fQ[r\f<\u001fD\\\u0003YcH";
        objectArray[61] = "\"\u0002HC\"\u0001>\u0018J\u001f8\u0015.\u001b\u0001\u000e<\u001d(\u001e[C1\u0004$^}\u0018#\u001c(\u0002g\f3\u001f\f f";
        objectArray[62] = "\u001f-S-?:\u001f-Dq35\u0005fDo3 \u0002\u0017\u00110f";
        objectArray[63] = ")!7s:b)! /6m3j 16x4\u001bqhn=";
        objectArray[64] = "\"i\u0011[V\u0010\"i\u0006\u0007Z\u001f8\"\u0006\u0019Z\n?STG\rA";
        objectArray[65] = "W(n*\t2K2lv\u0013&[1'g\u0017.]4}*\u001a7Qthg\u0018\"K)fv\bi[6`a\u00153\u0016\u0013Dm\u0003.V\u0017|h\u000f.h6h}\u001e5\u007f;da6(\\?";
        objectArray[66] = "j\f\u0004VEIv\u0016\u0006\n_]f\u0015M\u001b[U`\u0010\u0017VVLlP\u0016\f^PvP1\u0017C]q\u0017\f\u0016bHl\u0012\u0010";
        objectArray[67] = "%*";
        objectArray[68] = "C\u0017\u0001\u0003?\u0016H\u0018\u0010LW\u0016F\u0017\u0003";
        objectArray[69] = ",bX\"A00xZ~[$ {\u0011o_,&~K\"Z(3|\u0011\u029a";
        objectArray[70] = "z\u0007\u001bkT\u0002z\u0007\f7X\r`L\f)X\u0018g=]s\f";
        objectArray[71] = "\f?\u000e\u0001^6\f?\u0019]R9\u0016t\u0019CR,\u0011\u0005H\u001a\n";
        objectArray[72] = "Ox\u0011hErOx\u00064I}U3\u0006*IhRBWu\u0010";
        objectArray[73] = "\u0013L\u0012]tS\rD\b\u0012\u0016O\nY";
        objectArray[74] = ":R{Afu:Rl\u001djz \u0019l\u0003jo'h=[<";
        objectArray[75] = "\u0003\r$\u0000Re\u001f\u0017&\\Hq\u000f\u0014mMLy\t\u00117\u0000A`\u0005Q\"MCu\u001f\f,\\S>\t\u00117GTiB6\u000eGXy\u0002:-ZId\u0015";
        objectArray[76] = "S \u001c\u0000\u001bWS \u000b\\\u0017XIk\u000bB\u0017MN\u001a\\\u001eB\u0006";
        objectArray[77] = "\u0017{8(Y%\u0017{/tU*\r0/jU?\nA}3\u0005}";
        objectArray[78] = "c h'\u0015{c \u007f{\u0019tyk\u007fe\u0019a~\u001a-;A&";
        objectArray[79] = "O\u000fW\u000582O\u000f@Y4=UD@G4(R5\u0015\u0013mk";
        objectArray[80] = "MMO33JMMXo?EW\u0006Xq?PPw\n/g\u0010";
        objectArray[81] = "C\u0013C$ny_\tAxtmO\n\nipeI\u000fP$}|EOQ~u`_Om~yay\u0015Mfo";
        objectArray[82] = ",tU\u0001 \u001b,tB],\u00146?BC,\u00011N\u0010\u0018tK";
        objectArray[83] = "\u001e\u000b\u0011\u0013\u0000L\u0002\u0011\u0013O\u001aX\u0012\u0012X^\u001eP\u0014\u0017\u0002\u0013\u0013I\u0018W\u0003I\u001bU\u0002W!R\u0000U\u0015,\u0002T\u001eJ";
        objectArray[84] = "9\u001a5x\u001dp'\u0012/7Up=\u00187p\\k}+1|Wl0\u001a7|";
        objectArray[85] = "o$;4\u000b1q,!{d6w$4&";
        objectArray[86] = "\u001fXFR\r[jxM]\u001c\u0014\u000bvFV\u0018N\u007f";
        objectArray[87] = "}xX\u001781abZK\"%qa\u0011Z&-wdK\u0017\u040c";
        objectArray[88] = "\u0016yo\u000e\u0012*\ncmR\b>\u001a`&C\f6\u001ce|\u000e\u0001/\u0010%mV\u00051\rx&W\u000f-\u0015o&e\u0016:\u0017\u007fMN\u00146\rr";
        objectArray[89] = " \u001d }Z\\<\u0007\"!@H,\u0004i0D@*\u00013}IY&A56FM*\u001di\u001azL!\u000b\"!M[|+";
        objectArray[90] = "\u0011[\u0013M'E\rA\u0011\u0011=Q\u001dBZ\u00009Y\u001bG\u0000M4@\u0017\u0007\u0007\u0006!D\u0017G\u0013M\u0016_\u0012F\u000600D\n@\u001a\u0004";
        objectArray[91] = "`\u0005\u0001?b\u000f|\u001f\u0003cx\u001bl\u001cHr|\u0013j\u0019\u0012?q\nfY\u0003gu\u0014{\u0004Hcu\u0014k\u0012\u0014?U\fj\u0019\u0012Cu\u0014k\u0012\u0014\"T";
        objectArray[92] = "\u0007=U=$-\u0007=Ba(\"\u001dvB\u007f(7\u001a\u0007\u0015&qs";
        objectArray[93] = "\u0016\u0010\u000f.~E\u000b\u0005W\f?H\u0013\u0003";
        objectArray[94] = "*d1\u00064{\u0003]-\u001c6'\u0019I=\u001f}6\u001eZ;Z 0\u0005\\7\u001a4{\"M*\u0000:;\u0016\u0013";
        objectArray[95] = "CQA#\u0006-_KC\u007f\u001c9OH\bn\u00181IMR#\u0015(E\r@h\u0015,YQC#\u00197HVJhZ\u0015CGSa\u0011\u001bMWCj\u001b*U";
        objectArray[96] = "d. Tg/z&:\u001b//`,\"\\&4 \r9Z%?o!\u0005@9*b&3G";
        objectArray[97] = "\u0003d#%\u0017\u0006\u001f~!y\r\u0012\u000f}jh\t\u001a\tx0%\u043a";
        objectArray[98] = "\u0014H$U\u001b\u0005\bR&\t\u0001\u0011\u0018Qm\u0018\u0005\u0019\u001eT7U\u0000\u001d\u000bVm\u01d3";
        objectArray[99] = "%B]+\u0006E;JGdNE!@_#G^a`D$[E\"FY";
        objectArray[100] = "3O\t#kC\u001av\u00159i\u001f\u0000b\u0005:\"\u000e\u0007q\u0003\u007f\u007f\b\u001cw\u000f?kC;f\u0012%e\u0003\u000f8";
        objectArray[101] = "\u0017XBI`]\u000bB@\u0015zI\u001bA\u000b\u0004~A\u001dDQIsX\u0011\u0004V\u001ea\\\u001dG\u000b.TA\u001dFA5wO\u0011YQ\u0015k\f9IF\u0002a[\u0017X";
        objectArray[102] = ".)\u0012Nf\u000f23\u0010\u0012|\u001b\"0[\u0003{\b$u\u0000\u0014}\u00162u6\u000fx\u00153\u000e\u0001\tx\t";
        objectArray[103] = "\u001d3-.K7\fh|;/\u0017t;!qIuD}}6_3tko$C.\u0017},:CK";
        objectArray[104] = "%?o$gZ!<in\\\u020b\u001f<73:Ks96;m";
        objectArray[105] = "3UU#pIuT\u0003zl*Ao \rFv\n\u0011\u0018wkUiW\u0019!2I";
        objectArray[106] = "xH7\rvFk@h\u0006\u000b\u0013nB!\u001fq\u0019oH\u0015\u0011v\u0012mJY\u0007r\u0014oM$\u0014wGu'(\u0019e\u0003t\u0019;\u0011:\b\t";
        objectArray[107] = "s\u0019xR \u00188Oj\u000ePEnZe\u000e<w8\u001f9Vo >\u001abP Y8Tf\u000fP";
        objectArray[108] = "\u0010Fo\u0016QOK\u001afFNr\u0352|qJ\u000b\u0011DLy\u0004\u0005I)";
        objectArray[109] = "\u0011\u000b\u0007\u007f,A\u0003\u000b\n1FJ\u0016\u001b\u0007)*xG^Vr|/F[\u0000w6V@\u0015\u0004(F";
        objectArray[110] = "\u00144\u0005Wr\u0003\u0007<]R\u0016\u025bf9\r\u0016u\u000fV1C\u0018-bZ+S\u0015+Y^?\u0002\u0014\u0016[^j@\u0013w\u0000\u0018m[T\u0016";
        objectArray[111] = "!P<'\f\u0013=\u000e%#0X-\u0015\u001d)KB*\b')LR@P>9R\u001a\"\u000b)w@@@\bz7_\u001fp\u0014$.[#";
        objectArray[112] = "a\u007f \u000bX-`8\u007fGi,m$#\u001a\u0000 T*#\n\u0004F6>(KT}2*yJi";
        objectArray[113] = "6K]$O\u0003o@V{vRn\u0016Hq!\u00054F\u0015\u001d\u001dN?\u001a\u0015-\u0010\u00022\u001b";
        objectArray[114] = "y2D*p12oE\"-W\u0209\nUxv4-:]6xl@6G&uj{2SwtW|wUutlxc\u0004tI<2:[py1~7ZI'4=4G$'>%z:";
        objectArray[115] = "i\u0005)6|)m\u0006/|G\u0386SRv:y$>R|\"7Yn\u0000r~7 hNv!GimV*\u007fz:,F*G";
        objectArray[116] = "Kk-A,jKk*KM8K\u007f2D\u001af\u0010\"o(v+OnlI<9L+";
        objectArray[117] = "m=\t|\u001f\\6e\u0002(!|U\u0005u\u0019!Smd\r}L\b5oY";
        objectArray[118] = "\u001b\u00004\u0006'&\u000fF:\u0013C4\u0014U3\u001a\u001b!\u000eE=\rCuIYi\u0011:s\u0007]6a\u007f5\u001a\u0002mZ{!K\u0003P";
        objectArray[119] = "/(<y\u000efz*l\u0012\nn84b~89\u007fo?+oh6dd+_ezie\u0012";
        objectArray[120] = "!)\u0007't\"i0\u001e$6Yw>\u001e\u0007o%b2\u0012\u0019z0s0b{|\"`)\u0005'i0thb";
        objectArray[121] = "SUy\"4NR\u0012&n\u0005[Q\rc3BK8Uc19\u0018\u0003Qw`8%SUy\"4NR\u0012&n\u0005";
        objectArray[122] = "e\u0016\ng\r\u0012&\u001a\u0002t\u000b#2G\u0003a\\ta\u0016V50\u001alB\f8\u0001Y`J\u001f>";
        objectArray[123] = "\u001eZ \u001f\u001c4\u0000\f(Nv)\u001d[*A\u001bUJ\n/\u001aNh\u0019K?\u001av";
        objectArray[124] = "f8fz\u001btzf!d*\u0296\nagm\u0016-1es<\u0017\u0010";
        objectArray[125] = "}q(\ts?b %\u000f\u0019b`m'TuP0.\u007f\f\u0019>=`~\n&g6k!3ru=p~\u0003\u007f90qG";
        objectArray[126] = "B\u0015N\u0000d\u0000LI\u0018\u0006X\u04a2'@\u0014U;U\u0017HZ[c8\u001bRJVe\u0003\u001fF\u001bWX";
        objectArray[127] = "_plSDw\u0001r=V)0Qv)\u0002RN@p-\u001e\u0010<^yn\t)";
        objectArray[128] = "f:qRT;hf'Th\u052c\u0003p%ESs;;sW\u000f\u0003s`u\u0002\u0002;l1x\u0004h";
        objectArray[129] = "386\u000bLl7;0Aw\u0164\t;n\u001c\u0011}e>o\u0014F";
        objectArray[130] = ":V\u0007/ R&\b\u001e+\u001c\r6\u00134!g\u001a?\u0006\t\u001eu\u0006&\u0002x p\u001d!\u0010\u001c}~\t9o";
        objectArray[131] = "\u0000\u0002\f\u000fxy\u001b\u0017\u001cTH^#.#u\u001fF\",/1-s\u000bLRK6f\u001b\u0017";
        objectArray[132] = "\u001a@ 1*)Q\u00162mZ|\u0013\u00024n!\u0011T\u000f7wdnWF\"2Z-\u0017\u0010a7a)\u0003A`\n";
        objectArray[133] = "\u0018P\ba{E\u001e\u0010VkG\u0018\u000e\u0011\u001a\u0001y\u000e\t\u001cX~zG\u001cYf";
        objectArray[134] = "\u00010\u0007S&h\u00053\u0001\u0019\u001d\u0209;5FM!%\u00001R\u001c \u0018";
        objectArray[135] = "Q\bpp\u001aT\n\u0003m.\u0006.\u0013\u001cvN\u0007C\r\u001cQc\u0001EhMw}[\u0013SIc,Z.Q\bpp\u001aT\n\u0003m.\u0006.";
        objectArray[136] = "\u0003\u001fT4A^\u0007\u001cR~z\u01aa9\u001c\f#\u001cOU\u0019\r+K";
        objectArray[137] = ">9t\u0014\u000ew8i}\u0000\u0018Ghjl+\u0003;n{q\u0016\u0002\u0002nay\u001e\t=\u0007>,\b\u0007.;8a\tT-\u0007";
        objectArray[138] = "\u001d2:_6@\u001brdU\n\u001b\u000fx\u0012Rz\u0007f?)P6F];=\u00017{";
        objectArray[139] = "o\u000e)lV\u001dk\r/&m\u0193U\rq{\u000b\f9\bps\\";
        objectArray[140] = "V5[}\u0018VBsUh|BUpRf|\b\u0006a\u0000\"A[Gq\u0000\u001a";
        objectArray[141] = "xT;\"Mf|W=hv\u0421B\u00026l\u0015{r\nxbM\u0016,\u000ezm\u000b{,\u0004b#v";
        objectArray[142] = "jR{D\u0014>bR=S\u001c\u0007-Q#C\b@=8.L\nk6[8\u000f\u0014kS\u0001-\u0002\u001fvj\t-D\b~S";
        objectArray[143] = "b\u0004E6hmf\u0007C|S\u04f6X\u0007\u001d!5|4\u0002\u001c)b";
        objectArray[144] = "\u0012$5\"\u0018d\u0018dy}hnE$\u001e-\flC$(,(fT2,:3eO$E}Tf\u0011(<{\u001abNX";
        objectArray[145] = "bZODX\u000b>\u0007LK\u001a{>\rVOA\u0017\fZ\u0014\u0015\u001fF[\\W@\u001aF`XC\u0011\u001b{";
        objectArray[146] = "8\u0000:>>v8X0-n\u0010d\u000e|18|V^=no\u0010<_gh/i:\u0011c7_";
        objectArray[147] = "\u0016I\"kL:\u0017\\0c\u001d^@M7C\u0017\"F\\*~\u0016%/\u0019{hIg\u0010@pc\u0016^\u0016I2)\u001dg\u0017\u001dv(H^";
        objectArray[148] = "\rY~>\u0013\u001b\tZxt(\u04247\u0001{0GW\u0007\u001d%)C";
        objectArray[149] = "XVKr\u0006`\u001c@W;a5HQpl\u0019'Y-Wz\f7FFL4\u001d;%";
        objectArray[150] = "cGUCwy}\u0011]\u0012\u001dy|uW\u0016r|jE0E`w;\u0014\u000bAt&:)";
        objectArray[151] = "@q@+tdEwEt \u000e\u001cs[(yb.%\u001fr%7yuUx\u007f7Ix\u0019u~\u000e\u0012l\u0017)'>\u001f \u001a(\u001ee\u000b.Fq.hG#GH'c\u0016d[3$cG|\\H";
        objectArray[152] = "g]\u000b8WDc^\rrl\u0527]\u001b\\uQ\u000bl\u0002MqR";
        objectArray[153] = "\f\u0019Ewp\f\u0004WK/\u001dY\u000eT\u001asqkZ\u0010@*!<^\u0014\u001d-mEXZ\u0019r\u001d";
        objectArray[154] = "o\u0016BJE>0\u0013\u0000\u000b[W\u001d<rp;n-\u0014GHR1(V\u0006V";
        objectArray[155] = "36\u00157\u001fh75\u0013}$\u0481\ta\u0017\"C|guQ,V";
        objectArray[156] = "w{fk\u0013mh1d\"rpee~~5`\f<?tK~u:qp\u0014\u000ew{fk\u0013mh1d\"r";
        objectArray[157] = "={\\tby:yW6\u0013)mydfw;m\u0005\u0004\u007fy;>z\u00076l~\u0000";
        objectArray[158] = "n6]P\u0016ck<^Wuu5:YFu.o=\u000f\u0004H}.-\u000f<";
        objectArray[159] = "\u0019/\rS<\u0004\u001d,\u000b\u0019\u0007\u01dc#/\u0001S>M\u001cv\nXa";
        objectArray[160] = "\u001b\u0011@:\u001fT\u001f\u0012Fp$\u0140!\u0012\u0018-BEM\u0017\u0019%\u0015";
        objectArray[161] = "\u001fe/G\u001b<I68\u0001q=Nd&\u0012&j\u00107{~HnV9.C\t4H8-";
        objectArray[162] = "pZi\u001c3W&\t~ZYV![`I\u000e\u0001~\u0006;%h\u0001<\u000b~\\5Y=U";
        objectArray[163] = "Z]t5]W\u000f_$^Y_MA*2k\t\b\u001dro<\u000f\rFt.E\tCB+^";
        objectArray[164] = "7\u001d\fKu%|\u001aL\u0018kHk\u001b\u000b\u0012c$YONJ;H7\u001b\u0018\bx34\u001bI\u0010\u007fH";
        objectArray[165] = "\u0016\r\u007f>9\u0017\u0012\u000eyt\u0002\u0265,[rpa\n\u001cS<~9";
        objectArray[166] = "j\u001ewGH\u0017n\u001dq\rs\u01edPFrI\u001c[`Z,P\u0018";
        objectArray[167] = "V|*}J-\u001ee3~\bV\u0000k3BU0\u0003k5uBVV\u007fvwA&\u0005ltzWV";
        objectArray[168] = "'zygO_||sbL-\u0182\u0004:|\bPg93lX\\.\u0004";
        objectArray[169] = "!\u007f,\u001c/Xb2,\\+c}-0G+\u000fO}v\u0018|\\\u0018ysYs[r+-\u001a6\u0011\u0018prMs[%#3]sc";
        objectArray[170] = ";`\u0013\u0010\n\u0006nbC{\u000e\u000e,|M\u0017<]i%\u0010{R\u0001< \u0015E\u0005\u001da}T{R\u0000jsK\u001dRX``\u001b{";
        objectArray[171] = "OsF\u0016QoKp@\\j\u0456up\u001e\u0001\f~\u0019u\u001f\t[";
        objectArray[172] = "p\u000046#H \u000e7>'\"(W'3)O\u0004W\")0O\tX\"\u000f'D5z0.0C$]\u0018('GI\u0001g>u\u001atR&.u\"";
        objectArray[173] = "78Niz;?r\\f\u0011\u007f9o\\Kvx5gQfxx5nV\rsfo6\u000e`(>db0m}{.vT0so6\t\u00003{;l4Srk;T";
        objectArray[174] = "PWE<W\u0010BWHr=\u0015^\\^`=N\u0004Q\u001a5\u0000\u001dEA\u001a\r";
        objectArray[175] = "\u001eQ\u0013C:M\u001aR\u0015\t\u0001\u0572$\u0017D\u000e<\u0002\u0015\u000eU\n?";
        objectArray[176] = "~#g3d]| i{2/(!{\u000f4J**|\"2I<L>,2L-&;*7\u0013yL";
        objectArray[177] = "\u0010Pq\u001c\u007f2\u0011Z~\u0010D\u00078rNm\u0002\u00004bW !'\u0017\u0017(N -\u0018\u001b";
        objectArray[178] = ".\u0011vq\"wj\u0007j8E\">\u0016Fm\"&00a`.-S\u0001~9$tc\f24%M";
        objectArray[179] = "O$f8>VIigk=j\u0017c[<0\t\u0017~p\u0012+j\u0006'b`'RMqp<WV\u000bw#flR\u001f&\"[";
        objectArray[180] = "D,J b&E&E,Y\u0016h\u0011iX\u001d\u0001!2S~esO3Yqi";
        objectArray[181] = "\n\t\u0005a\u0017\u0010\u0002\tCv\u001f)]\u0007^r\u001awZ\u0007Dvf@A\fU~\u0005V\u0002\u0012U\u001b";
        objectArray[182] = "C1R>G\u0005E|SmD9\u001bvo:IZ\u001bkD\u0014R9\u0014nVcST\u0014dN-.\u0005\u0007b\u0017`\u0015\u0001\u00133\u0016]";
        objectArray[183] = "_;B%d\u0013\n9\u0012Nk\u0017Y#\u0017\u00198G\u000by{rx\u0019\bz@vlH\t";
        objectArray[184] = ";BL@\u001fem\u0011[\u0006udjCE\u0015\"34\u0014\u001dy\u001ev2E@\u001cKtb";
        objectArray[185] = "},L4/-6z^h_{l~Uc\b/6#\t0_)p|\r2d-d-\f";
        objectArray[186] = "da~r[\tdkf<&\u0001g~c+J33=<|\u001ad32ru\u001f[j9y*&";
        objectArray[187] = "\u0015b\u001ek@\u0005\n(\u001c\"!\u0007\bd%zE\u001b\u0003\u0018F/F_\u001ea@aB\u0000n";
        objectArray[188] = "Ts\u0001!t6Qy\u0002&\u0017 \ft\u0010$v-\u0010\u0012R=}6UmQthsk.\u0011\"+vP*\u0005s*K";
        objectArray[189] = "\u0004KX\u0007\u0017\u007f\u0001JPPvhSS`\u0000\rrTNZ\u0000\nb>\u0016C\u0010\u0014*\\MT^\u0006p>\u0015Z\u0007\u0010rR\u0010[\u000fG\u0013";
        objectArray[190] = "g\u0012\u0013H'7|\u0007\u0003\u0013\u0017\bK)'1\u0017(r\fCFm3g\u001c\u0018";
        objectArray[191] = "k\u0005A\u001cft*\u0018\u0003\u00142\u001e<\u0005\u0013@fIoUG\u001c\n'0\bB\u001b4p,U\u001fZ";
        objectArray[192] = "p\\\u0012<[\u001bv\u0000\u000e:\u0003y\u02eb;\u000edFB9\u0003E2T\u001eI\u0007\u00034\u0007Dr\u0003\u0017e\u0006yp\u000b\u000fb\u0002F)\u0000\u0004=;";
        objectArray[193] = "Tl\u001co}\u0019Po\u001a%F\u0000n)_y#V\f/Ky?i\u0012*G{y\u000b\u0014>GgF";
        objectArray[194] = "r\fF\u0018d\u0010{\u000f\u0005\u00073*.\rA\u0003iF\u001cY\u0005\\2*r\u000bFZ\u007fG9\f\u0006\ta*r\u000bFZ\u007fG9\f\u0006\ta*r\u000eD\u0013u\u0010'\u0007S\u00002*w\u001dR_3\u0011s\t\u0003^\u000e";
        objectArray[195] = "z[P^|FsK\u0000R5{9I\u0005B~\u0007.^$Bh\u001f/$TSo\u0006}[W\u001azCCD\u0006\\\u007f\u0004'\u0019\bHg{zU\u0006J8C-J\u0014\u001dw{s\u001a\u0000\u001c=F [\u0010\u001c\u0005";
        objectArray[196] = "M\u000f^to\u0004I\fX>T\u0422w\u0006\\okLJU\u001d\u007fkt";
        objectArray[197] = "\u001a/NW3mGwO\tIqFjR\r%C\u001b-\tWId\u0014k\t\u001aq/ByUjpyDlN\u0011sy\u0015tIjpyNxK\u00131qGl]j";
        objectArray[198] = "vD]j\u000bC#F\r\u0001\u000fKaX\u0003m=\u001c&\u0003]1jMo\b\u00058Z@#\u0005\u0004\u0001";
        objectArray[199] = "BTtSf\u0010\t\u0002f\u000f\u0016M_\u0017i\u000fz\u007f\u000f[3Y\u0016\u0011_\u0004s\u0014m\u0012_Uk\u0013\u0016";
        objectArray[200] = "}\rq(\u001dA(\u000f!C\u0019Ij\u0011//+\u001a.MwCE@z@3'\u001aA(\u00140C";
        objectArray[201] = "Q6\u007f\u0013!!\u0002%}\u001e7Q\u0013\":897\u0005\u0010'\u0010$1h&4\u001344\u000b0w\r4QXq,C`l\u000b0<CX";
        objectArray[202] = "'JZ2\u0003y!\u0007[a\u0000Ec\u000eO8\u0016(D\u0011_8\u0016$y\u0010#?\t8 \u000bN?\u0003 nvJ#\u0005){\u0015\\`\u001b)\u001eF\u001d;U}#\u0015\\+UE";
        objectArray[203] = "M`\u00075q \u0019w\u000f${G3E$T9,\u0019j\u001b3m;\u0011{\u0011";
        objectArray[204] = "h#\u0000%\u0004~l \u0006o?\u03b2R X2Yo>%Y:\u000e";
        objectArray[205] = "\u0004xBH\u001cP\u0003zI\nm\u0006Uj\u007fN\u00074TzXR\u000b\u0000B\u0006\u001dC\u001cPEx\u001bY\u0006SC\u0006\u0014\r\u0007P\u0001;GL\u0017P9";
        objectArray[206] = "*\u001b!\u00036\u001c [m\\F\u0002}\u001b\u0011\u0006:\u0013y\u001d\n\u0005!\u0005\u0010Zm\u0006\u007f\ti\\#\u0002 y Y;^~Ds\u0018+^F";
        objectArray[207] = "\f{\u001eHn2Mf\\@:X[{L\u0014n\u000f\b+\u0018I\u0002aWv\u001dO<6K+@\u000e";
        objectArray[208] = "\u0013\u0002|Ie}H\ta\u0017y\u0007E\u0016zuqcW\u0016\\dR\u0007\u0017Ga\u0012h~\u0011\teM\u0018";
        objectArray[209] = "#fG8!yvd\u0017S%q4z\u0019?\u0017&t*Dc@ 5uBn{$!$CS";
        objectArray[210] = "f$\u0013:\n\rb'\u0015p1\u0565\\!R$\r@g%Fu\f}";
        objectArray[211] = "y%U7)%}&S}\u0012\u0396C!U!+%:'\u001b%t";
        objectArray[212] = "Vdt=\u0001\u0004\u0003f$V\u0005\fAx*:7Z\u0004$ri`\\\u0001\u007ft&\u0019ZO{+V";
        objectArray[213] = "]\u0010\u000e~RMANI`c\u01b31\u0018Hg\u001fBUI\u001eh\t)";
        objectArray[214] = "t}/\u0006P\u0000p~)Lk\u0446N+\"H\b\u001d~#lFPpr9|KVKv--JkL3+/JPH'z.w";
        objectArray[215] = "to+-p7!m{Ft?csu*Fl&+.F(b{q/wknsb)F!lu,*{r-e,\u0012";
        objectArray[216] = "c\u007f\u0016}\u0014|g|\u00107/\u012bY|NjIm5yOb\u001e";
        objectArray[217] = "D$7\u0006d\u001bN`<\u0000\u0014M$y1\u001an\u001e@$?\u000evaDu\"\u001fk\u0005\u0019{6\u0007\u0014";
        objectArray[218] = "l\u0006\u00144_qh\u0005\u0012~d\u0493V@CyY>gYR}Z";
        objectArray[219] = "dx]\u007f+J b\\dls<`~c0\t1\u001b\u001cx;B&\u007fCyi\u0016%\u001b\u0019a8O` \u001duiN]";
        objectArray[220] = "e\u00029g\u0006\"0\u0000i\f\u0002*r\u001eg`0y6E:\f\u000e5a\u0012eo\u0018v\u007f\u0012\u0000";
        objectArray[221] = "A&{# k\u0018-p|\u00191\u0015jj}u\u0003B*;'\"TA*0|'d\u0007vwjaTA&{# k\u0018-p|\u0019";
        objectArray[222] = "?l\u00122nM7\"\u001cj\u0003\u0018=!M6o*ie\u0017o8}maJhs\u0004k/N7\u0003";
        objectArray[223] = "\u001eJ-QG\u0004\u0017InN\u0010>BK*JJRp\u001fn\u0015\u001d>\u001eK9PQE\u001dKhHV>\u001eM-\u0013\\SUJm@B>";
        objectArray[224] = "D\t*m5x]\u0018.n\n(]\tl=o$]\u001e\u007f4\n\"IRwi:/\u0005_vPu\"\u0007_)al3\u0003\\\u0016";
        objectArray[225] = "S\u0004 \u007fF'\u0006\r7l\u0001\u001d\u0004\u000b4kQJSTi>\u0003\u001dS\u0004 \u007fF'\u0006\r7l\u0001";
        objectArray[226] = "9u]k\u0016l=v[!-\u046f\u0003v\u0005|K}os\u0004t\u001c";
        objectArray[227] = "85.{X>!$*xgt*\"L'\u001cn-?v'\u001b~Ggo7\u00056%<xy\u0017lG!yzZ0v8h~Y\u000f";
        objectArray[228] = "yy\u000f\u001f\u001en\"\u007f\u0005\u001a\u001d\u001c\u0388\u0007L\u0005\u0019x=u\u0017\u0003\u0013}>";
        objectArray[229] = "\u001aQG=)5CZLb\u0010dB\fRhG3\u0018\\\r\u0004):RX\u000f;p1Y\u0007";
        objectArray[230] = "\u000b\nK.R\u0018^\b\u001bEV\u0010\u001c\u0016\u0015)dG[MKz3\u0016\u0012F\u0013|\u0003\u001b^K\u0012E";
        objectArray[231] = "\u000eMr\u0014dE\u0015\u0003c\u0018\u0007N\u0001F_\u001e}O\u001aZy\u0005nJ)[g\u0004{.T@pE:\u0015PT!D\u0007";
        objectArray[232] = " >\rv\rx(p\u0003.`-\"sRr\f\u001fv7\n*\\H >\rv\rx(p\u0003.`";
        objectArray[233] = "wd'\u0019Ql59$Z)rh&,\u0000D\\c$\u0001\u0007Nxm\u00037\nU~V\"&\u000fHxr9,\u0005izh4/\u000eS\u0013d4+RC}v4&\u001c)";
        objectArray[234] = "{\u007f\f0E\u0014\u007f|\nz~\u012eA|T'\u0018\u0005-yU/O";
        objectArray[235] = "|%\u001ea~Iu&]~)s $\u0019zs\u001f\u0012p]%+s|\"\u001e#e\u001e7%^p{s";
        objectArray[236] = "\u0000S\u0004c\u0006\f\b\u001d\n;kY\u0002\u001e[g\u0007kVZ\u00030W<\u0000S\u0004c\u0006\f\b\u001d\n;k";
        objectArray[237] = "SM?\\8z\u0017\u00123\u0002\u0006\u04f0/J2D|yK\u0017<Pd\u0006OF!Ayb\u0012H5Y\u0006";
        objectArray[238] = "_!3\u001cU=Wk!\u0013>xQ\u007f,\u0003BoFK \u0004BcZ\u007f6x\u0007rM/1\u0006\u0001hW,7x\u000e<V/uE]}F/M";
        objectArray[239] = "ts\u0002a\u001ea'`\u0000l\b\u0011!pRq-v=\nT?Xr :\\qV*M6Fa[,v2R0Z\u0011qwT2Z*uc\u00053g,qm\u0002~\u001e*?i]\u000eW/'5\u00033\u0004n75;";
        objectArray[240] = "Z~Ns9\u000fR0@+TZX3\u0011w8h\fwI!o?R-I,9\u0006\f/\u0018)TP\u0004p\u0012}dXJ~J\u0010";
        objectArray[241] = "Hm\u007f\u0007Q5LnyMj\u043drn'\u0010\f$\u001ek&\u0018[";
        objectArray[242] = "N\u0016\u0010\u001a\u0002s\u001d\u0005\u0012\u0017\u0014\u0003\u001d\u0002F\u0014\u001d\u0003N\u0015R\r\u0001d\u0012\u0000@\u0019@\u0003GQCJC>\u0014\u0010SJ{";
        objectArray[243] = "g\u0018A\u0018\u0017:&\u0010H\f\u0001C7\u0019HvP34\b\u001a\tSz!M$J\u0013,bH\u001fN\u0007}cu";
        objectArray[244] = "/x\u0001k$r*r\u0002lGf|ul97em'\u0013:~p(\u0019Pz(3-\"Tny2\u0010";
        objectArray[245] = "Q\u0000\u000bee=\u000bX\u0019}c\u0001\u01d19\\'fj\u0016I\u0000zeeT9";
        objectArray[246] = "vZ\u0006GyJ=\f\u0014\u001b\t\u0017k\u0019\u001b\u001be%=\\GL0r:\u0018\u0014@4I>\fEA\t";
        objectArray[247] = "nI\u0005b5pjJ\u0003(\u000e\u02aeT\u001f\b,mmd\u0017F\"5\u0000dNS,6=7\u000fC,\u000e";
        objectArray[248] = "l]\t?\u0012Bh^\u000fu)\u0477V\nV3\u0017O;\n\\+Y";
        objectArray[249] = "!j(\u0001MW%i.Kv\u022d\u001bn(\u0017OWbhf\u0013\u0010";
        objectArray[250] = "T\b\\o@>P\u000bZ%{\u0088nPYa\u0014r^L\u0007x\u0010";
        objectArray[251] = "\u001bv\b<8,\\;Jk|^^~Qg{&K~Ugk/\"=Cx| KbF:=>\"9\u0004f9.[?Jbf^\u001b\u007fA}~7Dz\u0003<`^";
        objectArray[252] = "6\u000f\t:\u0019\u0005c\rYQ\u001d\r!\u0013W=/YmL\u0001axYm\u0002\thG\u0000f\tVQ";
        objectArray[253] = "\"\r\u0011o59w\u000fA\u0004115\u0011Oh\u0003fuL\u00119T3xNKid;6@\u0013\u0004";
        objectArray[254] = "v\u007faZAT~1o\u0002,\t`37]Wd'>4D\u0012\u001b$w!\u0001,Xd!b\u0004\u0017\\ppc9";
        objectArray[255] = "QYL6sV\u0002JN;e&\u0005F\u0019Y:\u0018\u0002\u001fMdiY\u0012\u001fu";
        objectArray[256] = "Z\u0015\u0002;oEPUNd\u001fN\u0001\u000f\u001e\u0018cM\u0005iI$z\\Z\b\u00036y\u0019`U\u000f6#\u001d[Q\u001bg\" \\\u0014\u001de\"\u001bX\u0000Ld\u001f\u001d\\\u000eK)f\u001b\u0012\n\u0014Y";
        objectArray[257] = "N8\u001d\u0012\\i\u0005?]AB\u0004\u0012>\u001aKJh j^\u001a\u0013\u0004\u001c!VJ\u00144\u0011m[K-o\u0005c\u0007\u0012\u001dbIn\u0006+FvG2_\u001bK:J3f\u0012F\u007fN\"\u000bYA?\u001d<f";
        objectArray[258] = "8g\u001e\u007f)49c\u0018&,_dj\u0001{\"3V=A&|b\u0001hL$&21`\u0002*~_";
        objectArray[259] = "n!~ex\u0016j\"x/C\u02f0T\"&r%\u00078''zr";
        objectArray[260] = "\u0010 ]\u0018nS[vOD\u001e\u000e\rc@Dr<[&\u001c\u001c/k]#G\u001an\u0012[mCE\u001e";
        objectArray[261] = "\u007f[{n\u00161;Mg'qjy{}k\u001ah\u0002\u001c|yM69\u0018h(L\u000b";
        objectArray[262] = "~\tabK>oR0w/\u03d5\u0017\u0001av\u0016{(Xj}IB~J>kJ!h\t k/";
        objectArray[263] = "\ni9lf\bKa0xpqRx1xv\rT~\\y.\u001fS8g\u007fnAY\u0004";
        objectArray[264] = "o\u001c\u0000vK>k\u001f\u0006<p\u026bU\u001f\u0005;\u0001u%\u001b\u0006=K";
        objectArray[265] = "(y\b`xh,z\u000e*C\u0188\u0012.\nu$||:L{1";
        objectArray[266] = "%=g\u0012dWp?7y`_2!9\u0015R\ruxnH\u0005\u000b~0g@:Ru;8y";
        objectArray[267] = "\u000f\u0010~\b\u0018\u0018\t]\u007f[\u001b$KTk\u0002\rIlK{\u0002\rEQJ\u0007\u001bNY\r\\?P\u0018KQ,n\u0019\u001eHSOxZ\u0000H6\u001c9\u0001N\u001c\u000bOx\u0011N$";
        objectArray[268] = "\u0013\u0015\\\u000f$XG\u0002T\u001e.?M\u0004]\u000f3VN~\fR2\u0006Z\u0007\n\u001c6Y*";
        objectArray[269] = "\u0018=X\u0014=M\u00021[\u0001DB\u0005?\\\u0001DG\u0013hZBtJ_e[{/^Q9\u0002K\"\u0012\\8;";
        objectArray[270] = "<w3D\u0016p8t5\u000e-\u0248\u0006tkSKajqj[\u001c";
        objectArray[271] = "4^W|\f[j\u0019I:\u0015&b\u000eE_\u0001O|\u000eCWeM\u007fSX>U@3^Y\u0007";
        objectArray[272] = "L\u001d[;\u0017\u0011\u000f\u0011S(\u0011 \u001bLR=FwH\u001d\u0006a*\u0019EI]d\u001bZIANb";
        objectArray[273] = "\u007fo.09[?pk=u?)f-\u001eoC'w0>r?\u007fna?i\u0006?fm)0?\u007ff4=pF>n=)f?";
        objectArray[274] = "Me\u000f\u0002\u001e\u0018\u0016c\f\u0007\rs\u001d{9\u0004\u0019\u000ft9\u001b\u0002X\u0012\u0014~\u0016\\X\u001ft9\u0010\u0000\f\n\rx\u0018\t\u0018\u001ct";
        objectArray[275] = "f\nl\u0010\u0012ThV:\u0016.\u016d\u0003_6EM\u00013WxK\u0015l?MhF\u0013W;Y9G.";
        objectArray[276] = "N[ UiJR\u0005gKX\u0286\"R9Q \u001fFNg\u0016>";
        objectArray[277] = "3\u0014veAP7\u0017p/z\u048d\t\u0012+y\u0016Ct\u0017!z\u0011";
        objectArray[278] = "&l\u0004`r\u0011\"o\u0002*I\u0440\u001co\\w/\u0000pj]\u007fx";
        objectArray[279] = "!&\u001d\u0016z~%%\u001b\\A\u0472\u001b%E\u0001'ow D\tp";
        objectArray[280] = "\u001f.'Wl\t\u001a//\u0000\r\u001eH6\u0001Pa\tH,A\rp\n\u0019wz\td[\u0018J{Uk\u0003D&~TcT%";
        objectArray[281] = "q\u007f[R[,jjK\tk\u001f_St2&Vq\u007f[R[,jjK\t";
        objectArray[282] = "2,dPP\u001fsvzQS\"n|a\u0000[N\\+,Y\f\"{qrZV\u001ad \u007f\\<R4l&\u0010\u0004\u0019b~z`\f\u001ca.%]_]q.\u001d";
        objectArray[283] = "\u0001Iv;c%\u001d\u0017o?_r\u0006;i=9z\rp0+:t\t\u0001k=a$\u0005phm z\\@t39~`";
        objectArray[284] = "U2Yj|f\u0006![gj\u0016\u0017&\u001cIhn\u0010+<h~jlw\u001dj9+Ws\t;8\u0016\\u\n:=+\u000f4\u001a:\u0005";
        objectArray[285] = "'S\u0010uF\u0019\"MPsS&qFW][Z\u007fWZ\u0010M\u0019c\u0010[(\u0006OqL+";
        objectArray[286] = "\u001221\u000b0N\u001a|?S]\u001b\u0010\u007fn\u000f1)D;4Ve~@?iQ-\u0007Fqm\u000e]";
        objectArray[287] = "\u0004{gpN&\u001ewde7.\u0017e\u0004tEw\u001c'4y\tz\u001d\u001eom\u0007&D.b!\n'}";
        objectArray[288] = "\n.#/GeKv9~~r\u0014'&9~r\u0002~\"xN\u007fNs#A\u0015k@/zq\u0018'M.C*\f)\u0011ws'@$\u0010N(3NxI~%\u007fCyp";
        objectArray[289] = "R66\n\u0019X\fq(L\u0000%\u0004f$)\u0014L\u001af\"#pN\u0019;9H@CU68q";
        objectArray[290] = "Z\u001c\u001b3\tv^\u001f\u001dy2\u00f1`\u001c^8P{\u001aGU%\u000eg";
        objectArray[291] = "u}\t\u0003H^q~\u000fIs\u0545O*V\u000fMS\"*\\\u0017\u0003.rxRK\u0003Wt6V\u0014s\u001eq.\nJNM0>\nr";
        objectArray[292] = "cO\u00122w\u0015gL\u0014xL\u0382Y\tE\u007fqZh\u0010T{r";
        objectArray[293] = "hAvaLclBp+w\u02b4RG+}\u001bp/B!~\u001c\u0013";
        objectArray[294] = "33Zl\u001e8xn[dC^\u01d9\u000bJlZ`wfJfB.\n2\u0014kEc;q\u0018cVe\n7Y`\u001bc13M1\u001a^6vK3\u001ae2b\u001a2'c6l\u001d\u007f^exhB\u000f\u001b#e7\u00194\u001f746$";
        objectArray[295] = "\u00012@H|Q\u00132M\u0006\u0016Z\u0006\"@\u001ezhWg\u0011B)?\u00012@H|Q\u00132M\u0006\u0016";
        objectArray[296] = "9\u0006\u0007U4@l\u0004W>0H.\u001aYR\u0002\u0018bC\u0002>>Wb\u001b\u0007\u000e3\u001bo\u001a>U'\u00153C\u000eXk\u00182zULeDkJX\u0000hERJ\u0000Tj\u001do\u0019ADj%";
        objectArray[297] = "A\u001a7\u0005m3D\u00104\u0002\u000e/\u0002\u0016 \u0000r)\u0004{!X`.B@'\u0018>$~";
        objectArray[298] = "\n_UOwh_]\u0005$xl\fG\u0000s-<]\u001fl\u001d)mZ@W^dm\u001aD";
        objectArray[299] = "q|HU4\u001c:*Z\tDAl?U\t(s;x\u000eWt$j1\u0005\u000f}\u0014g}\b\u000eD";
        objectArray[300] = "]j6p0\u0018Cq1)\n\u001cH\n;,g@Iem\u007fp\u0006";
        Object[] objectArray2 = objectArray;
        objectArray[301] = "\tw\u00168\u001c0\u000f'\u001f,\n\u0000_$\u000e\u0006\u001bzN$\b\u0006\niL$rdKnK \u000f:\fp\r9r";
    }

    private static Class calcClass_557(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoSurround.calcInt_748(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoSurround.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1671(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1672(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1673(long l, long l2) {
        int n = AutoSurround.calcInt_748(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoSurround.calcClass_557(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoSurround.calcClass_557(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoSurround.calcField_1671(clazz3, string2, clazz2)) != null) {
                    AutoSurround.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoSurround.calcField_1672(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoSurround.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoSurround.calcClass_557(703384093012176L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1671(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1672(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1673(long l, long l2) {
        int n = AutoSurround.calcInt_748(l, l2);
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
                clazz3 = AutoSurround.calcClass_557(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoSurround.calcClass_557(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoSurround.calcMethod_1671(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoSurround.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoSurround.calcClass_557(703384093012176L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoSurround.calcMethod_1672(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoSurround.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoSurround.calcClass_557(703384093012176L, 0L);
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

    private static MethodHandle calcMethodHandle_557(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00df' || c == '\u00a2' || c == '\u00dc' || c == '\u00c4') {
                field = AutoSurround.calcField_1673(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00df' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoSurround.calcMethod_1673(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_745(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoSurround.calcMethodHandle_557(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_838(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_666_init() {
        return AutoSurround.calcCallSite_838(MethodHandles.lookup(), "\u00fb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)[Lnet/minecraft/BlockPos;", null));
    }

    private static /* synthetic */ BlockPos[] plainSite_666(Object object, boolean bl, long l, long l2) {
        return BlockPosUtil2.calcclass_2338Array_1((BlockPos)object, bl);
    }

    private static /* synthetic */ CallSite plainSite_667_init() {
        return AutoSurround.calcCallSite_838(MethodHandles.lookup(), "\u00fb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)[Lnet/minecraft/BlockPos;", null));
    }

    private static /* synthetic */ BlockPos[] plainSite_667(Object object, boolean bl, long l, long l2) {
        return BlockPosUtil2.calcclass_2338Array_1((BlockPos)object, bl);
    }

    private static /* synthetic */ CallSite plainSite_668_init() {
        return AutoSurround.calcCallSite_838(MethodHandles.lookup(), "\u00fb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)[Lnet/minecraft/BlockPos;", null));
    }

    private static /* synthetic */ BlockPos[] plainSite_668(Object object, boolean bl, long l, long l2) {
        return BlockPosUtil2.calcclass_2338Array_1((BlockPos)object, bl);
    }

    private static /* synthetic */ CallSite plainSite_670_init() {
        return AutoSurround.calcCallSite_838(MethodHandles.lookup(), "\u00fb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)[Lnet/minecraft/BlockPos;", null));
    }

    private static /* synthetic */ BlockPos[] plainSite_670(Object object, boolean bl, long l, long l2) {
        return BlockPosUtil2.calcclass_2338Array_1((BlockPos)object, bl);
    }

    private static /* synthetic */ CallSite plainSite_671_init() {
        return AutoSurround.calcCallSite_838(MethodHandles.lookup(), "\u00fb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)[Lnet/minecraft/BlockPos;", null));
    }

    private static /* synthetic */ BlockPos[] plainSite_671(Object object, boolean bl, long l, long l2) {
        return BlockPosUtil2.calcclass_2338Array_1((BlockPos)object, bl);
    }

    private static /* synthetic */ CallSite plainSite_672_init() {
        return AutoSurround.calcCallSite_838(MethodHandles.lookup(), "\u00fb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)[Lnet/minecraft/BlockPos;", null));
    }

    private static /* synthetic */ BlockPos[] plainSite_672(Object object, boolean bl, long l, long l2) {
        return BlockPosUtil2.calcclass_2338Array_1((BlockPos)object, bl);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoSurround.class, "calcObject_744", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoSurround.class, "calcInt_747", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoSurround.class, "calcObject_745", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

