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
import net.minecraft.world.entity.player.Input;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundPaddleBoatPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundPlayerInputPacket;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.BoatFlyMode;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ServerboundPaddleBoatPacketUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting_1;
    private long longValue;
    private final NumberSetting<Integer> numberSetting_1;
    private final NumberSetting<Float> numberSetting_2;
    private final Timer timer;
    private final NumberSetting<Float> numberSetting_3;
    private final NumberSetting<Float> numberSetting_4;
    private final NumberSetting<Integer> numberSetting_5;
    private final Timer timer_1;
    public final BooleanSetting booleanSetting_2;
    private final NumberSetting<Integer> numberSetting_6;
    private final Timer timer_2;
    private int intValue;
    private int intValue_1;
    private final BooleanSetting booleanSetting_3;
    private final NumberSetting<Float> numberSetting_7;
    private final EnumSetting<BoatFlyMode> enumSetting;
    public static ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil;
    private boolean boolValue;
    private final BooleanSetting booleanSetting_4;
    private final NumberSetting<Integer> numberSetting_8;
    private boolean boolValue_1;
    private final Timer timer_3;
    private final BooleanSetting booleanSetting_5;
    private int intValue_2;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final long longValue_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void onDisable() {
    }

    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block0: {
            Object object2;
            long l = longValue_1 ^ 0x470F9E3A60DFL;
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil = object2;
            object2 = object;
            object = serverboundPaddleBoatPacketUtil;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            object2 = ((Entity)class_7462).method_49694();
            if (!((Boolean)((ServerboundPaddleBoatPacketUtil)object).booleanSetting_5.getValue()).booleanValue() || object2 == null) break block0;
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            ServerboundPaddleBoatPacket class_28362 = new ServerboundPaddleBoatPacket((3 & 4) != 0, (2 & 5) != 0);
            ClientPacketListener TrapezoidHeight = ChatTypeDecoration.connection;
            ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28362);
            Minecraft SaveAllCommand = Globals.Minecraft;
            LocalPlayer class_7464 = SaveAllCommand.player;
            Object object3 = object2;
            Object object4 = object2;
            Object object5 = object2;
            Object object6 = object2;
            ServerboundMoveVehiclePacket class_28332 = new ServerboundMoveVehiclePacket(((Entity)object3).method_73189(), ((Entity)object4).method_36454(), ((Entity)object5).method_36455(), ((Entity)object6).method_24828());
            ClientPacketListener VeryBiasedToBottomHeight = class_7464.connection;
            ((ClientCommonPacketListenerImpl)VeryBiasedToBottomHeight).method_52787((Packet)class_28332);
            Minecraft class_3105 = Globals.Minecraft;
            LocalPlayer class_7465 = class_3105.player;
            InteractionHand class_12682 = InteractionHand.OFF_HAND;
            boolean bl = 5 >> 3;
            Object object7 = object2;
            ServerboundInteractPacket class_28242 = ServerboundInteractPacket.method_34207((Entity)((Entity)object7), (boolean)bl, (InteractionHand)class_12682);
            ClientPacketListener NoopRenderer = class_7465.connection;
            ((ClientCommonPacketListenerImpl)NoopRenderer).method_52787((Packet)class_28242);
            Minecraft SaveOffCommand = Globals.Minecraft;
            LocalPlayer class_7466 = SaveOffCommand.player;
            int n = ((ServerboundPaddleBoatPacketUtil)object).intValue_2;
            ((ServerboundPaddleBoatPacketUtil)object).intValue_2 = n + (3 & 5);
            ServerboundAcceptTeleportationPacket class_27932 = new ServerboundAcceptTeleportationPacket(n);
            ClientPacketListener class_6345 = class_7466.connection;
            ((ClientCommonPacketListenerImpl)class_6345).method_52787((Packet)class_27932);
        }
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send object) {
        block13: {
            net.minecraft.world.entity.player.Input class_101852;
            net.minecraft.world.entity.player.Input class_101853;
            block15: {
                boolean bl;
                Setting[] settingArray;
                block14: {
                    long l;
                    block12: {
                        block8: {
                            block9: {
                                block11: {
                                    int n;
                                    block10: {
                                        l = longValue_1 ^ 0x53778A4FD153L;
                                        settingArray = ElytraFly.getSettingArray_18();
                                        ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil = class_101853;
                                        class_101853 = object;
                                        object = serverboundPaddleBoatPacketUtil;
                                        Minecraft class_3102 = Globals.Minecraft;
                                        LocalPlayer class_7462 = class_3102.player;
                                        if (((Entity)class_7462).method_49694() == null) {
                                            return;
                                        }
                                        bl = class_101853.getPacket() instanceof ServerboundPaddleBoatPacket;
                                        if (settingArray == null) break block8;
                                        if (!bl) break block9;
                                        n = ((ServerboundPaddleBoatPacketUtil)object).intValue;
                                        if (settingArray == null) break block10;
                                        if (n > 0) break block11;
                                        n = ((Boolean)((ServerboundPaddleBoatPacketUtil)object).booleanSetting_5.getValue()).booleanValue() ? 1 : 0;
                                    }
                                    if (n != 0) {
                                        class_101853.setCancelled(5 >> 2);
                                    }
                                }
                                return;
                            }
                            bl = (Boolean)((ServerboundPaddleBoatPacketUtil)object).booleanSetting.getValue();
                        }
                        if (settingArray == null) break block12;
                        if (!bl) break block13;
                        long cfr_ignored_0 = 0x6B16919E90936894L ^ l;
                        bl = InputConstants.method_15987((Window)Globals.Minecraft.method_22683(), (int)342);
                    }
                    if (settingArray == null) break block14;
                    if (bl) break block13;
                    long cfr_ignored_1 = 0x244C4BF4794B26E2L ^ l;
                    bl = InputConstants.method_15987((Window)Globals.Minecraft.method_22683(), (int)346);
                }
                if (bl) break block13;
                class_101852 = class_101853 = class_101853.getPacket();
                if (settingArray == null) break block15;
                if (!(class_101852 instanceof ServerboundPlayerInputPacket)) break block13;
                class_101852 = class_101853;
            }
            ServerboundPlayerInputPacket class_28512 = (ServerboundPlayerInputPacket)class_101852;
            class_101853 = class_28512.input();
            ((IMixinServerboundPlayerInputPacket)class_28512).setInput(new InputBuilder(class_101853).shift((3 ^ 3) != 0).build());
        }
    }

    public void setclass_4587(PoseStack class_45872) {
        block3: {
            float f;
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil;
            block2: {
                ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil2;
                long l = longValue_1 ^ 0xE637105B4A4L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                serverboundPaddleBoatPacketUtil = serverboundPaddleBoatPacketUtil2 = this;
                if (settingArray == null) break block2;
                if (!serverboundPaddleBoatPacketUtil.boolValue) break block3;
                serverboundPaddleBoatPacketUtil = serverboundPaddleBoatPacketUtil2.numberSetting_2.getValue();
            }
            float f2 = f = ((Float)((Object)serverboundPaddleBoatPacketUtil)).floatValue();
            class_45872.method_22905(f2, f2, f2);
        }
    }

    @Subscribe
    private void setEventMoveMount(EventMove$Mount eventMove$Mount) {
        ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil;
        double d;
        Object object;
        block12: {
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil2;
            block14: {
                Object object2;
                block15: {
                    boolean bl;
                    block13: {
                        Setting[] settingArray;
                        block10: {
                            PlayerInput playerInput;
                            block11: {
                                block9: {
                                    block8: {
                                        ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil3;
                                        int n;
                                        block7: {
                                            long l = longValue_1 ^ 0x382470752F12L;
                                            serverboundPaddleBoatPacketUtil2 = object;
                                            EventMove$Mount eventMove$Mount2 = eventMove$Mount;
                                            object = eventMove$Mount2.getEntity();
                                            settingArray = ElytraFly.getSettingArray_18();
                                            playerInput = PlayerUtils.getInput();
                                            n = ((Boolean)serverboundPaddleBoatPacketUtil2.booleanSetting_2.getValue()).booleanValue();
                                            if (settingArray == null) break block7;
                                            if (n != 0) {
                                                Minecraft class_3102 = Globals.Minecraft;
                                                LocalPlayer class_7462 = class_3102.player;
                                                float f = ((Entity)class_7462).method_36454();
                                                ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil4 = object;
                                                ((Entity)serverboundPaddleBoatPacketUtil4).method_36456(f);
                                            }
                                            eventMove$Mount.setMotion(Vec3.ZERO);
                                            serverboundPaddleBoatPacketUtil3 = serverboundPaddleBoatPacketUtil2;
                                            if (settingArray == null) break block8;
                                            n = serverboundPaddleBoatPacketUtil3.intValue;
                                        }
                                        if (n <= 0) break block9;
                                        serverboundPaddleBoatPacketUtil3 = serverboundPaddleBoatPacketUtil2;
                                    }
                                    serverboundPaddleBoatPacketUtil3.intValue -= 4 ^ 5;
                                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                    InteractionHand class_12682 = InteractionHand.OFF_HAND;
                                    boolean bl2 = 5 >> 3;
                                    Object object3 = object;
                                    ServerboundInteractPacket class_28242 = ServerboundInteractPacket.method_34207((Entity)((Entity)object3), (boolean)bl2, (InteractionHand)class_12682);
                                    ClientPacketListener TrapezoidHeight = ChatTypeDecoration.connection;
                                    ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28242);
                                    return;
                                }
                                d = 0.0;
                                bl = playerInput.jumping();
                                if (settingArray == null) break block10;
                                if (!bl) break block11;
                                d = ((Float)serverboundPaddleBoatPacketUtil2.numberSetting_3.getValue()).floatValue();
                                serverboundPaddleBoatPacketUtil = serverboundPaddleBoatPacketUtil2;
                                break block12;
                            }
                            bl = playerInput.sneaking();
                        }
                        if (settingArray == null) break block13;
                        if (!bl) break block14;
                        object2 = (Boolean)serverboundPaddleBoatPacketUtil2.booleanSetting.getValue();
                        if (settingArray == null) break block15;
                        bl = (Boolean)object2;
                    }
                    if (!bl) break block14;
                    object2 = serverboundPaddleBoatPacketUtil2.numberSetting_3.getValue();
                }
                d = -((Float)object2).floatValue();
            }
            serverboundPaddleBoatPacketUtil = serverboundPaddleBoatPacketUtil2;
        }
        object = PlayerUtils.getDirectionalSpeed(((Float)serverboundPaddleBoatPacketUtil.numberSetting_7.getValue()).floatValue());
        eventMove$Mount.setMotion((double)object[3 ^ 3], d, (double)object[3 & 5]);
    }

    public ServerboundPaddleBoatPacketUtil() {
        block0: {
            long l = longValue_1 ^ 0x2AEBF175C41CL;
            long cfr_ignored_0 = 0x1F297D0A9813C26EL ^ l;
            long cfr_ignored_1 = 0x3BC7883930D9D927L ^ l;
            super("BoatFly", "Fly with boats", ModuleCategory.MOVEMENT);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil = this;
            long cfr_ignored_2 = 0x771B8C19599870E8L ^ l;
            this.numberSetting_7 = new NumberSetting<Float>("Speed", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).incremental(0.1);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil2 = this;
            long cfr_ignored_3 = 0x418BF5FBEC79AB99L ^ l;
            serverboundPaddleBoatPacketUtil.numberSetting_3 = new NumberSetting<Float>("Vertical", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).incremental(0.1);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil3 = this;
            long cfr_ignored_4 = 0x2CAEBCE369CE734FL ^ l;
            this.booleanSetting_2 = new BooleanSetting("FixYaw", (2 ^ 3) != 0);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil4 = this;
            long cfr_ignored_5 = 0x198A76DA97FE180EL ^ l;
            this.booleanSetting = new BooleanSetting("Duck", (2 & 5) != 0);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil5 = this;
            long cfr_ignored_6 = 0xED990F711BB4F32L ^ l;
            this.booleanSetting_5 = new BooleanSetting("NCP", (3 ^ 3) != 0);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil6 = this;
            long cfr_ignored_7 = 0x3CD01CB2211BC023L ^ l;
            long cfr_ignored_8 = 0x2FF19300A66E3E13L ^ l;
            long cfr_ignored_9 = 0x6AFE2CA55929F19L ^ l;
            this.numberSetting_8 = new NumberSetting<Integer>("TicksToPause", 10, 5 >> 3, 20);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil7 = this;
            long cfr_ignored_10 = 0x1A8065831D11700FL ^ l;
            this.numberSetting_5 = new NumberSetting<Integer>("ConsecutiveLagBacks", 5 >> 3, 3 & 4, 5);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil8 = this;
            long cfr_ignored_11 = 0x1F1BEAA07C821CB9L ^ l;
            this.booleanSetting_3 = new BooleanSetting("AntiKick", (3 & 5) != 0);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil9 = this;
            long cfr_ignored_12 = 0x3620EB84461125F3L ^ l;
            this.enumSetting = new EnumSetting<BoatFlyMode>("Mode", BoatFlyMode.GLIDE);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil10 = this;
            long cfr_ignored_13 = 0x345EF44ECFE186A2L ^ l;
            this.numberSetting_4 = ((NumberSetting)new NumberSetting<Float>("Glide", Float.valueOf(0.1f), Float.valueOf(0.0f), Float.valueOf(5.0f)).setVisibility(() -> {
                long l = longValue_1 ^ 0x26D8A5BBF10EL;
                return ((BoatFlyMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)BoatFlyMode.GLIDE);
            })).incremental(0.1);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil11 = this;
            long cfr_ignored_14 = 0x4E87EEDC8BB6ABE3L ^ l;
            this.numberSetting = ((NumberSetting)new NumberSetting<Float>("Offset", Float.valueOf(0.05f), Float.valueOf(0.0f), Float.valueOf(1.0f)).setVisibility(() -> {
                long l = longValue_1 ^ 0x5FDCF0021F58L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                boolean bl = ((BoatFlyMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)BoatFlyMode.GLIDE);
                if (settingArray != null) {
                    if (!bl) {
                        return 5 >> 2;
                    }
                    bl = false;
                }
                return bl;
            })).incremental(0.01);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil12 = this;
            long cfr_ignored_15 = 0xBCD7999E9A61310L ^ l;
            long cfr_ignored_16 = 0x27F453C4CDE9A878L ^ l;
            this.numberSetting_1 = new NumberSetting<Integer>("Frequency", 5, 2 & 5, 20).setVisibility(() -> {
                long l = longValue_1 ^ 0x6DA730177265L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                boolean bl = ((BoatFlyMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)BoatFlyMode.GLIDE);
                if (settingArray != null) {
                    if (!bl) {
                        return 5 >> 2;
                    }
                    bl = false;
                }
                return bl;
            });
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil13 = this;
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil14 = this;
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil15 = this;
            long cfr_ignored_17 = 0x3EFEE62FC905C31CL ^ l;
            serverboundPaddleBoatPacketUtil15.booleanSetting_1 = new BooleanSetting("Ascending", 5 >> 2);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil16 = this;
            long cfr_ignored_18 = 0x409E08B35306DE57L ^ l;
            long cfr_ignored_19 = 0x14A41F28077E4258L ^ l;
            long cfr_ignored_20 = 0x27F453C4CDE9A878L ^ l;
            serverboundPaddleBoatPacketUtil14.numberSetting_6 = new NumberSetting<Integer>("Frequency", 10, 3 ^ 3, 20);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil17 = this;
            long cfr_ignored_21 = 0xEA24BECEE1C3309L ^ l;
            serverboundPaddleBoatPacketUtil16.booleanSetting_4 = new BooleanSetting("ToggleOnDisconnect", (3 & 4) != 0);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil18 = this;
            long cfr_ignored_22 = 0x15B55FD70F7C13A8L ^ l;
            serverboundPaddleBoatPacketUtil14.numberSetting_2 = new NumberSetting<Float>("BoatScale", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(3.0f)).incremental(0.1);
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil19 = this;
            serverboundPaddleBoatPacketUtil14.timer = new Timer();
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil20 = this;
            serverboundPaddleBoatPacketUtil14.timer_3 = new Timer();
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil21 = this;
            serverboundPaddleBoatPacketUtil13.timer_2 = new Timer();
            serverboundPaddleBoatPacketUtil13.boolValue_1 = 3 >> 2;
            serverboundPaddleBoatPacketUtil13.longValue = System.currentTimeMillis();
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil22 = this;
            this.timer_1 = new Timer();
            this.boolValue = 3 & 4;
            ServerboundPaddleBoatPacketUtil.serverboundPaddleBoatPacketUtil = this;
            Setting[] settingArray = new Setting[2];
            settingArray[2 & 5] = this.numberSetting_8;
            settingArray[3 & 5] = this.numberSetting_5;
            this.booleanSetting_5.addSubSettings(settingArray);
            Setting[] settingArray2 = new Setting[4 ^ 5];
            settingArray2[3 >> 2] = this.numberSetting_6;
            this.booleanSetting_1.addSubSettings(settingArray2);
            Setting[] settingArray3 = new Setting[5];
            settingArray3[3 ^ 3] = this.enumSetting;
            settingArray3[3 >> 1] = this.numberSetting_4;
            settingArray3[2] = this.numberSetting;
            settingArray3[3] = this.numberSetting_1;
            settingArray3[4] = this.booleanSetting_1;
            this.booleanSetting_3.addSubSettings(settingArray3);
            Setting[] settingArray4 = ElytraFly.getSettingArray_18();
            long cfr_ignored_23 = 0x4C633E40E4C331FDL ^ l;
            Setting[] settingArray5 = new Setting[8];
            settingArray5[2 & 5] = this.numberSetting_7;
            settingArray5[2 ^ 3] = this.numberSetting_3;
            settingArray5[2] = this.booleanSetting_2;
            settingArray5[3] = this.booleanSetting;
            settingArray5[4] = this.booleanSetting_5;
            settingArray5[5] = this.booleanSetting_3;
            long cfr_ignored_24 = 0x26C20B6611936D41L ^ l;
            settingArray5[6] = this.booleanSetting_4;
            long cfr_ignored_25 = 0xC805EAE187CC215L ^ l;
            settingArray5[7] = this.numberSetting_2;
            this.registerSettings(settingArray5);
            Setting[] settingArray6 = settingArray4;
            if (!Setting.isEnabled_2549()) break block0;
            ElytraFly.setSettingArray_18(new Setting[2]);
        }
    }

    @Subscribe(priority=-901)
    private void setEventMoveMount_2(EventMove$Mount eventMove$Mount) {
        int n;
        ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil;
        Setting[] settingArray;
        block22: {
            block23: {
                block21: {
                    block20: {
                        PlayerInput playerInput;
                        PlayerInput playerInput2;
                        block19: {
                            block18: {
                                ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil2;
                                block13: {
                                    block14: {
                                        int n2;
                                        block17: {
                                            Vec3 VanillaChestLoot;
                                            block16: {
                                                block15: {
                                                    long l = longValue_1 ^ 0x5686C3A93741L;
                                                    settingArray = ElytraFly.getSettingArray_18();
                                                    serverboundPaddleBoatPacketUtil = playerInput2;
                                                    if (!((Boolean)serverboundPaddleBoatPacketUtil.booleanSetting_3.getValue()).booleanValue()) {
                                                        return;
                                                    }
                                                    playerInput2 = PlayerUtils.getInput();
                                                    VanillaChestLoot = eventMove$Mount.getMotion();
                                                    serverboundPaddleBoatPacketUtil2 = serverboundPaddleBoatPacketUtil;
                                                    if (settingArray == null) break block13;
                                                    if (!((Boolean)serverboundPaddleBoatPacketUtil2.booleanSetting_1.getValue()).booleanValue()) break block14;
                                                    n2 = playerInput2.jumping();
                                                    if (settingArray == null) break block15;
                                                    if (n2 == 0) break block14;
                                                    double d = VanillaChestLoot.y - 0.0;
                                                    n2 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                                }
                                                if (settingArray == null) break block16;
                                                if (n2 < 0) break block14;
                                                ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil3 = serverboundPaddleBoatPacketUtil;
                                                n2 = serverboundPaddleBoatPacketUtil3.timer_3.ticksPassed((Integer)serverboundPaddleBoatPacketUtil3.numberSetting_6.getValue()) ? 1 : 0;
                                            }
                                            if (settingArray == null) break block17;
                                            if (n2 == 0) break block18;
                                            double d = VanillaChestLoot.y - 0.0;
                                            n2 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                        }
                                        if (n2 <= 0) break block18;
                                        playerInput = playerInput2;
                                        eventMove$Mount.setY(-0.05);
                                        serverboundPaddleBoatPacketUtil.timer_3.reset();
                                        break block19;
                                    }
                                    serverboundPaddleBoatPacketUtil2 = serverboundPaddleBoatPacketUtil;
                                }
                                serverboundPaddleBoatPacketUtil2.timer_3.reset();
                            }
                            playerInput = playerInput2;
                        }
                        n = playerInput.jumping();
                        if (settingArray == null) break block20;
                        if (n != 0) break block21;
                        n = playerInput2.sneaking();
                    }
                    if (settingArray == null) break block22;
                    if (n == 0) break block23;
                }
                return;
            }
            n = ((BoatFlyMode)((Object)serverboundPaddleBoatPacketUtil.enumSetting.getValue())).ordinal();
        }
        switch (n) {
            case 0: {
                eventMove$Mount.setY(-((Float)serverboundPaddleBoatPacketUtil.numberSetting_4.getValue()).floatValue());
                return;
            }
            case 1: {
                ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil4 = serverboundPaddleBoatPacketUtil;
                if (settingArray != null) {
                    if (!serverboundPaddleBoatPacketUtil4.timer.ticksPassed((Integer)serverboundPaddleBoatPacketUtil4.numberSetting_1.getValue())) break;
                    eventMove$Mount.setY(-((Float)serverboundPaddleBoatPacketUtil.numberSetting.getValue()).floatValue());
                    serverboundPaddleBoatPacketUtil4 = serverboundPaddleBoatPacketUtil;
                }
                serverboundPaddleBoatPacketUtil4.timer.reset();
                return;
            }
            case 2: {
                ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil7 = serverboundPaddleBoatPacketUtil;
                serverboundPaddleBoatPacketUtil7 = serverboundPaddleBoatPacketUtil7;
                serverboundPaddleBoatPacketUtil7 = serverboundPaddleBoatPacketUtil5;
                if (settingArray != null) {
                    if (!serverboundPaddleBoatPacketUtil6.timer.ticksPassed((Integer)serverboundPaddleBoatPacketUtil7.numberSetting_1.getValue())) break;
                    ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil7 = serverboundPaddleBoatPacketUtil;
                    serverboundPaddleBoatPacketUtil7 = serverboundPaddleBoatPacketUtil7;
                    serverboundPaddleBoatPacketUtil7 = serverboundPaddleBoatPacketUtil8;
                }
                int n3 = serverboundPaddleBoatPacketUtil6.boolValue_1;
                if (settingArray != null) {
                    n3 = n3 == 0 ? 5 >> 2 : 0;
                }
                serverboundPaddleBoatPacketUtil7.boolValue_1 = n3;
                float f = ((Float)serverboundPaddleBoatPacketUtil.numberSetting.getValue()).floatValue();
                int n4 = serverboundPaddleBoatPacketUtil.boolValue_1;
                if (settingArray != null) {
                    n4 = n4 != 0 ? 3 & 5 : -1;
                }
                eventMove$Mount.setY(f * (float)n4);
                serverboundPaddleBoatPacketUtil.timer.reset();
            }
        }
    }

    @Subscribe(stage=Stage.ALL)
    private void setEventRenderEntity(EventRenderEntity object) {
        block4: {
            long l = longValue_1 ^ 0x2142691CEA38L;
            Setting[] settingArray = ElytraFly.getSettingArray_18();
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil = object2;
            Object object2 = object;
            object = serverboundPaddleBoatPacketUtil;
            Object object3 = object2;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            Entity class_12972 = ((Entity)class_7462).method_49694();
            Entity class_12973 = ((EventRenderEntity)object3).getEntity();
            boolean bl = class_12973.equals((Object)class_12972);
            if (settingArray != null) {
                if (!bl) {
                    return;
                }
                bl = ((EventRenderEntity)object2).getStage().equals((Object)Stage.PRE);
            }
            if (settingArray != null) {
                if (bl) {
                    ((ServerboundPaddleBoatPacketUtil)object).boolValue = 4 ^ 5;
                    return;
                }
                bl = ((EventRenderEntity)object2).getStage().equals((Object)Stage.POST);
            }
            if (!bl) break block4;
            ((ServerboundPaddleBoatPacketUtil)object).boolValue = 3 ^ 3;
        }
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue_1 ^ 0x24371BD68FE2L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil = object3;
                Object object3 = object;
                object2 = object = serverboundPaddleBoatPacketUtil;
                if (settingArray == null) break block2;
                if (!((Boolean)((ServerboundPaddleBoatPacketUtil)object2).booleanSetting_4.getValue()).booleanValue()) break block3;
                object2 = object;
            }
            ((ToggleableModule)object2).toggle();
        }
    }

    @Override
    public void onEnable() {
        long l = longValue_1 ^ 0x17799EE418CL;
        this.intValue_1 = 3 >> 2;
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block27: {
            block34: {
                Timer timer;
                block33: {
                    ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil;
                    ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil2;
                    Setting[] settingArray;
                    block32: {
                        block29: {
                            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil3;
                            int n;
                            block30: {
                                block31: {
                                    block28: {
                                        block26: {
                                            block18: {
                                                block19: {
                                                    block21: {
                                                        block25: {
                                                            ClientboundPlayerPositionPacket class_27082;
                                                            block24: {
                                                                ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil4;
                                                                int n2;
                                                                block23: {
                                                                    block22: {
                                                                        block20: {
                                                                            block17: {
                                                                                block16: {
                                                                                    Object object;
                                                                                    block15: {
                                                                                        long l = longValue_1 ^ 0x5DBD9171F155L;
                                                                                        settingArray = ElytraFly.getSettingArray_18();
                                                                                        serverboundPaddleBoatPacketUtil2 = serverboundPaddleBoatPacketUtil5;
                                                                                        Minecraft class_3102 = Globals.Minecraft;
                                                                                        LocalPlayer class_7462 = class_3102.player;
                                                                                        ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil5 = ((Entity)class_7462).method_49694();
                                                                                        object = serverboundPaddleBoatPacketUtil5;
                                                                                        if (settingArray == null) break block15;
                                                                                        if (object == null) break block16;
                                                                                        object = serverboundPaddleBoatPacketUtil2.booleanSetting_5.getValue();
                                                                                    }
                                                                                    if (((Boolean)object).booleanValue()) break block17;
                                                                                }
                                                                                return;
                                                                            }
                                                                            Packet<?> class_25962 = eventPacket$Receive.getPacket();
                                                                            n = class_25962 instanceof ClientboundPlayerPositionPacket;
                                                                            if (settingArray == null) break block18;
                                                                            if (n == 0) break block19;
                                                                            class_27082 = (ClientboundPlayerPositionPacket)class_25962;
                                                                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                                                                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                                                            n2 = ((LivingEntity)ChatTypeDecoration).method_5805();
                                                                            if (settingArray == null) break block20;
                                                                            if (n2 == 0) break block21;
                                                                            Minecraft SaveAllCommand = Globals.Minecraft;
                                                                            Minecraft class_3105 = Globals.Minecraft;
                                                                            LocalPlayer class_7464 = class_3105.player;
                                                                            BlockPos class_23382 = ((Entity)class_7464).method_24515();
                                                                            ClientLevel NarrationElementOutput = SaveAllCommand.level;
                                                                            n2 = ((Level)NarrationElementOutput).method_8477(class_23382) ? 1 : 0;
                                                                        }
                                                                        if (settingArray == null) break block22;
                                                                        if (n2 == 0) break block21;
                                                                        n2 = Globals.Minecraft.screen instanceof LevelLoadingScreen;
                                                                    }
                                                                    if (settingArray == null) break block23;
                                                                    if (n2 != 0) break block21;
                                                                    serverboundPaddleBoatPacketUtil4 = serverboundPaddleBoatPacketUtil2;
                                                                    if (settingArray == null) break block24;
                                                                    n2 = serverboundPaddleBoatPacketUtil4.intValue_2;
                                                                }
                                                                if (n2 > 0) break block25;
                                                                serverboundPaddleBoatPacketUtil4 = serverboundPaddleBoatPacketUtil2;
                                                            }
                                                            serverboundPaddleBoatPacketUtil4.intValue_2 = class_27082.id();
                                                            return;
                                                        }
                                                        eventPacket$Receive.setCancelled((4 ^ 5) != 0);
                                                    }
                                                    return;
                                                }
                                                n = eventPacket$Receive.getPacket() instanceof ClientboundMoveVehiclePacket;
                                            }
                                            if (settingArray == null) break block26;
                                            if (n == 0) break block27;
                                            n = (Integer)serverboundPaddleBoatPacketUtil2.numberSetting_5.getValue();
                                        }
                                        if (settingArray == null) break block28;
                                        if (n == 0) break block29;
                                        serverboundPaddleBoatPacketUtil2.intValue_1 += 3 >> 1;
                                        long l = System.currentTimeMillis() - serverboundPaddleBoatPacketUtil2.longValue - longValue_2;
                                        n = l == 0L ? 0 : (l < 0L ? -1 : 1);
                                    }
                                    serverboundPaddleBoatPacketUtil3 = serverboundPaddleBoatPacketUtil2;
                                    if (settingArray == null) break block30;
                                    serverboundPaddleBoatPacketUtil = serverboundPaddleBoatPacketUtil3;
                                    if (n <= 0) break block31;
                                    serverboundPaddleBoatPacketUtil.longValue = System.currentTimeMillis();
                                    serverboundPaddleBoatPacketUtil = serverboundPaddleBoatPacketUtil2;
                                    if (settingArray != null) break block32;
                                }
                                n = serverboundPaddleBoatPacketUtil.intValue_1;
                                serverboundPaddleBoatPacketUtil3 = serverboundPaddleBoatPacketUtil2.numberSetting_5.getValue();
                            }
                            if (n > (Integer)((Object)serverboundPaddleBoatPacketUtil3)) {
                                serverboundPaddleBoatPacketUtil2.intValue = (Integer)serverboundPaddleBoatPacketUtil2.numberSetting_8.getValue();
                                return;
                            }
                        }
                        serverboundPaddleBoatPacketUtil = serverboundPaddleBoatPacketUtil2;
                    }
                    timer = serverboundPaddleBoatPacketUtil.timer_2;
                    if (settingArray == null) break block33;
                    if (!timer.passed(650.0)) break block34;
                    Minecraft SaveOffCommand = Globals.Minecraft;
                    LocalPlayer class_7465 = SaveOffCommand.player;
                    ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil6 = serverboundPaddleBoatPacketUtil5;
                    ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil7 = serverboundPaddleBoatPacketUtil5;
                    ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil8 = serverboundPaddleBoatPacketUtil5;
                    ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil9 = serverboundPaddleBoatPacketUtil5;
                    ServerboundMoveVehiclePacket class_28332 = new ServerboundMoveVehiclePacket(((Entity)serverboundPaddleBoatPacketUtil6).method_73189(), ((Entity)serverboundPaddleBoatPacketUtil7).method_36454(), ((Entity)serverboundPaddleBoatPacketUtil8).method_36455(), ((Entity)serverboundPaddleBoatPacketUtil9).method_24828());
                    ClientPacketListener TrapezoidHeight = class_7465.connection;
                    ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28332);
                    serverboundPaddleBoatPacketUtil2.intValue = (Integer)serverboundPaddleBoatPacketUtil2.numberSetting_8.getValue();
                    timer = serverboundPaddleBoatPacketUtil2.timer_2;
                }
                timer.reset();
                return;
            }
            eventPacket$Receive.setCancelled((3 & 5) != 0);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block24: {
            block23: {
                block22: {
                    block21: {
                        block20: {
                            ServerboundPaddleBoatPacketUtil.longValue_1 = VectorUtil.calcUtil3_2(-4710254973423661466L, -6250223514076834972L, MethodHandles.lookup().lookupClass()).calcLong_10(79410393676436L);
                            ServerboundPaddleBoatPacketUtil.listOfObject = new Object[156];
                            ServerboundPaddleBoatPacketUtil.listOfString_2 = new String[156];
                            ServerboundPaddleBoatPacketUtil.doVoid_882();
                            ServerboundPaddleBoatPacketUtil.map = new HashMap<K, V>(13);
                            var16 = ServerboundPaddleBoatPacketUtil.longValue_1 ^ 75763080359070L;
                            var18_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                v2 = v2;
                                v2[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[18];
                            var23_4 = 0;
                            var22_5 = "D!\u00e4\u0000\u00e3\u001e\u00a2\u0014\u00b3\u00f1w\u00d5\u00ac\u00c3\u00edL c \u00afn\u00d2\u00f2\u00fc\u008cX\u00f3:\u0002\u00b9\u00c3\u00c7\u00e7 Q\u00d8\u00de\u0093\u00b5.>\u0019\u009e q\u00f4;hv\u0010R\u0004\u00a1\u00a1\u0089\u008f6\u00b4\u0017\u00b6\u00ce\u008f!\u0018\u00f7\u00d2\u0010\u00bf\u00cd\u00ef\u0098k\u00c6K\u007f\u009c\u00a5\u00b3\u00eb\u00c1\u00f2\u0006a\u0010a \u00a6\u001cMk\u0080\u0091l\"\u0007\u0016D]\u0010d\u0010\u008e\u00bfS6\u00c2\u00f8_\u00c0\u00e4b\u008a+\u00b1\u000b8\u00a2\u0010q\u00d0'\u000eV\u009e{\u00d0\u00b0\u00ad\u0019\u00d4)\u00f1\u000b5\u0010\u000e\u00a9\u009e\u00bb\u00f4CT\u00c7'd\u00abk\u00df\u0080j](Rp\t\u00c1<.\u00aeF\u0095\u00d5\u001b\u001b\u0090\u00e2\u001b\u00ba\u00d8X\u0002\u008e\u00a7\u0014\u0006\u009fDU\u0006\u0013\u008e\u00f9\u00a5\u00afq\t\u00c0\u008c\u0093\u0090Qd\u0018\u0095\u00d9\u00e9\u00dd\b\u0089k\u009f\u00e5\u00f8%\u00d9+\u0085\u00ab\u007f\u009e\u0089\u00e7z\u009d\u00e1\u00ce>\u00184s\u00da$\u007f\u00a8\u00bf\u00acwxV\u009a\u00a1\u00c3\u00b3\u0091\u00ac\u00ab\u00f0mS\u0003\u009d\u00b9 E$\u00f8\u0014y\u0081\u00feZ\u00b4\u00b2I\u00c8\u00dd\u00c0\u0018\u00bd\u0016X\u00fc\u0090\u00cb\rn\u00a5;pN\u00acml\fD T&\n\u0095\u00e5,\u001e\u0003N\u00af\u00af\u00aa\u00eb\u00fb\u0096Yv]\u00e4\u0097\u00a2mc\u0004\u0087\u00f0\u00c9!\u00a4\n\u000b\u00fa(\u0096\u00fe\u00d3Y\u00bf\u00c0\u00ac\u00bc\u0096\u00bfi\u00bb\u00b5\u0095LUm\ry\u00dd\u00a9\u0005\u00f0i\u0092\u00fe#x[\u00ec\u0099\u00c1\u0090W*\u009f\u007f\u00a1\u00ad^ \u001eC\u00b6\u00aaBl6\u00f4\u00cc6\u00bal\u0017\t\u000ey'\u00a2\u0002\u0018\u00f4\u00c7v\u0095\u00cb\u00e8\u00dc\u00ec\u00f3\u00d0\u00d3&\u0010\u00d7\u00c4\u00b9:\u009f\u009d\u00daM\u0007Y\u00c3\u0005\u00ffg{\u00d7";
                            var24_6 = "D!\u00e4\u0000\u00e3\u001e\u00a2\u0014\u00b3\u00f1w\u00d5\u00ac\u00c3\u00edL c \u00afn\u00d2\u00f2\u00fc\u008cX\u00f3:\u0002\u00b9\u00c3\u00c7\u00e7 Q\u00d8\u00de\u0093\u00b5.>\u0019\u009e q\u00f4;hv\u0010R\u0004\u00a1\u00a1\u0089\u008f6\u00b4\u0017\u00b6\u00ce\u008f!\u0018\u00f7\u00d2\u0010\u00bf\u00cd\u00ef\u0098k\u00c6K\u007f\u009c\u00a5\u00b3\u00eb\u00c1\u00f2\u0006a\u0010a \u00a6\u001cMk\u0080\u0091l\"\u0007\u0016D]\u0010d\u0010\u008e\u00bfS6\u00c2\u00f8_\u00c0\u00e4b\u008a+\u00b1\u000b8\u00a2\u0010q\u00d0'\u000eV\u009e{\u00d0\u00b0\u00ad\u0019\u00d4)\u00f1\u000b5\u0010\u000e\u00a9\u009e\u00bb\u00f4CT\u00c7'd\u00abk\u00df\u0080j](Rp\t\u00c1<.\u00aeF\u0095\u00d5\u001b\u001b\u0090\u00e2\u001b\u00ba\u00d8X\u0002\u008e\u00a7\u0014\u0006\u009fDU\u0006\u0013\u008e\u00f9\u00a5\u00afq\t\u00c0\u008c\u0093\u0090Qd\u0018\u0095\u00d9\u00e9\u00dd\b\u0089k\u009f\u00e5\u00f8%\u00d9+\u0085\u00ab\u007f\u009e\u0089\u00e7z\u009d\u00e1\u00ce>\u00184s\u00da$\u007f\u00a8\u00bf\u00acwxV\u009a\u00a1\u00c3\u00b3\u0091\u00ac\u00ab\u00f0mS\u0003\u009d\u00b9 E$\u00f8\u0014y\u0081\u00feZ\u00b4\u00b2I\u00c8\u00dd\u00c0\u0018\u00bd\u0016X\u00fc\u0090\u00cb\rn\u00a5;pN\u00acml\fD T&\n\u0095\u00e5,\u001e\u0003N\u00af\u00af\u00aa\u00eb\u00fb\u0096Yv]\u00e4\u0097\u00a2mc\u0004\u0087\u00f0\u00c9!\u00a4\n\u000b\u00fa(\u0096\u00fe\u00d3Y\u00bf\u00c0\u00ac\u00bc\u0096\u00bfi\u00bb\u00b5\u0095LUm\ry\u00dd\u00a9\u0005\u00f0i\u0092\u00fe#x[\u00ec\u0099\u00c1\u0090W*\u009f\u007f\u00a1\u00ad^ \u001eC\u00b6\u00aaBl6\u00f4\u00cc6\u00bal\u0017\t\u000ey'\u00a2\u0002\u0018\u00f4\u00c7v\u0095\u00cb\u00e8\u00dc\u00ec\u00f3\u00d0\u00d3&\u0010\u00d7\u00c4\u00b9:\u009f\u009d\u00daM\u0007Y\u00c3\u0005\u00ffg{\u00d7".length();
                            var21_7 = 16;
                            var20_8 = -1;
lbl23:
                            // 2 sources

                            while (true) {
                                v3 = ++var20_8;
                                v4 = var22_5.substring(v3, v3 + var21_7);
                                v5 = -1;
                                break block20;
                                break;
                            }
lbl28:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = ServerboundPaddleBoatPacketUtil.calcString_868(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u0091\t\u00fc\u00b6\u009fq\u00957z\u00d0\u008bL\u00d2\u00bf#\u0002\u00a4\u00b7\u008a\u00df\u00e7\u008aE/\u0018\u00bd70\u0094bop\u00a7Y,r`\u00a4\u00c9\u00b1\u0005\u00cd\u00f3\u00b2?\u009e\u00b7\u00aa\u0081";
                                var24_6 = "\u0091\t\u00fc\u00b6\u009fq\u00957z\u00d0\u008bL\u00d2\u00bf#\u0002\u00a4\u00b7\u008a\u00df\u00e7\u008aE/\u0018\u00bd70\u0094bop\u00a7Y,r`\u00a4\u00c9\u00b1\u0005\u00cd\u00f3\u00b2?\u009e\u00b7\u00aa\u0081".length();
                                var21_7 = 24;
                                var20_8 = -1;
lbl37:
                                // 2 sources

                                while (true) {
                                    v6 = ++var20_8;
                                    v4 = var22_5.substring(v6, v6 + var21_7);
                                    v5 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl42:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = ServerboundPaddleBoatPacketUtil.calcString_868(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var26_9 = var18_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                    ServerboundPaddleBoatPacketUtil.listOfString = var25_3;
                    ServerboundPaddleBoatPacketUtil.listOfString_1 = new String[18];
                    ServerboundPaddleBoatPacketUtil.map_1 = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        v9 = v9;
                        v9[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[9];
                    var8_13 = 0;
                    var9_14 = "\u00e5\u00c2\u009avS|X\u0004\u000b\u00b8\u00fe1\u00d4\u0019\u008d\u0006}\u0088\u00e31\u0090V;Wt\u00eds\u0093: \u0018\u00f1a\u0080\u00ba\u0090\u001d\u00bd\u00c5\u0001\u00dc\u009f\u0092,\u00a9\u00a9T\u0088\u0097\u00cb\u00e1\u00ad\u00f9\u00dd\u00b1\u00ac";
                    var10_15 = "\u00e5\u00c2\u009avS|X\u0004\u000b\u00b8\u00fe1\u00d4\u0019\u008d\u0006}\u0088\u00e31\u0090V;Wt\u00eds\u0093: \u0018\u00f1a\u0080\u00ba\u0090\u001d\u00bd\u00c5\u0001\u00dc\u009f\u0092,\u00a9\u00a9T\u0088\u0097\u00cb\u00e1\u00ad\u00f9\u00dd\u00b1\u00ac".length();
                    var7_16 = 0;
                    while (true) {
                        var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                        v10 = var11_12;
                        v11 = var8_13++;
                        v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[2] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                        v13 = -1;
                        break block22;
                        break;
                    }
lbl81:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "\u0006n\u00a17$\u00f8/\u00e8\u001d\u00c5\u00e3j8\u00d6\u00c6[";
                        var10_15 = "\u0006n\u00a17$\u00f8/\u00e8\u001d\u00c5\u00e3j8\u00d6\u00c6[".length();
                        var7_16 = 0;
                        while (true) {
                            var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                            v10 = var11_12;
                            v11 = var8_13++;
                            v12 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[2] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                            v13 = 0;
                            break block22;
                            break;
                        }
                        break;
                    }
lbl94:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        break block23;
                        break;
                    }
                }
                var13_18 = v12;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                v14 = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[2] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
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
            ServerboundPaddleBoatPacketUtil.listOfLong = var11_12;
            ServerboundPaddleBoatPacketUtil.listOfInteger = new Integer[9];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl121:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = -1243705491808864289L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ServerboundPaddleBoatPacketUtil.longValue_2 = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[2] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        ServerboundPaddleBoatPacketUtil.listOfString[1] = "\u00a3\u00cev`)\u00e6\u00a6\u00ec}\n@0\u00fb\u008c\u00b4x";
        ServerboundPaddleBoatPacketUtil.listOfString[2] = "\u0084\u00d4\"\u0094Du<W";
        ServerboundPaddleBoatPacketUtil.listOfString[12] = "\u00b5\u00dc\u00cc\u00d9\u009b\"|_\u00b5\u0090\u00ff;\u00d87\u00c0f";
        ServerboundPaddleBoatPacketUtil.listOfString_2[5] = "java/lang/Long";
        ServerboundPaddleBoatPacketUtil.listOfString_2[10] = "java/lang/Boolean";
        ServerboundPaddleBoatPacketUtil.listOfString_2[15] = "java/lang/Double";
        ServerboundPaddleBoatPacketUtil.listOfString_2[17] = "java/lang/Integer";
        ServerboundPaddleBoatPacketUtil.listOfString_2[20] = "java/lang/Void";
        ServerboundPaddleBoatPacketUtil.listOfString_2[26] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_414(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_868(byte[] byArray) {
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

    private static String calcString_869(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A37;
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
            ServerboundPaddleBoatPacketUtil.listOfString_1[n2] = ServerboundPaddleBoatPacketUtil.calcString_868(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1090(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ServerboundPaddleBoatPacketUtil.calcString_869(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1241(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1083(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x55C0;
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
            ServerboundPaddleBoatPacketUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1084(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ServerboundPaddleBoatPacketUtil.calcInt_1083(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1242(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1085(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 15;
            case 2 -> 11;
            case 3 -> 24;
            case 4 -> 38;
            case 5 -> 61;
            case 6 -> 17;
            case 7 -> 57;
            case 8 -> 60;
            case 9 -> 31;
            case 10 -> 41;
            case 11 -> 12;
            case 12 -> 1;
            case 13 -> 2;
            case 14 -> 22;
            case 15 -> 54;
            case 16 -> 19;
            case 17 -> 46;
            case 18 -> 59;
            case 19 -> 7;
            case 20 -> 21;
            case 21 -> 8;
            case 22 -> 37;
            case 23 -> 32;
            case 24 -> 18;
            case 25 -> 42;
            case 26 -> 63;
            case 27 -> 25;
            case 28 -> 23;
            case 29 -> 56;
            case 30 -> 40;
            case 31 -> 58;
            case 32 -> 30;
            case 33 -> 20;
            case 34 -> 3;
            case 35 -> 6;
            case 36 -> 35;
            case 37 -> 28;
            case 38 -> 27;
            case 39 -> 10;
            case 40 -> 26;
            case 41 -> 47;
            case 42 -> 62;
            case 43 -> 16;
            case 44 -> 36;
            case 45 -> 34;
            case 46 -> 5;
            case 47 -> 0;
            case 48 -> 39;
            case 49 -> 29;
            case 50 -> 33;
            case 51 -> 44;
            case 52 -> 48;
            case 53 -> 13;
            case 54 -> 53;
            case 55 -> 9;
            case 56 -> 50;
            case 57 -> 14;
            case 58 -> 51;
            case 59 -> 49;
            case 60 -> 55;
            case 61 -> 52;
            case 62 -> 45;
            default -> 43;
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
        ServerboundPaddleBoatPacketUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_882() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "|^\u0006Mu{|^\u0011\u0011ytf\u0015\u0011\u000fyaadEW.";
        objectArray[1] = "V\u0019\r\u0000icV\u0019\u001a\\elLR\u001aBeyK#K\u001d72";
        objectArray[2] = "\"\"~46=\"\"ih:28iiv:'?\u0018;(bc";
        objectArray[3] = "x.7\tb\u0007x. Un\bbe Kn\u001de\u0014q\u0013<";
        objectArray[4] = "\u00005U?\u0007B\u001c/Wc\u001dV\f,\u001cr\u0019^\n)F?\u001cZ\u001f+\u001c\u0450";
        objectArray[5] = Long.TYPE;
        ServerboundPaddleBoatPacketUtil.listOfString_2[5] = "java/lang/Long";
        objectArray[6] = "z \u001c\u007fbsz \u000b#n|`k\u000b=nig\u001a[`?";
        objectArray[7] = "\u0010\u0015`\u0016yZ\f\u000fbJcN\u001c\f)[d]\u001aIt]\u007f[\u0016\t`\u0016XJ\u000b\u0013nVl";
        objectArray[8] = "T2\u0014A\u0017/_=\u0005\u000ev!T6\u0001T";
        objectArray[9] = "s~GT\u000fys~P\b\u0003vi5P\u0016\u0003cnD\u0002OS";
        objectArray[10] = Boolean.TYPE;
        ServerboundPaddleBoatPacketUtil.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "(;[ux\u001e(;L)t\u00112pL7t\u00045\u0001\u0019h-";
        objectArray[12] = "L\u001a H xP\u0000\"\u0014:l@\u0003i\u0005>dF\u00063H3}JF\"\u00107cW\u001bi\b7yT\u00075\r|HU\r)\u0012\u0002l@\u0003\"\u0012";
        objectArray[13] = "K=\u000fBj K=\u0018\u001ef/Qv\u0018\u0000f:V\u0007IY>\u007f";
        objectArray[14] = "\u0012W\u000b#Uz\u000eM\t\u007fOn\u001eNBnH}\u0018\u000b\u0019yNc\u000e\u000b8dJj\u000f";
        objectArray[15] = Double.TYPE;
        ServerboundPaddleBoatPacketUtil.listOfString_2[15] = "java/lang/Double";
        objectArray[16] = "r=8S0Ty2)\u001cWVl9)Wl";
        objectArray[17] = Integer.TYPE;
        ServerboundPaddleBoatPacketUtil.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "\u0014tPT\u00051\u001f{A\u001bi2\u0011yCTE";
        objectArray[19] = "nO\fDQerU\u000e\u0018KqbVE\tLbd\u0013\u000e\u001cF~u\u0013\u001f\u0013Su/x\u001d\u000fMdB\\\u0005\tF|m\\\t\u0006F";
        objectArray[20] = Void.TYPE;
        ServerboundPaddleBoatPacketUtil.listOfString_2[20] = "java/lang/Void";
        objectArray[21] = "}=aoC9}=v3O6gvv-O#`\u0007!r\u0019";
        objectArray[22] = "\u0017\"P%|9\u000b8Ryf-\u001b;\u0019ha>\u001d~Dnz8\u0011>P%L#\u0017<Rj`\u001f\u001d$Cb`+";
        objectArray[23] = "\u00126\u000e F\u0014\u00126\u0019|J\u001b\b}\u0019bJ\u000e\u000f\fL=\u001f";
        objectArray[24] = "q:7TJ\u0005q: \bF\nkq \u0016F\u001fl\u0000qM\u0017T";
        objectArray[25] = "ImcB\u001f\u0014Bbr\rb\u0001PxpN";
        objectArray[26] = Float.TYPE;
        ServerboundPaddleBoatPacketUtil.listOfString_2[26] = "java/lang/Float";
        objectArray[27] = "\"AM`\u001d(>[O<\u0007<.X\u0004-\u00034(]^`\u00060=_\u0004\u013e";
        objectArray[28] = "\u0000B%tr\r){9npQ3o)m;@4|/(fF/z#hr\r\bk>r|M<5";
        objectArray[29] = "\n\u0019!0\u000b\u0014\u0016\u0003#l\u0011\u0000\u0006\u0000h}\u0016\u0013\u0000E5{\r\u0015\f\u0005!07\u0014\b\t#l*\u0004\u0011\u001f/p\u001e";
        objectArray[30] = "_&\\[\u000b\u001fC<^\u0007\u0011\u000bS?\u0015\u0016\u0015\u0003U:O[\u0018\u001aYz|\u0019\u0016\bQ8H";
        objectArray[31] = "\r^\u0002grI$g\u001e}p\u0015>s\u000e~;\u00049`\b;f\u0002\"f\u0004{rI\u0005w\u0019a|\t1)";
        objectArray[32] = "tCHoOG]zTuM\u001bGnDv\u0006\n@}B3[\f[{NsOG|jSiA\u0007H4";
        objectArray[33] = "\f\u001cbzj\b\u0010\u0006`&p\u001c\u0000\u0005+7t\u0014\u0006\u0000qzy\r\n@c1y\t\u0016\u001c`zu\u0012\u0007\u001bi160\f\np8}>\u0002\u001a`3w\u000f\u001a";
        objectArray[34] = "Jers\u0005 V\u007fp/\u001f4F|;>\u001b<@yas\u0016%L9`)\u001e9V9\\3\u0007 QU`4\u001b1@e";
        objectArray[35] = "1/@\u0011>^: Q^CF)'X\u0017";
        objectArray[36] = "\u0012ou[B\\\u000euw\u0007XH\u001ev<\u0016\\@\u0018sf[YD\rq<\u0425";
        objectArray[37] = "\u0018h=\u0005wz\u0004r?Ymn\u0014qtHif\u0012t.\u0005d\u007f\u001e4<Nd{\u0002h?\u0005h`\u0013o6N+B\u0018~/G`";
        objectArray[38] = "q[ly\u0013yXbpc\u0011%Bv``Z4Eef%\u00072^cje\u0013yyrw\u007f\u001d9M,";
        objectArray[39] = "cFN0\u0018Q\u007f\\Ll\u0002Eo_\u0007}\u0005Vi\u001aJq\u0007ImZM0\u000bVkAD{\u0004P\"g]l\u0003JkwHn\u001eQ~Q";
        objectArray[40] = "\roT\u0002\u001bL\u0006`EMsL\boV";
        objectArray[41] = "_VL\u0010\\\u001fA^V_\u0014\u001f[TN\u0018\u001d\u0004\u001buU\u001e\u001e\u000fTYi\u0004\u0002\u001aY^_\u0003";
        objectArray[42] = "ZRC%\u007f\rFHAye\u0019VK\nhb\nP\u000eWny\f\\NC%H\u0016@Mwny\f\\NC";
        objectArray[43] = "cNmy/C\u007fTo%5WoW$41_iR~y<Fe\u0012l2<ByNoy0YhIf2sbc[m;8WnPo\u001a2RyPo";
        objectArray[44] = ";1\u0003}?\u001e;1\u0014!3\u0011!z\u0014?3\u0004&\u000bCfj@";
        objectArray[45] = "2g,#fR.}.\u007f|F>~enxN8{?#uW4;>y}K.;$o~B>a8#DK<l.\u007f]I-`?";
        objectArray[46] = "\"ce&P\b>ygzJ\u001c.z,kN\u0014(\u007fv&C\r$?g~G\u00139b,xN\u001c4tp&g\u000b(\u007fvEM\u000b(";
        objectArray[47] = "';Am\u0005;';V1\t4=pV/\t!:\u0001\u0004q^j";
        objectArray[48] = "&F\u0011&t\u001e:\\\u0013zn\n*_Xkj\u0002,Z\u0002&g\u001b \u001a\u0013~c\u0005=GXxj\n0Q\u0004&C\u001d,Z\u0002Ei\u001d,\u0010;gs\u0005=";
        objectArray[49] = "\u0016[a{$p\u0016[v'(\u007f\f\u0010v9(j\u000ba'm{-";
        objectArray[50] = "q\u001ecC\u001c{m\u0004a\u001f\u0006o}\u0007*\u000e\u0002g{\u0002pC\u000f~wBq\u0019\u0007bmBT\u0001\u000fw{\u001eQ\u0019\u0007bm";
        objectArray[51] = "0x";
        objectArray[52] = "0hp\u0015\u001f;,rrI\u0005/<q9X\u0002<:4rM\b +4dO\f):4DO\f):";
        objectArray[53] = "S5M-NRO/OqTF_,\u0004`PNY)^-]WUiOuYIH4\u0004qYIX\"X-yQY)^QYIX\"XFRSU3S";
        objectArray[54] = "\u001f\u001bEX<h\u001f\u001bR\u00040g\u0005PR\u001a0r\u0002!\u0003Nd0";
        objectArray[55] = "8\u001f+\u0012n\u007f8\u001f<Nbp\"T<Pbe%%n\f2.c";
        objectArray[56] = "N\u000b+a#\u0006R\u0011)=9\u0012B\u0012b,=\u001aD\u00178a0\u0003HW-,2\u0016R\n#=\"]Q\u0018/$4\u0007\u000f0\u0001&)\u001aO*)='\u0016S\u001b#:?\u0017q\u0015-64\u0001h\u0017<:%#@\u001a'*%";
        objectArray[57] = "/\u0015Vg\u0015G/\u0015A;\u0019H5^A%\u0019]2/\u0011\u007fO\u001b";
        objectArray[58] = "\u0012\u0003/:\u0014\u0019\u0012\u00038f\u0018\u0016\bH8x\u0018\u0003\u000f9j$MA";
        objectArray[59] = "\u001fP\u0005\u000b[4\u001f\u0010\u0013\u0017e#N\u00053\u0004\u000f\u0011O\u0015\u0014\u0018\u0003%Yi\u0011\u0000\u0017{Z\b\u0006\u0012Z#\"\u0004\u0003\u001b\u0018t\u0018\u0007\u0017F\u0003J";
        objectArray[60] = "M\u0002adtQ\fJ`j,5,`\u001d[*\rE\u00057?kED\u000bo";
        objectArray[61] = "eEgc\f]%\fbpg\u01de^\u00126aVLa\u001d!}Y";
        objectArray[62] = "Dy{2P\u001aJ:zgaSD?bf\r+D)(e\nEJ6ika\u0014\u0015%!iPV\u001dyt\u000b";
        objectArray[63] = " (s|\u0011\\z`ph!Dt$bdMv#d29\u0011!&`c;C\u0010dh?n!";
        objectArray[64] = "\u001acz\rz=\u0001sh\f\u00046\u0016z}\u0002m:/t}\u0012i\\N%xWfm\f-$\u0002\u0004";
        objectArray[65] = "\u001d\u007fU\u001dnI]6P\u000e\u0005\u045b&-R\u0000u\u001a\u0017+\u0004\u00129";
        objectArray[66] = "\u000bI'bQxUHqj?oPHxlh8\n\u0018%\u0000Vl\u0000KwnXsAE";
        objectArray[67] = "\u0018f`\t$OX/e\u001aO\u0415#<<\u00105\u001aN$:B)";
        objectArray[68] = "\u0010\u00159wf1\u0010U/kX\u054e-\u0013ld`-\u001cQd85O";
        objectArray[69] = "~\u0015KT\r\u0001}\u0018S\rc\u0019}\u0013ZU\u0005\u0014\u0000I\u001aU[\u00191\u000b\u0012\t\u000e{";
        objectArray[70] = "&f\u0002`'0(%\u00035\u0016}.0\u0003\"Nh4 \r5\u0016jt6\u0010f'l\"$\\Y)9.c\u0002hk1r6`";
        objectArray[71] = "7EA\u0003gI,US\u0002\u0019V5__\f^F\\\u0004\u001a\u0000!JmF\u0012\\t(7EA\u0003gI,US\u0002\u0019";
        objectArray[72] = "6=+Hs,?>6C\u0014 (2%LoMl?-Al?4+uB\u0014ri.tJ%0ar!(";
        objectArray[73] = "Bl\u0000_\u0015m\u0018$\u0003K%u\u0016`\u0011GIG@\"M\u001d\u001b\u0010\u001a-\u001b\u001d^r\tm\u001e\u001f%}\u0010~\f\u001e\u001f~\u0004#\u0017 ";
        objectArray[74] = "aI\u001eh\u0001\u0000yOLt8\fdB\r\u007f]\u0000dU\u001ev8\u0004o\u0018\u0019yV\npY\u0017\u0012[\rkSN\u007fC\u000b9Ow";
        objectArray[75] = "1\ff\\{R'\u00182P\u0015E,\u0001j\\ywzA0\u0003* x\r{D%]\"ExP\u0015\u001fy\u001c2Y$]q@g;jD9\u0007e^uC!\u0019\nKdL&\u0013x]p\u0018*}";
        objectArray[76] = "I\u0017\u0013YE\u0017\t^\u0016J.\u027brG\u0012K\u0017JCIQJB";
        objectArray[77] = "&tb?\u001dd6)\":&b< waK\u001e6$zx\u0018$50'c&";
        objectArray[78] = "MTT\u0012\u001b:UR\u0006\u000e\",CHc\tY6DUY\t^&.OY\u0015\u001a:D\u000eO\u000e@WMTT\u0012\u001b:UR\u0006\u000e\"";
        objectArray[79] = "Q m\\\u0018m\u0010hlR@\t0_\u0007?\u007f0P)c\u0004\u001bq\u0018(m\\";
        objectArray[80] = ">J\u001f\n,\u0007`KI\u0002B\u0010eK@\u0004\u0015G?\u001b\u001fhx\u0012?DJ\u0011&\u0013iL";
        objectArray[81] = "N\u0010rmqL\u000eYw~\u001a\u01d7uBupj\u001fDD#b&";
        objectArray[82] = "\u0019g\u0017_\u0007|Y.\u0012Ll\u0467\"a\u0013NTr\u0013#\u001b\u0012\u0001";
        objectArray[83] = "mC05v'-\n5&\u001d\u0410V\u0019l,gr;\u0001j~{";
        objectArray[84] = "#\u0016A\u000f!\u0006*HY\u0007$;uCC5=RuC?Wy\n%I[\u00161\u000b+\u0011?";
        objectArray[85] = "IOW*#q\u0013\u0007T>\u0013a\tBO1h\fMOG<k~\u0015[\u001f?\u00133H^\u001e7\"q@\u0002KU";
        objectArray[86] = "\u001d;/\u0015hy\u001482\u001e\u000fW>\b\u00048\u000f\u007f\b.(\u0012nv\u000b3#";
        objectArray[87] = "\u001f\u001d>Fq_\u0014\u0018%\u0004\u0016E\u000bO$EjR\u001c{(Bj^\u0000O>>oF\u0014\u0011=_xTYIES}]\u001b\u001e\u007fPi\u0000\u0000 ";
        objectArray[88] = "b\u0014CG\u001cblWB\u0012-)fRL\u0002->`K\\@\u0017=t\u0016G~";
        objectArray[89] = "\u001f\u001e\\]\u000b<\u0016@DU\u000e\u0001IK^q\r}GZS<RqWY\u0012A\b9TM\"";
        objectArray[90] = "H>1$&}E<q5@r@=s\u0001{ \u001cc\u000b={tWg:;-f\u001bX";
        objectArray[91] = "h\u0007Gg3;*\u0003TbO:z[Yc\b*\u0013^\u0015dr?qMUapDh\u0007Gg3;*\u0003TbO";
        objectArray[92] = "dC`[<\u0007$\neHW\u008b_\u0019<B-R2\u0001:\u00101";
        objectArray[93] = "'0\bM\u0000Bgy\r^k\u03bf\u001cgYOZS#hNSU";
        objectArray[94] = "\u0019\u0013]{4\nYZXh_\u0235\"I\u0001b%_OQ\u000709";
        objectArray[95] = "_^pJ\u0005\u0002O\u001e|\u0011{\u00a7>Vw\u0006J\u0014_AeK\u0012l";
        objectArray[96] = "\u0016aS>b\u001d\r*\u000b?\u001d\u0017\rz\bc\u001dDJ+\u0003\u007f&F\r'\u000bi\u001d";
        objectArray[97] = "Sq n(SAi2$\u0014QLd\u0011xlC]\u0018.}}^Ob-pe\u0007!";
        objectArray[98] = "\u0004\u0010z\u000e`\u0003[N:\f4qXA>W9\u001dj\u0015\u007f\u0006nN=\u0015~\bg\bP\u0014,\u000ec\u0018=GyZ.N\fA/Hbq\u0002\u0014#\u000f<@@\u001c\u007fZ^";
        objectArray[99] = "<a>6+S|(;%@\u044b\u00076o4qB89x(~";
        objectArray[100] = "\u0015\u0015SbiuU\\Vq\u0002\u050c.P\t|c}RP\u0010(a";
        objectArray[101] = "|pO\u001aYZ#wZu\u0006N1kC\u00194\u0019q6\u001dHc\u001ar1[\n\u000eB|jNu";
        objectArray[102] = "9{o\u007fDI);c$:\u03cbXsh3\u000b_9dz~S'5as<\u0004\u001d6u.':";
        objectArray[103] = "N'L1eW\u000enI\"\u000e\u0246u}\u0010(t\u0002\u0018e\u0016zh";
        objectArray[104] = "|l\u0005 S-um\u0015e3X]^3\u001e~[F\u0000\u00187Hfz0\u00116X#";
        objectArray[105] = "i~fR &36eF\u0010>=rwJ|\fo5.\u001d![jb,O~\"4czG\u0010";
        objectArray[106] = "\u0013ci\u0012P|\bg-\u001352\u0010ghAr\"yh.AEsHnxS\tL\u0013ci\u0012P|\bg-\u00135";
        objectArray[107] = "{Ex=\rg{\u0005n!3v+\u0000K&Wd+|(?Rp>\u000ep+\nsF";
        objectArray[108] = "nJ9U\\\u0012.\u0003<F7\u0017UM|LFN?\u000ft\u0014\n~k\nlT\u0007\u0014)\u00024\u00187";
        objectArray[109] = ":M\u0012\u0018OZtC\u0018\u0011.\u000egMpIE\u0002gM(\u0011\u0014\u001c7K\u0012_HZp1";
        objectArray[110] = "Zxd:N3\u001a1a)%\u0412a\"8#_f\f:>qC";
        objectArray[111] = "\u0014=~\u001a34\u000ez \u000f\u000f#\u0007}x\u0004c\u0011P;)[2F\u000b0r^t$\u0018pw\\\u000f'[k%\u0018m4\u001bn'cnw\u0000<c\u0001}7\u0005>\u0018\u000ed$\u0017?\"\rpy\f\u0001";
        objectArray[112] = "[HW#\u0019i\\K]or{\u0006C\u0002~%,Y\u001eY\u0012Mn\b\u0014\u0005iMu\u0004\u0015";
        objectArray[113] = "\u0001}>SsX\u0014{:\u0017\u000fN{zz\u0018c\u0002Js`\f6b\u001cgq\u0005oS\u0015}eP\u000f";
        objectArray[114] = ")\u000b\u0004~\u000b\u0015,\u000b\u0016r4\f(\u0019>&R\u001c(\u0001\u0011\"Xwz]\u0014wVF8UH\"4\u001a.\u0007\bq\u000e\u0019:Z\u0013O";
        objectArray[115] = "rM2.-Y2\u00047=F\u012fI\u001ac,wHv\u0015t0x";
        objectArray[116] = "+\"oc([33i&\u0011\u001e8,K>m\u000426\u000ec}^7>w=|\b?Pc2s\u0018kj`&.\u0003U";
        objectArray[117] = "Kn\u001a\\\u001eg\u001enO\u0015'bI/\u001f\u000bKP\u0019i@\\\u0018\u0007\u0015i\u0002Q]=[5D\u0016'jO1\u0002R\u001di[l\u0019l";
        objectArray[118] = "*e14KY5b)*$R4l-\"s\u0001e8qN[X-{&+D_5e";
        objectArray[119] = "ETVGG^\u001aSC(\u0018J\bOZD*\u001bE\u0011\f\u0014}\u001e\u0004^B\u0018\u0000DL]V(";
        objectArray[120] = "T\u00115~8\u0012L\u00003;\u0001WG\u001f\u0005DhA\u001b\r?*f^Z\u0003T)jNW]n*~\u0013Lc";
        objectArray[121] = "^C\u0011\u0014\n)FR\u0017Q3xMM5IOvGWp\u0014_,B_\tJ^zJ1";
        objectArray[122] = "JVJz\u000fw\n\u001fOid\u03ffqPNk\\y@\u0012F7\t";
        objectArray[123] = "`z\u0017!W_ 3\u00122<\u0489[-F#\rNd\"Q?\u0002";
        objectArray[124] = "\u001f\u0017+\"2V_^.1Y\u01d0$Mw;#\u0003IUqi?";
        objectArray[125] = "\u001e1n\"G\u001b\u00007\u007f3xD\u00037C+\u0004J\u0012:\u000et\bZ\u0011{s.@Y\u0005K";
        objectArray[126] = "AQ&x;/\u0000\u0019'vcK\u0015\u0010j.80xTg&53\n\fs~6KGQv\u007f>z\u0005Y**\\";
        objectArray[127] = "|v\u0014]/\u0002uu\tVH\u0004ah\u0012[!\u0007\u001boHP8\\*i\u001eBtc";
        objectArray[128] = "I|R~65\t5Wm]\u024cr~W2-2\u001e>\u001e7>";
        objectArray[129] = "ucE\t=Wg{WC\u0001Ujvy\u0018{WlvT\u001egScQM\u0014lV\u0007cXHoQimG\ta:u{\u0004EgW{cQ\u0005\u0001";
        objectArray[130] = "Z#bi\u0015E] h%~\\\u000b93?\u0012n\\\u007fmhE9_yla\u0007T^+je\u00179";
        objectArray[131] = "\u0005\u0017>F*9G\u0013-CV(\u001aH4S\b/\u001aR0/7w\u0014\u0012&M$7\u0011\u0010]";
        objectArray[132] = "\u000b:G-(MKsB>C\u04e50`\u001b49\u0018]x\u001df%";
        objectArray[133] = "F\u0017%<KC\u0006^ / \u0257}G$.\u0019\u001eLIg/L";
        objectArray[134] = "\u0011a\n>J&Q(\u000f-!\u01ae*1\u000b,\u0018{\u001b?H-M";
        objectArray[135] = "Q\u0007#<mk\u0002T3.}T\u0003Y)'FoQ\u0005}_(nXQ<d*)TY*_";
        objectArray[136] = "`>\u00174Ulc3\u000fm;mx0\u00177Zpq]AlZ.|l\u0003d\u0006{\u001e";
        objectArray[137] = "F3Q\"z6\u0006zT1\u0011\u0125}1\u0013c}jFe\u0014*}";
        objectArray[138] = "F\u0005\u0004h\u0001&A\u0006\u000e$j4\u001b\u000eQ5=cEY\tY[!\u0011\f\u000f \u0004&\u0004";
        objectArray[139] = "C]?\u000f<\u0019X\u0016g\u000eCU%@zO/\u0019\u0014I`[zyB]qR#HKGe\u0007C";
        objectArray[140] = ".\b'9$\u0004q\u000f2V{\u0010c\u0013+:I@/KqV!E~K.gcM\"\u001eL";
        objectArray[141] = ")\u0006\u0002?\u0018\u0010)\u001d\u000e>{\u000e{\u0001\rb\u0017<&AR:{R)G\u0012z\u0016\n'\u001c\u0007\u0005DSwE\u000f4\u0006[+\u0010m";
        objectArray[142] = "sB\u0002ISVhFFH6\u0007\u007f^ \u001eR\u001bt\"\u0015L[\u0016&\u0013\u0013\u001aIZ\u0019";
        objectArray[143] = "M) Piz\r`%C\u0002\u0428v{'Mr)G}q_>";
        objectArray[144] = ",\u007fkO\u0019v+|a\u0003rdqt>\u0012%3/$g~\u001c:-#3O\tv `";
        objectArray[145] = "\u001eE!a%\n^\f$rN\u00b1%\u0012pc\u007f\u001b\u001a\u001dg\u007fp";
        objectArray[146] = "65zGqG-kw[\u001bQ+!}X}F\n:bX^[2?fN\u001b\u0001(jk\u0005 U/#k5";
        objectArray[147] = "\u001aqFY\\\u0019_p\u0003\u001cIpX'\u0006eD\b^6z\u001d\u0018@L:A\u001f_LD,zII\u0012^t@J]OEJ";
        objectArray[148] = "q{w:c@+3t.SX%wf\"?js5:xo=):lx(_:zizS";
        objectArray[149] = "o&\u000epe40!\u001b\u001f1,39\tHd|baepb(nd\u0005%b}'";
        objectArray[150] = "\bH&m#CWO3\u0002|WES*nN\u0001\u0007\u000fp>\u0019[\bYpy{HH\\r\u0002";
        objectArray[151] = "\u001a#)\u0018(\u000b@k*\f\u0018\u0013N/8\u0000t!\u0018mdZ%vBb2Zc\u0014Q\"7X\u0018";
        objectArray[152] = "ZpV0J9\u001a9S#!\u018fa*\n)[l\f2\f{G";
        objectArray[153] = ")\u0007`l>\u001b)F<m@\u0012&=86qF&A?5{\n";
        objectArray[154] = "/Iw\u0012mE7XqWT\u0000<GSO(\u001a6]\u0016A9J?PxO&\u000b1;\u007fEe\u0015:UqZ$\u001bQR{\u0019:\u0010?\\dX4{<PtUjA?D)NT";
        Object[] objectArray2 = objectArray;
        objectArray[155] = "#Q\u0000CAq8\u001aXB>j%JQ\u000e>.}J\u0007\u0010\u000flu\u0016RrXkz\u001a@\u0012C \"\u001b?";
    }

    private static Class calcClass_785(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundPaddleBoatPacketUtil.calcInt_1085(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundPaddleBoatPacketUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2355(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2356(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2357(long l, long l2) {
        int n = ServerboundPaddleBoatPacketUtil.calcInt_1085(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundPaddleBoatPacketUtil.calcClass_785(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundPaddleBoatPacketUtil.calcClass_785(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundPaddleBoatPacketUtil.calcField_2355(clazz3, string2, clazz2)) != null) {
                    ServerboundPaddleBoatPacketUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundPaddleBoatPacketUtil.calcField_2356(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundPaddleBoatPacketUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundPaddleBoatPacketUtil.calcClass_785(602330304559871L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2355(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2356(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2357(long l, long l2) {
        int n = ServerboundPaddleBoatPacketUtil.calcInt_1085(l, l2);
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
                clazz3 = ServerboundPaddleBoatPacketUtil.calcClass_785(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundPaddleBoatPacketUtil.calcClass_785(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundPaddleBoatPacketUtil.calcMethod_2355(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundPaddleBoatPacketUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundPaddleBoatPacketUtil.calcClass_785(602330304559871L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundPaddleBoatPacketUtil.calcMethod_2356(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundPaddleBoatPacketUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundPaddleBoatPacketUtil.calcClass_785(602330304559871L, 0L);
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

    private static MethodHandle calcMethodHandle_785(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == 'm' || c == 'Q' || c == '\u00ea') {
                field = ServerboundPaddleBoatPacketUtil.calcField_2357(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundPaddleBoatPacketUtil.calcMethod_2357(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1091(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundPaddleBoatPacketUtil.calcMethodHandle_785(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1243(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundPaddleBoatPacketUtil.class, "calcObject_1090", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerboundPaddleBoatPacketUtil.class, "calcInt_1084", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ServerboundPaddleBoatPacketUtil.class, "calcObject_1091", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

