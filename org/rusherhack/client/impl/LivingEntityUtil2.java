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
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.CriticalsMode;
import org.rusherhack.client.impl.StringBufferUtil33;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class LivingEntityUtil2
extends ToggleableModule {
    private LivingEntity LivingEntity;
    private final BooleanSetting booleanSetting;
    public static LivingEntityUtil2 livingEntityUtil2;
    private final double[] listOfDouble;
    private final double[] listOfDouble_1;
    private final Timer timer;
    private boolean boolValue;
    private final EnumSetting<CriticalsMode> enumSetting;
    private final BooleanSetting booleanSetting_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventMove(EventMove object) {
        block6: {
            Object object2;
            block4: {
                block5: {
                    block3: {
                        int[] nArray;
                        block2: {
                            Object object3;
                            long l = longValue ^ 0x4E9564889BCAL;
                            nArray = AutoTotem.getIntArray_18();
                            LivingEntityUtil2 livingEntityUtil2 = object3;
                            object3 = object;
                            object2 = object = livingEntityUtil2;
                            if (nArray != null) break block2;
                            if (((LivingEntityUtil2)object2).enumSetting.getValue() != CriticalsMode.DELAY) break block3;
                            object2 = object;
                        }
                        if (nArray != null) break block4;
                        Object object4 = object2;
                        if (((LivingEntityUtil2)object4).LivingEntity != null) break block5;
                    }
                    return;
                }
                object2 = object;
            }
            if (!((LivingEntityUtil2)object2).boolValue) break block6;
            Minecraft class_3102 = Globals.Minecraft;
            boolean bl = 5 >> 3;
            LocalPlayer class_7462 = class_3102.player;
            ((LivingEntity)class_7462).method_5728(bl);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(stage=Stage.ALL)
    private void setEventInteract(EventInteract var1_1) {
        var2_2 = LivingEntityUtil2.longValue ^ 75222008953150L;
        var4_3 = AutoTotem.getIntArray_18();
        var6_4 = this;
        if (var1_1.getAction() != EventInteract$Action.ATTACK) {
            return;
        }
        switch (StringBufferUtil33.CONST_4014[var1_1.getStage().ordinal()]) {
            case 1: {
                var11_5 = var1_1;
                this = var11_5.getTargetEntity();
                v0 /* !! */  = this;
                if (var4_3 != null) ** GOTO lbl14
                if (!(v0 /* !! */  instanceof LivingEntity)) ** GOTO lbl16
                v0 /* !! */  = this;
lbl14:
                // 2 sources

                var8_6 = (LivingEntity)v0 /* !! */ ;
                if (var4_3 == null) ** GOTO lbl17
lbl16:
                // 2 sources

                return;
lbl17:
                // 1 sources

                var14_7 = Globals.Minecraft;
                var17_8 = var14_7.player;
                v1 = ((Entity)var17_8).method_5799();
                if (var4_3 != null) ** GOTO lbl25
                if (v1 != 0) ** GOTO lbl38
                var20_9 = Globals.Minecraft;
                var23_10 = var20_9.player;
                v1 = ((Player)var23_10).method_6101();
lbl25:
                // 2 sources

                if (var4_3 != null) ** GOTO lbl31
                if (v1 != 0) ** GOTO lbl38
                var26_11 = Globals.Minecraft;
                var30_12 = MobEffects.BLINDNESS;
                var29_13 = var26_11.player;
                v1 = ((LivingEntity)var29_13).method_6059(var30_12);
lbl31:
                // 2 sources

                if (var4_3 != null) ** GOTO lbl36
                if (v1 != 0) ** GOTO lbl38
                var33_14 = Globals.Minecraft;
                var36_15 = var33_14.player;
                v1 = ((Entity)var36_15).method_5765();
lbl36:
                // 2 sources

                if (var4_3 != null) ** GOTO lbl40
                if (v1 == 0) ** GOTO lbl39
lbl38:
                // 4 sources

                return;
lbl39:
                // 1 sources

                v1 = RusherHackAPI.getServerState().isPlayerSprinting();
lbl40:
                // 2 sources

                if (var4_3 != null) ** GOTO lbl68
                if (v1 == 0) ** GOTO lbl65
                v2 /* !! */  = (Boolean)var6_4.booleanSetting_1.getValue();
                if (var4_3 != null) ** GOTO lbl49
                if (!v2 /* !! */ .booleanValue()) ** GOTO lbl64
                var6_4.boolValue = 3 >> 1;
                v2 /* !! */  = var6_4.enumSetting.getValue();
lbl49:
                // 2 sources

                if (v2 /* !! */  == CriticalsMode.DELAY) ** GOTO lbl57
                var39_16 = Globals.Minecraft;
                var42_17 = var39_16.player;
                var45_18 = Globals.Minecraft;
                var49_19 = new ServerboundPlayerCommandPacket((Entity)var45_18.player, ServerboundPlayerCommandPacket.class_2849.STOP_SPRINTING);
                var48_20 = var42_17.connection;
                ((ClientCommonPacketListenerImpl)var48_20).method_52787((Packet)var49_19);
                if (var4_3 == null) ** GOTO lbl65
lbl57:
                // 2 sources

                var52_21 = Globals.Minecraft;
                var56_22 = 5 >> 3;
                var55_23 = var52_21.player;
                ((LivingEntity)var55_23).method_5728(var56_22);
                if (var4_3 == null) ** GOTO lbl65
lbl64:
                // 2 sources

                return;
lbl65:
                // 3 sources

                var59_24 = Globals.Minecraft;
                var62_25 = var59_24.player;
                v1 = ((Entity)var62_25).verticalCollisionBelow;
lbl68:
                // 2 sources

                if (var4_3 != null) ** GOTO lbl78
                if (v1 != 0) ** GOTO lbl77
                v3 = var6_4.enumSetting.getValue();
                v4 = CriticalsMode.PACKET;
                if (var4_3 != null) ** GOTO lbl76
                if (v3 == v4) ** GOTO lbl80
                v3 = var6_4.enumSetting.getValue();
                v4 = CriticalsMode.JUMP;
lbl76:
                // 2 sources

                if (v3 == v4) ** GOTO lbl80
lbl77:
                // 2 sources

                v1 = PlayerUtils.isStuck();
lbl78:
                // 2 sources

                if (var4_3 != null) ** GOTO lbl82
                if (v1 == 0) ** GOTO lbl81
lbl80:
                // 3 sources

                return;
lbl81:
                // 1 sources

                v1 = ((CriticalsMode)var6_4.enumSetting.getValue()).ordinal();
lbl82:
                // 2 sources

                block4 : switch (v1 ? 1 : 0) {
                    case 0: {
                        v5 = var6_4;
                        this = (Boolean)var6_4.booleanSetting.getValue() != false ? v5.listOfDouble : v5.listOfDouble_1;
                        var7_26 = ((Object)this).length;
                        v6 = var5_27 = 2 & 5;
                        while (v6 < var7_26) {
                            var9_31 = this[var5_27];
                            var65_28 = Globals.Minecraft;
                            var68_29 = var65_28.player;
                            var71_30 = Globals.Minecraft;
                            var74_32 = var71_30.player;
                            var77_33 = Globals.Minecraft;
                            var80_34 = var77_33.player;
                            var83_35 = Globals.Minecraft;
                            var86_36 = var83_35.player;
                            var89_37 = Globals.Minecraft;
                            ++var5_27;
                            var92_38 = var89_37.player;
                            var96_40 = new ServerboundMovePlayerPacket.class_2829(((Entity)var74_32).method_23317(), ((Entity)var80_34).method_23318() + var9_31, ((Entity)var86_36).method_23321(), 5 >> 3, ((Entity)var92_38).horizontalCollision);
                            var95_39 = var68_29.connection;
                            ((ClientCommonPacketListenerImpl)var95_39).method_52787((Packet)var96_40);
                            if (var4_3 != null) break block4;
                            v6 = var5_27;
                        }
                        ** GOTO lbl167
                    }
                    case 1: {
                        var99_41 = Globals.Minecraft;
                        var102_42 = var99_41.player;
                        ((LivingEntity)var102_42).method_6043();
                        if (var4_3 == null) ** GOTO lbl167
                    }
                    case 2: {
                        var105_43 = Globals.Minecraft;
                        v7 = var105_43.player;
                        if (var4_3 == null) {
                            var108_44 = v7;
                            if (((Entity)var108_44).method_24828()) {
                                var111_45 = Globals.Minecraft;
                                var114_46 = var111_45.player;
                                ((LivingEntity)var114_46).method_6043();
                            }
                            var117_47 = Globals.Minecraft;
                            v7 = var117_47.player;
                        }
                        var120_48 = v7;
                        ((Entity)var120_48).method_18798().method_1023(0.0, 0.1, 0.0);
                    }
                    {
                        ** GOTO lbl167
                    }
                    case 3: {
                        var123_49 = Globals.Minecraft;
                        var126_50 = var123_49.player;
                        v8 = ((Entity)var126_50).method_24828();
                        if (var4_3 != null) ** GOTO lbl154
                        if (v8 != 0) ** GOTO lbl149
                        v8 = RusherHackAPI.getServerState().isPlayerSprinting();
                        if (var4_3 != null) ** GOTO lbl154
                        if (v8 == 0) {
                            cfr_temp_0 = PlayerUtils.getFallDistance() - 0.0f;
                            v8 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                            if (var4_3 == null) {
                                if (v8 > 0) {
                                    return;
                                } else {
                                    ** GOTO lbl149
                                }
                            } else {
                                ** GOTO lbl148
                            }
                        }
                        ** GOTO lbl149
lbl148:
                        // 2 sources

                        ** GOTO lbl154
lbl149:
                        // 4 sources

                        var129_51 = Globals.Minecraft;
                        v9 = var129_51.player;
                        if (var4_3 != null) ** GOTO lbl157
                        var132_52 = v9;
                        v8 = ((Entity)var132_52).method_24828();
lbl154:
                        // 4 sources

                        if (v8 == 0) ** GOTO lbl159
                        var135_53 = Globals.Minecraft;
                        v9 = var135_53.player;
lbl157:
                        // 2 sources

                        var138_54 = v9;
                        ((LivingEntity)var138_54).method_6043();
lbl159:
                        // 2 sources

                        var6_4.timer.reset();
                        var142_55 = var8_6;
                        var141_56 = var6_4;
                        var141_56.LivingEntity = var142_55;
                        var1_1.setCancelled((boolean)(3 & 5));
                        return;
                    }
lbl167:
                    // 4 sources

                    default: {
                        var145_57 = Globals.Minecraft;
                        var148_58 = var1_1;
                        var152_59 = var148_58.getTargetEntity();
                        var151_60 = var145_57.player;
                        var151_60.method_7277(var152_59);
                    }
                }
                return;
            }
            case 2: {
                v10 /* !! */  = var6_4;
                if (var4_3 == null) {
                    if (!v10 /* !! */ .boolValue) break;
                    var6_4.boolValue = 3 & 4;
                    v10 /* !! */  = var6_4.enumSetting.getValue();
                }
                if (v10 /* !! */  == CriticalsMode.DELAY) {
                    var155_61 = Globals.Minecraft;
                    var159_62 = 2 ^ 3;
                    var158_63 = var155_61.player;
                    ((LivingEntity)var158_63).method_5728(var159_62);
                    return;
                }
                if (RusherHackAPI.getServerState().isPlayerSprinting()) break;
                var162_64 = Globals.Minecraft;
                var165_65 = var162_64.player;
                var168_66 = Globals.Minecraft;
                var172_67 = new ServerboundPlayerCommandPacket((Entity)var168_66.player, ServerboundPlayerCommandPacket.class_2849.START_SPRINTING);
                var171_68 = var165_65.connection;
                ((ClientCommonPacketListenerImpl)var171_68).method_52787((Packet)var172_67);
                break;
            }
        }
    }

    public boolean isEnabled_1767() {
        boolean bl;
        block2: {
            block3: {
                block5: {
                    LivingEntityUtil2 livingEntityUtil2;
                    int[] nArray;
                    block4: {
                        long l = longValue ^ 0x5F44E949229CL;
                        nArray = AutoTotem.getIntArray_18();
                        bl = this.isToggled();
                        if (nArray != null) break block2;
                        if (!bl) break block3;
                        bl = ((CriticalsMode)((Object)this.enumSetting.getValue())).equals((Object)CriticalsMode.DELAY);
                        if (nArray != null) break block2;
                        if (!bl) break block3;
                        livingEntityUtil2 = this;
                        if (nArray != null) break block4;
                        LivingEntityUtil2 livingEntityUtil22 = livingEntityUtil2;
                        if (livingEntityUtil22.LivingEntity != null) break block5;
                        livingEntityUtil2 = this;
                    }
                    bl = livingEntityUtil2.timer.passed(50.0);
                    if (nArray != null) break block2;
                    if (bl) break block3;
                }
                return true;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x12504A552DCBL;
        return this.enumSetting.getDisplayValue();
    }

    @Subscribe(priority=1000)
    private void setEventUpdate(EventUpdate object) {
        block22: {
            Object object2;
            block18: {
                block19: {
                    int n;
                    block20: {
                        float f;
                        block21: {
                            int n2;
                            int[] nArray;
                            block17: {
                                block15: {
                                    block16: {
                                        Object object3;
                                        block13: {
                                            block14: {
                                                Object object4;
                                                long l = longValue ^ 0x2CAA742591C2L;
                                                nArray = AutoTotem.getIntArray_18();
                                                LivingEntityUtil2 livingEntityUtil2 = object4;
                                                object4 = object;
                                                object3 = object = livingEntityUtil2;
                                                if (nArray != null) break block13;
                                                if (((LivingEntityUtil2)object3).enumSetting.getValue() != CriticalsMode.DELAY) break block14;
                                                object3 = object;
                                                if (nArray != null) break block13;
                                                Object object5 = object3;
                                                if (((LivingEntityUtil2)object5).LivingEntity == null) break block14;
                                                Object object6 = object;
                                                LivingEntity class_13092 = ((LivingEntityUtil2)object6).LivingEntity;
                                                n2 = class_13092.method_29504();
                                                if (nArray != null) break block15;
                                                if (n2 == 0) break block16;
                                            }
                                            object3 = object;
                                        }
                                        Object var15_7 = null;
                                        Object object7 = object3;
                                        ((LivingEntityUtil2)object7).LivingEntity = var15_7;
                                        return;
                                    }
                                    n2 = ((LivingEntityUtil2)object).boolValue;
                                }
                                if (nArray == null) {
                                    if (n2 != 0) {
                                        Minecraft class_3102 = Globals.Minecraft;
                                        boolean bl = 3 ^ 3;
                                        LocalPlayer class_7462 = class_3102.player;
                                        ((LivingEntity)class_7462).method_5728(bl);
                                    }
                                    Object object8 = object;
                                    LivingEntity class_13093 = ((LivingEntityUtil2)object8).LivingEntity;
                                    float f2 = BlockHitResultUtil.calcFloat_24((Entity)class_13093) - 3.0f;
                                    n2 = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                                }
                                if (nArray == null) {
                                    if (n2 > 0) {
                                        Object var32_14 = null;
                                        Object object9 = object;
                                        ((LivingEntityUtil2)object9).LivingEntity = var32_14;
                                        return;
                                    }
                                    Object object10 = object;
                                    LivingEntity class_13094 = ((LivingEntityUtil2)object10).LivingEntity;
                                    IRotationManager iRotationManager = RusherHackAPI.getRotationManager();
                                    iRotationManager.updateRotation((Entity)class_13094);
                                    Object object11 = object;
                                    LivingEntity class_13095 = ((LivingEntityUtil2)object11).LivingEntity;
                                    IRotationManager iRotationManager2 = RusherHackAPI.getRotationManager();
                                    n2 = iRotationManager2.isLookingAt((Entity)class_13095) ? 1 : 0;
                                }
                                if (nArray == null) {
                                    if (n2 == 0) {
                                        return;
                                    }
                                    n2 = RusherHackAPI.getServerState().isPlayerSprinting() ? 1 : 0;
                                }
                                if (nArray != null) break block17;
                                if (n2 != 0) {
                                    return;
                                }
                                object2 = object;
                                if (nArray != null) break block18;
                                n2 = ((LivingEntityUtil2)object2).timer.passed(1000.0) ? 1 : 0;
                            }
                            if (n2 != 0) break block19;
                            n = ((LivingEntityUtil2)object).timer.passed(50.0);
                            if (nArray != null) break block20;
                            if (n == 0) break block21;
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                            n = ((Entity)ChatTypeDecoration).method_24828() ? 1 : 0;
                            if (nArray != null) break block20;
                            if (n != 0) break block19;
                        }
                        n = (f = PlayerUtils.getFallDistance() - 0.0f) == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                    }
                    if (n <= 0) break block22;
                }
                object2 = object;
            }
            ((LivingEntityUtil2)object).timer.reset();
            Minecraft SaveAllCommand = Globals.Minecraft;
            Object object12 = object;
            LivingEntity class_13096 = ((LivingEntityUtil2)object12).LivingEntity;
            LocalPlayer class_7464 = SaveAllCommand.player;
            MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
            class_6362.method_2918((Player)class_7464, (Entity)class_13096);
            Minecraft class_3105 = Globals.Minecraft;
            LocalPlayer class_7465 = class_3105.player;
            ServerboundSwingPacket class_28792 = new ServerboundSwingPacket(InteractionHand.MAIN_HAND);
            ClientPacketListener TrapezoidHeight = class_7465.connection;
            ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28792);
            Object var77_33 = null;
            Object object13 = object2;
            ((LivingEntityUtil2)object13).LivingEntity = var77_33;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isEnabled_1769() {
        long l = longValue ^ 0x50332787ACD4L;
        int[] nArray = AutoTotem.getIntArray_18();
        boolean bl = this.isToggled();
        if (nArray != null) return bl;
        if (!bl) return false;
        bl = (Boolean)this.booleanSetting_1.getValue();
        if (nArray != null) return bl;
        if (!bl) return false;
        LivingEntityUtil2 livingEntityUtil2 = this;
        if (livingEntityUtil2.LivingEntity == null) return false;
        return 5 >> 2;
    }

    public LivingEntityUtil2() {
        long l = longValue ^ 0x72DBC7D8D614L;
        long cfr_ignored_0 = 0x6F0910BAB3AC627AL ^ l;
        long cfr_ignored_1 = 0x4F3862BFD810D05L ^ l;
        super("Criticals", "Always do critical hits", ModuleCategory.COMBAT);
        LivingEntityUtil2 livingEntityUtil2 = this;
        long cfr_ignored_2 = 0x447843F11C1CDAB0L ^ l;
        long cfr_ignored_3 = 0x75A4447DE8EC1271L ^ l;
        this.enumSetting = new EnumSetting<CriticalsMode>("Mode", "Method to achieve critical hits", CriticalsMode.DELAY);
        LivingEntityUtil2 livingEntityUtil22 = this;
        long cfr_ignored_4 = 0x5295D3226E61B060L ^ l;
        livingEntityUtil2.booleanSetting = new BooleanSetting("Strict", 3 >> 1).setVisibility(() -> {
            long l = longValue ^ 0x5C2EEBA36FF0L;
            if (this.enumSetting.getValue() == CriticalsMode.PACKET) {
                return 5 >> 2;
            }
            return false;
        });
        LivingEntityUtil2 livingEntityUtil23 = this;
        LivingEntityUtil2 livingEntityUtil24 = this;
        LivingEntityUtil2 livingEntityUtil25 = this;
        long cfr_ignored_5 = 0x488C93EF8C7FC6B4L ^ l;
        long cfr_ignored_6 = 0x61F9B879510F1B86L ^ l;
        livingEntityUtil25.booleanSetting_1 = new BooleanSetting("WhileSprinting", "Allows criticals while sprinting", (2 ^ 3) != 0);
        double[] dArray = new double[4];
        dArray[3 >> 2] = 0.05;
        dArray[3 & 5] = 0.0;
        dArray[2] = 0.012;
        dArray[3] = 0.0;
        livingEntityUtil24.listOfDouble_1 = dArray;
        double[] dArray2 = new double[4];
        dArray2[3 & 4] = 0.062;
        dArray2[2 ^ 3] = 0.0;
        dArray2[2] = 0.072;
        dArray2[3] = 0.0;
        livingEntityUtil24.listOfDouble = dArray2;
        LivingEntityUtil2 livingEntityUtil26 = this;
        livingEntityUtil23.timer = new Timer();
        LivingEntityUtil2.livingEntityUtil2 = livingEntityUtil23;
        Setting[] settingArray = new Setting[3];
        settingArray[2 & 5] = this.enumSetting;
        settingArray[5 >> 2] = this.booleanSetting;
        settingArray[2] = this.booleanSetting_1;
        livingEntityUtil23.registerSettings(settingArray);
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send object) {
        block2: {
            boolean bl;
            block1: {
                long l = longValue ^ 0x67FA3EE3BC31L;
                int[] nArray = AutoTotem.getIntArray_18();
                LivingEntityUtil2 livingEntityUtil2 = object2;
                Object object2 = object;
                object = livingEntityUtil2;
                bl = ((EventPacket)object2).getPacket() instanceof ServerboundSwingPacket;
                if (nArray != null) break block1;
                if (!bl) break block2;
                bl = ((LivingEntityUtil2)object).timer.passed(25.0);
            }
            if (!bl) {
                ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                LivingEntityUtil2.longValue = VectorUtil.calcUtil3_2(7301550514239270018L, 6244362354386386828L, MethodHandles.lookup().lookupClass()).calcLong_10(47383698987421L);
                LivingEntityUtil2.listOfObject = new Object[123];
                LivingEntityUtil2.listOfString_2 = new String[123];
                LivingEntityUtil2.doVoid_851();
                LivingEntityUtil2.map = new HashMap<K, V>(13);
                var0 = LivingEntityUtil2.longValue ^ 133297699650514L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[7];
                var7_4 = 0;
                var6_5 = "@HW\u00c1\u00e7O\u00e4]\u007fy\u00bb9\u00c4G\u00ad\u00aa\u00af?d\u00bb\u008b\u00db\u00dd\u00e3\u0085\u0087n\u0004\u001b\u00db\u0016I:E\u0003\u007f\u00a9l\u0000\u009cR\u00e9\u008bVCy\u00f1\u00ed\u001b+\u00f9\u0002`\u0004 \u009b\b}N\u00d2\u008ba1\u00bf \u001c\u0094\u0095\u00b6L\u008b\u00f2\u00d1\u00eff\u00ac\u00c7\u00cd\u0012\u00130\u00d2\u00calQ\u00a3\u0015\u00b3\u00f1\u00f7\u0087\u00d7V\u0092\u007f\u0084\u0000\u0010Vw\u00cc\u00b6T]\u00c9\u00d0*\u000f\u00b2\u009er\u00d9\u001e\r(\u00fd]\u00e6h\u00d0\u00a4f\u00aa!b\u0006o5\u00ac\u00ac\u00cc\u00ac\f\u009cQ\u00a2\u0099\u008b[9\u0003d\u00aa~\u00c6Nv\u00b8\u007f\u00a6fY\u0097\u00f5E\u0018\n\u00fe\u001d9\u0086;iW\u00cd\u00b0\u00a0zJl\u000f\u0080\u00cdq\u00fesV\u0093~\u00ab";
                var8_6 = "@HW\u00c1\u00e7O\u00e4]\u007fy\u00bb9\u00c4G\u00ad\u00aa\u00af?d\u00bb\u008b\u00db\u00dd\u00e3\u0085\u0087n\u0004\u001b\u00db\u0016I:E\u0003\u007f\u00a9l\u0000\u009cR\u00e9\u008bVCy\u00f1\u00ed\u001b+\u00f9\u0002`\u0004 \u009b\b}N\u00d2\u008ba1\u00bf \u001c\u0094\u0095\u00b6L\u008b\u00f2\u00d1\u00eff\u00ac\u00c7\u00cd\u0012\u00130\u00d2\u00calQ\u00a3\u0015\u00b3\u00f1\u00f7\u0087\u00d7V\u0092\u007f\u0084\u0000\u0010Vw\u00cc\u00b6T]\u00c9\u00d0*\u000f\u00b2\u009er\u00d9\u001e\r(\u00fd]\u00e6h\u00d0\u00a4f\u00aa!b\u0006o5\u00ac\u00ac\u00cc\u00ac\f\u009cQ\u00a2\u0099\u008b[9\u0003d\u00aa~\u00c6Nv\u00b8\u007f\u00a6fY\u0097\u00f5E\u0018\n\u00fe\u001d9\u0086;iW\u00cd\u00b0\u00a0zJl\u000f\u0080\u00cdq\u00fesV\u0093~\u00ab".length();
                var5_7 = 64;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = LivingEntityUtil2.calcString_827(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00fb0\u0083\u00e0\u0001\u00eb{hv\u00c1Y\u008b\u0099\u00eb\u0019;8\u00c9\u00f0\u00d1\u00d6u\rf\u00f5\u00a0\u0088\u00a3\u00bd\u00d6h:(D\u000f\u00d0\u009f\u00c4j\u00a8\u00e7\u008c\u00fd\u00a7\u0013\u0003\u00d6\u00d6E \u0097mOQ0(\u0013\u0006\u00e2\u0087u\u0087\u0085o}\u00c1\u0084\u0002b\u00c7?\u001ab";
                    var8_6 = "\u00fb0\u0083\u00e0\u0001\u00eb{hv\u00c1Y\u008b\u0099\u00eb\u0019;8\u00c9\u00f0\u00d1\u00d6u\rf\u00f5\u00a0\u0088\u00a3\u00bd\u00d6h:(D\u000f\u00d0\u009f\u00c4j\u00a8\u00e7\u008c\u00fd\u00a7\u0013\u0003\u00d6\u00d6E \u0097mOQ0(\u0013\u0006\u00e2\u0087u\u0087\u0085o}\u00c1\u0084\u0002b\u00c7?\u001ab".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = LivingEntityUtil2.calcString_827(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        LivingEntityUtil2.listOfString = var9_3;
        LivingEntityUtil2.listOfString_1 = new String[7];
        LivingEntityUtil2.listOfString_2[7] = "java/lang/Boolean";
        LivingEntityUtil2.listOfString_2[12] = "java/lang/Void";
        LivingEntityUtil2.listOfString_2[17] = "java/lang/Double";
        LivingEntityUtil2.listOfString_2[37] = "java/lang/Integer";
        LivingEntityUtil2.listOfString_2[43] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_401(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_827(byte[] byArray) {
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

    private static String calcString_828(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4935;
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
            LivingEntityUtil2.listOfString_1[n2] = LivingEntityUtil2.calcString_827(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1048(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = LivingEntityUtil2.calcString_828(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1190(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1038(long l, long l2) {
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
            case 0 -> 13;
            case 1 -> 55;
            case 2 -> 46;
            case 3 -> 6;
            case 4 -> 7;
            case 5 -> 63;
            case 6 -> 17;
            case 7 -> 21;
            case 8 -> 53;
            case 9 -> 29;
            case 10 -> 44;
            case 11 -> 8;
            case 12 -> 12;
            case 13 -> 4;
            case 14 -> 18;
            case 15 -> 31;
            case 16 -> 9;
            case 17 -> 26;
            case 18 -> 57;
            case 19 -> 43;
            case 20 -> 30;
            case 21 -> 39;
            case 22 -> 41;
            case 23 -> 47;
            case 24 -> 38;
            case 25 -> 35;
            case 26 -> 15;
            case 27 -> 25;
            case 28 -> 16;
            case 29 -> 49;
            case 30 -> 2;
            case 31 -> 32;
            case 32 -> 20;
            case 33 -> 59;
            case 34 -> 60;
            case 35 -> 51;
            case 36 -> 42;
            case 37 -> 54;
            case 38 -> 58;
            case 39 -> 45;
            case 40 -> 10;
            case 41 -> 56;
            case 42 -> 50;
            case 43 -> 61;
            case 44 -> 33;
            case 45 -> 28;
            case 46 -> 24;
            case 47 -> 34;
            case 48 -> 36;
            case 49 -> 27;
            case 50 -> 19;
            case 51 -> 11;
            case 52 -> 52;
            case 53 -> 22;
            case 54 -> 40;
            case 55 -> 1;
            case 56 -> 0;
            case 57 -> 37;
            case 58 -> 23;
            case 59 -> 62;
            case 60 -> 3;
            case 61 -> 14;
            case 62 -> 5;
            default -> 48;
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
        LivingEntityUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_851() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Uy\u000e;m)Ic\fgw=Y`Gvp._%\b{v1[\u007f\u0000zqr{e\u0000x~(Sd\u0007";
        objectArray[1] = "'\u001a\u0001`\"0,\u0015\u0010/_(?\u0012\u0019f";
        objectArray[2] = "ztJLC_fnH\u0010YKvm\u0003\u0001]CphYLXGej\u0003\u0477";
        objectArray[3] = "\u0007'[vH\u0000\u001b=Y*R\u0014\u000b>\u0012;U\u0007\r{O=N\u0001\u0001;[vx\u001a\u00079Y9T&\r!H1T\u0012";
        objectArray[4] = "_A8V!\u0001C[:\n;\u0015SXq\u001b?\u001dU]+V2\u0004Y\u001d9\u001d2\u0000EA:V>\u001bTF3\u001d}9_W*\u001467QG:\u001f<\u0006I";
        objectArray[5] = "_ .}C\u0013C:,!Y\u0007S9g0]\u000fU<=}X\u000b@>g\u046f";
        objectArray[6] = "DPk\u0006~XO_zI\u0012[A]x\u0006>";
        objectArray[7] = Boolean.TYPE;
        LivingEntityUtil2.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = "\u007fu\u001aw+\u001bco\u0018+1\u000fslS:6\u001cu)\u000e<-\u001ayi\u001aw\u001c\u0000ej.<-\u001ayi\u001a";
        objectArray[9] = "of,}\tgqn62Agkd.uH|+E5sKwdi\tiWbin?n";
        objectArray[10] = " <\u0010NQ?<&\u0012\u0012K+,%Y\u0003O#* \u0003NB:&`\u0011\u0005B>:<\u0012NN%+;\u001b\u0005\r\u0007 *\u0002\fF";
        objectArray[11] = "Qgs\u001f@6x^o\u0005BjbJ\u007f\u0006\t{eYyCT}~_u\u0003@6YNh\u0019Nvm\u0010";
        objectArray[12] = Void.TYPE;
        LivingEntityUtil2.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "Y}zO+WEgx\u00131CUd3\u00026PS!x\u0017<LB!n\u0014;QU}t\u0003<\fez\u007f\u0012:P_mx\u0013\u001bCEj";
        objectArray[14] = "\u0006k;XK\u0004\u001aq9\u0004Q\u0010\nrr\u0015U\u0018\fw(XX\u0001\u000079\u0000\\\u001f\u001djr\u0018\\\u0005\u001ev.\u001d\u00174\u001f|2\u0002i\u0010\nr9\u0002";
        objectArray[15] = "B)aJpPB)v\u0016|_Xbv\b|J_\u0013'Q$\u000f";
        objectArray[16] = "}01N\u0014fa*3\u0012\u000erq)x\u0003\tawl#\u0014\u000f\u007fal\u0002\t\u000bv`";
        objectArray[17] = Double.TYPE;
        LivingEntityUtil2.listOfString_2[17] = "java/lang/Double";
        objectArray[18] = "c\u001c\u001a6[\\c\u001c\rjWSyW\rtWF~&_-\u0007";
        objectArray[19] = "x0\"|\u000bsd*  \u0011gt)k1\u0015or,1|\u0010kg.k\u01ff";
        objectArray[20] = "xL";
        objectArray[21] = "P\u001eB\u001fqbL\u0004@Ckv\\\u0007\u000bRleZB@GfyKBQHsr\u0011)STmc|\rKRf{S\rG]f";
        objectArray[22] = "*\r^H:T*\rI\u00146[0FI\n6N77\u001bTn\t";
        objectArray[23] = "wf\u000e\u0004\u000b-wf\u0019X\u0007\"m-\u0019F\u00077j\\L\u0012^t";
        objectArray[24] = "49_bg\n49H>k\u0005.rH k\u0010)\u0003\u001cx<";
        objectArray[25] = "F!\u001fw\u0014#F!\b+\u0018,\\j\b5\u00189[\u001bYmJ";
        objectArray[26] = "jw\\(Krvm^tQffn\u0015eVu`+HcMslk\\(jbqqRh^";
        objectArray[27] = "\u0011\u001c>\u00127I\u001a\u0013/]VG\u0011\u0018+\u0007";
        objectArray[28] = "t9\u0006=.-t9\u0011a\"\"nr\u0011\u007f\"7i\u0003@+w|>?\u001er07EnJ'z";
        objectArray[29] = "s5l(iSo/ntsG\u007f,%ewOy)\u007f(zVui~rrJoi[jz_y5^rrJo";
        objectArray[30] = "\u000ft";
        objectArray[31] = "u\u001a\u0012D\u0014mu\u001a\u0005\u0018\u0018boQ\u0005\u0006\u0018wh WYI=";
        objectArray[32] = "i!}uGEi!j)KJsjj7K_t\u001b?h\u001e";
        objectArray[33] = "EJ QE\u0019YP\"\r_\rISi\u001c[\u0005OV3QV\u001cC\u0016\"\tR\u0002^Ki\u000f[\rS]5Qr\u001aOV36Y\u0018OJ&\u001cCHk[3\u0016X\u0002";
        objectArray[34] = "B_lP\u001f\u0016^En\f\u0005\u0002NF%\u001d\u0002\u0011H\u0003n\b\b\rY\u0003\u007f\u0007\u001d\u0006\u0003h}\u001b\u0003\u0017";
        objectArray[35] = "y\bc\u0002p\u001fe\u0012a^j\u000bu\u0011*Om\u0018sTaZg\u0004bTwXc\rsTWXc\rs";
        objectArray[36] = "vXX\u000ff-jBZS|9zA\u0011Bx1|DK\u000fu(p\u0004ZWq6mY\u0011Qx9`OM\u000fQ.|DKhz,|X^B`";
        objectArray[37] = Integer.TYPE;
        LivingEntityUtil2.listOfString_2[37] = "java/lang/Integer";
        objectArray[38] = "7\u0017&;.;+\r$g4/;\u000eov0'=\u000b5;=>1K2l/:=\bo\\\u000f+*\u0013$g\u000f:9\u0011$";
        objectArray[39] = "BT\rV\u0010b^N\u000f\n\nvNMD\u001b\u000e~HH\u001eV\u000bz]JD\u051a";
        objectArray[40] = "\u0006E";
        objectArray[41] = "W-N\u0006g_W-YZkPMfYDkEJ\u0017\u000b\u001a3\u0001";
        objectArray[42] = "\u001cg\u007f\u0012Z'\u001cghNV(\u0006,hPV=\u0001]8\r\u0007";
        objectArray[43] = Float.TYPE;
        LivingEntityUtil2.listOfString_2[43] = "java/lang/Float";
        objectArray[44] = "\u0013(";
        objectArray[45] = "}{0\u0006RPaa2ZHDqbyKLLwg#\u0006AU{'\u0010DOGse$";
        objectArray[46] = "\n\u0018_L;>\u0016\u0002]\u0010!*\u0006\u0001\u0016\u0001%\"\u0000\u0004LL(;\fDj\u0017:#\u0000\u0018p\u0003* $:q";
        objectArray[47] = "1j\\cV`-p^?Lt=s\u0015.H|;vOcEe76](Ea+j^cIz:mW(\nA1\u007f\\!At<t^\u0000Kq+t^";
        objectArray[48] = "\u001b/}g_#\u001b/j;S,\u0001dj%S9\u0006\u0015?z\u0004";
        objectArray[49] = "\u0018\"h8\u0018Z\u00048jd\u0002N\u0014;!u\u0006F\u0012>{8\u000b_\u001e~|o\u0019[\u0012=!_8@\u00031{\u007f\u0005A:1aw\rJ\u0005";
        objectArray[50] = "\u000bgY+\u0005,\u0017}[w\u001f8\u0007~\u0010f\u001b0\u0001{J+\u0431";
        objectArray[51] = "EOL_\u0005/EO[\u0003\t _\u0004[\u001d\t5Xu\tC^~";
        objectArray[52] = "\u0004\u001c:C\r \u0004\u001c-\u001f\u0001/\u001eW-\u0001\u0001:\u0019&\u007f[U~";
        objectArray[53] = "E\u0010]TS\rBWK\u0005c\u0003J\u0005BV4P\u001aQ\u0017:\r\u001fT\u0003V\u0002S\u001dQS";
        objectArray[54] = "13PFKib!\tXsw32\nF\u001fEg~U\u0010C\u0012>.\u0003OKx90\u0015\u001cs";
        objectArray[55] = "b\t:0}^g\u0014#1\u0013\u01e4[V0o(D9\u0015/+n";
        objectArray[56] = "V\rri+q\u0001L-,NV+8\u0004\u001c\u0012\u001dV\rri+q\u0001L-,";
        objectArray[57] = "4|\u0000}0Sdw\u001evPQ8: r4C8F\u001c*(N%#\u001bf2EU";
        objectArray[58] = "\u0019QOI+t\u0002_Q\u001eF\u007f\u001aQTC\u0011(A\r\u0000\u0012Fs\u0016CVB#h\u0018]\u0001";
        objectArray[59] = "\u0011.e\"\u00175@.m\u007f.bM/\r*EnM/U*KwO>,'RfNS";
        objectArray[60] = "'Esnn(*H<dS=$Tvd?E&Csm)53R54Sx\"H278{&Bq\t";
        objectArray[61] = "c$bs3{06;m\u000bea%8sgW6eh.;\u000016?+5k225h\u000b";
        objectArray[62] = "\na{dFG\u000f|be(E3ozm\u0012\u0011A:\u007fmO,Xap8\u0015^\rdpe(";
        objectArray[63] = "v1\u0010f]\u0000llK=%Qk0\u00162r\u00065cK^U\\ac\u001d&A_`f";
        objectArray[64] = "6Nl\u001f\u001bx:Oh\u0013rb.ys\u0000\u0019`U\u001f`\u001aM=>\u001cd\u0010\u000e\u0003";
        objectArray[65] = "j\u0004]=\u0015g3\nJe(f1\u000e^6Aj\b\u0000^&E\fk\u0006]d\u0016gh\u0002W'(";
        objectArray[66] = "!5\u0002Gr\u001f=6\tQN\u01b8Mp^N>_pq\u0003Rp\"";
        objectArray[67] = "\"ExL$\u0018tI9\u0013_[\"K\nD9K\"S%@3 rX&\u0012aKq\\,Q_\u0010%TzO6M=\n -";
        objectArray[68] = "\n\u0004\u00162Lk\u000f\u0019\u000f3\"\u04573\u001c\u0014iEdZQ\u0010/Y";
        objectArray[69] = "Z)5V).\t;lH\u00110X(oV}\u0002\bk5\u0001\u0011hZ30\u000fzk^9s1!?VomX|'\b5\u000f";
        objectArray[70] = "6ep.;>3xi/U\u02cf\u000fe/'+86o/+d";
        objectArray[71] = ":\u0005W\u0015/1/VT\u0018W12\u001aP\u001b;\u0003b\\\u000fLhT6\u0003J\u0013:-;\u001a[\u0012Wd5\u0005\u000b\u001e>9-[Q|";
        objectArray[72] = "bc\n4',v%Aj\u001dYX\u00043\u001e^\u0010bc\n4',v%Aj";
        objectArray[73] = "Tww[!\u0004\u000f#7ab\u007fR~6P/OT'u\nNF[5|\u0000~@\u0002v&a";
        objectArray[74] = "W^v98~\u0004L/'\u0000`U_,9lR\u0002\u0018wd9\u0005SO2:zuF^tc\u0000";
        objectArray[75] = "\tx(YC8\b3aK!5\u0003?\nTH5\u0003C6K\u00111\t\"lC[$n";
        objectArray[76] = "gZk\"g<>T|zZ)2Sq)\u001d9[\nc#ei0\tg)&WgZk\"g<>T|zZ";
        objectArray[77] = "6i\bks\u001f/b\u0017=\r\u0017#\u007f,oq\u0019)eeb6\b/9YvpCq\u0003";
        objectArray[78] = "H7\u007fb\u0004`\u0012?5wcfU8.o\ne/,?h^:_>14\b\u0001";
        objectArray[79] = "\u0019a\u001b2>=\u001c|\u00023P\u04f7 n\u0015*7kMc\u0018e=";
        objectArray[80] = "L\u0013\u001a.9\u0018[\u0016U~\u0000HN%N~qDO&RmaOI\u001cLx\u0000\u0014Z\u001a\u0015)k\u0017^\u0010V\u0017";
        objectArray[81] = "\u0012\u001f\u0011\u00054\u0003A\rH\u001b\f\u001d\u0010\u001eK\u0005`/@]\u0015_\fE\u0012\u0005\u0014\\gF\u0016\u000fWb";
        objectArray[82] = "'ms*L51{tt7$4}tw`we( \u001bE76!kdS!1\u007f";
        objectArray[83] = "\rf`b\u0004l\u0018.,\u007f\u007f2\u0006S7{\u001c2\u001bx\u0019`\u007f(\u0005'/{\u001e>\fjo\u001cB<\u001a(nwA8\u0010kP";
        objectArray[84] = "+U\u0015\u0013\u00150,K\u0003@-?&I\u001c\u001aA\rr\rFF-1'K\u0018\u0007]$6\rA}F65Q\u0006\rS's\b|\u0016A$/O\f\u0003Pbv5\u001c\u001dD4s_\u001b\u0003RgK";
        objectArray[85] = "a2Yc402 \u0000}\f.c3\u0003c`\u001c0w_?\f{d,Xfe&|r\u0002\u0004";
        objectArray[86] = "\f\u001d:@:\n\u0018\u001e;EU\u0017\u0011\u00021\u00199%FOhNUKD\u0019<\u001b5\u0018L\u0003j\u0010U\t\u0004N.\u00194\u001f\r\u0003n~e\u0018\u001fE3\u00178\u0000A\u001fQ";
        objectArray[87] = "$SD(|\u0011wA\u001d6D\u000f&R\u001e((=u\u0016C~D\u00049Q\u0015?|Z;TEOy\u0005,\u0011@$z\u0001&R~";
        objectArray[88] = "6HFg}_&\u001c^b\u0005\u038aLW\u0007huAqVZt;";
        objectArray[89] = "Yh=/\u007fdUbx|\u0016vh`2k';Xfk(}ZQiy!wjW0:{\u0016";
        objectArray[90] = "'?\u0018\rc{<1\u0006Z\u000ep$?\u0003\u0007Y'\u007fcWR\u000e|(-\u0001\u0006kg&3V";
        objectArray[91] = ">\b/t&vm\u001avj\u001eh<\tutrZkN.*!\r:\u0019kwd}/\b-.\u001e";
        objectArray[92] = "xD<>\u0003\u001faO#h}\u0017mR\r8\u0007\u0017mR\u001c7\u0001\u0019|_Q*\u0005H\u007fI0<\f\u0005?.";
        objectArray[93] = "\u007f6\u0019s`M,$@mXS}7Cs4a-t\u0012%X\u000b\u007f,\u001c*3\b{&_\u0014";
        objectArray[94] = "}|tN\fnxamOb\u04b8D$\u007fO];/'{E\u001e";
        objectArray[95] = "J\b\u0005\u0018H^\u0019\u001a\\\u0006p@H\t_\u0018\u001cr\u001bL\u0007Fp\u0018J\u0012\u0000A\u001b\u001bN\u0018C\u007f";
        objectArray[96] = "W\u0004$?jPR\u0019=>\u0004\u04ccn[.`?J\f\u00181$y";
        objectArray[97] = "\u007f\u0007KaE1,\u0015\u0012\u007f}$q\u0017\u0015j*w!EO\u0006@%wEOmC!}\u0006";
        objectArray[98] = "IT!-\u0003PS\tzv{\u0001TU'y,V\n\u0002\u007f\u0015\u0014\u0012\u000f_{nG\u0000VA";
        objectArray[99] = "iQ&7\u0018q%W\"8xl:\u0010\u00116\u0003{3\u0005,\t\u0011g*\u0001]nHxf\rmh\u0011;<l";
        objectArray[100] = "e3O=D\u0006'\"\n= $\u0003\rlQ\u001b\u001d%$P1Y\f`$";
        objectArray[101] = "v\u0018J-4\u0014cP\u00060OV~\u0005\u0013/\"qa\u0015\u0013/.L`i\u0001+\u007fTa\b\u0017\"2\u0014\u0006Y\u00100tIo\u0004\bn.+";
        objectArray[102] = "In\"<\b\u0007Cn.se[A)-%\ti\u0016dpzY>\u0011:*}[U\u0012> >e";
        objectArray[103] = "]\u0000\u0001L]K\u001e\u001fE\n,R\n\u0012f\u0016WH\r\u000f\\\u0016PXgPT\rFP\r\u001e[\u0015L)]\u0000\u0001L]K\u001e\u001fE\n,";
        objectArray[104] = "\u0018aPh1\u001a\u001a?Rv\nPJ?O\u007fvG]\u000bCxvKA?U\u00045PM>\\ol\u0011I6.4`I\u001c2Gix\u0017FP";
        objectArray[105] = "\u0017T\u0006*\u0001\u0000\u0017\\\u001ahs\n\u0005\u0011 6\u000f\f\u0014\f\u001d76\f\u000e\u0004\u0015<\te\u0018\u001cJ/\bZ\rT\u00062s";
        objectArray[106] = "B#\u0005M[fN\"\u0001A2rL3(FVym.\u001dS[{J\"fR\u000b&K=W]OqXO";
        objectArray[107] = "\\jhe\u001cj\u001e{-exR.ZPD$\n\\jhe\u001cj\u001e{-e";
        objectArray[108] = "n\u001bc!\u00043c\u0016,+9$i\np:9nn\u0012&$P3vL|F";
        objectArray[109] = "1N)\u007f\u0016Us_l\u007fryGq\u001bBr\u000eqN>w\u0012L`\u000b>";
        objectArray[110] = "\u0014^p\bCT\u0011Ci\t-\u014e-\u0005)\u0015M__I/\u0011B";
        objectArray[111] = "Y'\u0007&\u0019M\u001b6B&}J\u00180\u001d,\u0014Ib$\f+@\u0016\u00126\u0002w\u0016-";
        objectArray[112] = "*:\u001b\u0014W*c2\u0016\u00189\u01b9Xy\u0011ZFp9o\u0018\u0017\u0006\u0017%;R\u0000K&*\u007f\u0005\u00139";
        objectArray[113] = "\u0010G5)m\u0011CUl7U\u0004\u001eWk\"\u0002QN\u00063N0\t\u0018Sw+%Z\u001b^";
        objectArray[114] = "f\"gJrk50>TJud#=J&G3df\u0014z\u0010b3#I0`w\"e\u0010J";
        objectArray[115] = "6*cah8t;&a\f5t,qiwXo``}|=h,zv\feb6'3gff<d\r";
        objectArray[116] = "XX\tz[\u0018]E\u0010{5\u042ea\u0004\bxS\u001d\n\u0001\u0015aR";
        objectArray[117] = ":FO6\u0017OiT\u0016(/Q8G\u00156Ccj\u0001Jn/O-\u000b\n6NY$FJQ\u001f^6\u0000\u00178BFhZu";
        objectArray[118] = "wO\u0006;<ErR\u001f:R\u04c2NW\u0004`5J'\u001a\u0000&)";
        objectArray[119] = "N}\u00001\u0012E\u000f-\u000e$mKE\u0018\u000b4\u0002NS(lf\u0002M\u0001z\u0007e\u0006GBD";
        objectArray[120] = "\u0000\u000f4O\u0002 S\u001dmQ:5\u000e\u001fjDm`QI5\u0011:f\u0000\u00151\u0016Qe\u0004\u001fr";
        objectArray[121] = "Q_,w\u0012\u0010\u0010@1(m\u0011D2!t\u000fLW\r;)T\u0017";
        Object[] objectArray2 = objectArray;
        objectArray[122] = "a\u000eb\u001d\u0016\u007fa\u0006~_dusKE\u000b\u001edsME\u001a\rfs7g\bT#'\u0006p\r\u001bs\u001e";
    }

    private static Class calcClass_756(long l, long l2) {
        Class<?> clazz = null;
        int n = LivingEntityUtil2.calcInt_1038(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LivingEntityUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2268(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2269(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2270(long l, long l2) {
        int n = LivingEntityUtil2.calcInt_1038(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = LivingEntityUtil2.calcClass_756(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LivingEntityUtil2.calcClass_756(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LivingEntityUtil2.calcField_2268(clazz3, string2, clazz2)) != null) {
                    LivingEntityUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LivingEntityUtil2.calcField_2269(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LivingEntityUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LivingEntityUtil2.calcClass_756(1957062137187880L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2268(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2269(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2270(long l, long l2) {
        int n = LivingEntityUtil2.calcInt_1038(l, l2);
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
                clazz3 = LivingEntityUtil2.calcClass_756(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LivingEntityUtil2.calcClass_756(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LivingEntityUtil2.calcMethod_2268(clazz, string, clazz2, n2, classArray2)) != null) {
                        LivingEntityUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LivingEntityUtil2.calcClass_756(1957062137187880L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LivingEntityUtil2.calcMethod_2269(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LivingEntityUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LivingEntityUtil2.calcClass_756(1957062137187880L, 0L);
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

    private static MethodHandle calcMethodHandle_756(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == 'g' || c == '\u00da' || c == '\u00c8') {
                field = LivingEntityUtil2.calcField_2270(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00da' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LivingEntityUtil2.calcMethod_2270(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1049(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LivingEntityUtil2.calcMethodHandle_756(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1191(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LivingEntityUtil2.class, "calcObject_1048", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LivingEntityUtil2.class, "calcObject_1049", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

