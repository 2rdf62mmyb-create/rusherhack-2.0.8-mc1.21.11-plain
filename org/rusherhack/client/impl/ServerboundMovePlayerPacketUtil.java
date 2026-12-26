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
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.Set;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.packet.IMixinClientboundExplodePacket;
import org.rusherhack.client.api.accessors.packet.IMixinClientboundSetEntityMotionPacket;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.StringBufferUtil27;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VelocityMode;
import org.rusherhack.client.impl.events.game.Event2;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ServerboundMovePlayerPacketUtil
extends ToggleableModule {
    private int intValue;
    private ServerboundMovePlayerPacket ServerboundMovePlayerPacket;
    private boolean boolValue;
    private final Timer timer;
    private final Set<ServerboundPongPacket> set;
    private boolean boolValue_1;
    private final NumberSetting<Integer> numberSetting;
    private final NumberSetting<Integer> numberSetting_1;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Integer> numberSetting_2;
    private int intValue_1;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final NumberSetting<Integer> numberSetting_3;
    private final Queue<ClientboundPingPacket> queue;
    private final EnumSetting<VelocityMode> enumSetting;
    private boolean boolValue_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getMetadata() {
        long l;
        block3: {
            EnumSetting<VelocityMode> enumSetting;
            block2: {
                l = longValue ^ 0x521661658D08L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                enumSetting = this.enumSetting;
                if (settingArray == null) break block2;
                if (enumSetting.getValue() == VelocityMode.VANILLA) break block3;
                enumSetting = this.enumSetting;
            }
            return enumSetting.getDisplayValue();
        }
        long cfr_ignored_0 = 0x4DC709E755179429L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[3 ^ 3] = this.numberSetting_3.getValue();
        objectArray[2 ^ 3] = this.numberSetting_2.getValue();
        return String.format("H: %s, V: %s", objectArray);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEvent2(Event2 var1_1) {
        var2_2 = ServerboundMovePlayerPacketUtil.longValue ^ 108717486952689L;
        var4_3 = ElytraFly.getSettingArray_18();
        v0 = this;
        this = var1_1;
        var1_1 = v0;
        v1 = ((Boolean)var1_1.booleanSetting_3.getValue()).booleanValue();
        if (var4_3 != null) {
            if (v1 == 0) {
                return;
            }
            v1 = StringBufferUtil27.CONST_3541[this.getWATERENTITYMode().ordinal()];
        }
        switch (v1 ? 1 : 0) {
            case 1: {
                v2 = (Boolean)var1_1.booleanSetting_4.getValue();
                if (var4_3 != null) {
                    if (!v2) break;
                    var5_4 = Globals.Minecraft;
                    var8_5 = var5_4.player;
                    v2 = var8_5.method_6115();
                }
                if (var4_3 == null) ** GOTO lbl25
                if (!v2) ** GOTO lbl32
                var11_6 = Globals.Minecraft;
                var14_7 = var11_6.player;
                var17_8 = ((LivingEntity)var14_7).method_6030();
                v2 = LootParamsUtil.calcBool_172(var17_8);
lbl25:
                // 2 sources

                if (var4_3 == null) ** GOTO lbl30
                if (!v2) ** GOTO lbl32
                var20_9 = Globals.Minecraft;
                var23_10 = var20_9.player;
                v2 = ((Entity)var23_10).method_5721();
lbl30:
                // 2 sources

                if (v2) {
                    return;
                }
lbl32:
                // 4 sources

                this.setCancelled((boolean)(2 ^ 3));
                return;
            }
            case 2: {
                if (!((Boolean)var1_1.booleanSetting_2.getValue()).booleanValue()) break;
                this.setCancelled((boolean)(3 & 5));
                return;
            }
            case 3: {
                v3 /* !! */  = (Boolean)var1_1.booleanSetting_1.getValue();
                if (var4_3 != null) {
                    if (!v3 /* !! */ .booleanValue()) break;
                    v3 /* !! */  = var1_1.enumSetting.getValue();
                }
                if (v3 /* !! */  == VelocityMode.GRIM) break;
                this.setCancelled(3 >> 1);
                break;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe(stage=Stage.PRE, priority=-1000)
    private void setEventPacketSend(EventPacket$Send var1_1) {
        var2_2 = ServerboundMovePlayerPacketUtil.longValue ^ 78879477608986L;
        var4_3 = ElytraFly.getSettingArray_18();
        var6_4 = this;
        switch (((VelocityMode)var6_4.enumSetting.getValue()).ordinal()) {
            case 1: {
                v0 = this = var1_1.getPacket();
                if (var4_3 == null) ** GOTO lbl10
                if (!(v0 instanceof ServerboundMovePlayerPacket)) ** GOTO lbl13
                v0 = this;
lbl10:
                // 2 sources

                var5_5 = (ServerboundMovePlayerPacket)v0;
                if (var4_3 == null) ** GOTO lbl15
                if (!var1_1.isCancelled()) ** GOTO lbl14
lbl13:
                // 2 sources

                return;
lbl14:
                // 1 sources

                var6_4.ServerboundMovePlayerPacket = var5_5;
lbl15:
                // 2 sources

                return;
            }
            case 2: {
                this = var1_1.getPacket();
                v1 = this instanceof ServerboundPongPacket;
                if (var4_3 == null) ** GOTO lbl47
                if (v1 == 0) ** GOTO lbl43
                var5_6 = (ServerboundPongPacket)this;
                v1 = var6_4.intValue;
                if (var4_3 == null) ** GOTO lbl47
                if (v1 != 0) ** GOTO lbl43
                v2 = var6_4.set;
                if (var4_3 != null) {
                    if (v2.contains(var5_6)) {
                        var6_4.set.remove(var5_6);
                        return;
                    }
                    v2 = var6_4.queue.poll();
                }
                v3 = this = (ClientboundPingPacket)v2;
                if (var4_3 == null) ** GOTO lbl46
                if (v3 != null) {
                    var7_7 = new ServerboundPongPacket(this.method_36950());
                    var6_4.set.add(var7_7);
                    var8_8 = Globals.Minecraft;
                    var11_9 = var8_8.player;
                    var15_10 = var7_7;
                    var14_11 = var11_9.connection;
                    ((ClientCommonPacketListenerImpl)var14_11).method_52787((Packet)var15_10);
                }
lbl43:
                // 5 sources

                v4 = var1_1;
                if (var4_3 == null) ** GOTO lbl49
                v3 = v4.getPacket();
lbl46:
                // 2 sources

                v1 = v3 instanceof ServerboundInteractPacket;
lbl47:
                // 3 sources

                if (v1 == 0) break;
                v4 = var1_1;
lbl49:
                // 2 sources

                if (v4.getStage() != Stage.PRE) break;
                v5 = var6_4;
                while ((var5_6 = v5.queue.poll()) != null) {
                    this = new ServerboundPongPacket(var5_6.method_36950());
                    v6 = var6_4;
                    v5 = v6;
                    v6.set.add((ServerboundPongPacket)this);
                    var18_12 = Globals.Minecraft;
                    var21_13 = var18_12.player;
                    var25_15 = this;
                    var24_14 = var21_13.connection;
                    ((ClientCommonPacketListenerImpl)var24_14).method_52787((Packet)var25_15);
                }
                break;
            }
        }
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive object) {
        block3: {
            block2: {
                long l = longValue ^ 0x6CD7EA0254FBL;
                ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil = object2;
                Object object2 = object;
                object = serverboundMovePlayerPacketUtil;
                if (((ServerboundMovePlayerPacketUtil)object).enumSetting.getValue() == VelocityMode.JUMP) break block2;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                if (!((LivingEntity)class_7462).method_6128()) break block3;
            }
            return;
        }
        super.doclass_2596(((EventPacket)object2).getPacket(), (EventPacket$Receive)object2);
    }

    public ServerboundMovePlayerPacketUtil() {
        long l = longValue ^ 0x39F5784999F0L;
        long cfr_ignored_0 = 0xC02F271F4EF0B2EL ^ l;
        long cfr_ignored_1 = 0x617B473BB38F1B4DL ^ l;
        super("Velocity", "Reduces knockback velocity", ModuleCategory.MOVEMENT);
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil = this;
        long cfr_ignored_2 = 0x7F1127C70B30B48CL ^ l;
        this.booleanSetting_3 = new BooleanSetting("Pushing", (2 ^ 3) != 0);
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil2 = this;
        long cfr_ignored_3 = 0x36C81B476B48AFE9L ^ l;
        serverboundMovePlayerPacketUtil.booleanSetting_4 = new BooleanSetting("Entities", (3 & 5) != 0);
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil3 = this;
        long cfr_ignored_4 = 0x6976AA100FF5E160L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Water", 3 >> 1).setVisibility(() -> {
            long l = longValue ^ 0x3E1D18E1FE3CL;
            if (this.enumSetting.getValue() != VelocityMode.GRIM) {
                return (3 & 5) != 0;
            }
            return false;
        });
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil4 = this;
        long cfr_ignored_5 = 0x6A13F33FA5F4A4FDL ^ l;
        serverboundMovePlayerPacketUtil4.booleanSetting_2 = new BooleanSetting("Blocks", 3 >> 1);
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil5 = this;
        long cfr_ignored_6 = 0x22B945DCA386266DL ^ l;
        serverboundMovePlayerPacketUtil4.enumSetting = new EnumSetting<VelocityMode>("Mode", VelocityMode.NEW_GRIM);
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil6 = this;
        long cfr_ignored_7 = 0x2903CFE758221090L ^ l;
        long cfr_ignored_8 = 0x1B76EE89EF54407EL ^ l;
        serverboundMovePlayerPacketUtil5.numberSetting_3 = new NumberSetting<Integer>("Horizontal", 5 >> 3, 3 >> 2, 100).setVisibility(() -> {
            long l = longValue ^ 0x5A954325C543L;
            if (this.enumSetting.getValue() != VelocityMode.JUMP) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil7 = this;
        long cfr_ignored_9 = 0x2A219BE57FCADB06L ^ l;
        long cfr_ignored_10 = 0x4164884FC9148C63L ^ l;
        this.numberSetting_2 = new NumberSetting<Integer>("Vertical", 3 & 4, 5 >> 3, 100).setVisibility(() -> {
            long l = longValue ^ 0x6DA58758B8CCL;
            if (this.enumSetting.getValue() != VelocityMode.JUMP) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil8 = this;
        long cfr_ignored_11 = 0x2F3D49299C12249AL ^ l;
        long cfr_ignored_12 = 0x266E4C3A4FC4D703L ^ l;
        long cfr_ignored_13 = 0x4243984FD5CCA909L ^ l;
        long cfr_ignored_14 = 0x5C5B302BB61B85F1L ^ l;
        this.numberSetting_1 = ((NumberSetting)new NumberSetting<Integer>("TransactionDelay", 50, 10, 200).setVisibility(() -> {
            long l = longValue ^ 0x28D6B42979L;
            if (this.enumSetting.getValue() == VelocityMode.NEW_GRIM) {
                return 3 >> 1;
            }
            return false;
        })).setHidden(3 >> 1);
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil9 = this;
        long cfr_ignored_15 = 0x7383A240E3839982L ^ l;
        long cfr_ignored_16 = 0x4243984FD5CCA909L ^ l;
        long cfr_ignored_17 = 0x217DB7523A90285L ^ l;
        this.numberSetting = ((NumberSetting)new NumberSetting<Integer>("PauseTicks", 10, 5 >> 2, 200).setVisibility(() -> {
            long l = longValue ^ 0x33083E1E282DL;
            if (this.enumSetting.getValue() == VelocityMode.NEW_GRIM) {
                return 3 >> 1;
            }
            return false;
        })).setHidden((4 ^ 5) != 0);
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil10 = this;
        long cfr_ignored_18 = 0x2D2CC8B29D9B5FADL ^ l;
        serverboundMovePlayerPacketUtil10.booleanSetting = new BooleanSetting("Debug", (2 & 5) != 0).setHidden(5 >> 2);
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil11 = this;
        long cfr_ignored_19 = 0x15AD46E1BF5300C6L ^ l;
        serverboundMovePlayerPacketUtil10.booleanSetting_5 = new BooleanSetting("GrimMotionTest", (4 ^ 5) != 0).setHidden((3 & 5) != 0);
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil12 = this;
        serverboundMovePlayerPacketUtil11.queue = new ArrayDeque<ClientboundPingPacket>();
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil13 = this;
        this.set = new HashSet<ServerboundPongPacket>();
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil14 = this;
        this.timer = new Timer();
        String[] stringArray = new String[3];
        long cfr_ignored_20 = 0x72C85C187D7CEDE3L ^ l;
        stringArray[3 & 4] = "AntiKnockback";
        long cfr_ignored_21 = 0x7174DB114BC687F8L ^ l;
        stringArray[3 & 5] = "AntiKB";
        long cfr_ignored_22 = 0x1D3739AF3B6C7022L ^ l;
        stringArray[2] = "NoPush";
        this.addAliases(stringArray);
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.booleanSetting_4;
        settingArray[5 >> 2] = this.booleanSetting_1;
        settingArray[2] = this.booleanSetting_2;
        this.booleanSetting_3.addSubSettings(settingArray);
        long cfr_ignored_23 = 0x4024FA62EEF6C413L ^ l;
        Setting[] settingArray2 = new Setting[8];
        settingArray2[3 >> 2] = this.booleanSetting_3;
        settingArray2[2 ^ 3] = this.enumSetting;
        settingArray2[2] = this.numberSetting_3;
        settingArray2[3] = this.numberSetting_2;
        settingArray2[4] = this.numberSetting_1;
        settingArray2[5] = this.numberSetting;
        long cfr_ignored_24 = 0x789DF73CAD6184E0L ^ l;
        settingArray2[6] = this.booleanSetting;
        long cfr_ignored_25 = 0x67A9B7898EFAA110L ^ l;
        settingArray2[7] = this.booleanSetting_5;
        this.registerSettings(settingArray2);
    }

    @Subscribe(priority=-1000, stage=Stage.ALL)
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block5: {
            block7: {
                Object object2;
                int n;
                long l;
                block6: {
                    Setting[] settingArray;
                    block4: {
                        l = longValue ^ 0x5123097BB2D3L;
                        settingArray = ElytraFly.getSettingArray_18();
                        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil = object3;
                        Object object3 = object;
                        object = serverboundMovePlayerPacketUtil;
                        n = ((EventPlayerUpdate)object3).getStage().equals((Object)Stage.PRE);
                        if (settingArray == null) break block4;
                        if (n == 0) break block5;
                        n = ((ServerboundMovePlayerPacketUtil)object).intValue_1;
                    }
                    if (settingArray == null) break block6;
                    if (n <= 0) break block5;
                    object2 = object;
                    if (settingArray == null) break block7;
                    n = ((Boolean)((ServerboundMovePlayerPacketUtil)object2).booleanSetting.getValue()).booleanValue() ? 1 : 0;
                }
                if (n != 0) {
                    long cfr_ignored_0 = 0x34F091835A550EBL ^ l;
                    ChatUtils.print(System.currentTimeMillis() + " sent 2");
                }
                object2 = object;
            }
            ((ServerboundMovePlayerPacketUtil)object2).intValue_1 -= 4 ^ 5;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doclass_2596(Packet<?> var1_1, EventPacket$Receive var2_2) {
        block75: {
            block80: {
                block81: {
                    block79: {
                        block78: {
                            block77: {
                                block76: {
                                    block74: {
                                        block62: {
                                            block63: {
                                                block73: {
                                                    block72: {
                                                        block71: {
                                                            block69: {
                                                                block70: {
                                                                    block68: {
                                                                        block66: {
                                                                            block67: {
                                                                                block65: {
                                                                                    block64: {
                                                                                        var3_3 = ServerboundMovePlayerPacketUtil.longValue ^ 108067331225130L;
                                                                                        var5_4 = ElytraFly.getSettingArray_18();
                                                                                        v0 = this;
                                                                                        this = var1_1 /* !! */ ;
                                                                                        var1_1 /* !! */  = v0;
                                                                                        if (var1_1 /* !! */ .enumSetting.getValue() == VelocityMode.NEW_GRIM) {
                                                                                            v1 = this instanceof ClientboundPlayerPositionPacket;
                                                                                            if (var5_4 != null) {
                                                                                                if (v1) {
                                                                                                    var1_1 /* !! */ .boolValue_1 = 3 >> 2;
                                                                                                    var1_1 /* !! */ .boolValue_2 = 4 ^ 5;
                                                                                                    var1_1 /* !! */ .timer.reset();
                                                                                                    return;
                                                                                                }
                                                                                                v2 = var1_1 /* !! */ ;
                                                                                                v1 = v2.timer.ticksPassed((Integer)v2.numberSetting.getValue());
                                                                                            }
                                                                                            if (var5_4 != null) {
                                                                                                if (!v1) {
                                                                                                    var1_1 /* !! */ .boolValue_2 = 2 & 5;
                                                                                                    return;
                                                                                                }
                                                                                                v1 = this instanceof ClientboundPingPacket;
                                                                                            }
                                                                                            if (var5_4 != null) {
                                                                                                if (v1) {
                                                                                                    var6_5 = (ClientboundPingPacket)this;
                                                                                                    v3 = var1_1 /* !! */ .boolValue_1;
                                                                                                    if (var5_4 != null) {
                                                                                                        if (v3 != 0) {
                                                                                                            var1_1 /* !! */ .intValue = (Integer)var1_1 /* !! */ .numberSetting_1.getValue();
                                                                                                        }
                                                                                                        v3 = var1_1 /* !! */ .intValue;
                                                                                                    }
                                                                                                    if (var5_4 != null && v3 > 0) {
                                                                                                        v3 = (int)var1_1 /* !! */ .queue.add(var6_5);
                                                                                                        var2_2.setCancelled((boolean)(4 ^ 5));
                                                                                                    }
                                                                                                    return;
                                                                                                } else {
                                                                                                    ** GOTO lbl-1000
                                                                                                }
                                                                                            }
                                                                                        } else lbl-1000:
                                                                                        // 3 sources

                                                                                        {
                                                                                            v1 = this instanceof ClientboundBundlePacket;
                                                                                        }
                                                                                        if (var5_4 != null) {
                                                                                            if (v1) {
                                                                                                var6_6 = (ClientboundBundlePacket)this;
                                                                                                var6_6.method_48324().forEach((Consumer<Packet>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, lambda$processPacket$5(org.rusherhack.client.api.events.network.EventPacket$Receive net.minecraft.network.protocol.Packet ), (Lnet/minecraft/Packet;)V)((ServerboundMovePlayerPacketUtil)var1_1 /* !! */ , (EventPacket$Receive)var2_2));
                                                                                                return;
                                                                                            }
                                                                                            v1 = this instanceof ClientboundSetEntityMotionPacket;
                                                                                        }
                                                                                        if (var5_4 == null) break block62;
                                                                                        if (!v1) break block63;
                                                                                        var6_7 = (ClientboundSetEntityMotionPacket)this;
                                                                                        v4 = var1_1 /* !! */ .boolValue_2;
                                                                                        if (var5_4 == null) break block64;
                                                                                        if (v4 != 0 && var1_1 /* !! */ .enumSetting.getValue() == VelocityMode.NEW_GRIM) break block65;
                                                                                        v5 = var6_7;
                                                                                        if (var5_4 == null) break block66;
                                                                                        v4 = v5.method_11818();
                                                                                    }
                                                                                    var25_9 = Globals.Minecraft;
                                                                                    var28_10 = var25_9.player;
                                                                                    if (v4 == ((Entity)var28_10).method_5628()) break block67;
                                                                                }
                                                                                return;
                                                                            }
                                                                            v5 = var6_7;
                                                                        }
                                                                        var7_11 = (IMixinClientboundSetEntityMotionPacket)v5;
                                                                        v6 = var8_13 = var7_11.getMotion();
                                                                        var9_15 = v6.x;
                                                                        var11_16 = v6.y;
                                                                        var13_17 = v6.z;
                                                                        v7 = (Boolean)var1_1 /* !! */ .booleanSetting.getValue();
                                                                        if (var5_4 == null) break block68;
                                                                        if (v7) {
                                                                            var19_18 = var13_17 / 8000.0;
                                                                            var21_19 = var11_16 / 8000.0;
                                                                            var23_20 = var9_15 / 8000.0;
                                                                            8966988106607015119L ^ var3_3;
                                                                            ChatUtils.print(System.currentTimeMillis() + " receive velocity packet " + var23_20 + " " + var21_19 + " " + var19_18);
                                                                        }
                                                                        v8 = var9_15;
                                                                        v9 = 0.0;
                                                                        if (var5_4 == null) break block69;
                                                                        cfr_temp_0 = v8 - v9;
                                                                        v7 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                                                    }
                                                                    if (v7) break block70;
                                                                    v8 = var11_16;
                                                                    v9 = 0.0;
                                                                    if (var5_4 == null) break block69;
                                                                    if (v8 == v9) {
                                                                        v8 = var13_17;
                                                                        v9 = 0.0;
                                                                        if (var5_4 != null) {
                                                                            if (v8 == v9) {
                                                                                return;
                                                                            } else {
                                                                                ** GOTO lbl100
                                                                            }
                                                                        } else {
                                                                            ** GOTO lbl99
                                                                        }
                                                                    }
                                                                    break block70;
lbl99:
                                                                    // 2 sources

                                                                    break block69;
                                                                }
                                                                v8 = var9_15;
                                                                v9 = 8000.0;
                                                            }
                                                            var15_21 = Math.abs(v8 / v9);
                                                            var17_22 = Math.abs(var13_17 / 8000.0);
                                                            cfr_temp_1 = var15_21 - 0.01;
                                                            v10 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                                            if (var5_4 == null) break block71;
                                                            if (v10 > 0) ** GOTO lbl-1000
                                                            cfr_temp_2 = var17_22 - 0.01;
                                                            v10 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                            if (var5_4 == null) break block71;
                                                            if (v10 > 0) ** GOTO lbl-1000
                                                            v10 = (double)((Boolean)var1_1 /* !! */ .booleanSetting_5.getValue()).booleanValue();
                                                            if (var5_4 == null) break block71;
                                                            if (v10 != false) {
                                                                cfr_temp_3 = var11_16 / 8000.0 - 0.03;
                                                                v10 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                                                                if (var5_4 != null) {
                                                                    ** if (v10 <= 0) goto lbl-1000
                                                                } else {
                                                                    ** GOTO lbl122
                                                                }
                                                            }
                                                            ** GOTO lbl-1000
lbl122:
                                                            // 2 sources

                                                            break block71;
lbl-1000:
                                                            // 3 sources

                                                            {
                                                                v10 = (double)true;
                                                                ** GOTO lbl130
                                                            }
lbl-1000:
                                                            // 2 sources

                                                            {
                                                                v10 = (double)false;
                                                            }
                                                        }
                                                        var6_8 = v10;
                                                        switch (((VelocityMode)var1_1 /* !! */ .enumSetting.getValue()).ordinal()) {
                                                            case 1: {
                                                                if (var6_8 == false) {
                                                                    return;
                                                                }
                                                                v11 = var1_1 /* !! */ ;
                                                                var1_1 /* !! */ .intValue_1 = 5 >> 2;
                                                                break;
                                                            }
                                                            case 2: {
                                                                if (var6_8 == false) {
                                                                    var1_1 /* !! */ .boolValue_1 = 5 >> 3;
                                                                    return;
                                                                }
                                                                var1_1 /* !! */ .boolValue_1 = 2 ^ 3;
                                                                var1_1 /* !! */ .boolValue_2 = 2 & 5;
                                                            }
                                                            default: {
                                                                v11 = var1_1 /* !! */ ;
                                                            }
                                                        }
                                                        v12 = ((Integer)v11.numberSetting_3.getValue()).equals(2 & 5);
                                                        if (var5_4 == null) break block72;
                                                        if (!v12) break block73;
                                                        v12 = ((Integer)var1_1 /* !! */ .numberSetting_2.getValue()).equals(5 >> 3);
                                                    }
                                                    if (v12) {
                                                        var2_2.setCancelled((boolean)(2 ^ 3));
                                                        return;
                                                    }
                                                }
                                                var7_11.setMotion(var8_13.method_18805((double)((Integer)var1_1 /* !! */ .numberSetting_3.getValue()).intValue() / 100.0, (double)((Integer)var1_1 /* !! */ .numberSetting_2.getValue()).intValue() / 100.0, (double)((Integer)var1_1 /* !! */ .numberSetting_3.getValue()).intValue() / 100.0));
                                                return;
                                            }
                                            v13 = this;
                                            if (var5_4 == null) break block74;
                                            v1 = v13 instanceof ClientboundExplodePacket;
                                        }
                                        if (!v1) break block75;
                                        v13 = this;
                                    }
                                    this = v13;
                                    v14 /* !! */  = var1_1 /* !! */ ;
                                    if (var5_4 == null) break block76;
                                    if (!v14 /* !! */ .boolValue_2) break block77;
                                    v14 /* !! */  = var1_1 /* !! */ .enumSetting.getValue();
                                }
                                if (v14 /* !! */  == VelocityMode.NEW_GRIM) {
                                    return;
                                }
                            }
                            var31_23 = this;
                            var7_12 = var31_23.playerKnockback();
                            v15 = (Boolean)var1_1 /* !! */ .booleanSetting.getValue();
                            if (var5_4 == null) break block78;
                            if (v15) {
                                5792789153736553331L ^ var3_3;
                                ChatUtils.print(System.currentTimeMillis() + " receive explosion packet " + String.valueOf(var7_12));
                            }
                            v16 = var7_12;
                            if (var5_4 == null) break block79;
                            v15 = v16.isEmpty();
                        }
                        if (v15) {
                            return;
                        }
                        v16 = var7_12.get();
                    }
                    var8_14 = ((Vec3)v16).x;
                    var10_24 = ((Vec3)var7_12.get()).y;
                    var12_25 = ((Vec3)var7_12.get()).z;
                    cfr_temp_4 = var8_14 - 0.0;
                    v17 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                    if (var5_4 == null) break block80;
                    if (v17 != false) break block81;
                    cfr_temp_5 = var10_24 - 0.0;
                    v17 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
                    if (var5_4 == null) break block80;
                    if (v17 == false) {
                        cfr_temp_6 = var12_25 - 0.0;
                        v17 = cfr_temp_6 == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
                        if (var5_4 != null) {
                            if (v17 == false) {
                                return;
                            } else {
                                ** GOTO lbl222
                            }
                        } else {
                            ** GOTO lbl221
                        }
                    }
                    break block81;
lbl221:
                    // 2 sources

                    break block80;
                }
                v17 = ((VelocityMode)var1_1 /* !! */ .enumSetting.getValue()).ordinal();
            }
            switch (v17) {
                case 1: {
                    var1_1 /* !! */ .intValue_1 = 5 >> 2;
                    v18 = this;
                    break;
                }
                case 2: {
                    var1_1 /* !! */ .boolValue_1 = 2 ^ 3;
                }
                default: {
                    v18 = this;
                }
            }
            var14_26 = (IMixinClientboundExplodePacket)v18;
            var14_26.setPlayerKnockback(Optional.of(new Vec3(var8_14 * (double)((float)((Integer)var1_1 /* !! */ .numberSetting_3.getValue()).intValue() / 100.0f), var10_24 * (double)((float)((Integer)var1_1 /* !! */ .numberSetting_2.getValue()).intValue() / 100.0f), var12_25 * (double)((float)((Integer)var1_1 /* !! */ .numberSetting_3.getValue()).intValue() / 100.0f))));
            return;
        }
        var1_1 /* !! */ .boolValue_2 = 3 & 4;
    }

    private /* synthetic */ void lambda$processPacket$5(EventPacket$Receive eventPacket$Receive, Packet object) {
        long l = longValue ^ 0x31A29D1AF0BEL;
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil = serverboundMovePlayerPacketUtil2;
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil2 = object;
        object = serverboundMovePlayerPacketUtil;
        super.doclass_2596((Packet<?>)serverboundMovePlayerPacketUtil2, eventPacket$Receive);
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe(priority=1000)
    private void setEventUpdate(EventUpdate var1_1) {
        var2_2 = ServerboundMovePlayerPacketUtil.longValue ^ 69417088754046L;
        var4_3 = ElytraFly.getSettingArray_18();
        v0 = this;
        this = var1_1;
        var1_1 = v0;
        switch (((VelocityMode)var1_1.enumSetting.getValue()).ordinal()) {
            case 1: {
                v1 = var1_1.intValue_1;
                if (var4_3 == null) ** GOTO lbl14
                if (v1 <= 0) break;
                v2 = var1_1;
                if (var4_3 == null) ** GOTO lbl20
                v1 = (int)((Boolean)v2.booleanSetting.getValue()).booleanValue();
lbl14:
                // 2 sources

                if (v1 != 0) {
                    2294209910622803709L ^ var2_2;
                    ChatUtils.print(System.currentTimeMillis() + " sent 1");
                }
                v2 = var1_1;
lbl20:
                // 2 sources

                if (v2.ServerboundMovePlayerPacket != null) {
                    var5_4 = Globals.Minecraft;
                    var8_5 = var5_4.player;
                    var11_6 = Globals.Minecraft;
                    var14_7 = var11_6.player;
                    var17_8 = Globals.Minecraft;
                    var20_9 = var17_8.player;
                    this = new ServerboundMovePlayerPacket.class_2830(var1_1.ServerboundMovePlayerPacket.method_12269(((Entity)var8_5).method_23317()), var1_1.ServerboundMovePlayerPacket.method_12268(((Entity)var14_7).method_23318()), var1_1.ServerboundMovePlayerPacket.method_12274(((Entity)var20_9).method_23321()), var1_1.ServerboundMovePlayerPacket.method_12271(JsonConfigurationUtil.jsonConfigurationUtil.getServerboundMovePlayerPacketManager().floatValue_5), var1_1.ServerboundMovePlayerPacket.method_12270(JsonConfigurationUtil.jsonConfigurationUtil.getServerboundMovePlayerPacketManager().floatValue_6), var1_1.ServerboundMovePlayerPacket.method_12273(), var1_1.ServerboundMovePlayerPacket.method_61225());
                    var1_1.ServerboundMovePlayerPacket = this;
                    var23_10 = Globals.Minecraft;
                    var26_11 = var23_10.player;
                    var30_12 = this;
                    var29_13 = var26_11.connection;
                    ((ClientCommonPacketListenerImpl)var29_13).method_52787((Packet)var30_12);
                }
                var33_14 = Globals.Minecraft;
                var36_15 = var33_14.player;
                var39_16 = Globals.Minecraft;
                var42_17 = var39_16.player;
                var46_18 = new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.class_2847.STOP_DESTROY_BLOCK, ((Entity)var42_17).method_24515().method_10084(), Direction.DOWN);
                var45_19 = var36_15.connection;
                ((ClientCommonPacketListenerImpl)var45_19).method_52787((Packet)var46_18);
                return;
            }
            case 2: {
                v3 = var1_1;
                if (var4_3 != null) {
                    if (v3.intValue > 0) {
                        var1_1.intValue -= 3 >> 1;
                    }
                    v3 = var1_1;
                }
                v3.boolValue_1 = 5 >> 3;
                return;
            }
            case 3: {
                var49_20 = Globals.Minecraft;
                var52_21 = var49_20.player;
                v4 = ((LivingEntity)var52_21).hurtTime;
                if (var4_3 == null) ** GOTO lbl95
                if (v4 <= 0) ** GOTO lbl94
                var55_22 = Globals.Minecraft;
                var58_23 = var55_22.player;
                v4 = ((LivingEntity)var58_23).hurtTime;
                if (var4_3 == null) ** GOTO lbl95
                1730562519241982640L ^ var2_2;
                if (v4 >= 10) ** GOTO lbl94
                var61_24 = Globals.Minecraft;
                var64_25 = var61_24.player;
                v5 = ((Entity)var64_25).method_5624();
                if (var4_3 == null) ** GOTO lbl88
                if (!v5) {
                    var67_26 = Globals.Minecraft;
                    var1_1.boolValue = 2 ^ 3;
                    var71_27 = var1_1.boolValue;
                    var70_28 = var67_26.player;
                    ((LivingEntity)var70_28).method_5728(var71_27);
                    return;
                }
                var74_29 = Globals.Minecraft;
                v6 = var74_29.player;
                if (var4_3 == null) ** GOTO lbl91
                var77_30 = v6;
                v5 = ((Entity)var77_30).method_24828();
lbl88:
                // 2 sources

                if (!v5) break;
                var80_31 = Globals.Minecraft;
                v6 = var80_31.player;
lbl91:
                // 2 sources

                var83_32 = v6;
                ((LivingEntity)var83_32).method_6043();
                return;
lbl94:
                // 2 sources

                v4 = (int)var1_1.boolValue;
lbl95:
                // 3 sources

                if (v4 == 0) break;
                var86_33 = Globals.Minecraft;
                var90_34 = var1_1.boolValue = 3 & 4;
                var89_35 = var86_33.player;
                ((LivingEntity)var89_35).method_5728(var90_34);
                break;
            }
        }
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x5A068A8C6E1BL;
        ServerboundMovePlayerPacketUtil serverboundMovePlayerPacketUtil = this;
        serverboundMovePlayerPacketUtil.intValue_1 = serverboundMovePlayerPacketUtil.intValue = 2 & 5;
        this.boolValue_1 = this.boolValue_2 = 5 >> 3;
        this.boolValue = this.boolValue_2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ServerboundMovePlayerPacketUtil.longValue = VectorUtil.calcUtil3_2(-5418811357358264398L, -4029847937536185698L, MethodHandles.lookup().lookupClass()).calcLong_10(129587641930563L);
                        ServerboundMovePlayerPacketUtil.listOfObject = new Object[181];
                        ServerboundMovePlayerPacketUtil.listOfString_2 = new String[181];
                        ServerboundMovePlayerPacketUtil.doVoid_275();
                        ServerboundMovePlayerPacketUtil.map = new HashMap<K, V>(13);
                        var11 = ServerboundMovePlayerPacketUtil.longValue ^ 15743744023137L;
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
                        var20_3 = new String[21];
                        var18_4 = 0;
                        var17_5 = "R\u00f3</\u007f\u008c\u00ad\u0096\u00e4E\u00952\r;\u00aa\u0082\u0010\u00d2\u00cb.\bw\u0082\u00abS\u00f8\u00a2\u00b3!\u0007\u009d\u00f3\u00fb\u0010\u0099/ \u00e1o\u00e4*\u0088#\u00c5\u0016\u001e\u0012\u00dcY=\u0010\u00cd\u00dbR\u00d3\u00db\u00ab#\u00b2\u007f\u00c2x\u001fI\b\u00f2\u00db\u0010\u00f1\u00e2\u00d1\r\u00cc\u00d0?y\u00bd\u00dd,:\u00bb\u00b2~\u0011\u0010\u007f\u00d8\u0095\u00c1\u0015\u00c0\u008c\u00d5\u00abwF\u00dak1\u0018\u00838\u0017\u00b55\u0084\u00e48\u00fe\u0091\u0013\u00d5'\u001f&f\u0086\u00cd@\u00e7b\u0090\u0095\u00993P\u008b\u00aa\u00f9\u00d32\u0092\u00ac\u0012\u009bp\u00d1\u0015\u0011\u00b7\u00ca\u00ebqr\u0017\u00be.\u0099y\u00eaiG\u0001\u00d1!\u0080\u00dc\u00db \u0007\u00df\u00b2\u0089\u00ea|\u0086]\u00edo\u00ea:/1\u00c0\u00d0\u00e2b\u00eaC\u00da\u00d75\u00b0\u00bf&\u00daf(R\u00d9d \u00f8bkO1>\u0083\u0000-!\u00d4\u00fc\u0087\u00f4\u007fo\u00de(\u00f2\u0014`\u0005DI\u00b7\"\u00c6\u00c4\u00b8\u00bc,\u00b9\u0010Gsv\u00af\u00f2\u00f2J\u009fY\u0084\u00e6\u00a1\u0089\u00ac0\u00c5\u0018W\u00db\u0018\u00ea\u0097\u0015'K\u00e4\u0001\u0081\u00b9d\t\u00eb\u00db\u00d5\u00ea\u009a\u009e\u00c1\u00e6x\u00d4\u0010\u001d\u0094\u0000[\u00937\u0097X\u00aaN\u00ack\u0016]/\u00a9 9\u00d6\u0006\u008cj\u0091\u0011-\u00a1\u00ad\u0018\u001e+\u000bw4\u00d3\u00fc*x\u00d7Tp\u00f8\u00fb\u00cd\u00b7N\u00ac\u00bcm\u00d58\n\u008d\u0097\u0011\u009e\u001c\u0092\u00f4Z\u00b4\u00f84\u0017\u00b5\u001dH[\u0099\u0080:r\u00df\u00a4\u0086(\u00d9\u00a9\u00a80g\u0085\u0007\u0084\u00c4\u00cf\u00a4\u00cd\n!\t\u009d\u009f\u0000\u00bf&4I&\u00c5H\u0014\u001b\f\u00f8\u00b9[ Tr\u00ce\u0097\u0088\u00c7\u00f3\u00bb'\u009f\u0099\u00bd#\u00c5\u0001\u00b16\u00de\u00caV\u00c1\u0089<z\u0005\u009dA1c\u00db8\u001c <I\u00a1\u00cc\u00f2\u00f98\u0002_\u00d5\u000b|\u0088\u00ca\u00f0Z\u00cd\u00fe\u0099`G\u00c2\u0006G\u0096\u0016\u00f4n\u0005 2\u00db\u0010;\u00cc\u00da%\u0085pW\u00c7\u00cd\u0081;\u0004\u00f7\u00edo\u00b28>\u00da\u00b8\u00a5w\u00f4F\u0082\u0001\u001bE \u0007\u00c2^ \u00ec\u00e8\u00a9s\u00b8`\u00de\u00cd\u00e6D\u00d7uU!A\u00caG/j\u0018u\u00fbk\u00d5\u00eb.\u00a1u@\u00c5FMO\u00c3\u00d7,-\u00f1\u008al \u00fa\u00ad\u00a2\u00f0\u00f1\u00f3{\u000b\u00b3\u00c9\u0084\u008e\u00c8;V\u009aM\u00d0I}r\u0010\u00d6m\u001e\u0005\u00ee5\u00dd\u00f8S\u00c7";
                        var19_6 = "R\u00f3</\u007f\u008c\u00ad\u0096\u00e4E\u00952\r;\u00aa\u0082\u0010\u00d2\u00cb.\bw\u0082\u00abS\u00f8\u00a2\u00b3!\u0007\u009d\u00f3\u00fb\u0010\u0099/ \u00e1o\u00e4*\u0088#\u00c5\u0016\u001e\u0012\u00dcY=\u0010\u00cd\u00dbR\u00d3\u00db\u00ab#\u00b2\u007f\u00c2x\u001fI\b\u00f2\u00db\u0010\u00f1\u00e2\u00d1\r\u00cc\u00d0?y\u00bd\u00dd,:\u00bb\u00b2~\u0011\u0010\u007f\u00d8\u0095\u00c1\u0015\u00c0\u008c\u00d5\u00abwF\u00dak1\u0018\u00838\u0017\u00b55\u0084\u00e48\u00fe\u0091\u0013\u00d5'\u001f&f\u0086\u00cd@\u00e7b\u0090\u0095\u00993P\u008b\u00aa\u00f9\u00d32\u0092\u00ac\u0012\u009bp\u00d1\u0015\u0011\u00b7\u00ca\u00ebqr\u0017\u00be.\u0099y\u00eaiG\u0001\u00d1!\u0080\u00dc\u00db \u0007\u00df\u00b2\u0089\u00ea|\u0086]\u00edo\u00ea:/1\u00c0\u00d0\u00e2b\u00eaC\u00da\u00d75\u00b0\u00bf&\u00daf(R\u00d9d \u00f8bkO1>\u0083\u0000-!\u00d4\u00fc\u0087\u00f4\u007fo\u00de(\u00f2\u0014`\u0005DI\u00b7\"\u00c6\u00c4\u00b8\u00bc,\u00b9\u0010Gsv\u00af\u00f2\u00f2J\u009fY\u0084\u00e6\u00a1\u0089\u00ac0\u00c5\u0018W\u00db\u0018\u00ea\u0097\u0015'K\u00e4\u0001\u0081\u00b9d\t\u00eb\u00db\u00d5\u00ea\u009a\u009e\u00c1\u00e6x\u00d4\u0010\u001d\u0094\u0000[\u00937\u0097X\u00aaN\u00ack\u0016]/\u00a9 9\u00d6\u0006\u008cj\u0091\u0011-\u00a1\u00ad\u0018\u001e+\u000bw4\u00d3\u00fc*x\u00d7Tp\u00f8\u00fb\u00cd\u00b7N\u00ac\u00bcm\u00d58\n\u008d\u0097\u0011\u009e\u001c\u0092\u00f4Z\u00b4\u00f84\u0017\u00b5\u001dH[\u0099\u0080:r\u00df\u00a4\u0086(\u00d9\u00a9\u00a80g\u0085\u0007\u0084\u00c4\u00cf\u00a4\u00cd\n!\t\u009d\u009f\u0000\u00bf&4I&\u00c5H\u0014\u001b\f\u00f8\u00b9[ Tr\u00ce\u0097\u0088\u00c7\u00f3\u00bb'\u009f\u0099\u00bd#\u00c5\u0001\u00b16\u00de\u00caV\u00c1\u0089<z\u0005\u009dA1c\u00db8\u001c <I\u00a1\u00cc\u00f2\u00f98\u0002_\u00d5\u000b|\u0088\u00ca\u00f0Z\u00cd\u00fe\u0099`G\u00c2\u0006G\u0096\u0016\u00f4n\u0005 2\u00db\u0010;\u00cc\u00da%\u0085pW\u00c7\u00cd\u0081;\u0004\u00f7\u00edo\u00b28>\u00da\u00b8\u00a5w\u00f4F\u0082\u0001\u001bE \u0007\u00c2^ \u00ec\u00e8\u00a9s\u00b8`\u00de\u00cd\u00e6D\u00d7uU!A\u00caG/j\u0018u\u00fbk\u00d5\u00eb.\u00a1u@\u00c5FMO\u00c3\u00d7,-\u00f1\u008al \u00fa\u00ad\u00a2\u00f0\u00f1\u00f3{\u000b\u00b3\u00c9\u0084\u008e\u00c8;V\u009aM\u00d0I}r\u0010\u00d6m\u001e\u0005\u00ee5\u00dd\u00f8S\u00c7".length();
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
                            var20_3[var18_4++] = ServerboundMovePlayerPacketUtil.calcString_177(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00fb\u0092\u00b9\u00ae>s\u00f7}I\u00f4Y\u00ff]\u001b\u0017\u00ce\u00b5S\u000b\u00ef\u000fw\u00caq\u00b7'\"BM\u00d9\u0001\u0000A?OFpQC\u00e7\u0018\u008c\u0089|\u0083=\u001aN\u0007\u00b1\u00b5\u0013~\u00e2\u00bd\u00e4\u00c1\u00ec\u00ca\u009cN\u00a2\u009b\u00e6\u001e";
                            var19_6 = "\u00fb\u0092\u00b9\u00ae>s\u00f7}I\u00f4Y\u00ff]\u001b\u0017\u00ce\u00b5S\u000b\u00ef\u000fw\u00caq\u00b7'\"BM\u00d9\u0001\u0000A?OFpQC\u00e7\u0018\u008c\u0089|\u0083=\u001aN\u0007\u00b1\u00b5\u0013~\u00e2\u00bd\u00e4\u00c1\u00ec\u00ca\u009cN\u00a2\u009b\u00e6\u001e".length();
                            var16_7 = 40;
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
                            var20_3[var18_4++] = ServerboundMovePlayerPacketUtil.calcString_177(var21_9).intern();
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
                ServerboundMovePlayerPacketUtil.listOfString = var20_3;
                ServerboundMovePlayerPacketUtil.listOfString_1 = new String[21];
                ServerboundMovePlayerPacketUtil.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00f3\u00abO\u00eb5d\u00c1\u0081C>\u00f1r\u00d8d\u0001&\u00d71B]\u00f8\u00ee\u00c2\u000f\u0098\u00f1\nD\u00d6T\u0085\u00e3o[\u001amg\u00f2\u00d3F\u0010\u00da\u00fe\u0088M\u0081*\u00de\u00aeN\u001ev\u00c9\"^\u00c4\u00c7\u00d9q\u00fb\u00e0\u0080\u00eeb";
                var5_15 = "\u00f3\u00abO\u00eb5d\u00c1\u0081C>\u00f1r\u00d8d\u0001&\u00d71B]\u00f8\u00ee\u00c2\u000f\u0098\u00f1\nD\u00d6T\u0085\u00e3o[\u001amg\u00f2\u00d3F\u0010\u00da\u00fe\u0088M\u0081*\u00de\u00aeN\u001ev\u00c9\"^\u00c4\u00c7\u00d9q\u00fb\u00e0\u0080\u00eeb".length();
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
                    var4_14 = "`\u00ef\u0095'\u00a20]\u0015\u00b9iu\u00d8nK\u00b6\u00fd";
                    var5_15 = "`\u00ef\u0095'\u00a20]\u0015\u00b9iu\u00d8nK\u00b6\u00fd".length();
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
        ServerboundMovePlayerPacketUtil.listOfLong = var6_12;
        ServerboundMovePlayerPacketUtil.listOfInteger = new Integer[10];
        ServerboundMovePlayerPacketUtil.listOfString[0] = "\u00e1=\u00e6\u0087\u00dc\u009f\u0082\u009d";
        ServerboundMovePlayerPacketUtil.listOfString[1] = "\u00e9&.\u008c\u00db\u0095\u00d0\u0090";
        ServerboundMovePlayerPacketUtil.listOfString[3] = "!\u00d9\u00eb\u00ea~e\u00cd\u0098";
        ServerboundMovePlayerPacketUtil.listOfString[5] = "\u00bee\t\u00be\u00b0-\u00fe\u00d8";
        ServerboundMovePlayerPacketUtil.listOfString[9] = "M\u00bbR\u00f3g =\u0099";
        ServerboundMovePlayerPacketUtil.listOfString[12] = "\u00adJ\u0092\u008ay>\u00aa\u00cfwQ\u0097\u0084GV-\u00e2";
        ServerboundMovePlayerPacketUtil.listOfString_2[2] = "java/lang/Boolean";
        ServerboundMovePlayerPacketUtil.listOfString_2[19] = "java/lang/Void";
        ServerboundMovePlayerPacketUtil.listOfString_2[20] = "java/lang/Integer";
        ServerboundMovePlayerPacketUtil.listOfString_2[35] = "java/lang/Float";
        ServerboundMovePlayerPacketUtil.listOfString_2[37] = "java/lang/Double";
        ServerboundMovePlayerPacketUtil.listOfString_2[39] = "java/lang/Long";
    }

    private static IdentifierException calcclass_151_141(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_177(byte[] byArray) {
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

    private static String calcString_178(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3378;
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
            ServerboundMovePlayerPacketUtil.listOfString_1[n2] = ServerboundMovePlayerPacketUtil.calcString_177(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_321(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ServerboundMovePlayerPacketUtil.calcString_178(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_338(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_299(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x640;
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
            ServerboundMovePlayerPacketUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_300(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ServerboundMovePlayerPacketUtil.calcInt_299(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_339(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_301(long l, long l2) {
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
            case 1 -> 39;
            case 2 -> 52;
            case 3 -> 43;
            case 4 -> 0;
            case 5 -> 40;
            case 6 -> 2;
            case 7 -> 29;
            case 8 -> 30;
            case 9 -> 50;
            case 10 -> 60;
            case 11 -> 59;
            case 12 -> 56;
            case 13 -> 19;
            case 14 -> 55;
            case 15 -> 4;
            case 16 -> 14;
            case 17 -> 36;
            case 18 -> 31;
            case 19 -> 26;
            case 20 -> 7;
            case 21 -> 63;
            case 22 -> 41;
            case 23 -> 49;
            case 24 -> 15;
            case 25 -> 38;
            case 26 -> 21;
            case 27 -> 24;
            case 28 -> 5;
            case 29 -> 12;
            case 30 -> 22;
            case 31 -> 1;
            case 32 -> 33;
            case 33 -> 48;
            case 34 -> 17;
            case 35 -> 62;
            case 36 -> 11;
            case 37 -> 9;
            case 38 -> 37;
            case 39 -> 25;
            case 40 -> 20;
            case 41 -> 53;
            case 42 -> 34;
            case 43 -> 35;
            case 44 -> 8;
            case 45 -> 28;
            case 46 -> 61;
            case 47 -> 51;
            case 48 -> 54;
            case 49 -> 46;
            case 50 -> 45;
            case 51 -> 42;
            case 52 -> 18;
            case 53 -> 6;
            case 54 -> 44;
            case 55 -> 10;
            case 56 -> 3;
            case 57 -> 32;
            case 58 -> 23;
            case 59 -> 27;
            case 60 -> 58;
            case 61 -> 16;
            case 62 -> 47;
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
        ServerboundMovePlayerPacketUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_275() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0019\u001bD\\Xz\u0005\u0001F\u0000Bn\u0015\u0002\r\u0011Ff\u0013\u0007W\\\u015c";
        objectArray[1] = "O\u001acpb,O\u001at,n#UQt2n6R &i6|";
        objectArray[2] = Boolean.TYPE;
        ServerboundMovePlayerPacketUtil.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "Bud\u0001u~^of]ojNl-LkbHiw\u0001nf]k-E";
        objectArray[4] = "h/v+H6t5twR\"d6?fU1bsb`N7n3v+x,h1tdT\u0010b)elT$";
        objectArray[5] = "\u0018\u001aUk6'\u0018\u001aB7:(\u0002QB):=\u0005 \u0012tk";
        objectArray[6] = "!\u001b[\fT<!\u001bLPX3;PLNX&<!\u0018\u0016\u000f";
        objectArray[7] = "\u000216t\u001bC\u001e+4(\u0001W\u000e(\u007f9\u0006D\bm\"?\u001dB\u0004-6t:S\u0019784\u000e";
        objectArray[8] = "8\u0010H0\u000613\u001fY\u007fg?8\u0014]%";
        objectArray[9] = "66I\u001eD3*,KB^':/\u0000SZ/<*Z\u001e_+)(\u0000\u0489";
        objectArray[10] = "\t9";
        objectArray[11] = "?\rLD.s#\u0017N\u00184g3\u0014\u0005\t0o5\u0011_D5k \u0013\u0005\u03e6";
        objectArray[12] = "\u0004\u0014/\n\u0012w\u000f\u001b>E~t\u0001\u0019<\nR";
        objectArray[13] = "\nm\u0018xG~\u0016w\u001a$]j\u0006tQ5Yb\u0000q\u000bx\\f\u0015sQ\u0126";
        objectArray[14] = "vT]L\u0005\u001d_mAV\u0007AEyQULPBjW\u0010\u0011VYl[P\u0005\u001d~}FJ\u000b]J#";
        objectArray[15] = "\u001e`#:u\u001d\u0002z!fo\t\u0012yjwh\u001a\u0014<7qs\u001c\u0018|#:B\u0006\u0004\u007f\u0017qs\u001c\u0018|#";
        objectArray[16] = ";=Uytf''W%nr7$\u001c4jz1!Fyo~$#\u001c2pv:;Ayar9*\u001c\u027b";
        objectArray[17] = "\u007f\u000bo\u0007}\tc\u0011m[g\u001ds\u0012&Jc\u0015u\u0017|\u0007f\u0011`\u0015&Ly\u0019~\r{\u0007h\u001d}\u001c&\u029a";
        objectArray[18] = "\u000f\fwc\r\f\u0013\u0016u?\u0017\u0018\u0003\u0015>.\u0010\u000b\u0005Pu;\u001a\u0017\u0014Pd4\u000f\u001cN;f(\u0011\r#\u001f~.\u001a\u0015\f\u001fr!\u001a";
        objectArray[19] = Void.TYPE;
        ServerboundMovePlayerPacketUtil.listOfString_2[19] = "java/lang/Void";
        objectArray[20] = Integer.TYPE;
        ServerboundMovePlayerPacketUtil.listOfString_2[20] = "java/lang/Integer";
        objectArray[21] = "5ET32\u001b5ECo>\u0014/\u000eCq>\u0001(\u007f\u0011(n";
        objectArray[22] = "jnfG7\u0016vtd\u001b-\u0002fw/\n)\n`ruG$\u0013l2F\u0005*\u0001dpr";
        objectArray[23] = "Wx\u001ah)kWx\r4%dM3\r*%qJBXup";
        objectArray[24] = "B)aE[MB)v\u0019WBXbv\u0007WW_\u0013'^\u000f\u0012";
        objectArray[25] = "{\u0003Q?Dng\u0019Sc^zw\u001a\u0018rYiq_SgSu`_BhF~:4@tXo";
        objectArray[26] = ".I\u000bT_]2S\t\bEI\"PB\u0019BZ$\u0015\t\fHF5\u0015\u001f\u000eLO$\u0015?\u000eLO$";
        objectArray[27] = "!\u001f?u$E!\u001f()(J;T(7(_<%}h~\u001f";
        objectArray[28] = "odOP4/qlU\u001fI?q";
        objectArray[29] = "q+x`Qrq+o<]}k`o\"]hl\u0011>v\u000e#";
        objectArray[30] = "$(3e \u00178219:\u0003(1z(>\u000b.4 e3\u0012\"t1=7\f?)z%7\u0016<5& |'=?:?\u0002\u0003(11?";
        objectArray[31] = "\u0006\u001bU\u007f\\\u0018\u0018\u0013O0#\u0018\t\u000fF";
        objectArray[32] = "D[^b!&XA\\>;2HB\u0017/?:NGMb2#B\u0007\\:6=_Z\u0017\"6'\\FK'}\u0016]LW8\u00032HB\\8w\u0001NJ\\%%6";
        objectArray[33] = "ZFY]#QZFN\u0001/^@\rN\u001f/KG|\u001f@}\u0000";
        objectArray[34] = "AJ[[\u0005<]PY\u0007\u001f(MS\u0012\u0016\u001b KVH[\u001e$^T\u0012\u0121";
        objectArray[35] = Float.TYPE;
        ServerboundMovePlayerPacketUtil.listOfString_2[35] = "java/lang/Float";
        objectArray[36] = "\u001b\bK\u0018]&\u0007\u0012IDG2\u0017\u0011\u0002UC:\u0011\u0014X\u0018\u0470";
        objectArray[37] = Double.TYPE;
        ServerboundMovePlayerPacketUtil.listOfString_2[37] = "java/lang/Double";
        objectArray[38] = "]t\u001e#bkV{\u000fl\u001f~Da\r/";
        objectArray[39] = Long.TYPE;
        ServerboundMovePlayerPacketUtil.listOfString_2[39] = "java/lang/Long";
        objectArray[40] = "D\u00173O,CD\u0017$\u0013 L^\\$\r YY-uRt\u001a";
        objectArray[41] = "0EL/\u0004z0E[s\bu*\u000e[m\b`-\u007f\n9]%zCT`\u001a`\u0001\u0012\u00005^";
        objectArray[42] = "R`x\u0000O>Nzz\\U*^y1MQ\"X|k\u0000\\;T<jZT'N<\\F\\?hfvBN";
        objectArray[43] = ":^l\u0018\u0017d1Q}Wj|\"Vt\u001e";
        objectArray[44] = "~>IH\u0016-b$K\u0014\f9r'\u0000\u0005\u000b*tb]\u0003\u0010,x\"IH*-|.K\u00147=e8G\b\u0003";
        objectArray[45] = "2\u0001V\u001b}dG!]\u0014l+&/V\u001fhqR";
        objectArray[46] = "|J\u0006\u0019 6`P\u0004E:\"pSOT=1v\u0016\u0014C;/`\u00165^?&a";
        objectArray[47] = "353^\u0018;//1\u0002\u0002/?,z\u0013\u0006'9) ^\u000b>5i1\u0006\u000f (4z\u0000\u0006/%\"&^/89)  \u0006/%\"&%\u001a*=31";
        objectArray[48] = "ZL)IldZL>\u0015`k@\u0007>\u000b`~GvoS2";
        objectArray[49] = " !TO(~ !C\u0013$q:jC\r$d=\u001b\u0012Vq$";
        objectArray[50] = "@\f\"\u001b\u0013IK\u00033TtK^\b3\u001fO";
        objectArray[51] = "LL&>\u001fQGC7q|\\RE";
        objectArray[52] = "Ef\u0014[^\u0007[n\u000e\u0014?\u0002[n\rT\u0011\u001e";
        objectArray[53] = "_*BU\ndT%S\u001am|P9UVHm";
        objectArray[54] = ">-Yo\u000fe %C Ge:/[gN~z\u000f@`Re9)]";
        objectArray[55] = "v!}\fvgj;\u007fPlsz84Ah{|=n\febp}{Agwj uPw<i2yIaf7\u001aWK|{w\u0010vKa|m1uWjvJ6ngjfp'cokfp<treqr6n";
        objectArray[56] = "\u001c\u000e.?L[\u001c\u000e9c@T\u0006E9}@A\u00014h'\u0017\u0006";
        objectArray[57] = "\u001c+\u00056i)\u001c+\u0012je&\u0006`\u0012te3\u0001\u0011I(0r";
        objectArray[58] = "q\u000e:-\r%m\u00148q\u00171}\u0017s`\u00139{\u0012)-\u001e wR<`\u001c5m\u000f2q\f~n\u001d>h\u001a$05\u0010j\u00079p?1j\u001a>j\u001e2v\u00114[\u0004-o\u00104{,<`\u00145j";
        objectArray[59] = "u~=Y\u00117\\G!C\u0013kFS1@XzA@7\u0005\u0005|ZF;E\u00117}W&_\u001fwI\t";
        objectArray[60] = "2\" \u007f\t\u001e.8\"#\u0013\n>;i2\u0017\u00028>3\u007f\u001a\u001b4~!4\u001a\u001f(\"\"\u007f\u0016\u00049%+4U&242=\u001e(<$\"6\u0014\u0019$";
        objectArray[61] = "Q&F&>3M<Dz$']?\u000fk /[:U&-6WzT|%*Mzhf<3J\u0016Ta \"[&";
        objectArray[62] = "RF\u0014e4lN\\\u00169.x^_](*pXZ\u0007e'iT\u001a\u0015.'mHF\u0016e+vYA\u001f.hTRP\u0006'#";
        objectArray[63] = "n%<%ki\u001b\u00057*z&f\u001d$-so\u000e";
        objectArray[64] = " \u000fu1(8>\u0007o~`8$\rw9i#d,l?j(+\u0000P%v=&\u0007f\"";
        objectArray[65] = "p-P\u0019\\*Y\u0014L\u0003^vC\u0000\\\u0000\u0015gD\u0013ZEHa_\u0015V\u0005\\*x\u0004K\u001fRjLZ";
        objectArray[66] = "\u0011v?\u0012P,Lu%V9\fsO\u001b-\u00062R5*O[1Hq";
        objectArray[67] = "eiB\u000bW^f&\u0006\u001d)G5t \nCu4d\u0007\u0016OA\"\u0018BFFE#x\u001cLW\\4\u0018\u0017\u0019GG\"'\u0007\u0012PAY";
        objectArray[68] = "\u0007]A,e%E\u0016E-Xz=VL*gpP\u000b_z)";
        objectArray[69] = "[\u001d^\u00190R\\^^\u000e@{`o&\u0011\u007f[SRW\u0016<[D";
        objectArray[70] = "K&mFe\u001e\u0015|iT\u0006\u0004Ejt_j6\u0011,.\u0007=a\u0011jrB9[Wf%C\u0006";
        objectArray[71] = "~M\u0003e}l;_Sv\fd/MYz`Vx\r\t'<\u0001{M_g3;=A\bf\f";
        objectArray[72] = "Uo6l.O\n0%fA\\\u0002m>l(P;c>|,6\\v<{~\f\u001azkzA";
        objectArray[73] = "L\"9:=g\u000fp!k#\u001d\u001aw'[bm\u0010`ga=\u007f\tp[";
        objectArray[74] = "o6Z82$-}^9\u000f\u01e1U>[bu#oxW5t";
        objectArray[75] = "\u0015&\rf\b?\u00016\t&10\u0004%Uzfg^u\b\u0016HoY)If[&\u00024";
        objectArray[76] = "}\u0005H\u0012\u0013Ff@C\u0019h\u0431\u0005]\u000e\f\u0007SoXN\\\u0019)";
        objectArray[77] = "?\u001dM\u0005xQ}VI\u0004E\u0000\u0005AJ\t7\u000b8B\bI!ihV\u0000K'Tk\u0014@]E";
        objectArray[78] = "t2<OAs6y8N|\u0259Ncp\u0014\u0013w!f%\u0017\u001aK+3;\u001d\u0015'u\u007f\"\n|' m(\bC7+z.s";
        objectArray[79] = "*NB]\u0012oh\u0005F\\/\u0448\u0010EO[\u0010:}\u0018\\\u000b^";
        objectArray[80] = "+<\u0017~\u001f@n.GmnHz<Ma\u0002z*\u007f\u00176n\u0014k&W9TRgqV\u0006\u0002Cy)V9\u0012Hn/-";
        objectArray[81] = "B^b\u0004x\"\u0007L2\u0017\t*\u0013^8\u001be\u0018C\u001cb@\tv\u0002D\"C30\u000e\u0013#|";
        objectArray[82] = "\u000f@r\u001a~;\u0012\u001d6G\u0018:\u0002]\u0017^q:\u0002!-\u001d`<\u001fP*^`+o";
        objectArray[83] = "\u00044=b\u0007zA&mqvrU4g}\u001a@\u0002s< O\u0017Ay;{\u000egR0`fv";
        objectArray[84] = "\u0012\u007fjA<:\\\u007fc\u000bL4\f)f\u000b\u0014!\u00169h\u001cL%R0l\u001dt4\u001c8zpu4\u000b8:J38\\9\u0005";
        objectArray[85] = "{i9oE\u0010%3=}&\nu% vJ8!cz/\u0016oah|p^\u001fr!'m&\u0016)e!iV\u0005`><\u0011";
        objectArray[86] = "y\"\u0018\u0006o$'x\u001c\u0014\f>wn\u0001\u001f`\f#([G0[c#]\u0019t+pj\u0006\u0004\f\"+.\u0000\u0000|1bu\u001dx";
        objectArray[87] = "zcDjhs%<W`\u0007t#bUj@dJ?Ta}5pyX6|\nzcDjhs%<W`\u0007";
        objectArray[88] = "0LRcQvmOH'8[Uqk\\\u0007hs\u000fG>ZkiK";
        objectArray[89] = " [\u00059BQ(X\r;Q#|\r\u001c<OON\\Pg\u0012\u001f\u0019YYbILiQ\u0006-QG\u0019";
        objectArray[90] = "}V\u00040\u001d,xU\fw'ln\u0016thK{n\f40[qyU\u000evW&xjJ5\u0017.9QO6\u001fi\u0003";
        objectArray[91] = "\u0017^Rhs3T\fJ9mIO\u001d}li5_f\tuw3\u0011\\Oy 2.";
        objectArray[92] = "Sw\u0015D\u007fiZ)\u0001B&\u0017\u0011&\u0007$\"~\u001b&\u0001? p\u0001(\u0011\u0015-tjrC\u001e'u\u00101\u0011\u0006vkj'\u0015\u0012/lU7\u001e\u0005)\u0017";
        objectArray[93] = "\f,c\u0015bj\u0002e'J\u001e\u007f\u0005{Z\u0013ns\u0013+`L|j\u0003\u0017cRxlV-%^/mi";
        objectArray[94] = "\u000fy0WW=N\">\u001cgj\u00158:\u000e\u001b\u0004\u000fy0WW=N\">\u001cgz\u001f; [\bj\u000e20g\u001a?\u001dro^[d\u00139_";
        objectArray[95] = "4t\u0002V6!/1\t]M\u0386L2\u0007\u001c<5#)B\u00177";
        objectArray[96] = ":\"&.Kz?!.iq:)bHv\n .\u007frv\r0D'&k\u0015=4rdk\u001cyD`*'H{\u007fe)/\u000fA";
        objectArray[97] = "\u00197\u0012#\u0000c\\%B0qkH7H<\u001dY\u001fp\u0013bN\u000e\\z\u0014:\t~O3O'q";
        objectArray[98] = "(03\u0004R=gs3\u0006734rm\u001c[\u0001`7=B\u0007V41\u007f\u0012Zn%\u007fw\u00047";
        objectArray[99] = "c\u007f\fEI4\"$\u0002\u000eysw \u001e\u0018>c\u001ey\u0013\u0010\u00031$&\u0001\t\u0013\rc\u007f\fEI4\"$\u0002\u000ey";
        objectArray[100] = "\u001fV7?D>BU-{-;ZF*fD8 GtrD1\u0018V:zR\\";
        objectArray[101] = "\u0019(\\\ta?\u0019bL\t\u0007m\u001el|\n|z\u0017yA5nf\u000e}0\u0016<mC \tWgc\b\u0010";
        objectArray[102] = "T#hCLT\u0016hlBq\u00a6npd\r\u001c\\\u001cmo\u0019H";
        objectArray[103] = "sL+.C'2\tg*3:aHLjZ:a4v)K<|EqjK+\f";
        objectArray[104] = "\u0006-\u007fXW;Df{Yj\u0435<q=\u0016\u0003n\u0004`s\u001e\u0015";
        objectArray[105] = "hv^\f\u0014\u001ew&U\u0011o@c:P\b\u0003r7~\b_S%hv^\f\u0014\u001ew&U\u0011o";
        objectArray[106] = "nu!_[C47!@\u000b)-'s[@U:0GWGU6,sA;\u0010f%w@[Nl4nW;E9$uA\u0004U23s:";
        objectArray[107] = "\u001d7k)sI@4qm\u001amo\u0014@Y@jgK(jf\u0014K)ui|P";
        objectArray[108] = "XL:\u0019~\u0013EG.MN\n][4\u001d/\u0007A=u\u0004+\u001b\u0006\u0007*\u00162\u000b:\u00044\u00124^\u0000B8E5a";
        objectArray[109] = "7\u0006zr\u001e%uM~s#\u0508\rI;~\u001a'6L8v]";
        objectArray[110] = "m3u{P\u001a00o?9&\u001b\tH\u0000}1Rpu8\u0006\u00110-v\"B";
        objectArray[111] = "\b\u0014YV1|M\u0006\tE@tY\u0014\u0003I,F\tWY\u0017@(H\u000e\u0019\u0011znDY\u0018.";
        objectArray[112] = ",GZ\u001d\u0007!8W^]>.=D\u0002\u0001iyg\u0014^mGq`H\u001e\u001dT8;U";
        objectArray[113] = "B;7\u001f**\f;>UZ\"P}5RZ4Sh1Ue$X\u007f7.";
        objectArray[114] = "%s;%|\u001dn,a ~qg$&\u0005d\r}.<@s\u001f 9c!g\u000f$yZ,m\u001fu2e<f\bsI";
        objectArray[115] = "vH\u0019%\u001b_4\u0003\u001d$&\u020cLC\u0014#\u0019\n!\u001e\u0007sW";
        objectArray[116] = "pu a\u000406=.:k;m u4<l6|.ck)4|(7\u000eo|rs";
        objectArray[117] = ".!*\u0013\u001c\u0015#\u007f$\u0001$\t%ar\u000e_dal~\u0010\u0018^>~g\u0000$] zaU\u001e\u001b,-`j";
        objectArray[118] = "WK^\u001f\u0017+\u0015\u0000Z\u001e*\u0436m@S\u0019\u0015~\u0000\u001d@I[";
        objectArray[119] = "\u007f:@.>$=qD/\u0003\u017bEn\u0006+8`9`Oog";
        objectArray[120] = "\u000ea\u001c&-2\u000em[<]\u00c8?iV06y_7\\!/n?";
        objectArray[121] = "$ZX7'yf\u0011\\6\u001a\u01bf\u001e\u0014\u0018d+1lZ\u0018ma";
        objectArray[122] = "g 2b\u0004wb$6v<\u007fv!9uU|\f gaUu41)iC\u0018";
        objectArray[123] = "\u0016\f_Z[;\u0017\u001d@a\u0389@DE^\n^xAD\u001eP4y\u0001\u0012^^\u000e?\rE_a";
        objectArray[124] = "euL6R<qeHvk8xg\u0010!\u0007\n,+@~V]l*L'\u0013-\u007fc\u0017:k$$'\u0011>\u001b7m|\fF\u0012l)z\b6\u0001%rgp6\u0005ae\"\u0011\"\u0015e%\u001b";
        objectArray[125] = "\u0007\raF\u0015\u001fB\u001f1Ud\u0017V\r;Y\b%\u0006Oa\u000ed\u001f\u0004\u00032S\\\u000eJ\u000b$>";
        objectArray[126] = "\f\tVB\n\u0011I\u001b\u0006Q{\u0019]\t\f]\u0017+\nIQ\u0003F|VE\u0002Y\u0000GI\u0015\tD{";
        objectArray[127] = "A\u00117{\u001b\u001d\u0017N(yQy=k\u0019\u000e,4>pGzT\t@^#,\u000b\u0016B\u0014";
        objectArray[128] = "hDguDMe\u001aig|Bs\u001d+a;R\u001a\u0014i~\u0015Q\"\u0005'v\u0003<hDguDMe\u001aig|";
        objectArray[129] = "b3=1+\u0018 x90\u0016\u010cX807)M5e#gg";
        objectArray[130] = ">u;\u0003=({gk\u0010L oua\u001c \u0012<0;KL|~o{Dv:r8z{";
        objectArray[131] = "\u0015ZjxL\u001b\u0016\u0015.n2\u0004DW\rmV\u0016D+ntW\u0011\u0015\u00111fN\u0001)";
        objectArray[132] = "8\b\u0006)b+zC\u0002(_\u043d\u0002ZKl!p}\u0004\u0011h3";
        objectArray[133] = "Hw|:\u0000r\nm).j\u0138v/$|\u000es\u0017r'>\u0014";
        objectArray[134] = "Vn#=0S\u0003n99JA_~\u0006=!M_~^4{I]>11.JT\u0002";
        objectArray[135] = "\u0007V5x\"RE\u001d1y\u001f\u0226=^4\"eU\u0007\u00188ud";
        objectArray[136] = "\u0002\r\n2\rc@F\u000e30\u02df8\u0006\u00074\u000f6U[\u0014dA";
        objectArray[137] = "x'D/_epx\u000b7T\u0015/y\u0000\u0003Y~!\u001eCwU~?{\u0015#\\dz\u001e\u0016 ^|:!\u0006+IzA";
        objectArray[138] = "b\u001d\u0007\\\u0005z6\u0018YK=fd\u0006-E[vd\u001e\u0002AQ\u001d0\u0006\u0000V\u0002'v\nWW=qg\u0014\u000fW\u0002al\u0003\t,";
        objectArray[139] = "`\u0002kPOG#Ps\u0001Q=>T\t\f]X#\u00063SOA3:0\tO\\;@s[W\r%:";
        objectArray[140] = "_&)N\u0001\u001aO&8\bj\u0013]f4W\u0006!\r k\u0000UvP+3_V\u0019U~0Vj\u001a^t=KU\nUc;0";
        objectArray[141] = "(X_d\u0012Gj\u0013[e/\u0567\u0012\u0017\u001eh\u0016E)\u0012\u001d`Q";
        objectArray[142] = "3.>T\u00144-&%\u000fy )* \u0007.wq\u007f\u007fPy5!={\u0006\u0003+)& ";
        objectArray[143] = "\u001dO\u0005>3\u001b\t_\u0001~\n\u0014\fL]\"]CV\u001c\u0003NsKQ@A>`\u0002\n]";
        objectArray[144] = "\u0003\u0002>[-2F\u0010nH\\:R\u0002dD0\b\u0001F?\u001b\\f\u000e\u0004oIdc\u000fD5#";
        objectArray[145] = "}q6\r\u0011  'x_\u007fzr2&V\u0013H$pw\fG\u001frq4X\u0012'c?<N\u007f";
        objectArray[146] = "ohx;\u001fv$7\">\u001d\u001a9?e\u001b\u0007f75\u007f^\u0010tj\" ?\u0004dnb\u0019";
        objectArray[147] = "\u0001\u0001kfFg_[ot%}\u000fMr\u007fIO[\u000b('\u001d\u0018\u0005N`%YsSV(%%\u007f\u001dC/dN)\u0005\u000b/\u0018";
        objectArray[148] = "5S^3P\u001dw\u0018Z2m]\u000f\b\u001bc\u000fC2\bQs\u000f";
        objectArray[149] = "2(+\u0013E\n<aoL9\u000e0wv(\u0004\u00062i.\u0012[\u0014+y\u0012";
        objectArray[150] = "\u0001PX\u0007\"\u001c\u0006\u0013X\u0010R\u0000\u0019\u0012I\n)m]\u001fE\u0014nW\u0002\r\\\u0004RT\u001c\tZQh\u0012\u0010^[n";
        objectArray[151] = "l<'c:\\=e.tA\u048d\u0006k#e0\u0000in'a$8";
        objectArray[152] = "S50*\u0012l\u0016'`9cd\u00025j5\u000fVQq6icm\u0001'c)\\}\n0eR";
        objectArray[153] = "2NLS\u0000jl\u0014HAcp<\u0002UJ\u000fBhD\u000f\u0013R\u0015(O\tL\u001be;\u0006RQcl`BTU\u0013\u007f)\u0019I-";
        objectArray[154] = "\u0010^\u000b'{:D[U0C<\u0000r\u00031(0\u001f]\u0007;Cd\u0007_\u0010hy\"\u000b\b\u0011W";
        objectArray[155] = "M,[!CJ\u0010?\u000bo.\\\u001a !\u007fBK\u001a:a'RA\rc[a^\u0016\f\\[n\u0014\u0018\u001a1\u0006}DVw";
        objectArray[156] = "\u000fTQX\u0016sATX\u0012f-p\u0014\u0005\u0006V1IU^\b\u001d\u0001\rRQYV8L\t_\u0012f";
        objectArray[157] = "\u0014\"\f\"m{Vi\b#P\u01dd.mM.iy\u0015hN&.";
        objectArray[158] = "wYH)n\u0003 G\u0003}\u0007\u0001-J\u0017)PVs\u001dOE;\u0013v_\u0002(~\u0001&L";
        objectArray[159] = "V;Rn\u0002c\u0014 \u0013*h{N0h/Y.E3\u0018<\u0010uXK\u0011gTs\\;\u0002.\u000fn$";
        objectArray[160] = "bM\u0016#*`8\u000e\u00151k\u0010ws\nf= kJK=3k[\u000eL2b bO\u0017<)\u0010";
        objectArray[161] = "Rhl=FB\f2h/%X\\$u$Ij\u000fa/y\u0018=\b$s9\u001a\u0007N($8%";
        objectArray[162] = "D\tUT=?AI\u0005JG\u012c\"\u0013EIz)IE]\u0001z";
        objectArray[163] = "`c\"N\u0019;\"(&O$\u010bZ,cB\u001d9a)`JZ";
        objectArray[164] = "c{c0\u000f\u0002n%m\"7\u0012w:\f S\u000e|F?vE\u001a|~.8M\f\u0011";
        objectArray[165] = "1(_}Val;\u000f3;wf$;#@ma9\u0001#G}\u000baU>_p{4\u0017>V4\u000bb\u0015x\u0004af?\u0006(J\f";
        objectArray[166] = "y\u0010t\t/B<\u0002$\u001a^A$\u0001*\u001d\t\u0011\u007fWsq3\u00107\u0005#I\"^?\u0013";
        objectArray[167] = "\u001az+_\u0019\u001e_h{Lh\u0016Kzq@\u0004$\u0018?(\u001ahJZ`k\u0018R\fV7j'";
        objectArray[168] = "3T \u00026\u0013m\u000e$\u0010U\t=\u00189\u001b9;i^cCll7\u001b+A)\u0007a\u0003cAU\u000b/\u0016d\u0000>]7^d|";
        objectArray[169] = "\fts,\u0007\u0017\u0016ba1u\u000e\bey'\u0013\u0019)~f'0\u0004\u0011{b1u\u001f\u0013`f{D\u0001Ie;J";
        objectArray[170] = "*\u00036_PY.\u0003pQR x_nFj\u001a#\b7>\u0004\u0018qYiDGJi\bw>";
        objectArray[171] = "5.V~Q\u0019(%B*a\u0002;3$.\u0011\u000e-c\u001eq\u0003\u0017=_\u001do\u0007\u0011he[cP\u0010W";
        objectArray[172] = "tl6\u0007&Z..6\u0018v0$?g+\"Q$(f\u0019F\t}lj\f=Wr91\u000bF\\#=b\u0019yL(*db";
        objectArray[173] = "\u00196uTX{\\$%G)xD'+@~-\u0014vs,F*X4$@V*Ir";
        objectArray[174] = "\u001a)JB]\u0002_;\u001aQ,\nK)\u0010]@8\u001cnK\u0003\u001co_dL[T\u001fL-\u0017F,";
        objectArray[175] = "\u001aFN tWX\rJ!I\u02e7 NOz3P\u001a\bC-2";
        objectArray[176] = "\u0019Y*k8D[\u0012.j\u0005\u01c7#\u0005h%l\u0011\u001b\u0014&-z";
        objectArray[177] = "\u0006=\u001bT4s\u0003}KJN\u0242`'\u000bIse\u000bq\u0013\u0001s";
        objectArray[178] = "1\u0005:{\u0004W,\u000e./4_>\u0011/hY%n\u0004-l\b\u001f1\u00164|4\u001c/\u00122)\u000eZ#E3\u0016";
        objectArray[179] = "ca*LHhyjo\u001a6{e`w]6~$n!\u0011\u000f?\u007f`j!Zmqhj\u001eJffn\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[180] = "n)Sbv\"`%\u0017=K,kJQ\u007fp%i&\u0006a;q";
    }

    private static Class calcClass_265(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundMovePlayerPacketUtil.calcInt_301(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundMovePlayerPacketUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_795(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_796(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_797(long l, long l2) {
        int n = ServerboundMovePlayerPacketUtil.calcInt_301(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundMovePlayerPacketUtil.calcClass_265(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundMovePlayerPacketUtil.calcClass_265(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundMovePlayerPacketUtil.calcField_795(clazz3, string2, clazz2)) != null) {
                    ServerboundMovePlayerPacketUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundMovePlayerPacketUtil.calcField_796(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundMovePlayerPacketUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundMovePlayerPacketUtil.calcClass_265(602679441157391L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_795(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_796(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_797(long l, long l2) {
        int n = ServerboundMovePlayerPacketUtil.calcInt_301(l, l2);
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
                clazz3 = ServerboundMovePlayerPacketUtil.calcClass_265(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundMovePlayerPacketUtil.calcClass_265(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundMovePlayerPacketUtil.calcMethod_795(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundMovePlayerPacketUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundMovePlayerPacketUtil.calcClass_265(602679441157391L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundMovePlayerPacketUtil.calcMethod_796(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundMovePlayerPacketUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundMovePlayerPacketUtil.calcClass_265(602679441157391L, 0L);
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

    private static MethodHandle calcMethodHandle_265(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Y' || c == '\u00c4' || c == '\u00dc' || c == '\u00fc') {
                field = ServerboundMovePlayerPacketUtil.calcField_797(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Y' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundMovePlayerPacketUtil.calcMethod_797(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_322(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundMovePlayerPacketUtil.calcMethodHandle_265(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_340(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil.class, "calcObject_321", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil.class, "calcInt_300", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil.class, "calcObject_322", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

