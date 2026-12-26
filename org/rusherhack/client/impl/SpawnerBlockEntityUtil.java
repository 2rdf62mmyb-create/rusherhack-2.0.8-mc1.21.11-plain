/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.equine.AbstractChestedHorse;
import net.minecraft.world.entity.animal.equine.Donkey;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BedBlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.entity.SkullBlockEntity;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.world.level.block.entity.TheEndPortalBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.IOUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class SpawnerBlockEntityUtil
extends ToggleableModule {
    private final NumberSetting<Integer> numberSetting;
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Integer> numberSetting_1;
    private final Timer timer;
    private static final File CONST_1972;
    private final BooleanSetting booleanSetting_1;
    private boolean boolValue;
    private final NumberSetting<Integer> numberSetting_2;
    private static final File CONST_1976;
    private final BooleanSetting booleanSetting_2;
    private final Timer timer_1;
    private final BooleanSetting booleanSetting_3;
    private final NumberSetting<Integer> numberSetting_3;
    private final NumberSetting<Integer> numberSetting_4;
    private final NumberSetting<Integer> numberSetting_5;
    private final NumberSetting<Integer> numberSetting_6;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final NumberSetting<Integer> numberSetting_7;
    private final NumberSetting<Integer> numberSetting_8;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private static /* synthetic */ boolean lambda$onChunkLoad$1(BlockEntity class_25862, BlockEntity class_25863) {
        long l = longValue ^ 0x58DE8E202A34L;
        String[] stringArray = FastBreak.getStringArray_12();
        BlockEntity class_25864 = class_25862;
        class_25862 = class_25863;
        class_25863 = class_25864;
        BlockEntity class_25865 = class_25862;
        BlockEntity class_25866 = class_25863;
        boolean bl = class_25865.method_11016().method_19455((Vec3i)class_25866.method_11016());
        long cfr_ignored_0 = 0x49D946560429776EL ^ l;
        boolean bl2 = 10 != 0;
        if (stringArray != null) {
            if (bl < bl2) {
                return (2 ^ 3) != 0;
            }
            boolean bl2 = false;
            bl2 = true;
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$onChunkLoad$0(BlockEntity class_25862) {
        return class_25862 instanceof SpawnerBlockEntity;
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue ^ 0x32BE5D6E9309L;
                String[] stringArray = FastBreak.getStringArray_12();
                SpawnerBlockEntityUtil spawnerBlockEntityUtil = object3;
                Object object3 = object;
                object2 = object = spawnerBlockEntityUtil;
                if (stringArray == null) break block2;
                Object object4 = object2;
                if (!((SpawnerBlockEntityUtil)object4).boolValue) break block3;
                Minecraft class_3102 = Globals.Minecraft;
                float f = 1.0f;
                float f2 = 1.0f;
                SoundEvent class_34142 = SoundEvents.EXPERIENCE_ORB_PICKUP;
                LocalPlayer class_7462 = class_3102.player;
                class_7462.method_5783(class_34142, f2, f);
                object2 = object;
            }
            int n = 2 & 5;
            Object object5 = object2;
            ((SpawnerBlockEntityUtil)object5).boolValue = n;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventChunkLoad(EventChunk$Load var1_2) {
        block156: {
            block154: {
                block155: {
                    block152: {
                        block153: {
                            block150: {
                                block151: {
                                    block148: {
                                        block149: {
                                            block146: {
                                                block147: {
                                                    block144: {
                                                        block145: {
                                                            block142: {
                                                                block143: {
                                                                    block140: {
                                                                        block141: {
                                                                            block121: {
                                                                                block120: {
                                                                                    var2_4 = SpawnerBlockEntityUtil.longValue ^ 115643156363703L;
                                                                                    var4_5 = FastBreak.getStringArray_12();
                                                                                    var17_7 = var5_6 = this;
                                                                                    v0 = var17_7.timer.passed(1000.0);
                                                                                    if (var4_5 != null) {
                                                                                        if (v0 == 0) {
                                                                                            return;
                                                                                        }
                                                                                        v0 = 0;
                                                                                    }
                                                                                    var1_3 = v0;
                                                                                    var14_8 = 3 & 4;
                                                                                    var13_9 = 2 & 5;
                                                                                    var7_10 = 2 & 5;
                                                                                    var8_11 = 2 & 5;
                                                                                    var9_12 = 3 >> 2;
                                                                                    var10_13 = 3 >> 2;
                                                                                    var11_14 = 3 ^ 3;
                                                                                    var12_15 = 2 & 5;
                                                                                    var6_16 = WorldUtils.getBlockEntities((boolean)(2 & 5)).iterator();
                                                                                    block0: while (true) {
                                                                                        v1 = var6_16;
                                                                                        while (v1.hasNext()) {
                                                                                            block138: {
                                                                                                block139: {
                                                                                                    block136: {
                                                                                                        block137: {
                                                                                                            block134: {
                                                                                                                block135: {
                                                                                                                    block132: {
                                                                                                                        block133: {
                                                                                                                            block128: {
                                                                                                                                block129: {
                                                                                                                                    block131: {
                                                                                                                                        block130: {
                                                                                                                                            block126: {
                                                                                                                                                block127: {
                                                                                                                                                    block124: {
                                                                                                                                                        block125: {
                                                                                                                                                            block122: {
                                                                                                                                                                block123: {
                                                                                                                                                                    this = var6_16.next();
                                                                                                                                                                    var20_18 = var5_6;
                                                                                                                                                                    v2 = ((Boolean)var20_18.booleanSetting_6.getValue()).booleanValue();
                                                                                                                                                                    if (var4_5 == null) break block120;
                                                                                                                                                                    if (var4_5 == null) break block122;
                                                                                                                                                                    if (v2 == 0) break block123;
                                                                                                                                                                    v3 = this instanceof BedBlockEntity;
                                                                                                                                                                    if (var4_5 == null) break block122;
                                                                                                                                                                    if (v3 != 0) {
                                                                                                                                                                        4 ^ 5;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                var23_19 = var5_6;
                                                                                                                                                                v3 = ((Boolean)var23_19.booleanSetting_1.getValue()).booleanValue();
                                                                                                                                                            }
                                                                                                                                                            if (var4_5 == null) break block124;
                                                                                                                                                            if (v3 == false) break block125;
                                                                                                                                                            v3 = this instanceof TheEndPortalBlockEntity;
                                                                                                                                                            if (var4_5 == null) break block124;
                                                                                                                                                            if (v3 != 0) {
                                                                                                                                                                3 & 5;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        var26_20 = var5_6;
                                                                                                                                                        v3 = (Integer)var26_20.numberSetting_2.getValue();
                                                                                                                                                    }
                                                                                                                                                    if (var4_5 == null) break block126;
                                                                                                                                                    if (v3 == 0) break block127;
                                                                                                                                                    v3 = this instanceof ShulkerBoxBlockEntity;
                                                                                                                                                    if (var4_5 == null) break block126;
                                                                                                                                                    if (v3 != 0) {
                                                                                                                                                        ++var13_9;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                var29_21 = var5_6;
                                                                                                                                                v3 = (Integer)var29_21.numberSetting_3.getValue();
                                                                                                                                            }
                                                                                                                                            if (var4_5 == null) break block128;
                                                                                                                                            if (v3 == 0) break block129;
                                                                                                                                            v3 = this instanceof ChestBlockEntity;
                                                                                                                                            if (var4_5 == null) break block128;
                                                                                                                                            if (v3 == 0) break block129;
                                                                                                                                            var32_22 = var5_6;
                                                                                                                                            v4 = (Boolean)var32_22.booleanSetting_2.getValue();
                                                                                                                                            if (var4_5 == null) break block130;
                                                                                                                                            if (!v4) break block131;
                                                                                                                                            v4 = WorldUtils.getBlockEntities((boolean)(3 ^ 3)).stream().filter((Predicate<BlockEntity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onChunkLoad$0(net.minecraft.world.level.block.entity.BlockEntity ), (Lnet/minecraft/BlockEntity;)Z)()).anyMatch((Predicate<BlockEntity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onChunkLoad$1(net.minecraft.world.level.block.entity.BlockEntity net.minecraft.world.level.block.entity.BlockEntity ), (Lnet/minecraft/BlockEntity;)Z)((BlockEntity)this));
                                                                                                                                        }
                                                                                                                                        if (v4) {
                                                                                                                                            v1 = var6_16;
                                                                                                                                            continue;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    ++var7_10;
                                                                                                                                }
                                                                                                                                var35_23 = var5_6;
                                                                                                                                v3 = (Integer)var35_23.numberSetting_4.getValue();
                                                                                                                            }
                                                                                                                            if (var4_5 == null) break block132;
                                                                                                                            if (v3 == 0) break block133;
                                                                                                                            v3 = this instanceof EnderChestBlockEntity;
                                                                                                                            if (var4_5 == null) break block132;
                                                                                                                            if (v3 != 0) {
                                                                                                                                ++var8_11;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        var38_24 = var5_6;
                                                                                                                        v3 = (Integer)var38_24.numberSetting_7.getValue();
                                                                                                                    }
                                                                                                                    if (var4_5 == null) break block134;
                                                                                                                    if (v3 == 0) break block135;
                                                                                                                    v3 = this instanceof SkullBlockEntity;
                                                                                                                    if (var4_5 == null) break block134;
                                                                                                                    if (v3 != 0) {
                                                                                                                        ++var9_12;
                                                                                                                    }
                                                                                                                }
                                                                                                                var41_25 = var5_6;
                                                                                                                v3 = (Integer)var41_25.numberSetting_1.getValue();
                                                                                                            }
                                                                                                            if (var4_5 == null) break block136;
                                                                                                            if (v3 == 0) break block137;
                                                                                                            v3 = this instanceof SpawnerBlockEntity;
                                                                                                            if (var4_5 == null) break block136;
                                                                                                            if (v3 != 0) {
                                                                                                                ++var10_13;
                                                                                                            }
                                                                                                        }
                                                                                                        var44_26 = var5_6;
                                                                                                        v3 = (Integer)var44_26.numberSetting_5.getValue();
                                                                                                    }
                                                                                                    if (var4_5 == null) break block138;
                                                                                                    if (v3 == 0) break block139;
                                                                                                    v3 = this instanceof HopperBlockEntity;
                                                                                                    if (var4_5 == null) break block138;
                                                                                                    if (v3 != 0) {
                                                                                                        ++var11_14;
                                                                                                    }
                                                                                                }
                                                                                                var47_27 = var5_6;
                                                                                                v3 = (Integer)var47_27.numberSetting_8.getValue();
                                                                                            }
                                                                                            if (var4_5 != null) {
                                                                                                if (v3 == 0) continue block0;
                                                                                                v3 = this instanceof DispenserBlockEntity;
                                                                                            }
                                                                                            if (v3 == 0) continue block0;
                                                                                            ++var12_15;
                                                                                            if (var4_5 == null) break block0;
                                                                                            continue block0;
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                    v2 = 0;
                                                                                }
                                                                                var6_17 = v2;
                                                                                var0_1 = 2 & 5;
                                                                                var15_28 = WorldUtils.getEntities().iterator();
                                                                                block2: while (true) {
                                                                                    v5 = var15_28;
                                                                                    while (v5.hasNext()) {
                                                                                        var16_29 = var15_28.next();
                                                                                        v6 = var16_29 instanceof Donkey;
                                                                                        if (var4_5 != null) {
                                                                                            if (var4_5 != null) {
                                                                                                if (v6 == 0) {
                                                                                                    v7 = var16_29 instanceof Llama;
                                                                                                    if (var4_5 != null) {
                                                                                                        if (!v7) continue block2;
                                                                                                    }
                                                                                                } else {
                                                                                                    var50_30 = var5_6;
                                                                                                    v7 = (Boolean)var50_30.booleanSetting_5.getValue();
                                                                                                }
                                                                                            }
                                                                                            if (var4_5 != null) {
                                                                                                if (v7) {
                                                                                                    var53_31 = (AbstractChestedHorse)var16_29;
                                                                                                    v7 = var53_31.method_6703();
                                                                                                    if (var4_5 != null) {
                                                                                                        if (!v7) {
                                                                                                            v5 = var15_28;
                                                                                                            continue;
                                                                                                        } else {
                                                                                                            ** GOTO lbl-1000
                                                                                                        }
                                                                                                    }
                                                                                                } else lbl-1000:
                                                                                                // 3 sources

                                                                                                {
                                                                                                    v7 = var16_29 instanceof Donkey;
                                                                                                }
                                                                                            }
                                                                                            if (v7) {
                                                                                                ++var6_17;
                                                                                                if (var4_5 != null) continue block2;
                                                                                            }
                                                                                            ++var0_1;
                                                                                            if (var4_5 == null) break block2;
                                                                                            continue block2;
                                                                                        }
                                                                                        break block121;
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                v6 = var1_3;
                                                                            }
                                                                            if (var4_5 != null) {
                                                                                if (v6 != 0) {
                                                                                    2251138705588161449L ^ var2_4;
                                                                                    var5_6.setString("There is a bed");
                                                                                }
                                                                                v6 = var14_8;
                                                                            }
                                                                            if (var4_5 != null) {
                                                                                if (v6 != 0) {
                                                                                    7001944650451340525L ^ var2_4;
                                                                                    var5_6.setString("There is an end portal");
                                                                                }
                                                                                var56_32 = var5_6;
                                                                                v6 = (Integer)var56_32.numberSetting_2.getValue();
                                                                            }
                                                                            if (var4_5 == null) break block140;
                                                                            if (v6 <= 0) break block141;
                                                                            v6 = var13_9;
                                                                            if (var4_5 == null) break block140;
                                                                            var59_33 = var5_6;
                                                                            if (v6 >= (Integer)var59_33.numberSetting_2.getValue()) {
                                                                                8336232141948982197L ^ var2_4;
                                                                                v8 = new Object[3 & 5];
                                                                                v8[3 ^ 3] = var13_9;
                                                                                var5_6.setString(String.format("There are %d shulkers", v8));
                                                                            }
                                                                        }
                                                                        var62_34 = var5_6;
                                                                        v6 = (Integer)var62_34.numberSetting_3.getValue();
                                                                    }
                                                                    if (var4_5 == null) break block142;
                                                                    if (v6 <= 0) break block143;
                                                                    v6 = var7_10;
                                                                    if (var4_5 == null) break block142;
                                                                    var65_35 = var5_6;
                                                                    if (v6 >= (Integer)var65_35.numberSetting_3.getValue()) {
                                                                        2085432021907566003L ^ var2_4;
                                                                        v9 = new Object[4 ^ 5];
                                                                        v9[3 >> 2] = var7_10;
                                                                        var5_6.setString(String.format("There are %d chests", v9));
                                                                    }
                                                                }
                                                                var68_36 = var5_6;
                                                                v6 = (Integer)var68_36.numberSetting_4.getValue();
                                                            }
                                                            if (var4_5 == null) break block144;
                                                            if (v6 <= 0) break block145;
                                                            v6 = var8_11;
                                                            if (var4_5 == null) break block144;
                                                            var71_37 = var5_6;
                                                            if (v6 >= (Integer)var71_37.numberSetting_4.getValue()) {
                                                                2829646008333000676L ^ var2_4;
                                                                v10 = new Object[4 ^ 5];
                                                                v10[3 >> 2] = var8_11;
                                                                var5_6.setString(String.format("There are %d ender chests", v10));
                                                            }
                                                        }
                                                        var74_38 = var5_6;
                                                        v6 = (Integer)var74_38.numberSetting_7.getValue();
                                                    }
                                                    if (var4_5 == null) break block146;
                                                    if (v6 <= 0) break block147;
                                                    v6 = var9_12;
                                                    if (var4_5 == null) break block146;
                                                    var77_39 = var5_6;
                                                    if (v6 >= (Integer)var77_39.numberSetting_7.getValue()) {
                                                        3684555369305509933L ^ var2_4;
                                                        v11 = new Object[4 ^ 5];
                                                        v11[2 & 5] = var9_12;
                                                        var5_6.setString(String.format("There are %d skulls", v11));
                                                    }
                                                }
                                                var80_40 = var5_6;
                                                v6 = (Integer)var80_40.numberSetting_1.getValue();
                                            }
                                            if (var4_5 == null) break block148;
                                            if (v6 <= 0) break block149;
                                            v6 = var10_13;
                                            if (var4_5 == null) break block148;
                                            var83_41 = var5_6;
                                            if (v6 >= (Integer)var83_41.numberSetting_1.getValue()) {
                                                6197197999716140120L ^ var2_4;
                                                v12 = new Object[4 ^ 5];
                                                v12[3 & 4] = var10_13;
                                                var5_6.setString(String.format("There are %d spawners", v12));
                                            }
                                        }
                                        var86_42 = var5_6;
                                        v6 = (Integer)var86_42.numberSetting_5.getValue();
                                    }
                                    if (var4_5 == null) break block150;
                                    if (v6 <= 0) break block151;
                                    v6 = var11_14;
                                    if (var4_5 == null) break block150;
                                    var89_43 = var5_6;
                                    if (v6 >= (Integer)var89_43.numberSetting_5.getValue()) {
                                        934803445710933671L ^ var2_4;
                                        v13 = new Object[5 >> 2];
                                        v13[3 & 4] = var11_14;
                                        var5_6.setString(String.format("There are %d hoppers", v13));
                                    }
                                }
                                var92_44 = var5_6;
                                v6 = (Integer)var92_44.numberSetting_8.getValue();
                            }
                            if (var4_5 == null) break block152;
                            if (v6 <= 0) break block153;
                            v6 = var12_15;
                            if (var4_5 == null) break block152;
                            var95_45 = var5_6;
                            if (v6 >= (Integer)var95_45.numberSetting_8.getValue()) {
                                5623237397930053198L ^ var2_4;
                                v14 = new Object[4 ^ 5];
                                v14[5 >> 3] = var12_15;
                                var5_6.setString(String.format("There are %d dispensers", v14));
                            }
                        }
                        var98_46 = var5_6;
                        v6 = (Integer)var98_46.numberSetting_6.getValue();
                    }
                    if (var4_5 == null) break block154;
                    if (v6 <= 0) break block155;
                    v6 = var6_17;
                    if (var4_5 == null) break block154;
                    var101_47 = var5_6;
                    if (v6 >= (Integer)var101_47.numberSetting_6.getValue()) {
                        4960538104391535554L ^ var2_4;
                        v15 = new Object[3 >> 1];
                        v15[3 & 4] = var6_17;
                        var5_6.setString(String.format("There are %d donkeys", v15));
                    }
                }
                v16 = var5_6;
                if (var4_5 == null) break block156;
                var104_48 = v16;
                v6 = (Integer)var104_48.numberSetting.getValue();
            }
            if (v6 > 0) {
                var107_49 = var5_6;
                if (var0_1 >= (Integer)var107_49.numberSetting.getValue()) {
                    6160835391958180976L ^ var2_4;
                    v17 = new Object[5 >> 2];
                    v17[5 >> 3] = var0_1;
                    var5_6.setString(String.format("There are %d llamas", v17));
                }
            }
            v16 = var5_6;
        }
        var110_50 = v16;
        var110_50.timer.reset();
    }

    public SpawnerBlockEntityUtil() {
        block5: {
            long l = longValue ^ 0x69E5EDE55323L;
            String[] stringArray = FastBreak.getStringArray_12();
            long cfr_ignored_0 = 0x2CFA1B223F8A5F6L ^ l;
            long cfr_ignored_1 = 0x74447D70153AAC14L ^ l;
            super("BaseFinder", "AFK module to find bases/stashes with minimal effort", ModuleCategory.WORLD);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil = this;
            this.timer_1 = new Timer();
            SpawnerBlockEntityUtil spawnerBlockEntityUtil2 = this;
            spawnerBlockEntityUtil.timer = new Timer();
            SpawnerBlockEntityUtil spawnerBlockEntityUtil3 = this;
            long cfr_ignored_2 = 0x7940B04B9FE26580L ^ l;
            this.booleanSetting_4 = new BooleanSetting("Logger", (3 & 5) != 0);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil4 = this;
            long cfr_ignored_3 = 0x493F60CD6AAF5804L ^ l;
            this.booleanSetting_3 = new BooleanSetting("Notification", 3 >> 1);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil5 = this;
            long cfr_ignored_4 = 0x74B06FD63E3C435DL ^ l;
            this.booleanSetting_7 = new BooleanSetting("CensorCoords", (2 & 5) != 0);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil6 = this;
            long cfr_ignored_5 = 0x7F051BB4CD48C87BL ^ l;
            this.booleanSetting = new BooleanSetting("Sound", 5 >> 3);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil7 = this;
            long cfr_ignored_6 = 0x698725C3006D9A4L ^ l;
            this.booleanSetting_6 = new BooleanSetting("Beds", 3 >> 1);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil8 = this;
            long cfr_ignored_7 = 0x5A0911B16B7FE910L ^ l;
            this.booleanSetting_1 = new BooleanSetting("EndPortals", (2 ^ 3) != 0);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil9 = this;
            long cfr_ignored_8 = 0x4C93295F4B0E3600L ^ l;
            this.booleanSetting_2 = new BooleanSetting("IgnoreDungeonChests", (2 & 5) != 0);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil10 = this;
            long cfr_ignored_9 = 0x351A0E17E4259605L ^ l;
            long cfr_ignored_10 = 0x23B83B4F773D78E6L ^ l;
            this.numberSetting_2 = new NumberSetting<Integer>("Shulkers", 5, 3 >> 2, 100);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil11 = this;
            long cfr_ignored_11 = 0x7ABDF83E34C899B8L ^ l;
            long cfr_ignored_12 = 0x67B7D5437D612322L ^ l;
            long cfr_ignored_13 = 0x25C7158B38F3A23BL ^ l;
            this.numberSetting_3 = new NumberSetting<Integer>("Chests", 10, 2 & 5, 100);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil12 = this;
            long cfr_ignored_14 = 0x500C6B501BB5A226L ^ l;
            long cfr_ignored_15 = 0x43E9D58B2D6AA9B5L ^ l;
            this.numberSetting_4 = new NumberSetting<Integer>("EnderChests", 5, 3 ^ 3, 250);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil13 = this;
            long cfr_ignored_16 = 0x31CA9D3E15D897C8L ^ l;
            long cfr_ignored_17 = 0x25C7158B38F3A23BL ^ l;
            this.numberSetting_7 = new NumberSetting<Integer>("Skulls", 3 & 5, 2 & 5, 100);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil14 = this;
            long cfr_ignored_18 = 0x7CF1FB3D20B54D44L ^ l;
            long cfr_ignored_19 = 0x49D9776D67EC0E79L ^ l;
            this.numberSetting_1 = new NumberSetting<Integer>("Spawners", 3, 3 & 4, 10);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil15 = this;
            long cfr_ignored_20 = 0x7F8C0D90D5B9498DL ^ l;
            long cfr_ignored_21 = 0x2FDBAE266A734384L ^ l;
            this.numberSetting_5 = new NumberSetting<Integer>("Hoppers", 3, 5 >> 3, 300);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil16 = this;
            long cfr_ignored_22 = 0x3E79140C04A5F954L ^ l;
            long cfr_ignored_23 = 0x25C7158B38F3A23BL ^ l;
            this.numberSetting_8 = new NumberSetting<Integer>("Dispensers", 3, 3 ^ 3, 100);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil17 = this;
            long cfr_ignored_24 = 0x31DBF3CD08AC1C40L ^ l;
            long cfr_ignored_25 = 0x25C7158B38F3A23BL ^ l;
            this.numberSetting_6 = new NumberSetting<Integer>("Donkeys", 2, 3 >> 2, 100);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil18 = this;
            long cfr_ignored_26 = 0x6E97E4C959F1598CL ^ l;
            long cfr_ignored_27 = 0x25C7158B38F3A23BL ^ l;
            this.numberSetting = new NumberSetting<Integer>("Llamas", 2, 2 & 5, 100);
            SpawnerBlockEntityUtil spawnerBlockEntityUtil19 = this;
            long cfr_ignored_28 = 0x1AB4C284EAF86578L ^ l;
            this.booleanSetting_5 = new BooleanSetting("ChestRequired", (2 ^ 3) != 0);
            int n = 3 & 4;
            SpawnerBlockEntityUtil spawnerBlockEntityUtil20 = this;
            spawnerBlockEntityUtil20.boolValue = n;
            String[] stringArray2 = stringArray;
            if (stringArray2 != null) {
                if (!CONST_1972.exists()) {
                    CONST_1972.mkdirs();
                    try {
                        if (stringArray2 == null) break block5;
                        if (!CONST_1976.exists()) {
                            CONST_1976.createNewFile();
                        }
                    }
                    catch (Throwable throwable) {
                        long cfr_ignored_29 = 0x6EF5D0FFB1FC37D0L ^ l;
                        JsonConfigurationUtil.CONST_4230.error("Failed to create basefinder log!");
                    }
                }
                SpawnerBlockEntityUtil spawnerBlockEntityUtil21 = this;
                Setting[] settingArray = new Setting[5 >> 2];
                SpawnerBlockEntityUtil spawnerBlockEntityUtil22 = this;
                settingArray[3 & 4] = spawnerBlockEntityUtil22.booleanSetting_7;
                spawnerBlockEntityUtil21.booleanSetting_3.addSubSettings(settingArray);
                SpawnerBlockEntityUtil spawnerBlockEntityUtil23 = this;
                long cfr_ignored_30 = 0x46DF6A53EE9E8C46L ^ l;
                Setting[] settingArray2 = new Setting[15];
                SpawnerBlockEntityUtil spawnerBlockEntityUtil24 = this;
                settingArray2[3 ^ 3] = spawnerBlockEntityUtil24.booleanSetting_3;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil25 = this;
                settingArray2[5 >> 2] = spawnerBlockEntityUtil25.booleanSetting;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil26 = this;
                settingArray2[2] = spawnerBlockEntityUtil26.booleanSetting_6;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil27 = this;
                settingArray2[3] = spawnerBlockEntityUtil27.booleanSetting_1;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil28 = this;
                settingArray2[4] = spawnerBlockEntityUtil28.booleanSetting_2;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil29 = this;
                settingArray2[5] = spawnerBlockEntityUtil29.numberSetting_2;
                long cfr_ignored_31 = 0x1016C19E31FF0E2BL ^ l;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil30 = this;
                settingArray2[6] = spawnerBlockEntityUtil30.numberSetting_3;
                long cfr_ignored_32 = 0x749A5EC16CC98CBFL ^ l;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil31 = this;
                settingArray2[7] = spawnerBlockEntityUtil31.numberSetting_4;
                long cfr_ignored_33 = 0x1F8B61E0847588F7L ^ l;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil32 = this;
                settingArray2[8] = spawnerBlockEntityUtil32.numberSetting_7;
                long cfr_ignored_34 = 0x1A8BE2290D196140L ^ l;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil33 = this;
                settingArray2[9] = spawnerBlockEntityUtil33.numberSetting_1;
                long cfr_ignored_35 = 0x49D9776D67EC0E79L ^ l;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil34 = this;
                settingArray2[10] = spawnerBlockEntityUtil34.numberSetting_5;
                long cfr_ignored_36 = 0xAFD3C57C957550EL ^ l;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil35 = this;
                settingArray2[11] = spawnerBlockEntityUtil35.numberSetting_8;
                long cfr_ignored_37 = 0x3731479021EA6C1L ^ l;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil36 = this;
                settingArray2[12] = spawnerBlockEntityUtil36.numberSetting_6;
                long cfr_ignored_38 = 0x52BB1808C0502959L ^ l;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil37 = this;
                settingArray2[13] = spawnerBlockEntityUtil37.numberSetting;
                long cfr_ignored_39 = 0x5532028170D7631FL ^ l;
                SpawnerBlockEntityUtil spawnerBlockEntityUtil38 = this;
                settingArray2[14] = spawnerBlockEntityUtil38.booleanSetting_5;
                spawnerBlockEntityUtil23.booleanSetting_4.addSubSettings(settingArray2);
                Setting[] settingArray3 = new Setting[3 & 5];
                SpawnerBlockEntityUtil spawnerBlockEntityUtil39 = this;
                settingArray3[3 & 4] = spawnerBlockEntityUtil39.booleanSetting_4;
                this.registerSettings(settingArray3);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        SpawnerBlockEntityUtil.longValue = VectorUtil.calcUtil3_2(4575495541003831181L, 8196287682532244312L, MethodHandles.lookup().lookupClass()).calcLong_10(121747823679413L);
                        var20 = SpawnerBlockEntityUtil.longValue ^ 128328574773054L;
                        SpawnerBlockEntityUtil.listOfObject = new Object[125];
                        SpawnerBlockEntityUtil.listOfString_2 = new String[125];
                        SpawnerBlockEntityUtil.doVoid_550();
                        SpawnerBlockEntityUtil.map = new HashMap<K, V>(13);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[37];
                        var16_4 = 0;
                        var15_5 = ";Bym\u00d4\u00a0\u00ee\u0018\u00a6\u00ac\u00d3\u009f\u00a1\u00cd\u0005\u00b7(\u00aa?\u0000\f\u001d\u00c7\u00f1\u0016@\u00f5\u00e2\u00f5\u0015v\u00db,\u00b1F\u000f84\u00b4\f\u009e\u00a4\u008c\u00f7U\u00feY\u0007\u00d8\u00d5T\u0011\u009f\u00dfcps(! \u00e1\u0094n#\u00fa\u0012\u001a\u00fe^\u000f\u00ed\u00cd\u0084\u0088\u0010\u00bf\u00c7\u001c]4!\u009a\"~\u00e6\u00d2\u008aJ\u0000{{\u0098\r\u00a3Z`/\u00bc(\u00e76\u00ec\u00f5y\u001aM\n6\u00b1%\u00cds\u00f9\r\u0016\u00f7\u00b8\u00fa\u00de\u00a5<F\u0001\\ \u00bd\u00d1\u0087'\u008eb\u0012\u0086K\u00bd\u00ed*\b\u0010 ]\u00a7\u00cbor\u0010l\u0082V\u00cb\t\u00de\u00b8V=\u00a5S\u00bc\u00cc\u001c?\u00f1\u00de\u00ac@\u00f9\u00e7\n\u00f8\u00d1\u00a6\u00e0\u0010\u008chK\u00eb\u00cd\u0001'Z\u00c7\u00fbV\u000f*\\7d\u0010v\u009f\u0013T\u00ed\u00ce\u0092\u0010w\u00de\u00e8\u00bfI\u00cbs\u00fe(%\u0086\u00ae`i\u00d4\u00cf\u008b\u00fb-\u00cd\u0080AV\u00af\u0082y*\u0002/\u00c7\u00af\u00aan\u0081X+\u009b\u00e8'\u0015t\nG&\u00d4\u00ce!9\u00ed \u00c7\u00c0\u00fd\u008ez;\u00c4\u00ee\u0005\u001c\u00f5$\u00d1o]\tc\u00b9':\u00b4\u0001\u001304\u0002T'\u00b9\u008b'r\u0018\u00c8\u00c1\u0098\u00ce-\u00f8\u00c6\u00deki\u00f5\u00a4\u0088\u0017\u00b3\u0019\u0012j$\u008c\u0086IMD\u0010\u0088\u00b7\u0083\u0093\u00d6c\u00eebb\u00b6\u00e5\u0001H\u00d1u\u00b6 \u0093\u00f6,?3\u0000:ZLN\u00125#\u00d7K\u0084\u00bd\u007f\u00bbz\u0095a\u00e2\u00a5\u00cf\u007f\u00f4\u00ce\u00acO\u00b6\u00ee8\u00d4\u0098\rk\n\u00cf\u00e8\u007fCl\u00c2\n\u0097\u00dc?\\\u0087\u0006\u00e8h3\u0010\u00c2\u0080\u00dfk\u0000X\u00e2\u0007\u00c5\u0085I\u0093\u00c2\u0084\u009a*\b\u00ff\u00ccN\u00a6\u00b3\u0092 {\u00d4)4h\u0096\u00cd\u00873\u00d9(\u0011\u00a9\u00d2\tA\u0094\u009c\u00acl\u00b5\u00ce\u00bb\u00a2\u00f2\u0010\u001e\u0004\u00113d\u008e\u00ceY\u00e7\u008b\u00b2\u00ca4:\u00c9\u0018\u00f8\u00e3\u00ab\u0012y\u00b4\u001f\u00f7\u00a4\u0018!R\u0093vV\b\u0006\u00c3bx\u00eaU\u00db\u00dd\bT\u0084.\u00fa{\u00d9\u00fa\u00bf\u0095\u0010\u00d4\u0017\u0088\u00bc\u009cX*'\u00ce!q\\v\u00a6\u00c4\n\u0010\u00a3\"\u0019\u00b9\u00dd\u00e5\u001e\u00d7Z\u0092\u00ff9\u00dc6Wb85\u0013\u0014\u00011d\u008d2G|\u00a73`\u00db\u00ab\u0084`\u00c2\u00ab-\u00b1\u00e3\u00f58\u009b\n>\u00b2=\u00fe\u0094Wrg\u00d8\u00f19[\u0084?\u00db\u00b7\u00076\u00c97j\u00d8v\u0012\u0088\u00c8\u00e1\u0007\u0086\u00b5(V\u00f1\u00c3\u00dae\u00db\u00a8\u00eb&A\rC\u00c6\b\u0007\u0084\u00ac\u00e7\u00ae:\u00dd\u008e\u00d4\u0003\u00e5\u008a\u00db\u008d\u00dc\u008a\u00b2\u00df\u00e5jT\u00d3\fV\u0093\u0091(Z\u00b8\u00bcb\u00e6\u00be\u00a4\u00b1m\u0086\u0002\u00cau'\u00fb\u00063\u00aa\u00f4\u00b7h\u0098_\u00e9\u009a\u00a3(\bCG\u00c3~\u0093\u00f5\u00afbj\u00eb`\u0003X8\u0012i\u00b62\u00f4\u00d1\"\u00fa\u00f5;\u00e9\u00f3Q%W\u009f\u00e1\u00cb\u0012\u00a5\u00d2\u00cbD\u00c3\u00cc.\u00fa\u00c9q\u00de\u00b2\u001c\u00e9M\u00b8\u0005\u00aeA\u009f\u0085\u00b7\u00c9\u00a0j\u00ac\u0005>\u0014B]\u008b\u00b5\u00c1\u0018\u00c3\u007f\u007f\u0006\u00ecIk\u000b]K-]\u0095\u007f\u00d9\u0004r\u00d9KpY\u001b\u00a80\u009c,'\u00a2?\u00bdAm\u0082\u0010p\u0095\u00cf\u001a\u0002\u00db\t\u00af;). \u008eNdM \u00e8\u0001\u00f2B\u00d1=b\u00e1\u00d2 \u0091\u008c\u000b\u00ff\u00a4\u0099\u00d8~z\u0000\u00f0-\u00d6\u00fc\u00e9\u00c8D\u0016\u008f\u00d8\u00c3\u00d2\u0018:\u001c\u0098\u00e5\u009f\u00f8l\u00e5\u000fO\u00e2\u000e\u001c{\u00b1s\u0097'\u00ae\n\u00b09^. \u00e6X\u00c5{X\u00a4t\u001f\u00ae\u00b1K\u00b4\u00a8`C \u0013\u00a1\u00ab\u0083\u0086\u00c6;\u00d9f\u009f\tPFdw\u00b1 \u0087\u009b!\u00ab}R\u0005\u0091\u00b4\u008c\u00d2\u00b0g\u001c(m\u00cb\u00f8u\u00ae\u00ffv\u00ee\u0088\u00f6\u0017x\u00fa|\u00aa\u00e2\"\u0010\u00d6\b#y\u00f1-\u0088W\u00d6\u00c8f}\u00ea\u00f6\u00e0\u00d3 \u00ca+\u0000\u00804\u00e9Ofty\u00dc\u00adIN\u00f6<\u00b7\u00ff\r\u00be\u0091_2\u00f2I\u00df\u0088\u0010\u00c4S7w\u0010~\u001b\u00ae\u0093x\u00d4\u00c7\u00da\u0004\u00c6\u00ae\u009b\u008b\u0012\u00e7\u00a7(\u00aa9\u0099]\u0005\u0015\u0098\u0000\u0097\u0016\u008cGB\u00a2\u00f1` LaV\u00e0\u00f7\u00e4\f\r\u00d8\u00e1\u0094\u00fe\u00b0\b\u0005|\u00fa?\r\u00cf\u00ef\u0004\u00ed(\u00e59L\u00fc\u00b5\u0006\u0000\u00f0\u00b2\u001duX\u0001b+\u00d5\u00fcW\u00dd\u0013\u00c5\u00bc1A\u0018\u008d\u00b9\u00b6\u00b8pC\u0017X\f\u0091^\u0097\u0004\u00b2\u0091(\u001c\u0015,\u00df1\u00fa,\u00f6Xz\u008d\u0095\u00b3\u00f4\u0011\u00e7\u00f8\u008a*\u0085\u00f5j\u00cc\u00f2\u00fc\u00f1\u0004\u00af\u009cP^\u0016~\u00d07\u0003I\u00fe\u00a0\u00f7\u0010\u00aa\u00d5\u008e\u00d5\u00f1B\u00e1u\n\u00af`\u0082\u00f2\u00e4\u00da~@5\u00ed\u00dcf\u0097\u00ea\u0000\u0081,{\u00daa\u001a\u00a0 \u00a1O\u00f2\u00d8@A\u0014\u00fd\u00a9.\u0013\u0014\u00e9}\u009d\u0005m}3\u000f\u0095\u00f6mF\u00b8-w\u00a8rYW\u001fV\u007f{\u00b3\u00efQTVis\u0087\u00be-.4\u00e4, \u009bM\u00f5jH\u00e4\u000b\u0004\u00ab4l\u00d2\u00ad\u0012\u00d0\u001d\u00dc\u0004e\u00e2\u008d\u00e0\u0016\u00bcg\u0085[ymQ\u00dc\u009d";
                        var17_6 = ";Bym\u00d4\u00a0\u00ee\u0018\u00a6\u00ac\u00d3\u009f\u00a1\u00cd\u0005\u00b7(\u00aa?\u0000\f\u001d\u00c7\u00f1\u0016@\u00f5\u00e2\u00f5\u0015v\u00db,\u00b1F\u000f84\u00b4\f\u009e\u00a4\u008c\u00f7U\u00feY\u0007\u00d8\u00d5T\u0011\u009f\u00dfcps(! \u00e1\u0094n#\u00fa\u0012\u001a\u00fe^\u000f\u00ed\u00cd\u0084\u0088\u0010\u00bf\u00c7\u001c]4!\u009a\"~\u00e6\u00d2\u008aJ\u0000{{\u0098\r\u00a3Z`/\u00bc(\u00e76\u00ec\u00f5y\u001aM\n6\u00b1%\u00cds\u00f9\r\u0016\u00f7\u00b8\u00fa\u00de\u00a5<F\u0001\\ \u00bd\u00d1\u0087'\u008eb\u0012\u0086K\u00bd\u00ed*\b\u0010 ]\u00a7\u00cbor\u0010l\u0082V\u00cb\t\u00de\u00b8V=\u00a5S\u00bc\u00cc\u001c?\u00f1\u00de\u00ac@\u00f9\u00e7\n\u00f8\u00d1\u00a6\u00e0\u0010\u008chK\u00eb\u00cd\u0001'Z\u00c7\u00fbV\u000f*\\7d\u0010v\u009f\u0013T\u00ed\u00ce\u0092\u0010w\u00de\u00e8\u00bfI\u00cbs\u00fe(%\u0086\u00ae`i\u00d4\u00cf\u008b\u00fb-\u00cd\u0080AV\u00af\u0082y*\u0002/\u00c7\u00af\u00aan\u0081X+\u009b\u00e8'\u0015t\nG&\u00d4\u00ce!9\u00ed \u00c7\u00c0\u00fd\u008ez;\u00c4\u00ee\u0005\u001c\u00f5$\u00d1o]\tc\u00b9':\u00b4\u0001\u001304\u0002T'\u00b9\u008b'r\u0018\u00c8\u00c1\u0098\u00ce-\u00f8\u00c6\u00deki\u00f5\u00a4\u0088\u0017\u00b3\u0019\u0012j$\u008c\u0086IMD\u0010\u0088\u00b7\u0083\u0093\u00d6c\u00eebb\u00b6\u00e5\u0001H\u00d1u\u00b6 \u0093\u00f6,?3\u0000:ZLN\u00125#\u00d7K\u0084\u00bd\u007f\u00bbz\u0095a\u00e2\u00a5\u00cf\u007f\u00f4\u00ce\u00acO\u00b6\u00ee8\u00d4\u0098\rk\n\u00cf\u00e8\u007fCl\u00c2\n\u0097\u00dc?\\\u0087\u0006\u00e8h3\u0010\u00c2\u0080\u00dfk\u0000X\u00e2\u0007\u00c5\u0085I\u0093\u00c2\u0084\u009a*\b\u00ff\u00ccN\u00a6\u00b3\u0092 {\u00d4)4h\u0096\u00cd\u00873\u00d9(\u0011\u00a9\u00d2\tA\u0094\u009c\u00acl\u00b5\u00ce\u00bb\u00a2\u00f2\u0010\u001e\u0004\u00113d\u008e\u00ceY\u00e7\u008b\u00b2\u00ca4:\u00c9\u0018\u00f8\u00e3\u00ab\u0012y\u00b4\u001f\u00f7\u00a4\u0018!R\u0093vV\b\u0006\u00c3bx\u00eaU\u00db\u00dd\bT\u0084.\u00fa{\u00d9\u00fa\u00bf\u0095\u0010\u00d4\u0017\u0088\u00bc\u009cX*'\u00ce!q\\v\u00a6\u00c4\n\u0010\u00a3\"\u0019\u00b9\u00dd\u00e5\u001e\u00d7Z\u0092\u00ff9\u00dc6Wb85\u0013\u0014\u00011d\u008d2G|\u00a73`\u00db\u00ab\u0084`\u00c2\u00ab-\u00b1\u00e3\u00f58\u009b\n>\u00b2=\u00fe\u0094Wrg\u00d8\u00f19[\u0084?\u00db\u00b7\u00076\u00c97j\u00d8v\u0012\u0088\u00c8\u00e1\u0007\u0086\u00b5(V\u00f1\u00c3\u00dae\u00db\u00a8\u00eb&A\rC\u00c6\b\u0007\u0084\u00ac\u00e7\u00ae:\u00dd\u008e\u00d4\u0003\u00e5\u008a\u00db\u008d\u00dc\u008a\u00b2\u00df\u00e5jT\u00d3\fV\u0093\u0091(Z\u00b8\u00bcb\u00e6\u00be\u00a4\u00b1m\u0086\u0002\u00cau'\u00fb\u00063\u00aa\u00f4\u00b7h\u0098_\u00e9\u009a\u00a3(\bCG\u00c3~\u0093\u00f5\u00afbj\u00eb`\u0003X8\u0012i\u00b62\u00f4\u00d1\"\u00fa\u00f5;\u00e9\u00f3Q%W\u009f\u00e1\u00cb\u0012\u00a5\u00d2\u00cbD\u00c3\u00cc.\u00fa\u00c9q\u00de\u00b2\u001c\u00e9M\u00b8\u0005\u00aeA\u009f\u0085\u00b7\u00c9\u00a0j\u00ac\u0005>\u0014B]\u008b\u00b5\u00c1\u0018\u00c3\u007f\u007f\u0006\u00ecIk\u000b]K-]\u0095\u007f\u00d9\u0004r\u00d9KpY\u001b\u00a80\u009c,'\u00a2?\u00bdAm\u0082\u0010p\u0095\u00cf\u001a\u0002\u00db\t\u00af;). \u008eNdM \u00e8\u0001\u00f2B\u00d1=b\u00e1\u00d2 \u0091\u008c\u000b\u00ff\u00a4\u0099\u00d8~z\u0000\u00f0-\u00d6\u00fc\u00e9\u00c8D\u0016\u008f\u00d8\u00c3\u00d2\u0018:\u001c\u0098\u00e5\u009f\u00f8l\u00e5\u000fO\u00e2\u000e\u001c{\u00b1s\u0097'\u00ae\n\u00b09^. \u00e6X\u00c5{X\u00a4t\u001f\u00ae\u00b1K\u00b4\u00a8`C \u0013\u00a1\u00ab\u0083\u0086\u00c6;\u00d9f\u009f\tPFdw\u00b1 \u0087\u009b!\u00ab}R\u0005\u0091\u00b4\u008c\u00d2\u00b0g\u001c(m\u00cb\u00f8u\u00ae\u00ffv\u00ee\u0088\u00f6\u0017x\u00fa|\u00aa\u00e2\"\u0010\u00d6\b#y\u00f1-\u0088W\u00d6\u00c8f}\u00ea\u00f6\u00e0\u00d3 \u00ca+\u0000\u00804\u00e9Ofty\u00dc\u00adIN\u00f6<\u00b7\u00ff\r\u00be\u0091_2\u00f2I\u00df\u0088\u0010\u00c4S7w\u0010~\u001b\u00ae\u0093x\u00d4\u00c7\u00da\u0004\u00c6\u00ae\u009b\u008b\u0012\u00e7\u00a7(\u00aa9\u0099]\u0005\u0015\u0098\u0000\u0097\u0016\u008cGB\u00a2\u00f1` LaV\u00e0\u00f7\u00e4\f\r\u00d8\u00e1\u0094\u00fe\u00b0\b\u0005|\u00fa?\r\u00cf\u00ef\u0004\u00ed(\u00e59L\u00fc\u00b5\u0006\u0000\u00f0\u00b2\u001duX\u0001b+\u00d5\u00fcW\u00dd\u0013\u00c5\u00bc1A\u0018\u008d\u00b9\u00b6\u00b8pC\u0017X\f\u0091^\u0097\u0004\u00b2\u0091(\u001c\u0015,\u00df1\u00fa,\u00f6Xz\u008d\u0095\u00b3\u00f4\u0011\u00e7\u00f8\u008a*\u0085\u00f5j\u00cc\u00f2\u00fc\u00f1\u0004\u00af\u009cP^\u0016~\u00d07\u0003I\u00fe\u00a0\u00f7\u0010\u00aa\u00d5\u008e\u00d5\u00f1B\u00e1u\n\u00af`\u0082\u00f2\u00e4\u00da~@5\u00ed\u00dcf\u0097\u00ea\u0000\u0081,{\u00daa\u001a\u00a0 \u00a1O\u00f2\u00d8@A\u0014\u00fd\u00a9.\u0013\u0014\u00e9}\u009d\u0005m}3\u000f\u0095\u00f6mF\u00b8-w\u00a8rYW\u001fV\u007f{\u00b3\u00efQTVis\u0087\u00be-.4\u00e4, \u009bM\u00f5jH\u00e4\u000b\u0004\u00ab4l\u00d2\u00ad\u0012\u00d0\u001d\u00dc\u0004e\u00e2\u008d\u00e0\u0016\u00bcg\u0085[ymQ\u00dc\u009d".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = SpawnerBlockEntityUtil.calcString_437(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00acR\u00c4\u0099\u0089\u00ec\u0018a\u007f\u0082\u00a1\u0005\u0095=\u00d4\u007f\u000f\u00f4m%_\u00b58.\u00b8\u0088\u0084}\u00b1\u009d\u00ac\u0016J\u001c\u0093\u0080\u00a6\u00ab\u00df' \u0081]\u00c4\u00de\u00bc[\u00bcR\u00bbY\u0088P)\u00a1\u00db \u00a7.C\u00ffy\u0081\u007f%=G;G-c\u001d\u0089";
                            var17_6 = "\u00acR\u00c4\u0099\u0089\u00ec\u0018a\u007f\u0082\u00a1\u0005\u0095=\u00d4\u007f\u000f\u00f4m%_\u00b58.\u00b8\u0088\u0084}\u00b1\u009d\u00ac\u0016J\u001c\u0093\u0080\u00a6\u00ab\u00df' \u0081]\u00c4\u00de\u00bc[\u00bcR\u00bbY\u0088P)\u00a1\u00db \u00a7.C\u00ffy\u0081\u007f%=G;G-c\u001d\u0089".length();
                            var14_7 = 40;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = SpawnerBlockEntityUtil.calcString_437(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                SpawnerBlockEntityUtil.listOfString = var18_3;
                SpawnerBlockEntityUtil.listOfString_1 = new String[37];
                SpawnerBlockEntityUtil.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[15];
                var3_13 = 0;
                var4_14 = "41\u00ac\u0082\u000f\u00d6\u0019\u0005\u00bb\u00c2\u00e3\u00bf\u001e`>\u0098!0\u009f&\u00ce\r\u008a\u001c\u00d2\u0000\u0001\u00cfm\u00f4\u0010\u00b6+s\u001e\u00d3\u009a\u001ee\u009f\u0084\u008e8\u0014H\u00efw\u00b6\u00fd\u00be\u00d4\u008e\u00e7\u007fwX\u00b8O\u00fe\u009c\u00a9\u00c1\u00f6\u00c6\u009d@\u00ea\u0089\u008a\u00da<\u00cfZI\u00db\u008aP|\u00b6\u008f,;\u009b\u00020\u00ee0D\u00a7\u00c9\u00b9\u00a6\u00a3LE\u00b8\u00ec\u00bbI\u00afN\u00b9\u00b7\u00ec";
                var5_15 = "41\u00ac\u0082\u000f\u00d6\u0019\u0005\u00bb\u00c2\u00e3\u00bf\u001e`>\u0098!0\u009f&\u00ce\r\u008a\u001c\u00d2\u0000\u0001\u00cfm\u00f4\u0010\u00b6+s\u001e\u00d3\u009a\u001ee\u009f\u0084\u008e8\u0014H\u00efw\u00b6\u00fd\u00be\u00d4\u008e\u00e7\u007fwX\u00b8O\u00fe\u009c\u00a9\u00c1\u00f6\u00c6\u009d@\u00ea\u0089\u008a\u00da<\u00cfZI\u00db\u008aP|\u00b6\u008f,;\u009b\u00020\u00ee0D\u00a7\u00c9\u00b9\u00a6\u00a3LE\u00b8\u00ec\u00bbI\u00afN\u00b9\u00b7\u00ec".length();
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
                    var4_14 = "(\u00e2\u00943\u008f%@^W\u0083cG;bxZ";
                    var5_15 = "(\u00e2\u00943\u008f%@^W\u0083cG;bxZ".length();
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
        SpawnerBlockEntityUtil.listOfLong = var6_12;
        SpawnerBlockEntityUtil.listOfInteger = new Integer[15];
        123848070693869989L ^ var20;
        SpawnerBlockEntityUtil.CONST_1972 = new File(RusherHackAPI.getConfigPath().toFile(), "basefinder");
        3069966349383935073L ^ var20;
        SpawnerBlockEntityUtil.CONST_1976 = new File(SpawnerBlockEntityUtil.CONST_1972, "Log.txt");
        SpawnerBlockEntityUtil.listOfString[6] = "M~\u00c2\u00ddt\u0084\u00a1d";
        SpawnerBlockEntityUtil.listOfString[10] = "h\u00a4\u00be|\u00d7\u00aa\u00b3\u00df";
        SpawnerBlockEntityUtil.listOfString[24] = "\u009a\u00e4\u00ba\u00c8\u00a7'\u009cy\u00d0iU\u00aa\u00c2\u00fbo\u00aa";
        SpawnerBlockEntityUtil.listOfString[28] = "\u00fa\u00c5d'\u0082\u00b4dS";
        SpawnerBlockEntityUtil.listOfString[34] = "\u0098\u00c9\u00b9\u00b2\u00a9\u008d4\u00b9\u00b7)O\u008b\u00b0\u0092\u00bd\u00ab";
        SpawnerBlockEntityUtil.listOfString_2[9] = "java/lang/Void";
        SpawnerBlockEntityUtil.listOfString_2[10] = "java/lang/Boolean";
        SpawnerBlockEntityUtil.listOfString_2[13] = "java/lang/Integer";
        SpawnerBlockEntityUtil.listOfString_2[35] = "java/lang/Double";
        SpawnerBlockEntityUtil.listOfString_2[51] = "java/lang/Float";
    }

    private void setString(String object) {
        String string;
        Object object2;
        long l;
        block10: {
            Object object3;
            block9: {
                boolean bl;
                block8: {
                    l = longValue ^ 0x70453180EBA7L;
                    SpawnerBlockEntityUtil spawnerBlockEntityUtil = object2;
                    object2 = object;
                    object = spawnerBlockEntityUtil;
                    long cfr_ignored_0 = 0x19A59CD2CBA2223FL ^ l;
                    Object[] objectArray = new Object[3];
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    objectArray[2 & 5] = (int)((Entity)class_7462).method_23317();
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    objectArray[3 & 5] = (int)((Entity)ChatTypeDecoration).method_23318();
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    LocalPlayer class_7464 = SaveAllCommand.player;
                    objectArray[2] = (int)((Entity)class_7464).method_23321();
                    string = String.format(" near X:%d, Y:%d, Z:%d", objectArray);
                    String[] stringArray = FastBreak.getStringArray_12();
                    Object object4 = object;
                    bl = (Boolean)((SpawnerBlockEntityUtil)object4).booleanSetting_3.getValue();
                    if (stringArray == null) break block8;
                    if (bl) {
                        String string2;
                        Object object5 = object;
                        if (((Boolean)((SpawnerBlockEntityUtil)object5).booleanSetting_7.getValue()).booleanValue()) {
                            long cfr_ignored_1 = 0x725EEA8480B1C0D9L ^ l;
                            string2 = " nearby";
                        } else {
                            string2 = string;
                        }
                        ((Module)object5).sendNotification(NotificationType.INFO, (String)object2 + string2);
                    }
                    object3 = object;
                    if (stringArray == null) break block9;
                    Object object6 = object3;
                    bl = (Boolean)((SpawnerBlockEntityUtil)object6).booleanSetting.getValue();
                }
                if (!bl) break block10;
                object3 = object;
            }
            int n = 3 >> 1;
            Object object7 = object3;
            ((SpawnerBlockEntityUtil)object7).boolValue = n;
        }
        long cfr_ignored_2 = 0x52585924B4BBE542L ^ l;
        Object[] objectArray = new Object[3];
        objectArray[3 ^ 3] = LinkedListUtil.CONST_2329.getServerIP();
        objectArray[4 ^ 5] = IOUtils.LOG_DATE_FORMAT.format(Date.from(Instant.now()));
        objectArray[2] = (String)object2 + string;
        object2 = String.format("[%s][%s] %s", objectArray);
        try {
            IOUtils.writeStringToFile(CONST_1976, (String)object2, 5 >> 2, 3 >> 2);
            return;
        }
        catch (Throwable throwable) {
            long cfr_ignored_3 = 0x56FAAFE3D6919DB5L ^ l;
            Object[] objectArray2 = new Object[3 & 5];
            objectArray2[2 & 5] = throwable;
            ((Module)object).getLogger().error("Failed to write to log file", objectArray2);
            return;
        }
    }

    private static Throwable calcThrowable_19(Throwable throwable) {
        return throwable;
    }

    private static String calcString_437(byte[] byArray) {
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

    private static String calcString_438(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x60C4;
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
            SpawnerBlockEntityUtil.listOfString_1[n2] = SpawnerBlockEntityUtil.calcString_437(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_638(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = SpawnerBlockEntityUtil.calcString_438(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_716(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_643(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x47B2;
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
            SpawnerBlockEntityUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_644(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = SpawnerBlockEntityUtil.calcInt_643(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_717(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_645(long l, long l2) {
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
            case 0 -> 16;
            case 1 -> 40;
            case 2 -> 29;
            case 3 -> 34;
            case 4 -> 61;
            case 5 -> 36;
            case 6 -> 12;
            case 7 -> 20;
            case 8 -> 18;
            case 9 -> 32;
            case 10 -> 58;
            case 11 -> 53;
            case 12 -> 23;
            case 13 -> 3;
            case 14 -> 1;
            case 15 -> 30;
            case 16 -> 0;
            case 17 -> 49;
            case 18 -> 7;
            case 19 -> 35;
            case 20 -> 25;
            case 21 -> 47;
            case 22 -> 46;
            case 23 -> 5;
            case 24 -> 62;
            case 25 -> 28;
            case 26 -> 59;
            case 27 -> 17;
            case 28 -> 52;
            case 29 -> 45;
            case 30 -> 11;
            case 31 -> 31;
            case 32 -> 13;
            case 33 -> 51;
            case 34 -> 48;
            case 35 -> 43;
            case 36 -> 42;
            case 37 -> 24;
            case 38 -> 9;
            case 39 -> 27;
            case 40 -> 55;
            case 41 -> 57;
            case 42 -> 15;
            case 43 -> 56;
            case 44 -> 14;
            case 45 -> 2;
            case 46 -> 6;
            case 47 -> 38;
            case 48 -> 50;
            case 49 -> 21;
            case 50 -> 54;
            case 51 -> 44;
            case 52 -> 26;
            case 53 -> 33;
            case 54 -> 8;
            case 55 -> 41;
            case 56 -> 22;
            case 57 -> 37;
            case 58 -> 10;
            case 59 -> 19;
            case 60 -> 60;
            case 61 -> 4;
            case 62 -> 39;
            default -> 63;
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
        SpawnerBlockEntityUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_550() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0017{\t\u001fEY\u000ba\u000bC_M\u001bb@R[E\u001dg\u001a\u001f^A\be@\u0189";
        objectArray[1] = "Hy]_*+M6mWh'";
        objectArray[2] = ".jlRQS2pn\u000eKG\"s%\u001fOO$v\u007fRBV(6~\bJJ26d\u001eIC\"lxRsJ an\u000ejH1m\u007f";
        objectArray[3] = "zeP\u0005$\u001bqjAJY\u0003bmH\u0003";
        objectArray[4] = "b7\u0007o|\"~-\u00053f6n.N\"b>h+\u0014oo'dk24}?h7( m<L\u0015)";
        objectArray[5] = "Ze!]JvYkyZ\rtU*\u0007]\u0010p";
        objectArray[6] = "GQ\tH-j[K\u000b\u00147~KH@\u00050mM\r\r\t2rIM\nH>mOV\u0003\u00031k\u0006p\u001a\u00146qO`\u000f\u0016+jZF";
        objectArray[7] = "2 #`=\u0014.:!<'\u0000>9j- \u00138|7+;\u00154<#`\u001c\u0004)&- (";
        objectArray[8] = "aSkRseHjwHq9R~gK:(Uma\u000eg.NkmNseizpT}%]$";
        objectArray[9] = Void.TYPE;
        SpawnerBlockEntityUtil.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = Boolean.TYPE;
        SpawnerBlockEntityUtil.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "Z9xXK2F#z\u0004Q&V 1\u0015V5Pel\u0013M3\\%xX{(Z'z\u0017W\u0014P?k\u001fW ";
        objectArray[12] = "pp\u000b\u0002T]{\u007f\u001aM3_nt\u001a\u0006\b";
        objectArray[13] = Integer.TYPE;
        SpawnerBlockEntityUtil.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = "+>*}xK7$(!b_''c0eL!b>6~J-\"*}DK).(!Y[08$=m";
        objectArray[15] = "+\b\u000eW\u0007\b7\u0012\f\u000b\u001d\u001c'\u0011G\u001a\u0019\u0014!\u0014\u001dW\u042a";
        objectArray[16] = "j\u0005i|lLv\u001fk vXf\u001c 1qK`Yb=y^l\u0019i|RVb\u0010k ";
        objectArray[17] = "XiHb\u000f?DsJ>\u0015+Tp\u0001/\u0011#Ru[b\u001c:^5I)\u001c>BiJb\u0010%SnC)S\u0007X\u007fZ \u0018";
        objectArray[18] = "Kx5w'HbA)m%\u0014xU9nn\u0005\u007fF?+3\u0003d@3k'HCQ.q)\bw\u000f";
        objectArray[19] = "rZ[_\u0019|n@Y\u0003\u0003h~C\u0012\u0012\u0007`xFH_\u0002dmD\u0012\u01e1";
        objectArray[20] = "N7\t!g2;\u0017\u0002.v}F\u000f\u0011)\u007f4.";
        objectArray[21] = "sWY{V[xXH4:XvZJ{\u0016";
        objectArray[22] = "@\u0003V)\u0011kK\fGfkoX\rW)]kO";
        objectArray[23] = "\u0011Y\u0002\r`7\rC\u0000Qz#\u001d@K@~+\u001bE\u0011\rs2\u0017\u0005\u0003Fs6\u000bY\u0000\r\u007f-\u001a^\tF<\u000f\u0011O\u0010Ow\u0001\u001f_\u0000D}0\u0007";
        objectArray[24] = "7\u000ev''=7\u000ea{+2-Eae+'*418z";
        objectArray[25] = "_l\u0011?&l_l\u0006c*cE'\u0006}*vBVR%}";
        objectArray[26] = "tC2;A\u0006\u007fL#t \btG'.";
        objectArray[27] = "\u0011<<\u000fw/\r&>Sm;\u001d%uBj(\u001b`7Nb=\u0017 <\u000fL\u0016\u0011)<Dw";
        objectArray[28] = "-Z\u001eof<.V\r \u0001&4O\t`<";
        objectArray[29] = "\u0018pV\u0016D_\u0017iTY9B\u001faL\u0012.J\u0006tf\u0018\u0018F\u0013e";
        objectArray[30] = "@^B\u0004Bw^VXK(c^Z";
        objectArray[31] = "~;,\u001fe;b!.C\u007f/r\"eR{'t'?\u001f~#a%e\u020e";
        objectArray[32] = "AN;<{6]T9`a\"MWrqf1K\u00122}}*HU?s}*ARr\\f7GZ5qh7GS2Fp3K";
        objectArray[33] = "\u0012\u001b!E6\u0016\u000e\u0001#\u0019,\u0002\u001e\u0002h\b+\u0011\u0018G*\u0004#\u0004\u0014\u0007!E\r/\u0012\u000e";
        objectArray[34] = "\u0011\u0005\u000bl]\td%\u0000cLF\u0005+\u000bhH\u001cq";
        objectArray[35] = Double.TYPE;
        SpawnerBlockEntityUtil.listOfString_2[35] = "java/lang/Double";
        objectArray[36] = "%K\u000f?\u0002\u00159Q\rc\u0018\u0001)RFr\u001f\u0012/\u0017\u001de\u0019\f9\u0017!^%\u0014#U\u001b";
        objectArray[37] = "g\n*\u000bF.\u0012*!\u0004Was$*\u000fS;\u0007";
        objectArray[38] = "d\u0015\u0003*\u0003\u001bx\u000f\u0001v\u0019\u000fh\fJg\u001d\u0007n\t\u0010*\u0010\u001ebI#h\u001e\fj\u000b\u0017";
        objectArray[39] = "4wB6Jg(m@jPs8n\u000b{T{>kQ6Yb2+PlQ~(+rwJ~?PQqTa";
        objectArray[40] = "\bJ\u0002U!\u0017\u0016B\u0018\u001aC\u000b\u0011_";
        objectArray[41] = "0\u0011V%\u0001g0\u0011Ay\rh*ZAg\r}-+\u0013?U<";
        objectArray[42] = "P''v\u001f\u001dN/=9x\u001c_40c^\u001a";
        objectArray[43] = "^\u001c*Y!\u0002B\u0006(\u0005;\u0016R\u0005c\u0014<\u0005T@8\u0003:\u001bB@\u0019\u001e>\u0012C";
        objectArray[44] = "z*10x\\d\"+\u007f%]b.&<xzd9\"0;";
        objectArray[45] = "e\u001aD2IN{\u0012^}\u0001Na\u0018F:\bU!+@6\u0003Rl\u001aF6";
        objectArray[46] = "\u000bxZd~U\u000bxM8rZ\u00113M&rO\u0016B\u001c\u007f+\n";
        objectArray[47] = "\u0005\td>*\u0006\u0005\tsb&\t\u001fBs|&\u001c\u00183\"#tW";
        objectArray[48] = "0)\u0000\u001c!,0)\u0017@-#*b\u0017^-6-\u0013F\u0001tw";
        objectArray[49] = "+\u0000nR=e+\u0000y\u000e1j1Ky\u00101\u007f6:)Ha;";
        objectArray[50] = "\tJ6\u0018\"6\tJ!D.9\u0013\u0001!Z.,\u0014pq\u0002~k";
        objectArray[51] = Float.TYPE;
        SpawnerBlockEntityUtil.listOfString_2[51] = "java/lang/Float";
        objectArray[52] = "Y3,\"P\"\\/g-ju\t\"\f2\u0000G\b2+.\fs\u001eN<,\u0015 \u0000r,>Taep06\r,\u0001~7)\u0018\u001c";
        objectArray[53] = "S\u000exb-K\u0019\u0018s\u0003:QO\u0016ix_\r@\u001e,y%NNH}\u0003";
        objectArray[54] = "g-7O+2v:q3\u04d3P:v&\u000f=?a{}^";
        objectArray[55] = "aLHZT:!L\u001bU+!8T[Il1Q\u0001\u0018KP!hQDFF_aLHZT:!L\u001bU+";
        objectArray[56] = "XK\u0018\u0015\u001bd\u0003VDLg-a\u0001\u0018F\u001f9Y\\\u000bB\u0006\u0001[X\u0016S_9\u0006K\u0012Jg";
        objectArray[57] = "8\u00052\u001aNT=\u0019y\u0015t\u0005i\u0004\u0017\u001e\u0010\u0017ix(\u0016\r\u000fm\b2\n\r\u0013\u0004";
        objectArray[58] = "L>\u0015D_\u000eI\u007fDW8\u0017Z2K^T%\tq\u0013\u00028MT'\u0014CB\u000eZqE9";
        objectArray[59] = "R8\u001dAE\u001cC/[=\u0528~Vk\u000eRVC\u0002i\u0000\f";
        objectArray[60] = "3-\\W=M\":\u001a+\u04a0/d$KSl\u001797OJT\u00119>A\u001b0\u001f>!T+";
        objectArray[61] = "{0gB~7}.z\u0003\u0000v'\u000ec\u0019m\n09i\u001crsz/b}";
        objectArray[62] = "9\u0014\u0016\u0001VZ(\u0003P}\u03b98dO\u0007A@W?B\\\u0010";
        objectArray[63] = "\u001d\u00164BrlG\u0012,FLa\u001bP\u0015^#a\u001bVQ[v1\u001cAk[27\r,";
        objectArray[64] = "w\u001fyG=\u0000tIm\u0011Z@cXf\u001768mAw\u0013fJd\u001c{\u0002Z\u0007iJ\"\u0000 Dg\u001csz";
        objectArray[65] = ":x&\nZ\u0018+o`v\u05b9z>+5\u0019IGj);G";
        objectArray[66] = "3)seT&\">5\u0019\u011aD7z`vGycxn(";
        objectArray[67] = "Rk`AE[C|&=\u01129\u000f0q\u0001SVT=*P";
        objectArray[68] = "\u001eXp\u001a>a\nI{\u0005Oj\u0014A/\u0013&f-O/\u0003\"\u0000LE\"A5z\u000fKt\u0010O";
        objectArray[69] = "iw{\u001f\fIhekUhUogoN\u0014Si\niK\u0014\n({\u007fG\u0017D\u0013";
        objectArray[70] = "\u001cHD'HTZJ\u0007\u007f(@ \u000f\u001fvPT\u0018R\frIl\u001aV\u0011c\u0010TGE\u0015z(";
        objectArray[71] = "\u0004|1\u0002HE\b=(J6Z\t~3UZhY=c\t6M\r{>\u000bU\u0007\u001b9+2DNTz:M_VUnS@G\u000f\u001ck,[_\u000e\b\u0002mUOXTfcRPMd";
        objectArray[72] = "\u0002k,\u0013~\u0017\u000e*5[\u0000\b\u000fi.Dl:X.u\u00199m\u0005w$J<\u001f\f*([\u0000";
        objectArray[73] = "R7,se\u0016\u0013u,-\u0006H\u0004{Ws`I\bhD}zGi<lq9YT:rlx'";
        objectArray[74] = "pM)Q[Yd\\\"N*FtWoXmV\u001d\fq\\\u0015BgO\u007f\nD8pM)Q[Yd\\\"N*";
        objectArray[75] = "vn\u001b\u0013:Xgy]o\u049a:r=\b\u0000)\u0007&?\u0006^";
        objectArray[76] = "jUX`:b CS\u0001%k{WOzH$yE\f{2gw\u0013]\u0001";
        objectArray[77] = "{s\u0005h#I!w\u001dl\u001dP}/\fUzWq'\u0001xtWq.\u0006\u0013xI\u007f%\u0012*wJ.5`)~FhqXtmBqI^tdL -Ps{Y\u0010";
        objectArray[78] = "\u0010Mvv{\u0004\u0019Ktt\u0015\u0006\u0012@cfN\u0005\u0012@ydI\u001e&@{f\u0015\t\u0011J~ylC\u0007A\u001f1v\u0014\u0010\u0019'le\u0010\t! h|F\u0012[cf*\u0017h\u001e|b*\u0003\u0012]r4{yVFfl%\u001dXAyy\u0015";
        objectArray[79] = "YV\u000fm.cHAI\u0011\u00a7\u0001]\u0005\u001c~=<\t\u0007\u0012 ";
        objectArray[80] = "u\u0002d\u0001Hlt\u0010tK,js\u0005gPI\u0011r\u0004tA\u0017kk\u0012v\b,";
        objectArray[81] = "Op\u001fYg+^gY%\u046bI\u0012+\u000e\u0019q&I&UH";
        objectArray[82] = "i\t4[yC4\u001a0BA\u00154\u0010<J={i\t4[yC4\u001a0BA\u0002nR2HxF8\u0010:#{\u0018>\u0012a\u001b&\u000b:\u000bY";
        objectArray[83] = "O8cEK\u001a^/%9\u0143x\u0012cr\u0005]\u0017In)T";
        objectArray[84] = "?oBM\u001fK6i@Oqr\u0000L||8j\nTew+s\u000e_+SL]:x[S\u001aS{";
        objectArray[85] = "C\u007f\u0003G_[O>\u001a\u000f!DN}\u0001\u0010Mv\u0019:ZN\u001e!Dc\u000b\u001e\u001dSM>\u0007\u000f!";
        objectArray[86] = "gD\u0004~xFm\u0017]q@\u0012y\u001f[\u001d#E?\u001fBw8A:\u001c>y|F`@\u0004s/\u001fox";
        objectArray[87] = "j8T,\u0001]{/\u0012P\u0429?w+E1\u001aF==N";
        objectArray[88] = "\n\u00126\\4o\u001b\u0005p \u020b\r\u0017\u0001'A/t]\u0017,";
        objectArray[89] = "Y\u0006w>H:\u001b\u000b)921N\u0017\\8N?_\n|%2$^\u0005):O%L\u0015c^";
        objectArray[90] = "sQrC3\u0017\u007f\u001ad\u000fH\u0019r\u0006y]\u001fN,Q!1(\tq[cK$Hh\u0013";
        objectArray[91] = "IM88/eXZ~D\u03d8\u0007\u0014\u0016)x9hO\u001br)";
        objectArray[92] = "Rst\u0018\u000bo\u0010~*\u001fqdEbX\u001c\u0016`KSt\u0004\u0010wIsixNhA!h\u0002\rf\u0017p\u0012\u0002\fe\u0010zo\u0003\u001euZ\u001e";
        objectArray[93] = "|{oK\r?g\u007fjHq3x=SOHix>9TLl{B";
        objectArray[94] = "fok\u000f\u0012$pchA)3wsk1H4cf~AR(cz\u0017";
        objectArray[95] = "qa\u0003:Y\u001c`vEF\u0393~u2\u0010)JC!0\u001ew";
        objectArray[96] = "eedVP4s`k\u0010o\u057e\fl#P\u0006,wa%\u0019U";
        objectArray[97] = "7S\u000e!;!7\u0005\u0000`@?3\u0014\u00005<Q0R_?xk:\u0001\u00060@k7\u0003\u001ddx6$\u0007\u0004\\";
        objectArray[98] = "?7\u001e7\fP. XK\u00902/a\u0000v\u0002\n,7\u0014 ";
        objectArray[99] = "B~\u0011\u0016\u0016x\u0002~B\u0019i|\u0014~!\u0001\r`\u001f\u0002NV\u0006f\f;\u001e\n\u000bpr";
        objectArray[100] = "!N<L\u000bp%O,W1\u0472E[0RR#,_1BI";
        objectArray[101] = "H<})\u0016(\u00128e-(0Niy)T'Y]u.T+EicRC)\\:}nS;\u001d{\u0018lO3D6|bH,Q\u0006";
        objectArray[102] = "k4\u000f<94}8\fr\u0002%~#5or9\u0017g\u0010k=?m$\u001e=lE";
        objectArray[103] = "'\u0017\u0002\u0014J4(\u0014S\u00048L\u0004;*x]o-\u0019\u001fARl|\t";
        objectArray[104] = "\u0013*aP\u0004\f\n<c\u0019?\u0018\u000f5cEEv\u0010ac\u0011\u0002N\u0001n \u0010?\u000b\u0015/g\u0013E\u0012\u0003-.(";
        objectArray[105] = "GFM%m\tVQ\u000bYokC\u0015^6~V\u0017\u0017Ph";
        objectArray[106] = "sK\u000e;q\u001bb\\HG\u057by!B\u001dxb\u0003bLK)";
        objectArray[107] = "zp9}\\:y&-+;xj70<;<`5:p_2g*/@";
        objectArray[108] = "l^\u000fHzDaXF\u001b\u0004R|\\P[\u0004\u0005eKO\u0019<XvOV!:X\u007fA\u0007E4_`T7";
        objectArray[109] = "X=JA,yD2\u0014\u001f\\\u02b846F\b0~IeB\u0019d\u0000";
        objectArray[110] = "/ha\u007fg:v+<>\u001a63+`;\u001aa*<\u007fy\"<98fAcfq:lx'032\u0007\u007f}\".acqz=;Q";
        objectArray[111] = "*,R5`\b<qK;]\u001c:-J)\nKg~\u0014z]\u000029C|>J${V";
        objectArray[112] = "9NnA\u0002((Y(=\u03bfJd\u0015\u007f\u0001\u0014%?\u0018$P";
        objectArray[113] = "\u000b\b0\u007f\u0016\u001b\u0012\u001e26-\b\u0010\u0002\u000bnQ\n\u0016s07QXKK!8\u0012YvL-n\u0012\u001b\f\u000f#8Ca";
        objectArray[114] = "jXpL5\"{O605@iYx\f'/~@qV\\.l@6K39uIl0";
        objectArray[115] = " \u00103X1\u000f1\u0007u$*m$C K\"PpA.\u0015";
        objectArray[116] = "uA\u0013bp\\dVU\u001e\u0596>q\u0012\u0000qc\u0003%\u0010\u000e/";
        objectArray[117] = "*\n\u0012y\u0003Z>[\u000ep9E8G\u000e.Uwl\u0002Vp\u0007 *E\u000f\"\b\u001f*W\b\"9";
        objectArray[118] = "}\u00192\u000b\u001b>qX+Ce!p\u001b0\\\t\u0013'\\k\u0002UDz\u0005:RY6sX6Ce";
        objectArray[119] = "\u007fH\u001f\tR|!\u000eH\u0006o^W.k!on,DKP\u00120j\u0013D";
        objectArray[120] = "Bk!Rg\u001f\b}*3~\u001c_{6^S\u000bM\\+Wxf\rq#\fo\u001cN\u007fu]\u0015";
        objectArray[121] = "Kt\t%\u001aiOu\u0019> oBy/+Z~B\u007f5\u001e :Lh\f~\u0018g_l\u0015F";
        objectArray[122] = "v1\u0011mS\bv#\u0016mbRd3\u0010a\u000e`0~L;_7y+\u0014}\\\fg\"M;b\u00067 \u000bx[Vk-\u001d\u0006";
        objectArray[123] = "[\\\u00072U1JKAN\u0426S\u0006\u0007\u0016rC<]\nM#";
        Object[] objectArray2 = objectArray;
        objectArray[124] = "$@nhFL/K-2/T6.vi@C&Nz\"V\u000f";
    }

    private static Class calcClass_485(long l, long l2) {
        Class<?> clazz = null;
        int n = SpawnerBlockEntityUtil.calcInt_645(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SpawnerBlockEntityUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1455(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1456(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1457(long l, long l2) {
        int n = SpawnerBlockEntityUtil.calcInt_645(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = SpawnerBlockEntityUtil.calcClass_485(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SpawnerBlockEntityUtil.calcClass_485(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SpawnerBlockEntityUtil.calcField_1455(clazz3, string2, clazz2)) != null) {
                    SpawnerBlockEntityUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SpawnerBlockEntityUtil.calcField_1456(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SpawnerBlockEntityUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SpawnerBlockEntityUtil.calcClass_485(1880945217278882L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1455(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1456(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1457(long l, long l2) {
        int n = SpawnerBlockEntityUtil.calcInt_645(l, l2);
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
                clazz3 = SpawnerBlockEntityUtil.calcClass_485(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SpawnerBlockEntityUtil.calcClass_485(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SpawnerBlockEntityUtil.calcMethod_1455(clazz, string, clazz2, n2, classArray2)) != null) {
                        SpawnerBlockEntityUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SpawnerBlockEntityUtil.calcClass_485(1880945217278882L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SpawnerBlockEntityUtil.calcMethod_1456(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SpawnerBlockEntityUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SpawnerBlockEntityUtil.calcClass_485(1880945217278882L, 0L);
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

    private static MethodHandle calcMethodHandle_485(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'i' || c == '\u00e7' || c == '\u00e9' || c == '\u00f9') {
                field = SpawnerBlockEntityUtil.calcField_1457(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SpawnerBlockEntityUtil.calcMethod_1457(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_639(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SpawnerBlockEntityUtil.calcMethodHandle_485(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_718(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SpawnerBlockEntityUtil.class, "calcObject_638", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SpawnerBlockEntityUtil.class, "calcInt_644", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(SpawnerBlockEntityUtil.class, "calcObject_639", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

