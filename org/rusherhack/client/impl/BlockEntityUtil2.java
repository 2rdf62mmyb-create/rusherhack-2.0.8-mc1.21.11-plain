/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.attribute.BedRule;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.animal.equine.Donkey;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.equine.Mule;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EntityGetter;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BedBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.animal.camel.Camel;
import org.rusherhack.client.BlockHitResultUtil;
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
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class BlockEntityUtil2
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final NumberSetting<Integer> numberSetting;
    private final NullSetting nullSetting;
    private BedBlockEntity BedBlockEntity;
    private final NumberSetting<Float> numberSetting_1;
    private Entity Entity;
    private final BooleanSetting booleanSetting_8;
    private final Timer timer;
    private final BooleanSetting booleanSetting_9;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_140(BlockPos object) {
        long l = longValue ^ 0x7896D35945ECL;
        BlockEntityUtil2 blockEntityUtil2 = blockEntityUtil22;
        BlockEntityUtil2 blockEntityUtil22 = object;
        BlockEntityUtil2 blockEntityUtil23 = blockEntityUtil2;
        blockEntityUtil22 = Vec3.method_24955((Vec3i)blockEntityUtil22);
        int n = VoidUtil8.getInt_79();
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        double d = Math.abs(((Entity)class_7462).method_23317() - blockEntityUtil22.method_10216()) - 3.0;
        double d2 = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        if (n == 0) return (boolean)d2;
        if (d2 <= 0) {
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            double d3 = Math.abs(((Entity)ChatTypeDecoration).method_23318() - blockEntityUtil22.method_10214()) - 2.0;
            d2 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
            if (n == 0) return (boolean)d2;
            if (d2 <= 0) {
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer class_7464 = SaveAllCommand.player;
                double d4 = Math.abs(((Entity)class_7464).method_23321() - blockEntityUtil22.method_10215()) - 3.0;
                d2 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                if (n == 0) return (boolean)d2;
                if (d2 <= 0) {
                    return (3 & 5) != 0;
                }
            }
        }
        d2 = 0.0;
        return (boolean)d2;
    }

    private void doVoid_993() {
        BlockEntity class_25862;
        BlockEntityUtil2 blockEntityUtil2;
        BlockPos class_23382;
        BlockEntityUtil2 blockEntityUtil22;
        int n;
        block19: {
            block20: {
                BlockEntityUtil2 blockEntityUtil23;
                block17: {
                    block18: {
                        long l = longValue ^ 0x4BA436038905L;
                        n = VoidUtil8.getInt_78();
                        blockEntityUtil23 = blockEntityUtil22 = class_23382;
                        if (n != 0) break block17;
                        if (!((Boolean)blockEntityUtil23.booleanSetting_6.getValue()).booleanValue()) break block18;
                        blockEntityUtil2 = blockEntityUtil22;
                        if (n != 0) break block19;
                        BlockEntityUtil2 blockEntityUtil24 = blockEntityUtil2;
                        BlockEntityUtil2 blockEntityUtil25 = blockEntityUtil2;
                        BedBlockEntity class_25872 = blockEntityUtil24.BedBlockEntity;
                        if (blockEntityUtil25.calcBool_143(class_25872)) break block20;
                    }
                    blockEntityUtil23 = blockEntityUtil22;
                }
                Object var15_7 = null;
                BlockEntityUtil2 blockEntityUtil26 = blockEntityUtil23;
                blockEntityUtil26.BedBlockEntity = var15_7;
                return;
            }
            blockEntityUtil2 = blockEntityUtil22;
        }
        if (n == 0) {
            BlockEntityUtil2 blockEntityUtil27 = blockEntityUtil2;
            if (blockEntityUtil27.BedBlockEntity == null) {
                BlockEntityUtil2 blockEntityUtil28;
                block16: {
                    BlockEntityUtil2 blockEntityUtil24;
                    block0: for (Object object : WorldUtils.getBlockEntities((4 ^ 5) != 0)) {
                        do {
                            BedBlockEntity class_25873;
                            BlockEntity class_25863 = (BlockEntity)object;
                            if (n == 0) {
                                if (!(class_25863 instanceof BedBlockEntity)) continue block0;
                                class_25863 = class_25862;
                            }
                            BedBlockEntity class_25874 = (BedBlockEntity)class_25863;
                            BlockEntity class_25864 = class_25862;
                            float f2 = Vec3Util.calcFloat_3((Vec3i)class_25864.method_11016()) - ((Float)blockEntityUtil22.numberSetting_1.getValue()).floatValue();
                            f2 = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                            if (n == 0) {
                                if (f2 > 0) {
                                    blockEntityUtil24 = blockEntityUtil22;
                                    break block16;
                                }
                                BedBlockEntity class_25875 = class_25874;
                                BlockEntityUtil2 blockEntityUtil210 = blockEntityUtil22;
                                f2 = (float)blockEntityUtil210.calcBool_143(class_25875);
                            }
                            if (f2 == false) continue block0;
                            object = blockEntityUtil22;
                            var28_15.BedBlockEntity = class_25873 = class_25874;
                        } while (n != 0);
                        break block16;
                    }
                    blockEntityUtil24 = blockEntityUtil28 = blockEntityUtil22;
                }
                if (blockEntityUtil28.BedBlockEntity == null) {
                    return;
                }
            }
            blockEntityUtil2 = blockEntityUtil22;
        }
        BlockEntityUtil2 blockEntityUtil211 = blockEntityUtil2;
        BedBlockEntity class_25876 = blockEntityUtil211.BedBlockEntity;
        class_23382 = ((BlockEntity)class_25876).method_11016();
        if (((Boolean)blockEntityUtil2.booleanSetting_4.getValue()).booleanValue()) {
            RusherHackAPI.getRotationManager().updateRotation(class_23382);
            class_25862 = RusherHackAPI.getRotationManager().getLookRaycast(class_23382);
            if (class_25862.method_17783() == HitResult.class_240.MISS) {
                return;
            }
        } else {
            class_25862 = new BlockHitResult(Vec3.method_24953((Vec3i)class_23382), Direction.UP, class_23382, (3 & 4) != 0);
        }
        Minecraft class_3102 = Globals.Minecraft;
        BlockEntity class_25865 = class_25862;
        InteractionHand class_12682 = InteractionHand.MAIN_HAND;
        LocalPlayer class_7462 = class_3102.player;
        MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
        class_6362.method_2896(class_7462, class_12682, (BlockHitResult)class_25865);
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        InteractionHand class_12683 = InteractionHand.MAIN_HAND;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        ChatTypeDecoration.method_6104(class_12683);
        BlockEntityUtil2 blockEntityUtil25 = blockEntityUtil22;
        blockEntityUtil25.timer.reset();
        Object var58_28 = null;
        BlockEntityUtil2 blockEntityUtil213 = blockEntityUtil25;
        blockEntityUtil213.BedBlockEntity = var58_28;
    }

    private boolean calcBool_141(BlockPos object, Direction class_23502) {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x17C2294BE5FEL;
                        int n = VoidUtil8.getInt_79();
                        BlockEntityUtil2 blockEntityUtil2 = blockEntityUtil22;
                        BlockEntityUtil2 blockEntityUtil22 = object;
                        object = blockEntityUtil2;
                        bl2 = super.calcBool_140((BlockPos)blockEntityUtil22);
                        if (n == 0) break block2;
                        if (bl2) break block3;
                        bl = super.calcBool_140(blockEntityUtil22.method_10093(class_23502.method_10153()));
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
    }

    private boolean calcBool_142(BlockState class_26802, BlockPos object, Direction class_23502) {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x6A279FD42ED4L;
                        BlockEntityUtil2 blockEntityUtil2 = blockEntityUtil22;
                        BlockEntityUtil2 blockEntityUtil22 = object;
                        object = blockEntityUtil2;
                        blockEntityUtil22 = blockEntityUtil22.method_10084();
                        int n = VoidUtil8.getInt_78();
                        BlockEntityUtil2 blockEntityUtil23 = blockEntityUtil22;
                        BlockState class_26803 = class_26802;
                        Object object2 = object;
                        bl2 = ((BlockEntityUtil2)object2).calcBool_145(class_26803, (BlockPos)blockEntityUtil23);
                        if (n != 0) break block2;
                        if (!bl2) break block3;
                        BlockPos class_23382 = blockEntityUtil22.method_10093(class_23502.method_10153());
                        BlockState class_26804 = class_26802;
                        Object object3 = object;
                        bl = ((BlockEntityUtil2)object3).calcBool_145(class_26804, class_23382);
                        if (n != 0) break block4;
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

    private boolean calcBool_143(BedBlockEntity object) {
        float f;
        BedRule class_121952;
        BlockEntityUtil2 blockEntityUtil2;
        int n;
        block19: {
            Direction class_23502;
            BlockState class_26802;
            block20: {
                boolean bl;
                block17: {
                    block18: {
                        block16: {
                            boolean bl2;
                            block14: {
                                block15: {
                                    long l = longValue ^ 0x55B9FD0CDE53L;
                                    n = VoidUtil8.getInt_79();
                                    BlockEntityUtil2 blockEntityUtil22 = blockEntityUtil2;
                                    blockEntityUtil2 = object;
                                    object = blockEntityUtil22;
                                    Object object2 = blockEntityUtil2;
                                    if (n != 0) {
                                        if (object2 == null) {
                                            return 3 >> 2;
                                        }
                                        Minecraft class_3102 = Globals.Minecraft;
                                        ClientLevel NarrationElementOutput = class_3102.level;
                                        BlockEntityUtil2 blockEntityUtil23 = blockEntityUtil2;
                                        object2 = NarrationElementOutput.method_75728().method_75697(EnvironmentAttributes.BED_RULE, ((BlockEntity)blockEntityUtil23).method_11016());
                                    }
                                    class_121952 = (BedRule)object2;
                                    bl2 = class_121952.explodes();
                                    if (n == 0) break block14;
                                    if (bl2) break block15;
                                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                                    ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                                    BedRule.class_12196 class_121962 = class_121952.canSleep();
                                    bl2 = class_121962.method_75646((Level)NarrationSupplier);
                                    if (n == 0) break block14;
                                    if (bl2) break block16;
                                }
                                bl2 = false;
                            }
                            return bl2;
                        }
                        BlockEntityUtil2 blockEntityUtil24 = blockEntityUtil2;
                        class_121952 = ((BlockEntity)blockEntityUtil24).method_11016();
                        Minecraft SaveAllCommand = Globals.Minecraft;
                        BedRule class_121953 = class_121952;
                        ClientLevel NarrationThunk = SaveAllCommand.level;
                        class_26802 = ((Level)NarrationThunk).method_8320((BlockPos)class_121953);
                        EnumProperty class_27542 = HorizontalDirectionalBlock.FACING;
                        BlockState class_26803 = class_26802;
                        class_23502 = (Direction)((StateHolder)class_26803).method_11654((Property)class_27542);
                        BlockEntityUtil2 blockEntityUtil25 = blockEntityUtil2;
                        bl = ((BlockEntity)blockEntityUtil25).method_11015();
                        if (n != 0) {
                            if (bl) {
                                return (3 & 4) != 0;
                            }
                            bl = super.calcBool_141((BlockPos)class_121952, class_23502);
                        }
                        if (n == 0) break block17;
                        if (!bl) break block18;
                        float f2 = Vec3Util.calcFloat_3((Vec3i)class_121952) - ((Float)((BlockEntityUtil2)object).numberSetting_1.getValue()).floatValue();
                        f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                        if (n == 0) break block19;
                        if (f <= 0) break block20;
                    }
                    bl = false;
                }
                return bl;
            }
            Direction class_23503 = class_23502;
            BedRule class_121954 = class_121952;
            BlockState class_26804 = class_26802;
            Object object3 = object;
            f = (float)((BlockEntityUtil2)object3).calcBool_142(class_26804, (BlockPos)class_121954, class_23503);
        }
        if (n != 0) {
            if (f != false) {
                return 3 >> 2;
            }
            Minecraft class_3105 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3105.player;
            f = (float)((Player)class_7462).method_68878();
        }
        if (n != 0) {
            if (f == false) {
                blockEntityUtil2 = Vec3.method_24955((Vec3i)class_121952);
                Minecraft SaveOffCommand = Globals.Minecraft;
                AABB InfestedBlock = new AABB(blockEntityUtil2.method_10216() - 8.0, blockEntityUtil2.method_10214() - 5.0, blockEntityUtil2.method_10215() - 8.0, blockEntityUtil2.method_10216() + 8.0, blockEntityUtil2.method_10214() + 5.0, blockEntityUtil2.method_10215() + 8.0);
                Class<Monster> clazz = Monster.class;
                ClientLevel ScreenNarrationCollector = SaveOffCommand.level;
                return ((EntityGetter)ScreenNarrationCollector).method_18467(clazz, InfestedBlock).isEmpty();
            }
            f = 1.0f;
        }
        return (boolean)f;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean calcBool_144(Entity var1_1) {
        block31: {
            block32: {
                block35: {
                    block36: {
                        block33: {
                            block34: {
                                var2_2 = BlockEntityUtil2.longValue ^ 19058080728516L;
                                var4_3 = VoidUtil8.getInt_79();
                                v0 = this;
                                this = var1_1 /* !! */ ;
                                var1_1 /* !! */  = v0;
                                var6_4 = Globals.Minecraft;
                                var10_5 = var6_4.player;
                                var9_6 = (IMixinEntity)this;
                                v1 = var9_6.invokeCanAddPassenger((Entity)var10_5);
                                if (var4_3 != 0) {
                                    if (!v1) {
                                        return (boolean)(2 & 5);
                                    }
                                    v1 = this instanceof AbstractHorse;
                                }
                                if (var4_3 == 0) break block31;
                                if (!v1) break block32;
                                var5_7 = (AbstractHorse)this;
                                v2 = (Boolean)var1_1 /* !! */ .booleanSetting_9.getValue();
                                if (var4_3 != 0) {
                                    if (v2) {
                                        var13_10 = var5_7;
                                        v2 = var13_10.method_6727();
                                        if (var4_3 != 0) {
                                            if (!v2) {
                                                return (boolean)(3 & 4);
                                            } else {
                                                ** GOTO lbl-1000
                                            }
                                        }
                                    } else lbl-1000:
                                    // 3 sources

                                    {
                                        var16_11 = var5_7;
                                        v2 = ((AgeableMob)var16_11).method_6109();
                                    }
                                }
                                if (var4_3 != 0) {
                                    if (v2) {
                                        return (boolean)(3 & 4);
                                    }
                                    v2 = this instanceof Donkey;
                                }
                                if (var4_3 == 0) break block33;
                                if (v2) break block34;
                                v3 = this instanceof Mule;
                                if (var4_3 == 0) break block35;
                                if (!v3) break block36;
                            }
                            v2 = (Boolean)var1_1 /* !! */ .booleanSetting_8.getValue();
                        }
                        return v2;
                    }
                    v3 = this instanceof Llama;
                }
                if (var4_3 != 0) {
                    if (v3) {
                        return (Boolean)var1_1 /* !! */ .booleanSetting_5.getValue();
                    }
                    v3 = this instanceof Camel;
                }
                if (var4_3 != 0) {
                    if (v3) {
                        return (Boolean)var1_1 /* !! */ .booleanSetting_7.getValue();
                    }
                    v3 = (Boolean)var1_1 /* !! */ .booleanSetting_3.getValue();
                }
                return v3;
            }
            v1 = this instanceof Boat;
        }
        if (var4_3 != 0) {
            if (v1) {
                return (Boolean)var1_1 /* !! */ .booleanSetting_2.getValue();
            }
            v1 = this instanceof Minecart;
        }
        if (var4_3 != 0) {
            if (v1) {
                var19_12 = var5_8 = (Minecart)this;
                v4 = var19_12.method_64272();
                if (var4_3 != 0) {
                    if (v4) {
                        v4 = (Boolean)var1_1 /* !! */ .booleanSetting.getValue();
                        if (var4_3 != 0) {
                            if (v4) {
                                return 5 >> 2;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        v4 = false;
                    }
                }
                return v4;
            }
            v1 = this instanceof Pig;
        }
        if (var4_3 != 0) {
            if (v1) {
                var22_13 = var5_9 = (Pig)this;
                v1 = ((Mob)var22_13).method_66672();
                if (var4_3 != 0) {
                    if (v1) {
                        return (Boolean)var1_1 /* !! */ .booleanSetting_1.getValue();
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = false;
            }
        }
        return v1;
    }

    public BlockEntityUtil2() {
        long l = longValue ^ 0x68E7E7F92D4DL;
        BlockEntityUtil2 blockEntityUtil2 = this;
        long cfr_ignored_0 = 0x22A323157C83BE0L ^ l;
        long cfr_ignored_1 = 0x260E71ACD06059DEL ^ l;
        super("AutoMount", "Automatically mount entities", ModuleCategory.MISC);
        BlockEntityUtil2 blockEntityUtil22 = this;
        long cfr_ignored_2 = 0x787C6AF0F53F7937L ^ l;
        blockEntityUtil2.nullSetting = new NullSetting("Targets");
        BlockEntityUtil2 blockEntityUtil23 = this;
        long cfr_ignored_3 = 0x47F6075DFC015651L ^ l;
        blockEntityUtil22.booleanSetting_3 = new BooleanSetting("Horses", 5 >> 2);
        BlockEntityUtil2 blockEntityUtil24 = this;
        long cfr_ignored_4 = 0x2A033E4637606FE1L ^ l;
        blockEntityUtil2.booleanSetting_8 = new BooleanSetting("Donkeys", (3 & 5) != 0);
        BlockEntityUtil2 blockEntityUtil25 = this;
        long cfr_ignored_5 = 0x62B6E835C05BDE46L ^ l;
        blockEntityUtil2.booleanSetting_5 = new BooleanSetting("Llamas", 5 >> 2);
        BlockEntityUtil2 blockEntityUtil26 = this;
        long cfr_ignored_6 = 0x4768F91A10CB50DCL ^ l;
        blockEntityUtil2.booleanSetting_7 = new BooleanSetting("Camels", (4 ^ 5) != 0);
        BlockEntityUtil2 blockEntityUtil27 = this;
        long cfr_ignored_7 = 0x3F1CB1599BF03EE1L ^ l;
        blockEntityUtil2.booleanSetting_2 = new BooleanSetting("Boats", (2 ^ 3) != 0);
        BlockEntityUtil2 blockEntityUtil28 = this;
        long cfr_ignored_8 = 0x44A5B7A3621D68F2L ^ l;
        blockEntityUtil2.booleanSetting = new BooleanSetting("Minecarts", 3 >> 1);
        BlockEntityUtil2 blockEntityUtil29 = this;
        long cfr_ignored_9 = 0x5379DEE8E2475871L ^ l;
        blockEntityUtil2.booleanSetting_1 = new BooleanSetting("Pigs", 5 >> 2);
        BlockEntityUtil2 blockEntityUtil210 = this;
        long cfr_ignored_10 = 0x4447C411CF667140L ^ l;
        blockEntityUtil2.booleanSetting_6 = new BooleanSetting("Beds", (3 & 4) != 0);
        BlockEntityUtil2 blockEntityUtil211 = this;
        long cfr_ignored_11 = 0x3592D40454D9C2F2L ^ l;
        blockEntityUtil2.numberSetting_1 = new NumberSetting<Float>("Range", Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        BlockEntityUtil2 blockEntityUtil212 = this;
        long cfr_ignored_12 = 0x3C1A196D4AB8155L ^ l;
        long cfr_ignored_13 = 0x6EB4A31A22E47EE1L ^ l;
        blockEntityUtil2.numberSetting = new NumberSetting<Integer>("Delay", 3 >> 2, 3 ^ 3, 20);
        BlockEntityUtil2 blockEntityUtil213 = this;
        long cfr_ignored_14 = 0x1D8D94D5307C75D2L ^ l;
        blockEntityUtil2.booleanSetting_9 = new BooleanSetting("Tamed", (3 & 5) != 0);
        BlockEntityUtil2 blockEntityUtil214 = this;
        long cfr_ignored_15 = 0x66B1A26CE291454FL ^ l;
        blockEntityUtil2.booleanSetting_4 = new BooleanSetting("Rotate", (4 ^ 5) != 0);
        BlockEntityUtil2 blockEntityUtil215 = this;
        blockEntityUtil2.timer = new Timer();
        long cfr_ignored_16 = 0x18D1583ADA2E25F2L ^ l;
        Setting[] settingArray = new Setting[7];
        settingArray[3 >> 2] = this.booleanSetting_3;
        settingArray[3 & 5] = this.booleanSetting_8;
        settingArray[2] = this.booleanSetting_5;
        settingArray[3] = this.booleanSetting_2;
        settingArray[4] = this.booleanSetting;
        settingArray[5] = this.booleanSetting_1;
        long cfr_ignored_17 = 0x4584CD20AEC706F3L ^ l;
        settingArray[6] = this.booleanSetting_6;
        blockEntityUtil2.nullSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5];
        settingArray2[3 ^ 3] = this.nullSetting;
        settingArray2[5 >> 2] = this.numberSetting_1;
        settingArray2[2] = this.numberSetting;
        settingArray2[3] = this.booleanSetting_9;
        settingArray2[4] = this.booleanSetting_4;
        this.registerSettings(settingArray2);
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block14: {
            Object object2;
            block13: {
                boolean bl;
                block12: {
                    int n;
                    block10: {
                        block11: {
                            block7: {
                                block8: {
                                    block9: {
                                        long l = longValue ^ 0x3B9119CBBBL;
                                        n = VoidUtil8.getInt_78();
                                        BlockEntityUtil2 blockEntityUtil2 = object3;
                                        Object object3 = object;
                                        object = blockEntityUtil2;
                                        if (n != 0) break block7;
                                        Minecraft class_3102 = Globals.Minecraft;
                                        LocalPlayer class_7462 = class_3102.player;
                                        if (((Entity)class_7462).method_5765()) break block8;
                                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                                        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                        bl = ChatTypeDecoration.method_5715();
                                        if (n != 0) break block9;
                                        if (bl) break block8;
                                        Minecraft SaveAllCommand = Globals.Minecraft;
                                        LocalPlayer class_7464 = SaveAllCommand.player;
                                        bl = ((LivingEntity)class_7464).method_6113();
                                    }
                                    if (n != 0) break block10;
                                    if (!bl) break block11;
                                }
                                Object object4 = object;
                                ((BlockEntityUtil2)object4).timer.reset();
                                Object var24_10 = null;
                                Object object5 = object4;
                                ((BlockEntityUtil2)object5).Entity = var24_10;
                                Object var28_12 = null;
                                Object object6 = object;
                                ((BlockEntityUtil2)object6).BedBlockEntity = var28_12;
                            }
                            return;
                        }
                        Object object7 = object;
                        bl = ((BlockEntityUtil2)object7).timer.ticksPassed((Integer)((BlockEntityUtil2)object7).numberSetting.getValue());
                    }
                    if (n != 0) break block12;
                    if (!bl) {
                        return;
                    }
                    object2 = object;
                    if (n != 0) break block13;
                    bl = super.isEnabled_2082();
                }
                if (bl) break block14;
                object2 = object;
            }
            super.doVoid_993();
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean isEnabled_2082() {
        block20: {
            block21: {
                block22: {
                    block23: {
                        var1_1 = BlockEntityUtil2.longValue ^ 1693953256732L;
                        var3_2 = VoidUtil8.getInt_79();
                        var6_4 = var5_3 = this;
                        v0 /* !! */  = var6_4.Entity;
                        if (var3_2 == 0) break block20;
                        if (v0 /* !! */  == null) break block21;
                        v1 = var5_3;
                        if (var3_2 == 0) break block22;
                        var9_5 = v1;
                        var12_6 = var9_5.Entity;
                        if (var12_6.method_31481()) break block23;
                        v1 = var5_3;
                        if (var3_2 == 0) break block22;
                        var15_7 = v1;
                        var18_8 = var15_7.Entity;
                        if (!var18_8.method_5805()) break block23;
                        var21_9 = var5_3;
                        v0 /* !! */  = var21_9.Entity;
                        if (var3_2 == 0) break block20;
                        var24_10 /* !! */  = v0 /* !! */ ;
                        if (!(BlockHitResultUtil.calcFloat_24(var24_10 /* !! */ ) > ((Float)var5_3.numberSetting_1.getValue()).floatValue())) break block21;
                    }
                    v1 = var5_3;
                }
                var28_11 = null;
                var27_12 = v1;
                var27_12.Entity = var28_11;
            }
            var31_13 = var5_3;
            v0 /* !! */  = var31_13.Entity;
        }
        if (var3_2 != 0) {
            if (v0 /* !! */  == null) {
                block19: {
                    var34_14 = Globals.Minecraft;
                    var37_15 = var34_14.player;
                    block0: for (Entity v2 : WorldUtils.getEntitiesSorted((Entity)var37_15)) {
                        do {
                            this = v2 /* !! */ ;
                            var40_17 = v2 /* !! */ ;
                            cfr_temp_0 = BlockHitResultUtil.calcFloat_24(var40_17) - ((Float)var5_3.numberSetting_1.getValue()).floatValue();
                            v3 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                            if (var3_2 != 0) {
                                if (v3 > 0) {
                                    v4 = var5_3;
                                    break block19;
                                }
                                var44_19 = this;
                                var43_18 = var5_3;
                                v3 = (float)var43_18.calcBool_144((Entity)var44_19);
                            }
                            if (v3 == false) continue block0;
                            v2 /* !! */  = var5_3;
                            var48_21 = this;
                            var47_20.Entity = var48_21;
                        } while (var3_2 == 0);
                        break block19;
                    }
                    v4 = var5_3;
                }
                var51_22 = v4;
                v0 /* !! */  = var51_22.Entity;
                if (var3_2 != 0) {
                    if (v0 /* !! */  == null) {
                        return (boolean)(2 & 5);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v0 /* !! */  = var5_3.booleanSetting_4.getValue();
            }
        }
        v5 = ((Boolean)v0 /* !! */ ).booleanValue();
        if (var3_2 != 0) {
            if (v5 != 0) {
                var54_23 = var5_3;
                var58_24 = var54_23.Entity;
                var57_25 = RusherHackAPI.getRotationManager();
                var57_25.updateRotation(var58_24);
                var61_26 = var5_3;
                var65_27 = var61_26.Entity;
                var64_28 = RusherHackAPI.getRotationManager();
                v5 = var64_28.isLookingAt(var65_27);
                if (var3_2 != 0) {
                    if (v5 == 0) {
                        return (boolean)(2 ^ 3);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                var68_29 = var5_3;
                var74_30 = InteractionHand.MAIN_HAND;
                var73_31 = var68_29.Entity;
                HolderUtil.calcBool_167(var73_31, var74_30);
                v6 = var5_3;
                v6.timer.reset();
                var72_32 = null;
                var71_33 = v6;
                var71_33.Entity = var72_32;
                v5 = 5 >> 2;
            }
        }
        return (boolean)v5;
    }

    private boolean calcBool_145(BlockState class_26802, BlockPos object) {
        long l = longValue ^ 0x63802C45E1ABL;
        int n = VoidUtil8.getInt_79();
        BlockEntityUtil2 blockEntityUtil2 = blockEntityUtil22;
        BlockEntityUtil2 blockEntityUtil22 = object;
        object = blockEntityUtil2;
        Minecraft class_3102 = Globals.Minecraft;
        BlockEntityUtil2 blockEntityUtil23 = blockEntityUtil22;
        ClientLevel NarrationElementOutput = class_3102.level;
        BlockState class_26803 = class_26802;
        boolean bl = ((BlockBehaviour.class_4971)class_26803).method_26228((BlockGetter)NarrationElementOutput, (BlockPos)blockEntityUtil23);
        if (n != 0) {
            if (!bl) {
                return (2 ^ 3) != 0;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        BlockEntityUtil2.longValue = VectorUtil.calcUtil3_2(-8007534221234281460L, -516357784105104149L, MethodHandles.lookup().lookupClass()).calcLong_10(124808701971873L);
                        BlockEntityUtil2.listOfObject = new Object[169];
                        BlockEntityUtil2.listOfString_2 = new String[169];
                        BlockEntityUtil2.doVoid_994();
                        BlockEntityUtil2.map = new HashMap<K, V>(13);
                        var11 = BlockEntityUtil2.longValue ^ 11019974348085L;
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
                        var20_3 = new String[15];
                        var18_4 = 0;
                        var17_5 = "\u0013W H\u0017\u001b5s\u00ec\u00fe\u0010\u0003\u00a1\u00dd\u001aWZg\u00f6\u00cfwK>{\u008a\u00c5,\u0018&\u00c1s\u00a9\u0010\u0091\u00f56R\u00aby\u0010\u00b2\u00ee{[>\u00ac\r\u00c5\u00a4\u0010\u00d5\u00b6\u00cc\td\u00b5D\bk\u00f3Z*\u00fd\u008c\u00a0\u001b\u0010\u00e2\u00a6/\u0013\u00da\u00c7\u0084K\u00c5\u0007\u00cc\u007f\u00c9`\u00cf\u00ee\u0010\u00cb\u00e3b~B,\u00f6D\u00c4\u00e4\u0090x\u00c1-O7\u0010Yw\t1s\u00b7\u001aa`\u0097+5\u00c27?\u00ec\u0010}\u00e3:\u00d7\u009c$\u00e1;\u0086Wj.\u00a1\u00bdtQ\u0010\u00c0O\u00a7C\u00f6\u00d7\u00a1\u009d\u00f3\u00c4\u0084e\u00f7\u00eau\u00d4\u0010\u0017\u00f9v\u00869S\u00bb\u00d3\u00db\u0083\u0007\u00c7+\u00c1\\\u0089\u0010l\u00fc\u0011\u0082{\u00db\u0097\u00dc\u00fe\u00df\u00cc\u00b4Ohj\u00a0\u0010\u0094\u00b8<\u0013\u0091/\u0007\u008a\u00a0\u0082p5u\"\u00b3\u00ce\u0010\u00ed\u00ae\u00ce\u00f4\u00a4&;v\u0095=\u00e0\u000e{\u00a8\u00b6\u00a7\u0018\u00b8t\u00baA\u008c8\u0084g_;\\2\u00e3\u00ba\u00a6\u00d8\f\u00fd\u0012\u00b0[6F\u00c2";
                        var19_6 = "\u0013W H\u0017\u001b5s\u00ec\u00fe\u0010\u0003\u00a1\u00dd\u001aWZg\u00f6\u00cfwK>{\u008a\u00c5,\u0018&\u00c1s\u00a9\u0010\u0091\u00f56R\u00aby\u0010\u00b2\u00ee{[>\u00ac\r\u00c5\u00a4\u0010\u00d5\u00b6\u00cc\td\u00b5D\bk\u00f3Z*\u00fd\u008c\u00a0\u001b\u0010\u00e2\u00a6/\u0013\u00da\u00c7\u0084K\u00c5\u0007\u00cc\u007f\u00c9`\u00cf\u00ee\u0010\u00cb\u00e3b~B,\u00f6D\u00c4\u00e4\u0090x\u00c1-O7\u0010Yw\t1s\u00b7\u001aa`\u0097+5\u00c27?\u00ec\u0010}\u00e3:\u00d7\u009c$\u00e1;\u0086Wj.\u00a1\u00bdtQ\u0010\u00c0O\u00a7C\u00f6\u00d7\u00a1\u009d\u00f3\u00c4\u0084e\u00f7\u00eau\u00d4\u0010\u0017\u00f9v\u00869S\u00bb\u00d3\u00db\u0083\u0007\u00c7+\u00c1\\\u0089\u0010l\u00fc\u0011\u0082{\u00db\u0097\u00dc\u00fe\u00df\u00cc\u00b4Ohj\u00a0\u0010\u0094\u00b8<\u0013\u0091/\u0007\u008a\u00a0\u0082p5u\"\u00b3\u00ce\u0010\u00ed\u00ae\u00ce\u00f4\u00a4&;v\u0095=\u00e0\u000e{\u00a8\u00b6\u00a7\u0018\u00b8t\u00baA\u008c8\u0084g_;\\2\u00e3\u00ba\u00a6\u00d8\f\u00fd\u0012\u00b0[6F\u00c2".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = BlockEntityUtil2.calcString_1008(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\fmg\u00b8{\u00ed\u00947\u00c5\u00a8\u00e5\u00de\u00ac\u00e6b08\u00f8e\u00c9\u0097\u00a7\u00f7\u00d2\u00de\u0013\u00c1\u00deOf4\u00a3\u00fd\u00be\u00dd[vI\u0017\f\u00b5<\u00d4\u009b\u009a\u0095\u00a9Y\u00c7\u0093*3f\u0094\u00c7\u00dd\u0098\u0081\u001a\u00c7P~$\u008e\u00e0GR45\u00bd\u00c1\u00846";
                            var19_6 = "\fmg\u00b8{\u00ed\u00947\u00c5\u00a8\u00e5\u00de\u00ac\u00e6b08\u00f8e\u00c9\u0097\u00a7\u00f7\u00d2\u00de\u0013\u00c1\u00deOf4\u00a3\u00fd\u00be\u00dd[vI\u0017\f\u00b5<\u00d4\u009b\u009a\u0095\u00a9Y\u00c7\u0093*3f\u0094\u00c7\u00dd\u0098\u0081\u001a\u00c7P~$\u008e\u00e0GR45\u00bd\u00c1\u00846".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = BlockEntityUtil2.calcString_1008(var21_9).intern();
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
                BlockEntityUtil2.listOfString = var20_3;
                BlockEntityUtil2.listOfString_1 = new String[15];
                BlockEntityUtil2.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00d3kK^\u00ea\u00ea\u0012\u00f7\u00b0\u0097`\u00f1\u00fda\u00ac\b\u00da\u00b9r\u00d7\u00a5\u0082`\u00f8";
                var5_15 = "\u00d3kK^\u00ea\u00ea\u0012\u00f7\u00b0\u0097`\u00f1\u00fda\u00ac\b\u00da\u00b9r\u00d7\u00a5\u0082`\u00f8".length();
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
        BlockEntityUtil2.listOfLong = var6_12;
        BlockEntityUtil2.listOfInteger = new Integer[3];
        BlockEntityUtil2.listOfString[0] = "\u00e4TW\u0095\u00b9\u0091+N\u00d9\u009b\u00f5{\u00fa\u0086\u00ca\u00c3";
        BlockEntityUtil2.listOfString[7] = "\u0090\u00db*+0\u00b9\u00f27";
        BlockEntityUtil2.listOfString_2[1] = "java/lang/Double";
        BlockEntityUtil2.listOfString_2[3] = "java/lang/Integer";
        BlockEntityUtil2.listOfString_2[13] = "java/lang/Boolean";
        BlockEntityUtil2.listOfString_2[25] = "java/lang/Void";
        BlockEntityUtil2.listOfString_2[34] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_472(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1008(byte[] byArray) {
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

    private static String calcString_1009(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xA57;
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
            BlockEntityUtil2.listOfString_1[n2] = BlockEntityUtil2.calcString_1008(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1246(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockEntityUtil2.calcString_1009(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1421(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1236(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2748;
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
            BlockEntityUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1237(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockEntityUtil2.calcInt_1236(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1422(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1238(long l, long l2) {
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
            case 0 -> 60;
            case 1 -> 23;
            case 2 -> 62;
            case 3 -> 61;
            case 4 -> 25;
            case 5 -> 12;
            case 6 -> 39;
            case 7 -> 19;
            case 8 -> 63;
            case 9 -> 1;
            case 10 -> 4;
            case 11 -> 13;
            case 12 -> 11;
            case 13 -> 55;
            case 14 -> 18;
            case 15 -> 36;
            case 16 -> 50;
            case 17 -> 3;
            case 18 -> 32;
            case 19 -> 22;
            case 20 -> 7;
            case 21 -> 53;
            case 22 -> 49;
            case 23 -> 17;
            case 24 -> 26;
            case 25 -> 56;
            case 26 -> 29;
            case 27 -> 40;
            case 28 -> 45;
            case 29 -> 54;
            case 30 -> 34;
            case 31 -> 8;
            case 32 -> 48;
            case 33 -> 38;
            case 34 -> 46;
            case 35 -> 41;
            case 36 -> 30;
            case 37 -> 21;
            case 38 -> 37;
            case 39 -> 31;
            case 40 -> 52;
            case 41 -> 27;
            case 42 -> 15;
            case 43 -> 0;
            case 44 -> 20;
            case 45 -> 47;
            case 46 -> 28;
            case 47 -> 33;
            case 48 -> 10;
            case 49 -> 5;
            case 50 -> 51;
            case 51 -> 9;
            case 52 -> 24;
            case 53 -> 59;
            case 54 -> 2;
            case 55 -> 43;
            case 56 -> 57;
            case 57 -> 6;
            case 58 -> 35;
            case 59 -> 58;
            case 60 -> 42;
            case 61 -> 14;
            case 62 -> 16;
            default -> 44;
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
        BlockEntityUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_994() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "}\u0015Z\bG\u0011}\u0015MTK\u001eg^MJK\u000b`/\u0019\u0012\u001c";
        objectArray[1] = Double.TYPE;
        BlockEntityUtil2.listOfString_2[1] = "java/lang/Double";
        objectArray[2] = "Q\f\u0007_h!M\u0016\u0005\u0003r5]\u0015N\u0012v=[\u0010\u0014_s9N\u0012N\u030d";
        objectArray[3] = Integer.TYPE;
        BlockEntityUtil2.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "iu\u0014uqBuo\u0016)kVel]8o^ci\u0007ujZvk]\u04b5";
        objectArray[5] = "^k\u0013\u000e`7^k\u0004Rl8D \u0004Ll-CQV\u0015<";
        objectArray[6] = "|v2Z\u0018$|v%\u0006\u0014+f=%\u0018\u0014>aLuEE";
        objectArray[7] = "\u0010\"I$\nI\u001b-XkiD\u000e+";
        objectArray[8] = "[\u00104\u0014\u001eG[\u0010#H\u0012HA[#V\u0012]F*r\u000e@";
        objectArray[9] = "?-\u0004+sa?-\u0013w\u007fn%f\u0013i\u007f{\"\u0017B6&:";
        objectArray[10] = "}\u0019\\\u001a\u0007$a\u0003^F\u001d0q\u0000\u0015W\u00198w\u0005O\u001a\u0014!{E|X\u001a3s\u0007H";
        objectArray[11] = "\u001eI=`\u0012\n\u0002S?<\b\u001e\u0012Pt-\u000f\r\u0014\u0015)+\u0014\u000b\u0018U=`\"\u0010\u001eW?/\u000e,\u0014O.'\u000e\u0018";
        objectArray[12] = "N_\n&\u001f\u0012N_\u001dz\u0013\u001dT\u0014\u001dd\u0013\bSeO<GI";
        objectArray[13] = Boolean.TYPE;
        BlockEntityUtil2.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = "Li\u0014EK-Ps\u0016\u0019Q9@p]\bU1Fu\u0007EX(J5\u0012\bZ=Ph\u001c\u0019JvFu\u0007\u0002M!\rR>\u0002A1M^\u001d\u001fP,Z";
        objectArray[15] = "\u001fqD'\u0019\u0003\u001fqS{\u0015\f\u0005:Se\u0015\u0019\u0002K\u0001;M]";
        objectArray[16] = "V\fm%\t\u0014J\u0016oy\u0013\u0000Z\u0015$h\u0014\u0013\\Pyn\u000f\u0015P\u0010m%(\u0004M\nce\u001c";
        objectArray[17] = "\u0006n\u0004=q\u0014\ra\u0015r\u0010\u001a\u0006j\u0011(";
        objectArray[18] = "\u0014\u001f\u001f\u0006P\u0012\u0014\u001f\bZ\\\u001d\u000eT\bD\\\b\t%Z\u001c\u0004M";
        objectArray[19] = "\u0006\u0011snrY\r\u001eb!\u001eZ\u0003\u001c`n2";
        objectArray[20] = "-j\u0017\u000b\u000bb-j\u0000W\u0007m7!\u0000I\u0007x0PR\u0013_>";
        objectArray[21] = "[lC\t\u000f\nGvAU\u0015\u001eWu\nD\u0012\rQ0QS\u0014\u0013G0pN\u0010\u001aF";
        objectArray[22] = "u-\u0003\u0011\u0011)u-\u0014M\u001d&of\u0014S\u001d3h\u0017E\nDw";
        objectArray[23] = "vk \u001b<\u001e}d1T[\u001cho1\u001f`";
        objectArray[24] = "l@/TmTpZ-\bw@`Yf\u0019pSf\u001c;\u001fkUj\\/TQTnP-\bLDwF!\u0014x";
        objectArray[25] = Void.TYPE;
        BlockEntityUtil2.listOfString_2[25] = "java/lang/Void";
        objectArray[26] = "~[[9\rR`SAvjSqHL,LU";
        objectArray[27] = "+\u0000\u0014\u00110]7\u001a\u0016M*I'\u0019]\\.A!\u001c\u0007\u0011#X-\\\u0000F1\\!\u001f]v\u0010G0\u0013\u0007V-F\t\u0013\u001d^%M6";
        objectArray[28] = "\n@zn2H\u0014H`!PT\u0013U";
        objectArray[29] = "uP\r\u001esQiJ\u000fBiEyIDSmM\u007fL\u001e\u001e`Ts\f8ErL\u007fP\"QbO[r#";
        objectArray[30] = "Y\t(\u0002ZWE\u0013*^@CU\u0010aODKS\u0015;\u0002IR_U:XANEU\u0018CZNR.;EDQ";
        objectArray[31] = "\r|RdQb\u0011fP8Kv\u0001e\u001b)O~\u0007`Ad\u00e9";
        objectArray[32] = "\u0001c16st\u0001c&j\u007f{\u001b(&t\u007fn\u001cYt*(%";
        objectArray[33] = "2\r\"\n3-.\u0017 V)9>\u0014kG-18\u00111\n\u0407";
        objectArray[34] = Float.TYPE;
        BlockEntityUtil2.listOfString_2[34] = "java/lang/Float";
        objectArray[35] = "VK},e\u0010]Dlc\r\u0010SK\u007f";
        objectArray[36] = "/5\u0001\u001cto3/\u0003@n{#,HQjs%)\u0012\u001cow0+H@ct$\"\u0014\u001c\u026b";
        objectArray[37] = "a@<x#9jO-7^!yH$~";
        objectArray[38] = "kH{\u0006\u001d\rBqg\u001c\u001fQXew\u001fT@_vqZ\tFDp}\u001a\u001d\rca`\u0000\u0013MW?";
        objectArray[39] = "\u001fPt\u0011u+\u0003JvMo?\u0013I=\\k7\u0015Lg\u0011f.\u0019\fuZf*\u0005Pv\u0011j1\u0014W\u007fZ)\u0013\u001fFfSb\u001d\u0011VvXh,\t";
        objectArray[40] = "D,\u000eZlmX6\f\u0006vyH5G\u0017rqN0\u001dZ\u007fhBp\u000f\u0011\u007fl^,\fZswO+\u0005\u00110UD:\u001c\u0018{";
        objectArray[41] = "oeb\u0006<,F\\~\u001c>p\\Hn\u001fua[[hZ(g@]d\u001a<,gLy\u00002lS\u0012";
        objectArray[42] = "@M\u0011wLB\\W\u0013+VVLTX:QEJ\u0011\u00156SZNQ\u0012w[OLZ\u0006-WXALX\u001aQZB^\u0018={OLZ\u0006-WXA";
        objectArray[43] = "D9sY\u0018iX#q\u0005\u0002}H :\u0014\u0005nNeg\u0012\u001ehB%sY$iG'G\u0012\u001ehB%s";
        objectArray[44] = "\u0011\n@>dv\u0011\nWbhy\u000bAW|hl\f0\u0006#:'";
        objectArray[45] = "Na|$=\u0010Nakx1\u001fT*kf1\nS[:9eI";
        objectArray[46] = "\u0013W,9\u001d\u001c\u0013W;e\u0011\u0013\t\u001c;{\u0011\u0006\u000emj!HE";
        objectArray[47] = "(\u0013b5+#(\u0013ui',2Xuw'95)')tzp";
        objectArray[48] = "M\u0006\u0015\u001aB\u0014M\u0006\u0002FN\u001bWM\u0002XN\u000eP<P\u0006\u001eD\u0014";
        objectArray[49] = "\u0015#G\u0006},\u0015#PZq#\u000fhPDq6\b\u0019\u0002\u001a!|NbPDq6\b\u0019\u0002\u001a!|M";
        objectArray[50] = "@\u000bo\r5B@\u000bxQ9MZ@xO9X]1*\u001ak\u001c";
        objectArray[51] = "b)1akQb)&=g^xb&#gK\u007f\u0013t}4\b9";
        objectArray[52] = "5FeIg\u00045Fr\u0015k\u000b/\rr\u000bk\u001e(|#P<T";
        objectArray[53] = "\u0012@5\nEw\u0019O$E(t\u0015Q\"\u0019\ny\u0014D";
        objectArray[54] = "uj\"uqMuj5)}Bo!57}WhPgi-\u001d.";
        objectArray[55] = "h3$H\u000e\u001dh33\u0014\u0002\u0012rx3\n\u0002\u0007u\tfU[";
        objectArray[56] = "5YMK\u0015\u0018>V\\\u0004x\u0018>KH";
        objectArray[57] = "\u0000\bU5}t\u0000\bBiq{\u001aCBwqn\u001d2\u0013((";
        objectArray[58] = "5q$)1\u00105q3u=\u001f/:3k=\n(Kb4dJ";
        objectArray[59] = "$[\u000b=na$[\u001cabn>\u0010\u001c\u007fb{9aM$6<";
        objectArray[60] = "r'\u001bdi#n=\u00198s7~>R)w?x;\bdY";
        objectArray[61] = "e\u0016Tv>Ce\u0016C*2L\u007f]C42Yx,\u0013ae\u001f";
        objectArray[62] = " BS\u0007O\u0001 BD[C\u000e:\tDEC\u001b=x\u0015\u001a\u001bL-KFZQ7|\u0013\u0017";
        objectArray[63] = "\r-\u0010\u0007x8\r-\u0007[t7\u0017f\u0007Et\"\u0010\u0017R\u001a#";
        objectArray[64] = "sUAC\fIsUV\u001f\u0000Fi\u001eV\u0001\u0000Sno\u0004_W\u0019";
        objectArray[65] = "O(E\u0006\u0018BO(RZ\u0014MUcRD\u0014XR\u0012\u0003\u001dM\u001d";
        objectArray[66] = "iv\u0017aZ\u000biv\u0000=V\u0004s=\u0000#V\u0011tLRv\u0005P";
        objectArray[67] = "\u0007\u0014t\u001d%!\u0004\u0014+\u0018\u001dx\u0001\u0002J\twJ\u0000\u0012m\u0015{~\u0016nj\n,j\u0014V\u007fK~om\u000ev\u0018gp\u0010Po\n,\u0011";
        objectArray[68] = "t\u001cn6p4!An0\u0017\u04a3OY~pf >Yy(jJ2Cl/g%&Xf2\u001742M !(7 Y%M&!q\u001ca2zvtD\u001c";
        objectArray[69] = "\u001a\t \u00166CSQz\u00131sFZ6\u001f.\u001ft\u000eu@yH#\u000eu\u0019y\u0002YY(\u0014-\u0017#";
        objectArray[70] = "/\u001dA\u0017,| J@r$+7C\u0018\u001e\u0016x{\u0013@BAw \u001dE\u000f>+w\u0018\u001dr";
        objectArray[71] = "RN\u0019\u0018&\u007f\u0007\u0013\u0019\u001eAhiHS\u0000+0\u0000L\u0015\u000e3\u0001UL\b\tphQ\n\u0006\u0011A";
        objectArray[72] = "va}`d\u0010\")q2\u0003\u001a&exno(q%)4>\u007fuwd23\u001d6pq6\u0003B3|qnl\u0016{p#\t";
        objectArray[73] = "T\n'K\u0002\u0013S\u001f&\bl\u0015W\n7P\u0000'\u0003Oo\u000eRpG\u0013'U\u001c\u001fS\b-Hl";
        objectArray[74] = "j=s\u000fJey?-\t(ma&&\u0000AaX(&\u0010E\u00077*|WUxk}y\u000f(";
        objectArray[75] = "\u0005P\u000b\\\u0005\u0004\n\u0007\n9\rS\u001d\u000eRU?\u0000XV\t9\rP\u001d\u000b\u000fB\tEZ\t5Y\u000fR\u001b\u000fH\u0007\u0016@Pn";
        objectArray[76] = "#=\u0004p^lv`\u0004v9\u0266\u0018{\n;P/y|\u0014yP";
        objectArray[77] = "!c\r\n\u001bk/b[\u0000p~|`\u000b\u0016\u001cL/\"UNJ\u001b wUK\rd| P\u0013p";
        objectArray[78] = "\u0000D$*_V\u0013V0 n\u0202xWh&^\u0018\u0005\u0012f%\u0017'\u0001\u0010<|QZD\u001e?5n";
        objectArray[79] = "v1-cF\u001fyf,\u0006NHnotj|\u001f)4)?+\\)5,cUKxw\u0013";
        objectArray[80] = "&k=#):'fc|D**r`e\u001c?0bnrDl.(ow?nscf\u001eu=u#~a)jp{\u0003";
        objectArray[81] = "0]w*;..Ipi\u0003>?JY6d2\b_l:j*.6`4s3\"Yt/y.R\u000f#;j.bF{ao)R";
        objectArray[82] = "a)oLjf5ac\u001e\rl1-jBa^fm;\u00186\tb?v\u001e=k!8c\u001a\r4$4cBb`l81%";
        objectArray[83] = "!\u001f&\u001c5&9\u0011xC\u0004\u044cE\u0015n\u0001yx4\u001e|\n>\u001f \u0012`\u0016>d$\u0007'\u0014\u0004..B&\u000e{ryG~s";
        objectArray[84] = "\u007fJ|\u0006\u001e4}\u00116\u000bJJ(\u0017!\bH\u001d\u007fOuS\u001bJ\u007fJ=SMr<I=\\H";
        objectArray[85] = "\u0014\u001d\u0011w?\u0014\u0007\u001fOq]\b\u0011\u0005]x\u001a\u0018xPK+g\u000b\u0007\f\u001c.?v\u0014\u001d\u0011w?\u0014\u0007\u001fOq]";
        objectArray[86] = "EIa}v\u001b\u0013O!)5{\u0467t&~7@L\u0016ey\"D|\u0012~v'\u0016\u001c\b!s1{";
        objectArray[87] = "#\n/\u0006\f\u001e,].c\u0004I;Tv\u000f6\u0019x\n,cPOy\u000el\u001c\f\u0018|V\u0011";
        objectArray[88] = "9H6\u001f\u0013i=]q\u001d)|=K.\u0016~/l\u001ezzL| Cp\u0001HigA";
        objectArray[89] = "\u0002(sA7l\t:x\u0006Px\u0006&a[<JVj9\u0001P,\u0000d;A/pWac<";
        objectArray[90] = "bzNY\u001a\u000f7'N_}\u0437Y\u007fDSFNb{\u0000[\u0014";
        objectArray[91] = "\u007fHM\u001b))p\u001fL~!~g\u0016\u0014\u0012\u0013) MJADj LL\u001b:}q\u000es";
        objectArray[92] = "\u001e]\rX\u0010T\u001dO\u0019]|\u000e\r\\\u0006\u0003\u0010<Y\u0018_YGk\u001e]\rX\u0010T\u001dO\u0019]|";
        objectArray[93] = "2K\bB\u001e}g\u0016\bDy\u014c\tN\u0002HB<2JF@\u0010";
        objectArray[94] = "k_Zu\u0012\u0011~]\u001a(#\u0005wA\u0006)O7%\u0000Xr\u001d`kE\u001c-F\\&\u0007_\"#Qq\u0003\\3\\\r&\u0006\u0004N";
        objectArray[95] = "elg|1\u001301gzV\u0423^imvmRem)~?";
        objectArray[96] = "\u0005\u0015\u00015z\u0000\u0005\u0012Y9\u0010\u0014\u0017\u000b\\#|&CN\u0002y,qCO\\8q\u001dJ\nM>-qCOL?j\u0003\nJRziq";
        objectArray[97] = "\u0012\u007f<oe\u007f\u0012$8s\u0015}\u001b<\u001cwry\u0015\r0otn\u0017--\u0013$yHz+lx.M\"Vqk\"\u001b|9vjb\n@";
        objectArray[98] = "\u000fdk@AZZ9kF&\u04eb40eKZJW7pJ\u0019";
        objectArray[99] = "\u0000&\u0010n\u0001OXgZsd\u01f19d\u00058\bHBfXs\u0001!";
        objectArray[100] = "1N]Z\u000214@X\u00049o=ZD>Sw:\u0014RAB1/M8";
        objectArray[101] = "A\b2\u0011j8\u001fSr\u0002o\u0007\u0013Un\u0006S:A\t;~5lF\bv\u0001i;CP\u000b";
        objectArray[102] = "TUF\u0004ScJAAGkaNRE\u0003\u0006FQBE\u0003\n{P>E\r\u0019aQON\u001f\u0012&6^K\u0013\u0011}K\u0000R\u0001Z\u001c";
        objectArray[103] = "K\u00074:*8_\u001c>'Z2[\u001e$?6\u0000\u000fZ|hfWK\u00074:*8_\u001c>'Z";
        objectArray[104] = "noI\\r\u0013;2IZ\u0015\u01bbU(^Ww\u001d:<E]jm+(P\u001byR(:D\u001e\u0015\\>k\u0001Zj\u0000inY'";
        objectArray[105] = "?\u0019+\u007f3\u001f?O0f\t\u0007)\u001d |u\u0010>),{u\u001c\"\u001d:\u0007r\u0003u\t8?gB'\fAgn\u0011>\u0013<9w\u0003ur";
        objectArray[106] = "nK^7&\rlU\u0006wJ\u000e`Xdm6\bqEYl\u000f\bkMQg0aoOTqr\u001eq[S2J";
        objectArray[107] = "\u000b\u00151\u0017[\b\u000e\u001b4I`P\u0003\n\u0012\u001e\u0010Lj@?MZM\u0015\u001chH\u00020";
        objectArray[108] = ".s\u0002:\"i/~\\eO\u007f.zQ{Oe$mFf2;=\u007f\r\u0007";
        objectArray[109] = "%BW!>r1Y]<Nx5[G$\"Ja\u001f\u001fru\u001d&ZL\u007f\"\"%HXzN`=WE3!t&]XC";
        objectArray[110] = "=\u0012(@.t:\u0017$\u001cp\u001daE4\u001dsqS\u0018sG,\u001dyM8\u001fdrmV2\u0002\u0014bf\u00159\u0017ebaM5}";
        objectArray[111] = "b G.\u0019s:cYtdml<A\u007f#}\u0005>Zt\b~e$\u0005q\u001e\u0013b G.\u0019s:cYtd";
        objectArray[112] = "\t\u007f 0\tc\\\" 6n\u01712( uSp^)-+\f";
        objectArray[113] = "\u001e*&$q\u001eKw&\"\u0016\u01f0%/,.-_\u001e+h&\u007f";
        objectArray[114] = "[\t^XU}\u000fAR\n2w\u000b\r[V^E_I\u0001\b\f\u0012\u001fJ\u0001\u000eWl\b\u001bC1";
        objectArray[115] = ",\u0001\u0010SY@'\u0013\u001b\u0014>T(\u000f\u0002IRf~J^\u001e\u00071t\u0018\\\u0014CN(OYL>";
        objectArray[116] = "8ur\r;H{|6\u000733d)0\n,_V}uRr\r\u00019)\u001a)Cn-2\u001043";
        objectArray[117] = "H\u0010:52\u001a\u001dM:3U\u03a8sW->7\u0014\u001cC64*dBAvt(\u001b\u001e\u0016s,U";
        objectArray[118] = "\u001flP!\r\u0007J1P'j\u0161$iZ+QF\u001fm\u001e#\u0003";
        objectArray[119] = "Ot\u0003\u0019|}\u001b<\u000fK\u001bw\u001fp\u0006\u0017wEK4\\I'\u0012\u000b7\\O~l\u001cf\u001ep";
        objectArray[120] = "\u0011\u00002~\u0003z\u0010\u000fh fi\u0017\u0005/}!y~[7!\n~\u0005Yjj\u0003\u0017\u0011\u00002~\u0003z\u0010\u000fh f";
        objectArray[121] = "\u0010 +*iN\u001b|lb\rK\u001fbts`a\u0010zZ|ar\u0010gh}kE\u0014f\u0013y\u007fX\u0004{brmSC\u001c\"{3\u0010\u0004c~,6Hy";
        objectArray[122] = "X?R\u0016_o[?\r\u0013g0_9i\u0016\u0003\"_E]\u0001\raX:LG\u001882";
        objectArray[123] = "\u0015\u001e||-\u0017AVp.J\u001dE\u001ayr&/\u0011^#,wxQ]#*/\u0006F\fa\u0015";
        objectArray[124] = "lq8=\u001eT\u007f&wpf)WEB@\u001c\u0003'cqx\u000fTh.";
        objectArray[125] = "\u001233q\u0013\u0016\u0017/:1k\u0003O=ga<T\u0011n:\rRRP4r<\bV@ad";
        objectArray[126] = "mstz[=ho}:#(0} jt\u007fo {\u0006\u001a|1-~o\u001dy=q ";
        objectArray[127] = "\r- 8rM\n,`)NC\u0013>j<2E\u0015Sq1+FTkt?.\u0018o";
        objectArray[128] = "R8ur(n\u0007eutO\u00dcib8l7-Xxkp0";
        objectArray[129] = ">hAh\u0018kk5An\u007f\u0515\u0005mKbD*>i\u000fj\u0016";
        objectArray[130] = " ]vcU\r \u0006r\u007f%\u000f)\u001eQyY\u00018\u0003qd~\u0007>\u001eqs%\t6\u0010axT\u0002$\u001b&\u001fG\u001et\u000f p@\u001f4\u001e\u001c";
        objectArray[131] = "SfXNQW\u0006;XH6\u017fh#H\bGC\u0019#OPK)\u00159ZWFF\u0001\"PJ6\u0018\u0003b\u0010HIDTgH5";
        objectArray[132] = "v<%k?d#a%mX\u0294Mo%b%}<d7ib";
        objectArray[133] = "K+A39'\u0011/Qf/\u0016\u0017yC7/z%.\u000ffv\u0016\u0016*\u00012%,\u0019}\u0000W-x\u000eq\u0005,)mIs?nv|\u001bk\u000f'.&\u001el?nxy\u0017s\u0006%(,\fe?";
        objectArray[134] = "\ngD;5%\rbHgkLV0Xfh db\u001995|3/K>s6N9U~0L";
        objectArray[135] = "\t\u000f{-\u001c{\\R{+{\u01f62\nq'@:\t\u000e5/\u0012";
        objectArray[136] = "\u0015\t-\u0017N\u0017@T-\u0011)\u0251.\f'\u001d\u0012V\u0015\bc\u0015@";
        objectArray[137] = "\u000fAt>\\cQ\u001a4-Y\\]\u001c()ea\u000f@sQC>\n@| V<J\u001dM";
        objectArray[138] = "\u0006i`Y\u000f&W`}\u0007v\u007f\u0000sa]\u001aMS69\u000bv+\u00061;G\twQ4c:";
        objectArray[139] = "qY\n~7YoM\r=\u000fGhv\u0007blGu])y\u000fOa@\u001db~DsKZ\u0005>M-\b\u001dzb\u001a(P`";
        objectArray[140] = "\u0000}\u001e\u0016VR\u001ei\u0019UnP\u001az\u001d\u0011\u0003w\u0005j\u001d\u0011\u000fJ\u0004\u0016\t\b\u001eO\u0012y\u001d\u0013\u0014Rbv\u0013\u0001\u0014L\u001f(\n\u0013_-";
        objectArray[141] = ";\u0000fn\u00014cCx4|:8\u001ft.\"=8\u0005pR\u001a2:\u0014p2\u0000m?\u0002\u001d";
        objectArray[142] = "dF=R\u0007m1\u001b=T`\u00e9_M$\u0017Zn \u0011s\u0012\u0002\u0013";
        objectArray[143] = "J!$\u000e\u0018\u001f\\4&\u000bi\u001dT7}\u001f>M\u000ee$Mi\u0003\\5uCP\u001aL;y";
        objectArray[144] = "\u0014%naW\u0016\u00130o\"9\u0010\u0017%~zU\"C`&$\u0004uK2 'D\n\u0017e%\u007f9";
        objectArray[145] = ";g\u000e\u001c3\u0018>{\u0007\\K\rfiZ\f\u001cZ8>\u0002`/]9aSZ \n8";
        objectArray[146] = "]`\u0007W%\r\u0011?P\u000b\u001e\u0006\n =\u0015%U_>C\u0002t\u0017`\"\u0006V!\n\u001e5W\u0014\u001e";
        objectArray[147] = "\"e\u0017]JV4{W\u001e0N=vOF\\|o7\u0011\u0010\u000f+ c@M\u0000\u00129sNA0V5zMQ_B.pP!ZU:4E^K\u0013/m/";
        objectArray[148] = "CnG`_xBa\u001d>:tJsyg^hA\u000f\u001dk\u000byEt\u001f6@p,";
        objectArray[149] = "8\u0013\u001f\u000esm?\u0012_\u001fOc! J\u001b3sZ\\D]u\u007f%\u0000\u0013X-\u0002";
        objectArray[150] = "\u001db\u0016U*#J?\u001b\u0001?YJ<\u001d\u00017\u000e\u001dfK^[`\u001b;@\u0014!7F6\u0014\u0001";
        objectArray[151] = "y\u0003y<\u000f{vTxY\u0007,a] 55|\"\u0004zYS*#\u0007:&\u000f}&_G";
        objectArray[152] = ">0'.;zkm'(\\\u01b2\u0005jj0$94p9,#";
        objectArray[153] = "3\t\u0016\\p04\f\u001a\u0000.Yo^\n\u0001-5]\nF]tf\n\nMX;d3C\u001c\u001c&2\n\nM\u0011+7r\u000bH\u0000'(\nQ\bQ'eeV\t\u00116Y";
        objectArray[154] = "S?\u0002G45Q:\u0013IM:S!\u0003D!\b\u0000aY\u001cw_\u000f6]\u00190 SaXAM";
        objectArray[155] = "7\bCw\f\u0004bUCqk\u03e2\fRV`\u0011\u001bq\fOrZz";
        objectArray[156] = "N5`/]!\u001bh`):\u04a2uan$F1\u0016f{%\u0005_Dd,nG \u00183)6:";
        objectArray[157] = "yL\u001b&\u0018Ez^\u000f#t\u0014f\\\u0014v#C>\tK$t\u0004zZLvK\u0007hNI";
        objectArray[158] = "N \\,7G\u0016a\u00161R\u04e4wbIz>@\f`\u001417)";
        objectArray[159] = "c/>-I#6r>+.\u04afX*4'\u0015bc.p/G";
        objectArray[160] = "S\u001a)dM,S\u001dqh'8A\u0004trK\n\u0016F./\u0017]\u0015ImdI2F\u0007ov\u001d]Q\u001ddwW2E\u0006nj'lGF.hX0\u0010Cv\u0015";
        objectArray[161] = "\u000f]xE\u001edU@a\u0015!\u01b0iVp\b\\y\u0018]b\u0003\u001b\u001e\u000fYd\u0016L~\u0015\u0006a\u0000!";
        objectArray[162] = "\bO\u001d\u0010i\u0014\u0007\u0018\u001cuaC\u0010\u0011D\u0019S\u0014WJ\u001aE\u0004WWK\u001c\u0010z@\u0006\t#";
        objectArray[163] = "\u0012]sqz(CTn/\u0003q\u0014GruoCG\u0004(-\u0003%\u0012\u0005(o|yE\u0000p\u0012";
        objectArray[164] = ";I\u0007JmU4\u001e\u0006/e\u0002#\u0017^CWQfN\u0002/1\u0004aMDPmSd\u00159";
        objectArray[165] = "yx\u0005T=}a$\u0013VQa\u0005=@BarxxNA(M|z\u0014\u0018n09t\u0017QQ";
        objectArray[166] = "<\u0015\u0000\u0005\u0019h\u007f\u0007\u0003\u0019}gh~\u0004\u0005M~{\u0005\u0001\u0019D>";
        objectArray[167] = "jA]x*9?\u001c]~M-QDWrvxj@\u0013z$";
        Object[] objectArray2 = objectArray;
        objectArray[168] = "K6H*(\r\u001ekH,O\u01e1peH#2\u0014\u0001nZ(usAg\u0004k2\f\u001d0\u00013O";
    }

    private static Class calcClass_891(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockEntityUtil2.calcInt_1238(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockEntityUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2673(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2674(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2675(long l, long l2) {
        int n = BlockEntityUtil2.calcInt_1238(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockEntityUtil2.calcClass_891(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockEntityUtil2.calcClass_891(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockEntityUtil2.calcField_2673(clazz3, string2, clazz2)) != null) {
                    BlockEntityUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockEntityUtil2.calcField_2674(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockEntityUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockEntityUtil2.calcClass_891(1205489717165976L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2673(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2674(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2675(long l, long l2) {
        int n = BlockEntityUtil2.calcInt_1238(l, l2);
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
                clazz3 = BlockEntityUtil2.calcClass_891(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockEntityUtil2.calcClass_891(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockEntityUtil2.calcMethod_2673(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockEntityUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockEntityUtil2.calcClass_891(1205489717165976L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockEntityUtil2.calcMethod_2674(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockEntityUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockEntityUtil2.calcClass_891(1205489717165976L, 0L);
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

    private static MethodHandle calcMethodHandle_891(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == 'L' || c == 'n' || c == '\u00e3') {
                field = BlockEntityUtil2.calcField_2675(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockEntityUtil2.calcMethod_2675(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'B' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1247(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockEntityUtil2.calcMethodHandle_891(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1423(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockEntityUtil2.class, "calcObject_1246", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockEntityUtil2.class, "calcInt_1237", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BlockEntityUtil2.class, "calcObject_1247", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

