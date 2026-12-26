/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.HolderUtil3;
import org.rusherhack.client.impl.ItemStringData;
import org.rusherhack.client.impl.Mode9;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class HotbarReplenish
extends ToggleableModule {
    private final EnumSetting<Mode9> enumSetting;
    private final ListSetting<Item> listSetting;
    private final WeakHashMap<Integer, Long> weakHashMap;
    private final Queue<Runnable> queue;
    private final BooleanSetting booleanSetting;
    private final Timer timer;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Integer> numberSetting;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Integer> numberSetting_1;
    private final ListSetting<Item> listSetting_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public HotbarReplenish() {
        block10: {
            ItemStringData itemStringData;
            Iterator iterator;
            Iterator iterator2;
            int[] nArray;
            HotbarReplenish hotbarReplenish;
            block9: {
                HolderUtil3 holderUtil3;
                block12: {
                    boolean bl;
                    HolderUtil3 holderUtil32;
                    block11: {
                        long l = longValue ^ 0x70F3E59A64A6L;
                        hotbarReplenish = iterator2;
                        long cfr_ignored_0 = 0x5F4290E41CE8BFD6L ^ l;
                        long cfr_ignored_1 = 0x504FEDD352E5E09AL ^ l;
                        super("HotbarReplenish", "Automatically replenishes items in your hotbar", ModuleCategory.COMBAT);
                        HotbarReplenish hotbarReplenish2 = hotbarReplenish;
                        long cfr_ignored_2 = 0x6237D82C3E9E8319L ^ l;
                        hotbarReplenish.enumSetting = new EnumSetting<Mode9>("Mode", Mode9.WHITELIST);
                        HotbarReplenish hotbarReplenish3 = hotbarReplenish;
                        long cfr_ignored_3 = 0x19C87068E24130E9L ^ l;
                        long cfr_ignored_4 = 0x144EAC85BB0FB3A5L ^ l;
                        Item[] class_1792Array = new Item[8];
                        class_1792Array[5 >> 3] = net.minecraft.world.item.Items.EXPERIENCE_BOTTLE;
                        class_1792Array[4 ^ 5] = net.minecraft.world.item.Items.ENCHANTED_GOLDEN_APPLE;
                        class_1792Array[2] = net.minecraft.world.item.Items.GOLDEN_APPLE;
                        class_1792Array[3] = net.minecraft.world.item.Items.END_CRYSTAL;
                        class_1792Array[4] = net.minecraft.world.item.Items.CHORUS_FRUIT;
                        class_1792Array[5] = net.minecraft.world.item.Items.ENDER_PEARL;
                        long cfr_ignored_5 = 0x2A822455B3E7D8BBL ^ l;
                        Block class_22482 = net.minecraft.world.level.block.Blocks.OBSIDIAN;
                        class_1792Array[6] = class_22482.method_8389();
                        long cfr_ignored_6 = 0x5246DB1CF12F9F0L ^ l;
                        Block class_22483 = net.minecraft.world.level.block.Blocks.ENDER_CHEST;
                        class_1792Array[7] = class_22483.method_8389();
                        hotbarReplenish2.listSetting = new ItemListSetting("Whitelist", class_1792Array).setVisibility(() -> {
                            long l = longValue ^ 0x2E29CDA69754L;
                            return ((Mode9)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode9.WHITELIST);
                        });
                        HotbarReplenish hotbarReplenish4 = hotbarReplenish;
                        long cfr_ignored_7 = 0x2B8DD4B05F9908CCL ^ l;
                        hotbarReplenish4.listSetting_1 = new ItemListSetting("Blacklist", new Item[2 & 5]).setVisibility(() -> {
                            long l = longValue ^ 0x6670BDBE34BCL;
                            return ((Mode9)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode9.BLACKLIST);
                        });
                        nArray = AutoTotem.getIntArray_18();
                        long cfr_ignored_8 = 0x5094B0A198306AL ^ l;
                        HotbarReplenish hotbarReplenish5 = hotbarReplenish;
                        HotbarReplenish hotbarReplenish6 = hotbarReplenish;
                        long cfr_ignored_9 = 0x5FC2ED814E466CA4L ^ l;
                        hotbarReplenish6.booleanSetting_2 = new BooleanSetting("WhileIdle", (3 ^ 3) != 0);
                        HotbarReplenish hotbarReplenish7 = hotbarReplenish;
                        long cfr_ignored_10 = 0x75E8B7924597E2EEL ^ l;
                        hotbarReplenish5.booleanSetting_1 = new BooleanSetting("Inventory", (3 & 4) != 0);
                        HotbarReplenish hotbarReplenish8 = hotbarReplenish;
                        long cfr_ignored_11 = 0x79C5889813994B44L ^ l;
                        hotbarReplenish7.booleanSetting = new BooleanSetting("Offhand", 3 >> 2);
                        HotbarReplenish hotbarReplenish9 = hotbarReplenish;
                        long cfr_ignored_12 = 0x40708EC25952B3F3L ^ l;
                        long cfr_ignored_13 = 0x748A031604BB5797L ^ l;
                        long cfr_ignored_14 = 0x4850709A911DF33DL ^ l;
                        hotbarReplenish5.numberSetting = new NumberSetting<Integer>("Threshold", 12, 5 >> 2, 63);
                        HotbarReplenish hotbarReplenish10 = hotbarReplenish;
                        long cfr_ignored_15 = 0x14FD9C653F438B36L ^ l;
                        long cfr_ignored_16 = 0x143E132AC5F8E5F6L ^ l;
                        hotbarReplenish5.numberSetting_1 = new NumberSetting<Integer>("Delay", 5 >> 2, 3 >> 2, 20);
                        HotbarReplenish hotbarReplenish11 = hotbarReplenish;
                        hotbarReplenish5.queue = new ConcurrentLinkedQueue<Runnable>();
                        HotbarReplenish hotbarReplenish12 = hotbarReplenish;
                        hotbarReplenish.weakHashMap = new WeakHashMap();
                        HotbarReplenish hotbarReplenish13 = hotbarReplenish;
                        hotbarReplenish.timer = new Timer();
                        Setting[] settingArray = new Setting[8];
                        settingArray[3 & 4] = hotbarReplenish.enumSetting;
                        settingArray[2 ^ 3] = hotbarReplenish.listSetting_1;
                        settingArray[2] = hotbarReplenish.listSetting;
                        settingArray[3] = hotbarReplenish.booleanSetting_2;
                        settingArray[4] = hotbarReplenish.booleanSetting_1;
                        settingArray[5] = hotbarReplenish.booleanSetting;
                        long cfr_ignored_17 = 0x79A9739300EDB535L ^ l;
                        settingArray[6] = hotbarReplenish.numberSetting;
                        long cfr_ignored_18 = 0x7369301659C882CBL ^ l;
                        settingArray[7] = hotbarReplenish.numberSetting_1;
                        hotbarReplenish.registerSettings(settingArray);
                        long cfr_ignored_19 = 0xA747980764EEEF7L ^ l;
                        long cfr_ignored_20 = 0x680D7ED6650E841L ^ l;
                        HolderUtil3 holderUtil33 = new HolderUtil3("hotbarreplenish", "items");
                        long cfr_ignored_21 = 0x45333EDD582D62C5L ^ l;
                        long cfr_ignored_22 = 0x331ADFA23A8E00FDL ^ l;
                        holderUtil32 = new HolderUtil3("hotbarreplenish", "blacklist");
                        bl = holderUtil33.getFile().exists();
                        if (nArray != null) break block11;
                        if (bl) {
                            HolderUtil3 holderUtil34 = holderUtil33;
                            holderUtil34.read(holderUtil34);
                            iterator2 = holderUtil34.getList().iterator();
                            iterator = iterator2;
                            while (iterator.hasNext()) {
                                itemStringData = (ItemStringData)iterator2.next();
                                iterator = iterator2;
                                ItemStringData itemStringData2 = itemStringData;
                                hotbarReplenish.listSetting.add(itemStringData2.getclass_1792());
                                if (nArray == null) {
                                    continue;
                                }
                                break block9;
                            }
                            JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(hotbarReplenish.listSetting);
                        }
                        holderUtil3 = holderUtil32;
                        if (nArray != null) break block12;
                        bl = holderUtil3.getFile().exists();
                    }
                    if (!bl) break block10;
                    HolderUtil3 holderUtil35 = holderUtil32;
                    holderUtil3 = holderUtil35;
                    holderUtil35.read(holderUtil35);
                }
                iterator = holderUtil3.getList().iterator();
            }
            iterator2 = iterator;
            Iterator iterator3 = iterator2;
            while (iterator3.hasNext()) {
                itemStringData = (ItemStringData)iterator2.next();
                if (nArray == null) {
                    iterator3 = iterator2;
                    ItemStringData itemStringData3 = itemStringData;
                    hotbarReplenish.listSetting_1.add(itemStringData3.getclass_1792());
                    continue;
                }
                break block10;
            }
            JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(hotbarReplenish.listSetting_1);
        }
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block7: {
            int n;
            Packet<?> class_25962;
            block9: {
                block8: {
                    Integer n2;
                    WeakHashMap<Integer, Long> weakHashMap;
                    int[] nArray;
                    block6: {
                        long l = longValue ^ 0x692F149709FBL;
                        nArray = AutoTotem.getIntArray_18();
                        class_25962 = this;
                        Packet<?> class_25963 = this = eventPacket$Receive.getPacket();
                        if (nArray == null) {
                            if (class_25963 instanceof ClientboundContainerSetSlotPacket) {
                                class_25963 = this;
                            } else {
                                return;
                            }
                        }
                        ClientboundContainerSetSlotPacket class_26532 = (ClientboundContainerSetSlotPacket)class_25963;
                        n = class_26532.method_11450();
                        weakHashMap = class_25962.weakHashMap;
                        n2 = n;
                        if (nArray != null) break block6;
                        if (!weakHashMap.containsKey(n2)) break block7;
                        weakHashMap = class_25962.weakHashMap;
                        n2 = n;
                    }
                    long l = weakHashMap.get(n2);
                    if (nArray != null) break block8;
                    if (System.currentTimeMillis() - l > longValue_1) break block9;
                    eventPacket$Receive.setCancelled(3 >> 1);
                }
                return;
            }
            class_25962.weakHashMap.remove(n);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_4) {
        block41: {
            block48: {
                block49: {
                    block47: {
                        block45: {
                            block46: {
                                var2_5 = HotbarReplenish.longValue ^ 74223001104899L;
                                var4_6 = AutoTotem.getIntArray_18();
                                v0 = this;
                                this = var1_4;
                                var1_4 = v0;
                                v1 = Globals.Minecraft.screen instanceof AbstractContainerScreen;
                                if (var4_6 != null) break block45;
                                if (v1 == 0) break block46;
                                v1 = ((Boolean)var1_4.booleanSetting_1.getValue()).booleanValue();
                                if (var4_6 != null) break block45;
                                if (v1 == 0) break block47;
                            }
                            v1 = ((Boolean)var1_4.booleanSetting_1.getValue()).booleanValue();
                        }
                        if (var4_6 != null) break block48;
                        if (v1 == 0) break block49;
                        v1 = Globals.Minecraft.screen instanceof InventoryScreen;
                        if (var4_6 != null) break block48;
                        if (v1 != 0) break block49;
                        v1 = Globals.Minecraft.screen instanceof AbstractContainerScreen;
                        if (var4_6 != null) break block48;
                        if (v1 == 0) break block49;
                    }
                    return;
                }
                v1 = var1_4.queue.isEmpty();
            }
            if (var4_6 == null) {
                v1 = v1 == 0 ? 2 ^ 3 : 0;
            }
            v2 = var0_1 = v1;
            while (v2 != 0) {
                v3 = var1_4;
                v4 = (int)v3.timer.ticksPassed((Integer)v3.numberSetting_1.getValue());
                if (var4_6 == null && var4_6 == null) {
                    if (v4 == 0 || (var7_7 = var1_4.queue.poll()) == null) break;
                    v2 = var0_1;
                    var7_7.run();
                    var1_4.timer.reset();
                    continue;
                }
                break block41;
            }
            v4 = var0_1;
        }
        if (var4_6 == null) {
            if (v4 != 0) {
                return;
            }
            v4 = (int)((Boolean)var1_4.booleanSetting_2.getValue()).booleanValue();
        }
        if (var4_6 == null) {
            if (v4 != 0) {
                v4 = (int)PlayerUtils.getInput().hasHorizontalInput();
                if (var4_6 == null) {
                    if (v4 != 0) {
                        return;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                7942302423569137067L ^ var2_5;
                v4 = 36;
            }
        }
        v5 = var7_8 = v4;
        while (true) {
            block51: {
                block43: {
                    block44: {
                        block57: {
                            block42: {
                                block50: {
                                    if (((Boolean)var1_4.booleanSetting.getValue()).booleanValue()) {
                                        4854647550082741002L ^ var2_5;
                                        v6 = 45;
                                        if (var4_6 == null) {
                                            // empty if block
                                        }
                                    } else {
                                        5886684239350978748L ^ var2_5;
                                        v6 = 44;
                                    }
                                    if (v5 > v6) break;
                                    var12_19 = Globals.Minecraft;
                                    var15_20 = var12_19.player;
                                    var18_21 = ((Player)var15_20).inventoryMenu.method_7611(var7_8);
                                    var22_23 = var0_2 = var18_21.method_7677();
                                    var21_22 = var1_4;
                                    v7 = ((HotbarReplenish)var21_22).calcBool_123(var22_23);
                                    if (var4_6 != null) break block50;
                                    if (v7 == 0 && var4_6 == null) break block51;
                                    3657959903681853256L ^ var2_5;
                                    v7 = 27;
                                }
                                var9_15 = new int[v7];
                                var5_11 = -1;
                                2098682185468072185L ^ var2_5;
                                var8_14 = 3 >> 2;
                                v8 = var6_12 = 9;
                                while (true) {
                                    block52: {
                                        block55: {
                                            block56: {
                                                block53: {
                                                    block54: {
                                                        5224121551243978220L ^ var2_5;
                                                        if (v8 > 35) break;
                                                        var25_24 = Globals.Minecraft;
                                                        var28_25 = var25_24.player;
                                                        var31_26 = ((Player)var28_25).inventoryMenu.method_7611(var6_12);
                                                        var35_10 = var10_16 = var31_26.method_7677();
                                                        var34_9 = var0_2;
                                                        v9 = (int)ItemStack.method_31577((ItemStack)var34_9, (ItemStack)var35_10);
                                                        if (var4_6 != null) break block42;
                                                        if (var4_6 != null) continue;
                                                        if (v9 == 0) break block52;
                                                        var38_13 = var10_16;
                                                        var11_18 = var38_13.method_7947();
                                                        2098682185468072185L ^ var2_5;
                                                        var9_15[var6_12 - 9] = var11_18;
                                                        v10 = var5_11;
                                                        v11 = -1;
                                                        if (var4_6 != null) break block53;
                                                        if (v10 == v11) break block54;
                                                        v12 = var11_18;
                                                        v13 = var9_15[var5_11];
                                                        if (var4_6 != null) break block55;
                                                        if (v12 >= v13) break block56;
                                                    }
                                                    v10 = var6_12;
                                                    2098682185468072185L ^ var2_5;
                                                    v11 = 9;
                                                }
                                                var5_11 = v10 - v11;
                                            }
                                            v13 = 1;
                                            v12 = 1;
                                        }
                                        var8_14 = v12;
                                    }
                                    v8 = ++var6_12;
                                }
                                v9 = var8_14;
                            }
                            if (var4_6 != null) break block57;
                            if (v9 == 0 && var4_6 == null) break block51;
                            var41_27 = var0_2;
                            var44_28 = var0_2;
                            var6_12 = var41_27.method_7914() - var44_28.method_7947();
                            v9 = var9_15[var5_11];
                        }
                        v14 = var6_12;
                        if (var4_6 == null) {
                            if (v9 > v14) {
                                v9 = 5 >> 2;
                            } else {
                                v9 = 0;
                                v14 = 1;
                            }
                        }
                        var10_17 = v9;
                        var11_18 = var7_8;
                        var0_3 = var5_11;
                        v15 = var1_4;
                        v15.weakHashMap.put(var7_8, System.currentTimeMillis());
                        v15.queue.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onUpdate$2(int ), ()V)((int)var0_3));
                        var1_4.queue.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onUpdate$3(int ), ()V)((int)var11_18));
                        v16 = var10_17;
                        if (var4_6 == null) {
                            if (v16 != 0) {
                                var1_4.queue.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onUpdate$4(int ), ()V)((int)var0_3));
                            }
                            v16 = var6_12 = var6_12 - var9_15[var5_11];
                            var9_15[var5_11] = 3 & 4;
                        }
                        if (var4_6 == null) {
                            if (v16 <= 0) {
                                return;
                            }
                            var0_3 = -1;
                            v16 = 2 & 5;
                        }
                        v17 = var5_11 = v16;
                        while (v17 < var9_15.length) {
                            v17 = var9_15[var5_11];
                            if (var4_6 != null) continue;
                            v18 = var6_12;
                            if (var4_6 != null) break block43;
                            if (v17 >= v18) {
                                var0_3 = var5_11;
                                v19 = var8_14;
                                v20 = var6_12;
                                if (var4_6 == null) {
                                    if (v19 > v20) {
                                        v19 = 4 ^ 5;
                                    } else {
                                        v19 = 0;
                                        v20 = 1;
                                    }
                                }
                                var10_17 = v19;
                                v21 = var0_3;
                                break block44;
                            }
                            v17 = ++var5_11;
                        }
                        v21 = var0_3;
                    }
                    v18 = -1;
                }
                if (var4_6 == null) {
                    if (v21 == v18) break;
                    v21 = var0_3;
                    2098682185468072185L ^ var2_5;
                    v18 = 9;
                }
                var5_11 = v21 + v18;
                var1_4.queue.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onUpdate$5(int ), ()V)((int)var5_11));
                var1_4.queue.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onUpdate$6(int ), ()V)((int)var11_18));
                v22 = var10_17;
                if (var4_6 == null) {
                    if (v22 == 0) break;
                    v22 = (int)var1_4.queue.add((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$onUpdate$7(int ), ()V)((int)var5_11));
                }
                return;
            }
            v5 = ++var7_8;
        }
    }

    private static /* synthetic */ void lambda$onUpdate$5(int n) {
        long l = longValue ^ 0x3D91AD86267EL;
        InventoryUtils.clickSlot(n, (2 & 5) != 0);
    }

    private static /* synthetic */ void lambda$onUpdate$2(int n) {
        long l = longValue ^ 0x254196173244L;
        long cfr_ignored_0 = 0x1D206294E4C990BEL ^ l;
        InventoryUtils.clickSlot(n + 9, (2 & 5) != 0);
    }

    private static /* synthetic */ void lambda$onUpdate$7(int n) {
        long l = longValue ^ 0x46635789CF54L;
        InventoryUtils.clickSlot(n, 5 >> 3);
    }

    private static /* synthetic */ void lambda$onUpdate$4(int n) {
        long l = longValue ^ 0x7AF621C9E4B7L;
        long cfr_ignored_0 = 0x3624FCCA6881BA45L ^ l;
        InventoryUtils.clickSlot(n + 9, (3 ^ 3) != 0);
    }

    private static /* synthetic */ void lambda$onUpdate$3(int n) {
        long l = longValue ^ 0x133B6B6AD319L;
        InventoryUtils.clickSlot(n, (2 & 5) != 0);
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x1A250EA8CB88L;
        return String.valueOf(this.numberSetting_1.getValue());
    }

    private static /* synthetic */ void lambda$onUpdate$6(int n) {
        long l = longValue ^ 0x6576209E1E0AL;
        InventoryUtils.clickSlot(n, 5 >> 3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_123(ItemStack object) {
        int n;
        int[] nArray;
        block12: {
            int n2;
            block13: {
                Item class_17922;
                HotbarReplenish hotbarReplenish;
                block10: {
                    block11: {
                        long l = longValue ^ 0x39AFBBB1AC34L;
                        nArray = AutoTotem.getIntArray_18();
                        HotbarReplenish hotbarReplenish2 = hotbarReplenish3;
                        HotbarReplenish hotbarReplenish3 = object;
                        hotbarReplenish = hotbarReplenish2;
                        HotbarReplenish hotbarReplenish4 = hotbarReplenish3;
                        boolean bl = ((ItemStack)hotbarReplenish4).method_7960();
                        if (nArray != null) return bl;
                        if (bl) return false;
                        HotbarReplenish hotbarReplenish5 = hotbarReplenish3;
                        if (nArray == null) {
                            HotbarReplenish hotbarReplenish6 = hotbarReplenish5;
                            if (((ItemStack)hotbarReplenish6).method_7947() > (Integer)hotbarReplenish.numberSetting.getValue()) {
                                return false;
                            }
                            hotbarReplenish5 = hotbarReplenish3;
                        }
                        HotbarReplenish hotbarReplenish7 = hotbarReplenish5;
                        class_17922 = ((ItemStack)hotbarReplenish7).method_7909();
                        n2 = 4 ^ 5;
                        HotbarReplenish hotbarReplenish8 = hotbarReplenish5;
                        n = ((ItemStack)hotbarReplenish8).method_7914();
                        if (nArray == null) {
                            if (n < (Integer)hotbarReplenish.numberSetting.getValue()) {
                                HotbarReplenish hotbarReplenish9 = hotbarReplenish3;
                                int n3 = ((ItemStack)hotbarReplenish9).method_7947();
                                HotbarReplenish hotbarReplenish10 = hotbarReplenish3;
                                int n4 = ((ItemStack)hotbarReplenish10).method_7914();
                                if (nArray == null) {
                                    if (n3 < n4) {
                                        n3 = 4 ^ 5;
                                    } else {
                                        n3 = 0;
                                        n4 = 1;
                                    }
                                }
                                n2 = n3;
                            }
                            n = ((Mode9)((Object)hotbarReplenish.enumSetting.getValue())).equals((Object)Mode9.WHITELIST) ? 1 : 0;
                        }
                        if (nArray != null) break block10;
                        if (n == 0) break block11;
                        n = hotbarReplenish.listSetting.contains(class_17922) ? 1 : 0;
                        if (nArray != null) break block12;
                        if (n != 0) break block13;
                    }
                    n = ((Mode9)((Object)hotbarReplenish.enumSetting.getValue())).equals((Object)Mode9.BLACKLIST) ? 1 : 0;
                }
                if (nArray != null) return n != 0;
                if (n == 0) return 0 != 0;
                n = hotbarReplenish.listSetting_1.contains(class_17922) ? 1 : 0;
                if (nArray != null) return n != 0;
                if (n != 0) return 0 != 0;
            }
            n = n2;
        }
        if (nArray != null) return n != 0;
        if (n == 0) return 0 != 0;
        return (3 & 5) != 0;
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
                            HotbarReplenish.longValue = VectorUtil.calcUtil3_2(5603144112750325402L, 4189191846724200584L, MethodHandles.lookup().lookupClass()).calcLong_10(184854565147414L);
                            HotbarReplenish.listOfObject = new Object[141];
                            HotbarReplenish.listOfString_2 = new String[141];
                            HotbarReplenish.doVoid_895();
                            HotbarReplenish.map = new HashMap<K, V>(13);
                            var16 = HotbarReplenish.longValue ^ 75641053433793L;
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
                            var25_3 = new String[14];
                            var23_4 = 0;
                            var22_5 = "\u00934\u0088\u0092\u00cbA5\u00c5F\u00e3\u00ea(\u00c7\u00d0!\u00d0\u0018\u0006-\u00c6\u00eb\u00a7\u00c2\u009e\u00fd\u00e4e\u0011yS~\u00e6\u001e\u008e 1\u00e2\u0088\b\u00b5\u009c \u00a7|\u00ef\u00ef\u00b3\u00c3_ \u00b8\u00d3Ts\u00bd\u009cN\u00e1`r>\u000f\u00ad`x\fb\u00e1NO\u00ca\u00e9\u0091\u00ca\u0018\u00e5G\u008f\u00b05\u0084]\u00a5D\u0006\u00f0\u0010\u0097\u00eb\u0084\u008f\u00f65\u00db\u0010\u0089\u0018\u00bbE\u0018~\u009a\u0087\u0095U\u000f\u00ab\u009c\u00ad\u00e9<\u0081\u009e\u00f3\u00d8=\u008b\u00ae\u00fb\u00d0\u001anC\u0081\u0010LQ\u000b\u00b1X\u00c3\u009dk~\u0098\u00f8\u00b2\t\u00a9\u00f5u EEr\u00d9+\u00da\u0098\u00d7{O\u00e5\\\u0091\u009f\u00a8>zk<wdH&\u008ce\u008ax.\u007f>\u00e7\u00d6P\u00e8\u008c\u00df\u0087\u00c2-\u00b1\u00ca8\u00e9i\u00ed\u00a3\u00dd>\u00d8R2\u009f\u00a454\u00bc\u00142\u0011D\u00dc\u00b6^\u00bd\u00ba\u00c7A\u00dc\u00e8 5\u0012\u00a0:\u00dcY\u00d5\u007f\u001aE{\u0007\u00cf0x\u00b8\u00d5\u00f5\u0013\u00aaE~}r#\u00a3\u0096\u0016\u001e~\u00b6\"\u00e9\u00cc\u0089\u00bc\u00b2\u00ea\u0004 \u00aa\u00fa\u009c\u0010\u0089N\u00d1^G\u00fa\u0081\u00d5\u00b1t\u0086G\u00f3\u00e6\u0089n\u0010\u0081Z\u009d,\u00d0\u00aa.\u00ceKM\u000b1\u0012\u00c0J\u001d \u00ea(\u0094\u00acE\u00db{s\u00ba\u00fa\u00f0\u00b9\u0093\u00c0\u00e4\u00af\u00f3?\u00ef\u0083P?V\u00c86\u00ee\u00ac\u00b14\u00ae\u00e3u \u00c0n\u00f35\u00e0\u0086\u00a2=\u001a1)|Wc\u00d1\u0089]\u00a8\u00eb\u00c06\u00f0\u00d7\u00dc\u0011\u00a5\bG\u00bak0\u00a7";
                            var24_6 = "\u00934\u0088\u0092\u00cbA5\u00c5F\u00e3\u00ea(\u00c7\u00d0!\u00d0\u0018\u0006-\u00c6\u00eb\u00a7\u00c2\u009e\u00fd\u00e4e\u0011yS~\u00e6\u001e\u008e 1\u00e2\u0088\b\u00b5\u009c \u00a7|\u00ef\u00ef\u00b3\u00c3_ \u00b8\u00d3Ts\u00bd\u009cN\u00e1`r>\u000f\u00ad`x\fb\u00e1NO\u00ca\u00e9\u0091\u00ca\u0018\u00e5G\u008f\u00b05\u0084]\u00a5D\u0006\u00f0\u0010\u0097\u00eb\u0084\u008f\u00f65\u00db\u0010\u0089\u0018\u00bbE\u0018~\u009a\u0087\u0095U\u000f\u00ab\u009c\u00ad\u00e9<\u0081\u009e\u00f3\u00d8=\u008b\u00ae\u00fb\u00d0\u001anC\u0081\u0010LQ\u000b\u00b1X\u00c3\u009dk~\u0098\u00f8\u00b2\t\u00a9\u00f5u EEr\u00d9+\u00da\u0098\u00d7{O\u00e5\\\u0091\u009f\u00a8>zk<wdH&\u008ce\u008ax.\u007f>\u00e7\u00d6P\u00e8\u008c\u00df\u0087\u00c2-\u00b1\u00ca8\u00e9i\u00ed\u00a3\u00dd>\u00d8R2\u009f\u00a454\u00bc\u00142\u0011D\u00dc\u00b6^\u00bd\u00ba\u00c7A\u00dc\u00e8 5\u0012\u00a0:\u00dcY\u00d5\u007f\u001aE{\u0007\u00cf0x\u00b8\u00d5\u00f5\u0013\u00aaE~}r#\u00a3\u0096\u0016\u001e~\u00b6\"\u00e9\u00cc\u0089\u00bc\u00b2\u00ea\u0004 \u00aa\u00fa\u009c\u0010\u0089N\u00d1^G\u00fa\u0081\u00d5\u00b1t\u0086G\u00f3\u00e6\u0089n\u0010\u0081Z\u009d,\u00d0\u00aa.\u00ceKM\u000b1\u0012\u00c0J\u001d \u00ea(\u0094\u00acE\u00db{s\u00ba\u00fa\u00f0\u00b9\u0093\u00c0\u00e4\u00af\u00f3?\u00ef\u0083P?V\u00c86\u00ee\u00ac\u00b14\u00ae\u00e3u \u00c0n\u00f35\u00e0\u0086\u00a2=\u001a1)|Wc\u00d1\u0089]\u00a8\u00eb\u00c06\u00f0\u00d7\u00dc\u0011\u00a5\bG\u00bak0\u00a7".length();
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
                                var25_3[var23_4++] = HotbarReplenish.calcString_885(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "4p\u00d9\u00a2+\u00ff4\u0089\u00b2\u000f\u0017w\u0007~\u00cb\u00f85\u009e\u00df\u00d1\u00fd\u00e8\u0096\u00d0\u0018U\u00d9\u00fa\u0016yX\u00bc\u008a\u00a6p\u00a0\u0002B\u00a1\u0005\u00d0.O\u00d7_\u0006\u000e\u00fe@";
                                var24_6 = "4p\u00d9\u00a2+\u00ff4\u0089\u00b2\u000f\u0017w\u0007~\u00cb\u00f85\u009e\u00df\u00d1\u00fd\u00e8\u0096\u00d0\u0018U\u00d9\u00fa\u0016yX\u00bc\u008a\u00a6p\u00a0\u0002B\u00a1\u0005\u00d0.O\u00d7_\u0006\u000e\u00fe@".length();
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
                                var25_3[var23_4++] = HotbarReplenish.calcString_885(var26_9).intern();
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
                    HotbarReplenish.listOfString = var25_3;
                    HotbarReplenish.listOfString_1 = new String[14];
                    HotbarReplenish.map_1 = new HashMap<K, V>(13);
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
                    var11_12 = new long[16];
                    var8_13 = 0;
                    var9_14 = ",\u00b4\u00fd\u00c6\u00feL\u00f5\u008d\u00b1\u008ct\u00c4u\u00af \u0017\u00ea\u00d9\u00a1,\u0016\u00d1/\u00fau\u00d7\u00bc\u0007\u00ef\u00d1\u0015\u00cfg\u00f7\u00bd\u0019\u00ba\u008f\u00c6\u0099%\u00ba\u00e5 kJ\u00f7\f\u00bc\u00c5f\u0093U\u000e\u0086r\u0013\u00be\u0094\u0012\u00d0\u00d0G\u00b3\u00a1\u00ae\u00ad\u00c9\u0017O\u00ac\u00c2&R\u00cd)\u00a6\u00f5I(w\u0095\u00c7\u000f\\\u00d7\u00d76\u0099\u0011/'\u0012\u00c9\u008dO~&9\u0092\u008c\r\u008a\u00d8G\u000e\u00c1\u0098+\u00cd\u008a\u00e7";
                    var10_15 = ",\u00b4\u00fd\u00c6\u00feL\u00f5\u008d\u00b1\u008ct\u00c4u\u00af \u0017\u00ea\u00d9\u00a1,\u0016\u00d1/\u00fau\u00d7\u00bc\u0007\u00ef\u00d1\u0015\u00cfg\u00f7\u00bd\u0019\u00ba\u008f\u00c6\u0099%\u00ba\u00e5 kJ\u00f7\f\u00bc\u00c5f\u0093U\u000e\u0086r\u0013\u00be\u0094\u0012\u00d0\u00d0G\u00b3\u00a1\u00ae\u00ad\u00c9\u0017O\u00ac\u00c2&R\u00cd)\u00a6\u00f5I(w\u0095\u00c7\u000f\\\u00d7\u00d76\u0099\u0011/'\u0012\u00c9\u008dO~&9\u0092\u008c\r\u008a\u00d8G\u000e\u00c1\u0098+\u00cd\u008a\u00e7".length();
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
                        var9_14 = "\u00a2\u00c0\u00ba\u008a\u0096\\)\u00b7\u00a3^\u00c0\u0084\u0092\u00c5k\u007f";
                        var10_15 = "\u00a2\u00c0\u00ba\u008a\u0096\\)\u00b7\u00a3^\u00c0\u0084\u0092\u00c5k\u007f".length();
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
            HotbarReplenish.listOfLong = var11_12;
            HotbarReplenish.listOfInteger = new Integer[16];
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
        var2_22 = 1641084040245592140L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        HotbarReplenish.longValue_1 = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[2] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        HotbarReplenish.listOfString[9] = "\u00ebN\u00cc\u009bpc\u00f8\u0084";
        HotbarReplenish.listOfString_2[1] = "java/lang/Integer";
        HotbarReplenish.listOfString_2[2] = "java/lang/Boolean";
        HotbarReplenish.listOfString_2[3] = "java/lang/Void";
        HotbarReplenish.listOfString_2[25] = "java/lang/Long";
    }

    private static IdentifierException calcclass_151_419(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_885(byte[] byArray) {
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

    private static String calcString_886(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x26D6;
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
            HotbarReplenish.listOfString_1[n2] = HotbarReplenish.calcString_885(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1109(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HotbarReplenish.calcString_886(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1263(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1101(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5156;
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
            HotbarReplenish.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1102(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = HotbarReplenish.calcInt_1101(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1264(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1103(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 12;
            case 2 -> 56;
            case 3 -> 33;
            case 4 -> 63;
            case 5 -> 11;
            case 6 -> 58;
            case 7 -> 38;
            case 8 -> 36;
            case 9 -> 17;
            case 10 -> 49;
            case 11 -> 16;
            case 12 -> 45;
            case 13 -> 6;
            case 14 -> 44;
            case 15 -> 51;
            case 16 -> 40;
            case 17 -> 42;
            case 18 -> 22;
            case 19 -> 3;
            case 20 -> 18;
            case 21 -> 23;
            case 22 -> 62;
            case 23 -> 8;
            case 24 -> 10;
            case 25 -> 55;
            case 26 -> 15;
            case 27 -> 19;
            case 28 -> 53;
            case 29 -> 20;
            case 30 -> 5;
            case 31 -> 34;
            case 32 -> 2;
            case 33 -> 61;
            case 34 -> 32;
            case 35 -> 29;
            case 36 -> 4;
            case 37 -> 59;
            case 38 -> 30;
            case 39 -> 7;
            case 40 -> 60;
            case 41 -> 48;
            case 42 -> 52;
            case 43 -> 46;
            case 44 -> 54;
            case 45 -> 24;
            case 46 -> 21;
            case 47 -> 50;
            case 48 -> 25;
            case 49 -> 43;
            case 50 -> 31;
            case 51 -> 26;
            case 52 -> 1;
            case 53 -> 57;
            case 54 -> 14;
            case 55 -> 27;
            case 56 -> 35;
            case 57 -> 9;
            case 58 -> 47;
            case 59 -> 41;
            case 60 -> 28;
            case 61 -> 0;
            case 62 -> 37;
            default -> 13;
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
        HotbarReplenish.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_895() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "bOUJ\u0010J~UW\u0016\n^nV\u001c\u0007\u000eVhSFJ\u0003Od\u0013G\u0010\u000bS~\u0013{\n\u0014ZcI]\u0016\u001bjyT^\u0017";
        objectArray[1] = Integer.TYPE;
        HotbarReplenish.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = Boolean.TYPE;
        HotbarReplenish.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = Void.TYPE;
        HotbarReplenish.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "\u0005Sh$7}\u0019Ijx-i\tJ!i*z\u000f\u000f|o1|\u0003Oh$\u0016m\u001eUfd\"";
        objectArray[5] = "Or34w2D}\"{\u0016<Ov&!";
        objectArray[6] = "&8:SX\n:\"8\u000fB\u001e*!s\u001eF\u0016,$)SC\u00129&s\u0432";
        objectArray[7] = "N4\u000bC\rQR.\t\u001f\u0017EB-B\u000e\u0010VDh\u001f\b\u000bPH(\u000bC:JT+?\b\u000bPH(\u000b";
        objectArray[8] = "HU\"\u0013B}TO OXiDLk^\\aBI1\u0013YeWKk\u00c8";
        objectArray[9] = ")c\u001a\n\u0017[5y\u0018V\rO%zSG\n\\#?\u000eA\u0011Z/\u007f\u001a\n'A)}\u0018E\u000b}#e\tM\u000bI";
        objectArray[10] = "o\u001a\u0000;,\u0004q\u0012\u001atS\u0004`\u000e\u0013";
        objectArray[11] = "X}QW\u001bXSr@\u0018|ZFy@SG";
        objectArray[12] = "\u0013>~`9\u0005\u0013>i<5\n\tui\"5\u001f\u000e\u0004;ymU";
        objectArray[13] = "Qb\u001e\u0019;_Qb\tE7PK)\t[7ELXY\u0006f";
        objectArray[14] = "Om\u001bb\u001c\u0007Om\f>\u0010\bU&\f \u0010\u001dRWXxG";
        objectArray[15] = "~'d\u0011\r5~'sM\u0001:dlsS\u0001/c\u001d!\bRo";
        objectArray[16] = "|{s\u0012*o|{dN&`f0dP&uaA6\u000bt3";
        objectArray[17] = "1K}\u001b\u0005w-Q\u007fG\u001fc=R4V\u0018p;\u0017iP\u0003v7W}\u001b9w3[\u007fG$g*Ms[\u0010";
        objectArray[18] = "%utc\u0010'.ze,|$ xgcP";
        objectArray[19] = "c\u0001\u00143S1\u007f\u001b\u0016oI%o\u0018]~M-i\u001d\u00073H)|\u001f]\u01b0";
        objectArray[20] = "'>";
        objectArray[21] = ".VR\rq1.VEQ}>4\u001dEO}+3l\u0012\u0010+";
        objectArray[22] = "-(iGZS3 s\b#C&\"WG\u0007N\n(o";
        objectArray[23] = "L?5\u0010!/P%7L;;@&|]<(Fc'J:6Pc\u0006W>?Q";
        objectArray[24] = "4J\u0001y\\\u001f?E\u00106!\n-_\u0012u";
        objectArray[25] = Long.TYPE;
        HotbarReplenish.listOfString_2[25] = "java/lang/Long";
        objectArray[26] = "Kwf?\u000b^Kwqc\u0007QQ<q}\u0007DVM#$W";
        objectArray[27] = "3-o\u0015q\u0019/7mIk\r?4&Xo\u000591|\u0015b\u001c5q}Oj\u0000/qXWb\u00159-]Oj\u0000/";
        objectArray[28] = "r\np$FMn\u0010rx\\Y~\u00139iXQx\u0016c$UHtVb~]TnVxh^]~\fd$dT|\u0001rx}Vm\rc";
        objectArray[29] = "\u0011X\u0000\u007f`A\u001aW\u00110\u001cX\u0015W\u0017|\"H";
        objectArray[30] = "t\u0002\u001bZdE\u007f\r\n\u0015\u0006Fp\u0004";
        objectArray[31] = "Fj{BL\u000bZpy\u001eV\u001fJs2\u000fR\u0017LvhB_\u000e@6[\u0000Q\u001cHto";
        objectArray[32] = "W>C\u0011\u000b\u000fW>TM\u0007\u0000MuTS\u0007\u0015J\u0004\u0005\tSU";
        objectArray[33] = "N5k\u0016 \tR/iJ:\u001dB,\"[>\u0015D)x\u00163\fHiiN7\u0012U4\"V7\bV(~S|9W\"bL\u0002\u001dB,iL";
        objectArray[34] = "`5U\b\u0017^`5BT\u001bQz~BJ\u001bD}\u000f\u0013\u0013C\u0001";
        objectArray[35] = "lRj\bc)pHhTy=`K#E~.f\u000ehPt2w\u000ey_a9-e{C\u007f(@AcEt0oAoJt";
        objectArray[36] = "H\rB\u0003t\u0013T\u0017@_n\u0007D\u0014\u000bNj\u000fB\u0011Q\u0003g\u0016NQCHg\u0012R\r@\u0003k\tC\nIH(+H\u001bPAc%F\u000b@Ji\u0014^";
        objectArray[37] = "9>\u0016$i8%$\u0014xs,5'_iw$3\"\u0005$r & _\u00f1";
        objectArray[38] = "jlo~+\u001dvvm\"1\tfu&35\u0001`p|~0\u0005ur&\u020c";
        objectArray[39] = "R?\b ~pL7\u0012o\u0019q],\u001f5?w";
        objectArray[40] = ".\u0005V\fi^2\u001fTPsJ\"\u001c\u001fAwB$\u0019E\f\u0444";
        objectArray[41] = "\u0019p\u0013\n0:\u0005j\u0011V*.\u0015iZG-=\u0013,\u0007A6;\u001fl\u0013\n\u000e&\u0005v'A6;\u001fl\u0013";
        objectArray[42] = "9Jt2fZ%Pvn|N5S=\u007fxF3Vg2u_?\u0016pszI?_=Vg@8{|rrF1Ma}`F9V";
        objectArray[43] = "1d\u000e\r\u0001N-~\fQ\u001bZ=}G@\u001cI;8\u001aF\u0001R?z\u0000Y\u0016\u0015\u0017E\fQ\u001aZ2\u007f\u0013B\u0011W;";
        objectArray[44] = "\u0011&v%wZ\r<tymN\u001d??hiF\u001b:e%lB\u000e8?\u0195";
        objectArray[45] = "b\\Q7_\u001db\\FkS\u0012x\u0017FuS\u0007\u007ff\u0014.\u000bF";
        objectArray[46] = "urm)U\u0013kzwf7\u000flg";
        objectArray[47] = "m\u000b+P\u0005rm\u000b<\f\t}w@<\u0012\thp1nFX)";
        objectArray[48] = "}5~DvCa/|\u0018lWq,7\th_w)mDeF{i\u007f\u000feBg5|DiYv2u\u000f*{}#l\u0006a";
        objectArray[49] = "A=Zv4/h\u0004Fl6sr\u0010Vo}bu\u0003P* dn\u0005\\j4/I\u0014Ap:o}J";
        objectArray[50] = "|c\u0002Ty\f|c\u0015\bu\u0003f(\u0015\u0016u\u0016aYDH ]";
        objectArray[51] = "A\u0011CxFG]\u000bA$\\SM\b\n5[@KMM8@W\\\u0005E5QA\u0000*v3RW\\\u0006J5QSL\u000fA";
        objectArray[52] = "#>6\u0017X\t#>!KT\u00069u!UT\u0013>\u0004p\u000b\u0001V";
        objectArray[53] = "r\u000b0v\u001a$n\u00112*\u00000~\u0012y;\u00048x\u0017#v\u0001<m\u0015y*\r?y\u001c%v\u0205";
        objectArray[54] = "J|G\u001b\u0010WAsVTmORt_\u001d";
        objectArray[55] = "UvhT!@Ilj\b;TYo!\u0019?\\_j{T2ES*l\u0015=SSc!9<[\\mh\u000f!TNm`\u0014";
        objectArray[56] = "\u0018\u00151\t]#\u001dZ\u0001\u0001\u001f/";
        objectArray[57] = "\u001fDR\u0003$c\u0003^P_>w\u0013]\u001bN:\u007f\u0015XA\u0003?{\u0000Z\u001b\u02ad";
        objectArray[58] = "g\u000b\fDb\n{\u0011\u000e\u0018x\u001ek\u0012E\t|\u0016m\u0017\u001fDq\u000faW\u001e\u0003>:d\u001c\u0006\u000f~\u000bJ\u0018\u0018\u000f";
        objectArray[59] = "4\u001fiE@\u001e*\u0017s\n\b\u001e0\u001dkM\u0001\u0005p<pK\u0002\u000e?\u0010LQ\u001e\u001b2\u0017zV";
        objectArray[60] = "wxL}PQsqQi;Nt|10\u0003C dKk\n^\"\u0000\r4Y\u0018}zV=D\u001a\u0019";
        objectArray[61] = "\u0012ZW\"\u0007n\u0011T\u0015?y\u007fDB\u001a*>o-\u001f[,\u0018|\u001dJ]%\u001a\u0001\u0012ZW\"\u0007n\u0011T\u0015?y";
        objectArray[62] = "\u0016q0\u0011t?\u000f&\"Q\u001b\n)\u0005\u0006 GA\u0016q0\u0011t?\u000f&\"Q";
        objectArray[63] = "s=\u0017\u0010z\u0010q$\u0006\bC\u020b\u000b>\u0004R$[a9\u001f\u001e{+";
        objectArray[64] = "I\u001f\\=\u001c^N_B-r\b\u001e\u001ex+\u0016\u001a\u001eb\u001az\u0010^\u0017\u0018As\r\\s";
        objectArray[65] = "\r6d\u0005\u00143\u0019mr],6\t/y\u0007@\u0004[m Y,jX8x\u001d\u001c?^1z`Fn\\\"v]R/\\i\u0019";
        objectArray[66] = "V`f\u0014\u0010GU,a\u001a)\u04dbjc<WGW\u000foh\u0002I";
        objectArray[67] = "M\u0007K\u0010gGN\u0016A@\u001c\u0011E\u000bv\u0017w\u001dE\u000b.\u0018\u007f\u0017BJP\u0000q\u001fHw";
        objectArray[68] = "NM\u00115 MQL\u00069E\u000f_D\u0004K8ICPSu\u007fLKPhq&\bSL\u0005*(\u0019\u0002-";
        objectArray[69] = "q\u0018\u000fGgo$\tLV\u0006:}\r\u0011Go6D\u0003\u0011WkP#\b\u0010G>(\u007f\u0005\u0019E\u0006";
        objectArray[70] = "[OS;\u0017\u001d\u001f[R,*\u0018XKD4V\u001e^&D?\u0016\u0002\u001d\u001dC`\u0014G$";
        objectArray[71] = "\u0019Y[\u007f\\\u0004\u001f\u0003\u00066<\u0014\u0007Q_+kJX\u0007\u0007GB\u001e\f_P#X\u001bW\u0003";
        objectArray[72] = "2\u000409z\u000e4X\u000f-'\r?ZT\"$\u0010T\u00003-\"\u0011dU5$ lm[j+{\u00141Vc)CV7Dn'.\r9U?F";
        objectArray[73] = "D\u0012j\n\u00030PSjAlhCS2\u001c\u0000Z\u0011\u0011mDl=I\u00100\u0019]7TC9{";
        objectArray[74] = "VRT-\u0001EHTUis\u01bb:Y\u001c+B\u0011UH@,\u0016!";
        objectArray[75] = "r\u001e\u0006< %v\u0010E`Gfx\u000fwd!vx\u0017X`+\u001d,\u0011Y`\u007fep\u001cPbG'v\u000e]l*|x\u001f\f\r";
        objectArray[76] = "L\u0013Uv\u0014\u001cO_Rx-\u030fpVD>S\u0011M\u0014LcO";
        objectArray[77] = "\u001e::U5S\\2gIY\u0005\u0002.|B8\b\u001eH<\u0013;W\u00012g\u001a&UeqbN4V\u001d-oG6n";
        objectArray[78] = "\u0004)^N|:\u0000 CZ\u00172\u0017-#\u0003/(S5YX&5QQ\u001f\u0007us\u000e+D\u000ehqjm\u001b]..\u00106\u0012@,J";
        objectArray[79] = "i\u0001\f9\u001ehv\u0004\u0002i|du\u001b\u00025\u0010V(\\Rc|\u007f|\r\u00019\u0018eyV]R";
        objectArray[80] = "$f9'qg<4';\u0013d'm,\u001czd=fC\"m=~3z{tz<\u000b";
        objectArray[81] = "5!8\u0019e+5|x\u00043E\u0229\u00189@j;=#i\u001fp;e\u00189@j;=#i\u001fp;e\u0018";
        objectArray[82] = "\u0011QF%\nd\u0016_L3feU,C \u001au.XD=\u000b<V\u0004I4\t\u0004";
        objectArray[83] = "S\u0017\u000b\u001bRp\fJ\u0012\u0000kh]E\r\u001f3}GU\u0003\bk-\u0000E\u000f\u0019[x\u0006L\rdRvYCV\u001c\u000e{PAn";
        objectArray[84] = "SqgmZ\u0007P=`cc\u046co$9d\t\u0002\u001f>{m\u001c";
        objectArray[85] = "DS\n44u\u0011BI%U4FE\r4\u0012$/\u0018\u0012<8rWD\u001f5:JDS\n44u\u0011BI%U";
        objectArray[86] = "4\u0016>5Y\r2L)hH|`\\-)D\u0007\r\u0015.7UDuI#>W|";
        objectArray[87] = "8\u0011,\u0000~c;]+\u000eG\u0508\u0004\u0011~\u000fzs{N(\u0003*";
        objectArray[88] = "L\u0017\"^bsJM\u007f\u0017\u0002cR\u001f&\nU=\tB}f|iY\u0011)\u0002fl\u0002M";
        objectArray[89] = "7l\u00019My4 \u00067t\u03f0\u000blS6Iit3\u0005:\u0019";
        objectArray[90] = "JMR*7.MCX<[6\u0012\u0019VWgv\u0017DV-<\u007f\nF2";
        objectArray[91] = ";\u0000'\u0011\no=ZzXj\u007f%\b#E=!\u007f[x)\u0014u.\u0006,M\u000epuZ";
        objectArray[92] = "5\u001ft.\u0017'6Ss .\u025e\tOo!_-yKf<K";
        objectArray[93] = "noHvg[iaB`\u000bR=3(73Yh;Rl:Dj_\u0011inVi'MdgTQ";
        objectArray[94] = "n.x\u0017%\u0019\u007fr#HB\u0018p)@N!\u001fl.-\u0015/\u000e=O";
        objectArray[95] = "\u000e)lhJ\u0012\fiwc%\u03b7um-o\\\u0010\u0018omtW";
        objectArray[96] = "2\u00047C@ii\u0003<\u0001\u0011S'8wE\u001b-:\u0003'\u001a\u0001-b8wE\u001b-:\u0003'\u001a\u0001-b8";
        objectArray[97] = "@J#6(\b\u0002B~*DNVDG)?TQY})8D;\u0001%8xW_X$)8Z;Ckr:Y\u0006\u0001c/&5";
        objectArray[98] = "^:cA\u0019P\u0002qc\u0001\u007f\rU0\u001a\u0016\u0005\fN,<\r\u0016\t}-\"\f\u0003m\u0005)?\u001cG\u0015Y$6\u001e\u007f";
        objectArray[99] = "\\L'\fS9_\u0000 \u0002j\u0152`Lu\u0003W)\u001f\u0013#\u000f\u0007";
        objectArray[100] = "\u001ab\u000b\u0005\u0013)@\u007f\u0001\u000ex*\u0012\u007fZ\u0006\u0014\u0018F:\u0006\\@OF?Q\u0000\u0005\u007f\u00139X\u0002x";
        objectArray[101] = "\u0019*\u0003pQ\u001cIu\u0019p\t'^z\u0001s\r`N\u0013Y6\u0002\u001eDi\u0002?\u001f\u001c *\\h\u001e\u0016\u001bz\u0003r\u001eN ";
        objectArray[102] = "v|M9\u00182u0J7!\u0438J}\u001e+\\?*z\u0010!J";
        objectArray[103] = "\u001d*o\u0004$P\u00177<\rF\u0004@10\u0001*6\u0016tmYya\u001d*o\u0004$P\u00177<\rFQJr2\u0004w[W!;f\u007f\u0003H h\u001e#\u000eA\"P";
        objectArray[104] = "c+\u0014\u0013o\")~\u0015\u0004\u001063y\u0010\u0007Gam.Hkyg8n\b\r}e(,";
        objectArray[105] = "3V\baP\\0\u001a\u000foi\u0123\u000f\u0003Vh\u0003Y\u007f\u0019\u0014a\u0016";
        objectArray[106] = "}b`\u0019eKz=b\\\\\u0016jp b`He98\u0018;Ax;\\";
        objectArray[107] = "i\fZ-I?kLA&&\u02f6\u0012K^?Xk)IG.@R";
        objectArray[108] = "rdT\\p-q(SRI\u027bN!E\u00147 scMI+";
        objectArray[109] = "\u000bb\u0002\u0014\u001d!\bl@\tc/Rbl\u0018\u00073Y\u001e\u000bM\b/I.^K\u0001-4";
        objectArray[110] = "UX4E\u0010'O\u001a-\u0004+\u020a+\u001d-QH>O\u0007(\n\u0014U";
        objectArray[111] = "i\u0000\r|!\u0016fVVl@Wt\u0003\u0006~<@c7\ny<L\u007f\u0003\u001c\u00051G$\u0016\u001ea}B(Sg?#Px\r\nd-A)l";
        objectArray[112] = "lM\u001dr~ao\u0001\u001a|G\u04ecPC\u0019?%baI\u0004l,\u0000i\u0011\u001bm\u007fx5\u001c\u0012oG";
        objectArray[113] = "\\\r+?\u0017\u0014V\u0010x6u@\u0001\u0016t:\u0019rS[(bu\u001cP\u0001u EIV\bw]";
        objectArray[114] = "Zf\u0004K\u0005.]9\u0006\u000e<uI\u007f~]Li =ZUQ-XaW\\S\u0015";
        objectArray[115] = "=\fI[kWwYHL\u0014Cm^MOC\u00143\u000e\u0014#ySi\u000bV[+\u0010qT";
        objectArray[116] = "S:Sv]WU`\u000e?=GM2W\"j\u0019\u0010a\bNCMF<X*YH\u001d`";
        objectArray[117] = "@\u0006\f\nW4\u0011T\u0001P4\u00149,&yp\u001f&9m\u0007W?M\u0006\u0007V\u00052\u0017";
        objectArray[118] = "h\u001eM\u0011H\b7CT\nq\u0016j\\E\u0012qVdZI\u000f\u001c\rjK\u0018n";
        objectArray[119] = "3jn\u00199cqb3\u0005U7$tT[m<q|.\u0000d!s\u0018m\u000503p`1\b91H";
        objectArray[120] = ")\rM7X2#\u0010\u001e>:ft\u0016\u00122VT&[Jd:}}\u0000\u0011>^gx[MU";
        objectArray[121] = "`n\u0005E.|f4X\fNl~f\u0001\u0011\u00192$3\\}0fuh\u000e\u0019*c.4";
        objectArray[122] = "'\u001c:>\u0000u \u0007vap\u0416^]>a@z2Uk#\bu^]d<\u001d'&\u0001i5\u001f\u001f";
        objectArray[123] = "_*\u001d1O5\bp[cN\r\bsO:HZ_*\u001fb\u001c\r\u0017tL5Fd\bqBe";
        objectArray[124] = "k\u0017=yGvoI<;QG=@}HY#?-8<J 3\\>f]}\"-";
        objectArray[125] = "gu>.iJa/cg\tZy}:z^\u0004\"+e\u0016wPrs5rmU)/";
        objectArray[126] = "&_\u0014-C\u0015,BG$!A{DK(Ms)\t\u0012s!\u001d*SJ2\u0011H,ZHO";
        objectArray[127] = "|_@Z6cq\nJPRya\u0015^O4n@\u000eAO\u0017sx\u000bEYRrbR\u001a\u001ak+{\u0015X\"";
        objectArray[128] = "v2+%\u0006.r0;gz&~`%3-w#<q_\u0013-bhy?\u0007vt0";
        objectArray[129] = "DH\u000bmT2@A\u0016y?)MV\nu^$Qs\u001bm?~\u0012ROxE%\u001bOM\u001c\u0006 O]NdZ-F_v";
        objectArray[130] = " W|r\u0001Q#\u001b{|8Y\u001c\b#`H\tf\n#dJ0}U\u007fp\u0001J\u007fU{r8";
        objectArray[131] = "Dd\u0015\fH\u0005\u0018?O\u000e\u001e<\u0223_\f\u001bNZ@;H\u000fOM}";
        objectArray[132] = "{H\u0005nU\u001eqUVg7J&SZk[xt\u001e\u000447\u0016)JW4OJ$CU\f";
        objectArray[133] = "\u0000oT<:|W5\u0012n;DW6\u00067=\u0013\u0000oWojDH1\u000583-W4\u000bh";
        objectArray[134] = "\u00147F&,g\u0017{A(\u0015\u03ba(f\u001c1j?L9A(q";
        objectArray[135] = ";`\u001eYV?j2\u0013\u000358\u007f~\u0016\rNU:;\u001dPQ/a2\u0000R5ldf\u0012QM0io\u0010i";
        objectArray[136] = "aBA\u0012ww=\u0019\u0016\r\u0016\u007fn\u0000g\u000fnm\u007f|D\u0018/ eA\u0018S/`\u0003";
        objectArray[137] = "p\\'gj\u001etU:s\u0001\u0014sA=hln\"\u001c8/e\u0014y\u0015%-\u0001R&Fcr{\t/[a\u0016";
        objectArray[138] = "p3Ti]\f!aY3>9\r\u0011i\u0014z'\u0016\f5d]\u0007}3_5\u000f\n'";
        objectArray[139] = "\u001fTM.N\u001b\u0007\u0006S2,\u0002\u0012]J&k\u0012{YIv\u0012DB\u0000P1P|\u001fTM.N\u001b\u0007\u0006S2,";
        Object[] objectArray2 = objectArray;
        objectArray[140] = "\ng\u001b\u001a7>\u0014k\\\u001eP$\u0005\u0002P\u001d09\u0011x\u001aH1.";
    }

    private static Class calcClass_797(long l, long l2) {
        Class<?> clazz = null;
        int n = HotbarReplenish.calcInt_1103(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HotbarReplenish.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2391(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2392(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2393(long l, long l2) {
        int n = HotbarReplenish.calcInt_1103(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = HotbarReplenish.calcClass_797(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HotbarReplenish.calcClass_797(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HotbarReplenish.calcField_2391(clazz3, string2, clazz2)) != null) {
                    HotbarReplenish.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HotbarReplenish.calcField_2392(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HotbarReplenish.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HotbarReplenish.calcClass_797(407732238845715L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2391(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2392(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2393(long l, long l2) {
        int n = HotbarReplenish.calcInt_1103(l, l2);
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
                clazz3 = HotbarReplenish.calcClass_797(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HotbarReplenish.calcClass_797(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HotbarReplenish.calcMethod_2391(clazz, string, clazz2, n2, classArray2)) != null) {
                        HotbarReplenish.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HotbarReplenish.calcClass_797(407732238845715L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HotbarReplenish.calcMethod_2392(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HotbarReplenish.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HotbarReplenish.calcClass_797(407732238845715L, 0L);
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

    private static MethodHandle calcMethodHandle_797(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'y' || c == '\u00eb' || c == '\u00cc' || c == '\u00e4') {
                field = HotbarReplenish.calcField_2393(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00eb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HotbarReplenish.calcMethod_2393(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1110(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HotbarReplenish.calcMethodHandle_797(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1265(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HotbarReplenish.class, "calcObject_1109", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HotbarReplenish.class, "calcInt_1102", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(HotbarReplenish.class, "calcObject_1110", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

