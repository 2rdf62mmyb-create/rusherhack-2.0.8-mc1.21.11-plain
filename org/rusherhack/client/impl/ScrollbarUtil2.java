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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.client.IMixinMinecraft;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.accessors.world.IMixinClientLevel;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.SettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ScrollbarUtil2
extends ToggleableModule {
    private final Timer timer;
    private final NumberSetting<Integer> numberSetting;
    private final BooleanSetting booleanSetting;
    public static ScrollbarUtil2 scrollbarUtil2;
    public final BooleanSetting booleanSetting_1;
    private final NumberSetting<Float> numberSetting_1;
    private final BooleanSetting booleanSetting_2;
    public final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final NumberSetting<Integer> numberSetting_2;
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

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_2) {
        block40: {
            block39: {
                block35: {
                    block36: {
                        block38: {
                            block37: {
                                block33: {
                                    block34: {
                                        block32: {
                                            block30: {
                                                block31: {
                                                    block26: {
                                                        block29: {
                                                            block28: {
                                                                block27: {
                                                                    block25: {
                                                                        var2_3 = ScrollbarUtil2.longValue ^ 101450129930419L;
                                                                        var4_4 = ElytraFly.getSettingArray_18();
                                                                        v0 = this;
                                                                        this = var1_2;
                                                                        var1_2 = v0;
                                                                        v1 = (Boolean)var1_2.booleanSetting_1.getValue();
                                                                        if (var4_4 != null) {
                                                                            if (!v1) {
                                                                                var5_5 = Globals.Minecraft;
                                                                                var8_6 = var5_5.player;
                                                                                v1 = ((Entity)var8_6).method_5721();
                                                                                if (var4_4 != null) {
                                                                                    if (!v1) {
                                                                                        return;
                                                                                    } else {
                                                                                        ** GOTO lbl-1000
                                                                                    }
                                                                                }
                                                                            } else lbl-1000:
                                                                            // 3 sources

                                                                            {
                                                                                v1 = (Boolean)var1_2.booleanSetting_7.getValue();
                                                                            }
                                                                        }
                                                                        if (var4_4 == null) break block25;
                                                                        if (!v1) break block26;
                                                                        var11_7 = Globals.Minecraft;
                                                                        var14_8 = var11_7.player;
                                                                        v1 = var14_8.method_6115();
                                                                    }
                                                                    if (var4_4 == null) break block27;
                                                                    if (!v1) break block26;
                                                                    var17_9 = Globals.Minecraft;
                                                                    var20_10 = var17_9.player;
                                                                    var23_11 = ((LivingEntity)var20_10).method_6030();
                                                                    v1 = ItemUtils.isTrident(var23_11);
                                                                }
                                                                if (var4_4 == null) break block28;
                                                                if (!v1) break block26;
                                                                v2 = var1_2;
                                                                if (var4_4 == null) break block29;
                                                                v1 = v2.timer.ticksPassed((Integer)v2.numberSetting_2.getValue());
                                                            }
                                                            if (!v1) break block26;
                                                            var26_12 = Globals.Minecraft;
                                                            var30_13 = var26_12.player;
                                                            var29_14 = Globals.Minecraft.gameMode;
                                                            var29_14.method_2897((Player)var30_13);
                                                            ((IMixinMinecraft)Globals.Minecraft).setRightClickDelay(3 >> 2);
                                                            v2 = var1_2;
                                                        }
                                                        v2.timer.reset();
                                                    }
                                                    this = PlayerUtils.getInput();
                                                    var33_15 = Globals.Minecraft;
                                                    var36_16 = var33_15.player;
                                                    v3 = var36_16.method_6115();
                                                    if (var4_4 == null) break block30;
                                                    if (v3 == 0) break block31;
                                                    var39_17 = Globals.Minecraft;
                                                    var42_18 = var39_17.player;
                                                    var45_19 = ((LivingEntity)var42_18).method_6030();
                                                    v3 = ItemUtils.isTrident(var45_19);
                                                    if (var4_4 == null) break block30;
                                                    if (v3 == 0) break block32;
                                                }
                                                var48_20 = Globals.Minecraft;
                                                var51_21 = var48_20.player;
                                                v3 = ((Entity)var51_21).method_24828();
                                            }
                                            if (var4_4 == null) break block33;
                                            if (v3 == 0) break block34;
                                            v3 = this.hasHorizontalInput();
                                            if (var4_4 == null) break block33;
                                            if (v3 != 0) break block34;
                                            var54_22 = Globals.Minecraft;
                                            var57_23 = var54_22.player;
                                            cfr_temp_0 = ((Entity)var57_23).method_18798().y - 0.0;
                                            v3 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                            if (var4_4 == null) break block33;
                                            if (v3 >= 0) break block34;
                                        }
                                        return;
                                    }
                                    v3 = SettingUtil2.util9.isEnabled_15();
                                }
                                if (var4_4 != null) {
                                    if (v3 != 0) {
                                        return;
                                    }
                                    v3 = ((Boolean)var1_2.booleanSetting_5.getValue()).booleanValue();
                                }
                                if (var4_4 == null) break block35;
                                if (v3 == 0) break block36;
                                v3 = this.forward();
                                if (var4_4 == null) break block35;
                                if (v3 == 0) break block36;
                                v4 = var1_2;
                                v3 = v4.timer.ticksPassed((Integer)v4.numberSetting.getValue());
                                if (var4_4 == null) break block35;
                                if (v3 == 0) break block36;
                                var60_24 = Globals.Minecraft;
                                var63_25 = var60_24.player;
                                var0_1 = ((Entity)var63_25).method_36455();
                                v5 = (Boolean)var1_2.booleanSetting_4.getValue();
                                if (var4_4 == null) break block37;
                                if (v5) {
                                    var66_26 = Globals.Minecraft;
                                    var70_27 = ((Float)var1_2.numberSetting_1.getValue()).floatValue();
                                    var69_28 = var66_26.player;
                                    ((Entity)var69_28).method_36457(var70_27);
                                }
                                v6 = var1_2;
                                v7 = v6;
                                v6.setBool_32(3 >> 1);
                                if (var4_4 == null) break block38;
                                v5 = (Boolean)v7.booleanSetting_4.getValue();
                            }
                            if (v5) {
                                var73_29 = Globals.Minecraft;
                                var77_30 = var0_1;
                                var76_31 = var73_29.player;
                                ((Entity)var76_31).method_36457(var77_30);
                            }
                            v7 = var1_2;
                        }
                        v7.timer.reset();
                        return;
                    }
                    v8 = var1_2;
                    if (var4_4 == null) break block39;
                    v3 = ((Boolean)v8.booleanSetting_6.getValue()).booleanValue();
                }
                if (v3 == 0) break block40;
                v8 = var1_2;
            }
            v8.setBool_32(5 >> 3);
        }
    }

    public ScrollbarUtil2() {
        long l = longValue ^ 0x777EA5AC7A59L;
        ScrollbarUtil2 scrollbarUtil2 = this;
        long cfr_ignored_0 = 0x33987FDE4CB5654L ^ l;
        long cfr_ignored_1 = 0x71FE04FBF23FFC51L ^ l;
        super("TridentTweaks", "Tweak the way that Tridents work", ModuleCategory.MOVEMENT);
        ScrollbarUtil2 scrollbarUtil22 = this;
        long cfr_ignored_2 = 0x30BE72CFAA94895L ^ l;
        long cfr_ignored_3 = 0x2ED2C38509DFDB1L ^ l;
        scrollbarUtil2.booleanSetting_1 = new BooleanSetting("Anywhere", "Allows you to use tridents out of water", (2 ^ 3) != 0);
        ScrollbarUtil2 scrollbarUtil23 = this;
        long cfr_ignored_4 = 0x621995C8EFBFA27DL ^ l;
        long cfr_ignored_5 = 0x4B58E332A0137B0EL ^ l;
        scrollbarUtil22.booleanSetting_3 = new BooleanSetting("Instant", "Allows you to instantly use tridents", (4 ^ 5) != 0);
        ScrollbarUtil2 scrollbarUtil24 = this;
        long cfr_ignored_6 = 0x522A6C2A60766B45L ^ l;
        long cfr_ignored_7 = 0x3FE373D12B8834F6L ^ l;
        scrollbarUtil2.booleanSetting_7 = new BooleanSetting("Spam", "Automatically use a trident while right clicking", 5 >> 3);
        ScrollbarUtil2 scrollbarUtil25 = this;
        long cfr_ignored_8 = 0x39982DA5215F59A8L ^ l;
        long cfr_ignored_9 = 0x520E21772A1669A6L ^ l;
        scrollbarUtil2.numberSetting_2 = new NumberSetting<Integer>("Delay", 3, 3 >> 1, 20);
        ScrollbarUtil2 scrollbarUtil26 = this;
        long cfr_ignored_10 = 0x672596A1540E9DA8L ^ l;
        long cfr_ignored_11 = 0x3A52862FCD22D9F1L ^ l;
        scrollbarUtil2.booleanSetting_5 = new BooleanSetting("AutoBoost", "Automatically use trident boost while moving", (2 & 5) != 0);
        ScrollbarUtil2 scrollbarUtil27 = this;
        long cfr_ignored_12 = 0x5A79EF6E228CB08BL ^ l;
        long cfr_ignored_13 = 0x7A8C92CF27733587L ^ l;
        scrollbarUtil2.numberSetting = new NumberSetting<Integer>("Delay", 3, 2 ^ 3, 20);
        ScrollbarUtil2 scrollbarUtil28 = this;
        long cfr_ignored_14 = 0x1B978DC6313BF94DL ^ l;
        scrollbarUtil2.booleanSetting_4 = new BooleanSetting("PitchSpoof", (3 ^ 3) != 0);
        ScrollbarUtil2 scrollbarUtil29 = this;
        long cfr_ignored_15 = 0x2D90CAE1BA61BD09L ^ l;
        scrollbarUtil2.numberSetting_1 = new NumberSetting<Float>("Pitch", Float.valueOf(0.0f), Float.valueOf(-90.0f), Float.valueOf(90.0f));
        ScrollbarUtil2 scrollbarUtil210 = this;
        long cfr_ignored_16 = 0x17B52ACBEAD9D5BDL ^ l;
        long cfr_ignored_17 = 0x41E3E4532210F9ECL ^ l;
        scrollbarUtil2.booleanSetting_6 = new BooleanSetting("GrimDisabler", "Bypass grim movement checks when a trident is in your inventory", (4 ^ 5) != 0);
        ScrollbarUtil2 scrollbarUtil211 = this;
        long cfr_ignored_18 = 0x52BB2A66CB2B7CE9L ^ l;
        scrollbarUtil2.booleanSetting = new BooleanSetting("Inventory", (3 & 5) != 0);
        ScrollbarUtil2 scrollbarUtil212 = this;
        long cfr_ignored_19 = 0x479F42F41EE619EAL ^ l;
        scrollbarUtil2.booleanSetting_2 = new BooleanSetting("Test", 5 >> 2).setHidden((3 & 5) != 0);
        ScrollbarUtil2 scrollbarUtil213 = this;
        scrollbarUtil2.timer = new Timer();
        ScrollbarUtil2.scrollbarUtil2 = scrollbarUtil2;
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[5 >> 3] = this.numberSetting_2;
        scrollbarUtil2.booleanSetting_7.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = this.numberSetting;
        settingArray2[2 ^ 3] = this.booleanSetting_4;
        this.booleanSetting_5.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[2 & 5] = this.numberSetting_1;
        this.booleanSetting_4.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[2];
        settingArray4[3 >> 2] = this.booleanSetting;
        settingArray4[4 ^ 5] = this.booleanSetting_2;
        this.booleanSetting_6.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[5];
        settingArray5[3 >> 2] = this.booleanSetting_1;
        settingArray5[5 >> 2] = this.booleanSetting_3;
        settingArray5[2] = this.booleanSetting_7;
        settingArray5[3] = this.booleanSetting_5;
        settingArray5[4] = this.booleanSetting_6;
        this.registerSettings(settingArray5);
    }

    public void setBool_32(boolean n) {
        block18: {
            int n2;
            int n3;
            int n4;
            ScrollbarUtil2 scrollbarUtil2;
            Setting[] settingArray;
            long l;
            block17: {
                int n5;
                block11: {
                    block12: {
                        int n6;
                        block15: {
                            block16: {
                                block14: {
                                    block13: {
                                        l = longValue ^ 0x16B53C85448EL;
                                        settingArray = ElytraFly.getSettingArray_18();
                                        scrollbarUtil2 = this;
                                        boolean bl = 4 ^ 5;
                                        n3 = n4 = InventoryUtils.findItem(class_17992 -> {
                                            long l = longValue ^ 0x3F31CCB77E3FL;
                                            Setting[] settingArray = ElytraFly.getSettingArray_18();
                                            ItemStack class_17993 = class_17992;
                                            boolean bl = ItemUtils.isTrident(class_17993);
                                            if (settingArray == null) return bl;
                                            if (!bl) return false;
                                            ItemStack class_17994 = class_17992;
                                            bl = class_17994.method_7942();
                                            if (settingArray == null) return bl;
                                            if (!bl) return false;
                                            ItemStack class_17995 = class_17992;
                                            bl = LootParamsUtil.calcBool_172(class_17995);
                                            if (settingArray == null) return bl;
                                            if (!bl) return false;
                                            return 3 >> 1;
                                        }, bl, bl);
                                        long cfr_ignored_0 = 0x28ACBA2AE831B43FL ^ l;
                                        n5 = 36;
                                        if (settingArray == null) break block11;
                                        if (n3 >= n5) break block12;
                                        n3 = ((Boolean)scrollbarUtil2.booleanSetting.getValue()).booleanValue() ? 1 : 0;
                                        if (settingArray == null) break block13;
                                        if (n3 == 0) break block14;
                                        n3 = n4;
                                    }
                                    n6 = -1;
                                    if (settingArray == null) break block15;
                                    if (n3 != n6) break block16;
                                }
                                return;
                            }
                            Item class_17922 = net.minecraft.world.item.Items.AIR;
                            int n3 = InventoryUtils.findItemHotbar(class_17922);
                            n3 = n3;
                            n3 = n7;
                        }
                        int n8 = n6;
                        int n9 = -1;
                        if (settingArray != null) {
                            if (n3 == n9) {
                                long cfr_ignored_1 = 0x62AF7202EA4B6730L ^ l;
                                n8 = 8;
                            }
                            InventoryUtils.swapSlots(n4, n8);
                            long cfr_ignored_2 = 0x6D8CF1586313695FL ^ l;
                            int n3 = n8 + 36;
                            n3 = n3;
                            n3 = n10;
                        }
                        n2 = n9;
                        break block17;
                    }
                    int n3 = n4;
                    n3 = n3;
                    n3 = n11;
                }
                n2 = n5;
            }
            long cfr_ignored_3 = 0x2A2255B9D288B0E6L ^ l;
            InteractionHand class_12682 = n3 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
            int n12 = InventoryUtils.getSelectedHotbarSlot();
            if (settingArray != null) {
                if (class_12682 == InteractionHand.MAIN_HAND) {
                    long cfr_ignored_4 = 0x6D8CF1586313695FL ^ l;
                    InventoryUtils.setHotbarSlot(n2 - 36);
                    ((IMixinMultiPlayerGameMode)Globals.Minecraft.gameMode).invokeEnsureHasSentCarriedItem();
                }
                Minecraft class_3102 = Globals.Minecraft;
                BlockStatePredictionHandler class_72022 = ((IMixinClientLevel)class_3102.level).invokeGetBlockStatePredictionHandler();
                n2 = class_72022.method_41937().method_41942();
                class_72022.close();
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer class_7462 = MonsterRoomFeature.player;
                ServerboundUseItemPacket class_28862 = new ServerboundUseItemPacket(class_12682, n2, LinkedListUtil.CONST_2329.getPlayerYaw(), LinkedListUtil.CONST_2329.getPlayerPitch());
                ClientPacketListener TrapezoidHeight = class_7462.connection;
                ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28862);
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                ServerboundPlayerActionPacket class_28462 = new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.class_2847.RELEASE_USE_ITEM, BlockPos.ZERO, Direction.DOWN);
                ClientPacketListener VeryBiasedToBottomHeight = ChatTypeDecoration.connection;
                ((ClientCommonPacketListenerImpl)VeryBiasedToBottomHeight).method_52787((Packet)class_28462);
            }
            int n13 = n;
            if (settingArray != null) {
                if (n13 != 0) {
                    Minecraft class_3105 = Globals.Minecraft;
                    InteractionHand class_12683 = class_12682;
                    LocalPlayer class_7464 = class_3105.player;
                    Minecraft SaveOffCommand = Globals.Minecraft;
                    Minecraft SaveOnCommand = Globals.Minecraft;
                    int n14 = 3 >> 2;
                    LocalPlayer class_7465 = SaveOnCommand.player;
                    ClientLevel NarrationElementOutput = SaveOffCommand.level;
                    ItemStack class_17993 = ((LivingEntity)class_7464).method_5998(class_12683);
                    class_17993.method_7930((Level)NarrationElementOutput, (LivingEntity)class_7465, n14);
                }
                n13 = n4;
            }
            if (settingArray != null) {
                long cfr_ignored_5 = 0x6D8CF1586313695FL ^ l;
                if (n13 < 36) {
                    InventoryUtils.swapSlots(n4, InventoryUtils.getSelectedHotbarSlot());
                }
                InventoryUtils.setHotbarSlot(n12);
                n13 = ((Boolean)scrollbarUtil2.booleanSetting_2.getValue()).booleanValue() ? 1 : 0;
            }
            if (n13 == 0) break block18;
            ((IMixinMultiPlayerGameMode)Globals.Minecraft.gameMode).invokeEnsureHasSentCarriedItem();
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
                        ScrollbarUtil2.longValue = VectorUtil.calcUtil3_2(-3476330758368069701L, 1196912794191803647L, MethodHandles.lookup().lookupClass()).calcLong_10(125046532135246L);
                        ScrollbarUtil2.listOfObject = new Object[131];
                        ScrollbarUtil2.listOfString_2 = new String[131];
                        ScrollbarUtil2.doVoid_681();
                        ScrollbarUtil2.map = new HashMap<K, V>(13);
                        var11 = ScrollbarUtil2.longValue ^ 18525575611528L;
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
                        var20_3 = new String[18];
                        var18_4 = 0;
                        var17_5 = "\u00cc\u0082d\u00a3\u00e0#\u00edH\u00e3\u0018\u0090\u0005\u00e4\u0019%\u00bc\u0087\u00cd\u0091\u00a5\u00a5\u00f6`_\u00c98\u00ce91\u00c2\u0081:\u00e7\u00cc\u0095\u0095\u0096\u001dn\u00e2\u00e2\u000f7\u0001o\u00e1\u00a9\u00fc\u00f3l^\u00e9s\u00e5$=\u00b1\u00b7C\u000f\u00a0\u00fd\u00a8\u0015\u001c0Q\u00c5\u00dd-4b\u0010\u001dd\u00afQR\u0087(b\u00b2\u001dm\u0092qQ>nHeo\u0014\u000b\u008ew\u009eH\u00a3\u0014(x\u00faxQ5~_v|\u0093Y!\u0016\u00fd\u0003\u009b\u00fc!\u008c\u00a6I\u00d5\u00d1\u00e1\u00f5\u0002\u0000\u00c3x\u0005%\u0091\u0093\u00d9\u008fQj\u00cfKa1\u00c3\u00f7\u00c1\u0086\u00b4`\u00b0..\u00cf\u00cd=6\u00fd\u00b6V\u00e4\u00cb\u008f\u008b@\u00e4\u0086\u0007)\u00c3\u00aeO\u0001\u0091}\u00a3\u0010\u0087,\u00cc\u00a7\u009c\"vog(\u0004\u00fe@B*\u00f99\u009c\u001b\u00e9\u00b8\u00d0\u00be\u0082\u008c\u0004\u0099\u0002\u00ac\u00c9\u00ee) \u00f9%hU\u0082\u00d4\u00faf\u00ac\u0007\u007f(@\u00ee\u00c7\u00ff\u00aa\u00c8hH\u00fa\u00c1\u00e9\u00d8\u001e1\u00f47h\u00b6YD\u00bb9\u00c9M\u0097?,\u00d8\u0001\u007f\u00eb\u00dca\u00f9[\u00982\u001be\u00eb\u0085\u00b7\u00e9\u009a@\u009b_\u000b\u00ab2\u00ea`\u009c\u0095\r\u008b\u00aa\u00bd\u00be\u009e\u0090\u0096'\u0006\u00bct4\u00ba\u00e6\u00f3\u00a3F\u00b0\u00f7\u008f\u0080\u00bc\u00eac\u0094\u0018}R\u00b6\u00ed\u00ed\bq\u00f2\u00e00\u0090Mz_\u00bf\u00d3\u008e\u00c3\u00be\u00eee\u00e4 z \u00be\u00beh)\u001b\u00c9\u00f4\u0094\u00af\u000bd;\u00c2\u0083\u00f2\u00d5\u00ac\u008f\u0097\u00de\u00cbp\u0093\u00f1\u008e\u00a4\u00a1g\r\u00de\u0098\u00a6X\u008e\u0096\u0002\u001bM\u00abO@0\t\u00a4\u0084\u001d\u00a4\u00df\u007f\u0005\u001c^\u008aE\u00b3\u00d2=x)x\u00fd\u00d0\u0092\u0019\u0096\u00e5\u0000Gl\u00ae\u00ab\u001a{\u008dw\u0094\u00cd\u00fc\u00a2\u00e3\u00b1\u00f4\u00c8\u00cd\u008c\u00ee@+g\u00f8{X-\u0083\u00fc\u0014\u007f\u0000\u0016\\P\u00f0\u00e5\u0087\u00fc\u00ff\u00df\u001e\u00c0\u0015\u00a7\u00fc\u009d~\u009a\u00cf\u0000\u00d6`\u00bb\u00a7\u0010\u00fb\u001a\u0010\u00ff\u009b\r_F\u009d:\u000f<!\u00c8b#\u0010\u00a7\u00dc/\u00b2\u00c4\u00abq\u00a6y\u00a3xM|\u0005\u00b6\u00e2 \u00f8\u00f6\u009b:K\u0010$\u0087\u00d0>\u0086\u0084x\u00d7\u00e1[Xs\u0085\u00fc;\u00d6\u0002\u00ca\u008f:7\u00bcR<\u00e6\u00a4\u0018\u000f9\u00d7\u00b8\u00ef\u0082tM\u00cc\u0012'1Y\u0092\u00ff,(5\u0003\u00d1G5,\u0011 \r\u00b7\u00da\u00a6;8\u00ea\u00f1\u001ckWT\u00ca\u00d4k\u00d0\u0015\u00d2\u0005|\u0087n%\u0007\u0000\"UR\u00b7\u00beb\u00e8`\u001c\u008918\u008fJXj\u00a2_7z\u0013\u00ff\u00a3\u00f9\u0084'\u00ba\u00bd\u00ff\u0098i\u00d1\u00c2\u00eb\u0093\u0086,?\u0017\u0080\u001e7s\u0004X\u0006\u0006\u0017\u00f1\u009fz\u00df\u0097\u00f2\f\u0013\u0087\u00ab\u00cb\u0013W\u001f\u00c5\u0083.9\u00e4!\u00cd'\u00ae\u0016\u00bb\u00a9\u00ef\u001db\u009b\u00ccpi\u000bb\u00e9\u00f4m\u00d0\u00a3\u00b6\u00f2t\u009e&\u001anW\u00f6\u00c2\\1\u009at\u0091\u0092\u0010\u00d9H\u0084v\u00c8\u008f\u0001\u00bf\u00fe\u00c2\u008c\u001b8\u00cf[7\u0010R\u00c4\u0086\u00ef\u00f1g\u00b0`\u0083\u00a66\u0005\u0080\u0012\u00c2\u00b5";
                        var19_6 = "\u00cc\u0082d\u00a3\u00e0#\u00edH\u00e3\u0018\u0090\u0005\u00e4\u0019%\u00bc\u0087\u00cd\u0091\u00a5\u00a5\u00f6`_\u00c98\u00ce91\u00c2\u0081:\u00e7\u00cc\u0095\u0095\u0096\u001dn\u00e2\u00e2\u000f7\u0001o\u00e1\u00a9\u00fc\u00f3l^\u00e9s\u00e5$=\u00b1\u00b7C\u000f\u00a0\u00fd\u00a8\u0015\u001c0Q\u00c5\u00dd-4b\u0010\u001dd\u00afQR\u0087(b\u00b2\u001dm\u0092qQ>nHeo\u0014\u000b\u008ew\u009eH\u00a3\u0014(x\u00faxQ5~_v|\u0093Y!\u0016\u00fd\u0003\u009b\u00fc!\u008c\u00a6I\u00d5\u00d1\u00e1\u00f5\u0002\u0000\u00c3x\u0005%\u0091\u0093\u00d9\u008fQj\u00cfKa1\u00c3\u00f7\u00c1\u0086\u00b4`\u00b0..\u00cf\u00cd=6\u00fd\u00b6V\u00e4\u00cb\u008f\u008b@\u00e4\u0086\u0007)\u00c3\u00aeO\u0001\u0091}\u00a3\u0010\u0087,\u00cc\u00a7\u009c\"vog(\u0004\u00fe@B*\u00f99\u009c\u001b\u00e9\u00b8\u00d0\u00be\u0082\u008c\u0004\u0099\u0002\u00ac\u00c9\u00ee) \u00f9%hU\u0082\u00d4\u00faf\u00ac\u0007\u007f(@\u00ee\u00c7\u00ff\u00aa\u00c8hH\u00fa\u00c1\u00e9\u00d8\u001e1\u00f47h\u00b6YD\u00bb9\u00c9M\u0097?,\u00d8\u0001\u007f\u00eb\u00dca\u00f9[\u00982\u001be\u00eb\u0085\u00b7\u00e9\u009a@\u009b_\u000b\u00ab2\u00ea`\u009c\u0095\r\u008b\u00aa\u00bd\u00be\u009e\u0090\u0096'\u0006\u00bct4\u00ba\u00e6\u00f3\u00a3F\u00b0\u00f7\u008f\u0080\u00bc\u00eac\u0094\u0018}R\u00b6\u00ed\u00ed\bq\u00f2\u00e00\u0090Mz_\u00bf\u00d3\u008e\u00c3\u00be\u00eee\u00e4 z \u00be\u00beh)\u001b\u00c9\u00f4\u0094\u00af\u000bd;\u00c2\u0083\u00f2\u00d5\u00ac\u008f\u0097\u00de\u00cbp\u0093\u00f1\u008e\u00a4\u00a1g\r\u00de\u0098\u00a6X\u008e\u0096\u0002\u001bM\u00abO@0\t\u00a4\u0084\u001d\u00a4\u00df\u007f\u0005\u001c^\u008aE\u00b3\u00d2=x)x\u00fd\u00d0\u0092\u0019\u0096\u00e5\u0000Gl\u00ae\u00ab\u001a{\u008dw\u0094\u00cd\u00fc\u00a2\u00e3\u00b1\u00f4\u00c8\u00cd\u008c\u00ee@+g\u00f8{X-\u0083\u00fc\u0014\u007f\u0000\u0016\\P\u00f0\u00e5\u0087\u00fc\u00ff\u00df\u001e\u00c0\u0015\u00a7\u00fc\u009d~\u009a\u00cf\u0000\u00d6`\u00bb\u00a7\u0010\u00fb\u001a\u0010\u00ff\u009b\r_F\u009d:\u000f<!\u00c8b#\u0010\u00a7\u00dc/\u00b2\u00c4\u00abq\u00a6y\u00a3xM|\u0005\u00b6\u00e2 \u00f8\u00f6\u009b:K\u0010$\u0087\u00d0>\u0086\u0084x\u00d7\u00e1[Xs\u0085\u00fc;\u00d6\u0002\u00ca\u008f:7\u00bcR<\u00e6\u00a4\u0018\u000f9\u00d7\u00b8\u00ef\u0082tM\u00cc\u0012'1Y\u0092\u00ff,(5\u0003\u00d1G5,\u0011 \r\u00b7\u00da\u00a6;8\u00ea\u00f1\u001ckWT\u00ca\u00d4k\u00d0\u0015\u00d2\u0005|\u0087n%\u0007\u0000\"UR\u00b7\u00beb\u00e8`\u001c\u008918\u008fJXj\u00a2_7z\u0013\u00ff\u00a3\u00f9\u0084'\u00ba\u00bd\u00ff\u0098i\u00d1\u00c2\u00eb\u0093\u0086,?\u0017\u0080\u001e7s\u0004X\u0006\u0006\u0017\u00f1\u009fz\u00df\u0097\u00f2\f\u0013\u0087\u00ab\u00cb\u0013W\u001f\u00c5\u0083.9\u00e4!\u00cd'\u00ae\u0016\u00bb\u00a9\u00ef\u001db\u009b\u00ccpi\u000bb\u00e9\u00f4m\u00d0\u00a3\u00b6\u00f2t\u009e&\u001anW\u00f6\u00c2\\1\u009at\u0091\u0092\u0010\u00d9H\u0084v\u00c8\u008f\u0001\u00bf\u00fe\u00c2\u008c\u001b8\u00cf[7\u0010R\u00c4\u0086\u00ef\u00f1g\u00b0`\u0083\u00a66\u0005\u0080\u0012\u00c2\u00b5".length();
                        var16_7 = 72;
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
                            var20_3[var18_4++] = ScrollbarUtil2.calcString_609(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u008b:\u00f2\u0012\bm\u00a7\u00e3K\u00b9\u00c3G\u009cSV\u00e4W>\u009b\u00b1_\u007f\u007f\u0007\u0010k\u00ee\u00b8Y\u0010\u00c3\u00f7V(S?8].\u00a6o";
                            var19_6 = "\u008b:\u00f2\u0012\bm\u00a7\u00e3K\u00b9\u00c3G\u009cSV\u00e4W>\u009b\u00b1_\u007f\u007f\u0007\u0010k\u00ee\u00b8Y\u0010\u00c3\u00f7V(S?8].\u00a6o".length();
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
                            var20_3[var18_4++] = ScrollbarUtil2.calcString_609(var21_9).intern();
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
                ScrollbarUtil2.listOfString = var20_3;
                ScrollbarUtil2.listOfString_1 = new String[18];
                ScrollbarUtil2.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "N\u00d1#G\r\u00bb\n`Q\u0004\u00f7z_Ex\u0013\u00aaz\u000f\u00fe\u0010\u00e5s\u00ce\u0016u\u00cb\u0084\u008d\u00e6\u00c6\u0091";
                var5_15 = "N\u00d1#G\r\u00bb\n`Q\u0004\u00f7z_Ex\u0013\u00aaz\u000f\u00fe\u0010\u00e5s\u00ce\u0016u\u00cb\u0084\u008d\u00e6\u00c6\u0091".length();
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
                    var4_14 = "u\u0095\u00ea\u00cd{\u00ca\\\u00bf<\u00a5\u00a5\u00c8b\u00fbuC";
                    var5_15 = "u\u0095\u00ea\u00cd{\u00ca\\\u00bf<\u00a5\u00a5\u00c8b\u00fbuC".length();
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
        ScrollbarUtil2.listOfLong = var6_12;
        ScrollbarUtil2.listOfInteger = new Integer[6];
        ScrollbarUtil2.listOfString[14] = "*Y^0pz\u00b6\u00c2";
        ScrollbarUtil2.listOfString[15] = "\u00a9\u00a9\u00b0L\u00aam[\u00c2";
        ScrollbarUtil2.listOfString[16] = "\u00f9G/B5c\u008d\u00a0\u00f4)\")yP\u00f1h";
        ScrollbarUtil2.listOfString_2[4] = "java/lang/Boolean";
        ScrollbarUtil2.listOfString_2[7] = "java/lang/Void";
        ScrollbarUtil2.listOfString_2[13] = "java/lang/Float";
        ScrollbarUtil2.listOfString_2[16] = "java/lang/Integer";
        ScrollbarUtil2.listOfString_2[18] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_315(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_609(byte[] byArray) {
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

    private static String calcString_610(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x168E;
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
            ScrollbarUtil2.listOfString_1[n2] = ScrollbarUtil2.calcString_609(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_814(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ScrollbarUtil2.calcString_610(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_917(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_815(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x68DE;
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
            ScrollbarUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_816(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ScrollbarUtil2.calcInt_815(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_918(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_817(long l, long l2) {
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
            case 1 -> 56;
            case 2 -> 43;
            case 3 -> 38;
            case 4 -> 34;
            case 5 -> 39;
            case 6 -> 42;
            case 7 -> 58;
            case 8 -> 17;
            case 9 -> 33;
            case 10 -> 48;
            case 11 -> 52;
            case 12 -> 27;
            case 13 -> 16;
            case 14 -> 10;
            case 15 -> 14;
            case 16 -> 49;
            case 17 -> 29;
            case 18 -> 4;
            case 19 -> 6;
            case 20 -> 26;
            case 21 -> 1;
            case 22 -> 45;
            case 23 -> 60;
            case 24 -> 36;
            case 25 -> 41;
            case 26 -> 12;
            case 27 -> 46;
            case 28 -> 19;
            case 29 -> 5;
            case 30 -> 59;
            case 31 -> 55;
            case 32 -> 20;
            case 33 -> 62;
            case 34 -> 32;
            case 35 -> 63;
            case 36 -> 57;
            case 37 -> 35;
            case 38 -> 51;
            case 39 -> 61;
            case 40 -> 21;
            case 41 -> 24;
            case 42 -> 9;
            case 43 -> 47;
            case 44 -> 23;
            case 45 -> 54;
            case 46 -> 0;
            case 47 -> 44;
            case 48 -> 8;
            case 49 -> 22;
            case 50 -> 15;
            case 51 -> 3;
            case 52 -> 30;
            case 53 -> 18;
            case 54 -> 25;
            case 55 -> 50;
            case 56 -> 31;
            case 57 -> 53;
            case 58 -> 28;
            case 59 -> 40;
            case 60 -> 7;
            case 61 -> 2;
            case 62 -> 11;
            default -> 37;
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
        ScrollbarUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_681() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "d\\9\u0018``d\\.Dlo~\u0017.Zlzyfz\u0002;";
        objectArray[1] = "\n\u001b\u0016\u007fcJ\n\u001b\u0001#oE\u0010P\u0001=oP\u0017!Pe=";
        objectArray[2] = "&03X\u0015\r:*1\u0004\u000f\u0019*)z\u0015\u000b\u0011,, X\u0006\b l!\u0002\u000e\u0014:l\u001d\u0002\u0002\u0015\u001c6=\u001a\u0014";
        objectArray[3] = "#@;`[\u001a#@,<W\u00159\u000b,\"W\u0000>z~y\u000fJ";
        objectArray[4] = Boolean.TYPE;
        ScrollbarUtil2.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "31\u0003`\u0018731\u0014<\u00148)z\u0014\"\u0014-.\u000bA}C";
        objectArray[6] = "\u001dw\u001d7S.\u001dw\nk_!\u0007<\nu_4\u0000MX/\u000bp";
        objectArray[7] = Void.TYPE;
        ScrollbarUtil2.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "t\u001e\u0015_2\u0002h\u0004\u0017\u0003(\u0016x\u0007\\\u0012,\u001e~\u0002\u0006_)\u001ak\u0000\\\u0203";
        objectArray[9] = "'_\u001a:\u001dY;E\u0018f\u0007M+FSw\u0000^-\u0003\u000eq\u001bX!C\u001a:-C'A\u0018u\u0001\u007f-Y\t}\u0001K";
        objectArray[10] = "K_nz|[K_y&pTQ\u0014y8pAVe)e!";
        objectArray[11] = "{\fo|M,g\u0016m W8w\u0015&1P+qP{7K-}\u0010o|l<`\na<X";
        objectArray[12] = "dl\u00032\u0002$oc\u0012}c*dh\u0016'";
        objectArray[13] = Float.TYPE;
        ScrollbarUtil2.listOfString_2[13] = "java/lang/Float";
        objectArray[14] = "PLh\f,hLVjP6|\\U!A1oZ\u0010|G*iVPh\f\u0010hR\\jP\rxKJfL9";
        objectArray[15] = "\u0015w%\f;Q\u001ex4C\\S\u000bs4\bg";
        objectArray[16] = Integer.TYPE;
        ScrollbarUtil2.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "\u0019\u00179\u0016'\u0016\u0012\u0018(YK\u0015\u001c\u001a*\u0016g";
        objectArray[18] = Double.TYPE;
        ScrollbarUtil2.listOfString_2[18] = "java/lang/Double";
        objectArray[19] = "T\r\u00049y=H\u0017\u0006ec)X\u0014Mtd:^Q\u0016cb$HQ7~f-I";
        objectArray[20] = "\u0015m%x\u00001\tw'$\u001a%\u0019tl5\u001e-\u001fq6x\u001b)\nsl\u0393";
        objectArray[21] = "'5\u0001zoP;/\u0003&uD+,H7qL-)\u0012ztH8+H\u01a7";
        objectArray[22] = "/%QiX{/%F5Tt5nF+Ta2\u001f\u0014r\u0004";
        objectArray[23] = "fb;k\u001cvzx97\u0006bj{r&\u0002jl~(k\u000fs`>)1\u0007oz>3'\u0004fjd/k>ohi97'mye(";
        objectArray[24] = "&2s\u0013>d:(qO$p*+:^ x,.`\u0013%|9,:\u014d";
        objectArray[25] = "\u001e$u\u001c\u001c\f7\u001di\u0006\u001eP-\ty\u0005UA*\u001a\u007f@\bG1\u001cs\u0000\u001c\f\u0016\rn\u001a\u0012L\"S";
        objectArray[26] = "c7Zu\u001cg\u007f-X)\u0006so.\u00138\u0002{i+Iu\u000fbekH/\u0007~\u007fkm7\u000fki7h/\u0007~\u007f";
        objectArray[27] = ":yP,I\u00001vAc!\u0000?yR";
        objectArray[28] = "j7i\u00047Wv-kX-Cf. I)K`+z\u0004$RlkIF*@d)}";
        objectArray[29] = "\fR\u001fD\u0006+\u0010H\u001d\u0018\u001c?\u0000KV\t\u00187\u0006N\fD\u0015.\n\u000e\u0019\t\u0017;\u0010S\u0017\u0018\u0007p\u0000L\u0011\u000f\u001a*Mi5\u0003\f7\rm\u0011\u0004\u0011=\u0011A\u001e\u001e";
        objectArray[30] = "1qu0^E1qblRJ+:brR_,K3&\u0007\u001a{wm\u007f@_\u0000&9*\u0004";
        objectArray[31] = "=]\u001amY@!G\u00181CT1DS G\\7A\tmJE;\u0001\b7BY!\u00014-]P<[\u00121R`&F\u00110";
        objectArray[32] = "gYf\u001dt\u0002gYqAx\r}\u0012q_x\u0018zc#\u0001/S";
        objectArray[33] = "i\u00130d\u000bMu\t28\u0011Ye\ny)\u0015Qc\u000f#d\u0018HoO6)\u001a]u\u001288\n\u0016q\u000e%&\u001d\u0016O,>2\u0010VE\r>/\u0017LJ\u0004!/\u0015";
        objectArray[34] = "\u000ftmS\u0007\u0011\u000ftz\u000f\u000b\u001e\u0015?z\u0011\u000b\u000b\u0012N.OZJ";
        objectArray[35] = ",Aa(\u007fo,Avts`6\nvjsu1{$>\"4";
        objectArray[36] = "\u0014'dG]D\u0014's\u001bQK\u000els\u0005Q^\t\u001d!^\t\u001f";
        objectArray[37] = "Zt\u0017Q0\u0016Zt\u0000\r<\u0019@?\u0000\u0013<\fGNULe";
        objectArray[38] = "U\u0012``\u001f\u0005I\bb<\u0005\u0011Y\u000b)-\u0001\u0019_\u000es`\u0004\u001dJ\f)\u0271";
        objectArray[39] = "l\u000f]zw\u0012l\u000fJ&{\u001dvDJ8{\bq5\u0018m)L";
        objectArray[40] = "7\bTr<77\bC.08-CC00-*2\u0011oag";
        objectArray[41] = "~7\u007fI`\u0016~7h\u0015l\u0019d|h\u000bl\fc\r=T9";
        objectArray[42] = "\u0004-S8\u001bz\u0004-Dd\u0017u\u001efDz\u0017`\u0019\u0017\u0015#O%";
        objectArray[43] = "hc\t\u001ejNhc\u001eBfAr(\u001e\\fTuYO\u00032\u0017";
        objectArray[44] = "xjp0_JdprlE^ts9}AVrvc0LO~6v}NZdkxl^\u0011tt~{CK9QZwUVyUbrYVGtvgHMPyz{`Ps}";
        objectArray[45] = "gV\u0000\u0018Q8gV\u0017D]7}\u001d\u0017Z]\"zlF\u0005\u000fi";
        objectArray[46] = "]- dfsC%:+.sY/\"l'h\u0019\u001c$`,oT-\"`";
        objectArray[47] = "\u0013A<~3d\u000f[>\")p\u001fXu3-x\u0019]/~\u0137";
        objectArray[48] = "^},d$DBg.8>PRde)9CT!>>?]B!\u001b+?C";
        objectArray[49] = "\b\u001bY}\u0010\u0001\u0003\u0014H2m\u0019\u0010\u0013A{";
        objectArray[50] = "kr\u0001ti\u0011BK\u001dnkMX_\rm \\_L\u000b(}ZDJ\u0007hi\u0011c[\u001argQW\u0005";
        objectArray[51] = "rlFWeBnvD\u000b\u007fV~u\u000f\u001a{^xpUWvGt0G\u001cvChlDWzXykM\u001c9zrzT\u0015rt|jD\u001exEd";
        objectArray[52] = "@L`N1}\\Vb\u0012+iLU)\u0003/aJPsN\"xF\u0010a\u0005\"|ZLbN.gKKk\u0005mE@Zr\f&";
        objectArray[53] = "\u00195Bld\u00070\f^vf[*\u0018Nu-J-\u000bH0pL6\rDpd\u0007\u0011\u001cYjjG%B";
        objectArray[54] = "E\u00127a\u0016AY\b5=\fUI\u000b~,\b]O\u000e$a\u0005DCN%;\rXYN?-\u000eQI\u0014#a7WX\u000f<#\u0006UX";
        objectArray[55] = "J\u0003\u0010\u001f$*\u0000DI\u0001C\u03e6:\u0002D\u001f#8CV\u0013\u0019y[\u0000J\u0013\u001az4\u000bHDFC";
        objectArray[56] = "n\u0017u?\u0005B0\t'\u0002\u001cV(\u001b}n.\u0002dD+2yG>\u0007`~\u001cB0\u0019\u001a";
        objectArray[57] = "c/S~~9crT}N#x\"H\u001e*?{00/!a7$V%/5wKZ*whh-P$#(\u0007v^?1bd;R7/X";
        objectArray[58] = "^2VV\u001f+[.M\f\u007f:\r#k\u0013\u0015\b\f3L\u000f\u0019<\u001aO\tV\u0005=Xt@^\u000f.\u0000O\r\u0000\u0005,[,@\f\r2a";
        objectArray[59] = "9\u000f\u001e\u0005BwmX\u0018_!kn\u001c\u001b\u0002MY<QG_!4qX\u001b\\N?s\u000fGe";
        objectArray[60] = ".\u0016\u001c)\t>8\rH08\u001a\u001b9?\u001cu\u0019\u0000g\u0000(V/m\u0006\u00163\u00026";
        objectArray[61] = "\u0007%8\u000f\u0013U\u00164\"C|U\u0007?>R;En1,\u0006LD\b;\"R\f+\u0007%8\u000f\u0013U\u00164\"C|";
        objectArray[62] = "\u001a@\u00027.\t\u001f\\\u0019mN\u001eHA:f*\fH=Tir\u001b^[T\u007f-\u0000%";
        objectArray[63] = "\u001crYr&\u0001\u001c/^q\u0016\u001b\u0015jz.j\n\u0011la-q\u001cx|Up&\u000f\u001ev[$f`Ex@6,\u0003\btH(\u0016";
        objectArray[64] = "\u0007ar\u007fK[Y\u007f BROAmz.`\u0018\u0001='r7\u0018O5}{X\u0013Mb!B";
        objectArray[65] = "\u000bOf1e_UQ4\f|KMCn`N\u001d\u000f\u001f43\u0019\u0017^\u001b7~zT\u0001\u001ae\f$HK\\3oiDCB\t";
        objectArray[66] = "U\u000e\u0005\bQ,\u0014\u0011UC!:\n\u0012]\u0015vmTA\u0000y\u001a1\u000f\u000fKGP-\u0012\u0004";
        objectArray[67] = "\t\u0003\re=kTC\u0006=Q\u01bf7\u0002\t?16\u000f^\u0013>i";
        objectArray[68] = "lKgI09-T7\u0002@/3W?T\u0017xl\nd89(iY$B/0mG";
        objectArray[69] = "\u0001<4F,e\\|?\u001e@\u04ad?2)\u000f8k\u000em7\u0003p";
        objectArray[70] = "p\rvD+\u0004-M}\u001cG\u001bN\fr\u001e'YvPh\u001f\u007f";
        objectArray[71] = "(#]Tb$.!BX\u001e{#&[\u000erIrc\nU$\u001e$5\u0002Yqx.;V\u0019\u001e";
        objectArray[72] = "O#\u0016xL9D \u001ba|/B5\u001co\u0015#{;\u001c\u007f\u0011E\u001f @bE*\u0014\"\u0017>|";
        objectArray[73] = "1iG\u0013\u0016`4gYi\u0004d gW>S>p:;\u0002\u00124}~B\u0011Tx0";
        objectArray[74] = "E\u007f\u001d.9[\u0011(\u001btZG\u0012l\u0018)6u@!CvZX\u0010jI>:^\u0011a\u0006N!I\u0004|\u001f~9HOwx$5\u001bO\u007f\u001e.;O\u000f\u0010E  ]Es\b,(C\u007f";
        objectArray[75] = "1Y#|\u001ejl\u0019($r\u01fc\u000f\n|$Ow1\u00177x\u001f";
        objectArray[76] = "8E\u001a[{J;ED@CW.KEL/e~\r\u001a\u001b|2?\t[Q;V H@QC\u000f-MZ\u0011 B!ED+";
        objectArray[77] = "8\u000b\u000b\u001f\u0006^%@WO{\u001c5P\bY#\t/@\u0006N{\n;\u0002[M\u001d\u00005V\u001b\"A\u0012l[RMJ\u0010;\u0007k";
        objectArray[78] = "\u000eh:N_$S(1\u00163-09:\u0016I$\\%8\u0006\fD^85\fS(B:%I3";
        objectArray[79] = "],\u0001%\u001fTQb\r3bXY\u007f\n85\u000b\b+VT\u0007\bWc\u00136\u000bF[u";
        objectArray[80] = "\u0012 h9Y\u0019\to0h8\u001e\u000f?=hoIWjb?8\f\u001ccdeQ\u0017S;5";
        objectArray[81] = "_{}XF\u0012Iue\u0006}HDw~\u000b\u0010dDrd\u0012\u0010iKrB\u0005\u001bUi`c\u0012\u001cDNHe\u0005\u0018)\u001fgc\u0017GJRkk\t}";
        objectArray[82] = "BOU\t\u007f!\u001cQ\u00074f5\u0004C]XTf@\u0018\u0002497\u001dCYMm`\u001b\u0019:";
        objectArray[83] = "?v\fO\u0018\u00154u\u0001V(\u0017<c\u001fXo\u0007U=\u0010\rHP:6\u0012Z\u0014i?v\fO\u0018\u00154u\u0001V(";
        objectArray[84] = "q\u0014f#L1>\u0006|,03n\u0016b!gd7J6u0#`\u001bh1\\lr\u0001g";
        objectArray[85] = "vk\u00181o\npi\u0007=\u0013[tu\u0005a\u0013\r~h\u00016p@r`\u001f\f";
        objectArray[86] = "_S)W=\u0000\u0002\u0013\"\u000fQ\u03d4aRy\u0000i\f\u0001\u000f9\u000b1";
        objectArray[87] = "\u0011QF\u001e2s\u001d\u001fJ\bO\u007f\u0015\u0002M\u0003\u0018,DW\u0019o*/\u001b\u001eT\r&a\u0017\b";
        objectArray[88] = "\u0015\u0005\u0003(*q\u0007\u0005QxE \u001dN\u0017(?\"z\u000e\u001ay%w\u0015\u0005\u0018.yN";
        objectArray[89] = " \u0002el{[}Bn4\u0017\u01db\u001e\u0003a6w\u0006&_{7/";
        objectArray[90] = "k?-\u000fNN#?=\u0014#L\u007f!\u0015\u0014JR\u007f'\u0015\u0011_Hr]|\u001f\u001b\u001d`>?@\u001aO\u0012";
        objectArray[91] = "{Rm2Mx&\u0012fj!\u01d6ESihA%}\u000fsi\u0019";
        objectArray[92] = "n\u0016u3^\tn@-,a[hJ\u007f4?\\hP{HPZ4\u0013d+\u0013\u00055A\u0016";
        objectArray[93] = "!*Qa%x}0P9\u0018;r=s`t,r'3;jx\u007fx\\0h/#A\rjz \"yQp{x\u001f";
        objectArray[94] = "X-=3;p\u0005m6kW\u0103f,9i7-^p#ho";
        objectArray[95] = ".(\u0017\n\u00169<(EZyf(b<\u0004\u0003g3~\u001a\u001f\u0010b\u0000\u007f\u0004\u001e\u0005\u0006{kD\u0003@ipi\u0013_y";
        objectArray[96] = "g\u00162B\u0018ygK5A(vb\u0014=8Tufr.\u0010Eb2C \u0007Bi\u0003H#AH!lC!\u0016\u0014\u00189\u0000i\u0019\u0011w2\u0002>E(rlKa\u0016Nxb\u001f!y";
        objectArray[97] = "pw8R\u00138ao9P+p\u0000o>V\u0012f?~|SV\\q!z\u0014\u0011c`c\u007fP+";
        objectArray[98] = "\u0000~\u0003C~\u001b\u0005v\u001d]\u001b\u0001BC\u001f^w\r_ce\u0005t\u0005Y|\u001cQ#\u0003\u0003\u001f_M#\u0000\u0000pTOt\\9";
        objectArray[99] = "Uh\u00027A\u001d\u001ft\u001f<3F\u0003q\u0006 _tT=Wx3\u001f\u0002tW?U\u001b\u0011w\u001bG\u000eM\u0014r\\$CA\u001clf";
        objectArray[100] = "\u001f\r!K:d\u0005N)\u0013\u0002:\u001d\u001du\u0016UmFA.F\u00027\u0001@ B2-BHx";
        objectArray[101] = "yW\u0010\u0006\u001c-'IB;\u00059?[\u0018W7ir\nO;\u0005j,J\u0002Y\t$ \\\u007f\u0001\u000f1#X\u0006UX7y;";
        objectArray[102] = "$#WTu\fyc\\\f\u0019\u0202\u001a\"S\u000eyQ\"~I\u000f!";
        objectArray[103] = "\fu1TK5\u000blzVq8\fk,[\u001c\u0016\u0007i\u0001\\\u00162\tN7Q\r42o&T\u00102\u0016t,^10\fy/U\u000bY\fl-\u0005\rc\nn2\tq";
        objectArray[104] = "h?vu::) &>J,7#.h\u001d{itv\u0004p.9s6}.0k";
        objectArray[105] = " \u001f'd\u001c\u0016?\u0007z7g\u0007&\b#20Y~[}^\u001f\u00067\u0014$'\u0017T:]";
        objectArray[106] = "JtN7\"1\u00174EoN\u01b3tqS7.h\u001bzQ`rQI%[pt2\u0004)SnN";
        objectArray[107] = "5xP\u001d\u001e\n5%W\u001e.\u00050z_gR\u00064\\TZD\u0002+\u001cKI^\u001a2eC\u001bSSQv\\\u001f\u001e\u00047|RK^k";
        objectArray[108] = "}>t\u0014\b\u001cl/nXg\u0003r<QM\u0003\u001fy@eK^R{&oE\n\u0012\u0014";
        objectArray[109] = "\u001cp)SG\u0003Tp9H*\u0405ek+LU\u0003\b#+\\N";
        objectArray[110] = "\u000bS9\u001ayFV\u0015p\u000ed:H\u0006f\u0012~F_\u0011R\u001eyFS\rf\b\u0005\u0003\n\u0011gJ>J\u0002\u001bt\u0012\u0005\u0007\\\u0011vIfJP\u0019hs";
        objectArray[111] = "\u001aJO\u000e|%\u001cHP\u0002\u0000z\u0011OITlH@\n\u0018\b?\u001f\u001aJO\u000e|%\u001cHP\u0002\u0000";
        objectArray[112] = "xQo\u0016}\u0019&O=+d\r>]gGV^{\u0004=+;\u0012z]9D0\u0010-\u0001\u0000";
        objectArray[113] = "\u000e\u0007;n`\u000eSG06\f\u05550\t&'t\u0000\u0001V8+<";
        objectArray[114] = "Fe\u0000boL\u000ee\u0010y\u0002NR{8ykPR}1t}!\u000ehX#pBM7Yq\u0002";
        objectArray[115] = "n?0/>c0!b\u0012'w(38~\u0015'kif\u0012xhl3f}sj;o_";
        objectArray[116] = "sg\u0012:4_.'\u0019bX\u00c3Mi\u000fs Q|6\u0011\u007fh";
        objectArray[117] = "5nQ\u0000\u001bR(%\rPf\u00164%\\AfQ7$N\u0007\u0005\u001c;,P=";
        objectArray[118] = "3<(\u001evY$\"8EJ\u02a1_ i^!\u0013530\u00141";
        objectArray[119] = "g_mpQKc\u0014>x\u000fzre$\"\u0015CdZ5`\u0010\u0007^\u0014jfW@a\u0005(c\u0013z";
        objectArray[120] = "B\u0011TH\f*BG\fW3hINJ^tx \u001bX\u000b\rdCX\u0007\n_\u0016B\u0011TH\f*BG\fW3";
        objectArray[121] = "\u001f\u0001\u001e\b\u0018\t\fXT\u0018c\u02cdq\u000b\u0016[\u0003Z\u001e\u0000\u0014\f_c";
        objectArray[122] = "Pnj\u001a8B\u000ep8'!V\u0016bbK\u0013\u0000T>8\u001aD\n\u0005:;U'IZ;i'";
        objectArray[123] = "Y<Et2+YaBw\u0002%P$}\"f'V$K#B-A2O5Y.Z$&%ms\r7@/c'MX";
        objectArray[124] = "\u007fSp[!\u0000!M\"f3\u0018([s1fHy\u0003\u001f\u001d/F5\u0007g\u001e/\u0018.";
        objectArray[125] = ",Ul\u001d]Wq\u0015gE1\u050d\u0012ThGQ\n*\brF\t";
        objectArray[126] = "Yc3RE4Uv0\u0019\u007f\u00c26 5S\u00110\ri=Y\u0002h6";
        objectArray[127] = "_\u0014:DZHD\b\u007f\u00118\u0016S\u0006CM@\u0004Bzm\u001aS\u0010QE\u007f\u001a\u0001@>";
        objectArray[128] = "U^\rGZ\f\b\u001e\u0006\u001f6\u04f3k_\t\u001dVQS\u0003\u0013\u001c\u000e";
        objectArray[129] = "R\u000fE<y?L\bE(A'[m\u001e6}3@\u0015_)-x";
        Object[] objectArray2 = objectArray;
        objectArray[130] = "\n\u0010G8[#P\u0001G;:9\u0004\u0007q U\"\u00150O Q!%\u0016O(KB\u0003\u0014\u0012qU$\t\u001aF1:\u007f\u0007\u0001T{Y2\u000b\tJA";
    }

    private static Class calcClass_603(long l, long l2) {
        Class<?> clazz = null;
        int n = ScrollbarUtil2.calcInt_817(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ScrollbarUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1809(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1810(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1811(long l, long l2) {
        int n = ScrollbarUtil2.calcInt_817(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ScrollbarUtil2.calcClass_603(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScrollbarUtil2.calcClass_603(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScrollbarUtil2.calcField_1809(clazz3, string2, clazz2)) != null) {
                    ScrollbarUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScrollbarUtil2.calcField_1810(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScrollbarUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScrollbarUtil2.calcClass_603(877704314581762L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1809(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1810(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1811(long l, long l2) {
        int n = ScrollbarUtil2.calcInt_817(l, l2);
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
                clazz3 = ScrollbarUtil2.calcClass_603(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScrollbarUtil2.calcClass_603(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScrollbarUtil2.calcMethod_1809(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScrollbarUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScrollbarUtil2.calcClass_603(877704314581762L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScrollbarUtil2.calcMethod_1810(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScrollbarUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScrollbarUtil2.calcClass_603(877704314581762L, 0L);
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

    private static MethodHandle calcMethodHandle_603(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00eb' || c == '\u00a3' || c == 'P' || c == 'k') {
                field = ScrollbarUtil2.calcField_1811(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ScrollbarUtil2.calcMethod_1811(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_815(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ScrollbarUtil2.calcMethodHandle_603(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_919(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScrollbarUtil2.class, "calcObject_814", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ScrollbarUtil2.class, "calcInt_816", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ScrollbarUtil2.class, "calcObject_815", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

