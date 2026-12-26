/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.common.util.concurrent.AtomicDouble;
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
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.monster.piglin.Piglin;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.StringBufferUtil16;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoArmor
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    public static AutoArmor autoArmor;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Integer> numberSetting;
    private boolean boolValue;
    private final BooleanSetting booleanSetting_3;
    private EquipmentSlot EquipmentSlot;
    private final BooleanSetting booleanSetting_4;
    private final Queue<Integer> queue;
    private final WeakHashMap<Integer, Long> weakHashMap;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final Timer timer;
    private final NumberSetting<Integer> numberSetting_1;
    private final NumberSetting<Double> numberSetting_2;
    private final BooleanSetting booleanSetting_7;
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

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean calcBool_77(int var1_1, ItemStack var2_2, EquipmentSlot var3_3, double var4_4, AtomicInteger var6_5, AtomicReference<ItemStack> var7_6, AtomicDouble var8_7) {
        block41: {
            block42: {
                block49: {
                    block50: {
                        block43: {
                            block44: {
                                block48: {
                                    block47: {
                                        block45: {
                                            block46: {
                                                block40: {
                                                    block39: {
                                                        block38: {
                                                            block36: {
                                                                block37: {
                                                                    block35: {
                                                                        block34: {
                                                                            var9_8 = AutoArmor.longValue ^ 95895214851549L;
                                                                            var11_9 = AutoTotem.getIntArray_18();
                                                                            v0 = this;
                                                                            this = var2_2 /* !! */ ;
                                                                            var2_2 /* !! */  = v0;
                                                                            v1 = this;
                                                                            if (var11_9 != null) break block34;
                                                                            if (v1 == null) break block35;
                                                                            v1 = this;
                                                                        }
                                                                        var14_10 = v1;
                                                                        v2 = ((ItemStack)var14_10).method_7960();
                                                                        if (var11_9 != null) break block36;
                                                                        if (!v2) break block37;
                                                                    }
                                                                    return false;
                                                                }
                                                                var18_11 = var3_3;
                                                                var17_12 = this;
                                                                v2 = ItemUtils.isItemEquipableInSlot((ItemStack)var17_12, var18_11);
                                                            }
                                                            if (var11_9 == null) {
                                                                if (!v2) {
                                                                    return (boolean)(2 & 5);
                                                                }
                                                                v2 = (Boolean)var2_2 /* !! */ .booleanSetting_4.getValue();
                                                            }
                                                            if (var11_9 != null) break block38;
                                                            if (v2) break block39;
                                                            v3 = this;
                                                            if (var11_9 != null) break block40;
                                                            var21_13 = v3;
                                                            v2 = LootParamsUtil.calcBool_174((ItemStack)var21_13);
                                                        }
                                                        if (v2) {
                                                            return (boolean)(3 ^ 3);
                                                        }
                                                    }
                                                    v3 = this;
                                                }
                                                var24_14 = v3;
                                                var12_15 = ItemUtils.getDurability((ItemStack)var24_14);
                                                v4 = ((Boolean)var2_2 /* !! */ .booleanSetting_5.getValue()).booleanValue();
                                                if (var11_9 == null) {
                                                    if (v4 != 0) {
                                                        cfr_temp_0 = var12_15 - (double)((Integer)var2_2 /* !! */ .numberSetting.getValue()).intValue() / 100.0;
                                                        v4 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                                        if (var11_9 == null) {
                                                            if (v4 < 0) {
                                                                return 5 >> 3;
                                                            } else {
                                                                ** GOTO lbl-1000
                                                            }
                                                        }
                                                    } else lbl-1000:
                                                    // 3 sources

                                                    {
                                                        v4 = ((Boolean)var2_2 /* !! */ .booleanSetting_2.getValue()).booleanValue();
                                                    }
                                                }
                                                if (var11_9 == null) {
                                                    if (v4 == 0) {
                                                        var27_16 = this;
                                                        v4 = ItemUtils.isElytra((ItemStack)var27_16);
                                                        if (var11_9 == null) {
                                                            if (v4 != 0) {
                                                                return (boolean)(2 & 5);
                                                            } else {
                                                                ** GOTO lbl-1000
                                                            }
                                                        }
                                                    } else lbl-1000:
                                                    // 3 sources

                                                    {
                                                        v4 = ((Boolean)var2_2 /* !! */ .booleanSetting_1.getValue()).booleanValue();
                                                    }
                                                }
                                                if (var11_9 != null) break block41;
                                                if (v4 == 0) break block42;
                                                v4 = var3_3.equals(net.minecraft.world.entity.EquipmentSlot.CHEST);
                                                if (var11_9 != null) break block41;
                                                if (v4 == 0) break block42;
                                                var30_17 = this;
                                                v4 = (int)ItemUtils.isGlideable((ItemStack)var30_17);
                                                if (var11_9 != null) break block43;
                                                if (v4 == 0) break block44;
                                                var34_18 = this;
                                                var33_19 = Enchantments.UNBREAKING;
                                                var12_15 = (5 >> 2) + LootParamsUtil.calcInt_1387((ResourceKey<Enchantment>)var33_19, (ItemStack)var34_18);
                                                var37_20 = var7_6.get();
                                                v5 = ItemUtils.isGlideable(var37_20);
                                                if (var11_9 != null) break block45;
                                                if (v5) break block46;
                                                var6_5.set(var1_1);
                                                var7_6.set((ItemStack)this);
                                                var8_7.set(var12_15);
                                                if (var11_9 == null) break block47;
                                            }
                                            v5 = (cfr_temp_1 = var12_15 - var8_7.get()) == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                        }
                                        if (var11_9 != null) break block48;
                                        if (v5 > false) {
                                            var6_5.set(var1_1);
                                            var7_6.set((ItemStack)this);
                                            var8_7.set(var12_15);
                                        }
                                    }
                                    v5 = false;
                                }
                                return v5;
                            }
                            var40_21 = var7_6.get();
                            v4 = (int)ItemUtils.isGlideable(var40_21);
                        }
                        if (var11_9 != null) break block41;
                        if (v4 == 0) break block42;
                        v6 = (Boolean)var2_2 /* !! */ .booleanSetting_5.getValue();
                        if (var11_9 != null) break block49;
                        if (!v6) break block50;
                        cfr_temp_2 = var4_4 - (double)((Integer)var2_2 /* !! */ .numberSetting.getValue()).intValue() / 100.0;
                        v4 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                        if (var11_9 != null) break block41;
                        if (v4 <= 0) break block42;
                    }
                    v6 = false;
                }
                return v6;
            }
            var45_22 = var3_3;
            var44_23 = this;
            var43_24 /* !! */  = var2_2 /* !! */ ;
            var12_15 = ((AutoArmor)var43_24 /* !! */ ).calcDouble_9((ItemStack)var44_23, var45_22);
            cfr_temp_3 = var12_15 - var8_7.get();
            v4 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
        }
        if (var11_9 == null) {
            if (v4 > 0) {
                var6_5.set(var1_1);
                var7_6.set((ItemStack)this);
                var8_7.set(var12_15);
            }
            v4 = 0;
        }
        return (boolean)v4;
    }

    private /* synthetic */ Boolean lambda$findArmorSlot$1(EquipmentSlot class_13042, double d, AtomicInteger atomicInteger, AtomicReference atomicReference, AtomicDouble atomicDouble, Integer n, ItemStack object) {
        long l = longValue ^ 0x74DC88F0B3C2L;
        AutoArmor autoArmor = autoArmor2;
        AutoArmor autoArmor2 = object;
        object = autoArmor;
        AtomicDouble atomicDouble2 = atomicDouble;
        AtomicReference atomicReference2 = atomicReference;
        AtomicInteger atomicInteger2 = atomicInteger;
        double d2 = d;
        EquipmentSlot class_13043 = class_13042;
        AutoArmor autoArmor3 = autoArmor2;
        int n2 = n;
        Object object2 = object;
        return ((AutoArmor)object2).calcBool_77(n2, (ItemStack)autoArmor3, class_13043, d2, atomicInteger2, atomicReference2, atomicDouble2);
    }

    /*
     * Unable to fully structure code
     */
    private double calcDouble_9(ItemStack var1_1, EquipmentSlot var2_2) {
        block23: {
            block25: {
                block24: {
                    block22: {
                        block18: {
                            block21: {
                                var3_3 = AutoArmor.longValue ^ 30373964445527L;
                                var9_4 = this;
                                var6_5 = 0.0;
                                var5_6 = AutoTotem.getIntArray_18();
                                var14_7 = var2_2;
                                var13_8 = var1_1;
                                var8_9 = ItemUtils.getAttributeModifiers(var13_8, var14_7).entries().iterator();
                                block5: while (true) {
                                    v0 = var8_9.hasNext();
                                    while (v0) {
                                        block20: {
                                            block19: {
                                                this = (Map.Entry)var8_9.next();
                                                var10_11 = (Holder)this.getKey();
                                                this = (net.minecraft.world.entity.ai.attributes.AttributeModifier)this.getValue();
                                                if (var5_6 != null) break block18;
                                                v0 = var10_11.equals((Object)Attributes.ARMOR);
                                                if (var5_6 != null) break block19;
                                                if (v0) break block20;
                                                v0 = var10_11.equals((Object)Attributes.ARMOR_TOUGHNESS);
                                            }
                                            if (var5_6 != null) continue;
                                            if (!v0) continue block5;
                                        }
                                        var11_12 = this.amount();
                                        switch (StringBufferUtil16.CONST_2572[this.operation().ordinal()]) {
                                            default: {
                                                throw new MatchException(null, null);
                                            }
                                            case 1: {
                                                v1 = var11_12;
                                                break;
                                            }
                                            case 2: {
                                                var17_13 = Globals.Minecraft;
                                                var21_15 = Attributes.ARMOR;
                                                var20_14 = var17_13.player;
                                                v1 = var11_12 * ((LivingEntity)var20_14).method_45326(var21_15);
                                                break;
                                            }
                                            case 3: {
                                                v1 = var11_12 * var6_5;
                                            }
                                        }
                                        var6_5 += v1;
                                        if (var5_6 != null) break block5;
                                        continue block5;
                                    }
                                    break;
                                }
                                v2 = var2_2.equals(net.minecraft.world.entity.EquipmentSlot.LEGS);
                                if (var5_6 != null) break block21;
                                if (!v2) ** GOTO lbl-1000
                                v2 = (Boolean)var9_4.booleanSetting_3.getValue();
                            }
                            if (v2) {
                                v3 = Enchantments.BLAST_PROTECTION;
                                v4 = var1_1;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v3 = Enchantments.PROTECTION;
                                v4 = var1_1;
                            }
                            var25_16 = v4;
                            var24_17 = v3;
                            var6_5 += (double)LootParamsUtil.calcInt_1387((ResourceKey<Enchantment>)var24_17, var25_16);
                        }
                        var29_18 = var1_1;
                        var28_19 = var9_4;
                        var8_10 = var28_19.calcBool_78(var29_18);
                        v5 = (Boolean)var28_19.booleanSetting_6.getValue();
                        if (var5_6 != null) break block22;
                        if (!v5) break block23;
                        v5 = var8_10;
                    }
                    if (var5_6 != null) break block24;
                    if (!v5) break block23;
                    v6 = var9_4;
                    if (var5_6 != null) break block25;
                    v5 = v6.boolValue;
                }
                if (!v5) break block23;
                v6 = var9_4;
            }
            v7 = v6.EquipmentSlot;
            if (var5_6 == null) {
                if (v7 == null) {
                    var9_4.EquipmentSlot = var2_2;
                }
                v7 = var9_4.EquipmentSlot;
            }
            if (v7 == var2_2) {
                var6_5 += 999.0;
            }
        }
        return var6_5;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private int calcInt_731(EquipmentSlot class_13042) {
        double d;
        double d2;
        AutoArmor autoArmor;
        Object object;
        long l;
        block3: {
            int n;
            block9: {
                int[] nArray;
                block8: {
                    block6: {
                        int n2;
                        block7: {
                            block4: {
                                block5: {
                                    block2: {
                                        l = longValue ^ 0x5F9FDFC1B218L;
                                        autoArmor = object;
                                        Minecraft class_3102 = Globals.Minecraft;
                                        EquipmentSlot class_13043 = class_13042;
                                        LocalPlayer class_7462 = class_3102.player;
                                        object = ((LivingEntity)class_7462).method_6118(class_13043);
                                        AutoArmor autoArmor2 = object;
                                        AutoArmor autoArmor3 = object;
                                        AutoArmor autoArmor4 = object;
                                        d2 = (double)(((ItemStack)autoArmor2).method_7936() - ((ItemStack)autoArmor3).method_7919()) / (double)((ItemStack)autoArmor4).method_7936();
                                        n2 = ((Boolean)autoArmor.booleanSetting_1.getValue()).booleanValue();
                                        d = -1.0;
                                        nArray = AutoTotem.getIntArray_18();
                                        AutoArmor autoArmor5 = object;
                                        n = ((ItemStack)autoArmor5).method_7960();
                                        if (nArray != null) break block2;
                                        if (n != 0) break block3;
                                        n = ((Boolean)autoArmor.booleanSetting_5.getValue()).booleanValue();
                                    }
                                    if (nArray != null) break block4;
                                    if (n == 0) break block5;
                                    double d3 = d2 - (double)((Integer)autoArmor.numberSetting.getValue()).intValue() / 100.0;
                                    n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                                    if (nArray != null) break block4;
                                    if (n < 0) break block3;
                                }
                                AutoArmor autoArmor6 = object;
                                n = ItemUtils.isArmor((ItemStack)autoArmor6);
                            }
                            if (nArray != null) break block6;
                            if (n == 0) break block7;
                            EquipmentSlot class_13044 = class_13042;
                            AutoArmor autoArmor7 = object;
                            AutoArmor autoArmor8 = autoArmor;
                            d = autoArmor8.calcDouble_9((ItemStack)autoArmor7, class_13044);
                            if (nArray == null) break block3;
                        }
                        n = n2;
                    }
                    if (nArray != null) break block8;
                    if (n == 0) break block3;
                    AutoArmor autoArmor9 = object;
                    n = ItemUtils.isGlideable((ItemStack)autoArmor9);
                }
                if (nArray != null) break block9;
                if (n == 0) break block3;
                Object object2 = object;
                ResourceKey class_53212 = Enchantments.UNBREAKING;
                n = (4 ^ 5) + LootParamsUtil.calcInt_1387((ResourceKey<Enchantment>)class_53212, (ItemStack)object2);
            }
            d = n;
        }
        AtomicInteger atomicInteger = new AtomicInteger(-1);
        object = new AtomicReference<AutoArmor>((AutoArmor)object);
        AtomicDouble atomicDouble = new AtomicDouble(d);
        boolean bl = 3 & 5;
        InventoryUtils.loopInventory((arg_0, arg_1) -> autoArmor.lambda$findArmorSlot$1(class_13042, d2, atomicInteger, (AtomicReference)object, atomicDouble, arg_0, arg_1), bl, (2 & 5) != 0, bl, (3 & 4) != 0);
        long cfr_ignored_1 = 0x49465D5F2813A195L ^ l;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        InventoryMenu class_17232 = ((Player)ChatTypeDecoration).inventoryMenu;
        AtomicDouble atomicDouble2 = atomicDouble;
        Object object3 = object;
        AtomicInteger atomicInteger2 = atomicInteger;
        double d4 = d2;
        EquipmentSlot class_13045 = class_13042;
        ItemStack class_17992 = ((AbstractContainerMenu)class_17232).method_34255();
        int n = -420;
        AutoArmor autoArmor10 = autoArmor;
        autoArmor10.calcBool_77(n, class_17992, class_13045, d4, atomicInteger2, (AtomicReference)object3, atomicDouble2);
        return atomicInteger.get();
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x43D180A25970L;
        AutoArmor autoArmor = object2;
        Object object2 = object;
        Object object3 = object = autoArmor;
        ((AutoArmor)object3).boolValue = 3 >> 2;
        ((AutoArmor)object3).EquipmentSlot = null;
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x612CC4B12531L;
        AutoArmor autoArmor = this;
        autoArmor.boolValue = 5 >> 3;
        autoArmor.EquipmentSlot = null;
    }

    private boolean calcBool_78(ItemStack object) {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x41263A921519L;
                        int[] nArray = AutoTotem.getIntArray_18();
                        AutoArmor autoArmor = autoArmor2;
                        AutoArmor autoArmor2 = object;
                        object = autoArmor;
                        Item class_17922 = net.minecraft.world.item.Items.GOLDEN_HELMET;
                        AutoArmor autoArmor3 = autoArmor2;
                        bl2 = ((ItemStack)autoArmor3).method_31574(class_17922);
                        if (nArray != null) break block2;
                        if (bl2) break block3;
                        Item class_17923 = net.minecraft.world.item.Items.GOLDEN_CHESTPLATE;
                        AutoArmor autoArmor4 = autoArmor2;
                        bl2 = ((ItemStack)autoArmor4).method_31574(class_17923);
                        if (nArray != null) break block2;
                        if (bl2) break block3;
                        Item class_17924 = net.minecraft.world.item.Items.GOLDEN_LEGGINGS;
                        AutoArmor autoArmor5 = autoArmor2;
                        bl2 = ((ItemStack)autoArmor5).method_31574(class_17924);
                        if (nArray != null) break block2;
                        if (bl2) break block3;
                        Item class_17925 = net.minecraft.world.item.Items.GOLDEN_BOOTS;
                        AutoArmor autoArmor6 = autoArmor2;
                        bl = ((ItemStack)autoArmor6).method_31574(class_17925);
                        if (nArray != null) break block4;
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
                        long l = longValue ^ 0x37E73E2A06AFL;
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
                    eventPacket$Receive.setCancelled((4 ^ 5) != 0);
                }
                return;
            }
            class_25962.weakHashMap.remove(n);
        }
    }

    private void doInt_9(int n, int n2, boolean bl) {
        long l = longValue ^ 0x188577AE85B3L;
        int[] nArray = AutoTotem.getIntArray_18();
        int n3 = n;
        AutoArmor autoArmor = this;
        int n4 = n3;
        long cfr_ignored_0 = 0x15C91D712FF8251BL ^ l;
        int n5 = -420;
        if (nArray == null) {
            if (n4 == n5) {
                autoArmor.queue.add(n2);
                return;
            }
            n4 = autoArmor.queue.add(n3) ? 1 : 0;
            n5 = autoArmor.queue.add(n2) ? 1 : 0;
        }
        boolean bl2 = bl;
        if (nArray == null && !bl2) {
            bl2 = autoArmor.queue.add(n3);
        }
    }

    public AutoArmor() {
        long l = longValue ^ 0x31D4D3CF12DCL;
        long cfr_ignored_0 = 0x2B74C5584347B508L ^ l;
        long cfr_ignored_1 = 0x2310C516B9699136L ^ l;
        super("AutoArmor", "Automatically equips your best armor", ModuleCategory.COMBAT);
        AutoArmor autoArmor = this;
        long cfr_ignored_2 = 0x3F28E2FEB0EA8843L ^ l;
        long cfr_ignored_3 = 0x20659E265A4516ADL ^ l;
        this.numberSetting_1 = new NumberSetting<Integer>("Delay", 2, 3 & 4, 20);
        AutoArmor autoArmor2 = this;
        long cfr_ignored_4 = 0x2E309E507A9DE55CL ^ l;
        long cfr_ignored_5 = 0x1D6D5EBF5CFB5650L ^ l;
        autoArmor.booleanSetting_7 = new BooleanSetting("Soft", "Never replace armor already in the slot", 5 >> 3);
        AutoArmor autoArmor3 = this;
        long cfr_ignored_6 = 0x2C6FF6E6ADD7BE91L ^ l;
        long cfr_ignored_7 = 0x2CA4103C8F384A4CL ^ l;
        this.booleanSetting = new BooleanSetting("Inventory", "Allow AutoArmor while inside of inventory", (4 ^ 5) != 0);
        AutoArmor autoArmor4 = this;
        long cfr_ignored_8 = 0x4034210DE1E5E4ADL ^ l;
        this.booleanSetting_4 = new BooleanSetting("BindingCurse", (2 & 5) != 0);
        AutoArmor autoArmor5 = this;
        long cfr_ignored_9 = 0x369D237DE69144D9L ^ l;
        this.booleanSetting_2 = new BooleanSetting("Elytras", (4 ^ 5) != 0);
        AutoArmor autoArmor6 = this;
        long cfr_ignored_10 = 0x1E4BCB78311ECD07L ^ l;
        this.booleanSetting_1 = new BooleanSetting("ElytraPriority", (3 ^ 3) != 0).setVisibility(this.booleanSetting_2::getValue);
        AutoArmor autoArmor7 = this;
        AutoArmor autoArmor8 = this;
        long cfr_ignored_11 = 0x4383930AA0ED1FD0L ^ l;
        autoArmor8.booleanSetting_3 = new BooleanSetting("BlastPriority", (3 & 5) != 0);
        AutoArmor autoArmor9 = this;
        long cfr_ignored_12 = 0x3C507F5BA18FE6C9L ^ l;
        autoArmor7.booleanSetting_5 = new BooleanSetting("Durability", (3 ^ 3) != 0);
        AutoArmor autoArmor10 = this;
        long cfr_ignored_13 = 0x6E5BCFB57913A618L ^ l;
        long cfr_ignored_14 = 0x42CD0AAABE347B01L ^ l;
        autoArmor9.numberSetting = new NumberSetting<Integer>("Threshold", 5, 3 >> 1, 100);
        AutoArmor autoArmor11 = this;
        long cfr_ignored_15 = 0x7C2282D0A30E90BL ^ l;
        long cfr_ignored_16 = 0x71DB6EC17843350AL ^ l;
        autoArmor7.booleanSetting_6 = new BooleanSetting("PiglinGold", "Prioritize wearing a piece of gold armor when near a piglin", 5 >> 3);
        AutoArmor autoArmor12 = this;
        long cfr_ignored_17 = 0x624B4BB1CC1D1579L ^ l;
        autoArmor7.numberSetting_2 = new NumberSetting<Double>("Range", 20.0, 0.0, 100.0).incremental(0.1);
        AutoArmor autoArmor13 = this;
        autoArmor7.timer = new Timer();
        AutoArmor autoArmor14 = this;
        autoArmor7.weakHashMap = new WeakHashMap();
        AutoArmor autoArmor15 = this;
        autoArmor7.queue = new ConcurrentLinkedQueue<Integer>();
        this.boolValue = 2 & 5;
        this.EquipmentSlot = null;
        AutoArmor.autoArmor = this;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.numberSetting;
        this.booleanSetting_5.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 >> 2] = this.numberSetting_2;
        this.booleanSetting_6.addSubSettings(settingArray2);
        long cfr_ignored_18 = 0x60C2A6AA43A1AE13L ^ l;
        Setting[] settingArray3 = new Setting[9];
        settingArray3[3 ^ 3] = this.numberSetting_1;
        settingArray3[3 >> 1] = this.booleanSetting_7;
        settingArray3[2] = this.booleanSetting;
        settingArray3[3] = this.booleanSetting_4;
        settingArray3[4] = this.booleanSetting_2;
        settingArray3[5] = this.booleanSetting_1;
        long cfr_ignored_19 = 0x11A6D9BB1430CD92L ^ l;
        settingArray3[6] = this.booleanSetting_3;
        long cfr_ignored_20 = 0x78734E389544E8D9L ^ l;
        settingArray3[7] = this.booleanSetting_5;
        long cfr_ignored_21 = 0x3138683083355780L ^ l;
        settingArray3[8] = this.booleanSetting_6;
        this.registerSettings(settingArray3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ boolean lambda$onUpdate$0(Entity object) {
        long l = longValue ^ 0x168296E32E8BL;
        int[] nArray = AutoTotem.getIntArray_18();
        AutoArmor autoArmor = autoArmor2;
        AutoArmor autoArmor2 = object;
        AutoArmor autoArmor3 = autoArmor;
        int n = autoArmor2 instanceof Piglin;
        if (nArray != null) return n != 0;
        if (n == 0) return 0 != 0;
        Piglin class_48362 = (Piglin)autoArmor2;
        n = class_48362.method_6109();
        if (nArray != null) return n != 0;
        if (n != 0) return 0 != 0;
        Minecraft class_3102 = Globals.Minecraft;
        AutoArmor autoArmor4 = autoArmor2;
        LocalPlayer class_7462 = class_3102.player;
        double d = (double)((Entity)class_7462).method_5739((Entity)autoArmor4) - (Double)autoArmor3.numberSetting_2.getValue();
        n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        if (nArray != null) return n != 0;
        if (n > 0) return 0 != 0;
        return (2 ^ 3) != 0;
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
                            AutoArmor.longValue = VectorUtil.calcUtil3_2(-7046847233278844963L, 1411945253313493958L, MethodHandles.lookup().lookupClass()).calcLong_10(121333235340963L);
                            AutoArmor.listOfObject = new Object[182];
                            AutoArmor.listOfString_2 = new String[182];
                            AutoArmor.doVoid_617();
                            AutoArmor.map = new HashMap<K, V>(13);
                            var16 = AutoArmor.longValue ^ 25862124265051L;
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
                            var25_3 = new String[16];
                            var23_4 = 0;
                            var22_5 = "d\u008f\u00a5\u0087\u00da\u00bbn\u009cu\u001dh\u00dd,7\u00ea\n\u00103\u00e4o\u00bf\u001e?\u00b5\u00be\u00ddd\u00f3\r\u00c7\u009b\u00c4\u00e7\u0010b\\\u00b9=\u0081\u00ab\u0002\u00ddL\u00af\u00f1\u0080\u0012\u00fdb\u00ef\u0018\b2\u001buQ\u00be\u00cb)\u00d8O>n\u00bc\u001e\u0013e\u0016\u00f1C\u00e5\u008c\u00e2\u00fe\u0015@`b\u00a4\u00c25\u00fe\u0010\u00f2}\u00c3f))\u00cd\u00f6\u001f\u00e7\u00a4\u00f8\u00b0\n\u00c2\u00f9@=K\u00d5\u00e1g.;\u00c0\u001c\u00b82\u0094\u001a\u00b8\u00f4bP/\u0005.\u00dd\u00da\u00f2\u001e\u00a3\u00f2\u00ed4% /5\u0015\u00d7\u009c\u000bmr\u00a89`\u00fb\u00bb\u000ev\u00b39{\u00b0hz\u00020RE,\u00d4\u008d\t\u0001w\u00d2\u00cb\u0091\\\u00e6\u00ba<j+Z\u00ff\u00dd\"\u00d0\u009fX\u00a3\u00be1`~\u00d9\u00bf\u008b\u00a0I\u00c9\u00fb\u00f6z\u00a6\u00b0\u001a;3\f\u0002\u009e\u0091t\u001b\u0083\u0086R\u00cf\u0015\u0003dp\u0092\u00e8\u00f1\u0099b\u0005\u0001SS\u0006\u00f5n\u00df\u0019R7\u00ec\u00c4^*\u0012\u00f9\u00a6\u00cf\u000f\u009e\u00f6 \u00c4v*f\u000eD\u0003\u0003\u008c\u00d4\u00ef\n\u00af\u00a4\u00a9jE\u001d8\u00fa\u00bd\"\u00f44\u00f5p\f}\u009c_\u00d05\u0018<\u00e0\u00a8\u0017x\u00b2{\u0011\u00c6\u00b5\u00ad!\u0018\u0099\u00c5H\u00fbIuB\u00aa\u008d\u0089\u00f1\u0018\u0089\u009b\u00e2s?\u001a0\u00b3\u0013\u00b2DL\f\u00d5\\\b(\u00f6\u0085$\u001d\u00eb\u00acwHS\u00fc~\u0092M7\u0002u\u00b9z\u00dd\u00a7u\u0000$pw\u0097.\u00b9\u00e0\u00e5\u0080u\u00ec\u00a0\u00d4.\u00852X\u00f8\u00e7\u0019Y?\u00e6~\u0086\u00e3O\u00ae3{V7\u001f\u008c\u00f2&>\u008f\u00d3\u0016XU+*\u001e\u00ec\u00fb/\u00a3\u0081\u00ee\u009e:\u00d8=j\u00a7\u0016\u0018\u00bdKA\u00eb\u00f9f$J\u00db\u00a6/n\u000e\u00c6P\u0004\u0002\u0010\u00fa\u00ea\u00edN\u0083\u00dd\u0018\u0003W\r\u00b0\u00e3\u008b0\u00bd\u008b)\u0099%\u0007\u00f3;s\u00b7-\u00e3\u008c\u00ce\u0090)\u0001\u0018\u00dag\u00bc5a\u0098\t~\u00f4\u0010\u00c7\u001b\u00f7#Q\u000eZ\u00cd\u00e1L`\u0004A\u008d@9\r~;\u00de\u0002\u0018\u0015{\u00e4Jlo\u0088mG\u008e\u00f9\u0016C=\u00b7\u00ca\u001e)\u00b3\u00d3\u00de\f\u00d3\u00cb<\u00bd\u00fe\u00f8\u007f\u00f8\u0097P\u00e2\u00db \u00b7\u009e\u00f7\u00ec\u00f6\u001a\u0098\u00bf\u00fe\u00ef\u0016\u008bO\u009dj\u00d5\u0097\u008e\\\u00e1\u00c3\u001e";
                            var24_6 = "d\u008f\u00a5\u0087\u00da\u00bbn\u009cu\u001dh\u00dd,7\u00ea\n\u00103\u00e4o\u00bf\u001e?\u00b5\u00be\u00ddd\u00f3\r\u00c7\u009b\u00c4\u00e7\u0010b\\\u00b9=\u0081\u00ab\u0002\u00ddL\u00af\u00f1\u0080\u0012\u00fdb\u00ef\u0018\b2\u001buQ\u00be\u00cb)\u00d8O>n\u00bc\u001e\u0013e\u0016\u00f1C\u00e5\u008c\u00e2\u00fe\u0015@`b\u00a4\u00c25\u00fe\u0010\u00f2}\u00c3f))\u00cd\u00f6\u001f\u00e7\u00a4\u00f8\u00b0\n\u00c2\u00f9@=K\u00d5\u00e1g.;\u00c0\u001c\u00b82\u0094\u001a\u00b8\u00f4bP/\u0005.\u00dd\u00da\u00f2\u001e\u00a3\u00f2\u00ed4% /5\u0015\u00d7\u009c\u000bmr\u00a89`\u00fb\u00bb\u000ev\u00b39{\u00b0hz\u00020RE,\u00d4\u008d\t\u0001w\u00d2\u00cb\u0091\\\u00e6\u00ba<j+Z\u00ff\u00dd\"\u00d0\u009fX\u00a3\u00be1`~\u00d9\u00bf\u008b\u00a0I\u00c9\u00fb\u00f6z\u00a6\u00b0\u001a;3\f\u0002\u009e\u0091t\u001b\u0083\u0086R\u00cf\u0015\u0003dp\u0092\u00e8\u00f1\u0099b\u0005\u0001SS\u0006\u00f5n\u00df\u0019R7\u00ec\u00c4^*\u0012\u00f9\u00a6\u00cf\u000f\u009e\u00f6 \u00c4v*f\u000eD\u0003\u0003\u008c\u00d4\u00ef\n\u00af\u00a4\u00a9jE\u001d8\u00fa\u00bd\"\u00f44\u00f5p\f}\u009c_\u00d05\u0018<\u00e0\u00a8\u0017x\u00b2{\u0011\u00c6\u00b5\u00ad!\u0018\u0099\u00c5H\u00fbIuB\u00aa\u008d\u0089\u00f1\u0018\u0089\u009b\u00e2s?\u001a0\u00b3\u0013\u00b2DL\f\u00d5\\\b(\u00f6\u0085$\u001d\u00eb\u00acwHS\u00fc~\u0092M7\u0002u\u00b9z\u00dd\u00a7u\u0000$pw\u0097.\u00b9\u00e0\u00e5\u0080u\u00ec\u00a0\u00d4.\u00852X\u00f8\u00e7\u0019Y?\u00e6~\u0086\u00e3O\u00ae3{V7\u001f\u008c\u00f2&>\u008f\u00d3\u0016XU+*\u001e\u00ec\u00fb/\u00a3\u0081\u00ee\u009e:\u00d8=j\u00a7\u0016\u0018\u00bdKA\u00eb\u00f9f$J\u00db\u00a6/n\u000e\u00c6P\u0004\u0002\u0010\u00fa\u00ea\u00edN\u0083\u00dd\u0018\u0003W\r\u00b0\u00e3\u008b0\u00bd\u008b)\u0099%\u0007\u00f3;s\u00b7-\u00e3\u008c\u00ce\u0090)\u0001\u0018\u00dag\u00bc5a\u0098\t~\u00f4\u0010\u00c7\u001b\u00f7#Q\u000eZ\u00cd\u00e1L`\u0004A\u008d@9\r~;\u00de\u0002\u0018\u0015{\u00e4Jlo\u0088mG\u008e\u00f9\u0016C=\u00b7\u00ca\u001e)\u00b3\u00d3\u00de\f\u00d3\u00cb<\u00bd\u00fe\u00f8\u007f\u00f8\u0097P\u00e2\u00db \u00b7\u009e\u00f7\u00ec\u00f6\u001a\u0098\u00bf\u00fe\u00ef\u0016\u008bO\u009dj\u00d5\u0097\u008e\\\u00e1\u00c3\u001e".length();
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
                                var25_3[var23_4++] = AutoArmor.calcString_521(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "c2X\u008a\u00c9\u00bb\u00a5\u00e2\u00a2\u00ec\u00ea5^\u00c1\u001b|\u0018\u0099\u00e9\u00cam'{\u00d1\u00cc\u00d7m\u00b1f0\u00c6j\u00ba\u00c1\u00a0\u009c\u00f1W\u000b\u00cd\u0001";
                                var24_6 = "c2X\u008a\u00c9\u00bb\u00a5\u00e2\u00a2\u00ec\u00ea5^\u00c1\u001b|\u0018\u0099\u00e9\u00cam'{\u00d1\u00cc\u00d7m\u00b1f0\u00c6j\u00ba\u00c1\u00a0\u009c\u00f1W\u000b\u00cd\u0001".length();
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
                                var25_3[var23_4++] = AutoArmor.calcString_521(var26_9).intern();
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
                    AutoArmor.listOfString = var25_3;
                    AutoArmor.listOfString_1 = new String[16];
                    AutoArmor.map_1 = new HashMap<K, V>(13);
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
                    var11_12 = new long[11];
                    var8_13 = 0;
                    var9_14 = "\u008a\u0012n\u009d\u00a5y\u00f5\u00f8=d\u0083\u00bb\u0002\u009d\u001e\u0000\u00e7\u00b7\u0012\u00f3\u00c3\u00cc\u008ex\u009bi\u009f\u00e7\u001c\u00e7Xh\u00de\u00a9\u00a5+\u001ch[M\u00ef\u00b5S4\u00f0\u0003t\u00c2_\u00de\u007ff\u0019\u00f4j\u007f\u00d8mX\u00ef\u0002\u008bRl\u00bd\u00c7\u008e]7\u00bdr\u0013";
                    var10_15 = "\u008a\u0012n\u009d\u00a5y\u00f5\u00f8=d\u0083\u00bb\u0002\u009d\u001e\u0000\u00e7\u00b7\u0012\u00f3\u00c3\u00cc\u008ex\u009bi\u009f\u00e7\u001c\u00e7Xh\u00de\u00a9\u00a5+\u001ch[M\u00ef\u00b5S4\u00f0\u0003t\u00c2_\u00de\u007ff\u0019\u00f4j\u007f\u00d8mX\u00ef\u0002\u008bRl\u00bd\u00c7\u008e]7\u00bdr\u0013".length();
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
                        var9_14 = "fz4\u0003\u00e7\u00c2\u009a\u001a7\u00a2+b\u001c\u00fb\u00b1I";
                        var10_15 = "fz4\u0003\u00e7\u00c2\u009a\u001a7\u00a2+b\u001c\u00fb\u00b1I".length();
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
            AutoArmor.listOfLong = var11_12;
            AutoArmor.listOfInteger = new Integer[11];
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
        var2_22 = 6037844836898619088L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        AutoArmor.longValue_1 = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[2] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        AutoArmor.listOfString[0] = "Uf\u00b5\u00e10\\\u00ff.";
        AutoArmor.listOfString[1] = "\u0093\u00be4\u00b8cZ\u00f3H";
        AutoArmor.listOfString[7] = "\u00c3D\u00b8@(/m/O\u00b6\u00cd\u00ce*du\u00a5";
        AutoArmor.listOfString_2[5] = "java/lang/Boolean";
        AutoArmor.listOfString_2[9] = "java/lang/Integer";
        AutoArmor.listOfString_2[13] = "java/lang/Void";
        AutoArmor.listOfString_2[26] = "java/lang/Long";
        AutoArmor.listOfString_2[32] = "java/lang/Double";
        AutoArmor.listOfString_2[36] = "java/lang/Float";
    }

    private static MatchException calcMatchException_8(MatchException matchException) {
        return matchException;
    }

    private static String calcString_521(byte[] byArray) {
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

    private static String calcString_522(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1FF3;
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
            AutoArmor.listOfString_1[n2] = AutoArmor.calcString_521(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_728(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoArmor.calcString_522(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_819(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_732(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3E25;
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
            AutoArmor.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_733(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoArmor.calcInt_732(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_820(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_734(long l, long l2) {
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
            case 0 -> 12;
            case 1 -> 27;
            case 2 -> 5;
            case 3 -> 51;
            case 4 -> 2;
            case 5 -> 30;
            case 6 -> 45;
            case 7 -> 62;
            case 8 -> 8;
            case 9 -> 13;
            case 10 -> 31;
            case 11 -> 49;
            case 12 -> 24;
            case 13 -> 37;
            case 14 -> 38;
            case 15 -> 39;
            case 16 -> 48;
            case 17 -> 33;
            case 18 -> 42;
            case 19 -> 1;
            case 20 -> 15;
            case 21 -> 40;
            case 22 -> 11;
            case 23 -> 61;
            case 24 -> 56;
            case 25 -> 9;
            case 26 -> 46;
            case 27 -> 26;
            case 28 -> 34;
            case 29 -> 28;
            case 30 -> 14;
            case 31 -> 53;
            case 32 -> 63;
            case 33 -> 0;
            case 34 -> 54;
            case 35 -> 55;
            case 36 -> 44;
            case 37 -> 35;
            case 38 -> 52;
            case 39 -> 20;
            case 40 -> 3;
            case 41 -> 41;
            case 42 -> 7;
            case 43 -> 50;
            case 44 -> 17;
            case 45 -> 19;
            case 46 -> 18;
            case 47 -> 6;
            case 48 -> 58;
            case 49 -> 23;
            case 50 -> 25;
            case 51 -> 4;
            case 52 -> 16;
            case 53 -> 21;
            case 54 -> 43;
            case 55 -> 10;
            case 56 -> 60;
            case 57 -> 22;
            case 58 -> 29;
            case 59 -> 32;
            case 60 -> 36;
            case 61 -> 47;
            case 62 -> 59;
            default -> 57;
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
        AutoArmor.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_617() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "eZW*}]eZ@vqR\u007f\u0011@hqGx`\u00105 ";
        objectArray[1] = "GrsceAGrd?iN]9d!i[ZH0y>";
        objectArray[2] = "D&*3MBX<(oWVH?c~PENz>xKCB:*3lR_ $sX";
        objectArray[3] = "\u0015\u001f^v`t\u001e\u0010O9\u0001z\u0015\u001bKc";
        objectArray[4] = "DB>-LSXX<qVGH[w`RON^--WK[\\w\u021c";
        objectArray[5] = Boolean.TYPE;
        AutoArmor.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "FQ^a(jFQI=$e\\\u001aI#$p[k\u001b|u7";
        objectArray[7] = "\u001a%1\t\u0012#\u0006?3U\b7\u0016<xD\u000f$\u0010y%B\u0014\"\u001c91\t\"9\u001a;3F\u000e\u0005\u0010#\"N\u000e1";
        objectArray[8] = "l\u0015 :J\u0019g\u001a1u-\u001br\u00111>\u0016";
        objectArray[9] = Integer.TYPE;
        AutoArmor.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = "nh<43Ep`&{QYw}";
        objectArray[11] = "\u001a&_n>J\u0011)N!RI\u001f+Ln~";
        objectArray[12] = "U(($I0I2*xS$Y1aiW,_4;$Z5St:~R)It\u0006dM T. xB\u0010N3#y";
        objectArray[13] = Void.TYPE;
        AutoArmor.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "O\u0010\u000fk@\u0007S\n\r7Z\u0013C\tF&^\u001bE\f\u001ck[\u001fP\u000eF\u01e8";
        objectArray[15] = "JR";
        objectArray[16] = "\r6\u0007/fJ\r6\u0010sjE\u0017}\u0010mjP\u0010\fG2<";
        objectArray[17] = "\u0018RAjF\u0012\u0004HC6\\\u0006\u0014K\b'[\u0015\u0012\u000eS0]\u000b\u0004\u000er-Y\u0002\u0005";
        objectArray[18] = "%\u0017V(\"E9\rTt8Q)\u000e\u001fe?B/KBc$D#\u000bV(\u001eE'\u0007Tt\u0003U>\u0011Xh7";
        objectArray[19] = "Sp\u001a)z\u007fMx\u0000f\u0003oXz$)'btp\u001c";
        objectArray[20] = "u\u0003~\u0019\nei\u0019|E\u0010qy\u001a7T\u0014y\u007f\u001fm\u0019\u0011}j\u001d7\u015d";
        objectArray[21] = "BE\u001cf\u0002uBE\u000b:\u000ezX\u000e\u000b$\u000eo_\u007fY\u007fV%";
        objectArray[22] = "{r:\u0012TWp}+]7Zep$6\u0002Xtc8\u001a\u0015U";
        objectArray[23] = " H\n\"&0>@\u0010mY0/\\\u0019";
        objectArray[24] = "2Iuo@U.Sw3ZA>P<\"^I8Ufo\u0144";
        objectArray[25] = "W,M9)\u007f\\#\\vTjN9^5";
        objectArray[26] = Long.TYPE;
        AutoArmor.listOfString_2[26] = "java/lang/Long";
        objectArray[27] = "i\")\\,ru8+\u00006fe;`\u00112nc>:\\?wo~;\u00067ku~\u0019\u001d,kb\u0005:\u001b2t";
        objectArray[28] = ">ya@x} q{\u000f0}:{cH9fzHeD2a7ycD";
        objectArray[29] = "d\u001d,\u0004\u0007=o\u0012=Ke>`\u001b";
        objectArray[30] = "R\tFTdPN\u0013D\b~D^\u0010\u000f\u0019zLX\u0015UTwUTUf\u0016yG\\\u0017R";
        objectArray[31] = "+Oc',H'GbleD'Mcf%\t=TgeeD'Nm|9U-Nz'\nS'Mgj\u000fH=Bbl";
        objectArray[32] = Double.TYPE;
        AutoArmor.listOfString_2[32] = "java/lang/Double";
        objectArray[33] = "P$\fo\u0005%L>\u000e3\u001f1\\=E\"\u001b9Z8\u001fo\u0016 Vx\u001e5\u001e<Lx\"5\u0012=j\"\u0002-\u0004";
        objectArray[34] = "^ZiCV\u0000@Rs\f\u001b\u001aZXjP\n\u0010ZO1C\f\u001aYR|\f9\u0001[VvA1\u001b@^xG\n";
        objectArray[35] = "~\u00182>km`\u0010(q&wz\u001a1-7}z\rj>1wy\u0010'q\u0004l{\u0014-<\u0017}r\u001c6:+{q";
        objectArray[36] = Float.TYPE;
        AutoArmor.listOfString_2[36] = "java/lang/Float";
        objectArray[37] = "\u0016i1,Gp\u0016i&pK\u007f\f\"&nKj\u000bSt:\u0013*";
        objectArray[38] = "\u0002u\u001fbAz\u0002u\b>Mu\u0018>\b M`\u001fO^\u007f\u001e\"";
        objectArray[39] = "VYLi(yVY[5$vL\u0012[+$cKc\t\u007fu\"";
        objectArray[40] = "\u001e\u0002\u001c#d-\u001e\u0002\u000b\u007fh\"\u0004I\u000bah7\u00038Y:0v";
        objectArray[41] = "g+o\u000b$yy#uDGm}n\\\u0004~~t";
        objectArray[42] = "d\u0010V\u0005o8h\u0018WN&4h\u0012VDfyd\u0010WGm4sQv^d#n\u0012Z[";
        objectArray[43] = " Vb&(o>^xiEu&[q$rs%Y";
        objectArray[44] = "q]lCY\u000bq]{\u001fU\u0004k\u0016{\u0001U\u0011lg.U\fR";
        objectArray[45] = "Sz\nJ}WMr\u0010\u0005\u001aV\\i\u001d_<P";
        objectArray[46] = "\u0016[\u0003z\u0018@\u0016[\u0014&\u0014O\f\u0010\u00148\u0014Z\u000baFgG\u001b";
        objectArray[47] = "J\u001cK\u007f:\u001eJ\u001c\\#6\u0011PW\\=6\u0004W&\u000ebeE\u0000\u001aS0$\u0004{H\fcd";
        objectArray[48] = ")\\,C\u007fW)\\;\u001fsX3\u0017;\u0001sM4fm\\!\n";
        objectArray[49] = "<\u001fMoz\u0000 \u0005O3`\u00140\u0006\u0004\"d\u001c6\u0003^oa\u0018#\u0001\u0004\u02c2";
        objectArray[50] = ":w";
        objectArray[51] = "\u00136.+S8:\u000f21Qd \u001b\"2\u001au'\b$wGs<\u000e(7S8\u001b\u001f5-]x/A";
        objectArray[52] = "\u001cL`6\u001aa\u0002Dzy{v\u001cHu#G";
        objectArray[53] = "@\u001a9vsRK\u0015(9\u0019Q_\u0019#r";
        objectArray[54] = "h\u0019(ue\u0019t\u0003*)\u007f\rd\u0000a8{\u0005b\u0005;uv\u001cnE=>y\bb\u0019a\tr\u0002c\u000e=\u0018x\u0002s\u000e7/";
        objectArray[55] = "gJ\fY\u001a\u0018lE\u001d\u0016g\u0000\u007fB\u0014_";
        objectArray[56] = "\",\u0001\u0000@.>6\u0003\\Z:.5HM^2(0\u0012\u0000S+$p\u0000KS/8,\u0003\u0000_4)+\nK\u001c\u0016\":\u0013BW\u0018,*\u0003I])4";
        objectArray[57] = "K\\AD\u0010]UT[\u000bX]O^CLQF\u000f\u007fXJRM@SdPNXMTRW";
        objectArray[58] = "\u0004\u0004n\u007fD2\u0018\u001el#^&\b\u001d'2Z.\u000e\u0018}\u007fW7\u0002Xo4W3\u001e\u0004l\u007f[(\u000f\u0003e4\u0018\n\u0004\u0012|=S";
        objectArray[59] = "!m K]\u001e\bT<Q_B\u0012@,R\u0014S\u0015S*\u0017IU\u000eU&W]\u001e)D;MS^\u001d\u001a";
        objectArray[60] = "\u0001I)Ah\u0004\u001dS+\u001dr\u0010\rP`\fu\u0003\u000b\u0015+\u0019\u007f\u001f\u001a\u0015=\u001ax\u0002\rI'\r\u007f_=N,\u001cy\u0003\u0007Y+\u001dX\u0010\u001d^";
        objectArray[61] = "@lGw&\t@lP+*\u0006Z'P5*\u0013]V\u0002nyS";
        objectArray[62] = "\n\u0007z}\u0010\u0006\u0014\u000f`2X\u0006\u000e\u0005xuQ\u001dN$eZK\u001d\u0003\u0012esP";
        objectArray[63] = "\u001c`Q?p?\u001c`Fc|0\u0006+F}|%\u0001Z\u0014#$a";
        objectArray[64] = "\u0002A`\u0016z\u0000\u0002AwJv\u000f\u0018\nwTv\u001a\u001f{ \u0000$_";
        objectArray[65] = "b_rCc1b_e\u001fo>x\u0014e\u0001o+\u007fe4[;k";
        objectArray[66] = "up\u000eo0\u0003ij\f3*\u0017yiG\".\u001f\u007fl\u001do#\u0006s,\f7'\u0018nqG/'\u0002mm\u001b*l3lg\u00075\u0012\u0017yi\f5";
        objectArray[67] = "\u0011\u001de?n\u001d\u0011\u001drcb\u0012\u000bVr}b\u0007\f'#$:B";
        objectArray[68] = "aZ_I&~}@]\u0015<jmC\u0016\u0004;yk\u0006]\u00111ez\u0006L\u001e$n mN\u0002:\u007fMIV\u00041gbIZ\u000b1";
        objectArray[69] = "H!~`i:E=om\u00142I>\u000e0+?@>1v~mOB45v9X}r`$6$";
        objectArray[70] = "\u00125\r:;P\rb\u0006<Q[\t2\u0005:\u0006\u0005WbZV+H\u00159_(,R\b=";
        objectArray[71] = "Ap\nq\u001d&\u0014l\fw$u\u0014xohNG\u0015hHtBs\u0003\u0014\r(\u0019|\u0019{StTz\u0016\u0014\u0005z\u001cy\u0014eE$[lx";
        objectArray[72] = "F(\u0014@>\"Bz\u0016MbM\u0001y\u000b]0\n\u0011\u0010\nKf<\u000fk\u000e@/u\u007f)W[=.\u0010-\u0005Y0r\u007f";
        objectArray[73] = " \u0014\rIN4h\u0015\u0011J\fQRh(e<\r\u0019\u0016VO\u0013j|^WS\u0010(";
        objectArray[74] = "\u007f~\u000b*\\E&-\u000f=!\u018dD/\u000f<BM/}N=E";
        objectArray[75] = "Mhz:MA\u0014;~-0\u0477v9~,SI\u001dk?-T";
        objectArray[76] = "HQ_\u007fJ\u0001\u0011\u0002[h7\u04d7s\u0000[iT\t\u0018R\u001ahS";
        objectArray[77] = "*03Oe1};c\u0006],7G<\u0005!7%\n5\b  |5*D>+L6a\na(=s9\u0012=M";
        objectArray[78] = "TOnJF\u0002\u0016\f9J!\t\u0003\u0015aNH\u0005:\u001ba^LcXK{\u001fD\u0012\u001d\u0013cC!";
        objectArray[79] = "0s]^)Ow(\u0013[U_m I^\u0002\u000f5s\u00132i\u000f|!QL.T2$";
        objectArray[80] = "j7lH=`>m(\tC\u01c4\u0003|(\t.,>|4G!^";
        objectArray[81] = "8\u0004ZBYu>\u0015X\u0014`b2\u0015b\u0012_{;\u0015]T\n)4iSGX|3\u0018\u0013\u0019\u001fi_";
        objectArray[82] = "\u000eF\u0001@>(\u0003Z\u0010MC7\u001fYq\u0010|-\u0006YNV)\u007f\t%K\u0015!+\u001e\u001a\r@s$b\u001fNH'3]Y\u001b\u001a(O";
        objectArray[83] = ":R\u000es\u0014g<C\f%-d0C6#\u0012i9C\teG;6?";
        objectArray[84] = "_D\u000f\u00076c\u0006\u0017\u000b\u0010K\u02a3d\u0016Y\u00063j\u0004H\f\u0019'\r\tTJ\u0017{2\u0016\u0018T\u001cK1ZX[\u00065v\u0001\u0016^z.f_YG\u0001*m\u0016\u00107\u001c0|_K\u000e\u00115}X(P\u0017sg]DV\u0006q1dM\u000e\u0013v\u007f\u0002VE\u0016t\rX\u0011IF.|\u001dIQ\u001aK";
        objectArray[85] = ".hN\u001b\u0011dflC{\u0006j\"qC\u001749g(\u0014{_9.}X\u0005\u0018b`x$\u0016\u001fz3!\u001b\tSd8\u0011";
        objectArray[86] = "1\u0006q\u001dk\u0012hUu\n\u0016\u0015\n\u00047XuCeT \u000ev|d\u0014q\u0003)\u00134\u0003'\u0000\u0016";
        objectArray[87] = "@;\tv\u001fGM2A4.GJ:P3vRP*^$.\u0005E-K/N[\u00102_H\u0012\u0002UmV9WZM13";
        objectArray[88] = "\u0012\u000fI/X!ST\u0019- s\n]C-w,R\b\u0018AYdV]_0Ew\u0013\u0000";
        objectArray[89] = "_U5P\u0000:\u001d\u0016bPg%\u0006\f#T 5oTgG[>\u001e\u0011?_\u0007[_U5P\u0000:\u001d\u0016bPg";
        objectArray[90] = "}\f\u0006\n&Q$_\u0002\u001d[\u00f0F\\\u0000\u00077C8\u001b[I2?x\u000eB\u000f<_&[]\u001b[";
        objectArray[91] = "<je<aHe9a+\u001c\u01aa\u0007j>1v[`g\" {";
        objectArray[92] = "f\u001f^\u000e\u0011&1\u0014\u000eG)5mY|IU aOHID\u001fgIT[H7z^5XU'm\u0015\nG\u00199f%\t\u000bY6|[NP\u00173\u0000YWX\u0017jbLSYPZ";
        objectArray[93] = "fZl4O p\u001bb%>/kL{:[#k[h3>+f\u001cp'E/mU9WU3`Dp9CrnU\u0001";
        objectArray[94] = "'Bu\u001aJZs\u00181[4\u02e2NDpU\b\u0001?\u0001(MTd";
        objectArray[95] = "\u0001o-1A\u0001Vd}xy\u0012\n)\nw\u0003\u0014\r4\"k\u0005\fg8:w\u0014MX'vi\u001f}\u001f>\u007f3\bB\u001e+xly";
        objectArray[96] = "P.c:\tl\t}g-t\u03cck\u007fg,\u0017d\u0000-&-\u0010";
        objectArray[97] = "\fY]}\u0019\\\u0006S\u0003-\u007fQ\u000f\\l.@Z\u0007LSh\u0015\b\b0P-\u0001\u0004\u0006A\u0015u\u0019Xc";
        objectArray[98] = "RK\u001bMF~\u0013\u0010KO>,J\u0019\u0011Ois\u0012MD#G;\u0016\u0019\rR[(SD";
        objectArray[99] = "fQj4\u0018g!\u000b3a\u001a\u001asl65\u0013\u007ff\u00155b\u0013{`l65\u0013\u007ff\u00155b\u0013{`l";
        objectArray[100] = "X{n;(A\u0000+vd58\u0004'w`-T6s2<w\u0000ate|2_\u0001*0c&8";
        objectArray[101] = "`\u0002\u0015#!\u0007f\u001eD8G\nv\u0000s #\u0018v|\u0017v%\u0001gCQ#w\u000e\u001b";
        objectArray[102] = "l^.b6D;U~+\u000eYq-?<iB\n\t9$c\b5\u0016u:h86];ekIs\u0005#9\u000e";
        objectArray[103] = "af\b{\u001a3z-\ryh:i#a#\u0003nu/\u001a'\b'<_";
        objectArray[104] = "c^\u0012\\\\arN\u0011^7\u007fpD\u00138\r&\u007fP\u0013\u0007Ks-_o";
        objectArray[105] = "E2I3\u001d\u0006\u0002i\u00076a\u0016\u0018a]36F@3\u0003_]F\t`E!\u001a\u001dGe";
        objectArray[106] = "_;Ul\u0004>\u0006hQ{y\u04d6djQz\u001a6\u000f8\u0010{\u001d";
        objectArray[107] = "\u0003Os&0gDK|5d\u0001@\u001eq?v}W\tE3q}[\u0015q%\r8\u0007N~?bf[\u0003x0\r0UK{2|p\u000b\fn^";
        objectArray[108] = "= xI,ads|^Q\u0521\u0006!<I<?9>pW7\u000f:r0X-q})~]Qjmw1D*nf>x4";
        objectArray[109] = "l\u0013d\t\fBr\u0019m\u001e7B}\u001fj\u0019`\u0016'M4H7Qn\u0014o\u0016EI|J5";
        objectArray[110] = "\u0006i\u0005^nW\u0017y\u0006\\\u0005O\u0011x>WuSx?AD9J\tz\u0019\\e/";
        objectArray[111] = "b1\u00141G ;b\u0010&:\u038fY6Fv\u0004\u007f%;O>F";
        objectArray[112] = "!PehDV!\u0001eb@l}\r`a\u001e\u0000O^%9Hl$Yb=\u001c\u001da\u0001zay";
        objectArray[113] = "\bq(B\u0005w\u0005x`\u00004q\u000e`\u007f\u00004:\f#w\u0010EzRdb|";
        objectArray[114] = "#!h\u001cNGzrl\u000b3\u0186\u0018pl\nPOs\"-\u000bW";
        objectArray[115] = "R\u0007\u001dogx\u001a\b\u0012d\u001e\u0440#\u0017\trs:\u001e\u0017\u0015<|";
        objectArray[116] = "@&Ve\"n\u0019uRr_\u0132{q\u0002 \"}\u0015(Q$5";
        objectArray[117] = "qzIp\b'&:Oo9\u03a0\u001eh\tvT'!wEh_\u0017\"<\u000b7\\fgd\u0013k9";
        objectArray[118] = "\u000f+ |*a\u001e*9l\u0012w\u0005\u007f8u{t\u007f-7ojw\u001fsbp~\u0010";
        objectArray[119] = "g`#w\u001bG>3'`f\u04e0\\1'a\u0005O7cf`\u0002";
        objectArray[120] = "\u00104\u0010A*\u001c\u001d(\u0001LW\u0010\u001b1\u001cB6\u001d\u0007\u0014\rZWAC5\u0004Wh\u0007\u0016g\u000b+kB\u0002k\u0005Z.\u001a\u001a7`";
        objectArray[121] = "\u0013\u0010\u0006^-l\f\\\u0018U\u001d6\u0013\u0010\u001bTq\u0004A]E\u000b\u001doG\u0012GVl*\u001f\n\u001b3";
        objectArray[122] = "^\u0010\u0010\u0002$`\u001fK@\u0000\\2FB\u001a\u0000\u000bm\u001e\u0016Gl%%\u001aB\u0006\u001d96_\u001f";
        objectArray[123] = "x wr(\u001c(!fvA\u02c0\u0015|.e}\u001ed9v}!";
        objectArray[124] = "|,%62pc{.0X{g+-6\u000f%8yyZ\"h{ w$%rf$";
        objectArray[125] = "\u001f^n\u000flX\u0004[<\u000b\u0016Z\u0015\u0006/\u0002QJ|\u0003nSw\u0015\u0018\t9\u000b+$\u001f^n\u000flX\u0004[<\u000b\u0016";
        objectArray[126] = "O>Ow\u0002\bZ:N02\u0007U X(_\u00113!\u0013'\\\u000fVgL;Hj";
        objectArray[127] = "&\u007f\u0006\u0016HIj0\u001b@/Zrk\u0007DhJ\u001b1\u0014UWC{oAJC$&\u007f\u0006\u0016HIj0\u001b@/";
        objectArray[128] = "\u0012L-+Kj\t\u0007()9w\u001a\tDsR7\u0006\u0005?wY~Ouuy\u0001i\u001b\u00045'F|w";
        objectArray[129] = "X\u001e7\u0000\"\u0016\r\u00021\u0006\u001bC\f\u0006W\r\u007fQ\fz3[yH\u001dEu\u000e+Ga";
        objectArray[130] = "d\u0005<o G,\u00011\u000f7Ih\u001c1c\u0005\u0018)Gl1RYf\u001a7l AtDm\u000f7O/\r&t3DfDV";
        objectArray[131] = "Q)\u0014\u0007p\u001b\r&C\u001a)$\u0007-\u00039'O\u000b-\u0003awM\by\u0001\u0002wC\u00072\u0001a";
        objectArray[132] = "\u001a94\u001c:z\u00148)\u0019Yi\u0002d+rc>X9SUa{\n9\"D`b\u001a\u0001";
        objectArray[133] = "^/\u000fU=m\u0017>J]_y\n2\u001eG\u0004v\t/u\u001a1n\u00164\u0015Ddq\u0002SI\u001d!.\u000b\"\fE9rnb\u001a\u001c:~\u001f\"D[/\u0012";
        objectArray[134] = "[@O2[\t_\u0012M?\u0007f\u000e\u001fI8\\\u000b<\u0011P/Uf\u0007\u0013\u000f#H\u001d\u0003\u0018Fj8";
        objectArray[135] = "\u0014\u0011\u0004,\u0004b\u0013G\f*Q\fV\u0016\u001b\r]jF\u0016\u0003\"Y`-G^8\bi\\\u0002\u0006 T\f\u001c\u0014_#X}\\J\u001864";
        objectArray[136] = "\u0016`Y\u001fEJ\u001beX\u0018&\b\u001dg(\u001aH\u000f\b|HD\u001d\u0010\u001c\u001b\u0019K\u001e\u0016\u001cjY\u0015Y\u0003p";
        objectArray[137] = "\u0017]\u001d\u0004G\u0011^LX\f%\n@F\u001f4C\u0010JG\u001b\u0012_\u001f'\u0018XE\u001e\u0015]E\u0019JAU'\u001d^\u000b\u0019\u000bVX\u0006\u0013En\u001b\u0018\u0019I@\u001f^@\u0001\u0015%R\u001e_[\u0010T\u0017FG\u0007u\u0019WY\u001d\u0002\u0004\\\u000fAAgDJVBM\u0016\u0004\u0014\u0011W!";
        objectArray[138] = "`Pi\u0017\u001ed0Qx\u0013w\u020b\r]i\u001e\u001ejj\rh\u000f\u001a";
        objectArray[139] = "%W\ttGb>R[p=z!\rZJTz;\u00065u\u0001\"'ZQ\u007fVz{k";
        objectArray[140] = "aHM\u000e\u0006ZkB\u0013^`_ul\u0019\u001f\u001cO\u000e\u001dE\u0019\\[\u007fX\u001d\u0001\u0000>";
        objectArray[141] = "\u0000\tU WDYZQ7*g;\u000e\u00100I[U\u0018Q>X";
        objectArray[142] = "z\u001bA /kfGH|L:u_h+04dBH6L7iL\u001b+*0r@ZMs6hQX'&6hB%";
        objectArray[143] = "\u00108\u0007\u000bR\u0018Ik\u0003\u001c/\u011f+9C\u000bBF\u0014&\u000f\u0015Iv\u0017mAJJ\u0007R5Y\u0016/";
        objectArray[144] = "Y[j\u001eN7\u000eP:Wv*D }H\u0013\u0006F\u001c`]\u001f![\f@C-/X\u001d\u0001H\n6RQ>WF(Ya=\u001b\u0006'C\u001fz@H\"?]8[J.N\u0018`C\u0016K";
        objectArray[145] = "H\u001dYEy.WQGNItH\u001dDO%F\u001aP\u001f\u0016I/K\u001d\\O)q\u001e\u0002H(";
        objectArray[146] = "Gqzbv\u0003Jt{e\u0015ULv\u000bg{FYmk9.YM\n";
        objectArray[147] = "\u0002JUAeQ[\u0019QV\u0018\u01b39\u0018\u0003@`XYFV_t?\u0007H\u0011D\u007f_Y\u001d\u000eP\u0018\u0003\u0000XQYiFX@\r<)P\u0001C\u0001Mi\u000eFVm";
        objectArray[148] = "c!h\u0013\u0010ji+6Cvvk,=zL1n,%E\nd<#Y";
        objectArray[149] = "]Bkk`e\t\u0018/*\u001e\u02f34\u0011mf/%\nE7\"n";
        objectArray[150] = "\f\fZ[}IU_^L\u0000\u03f37\u000b\u001fKcVY\u001d^Er";
        objectArray[151] = "9\f}\u0004\u0014 n\u0007-M,=$yr^@16\\rR,1#K{\u000f\u0013.oUp?\u0010e!\nsNU=9V\u0016";
        objectArray[152] = "[cVq(#\f#Pn\u0019\u010b4e\u00137tkEy\u0000r)\u0013Y`\u0017g),F,\tl\u0019-Z`\u0012mys\u000f\u007f\u0006\n";
        objectArray[153] = "\n\u0018\u0003\u0006\u001b!\u000bYC\u000f\u001a\u0011IMG\u001c\u0007k^fY\u0007 lWD>[YsW\\\u0001\u001d\f!X \u0004^\u0004uO\u001fB\u000bVz3";
        objectArray[154] = "c>\u001aO\u00179d7\u001fGR\u0000v\u0007^\fQec~][Qae\u0007^\fQec~][Qae\u0007";
        objectArray[155] = "\u001aXIS9,\u001f\u0010\u001e#%!\u001e\u0005Ctr\u007fI]/S2*\u0013\u0013L\u001b6'";
        objectArray[156] = "\u0003Jm`8iZ\u0019iwE\u051a8\u001biv&aSI(w!";
        objectArray[157] = "F\u0001 \br0\u001fR$\u001f\u000f\u01d6}Q!\u000b3;\f\u0014y\u0013o";
        objectArray[158] = "\u007f1-m](8jch!8\"b9mvhz1l\u0001\u001dh3c!\u007fZ3}f";
        objectArray[159] = "\u0011\u000bG:\u0004SVP\t?xCLXS:/\u0013\u0014\n\u000bVD\u0013]YK(\u0003H\u0013\\";
        objectArray[160] = "\u001e\u001dz}Lt\u0000\u0017sjwt\u000f\u0011tm  UC*=wg\u001c\u001aqb\u0005\u007f\u000eD+";
        objectArray[161] = "RHY/\n-\u001e\u0007Dym!\tD{y\t=\u00028\u001b~\u00118\bXE+\u000e,o";
        objectArray[162] = "\u001dqXI{\u001fHqXZ\u0006\u0014Y_MCz\u0004\".\u0011E:\u0010SkI]fu";
        objectArray[163] = "\u000eM\u000bI!\u001fH\u0012\u0017]D\u001b\u000f\u0011\u001fN8\u001d\t|\u001bM9\u001e\u0018\u0004\n]:\u001cs";
        objectArray[164] = "Dy\u001ef\u0011\u001c\u00168\u001faw\f\u00149+d\f\u0016\u0013$\u0011d\u000b\u0006y|N\u007f\u0010\u0012\u00194\u001cgOLyxIn\u0014\u0011\u0012*\bo\u0013w";
        objectArray[165] = "\nV_\n.c\u0015\u001aA\u0001\u001e9\nVB\u0000r\u000b\\\u0013\u001fX\"\\\u001dW_\u0001 \"\u001aMB\u0005\u001e`^T\u001e\u0002o%\u0006LBg";
        objectArray[166] = "\u0005$a\u001f\u001f-\u000380\u0004y \u0013&\u001a\u0018\bODe;\u0011\u0005p\u00020i\u001ey";
        objectArray[167] = "on;D\rfj&l4\u0011kk31cF5;j]^\u0014lo8-U\u001b1e";
        objectArray[168] = "FqoY0/Y&d_Z$]vgY\rz\u0000\"=5 7A}=K'-\\y";
        objectArray[169] = "\u0014\u001axg`VMI|p\u001d\u03ed/\u001d=w~IA\u000b|yo";
        objectArray[170] = "){x<\u007fXp(|+\u0002\u047f\u0012+~1nJll%\u007fk";
        objectArray[171] = "_L\u0016\u0006*UQM\u000b\u0003IFG\u0011\ths\u0011\u001cEqZ\"\u0016Q\u0004\n^)_\u0018t";
        objectArray[172] = "P^$VN~BA,\u0002.dMDg\u0000Hsl_x\u0000knTZ|\u0016.n\f\u0002|\\Jd[Z m";
        objectArray[173] = "rz\u001b\u0013W\u001525]N\u0003j.)\u001d\u0017\u0001\u0006\u001c\u007f]M[WK)\u001d\n\u000bZt6Q\u0014\u0000j";
        objectArray[174] = "W&\u0006[\u000b.\u001f\"\u000b;\u0017,J;\u0000lFq\u0016ol\u0002G7Cn\u0013B\bq\u001e:";
        objectArray[175] = "\u0019dS}\u0003\u0005^?\u001dx\u007f\u0016\\'Ju\u0004{\u001feAu\u0003DY0\u0013z\u007fG\u001c$\u001ft\u000e\u0002D<C\u0011";
        objectArray[176] = "\u001c\u0004\"=)\u007f\u0003H<6\u0019%\u001c\u0004?7u\u0017NIfa\u0019~\u001f\u0004'7y J\u001b3P";
        objectArray[177] = "P|\u000bnq\u0003\u0018x\u0006\u000ef\r\\e\u0006bT]\u001f>P\u000e:_Fw\u0006lh\u001d]<\n\u000e{\u000b\u0019<\u00101z\u001e\u001eca";
        objectArray[178] = "P/6H\"\u0001Ox=NH\nK(>H\u001fT\u001a{`$2\u0019W#dZ5\u0003J'";
        objectArray[179] = "F,b\t\u0004\u001cK0s\u0004y\u0001G*u\u001d\u0014{\u0010pp\u0007\u0005DV%\"\byA\u0015-v\u001fF\u0007@\u007fyc";
        objectArray[180] = "\u0017]M!a-\u001a\u0018D.\u001e5\u0018`G|x \u0001\fB4/";
        Object[] objectArray2 = objectArray;
        objectArray[181] = "6S\u0001 %>o\u0000\u00057X\u01f9\rPPl16iZZ2a";
    }

    private static Class calcClass_545(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoArmor.calcInt_734(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoArmor.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1635(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1636(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1637(long l, long l2) {
        int n = AutoArmor.calcInt_734(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoArmor.calcClass_545(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoArmor.calcClass_545(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoArmor.calcField_1635(clazz3, string2, clazz2)) != null) {
                    AutoArmor.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoArmor.calcField_1636(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoArmor.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoArmor.calcClass_545(224404080879900L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1635(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1636(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1637(long l, long l2) {
        int n = AutoArmor.calcInt_734(l, l2);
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
                clazz3 = AutoArmor.calcClass_545(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoArmor.calcClass_545(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoArmor.calcMethod_1635(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoArmor.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoArmor.calcClass_545(224404080879900L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoArmor.calcMethod_1636(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoArmor.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoArmor.calcClass_545(224404080879900L, 0L);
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

    private static MethodHandle calcMethodHandle_545(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == 'l' || c == '\u00c4' || c == 'w') {
                field = AutoArmor.calcField_1637(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoArmor.calcMethod_1637(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_729(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoArmor.calcMethodHandle_545(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_821(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoArmor.class, "calcObject_728", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoArmor.class, "calcInt_733", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoArmor.class, "calcObject_729", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

