/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import baritone.api.IBaritoneProvider;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalComposite;
import baritone.api.pathing.goals.GoalNear;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.Rotation;
import baritone.api.utils.RotationUtils;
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
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.ShulkerBoxScreen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinShulkerBoxMenu;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.screen.EventScreen$Change;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.EXACTCOLORMode;
import org.rusherhack.client.impl.GoalBlockUtil;
import org.rusherhack.client.impl.ItemStackUtil;
import org.rusherhack.client.impl.ItemStackUtil2;
import org.rusherhack.client.impl.Mode23_2;
import org.rusherhack.client.impl.PULLINGPUTTINGMode;
import org.rusherhack.client.impl.SettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoSorter
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private int intValue;
    private final NumberSetting<Integer> numberSetting;
    private BlockPos BlockPos;
    private ItemStackUtil2 itemStackUtil2;
    private int intValue_1;
    private long longValue;
    private final BooleanSetting booleanSetting_1;
    private final HashSet<ItemStackUtil2> hashSet;
    private final NumberSetting<Integer> numberSetting_1;
    private final HashSet<ItemStackUtil> hashSet_1;
    private final EnumSetting<Mode23_2> enumSetting;
    private PULLINGPUTTINGMode pULLINGPUTTINGMode;
    private BlockPos class_2338_1;
    private long longValue_1;
    private final NumberSetting<Integer> numberSetting_2;
    private final Timer timer;
    private ItemStackUtil2 itemStackUtil2_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final EnumSetting<EXACTCOLORMode> enumSetting_1;
    private long longValue_2;
    private static String string;
    private static final long longValue_3;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final long[] listOfLong_1;
    private static final Long[] listOfLong_2;
    private static final Map map_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_588;
    private static /* synthetic */ CallSite siteCS_590;
    private static /* synthetic */ CallSite siteCS_591;
    private static /* synthetic */ CallSite siteCS_592;
    private static /* synthetic */ CallSite siteCS_593;
    private static /* synthetic */ CallSite siteCS_594;
    private static /* synthetic */ CallSite siteCS_595;
    private static /* synthetic */ CallSite siteCS_596;
    private static /* synthetic */ CallSite siteCS_597;
    private static /* synthetic */ CallSite siteCS_599;
    private static /* synthetic */ CallSite siteCS_600;
    private static /* synthetic */ CallSite siteCS_601;
    private static /* synthetic */ CallSite siteCS_602;
    private static /* synthetic */ CallSite siteCS_603;
    private static /* synthetic */ CallSite siteCS_604;
    private static /* synthetic */ CallSite siteCS_605;
    private static /* synthetic */ CallSite siteCS_606;
    private static /* synthetic */ CallSite siteCS_607;
    private static /* synthetic */ CallSite siteCS_608;
    private static /* synthetic */ CallSite siteCS_609;
    private static /* synthetic */ CallSite siteCS_610;
    private static /* synthetic */ CallSite siteCS_611;
    private static /* synthetic */ CallSite siteCS_612;
    private static /* synthetic */ CallSite siteCS_613;
    private static /* synthetic */ CallSite siteCS_614;
    private static /* synthetic */ CallSite siteCS_615;
    private static /* synthetic */ CallSite siteCS_616;
    private static /* synthetic */ CallSite siteCS_617;
    private static /* synthetic */ CallSite siteCS_618;
    private static /* synthetic */ CallSite siteCS_619;
    private static /* synthetic */ CallSite siteCS_620;
    private static /* synthetic */ CallSite siteCS_622;
    private static /* synthetic */ CallSite siteCS_623;
    private static /* synthetic */ CallSite siteCS_624;
    private static /* synthetic */ CallSite siteCS_625;
    private static /* synthetic */ CallSite siteCS_627;
    private static /* synthetic */ CallSite siteCS_628;
    private static /* synthetic */ CallSite siteCS_630;
    private static /* synthetic */ CallSite siteCS_632;
    private static /* synthetic */ CallSite siteCS_633;
    private static /* synthetic */ CallSite siteCS_634;
    private static /* synthetic */ CallSite siteCS_635;
    private static /* synthetic */ CallSite siteCS_636;
    private static /* synthetic */ CallSite siteCS_637;
    private static /* synthetic */ CallSite siteCS_639;
    private static /* synthetic */ CallSite siteCS_642;
    private static /* synthetic */ CallSite siteCS_643;
    private static /* synthetic */ CallSite siteCS_644;
    private static /* synthetic */ CallSite siteCS_645;
    private static /* synthetic */ CallSite siteCS_646;
    private static /* synthetic */ CallSite siteCS_647;
    private static /* synthetic */ CallSite siteCS_648;
    private static /* synthetic */ CallSite siteCS_649;
    private static /* synthetic */ CallSite siteCS_650;
    private static /* synthetic */ CallSite siteCS_652;
    private static /* synthetic */ CallSite siteCS_653;
    private static /* synthetic */ CallSite siteCS_654;
    private static /* synthetic */ CallSite siteCS_655;
    private static /* synthetic */ CallSite siteCS_656;
    private static /* synthetic */ CallSite siteCS_657;
    private static /* synthetic */ CallSite siteCS_658;
    private static /* synthetic */ CallSite siteCS_659;
    private static /* synthetic */ CallSite siteCS_660;
    private static /* synthetic */ CallSite siteCS_661;
    private static /* synthetic */ CallSite siteCS_662;
    private static /* synthetic */ CallSite siteCS_663;

    /*
     * Unable to fully structure code
     */
    private PULLINGPUTTINGMode getPULLINGPUTTINGMode() {
        var1_1 = AutoSorter.longValue_3 ^ 1352467967152L;
        var3_2 = AutoSorter.getString();
        var4_3 = this;
        if (!InventoryUtils.isInventoryFull()) {
            v0 = var4_3;
            if (var3_2 == null) {
                this = AutoSorter.plainSite_591(v0, -6222505335440723589L, var1_1);
                if (this != null) {
                    AutoSorter.plainSite_592(var4_3, (ItemStackUtil2)this, -6218943083350980381L, var1_1);
                    return PULLINGPUTTINGMode.PULLING;
                } else {
                    ** GOTO lbl-1000
                }
            }
        } else lbl-1000:
        // 3 sources

        {
            v0 = var4_3;
        }
        if ((this = AutoSorter.plainSite_593(v0, -6217366247244035840L, var1_1)) != null) {
            AutoSorter.plainSite_594(var4_3, (ItemStackUtil2)this, -6218943083350980381L, var1_1);
            return PULLINGPUTTINGMode.PUTTING;
        }
        AutoSorter.plainSite_595(-6223593033799917885L, var1_1).getCopyOnWriteArrayListManager().send(NotificationType.INFO, Notification.calcString_1223(AutoSorter.plainSite_596(11233, 5662970396927042551L ^ var1_1)));
        var4_3.booleanSetting.setValue((boolean)(2 & 5));
        return PULLINGPUTTINGMode.IDLING;
    }

    @Subscribe
    private void setEventRender3D(EventRender3D eventRender3D) {
        block12: {
            Iterator<ItemStackUtil2> iterator;
            ItemStackUtil2 itemStackUtil2;
            String string;
            long l;
            block11: {
                Iterator<ItemStackUtil2> iterator2;
                AutoSorter autoSorter;
                block10: {
                    Iterator<ItemStackUtil2> iterator3;
                    IRenderer3D iRenderer3D;
                    block9: {
                        l = longValue_3 ^ 0x78394101BC5L;
                        string = AutoSorter.getString();
                        autoSorter = this;
                        if (!((Boolean)autoSorter.booleanSetting_2.getValue()).booleanValue()) {
                            return;
                        }
                        EventRender3D eventRender3D2 = eventRender3D;
                        eventRender3D = eventRender3D2.getMatrixStack();
                        iRenderer3D = eventRender3D2.getRenderer();
                        iRenderer3D.begin((PoseStack)eventRender3D);
                        iterator3 = this = autoSorter.hashSet.iterator();
                        while (iterator3.hasNext()) {
                            itemStackUtil2 = (ItemStackUtil2)this.next();
                            iterator3 = this;
                            AutoSorter.plainSite_599(itemStackUtil2, iRenderer3D, -2393442467460842265L, l);
                            if (string == null) {
                                continue;
                            }
                            break block9;
                        }
                        iterator3 = autoSorter.hashSet_1.iterator();
                    }
                    iterator2 = this = iterator3;
                    while (iterator2.hasNext()) {
                        itemStackUtil2 = (ItemStackUtil)this.next();
                        iterator2 = this;
                        AutoSorter.plainSite_600(itemStackUtil2, iRenderer3D, -2387836080630832366L, l);
                        if (string == null) {
                            continue;
                        }
                        break block10;
                    }
                    iRenderer3D.end();
                    iterator2 = autoSorter.hashSet.iterator();
                }
                iterator = this = iterator2;
                while (iterator.hasNext()) {
                    itemStackUtil2 = this.next();
                    iterator = this;
                    AutoSorter.plainSite_601(itemStackUtil2, eventRender3D, -2395860941512491924L, l);
                    if (string == null) {
                        continue;
                    }
                    break block11;
                }
                iterator = autoSorter.hashSet_1.iterator();
            }
            Iterator<ItemStackUtil2> iterator4 = this = iterator;
            while (iterator4.hasNext()) {
                itemStackUtil2 = (ItemStackUtil)this.next();
                if (string == null) {
                    iterator4 = this;
                    AutoSorter.plainSite_602(itemStackUtil2, eventRender3D, -2395479395789868213L, l);
                    continue;
                }
                break block12;
            }
            AutoSorter.plainSite_603(-2383533806994960247L, l);
        }
    }

    @Override
    public void onEnable() {
        long l = longValue_3 ^ 0x69C422DD064AL;
        AutoSorter autoSorter = this;
        autoSorter.hashSet.clear();
        autoSorter.hashSet_1.clear();
    }

    private ItemStackUtil2 calcItemStackUtil2(BlockPos class_23382) {
        long l = longValue_3 ^ 0x62AABB6A1F60L;
        AutoSorter autoSorter = iterator;
        Iterator<ItemStackUtil> iterator = autoSorter.hashSet_1.iterator();
        String string = AutoSorter.getString();
        while (iterator.hasNext()) {
            ItemStackUtil2 itemStackUtil2 = (ItemStackUtil2)iterator.next();
            while (AutoSorter.plainSite_604(itemStackUtil2, class_23382, -2703837764936696332L, l)) {
                ItemStackUtil2 itemStackUtil22;
                itemStackUtil2 = itemStackUtil22;
                if (string != null) continue;
                return itemStackUtil2;
            }
        }
        return null;
    }

    @Subscribe(stage=Stage.PRE)
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block20: {
            Object object2;
            IRotationManager iRotationManager;
            BlockHitResult class_39652;
            block19: {
                boolean bl;
                block18: {
                    Object object3;
                    Rotation rotation;
                    String string;
                    block15: {
                        int n;
                        Object object4;
                        Object object5;
                        long l;
                        block17: {
                            int n2;
                            block16: {
                                l = longValue_3 ^ 0x1FFF56F86B94L;
                                string = AutoSorter.getString();
                                AutoSorter autoSorter = object5;
                                object5 = object;
                                object = autoSorter;
                                n2 = ((Boolean)((AutoSorter)object).booleanSetting.getValue()).booleanValue();
                                if (string != null) break block16;
                                if (n2 == 0) {
                                    return;
                                }
                                object4 = object;
                                if (string != null) break block17;
                                n2 = ((AutoSorter)object4).intValue;
                            }
                            if (n2 > 0) {
                                ((AutoSorter)object).intValue -= 4 ^ 5;
                                return;
                            }
                            object4 = object;
                        }
                        if (AutoSorter.plainSite_605(object4, -5866502621059543097L, l) == null) {
                            return;
                        }
                        object5 = null;
                        rotation = null;
                        class_39652 = AutoSorter.plainSite_607(AutoSorter.plainSite_606(object, -5866502621059543097L, l), -5856904952741536480L, l);
                        int n3 = ((BlockPos[])class_39652).length;
                        int n4 = n = 3 & 4;
                        while (n4 < n3) {
                            BlockPos class_23382 = class_39652[n];
                            Optional optional = RotationUtils.reachable((IPlayerContext)AutoSorter.plainSite_608(-5872003613277576138L, l).getPrimaryBaritone().getPlayerContext(), (BlockPos)class_23382);
                            n4 = optional.isPresent() ? 1 : 0;
                            if (string != null) continue;
                            if (n4 != 0) {
                                object5 = class_23382;
                                rotation = (Rotation)optional.get();
                                object3 = object5;
                                break block15;
                            }
                            n4 = ++n;
                        }
                        object3 = object5;
                    }
                    if (object3 == null || rotation == null) {
                        return;
                    }
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    bl = ((Player)class_7462).containerMenu instanceof InventoryMenu;
                    if (string != null) break block18;
                    if (!bl) {
                        ((AutoSorter)object).intValue = 3 >> 2;
                        return;
                    }
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    float f = rotation.getYaw();
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    ((Entity)ChatTypeDecoration).method_36456(f);
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    float f2 = rotation.getPitch();
                    LocalPlayer class_7464 = SaveAllCommand.player;
                    ((Entity)class_7464).method_36457(f2);
                    iRotationManager = RusherHackAPI.getRotationManager();
                    object2 = object5;
                    if (string != null) break block19;
                    bl = iRotationManager.isLookingAt((BlockPos)object2);
                }
                if (!bl) break block20;
                iRotationManager = RusherHackAPI.getRotationManager();
                object2 = object5;
            }
            class_39652 = iRotationManager.getLookRaycast((BlockPos)object2);
            Minecraft class_3105 = Globals.Minecraft;
            BlockHitResult class_39653 = class_39652;
            InteractionHand class_12682 = InteractionHand.MAIN_HAND;
            LocalPlayer class_7465 = class_3105.player;
            MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
            class_6362.method_2896(class_7465, class_12682, class_39653);
            Minecraft SaveOffCommand = Globals.Minecraft;
            InteractionHand class_12683 = InteractionHand.MAIN_HAND;
            LocalPlayer class_7466 = SaveOffCommand.player;
            class_7466.method_6104(class_12683);
            ((AutoSorter)object).intValue = (Integer)((AutoSorter)object).numberSetting_2.getValue();
        }
    }

    private ItemStackUtil2 calcItemStackUtil2_1(BlockPos class_23382) {
        long l = longValue_3 ^ 0x4BD215A6CA79L;
        AutoSorter autoSorter = iterator;
        Iterator<ItemStackUtil2> iterator = autoSorter.hashSet.iterator();
        String string = AutoSorter.getString();
        while (iterator.hasNext()) {
            ItemStackUtil2 itemStackUtil2 = (ItemStackUtil2)iterator.next();
            while (AutoSorter.plainSite_609(itemStackUtil2, class_23382, 1108765772423211245L, l)) {
                ItemStackUtil2 itemStackUtil22;
                itemStackUtil2 = itemStackUtil22;
                if (string != null) continue;
                return itemStackUtil2;
            }
        }
        return null;
    }

    public static /* synthetic */ ILogger calcILogger(AutoSorter autoSorter) {
        long l = longValue_3 ^ 0x7BAF666C5771L;
        return autoSorter.logger;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventScreenChange(EventScreen$Change var1_3) {
        block27: {
            block45: {
                block44: {
                    block40: {
                        block41: {
                            block42: {
                                block43: {
                                    block39: {
                                        block37: {
                                            block38: {
                                                block36: {
                                                    block33: {
                                                        block35: {
                                                            block34: {
                                                                block31: {
                                                                    block32: {
                                                                        block30: {
                                                                            block29: {
                                                                                block25: {
                                                                                    block28: {
                                                                                        block26: {
                                                                                            block24: {
                                                                                                block23: {
                                                                                                    var2_4 = AutoSorter.longValue_3 ^ 80964586161906L;
                                                                                                    var4_5 = AutoSorter.getString();
                                                                                                    var5_6 = this;
                                                                                                    v0 = var1_3.getTo() instanceof ContainerScreen;
                                                                                                    if (var4_5 != null) break block23;
                                                                                                    if (v0) break block24;
                                                                                                    v0 = var1_3.getTo() instanceof ShulkerBoxScreen;
                                                                                                }
                                                                                                if (!v0) break block25;
                                                                                            }
                                                                                            v1 = var5_6;
                                                                                            AutoSorter.plainSite_610(v1, null, 284756670528397985L, var2_4);
                                                                                            v2 = v1.BlockPos;
                                                                                            if (var4_5 != null) break block26;
                                                                                            if (v2 == null) break block27;
                                                                                            var5_6.intValue_1 = (Integer)var5_6.numberSetting.getValue();
                                                                                            v3 = var5_6;
                                                                                            v4 = v3;
                                                                                            v3.class_2338_1 = v3.BlockPos;
                                                                                            if (var4_5 != null) break block28;
                                                                                            v2 = v4.class_2338_1;
                                                                                        }
                                                                                        if (v2 == null) break block27;
                                                                                        v4 = var5_6;
                                                                                    }
                                                                                    AutoSorter.plainSite_612(v4, AutoSorter.plainSite_611(v4, v4.class_2338_1, 282601368247801459L, var2_4), 287651262311472157L, var2_4);
                                                                                    return;
                                                                                }
                                                                                if (var5_6.class_2338_1 == null) break block27;
                                                                                v5 = var1_3.getTo();
                                                                                if (var4_5 != null) break block29;
                                                                                if (v5 != null) break block27;
                                                                                v5 = var1_3.getFrom();
                                                                            }
                                                                            v6 = var9_7 = v5;
                                                                            if (var4_5 != null) break block30;
                                                                            if (!(v6 instanceof AbstractContainerScreen)) break block27;
                                                                            v6 = var9_7;
                                                                        }
                                                                        var1_3 = (AbstractContainerScreen)v6;
                                                                        v7 = var5_6;
                                                                        var9_7 = v7.class_2338_1;
                                                                        v7.class_2338_1 = null;
                                                                        AutoSorter.plainSite_613(v7, null, 287651262311472157L, var2_4);
                                                                        var6_8 = null;
                                                                        this = var1_3.method_17577();
                                                                        v8 = this instanceof ChestMenu;
                                                                        if (var4_5 != null) break block31;
                                                                        if (!v8) break block32;
                                                                        var7_9 = (ChestMenu)this;
                                                                        v9 = var6_8 = var7_9.method_7629();
                                                                        break block33;
                                                                    }
                                                                    v10 = this = var1_3.method_17577();
                                                                    if (var4_5 != null) break block34;
                                                                    v8 = v10 instanceof ShulkerBoxMenu;
                                                                }
                                                                if (!v8) break block35;
                                                                v10 = this;
                                                            }
                                                            var8_11 = (ShulkerBoxMenu)v10;
                                                            var6_8 = ((IMixinShulkerBoxMenu)var8_11).getContainer();
                                                        }
                                                        v9 = var6_8;
                                                    }
                                                    if (v9 == null) {
                                                        return;
                                                    }
                                                    var7_10 = 1;
                                                    var8_11 = NonNullList.method_10213((int)var6_8.method_5439(), (Object)ItemStack.EMPTY);
                                                    v11 = var0_1 = 2 & 5;
                                                    while (v11 < var6_8.method_5439()) {
                                                        var11_13 = var0_1;
                                                        var10_12 = var6_8;
                                                        var1_3 = var10_12.method_5438(var11_13);
                                                        var14_14 = var1_3;
                                                        v11 = (int)var14_14.method_7960();
                                                        if (var4_5 != null) continue;
                                                        if (v11 == 0) {
                                                            var7_10 = 3 & 4;
                                                            var8_11.set(var0_1, var1_3);
                                                        }
                                                        v11 = ++var0_1;
                                                    }
                                                    v12 /* !! */  = var0_2 = AutoSorter.plainSite_614(var5_6, var9_7, 282601368247801459L, var2_4);
                                                    if (var4_5 != null) break block36;
                                                    if (v12 /* !! */  != null) break block37;
                                                    v12 /* !! */  = var5_6.booleanSetting.getValue();
                                                }
                                                v13 = ((Boolean)v12 /* !! */ ).booleanValue();
                                                if (var4_5 != null) break block38;
                                                if (v13 != 0) break block37;
                                                v14 = var5_6;
                                                if (var4_5 != null) ** GOTO lbl105
                                                v13 = ((Mode23_2)v14.enumSetting.getValue()).ordinal();
                                            }
                                            switch (v13 ? 1 : 0) {
                                                case 0: {
                                                    var0_2 = new ItemStackUtil2((BlockPos)var9_7, (List<ItemStack>)var8_11);
                                                    v14 = var5_6;
lbl105:
                                                    // 2 sources

                                                    v15 = var0_2;
                                                    v16 = v15;
                                                    v14.hashSet.add(v15);
                                                    break block39;
                                                }
                                                case 1: {
                                                    var1_3 = new ItemStackUtil(var5_6, (BlockPos)var9_7, (List)var8_11);
                                                    v16 = var0_2 = var1_3;
                                                    var5_6.hashSet_1.add((ItemStackUtil)var1_3);
                                                    break block39;
                                                }
                                                default: {
                                                    return;
                                                }
                                            }
                                        }
                                        v16 = var0_2;
                                    }
                                    if (v16 == null) {
                                        return;
                                    }
                                    v17 = var7_10;
                                    if (var4_5 != null) break block40;
                                    if (v17 == 0) break block41;
                                    v18 = (Boolean)var5_6.booleanSetting.getValue();
                                    if (var4_5 != null) break block42;
                                    if (v18) break block43;
                                    v18 = var0_2 instanceof ItemStackUtil;
                                    if (var4_5 != null) break block42;
                                    if (v18) {
                                        var1_3 = (ItemStackUtil)var0_2;
                                        var5_6.hashSet_1.remove(var1_3);
                                    }
                                }
                                v18 = var5_6.hashSet.remove(var0_2);
                            }
                            return;
                        }
                        AutoSorter.plainSite_615(var0_2, var8_11, 285250228968484621L, var2_4);
                        v17 = (int)((Boolean)var5_6.booleanSetting.getValue()).booleanValue();
                    }
                    if (var4_5 != null) break block44;
                    if (v17 != 0) break block27;
                    v19 = var0_2;
                    if (var4_5 != null) break block45;
                    v17 = v19 instanceof ItemStackUtil;
                }
                if (v17 == 0) break block27;
                v19 = var0_2;
            }
            var1_3 = (ItemStackUtil)v19;
            AutoSorter.plainSite_616(var1_3, 280870438022069416L, var2_4);
        }
    }

    private ItemStackUtil getItemStackUtil() {
        ItemStackUtil itemStackUtil;
        block9: {
            Iterator<ItemStackUtil> iterator;
            long l = longValue_3 ^ 0x2FA0F398E43CL;
            AutoSorter autoSorter = itemStackUtil2;
            itemStackUtil = null;
            String string = AutoSorter.getString();
            double d = Double.MAX_VALUE;
            Profiler.method_64146().method_15396(Notification.calcString_1223(AutoSorter.plainSite_617(1058, 0x45AE0A59C77304B1L ^ l)));
            Iterator<ItemStackUtil> iterator2 = iterator = autoSorter.hashSet_1.iterator();
            while (iterator2.hasNext()) {
                ItemStackUtil itemStackUtil2 = iterator.next();
                if (string == null) {
                    Minecraft class_3102 = Globals.Minecraft;
                    double d2 = AutoSorter.plainSite_620(itemStackUtil2, 2391883019289660929L, l).method_10260();
                    double d3 = AutoSorter.plainSite_619(itemStackUtil2, 2391883019289660929L, l).method_10264();
                    double d4 = AutoSorter.plainSite_618(itemStackUtil2, 2391883019289660929L, l).method_10263();
                    LocalPlayer class_7462 = class_3102.player;
                    double d5 = ((Entity)class_7462).method_5649(d4, d3, d2);
                    double d6 = d5 == d ? 0 : (d5 > d ? 1 : -1);
                    if (string == null) {
                        if (d6 > 0) {
                            iterator2 = iterator;
                            continue;
                        }
                        d6 = InventoryUtils.findItem(itemStackUtil2::calcBool_64, (3 ^ 3) != 0, (3 ^ 3) != 0);
                    }
                    int n = -1;
                    if (string == null) {
                        if (d6 != n) {
                            d6 = 4 ^ 5;
                        } else {
                            d6 = 0.0;
                            n = 1;
                        }
                    }
                    double d7 = d6;
                    if (string == null) {
                        if (d7 == false) {
                            iterator2 = iterator;
                            continue;
                        }
                        d = d5;
                        itemStackUtil = itemStackUtil2;
                    }
                    iterator2 = iterator;
                    continue;
                }
                break block9;
            }
            Profiler.method_64146().method_15407();
        }
        return itemStackUtil;
    }

    public AutoSorter() {
        long l = longValue_3 ^ 0x50EB14BEE5FFL;
        String string = AutoSorter.getString();
        AutoSorter autoSorter = this;
        AutoSorter autoSorter2 = this;
        AutoSorter autoSorter3 = this;
        long cfr_ignored_0 = 0x450A34DF125EF5E1L ^ l;
        long cfr_ignored_1 = 0x178B86683039F8B0L ^ l;
        super("AutoSorter", "Sorts items into their appropriate chests", ModuleCategory.MISC);
        AutoSorter autoSorter4 = this;
        long cfr_ignored_2 = 0x718447A00309BCFBL ^ l;
        this.enumSetting = new EnumSetting<Mode23_2>("Selection", Mode23_2.PUT);
        AutoSorter autoSorter5 = this;
        long cfr_ignored_3 = 0x718A5DC189A1D40DL ^ l;
        autoSorter4.enumSetting_1 = new EnumSetting<EXACTCOLORMode>("SortMode", EXACTCOLORMode.EXACT);
        AutoSorter autoSorter6 = this;
        long cfr_ignored_4 = 0x412BC71704A0154L ^ l;
        this.numberSetting_1 = new NumberSetting<Integer>("Delay", 2 ^ 3, 3 >> 2, 4);
        AutoSorter autoSorter7 = this;
        long cfr_ignored_5 = 0x3DD2CC0107415ECFL ^ l;
        long cfr_ignored_6 = 0x3FA852DFD53D7BD7L ^ l;
        long cfr_ignored_7 = 0x3FA852DFD53D7BD7L ^ l;
        this.numberSetting_2 = new NumberSetting<Integer>("ChestOpenDelay", 20, 5 >> 3, 20);
        AutoSorter autoSorter8 = this;
        long cfr_ignored_8 = 0x3FA852DFD53D7BD7L ^ l;
        long cfr_ignored_9 = 0x3FA852DFD53D7BD7L ^ l;
        this.numberSetting = new NumberSetting<Integer>(Notification.calcString_1223(AutoSorter.plainSite_622(8427, 0x4E100F3DD0BB21B7L ^ l)), 20, 2 & 5, 20);
        AutoSorter autoSorter9 = this;
        long cfr_ignored_10 = 0x507152AB9D8BEED1L ^ l;
        this.booleanSetting = new BooleanSetting("Active", 5 >> 3);
        AutoSorter autoSorter10 = this;
        long cfr_ignored_11 = 0x3414211CB07CA1E4L ^ l;
        this.booleanSetting_2 = new BooleanSetting("Render", 5 >> 2);
        AutoSorter autoSorter11 = this;
        long cfr_ignored_12 = 0xF1A63A34A435D39L ^ l;
        this.booleanSetting_1 = new BooleanSetting("AutoClose", (2 & 5) != 0);
        AutoSorter autoSorter12 = this;
        long cfr_ignored_13 = 0x56F65EEAAC483809L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Debug", (3 ^ 3) != 0).setHidden(3 >> 1);
        AutoSorter autoSorter13 = this;
        this.hashSet = new HashSet();
        AutoSorter autoSorter14 = this;
        autoSorter3.hashSet_1 = new HashSet();
        autoSorter2.BlockPos = null;
        autoSorter3.longValue_1 = System.currentTimeMillis();
        autoSorter2.longValue = System.currentTimeMillis();
        autoSorter2.longValue_2 = System.currentTimeMillis();
        this.class_2338_1 = null;
        AutoSorter.plainSite_623(this, null, 2373652109928152848L, l);
        autoSorter.intValue_1 = 5 >> 3;
        autoSorter.intValue = 3 >> 2;
        AutoSorter autoSorter15 = this;
        this.timer = new Timer();
        this.pULLINGPUTTINGMode = PULLINGPUTTINGMode.IDLING;
        AutoSorter.plainSite_624(this, null, 2377533258987438508L, l);
        String string2 = string;
        long cfr_ignored_14 = 0x78BC227355ADD371L ^ l;
        AutoSorter autoSorter16 = this;
        AutoSorter.plainSite_625(2372845933150017420L, l).getIFieldRegistryUtil().registerField(autoSorter16, "pullContainerBlocks", () -> {
            long l = longValue_3 ^ 0x2045D467858EL;
            return this.hashSet.stream().map(itemStackUtil2 -> {
                long l = longValue_3 ^ 0x35D4F3C0F7A5L;
                return AutoSorter.plainSite_590(itemStackUtil2, 3650368274506751384L, l);
            }).toList();
        });
        AutoSorter autoSorter17 = this;
        AutoSorter.plainSite_627(2372845933150017420L, l).getIFieldRegistryUtil().registerField(autoSorter17, Notification.calcString_1223(AutoSorter.plainSite_628(6705, 0x1FD9B13BCEF89B60L ^ l)), () -> {
            long l = longValue_3 ^ 0x42D827D9B357L;
            return this.hashSet_1.stream().map(itemStackUtil -> {
                long l = longValue_3 ^ 0x7667E9A97E2EL;
                return AutoSorter.plainSite_588(itemStackUtil, -4961852803841715181L, l);
            }).toList();
        });
        long cfr_ignored_15 = 0x491A168AC8317055L ^ l;
        AutoSorter autoSorter18 = this;
        AutoSorter.plainSite_630(2372845933150017420L, l).getIFieldRegistryUtil().registerField(autoSorter18, "isActive", () -> {
            long l = longValue_3 ^ 0x617770BDDFB6L;
            String string = AutoSorter.getString();
            int n = this.isToggled();
            if (string == null) {
                n = n != 0 && this.pULLINGPUTTINGMode != PULLINGPUTTINGMode.IDLING ? 3 & 5 : 0;
            }
            return n != 0;
        });
        long cfr_ignored_16 = 0x7021EB363D9AD1BDL ^ l;
        Setting[] settingArray = new Setting[9];
        settingArray[5 >> 3] = this.enumSetting;
        settingArray[3 & 5] = this.enumSetting_1;
        settingArray[2] = this.numberSetting_1;
        settingArray[3] = this.numberSetting_2;
        settingArray[4] = this.numberSetting;
        settingArray[5] = this.booleanSetting;
        long cfr_ignored_17 = 0x9BF7FE0CC5D7377L ^ l;
        settingArray[6] = this.booleanSetting_2;
        long cfr_ignored_18 = 0x74BB39989F7CFF51L ^ l;
        settingArray[7] = this.booleanSetting_1;
        long cfr_ignored_19 = 0x3FDD0767713BEEF9L ^ l;
        settingArray[8] = this.booleanSetting_3;
        this.registerSettings(settingArray);
        if (string2 != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    private ItemStackUtil2 calcItemStackUtil2_2(BlockPos class_23382) {
        long l = longValue_3 ^ 0x2E57FFAD80E2L;
        String string = AutoSorter.getString();
        AutoSorter autoSorter = object2;
        Object object = object2 = AutoSorter.plainSite_632(autoSorter, class_23382, 5037534302211643781L, l);
        if (string == null) {
            if (object == null) {
                Object object2 = AutoSorter.plainSite_633(autoSorter, class_23382, 5036596023218568385L, l);
            }
            object = object2;
        }
        return object;
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    /*
     * Exception decompiling
     */
    private ItemStackUtil2 getItemStackUtil2() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[UNCONDITIONALDOLOOP], 1[DOLOOP]], but top level block is 12[SIMPLE_IF_TAKEN]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    @Override
    public String getMetadata() {
        long l;
        block3: {
            AutoSorter autoSorter;
            block2: {
                l = longValue_3 ^ 0x61D4C934E559L;
                String string = AutoSorter.getString();
                autoSorter = this;
                if (string != null) break block2;
                if (!((Boolean)autoSorter.booleanSetting.getValue()).booleanValue()) break block3;
                autoSorter = this;
            }
            return autoSorter.pULLINGPUTTINGMode.name();
        }
        long cfr_ignored_0 = 0x7BD696A8F2C45498L ^ l;
        return "INACTIVE";
    }

    private HashMap<ItemStackUtil, List<ItemStack>> getHashMap() {
        HashMap hashMap;
        long l = longValue_3 ^ 0x39F1D0E35631L;
        AutoSorter autoSorter = hashMap;
        hashMap = new HashMap();
        boolean bl = 5 >> 2;
        InventoryUtils.loopInventory((object, object2) -> {
            String string;
            long l;
            block5: {
                int n;
                block4: {
                    l = longValue_3 ^ 0x6F7B0CE26263L;
                    string = AutoSorter.getString();
                    AutoSorter autoSorter = autoSorter2;
                    AutoSorter autoSorter2 = object2;
                    object2 = autoSorter;
                    AutoSorter autoSorter3 = autoSorter2;
                    n = ((ItemStack)autoSorter3).method_7960();
                    if (string != null) break block4;
                    if (n == 0) break block5;
                    n = 3 ^ 3;
                }
                return n != 0;
            }
            for (ItemStackUtil itemStackUtil2 : object2.hashSet_1) {
                boolean bl = AutoSorter.plainSite_597(itemStackUtil2, autoSorter2, -6380647164789022870L, l);
                while (bl) {
                    bl = hashMap.computeIfAbsent(itemStackUtil2, itemStackUtil -> new ArrayList()).add(autoSorter2);
                    if (string != null) continue;
                }
            }
            return false;
        }, bl, 5 >> 3, bl, (2 & 5) != 0);
        return hashMap;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_2) {
        block74: {
            block92: {
                block94: {
                    block93: {
                        block91: {
                            block90: {
                                block89: {
                                    block85: {
                                        block86: {
                                            block88: {
                                                block87: {
                                                    block84: {
                                                        block78: {
                                                            block79: {
                                                                block81: {
                                                                    block83: {
                                                                        block82: {
                                                                            block80: {
                                                                                block77: {
                                                                                    block75: {
                                                                                        block76: {
                                                                                            var2_5 = AutoSorter.longValue_3 ^ 47475714168843L;
                                                                                            var4_6 = AutoSorter.getString();
                                                                                            v0 = var5_7 = this;
                                                                                            if (var4_6 == null) {
                                                                                                if (((Boolean)v0.booleanSetting_3.getValue()).booleanValue()) {
                                                                                                    1310619439028399535L ^ var2_5;
                                                                                                    var5_7.logger.info(System.currentTimeMillis() + " update head : " + var5_7.hashSet_1.size() + " " + var5_7.hashSet.size());
                                                                                                }
                                                                                                v0 = var5_7;
                                                                                            }
                                                                                            v1 /* !! */  = v0.BlockPos;
                                                                                            if (var4_6 != null) break block75;
                                                                                            if (v1 /* !! */  == null) break block76;
                                                                                            543695183321960784L ^ var2_5;
                                                                                            cfr_temp_0 = System.currentTimeMillis() - var5_7.longValue_1 - TimeUnit.SECONDS.toMillis(5L);
                                                                                            v2 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                                                                                            if (var4_6 != null) break block77;
                                                                                            if (v2 > 0) {
                                                                                                var5_7.BlockPos = null;
                                                                                            }
                                                                                        }
                                                                                        v1 /* !! */  = var5_7.booleanSetting.getValue();
                                                                                    }
                                                                                    v2 = ((Boolean)v1 /* !! */ ).booleanValue();
                                                                                }
                                                                                if (var4_6 != null) break block78;
                                                                                if (v2 != 0) break block79;
                                                                                var5_7.pULLINGPUTTINGMode = PULLINGPUTTINGMode.IDLING;
                                                                                v3 = (Boolean)var5_7.booleanSetting_1.getValue();
                                                                                if (var4_6 != null) break block80;
                                                                                if (!v3) break block81;
                                                                                var12_8 = Globals.Minecraft;
                                                                                var15_9 = var12_8.player;
                                                                                v3 = ((Player)var15_9).containerMenu instanceof InventoryMenu;
                                                                            }
                                                                            if (var4_6 != null) break block82;
                                                                            if (v3) break block81;
                                                                            v4 = var5_7;
                                                                            if (var4_6 != null) break block83;
                                                                            v3 = ((Mode23_2)v4.enumSetting.getValue()).equals((Object)Mode23_2.OFF);
                                                                        }
                                                                        if (v3) break block81;
                                                                        v4 = var5_7;
                                                                    }
                                                                    if (v4.class_2338_1 != null) {
                                                                        3931063593882048471L ^ var2_5;
                                                                        if (System.currentTimeMillis() - var5_7.longValue_1 > (long)((Integer)var5_7.numberSetting.getValue() / 2) * 50L) {
                                                                            var18_10 = Globals.Minecraft;
                                                                            var21_11 = var18_10.player;
                                                                            var21_11.method_7346();
                                                                        }
                                                                    }
                                                                }
                                                                return;
                                                            }
                                                            v2 = var5_7.intValue_1;
                                                        }
                                                        if (var4_6 == null) {
                                                            if (v2 > 0) {
                                                                var5_7.intValue_1 -= 5 >> 2;
                                                                return;
                                                            }
                                                            v2 = (int)InventoryUtils.isInventoryFull();
                                                        }
                                                        var1_3 = v2;
                                                        v5 = var5_7.pULLINGPUTTINGMode.ordinal();
                                                        if (var4_6 != null) break block84;
                                                        switch (v5) {
                                                            case 2: {
                                                                var24_12 = Globals.Minecraft;
                                                                var27_13 = var24_12.player;
                                                                v6 = ((Player)var27_13).containerMenu instanceof InventoryMenu;
                                                                if (var4_6 != null) ** GOTO lbl80
                                                                if (v6 != 0) ** GOTO lbl157
                                                                v6 = var1_3;
lbl80:
                                                                // 2 sources

                                                                if (v6 != 0) {
                                                                    var5_7.pULLINGPUTTINGMode = PULLINGPUTTINGMode.IDLING;
                                                                    return;
                                                                }
                                                                var8_14 = null;
                                                                var30_17 = Globals.Minecraft;
                                                                var33_18 = var30_17.player;
                                                                this = ((Player)var33_18).containerMenu;
                                                                v7 = this instanceof ChestMenu;
                                                                if (var4_6 != null) ** GOTO lbl98
                                                                if (!v7) ** GOTO lbl93
                                                                var7_19 = (ChestMenu)this;
                                                                v8 = var8_14 = var7_19.method_7629();
                                                                ** GOTO lbl103
lbl93:
                                                                // 1 sources

                                                                var36_23 = Globals.Minecraft;
                                                                var39_24 = var36_23.player;
                                                                v9 = this = ((Player)var39_24).containerMenu;
                                                                if (var4_6 != null) ** GOTO lbl100
                                                                v7 = v9 instanceof ShulkerBoxMenu;
lbl98:
                                                                // 2 sources

                                                                if (!v7) ** GOTO lbl102
                                                                v9 = this;
lbl100:
                                                                // 2 sources

                                                                var6_25 = (ShulkerBoxMenu)v9;
                                                                var8_14 = ((IMixinShulkerBoxMenu)var6_25).getContainer();
lbl102:
                                                                // 2 sources

                                                                v8 = var8_14;
lbl103:
                                                                // 2 sources

                                                                if (v8 == null) {
                                                                    var5_7.pULLINGPUTTINGMode = PULLINGPUTTINGMode.IDLING;
                                                                    return;
                                                                }
                                                                v10 = var5_7;
                                                                if (var4_6 == null) {
                                                                    if (!v10.timer.ticksPassed((Integer)v10.numberSetting_1.getValue())) {
                                                                        return;
                                                                    }
                                                                    v10 = var5_7;
                                                                }
                                                                var7_19 = v10.getHashMap();
                                                                v11 = var6_26 = 3 >> 2;
                                                                while (v11 < var8_14.method_5439()) {
                                                                    if (var4_6 != null) ** GOTO lbl156
                                                                    var43_37 = var6_26;
                                                                    var42_34 = var8_14;
                                                                    this = var42_34.method_5438(var43_37);
                                                                    var46_40 = this;
                                                                    v12 = var46_40.method_7960();
                                                                    if (var4_6 != null) ** GOTO lbl128
                                                                    if (v12 != 0 && var4_6 == null) ** GOTO lbl151
                                                                    Profiler.method_64146().method_15396(Notification.calcString_1223(AutoSorter.plainSite_642(30988, 846862898200020386L ^ var2_5)));
                                                                    v12 = 2 & 5;
lbl128:
                                                                    // 2 sources

                                                                    var9_31 = v12;
                                                                    for (ItemStackUtil var11_38 : var5_7.hashSet_1) {
                                                                        v13 = AutoSorter.plainSite_643(var11_38, this, -2514372658916498174L, var2_5);
                                                                        if (var4_6 == null) {
                                                                            if (!v13) continue;
                                                                            v13 = var7_19.containsKey(var11_38);
                                                                        }
                                                                        if (var4_6 == null) {
                                                                            if (v13 && ((List)var7_19.get(var11_38)).size() >= AutoSorter.plainSite_644(var11_38, -2515789720665487532L, var2_5)) continue;
                                                                            v13 = true;
                                                                        }
                                                                        var9_31 = (int)v13;
                                                                        if (var4_6 != null) continue;
                                                                    }
                                                                    Profiler.method_64146().method_15407();
                                                                    v14 = var9_31;
                                                                    if (var4_6 != null) ** GOTO lbl148
                                                                    if (v14 == 0 && var4_6 == null) ** GOTO lbl151
                                                                    v14 = var6_26;
lbl148:
                                                                    // 2 sources

                                                                    InventoryUtils.clickSlot(v14, (boolean)(3 & 5));
                                                                    var5_7.timer.reset();
                                                                    return;
lbl151:
                                                                    // 2 sources

                                                                    v11 = ++var6_26;
                                                                }
                                                                var49_41 = Globals.Minecraft;
                                                                var52_42 = var49_41.player;
                                                                var52_42.method_7346();
lbl156:
                                                                // 2 sources

                                                                return;
lbl157:
                                                                // 1 sources

                                                                v15 = AutoSorter.plainSite_645(var5_7, -2518978802131567528L, var2_5);
                                                                if (var4_6 == null) {
                                                                    if (v15 == null) {
                                                                        v16 = var5_7;
                                                                        AutoSorter.plainSite_647(v16, AutoSorter.plainSite_646(v16, -2513551429963201088L, var2_5), -2518978802131567528L, var2_5);
                                                                    }
                                                                    v15 = AutoSorter.plainSite_648(var5_7, -2518978802131567528L, var2_5);
                                                                }
                                                                if (var4_6 != null) break block85;
                                                                if (v15 == null) {
                                                                    var5_7.pULLINGPUTTINGMode = PULLINGPUTTINGMode.IDLING;
                                                                    return;
                                                                }
                                                                break block86;
                                                            }
                                                            case 1: {
                                                                var55_43 = Globals.Minecraft;
                                                                var58_44 = var55_43.player;
                                                                if (((Player)var58_44).containerMenu instanceof InventoryMenu) ** GOTO lbl256
                                                                var8_15 = null;
                                                                var61_45 = Globals.Minecraft;
                                                                var64_46 = var61_45.player;
                                                                this = ((Player)var64_46).containerMenu;
                                                                v17 = this instanceof ChestMenu;
                                                                if (var4_6 != null) ** GOTO lbl187
                                                                if (!v17) ** GOTO lbl182
                                                                var7_20 /* !! */  = (ChestMenu)this;
                                                                v18 = var8_15 = var7_20 /* !! */ .method_7629();
                                                                ** GOTO lbl192
lbl182:
                                                                // 1 sources

                                                                var67_47 = Globals.Minecraft;
                                                                var70_48 = var67_47.player;
                                                                v19 = this = ((Player)var70_48).containerMenu;
                                                                if (var4_6 != null) ** GOTO lbl189
                                                                v17 = v19 instanceof ShulkerBoxMenu;
lbl187:
                                                                // 2 sources

                                                                if (!v17) ** GOTO lbl191
                                                                v19 = this;
lbl189:
                                                                // 2 sources

                                                                var6_27 /* !! */  = (ShulkerBoxMenu)v19;
                                                                var8_15 = ((IMixinShulkerBoxMenu)var6_27 /* !! */ ).getContainer();
lbl191:
                                                                // 2 sources

                                                                v18 = var8_15;
lbl192:
                                                                // 2 sources

                                                                if (v18 == null) {
                                                                    var5_7.pULLINGPUTTINGMode = PULLINGPUTTINGMode.IDLING;
                                                                    return;
                                                                }
                                                                var6_27 /* !! */  = AutoSorter.plainSite_649(var5_7, -2520727428759469340L, var2_5);
                                                                v20 = var6_27 /* !! */ ;
                                                                if (var4_6 == null) {
                                                                    if (v20 instanceof ItemStackUtil) {
                                                                        v20 = var6_27 /* !! */ ;
                                                                    } else {
                                                                        var5_7.pULLINGPUTTINGMode = PULLINGPUTTINGMode.IDLING;
                                                                        return;
                                                                    }
                                                                }
                                                                var7_20 /* !! */  = (ItemStackUtil)v20;
                                                                v21 = var5_7.timer.ticksPassed((Integer)var5_7.numberSetting_1.getValue());
                                                                if (var4_6 == null) {
                                                                    if (v21 == 0) {
                                                                        return;
                                                                    }
                                                                    v21 = 1;
                                                                }
                                                                var6_28 = v21;
                                                                v22 = var0_1 = 3 ^ 3;
                                                                while (v22 < var8_15.method_5439()) {
                                                                    var74_50 = var0_1++;
                                                                    var73_49 = var8_15;
                                                                    var77_51 = var9_32 = var73_49.method_5438(var74_50);
                                                                    v23 = var77_51.method_7960();
                                                                    if (var4_6 != null) ** GOTO lbl230
                                                                    if (var4_6 != null) continue;
                                                                    if (v23 == 0) ** GOTO lbl227
                                                                    v23 = var6_28 = 5 >> 3;
                                                                    ** GOTO lbl230
lbl227:
                                                                    // 1 sources

                                                                    v22 = var0_1;
                                                                }
                                                                v23 = var6_28;
lbl230:
                                                                // 3 sources

                                                                if (v23 == 0) {
                                                                    Profiler.method_64146().method_15396(MathUtils.calcString_1248(AutoSorter.plainSite_650(10466, 478509510915314771L ^ var2_5)));
                                                                    var0_1 = InventoryUtils.findItem((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, calcBool_64(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)Z)((ItemStackUtil)var7_20 /* !! */ ), (boolean)(2 & 5), (boolean)(3 ^ 3));
                                                                    Profiler.method_64146().method_15407();
                                                                    if (var4_6 == null) {
                                                                        if (var0_1 != -1) {
                                                                            var0_1 -= 9;
                                                                            InventoryUtils.clickSlot(var0_1 += var8_15.method_5439(), (boolean)(3 & 5));
                                                                            var5_7.timer.reset();
                                                                            return;
                                                                        } else {
                                                                            ** GOTO lbl-1000
                                                                        }
                                                                    }
                                                                } else lbl-1000:
                                                                // 3 sources

                                                                {
                                                                    var80_52 = Globals.Minecraft;
                                                                    var83_53 = var80_52.player;
                                                                    var83_53.method_7346();
                                                                }
                                                                return;
lbl256:
                                                                // 1 sources

                                                                v15 = AutoSorter.plainSite_652(var5_7, -2518978802131567528L, var2_5);
                                                                if (var4_6 == null) {
                                                                    if (v15 == null) {
                                                                        v24 = var5_7;
                                                                        AutoSorter.plainSite_654(v24, AutoSorter.plainSite_653(v24, -2518549847295951429L, var2_5), -2518978802131567528L, var2_5);
                                                                    }
                                                                    v15 = AutoSorter.plainSite_655(var5_7, -2518978802131567528L, var2_5);
                                                                }
                                                                if (var4_6 != null) break block85;
                                                                if (v15 == null) {
                                                                    var5_7.pULLINGPUTTINGMode = PULLINGPUTTINGMode.IDLING;
                                                                    return;
                                                                }
                                                                break block86;
                                                            }
                                                            default: {
                                                                var86_54 = Globals.Minecraft;
                                                                v25 = var86_54.player;
                                                                if (var4_6 == null) {
                                                                    var89_55 = v25;
                                                                    v5 = ((Player)var89_55).containerMenu instanceof InventoryMenu;
                                                                    break;
                                                                }
                                                                break block87;
                                                            }
                                                        }
                                                    }
                                                    if (v5 != 0) break block88;
                                                    var92_56 = Globals.Minecraft;
                                                    v25 = var92_56.player;
                                                }
                                                var95_57 = v25;
                                                var95_57.method_7346();
                                            }
                                            var5_7.pULLINGPUTTINGMode = var5_7.getPULLINGPUTTINGMode();
                                        }
                                        v26 = var5_7;
                                        if (var4_6 != null) break block89;
                                        v15 = AutoSorter.plainSite_656(v26, -2518978802131567528L, var2_5);
                                    }
                                    if (v15 != null) break block90;
                                    v26 = var5_7;
                                }
                                v26.pULLINGPUTTINGMode = PULLINGPUTTINGMode.IDLING;
                                return;
                            }
                            var8_16 = AutoSorter.plainSite_657(-2513774944342779991L, var2_5).getPrimaryBaritone();
                            v27 = SettingUtil2.util9.isEnabled_15();
                            if (var4_6 != null) break block91;
                            if (v27 == 0) break block92;
                            v27 = var8_16.getPathingBehavior().isPathing();
                        }
                        v28 = var7_21 = v27;
                        if (var4_6 != null) break block93;
                        if (v28 != 0) break block94;
                        6560867699511975622L ^ var2_5;
                        cfr_temp_1 = System.currentTimeMillis() - var5_7.longValue_2 - 500L;
                        v28 = cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1);
                    }
                    if (v28 > 0) {
                        v29 = var8_16;
                        v29.getPathingBehavior().forceCancel();
                        var6_29 = AutoSorter.plainSite_659(AutoSorter.plainSite_658(var5_7, -2518978802131567528L, var2_5), -2510999610056429889L, var2_5)[2 & 5];
                        8304758147040111214L ^ var2_5;
                        this = new GoalNear(var6_29, 6);
                        v29.getCustomGoalProcess().setGoalAndPath((Goal)this);
                        1798131044123812625L ^ var2_5;
                        v30 = var5_7;
                        v30.longValue_2 = System.currentTimeMillis();
                        v30.intValue_1 = 30;
                    }
                }
                return;
            }
            var7_22 = var8_16.getCustomGoalProcess().getGoal();
            var6_30 = new ArrayList<GoalBlockUtil>();
            this = AutoSorter.plainSite_661(AutoSorter.plainSite_660(var5_7, -2518978802131567528L, var2_5), -2510999610056429889L, var2_5);
            var9_33 = ((AbstractContainerMenu)this).length;
            v31 = var10_36 = 2 & 5;
            while (v31 < var9_33) {
                var11_39 = this[var10_36];
                v32 = RotationUtils.reachable((IPlayerContext)var8_16.getPlayerContext(), (BlockPos)var11_39).isPresent();
                if (var4_6 == null) {
                    if (v32) {
                        return;
                    }
                    var1_4 = new GoalBlockUtil((BlockPos)var11_39, var8_16.getPlayerContext());
                    var6_30.add(var1_4);
                    v31 = ++var10_36;
                    continue;
                }
                break block74;
            }
            v32 = var6_30.isEmpty();
        }
        if (v32) {
            var5_7.pULLINGPUTTINGMode = PULLINGPUTTINGMode.IDLING;
            return;
        }
        this = new GoalComposite(var6_30.toArray(new Goal[3 ^ 3]));
        v33 = var5_7;
        var8_16.getCustomGoalProcess().setGoalAndPath((Goal)this);
        3736926559739320933L ^ var2_5;
        v33.intValue_1 = 20;
        v33.longValue_2 = System.currentTimeMillis();
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send eventPacket$Send) {
        BlockHitResult class_39652;
        String string;
        long l;
        block7: {
            block8: {
                block6: {
                    BlockPos class_23382;
                    block5: {
                        l = longValue_3 ^ 0x61D2000B5F1L;
                        string = AutoSorter.getString();
                        BlockPos class_23383 = class_23384;
                        class_23382 = class_23384 = eventPacket$Send.getPacket();
                        if (string != null) break block5;
                        if (!(class_23382 instanceof ServerboundUseItemOnPacket)) break block6;
                        class_23382 = class_23384;
                    }
                    eventPacket$Send = (ServerboundUseItemOnPacket)class_23382;
                    class_39652 = eventPacket$Send.method_12543();
                    if (string != null) break block7;
                    if (class_39652 != null) break block8;
                }
                return;
            }
            class_39652 = eventPacket$Send.method_12543();
        }
        BlockPos class_23384 = class_39652.method_17777();
        if (string == null) {
            if (!(AutoSorter.plainSite_663(AutoSorter.plainSite_662(Globals.Minecraft, 8138148734708534350L, l), class_23384, 8132222241606557993L, l) instanceof Container)) {
                return;
            }
            class_23383.longValue_1 = System.currentTimeMillis();
            class_23383.BlockPos = class_23384;
        }
    }

    public static void setString(String string) {
        AutoSorter.string = string;
    }

    public static String getString() {
        return string;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                AutoSorter.longValue_3 = VectorUtil.calcUtil3_2(143299109517957977L, -5105723511073485271L, MethodHandles.lookup().lookupClass()).calcLong_10(254024422381413L);
                                var31 = AutoSorter.longValue_3 ^ 61061255449719L;
                                AutoSorter.listOfObject = new Object[252];
                                AutoSorter.listOfString_2 = new String[252];
                                AutoSorter.doVoid_838();
                                AutoSorter.map = new HashMap<K, V>(13);
                                AutoSorter.setString(null);
                                var22_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                v0 = SecretKeyFactory.getInstance("DES");
                                v1 = new byte[8];
                                v2 = v1;
                                v1[0] = (byte)(var31 >>> 56);
                                for (var23_2 = 1; var23_2 < 8; ++var23_2) {
                                    v2 = v2;
                                    v2[var23_2] = (byte)(var31 << var23_2 * 8 >>> 56);
                                }
                                var22_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                                var29_3 = new String[21];
                                var27_4 = 0;
                                var26_5 = "\u00e2\u0094\u00c0\u00a8\u00bb\f\u0098\u00e3\u00c0\u00e9\u00ad1!\u00fd\u00baR\u00aa\u00d2o\u00b7\u0015\u0004\u00b5\t\u0097\u00f9\u00b6\u00f0\u0019\u00ee\u00e2\u0018\u0005\u00a2i\u00a32c3=\u0018\\\u00f6\u00de\u00cd\u001f\u00fc\u00a4l&\u00d4p@\u00f2<\u0010\u00d6?V\u00e3\u00c9\u0092\u00d8\u00a1\u00f7\u0018\u001a\u00cd\u0098\u00f0\u00be\u00a0\u00162\u00bc-t,]\u00d3\u008e[mu{\u00bd\u0005l\u0090=\u0018\u00034y\u00bc\u00a4\u00db\u00fd\u00e2\u00a1\u000eO\u00c2\u000bK\u0016\u00aa\u0090\u00dc(,\f\u00dac\u00138\u00e4S[x?\u0098\u00b0\u00c5\u008fj\u00fcf\u00a0\u00d1\u00bf\u008e\b\u00d4\u0090Y\u00f1-\u00dd\u0080\u00aeL\u00d7\u00a89f\u00fbC\u0000\u0000s\u001feX^\u00eb\u008e\u0086!\u00e9\u0017X\u0087\u0003\u00a67r\u00d5\u00f0\u00c5Vj ,\u0094\u001c\u008b\u008c@\u0001\u00d9Wt\u001a\u00fc\u00be\u0093l$s\u00f7(\u00f5J\u00a6\u00abe'\u001ao\u0080B\u009e\u00e6\u00b2(o\u0092c=\u00f4|\u0002\u00bfU\u0010\u00f2\u00a8\u009b\u00ce`-7M\u00fa\u001bbI\u00d3\u00c5\u00c5\u000fD+\u0003\u0010\u00b67R\u00f8u}\u00ef\u0093\u0081\u00e60\u00a8\u008e\u00e4\u00e3\u00fe\u0013\u0000\u0007\u00f2\u0095\u00f9\u0091DY\u00f1\u00fe\u00e0\u00e2\u00ea\u00f9O\u00d0\u008b\u00c0I\u00e5\u00e0q\u00e7\u00bd\u00dc\fGpk,!\u00e8\u00e5G>\\\u00a9\u00b8{3D\u0091\u0018\u008ei\u001a\u00e5\u008b\u00cb\u00fc\u00ca}:\u00be\u00e0z\u00e4l0\u00ee\u00a0Mj\u00b2,\u0019\u0090P\u00e5\u00e3K\u00c6\u001e\u00f9\u00d8\u0099(s\u0091\u0083\u00c8e'\u0019\r\u00af\u00cc\u00a5{\u00ec~z\u008b\u00b8\u0093j\u00cf\u00e8\u001a\u00c9xC\u0005\u00b0\u001a\u00c1O\u0095\u00fb\u00c8K\u00be\u00bb;\u0015\u00bb\u008c#\u00b8\u00fd(\u0087\u00bb\u00a6^*\u00f4\u00a9\u00be\u00fe\u00ce\u00f9Dr\u00c1\u00de\u00cfa\u00c0\u00e3O\u00b0\u00e5\u001e\u0006Kz\u00ba \u00e4\u00d1Yr3\u00fe!\u00ab\u00ef\u00c2\u00b1{\u00cbq\u000f\u008a\u00cb\u00f4s1\u0082\u008fs\u00a6Ll\u0001\u00141\u00e3\u0010\u0090 p\u00ff\u000f,\u0000\u0096\u00aa\u00c7\u00b1\u009c\u00d8\u00a9a\u00a8CH\u00a0\u00f9@c\u008f\f\u008e\u009ax\u00be\u000f)tx\u0096i\u0010\u00fbSC\u00ae\u00e9\u007f\u00dc\u009e\u00ac\u00f1X\u0099\u00edj[\u00cd8\u0094\u0086+\u00e3\u00d8\u009d\u0001\u001cxh\u00f7V\u00d2\u001abi\u00ad`\u00d3%\u001d\u00f73z{uHs\u00afp\u00c2\u0088pr\u00c9n\u0097c\u00ff-+p\u00a81,\u0084%\u009f\u00cf\u0004!\u00fa\u0019\u00e6G\u00d2(|\u0098\u00a6C\u00cew\u00d4k\u0000\u008c\u00ef\u00c4\u00a3D\u00b50\u00079-G7\u00c7\u00a0\u00c2\u0002\u00dc<&\u00bc\u00a2\\\u008a\u00d6b\u00c6\u00e6;\u0006\u00f3t\u0018\u0084\u000f\u00e2(\u001ePRN\u00b5\u00a2\u007f\u00b7\u0088\u0095N\u00dd\u00b0\u00c6lr\u0011\u00ab\u00c9\u0010\u0018\u00b9\u00dc\u00a4z\u0087\u00eeA\u00f0\b\u0080\u009e\u00a8\u00fe\u00d2\u00ee\u0086\u00c8\u00e9-\u0006 \u00b0<\u000b\u0010-.\u0012\u00aa?\u0099\u001e\u0007\u00a0\u00e7\u0015~1\u00f5\u00ff\u00eb8\r?\b\u00da\u00c7\u00c9\u0096\u00d7\u0018i\u00ae<\u0098\u0085\u00b7\u00afy:\n\u00a1\u00e6\u00de(\u00c3q\u00f6|w6\u00d8~\u00a7.T\u009eI\"\u00c7\u00a2\u00fc\u00f5\n\u00ea\u00ec\u0086\u0088\u00fa\u0096\u00cc\u00dfk\u0094\u00bd\u00f8\u00d5\u0096";
                                var28_6 = "\u00e2\u0094\u00c0\u00a8\u00bb\f\u0098\u00e3\u00c0\u00e9\u00ad1!\u00fd\u00baR\u00aa\u00d2o\u00b7\u0015\u0004\u00b5\t\u0097\u00f9\u00b6\u00f0\u0019\u00ee\u00e2\u0018\u0005\u00a2i\u00a32c3=\u0018\\\u00f6\u00de\u00cd\u001f\u00fc\u00a4l&\u00d4p@\u00f2<\u0010\u00d6?V\u00e3\u00c9\u0092\u00d8\u00a1\u00f7\u0018\u001a\u00cd\u0098\u00f0\u00be\u00a0\u00162\u00bc-t,]\u00d3\u008e[mu{\u00bd\u0005l\u0090=\u0018\u00034y\u00bc\u00a4\u00db\u00fd\u00e2\u00a1\u000eO\u00c2\u000bK\u0016\u00aa\u0090\u00dc(,\f\u00dac\u00138\u00e4S[x?\u0098\u00b0\u00c5\u008fj\u00fcf\u00a0\u00d1\u00bf\u008e\b\u00d4\u0090Y\u00f1-\u00dd\u0080\u00aeL\u00d7\u00a89f\u00fbC\u0000\u0000s\u001feX^\u00eb\u008e\u0086!\u00e9\u0017X\u0087\u0003\u00a67r\u00d5\u00f0\u00c5Vj ,\u0094\u001c\u008b\u008c@\u0001\u00d9Wt\u001a\u00fc\u00be\u0093l$s\u00f7(\u00f5J\u00a6\u00abe'\u001ao\u0080B\u009e\u00e6\u00b2(o\u0092c=\u00f4|\u0002\u00bfU\u0010\u00f2\u00a8\u009b\u00ce`-7M\u00fa\u001bbI\u00d3\u00c5\u00c5\u000fD+\u0003\u0010\u00b67R\u00f8u}\u00ef\u0093\u0081\u00e60\u00a8\u008e\u00e4\u00e3\u00fe\u0013\u0000\u0007\u00f2\u0095\u00f9\u0091DY\u00f1\u00fe\u00e0\u00e2\u00ea\u00f9O\u00d0\u008b\u00c0I\u00e5\u00e0q\u00e7\u00bd\u00dc\fGpk,!\u00e8\u00e5G>\\\u00a9\u00b8{3D\u0091\u0018\u008ei\u001a\u00e5\u008b\u00cb\u00fc\u00ca}:\u00be\u00e0z\u00e4l0\u00ee\u00a0Mj\u00b2,\u0019\u0090P\u00e5\u00e3K\u00c6\u001e\u00f9\u00d8\u0099(s\u0091\u0083\u00c8e'\u0019\r\u00af\u00cc\u00a5{\u00ec~z\u008b\u00b8\u0093j\u00cf\u00e8\u001a\u00c9xC\u0005\u00b0\u001a\u00c1O\u0095\u00fb\u00c8K\u00be\u00bb;\u0015\u00bb\u008c#\u00b8\u00fd(\u0087\u00bb\u00a6^*\u00f4\u00a9\u00be\u00fe\u00ce\u00f9Dr\u00c1\u00de\u00cfa\u00c0\u00e3O\u00b0\u00e5\u001e\u0006Kz\u00ba \u00e4\u00d1Yr3\u00fe!\u00ab\u00ef\u00c2\u00b1{\u00cbq\u000f\u008a\u00cb\u00f4s1\u0082\u008fs\u00a6Ll\u0001\u00141\u00e3\u0010\u0090 p\u00ff\u000f,\u0000\u0096\u00aa\u00c7\u00b1\u009c\u00d8\u00a9a\u00a8CH\u00a0\u00f9@c\u008f\f\u008e\u009ax\u00be\u000f)tx\u0096i\u0010\u00fbSC\u00ae\u00e9\u007f\u00dc\u009e\u00ac\u00f1X\u0099\u00edj[\u00cd8\u0094\u0086+\u00e3\u00d8\u009d\u0001\u001cxh\u00f7V\u00d2\u001abi\u00ad`\u00d3%\u001d\u00f73z{uHs\u00afp\u00c2\u0088pr\u00c9n\u0097c\u00ff-+p\u00a81,\u0084%\u009f\u00cf\u0004!\u00fa\u0019\u00e6G\u00d2(|\u0098\u00a6C\u00cew\u00d4k\u0000\u008c\u00ef\u00c4\u00a3D\u00b50\u00079-G7\u00c7\u00a0\u00c2\u0002\u00dc<&\u00bc\u00a2\\\u008a\u00d6b\u00c6\u00e6;\u0006\u00f3t\u0018\u0084\u000f\u00e2(\u001ePRN\u00b5\u00a2\u007f\u00b7\u0088\u0095N\u00dd\u00b0\u00c6lr\u0011\u00ab\u00c9\u0010\u0018\u00b9\u00dc\u00a4z\u0087\u00eeA\u00f0\b\u0080\u009e\u00a8\u00fe\u00d2\u00ee\u0086\u00c8\u00e9-\u0006 \u00b0<\u000b\u0010-.\u0012\u00aa?\u0099\u001e\u0007\u00a0\u00e7\u0015~1\u00f5\u00ff\u00eb8\r?\b\u00da\u00c7\u00c9\u0096\u00d7\u0018i\u00ae<\u0098\u0085\u00b7\u00afy:\n\u00a1\u00e6\u00de(\u00c3q\u00f6|w6\u00d8~\u00a7.T\u009eI\"\u00c7\u00a2\u00fc\u00f5\n\u00ea\u00ec\u0086\u0088\u00fa\u0096\u00cc\u00dfk\u0094\u00bd\u00f8\u00d5\u0096".length();
                                var25_7 = 40;
                                var24_8 = -1;
lbl24:
                                // 2 sources

                                while (true) {
                                    v3 = ++var24_8;
                                    v4 = var26_5.substring(v3, v3 + var25_7);
                                    v5 = -1;
                                    break block21;
                                    break;
                                }
lbl29:
                                // 1 sources

                                while (true) {
                                    var29_3[var27_4++] = AutoSorter.calcString_810(var30_9).intern();
                                    if ((var24_8 += var25_7) < var28_6) {
                                        var25_7 = var26_5.charAt(var24_8);
                                        ** continue;
                                    }
                                    var26_5 = "\u0002Ep\u00b5A\u00b6Dh\b}Ww\bjc\u00fe\u0010\tpS\u0004\u00ce\u008d\u00c0\u00b0u\u009c#\u00bb\u00a7\u009d\u00ce\f";
                                    var28_6 = "\u0002Ep\u00b5A\u00b6Dh\b}Ww\bjc\u00fe\u0010\tpS\u0004\u00ce\u008d\u00c0\u00b0u\u009c#\u00bb\u00a7\u009d\u00ce\f".length();
                                    var25_7 = 16;
                                    var24_8 = -1;
lbl38:
                                    // 2 sources

                                    while (true) {
                                        v6 = ++var24_8;
                                        v4 = var26_5.substring(v6, v6 + var25_7);
                                        v5 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl43:
                                // 1 sources

                                while (true) {
                                    var29_3[var27_4++] = AutoSorter.calcString_810(var30_9).intern();
                                    if ((var24_8 += var25_7) < var28_6) {
                                        var25_7 = var26_5.charAt(var24_8);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var30_9 = var22_1.doFinal(v4.getBytes("ISO-8859-1"));
                            switch (v5) {
                                default: {
                                    ** continue;
                                }
                                ** case 0:
lbl55:
                                // 1 sources

                                ** continue;
                            }
                        }
                        AutoSorter.listOfString = var29_3;
                        AutoSorter.listOfString_1 = new String[21];
                        AutoSorter.map_1 = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        v7 = SecretKeyFactory.getInstance("DES");
                        v8 = new byte[8];
                        v9 = v8;
                        v8[0] = (byte)(var31 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            v9 = v9;
                            v9[var12_11] = (byte)(var31 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[8];
                        var14_13 = 0;
                        var15_14 = "\u00b6;\u00c3\u00c8\u00fd\u00ea\u0012<};N\u0010\u008ax\b\u008d\u00f7\u00e9P\u00c7A\u00ca=x\u00dbs8\u00d1\u00f71jYo\u00bb\u00af\u0087-D\u00c8\u0094\u0081\u00e5\u00d6\u00af\u00eb\u00de\u00bf\u00c1";
                        var16_15 = "\u00b6;\u00c3\u00c8\u00fd\u00ea\u0012<};N\u0010\u008ax\b\u008d\u00f7\u00e9P\u00c7A\u00ca=x\u00dbs8\u00d1\u00f71jYo\u00bb\u00af\u0087-D\u00c8\u0094\u0081\u00e5\u00d6\u00af\u00eb\u00de\u00bf\u00c1".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v10 = var17_12;
                            v11 = var14_13++;
                            v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v13 = -1;
                            break block23;
                            break;
                        }
lbl82:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "j\u00b2\u00d5\u00dbH\u00dc&\u00d7\u0090\u00ac\u00b2@#\u008f\u00bfW";
                            var16_15 = "j\u00b2\u00d5\u00dbH\u00dc&\u00d7\u0090\u00ac\u00b2@#\u008f\u00bfW".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v10 = var17_12;
                                v11 = var14_13++;
                                v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v13 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl95:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_18 = v12;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v14 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[2] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
                    switch (v13) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl108:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoSorter.listOfLong = var17_12;
                AutoSorter.listOfInteger = new Integer[8];
                AutoSorter.map_2 = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var31 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var31 << var1_21 * 8 >>> 56);
                }
                var0_20.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[3];
                var3_23 = 0;
                var4_24 = "y\u00bal;k;W\u00e37%\u00f3\f%(\u00a1\u00cf\u00038\u00f5uQIt\u00e0";
                var5_25 = "y\u00bal;k;W\u00e37%\u00f3\f%(\u00a1\u00cf\u00038\u00f5uQIt\u00e0".length();
                var2_26 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl130:
                // 1 sources

                while (true) {
                    var6_22[v18] = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[2] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
                    if (var2_26 < var5_25) ** continue;
                    break block26;
                    break;
                }
            }
            var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
            v18 = var3_23++;
            var8_28 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            ** while (true)
        }
        AutoSorter.listOfLong_1 = var6_22;
        AutoSorter.listOfLong_2 = new Long[3];
    }

    private static IdentifierException calcclass_151_393(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_810(byte[] byArray) {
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

    private static String calcString_811(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2199;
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
            AutoSorter.listOfString_1[n2] = AutoSorter.calcString_810(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1029(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoSorter.calcString_811(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1167(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1020(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4F96;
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
            AutoSorter.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1021(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoSorter.calcInt_1020(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1168(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_38(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1A26;
        if (listOfLong_2[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong_1[n2];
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
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            AutoSorter.listOfLong_2[n2] = l4;
        }
        return listOfLong_2[n2];
    }

    private static long calcLong_39(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = AutoSorter.calcLong_38(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_1169(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1022(long l, long l2) {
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
            case 0 -> 48;
            case 1 -> 62;
            case 2 -> 25;
            case 3 -> 30;
            case 4 -> 53;
            case 5 -> 20;
            case 6 -> 55;
            case 7 -> 12;
            case 8 -> 13;
            case 9 -> 61;
            case 10 -> 57;
            case 11 -> 46;
            case 12 -> 22;
            case 13 -> 52;
            case 14 -> 43;
            case 15 -> 17;
            case 16 -> 27;
            case 17 -> 51;
            case 18 -> 7;
            case 19 -> 11;
            case 20 -> 49;
            case 21 -> 21;
            case 22 -> 40;
            case 23 -> 37;
            case 24 -> 50;
            case 25 -> 35;
            case 26 -> 31;
            case 27 -> 54;
            case 28 -> 58;
            case 29 -> 56;
            case 30 -> 23;
            case 31 -> 28;
            case 32 -> 16;
            case 33 -> 6;
            case 34 -> 44;
            case 35 -> 34;
            case 36 -> 39;
            case 37 -> 32;
            case 38 -> 26;
            case 39 -> 19;
            case 40 -> 2;
            case 41 -> 0;
            case 42 -> 5;
            case 43 -> 24;
            case 44 -> 59;
            case 45 -> 29;
            case 46 -> 8;
            case 47 -> 42;
            case 48 -> 45;
            case 49 -> 63;
            case 50 -> 60;
            case 51 -> 10;
            case 52 -> 38;
            case 53 -> 14;
            case 54 -> 47;
            case 55 -> 1;
            case 56 -> 36;
            case 57 -> 3;
            case 58 -> 15;
            case 59 -> 33;
            case 60 -> 4;
            case 61 -> 9;
            case 62 -> 41;
            default -> 18;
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
        AutoSorter.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_838() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Ed\u000bp\u001b)Y~\t,\u0001=I}B=\u00055Ox\u0018p\u00001ZzB\u045e";
        objectArray[1] = "2Y$]D-,Q>\u0012\"9+P\u0001Y\u001e";
        objectArray[2] = "W\u0014i\u0016\u0000jI\u001csYgkX\u0007~\u0003Am";
        objectArray[3] = "0p\u000e]^{;\u007f\u001f\u0012?u0t\u001bH";
        objectArray[4] = Boolean.TYPE;
        AutoSorter.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "}[l\u001aK<aAnFQ(qB%WU wG\u007f\u001aP$bE%\u01d1";
        objectArray[6] = "\u0014\\gKVV\u0014\\p\u0017ZY\u000e\u0017p\tZL\tf!V\b\u0007";
        objectArray[7] = "e\u000eT.\u0006Cn\u0001Ea{[}\u0006L(";
        objectArray[8] = "Z\u0011\u001c\u0003UDF\u000b\u001e_OPV\bUNKXP\r\u000f\u0003N\\E\u000fU\u01e2";
        objectArray[9] = "H`\u000f\u0005'\u001dH`\u0018Y+\u0012R+\u0018G+\u0007UZJ\u001csM";
        objectArray[10] = "E~\u0013\u0018QQE~\u0004D]^_5\u0004Z]KXDV\u0003\r";
        objectArray[11] = "f\u000e)(\u0013ox\u00063gqs\u007f\u001b";
        objectArray[12] = "\u001d\tA\u0015s~\u0016\u0006PZ\u001f}\u0018\u0004R\u00153";
        objectArray[13] = "gc}\u0013AGykg\\'S~jF\u0013\u001f";
        objectArray[14] = "sU0r\u007f~m]*=7~wW2z>e7r3}2\u007fp[(";
        objectArray[15] = "\bZjL]b\u0016Rp\u0003\u0000c\u0010^}@]D\u0016IyL\u001e";
        objectArray[16] = "ly\u0013n\f.rq\t!m9l}\u0006{Q";
        objectArray[17] = Integer.TYPE;
        AutoSorter.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "-=\u000e\b\u0011}-=\u0019T\u001dr7v\u0019J\u001dg0\u0007I\u0017L";
        objectArray[19] = ",f;}U\u0016,f,!Y\u00196-,?Y\f1\\xg\u000e";
        objectArray[20] = "6\u0018\u001b~5J6\u0018\f\"9E,S\f<9P+\"\\fa\u0016";
        objectArray[21] = Void.TYPE;
        AutoSorter.listOfString_2[21] = "java/lang/Void";
        objectArray[22] = "w{\"\u001a(zka F2n{bkW5}}'+[.f~`&U.fwgk@#\u007f}'\u000b[.f~`&U.fwg";
        objectArray[23] = "#Sh:f\u007f?Ijf|k/J!wxc)O{:uz%\u000fHx{h-M|";
        objectArray[24] = ":S\u0018\u000eJ{:S\u000fRFt \u0018\u000fLFa'i]\u0010\u0015\"m";
        objectArray[25] = "\u001anVDDo\u0006tT\u0018^{\u0016w\u001f\tZs\u0010rEDWj\u001c2D\u001e_v\u00062x\u0004@\u007f\u001bh^\u0018OO\u0001u]\u0019";
        objectArray[26] = "U|%\u0006J\u0000Kt?I\u0002\u0000Q~'\u000e\u000b\u001b\u0011M!\u0002\u0000\u001c\\|'\u0002";
        objectArray[27] = Double.TYPE;
        AutoSorter.listOfString_2[27] = "java/lang/Double";
        objectArray[28] = ")W.p]/5M,,G;%Ng=C3#K=pN*/\u000b/;N.3W,pB5\"P%;\u0001\u0017)A<2J";
        objectArray[29] = "\u0001\fh#\u001e:\u001d\u0016j\u007f\u0004.\r\u0015!n\u0003=\u000bPcb\u000b(\u0007\u0010h#%\u0003\u0001\u0019hh\u001e";
        objectArray[30] = "~~3\u0013{zbd1Oanrgz^eftb \u0013`ba`z\u0146";
        objectArray[31] = "\u000e^P7J:\u0012DRkP.\u0002G\u0019zT&\u0004BC7Y?\b\u0002Q|Y;\u0014^R7U \u0005Y[|\u0016\u001b\u000eKPu].\u0003@RTW+\u0014@R";
        objectArray[32] = ":\u001e-I\u001bR&\u0004/\u0015\u0001F6\u0007d\u0004\u0006U0B9\u0002\u001dS<\u0002-I:B!\u0018#\t\u000e";
        objectArray[33] = "\u0013<\u0014$O;\u000f&\u0016xU/\u001f%]iQ'\u0019 \u0007$\u0462";
        objectArray[34] = ";qZ5\u0013\u0006'kXi\t\u00127h\u0013x\r\u001a1mI5\b\u001e$o\u0013\u02b0";
        objectArray[35] = ">\u007f\u0005e@X\"e\u00079ZL2fL(^D4c\u0016eS]8#\u00112AY4`L\u0002|B%d\u0004\"QL%d\r%\u007fL?l\u0005.@";
        objectArray[36] = "YR_<2mEH]`(yUK\u0016q/jS\u000eV}4qPI[s4qYN\u0016\\/l_FQq!l_OVF9hS";
        objectArray[37] = "hv?e#!tl=995dov(>&b*+.% nj?e\u0013;hh=*?\u0007bp,\"?3";
        objectArray[38] = Long.TYPE;
        AutoSorter.listOfString_2[38] = "java/lang/Long";
        objectArray[39] = "\\Jlg\u0004\u0018WE}(c\u001aBN}cX";
        objectArray[40] = "b&\u0014Y\u0013~~<\u0016\u0005\tjn?]\u0014\rbh:\u0007Y\bf}8]\u0228";
        objectArray[41] = "=o\u001f,}\f!u\u001dpg\u00181vVac\u00107s\f,n\t;3\u001egn\r'o\u001d,b\u00166h\u0014g!4=y\rnj:3i\u001de`\u000b+";
        objectArray[42] = "\u000e+Er\u007f\u0012\u00121G.e\u0006\u00022\f?b\u0015\u0004wQ9y\u0013\b7ErH\t\u00144q9y\u0013\b7E";
        objectArray[43] = "5,v23H)6tn)\\95?\u007f.O?pby5I30v2\u000fH7<tn\u0012X.*xr&";
        objectArray[44] = "s{-|#Poa/ 9D\u007fbd1=Lyg>|8Hled\u0462";
        objectArray[45] = "\"~~AJ\u0019\u000bGb[HE\u0011SrX\u0003T\u0016@t\u001d^R\rFx]J\u0019*WeGDY\u001e\t";
        objectArray[46] = "\u001bC5 :#\u0007Y7| 7\u0017Z|m$?\u0011_& !;\u0004]|\u01a6";
        objectArray[47] = "M\"\u0013\u001a@`Q8\u0011FZtA;ZW^|G>\u0000\u001aSeK~\u0007MAaG=Z}t|G<\u0010fWrK#\u0000FK1c3\u0017QAfM\"";
        objectArray[48] = "=\u0014:,&w6\u001b+c[b$\u0001) ";
        objectArray[49] = "\u0019\u001fconS\u0005\u0005a3tG\u0015\u0006*\"sT\u0013Cq5uJ\u0005CI hN#\u0019m-o";
        objectArray[50] = "\u000e\ts+\u0001+\u000e\tdw\r$\u0014Bdi\r1\u0013356[s";
        objectArray[51] = "B\u0014;kE\u001a^\u000e97_\u000eN\rr&[\u0006H\b(kV\u001fDH93R\u0001Y\u0015r&[\u0006H\b(kD\f_\u00039+\u0019*[\u000321d\f_\u00039+\u0013,E\u00072\"R";
        objectArray[52] = "o<\u000f\u001bXyo<\u0018GTvuw\u0018YTcr\u0006O\u0006\u0002";
        objectArray[53] = "<@:*\u007fA<@-vsN&\u000b-hs[!z\u007f6$\u001b";
        objectArray[54] = "8kxXyw$qz\u0004cc4r1\u0015gk2wkXjr>7~\u0015hg$jp\u0004x,0lvXBO>av\u0018Xj\"ut\u0013y@8aR\u0013ew";
        objectArray[55] = "\u0005B&>\r9\u0005B1b\u00016\u001f\t1|\u0001#\u0018xc'Pg";
        objectArray[56] = " ?'\u0017H\u001c ?0KD\u0013:t0UD\u0006=\u0005g\u000f\u0010";
        objectArray[57] = "i\u000b+Sz\fi\u000b<\u000fv\u0003s@<\u0011v\u0016t1nJ'V";
        objectArray[58] = "\u0001<dwZW\u001f4~8\u0012W\u0005>f\u007f\u001bLE\u001f{P\u0001L\b){y\u001a";
        objectArray[59] = "q75b\u0018F}3ij\u001c@=#3b\u0000Z=\u0004(\u007f\r]z9)^\u0018@\u007f%";
        objectArray[60] = "V\nz\u0010|EZ\u000e&\u0018xC\u001a\u001e|\u0010dY\u001a\"X\u0015iSQ\u0019K\u0016f^Q\u0013|";
        objectArray[61] = "\u000b\fjhn\u0011\u0015\u0004p'\u000f\u0014\u0015\u0004sg!\b";
        objectArray[62] = "\u0013\u0007tcp\u000f\u000f\u001dv?j\u001b\u001f\u001e=.m\b\u0019[f9k\u0016\u000f[G$o\u001f\u000e";
        objectArray[63] = "\u0014\u0012*M\u0017B\u0018\u0016vE\u0013DX:\u001aE\u0011D\u0002\u001c6A";
        objectArray[64] = "0[sN8><_/F<8|XdO-';Us\t\u0005\u00013NiN\"6\u0010_iF:8=H";
        objectArray[65] = "q\u000fDJ\"\u0017o\u0007^\u0005o\ru\rGY~\u0007u\u001a\u001c\u007fe\u000f~;\\Bx";
        objectArray[66] = "GK7\u0010\f0[Q5L\u0016$KR~]\u00117M\u0017<Q\u0019\"AW7\u00107\tG^";
        objectArray[67] = ".bvl\"@\u0018Gvl5\u001c\u0014Hl'5\u0002\u0014]kVd]F\u0016#";
        objectArray[68] = "UDI\"\u0019! dB-\bnAjI&\f45";
        objectArray[69] = "\u0013-mA%\u0000f\rfN4O\u0007\u0003mE0\u0015s";
        objectArray[70] = "^\u0018\"\u0014/5R\u001c~\u001c+3\u0012\t\"\u00128?O\n~4\u0018/O\r?\u0010\u001c5]\u0015\u0000\u000f49Y\n#";
        objectArray[71] = ")\u000fQy&/%\u000b\rq\")e\u001eBd:)%\t\rw=!'\u001d\rW=!'";
        objectArray[72] = "\u0018\u001dXnn>\u0004\u0007Z2t*\u0014\u0004\u0011#p\"\u0012\u0001Knu&\u0007\u0003\u0011\u0385";
        objectArray[73] = "@\tM\u001a\u0019X\\\u0013OF\u0003LL\u0010\u0004W\u0007DJ\u0015^\u001a\u0002@_\u0017\u0004\u01c7";
        objectArray[74] = "Y|b\tE\u001fUx>\u0001A\u0019\u0015_q\u0012X\u0004Tsu!a9";
        objectArray[75] = "z\\\u00137\u0010\u0007vXO?\u0014\u00016t#?\u0016\u0001lR\u000f;4\u001awK\b:\u0001\u001a";
        objectArray[76] = "WO>-s\u0013KU<qi\u0007[Vw`m\u000f]S--`\u0016Q\u0013+fo\u0002]OwJS\u0003VY<qd\u0014\u000by";
        objectArray[77] = "U1,q.9U1;-\"6Oz;3\"#H\u000blj{g";
        objectArray[78] = "){P:\u001fy5aRf\u0005m%b\u0019w\u0001e#gC:\f|/'Rb\bb2z\u0019f\bb\"lE:(z#gCF\bb\"lE')";
        objectArray[79] = "&8ue:\u0001&8b96\u000e<sb'6\u001b;\u00027xo";
        objectArray[80] = "\u0013bvQUW\u0013ba\rYX\t)a\u0013YM\u000eX0J\u0000\b";
        objectArray[81] = "(WDJ\u0005N4MF\u0016\u001fZ$N\r\u0007\u001bR\"KWJ\u0016K.\u000bF\u0012\u0012U3V\r\n\u0012O0JQ\u000fY~1@M\u0010'Z$NF\u0010";
        objectArray[82] = "\f\u0015\u0016\u001e{C\f\u0015\u0001BwL\u0016^\u0001\\wY\u0011/P\u0005/\u001c";
        objectArray[83] = "\u001d*?\u0006ba\u001d*(Znn\u0007a(Dn{\u0000\u0010x\u00119=";
        objectArray[84] = "hS\u000e#XKhS\u0019\u007fTDr\u0018\u0019aTQuiH5\r\u0017";
        objectArray[85] = "P\u001d\u0013Z\u000fO\\\u0019OR\u000bI\u001c\t\u0015Z\u0017S\u001c.\u000eG\u001aT[\u0013\u000f";
        objectArray[86] = Float.TYPE;
        AutoSorter.listOfString_2[86] = "java/lang/Float";
        objectArray[87] = "\u001aV:\u007fu*\u001aV-#y%\u0000\u001d-=y0\u0007lxb.";
        objectArray[88] = " 3yQdw<){\r~c,*0\u001czk*/jQwr&oL\nej*3V\u001eui\u000e\u0011W";
        objectArray[89] = "\u001e\u00177a~4\u0002\r5=d \u0012\u000e~,`(\u0014\u000b$am1\u0018K#6\u007f5\u0014\b~\u0006^.\u0005\u0004$&c/<\u0004>.k$\u0003";
        objectArray[90] = "Z\u001d[%bWZ\u001dLynX@VLgnMG'\u001e99\u0006";
        objectArray[91] = "y&*\u001cJey&=@Fjcm=^F\u007fd\u001co\u0000\u00115";
        objectArray[92] = "\u0011),hXw\u000f,,7i'\u001c9#;>v@m}WPuF&w,Pu\u00191$";
        objectArray[93] = "R`]7\u00174\u001br^\u0007\u0006EV+\u001c>\u00148\u000fuHzozR*\u001f|\u0012#\f~[\u0007";
        objectArray[94] = "Lk&4\u001d\u0012\u0005y%\u0004\u0202c\u000e~ =\u0003\u0003\u0005}6>";
        objectArray[95] = "w\u0018`K\u000e\u001b>\nc{\u051aj4\u0010%\u001cL\u0006u\b&@";
        objectArray[96] = "=O2Pj\u0002t]1`\u01bas?\u0000t^.\f~\u0000w\tj";
        objectArray[97] = "s)l+g}:;o\u001b\u00c5\f1<j\"yl:?|!";
        objectArray[98] = "L[\u0001\u0014,N\u0005I\u0002$\u0564?\nF\u0014X9NIG\u0006\u001e";
        objectArray[99] = "lN\u001c\u0016gw:\u0001\n\u0016eK4\u000b*\u000ff08\u0016\u000eu15(\u001b\u0000Jzp:\rr";
        objectArray[100] = "IL 3O/\u0002Pv9\u007f|\u001eN-n\u0016p'@-~\u0012\u0016CW4h\r)\b\u0012&~\u007f";
        objectArray[101] = "l\u00129^IH:]/^Kt:A+=\u001f\u001e*\u001c8MLJd\u0015W";
        objectArray[102] = " \"y2\u0018fi0z\u0002\u00ab\u0017c*<eZ{\"2?9";
        objectArray[103] = "$p\u001esN\u000fmb\u001dC\u017f~ti\u000frF\u0006}z\u001a|";
        objectArray[104] = ":\u000e\u0001M@'2J\u0000[#;9\n\bMXVz\u001d\u001e\u0019L&)IP\u0010#l>\n\n[\u001c'{\u0018\u001c)";
        objectArray[105] = "Rd4w]PLa4(l\u000bSe?/\u00009\u0000 gtlWGha+\u0017\u0010Uxo2l\u0000\u0007k81W\f\u0000e%H";
        objectArray[106] = "\u0007\u0016z,>7N\u0004y\u001c\u019fF\u0001[x&z$N_mwF";
        objectArray[107] = "_\u001e'{\tP\u0016\f$K\u0494!\u0019\u000327\u001cPZ\u0002 q";
        objectArray[108] = "\u001eOo\u0005<'\u001c\u00155\u0000=[B@/\u000eb7p\u001dhT<[\u001bA(So NMb\u0004\u0005bEPc\u00014aCF!\u0000\u0005";
        objectArray[109] = "\u0013,.\u0018\f\u0000R,-OH\u007fVrxEK'ChhK\\\u007fAzy\u0017@\u0007Hil\u00190ETnxT\u000f\u000e\u0011|n&";
        objectArray[110] = "%\"ABc|zjJ\u0003d\u0006}u^T\u0000;!j\n\u000fbt%\u007f[3n?ntI\bb8`i0";
        objectArray[111] = ",i0q+;wm?u8Az}s\n1&vJf?=(nl\u000fr::(zt'6p\u007f\u00106+k;diu$<q|\u0010";
        objectArray[112] = "\r\u0003$M7\u0007X\u000fn\u001a]\u0019\\\u0013?\u00171+\bWeNf|Z\u00065A-\u0004S\u0015 O]";
        objectArray[113] = "2>\u0016)\nl1\"\u0010)Y\fd2\u0005\f\u0000pq>\t\u0012\u0015e`<yp\the#\u0018.U2y'y";
        objectArray[114] = ")1C),\u0007b-\u0015#\u001c@p0Wt[P\u0019nTdwL&%\u0011va>)1C),\u0007b-\u0015#\u001c";
        objectArray[115] = "&\u000eS+vM$\u0019H<M@#\u001a\\77$'\u0016B:r\u001f\"\rJ6";
        objectArray[116] = "\u0006k\r\u001f W\u00182\n +]\u001aj\u001aMQ\n\u0015rTO!YA<] kN\u0002f\u0016\u001f \u000b\u0010pd";
        objectArray[117] = "\u0013aw WLOlpwh\u0480(;#p\u0006\u001dQo3k\u0016\u0016(";
        objectArray[118] = "7u\u0018\b\u000fC?}F\u0003\u0015%a(^!\u0012L\u007f(X2\u0011Cr(R\u0005v\u001c0\u007fS\u001eMAg8YIv";
        objectArray[119] = "\u001a;\u0014s%bS)\u0017C\u0464\u0013B0\u0017;f/Zv\u0012%]";
        objectArray[120] = "ln\\P\u001do+|L^\u0004\u0014;v@\n\u0012Ch'\u0015^~-,f\u0013\r\u0005j>v\u001d\u0014";
        objectArray[121] = "6u\u001a9;\u0000\u007fg\u0019\t\u01d9qt`\u001c0%\u0011\u007fc\n3";
        objectArray[122] = "hg\u0013@^R#`MG8Cwf\u007f\u001c8\u0015\"#DC\b]gfC\u00108";
        objectArray[123] = "V%]\u0015F\u0017H ]JwLW$VM\u001b~\u0001f\n\u0017I)\u0003?\b\u001aK\u0013UhYMH)TaDM\u000e\u0012XfJPw";
        objectArray[124] = "9\u0005T$!`p\u0017W\u0014\u008b\u0011~\u0016O.e(m\u001aH\u007f";
        objectArray[125] = "Ob\u001ew\tO\u0014f\u0011s\u001a5\u0017`e/\u0013V\u0017}N\u0001\b5JwZu\u001eN\u001f{\u0010\"t\u000f\bfJ:KDMt\\H";
        objectArray[126] = "\b6\bR#GT;\u000f\u0005\u001c\u01a83;\f\u0010{\u0004\b7\u000b\u001ef}";
        objectArray[127] = "%FsEH,\"\f`\b\u0012By\u0011~XN.KE=\u0005\u0016}\u001cE>\u0003[rgE>\\L!\u001c";
        objectArray[128] = "A\rF2Us\u0015\r\u00111?\u03cb$\u0019^$@iTM^sC";
        objectArray[129] = "8\u001c_@\u0007h&Z\u0003N``5^YF\fRf\u001e\u0000\u001d^\u00055@[J\u0019o6P[F`";
        objectArray[130] = "e=%e`\u0001}{ {[Z|*<{2Y\u0006-4wjM~$'bd=";
        objectArray[131] = "Na&.\brQ}z+0$Oe+\u0000L'K\u0003&-K7\u0011a {M4.99<[8\u0011r|.MJ\u0014}:*Bu_8(<0!Giv1H(T|xA";
        objectArray[132] = "\u0003t\u001d[i2Hs\u001eK/M_|\u000fWr!m(I\n)v:(\u0016\no<Ck\u0019]%$:";
        objectArray[133] = "\u0016Vw}\u000e\u001dQC=;m\u0295+\u0012(8\rT\u0012\\ 9S%\u0011R0j\u001f\u001aZ\u0017\"|m";
        objectArray[134] = "\u0013\u0019mu%(\u000b_hk\u001eU<&TKQ\u0014\u0013\u0019mu%(\u000b_hk";
        objectArray[135] = "\u0002,Y\u0005en\nhX\u0013\u0006G%\t9\u001b\u007f\u007f\u001c6H\u0013;~\n";
        objectArray[136] = "!\u0003[:'rh\u0011X\n\u027d\u0003y\bXrd?aN]l";
        objectArray[137] = "J|_\u0001I@\u001e|\b\u0002#\u056e/j\u000e\u0004JW]5SAX0";
        objectArray[138] = "\u001b\f4(7i\u0016Rt%^/\u0004L\f,7>X@t%$+V06-!d\u0006@eyomi\nf8n;\u0019Y2vgT";
        objectArray[139] = "U5+\u0014Y\u001b\u0012:.\t\u0007&7I^3|j7\u0004,E\u0004F\u000f9kJ\u0001[Q";
        objectArray[140] = "mP\u0019_)bs\t\u001e`9yyL\u0019\u001c?\u007f\u0014\u000f\u0015\u001c5}yX\u001d\\6\u0005";
        objectArray[141] = "uK1y5=v[1uL2uU3u \u0000!\u0014o*sWv\u0010!u5lz\u0017/hL";
        objectArray[142] = "^qz`\\\u0011\u0017cyP\u051e`\u0019baj\u0018Y\nnf;";
        objectArray[143] = "\u000e)G\u000e\u0005/Y!\u0007\r}$Z<GcG(H|T\u0013\u0014|\u0006u;";
        objectArray[144] = "bJkRAO+Xhb\u0342>h_r]DL<\u000b \u001a9";
        objectArray[145] = "Gd*3j\u001a\u000ev)\u0003\u045akGwl3-Q\u001bzkd\u0012";
        objectArray[146] = "\u0018_q\u00015\"\u0007C-\u0004\r{\u0003|v\u0010`|\u0004Zj\u001fCg\u001cY\u0010Tsg\u0013O/\u001f6u\u0005=";
        objectArray[147] = "o\u0005^z\u001e\u0010m\u0012Em%\u0003`\u0011_pY\u0014w%SwY\u0018k\u0011E\u000b[\u001bb\u0000]u^\u00155\u0006>e\u001c\u000bj\u0007\u0005i\u001b\u0005w~";
        objectArray[148] = "T-gHa\u0010\f%d\u0016nu\u00028&+v\t\u0004);\u0016w0\u000433\u001e|\u000fml#N.\b\u00177'A*\u001bm";
        objectArray[149] = "|~\u0006\rPR+vF\u000e(_,`<\rXCE!\u0004\u001dCMzjA\u000fU?";
        objectArray[150] = "^M\u000fKW\u0011VEQ@Mw\b\u0010IqS\f\u001b\u001aPuI\u001e\u0003%O]E\u001a\u001c\u00065\u0003E\u0014\t\u0012NG@\u0005\u001cE5";
        objectArray[151] = "*K\"\u0015\u0000xvF%B?\u0502\u0011Is^B}sO%XAB+VbNM}`\u0013pX?";
        objectArray[152] = "\u001e*!&\u001b\u0006_*\"q_y]xgu[yI,n\u007f^BE+`b'";
        objectArray[153] = "L\u0000Y)\u001c^M\r\u0006-Kf\u02bcm[:\u0017\u0000\t]\rk\u0012^I";
        objectArray[154] = "2pqWA\u000b20&\u0000\u0001zd'5z\u001c\u001cw#(W\u0016\u0000\u000bsp\u000b\u0019\u001aztv\\\u0010\u0013\u000b";
        objectArray[155] = "\u0005ahT3uBt\"\u0012P\u02298ukZ74\u0003ylT*M";
        objectArray[156] = "E3#w\b\u0010@7(!\u000em\u001309\u0016\u0015\n\u0002<)#\u0015mE2\u007f>\u0005\u0006Cb?>\u0000m";
        objectArray[157] = " \u000bH-E;'\r\u001f$LJ|_\u000e/B&N\u000fNt\u0014Jr[\u0018~U2{H\rp%";
        objectArray[158] = "LC\u0005i\u000f>\u001a\u0012\u00007O\u000e\u02db.Xq\u000ee\u0007\u0011\u00134\u001csu";
        objectArray[159] = "Vw&%0j^u0,t\u000f\u0005u.6,\u000fVx%96n\b$\u007f%2\u000f\u0001!3034\r&=-J";
        objectArray[160] = "e\u001aW,Q\u001bb\u0002Z=m\u001b6\t8{\u0007\rj\nH(SCce\u0002?\u0010\u0019(ZIz\u0002\u000fZ";
        objectArray[161] = "w\u0013ib yj\u001c\"fO2\u007f\u000bFh+4\u007fw\"k0y}\u0007q?~p\u0012\u0019!s(0)\u0015&}5I";
        objectArray[162] = "h-%\f\u0012x4\u007f3S\u000f\u0012?z$[\u001bY8{5]\u0012\u0012?$,W\u000f)3#\"Jv";
        objectArray[163] = "\"@`I\u0019meU*\u000fz\u016f\u001f\u00035R\b/z\u000b7D\u0001k\u001fTcG\u001d,$XdI\u0000U";
        objectArray[164] = "\\s?z*OB*8E0LH|,E5\u0011Wr/~9\u0016YoV";
        objectArray[165] = "\u0018V=2w#V^<l\u0006\u007fKOd5jM\u0019\u0002:j\u0006 XNo 9k\u001d\\yR";
        objectArray[166] = "g3\u0011L%\"d#\u0011@\\-g-\u0013@0\u001f3lH\u0016bH7l\n\u001d`*xh\u001fL\\&3#\u0014^g*4-\t'";
        objectArray[167] = "\u0019gWg(-\u0001!Ry\u0013I'@s^U^z\u007fTgk*Fg\u0012bu";
        objectArray[168] = "\u0002'5\u001d\u0003@\u001c\"5B2\u001b\u0003&>E^)Qab\u001c2\u0010W(9[\t\u001cP&$\"";
        objectArray[169] = "\u007f\u0013!;\u001b[~\u001e#c&\u0003`3*oI\u0006v\u0003M:X\u001fp\u001drq\u001d\rfo";
        objectArray[170] = "\bX0I<UZSfC\u0003\u000bf\b0Z9\u001b\u0004G4Oh'[\bt\u0019?E\u0014\faH\u0003";
        objectArray[171] = "\u001b|!\u001cI^Rn\",\u0573/Yj3\u0013@HG34";
        objectArray[172] = "&BNu!^zOI\"\u001e\u018e\u001d\u001d\u001f>#\u000efH\u0013ttd'_\u000e.l[l\u001a\u001c8\u001e";
        objectArray[173] = "\u0015EK~'L\\WHN\u0539=\u0013\bItc_\\\f\\%_S\u0017GW7d_\u0010IJN";
        objectArray[174] = "?_~p\u0016N?Gm/+R?[\u0010\u007fVRjD-0\u0015H:#y2E\tkZy*VVV";
        objectArray[175] = "\f\u001fz{\r)\u0012\u001az$<r\r\u001eq#P@]\\-u<v\u001e[m{S&_\fqD]iY\u001e.+\r(\u000e\u0002\u0011%B.\u001c]~u\u0003y\u0000bp:\u0005k_\r {Rw`";
        objectArray[176] = "QU!P\u0012P\u0004Yk\u0007xN\u0000E:\n\u0014|T\u0001`SD+\u0006P0\\\bS\u000fC%Rx";
        objectArray[177] = "kK~5K\u00047Fybt\u0430PC*oEN(J9zK>";
        objectArray[178] = "\f%/\t@j\u0001{o\u0004)2\u0013ew\u0001E\u0000G!-_\u0012W\u0015p}WY/\u001cchY)m\u0014f'\tY>@(.f[kFv~[V5\u0006{\u0017";
        objectArray[179] = "Rav1]\u001d\u001bsu\u0001\u0241l\u0011i3f\u001f\u0000Pq0:";
        objectArray[180] = "IrUIdzApC@ \u001f\u001d{^;p&\u0002zK\u0000|!\fg2";
        objectArray[181] = "Z:\u0010L^\u000eGk\u000fD;\u000bIe\u0016G|\u001b j\u0002@\n\u0005Xc\u0011U\u0004uZ:\u0010L^\u000eGk\u000fD;";
        objectArray[182] = "fV\u0011$ikn\u0012\u00102\n}fC\u0010&c~\u001cD\u0018*;jdM\u000b?5\u001a";
        objectArray[183] = "HM\u0003j`R\u001dN\u0014*m*\u000b\u001c\u001b1nC\u001b\u0015\u001fZ7\u0014K\u0000\u0015ajC\f\nBZ2F\nL\u0018!gJ@\u001brc0D\u0012\u001dN5\u007fR\u0012\u001fr";
        objectArray[184] = "e\u00108\u007fQq{I?@[jf\u001b8% \u007f`\u0018o}Y\u007fx\u000b0@";
        objectArray[185] = ";\u0001lCB@&\u000e'G-\u001f3\u0019CII\r3e'JR@1\u0015t\u001e\u001cI^";
        objectArray[186] = "(F/z\u00061qDa9]J~MbT\u000e5\u0011\u0019y;Wv+O.j\u0000u\u0011";
        objectArray[187] = "^^G|`J\u001bKAl\u0004ndj4\u0007\u007fD\u001dJ\u001bf:Q\u001bZ";
        objectArray[188] = "7BB\u000fbn~PA?\u0573\u001f0^B\u0002pdeR\bU\u001a$o\u000f\t\u0000 xb\b^?";
        objectArray[189] = "E\u001a\u000fa};B\u0002\u0002pA)\u001b\u0017\r\f*;\u0010T\u0010t#(\u0005Z`";
        objectArray[190] = "\"u\u001aQ\u007f\u0013~f\u0004\u00044lt{\nbm\u0007x{\n:=\btwFU5\t|s\u000f:";
        objectArray[191] = "Kfy-/+Cn'&5M\u001d;?\u0004?1\u00127%3\u001c \u0012?==17ros'j)\u00183!154r";
        objectArray[192] = "l\u0001ZlI\u001er\u0004Z3xEm\u0000Q4\u0014w;B\rnG 9\u001b\u000fcD\u001aoL^4G nEC4\u0001\u001bbBM)x";
        objectArray[193] = "/\u0002\u001fwWp&[\u00168jw%\u000eC+= {]\u001eGS~(\u001f\u001a.\u0012`-\u001d\u001c";
        objectArray[194] = "7`\u001240\u0019~r\u0011\u0004\u0403h7sT4wRk~Sc";
        objectArray[195] = "!>'\u0013\u000f.(g.\\2)+2{Oe~to #\u000b%v4&_\t\u007f,1'";
        objectArray[196] = "+EO\u0012IUlJJ\u000f\u0017hn\u00134\u0013N\fs\u000fq\u000bO\u0015+\u0012\u0011\u0000L\u0003(t\b\u0017WQt\u0014\u0003\u0014AR\u0012";
        objectArray[197] = "nD\u0014oq%qXHjIvjG\u001ec\u0012yiZuk w?V\rb3b1&O~4v|\u0019\u0004;&`\u000eHLr.d5DK|3\u001d";
        objectArray[198] = " \r~\u001e{\u007f=\u00025\u001a\u0014\u01abESq\u0000\u007f=z\u00184\u0012iO+P}\u001amt'Ws\u0007\u0014";
        objectArray[199] = "d$BX0pa(J__;n+M6'-sp^[b;h=!\u000bb99qCDf,hMO\u000f-'zvC\b#:\u0003";
        objectArray[200] = "E*\u0006Or,E2\u0015\u0010O)K\u0012\t\n3U\u0013)\u0007\u001cs<\u00141\n\rO";
        objectArray[201] = "c\u0017(\u0005'w{Q-\u001b\u001c-i\t=}!vyVl\u001fnrl\u0007P";
        objectArray[202] = "\u0013\u001d2xBNR\u00037zD'O\u0017\"d\u0018K}@n5A'F\u00075;N\u0019X\u00025d\u007f\u001eS\u000b`g\u0004YA\u001bn~\u007f\u001eOG$u\u0006]@\u0010nm\u007f\u001eP\u001f<5C\u0017I\b2d\u007f";
        objectArray[203] = "G\u001c}=\u001d{\u000e\u000e~\r\u0517\n@\u0000}0\u000fq\u0015\f7g";
        objectArray[204] = "\u001c\u0014}_\u0017pH\u0014*\\}\u019cy\u001av\u001d\u000fj\u001dZnX\u0016\u0000";
        objectArray[205] = "ocu_hUp\u007f)ZP\thflq6\u0013bghW*\u001c\u000f8(\u0000`\bc=(U;\u001c\u000f;jM;\u001f0p/_-m5\u007fi[\"R~:{MPWq|\u007fBo\u001c4ni0j\u0013rjf\u000f!V`|\u0014^i\u001fhx/Rn\u0011u\u0001";
        objectArray[206] = "n\u0014;F0bm\b=Fc\u00028\u0018(|>d;\u0018.K)\u0002n\u001a3T)gf\u0018%]m\u0002";
        objectArray[207] = "\u0011Cl>J1XQo\u000ev@AZ}?B8HIh1";
        objectArray[208] = "\u0019V7?\u001ec\u0007\u000f0\u0000\u0006h\f0dj\u00104\u000f@7>^=`\n }\u0004v_Aeo\u0012\u0004";
        objectArray[209] = "\tph\u0013:RU}oD\u0005\u047c2*5Gk\u0014Sti\u001dw\u00102}lQb\u0011\tqk_\u007fh";
        objectArray[210] = "\u0003O\u007f\u0003(r\u001e@4\u0007G\u0399f\u0011p\u001d,0YZ5\u000f:B";
        objectArray[211] = "]W\u00035\u0018\u000b\t\u0003Qre\u0016\u0001Na0\u000f\u0006\\]\u0011c[HU2[`\u001aI\u0003B\b4T@l";
        objectArray[212] = "kA\u0006hVd?\u0015T/+}=B\u0018>Jp!g\t&+,0[T8[\u007fd\u0015]W\u0011h'O\u0016hZ-5Yd";
        objectArray[213] = "/\u001e\u000e$\u000b\u0012v\u001c@gPiy\u0015C\u0003\u000b\u0015}\u0018?b\rW&D\u00054Z\u0006qG?";
        objectArray[214] = "M~LFn\\\ffO\u001aTKXz2@8\\X`r\u001b*M^tMPo_H\u0006\nYjW\u000fjKAi\u000b5";
        objectArray[215] = "#-56t3d8\u007fp\u0017\u041f\u001eno.yw\u007f03tes\u001e968pr%516m\u000b";
        objectArray[216] = ",$*\u0003f/e6)3\u0506^*.kO}fm;!\t\u001e";
        objectArray[217] = "\\K8Y\u0010.\u0000F?\u000e/\u03dfg\u0017z\u0006B(\u000e\u0010b\u000bS\u0014\t\u0011w\u000eV/\u0005\u0016y\u0013/";
        objectArray[218] = "Nl3M&rIt>\\\u001ag\u0016Z&Zsjq*6_$'\u001aw=Np|q*6_$'\u001aw=Np|q";
        objectArray[219] = "+D\u0015\u00039\u0010bV\u00163\u0420a,X\u0015\u000e+\u001ayT_YAZs\t^\f{\u0006~\u000e\t3";
        objectArray[220] = "{a\u0016K%\n'3\u0000\u00148`#*5\u001e=\u0000#7\u0002w{\u001e?:\u001fH0[-,m";
        objectArray[221] = "[ x>Rs\n<0h q\\452Zfw*.\u0015]oUMr9_;^=!m\u001121w\",\u0010dA$vb\u0019\u000b";
        objectArray[222] = "GL\u0013a\u0000\"\fKMff3XMm \u000195\b\u001bc\u0001d\u0005@^&\u000675";
        objectArray[223] = "RI\u0002\"\u0019u\u001cA\u0003|h\"\rA_.?|T\u0017\u0004BV)ULJ{\u0018!T\u0012";
        objectArray[224] = "#\u001a\u0000kpgv\u0016J<\u001ayr\n\u001b1vK&NAh\"\u001ct\u001f\u0011gjd}\f\u0004i\u001a";
        objectArray[225] = ">\u001f\u0014\u0015\"\n7F\u001dZ\u001f\r4\u0013HIHZjD\u0010%s\u001e>A\u001d\u001bm\u001b>\u001e";
        objectArray[226] = "A)I\f\u0005j\u0005,X\u0019R\u0011\u0003/V-\rx\u001c\u000bL\u000e2x\u0004\"*[\u0006j\u00119\u0010\u0002\u0001a\u001a.*\fSc\u001f;\u0011\u0000Tm\u0002B";
        objectArray[227] = "\u0003E\u001eK\u001at\u000b\u0001\u001f]yB7r~U\u0000e\u001d_\u000f]Dd\u000b";
        objectArray[228] = "'\u0014\u0017\u0017\tYc\u0011\u0006\u0002^\"q\u0012\b6\u0001Kz\u007fM\u0015\u001dKeE\u0014\u0012\u0016@r\u007f";
        objectArray[229] = "WeI\u001ag&J4V\u0012\u0002<K\"l\u0015f @^Y\u0015hl]&P\u0006}b-";
        objectArray[230] = "{v5u\u0003\u0018|n8d?\u0010?D?`C\u0000D3$eT\u0003{xawBq";
        objectArray[231] = "8\u0002Et|(9L\\.\u0011U\u00154h\u0013\u0011e:\u001b\u0018\"!dt\u0002B";
        objectArray[232] = "DQ\u0002f\u0017\\\rC\u0001V\u0094-\u0002L\u0017*\u0002\\AM\u0005l";
        objectArray[233] = "ML m6cJJwd?\u0012\u0011\u0018fo1~#H&4f\u0012\u001f\u001cp>&j\u0016\u000fe0V,\u0011Lz~ob\u0019M$\u000f";
        objectArray[234] = "2Ci\u001aaowUrW\u001eC\f`^'fo:\u0013fJ#y!^";
        objectArray[235] = "Q\u0005\tP\u001c\u000eO\\\u000eo\u0016\bZ\u000e`\u0004\u0004\u0003\u0019\u0013\u0018\r\u0017\u0016\u0017c";
        objectArray[236] = "\u001fNI\u000f\t;_V\f\u0016c%\rC\u0015\u0006\u001f2\u001ab\u0015\u0010\u00073`\u0016\u001e\u0002S0\u0010EJLZ_]\u0011\rG_=\u0012\u0015\u0018\u0016c/P@\u0011\u0014\u000f-\u0018V\u001e}\rf\u0012K\rF\u0001a\u001cVt";
        objectArray[237] = "u\u0018\t\u0018TWsHI\u0018Q<#\u001aO0D])\u001eI\u0019tU6\u0016O\u000fXQLN\u0003ROE*F\u000b\fD_L";
        objectArray[238] = "\u001cm+5B)U\u007f(\u0005\u0125X\u001bq+8P#N}ao:cD `:\u0000?I'7\u0005";
        objectArray[239] = "4*+BDo*:)\u000b5{9)0\u001eSl\u00182/\u001epq 7+\b5i!.s\u0015Ub\"8ps";
        objectArray[240] = "II[\u0019'a\u0000[X)\u00b0\u0010\u000b_I\u0016.w\u0015\u0006N";
        objectArray[241] = "E]Knm+]\u001bNpVO{bwW\u0010X&EHn.,\u001a]\u000ek0";
        objectArray[242] = "\u001eTHt\u0015CBYO#*\u0143%\u000e\u001a#X\u0003@\u0006\u00185QG%YL6M\u0000\u001eUK8Py";
        objectArray[243] = "\u0012\u0013\u0014\u0015\u0006mN\u001e\u0013B9\u0268)LE^\u0004=R\u0019I\u0014S";
        objectArray[244] = "O>,\u0018-\u001dF~>\u001b@\b>;x\u001az\u0018\\t|\u000f+$\u0003;<Y|FL?)\b@";
        objectArray[245] = "\\6!~`,Us{nxG\u0000a>lm+23|6;G\\5xnj6[3/gcG";
        objectArray[246] = "lA XA;8\u0015r\u001f<\":A:\u001a@$\u001cJ\u000b\rG$;XB]V6mK2\u000e\u0002xd$s\u001aYu:\u0019<YC%]\u001e(\u0018\f&-M|V\u0005I";
        objectArray[247] = "^^\bj\u001cu\u0017L\u000bZ\u0408\u0004YB\bg\u000e\u007f\fNB0";
        objectArray[248] = "a_q'\u000b\u0016\"P&m\u0013o=W0=\u001d\u0003\u000f\u0003sbEPX\u0006 &G\u0005#S,l\u0010o";
        objectArray[249] = "\u0016mLOJ;_\u007fO\u007f\u024fJUe\t\u0018\b&\u0014}\nD";
        objectArray[250] = "NWWqzq\u0011V\u0012`\u001b~J5\u0004{#+\u001c\\\r\"*d";
        Object[] objectArray2 = objectArray;
        objectArray[251] = "\"k\u0001]fLky\u0002m\u01ca=\"xG]!\u0007~u@\n";
    }

    private static Class calcClass_744(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoSorter.calcInt_1022(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoSorter.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2232(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2233(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2234(long l, long l2) {
        int n = AutoSorter.calcInt_1022(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoSorter.calcClass_744(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoSorter.calcClass_744(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoSorter.calcField_2232(clazz3, string2, clazz2)) != null) {
                    AutoSorter.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoSorter.calcField_2233(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoSorter.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoSorter.calcClass_744(236678213189413L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2232(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2233(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2234(long l, long l2) {
        int n = AutoSorter.calcInt_1022(l, l2);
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
                clazz3 = AutoSorter.calcClass_744(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoSorter.calcClass_744(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoSorter.calcMethod_2232(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoSorter.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoSorter.calcClass_744(236678213189413L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoSorter.calcMethod_2233(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoSorter.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoSorter.calcClass_744(236678213189413L, 0L);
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

    private static MethodHandle calcMethodHandle_744(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'F' || c == '\u00c0' || c == 'p' || c == '\u00fd') {
                field = AutoSorter.calcField_2234(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoSorter.calcMethod_2234(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1030(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoSorter.calcMethodHandle_744(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1170(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ BlockPos plainSite_588(Object object, long l, long l2) {
        CallSite callSite = siteCS_588;
        if (callSite == null) {
            callSite = siteCS_588 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ BlockPos plainSite_590(Object object, long l, long l2) {
        CallSite callSite = siteCS_590;
        if (callSite == null) {
            callSite = siteCS_590 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_591(Object object, long l, long l2) {
        CallSite callSite = siteCS_591;
        if (callSite == null) {
            callSite = siteCS_591 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ void plainSite_592(Object object, ItemStackUtil2 itemStackUtil2, long l, long l2) {
        CallSite callSite = siteCS_592;
        if (callSite == null) {
            callSite = siteCS_592 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00c0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/impl/ItemStackUtil2;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, itemStackUtil2, l, l2);
    }

    private static /* synthetic */ ItemStackUtil plainSite_593(Object object, long l, long l2) {
        CallSite callSite = siteCS_593;
        if (callSite == null) {
            callSite = siteCS_593 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ void plainSite_594(Object object, ItemStackUtil2 itemStackUtil2, long l, long l2) {
        CallSite callSite = siteCS_594;
        if (callSite == null) {
            callSite = siteCS_594 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00c0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/impl/ItemStackUtil2;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, itemStackUtil2, l, l2);
    }

    private static /* synthetic */ JsonConfigurationUtil plainSite_595(long l, long l2) {
        CallSite callSite = siteCS_595;
        if (callSite == null) {
            callSite = siteCS_595 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "p", MethodType.fromMethodDescriptorString("(JJ)Lorg/rusherhack/client/JsonConfigurationUtil;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_596(int n, long l) {
        CallSite callSite = siteCS_596;
        if (callSite == null) {
            callSite = siteCS_596 = AutoSorter.calcCallSite_1167(MethodHandles.lookup(), "a", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ boolean plainSite_597(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_597;
        if (callSite == null) {
            callSite = siteCS_597 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
        }
        return callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ void plainSite_599(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_599;
        if (callSite == null) {
            callSite = siteCS_599 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ void plainSite_600(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_600;
        if (callSite == null) {
            callSite = siteCS_600 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ void plainSite_601(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_601;
        if (callSite == null) {
            callSite = siteCS_601 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ void plainSite_602(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_602;
        if (callSite == null) {
            callSite = siteCS_602 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ void plainSite_603(long l, long l2) {
        CallSite callSite = siteCS_603;
        if (callSite == null) {
            callSite = siteCS_603 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00aa", MethodType.fromMethodDescriptorString("(JJ)V", null));
        }
        callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ boolean plainSite_604(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_604;
        if (callSite == null) {
            callSite = siteCS_604 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
        }
        return callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_605(Object object, long l, long l2) {
        CallSite callSite = siteCS_605;
        if (callSite == null) {
            callSite = siteCS_605 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_606(Object object, long l, long l2) {
        CallSite callSite = siteCS_606;
        if (callSite == null) {
            callSite = siteCS_606 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ BlockPos[] plainSite_607(Object object, long l, long l2) {
        CallSite callSite = siteCS_607;
        if (callSite == null) {
            callSite = siteCS_607 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)[Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_608(long l, long l2) {
        CallSite callSite = siteCS_608;
        if (callSite == null) {
            callSite = siteCS_608 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00aa", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ boolean plainSite_609(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_609;
        if (callSite == null) {
            callSite = siteCS_609 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
        }
        return callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ void plainSite_610(Object object, ItemStackUtil2 itemStackUtil2, long l, long l2) {
        CallSite callSite = siteCS_610;
        if (callSite == null) {
            callSite = siteCS_610 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00c0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/impl/ItemStackUtil2;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, itemStackUtil2, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_611(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_611;
        if (callSite == null) {
            callSite = siteCS_611 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ void plainSite_612(Object object, ItemStackUtil2 itemStackUtil2, long l, long l2) {
        CallSite callSite = siteCS_612;
        if (callSite == null) {
            callSite = siteCS_612 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00c0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/impl/ItemStackUtil2;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, itemStackUtil2, l, l2);
    }

    private static /* synthetic */ void plainSite_613(Object object, ItemStackUtil2 itemStackUtil2, long l, long l2) {
        CallSite callSite = siteCS_613;
        if (callSite == null) {
            callSite = siteCS_613 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00c0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/impl/ItemStackUtil2;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, itemStackUtil2, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_614(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_614;
        if (callSite == null) {
            callSite = siteCS_614 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ void plainSite_615(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_615;
        if (callSite == null) {
            callSite = siteCS_615 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ void plainSite_616(Object object, long l, long l2) {
        CallSite callSite = siteCS_616;
        if (callSite == null) {
            callSite = siteCS_616 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ String plainSite_617(int n, long l) {
        CallSite callSite = siteCS_617;
        if (callSite == null) {
            callSite = siteCS_617 = AutoSorter.calcCallSite_1167(MethodHandles.lookup(), "a", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ BlockPos plainSite_618(Object object, long l, long l2) {
        CallSite callSite = siteCS_618;
        if (callSite == null) {
            callSite = siteCS_618 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ BlockPos plainSite_619(Object object, long l, long l2) {
        CallSite callSite = siteCS_619;
        if (callSite == null) {
            callSite = siteCS_619 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ BlockPos plainSite_620(Object object, long l, long l2) {
        CallSite callSite = siteCS_620;
        if (callSite == null) {
            callSite = siteCS_620 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ String plainSite_622(int n, long l) {
        CallSite callSite = siteCS_622;
        if (callSite == null) {
            callSite = siteCS_622 = AutoSorter.calcCallSite_1167(MethodHandles.lookup(), "a", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ void plainSite_623(Object object, ItemStackUtil2 itemStackUtil2, long l, long l2) {
        CallSite callSite = siteCS_623;
        if (callSite == null) {
            callSite = siteCS_623 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00c0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/impl/ItemStackUtil2;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, itemStackUtil2, l, l2);
    }

    private static /* synthetic */ void plainSite_624(Object object, ItemStackUtil2 itemStackUtil2, long l, long l2) {
        CallSite callSite = siteCS_624;
        if (callSite == null) {
            callSite = siteCS_624 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00c0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/impl/ItemStackUtil2;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, itemStackUtil2, l, l2);
    }

    private static /* synthetic */ JsonConfigurationUtil plainSite_625(long l, long l2) {
        CallSite callSite = siteCS_625;
        if (callSite == null) {
            callSite = siteCS_625 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "p", MethodType.fromMethodDescriptorString("(JJ)Lorg/rusherhack/client/JsonConfigurationUtil;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ JsonConfigurationUtil plainSite_627(long l, long l2) {
        CallSite callSite = siteCS_627;
        if (callSite == null) {
            callSite = siteCS_627 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "p", MethodType.fromMethodDescriptorString("(JJ)Lorg/rusherhack/client/JsonConfigurationUtil;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_628(int n, long l) {
        CallSite callSite = siteCS_628;
        if (callSite == null) {
            callSite = siteCS_628 = AutoSorter.calcCallSite_1167(MethodHandles.lookup(), "a", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ JsonConfigurationUtil plainSite_630(long l, long l2) {
        CallSite callSite = siteCS_630;
        if (callSite == null) {
            callSite = siteCS_630 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "p", MethodType.fromMethodDescriptorString("(JJ)Lorg/rusherhack/client/JsonConfigurationUtil;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_632(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_632;
        if (callSite == null) {
            callSite = siteCS_632 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_633(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_633;
        if (callSite == null) {
            callSite = siteCS_633 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ BlockPos plainSite_634(Object object, long l, long l2) {
        CallSite callSite = siteCS_634;
        if (callSite == null) {
            callSite = siteCS_634 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ BlockPos plainSite_635(Object object, long l, long l2) {
        CallSite callSite = siteCS_635;
        if (callSite == null) {
            callSite = siteCS_635 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ BlockPos plainSite_636(Object object, long l, long l2) {
        CallSite callSite = siteCS_636;
        if (callSite == null) {
            callSite = siteCS_636 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ int plainSite_637(Object object, long l, long l2) {
        CallSite callSite = siteCS_637;
        if (callSite == null) {
            callSite = siteCS_637 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)I", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ boolean plainSite_639(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_639;
        if (callSite == null) {
            callSite = siteCS_639 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
        }
        return callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ String plainSite_642(int n, long l) {
        CallSite callSite = siteCS_642;
        if (callSite == null) {
            callSite = siteCS_642 = AutoSorter.calcCallSite_1167(MethodHandles.lookup(), "a", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ boolean plainSite_643(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_643;
        if (callSite == null) {
            callSite = siteCS_643 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Z", null));
        }
        return callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    private static /* synthetic */ int plainSite_644(Object object, long l, long l2) {
        CallSite callSite = siteCS_644;
        if (callSite == null) {
            callSite = siteCS_644 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)I", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_645(Object object, long l, long l2) {
        CallSite callSite = siteCS_645;
        if (callSite == null) {
            callSite = siteCS_645 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_646(Object object, long l, long l2) {
        CallSite callSite = siteCS_646;
        if (callSite == null) {
            callSite = siteCS_646 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ void plainSite_647(Object object, ItemStackUtil2 itemStackUtil2, long l, long l2) {
        CallSite callSite = siteCS_647;
        if (callSite == null) {
            callSite = siteCS_647 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00c0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/impl/ItemStackUtil2;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, itemStackUtil2, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_648(Object object, long l, long l2) {
        CallSite callSite = siteCS_648;
        if (callSite == null) {
            callSite = siteCS_648 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_649(Object object, long l, long l2) {
        CallSite callSite = siteCS_649;
        if (callSite == null) {
            callSite = siteCS_649 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ String plainSite_650(int n, long l) {
        CallSite callSite = siteCS_650;
        if (callSite == null) {
            callSite = siteCS_650 = AutoSorter.calcCallSite_1167(MethodHandles.lookup(), "a", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_652(Object object, long l, long l2) {
        CallSite callSite = siteCS_652;
        if (callSite == null) {
            callSite = siteCS_652 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ ItemStackUtil plainSite_653(Object object, long l, long l2) {
        CallSite callSite = siteCS_653;
        if (callSite == null) {
            callSite = siteCS_653 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ void plainSite_654(Object object, ItemStackUtil2 itemStackUtil2, long l, long l2) {
        CallSite callSite = siteCS_654;
        if (callSite == null) {
            callSite = siteCS_654 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00c0", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Lorg/rusherhack/client/impl/ItemStackUtil2;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, itemStackUtil2, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_655(Object object, long l, long l2) {
        CallSite callSite = siteCS_655;
        if (callSite == null) {
            callSite = siteCS_655 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_656(Object object, long l, long l2) {
        CallSite callSite = siteCS_656;
        if (callSite == null) {
            callSite = siteCS_656 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_657(long l, long l2) {
        CallSite callSite = siteCS_657;
        if (callSite == null) {
            callSite = siteCS_657 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "\u00aa", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_658(Object object, long l, long l2) {
        CallSite callSite = siteCS_658;
        if (callSite == null) {
            callSite = siteCS_658 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ BlockPos[] plainSite_659(Object object, long l, long l2) {
        CallSite callSite = siteCS_659;
        if (callSite == null) {
            callSite = siteCS_659 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)[Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ ItemStackUtil2 plainSite_660(Object object, long l, long l2) {
        CallSite callSite = siteCS_660;
        if (callSite == null) {
            callSite = siteCS_660 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/ItemStackUtil2;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ BlockPos[] plainSite_661(Object object, long l, long l2) {
        CallSite callSite = siteCS_661;
        if (callSite == null) {
            callSite = siteCS_661 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)[Lnet/minecraft/BlockPos;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ ClientLevel plainSite_662(Object object, long l, long l2) {
        CallSite callSite = siteCS_662;
        if (callSite == null) {
            callSite = siteCS_662 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/ClientLevel;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ BlockEntity plainSite_663(Object object, Object object2, long l, long l2) {
        CallSite callSite = siteCS_663;
        if (callSite == null) {
            callSite = siteCS_663 = AutoSorter.calcCallSite_1170(MethodHandles.lookup(), "R", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/BlockEntity;", null));
        }
        return callSite.getTarget().invokeExact(object, object2, l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoSorter.class, "calcObject_1029", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoSorter.class, "calcInt_1021", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoSorter.class, "calcLong_39", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_3() {
        try {
            return MethodHandles.lookup().findStatic(AutoSorter.class, "calcObject_1030", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

