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
import java.util.Random;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.EntityUtil4;
import org.rusherhack.client.impl.MathUtilsUtil2;
import org.rusherhack.client.impl.SpeedMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Vec3Util
extends ToggleableModule {
    private int intValue;
    private double doubleValue;
    public static Vec3Util vec3Util;
    private final BooleanSetting booleanSetting;
    public static boolean boolValue;
    private final BooleanSetting booleanSetting_1;
    public final EnumSetting<SpeedMode> enumSetting;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private int intValue_1;
    private float floatValue;
    private final NumberSetting<Float> numberSetting;
    private double doubleValue_1;
    private final BooleanSetting booleanSetting_4;
    private boolean boolValue_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public double getDouble_34() {
        double d;
        block3: {
            int n;
            block4: {
                LocalPlayer class_7462;
                Setting[] settingArray;
                block2: {
                    long l = longValue ^ 0x73D401FF83L;
                    Vec3Util vec3Util = this;
                    d = 0.2873;
                    settingArray = ElytraFly.getSettingArray_18();
                    Minecraft class_3102 = Globals.Minecraft;
                    class_7462 = class_3102.player;
                    if (settingArray == null) break block2;
                    if (class_7462 == null) break block3;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    class_7462 = MonsterRoomFeature.player;
                }
                Holder class_68802 = MobEffects.SPEED;
                LocalPlayer ChatTypeDecoration = class_7462;
                n = ((LivingEntity)ChatTypeDecoration).method_6059(class_68802);
                if (settingArray == null) break block4;
                if (n == 0) break block3;
                Minecraft SaveAllCommand = Globals.Minecraft;
                Holder class_68803 = MobEffects.SPEED;
                LocalPlayer class_7464 = SaveAllCommand.player;
                MobEffectInstance class_12932 = ((LivingEntity)class_7464).method_6112(class_68803);
                n = class_12932.method_5578();
            }
            int n2 = n;
            d *= 1.0 + 0.2 * (double)(n2 + (4 ^ 5));
        }
        return d;
    }

    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block11: {
            int n;
            Object object2;
            block10: {
                Setting[] settingArray;
                block9: {
                    block8: {
                        MathUtilsUtil2 mathUtilsUtil2;
                        block7: {
                            long l = longValue ^ 0x15D6D8E9F7FCL;
                            settingArray = ElytraFly.getSettingArray_18();
                            Vec3Util vec3Util = object2;
                            object2 = object;
                            object = vec3Util;
                            if (boolValue) {
                                return;
                            }
                            Minecraft class_3102 = Globals.Minecraft;
                            LocalPlayer class_7462 = class_3102.player;
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                            double d = ((Entity)class_7462).method_23317() - ((Entity)ChatTypeDecoration).xOld;
                            Minecraft SaveAllCommand = Globals.Minecraft;
                            LocalPlayer class_7464 = SaveAllCommand.player;
                            Minecraft class_3105 = Globals.Minecraft;
                            LocalPlayer class_7465 = class_3105.player;
                            double d2 = ((Entity)class_7464).method_23321() - ((Entity)class_7465).zOld;
                            double d3 = d;
                            double d4 = d2;
                            ((Vec3Util)object).doubleValue = Math.sqrt(d3 * d3 + d4 * d4);
                            mathUtilsUtil2 = MathUtilsUtil2.mathUtilsUtil2;
                            if (settingArray == null) break block7;
                            if (mathUtilsUtil2.boolValue) break block8;
                            mathUtilsUtil2 = ((Vec3Util)object).enumSetting.getValue();
                        }
                        if (mathUtilsUtil2 == SpeedMode.ENTITY) break block9;
                    }
                    return;
                }
                Minecraft SaveOffCommand = Globals.Minecraft;
                Minecraft SaveOnCommand = Globals.Minecraft;
                Minecraft NetherFortressStructure = Globals.Minecraft;
                LocalPlayer class_7466 = NetherFortressStructure.player;
                Predicate<Entity> predicate = class_12972 -> {
                    long l = longValue ^ 0x6812C837D39FL;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    Entity class_12973 = class_12972;
                    int n = class_12973.method_5810();
                    if (settingArray == null) return n != 0;
                    if (n == 0) return 0 != 0;
                    Minecraft class_3102 = Globals.Minecraft;
                    Entity class_12974 = class_12972;
                    LocalPlayer class_7462 = class_3102.player;
                    double d = (double)((Entity)class_7462).method_5739(class_12974) - 1.5;
                    n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                    if (settingArray == null) return n != 0;
                    if (n >= 0) return 0 != 0;
                    return 3 >> 1;
                };
                AABB InfestedBlock = ((Entity)class_7466).method_5829().method_1014(Mth.method_33723((double)1.5));
                LocalPlayer class_7467 = SaveOnCommand.player;
                ClientLevel NarrationElementOutput = SaveOffCommand.level;
                object2 = ((Level)NarrationElementOutput).method_8333((Entity)class_7467, InfestedBlock, predicate);
                n = object2.isEmpty();
                if (settingArray == null) break block10;
                if (n != 0) break block11;
                n = object2.size();
            }
            object2 = PlayerUtils.getDirectionalSpeed((double)n * 0.08);
            Minecraft class_3109 = Globals.Minecraft;
            Vec3 VanillaChestLoot = new Vec3((double)object2[3 >> 2], 0.0, (double)object2[4 ^ 5]);
            LocalPlayer class_7468 = class_3109.player;
            ((Entity)class_7468).method_45319(VanillaChestLoot);
        }
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send object) {
        block5: {
            int n;
            block7: {
                Setting[] settingArray;
                block6: {
                    Packet<?> class_25962;
                    Object object2;
                    block4: {
                        Packet<?> class_25963;
                        long l = longValue ^ 0x46BC0942D8EEL;
                        settingArray = ElytraFly.getSettingArray_18();
                        Vec3Util vec3Util = object2;
                        object2 = object;
                        object = vec3Util;
                        class_25962 = class_25963 = ((EventPacket)object2).getPacket();
                        if (settingArray == null) break block4;
                        if (!(class_25962 instanceof ServerboundMovePlayerPacket)) break block5;
                        class_25962 = class_25963;
                    }
                    object2 = (ServerboundMovePlayerPacket)class_25962;
                    n = boolValue;
                    if (settingArray == null) break block6;
                    if (n != 0) break block5;
                    n = ((SpeedMode)((Object)((Vec3Util)object).enumSetting.getValue())).equals((Object)SpeedMode.ON_GROUND) ? 1 : 0;
                }
                if (settingArray == null) break block7;
                if (n == 0) break block5;
                n = ((Vec3Util)object).intValue_1;
            }
            if (n == 3) {
                LocalPlayer class_7462;
                Object object3;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = class_3102.player;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                ((IMixinServerboundMovePlayerPacket)object2).setY(object2.method_12268(((Entity)ChatTypeDecoration).method_23318()) + (((Vec3Util)(object3 = object)).calcBool_95(class_7462 = MonsterRoomFeature.player) ? 0.2 : 0.4));
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public void doPlayerInput(PlayerInput var1_2, EventMove var2_3, double var3_4) {
        block24: {
            block16: {
                block25: {
                    block22: {
                        block23: {
                            block19: {
                                block21: {
                                    block20: {
                                        block17: {
                                            block18: {
                                                block15: {
                                                    var5_5 = Vec3Util.longValue ^ 3620116609835L;
                                                    v0 = this;
                                                    this = var1_2;
                                                    var1_2 = v0;
                                                    v1 = this;
                                                    var0_1 = v1.getFloat();
                                                    var8_6 = v1.getFloat_1();
                                                    var16_7 = Globals.Minecraft;
                                                    var19_8 = var16_7.player;
                                                    var9_9 = ((Entity)var19_8).method_36454();
                                                    var7_10 = ElytraFly.getSettingArray_18();
                                                    cfr_temp_0 = var0_1 - 0.0f;
                                                    v2 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                    if (var7_10 != null) {
                                                        if (v2 == false) {
                                                            cfr_temp_1 = var8_6 - 0.0f;
                                                            v2 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                                            if (var7_10 != null) {
                                                                if (v2 == false) {
                                                                    var2_3.setMotion(new Vec3(0.0, var2_3.getMotion().method_10214(), 0.0));
                                                                    return;
                                                                } else {
                                                                    ** GOTO lbl-1000
                                                                }
                                                            }
                                                        } else lbl-1000:
                                                        // 3 sources

                                                        {
                                                            v2 = (cfr_temp_2 = var0_1 - 0.0f) == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                                                        }
                                                    }
                                                    if (var7_10 == null) break block15;
                                                    if (v2 == false) break block16;
                                                    cfr_temp_3 = var8_6 - 1.0f;
                                                    v2 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 > 0.0f ? 1 : -1);
                                                }
                                                if (var7_10 == null) break block17;
                                                if (v2 < 0) break block18;
                                                v3 = var0_1;
                                                if (var7_10 != null) {
                                                    v3 = v3 > 0.0f ? -45.0f : 45.0f;
                                                }
                                                var9_9 += v3;
                                                var8_6 = 0.0f;
                                                v4 = var0_1;
                                                break block19;
                                            }
                                            v5 = var8_6;
                                            v6 = -1.0f;
                                            if (var7_10 == null) break block20;
                                            cfr_temp_4 = v5 - v6;
                                            v2 = cfr_temp_4 == 0.0f ? 0 : (cfr_temp_4 < 0.0f ? -1 : 1);
                                        }
                                        if (v2 > 0) break block21;
                                        v5 = var9_9;
                                        v6 = var0_1;
                                    }
                                    if (var7_10 != null) {
                                        v6 = v6 > 0.0f ? 45.0f : -45.0f;
                                    }
                                    var9_9 = v5 + v6;
                                    var8_6 = 0.0f;
                                }
                                v4 = var0_1;
                            }
                            v7 = (cfr_temp_5 = v4 - 0.0f) == 0.0f ? 0 : (cfr_temp_5 > 0.0f ? 1 : -1);
                            if (var7_10 == null) break block22;
                            if (v7 <= 0) break block23;
                            var0_1 = 1.0f;
                            v8 = var9_9;
                            break block24;
                        }
                        v9 = var0_1;
                        if (var7_10 == null) break block25;
                        cfr_temp_6 = v9 - 0.0f;
                        v7 = cfr_temp_6 == 0.0f ? 0 : (cfr_temp_6 < 0.0f ? -1 : 1);
                    }
                    if (v7 >= 0) break block16;
                    v9 = -1.0f;
                }
                var0_1 = v9;
            }
            v8 = var9_9;
        }
        var10_11 = Math.cos(Math.toRadians(v8 + 90.0f));
        var12_12 = Math.sin(Math.toRadians(var9_9 + 90.0f));
        var14_13 = (double)var0_1 * var3_4 * var10_11 + (double)var8_6 * var3_4 * var12_12;
        var3_4 = (double)var0_1 * var3_4 * var12_12 - (double)var8_6 * var3_4 * var10_11;
        var2_3.setMotion(new Vec3(var14_13, var2_3.getMotion().method_10214(), var3_4));
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive var1_1) {
        block3: {
            block4: {
                block5: {
                    block2: {
                        var2_2 = Vec3Util.longValue ^ 51906079655148L;
                        var4_3 = ElytraFly.getSettingArray_18();
                        v0 = this;
                        this = var1_1;
                        var1_1 = v0;
                        v1 = this.getPacket() instanceof ClientboundPlayerPositionPacket;
                        if (var4_3 == null) break block2;
                        if (!v1) break block3;
                        v1 = ((SpeedMode)var1_1.enumSetting.getValue()).equals((Object)SpeedMode.ON_GROUND);
                    }
                    if (var4_3 == null) break block4;
                    if (v1) break block5;
                    v1 = ((SpeedMode)var1_1.enumSetting.getValue()).equals((Object)SpeedMode.STRAFE);
                    if (var4_3 == null) break block4;
                    if (!v1) break block3;
                }
                v2 = var1_1;
                5496862509199503591L ^ var2_2;
                var1_1.intValue = 6;
                if (var4_3 == null) ** GOTO lbl34
                v1 = ((SpeedMode)v2.enumSetting.getValue()).equals((Object)SpeedMode.ON_GROUND);
            }
            if (v1) {
                v2 = var1_1;
                var1_1.intValue_1 = 2;
            } else {
                v2 = var1_1;
lbl34:
                // 2 sources

                v3 = var1_1;
                v3.intValue_1 = 3 & 5;
                v3.boolValue_1 = 5 >> 3;
            }
            v2.doubleValue = 0.0;
            var1_1.doubleValue_1 = var1_1.getDouble_34();
        }
    }

    @Override
    public void onDisable() {
        block2: {
            Object object;
            block1: {
                long l = longValue ^ 0x745DAE1A9066L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                this.floatValue = 1.0f;
                boolValue = 3 ^ 3;
                Minecraft class_3102 = Globals.Minecraft;
                object = class_3102.player;
                if (settingArray == null) break block1;
                if (object == null) break block2;
                object = this.booleanSetting_2.getValue();
            }
            if (((Boolean)object).booleanValue()) {
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                boolean bl = 3 >> 2;
                LocalPlayer class_7462 = MonsterRoomFeature.player;
                ((LivingEntity)class_7462).method_5728(bl);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventMove(EventMove var1_1) {
        block98: {
            block99: {
                block94: {
                    block95: {
                        block97: {
                            block96: {
                                block92: {
                                    block93: {
                                        block90: {
                                            block91: {
                                                block89: {
                                                    block88: {
                                                        var2_2 = Vec3Util.longValue ^ 53163745642827L;
                                                        var5_3 = this;
                                                        this = PlayerUtils.getInput();
                                                        var4_4 = ElytraFly.getSettingArray_18();
                                                        v0 = MathUtilsUtil2.mathUtilsUtil2.boolValue;
                                                        if (var4_4 != null) {
                                                            if (v0 != 0) {
                                                                return;
                                                            }
                                                            v0 = Vec3Util.boolValue;
                                                        }
                                                        if (var4_4 == null) break block88;
                                                        if (v0 != 0) break block89;
                                                        cfr_temp_0 = PlayerUtils.getFallDistance() - 4.0f;
                                                        v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                    }
                                                    if (var4_4 == null) break block90;
                                                    if (v0 < 0) break block91;
                                                }
                                                return;
                                            }
                                            var12_5 = Globals.Minecraft;
                                            var15_6 = var12_5.player;
                                            v0 = (int)((LivingEntity)var15_6).method_6128();
                                        }
                                        if (var4_4 != null) {
                                            if (v0 != 0) {
                                                return;
                                            }
                                            v0 = (int)EntityUtil4.entityUtil4.isToggled();
                                        }
                                        if (var4_4 == null) break block92;
                                        if (v0 == 0) break block93;
                                        v0 = (int)((Boolean)EntityUtil4.entityUtil4.booleanSetting_2.getValue()).booleanValue();
                                        if (var4_4 == null) break block92;
                                        if (v0 != 0) {
                                            v0 = (int)EntityUtil4.entityUtil4.boolValue;
                                            if (var4_4 != null) {
                                                if (v0 != 0) {
                                                    return;
                                                } else {
                                                    ** GOTO lbl39
                                                }
                                            } else {
                                                ** GOTO lbl38
                                            }
                                        }
                                        break block93;
lbl38:
                                        // 2 sources

                                        break block92;
                                    }
                                    v0 = (int)((Boolean)var5_3.booleanSetting_3.getValue()).booleanValue();
                                }
                                if (var4_4 == null) break block94;
                                if (v0 != 0) break block95;
                                var18_7 = Globals.Minecraft;
                                var21_8 = var18_7.player;
                                v0 = (int)((Entity)var21_8).method_5799();
                                if (var4_4 == null) break block96;
                                if (v0 != 0) break block97;
                                var24_9 = Globals.Minecraft;
                                var27_10 = var24_9.player;
                                v0 = (int)((Entity)var27_10).method_5771();
                            }
                            if (var4_4 == null) break block94;
                            if (v0 == 0) break block95;
                        }
                        return;
                    }
                    v0 = var5_3.intValue;
                }
                if (var4_4 != null) {
                    if (v0 > 0) {
                        var5_3.intValue -= 3 >> 1;
                    }
                    v0 = (int)((Boolean)var5_3.booleanSetting_2.getValue()).booleanValue();
                }
                if (var4_4 == null) break block98;
                if (v0 == 0) break block99;
                var30_11 = Globals.Minecraft;
                v0 = (int)((IMixinLocalPlayer)var30_11.player).invokeCanStartSprinting();
                if (var4_4 == null) break block98;
                if (v0 != 0) {
                    var33_12 = Globals.Minecraft;
                    var37_13 = 4 ^ 5;
                    var36_14 = var33_12.player;
                    ((LivingEntity)var36_14).method_5728(var37_13);
                }
            }
            v0 = ((SpeedMode)var5_3.enumSetting.getValue()).ordinal();
        }
        switch (v0) {
            case 0: {
                v1 = var6_15 = var1_1.getMotion();
                v1.x;
                var8_17 = v1.y;
                v1.z;
                v2 = ((Boolean)var5_3.booleanSetting_1.getValue()).booleanValue();
                if (var4_4 == null) ** GOTO lbl106
                if (v2 == 0) ** GOTO lbl96
                v2 = (int)((Boolean)var5_3.booleanSetting_4.getValue()).booleanValue();
                if (var4_4 == null) ** GOTO lbl106
                if (v2 == 0) {
                    var5_3.floatValue = 1.08f;
                }
lbl96:
                // 4 sources

                var40_18 = Globals.Minecraft;
                var43_19 = var40_18.player;
                var46_20 = Globals.Minecraft;
                var49_21 = var46_20.player;
                cfr_temp_1 = MathUtils.round(((Entity)var43_19).method_23318() - (double)((int)((Entity)var49_21).method_23318()), 3) - MathUtils.round(0.138, 3);
                v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
lbl106:
                // 3 sources

                if (var4_4 != null) {
                    if (v2 == 0) {
                        var52_22 = Globals.Minecraft;
                        var55_23 = Globals.Minecraft;
                        var58_24 = var55_23.player;
                        var61_25 = Globals.Minecraft;
                        var64_26 = var61_25.player;
                        var67_27 = Globals.Minecraft;
                        var70_28 = var67_27.player;
                        var78_29 = ((Entity)var70_28).method_18798().z;
                        var76_30 = ((Entity)var64_26).method_18798().y - 1.0;
                        var74_31 = ((Entity)var58_24).method_18798().x;
                        var73_32 = var52_22.player;
                        ((Entity)var73_32).method_18800(var74_31, var76_30, var78_29);
                        var8_17 -= 0.0931;
                    }
                    v2 = var5_3.intValue_1;
                }
                v3 = 2;
                if (var4_4 == null) ** GOTO lbl191
                if (v2 != v3) ** GOTO lbl186
                v2 = (int)this.hasHorizontalInput();
                if (var4_4 == null) ** GOTO lbl187
                if (v2 == 0) ** GOTO lbl186
                var82_33 = Globals.Minecraft;
                var85_34 = var82_33.player;
                v2 = (int)((Entity)var85_34).verticalCollision;
                if (var4_4 == null) ** GOTO lbl187
                if (v2 == 0) ** GOTO lbl186
                var88_35 = Globals.Minecraft;
                var91_36 = var88_35.player;
                v4 = ((Entity)var91_36).method_5799();
                if (var4_4 == null) ** GOTO lbl145
                if (v4) ** GOTO lbl158
                var94_37 = Globals.Minecraft;
                v5 = var94_37.player;
                if (var4_4 == null) ** GOTO lbl148
                var97_38 = v5;
                v4 = ((Entity)var97_38).method_5771();
lbl145:
                // 2 sources

                if (v4) ** GOTO lbl158
                var100_39 = Globals.Minecraft;
                v5 = var100_39.player;
lbl148:
                // 2 sources

                var103_40 = Globals.Minecraft;
                var106_41 = var103_40.player;
                var109_42 = Globals.Minecraft;
                var112_43 = var109_42.player;
                var120_44 = ((Entity)var112_43).method_18798().z;
                var118_45 = 0.39936;
                var116_46 = ((Entity)var106_41).method_18798().x;
                var115_47 = v5;
                ((Entity)var115_47).method_18800(var116_46, var118_45, var120_44);
                var8_17 = 0.4;
lbl158:
                // 3 sources

                v6 = var5_3.boolValue_1;
                if (var4_4 != null) {
                    v6 = v6 == 0 ? 4 ^ 5 : 0;
                }
                var5_3.boolValue_1 = v6;
                v7 = (Boolean)var5_3.booleanSetting_4.getValue();
                if (var4_4 == null) ** GOTO lbl168
                if (!v7) ** GOTO lbl174
                v8 = var5_3;
                if (var4_4 == null) ** GOTO lbl172
                v7 = v8.boolValue_1;
lbl168:
                // 2 sources

                v8 = var5_3;
                if (!v7) ** GOTO lbl173
                v8.floatValue = 1.08f;
                v8 = var5_3;
lbl172:
                // 2 sources

                if (var4_4 != null) ** GOTO lbl175
lbl173:
                // 2 sources

                v8.floatValue = 1.0f;
lbl174:
                // 2 sources

                v8 = var5_3;
lbl175:
                // 2 sources

                v9 = v8.doubleValue_1;
                v10 = (Boolean)var5_3.booleanSetting_4.getValue();
                if (var4_4 == null) ** GOTO lbl182
                if (v10) {
                    v11 = var5_3.boolValue_1 ? 1.9 : 1.85;
                } else {
                    v10 = var5_3.boolValue_1;
lbl182:
                    // 2 sources

                    v11 = v10 != false ? 1.55 : 1.395;
                }
                v8.doubleValue_1 = v9 * v11;
                v12 = var5_3;
                ** GOTO lbl228
lbl186:
                // 3 sources

                v2 = var5_3.intValue_1;
lbl187:
                // 3 sources

                if (var4_4 == null) ** GOTO lbl217
                v3 = 3;
lbl191:
                // 2 sources

                if (v2 != v3) ** GOTO lbl207
                var10_48 = 0.66 * (var5_3.doubleValue - var5_3.getDouble_34());
                v13 = var5_3;
                v14 = v13;
                v13.doubleValue_1 = v13.doubleValue - var10_48;
                if (var4_4 == null) ** GOTO lbl199
                if (!((Boolean)v14.booleanSetting_1.getValue()).booleanValue()) ** GOTO lbl227
                v14 = var5_3;
lbl199:
                // 2 sources

                v15 = v14.boolValue_1;
                if (var4_4 == null) ** GOTO lbl205
                if (v15) {
                    v16 = ((Boolean)var5_3.booleanSetting_4.getValue()).booleanValue() ? 1.08f : 1.125f;
                } else {
                    v15 = (Boolean)var5_3.booleanSetting_4.getValue();
lbl205:
                    // 2 sources

                    v16 = v14.floatValue = v15 != false ? 1.05f : 1.0088f;
                }
                if (var4_4 != null) ** GOTO lbl227
lbl207:
                // 2 sources

                var193_50 = Globals.Minecraft;
                var124_51 = Globals.Minecraft;
                var127_52 = Globals.Minecraft;
                var130_53 = var127_52.player;
                var133_54 = Globals.Minecraft;
                var136_55 = var133_54.player;
                var198_56 = ((Entity)var130_53).method_5829().method_1012(0.0, ((Entity)var136_55).method_18798().y, 0.0);
                var197_57 = var124_51.player;
                var196_58 = var193_50.level;
                v2 = (int)((CollisionGetter)var196_58).method_20812((Entity)var197_57, var198_56).iterator().hasNext();
lbl217:
                // 2 sources

                if (var4_4 == null) ** GOTO lbl222
                if (v2 != 0) ** GOTO lbl225
                var139_59 = Globals.Minecraft;
                var142_60 = var139_59.player;
                v2 = (int)((Entity)var142_60).verticalCollision;
lbl222:
                // 2 sources

                if (v2 == 0) ** GOTO lbl226
lbl225:
                // 2 sources

                var5_3.intValue_1 = 4 ^ 5;
lbl226:
                // 2 sources

                var5_3.doubleValue_1 = var5_3.doubleValue - var5_3.doubleValue / 159.0;
lbl227:
                // 3 sources

                v12 = var5_3;
lbl228:
                // 2 sources

                v17 = Math.max(var5_3.doubleValue_1, var5_3.getDouble_34());
                v18 = (Boolean)var5_3.booleanSetting_4.getValue();
                if (var4_4 == null) ** GOTO lbl233
                if (v18) {
                    v18 = var5_3.boolValue_1;
lbl233:
                    // 2 sources

                    v19 = v18 ? 0.983 : 0.975;
                } else {
                    v19 = 1.0;
                }
                v12.doubleValue_1 = v17 * v19;
                var145_61 = Globals.Minecraft;
                var148_62 = var145_61.player;
                var10_49 = PlayerUtils.getDirectionalSpeed(((Entity)var148_62).method_36454(), var5_3.doubleValue_1);
                var1_1.setMotion(new Vec3(var10_49[3 >> 2], var8_17, var10_49[2 ^ 3]));
                var5_3.intValue_1 += 3 >> 1;
                return;
            }
            case 1: {
                var151_63 = Globals.Minecraft;
                var154_64 = var151_63.player;
                v20 = ((Entity)var154_64).horizontalCollision;
                if (var4_4 == null) ** GOTO lbl258
                if (v20 != 0) ** GOTO lbl329
                v20 = this.hasHorizontalInput();
lbl258:
                // 2 sources

                if (var4_4 == null) ** GOTO lbl261
                if (v20 == 0) ** GOTO lbl329
                v20 = ((Boolean)var5_3.booleanSetting.getValue()).booleanValue();
lbl261:
                // 2 sources

                if (var4_4 == null) ** GOTO lbl272
                if (v20 == 0) ** GOTO lbl269
                v21 = var5_3;
                if (var4_4 == null) ** GOTO lbl330
                var157_65 = Globals.Minecraft;
                var160_67 = v21;
                var161_66 = var157_65.player;
                if (!var160_67.calcBool_95(var161_66)) ** GOTO lbl329
lbl269:
                // 2 sources

                var164_68 = Globals.Minecraft;
                var167_69 = var164_68.player;
                v20 = (int)((Entity)var167_69).method_24828();
lbl272:
                // 2 sources

                if (var4_4 == null) ** GOTO lbl275
                if (v20 == 0) ** GOTO lbl323
                v20 = var5_3.intValue_1;
lbl275:
                // 2 sources

                v22 = 2;
                if (var4_4 == null) ** GOTO lbl304
                if (v20 != v22) ** GOTO lbl299
                v23 = var5_3;
                v24 = v23;
                v25 = v23;
                if (var4_4 == null) ** GOTO lbl292
                v24.floatValue = 1.0f;
                v26 = var5_3;
                if (v25.intValue <= 0) ** GOTO lbl290
                v26.doubleValue_1 = var5_3.getDouble_34();
                v26 = var5_3;
                if (var4_4 != null) ** GOTO lbl296
lbl290:
                // 2 sources

                v24 = v26;
                v25 = v26;
lbl292:
                // 2 sources

                v25.doubleValue_1 = v24.doubleValue_1 * 2.149;
                v26 = var5_3;
lbl296:
                // 2 sources

                v26.intValue_1 = 3;
                v27 = var5_3;
                ** GOTO lbl325
lbl299:
                // 1 sources

                v20 = var5_3.intValue_1;
                if (var4_4 == null) ** GOTO lbl308
                v22 = 3;
lbl304:
                // 2 sources

                if (v20 != v22) ** GOTO lbl324
                v28 = var5_3;
                if (var4_4 == null) ** GOTO lbl312
                v20 = (int)((Boolean)v28.booleanSetting_1.getValue()).booleanValue();
lbl308:
                // 2 sources

                v28 = var5_3;
                if (v20 == 0) ** GOTO lbl313
                v28.floatValue = Math.max(1.0f + new Random().nextFloat(), 1.2f);
                v28 = var5_3;
lbl312:
                // 2 sources

                if (var4_4 != null) ** GOTO lbl317
lbl313:
                // 2 sources

                v28.floatValue = 1.0f;
                v28 = var5_3;
lbl317:
                // 2 sources

                v28.intValue_1 = 2;
                var6_16 = 0.66 * (var5_3.doubleValue - var5_3.getDouble_34());
                v29 = var5_3;
                v27 = v29;
                v29.doubleValue_1 = v29.doubleValue - var6_16;
                ** GOTO lbl325
lbl323:
                // 1 sources

                var5_3.floatValue = 1.0f;
lbl324:
                // 2 sources

                v27 = var5_3;
lbl325:
                // 3 sources

                v27.doubleValue_1 = Math.max(var5_3.doubleValue_1, var5_3.getDouble_34());
                v30 = var5_3;
                v30.doPlayerInput(this, var1_1, v30.doubleValue_1);
                return;
lbl329:
                // 3 sources

                v21 = var5_3;
lbl330:
                // 2 sources

                v21.floatValue = 1.0f;
                return;
            }
            case 2: {
                v31 = this.hasHorizontalInput();
                if (var4_4 == null) ** GOTO lbl339
                if (v31 == 0) ** GOTO lbl387
                var170_70 = Globals.Minecraft;
                var173_71 = var170_70.player;
                v31 = ((Entity)var173_71).horizontalCollision;
lbl339:
                // 2 sources

                if (var4_4 != null) {
                    if (v31 != 0) break;
                    v31 = this.sneaking();
                }
                if (var4_4 != null) {
                    if (v31 != 0) break;
                    var176_72 = Globals.Minecraft;
                    var179_73 = var176_72.player;
                    v31 = ((Entity)var179_73).method_24828();
                }
                if (var4_4 == null) ** GOTO lbl354
                if (v31 == 0) ** GOTO lbl379
                var182_74 = Globals.Minecraft;
                var185_75 = var182_74.player;
                v31 = ((Entity)var185_75).tickCount % 2;
lbl354:
                // 2 sources

                v32 = v31;
                v33 = var5_3;
                if (var4_4 == null) ** GOTO lbl366
                if (v32 != 0) ** GOTO lbl364
                v33.floatValue = 1.0f;
                v34 = var5_3;
                var5_3.intValue_1 = 2;
                if (var4_4 != null) ** GOTO lbl376
lbl364:
                // 2 sources

                v32 = ((Boolean)v34.booleanSetting_1.getValue()).booleanValue();
                v33 = var5_3;
lbl366:
                // 2 sources

                if (v32 == 0) ** GOTO lbl370
                v33.floatValue = 1.2f;
                v33 = var5_3;
                if (var4_4 != null) ** GOTO lbl374
lbl370:
                // 2 sources

                v33.floatValue = 1.0f;
                v33 = var5_3;
lbl374:
                // 2 sources

                v33.intValue_1 = 3;
                v34 = var5_3;
lbl376:
                // 2 sources

                v34.doubleValue_1 = var5_3.getDouble_34();
                v35 = var5_3;
                ** GOTO lbl383
lbl379:
                // 1 sources

                v35 = var5_3;
                var5_3.intValue_1 = 2 & 5;
lbl383:
                // 2 sources

                v35.doubleValue_1 = Math.max(var5_3.doubleValue_1, var5_3.getDouble_34());
                v36 = var5_3;
                v36.doPlayerInput(this, var1_1, v36.doubleValue_1);
                return;
lbl387:
                // 1 sources

                var1_1.setMotion(new Vec3(0.0, var1_1.getMotion().method_10214(), 0.0));
                return;
            }
            case 3: {
                var5_3.doPlayerInput(this, var1_1, ((Float)var5_3.numberSetting.getValue()).floatValue() / 5.0f);
                var188_76 = Globals.Minecraft;
                var192_77 = var1_1.getMotion();
                var191_78 = var188_76.player;
                ((Entity)var191_78).method_18799(var192_77);
            }
        }
    }

    public Vec3Util() {
        long l = longValue ^ 0x1FD01A36BDB8L;
        long cfr_ignored_0 = 0x3D6B0BEAE721B9DBL ^ l;
        long cfr_ignored_1 = 0x37383FA51216C4DBL ^ l;
        super("Speed", "Speeds up the player", ModuleCategory.MOVEMENT);
        Vec3Util vec3Util = this;
        long cfr_ignored_2 = 0x617B60FA6C6FD1F1L ^ l;
        this.enumSetting = new EnumSetting<SpeedMode>("Mode", SpeedMode.STRAFE);
        Vec3Util vec3Util2 = this;
        long cfr_ignored_3 = 0x78326E7508554C89L ^ l;
        vec3Util.booleanSetting_4 = new BooleanSetting("Strict", (3 ^ 3) != 0).setVisibility(() -> {
            long l = longValue ^ 0x541282AE791DL;
            return ((SpeedMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)SpeedMode.STRAFE);
        });
        Vec3Util vec3Util3 = this;
        long cfr_ignored_4 = 0x52A49A50B033C2CCL ^ l;
        this.booleanSetting = new BooleanSetting("OnGroundStrict", (3 & 4) != 0).setVisibility(() -> {
            long l = longValue ^ 0x1AA853FD06FEL;
            return ((SpeedMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)SpeedMode.ON_GROUND);
        });
        Vec3Util vec3Util4 = this;
        long cfr_ignored_5 = 0x65DC6E597CC4C26L ^ l;
        this.numberSetting = new NumberSetting<Float>("Speed", Float.valueOf(5.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).setVisibility(() -> {
            long l = longValue ^ 0x4D61EA2EFD65L;
            return ((SpeedMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)SpeedMode.VANILLA);
        });
        Vec3Util vec3Util5 = this;
        long cfr_ignored_6 = 0x60712EE6569DF35AL ^ l;
        this.booleanSetting_1 = new BooleanSetting("Timer", (2 ^ 3) != 0).setVisibility(() -> {
            long l = longValue ^ 0x6DBD06677DF9L;
            Setting[] settingArray = ElytraFly.getSettingArray_18();
            boolean bl = ((SpeedMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)SpeedMode.VANILLA);
            if (settingArray == null) return bl;
            if (bl) return false;
            bl = ((SpeedMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)SpeedMode.ENTITY);
            if (settingArray == null) return bl;
            if (bl) return false;
            return 5 >> 2;
        });
        Vec3Util vec3Util6 = this;
        long cfr_ignored_7 = 0x21845AC17111C226L ^ l;
        vec3Util6.booleanSetting_2 = new BooleanSetting("AutoSprint", (3 & 4) != 0);
        Vec3Util vec3Util7 = this;
        long cfr_ignored_8 = 0x2F50EC6E76604274L ^ l;
        vec3Util6.booleanSetting_3 = new BooleanSetting("Water", 3 >> 2).setVisibility(() -> {
            long l = longValue ^ 0x7694ECBEE9A9L;
            Setting[] settingArray = ElytraFly.getSettingArray_18();
            boolean bl = ((SpeedMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)SpeedMode.ENTITY);
            if (settingArray != null) {
                if (!bl) {
                    return (3 & 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        long cfr_ignored_9 = 0x16411450266F2AA1L ^ l;
        Vec3Util vec3Util8 = this;
        Vec3Util vec3Util9 = this;
        vec3Util9.intValue = 3 & 4;
        vec3Util9.boolValue_1 = 3 & 4;
        vec3Util8.floatValue = 1.0f;
        Vec3Util.vec3Util = vec3Util8;
        Setting[] settingArray = new Setting[7];
        settingArray[3 & 4] = this.enumSetting;
        settingArray[3 & 5] = this.booleanSetting_4;
        settingArray[2] = this.booleanSetting;
        settingArray[3] = this.numberSetting;
        settingArray[4] = this.booleanSetting_1;
        settingArray[5] = this.booleanSetting_2;
        long cfr_ignored_10 = 0x453210813520174CL ^ l;
        settingArray[6] = this.booleanSetting_3;
        vec3Util8.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        Vec3Util.longValue = VectorUtil.calcUtil3_2(-4387560180685759364L, 8025184369498107297L, MethodHandles.lookup().lookupClass()).calcLong_10(177492705368315L);
                        var20 = Vec3Util.longValue ^ 124804114584852L;
                        Vec3Util.listOfObject = new Object[173];
                        Vec3Util.listOfString_2 = new String[173];
                        Vec3Util.doVoid_720();
                        Vec3Util.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[9];
                        var16_4 = 0;
                        var15_5 = "S\u00f4d&\u00ee\u001f\u00e4a5\u0085\u00bd\u00f7\u00ea\u0088\u008d\u00ac\u0010\u001d\u00ce\u00ba\u00dc\u008a\u00c2a\u00ede\u00a5\u00e4\u00b8\u00b2V\u00e0\u0006\u0010)\u00ab\u0014*m\u00cey#\u0005\u00f1\u00aaa\u0096\u00f6?\u00ca\u0010\u00e1F\u000b\u00e2\u00137N\u0010qP\u00f7\u0098f\u00e2Mz\u0018\u00af\u00c1\u00a5L\u00b5M\u009a\n\r\u00cf_\u00b8\u00bbQ\u00eb\u0099S\u00c0\u00d5e\u00ecs\r](T4A+s\u00cck\u0001\u0005`\u00de\u00d9L%eZ\u00f0\u0083\u0093\fQ\u00b2\u0013\u009b\u00d3\u0092\u00a3\u0004\u00b56<\u00022\u00c8\u0081\u0095O\u00c5\u009b\u00cc\u0018\u0089\u00f7\u001f)E\u00bb\u0080\u00c2O<d\u0002\u001b1\u00de;\u00f6\u00be\u001e\u0018\u00eb\u00ecq\u00c9";
                        var17_6 = "S\u00f4d&\u00ee\u001f\u00e4a5\u0085\u00bd\u00f7\u00ea\u0088\u008d\u00ac\u0010\u001d\u00ce\u00ba\u00dc\u008a\u00c2a\u00ede\u00a5\u00e4\u00b8\u00b2V\u00e0\u0006\u0010)\u00ab\u0014*m\u00cey#\u0005\u00f1\u00aaa\u0096\u00f6?\u00ca\u0010\u00e1F\u000b\u00e2\u00137N\u0010qP\u00f7\u0098f\u00e2Mz\u0018\u00af\u00c1\u00a5L\u00b5M\u009a\n\r\u00cf_\u00b8\u00bbQ\u00eb\u0099S\u00c0\u00d5e\u00ecs\r](T4A+s\u00cck\u0001\u0005`\u00de\u00d9L%eZ\u00f0\u0083\u0093\fQ\u00b2\u0013\u009b\u00d3\u0092\u00a3\u0004\u00b56<\u00022\u00c8\u0081\u0095O\u00c5\u009b\u00cc\u0018\u0089\u00f7\u001f)E\u00bb\u0080\u00c2O<d\u0002\u001b1\u00de;\u00f6\u00be\u001e\u0018\u00eb\u00ecq\u00c9".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Vec3Util.calcString_654(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00c0\u0016+e\u00a7\u008e\u00b9\u00856P8a.\u0082e\u00b2\u0010\u00ec\u00b6\u001b<\u00f3\u0085\u0081\u001bv{\u00bf\u00dfd\u00c5I\u0099";
                            var17_6 = "\u00c0\u0016+e\u00a7\u008e\u00b9\u00856P8a.\u0082e\u00b2\u0010\u00ec\u00b6\u001b<\u00f3\u0085\u0081\u001bv{\u00bf\u00dfd\u00c5I\u0099".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Vec3Util.calcString_654(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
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
                Vec3Util.listOfString = var18_3;
                Vec3Util.listOfString_1 = new String[9];
                Vec3Util.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = ">.\b\u00b7\u00cd\u00e4s\u00d3\u00b6\u008c\u00fc1\u00e9$\u00e5\u00a6]\u0094\u0080\u00bd\u00c5v\u00bfY";
                var5_15 = ">.\b\u00b7\u00cd\u00e4s\u00d3\u00b6\u008c\u00fc1\u00e9$\u00e5\u00a6]\u0094\u0080\u00bd\u00c5v\u00bfY".length();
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
        Vec3Util.listOfLong = var6_12;
        Vec3Util.listOfInteger = new Integer[3];
        Vec3Util.boolValue = 3 ^ 3;
        Vec3Util.listOfString[3] = "[\u00b6i+~C+\u0089";
        Vec3Util.listOfString_2[7] = "java/lang/Integer";
        Vec3Util.listOfString_2[11] = "java/lang/Boolean";
        Vec3Util.listOfString_2[13] = "java/lang/Double";
        Vec3Util.listOfString_2[17] = "java/lang/Float";
        Vec3Util.listOfString_2[18] = "java/lang/Void";
    }

    @Subscribe
    private void setEventTimerSpeed(EventTimerSpeed object) {
        block0: {
            long l = longValue ^ 0x55343B68DAFCL;
            Vec3Util vec3Util = object2;
            Object object2 = object;
            object = vec3Util;
            if (!((Boolean)((Vec3Util)object).booleanSetting_1.getValue()).booleanValue()) break block0;
            ((EventTimerSpeed)object2).setSpeed(((Vec3Util)object).floatValue);
        }
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x5BF150399547L;
        Vec3Util vec3Util = this;
        this.intValue_1 = 2;
        boolValue = 3 & 4;
        vec3Util.doubleValue = 0.0;
        vec3Util.doubleValue_1 = this.getDouble_34();
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x53E1BBD07654L;
        return this.enumSetting.getDisplayValue();
    }

    private boolean calcBool_95(LocalPlayer object) {
        long l = longValue ^ 0xDB0787D0A85L;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        Vec3Util vec3Util = vec3Util2;
        Vec3Util vec3Util2 = object;
        object = vec3Util;
        Vec3Util vec3Util3 = vec3Util2;
        if (settingArray != null) {
            if (vec3Util3 == null) {
                return 5 >> 3;
            }
            vec3Util3 = vec3Util2;
        }
        Vec3Util vec3Util4 = vec3Util3;
        vec3Util2 = ((Entity)vec3Util4).method_24515().method_10086(2);
        Minecraft class_3102 = Globals.Minecraft;
        Vec3Util vec3Util5 = vec3Util2;
        ClientLevel NarrationElementOutput = class_3102.level;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        Direction class_23502 = Direction.DOWN;
        Vec3Util vec3Util6 = vec3Util2;
        ClientLevel NarrationSupplier = MonsterRoomFeature.level;
        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320((BlockPos)vec3Util5);
        return ((BlockBehaviour.class_4971)class_26802).method_26206((BlockGetter)NarrationSupplier, (BlockPos)vec3Util6, class_23502);
    }

    private static IdentifierException calcclass_151_333(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_654(byte[] byArray) {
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

    private static String calcString_655(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xC1E;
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
            Vec3Util.listOfString_1[n2] = Vec3Util.calcString_654(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_864(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Vec3Util.calcString_655(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_977(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_865(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7196;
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
            Vec3Util.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_866(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Vec3Util.calcInt_865(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_978(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_867(long l, long l2) {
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
            case 0 -> 15;
            case 1 -> 20;
            case 2 -> 41;
            case 3 -> 28;
            case 4 -> 51;
            case 5 -> 45;
            case 6 -> 37;
            case 7 -> 8;
            case 8 -> 29;
            case 9 -> 26;
            case 10 -> 59;
            case 11 -> 33;
            case 12 -> 49;
            case 13 -> 56;
            case 14 -> 0;
            case 15 -> 12;
            case 16 -> 44;
            case 17 -> 34;
            case 18 -> 10;
            case 19 -> 36;
            case 20 -> 14;
            case 21 -> 24;
            case 22 -> 54;
            case 23 -> 63;
            case 24 -> 42;
            case 25 -> 18;
            case 26 -> 5;
            case 27 -> 53;
            case 28 -> 61;
            case 29 -> 47;
            case 30 -> 57;
            case 31 -> 46;
            case 32 -> 43;
            case 33 -> 6;
            case 34 -> 55;
            case 35 -> 35;
            case 36 -> 17;
            case 37 -> 60;
            case 38 -> 31;
            case 39 -> 3;
            case 40 -> 25;
            case 41 -> 16;
            case 42 -> 52;
            case 43 -> 30;
            case 44 -> 23;
            case 45 -> 39;
            case 46 -> 9;
            case 47 -> 22;
            case 48 -> 1;
            case 49 -> 27;
            case 50 -> 21;
            case 51 -> 58;
            case 52 -> 13;
            case 53 -> 7;
            case 54 -> 19;
            case 55 -> 4;
            case 56 -> 2;
            case 57 -> 62;
            case 58 -> 32;
            case 59 -> 40;
            case 60 -> 48;
            case 61 -> 50;
            case 62 -> 11;
            default -> 38;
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
        Vec3Util.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_720() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "NN&}aMNN1!mBT\u00051?mWSteg:";
        objectArray[1] = "a0\u0015B|\u0000a0\u0002\u001ep\u000f{{\u0002\u0000p\u001a|\nWT)Y";
        objectArray[2] = "G\u000b\bX\u0018:G\u000b\u001f\u0004\u00145]@\u001f\u001a\u0014 Z1MDL`";
        objectArray[3] = "v>\t/\u001b+j$\u000bs\u0001?z'@b\u00057|\"\u001a/\u00003i @\u029e";
        objectArray[4] = "=\u0010l%\u0002\u001d=\u0010{y\u000e\u0012'[{g\u000e\u0007 *)>^";
        objectArray[5] = "9f#7ty9f4kxv#-4uxc$\\f+ $";
        objectArray[6] = "cv`I Mcvw\u0015,By=w\u000b,W~L'V}";
        objectArray[7] = Integer.TYPE;
        Vec3Util.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = "nUSi \brOQ5:\u001cbL\u001a$>\u0014dI@i;\u0010qK\u001a\u0137";
        objectArray[9] = "?\u0002VI[b\u0016;JSY>\f/ZP\u0012/\u000b<\\\u0015O)\u0010:PU[b7+MOU\"\u0003u";
        objectArray[10] = "t\u0019|?z'h\u0003~c`3x\u00005rd;~\u0005o?i\"rE\\}g0z\u0007h";
        objectArray[11] = Boolean.TYPE;
        Vec3Util.listOfString_2[11] = "java/lang/Boolean";
        objectArray[12] = "-c5E:\u0000&l$\nY\r3j";
        objectArray[13] = Double.TYPE;
        Vec3Util.listOfString_2[13] = "java/lang/Double";
        objectArray[14] = "AG\u0014:\u0019\u0015]]\u0016f\u0003\u0001M^]w\u0007\tK[\u0007:\n\u0010G\u001b\u0016b\u000e\u000eZF]d\u0007\u0001WP\u0001:.\u0016K[\u0007Y\u0004\u0016K";
        objectArray[15] = "f7\u001d%n4f7\nyb;||\ngb.{\r[?0";
        objectArray[16] = "ny(\u0004~krc*Xd\u007fb`aI`wde;\u0004mnh%:^err% Hf{b\u007f<\u0004\\r`r*XEpq~;";
        objectArray[17] = Float.TYPE;
        Vec3Util.listOfString_2[17] = "java/lang/Float";
        objectArray[18] = Void.TYPE;
        Vec3Util.listOfString_2[18] = "java/lang/Void";
        objectArray[19] = "%\u0003\u000b1\u0005\u001a9\u0019\tm\u001f\u000e)\u001aB|\u0018\u001d/_\u001fz\u0003\u001b#\u001f\u000b1$\n>\u0005\u0005q\u0010";
        objectArray[20] = "+w8\u0005Z\u007f x)J;q+s-\u0010";
        objectArray[21] = "*sx\u007f\u0003s6iz#\u0019g&j12\u001do ok\u007f\u0010v,/z'\u0014h1r12\u001do ok\u007f4p ok\u0005\u0018k sL!\u0014c!";
        objectArray[22] = "\u001c\u001e\u00040e\"\u0017\u0011\u0015\u007f\t!\u0019\u0013\u00170%";
        objectArray[23] = "iG\\\u0015,\u0005u]^I6\u0011e^\u0015X1\u0002c\u001bH^*\u0004o[\\\u0015\u001c\u001fiY^Z0#cAOR0\u0017";
        objectArray[24] = "\ri>'JS\u0011s<{PG\u0001pwjWT\u00075*lLR\u000bu>'}H\u0017v\nlLR\u000bu>";
        objectArray[25] = "/HB\u0006hw$GSI\u0015o7@Z\u0000";
        objectArray[26] = "ElSm\u000f+YvQ1\u0015?Iu\u001a \u00117Op@m\u00143Zr\u001a\u0269";
        objectArray[27] = "(gh;\bU(g\u007fg\u0004Z2,\u007fy\u0004O5]*&]";
        objectArray[28] = "\u0012\u0017v\nWD\u000e\rtVMP\u001e\u000e?GJC\u0018KdPL]\u000eK\\EQY(\u0011xHV";
        objectArray[29] = "\r^=\u0001-.\u0011D?]7:\u0001GtL32\u0007B.\u000166\u0012@t\u0436";
        objectArray[30] = "+zx([9+zotW611ojW#6@=4\u000fg";
        objectArray[31] = "INj\u001bH~IN}GDqS\u0005}YDdTt,\u0006\u001d";
        objectArray[32] = "fcg %+mlvoB3ipp#g\"";
        objectArray[33] = ";3Rz#\\%;H5_H?6Kv";
        objectArray[34] = "tG\u001f2\u000e@\u007fH\u000e}f@qG\u001d";
        objectArray[35] = "'D\u0000w@\n9L\u001a8'\u000b(W\u0017b\u0001\r";
        objectArray[36] = "R+>B`\bN1<\u001ez\u001c^2w\u000f~\u0014X7-Bs\rTw,\u0018{\u0011Nw\t\u0000s\u0004X+\f\u0018{\u0011N";
        objectArray[37] = "M_";
        objectArray[38] = "\t\u001ejm\u000ez\u0015\u0004h1\u0014n\u0005\u0007# \u0013}\u0003B~&\b{\u000f\u0002jm2z\u000b\u000eh1/j\u0012\u0018d-\u001b";
        objectArray[39] = "\u001a{pnM{\u0006ar2Wo\u0016b9#Sg\u0010gcnVc\u0005e9\u04f5";
        objectArray[40] = "x[K3\u0004IdAIo\u001e]tB\u0002~\u001aUrGX3\u0017L~\u0007Jx\u0017Hb[I3\u001bSs\\@xXhxNKq\u0013]uEIP\u0019XbEI";
        objectArray[41] = "\n~>tW\u0017\u0016d<(M\u0003\u0006gw9I\u000b\u0000b-tD\u0012\f\"89F\u0007\u0016\u007f6(VL\u0000b-3Q\u001bKE\u00143]\u000b\u000b@69D\u000e5`8#@\u0010";
        objectArray[42] = "Lv]x9uLvJ$5zV=J:5oQL\u001bnf$";
        objectArray[43] = ".G\u0010;\u0019Y2]\u0012g\u0003M\"^Yv\u0007E$[\u0003;\n\\(\u001b\u0012c\u000eB5FY{\u000eX6Z\u0005~Ei7P\u0019a;M\"^\u0012a";
        objectArray[44] = "\u000f\u000b\u0017n`\u001b\u000f\u000b\u00002l\u0014\u0015@\u0000,l\u0001\u00121Qu4D";
        objectArray[45] = "#`}PQ1?z\u007f\fK%/y4\u001dO-)|nPB4%<{\u001d@!?au\fPj<sy\u0015F0b[W\u0017[-\"A\u007f\fU!>pu\u000bM \u0001}l\u001bs(-k\u007f\fs%/y\u007f\n";
        objectArray[46] = "\u001bB\u0017\u0015A8\u0005J\rZ#$\u0002W";
        objectArray[47] = "\u007f=A6\u0006.\u007f=Vj\n!evVt\n4b\u0007\u0006-Xu";
        objectArray[48] = "4C-\u001atZ*K7U<Z0A/\u00125Apr)\u001e>F=C/\u001e";
        objectArray[49] = "\u001e\u000b";
        objectArray[50] = ",L\u0005c(\u007f0V\u0007?2k UL.6c&P\u0016c;z*\u0010\u0004(;~6L\u0007c7e'K\u000e(tG,Z\u0017!?I\"J\u0007*5x:";
        objectArray[51] = "!70PV@=-2\fLT-.y\u001dH\\++#PEE'k\"\nMY=k\u001e\u0010T@:\u0007\"\u0017HQ+7";
        objectArray[52] = "sf\u001f/\u000fkmn\u0005`Gkwd\u001d'Np7E\u0006!M{xi:;Qnun\f<";
        objectArray[53] = "<Y{2Er Cyn_f0@2\u007f[n6Eh2Vw:\u0005zyVs&Yy2Zh7^py\u0019J<OipR";
        objectArray[54] = "\u0014\u0015A\u007f\u000b\u0001=,]e\t]'8MfBL +K#\u001fJ;-Gc\u000b\u0001\u001c<Zy\u0005A(b";
        objectArray[55] = "\u001b:-dG\f\u0007 /8]\u0018\u0017#d)Y\u0010\u0011&>dT\t\u001df?>\\\u0015\u0007f%(_\u001c\u0017<9df\u001a\u0006'&&W\u0018\u0006";
        objectArray[56] = "4\u0018HhD[4\u0018_4HT.S_*HA)\"\u000eu\u001a\n";
        objectArray[57] = "1D=h.11D*4\">+\u000f**\"+,~{p{h";
        objectArray[58] = "v\u0018Z%dwv\u0018MyhxlSMghmk\"\u001c8<.";
        objectArray[59] = "(?F4Ft(?QhJ{2tQvJn5\u0005\u0003#\u0019/";
        objectArray[60] = "UQ?3\u000bY\u001e\rk${\u0267oYn&CYV\\w7\u0006";
        objectArray[61] = "\u001bLr\u001dS`P\u0010&\n#\u0157!D2\u0001H2JNq\u0003#<G\u00148\u0004L<\u0018\u0016qa";
        objectArray[62] = "P`\u0006{+FZ#\u0004\u0010\u007f@Cx\u0001|M\u0017\u0003(\\ \u001a\u0012Y'\u0014uu\u0012\u0006%]\u0010";
        objectArray[63] = "!~\"d,l|xo{\u0011\f\u001cDZX\\W!~\"d,l|xo{";
        objectArray[64] = "T{gWl+\u0002qyN\u0003>]v\u007fDj2dx\u007fTnT\u0005w$[f;\u0005(&\u0012\u0003";
        objectArray[65] = "jm6~\u007fLj.c3\u0006Sa:i`Q\u0004;j4\f7Vk607j\u0006z&";
        objectArray[66] = "3q:9mkcv2&9\u0001o'v!2m]s2ye?\nw0#9ns/g %\u00013q:9mkcv2&9\u0001";
        objectArray[67] = "u5}{:Un'm3Z\u047f\u0016i`4(Kyi?6a";
        objectArray[68] = "V\u0013,eX?\u000b\u0015azeZ~5\\S!M7\u0012}&\u00179\fO{k\b";
        objectArray[69] = "d\\f\u001c\rqn\u001fdwYwwDa\u001bk'4\u001e6w\u0003|4Vc\u0018\u0003#6\u001f\u0006\u001cLewH;\u0012\u0007+;$";
        objectArray[70] = "J5k\u0014G\bQ,pS:\u0011F;{JV#\u0011\u007f+\u0014\u0000tH:`\u001c[EA>iD:\u0010[?c\\B\u0006\u0014? -_\u0019L:q\u0016V\u000eS\u007f\u001b";
        objectArray[71] = "\\\u0016$\u001du\u0003VU&v!\u0005O\u000e#\u001a\u0013R\bU~ODYX\u0005%K\u007f\u0004\b\u00145v";
        objectArray[72] = "a+n]8\u0011tj$VV\u001ap/|U:($i&\ff\u007f,8wSkDqhfCVNv8}\u000fm\u0013&)m2";
        objectArray[73] = "E\\\n|RxR\b\u0014;ni/R^$\u0013eR\u0006Z*^\u0018";
        objectArray[74] = "3Gs%\u0000QeMm<oP4Ir6(@]\u0012id\u001dK2\u00126fT.3Gs%\u0000QeMm<o";
        objectArray[75] = "[\u0017AQIK\u0004QT\u0010\u00116\u0007AA\u000bIZ5\u0016\u0003Q\u0016\bb\u0015\u0000\u0006\u0013H\u0018G\u0007\u0002OJb\u0015\u0006[V\u000e\bE\u0001SIZb\u0015\u0001[HR\u0018P\u0007\u0007\u0014]b\u0013[T\\S\r\u0013\u0004V\u00156";
        objectArray[76] = "]Y:\u001fT\u0004\u0000_w\u0000iXFUj\u000b\u0000[<\u00041\u000f\u0005PE\\f\f\u0019?";
        objectArray[77] = "/j|\u0014\u0001\u001c%)~\u007fU\u001a<r{\u0013gNp\"$G0F+y}B\u000b\u001b{hm\u007f\u0001\u001c+s!D\\L:c\u001cN[\u001c!/'\u0013\u000b\r1\u0012w\u000fO\u000b,/yD\u0001G@";
        objectArray[78] = "~F\"=p\u001a;O# \r_jX\u001e.vEmE$.qU\u0007\u001dxvn\u001fy\u0018/-vH\u0007]\"-\u007fY9\u0018+,b$";
        objectArray[79] = "t\u001fj\u0011\tE~\\hz]Cg\u0007m\u0016o\u0010#Z;z\u0001\u001fj\u001dp\u0015\u0007NtW\nE^\u0011i\u0002eE\u0001\u0013 g";
        objectArray[80] = " Q\u001f4_\u0015}WR+bc\u0007mo\u001a3. Q\u001f4_\u0015}WR+";
        objectArray[81] = "OpM9#bX$S~\u001fbLnccecWrExvfds[yc\u0002\u001as\u001cvzm\u001a,\u001e?\u001f";
        objectArray[82] = "Z(;K\u00071Pk9 S7I0<La`\u000ekb\u001f6k^;:\u001d\r6\u000e** ";
        objectArray[83] = "$7+\u0006WYok\u007f\u0011'\u04c9\u001e;)\u001fZGco-\u0011\u0017";
        objectArray[84] = "\u0016\u007f?|#\u001a]#kkS\u0175,)lk2D\u0017t<z\"";
        objectArray[85] = "cR\u0007NK'jV\u000e\u0016*smS\u001c\u0018FA=\u001fEG*)f\u0010\u000e\u001aE)9\u0012G\u007f";
        objectArray[86] = "\u007f?Dllsu|F\u00073y}#HPc +w$66sqz\u001fkfba";
        objectArray[87] = "\u0001W9>A-\u0017\u00189}00\b[!!\\\u0002\\\u001fxz0d\u000eL {\u000b9^]0FT%\u001d_0>Bj\u001d\u001cA";
        objectArray[88] = "[(kBn?CueCQ.Vk\u0017G*9_~*x8%Fz[F 0_/6K!'\u000b\u0017";
        objectArray[89] = "hbhK[\n#><\\+\u01c1Rj9^\u0013\nko OV";
        objectArray[90] = "v~jr\u0015V=\">ee\u02dcLv;g]Vus\"v\u0018";
        objectArray[91] = "`[\u0002\u000fe\\iL\u001dJ\u000f\u0006y[\u001f\u001bs\u0000\u007f6\u0002\f\u007f\be\u000e\u0004\u000bq\n\u0005";
        objectArray[92] = "q\u001bk\u000e1E:G?\u0019AmKC5M3C$CjOz";
        objectArray[93] = "q^qCW\u0016.\u001dkMT.2\u000bc\u0013KR%\u001cW\u001fLR)\u0000c\t0\u0017q\u0003`\u001eJ\u001evZ3N0E8\u0019p\u001e\rKsW<r";
        objectArray[94] = "h6\u000eo>_bu\f\u0004jY{.\thX\r7q_5\u000f^=u\u001c}~^~ Q\u0004dDx2\u00029j\u000f6~n";
        objectArray[95] = "dZFAI7b]HC)oj_pCYs\u0003\u001bP\u0011[jl\u001b\u000f\u0013\u0012\u000f";
        objectArray[96] = "\b[F=\u001e2\b\u0018\u0013pg-\u0003\f\u0019#0zY\\EOV(\t\u0000@t\u000bx\u0018\u0010";
        objectArray[97] = "v\u000bnW\u00162bHmHv0cJCZ\u0012;BWvO\u001f9e[\rXL:sKp\fH4>6";
        objectArray[98] = "<Dvv>v6\u0007t\u001da|>XzJ2,c\r\u0016,dv2\u0001-q4g\"";
        objectArray[99] = "\tS^]cj\u0012JE\u001a\u001es\u0005]N\u0003rAX\u001a\u0014\\\u001e/S\u0011V\\t\u007fT\u0019I\b\u001e/S]\u0014\u0003cp\u0015HU[\u001e";
        objectArray[100] = "\b@\bL\u0012]C\u001c\\[bT2\u0016[[\u0003\u0003\tK\u000bJ\u0013>";
        objectArray[101] = "\"\u0017Y\u007f\u0003 ?\u001aZ9lo-\u000e\u001ak+\u007fD\u0001]c\u0011l9UYm\\\u0011\"\u0017Y\u007f\u0003 ?\u001aZ9l";
        objectArray[102] = "\n(e\u00129:At1\u0005I\u03e806?\f;$\u000es6\r&";
        objectArray[103] = "H8\u000e.y\u0011\u0003dZ9\t\u001breGi4C\b0W6krH.\ro8\b\u001d>R0\t";
        objectArray[104] = "[E);5ZQBq M\u0481!\u0013t{?^N\u0013+yv";
        objectArray[105] = "z_K\"~=$IW2F>#V;;|>7[Fox0z&Pj#&7[\u0004n-kJM\u00015;&7\u0019\u0005;v[";
        objectArray[106] = "8p\n)\u0000\r2wR2x\u01b7BcXm\u0007\u0014#i_5\u001c";
        objectArray[107] = "\u0014e0|\u0016\u001f\u0011 2;,@@cmd@r\u0010\"23,\u0018\u0017}alU@@~}\u0003";
        objectArray[108] = "9dKcSSe;P}#\u00a0\u0004?\u000bwO\u0007~6\f.\u001cW\u0004";
        objectArray[109] = "_7\u0012\"00Jt\u0000\u007fS(^\u0019\bp<-H)o 5vW \u0000 jt\u001eE";
        objectArray[110] = "A2n@+\u000fUqm_K\rTsLB3\u001fE\u000fgA%_\u0005op\u0015;\u00189";
        objectArray[111] = "/]\u001f\r.\r9\u0012\u001fN_\u0010&Q\u0007\u00123\"r\u0015^O_D F\u0006Hd\u0019pW\u0016un\u001e LZN3N1\\gD4\u001e*\u0010\\\u0019d\u000f:-\u0003\u0005'\r:U\u0015J'NK";
        objectArray[112] = "\u0002JFgWHI\u0016\u0012p'\u041f8G\u001bu\u001a\u0017XPOk]+Q\u0013F&CEI]A+'\u001aSF\u001f&\u001cG\u0003W\u000f\u001bL[GQ\u0012&B\u0010\t\u001d~";
        objectArray[113] = "6 xd_b6c-)&v1f#qJDe\"y/\u001a\u0013mq(w\u001b(0!9g&";
        objectArray[114] = "\u001c^x\u0019\"A\f\u0018)F\u0018\u0018\u0001Zt\u0019u2\u000eBH\u0006q\u0003\u001b\u007fk\u0000y\u001f\u001bEu\u0015\u0018F\u0001\u001ba\u001fwF^\u0019(z";
        objectArray[115] = "\u000fz@Q<j\u00059B:hl\u001cbGVZ8P=\u0011\n\rkZ9RC|k\u0019l\u001f:";
        objectArray[116] = "\"*$-yO(i&F-I12#*\u001f\u001eqo}{H\u001dvb<~\"Mqj#*H";
        objectArray[117] = "~X\u001e\tk*r\u0002\u001aJS\u001dK6*>\u001e\u001ePh\u0015K**4\u001a\u0019\u0011.i";
        objectArray[118] = "[xV]\u0002,\u0010$\u0002Jr\u00b4a.\u0005J\u0013rZsU[\u0003";
        objectArray[119] = "/\u0018.\u0018%\u0010%[,sq\u0016<\u0000)\u001fCEyZ~s+\u001d\u007f\u0012+\u001c+B}[N";
        objectArray[120] = "\"}$=?)(&$ Oy#a\u0001++k#\u001d3<2s/d-~swN";
        objectArray[121] = "\u0011\u0019]1C]L\u001f\u0010.~!6.#\u00199;65l\"\u001eW\u0002DW\u007f\u0018\u001a\u001d";
        objectArray[122] = "o(;-s\u0019nx;(L\u0010qf'KqQrx%2)\u0006qdJ";
        objectArray[123] = "\u001f*\u007f\u001e\u001aP\u00048n]\u007f\u000f\u000e*K\t\u0014\u0003\u000e*\u0013\u001d\u0006\u0011^1}\t\u0002\u0019\rV";
        objectArray[124] = "=VPLL)\"WE\u0018r;.Tj}C+(I\u0006F\u001e{9Y;\u0016\u0002??D\u0006\u0018Iqs(";
        objectArray[125] = " i>\"\u0003{fmq>cy}ok*4.\"20F\u0002el;r:\u0019|w|";
        objectArray[126] = "^\u0006\u0005\n\u001d\u0010R\n\u0001Oa\t[\u000b\u0004\u0019aBW\u001d\u0003HZ\u001f\u0007\f\u0013u\\I^\u001a\r\f\u0004\u001e]\u0006bD\n\u0018]KY\u0019Z\tMv";
        objectArray[127] = "\u001bsM'FVP/\u001906\u017a!.\u0012cJEBeN7]";
        objectArray[128] = "H\u001c;a8hPR<l\\}L^F; gFD\u00036f=S[r6%h\u001e\"h,#zM\u001ffgm6!";
        objectArray[129] = "\u001aD3?\u0000LQ\u0018g(p\u01b8 Lb*HL\u0019I{;\r";
        objectArray[130] = "3$\r5?X9g\u000f^k^ <\n2Y\reeW^7\u0002-&\u001711S3lmgt\u000e#fWb1\fd\\";
        objectArray[131] = "b\u0010\u0005[I_<\u0006\u0019KqB3\u000fu\u0018\u001aR3TNEJC#iDB\u001aXoR\u0019\u0012\u000bHR";
        objectArray[132] = "\u0015kbY7\u001d\u0002k3\u0013^\u0003\u001e%.e:\u0002\u001a)R@d\u0000\u000e(/\u0014`\u000eCU";
        objectArray[133] = "J~t+(}R0s&L|N<\tq0rD&L|v(Q9=|5}\u001c@";
        objectArray[134] = "<L\t\u000fgC<\u000f\\B\u001e\\7\u001bV\u0011I\u000bmK\b}/Y=\u0017\u000fFr\t,\u0007";
        objectArray[135] = "\u0006Sdv\u0019OCU8*\u00165Q\u000e9t\u0011b\u0006Vl+F5\u0006Sdv\u0019OCU8*\u0016";
        objectArray[136] = "$\u0004\u0018\u00188~q\u0002\b@Do~\u000b\u0006I\u0013<.^^%}0n\u001c\u0018J{apV";
        objectArray[137] = "\u0005t\u0016XF\u0011Xr[G{G\u001diNN\u0000*\bjZO\u001aS\u0016(\u001bK{\u0015\u0002+UO\u0014\u0015])\u001c*";
        objectArray[138] = "a:\u001bWWi*fO@'\u021f[bE\u0014Uo4b\u001a\u0016\u001c";
        objectArray[139] = "#*\u0007_\u0010k.*\u0011\u0011|{#.&W\u0011m\"R\u0016\u0015\u0019}3/B\u0011\u00170N9\rP\u0000ls7F\u001eL\u0000";
        objectArray[140] = "\u001f\u0012e\u0014c6\u0015Qg\u007f<<\u001d\u000ei(leIP\u0005Bh?\u001c\u0005|\u001a?<\u0000";
        objectArray[141] = "Y\\n9hb\u0007Jr)P\u007f\u0010_bKao\u0002D#p<?\u0013T\u001ez;o\b\u0018%'k~\u0018%";
        objectArray[142] = "\u001162guZ\u0005u1x\u0015X\u0004w\u001dboZ\u0002w0ds^\rP)nx[i::ht\nRgjyd7\u0018mhj-\u0006R6`\u007f\u0015";
        objectArray[143] = "e\u0018*l&}x\u0015)*I\"g\u0002}i\u0017%g\u0018y\u0015\"vf\u0018ihvrhU\u0014";
        objectArray[144] = "\u000f<\u001b8QPD`O/!\u04985f\u0019&M\\L>N%Q";
        objectArray[145] = "X+\u0004K\u0013{Rh\u0006 G}K3\u0003Lu-\bbU \u001dv\b!\u0001O\u001d)\nhd";
        objectArray[146] = "itx`S%~ f'o>e|\u007f>\u000e#l\u0011);P7f~)dR~\u0003";
        objectArray[147] = "\u0001&f3jB\u000bedX5H\u0003:j\u000ff\u0018Q`\u0006g=\u0016\u001c;igb\u0014U";
        objectArray[148] = "\">\u0004B8Ed:K^XG\u007f8QJ\u000f\u0010!o\t&7Q~>\u0004M=\u0012|";
        objectArray[149] = "\u000b\u001e[nQp\u001cJE)m`a\u0010\u000f6\u0010m\u001cD\u000b8]\u0010";
        objectArray[150] = ":)2;A\u001e7)s/,^H%x'HJ%(y0\u001cr(4x2\u0014\u001f%5of,";
        objectArray[151] = "]cEP\u0013h\u0003uY@+e\na5\u0013@e\f'\u000eN\u0010t\u001c\u001a\u0004I@oP!Y\u0019Q\u007fm";
        objectArray[152] = "\u0004|0\u0000W9Zj,\u0010o:]u@C\u00044U8{\u001eT%E\u0005q\u0019\u0004>\t>,I\u0015.44+\u0019\u000eb\u000fi{\b\u001e_";
        objectArray[153] = "Ug\u0005V\u000eU_$\u0007=ZSF\u007f\u0002Qh\u0002\u0007$\\\f?T\u0000$\u0017DNTCqZ=TNEc\t\u0000Z\u0005\u000b/e";
        objectArray[154] = "q6/#!r{u-Hutb.($G$!qvH/\u007f!<*'/ #uO";
        objectArray[155] = "J\u0010m%\t2K@m 6!Nay;J15\u0013z|D%Z\u0013%~\r@";
        objectArray[156] = "\u0002\u001630\ty\u001cW3>n#\u0010\u0013\"2\u0002\u0011FT}oUFL\u0004)4S}\u0011T8$nw\u0016\u0004#hU*F\u00153U";
        objectArray[157] = "M`I\u0012v\u0002HyXW\u0015@Ou~KnZHhDKiJ\"0\u0018\u0013v\u0000\\5OHnW\"fIC-X\u001bcPRh;";
        objectArray[158] = "F[*`\t>\r\u0007~wy\u021a|S{uA>EVbd\u0004";
        objectArray[159] = "5pHg\" s*Tae\u001b JRsj\u007f4'_r}+\f*Cs\u007f#a'Bd+\u001b";
        objectArray[160] = "O+(=(^[h+\"H\\Zj\u000782^\\j*>.ZSM34%_7}q<5NJ)u2x3\u0006} 8u\b[-1(HBQ/\"ay\b\n'7Y";
        objectArray[161] = "=K\u001b@IP&Y\u000b\b)\u00ce^G\tY\u0011HgB\u0010HT";
        objectArray[162] = "[Lsok5\u0005Zo\u007fS/\fojq2:\rN\u0003,88\n\b8qh)\u001a52v82V\u000eo&)\"k";
        objectArray[163] = "]Kn\u0001/QW\blj{WNSi\u0006I\u0000\t\b7Z\u001e\u000bYXoW%V\tI\u007fj";
        objectArray[164] = "qZ_\\\u001bY:\u0006\u000bKk\u0275K]X\u0010\u000f\u00055E\u0005\u001e\u000e";
        objectArray[165] = "o\fpV7(eOr=c.|\u0014wQQ~0N!=b3x\faEt|xO\u0010";
        objectArray[166] = "mkO'K9vrT`6 ae_yZ\u0012<\"\u0004%6&qb\u000e\u007f\u0007/ukV\u001eR5taNfDzt\"?n]$2v\u0007dF(c\u0019@\"G#3kArG&\f";
        objectArray[167] = "tu6t\t\u0011~64\u001f]\u0017gm1soA%1k#8\u0011!h+bEE%ff\u001f";
        objectArray[168] = "P{u\u0003\u0003WZ8whWQCcr\u0004e\u0001\u00008$hQAD2tYXEMj\u0015\u0003\bYB~hW\fW\u000f\u0003";
        objectArray[169] = "J\u001b_PyJ\u0001G\u000bG\t\u017epA]NeF\t\u0019\nMy";
        objectArray[170] = "Y]E\u000bK\u001eBOUC+\u001c:]]\u0000[\u0005AFO\u0010\u0013";
        objectArray[171] = "'T\u0011|U\f\u007f\b\u0017%lRsmN.]Sx\u0001\b*\u0012O";
        Object[] objectArray2 = objectArray;
        objectArray[172] = "DhMYBUN+O2\u001d_FtAeN\u000f\u001a*-\r\u0015\u0001YuB\rJ\u0003\u0010";
    }

    private static Class calcClass_637(long l, long l2) {
        Class<?> clazz = null;
        int n = Vec3Util.calcInt_867(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Vec3Util.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1911(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1912(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1913(long l, long l2) {
        int n = Vec3Util.calcInt_867(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Vec3Util.calcClass_637(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Vec3Util.calcClass_637(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Vec3Util.calcField_1911(clazz3, string2, clazz2)) != null) {
                    Vec3Util.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Vec3Util.calcField_1912(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Vec3Util.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Vec3Util.calcClass_637(1410133791654306L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1911(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1912(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1913(long l, long l2) {
        int n = Vec3Util.calcInt_867(l, l2);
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
                clazz3 = Vec3Util.calcClass_637(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Vec3Util.calcClass_637(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Vec3Util.calcMethod_1911(clazz, string, clazz2, n2, classArray2)) != null) {
                        Vec3Util.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Vec3Util.calcClass_637(1410133791654306L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Vec3Util.calcMethod_1912(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Vec3Util.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Vec3Util.calcClass_637(1410133791654306L, 0L);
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

    private static MethodHandle calcMethodHandle_637(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == '\u00c8' || c == '\u00eb' || c == '\u00e6') {
                field = Vec3Util.calcField_1913(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00eb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Vec3Util.calcMethod_1913(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_865(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Vec3Util.calcMethodHandle_637(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_979(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Vec3Util.class, "calcObject_864", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Vec3Util.class, "calcInt_866", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Vec3Util.class, "calcObject_865", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

