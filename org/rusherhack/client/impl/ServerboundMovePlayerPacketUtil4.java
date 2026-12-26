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
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$FallOnBlock;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.SettingUtil2;
import org.rusherhack.client.impl.StepMode;
import org.rusherhack.client.impl.StringBufferUtil9;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventLivingEntity;
import org.rusherhack.client.impl.events.game.EventPayload6;
import org.rusherhack.client.impl.events.game.StringBufferUtil2;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ServerboundMovePlayerPacketUtil4
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Float> numberSetting;
    private boolean boolValue;
    private boolean boolValue_1;
    private final ConcurrentLinkedQueue<Packet<?>> concurrentLinkedQueue;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final double[] listOfDouble;
    private final NumberSetting<Integer> numberSetting_1;
    private final BooleanSetting booleanSetting_3;
    private int intValue;
    private final double[] listOfDouble_1;
    private final NumberSetting<Float> numberSetting_2;
    private final double[] listOfDouble_2;
    private final NumberSetting<Float> numberSetting_3;
    private double doubleValue;
    private final double[] listOfDouble_3;
    private final EnumSetting<StepMode> enumSetting;
    private final BooleanSetting booleanSetting_4;
    private float floatValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ServerboundMovePlayerPacketUtil4() {
        long l = longValue ^ 0x284FAFB1D52CL;
        long cfr_ignored_0 = 0x5791CDFEDACCE0L ^ l;
        long cfr_ignored_1 = 0x6607A64528F45CFFL ^ l;
        super("Step", "Quickly step on blocks", ModuleCategory.MOVEMENT);
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil4 = this;
        long cfr_ignored_2 = 0x195BDC92D4EA39D6L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Upwards", 5 >> 2);
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil42 = this;
        long cfr_ignored_3 = 0x79FC80DBAC7A716AL ^ l;
        serverboundMovePlayerPacketUtil4.numberSetting_2 = new NumberSetting<Float>("Height", Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(2.5f)).incremental(0.5);
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil43 = this;
        long cfr_ignored_4 = 0x3C8B0BC443983B6FL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Riding", (2 ^ 3) != 0);
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil44 = this;
        long cfr_ignored_5 = 0xFC81CFC462950FCL ^ l;
        this.enumSetting = new EnumSetting<StepMode>("Mode", StepMode.NCP);
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil45 = this;
        long cfr_ignored_6 = 0x64C5D35F009E7922L ^ l;
        this.booleanSetting_4 = new BooleanSetting("Timer", (2 & 5) != 0).setVisibility(() -> {
            long l = longValue ^ 0x4794A4198A05L;
            if (this.enumSetting.getValue() == StepMode.NCP) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil46 = this;
        long cfr_ignored_7 = 0x21715D70A27A0E6EL ^ l;
        long cfr_ignored_8 = 0x581AC9D0A292B39BL ^ l;
        this.numberSetting_1 = new NumberSetting<Integer>("PacketRate", 4, 2, 10).setVisibility(() -> {
            long l = longValue ^ 0x1AACC5777F3AL;
            if (this.enumSetting.getValue() == StepMode.NCP) {
                return (3 & 5) != 0;
            }
            return false;
        });
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil47 = this;
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil48 = this;
        long cfr_ignored_9 = 0xE1E5D658855DCL ^ l;
        serverboundMovePlayerPacketUtil48.booleanSetting = new BooleanSetting("Reverse", 5 >> 3);
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil49 = this;
        long cfr_ignored_10 = 0x368A78BCEEFE7E08L ^ l;
        serverboundMovePlayerPacketUtil47.booleanSetting_1 = new BooleanSetting("Strict", 5 >> 3);
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil410 = this;
        long cfr_ignored_11 = 0x6DA39A9DBEF1C7BFL ^ l;
        serverboundMovePlayerPacketUtil49.numberSetting = new NumberSetting<Float>("Height", Float.valueOf(2.0f), Float.valueOf(0.5f), Float.valueOf(10.0f)).incremental(0.5);
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil411 = this;
        long cfr_ignored_12 = 0x79517311C2D15B4AL ^ l;
        serverboundMovePlayerPacketUtil47.numberSetting_3 = new NumberSetting<Float>("Speed", Float.valueOf(10.0f), Float.valueOf(0.1f), Float.valueOf(10.0f)).incremental(0.1).setVisibility(() -> {
            long l = longValue ^ 0x58BEA35DF95AL;
            Setting[] settingArray = ElytraFly.getSettingArray_18();
            boolean bl = (Boolean)this.booleanSetting_1.getValue();
            if (settingArray != null) {
                if (!bl) {
                    return (2 ^ 3) != 0;
                }
                bl = false;
            }
            return bl;
        });
        long cfr_ignored_13 = 0x1A77D16440E13334L ^ l;
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil412 = this;
        long cfr_ignored_14 = 0x785CAE2AB6BF0A4CL ^ l;
        long cfr_ignored_15 = 0x5DD1BA947FF9CCB6L ^ l;
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil413 = this;
        double[] dArray = new double[3];
        dArray[2 & 5] = 0.42;
        dArray[3 & 5] = 0.75;
        dArray[2] = 1.0;
        serverboundMovePlayerPacketUtil413.listOfDouble_3 = dArray;
        double[] dArray2 = new double[6];
        dArray2[3 ^ 3] = 0.42;
        dArray2[3 & 5] = 0.75;
        dArray2[2] = 1.0;
        dArray2[3] = 1.16;
        dArray2[4] = 1.23;
        dArray2[5] = 1.2;
        serverboundMovePlayerPacketUtil413.listOfDouble = dArray2;
        double[] dArray3 = new double[8];
        dArray3[5 >> 3] = 0.42;
        dArray3[5 >> 2] = 0.78;
        dArray3[2] = 0.63;
        dArray3[3] = 0.51;
        dArray3[4] = 0.9;
        dArray3[5] = 1.21;
        long cfr_ignored_16 = 0x491DCE2EAF861C12L ^ l;
        dArray3[6] = 1.45;
        long cfr_ignored_17 = 0x5F50E8FDC6C60D0BL ^ l;
        dArray3[7] = 1.43;
        serverboundMovePlayerPacketUtil412.listOfDouble_2 = dArray3;
        double[] dArray4 = new double[10];
        dArray4[2 & 5] = 0.42;
        dArray4[5 >> 2] = 0.821;
        dArray4[2] = 0.699;
        dArray4[3] = 0.599;
        dArray4[4] = 1.022;
        dArray4[5] = 1.372;
        long cfr_ignored_18 = 0x491DCE2EAF861C12L ^ l;
        dArray4[6] = 1.652;
        long cfr_ignored_19 = 0x3A698468FFFB2706L ^ l;
        dArray4[7] = 1.869;
        long cfr_ignored_20 = 0x48F2BC4CD011779BL ^ l;
        dArray4[8] = 2.019;
        long cfr_ignored_21 = 0x116311F78911BCCEL ^ l;
        dArray4[9] = 1.907;
        serverboundMovePlayerPacketUtil412.listOfDouble_1 = dArray4;
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil414 = this;
        this.concurrentLinkedQueue = new ConcurrentLinkedQueue();
        this.floatValue = 1.0f;
        Setting[] settingArray = new Setting[5];
        settingArray[2 & 5] = this.numberSetting_2;
        settingArray[4 ^ 5] = this.booleanSetting_2;
        settingArray[2] = this.enumSetting;
        settingArray[3] = this.booleanSetting_4;
        settingArray[4] = this.numberSetting_1;
        this.booleanSetting_3.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 >> 2] = this.booleanSetting_1;
        settingArray2[2 ^ 3] = this.numberSetting;
        settingArray2[2] = this.numberSetting_3;
        this.booleanSetting.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[2 & 5] = this.booleanSetting_3;
        settingArray3[5 >> 2] = this.booleanSetting;
        this.registerSettings(settingArray3);
    }

    private void doDoubleArray(double[] dArray, double d) {
        block10: {
            block9: {
                ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil4;
                int n;
                ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil42;
                block5: {
                    int n2;
                    long l = longValue ^ 0x1508F8BC783L;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    serverboundMovePlayerPacketUtil42 = this;
                    int n3 = n2 = 3 ^ 3;
                    while (n3 < dArray.length) {
                        block8: {
                            ServerboundMovePlayerPacket.class_2829 class_28292;
                            block7: {
                                block6: {
                                    double d2 = dArray[n2] * Math.min(d, 1.0);
                                    Minecraft class_3102 = Globals.Minecraft;
                                    LocalPlayer class_7462 = class_3102.player;
                                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                    Minecraft SaveAllCommand = Globals.Minecraft;
                                    LocalPlayer class_7464 = SaveAllCommand.player;
                                    Minecraft class_3105 = Globals.Minecraft;
                                    LocalPlayer class_7465 = class_3105.player;
                                    Minecraft SaveOffCommand = Globals.Minecraft;
                                    LocalPlayer class_7466 = SaveOffCommand.player;
                                    class_28292 = new ServerboundMovePlayerPacket.class_2829(((Entity)class_7462).method_23317(), ((Entity)ChatTypeDecoration).method_23318() + d2, ((Entity)class_7464).method_23321(), ((Entity)class_7465).method_24828(), ((Entity)class_7466).horizontalCollision);
                                    n = n2;
                                    if (settingArray == null) break block5;
                                    if (settingArray == null) break block6;
                                    if (n <= (Integer)serverboundMovePlayerPacketUtil42.numberSetting_1.getValue()) break block7;
                                    n = serverboundMovePlayerPacketUtil42.concurrentLinkedQueue.add((Packet<?>)class_28292) ? 1 : 0;
                                }
                                if (settingArray != null) break block8;
                            }
                            Minecraft SaveOnCommand = Globals.Minecraft;
                            LocalPlayer class_7467 = SaveOnCommand.player;
                            ServerboundMovePlayerPacket.class_2829 class_28293 = class_28292;
                            ClientPacketListener TrapezoidHeight = class_7467.connection;
                            ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28293);
                        }
                        n3 = ++n2;
                    }
                    serverboundMovePlayerPacketUtil4 = serverboundMovePlayerPacketUtil42;
                    if (settingArray == null) break block9;
                    n = ((Boolean)serverboundMovePlayerPacketUtil4.booleanSetting_4.getValue()).booleanValue();
                }
                if (n == 0) break block10;
                serverboundMovePlayerPacketUtil42.floatValue = 1.0f / (float)dArray.length;
                serverboundMovePlayerPacketUtil4 = serverboundMovePlayerPacketUtil42;
            }
            serverboundMovePlayerPacketUtil4.intValue = 4 ^ 5;
        }
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x6374E0741B52L;
        this.floatValue = 1.0f;
        SettingUtil2.util9.method(3 >> 2);
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x44C8F5BEFD60L;
        return this.enumSetting.getDisplayValue();
    }

    @Subscribe
    private void setEventTimerSpeed(EventTimerSpeed object) {
        block3: {
            float f;
            block2: {
                long l = longValue ^ 0x3DBE057B18D2L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil4 = object2;
                Object object2 = object;
                object = serverboundMovePlayerPacketUtil4;
                float f2 = ((ServerboundMovePlayerPacketUtil4)object).floatValue - 1.0f;
                f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (settingArray == null) break block2;
                if (f == false) break block3;
                f = 3 & 5;
            }
            Object object3 = object2;
            ((EventTimerSpeed)object3).setSpeed(((ServerboundMovePlayerPacketUtil4)object).floatValue);
            ((EventTimerSpeed)object3).setOverrideTimer((boolean)f);
        }
    }

    @Subscribe
    private void setEventPayload6(EventPayload6 object) {
        long l = longValue ^ 0x379911EEBB03L;
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil4 = object2;
        Object object2 = object;
        object = serverboundMovePlayerPacketUtil4;
        ((ServerboundMovePlayerPacketUtil4)object).concurrentLinkedQueue.clear();
    }

    @Subscribe
    private void setStringBufferUtil2(StringBufferUtil2 stringBufferUtil2) {
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil4;
        block8: {
            block9: {
                Object object;
                block10: {
                    boolean bl;
                    Setting[] settingArray;
                    block7: {
                        Object object2;
                        block5: {
                            block6: {
                                block4: {
                                    long l = longValue ^ 0x10A8652367BBL;
                                    settingArray = ElytraFly.getSettingArray_18();
                                    serverboundMovePlayerPacketUtil4 = serverboundMovePlayerPacketUtil42;
                                    StringBufferUtil2 stringBufferUtil22 = stringBufferUtil2;
                                    ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil42 = ((EventLivingEntity)stringBufferUtil22).getclass_1309();
                                    if (serverboundMovePlayerPacketUtil42 == null) break block4;
                                    Minecraft class_3102 = Globals.Minecraft;
                                    object2 = class_3102.player;
                                    if (settingArray == null) break block5;
                                    if (object2 != null) break block6;
                                }
                                return;
                            }
                            object2 = serverboundMovePlayerPacketUtil42;
                        }
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        LocalPlayer class_7462 = MonsterRoomFeature.player;
                        Object object3 = object2;
                        bl = ((Entity)object3).equals((Object)class_7462);
                        if (settingArray == null) break block7;
                        if (bl) break block8;
                        bl = (Boolean)serverboundMovePlayerPacketUtil4.booleanSetting_2.getValue();
                    }
                    if (!bl) break block9;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    object = SaveAllCommand.player;
                    if (settingArray == null) break block10;
                    LocalPlayer ChatTypeDecoration = object;
                    if (((Entity)ChatTypeDecoration).method_49694() == null) break block8;
                    object = serverboundMovePlayerPacketUtil42;
                }
                Minecraft class_3105 = Globals.Minecraft;
                Object object4 = object;
                LocalPlayer class_7464 = class_3105.player;
                Entity class_12972 = ((Entity)class_7464).method_49694();
                if (((Entity)object4).equals((Object)class_12972)) break block8;
            }
            return;
        }
        stringBufferUtil2.setFloat_15(((Float)serverboundMovePlayerPacketUtil4.numberSetting_2.getValue()).floatValue());
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x4CD81E571E73L;
        this.concurrentLinkedQueue.clear();
    }

    @Subscribe
    private void setEventMoveFallOnBlock(EventMove$FallOnBlock object) {
        block10: {
            Object object2;
            block8: {
                block9: {
                    int n;
                    Setting[] settingArray;
                    block6: {
                        block7: {
                            block5: {
                                block4: {
                                    long l = longValue ^ 0x4BBAA267D082L;
                                    settingArray = ElytraFly.getSettingArray_18();
                                    ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil4 = object3;
                                    Object object3 = object;
                                    object = serverboundMovePlayerPacketUtil4;
                                    n = ((ServerboundMovePlayerPacketUtil4)object).boolValue;
                                    if (settingArray == null) break block4;
                                    if (n == 0) break block5;
                                    double d = ((EventMove)object3).getY() - 0.0;
                                    n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                                }
                                if (settingArray == null) break block6;
                                if (n < 0) break block7;
                            }
                            return;
                        }
                        ((ServerboundMovePlayerPacketUtil4)object).boolValue = 3 ^ 3;
                        object2 = object3;
                        if (settingArray == null) break block8;
                        n = ((EventMove$FallOnBlock)object2).getBlock() instanceof SlimeBlock;
                    }
                    if (n != 0) break block9;
                    object2 = object3;
                    if (settingArray == null) break block8;
                    if (!(((EventMove$FallOnBlock)object2).getBlock() instanceof BedBlock)) break block10;
                }
                object2 = object3;
            }
            ((EventMove)object2).setY(0.0);
        }
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send eventPacket$Send) {
        block2: {
            boolean bl;
            block3: {
                Packet<?> class_25962;
                Packet<?> class_25963;
                Setting[] settingArray;
                block1: {
                    long l = longValue ^ 0x6E666F29182DL;
                    settingArray = ElytraFly.getSettingArray_18();
                    class_25963 = this;
                    class_25962 = this = eventPacket$Send.getPacket();
                    if (settingArray == null) break block1;
                    if (!(class_25962 instanceof ServerboundMovePlayerPacket)) break block2;
                    class_25962 = this;
                }
                ServerboundMovePlayerPacket class_28282 = (ServerboundMovePlayerPacket)class_25962;
                bl = class_25963.concurrentLinkedQueue.isEmpty();
                if (settingArray == null) break block3;
                if (bl) break block2;
                bl = class_25963.concurrentLinkedQueue.contains(class_28282);
            }
            if (!bl) {
                eventPacket$Send.setCancelled((2 ^ 3) != 0);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(stage=Stage.ALL)
    private void setEventLivingEntity(EventLivingEntity var1_1) {
        block23: {
            block24: {
                block25: {
                    block26: {
                        block21: {
                            block22: {
                                block20: {
                                    var2_2 = ServerboundMovePlayerPacketUtil4.longValue ^ 85002362190074L;
                                    var4_3 = ElytraFly.getSettingArray_18();
                                    var5_4 = this;
                                    var8_5 = var1_1;
                                    this = var8_5.getclass_1309();
                                    if (this == null) break block20;
                                    var11_6 = Globals.Minecraft;
                                    v0 /* !! */  = var11_6.player;
                                    if (var4_3 == null) break block21;
                                    if (v0 /* !! */  != null) break block22;
                                }
                                return;
                            }
                            v0 /* !! */  = this;
                        }
                        var14_7 = Globals.Minecraft;
                        var18_8 = var14_7.player;
                        var17_9 /* !! */  = v0 /* !! */ ;
                        v1 = ((Entity)var17_9 /* !! */ ).equals((Object)var18_8);
                        if (var4_3 == null) break block23;
                        if (v1 != 0) break block24;
                        if (!((Boolean)var5_4.booleanSetting_2.getValue()).booleanValue()) break block25;
                        var21_10 = Globals.Minecraft;
                        v2 /* !! */  = var21_10.player;
                        if (var4_3 == null) break block26;
                        var24_11 = v2 /* !! */ ;
                        if (((Entity)var24_11).method_49694() == null) break block24;
                        v2 /* !! */  = this;
                    }
                    var27_12 = Globals.Minecraft;
                    var30_13 = var27_12.player;
                    var34_14 = ((Entity)var30_13).method_49694();
                    var33_15 /* !! */  = v2 /* !! */ ;
                    v1 = (int)((Entity)var33_15 /* !! */ ).equals((Object)var34_14);
                    if (var4_3 == null) break block23;
                    if (v1 != 0) break block24;
                }
                return;
            }
            v1 = StringBufferUtil9.CONST_1818[var1_1.getStage().ordinal()];
        }
        switch (v1 ? 1 : 0) {
            case 1: {
                var38_16 = Attributes.STEP_HEIGHT;
                var37_17 = this;
                var5_4.doubleValue = ((LivingEntity)var37_17).method_45325(var38_16);
                v3 = (Boolean)var5_4.booleanSetting_3.getValue();
                if (var4_3 == null) ** GOTO lbl51
                if (!v3) ** GOTO lbl56
                v3 = var5_4.concurrentLinkedQueue.isEmpty();
lbl51:
                // 2 sources

                if (var4_3 == null) ** GOTO lbl55
                if (!v3) ** GOTO lbl56
                var41_18 = this;
                v3 = ((Entity)var41_18).method_24828();
lbl55:
                // 2 sources

                if (v3) break;
lbl56:
                // 3 sources

                return;
            }
            case 2: {
                var6_19 = var1_1.getFloat_9();
                if (var5_4.enumSetting.getValue() != StepMode.NCP) break;
                var44_20 = Globals.Minecraft;
                var48_21 = var44_20.player;
                var47_22 = this;
                v4 = ((Entity)var47_22).equals((Object)var48_21);
                if (var4_3 != null) {
                    if (v4 == 0) break;
                    cfr_temp_0 = var6_19 - var5_4.doubleValue;
                    v4 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                }
                if (var4_3 != null) {
                    if (v4 <= 0) break;
                    cfr_temp_1 = var6_19 - 1.0;
                    v4 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                }
                if (var4_3 != null) {
                    if (v4 <= 0) {
                        v5 = var5_4;
                        v5.doDoubleArray(v5.listOfDouble_3, var6_19);
                        return;
                    }
                    cfr_temp_2 = var6_19 - 1.5;
                    v4 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                }
                if (var4_3 != null) {
                    if (v4 <= 0) {
                        v6 = var5_4;
                        v6.doDoubleArray(v6.listOfDouble, var6_19);
                        return;
                    }
                    cfr_temp_3 = var6_19 - 2.0;
                    v4 = cfr_temp_3 == 0.0 ? 0 : (cfr_temp_3 < 0.0 ? -1 : 1);
                }
                v7 = var5_4;
                if (v4 <= 0) {
                    v7.doDoubleArray(var5_4.listOfDouble_2, var6_19);
                    return;
                }
                v7.doDoubleArray(var5_4.listOfDouble_1, var6_19);
                return;
            }
        }
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x5343E9AAEEDEL;
        ServerboundMovePlayerPacketUtil4 serverboundMovePlayerPacketUtil4 = object2;
        Object object2 = object;
        object = serverboundMovePlayerPacketUtil4;
        ((ServerboundMovePlayerPacketUtil4)object).concurrentLinkedQueue.clear();
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL)
    private void setEventPlayerUpdate(EventPlayerUpdate var1_2) {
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
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ServerboundMovePlayerPacketUtil4.longValue = VectorUtil.calcUtil3_2(2456215411951997523L, 5833366780208849106L, MethodHandles.lookup().lookupClass()).calcLong_10(12043968638358L);
                        ServerboundMovePlayerPacketUtil4.listOfObject = new Object[166];
                        ServerboundMovePlayerPacketUtil4.listOfString_2 = new String[166];
                        ServerboundMovePlayerPacketUtil4.doVoid_803();
                        ServerboundMovePlayerPacketUtil4.map = new HashMap<K, V>(13);
                        var11 = ServerboundMovePlayerPacketUtil4.longValue ^ 123413494133545L;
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
                        var20_3 = new String[12];
                        var18_4 = 0;
                        var17_5 = "P\u00ec\u0005T\u00bc\u008a\u0092\u0015\u00ec8\u008bQ\u0006SYz\u0010\u00d9\u00f2\u0013W\u00b0\u00cf-\u00d4a{FX\u0084L\u0015\u00f5(\u00fe\u001e\u00d4\u0004\u0082\u000b}\u00d6\u00de\u00fe\u00877\u00ad\u00ae\u0086\u00ca\u00feQQ|\u0010R A\u00ba\u0099\u00c6\u00e6\u00e5\u00ff\u00c0P\u00cf\u00be\u00fb\u00df)\u00a8\u00ab\u00a2\u0010\u00ac^\u00a4\u00bd\u007f\u0098WYP\u00f3[\u0097\u00ff\u00d9pq\u0010\u00bd\u009d\r.\u00ac\u00d7F\u0017\u0089\u00b2D*\u0093\u00f7\u0013\u00c5\u0010*'V\u00e5\u00a1\u00b3\u00f0\t\u00c0*\u008dN\u0084\u00da\u0096-\u0010\"\tk\u00a8\u00ae\u00bc\u00cf^p\u00aa\u00a9\u00ca\u00efe\u001e\u00a5\u0010\u0083\u0011\u00dd\u008f\u008f\u00be\u0089\u00a5+\u0097D\u0086\u00f5\u00eb\u00c0\u00e9\u00102\u0014\u00e0\u0099\u00cd\u00d4\r\u00eebJ\u0091\u0097\u0085\u008e\u00b0W \"\u00c9\u00b4|\u0098\u00af\u0004\u00a9\u0014V\u00ed\u0004\u00a4[\u00ff\u00a5\u001b\u00f6\u00ce\u00ff\u0004\u00db\u0011\u00b8\u00ad9d\u0082\u00eb\u008ac\u00dd";
                        var19_6 = "P\u00ec\u0005T\u00bc\u008a\u0092\u0015\u00ec8\u008bQ\u0006SYz\u0010\u00d9\u00f2\u0013W\u00b0\u00cf-\u00d4a{FX\u0084L\u0015\u00f5(\u00fe\u001e\u00d4\u0004\u0082\u000b}\u00d6\u00de\u00fe\u00877\u00ad\u00ae\u0086\u00ca\u00feQQ|\u0010R A\u00ba\u0099\u00c6\u00e6\u00e5\u00ff\u00c0P\u00cf\u00be\u00fb\u00df)\u00a8\u00ab\u00a2\u0010\u00ac^\u00a4\u00bd\u007f\u0098WYP\u00f3[\u0097\u00ff\u00d9pq\u0010\u00bd\u009d\r.\u00ac\u00d7F\u0017\u0089\u00b2D*\u0093\u00f7\u0013\u00c5\u0010*'V\u00e5\u00a1\u00b3\u00f0\t\u00c0*\u008dN\u0084\u00da\u0096-\u0010\"\tk\u00a8\u00ae\u00bc\u00cf^p\u00aa\u00a9\u00ca\u00efe\u001e\u00a5\u0010\u0083\u0011\u00dd\u008f\u008f\u00be\u0089\u00a5+\u0097D\u0086\u00f5\u00eb\u00c0\u00e9\u00102\u0014\u00e0\u0099\u00cd\u00d4\r\u00eebJ\u0091\u0097\u0085\u008e\u00b0W \"\u00c9\u00b4|\u0098\u00af\u0004\u00a9\u0014V\u00ed\u0004\u00a4[\u00ff\u00a5\u001b\u00f6\u00ce\u00ff\u0004\u00db\u0011\u00b8\u00ad9d\u0082\u00eb\u008ac\u00dd".length();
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
                            var20_3[var18_4++] = ServerboundMovePlayerPacketUtil4.calcString_765(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00d8\u00b7w\u001d\u00df\u0000*/\u0005\u0098a\u00c6dD\u009c\u000b\u0010\u0082\u001e\u009dvQ\u0003\u001b\u0003Xy\u00e4#0\u00f9C\u009f";
                            var19_6 = "\u00d8\u00b7w\u001d\u00df\u0000*/\u0005\u0098a\u00c6dD\u009c\u000b\u0010\u0082\u001e\u009dvQ\u0003\u001b\u0003Xy\u00e4#0\u00f9C\u009f".length();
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
                            var20_3[var18_4++] = ServerboundMovePlayerPacketUtil4.calcString_765(var21_9).intern();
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
                ServerboundMovePlayerPacketUtil4.listOfString = var20_3;
                ServerboundMovePlayerPacketUtil4.listOfString_1 = new String[12];
                ServerboundMovePlayerPacketUtil4.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[9];
                var3_13 = 0;
                var4_14 = "\u00c4\n\u0018W'\u00b6\u00eb\u008b\u00b8U\u00e0\u00b1\u0003~\u00a8\u0089\u00dbe\u00cd\u00d4!y\u00af3\u00aa\u0094\u00bd\u0081V\u0090Y\u009dP\u00ce\u00f8\u0097jC\u00a1B\u00ec\u00a1h\u00aal[\u001cK$>\u001c\u00f4a\u00c0\u00cc\u0083";
                var5_15 = "\u00c4\n\u0018W'\u00b6\u00eb\u008b\u00b8U\u00e0\u00b1\u0003~\u00a8\u0089\u00dbe\u00cd\u00d4!y\u00af3\u00aa\u0094\u00bd\u0081V\u0090Y\u009dP\u00ce\u00f8\u0097jC\u00a1B\u00ec\u00a1h\u00aal[\u001cK$>\u001c\u00f4a\u00c0\u00cc\u0083".length();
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
                    var4_14 = "N\u00ab<<jj\u00f4\u00ef\u00e0~\u000e\ft\u00d98\u0006";
                    var5_15 = "N\u00ab<<jj\u00f4\u00ef\u00e0~\u000e\ft\u00d98\u0006".length();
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
        ServerboundMovePlayerPacketUtil4.listOfLong = var6_12;
        ServerboundMovePlayerPacketUtil4.listOfInteger = new Integer[9];
        ServerboundMovePlayerPacketUtil4.listOfString[8] = "\u007fl*\u00f8v'\u00d7\u0085";
        ServerboundMovePlayerPacketUtil4.listOfString[11] = "}IR\u00d9\u00b4X>\u00a1";
        ServerboundMovePlayerPacketUtil4.listOfString_2[1] = "java/lang/Void";
        ServerboundMovePlayerPacketUtil4.listOfString_2[4] = "java/lang/Boolean";
        ServerboundMovePlayerPacketUtil4.listOfString_2[5] = "java/lang/Float";
        ServerboundMovePlayerPacketUtil4.listOfString_2[9] = "java/lang/Integer";
        ServerboundMovePlayerPacketUtil4.listOfString_2[12] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_379(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_765(byte[] byArray) {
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

    private static String calcString_766(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x49E6;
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
            ServerboundMovePlayerPacketUtil4.listOfString_1[n2] = ServerboundMovePlayerPacketUtil4.calcString_765(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_982(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ServerboundMovePlayerPacketUtil4.calcString_766(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1113(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_977(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x69C1;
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
            ServerboundMovePlayerPacketUtil4.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_978(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ServerboundMovePlayerPacketUtil4.calcInt_977(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1114(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_979(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 17;
            case 2 -> 40;
            case 3 -> 50;
            case 4 -> 42;
            case 5 -> 57;
            case 6 -> 41;
            case 7 -> 53;
            case 8 -> 8;
            case 9 -> 11;
            case 10 -> 44;
            case 11 -> 51;
            case 12 -> 1;
            case 13 -> 13;
            case 14 -> 20;
            case 15 -> 3;
            case 16 -> 9;
            case 17 -> 54;
            case 18 -> 28;
            case 19 -> 39;
            case 20 -> 0;
            case 21 -> 37;
            case 22 -> 36;
            case 23 -> 21;
            case 24 -> 14;
            case 25 -> 29;
            case 26 -> 16;
            case 27 -> 24;
            case 28 -> 38;
            case 29 -> 55;
            case 30 -> 35;
            case 31 -> 31;
            case 32 -> 10;
            case 33 -> 48;
            case 34 -> 45;
            case 35 -> 4;
            case 36 -> 33;
            case 37 -> 52;
            case 38 -> 56;
            case 39 -> 7;
            case 40 -> 61;
            case 41 -> 19;
            case 42 -> 46;
            case 43 -> 63;
            case 44 -> 12;
            case 45 -> 59;
            case 46 -> 6;
            case 47 -> 2;
            case 48 -> 23;
            case 49 -> 32;
            case 50 -> 60;
            case 51 -> 47;
            case 52 -> 5;
            case 53 -> 26;
            case 54 -> 18;
            case 55 -> 58;
            case 56 -> 34;
            case 57 -> 43;
            case 58 -> 22;
            case 59 -> 15;
            case 60 -> 62;
            case 61 -> 30;
            case 62 -> 49;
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
        ServerboundMovePlayerPacketUtil4.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_803() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ">\u000fz\u001e}y \u0007`Q0c:\ry\r!i:\u001a\"<<b7\u001b~\r6b \"e\u00118i0?y\u001a&i";
        objectArray[1] = Void.TYPE;
        ServerboundMovePlayerPacketUtil4.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = "@Cx7KE\\YzkQQLZ1zUYJ_k7P]_]1\u03d6";
        objectArray[3] = "C$&JsU_>$\u0016iAO=o\u0007mII85JhM\\:o\u0197";
        objectArray[4] = Boolean.TYPE;
        ServerboundMovePlayerPacketUtil4.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = Float.TYPE;
        ServerboundMovePlayerPacketUtil4.listOfString_2[5] = "java/lang/Float";
        objectArray[6] = "L\u0013r:.eP\tpf4q@\n;w0yF\u000fa:5}S\r;\u03d1";
        objectArray[7] = "I\"PB\u0007#I\"G\u001e\u000b,SiG\u0000\u000b9T\u0018\u0012_^";
        objectArray[8] = "G0h\u001ch;G0\u007f@d4]{\u007f^d!Z\n.\u0007<d";
        objectArray[9] = Integer.TYPE;
        ServerboundMovePlayerPacketUtil4.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = "6Hu\n$k*RwV>\u007f:Q<G9l<\u0014aA\"j0Tu\n\u0014q6VwE8M<NfM8y";
        objectArray[11] = "F\u001a\u0018\u0016jvF\u001a\u000fJfy\\Q\u000fTfl[ [\f1";
        objectArray[12] = Double.TYPE;
        ServerboundMovePlayerPacketUtil4.listOfString_2[12] = "java/lang/Double";
        objectArray[13] = "\u001dy/\u0016j\u0010\u001dy8Jf\u001f\u000728Tf\n\u0000Ch\t7";
        objectArray[14] = "e~p0J\u0007ydrlP\u0013ig9}W\u0000o\"d{L\u0006cbp0k\u0017~x~p_";
        objectArray[15] = "\fI \u000euC\u0007F1A\u0014M\fM5\u001b";
        objectArray[16] = "\u00137um\u0007H\u00188d\"dE\r>";
        objectArray[17] = "ZlEq\u0019}FvG-\u0003iVu\f<\u0004zP0Q:\u001f|\\pEq%}X|G-8mAjK1\f";
        objectArray[18] = ">*\u007f}QL>*h!]C$ah?]V#\u0010:f\r";
        objectArray[19] = "\u001br\u0001Q\u0017\t\u0010}\u0010\u001ep\u000b\u0005v\u0010UK";
        objectArray[20] = "DIF\u001f\u001e9OFWPr:ADU\u001f^";
        objectArray[21] = ">^\u001b`8\"\"D\u0019<\"62GR-&>4B\b`#:!@R\u013e";
        objectArray[22] = "R\u001fb0i\u0002{&~*k^a2n) Of!hl}I}'d,i\u0002Z6y6gBnh";
        objectArray[23] = "*<*&x?6&(zb+&%ckf#  9&k:,`\nde($\">";
        objectArray[24] = "N\bUnq#R\u0012W2k7B\u0011\u001c#o?D\u0014Fnb&HTW6f8U\t\u001c0o7X\u001f@nF D\u0014F\rl D";
        objectArray[25] = "\u0002~jYp'\u001edh\u0005j3\u000eg#\u0014n;\bbyYc\"\u0004\"h\u0001g<\u0019\u007f#\u0007n3\u0014i\u007fYG$\bby:m$\b(K\u0016n>\"bO\u001bm1\u0006";
        objectArray[26] = "CboR=qCbx\u000e1~Y)x\u00101k^X)Nd ";
        objectArray[27] = "\u0017CBx\u0018J\u000bY@$\u0002^\u001bZ\u000b5\u0005M\u001d\u001fV3\u001eK\u0011_Bx/Q\r\\v3\u001eK\u0011_B";
        objectArray[28] = "I\u001cJrS_U\u0006H.IKE\u0005\u0003?MCC\u0000YrHGV\u0002\u0003\u0129";
        objectArray[29] = "5s@P\u0003c)iB\f\u0019w9j\t\u001d\u001d\u007f?oSP\u0010f3/B\b\u0014x.r\t\u001d\u001d\u007f?oSP4`?oS*\u0018{?st\u000e\u0014s>";
        objectArray[30] = "ENK\u0006:EEN\\Z6J_\u0005\\D6_Xt\u000e\u001an\u001b";
        objectArray[31] = "L\r\u001bM}dP\u0017\u0019\u0011gp@\u0014R\u0000cxF\u0011\bMf|S\u0013R\u0006ytM\u000b\u000fMhpN\u001aR\u0433";
        objectArray[32] = "\u0000\u001ak\u0015\u007f\u0018\u0000\u001a|Is\u0017\u001aQ|Ws\u0002\u001d .\b\"H";
        objectArray[33] = "MM\f-XXQW\u000eqBLATE`FDGQ\u001f-C@RSEf\\HLK\u0018-MLOZE\u00ec";
        objectArray[34] = "\\\rb\u000b\f\u0002W\u0002sDd\u0002Y\r`";
        objectArray[35] = "\u0010@\u000eT2C\fZ\f\b(W\u001cYG\u0019,_\u001a\\\u001dT!F\u0016\u001c\f\f%X\u000bAG\u0014%B\b]\u001b\u0011ns\tW\u0007\u000e\u0010W\u001cY\f\u000e";
        objectArray[36] = "{YS\u0001k\u0013gCQ]q\u0007w@\u001aLv\u0014q\u0005QY|\b`\u0005@Vi\u0003:nBJw\u0012WJZL|\nxJVC|";
        objectArray[37] = "K\t1H4.K\t&\u00148!QB&\n84V3wRj";
        objectArray[38] = "l\f\u00014@Up\u0016\u0003hZA`\u0015Hy^If\u0010\u00124[Ms\u0012H\u0230";
        objectArray[39] = ",6\\`i/,6K<e 6}K\"e51\f\u001e}<";
        objectArray[40] = "\u001eJ6%{ \u0002P4ya4\u0012S\u007fhe<\u0014V%%`8\u0001T\u007f\u0294";
        objectArray[41] = "8%2&\r98%%z\u00016\"n%d\u0001#%\u001ft;X";
        objectArray[42] = "~*m5xnb0oibzr3$xfrt6~5kkxv\u007focwbvey`~r,y5Zwp!oiCua-~";
        objectArray[43] = "\u0000\u0010K5,p\u001c\nIi6d\f\t\u0002x1w\nLIm;k\u001bL_o?b\nL\u007fo?b\n";
        objectArray[44] = "3\\\u001dKv;/F\u001f\u0017l/?ET\u0006h'9@\u000eKe>5\u0000\u001f\u0013a (]T\u0015h/%K\bKA89@\u000e5h/%K\b0t*=Z\u001f";
        objectArray[45] = "\np\u0001Iu3\u0016j\u0003\u0015o'\u0006iH\u0004k/\u0000l\u0012If6\f,\u0007\u0004d#\u0016q\t\u0015th\u0000l\u0012\u000es?KK+\u000e\u007f/\u000bN\t\u0004f*5n\u0007\u001eb4";
        objectArray[46] = "b4\"rX\u0015~. .B\u0001n-k?F\th(1rK\u0010dh#9K\u0014x4 rG\u000fi3)9\u00044b!\"0O\u0001o* \u0011E\u0004x* ";
        objectArray[47] = ".k.\"];2q,~G/\"rgoC'$w=\"N>(7<xF\"27\u0019`N7$k\u001cxF\"2";
        objectArray[48] = "\u0001e\f7\u0013E(\\\u0010-\u0011\u00192H\u0000.Z\b5[\u0006k\u0007\u000e.]\n+\u0013E\tL\u00171\u001d\u0005=\u0012";
        objectArray[49] = "OXT =@SBV|'TCA\u001dm#\\EDG .EI\u0004Uk.AUXV \"ZD__kaxONFb*vA^Vi GY";
        objectArray[50] = "\u001a\u0000\u001fX8N\u0006\u001a\u001d\u0004\"Z\u0016\u0019V\u0015&R\u0010\u001c\fX+K\u001c\\\r\u0002#W\u0006\\1\u0002/V \u0006\u0011\u001a9";
        objectArray[51] = "/\u000b\u0007OsY$\u0004\u0016\u0000\u000eA7\u0003\u001fI";
        objectArray[52] = "a\u001eC/\u0017|}\u0004As\rhm\u0007\nb\t`k\u0002P/\u0004ygBQu\fe}BKc\u000flm\u0018W/5eo\u0015As(l}\u001fEf\u0000";
        objectArray[53] = "3#V-\\i-+Lb\u0014i7!T%\u001drw\u0000O#\u001ey8,s9\u0002l5+E>";
        objectArray[54] = "{ONU28gUL\t(,wV\u0007\u0018,$qS]U!=}\u0013O\u001e!9aOLU-\"pHE\u001en\u0000{Y\\\u0017%";
        objectArray[55] = "N@#:Htgy? J(}m/#\u00019z~)f\\?ax%&HtFi8<F4r7";
        objectArray[56] = "-svn\b\u0005-sa2\u0004\n78a,\u0004\u001f0I4x]\\";
        objectArray[57] = "(\u0019";
        objectArray[58] = "^\u001a";
        objectArray[59] = "n1";
        objectArray[60] = "\t/";
        objectArray[61] = "7; M\u0003\u0015+!\"\u0011\u0019\u0001;\"i\u0000\u001e\u0012=g\"\u0015\u0014\u000e,g3\u001a\u0001\u0005v\f1\u0006\u001f\u0014";
        objectArray[62] = ".l\u007f%kW.lhygX4'hggM3V>:5\n";
        objectArray[63] = "\u000f\u001e";
        objectArray[64] = "_tJM7`CnH\u0011-tSm\u0003\u0000)|UhYM,x@j\u0003\u01f0";
        objectArray[65] = "a<";
        objectArray[66] = "(?F5e]!\u007f\u0016/\u0018\u000b-c#3r9,s\u0004/~\r:\u000fAt{Z%q\np)\\q\u000f\bt(\t m\u0001,db";
        objectArray[67] = "r)r\u0018/R; 6V\u0016\u04e8K01\u0019hB-mvQn";
        objectArray[68] = "\u001176Jm%X>r\u0004T\u024c(&>\n?-Fq4\u0013+";
        objectArray[69] = "$!;(r2x&}vCn,6\"\u007f/\\}wy\"~\u000bxp3i*j~18jy\u000bq,>h.wqz0zC";
        objectArray[70] = "\u007f\u001bw:\u000bVrOz^\u001c\u0003}\u007ft>\rU.\u0001p8\u0007\u0001\u0011D!:\u0013\u0013{\u001fy1Ko";
        objectArray[71] = ".N\fG7f\u007f\u000b\u0019DNzs\u000b\u0002J\"H$KR\u0017~\u001f%K\u0006K2u~\u0013\r\u0013N";
        objectArray[72] = "h\u0005b+X\t)\u0001\"y6<M2\u0012\u0007{gh\u0005b+X\t)\u0001\"y";
        objectArray[73] = "0\b\"qY~a\u0000so3,:\u0003yyZ \u0003\ryi^FfXyrO,=\u0000r*3";
        objectArray[74] = ".I\u001a\u0014\\7=P[\u00125`7]\u0002\u0000b7m\r_l\u0005h*@\u000b\u0010\u0005>$R";
        objectArray[75] = "q8P\n\u0011>h7DQ),p1V\u000fO!\ro\u0012\nO2g4J\u0001\u0017N";
        objectArray[76] = "5\u001c5\u001b~=dY \u0018\u0007!hY;\u0016k\u0013?\u001e`K>D5C'\u0001j85\u0015)\u0013\u0007";
        objectArray[77] = "lPV\u00048~.\u0004@^:\u001b:\u0003Rg6r:\u0003.@:~>U\u0017\fsz.n";
        objectArray[78] = "\u0011:fdxx\n?hi\u0013}\u001f%\u0011j~|\b8:yOg\u00174,\u0014(:\u0016?*~sb\u001dgVd)6\u001984mqzr";
        objectArray[79] = "w\u0007\u001f4rZwQX+6( YM(`\u007fr\u0007\u001fr5(w\u0002Q=eIqCZ>6";
        objectArray[80] = "f8R7_\u0016/1\u0016yf\u047a_|Fx^J$8\u0011l\n";
        objectArray[81] = "F\u0016r41J\u0017\u001e#*[\fB\u001e0<\u001c\u001c+Aq5=\u000eA\u001a)>erF\u0016r41J\u0017\u001e#*[";
        objectArray[82] = "n#[#SK\"j_3h\u0015h?_.\u0001\u0016\u0012mW#\u0018\u0017t.Y\"\u0012r";
        objectArray[83] = "q\u0003\u001b;$\u0007-\u0004]e\u0015[y\u0014\u0002lyi.TR1%>/T\u0006miTt\f\r5\u0015";
        objectArray[84] = ",%bc\u0014.e,&--\u03d2\u0015g+h\u0015=x5\"4O>";
        objectArray[85] = "|\u0003!=y4qW,Yljt\u001b\"8av\u0012\u000e+!=2l\n-+i\r)[/?{gr\u0003$g\u0007";
        objectArray[86] = "xoH\u001b\b1/eQ\u000fa>tuB\u001d\u00042tbQ\u0014aotbH\u001d\u001do\"lZp\u000b.buQ\u001e\\${a8";
        objectArray[87] = "F;7V u\u0017~\"UYi\u001b~9[5[O2i\u0004a\fFd%L4pF2+^Y<\u0010~)Q%<Fp;<ij\nr4@i<\u0004`YLc<\u001dc;E;pv";
        objectArray[88] = ")\u0016X?]s~\u001cA+4f.\u001bv5O|)\u0006L5HlC^\u0011iTx=\u0001H>VaC\rY$_t-ZS=K\u001d";
        objectArray[89] = "$$DL\u0016Dhm@\\-%\u001f\u000f}'Q\r=?\u001a\u001e\u001dD9/";
        objectArray[90] = "|-BQ\u0006Y-hWR\u007fE!hL\\\u0013wv/\u0017\u0002@ |rPK\u0012\\|$^Y\u007f";
        objectArray[91] = "D\u0003\u0010A't\u0015F\u0005B^h\u0019F\u001eL2ZJ\u0003F\u0012^6H^\u0018W4m\u0010U@+";
        objectArray[92] = "y:o+A\u001c$}'-0\u0015v|\u00124K\u0002\u007fi/\u000bY\u001efm^'U\u0018g~f3T\u0011$\u0000";
        objectArray[93] = "\u00050\u001d\u0017g4\u0003+\u001d\u0017\u001cc\b7/\u001e{g\u0006K\u0004\u0010 l\u0007w\u0000\u0007\u007fse";
        objectArray[94] = "y\u0016\u000f2\u007f5tB\u0002V`wZ\u0017\u001d*p\f,N\u00010}fw\u0016\nh\u0001";
        objectArray[95] = "\u0015YI\u0004\u0019_\bYM\u001c`\u024cq\u001aI\t\u0003\u0002N\u0019W\u001f\f9\u0001\u001b\u0002\r\u0001[\bCNf";
        objectArray[96] = "\u00117u\u001c\u0011X\n-5AwQ\u0001(VX\u001eQ\u0001TqT\u0012UWm=\u001d\u0016El";
        objectArray[97] = "\u0001+%y6*\f\u007f(\u001d0~\u0002,Ot(kUp1p.a\u0001O";
        objectArray[98] = "p\u0015\u0019dJ\"7RY6M\u001d3A\u000f:]a$V;6Za(J\u000f &$sOX?Xow\u001d^k&ms\u001c\u000b:Dd+P`";
        objectArray[99] = "Z)\u0012,uPNu\r2\u000e\u010c<u\u00023>\u0006\u0005)\u0005u`7";
        objectArray[100] = ",WO[fs?N\u000e]\u000f$5CWOXso\u0013\u000b#?,(^^_?z&L";
        objectArray[101] = "^\u007fVH7l\u0017v\u0012\u0006\u000e\u01b0g=\u001fC6\u007f\no\u0016\u001fl|g4I\u0004~`\u001b4\u001f\nl\r\u0017>\u001f\u0013oo\u001efSx";
        objectArray[102] = "f;Z;\u007fR$/X:C\u02a1Zh\u0017:|\u0003k(M-z";
        objectArray[103] = "[)@MK;Fk\u0015\u00137\"T1\u0003\u001fp2=n\u0005\u001dTg\u0002m\u001b\u000b[\\[)@MK;Fk\u0015\u00137";
        objectArray[104] = "\u00048Gn\boG?Q8rp\u0013 h:\ts==c)\u0015r\u001c7,hNk\u001c'F3\u0016`D[";
        objectArray[105] = "V\n\u0001`@^\u0015\r\u00176:_N\u0017\r>WeE\u000f\u0006\u0005]EI\u0015\u000b:\\>XSZ6[\\Q\u000b\u0016]";
        objectArray[106] = "\u0017,G9\u000f1FiR:v-JiI4\u001a\u001f\u001a*\u0016hv8\u001d%B2\u00141Ei)";
        objectArray[107] = "b\\h\u0003\u001aT>[.]+\u0000~JxWPmnWi\t\u0014\u0013jQc]+V;SwOA\rcX/3";
        objectArray[108] = "N 3<={Ct>X(&M-#X3x\u0010/8:: \\D";
        objectArray[109] = ")?P\u001dQ<`6\u0014Sh\u0089\u0010.X]\u00034~yRD\u0017";
        objectArray[110] = "eC&\u0000\u0003yy\u0017&\u0001z\u008f\u000bJ\u007f\u0007B u\u0001{UDt\u000b";
        objectArray[111] = ">\u0001S\beoz\u001aS\u000e\u001at;#L_uq-\u0013+\u000b&q&\u0003AP~z~\u007f";
        objectArray[112] = "L'\u0002@\n}Re\u001f\u001e;lQk>\u001aC~@\u0017\u0003\u0010Eg\u0004g\u001a\u001fQ<<";
        objectArray[113] = "aA]A\u001a^0\u0004HBcB<\u0004SL\u000fphH\f\u001aS')\u0001OS\n\u001e:\u0018\u000eUc";
        objectArray[114] = "@N50C\u0017\tGq~z\u0228y\u000b%k\n\u0013\u001fH+j\u0000";
        objectArray[115] = "6\u0015\u001bsTl;P\u001fr)[\u0000w(\u0006dX\u001b)\u0014\u007fW.:[\u0019:S/";
        objectArray[116] = "MP\u0013}7UJ^\u0017'OBHW\u0004)\bR!\r\u0010/?YGN\u001e.5<MP\u0013}7UJ^\u0017'O";
        objectArray[117] = "02W\u0000t)&$\u0016F\u001a\u007fA8\rZf-y,\fS%S3/\nDdk'.\u0003\u0007\u001a";
        objectArray[118] = "%\u0007\u0017\u0014;G,GG\u000eF\u0017!Kw\u0006\"\u0005!7@\u000f>BsID\t4\u0016L";
        objectArray[119] = "0zS\u0005\u0005\u0011ys\u0017K<\u0013\t:QZ_K69OLP";
        objectArray[120] = "r`1]Ju)n}T;,yd\r\u001f]5hoq\u001f\u000b;z\u0002=IG9u~=\u001fI+\u00182kSK$d2=]YI";
        objectArray[121] = "TFH!Mz\u001dO\fot\u04f5m\u0004\u0001*Li\u0000V\bv\u0016j";
        objectArray[122] = "$\u0010j.)%e\u0014*|G\f\u001b*\u001c\u0016\u0000\u0016\u001b1S5*r?\u0013=t.2m";
        objectArray[123] = "]/Y_\u0014=\u0004?\u0002\u000e*4W=kXA8W=3\f[k\u0002q\u0003\u000e\u0015kVA";
        objectArray[124] = "\u0004_\u000f]\u0019T\\V\u0011DI-\u0011g\u0011D\u001aQC_\u0005E\u0013\u0012=\u0015\u0006C\u0004S\u0005\u0001\u0007JG-";
        objectArray[125] = ",\"[\u001b]Ne+\u001fUd\u0244\u0015`\u0012\u0010\\]x2\u001bL\u0006^";
        objectArray[126] = "\u001eN5-\u0019A\u0011\f8'uUN\u001e`$\"\u0002\u0011C;H\u000f\u0004P\bg8\u0012ZN\u0001";
        objectArray[127] = "4=p&aJ(`r*_\n!zZ$9\u001a!bu 3qw:u+#\u001b,b~s_\u0001v6z,=\b.z\u0011";
        objectArray[128] = "z|\u001fz\u0010{q2Kq!\u0156\u0000wTq\u0010(b|\u001a%\u001b";
        objectArray[129] = "\u0001l<0j@[c9$\u000eKP`e:by\u0000&:m1.\u0000m5e>\u001e\u0002#51\u000e^\u0007,n<lW_`\u0005";
        objectArray[130] = "gOAru\rq\f\u001dq\u000e\u000bqA\u001dtb9-\rL\u0013>\b`M\u0010o>^n_}#h\u0012lP\u0001#>\u001c~=Mur\u001eqAM#|\f\u001cF\u000f/o\u0015\u007fPLsln";
        objectArray[131] = "S\\\u000f{\u001fBY\u001fMhpV^\u001b`\u0015@KO\u0017\\i@\u001dA\u00051eJ\u001dX\u0006Sl\u0012Q3";
        objectArray[132] = "b4cu\u0013C3qvvj_?qmx\u0006mn<3.V:1p\u007fp\u0016\u0004/v1tj";
        objectArray[133] = "+p=yf<8i|\u007f\u000fk2d%mX<h4{\u0001?c/y,}?5!k";
        objectArray[134] = "\u0006\u001fedj\u0004\u000bKh\u0000lZ\f\u001f\u000fitERDqmrO\u0006{";
        objectArray[135] = "lQc`:\u0017\u007f\u0011>;\u00000EuY=|L1\u00178.<\u0011j";
        objectArray[136] = "\u00104\u001e qPY=ZnH\u01af)p\nop\fR4]{$";
        objectArray[137] = "/|\u0014\u0007\u001b=; \u000b\u0019`\u01bdI~\u0014\u000e\u0003av}\n\u0018\fZ";
        objectArray[138] = "\"t[<QY9qU1:\\,k04WJ-\u0017P7UDz(S)CKAgQ|QF#n\t0:";
        objectArray[139] = "\\D\u0014^6\u001f\u0015MP\u0010\u000f\u0089e\u0000\u0000\u00117C\u001eDW\u0005c";
        objectArray[140] = "E\t3nQr\f^59\\\u001b\u05f49kn\f&\fP16\u0006y\u0007";
        objectArray[141] = "oGl4&\u0001r\u00059jZ\bm\\;w\u0004\u000fmF?\u000ba\u001dfXi4b\u0003pWR";
        objectArray[142] = "\\\u0014U\u0016,+\u0015\u001d\u0011X\u0015\u00b4e\u0001HLq4\\\f\u001cA";
        objectArray[143] = "\u0013\u001a\u0018\u001cI1B_\r\u001f0-N_\u0016\u0011\\\u001f\u001e\u001cGG0s\u001fG\u0010\nZ(GLHv";
        objectArray[144] = "\u0001<L\u0004j<PyY\u0007\u0013+PhF\u0002Dx\u0000:\u001cn(yUc^\u0004s!^;";
        objectArray[145] = "\u001fC&ey'\u0010\u0001+o\u00153O\u0013slBd\u0011D+\u0000%d@\u0014nyt!U\u0017";
        objectArray[146] = "Y\u0010(W\fb\u0010\u0019l\u00195\u028d`\u0001 \u0017^j\u000eV*\u000eJ";
        objectArray[147] = " \n+QS:i\u0003o\u001fj\u0519\u0019\u001b#\u0011\u00012wL)\b\u0015";
        objectArray[148] = "\u000f\u000b\u0019.%[F\u0002]`\u001cS6\u001c[`#\u000b\u000e\u0010\u000frz:ZK\u001e!-\u0002V\u001f\fx\u001c";
        objectArray[149] = "\u001f+dNP<NnqM) BnjCE\u0012\u0012-5\u001d)~\u0013vlXC%K}4$";
        objectArray[150] = "\tE+\"\r\u0016\u000eK/xu\u001e\u0003Z\u001fr\u0011\u0002\b&\u007fr\u001e\u000f\u0000@<|\u001f\u0005e";
        objectArray[151] = "\u0015\u001f0&g\u001bQH$rZ\u001bG\u000e\u0011\u007f!\u0001@\u0013+\u007f&\u0011*Kv#:\u0005T\u0014/t8\u001c*M\"ab]Q\tuu6`";
        objectArray[152] = "552bz\u001buo%d\u0011\u021f\u000f?i9wVed12/*\u007f>e6pHvf)]";
        objectArray[153] = "\u001eYVV:\bWP\u0012\u0018\u0003\u023e'\u001b\u001f];\u001bJI\u0016\u0001a\u0018";
        objectArray[154] = "\u0003Atp#YJH0>\u001a\u0418:\u0005`?\"\u0005AA7+v";
        objectArray[155] = "pWOqd)9^\u000b?]\u020aI\u0017\n%;4#LR.c";
        objectArray[156] = "J X\u0000\u0015\u007fW~F\tvj]cG\u001c\u001aX\t/\u001fAH\u000fKm\u001b\u001a\rl].G\u0019v4\f{A\u0007\u001coTp\u0019{";
        objectArray[157] = "H|\u0018\u000bbM\u00199\r\b\u001bZ\u0019(\u0012\rL\u000fIyJa'DA(\u0012\u000f}KD<";
        objectArray[158] = "?\u0016Z\u001fvPnSO\u001c\u000fLbST\u0012c~5\u0014\u000fL?)?IH\u0005bU?\u001fF\u0017\u000f";
        objectArray[159] = "YW)m\u0002J\u0010^m#;\u0409`\u0013=\"\u0003\u0016\u001bWj6W";
        objectArray[160] = "\u001d@oi{Z\u0016\u000e;bJ\u0277gSoi4I\u0001\u000e(!2";
        objectArray[161] = "7&7]pTfc\"^\tHjc9Pez:/c\u0006\tVu#8Lj@6\u007f;7";
        objectArray[162] = "T]c\fE'\u001dT'B|\u0557m\u001d&X\u001a:\u0007F~SB";
        objectArray[163] = "o^\u001dP\u0012\u0003&WY\u001e+\u0576V\u0015\u0002\u001c[\u000f*\u0015T\u0012I";
        objectArray[164] = "\u0005@_ a\u0016\u0016@T`]\u0003\u0001-\u0003al\u0003\u0006W\f#a\t";
        Object[] objectArray2 = objectArray;
        objectArray[165] = "\u0011\rn\n.A\u001bN,\u0019AA\u001cJ\u0001dqH\rF=\u0018q\u001e\u0003TP";
    }

    private static Class calcClass_713(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundMovePlayerPacketUtil4.calcInt_979(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundMovePlayerPacketUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2139(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2140(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2141(long l, long l2) {
        int n = ServerboundMovePlayerPacketUtil4.calcInt_979(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundMovePlayerPacketUtil4.calcClass_713(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundMovePlayerPacketUtil4.calcClass_713(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundMovePlayerPacketUtil4.calcField_2139(clazz3, string2, clazz2)) != null) {
                    ServerboundMovePlayerPacketUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundMovePlayerPacketUtil4.calcField_2140(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundMovePlayerPacketUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundMovePlayerPacketUtil4.calcClass_713(1065522368793579L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2139(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2140(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2141(long l, long l2) {
        int n = ServerboundMovePlayerPacketUtil4.calcInt_979(l, l2);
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
                clazz3 = ServerboundMovePlayerPacketUtil4.calcClass_713(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundMovePlayerPacketUtil4.calcClass_713(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundMovePlayerPacketUtil4.calcMethod_2139(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundMovePlayerPacketUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundMovePlayerPacketUtil4.calcClass_713(1065522368793579L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundMovePlayerPacketUtil4.calcMethod_2140(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundMovePlayerPacketUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundMovePlayerPacketUtil4.calcClass_713(1065522368793579L, 0L);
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

    private static MethodHandle calcMethodHandle_713(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Q' || c == '\u00ec' || c == '\u00e7' || c == '\u00c4') {
                field = ServerboundMovePlayerPacketUtil4.calcField_2141(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Q' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ec' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundMovePlayerPacketUtil4.calcMethod_2141(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_983(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundMovePlayerPacketUtil4.calcMethodHandle_713(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1115(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil4.class, "calcObject_982", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil4.class, "calcInt_978", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil4.class, "calcObject_983", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

