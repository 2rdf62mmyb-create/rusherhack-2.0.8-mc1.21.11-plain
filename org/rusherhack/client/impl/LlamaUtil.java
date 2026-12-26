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
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.level.entity.UniquelyIdentifyable;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.fish.WaterAnimal;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.level.Level;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.world.entity.animal.AgeableWaterCreature;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.impl.EntitiesMode;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class LlamaUtil
extends Module
implements Entities {
    public final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final BooleanSetting booleanSetting_8;
    private final BooleanSetting booleanSetting_9;
    private final BooleanSetting booleanSetting_10;
    private final BooleanSetting booleanSetting_11;
    public static LlamaUtil llamaUtil;
    private final BooleanSetting booleanSetting_12;
    private final BooleanSetting booleanSetting_13;
    private final BooleanSetting booleanSetting_14;
    private final BooleanSetting booleanSetting_15;
    private final BooleanSetting booleanSetting_16;
    private final BooleanSetting booleanSetting_17;
    private final BooleanSetting booleanSetting_18;
    private final BooleanSetting booleanSetting_19;
    private final BooleanSetting booleanSetting_20;
    private final BooleanSetting booleanSetting_21;
    private final BooleanSetting booleanSetting_22;
    public final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting_23;
    private final BooleanSetting booleanSetting_24;
    private final BooleanSetting booleanSetting_25;
    private final BooleanSetting booleanSetting_26;
    private final BooleanSetting booleanSetting_27;
    private final BooleanSetting booleanSetting_28;
    private final BooleanSetting booleanSetting_29;
    private final BooleanSetting booleanSetting_30;
    private final BooleanSetting booleanSetting_31;
    private final BooleanSetting booleanSetting_32;
    private final BooleanSetting booleanSetting_33;
    private final BooleanSetting booleanSetting_34;
    private final BooleanSetting booleanSetting_35;
    private final BooleanSetting booleanSetting_36;
    private final BooleanSetting booleanSetting_37;
    private final BooleanSetting booleanSetting_38;
    public final NumberSetting<Float> numberSetting_1;
    private final BooleanSetting booleanSetting_39;
    private final BooleanSetting booleanSetting_40;
    private final BooleanSetting booleanSetting_41;
    private final BooleanSetting booleanSetting_42;
    private final BooleanSetting booleanSetting_43;
    private final BooleanSetting booleanSetting_44;
    private final BooleanSetting booleanSetting_45;
    private final BooleanSetting booleanSetting_46;
    private final BooleanSetting booleanSetting_47;
    private final BooleanSetting booleanSetting_48;
    private final BooleanSetting booleanSetting_49;
    private final BooleanSetting booleanSetting_50;
    public final NullSetting nullSetting;
    private final BooleanSetting booleanSetting_51;
    private final BooleanSetting booleanSetting_52;
    private final BooleanSetting booleanSetting_53;
    public final EnumSetting<EntitiesMode> enumSetting;
    private final BooleanSetting booleanSetting_54;
    private final BooleanSetting booleanSetting_55;
    private final NullSetting nullSetting_1;
    private final BooleanSetting booleanSetting_56;
    private final BooleanSetting booleanSetting_57;
    private final BooleanSetting booleanSetting_58;
    private final BooleanSetting booleanSetting_59;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public boolean isNeutralMob(Entity object) {
        boolean bl;
        block9: {
            block10: {
                boolean bl2;
                block7: {
                    block8: {
                        long l = longValue ^ 0x73696063A55EL;
                        Setting[] settingArray = SettingUtil.getSettingArray_22();
                        LlamaUtil llamaUtil = llamaUtil2;
                        LlamaUtil llamaUtil2 = object;
                        object = llamaUtil;
                        LlamaUtil llamaUtil3 = llamaUtil2;
                        Object object2 = object;
                        bl2 = ((LlamaUtil)object2).isHostileMob((Entity)llamaUtil3);
                        if (settingArray != null) {
                            if (bl2) {
                                return (3 ^ 3) != 0;
                            }
                            bl2 = llamaUtil2 instanceof Llama;
                        }
                        if (settingArray != null) {
                            if (bl2) {
                                return 5 >> 2;
                            }
                            bl2 = llamaUtil2 instanceof NeutralMob;
                        }
                        if (settingArray == null) break block7;
                        if (bl2) break block8;
                        bl2 = llamaUtil2 instanceof Spider;
                        if (settingArray == null) break block7;
                        if (bl2) break block8;
                        bl = llamaUtil2 instanceof Piglin;
                        if (settingArray == null) break block9;
                        if (!bl) break block10;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive object) {
        block8: {
            Object object2;
            block11: {
                Entity class_12972;
                Object object3;
                Setting[] settingArray;
                block10: {
                    Object object4;
                    DamageSource class_12822;
                    block9: {
                        DamageSource class_12823;
                        block7: {
                            long l = longValue ^ 0x14B9FED62D7EL;
                            settingArray = SettingUtil.getSettingArray_22();
                            LlamaUtil llamaUtil = object3;
                            object3 = object;
                            object = llamaUtil;
                            class_12823 = class_12822 = ((EventPacket)object3).getPacket();
                            if (settingArray == null) break block7;
                            if (!(class_12823 instanceof ClientboundDamageEventPacket)) break block8;
                            class_12823 = class_12822;
                        }
                        object3 = (ClientboundDamageEventPacket)class_12823;
                        object4 = object3;
                        if (settingArray == null) break block9;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        if (object4.entityId() != ((Entity)class_7462).method_5628()) break block8;
                        object4 = object3;
                    }
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    ClientLevel NarrationElementOutput = MonsterRoomFeature.level;
                    ClientboundDamageEventPacket class_81432 = object4;
                    DamageSource class_12824 = class_12822 = class_81432.method_49071((Level)NarrationElementOutput);
                    if (settingArray != null) {
                        if (class_12824 == null) {
                            return;
                        }
                        class_12824 = class_12822;
                    }
                    DamageSource class_12825 = class_12824;
                    class_12822 = class_12825.method_5529();
                    class_12972 = class_12822;
                    if (settingArray == null) break block10;
                    if (!(class_12972 instanceof NeutralMob)) break block8;
                    class_12972 = class_12822;
                }
                object3 = (NeutralMob)class_12972;
                object2 = object3;
                if (settingArray != null) {
                    if (!object2.method_29511()) {
                        object3.method_75131(longValue_1);
                    }
                    object2 = object3;
                }
                if (settingArray == null) break block11;
                if (object2.method_29508() != null) break block8;
                object2 = object3;
            }
            Minecraft SaveAllCommand = Globals.Minecraft;
            object2.method_29513(EntityReference.method_73299((UniquelyIdentifyable)SaveAllCommand.player));
        }
    }

    @Override
    public boolean isProjectileEntity(Entity object) {
        LlamaUtil llamaUtil = llamaUtil2;
        LlamaUtil llamaUtil2 = object;
        object = llamaUtil;
        return llamaUtil2 instanceof Projectile;
    }

    @Override
    public boolean isVehicleEntity(Entity object) {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x2871E941CC09L;
                        Setting[] settingArray = SettingUtil.getSettingArray_22();
                        LlamaUtil llamaUtil = llamaUtil2;
                        LlamaUtil llamaUtil2 = object;
                        object = llamaUtil;
                        bl2 = llamaUtil2 instanceof AbstractMinecart;
                        if (settingArray == null) break block2;
                        if (bl2) break block3;
                        bl = llamaUtil2 instanceof Boat;
                        if (settingArray == null) break block4;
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

    @Override
    public boolean isPassiveMob(Entity object) {
        boolean bl;
        block9: {
            block10: {
                boolean bl2;
                block7: {
                    block8: {
                        long l = longValue ^ 0x18E6CCBE9B27L;
                        Setting[] settingArray = SettingUtil.getSettingArray_22();
                        LlamaUtil llamaUtil = llamaUtil2;
                        LlamaUtil llamaUtil2 = object;
                        object = llamaUtil;
                        LlamaUtil llamaUtil3 = llamaUtil2;
                        Object object2 = object;
                        bl2 = ((LlamaUtil)object2).isHostileMob((Entity)llamaUtil3);
                        if (settingArray != null) {
                            if (bl2) {
                                return (2 & 5) != 0;
                            }
                            bl2 = llamaUtil2 instanceof Llama;
                        }
                        if (settingArray != null) {
                            if (bl2) {
                                return (3 ^ 3) != 0;
                            }
                            bl2 = llamaUtil2 instanceof Animal;
                        }
                        if (settingArray == null) break block7;
                        if (bl2) break block8;
                        bl2 = llamaUtil2 instanceof WaterAnimal;
                        if (settingArray == null) break block7;
                        if (bl2) break block8;
                        bl2 = llamaUtil2 instanceof AgeableWaterCreature;
                        if (settingArray == null) break block7;
                        if (bl2) break block8;
                        bl2 = llamaUtil2 instanceof AbstractVillager;
                        if (settingArray == null) break block7;
                        if (bl2) break block8;
                        bl2 = llamaUtil2 instanceof Allay;
                        if (settingArray == null) break block7;
                        if (bl2) break block8;
                        bl = llamaUtil2 instanceof Bat;
                        if (settingArray == null) break block9;
                        if (!bl) break block10;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public boolean isHostileMob(Entity var1_1) {
        block25: {
            block26: {
                block31: {
                    block30: {
                        block29: {
                            block28: {
                                block27: {
                                    block23: {
                                        block24: {
                                            var2_2 = LlamaUtil.longValue ^ 67540519133639L;
                                            var4_3 = SettingUtil.getSettingArray_22();
                                            v0 = this;
                                            this = var1_1 /* !! */ ;
                                            var1_1 /* !! */  = v0;
                                            v1 = this instanceof Spider;
                                            if (var4_3 != null) {
                                                if (v1 != 0) {
                                                    var7_5 = var5_4 = (Spider)this;
                                                    cfr_temp_0 = ((Entity)var7_5).method_5718() - 0.5f;
                                                    v1 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                                    if (var4_3 != null) {
                                                        if (v1 < 0) {
                                                            return 5 >> 2;
                                                        } else {
                                                            ** GOTO lbl-1000
                                                        }
                                                    }
                                                } else lbl-1000:
                                                // 3 sources

                                                {
                                                    v1 = this instanceof Piglin;
                                                }
                                            }
                                            if (var4_3 == null) break block23;
                                            if (v1 == 0) break block24;
                                            var5_4 = (Piglin)this;
                                            var33_6 = var5_4;
                                            v1 = var33_6.method_6109();
                                            if (var4_3 == null) break block23;
                                            if (v1 == 0) {
                                                var10_7 = Globals.Minecraft;
                                                var36_8 = var10_7.player;
                                                v1 = (int)PiglinAi.method_63665((LivingEntity)((LivingEntity)var36_8));
                                                if (var4_3 != null) {
                                                    if (v1 == 0) {
                                                        return (boolean)(2 ^ 3);
                                                    } else {
                                                        ** GOTO lbl36
                                                    }
                                                } else {
                                                    ** GOTO lbl35
                                                }
                                            }
                                            break block24;
lbl35:
                                            // 2 sources

                                            break block23;
                                        }
                                        v1 = this instanceof NeutralMob;
                                    }
                                    if (var4_3 == null) break block25;
                                    if (v1 == 0) break block26;
                                    var5_4 = (NeutralMob)this;
                                    var13_9 = Globals.Minecraft;
                                    var16_10 = var13_9.player;
                                    v2 = ((Player)var16_10).method_33190();
                                    if (var4_3 == null) break block27;
                                    if (!v2) {
                                        return (boolean)(3 & 4);
                                    }
                                    v3 = this;
                                    if (var4_3 == null) break block28;
                                    v2 = v3 instanceof Wolf;
                                }
                                if (!v2) break block29;
                                v3 = this;
                            }
                            var6_11 = (Wolf)v3;
                            v4 = var6_11;
                            if (var4_3 == null) break block30;
                            var19_12 = Globals.Minecraft;
                            var22_14 = v4;
                            var23_13 = var19_12.player;
                            if (((TamableAnimal)var22_14).method_6171((LivingEntity)var23_13)) {
                                v4 = var6_11;
                                if (var4_3 != null) {
                                    var26_15 = v4;
                                    if (((TamableAnimal)var26_15).method_6181()) {
                                        return (boolean)(2 & 5);
                                    } else {
                                        ** GOTO lbl73
                                    }
                                } else {
                                    ** GOTO lbl72
                                }
                            }
                            break block29;
lbl72:
                            // 2 sources

                            break block30;
                        }
                        v4 = var5_4;
                    }
                    v5 = v4.method_29508();
                    if (var4_3 == null) break block31;
                    if (v5 == null) break block26;
                    v5 = var5_4.method_29508();
                }
                var29_16 = Globals.Minecraft;
                return v5.method_66256((UniquelyIdentifyable)var29_16.player);
            }
            v1 = this instanceof Mob;
        }
        if (var4_3 != null) {
            if (v1 != 0) {
                var5_4 = (Mob)this;
                var32_17 = var5_4;
                v1 = (int)var32_17.method_6510();
                if (var4_3 != null) {
                    if (v1 != 0) {
                        return 3 >> 1;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = this instanceof Enemy;
            }
        }
        return (boolean)v1;
    }

    public LlamaUtil() {
        long l = longValue ^ 0x75DEC9079E92L;
        long cfr_ignored_0 = 0x459FFF15D34AE119L ^ l;
        long cfr_ignored_1 = 0x769CC07EC984625CL ^ l;
        super("Entities", "Control entity preferences", ModuleCategory.CLIENT);
        LlamaUtil llamaUtil = this;
        long cfr_ignored_2 = 0x18BAC1D21A41C6F6L ^ l;
        this.booleanSetting_20 = new BooleanSetting("Passives", (3 & 5) != 0);
        LlamaUtil llamaUtil2 = this;
        long cfr_ignored_3 = 0x6916A3685C3D433BL ^ l;
        llamaUtil.booleanSetting_37 = new BooleanSetting("Allays", 5 >> 2);
        LlamaUtil llamaUtil3 = this;
        long cfr_ignored_4 = 0x28DA6527E6B6E53DL ^ l;
        this.booleanSetting_47 = new BooleanSetting("Axolotls", 5 >> 2);
        LlamaUtil llamaUtil4 = this;
        long cfr_ignored_5 = 0x3F46228DE27CCC62L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Bats", (3 & 5) != 0);
        LlamaUtil llamaUtil5 = this;
        long cfr_ignored_6 = 0x7907D77FFD549DB9L ^ l;
        this.booleanSetting_54 = new BooleanSetting("Camels", 3 >> 1);
        LlamaUtil llamaUtil6 = this;
        long cfr_ignored_7 = 0x53C3A9C19DD30155L ^ l;
        this.booleanSetting_41 = new BooleanSetting("Chickens", 5 >> 2);
        LlamaUtil llamaUtil7 = this;
        long cfr_ignored_8 = 0x31C66E032C6F6A10L ^ l;
        this.booleanSetting_7 = new BooleanSetting("Cows", (2 ^ 3) != 0);
        LlamaUtil llamaUtil8 = this;
        long cfr_ignored_9 = 0xD15C40827F466DEL ^ l;
        this.booleanSetting_26 = new BooleanSetting("Foxes", (4 ^ 5) != 0);
        LlamaUtil llamaUtil9 = this;
        long cfr_ignored_10 = 0x6BD7B21F148281EBL ^ l;
        this.booleanSetting_15 = new BooleanSetting("Ocelots", 3 >> 1);
        LlamaUtil llamaUtil10 = this;
        long cfr_ignored_11 = 0x8ED8C23CB76437L ^ l;
        this.booleanSetting_58 = new BooleanSetting("Pandas", 3 >> 1);
        LlamaUtil llamaUtil11 = this;
        long cfr_ignored_12 = 0x7AEDB981BB801173L ^ l;
        this.booleanSetting_43 = new BooleanSetting("Pigs", 5 >> 2);
        LlamaUtil llamaUtil12 = this;
        long cfr_ignored_13 = 0x4B2FC7841236AD63L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Rabbits", (3 & 5) != 0);
        LlamaUtil llamaUtil13 = this;
        long cfr_ignored_14 = 0x46500DEA06440596L ^ l;
        this.booleanSetting_25 = new BooleanSetting("Sheep", (2 ^ 3) != 0);
        LlamaUtil llamaUtil14 = this;
        long cfr_ignored_15 = 0x2F5725FF3B612DFAL ^ l;
        this.booleanSetting_27 = new BooleanSetting("Turtles", (3 & 5) != 0);
        LlamaUtil llamaUtil15 = this;
        long cfr_ignored_16 = 0x240373CF9343C0F1L ^ l;
        this.booleanSetting_32 = new BooleanSetting("Villagers", (2 ^ 3) != 0);
        LlamaUtil llamaUtil16 = this;
        long cfr_ignored_17 = 0x695453C0721B3706L ^ l;
        this.booleanSetting_29 = new BooleanSetting("Horses", (2 ^ 3) != 0);
        LlamaUtil llamaUtil17 = this;
        long cfr_ignored_18 = 0x1D1383D99B5A0BD6L ^ l;
        this.booleanSetting_55 = new BooleanSetting("Donkeys", (2 ^ 3) != 0);
        LlamaUtil llamaUtil18 = this;
        long cfr_ignored_19 = 0x3796FB2F52AD3946L ^ l;
        this.booleanSetting_4 = new BooleanSetting("Mules", 5 >> 2);
        LlamaUtil llamaUtil19 = this;
        long cfr_ignored_20 = 0x12C7888E085D4F7CL ^ l;
        this.booleanSetting_36 = new BooleanSetting("Llamas", (3 & 5) != 0);
        LlamaUtil llamaUtil20 = this;
        long cfr_ignored_21 = 0x5F344275817FD739L ^ l;
        this.booleanSetting_28 = new BooleanSetting("Parrots", (4 ^ 5) != 0);
        LlamaUtil llamaUtil21 = this;
        long cfr_ignored_22 = 0x63AB2EB4AD8F7AEL ^ l;
        this.booleanSetting_12 = new BooleanSetting("Oceanic", (2 ^ 3) != 0);
        LlamaUtil llamaUtil22 = this;
        long cfr_ignored_23 = 0x6449AB5F6111830BL ^ l;
        this.booleanSetting_40 = new BooleanSetting("Squids", (3 & 5) != 0);
        LlamaUtil llamaUtil23 = this;
        long cfr_ignored_24 = 0x48DB90A26ECDD9CFL ^ l;
        this.booleanSetting_33 = new BooleanSetting("Neutrals", (2 ^ 3) != 0);
        LlamaUtil llamaUtil24 = this;
        long cfr_ignored_25 = 0x4A42F821DF2923E4L ^ l;
        this.booleanSetting_22 = new BooleanSetting("Bees", (4 ^ 5) != 0);
        LlamaUtil llamaUtil25 = this;
        long cfr_ignored_26 = 0xA125AF344D5C149L ^ l;
        this.booleanSetting_53 = new BooleanSetting("Wolves", 3 >> 1);
        LlamaUtil llamaUtil26 = this;
        long cfr_ignored_27 = 0x1551CCF446239A6DL ^ l;
        this.booleanSetting_44 = new BooleanSetting("IronGolems", 3 >> 1);
        LlamaUtil llamaUtil27 = this;
        long cfr_ignored_28 = 0x517243F135A07DBFL ^ l;
        this.booleanSetting_56 = new BooleanSetting("Endermen", (4 ^ 5) != 0);
        LlamaUtil llamaUtil28 = this;
        long cfr_ignored_29 = 0x16C410BF324B27ADL ^ l;
        this.booleanSetting_14 = new BooleanSetting("ZombiePigmen", (4 ^ 5) != 0);
        LlamaUtil llamaUtil29 = this;
        long cfr_ignored_30 = 0x532F7792C05DA284L ^ l;
        this.booleanSetting_17 = new BooleanSetting("PolarBears", (2 ^ 3) != 0);
        LlamaUtil llamaUtil30 = this;
        long cfr_ignored_31 = 0x3138E4CD741BB33FL ^ l;
        this.booleanSetting_45 = new BooleanSetting("Hostiles", (3 & 5) != 0);
        LlamaUtil llamaUtil31 = this;
        long cfr_ignored_32 = 0x69C4013D524AD047L ^ l;
        this.booleanSetting_2 = new BooleanSetting("Zombies", (3 & 5) != 0);
        LlamaUtil llamaUtil32 = this;
        long cfr_ignored_33 = 0x6C628E8B03ADDB55L ^ l;
        this.booleanSetting_52 = new BooleanSetting("Creepers", (3 & 5) != 0);
        LlamaUtil llamaUtil33 = this;
        long cfr_ignored_34 = 0x29D1C3CED653C3B8L ^ l;
        this.booleanSetting_10 = new BooleanSetting("Creepers", (4 ^ 5) != 0);
        LlamaUtil llamaUtil34 = this;
        long cfr_ignored_35 = 0x434EA6EC4F2D76AEL ^ l;
        this.booleanSetting_34 = new BooleanSetting("Spiders", 3 >> 1);
        LlamaUtil llamaUtil35 = this;
        long cfr_ignored_36 = 0x3D3E8B4683AF7EBFL ^ l;
        this.booleanSetting_13 = new BooleanSetting("WitherSkeletons", 3 >> 1);
        LlamaUtil llamaUtil36 = this;
        long cfr_ignored_37 = 0xCA10A8E60F6E254L ^ l;
        this.booleanSetting_5 = new BooleanSetting("Blazes", (3 & 5) != 0);
        LlamaUtil llamaUtil37 = this;
        long cfr_ignored_38 = 0x381249BA50ABBAF9L ^ l;
        this.booleanSetting_59 = new BooleanSetting("Illagers", 5 >> 2);
        LlamaUtil llamaUtil38 = this;
        long cfr_ignored_39 = 0x703EB11116DEE7D0L ^ l;
        this.booleanSetting_49 = new BooleanSetting("Vexes", (3 & 5) != 0);
        LlamaUtil llamaUtil39 = this;
        long cfr_ignored_40 = 0x3462D962ABD5EC45L ^ l;
        this.booleanSetting_57 = new BooleanSetting("Witches", 5 >> 2);
        LlamaUtil llamaUtil40 = this;
        long cfr_ignored_41 = 0x62984EAA4A0B8C5AL ^ l;
        this.booleanSetting_31 = new BooleanSetting("Slimes", (2 ^ 3) != 0);
        LlamaUtil llamaUtil41 = this;
        long cfr_ignored_42 = 0x63F77D048FB3200BL ^ l;
        this.booleanSetting_23 = new BooleanSetting("Silverfish", (4 ^ 5) != 0);
        LlamaUtil llamaUtil42 = this;
        long cfr_ignored_43 = 0xE752C40AFE86AD5L ^ l;
        this.booleanSetting_38 = new BooleanSetting("Guardians", (2 ^ 3) != 0);
        LlamaUtil llamaUtil43 = this;
        long cfr_ignored_44 = 0x2DB511F105671238L ^ l;
        this.booleanSetting_39 = new BooleanSetting("Endermite", (2 ^ 3) != 0);
        LlamaUtil llamaUtil44 = this;
        long cfr_ignored_45 = 0x50A820C54E797DC7L ^ l;
        this.booleanSetting_9 = new BooleanSetting("Ghasts", 5 >> 2);
        LlamaUtil llamaUtil45 = this;
        long cfr_ignored_46 = 0x341B5D0DCB29FB48L ^ l;
        this.booleanSetting_21 = new BooleanSetting("Shulkers", (4 ^ 5) != 0);
        LlamaUtil llamaUtil46 = this;
        long cfr_ignored_47 = 0x181B7E1B2BF6A58AL ^ l;
        this.booleanSetting_30 = new BooleanSetting("Strays", (2 ^ 3) != 0);
        LlamaUtil llamaUtil47 = this;
        long cfr_ignored_48 = 0x423214458CD07252L ^ l;
        this.nullSetting_1 = new NullSetting("AngryNeutrals");
        LlamaUtil llamaUtil48 = this;
        long cfr_ignored_49 = 0x18AFE76D5611449CL ^ l;
        this.booleanSetting_8 = new BooleanSetting("Wolves", (4 ^ 5) != 0);
        LlamaUtil llamaUtil49 = this;
        long cfr_ignored_50 = 0x390D04816A3CD157L ^ l;
        this.booleanSetting_6 = new BooleanSetting("ZombiePigmen", (2 ^ 3) != 0);
        LlamaUtil llamaUtil50 = this;
        long cfr_ignored_51 = 0x2C1911D8D4A577B3L ^ l;
        this.booleanSetting_11 = new BooleanSetting("Endermen", (2 ^ 3) != 0);
        LlamaUtil llamaUtil51 = this;
        long cfr_ignored_52 = 0x6DEA2B19A94EC654L ^ l;
        this.booleanSetting_50 = new BooleanSetting("IronGolems", (2 ^ 3) != 0);
        LlamaUtil llamaUtil52 = this;
        long cfr_ignored_53 = 0x12BC3800A210A0F8L ^ l;
        this.booleanSetting_19 = new BooleanSetting("Bosses", (2 ^ 3) != 0);
        LlamaUtil llamaUtil53 = this;
        LlamaUtil llamaUtil54 = this;
        long cfr_ignored_54 = 0x5DAB27D69A84BA80L ^ l;
        llamaUtil54.booleanSetting_18 = new BooleanSetting("EnderDragon", 3 >> 1);
        LlamaUtil llamaUtil55 = this;
        long cfr_ignored_55 = 0x3DCEA5A31C05D9BEL ^ l;
        llamaUtil53.booleanSetting_46 = new BooleanSetting("Withers", (2 ^ 3) != 0);
        LlamaUtil llamaUtil56 = this;
        long cfr_ignored_56 = 0xEF1BE0033ABDD76L ^ l;
        llamaUtil55.booleanSetting_16 = new BooleanSetting("Projectiles", 3 >> 1);
        LlamaUtil llamaUtil57 = this;
        long cfr_ignored_57 = 0x1398FA99DE20699DL ^ l;
        llamaUtil53.booleanSetting_42 = new BooleanSetting("ShulkerBullet", (3 & 5) != 0);
        LlamaUtil llamaUtil58 = this;
        long cfr_ignored_58 = 0x23D1CE2010978254L ^ l;
        llamaUtil53.booleanSetting_51 = new BooleanSetting("Fireballs", (2 ^ 3) != 0);
        LlamaUtil llamaUtil59 = this;
        long cfr_ignored_59 = 0x45580AB2F1FA2441L ^ l;
        llamaUtil53.booleanSetting_35 = new BooleanSetting("Vehicles", (2 ^ 3) != 0);
        LlamaUtil llamaUtil60 = this;
        long cfr_ignored_60 = 0x162EF9502FEFB12BL ^ l;
        llamaUtil53.booleanSetting_48 = new BooleanSetting("Boats", 3 >> 1);
        LlamaUtil llamaUtil61 = this;
        long cfr_ignored_61 = 0x5DBBF8A8A5F540F8L ^ l;
        llamaUtil53.booleanSetting_24 = new BooleanSetting("Minecarts", 5 >> 2);
        LlamaUtil llamaUtil62 = this;
        long cfr_ignored_62 = 0x4FAE5FC761A0A180L ^ l;
        llamaUtil53.nullSetting = new NullSetting("FakePlayers");
        LlamaUtil llamaUtil63 = this;
        long cfr_ignored_63 = 0x1A8158A2FF82702CL ^ l;
        llamaUtil53.booleanSetting = new BooleanSetting("Damage", 5 >> 2);
        LlamaUtil llamaUtil64 = this;
        long cfr_ignored_64 = 0x24EAFDE4A828B8DDL ^ l;
        llamaUtil53.enumSetting = new EnumSetting<EntitiesMode>("Movement", EntitiesMode.OFF);
        LlamaUtil llamaUtil65 = this;
        long cfr_ignored_65 = 0x9C0A9E9582A96C7L ^ l;
        llamaUtil53.numberSetting_1 = new NumberSetting<Float>("Radius", Float.valueOf(5.0f), Float.valueOf(0.1f), Float.valueOf(10.0f)).setVisibility(() -> {
            long l = longValue ^ 0x6C99310297BCL;
            if (this.enumSetting.getValue() == EntitiesMode.CIRCLE) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        LlamaUtil llamaUtil66 = this;
        long cfr_ignored_66 = 0x4A18661A665BEE94L ^ l;
        this.numberSetting = new NumberSetting<Float>("Speed", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f)).setVisibility(() -> {
            long l = longValue ^ 0x10CB83EF7467L;
            if (this.enumSetting.getValue() != EntitiesMode.OFF) {
                return (3 & 5) != 0;
            }
            return false;
        });
        LlamaUtil.llamaUtil = this;
        Setting[] settingArray2 = new Setting[4];
        settingArray2[3 & 4] = this.booleanSetting;
        settingArray2[4 ^ 5] = this.enumSetting;
        settingArray2[2] = this.numberSetting_1;
        settingArray2[3] = this.numberSetting;
        LlamaUtil.llamaUtil.nullSetting.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2 ^ 3];
        settingArray3[3 >> 2] = this.nullSetting;
        this.registerSettings(settingArray3);
        if (settingArray == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    LlamaUtil.longValue = VectorUtil.calcUtil3_2(1848297392547235460L, -2545294367029739442L, MethodHandles.lookup().lookupClass()).calcLong_10(131263889632522L);
                    LlamaUtil.listOfObject = new Object[88];
                    LlamaUtil.listOfString_2 = new String[88];
                    LlamaUtil.doVoid_865();
                    LlamaUtil.map = new HashMap<K, V>(13);
                    var5 = LlamaUtil.longValue ^ 9489330050907L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[67];
                    var12_4 = 0;
                    var11_5 = "\u00fa$\u00c5\u008d0\u00d5\u0004\u00b5\u0087\u00c6\u0017\u00c5j\u0006G\u0000 \u00f1\u001d\u00f3Y\u0018\u000f\u00da\u00f4^\u0006\u00b9\u0087\u0086I\u00bb\u00e8\n\u00e7WH\u00e1\u00cc\u00e9>g\u0007Y\u00cf\u00f7\u0094 ;\u0018\u009bz!\u00d6\u0006\u001c(\u00fc\u007f\u00d8\u00d4\u00b0\u00dc\u00c5V\u009a-\u00a4\u0016\u008cM\u009fP&\u0018H\u00db\u00d8\u0006\u00cb\u00c6\u00ab\u0089\u00e5\u0098a\u00f9\t%\u00ca\u00db|\u0014\u00beT@\u00ff\u0019\n\u0018\u00a1A\u00ecH\u00dc&\u00d3\u0092TA#\u00bfm\u00c7V\u0097\u000e*\u00ee\u009c\u00fe%\u0081P0M\u0095\u008d\u0007\u00cbl\u008b\u00ab\u00bf\u008d\u00ff_k\u0096\u00de\u00ca['\u00ae\u0093\u00b0T\u00e7\u00d0\u00ac<\u0085\u00c0\u00a1\u0002L<r\u0092\u00aa\u009b\u00f5p\u00ed\u00e18u8c/Do\u00b9\u0018rF\u008d\u0017\u00ae]\u00cc\n\u00d7\u00ef\u00ecI\u0010e\u00b6\u00e8o\u00b9\u0095|\u009dX\u00a0\u0081\u0018HZa\u00bff\u00c8\u0088\u00f5\u009b%`\u00f9\u00bd\u00fb(\u00de\u00dcO\u00bdJ#\u0081U\u0080\u0010\u00cc\u00dd\u00a6\u00bdE\u00ae\u0091\u00ce\u009f\u00bb-\u00c45\u00ad\u000eg\u0010\u00e3_\u00fd\u00fd]l\u00dd\u008f\u0010\u0011\u00d1\u0096%z\u00f6\u00c4\u0010\u00a4{\n1i\u0013oP\u00ce\u0011\u0017<u\b-\u001f\u0010\u00d0\u00c4\u00ce\u00c2\u008c\u00e1\u008f\u00c0\u00056.\u00a2\u0096C\u00cf{ \u001e\u00d8Zpr]\u008c{X\u00b0\u0011\u00b4\u00bb\u0095\u00e4\u00cf\u0007WJ\u00d4g\u0005\u000e\u000b\u00e1\u00bbp\u00ca\u0080\u00fd:,\u0018\u00a2\u009aw[&\u0081\u00b0i\u00c15\u00a8\u00d6\u000e>\u0085\u00c4\u00ebu\u00cf\u00a2uKM\u00fe\u0010\u0092\u00f2A\u00ae\u00a6\u00d8qC@\u00b7\u00de\"\u00bfA\u00e2#\u0010\u00eb\t\u001f\b\u00bd\u009e\u00fa\u008a8A\u0089\u00c3\u00c6\u00c6\u00bb\u00b3\u0010\r\u00c4\u008c\u00eb0\u00bd\u00e9\u00ae9\u00f8\u008c\u00f6u\u008c\u009a\u0083\u0010F\u00b5\u00ac\u001b@g[\u00a6\u0001\u0007\u00b8t\u00ebvl\u0014 \u00d8\u00dc\u00863c\u00b1-\u00a6\u00d0\u0007\u009fx\u0004\u00f1\u00ba\u00cd\u00a4\u00d1\u00994\u00b0\u00ed\u00ab\u00f0\u00fa\u0099zh\u00a0\u00ec!\u00e2\u0010|[\u009e\u0019\u00b3\u0006\u00bd\"\u00d7\u0013,!\u00ac^\u00e5\u00e8\u0018\u000f\u00b6;\u0006\u00d8@\u008a\u00a7\u0090)\u00cb\u00d3X\u001c\u0085\u0019~\u00a3B\u00cb\u00b0\u00d8\u0083\u0019\u0010\u000f\u00c0\u008d\u00f9\\\u00c2\u000b\u00f4\u0003\u00f6\u00beN\u00faH\u00c1v \u00a3\u00ce\u00f4\u00bcI\f\u00f0\u00cf\u00e3\u009a\u0085!\u00b2\u00ce\u0092\u00f0d\n\u00ac\u0011\u00c9Z+\u00bd\u0016\u00ba\u008c\u00b9\u00d7\u00ea\u00d1\u00ee\u0010x\u00da3Z\u00c2\u001f\u00cdW\u00e8\u0086\u0093\u00a5\u00a0\u008f&\u00aa \u0017\u00816Q\u0096\u00e6\u00e3\u00c9C\u00fd\u00e7\u00c8*\u00f5\u00a3\u00bc\u0094n\u0010\u00ad1B\u00eb\b\u00ff\b\u0080*eh\u00b8\u00d6\u0018\u00b5,\u00f1\u00f4e8>w.+%4\u00b6\u0001\u000b\u0013Z\u0018$i\u00a6rC\u00ad\u0010\u00eb\u00ec\u00f5\u00bd\u00ea\u0016]\u00f2\u00ba\u0018\u001e\u00b0\u00ba\u00a6V8\u0018\u008ah]\u0000_h\u00be\u0093\u00aa\u00d1\u00f27\u00f3K\u0002=\u0093\u00f1\u00f8\u00fd\u0083\u0099\u0084\u00fa \u00885\u008d\u001a)?-\u00fb\u00d1\u0005\u00c9\u00fe~\u00d7jN\u00ce\u008d\u00fb\u0087\u00cc\u00e0\u009e\u00b7!\u00e3\u00e2\u00a3t\u0083Qk \u007f\u00f0?kp$\u0097+*\u00ba\u00af\u00e9\u0084Z\u0093\u00b4\u00a1-m\u00a5\u0000\u0000\u00c6[\u00d7\u00e4\u009a2\u00d2\u00f7\u00c5\u00e9\u0010f\u00da\u009f\u0006\u00aam\u00b3\u00a6k\u00ce\u00c4lo\u009f\u00ab\u009b ;`P\u0088\u00aa&\u00b73\u00a6\u00fc\u00ae\u0010\u00c9|?sH\u0099\u00e3\u0084P,m\u00b6\u00cc\u0002\u0000\u008bq\u008br\u008e\u0018\n\u00f3\u00b4\u00efl\u00e6#\u0006rZ\u0083d\u00f5\u00bb\u00bd\u00d8\u00b5\u0096ytNj\r_ \u00065!\f\t\u008e\u008f\u00c1$w\u00e7Zg\u000e\u00ca\u009f\u0082\u008c\u009e\u00a0\u00185\u00c8\u00fe\u00e5\u00fc\u00e4\u001d\u00eb\u00b0\u00dd\u0007\u0010\u00ef\u00a9T\u009d9\u00b3c\u0006+\u0014nMhf\u0015S YB\u00938\u00a9%J=\u001f\u00be\u001c\u00d9\u00ca\u00d4\u001e\u00b6\u00b1\u0016\u009a<\u00e2\u00e8\u00b4\u0091\u00dd\u00b8\u00fc\u0080\u000b\u00b1\u00bc6\u0010\u001f<\u00c8:\u0090\u00d1\u0081Y\u00ce[W4\u00ce\u007f3\u0015\u0018nM\u00f5\\n\u000f\u009e{cP\u00a7\u00c6\u0092\u00da\u0099\u008dg\u00f6&\b\u00d4\u0096A\u0096 \u0084\u00a9\u00e7\u00b5\u00f0\u00974N\u00d2\u00d3\f\u00d2\u00c6}/\u00e7\u00ef\u00dd\u0088\u0003\u008f\u009d\u00ceN\u0088d\u00b1\u00f5\u00c3^\u0017z\u0010\u00db\u00a3|\\\u000f\u00db\u00a4\u007f\u009d \u0086\u0015}\u0016\u0090\u00c5\u0010U\u0097P\u00a0\u00ac\u00d7]\u000e\u0089p\u0011\u00f3L\u00f6\u00c9\u0084\u0018\u0098\u0000\u00a2\u00baO\u0082\u000e\u00e19\u0094\u00f9\u009f9E\u00ce\u00f1\rr6\u00e0i\u00cf\u008c\u00d9\u0010\n\b\u0005\u00c5\u00d0\u00d8@(\u0004\u00ea\u0089\u0011\u00a4\u00b0\u00bd\u0085\u0010\u00cd\u00a4\u00fa\u0005h\u0019\u00b5\u009b\u0010Yz\u00acdw\u00cfh j\u00b7\u00c4\u00ccz\u0096\fN\u00c3\u00ef\u00d3\u00d8\u00ed\u0014^\u00c6\u00b1u\u00a9=\u00bb\u00a4>\u00b0\u0081I\u00cd\u00faE\u00de:e\u0010|a\u008dw\u00b0RfA\u0098{\u0016\u0096\u000e\u00eb5\u001b\u0010\u009a\u0006\u000f\u008f\u00e5V\u00afB\u00db\u00917X\u00d1\u00ed\u00ae|\u0010S{3\u00a6t\u00aeY\u0087\":\u00c7\\\u00a7-\u009b\u00a7 cv\u0014x\u00bd\u0002\u0083\u00b2W7\u00b0\u00e3\u00a2\u0004 \u0086\u00c9\u00ef\u00e7\u00f3\u0090\u001d\u00b7!=\u00ac\u0083\u00a6\u00a8\u00d2\u00d2\u00eb\u0018r\u0004\u00efn\u009ebQz6J^6\u00f4\u00b9\u00a6-\u00f7\u00b8\u00a0\"\u00de\u0096\u00b2\u00a4\u0010q\u00abas&C\u0096O\u00a4\u008d\u00fdW4\u00ab\u00fd\u001b\u0018\u000e\u007f\u0086\u00fdd\u00ae\u00a7\u00847\u00b8K\u00ff\u00e3M\u008c\u001eM0\u0088\u00f2\u0018\u00e19\u001c\u0010e\u0015,\u00af\u00a1\u00ae\\\u001d\u000e\u00fcG\\|C\u00cd\u009a\u0010\u00aeQ\u00aej#\u00a3\u0093\u00ae~\u00b5\u0080\u0080\u00d8\u00acn\u00ed\u0010\u0084\u00c33I9\u00d4\t\u00f2\u0093V,\u00e1\u00d3\u00c7\u00fe\u0087\u0010\f\f\u0085\u00dc\u00b5\u00f1H\u00d83\u0012N\u00d8Z\u00a7i\u0006\u00105z\u0091\u00a7\u00a4s\u0012\u00b4\u0010\rT\u008c\u00f8\u00cf,\u00b8 \u00b3\u000f#s^\u0093\u00e2I\u00c0\u00c2\u0017z\u0001\u00b4\u00c9`\u00f6\u00fd*\n\u00af\u009eQ\u00a1Z\u00ed\u00a0\u000b\u00f6\u00e3\u00e3\u00b3 \u00ec\r\u00c5\u00f7\u008c\u0014*\u0010\u0082\u001e\u00e3>\u0011in0\u0010\u00ccyN\u001d^\u00ec\u00af\u00f5i\u0087\u00ac\u00carS\u00c5\u0010\u00ae\f\u0016\u00b7-\\:g\u00c8\u0016ro\u00c8r+\u009b\u0010\u00ff\u00ce\u0089\u00e8\u0014\u00f4\u00a7\u00ab\u00b2\u00e7@\u00d4>\u00f9xQ\u0010\u00df1\u0007\u009b\u00c8_\u00f3\u00d8fW\u00f8F\u0000\u0010\u00ea\u0099\u0010\u0093\u000e\u00ad\u00ea\u00c6\u007fq\u00d9\u00b8!\"\u0089\u00ecE\u00e8\u008c\u0010\u00ba\u0081\u0005\u00a89p\u00d7\u0001\u0010rw\u00f3\u0017,\u009a\u0087 a+\u00bd\u008e\u00cb\u00a8\u009b\u009ba\u0095\u00e5\u00a1\u00d3\u00d1\u0099\u00ceG1At\u0019C\u0086\u00fc\u00b9\u00ec\u001c\u00a2\u0012\u00bb\u009e&";
                    var13_6 = "\u00fa$\u00c5\u008d0\u00d5\u0004\u00b5\u0087\u00c6\u0017\u00c5j\u0006G\u0000 \u00f1\u001d\u00f3Y\u0018\u000f\u00da\u00f4^\u0006\u00b9\u0087\u0086I\u00bb\u00e8\n\u00e7WH\u00e1\u00cc\u00e9>g\u0007Y\u00cf\u00f7\u0094 ;\u0018\u009bz!\u00d6\u0006\u001c(\u00fc\u007f\u00d8\u00d4\u00b0\u00dc\u00c5V\u009a-\u00a4\u0016\u008cM\u009fP&\u0018H\u00db\u00d8\u0006\u00cb\u00c6\u00ab\u0089\u00e5\u0098a\u00f9\t%\u00ca\u00db|\u0014\u00beT@\u00ff\u0019\n\u0018\u00a1A\u00ecH\u00dc&\u00d3\u0092TA#\u00bfm\u00c7V\u0097\u000e*\u00ee\u009c\u00fe%\u0081P0M\u0095\u008d\u0007\u00cbl\u008b\u00ab\u00bf\u008d\u00ff_k\u0096\u00de\u00ca['\u00ae\u0093\u00b0T\u00e7\u00d0\u00ac<\u0085\u00c0\u00a1\u0002L<r\u0092\u00aa\u009b\u00f5p\u00ed\u00e18u8c/Do\u00b9\u0018rF\u008d\u0017\u00ae]\u00cc\n\u00d7\u00ef\u00ecI\u0010e\u00b6\u00e8o\u00b9\u0095|\u009dX\u00a0\u0081\u0018HZa\u00bff\u00c8\u0088\u00f5\u009b%`\u00f9\u00bd\u00fb(\u00de\u00dcO\u00bdJ#\u0081U\u0080\u0010\u00cc\u00dd\u00a6\u00bdE\u00ae\u0091\u00ce\u009f\u00bb-\u00c45\u00ad\u000eg\u0010\u00e3_\u00fd\u00fd]l\u00dd\u008f\u0010\u0011\u00d1\u0096%z\u00f6\u00c4\u0010\u00a4{\n1i\u0013oP\u00ce\u0011\u0017<u\b-\u001f\u0010\u00d0\u00c4\u00ce\u00c2\u008c\u00e1\u008f\u00c0\u00056.\u00a2\u0096C\u00cf{ \u001e\u00d8Zpr]\u008c{X\u00b0\u0011\u00b4\u00bb\u0095\u00e4\u00cf\u0007WJ\u00d4g\u0005\u000e\u000b\u00e1\u00bbp\u00ca\u0080\u00fd:,\u0018\u00a2\u009aw[&\u0081\u00b0i\u00c15\u00a8\u00d6\u000e>\u0085\u00c4\u00ebu\u00cf\u00a2uKM\u00fe\u0010\u0092\u00f2A\u00ae\u00a6\u00d8qC@\u00b7\u00de\"\u00bfA\u00e2#\u0010\u00eb\t\u001f\b\u00bd\u009e\u00fa\u008a8A\u0089\u00c3\u00c6\u00c6\u00bb\u00b3\u0010\r\u00c4\u008c\u00eb0\u00bd\u00e9\u00ae9\u00f8\u008c\u00f6u\u008c\u009a\u0083\u0010F\u00b5\u00ac\u001b@g[\u00a6\u0001\u0007\u00b8t\u00ebvl\u0014 \u00d8\u00dc\u00863c\u00b1-\u00a6\u00d0\u0007\u009fx\u0004\u00f1\u00ba\u00cd\u00a4\u00d1\u00994\u00b0\u00ed\u00ab\u00f0\u00fa\u0099zh\u00a0\u00ec!\u00e2\u0010|[\u009e\u0019\u00b3\u0006\u00bd\"\u00d7\u0013,!\u00ac^\u00e5\u00e8\u0018\u000f\u00b6;\u0006\u00d8@\u008a\u00a7\u0090)\u00cb\u00d3X\u001c\u0085\u0019~\u00a3B\u00cb\u00b0\u00d8\u0083\u0019\u0010\u000f\u00c0\u008d\u00f9\\\u00c2\u000b\u00f4\u0003\u00f6\u00beN\u00faH\u00c1v \u00a3\u00ce\u00f4\u00bcI\f\u00f0\u00cf\u00e3\u009a\u0085!\u00b2\u00ce\u0092\u00f0d\n\u00ac\u0011\u00c9Z+\u00bd\u0016\u00ba\u008c\u00b9\u00d7\u00ea\u00d1\u00ee\u0010x\u00da3Z\u00c2\u001f\u00cdW\u00e8\u0086\u0093\u00a5\u00a0\u008f&\u00aa \u0017\u00816Q\u0096\u00e6\u00e3\u00c9C\u00fd\u00e7\u00c8*\u00f5\u00a3\u00bc\u0094n\u0010\u00ad1B\u00eb\b\u00ff\b\u0080*eh\u00b8\u00d6\u0018\u00b5,\u00f1\u00f4e8>w.+%4\u00b6\u0001\u000b\u0013Z\u0018$i\u00a6rC\u00ad\u0010\u00eb\u00ec\u00f5\u00bd\u00ea\u0016]\u00f2\u00ba\u0018\u001e\u00b0\u00ba\u00a6V8\u0018\u008ah]\u0000_h\u00be\u0093\u00aa\u00d1\u00f27\u00f3K\u0002=\u0093\u00f1\u00f8\u00fd\u0083\u0099\u0084\u00fa \u00885\u008d\u001a)?-\u00fb\u00d1\u0005\u00c9\u00fe~\u00d7jN\u00ce\u008d\u00fb\u0087\u00cc\u00e0\u009e\u00b7!\u00e3\u00e2\u00a3t\u0083Qk \u007f\u00f0?kp$\u0097+*\u00ba\u00af\u00e9\u0084Z\u0093\u00b4\u00a1-m\u00a5\u0000\u0000\u00c6[\u00d7\u00e4\u009a2\u00d2\u00f7\u00c5\u00e9\u0010f\u00da\u009f\u0006\u00aam\u00b3\u00a6k\u00ce\u00c4lo\u009f\u00ab\u009b ;`P\u0088\u00aa&\u00b73\u00a6\u00fc\u00ae\u0010\u00c9|?sH\u0099\u00e3\u0084P,m\u00b6\u00cc\u0002\u0000\u008bq\u008br\u008e\u0018\n\u00f3\u00b4\u00efl\u00e6#\u0006rZ\u0083d\u00f5\u00bb\u00bd\u00d8\u00b5\u0096ytNj\r_ \u00065!\f\t\u008e\u008f\u00c1$w\u00e7Zg\u000e\u00ca\u009f\u0082\u008c\u009e\u00a0\u00185\u00c8\u00fe\u00e5\u00fc\u00e4\u001d\u00eb\u00b0\u00dd\u0007\u0010\u00ef\u00a9T\u009d9\u00b3c\u0006+\u0014nMhf\u0015S YB\u00938\u00a9%J=\u001f\u00be\u001c\u00d9\u00ca\u00d4\u001e\u00b6\u00b1\u0016\u009a<\u00e2\u00e8\u00b4\u0091\u00dd\u00b8\u00fc\u0080\u000b\u00b1\u00bc6\u0010\u001f<\u00c8:\u0090\u00d1\u0081Y\u00ce[W4\u00ce\u007f3\u0015\u0018nM\u00f5\\n\u000f\u009e{cP\u00a7\u00c6\u0092\u00da\u0099\u008dg\u00f6&\b\u00d4\u0096A\u0096 \u0084\u00a9\u00e7\u00b5\u00f0\u00974N\u00d2\u00d3\f\u00d2\u00c6}/\u00e7\u00ef\u00dd\u0088\u0003\u008f\u009d\u00ceN\u0088d\u00b1\u00f5\u00c3^\u0017z\u0010\u00db\u00a3|\\\u000f\u00db\u00a4\u007f\u009d \u0086\u0015}\u0016\u0090\u00c5\u0010U\u0097P\u00a0\u00ac\u00d7]\u000e\u0089p\u0011\u00f3L\u00f6\u00c9\u0084\u0018\u0098\u0000\u00a2\u00baO\u0082\u000e\u00e19\u0094\u00f9\u009f9E\u00ce\u00f1\rr6\u00e0i\u00cf\u008c\u00d9\u0010\n\b\u0005\u00c5\u00d0\u00d8@(\u0004\u00ea\u0089\u0011\u00a4\u00b0\u00bd\u0085\u0010\u00cd\u00a4\u00fa\u0005h\u0019\u00b5\u009b\u0010Yz\u00acdw\u00cfh j\u00b7\u00c4\u00ccz\u0096\fN\u00c3\u00ef\u00d3\u00d8\u00ed\u0014^\u00c6\u00b1u\u00a9=\u00bb\u00a4>\u00b0\u0081I\u00cd\u00faE\u00de:e\u0010|a\u008dw\u00b0RfA\u0098{\u0016\u0096\u000e\u00eb5\u001b\u0010\u009a\u0006\u000f\u008f\u00e5V\u00afB\u00db\u00917X\u00d1\u00ed\u00ae|\u0010S{3\u00a6t\u00aeY\u0087\":\u00c7\\\u00a7-\u009b\u00a7 cv\u0014x\u00bd\u0002\u0083\u00b2W7\u00b0\u00e3\u00a2\u0004 \u0086\u00c9\u00ef\u00e7\u00f3\u0090\u001d\u00b7!=\u00ac\u0083\u00a6\u00a8\u00d2\u00d2\u00eb\u0018r\u0004\u00efn\u009ebQz6J^6\u00f4\u00b9\u00a6-\u00f7\u00b8\u00a0\"\u00de\u0096\u00b2\u00a4\u0010q\u00abas&C\u0096O\u00a4\u008d\u00fdW4\u00ab\u00fd\u001b\u0018\u000e\u007f\u0086\u00fdd\u00ae\u00a7\u00847\u00b8K\u00ff\u00e3M\u008c\u001eM0\u0088\u00f2\u0018\u00e19\u001c\u0010e\u0015,\u00af\u00a1\u00ae\\\u001d\u000e\u00fcG\\|C\u00cd\u009a\u0010\u00aeQ\u00aej#\u00a3\u0093\u00ae~\u00b5\u0080\u0080\u00d8\u00acn\u00ed\u0010\u0084\u00c33I9\u00d4\t\u00f2\u0093V,\u00e1\u00d3\u00c7\u00fe\u0087\u0010\f\f\u0085\u00dc\u00b5\u00f1H\u00d83\u0012N\u00d8Z\u00a7i\u0006\u00105z\u0091\u00a7\u00a4s\u0012\u00b4\u0010\rT\u008c\u00f8\u00cf,\u00b8 \u00b3\u000f#s^\u0093\u00e2I\u00c0\u00c2\u0017z\u0001\u00b4\u00c9`\u00f6\u00fd*\n\u00af\u009eQ\u00a1Z\u00ed\u00a0\u000b\u00f6\u00e3\u00e3\u00b3 \u00ec\r\u00c5\u00f7\u008c\u0014*\u0010\u0082\u001e\u00e3>\u0011in0\u0010\u00ccyN\u001d^\u00ec\u00af\u00f5i\u0087\u00ac\u00carS\u00c5\u0010\u00ae\f\u0016\u00b7-\\:g\u00c8\u0016ro\u00c8r+\u009b\u0010\u00ff\u00ce\u0089\u00e8\u0014\u00f4\u00a7\u00ab\u00b2\u00e7@\u00d4>\u00f9xQ\u0010\u00df1\u0007\u009b\u00c8_\u00f3\u00d8fW\u00f8F\u0000\u0010\u00ea\u0099\u0010\u0093\u000e\u00ad\u00ea\u00c6\u007fq\u00d9\u00b8!\"\u0089\u00ecE\u00e8\u008c\u0010\u00ba\u0081\u0005\u00a89p\u00d7\u0001\u0010rw\u00f3\u0017,\u009a\u0087 a+\u00bd\u008e\u00cb\u00a8\u009b\u009ba\u0095\u00e5\u00a1\u00d3\u00d1\u0099\u00ceG1At\u0019C\u0086\u00fc\u00b9\u00ec\u001c\u00a2\u0012\u00bb\u009e&".length();
                    var10_7 = 16;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = LlamaUtil.calcString_848(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "N<\u00b8\u00bc\u00fd\")HVA\u0010\u00d59R\u00c4l\u0096\u0000g\u00ac\u0088\u00b3\u00c5\u0097\u00fe\u00c5f\u00a8\u00e1\u0084\u00f8\u0099\u0010\u00ad\u00c7G\u0087B_Q\u00ac`\u00a5\u00ac\u00e2\u00bf~W\u0097";
                        var13_6 = "N<\u00b8\u00bc\u00fd\")HVA\u0010\u00d59R\u00c4l\u0096\u0000g\u00ac\u0088\u00b3\u00c5\u0097\u00fe\u00c5f\u00a8\u00e1\u0084\u00f8\u0099\u0010\u00ad\u00c7G\u0087B_Q\u00ac`\u00a5\u00ac\u00e2\u00bf~W\u0097".length();
                        var10_7 = 32;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = LlamaUtil.calcString_848(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            LlamaUtil.listOfString = var14_3;
            LlamaUtil.listOfString_1 = new String[67];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -4015318866551232115L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        LlamaUtil.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        LlamaUtil.listOfString[11] = "\u00f55\u00a3\u00ec4\u00c5\u00f6*";
        LlamaUtil.listOfString[26] = "\u00cc\u00ef\u009f\u00edo\u00c2s\u00f1";
        LlamaUtil.listOfString[30] = "\u00d3C \u00d8`\u00fd\u00dd\u0091";
        LlamaUtil.listOfString[36] = "/PhCb\u00d9ob";
        LlamaUtil.listOfString[39] = "\u00a9\u0080\u00e6\u009f\u00e9\u00beZ.";
        LlamaUtil.listOfString[42] = "vz\u0093\u0099\u00cb\u00cb\u00c6x";
        LlamaUtil.listOfString[44] = " \u008c\u00c4\u009d\u0096-S\u00ca\u00c1\u00ad/\u00c9\u00ba\u0080[\u0095";
        LlamaUtil.listOfString[52] = "urn\u00c6\u00d7^\u00ed\u00ba";
        LlamaUtil.listOfString[53] = "\u00fe\u00de\u0094[\u00c9,\u00db\u00be";
        LlamaUtil.listOfString[54] = "\u009avp\u0085\u008bu\u00b7\u00ab";
        LlamaUtil.listOfString[55] = "\u00caLu\u009b\u008c[\u0096\u00f0";
        LlamaUtil.listOfString[60] = "\u00e9iX\"\u00c2\u00e2T\u009b";
        LlamaUtil.listOfString[64] = "\u0093\u0089\t\u00ac/\u00a0\u00805#\u00f6S-\u00d8\u00d1\r\u00e3";
        LlamaUtil.listOfString[65] = "\u00914iQ\u00cc\u0092nJ\u00ce\u00b4\u00c8^\u0092/\u0097\u0086";
        LlamaUtil.listOfString[66] = "\u00fb\u0085n\u00f8K\u00d2\u00e3@";
        LlamaUtil.listOfString_2[4] = "java/lang/Boolean";
        LlamaUtil.listOfString_2[9] = "java/lang/Float";
        LlamaUtil.listOfString_2[18] = "java/lang/Integer";
        LlamaUtil.listOfString_2[19] = "java/lang/Void";
        LlamaUtil.listOfString_2[26] = "java/lang/Long";
    }

    private static IdentifierException calcclass_151_407(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_848(byte[] byArray) {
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

    private static String calcString_849(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x204F;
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
            LlamaUtil.listOfString_1[n2] = LlamaUtil.calcString_848(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1069(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = LlamaUtil.calcString_849(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1218(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1064(long l, long l2) {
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
            case 0 -> 34;
            case 1 -> 1;
            case 2 -> 43;
            case 3 -> 3;
            case 4 -> 17;
            case 5 -> 38;
            case 6 -> 18;
            case 7 -> 19;
            case 8 -> 62;
            case 9 -> 60;
            case 10 -> 9;
            case 11 -> 37;
            case 12 -> 63;
            case 13 -> 13;
            case 14 -> 12;
            case 15 -> 20;
            case 16 -> 40;
            case 17 -> 31;
            case 18 -> 24;
            case 19 -> 50;
            case 20 -> 33;
            case 21 -> 42;
            case 22 -> 30;
            case 23 -> 54;
            case 24 -> 25;
            case 25 -> 45;
            case 26 -> 22;
            case 27 -> 36;
            case 28 -> 2;
            case 29 -> 46;
            case 30 -> 41;
            case 31 -> 4;
            case 32 -> 55;
            case 33 -> 57;
            case 34 -> 14;
            case 35 -> 15;
            case 36 -> 39;
            case 37 -> 59;
            case 38 -> 61;
            case 39 -> 5;
            case 40 -> 16;
            case 41 -> 35;
            case 42 -> 58;
            case 43 -> 11;
            case 44 -> 52;
            case 45 -> 49;
            case 46 -> 47;
            case 47 -> 53;
            case 48 -> 51;
            case 49 -> 10;
            case 50 -> 26;
            case 51 -> 0;
            case 52 -> 23;
            case 53 -> 32;
            case 54 -> 29;
            case 55 -> 21;
            case 56 -> 8;
            case 57 -> 56;
            case 58 -> 6;
            case 59 -> 44;
            case 60 -> 7;
            case 61 -> 48;
            case 62 -> 27;
            default -> 28;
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
        LlamaUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_865() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "S\u0016\r\n6IS\u0016\u001aV:FI]\u001aH:SN,L\u0017n\u0014";
        objectArray[1] = "}\u0017',:[}\u00170p6Tg\\0n6A`-b2b\n ";
        objectArray[2] = "`\u001e=yoo`\u001e*%c`zU*;cu}$}o1>";
        objectArray[3] = "\u0010kgkt\n\u0010kp7x\u0005\n p)x\u0010\rQ\"v)Z";
        objectArray[4] = Boolean.TYPE;
        LlamaUtil.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "IF=\u001e{EIF*BwJS\r*\\w_T|z\u0001&";
        objectArray[6] = "P( NLNP(7\u0012@AJc7\f@TM\u0012cT\u0017";
        objectArray[7] = "\u001c\u0013h\u0012v$\u001c\u0013\u007fNz+\u0006X\u007fPz>\u0001)-\f.tK";
        objectArray[8] = "1Fx)P\u00171Fou\\\u0018+\rok\\\r,|=1\u000fF";
        objectArray[9] = Float.TYPE;
        LlamaUtil.listOfString_2[9] = "java/lang/Float";
        objectArray[10] = "`BTu\bt|XV)\u0012`l[\u001d8\u0016hj^Gu\u0013l\u007f\\\u001d\u0202";
        objectArray[11] = "<{J#VK\u0015BV9T\u0017\u000fVF:\u001f\u0006\bE@\u007fB\u0000\u0013CL?VK4RQ%X\u000b\u0000\f";
        objectArray[12] = "\nT\u001e1N\u0015\u0016N\u001cmT\u0001\u0006MW|P\t\u0000H\r1U\r\u0015JW\u0438";
        objectArray[13] = "%\n=hV\u0015%\n*4Z\u001a?A**Z\u000f80xs\n";
        objectArray[14] = "\u0012\u0005\u0015y;2\u0012\u0005\u0002%7=\bN\u0002;7(\u000f?Pcoh";
        objectArray[15] = "CuA\u001a#DCuVF/KY>VX/^^O\u0004\u0007~\u0015";
        objectArray[16] = "\b\fmgSS\u0014\u0016o;IG\u0004\u0015$*MO\u0002\u0010~g@V\u000ePM%ND\u0006\u0012y";
        objectArray[17] = "8RP\u000bI78RGWE8\"\u0019GIE-%h\u0010\u001d\u0017h";
        objectArray[18] = Integer.TYPE;
        LlamaUtil.listOfString_2[18] = "java/lang/Integer";
        objectArray[19] = Void.TYPE;
        LlamaUtil.listOfString_2[19] = "java/lang/Void";
        objectArray[20] = "'i8gWt'i/;[{=\"/%[n:Stx\u000e.";
        objectArray[21] = "-uTI+4-uC\u0015';7>C\u000b'.0O\u0011^uj";
        objectArray[22] = "\u0000\u001a\fKWK\u0000\u001a\u001b\u0017[D\u001aQ\u001b\t[Q\u001d IW\u0002\u0010";
        objectArray[23] = ")\u000f\u00168)o)\u000f\u0001d%`3D\u0001z%u45S$}1";
        objectArray[24] = "\r\u0016\u0019(bR\u0011\f\u001btxF\u0001\u000fPe|N\u0007\n\n(qW\u000bJ\u001bpuI\u0016\u0017PhuS\u0015\u000b\fm>b\u0014\u0001\u0010r@F\u0001\u000f\u001br";
        objectArray[25] = "\u0005E`;\"\"\u0005Ewg.-\u001f\u000ewy.8\u0018\u007f& v}";
        objectArray[26] = Long.TYPE;
        LlamaUtil.listOfString_2[26] = "java/lang/Long";
        objectArray[27] = "TE\u0014\u0016\u0016-TE\u0003J\u001a\"N\u000e\u0003T\u001a7I\u007fV\u000bC";
        objectArray[28] = "~zJK\u0014\u0011b`H\u0017\u000e\u0005rc\u0003\u0006\t\u0016t&^\u0000\u0012\u0010xfJK5\u0001e|D\u000b\u0001";
        objectArray[29] = "\u0016\u0004G\u0002\u001eZ\u001d\u000bVM\u007fT\u0016\u0000R\u0017";
        objectArray[30] = "k\u0006\u001f\u000f~*w\u001c\u001dSd>g\u001fVBc-aZ\u000bDx+m\u001a\u001f\u000fI1q\u0019+Dx+m\u001a\u001f";
        objectArray[31] = "\u001cI@U+2\u0000SB\t1&\u0010P\t\u00185.\u0016USU0*\u0003W\t\u0450";
        objectArray[32] = "\u0003e\u0003ga}\u001f\u007f\u0001;{i\u000f|J*\u007fa\ty\u0010grx\u00059\u0002,r|\u0019e\u0001g~g\bb\b,=E\u0003s\u0011%vK\rc\u0001.|z\u0015";
        objectArray[33] = "\u0017\u0017PId\u0001\u001c\u0018A\u0006\f\u0001\u0012\u0017R";
        objectArray[34] = "J?k%\u0000cV%iy\u001awF&\"h\u001dd@c\u007fn\u0006bL#k%<cH/iy!sQ9ee\u0015";
        objectArray[35] = ";=c7fZ\u0012\u0004\u007f-d\u0006\b\u0010o./\u0017\u000f\u0003ikr\u0011\u0014\u0005e+fZ3\u0014x1h\u001a\u0007J";
        objectArray[36] = "\r:r6)/\u0011 pj3;\u0001#;{4(\u0007ff}/.\u000b&r6\u00195\r$py5\t\u0007<aq5=";
        objectArray[37] = "\u007fe\r1\"*c\u007f\u000fm8>s|D|?-u9\u0019z$+yy\r1\u001e*|{9z$+yy\r";
        objectArray[38] = "Q\u0000\u001f )\u0012Z\u000f\u000eoE\u0011T\r\f i";
        objectArray[39] = "-JeE3f1Pg\u0019)r!S,\b.a'\u0016a\u0004,~#VfE\u0002|/Uc\u0005%F6Qn\u0018";
        objectArray[40] = "\"6'Rhs)96\u001d\u0015k:>?T";
        objectArray[41] = "\u0011\u0017m]N`\r\ro\u0001Tt\u001d\u000e$\u0010P|\u001b\u000b~]]e\u0017Kl\u0016]a\u000b\u0017o]Qz\u001a\u0010f\u0016\u0012X\u0011\u0001\u007f\u001fY";
        objectArray[42] = "/Y=RFN\u0006`!HD\u0012\u001ct1K\u000f\u0003\u001bg7\u000eR\u0005\u0000a;NFN'p&TH\u000e\u0013.";
        objectArray[43] = "\nR\t\u000e:.\u0014Z\u0013Ar.\u000eP\u000b\u0006{5Nq\u0010\u0000x>\u0001],\u001ad+\fZ\u001a\u001d";
        objectArray[44] = "4\u007faP\u000e\"(ec\f\u001468f(\u001d\u0010>>crP\u001d'2#s\n\u0015;(#i\u001c\u001628yuP/4)bj\u0012\u001e6)";
        objectArray[45] = "<\u0019\u0010~>$c\u000eR+\u0003xm\tM!oJ=K\u0017v\u0003q:\u000bG(o'eLMF";
        objectArray[46] = "xqNwaryi\u001bm\u0007\u0159Hu\u0002y}31q\u0013,u";
        objectArray[47] = "\u0016!0;oML?vw\u0000\u0018\u0018\"Tvj*\u00192sjf\u001e\u000fNsi{\u001e\u001d(\u007fe~\u001ct\"14`\u001d\r5ridq";
        objectArray[48] = "5>\u0017\u0000]cp\u007f\u0013=_1pc\tQmf=>V\r:e7y^B\\.rzQ=";
        objectArray[49] = "ihy\u0014\\\u001ahp,\u000e:\u04dbY:*NQ\f);2\u001bK";
        objectArray[50] = "6\u0014F#\u0007}7\f\u00139a\u01b8\u0006\u000e\u0015,\u0000hz\b\u0006!\u001f";
        objectArray[51] = "\fKV1\u0010oH\nW<,oXI]?@]\u000b\u000e\u0003f\u0011\n\u000fV]&Pa\t_Q2,1^V\f\"Ag\u000b\f\u0001X";
        objectArray[52] = "]\u001f\u001eS2RY\u001aK^^S\u0007\u0010F@\t\u0004YG\u001e,bQ[E\u001f\u0015=F\u0019\u0010";
        objectArray[53] = "|vF\u0005ws(\u007f\u0005\\\u0007&vsG2>w/)?\t=3{xS_btq\u0016";
        objectArray[54] = ".\"i\u0014l&t</X\u0003u!1\bMgg!M5H:pqs0\u0019~qL";
        objectArray[55] = "Q$9\u001f5\u001c\u001aa:\u0010J\u001f\u0005c#H&-V!y\u0012tzU%&C0@\u000f/*\u0012JA\u0003|rU'\u0017V&\u007f/";
        objectArray[56] = "Q\")dli\u0005+j=\u001c2Q>0cp\u0000\u0000sh;%WQ: mp5C8.?\u001c9]$m\u007fl2Sx6\u0004";
        objectArray[57] = "fS7ZDZgKb@\"\u0439VI\u007fP\\F.Vd\u0000\u0019";
        objectArray[58] = "N\\I0!@ER\u0015kZUMAOj6g\u001d\u0000\u0015<Z_\u001a\u0005\u0013o*\u0000NAT\r";
        objectArray[59] = "W_(v7+\t\u001336U\u0292iQ4w:x\u000f]8r8\u0011";
        objectArray[60] = "vyF\u0013\u0005Xc`\\\u0018;\nt~}\u0010P\u0006t~%\u0019@\u0015w\u007fW\u0004I\u000bk\u0002";
        objectArray[61] = "\u0012;uW|{Y~vX\u0003xF|o\u0000oJ\u0014;5V2\u001d\u0016:j\u000by'L0fZ\u0003$\u0010z?\u0018eoUy0g";
        objectArray[62] = "\u000e/S\f\u00114KnW1\u0013fKrM]!1\u0006/\u0013\bv0\\q\u001bK\u001bf\t+\u00161";
        objectArray[63] = "ed;#D?aan.(>?kc0\u007fi`68\\I- :b&\u0015-&y";
        objectArray[64] = "\u0001u\u000bN8I\u00073\u0016QJe%\u00161g\u0007.\u0001u\u000bN8I\u00073\u0016Q";
        objectArray[65] = "\u001c,r}]0\b32ee#\n!bl\u00194\u001d\u0015nk\u00198\u0001!x\u0017\u0019;\u001c!jq\u00157\u0019#\u0003{[f\u0007\"zl\u0018;\u0003N";
        objectArray[66] = "H9y*2~\u0012'?f]\u01a6*m-yl8G;x#aBFhyz1;Q+$~]";
        objectArray[67] = "4_v#\u001ez H.2o&0O(6\u0003\u0014c\nxhox6Py+\u0002.c\ntQ";
        objectArray[68] = "\u0004w#{\r5\u00021>d\u007f\u0015/\u0000RsF#\f<5u\u0000>\u0013";
        objectArray[69] = "\u0003=u\u0010[\u000e\u0003wn\u00166\b\u0005{i\u001aZ:V>1L6V\u0003d8\u0007[\u0000V>5}";
        objectArray[70] = "T[5h `UC`rF\u044bd_yf<!\u001d[h34";
        objectArray[71] = "@>\bmi|\\(\\m\u0007k=8Q-j8Y.\u0011s`GFsQpx#P3\u000fz\u0007";
        objectArray[72] = "U3\u0006!{i\u000f-@m\u0014\u05547gRr%/Z1\u0007((U";
        objectArray[73] = ",M?5{,w\t-%\u0018\u0000\r2\u001e\u001eDK,M?5{,w\t-%";
        objectArray[74] = "r0@<-xd\"Sb\u0012b}:P4Ur\u0014`@$|!j:Q;+\u001cr0@<-xd\"Sb\u0012";
        objectArray[75] = "qv{9\u0005 47\u007f\u0004\u0007r4+eh5%yv;?b&s12{\u0004m62=\u0004\u000e!w+n}\u0019b*/\u0002";
        objectArray[76] = "D;\bd\u000baE#]~mp\u000f\u0019^t\u0011p\u00104|h\u0007\u0011\u001bc\u00013\u000faD7Etm*\u001f:\bu\u0000|J`\u0005\u000f";
        objectArray[77] = "5[I2\u0006\u000e=\u0002\u0012ddM%[\u000f4#]L\u0004\u0019:UI!RL`X35[I2\u0006\u000e=\u0002\u0012dd";
        objectArray[78] = "HK\u000ehRYL\b\u000e,0B\u001b\r\u000bv\\pKNR!0\u0019\u001b\f\u0005,NC\n\u0013R\u0011";
        objectArray[79] = "\u001fh\u001b\u0002-\u001fX-\u0018Q\u001dRe-B^p\u0001\u0001;\u0002\u0000z~\u001efB\u0003b\u001a\b&\u001c\t\u001d";
        objectArray[80] = ")d:Hc\u0006l%>uaTl9$\u0019S\u0006-`xL\u0004X|0,IjSi&*uh\u0007/9/\f\u007fDr=C";
        objectArray[81] = "SXr\u007fY\u0001\fO0*d]\u0002H/ \boT\u000fvv\\8T_,v\u001eU\u0002\nv{d";
        objectArray[82] = "LQ{\u0011,\rMI.\u000bJ\u0014|\u0002*C'\u001e\u0000O*C7}MSs\u0017)\u0001\u0000Ss\u0007J";
        objectArray[83] = "b~i2&\u0018cf<(@\u0450R\u007f$`}\u00018r#=1";
        objectArray[84] = "<\u0017'i\u000bT(\u0000\u007fxz\b8\u0007y|\u0016:kB&\"zW6\u001bgg\u0011Q?\u0017s\u001bA\u00066Jcv\u0017SlG\u0019";
        objectArray[85] = ";\u0001k\u0005p\u00053\u0005k\u0000\u000b\t?\u0005u\u0002g;lD,]\u000bW9\u001a$\u001ff\u0001l@)e";
        objectArray[86] = "YM/:B\u0018\u000b\u001e,3|CX#t)@Y_Lp,\u0015T";
        Object[] objectArray2 = objectArray;
        objectArray[87] = "\u007f\u0004]\u0016SA{\u0015\b\u001ebCt\u0005f\r\u0019Ys\u0018\\\r\u001eI\u0019\u0004\u0006\u0013\u0018\u0001`\u0013Z\t\b8\u007f\u0004]\u0016SA{\u0015\b\u001eb";
    }

    private static Class calcClass_768(long l, long l2) {
        Class<?> clazz = null;
        int n = LlamaUtil.calcInt_1064(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LlamaUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2304(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2305(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2306(long l, long l2) {
        int n = LlamaUtil.calcInt_1064(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = LlamaUtil.calcClass_768(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LlamaUtil.calcClass_768(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LlamaUtil.calcField_2304(clazz3, string2, clazz2)) != null) {
                    LlamaUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LlamaUtil.calcField_2305(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LlamaUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LlamaUtil.calcClass_768(2067976184424276L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2304(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2305(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2306(long l, long l2) {
        int n = LlamaUtil.calcInt_1064(l, l2);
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
                clazz3 = LlamaUtil.calcClass_768(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LlamaUtil.calcClass_768(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LlamaUtil.calcMethod_2304(clazz, string, clazz2, n2, classArray2)) != null) {
                        LlamaUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LlamaUtil.calcClass_768(2067976184424276L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LlamaUtil.calcMethod_2305(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LlamaUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LlamaUtil.calcClass_768(2067976184424276L, 0L);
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

    private static MethodHandle calcMethodHandle_768(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'F' || c == '\u00d3' || c == 'g' || c == '\u00a4') {
                field = LlamaUtil.calcField_2306(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LlamaUtil.calcMethod_2306(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1070(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LlamaUtil.calcMethodHandle_768(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1219(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LlamaUtil.class, "calcObject_1069", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LlamaUtil.class, "calcObject_1070", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

