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
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinFishingHook;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.AutoFishMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class CommandExceptionUtil
extends ToggleableModule {
    private final Timer timer;
    private final BooleanSetting booleanSetting;
    private final EnumSetting<AutoFishMode> enumSetting;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Integer> numberSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive object) {
        long l = longValue ^ 0xA69EAEB39ABL;
        int n = AutoEat.getInt_73();
        CommandExceptionUtil commandExceptionUtil = object2;
        Object object2 = object;
        object = commandExceptionUtil;
        if (n == 0) {
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            if (((Player)class_7462).fishing == null) {
                return;
            }
            RusherHackAPI.schedule(() -> ((CommandExceptionUtil)object).lambda$onPacketReceive$0((EventPacket$Receive)object2));
        }
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x442575569880L;
        return String.valueOf(this.numberSetting.getValue());
    }

    @Subscribe
    private void setEventUpdate(EventUpdate eventUpdate) {
        block25: {
            boolean bl;
            int n;
            CommandExceptionUtil commandExceptionUtil;
            long l;
            block24: {
                int n2;
                block20: {
                    block19: {
                        block21: {
                            CommandExceptionUtil commandExceptionUtil2;
                            block23: {
                                boolean bl2;
                                block22: {
                                    FishingHook class_15362;
                                    block18: {
                                        int n3;
                                        int n4;
                                        block17: {
                                            block15: {
                                                block16: {
                                                    block14: {
                                                        block13: {
                                                            l = longValue ^ 0x714E8D40F841L;
                                                            n2 = AutoEat.getInt_73();
                                                            commandExceptionUtil = commandExceptionUtil3;
                                                            n4 = n = commandExceptionUtil.getInt_75();
                                                            if (n2 != 0) break block13;
                                                            long cfr_ignored_0 = 0xC90465B6ED3F777L ^ l;
                                                            if (n4 < 36) break block14;
                                                            n4 = ((Boolean)commandExceptionUtil.booleanSetting.getValue()).booleanValue() ? 1 : 0;
                                                        }
                                                        if (n2 != 0) break block15;
                                                        if (n4 != 0) break block16;
                                                        n4 = n;
                                                        long cfr_ignored_1 = 0xC90465B6ED3F777L ^ l;
                                                        n3 = InventoryUtils.getSelectedHotbarSlot() + 36;
                                                        if (n2 != 0) break block17;
                                                        if (n4 == n3) break block16;
                                                        n4 = n;
                                                        long cfr_ignored_2 = 0x629FC130318BD4C0L ^ l;
                                                        n3 = 45;
                                                        if (n2 != 0) break block17;
                                                        if (n4 == n3) break block16;
                                                    }
                                                    return;
                                                }
                                                n4 = n;
                                            }
                                            long cfr_ignored_3 = 0x629FC130318BD4C0L ^ l;
                                            n3 = 45;
                                        }
                                        CommandExceptionUtil commandExceptionUtil3 = n4 < n3 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                                        Minecraft class_3102 = Globals.Minecraft;
                                        LocalPlayer class_7462 = class_3102.player;
                                        class_15362 = ((Player)class_7462).fishing;
                                        if (n2 != 0) break block18;
                                        if (class_15362 == null) break block19;
                                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                                        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                        class_15362 = ((Player)ChatTypeDecoration).fishing;
                                    }
                                    FishingHook class_15363 = class_15362;
                                    bl = ((Entity)class_15363).method_31481();
                                    if (n2 != 0) break block20;
                                    if (bl) break block19;
                                    Minecraft SaveAllCommand = Globals.Minecraft;
                                    LocalPlayer class_7464 = SaveAllCommand.player;
                                    FishingHook class_15364 = ((Player)class_7464).fishing;
                                    Object object = class_15364.method_26957();
                                    if (n2 == 0) {
                                        if (object != null) {
                                            Minecraft class_3105 = Globals.Minecraft;
                                            CommandExceptionUtil commandExceptionUtil4 = commandExceptionUtil3;
                                            LocalPlayer class_7465 = class_3105.player;
                                            MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
                                            class_6362.method_2919((Player)class_7465, (InteractionHand)commandExceptionUtil4);
                                            Minecraft SaveOffCommand = Globals.Minecraft;
                                            CommandExceptionUtil commandExceptionUtil5 = commandExceptionUtil3;
                                            LocalPlayer class_7466 = SaveOffCommand.player;
                                            class_7466.method_6104((InteractionHand)commandExceptionUtil5);
                                            return;
                                        }
                                        object = commandExceptionUtil.enumSetting.getValue();
                                    }
                                    if (object != AutoFishMode.NORMAL) break block21;
                                    Minecraft SaveOnCommand = Globals.Minecraft;
                                    LocalPlayer class_7467 = SaveOnCommand.player;
                                    bl2 = ((IMixinFishingHook)((Player)class_7467).fishing).isBiting();
                                    if (n2 != 0) break block22;
                                    if (!bl2) break block21;
                                    commandExceptionUtil2 = commandExceptionUtil;
                                    if (n2 != 0) break block23;
                                    bl2 = commandExceptionUtil2.timer.ticksPassed(5);
                                }
                                if (!bl2) break block21;
                                commandExceptionUtil2 = commandExceptionUtil;
                            }
                            commandExceptionUtil2.setclass_1268((InteractionHand)commandExceptionUtil3);
                            return;
                        }
                        return;
                    }
                    CommandExceptionUtil commandExceptionUtil6 = commandExceptionUtil;
                    bl = commandExceptionUtil6.timer.ticksPassed((Integer)commandExceptionUtil6.numberSetting.getValue());
                }
                if (n2 != 0) break block24;
                if (!bl) break block25;
                Minecraft NetherFortressStructure = Globals.Minecraft;
                LocalPlayer class_7468 = NetherFortressStructure.player;
                bl = class_7468.method_6115();
            }
            if (!bl) {
                if (commandExceptionUtil3 == InteractionHand.MAIN_HAND) {
                    long cfr_ignored_4 = 0xC90465B6ED3F777L ^ l;
                    InventoryUtils.setHotbarSlot(n - 36);
                }
                Minecraft class_3109 = Globals.Minecraft;
                CommandExceptionUtil commandExceptionUtil7 = commandExceptionUtil3;
                LocalPlayer MessageSignature = class_3109.player;
                MultiPlayerGameMode class_6363 = Globals.Minecraft.gameMode;
                class_6363.method_2919((Player)MessageSignature, (InteractionHand)commandExceptionUtil7);
                Minecraft class_31010 = Globals.Minecraft;
                CommandExceptionUtil commandExceptionUtil8 = commandExceptionUtil3;
                LocalPlayer class_74610 = class_31010.player;
                class_74610.method_6104((InteractionHand)commandExceptionUtil8);
                commandExceptionUtil.timer.reset();
            }
        }
    }

    private int getInt_75() {
        int n;
        block5: {
            int n2;
            long l = longValue ^ 0x721A1B8B1E99L;
            CommandExceptionUtil commandExceptionUtil = commandExceptionUtil2;
            float f = -1.0f;
            int n3 = AutoEat.getInt_73();
            int n4 = -1;
            long cfr_ignored_1 = 0x7A854891BDF7E9EL ^ l;
            int n5 = n2 = 45;
            while (true) {
                block7: {
                    block8: {
                        block6: {
                            long cfr_ignored_2 = 0x3097A25B4F4F941FL ^ l;
                            if (n5 < 36) break;
                            Minecraft class_3102 = Globals.Minecraft;
                            LocalPlayer class_7462 = class_3102.player;
                            Slot class_17352 = ((Player)class_7462).inventoryMenu.method_7611(n2);
                            CommandExceptionUtil commandExceptionUtil2 = class_17352.method_7677();
                            Item class_17922 = net.minecraft.world.item.Items.FISHING_ROD;
                            ItemStack class_17992 = commandExceptionUtil2;
                            n = class_17992.method_31574(class_17922) ? 1 : 0;
                            if (n3 != 0) break block5;
                            if (n3 != 0) break block6;
                            if (n == 0 && n3 == 0) break block7;
                            CommandExceptionUtil commandExceptionUtil3 = commandExceptionUtil2;
                            float f2 = ItemUtils.getDurability((ItemStack)commandExceptionUtil3) * 100.0f - 1.0f;
                            n = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
                        }
                        if (n3 != 0) break block8;
                        if (n < 0 && n3 == 0) break block7;
                        CommandExceptionUtil commandExceptionUtil4 = commandExceptionUtil2;
                        ResourceKey class_53212 = Enchantments.LUCK_OF_THE_SEA;
                        CommandExceptionUtil commandExceptionUtil5 = commandExceptionUtil2;
                        ResourceKey class_53213 = Enchantments.LURE;
                        n = LootParamsUtil.calcInt_1387((ResourceKey<Enchantment>)class_53212, (ItemStack)commandExceptionUtil4) + LootParamsUtil.calcInt_1387((ResourceKey<Enchantment>)class_53213, (ItemStack)commandExceptionUtil5);
                    }
                    float f3 = n;
                    n5 = f3 == f ? 0 : (f3 > f ? 1 : -1);
                    if (n3 != 0) continue;
                    if (n5 > 0) {
                        f = f3;
                        n4 = n2;
                    }
                }
                n5 = --n2;
            }
            n = n4;
        }
        return n;
    }

    public CommandExceptionUtil() {
        long l = longValue ^ 0x2B9F0DC84A6BL;
        long cfr_ignored_0 = 0x7D96B202D99800E0L ^ l;
        long cfr_ignored_1 = 0x28CDAF8260E050ACL ^ l;
        super("AutoFish", "Automatically reels your fishing rod", ModuleCategory.PLAYER);
        CommandExceptionUtil commandExceptionUtil = this;
        long cfr_ignored_2 = 0x658F78435EE2E9E2L ^ l;
        this.booleanSetting_1 = new BooleanSetting("AutoDisable", (3 & 4) != 0);
        CommandExceptionUtil commandExceptionUtil2 = this;
        long cfr_ignored_3 = 0x5C030F3F2F28B1B7L ^ l;
        commandExceptionUtil.booleanSetting = new BooleanSetting("AutoSwitch", (4 ^ 5) != 0);
        CommandExceptionUtil commandExceptionUtil3 = this;
        long cfr_ignored_4 = 0x1D2AE561750327D5L ^ l;
        long cfr_ignored_5 = 0xB87B35CDAF08203L ^ l;
        long cfr_ignored_6 = 0x53E7A9D06898534DL ^ l;
        this.numberSetting = new NumberSetting<Integer>("CastDelay", 20, 3 & 4, 30);
        CommandExceptionUtil commandExceptionUtil4 = this;
        long cfr_ignored_7 = 0x3AE6F142DF18D3D3L ^ l;
        this.enumSetting = new EnumSetting<AutoFishMode>("Mode", AutoFishMode.NORMAL);
        CommandExceptionUtil commandExceptionUtil5 = this;
        this.timer = new Timer();
        Setting[] settingArray = new Setting[4];
        settingArray[3 & 4] = this.booleanSetting_1;
        settingArray[2 ^ 3] = this.booleanSetting;
        settingArray[2] = this.numberSetting;
        settingArray[3] = this.enumSetting;
        this.registerSettings(settingArray);
    }

    private /* synthetic */ void lambda$onPacketReceive$0(EventPacket$Receive eventPacket$Receive) {
        int n;
        InteractionHand[] class_1268Array;
        int n2;
        CommandExceptionUtil commandExceptionUtil;
        block17: {
            block18: {
                block25: {
                    double d;
                    block26: {
                        double d2;
                        double d3;
                        block24: {
                            Object object;
                            double d4;
                            block22: {
                                block23: {
                                    block21: {
                                        block20: {
                                            Packet<?> class_25962;
                                            block19: {
                                                Packet<?> class_25963;
                                                AutoFishMode autoFishMode;
                                                Object object2;
                                                block12: {
                                                    block14: {
                                                        block13: {
                                                            block16: {
                                                                double d5;
                                                                block15: {
                                                                    long l = longValue ^ 0x63EBE259F3F4L;
                                                                    commandExceptionUtil = commandExceptionUtil2;
                                                                    Minecraft class_3102 = Globals.Minecraft;
                                                                    LocalPlayer class_7462 = class_3102.player;
                                                                    CommandExceptionUtil commandExceptionUtil2 = ((Player)class_7462).fishing;
                                                                    n2 = AutoEat.getInt_73();
                                                                    object2 = commandExceptionUtil.enumSetting.getValue();
                                                                    autoFishMode = AutoFishMode.SOUND;
                                                                    if (n2 != 0) break block12;
                                                                    if (object2 != autoFishMode) break block13;
                                                                    class_25963 = eventPacket$Receive.getPacket();
                                                                    object2 = class_25963;
                                                                    if (n2 != 0) break block14;
                                                                    if (!(object2 instanceof ClientboundSoundPacket)) break block13;
                                                                    InteractionHand[] class_1268Array2 = class_1268Array = (InteractionHand[])class_25963;
                                                                    if (n2 == 0) {
                                                                        if (class_1268Array2.method_11894().value() != SoundEvents.FISHING_BOBBER_SPLASH) {
                                                                            return;
                                                                        }
                                                                        class_1268Array2 = class_1268Array;
                                                                    }
                                                                    CommandExceptionUtil commandExceptionUtil3 = commandExceptionUtil2;
                                                                    d3 = Math.abs(class_1268Array2.method_11890() - ((Entity)commandExceptionUtil3).method_23317());
                                                                    CommandExceptionUtil commandExceptionUtil4 = commandExceptionUtil2;
                                                                    d4 = Math.abs(class_1268Array2.method_11889() - ((Entity)commandExceptionUtil4).method_23318());
                                                                    CommandExceptionUtil commandExceptionUtil5 = commandExceptionUtil2;
                                                                    d2 = Math.abs(class_1268Array2.method_11893() - ((Entity)commandExceptionUtil5).method_23321());
                                                                    double d6 = d4 - 0.1;
                                                                    d5 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                                                    if (n2 != 0) break block15;
                                                                    if (d5 > 0) break block16;
                                                                    double d7 = d3 + d2 - 5.0;
                                                                    d5 = d7 == 0.0 ? 0 : (d7 > 0.0 ? 1 : -1);
                                                                }
                                                                if (d5 <= 0) break block17;
                                                            }
                                                            return;
                                                        }
                                                        object2 = commandExceptionUtil.enumSetting.getValue();
                                                    }
                                                    autoFishMode = AutoFishMode.PARTICLE;
                                                }
                                                if (object2 != autoFishMode) break block18;
                                                class_25962 = class_25963 = eventPacket$Receive.getPacket();
                                                if (n2 != 0) break block19;
                                                if (!(class_25962 instanceof ClientboundLevelParticlesPacket)) break block18;
                                                class_25962 = class_25963;
                                            }
                                            eventPacket$Receive = (ClientboundLevelParticlesPacket)class_25962;
                                            object = eventPacket$Receive;
                                            if (n2 != 0) break block20;
                                            if (object.method_11551() != ParticleTypes.FISHING) break block21;
                                            object = eventPacket$Receive;
                                        }
                                        if (n2 != 0) break block22;
                                        if ((double)object.method_11549() == 0.0) break block23;
                                    }
                                    return;
                                }
                                object = eventPacket$Receive;
                            }
                            CommandExceptionUtil commandExceptionUtil6 = commandExceptionUtil2;
                            d3 = Math.abs(object.method_11544() - ((Entity)commandExceptionUtil6).method_23317());
                            CommandExceptionUtil commandExceptionUtil7 = commandExceptionUtil2;
                            d4 = Math.abs(object.method_11547() - ((Entity)commandExceptionUtil7).method_23318());
                            CommandExceptionUtil commandExceptionUtil8 = commandExceptionUtil2;
                            d2 = Math.abs(object.method_11546() - ((Entity)commandExceptionUtil8).method_23321());
                            double d8 = d4 - 0.6;
                            d = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                            if (n2 != 0) break block24;
                            if (d > 0) break block25;
                            double d9 = d4 - 0.4;
                            d = d9 == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                        }
                        if (n2 != 0) break block26;
                        if (d < 0) break block25;
                        double d10 = d3 + d2 - 5.0;
                        d = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                    }
                    if (d <= 0) break block17;
                }
                return;
            }
            return;
        }
        class_1268Array = InteractionHand.values();
        int n3 = class_1268Array.length;
        int n4 = n = 2 & 5;
        while (n4 < n3) {
            InteractionHand class_12682 = class_1268Array[n];
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            InteractionHand class_12683 = class_12682;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            ItemStack class_17992 = ((LivingEntity)ChatTypeDecoration).method_5998(class_12683);
            n4 = class_17992.method_7909() instanceof FishingRodItem;
            if (n2 != 0) continue;
            if (n4 != 0) {
                commandExceptionUtil.setclass_1268(class_12682);
                return;
            }
            n4 = ++n;
        }
    }

    private void setclass_1268(InteractionHand object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue ^ 0x6A3F718F7A2BL;
                CommandExceptionUtil commandExceptionUtil = commandExceptionUtil2;
                CommandExceptionUtil commandExceptionUtil2 = object;
                object = commandExceptionUtil;
                int n = AutoEat.getInt_74();
                Minecraft class_3102 = Globals.Minecraft;
                CommandExceptionUtil commandExceptionUtil3 = commandExceptionUtil2;
                LocalPlayer class_7462 = class_3102.player;
                MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
                class_6362.method_2919((Player)class_7462, (InteractionHand)commandExceptionUtil3);
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                CommandExceptionUtil commandExceptionUtil4 = commandExceptionUtil2;
                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                ChatTypeDecoration.method_6104((InteractionHand)commandExceptionUtil4);
                ((CommandExceptionUtil)object).timer.reset();
                int n2 = n;
                object2 = object;
                if (n2 == 0) break block2;
                if (!((Boolean)((CommandExceptionUtil)object2).booleanSetting_1.getValue()).booleanValue()) break block3;
                object2 = object;
            }
            ((ToggleableModule)object2).toggle();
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
                        CommandExceptionUtil.longValue = VectorUtil.calcUtil3_2(-5627014307364071732L, -2727100227361685009L, MethodHandles.lookup().lookupClass()).calcLong_10(18392652328594L);
                        CommandExceptionUtil.listOfObject = new Object[128];
                        CommandExceptionUtil.listOfString_2 = new String[128];
                        CommandExceptionUtil.doVoid_649();
                        CommandExceptionUtil.map = new HashMap<K, V>(13);
                        var11 = CommandExceptionUtil.longValue ^ 85698627819005L;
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
                        var20_3 = new String[6];
                        var18_4 = 0;
                        var17_5 = "\u00b2\u00de\u0000\u00bcE\u00d02\u0081H\u00ef\u0096>\u00f0\u00a9\u00bd\u00f4\u00b9r\u00bc\u0000M\u0088\u00af\u0010@n\u00a8E\u00b7*Xt\u0099\u00c4H\u00fe\u009ausFY\u00bb\u00ae\u0016+\u00a8$\u00e8\u0006k\u0082)\u00c7\u0098\u000f\u00e5\u000e\u00d1\u0001\u00fch\u0002Q\u0002\u00ae\u0003\u00dd\u008e\u00c6\u00e2\u008f\u00d1\u001f\u00d3?`\u00fa\u00e3r\u00b2s\u00ce\u007f\u00c3\u008c[X\u00dc\u0092\u0010E\u00ee\u00c3b\u00bf-\u00c2\u00fd.S\u0017\u001e\u0086\u00daU\u00bb WF\u00dc\u00a0\u00d3]e\u00a5sg$\u009b\u00a11$Y\u0013\u0085\u00ac\u00e5)\u0004x\u00b6\u00ca\u00fc;\ra^\u00dd\u008f";
                        var19_6 = "\u00b2\u00de\u0000\u00bcE\u00d02\u0081H\u00ef\u0096>\u00f0\u00a9\u00bd\u00f4\u00b9r\u00bc\u0000M\u0088\u00af\u0010@n\u00a8E\u00b7*Xt\u0099\u00c4H\u00fe\u009ausFY\u00bb\u00ae\u0016+\u00a8$\u00e8\u0006k\u0082)\u00c7\u0098\u000f\u00e5\u000e\u00d1\u0001\u00fch\u0002Q\u0002\u00ae\u0003\u00dd\u008e\u00c6\u00e2\u008f\u00d1\u001f\u00d3?`\u00fa\u00e3r\u00b2s\u00ce\u007f\u00c3\u008c[X\u00dc\u0092\u0010E\u00ee\u00c3b\u00bf-\u00c2\u00fd.S\u0017\u001e\u0086\u00daU\u00bb WF\u00dc\u00a0\u00d3]e\u00a5sg$\u009b\u00a11$Y\u0013\u0085\u00ac\u00e5)\u0004x\u00b6\u00ca\u00fc;\ra^\u00dd\u008f".length();
                        var16_7 = 24;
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
                            var20_3[var18_4++] = CommandExceptionUtil.calcString_566(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "L\u00ad!\u0091*I7\u0090\u00bd\r\u0099\u00b2\u00a1\u00a30\u001d\u001e\u00d7\u00c9\u0083\r\u00f5\u00ad\u0099\u0083 _\u0096)(\u00bb\u0081 \u0084\u00e3J%\u00ccey\u001e\u0091\u00ef\u00c8\u00ae!a\u001d\u00ce\u0092\u0007\u00c3q\u00b3\u00cee\u00d1\u001a\u00a0\u00fezS\u00ff\u00f9\u0013";
                            var19_6 = "L\u00ad!\u0091*I7\u0090\u00bd\r\u0099\u00b2\u00a1\u00a30\u001d\u001e\u00d7\u00c9\u0083\r\u00f5\u00ad\u0099\u0083 _\u0096)(\u00bb\u0081 \u0084\u00e3J%\u00ccey\u001e\u0091\u00ef\u00c8\u00ae!a\u001d\u00ce\u0092\u0007\u00c3q\u00b3\u00cee\u00d1\u001a\u00a0\u00fezS\u00ff\u00f9\u0013".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = CommandExceptionUtil.calcString_566(var21_9).intern();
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
                CommandExceptionUtil.listOfString = var20_3;
                CommandExceptionUtil.listOfString_1 = new String[6];
                CommandExceptionUtil.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\n\u0093\u00dc\u00d0*-X[\u00f2\u00e6\u00f4\r\u00fd7I:\u00d3\u0095D+\u00b9\u0006\u00e8\u00d6?W\u00132\u00f6S\u00e7\u00b3";
                var5_15 = "\n\u0093\u00dc\u00d0*-X[\u00f2\u00e6\u00f4\r\u00fd7I:\u00d3\u0095D+\u00b9\u0006\u00e8\u00d6?W\u00132\u00f6S\u00e7\u00b3".length();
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
                    var4_14 = "\u00cc`\u00bb\u0094w\u0017\u00c9\u00fbrK\u00ca\u007f\u00fe\u00e8\u0080\u0088";
                    var5_15 = "\u00cc`\u00bb\u0094w\u0017\u00c9\u00fbrK\u00ca\u007f\u00fe\u00e8\u0080\u0088".length();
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
        CommandExceptionUtil.listOfLong = var6_12;
        CommandExceptionUtil.listOfInteger = new Integer[6];
        CommandExceptionUtil.listOfString[4] = "\u00bab\u00b9\u00b1\u00df\u00dd\u00d9\u008f\u009e\u0080\u00ff\u0081r%\u0091\u00e2";
        CommandExceptionUtil.listOfString_2[6] = "java/lang/Integer";
        CommandExceptionUtil.listOfString_2[7] = "java/lang/Void";
        CommandExceptionUtil.listOfString_2[14] = "java/lang/Boolean";
        CommandExceptionUtil.listOfString_2[34] = "java/lang/Float";
        CommandExceptionUtil.listOfString_2[44] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_297(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_566(byte[] byArray) {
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

    private static String calcString_567(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2B47;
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
            CommandExceptionUtil.listOfString_1[n2] = CommandExceptionUtil.calcString_566(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_769(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandExceptionUtil.calcString_567(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_866(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_772(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x9E;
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
            CommandExceptionUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_773(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CommandExceptionUtil.calcInt_772(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_867(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_774(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 30;
            case 2 -> 3;
            case 3 -> 11;
            case 4 -> 5;
            case 5 -> 27;
            case 6 -> 49;
            case 7 -> 52;
            case 8 -> 54;
            case 9 -> 20;
            case 10 -> 21;
            case 11 -> 46;
            case 12 -> 32;
            case 13 -> 34;
            case 14 -> 33;
            case 15 -> 45;
            case 16 -> 18;
            case 17 -> 61;
            case 18 -> 31;
            case 19 -> 26;
            case 20 -> 47;
            case 21 -> 51;
            case 22 -> 59;
            case 23 -> 43;
            case 24 -> 36;
            case 25 -> 4;
            case 26 -> 8;
            case 27 -> 28;
            case 28 -> 50;
            case 29 -> 37;
            case 30 -> 55;
            case 31 -> 2;
            case 32 -> 25;
            case 33 -> 24;
            case 34 -> 53;
            case 35 -> 19;
            case 36 -> 62;
            case 37 -> 63;
            case 38 -> 60;
            case 39 -> 48;
            case 40 -> 29;
            case 41 -> 35;
            case 42 -> 42;
            case 43 -> 40;
            case 44 -> 12;
            case 45 -> 9;
            case 46 -> 56;
            case 47 -> 13;
            case 48 -> 16;
            case 49 -> 22;
            case 50 -> 6;
            case 51 -> 23;
            case 52 -> 38;
            case 53 -> 58;
            case 54 -> 44;
            case 55 -> 39;
            case 56 -> 15;
            case 57 -> 10;
            case 58 -> 0;
            case 59 -> 57;
            case 60 -> 14;
            case 61 -> 7;
            case 62 -> 41;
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
        CommandExceptionUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_649() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\fnM:3\u000b\fnZf?\u0004\u0016%Zx?\u0011\u0011T\u000e h";
        objectArray[1] = "\u0018;[ARd\u0018;L\u001d^k\u0002pL\u0003^~\u0005\u0001\u001eZ\f;";
        objectArray[2] = "+q+\u0010pq+q<L|~1:<R|k6Kl\u000f-";
        objectArray[3] = "\u0007\u0007z7Cl\u001b\u001dxkYx\u000b\u001e3z^k\r[n|Em\u0001\u001bz7b|\u001c\u0001twV";
        objectArray[4] = "%|`>7w.sqqVy%xu+";
        objectArray[5] = "s\u0001\f\r8\"o\u001b\u000eQ\"6\u007f\u0018E@&>y\u001d\u001f\r+'u]\u001eW#;o]\"M<2r\u0007\u0004Q3\u0002h\u001a\u0007P";
        objectArray[6] = Integer.TYPE;
        CommandExceptionUtil.listOfString_2[6] = "java/lang/Integer";
        objectArray[7] = Void.TYPE;
        CommandExceptionUtil.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "b)\u0007B\u001do~3\u0005\u001e\u0007{n0N\u000f\u0003sh5\u0014B\u0006w}7N\u0274";
        objectArray[9] = "N\u0010h0\u0016KR\njl\f_B\t!}\bWD\f{0\rSQ\u000e!\u0257";
        objectArray[10] = "kJ$\u0015\u0013_wP&I\tKgSmX\u000eXa\u00160^\u0015^mV$\u0015$DqU\u0010^\u0015^mV$";
        objectArray[11] = " g*+&\u0006 g=w*\t:,=i*\u001c=]h6}";
        objectArray[12] = "lb\u001b5b\fgm\nz\u0005\u000erf\n1>";
        objectArray[13] = "\u0002L0({7\tC!g\u00174\u0007A#(;";
        objectArray[14] = Boolean.TYPE;
        CommandExceptionUtil.listOfString_2[14] = "java/lang/Boolean";
        objectArray[15] = "\u0010\rfa\u0005J\u0010\rq=\tE\nFq#\tP\r7#y]\u0014";
        objectArray[16] = "\u00118IR\b@\u00118^\u000e\u0004O\u000bs^\u0010\u0004Z\f\u0002\fNS\u0011";
        objectArray[17] = "gZ\u001ew~\u001dgZ\t+r\u0012}\u0011\t5r\u0007z`[k%M";
        objectArray[18] = "\u0004Fj=W\u001f\u0018\\haM\u000b\b_#pI\u0003\u000eZy=D\u001a\u0002\u001alpF\u000f\u0018GbaVD\u000eZyzQ\u0013E}@z]\u0003\u0005rd`M\u0003\u0005SE|J\u0001";
        objectArray[19] = "}y{@D\t}yl\u001cH\u0006g2l\u0002H\u0013`C>\\\u0010W";
        objectArray[20] = "KDF\\I\u001bKDQ\u0000E\u0014Q\u000fQ\u001eE\u0001V~\u0003G\u0015";
        objectArray[21] = "~\u0014\u001c,=Tb\u000e\u001ep'@r\rUa StH\u000ev&MbH/k\"Dc";
        objectArray[22] = ">2\u0004R\u0000P\"(\u0006\u000e\u001aD2+M\u001f\u001eL4.\u0017R\u001bH!,M\u0005";
        objectArray[23] = "PME\u0004^bLWGXDv\\T\fICeZ\u0011QOXcVQE\u0004bbR]GX\u007frKKKDK";
        objectArray[24] = "\rMml\u0019l\u0011Wo0\u0003x\u0001T$!\u0004k\u0007\u0011y'\u001fm\u000bQml)v\rSo#\u0005J\u0007K~+\u0005~";
        objectArray[25] = "<B\u001b\u0013j\u0002 X\u0019Op\u00160[R^t\u001e6^\b\u0013y\u0007:\u001e;Qw\u00152\\\u000f";
        objectArray[26] = "B\u0007\"AAsB\u00075\u001dM|XL5\u0003Mi_=gX\u001e)";
        objectArray[27] = "V8%~\u0016\u001eV82\"\u001a\u0011Ls2<\u001a\u0004K\u0002`gHB";
        objectArray[28] = "FT\u001b\u0004x~FT\fXtq\\\u001f\fFtd[n^\u0012%%";
        objectArray[29] = "3%\b@bv3%\u001f\u001cny)n\u001f\u0002nl.\u001fMY6-";
        objectArray[30] = "qxg3\b'qxpo\u0004(k3pq\u0004=lB\"%\\}";
        objectArray[31] = "\u001e\u007f)GE~\u001e\u007f>\u001bIq\u00044>\u0005Id\u0003EhZ\u001a&";
        objectArray[32] = "\"'\u0000\u0018\b?>=\u0002D\u0012+.>IU\u0016#(;\u0013\u0018\u001b:${\u0012B\u0013&>{.B\u001f'\u0018!\u000eZ\t";
        objectArray[33] = "uB\u0004`l8uB\u0013<`7o\t\u0013\"`\"hxAy8h";
        objectArray[34] = Float.TYPE;
        CommandExceptionUtil.listOfString_2[34] = "java/lang/Float";
        objectArray[35] = "(,4-S7466qI#$5}`M+\"0'-\u0157";
        objectArray[36] = "_\u000f\u0006\u0011OYT\u0000\u0017^2AG\u0007\u001e\u0017";
        objectArray[37] = "@\tX%.K\\\u0013Zy4_L\u0010\u0011h0WJ\u0015K%5S_\u0017\u0011\u00ca";
        objectArray[38] = "J\u001e\u0018\u00100fV\u0004\u001aL*rF\u0007Q].z@\u0002\u000b\u0010#cLB\u0019[#gP\u001e\u001a\u0010/|A\u0019\u0013[l^J\b\nR'";
        objectArray[39] = "92\u0006.\u0017-\u0010\u000b\u001a4\u0015q\n\u001f\n7^`\r\f\fr\u0003f\u0016\n\u00002\u0017-1\u001b\u001d(\u0019m\u0005E";
        objectArray[40] = "G'\nCPF[=\b\u001fJRK>C\u000eMAM{\u000e\u0002O^I;\tCGKK0\u001d\u0019K\\F&C.M^E4\u0003\tgKK0\u001d\u0019K\\F";
        objectArray[41] = "\u0003m2\u001e<i\u001fw0B&}\u000ft{S\"u\tq!\u001e/l\u000513U/h\u0019m0\u001e#s\bj9U`Q\u0003{ \\+_\rk0W!n\u0015";
        objectArray[42] = "3\f\u0011v:K3\f\u0006*6D)G\u000646Q.6S`o\u0012";
        objectArray[43] = "\u0018\u0006<\nkn\u0018\u0006+Vga\u0002M+Hgt\u0005<z\u001212";
        objectArray[44] = Double.TYPE;
        CommandExceptionUtil.listOfString_2[44] = "java/lang/Double";
        objectArray[45] = "xy\u0011\u00181Dxy\u0006D=Kb2\u0006Z=^eCW\u0005e\u0015";
        objectArray[46] = "\u001eD?j'W\u001eD(6+X\u0004\u000f((+M\u0003~ypz\u000e";
        objectArray[47] = "<*57\u001147%$xr9\"#";
        objectArray[48] = "\u0013dL\u0010\n\u0007\u0013d[L\u0006\b\t/[R\u0006\u001d\u000e^\n\tQY";
        objectArray[49] = "ua!\u0006J!i{#ZP5yxhKT=\u007f}2\u0006Y$s=#^]:n`hF] m|4C\u0016\u0011lv(\\h5yx#\\";
        objectArray[50] = "Z0;s\u0018dZ0,/\u0014k@{,1\u0014~G\n}hL;";
        objectArray[51] = "@3)\u0018~\u0000@3>Dr\u000fZx>Zr\u001a]\to\u0005*]";
        objectArray[52] = "`h>DiD`h)\u0018eKz#)\u0006e^}Ry^5\u001a";
        objectArray[53] = "\u000e VV\u0002k\u000e A\n\u000ed\u0014kA\u0014\u000eq\u0013\u001a\u0011L^6";
        objectArray[54] = ">6~84\"\b\u0013~8#~\u0004\u001cds#`\u0004\tc\u0002q>SB+";
        objectArray[55] = "?+6\u000f~U#14SdA32\u007fB`I57%\u000fmP9w7DmT%+4\u000faO4,=D\"t?>6MiA254lcD%54";
        objectArray[56] = ";k\u0001`D\u0002'q\u0003<^\u00167rH-Z\u001e1w\u0012`W\u0007=74;E\u001f1k./U\u001c\u0015I/";
        objectArray[57] = "0PF#*9;_WlV 4_Q h0";
        objectArray[58] = " ghe\"\u001b:0d\n5A-hg]d\u001dy7\u000b37[:mlnf[.";
        objectArray[59] = "f\u0013'/rf;N4+Bz?\u001a8<\u0005jVB81;z?N,))\u0004f\u0013'/rf;N4+B";
        objectArray[60] = "Y}E9\u0014C\u0006.Z9+\u0015\u000emk?O\u0007\u000e\u0011\u000eo\u0017\u0005_-[4M\u0005c";
        objectArray[61] = "\u0004\u0013ko\u0011mHGwk(z\u0014\u0002p4DH@G-o\u0016\u001f\u0004\u001dw7Rc\u001d\u0014/9(";
        objectArray[62] = "x\u007fB=>bj.G5\\=g#\u001f0\u000bj?tG`\\,l$\u0018eg7m)K";
        objectArray[63] = "z4GA#(p>\u0018T[|vx\u001dL7N$:D\u0012[%fd\u0004U2)r|\u0016+9pz\u007f\u0014\u0010`\"di}";
        objectArray[64] = "o\u0006\u000b\u0010J`$J\u0013\n!|9\u000b)\u000b]m=\r2\bF{TK\u0014\fXy=G\u0000\u0014J\u0007h\bW\u000eAd?\u0005\u000f\u0017!";
        objectArray[65] = ").Ie\b\u00125;\u0004z7\u00045?!p\\\b5?yhO\f4(\u001aaT[eC";
        objectArray[66] = ",0\u0005gr$l*\u000bc\u0010\u011e\u0011rI9i$x~]!{Z";
        objectArray[67] = "+H(.nkzDp%\u001f\u045a\u0015F+-`+h\u001fj2n";
        objectArray[68] = "@\u0017(\u00039\u0011\u0018\u0011dS\u0004B\u0018\u0019rVS\u0015FJ/:4\u001d\u001f\r'CvCC\u001b";
        objectArray[69] = "|\u0005A\fj\u0001p\u0005SW\f\r*\\^\u0000e\u0001\u0013R^\u0010ag$QST|\u001b5XV\u0001\f";
        objectArray[70] = "K~\u00166U\u0019\t J d\u0005\u00163\u0010(\b7A~I~d\t\u0016$Ls\u0016\u0004\u0012)\u0016O\u000e\u000fD3\u000b+\u001e\u001e\u001e)p$ZP\u00197\u0016=\u0016\u0012\u0000O";
        objectArray[71] = "\u001ab\u001cv2\u0016\u0001&ZsO\b\nVB2.\u000f\u001e\u001cJ$&P\u0001`[-#\u0005q";
        objectArray[72] = "N\u0017\u001b\u0001B\u001b\u0017E\u0005\u0017+EA\u0002\u001a\u001dGw\u0013@EE+F\u0016\u0017K\u000b\u0010\u001eL\u0017Jz";
        objectArray[73] = "}q{\u0010\u007f\u0018g&w\u007fcNaz\u007f\u0013Q\u001d$\"$\u007flL\"fc\u001b|]x|\u0018Cy\u001d\u007fz{\u0014tEf\u001a";
        objectArray[74] = "P\u001d>iS;\u0001\u0011fb\"inA3mZkUIybG\u0000\u0003\u001dfqI;\u000bWil\"";
        objectArray[75] = "\u0000\u0014z\u0018~CE\u00157Z\u001a*?#[+@r\u0000\u0014z\u0018~CE\u00157Z";
        objectArray[76] = "\u0005O\u000e\u0006HTTCV\r9\u0526;\u0014]YE\u0014_\u0004L\u0003_o\u0007\u0001\f\u0004Y\fP\fT\u001d9";
        objectArray[77] = "\u0003}\u001d\bj;^,\u001d\u001c\u000b9Wm\u0006\u0015g\u000b\u0001(ZB2\\S{\u000fK{ Br\n\u001e\u000b";
        objectArray[78] = "_kz`#u\n'ep\u00126P>x`J#J.vw\u0012vL5be{zX-p\u001b{ Xlkgj)]9\u001b";
        objectArray[79] = "\u007f>Pv|\u001ao/\nl\u0007\u0010t<\u000bfPC%hW\nm\u0011*-\u0014n}\u0000p7";
        objectArray[80] = "\u000f|\u000e\u0006\rZ^pV\r|\u02e91qO\u0006\u0005\u001fX}[\u001e\u0017a";
        objectArray[81] = "?\u000e\\,\u001e\u001b3\u000eNwx\u0003gTZ ?\u0013\u000eYM$A\rrHD!\u0014}?\u000e\\,\u001e\u001b3\u000eNwx";
        objectArray[82] = "j' ]%Fz6zG^La%{M\t\u001f0p/!4M?4dE$\\e.";
        objectArray[83] = "<tzx*mp f|\u0013z,ea#\u007fHx <x/\u001f<zf ic%s>.\u0013";
        objectArray[84] = "\"6T`lP<&\u00176Q\u0001*$)z+\u0007-9\u0001f-\u001fG>_n`\u001f|f\u0005nan!\"\\~.^{g\u00189Q";
        objectArray[85] = "@CoF\u0010>F\u0003t\u001d\u0017Q\u0005\u001e`K\u0019<yEp\u001a\u001f1\u001a\u0012}B\u0006Q";
        objectArray[86] = "4\u0017hQN+iFhE/)`\u0007sLC\u001b7@(\u0012\u001fLp\u0018tOU0i\u0011,A/";
        objectArray[87] = "u*E\typ|4V\f\u0015$h6I\u0013y\u0016<s\u0019E)Ay2\u0014\u0014dqd2\u0016\n\u0015";
        objectArray[88] = "u\u0019\u001bv\u001e$m\fDzu\u0156\u0012\u0014DkJup\f_)HNtJI&\u0004u,\u0010I'uro\u0010Yi\u001c~{\bK\u0017";
        objectArray[89] = "?\u000e\u0004W}Rn\u0002\\\\\f\u0171\u0001PB\u000f6WfXW\u000fw";
        objectArray[90] = "\u0012.9Z!\u0016^z%^\u0018\u0001\u0002?\"\u0001t3Vz\u007fZ'd\u0012 %\u0002b\u0018\u000b)}\f\u0018";
        objectArray[91] = "d[OE\u0013yy[M[b\"\u007fF\nrYu)#I\u001c^6$\u001f\u001cG\u00046\u0018";
        objectArray[92] = "\u0006M\u0000\u00146\u000e\f\u0014\u001d\bX\n\u0017\u0017\u0004\u001e\u001f\u001a~H@O'HB\u001d\u001b\u0015't\u0006M\u0000\u00146\u000e\f\u0014\u001d\bX";
        objectArray[93] = "38L=S\u0001\u007flP9j\u0016#)Wf\u0006$wl\n=[s(/\u000ex\u0015CrjJ?j";
        objectArray[94] = "-Qgx/\"7\u0006k\u00173t1Zc{\u0001$|\u000b4\u0017<vrF\u007fs,g(\\\u0004qlp|K?)6p}:";
        objectArray[95] = "~\u0006]\u0007R;&\u0000\u0011Woh&\b\u0007R8?x__>\u000fm$\n\u001a\u0005\u0015:(";
        objectArray[96] = "QzEV&\u0017\u0016mE^MODz.B.AJ{R['\u0019D\u0001S\\*BT}JUrL.";
        objectArray[97] = "PJ\u000bFh YT\u0018C\u0004tMV\u0007\\hF\u0019\u0013W\u000b5\u0011]I\u0000_~mD@XQ\u0004";
        objectArray[98] = "\u001a30\u0000$:A1/\u0016M6\u00199*\u0005\u001ahCk~i.>\u001e&#X#%\u0000+";
        objectArray[99] = "'9)m_`.':h34:%%w_\u0006n`u!\u000bQ*:\"tI-33zz3";
        objectArray[100] = "!$\r\\0\u0004|y\u001eX\u0000\u0007w51Kd\u001b|IS_`\u001fo _Kx\r\u0011";
        objectArray[101] = "R%N=tbGe\u000ff\fbWrQk[=\u000f'\r\u0007hhJ \u000eeps\b\"";
        objectArray[102] = ">\u0012\u001f\u0012FO9\u0007E\u0001\"\u0482F\u0011A\u0007E\u001a<\u001b\u0018\u001aYt>W\u0006\u0019L\u000e4\u000e\u001b\u0005\"";
        objectArray[103] = "IY\u0016K\u000bb\u0011\u0003\u0016Jz<B\u001f\u001f\u001d\u0016\u000e\u0014ZBEFYL\u0005\u0019\b\u0017hA\u001e\u0007\u0005z0E\nF\n\u0006!L\u000f\u0013z";
        objectArray[104] = ")@z\u0003w\u00144Re\u0000\u0014\f=D~Ch\u001b*prDh\u00176Dd8n\u00164J#Q+N?\u0010\u001f\u0004kH2K|Sf\u0010++";
        objectArray[105] = "\u0004-KS{7Y|KG\u001a5P=PNv\u0007\u0007\u007f\u0001\u0014%PQ\u007f[X nR{\rR\u001a";
        objectArray[106] = "m6;+\\/wa7D@yq=?(r*4deDL~dd(8]wa1X";
        objectArray[107] = "s< -v\u0012%l|-\r3Z\u000b\u0002\u001d\r\u0006w28*wP'n8";
        objectArray[108] = "U4:C\u0004\u0011\u0000x%S5TVq6D5\u0012D49XVEIl 8";
        objectArray[109] = "OVs'ys\u000fL}#\u001b\u03c7r\u0014?ybs\u001b\u0018+ap\r";
        objectArray[110] = "rS>\u0000\u0010h*\t>\u0001a6y\u00157V\r\u0004+Xo\u0000a0r\u000f%\\P=i\u0011(1";
        objectArray[111] = "I~@b\u0018\u0000\u001f.\u001cbc<`NaW'zI~@b\u0018\u0000\u001f.\u001cb";
        objectArray[112] = "@UuD\u000b&\f\u0001i@21PDn\u001f^\u0003\u0004\u00013E\u000bTOFm\u001e\\=^_p\u00022";
        objectArray[113] = "\u0005\u001ed\u001en!@[n\u00154XRGd\u0016c\u000f\u0005\u001a7L7X\u0005\u001f9\u0015n VCgBb";
        objectArray[114] = "|]\u0000uZVlLZo!L\u007fVBdZ2/\u000b^d\u0011Ui\\EtY2";
        objectArray[115] = "a\u001fvTfp{Hz;q*l\u0010yl w0D\u0015Z/qk\f$P%.~";
        objectArray[116] = "t\u0011;@w<)@;T\u0016> \u0001 ]z\fwF{\u0003)[0\u001e'^l')\u0017\u007fP\u0016";
        objectArray[117] = "=A\u0001\u0003\t4v\r\u0019\u0019b<kL8\u0012\u0006>mL\u000e\u0013\"4zZ\n\u000597aLcC\u001f3\u007fN\nO\u000b+m0";
        objectArray[118] = "!\u0003\u000eF~!wSRF\u0005\u0003\u000636{N\u001f\u0002i\u0004Pa'4\u0013R\u0000='";
        objectArray[119] = "TVjAB\r\b\u0010;\u0003Il\u0016\u0006e\u0017J\u0011\t\u0000\u0005C\u001d\u0014\u0017U5A[\u0007WU\u0005FYR\u000f\rf\u0011T\n\u0016m";
        objectArray[120] = " `\u001c\r}q}1\u001c\u0019\u001cstp\u0007\u0010pA#7\\M%\u0016do\u0000\u0013fj}fX\u001d\u001c";
        objectArray[121] = "Z}^\"d|\u000bq\u0006)\u0015\u0132d\"\\#nv[w\u0010<~";
        objectArray[122] = "TTx?@\u007f]Jk:,+IHt%@\u0019\u001d\r$s\u0017NYWs&V2@^+(,";
        objectArray[123] = "y%\u001a\u001a@!()B\u00111\u02f0G{\u0018\b_!{~M\u0011A";
        objectArray[124] = "Vq/m/$C1n6W$S&0;\u0000{\u000brhW3.Nto5+5\fv";
        objectArray[125] = "6\"BUd\u0007q4TD\u0000DM3\fEg\u000679UX{h5uK[n\u0012?,VG\u0000";
        objectArray[126] = "g\u001b9Nde6\u0017aE\u0015\u0479YE\u007f\u0016/`>Mj\u0016n";
        Object[] objectArray2 = objectArray;
        objectArray[127] = "\nf\u0003VG#\u0010g\u0000Uv=\u0001\rFNHaW0\u001eH\u00041";
    }

    private static Class calcClass_573(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandExceptionUtil.calcInt_774(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandExceptionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1719(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1720(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1721(long l, long l2) {
        int n = CommandExceptionUtil.calcInt_774(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandExceptionUtil.calcClass_573(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandExceptionUtil.calcClass_573(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandExceptionUtil.calcField_1719(clazz3, string2, clazz2)) != null) {
                    CommandExceptionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandExceptionUtil.calcField_1720(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandExceptionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandExceptionUtil.calcClass_573(307884342912332L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1719(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1720(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1721(long l, long l2) {
        int n = CommandExceptionUtil.calcInt_774(l, l2);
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
                clazz3 = CommandExceptionUtil.calcClass_573(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandExceptionUtil.calcClass_573(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandExceptionUtil.calcMethod_1719(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandExceptionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandExceptionUtil.calcClass_573(307884342912332L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandExceptionUtil.calcMethod_1720(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandExceptionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandExceptionUtil.calcClass_573(307884342912332L, 0L);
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

    private static MethodHandle calcMethodHandle_573(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fb' || c == 'B' || c == '\u00d3' || c == 'F') {
                field = CommandExceptionUtil.calcField_1721(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandExceptionUtil.calcMethod_1721(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00b5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_770(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandExceptionUtil.calcMethodHandle_573(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_868(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandExceptionUtil.class, "calcObject_769", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandExceptionUtil.class, "calcInt_773", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CommandExceptionUtil.class, "calcObject_770", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

