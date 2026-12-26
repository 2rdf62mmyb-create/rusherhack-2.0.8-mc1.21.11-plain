/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2LongMap;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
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
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.IdentifierException;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.packet.IMixinClientboundEntityEventPacket;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class PlayerInputUtil3
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final Timer timer;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Integer> numberSetting;
    private int intValue;
    private Animal Animal;
    private final BooleanSetting booleanSetting_3;
    private final Int2LongMap int2LongMap;
    private final Int2LongMap int2LongMap_1;
    private final NumberSetting<Float> numberSetting_1;
    private static final long longValue;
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

    private boolean calcBool_50(Animal object) {
        long l = longValue ^ 0x44081B7D4873L;
        int n = AutoEat.getInt_73();
        PlayerInputUtil3 playerInputUtil3 = playerInputUtil32;
        PlayerInputUtil3 playerInputUtil32 = object;
        object = playerInputUtil3;
        PlayerInputUtil3 playerInputUtil33 = playerInputUtil32;
        boolean bl = object.int2LongMap.containsKey(((Entity)playerInputUtil33).method_5628());
        if (n == 0) {
            if (bl) {
                PlayerInputUtil3 playerInputUtil34 = playerInputUtil32;
                long cfr_ignored_1 = 0x2633D192F5122277L ^ l;
                long l2 = System.currentTimeMillis() - object.int2LongMap.get(((Entity)playerInputUtil34).method_5628()) - 301000L;
                long l3 = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
                if (n == 0) {
                    if (l3 < 0) {
                        return 5 >> 2;
                    }
                    l3 = 0;
                }
                return (boolean)l3;
            }
            PlayerInputUtil3 playerInputUtil35 = playerInputUtil32;
            bl = ((Animal)playerInputUtil35).method_6479();
        }
        return bl;
    }

    public PlayerInputUtil3() {
        long l = longValue ^ 0x6CFB6516BB03L;
        long cfr_ignored_0 = 0x5682BDBDC42D02B2L ^ l;
        long cfr_ignored_1 = 0x558C24C0B033B523L ^ l;
        super("AutoBreed", "Automatically breed nearby animals", ModuleCategory.PLAYER);
        PlayerInputUtil3 playerInputUtil3 = this;
        long cfr_ignored_2 = 0x753B1B05F7C16E39L ^ l;
        long cfr_ignored_3 = 0x1CF30D7E3711066L ^ l;
        this.booleanSetting_2 = new BooleanSetting("AutoSwitch", "Automatically switches to breeding items", (3 & 5) != 0);
        PlayerInputUtil3 playerInputUtil32 = this;
        long cfr_ignored_4 = 0x4EB11E9A6B67B518L ^ l;
        long cfr_ignored_5 = 0x14E3E1B290E82B41L ^ l;
        playerInputUtil3.booleanSetting_1 = new BooleanSetting("Silent", "Switch server side only", (3 ^ 3) != 0);
        PlayerInputUtil3 playerInputUtil33 = this;
        long cfr_ignored_6 = 0x32660E65B9D42376L ^ l;
        long cfr_ignored_7 = 0x41B1937E9BE44D8AL ^ l;
        this.booleanSetting_3 = new BooleanSetting("Return", "Returns to the previous item you were holding", (4 ^ 5) != 0).setVisibility(() -> {
            long l = longValue ^ 0x99A0F7E1AFL;
            int n = AutoEat.getInt_74();
            boolean bl = (Boolean)this.booleanSetting_1.getValue();
            if (n != 0) {
                if (!bl) {
                    return (3 & 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        PlayerInputUtil3 playerInputUtil34 = this;
        long cfr_ignored_8 = 0x6B578C4B6667D97BL ^ l;
        long cfr_ignored_9 = 0x4F9CC173E5F3E90DL ^ l;
        playerInputUtil34.numberSetting = new NumberSetting<Integer>("Delay", 3 & 4, 2 & 5, 20);
        PlayerInputUtil3 playerInputUtil35 = this;
        long cfr_ignored_10 = 0x3C66BB9310BEFBBFL ^ l;
        this.numberSetting_1 = new NumberSetting<Float>("Range", Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        PlayerInputUtil3 playerInputUtil36 = this;
        long cfr_ignored_11 = 0x2656F84BAF709434L ^ l;
        playerInputUtil35.booleanSetting = new BooleanSetting("Rotate", (3 & 5) != 0);
        PlayerInputUtil3 playerInputUtil37 = this;
        this.timer = new Timer();
        PlayerInputUtil3 playerInputUtil38 = this;
        this.int2LongMap = new Int2LongOpenHashMap();
        PlayerInputUtil3 playerInputUtil39 = this;
        this.int2LongMap_1 = new Int2LongOpenHashMap();
        Setting[] settingArray = new Setting[2];
        settingArray[5 >> 3] = this.booleanSetting_1;
        settingArray[5 >> 2] = this.booleanSetting_3;
        this.booleanSetting_2.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4];
        settingArray2[2 & 5] = this.booleanSetting_2;
        settingArray2[3 & 5] = this.numberSetting;
        settingArray2[2] = this.numberSetting_1;
        settingArray2[3] = this.booleanSetting;
        this.registerSettings(settingArray2);
    }

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        long l = longValue ^ 0x519C927144DBL;
        PlayerInputUtil3 playerInputUtil3 = object2;
        Object object2 = object;
        Object object3 = object = playerInputUtil3;
        ((PlayerInputUtil3)object3).int2LongMap.clear();
        ((PlayerInputUtil3)object3).int2LongMap_1.clear();
        Object var5_3 = null;
        Object object4 = object3;
        ((PlayerInputUtil3)object4).Animal = var5_3;
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_2) {
        block37: {
            block39: {
                block38: {
                    block36: {
                        block35: {
                            block34: {
                                block32: {
                                    block33: {
                                        block31: {
                                            block30: {
                                                block25: {
                                                    block26: {
                                                        block28: {
                                                            block29: {
                                                                block27: {
                                                                    var2_3 = PlayerInputUtil3.longValue ^ 126345820900733L;
                                                                    var4_4 = AutoEat.getInt_73();
                                                                    v0 = this;
                                                                    this = var1_2;
                                                                    v1 = var1_2 = v0;
                                                                    v2 = v1;
                                                                    super.doVoid_475();
                                                                    if (var4_4 != 0) break block25;
                                                                    var6_5 = v2;
                                                                    if (((PlayerInputUtil3)var6_5).Animal != null) break block26;
                                                                    v3 = ((Boolean)var1_2.booleanSetting_3.getValue()).booleanValue();
                                                                    if (var4_4 != 0) break block27;
                                                                    if (v3 == 0) break block28;
                                                                    v3 = var1_2.intValue;
                                                                }
                                                                if (var4_4 != 0) break block29;
                                                                if (v3 == -1) break block28;
                                                                v3 = -1;
                                                            }
                                                            InventoryUtils.setHotbarSlot(var1_2.intValue);
                                                            var1_2.intValue = v3;
                                                        }
                                                        return;
                                                    }
                                                    v2 = var1_2;
                                                }
                                                var9_6 = v2;
                                                var13_7 = ((PlayerInputUtil3)var9_6).Animal;
                                                var12_8 = v2;
                                                v4 = var0_1 = ((PlayerInputUtil3)var12_8).calcInt_532(var13_7);
                                                if (var4_4 != 0) break block30;
                                                2863963610943121446L ^ var2_3;
                                                if (v4 < 36) break block31;
                                                v4 = (int)((Boolean)var1_2.booleanSetting_2.getValue()).booleanValue();
                                            }
                                            if (var4_4 != 0) break block32;
                                            if (v4 != 0) break block33;
                                            v4 = var0_1;
                                            if (var4_4 != 0) break block32;
                                            2863963610943121446L ^ var2_3;
                                            if (v4 == InventoryUtils.getSelectedHotbarSlot() + 36) break block33;
                                            v4 = var0_1;
                                            if (var4_4 != 0) break block32;
                                            1826182417009227212L ^ var2_3;
                                            if (v4 == 45) break block33;
                                        }
                                        return;
                                    }
                                    v4 = (int)((Boolean)var1_2.booleanSetting.getValue()).booleanValue();
                                }
                                if (var4_4 == 0) {
                                    if (v4 != 0) {
                                        var16_9 = var1_2;
                                        var20_10 = ((PlayerInputUtil3)var16_9).Animal;
                                        var19_11 = RusherHackAPI.getRotationManager();
                                        var19_11.updateRotation((Entity)var20_10);
                                        var23_12 = var1_2;
                                        var27_13 = ((PlayerInputUtil3)var23_12).Animal;
                                        var26_14 = RusherHackAPI.getRotationManager();
                                        v4 = (int)var26_14.isLookingAt((Entity)var27_13);
                                        if (var4_4 == 0) {
                                            if (v4 == 0) {
                                                return;
                                            } else {
                                                ** GOTO lbl-1000
                                            }
                                        }
                                    } else lbl-1000:
                                    // 3 sources

                                    {
                                        v5 = var1_2;
                                        v4 = (int)v5.timer.ticksPassed((Integer)v5.numberSetting.getValue());
                                    }
                                }
                                if (var4_4 == 0) {
                                    if (v4 == 0) {
                                        return;
                                    }
                                    var1_2.timer.reset();
                                    v4 = var0_1;
                                }
                                893819826626176273L ^ var2_3;
                                var5_15 = v4 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                                v6 = var1_2;
                                if (var4_4 != 0) break block34;
                                if (v6.intValue != -1) break block35;
                                v6 = var1_2;
                            }
                            v6.intValue = InventoryUtils.getSelectedHotbarSlot();
                        }
                        v7 = var5_15;
                        v8 = InteractionHand.MAIN_HAND;
                        if (var4_4 != 0) break block36;
                        if (v7 == v8) {
                            7381757995775720808L ^ var2_3;
                            InventoryUtils.setHotbarSlot(var0_1 % 9);
                        }
                        var30_16 = var1_2;
                        var42_17 = var5_15;
                        var41_18 = ((PlayerInputUtil3)var30_16).Animal;
                        HolderUtil.calcBool_167((Entity)var41_18, var42_17);
                        if (var4_4 != 0) break block37;
                        v7 = var5_15;
                        v8 = InteractionHand.MAIN_HAND;
                    }
                    if (v7 != v8) break block38;
                    v9 = var1_2;
                    if (var4_4 != 0) break block39;
                    if (((Boolean)v9.booleanSetting_1.getValue()).booleanValue()) {
                        InventoryUtils.setHotbarSlot(var1_2.intValue);
                    }
                }
                v9 = var1_2;
            }
            var33_19 = v9;
            var36_20 = ((PlayerInputUtil3)var33_19).Animal;
            v9.int2LongMap_1.put(((Entity)var36_20).method_5628(), System.currentTimeMillis());
            var40_21 = null;
            var39_22 = var1_2;
            ((PlayerInputUtil3)var39_22).Animal = var40_21;
        }
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block3: {
            int n;
            Packet<?> class_25962;
            block4: {
                Packet<?> class_25963;
                int n2;
                long l;
                block2: {
                    l = longValue ^ 0x49E208D1E6B8L;
                    n2 = AutoEat.getInt_74();
                    class_25962 = this;
                    class_25963 = this = eventPacket$Receive.getPacket();
                    if (n2 == 0) break block2;
                    if (!(class_25963 instanceof ClientboundEntityEventPacket)) break block3;
                    class_25963 = this;
                }
                eventPacket$Receive = (ClientboundEntityEventPacket)class_25963;
                n = eventPacket$Receive.method_11470();
                if (n2 == 0) break block4;
                long cfr_ignored_0 = 0x492AC17F155C6950L ^ l;
                if (n != 18) break block3;
                n = ((IMixinClientboundEntityEventPacket)((Object)eventPacket$Receive)).getEntityId();
            }
            int n3 = n;
            class_25962.int2LongMap.put(n3, System.currentTimeMillis());
            class_25962.int2LongMap_1.remove(n3);
        }
    }

    private static /* synthetic */ List lambda$updateTarget$2(EntityType class_12992) {
        return new ArrayList();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doVoid_475() {
        block32: {
            block31: {
                block35: {
                    block38: {
                        block36: {
                            block37: {
                                block34: {
                                    var1_1 = PlayerInputUtil3.longValue ^ 54265711304404L;
                                    var3_2 = AutoEat.getInt_74();
                                    var10_4 = var4_3 = this;
                                    v0 = var10_4.Animal;
                                    if (var3_2 == 0) break block34;
                                    if (v0 == null) break block35;
                                    v1 = var4_3;
                                    if (var3_2 == 0) break block36;
                                    var13_5 = v1;
                                    v0 = var13_5.Animal;
                                }
                                if (BlockHitResultUtil.calcFloat_24((Entity)(var16_6 = v0)) > ((Float)var4_3.numberSetting_1.getValue()).floatValue()) break block37;
                                v1 = var4_3;
                                if (var3_2 == 0) break block36;
                                var19_7 = v1;
                                var22_9 = v1;
                                var23_8 = var19_7.Animal;
                                if (var22_9.calcBool_51(var23_8)) break block38;
                            }
                            v1 = var4_3;
                        }
                        var27_10 = null;
                        var26_11 = v1;
                        var26_11.Animal = var27_10;
                        if (var3_2 != 0) break block35;
                    }
                    return;
                }
                var7_12 = new HashMap();
                var30_13 = Globals.Minecraft;
                var33_14 = var30_13.player;
                var5_15 = WorldUtils.getEntitiesSorted((Entity)var33_14).iterator();
                block0: while (true) {
                    v2 /* !! */  = var5_15;
                    while (v2 /* !! */ .hasNext()) {
                        block39: {
                            v3 = var5_15.next();
                            if (var3_2 == 0) break block39;
                            v4 = v3 instanceof Animal;
                            if (var3_2 == 0) ** GOTO lbl86
                            if (!v4) continue block0;
                            v3 = var9_20;
                        }
                        this = (Animal)v3;
                        var36_21 = var9_20;
                        var8_18 = BlockHitResultUtil.calcFloat_24(var36_21);
                        cfr_temp_0 = var8_18 - 12.0f;
                        v5 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                        if (var3_2 != 0) {
                            if (v5 > 0) {
                                v6 = var7_12;
                                break block31;
                            }
                            var40_23 = this;
                            var39_22 = var4_3;
                            v5 = (float)var39_22.calcBool_50((Animal)var40_23);
                        }
                        var6_16 = v5;
                        cfr_temp_1 = var8_18 - ((Float)var4_3.numberSetting_1.getValue()).floatValue();
                        v7 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                        if (var3_2 != 0) {
                            if (v7 > 0) {
                                v7 = var6_16;
                                if (var3_2 != 0) {
                                    if (v7 == false) {
                                        v2 /* !! */  = var5_15;
                                        continue;
                                    } else {
                                        ** GOTO lbl-1000
                                    }
                                }
                            } else lbl-1000:
                            // 3 sources

                            {
                                v7 = var6_16;
                            }
                        }
                        if (var3_2 != 0) {
                            if (v7 == false) {
                                var44_25 = this;
                                var43_24 = var4_3;
                                v7 = (float)var43_24.calcBool_51((Animal)var44_25);
                                if (var3_2 != 0) {
                                    if (v7 == false) continue block0;
                                }
                            } else {
                                var53_26 = this;
                                v7 = (float)var7_12.computeIfAbsent(((Entity)var53_26).method_5864(), (Function<EntityType, List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, lambda$updateTarget$2(net.minecraft.world.entity.EntityType ), (Lnet/minecraft/EntityType;)Ljava/util/List;)()).add(this);
                            }
                        }
                        if (var3_2 == 0) break block0;
                        continue block0;
                    }
                    break;
                }
                v6 = var7_12;
            }
            var5_15 = v6.values().iterator();
            block2: while (true) {
                v4 = var5_15.hasNext();
lbl86:
                // 2 sources

                if (!v4) break block32;
                var9_20 = (List)var5_15.next();
                this = new ArrayList<E>();
                var8_19 = 2 & 5;
                do {
                    block43: {
                        block40: {
                            block42: {
                                block41: {
                                    block33: {
                                        var6_17 = var9_20.iterator();
                                        while (var6_17.hasNext()) {
                                            var48_28 = var7_12 = (Animal)var6_17.next();
                                            var47_27 = var4_3;
                                            v8 = (int)var47_27.calcBool_50(var48_28);
                                            if (var3_2 != 0) {
                                                if (var3_2 != 0) {
                                                    if (v8 != 0) {
                                                        ++var8_19;
                                                        if (var3_2 != 0) continue;
                                                    }
                                                    this.add(var7_12);
                                                }
                                                if (var3_2 != 0) continue;
                                            }
                                            break block33;
                                        }
                                        v8 = var8_19 % 2;
                                    }
                                    if (var3_2 == 0) break block40;
                                    if (v8 != 0) break block41;
                                    v9 = this.size();
                                    v10 = 2;
                                    if (var3_2 == 0) break block42;
                                    if (v9 >= v10) break block43;
                                }
                                v9 = var8_19;
                                v10 = 2;
                            }
                            v8 = v9 % v10;
                        }
                        if (var3_2 != 0) {
                            if (v8 == 0) continue block2;
                            v8 = (int)this.isEmpty();
                        }
                        if (v8 == 0) ** break;
                        continue block2;
                    }
                    var52_30 = (Animal)this.getFirst();
                    var51_29 = var4_3;
                    var51_29.Animal = var52_30;
                } while (var3_2 == 0);
                break;
            }
            return;
        }
    }

    @Subscribe
    private void setEventEntityRemove(EventEntity$Remove object) {
        long l = longValue ^ 0x4426D3526316L;
        PlayerInputUtil3 playerInputUtil3 = object2;
        Object object2 = object;
        object = playerInputUtil3;
        Object object3 = object2;
        Entity class_12972 = ((EventEntity)object3).getEntity();
        int n = class_12972.method_5628();
        ((PlayerInputUtil3)object).int2LongMap.remove(n);
        ((PlayerInputUtil3)object).int2LongMap_1.remove(n);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean calcBool_51(Animal var1_1) {
        block20: {
            block21: {
                block18: {
                    block19: {
                        var2_2 = PlayerInputUtil3.longValue ^ 18625092036177L;
                        var4_3 = AutoEat.getInt_74();
                        v0 = this;
                        this = var1_1 /* !! */ ;
                        var1_1 /* !! */  = v0;
                        var5_4 = this;
                        v1 = ((Animal)var5_4).method_6482();
                        if (var4_3 == 0) break block18;
                        if (!v1) break block19;
                        var8_5 = this;
                        v2 = ((AgeableMob)var8_5).method_6109();
                        if (var4_3 == 0) break block20;
                        if (v2 == 0) break block21;
                    }
                    v1 = false;
                }
                return v1;
            }
            v2 = this instanceof Cat;
        }
        if (var4_3 != 0) {
            if (v2 != 0) {
                var11_6 = (Cat)this;
                v2 = ((TamableAnimal)var11_6).method_6181();
                if (var4_3 != 0) {
                    if (v2 == 0) {
                        return (boolean)(3 ^ 3);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                var15_7 = this;
                var14_8 /* !! */  = var1_1 /* !! */ ;
                v2 = ((PlayerInputUtil3)var14_8 /* !! */ ).calcBool_50((Animal)var15_7);
            }
        }
        if (var4_3 != 0) {
            if (v2 != 0) {
                return (boolean)(2 & 5);
            }
            var18_9 = this;
            v2 = var1_1 /* !! */ .int2LongMap_1.containsKey(((Entity)var18_9).method_5628());
        }
        if (var4_3 != 0) {
            if (v2 != 0) {
                var21_10 = this;
                9002860947867670283L ^ var2_2;
                cfr_temp_0 = System.currentTimeMillis() - var1_1 /* !! */ .int2LongMap_1.get(((Entity)var21_10).method_5628()) - 5000L;
                v2 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                if (var4_3 != 0) {
                    if (v2 < 0) {
                        return (boolean)(2 & 5);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                var25_11 = this;
                var24_12 /* !! */  = var1_1 /* !! */ ;
                v2 = ((PlayerInputUtil3)var24_12 /* !! */ ).calcInt_532((Animal)var25_11);
            }
        }
        3414226974609569110L ^ var2_2;
        v3 = 36;
        if (var4_3 != 0) {
            if (v2 >= v3) {
                return (boolean)(4 ^ 5);
            }
            v2 = 0;
            v3 = 1;
        }
        return (boolean)v2;
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x428E5A7CBA66L;
        this.int2LongMap.int2LongEntrySet().removeIf(entry -> {
            long l = longValue ^ 0x3B1BAEE4266CL;
            int n = AutoEat.getInt_74();
            long cfr_ignored_1 = 0x86ECAB4BF68C685L ^ l;
            long l2 = System.currentTimeMillis() - entry.getLongValue() - 301000L;
            long l3 = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
            if (n != 0) {
                if (l3 > 0) {
                    return (4 ^ 5) != 0;
                }
                l3 = 0;
            }
            return (boolean)l3;
        });
        this.int2LongMap_1.clear();
        Object var4_2 = null;
        PlayerInputUtil3 playerInputUtil3 = this;
        playerInputUtil3.Animal = var4_2;
        this.intValue = -1;
    }

    private int calcInt_532(Animal object) {
        Object playerInputUtil32;
        long l = longValue ^ 0x4D2C6F4DA926L;
        PlayerInputUtil3 playerInputUtil3 = playerInputUtil32;
        playerInputUtil32 = object;
        object = playerInputUtil3;
        boolean bl = 2 ^ 3;
        return InventoryUtils.findItem(arg_0 -> ((Animal)playerInputUtil32).method_6481(arg_0), bl, bl);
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
                                PlayerInputUtil3.longValue = VectorUtil.calcUtil3_2(-928085736701915097L, 7082588718329391106L, MethodHandles.lookup().lookupClass()).calcLong_10(189010858221989L);
                                PlayerInputUtil3.listOfObject = new Object[130];
                                PlayerInputUtil3.listOfString_2 = new String[130];
                                PlayerInputUtil3.doVoid_476();
                                PlayerInputUtil3.map = new HashMap<K, V>(13);
                                var22 = PlayerInputUtil3.longValue ^ 95210408989205L;
                                var24_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                v0 = SecretKeyFactory.getInstance("DES");
                                v1 = new byte[8];
                                v2 = v1;
                                v1[0] = (byte)(var22 >>> 56);
                                for (var25_2 = 1; var25_2 < 8; ++var25_2) {
                                    v2 = v2;
                                    v2[var25_2] = (byte)(var22 << var25_2 * 8 >>> 56);
                                }
                                var24_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                                var31_3 = new String[11];
                                var29_4 = 0;
                                var28_5 = "\u0095\bd\r\u008b?\u00f3y=\u0087\u00dc\u00cb\u00ec~\f\u00e2\u00a8\u00f5\u00da^\u0014\u008f\u00fe\u00eb(a8'5^\u00a2\u00d0\u00eb\u00ce\u00de\u0002\u0006\u00e6\u0014\u0088a\u00d9p\u00cd\u00f7'\u00d2\u0014\u00c7\u001c\u00c7o\u0082\u00fd}\u00c6bd\u001a\u00a5\u00f2\u0091\u00af\u00d1\u00e9\u0010\u0002l\u0000\u0006@)\u001c?\u00c6\u00e7\u00e5/\u0001\u0087,uP\u0097\u0011\u00ab0\u00b9\u00a1Uh*\u0089\u009f\u0001-\u00c6\u00cb\r\u00a8;\u008c<@\u00aeR\u0083\u0096;\u0086g\u00da!\u00b5\u00a0\t\u00fe\u0088.\u0000\u00c4\u00b2q\u00a6\u00a0\\\\\n^\u00cf\u009c\u0004$\u00bc\u00a4\u00a4\u000fe\u0018^\u00ca|\u00d3\u0099U\u00b5\u00c4\\U<\u0094\u00b2\u00036\u00a6\u00b8>H\u00f1\u001b}\u0081\u00c3P\u007f+\u0082E&\u00c4\u0081\u00b1\u00cfx\u00f5\u008f\u00ef\u00b9*\u00b6\u0094\u009fu\u00e1\u008f\u00b5l\u00ca9<E\u0016\u00b2A6\u00d1S\u008c\f}2\u009aE<\u00d3\u000bs\u00b7*\u00e3\u0019n\u00bf\u00d6\u000fR\u0081\u00ae8\u00a4\u008a\u00b8J\u00ab\u00e4\u0002\u00cf;\u00e6\u00b2\u0018\u00bdE|\u0095\u00caF\u00ff\u0004\u001e\u001c\u00d6\u00c1V\u0010d\u0085z\u00dd\u00ee\u00dae\u00e0?\t]\u00f0\u0098@\u0015\u0005\u0010i\u001c'\u00d3\u008d\u00b6\u00f9t\u00a2t\u000b\u0014\u0093\u00c0V\u00a5 \u0094\u00cb\u000f}\u0007S\u00b4\n\u00d4\u00fa\u00af\u00d66\u0019\u008d\u00e0\u0005\u009d\u0007\u00ec\u0080\u00af\u0013\u001c\u0016mn\u00f9K\u00f0\u00cf\u00cb@\u00bb\u0081\u00df\u0005\u0096\u00f9\u00c0\u00e8\u00bfY\u00d7\u009a?\u00bf\u00eeY\u00fdK\u000f,\u0017\u00aaf\u0085\u00ceW\u00bd*7\u00d3Y,\u0081C\u00f7\u00a1vA-j9^\u0005\u001bJv\u0081\u008d\u00ebi\u0092p\u00af.Z\u00c5\u0014d\u00bb\u00b1\u00b58\u00d9\u00d7";
                                var30_6 = "\u0095\bd\r\u008b?\u00f3y=\u0087\u00dc\u00cb\u00ec~\f\u00e2\u00a8\u00f5\u00da^\u0014\u008f\u00fe\u00eb(a8'5^\u00a2\u00d0\u00eb\u00ce\u00de\u0002\u0006\u00e6\u0014\u0088a\u00d9p\u00cd\u00f7'\u00d2\u0014\u00c7\u001c\u00c7o\u0082\u00fd}\u00c6bd\u001a\u00a5\u00f2\u0091\u00af\u00d1\u00e9\u0010\u0002l\u0000\u0006@)\u001c?\u00c6\u00e7\u00e5/\u0001\u0087,uP\u0097\u0011\u00ab0\u00b9\u00a1Uh*\u0089\u009f\u0001-\u00c6\u00cb\r\u00a8;\u008c<@\u00aeR\u0083\u0096;\u0086g\u00da!\u00b5\u00a0\t\u00fe\u0088.\u0000\u00c4\u00b2q\u00a6\u00a0\\\\\n^\u00cf\u009c\u0004$\u00bc\u00a4\u00a4\u000fe\u0018^\u00ca|\u00d3\u0099U\u00b5\u00c4\\U<\u0094\u00b2\u00036\u00a6\u00b8>H\u00f1\u001b}\u0081\u00c3P\u007f+\u0082E&\u00c4\u0081\u00b1\u00cfx\u00f5\u008f\u00ef\u00b9*\u00b6\u0094\u009fu\u00e1\u008f\u00b5l\u00ca9<E\u0016\u00b2A6\u00d1S\u008c\f}2\u009aE<\u00d3\u000bs\u00b7*\u00e3\u0019n\u00bf\u00d6\u000fR\u0081\u00ae8\u00a4\u008a\u00b8J\u00ab\u00e4\u0002\u00cf;\u00e6\u00b2\u0018\u00bdE|\u0095\u00caF\u00ff\u0004\u001e\u001c\u00d6\u00c1V\u0010d\u0085z\u00dd\u00ee\u00dae\u00e0?\t]\u00f0\u0098@\u0015\u0005\u0010i\u001c'\u00d3\u008d\u00b6\u00f9t\u00a2t\u000b\u0014\u0093\u00c0V\u00a5 \u0094\u00cb\u000f}\u0007S\u00b4\n\u00d4\u00fa\u00af\u00d66\u0019\u008d\u00e0\u0005\u009d\u0007\u00ec\u0080\u00af\u0013\u001c\u0016mn\u00f9K\u00f0\u00cf\u00cb@\u00bb\u0081\u00df\u0005\u0096\u00f9\u00c0\u00e8\u00bfY\u00d7\u009a?\u00bf\u00eeY\u00fdK\u000f,\u0017\u00aaf\u0085\u00ceW\u00bd*7\u00d3Y,\u0081C\u00f7\u00a1vA-j9^\u0005\u001bJv\u0081\u008d\u00ebi\u0092p\u00af.Z\u00c5\u0014d\u00bb\u00b1\u00b58\u00d9\u00d7".length();
                                var27_7 = 24;
                                var26_8 = -1;
lbl23:
                                // 2 sources

                                while (true) {
                                    v3 = ++var26_8;
                                    v4 = var28_5.substring(v3, v3 + var27_7);
                                    v5 = -1;
                                    break block21;
                                    break;
                                }
lbl28:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = PlayerInputUtil3.calcString_347(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "\u00a7\u008b\u00e8\u00b5q\u00c7\u00fb\\\u00c4\u0086.6\u00e4\u00dc\u00f2>\u0010\u001aW\u00d7\u0015\u00cf\u00d3\u00fd\u00d0\u00a9\u00fb\u008egOj\u00f0v";
                                    var30_6 = "\u00a7\u008b\u00e8\u00b5q\u00c7\u00fb\\\u00c4\u0086.6\u00e4\u00dc\u00f2>\u0010\u001aW\u00d7\u0015\u00cf\u00d3\u00fd\u00d0\u00a9\u00fb\u008egOj\u00f0v".length();
                                    var27_7 = 16;
                                    var26_8 = -1;
lbl37:
                                    // 2 sources

                                    while (true) {
                                        v6 = ++var26_8;
                                        v4 = var28_5.substring(v6, v6 + var27_7);
                                        v5 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl42:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = PlayerInputUtil3.calcString_347(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var32_9 = var24_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                        PlayerInputUtil3.listOfString = var31_3;
                        PlayerInputUtil3.listOfString_1 = new String[11];
                        PlayerInputUtil3.map_1 = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        v7 = SecretKeyFactory.getInstance("DES");
                        v8 = new byte[8];
                        v9 = v8;
                        v8[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            v9 = v9;
                            v9[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[7];
                        var14_13 = 0;
                        var15_14 = "\t\u0089\u0082\u00fd\u0007<\u0016\u00e2\u00ea\u00a5x>\u00f3\b\u00e07\u0098>\u00cc\u00ff\u0095\u0010\u00c0V\u00ef\t\u00aa{\u0005\u00e1\u00f5\u00e6\u0081-Q\t\u00bc\u00df\u00e5$";
                        var16_15 = "\t\u0089\u0082\u00fd\u0007<\u0016\u00e2\u00ea\u00a5x>\u00f3\b\u00e07\u0098>\u00cc\u00ff\u0095\u0010\u00c0V\u00ef\t\u00aa{\u0005\u00e1\u00f5\u00e6\u0081-Q\t\u00bc\u00df\u00e5$".length();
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
lbl81:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "\u00c3\u00d7f\u0099/\u00f9\u0097\u0015\u0005\u00ceh\u00f1S\u0091\u00d4\u00b0";
                            var16_15 = "\u00c3\u00d7f\u0099/\u00f9\u0097\u0015\u0005\u00ceh\u00f1S\u0091\u00d4\u00b0".length();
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
lbl94:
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
lbl107:
                        // 1 sources

                        ** continue;
                    }
                }
                PlayerInputUtil3.listOfLong = var17_12;
                PlayerInputUtil3.listOfInteger = new Integer[7];
                PlayerInputUtil3.map_2 = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[3];
                var3_23 = 0;
                var4_24 = "\u001c\u008dx\u0006n5|\u0019\u0081\u00d0\u00caW\u00f7\u00ab\u00b9K\u00a4\u00f7<L,\u00ba\u008a\u00f3";
                var5_25 = "\u001c\u008dx\u0006n5|\u0019\u0081\u00d0\u00caW\u00f7\u00ab\u00b9K\u00a4\u00f7<L,\u00ba\u008a\u00f3".length();
                var2_26 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl129:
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
        PlayerInputUtil3.listOfLong_1 = var6_22;
        PlayerInputUtil3.listOfLong_2 = new Long[3];
        PlayerInputUtil3.listOfString[6] = "\u00af\u009e\u00e5\u00e1y\u00c3\u00e8\u00da";
        PlayerInputUtil3.listOfString[7] = "m\u00c8\u00ec\u00dfe\u00b3\u00b6\u00f5\u00cbM}\u00dd\u009e8\u00ccs";
        PlayerInputUtil3.listOfString_2[6] = "java/lang/Boolean";
        PlayerInputUtil3.listOfString_2[8] = "java/lang/Integer";
        PlayerInputUtil3.listOfString_2[10] = "java/lang/Float";
        PlayerInputUtil3.listOfString_2[13] = "java/lang/Void";
        PlayerInputUtil3.listOfString_2[27] = "java/lang/Long";
        PlayerInputUtil3.listOfString_2[32] = "java/lang/Byte";
    }

    private static IdentifierException calcclass_151_224(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_347(byte[] byArray) {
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

    private static String calcString_348(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x24D;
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
            PlayerInputUtil3.listOfString_1[n2] = PlayerInputUtil3.calcString_347(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_541(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerInputUtil3.calcString_348(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_596(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_533(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x194A;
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
            PlayerInputUtil3.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_534(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PlayerInputUtil3.calcInt_533(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_597(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_24(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x45DD;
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
            PlayerInputUtil3.listOfLong_2[n2] = l4;
        }
        return listOfLong_2[n2];
    }

    private static long calcLong_25(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = PlayerInputUtil3.calcLong_24(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_598(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_535(long l, long l2) {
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
            case 0 -> 56;
            case 1 -> 24;
            case 2 -> 6;
            case 3 -> 49;
            case 4 -> 55;
            case 5 -> 26;
            case 6 -> 23;
            case 7 -> 50;
            case 8 -> 28;
            case 9 -> 1;
            case 10 -> 31;
            case 11 -> 12;
            case 12 -> 34;
            case 13 -> 61;
            case 14 -> 14;
            case 15 -> 60;
            case 16 -> 20;
            case 17 -> 5;
            case 18 -> 4;
            case 19 -> 30;
            case 20 -> 0;
            case 21 -> 57;
            case 22 -> 36;
            case 23 -> 47;
            case 24 -> 43;
            case 25 -> 42;
            case 26 -> 38;
            case 27 -> 15;
            case 28 -> 33;
            case 29 -> 53;
            case 30 -> 17;
            case 31 -> 18;
            case 32 -> 58;
            case 33 -> 62;
            case 34 -> 59;
            case 35 -> 16;
            case 36 -> 21;
            case 37 -> 13;
            case 38 -> 44;
            case 39 -> 27;
            case 40 -> 63;
            case 41 -> 22;
            case 42 -> 8;
            case 43 -> 54;
            case 44 -> 29;
            case 45 -> 19;
            case 46 -> 32;
            case 47 -> 41;
            case 48 -> 9;
            case 49 -> 39;
            case 50 -> 7;
            case 51 -> 45;
            case 52 -> 2;
            case 53 -> 37;
            case 54 -> 35;
            case 55 -> 11;
            case 56 -> 10;
            case 57 -> 3;
            case 58 -> 48;
            case 59 -> 51;
            case 60 -> 46;
            case 61 -> 52;
            case 62 -> 25;
            default -> 40;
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
        PlayerInputUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_476() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0002=6\u0011Yj\u001e'4MC~\u000e$\u007f\\Dm\ba\"Z_k\u0004!6\u0011xz\u0019;8QL";
        objectArray[1] = "\u001eThT\u000fL\u0015[y\u001bnB\u001eP}A";
        objectArray[2] = "Do\u0015\u0005]\u007fXu\u0017YGkHv\\HCcNs\u0006\u0005Fg[q\\\u0175";
        objectArray[3] = "\u0018\u001b(\u0016\u0005f\u0004\u0001*J\u001fr\u0014\u0002a[\u0018a\u0012G<]\u0003g\u001e\u0007(\u00165|\u0018\u0005*Y\u0019@\u0012\u001d;Q\u0019t";
        objectArray[4] = "5@4\u0016w|5@#J{s/\u000b#T{f(zq\r+";
        objectArray[5] = "8/tmsM3 e\"\u001fN=\"gm3";
        objectArray[6] = Boolean.TYPE;
        PlayerInputUtil3.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "!6\u000b$i8=,\txs,-/Biw$+*\u0018$r >(B\u0212";
        objectArray[8] = Integer.TYPE;
        PlayerInputUtil3.listOfString_2[8] = "java/lang/Integer";
        objectArray[9] = "\u0013d\u00009Q~\u0018k\u0011v9~\u0016d\u0002";
        objectArray[10] = Float.TYPE;
        PlayerInputUtil3.listOfString_2[10] = "java/lang/Float";
        objectArray[11] = "\u0011~\u0005>Xg\rd\u0007bBs\u001dgLsE`\u001b\"\u0011u^f\u0017b\u0005>dg\u0013n\u0007byw\nx\u000b~M";
        objectArray[12] = ",\u001f|M98\u0005&`W;d\u001f2pTpu\u0018!v\u0011-s\u0003'zQ98$6gK7x\u0010h";
        objectArray[13] = Void.TYPE;
        PlayerInputUtil3.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "\ry]\\\u0016\u0005\u0006vL\u0013q\u0007\u0013}LXJ";
        objectArray[15] = "k1;QAvw+9\r[bg(r\u001c_ja-(QRsmm)\u000bZowm3\u001dYfg7/Qcoe:9\rzmt6(";
        objectArray[16] = "L\u00044\u0015TUG\u000b%Z)MT\f,\u0013";
        objectArray[17] = "D\u0004Uo\u001c^Z\fO T^@\u0006Wg]E\u0000'La^NO\u000bp{B[B\fF|";
        objectArray[18] = "5dk$a\u0004)~ix{\u00109}\"i\u007f\u0018?xx$r\u000138jor\u0005/di$~\u001e>c`o=<5ryfv";
        objectArray[19] = "kVZXx\u0014BoFBzHX{VA1Y_hP\u0004l_Dn\\Dx\u0014c\u007fA^vTW!";
        objectArray[20] = "19#yn\b-#!%t\u001c= j4p\u0014;%0y}\r7e\"2}\t+9!yq\u0012:>(2201/1;y>??!0s\u000f'";
        objectArray[21] = "(\u001f3\u000bC^(\u001f$WOQ2T$IOD5%v\u0011\u001c\u000e";
        objectArray[22] = "\u0014T\u001a7*\u001a\u0010I\u001a&7\u001aSFU10\u0006\tIXl-\u001d\tS\u001a\u000b*\u0007Ol[,#>\u001cP";
        objectArray[23] = "`zJD\u0001>dgJU\u001c>'h\u0005B\u001b\"}g\b\u001f\u00005ck\u0007E\u001cyFl\u000eT\f#Zk\u0010";
        objectArray[24] = "\u0004\u0004|\u0015f\u001e\u001a\ffZ.\u001e\u0000\u0006~\u001d'\u0005@5x\u0011,\u0002\r\u0004~\u0011";
        objectArray[25] = "Mim\u0016h\u0014MizJd\u001bW\"zTd\u000ePS(\f0L";
        objectArray[26] = "E:\">D\u001bN53q9\u000e\\/12";
        objectArray[27] = Long.TYPE;
        PlayerInputUtil3.listOfString_2[27] = "java/lang/Long";
        objectArray[28] = "\u0002#{myA\u001e9y1cU\u000e:2 g]\b?hmjD\u0004\u007f} hQ\u001e\"s1x\u001a\u001d0\u007f(n@C\u0018Q*s]\u0003\u0012p*nZ\u00193s6eP(?h*\u007fM('y-\u007fd\f2w&\u007f";
        objectArray[29] = "\u000b^82R\u0006\u0017D:nH\u0012\u0007Gq\u007fL\u001a\u0001B+2A\u0003\r\u0002:jE\u001d\u0010_qrE\u0007\u0013C-w\u000e6\u0012I1hp\u0012\u0007G:h";
        objectArray[30] = "\u007fH1\u007f\u0005k\u007fH&#\tde\u0003&=\tqbrwdQ4";
        objectArray[31] = "fQNY\u0003jfQY\u0005\u000fe|\u001aY\u001b\u000fp{k\bAX0";
        objectArray[32] = Byte.TYPE;
        PlayerInputUtil3.listOfString_2[32] = "java/lang/Byte";
        objectArray[33] = "u{\fCw*ks\u0016\f\u0014>o";
        objectArray[34] = "\u00173D#s&\t;^l\u001e<\u0011>W!):\u0012<";
        objectArray[35] = "\u0002@](cU\u001cHGg\u0001I\u001bU";
        objectArray[36] = "k|\u0003\u0010=^k|\u0014L1Qq7\u0014R1DvFD\u000f`";
        objectArray[37] = "dQ\u000f\\3MdQ\u0018\u0000?B~\u001a\u0018\u001e?WykLFh";
        objectArray[38] = "\u0017RQmD$\tZK\"\f$\u0013PSe\u0005?SuRb\t%\u0014\\I";
        objectArray[39] = "\u000b+:UCG\u0015# \u001a$F\u00048-@\u0002@";
        objectArray[40] = "PB\u0003la\u0019LX\u00010{\r\\[J!\u007f\u0005Z^\u0010l\u0455";
        objectArray[41] = ".a\u0014NS:.a\u0003\u0012_54*\u0003\f_ 3[QR\u0007d";
        objectArray[42] = "Nn)\bzSNn>Tv\\T%>JvISTl\u0014.\u0003";
        objectArray[43] = "\u0004\u000fy+\u0000x\u0018\u0015{w\u001al\b\u00160f\u001ed\u000e\u0013j+\u0013}\u0002Skq\u001ba\u0018SIj\u0000a\u000f(jl\u001e~";
        objectArray[44] = "Fw?dJ@Zm=8PTJnv)T\\Lk,dYE@+\u001f&WWHi+";
        objectArray[45] = "63xj8o*)z6\"{:*1'&s</kj+j0oz2/t-213%h5%1\u0001<\u007f75Z*>s-8";
        objectArray[46] = "@s|jQ?\\i~6K+Lj5'L8J/n0J&\\/O-N/]";
        objectArray[47] = "=8S2w6!\"Qnm\"1!\u001a\u007fi*7$@2d3;dAhl/!d}rs&<>[n|\u0016&#Xo";
        objectArray[48] = "\u0007uE\u0019\u000f\u001b\u001boGE\u0015\u000f\u000bl\fT\u0011\u0007\riV\u0019\u001c\u001e\u0001)QN\u000e\u001a\rj\f~/\u0001\u001cfV^\u0012\u0000%fLV\u001a\u000b\u001a";
        objectArray[49] = "\u0017^5\rO\u0004\u000bD7QU\u0010\u001bG|@Q\u0018\u001dB&\r\\\u0001\u0011\u0002\u0000VN\u0019\u001d^\u001aB^\u001a9|\u001b";
        objectArray[50] = "\u00195`\u0006\u0019^\u00195wZ\u0015Q\u0003~wD\u0015D\u0004\u000f%\u001aB\u000f";
        objectArray[51] = "i8dz/Tu\"f&5@e!-71Hc$wz\u0097";
        objectArray[52] = "{i|]|u\u007ft|Lau<{3[fift>\u0006{rfn|a|h Q=FuQsmvm|h`d";
        objectArray[53] = "\u000e\u007frKpo\u0010wh\u0004\u0011x\u000e{g^-";
        objectArray[54] = "]\u0007c.Z}E\u001dp\u0017Z/P9g}h.@\u001e{q\\8<\u000eys\u000b;\f[tsKC\r\u0000&~\n!BY!(3";
        objectArray[55] = "s\u0004eT\u001954\u0010gN%\u046dJ\u0011%T\u001e`4\u001e&T\u0018";
        objectArray[56] = ".\u000e=Q<\u0003#\u0004,K\u0007\u0003.\u00031A@\u0013GYrG7\u0013,\u0015\"Oi}.\u000e=Q<\u0003#\u0004,K\u0007";
        objectArray[57] = "\u001d\u0001\u007frc\u0001\u0005\u001blKeR\u0000:o/wR|]:6uM\u001a\u0000|:g?";
        objectArray[58] = "\u0000)=\u000e\u0014P\r)h\u001d{Ci82\u0006\u0015\u001f\u000e(mF\u001do\u0003lv\u0012\u000b\b\u001336\u001a{";
        objectArray[59] = "~t*Q6\u00189`(K\n\u000bG5mHq\u0013<>nIk";
        objectArray[60] = ",$kw\u0004\u001c+&!!}\\*->\u001bC\u0019 o=p\u000fI(1S";
        objectArray[61] = "?B\u001e9\u0001q<D\f9ld1W:6\u0007h1Wb<\u0011vm\u001a\u0002;\fy`+";
        objectArray[62] = "LH=\u0002Fk\b]2N%u^P\u0012\u0019YdZV\t\u001aBr3\u0012l\u0015\u0015`X^<\u001dK\u000e\u0002Nn\u0017\u001clM\u0017iA%";
        objectArray[63] = "/?\u0003\u0016Pj <\u0003\u0010nq,{\u001aJ\u0002C\u007f>B\u001cn($f@H\u0004,;~J-";
        objectArray[64] = "a\u0015\u000b>ga0\u0014\n#\u0016\u0149\\AO'&c7\r\u001f/x\r";
        objectArray[65] = "#/bsLO57|,|\u0019 )\u0019\"B\u001d};rn\u0012\u0015#U{v\u0007\r7$\u007fl\u0011\u0013M";
        objectArray[66] = "Ag\u001a\u001dx+\u0003 \u000eX\t{\u001a8\u0003L`w#6\u0003\\d\u0011A:\u0006\u001bl{E%\u001e\u0011\t";
        objectArray[67] = "dEu([}#Qw2g\u03aa]\u00003:Wx6Lc2\t";
        objectArray[68] = "CA\u001aTMcUY\u0004\u000b}1IV\bA}kO\u0007\b\u0002\u001f$\u0016\u0000^;";
        objectArray[69] = "D$m\t-'C&'_T}_2/\f({Y_/\tmpGb)\u00148-#";
        objectArray[70] = "\u001fJO\u0012U&XT@\b;;\u000eF`\u000fG5\u001f[@\u0012`3\u0019F@\u0005;/\u001d[R\u0011]?SA\u001ci\\/[VTR[-\u0011\u0000-";
        objectArray[71] = "\u001cA{S\u0010e[UyI,\u022c%\u000ba\u0016E7GD8\u0011\u0013\u000e";
        objectArray[72] = "v\u0019B\u0003\\ y\u001aB\u0005b;u][_\u000e\t&\u001d\u000b\u0002bb}@\u0001]\bfbX\u000b8";
        objectArray[73] = "\u001aU/\u0006\u0011S\u001aVv\u001ac23 B99j\u001aU/\u0006\u0011S\u001aVv\u001a";
        objectArray[74] = "\u001d(]kG9\rfG%?:\u000b*\\sS\b[h\u0006$?aX=\fzT-\b5R\u0014";
        objectArray[75] = "7S!I1\u00140[wQN\u00178M\u0003W2\u0019)@\u000f]NFkZ~_%\n;R 1";
        objectArray[76] = "b\n\bP\u0010\u0012 \u0007\u0010T\u007fW}\u0013\u0017O'Bg\u0003\u0019X\u007f\u0015\"\u0013DZ\u0014Yr\u001b\u001a4CN}B\u0011^GQeHt";
        objectArray[77] = "$F1N\u001c=cR3T \u045c\u001dSqN\u001bhc\\rN\u001dV!X(\rE<%G0\u0007 ";
        objectArray[78] = "1\u001d[\u0002Teh\u001d\u0005\u001c7y>\u0019D\u001eL\u00071\u0001HNIl+\r\u0005\r7";
        objectArray[79] = "D\r}_\u0006n\tR\u007f\u001eirWYuK>!\u0006\r)'\u001b%ZL~UVzX\r";
        objectArray[80] = "\u0013=A\b]\u0000\u0005%_WmA\u0000;:YSRM)Q\u0015\u0003Z\u0013GX\r\u0016B\u00076\\\u0017\u0000\\}%P\u001c\u0016C\f!J\n\b9";
        objectArray[81] = "}+x 4sk3f\u007f\u00040~4d1iJ-oh\u007fj!a?`!\u0004(y*x5u,c<fO";
        objectArray[82] = "\u001d[rQs\u001d\u0012\u001e=\u001cM\u0472oY=M2Y\tIsW|!\u001d\u001b/T\"SPD-\u0015M\u001d\nCyI'\u0019\u0015[s,";
        objectArray[83] = "d;\u0012b:9&|\u0006'K}1g\u00123\fmX?\n?qf2;\u0015'{\u0003d;\u0012b:9&|\u0006'K";
        objectArray[84] = "/\n\u0017_I6h\u001e\u0015Eu$\u0016A\u0006\u0016\u0019lx\u0013\u0011GO";
        objectArray[85] = "\"\\\\lXpo\u0003^-7l1\bTx`?`]\u0000\u0014E;<\u001d_f\bd>\\";
        objectArray[86] = "gf953\u0017he93\r\fd\" ia>4n~2\r\u0015go&>k\fj& \u000e";
        objectArray[87] = "=8Nh*S8*\u0011:WY?3M):b<VE0>C3hPk%ERjO6mF8nP.g#";
        objectArray[88] = ":-4\u001f\u001ba6 #\u001bu:1\u000e!A\u0016:,%\u000fZu 4+9^\u00130z1w&I>+p#LM!3zF";
        objectArray[89] = "R\u0002K\u0007p\u001b\u0015\u0016I\u001dL\u02e9k\u0017\u000b\u0007wN\u0015\u0018\b\u0007qpW\u001cRD)\u001aS\u0003JNL";
        objectArray[90] = "XnTqD;\u001aqNa?1\u0002lLfa6\u0002vH\u001a\u0000d\u000bn\u001d\u007fN<\u001af%";
        objectArray[91] = "Ty\ft{<\u001f/\u0001g:\f\u0002,\u001e[%j\u0002\u001f\u000b{?am#\bd9v\u001c'\u0012r'\f";
        objectArray[92] = "M>\u0013*\u00064\n*\u00110:\u03d1t+S*\u0001a\n$P*\u0007_J{\u0000cT4\u0006+\b=:";
        objectArray[93] = "}*f'vx9?ik\u0015sc(e\u001aipgNf<|}cpsgg{\u0002rl:/xhvs\"%\u001d>+hapw:4pk\u0015#<%95~ol-g[";
        objectArray[94] = "\u0012\u0014\u001dF\t#U\u0000\u001f\\5\u048a+_\f\u000fYyE\r\u001b^\u000f";
        objectArray[95] = "1%I-_y>&I+ab2aPq\rPa!\u000f'a;:|\ns\u000b?%d\u0000\u0016";
        objectArray[96] = ">\t\u000fXc8jP\u0006EqY}\\\u0006J}#jw\u0018QZ$cU\u007f\u000e $xC\u0019Sf(j1F\u000ba&uW\u001bMm4\u0007";
        objectArray[97] = ":d\u0012b\u0002M9g\u0007w<K)x4`@E8uy}BE;|\u001fm\f_u\u0004";
        objectArray[98] = "[*N4L\u0002\u001c>L.p\u038ab/D1\u0014\u0006[mI)\u0010";
        objectArray[99] = "0\u0019\u00029$~1\u0019XuX})MVi\u000f*w\u001a\u000e\u0005 oyR]=bh9[";
        objectArray[100] = "h$'LVD1$yR5Mi!=@IKO*\fWNKh8E\u0004\t[q6#YOWcD<E\u000fE|9~M\bM\u000e}y@JTh ?LX&";
        objectArray[101] = ")2n7\r\u0014//;jiO>.+[P\u0015.!%=\rS\"3W";
        objectArray[102] = "wZA\u0000R)aB__b{~FF\u0006\u0003vbcW\u001eb.'K\n\u0001\tbwCTo^ux\u001a_\u0005Zj`\u0010:";
        objectArray[103] = "pR5+Mk|_\"/#,xY.nN\u000bgI.nB6f5<lB.xS,\"X`\u0000\u0004%.JhbK|)\u001cQ";
        objectArray[104] = "I\b\\8xEN\n\u0016n\u0001\u001fU>\u0001,}\u000f.O\u00015;\u001bDK\u001e-1~";
        objectArray[105] = "Sr!.\u0007&^x04<9\\g\u000e:X%W\u001bnmWhTp\"=_6:";
        objectArray[106] = "Wnk!\u001cU\u0010zi; \u0248n/,8[^\u0015$/9A";
        objectArray[107] = "4]azl\u0012>Ur0\u0006\u0016=Qc-j$i\u0014?u>s5Fa)t\u001c?Pzq\u0006";
        objectArray[108] = "X\u001fR=IKS\u001cS')K\u000f\\l'RQ\bAV'UAbK\u000e}\u0016K\u0003E];X0X\u001fR=IKS\u001cS')";
        objectArray[109] = "YF8rf(CJu1\u0018\"CW3&d$E:3#!/[\u00075>tr?";
        objectArray[110] = "6&R6\f\f=g\u0006htO00]w\bX'\u0004Qp\bT;0G\f\u0018V9gD<M[9'<=\u0016\t4f^rO\u000eb_";
        objectArray[111] = ";XS\u0006Rc)XQ\r-`'I6QQf6T\u000bPhf,\\\u0003[W\u000f:R\u001e\u000fC56_\t\u000b-";
        objectArray[112] = "# #g1{d4!}\r\u0190\u001a5!eb ##9{=";
        objectArray[113] = "#Qo\u000b\u001f]%L:V{\u00000F\u0010\n\u000b\u001cY\u00013\u0006A\u00053\u0005,\u001eK`";
        objectArray[114] = "c\u0000\u001e\u0014\u0002\u00152\u0001\u001f\ts\u03b3^TZ\rC\u00175\u0018\n\u0005\u001dy";
        objectArray[115] = "\u0003>QgB\u0007A3Ic-D\u00107@\u007f-\u000f\u001fpD:O@Fw\u0012\u0003";
        objectArray[116] = "d\u000b^`\f &\u0014Dpw:3\nRf0*ZQ\u0014f\u0012|?\u001fLw\u001aDd\u000b^`\f &\u0014Dpw";
        objectArray[117] = "dfsm[oti#4?ii|rcS[:9\"=?0aa(aU4~y\"\u0004";
        objectArray[118] = "wTN)\f$0@L30\u008eNAL+_\u007fwWT5\u0000";
        objectArray[119] = "\u0019\u001fHM)Y\u0014HOFU^\u0005\\NK3I$GQK\u0010T\u001cBU]UW\u0012]O\\$S\bKQ&";
        objectArray[120] = "\u000eWn-\u0015q\tU${l#\u0005@VxP7\u0016^0%\u0016;\u0004,j$\rp\fFn;\u0015zi";
        objectArray[121] = "}\u0016\r.K%:\u0002\u000f4w\u01d3DWJ7\f.?\\I6\u0016";
        objectArray[122] = "\u0015I\u0016oW\u0015Q\\\u0019#4\u001f\u0007Q\"~P\u001d\u0001Q\u0014\u007ft\u0017\u0016G\u0010io\u0014\rQy-\n\u001bZC\u0012aZ\u0013\u0004-";
        objectArray[123] = "OK\u001a\u0011h+@H\u001a\u0017V0L\u000f\u0003M:\u0002\u001cMY\u001aVk\u001f\u0018SD='O\u0010\r*";
        objectArray[124] = "'a}l \r`u\u007fv\u001c\u000f\u001e!kz!\tcjnz|f%tj(s\u001bnqju\u001c";
        objectArray[125] = "\rf\u001e>=-\ndThDy\u0007ah3>m\u0016\u001d\u001fn9i\u0018{B(5{j";
        objectArray[126] = "vi\u007f\u0012\u001dFul#\u0015r\u01d8\ry`\u0011\r\u000eki.\u000bCv29s\u0015J\u0013|ab\u001dr";
        objectArray[127] = "YQIm+ OIW2\u001bxQW\bF|\u007fXfT~ahlFN\u0002twS\u0014Orqe\fF2";
        objectArray[128] = "\u0013d\u0002\u001d\n\\Tp\u0000\u00076|*%E\u0004MWQ.F\u0005W";
        Object[] objectArray2 = objectArray;
        objectArray[129] = "\u001cB\u0010\u001b^\u0019ZFF\u00159\u0000\n;T^\tY\u001dVU^S\u0015";
    }

    private static Class calcClass_421(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerInputUtil3.calcInt_535(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerInputUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1263(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1264(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1265(long l, long l2) {
        int n = PlayerInputUtil3.calcInt_535(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerInputUtil3.calcClass_421(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerInputUtil3.calcClass_421(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerInputUtil3.calcField_1263(clazz3, string2, clazz2)) != null) {
                    PlayerInputUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerInputUtil3.calcField_1264(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerInputUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerInputUtil3.calcClass_421(115267134219206L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1263(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1264(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1265(long l, long l2) {
        int n = PlayerInputUtil3.calcInt_535(l, l2);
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
                clazz3 = PlayerInputUtil3.calcClass_421(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerInputUtil3.calcClass_421(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerInputUtil3.calcMethod_1263(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerInputUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerInputUtil3.calcClass_421(115267134219206L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerInputUtil3.calcMethod_1264(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerInputUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerInputUtil3.calcClass_421(115267134219206L, 0L);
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

    private static MethodHandle calcMethodHandle_421(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'l' || c == 'P' || c == 'c' || c == 'w') {
                field = PlayerInputUtil3.calcField_1265(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerInputUtil3.calcMethod_1265(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_542(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerInputUtil3.calcMethodHandle_421(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_599(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerInputUtil3.class, "calcObject_541", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerInputUtil3.class, "calcInt_534", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(PlayerInputUtil3.class, "calcLong_25", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(PlayerInputUtil3.class, "calcObject_542", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

