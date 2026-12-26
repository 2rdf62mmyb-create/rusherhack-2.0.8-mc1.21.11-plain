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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.core.BlockPos;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.LevelReader;
import net.minecraft.resources.ResourceKey;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponents;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.GameProfileUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.AUTOMACROMode;
import org.rusherhack.client.impl.AutoArmor;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.StringBufferUtil21;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoEXP
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Integer> numberSetting;
    private final BooleanSetting booleanSetting_1;
    private boolean boolValue;
    private int intValue;
    private final Map<EquipmentSlot, ItemStack> map;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final EnumSetting<AUTOMACROMode> enumSetting;
    private final BooleanSetting booleanSetting_5;
    private final Queue<Runnable> queue;
    private final NumberSetting<Float> numberSetting_1;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    public static AutoEXP autoEXP;
    private final BooleanSetting booleanSetting_8;
    public boolean boolValue_1;
    private final NumberSetting<Integer> numberSetting_2;
    private final BooleanSetting booleanSetting_9;
    private final Timer timer;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map_1;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private static /* synthetic */ boolean lambda$reequipArmor$8(ItemStack class_17992, ItemStack class_17993) {
        long l = longValue ^ 0x43D7AE83383L;
        ItemStack class_17994 = class_17992;
        class_17992 = class_17993;
        ItemStack class_17995 = class_17993 = class_17994;
        ItemStack class_17996 = class_17992;
        return ItemStack.method_7973((ItemStack)class_17996, (ItemStack)class_17995);
    }

    private void setString(String object) {
        block0: {
            long l = longValue ^ 0x28C03378CF2L;
            AutoEXP autoEXP = object2;
            Object object2 = object;
            object = autoEXP;
            if (!((Boolean)((AutoEXP)object).booleanSetting_3.getValue()).booleanValue()) break block0;
            ChatUtils.print((String)object2);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doVoid_486() {
        block14: {
            block15: {
                var1_2 = AutoEXP.longValue ^ 107683389664967L;
                v0 = var5_3 = this;
                v0.boolValue_1 = v0.boolValue = 5 >> 3;
                var3_4 = AutoTotem.getIntArray_18();
                var7_5 = Globals.Minecraft;
                v1 /* !! */  = var7_5.player;
                if (var3_4 == null) {
                    if (v1 /* !! */  == null) {
                        var5_3.queue.clear();
                        return;
                    }
                    v1 /* !! */  = var5_3.booleanSetting_7.getValue();
                }
                v2 = ((Boolean)v1 /* !! */ ).booleanValue();
                if (var3_4 != null) break block14;
                if (v2 == 0) break block15;
                v2 = var5_3.intValue;
                if (var3_4 != null) break block14;
                if (v2 != -1) {
                    InventoryUtils.setHotbarSlot(var5_3.intValue);
                    var5_3.intValue = -1;
                }
            }
            v2 = AutoArmor.autoArmor.isToggled();
        }
        if (var3_4 == null) {
            if (v2 != 0) {
                var5_3.queue.clear();
                return;
            }
            v2 = (int)var5_3.queue.isEmpty();
        }
        if (var3_4 == null) {
            if (v2 == 0) {
                return;
            }
            v2 = (int)var5_3.map.keySet().removeIf((Predicate<EquipmentSlot>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$reequipArmor$7(net.minecraft.world.entity.EquipmentSlot ), (Lnet/minecraft/EquipmentSlot;)Z)());
        }
        var4_6 = var5_3.map.entrySet().iterator();
        block0: while (true) lbl-1000:
        // 4 sources

        {
            v3 = var4_6;
            while (v3.hasNext()) {
                block18: {
                    block16: {
                        block17: {
                            this = var4_6.next();
                            var6_7 = this.getKey();
                            this = (ItemStack)this.getValue();
                            v4 = var5_3.calcInt_550((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$reequipArmor$8(net.minecraft.world.item.ItemStack net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)Z)((ItemStack)this), (boolean)(3 & 5));
                            v5 = -1;
                            if (var3_4 == null) {
                                if (v4 == v5) {
                                    v3 = var4_6;
                                    continue;
                                }
                                v4 = var0_1;
                                7932209635793944404L ^ var1_2;
                                v5 = -999;
                            }
                            if (var3_4 != null) break block16;
                            if (v4 != v5) break block17;
                            var5_3.queue.offer((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$reequipArmor$9(net.minecraft.world.entity.EquipmentSlot ), ()V)((EquipmentSlot)var6_7));
                            if (var3_4 == null) ** GOTO lbl-1000
                        }
                        v4 = var0_1;
                        if (var3_4 != null) continue block0;
                        v5 = 5;
                    }
                    if (v4 < v5) break block18;
                    var5_3.queue.offer((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$reequipArmor$10(int ), ()V)((int)var0_1));
                    if (var3_4 == null) ** GOTO lbl-1000
                }
                var5_3.queue.offer((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$reequipArmor$11(int ), ()V)((int)var0_1));
                v4 = (int)var5_3.queue.offer((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$reequipArmor$12(net.minecraft.world.entity.EquipmentSlot ), ()V)((EquipmentSlot)var6_7));
                if (var3_4 == null) continue block0;
            }
            break;
        }
    }

    private static /* synthetic */ boolean lambda$reequipArmor$7(EquipmentSlot class_13042) {
        long l = longValue ^ 0x34C1FC9C5B30L;
        int[] nArray = AutoTotem.getIntArray_18();
        Minecraft class_3102 = Globals.Minecraft;
        EquipmentSlot class_13043 = class_13042;
        LocalPlayer class_7462 = class_3102.player;
        ItemStack class_17992 = ((LivingEntity)class_7462).method_6118(class_13043);
        boolean bl = class_17992.method_7960();
        if (nArray == null) {
            if (!bl) {
                return (2 ^ 3) != 0;
            }
            bl = false;
        }
        return bl;
    }

    private static /* synthetic */ void lambda$unequipArmor$5(int n) {
        long l = longValue ^ 0x273E68B645L;
        InventoryUtils.clickSlot(n, 3 >> 2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static /* synthetic */ boolean lambda$unequipArmor$2(Entity class_12972) {
        long l = longValue ^ 0x24CEC251D9A6L;
        int[] nArray = AutoTotem.getIntArray_18();
        boolean bl = class_12972 instanceof RemotePlayer;
        if (nArray != null) return bl;
        if (!bl) return false;
        bl = class_12972 instanceof GameProfileUtil;
        if (nArray != null) return bl;
        if (bl) return false;
        return (2 ^ 3) != 0;
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x73B7C8933449L;
        this.map.clear();
        this.intValue = -1;
    }

    private static /* synthetic */ void lambda$reequipArmor$10(int n) {
        long l = longValue ^ 0x20E21AE70C3AL;
        InventoryUtils.clickSlot(n, (3 & 5) != 0);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(stage=Stage.ALL, priority=-997)
    private void setEventPlayerUpdate(EventPlayerUpdate var1_1) {
        block50: {
            block51: {
                block52: {
                    block49: {
                        var2_3 = AutoEXP.longValue ^ 1209836438905L;
                        var4_4 = AutoTotem.getIntArray_18();
                        var5_5 = this;
                        var17_6 = 3 & 5;
                        var16_7 = var17_6;
                        var15_8 = net.minecraft.world.item.Items.EXPERIENCE_BOTTLE;
                        v0 = var8_9 = InventoryUtils.findItem(var15_8, var16_7, var17_6);
                        if (var4_4 != null) break block49;
                        6068204463035862814L ^ var2_3;
                        if (v0 < 36) {
                            v1 = var5_5;
                            if (var4_4 == null) {
                                if (v1.enumSetting.getValue() == AUTOMACROMode.MACRO) {
                                    v2 = var5_5;
                                    8646954140934080428L ^ var2_3;
                                    v2.sendNotification(NotificationType.WARNING, "You have no EXP bottles in your hotbar!");
                                    v2.toggle();
                                    return;
                                }
                                v1 = var5_5;
                            }
                            v1.doVoid_486();
                            return;
                        }
                        v3 = var5_5;
                        if (var4_4 != null) break block50;
                        v0 = (int)((Boolean)v3.booleanSetting.getValue()).booleanValue();
                    }
                    if (v0 != 0) break block51;
                    v4 = var8_9;
                    1282048234295154600L ^ var2_3;
                    v5 = InventoryUtils.getSelectedHotbarSlot() + 36;
                    if (var4_4 != null) break block52;
                    if (v4 == v5) break block51;
                    v4 = var8_9;
                    766084658510313603L ^ var2_3;
                    v5 = 45;
                }
                if (v4 != v5) {
                    v6 = var5_5;
                    if (var4_4 == null) {
                        if (v6.enumSetting.getValue() == AUTOMACROMode.MACRO) {
                            v7 = var5_5;
                            604019590173378983L ^ var2_3;
                            v7.sendNotification(NotificationType.WARNING, "You are not holding any EXP bottles!");
                            v7.toggle();
                            return;
                        }
                        v6 = var5_5;
                    }
                    v6.doVoid_486();
                    return;
                }
            }
            v3 = var5_5;
        }
        var13_10 = v3.getclass_2338();
        v8 = ((Boolean)v3.booleanSetting_5.getValue()).booleanValue();
        if (var4_4 == null) {
            if (v8 != 0 && var13_10 == null) {
                var5_5.doVoid_486();
                return;
            }
            v8 = StringBufferUtil21.CONST_2989[var1_1.getStage().ordinal()];
        }
        switch (v8 ? 1 : 0) {
            case 1: {
                var1_2 = 0;
                var7_11 = new ArrayList<EquipmentSlot>();
                this = "";
                var9_12 = EquipmentSlot.values();
                var10_13 = var9_12.length;
                v9 = var11_14 = 5 >> 3;
                while (v9 < var10_13) {
                    var12_16 = var9_12[var11_14];
                    v10 = this.isEmpty();
                    if (var4_4 != null) ** GOTO lbl183
                    if (var4_4 == null) {
                        if (!v10) {
                            var5_5.setString((String)this);
                            this = "";
                        }
                        v11 = var12_16;
                        this = v11.method_5923();
                        v10 = v11.method_46643();
                    }
                    if (v10) ** GOTO lbl107
                    6324705502445342001L ^ var2_3;
                    this = (String)this + " not armor";
                    if (var4_4 == null) ** GOTO lbl178
lbl107:
                    // 2 sources

                    var20_18 = Globals.Minecraft;
                    var24_20 = var12_16;
                    var23_19 = var20_18.player;
                    var28_22 = var6_15 = ((LivingEntity)var23_19).method_6118(var24_20);
                    var27_21 = Enchantments.MENDING;
                    v12 = LootParamsUtil.calcInt_1387((ResourceKey<Enchantment>)var27_21, var28_22);
                    if (var4_4 != null) ** GOTO lbl124
                    if (v12 >= (2 ^ 3)) ** GOTO lbl122
                    8343339894441961102L ^ var2_3;
                    this = (String)this + " not mending";
                    if (var4_4 == null) ** GOTO lbl178
lbl122:
                    // 2 sources

                    var31_23 = var6_15;
                    v12 = (int)(ItemUtils.getDurability(var31_23) * 100.0f);
lbl124:
                    // 2 sources

                    var14_17 = v12;
                    7672307815612280704L ^ var2_3;
                    7256951746350487813L ^ var2_3;
                    this = (String)this + " [" + var14_17 + ", " + String.valueOf(var5_5.numberSetting_2.getValue()) + "]";
                    v9 = var14_17;
                    if (var4_4 != null) ** GOTO lbl145
                    if (v9 > (Integer)var5_5.numberSetting_2.getValue()) ** GOTO lbl144
                    5 >> 2;
                    1397645250833403681L ^ var2_3;
                    this = (String)this + " needs repairing";
                    if (var4_4 == null) ** GOTO lbl178
lbl144:
                    // 2 sources

                    v9 = (int)((Boolean)var5_5.booleanSetting_6.getValue()).booleanValue();
lbl145:
                    // 2 sources

                    if (var4_4 != null) ** GOTO lbl163
                    if (v9 == 0) ** GOTO lbl161
                    var34_24 = var6_15;
                    v9 = (int)ItemUtils.isElytra(var34_24);
                    if (var4_4 != null) ** GOTO lbl163
                    if (v9 == 0) ** GOTO lbl161
                    var37_25 = Globals.Minecraft;
                    var40_26 = var37_25.player;
                    v9 = (int)((LivingEntity)var40_26).method_6128();
                    if (var4_4 != null) ** GOTO lbl163
                    if (v9 == 0) ** GOTO lbl161
                    2703769965015331514L ^ var2_3;
                    this = (String)this + " elytra ignored";
                    if (var4_4 == null) ** GOTO lbl178
lbl161:
                    // 4 sources

                    var43_27 = var6_15;
                    v9 = (int)LootParamsUtil.calcBool_174(var43_27);
lbl163:
                    // 4 sources

                    if (var4_4 != null) continue;
                    if (v9 == 0) {
                        v9 = var14_17;
                        if (var4_4 != null) continue;
                        5465303578706947563L ^ var2_3;
                        if (v9 > 99) {
                            v9 = (int)var5_5.queue.isEmpty();
                            if (var4_4 != null) continue;
                            if (v9 != 0) {
                                var7_11.add(var12_16);
                            }
                        }
                    }
lbl178:
                    // 11 sources

                    v9 = ++var11_14;
                }
                v13 = this;
                if (var4_4 != null) ** GOTO lbl188
                v10 = v13.isEmpty();
lbl183:
                // 2 sources

                if (!v10) {
                    var5_5.setString((String)this);
                }
                v14 = var5_5;
                if (var4_4 != null) ** GOTO lbl201
                v13 = v14.enumSetting.getValue();
lbl188:
                // 2 sources

                if (v13 != AUTOMACROMode.MACRO) ** GOTO lbl199
                v15 = var5_5.boolValue;
                if (var4_4 != null) ** GOTO lbl202
                if (v15 != 0) {
                    v15 = var1_2;
                    if (var4_4 == null) {
                        if (v15 == 0) {
                            var5_5.toggle();
                            return;
                        } else {
                            ** GOTO lbl199
                        }
                    } else {
                        ** GOTO lbl198
                    }
                }
                ** GOTO lbl199
lbl198:
                // 2 sources

                ** GOTO lbl202
lbl199:
                // 4 sources

                v14 = var5_5;
                var5_5.boolValue = var1_2;
lbl201:
                // 2 sources

                v15 = v14.boolValue;
lbl202:
                // 3 sources

                if (var4_4 == null) {
                    if (v15 == 0) {
                        v16 = var5_5;
                        if (var4_4 == null) {
                            if (v16.enumSetting.getValue() == AUTOMACROMode.MACRO) {
                                v17 = var5_5;
                                7633202538315425786L ^ var2_3;
                                v17.sendNotification(NotificationType.WARNING, "Your armor durability is higher than the durability setting, or your armor does not have mending");
                                v17.toggle();
                                return;
                            }
                            v16 = var5_5;
                        }
                        v16.doVoid_486();
                        return;
                    }
                    v18 = var5_5;
                    v18.setList(var7_11);
                    v15 = ((Boolean)v18.booleanSetting_5.getValue()).booleanValue();
                }
                if (v15 == 0) break;
                RusherHackAPI.getRotationManager().updateRotation(var13_10);
                return;
            }
            case 2: {
                v19 = var5_5.boolValue;
                if (var4_4 == null) {
                    if (v19 == 0) {
                        return;
                    }
                    v19 = var8_9;
                }
                6512013153141944917L ^ var2_3;
                var1_1 = v19 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                v20 = var5_5;
                if (var4_4 != null) ** GOTO lbl244
                if (v20.intValue == -1) ** GOTO lbl243
                v20 = var5_5;
                if (var4_4 != null) ** GOTO lbl244
                if (!((Boolean)v20.booleanSetting_1.getValue()).booleanValue()) ** GOTO lbl245
lbl243:
                // 2 sources

                v20 = var5_5;
lbl244:
                // 3 sources

                v20.intValue = InventoryUtils.getSelectedHotbarSlot();
lbl245:
                // 2 sources

                v21 /* !! */  = var1_1;
                if (var4_4 == null) {
                    if (v21 /* !! */  == InteractionHand.MAIN_HAND) {
                        1282048234295154600L ^ var2_3;
                        InventoryUtils.setHotbarSlot(var8_9 - 36);
                    }
                    var46_28 = Globals.Minecraft;
                    var51_29 = var1_1;
                    var50_30 = var46_28.player;
                    var49_31 = Globals.Minecraft.gameMode;
                    var49_31.method_2919((Player)var50_30, (InteractionHand)var51_29);
                    v21 /* !! */  = var5_5.booleanSetting_1.getValue();
                }
                v22 = ((Boolean)v21 /* !! */ ).booleanValue();
                if (var4_4 == null) {
                    if (v22 == 0) break;
                    v22 = -1;
                }
                InventoryUtils.setHotbarSlot(var5_5.intValue);
                var5_5.intValue = v22;
            }
        }
    }

    private static /* synthetic */ void lambda$reequipArmor$11(int n) {
        long l = longValue ^ 0x266CFEA42C20L;
        InventoryUtils.clickSlot(n, (2 & 5) != 0);
    }

    public AutoEXP() {
        long l = longValue ^ 0x39C526D56D7FL;
        long cfr_ignored_0 = 0x4B85001B14868C02L ^ l;
        long cfr_ignored_1 = 0x707264BC39A3D2F1L ^ l;
        super("AutoEXP", "Automatically repair your armor", ModuleCategory.COMBAT);
        AutoEXP autoEXP = this;
        long cfr_ignored_2 = 0x254FC2AF18738AB3L ^ l;
        this.enumSetting = new EnumSetting<AUTOMACROMode>("Mode", AUTOMACROMode.MACRO);
        AutoEXP autoEXP2 = this;
        long cfr_ignored_3 = 0x5A8FE4E0CCDFDA3AL ^ l;
        long cfr_ignored_4 = 0x4E600B2917EC8D2BL ^ l;
        long cfr_ignored_5 = 0x77180249AB5CA81BL ^ l;
        long cfr_ignored_6 = 0xD77DB836D256DC3L ^ l;
        autoEXP.numberSetting_2 = new NumberSetting<Integer>("Durability%", "The percentage at which armor should be repaired", 50, 3 >> 2, 99);
        AutoEXP autoEXP3 = this;
        long cfr_ignored_7 = 0x4A0AF7E1EDD00165L ^ l;
        long cfr_ignored_8 = 0x2E809E47EE2B8389L ^ l;
        this.booleanSetting_9 = new BooleanSetting("DynamicArmor", "Takes off and reequips armor to reduce xp usage", 3 >> 1);
        AutoEXP autoEXP4 = this;
        long cfr_ignored_9 = 0x6B874835C59D6DCFL ^ l;
        long cfr_ignored_10 = 0xD0272F4151E2809L ^ l;
        this.numberSetting = new NumberSetting<Integer>("Delay", 5 >> 2, 3 >> 2, 20);
        AutoEXP autoEXP5 = this;
        long cfr_ignored_11 = 0x1311CA196FDE2B83L ^ l;
        long cfr_ignored_12 = 0x98C06831A38ED37L ^ l;
        this.booleanSetting_8 = new BooleanSetting("PauseAutoArmor", "Pause the AutoArmor module", 3 >> 1);
        AutoEXP autoEXP6 = this;
        long cfr_ignored_13 = 0x6ED159679B78207FL ^ l;
        long cfr_ignored_14 = 0x2E356D6C08A7F74EL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Smart", "Pauses while a player is in range", (3 & 5) != 0);
        AutoEXP autoEXP7 = this;
        long cfr_ignored_15 = 0x5292949CFF4E148CL ^ l;
        this.numberSetting_1 = new NumberSetting<Float>("Range", Float.valueOf(10.0f), Float.valueOf(0.0f), Float.valueOf(50.0f));
        AutoEXP autoEXP8 = this;
        long cfr_ignored_16 = 0x63D24F1A76F9DF73L ^ l;
        long cfr_ignored_17 = 0x4E3C9BFD55B74C1CL ^ l;
        this.booleanSetting_4 = new BooleanSetting("AllowXCarry", "Stores unequipped armor in your crafting slots", (4 ^ 5) != 0);
        AutoEXP autoEXP9 = this;
        long cfr_ignored_18 = 0x3A250BC4879ED632L ^ l;
        long cfr_ignored_19 = 0x672E81DF27AFFB47L ^ l;
        this.booleanSetting_6 = new BooleanSetting("IgnoreElytra", "Don't unequip your elytra if you are flying", (2 ^ 3) != 0);
        AutoEXP autoEXP10 = this;
        long cfr_ignored_20 = 0x463DE83AC3568733L ^ l;
        long cfr_ignored_21 = 0x37B8D93557F81736L ^ l;
        this.booleanSetting = new BooleanSetting("AutoSwitch", "Automatically switches to xp bottles", (2 ^ 3) != 0);
        AutoEXP autoEXP11 = this;
        long cfr_ignored_22 = 0x524C44CA1C376473L ^ l;
        long cfr_ignored_23 = 0x10B32868188E8739L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Silent", "Switch server side only", 3 >> 1);
        AutoEXP autoEXP12 = this;
        long cfr_ignored_24 = 0x5596E637BB4359C2L ^ l;
        long cfr_ignored_25 = 0x47116D3B6EA66D5DL ^ l;
        this.booleanSetting_7 = new BooleanSetting("Return", "Returns to the previous item you were holding", (4 ^ 5) != 0).setVisibility(() -> {
            long l = longValue ^ 0x2D55D039636EL;
            int[] nArray = AutoTotem.getIntArray_18();
            boolean bl = (Boolean)this.booleanSetting_1.getValue();
            if (nArray == null) {
                if (!bl) {
                    return 3 >> 1;
                }
                bl = false;
            }
            return bl;
        });
        AutoEXP autoEXP13 = this;
        AutoEXP autoEXP14 = this;
        long cfr_ignored_26 = 0x7E5480B9C4099181L ^ l;
        autoEXP14.booleanSetting_5 = new BooleanSetting("Rotate", 3 >> 1);
        AutoEXP autoEXP15 = this;
        long cfr_ignored_27 = 0x37B39CC9E91DE714L ^ l;
        autoEXP13.booleanSetting_3 = new BooleanSetting("Debug", (3 & 4) != 0).setHidden((2 ^ 3) != 0);
        AutoEXP autoEXP16 = this;
        autoEXP15.map = new HashMap<EquipmentSlot, ItemStack>();
        AutoEXP autoEXP17 = this;
        autoEXP13.queue = new ConcurrentLinkedQueue<Runnable>();
        AutoEXP autoEXP18 = this;
        this.timer = new Timer();
        this.intValue = -1;
        AutoEXP.autoEXP = this;
        long cfr_ignored_28 = 0x3CA39DD5F0F40532L ^ l;
        AutoEXP autoEXP19 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(autoEXP19, "isActive", () -> {
            long l = longValue ^ 0x46F0A24A0D25L;
            int[] nArray = AutoTotem.getIntArray_18();
            int n = this.isToggled();
            if (nArray != null) return n != 0;
            if (n != 0) {
                n = this.boolValue;
                if (nArray != null) return n != 0;
                if (n != 0) {
                    n = 2 ^ 3;
                    return n != 0;
                }
            }
            n = 0;
            return n != 0;
        });
        Setting[] settingArray = new Setting[5];
        settingArray[3 >> 2] = this.numberSetting;
        settingArray[3 >> 1] = this.booleanSetting_8;
        settingArray[2] = this.booleanSetting_2;
        settingArray[3] = this.booleanSetting_4;
        settingArray[4] = this.booleanSetting_6;
        this.booleanSetting_9.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3 >> 1];
        settingArray2[5 >> 3] = this.numberSetting_1;
        this.booleanSetting_2.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[2 & 5] = this.booleanSetting_1;
        settingArray3[4 ^ 5] = this.booleanSetting_7;
        this.booleanSetting.addSubSettings(settingArray3);
        long cfr_ignored_29 = 0x11F27B7FE7D69D9FL ^ l;
        Setting[] settingArray4 = new Setting[6];
        settingArray4[3 & 4] = this.enumSetting;
        settingArray4[4 ^ 5] = this.numberSetting_2;
        settingArray4[2] = this.booleanSetting_9;
        settingArray4[3] = this.booleanSetting;
        settingArray4[4] = this.booleanSetting_5;
        settingArray4[5] = this.booleanSetting_3;
        this.registerSettings(settingArray4);
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        long l = longValue ^ 0x11BBAA7B5A3FL;
        int[] nArray = AutoTotem.getIntArray_18();
        AutoEXP autoEXP = object2;
        Object object2 = object;
        Object object3 = object = autoEXP;
        while (!((AutoEXP)object3).queue.isEmpty()) {
            Object object4 = object;
            if (nArray == null) {
                if (!((AutoEXP)object4).timer.ticksPassed((Integer)((AutoEXP)object4).numberSetting.getValue())) break;
                object4 = ((AutoEXP)object).queue.poll();
            }
            if ((object2 = (Runnable)object4) == null) break;
            Object object5 = object;
            object3 = object5;
            object2.run();
            ((AutoEXP)object5).timer.reset();
        }
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x5C1B36B03168L;
        AutoEXP autoEXP = this;
        AutoEXP autoEXP2 = autoEXP;
        autoEXP.doVoid_486();
        while (!autoEXP2.queue.isEmpty()) {
            AutoEXP autoEXP3 = this;
            autoEXP2 = autoEXP3;
            autoEXP3.setEventUpdate(null);
        }
    }

    private static /* synthetic */ void lambda$unequipArmor$6(int n) {
        long l = longValue ^ 0x5128EDB8217EL;
        InventoryUtils.clickSlot(n, 5 >> 3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private int calcInt_550(Predicate<ItemStack> predicate, boolean bl) {
        int n;
        int n2;
        long l = longValue ^ 0x82993979E93L;
        int[] nArray = AutoTotem.getIntArray_18();
        AutoEXP autoEXP = this;
        int n3 = ((Boolean)autoEXP.booleanSetting_4.getValue()).booleanValue();
        if (nArray == null) {
            if (n3 != 0) {
                n3 = 3 & 5;
            } else {
                long cfr_ignored_0 = 0x4202228FB9DD8563L ^ l;
                n3 = 9;
            }
        }
        int n4 = n3;
        long cfr_ignored_1 = 0x5A5F5845D1FAE9BFL ^ l;
        long cfr_ignored_2 = 0x70FA4EBC413537EAL ^ l;
        int n5 = n2 = 44;
        while (n5 >= n4) {
            block10: {
                block9: {
                    int n6;
                    block8: {
                        n = n2;
                        n6 = 5;
                        if (nArray != null) return n;
                        if (nArray != null) break block8;
                        if (n < n6) break block9;
                        n = n2;
                        long cfr_ignored_3 = 0x4385CD75FB78AAEDL ^ l;
                        n6 = 9;
                    }
                    if (n < n6 && nArray == null) break block10;
                }
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                Slot class_17352 = ((Player)class_7462).inventoryMenu.method_7611(n2);
                ItemStack class_17992 = class_17352.method_7677();
                n5 = predicate.test(class_17992) ? 1 : 0;
                if (nArray != null) continue;
                if (n5 != 0) {
                    return n2;
                }
            }
            n5 = --n2;
        }
        n = bl ? 1 : 0;
        if (nArray != null) return n;
        if (n == 0) return -1;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        InventoryMenu class_17232 = ((Player)ChatTypeDecoration).inventoryMenu;
        n = predicate.test(((AbstractContainerMenu)class_17232).method_34255()) ? 1 : 0;
        if (nArray != null) return n;
        if (n == 0) return -1;
        long cfr_ignored_4 = 0x45A84A8D8EDBC473L ^ l;
        return -999;
    }

    private static /* synthetic */ void lambda$reequipArmor$12(EquipmentSlot class_13042) {
        long l = longValue ^ 0x29D3338DC705L;
        InventoryUtils.clickSlot(InventoryUtils.getInventorySlot(class_13042), (3 & 4) != 0);
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x7BA7237AD75AL;
        boolean bl = 4 ^ 5;
        boolean bl2 = 3 ^ 3;
        Item class_17922 = net.minecraft.world.item.Items.EXPERIENCE_BOTTLE;
        return String.valueOf(InventoryUtils.getItemCount(class_17922, bl2, bl));
    }

    private static /* synthetic */ void lambda$unequipArmor$4(int n) {
        long l = longValue ^ 0x66BEADC36EE1L;
        InventoryUtils.clickSlot(n, (2 ^ 3) != 0);
    }

    @Nullable
    private BlockPos getclass_2338() {
        long l = longValue ^ 0x38DBD6C55174L;
        AutoEXP autoEXP = class_23382;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        BlockPos class_23382 = ((Entity)class_7462).method_24515().method_10074();
        int[] nArray = AutoTotem.getIntArray_18();
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        ClientLevel NarrationElementOutput = MonsterRoomFeature.level;
        Object object = class_23382;
        if (!((LevelReader)NarrationElementOutput).method_22347((BlockPos)object)) {
            return class_23382;
        }
        int n = 2 ^ 3;
        block0: for (BlockPos class_23383 : BlockPos.method_10097((BlockPos)class_23382.method_10069(-1, -1, -1), (BlockPos)class_23382.method_10069(n, n, n))) {
            do {
                BlockPos class_23384 = class_23383;
                Minecraft SaveAllCommand = Globals.Minecraft;
                ClientLevel NarrationSupplier = SaveAllCommand.level;
                BlockPos class_23385 = class_23384;
                if (((LevelReader)NarrationSupplier).method_22347(class_23385)) continue block0;
                class_23383 = class_23384;
            } while (nArray != null);
            return class_23383;
        }
        return null;
    }

    private static /* synthetic */ void lambda$unequipArmor$3(int n, int n2) {
        long l = longValue ^ 0x533998B91B21L;
        int n3 = n;
        n = n2;
        n2 = n3;
        long cfr_ignored_0 = 0x11CA9233A17249F0L ^ l;
        InventoryUtils.swapSlots(n2, n - 36);
    }

    private static /* synthetic */ void lambda$reequipArmor$9(EquipmentSlot class_13042) {
        long l = longValue ^ 0x496ABE3DF945L;
        InventoryUtils.clickSlot(InventoryUtils.getInventorySlot(class_13042), (3 ^ 3) != 0);
    }

    /*
     * Unable to fully structure code
     */
    private void setList(List<EquipmentSlot> var1_2) {
        var2_3 = AutoEXP.longValue ^ 30695155232414L;
        var4_4 = AutoTotem.getIntArray_18();
        var6_5 = this;
        v0 = (Boolean)var6_5.booleanSetting_9.getValue();
        if (var4_4 == null) {
            if (!v0) {
                return;
            }
            v0 = (Boolean)var6_5.booleanSetting_2.getValue();
        }
        if (v0) {
            var9_6 = Globals.Minecraft;
            var13_7 = (Predicate<Entity>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$unequipArmor$2(net.minecraft.world.entity.Entity ), (Lnet/minecraft/Entity;)Z)();
            var12_8 = var9_6.player;
            v1 = var5_9 = WorldUtils.getEntitiesSorted((Entity)var12_8, var13_7);
            if (var4_4 == null) {
                if (!v1.isEmpty()) {
                    var16_10 = Globals.Minecraft;
                    var19_12 = var16_10.player;
                    var20_11 = (Entity)var5_9.get(3 ^ 3);
                    if (((Entity)var19_12).method_5739(var20_11) < ((Float)var6_5.numberSetting_1.getValue()).floatValue()) {
                        return;
                    } else {
                        ** GOTO lbl-1000
                    }
                } else {
                    ** GOTO lbl-1000
                }
            }
        } else lbl-1000:
        // 5 sources

        {
            v1 = var1_2;
        }
        var5_9 = v1.iterator();
        block0: while (true) {
            v2 = var5_9.hasNext();
            while (v2) {
                block15: {
                    block18: {
                        block16: {
                            block17: {
                                block13: {
                                    block14: {
                                        var1_2 = var5_9.next();
                                        var0_1 = var6_5.calcInt_550((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, method_7960(), (Lnet/minecraft/ItemStack;)Z)(), 3 >> 2);
                                        var23_17 = Globals.Minecraft;
                                        var27_19 = var1_2;
                                        var26_18 = var23_17.player;
                                        var30_20 = ((LivingEntity)var26_18).method_6118(var27_19);
                                        var7_15 = var30_20.method_7972();
                                        var8_16 = InventoryUtils.getInventorySlot(var1_2);
                                        v3 = var0_1;
                                        1282077703777401935L ^ var2_3;
                                        v4 = 36;
                                        if (var4_4 != null) break block13;
                                        if (v3 < v4) break block14;
                                        var6_5.queue.offer((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$unequipArmor$3(int int ), ()V)((int)var8_16, (int)var0_1));
                                        v5 = var7_15;
                                        break block15;
                                    }
                                    v3 = var0_1;
                                    4865539848615615200L ^ var2_3;
                                    v4 = 9;
                                }
                                if (var4_4 != null) break block16;
                                if (v3 < v4) break block17;
                                var6_5.queue.offer((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$unequipArmor$4(int ), ()V)((int)var8_16));
                                v5 = var7_15;
                                break block15;
                            }
                            v3 = var0_1;
                            if (var4_4 != null) break block18;
                            v4 = 3 & 5;
                        }
                        if (v3 < v4) break block0;
                        var6_5.queue.offer((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$unequipArmor$5(int ), ()V)((int)var8_16));
                        v3 = (int)var6_5.queue.offer((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, lambda$unequipArmor$6(int ), ()V)((int)var0_1));
                    }
                    v5 = var7_15;
                }
                var34_14 = DataComponents.EQUIPPABLE;
                var33_13 = v5;
                v2 = ((DataComponentHolder)var33_13).method_57826(var34_14);
                if (var4_4 != null) continue;
                if (!v2) continue block0;
                v6 = var6_5;
                v6.map.put(var1_2, var7_15);
                v6.boolValue_1 = (Boolean)v6.booleanSetting_8.getValue();
                if (var4_4 != null) break block0;
                continue block0;
            }
            break;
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
                        AutoEXP.longValue = VectorUtil.calcUtil3_2(4796613489166032848L, 6639229879279509167L, MethodHandles.lookup().lookupClass()).calcLong_10(19518298893233L);
                        AutoEXP.listOfObject = new Object[199];
                        AutoEXP.listOfString_2 = new String[199];
                        AutoEXP.doVoid_487();
                        AutoEXP.map_1 = new HashMap<K, V>(13);
                        var11 = AutoEXP.longValue ^ 84054279949178L;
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
                        var20_3 = new String[35];
                        var18_4 = 0;
                        var17_5 = "\u008dEyc~\u00c5Op \u00ca\u0081\u008e\u0082\u00c7\u00d3\u00b6\u0010Mj\u00af\u00e1\u00cd\u0000is\u00a9\u00f4\u00ff,C|\u00a1\u00c1@\u00bb`\u00cf\u0017I.\u0006pv\u00fa\u00d9\u009a\u0090\u0081\u0087\u00aa\u00d5!i\u0014\u00de\u00d0\u001b\u00c9\u00b8}\u00c9\u0093\u00c7S\u000f\u00d0~\u00dcm\u0016\u009b\u00cc\u0082%b\u0096\u00e0\u009a\u00b2\u00afAv\u00cf\u0016\u0096\u00de<n\"^v\u0093\u00c7p\u001aW\u00c4t\u0010\u000f\u00b3\u00981gp\u00f7\u0017\u007f\u000b\u00dd\u00ff\u00a1\u0014.\u00b7\u0018M\u009c\u00c5\u0001><\u00f85b\u00cb\u00b9\u00eb\u00db0w\u00fcU\u00a3\u00cc\u00b0\u001c\u00d9\u00ff\u00bb\u0010\u000f^/S\u0094\u000e)\u0018\u0085\\\u00db\u000eb\u008e\u00fe+H\u00ebP\u00e7@\u00f5\"*\u0006\u00ca\u00e9Y\u0090\u0084]\u00af\u00da\u00d36\u00f5\u00e6\u0091\u00f3Ik\u0099\u00e4\u00d2\u00fb-\u00d5=U\u00e5\u00ce\u00dc\u00928~\u0087\u00ed\u0006\u0095\u00e1\u00b3\u009a\u00b7u\u00e2\u00af\u00d2w&\u0081\u0016{P\u00c0\u0012k\u00a1\u00f5\u009f\u00a9\u0082\u00f1\"\u008d\b\u008e\u00a7\u0013\u00b9\u0010\u00a3F\u00dc\u00f3\u00de\u00c7\u00b9\u00bb\u008a\u009a\u00ceK\u00fc\r\u00f9\u00c2 I[y\u00ea\u00e28GKBr+Mb\u00b51\u00f9\u00d6\u00d5\u0089\u00bc\u00aeC>\u00fe\u001fmn\u0019\u0092\u00d1\u0081D\u0010H\u00e2\u009d\u00d1\u00f2\u0083\u00b4\u0014\u00ab\u000b\u00a2Nn\u00e2\u00e3\u00cc(\u008e\u009e\u00ec\u0083\u0098\u008c}\u00e1\u0091\u008b5A\u00a6\u008c\u00e8\u008b\n:\u009c&\u009f!~\u008b\u00d3\u001alBx\u00e6\u00aa\u00bc\u0002_\u00fc\u00e7\u009d3\u00cf\u0098@\u0086`\u00e8\u0000Q\u00f9%\u0010V\u00cf<P+\u00829L\u00bc\u00f8C\u00ac7\u00ce\nA\u0084T\u001et4\u000f;\u00bb\u0084{T0\u0003\u0092oY\u00e0\u009fG\u00a3\u0010\u0004l7)4;\u00e6\u000b\u00c8]\u00c5\u00df\u00ec?1Q\u0080\u00ea\u00a0H\u00ees\u00fdm\u00bf\u00faXZ\u00f6\u00ad_\u001f\u00b7t\u00c8\u00a5\u00d6\u00e16\u00d3f\u00d7\u0000\u00c4!\u0083i\u0014S&$?KW54\u0018\r\rKb\u00ef\u008d\u0089^\u001ew\u00b96\u0017\u00fd\u00e0\u00c5{\u0099[C\u0013\u00bb\u000e\u0019\u007f\u00a7<%\u00e3\u001e\u00e1\u0084\u00bc\u00d8)0\u00deH\u0015 dC\u00af}\u0014\u00a2\u0012\u00e1\u0018\u00deO\u00a9y \u000e>\u00b6@E\u0010\u00ebo\u00f9j\u00b73\u00a7{y\u00bb\u00ed&\u00bf50\u009c\u00de\u00a0R\u00df<\f\u0017\u008aPO\u00b0\u0015\u00ac\u00f9\u00bc\u00a3\u00d5y\u00d8\u00e9\u00d9?\u00a4\\X\u00ca~\u00ac/\u0014,k\u00b2\u00ecC\u0003~D\u00f8 t\u00aen\u00a6g\u001f\u00d0 \u00d3\u0086\u00fc\u0004\u0087\u001eof\u00c0\u0086\u0013\u00da\u001bGq\u0080\u00a3q\u0082d\u00d35\u00bc!\u00b1\u00de\u00e5\u00b3\u00cf\u00c4`uw\u00eeg\u00cdR\\\u00be\u0096\u0003 \u00f5\u00b4\u000e]\u00b6R\u0086\u00b8[jt\r\u0098j\u00b0\u0016!\u0087\u00d98\u00caHA\u00ce\u00d3#\u00b9(a'4p\u0018\u00d7\u00e0k(\u0085\u00fe\u0019u.03e\u00a4\u00edq,\u001a\u00b0\u009cL3\u0012\u00b8\u009b8\u00e1L\u00d4-\u009e\u00af\u0093\u008d\u00c3:N\u00ban\u00cc\u00f5wz\nk\u00d9\u00a4l\r\u00afk6\u008c_\u00e7B\u00c6G\u00e55\u000f\"\u0082\u00135\u008a\u000bC\u00f8e\u0002\u0012j\u00b55\u00da-\u00af\u0001\u0081\u00f8\u00edP\u0081\u00a4\u00b5Lv\u00e2#\u0093\u00d9\u00beU\r\u00f2\nHK\u0007!\u00fd\u008b\u00c7\u00b7\u009c7\u0091\u00d9\u00ec\u000e\u00da\u0083\u0087\u00ee\bg\u0083N\u0086\u00f1\u008dK\u00b9`C\u000eLJ\u008fIL%'\u00ea\u0004i?\u00ed\b\u00a1\u00c3\u00d8\u00a9\u009c\u00b5\u007f\u00f0\u00dc\u00a8u\u008c\u00ee\u0098\u009d\u008f\u00a7\u00cd\u00fcD[\u0090\u00fe0\u00e9]\u0001j&H\u00f9\u00b0GDqg\u00a8\u00b0\u0086\u00d5\u00b0\u00a4~\u009a\u00fe\u00ff\u0002\u0088\u00ac\u00b3\u00e4\u00a4\u009e\u00cf:\u0011K\u00f71\u00a5w\u008a)~{\u00dd\u0014`z\u0097\u00b0\u00af\u0010\u00a6W\u008e6\u00f3\u0018[\u00dau\u00cc\u000b+\u00ad_\u00e4\u0006X\u009fy=\u0087{\u00eb\u00a7c>\u009ew\u0005\u00e1\u000f<\u0088L\u0090\u0017|qo\u00e8Ez\u00d1\u00b3L\u001aC\u0007\u00a8\u00cb\r:\u00e20\u00cap\u00cc\u00a7\u00ef\u00c8p\b\u00e9HQ\u00e6nv\u00e96\u00d4\u001fV\u00f5\u00be\u00d7\r\u00c0\u0085\u00baqe\u0082\u00be\u00cf\u008a\u001bHBL\u0092\u00f3I)\u00cf?\u00eb\u00fd\u001a3\u00a9Sx\u0003) \u0007\u0098\u009b\u00d5\u0082\u0012\u0081P\bN\u00e3y\u0083\u00c0,e\u00be\u00f2n\u00d0\u00ea#\u00baS\u0019\u00fb\u00dc\u00c6Ta!\u00a2\u0018\u0018JT\u00f8|\u00a0\u00f6\u0094\u00107\u00ba=\u00f7\u00d2-\u008f\u0002\u00b0\u00e6\u0007\u00bf\u00f5\u009d\u0080 p\u00e2\u00e6\u00cb\u0092\u00c7n\u00d7\u00a3\u00e5\u00a2B\u00bbQ\u00d2G\u00e4\u0002\u00c8\u00f0\u0006T\u0096\u008c\u00a9\u0081\u008d\u00d1\u00e4\u00eb\u00e5\u009c\u0010jW/\u00fa\u00c4\u00edz\u00ab\u0000\u0084\u0018h\u00c7\u00c6\u0003\u00f6 \u00cb\u000f\u00da\u0001\u009c(9\u0085\u00ff\u0080_\u001f\u00cfT^\u00ae\u00f9\u00d4\u0013%8\u008bxb}P$OB\u0090\u00f9\u00c3 \u0018\u00b9\u0003M\u009b\u0099\u0086\u00bb\u00b3\u00d74\u00d6\u008a\u00af\u00c1[\u0099\u00e39\u00ccUv*+\u00e7w\u00e7\u0090\u00ad\u0017\u00d0K\u0018\u00a8\u009aL=\u00e2\u00cb/'\u00e9\u00dd O\u00e5\u00f0\u00bcC^\u00a0\u001el\u00ba\u00e2\u0084bH>\u00ef.\u00e1w\u00d5!\u00ce\u00e0\u00d5\u00ef\u00fc\u0098\u00e7\u0013\u001d\u00f1G_\u00ce=^-N-\u0085\u00012\u00bd\u0000,6q\u0086\u00e5\u00e5\u009e\u0000xm\u0080\u0016>]\u00cb\u00d5\u00f2\u00fb\u00b2\u008d\u0013I\u009dR\u00cf\u0004\u00f2\b\u00cd\u009d/\u00b3\u0085\u00ce\u001e\u0099<\u00ed\u00ae\u00a9\u001e}\u0010\u00c6m\u001aDVu\u00f1\u0083?\u00bc\u00e4\u00a9o\n\u0011\u001d\u00a8\u00e5`\u00ca\u001e\u0015\u00d1\u009c\u00e8\u0002\u00bc\u008bd\u001c\u00cf\u00ec\u00f7\u00a2\u00a0\u009a\u000f$\u00a9\u0082\u0084x\u0086\u00ed\u008e\u00ddA\u0019;\u00c0\u00b3\u00d2[NJh\u00f9\u00ba\u0084\\_\u00ae*\u00ae\u0095\u00e8P\u001b2^\u0092\u00b3\u007f\u00d87\u00d3\u0013\u00ce\u000e\u001e\u00d0\u00f1\u001aW\u00e6\u0080\u00e0\"\u00ff\u009d}\u009dF\u001d\u008c3\u00a3\u00ddq\u00dcK\u001e\u008e\u00e1\u00df\u00f9#\u00e15O\u00aaI\u00f9 \u00ces\u00be\u00bf\u0085\u009d|-d=\u00ff\u000b\u009f\u0083\u0007\u00ac\u00eb\u00b7\u001bR,\u0011\u00fbC\u00961!\u00b2\u0004\u0006\u00f0]\u00d3\u0015t$X\u00d6\u00e1\u0013\u00e8\u00a0\u0093\u00a2\u009d\u0091\u00a5\u00e35\u0019\u00e2.\u00e6\u009b\u00e7\u0098 \u001a\u001b\u0007\u00bb&\u00baqbFf\u0012\u00f3p\u00eb\u0010\u0087Uy\u00db\u00cd\u00b7r\u001e{\u001b\u0017\u00be\u00f1\u00dc\u00a0\u008c";
                        var19_6 = "\u008dEyc~\u00c5Op \u00ca\u0081\u008e\u0082\u00c7\u00d3\u00b6\u0010Mj\u00af\u00e1\u00cd\u0000is\u00a9\u00f4\u00ff,C|\u00a1\u00c1@\u00bb`\u00cf\u0017I.\u0006pv\u00fa\u00d9\u009a\u0090\u0081\u0087\u00aa\u00d5!i\u0014\u00de\u00d0\u001b\u00c9\u00b8}\u00c9\u0093\u00c7S\u000f\u00d0~\u00dcm\u0016\u009b\u00cc\u0082%b\u0096\u00e0\u009a\u00b2\u00afAv\u00cf\u0016\u0096\u00de<n\"^v\u0093\u00c7p\u001aW\u00c4t\u0010\u000f\u00b3\u00981gp\u00f7\u0017\u007f\u000b\u00dd\u00ff\u00a1\u0014.\u00b7\u0018M\u009c\u00c5\u0001><\u00f85b\u00cb\u00b9\u00eb\u00db0w\u00fcU\u00a3\u00cc\u00b0\u001c\u00d9\u00ff\u00bb\u0010\u000f^/S\u0094\u000e)\u0018\u0085\\\u00db\u000eb\u008e\u00fe+H\u00ebP\u00e7@\u00f5\"*\u0006\u00ca\u00e9Y\u0090\u0084]\u00af\u00da\u00d36\u00f5\u00e6\u0091\u00f3Ik\u0099\u00e4\u00d2\u00fb-\u00d5=U\u00e5\u00ce\u00dc\u00928~\u0087\u00ed\u0006\u0095\u00e1\u00b3\u009a\u00b7u\u00e2\u00af\u00d2w&\u0081\u0016{P\u00c0\u0012k\u00a1\u00f5\u009f\u00a9\u0082\u00f1\"\u008d\b\u008e\u00a7\u0013\u00b9\u0010\u00a3F\u00dc\u00f3\u00de\u00c7\u00b9\u00bb\u008a\u009a\u00ceK\u00fc\r\u00f9\u00c2 I[y\u00ea\u00e28GKBr+Mb\u00b51\u00f9\u00d6\u00d5\u0089\u00bc\u00aeC>\u00fe\u001fmn\u0019\u0092\u00d1\u0081D\u0010H\u00e2\u009d\u00d1\u00f2\u0083\u00b4\u0014\u00ab\u000b\u00a2Nn\u00e2\u00e3\u00cc(\u008e\u009e\u00ec\u0083\u0098\u008c}\u00e1\u0091\u008b5A\u00a6\u008c\u00e8\u008b\n:\u009c&\u009f!~\u008b\u00d3\u001alBx\u00e6\u00aa\u00bc\u0002_\u00fc\u00e7\u009d3\u00cf\u0098@\u0086`\u00e8\u0000Q\u00f9%\u0010V\u00cf<P+\u00829L\u00bc\u00f8C\u00ac7\u00ce\nA\u0084T\u001et4\u000f;\u00bb\u0084{T0\u0003\u0092oY\u00e0\u009fG\u00a3\u0010\u0004l7)4;\u00e6\u000b\u00c8]\u00c5\u00df\u00ec?1Q\u0080\u00ea\u00a0H\u00ees\u00fdm\u00bf\u00faXZ\u00f6\u00ad_\u001f\u00b7t\u00c8\u00a5\u00d6\u00e16\u00d3f\u00d7\u0000\u00c4!\u0083i\u0014S&$?KW54\u0018\r\rKb\u00ef\u008d\u0089^\u001ew\u00b96\u0017\u00fd\u00e0\u00c5{\u0099[C\u0013\u00bb\u000e\u0019\u007f\u00a7<%\u00e3\u001e\u00e1\u0084\u00bc\u00d8)0\u00deH\u0015 dC\u00af}\u0014\u00a2\u0012\u00e1\u0018\u00deO\u00a9y \u000e>\u00b6@E\u0010\u00ebo\u00f9j\u00b73\u00a7{y\u00bb\u00ed&\u00bf50\u009c\u00de\u00a0R\u00df<\f\u0017\u008aPO\u00b0\u0015\u00ac\u00f9\u00bc\u00a3\u00d5y\u00d8\u00e9\u00d9?\u00a4\\X\u00ca~\u00ac/\u0014,k\u00b2\u00ecC\u0003~D\u00f8 t\u00aen\u00a6g\u001f\u00d0 \u00d3\u0086\u00fc\u0004\u0087\u001eof\u00c0\u0086\u0013\u00da\u001bGq\u0080\u00a3q\u0082d\u00d35\u00bc!\u00b1\u00de\u00e5\u00b3\u00cf\u00c4`uw\u00eeg\u00cdR\\\u00be\u0096\u0003 \u00f5\u00b4\u000e]\u00b6R\u0086\u00b8[jt\r\u0098j\u00b0\u0016!\u0087\u00d98\u00caHA\u00ce\u00d3#\u00b9(a'4p\u0018\u00d7\u00e0k(\u0085\u00fe\u0019u.03e\u00a4\u00edq,\u001a\u00b0\u009cL3\u0012\u00b8\u009b8\u00e1L\u00d4-\u009e\u00af\u0093\u008d\u00c3:N\u00ban\u00cc\u00f5wz\nk\u00d9\u00a4l\r\u00afk6\u008c_\u00e7B\u00c6G\u00e55\u000f\"\u0082\u00135\u008a\u000bC\u00f8e\u0002\u0012j\u00b55\u00da-\u00af\u0001\u0081\u00f8\u00edP\u0081\u00a4\u00b5Lv\u00e2#\u0093\u00d9\u00beU\r\u00f2\nHK\u0007!\u00fd\u008b\u00c7\u00b7\u009c7\u0091\u00d9\u00ec\u000e\u00da\u0083\u0087\u00ee\bg\u0083N\u0086\u00f1\u008dK\u00b9`C\u000eLJ\u008fIL%'\u00ea\u0004i?\u00ed\b\u00a1\u00c3\u00d8\u00a9\u009c\u00b5\u007f\u00f0\u00dc\u00a8u\u008c\u00ee\u0098\u009d\u008f\u00a7\u00cd\u00fcD[\u0090\u00fe0\u00e9]\u0001j&H\u00f9\u00b0GDqg\u00a8\u00b0\u0086\u00d5\u00b0\u00a4~\u009a\u00fe\u00ff\u0002\u0088\u00ac\u00b3\u00e4\u00a4\u009e\u00cf:\u0011K\u00f71\u00a5w\u008a)~{\u00dd\u0014`z\u0097\u00b0\u00af\u0010\u00a6W\u008e6\u00f3\u0018[\u00dau\u00cc\u000b+\u00ad_\u00e4\u0006X\u009fy=\u0087{\u00eb\u00a7c>\u009ew\u0005\u00e1\u000f<\u0088L\u0090\u0017|qo\u00e8Ez\u00d1\u00b3L\u001aC\u0007\u00a8\u00cb\r:\u00e20\u00cap\u00cc\u00a7\u00ef\u00c8p\b\u00e9HQ\u00e6nv\u00e96\u00d4\u001fV\u00f5\u00be\u00d7\r\u00c0\u0085\u00baqe\u0082\u00be\u00cf\u008a\u001bHBL\u0092\u00f3I)\u00cf?\u00eb\u00fd\u001a3\u00a9Sx\u0003) \u0007\u0098\u009b\u00d5\u0082\u0012\u0081P\bN\u00e3y\u0083\u00c0,e\u00be\u00f2n\u00d0\u00ea#\u00baS\u0019\u00fb\u00dc\u00c6Ta!\u00a2\u0018\u0018JT\u00f8|\u00a0\u00f6\u0094\u00107\u00ba=\u00f7\u00d2-\u008f\u0002\u00b0\u00e6\u0007\u00bf\u00f5\u009d\u0080 p\u00e2\u00e6\u00cb\u0092\u00c7n\u00d7\u00a3\u00e5\u00a2B\u00bbQ\u00d2G\u00e4\u0002\u00c8\u00f0\u0006T\u0096\u008c\u00a9\u0081\u008d\u00d1\u00e4\u00eb\u00e5\u009c\u0010jW/\u00fa\u00c4\u00edz\u00ab\u0000\u0084\u0018h\u00c7\u00c6\u0003\u00f6 \u00cb\u000f\u00da\u0001\u009c(9\u0085\u00ff\u0080_\u001f\u00cfT^\u00ae\u00f9\u00d4\u0013%8\u008bxb}P$OB\u0090\u00f9\u00c3 \u0018\u00b9\u0003M\u009b\u0099\u0086\u00bb\u00b3\u00d74\u00d6\u008a\u00af\u00c1[\u0099\u00e39\u00ccUv*+\u00e7w\u00e7\u0090\u00ad\u0017\u00d0K\u0018\u00a8\u009aL=\u00e2\u00cb/'\u00e9\u00dd O\u00e5\u00f0\u00bcC^\u00a0\u001el\u00ba\u00e2\u0084bH>\u00ef.\u00e1w\u00d5!\u00ce\u00e0\u00d5\u00ef\u00fc\u0098\u00e7\u0013\u001d\u00f1G_\u00ce=^-N-\u0085\u00012\u00bd\u0000,6q\u0086\u00e5\u00e5\u009e\u0000xm\u0080\u0016>]\u00cb\u00d5\u00f2\u00fb\u00b2\u008d\u0013I\u009dR\u00cf\u0004\u00f2\b\u00cd\u009d/\u00b3\u0085\u00ce\u001e\u0099<\u00ed\u00ae\u00a9\u001e}\u0010\u00c6m\u001aDVu\u00f1\u0083?\u00bc\u00e4\u00a9o\n\u0011\u001d\u00a8\u00e5`\u00ca\u001e\u0015\u00d1\u009c\u00e8\u0002\u00bc\u008bd\u001c\u00cf\u00ec\u00f7\u00a2\u00a0\u009a\u000f$\u00a9\u0082\u0084x\u0086\u00ed\u008e\u00ddA\u0019;\u00c0\u00b3\u00d2[NJh\u00f9\u00ba\u0084\\_\u00ae*\u00ae\u0095\u00e8P\u001b2^\u0092\u00b3\u007f\u00d87\u00d3\u0013\u00ce\u000e\u001e\u00d0\u00f1\u001aW\u00e6\u0080\u00e0\"\u00ff\u009d}\u009dF\u001d\u008c3\u00a3\u00ddq\u00dcK\u001e\u008e\u00e1\u00df\u00f9#\u00e15O\u00aaI\u00f9 \u00ces\u00be\u00bf\u0085\u009d|-d=\u00ff\u000b\u009f\u0083\u0007\u00ac\u00eb\u00b7\u001bR,\u0011\u00fbC\u00961!\u00b2\u0004\u0006\u00f0]\u00d3\u0015t$X\u00d6\u00e1\u0013\u00e8\u00a0\u0093\u00a2\u009d\u0091\u00a5\u00e35\u0019\u00e2.\u00e6\u009b\u00e7\u0098 \u001a\u001b\u0007\u00bb&\u00baqbFf\u0012\u00f3p\u00eb\u0010\u0087Uy\u00db\u00cd\u00b7r\u001e{\u001b\u0017\u00be\u00f1\u00dc\u00a0\u008c".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = AutoEXP.calcString_356(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u000b\u00a1\u00d6\u00d3\u00c7\u00e6#\u00c1l* \f\u00b9\u00adO\u00beP\u0015\u00a3H(6\u00f2~\u00ef\u00c3\u0099\u0010\u00d5)\u00edBVPOX\u009b\u0003`\u0081Aqr\u00ba\"\u00f2\u008a\u0088\u0090\u0083\u008f\u009a\u00f6\u00d6<\u00c3z\u00e44\u009a|w0\u000f\u00a1\u00bc\u000b\u00e9Sh\u00d9\u00f3\u00d8n\u0094\u0097S\\\u00d8\u0018$\u0091?\u00d3\u00c3$t1\u0080\u001f\u00d1\u00a8\u001b\u008e)\u0083n";
                            var19_6 = "\u000b\u00a1\u00d6\u00d3\u00c7\u00e6#\u00c1l* \f\u00b9\u00adO\u00beP\u0015\u00a3H(6\u00f2~\u00ef\u00c3\u0099\u0010\u00d5)\u00edBVPOX\u009b\u0003`\u0081Aqr\u00ba\"\u00f2\u008a\u0088\u0090\u0083\u008f\u009a\u00f6\u00d6<\u00c3z\u00e44\u009a|w0\u000f\u00a1\u00bc\u000b\u00e9Sh\u00d9\u00f3\u00d8n\u0094\u0097S\\\u00d8\u0018$\u0091?\u00d3\u00c3$t1\u0080\u001f\u00d1\u00a8\u001b\u008e)\u0083n".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = AutoEXP.calcString_356(var21_9).intern();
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
                AutoEXP.listOfString = var20_3;
                AutoEXP.listOfString_1 = new String[35];
                AutoEXP.map_2 = new HashMap<K, V>(13);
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
                var6_12 = new long[14];
                var3_13 = 0;
                var4_14 = "\u00f4=Dz\u00c3,y\u0093xy\u00f1=\u00fd\u007f\u00b5\u00f7b\u001b\u00e6!\u00ecj\u00d9b\u00b2\u0080\u0097\u00831\u00a8\u0012\u00fa^F\u00daC\u0019\u008b/jWf\u0014t\u00de\u0091|f6'y^\u00ef\u0086\u0002\u00c0\u00ba0\u00c88x\u0096\u007f{\t\u0007\f:\u0088\u00f2\u00c4tm\u0099\u0081\u00e31\u00e1\u001fo\u00d3\u00bfZ\u00c7(\":\u00acD\u00f1\u000f=\u0002\u00e6\u00b7\u008a";
                var5_15 = "\u00f4=Dz\u00c3,y\u0093xy\u00f1=\u00fd\u007f\u00b5\u00f7b\u001b\u00e6!\u00ecj\u00d9b\u00b2\u0080\u0097\u00831\u00a8\u0012\u00fa^F\u00daC\u0019\u008b/jWf\u0014t\u00de\u0091|f6'y^\u00ef\u0086\u0002\u00c0\u00ba0\u00c88x\u0096\u007f{\t\u0007\f:\u0088\u00f2\u00c4tm\u0099\u0081\u00e31\u00e1\u001fo\u00d3\u00bfZ\u00c7(\":\u00acD\u00f1\u000f=\u0002\u00e6\u00b7\u008a".length();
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
                    var4_14 = "\u0012\u00aa#b\u0019\u00f9\u008b-\u00fd\u00e9\u0007\r\u00e2q\u00b9\u0007";
                    var5_15 = "\u0012\u00aa#b\u0019\u00f9\u008b-\u00fd\u00e9\u0007\r\u00e2q\u00b9\u0007".length();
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
        AutoEXP.listOfLong = var6_12;
        AutoEXP.listOfInteger = new Integer[14];
        AutoEXP.listOfString[0] = "\u00ed%\u00e6Y/,\u009a\u00eb";
        AutoEXP.listOfString[1] = "\u008d\u00ec\u00e1\n\u00e4\u008a+\u00c1";
        AutoEXP.listOfString[4] = "[\u00c2\u009f%+6,\u00a3\"\u00d8k\u00c4\u009fk!\u00be";
        AutoEXP.listOfString[5] = "\u00dc\u00e5\u00f8i\u009d\u0092S.";
        AutoEXP.listOfString[30] = "\u009ey\u00fa1\u00f2f\u00b4\u00c8";
        AutoEXP.listOfString[33] = "\u00d8\u00a4\u0089Nw/L\u00d0";
        AutoEXP.listOfString[34] = "%Q\u00c8\u00e0\u00b3\u0086\u009d\u008e\u0094t4|p \u00a1\u00cd2?\u00eb\u00c0\u0086+[}\u00a5L!\u0085\u0090'+y\u00a7c\u0092\u00e8\u00b4\u00a8\u00d1\u00ce\u00a4\u00d4v,u`lK";
        AutoEXP.listOfString_2[13] = "java/lang/Boolean";
        AutoEXP.listOfString_2[17] = "java/lang/Integer";
        AutoEXP.listOfString_2[25] = "java/lang/Float";
        AutoEXP.listOfString_2[28] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_230(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_356(byte[] byArray) {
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

    private static String calcString_357(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3687;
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
            AutoEXP.listOfString_1[n2] = AutoEXP.calcString_356(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_552(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoEXP.calcString_357(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_613(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_551(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6A0F;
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
            AutoEXP.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_552(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoEXP.calcInt_551(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_614(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_553(long l, long l2) {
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
            case 0 -> 14;
            case 1 -> 58;
            case 2 -> 55;
            case 3 -> 8;
            case 4 -> 35;
            case 5 -> 63;
            case 6 -> 6;
            case 7 -> 50;
            case 8 -> 59;
            case 9 -> 2;
            case 10 -> 4;
            case 11 -> 29;
            case 12 -> 38;
            case 13 -> 39;
            case 14 -> 9;
            case 15 -> 46;
            case 16 -> 25;
            case 17 -> 28;
            case 18 -> 61;
            case 19 -> 21;
            case 20 -> 44;
            case 21 -> 57;
            case 22 -> 31;
            case 23 -> 0;
            case 24 -> 24;
            case 25 -> 26;
            case 26 -> 20;
            case 27 -> 41;
            case 28 -> 36;
            case 29 -> 19;
            case 30 -> 32;
            case 31 -> 34;
            case 32 -> 13;
            case 33 -> 48;
            case 34 -> 30;
            case 35 -> 62;
            case 36 -> 43;
            case 37 -> 11;
            case 38 -> 51;
            case 39 -> 47;
            case 40 -> 18;
            case 41 -> 60;
            case 42 -> 7;
            case 43 -> 37;
            case 44 -> 33;
            case 45 -> 53;
            case 46 -> 40;
            case 47 -> 16;
            case 48 -> 49;
            case 49 -> 5;
            case 50 -> 3;
            case 51 -> 27;
            case 52 -> 22;
            case 53 -> 1;
            case 54 -> 17;
            case 55 -> 54;
            case 56 -> 12;
            case 57 -> 42;
            case 58 -> 45;
            case 59 -> 23;
            case 60 -> 52;
            case 61 -> 10;
            case 62 -> 56;
            default -> 15;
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
        AutoEXP.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_487() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "&\u0017=Q+\u0013:\r?\r1\u0007*\u000et\u001c5\u000f,\u000b.Q0\u000b9\tt\u0115";
        objectArray[1] = "WO?>%GWO(b)HM\u0004(|)]Juz%y";
        objectArray[2] = "$:\u0000N4)8 \u0002\u0012.=(#I\u0003*5.&\u0013N/1;$I\u01cd";
        objectArray[3] = "6N";
        objectArray[4] = "\u0000<#'\u00144\u001c&!{\u000e \f%jj\t3\n`7l\u00125\u0006 #'$.\u0000\"!h\b\u0012\n:0`\b&";
        objectArray[5] = "6\u0006##~S6\u00064\u007fr\\,M4arI+<d<#";
        objectArray[6] = "18]>-\\18Jb!S+sJ|!F,\u0002\u001e$v";
        objectArray[7] = "\u0013p\f\u0011Yx\u000fj\u000eMCl\u001fiE\\D\u007f\u0019,\u0018Z_y\u0015l\f\u0011xh\bv\u0002QL";
        objectArray[8] = "\u0005M|\u000bA)\u000eBmD '\u0005Ii\u001e";
        objectArray[9] = "\u0006b0\u007foX\u0006b'#cW\u001c)'=cB\u001bXuf;\b";
        objectArray[10] = "|S6A8\u001db[,\u000e_\u001cs@!Ty\u001a";
        objectArray[11] = "KtpA^4Wnr\u001dD Gm9\fC3A(d\nX5MhpAb4Idr\u001d\u007f$Pr~\u0001K";
        objectArray[12] = "HdC\u001d\u0017\u007fVlYRucQq";
        objectArray[13] = Boolean.TYPE;
        AutoEXP.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = "R);Mv2Y&*\u0002\u001a1W$(M6";
        objectArray[15] = "JqtV}qTyn\u0019\u0002qEeg";
        objectArray[16] = "Rd^9\u001fXLlDvWXVf\\1^C\u0016UZ=UD[d\\=";
        objectArray[17] = Integer.TYPE;
        AutoEXP.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "QtC+e\u0005O|Yd\u0006\u0011K";
        objectArray[19] = "YcjT\\_Yc}\bPPC(}\u0016PEDY/I\u0001\u0002";
        objectArray[20] = "C{>'\\qC{){P~Y0)ePk^As:\u0002)";
        objectArray[21] = "\u0016\u00131/\u007fN\n\t3seZ\u001a\nxbaR\u001c\u000f\"/lK\u0010O#udW\nO\u0001n\u007fW\u001d4\"haH";
        objectArray[22] = "HqI6~\u0010Hq^jr\u001fR:^tr\nUK\f**N";
        objectArray[23] = "Tx$P%\fHb&\f?\u0018Xam\u001d;\u0010^d7P6\tR$6\n>\u0015H$\n\u0010!\u001cU~,\f.,Oc/\r";
        objectArray[24] = "=~VE[\n=~A\u0019W\u0005'5A\u0007W\u0010 D\u001bX\u0005W";
        objectArray[25] = Float.TYPE;
        AutoEXP.listOfString_2[25] = "java/lang/Float";
        objectArray[26] = " \u0011n}\u007f<+\u001e\u007f2\u0017<%\u0011l";
        objectArray[27] = "r\u000e2}2Fn\u00140!(R~\u0017{0,Zx\u0012!}!CtR\u0012?/Q|\u0010&";
        objectArray[28] = Void.TYPE;
        AutoEXP.listOfString_2[28] = "java/lang/Void";
        objectArray[29] = "=${|%\r!>y ?\u00191=218\n7xi&>\u0014!xL3>\n";
        objectArray[30] = " 5\u0014\u0000\u000fP+:\u0005OrH8=\f\u0006";
        objectArray[31] = "W^h\u0002gFKDj^}R[G!OyZ]B{\u0002|^H@!\u01c6";
        objectArray[32] = ">\u0015\u0000>^+\u0017,\u001c$\\w\r8\f'\u0017f\n+\nbJ`\u0011-\u0006\"^+6<\u001b8Pk\u0002b";
        objectArray[33] = "nPBEKze_S\n,xpTSA\u0017";
        objectArray[34] = "\u001e5RvBc\u0002/P*Xw\u0012,\u001b;\\\u007f\u0014)AvQf\u0018iS=Qb\u00045Pv]y\u00152Y=\u001e[\u001e#@4UU\u00103P?_d\b";
        objectArray[35] = "\u0013\u0011[v\u0005A\r\u0019A9MA\u0017\u0013Y~DZW2BxGQ\u0018\u001e~b[D\u0015\u0019He";
        objectArray[36] = "\t6&\u0014\u001f\u0015\u0015,$H\u0005\u0001\u0005/oY\u0001\t\u0003*5\u0014\f\u0010\u000fj'_\f\u0014\u00136$\u0014\u0000\u000f\u00021-_C-\t 4V\b";
        objectArray[37] = "Ub\u000e\f\\\u0010|[\u0012\u0016^LfO\u0002\u0015\u0015]a\\\u0004PH[zZ\b\u0010\\\u0010]K\u0015\nRPi\u0015";
        objectArray[38] = "xxI\u001cq\fdbK@k\u0018ta\u0000Ql\u000br$]Ww\r~dI\u001cF\u0017bg}Ww\r~dI";
        objectArray[39] = "kW6n\"vwM428bgN\u007f#<jaK%n\u040f";
        objectArray[40] = "@w9J*o\\m;\u00160{Lnp\u00074sJk*J1w_ip\u01cc";
        objectArray[41] = ">\u0005n4\f\u0013\"\u001flh\u0016\u00072\u001c'y\u0012\u000f4\u0019}4\u001f\u00168Yzc\r\u00124\u001a'S8\u000f4\u001bmH\u001b\u00018\u0004}h\u0007B\u0010\u0014j\u007f\r\u0015>\u0005";
        objectArray[42] = "\b\u0001s\tdC\u0014\u001bqU~W\u0004\u0018:DyD\u0002]uI\u007f[\u0006\u0007}Hx\u0018&\u001d}JwB\u000e\u001cz";
        objectArray[43] = "\u001e\u0015q\n\bn\u0002\u000fsV\u0012z\u0012\f8G\u0015i\u0014IcP\u0013w\u0002IBM\u0017~\u0003";
        objectArray[44] = ".\f,o0i%\u0003= Lp*\u0003;lr`";
        objectArray[45] = "V2\u001d8\u001c\u0012J(\u001fd\u0006\u0006Z+Tu\u0002\u000e\\.\u000e8\u000f\u0017Pn\u001f`\u000b\tM3Tu\u0002\u000e\\.\u000e8+\u0011\\.\u000eC\u001e\u0003X4\u001f";
        objectArray[46] = "\t\u0016+5,\u0006\u0015\f)i6\u0012\u0005\u000fbx2\u001a\u0003\n857\u001e\u0016\bb\u03e4";
        objectArray[47] = "vp";
        objectArray[48] = "/E\u001272 /E\u0005k>/5\u000e\u0005u>:2\u007fW.f{";
        objectArray[49] = "A\u0003{9\u007f9A\u0003les6[Hl{s#\\99$$";
        objectArray[50] = "\u001aDy\u001eR\f\u0006^{BH\u0018\u0016]0SL\u0010\u0010Xj\u001eA\t\u001c\u0018kDI\u0015\u0006\u0018WDE\u0014 Bw\\S";
        objectArray[51] = "\u0014fc=MR\u0014ftaA]\u000e-t\u007fAH\t\\&%\u0015\f";
        objectArray[52] = "L,G6T8L,PjX7VgPtX\"Q\u0016\u0002*\u000fi";
        objectArray[53] = "dv`\u001d,7dvwA 8~=w_ -yL%\u0001wg";
        objectArray[54] = "C.1|_\u0004C.& S\u000bYe&>S\u001e^\u0014wa\u0001U";
        objectArray[55] = "\u001cY%\u000fyJ\u001cY2SuE\u0006\u00122MuP\u0001c`\u0019-\u0010";
        objectArray[56] = "\u00024Y\u0006\t\u0011\u00024NZ\u0005\u001e\u0018\u007fND\u0005\u000b\u001f\u000e\u0018\u001bVI";
        objectArray[57] = "9n\u0001\u0005\u0002+%t\u0003Y\u0018?5wHH\u001f,32\u0003]\u00150\"2\u0015_\u00119325_\u001193";
        objectArray[58] = "&BZ&\"z:XXz8n*[\u0013k?},\u001eSg$f/Y^i$f&^\u0013F?{ VTk1{ _S\\)\u007f,";
        objectArray[59] = "[\u0016P\u001d9\u0015[\u0016GA5\u001aA]G_5\u000fF,\u0015\u000bdN";
        objectArray[60] = "Tn)z>0Ht+&$$Xw`7 ,^r:z-5R2(1-1Nn+z!*_i\"1b\u0011T{)8)$Yp+\u0019#!Np+";
        objectArray[61] = "q%7{pXm?5'jL}<~6nD{9${c]wy#,qY{:~\u001cPBj6$<mCS6>4eHl";
        objectArray[62] = "\u0019<\u0010fZ_/\u0019\u0010fM\u0003#\u0016\n-M\u001d#\u0003\r\\\u001fBrDE";
        objectArray[63] = "\u000f\u0006U\u001ba\"\u0013\u001cWG{6\u0003\u001f\u001cV\u007f>\u0005\u001aF\u001b\u0165";
        objectArray[64] = ")(`_Py52b\u0003Jm%1)\u0012Ne#4s_C|/tb\u0007Gb2))\u0001Nm??u_gz#4s!Nm??u$Rh'.b";
        objectArray[65] = "~\rv&VXb\u0017tzLLr\u0014?kHDt\u0011e&E]xQC}WEt\rYiGFP/X";
        objectArray[66] = "\u0010-8m]T\u001b\")\":L\u001f>/n\u001f]";
        objectArray[67] = "FE\u0000\"zZFE\u0017~vU\\\u000e\u0017`v@[\u007fB?/";
        objectArray[68] = "cH[K@ScHL\u0017L\\y\u0003L\tLI~r\u001eR\u001f\t";
        objectArray[69] = "\u0005|G=od\u0005|Pack\u001f7P\u007fc~\u0018F\u0002$18";
        objectArray[70] = "\tV)\u0017F0\u0015L+K\\$\u0005O`ZX,\u0003J:\u0017U5\u000f\n;M])\u0015\n\rQU13P'UG";
        objectArray[71] = "\u001f~\u000bbp=\u0001v\u0011-\u0013)\u0005;8m*:\f";
        objectArray[72] = "9FW\u000f\"#'NM@_3'";
        objectArray[73] = "\u0001\u0005.F?0\u001d\u001f,\u001a%$\r\u001cg\u000b!,\u000b\u0019=F$(\u001e\u001bg\u0277";
        objectArray[74] = ",c4o\u0007I,b+/h\u050aS\"u%PJ2h/rP";
        objectArray[75] = "qV\u001e\u0000\u007f\u0013/Q\u000e\u001d\u001aQa\u0000\u0014;~Mb\u0012l\u000b*U\"P\u000b\u0000jUpi\u0007Pe\u0016'\u000e\f\u0010eD\u001e\nU_uHw\u0005\u0013[b*";
        objectArray[76] = "@XD\u0011N\u0004\u0007L\u001aF+R\u0010F|\u0007A`\u0011V[\u001bMT\u0007*^CEG\u0019DM\u0011D\\|I\u001eEDY\u0015FXAS;";
        objectArray[77] = "X^R\u001e\t7KE\u0012}\u0536]\fCE\u0005K\"_D@\u001b";
        objectArray[78] = "\u0019t52_@\u000f|:o%28U\u001a\u0019yy\u0019t52_@\u000f|:o";
        objectArray[79] = "5\u0010\u0000m-/\"\u001a@'\u001c(8\bDlG(\"t\u0007p~.>\u0010A|l,5t";
        objectArray[80] = "%:mR\u0004%*2d\u0006:zv%j\u0005VH$h5X:!x>:\\\u0000.p7nb";
        objectArray[81] = "\u0007+NgU\u0015Y,^z0C\u0005h}{]I#sAaL,\u0018e\u0005j\u000b\u0015\u000f,G80\u001dV)S~JV\u0001sQ\u0007\u0001\u0012U{E}JE\u000fy<l\u0000ST-[g@S\u0006\u0014";
        objectArray[82] = "\u0014q7\u0019\u0005K\u0012{g\u001e\u00040Hv'\u0003S\\z$eZ\r0F+$_\rWMk$\r4\tFua\u001aL_\u0012e%\u00134";
        objectArray[83] = "}B\u0018\u0016RR#E\b\u000b7\u0010\u007f\u0001*\u0011K\u0001{\u00071\u0012P\u0017\u0012\u0016Z\t\u000bRu\u001d\u001a\tYkqDU\u0019U\u0002~\u0002Q\u000e7";
        objectArray[84] = "h\u0015\u00119\u0018OdB\u0015b(Raa\t*TIs,S8O\u0003$\u0016\\0FW\u001a\u001dSfGJ`V\u0004<E3";
        objectArray[85] = "I\u0014M'\u0018Z\u0012\u0000P #\b\u001f\fO5J\u0004&\u0002O%NbIU\u00167Z\u0018\u0002\u0002L5#";
        objectArray[86] = "0/X|$\u000eep\u0004x\u001d\u01e9\t>\u0003$%\thtYs%s";
        objectArray[87] = "qQ`(\f;bJ K\u0170QsPe{Fkg^w!";
        objectArray[88] = "\u00125y(kl\u0006;krS1\u0015;lbSk\u001f0>f\"9\u0003+c\u0018bhF:xb)?\u001c8\u0001";
        objectArray[89] = "\u0016=ltL#\u0005&,\u0017\u04acIFlkk]9\u0002&iw";
        objectArray[90] = "\u0005(\u000b)<\u001e\u00163KJ\u04batWp\ru\"L\u00152O*$t";
        objectArray[91] = "qU\u0010\u0001\th5B\u0006\u0006v| @\u001a\u000f\u001aNs\u0005CXvu,\u0002\u0010V\b!<\u0001\u001dhHz*\fDRGr#Xz";
        objectArray[92] = "Mm;\u001f\n\"Be2K4}\u001er<HXON1l\u0015\n\u0018\u001edf\u001e\t`C~#D4)M33VNb\u001ai1/";
        objectArray[93] = "AN\u001f@\u0019\u007f\u001f\u000f\t\rG\u0006\u0016\u0015\u001b\u0014\u0012QIMNI~?B\u0006G\r\u0015v\u0006J\u0016\u0016";
        objectArray[94] = "\u00110\u001a{52\u000e:Tq\f!\f+E0T4\u0016;K'\f6]?\u001ark=\u001d?HK=cP/_1v4\n-&";
        objectArray[95] = "\u001c&):'E\u000f=iY\u011c/Lw.%6_\b=,9";
        objectArray[96] = "\u0017ZI\t\t\u0018LNT\u000e2^OAR\u001buN&\u0014\u0011K]Y\\_F\u0011_ \u0017ZI\t\t\u0018LNT\u000e2";
        objectArray[97] = "_3U5cGMjQ#\u0011S_(\u007f:m]N5_'J[H(_0\u0011RT&J'tN\r,\u000b\\{FK=\r5n\u0004^k2l\u007f^\u000e2M1.\r^T";
        objectArray[98] = "HWE[eoJU\u0005Y \u000e\u0016\u0011\u0014\u0000;g\u0015k\u0013Q\"2H\f\u0018\u0011\"`q";
        objectArray[99] = "y{\u0014u\"\u0006}'\u0017~#~.\"\u0014v\u007f)}sA\"\u0013Gx.\u001e#kC$-\u0015\"";
        objectArray[100] = "R\u001dE\u0001\t.S\u001bF\u0017EQ\u0005@W\u0015Y\u0006[\u001b\nN5!\u001a\u0018WJ\f6SZ\u0005";
        objectArray[101] = "L>N|G\fJ<]g@2\td\\iF_u`\n9MP\u001coL=Z2";
        objectArray[102] = "Wg\u007f\u00025M[0{Y\u0005^H\"O\u001d\u007fXO?g\u0001y@%``\u00075\u000f\u001foh\u000ea1E!?\u0000aNYg~\u0003\u0005";
        objectArray[103] = "\u0016rU\fmi\tw\u0013\u0001\u0007z\t\u0006\r\u001f{jrzVZhb\b1\u0001\u0000j\u001b";
        objectArray[104] = "/9G\r\u007fM9yM\u0016\u000eX/%<\u00077\u001d=!U\bq\u0019*C";
        objectArray[105] = "EpHP8Y\u0011`K]\u0006Y@u\u000bW}'\u0010.M\u0004\u007f\u0017E+\u000bK9'";
        objectArray[106] = "$\u001c\\\r\u007f\u0014:\u0012\u000fJE\u03a6^\u000f[[}T$\u0011U\b:";
        objectArray[107] = "`\u0010\u000b_D\u0011o\u0018\u0002\u000bzN3\u000f\f\b\u0016|aBSTz\u0015=\u0014\\Q@\u001a5\u001d\boDH9CRUK@0\u0017l^D\u00161\n\u0016\u0015\u0013L3s";
        objectArray[108] = "as\b5YTs,Kz;\u0000\u0002)\u0000wPFp6\u00051],ft\u0004!Q^yqB,;";
        objectArray[109] = "7PP|-5(U\u0016qG9:\r\u0010z\u0000)ST\trx9\"\u0006\u0015i%G7PP|-5(U\u0016qG";
        objectArray[110] = "\u0004';menFey2cVXs<2n:j'xj6j='y)6:\u0005e;ki<=";
        objectArray[111] = "pfEdVw$j]8TM&g]W@)4g!4M(vtPfQ3+\n";
        objectArray[112] = "S=pB@B@&0!\u0575(\u0003lw]QXG&uA";
        objectArray[113] = "6\u0001l\u0005\u0015'%\u001a,f\u01e4MfPk\u001a\u0004=\"\u001ai\u0006";
        objectArray[114] = "@uC2\u000b(\u0019p\u001edv<\u00129_\nK>\u001av]{\u0019\"\u0001+#";
        objectArray[115] = "u\u000ey\t`\bs\u000e&\u001c<7#S`5~^#S\u001cW>\nv\u0006}U<JtC\u001c";
        objectArray[116] = "{_u]`\u0013/\b5Cgw#J\"Xo\u000b%LO\u001d:\u0017zK=D?J,6";
        objectArray[117] = "\u0016$`\u001f5\u000f\u0002*rE\r^\u001b)qU\rVF{wMdY\u0000\u007f`/";
        objectArray[118] = "h!J@/?{:\n#\u03dfU}\u007fXR4)z'WX]6:\u007fXA49|{O#";
        objectArray[119] = "Nk\t?q Pa\u0015;\fg[i\u0015;ppL]\u0019<p|Pi\u000f@u$Xz\u0011.fvYat#5\"Yd\u001d,s&N\u0006";
        objectArray[120] = "'\u0016\u001a2\u0004wnNI \u0001OqJV\u0002\u00023w[K?\u0003\nwAC7\b5\u001e\u001e\u00145\u001b%lN\u0012;^*\u001e";
        objectArray[121] = "u('7JR,-za7@#o\u0001bG\\J%y2XY0n.hZ ";
        objectArray[122] = "M57]7&\u000b9%_<B\u0015$8L>>\u0013\"U\tk\"L%'Pn\u007f\u001aX";
        objectArray[123] = "\u0005}#|T\u0014\u0016fc\u001f\u0424~\u0004f'v\u0019\u0017\u0011$2 &OP!1f\\\u0004\u0007{3\u001fMN\u0011 gxF\u000e\u0011r^";
        objectArray[124] = "3z\u0015V\u000e\u007f,p[\\7j\"qD\u001a7sv5F\u0004^|01Qf";
        objectArray[125] = "\u0018\"H;]pZ`\nd[HDvOdV$v\"\u000b<\u000fy!p\u0003{\rqF{C{_HJ+L8\b/AkLj1#\u0011d\u000f=V(Qd]\u0004\bqZ$_<J3\u0018{Y\u0004";
        objectArray[126] = ")Jh1E\\p_n,]$\u0122$o!\u0007Zl\\64\u0001Gt";
        objectArray[127] = "^I8\u00144,M\to\u0018KmV\u001c)\u001b\f}?\u0018+J+w@\u0004m\u000b(\u0013^I8\u00144,M\to\u0018K";
        objectArray[128] = "`WH\u001c\u0003\";\u000e\tV]L\u03eegOO\u0005|g]@G\f(YVO\u0011\r5#\u001d\u0018K\u000fL";
        objectArray[129] = "F_7n9y\u001b\u000ed>_o\u001a]Uo;cIO$='x\u00141dlbi\u000fK/;8kv";
        objectArray[130] = "\u0014dRK\\xJcBV9.\u0016'{F],\u0010'MGy&\u00071IQb%\u001c' @\t>GbGKI>\u0015[";
        objectArray[131] = "[ol3a$\u0005h|.\u0004rY,_5zpR,y)uFP7bSh|\n: -<l\t7\u001e84b\biy3tbZP";
        objectArray[132] = "kHIv\bhm[\u001f52ceWDce08\u0003\u001112`n\u0000\u00112J=tEK";
        objectArray[133] = "n:\tD7\nmj\n]te2=NMn\t\u0000j\b\u00165ZWi\u000bV6\to+I\u0014i\u000fWa\f\u0010f\u001c-*[Jde";
        objectArray[134] = ";\u001bNar/4\u0013G5Lph\u0004I6 B:I\u0017iL$;EF(6ol\u001fDQ";
        objectArray[135] = "\u0004>V\r\u0016\u000f\u0017%\u0016n\u031eeToQ\u0012\u0007\u0015\u0010%S\u000e";
        objectArray[136] = "8*8\u000f\u00048zhzP\u0002\u0000d~?P\u000flV*{\bY?\u0001*zKWl9h8\t\bj\u0001*zKWl9h8\t\bj\u0001**\n\u0017fe~}J\ta\u0001";
        objectArray[137] = "#2\u0017\u0015C;%0\u0004\u000eD\u0005{t6\bIj~b\u0006o\u0017;'`\u0013\u0015\\l}bj";
        objectArray[138] = "x\b\u001a\u0010\u00025k\u0013Zs\u02cb_\"WZ\u001c\t%i\u0000\u0000\u001e";
        objectArray[139] = "7c\u0005h\r(3o\t-\u0012PQ\u0016!\u0011!\u0016A_Bk\u001eoc'Fg\u0012*|";
        objectArray[140] = "XFM\f<XK]\ro\u02e72\b\u0017J\u0013-BL]H\u000f";
        objectArray[141] = "MrB?2m\u0019bA2\fvLo\u001c2`D\u001c\"Fn\fw\u0018.\u0017?~h\u001dh\u001aU";
        objectArray[142] = "l\u0001QFK<\u007f\u001a\u0011%\u01b2V7\u000eN\u0019_)j_\u001dI95>_CGP:x[T%";
        objectArray[143] = "Nl&|n(\n{0{\u0011<\u001fy,r}\u000eH9q,,YK<7*}a\t~uu{Y";
        objectArray[144] = "F#\rerfY;YfCzI-I1\u0004j \"\u0004#\u007f=G)D#-\u0004F#\rerfY;YfC";
        objectArray[145] = "V>01G_I;v<-S[cp7jC2l=%\u0011\u0014Ug}%C-V>01G_I;v<-";
        objectArray[146] = "vJ\u0019\ftW(M\t\u0011\u0011\u0000x\u0013\u0007-m\u0003|u\u001b\u001d(\u0003\"L\fTjQ\u0019DUQ~\u0017c\u000f\u0002\u000b|n(KV\u0003h\u0014c\u001c\f\u0001\u0011\u0005)\nWUv\u000ei\n\u0005l";
        objectArray[147] = "`\u0014r\u001ag*$\u0003d\u001d\u0018>1\u0001x\u0014t\fbD\"C\u0018jb@w\nb!5\u001aus";
        objectArray[148] = "w\u0014F0\u0003H0\u0000\u0018gf\u0018&\u001a{2\u0002\n&f\u0018?\u0003H5\u0017J#\u0018\u0015K";
        objectArray[149] = "(\u007fm\u0001\u001ds;d-b\u014e\u0019|bz\u001a_f/e\u007f\u0004";
        objectArray[150] = "\u0018O7\b#-\u000fEwB\u0012,\u0017F`\u0002\u0012$J\u0014f\u001a{+\f\u0010qx";
        objectArray[151] = "\u000erCt?i\u0005nK7Y=ToBe\u000ej\n<\u001f\t(6QsY9#9Xk";
        objectArray[152] = "T=[At7_!S\u0002\u0012c\u000e ZPE4Q}\u0001<+gT$\u0000S(7W=C";
        objectArray[153] = "\n-4{k$W|g+\r:F.,.q<@Ci{mcG10~05:";
        objectArray[154] = "w[CZ\u0018'|TJBgrkBGL\u000b@<\u000f\u001e\u001age`[BJZy7[\u0016+^/kY\u0016SZshR\u0017+^/w[_P\u0001r;XM+";
        objectArray[155] = "\b\n@\u001aw\u001dV\rP\u0007\u0012O\u0003TY\u0019I@\u0000I2\u0011\"[[\fU\u001ab[\t5\u0003D/K\u001eOH\u0013uIgV\u000bE}F\u000eYMAj$";
        objectArray[156] = "B5qb.\u0007Q.1\u0001\u02d3m\u0012dv}?\u001dV.ta";
        objectArray[157] = ">zPb\\`h.@&U\u0018b|B8BtP.\u0000g\u001a\u00189rYh\u001b\"6zP<%";
        objectArray[158] = "\u000f\rJl\r\u0012\u001c\u0016\n\u000f\u018bx\u001d\t\u000bf\u001c\u001a\u0001\u0002U`";
        objectArray[159] = ">10z\u0002L-*p\u0019\u03ca&) q)II6*?#";
        objectArray[160] = "\u0011I\u0006~0l\u000fGU9\n\u018ak[S'kl\u0002]\u0002zn\u0016";
        objectArray[161] = "mtO;vq~o\u000fX\u020c\u001bmtO;vq~o\u000f";
        objectArray[162] = "r+dv\u0013&v\u007ff/*g\u000eq!\"A!|n$dLKj,%t@9u)cy*";
        objectArray[163] = "X\u000bGK&VL\u0005U\u0011\u001e\rJ&Z\u0003b\u001d1Z\u0001Fq\u0015K\u0011V\u001csl";
        objectArray[164] = "\u0019uyU\u000f[\u001d)z^\u000e#N,yVRt\u001d}-\n>\u001a\u0018 s\u0003F\u001eD#x\u0002";
        objectArray[165] = "\\/\u0011OY^O4Q,\u04904\u0006pQCRNM'\u000bA";
        objectArray[166] = "\"jq=\nA<`m9w\u00077a`\u0004\u0010\u0000;im)\u001e\u0000;`jBN@$8a:JL(}~B\u0013Eglf0\f@!a\f!NC5ee.\bG\"\u0007";
        objectArray[167] = "?Gq5\u0018-b\u0016\"e~=bU\u0013bN-3\u0010ti\u000e-a).m\u001bmqX|q\u00000\u000f";
        objectArray[168] = "MjVLz\fZ`\u0016\u0006K\u0005K\u007f3Q7f\u001fc\nW+\u0002Yo\u0018U f";
        objectArray[169] = "Y:a\u0019%\u0002M4sC\u001d@W>}) \\UegXr@N8\u0019";
        objectArray[170] = "WgOmqiD|\u000f\u000e\u018a\u0003\u00076Hr`sC|Jn";
        objectArray[171] = "7\u00136(\u001ckg\u00158m\u0013\u0019sU7?\ntTJ'?\nxiK[oOb1Ac-\r nG[5O&aO2:\t\"v-";
        objectArray[172] = "]O+Q\u00012N\u000f|]~cX\u0019.O dX\u0003*3\u001er\u0000\u001e#L\u00024A\u001dG";
        objectArray[173] = "\u000b\b\u0000)>\u0006OB\u00025]\r]D:41\u001a]^zdcK_A\u0000/4\u0011]8Ae'\nSH\u0005/%\u00160";
        objectArray[174] = "l%R:v\u001eygGlI\u000bk$WSt\u0013c`U\"&\u000fx=+bwJi&Q) \u0010k_";
        objectArray[175] = "Yo'b_1\u00026f(\u0001_\u0178_'hLn\u001d4n,\u0000?\u0006_ 1Yo^e/9P;`4.-\u0002f\u0007?n-P_";
        objectArray[176] = "{\u0011\u0007=\b' IR(k\u001bV>f\u0016k:{NP2\u0012a#\u001bE";
        objectArray[177] = "g\u000b\u0014sdCt\u0010T\u0010\u007f)s\u0004PvhGt\u000e\f\u0010iG5\f\u0017~nMij";
        objectArray[178] = "\u001bWFSds\u0010KN\u0010\u0002'AJGBUp\u001f\u001d\u001f.> JN\\_z7\\I";
        objectArray[179] = "tbqA>\b)3\"\u0011X\u0016?Av\u0005$\u0006D=-@7\u000e>vz\u001a5w";
        objectArray[180] = "\u0012P\nF\u001eA\rH^E/B\u0012Fm\u0016K^\u0019:XOP\u001fM]S\u000fPMt";
        objectArray[181] = "Qd7N A\u0015.5RCJ\u0007(\u0013S8P\u00005)S?@j3!T1MU9?Jx1Qd7N A\u0015.5RC";
        objectArray[182] = "Vn_\u0001Oz\u0002bG]M@\u0000oG/]1o?_\t\u000f>\u001emC\u0012R@";
        objectArray[183] = "\u001b\u00113LA/\b\ns/\u04b4E\u001b@1\u0013\n\"\u0010\u00001A";
        objectArray[184] = "As6B'H\u0007\u007f$@,,\u0002s1N9A9pTC=U\u0011!=V\u007f@G\u001ee\u0017zC\u0001d.@ Ax";
        objectArray[185] = "d\u0019@`\u001c\u0015w\u0002\u0000\u0003\u050c\u007fd\u001c\u0003s_\u0015s\u0016C9";
        objectArray[186] = "W2~ \u0011\tQc#%k\u001aAf~:\u0017\rVG~,\u000f\f,4{$T\u001e]fg?\t`H0\"*\u0001\u0012W5d'k\u001bOmo3\u0011\u0019WkqA\bY\u0013f}(\u0007\u001f\u0017q\u001f";
        objectArray[187] = "W\rvw\u00123D\u00166\u0014\u011eY\u0007\\qh\u0003)C\u0016st";
        objectArray[188] = "{\u001cL`\u0014%l\u0016\f*%7m\u0004r-A*/\u0006\u0003\u007f]1rxOt@pn\t\u001dh[-\u0010E\u0016u\u001a1a\u0017\nnGO";
        objectArray[189] = "Aa\u00052k\tRzEQ\u0565c\u00110\u0002-z\u0013Uz\u00001";
        objectArray[190] = "\u000f\u0011NeL<\u001c\n\u000e\u0006\u0460V\u0007I\fi\\?\b\u000f\b~>";
        objectArray[191] = "\u001c+hZ\u000b\"\u001a!8]\nY@,x@]5rz8\u001a\u0007d%\u007fgG\ng\u001fpoN^Y";
        objectArray[192] = "Xr\u0013o\u0012o\u001ce\u0005hmp\u0005v\u001dj:!X*I\u0006Tt\baH}R~XfI";
        objectArray[193] = "\u001f\u001fGa(<K\u000fDl\u0016'\u001e\u0002\u0019lz\u0015O@G7-BB@Ddo8\t\u0017\u001ef\u0016";
        objectArray[194] = "L1\u000e\u001cXC_*N\u007f\u0414)\u0018,\u0019\u0007\u001aVK+\u001c\u0019";
        objectArray[195] = "]\u000e\b EX\u0019\u0019\u001e':L\f\u001b\u0002.V~\\XYx:G\u0007\u0015\u001a2_[^\u001f[IZV]\u0007\u00066F\u0010\u001c\u0004b";
        objectArray[196] = "*gi\u001b\u000b79|)x\u01e5]%?)\u0013\u0013/::o\u001ey>x9{\u001a\u00101>=lx";
        objectArray[197] = "\u001e&\u0012k\u007f\u0007G-\fjw?_7\u0011r:?CtM\u007f,M\\q\u000brF\\\u001er\u001fv/SXv\b\u0014";
        Object[] objectArray2 = objectArray;
        objectArray[198] = "t\u0014\u0016i\u0001\u0017u\b\u0002hp\f~iP&\u0015\u0014sS[:\u001dW";
    }

    private static Class calcClass_428(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoEXP.calcInt_553(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoEXP.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1284(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1285(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1286(long l, long l2) {
        int n = AutoEXP.calcInt_553(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoEXP.calcClass_428(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoEXP.calcClass_428(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoEXP.calcField_1284(clazz3, string2, clazz2)) != null) {
                    AutoEXP.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoEXP.calcField_1285(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoEXP.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoEXP.calcClass_428(568784272823551L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1284(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1285(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1286(long l, long l2) {
        int n = AutoEXP.calcInt_553(l, l2);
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
                clazz3 = AutoEXP.calcClass_428(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoEXP.calcClass_428(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoEXP.calcMethod_1284(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoEXP.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoEXP.calcClass_428(568784272823551L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoEXP.calcMethod_1285(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoEXP.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoEXP.calcClass_428(568784272823551L, 0L);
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

    private static MethodHandle calcMethodHandle_428(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'R' || c == '\u00b5' || c == '\u00d4' || c == '\u00c1') {
                field = AutoEXP.calcField_1286(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00b5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoEXP.calcMethod_1286(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_553(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoEXP.calcMethodHandle_428(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_615(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoEXP.class, "calcObject_552", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoEXP.class, "calcInt_552", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoEXP.class, "calcObject_553", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

