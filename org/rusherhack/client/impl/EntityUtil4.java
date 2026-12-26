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
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.entity.Pose;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.accessors.entity.IMixinFireworkRocketEntity;
import org.rusherhack.client.api.accessors.world.IMixinClientLevel;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.Mode25;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPayload4;
import org.rusherhack.client.impl.events.game.EventPayload5;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class EntityUtil4
extends ToggleableModule {
    public final NumberSetting<Double> numberSetting;
    private final BooleanSetting booleanSetting;
    public static EntityUtil4 entityUtil4;
    private final BooleanSetting booleanSetting_1;
    public final BooleanSetting booleanSetting_2;
    public final NumberSetting<Double> numberSetting_1;
    public boolean boolValue;
    private final BooleanSetting booleanSetting_3;
    private int intValue;
    private final Timer timer;
    private double doubleValue;
    private boolean boolValue_1;
    private boolean boolValue_2;
    private Vec3 Vec3;
    private int intValue_1;
    public long longValue;
    private final BooleanSetting booleanSetting_4;
    private boolean boolValue_3;
    private final NumberSetting<Integer> numberSetting_2;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private boolean boolValue_4;
    private final Queue<Packet<?>> queue;
    private final Timer timer_1;
    private final HashSet<ChunkPos> hashSet;
    private final NumberSetting<Integer> numberSetting_3;
    private boolean boolValue_5;
    private final BooleanSetting booleanSetting_7;
    private int intValue_2;
    private InteractionHand InteractionHand;
    private int intValue_3;
    private final BooleanSetting booleanSetting_8;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void onDisable() {
        long l = longValue_1 ^ 0x58D8B70B8A21L;
        EntityUtil4 entityUtil4 = this;
        entityUtil4.intValue_1 = -1;
        entityUtil4.doVoid_853();
        entityUtil4.queue.clear();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    public static boolean isEnabled_1773() {
        var0 = EntityUtil4.longValue_1 ^ 5511911112885L;
        var3_1 = 2 & 5;
        var4_2 = WorldUtils.getEntities().iterator();
        var2_3 = ElytraFly.getSettingArray_18();
        block0: while (true) {
            v0 = var4_2.hasNext();
            do {
                if (!v0) {
                    return var3_1;
                }
                v1 = var4_2.next();
                if (var2_3 != null) {
                    if (!(v1 instanceof FireworkRocketEntity)) continue block0;
                    v1 = var5_5 /* !! */ ;
                }
                var5_5 /* !! */  = (IMixinFireworkRocketEntity)((FireworkRocketEntity)v1);
                var6_6 = var5_5 /* !! */ ;
                v2 = var6_6.getAttachedEntity();
                if (var2_3 != null) {
                    if (v2 == null) continue block0;
                    var9_7 /* !! */  = var5_5 /* !! */ ;
                    v2 = ((IMixinFireworkRocketEntity)var9_7 /* !! */ ).getAttachedEntity();
                }
                var12_8 = Globals.Minecraft;
                var15_9 = v2;
                var16_4 = var12_8.player;
                if (((Entity)var15_9).equals((Object)var16_4)) ** break;
                continue block0;
                v0 = 2 ^ 3;
            } while (var2_3 == null);
            break;
        }
        return v0;
    }

    @Subscribe
    private void setEventPayload4(EventPayload4 object) {
        block4: {
            block3: {
                boolean bl;
                block2: {
                    long l = longValue_1 ^ 0x4056F8AB3937L;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    EntityUtil4 entityUtil4 = object2;
                    Object object2 = object;
                    object = entityUtil4;
                    bl = (Boolean)((EntityUtil4)object).booleanSetting_1.getValue();
                    if (settingArray == null) break block2;
                    if (!bl) break block3;
                    bl = ((EntityUtil4)object).timer_1.passed(1500.0);
                }
                if (!bl) break block4;
            }
            return;
        }
        ((EventCancellable)object2).setCancelled((2 ^ 3) != 0);
    }

    @Subscribe
    private void setEventEntityRemove_1(EventEntity$Remove eventEntity$Remove) {
        block1: {
            int n;
            EntityUtil4 entityUtil4;
            block4: {
                LivingEntity class_13092;
                Setting[] settingArray;
                block3: {
                    Object object;
                    Object object2;
                    block2: {
                        long l = longValue_1 ^ 0x3AAD55140E6CL;
                        settingArray = ElytraFly.getSettingArray_18();
                        entityUtil4 = object2;
                        if (!((Boolean)entityUtil4.booleanSetting_5.getValue()).booleanValue()) break block1;
                        EventEntity$Remove eventEntity$Remove2 = eventEntity$Remove;
                        object2 = ((EventEntity)eventEntity$Remove2).getEntity();
                        object = object2;
                        if (settingArray == null) break block2;
                        if (!(object instanceof FireworkRocketEntity)) break block1;
                        object = object2;
                    }
                    object2 = (IMixinFireworkRocketEntity)((FireworkRocketEntity)object);
                    IMixinFireworkRocketEntity iMixinFireworkRocketEntity = object2;
                    class_13092 = iMixinFireworkRocketEntity.getAttachedEntity();
                    if (settingArray == null) break block3;
                    if (class_13092 == null) break block1;
                    Object object3 = object2;
                    class_13092 = ((IMixinFireworkRocketEntity)object3).getAttachedEntity();
                }
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                LivingEntity class_13093 = class_13092;
                n = ((Entity)class_13093).equals((Object)class_7462);
                if (settingArray == null) break block4;
                if (n == 0) break block1;
                n = entityUtil4.intValue_1;
            }
            if (n != -1) {
                entityUtil4.boolValue_4 = 3 >> 1;
                eventEntity$Remove.setCancelled(entityUtil4.boolValue_4);
            }
        }
    }

    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block8: {
            Object object2;
            block9: {
                int n;
                int n2;
                Setting[] settingArray;
                long l;
                block7: {
                    l = longValue_1 ^ 0x3B1BDB9176F3L;
                    settingArray = ElytraFly.getSettingArray_18();
                    EntityUtil4 entityUtil4 = object3;
                    Object object3 = object;
                    object = entityUtil4;
                    n2 = ((Boolean)((EntityUtil4)object).booleanSetting_2.getValue()).booleanValue();
                    if (settingArray != null) {
                        if (n2 == 0) {
                            return;
                        }
                        n2 = ((EntityUtil4)object).intValue;
                    }
                    n = -1;
                    if (settingArray == null) break block7;
                    if (n2 == n) {
                        return;
                    }
                    object2 = object;
                    if (settingArray == null) break block8;
                    n2 = ((EntityUtil4)object2).intValue;
                    long cfr_ignored_0 = 0x5C2225743E835219L ^ l;
                    n = 36;
                }
                if (n2 < n) break block9;
                object2 = object;
                if (settingArray == null) break block8;
                long cfr_ignored_1 = 0x5829794CC177F83BL ^ l;
                if (((EntityUtil4)object2).intValue <= 44) {
                    long cfr_ignored_2 = 0x5B91F828996B7C8AL ^ l;
                    long cfr_ignored_3 = 0x5C2225743E835219L ^ l;
                    InventoryUtils.swapSlots(6, ((EntityUtil4)object).intValue - 36);
                }
            }
            ((EntityUtil4)object).intValue_2 = (Integer)((EntityUtil4)object).numberSetting_2.getValue();
            object2 = object;
        }
        ((EntityUtil4)object2).intValue = -1;
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        block3: {
            LocalPlayer class_7462;
            block4: {
                boolean bl;
                block2: {
                    long l = longValue_1 ^ 0x572BFC1857CCL;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    EntityUtil4 entityUtil4 = object2;
                    Object object2 = object;
                    object = entityUtil4;
                    bl = (Boolean)((EntityUtil4)object).booleanSetting_2.getValue();
                    if (settingArray == null) break block2;
                    if (!bl) break block3;
                    Minecraft class_3102 = Globals.Minecraft;
                    class_7462 = class_3102.player;
                    if (settingArray == null) break block4;
                    LocalPlayer ChatTypeDecoration = class_7462;
                    bl = ((Entity)ChatTypeDecoration).method_18376().equals(Pose.FALL_FLYING);
                }
                if (!bl) break block3;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                class_7462 = MonsterRoomFeature.player;
            }
            Pose class_40502 = Pose.STANDING;
            LocalPlayer class_7464 = class_7462;
            ((Entity)class_7464).method_18380(class_40502);
        }
    }

    private void setInt_31(int n) {
        block18: {
            int n2;
            int n3;
            block17: {
                InteractionHand class_12682;
                int n4;
                int n5;
                Setting[] settingArray;
                long l;
                block16: {
                    int n6;
                    block10: {
                        block11: {
                            int n7;
                            block14: {
                                block15: {
                                    block13: {
                                        block12: {
                                            l = longValue_1 ^ 0x21E968AB98F2L;
                                            settingArray = ElytraFly.getSettingArray_18();
                                            EntityUtil4 entityUtil4 = this;
                                            n5 = n;
                                            long cfr_ignored_0 = 0x7ADF0DE3E8FE739L ^ l;
                                            n6 = 36;
                                            if (settingArray == null) break block10;
                                            if (n5 >= n6) break block11;
                                            n5 = ((Boolean)entityUtil4.booleanSetting_6.getValue()).booleanValue() ? 1 : 0;
                                            if (settingArray == null) break block12;
                                            if (n5 == 0) break block13;
                                            n5 = n;
                                        }
                                        n7 = -1;
                                        if (settingArray == null) break block14;
                                        if (n5 != n7) break block15;
                                    }
                                    return;
                                }
                                Item class_17922 = net.minecraft.world.item.Items.AIR;
                                int n8 = InventoryUtils.findItemHotbar(class_17922);
                                n7 = n8;
                                n5 = n8;
                            }
                            int n9 = n7;
                            int n10 = -1;
                            if (settingArray != null) {
                                if (n5 == n10) {
                                    long cfr_ignored_1 = 0x682E8DB7CEFE3161L ^ l;
                                    n9 = 8;
                                }
                                InventoryUtils.swapSlots(n, n9);
                                long cfr_ignored_2 = 0x5C223F868DB9BC18L ^ l;
                                int n11 = n9 + 36;
                                n10 = n11;
                                n5 = n11;
                            }
                            n4 = n10;
                            break block16;
                        }
                        int n12 = n;
                        n6 = n12;
                        n5 = n12;
                    }
                    n4 = n6;
                }
                long cfr_ignored_3 = 0x32717D0197E92C1L ^ l;
                InteractionHand class_12683 = class_12682 = n5 < 45 ? net.minecraft.world.InteractionHand.MAIN_HAND : net.minecraft.world.InteractionHand.OFF_HAND;
                if (settingArray != null) {
                    if (class_12682 == net.minecraft.world.InteractionHand.MAIN_HAND) {
                        long cfr_ignored_4 = 0x5C223F868DB9BC18L ^ l;
                        InventoryUtils.setHotbarSlot(n4 - 36);
                        ((IMixinMultiPlayerGameMode)Globals.Minecraft.gameMode).invokeEnsureHasSentCarriedItem();
                    }
                    Minecraft class_3102 = Globals.Minecraft;
                    BlockStatePredictionHandler class_72022 = ((IMixinClientLevel)class_3102.level).invokeGetBlockStatePredictionHandler();
                    n4 = class_72022.method_41937().method_41942();
                    class_72022.close();
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer class_7462 = MonsterRoomFeature.player;
                    ServerboundUseItemPacket class_28862 = new ServerboundUseItemPacket(class_12682, n4, RusherHackAPI.getServerState().getPlayerYaw(), RusherHackAPI.getServerState().getPlayerPitch());
                    ClientPacketListener TrapezoidHeight = class_7462.connection;
                    ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28862);
                }
                n3 = n;
                long cfr_ignored_5 = 0x5C223F868DB9BC18L ^ l;
                n2 = 36;
                if (settingArray == null) break block17;
                if (n3 >= n2) break block18;
                n3 = n;
                n2 = InventoryUtils.getSelectedHotbarSlot();
            }
            InventoryUtils.swapSlots(n3, n2);
        }
    }

    @Subscribe
    private void setEventMove(EventMove eventMove) {
        block7: {
            EntityUtil4 entityUtil4;
            EntityUtil4 entityUtil42;
            block4: {
                block5: {
                    boolean bl;
                    block6: {
                        long l = longValue_1 ^ 0x2B1FC3D31A22L;
                        Setting[] settingArray = ElytraFly.getSettingArray_18();
                        entityUtil4 = entityUtil42 = entityUtil43;
                        if (settingArray == null) break block4;
                        if (!((Boolean)entityUtil4.booleanSetting_3.getValue()).booleanValue()) break block5;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        bl = ((LivingEntity)class_7462).method_6128();
                        if (settingArray == null) break block6;
                        if (!bl) break block5;
                        bl = EntityUtil4.isEnabled_1773();
                    }
                    if (bl) {
                        EventMove eventMove2 = eventMove;
                        EntityUtil4 entityUtil43 = eventMove2.getMotion();
                        eventMove2.setMotion(((Vec3)entityUtil43).x * entityUtil42.doubleValue, ((Vec3)entityUtil43).y * entityUtil42.doubleValue, ((Vec3)entityUtil43).z * entityUtil42.doubleValue);
                        entityUtil42.doubleValue = Math.min(entityUtil42.doubleValue + (Double)entityUtil42.numberSetting.getValue() / 20.0, (Double)entityUtil42.numberSetting_1.getValue());
                        entityUtil42.Vec3 = eventMove.getMotion();
                        return;
                    }
                }
                entityUtil4 = entityUtil42;
                entityUtil42.doubleValue = 1.0;
            }
            if (entityUtil4.Vec3 == null) break block7;
            eventMove.setMotion(entityUtil42.Vec3);
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            Vec3 VanillaChestLoot = entityUtil42.Vec3;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            ((Entity)ChatTypeDecoration).method_18799(VanillaChestLoot);
            entityUtil42.Vec3 = null;
        }
    }

    @Subscribe(stage=Stage.ALL)
    private void setEventUpdate(EventUpdate object) {
        block37: {
            block39: {
                int n;
                int n2;
                int n3;
                Setting[] settingArray;
                block38: {
                    long l;
                    block36: {
                        int n4;
                        block31: {
                            block32: {
                                block35: {
                                    block33: {
                                        block34: {
                                            block29: {
                                                block30: {
                                                    block28: {
                                                        block27: {
                                                            Object object2;
                                                            Object object3;
                                                            block23: {
                                                                boolean bl;
                                                                block21: {
                                                                    block22: {
                                                                        block24: {
                                                                            int n5;
                                                                            block25: {
                                                                                block26: {
                                                                                    l = longValue_1 ^ 0x43A781B3D163L;
                                                                                    settingArray = ElytraFly.getSettingArray_18();
                                                                                    EntityUtil4 entityUtil4 = object3;
                                                                                    object3 = object;
                                                                                    object = entityUtil4;
                                                                                    bl = ((EventUpdate)object3).getStage().equals((Object)Stage.PRE);
                                                                                    if (settingArray == null) break block21;
                                                                                    if (!bl) break block22;
                                                                                    object2 = object;
                                                                                    ((EntityUtil4)object).intValue = -1;
                                                                                    ((EntityUtil4)object).boolValue_3 = 5 >> 2;
                                                                                    if (settingArray == null) break block23;
                                                                                    if (!((Boolean)((EntityUtil4)object2).booleanSetting_4.getValue()).booleanValue()) break block24;
                                                                                    int n5 = ((EntityUtil4)object).intValue_3;
                                                                                    n5 = n5;
                                                                                    ((EntityUtil4)object).intValue_3 = n6 + (3 & 5);
                                                                                    if (settingArray == null) break block25;
                                                                                    if (n5 >= (Integer)((EntityUtil4)object).numberSetting_3.getValue()) break block26;
                                                                                    object2 = object;
                                                                                    ((EntityUtil4)object).boolValue = 5 >> 2;
                                                                                    break block23;
                                                                                }
                                                                                object2 = object;
                                                                                if (settingArray == null) break block23;
                                                                                n5 = ((EntityUtil4)object2).intValue_2;
                                                                            }
                                                                            if (n5 > 0) {
                                                                                Object object2 = object;
                                                                                object2 = object2;
                                                                                ((EntityUtil4)object4).intValue_2 -= 3 >> 1;
                                                                                ((EntityUtil4)object4).boolValue = 2 & 5;
                                                                            } else {
                                                                                Object object5 = object;
                                                                                object5 = object;
                                                                                ((EntityUtil4)object5).intValue_3 = 3 >> 2;
                                                                                ((EntityUtil4)object5).boolValue = 3 >> 1;
                                                                            }
                                                                            break block23;
                                                                        }
                                                                        object2 = object;
                                                                        ((EntityUtil4)object).boolValue = 3 & 5;
                                                                        break block23;
                                                                    }
                                                                    bl = ((EventUpdate)object3).getStage().equals((Object)Stage.POST);
                                                                }
                                                                if (bl) {
                                                                    ((EntityUtil4)object).boolValue_3 = 5 >> 3;
                                                                }
                                                                object2 = object;
                                                            }
                                                            n4 = ((Boolean)((EntityUtil4)object2).booleanSetting_2.getValue()).booleanValue();
                                                            if (settingArray == null) break block27;
                                                            if (n4 == 0) break block28;
                                                            n4 = ((EventUpdate)object3).getStage().equals((Object)Stage.ON);
                                                        }
                                                        if (settingArray == null) break block29;
                                                        if (n4 != 0) break block30;
                                                    }
                                                    return;
                                                }
                                                n4 = ElytraFly.elytraFly.isToggled();
                                            }
                                            if (settingArray == null) break block31;
                                            if (n4 == 0) break block32;
                                            n4 = ((Mode25)((Object)ElytraFly.elytraFly.enumSetting_1.getValue())).equals((Object)Mode25.PACKET);
                                            if (settingArray == null) break block33;
                                            if (n4 == 0) break block34;
                                            n4 = ElytraFly.elytraFly.intValue_5;
                                            if (settingArray == null) break block33;
                                            if (n4 > 0) break block35;
                                        }
                                        n4 = ElytraFly.elytraFly.boolValue_1;
                                    }
                                    if (settingArray == null) break block31;
                                    if (n4 == 0) break block32;
                                }
                                return;
                            }
                            Minecraft class_3102 = Globals.Minecraft;
                            EquipmentSlot class_13042 = EquipmentSlot.CHEST;
                            LocalPlayer class_7462 = class_3102.player;
                            ItemStack class_17992 = ((LivingEntity)class_7462).method_6118(class_13042);
                            n4 = class_17992.method_7960() ? 1 : 0;
                        }
                        if (settingArray != null) {
                            if (n4 != 0) {
                                return;
                            }
                            n4 = InventoryUtils.findItem(ItemUtils::isGlideable, (3 & 5) != 0, (3 ^ 3) != 0);
                        }
                        n3 = n4;
                        n2 = ((EntityUtil4)object).boolValue;
                        if (settingArray != null) {
                            if (n2 == 0) {
                                return;
                            }
                            ((EntityUtil4)object).longValue = System.currentTimeMillis();
                            n2 = n3;
                        }
                        long cfr_ignored_0 = 0x5C225DC864A1F589L ^ l;
                        n = 36;
                        if (settingArray == null) break block36;
                        if (n2 < n) break block37;
                        n2 = n3;
                        long cfr_ignored_1 = 0x3858843CE0917C6EL ^ l;
                        n = 44;
                    }
                    if (settingArray == null) break block38;
                    if (n2 > n) break block37;
                    long cfr_ignored_2 = 0x187BDF605FA80ED9L ^ l;
                    n2 = 6;
                    long cfr_ignored_3 = 0x5C225DC864A1F589L ^ l;
                    n = n3 - 36;
                }
                InventoryUtils.swapSlots(n2, n);
                Object object6 = object;
                ((EntityUtil4)object).intValue = n3;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                Minecraft SaveAllCommand = Globals.Minecraft;
                ServerboundPlayerCommandPacket class_28482 = new ServerboundPlayerCommandPacket((Entity)SaveAllCommand.player, ServerboundPlayerCommandPacket.class_2849.START_FALL_FLYING);
                ClientPacketListener TrapezoidHeight = ChatTypeDecoration.connection;
                ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28482);
                if (settingArray == null) break block39;
                if (((EntityUtil4)object6).InteractionHand == null) break block37;
                Minecraft class_3105 = Globals.Minecraft;
                LocalPlayer class_7464 = class_3105.player;
                ServerboundUseItemPacket class_28862 = new ServerboundUseItemPacket(((EntityUtil4)object).InteractionHand, 2 & 5, LinkedListUtil.CONST_2329.getPlayerYaw(), LinkedListUtil.CONST_2329.getPlayerPitch());
                ClientPacketListener VeryBiasedToBottomHeight = class_7464.connection;
                ((ClientCommonPacketListenerImpl)VeryBiasedToBottomHeight).method_52787((Packet)class_28862);
                object6 = object;
            }
            ((EntityUtil4)object6).InteractionHand = null;
        }
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send object) {
        block5: {
            Packet<?> class_25962;
            Object object2;
            block6: {
                Packet<?> class_25963;
                Object object3;
                Setting[] settingArray;
                block4: {
                    boolean bl;
                    block2: {
                        block3: {
                            long l = longValue_1 ^ 0x653561CC9F7BL;
                            settingArray = ElytraFly.getSettingArray_18();
                            EntityUtil4 entityUtil4 = object2;
                            object2 = object;
                            object = entityUtil4;
                            bl = (Boolean)((EntityUtil4)object).booleanSetting_5.getValue();
                            if (settingArray == null) break block2;
                            if (!bl) break block3;
                            bl = ((EventPacket)object2).getPacket() instanceof ServerboundPongPacket;
                            if (settingArray == null) break block2;
                            if (bl) {
                                ((EntityUtil4)object).boolValue_2 = 3 & 5;
                            }
                        }
                        object3 = object;
                        if (settingArray == null) break block4;
                        bl = (Boolean)((EntityUtil4)object3).booleanSetting_2.getValue();
                    }
                    if (!bl) break block5;
                    object3 = object;
                }
                if (((EntityUtil4)object3).InteractionHand != null) break block5;
                class_25962 = class_25963 = ((EventPacket)object2).getPacket();
                if (settingArray == null) break block6;
                if (!(class_25962 instanceof ServerboundUseItemPacket)) break block5;
                class_25962 = class_25963;
            }
            object2 = (ServerboundUseItemPacket)class_25962;
            Minecraft class_3102 = Globals.Minecraft;
            InteractionHand class_12682 = object2.method_12551();
            LocalPlayer class_7462 = class_3102.player;
            Item class_17922 = net.minecraft.world.item.Items.FIREWORK_ROCKET;
            ItemStack class_17992 = ((LivingEntity)class_7462).method_5998(class_12682);
            if (class_17992.method_31574(class_17922)) {
                ((EntityUtil4)object).InteractionHand = object2.method_12551();
            }
        }
    }

    @Subscribe(stage=Stage.POST, priority=-100)
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block2: {
            int n;
            block3: {
                Setting[] settingArray;
                block1: {
                    long l = longValue_1 ^ 0x12F9C136AFBDL;
                    settingArray = ElytraFly.getSettingArray_18();
                    Packet<?> class_25962 = class_25963;
                    Packet<?> class_25963 = eventPacket$Receive.getPacket();
                    n = class_25963 instanceof ClientboundSetEntityMotionPacket;
                    if (settingArray == null) break block1;
                    if (n == 0) break block2;
                    n = ((ClientboundSetEntityMotionPacket)class_25963).method_11818();
                }
                if (settingArray == null) break block3;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                if (n != ((Entity)class_7462).method_5628()) break block2;
                n = eventPacket$Receive.isCancelled() ? 1 : 0;
            }
            if (n == 0) {
                class_25962.doubleValue = 1.0;
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(stage=Stage.ALL)
    private void setEventPayload5(EventPayload5 var1_1) {
        block17: {
            block13: {
                block16: {
                    block14: {
                        block15: {
                            block12: {
                                var2_2 = EntityUtil4.longValue_1 ^ 139199902142520L;
                                var4_3 = ElytraFly.getSettingArray_18();
                                v0 = this;
                                this = var1_1;
                                var1_1 = v0;
                                v1 = ((Boolean)var1_1.booleanSetting_2.getValue()).booleanValue();
                                if (var4_3 != null) {
                                    if (v1 == 0) {
                                        return;
                                    }
                                    v1 = ElytraFly.elytraFly.isToggled();
                                }
                                if (var4_3 == null) break block12;
                                if (v1 == 0) break block13;
                                v1 = (int)((Mode25)ElytraFly.elytraFly.enumSetting_1.getValue()).equals((Object)Mode25.PACKET);
                            }
                            if (var4_3 == null) break block14;
                            if (v1 == 0) break block15;
                            v1 = ElytraFly.elytraFly.intValue_5;
                            if (var4_3 == null) break block14;
                            if (v1 > 0) break block16;
                        }
                        v1 = ElytraFly.elytraFly.boolValue_1;
                    }
                    if (v1 == 0) break block13;
                }
                return;
            }
            v2 = var1_1.boolValue_3;
            if (var4_3 == null) break block17;
            if (v2 == 0) ** GOTO lbl-1000
            v2 = this.getStage().equals((Object)Stage.ON);
            if (var4_3 == null) break block17;
            if (v2 != 0) {
                v2 = var1_1.boolValue;
                if (var4_3 != null) {
                    ** if (v2 == 0) goto lbl-1000
lbl-1000:
                    // 1 sources

                    {
                        v2 = 3 >> 1;
                        ** GOTO lbl45
                    }
                } else {
                    ** GOTO lbl41
                }
            }
            ** GOTO lbl-1000
lbl41:
            // 2 sources

            break block17;
lbl-1000:
            // 3 sources

            {
                v2 = 0;
            }
        }
        this.setBool_13((boolean)v2);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventUpdate_2(EventUpdate var1_2) {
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

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventPacketReceive_2(EventPacket$Receive var1_2) {
        block41: {
            block40: {
                block35: {
                    block36: {
                        block34: {
                            block37: {
                                block33: {
                                    block38: {
                                        block39: {
                                            var2_3 = EntityUtil4.longValue_1 ^ 15202984402104L;
                                            var4_4 = ElytraFly.getSettingArray_18();
                                            var5_5 = this;
                                            v0 = ((Boolean)var5_5.booleanSetting_2.getValue()).booleanValue();
                                            if (var4_4 == null) break block38;
                                            if (v0 == 0) break block39;
                                            var6_6 = var1_2.getPacket();
                                            v0 = var6_6 instanceof ClientboundSoundPacket;
                                            if (var4_4 == null) break block38;
                                            if (v0 == 0) break block39;
                                            this = (ClientboundSoundPacket)var6_6;
                                            8506454228653607527L ^ var2_3;
                                            v0 = (int)((SoundEvent)this.method_11894().value()).location().method_12832().startsWith("item.armor.equip");
                                            if (var4_4 == null) break block38;
                                            if (v0 != 0) {
                                                var1_2.setCancelled((boolean)(2 ^ 3));
                                            }
                                        }
                                        var7_7 = Globals.Minecraft;
                                        var10_8 = var7_7.player;
                                        v0 = ((LivingEntity)var10_8).method_6128();
                                    }
                                    if (var4_4 != null) {
                                        if (v0 == 0) {
                                            v0 = ((Boolean)var5_5.booleanSetting_1.getValue()).booleanValue();
                                            if (var4_4 != null) {
                                                if (v0 == 0) {
                                                    v1 = var5_5;
                                                    v1.boolValue_4 = 3 & 4;
                                                    v1.intValue_1 = -1;
                                                    return;
                                                } else {
                                                    ** GOTO lbl-1000
                                                }
                                            }
                                        } else lbl-1000:
                                        // 3 sources

                                        {
                                            v0 = ((Boolean)var5_5.booleanSetting_5.getValue()).booleanValue();
                                        }
                                    }
                                    if (var4_4 == null) break block36;
                                    if (v0 == 0) break block34;
                                    v2 = var1_2.getPacket();
                                    if (var4_4 == null) ** GOTO lbl63
                                    if (!(v2 instanceof ClientboundPlayerPositionPacket)) break block33;
                                    v3 = var5_5;
                                    var5_5.boolValue_5 = 3 >> 1;
                                    while (true) {
                                        if (v3.queue.isEmpty()) break block34;
                                        PingSpoof.setclass_2596(var5_5.queue.poll());
                                        v4 /* !! */  = var5_5;
                                        if (var4_4 == null) break block35;
                                        continue;
                                        break;
                                    }
                                }
                                v2 = var1_2.getPacket();
lbl63:
                                // 2 sources

                                var6_6 = v2;
                                v0 = v2 instanceof ClientboundPingPacket;
                                if (var4_4 == null) break block36;
                                if (v0 == 0) break block34;
                                this = (ClientboundPingPacket)var6_6;
                                v0 = var5_5.intValue_1;
                                if (var4_4 == null) break block36;
                                if (v0 == -1) break block34;
                                v0 = (int)var5_5.boolValue_4;
                                if (var4_4 == null) break block36;
                                if (v0 == 0) break block34;
                                v5 = var5_5;
                                var1_2.setCancelled((boolean)(3 & 5));
                                v5.queue.add((Packet<?>)this);
                                v6 = v5.queue;
                                if (var4_4 == null) break block37;
                                if (v6.size() <= 3) ** GOTO lbl-1000
                                v6 = var5_5.queue.poll();
                            }
                            try lbl-1000:
                            // 2 sources

                            {
                                return;
                            }
                            catch (Throwable var0_1) {
                                6484166533524755005L ^ var2_3;
                                v7 = new Object[3 & 5];
                                v7[2 & 5] = var0_1;
                                var5_5.getLogger().error("Failed to handle packet", v7);
                            }
                        }
                        v0 = var1_2.getPacket() instanceof ClientboundPlayerPositionPacket;
                    }
                    if (var4_4 == null) break block40;
                    if (v0 == 0) break block41;
                    v4 /* !! */  = var5_5.booleanSetting_8.getValue();
                }
                v0 = ((Boolean)v4 /* !! */ ).booleanValue();
            }
            if (v0 != 0) {
                for (Entity v8 : WorldUtils.getEntities()) {
                    if (var4_4 != null) {
                        if (!(v8 instanceof FireworkRocketEntity)) continue;
                        v8 = var6_6;
                    }
                    var1_2 = (IMixinFireworkRocketEntity)((FireworkRocketEntity)v8);
                    var13_9 = var1_2;
                    v9 = var13_9.getAttachedEntity();
                    if (var4_4 != null) {
                        if (v9 == null) continue;
                        var16_10 = var1_2;
                        v9 = ((IMixinFireworkRocketEntity)var16_10).getAttachedEntity();
                    }
                    var19_11 = Globals.Minecraft;
                    v10 = var19_11.player;
                    if (var4_4 != null) {
                        var22_12 = v9;
                        var23_13 = v10;
                        if (!((Entity)var22_12).equals((Object)var23_13)) continue;
                        v11 = var6_6;
                        v10 = v11;
                        v9 = v11;
                    }
                    var27_15 = Entity.class_5529.DISCARDED;
                    var26_14 = v10;
                    ((Entity)var26_14).method_31745(var27_15);
                    var30_16 = v9;
                    ((Entity)var30_16).method_36209();
                    if (var4_4 != null) continue;
                }
            }
        }
    }

    @Override
    public void onEnable() {
        long l = longValue_1 ^ 0x777449288F00L;
        EntityUtil4 entityUtil4 = this;
        EntityUtil4 entityUtil42 = this;
        EntityUtil4 entityUtil43 = this;
        entityUtil43.intValue_1 = -1;
        entityUtil43.doubleValue = 1.0;
        entityUtil42.Vec3 = null;
        entityUtil42.intValue_2 = 3 ^ 3;
        entityUtil4.intValue = -1;
        entityUtil4.intValue_3 = 5 >> 3;
    }

    public EntityUtil4() {
        long l = longValue_1 ^ 0x11788C07267DL;
        EntityUtil4 entityUtil4 = this;
        EntityUtil4 entityUtil42 = this;
        EntityUtil4 entityUtil43 = this;
        EntityUtil4 entityUtil44 = this;
        long cfr_ignored_0 = 0x10F3B871025D9E4CL ^ l;
        long cfr_ignored_1 = 0x24AB5F85FB405E54L ^ l;
        super("ElytraTweaks", "Quality of life improvements for elytra flying", ModuleCategory.MOVEMENT);
        EntityUtil4 entityUtil45 = this;
        long cfr_ignored_2 = 0x31384E72BEE92D7L ^ l;
        this.booleanSetting_8 = new BooleanSetting("FixRocketDesync", (3 & 4) != 0);
        EntityUtil4 entityUtil46 = this;
        long cfr_ignored_3 = 0x7C96BABC53209557L ^ l;
        entityUtil45.booleanSetting_7 = new BooleanSetting("NoBounce", (2 & 5) != 0);
        EntityUtil4 entityUtil47 = this;
        long cfr_ignored_4 = 0x32140D5628B61DF9L ^ l;
        this.booleanSetting_2 = new BooleanSetting("FakeFlying", (3 & 4) != 0);
        EntityUtil4 entityUtil48 = this;
        long cfr_ignored_5 = 0x1E70F88151849CC5L ^ l;
        this.booleanSetting_4 = new BooleanSetting("Burst", (3 ^ 3) != 0);
        EntityUtil4 entityUtil49 = this;
        long cfr_ignored_6 = 0x67260B006C35B823L ^ l;
        long cfr_ignored_7 = 0x1C4A41E533C64CB5L ^ l;
        long cfr_ignored_8 = 0x53740ED4EB34AB3BL ^ l;
        this.numberSetting_3 = new NumberSetting<Integer>("Burst", 20, 2 & 5, 20);
        EntityUtil4 entityUtil410 = this;
        long cfr_ignored_9 = 0x614C0CE879351BC2L ^ l;
        long cfr_ignored_10 = 0x53740ED4EB34AB3BL ^ l;
        this.numberSetting_2 = new NumberSetting<Integer>("Delay", 5, 3 >> 2, 20);
        EntityUtil4 entityUtil411 = this;
        long cfr_ignored_11 = 0x564415DE875C6726L ^ l;
        this.booleanSetting_3 = new BooleanSetting("RocketAcceleration", (2 & 5) != 0);
        EntityUtil4 entityUtil412 = this;
        long cfr_ignored_12 = 0x1D107B2189159EB8L ^ l;
        this.numberSetting = new NumberSetting<Double>("Speed", 0.1, 0.01, 1.0).incremental(0.1);
        EntityUtil4 entityUtil413 = this;
        long cfr_ignored_13 = 0xF53B610FABA21DDL ^ l;
        this.numberSetting_1 = new NumberSetting<Double>("MaxSpeed", 5.5, 1.0, 10.0).incremental(0.1);
        EntityUtil4 entityUtil414 = this;
        long cfr_ignored_14 = 0x3889F1D0CB330E06L ^ l;
        long cfr_ignored_15 = 0x35273A0F12BE323BL ^ l;
        this.booleanSetting_5 = new BooleanSetting("GrimRocket", "Extend the lifespan of firework rockets on 2b2t", (2 ^ 3) != 0);
        EntityUtil4 entityUtil415 = this;
        long cfr_ignored_16 = 0x329DB29E7941E8ABL ^ l;
        long cfr_ignored_17 = 0x53A6F4B2A1B5282FL ^ l;
        this.booleanSetting_1 = new BooleanSetting("GrimDisabler", "Bypass grim movement checks when an elytra and fireworks are in your inventory", (2 & 5) != 0);
        EntityUtil4 entityUtil416 = this;
        long cfr_ignored_18 = 0x3FCC930F7904FEDAL ^ l;
        this.booleanSetting = new BooleanSetting("OnGround", 5 >> 3).setHidden((3 & 5) != 0);
        EntityUtil4 entityUtil417 = this;
        long cfr_ignored_19 = 0x7F1AF5DD19EBB8D5L ^ l;
        this.booleanSetting_6 = new BooleanSetting("Inventory", (4 ^ 5) != 0);
        EntityUtil4 entityUtil418 = this;
        this.timer = new Timer();
        EntityUtil4 entityUtil419 = this;
        this.timer_1 = new Timer();
        EntityUtil4 entityUtil420 = this;
        this.hashSet = new HashSet();
        EntityUtil4 entityUtil421 = this;
        this.queue = new ArrayDeque();
        entityUtil44.boolValue_4 = 2 & 5;
        entityUtil44.intValue_1 = -1;
        this.boolValue_2 = 3 ^ 3;
        this.boolValue_5 = 3 ^ 3;
        entityUtil43.boolValue_1 = this.boolValue_5;
        entityUtil43.doubleValue = 0.0;
        entityUtil42.Vec3 = null;
        entityUtil42.boolValue_3 = 2 & 5;
        this.longValue = 0L;
        this.intValue_2 = 3 ^ 3;
        entityUtil4.intValue_3 = this.intValue_2;
        entityUtil4.intValue = -1;
        this.boolValue = 5 >> 3;
        this.InteractionHand = null;
        EntityUtil4.entityUtil4 = this;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[2 & 5] = this.booleanSetting_4;
        this.booleanSetting_2.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[5 >> 3] = this.numberSetting_3;
        settingArray2[5 >> 2] = this.numberSetting_2;
        this.booleanSetting_4.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[2 & 5] = this.numberSetting;
        settingArray3[3 >> 1] = this.numberSetting_1;
        this.booleanSetting_3.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[2];
        settingArray4[3 ^ 3] = this.booleanSetting;
        settingArray4[3 & 5] = this.booleanSetting_6;
        this.booleanSetting_1.addSubSettings(settingArray4);
        long cfr_ignored_20 = 0x187B8DBF521CF9C7L ^ l;
        Setting[] settingArray5 = new Setting[6];
        settingArray5[3 >> 2] = this.booleanSetting_8;
        settingArray5[4 ^ 5] = this.booleanSetting_7;
        settingArray5[2] = this.booleanSetting_2;
        settingArray5[3] = this.booleanSetting_3;
        settingArray5[4] = this.booleanSetting_5;
        settingArray5[5] = this.booleanSetting_1;
        this.registerSettings(settingArray5);
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventPlayerUpdate_2(EventPlayerUpdate var1_2) {
        block36: {
            block43: {
                block42: {
                    block41: {
                        block39: {
                            block40: {
                                var2_3 = EntityUtil4.longValue_1 ^ 32320575248489L;
                                var5_4 = this;
                                var11_5 = var1_2;
                                var1_2 = var11_5.getPlayer();
                                var4_6 = ElytraFly.getSettingArray_18();
                                v0 = (Boolean)var5_4.booleanSetting_5.getValue();
                                if (var4_6 == null) ** GOTO lbl173
                                if (!v0) ** GOTO lbl171
                                v1 = var5_4.boolValue_2;
                                if (var4_6 != null) {
                                    if (v1 != 0) {
                                        var5_4.hashSet.clear();
                                        v2 = this = WorldUtils.getChunks().iterator();
                                        while (v2.hasNext()) {
                                            var6_7 = (LevelChunk)this.next();
                                            v2 = this;
                                            var14_8 = var6_7;
                                            var5_4.hashSet.add(((ChunkAccess)var14_8).method_12004());
                                            if (var4_6 != null) {
                                                continue;
                                            }
                                            break block36;
                                        }
                                        var5_4.boolValue_2 = 3 >> 2;
                                    }
                                    v1 = var5_4.intValue_1;
                                }
                                v3 = -1;
                                if (var4_6 == null) ** GOTO lbl59
                                if (v1 == v3) ** GOTO lbl-1000
                                var17_9 = var1_2;
                                v1 = (int)((LivingEntity)var17_9).method_6128();
                                if (var4_6 == null) break block39;
                                if (v1 != 0) break block40;
                                v1 = (int)((Boolean)var5_4.booleanSetting_1.getValue()).booleanValue();
                                if (var4_6 == null) break block39;
                                if (v1 != 0) break block40;
                                v4 = var5_4;
                                var5_4.boolValue_5 = 3 >> 1;
                                break block41;
                            }
                            v1 = (int)var5_4.timer.passed(55000.0);
                        }
                        if (var4_6 != null) {
                            ** if (v1 == 0) goto lbl-1000
lbl-1000:
                            // 1 sources

                            {
                                v4 = var5_4;
                                var5_4.boolValue_5 = 4 ^ 5;
                                ** GOTO lbl106
                            }
                        }
                        ** GOTO lbl59
lbl-1000:
                        // 2 sources

                        {
                            block37: {
                                v1 = 0;
                                v3 = 1;
lbl59:
                                // 3 sources

                                var0_1 = v1;
                                var20_10 = var1_2;
                                var6_7 = ((Entity)var20_10).method_24515();
                                var23_11 = var20_10;
                                var7_12 = ((Entity)var23_11).method_18798();
                                var8_13 = new BlockPos((int)((double)var6_7.method_10263() + var7_12.x * 5.0), var6_7.method_10264(), (int)((double)var6_7.method_10260() + var7_12.z * 5.0));
                                block1: for (ChunkPos var10_17 : var5_4.hashSet) {
                                    v5 = var8_13.method_10263();
                                    do {
                                        var26_18 = var10_17;
                                        v6 = var26_18.method_8326();
                                        if (var4_6 != null) {
                                            if (v5 < v6) continue block1;
                                            v5 = var8_13.method_10263();
                                            var29_19 = var10_17;
                                            v6 = var29_19.method_8327();
                                        }
                                        if (var4_6 != null) {
                                            if (v5 > v6) continue block1;
                                            v5 = var8_13.method_10260();
                                            var32_15 = var10_17;
                                            v6 = var32_15.method_8328();
                                        }
                                        if (var4_6 != null) {
                                            if (v5 < v6) continue block1;
                                            v5 = var8_13.method_10260();
                                            var35_16 = var10_17;
                                            v6 = var35_16.method_8329();
                                        }
                                        if (v5 > v6) continue block1;
                                        2 ^ 3;
                                        v7 = var0_1;
                                    } while (var4_6 == null);
                                    break block37;
                                }
                                v7 = var0_1;
                            }
                            if (v7 == 0) {
                                v8 = var5_4;
                                var5_4.boolValue_5 = 3 & 5;
                                while (!v8.queue.isEmpty()) {
                                    PingSpoof.setclass_2596(var5_4.queue.poll());
                                    v4 = var5_4;
                                    if (var4_6 != null) {
                                        continue;
                                    }
                                    break;
                                }
                            } else {
                                v4 = var5_4;
                            }
                        }
                    }
                    v0 = v4.boolValue_5;
                    if (var4_6 != null) {
                        if (v0) {
                            var5_4.boolValue_4 = 3 & 4;
                            var5_4.intValue_1 = -1;
                            var5_4.doVoid_853();
                            var5_4.boolValue_5 = 5 >> 3;
                            return;
                        }
                        var38_20 = var1_2;
                        v0 = ((LivingEntity)var38_20).method_6128();
                    }
                    if (var4_6 == null) break block42;
                    if (v0) break block43;
                    v0 = (Boolean)var5_4.booleanSetting_1.getValue();
                }
                if (var4_6 == null) ** GOTO lbl173
                if (!v0) ** GOTO lbl171
            }
            v2 = WorldUtils.getEntities().iterator();
        }
        this = v2;
        block4: while (true) {
            block50: {
                block48: {
                    block49: {
                        block47: {
                            block46: {
                                block38: {
                                    v9 = this;
                                    block5: while (true) {
                                        v10 = v9.hasNext();
                                        while (v10) {
                                            block45: {
                                                block44: {
                                                    v11 = (Entity)this.next();
                                                    if (var4_6 != null) {
                                                        v0 = v11 instanceof FireworkRocketEntity;
                                                        if (var4_6 == null) break block38;
                                                        if (!v0) continue block4;
                                                        v11 = var6_7;
                                                    }
                                                    if ((var41_21 = (var8_13 = (IMixinFireworkRocketEntity)(var7_12 = (FireworkRocketEntity)v11))).getAttachedEntity() != null) ** break;
                                                    continue block4;
                                                    var44_22 = var8_13;
                                                    var48_24 = var1_2;
                                                    var47_23 = var44_22.getAttachedEntity();
                                                    v10 = ((Entity)var47_23).equals((Object)var48_24);
                                                    if (var4_6 == null) continue;
                                                    if (var4_6 == null) break block44;
                                                    if (!v10) {
                                                        v9 = this;
                                                        continue block5;
                                                    }
                                                    v12 = var5_4;
                                                    if (var4_6 == null) break block45;
                                                    v13 = v12.intValue_1;
                                                }
                                                if (v13 != -1) {
                                                    return;
                                                }
                                                v12 = var5_4;
                                                var51_25 = var7_12;
                                                var5_4.intValue_1 = ((Entity)var51_25).method_5628();
                                            }
                                            v12.timer.reset();
                                            v9 = this;
                                            continue block5;
                                        }
                                        break;
                                    }
lbl171:
                                    // 3 sources

                                    var54_26 = var1_2;
                                    v0 = ((LivingEntity)var54_26).method_6128();
                                }
                                if (var4_6 == null) break block46;
                                if (!v0) break block47;
                                v0 = (Boolean)var5_4.booleanSetting_7.getValue();
                            }
                            if (!v0) break block47;
                            var86_27 = Globals.Minecraft;
                            v14 = var86_27.level;
                            if (var4_6 == null) break block48;
                            if (v14 != null) break block49;
                        }
                        return;
                    }
                    var89_28 = Globals.Minecraft;
                    v14 = var89_28.level;
                }
                var57_29 = var1_2;
                var60_30 = var1_2;
                var92_32 = v14;
                var93_31 = new ClipContext(((Entity)var57_29).method_73189(), ((Entity)var60_30).method_73189().method_1031(0.0, -0.05, 0.0), ClipContext.class_3960.COLLIDER, ClipContext.class_242.NONE, (Entity)var1_2);
                if (((BlockGetter)var92_32).method_17742(var93_31).method_17783() != HitResult.class_240.BLOCK) break block50;
                var68_33 = 0.0;
                var66_34 = 0.0;
                var64_35 = 0.0;
                var63_36 = var1_2;
                ((Entity)var63_36).method_18800(var64_35, var66_34, var68_33);
                var72_37 = var63_36;
                ((LivingEntity)var72_37).method_66281();
                var75_38 = var63_36;
                var78_39 = Globals.Minecraft;
                var81_40 = var78_39.player;
                var85_41 = new ServerboundMovePlayerPacket.class_5911((boolean)(4 ^ 5), ((Entity)var81_40).horizontalCollision);
                var84_42 = ((LocalPlayer)var75_38).connection;
                ((ClientCommonPacketListenerImpl)var84_42).method_52787((Packet)var85_41);
            }
            return;
        }
    }

    private void doVoid_853() {
        long l = longValue_1 ^ 0x1FA5C88CF998L;
        EntityUtil4 entityUtil4 = iterator;
        Iterator<Entity> iterator = WorldUtils.getEntities().iterator();
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        block2: while (true) {
            Iterator<Entity> iterator2 = iterator;
            while (iterator2.hasNext()) {
                IMixinFireworkRocketEntity iMixinFireworkRocketEntity;
                Entity class_12972;
                Entity class_12973 = (Entity)iterator.next();
                if (settingArray != null) {
                    if (!(class_12973 instanceof FireworkRocketEntity)) continue block2;
                    class_12973 = class_12972;
                }
                IMixinFireworkRocketEntity iMixinFireworkRocketEntity2 = iMixinFireworkRocketEntity = (IMixinFireworkRocketEntity)((FireworkRocketEntity)class_12973);
                LivingEntity class_13092 = iMixinFireworkRocketEntity2.getAttachedEntity();
                if (settingArray != null) {
                    if (class_13092 == null) continue block2;
                    IMixinFireworkRocketEntity iMixinFireworkRocketEntity3 = iMixinFireworkRocketEntity;
                    class_13092 = iMixinFireworkRocketEntity3.getAttachedEntity();
                }
                Minecraft class_3102 = Globals.Minecraft;
                LivingEntity class_13093 = class_13092;
                LocalPlayer class_7462 = class_3102.player;
                if (!((Entity)class_13093).equals((Object)class_7462)) {
                    iterator2 = iterator;
                    continue;
                }
                try {
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    Entity class_12974 = class_12972;
                    Entity.class_5529 class_55292 = Entity.class_5529.DISCARDED;
                    int n = class_12974.method_5628();
                    ClientLevel NarrationElementOutput = MonsterRoomFeature.level;
                    NarrationElementOutput.method_2945(n, class_55292);
                    continue block2;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    int cfr_ignored_0 = 5 >> 2;
                    boolean cfr_ignored_1 = entityUtil4.boolValue_1;
                    entityUtil4.boolValue_1 = entityUtil4.boolValue_1;
                    if (settingArray == null) break block2;
                    continue block2;
                }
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
                        EntityUtil4.longValue_1 = VectorUtil.calcUtil3_2(-8429057287390093033L, -1480690919454817355L, MethodHandles.lookup().lookupClass()).calcLong_10(199658935741582L);
                        EntityUtil4.listOfObject = new Object[268];
                        EntityUtil4.listOfString_2 = new String[268];
                        EntityUtil4.doVoid_854();
                        EntityUtil4.map = new HashMap<K, V>(13);
                        var11 = EntityUtil4.longValue_1 ^ 95660907911164L;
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
                        var20_3 = new String[19];
                        var18_4 = 0;
                        var17_5 = "\u009e\u0018w\u00a5\u00aa\u00ba!\u0090\u00e2{$q\u0098\u00017MH\u00e6\u00d2'\u0014;\u00af\u00a0W\u00fc\u00d1\u00a4\u009e'\u0002\u00a3\u0010\u0007\u00bb%\u0013\u0084\u00920X\\\u00a4\u00f1\u001a\u00b3&TV0\u0015Z\u0005\u00be\u0099\u00df\u00f7=\u00ba|A5#\u00aab/\u00d8\u0088\t\u001d\u00c7\u00f6;]\u00fcQE%\u000eK\u0083O\u00ff\u0019\u00cb\u00c7\u0099\u00fe\u0012\u00b8\u00c2\u00b4\u0007%\u00d8\u00a7\u00d0\u00d7\u0018\u00f2N\u00ff\u00ecB\u00eb{\u00cea \u00b9\u00d4*\u0082\u00fa\u00bd4\u00ee\u00ed\u00aa\u00fb\u00bb\u00c3\u00a9 \"\u001d\u00a6\u0080\u0085\u0005\u00da\u00a1\u00dd\u00d77\u00e1\u00c5w\u00ad%\u00bb\u00bd\u00a2\u00d5\t\u001d^\u00ea\u00fccX\u0099\u00eaT\u0002\u0093 \u0083\u00ae\u0010\u00db\u00fb\u00dd\u008b\u00d3f\u00a1EE%9\u0090\u00c2\u0081W\u00c5J\u0091\u00cc\u001d\b\u00ce'\u00b8\u0080o\u000fm\u00b1\u0018/=\u00fe\u00d4\u00d9\u00a8SwTsF\u00f6\u0092\u00f5\u00d4\u0084\u00b4k\u0014\u0002R\u00a9(\u0090\u0010^\u0006N\u00fd+\"\u00a2\u00d8'\u00f6\u009b\u00eaK1\u0088\n(\u0015\u00da\u0098\u00e0\u0096\u00bd8\u00dc\u0085\u00b6\u00b1\u00dcrY2\u00c3\u00c8u\u001f\u0001\u00ce\u001cf\u0096\u00a4C|?\u00e5\u0018\u00ed)\u001b\u00cb\u00ff\u00a5%5\u001bYP\u00db\u00d1k\u001bm\u0014\u00ca4\u0019WJ\u00da'\u00ab2\u0006\u001b\u00c7S2Lyk[\u00dcj\u00ea\u00f99\u0094\u00fd\u009c\u00d4\u000e\u00f6p{o\u00ea\u00e4\u00a2\u0096\u00db\u00ea\u00ee+q\u00eb\u00c0\u0080\u0001$\u00e5F\u008d\u00db\u00cc\u00cd\u0088:\u00bc~\u009a\u00d6\u0090\u0090\u0086\u0085\u00eb\u00d1]\u00ce\u00b6\u00a2\u009a\u00c2k\u0083}G(\u00ca\u00b7z\u00fa#NH\u00f4\u00cb\u00e6\u00d4\u00cab\u00cc3F+\bJU\u0004w\u00d7\u000fv\u00f2\u00e1\u00a9t\u00a1\u00d1\u009a\u00ad\u0000\u00f3-\u00abPd/ \u00ed\u0080=Sm\\\u00ce\u00cb\u00de\u0083I\u0005\u00fa\u00cf\u00b2\u0085\u0093\u00f3\u0017@/\u00c1\u008d!\u0010\u001d\u0002\u00d6\u0095<\u00da\u00e2 \u00f4\u0006\u0091\n`\u00e6\u00fe\u00b2Z\u00bf\u00a0\u00af\u0019_\u00071\u00c7\u00bb\u00f5{x]\u0093E\u0094\u00dc\u008f\u007f\u00d0\u0099\u008c\u000exBC\u009a\u00e4u\b\t\u00bdx\u00fe7J(\u00c4\u00dax\u00af\u00c1+\u00eaaa\u0085\u0099\u00e2Z\u00bdP\u0093*\u00c4\u00be\u0083\u00ab=\u00db\u00d7\u00c4e\u008f\u00bd;\u00da:\u00ba\u009e-\u00c4;\u00ec\u00f4\u001b\u00d6c[\u0081bE\u00ba\nG\u00b1\u0096\u00ad\u009f?{u\u00d2\u00cb\r\u00c7\u0084SV\u00b0\u00aa\u0015t\u009c\u001eV\u00baVF]\u00d9Hb-\u0087#p2\u0011\u001bJ\u00b1U?\u00d8\u00cf\u00cf\u00e1\u00e0}$\u00fa\u00dcE{\u0007\u00d3\u00bc\u00c0lV\u0014\u00f5\u0093 \u0090P\u0084\u00da\u0019\u00eb\u0007\u0098\u00c4a\u0013\u0097u\u00e4\n\u00f2:\u0005\u0019\u00a9\u00f3\u00e0\u00b6\t\u0018\u00e6\u001f\u0095\u00c9\u00d7\u00bc\u00ebP\u0004o\u001b\u0082G\"mE\u001b\u008a\u00c2Y\u009d\u00f8Dr\u00fbh\u0085A\u00a5\u00dd\u00fc\u001c\u00acK\u0015J\u00a8\u0005\u0090\u00ef\u00d4%\u00c8:k\u001c2\u00a1\u00f0\u009f\u00d0\u00a1\u008e3@\u00ce[\u00aa\u00c2\u0087#\u00fc\r\u009c1\u00a1\u00d7\u00cd\u00ce\u00c4]{\u00db\u00a9?\u00a9\u00f7\u0012\u0089\u00fe2\u0016\u0097\fl\u00db\u001e\u00ff \u00ff?\u00fe\u001d\u00b1\u000e<\u00c9\u0090\u008e[(=\u00e2\f\u000b\u00a1[Du^\u0001`G%\u00a7\u00f1\u001fz\u00e3~\u00f6";
                        var19_6 = "\u009e\u0018w\u00a5\u00aa\u00ba!\u0090\u00e2{$q\u0098\u00017MH\u00e6\u00d2'\u0014;\u00af\u00a0W\u00fc\u00d1\u00a4\u009e'\u0002\u00a3\u0010\u0007\u00bb%\u0013\u0084\u00920X\\\u00a4\u00f1\u001a\u00b3&TV0\u0015Z\u0005\u00be\u0099\u00df\u00f7=\u00ba|A5#\u00aab/\u00d8\u0088\t\u001d\u00c7\u00f6;]\u00fcQE%\u000eK\u0083O\u00ff\u0019\u00cb\u00c7\u0099\u00fe\u0012\u00b8\u00c2\u00b4\u0007%\u00d8\u00a7\u00d0\u00d7\u0018\u00f2N\u00ff\u00ecB\u00eb{\u00cea \u00b9\u00d4*\u0082\u00fa\u00bd4\u00ee\u00ed\u00aa\u00fb\u00bb\u00c3\u00a9 \"\u001d\u00a6\u0080\u0085\u0005\u00da\u00a1\u00dd\u00d77\u00e1\u00c5w\u00ad%\u00bb\u00bd\u00a2\u00d5\t\u001d^\u00ea\u00fccX\u0099\u00eaT\u0002\u0093 \u0083\u00ae\u0010\u00db\u00fb\u00dd\u008b\u00d3f\u00a1EE%9\u0090\u00c2\u0081W\u00c5J\u0091\u00cc\u001d\b\u00ce'\u00b8\u0080o\u000fm\u00b1\u0018/=\u00fe\u00d4\u00d9\u00a8SwTsF\u00f6\u0092\u00f5\u00d4\u0084\u00b4k\u0014\u0002R\u00a9(\u0090\u0010^\u0006N\u00fd+\"\u00a2\u00d8'\u00f6\u009b\u00eaK1\u0088\n(\u0015\u00da\u0098\u00e0\u0096\u00bd8\u00dc\u0085\u00b6\u00b1\u00dcrY2\u00c3\u00c8u\u001f\u0001\u00ce\u001cf\u0096\u00a4C|?\u00e5\u0018\u00ed)\u001b\u00cb\u00ff\u00a5%5\u001bYP\u00db\u00d1k\u001bm\u0014\u00ca4\u0019WJ\u00da'\u00ab2\u0006\u001b\u00c7S2Lyk[\u00dcj\u00ea\u00f99\u0094\u00fd\u009c\u00d4\u000e\u00f6p{o\u00ea\u00e4\u00a2\u0096\u00db\u00ea\u00ee+q\u00eb\u00c0\u0080\u0001$\u00e5F\u008d\u00db\u00cc\u00cd\u0088:\u00bc~\u009a\u00d6\u0090\u0090\u0086\u0085\u00eb\u00d1]\u00ce\u00b6\u00a2\u009a\u00c2k\u0083}G(\u00ca\u00b7z\u00fa#NH\u00f4\u00cb\u00e6\u00d4\u00cab\u00cc3F+\bJU\u0004w\u00d7\u000fv\u00f2\u00e1\u00a9t\u00a1\u00d1\u009a\u00ad\u0000\u00f3-\u00abPd/ \u00ed\u0080=Sm\\\u00ce\u00cb\u00de\u0083I\u0005\u00fa\u00cf\u00b2\u0085\u0093\u00f3\u0017@/\u00c1\u008d!\u0010\u001d\u0002\u00d6\u0095<\u00da\u00e2 \u00f4\u0006\u0091\n`\u00e6\u00fe\u00b2Z\u00bf\u00a0\u00af\u0019_\u00071\u00c7\u00bb\u00f5{x]\u0093E\u0094\u00dc\u008f\u007f\u00d0\u0099\u008c\u000exBC\u009a\u00e4u\b\t\u00bdx\u00fe7J(\u00c4\u00dax\u00af\u00c1+\u00eaaa\u0085\u0099\u00e2Z\u00bdP\u0093*\u00c4\u00be\u0083\u00ab=\u00db\u00d7\u00c4e\u008f\u00bd;\u00da:\u00ba\u009e-\u00c4;\u00ec\u00f4\u001b\u00d6c[\u0081bE\u00ba\nG\u00b1\u0096\u00ad\u009f?{u\u00d2\u00cb\r\u00c7\u0084SV\u00b0\u00aa\u0015t\u009c\u001eV\u00baVF]\u00d9Hb-\u0087#p2\u0011\u001bJ\u00b1U?\u00d8\u00cf\u00cf\u00e1\u00e0}$\u00fa\u00dcE{\u0007\u00d3\u00bc\u00c0lV\u0014\u00f5\u0093 \u0090P\u0084\u00da\u0019\u00eb\u0007\u0098\u00c4a\u0013\u0097u\u00e4\n\u00f2:\u0005\u0019\u00a9\u00f3\u00e0\u00b6\t\u0018\u00e6\u001f\u0095\u00c9\u00d7\u00bc\u00ebP\u0004o\u001b\u0082G\"mE\u001b\u008a\u00c2Y\u009d\u00f8Dr\u00fbh\u0085A\u00a5\u00dd\u00fc\u001c\u00acK\u0015J\u00a8\u0005\u0090\u00ef\u00d4%\u00c8:k\u001c2\u00a1\u00f0\u009f\u00d0\u00a1\u008e3@\u00ce[\u00aa\u00c2\u0087#\u00fc\r\u009c1\u00a1\u00d7\u00cd\u00ce\u00c4]{\u00db\u00a9?\u00a9\u00f7\u0012\u0089\u00fe2\u0016\u0097\fl\u00db\u001e\u00ff \u00ff?\u00fe\u001d\u00b1\u000e<\u00c9\u0090\u008e[(=\u00e2\f\u000b\u00a1[Du^\u0001`G%\u00a7\u00f1\u001fz\u00e3~\u00f6".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = EntityUtil4.calcString_829(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u008ct\u00fe\u00a8\u00e3\u00c5\u007f\u00ddvi\u00e9\u00ec\u00bc\u001e\u0084\u00ec\u0010b\u008fV^\u0010\u00ccg\u00caV\u008d\u0080\u0013\u0084\u00caI#";
                            var19_6 = "\u008ct\u00fe\u00a8\u00e3\u00c5\u007f\u00ddvi\u00e9\u00ec\u00bc\u001e\u0084\u00ec\u0010b\u008fV^\u0010\u00ccg\u00caV\u008d\u0080\u0013\u0084\u00caI#".length();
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
                            var20_3[var18_4++] = EntityUtil4.calcString_829(var21_9).intern();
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
                EntityUtil4.listOfString = var20_3;
                EntityUtil4.listOfString_1 = new String[19];
                EntityUtil4.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = "!2\u00b1\b.\u00a7M\u000e\u0019}\u00e6\u00a7\u00be\u00af\u00dd\u00c6\u0019\u00db\u00b9\u0002\u00b1\u00d0\u009b\u0082\th&f%\u0014N\u009d\u00d5\u00e6]\u008b\u00dd\u0015\u00d40\u00bb\u00ef\u001d\u00e0\u00e8\t$\u00f5O=fN\u000b\u0090\u0090\u0002cg \u00b9^.i$";
                var5_15 = "!2\u00b1\b.\u00a7M\u000e\u0019}\u00e6\u00a7\u00be\u00af\u00dd\u00c6\u0019\u00db\u00b9\u0002\u00b1\u00d0\u009b\u0082\th&f%\u0014N\u009d\u00d5\u00e6]\u008b\u00dd\u0015\u00d40\u00bb\u00ef\u001d\u00e0\u00e8\t$\u00f5O=fN\u000b\u0090\u0090\u0002cg \u00b9^.i$".length();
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
                    var4_14 = "Q86C\u00ccS\u00b8\u00f6\u00f6wmr\\\u00b4+t";
                    var5_15 = "Q86C\u00ccS\u00b8\u00f6\u00f6wmr\\\u00b4+t".length();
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
        EntityUtil4.listOfLong = var6_12;
        EntityUtil4.listOfInteger = new Integer[10];
        EntityUtil4.listOfString[14] = "=\u00ce\u00e2\u00ce`Vx\u0086\u0096\u00c0\u00b9\u00f5\u008c9Eq";
        EntityUtil4.listOfString_2[1] = "java/lang/Integer";
        EntityUtil4.listOfString_2[2] = "java/lang/Void";
        EntityUtil4.listOfString_2[17] = "java/lang/Boolean";
        EntityUtil4.listOfString_2[19] = "java/lang/Float";
        EntityUtil4.listOfString_2[44] = "java/lang/Long";
        EntityUtil4.listOfString_2[53] = "java/lang/Double";
    }

    private static Throwable calcThrowable_33(Throwable throwable) {
        return throwable;
    }

    private static String calcString_829(byte[] byArray) {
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

    private static String calcString_830(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x31A5;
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
            EntityUtil4.listOfString_1[n2] = EntityUtil4.calcString_829(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1051(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityUtil4.calcString_830(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1193(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1040(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x718F;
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
            EntityUtil4.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1041(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = EntityUtil4.calcInt_1040(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1194(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1042(long l, long l2) {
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
            case 0 -> 35;
            case 1 -> 11;
            case 2 -> 14;
            case 3 -> 59;
            case 4 -> 47;
            case 5 -> 13;
            case 6 -> 10;
            case 7 -> 63;
            case 8 -> 32;
            case 9 -> 54;
            case 10 -> 37;
            case 11 -> 23;
            case 12 -> 15;
            case 13 -> 26;
            case 14 -> 36;
            case 15 -> 4;
            case 16 -> 57;
            case 17 -> 12;
            case 18 -> 58;
            case 19 -> 44;
            case 20 -> 1;
            case 21 -> 20;
            case 22 -> 52;
            case 23 -> 29;
            case 24 -> 43;
            case 25 -> 18;
            case 26 -> 55;
            case 27 -> 39;
            case 28 -> 40;
            case 29 -> 46;
            case 30 -> 30;
            case 31 -> 45;
            case 32 -> 16;
            case 33 -> 41;
            case 34 -> 49;
            case 35 -> 38;
            case 36 -> 27;
            case 37 -> 51;
            case 38 -> 8;
            case 39 -> 17;
            case 40 -> 21;
            case 41 -> 24;
            case 42 -> 7;
            case 43 -> 31;
            case 44 -> 60;
            case 45 -> 9;
            case 46 -> 62;
            case 47 -> 19;
            case 48 -> 53;
            case 49 -> 42;
            case 50 -> 5;
            case 51 -> 33;
            case 52 -> 56;
            case 53 -> 2;
            case 54 -> 61;
            case 55 -> 6;
            case 56 -> 48;
            case 57 -> 34;
            case 58 -> 50;
            case 59 -> 22;
            case 60 -> 0;
            case 61 -> 3;
            case 62 -> 28;
            default -> 25;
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
        EntityUtil4.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_854() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ">\n\u0014v\u0016\\\"\u0010\u0016*\fH2\u0013];\b@4\u0016\u0007v\u0005Y8V\u0006,\rE\"V:6\u0012L?\f\u001c*\u001d|%\u0011\u001f+";
        objectArray[1] = Integer.TYPE;
        EntityUtil4.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = Void.TYPE;
        EntityUtil4.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u0007?}3Vp\u001b%\u007foLd\u000b&4~Hl\r#n3Mh\u0018!4\u0404";
        objectArray[4] = "+GWpX\u0013 HF?\"\u00173IVp\u0014\u0013$";
        objectArray[5] = "/:FU(+3 D\t2?##\u000f\u00185,%fR\u001e.*)&FU\u00181/$D\u001a4\r%<U\u001249";
        objectArray[6] = "\u0018\u007f\u0016\u0015[n\u0004e\u0014IAz\u0014f_XEr\u0012c\u0005\u0015Hk\u001e#\u0010XJ~\u0004~\u001eIZ5\u0000b\u0003WM5>@\u0018C@u4a\u0018^Go;h\u0007^E";
        objectArray[7] = "x\u0006\u000bg0\bx\u0006\u001c;<\u0007bM\u001c%<\u0012e<H{mS";
        objectArray[8] = "1\fJR\u001941\f]\u000e\u0015;+G]\u0010\u0015.,6\rMD";
        objectArray[9] = "GUuENNGUb\u0019BA]\u001eb\u0007BTZo6_\u0015";
        objectArray[10] = "\u0003]ZWG+\u001fGX\u000b]?\u000fD\u0013\u001aZ,\t\u0001N\u001cA*\u0005AZWf;\u0018[T\u0017R";
        objectArray[11] = "\u0012\u0005;cFN\u0019\n*,'@\u0012\u0001.v";
        objectArray[12] = "q SL'Aq D\u0010+NkkD\u000e+[l\u001a\u0016Zz\u001a";
        objectArray[13] = "V2m\u0017AvV2zKMyLyzUMlK\b(\u000e\u0015-";
        objectArray[14] = "\u0019m\u0010\"\u0007k\u0019m\u0007~\u000bd\u0003&\u0007`\u000bq\u0004WR?\\";
        objectArray[15] = "\u0002\u001d,\u0018\u0016?\u0002\u001d;D\u001a0\u0018V;Z\u001a%\u001f'n\u0005C";
        objectArray[16] = "1\u0015?pH):\u001a.?$*4\u0018,p\b";
        objectArray[17] = Boolean.TYPE;
        EntityUtil4.listOfString_2[17] = "java/lang/Boolean";
        objectArray[18] = "uh\u000e\u000es\u0015ir\fRi\u0001yqGCm\t\u007ft\u001d\u000e`\u0010s4\u001aYr\u0014\u007fwGiR\u0005hl\fRR\u0014{n\f";
        objectArray[19] = Float.TYPE;
        EntityUtil4.listOfString_2[19] = "java/lang/Float";
        objectArray[20] = "MX\u001c\f)UMX\u000bP%ZW\u0013\u000bN%OPb^\u0011p";
        objectArray[21] = ".\r)\u0011S\u0010.\r>M_\u001f4F>S_\n37o\n\u0007O";
        objectArray[22] = "=likdU=l~7hZ''~)hO V,w?\u0004";
        objectArray[23] = "\u0016wr\"\u0014\f\nmp~\u000e\u0018\u001an;o\n\u0010\u001cka\"\u0007\t\u0010+to\u0005\u001c\nvz~\u0015W\u001ai|i\b\rWLXe\u001e\u0010\u0017H``\u0012\u0010)itu\u0003\u000b>dxi+\u0016\u001d`";
        objectArray[24] = "\tc~D{N\u0015y|\u0018aZ\u0005z7\teR\u0003\u007fmD`V\u0016}7\u011a";
        objectArray[25] = ",M f6\u0000\u0005t<|4\\\u001f`,\u007f\u007fM\u0018s*:\"K\u0003u&z6\u0000$d;`8@\u0010:";
        objectArray[26] = "@t\u0013B/#\\n\u0011\u001e57LmZ\u000f1?Jh\u0000B<&F(3\u000024Nj\u0007";
        objectArray[27] = "466(+\n(,4t1\u001e8/\u007fe5\u0016>*%(8\u000f2j\u0003s*\u0017>6\u0019g:\u0014\u001a\u0014\u0018";
        objectArray[28] = "{\u000f(9+Z{\u000f?e'UaD?{'@f5m \u007f\n";
        objectArray[29] = ">\u0016X}/\u000e>\u0016O!#\u0001$]O?#\u0014#,\u001ekzQ";
        objectArray[30] = "K\u0019CG\u0018SW\u0003A\u001b\u0002GG\u0000\n\n\u0006OA\u0005PG\u000bVMEA\u001f\u000fHP\u0018\n\u0007\u000fRS\u0004V\u0002DcR\u000eJ\u001d:GG\u0000A\u001d";
        objectArray[31] = "5Rz~T;)Hx\"N/9K33J'?Ni~G>3\u000eh$O\")\u000eJ?T\">ui9J=";
        objectArray[32] = "-A.\u000bH03I4D*,4T";
        objectArray[33] = "\u0001`q\u001f/\u0011\u001fhkPH\u0010\u000esf\nn\u0016";
        objectArray[34] = "3@s\u001bym/ZqGcy?Y:Vgq9\\`\u001bjh5\u001cuVh}/A{Gx69\\`\\\u007far{Y\\sq2t}Gno3@\u007fgd{7W`pel5Fm";
        objectArray[35] = "F}BFR|F}U\u001a^s\\6U\u0004^f[G\u0007[\u000f,";
        objectArray[36] = "9w\\z|\u00039wK&p\f#<K8p\u0019$M\u0019f(]sqD5b\u0019\b'\u001df(";
        objectArray[37] = "S{ \u001fJ!S{7CF.I07]F;NAe\u0003\u001e\u007f";
        objectArray[38] = "lu,(N-po.tT9`leeS*f).pY6w)8r]?f)\u0018r]?f";
        objectArray[39] = "(\u0010b53f(\u0010ui?i2[uw?|5*'(n;";
        objectArray[40] = "/\\I5%^3FKi?J#E\u0000x;B%@Z56[)\u0000Km2E4]\u0000x;B%@Z5\u0012]%@ZN'O!ZK";
        objectArray[41] = "N[;l\u00131ET*#t3P_*hO";
        objectArray[42] = "}ZC\u000euna@ARozqC\nCkrwFP\u000envbD\n\u021f";
        objectArray[43] = ">]pHt-\"Gr\u0014n92D9\u0005j14AcHo5!C9\u01b0";
        objectArray[44] = Long.TYPE;
        EntityUtil4.listOfString_2[44] = "java/lang/Long";
        objectArray[45] = "_<?Dv\u007fC&=\u0018lkS%v\tkxU`+\u000fp~Y ?DJ\u007f],=\u0018WoD:1\u0004c";
        objectArray[46] = "j\u0019xtd-v\u0003z(~9f\u000019y*`El?b,l\u0005xtS6p\u0006L?b,l\u0005x";
        objectArray[47] = "[0u#4\u001eP?dlI\u000bB%f/";
        objectArray[48] = "E&f/#QE&qs/^_mqm/KX\u001c 9z\u0000\u000f ~`=Ktq*5w";
        objectArray[49] = "Iv^a\u0011\u0010Ul\\=\u000b\u0004Eo\u0017,\u000f\fCjMa\u0002\u0015O*_*\u0002\u0011Sv\\a\u000e\nBqU*M1Ic^#\u0006\u0004Dh\\\u0002\f\u0001Sh\\";
        objectArray[50] = "}?n\"\u0004'c7tmL'y=l*E<9\u000ej&N;t?l&";
        objectArray[51] = "D9\u00123N\u001eD9\u0005oB\u0011^r\u0005qB\u0004Y\u0003T*\u0017D";
        objectArray[52] = ",\u0012T\u0012M\u00040\bVNW\u0010 \u000b\u001d_P\u0003&NVJZ\u001f7NGEO\u0014m%EYQ\u0005\u0000\u0001]_Z\u001d/\u0001QPZ";
        objectArray[53] = Double.TYPE;
        EntityUtil4.listOfString_2[53] = "java/lang/Double";
        objectArray[54] = "{\u000e8\n^l{\u000e/VRcaE/HRvf4~\u0017\u0000=";
        objectArray[55] = "\r\u001c\u0014\n=y\r\u001c\u0003V1v\u0017W\u0003H1c\u0010&R\u0010c";
        objectArray[56] = "z0@0\\Lz0WlPC`{WrPVg\n\u0007'\u0007\u0010";
        objectArray[57] = "\u0007\"!,+s\u0007\"6p'|\u001di6n'i\u001a\u0018g1\u007f>\n+4q5E[se";
        objectArray[58] = "\u001d\u0003\\f^\u0019\u0001\u0019^:D\r\u0011\u001a\u0015+C\u001e\u0017_N<E\u0000\u0001_o!A\t\u0000";
        objectArray[59] = "0A\u0011T0E.I\u000b\u001bVQ)H4Pj";
        objectArray[60] = "n2uN\u0016br(w\u0012\fvb+<\u0003\b~d.fN\rzq,<\u0388";
        objectArray[61] = "\"M\u001c!\u0002\u0011<E\u0006n}\u0011-Y\u000f";
        objectArray[62] = "s[\u001b\u001b*{s[\fG&ti\u0010\fY&ana]\rv*";
        objectArray[63] = "k-4\n1\u0005k-#V=\nqf#H=\u001fv\u0017q\u001dn_";
        objectArray[64] = "h\u000b#\nk=h\u000b4Vg2r@4Hg'u1d\u001d3m\"\r;Eu'Y\\c\u0016";
        objectArray[65] = "+\u0014n\u001b[\u007f7\u000elGAk'\r'VEc!\b}\u001bHz-HlCLd0\u0015'EEk=\u0003{\u001bl|!\b}eEk=\u0003{`Yn%\u0012l";
        objectArray[66] = "\u001b-zu\u0002\t\u001b-m)\u000e\u0006\u0001fm7\u000e\u0013\u0006\u0017?mXQ";
        objectArray[67] = "P+\u0010rtFP+\u0007.xIJ`\u00070x\\M\u0011We,\u0016\u001a-\b=j\\a}]j)";
        objectArray[68] = "\u00121-0*z\u00121:l&u\bz:r&`\u000f\u000bj'r*";
        objectArray[69] = ":>\u0002(QJ:>\u0015t]E u\u0015j]P'\u0004B6\t\u0013";
        objectArray[70] = ">t!\u007f\u0007\u000f\u0017M=e\u0005S\rY-fNB\nJ+#\u0013D\u0011L'c\u0007\u000f6]:y\tO\u0002\u0003";
        objectArray[71] = "*K\"h216Q 4(%&Rk%,- W1h!4,\u0017##!00K h-+!L)#n\t*]0*%\u0007$M !/6<";
        objectArray[72] = "\u000e7bH5\u0003\u00058s\u0007_\u0000\u00114xL";
        objectArray[73] = "QVh59bMLji#v]O!x'~[J{5*gW\ni~*cKVj5&xZQc~eZQ@zw.";
        objectArray[74] = "\u0011R$qq\u000b8k8ksW\"\u007f(h8F%l.-e@>j\"mq\u000b\u0019{?w\u007fK-%";
        objectArray[75] = "yB,j\u0013DeX.6\tPu[e'\rXs^?j\b\\f\\e6\u0004_rU9j\u020c";
        objectArray[76] = "\u0017`\u0014]GW\u001co\u0005\u0012:O\u000fh\f[";
        objectArray[77] = "Ha\u0013Mq/T{\u0011\u0011k;DxZ\u0000o3B}\u0000Mj7W\u007fZ\u03ca";
        objectArray[78] = "F`*:\u0002pZz(f\u0018dJycw\u001clL|9:\u0011u@<(b\u0015k]acd\u001cdPw?:5sL|9Y\u001fsL";
        objectArray[79] = "\u000e{Z\u001f\u0015\n\u0005tKPv\u0007\u0010r";
        objectArray[80] = "l)i-6?l)~q:0vb~o:%q\u0013+;cf";
        objectArray[81] = "\u00159joE4\t#h3_ \u0019 #\"X3\u001fea.P&\u0013%jo~\r\u0015,j$E";
        objectArray[82] = "=\u001cdn\u000f?=\u001cs2\u00030'Ws,\u0003% &\"yTf";
        objectArray[83] = "B\u000e@>[\u0001^\u0014BbA\u0015N\u0017\tsF\u0006HRK\u007fN\u0013D\u0012@>`8B\u001b";
        objectArray[84] = "\u0013\b\b%=sf(\u0003*,<\u0007&\b!(fs";
        objectArray[85] = "\u0013\u0018\u0018|\u0012P\u0013\u0018\u000f \u001e_\tS\u000f>\u001eJ\u000e\"_fN\r";
        objectArray[86] = "-u<u\\\u0006-u+)P\t7>+7P\u001c0Ozl\u0007X";
        objectArray[87] = "U\u001a{'\u0013\fI\u0000y{\t\u0018Y\u00032j\u000e\u000b_Fy\u007f\u0004\u0017NFhp\u0011\u001c\u0014-jl\u000f\r";
        objectArray[88] = "q\u0002A!81m\u0018C}\"%}\u001b\bl&-{\u001eR!#)n\u001c\bj<!p\u0004U!-%s\u0015\b\u040c";
        objectArray[89] = "B\u0014L]jeB\u0014[\u0001fjX_[\u001ff\u007f_.\tA>8";
        objectArray[90] = "|o,C\u001fF`u.\u001f\u0005Rpve\u000e\u0001Zvs?C\fCz3.\u001b\b]gne\u001a\u0002A\u007fye(\u001bV}i\u000e\u0003\u0019Zgd";
        objectArray[91] = "(\u001d\u0007\\<Mr\u0014\u0002!vB%\u0006?EjA7~\u001eZoC'@TQ<=6\u0005\u0006_f\u0003|\u000eU!4@%N\u0015N|P-Ed";
        objectArray[92] = "\"L6\u0018HafS:O/qpQ\u001c\fECqA;\u0010Iwg=~\u001fFh|\u0004x\u001cWv-=~\fF(mR6\u001cN#\u001c";
        objectArray[93] = "\n\u0004Q8\u0005\u001bOY@%\u0000uH[M3\u007f\u000fHXA5AEC\u000b?";
        objectArray[94] = "a9\\[~te-\u001bW~\u0004&=\u0007O-C6TZ\u000bqg`%XS}e`TZ_\u007fmf$^K8afT";
        objectArray[95] = "`gN_@X?eK\u0014{\u04a6ZzMG\u0005\fd0F\u0014";
        objectArray[96] = "\u0010P%={\u001b\u0019\n2:ozL\u0007%<c\u0016~Sfc4A)Sb'\u007fDLTb'a\u0004)";
        objectArray[97] = "[&<T7[\u001d6?]^?x\u0011_N$\u0004A5c\b4\u0007H";
        objectArray[98] = "\u0010Lw`~IJEr\u001d4T\bosa%P\u000etpz39\u000eTvc$\u0007D_%\u001dvD\u001d\u001fer>T\u0015\u0014\u0014";
        objectArray[99] = "\u0015Jk]pd\u0012ZdQgYCJqrr6CJw6,:WM5\\\u007f\"\u0016H`6";
        objectArray[100] = ".Qtn\u0007Oy\b~k\u0016to\u0004or\u000b\u0018\u0017T-8\u0005LfVu4\u0007L\u0017\u0006}4X\u000bm\u0014k9\u001dt";
        objectArray[101] = "\u000f\u001aPu\u001c^C\u0005\u001dumT\\\u0000\u0000b\u0001f\u000b@P?]1Z\u0015];\u0012KH\u0003P~m";
        objectArray[102] = ">E=v=}x\u00057x(@b\u0012qs?,PF5(a@>F<p`1<\u001e0r`@>F<p`1<\u001e0r`@>F<p`1<\u001e0r`@>E=v=}x\u00057x(@";
        objectArray[103] = "x*Z\b\u0001z!+\u001e\u001fgr(kD\u0006\u000b@y.\u0015]]\u0017?lF\u001f\f)ug\u0015a";
        objectArray[104] = "\u001b6M_TBD4H\u0014o\u045c!h\bK\u000f\u0016\u001e6\u000fK\r\u001e";
        objectArray[105] = "]b+e]u\u000f\u007f?peyPh%z\fuif%j\b\u0013\\f|)\u001aiNpqle";
        objectArray[106] = "\u0019\u0002<\fn\u0002\u0014D?L\u0003\r\u001d\u0003`Po?JN<\n\u0003\u0012\u000b\u001d~\\=X\u0000N\u0000Pq\u0007\u0015\u0007a\n\u007f\u0005M\u007f9JjX\u0001\u0010qZbSp";
        objectArray[107] = ":.3\u0016S!>~.\u0006\u0014S\u01a0\u0013,\u0007Kba\"'\u001eQb\u0003*<\u0015\u001d\"lb,\u001d\u0016S";
        objectArray[108] = "])\u001a~\u000f,\u001bi\u0010p\u001a\u0011\nrG\u007f\u0006F](\u0017\"j(]\"I#\u001b*\u0005.K#";
        objectArray[109] = "\u0003Z>\u000bO>\\X;@t\u04509V/LJ~CD9A\u000f";
        objectArray[110] = "*\u007fnb\\\bu}k)g\u00d1\u0010bmz\u0019\\.(f)";
        objectArray[111] = "\r\u001b$9\u0016nA\u0004i9gd^\u0001t.\u000bV\rD-yg{\b\u0004+'\u001ea_\u0013xI\u0005aACe2\u0017bQ\u0019\u0014";
        objectArray[112] = "^eCwh\u0015\u00072Wx)r\u0242\n\u0016w\"C\u0004rJul\u000e\u0007\n\u0016w\"C\u0004rJul\u000e\u0007\n";
        objectArray[113] = "8AT\u0000yI}\u0005U]j*oXH\u0005y}<\b\u001d[\u0015\u0013cXYQd\u00169Z]\u001e";
        objectArray[114] = "\u001b}l\u0018HvB\"pSTHMwo2D!Mw\u0013\u0010B+As/VR(H\u001a";
        objectArray[115] = "l-R22^9z\u0013o5c0y_46\u000f\u0002-\u001bnoXUnX6/\bk$SeQ";
        objectArray[116] = "_))z.d\u001222eCtN!*j\u0014#\u0015}~<CjJ+2k='Q0-";
        objectArray[117] = "78\u0019f\"mh:\u001c-\u0019\u0104\rf]|~361\u0004v{\"";
        objectArray[118] = "4~Q\u001bt;fcE\u000eL#7wF\u0004\u000b3^xRTr\"$jDY7]4~Q\u001bt;fcE\u000eL";
        objectArray[119] = "^\nd(*\u000f\u001a\u0006f,fd\t\u0000f'z3^Q3|)d^\nd(*\u000f\u001a\u0006f,f";
        objectArray[120] = "[%%\u0016\u001djU-9Uq?T'$\u0006&l\u0005rpj\u001f>P6,Q\u00116Lu";
        objectArray[121] = "l\u000by\n\u001d\u0006r\u000ecWy\u001bt\u0004i]\u001c\u0017t\u0013zTyC+^p\b\bAsRr\by\u0004v\u0005)T\u0005\u001as\u001ft0";
        objectArray[122] = "l\u0019)\u0013/\\6]6Hv2\u02fba&\u001d,\f*\u001b4\u000b!IUX0\u001d!C:\u0010 \u0015*2";
        objectArray[123] = "CTF*C\"]\u0002L{#uRAp~JkRGp{_q_=D\u007fAf^SEsRh?";
        objectArray[124] = "\u000fV 2\u007f/J\u000b1/zA_\u0004\"T5q\u000b\u000b &;zZ\u0018N?l|\b\u00174-zqMh";
        objectArray[125] = "ajL\n98-u\u0001\nH22p\u001c\u001d$\u0000f<LBpWf5M\u0019p&dmA\u001bpWf5M\u0019p&dmA\u001bpWf5M\u0019p&dmA\u001bpWfq\u0015J98.a\u001dAH";
        objectArray[126] = "\u0003J^\u0018\fi[G\u001e[\u0003\u0000_AS\u0000Tlm\u0015\u0016P\u0002<:\u0015M\u0001O0K\u0010\u0017\u0003K\u007f:";
        objectArray[127] = "\u001dU:/\u001du[E9&t\u0011#t\u0005L\r3\u0007L0pK#\u0004E";
        objectArray[128] = "g'\u0004\tB_+8I\t3U4=T\u001e_ggy\tH3\t; HIB\fa\"L\u00063[0|\n\u0006II&qOy";
        objectArray[129] = "Pr:\u001d\u0015M\u000fp?V.\u03b6j,xWK\u0017Wj8]E\u0002";
        objectArray[130] = "\u001d/)T\u0007`G&,)Xq\u001f \u000bU[uy=4WQ-H<qU\u000f\u0010\u0012%w\u0017Ij\u00003zR6{\u0010qtVLi\u0006|1)Lk\u001b2!\u0017\u0006`HL";
        objectArray[131] = "\\j\u0011P\u0001'Wx\u0005\u001csrCm\f\u000b\u001f@\u0017(\\UC\u0017Tj\u000e\u0012\u0018)\u001ea]l";
        objectArray[132] = "\u0016t\u0000I|\u001bF-S\u001a\u007fdA%\u0000\u0013,3\u0016\u007fQG@]\u001f)SK?\rFz\u0000H";
        objectArray[133] = "PX\u0010\u0011\u001aZ\u0014\u0018\u0013P\u00021\u0006\u0004\u0005v\u0007X\u0018\u0004\u0003.]WY\u0019\bA\u0011H\u0014\u0019y";
        objectArray[134] = "\u0003 hRpPStk_\u0001^Yaj\flpRcG\u000bfT\\Dq\u0006}Rge`\u0003`TC~j\tAVYsi\u0002{?\u0002\"s\u0006gR[#7\u0011\u0001";
        objectArray[135] = "\u001b3&\bze\u001d0+\f\u0019j\u0013u\r\ned\u0002h-\u0017\u0019`\u001cy.\u0011g:\u0000p,l";
        objectArray[136] = "\u0000=j~\u0004LN$jz8_Q |.o\u0001\ts\"B\t]Auf8EWA,";
        objectArray[137] = "3I61Z\u0010mN63R/k\b5+XSm\u000eX4@\u0012f\u0004!*\b^mt";
        objectArray[138] = "\n\\TL4;\u0014\u0014\u0018GD$\u0002]\u0015 trRN\u0007Rzy\u0003]i";
        objectArray[139] = "\"P\u0006\fodxY\u0003q0u _$\r3q\u0006T\u0019\u001b7nF\u0002\t\u0000fj<N\u0003\u0000?\u0014<H\u0007\u000f5*vCTq";
        objectArray[140] = "V0\u0001Le:\u0013m\u0010Q`T\u0004j\u0002CeTVs\u0006\u001an;\u001ec\u000e\u0011\u001f";
        objectArray[141] = "{e\u0010\rt5$g\u0015FO\u0299A;\u0015\u001e\u007f{.s\u0005\u0016t\n";
        objectArray[142] = "e\u00020\u0011]jb\u0012?\u001dJW&\u00029\u001bC+1\u0015\r\u0017D+=\t9\u00018n2\u0006&\u001a\u0001h1\u00178K8n!\u0006f\u000bW&1\u000emz";
        objectArray[143] = " R|B%+m\u0003#\\\u001e\u0014\u0014$\u0005nBL R|B%+m\u0003#\\";
        objectArray[144] = "x\\=\u0018\u0010U4Cp\u0018a_+Fm\u000f\rm\u007f\n2YP:\u007f\u0000=\r\u0004\u00079@7\u0003\u0011:\u007fGdX\u0010U7WlSa";
        objectArray[145] = "E'Q/XE\u001a%Tdc\u01d9\u007f.F0\u001f\u0016D N,\\";
        objectArray[146] = "\u0017j\u0019wc1\t\"U|\u0013(\u001b`bvc4rpM&-7\bb[+hH";
        objectArray[147] = "\u0000<(}.\u001d\u001ej\",NJ\u0011)\u001e)'T\u0011/\u0017$1%\u00100$1/K\u0011<7?N";
        objectArray[148] = "?\u00003,\u0002#y@9\"\u0017\u001eh[n-\u000bI?\u0001>qg'?\u000b`q\u0016%g\u0007bq";
        objectArray[149] = "z.\u001e\u0006\u0014\u001d-w\u0014\u0003\u0005&9\u007f\u0005\f\t&zo\u0017Q\u0004I2\u007f\u001fZu";
        objectArray[150] = "n\u000f\f\u0010:\u007f1\r\t[\u0001\u0121T\u0016\u0010\u0000;$(\b\u0015\u001af";
        objectArray[151] = "!\u0014\u00057 \u0006zT\n*E\u016aAQ\bl:Fx\u0011\u00163<";
        objectArray[152] = "\u000bp*nRK\u0003&!=K+\\x>0D|\u000b&ni\u0018+\u000bp*nRK\u0003&!=K";
        objectArray[153] = "JC\u0017'G3\u0015Z\u0016=\u0019J\u001e]\u0015;_JJG_mF2\u0016E\u0011 EJJB\u0015eEsKL\u000b&\u0018JJZ\u0006lT%\u0002J\u000eg%";
        objectArray[154] = "`re\u0002\f9?p`I7\u04feZ~tE\ty lbHL";
        objectArray[155] = "W\u0007]l1o\r\u000eX\u0011orO?SumtO\tRQgcY\rDJdxOdDjbaXZ\u000ea1\u001f";
        objectArray[156] = "*\u001a~iiAt\u001d~ka~xC}`x~*Zy9s\u0011bJq2\u0002";
        objectArray[157] = ";V\fS+1=U\u0001WH>3\u0010!W57=\u0017jR*!0\u0011\u0014\b6(2l";
        objectArray[158] = "o6\u0014aS\u0004miCcQ~=7\u001aw}EmiN\u000f\u0013\u001a;*\u001cbKFf6\r\u000f";
        objectArray[159] = "D,\u001dI\u001a3O,\u0010\u0018fdZ1\u001f\u0016\u001d\t\u0013|K\u0011\b{\u001dw\u001a\u0002fbJqH\r\u001cp\\|\rr";
        objectArray[160] = "(t\u0017\u007fr-:w\u0007%\u00033'h\u0005&o\u0001u%[y\u0003=#)[>y/5$\u001eA";
        objectArray[161] = "ehO\"\u0004n>(@?a\u009c\u0005kM)\u00117<mN8\u000ff\u0005";
        objectArray[162] = " N.\"u\u0001r\u001d~z)0|\u00138}s\\NN\u007f'+0c\u0005&c\u007f\u000e)\u000eu\u001d";
        objectArray[163] = "u5[e\u0015\u001b*7^..\u00cdOk\u001f\u007fIEt<FuLT";
        objectArray[164] = "3w5I/;x n\u000fV89\u00110\u001a9=/!W\u001e?d|2-\f)i9M";
        objectArray[165] = "a|mo\u0005\u000b>~h$>\u051a['.m\u0003\u0005d\"/*A";
        objectArray[166] = "3Wti\u0014|a\u0004$1HMo\nb6\u0012!]W%lEMp\u001c|(\u001es:\u0017/V";
        objectArray[167] = "\u0010$]CS=O&X\bh|*\u007f\u001eAU3\u0015z\u001f\u0006\u0017";
        objectArray[168] = "V+GQ}p\u0003|\u0006\fzM\n\u007fJWy!8+\u000e\r qohMU`&Q\"F\u0006\u001e";
        objectArray[169] = "kzrfL\u007f'e?f=u8`\"qQGh\"x&=j.~<}\u0003 %-B";
        objectArray[170] = "gY\u0011T\u0011h+F\\T`b4CAC\fPc\u0003\u001c\u001d]\u0007`\u0006PB\u0003:5Q\u0011\u001f\u0004\u0007";
        objectArray[171] = "CVO\u001dm6\u000fI\u0002\u001d\u001c<\u0010L\u001f\np\u000eD\u0000@\\,YD\nO\byd\u0002JE\u0006lY";
        objectArray[172] = ";&iU\u007f8d$l\u001eD\u04c3\u0001;jM:l?qa\u001e";
        objectArray[173] = "\u001a'/\u00165y\u0013u!\u0013pFf\fA;\f\u000be\u0017\u001fO%vC7 FwxFr";
        objectArray[174] = "W`x\u0002d\rH?9B\u0016KEb;_Q[,|=Ph^\u001266\u0003\u0016NJ8v@.Q\u0015y62";
        objectArray[175] = "LR6\u001fZE\u0016[3b\u0005TN]\u0014\u001e\u0006P(\u00009\u0013SKRL3\u0013\n5CXh\\\u0014OQNe\u0019k^A\fk\u001d\u0011LW\u0001.b\u0011NJO>\\[E\u00191";
        objectArray[176] = "[\u001c\n(:@\u0017\u0003G(KJ\b\u0006Z?'x[C\u0000hKD\fG\u0004'1V\u001aJAX";
        objectArray[177] = "%/\u007f\u0018jYa0sO\rOv\"P\u0018i]v^>A0Cu,0JaP\u001b";
        objectArray[178] = "g\u0000y\u0017 3g]5F:R;\u0003!zdko\u0001\u007f\u000bf3c\u0003\u007fzdko\u0001\u007f\u000bf3c\u0003\u007fzdko\u0001\u007f\u000bf3c\u0003\u007fz";
        objectArray[179] = "vCa\u0004yH\u007fYm\u001f\u0017JcEa\u0005{x5\u0007;Z&/7DhRf@\u007fT`Y\u0017";
        objectArray[180] = "\u0007.e.x[U5x$\u001eD\t)L,uH\t)\u0014(eMU7%#|WUU";
        objectArray[181] = "\u0014&\u0017=9\u001cK$\u0012v\u0002\u0458.*\u0006z<\\T8\u0010wy";
        objectArray[182] = "#=I\u000eC\u001eg1K\n\u000fut7K\u0001\u0013\"#f\u001eZAu#=I\u000eC\u001eg1K\n\u000f";
        objectArray[183] = "\u0019OnzMFL\r6o&DF\u00127{q\u0013\u0018Aj\u0017\u0017RN\u0006#vV\u001a\u001d\u0016";
        objectArray[184] = "U`\u00001q\u000e\u0000\"X$\u001a\f\n=Y0M[U`\u0002\\s\u001fWkP6~YT+";
        objectArray[185] = "c=RzD^<?W1\u007f\u0418Yf\u0011xBPfc\u0010?\u0000";
        objectArray[186] = "IIg\u0016S{\u0013Un\u0014.dPFm\u0011RbV+r\t\u0013i\\RlA_b,";
        objectArray[187] = "5KZb_ojI_)d\u0325\u000fRFr^4sLCh\u0003";
        objectArray[188] = "I{P\u0019y\u0004Mo\u0017\u0015yt\u001cq\u0012\u001a#\u0019.\u007f\u000b\r*tI/^\u0013\u007f\u0005KwR\u0011\u007ft";
        objectArray[189] = "Z*EH\u0004>\u0002cP\u001eE\u000f\u0018\u007fAi\u0011i\b\u007fYF\u0015ccyT\u001fFp\u0019kB\u0012\u0003\u000fZoT\u0012\t`\u0012\u007f\\\u0019x";
        objectArray[190] = "\n?3'50U=6l\u000e\u03d003\"`0pJ!4mu";
        objectArray[191] = "?,r\u001aa\u0002s3?\u001a\u0010\bl6\"\r|:>q{Z!m8pr\u000fuP~0x\u0001`m";
        objectArray[192] = ".\t\n'Y~fQ\u00049A\u0018l\u0005\u0019\f^dv\u000f\u0003I\u0000\"'\r\u0000tFb-\u0003\u0015I\u0000e~X\u0014&HuvSe";
        objectArray[193] = "kd\u0014|brb~\u0018g\fp~b\u0014}`B. N*\foh|\nq2%c/t";
        objectArray[194] = ",%]cU8?&\u001e:+8,eF8G\n|#\u0019o\u0014],b@nIl'{Zn+d<p\u0016.D,,x\u001d_";
        objectArray[195] = "hX;/A\"aB74/ }^;.C\u0012+\u001bdu\u0012EwP4,W$-^6t/|mKk8@4}C`I";
        objectArray[196] = "i\f44\u0006c7\u000b46\u000e\\9]6T]lmR4&Sg<AZ?\u0004anN -\u0012l+1";
        objectArray[197] = "J(d\u000b\u001b\u0012\u000fuu\u0016\u001e|\u0012mG\b\u0019\u0000\u0002\u0016a\u0004\\B\fls\u0012Q\u0007s";
        objectArray[198] = "P\u0016\u0016\u0006\u001b+^\u001e\nEw~_\u0014\u0017\u0016 -\u000e@Kz\u0019\u007f[\u0005\u001fA\u0017wGF";
        objectArray[199] = "\u0011&\u001a\u0011eRJf\u0015\f\u0000\u01caqf\r\u0011~\u0000O,\u0006B";
        objectArray[200] = "\u0000\u0000f['?F@lU2\u0002W[;Z.U\u0000\u0001k\u0004B;\u0000\u000b5\u000639X\u00077\u0006";
        objectArray[201] = "+3\u0001\"?Vck\u000f<'0}?\u0012\t8Ls5\bLf\n\"7\u000bq J(9\u001eL";
        objectArray[202] = "aO\u001e}xv>M\u001b6C\u054f[V\u0002my-'H\u0007w$";
        objectArray[203] = "FZhyCp\u0010\u000e;/3,OO5w^\u0000OJ/n^\r@J\tyU1bX(nR Ep.yVM\u0010L;$B\"X\\3/3";
        objectArray[204] = "\b|:yrb\u000f|:g2\u0007_&,f P\b|z8L>\n<:<)9\n<$|";
        objectArray[205] = "\u0015M%c #S]&jIX*7?z*|\u0005\u000byj)u";
        objectArray[206] = "rH+\"\u001e|)\b$?{\u0487\u0012\u0012},\u0019 +I=#\u0004";
        objectArray[207] = "a?$MZJ8>`Z<L8e!I<\u001e!kjUSV1ca$";
        objectArray[208] = "KIIR?\u000b\u0010\tFOZ\u0113+\u0018L\rdMQ\nZ\u0000!";
        objectArray[209] = "Z\u0010-\u0003`\u0013\u0005\u0012(H[\u0186`\t1\u0013aH\u001c\u00174\t<";
        objectArray[210] = "A0\u00103X\u001dCkL|Tw\u001db\u0000mB\u001b/6F5\u001dKx6Lg\u001a\u0016Id\u001f7BJx";
        objectArray[211] = "J1\u0012y,u\f!\u0011pE$J6\u0018~>I\u0003{Ly+;\rp\u001djE\"ZvOe?0L{\n\u001a";
        objectArray[212] = " \u00071\u0000\u0003OeZ \u001d\u0006!a^;\u0002y\u0011)\u0004<\b\u000b\u001f\"U/f";
        objectArray[213] = "rSzTkJ(]x\f\u0013EtLq]D\u0011+\u0010$\u0000\u0013LgNpIr\u0016iL(";
        objectArray[214] = "\u0000B\u000f_]-\\@A\u0012^UB^V\u0014B.fCC\u000e>lY\u0012\u000e\rF0[\\C\u000e>>P\u001f\u0001\u0011D,F\u0012Dn";
        objectArray[215] = "|\t8Tm\u0013#\u000b=\u001fV\u0262F\u0014;L(Gx^0\u001f";
        objectArray[216] = "\u0017\fC\u001d\rtOEVKLEOOp\u001e\u0017.CP_\u001a\u001dEE]\u0006I\u000e?WK\u000b\fq";
        objectArray[217] = "\f B\u0007Hk\t!\u0005Ey/]gz[\u00158]}:Q\u0010i\u000ed@C\u0006dK\u001b\u0006\u0001\u0001i\u0001$\u0003\u0000F+0";
        objectArray[218] = "\u001f\u0014b$v`@\u0016goM\u02f1%\u0018scs _\nen6_";
        objectArray[219] = ".#++M\u0010q!.`v\u0401\u0014}j`\u0015\u0017e\u007f2l\u0017\u0017";
        objectArray[220] = "k5Sw\u0001\u0013noQsNb90WsfYnf2;\u0001_19@5\n\u000e\"W";
        objectArray[221] = "b\u0001IGcw=\u0003L\fX\u0219XZ\nEeyg_\u000b\u0002'";
        objectArray[222] = "u]\u0003\u0007\u001bn*_\u0006L 8O\u0001K\u0018\u001b0+Q\u0007\u001e\u001cQt\n\u001eFA5$F\u0018A ";
        objectArray[223] = "\u0002BC\u007fO:N]\u000e\u007f>0QX\u0013hR\u0002\u0001\u0015B?>;SA\u000fc\u00055[]L\u000f\\5N\u001a\u0002tN6^@s";
        objectArray[224] = "P1f1/}\u001c.+1^w\u0003+6&2EShgp^y\u0007jh>$k\u0011g-A";
        objectArray[225] = ",dYtQLsf\\?j\u0399\u0016?\u001avWB):\u001b1\u0015";
        objectArray[226] = "2\u0016njlz6\u0006enkEd\u0002iZ79j\u0013d\u0017)?k\t{p %g\u0012\u0015";
        objectArray[227] = "T,+T19\u000b..\u001f\n\u00cfnwhV77Qri\u0011u";
        objectArray[228] = "|2:\u001f<9)e{B;\u0004 f7\u00198h\u00122sCa<Eq0\u001b!o{;;H_";
        objectArray[229] = "\u001ff4\u001a\u0006\bSyy\u001aw\t@m`\u0006 Z\u0010?:j\u001c\u000e\u001c>{\u0010\u000e\u0018\u0011{";
        objectArray[230] = "/%\u0010I8KzgH\\SIpxIH\u0004\u001e./\u0011$mA!e\\K!^le";
        objectArray[231] = "|\"\\\u001d6-# YV\r\u03a4Fy\u001f\u001f0#y|\u001eXr";
        objectArray[232] = "ra\u001d?\r>-c\u0018t6\u0272Hm\fx\b~2\u007f\u001auM";
        objectArray[233] = "\"1kRq\f}3n\u0019J\u0150\u0018=z\u0015tLb/l\u00181";
        objectArray[234] = "(t~9\u001eZ2#ijpM3\"cj'\u001dkp;\u0006\n\u0018+pi\u007f\u0010O<#";
        objectArray[235] = "A[[|\u001f\b\rD\u0016|n\u0002\u0012A\u000bk\u00020F\rP<VgFV\u0004gR\f\u0002Z\u0006c\u001egF@\u0002<\u001f\b\u000eP\n7n";
        objectArray[236] = "$6/tM<.1up5)/7\u0000sI/)+$cx >*5~5!\" rs\u000f*\"-#\u000f";
        objectArray[237] = "{gl[\u001cvz22Pr{m!\b]\u001b{m]*[\u0011wialK\u0012~\u0000";
        objectArray[238] = "\"}Hek\u0012=\"\t%\u0019K?g(<}W4\u001b\f.{T2%F%(*";
        objectArray[239] = "+KgXb?5\u001dm\t\u0002\u046cW^`\u00062go@6\fc";
        objectArray[240] = "UN,[>O\nL)\u0010\u0005\u0273o\u0010jOc\n\u0001U7^~\u000f";
        objectArray[241] = "F]fFv\u0004T^v\u001c\u0007\u001aIAt\u001fk(\u001f\u0004)G;\u007f\u0015Qe@y\u0005Y[e\u0019\u0007\u0014M\u0000*\u0007}\u0006[\rox";
        objectArray[242] = "N\u0018q\u0010;\u0015\u001cK!Hg$\u0012EgO=H \u0018 \u0015d$\rSyQ1\u001aGX*/";
        objectArray[243] = "\u000fq\\[*tVp\u0018LL|_0BU N\u000eu\u0013\ts\u0019\u000fq\\[*tVp\u0018LL";
        objectArray[244] = "Hh'\u007f\u000b\u001f\u00104zc\u001ar\u0014a6e\u000f\u001e&5p5SHq5*5Y\u0011\ti({\u0014\u0012q";
        objectArray[245] = "nIJ{\u000f\u000e1KO04\u02a9T\u0012\ty\t\u0000k\u0017\b>K";
        objectArray[246] = "\u0000!\u001aFY<\r?\u001bM4k\u0006&,I]u\u0006 ,LHo\u000bZ\u0018HVx\n4\u0019DEvk";
        objectArray[247] = "AU\u0018z)`\u001eW\u001d1\u0012\u04eb{O\u0018~`6\u0018^\u001bby";
        objectArray[248] = "uG\u007fe1_*Ez.\n\u0137OZ|}t\u000bq\u0010w.\nY2I7ne\u0011\"A<\u001f";
        objectArray[249] = "\re*sIl\u0000{+x$;\u000bb\u001c|M%\u000bd\u0015q[T\n{&dE:\u000bw5j$";
        objectArray[250] = "\u0016,\u0004Rs}I.\u0001\u0019H\u00a7,wGPus\u0013rF\u00177";
        objectArray[251] = "UYD\\\u0004#\u0003U\u0013\u001b\u0010\u0019\t]TF\u0019u;\r\u0016\u001cN\u0019\u0016KJX\u0015'\\@\u0019&";
        objectArray[252] = "=7:D\u001e.s.:@\"=l*,\u0014uc3|yx\u0013?|\u007f6\u0002_5|&";
        objectArray[253] = "^kqu\n:\u0013:.k10Z+\"pJ]\u0013fvw_/\u001dm'd16JkukK$\\f0\u0014";
        objectArray[254] = "A%60\tFD&#v7\u0016C%2bQ\u0001b>-br\u001cZ;)t7\u0000F!:fT\u0011E=#\u000f";
        objectArray[255] = "ur\u0000\u0010BEv}\u0019K(R{g\u0004\u0014D`/!YN\u00117xt\u0001\u000fD\fv|\u001dL(";
        objectArray[256] = "\"\u000bujQll\u0012unm\u007fs\u0016c::!\"@<V\\}cCy,\u0010wc\u001a";
        objectArray[257] = "\tpH:3yEo\u0005:BsZj\u0018-.A\u000e&Cu|\u0016\u000e}\u0017!~}Jq\u0015%2\u0016";
        objectArray[258] = "J(yyV\u0007O&;%O~.H:u\u0014O\u00100fwZ\u0002\u0013H:u\u0014O\u00100fwZ\u0002\u0013H";
        objectArray[259] = "K)&9Gz\u00076k96{\u0014\"r%a.Ds*I[)\u000esh,H*M*";
        objectArray[260] = "?w2\u0018 >sh\u007f\u0018Q4lmb\u000f=\u0006?/8XhQ8lkX >p|cSQ";
        objectArray[261] = "Iu1h\nM\u0016w4#1\u000bs(.jKILw,o\u0000";
        objectArray[262] = "\u0005^=Zm=AR?^!VQL/X5-<\u0005b\f28N\u000bi]!VW\\o\u000f.,EJbJQ";
        objectArray[263] = "br>m8\u0015=dz7J\u000eh\u001e}aw\u0006hr(#/\u0013";
        objectArray[264] = "f\u001c\u001d'\u0010pkZ\u001eg}\u007fb\u001dA{\u0011M6^\u001e G\u001a6\u000bXqB#b\u0010\u001f!\u000f\u001a6[]}\u0002{?\u0001Jz\u0016\u001a";
        objectArray[265] = "\u0007O\u001bgSXO\u0017\u0015yK>EC\bLTB_I\u0012\t\n\u0007\u000fMLx\b_\u0003OL\t\n\u0007\u000fMLx\b_\u0003OL\t\n\u0007\u000fMLx\b_\u0003OL\t\nCW\u001e\u0005fBS_\u0015t";
        objectArray[266] = "\u0006x}Yd$\t:q\u001aYw\t=EJ#f\t;E[0d\tAu\\7s\tyxB6xd";
        Object[] objectArray2 = objectArray;
        objectArray[267] = "\u0000O\t#=]R\u001cY{al\\\u0012\u001f|;\u0000nOX&mlC\u0004\u0001b7R\t\u000fR\u001c";
    }

    private static Class calcClass_758(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityUtil4.calcInt_1042(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2274(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2275(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2276(long l, long l2) {
        int n = EntityUtil4.calcInt_1042(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityUtil4.calcClass_758(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityUtil4.calcClass_758(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityUtil4.calcField_2274(clazz3, string2, clazz2)) != null) {
                    EntityUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityUtil4.calcField_2275(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityUtil4.calcClass_758(835484855137701L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2274(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2275(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2276(long l, long l2) {
        int n = EntityUtil4.calcInt_1042(l, l2);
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
                clazz3 = EntityUtil4.calcClass_758(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityUtil4.calcClass_758(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityUtil4.calcMethod_2274(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityUtil4.calcClass_758(835484855137701L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityUtil4.calcMethod_2275(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityUtil4.calcClass_758(835484855137701L, 0L);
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

    private static MethodHandle calcMethodHandle_758(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'y' || c == 'H' || c == '\u00e3' || c == 'a') {
                field = EntityUtil4.calcField_2276(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityUtil4.calcMethod_2276(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1052(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityUtil4.calcMethodHandle_758(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1195(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil4.class, "calcObject_1051", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil4.class, "calcInt_1041", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil4.class, "calcObject_1052", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

