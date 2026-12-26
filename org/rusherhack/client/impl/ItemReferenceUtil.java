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
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Tuple;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.StringBufferUtil32;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventDirectionBlockPos;
import org.rusherhack.client.impl.events.game.EventItemStackLivingEntity;
import org.rusherhack.client.impl.events.game.UnsupportedOperationExceptionUtil;
import org.rusherhack.client.impl.events.game.UnsupportedOperationExceptionUtil2;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ItemReferenceUtil
extends ToggleableModule {
    private final NumberSetting<Double> numberSetting;
    private static final int CONST_1837;
    private final StringSetting stringSetting;
    private final StringSetting stringSetting_1;
    private final BooleanSetting booleanSetting;
    private final StringSetting stringSetting_2;
    private final StringSetting stringSetting_3;
    private final Timer timer;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private static final int CONST_1846;
    private static final int CONST_1847;
    private final StringSetting stringSetting_4;
    private final StringSetting stringSetting_5;
    private final StringSetting stringSetting_6;
    private long longValue;
    private Tuple<Vec3, Long> Tuple;
    private static final int CONST_1853;
    private final StringSetting stringSetting_7;
    private static final int CONST_1855;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final Timer timer_1;
    private final HashMap<Block, Integer> hashMap;
    private final Map<LivingEntity, Integer> map;
    private final BooleanSetting booleanSetting_5;
    private final StringSetting stringSetting_8;
    private final HashMap<Block, Integer> hashMap_1;
    private final StringSetting stringSetting_9;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final BooleanSetting booleanSetting_8;
    private static final int CONST_1868 = 0;
    private final StringSetting stringSetting_10;
    private final BooleanSetting booleanSetting_9;
    private final Stack<String> stack;
    private final StringSetting stringSetting_11;
    private final StringSetting stringSetting_12;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map_1;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_2;
    private static final long longValue_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        long l = longValue_1 ^ 0x66FDFCF28D13L;
        ItemReferenceUtil itemReferenceUtil = object2;
        Object object2 = object;
        Object object3 = object = itemReferenceUtil;
        ((ItemReferenceUtil)object3).timer.reset();
        ((ItemReferenceUtil)object3).stack.clear();
        ((ItemReferenceUtil)object3).Tuple = null;
    }

    public ItemReferenceUtil() {
        long l = longValue_1 ^ 0x1A6F72660E22L;
        ItemReferenceUtil itemReferenceUtil = this;
        long cfr_ignored_0 = 0x7362DD529A8EE8D3L ^ l;
        long cfr_ignored_1 = 0x4B43DA5119377965L ^ l;
        super("Announcer", "Announces what you are doing in chat", ModuleCategory.CHAT);
        ItemReferenceUtil itemReferenceUtil2 = this;
        long cfr_ignored_2 = 0x7966C3BEFD5C7F03L ^ l;
        long cfr_ignored_3 = 0x71B8D49910CA3455L ^ l;
        this.booleanSetting_1 = new BooleanSetting("ClientSide", "Only show the messages to you", (3 ^ 3) != 0);
        ItemReferenceUtil itemReferenceUtil3 = this;
        long cfr_ignored_4 = 0xA00D74FE2D827C4L ^ l;
        long cfr_ignored_5 = 0x15A6221AAE10619EL ^ l;
        itemReferenceUtil2.booleanSetting_4 = new BooleanSetting("Others", "Announce other player's actions", 5 >> 2);
        ItemReferenceUtil itemReferenceUtil4 = this;
        long cfr_ignored_6 = 0x6A5E8EE5F1EC785FL ^ l;
        long cfr_ignored_7 = 0x47F9DF8CB9D5AE78L ^ l;
        this.numberSetting = new NumberSetting<Double>("Delay", "Delay in seconds between messages", 5.0, 1.0, 30.0).incremental(0.5);
        ItemReferenceUtil itemReferenceUtil5 = this;
        long cfr_ignored_8 = 0x6EE21D7E9D3DD75EL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Walking", 5 >> 2);
        ItemReferenceUtil itemReferenceUtil6 = this;
        long cfr_ignored_9 = 0x5D12B02DD41A3502L ^ l;
        long cfr_ignored_10 = 0x7FFD7935BE0C0D8FL ^ l;
        this.stringSetting_3 = new StringSetting("String", "I just moved [distance] feet!").setNameVisible(3 >> 2);
        ItemReferenceUtil itemReferenceUtil7 = this;
        long cfr_ignored_11 = 0x67D216F201FC8E74L ^ l;
        this.booleanSetting_9 = new BooleanSetting("Break", (4 ^ 5) != 0);
        ItemReferenceUtil itemReferenceUtil8 = this;
        long cfr_ignored_12 = 0x2F6EF654C129AE07L ^ l;
        long cfr_ignored_13 = 0x74171EED0AC6CDF5L ^ l;
        this.stringSetting_8 = new StringSetting("String", "I just broke [number] [block]!").setNameVisible((3 & 4) != 0);
        ItemReferenceUtil itemReferenceUtil9 = this;
        long cfr_ignored_14 = 0x559C3B981F188677L ^ l;
        this.booleanSetting_6 = new BooleanSetting("Place", 3 >> 1);
        ItemReferenceUtil itemReferenceUtil10 = this;
        long cfr_ignored_15 = 0x6E5AE313399AB7FAL ^ l;
        long cfr_ignored_16 = 0x7C5D8740B568E286L ^ l;
        this.stringSetting_4 = new StringSetting("String", "I just placed [number] [block]!").setNameVisible(3 >> 2);
        ItemReferenceUtil itemReferenceUtil11 = this;
        long cfr_ignored_17 = 0x3BE58BB3F260AE38L ^ l;
        this.booleanSetting_7 = new BooleanSetting("Pickup", (3 & 5) != 0);
        ItemReferenceUtil itemReferenceUtil12 = this;
        long cfr_ignored_18 = 0x1289C216372D25E4L ^ l;
        long cfr_ignored_19 = 0x48A372E1CD591F32L ^ l;
        this.stringSetting_10 = new StringSetting("String", "[player] just picked up [number] [item]!").setNameVisible((3 ^ 3) != 0);
        ItemReferenceUtil itemReferenceUtil13 = this;
        long cfr_ignored_20 = 0x4BD8F4C94EE8F4F9L ^ l;
        this.booleanSetting_8 = new BooleanSetting("XP", (4 ^ 5) != 0);
        ItemReferenceUtil itemReferenceUtil14 = this;
        long cfr_ignored_21 = 0x6E5AE313399AB7FAL ^ l;
        long cfr_ignored_22 = 0x48F0429B2C195E5FL ^ l;
        this.stringSetting_7 = new StringSetting("String", "[player] just got [number] XP!").setNameVisible((2 & 5) != 0);
        ItemReferenceUtil itemReferenceUtil15 = this;
        long cfr_ignored_23 = 0x52D3D316C63C9F99L ^ l;
        this.booleanSetting_5 = new BooleanSetting("Eating", 5 >> 2);
        ItemReferenceUtil itemReferenceUtil16 = this;
        long cfr_ignored_24 = 0x1289C216372D25E4L ^ l;
        long cfr_ignored_25 = 0x755E7A567A15AB02L ^ l;
        this.stringSetting_5 = new StringSetting("String", "[player] just ate a [item]!").setNameVisible((3 & 4) != 0);
        ItemReferenceUtil itemReferenceUtil17 = this;
        long cfr_ignored_26 = 0x51EF870CA41A010AL ^ l;
        this.booleanSetting = new BooleanSetting("Drinking", 5 >> 2);
        ItemReferenceUtil itemReferenceUtil18 = this;
        long cfr_ignored_27 = 0x6E5AE313399AB7FAL ^ l;
        long cfr_ignored_28 = 0x696C829EB5943098L ^ l;
        this.stringSetting_2 = new StringSetting("String", "[player] just drank a [item]!").setNameVisible(5 >> 3);
        ItemReferenceUtil itemReferenceUtil19 = this;
        long cfr_ignored_29 = 0x128F0801ADC35CEFL ^ l;
        long cfr_ignored_30 = 0x6E75FBB832065588L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Time", "Announce changes of the game time", (2 ^ 3) != 0);
        ItemReferenceUtil itemReferenceUtil20 = this;
        long cfr_ignored_31 = 0x4AC67E1FB107008L ^ l;
        long cfr_ignored_32 = 0x1895DDD5276D6241L ^ l;
        this.stringSetting_12 = new StringSetting("Day", "It's a nice day outside!").setNameVisible(5 >> 3);
        ItemReferenceUtil itemReferenceUtil21 = this;
        long cfr_ignored_33 = 0x70F0432FE58F5FA8L ^ l;
        long cfr_ignored_34 = 0x41432C49758E8BF7L ^ l;
        this.stringSetting_9 = new StringSetting("Noon", "It is now noon!").setNameVisible(5 >> 3);
        ItemReferenceUtil itemReferenceUtil22 = this;
        long cfr_ignored_35 = 0x138AECE476A25430L ^ l;
        long cfr_ignored_36 = 0x6AA6DF15F7EC5AA4L ^ l;
        this.stringSetting_11 = new StringSetting("Sunset", "The sun is setting!").setNameVisible(3 >> 2);
        ItemReferenceUtil itemReferenceUtil23 = this;
        long cfr_ignored_37 = 0x3AC3C114FB903164L ^ l;
        long cfr_ignored_38 = 0x13293CB527412BF1L ^ l;
        this.stringSetting_1 = new StringSetting("Night", "It's getting dark outside!").setNameVisible(3 >> 2);
        ItemReferenceUtil itemReferenceUtil24 = this;
        long cfr_ignored_39 = 0x1615B12726E8C7F9L ^ l;
        long cfr_ignored_40 = 0x5575914A08388BFBL ^ l;
        this.stringSetting_6 = new StringSetting("Midnight", "It is now midnight!").setNameVisible((3 & 4) != 0);
        ItemReferenceUtil itemReferenceUtil25 = this;
        long cfr_ignored_41 = 0x1E03755C9BE7078DL ^ l;
        long cfr_ignored_42 = 0x77E88EFEB0B3E477L ^ l;
        this.stringSetting = new StringSetting("Sunrise", "The sun is rising!").setNameVisible((2 & 5) != 0);
        ItemReferenceUtil itemReferenceUtil26 = this;
        this.timer = new Timer();
        ItemReferenceUtil itemReferenceUtil27 = this;
        this.timer_1 = new Timer();
        itemReferenceUtil.longValue = 0L;
        ItemReferenceUtil itemReferenceUtil28 = this;
        itemReferenceUtil.stack = new Stack();
        itemReferenceUtil.Tuple = null;
        ItemReferenceUtil itemReferenceUtil29 = this;
        this.map = Collections.synchronizedMap(new LinkedHashMap());
        ItemReferenceUtil itemReferenceUtil30 = this;
        itemReferenceUtil29.hashMap = new HashMap();
        ItemReferenceUtil itemReferenceUtil31 = this;
        this.hashMap_1 = new HashMap();
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[3 ^ 3] = this.stringSetting_3;
        this.booleanSetting_2.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4 ^ 5];
        settingArray2[3 & 4] = this.stringSetting_8;
        this.booleanSetting_9.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[3 & 5];
        settingArray3[3 >> 2] = this.stringSetting_4;
        this.booleanSetting_6.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[3 & 5];
        settingArray4[3 >> 2] = this.stringSetting_10;
        this.booleanSetting_7.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[3 & 5];
        settingArray5[3 & 4] = this.stringSetting_7;
        this.booleanSetting_8.addSubSettings(settingArray5);
        Setting[] settingArray6 = new Setting[3 & 5];
        settingArray6[5 >> 3] = this.stringSetting_5;
        this.booleanSetting_5.addSubSettings(settingArray6);
        Setting[] settingArray7 = new Setting[5 >> 2];
        settingArray7[2 & 5] = this.stringSetting_2;
        this.booleanSetting.addSubSettings(settingArray7);
        long cfr_ignored_43 = 0x31999225C7A232ACL ^ l;
        Setting[] settingArray8 = new Setting[6];
        settingArray8[3 & 4] = this.stringSetting_12;
        settingArray8[4 ^ 5] = this.stringSetting_9;
        settingArray8[2] = this.stringSetting_11;
        settingArray8[3] = this.stringSetting_1;
        settingArray8[4] = this.stringSetting_6;
        settingArray8[5] = this.stringSetting;
        this.booleanSetting_3.addSubSettings(settingArray8);
        long cfr_ignored_44 = 0x5CD03733BFE3E021L ^ l;
        Setting[] settingArray9 = new Setting[11];
        settingArray9[2 & 5] = this.booleanSetting_1;
        settingArray9[3 >> 1] = this.booleanSetting_4;
        settingArray9[2] = this.numberSetting;
        settingArray9[3] = this.booleanSetting_2;
        settingArray9[4] = this.booleanSetting_9;
        settingArray9[5] = this.booleanSetting_6;
        long cfr_ignored_45 = 0x11532553E103D17L ^ l;
        settingArray9[6] = this.booleanSetting_7;
        long cfr_ignored_46 = 0x28783C9EECC2CB48L ^ l;
        settingArray9[7] = this.booleanSetting_8;
        long cfr_ignored_47 = 0x4F4686BCD6A0B4CDL ^ l;
        settingArray9[8] = this.booleanSetting_5;
        long cfr_ignored_48 = 0x5BE09D8A29E78614L ^ l;
        settingArray9[9] = this.booleanSetting;
        long cfr_ignored_49 = 0x23FCB8EDE8132EB7L ^ l;
        settingArray9[10] = this.booleanSetting_3;
        this.registerSettings(settingArray9);
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventPacketReceive_2(EventPacket$Receive var1_1) {
        block23: {
            block29: {
                block28: {
                    block26: {
                        block27: {
                            block25: {
                                block24: {
                                    block22: {
                                        block21: {
                                            block20: {
                                                block19: {
                                                    var2_2 = ItemReferenceUtil.longValue_1 ^ 88397433022506L;
                                                    var4_3 = PlayerInfoUtil.getString_4();
                                                    v0 = this;
                                                    this = var1_1;
                                                    var1_1 = v0;
                                                    v1 = (Boolean)var1_1.booleanSetting_8.getValue();
                                                    if (var4_3 != null) break block19;
                                                    if (!v1) break block20;
                                                    v1 = (Boolean)var1_1.booleanSetting_7.getValue();
                                                }
                                                if (v1) break block21;
                                            }
                                            return;
                                        }
                                        v2 = var5_4 = this.getPacket();
                                        if (var4_3 != null) break block22;
                                        if (!(v2 instanceof ClientboundTakeItemEntityPacket)) break block23;
                                        v2 = var5_4;
                                    }
                                    this = (ClientboundTakeItemEntityPacket)v2;
                                    var37_5 = Globals.Minecraft;
                                    var41_6 = this.method_11912();
                                    var40_7 = var37_5.level;
                                    var5_4 = var40_7.method_8469(var41_6);
                                    v3 = var5_4 instanceof Player;
                                    if (var4_3 != null) break block24;
                                    if (!v3) break block25;
                                    var7_8 = Globals.Minecraft;
                                    var11_9 = var7_8.player;
                                    var10_10 = var5_4;
                                    v3 = var10_10.equals((Object)var11_9);
                                }
                                if (var4_3 != null) break block26;
                                if (v3) break block27;
                                v3 = (Boolean)var1_1.booleanSetting_4.getValue();
                                if (var4_3 != null) break block26;
                                if (v3) break block27;
                            }
                            return;
                        }
                        v4 = var5_4;
                        if (var4_3 != null) ** GOTO lbl52
                        var14_11 = Globals.Minecraft;
                        var18_12 = var14_11.player;
                        var17_13 = v4;
                        v3 = var17_13.equals((Object)var18_12);
                    }
                    if (v3) {
                        v5 = "I";
                    } else {
                        v4 = var5_4;
lbl52:
                        // 2 sources

                        var21_14 = v4;
                        v5 = var21_14.method_5477().getString();
                    }
                    var6_15 = v5;
                    var44_16 = Globals.Minecraft;
                    var48_17 = this.method_11915();
                    var47_18 = var44_16.level;
                    this = var47_18.method_8469(var48_17);
                    v6 = this instanceof ExperienceOrb;
                    if (var4_3 == null) {
                        if (v6) {
                            v6 = (Boolean)var1_1.booleanSetting_8.getValue();
                            if (var4_3 == null) {
                                if (v6) {
                                    var24_19 = (ExperienceOrb)this;
                                    var1_1.map.put((LivingEntity)var5_4, var1_1.map.getOrDefault(var5_4, 2 & 5) + var24_19.method_5919());
                                    return;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            v6 = this instanceof ItemEntity;
                        }
                    }
                    if (var4_3 != null) break block28;
                    if (!v6) break block23;
                    v7 = var1_1;
                    if (var4_3 != null) break block29;
                    v6 = (Boolean)v7.booleanSetting_7.getValue();
                }
                if (!v6) break block23;
                v7 = var1_1;
            }
            2620550529037495847L ^ var2_2;
            5045519754012717173L ^ var2_2;
            var27_20 = (ItemEntity)this;
            var30_21 = var27_20.method_6983();
            3139313160064461722L ^ var2_2;
            var33_22 = (ItemEntity)this;
            var36_23 = var33_22.method_6983();
            super.doString_1(((String)v7.stringSetting_10.getValue()).replace("[player]", var6_15).replace("[number]", String.valueOf(var30_21.method_7947())).replace("[item]", var36_23.method_7964().getString()), 3 >> 1);
        }
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventItemStackLivingEntity(EventItemStackLivingEntity var1_1) {
        block16: {
            block17: {
                block15: {
                    block14: {
                        var2_2 = ItemReferenceUtil.longValue_1 ^ 47175650494119L;
                        var4_3 = PlayerInfoUtil.getString_4();
                        v0 = this;
                        this = var1_1;
                        var1_1 = v0;
                        v1 = (Boolean)var1_1.booleanSetting_5.getValue();
                        if (var4_3 != null) break block14;
                        if (v1) break block15;
                        v1 = (Boolean)var1_1.booleanSetting.getValue();
                    }
                    if (!v1) {
                        return;
                    }
                }
                var7_4 = this;
                var5_5 = ((EventItemStackLivingEntity)var7_4).getclass_1309();
                var10_6 = Globals.Minecraft;
                var14_7 = var10_6.player;
                var13_8 = var5_5;
                v2 = ((Entity)var13_8).equals((Object)var14_7);
                if (var4_3 != null) break block16;
                if (v2) break block17;
                v2 = (Boolean)var1_1.booleanSetting_4.getValue();
                if (var4_3 == null) {
                    if (!v2) {
                        return;
                    } else {
                        ** GOTO lbl27
                    }
                }
                break block16;
            }
            v3 = var5_5;
            if (var4_3 != null) ** GOTO lbl39
            var17_9 = Globals.Minecraft;
            var21_10 = var17_9.player;
            var20_11 = v3;
            v2 = ((Entity)var20_11).equals((Object)var21_10);
        }
        if (v2) {
            v4 = "I";
        } else {
            v3 = var5_5;
lbl39:
            // 2 sources

            var24_12 = v3;
            v4 = ((Entity)var24_12).method_5477().getString();
        }
        var6_13 = v4;
        var27_14 = this;
        var30_15 = this = ((EventItemStackLivingEntity)var27_14).getclass_1799();
        switch (StringBufferUtil32.CONST_3912[((ItemStack)var30_15).method_7976().ordinal()]) {
            case 1: {
                if (!((Boolean)var1_1.booleanSetting_5.getValue()).booleanValue()) break;
                v5 = var1_1;
                1408170146617943322L ^ var2_2;
                572172925139204076L ^ var2_2;
                var33_16 = this;
                super.doString_1(((String)v5.stringSetting_5.getValue()).replace("[player]", var6_13).replace("[item]", ((ItemStack)var33_16).method_7964().getString()), (boolean)(3 & 5));
                return;
            }
            case 2: {
                v6 = var1_1;
                if (var4_3 == null) {
                    if (!((Boolean)v6.booleanSetting.getValue()).booleanValue()) break;
                    v6 = var1_1;
                }
                1408170146617943322L ^ var2_2;
                2466054348306971879L ^ var2_2;
                var36_17 = this;
                super.doString_1(((String)v6.stringSetting_2.getValue()).replace("[player]", var6_13).replace("[item]", ((ItemStack)var36_17).method_7964().getString()), (boolean)(2 ^ 3));
            }
        }
    }

    private void doString_1(String object, boolean bl) {
        long l = longValue_1 ^ 0x5EA73E5CB7ABL;
        String string = PlayerInfoUtil.getString_4();
        ItemReferenceUtil itemReferenceUtil = object2;
        Object object2 = object;
        object = itemReferenceUtil;
        boolean bl2 = bl;
        if (string == null) {
            if (bl2) {
                ((ItemReferenceUtil)object).stack.push((String)object2);
                return;
            }
            bl2 = ((ItemReferenceUtil)object).stack.add((String)object2);
        }
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate var1_1) {
        block35: {
            block23: {
                block32: {
                    block33: {
                        block28: {
                            block29: {
                                block31: {
                                    block30: {
                                        block27: {
                                            block25: {
                                                block26: {
                                                    block24: {
                                                        var2_2 = ItemReferenceUtil.longValue_1 ^ 47058544173125L;
                                                        var4_3 = PlayerInfoUtil.getString_4();
                                                        v0 = this;
                                                        this = var1_1;
                                                        v1 = var1_1 = v0;
                                                        if (var4_3 != null) break block24;
                                                        if (!((Boolean)v1.booleanSetting_2.getValue()).booleanValue()) ** GOTO lbl41
                                                        v1 = var1_1;
                                                    }
                                                    if (var4_3 != null) break block25;
                                                    if (v1.Tuple != null) break block26;
                                                    v1 = var1_1;
                                                    var10_4 = Globals.Minecraft;
                                                    var13_5 = var10_4.player;
                                                    var1_1.Tuple = new Tuple((Object)((Entity)var13_5).method_73189(), (Object)System.currentTimeMillis());
                                                    break block25;
                                                }
                                                if (!((double)(System.currentTimeMillis() - (Long)var1_1.Tuple.method_15441()) >= (Double)var1_1.numberSetting.getValue() * 1000.0)) ** GOTO lbl41
                                                var16_6 = Globals.Minecraft;
                                                var19_7 = var16_6.player;
                                                this = ((Entity)var19_7).method_73189();
                                                var5_8 = (int)this.method_1022((Vec3)var1_1.Tuple.method_15442());
                                                if (var5_8 > 2) {
                                                    v2 = var1_1;
                                                    8194455280601526076L ^ var2_2;
                                                    super.doString_1(((String)v2.stringSetting_3.getValue()).replace("[distance]", String.valueOf(var5_8)), 3 >> 2);
                                                    v1 = var1_1;
                                                    var1_1.Tuple = new Tuple((Object)this, (Object)System.currentTimeMillis());
                                                } else {
                                                    var1_1.Tuple = new Tuple((Object)((Vec3)var1_1.Tuple.method_15442()), (Object)System.currentTimeMillis());
lbl41:
                                                    // 3 sources

                                                    v1 = var1_1;
                                                }
                                            }
                                            v3 = ((Boolean)v1.booleanSetting_3.getValue()).booleanValue();
                                            if (var4_3 != null) break block27;
                                            if (v3 == false) ** GOTO lbl-1000
                                            var30_10 = Globals.Minecraft;
                                            var33_11 = var30_10.level;
                                            v3 = (int)(((Level)var33_11).method_8532() % ItemReferenceUtil.longValue_2);
                                        }
                                        block0 : switch (v3 ? 1 : 0) {
                                            case 0: {
                                                v4 = var1_1;
lbl53:
                                                // 2 sources

                                                while (true) {
                                                    super.doString_1((String)v4.stringSetting_12.getValue(), (boolean)(3 & 4));
                                                    v5 = var1_1;
                                                    break block0;
                                                    break;
                                                }
                                            }
                                            case 6000: {
                                                v6 = var1_1;
                                                super.doString_1((String)v6.stringSetting_9.getValue(), (boolean)(3 ^ 3));
                                                v5 = var1_1;
                                                break;
                                            }
                                            case 12000: {
                                                v7 = var1_1;
                                                super.doString_1((String)v7.stringSetting_11.getValue(), 3 >> 2);
                                                v5 = var1_1;
                                                break;
                                            }
                                            case 14000: {
                                                v8 = var1_1;
                                                super.doString_1((String)v8.stringSetting_1.getValue(), (boolean)(2 & 5));
                                                v5 = var1_1;
                                                break;
                                            }
                                            case 18000: {
                                                v9 = var1_1;
                                                super.doString_1((String)v9.stringSetting_6.getValue(), (boolean)(3 & 4));
                                                v5 = var1_1;
                                                if (var4_3 == null) break;
                                                ** continue;
                                            }
                                            case 23000: {
                                                v10 = var1_1;
                                                super.doString_1((String)v10.stringSetting.getValue(), (boolean)(3 ^ 3));
                                            }
                                            default: lbl-1000:
                                            // 2 sources

                                            {
                                                v5 = var1_1;
                                            }
                                        }
                                        v11 = ((Boolean)v5.booleanSetting_8.getValue()).booleanValue();
                                        if (var4_3 != null) break block28;
                                        if (v11 == 0) break block29;
                                        v11 = (int)var1_1.timer_1.passed(3000.0);
                                        if (var4_3 != null) break block28;
                                        if (v11 == 0) break block29;
                                        this = var1_1.map.entrySet().iterator();
                                        v12 = this;
                                        if (var4_3 != null) break block30;
                                        if (!v12.hasNext()) break block31;
                                        v12 = this.next();
                                    }
                                    var5_9 = (Map.Entry)v12;
                                    var6_12 = (LivingEntity)var5_9.getKey();
                                    v13 /* !! */  = var6_12;
                                    if (var4_3 != null) ** GOTO lbl118
                                    var22_13 = Globals.Minecraft;
                                    var25_15 = v13 /* !! */ ;
                                    var26_14 = var22_13.player;
                                    if (((Entity)var25_15).equals((Object)var26_14)) {
                                        v14 = "I";
                                    } else {
                                        v13 /* !! */  = var6_12;
lbl118:
                                        // 2 sources

                                        var29_16 = v13 /* !! */ ;
                                        v14 = ((Entity)var29_16).method_5477().getString();
                                    }
                                    var7_17 = v14;
                                    var8_18 = (Integer)var5_9.getValue();
                                    v15 = var1_1;
                                    266745478779766984L ^ var2_2;
                                    8316212147655221405L ^ var2_2;
                                    super.doString_1(((String)v15.stringSetting_7.getValue()).replace("[player]", (CharSequence)var7_17).replace("[number]", String.valueOf(var8_18)), 3 >> 1);
                                    this.remove();
                                }
                                var1_1.timer_1.reset();
                            }
                            v11 = (cfr_temp_0 = (double)(System.currentTimeMillis() - var1_1.longValue) - (Double)var1_1.numberSetting.getValue() * 1000.0) == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                        }
                        if (var4_3 == null) {
                            if (v11 < 0) {
                                return;
                            }
                            v11 = (int)((Boolean)var1_1.booleanSetting_6.getValue()).booleanValue();
                        }
                        if (var4_3 != null) break block32;
                        if (v11 == 0) break block33;
                        v11 = (int)var1_1.hashMap_1.isEmpty();
                        if (var4_3 != null) break block32;
                        if (v11 != 0) break block33;
                        this = null;
                        var5_8 = 3 ^ 3;
                        var6_12 = var1_1.hashMap_1.entrySet().iterator();
                        while (var6_12.hasNext()) {
                            block34: {
                                var7_17 = (Map.Entry)var6_12.next();
                                var8_19 = (Block)var7_17.getKey();
                                v16 = (Integer)var7_17.getValue();
                                if (var4_3 != null) break block34;
                                v17 = var5_8;
                                if (var4_3 != null) ** GOTO lbl197
                                if (v16 <= v17) continue;
                                this = var8_19;
                                v16 = var5_8 = var9_20;
                            }
                            if (var4_3 == null) continue;
                        }
                        v18 = var1_1;
                        1544255986319896050L ^ var2_2;
                        5697955572375771313L ^ var2_2;
                        super.doString_1(((String)v18.stringSetting_4.getValue()).replace("[block]", this.method_9518().getString()).replace("[number]", String.valueOf(var5_8)), 3 >> 1);
                        var1_1.hashMap_1.remove(this);
                    }
                    v19 = var1_1;
                    if (var4_3 != null) break block35;
                    v11 = (int)((Boolean)v19.booleanSetting_9.getValue()).booleanValue();
                }
                if (v11 == 0) break block23;
                v19 = var1_1;
                if (var4_3 != null) break block35;
                if (v19.hashMap.isEmpty()) break block23;
                this = null;
                var5_8 = 3 & 4;
                for (Object var7_17 : var1_1.hashMap.entrySet()) {
                    block36: {
                        var8_19 = (Block)var7_17.getKey();
                        v20 = (Integer)var7_17.getValue();
                        if (var4_3 != null) break block23;
                        v21 = v20;
                        if (var4_3 != null) break block36;
                        v17 = var5_8;
lbl197:
                        // 2 sources

                        if (v21 <= v17) continue;
                        this = var8_19;
                        v21 = var5_8 = var9_20;
                    }
                    if (var4_3 == null) continue;
                }
                v22 = var1_1;
                872200028463452327L ^ var2_2;
                5697955572375771313L ^ var2_2;
                super.doString_1(((String)v22.stringSetting_8.getValue()).replace("[block]", this.method_9518().getString()).replace("[number]", String.valueOf(var5_8)), (boolean)(3 & 5));
                v20 = var1_1.hashMap.remove(this);
            }
            v19 = var1_1;
        }
        v19.longValue = System.currentTimeMillis();
    }

    @Subscribe
    private void setUnsupportedOperationExceptionUtil2(UnsupportedOperationExceptionUtil2 object) {
        long l = longValue_1 ^ 0x7A788344A9F1L;
        ItemReferenceUtil itemReferenceUtil = object2;
        Object object2 = object;
        object = itemReferenceUtil;
        if (!((Boolean)((ItemReferenceUtil)object).booleanSetting_6.getValue()).booleanValue()) {
            return;
        }
        Object object3 = object2;
        BlockState class_26802 = ((UnsupportedOperationExceptionUtil2)object3).getclass_2680();
        if ((object2 = ((BlockBehaviour.class_4971)class_26802).method_26204()) instanceof AirBlock) {
            // empty if block
        }
        Object object4 = object;
        Object object5 = object2;
        ((ItemReferenceUtil)object4).hashMap_1.put((Block)object5, ((ItemReferenceUtil)object4).hashMap_1.getOrDefault(object5, 5 >> 3) + (3 >> 1));
    }

    @Subscribe
    private void setUnsupportedOperationExceptionUtil(UnsupportedOperationExceptionUtil object) {
        long l = longValue_1 ^ 0x77F644EE7EE5L;
        ItemReferenceUtil itemReferenceUtil = object2;
        Object object2 = object;
        object = itemReferenceUtil;
        if (!((Boolean)((ItemReferenceUtil)object).booleanSetting_9.getValue()).booleanValue()) {
            return;
        }
        Minecraft class_3102 = Globals.Minecraft;
        ClientLevel NarrationElementOutput = class_3102.level;
        BlockPos class_23382 = ((EventDirectionBlockPos)object2).getclass_2338();
        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23382);
        if ((object2 = ((BlockBehaviour.class_4971)class_26802).method_26204()) instanceof AirBlock) {
            // empty if block
        }
        Object object3 = object;
        Object object4 = object2;
        ((ItemReferenceUtil)object3).hashMap.put((Block)object4, ((ItemReferenceUtil)object3).hashMap.getOrDefault(object4, 2 & 5) + (2 ^ 3));
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        block7: {
            block8: {
                block6: {
                    block5: {
                        var2_2 = ItemReferenceUtil.longValue_1 ^ 24983983310056L;
                        var4_3 = PlayerInfoUtil.getString_4();
                        v0 = this;
                        this = var1_1;
                        v1 = var1_1 = v0;
                        v2 = v1.timer.passed((Double)v1.numberSetting.getValue() * 1000.0);
                        if (var4_3 != null) break block5;
                        if (!v2) break block6;
                        v3 = var1_1.stack;
                        if (var4_3 != null) break block7;
                        v2 = v3.empty();
                    }
                    if (!v2) break block8;
                }
                return;
            }
            v3 = var1_1.stack.pop();
        }
        this = (String)v3;
        if (var4_3 != null) ** GOTO lbl30
        if (((Boolean)var1_1.booleanSetting_1.getValue()).booleanValue()) {
            v4 = var1_1;
            ChatUtils.print((String)this);
        } else {
            var5_4 = Globals.Minecraft;
            var8_5 = var5_4.player;
            var12_6 = this;
            var11_7 = var8_5.connection;
            var11_7.method_45729((String)var12_6);
lbl30:
            // 2 sources

            v4 = var1_1;
        }
        v4.timer.reset();
        var1_1.stack.clear();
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
                            ItemReferenceUtil.longValue_1 = VectorUtil.calcUtil3_2(4987692012068956089L, -9049072776647068353L, MethodHandles.lookup().lookupClass()).calcLong_10(110739568980307L);
                            ItemReferenceUtil.listOfObject = new Object[172];
                            ItemReferenceUtil.listOfString_2 = new String[172];
                            ItemReferenceUtil.doVoid_532();
                            ItemReferenceUtil.map_1 = new HashMap<K, V>(13);
                            var16 = ItemReferenceUtil.longValue_1 ^ 63095716707719L;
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
                            var25_3 = new String[52];
                            var23_4 = 0;
                            var22_5 = "\u00deH\u00fe\u00cd\u00f4n?R\u00aaPP\u00e7\u00bb\u0087\u0088\u00930\u00c1\u00a3-6!#\u00d7\u00eb\u001d\u00e3@%{\u00d9J\u0012\u00eckAJH\u00f5\u0002\u0007\u00f0\u0089\u00f5\u00f6\u0000\b\u0080\u00f8\u00ef\u001dV \u0084.ED\u00d1J\u00b7\u00c4W\u00c3\u00f1#\u0018\u00a9\u00b6i\u00b9d\u00c5\u001c\u0004\u0015\u0006\u009e\u0088\u00b3\u00a9)\u007f\u00fa\u009b[\u0017#$\u00e4\u009d0u\u0000\u001fW\u001d\u00cb\u00155\u00c5pi\u00bbw\u00df\u0095\u00f6\u0004%u\u00bd\u00de\u009e\u00c5r\u00d6\u00b94[j?\u00d7\u0012\u00ad\\~\u0011\u00ae\u00ccJd\u001e$j90\u00a5\u0080\u00f7\u0010Y\u00bbGo\u0096\u0087_\u00a5\"<g\u00ff\u00f0}x\u0095\u0010W\u00fd\u00f7p\u0007\u00f5[\u00c1\u0012;#N\u00ee\u0016)\u0002\u0010\u00cf\u008a!\u00a5L\u00f0\u0007\u00d9\t\u00ec\u00b2\u00b5-\u00ad\u009cW\u0010\u00ee8\u0089v(i\u0090<\u0005>\u00c6!'\u00a9\u00f2\u00be\u0010\u0010\u001d$\u00ce\u00a20?\u00fa\u00df\u00f8\u0088W\u00a8\u00ea\u00a0a\u0010\u0004\u0082r\u0005e\u0012=\u00cc>t\u0083\u00c5\u00c5\u00a3\u0087I \u00f8o\u00e7\u0019L\u00e8\u0099\u00b1\u001e\u00a8?\u00ed\u00db\u00fa\u00b5\u00c2!/R\u00b2\u00ab\u00cby |\u00f9_\u00bb\u0095\u007f\u00e6\u00f2\u0010]o\u00aat\u00e0\u00ed \u00cd\u009c+\u00c0`0\u00c4\u0095\t@3-M\u00c9\u001d~\u00ea\u007fh?r\u0091\u000e\u009b\u0081\u00926\u00d9\u0093\u00f4\u00b7\u008cjY\u0083\u0014\u00c0Ea\u0012[\u009f\u0016c\u0099\u0018\u00b1\u00ab\u00ab\u00ec\u00fc\u009a\u00c4\u00ed\u00bbp\u00c0\u0007x\u0013\u008f<\u000b\u00ff\u00fd)\u00a7\t\u00bb\u009d7\u0093E\u0018\u0018~\u00eevLN;\u0093%@\u00d5\u00e5\u00f7\u00a8\u0017H\u0096\u00c9=\u0015\u007f\u00fe1P+\u0010I\u00ac\u00dbH\u00ed+u#V#\u0096\u00bb\u00cb\u0091+X@\u00fdx/K\u0006\u0017.\u0094\fx\u00ca\u0019\u008f\u00ef\u0093\u00b0*t\r|\u001c\u00f8\u00e8\"\u008d\u00b19\u0015R/c\u00d9\u0088;#\u00f6Cn\u00d2\u00a9\u00ba\u00a1\u00ab\u00e7&!\u00b0Zd\u00c40X\u000e\u00a5\u0007\u00c6\u00d0\u00d7\u008e\u00ddju\u0006\u00a4\u0018\u0014\u00aa\u00efx\u009bf\u00a4\u00ef0\u00c8G\f\u009fn\u001cOP8\b'\u00ab1\u008d\u00bbH\u00c9\u00d0\u00ef\u001c1\u00df\u007f0\u0007\u008eih\u00ff\u00a1\u0085\t\u00f6\u0094\u00e8\u0086\u00b03\u00d5\u00c5\u00f9\u00f0\u00c6j\u00a0\u009c\u0003O\u008e}\u00d9\u0089\u009e\u0010x\u000fu\u0012RJG_\u00ae\u0005@}\u0001\u00c7M\u0014\u00f0`\u00d9\u00f0\u0088x2e\u0097\u00ac\u00c1\u00cc5\u0088\u00f5\u00f4\u0088\u0012\u0018yu\u001c\u0016@k\u0001uz`j\u00f4\u00e7\"F*\u00cc\u00de\u0012\u00f2\u00cb\u00be\u00e6B \u00a7\r\u00f9\u00e5\u00be\u0002\u0084\tcN\u00dbML~R\u00d9\u00bb\u00e2\u007f\u0099\u00bcM.\u0090\u0007\u00b4\u00a0\u0003\u00ec\u0007\u00d6@\u0010\u00af\u00d6I\u0001C9\u0011\u00c8\u009d\u0007\u00a7m\u00b7,\u008d\u0099 D\u0092%pg\u00c8P\u0014\u009d[5\u0095\u00ef\u0019\u00d0\u00abIl\r\u00c9\u0011\u000b\u00ca\u00c5\u0099O\u00ff\u0096\u0017\u00d4\u001aC\u0010N\b\u00f8\u00ca\u00bb\u00f8k\u00f3h\u0002\u001f\u0098\u00a2y\u00ad\u0096Pp{xk8\u0084\u00ad\"\u00cd\u0005G\u00a6\u00f8\u008dJ]\\S\u00a4\u0092*\u00c3\u0004\u00c5?R\u00a43D\u0085W\u00f1\u0012\u001bD\u008aP\u000fK\u00d9\u00ab\u00d6C?%\u0084bF\u0019L{\u0012is\u009fd\u00a2rp\u001a\u00df\u0016\u0019wR\u00e6\n3\u000b\u00fe\u009b\u001aq\u0001p\u0089\u0086 7\u00c40\u000bc\u00fb\u008a\u0091\u00d0\u0098\u00976\u000f\u00e3\u008d\u00ea|6\u00f8\u00dcV\u00c0\u00dd/\u008c\u00caM}\u00ca-\u00c4\u00ce\u00ec\u00e0\u00aa\u009eA\t\u00d5{|+\u00191>W\u00f2g\u00bdAk \u000f\u0085\u009d\u00ea\u00dcS\u00f8F.\u00cb#\u0086\u0085\u00eav'\u00e6\u0081\u0081\u00d1\u00d3S\u00c8c)\r\u0087G!D~R0\u00dd$N\u00b2}\u0081\u009c/]J\u0018\u00e3\u00a0C\u00f4w\u0003\u00ebi\u00cfS)\u0017E\u00dbk\u0098\u00e4jg\u00e2\u0093\u00dd\u00c5\u0080\u00c4\u00b8\u0012\u0085\u00ec\u00deyw\u00c1\u0012\u000e\u00dc+\u0018\u00c3z\u001b\u0017l\u0099\u00f6\u0083\u0084\u00a0\u00eeL\u00a3\u009cm\u00d8I\u00b0~\r\u00cd\u00e3\u0015\u008b \u008c\u008c\u00e5S\u009e?\u0003\u00cfn\u00f0$\u0015))\u0010>9\u0007\u00d5:\u00c3\u00b8\u00d5\u00f3~k\u008bE\u00d3\u00a7,>\u00102\u00e2\u0004<1\u00b5\u00a6\u009as\u00ef^$L\u0087\u0083\u008d(\"NEA\u0080\u00f5\u00e3\u00e7\f$\u00c8\u00da\u00c5\u00a1s\u008fC\u00a5\u009c!\u00fd\u00b3cD\u0014o\u00ffv+#\u00b1\u008e\u0003T5\fW\u00d8\u00e4\u009a8\u00d0N\u009fw\u001aS\u00a3\u007f@M\u00d8\u00e4\u0097\u00a4\u0003\u001e\u0007KG@\u00e4\u00cb\u00e0\u00aa}\u00f6,x\\\u00db\u00b9\u008ab\u00a0\u0002\u00ff.Z\u001b\u00de\"\u00c7:\u00ab*\u0095$\u0001r#WR#%\u00bd\u00a4\u0010\u00c8\u00dd\u00a1Q\u00dc\u00dcd\u00e2\u001a\u00d0\u0095\u009e\u008c\u0088\u009b\u00f4\u0010\u00e4t\u009cWU\u0003e\u00d4\u000f\u00d4\u00d1\u00e2\u00e6\u00ff \u00a7\u0010\u00ba ?\u001a\u001f\u00cf\u00e4\u0087\u0010\u00e4\u00c5\u0098\u00e0\u00d8\u00d6\u008c\u0010\u00c8\u0095{C\u008b\u00eaPf\u00ca0\u00e4y\u00a4\u00e5@\u000e\u0010+\u0083\u00f0\u00bd7\u00e2K\u009a\u00cf\u00ca\u0085\u0002\u000b\u00ba\u00dc\u00fa0~TV\u00cf\u00afV\u00bc%\u00cd\u00c5<7\u00aa\u0005\u001e\u00aa\u0018qhb\u00bf)\u00cf\u00ef:\u0019\u00a8\u00a0\u00f2\u00c3[~\u008d\u00ed|Gh\u00974\u00edb\u00df\u00be\u00e6\u00f5\u00e8\u00b7p\u0010\u00eft\u00b1DC\u00e8\u0092L\u00e9\\\u00d5kD\u00cd\u00a5R8bj\f\u00a6\u00d3q\u000e\u00f2\u008e\u0013T\u001e\u0007\u001f\u0082\u0006l\u0014\u00c4\u00ccr&]Q\n\u00e6&*y=\u008e)OBL\u00a8\u00ba'\u00c3m\u0094?\u00ab\u009c\u00b9\u00b4\u00cemW\u00d7!\u00b9eN\u0093\u00a60\u0084\u0081\b\u00fb\u00f4C\u00d7\u00cf<f\u001a\u0080\u00db*v\u007f\u00aew4\u00d0\u00f3\u0080\u00efU$\u000b\u0018\u001ad\u00ee\u00a0\u0081\u00aam5\u00f4\u0082\u00ee\u0006\u00ea\u00cb\u00a4\u0086\u0095\u008a\u0010bK \u00cf\u00b3]\u001f\u0096\u00e5\u00ac\\\u00c69;_6\u00e9\u00a6g:\u00fd\\\u00ec\u001d\u008e\u0091\u0096\u00f0p#\u00a7\u0087\u0007\fc\u0010_\u00e9Op\u00c1\u00c7^\u0018\u008b\u0001\u00ec\u00eeC\u008bf\u00ee\u0010^\u00e1\u00c3\u0085A\u00ad\u001ej\u0081\u00a085j\u008b.\u00cb8j\u001b4\u00f9FZ\u001e$\u00d6c\u00e8\u0000(\u001a;:{R?{\u00c4~\f\u00b2\u0095\u00fb\u008a\u00e6\u00e4\u00d8\u0095\u008c\u0015\u00e3s\u00ec\u0001\u00f6Q\u00e5\u0003\u00e8\u00c6\u00dd\u00c1Xx\u000bZ\u00cd\u00ca\u009b\u0086\u009b\u001dI\u0018\u008fxr\\c\u00d8\u0002\u0006#\u00c2\u009aj\u0001\u0087)\u009e\u0085+\u00f0\u008c\u009f#}P\u0010\f\t6d\u00aa\u00e3\u001aX\u00ecW\u00ae+\u009e\u008a\u00baq\u0010\u00d1\u0087\u0000\u0097\u00ed \u00b3\u00bf\u00fa\u00e4H\u0004\u00f2\u00fa\u0094#8\u00ac:\u00acY\u00b1LB\u00e7\u0003\u00fcV'5\u00a3\u00acF\u009d\u0019\u00ea\u00adCi\u00de\u00f9+$\u0095\u00fdM\u00f4\u00e5\u00efm\u00d2\u00a3\u00f3\u00fa\u0004o\u0015\u00f5\u0006\u001e\u00b5\u0011\u0005_\u0012\u0013\u00c7&w\u0019m\u00bbF(\u00f3F[\u009c;\u008d\u00d0W\u00a7\u00ff2~\u00ec.\u00ea\u00e1\u00ba7\u00f5\u008d\u00bbP\u00b0\u001aol\u00f5\u00a8\u00fayH\u00c3\u00e5\u00b1G\u00e1u-\u00ebN";
                            var24_6 = "\u00deH\u00fe\u00cd\u00f4n?R\u00aaPP\u00e7\u00bb\u0087\u0088\u00930\u00c1\u00a3-6!#\u00d7\u00eb\u001d\u00e3@%{\u00d9J\u0012\u00eckAJH\u00f5\u0002\u0007\u00f0\u0089\u00f5\u00f6\u0000\b\u0080\u00f8\u00ef\u001dV \u0084.ED\u00d1J\u00b7\u00c4W\u00c3\u00f1#\u0018\u00a9\u00b6i\u00b9d\u00c5\u001c\u0004\u0015\u0006\u009e\u0088\u00b3\u00a9)\u007f\u00fa\u009b[\u0017#$\u00e4\u009d0u\u0000\u001fW\u001d\u00cb\u00155\u00c5pi\u00bbw\u00df\u0095\u00f6\u0004%u\u00bd\u00de\u009e\u00c5r\u00d6\u00b94[j?\u00d7\u0012\u00ad\\~\u0011\u00ae\u00ccJd\u001e$j90\u00a5\u0080\u00f7\u0010Y\u00bbGo\u0096\u0087_\u00a5\"<g\u00ff\u00f0}x\u0095\u0010W\u00fd\u00f7p\u0007\u00f5[\u00c1\u0012;#N\u00ee\u0016)\u0002\u0010\u00cf\u008a!\u00a5L\u00f0\u0007\u00d9\t\u00ec\u00b2\u00b5-\u00ad\u009cW\u0010\u00ee8\u0089v(i\u0090<\u0005>\u00c6!'\u00a9\u00f2\u00be\u0010\u0010\u001d$\u00ce\u00a20?\u00fa\u00df\u00f8\u0088W\u00a8\u00ea\u00a0a\u0010\u0004\u0082r\u0005e\u0012=\u00cc>t\u0083\u00c5\u00c5\u00a3\u0087I \u00f8o\u00e7\u0019L\u00e8\u0099\u00b1\u001e\u00a8?\u00ed\u00db\u00fa\u00b5\u00c2!/R\u00b2\u00ab\u00cby |\u00f9_\u00bb\u0095\u007f\u00e6\u00f2\u0010]o\u00aat\u00e0\u00ed \u00cd\u009c+\u00c0`0\u00c4\u0095\t@3-M\u00c9\u001d~\u00ea\u007fh?r\u0091\u000e\u009b\u0081\u00926\u00d9\u0093\u00f4\u00b7\u008cjY\u0083\u0014\u00c0Ea\u0012[\u009f\u0016c\u0099\u0018\u00b1\u00ab\u00ab\u00ec\u00fc\u009a\u00c4\u00ed\u00bbp\u00c0\u0007x\u0013\u008f<\u000b\u00ff\u00fd)\u00a7\t\u00bb\u009d7\u0093E\u0018\u0018~\u00eevLN;\u0093%@\u00d5\u00e5\u00f7\u00a8\u0017H\u0096\u00c9=\u0015\u007f\u00fe1P+\u0010I\u00ac\u00dbH\u00ed+u#V#\u0096\u00bb\u00cb\u0091+X@\u00fdx/K\u0006\u0017.\u0094\fx\u00ca\u0019\u008f\u00ef\u0093\u00b0*t\r|\u001c\u00f8\u00e8\"\u008d\u00b19\u0015R/c\u00d9\u0088;#\u00f6Cn\u00d2\u00a9\u00ba\u00a1\u00ab\u00e7&!\u00b0Zd\u00c40X\u000e\u00a5\u0007\u00c6\u00d0\u00d7\u008e\u00ddju\u0006\u00a4\u0018\u0014\u00aa\u00efx\u009bf\u00a4\u00ef0\u00c8G\f\u009fn\u001cOP8\b'\u00ab1\u008d\u00bbH\u00c9\u00d0\u00ef\u001c1\u00df\u007f0\u0007\u008eih\u00ff\u00a1\u0085\t\u00f6\u0094\u00e8\u0086\u00b03\u00d5\u00c5\u00f9\u00f0\u00c6j\u00a0\u009c\u0003O\u008e}\u00d9\u0089\u009e\u0010x\u000fu\u0012RJG_\u00ae\u0005@}\u0001\u00c7M\u0014\u00f0`\u00d9\u00f0\u0088x2e\u0097\u00ac\u00c1\u00cc5\u0088\u00f5\u00f4\u0088\u0012\u0018yu\u001c\u0016@k\u0001uz`j\u00f4\u00e7\"F*\u00cc\u00de\u0012\u00f2\u00cb\u00be\u00e6B \u00a7\r\u00f9\u00e5\u00be\u0002\u0084\tcN\u00dbML~R\u00d9\u00bb\u00e2\u007f\u0099\u00bcM.\u0090\u0007\u00b4\u00a0\u0003\u00ec\u0007\u00d6@\u0010\u00af\u00d6I\u0001C9\u0011\u00c8\u009d\u0007\u00a7m\u00b7,\u008d\u0099 D\u0092%pg\u00c8P\u0014\u009d[5\u0095\u00ef\u0019\u00d0\u00abIl\r\u00c9\u0011\u000b\u00ca\u00c5\u0099O\u00ff\u0096\u0017\u00d4\u001aC\u0010N\b\u00f8\u00ca\u00bb\u00f8k\u00f3h\u0002\u001f\u0098\u00a2y\u00ad\u0096Pp{xk8\u0084\u00ad\"\u00cd\u0005G\u00a6\u00f8\u008dJ]\\S\u00a4\u0092*\u00c3\u0004\u00c5?R\u00a43D\u0085W\u00f1\u0012\u001bD\u008aP\u000fK\u00d9\u00ab\u00d6C?%\u0084bF\u0019L{\u0012is\u009fd\u00a2rp\u001a\u00df\u0016\u0019wR\u00e6\n3\u000b\u00fe\u009b\u001aq\u0001p\u0089\u0086 7\u00c40\u000bc\u00fb\u008a\u0091\u00d0\u0098\u00976\u000f\u00e3\u008d\u00ea|6\u00f8\u00dcV\u00c0\u00dd/\u008c\u00caM}\u00ca-\u00c4\u00ce\u00ec\u00e0\u00aa\u009eA\t\u00d5{|+\u00191>W\u00f2g\u00bdAk \u000f\u0085\u009d\u00ea\u00dcS\u00f8F.\u00cb#\u0086\u0085\u00eav'\u00e6\u0081\u0081\u00d1\u00d3S\u00c8c)\r\u0087G!D~R0\u00dd$N\u00b2}\u0081\u009c/]J\u0018\u00e3\u00a0C\u00f4w\u0003\u00ebi\u00cfS)\u0017E\u00dbk\u0098\u00e4jg\u00e2\u0093\u00dd\u00c5\u0080\u00c4\u00b8\u0012\u0085\u00ec\u00deyw\u00c1\u0012\u000e\u00dc+\u0018\u00c3z\u001b\u0017l\u0099\u00f6\u0083\u0084\u00a0\u00eeL\u00a3\u009cm\u00d8I\u00b0~\r\u00cd\u00e3\u0015\u008b \u008c\u008c\u00e5S\u009e?\u0003\u00cfn\u00f0$\u0015))\u0010>9\u0007\u00d5:\u00c3\u00b8\u00d5\u00f3~k\u008bE\u00d3\u00a7,>\u00102\u00e2\u0004<1\u00b5\u00a6\u009as\u00ef^$L\u0087\u0083\u008d(\"NEA\u0080\u00f5\u00e3\u00e7\f$\u00c8\u00da\u00c5\u00a1s\u008fC\u00a5\u009c!\u00fd\u00b3cD\u0014o\u00ffv+#\u00b1\u008e\u0003T5\fW\u00d8\u00e4\u009a8\u00d0N\u009fw\u001aS\u00a3\u007f@M\u00d8\u00e4\u0097\u00a4\u0003\u001e\u0007KG@\u00e4\u00cb\u00e0\u00aa}\u00f6,x\\\u00db\u00b9\u008ab\u00a0\u0002\u00ff.Z\u001b\u00de\"\u00c7:\u00ab*\u0095$\u0001r#WR#%\u00bd\u00a4\u0010\u00c8\u00dd\u00a1Q\u00dc\u00dcd\u00e2\u001a\u00d0\u0095\u009e\u008c\u0088\u009b\u00f4\u0010\u00e4t\u009cWU\u0003e\u00d4\u000f\u00d4\u00d1\u00e2\u00e6\u00ff \u00a7\u0010\u00ba ?\u001a\u001f\u00cf\u00e4\u0087\u0010\u00e4\u00c5\u0098\u00e0\u00d8\u00d6\u008c\u0010\u00c8\u0095{C\u008b\u00eaPf\u00ca0\u00e4y\u00a4\u00e5@\u000e\u0010+\u0083\u00f0\u00bd7\u00e2K\u009a\u00cf\u00ca\u0085\u0002\u000b\u00ba\u00dc\u00fa0~TV\u00cf\u00afV\u00bc%\u00cd\u00c5<7\u00aa\u0005\u001e\u00aa\u0018qhb\u00bf)\u00cf\u00ef:\u0019\u00a8\u00a0\u00f2\u00c3[~\u008d\u00ed|Gh\u00974\u00edb\u00df\u00be\u00e6\u00f5\u00e8\u00b7p\u0010\u00eft\u00b1DC\u00e8\u0092L\u00e9\\\u00d5kD\u00cd\u00a5R8bj\f\u00a6\u00d3q\u000e\u00f2\u008e\u0013T\u001e\u0007\u001f\u0082\u0006l\u0014\u00c4\u00ccr&]Q\n\u00e6&*y=\u008e)OBL\u00a8\u00ba'\u00c3m\u0094?\u00ab\u009c\u00b9\u00b4\u00cemW\u00d7!\u00b9eN\u0093\u00a60\u0084\u0081\b\u00fb\u00f4C\u00d7\u00cf<f\u001a\u0080\u00db*v\u007f\u00aew4\u00d0\u00f3\u0080\u00efU$\u000b\u0018\u001ad\u00ee\u00a0\u0081\u00aam5\u00f4\u0082\u00ee\u0006\u00ea\u00cb\u00a4\u0086\u0095\u008a\u0010bK \u00cf\u00b3]\u001f\u0096\u00e5\u00ac\\\u00c69;_6\u00e9\u00a6g:\u00fd\\\u00ec\u001d\u008e\u0091\u0096\u00f0p#\u00a7\u0087\u0007\fc\u0010_\u00e9Op\u00c1\u00c7^\u0018\u008b\u0001\u00ec\u00eeC\u008bf\u00ee\u0010^\u00e1\u00c3\u0085A\u00ad\u001ej\u0081\u00a085j\u008b.\u00cb8j\u001b4\u00f9FZ\u001e$\u00d6c\u00e8\u0000(\u001a;:{R?{\u00c4~\f\u00b2\u0095\u00fb\u008a\u00e6\u00e4\u00d8\u0095\u008c\u0015\u00e3s\u00ec\u0001\u00f6Q\u00e5\u0003\u00e8\u00c6\u00dd\u00c1Xx\u000bZ\u00cd\u00ca\u009b\u0086\u009b\u001dI\u0018\u008fxr\\c\u00d8\u0002\u0006#\u00c2\u009aj\u0001\u0087)\u009e\u0085+\u00f0\u008c\u009f#}P\u0010\f\t6d\u00aa\u00e3\u001aX\u00ecW\u00ae+\u009e\u008a\u00baq\u0010\u00d1\u0087\u0000\u0097\u00ed \u00b3\u00bf\u00fa\u00e4H\u0004\u00f2\u00fa\u0094#8\u00ac:\u00acY\u00b1LB\u00e7\u0003\u00fcV'5\u00a3\u00acF\u009d\u0019\u00ea\u00adCi\u00de\u00f9+$\u0095\u00fdM\u00f4\u00e5\u00efm\u00d2\u00a3\u00f3\u00fa\u0004o\u0015\u00f5\u0006\u001e\u00b5\u0011\u0005_\u0012\u0013\u00c7&w\u0019m\u00bbF(\u00f3F[\u009c;\u008d\u00d0W\u00a7\u00ff2~\u00ec.\u00ea\u00e1\u00ba7\u00f5\u008d\u00bbP\u00b0\u001aol\u00f5\u00a8\u00fayH\u00c3\u00e5\u00b1G\u00e1u-\u00ebN".length();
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
                                var25_3[var23_4++] = ItemReferenceUtil.calcString_415(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "\u00d0T$fe9\u00a4\u00dd\u0093\u00a6\u00d2\\\u00c2\u001af\u00818q\u00c9\u00e8\u00c3\u00aa\u0016Y\u00f22\u00e3\u0099\u00f9>\u00d8\u00c6!\u008c\u00e1\u008c\u00fc\u00cb[\u00dd\u008c\br\u00dc2X\u00ab\u0091\"\u00fd\u0019w\u00ceh#\u0099\u00ef5\u0093\u00bd\u00d0\u0013\u001c5j{\u00bc\u009f_Q&\u0099\u0094";
                                var24_6 = "\u00d0T$fe9\u00a4\u00dd\u0093\u00a6\u00d2\\\u00c2\u001af\u00818q\u00c9\u00e8\u00c3\u00aa\u0016Y\u00f22\u00e3\u0099\u00f9>\u00d8\u00c6!\u008c\u00e1\u008c\u00fc\u00cb[\u00dd\u008c\br\u00dc2X\u00ab\u0091\"\u00fd\u0019w\u00ceh#\u0099\u00ef5\u0093\u00bd\u00d0\u0013\u001c5j{\u00bc\u009f_Q&\u0099\u0094".length();
                                var21_7 = 16;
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
                                var25_3[var23_4++] = ItemReferenceUtil.calcString_415(var26_9).intern();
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
                    ItemReferenceUtil.listOfString = var25_3;
                    ItemReferenceUtil.listOfString_1 = new String[52];
                    ItemReferenceUtil.map_2 = new HashMap<K, V>(13);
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
                    var11_12 = new long[12];
                    var8_13 = 0;
                    var9_14 = "@'\u00be*\u0089\u00dcp\u00f5\u00af\u0088&\u0091\u0083\u00b1[\u0091vh/^t\u00a5@N\u007f\u00ce\fteh\t\u009c\u00c9~\u00d7\t\u00b6\u000b\u00c0%\u0010\u00cf\u00d8v\u00846ZK\u0083\u009b\u0086\u00e1\u0015\u00df\u0086\r\u0010\u00cd<a\u001f4zD\u00b7r\u0007:aQ&\u00a6\u00d2_\u00cf\u0002\b\u00b5\u00d7\u001c";
                    var10_15 = "@'\u00be*\u0089\u00dcp\u00f5\u00af\u0088&\u0091\u0083\u00b1[\u0091vh/^t\u00a5@N\u007f\u00ce\fteh\t\u009c\u00c9~\u00d7\t\u00b6\u000b\u00c0%\u0010\u00cf\u00d8v\u00846ZK\u0083\u009b\u0086\u00e1\u0015\u00df\u0086\r\u0010\u00cd<a\u001f4zD\u00b7r\u0007:aQ&\u00a6\u00d2_\u00cf\u0002\b\u00b5\u00d7\u001c".length();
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
                        var9_14 = "\u00dc4\u001e.\u00e3\u00dc\u0086A-?bf\u00e1\u00f6~\u00ed";
                        var10_15 = "\u00dc4\u001e.\u00e3\u00dc\u0086A-?bf\u00e1\u00f6~\u00ed".length();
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
            ItemReferenceUtil.listOfLong = var11_12;
            ItemReferenceUtil.listOfInteger = new Integer[12];
            var16 ^ 7851167298464058347L;
            ItemReferenceUtil.CONST_1853 = 12000;
            var16 ^ 1317669453513943897L;
            ItemReferenceUtil.CONST_1847 = 14000;
            var16 ^ 6841156278963938854L;
            ItemReferenceUtil.CONST_1837 = 23000;
            var16 ^ 2189993596684960017L;
            ItemReferenceUtil.CONST_1846 = 6000;
            var16 ^ 1298303315188644229L;
            ItemReferenceUtil.CONST_1855 = 18000;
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
lbl141:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = -9169481577174605688L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ItemReferenceUtil.longValue_2 = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[2] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        ItemReferenceUtil.listOfString[0] = "\u00b5\u008d\u00ec3\u00f8C\u00bez";
        ItemReferenceUtil.listOfString[5] = "`\u00ed\u00e8\u00bau\u00a2\u00edP";
        ItemReferenceUtil.listOfString[10] = "\u00ae \u00a6\u00ae\u00df'H8|\u00c4\u00fe\u00faE\u00dd\u008b\u009d";
        ItemReferenceUtil.listOfString[18] = "\u00d5xWy\u00b4r\u00b9/(\u00f9w\u00b8w`\u0090\u00ad";
        ItemReferenceUtil.listOfString[25] = "@]\u00b7\u00ff\u00f9\u0099Y\u00f6\u00e2\u00f6h\u00f7@\u008e\u00c6l";
        ItemReferenceUtil.listOfString[28] = "\u00c9\u00dd\u00bb\u008a\u00cdN\u00beh<w\u00ce$\u0085\u00a6bM";
        ItemReferenceUtil.listOfString[30] = "@\u00f3\u00calp\u00fc\u00f2F|\u00bf3\u00cd1\u0091\u00e8\u00dd\u00e7\u00f8\u00acA\u00a8uc\u00b1";
        ItemReferenceUtil.listOfString[33] = "\u00cfv\u008dUY\u0083gL";
        ItemReferenceUtil.listOfString[42] = "\u00b3\u009e/\u0087\u00df\u00b7\u00fb\u00fe";
        ItemReferenceUtil.listOfString[43] = "^\u0082)\u00a7\u00faP\u009c\u008f";
        ItemReferenceUtil.listOfString_2[4] = "java/lang/Void";
        ItemReferenceUtil.listOfString_2[7] = "java/lang/Double";
        ItemReferenceUtil.listOfString_2[16] = "java/lang/Boolean";
        ItemReferenceUtil.listOfString_2[19] = "java/lang/Long";
        ItemReferenceUtil.listOfString_2[24] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_248(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_415(byte[] byArray) {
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

    private static String calcString_416(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x28A2;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l2, objectArray);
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
            ItemReferenceUtil.listOfString_1[n2] = ItemReferenceUtil.calcString_415(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_613(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemReferenceUtil.calcString_416(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_685(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_617(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5A58;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_2.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_2.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            ItemReferenceUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_618(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ItemReferenceUtil.calcInt_617(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_686(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_619(long l, long l2) {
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
            case 0 -> 20;
            case 1 -> 47;
            case 2 -> 14;
            case 3 -> 9;
            case 4 -> 51;
            case 5 -> 25;
            case 6 -> 22;
            case 7 -> 37;
            case 8 -> 19;
            case 9 -> 41;
            case 10 -> 52;
            case 11 -> 59;
            case 12 -> 38;
            case 13 -> 34;
            case 14 -> 16;
            case 15 -> 54;
            case 16 -> 57;
            case 17 -> 31;
            case 18 -> 55;
            case 19 -> 32;
            case 20 -> 50;
            case 21 -> 2;
            case 22 -> 17;
            case 23 -> 4;
            case 24 -> 39;
            case 25 -> 28;
            case 26 -> 6;
            case 27 -> 8;
            case 28 -> 11;
            case 29 -> 60;
            case 30 -> 29;
            case 31 -> 45;
            case 32 -> 49;
            case 33 -> 62;
            case 34 -> 36;
            case 35 -> 21;
            case 36 -> 23;
            case 37 -> 12;
            case 38 -> 46;
            case 39 -> 18;
            case 40 -> 1;
            case 41 -> 27;
            case 42 -> 26;
            case 43 -> 5;
            case 44 -> 63;
            case 45 -> 40;
            case 46 -> 13;
            case 47 -> 53;
            case 48 -> 44;
            case 49 -> 56;
            case 50 -> 0;
            case 51 -> 35;
            case 52 -> 43;
            case 53 -> 61;
            case 54 -> 3;
            case 55 -> 7;
            case 56 -> 10;
            case 57 -> 48;
            case 58 -> 42;
            case 59 -> 30;
            case 60 -> 15;
            case 61 -> 58;
            case 62 -> 33;
            default -> 24;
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
        ItemReferenceUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_532() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0014i~\u0014\u0010w\bs|H\nc\u0018p7Y\u000ek\u001eum\u0014\u000bo\u000bw7\u01a7";
        objectArray[1] = "bR\u0012q\u001dP~H\u0010-\u0007DnK[<\u0000Wh\u000e\u0006:\u001bQdN\u0012q<Q\u007fI\u001b8<@yT\u001c1\b";
        objectArray[2] = "\u0006&\u0001\r^\u001e\u001a<\u0003QD\n\n?H@C\u0019\fz\u0015FX\u001f\u0000:\u0001\r\u007f\u000e\u001d \u000fMK";
        objectArray[3] = "7i \u001f\u0001N\u001eP<\u0005\u0003\u0012\u0004D,\u0006H\u0003\u0003W*C\u0015\u0005\u0018Q&\u0003\u0001N?@;\u0019\u000f\u000e\u000b\u001e";
        objectArray[4] = Void.TYPE;
        ItemReferenceUtil.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "77qP@d+-s\fZp;.8\u001d]c=ke\u001bFe1+qPp~7)s\u001f\\B=1b\u0017\\v";
        objectArray[6] = "CcQ\fa%Hl@C\u000b&\\`K\b";
        objectArray[7] = Double.TYPE;
        ItemReferenceUtil.listOfString_2[7] = "java/lang/Double";
        objectArray[8] = "?#g{\\<?#p'P3%hp9P&\"\u0019 `\u0005`";
        objectArray[9] = "]\u000e0\u0005'mA\u00142Y=yQ\u0017yH9qW\u0012#\u00054h[R1N4lG\u000e2\u00058wV\t;N{U]\u0018\"G0";
        objectArray[10] = "Wp\u0018yd1~I\u0004cfmd]\u0014`-|cN\u0012%pzxH\u001eed1_Y\u0003\u007fjqk\u0007";
        objectArray[11] = "!\u000fj\u0012E@=\u0015hN_T-\u0016#_XG+S~YCA'\u0013j\u0012y@#\u001fhNdP:\tdRP";
        objectArray[12] = "WWWqXkKMU-B\u007f[N\u001e<Fw]KDqKnQ\u000bE6\u0004iQKT0]0oL^;Ei{J^+OpLmQ1Nr]Wr>Y{";
        objectArray[13] = "U\u0010\u0002\u0016\"\u0000^\u001f\u0013Y_\u0018M\u0018\u001a\u0010";
        objectArray[14] = "N \u0005\u0010!FR:\u0007L;RB9L]?ZD<\u0016\u00102CH|\u0004[2GT \u0007\u0010>\\E'\u000e[}~N6\u0017R6p@&\u0007Y<AX";
        objectArray[15] = ".:]\u001075%5L_[6+7N\u0010w";
        objectArray[16] = Boolean.TYPE;
        ItemReferenceUtil.listOfString_2[16] = "java/lang/Boolean";
        objectArray[17] = "KG/i?{UO5&RaMJ<kegNH*";
        objectArray[18] = "r\n~\u0001;#l\u0002dNX7h";
        objectArray[19] = Long.TYPE;
        ItemReferenceUtil.listOfString_2[19] = "java/lang/Long";
        objectArray[20] = "TI|\u007f|@HS~#fTXP52b\\^Uo\u007foER\u0015}4oANI~\u007fmZVVz?j\u001bZI|\u007fGA^VI4hPI^u2k";
        objectArray[21] = ":$tEq.$,n\n\u0017:#-OE/";
        objectArray[22] = "H\bz\u007f\u0013QC\u0007k0r_H\foj";
        objectArray[23] = "m\u0016\u001d\u00051kf\u0019\fJVis\u0012\f\u0001m";
        objectArray[24] = Integer.TYPE;
        ItemReferenceUtil.listOfString_2[24] = "java/lang/Integer";
        objectArray[25] = "UwszEVUwd&IYO<d8ILHM5b\u0010\u000f";
        objectArray[26] = "E\u001eia!zE\u001e~=-u_U~#-`X$/}x+";
        objectArray[27] = "\u0014\u0011e\u0000\nx\u0014\u0011r\\\u0006w\u000eZrB\u0006b\t+ \u001bV";
        objectArray[28] = "ksL}cFwiN!yRgj\u00050}Zao_}x^tm\u00056gVjuX}vRid\u0005\u054c";
        objectArray[29] = "$;\r/\u001b{:3\u0017`fz/9\u0010";
        objectArray[30] = "\u001e\f \u001c`\u000f\u0002\u0016\"@z\u001b\u0012\u0015iQ}\b\u0014P2F{\u0016\u0002P\u0013[\u007f\u001f\u0003";
        objectArray[31] = "wjq-\u0016\u001bwjfq\u001a\u0014m!fo\u001a\u0001jP77H";
        objectArray[32] = "dD/\u0000\n*zL5Ow:z";
        objectArray[33] = "h\n*9\u000b\u001fh\n=e\u0007\u0010rA={\u0007\u0005u0m&V";
        objectArray[34] = "8$nfG_8$y:KP\"oy$KE%\u001e,{\u0012";
        objectArray[35] = "\f.\u000fK8J\f.\u0018\u00174E\u0016e\u0018\t4P\u0011\u0014NW`\u0013";
        objectArray[36] = "\"\fGvg'\"\fP*k(8GP4k=?6\u0004l<";
        objectArray[37] = "p-\u000e<~r{\"\u001fs\u001cqt+";
        objectArray[38] = "Wpki\u0002[Kji5\u0018O[i\"$\u001cG]lxi\u0019CHn\"\u026e";
        objectArray[39] = "8w\u00108@\u000e8w\u0007dL\u0001\"<\u0007zL\u0014%MV#\u001bV";
        objectArray[40] = "\u0001R)8L\u0001\u001fZ3w/\u0015\u001b\u0017\u001a7\u0016\u0006\u0012";
        objectArray[41] = "4GC \n\u0000*OYom\u0001;TT5K\u0007";
        objectArray[42] = "\u0012\u00169\u0004\"J\u0019\u0019(KON\u0019\u0005\u001c\u0000}S\u001d\u0019,\u0000";
        objectArray[43] = "z\u0000Y+\"\u0011q\u000fHd_\u0004c\u0015J'";
        objectArray[44] = "|?~T\u000f\u0003|?i\b\u0003\ffti\u0016\u0003\u0019a\u0005;IRS";
        objectArray[45] = "n9QCL\u0003r#S\u001fV\u0017b \u0018\u000eR\u001fd%BC_\u0006heq\u0001Q\u0014`'E";
        objectArray[46] = "\u0016H}ma_\u0016Hj1mP\f\u0003j/mE\u000br?p8";
        objectArray[47] = "9O|\u001c\u000f\r%U~@\u0015\u00195V5Q\u0011\u00113So\u001c\u001c\b?\u0013nF\u0014\u0014%\u0013XZ\u001c\f\u0003Ir^\u000e";
        objectArray[48] = ":\b[r\u0016B&\u0012Y.\fV6\u0011\u0012?\b^0\u0014Hr\rZ%\u0016\u00129\u0012R;\u000eOr\u0003V8\u001f\u0012\u013f";
        objectArray[49] = "1Ss\r\u001ff1SdQ\u0013i+\u0018dO\u0013|,i6\u0014K6";
        objectArray[50] = "ZbTAg\u0016ZbC\u001dk\u0019@)C\u0003k\fGX\u0011W9F";
        objectArray[51] = "d?\u0013Y69x%\u0011\u0005,-h&Z\u0014(%n#\u0000Y-!{!Z\u054a";
        objectArray[52] = "_~";
        objectArray[53] = " D\u0017N\u0000\u007f D\u0000\u0012\fp:\u000f\u0000\f\fe=~RRT!";
        objectArray[54] = "r\f\u0015`\u00065n\u0016\u0017<\u001c!~\u0015\\-\u0018)x\u0010\u0006`\u00150tP\u00178\u0011.i\r\\ \u00114j\u0011\u0000%Z\u0005k\u001b\u001c:$!~\u0015\u0017:";
        objectArray[55] = "K9\u0001\u001atWK9\u0016FxXQr\u0016XxMV\u0003G\u0001 \b";
        objectArray[56] = ">?d*=d>?sv1k$tsh1~#\u0005\"3g8";
        objectArray[57] = "q\u0012Y\u001e~<q\u0012NBr3kYN\\r&l(\u001c\u0003#f";
        objectArray[58] = "N[?q7&N[(-;)T\u0010(3;<Sazjn}";
        objectArray[59] = "\u0010U#\u0019T\f\u0010U4EX\u0003\n\u001e4[X\u0016\roe\u0004\n]";
        objectArray[60] = "!X#S't=B!\u000f=`-Aj\u001e9h+D0S<l>Fj\u0018#d ^7S2`#Oj\u0091";
        objectArray[61] = "}\u001bQB-fa_PEQO\r\u0013\u000e\u001a,e7\u0003N\u001e,\u000b";
        objectArray[62] = "-$whAxun P\u00eb\u0003/x%1_lxwz5";
        objectArray[63] = ">\"QFmY`o\u0017\u000f\u0012\nk>1\u0003x8j.\u0016\u001ft\f|RUG/\tvj\u001a\u0000.X\u0007iW\u0002s\u0003;2\f\f.c";
        objectArray[64] = "qf7K\u00181.e1A`>$<0I'.Md2G\u0000)!i=H\u0018@qf7K\u00181.e1A`";
        objectArray[65] = "[`P\u0019{3\u0006uR\u0006\u001f$Rc\u000e\u0010s\u0016\u0006'TM\u001f%@!\u0000\u0013mxU#\u001fw#>\\\u007f\u0007\u001b.1Sgn";
        objectArray[66] = "}\nf\rI\u0016p\u0011 \u00004\u0001p\f\"\u000eo\u0001jp=\u0015\t\u000bqOe\u0007Y\u0013\u0016";
        objectArray[67] = "KWO\u000b|\u0004E\u0017\u0018\u000e\u0015\u0017ARS\u001eyo\u0014VK\u0013|\u0003\u0019YD\u000b\u0015\u0005HLN\u001ds\nBBIs";
        objectArray[68] = "vm\u0016R\u0017\u0016.+\u0010MTn\u0334S\u0016\u0011X^=8\u0017V\u0005\u0001!S";
        objectArray[69] = "B\f\";-W\u001aFu\u0003\u0525,BZr>iU\u0012Sp}";
        objectArray[70] = "GJO(\u0013\f\u001f\u0000\u0018\u0010\u04d7wG\u001c\u001f-W\u000e\u0017\u0015\u001dn";
        objectArray[71] = "G\nI\u0006'.\u001e\u000f\u0010Y@*I\u0013\u0016R)&p\u001d\u0016B-@D\u0014\u0017Y.&K\u001e\u0019^@";
        objectArray[72] = "q\b\u0006v\u0005k)BQN\u021f\u0010sTT/\u001b\u007f$[\u000b+";
        objectArray[73] = "\u001c|A<KK\u0013|\u0014{.^,)E.O\u0003\u0015sM=\u001er\u001dyM&_KGq^w.";
        objectArray[74] = "dH\u0001!he<\u0002V\u0019\u0558\u001ef\u0014Sxvq1\u001b\f|";
        objectArray[75] = "x?V+I\u0019!:\u000ft.\tx%\u0010\u007fi\u0019\u0011+\rwH\u0019w$\u0007yOwx?V+I\u0019!:\u000ft.";
        objectArray[76] = "\rih8\u001eZLnn$&A]vs3Js\t7/h\u001f$^z,;D[\u000ez-=&";
        objectArray[77] = "\u001c7~o\u0012&G;ryjc\u0006lxe\u0010\u007f\u0011kah\u0006]\u001er\u0013n\u0010&\u0005wic\u000b`\b\nx\u007fTj\npud\u0012gw";
        objectArray[78] = "v?zFne.u-~\u017e\u001e!j.\u0004tb!olE";
        objectArray[79] = "znPjI\u001cj.Tj'Cf+UpKq4f\u000b+'\\f8\fsC\u001fzk\f\u0017";
        objectArray[80] = "\tB&\u0011\u0001F\u0015\u00100\fzF\u0006LT\u001d\n\u0010\u0005B+M\n\u0011\u0003 >\u0013\u001fI\u0004F1\u0019\u0011Nj";
        objectArray[81] = "YU~\u0017o$_L$\u0012_4\u0000Y<\u001f:8\u0000N/\u0016_i\u0019Q&\u001b3d\u0016^>r`2^Wv\u0003f+\u0004RF";
        objectArray[82] = "\b1\ngF8P{]_\u04fcC\nmX>X,]b\u0007:";
        objectArray[83] = "W~@)_\u001e\u0003/P{oM: H|\u000e\u0010\u0003z@o_a\u000bp@t\u001eXQxS%o";
        objectArray[84] = "J\u0006O3\"\u0000\u0012L\u0018\u000b\u03f3{JP\u001f6f\u0002\u001aY\u001du";
        objectArray[85] = "\u000f\u0016sZR%\u001c\u0017vT8:\u001f\u0011\u0016\u000bH}\r\u000fi[H|\u000bmx\u0015\u0007-\u0000\u0012(\u0015\u0006+b\u0003fZW \u001dSf[QB";
        objectArray[86] = "r=I>Cq%4\u001a4S\u0017.i\f.I{\u001c9Lq\u0011\u00171i\u001fwJsruLw.";
        objectArray[87] = "6gz\u0003\u000bDn--;\u017a?61*\u0006OFf8(E";
        objectArray[88] = "ox\u0018U\u001fH%?\u000bZ%Kx{-AAYx\u0007\u001dX\u001aKwxMX\u001bM\u0015";
        objectArray[89] = "fc\u0017!\u001eM'd\u0011=&V6|\f*Jdb=Pq\u001c35pS\"DLepR$&";
        objectArray[90] = "\r7qb|\u000f\u001d*0e\u001f\u0012\u0000),~s Wkv!#w\fi))|\u0019\u000134\"\u001f";
        objectArray[91] = "X\nY=[k\u000f\u0003\n7K\r\fJ\u001d$Rva]\u0010rYo\u001e\r\u0010s_\r\u000bS\u0005+Xk\u0004Y\u000b,6";
        objectArray[92] = "\u000f\u0010dg\u007f\u000fJ\u0001y*G\n\u0019\rjW)\u001cK\u0012t(y\u001cJ\u0014\u0016";
        objectArray[93] = "nu\u0018-%}6?O\u00153\u00067yKkgj-!\u000fiZdi}\r(6~19\u000f\u0015";
        objectArray[94] = "6\u001b4/\u001f\u0000l\u0013'~nCj\u00029'\u0005T\u0007\u0006=1\u0007\t}\u0000c$\n9{\u001a\"'^C}D7*n\bf\u0013<?WRn\u0000mN";
        objectArray[95] = "U\rB8*0\u000eSG84Y\t[]c45;\u000b\u0010:bY\f\n\u0010x93Q\rNiS";
        objectArray[96] = "\u001b\u0016N)ay\u001cATr\u001a:H\u001fOnf-_+Cif!C\u001fU\u0015%y\u0018\u001a_-j>\u0019K..'<D\u0010\u0012u|2\u0019p";
        objectArray[97] = "^n5J\\#\u001b\u007f(\u0007d Lx\u0001\u0017\u0014<%i'\u001f\u0002.Cf-\u0011\u0005@";
        objectArray[98] = "a\u0006WN\u001e\u001a9\u0014\u0007VyDx\u0001\u0010@\u0005B~l\u0011D\u000b\u0015<\u000fTU\u0016X\u0004";
        objectArray[99] = "~\u0012q\bY\u0019nRu\b7FbWt\u0012[t0\u001a(J7C3\u001ao\u001f]\u001e4D~u";
        objectArray[100] = "_Sg=sNQ\u001308\u001a_QVm9\u001a\u001e\u0001Qa%&EZ_<E";
        objectArray[101] = "D`a\u0007#\u001d\u001a6$Y@\u0000O{y[,2\u0012<#\u0004@\\\u001f7)N+]XjvR@\u0005@:b_8\u0015]{e<";
        objectArray[102] = ")\u0015TQ(3q_\u0003i\u024fH+I\u0006\b6'|FY\f";
        objectArray[103] = "[\u001f\u0018O&t\u0003UOw\u0528\u000f\u0003M\u0001\u0015\"f\u001f\u001f\u0017\b";
        objectArray[104] = "C!\bf-\u0007\u001bk_^\u00aa|A}Z?3\u0013\u0016r\u0005;";
        objectArray[105] = "b~[_(n:4\fg\u0469\u0015b(\u000bZll2!\t\u0019";
        objectArray[106] = "A[p\u00106\u001b\u0000\u001e#I4d\u001d\ra\u0011=\b/Y$@cYx\u0000!@!\u000e\u0012]&\u001e0d";
        objectArray[107] = "\u0003_\u0017\u0002WC\u000e\u0005\n\t4H\u000f\u001f\u0012UXzS^K\u00024J\u0007\u001f\u0017\u000eTI_\rK2";
        objectArray[108] = "#FuQOD{\f\"i\u0414?!\u001a'\bQPv\u0015x\f";
        objectArray[109] = "2$E\u0005\fWjn\u0012=\u04cc,jjIE\u001aGd*\u001e@";
        objectArray[110] = "\u0019\u001e\u001cF^p\n\u001f\u0019H4m\u0019\u0000\u001e\u0007Y\u0017\u001a\u0015F\u0016VhJ\u0015G\u00104y\u0004Z\u0016\u001bK)\u0004[\u0010y";
        objectArray[111] = "\n2RRQ9Td\u0017\f2$\u0001)J\u000e^\u0016\\h\u0011S2-\tjP\fN-\f(\u0011i";
        objectArray[112] = "H,\u000e\"(IU=O+\u0016MZ:^|z\u007f\u000b{\u0001!'(\u0006'Wzg\u0011\\/D+\u0016\u0013\n:_{*HQ4\u0002\u001b";
        objectArray[113] = "\u001f)?\u0014&\u0019\\w0\u0018CN\u001b6(\u001c8#\f;~\u0017!\\\\;\u007f\u0011CI\u0002.'\u0016%F\b  x";
        objectArray[114] = "b\nBxRF:@\u0015@\u00fa=4AL\u007fGZ'@Iq";
        objectArray[115] = "Sp\nUF#ZsNA'<C~IR`,*vQ\u0000]'VvTB\u001cBSp\nUF#ZsNA'";
        objectArray[116] = ")\u0014*0>U4\u0011},N\u0549[M~5.XkI=`#O";
        objectArray[117] = "-v$)\u000f\u0010u<s\u0011\u0474k/*vp\u0011\u0004x%)t";
        objectArray[118] = "1\u000eac\\7rPno9h!\u0010\u007fhUZqP 09w!\u0003&k]4=P&\u000f";
        objectArray[119] = "\u0000\u001fJ\u000b4\u0018\u0013\u001eO\u0005^\u0010\u0000\u0018hN\u0012\u0012\u0003\rRP\"\u007f\u0003\u0014\u0010[<\u0000S\u0014\u0011]^\u0011\u001d[@V!A\u001dZF40\u000fR\u000bMK`\u000fS\r/";
        objectArray[120] = "P31r\f\u0010C24|f\u0016F\u000515\u001a\u0006=\"4(\u0000\u0019[->&\u0007w";
        objectArray[121] = "7.{r\"ogq`nEn1+|{\u0002~X/='>z2r:y/\u00107.{r\"ogq`nE";
        objectArray[122] = "q\u001b?\u0001c\"+\u0013,P\u0012e)\u001e+\rUu@\u001ajQiq*Gm\u000fx\u001bq\u001b?\u0001c\"+\u0013,P\u0012";
        objectArray[123] = "r\u0017\\Bkb,Z\u001a\u000b\u00147&\u001b9\u0013p%&g\t\n+7)\u0018Y\n*1K";
        objectArray[124] = "62y\u000eH\u0014&r}\u000e&K*w|\u0014Jyx:#M&\\z3l\tI\u0014vbws";
        objectArray[125] = "\u001e#\n\u0002Zs\u001ef\u0011\n\u001c\u001cHw\u0015jHwDw\u00152\u0018&\u0018zWLOcGcW2";
        objectArray[126] = "R\u0007Etd`\nM\u0012L\u039a\u001bRQ\u0015q b\u0002X\u00172";
        objectArray[127] = "\u00112TTk+\u000f%Y]\u0014t\u0015!OCC#J|\u0014/r}\fwHW,+I)";
        objectArray[128] = "\u000e\u0005\u0019n\tU\u0012A\u0018iu\u03d9~\u0001\u001d-\u0019]DBC\"\u00158";
        objectArray[129] = "\u007ft\u0000WVs|,\u0012\u000bj|um'N\u0010r~~|\u0003\u000bzy`EY\u0003i(\u0011";
        objectArray[130] = "pplFnx/sjL\u0016e+3|M{W%*kD\u001653-v@z8<\"n)";
        objectArray[131] = "\u001aD\t-}Q\u0017_O \u0000D\u001cBp%LF\u001fWJ;|+\u001fN\b0bTON\t6\u0000E\u0001\u0001X=\u007f\u0015\u0001\u0000^_n[NQU >[OW7";
        objectArray[132] = "@h^X\u0002\rV.\u0010^f\nU.\u0001\u0005\n8\u0007iXRWo\\-_\f\u0002\u001d\u00018]\u0013f";
        objectArray[133] = "M\u007f#2r\u007f\u00155t\n\u029b\u0004O#qklk\u0018,.o";
        objectArray[134] = "\u0002^LklVZ\u0014\u001bS\u054b-\u0000\u0002\u001e2rBW\rA6";
        objectArray[135] = "S\u0013yN}L\u000f[b\b\u0005\u05591\u000bfN~JI\u001b{\u000fy)";
        objectArray[136] = "?E\u0019\u001f\u0015y#\u0017\u000f\u0002nh;_k\u0013\u001e/3E\u0014C\u001e.5'";
        objectArray[137] = "&\u001cz6\u0012\u00125\u001d\u007f8x\u0018-\u001bex#\u00187gzcE\u0012,X\"q\u0015\nK";
        objectArray[138] = "DZ;s\f5_\r:*=Em\u007f\u0001MTbK\blvO5JQ";
        objectArray[139] = "\u0017:4;IQ\u001e9p/(T\t6e\u000fAT\u0013=\n=M\u000f\u00145v=HMUP";
        objectArray[140] = "m\u001d\u000eZp43KK\u0004\u0013)f\u0006\u0016\u0006\u007f\u001b;FHP\u0013,7K\r\u000byq0\u0015\u001ca*u2\n\u001b\u0007}|a\u0000\u000ba";
        objectArray[141] = "\u0011q\u0001\u001e5\u000b\r#\u0017\u0003N\u000f\u0017k\u000f\rN\b\u0012v\u0015\u0012(\u0007\u0018x\u0012|";
        objectArray[142] = "\u001f\u0000=\f\u0018\u000f\u0006\u0003.\u001b&\u0007e\t?\u001cG\u0017\\S7\u000f\u0016f";
        objectArray[143] = "s\u000e\f)\u0017K+D[\u0011\u04090y_\u000ep\u0019\t#W\u001d!hZ([\u0001\u007f\u000eU\"U\u0006\u0011S\r4_\u0007-\bV:\u0002g";
        objectArray[144] = "MFp3r`\u0015\f'\u000b\u019c\u001bO\u001a\"jlt\u0018\u0015}n";
        objectArray[145] = "={$u\nHe1sM\u04a13m1q?\bI`*72";
        objectArray[146] = "|Os%\u001db$\u0005$\u001d\u01ba\u0019|\u0019# Y`,\u0010!c";
        objectArray[147] = ";[e}\u0014\bsW4fn\u00003\n<k\u0007\u0003I\u0006a<\u0015\r#[fb\u0004g";
        objectArray[148] = "R\u000fAE2\u0002N]WXI\u0013L\u0016S''\u001b\u000e\u0002QXw\u001b\u000f\u00043I9T^\u000fL\u00199UXm";
        objectArray[149] = "Viv\b`!\u0015u%\b\u0004*AxBM~$Jk\u0019\u0000e,Mu Zm?\u001c\u0004";
        objectArray[150] = "J@u/iQ\u0012\n\"\u0017\u02aa*H\u001c'vwE\u001f\u0013xr";
        objectArray[151] = "&^Fv\u0011t8IK\u007fn+\"M]a9||\u001a\u0005\r\u0016\u007f|\u001a]o\u000092\u001c";
        objectArray[152] = "\u0013_x\fQ\u001dK\u0015/4\u055ef\u0015\fhX\u0016\u0018T\u000bnD";
        objectArray[153] = ".O*v<\u0004k^7;\u0004\u001d8G?8ign\u001f$'d[5D*z\u0004";
        objectArray[154] = "FN/H?;\u001e\u0004xp\u0479@\u0010\u0005!O*'\u0003\u0004$A";
        objectArray[155] = "{\u001d\u000616#:XUh4\\'K\u00170=0\u0015\u001fRacfBFWa!6(\u001bP?0\\";
        objectArray[156] = "\u0011Ze\u0014ZxA\u0005~\b=f\u0018GA\u0019Yz\u0013;\u007fL\f|\u0014Q\"KRm~";
        objectArray[157] = "\u001e'@_+WFm\u0017g\u0233,\u001ap\u0013\u0002d]\u001ciI\u0007";
        objectArray[158] = "\fUtO\u000feF\u0012g@5f\u001bV\\_D\t\u0018Z ]WvHZ![5";
        objectArray[159] = "(=y;}$pw.\u0003\u0548_(k)>9&xb+}";
        objectArray[160] = "RM(\u0010w\u0019\u0001H:\u001db}\u000e\u001c6\u0014b\u0011<O{D>}\u001aH/\tkG\n\b+\t\u0005";
        objectArray[161] = "\u0004\ta\u0012z\\\\C6*\u0480'\u0004_1\u0017>^TV3T";
        objectArray[162] = "^Hh\u000bvfB\u001a~\u0016\rdYGs\u0013\r4\u0000V{\t1o[X&i";
        objectArray[163] = "37.Pm}>,h]\u0010\u007f%1\u0010L`87/o\u001c`91M~R/h:2.R.nX#`\u001d\u007fe's`\u001cy\u0007";
        objectArray[164] = "\u007f?Lnvv~lB:\u001df\u007fuHl{q^nWlXlfkSz\u001dag0Hdaabr\t\u0001";
        objectArray[165] = "vF_\u000f;8.\f\b7\u01ccC.\bSO-( H\u0004J";
        objectArray[166] = "\t\"Hh\u0013`^-\u0017lrt]27`\u0017bn/\nh\u0018k]N\u001bi\u0017i^(\u0014c\u0019n0w\u001d0\u0013n_ \u0012o\u0017\u000f";
        objectArray[167] = "\u001ceS\u0011*%D/\u0004)\u03e7^\u001e9\u0001H41I6^L";
        objectArray[168] = "00|bZV&v2d>Z)g'4i\u000fy6\u007fXA^x3}9\\O9:";
        objectArray[169] = "{mF>I`#'\u0011\u0006\u03a9\u001b{;\u0016;\rb+2\u0014x";
        objectArray[170] = "\u001azI\u001e4B\u000fg@F\u000f\u0007\u001f`BZ\u000fN\u0004hEW6\u0014\f{\u0014&4B\u0019`D\u001ao\u0019\u0017=$";
        Object[] objectArray2 = objectArray;
        objectArray[171] = "ZXZ$88CUG>V#O2]%)=[\u0003C2$4";
    }

    private static Class calcClass_467(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemReferenceUtil.calcInt_619(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemReferenceUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1401(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1402(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1403(long l, long l2) {
        int n = ItemReferenceUtil.calcInt_619(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemReferenceUtil.calcClass_467(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemReferenceUtil.calcClass_467(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemReferenceUtil.calcField_1401(clazz3, string2, clazz2)) != null) {
                    ItemReferenceUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemReferenceUtil.calcField_1402(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemReferenceUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemReferenceUtil.calcClass_467(1617080557566322L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1401(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1402(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1403(long l, long l2) {
        int n = ItemReferenceUtil.calcInt_619(l, l2);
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
                clazz3 = ItemReferenceUtil.calcClass_467(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemReferenceUtil.calcClass_467(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemReferenceUtil.calcMethod_1401(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemReferenceUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemReferenceUtil.calcClass_467(1617080557566322L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemReferenceUtil.calcMethod_1402(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemReferenceUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemReferenceUtil.calcClass_467(1617080557566322L, 0L);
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

    private static MethodHandle calcMethodHandle_467(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'O' || c == 'H' || c == '\u00fd' || c == 'G') {
                field = ItemReferenceUtil.calcField_1403(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemReferenceUtil.calcMethod_1403(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_614(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemReferenceUtil.calcMethodHandle_467(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_687(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemReferenceUtil.class, "calcObject_613", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemReferenceUtil.class, "calcInt_618", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ItemReferenceUtil.class, "calcObject_614", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

