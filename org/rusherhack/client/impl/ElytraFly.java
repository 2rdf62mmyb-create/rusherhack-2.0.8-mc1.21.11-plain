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
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinFireworkRocketEntity;
import org.rusherhack.client.api.accessors.entity.IMixinLivingEntity;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundMovePlayerPacket;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.client.impl.CipherUtil19;
import org.rusherhack.client.impl.CipherUtil23;
import org.rusherhack.client.impl.EntityUtil4;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.Mode2;
import org.rusherhack.client.impl.Mode25;
import org.rusherhack.client.impl.Mode32;
import org.rusherhack.client.impl.Mode43;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPayload5;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ElytraFly
extends ToggleableModule {
    public final BooleanSetting booleanSetting;
    public final BooleanSetting booleanSetting_1;
    private boolean boolValue;
    public int intValue;
    private final NumberSetting<Integer> numberSetting;
    private final Timer timer;
    public boolean boolValue_1;
    private final NumberSetting<Float> numberSetting_1;
    private final NumberSetting<Double> numberSetting_2;
    public final BooleanSetting booleanSetting_2;
    private final NullSetting nullSetting;
    private FireworkRocketEntity FireworkRocketEntity;
    private final BooleanSetting booleanSetting_3;
    private final NullSetting nullSetting_1;
    private final NumberSetting<Double> numberSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final NumberSetting<Float> numberSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final NumberSetting<Integer> numberSetting_5;
    private net.minecraft.world.entity.player.Input net.minecraft.world.entity.player.Input;
    private final BooleanSetting booleanSetting_6;
    public final NumberSetting<Double> numberSetting_6;
    public int intValue_1;
    private final NumberSetting<Integer> numberSetting_7;
    private final NullSetting nullSetting_2;
    private final BooleanSetting booleanSetting_7;
    private final NumberSetting<Double> numberSetting_8;
    private final BooleanSetting booleanSetting_8;
    private final Timer timer_1;
    public final BooleanSetting booleanSetting_9;
    public final NumberSetting<Double> numberSetting_9;
    private float floatValue;
    private final BooleanSetting booleanSetting_10;
    private final NullSetting nullSetting_3;
    private final ConcurrentLinkedQueue<Packet<?>> concurrentLinkedQueue;
    private final NumberSetting<Double> numberSetting_10;
    private final BooleanSetting booleanSetting_11;
    private double doubleValue;
    private final NumberSetting<Float> numberSetting_11;
    private final BooleanSetting booleanSetting_12;
    public final NumberSetting<Integer> numberSetting_12;
    private final NullSetting nullSetting_4;
    private final NumberSetting<Integer> numberSetting_13;
    private final EnumSetting<Mode43> enumSetting;
    private final NullSetting nullSetting_5;
    private final BooleanSetting booleanSetting_13;
    private final NumberSetting<Integer> numberSetting_14;
    private final BooleanSetting booleanSetting_14;
    private final NumberSetting<Integer> numberSetting_15;
    private final NumberSetting<Float> numberSetting_16;
    private final BooleanSetting booleanSetting_15;
    private final Timer timer_2;
    public final NumberSetting<Integer> numberSetting_17;
    private final NumberSetting<Double> numberSetting_18;
    public final EnumSetting<Mode25> enumSetting_1;
    private final BooleanSetting booleanSetting_16;
    private final BooleanSetting booleanSetting_17;
    private final EnumSetting<Mode32> enumSetting_2;
    private final NumberSetting<Float> numberSetting_19;
    public final NumberSetting<Integer> numberSetting_20;
    public final NumberSetting<Double> numberSetting_21;
    private final BindSetting bindSetting;
    private final NumberSetting<Float> numberSetting_22;
    private float floatValue_1;
    private final BooleanSetting booleanSetting_18;
    private final BooleanSetting booleanSetting_19;
    private boolean boolValue_2;
    private final BooleanSetting booleanSetting_20;
    private int intValue_2;
    private final BooleanSetting booleanSetting_21;
    private final BooleanSetting booleanSetting_22;
    private final BooleanSetting booleanSetting_23;
    private final BooleanSetting booleanSetting_24;
    private final EnumSetting<Mode2> enumSetting_3;
    private final BooleanSetting booleanSetting_25;
    private final ConcurrentLinkedQueue<Long> concurrentLinkedQueue_1;
    public final NumberSetting<Float> numberSetting_23;
    private final NullSetting nullSetting_6;
    private boolean boolValue_3;
    private final NumberSetting<Integer> numberSetting_24;
    private final NumberSetting<Float> numberSetting_25;
    private final BooleanSetting booleanSetting_26;
    private final NumberSetting<Double> numberSetting_26;
    private final BooleanSetting booleanSetting_27;
    private final CipherUtil23 cipherUtil23;
    private final BooleanSetting booleanSetting_28;
    public static ElytraFly elytraFly;
    private final NumberSetting<Double> numberSetting_27;
    public final NumberSetting<Double> numberSetting_28;
    private float floatValue_2;
    private final BooleanSetting booleanSetting_29;
    public final BooleanSetting booleanSetting_30;
    public boolean boolValue_4;
    private final NumberSetting<Integer> numberSetting_29;
    public Timer timer_3;
    public int intValue_3;
    private final BooleanSetting booleanSetting_31;
    private int intValue_4;
    private final BooleanSetting booleanSetting_32;
    private final BooleanSetting booleanSetting_33;
    private boolean boolValue_5;
    private final NumberSetting<Double> numberSetting_30;
    public boolean boolValue_6;
    public final BooleanSetting booleanSetting_34;
    private final NumberSetting<Float> numberSetting_31;
    private final BooleanSetting booleanSetting_35;
    public int intValue_5;
    private final NumberSetting<Float> numberSetting_32;
    public final BooleanSetting booleanSetting_36;
    private static Setting[] listOfSetting;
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
    private boolean getBool_5() {
        block25: {
            block26: {
                block24: {
                    block23: {
                        block22: {
                            var1_2 = ElytraFly.longValue ^ 36262484877473L;
                            var3_3 = ElytraFly.getSettingArray_18();
                            var4_4 = this;
                            v0 = ((Boolean)var4_4.booleanSetting_4.getValue()).booleanValue();
                            if (var3_3 != null) {
                                if (v0 == 0) {
                                    return 5 >> 3;
                                }
                                v0 = ((Boolean)var4_4.booleanSetting_15.getValue()).booleanValue();
                            }
                            if (var3_3 != null) {
                                if (v0 != 0) {
                                    var7_5 = Globals.Minecraft;
                                    var10_6 = var7_5.player;
                                    cfr_temp_0 = ((Entity)var10_6).method_36455() - 0.0f;
                                    v0 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                                    if (var3_3 != null) {
                                        if (v0 < 0) {
                                            return (boolean)(3 & 4);
                                        } else {
                                            ** GOTO lbl-1000
                                        }
                                    }
                                } else lbl-1000:
                                // 3 sources

                                {
                                    var13_7 = Globals.Minecraft;
                                    var17_8 = EquipmentSlot.CHEST;
                                    var16_9 = var13_7.player;
                                    var20_10 = ((LivingEntity)var16_9).method_6118(var17_8);
                                    v0 = (int)ItemUtils.isGlideable(var20_10);
                                }
                            }
                            if (var3_3 == null) break block22;
                            if (v0 != 0) ** GOTO lbl-1000
                            v0 = ((Boolean)EntityUtil4.entityUtil4.booleanSetting_2.getValue()).booleanValue();
                            if (var3_3 == null) break block22;
                            if (v0 != 0) {
                                v0 = (int)EntityUtil4.entityUtil4.boolValue;
                                if (var3_3 != null) {
                                    ** if (v0 == 0) goto lbl-1000
                                } else {
                                    ** GOTO lbl37
                                }
                            }
                            ** GOTO lbl-1000
lbl37:
                            // 2 sources

                            break block22;
lbl-1000:
                            // 2 sources

                            {
                                v0 = 1;
                                ** GOTO lbl45
                            }
lbl-1000:
                            // 2 sources

                            {
                                v0 = 0;
                            }
                        }
                        v1 = var0_1 = v0;
                        if (var3_3 == null) break block23;
                        if (v1 != 0) break block24;
                        v1 = 2 & 5;
                    }
                    return (boolean)v1;
                }
                var5_11 = var4_4.calcDouble_4((boolean)(4 ^ 5));
                cfr_temp_1 = var5_11 - 4.0;
                v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                if (var3_3 != null) {
                    if (v2 > 0) {
                        var4_4.boolValue_5 = 3 & 5;
                    }
                    v2 = (double)var4_4.timer_3.passed(500.0);
                }
                if (var3_3 == null) break block25;
                if (v2 == false) break block26;
                cfr_temp_2 = var5_11 - 4.0;
                v2 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
                if (var3_3 == null) break block25;
                if (v2 <= 0) {
                    v2 = (double)var4_4.boolValue_5;
                    if (var3_3 != null) {
                        if (v2 == false) {
                            return (boolean)(2 ^ 3);
                        } else {
                            ** GOTO lbl78
                        }
                    } else {
                        ** GOTO lbl77
                    }
                }
                break block26;
lbl77:
                // 2 sources

                break block25;
            }
            v2 = (double)false;
        }
        return (boolean)v2;
    }

    public double calcDouble_4(boolean bl) {
        int n;
        long l = longValue ^ 0x7A993D1F88B1L;
        Vec3[] class_243Array = class_243Array2;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        Vec3[] class_243Array2 = ((Entity)class_7462).method_5829();
        Vec3[] class_243Array3 = new Vec3[5];
        class_243Array3[3 ^ 3] = new Vec3(class_243Array2.minX, class_243Array2.minY, class_243Array2.minZ);
        class_243Array3[3 & 5] = new Vec3(class_243Array2.maxX, class_243Array2.minY, class_243Array2.minZ);
        class_243Array3[2] = new Vec3(class_243Array2.maxX, class_243Array2.minY, class_243Array2.maxZ);
        class_243Array3[3] = new Vec3(class_243Array2.minX, class_243Array2.minY, class_243Array2.maxZ);
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        class_243Array3[4] = ((Entity)ChatTypeDecoration).method_73189();
        class_243Array2 = class_243Array3;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        double d = 999.0;
        int n2 = class_243Array2.length;
        int n3 = n = 3 & 4;
        while (n3 < n2) {
            block6: {
                BlockHitResult class_39652;
                Vec3 VanillaChestLoot;
                block5: {
                    BlockHitResult class_39653;
                    Vec3 PlayerWallHeadBlock = VanillaChestLoot = class_243Array2[n];
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    class_39652 = BlockHitResultUtil.calcclass_3965_14(new ClipContext(PlayerWallHeadBlock, PlayerWallHeadBlock.method_1023(0.0, 5.0, 0.0), ClipContext.class_3960.COLLIDER, bl ? ClipContext.class_242.NONE : ClipContext.class_242.ANY, (Entity)SaveAllCommand.player));
                    if (settingArray == null) break block5;
                    if (class_39652.method_17783() != HitResult.class_240.BLOCK) break block6;
                    class_39652 = class_39653;
                }
                double d2 = class_39652.method_17784().method_1022(VanillaChestLoot);
                n3 = d2 == d ? 0 : (d2 < d ? -1 : 1);
                if (settingArray == null) continue;
                if (n3 < 0) {
                    d = d2;
                }
            }
            n3 = ++n;
        }
        return d;
    }

    @Subscribe(stage=Stage.PRE)
    private void setEventUpdate_1(EventUpdate object) {
        block9: {
            Object object2;
            block7: {
                block3: {
                    FireworkRocketEntity class_16712;
                    block8: {
                        Setting[] settingArray;
                        block6: {
                            boolean bl;
                            block5: {
                                Minecraft class_3102;
                                block4: {
                                    block2: {
                                        long l = longValue ^ 0x6AE3DB47D86BL;
                                        settingArray = ElytraFly.getSettingArray_18();
                                        ElytraFly elytraFly = object3;
                                        Object object3 = object;
                                        object = elytraFly;
                                        class_3102 = Globals.Minecraft;
                                        if (settingArray == null) break block2;
                                        Minecraft MonsterRoomFeature = class_3102;
                                        if (MonsterRoomFeature.player == null) break block3;
                                        class_3102 = Globals.Minecraft;
                                    }
                                    if (settingArray == null) break block4;
                                    Minecraft SaveAllCommand = class_3102;
                                    if (SaveAllCommand.level == null) break block3;
                                    class_3102 = Globals.Minecraft;
                                }
                                Minecraft class_3105 = class_3102;
                                LocalPlayer class_7462 = class_3105.player;
                                bl = ((LivingEntity)class_7462).method_6128();
                                if (settingArray == null) break block5;
                                if (bl) break block6;
                                object2 = object;
                                if (settingArray == null) break block7;
                                bl = ((Mode25)((Object)((ElytraFly)object2).enumSetting_1.getValue())).equals((Object)Mode25.BOUNCE);
                            }
                            if (!bl) break block3;
                            object2 = object;
                            if (settingArray == null) break block7;
                            if (!((ElytraFly)object2).boolValue_4) break block3;
                        }
                        Object object4 = object;
                        ((ElytraFly)object4).intValue += 5 >> 2;
                        Object object5 = object4;
                        class_16712 = ((ElytraFly)object5).FireworkRocketEntity;
                        if (settingArray == null) break block8;
                        if (class_16712 == null) break block9;
                        Object object6 = object;
                        class_16712 = ((ElytraFly)object6).FireworkRocketEntity;
                    }
                    FireworkRocketEntity class_16713 = class_16712;
                    ((Entity)class_16713).method_31472();
                    return;
                }
                object2 = object;
            }
            ((ElytraFly)object).intValue = 5 >> 3;
            Object var24_11 = null;
            Object object7 = object2;
            ((ElytraFly)object7).FireworkRocketEntity = var24_11;
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL)
    private void setEventMove(EventMove var1_1) {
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

    private boolean isEnabled_938() {
        LocalPlayer class_7462;
        ElytraFly elytraFly;
        Setting[] settingArray;
        block7: {
            block8: {
                boolean bl;
                block5: {
                    block6: {
                        long l = longValue ^ 0x14D4935F9DACL;
                        settingArray = ElytraFly.getSettingArray_18();
                        elytraFly = elytraFly2;
                        bl = (Boolean)elytraFly.booleanSetting_10.getValue();
                        if (settingArray == null) break block5;
                        if (!bl) break block6;
                        Minecraft class_3102 = Globals.Minecraft;
                        class_7462 = class_3102.player;
                        if (settingArray == null) break block7;
                        LocalPlayer ChatTypeDecoration = class_7462;
                        if (((LivingEntity)ChatTypeDecoration).method_6128()) break block8;
                    }
                    bl = false;
                }
                return bl;
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            class_7462 = MonsterRoomFeature.player;
        }
        LocalPlayer class_7464 = class_7462;
        ElytraFly elytraFly2 = ((Entity)class_7464).method_18798();
        double cfr_ignored_1 = Math.sqrt(((Vec3)elytraFly2).x * ((Vec3)elytraFly2).x + ((Vec3)elytraFly2).z * ((Vec3)elytraFly2).z) * 20.0;
        double d = elytraFly.calcDouble_4((3 & 5) != 0) - 1.0;
        double d2 = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        if (settingArray != null) {
            if (d2 < 0) {
                return (2 ^ 3) != 0;
            }
            d2 = 0.0;
        }
        return (boolean)d2;
    }

    @Subscribe
    private void setEventInputTick(EventInputTick eventInputTick) {
        block19: {
            PlayerInput$Builder playerInput$Builder;
            boolean bl;
            block24: {
                Setting[] settingArray;
                block23: {
                    ElytraFly elytraFly;
                    block22: {
                        boolean bl2;
                        block11: {
                            block12: {
                                block21: {
                                    boolean bl3;
                                    block20: {
                                        block18: {
                                            boolean bl4;
                                            block16: {
                                                block17: {
                                                    block15: {
                                                        block13: {
                                                            block14: {
                                                                long l = longValue ^ 0x78B68E8BA962L;
                                                                elytraFly = this;
                                                                Minecraft class_3102 = Globals.Minecraft;
                                                                LocalPlayer class_7462 = class_3102.player;
                                                                bl2 = ((LivingEntity)class_7462).method_6128();
                                                                settingArray = ElytraFly.getSettingArray_18();
                                                                bl = ((Mode25)((Object)elytraFly.enumSetting_1.getValue())).equals((Object)Mode25.BOUNCE);
                                                                if (settingArray == null) break block11;
                                                                if (!bl) break block12;
                                                                bl4 = (Boolean)elytraFly.booleanSetting_27.getValue();
                                                                if (settingArray == null) break block13;
                                                                if (!bl4) break block14;
                                                                bl4 = bl2;
                                                                if (settingArray == null) break block13;
                                                                if (bl4) break block15;
                                                            }
                                                            bl4 = elytraFly.boolValue_2;
                                                        }
                                                        if (settingArray == null) break block16;
                                                        if (!bl4) break block17;
                                                    }
                                                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                                                    ((IMixinLivingEntity)MonsterRoomFeature.player).setNoJumpDelay(5 >> 3);
                                                    eventInputTick.getInput().jump((3 & 5) != 0);
                                                    elytraFly.boolValue_2 = 2 & 5;
                                                }
                                                bl4 = (Boolean)elytraFly.booleanSetting_12.getValue();
                                            }
                                            boolean bl5 = bl4;
                                            bl3 = (Boolean)elytraFly.booleanSetting_14.getValue();
                                            if (settingArray == null) break block18;
                                            if (!bl3) break block19;
                                            bl3 = bl5;
                                        }
                                        if (settingArray == null) break block20;
                                        if (!bl3) break block21;
                                        bl3 = bl2;
                                    }
                                    if (!bl3) break block19;
                                }
                                eventInputTick.getInput().forward(5 >> 2);
                                return;
                            }
                            bl = ((Mode25)((Object)elytraFly.enumSetting_1.getValue())).equals((Object)Mode25.CONTROL);
                        }
                        if (settingArray == null) break block22;
                        if (!bl) break block19;
                        bl = bl2;
                    }
                    if (settingArray == null) break block23;
                    if (!bl) break block19;
                    bl = ((Mode2)((Object)elytraFly.enumSetting_3.getValue())).equals((Object)Mode2.AIM);
                }
                if (settingArray == null) break block24;
                if (!bl) break block19;
                playerInput$Builder = eventInputTick.getInput();
                if (settingArray == null) break block19;
                bl = playerInput$Builder.jump();
            }
            if (bl) {
                playerInput$Builder = eventInputTick.getInput().forward((4 ^ 5) != 0);
            }
        }
    }

    /*
     * Exception decompiling
     */
    private boolean isEnabled_940() {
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

    private void setString(String object) {
        block0: {
            long l = longValue ^ 0x28AF79B33161L;
            ElytraFly elytraFly = object2;
            Object object2 = object;
            object = elytraFly;
            if (!((Boolean)((ElytraFly)object).booleanSetting_11.getValue()).booleanValue()) break block0;
            ChatUtils.print((String)object2);
        }
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe(stage=Stage.POST, priority=-100)
    private void setEventPacketReceive_1(EventPacket$Receive var1_1) {
        block6: {
            block7: {
                block5: {
                    block4: {
                        var2_2 = ElytraFly.longValue ^ 124530160668576L;
                        var4_3 = ElytraFly.getSettingArray_18();
                        var6_4 = this;
                        this = var1_1.getPacket();
                        v0 = this instanceof ClientboundSetEntityMotionPacket;
                        if (var4_3 == null) ** GOTO lbl23
                        if (v0 == 0) ** GOTO lbl-1000
                        v0 = ((ClientboundSetEntityMotionPacket)this).method_11818();
                        var7_5 = Globals.Minecraft;
                        var10_6 = var7_5.player;
                        v1 = ((Entity)var10_6).method_5628();
                        if (var4_3 == null) break block4;
                        if (v0 != v1) ** GOTO lbl-1000
                        v0 = (int)var1_1.isCancelled();
                        if (var4_3 != null) {
                            ** if (v0 != 0) goto lbl-1000
lbl-1000:
                            // 1 sources

                            {
                                v0 = 2 ^ 3;
                                ** GOTO lbl26
                            }
                        }
                        ** GOTO lbl23
lbl-1000:
                        // 3 sources

                        {
                            v0 = 0;
lbl23:
                            // 3 sources

                            v1 = 1;
                        }
                    }
                    v2 = var5_7 = v0;
                    if (var4_3 == null) break block5;
                    if (v2 == 0) break block6;
                    v2 = (int)((Mode25)var6_4.enumSetting_1.getValue()).equals((Object)Mode25.BOUNCE);
                }
                if (var4_3 == null) break block7;
                if (v2 == 0) break block6;
                v2 = (int)((Boolean)var6_4.booleanSetting_28.getValue()).booleanValue();
            }
            if (v2 != 0) {
                612562984593162939L ^ var2_2;
                6285659451903877105L ^ var2_2;
                var6_4.intValue_3 = 20;
                super.setString(ItemUtils.calcString_105("\u001dZ\u0016Q\u0000_\u001fD\u0007T\u0010S\u0000"));
            }
        }
    }

    @Subscribe
    private void setEventEntityRemove(EventEntity$Remove eventEntity$Remove) {
        block4: {
            boolean bl;
            block7: {
                LivingEntity class_13092;
                ElytraFly elytraFly;
                Setting[] settingArray;
                block6: {
                    Object object;
                    Object object2;
                    block5: {
                        long l = longValue ^ 0x3D5D3CA29803L;
                        settingArray = ElytraFly.getSettingArray_18();
                        elytraFly = object2;
                        if (!((Mode25)((Object)elytraFly.enumSetting_1.getValue())).equals((Object)Mode25.FIREWORK)) break block4;
                        EventEntity$Remove eventEntity$Remove2 = eventEntity$Remove;
                        object2 = ((EventEntity)eventEntity$Remove2).getEntity();
                        object = object2;
                        if (settingArray == null) break block5;
                        if (!(object instanceof FireworkRocketEntity)) break block4;
                        object = object2;
                    }
                    eventEntity$Remove = (FireworkRocketEntity)object;
                    if (!((Mode32)((Object)elytraFly.enumSetting_2.getValue())).equals((Object)Mode32.DYNAMIC)) break block4;
                    object2 = (IMixinFireworkRocketEntity)((Object)eventEntity$Remove);
                    IMixinFireworkRocketEntity iMixinFireworkRocketEntity = object2;
                    class_13092 = iMixinFireworkRocketEntity.getAttachedEntity();
                    if (settingArray == null) break block6;
                    if (class_13092 == null) break block4;
                    Object object3 = object2;
                    class_13092 = ((IMixinFireworkRocketEntity)object3).getAttachedEntity();
                }
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                LivingEntity class_13093 = class_13092;
                bl = ((Entity)class_13093).equals((Object)class_7462);
                if (settingArray == null) break block7;
                if (!bl) break block4;
                ElytraFly elytraFly2 = elytraFly;
                bl = elytraFly2.calcBool_54((Boolean)elytraFly2.booleanSetting_21.getValue());
            }
            if (bl) {
                // empty if block
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isListening() {
        long l = longValue ^ 0x1CE8BA99FAA3L;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        boolean bl = this.boolValue_1;
        if (settingArray == null) return bl;
        if (bl) return false;
        bl = super.isListening();
        if (settingArray == null) return bl;
        if (!bl) return false;
        return 3 >> 1;
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x17BC5D5F67DBL;
        return this.enumSetting_1.getDisplayValue();
    }

    private void doVoid_493() {
        ElytraFly elytraFly;
        block4: {
            ElytraFly elytraFly2;
            float f;
            float f2;
            block5: {
                float f3;
                block2: {
                    Setting[] settingArray;
                    block3: {
                        long l = longValue ^ 0x30E1A0E8D67DL;
                        ElytraFly elytraFly3 = elytraFly = this;
                        f2 = elytraFly3.getFloat_28();
                        f = ((Float)elytraFly3.numberSetting_16.getValue()).floatValue();
                        settingArray = ElytraFly.getSettingArray_18();
                        float f4 = elytraFly.floatValue_1 - f2;
                        f3 = f4 == 0.0f ? 0 : (f4 < 0.0f ? -1 : 1);
                        if (settingArray == null) break block2;
                        if (f3 >= 0) break block3;
                        elytraFly.floatValue_1 = Math.min(elytraFly.floatValue_1 + f, f2);
                        if (settingArray != null) break block4;
                    }
                    elytraFly2 = elytraFly;
                    if (settingArray == null) break block5;
                    float f5 = elytraFly2.floatValue_1 - f2;
                    f3 = f5 == 0.0f ? 0 : (f5 > 0.0f ? 1 : -1);
                }
                if (f3 <= 0) break block4;
                elytraFly2 = elytraFly;
            }
            elytraFly2.floatValue_1 = Math.max(elytraFly2.floatValue_1 - f, f2);
        }
        Minecraft class_3102 = Globals.Minecraft;
        float f = elytraFly.floatValue_1;
        LocalPlayer class_7462 = class_3102.player;
        ((Entity)class_7462).method_36457(f);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_2) {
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

    @Subscribe(stage=Stage.ALL)
    private void setEventPayload5(EventPayload5 object) {
        block14: {
            boolean bl;
            Object object3;
            block13: {
                Setting[] settingArray;
                block7: {
                    block8: {
                        block12: {
                            block9: {
                                Object object2;
                                block10: {
                                    int n;
                                    block11: {
                                        long l = longValue ^ 0x3C9B41B9039EL;
                                        settingArray = ElytraFly.getSettingArray_18();
                                        ElytraFly elytraFly = object3;
                                        object3 = object;
                                        object = elytraFly;
                                        bl = ((Event)object3).getStage().equals((Object)Stage.ON);
                                        if (settingArray == null) break block7;
                                        if (!bl) break block8;
                                        bl = ((Mode25)((Object)((ElytraFly)object).enumSetting_1.getValue())).equals((Object)Mode25.BOUNCE);
                                        if (settingArray == null) break block7;
                                        if (!bl) break block8;
                                        object2 = object;
                                        if (settingArray == null) break block9;
                                        if (!((ElytraFly)object2).boolValue_4) break block10;
                                        n = ((EventPayload5)object3).getBool_1();
                                        if (settingArray == null) break block11;
                                        if (n != 0) break block10;
                                        object2 = object;
                                        if (settingArray == null) break block9;
                                        n = ((ElytraFly)object2).intValue_3;
                                    }
                                    if (n > 0) break block10;
                                    if (settingArray == null) break block12;
                                    if (!ElytraFly.calcBool_53((4 ^ 5) != 0, (3 & 4) != 0, 5 >> 3, (3 & 5) != 0)) break block10;
                                    Minecraft class_3102 = Globals.Minecraft;
                                    LocalPlayer class_7462 = class_3102.player;
                                    ((Player)class_7462).method_23669();
                                    if (settingArray == null) break block12;
                                    if (!Globals.Minecraft.method_1542()) {
                                        if (((Boolean)((ElytraFly)object).booleanSetting_6.getValue()).booleanValue()) {
                                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                            Minecraft SaveAllCommand = Globals.Minecraft;
                                            ServerboundPlayerCommandPacket class_28482 = new ServerboundPlayerCommandPacket((Entity)SaveAllCommand.player, ServerboundPlayerCommandPacket.class_2849.START_FALL_FLYING);
                                            ClientPacketListener TrapezoidHeight = ChatTypeDecoration.connection;
                                            ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28482);
                                        }
                                        Minecraft class_3105 = Globals.Minecraft;
                                        LocalPlayer class_7464 = class_3105.player;
                                        Minecraft SaveOffCommand = Globals.Minecraft;
                                        ServerboundPlayerCommandPacket class_28483 = new ServerboundPlayerCommandPacket((Entity)SaveOffCommand.player, ServerboundPlayerCommandPacket.class_2849.START_FALL_FLYING);
                                        ClientPacketListener VeryBiasedToBottomHeight = class_7464.connection;
                                        ((ClientCommonPacketListenerImpl)VeryBiasedToBottomHeight).method_52787((Packet)class_28483);
                                    }
                                }
                                object2 = object;
                            }
                            ((ElytraFly)object2).boolValue_4 = ((EventPayload5)object3).getBool_1();
                        }
                        return;
                    }
                    Minecraft SaveOnCommand = Globals.Minecraft;
                    LocalPlayer class_7465 = SaveOnCommand.player;
                    bl = ((Entity)class_7465).method_24828();
                }
                if (settingArray == null) break block13;
                if (bl) break block14;
                bl = ((Mode25)((Object)((ElytraFly)object).enumSetting_1.getValue())).equals((Object)Mode25.PACKET);
            }
            if (bl) {
                ((EventCancellable)object3).setCancelled((2 ^ 3) != 0);
            }
        }
    }

    @Subscribe(stage=Stage.ALL)
    private void setEventPacketSend(EventPacket$Send object) {
        block6: {
            block8: {
                net.minecraft.world.entity.player.Input class_101852;
                Setting[] settingArray;
                block7: {
                    net.minecraft.world.entity.player.Input class_101853;
                    block5: {
                        long l = longValue ^ 0x51CEDAE08CA5L;
                        settingArray = ElytraFly.getSettingArray_18();
                        class_101852 = class_101854;
                        class_101853 = class_101854 = ((EventPacket)object).getPacket();
                        if (settingArray == null) break block5;
                        if (!(class_101853 instanceof ServerboundPlayerCommandPacket)) break block6;
                        class_101853 = class_101854;
                    }
                    if (((ServerboundPlayerCommandPacket)class_101853).method_12365() != ServerboundPlayerCommandPacket.class_2849.START_FALL_FLYING) break block6;
                    if (!((Event)object).getStage().equals((Object)Stage.PRE)) break block7;
                    net.minecraft.world.entity.player.Input class_101854 = LinkedListUtil.CONST_2329.getInput();
                    if (class_101854.jump()) {
                        object = new InputBuilder(LinkedListUtil.CONST_2329.getInput());
                        ((InputBuilder)object).jump(3 >> 2);
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        ServerboundPlayerInputPacket class_28512 = new ServerboundPlayerInputPacket(((InputBuilder)object).build());
                        ClientPacketListener TrapezoidHeight = class_7462.connection;
                        ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28512);
                        class_101852.net.minecraft.world.entity.player.Input = class_101854;
                        return;
                    }
                    break block6;
                }
                net.minecraft.world.entity.player.Input class_101855 = class_101852;
                if (settingArray == null) break block8;
                if (class_101855.net.minecraft.world.entity.player.Input == null) break block6;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                ServerboundPlayerInputPacket class_28513 = new ServerboundPlayerInputPacket(class_101852.net.minecraft.world.entity.player.Input);
                ClientPacketListener VeryBiasedToBottomHeight = ChatTypeDecoration.connection;
                ((ClientCommonPacketListenerImpl)VeryBiasedToBottomHeight).method_52787((Packet)class_28513);
                class_101855 = class_101852;
            }
            class_101855.net.minecraft.world.entity.player.Input = null;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventTravel(EventTravel var1_1) {
        var2_2 = ElytraFly.longValue ^ 109185356689217L;
        var4_3 = ElytraFly.getSettingArray_18();
        v0 = this;
        this = var1_1;
        var1_1 = v0;
        var6_4 = Globals.Minecraft;
        var9_5 = var6_4.player;
        if (!((LivingEntity)var9_5).method_6128()) {
            return;
        }
        var5_6 = PlayerUtils.getInput();
        v1 = ((Mode25)var1_1.enumSetting_1.getValue()).ordinal();
        if (var4_3 == null) ** GOTO lbl16
        switch (v1) {
            case 4: {
                v1 = (int)super.getBool_5();
lbl16:
                // 2 sources

                if (var4_3 != null) {
                    if (v1 != 0) {
                        this.setPitch(((Float)var1_1.numberSetting_23.getValue()).floatValue());
                    }
                    v1 = (int)super.isEnabled_938();
                }
                if (v1 == 0) break;
                v2 = this;
                v3 = v2.getYaw();
                var12_7 = Globals.Minecraft;
                v4 /* !! */  = var12_7.player;
                if (var4_3 == null) ** GOTO lbl31
                var15_8 = v4 /* !! */ ;
                if (((Entity)var15_8).horizontalCollision) {
                    v5 = ((Float)var1_1.numberSetting_31.getValue()).floatValue() / 2.0f;
                } else {
                    v4 /* !! */  = var1_1.numberSetting_31.getValue();
lbl31:
                    // 2 sources

                    v5 = ((Float)v4 /* !! */ ).floatValue();
                }
                v2.setYaw(v3 + v5);
                return;
            }
            case 2: {
                if (!((Boolean)var1_1.booleanSetting_22.getValue()).booleanValue()) break;
                this.setPitch(var1_1.cipherUtil23.getFloat_37());
                return;
            }
            case 0: {
                v6 = ((Mode2)var1_1.enumSetting_3.getValue()).equals((Object)Mode2.AIM);
                if (var4_3 != null) {
                    if (!v6) break;
                    v6 = var5_6.jumping();
                }
                if (var4_3 != null) {
                    if (!v6) break;
                    v6 = var1_1.timer_2.passed(1600.0);
                }
                if (v6) break;
                this.setPitch(-70.0f);
                return;
            }
            case 1: {
                v7 = var1_1;
                if (var4_3 != null) {
                    if (!((Boolean)v7.booleanSetting_17.getValue()).booleanValue()) break;
                    v7 = var1_1;
                }
                v8 = this;
                var18_9 = Globals.Minecraft;
                var21_10 = var18_9.player;
                v8.setPitch(super.calcFloat_8(var5_6, ((Entity)var21_10).method_36455()));
                var24_11 = Globals.Minecraft;
                var27_12 = var24_11.player;
                v8.setYaw(super.calcFloat_7(var5_6, ((Entity)var27_12).method_36454()));
                return;
            }
            case 5: {
                this.setPitch(var1_1.floatValue_1);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void onEnable() {
        var1_1 = ElytraFly.longValue ^ 34826660250824L;
        var3_2 = ElytraFly.getSettingArray_18();
        v0 = this;
        v0.intValue = 3 >> 2;
        v0.doubleValue = 0.0;
        this.cipherUtil23.setBool_35((boolean)(3 ^ 3));
        var4_3 = Globals.Minecraft;
        v1 = var4_3.player;
        if (var3_2 == null) ** GOTO lbl17
        if (v1 != null) {
            var7_4 = Globals.Minecraft;
            v1 = var7_4.player;
lbl17:
            // 2 sources

            var10_5 = v1;
            v2 = ((Entity)var10_5).method_36455();
        } else {
            v2 = 0.0f;
        }
        this.floatValue_1 = v2;
        v3 = this;
        v4 = this;
        this.boolValue = 3 >> 2;
        this.intValue_2 = 3 & 4;
        v4.boolValue_3 = this.intValue_2;
        v4.intValue_5 = 3 ^ 3;
        v3.concurrentLinkedQueue_1.clear();
        v3.timer.reset();
        var14_6 = null;
        var13_7 = v3;
        var13_7.FireworkRocketEntity = var14_6;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean isEnabled_947() {
        long l = longValue ^ 0x13101DD4E1CAL;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        int n = ((Boolean)this.booleanSetting_16.getValue()).booleanValue();
        if (settingArray == null) return n != 0;
        if (n == 0) return 0 != 0;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        n = ((LivingEntity)class_7462).method_6128();
        if (settingArray == null) return n != 0;
        if (n == 0) return 0 != 0;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        double d = ((Entity)ChatTypeDecoration).method_23318() - (double)((Integer)this.numberSetting_13.getValue()).intValue();
        n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
        if (settingArray == null) return n != 0;
        if (n >= 0) return 0 != 0;
        n = this.isEnabled_953() ? 1 : 0;
        if (settingArray == null) return n != 0;
        if (n != 0) return 0 != 0;
        return (4 ^ 5) != 0;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate var1_1) {
        var2_2 = ElytraFly.longValue ^ 88878021233887L;
        var4_3 = ElytraFly.getSettingArray_18();
        v0 = this;
        this = var1_1;
        var1_1 = v0;
        v1 = var1_1.intValue_3;
        if (var4_3 != null) {
            if (v1 > 0) {
                var1_1.intValue_3 -= 3 >> 1;
            }
            v1 = var1_1.intValue_5;
        }
        if (var4_3 != null) {
            if (v1 > 0) {
                var1_1.intValue_5 -= 2 ^ 3;
            }
            var6_4 = Globals.Minecraft;
            var9_5 = var6_4.player;
            v1 = (int)((LivingEntity)var9_5).method_6128();
        }
        if (v1 == 0) {
            return;
        }
        var5_6 = PlayerUtils.getInput();
        v2 = ((Mode25)var1_1.enumSetting_1.getValue()).ordinal();
        if (var4_3 == null) ** GOTO lbl29
        switch (v2) {
            case 4: {
                v2 = (int)super.getBool_5();
lbl29:
                // 2 sources

                if (var4_3 == null) ** GOTO lbl35
                if (v2 != 0) {
                    this.setPitch(((Float)var1_1.numberSetting_23.getValue()).floatValue());
                }
                v3 = var1_1;
                if (var4_3 == null) ** GOTO lbl37
                v2 = (int)super.isEnabled_938();
lbl35:
                // 2 sources

                if (v2 == 0) break;
                v3 = var1_1;
lbl37:
                // 2 sources

                v4 = this;
                v5 = v4.getYaw();
                var12_7 = Globals.Minecraft;
                v6 /* !! */  = var12_7.player;
                if (var4_3 == null) ** GOTO lbl47
                var15_8 = v6 /* !! */ ;
                if (((Entity)var15_8).horizontalCollision) {
                    v7 = ((Float)var1_1.numberSetting_31.getValue()).floatValue() / 2.0f;
                } else {
                    v6 /* !! */  = var1_1.numberSetting_31.getValue();
lbl47:
                    // 2 sources

                    v7 = ((Float)v6 /* !! */ ).floatValue();
                }
                v3.floatValue = v5 + v7;
                v4.setYaw(v3.floatValue);
                return;
            }
            case 2: {
                if (!((Boolean)var1_1.booleanSetting_22.getValue()).booleanValue()) break;
                v8 = var1_1;
                var18_9 = Globals.Minecraft;
                var22_10 = var18_9.player;
                var21_11 = v8.cipherUtil23;
                var21_11.setclass_746(var22_10);
                this.setPitch(v8.cipherUtil23.getFloat_37());
                return;
            }
            case 0: {
                v9 = ((Mode2)var1_1.enumSetting_3.getValue()).equals((Object)Mode2.AIM);
                if (var4_3 != null) {
                    if (!v9) break;
                    v9 = var5_6.jumping();
                }
                if (var4_3 != null) {
                    if (!v9) break;
                    v9 = var1_1.timer_2.passed(1600.0);
                }
                if (v9) break;
                this.setPitch(-70.0f);
                return;
            }
            case 1: {
                v10 = var1_1;
                if (var4_3 != null) {
                    if (!((Boolean)v10.booleanSetting_17.getValue()).booleanValue()) break;
                    v10 = var1_1;
                }
                v11 = this;
                var25_12 = Globals.Minecraft;
                var28_13 = var25_12.player;
                v11.setPitch(super.calcFloat_8(var5_6, ((Entity)var28_13).method_36455()));
                var31_14 = Globals.Minecraft;
                var34_15 = var31_14.player;
                v11.setYaw(super.calcFloat_7(var5_6, ((Entity)var34_15).method_36454()));
                return;
            }
            case 5: {
                this.setPitch(var1_1.floatValue_1);
            }
        }
    }

    @Subscribe
    private void setEventTimerSpeed(EventTimerSpeed object) {
        block0: {
            long l = longValue ^ 0x44F877E5B7EL;
            ElytraFly elytraFly = object2;
            Object object2 = object;
            object = elytraFly;
            if (!((Boolean)((ElytraFly)object).booleanSetting_26.getValue()).booleanValue()) break block0;
            ((EventTimerSpeed)object2).setSpeed(((ElytraFly)object).floatValue_2);
        }
    }

    public void doVoid_494() {
        Packet<?> class_25962;
        long l = longValue ^ 0x70C40B85E4A3L;
        Packet<?> class_25963 = class_25962 = this;
        while ((this = class_25963.concurrentLinkedQueue.poll()) != null) {
            Packet<?> class_25964 = this;
            PingSpoof.setclass_2596_2(class_25964);
            long cfr_ignored_0 = 0x22AD3D9BE70BD870L ^ l;
            super.setString("sent queued packet " + class_25964.getClass().getSimpleName());
            class_25963 = class_25962;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private float getFloat_28() {
        block23: {
            block24: {
                block22: {
                    block18: {
                        block20: {
                            block21: {
                                block19: {
                                    block15: {
                                        block17: {
                                            block16: {
                                                var1_1 = ElytraFly.longValue ^ 130823648280863L;
                                                var3_2 = ElytraFly.getSettingArray_18();
                                                v0 = (Boolean)this.booleanSetting_16.getValue();
                                                if (var3_2 != null) {
                                                    if (v0) {
                                                        v0 = this.isEnabled_953();
                                                        if (var3_2 != null) {
                                                            if (v0) {
                                                                this.boolValue = 5 >> 2;
                                                                this.intValue_2 = 5 >> 3;
                                                                return ((Float)this.numberSetting_11.getValue()).floatValue();
                                                            } else {
                                                                ** GOTO lbl-1000
                                                            }
                                                        }
                                                    } else lbl-1000:
                                                    // 3 sources

                                                    {
                                                        v1 = this;
                                                        v1.intValue_2 += 2 ^ 3;
                                                        v0 = v1.boolValue;
                                                    }
                                                }
                                                if (var3_2 == null) break block15;
                                                if (!v0) break block16;
                                                v2 = this;
                                                if (var3_2 == null) break block17;
                                                if (v2.intValue_2 < (Integer)v2.numberSetting_14.getValue()) break block16;
                                                this.boolValue = 3 ^ 3;
                                                this.intValue_2 = 3 & 4;
                                                var4_3 = Globals.Minecraft;
                                                var7_4 = var4_3.player;
                                                9107180891157731471L ^ var1_1;
                                                this.setString("DIVING AT Y LEVEL " + ((Entity)var7_4).method_23318());
                                                v3 = this;
                                                break block18;
                                            }
                                            v2 = this;
                                        }
                                        if (var3_2 == null) break block19;
                                        v0 = v2.boolValue;
                                    }
                                    if (v0) break block20;
                                    v2 = this;
                                }
                                v4 = v2.intValue_2;
                                v5 = (Integer)v2.numberSetting_15.getValue();
                                if (var3_2 == null) break block21;
                                if (v4 < v5) break block20;
                                v4 = 3;
                                v5 = 3;
                            }
                            this.boolValue = 3 & 5;
                            this.intValue_2 = v4 ^ v5;
                            var10_5 = Globals.Minecraft;
                            var13_6 = var10_5.player;
                            8239298601880555160L ^ var1_1;
                            this.setString("CLIMBING AT Y LEVEL " + ((Entity)var13_6).method_23318());
                        }
                        v3 = this;
                    }
                    v6 = v3.boolValue;
                    if (var3_2 == null) break block22;
                    if (v6 == 0) break block23;
                    var16_7 = Globals.Minecraft;
                    var19_8 = var16_7.player;
                    v7 /* !! */  = ((Entity)var19_8).method_18798();
                    if (var3_2 == null) break block24;
                    cfr_temp_0 = v7 /* !! */ .y - 0.2;
                    v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                }
                if (v6 < 0) {
                    9086449538505463042L ^ var1_1;
                    if (this.intValue_2 >= 20) {
                        // empty if block
                    }
                }
                v7 /* !! */  = this.numberSetting_22.getValue();
            }
            return ((Float)v7 /* !! */ ).floatValue();
        }
        return ((Float)this.numberSetting_19.getValue()).floatValue();
    }

    public ElytraFly() {
        Setting[] settingArray;
        block5: {
            block4: {
                long l = longValue ^ 0x3C525BC270CL;
                long cfr_ignored_0 = 0xD550C0D0F84037DL ^ l;
                long cfr_ignored_1 = 0x9F5AFC84207E64DL ^ l;
                super("ElytraFly", "Fly easier with elytras", ModuleCategory.MOVEMENT);
                ElytraFly elytraFly = this;
                long cfr_ignored_2 = 0x4A739A259750C53CL ^ l;
                this.enumSetting_1 = new EnumSetting<Mode25>("Mode", Mode25.CONTROL);
                ElytraFly elytraFly2 = this;
                long cfr_ignored_3 = 0x14D69F6C1A491672L ^ l;
                long cfr_ignored_4 = 0xD0F14DE9F01A56BL ^ l;
                elytraFly.booleanSetting_20 = new BooleanSetting("TakeOff", "Automatically take off when you jump", (3 & 5) != 0).setVisibility(() -> {
                    long l = longValue ^ 0x133EDB7826A0L;
                    if (this.enumSetting_1.getValue() != Mode25.PACKET) {
                        return (4 ^ 5) != 0;
                    }
                    return false;
                });
                ElytraFly elytraFly3 = this;
                long cfr_ignored_5 = 0x42B80A066800C682L ^ l;
                long cfr_ignored_6 = 0x7D77861510035D7L ^ l;
                elytraFly3.booleanSetting_23 = new BooleanSetting("Descending", "Only activate when you are falling back down; Useful for 1.12.2 servers", (4 ^ 5) != 0);
                ElytraFly elytraFly4 = this;
                long cfr_ignored_7 = 0x1E5B60CCF2D972AL ^ l;
                elytraFly3.numberSetting_1 = new NumberSetting<Float>("Timer", Float.valueOf(1.0f), Float.valueOf(0.05f), Float.valueOf(1.0f)).incremental(0.05f);
                ElytraFly elytraFly5 = this;
                long cfr_ignored_8 = 0x1C72E73D3F4EF1CL ^ l;
                long cfr_ignored_9 = 0x3FB27C2C570148B0L ^ l;
                elytraFly4.booleanSetting_28 = new BooleanSetting("AutoRedeploy", "Automatically redeploy into elytra if the server un-deploys you", (2 ^ 3) != 0).setVisibility(() -> {
                    long l = longValue ^ 0x4A183470E6E8L;
                    if (this.enumSetting_1.getValue() != Mode25.PACKET) {
                        return (4 ^ 5) != 0;
                    }
                    return false;
                });
                ElytraFly elytraFly6 = this;
                long cfr_ignored_10 = 0xCE91E2BED5CD97L ^ l;
                elytraFly6.booleanSetting_26 = new BooleanSetting("UseTimer", (3 & 5) != 0);
                ElytraFly elytraFly7 = this;
                long cfr_ignored_11 = 0x203C7341BA802C4DL ^ l;
                elytraFly6.booleanSetting_31 = new BooleanSetting("PauseInLiquids", 5 >> 2).setVisibility(() -> {
                    block5: {
                        Mode25 mode25;
                        Object t;
                        block4: {
                            long l = longValue ^ 0x377CF79AEBE7L;
                            Setting[] settingArray = ElytraFly.getSettingArray_18();
                            t = this.enumSetting_1.getValue();
                            mode25 = Mode25.OFF;
                            if (settingArray == null) break block4;
                            if (t == mode25) break block5;
                            t = this.enumSetting_1.getValue();
                            mode25 = Mode25.BOUNCE;
                        }
                        if (t != mode25) {
                            return (4 ^ 5) != 0;
                        }
                    }
                    return false;
                });
                ElytraFly elytraFly8 = this;
                long cfr_ignored_12 = 0x2E0ED243BED77C7CL ^ l;
                this.nullSetting_1 = new NullSetting("Control Settings").setVisibility(() -> {
                    long l = longValue ^ 0x766CF02EBA84L;
                    if (this.enumSetting_1.getValue() == Mode25.CONTROL) {
                        return 3 >> 1;
                    }
                    return false;
                });
                ElytraFly elytraFly9 = this;
                ElytraFly elytraFly10 = this;
                long cfr_ignored_13 = 0x2F158E562FA503D3L ^ l;
                elytraFly10.numberSetting_2 = new NumberSetting<Double>("Speed", 1.0, 0.1, 10.0).incremental(0.01);
                ElytraFly elytraFly11 = this;
                long cfr_ignored_14 = 0x3536F7F68C8418A1L ^ l;
                elytraFly9.numberSetting_27 = new NumberSetting<Double>("VerticalSpeed", 1.0, 0.1, 10.0).incremental(0.1);
                ElytraFly elytraFly12 = this;
                long cfr_ignored_15 = 0x4B786F2EF2678204L ^ l;
                elytraFly11.enumSetting_3 = new EnumSetting<Mode2>("Ascend", Mode2.JUMP);
                ElytraFly elytraFly13 = this;
                long cfr_ignored_16 = 0x39C58E335A23D04AL ^ l;
                elytraFly9.numberSetting_30 = new NumberSetting<Double>("GlideSpeed", 0.0, 0.0, 0.1);
                ElytraFly elytraFly14 = this;
                long cfr_ignored_17 = 0x3BA121FACAAAEA05L ^ l;
                elytraFly9.nullSetting_4 = new NullSetting("Firework Settings").setVisibility(() -> {
                    long l = longValue ^ 0x2D68A68E1DB3L;
                    if (this.enumSetting_1.getValue() == Mode25.FIREWORK) {
                        return (4 ^ 5) != 0;
                    }
                    return false;
                });
                ElytraFly elytraFly15 = this;
                ElytraFly elytraFly16 = this;
                long cfr_ignored_18 = 0x777D91DC6CB4FE64L ^ l;
                elytraFly16.booleanSetting_17 = new BooleanSetting("Control", 5 >> 2);
                ElytraFly elytraFly17 = this;
                long cfr_ignored_19 = 0x7F5D2B4BAF5A3A51L ^ l;
                elytraFly15.booleanSetting_29 = new BooleanSetting("Strict", (2 ^ 3) != 0);
                ElytraFly elytraFly18 = this;
                long cfr_ignored_20 = 0x2A4C50629A0140A2L ^ l;
                long cfr_ignored_21 = 0x30EFDF247219E00L ^ l;
                elytraFly17.booleanSetting_21 = new BooleanSetting("Inventory", "Pulls fireworks from the inventory instead of just hotbar", 5 >> 2);
                ElytraFly elytraFly19 = this;
                long cfr_ignored_22 = 0x4FC036E74E1B88DBL ^ l;
                elytraFly15.enumSetting_2 = new EnumSetting<Mode32>("DelayMode", Mode32.DYNAMIC);
                ElytraFly elytraFly20 = this;
                long cfr_ignored_23 = 0x23382919B8A8CE47L ^ l;
                long cfr_ignored_24 = 0x122F11FFA5DCB0E8L ^ l;
                long cfr_ignored_25 = 0x3796765C4D32FAC6L ^ l;
                long cfr_ignored_26 = 0x7F9C8FDD16F719E9L ^ l;
                elytraFly15.numberSetting_24 = new NumberSetting<Integer>("StaticDelay", 30, 10, 52).setVisibility(() -> {
                    long l = longValue ^ 0x346F4EB311D4L;
                    return ((Mode32)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode32.STATIC);
                });
                settingArray = ElytraFly.getSettingArray_18();
                ElytraFly elytraFly21 = this;
                long cfr_ignored_27 = 0x79EE5727CA7528EFL ^ l;
                this.nullSetting_2 = new NullSetting("Boost Settings").setVisibility(() -> {
                    long l = longValue ^ 0x1587691D0CEAL;
                    if (this.enumSetting_1.getValue() == Mode25.BOOST) {
                        return (2 ^ 3) != 0;
                    }
                    return false;
                });
                ElytraFly elytraFly22 = this;
                ElytraFly elytraFly23 = this;
                long cfr_ignored_28 = 0x320A6D24C0572CFEL ^ l;
                elytraFly23.booleanSetting_22 = new BooleanSetting("Automatic", 3 >> 1);
                ElytraFly elytraFly24 = this;
                long cfr_ignored_29 = 0x7AF52C7115AB9464L ^ l;
                long cfr_ignored_30 = 0x4E9D35789B42887EL ^ l;
                long cfr_ignored_31 = 0x340C89EB26231E8L ^ l;
                long cfr_ignored_32 = 0x43A0CD5AE2C3E481L ^ l;
                elytraFly22.numberSetting_29 = new NumberSetting<Integer>("BoostTicks", "Number of ticks to boost for", 50, 3 >> 2, 60);
                ElytraFly elytraFly25 = this;
                long cfr_ignored_33 = 0x5ED05E96FBADAB2L ^ l;
                long cfr_ignored_34 = 0x522DF4DF54FC00FFL ^ l;
                long cfr_ignored_35 = 0x7B533F48E799A10FL ^ l;
                long cfr_ignored_36 = 0x2B0DFD37DCCB463EL ^ l;
                long cfr_ignored_37 = 0x2776DCBE682BE0B3L ^ l;
                elytraFly24.numberSetting = new NumberSetting<Integer>("TargetY", "The minimum Y level to ascend to", 200, 100, 400);
                ElytraFly elytraFly26 = this;
                long cfr_ignored_38 = 0x3A38A4439CBB2E1CL ^ l;
                long cfr_ignored_39 = 0x27C3CE0DD21BAF57L ^ l;
                long cfr_ignored_40 = 0x7F109BF38E11175DL ^ l;
                long cfr_ignored_41 = 0x44F7E5A3BDE77275L ^ l;
                long cfr_ignored_42 = 0x5062A2BAD5E28166L ^ l;
                elytraFly22.numberSetting_7 = new NumberSetting<Integer>("MaximumY", "The maximum Y level to ascend to", 300, 200, 500);
                ElytraFly elytraFly27 = this;
                long cfr_ignored_43 = 0x141D4479D28B8FC9L ^ l;
                long cfr_ignored_44 = 0x1C491FC136C40379L ^ l;
                elytraFly22.numberSetting_25 = new NumberSetting<Float>("EmergeSpeed", "Speed required to start ascending in km/h", Float.valueOf(140.0f), Float.valueOf(10.0f), Float.valueOf(140.0f)).incremental(0.5);
                ElytraFly elytraFly28 = this;
                long cfr_ignored_45 = 0x17B16224F8CA02D0L ^ l;
                long cfr_ignored_46 = 0x2AE76BA310D074F2L ^ l;
                elytraFly22.booleanSetting_35 = new BooleanSetting("Stabilize", "Hold glide while above TargetY", 5 >> 3);
                ElytraFly elytraFly29 = this;
                long cfr_ignored_47 = 0x15457EA6AF2A38EL ^ l;
                long cfr_ignored_48 = 0x3E881EE9DD346E49L ^ l;
                elytraFly22.booleanSetting_19 = new BooleanSetting("Constant", "Boost constantly", (2 & 5) != 0);
                ElytraFly elytraFly30 = this;
                long cfr_ignored_49 = 0x8ABB83BEC7B6769L ^ l;
                elytraFly22.numberSetting_32 = new NumberSetting<Float>("EmergePitch", Float.valueOf(-40.0f), Float.valueOf(-90.0f), Float.valueOf(90.0f)).incremental(1.0).setHidden((3 & 5) != 0);
                ElytraFly elytraFly31 = this;
                long cfr_ignored_50 = 0x23238175B9F63884L ^ l;
                elytraFly22.numberSetting_4 = new NumberSetting<Float>("GainPitch", Float.valueOf(40.0f), Float.valueOf(-90.0f), Float.valueOf(90.0f)).incremental(1.0).setHidden(3 >> 1);
                ElytraFly elytraFly32 = this;
                long cfr_ignored_51 = 0x711BA58E19A384BCL ^ l;
                elytraFly22.numberSetting_10 = new NumberSetting<Double>("Speed", 0.5, 0.1, 3.0).incremental(0.1);
                ElytraFly elytraFly33 = this;
                long cfr_ignored_52 = 0x6A0C03C3ACA7B6DFL ^ l;
                long cfr_ignored_53 = 0x649F54EB864DBA0CL ^ l;
                elytraFly22.numberSetting_18 = new NumberSetting<Double>("SpeedLimit", "Maximum speed to reach in km/h", 190.0, 60.0, 300.0).incremental(1.0);
                ElytraFly elytraFly34 = this;
                long cfr_ignored_54 = 0x765613E06E70545EL ^ l;
                long cfr_ignored_55 = 0x3ADFC6FD375F4759L ^ l;
                elytraFly22.booleanSetting_25 = new BooleanSetting("PitchCheck", "Only boost while looking down", (4 ^ 5) != 0).setVisibility(() -> {
                    long l = longValue ^ 0x52CCB810F467L;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    boolean bl = (Boolean)this.booleanSetting_22.getValue();
                    if (settingArray != null) {
                        if (!bl) {
                            return (4 ^ 5) != 0;
                        }
                        bl = false;
                    }
                    return bl;
                });
                ElytraFly elytraFly35 = this;
                long cfr_ignored_56 = 0x6F792021088FA6B9L ^ l;
                long cfr_ignored_57 = 0x11FD8365BA5171D5L ^ l;
                this.booleanSetting_3 = new BooleanSetting("UseForward", "Boost while holding forward", 3 >> 1).setVisibility(() -> {
                    long l = longValue ^ 0x5FA1DF8D5E5CL;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    boolean bl = (Boolean)this.booleanSetting_22.getValue();
                    if (settingArray != null) {
                        if (!bl) {
                            return (3 & 5) != 0;
                        }
                        bl = false;
                    }
                    return bl;
                });
                ElytraFly elytraFly36 = this;
                long cfr_ignored_58 = 0x74A4EBB544D5E764L ^ l;
                long cfr_ignored_59 = 0x105058E6D179C0AFL ^ l;
                elytraFly36.booleanSetting_8 = new BooleanSetting("UpdatedNCP", "Increase speed after a rubberband", 3 >> 2);
                ElytraFly elytraFly37 = this;
                long cfr_ignored_60 = 0x43019C5292AE84FBL ^ l;
                elytraFly36.bindSetting = new BindSetting("Pause", NullKey.INSTANCE);
                ElytraFly elytraFly38 = this;
                long cfr_ignored_61 = 0x74AB765DFC9A5902L ^ l;
                elytraFly37.nullSetting_6 = new NullSetting("Packet Settings").setVisibility(() -> {
                    long l = longValue ^ 0x35DB5B875653L;
                    if (this.enumSetting_1.getValue() == Mode25.PACKET) {
                        return 5 >> 2;
                    }
                    return false;
                });
                ElytraFly elytraFly39 = this;
                ElytraFly elytraFly40 = this;
                long cfr_ignored_62 = 0x349D0B6E91A0A20FL ^ l;
                elytraFly40.numberSetting_26 = new NumberSetting<Double>("Speed", 1.0, 0.1, 10.0).incremental(0.1);
                ElytraFly elytraFly41 = this;
                long cfr_ignored_63 = 0x4CB527328E5C1827L ^ l;
                elytraFly39.booleanSetting_24 = new BooleanSetting("OnGround", (4 ^ 5) != 0);
                ElytraFly elytraFly42 = this;
                long cfr_ignored_64 = 0x301E2CDFCACB35F5L ^ l;
                elytraFly41.booleanSetting_18 = new BooleanSetting("AutoRestart", 5 >> 3);
                ElytraFly elytraFly43 = this;
                long cfr_ignored_65 = 0x784C3647AACC5E62L ^ l;
                elytraFly39.booleanSetting_32 = new BooleanSetting("AntiAFK", (3 & 4) != 0);
                ElytraFly elytraFly44 = this;
                long cfr_ignored_66 = 0x3434989334FFDBD1L ^ l;
                elytraFly39.nullSetting_5 = new NullSetting("PitchPilot Settings").setVisibility(() -> {
                    long l = longValue ^ 0x64F130C2512EL;
                    if (this.enumSetting_1.getValue() == Mode25.PITCH_PILOT) {
                        return 3 >> 1;
                    }
                    return false;
                });
                ElytraFly elytraFly45 = this;
                ElytraFly elytraFly46 = this;
                long cfr_ignored_67 = 0x3EAF020C2AAF7764L ^ l;
                long cfr_ignored_68 = 0x7B486BBF4C6304A5L ^ l;
                elytraFly46.numberSetting_22 = new NumberSetting<Float>("ClimbPitch", "Pitch to hold when converting speed into height", Float.valueOf(-40.0f), Float.valueOf(-60.0f), Float.valueOf(-35.0f)).incremental(1.0);
                ElytraFly elytraFly47 = this;
                long cfr_ignored_69 = 0x498BF5AC463E1ADEL ^ l;
                long cfr_ignored_70 = 0x330FB231BBA4E0A7L ^ l;
                elytraFly45.numberSetting_19 = new NumberSetting<Float>("DivePitch", "Pitch to hold when building speed", Float.valueOf(40.0f), Float.valueOf(25.0f), Float.valueOf(40.0f)).incremental(1.0);
                ElytraFly elytraFly48 = this;
                long cfr_ignored_71 = 0x64004223A82784DL ^ l;
                long cfr_ignored_72 = 0x525BE760A1B604A4L ^ l;
                long cfr_ignored_73 = 0x515865293401D76FL ^ l;
                long cfr_ignored_74 = 0x573B5770B38F375DL ^ l;
                long cfr_ignored_75 = 0x44F7E5A3BDE77275L ^ l;
                elytraFly47.numberSetting_14 = new NumberSetting<Integer>("ClimbTicks", "Ticks to climb before diving", 60, 20, 200);
                ElytraFly elytraFly49 = this;
                long cfr_ignored_76 = 0x13C857A0835A92E7L ^ l;
                long cfr_ignored_77 = 0x7C868CFD959E0A4DL ^ l;
                long cfr_ignored_78 = 0x492CB91F82D1A29L ^ l;
                long cfr_ignored_79 = 0x573B5770B38F375DL ^ l;
                long cfr_ignored_80 = 0x44F7E5A3BDE77275L ^ l;
                elytraFly45.numberSetting_15 = new NumberSetting<Integer>("DiveTicks", "Ticks to dive before climbing", 170, 20, 200);
                ElytraFly elytraFly50 = this;
                long cfr_ignored_81 = 0x468EA7EDFD15462FL ^ l;
                long cfr_ignored_82 = 0x4BD469C4E2752F45L ^ l;
                elytraFly45.numberSetting_16 = new NumberSetting<Float>("Step", "Maximum pitch adjustment per tick", Float.valueOf(10.0f), Float.valueOf(0.1f), Float.valueOf(20.0f)).incremental(0.1f);
                ElytraFly elytraFly51 = this;
                long cfr_ignored_83 = 0x7C5DDEAA7A163D9AL ^ l;
                long cfr_ignored_84 = 0x7DE4C75288DF6864L ^ l;
                elytraFly45.booleanSetting_16 = new BooleanSetting("Fireworks", "Use firework rockets when PitchPilot is below altitude", (2 & 5) != 0);
                ElytraFly elytraFly52 = this;
                long cfr_ignored_85 = 0x5299265C9503AA8L ^ l;
                long cfr_ignored_86 = 0x2DE934493A488EE1L ^ l;
                long cfr_ignored_87 = 0x42F10E4091E395C2L ^ l;
                long cfr_ignored_88 = 0x37A1B52E64C411D9L ^ l;
                long cfr_ignored_89 = 0xBE4C6A6322F61D6L ^ l;
                elytraFly45.numberSetting_13 = new NumberSetting<Integer>("Altitude", "The altitude PitchPilot will use fireworks to reach", 400, -64, 512);
                ElytraFly elytraFly53 = this;
                long cfr_ignored_90 = 0x7FF0D6B2DAC2C6DCL ^ l;
                long cfr_ignored_91 = 0x26C9A97D6DF62DCDL ^ l;
                elytraFly45.booleanSetting_13 = new BooleanSetting("Inventory", "Pulls fireworks from the inventory instead of just hotbar", (2 ^ 3) != 0);
                ElytraFly elytraFly54 = this;
                long cfr_ignored_92 = 0x1B30BE3BD78BA21CL ^ l;
                long cfr_ignored_93 = 0x1893D0E4F434DD06L ^ l;
                elytraFly45.numberSetting_11 = new NumberSetting<Float>("Pitch", "Pitch to hold while a firework rocket is gaining altitude", Float.valueOf(-40.0f), Float.valueOf(-90.0f), Float.valueOf(0.0f)).incremental(1.0);
                ElytraFly elytraFly55 = this;
                long cfr_ignored_94 = 0x305B885FF8CE5D17L ^ l;
                elytraFly45.nullSetting = new NullSetting("Bounce Settings").setVisibility(() -> {
                    long l = longValue ^ 0x2A66A068EDA4L;
                    if (this.enumSetting_1.getValue() == Mode25.BOUNCE) {
                        return (2 ^ 3) != 0;
                    }
                    return false;
                });
                ElytraFly elytraFly56 = this;
                ElytraFly elytraFly57 = this;
                long cfr_ignored_95 = 0x219CBBB1F7B6414BL ^ l;
                long cfr_ignored_96 = 0x2893C6441C12AE60L ^ l;
                elytraFly57.booleanSetting_4 = new BooleanSetting("PitchSpoof", "Fake your pitch while flying", 3 >> 1);
                ElytraFly elytraFly58 = this;
                long cfr_ignored_97 = 0x186EE1FD373A2B5AL ^ l;
                elytraFly56.numberSetting_23 = new NumberSetting<Float>("Pitch", Float.valueOf(75.0f), Float.valueOf(0.0f), Float.valueOf(90.0f)).incremental(1.0);
                ElytraFly elytraFly59 = this;
                long cfr_ignored_98 = 0x2AF81939E21F569BL ^ l;
                long cfr_ignored_99 = 0x768250478C881E92L ^ l;
                elytraFly58.booleanSetting_15 = new BooleanSetting("Control", "Only activate while looking down", 3 >> 2);
                ElytraFly elytraFly60 = this;
                long cfr_ignored_100 = 0x65CC110BB1AE6BF0L ^ l;
                long cfr_ignored_101 = 0x36C61D4705F5B035L ^ l;
                elytraFly56.booleanSetting_10 = new BooleanSetting("YawSpoof", "Fake your yaw while flying", (2 & 5) != 0);
                ElytraFly elytraFly61 = this;
                long cfr_ignored_102 = 0x61E94875ADFB94EFL ^ l;
                elytraFly56.numberSetting_31 = new NumberSetting<Float>("Offset", Float.valueOf(0.0f), Float.valueOf(-1.0f), Float.valueOf(1.0f)).incremental(0.5);
                ElytraFly elytraFly62 = this;
                long cfr_ignored_103 = 0x107BC7509ABEBB9DL ^ l;
                long cfr_ignored_104 = 0x7FA54E2FADAA345DL ^ l;
                elytraFly56.booleanSetting_6 = new BooleanSetting("Packet", "Prevent durability loss", 5 >> 3);
                ElytraFly elytraFly63 = this;
                long cfr_ignored_105 = 0x79BF518D85AA0D38L ^ l;
                long cfr_ignored_106 = 0x67AE31029F6087B2L ^ l;
                elytraFly56.booleanSetting_33 = new BooleanSetting("Boost", "Fly faster while bouncing", (2 & 5) != 0);
                ElytraFly elytraFly64 = this;
                long cfr_ignored_107 = 0x533D41E25404FC95L ^ l;
                elytraFly56.enumSetting = new EnumSetting<Mode43>("Mode", Mode43.MULTIPLIER);
                ElytraFly elytraFly65 = this;
                long cfr_ignored_108 = 0x20ED7E4220BE4964L ^ l;
                elytraFly56.numberSetting_3 = ((NumberSetting)new NumberSetting<Double>("Speed", 0.5, 0.1, 0.5).setVisibility(() -> {
                    long l = longValue ^ 0x608B7FCC28ACL;
                    return ((Mode43)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode43.MULTIPLIER);
                })).incremental(0.01);
                ElytraFly elytraFly66 = this;
                long cfr_ignored_109 = 0x4118D1017749684L ^ l;
                long cfr_ignored_110 = 0x29042839BAC517D9L ^ l;
                this.numberSetting_8 = ((NumberSetting)new NumberSetting<Double>("SpeedLimit", "Max speed for Grim", 105.0, 50.0, 250.0).setVisibility(() -> {
                    long l = longValue ^ 0x26E9EE12180BL;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    boolean bl = ((Mode43)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode43.MULTIPLIER);
                    if (settingArray != null) {
                        if (!bl) {
                            return (2 ^ 3) != 0;
                        }
                        bl = false;
                    }
                    return bl;
                })).incremental(0.1);
                ElytraFly elytraFly67 = this;
                ElytraFly elytraFly68 = this;
                long cfr_ignored_111 = 0x6C3E38CAD325C4B0L ^ l;
                long cfr_ignored_112 = 0x386F1F5288C1DB1EL ^ l;
                long cfr_ignored_113 = 0x4591B29B7B3B8EE4L ^ l;
                elytraFly68.numberSetting_5 = new NumberSetting<Integer>("Delay", "Ticks to wait before applying boost", 3 >> 2, 3 >> 2, 100);
                ElytraFly elytraFly69 = this;
                long cfr_ignored_114 = 0x37352FF90C91675DL ^ l;
                long cfr_ignored_115 = 0x7858ED156C4E55L ^ l;
                elytraFly67.booleanSetting_5 = new BooleanSetting("CollisionCheck", "Only boost when colliding against a wall", (2 & 5) != 0);
                ElytraFly elytraFly70 = this;
                long cfr_ignored_116 = 0x76D7172E6C95AC16L ^ l;
                long cfr_ignored_117 = 0x4D766F5DCBEE042DL ^ l;
                elytraFly69.booleanSetting_7 = new BooleanSetting("Delay", "Old bypass for 2b2t's anticheat (not needed anymore)", 3 >> 2);
                ElytraFly elytraFly71 = this;
                long cfr_ignored_118 = 0x67EFF1D018911D6BL ^ l;
                elytraFly67.booleanSetting_27 = new BooleanSetting("AutoJump", 3 >> 1);
                ElytraFly elytraFly72 = this;
                long cfr_ignored_119 = 0x3FC63CC5B568F2DCL ^ l;
                elytraFly67.booleanSetting_14 = new BooleanSetting("AutoWalk", 3 >> 2);
                ElytraFly elytraFly73 = this;
                long cfr_ignored_120 = 0x5021B8EC4CE4B501L ^ l;
                long cfr_ignored_121 = 0x3085FB5C49127429L ^ l;
                elytraFly67.booleanSetting_12 = new BooleanSetting("In Flight", "Only while in flight", 5 >> 3);
                ElytraFly elytraFly74 = this;
                long cfr_ignored_122 = 0x16E0DE996A780758L ^ l;
                long cfr_ignored_123 = 0x1542B678BB07330AL ^ l;
                elytraFly67.booleanSetting_2 = new BooleanSetting("HighwayObstaclePasser", "Uses baritone to pass obstacles that get in your way", (3 ^ 3) != 0);
                ElytraFly elytraFly75 = this;
                long cfr_ignored_124 = 0x2976B4179A817271L ^ l;
                elytraFly67.nullSetting_3 = new NullSetting("Detection Settings");
                ElytraFly elytraFly76 = this;
                long cfr_ignored_125 = 0x432348D5C354B8CAL ^ l;
                long cfr_ignored_126 = 0xACAA1A6C64CA163L ^ l;
                elytraFly67.booleanSetting_36 = new BooleanSetting("RoundYaw", "Round the player's yaw to the nearest axis when determining the direction", 5 >> 3);
                ElytraFly elytraFly77 = this;
                long cfr_ignored_127 = 0xC3CD71121E4B7E7L ^ l;
                long cfr_ignored_128 = 0x3280DF7B4DBF73E0L ^ l;
                elytraFly67.booleanSetting = new BooleanSetting("Entities", "Avoid colliding with entities", 5 >> 3);
                ElytraFly elytraFly78 = this;
                long cfr_ignored_129 = 0x720D7A2CC8CF0002L ^ l;
                elytraFly67.numberSetting_28 = new NumberSetting<Double>("Height", 3.0, 2.0, 3.0).incremental(0.5);
                ElytraFly elytraFly79 = this;
                long cfr_ignored_130 = 0x4C235F3BAE79B4CFL ^ l;
                elytraFly67.numberSetting_21 = new NumberSetting<Double>("Width", 0.75, 0.5, 3.0).incremental(0.1);
                ElytraFly elytraFly80 = this;
                long cfr_ignored_131 = 0x7384885F82AEACE8L ^ l;
                elytraFly67.numberSetting_9 = new NumberSetting<Double>("Distance", 3.0, 2.0, 5.0).incremental(0.1);
                ElytraFly elytraFly81 = this;
                long cfr_ignored_132 = 0x4938A1664B398497L ^ l;
                long cfr_ignored_133 = 0x624D6FE0AE04D39CL ^ l;
                elytraFly67.numberSetting_6 = new NumberSetting<Double>("Distance", "The distance that baritone will travel to bypass the obstacle", 10.0, 1.0, 20.0).incremental(0.5);
                ElytraFly elytraFly82 = this;
                long cfr_ignored_134 = 0x2010E47E188F4B1BL ^ l;
                long cfr_ignored_135 = 0x1FAE88E980110842L ^ l;
                elytraFly67.booleanSetting_30 = new BooleanSetting("AxisAlign", "Attempts to align with the main 8 axis highways", 3 >> 2);
                ElytraFly elytraFly83 = this;
                long cfr_ignored_136 = 0x7D095FF627BF0174L ^ l;
                elytraFly67.booleanSetting_9 = new BooleanSetting("XAlign", 5 >> 3).setVisibility(() -> {
                    long l = longValue ^ 0x422DD3F5F478L;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    boolean bl = (Boolean)this.booleanSetting_30.getValue();
                    if (settingArray != null) {
                        if (!bl) {
                            return 3 >> 1;
                        }
                        bl = false;
                    }
                    return bl;
                });
                ElytraFly elytraFly84 = this;
                ElytraFly elytraFly85 = this;
                long cfr_ignored_137 = 0x557BE993DE4DB94BL ^ l;
                elytraFly85.numberSetting_20 = new NumberSetting<Integer>("Coord", 3 & 4, 2 & 5, 3 ^ 3);
                ElytraFly elytraFly86 = this;
                long cfr_ignored_138 = 0xED19DD3843BFA79L ^ l;
                elytraFly84.booleanSetting_34 = new BooleanSetting("YAlign", 5 >> 3);
                ElytraFly elytraFly87 = this;
                long cfr_ignored_139 = 0x4D50378796F341BL ^ l;
                long cfr_ignored_140 = 0x76A0D335BF2CDF45L ^ l;
                long cfr_ignored_141 = 0x89C6042AFEDCF8AL ^ l;
                elytraFly86.numberSetting_17 = new NumberSetting<Integer>("Level", 120, 5, 128);
                ElytraFly elytraFly88 = this;
                long cfr_ignored_142 = 0x4EBA3FB8CD5A3C4AL ^ l;
                elytraFly84.booleanSetting_1 = new BooleanSetting("ZAlign", (3 & 4) != 0).setVisibility(() -> {
                    long l = longValue ^ 0xF51C411A78CL;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    boolean bl = (Boolean)this.booleanSetting_30.getValue();
                    if (settingArray != null) {
                        if (!bl) {
                            return (2 ^ 3) != 0;
                        }
                        bl = false;
                    }
                    return bl;
                });
                ElytraFly elytraFly89 = this;
                ElytraFly elytraFly90 = this;
                ElytraFly elytraFly91 = this;
                ElytraFly elytraFly92 = this;
                ElytraFly elytraFly93 = this;
                long cfr_ignored_143 = 0x3F98DF2E004CEF91L ^ l;
                elytraFly92.numberSetting_12 = new NumberSetting<Integer>("Coord", 2 & 5, 5 >> 3, 3 & 4);
                ElytraFly elytraFly94 = this;
                long cfr_ignored_144 = 0x40600416F730A6DEL ^ l;
                elytraFly92.booleanSetting_11 = new BooleanSetting("Debug", 5 >> 3).setHidden((3 & 5) != 0);
                elytraFly92.intValue = 3 ^ 3;
                this.floatValue_2 = 1.0f;
                ElytraFly elytraFly95 = this;
                this.timer_3 = new Timer();
                this.boolValue_1 = 5 >> 3;
                elytraFly91.boolValue_3 = this.boolValue_1;
                elytraFly91.doubleValue = 0.0;
                ElytraFly elytraFly96 = this;
                elytraFly90.concurrentLinkedQueue_1 = new ConcurrentLinkedQueue();
                ElytraFly elytraFly97 = this;
                elytraFly96.timer_2 = new Timer();
                ElytraFly elytraFly98 = this;
                elytraFly90.timer = new Timer();
                ElytraFly elytraFly99 = this;
                this.timer_1 = new Timer();
                Object var5_3 = null;
                ElytraFly elytraFly100 = this;
                elytraFly100.FireworkRocketEntity = var5_3;
                ElytraFly elytraFly101 = this;
                this.cipherUtil23 = new CipherUtil23(this);
                this.floatValue_1 = 0.0f;
                this.boolValue = 3 >> 2;
                this.intValue_2 = this.boolValue;
                this.intValue_4 = 2 & 5;
                this.intValue_5 = this.intValue_4;
                this.boolValue_4 = 3 >> 2;
                this.intValue_3 = this.boolValue_4;
                this.boolValue_2 = 2 & 5;
                elytraFly89.boolValue_6 = this.boolValue_2;
                elytraFly89.intValue_1 = 5 >> 3;
                ElytraFly elytraFly102 = this;
                elytraFly89.concurrentLinkedQueue = new ConcurrentLinkedQueue();
                this.floatValue = Float.MIN_VALUE;
                this.net.minecraft.world.entity.player.Input = null;
                ElytraFly.elytraFly = this;
                long cfr_ignored_145 = 0x51E44F08C4F2FD7FL ^ l;
                ElytraFly elytraFly103 = this;
                JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(elytraFly103, "isObstaclePasserRunning", () -> {
                    long l = longValue ^ 0xD1AB6CA6504L;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    int n = this.isToggled();
                    if (settingArray == null) return n != 0;
                    if (n != 0) {
                        n = this.boolValue_1;
                        if (settingArray == null) return n != 0;
                        if (n != 0) {
                            n = 4 ^ 5;
                            return n != 0;
                        }
                    }
                    n = 0;
                    return n != 0;
                });
                Setting[] settingArray2 = new Setting[2];
                settingArray2[2 & 5] = this.booleanSetting_23;
                settingArray2[2 ^ 3] = this.numberSetting_1;
                this.booleanSetting_20.addSubSettings(settingArray2);
                long cfr_ignored_146 = 0x397E7421097C0A03L ^ l;
                Setting[] settingArray3 = new Setting[8];
                settingArray3[2 & 5] = this.numberSetting_29;
                settingArray3[4 ^ 5] = this.numberSetting;
                settingArray3[2] = this.numberSetting_7;
                settingArray3[3] = this.numberSetting_25;
                settingArray3[4] = this.booleanSetting_19;
                settingArray3[5] = this.booleanSetting_35;
                long cfr_ignored_147 = 0x5CB2B38AF6AFF3D8L ^ l;
                settingArray3[6] = this.numberSetting_32;
                long cfr_ignored_148 = 0x71D4668C62AC81C8L ^ l;
                settingArray3[7] = this.numberSetting_4;
                this.booleanSetting_22.addSubSettings(settingArray3);
                long cfr_ignored_149 = 0x1724108FFCB10660L ^ l;
                Setting[] settingArray4 = new Setting[8];
                settingArray4[3 ^ 3] = Mode25.BOOST.acceleration;
                settingArray4[4 ^ 5] = this.booleanSetting_22;
                settingArray4[2] = this.numberSetting_10;
                settingArray4[3] = this.numberSetting_18;
                settingArray4[4] = this.booleanSetting_8;
                settingArray4[5] = this.booleanSetting_25;
                long cfr_ignored_150 = 0x32A24BD6B4F323DCL ^ l;
                settingArray4[6] = this.booleanSetting_3;
                long cfr_ignored_151 = 0x73B8B20A04E5B208L ^ l;
                settingArray4[7] = this.bindSetting;
                this.nullSetting_2.addSubSettings(settingArray4);
                Setting[] settingArray5 = new Setting[5];
                settingArray5[3 ^ 3] = Mode25.CONTROL.acceleration;
                settingArray5[4 ^ 5] = this.numberSetting_2;
                settingArray5[2] = this.numberSetting_27;
                settingArray5[3] = this.enumSetting_3;
                settingArray5[4] = this.numberSetting_30;
                this.nullSetting_1.addSubSettings(settingArray5);
                Setting[] settingArray6 = new Setting[1];
                settingArray6[0] = this.booleanSetting_29;
                this.booleanSetting_17.addSubSettings(settingArray6);
                Setting[] settingArray7 = new Setting[4];
                settingArray7[0] = this.booleanSetting_17;
                settingArray7[1] = this.booleanSetting_21;
                settingArray7[2] = this.enumSetting_2;
                settingArray7[3] = this.numberSetting_24;
                this.nullSetting_4.addSubSettings(settingArray7);
                Setting[] settingArray8 = new Setting[5];
                settingArray8[0] = Mode25.PACKET.acceleration;
                settingArray8[1] = this.numberSetting_26;
                settingArray8[2] = this.booleanSetting_24;
                settingArray8[3] = this.booleanSetting_18;
                settingArray8[4] = this.booleanSetting_32;
                this.nullSetting_6.addSubSettings(settingArray8);
                Setting[] settingArray9 = new Setting[3];
                settingArray9[0] = this.numberSetting_13;
                settingArray9[1] = this.booleanSetting_13;
                settingArray9[2] = this.numberSetting_11;
                this.booleanSetting_16.addSubSettings(settingArray9);
                long cfr_ignored_152 = 0x32A24BD6B4F323DCL ^ l;
                Setting[] settingArray10 = new Setting[6];
                settingArray10[0] = this.numberSetting_22;
                settingArray10[1] = this.numberSetting_19;
                settingArray10[2] = this.numberSetting_14;
                settingArray10[3] = this.numberSetting_15;
                settingArray10[4] = this.numberSetting_16;
                settingArray10[5] = this.booleanSetting_16;
                this.nullSetting_5.addSubSettings(settingArray10);
                Setting[] settingArray11 = new Setting[2];
                settingArray11[0] = this.numberSetting_23;
                settingArray11[1] = this.booleanSetting_15;
                this.booleanSetting_4.addSubSettings(settingArray11);
                Setting[] settingArray12 = new Setting[1];
                settingArray12[0] = this.numberSetting_31;
                this.booleanSetting_10.addSubSettings(settingArray12);
                Setting[] settingArray13 = new Setting[5];
                settingArray13[0] = this.enumSetting;
                settingArray13[1] = this.numberSetting_3;
                settingArray13[2] = this.numberSetting_8;
                settingArray13[3] = this.numberSetting_5;
                settingArray13[4] = this.booleanSetting_5;
                this.booleanSetting_33.addSubSettings(settingArray13);
                Setting[] settingArray14 = new Setting[1];
                settingArray14[0] = this.booleanSetting_12;
                this.booleanSetting_14.addSubSettings(settingArray14);
                long cfr_ignored_153 = 0x1724108FFCB10660L ^ l;
                Setting[] settingArray15 = new Setting[8];
                settingArray15[0] = Mode25.BOUNCE.acceleration;
                settingArray15[1] = this.booleanSetting_4;
                settingArray15[2] = this.booleanSetting_10;
                settingArray15[3] = this.booleanSetting_6;
                settingArray15[4] = this.booleanSetting_33;
                settingArray15[5] = this.booleanSetting_7;
                long cfr_ignored_154 = 0x32A24BD6B4F323DCL ^ l;
                settingArray15[6] = this.booleanSetting_27;
                long cfr_ignored_155 = 0x73B8B20A04E5B208L ^ l;
                settingArray15[7] = this.booleanSetting_14;
                this.nullSetting.addSubSettings(settingArray15);
                long cfr_ignored_156 = 0x5699B4524E6ADA2BL ^ l;
                Setting[] settingArray16 = new Setting[11];
                settingArray16[0] = this.enumSetting_1;
                settingArray16[1] = this.booleanSetting_20;
                settingArray16[2] = this.booleanSetting_28;
                settingArray16[3] = this.booleanSetting_31;
                settingArray16[4] = this.nullSetting_1;
                settingArray16[5] = this.nullSetting_4;
                long cfr_ignored_157 = 0x32A24BD6B4F323DCL ^ l;
                settingArray16[6] = this.nullSetting_2;
                long cfr_ignored_158 = 0x73B8B20A04E5B208L ^ l;
                settingArray16[7] = this.nullSetting_6;
                long cfr_ignored_159 = 0x1724108FFCB10660L ^ l;
                settingArray16[8] = this.nullSetting_5;
                long cfr_ignored_160 = 0x7CCF8ADD797EAAAEL ^ l;
                settingArray16[9] = this.nullSetting;
                long cfr_ignored_161 = 0x7197D07968592337L ^ l;
                settingArray16[10] = this.booleanSetting_11;
                this.registerSettings(settingArray16);
                if (settingArray == null) break block4;
                if (!JsonConfigurationUtil.CONST_4222) break block5;
                JsonConfigurationUtil.CONST_4221.subscribe(CipherUtil19.CONST_2431);
                Setting[] settingArray17 = new Setting[1];
                settingArray17[0] = this.numberSetting_20;
                this.booleanSetting_9.addSubSettings(settingArray17);
                Setting[] settingArray18 = new Setting[1];
                settingArray18[0] = this.numberSetting_17;
                this.booleanSetting_34.addSubSettings(settingArray18);
                Setting[] settingArray19 = new Setting[1];
                settingArray19[0] = this.numberSetting_12;
                this.booleanSetting_1.addSubSettings(settingArray19);
                Setting[] settingArray20 = new Setting[5];
                settingArray20[0] = this.booleanSetting_36;
                settingArray20[1] = this.booleanSetting;
                settingArray20[2] = this.numberSetting_28;
                settingArray20[3] = this.numberSetting_21;
                settingArray20[4] = this.numberSetting_9;
                this.nullSetting_3.addSubSettings(settingArray20);
                long cfr_ignored_162 = 0x32A24BD6B4F323DCL ^ l;
                Setting[] settingArray21 = new Setting[6];
                settingArray21[0] = this.nullSetting_3;
                settingArray21[1] = this.numberSetting_6;
                settingArray21[2] = this.booleanSetting_30;
                settingArray21[3] = this.booleanSetting_9;
                settingArray21[4] = this.booleanSetting_34;
                settingArray21[5] = this.booleanSetting_1;
                this.booleanSetting_2.addSubSettings(settingArray21);
            }
            Setting[] settingArray22 = new Setting[1];
            settingArray22[0] = this.booleanSetting_2;
            this.registerSettings(settingArray22);
        }
        if (settingArray == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    /*
     * Exception decompiling
     */
    public static boolean calcBool_53(boolean var0, boolean var1_1, boolean var2_2, boolean var3_3) {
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
     * Enabled aggressive block sorting
     */
    private boolean isEnabled_953() {
        var1_1 = ElytraFly.longValue ^ 73382599960815L;
        var5_2 = this;
        var4_3 = WorldUtils.getEntities().iterator();
        var3_4 = ElytraFly.getSettingArray_18();
        block0: while (true) {
            v0 = var4_3.hasNext();
            do {
                if (!v0) {
                    return false;
                }
                v1 /* !! */  = var4_3.next();
                if (var3_4 != null) {
                    if (!(v1 /* !! */  instanceof FireworkRocketEntity)) continue block0;
                    v1 /* !! */  = this;
                }
                this = (IMixinFireworkRocketEntity)((FireworkRocketEntity)v1 /* !! */ );
                var6_6 = this;
                v2 = var6_6.getAttachedEntity();
                if (var3_4 != null) {
                    if (v2 == null) continue block0;
                    var9_7 = this;
                    v2 = ((IMixinFireworkRocketEntity)var9_7).getAttachedEntity();
                }
                var12_8 = Globals.Minecraft;
                var15_9 = v2;
                var16_5 = var12_8.player;
                if (((Entity)var15_9).equals((Object)var16_5)) ** break;
                continue block0;
                v0 = 2 ^ 3;
            } while (var3_4 == null);
            break;
        }
        return v0;
    }

    /*
     * Exception decompiling
     */
    private boolean calcBool_54(boolean var1_2) {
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

    private float calcFloat_7(PlayerInput playerInput, float f) {
        float f2;
        block32: {
            float f3;
            block30: {
                float f4;
                block31: {
                    Setting[] settingArray;
                    float f5;
                    block16: {
                        block17: {
                            float f6;
                            float f7;
                            block29: {
                                block23: {
                                    float f8;
                                    block25: {
                                        float f9;
                                        float f10;
                                        float f11;
                                        block28: {
                                            float f12;
                                            block26: {
                                                block27: {
                                                    float f13;
                                                    block24: {
                                                        float f14;
                                                        block18: {
                                                            block19: {
                                                                float f15;
                                                                block22: {
                                                                    float f16;
                                                                    block20: {
                                                                        block21: {
                                                                            long l = longValue ^ 0x6D6228728520L;
                                                                            f3 = f;
                                                                            ElytraFly elytraFly = this;
                                                                            PlayerInput playerInput2 = playerInput;
                                                                            f8 = playerInput2.getFloat();
                                                                            f5 = playerInput2.getFloat_1();
                                                                            settingArray = ElytraFly.getSettingArray_18();
                                                                            float f17 = f8 - 0.0f;
                                                                            f4 = f17 == 0.0f ? 0 : (f17 > 0.0f ? 1 : -1);
                                                                            if (settingArray == null) break block16;
                                                                            if (f4 == false) break block17;
                                                                            float f18 = f5 - 0.0f;
                                                                            f14 = f18 == 0.0f ? 0 : (f18 > 0.0f ? 1 : -1);
                                                                            if (settingArray == null) break block18;
                                                                            if (f14 <= 0) break block19;
                                                                            float f19 = f8 - 0.0f;
                                                                            f16 = f19 == 0.0f ? 0 : (f19 > 0.0f ? 1 : -1);
                                                                            if (settingArray == null) break block20;
                                                                            if (f16 <= 0) break block21;
                                                                            f15 = -0.5f;
                                                                            break block22;
                                                                        }
                                                                        f15 = f8;
                                                                        if (settingArray == null) break block22;
                                                                        float f20 = f15 - 0.0f;
                                                                        f16 = f20 == 0.0f ? 0 : (f20 < 0.0f ? -1 : 1);
                                                                    }
                                                                    f15 = f16 < 0 ? 0.5f : 0.0f;
                                                                }
                                                                f3 += 90.0f * f15;
                                                                f7 = f8;
                                                                break block23;
                                                            }
                                                            f11 = f5;
                                                            f10 = 0.0f;
                                                            if (settingArray == null) break block24;
                                                            float f21 = f11 - f10;
                                                            f14 = f21 == 0.0f ? 0 : (f21 < 0.0f ? -1 : 1);
                                                        }
                                                        if (f14 >= 0) break block25;
                                                        f11 = f3;
                                                        f10 = -90.0f;
                                                    }
                                                    f12 = (f13 = f8 - 0.0f) == 0.0f ? 0 : (f13 > 0.0f ? 1 : -1);
                                                    if (settingArray == null) break block26;
                                                    if (f12 <= 0) break block27;
                                                    f9 = -0.5f;
                                                    break block28;
                                                }
                                                f9 = f8;
                                                if (settingArray == null) break block28;
                                                float f22 = f9 - 0.0f;
                                                f12 = f22 == 0.0f ? 0 : (f22 < 0.0f ? -1 : 1);
                                            }
                                            f9 = f12 < 0 ? 0.5f : 0.0f;
                                        }
                                        f3 = f11 + f10 * f9;
                                    }
                                    f7 = f8;
                                }
                                f6 = 0.0f;
                                if (settingArray == null) break block29;
                                if (!(f7 < f6)) break block30;
                                float f23 = f3 + 180.0f;
                                f6 = f23;
                                f7 = f23;
                            }
                            f3 = f6;
                            return f7;
                        }
                        float f24 = f5 - 0.0f;
                        f4 = f24 == 0.0f ? 0 : (f24 > 0.0f ? 1 : -1);
                    }
                    if (settingArray == null) break block31;
                    if (f4 > 0) {
                        return f3 -= 90.0f;
                    }
                    f2 = f5;
                    if (settingArray == null) break block32;
                    float f25 = f2 - 0.0f;
                    f4 = f25 == 0.0f ? 0 : (f25 < 0.0f ? -1 : 1);
                }
                if (f4 < 0) {
                    f3 += 90.0f;
                }
            }
            f2 = f3;
        }
        return f2;
    }

    @Subscribe(priority=-1001)
    private void setEventPacketSend_2(EventPacket$Send eventPacket$Send) {
        block46: {
            Packet<?> class_25962;
            block47: {
                boolean bl;
                Packet<?> class_25963;
                block45: {
                    Packet<?> class_25964;
                    Setting[] settingArray;
                    block35: {
                        Packet<?> class_25965;
                        block40: {
                            block41: {
                                Packet<?> class_25966;
                                long l;
                                block44: {
                                    double d;
                                    block43: {
                                        boolean bl2;
                                        block42: {
                                            boolean bl3;
                                            block36: {
                                                block37: {
                                                    block38: {
                                                        block39: {
                                                            l = longValue ^ 0x18CE5883F60FL;
                                                            settingArray = ElytraFly.getSettingArray_18();
                                                            class_25963 = class_25966;
                                                            Object object = eventPacket$Send.getPacket();
                                                            bl3 = object instanceof ServerboundMovePlayerPacket;
                                                            if (settingArray == null) break block36;
                                                            if (!bl3) break block37;
                                                            class_25966 = (ServerboundMovePlayerPacket)object;
                                                            bl3 = class_25966.method_36172();
                                                            if (settingArray == null) break block36;
                                                            if (!bl3) break block37;
                                                            Minecraft class_3102 = Globals.Minecraft;
                                                            LocalPlayer class_7462 = class_3102.player;
                                                            bl3 = ((LivingEntity)class_7462).method_6128();
                                                            if (settingArray == null) break block36;
                                                            if (!bl3) break block37;
                                                            bl3 = ((Mode25)((Object)class_25963.enumSetting_1.getValue())).equals((Object)Mode25.FIREWORK);
                                                            if (settingArray == null) break block38;
                                                            if (!bl3) break block39;
                                                            bl3 = (Boolean)class_25963.booleanSetting_17.getValue();
                                                            if (settingArray == null) break block38;
                                                            if (bl3) {
                                                                object = PlayerUtils.getInput();
                                                                Minecraft MonsterRoomFeature = Globals.Minecraft;
                                                                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                                                ((IMixinServerboundMovePlayerPacket)class_25966).setPitch(class_25963.calcFloat_8(object, ((Entity)ChatTypeDecoration).method_36455()));
                                                                Minecraft SaveAllCommand = Globals.Minecraft;
                                                                LocalPlayer class_7464 = SaveAllCommand.player;
                                                                ((IMixinServerboundMovePlayerPacket)class_25966).setYaw(super.calcFloat_7(object, ((Entity)class_7464).method_36454()));
                                                            }
                                                        }
                                                        bl3 = ((Mode25)((Object)class_25963.enumSetting_1.getValue())).equals((Object)Mode25.PITCH_PILOT);
                                                    }
                                                    if (settingArray != null) {
                                                        if (bl3) {
                                                            ((IMixinServerboundMovePlayerPacket)class_25966).setPitch(class_25963.floatValue_1);
                                                        }
                                                        bl3 = ((Mode25)((Object)class_25963.enumSetting_1.getValue())).equals((Object)Mode25.BOUNCE);
                                                    }
                                                    if (settingArray == null) break block36;
                                                    if (!bl3) break block37;
                                                    bl3 = class_25963.getBool_5();
                                                    if (settingArray != null) {
                                                        if (bl3) {
                                                            ((IMixinServerboundMovePlayerPacket)class_25966).setPitch(((Float)class_25963.numberSetting_23.getValue()).floatValue());
                                                        }
                                                        bl3 = class_25963.isEnabled_938();
                                                    }
                                                    if (settingArray == null) break block36;
                                                    if (!bl3) break block37;
                                                    float f = class_25963.floatValue - Float.MIN_VALUE;
                                                    bl3 = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                                                    if (settingArray == null) break block36;
                                                    if (bl3) {
                                                        ((IMixinServerboundMovePlayerPacket)class_25966).setYaw(class_25963.floatValue);
                                                        class_25963.floatValue = Float.MIN_VALUE;
                                                    }
                                                }
                                                class_25965 = class_25963;
                                                if (settingArray == null) break block40;
                                                bl3 = ((Mode25)((Object)class_25965.enumSetting_1.getValue())).equals((Object)Mode25.BOUNCE);
                                            }
                                            if (!bl3) break block41;
                                            class_25965 = class_25963;
                                            if (settingArray == null) break block40;
                                            if (!((Boolean)class_25965.booleanSetting_7.getValue()).booleanValue()) break block41;
                                            Minecraft class_3105 = Globals.Minecraft;
                                            LocalPlayer class_7465 = class_3105.player;
                                            bl2 = ((LivingEntity)class_7465).method_6128();
                                            if (settingArray == null) break block42;
                                            if (!bl2) break block41;
                                            class_25965 = class_25963;
                                            if (settingArray == null) break block40;
                                            bl2 = class_25965.boolValue_1;
                                        }
                                        if (bl2) break block41;
                                        class_25965 = class_25963;
                                        if (settingArray == null) break block40;
                                        if (class_25965.intValue_3 > 0) break block41;
                                        double d = class_25963.calcDouble_4(5 >> 2) - 0.3;
                                        d = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
                                        if (settingArray != null) {
                                            if (d <= 0) {
                                                class_25963.intValue_1 = 3 ^ 3;
                                            }
                                            Minecraft SaveOffCommand = Globals.Minecraft;
                                            LocalPlayer class_7466 = SaveOffCommand.player;
                                            d = (double)((Entity)class_7466).method_24828();
                                        }
                                        if (settingArray == null) break block43;
                                        if (d != false) break block44;
                                        d = (double)(eventPacket$Send.getPacket() instanceof ServerboundMovePlayerPacket);
                                    }
                                    if (d != false) {
                                        class_25963.intValue_1 += 4 ^ 5;
                                    }
                                }
                                int n2 = class_25963.intValue_1;
                                n2 = 4;
                                if (settingArray != null) {
                                    if (n <= n2) {
                                        n = 5 >> 2;
                                    } else {
                                        int n2 = 0;
                                        n2 = 1;
                                    }
                                }
                                class_25963.boolValue_6 = n;
                                class_25964 = class_25963;
                                if (settingArray != null) {
                                    if (class_25964.boolValue_6) {
                                        Packet<?> class_25967 = class_25963;
                                        class_25967.concurrentLinkedQueue.add(eventPacket$Send.getPacket());
                                        eventPacket$Send.setCancelled((3 & 5) != 0);
                                        long cfr_ignored_2 = 0x1695D422C033D632L ^ l;
                                        super.setString("queued " + eventPacket$Send.getPacket().getClass().getSimpleName());
                                        class_25964 = class_25963;
                                    } else {
                                        Packet<?> class_25968 = class_25963;
                                        while ((class_25966 = class_25968.concurrentLinkedQueue.poll()) != null) {
                                            Packet<?> class_25969 = class_25966;
                                            PingSpoof.setclass_2596_2(class_25969);
                                            long cfr_ignored_3 = 0x15C697948E68B403L ^ l;
                                            super.setString("sent queued packet " + class_25969.getClass().getSimpleName());
                                            class_25964 = class_25963;
                                            if (settingArray != null) {
                                                continue;
                                            }
                                            break block35;
                                        }
                                        long cfr_ignored_4 = 0x3B55454292E5BA8AL ^ l;
                                        super.setString("real " + eventPacket$Send.getPacket().getClass().getSimpleName());
                                        class_25964 = class_25963;
                                    }
                                }
                                break block35;
                            }
                            class_25965 = class_25963;
                        }
                        class_25964 = class_25965;
                        class_25965.boolValue_6 = 3 >> 2;
                    }
                    bl = class_25964.boolValue_6;
                    if (settingArray == null) break block45;
                    if (bl) break block46;
                    class_25962 = class_25963;
                    if (settingArray == null) break block47;
                    bl = class_25962.concurrentLinkedQueue.isEmpty();
                }
                if (bl) break block46;
                class_25962 = class_25963;
            }
            class_25962.doVoid_494();
        }
    }

    @Subscribe
    private void setEventRenderEntityState(EventRenderEntity$State eventRenderEntity$State) {
        block10: {
            Object object;
            ElytraFly elytraFly;
            block11: {
                ElytraFly elytraFly2;
                boolean bl;
                Setting[] settingArray;
                block9: {
                    block7: {
                        block8: {
                            long l = longValue ^ 0x1FD8ADDF630FL;
                            settingArray = ElytraFly.getSettingArray_18();
                            elytraFly = elytraFly2;
                            bl = ((Mode25)((Object)elytraFly.enumSetting_1.getValue())).equals((Object)Mode25.BOOST);
                            if (settingArray == null) break block7;
                            if (!bl) break block8;
                            bl = (Boolean)elytraFly.booleanSetting_22.getValue();
                            if (settingArray == null) break block7;
                            if (!bl) break block8;
                            Minecraft class_3102 = Globals.Minecraft;
                            LocalPlayer class_7462 = class_3102.player;
                            bl = ((LivingEntity)class_7462).method_6128();
                            if (settingArray == null) break block7;
                            if (!bl) break block8;
                            elytraFly2 = eventRenderEntity$State.getRenderState();
                            bl = elytraFly2 instanceof LivingEntityRenderState;
                            if (settingArray == null) break block7;
                            if (bl) {
                                LivingEntityRenderState cfr_ignored_0 = (LivingEntityRenderState)elytraFly2;
                                ((LivingEntityRenderState)elytraFly2).xRot = elytraFly.cipherUtil23.getFloat_37();
                            }
                        }
                        bl = ((Mode25)((Object)elytraFly.enumSetting_1.getValue())).equals((Object)Mode25.PITCH_PILOT);
                    }
                    if (settingArray == null) break block9;
                    if (!bl) break block10;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    bl = ((LivingEntity)ChatTypeDecoration).method_6128();
                }
                if (!bl) break block10;
                elytraFly2 = eventRenderEntity$State.getRenderState();
                object = elytraFly2;
                if (settingArray == null) break block11;
                if (!(object instanceof LivingEntityRenderState)) break block10;
                object = elytraFly2;
            }
            LivingEntityRenderState cfr_ignored_1 = (LivingEntityRenderState)object;
            ((LivingEntityRenderState)object).xRot = elytraFly.floatValue_1;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private float calcFloat_8(PlayerInput var1_1, float var2_2) {
        block16: {
            block19: {
                block18: {
                    block17: {
                        block15: {
                            var3_3 = ElytraFly.longValue ^ 102040363545471L;
                            var5_4 = ElytraFly.getSettingArray_18();
                            v0 = this;
                            this = var1_1;
                            var1_1 = v0;
                            v1 = this.jumping();
                            if (var5_4 != null) {
                                if (v1 != 0) {
                                    if (this.hasHorizontalInput()) {
                                        return -35.0f;
                                    }
                                    return -90.0f;
                                }
                                v1 = this.sneaking();
                            }
                            if (var5_4 != null) {
                                if (v1 != 0) {
                                    if (this.hasHorizontalInput()) {
                                        return 35.0f;
                                    }
                                    return 90.0f;
                                }
                                v1 = this.hasHorizontalInput();
                            }
                            if (var5_4 != null) {
                                if (v1 != 0) {
                                    v1 = var1_1.intValue;
                                    if (var5_4 != null) {
                                        if (v1 >= 0) {
                                            return -1.0547f;
                                        } else {
                                            ** GOTO lbl-1000
                                        }
                                    }
                                } else lbl-1000:
                                // 3 sources

                                {
                                    v1 = (int)((Boolean)var1_1.booleanSetting_17.getValue()).booleanValue();
                                }
                            }
                            if (var5_4 == null) break block15;
                            if (v1 == 0) break block16;
                            v1 = (int)((Boolean)var1_1.booleanSetting_29.getValue()).booleanValue();
                        }
                        if (var5_4 == null) break block17;
                        if (v1 == 0) break block18;
                        var6_5 = Globals.Minecraft;
                        var9_6 = var6_5.player;
                        v1 = ((Entity)var9_6).tickCount % 2;
                    }
                    if (v1 <= 0) break block19;
                }
                return -90.0f;
            }
            return 90.0f;
        }
        return var2_2;
    }

    @Override
    public void onDisable() {
        boolean bl;
        block15: {
            Object object;
            block11: {
                block12: {
                    block14: {
                        Setting[] settingArray;
                        block13: {
                            Minecraft class_3102;
                            block10: {
                                ElytraFly elytraFly;
                                block8: {
                                    block9: {
                                        long l = longValue ^ 0x3000489581E9L;
                                        settingArray = ElytraFly.getSettingArray_18();
                                        elytraFly = this;
                                        if (settingArray == null) break block8;
                                        ElytraFly elytraFly2 = elytraFly;
                                        if (elytraFly2.FireworkRocketEntity == null) break block9;
                                        class_3102 = Globals.Minecraft;
                                        if (settingArray == null) break block10;
                                        Minecraft MonsterRoomFeature = class_3102;
                                        if (MonsterRoomFeature.level != null) {
                                            ElytraFly elytraFly3 = this;
                                            FireworkRocketEntity class_16712 = elytraFly3.FireworkRocketEntity;
                                            ((Entity)class_16712).method_31472();
                                        }
                                    }
                                    elytraFly = this;
                                    ElytraFly elytraFly2 = this;
                                    Object var14_7 = null;
                                    ElytraFly elytraFly5 = this;
                                    elytraFly5.FireworkRocketEntity = var14_7;
                                    elytraFly2.boolValue_4 = 3 & 4;
                                    elytraFly2.boolValue_5 = 3 >> 2;
                                }
                                elytraFly.doVoid_494();
                                class_3102 = Globals.Minecraft;
                            }
                            Minecraft SaveAllCommand = class_3102;
                            object = SaveAllCommand.player;
                            if (settingArray == null) break block11;
                            if (object == null) break block12;
                            bl = ((Mode25)((Object)this.enumSetting_1.getValue())).equals((Object)Mode25.BOUNCE);
                            if (settingArray == null) break block13;
                            if (bl) break block14;
                            bl = ((Mode25)((Object)this.enumSetting_1.getValue())).equals((Object)Mode25.PACKET);
                        }
                        if (settingArray == null) break block15;
                        if (!bl) break block12;
                        bl = (Boolean)this.booleanSetting_24.getValue();
                        if (settingArray == null) break block15;
                        if (!bl) break block12;
                    }
                    Minecraft class_3105 = Globals.Minecraft;
                    boolean bl2 = 2 & 5;
                    LocalPlayer class_7462 = class_3105.player;
                    ((LivingEntity)class_7462).method_5728(bl2);
                }
                object = this.booleanSetting_2.getValue();
            }
            bl = (Boolean)object;
        }
        if (bl) {
            CipherUtil19.doVoid_671();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private double calcDouble_5(PlayerInput object, double d) {
        double d2;
        block2: {
            Object object2;
            block3: {
                block6: {
                    block7: {
                        block5: {
                            double d3;
                            double d4;
                            block4: {
                                long l = longValue ^ 0x2B737411DF31L;
                                ElytraFly elytraFly = object3;
                                Object object3 = object;
                                object = elytraFly;
                                d2 = d;
                                Setting[] settingArray = ElytraFly.getSettingArray_18();
                                object2 = object;
                                if (settingArray == null) break block2;
                                if (!((Boolean)((Mode25)((Object)((ElytraFly)object2).enumSetting_1.getValue())).acceleration.getValue()).booleanValue()) break block3;
                                double d5 = ((ElytraFly)object).doubleValue - d;
                                d4 = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                if (settingArray != null) {
                                    if (d4 > 0) {
                                        d = ((ElytraFly)object).doubleValue;
                                    }
                                    d4 = (double)((PlayerInput)object3).hasHorizontalInput();
                                }
                                if (settingArray == null) break block4;
                                if (d4 == false) break block5;
                                Minecraft class_3102 = Globals.Minecraft;
                                LocalPlayer class_7462 = class_3102.player;
                                d4 = (double)((Entity)class_7462).method_24828();
                            }
                            if (d4 != false) break block5;
                            d += (Double)((Mode25)((Object)((ElytraFly)object).enumSetting_1.getValue())).accelerationSpeed.getValue() / 20.0;
                            if (!(d3 > (Double)((Mode25)((Object)((ElytraFly)object).enumSetting_1.getValue())).accelerationMaxSpeed.getValue())) break block6;
                            break block7;
                        }
                        ((ElytraFly)object).doubleValue = d2;
                        return d2;
                    }
                    d = (Double)((Mode25)((Object)((ElytraFly)object).enumSetting_1.getValue())).accelerationMaxSpeed.getValue();
                }
                ((ElytraFly)object).doubleValue = d;
                return d;
            }
            object2 = object;
        }
        ((ElytraFly)object2).doubleValue = d2;
        return d;
    }

    @Subscribe(stage=Stage.PRE)
    private void setEventPacketReceive(EventPacket$Receive object) {
        block9: {
            Object object2;
            block8: {
                int n;
                block6: {
                    Setting[] settingArray;
                    block7: {
                        Object object3;
                        long l = longValue ^ 0x1967F250857CL;
                        settingArray = ElytraFly.getSettingArray_18();
                        ElytraFly elytraFly = object3;
                        object3 = object;
                        object = elytraFly;
                        n = ((EventPacket)object3).getPacket() instanceof ClientboundPlayerPositionPacket;
                        if (settingArray != null) {
                            if (n == 0) {
                                return;
                            }
                            Object object4 = object;
                            ((ElytraFly)object4).concurrentLinkedQueue_1.add(System.currentTimeMillis());
                            long cfr_ignored_0 = 0x1766A49B0FE390B6L ^ l;
                            super.setString("rubberband " + ((ElytraFly)object4).concurrentLinkedQueue_1.size());
                            n = ((Mode25)((Object)((ElytraFly)object).enumSetting_1.getValue())).equals((Object)Mode25.PACKET) ? 1 : 0;
                        }
                        if (settingArray == null) break block6;
                        if (n == 0) break block7;
                        n = ((Boolean)((ElytraFly)object).booleanSetting_18.getValue()).booleanValue();
                        if (settingArray == null) break block6;
                        if (n == 0) break block7;
                        n = ((ElytraFly)object).concurrentLinkedQueue_1.size();
                        if (settingArray == null) break block6;
                        if (n >= 5) {
                            long cfr_ignored_1 = 0x1FFD3622637CCE3BL ^ l;
                            ((ElytraFly)object).intValue_5 = 30;
                            ((ElytraFly)object).concurrentLinkedQueue_1.clear();
                        }
                    }
                    object2 = object;
                    if (settingArray == null) break block8;
                    ((ElytraFly)object).timer_3.reset();
                    ((ElytraFly)object2).doubleValue = 0.0;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    n = ((LivingEntity)class_7462).method_6128() ? 1 : 0;
                }
                if (n == 0) break block9;
                object2 = object;
            }
            ((ElytraFly)object2).cipherUtil23.setBool_35((4 ^ 5) != 0);
        }
    }

    public static void setSettingArray_18(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_18() {
        return listOfSetting;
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
                            ElytraFly.longValue = VectorUtil.calcUtil3_2(-213445327098594236L, 2677708288068649700L, MethodHandles.lookup().lookupClass()).calcLong_10(104884191175525L);
                            var25 = ElytraFly.longValue ^ 7528638765600L;
                            ElytraFly.listOfObject = new Object[455];
                            ElytraFly.listOfString_2 = new String[455];
                            ElytraFly.doVoid_495();
                            ElytraFly.map = new HashMap<K, V>(13);
                            ElytraFly.setSettingArray_18(new Setting[2]);
                            var16_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                v2 = v2;
                                v2[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[134];
                            var21_4 = 0;
                            var20_5 = "\u00a7s\u00d6\u00885t'\u0083T\u00ee\u00fd$\u00befa9\u00ea~\u0085q\u0015NdQ\u00a7\t\u0083P\u00cd\u00cf\u0013F\u0093\u0085\u00fd\u00aa\u00aa\u00b45\u008f\u00aa\u00ea\u0002x\u0082\u0080]i\u009a\u00be\u001a$\u00c2p\u00f6\u0094\u00b0\u0096'\u0089\u00a9\u00db\u00ed\u0013\u0010t\u00dbn?\u0080$\u0095\u0000\u0084qKZ9i\u000e!\u0018-\u00b0\\\u00dc\u00f0\u00bf7\u00db_\u00eb\u009bo\u0084\u0014w\u00ea,9\u00a5 4\u00865\u00fb\u0018z\u0088m\u00ae\u00e2G\u00b1\u0019ZE\u00b8o\u001a\"\u00faM\u0088\u00b0\u009f\u0086\u00b4!\u00dd\u00b7@E'&\u000f\u00fdJ\u00b7\u0004\u00d0\f\u00c2e\u0084\u00d7)~\u00d9)[\u00da3).C\u00ea\u0002\u008e$\u00c2\u00dd\u00b2\u00a7@\u00dbj\u00f56*\u00d4\u00ed\u00a0$\u00c9\u00d0\u0000\u00f4\u00f6.\u007fx'\b\u007f,\u00f0\r\u0094!\u00d3\u00c0\u0016|\u0004\u009cX\u00d7lL\u0097\u0081\u00b3\u00f4+z\u00ef\u0081l\u00d8\u00d8\u001e\u00d7\u00f9\u00e4t\u00dfU|\u009e\u00b7\u0011\u00db\u0085\u00c0>\u0014\u00be\u00c3\u00ed\u0096T\u00b7\u00c9\u00c9\u009fx\u00d4\u00d8?o\u00d2\u0095\u0088\u00c8\u00dc\u0082\u00b7\u00d8[\u00ddn0!Q\u00deA(\u001eld\u00f5\u0003\u0091?L\u00af\u00b8\u00b1\u0092~@\u00cb\\\u0013 X\u00cd\u00ea\u00b8fu\u009d\u00d7!\u0010\u00e0\u00b4\u00d4\u00b5h1vk\u00b9\u00ef\u00d8\u0017\u00ff\u0017\u0007\u00dd8+\u00d0\u00de%M\u00a5V\u00f9#\u001fq\u00e4\u001dI\u0096\u00dcW\u008f\u00efw\t\u008c\u00116\u00d4\u00a4\u00aaM\u00a7\u00c7\u0005\u001c\u00e5\u008c\u0082z\u007fCbYv\u0092\u0012\u00f9\u0090\t1\u00e4\u00fdqb(\u00b7?\u009b\u0000\u0010^J\u0006\u00ae\u00bc\u008b\u00b4\u00d2\u0005\u0011\u0083\u00aa\u00df\u00e9n\u00f3\u0010\u00ae\u0093@\u00fe\u0000\u00f1\u00a9\u00aa\u00dc\u0084\u00af\u008ab\u00ad\u001e\u00b0\u0010oYg\u001a\u001f\u0018\u00e6\u008b7\u0016\r\u00fc\u000e\u00c9\u00b8\u00eeH\u0010M\u0011\u00c2\u00bc2\u00a8\u00b5\u00c8\u009a\t\u00b9z\u00b0\u00b2\u00e5\u00b7\u0000\u00d6\u00c8@'Q\u00be\u00b2.\u0000\u009d\u0013\u00c3t\u00a8\u00da\u00b7^\u001b,c*e9\u0083'R\u0010\u0001\u00f5\u0087\u00a5dL\u00a0\u000b\u00d6\tD&x\r\u00e7\u008aG\u001dx\u00fd6+\u00eb\u00a5\u00e1\u0014\u00c5p4q\u008e\u00f7(v#fR\u0007\u00ad`\u00b0\u0004\u00f7\u00bdN\u00eca\u00bb\u00ce\u00bff\u00b6\u00f1\u0091\u008c\u00c2\u00ae\u0002.\u00b0\u00e3\u00e6Z,\u009b\u00c0\u0098\u00a9\\\u0007\u00e6V\u00c3\u00e2\u008c\u00da\u00d7\u00ecQk\u00ca<=\u009aU\u00b2`\u00dace\bd\u00140%\u00e9\u0004^\u0096+\u001b%R\u00e2\u00d3\u00e8G\u00d8\u0088(\u0088\u0083\u0082\u0096\u00d3,b\u00c5\u0082aB\u0002\u0005\u00eaEHm\u00bf_\u00beS\u00f8\u00a8\u000f\u0006\u0091\u00aeX1:\u0010\u001b\u000b\u00c9o\u00e8\u00ee\u0094\u008c\u00ab\u00df%*\u0099\u00d1\u0086)8\u00d1(\u00cdHu\u00d0\u0082\u00ec>S\u0095\u00d5\u00c1\u001f[\u008d,\u008cpM\u00ca\u008d\u001f\u00e3q!\u0087\u00a0y\u00c7\u00ed\u00f1\u001f\u00bbe.\u0014\u00f4\u00a42\u00ba\u00cbE\u00be\u0014\rK1G\u00e9Y\u0089\u00c4\u00b8#\u001d \u00d1Q\u00a5\u00f8\u00c9\u00e1H\u00d6\u00e2X|ci\u00d5:\u008bu\u0092\u00df\u00a1}\u00f0{\u00af\u00c0\u00df\u008d\u00fb\u0016M:Y8;\u00e1\u00df\u0099\u0090K\u008a\u0095\u00be\u00e868M3\u00faE\u00fb]tOq\u00f1\u00bbO\u00b5\u00c1.\u001bM\u00bdY\u00f4\u00cbL\u009b$\u0093\u00b4\u00e9\u00b3\u0001\u0001>\u00ee\u00cc\u00f8\u00fb\b\u00eb7\u0003\u00df\u007f\u00df\u00b8\u0097 \u00be\u00ba\u00c55|N\u00f1\u00abU\u00fc/\b\u0010\u0018\u00bf4\u00c5\u000esZII#\u0092\u00ea\u00c0\u00f9\u00c4\u00b7\u00e8oe\u0010\u00ed\u00c9c\u00db\u00a5'\u00df\u00ff^P\u0083@TcG<(\u00f33s\u00da\u0083\u00de\u00bes<\u00a7\u00b1\u00ac\u00ab\u00d8+\u00c7\u00e4Y\u0083\u00adh\u000fM\u00f5j\u00d5Mk[e/b\u0087\u00cf\u00d5\u001a\u001aZ\u00f0} S>\u00db\u00bd@\u00c8K&c\u00b7\u001e\u00b6\u00af\u00d8\"\u00fd\u00af\u00bb\u008c\u0084\u00acT78\u00c3\u00196\u00ac\u00b9\u0005\u00f3\u008d =\u0080V\u00a6\u00b6\u0093o&T\u0013\u0084\u001f\u00f6ap\u0011\u0010\u00e6\u00c7v\u0004\n\u00d2s6\u00d8t,@\u00f5\u00ae\u001e z\u00bc\u00c9Ab\u0087u=\u00ea\u00ed\u001f\u0083\u0086\u0017\r\u00ee\u00b4\u0013G\u008e\u00c9\u00c0\u00df\u0096?\u00ce\u00fd%\u00b2\u0081\u0006\r\u0018\u0092\u00b4o\nf\u009eX\u00d3Te\u00a7\u00ab_\u001bH\u009e\u00bfB\u00f7\u008e\u00ed\u0094\u00fdt \rf\u00d3Z\u0006<!\u000f?)-#I\u001e\u00adn\u009c\u00f1\u00e3i*zP\u001cf\u00c6\u001e\\\u00b2\u00b5\u00f9\u0016(\u009cUL\u0085j\u0098!\u00e03;0F\u00b9`1\u00ae[%\u00a3t\u0012JC\u00ed\u00a3\u00fc\u00bb&0\u00d0\u0080\u00b8\u00d6\u00ea\u00d4\u00beW\u00c6\u00df$\u0018Z\u00fcn\u00d5\u00d9\u0013M)\u00da?\u0007\u001b`\u00c1(\u00e6\u0011\u00e1\u00ed\u00ce\u0091\u0003\u00afw(S\u0015\u00fa\u0095S\u00bb\u0082\u0017$\u008b}}='\u00e7\u00a9\u00aeOQN\u00c0\u0013\u009e1\u00a8|\u00f1dKq\u0011\u00e9\u0086~\u00de\u00e8\n\u00036\u00c9\u0010f\u0095\u000f\u00dc\u0017C\u008d\u00e3\u00ed\u00e5\u00ca\u001b\u00fb@\u008c\u00daHK\u0016\u000e\u00a0\u00b7X\u00ac\u009d\u001d\u001c\b\u008b\u007f\u00f4\u0091J\u0080S\u0002\u00c8\u00f4w\u00c6\r\u00e2zc\u00de\u00f9\u00f4>b3\u0081\u00a7f\u00b4?\u00b6\u00ec\u00caL\u008d\u00bc\u00046F\u00df\u00e7\u00aa\bv\u00a4\r\u00ea\u009eSc\u00ff\u0018\u00fc\u00bcurL\bSQ\n\u00e6\u00fc\u00a98/\u00058\u00c1\u0010\u00c1\u009bR\u00f0p\u0006\u00eb\u00cb$\u00b0\u00b8\u00a1\u001a|\u00d9\u00d2\u0087r@\u00ae\u00f1\u00bdP\u0086BG\u001d\u0000\u00d2\u0005\u00fa\u0088\u001c\u008ew^C\u00a6\u000bW\u00a0l\u00cf\u0081E\u00ee\u0002KzZ\u00a5 x\u00c3\u0003c\u0010\u000f\u000bc\u00feW\u00de\u00ab8y\u008b.nidQY\u00a1\u00e8\u0092v\u0010^\u00cb\u00df\u00ea\u000f\u00be(\u00c7\u00174\u008aA\u00a7:R\u00a3\u00c7{\u0099\u00c8\u00a3\u00d7}\u00ea\u009a\u0003A\u00de\u00c50\u00b6Z\u00c9\u009azz0\u009c\u00e0\u00d0\u00d2\tc\u00c0\u00d8f\u00e9\u0010\u00faY\u00c7\u00ad\u00b2\u00a9B\u0095\u0004!p\u00c2\u00b3\u0014&5 K\u00bf\u00e1\n\u00de\u0001\u00d9\u00f6G\u00c4\u0082:\u00b0Z\u0012N+\u009d\u00a7\u00beHl\u0016\nn\u00ba\u00b4hq#\"\u0081\u0018C\u00d5G'\u0017\u00a0\u00e1\u0007WI\u00ca\u0001\u00ac=\u00e9s\u00c6\u00a47!\u001f0\u0003\u00ae(A\u00e9\u00c3=\u001c\u00e1\u0015\u00a6V)(:8#*\u00e3\u00ac\u00d3g\u00c1\u00a2)\"EF\u00e3X[ +6F\u009a\u001a\u00f8C\u00ea\u00be\u001c\u001ch%\u0081w\u0096\u00c6\u00b6\u00d9\u00f3\u0094\u00f5\n\u00b1\u00e4\u009c\u00b3\u00be\u009ax\u00b6\u008b\u009aL%\u001f.*m\u00f7\u00bfc\u00d0-\u009cf\u00d8\u00a2\u00b0I\u00e5\u00b4\u00d6\u008f~\u00bf\u0097,\u00e2\u00e8\u0088\u0095\u00bb\u000b\u00be\u00d7\u0006\"\u00e3\u0081\t\u00f4\u00e8\u0094\u0007U\u00b13\u00e4\u00a5\u00feY\u00fb\u00a6\u00d9\u00069\u00ef\u001b\u00b3\u0015\u00af9a\u00e7\u00b0?\u00ff4\u00fe\u00c5x\u0093\u009b\u0011I\r\u00e9S\u00e8?\u00e5! \u00b8\u0003 \u00ec\u00c7.\u00e9z>\u00db\u008a\u00c8@G\u00a6V9\u0095\u0092\u0002y\n,\u0089\u00d0#\u0000j\u0004\u0086?\u00f4\u00bbX) \u00eed\u0004|5\u008b\u00b0\u00f3\u00cf\u00da\u00ab\u00b3\u00ee\u00e0\u00ef\u00a0\u00fc.\u00c5\u009ah\u00f4Vc3\u00d9\u00a4\u0085$*<Y8\u00b8?\u00d87`V\f#t\u00f6w\u00bbC\u00d4\u0015\u00ba\u00d1\u0089\u009b\u00db]d8c\u00d7c\u0088\u00b8\u00b3T\u00b4i\u0011\u00ce\u00a4]BA\u001dP\u0088\u0019\u00d4\u009c\u00d9\u00a0\u00f4\u00d7\u00b23d\u00a9S\u0088^\u00f3`1\u009aH>\u00fdO1\u00c7\u0085\u00ab:[h/\u0017\u00d6\u00ee_\u00a2V]\u00e2\u00ef\u000f\u0015 \u00fe\r@b\u000f{\u00f0\u00f3\u00ab\u00e1\u00dfrp\u0010\u001b$\u00c8\u001a\u0013\u0092\u00b6\u00cd\u0084\u00d8!\u00fb\u00efA\u008dD\u00a6A\u0016\u0003\u0006\u00d6Os\u00b22KL=\u0088\u00a2\u00a3c:\u00e1\u00ab\"T\u009c\u00b5\u009d\u00d4\u00ce\u001f\u00a5g\u00c1\u0099M`\u00e7jQ\u00f5\u0015\u00eb(t\u00a1\u0019/Vk\u00f0\u0087d\u00ad[\u0016\u008b\u0087\u0099cA\u00e3\u0013\u00e5wr\"\u009b1\u00bb\u00dfKE\u00c3H\u00c7\u00ed;\u00bbsb\u0015\u00bdI \u00aah\u00ebA)\u00c2F1\u008e8h\u00a4\u00dbk-\u00c5j\u0095\u00ed\u00cb\u00d3\u00ba\u0098\u00cc].BP\u00a2\u008c\u00fa\u00eb \u00ae\u00b64H\u00c9\u001au\u00fa\u0090\u00e0\u00e5\u00d3\u00d4\u001aZy6\u00f4\u00f5/\u00a7lG\u00c2N1 \u00a1's\u00bbq\u0010\u00a3\u00d5\u0002\u0099\u00e8\u00e6?\u00fe\u0010\u001b\u0082\u00fd$1\u00b9\u00eb \u00d8\u00c2\u00f8\u00a5R\u00b4\u00e6\u00cc\u00b6\u00ab;\u0088\u00a1\u00a6\u00f1\u00a6<\u00aa\u00d1\t\r\u00afA\u0017\u0017c\u00c6\u00a92\u00a72\u00d1\u0010\u0087=\u00a5\u00fe\u00a3\u00df,e\u00a1M\u0080\u001d\u00f3\u000f\u00a1\u0099 :\u00ac\u00fc\u00ba\u00ca\u0010H\u000bc\u00f4\u00b0\u00bf\u001a\u008fb\u001eR)\u00db\u00d2\u00ba\u0010c\u00e6\u00bcJ\r\u0006oc\u009f\u00cc\u0010X\u0015\u00ac\u00e5\u00ce#i\u00e6\u00fb\u00cd\u00a6\u00c1;0e\u00e8 \u0004^\u00ba\u00ed2\u00a2\u00b1\u00e7R;\u0019\u00dd`\u0001\u00b3|c\u0084\u00b6G\u00a5NE\u00f5-'A7K2\u0094\u00b2\u0010\u00f7DQ]\u0013\u00ba*\u0013QES\u00b8qk?% 2P\u00e7\u00b9\u0011\u00ee\u00b0\u00ec\u00e8\u0001g\u00e9zc\u00913\u009e?|0\u00c9\u00ef>>\u0001\u00a3\u001d.\u00be\u00aaV\u009a \u00ef>f\u00f1C\u00bfn\u00a9\u0094\u00b2J\u00e9\"`\u001e\u009e\u009c\u008b\u0016%\u0005\u00cb\u0098:\u00cfcR\u001d\u008b\u00a7TN \u009f\u007f\u0098\u001f.\u0095\u0001\u0083\u00b2a\u00cbS\u0000\u0019\u00d5\u00e5\u00c5N\u00da\u00e0\u0019\u00a1\u0098\u0090\u008e?i\u0081\u009b\"\u00fa\u0093 \u00d7\u00be\u0013`y\u00ffwW\u00a1\u00a3\u00c2a\u000b^\u0007\u00bb:\u00d0\u008a\u00c6\u00eb\u00c4\u00d6\r\u00d2\u001d\u008b\u00eb\u00b7\u00ca\u00e6\u00d3\u0010\u00c5\u00e1\u0003\u00a4a&\u00e9\u0082`\u00f3H\u00e7\u0094w\u00bf@ |\t\n4\u001f$j\u00ba\u008f\u00e5\u00eei>\u00d3QJ\u0086~\u00ffvu\u00afuU\u00a7\u00a8:\u00fe\u00d5@/\u00d00\u00da\u001f\u008b\r\u009b\u0093\u00e1\u0010\u008fr\u00d0\n\u009a`\u0005\u0095\u00a6\u00d0\f\u0004~\u00b7\u00bci2\u00b1\u008f\u0018\u00b0Q\u00db\u00fd?\u00bd\u00f2m\u0087\u009b\u00d4*\u001aU\u0086N\u00b5}\u0098\u008a\u0010\u001dA\u00c5\u000bz\u0013$]\u0007\u00ca\u00bad\u0087G\u00dek@\u00f3\u00bd\u0099\u0006Ye\u00a7\u00be\u000b\n93\u00ed>\u001b\u0095\u00ae\u0012+G\n\u001011\u00c3/\u00bfc\u00d5\u00ea\u00c74q\u00a0&\u00d4\u00fa\u00b1\u0000\u00f3\f\u0010\u00af\u00db\u00aa.\u0093\u00e8Mj\u0080*+V\u00d5N\u00b8\u00edJ#\u00b8\u001e\u00abp \u00d1mx8O\u00e0\u00e9H\u00df\r\u0099\u00c3B>b8d\u00b4\u001d\u00f0\u000bB\u0003z\u00d4\u00ec\u00d0\u0081\u00f9q?4 \u00d0\u00e46\u009d\u009a\u00bd|\u0087\u00ee\u0082\u00a7]a\u00f2t\u00e3$qVr\u00fazK)\u00d0\u0004x\u0083\u001c\"\u00cd5 z\u00dd\u0006\u00a4\u00da|O\u00f0\u0015\u00df\u00f1\u0004\u00048\u00ae\u00c5\u00d9\u00efG\u0095\u0088\u00eb\u0089\u0011\u0006\u00a7\u00eej\u00ec\u008e?\u00d3\u00180Q\u0097\u00a3\u00fcw\u009dq4\u00dfsB\u00ab\u00a8\u00fbe\u00c5\u00cf\u00a8\u001fQ-0\u00e5\u0018\u00f9]<8\u00c6\u00a6C\u001bL\u00d7(\u00d8\u00c8r`\u00e0 \u00e7A\u0081\u00c3\u0014\u00e3\u00a6\u0010\u0093\u00a4\u0080\u00c850R5w\u00dbL\u00f5\\\u00d6\u008a\u0087@\u0088\u00f2\u009b\u00b0\u0004\u0003\u00d5\u00a9D\u008d\u008a\u0081\u00b4\u00dd\u00e1M\u00ee\u00e7\u00d9\u00b3\u00b4:\u00e5\u00c4\u00f2\u0090\u00b8\r\u0000,\u00f4\u00dc=\u00ef\u00a1\u00d1\u00f0y\u00b6\u00deQ\u00e1Z\u00db;\u00d20Jh\u00b4\t\u00a4\u00ad\u0001\n-\u001d\u0012\u001e\u00c6!\u00d3\u00c5\u0084\u0018+\u00e1ZuJ\u00d8\u0090\u00bf+\u0095\u00a6\u001a\u00aa\u0090\u00b5\u00be3\u00a9.\u00f7M\u00bax\u00d60ST*d\u00bcw\u00f8>\u0001\u00fc\u00c9\u00cfC\u00e0\u0005\u0018\u00dfa_;\u00bc\u001c\u00fc\r(\u0080O\u00b7b\u00d2\u00ce\u00f6\u00cc\u00e0=\u009d\u00c0#GR\u0002+\u00a48\u00c0\u00e4\u00b4!\u0018,i<\u00e0\u0098\u0084\u00ca\u009d^\u0004\u001azSS\u00c0~\u00cfK\u00a0\u00f8-^\u00a2\u0086 \u0084AW B\u00f4P\u0098'0\u00dd\u0010\u00ca\u00e7\u00c9Q\u0013\u0001\u0099\u00fb\u00ee\u0086\u00f2C\u00d8r>\u009d\u00b35\u00e4\u00c2H\u00a4\u00b3'\u00bbA\u00bdj\u00a4h\u009fq\u0014\u00eah\u00c93\n#\u00ef)^\u00ae\u009a1\u00d8P%T\u00e2)B\u007f\u0010~\u00ac@\u001fCb\u00fb\u000b\t\u00e6\u00fct5GO\u000f\u0092\\\u009c\u00a7\u0007c\u0092\u00ec\u00f7\u00ec\u00a8\u00ab\u001e^MT\u00f0\u0015]+\u009f/\u00a6H\u00ac\u00ae\u00d3\u00b0*\u00c5k0:\u000f\u00f1\u00fd\u00b0L0\u00c12bN|\u00bd\u00b9\u000fH\u00bb\u00dc\u00c3-e\u0017\u0097\u00c9YU\u0081\u00fe(\u00beQd%\u0007\u00a9MqGw\u00bb\u0094At\u00a1\u00ce<\u00c2x\u0097%\u00e5\u00e8\u001d5\u00b4\u00a2tx\u0015\u0099\u00d5\u00a3B:\u0010\u0080_\u00c5\u0087\u00e01\u00c1\u00edU\u008e\u009e\u009a\u00acQ\u0099\u0007\u0018\u008d\u00c7\u00cd\f\u00c5g1\u00a2\u00ae\t\u00db\u0001\u00a0>\u0018\u0012\u00d1\u00e8\b\u008e?\u00ff\u00e1JX\bv\u00e3j\t\u00e9\u00fc-\u00das%\u00bc\u0097\u0010\b\u00d1K\u00bdg\u0097\u00b7\u00e7h\u001f\u0081\u00aa\u00c5\u0080#\u00e4(\u00ec\u00ad\u001a\r\u008a\u0002\u00bc(\u00c7M\u0007\u00b4\u0082?\u0097\u00b5\u00de\u0006d\u00a3\u00896\u0018\u00a6\u00d0J5\u00b7\u001a\u0006xp@\u00c5d\u00b3`\u00dfo\u0099\u00d8Z\u0081\u00bb=\u00db\u00e7\u00ec\u001c\u000fO0\u00b8\u00cd\u00c6\u00bd\u009f(\u00e4];k\u009f+\u00c5\u0092\u00edI\u009f\u00ceF}\u00a2a\u001ae\u001f\u0019\u00a9\u00c0\u0094\\\u00a0\u0010\u0000\u00c8\u00bb[\u00ca\u009f\u0085\u0083*\u00e94\u00ac\u009a\u00dbP$1\u001b\u00ff6DSO,[\u00f3~\u00131\u00f5\u0003\u0091\u00b8$\u00831\u0094\\\u009c\u00ed\u00c7=q_\u00efa[\u00d8 \u000fM\u00ac\u00b7\u000f\u0013XC\u001d\u00b6\u0083b\u007f\u00be\u00ac\u00b0\u00b2\u00f5 \u00c5WS\u009b\u008eJ\u00d1^\u0093o\u0093\u00e7\u00e4>\u00be&r\u00e5\u00a8lyg\u00b6\u0088\u00bc\u001e\u00e4\u0018\u00a5\u00fc[2u\u00a0\u0019oZ\u00c6:\u00be\u00bf8K\u00b5\u00a1R{\u00d8\u00c6\"\u0015\u009b\u0010\u00fe\u008d\u00f9m\u0006H\u00e7k\u00ed\u00be5\u0099'\u00b1\"\u00a0 :T\u0088\u00e2\u0093\u00c6\u00e7x\u00c8\u00fb\u008d?\u00b6\u0002l\n+\u008d\u00beH\u00b8y\t\u00ca5\u00b0\u0097D36\u00a2\u0085`\u00feJ\u00b3\u0013\u00ae3P(=\u0005G\u0081f6'}\u00c3E;\u00ca\u00e6\u00d1\u001c\u0010P\u0015\u00bdT''\u00cesu\u00f4\u000b2\n@\u000b\u00b7\u00b1^\u00b2_\u00fd\u00d8\u00dc\u00df\u00e7\u00c3C\u0089\u001f\u0083\u00de\u00d2\u00e246\u0094\\\u00c8\u00b7\u008d-c\u00ba1)\u0013d\u00fb{ I\"\u00dd\u00de\u0086\u00e8\u00bb\u0011\u0080\u0087\u00bf{4\u00e4@\u00d7Tp\u00db*1q\u0018\u00a3+o)F\u0014B\u0080\u001b\u008f\u0015\u00b8u\u00d8\u0003V\u0015_\u0003\u00ed\u00f6\u00dd8\u00a6\u0010 )\u008cD^\u00ebX\u00949X\u0090\u00a5\u00bf\u00acq@@\tf\u0000\u00a6\u0080\n2]\u00fbI\u00b8o,\u00e4>K\u00e7\u00e6V\u0015\u0002\u0091\"\u0003\u008c\u001c\u008f\u00e0\u00ced\u00b3\u00b5p1Ud\u00aa\u00ae\u008c\u00cb\tE\u00e1\f%1a\u009cn\u00dcL\u001f\u00be:\u001dD\u00d0|1\u00c8\u0018\u00e8\u000f\u00dd\u0010\u00fb\u0086E\u0000\u00fd\u00ac\u00f9.\u009f\u00a0\u0099\u0096\u00c5\u00b7'\b0\u0015Q\u00a2\u0013\u009f\u00ba\u00b4\u0087}\t\u0012&|I/q=\u00e4\u00984\u00df\u00b7S*\u0016\u00039\u00d9\u00a8\u00e4v%\u0081\u00a4Z,\u00b3\u00f0\u0016N@\u0099Z\u00ac\u00db\u00cdbf`>V}\u00e4\u00be\u009e\u00a4\u0011q\u0098#%0\u00b5\u001e\u00c8\u00f5n\u00fa\u00d5A\u00dd&R\u00cfX\u008d\u00fd\u00ff\u009a\u00be\u00f6(y\"#\u00b3\u00e9\u00c7\u00c7z\u00ff/\u00a3\u00d4\u008eg\u00ec\u00d2)\u00037m\u0010\u00c8-\u00c5Xv\u00c7F\u0090S\u00e1\u008c\u0097\u0017\u0001\u00f1Y6\u001e\u001e\u0089@e@?\u00e2\u00bd\u00ae\u0015\u00a8K\u0001\u00a6\"\u00dc\u0016\u00a5.\u00b0\u00d9h\u00f9\u00b0\u0010fdD/\u00f3\u00b2\u00cf@G$dq\u0015Y\u0091?\u0018\u00e4,\u0088d1\u0087\u00ec/\u00c0nQ=\u00c0j\u009d\u00b1Y\u00a2\u00a6\u001f\u0099D\u00bd\u007fx\u00ae\u00b6\u00f2\u00e1\u00a6\u00e7\u00f3\u00d5\u00fe\u0006\u00b4\u00cd\u00e0]\u00a6:\u00faK\u00f5R\u00ab\r~\u0081\u00e7\u00f8\u001e\b\u008b\u0095\u0087\u0097\u00fb)\u00d3a\u00b3\u00cc\b\u00b8\u009aP\u00e3\u00c16\u00b1\u00a8\u00a68q\u0007\u0018T*\u00ee\u00c5<\u00c9)3\u00f1\u0001\u00b5'(\u00a4\u00de\u00f4\u00cf\u0015>Of\u0095\u00fc\u00d6\u0006!-\u00ab\u001bI\u00ec\u00de\u00af)\u0012\u00a6\u00c7z\u008a|\u00e150\u00f5\u0096\u00e3\u00a0\u009d\u00c8T\u00ca\u001e\u008e\u00ea2\u00f1\u0090\u0097\u0011\u00bfH\fj\u00cc\u0003 \u00b3L \u00ea\u0094 )~\u00bb\u008b\u00e5\u00b3[&i*k6ZX\u00f8\u00cd\u000e\u00d9\u00cdnB0\u00d35\u00e8\u00db\u00ffTe\u0010\u00a0\u0081{\u00d3s\u00c3\u0094\u00bdT_]yly\u00eaR \u00cd|\u00e9j\u00a9u\u0090\u00d8\u000f\u00e9g\u009d\u00b2\u00c9\u00a8\u00da\u00c6\u0000\u00b6\u00c6m\u00c0Z\u0017\u0086\u00ee\u001b\u00a7N9G\u00b7(')\u0017\u00eb\u009aP\u00deL-\u0096l\u00d2\u00ce\u00cd\u0012\u00e1]\u0084\\\u009a@I\u00f3\u0015.\u00f2\u00eaP\u00a6X\u00abx\u00d2\u00e2\u00cd0ik7\u00bchV\u00f8F[\u00f9\u00b1\u00fa\u00e2VT\u00c25\u00a3\u0004*>\u00f5RGY\u00fc\r\u0092\u00d8Y\u00cc\u0089Q\u00d4\u0093\u000eH|\u00f5r\u0004\u00b2\u0080i!Bc\u00f45}\u00ab\u00d0\u0002W\u009c\u000b\u00ef\u00df\u00d4k\u00e8\u00c5\u00cd\u0007\u00904X\u00d3\u00afK\u0010\u00eaM\u0018\u0089\u001dH\u00ff\u00e0\u00e5x\u008f\u00e7\u009fx[\u0014\u00af\u00cc^\u00eb\u00f2\u0096\u008cvA\u00f3\u00e2\u009d\u00ae\u00e5\u00c0~b\u0099H]\u001b\u0012 /i\u00b45V$\u001c\u00b6\u0014\u00aa\u0003H\u0087\u00bb\u00fc\u0087\u00cd\u001a g\u001dI\u00beh\u00a4Qr?\u00b6\u00e0\u00bf\u00e1(\u00c6\u00e8\u00c5g\u0084\f-R2\u0001\u00ffq\u00b7\u00b4\u00e9\u0018\u0012N\u00a9~<\u00c0]\u00ccd\u00b2\u00a6=\u00e0\u001e\u00c1\u0001.\u00afb\u0018\u0019\u00b8\u00dc\u00a8\u0018\u00c7<zB@\u008f|O@F\u0007\u0010\u00b6\u001e\u0010\u00ba\u008c\u00fb0_\u00ba\u0090v|\u0010\u00b6W\u00a0[\u0001b\u00b1\u00a6\u00a1\u0014\u00fe\u00a5>\u00d4\u00e4\u00a4 6\u00fab\u00a3st\u00f2C\u0015\u00ca\u00cd\u00dd\u00ec\b\u00bd%\u0007\u0005\u00bf\u00a0\u00bfT\u00cb\u00b0]\u00ce\u0097\u00c4\u0018\u00d7Q\u001f\u0018\u00bb\u00e2.@\u00cb\u0081Ck\n\u0007\u0098\u0089k\u00c3:b\u009d\u00e0\u00beA0\u00deR\u00b8\u0018\u00edrG\u0088\u0087\u0019\u008e\u00c1\u00f2u\b\u0083Z\u00fbF+\u00e1\u00a9x\u0002wEMx \u0005\u009e\u00c3[\u00ce\u00cf\u00fe\u008d\u0011;>A\u0018s\u00b6$I\u00b7\u00e1\u0003\u00ce\u00a6\u00bfu\u00ae \u00be\u0094:\u00f5\u00fe\u00a1h\u00eeM\u00dd\f\u0012oJD\u00c4\u00e6\u00f5\u00bb\u00d1Q\u00c7\u0091\u00e8\u00fb4\u00faS\u0091\u0017\u00e6(\u0018\u00fb\u00fbL\u0001u\\\u00ba\u00ccv\u00b6\u0000\u001e\u00e4\u00ad\u000b\u001c`\u008e\u009c\u00c2\u009bbX\u00e9\u00ff\u0006]\u00e0An\u0014\u009a\u0099\u00ddw\u00b2\u0005\u009e'\u00c0\u0098\u00ff*\u00bej\u00cdx^t^uGV\u008c\u0086\u0017\u00cf\u00cfq\u00abtn\u00ab\u00b1\u0010=m\u00a5k\u00bfk\u00ea\u00c5\u008e\u00a8\u0000m:\u0018\u00adw\u001d\r\u00fb\u001f\u0004\u00cd\u0005b#\u0092\u00b7\u00d3\u00a05\u00e9\u0001sM\u00d5\u0007r\u008bP\u0099C\u0097xo\u00a1\u00f8BO\u00d3\u00e1\n\u00ae\u00c2\u00f7\u00c0\u00aa\u00f9c&\u00a5X\u00c2\u00ef8L\u009f\u00d5\u00f1Z\u00b8\u0001\u0095\u00d4\u00a9\u009bZ\u00a1\u00b4\u00e8V\u0083?\u00cf\u0094\u0097\u00a5\u00f73\"(o\u00e1\u008byj\b\u00eb\u0089#\u0015\u00fe\u0096\u0003\u009e\u00ad\u0000n\u00f1\t\u00be\u00f3\u00c6m\u00ec\u009a\u00ado\u0095\u00c7\u0010\u00d1Ye?\u00c3\u0019\u0006W\u00d7\u0004/\u00f3t\u0084\u0016\u001b\u0010\u0081!\u00a7\u0090=7y\u00ed\u001a\u00ac\u00068e{\u00aft\u0010\u001d\u00ed\u00bc\u00f9\u00b4,\u008b\u00d7\u00f5\u0099\u00cb?]\u00ed\u00b6I(\u00d4nu\u00ed^\u0016\u0081\u00c8\u00fc2.\u00ea\u001f9\u00a9 M\u00c0\u00fa\u00d6\u00eeS*\u009f<\u00a8\u00bc\u00e9e\u00db\u00a5\u0080\u008b\u0089\u00df\u009a\u000e\u00e7\u00bdI\u0010,\u0088\u00e9H\u00ed\u001c\u00d4\t\u00cf\u0019r\u009eq\u00d8\u00d2\u00ad \u0089\u00da\"\u00ed\u00db\u00fdL\u00bb\u00bf\u00b8Qw\u00f1R\u00c7\u00f2\u00a9\u0089\u00ed{\u0082\u0098\u00f4M\u00bf@s\u008d\u008c\u00f3s\u008eXvO\u00b7\u000e\u00d6#\u00ba\u00c3\u00c9\u00ab\u00b3\u000b\u00e92\u0085[H.\u00a2w\u00e3\u00b5A\u0016\"\u00bf\u0095\u0014\u0091e\u00f7#\u00cc\u00f6\u0002Ag\u00c4_\u009eM\u00e4\u001c\u0007\u00ba\u0001\u00bd0\u0000\u00fe\u00bb\u0098\"j6\u00ec\u00d4\u00ec\u00c7\u00c0\u00d3\u00b7T\u00dd2\u0091\tQ-p\u0001\u0080\u001fc\u000b\u00dc\u00e8:\u00b6\u0086^\u008a\u0092kC,\u00ce\u001e\u0010\u0088\u00f6{\u0015&w\u0000\u00f6\u00e4\"+\u007fH\u00fe=\u0084\u0010\u00d3k\u00f3\n\u0011\u00a6\u00d0\u00adD\u00e4 A\t3\u001a\u0013(\u00f8\u0016*^$\u00eb\u00a7\u0011\u00f2\u00de\u00a65w\u0015\u009d\u009e\u008c\u00a5H\u008b\u0097G\f\u00b4\u001b\u00b0\u00fc\u00a0LC%\u000b\u00fc\u00a7\u00dc6:\u00b4\u001a\u00f28\u00d7\u008d=`\u00bap\u0088\"\u009cR\u008c\u00e7\u00a2\u0014,_\u001f\u00cfC\u009d\u00f4\u00e4\u0082\u001e\u00f3\u00034\u00e6\u00c2'@\u0084\u00c5\u0095HuF\u00d5\u00c2t\u00ef\u00afw\f\u0092\u0005e\u007f\u00ef\u0002\u00bd\u00d4\u00b8\u009d4) [\u00fd\u009ck\u001b\u0080\u00ba\u0006\u00b7\u0095mCVI\u0081A\u001fn\u00ff\u00ab\u007f\u00e6\u0096Y\u001b>\u00c4\u0084|4\u0085\u00bb8\u00d2\u00ce<\u00e1UA'\u0094J\u00a9\u009d\u00a3\u00f3=9\u00c8V'\u00ef\u0093G\u00e8\u000b\u00d9\t\u00d15)\u00d9#\u00a2\u00b8\u000eG\"\u001d\u00e9\u00d4\u00cei\u00d7\u00f1\u00camv\u00d0\u0002\u00f1\u007fYT\u0018\u00de4\u00ed\u00efxZm\u00a4\u00e9\u0006\u00a8\u0016\u00f1\f\u0088\\\u0080d\u00c3\u00ff\u00ae\"\u00a7y\u00f3v\u00c5<:JA\u0001\"\u00a0s(\u0096\u00f7\u00b5\u0080\u00e3\u0088\u0082:4\u00ea^\u00be\u00bf+\na\u00ddka,\u00c6\u009b\u00fc\u00c0/sM6p\u0013\u0088\u0093Qm\u00a6MQ<jT\u0089\u00ad\u0092b\u00ac\u00fa\u0088\u0081y\u00a6g\u0017\ns35\u0082t\u00ac\u00ac\bN%\u00fa\u008d\u001e\b\u0091\u0085\u0012\fl\u009aO\u00a3\u00d3\u0092\u0097\u00e9\u0083\u00ff^\u00bcM\u0085}6\u00ae~ 47\u00f9\u0088[C?E\u00ce0\u00bd\u00ab\u001c\u00c5\u00fb\u00b8\u00a7=\u0088\u0099BC\u00bc\u008b\u00d8\b`Q\u000b\u00d0\u00f8\u00ca0`kL\u00da\u001d\u00a4\u0098\u00c0\u00d6\u0000q\u00b0\u0000b6\u00b4\u00ec%\u009b\u001dL5\u000bh\u00c5p\u00c1c'\u00f1\u00e5\u00a6E\u00a1\u0002\u00a3\u00bfi\u00f3\u0087q\u00f7\u0000\u00d2;(\u00c16 #\u00f67\u00f6\u009a^\u0082\u00b2f/&\u00a1\u00d8\u00d0\u0084hx\u0090\u0013K\u0001\u001eC\u00ebI\u0019\u001e\u000fk\u00e9\u00db\u00c6 \u00c9\u00a0\u00a2\u0081n4\u00beB\u0019\u000bD>\u00be\u0084\u008e\u00f8\u001c\u008ed\u00b9~1\u0016[pE\u0098\u00aa\u00f58\u009c\u00ba@M,~\u0085\u00c2\r+)U\f\u00bd\u0015{\u00d0t/g\u008d\u00d1\u00abg\u00f0\u009b;g\u00d1E\u00d3G\u0004\u008e\u00d9e\u00fc\u000fv.6\u0089\u00e1\u00d5\u00f2\u00c2\u0003\u0012\u001cv\u00e6\u009dD\u00cc|\t\u000f\u008c\u00c1\u0017\u0097/\u00d1D\u0084s\u00e30\t\u0087\u00ad\u0001c\u008f\u00a8U+#\u0092\n\u00d6}\u009e#m\u0099\u0005\u00e4\u00a7\f\u0014d\u00aaP\u00e7\u0002)\u00a9\u00f4g\u00b8\u0017\b\u009f\u00e6jz\u008c\u0011\u00f7\u00a5\u00d7>E\u00a5\u00d3(\u00e6\u00c5+\u0018h\u0011gb\u0002\u009bZ\u0015_\u00e1\u0019\u008d\u00ca\u00bd\u00d7\u000f\u00bb\u00d7~;\u00c8x\u00f36\u0084\u00fe\u00bf\u00ec\u00c9\u00bbST\u00ad$\u008a3\u0010\u00ceY]\u001f.\u00c0\u00f9\u00e2\u00df>\u0000a\u00a3\u00f2}\"@\u001e\u009cw\u00fb\u001eJ\u00cb\u00cb\u0091\u00a8\u00e5P\u00ab.\u00f7\u00ae\u00e7\u00a7\u0011\u00ba\u0090\u00e8\u0015]7\\\u00c4O1\u001dC\u00e2\u0089\"\u00d2\u0019\u00e7\\q\u00da{y\u00d3j)\u00c0\u00b5\u00db\u00d4\u00a8g\u00f6\u00c6\u0097|\u00fc\u0091\u00f8\u00fe\u00f3p\u00fe:i \u0019_\u0084IH}R\u001a\u00f211\u0007\u00c6&\u00b3\u000e\u00c4JK\u00d5\u0091D\u00fc\u009dP7_\u00f6#\u00b9>\u00bd";
                            var22_6 = "\u00a7s\u00d6\u00885t'\u0083T\u00ee\u00fd$\u00befa9\u00ea~\u0085q\u0015NdQ\u00a7\t\u0083P\u00cd\u00cf\u0013F\u0093\u0085\u00fd\u00aa\u00aa\u00b45\u008f\u00aa\u00ea\u0002x\u0082\u0080]i\u009a\u00be\u001a$\u00c2p\u00f6\u0094\u00b0\u0096'\u0089\u00a9\u00db\u00ed\u0013\u0010t\u00dbn?\u0080$\u0095\u0000\u0084qKZ9i\u000e!\u0018-\u00b0\\\u00dc\u00f0\u00bf7\u00db_\u00eb\u009bo\u0084\u0014w\u00ea,9\u00a5 4\u00865\u00fb\u0018z\u0088m\u00ae\u00e2G\u00b1\u0019ZE\u00b8o\u001a\"\u00faM\u0088\u00b0\u009f\u0086\u00b4!\u00dd\u00b7@E'&\u000f\u00fdJ\u00b7\u0004\u00d0\f\u00c2e\u0084\u00d7)~\u00d9)[\u00da3).C\u00ea\u0002\u008e$\u00c2\u00dd\u00b2\u00a7@\u00dbj\u00f56*\u00d4\u00ed\u00a0$\u00c9\u00d0\u0000\u00f4\u00f6.\u007fx'\b\u007f,\u00f0\r\u0094!\u00d3\u00c0\u0016|\u0004\u009cX\u00d7lL\u0097\u0081\u00b3\u00f4+z\u00ef\u0081l\u00d8\u00d8\u001e\u00d7\u00f9\u00e4t\u00dfU|\u009e\u00b7\u0011\u00db\u0085\u00c0>\u0014\u00be\u00c3\u00ed\u0096T\u00b7\u00c9\u00c9\u009fx\u00d4\u00d8?o\u00d2\u0095\u0088\u00c8\u00dc\u0082\u00b7\u00d8[\u00ddn0!Q\u00deA(\u001eld\u00f5\u0003\u0091?L\u00af\u00b8\u00b1\u0092~@\u00cb\\\u0013 X\u00cd\u00ea\u00b8fu\u009d\u00d7!\u0010\u00e0\u00b4\u00d4\u00b5h1vk\u00b9\u00ef\u00d8\u0017\u00ff\u0017\u0007\u00dd8+\u00d0\u00de%M\u00a5V\u00f9#\u001fq\u00e4\u001dI\u0096\u00dcW\u008f\u00efw\t\u008c\u00116\u00d4\u00a4\u00aaM\u00a7\u00c7\u0005\u001c\u00e5\u008c\u0082z\u007fCbYv\u0092\u0012\u00f9\u0090\t1\u00e4\u00fdqb(\u00b7?\u009b\u0000\u0010^J\u0006\u00ae\u00bc\u008b\u00b4\u00d2\u0005\u0011\u0083\u00aa\u00df\u00e9n\u00f3\u0010\u00ae\u0093@\u00fe\u0000\u00f1\u00a9\u00aa\u00dc\u0084\u00af\u008ab\u00ad\u001e\u00b0\u0010oYg\u001a\u001f\u0018\u00e6\u008b7\u0016\r\u00fc\u000e\u00c9\u00b8\u00eeH\u0010M\u0011\u00c2\u00bc2\u00a8\u00b5\u00c8\u009a\t\u00b9z\u00b0\u00b2\u00e5\u00b7\u0000\u00d6\u00c8@'Q\u00be\u00b2.\u0000\u009d\u0013\u00c3t\u00a8\u00da\u00b7^\u001b,c*e9\u0083'R\u0010\u0001\u00f5\u0087\u00a5dL\u00a0\u000b\u00d6\tD&x\r\u00e7\u008aG\u001dx\u00fd6+\u00eb\u00a5\u00e1\u0014\u00c5p4q\u008e\u00f7(v#fR\u0007\u00ad`\u00b0\u0004\u00f7\u00bdN\u00eca\u00bb\u00ce\u00bff\u00b6\u00f1\u0091\u008c\u00c2\u00ae\u0002.\u00b0\u00e3\u00e6Z,\u009b\u00c0\u0098\u00a9\\\u0007\u00e6V\u00c3\u00e2\u008c\u00da\u00d7\u00ecQk\u00ca<=\u009aU\u00b2`\u00dace\bd\u00140%\u00e9\u0004^\u0096+\u001b%R\u00e2\u00d3\u00e8G\u00d8\u0088(\u0088\u0083\u0082\u0096\u00d3,b\u00c5\u0082aB\u0002\u0005\u00eaEHm\u00bf_\u00beS\u00f8\u00a8\u000f\u0006\u0091\u00aeX1:\u0010\u001b\u000b\u00c9o\u00e8\u00ee\u0094\u008c\u00ab\u00df%*\u0099\u00d1\u0086)8\u00d1(\u00cdHu\u00d0\u0082\u00ec>S\u0095\u00d5\u00c1\u001f[\u008d,\u008cpM\u00ca\u008d\u001f\u00e3q!\u0087\u00a0y\u00c7\u00ed\u00f1\u001f\u00bbe.\u0014\u00f4\u00a42\u00ba\u00cbE\u00be\u0014\rK1G\u00e9Y\u0089\u00c4\u00b8#\u001d \u00d1Q\u00a5\u00f8\u00c9\u00e1H\u00d6\u00e2X|ci\u00d5:\u008bu\u0092\u00df\u00a1}\u00f0{\u00af\u00c0\u00df\u008d\u00fb\u0016M:Y8;\u00e1\u00df\u0099\u0090K\u008a\u0095\u00be\u00e868M3\u00faE\u00fb]tOq\u00f1\u00bbO\u00b5\u00c1.\u001bM\u00bdY\u00f4\u00cbL\u009b$\u0093\u00b4\u00e9\u00b3\u0001\u0001>\u00ee\u00cc\u00f8\u00fb\b\u00eb7\u0003\u00df\u007f\u00df\u00b8\u0097 \u00be\u00ba\u00c55|N\u00f1\u00abU\u00fc/\b\u0010\u0018\u00bf4\u00c5\u000esZII#\u0092\u00ea\u00c0\u00f9\u00c4\u00b7\u00e8oe\u0010\u00ed\u00c9c\u00db\u00a5'\u00df\u00ff^P\u0083@TcG<(\u00f33s\u00da\u0083\u00de\u00bes<\u00a7\u00b1\u00ac\u00ab\u00d8+\u00c7\u00e4Y\u0083\u00adh\u000fM\u00f5j\u00d5Mk[e/b\u0087\u00cf\u00d5\u001a\u001aZ\u00f0} S>\u00db\u00bd@\u00c8K&c\u00b7\u001e\u00b6\u00af\u00d8\"\u00fd\u00af\u00bb\u008c\u0084\u00acT78\u00c3\u00196\u00ac\u00b9\u0005\u00f3\u008d =\u0080V\u00a6\u00b6\u0093o&T\u0013\u0084\u001f\u00f6ap\u0011\u0010\u00e6\u00c7v\u0004\n\u00d2s6\u00d8t,@\u00f5\u00ae\u001e z\u00bc\u00c9Ab\u0087u=\u00ea\u00ed\u001f\u0083\u0086\u0017\r\u00ee\u00b4\u0013G\u008e\u00c9\u00c0\u00df\u0096?\u00ce\u00fd%\u00b2\u0081\u0006\r\u0018\u0092\u00b4o\nf\u009eX\u00d3Te\u00a7\u00ab_\u001bH\u009e\u00bfB\u00f7\u008e\u00ed\u0094\u00fdt \rf\u00d3Z\u0006<!\u000f?)-#I\u001e\u00adn\u009c\u00f1\u00e3i*zP\u001cf\u00c6\u001e\\\u00b2\u00b5\u00f9\u0016(\u009cUL\u0085j\u0098!\u00e03;0F\u00b9`1\u00ae[%\u00a3t\u0012JC\u00ed\u00a3\u00fc\u00bb&0\u00d0\u0080\u00b8\u00d6\u00ea\u00d4\u00beW\u00c6\u00df$\u0018Z\u00fcn\u00d5\u00d9\u0013M)\u00da?\u0007\u001b`\u00c1(\u00e6\u0011\u00e1\u00ed\u00ce\u0091\u0003\u00afw(S\u0015\u00fa\u0095S\u00bb\u0082\u0017$\u008b}}='\u00e7\u00a9\u00aeOQN\u00c0\u0013\u009e1\u00a8|\u00f1dKq\u0011\u00e9\u0086~\u00de\u00e8\n\u00036\u00c9\u0010f\u0095\u000f\u00dc\u0017C\u008d\u00e3\u00ed\u00e5\u00ca\u001b\u00fb@\u008c\u00daHK\u0016\u000e\u00a0\u00b7X\u00ac\u009d\u001d\u001c\b\u008b\u007f\u00f4\u0091J\u0080S\u0002\u00c8\u00f4w\u00c6\r\u00e2zc\u00de\u00f9\u00f4>b3\u0081\u00a7f\u00b4?\u00b6\u00ec\u00caL\u008d\u00bc\u00046F\u00df\u00e7\u00aa\bv\u00a4\r\u00ea\u009eSc\u00ff\u0018\u00fc\u00bcurL\bSQ\n\u00e6\u00fc\u00a98/\u00058\u00c1\u0010\u00c1\u009bR\u00f0p\u0006\u00eb\u00cb$\u00b0\u00b8\u00a1\u001a|\u00d9\u00d2\u0087r@\u00ae\u00f1\u00bdP\u0086BG\u001d\u0000\u00d2\u0005\u00fa\u0088\u001c\u008ew^C\u00a6\u000bW\u00a0l\u00cf\u0081E\u00ee\u0002KzZ\u00a5 x\u00c3\u0003c\u0010\u000f\u000bc\u00feW\u00de\u00ab8y\u008b.nidQY\u00a1\u00e8\u0092v\u0010^\u00cb\u00df\u00ea\u000f\u00be(\u00c7\u00174\u008aA\u00a7:R\u00a3\u00c7{\u0099\u00c8\u00a3\u00d7}\u00ea\u009a\u0003A\u00de\u00c50\u00b6Z\u00c9\u009azz0\u009c\u00e0\u00d0\u00d2\tc\u00c0\u00d8f\u00e9\u0010\u00faY\u00c7\u00ad\u00b2\u00a9B\u0095\u0004!p\u00c2\u00b3\u0014&5 K\u00bf\u00e1\n\u00de\u0001\u00d9\u00f6G\u00c4\u0082:\u00b0Z\u0012N+\u009d\u00a7\u00beHl\u0016\nn\u00ba\u00b4hq#\"\u0081\u0018C\u00d5G'\u0017\u00a0\u00e1\u0007WI\u00ca\u0001\u00ac=\u00e9s\u00c6\u00a47!\u001f0\u0003\u00ae(A\u00e9\u00c3=\u001c\u00e1\u0015\u00a6V)(:8#*\u00e3\u00ac\u00d3g\u00c1\u00a2)\"EF\u00e3X[ +6F\u009a\u001a\u00f8C\u00ea\u00be\u001c\u001ch%\u0081w\u0096\u00c6\u00b6\u00d9\u00f3\u0094\u00f5\n\u00b1\u00e4\u009c\u00b3\u00be\u009ax\u00b6\u008b\u009aL%\u001f.*m\u00f7\u00bfc\u00d0-\u009cf\u00d8\u00a2\u00b0I\u00e5\u00b4\u00d6\u008f~\u00bf\u0097,\u00e2\u00e8\u0088\u0095\u00bb\u000b\u00be\u00d7\u0006\"\u00e3\u0081\t\u00f4\u00e8\u0094\u0007U\u00b13\u00e4\u00a5\u00feY\u00fb\u00a6\u00d9\u00069\u00ef\u001b\u00b3\u0015\u00af9a\u00e7\u00b0?\u00ff4\u00fe\u00c5x\u0093\u009b\u0011I\r\u00e9S\u00e8?\u00e5! \u00b8\u0003 \u00ec\u00c7.\u00e9z>\u00db\u008a\u00c8@G\u00a6V9\u0095\u0092\u0002y\n,\u0089\u00d0#\u0000j\u0004\u0086?\u00f4\u00bbX) \u00eed\u0004|5\u008b\u00b0\u00f3\u00cf\u00da\u00ab\u00b3\u00ee\u00e0\u00ef\u00a0\u00fc.\u00c5\u009ah\u00f4Vc3\u00d9\u00a4\u0085$*<Y8\u00b8?\u00d87`V\f#t\u00f6w\u00bbC\u00d4\u0015\u00ba\u00d1\u0089\u009b\u00db]d8c\u00d7c\u0088\u00b8\u00b3T\u00b4i\u0011\u00ce\u00a4]BA\u001dP\u0088\u0019\u00d4\u009c\u00d9\u00a0\u00f4\u00d7\u00b23d\u00a9S\u0088^\u00f3`1\u009aH>\u00fdO1\u00c7\u0085\u00ab:[h/\u0017\u00d6\u00ee_\u00a2V]\u00e2\u00ef\u000f\u0015 \u00fe\r@b\u000f{\u00f0\u00f3\u00ab\u00e1\u00dfrp\u0010\u001b$\u00c8\u001a\u0013\u0092\u00b6\u00cd\u0084\u00d8!\u00fb\u00efA\u008dD\u00a6A\u0016\u0003\u0006\u00d6Os\u00b22KL=\u0088\u00a2\u00a3c:\u00e1\u00ab\"T\u009c\u00b5\u009d\u00d4\u00ce\u001f\u00a5g\u00c1\u0099M`\u00e7jQ\u00f5\u0015\u00eb(t\u00a1\u0019/Vk\u00f0\u0087d\u00ad[\u0016\u008b\u0087\u0099cA\u00e3\u0013\u00e5wr\"\u009b1\u00bb\u00dfKE\u00c3H\u00c7\u00ed;\u00bbsb\u0015\u00bdI \u00aah\u00ebA)\u00c2F1\u008e8h\u00a4\u00dbk-\u00c5j\u0095\u00ed\u00cb\u00d3\u00ba\u0098\u00cc].BP\u00a2\u008c\u00fa\u00eb \u00ae\u00b64H\u00c9\u001au\u00fa\u0090\u00e0\u00e5\u00d3\u00d4\u001aZy6\u00f4\u00f5/\u00a7lG\u00c2N1 \u00a1's\u00bbq\u0010\u00a3\u00d5\u0002\u0099\u00e8\u00e6?\u00fe\u0010\u001b\u0082\u00fd$1\u00b9\u00eb \u00d8\u00c2\u00f8\u00a5R\u00b4\u00e6\u00cc\u00b6\u00ab;\u0088\u00a1\u00a6\u00f1\u00a6<\u00aa\u00d1\t\r\u00afA\u0017\u0017c\u00c6\u00a92\u00a72\u00d1\u0010\u0087=\u00a5\u00fe\u00a3\u00df,e\u00a1M\u0080\u001d\u00f3\u000f\u00a1\u0099 :\u00ac\u00fc\u00ba\u00ca\u0010H\u000bc\u00f4\u00b0\u00bf\u001a\u008fb\u001eR)\u00db\u00d2\u00ba\u0010c\u00e6\u00bcJ\r\u0006oc\u009f\u00cc\u0010X\u0015\u00ac\u00e5\u00ce#i\u00e6\u00fb\u00cd\u00a6\u00c1;0e\u00e8 \u0004^\u00ba\u00ed2\u00a2\u00b1\u00e7R;\u0019\u00dd`\u0001\u00b3|c\u0084\u00b6G\u00a5NE\u00f5-'A7K2\u0094\u00b2\u0010\u00f7DQ]\u0013\u00ba*\u0013QES\u00b8qk?% 2P\u00e7\u00b9\u0011\u00ee\u00b0\u00ec\u00e8\u0001g\u00e9zc\u00913\u009e?|0\u00c9\u00ef>>\u0001\u00a3\u001d.\u00be\u00aaV\u009a \u00ef>f\u00f1C\u00bfn\u00a9\u0094\u00b2J\u00e9\"`\u001e\u009e\u009c\u008b\u0016%\u0005\u00cb\u0098:\u00cfcR\u001d\u008b\u00a7TN \u009f\u007f\u0098\u001f.\u0095\u0001\u0083\u00b2a\u00cbS\u0000\u0019\u00d5\u00e5\u00c5N\u00da\u00e0\u0019\u00a1\u0098\u0090\u008e?i\u0081\u009b\"\u00fa\u0093 \u00d7\u00be\u0013`y\u00ffwW\u00a1\u00a3\u00c2a\u000b^\u0007\u00bb:\u00d0\u008a\u00c6\u00eb\u00c4\u00d6\r\u00d2\u001d\u008b\u00eb\u00b7\u00ca\u00e6\u00d3\u0010\u00c5\u00e1\u0003\u00a4a&\u00e9\u0082`\u00f3H\u00e7\u0094w\u00bf@ |\t\n4\u001f$j\u00ba\u008f\u00e5\u00eei>\u00d3QJ\u0086~\u00ffvu\u00afuU\u00a7\u00a8:\u00fe\u00d5@/\u00d00\u00da\u001f\u008b\r\u009b\u0093\u00e1\u0010\u008fr\u00d0\n\u009a`\u0005\u0095\u00a6\u00d0\f\u0004~\u00b7\u00bci2\u00b1\u008f\u0018\u00b0Q\u00db\u00fd?\u00bd\u00f2m\u0087\u009b\u00d4*\u001aU\u0086N\u00b5}\u0098\u008a\u0010\u001dA\u00c5\u000bz\u0013$]\u0007\u00ca\u00bad\u0087G\u00dek@\u00f3\u00bd\u0099\u0006Ye\u00a7\u00be\u000b\n93\u00ed>\u001b\u0095\u00ae\u0012+G\n\u001011\u00c3/\u00bfc\u00d5\u00ea\u00c74q\u00a0&\u00d4\u00fa\u00b1\u0000\u00f3\f\u0010\u00af\u00db\u00aa.\u0093\u00e8Mj\u0080*+V\u00d5N\u00b8\u00edJ#\u00b8\u001e\u00abp \u00d1mx8O\u00e0\u00e9H\u00df\r\u0099\u00c3B>b8d\u00b4\u001d\u00f0\u000bB\u0003z\u00d4\u00ec\u00d0\u0081\u00f9q?4 \u00d0\u00e46\u009d\u009a\u00bd|\u0087\u00ee\u0082\u00a7]a\u00f2t\u00e3$qVr\u00fazK)\u00d0\u0004x\u0083\u001c\"\u00cd5 z\u00dd\u0006\u00a4\u00da|O\u00f0\u0015\u00df\u00f1\u0004\u00048\u00ae\u00c5\u00d9\u00efG\u0095\u0088\u00eb\u0089\u0011\u0006\u00a7\u00eej\u00ec\u008e?\u00d3\u00180Q\u0097\u00a3\u00fcw\u009dq4\u00dfsB\u00ab\u00a8\u00fbe\u00c5\u00cf\u00a8\u001fQ-0\u00e5\u0018\u00f9]<8\u00c6\u00a6C\u001bL\u00d7(\u00d8\u00c8r`\u00e0 \u00e7A\u0081\u00c3\u0014\u00e3\u00a6\u0010\u0093\u00a4\u0080\u00c850R5w\u00dbL\u00f5\\\u00d6\u008a\u0087@\u0088\u00f2\u009b\u00b0\u0004\u0003\u00d5\u00a9D\u008d\u008a\u0081\u00b4\u00dd\u00e1M\u00ee\u00e7\u00d9\u00b3\u00b4:\u00e5\u00c4\u00f2\u0090\u00b8\r\u0000,\u00f4\u00dc=\u00ef\u00a1\u00d1\u00f0y\u00b6\u00deQ\u00e1Z\u00db;\u00d20Jh\u00b4\t\u00a4\u00ad\u0001\n-\u001d\u0012\u001e\u00c6!\u00d3\u00c5\u0084\u0018+\u00e1ZuJ\u00d8\u0090\u00bf+\u0095\u00a6\u001a\u00aa\u0090\u00b5\u00be3\u00a9.\u00f7M\u00bax\u00d60ST*d\u00bcw\u00f8>\u0001\u00fc\u00c9\u00cfC\u00e0\u0005\u0018\u00dfa_;\u00bc\u001c\u00fc\r(\u0080O\u00b7b\u00d2\u00ce\u00f6\u00cc\u00e0=\u009d\u00c0#GR\u0002+\u00a48\u00c0\u00e4\u00b4!\u0018,i<\u00e0\u0098\u0084\u00ca\u009d^\u0004\u001azSS\u00c0~\u00cfK\u00a0\u00f8-^\u00a2\u0086 \u0084AW B\u00f4P\u0098'0\u00dd\u0010\u00ca\u00e7\u00c9Q\u0013\u0001\u0099\u00fb\u00ee\u0086\u00f2C\u00d8r>\u009d\u00b35\u00e4\u00c2H\u00a4\u00b3'\u00bbA\u00bdj\u00a4h\u009fq\u0014\u00eah\u00c93\n#\u00ef)^\u00ae\u009a1\u00d8P%T\u00e2)B\u007f\u0010~\u00ac@\u001fCb\u00fb\u000b\t\u00e6\u00fct5GO\u000f\u0092\\\u009c\u00a7\u0007c\u0092\u00ec\u00f7\u00ec\u00a8\u00ab\u001e^MT\u00f0\u0015]+\u009f/\u00a6H\u00ac\u00ae\u00d3\u00b0*\u00c5k0:\u000f\u00f1\u00fd\u00b0L0\u00c12bN|\u00bd\u00b9\u000fH\u00bb\u00dc\u00c3-e\u0017\u0097\u00c9YU\u0081\u00fe(\u00beQd%\u0007\u00a9MqGw\u00bb\u0094At\u00a1\u00ce<\u00c2x\u0097%\u00e5\u00e8\u001d5\u00b4\u00a2tx\u0015\u0099\u00d5\u00a3B:\u0010\u0080_\u00c5\u0087\u00e01\u00c1\u00edU\u008e\u009e\u009a\u00acQ\u0099\u0007\u0018\u008d\u00c7\u00cd\f\u00c5g1\u00a2\u00ae\t\u00db\u0001\u00a0>\u0018\u0012\u00d1\u00e8\b\u008e?\u00ff\u00e1JX\bv\u00e3j\t\u00e9\u00fc-\u00das%\u00bc\u0097\u0010\b\u00d1K\u00bdg\u0097\u00b7\u00e7h\u001f\u0081\u00aa\u00c5\u0080#\u00e4(\u00ec\u00ad\u001a\r\u008a\u0002\u00bc(\u00c7M\u0007\u00b4\u0082?\u0097\u00b5\u00de\u0006d\u00a3\u00896\u0018\u00a6\u00d0J5\u00b7\u001a\u0006xp@\u00c5d\u00b3`\u00dfo\u0099\u00d8Z\u0081\u00bb=\u00db\u00e7\u00ec\u001c\u000fO0\u00b8\u00cd\u00c6\u00bd\u009f(\u00e4];k\u009f+\u00c5\u0092\u00edI\u009f\u00ceF}\u00a2a\u001ae\u001f\u0019\u00a9\u00c0\u0094\\\u00a0\u0010\u0000\u00c8\u00bb[\u00ca\u009f\u0085\u0083*\u00e94\u00ac\u009a\u00dbP$1\u001b\u00ff6DSO,[\u00f3~\u00131\u00f5\u0003\u0091\u00b8$\u00831\u0094\\\u009c\u00ed\u00c7=q_\u00efa[\u00d8 \u000fM\u00ac\u00b7\u000f\u0013XC\u001d\u00b6\u0083b\u007f\u00be\u00ac\u00b0\u00b2\u00f5 \u00c5WS\u009b\u008eJ\u00d1^\u0093o\u0093\u00e7\u00e4>\u00be&r\u00e5\u00a8lyg\u00b6\u0088\u00bc\u001e\u00e4\u0018\u00a5\u00fc[2u\u00a0\u0019oZ\u00c6:\u00be\u00bf8K\u00b5\u00a1R{\u00d8\u00c6\"\u0015\u009b\u0010\u00fe\u008d\u00f9m\u0006H\u00e7k\u00ed\u00be5\u0099'\u00b1\"\u00a0 :T\u0088\u00e2\u0093\u00c6\u00e7x\u00c8\u00fb\u008d?\u00b6\u0002l\n+\u008d\u00beH\u00b8y\t\u00ca5\u00b0\u0097D36\u00a2\u0085`\u00feJ\u00b3\u0013\u00ae3P(=\u0005G\u0081f6'}\u00c3E;\u00ca\u00e6\u00d1\u001c\u0010P\u0015\u00bdT''\u00cesu\u00f4\u000b2\n@\u000b\u00b7\u00b1^\u00b2_\u00fd\u00d8\u00dc\u00df\u00e7\u00c3C\u0089\u001f\u0083\u00de\u00d2\u00e246\u0094\\\u00c8\u00b7\u008d-c\u00ba1)\u0013d\u00fb{ I\"\u00dd\u00de\u0086\u00e8\u00bb\u0011\u0080\u0087\u00bf{4\u00e4@\u00d7Tp\u00db*1q\u0018\u00a3+o)F\u0014B\u0080\u001b\u008f\u0015\u00b8u\u00d8\u0003V\u0015_\u0003\u00ed\u00f6\u00dd8\u00a6\u0010 )\u008cD^\u00ebX\u00949X\u0090\u00a5\u00bf\u00acq@@\tf\u0000\u00a6\u0080\n2]\u00fbI\u00b8o,\u00e4>K\u00e7\u00e6V\u0015\u0002\u0091\"\u0003\u008c\u001c\u008f\u00e0\u00ced\u00b3\u00b5p1Ud\u00aa\u00ae\u008c\u00cb\tE\u00e1\f%1a\u009cn\u00dcL\u001f\u00be:\u001dD\u00d0|1\u00c8\u0018\u00e8\u000f\u00dd\u0010\u00fb\u0086E\u0000\u00fd\u00ac\u00f9.\u009f\u00a0\u0099\u0096\u00c5\u00b7'\b0\u0015Q\u00a2\u0013\u009f\u00ba\u00b4\u0087}\t\u0012&|I/q=\u00e4\u00984\u00df\u00b7S*\u0016\u00039\u00d9\u00a8\u00e4v%\u0081\u00a4Z,\u00b3\u00f0\u0016N@\u0099Z\u00ac\u00db\u00cdbf`>V}\u00e4\u00be\u009e\u00a4\u0011q\u0098#%0\u00b5\u001e\u00c8\u00f5n\u00fa\u00d5A\u00dd&R\u00cfX\u008d\u00fd\u00ff\u009a\u00be\u00f6(y\"#\u00b3\u00e9\u00c7\u00c7z\u00ff/\u00a3\u00d4\u008eg\u00ec\u00d2)\u00037m\u0010\u00c8-\u00c5Xv\u00c7F\u0090S\u00e1\u008c\u0097\u0017\u0001\u00f1Y6\u001e\u001e\u0089@e@?\u00e2\u00bd\u00ae\u0015\u00a8K\u0001\u00a6\"\u00dc\u0016\u00a5.\u00b0\u00d9h\u00f9\u00b0\u0010fdD/\u00f3\u00b2\u00cf@G$dq\u0015Y\u0091?\u0018\u00e4,\u0088d1\u0087\u00ec/\u00c0nQ=\u00c0j\u009d\u00b1Y\u00a2\u00a6\u001f\u0099D\u00bd\u007fx\u00ae\u00b6\u00f2\u00e1\u00a6\u00e7\u00f3\u00d5\u00fe\u0006\u00b4\u00cd\u00e0]\u00a6:\u00faK\u00f5R\u00ab\r~\u0081\u00e7\u00f8\u001e\b\u008b\u0095\u0087\u0097\u00fb)\u00d3a\u00b3\u00cc\b\u00b8\u009aP\u00e3\u00c16\u00b1\u00a8\u00a68q\u0007\u0018T*\u00ee\u00c5<\u00c9)3\u00f1\u0001\u00b5'(\u00a4\u00de\u00f4\u00cf\u0015>Of\u0095\u00fc\u00d6\u0006!-\u00ab\u001bI\u00ec\u00de\u00af)\u0012\u00a6\u00c7z\u008a|\u00e150\u00f5\u0096\u00e3\u00a0\u009d\u00c8T\u00ca\u001e\u008e\u00ea2\u00f1\u0090\u0097\u0011\u00bfH\fj\u00cc\u0003 \u00b3L \u00ea\u0094 )~\u00bb\u008b\u00e5\u00b3[&i*k6ZX\u00f8\u00cd\u000e\u00d9\u00cdnB0\u00d35\u00e8\u00db\u00ffTe\u0010\u00a0\u0081{\u00d3s\u00c3\u0094\u00bdT_]yly\u00eaR \u00cd|\u00e9j\u00a9u\u0090\u00d8\u000f\u00e9g\u009d\u00b2\u00c9\u00a8\u00da\u00c6\u0000\u00b6\u00c6m\u00c0Z\u0017\u0086\u00ee\u001b\u00a7N9G\u00b7(')\u0017\u00eb\u009aP\u00deL-\u0096l\u00d2\u00ce\u00cd\u0012\u00e1]\u0084\\\u009a@I\u00f3\u0015.\u00f2\u00eaP\u00a6X\u00abx\u00d2\u00e2\u00cd0ik7\u00bchV\u00f8F[\u00f9\u00b1\u00fa\u00e2VT\u00c25\u00a3\u0004*>\u00f5RGY\u00fc\r\u0092\u00d8Y\u00cc\u0089Q\u00d4\u0093\u000eH|\u00f5r\u0004\u00b2\u0080i!Bc\u00f45}\u00ab\u00d0\u0002W\u009c\u000b\u00ef\u00df\u00d4k\u00e8\u00c5\u00cd\u0007\u00904X\u00d3\u00afK\u0010\u00eaM\u0018\u0089\u001dH\u00ff\u00e0\u00e5x\u008f\u00e7\u009fx[\u0014\u00af\u00cc^\u00eb\u00f2\u0096\u008cvA\u00f3\u00e2\u009d\u00ae\u00e5\u00c0~b\u0099H]\u001b\u0012 /i\u00b45V$\u001c\u00b6\u0014\u00aa\u0003H\u0087\u00bb\u00fc\u0087\u00cd\u001a g\u001dI\u00beh\u00a4Qr?\u00b6\u00e0\u00bf\u00e1(\u00c6\u00e8\u00c5g\u0084\f-R2\u0001\u00ffq\u00b7\u00b4\u00e9\u0018\u0012N\u00a9~<\u00c0]\u00ccd\u00b2\u00a6=\u00e0\u001e\u00c1\u0001.\u00afb\u0018\u0019\u00b8\u00dc\u00a8\u0018\u00c7<zB@\u008f|O@F\u0007\u0010\u00b6\u001e\u0010\u00ba\u008c\u00fb0_\u00ba\u0090v|\u0010\u00b6W\u00a0[\u0001b\u00b1\u00a6\u00a1\u0014\u00fe\u00a5>\u00d4\u00e4\u00a4 6\u00fab\u00a3st\u00f2C\u0015\u00ca\u00cd\u00dd\u00ec\b\u00bd%\u0007\u0005\u00bf\u00a0\u00bfT\u00cb\u00b0]\u00ce\u0097\u00c4\u0018\u00d7Q\u001f\u0018\u00bb\u00e2.@\u00cb\u0081Ck\n\u0007\u0098\u0089k\u00c3:b\u009d\u00e0\u00beA0\u00deR\u00b8\u0018\u00edrG\u0088\u0087\u0019\u008e\u00c1\u00f2u\b\u0083Z\u00fbF+\u00e1\u00a9x\u0002wEMx \u0005\u009e\u00c3[\u00ce\u00cf\u00fe\u008d\u0011;>A\u0018s\u00b6$I\u00b7\u00e1\u0003\u00ce\u00a6\u00bfu\u00ae \u00be\u0094:\u00f5\u00fe\u00a1h\u00eeM\u00dd\f\u0012oJD\u00c4\u00e6\u00f5\u00bb\u00d1Q\u00c7\u0091\u00e8\u00fb4\u00faS\u0091\u0017\u00e6(\u0018\u00fb\u00fbL\u0001u\\\u00ba\u00ccv\u00b6\u0000\u001e\u00e4\u00ad\u000b\u001c`\u008e\u009c\u00c2\u009bbX\u00e9\u00ff\u0006]\u00e0An\u0014\u009a\u0099\u00ddw\u00b2\u0005\u009e'\u00c0\u0098\u00ff*\u00bej\u00cdx^t^uGV\u008c\u0086\u0017\u00cf\u00cfq\u00abtn\u00ab\u00b1\u0010=m\u00a5k\u00bfk\u00ea\u00c5\u008e\u00a8\u0000m:\u0018\u00adw\u001d\r\u00fb\u001f\u0004\u00cd\u0005b#\u0092\u00b7\u00d3\u00a05\u00e9\u0001sM\u00d5\u0007r\u008bP\u0099C\u0097xo\u00a1\u00f8BO\u00d3\u00e1\n\u00ae\u00c2\u00f7\u00c0\u00aa\u00f9c&\u00a5X\u00c2\u00ef8L\u009f\u00d5\u00f1Z\u00b8\u0001\u0095\u00d4\u00a9\u009bZ\u00a1\u00b4\u00e8V\u0083?\u00cf\u0094\u0097\u00a5\u00f73\"(o\u00e1\u008byj\b\u00eb\u0089#\u0015\u00fe\u0096\u0003\u009e\u00ad\u0000n\u00f1\t\u00be\u00f3\u00c6m\u00ec\u009a\u00ado\u0095\u00c7\u0010\u00d1Ye?\u00c3\u0019\u0006W\u00d7\u0004/\u00f3t\u0084\u0016\u001b\u0010\u0081!\u00a7\u0090=7y\u00ed\u001a\u00ac\u00068e{\u00aft\u0010\u001d\u00ed\u00bc\u00f9\u00b4,\u008b\u00d7\u00f5\u0099\u00cb?]\u00ed\u00b6I(\u00d4nu\u00ed^\u0016\u0081\u00c8\u00fc2.\u00ea\u001f9\u00a9 M\u00c0\u00fa\u00d6\u00eeS*\u009f<\u00a8\u00bc\u00e9e\u00db\u00a5\u0080\u008b\u0089\u00df\u009a\u000e\u00e7\u00bdI\u0010,\u0088\u00e9H\u00ed\u001c\u00d4\t\u00cf\u0019r\u009eq\u00d8\u00d2\u00ad \u0089\u00da\"\u00ed\u00db\u00fdL\u00bb\u00bf\u00b8Qw\u00f1R\u00c7\u00f2\u00a9\u0089\u00ed{\u0082\u0098\u00f4M\u00bf@s\u008d\u008c\u00f3s\u008eXvO\u00b7\u000e\u00d6#\u00ba\u00c3\u00c9\u00ab\u00b3\u000b\u00e92\u0085[H.\u00a2w\u00e3\u00b5A\u0016\"\u00bf\u0095\u0014\u0091e\u00f7#\u00cc\u00f6\u0002Ag\u00c4_\u009eM\u00e4\u001c\u0007\u00ba\u0001\u00bd0\u0000\u00fe\u00bb\u0098\"j6\u00ec\u00d4\u00ec\u00c7\u00c0\u00d3\u00b7T\u00dd2\u0091\tQ-p\u0001\u0080\u001fc\u000b\u00dc\u00e8:\u00b6\u0086^\u008a\u0092kC,\u00ce\u001e\u0010\u0088\u00f6{\u0015&w\u0000\u00f6\u00e4\"+\u007fH\u00fe=\u0084\u0010\u00d3k\u00f3\n\u0011\u00a6\u00d0\u00adD\u00e4 A\t3\u001a\u0013(\u00f8\u0016*^$\u00eb\u00a7\u0011\u00f2\u00de\u00a65w\u0015\u009d\u009e\u008c\u00a5H\u008b\u0097G\f\u00b4\u001b\u00b0\u00fc\u00a0LC%\u000b\u00fc\u00a7\u00dc6:\u00b4\u001a\u00f28\u00d7\u008d=`\u00bap\u0088\"\u009cR\u008c\u00e7\u00a2\u0014,_\u001f\u00cfC\u009d\u00f4\u00e4\u0082\u001e\u00f3\u00034\u00e6\u00c2'@\u0084\u00c5\u0095HuF\u00d5\u00c2t\u00ef\u00afw\f\u0092\u0005e\u007f\u00ef\u0002\u00bd\u00d4\u00b8\u009d4) [\u00fd\u009ck\u001b\u0080\u00ba\u0006\u00b7\u0095mCVI\u0081A\u001fn\u00ff\u00ab\u007f\u00e6\u0096Y\u001b>\u00c4\u0084|4\u0085\u00bb8\u00d2\u00ce<\u00e1UA'\u0094J\u00a9\u009d\u00a3\u00f3=9\u00c8V'\u00ef\u0093G\u00e8\u000b\u00d9\t\u00d15)\u00d9#\u00a2\u00b8\u000eG\"\u001d\u00e9\u00d4\u00cei\u00d7\u00f1\u00camv\u00d0\u0002\u00f1\u007fYT\u0018\u00de4\u00ed\u00efxZm\u00a4\u00e9\u0006\u00a8\u0016\u00f1\f\u0088\\\u0080d\u00c3\u00ff\u00ae\"\u00a7y\u00f3v\u00c5<:JA\u0001\"\u00a0s(\u0096\u00f7\u00b5\u0080\u00e3\u0088\u0082:4\u00ea^\u00be\u00bf+\na\u00ddka,\u00c6\u009b\u00fc\u00c0/sM6p\u0013\u0088\u0093Qm\u00a6MQ<jT\u0089\u00ad\u0092b\u00ac\u00fa\u0088\u0081y\u00a6g\u0017\ns35\u0082t\u00ac\u00ac\bN%\u00fa\u008d\u001e\b\u0091\u0085\u0012\fl\u009aO\u00a3\u00d3\u0092\u0097\u00e9\u0083\u00ff^\u00bcM\u0085}6\u00ae~ 47\u00f9\u0088[C?E\u00ce0\u00bd\u00ab\u001c\u00c5\u00fb\u00b8\u00a7=\u0088\u0099BC\u00bc\u008b\u00d8\b`Q\u000b\u00d0\u00f8\u00ca0`kL\u00da\u001d\u00a4\u0098\u00c0\u00d6\u0000q\u00b0\u0000b6\u00b4\u00ec%\u009b\u001dL5\u000bh\u00c5p\u00c1c'\u00f1\u00e5\u00a6E\u00a1\u0002\u00a3\u00bfi\u00f3\u0087q\u00f7\u0000\u00d2;(\u00c16 #\u00f67\u00f6\u009a^\u0082\u00b2f/&\u00a1\u00d8\u00d0\u0084hx\u0090\u0013K\u0001\u001eC\u00ebI\u0019\u001e\u000fk\u00e9\u00db\u00c6 \u00c9\u00a0\u00a2\u0081n4\u00beB\u0019\u000bD>\u00be\u0084\u008e\u00f8\u001c\u008ed\u00b9~1\u0016[pE\u0098\u00aa\u00f58\u009c\u00ba@M,~\u0085\u00c2\r+)U\f\u00bd\u0015{\u00d0t/g\u008d\u00d1\u00abg\u00f0\u009b;g\u00d1E\u00d3G\u0004\u008e\u00d9e\u00fc\u000fv.6\u0089\u00e1\u00d5\u00f2\u00c2\u0003\u0012\u001cv\u00e6\u009dD\u00cc|\t\u000f\u008c\u00c1\u0017\u0097/\u00d1D\u0084s\u00e30\t\u0087\u00ad\u0001c\u008f\u00a8U+#\u0092\n\u00d6}\u009e#m\u0099\u0005\u00e4\u00a7\f\u0014d\u00aaP\u00e7\u0002)\u00a9\u00f4g\u00b8\u0017\b\u009f\u00e6jz\u008c\u0011\u00f7\u00a5\u00d7>E\u00a5\u00d3(\u00e6\u00c5+\u0018h\u0011gb\u0002\u009bZ\u0015_\u00e1\u0019\u008d\u00ca\u00bd\u00d7\u000f\u00bb\u00d7~;\u00c8x\u00f36\u0084\u00fe\u00bf\u00ec\u00c9\u00bbST\u00ad$\u008a3\u0010\u00ceY]\u001f.\u00c0\u00f9\u00e2\u00df>\u0000a\u00a3\u00f2}\"@\u001e\u009cw\u00fb\u001eJ\u00cb\u00cb\u0091\u00a8\u00e5P\u00ab.\u00f7\u00ae\u00e7\u00a7\u0011\u00ba\u0090\u00e8\u0015]7\\\u00c4O1\u001dC\u00e2\u0089\"\u00d2\u0019\u00e7\\q\u00da{y\u00d3j)\u00c0\u00b5\u00db\u00d4\u00a8g\u00f6\u00c6\u0097|\u00fc\u0091\u00f8\u00fe\u00f3p\u00fe:i \u0019_\u0084IH}R\u001a\u00f211\u0007\u00c6&\u00b3\u000e\u00c4JK\u00d5\u0091D\u00fc\u009dP7_\u00f6#\u00b9>\u00bd".length();
                            var19_7 = 64;
                            var18_8 = -1;
lbl24:
                            // 2 sources

                            while (true) {
                                v3 = ++var18_8;
                                v4 = var20_5.substring(v3, v3 + var19_7);
                                v5 = -1;
                                break block20;
                                break;
                            }
lbl29:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = ElytraFly.calcString_365(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "\u00ab\u001e\u00f5\u008f\u0087\u00ee\u0086?s\u00cb\u00ac\u00a1\u00a1\u0004@\u0014E\u00d5\u00bb\u00f3Vn\u00bcC\u00109a~\u00fa\u00bb\u0019L\u0012\u001b\u00ba\u00dbC\u008aL\u008e\u00ec";
                                var22_6 = "\u00ab\u001e\u00f5\u008f\u0087\u00ee\u0086?s\u00cb\u00ac\u00a1\u00a1\u0004@\u0014E\u00d5\u00bb\u00f3Vn\u00bcC\u00109a~\u00fa\u00bb\u0019L\u0012\u001b\u00ba\u00dbC\u008aL\u008e\u00ec".length();
                                var19_7 = 24;
                                var18_8 = -1;
lbl38:
                                // 2 sources

                                while (true) {
                                    v6 = ++var18_8;
                                    v4 = var20_5.substring(v6, v6 + var19_7);
                                    v5 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl43:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = ElytraFly.calcString_365(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_9 = var16_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                    ElytraFly.listOfString = var23_3;
                    ElytraFly.listOfString_1 = new String[134];
                    ElytraFly.map_1 = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var25 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        v9 = v9;
                        v9[var6_11] = (byte)(var25 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[33];
                    var8_13 = 0;
                    var9_14 = "x\u00df\u00c2W\u0087\u0089\u008f(X\u00ecl9J\t{\u00f6P\u0092~\u00e9\u00d5\u00eb\u00c9_\u0080X\u009aR\u0096\u00a2\u008c\u0011lT\u001b'p0z\u00fe1\u00c4\u00a7b-\u001a\fZ\u00021\u00aeV\u00d9\u0001\u00dd\u008f\u0085@\u00b4\u00b2/-\u00fbH\u00a6\u009ftL\f\u0089\u00daO]+\u0081\u0017T\u00cd\u00bd\u00a4\u00a0\u00e2*a\u00c7.1/\u0094\u00e0\u00c7\u00b5%\u0019\u0092\u0084\u00e3\u00d4\u0092{`\u00bdV\u0011\u00ba5\u00d2Ho\u00e05\u001f\u00c1t\u00c8\u00f5X\u007f\u001a\u008bE'\u0096\u00af\u00be\u00c4\u00e5P\u00cc\r\u001b\u0010m\u0099\u00cfT\u0013f4\u009a\u0019\u00024\u00c5\u007fe\u0019\u0019\u00e0Y\u00e8\u009b\u0004b<\u0005\"\u00d0'\u00fe\u00ac\u0092p\u000b\u00e8c.5\u00ecV\u00b9a<r\u0016\u00edG\u0019\u00db\u00da\u00a1\u0003\u0015-#*yN,{:a\u00f8\u00c1\u00e7\u00a6\u0004\b\u00fd\u00be\\\u00e4\u0002\u00c7K\u00db\u00b6\u00f5\u00f6\u0096\u00a7<\u0091\u008a<\u00fa\u00e6I\u0019 \u00ea$\u007fM\u00c8\u0015\u00b6jH\u00df\u0095@\u000bw\u00c7\u00d2\u00a7v\u001d\u00ec`\u0017\u00b2\u00e7\u0016\u008a\u0018\u0087";
                    var10_15 = "x\u00df\u00c2W\u0087\u0089\u008f(X\u00ecl9J\t{\u00f6P\u0092~\u00e9\u00d5\u00eb\u00c9_\u0080X\u009aR\u0096\u00a2\u008c\u0011lT\u001b'p0z\u00fe1\u00c4\u00a7b-\u001a\fZ\u00021\u00aeV\u00d9\u0001\u00dd\u008f\u0085@\u00b4\u00b2/-\u00fbH\u00a6\u009ftL\f\u0089\u00daO]+\u0081\u0017T\u00cd\u00bd\u00a4\u00a0\u00e2*a\u00c7.1/\u0094\u00e0\u00c7\u00b5%\u0019\u0092\u0084\u00e3\u00d4\u0092{`\u00bdV\u0011\u00ba5\u00d2Ho\u00e05\u001f\u00c1t\u00c8\u00f5X\u007f\u001a\u008bE'\u0096\u00af\u00be\u00c4\u00e5P\u00cc\r\u001b\u0010m\u0099\u00cfT\u0013f4\u009a\u0019\u00024\u00c5\u007fe\u0019\u0019\u00e0Y\u00e8\u009b\u0004b<\u0005\"\u00d0'\u00fe\u00ac\u0092p\u000b\u00e8c.5\u00ecV\u00b9a<r\u0016\u00edG\u0019\u00db\u00da\u00a1\u0003\u0015-#*yN,{:a\u00f8\u00c1\u00e7\u00a6\u0004\b\u00fd\u00be\\\u00e4\u0002\u00c7K\u00db\u00b6\u00f5\u00f6\u0096\u00a7<\u0091\u008a<\u00fa\u00e6I\u0019 \u00ea$\u007fM\u00c8\u0015\u00b6jH\u00df\u0095@\u000bw\u00c7\u00d2\u00a7v\u001d\u00ec`\u0017\u00b2\u00e7\u0016\u008a\u0018\u0087".length();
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
lbl82:
                    // 1 sources

                    while (true) {
                        v10[v11] = v14;
                        if (var7_16 < var10_15) ** continue;
                        var9_14 = "\u00cd8\u00f8\u00f4\u0014\u00ce\u00b8\r#\u00dcA\u00f1\u00dcT6\u009c";
                        var10_15 = "\u00cd8\u00f8\u00f4\u0014\u00ce\u00b8\r#\u00dcA\u00f1\u00dcT6\u009c".length();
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
lbl95:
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
lbl108:
                    // 1 sources

                    ** continue;
                }
            }
            ElytraFly.listOfLong = var11_12;
            ElytraFly.listOfInteger = new Integer[33];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v15 = SecretKeyFactory.getInstance("DES");
            v16 = new byte[8];
            v17 = v16;
            v16[0] = (byte)(var25 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v17 = v17;
                v17[var1_21] = (byte)(var25 << var1_21 * 8 >>> 56);
            }
            break block24;
lbl122:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
        var2_22 = 8193813667143575930L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        ElytraFly.longValue_1 = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[2] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        ElytraFly.listOfString[8] = "\u00ca\u00d5(]\u00cf,9\u00d5";
        ElytraFly.listOfString[22] = "\u00c9\u008av\u00d9M\u00dal\u00cc(\u00ee\u00e4A2\u00d1Fr";
        ElytraFly.listOfString[24] = "\u0083\u0096\\\u00f9\u00cd\u00bd\u00bfX$\u00aa\u00d1\u00da\u00a4 \u00af\u00bc";
        ElytraFly.listOfString[28] = "8\u00b7\u00cb\u0089;~C\u0082";
        ElytraFly.listOfString[33] = "\u00ee\u00de\r\u00c3\u00cc\u00a1\u00c9\u00db";
        ElytraFly.listOfString[45] = "DB\u00bdM\u00fe\u00a3UM";
        ElytraFly.listOfString[53] = "1\u00e8\u00de-\u00a5\u00ba\u00f2\u00bd\u00a4\u0095\u00bb\u008a\u00c3|'I";
        ElytraFly.listOfString[55] = "8\u00b4\u00ab\u00bbSl`{\u00d68\nw\u00ce\u0088\u00fd\u00c6";
        ElytraFly.listOfString[56] = "N\u008b\u0086\u00a7\u00d5)\u00db\u00f6";
        ElytraFly.listOfString[57] = "\u00bdy\u00bdy\u00bbd\u00b3\u0084\u00ce\u00a8\u00e9}\u00a2\u00c3'\u00c5";
        ElytraFly.listOfString[66] = "\u00ea\u00e8\u00cd\\+\u00db\"\u0081";
        ElytraFly.listOfString[71] = "\u008f&\u0096\u00b9X_R\u00a3S\u00e2\u00d06\u00d2t\u00c14";
        ElytraFly.listOfString[74] = "\u00ae\u00cd-ym\u00beI,";
        ElytraFly.listOfString[79] = "\u00a6ej\u00b5\u00e0\u0096\\\u00c2L^\u0087S\u00f1QCv";
        ElytraFly.listOfString[80] = "\u0081\u00c2*\u00b4\u00b3]Rf";
        ElytraFly.listOfString[81] = "\u009d\u00e9\u00cb\u0091\u00a9\u00e65\u00ec\u00c4U>P\u00fc\u00e6\u00e92";
        ElytraFly.listOfString[84] = "\u00fcS\u00b7N\u00edA\u00a3\u00c0";
        ElytraFly.listOfString[86] = "&\u00dd\u0087^'\u00d3\u00fa1";
        ElytraFly.listOfString[93] = "\u0082v?Z\u00ab\u00ad\u00a0n";
        ElytraFly.listOfString[100] = "\u00ddAt\"E\u00ce\u00974";
        ElytraFly.listOfString[112] = "\u0097(\u00e8\u00f2{M\u00fcs";
        ElytraFly.listOfString[119] = "Gw>\u0087\u00dfM\u0090\u00ed\u00bf;\u009e'\u00e5<\u00f3\r";
        ElytraFly.listOfString[125] = "\u00f7\u00b8x\u00b1I\u00f5\u00b3\u00af\u008b_\u008d\u00bc\u00e7b7c";
        ElytraFly.listOfString[129] = "[\u0080b\u0098\u0088#4\u00fc";
        ElytraFly.listOfString_2[11] = "java/lang/Void";
        ElytraFly.listOfString_2[12] = "java/lang/Boolean";
        ElytraFly.listOfString_2[14] = "java/lang/Integer";
        ElytraFly.listOfString_2[18] = "java/lang/Double";
        ElytraFly.listOfString_2[26] = "java/lang/Float";
        ElytraFly.listOfString_2[31] = "java/lang/Long";
    }

    private static MatchException calcMatchException_6(MatchException matchException) {
        return matchException;
    }

    private static String calcString_365(byte[] byArray) {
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

    private static String calcString_366(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1DAC;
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
            ElytraFly.listOfString_1[n2] = ElytraFly.calcString_365(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_561(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ElytraFly.calcString_366(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_624(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_560(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x43CA;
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
            ElytraFly.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_561(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ElytraFly.calcInt_560(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_625(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_562(long l, long l2) {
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
            case 0 -> 45;
            case 1 -> 55;
            case 2 -> 19;
            case 3 -> 53;
            case 4 -> 6;
            case 5 -> 40;
            case 6 -> 41;
            case 7 -> 14;
            case 8 -> 21;
            case 9 -> 15;
            case 10 -> 38;
            case 11 -> 37;
            case 12 -> 8;
            case 13 -> 24;
            case 14 -> 51;
            case 15 -> 28;
            case 16 -> 2;
            case 17 -> 58;
            case 18 -> 49;
            case 19 -> 39;
            case 20 -> 30;
            case 21 -> 44;
            case 22 -> 54;
            case 23 -> 18;
            case 24 -> 9;
            case 25 -> 12;
            case 26 -> 4;
            case 27 -> 26;
            case 28 -> 17;
            case 29 -> 16;
            case 30 -> 52;
            case 31 -> 23;
            case 32 -> 11;
            case 33 -> 13;
            case 34 -> 43;
            case 35 -> 0;
            case 36 -> 50;
            case 37 -> 1;
            case 38 -> 5;
            case 39 -> 57;
            case 40 -> 60;
            case 41 -> 25;
            case 42 -> 42;
            case 43 -> 36;
            case 44 -> 27;
            case 45 -> 10;
            case 46 -> 7;
            case 47 -> 63;
            case 48 -> 29;
            case 49 -> 3;
            case 50 -> 35;
            case 51 -> 20;
            case 52 -> 48;
            case 53 -> 31;
            case 54 -> 47;
            case 55 -> 59;
            case 56 -> 56;
            case 57 -> 46;
            case 58 -> 61;
            case 59 -> 62;
            case 60 -> 32;
            case 61 -> 33;
            case 62 -> 34;
            default -> 22;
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
        ElytraFly.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_495() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "+H\u0013eAR7R\u00119[F'QZ(_N!T\u0000eZJ4VZ\u013b";
        objectArray[1] = "\"\r#_My>\u0017!\u0003Wm.\u0014j\u0012P~(Q7\u0014Kx$\u0011#_zb8\u0012\u0017\u0014Kx$\u0011#";
        objectArray[2] = ",9\u0001/\u0016%0#\u0003s\f1  Hb\u000b\"&e\u0015d\u0010$*%\u0001/757?\u000fo\u0003";
        objectArray[3] = "yK%Q\u0001(rD4\u001e`&yO0D";
        objectArray[4] = "s@PX7\\xOA\u0017TQmBN|aS|QRPv^";
        objectArray[5] = "i+;;%lu19g?xe2rv;pc7(;>tv5r\u01c3";
        objectArray[6] = "VjCEcP]eR\n\u000eP]xF";
        objectArray[7] = "2.PfJ\t9!A)7\u0011*&H`";
        objectArray[8] = "<=\u0019\u0017&}\"5\u0003Xkg8?\u001a\u0004zm8(A5gf5)\u001d\u0004mf\"\u0010\u0006\u0018cm2\r\u001a\u0013}m";
        objectArray[9] = "Nv\u001es\u0004RRl\u001c/\u001eFBoW>\u001aNDj\rs\u001fJQhW\u03b5";
        objectArray[10] = "\ro\nEX\u0014\ro\u001d\u0019T\u001b\u0017$\u001d\u0007T\u000e\u0010UL^\fK";
        objectArray[11] = Void.TYPE;
        ElytraFly.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = Boolean.TYPE;
        ElytraFly.listOfString_2[12] = "java/lang/Boolean";
        objectArray[13] = "3vUi\fJ\u001aOIs\u000e\u0016\u0000[YpE\u0007\u0007H_5\u0018\u0001\u001cNSu\fJ;_No\u0002\n\u000f\u0001";
        objectArray[14] = Integer.TYPE;
        ElytraFly.listOfString_2[14] = "java/lang/Integer";
        objectArray[15] = "\u001d+T6=\u007f\u00011Vj'k\u00112\u001d{ x\u0017wVn*d\u0006w@l.m\u0017w`l.m\u0017";
        objectArray[16] = "u\u0006y8[\u001eu\u0006ndW\u0011oMnzW\u0004h<:\"\u0000";
        objectArray[17] = "K)2=\u0017\"W30a\r6G0{p\n%Au g\f;Wu\u0001z\b2V";
        objectArray[18] = Double.TYPE;
        ElytraFly.listOfString_2[18] = "java/lang/Double";
        objectArray[19] = "z\u007f\"Y\u000fife \u0005\u0015}vfk\u0014\u0012np#6\u0012\th|c\"Y?sza \u0016\u0013Opy1\u001e\u0013{";
        objectArray[20] = "f\u000ffc\u0018qf\u000fq?\u0014~|Dq!\u0014k{5 yF";
        objectArray[21] = "4\u0013\"8\u001fO?\u001c3wsL1\u001e18_";
        objectArray[22] = "cDd\u0016:l\u007f^fJ xo]-[$piXw\u0016!t|Z-o";
        objectArray[23] = "RdH\u0007\u0011\u0017N~J[\u000b\u0003^}\u0001J\u000f\u000bXx[\u0007\u0002\u0012T8Z]\n\u000eN8@K\t\u0007^b\\\u00073\u000e\\oJ[*\fMc[";
        objectArray[24] = "S\\<v\u000eTOF>*\u0014@_Eu;\u0013SY\u0000>.\u0019OH\u0000/!\fD\u0012k-=\u0012U";
        objectArray[25] = "1[e\u000e_D1[rRSK+\u0010rLS^,a#\u0018\u0006\u0015{]}AA^\u0000\f)\u0014\u000b";
        objectArray[26] = Float.TYPE;
        ElytraFly.listOfString_2[26] = "java/lang/Float";
        objectArray[27] = "Y\u001d\u001e1t\u0004E\u0007\u001cmn\u0010U\u0004W|j\u0018S\u0001\r1o\u001cF\u0003W\u04b8";
        objectArray[28] = "{1O\u0002IQg+M^SEw(\u0006OWMq-\\\u0002ZT}mMZ^J`0\u0006\\WEm&Z\u0002~Rq-\\aTRq";
        objectArray[29] = "j\u0005%b\\nv\u001f'>Fzf\u001cl/Ai`Y1)Zol\u0019%b`nh\u0015'>}~q\u0003+\"I";
        objectArray[30] = "/S\u0006\u0012Y~3I\u0004NCj#JO_Gb%O\u0015\u0012Bf0MO\u03e8";
        objectArray[31] = Long.TYPE;
        ElytraFly.listOfString_2[31] = "java/lang/Long";
        objectArray[32] = "dj\fg?qxp\u000e;%ehsE*!mnv\u001fg,tb6\u0018,9pbv\fg\u000fme|8,9pbv\f";
        objectArray[33] = "xtuc\u000etdnw?\u0014`tm<.\u0010hrhfc\u0015lgj<\u02d2";
        objectArray[34] = "\u0017m#{B`\u0017m4'No\r&49Nz\nWdd\u001f";
        objectArray[35] = "\u0010\u001c&H\u000eB\u0010\u001c1\u0014\u0002M\nW1\n\u0002X\r&aWV";
        objectArray[36] = "\u0005\u0002\u0003\f\u0014a\u0019\u0018\u0001P\u000eu\t\u001bJA\n}\u000f\u001e\u0010\f\u0007d\u0003^\u0002G\u0007`\u001f\u0002\u0001\f\u000b{\u000e\u0005\bGH@\u0005\u0017\u0003N\u0003u\b\u001c\u0001o\tp\u001f\u001c\u0001";
        objectArray[37] = "]v\u001aUn#Al\u0018\tt7QoS\u0018p?Wj\tU}&[*\b\u000fu:A*-\u0017}/Wv(\u000fu:A";
        objectArray[38] = "%\u0007i\u0002c\u001c9\u001dk^y\b)\u001e O~\u001b/[lE\u007f\rd\u001ekU? \u0001\u0010w";
        objectArray[39] = "o!gA3Dd.v\u000eYGp\"}E";
        objectArray[40] = "\u0011p\u001c\u0002s \u0011p\u000b^\u007f/\u000b;\u000b@\u007f:\fJ^\u001f*";
        objectArray[41] = "D@-6?eOO<y\\hZI";
        objectArray[42] = "\u001a\u0017KP>r\u0004\u001fQ\u001fBf\u001e\u0012R\\";
        objectArray[43] = ",(Q@\u000f\b,(F\u001c\u0003\u00076cF\u0002\u0003\u00121\u0012\u0016^V";
        objectArray[44] = "\b\u001e";
        objectArray[45] = "8U5\u000b#&3Z$DD$&Q$\u000f\u007f";
        objectArray[46] = "Q\fv\u0016e/M\u0016tJ\u007f;]\u0015?[{3[\u0010e\u0016~7N\u0012?\u0421";
        objectArray[47] = "tX3&\u001b?\u007fW\"if*mM *";
        objectArray[48] = "w\u0005*Ft;k\u001f(\u001an/{\u001cc\u000bj'}\u00199Fg>qY\n\u0004i,y\u001b>";
        objectArray[49] = "\u0018$Z/aj\u0013+K`\tj\u001d$X";
        objectArray[50] = "p3x\u0000^~l)z\\Dj|*1M@bz/k\u0000M{vozXIek21M@bz/k\u0000i}z/kzEfz3L^In{";
        objectArray[51] = "\"k\u000fp\b:>q\r,\u0012..rF=\u0016&(w\u001cp\u0013\"=uF\u023a";
        objectArray[52] = "DWE&\u001f\fDWRz\u0013\u0003^\u001cRd\u0013\u0016Ym\u0000>ET";
        objectArray[53] = "y\u001c\u0000|\u001a\ry\u001c\u0017 \u0016\u0002cW\u0017>\u0016\u0017d&BaO";
        objectArray[54] = "\u0001\u0012l|3U\u001d\bn )A\r\u000b%1-I\u000b\u000e\u007f| P\u0007N~&(L\u001dNB<7E\u0000\u0014d 8u\u001a\tg!";
        objectArray[55] = "?\b\u001c\u000eG\"?\b\u000bRK-%C\u000bLK8\"2Y\u0018\u001ay";
        objectArray[56] = "]\u0000!G\u001fX]\u00006\u001b\u0013WGK6\u0005\u0013B@:d^K\u0003";
        objectArray[57] = "\u0002n\"B\u0001P\u0002n5\u001e\r_\u0018%5\u0000\rJ\u001fTg^Z\u0001";
        objectArray[58] = "\r0V@X`\r0A\u001cTo\u0017{A\u0002Tz\u0010\n\u0013Y\f0";
        objectArray[59] = "s$\u0014\u000b[\u0012s$\u0003WW\u001dio\u0003IW\bn\u001eV\u0016\u0000";
        objectArray[60] = "\u0005\u0000hf\u000fO\u0005\u0000\u007f:\u0003@\u001fK\u007f$\u0003U\u0018:-~W\u0011";
        objectArray[61] = "\u0013[(\u0004\u000e\u0002\u0013[?X\u0002\r\t\u0010?F\u0002\u0018\u000eam\u0018UR";
        objectArray[62] = "-t>xrQ-t)$~^7?):~K0Nyo*\u0001gr&7lK\u001c\"s`/";
        objectArray[63] = "1\r$G\u0004o1\r3\u001b\b`+F3\u0005\bu,7cP\\?{\u000b<\b\u001au\u0000Zd[";
        objectArray[64] = "xhsB(Kxhd\u001e$Db#d\u0000$QeR5_}";
        objectArray[65] = "Wcm\bD0WczTH?M(zJH*JY*\u001f\u001fl";
        objectArray[66] = "d};\n\u0016/d},V\u001a ~6,H\u001a5yG}\u0017Bbit.W\b\u00198,\u007f";
        objectArray[67] = "#x\u0005=z\r?b\u0007a`\u0019/aLpd\u0011)d\u0016=\u044e";
        objectArray[68] = ":V2A,\u0013:V%\u001d \u001c \u001d%\u0003 \t'luVtC";
        objectArray[69] = ".\u000f_[2&2\u0015]\u0007(2\"\u0016\u0016\u0016,:$\u0013L[!#(SM\u0001)?2So\u001a2?%(L\u001c, ";
        objectArray[70] = "0^\u001e\fib.V\u0004C\u000b~)K";
        objectArray[71] = "Ey4&Cn[q.i$oJj#3\u0002i";
        objectArray[72] = "]\u007f\u0000\u0013\trAe\u0002O\u0013fQfI^\u0017nWc\u0013\u0013\u001aw[#\u0006^\u0018bA~\bO\b)Wc\u0013T\u000f~\u001cD*T\u0003n\\K\u000eO\u001ep]\u007f\fo\u0014dYh\u0013x\u0015s[y\u001e";
        objectArray[73] = "`\u0005\u0017\u0014%/`\u0005\u0000H) zN\u0000V)5}?R\tx\u007f";
        objectArray[74] = "\"BYi:Y>X[5 M.[\u0010$$E(^Ji)\\$\u001eK3!@>\u001e}/)X\u0018DW+;";
        objectArray[75] = "7sH$X37s_xT<-8_fT)*I\r:\u0005nk";
        objectArray[76] = "\u001e#E\u0017\\t\u00029GKF`\u0012:\fZBh\u0014?V\u0017Oq\u0018\u007fGOKo\u0005\"\fKKo\u00154P\u0017kw\u0014?VkKo\u00154P|@u\u0018%[\u001d}u\u0010%G";
        objectArray[77] = "B<\b8/5B<\u001fd#:Xw\u001fz#/_\u0006M&rm\u001b";
        objectArray[78] = "b#\u0004\b\u001eC~9\u0006T\u0004Wn:ME\u0000_h?\u0017\b\rFd\u007f\u0006P\tXy\"MQ\u0003Da5Mc\u001aSc%&H\u0018_y(";
        objectArray[79] = "\u000b\u0007b\u0011vJ\u000b\u0007uMzE\u0011LuSzP\u0016='\r\"\u0014";
        objectArray[80] = "%3M3\u0006\"9)Oo\u001c6)*\u0004~\u0018>//^3\u001d::-\u0004\u01c2";
        objectArray[81] = "JyYA\u0005yJyN\u001d\tvP2N\u0003\tcWC\u001fW\\(";
        objectArray[82] = "8)9P>t$3;\f$`40p\u001d h25*P%l'7p\u0241";
        objectArray[83] = "~C)l!=~C>0-2d\b>.-'cylr}l%";
        objectArray[84] = "Cp'\tK)_j%UQ=OinDU5Il4\tX,E,%Q\\2XqnI\\([m2L\u0017\u0019Zg.Si=Oi%S";
        objectArray[85] = "%W{cjo9My?p{)N2.ts/Khcyj#\u000bi9qv9\u000bU#ho>gi$t~/W";
        objectArray[86] = "N0im8\u0016R*k1\"\u0002B)  &\nD,zm+\u0013Hlo )\u0006R1a19MQ#m(/\u0017\u000f\u000bC*2\nO\u0011k1<\u0006S a6$\u0007l-x&\u001a\u000f@;k1\u001a\u0002B)k7";
        objectArray[87] = "\u001al]pf\u001d\u001alJ,j\u0012\u0000'J2j\u0007\u0007V\u001bf9L";
        objectArray[88] = "W\u0003\u001d\u000fA\u0001K\u0019\u001fS[\u0015[\u001aTB\\\u0006]_\u001fWV\u001aL_\u000eXC\u0011\u00164\fD]\u0000{\u0010\u0014BV\u0018T\u0010\u0018MV";
        objectArray[89] = "_`y\u0005_\u007fCz{YEkSy0HAcU|j\u0005LzY<k_DfC<qIGoSfm\u0005}fQk{Ydd@gj\u000fo\u007fY~zN_";
        objectArray[90] = "\u0000QM\u0018U]\u001cKODOI\fH\u0004UKA\nM^\u0018FX\u0006\rKUDM\u001cPEDT\u0006\nM^_SQAjg__A\u0001oC@NF\bfDBN\\\u0016";
        objectArray[91] = "%P.QKI9J,\rQ])Ig\u001cUU/L=QXL#\f,\t\\R>Qg\u001cUU/L=QPR:W=Q|J/L=6WL?V\u001d\u0016ZW";
        objectArray[92] = "z}0(V\u0019fg2tL\rvdyeH\u0005pa#(M\u0001ecycR\t{{$(C\rxjy\u0405";
        objectArray[93] = "_4?6<z_4(j0uE\u007f(t0`B\u000ey/e ";
        objectArray[94] = "\u0014[\bD 7\bA\n\u0018:#\u0018BA\t>+\u001eG\u001bD32\u0012\u0007\u001a\u001e;.\b\u0007&\u001e7/.]\u0006\u0006!";
        objectArray[95] = "\u0002xe6e>+Ay,gb1Ui/,s6Fojqu-@c*e>\nQ~0k~>\u000f";
        objectArray[96] = "z\"9S<6f8;\u000f&\"v;p\u001e\"*p>*S/3|~+\u0014`4|>:\u00129mB90\u0019!4C9;\n\u0006\"{42\u0018<\u0001t#;";
        objectArray[97] = "x\u0012-\u0017\u001frd\b/K\u0005ft\u000bdZ\u0002urN9\\\u0019s~\u000e-\u0017#r{\f\u0019\\\u0019s~\u000e-";
        objectArray[98] = "\u001fm|f(&\u0001ef)`&\u001bo~ni=[Nehj6\u0014bYrv#\u0019eou";
        objectArray[99] = "H?-bRXT%/>HLD&d/LDB#>b\u047f";
        objectArray[100] = "*\u001cA\u0000h\t6\u0006C\\r\u001d&\u0005\bMv\u0015 \u0000R\u0000{\f,@@K{\b0\u001cC\u0000w\u0013!\u001bJK41*\nSB\u007f";
        objectArray[101] = "Af?b2eh_#x09rK3{{(uX5>&.n^9~2eIO$d<%}\u0011";
        objectArray[102] = "w4\u0018H\u001bHk.\u001a\u0014\u0001\\{-Q\u0005\u0005T}(\u000bH\bMqh\u0019\u0003\bIm4\u001aH\u0004R|3\u0013\u0003Gpw\"\n\n\f~y2\u001a\u0001\u0006Oa";
        objectArray[103] = "$Sr><x8Ipb&l(J;s!\u007f.\u000fpf+c?\u000fPf+c?c`c";
        objectArray[104] = "\u007f#\u0002I>|c9\u0000\u0015$hs:K\u0004 `u?\u0011I%d`=K\u01cf";
        objectArray[105] = "\u0001\u000fTjC\b\u001d\u0015V6Y\u001c\r\u0016\u001d'^\u000f\u000bSQ-_\u0019@\u0016V=\u001f3\u001b\u0011_\u000fT\u0004";
        objectArray[106] = "hqw%\\JtkuyF^dh>hBVbmd%OOn-cr]Kbn>BhVbotYKXnpdyW\u001bF`sn]Lhq";
        objectArray[107] = "\u0000W({Ph\u0000W?'\\g\u001a\u001c?9\\r\u001dmmf\r5";
        objectArray[108] = "`\u0004n\")#k\u000b\u007fmK d\u0002";
        objectArray[109] = "$p\u001bl|c\rI\u0007v~?\u0017]\u0017u5.\u0010N\u00110h(\u000bH\u001dp|c,Y\u0000jr#\u0018\u0007";
        objectArray[110] = "\t\u0001ID0l\t\u0001^\u0018<c\u0013J^\u0006<v\u0014;\f\\h3";
        objectArray[111] = ":X<>]X&B>bGL6AusCD0D/>N]<\u0004>fJC!Yu`CL,O)>j[0D/@CL,O)E_I4^>";
        objectArray[112] = "\b\u0018z\u007fy>\u0014\u0002x#c*\u0004\u000132g\"\u0002\u0004i\u007fj;\u000eDx'n%\u0013\u00193!g*\u001e\u000fo\u007fN=\u0002\u0004i\u0005y*\u0011\u000fq";
        objectArray[113] = ";obq1Md6kh-&y)rb\nBe*`\u001a8Le3%*(_~+\u001bs;Agh+c(Z\u007fV+!:Vfkta;Y\u0002";
        objectArray[114] = "+<\u0016\u001e\u001c\u0007.2Kr\u0469:-)H\u0017^\n=:S\u000f";
        objectArray[115] = "(\u0001;]mB)\u0004<@l3|\u001b|ImH\u0011XaFuVk_fEp3!\u0003c\u0018j\ta\\`M\t";
        objectArray[116] = "\u001c5o[s,\u00162e\u0005Hy\u001c\"l_$KHf6\u0002Hq\u001a=o\u0003x{\u001d718#\u007fJ16X0z\u000b:\f";
        objectArray[117] = "\u0011\u001e%JN(\u0014\u0010x&\u0521\u0015\u001f\u0003,[B{\u001c\u0010l^";
        objectArray[118] = "\f>5\u00125S\t0h~\u0558n\u0000|tD1\u0010S\u007f2\u0002";
        objectArray[119] = "\u0015I\u000e\u0014\u0005jA\u000e\u000b\u0012\u001fZ\u00004WY^6\u0012E\u0006S\t=,\b\u0019\u001b\u0002d]Y\u0013L\tZ";
        objectArray[120] = "n\u0007x\\7mk\t%0\u00b5Ph\u0012&Uu`x\u0001=M";
        objectArray[121] = "4\u0010+=(\u0000p\u000f<9*ah\u001a0?(\rZLrfp[\rG-=w\u00027\u0007r>\"a";
        objectArray[122] = "\u0006L\u0006\u0000 ?\fK\f^\u001bj\u0006[\u0005\u0004wXR\u001f^Z\u001bd\b\u001c\nY{w\r]\u0001cplPH_\u0003ci\u0011Ce\bx4\u0004\u001d\u0005\u001b}u\u000f'\b\bxlP\u0017\u0002\u000fr2k";
        objectArray[123] = "N\u0010\u0002*:o@\u0002\u0019(@gD\u0014\u00149)k}\u001a\u0014)-\r\u0013\u0012\u0012l#7SM\u00119@";
        objectArray[124] = ";\u0011z@)_>\u001f',\u052eb8\u000e?I([*U#\u0017";
        objectArray[125] = "\u00034-`jd\u0006:p\f\u0464Y\u0000+hik`\u0012pt7";
        objectArray[126] = ")vi0B\t#qcnyW%pn?.\u0000\u007f 3S\u0012Z\u007fr03\u0001_>y";
        objectArray[127] = "\u0010\u0013HR $\u0015\u001d\u0015>\u009c\u0019F\u0012\u0012S?)\u0016]A\u0004l";
        objectArray[128] = "yw1cd}~f32]TJY\nY3}t&k24lvw";
        objectArray[129] = "E\u0018\u007fYenLS\u007f\u001c\tiBTe\u0004e[\u0012\u0017?S\t<NJ=\u00003|\u0011Ihc97DXa^fwEW\u0005";
        objectArray[130] = "89G($?f3E-\u001e6*gS%x;W2J&&7mr\u0015%sT";
        objectArray[131] = "056.7J5y7iVY28\u0002.?Y2D0(k\u000e.(b\"$\b_";
        objectArray[132] = "\u0004\u000f\u001a,m\u0006\u0017BM\"\u0017\u0018\u000eTE3O\r\u0014DK$\u0017\r\u0005XCv'\u001d\u0016C[H'\u0005\r\u0007ErgZ\u000eR&";
        objectArray[133] = "Y1\u00172$\u0000PiNnB\u0011_:\u0017?\u0015F\u000foHS?A\\g\u0002/~\u001bOn";
        objectArray[134] = "1QjH\u0017GnLpVz\u00120SeA-Ek\u000f1\u0017z\u001c>Ud@AC#Oz";
        objectArray[135] = "'\u0005Xj)\f\"\u000b\u0005\u0006)1+G\u0019<-OxD_z";
        objectArray[136] = "HI\u0006.6DF[\u001d,LXLN\t=\u000bH%\u001a\u00152tE\u001fZJ1!&HI\u0006.6DF[\u001d,L";
        objectArray[137] = "MPY\t\\YH^\u0004e\u04e7d\u0012\u0014\u000b\u0015DYMT\n\u001a ";
        objectArray[138] = "\u0014\u001b\u0007Wb\u0018P\bHBr|HaH[lDN[\b\u0004o\u0011-";
        objectArray[139] = "xF|\u000bE\u0001}H!gG<t\u0004=]AB'\u0007{\u001b";
        objectArray[140] = "8\u0007\fZ{->\u0007\rI;]o]\u0004F(\n<\fQ\u0012Dd:Y\u0011\u001d4b:X\u0002]";
        objectArray[141] = "\u001c-.&H/\u001bn\u007fw5_$R\u000b%5r@svc\nu\u0003\"'";
        objectArray[142] = ">:\u0016\u0006A\u001d`0\u0014\u0003{\u00186{\u0005\u0003\u0001\u001aQ1\u001b\bC\u0015kqD\u000b\u0016v";
        objectArray[143] = "}+<ON}x%a#[@)o;\u001bX}x:hF2{)j=I\u000f*|9`#";
        objectArray[144] = "%\u001dyx=},Vy=Qz\"Qc%=Hv\u001d3zi\u001f$N8-k\u007f7Ky&Qt,\u0016lx1g)WgB:|tB9\")y5I\u0003rjt?I>-*u0-";
        objectArray[145] = "};w1a.x5*]\u0530\u0013+:-0~#{u~g-";
        objectArray[146] = "(\fcp,-t\u0004)g]\u0004T;\u000eO\u001a\u000b\u0013F#$8>q\u001a+n/";
        objectArray[147] = "v.WM+Gqm\u0006\u001cV\u0015mm^\u0011-x.pQ\t3\u0002)wR\fVHur\u000f\u0016l\b*qZu";
        objectArray[148] = "\u0006e#8\u001f8\u0003k~T\u051c\u0005P*a,\u0011i\u0006'q(";
        objectArray[149] = "cY4{iA7\\05085_r\u0006mD;No&p8cYs73CbNj$08";
        objectArray[150] = "\u0001\rkl\u0016QW\u0000{hdRUA\\u\u001fE\\TaJ\rYEP\u0010(\u0016\rT\u0003ay\u001cZ_=";
        objectArray[151] = "\u0011~Z1IgJj\u001a0\u0018\u0000N\u007fV1%:HtZ(_=Ow_M";
        objectArray[152] = "p\n;!Su3\fk4(nj\u0015W?J;v\u00039<Y{ss6<\u0018v{\u001d5/Xs\u000b\u00125nU{e\u0011&.P\u000b";
        objectArray[153] = "=NkM\t\u0006i\u000fwKnDn\u001eh-T\\e\u000fnWS[f\n\u000b";
        objectArray[154] = "';\u007fGZ-{35P+\u0017U\u0001\rowO';\u007fGZ-{35P";
        objectArray[155] = " Xv\u0012\u0006S3\u0015!\u001c|^&\u0014\u0016\u0017\u0019\\K\f.\u001d\u0013\t!\u0010q\u0013\u001d1";
        objectArray[156] = "<`u\u0019|25+u\\\u00105;,oD|\u0007o`0\u0012!P;;l@+`1<f\u001e\u0010`m;\u007fG-?-:p#";
        objectArray[157] = "O]\u001b0!VJSF\\\u0168k\u0010C@d>QP\u001cC1";
        objectArray[158] = ":\twgV\u001fa\u001d7f\u0007xc\fp]W\b\u007fe;zX@`_{%[\u0015\u0003";
        objectArray[159] = "\u0005$izv@\u0000*4\u0016\u0488}\u0006;,swD\u0014`0-";
        objectArray[160] = "S7*\u0002\u0000DV9wn\u048fy\u0005-(P\fI\u0006,(\u000e\f";
        objectArray[161] = "\n/2p|(\u000f!o\u001c\u0533\u0015\u00042;ap{\u0007!{d\u0000";
        objectArray[162] = "\u0007zgua@\r}m+Z\u001e\u000b|`z\rIQ,<\u00161\u0013Q~>v\"\u0016\u0010u";
        objectArray[163] = "\u000bBS\rJm\u0018\u000f\u0004\u00030u\r\t\u0002\u00150?[\u0019\u001f\r\r`\u001b\u0018\u0010i";
        objectArray[164] = "\u000389!Y6\u00066dM\u03e4\u000b\u000fzxw]u\\y>1";
        objectArray[165] = "7|=R\u0003z2r`>\u01d5Ghbf\u0006\u001c}(=eS\u007fw9a<]E7fbi>O&:;g\u0004\u000fy9n\u0004\u000e\u001e%``>NA&5\u00034_\u001d\u007f;9t\u0000\u001e*X";
        objectArray[166] = "}K0'c\\xEmK\u01e0a~Tu.bXl\u000fip";
        objectArray[167] = "z<.IL\u000f\u007f2s%\u01652,sl]B^z~|Y";
        objectArray[168] = ":xU\\]/dz\u0016Q\u0002_m'JWQ\b:y\u001a\u000e\r_:xU\\]/dz\u0016Q\u0002";
        objectArray[169] = "O{w\u0019.=E4b\rO%W!g\r\b5>$xP2+P'k\u00107[O{w\u0019.=E4b\rO";
        objectArray[170] = "vq\b&(#s\u007fUJ\u018c\u001ez3Ip,`)0\u000f6";
        objectArray[171] = "oK`'yqjE=K\u0537Lc\t!q}20\ng7";
        objectArray[172] = "Ao\b^q\u0007C \u000fA6=\u0000?Kq B{3U\u00104M\u00150FP1=Ki\\P-\u0000\u0014)]_I";
        objectArray[173] = "\u0000.\u0014-~p_w\u001d4b\u001bVz\u0011\u001ds\u007fT|\u0011+r[^k\u0007/d@]p\u0011Fwq^rSvgbEjm";
        objectArray[174] = "AyCG\u0016zH~\u000eRm\u0138%s\u001d\u000f\u00107Kp\u000eO\u0015G";
        objectArray[175] = "\b7\u00196\u001d9\u0004f\u0019kek\u0006q&[\u000egPbN;\u001db\u0011it";
        objectArray[176] = "Fx4\nIG\u0005~d\u001f2\\TqX\u0014P\t@q6\u0017CIE\u00019\u0017\u0002DMo:\u0004BA=`:EOISc)\u0005J9";
        objectArray[177] = ",T`b{\u007f \u00117i\u0000k*\u0002=bW<u^a\u000egc/\u000e?qn;vR";
        objectArray[178] = "F>p6ww\u001e?h~\u0005\u04e4xo+-d`\b! x<\u001eHk{7a#\u0017+z8\u0005";
        objectArray[179] = "\u0002aj$#H\u0007o7H\u027eu\u000e#+r'\u000b] m4";
        objectArray[180] = "tUoA`Gq[2-\u021az+K4\u0015\u007f@k\u00147@";
        objectArray[181] = " \u0001IA\u00021%\u000f\u0014-\u00b5\fuE\u0000\u0014Fl3\u0007\u0001PG\f";
        objectArray[182] = "x]?P S}NvJ\u0010_{k*Y\u007fZm[M\u0006q\\8TwF._m7";
        objectArray[183] = "JS\u000eJ\u0007\u001aJHIC8\u000e_Q2\\@\u001cN-\u001c\u0001T\r\bFB\u000bV\b2";
        objectArray[184] = ":)\u001c\u000f\u000fH?'Ac\u008bue7G[\u0010O%hD\u000e";
        objectArray[185] = "AE3!:(DKnM\u0380\u0015BZv(;,P\u0001jv";
        objectArray[186] = "i$\u0012lXR5,X{)z\u0015\beBd0i$\u0012lXR5,X{";
        objectArray[187] = ".\r%A\u0013/r\u0005oVb\u0003T&Y{%\u0017V|/US(d\u001es]\u0019?";
        objectArray[188] = "3!\u00033/[0 \u0003m/ka#]u\bP3z\u0003\ro\nh|[7/Uk)8";
        objectArray[189] = "L-0\u001eq\bI#mr\u04f05@oqHuK\u0013l7\u000e";
        objectArray[190] = "\u000eM&<a \u0007\u0006&y\r'\t\u0001<aa\u0015YCf6\r+\u000e\u001a98=;\u001d\u0001!\u0006";
        objectArray[191] = "7|\"B\u001e\u001f/$r\u001c}\u000f5X\"T1\t1}O\u0015\u001c\fvxuUC\u000f#\u001b";
        objectArray[192] = "\u0000[j\u001agt[Bi\u00124\u001a\\Ul\u00110vn\u0001*Ji'9X\u007f\u001a2w\u0002\u0007b\u0000,\u001a";
        objectArray[193] = "U=K\u0015?\u001dP3\u0016y\u03af \u0000y\u0002@{@F;\u0003\u0004z \ny\u0019\t'\u001dU9\u0018\u0006C";
        objectArray[194] = "\u001dj7\u001as\u001b\u0018djv\u0415&\u001b\u007fi\u00131\u0016\u000blr\u000b";
        objectArray[195] = "G\"oV(\t\u0011?bM2e;\u0017\r}\t(8\fS\t>Y\u00184?_#T\u0003.";
        objectArray[196] = "{\u0001!rhBuZ;kVFl\u00048y\u0011V\u0005\t/s3\u00065\u0019<h+8{\u0001!rhBuZ;kV";
        objectArray[197] = "<.PS@\u0010e;\u0007_Yu)R\nF\u0015\u0019;#[LB\u0012\u0005nD\u0004IKt?NSBu";
        objectArray[198] = "8tN\u0019@{`j\u0010Y?-llsM[?l\u0010\u0017DY>dj\u0010CZ;\u0001";
        objectArray[199] = "`V\u0000*hgeX]F\u03f7ZcIE#icq\u0012Y}";
        objectArray[200] = "[?e\u0018~-Rte]\u0012*\\s\u007fE~\u0018\u000b4!\u001c\"O\u0001n}\u001aquA1~O\u0012";
        objectArray[201] = "W\u00159b7 \u0003T%dPa\bZ4\u00029p\u000eMg2)c\u0015UY";
        objectArray[202] = "d3LP{AmxL\u0015\u0017Fc\u007fV\r{t5=\nW(#oa\u0006\u0017gMlrF\u0012\u0017\u00135hF\u000e*LuiIj";
        objectArray[203] = "c>Q}\u0012wf0\f\u0011\u04e9Jcz\u0004}T!=p\u0006xn+nq\u0015a\u0000(}1\u0010\u0011\u000f(<<\u0018\u007f\f;|9h";
        objectArray[204] = "$P`\u0019X\u0018(\u00157\u0012#\f\"\u0006=\u0019t[|U`u\u001a_,\u00134\r]X>\u0016e";
        objectArray[205] = "\na06^B\u0006$g=%V\f7m6r\u0001Sj6Z\u001c\u0001W$i9\u001e\u0007\u0006(0";
        objectArray[206] = "\u0010Mv\u0018\u0017#\u0015C+t\u052f\u001e\u001c\u000f7N\u0013`O\fq\b";
        objectArray[207] = "_\u000e8h\u001dC\u0018\t*mL;\u0003^+p\u0017W1\tf)A;_\u000e4o\rV\u001cUk-\u000e;_\b2hOKY\b3{\u000f;_\r,\u007fLR\u0006S.h\u0017;";
        objectArray[208] = "u~\u000fH\u0017\nppR$\u01c17vaJA\u0016\u000ed:V\u001f";
        objectArray[209] = "\u0016^P==5@NJ94MTJR\u00015\u000fRBV\u000b?)FV..8*J\u0019\u001e>+1R'\u001e|9=K\u001aA<82/";
        objectArray[210] = "\\JU\"(u\\SQfEpA^D=(BOGS4EwE\u0018Ac%d@YJY";
        objectArray[211] = "\u0017\u0018?\u0005?\u000fO\u0006aE@\u01d2.L=ZxU\u0014\fbY-6\u001eG7H$\u000bA\u00076G@";
        objectArray[212] = "\riQTl\bPs\u000bM6kO|Nv8\r_|VY<\u00074!S_i\b\u000ea\f\\<k\u0004*YM5V[jXBQ";
        objectArray[213] = "!\u0018\u0010X|\u0010*B\u0005\u0006@\u0125GOE_#V=D\u001fJ}";
        objectArray[214] = "\u0018_(/<1\u0019Z/2=@z`[\u000e\u0019\u000b!\u0005qh%$P\u0004to8%";
        objectArray[215] = "A=]%\u007f\u001dMl]x\u0007[O{u/{AEa0%lCA<\u0000/kI\u001f\u0007\u0000slPF:_3m_\"";
        objectArray[216] = "(3\u007fh\u0018V.*1vA=\u018dC{3\u0018F*,3t\u0006\u0002nC";
        objectArray[217] = "(u\u0005u3\f6}Le^\u0004?s\u0014m26o5K:aam4\u001ek \u0011#?K3^Qid\u0004nc\u000e)e\u000b\n";
        objectArray[218] = "\u0014\u0015\u0014y1\u0000RD\u001f/8>JIH|\u0000WJSC\u0013:ZEA\u0016y&\u0005KO.";
        objectArray[219] = "\u0010n\u0018|Y\u0001ShHi\"\u0004\nqthAD\u0004-\u0014{D\u0005\u000f\u0017\u001f`\u0019\u0010Qw\feX\u001bk";
        objectArray[220] = "d^.>':aPsR\u0458\u0007gAk7&>u\u001awi";
        objectArray[221] = "w-\u0017`'>r#J\f\u01fa\u0003q8Iie3a+Rq";
        objectArray[222] = "j f>9GfqfcA\u0015dfN4=\u001bn|\u000b>*\u0019j!;4-\u00134\u001a";
        objectArray[223] = "(0Y)-;\"7Sw\u0016e$6^&A2~f\u0000J}h~4\u0000*nm??";
        objectArray[224] = "`?tj8\u001b0p'=k+\",kY:P8+vc:W(A.x0Dd0(}%Q`A.y8F:q~6k\u0011iA";
        objectArray[225] = "y)ob\"X!71\"]\u03ba@}m=e\u0002z=2>0a";
        objectArray[226] = "'\u0019\fc \t\"\u0017Q\u000f\u05534x\u0007W7?\u000e8XTb\\";
        objectArray[227] = "rt[+T~wz\u0006G\u049eC$;\u0019?Z/r6\t;";
        objectArray[228] = "\u0006ZR\r>(V\u0014P\u0017?WQ\nF\u000b?\u0000\u0006P\u0010USn\u000e\u0012I\u0002,>@\u0010S\u0003";
        objectArray[229] = "(nQ\u0012{!zd\u001e\u0014\n\n\u0007\u0014\u0005P7u0xWZxs";
        objectArray[230] = "\u0019*\u001a0\u001b|XcMn\u0005\u0002N{\u001bk\u000fU\u0019!L7ciC!\u00195\u0003zF`\u0012";
        objectArray[231] = "nX3{ YkVn\u0017\u01e6d1Fh/?^q\u0019kz\\T`E2tf\u0014?Fg\u0017";
        objectArray[232] = ",0ozM\u000b)>2\u0016\u04f36,0ozM\u000b)>2";
        objectArray[233] = "db \u0002Apz`)W<o{!\n\u0016Qyz]0\f\fif33\u001fLl\u0016mj\u0005Lp+2*\u0004C\u0014";
        objectArray[234] = "2ZNm|\u001eq\\\u001ex\u0007\u001b0Y^\u0012l\u0003rL\u0018r\u007f\u00063G\"yd[&\u0019Bja\u001a-#";
        objectArray[235] = "SvC\u0010(UZ=CUDYX+]F\u0013\t\u0001\u007f\u0003*-]^#\u0007\u001a=NE;";
        objectArray[236] = "OJbr)\u0004JD?\u001e\u04ff9\u001e\b;~2\u0003JI'x";
        objectArray[237] = "krC(\u001d6ki\u0004!\"\"~pr9X xp_?D$wWF5O!\u0013g]cMwstX\"FMniW>C1.oB;\"";
        objectArray[238] = "~\u0005K\u0014W\u001b{\u000b\u0016x\u0421&p\u0018B\u0005[Hs\u000b\u0002\u0000";
        objectArray[239] = "%+kmuN|><al+},BnqGq>gn}+%kqwm\u0013gkw0w+,6o2s\u0011lilg\u0010";
        objectArray[240] = "~\u0001\u0001LP\u0004tN\u0014X1\fkX\u0005Io\u000bkB\u00015P\u0000?B\u001c[S\u0013\u007fGl";
        objectArray[241] = "J\u000e\u000b\f~\n\u0017\u0014Q\u0015$i\u0012\r#\f%\u0002\u001e\u0012\f\b/iC\u0017\n] S\u0003H\t\bC";
        objectArray[242] = "JI*vq:\r\u001ey$5E16\u001bA\u0005\u0003;=@'u/\u001bM?`\"|I\t";
        objectArray[243] = "v$[>D-s*\u0006R\u034d\u0010zf\u001ah@n)e\\.";
        objectArray[244] = "R]5E ,\u000bZ8\u0010&@\u0004Juh*8\u0016[\t\u00105+[EcC-0\u0013K\t";
        objectArray[245] = "\u0011\f'\u0003vIM\u0004m\u0014\u0007ld3\u0016]v\u001aO\ft\u0001~PX";
        objectArray[246] = "s\u000f8o\u0011\bzD8*}\u000ftC\"2\u0011=$\u0000sd}Zx]z6G\u001a'^/U";
        objectArray[247] = ".QE[JU}I^\u0013D?uUK\u0013(\u000fvJ\u0016\b\u0012O)ICk";
        objectArray[248] = "\u001b\u00130B\u0010(E\u00192G*8\u0012E5MK%\u001b(lOH{\u0017\u0012,\u0010K.t";
        objectArray[249] = "N,TH*\u000f\u0016:\u000f^{c\u0019\"\u0000C*4JxQ\u001bvc\u0016!]Z6\r\u00152\u001d_";
        objectArray[250] = "s{'\u000b\u000e0vuzg\u01c6\r\u007f9f]\ns,: \u001b";
        objectArray[251] = "g\u0018[pHFnS[5$JlEE&s\u0019<\u0017\u001fJ\u0014Eo\u0010BpT\u001alE";
        objectArray[252] = "~]G>\u007f$!ALpzK<VBV}7,[>o~{:KPlm;?;\u000e5w;#\u0006Quv4G";
        objectArray[253] = "Ka=i=\u0011\u0017iw~L\u001a\u001b{ah!\t\u0019lmk*6\u0019`Wt!\u001e\u001c\u0010o14I\bn<2r\u000f";
        objectArray[254] = "\"5@!\u001ah.p\u0017*a|$c\u001d!6+z4EM\u000b\"?4\u0015/\u0002i?q";
        objectArray[255] = "JT\u007f\u00160\u0004\tR/\u0003K\u0011VV\u0013\u0002(A^\u0017s\u0011-\u0000U-x\np\u0015\u000bMk\u000f1\u001e1";
        objectArray[256] = "\u001d0]jC]A3TnY,IkT5D{\u00193\u0006m(\u0016\u001dn\u0002:YJ\u001eg\u0006 ";
        objectArray[257] = "\n\u00058\u0001aF\u000f\u000bem\u0166{\t\u001a}\b`B\u001bAaV";
        objectArray[258] = "\u0018\u0015\u0011`qo\u0011^\u0011%\u001dh\u001fY\u000b=qZO\u001aTc\u001d=\u0013GS9'}LD\u0006Z";
        objectArray[259] = "\u000303;x#\u000254&yRv\u0002O\u000fY\u0013qS0%&/^\"1 !2_";
        objectArray[260] = ",6E\u0013mG*7\u001e\u0016h%pjY\u00146IB>\u001aKa\u0019\u0015jN\u00172\u001e%`I\u001dl%";
        objectArray[261] = "w\u001aGdrupY\u00165\u000f\u000fH`{\u001dW\u000eTi}\\mtu\u001cZcj7$M";
        objectArray[262] = "\u0013L8|3X\u001d\u0017\"e\rC\u000bQ\u0002si_\u0000-5pjGS\u001d%cq_m";
        objectArray[263] = "8h\u001c\u001c\u0013r`vB\\l*zL\u001eM\u0000&g\fO@\u000esb6\u000f\u001f\r&\u0001";
        objectArray[264] = "vH\rdk\u000b>J\f~*o\u0424,Y}=\u0012tH\u0011\u007f<\b5";
        objectArray[265] = "!?^/3n\u007f/\u000b/2Vw2\u001aK90t2\u001cJ(?d2f(40'>\u0016,*n)2f";
        objectArray[266] = "\"-v\f;m0vjRF/#1T\b=5$,n\b:%Ntu\u0002)i?rp\u0017<mN!j\u0015#)w31\t}T";
        objectArray[267] = "f1w\u000f%S$1qH?k:`w\u0012?\u0007\b62OgW_40\u001c'\u0014=\u007ftO9\u0000_=j\u0010`\be}5\u00135k";
        objectArray[268] = "\u000b\u0013qA^R\u000e\u001d,-\u046eo\u0007Q0\u0017Z\u0011TRvQ";
        objectArray[269] = "_2=Sg4Z<`?\u0483\t\u0000,f\u0007x3@seR\u001b";
        objectArray[270] = "Qk0MP[\u0002s+\u0005^1\u0006u!\u0002[K\u0004\u0012k\u001cP\t\u000b(+CS\\h+\"\u0016\u0002S\u0002x:\rJ]h";
        objectArray[271] = "x\u000f\u001bo\u0019\b}\u0001F\u0003\u01e15|@\u001eg\u001fWo\rIi";
        objectArray[272] = "\u0006sC:c\u0007\u0003}\u001eV\u0361:\n1\u0002lgDY2D*";
        objectArray[273] = "DBR(RQAL\u000fD\u052clH\u0000\u0013~V\u0012\u001b\u0003U8";
        objectArray[274] = "RO\u0010\u0002+k\u001a\b\u000eFo\u0004\u0012\u001a\u0018\u0018kx\u0005\r9\u0018}`\u0004wM\u0019vx\r\rJ\u001eu}hK\u0005I|:\u0019\u001a\u000f\u001ew\u0004RN\u0005D}y\u0004\u0017NBm\u0004XL\u001c\tt9\u0007\f\u001d\u0006\u0010";
        objectArray[275] = "f\u001e\u0018t]L~HG9/\u0093\u0019\u001b\u0018zJ\u000b \tCf\u0014";
        objectArray[276] = "\u0003L\u0014B(^B\u0005C\u001c6 T\u001d\u0015\u0019<w\u0003GBGPKYG\u0017G0X\\\u0006\u001c";
        objectArray[277] = "u8N-n\u0013p6\u0013A\u0412.u|\u001b-(E+v\u0019(\u0012Ey|\u0018{rV|=\u0013AyM!(M!jH`#w";
        objectArray[278] = "D.)~p\u001e\f,(d1z\u0012'8B-\u0002\u00006D:.AC:t9/A\u001d:D";
        objectArray[279] = "p\u000e}\\'\u00198S`\u0012z~'Uj\u0004/)y\n<QCGrZx\u001f!\f6\tf\u000b";
        objectArray[280] = "$>e=HIx6/*9Ff2=<B+%/2$\\Q\"(1!9\u001b~-l;\u0003[!.9X";
        objectArray[281] = "1(`fBo4&=\nDRn6;2]h.i8g>";
        objectArray[282] = "qb(\u0001sIs-/\u001e4s02k'*\u000f ?\u0017\u001e)C6/y\u001d:\u00033_'D \u0003/bx\u0004!\fK";
        objectArray[283] = "+`T|}=.n\t\u0010\u0111\u0000(\u007f\u0011u|9:$\r+";
        objectArray[284] = "T?\u0005Qg^]t\u0005\u0014\u000bYSs\u001f\fgk\u00044DR;<UlD\u00041\\Fi\u0005\u000f\u000b";
        objectArray[285] = "veXpa?\u007f.X5\r8q)B-a\n\"m\u001eu\rd )_75& /\u0018-\r";
        objectArray[286] = "\u001cKnd\u0006r\u0015\u001378`c\u001a@ni74J\u00156\u0005\u001d3\u0019\u001d{y\\i\n\u0014";
        objectArray[287] = "&^),Mh#Pt@\u00cbU%Al%Ll7\u001ap{";
        objectArray[288] = ",\u0014rUZ\u0001)\u001a/9\u0521</\u000b7\\[\u0005=P+\u0002";
        objectArray[289] = "@x\u0017@\u000e\u0001L)\u0017\u001dvSN>+-\u001d_\u0018-@M\u000eZY&z";
        objectArray[290] = "KS\r0YlN]P\\\u022dQK\u0017X0\u001f:\u0015\u001dZ5%0F\u001cI,K3U\\L\\D3\u0014QD2G TT4";
        objectArray[291] = "N]\u000b\u00163T\u0016CUVL\u0004\u001bU3V&6\u001aE\u0014J*\u0002\f9R\u0010<TOY\u0014R=\u0010N9X\u0010'\u001d\u0013\u0004\u0007P&\u0012w";
        objectArray[292] = "\u0012DK%F1\u0012]Oa+&\u0001IM3l6hFSeDb\bUV$OX\u0012DK%F1\u0012]Oa+";
        objectArray[293] = "R\u00076z\u0017aT\u0006m\u007f\u0012\u0003\u000e[*}Lo<\u000fi\"\u001b8k\u000fgdIn\u0014_)fSok";
        objectArray[294] = "s\u001fqaNz!\u0015>g?N@(L0E+\"\u0014 bOd$";
        objectArray[295] = "\u0018{5\u0002\u0000]Ds\u007f\u0015qVHai\u0003\u001cEJve\u0000\u0017d[gi\u000bq\\\u001er>\u001f\u000f\u000f\u001d4x";
        objectArray[296] = "-\u000e\u0014UF\u0004$E\u0014\u0010*\u0003*B\u000e\bF1y\u0006Q^*_{B\u0013\u0012\u0012\u001d{DT\b*";
        objectArray[297] = "4\u001b\u001d\u0013F\u0012uRJMXlcJ\u001cHR;4\u0010K\u0010>\u0007n\u0010\u001e\u0016^\u0014kQ\u0015";
        objectArray[298] = "::\u0001zVw?4\\\u0016\u05a1J</_s\u0014z,<Dk";
        objectArray[299] = "\rC\b\u00183h\u0004DE\rH\u01bfiB\u0004\u001ar9\u000bKO\u001a7UY\u0013_\u0010,h\u0006S^\u001fH";
        objectArray[300] = "(d\u007f\u000f#\u007f|%c\tD,z5\u001fU$#j<eR# oY/\u000e&}ucoQ%(\u0016";
        objectArray[301] = "nrBw;2g9B2W5i>X*;\u0007>~\bwgP4#Zu4jt|Y W";
        objectArray[302] = "\u001f$F\u0018\u0016[\fi\u0011\u0016lA\u001do\u0001\u0011\u00009\u001fwA\u0013VY\fr\u0000\u0018l\t\u0015vB\u001fVIJu\u0017|";
        objectArray[303] = "<R\u0005oD0oJ\u001e'JZgV\u000b'&jdIV<\u001c*;J\u0003_\u001f#n\u001b\f5L;uS\u0002_";
        objectArray[304] = "s\t%}X\u0016v\u0007x\u0011\u040d+p\u0016`tY\u0012bM|*";
        objectArray[305] = "Y\u000ez5)S\\\u0000'Y\u0252nZ\u0011?<(WHJ#b";
        objectArray[306] = "B\u000fsj]kG\u0001.\u0006\u0197V\u0013M*fFlG\f6`";
        objectArray[307] = "t](|I0qSu\u0010\u055a\rx\u001fi*Ms+\u001c/l";
        objectArray[308] = "98~;\u000e\"c?v>KOxk;T_0\u0003g%5K?md6uNO3=,uRrl}-z6";
        objectArray[309] = "\u0018{\u0003AzS\u001du^-\u04dfn\u00149B\u0017~\u0010G:\u0004Q";
        objectArray[310] = "s|F(5Qvr\u001bD\u04bfl\u007f>\u0007~1\u0012,=A8";
        objectArray[311] = "n\u0006&\f7\u000bvPyAE\u0460\u0011_'\u001c}R+\u001fx\u001f(";
        objectArray[312] = "\u001b5\"\u0019\nb\u001e;\u007fu\u0197_\u0018*g\u0010\u000bf\nq{N";
        objectArray[313] = ";2?m\u000ei><b\u0001\u02f6T8-zd\u000fm*vf:";
        objectArray[314] = "\u0012-\u0002>\u0018C\u0017#_R\u0177~\u001eoCh\u001c\u0000Ml\u0005.";
        objectArray[315] = "\u0014)\u0018\nks\u0011'Ef\u02b3N\u0010f\u001d\u0002m,\u0003+J\f";
        objectArray[316] = "0)&D\u0000#9b&\u0001l$7e<\u0019\u0000\u0016d eNl{`}g\u0015\u001d'ctc\u000flxfe!\u0003T:fcf\u0019l";
        objectArray[317] = "W@9^s&RNd2\u00fe\u001b\b^b\nl!H\u0001a_";
        objectArray[318] = "!*9\u0018\u0006]$$dt\u0140`\"5|\u0011\u0007Y0n`O";
        objectArray[319] = "\u0002Y\u001eJ\u0011\u0002\u0007WC&\u00b7?]GE\u001e\u000e\u0005\u001d\u0018FK";
        objectArray[320] = "\u0016D>H\b-\u0013Jc$\u0220\u0010@EdI\u0017 \u0010\n7\u001eD";
        objectArray[321] = "\u0014\u0003\u0004VIq\u0011\rY:\u0102L\u0010L\u0001^O.\u0003\u0001VP";
        objectArray[322] = "WMDmB/\tGFhx58\u0017J1\u00054V\u0014Yq\u0000D";
        objectArray[323] = "\bmb\nST\rc?f\u0208i\u0006pk\u001b_\u0007\u0005c+\u001e";
        objectArray[324] = "\u0016\u0002N\u000fLw\u0013\f\u0013c\u0292J\u0015\u001d\u000b\u0006Ms\u0007F\u0017X";
        objectArray[325] = ":\t-_*3?\u0007p3\u01ec\u000e9\u0016hV+7+Mt\b";
        objectArray[326] = "eD4-\u0010v`JiA\u03f3Kf[q$\u0011rt\u0000mz";
        objectArray[327] = "GK+?X:BEvS\u039f\u0007DTn6Y>V\u000frh";
        objectArray[328] = "\u0002y_L\u0013>\u0007w\u0002 \u023e\u0003\u000e;\u001e\u001a\u0017}]8X\\";
        objectArray[329] = "K+M\u0015D;B`MP(<LgWHD\u000e\u001c$\t\u0012(i@y\u000fL\u0012)\u001fzZ/";
        objectArray[330] = "|j1\b(Ip;1UP\u001br,\fe;\u0017$?f\u0005(\u0012e4\\";
        objectArray[331] = "sh\u0013_9\u001d kU\u0019A\u0002v>\u0011\b$\u000ev)\u0002\u0001A\bsn\u0004_!\u001bv/\u000fe\"^ho\u0013\u001bq].)k";
        objectArray[332] = "ph_\u0012:_#k\u0019TBZ~)gI.M~3'\u0018#C+6\u001dX|@~UD\u0015:\u001bk+\u0017\u0016|]\u0013";
        objectArray[333] = "mk\u0013v\u0003ia:\u0013+{/c-,\u001b\u001075>D{\u00032t5~+@?~5Ct\u0000>qQ";
        objectArray[334] = "f9!fe /;i1k\u001c\u03e1Pa6%~8:)6*f?Pamu{c2gl.~fP";
        objectArray[335] = "\u001atU\r\u0017\u001aLn\u000b\u0014\u0005fAo\u000b\rjVBpV\u0016P\u0016\u001ds\u0003uS\u0000\u0018j\u0013\t\u0005\u001aFs\u0001u";
        objectArray[336] = "kZ<u\bZnTa\u0019\u01a6g8W5uJ\u0016i]b~tW?Nu}I\b\u007fOz\u0019";
        objectArray[337] = "\u001bU$Ju\bG]n]\u0004 gcNs\u0004QQ\u0015p^f\rY_g";
        objectArray[338] = "\t-taR Z.2'*%\u0007lR:Q?\u0000qh:V/j)s0Ec\u001b/v%Pgjs1#\u0010&\u0014 2eV^";
        objectArray[339] = "NJmoWwHS#q\u000e\u001c\u03bf:j|\u000e\u007f\u0010Qle@aI";
        objectArray[340] = "yXK|b@|V\u0016\u0010\u04dd}u\u001a\n*f\u0003&\u0019Ll";
        objectArray[341] = "V+\u00064JB\u0017bQjT<\u0001z\u0007o^kV P02W\f \u00051RD\ta\u000e";
        objectArray[342] = "y!\rtn@p&@a\u0015\u0469\u001dzPn-\u001e':\u000fmx}-qZ|q@r1[s\u0015";
        objectArray[343] = "lICzg\u0015fNI$\\K`ODu\u000b\u001c:\u001f\u001b\u00191NbA\u001b);Ih\u001f";
        objectArray[344] = "u\u0013P:\fP+\u0019R?6[sS|1LZhOZ*__[ND+J;*I^nU\u0001j\u0016];6";
        objectArray[345] = "\u001f\rg\u00182&\u001a\u0003:t\u033d\u001b@\u0013<L-!\u0000L?\u0019N";
        objectArray[346] = "5!\fM\u0018-0/Q!\u04b4\u00106>ID\u0019)$eU\u001a";
        objectArray[347] = "rU3(<W:Q;)f8.C(0gT\u001c\u0017m`9\bKG>7e\u0006{W-,}8";
        objectArray[348] = "\u001f\u0018N[,\u000fM\u001fX\u001a/jHF_A*=\u001f\u001c\u000e\u0015FS\u0019[LO#\u0001\u001eM\rL";
        objectArray[349] = "\u007f'CG,Uz)\u001e+\u01cchse\u0002\u0011(\u0016 fDW";
        objectArray[350] = "/\u0019_[\u000ea&R_\u001ebf(UE\u0006\u000eT{\u0010\u001dXb3$K\u001d\u0002Xs{HHa";
        objectArray[351] = "\u001e\u0002 F\u0010A\rOwHjX\u0018N@C\u000fNuVxI\u0005\u001b\u001fJ'G\u000b#E\twR\u000e\u001e\u001aIv]j";
        objectArray[352] = "\u0010UQ\u0018bZ\u0015[\ft\u01b9g\u0013J\u0014\u0011c^\u0001\u0011\bO";
        objectArray[353] = "1$\u0005p@U4*X\u001c\u008ehgc\\z\u0007\u001051Ul\u0003";
        objectArray[354] = "]Q\u001e[\u0001$\t\u0010\u0002]f\u007f\u0018!\u001bC\u001aoc\\\u001fY^}Y\u001c@Z\u000b\u001e";
        objectArray[355] = "?\u0014xR\u0007::\u001a%>\u0470\u0007i\u0015\"S\u001879Zq\u0004K";
        objectArray[356] = "rXQ5\u0012ewV\fY\u0251X-F\na\rbm\u0019\t4n";
        objectArray[357] = "d[>'z^aUcK\u04bacgD{.{Zu\u001fgp";
        objectArray[358] = "[\u0015sgi\u000b^\u001b.\u000b\u01bc6\u0004\u000b(3v\fDT+f";
        objectArray[359] = ":FI\nlR?H\u0014f\u0493o9Y\f\u0003mV+\u0002\u0010]";
        objectArray[360] = "\u0012w$\u001c{\u0002\u0014,e\u0010#aF*0\u001as6\u0017wbO\u001fQI)e\u001d%\u0011\u0016*0";
        objectArray[361] = "c\u0019:\u0002\u0018\u0015 Yn\u001e\u001av \u00048\u0001\u0013\n7\u0013\f\r\u0014\n;\u000f8\u001bhLa\u0019nX\b\n#\u0018*YhFa\u0002'\u0004U\u0019!\u0003(`";
        objectArray[362] = "-U(\u0003}I([uo\u02b8t.Jm\n|M<\u0011qT";
        objectArray[363] = "VY\u0011#\u0014zSWLO\u042eG\\[\u0012pS*F\u001eI(";
        objectArray[364] = "\u001d\f_Eo\b\u0018\u0002\u0002)\u04805BH\rYw\b\u001d\b\fV\u0013";
        objectArray[365] = "B\u0006\u0004\u001d\u000f\u0001G\bYq\u0459<A\u0019A\u0014\u000e\u0005SB]J";
        objectArray[366] = "i\f\u0019g-ekC\u001exj_<\\ZH| SPD)h/=SWim_";
        objectArray[367] = "1\u0013\u0014\u0014L\u0015m\u001b^\u0003=\u001ea\tH\u0015P\rc\u001eD\u0016[wf\u0002Y\u0014@NtYEJ";
        objectArray[368] = "\u0007-d+8M\fwqu\u0004]awcsk\r\u0001df2`7";
        objectArray[369] = "] \u0004jE/X.Y\u0006\u025b\u0012QbE<Al\u0002a\u0003z";
        objectArray[370] = "\u00008'\r\f2\u00056za\u02f2\u000f\u0003'b\u0004\r6\u0011|~Z";
        objectArray[371] = "K\u0018#\u000b4oBS#NXhLT9V4Z\u001b\u0013g\u000fi\r\u0011\u00132A<0NS3NX";
        objectArray[372] = "-u\u0015@41({H,\u04c0\f.jPI55<1L\u0017";
        objectArray[373] = "#d\u001dR\u001d{b-J\f\u0003\u0005t5\u001c\t\tR#oKTenyo\u001eW\u0005}|.\u0015";
        objectArray[374] = "c&8\u0019xgf(eu\u0159Z`9}\u0010ycrbaN";
        objectArray[375] = "i\r\u0016F\r\u0018l\u0003K*\u046f%eOW\u0010\t[6L\u0011V";
        objectArray[376] = "ER'Y\u0016\u0019ML+C\u0014e\u0011EgRJ\u001e|\u0006z]R\u0000\u0006\u0001}^WeL]x\u0003M_\f\u0002{V.";
        objectArray[377] = "M.+$I~H vH\u03e0C\u001b/q%VsK`\"r\u0005";
        objectArray[378] = "*_k3\b;~\u001ew5ojp\u000fb)o1/\t{7Rno\btS";
        objectArray[379] = "Ur(-O\\\u0003hv4] \u0006ir1^ Uq(kB\u0010Vp(5B ";
        objectArray[380] = "r\u0005RrQCw\u000b\u000f\u001e\u01a5~~G\u0013$U\u0000-DUb";
        objectArray[381] = "\u001e\u0010#\u0019sPB\u0018i\u000e\u0002U_\rs\u001akV%\bx\u001bg\f\u0015\u0018k\u0000\u007f2";
        objectArray[382] = "\u0000\u0007x\u0019i=FVsO`\u0003DU&\u000ekDT<&\u0017ml\u0002V:Hcb:\u0006yIll\u0004@(B:e:";
        objectArray[383] = "?0tWLM6{t\u0012 J8|n\nLxn93Q\u0011/o<w\u000fDLig6\u0003\u001c/";
        objectArray[384] = "x5i'\u001dMq~ibqJ\u007fysz\u001dx+5,,A/\u007fnp~J\u001fuiz q";
        objectArray[385] = "\u0001*8OQ;Z8e\b\nAC%0\r\u0005;Y27vT!^$?\fS&]!ZFU*H<g\u0019\u0015+GX";
        objectArray[386] = "a?!3,[>f(*006g>4\rL5cXaw^'y:*3\r9mXh-R`eb(rQ5\u0006h9.\b;<(f-]Xo2?)\u000eh\u007f!$10";
        objectArray[387] = "p0*P~Ou>w<\u04f8rs/oY\u007fKats\u0007";
        objectArray[388] = "/G\r]WV*IP1\u01c9k#\u0005L\u000bS\u0015p\u0006\nM";
        objectArray[389] = "H\u0019\u0019(B\u0012AR\u0019m.\u0015OU\u0003uB'\u001c\u0010Y\".@CK[q\u0014\u0000\u001cH\u000e\u0012";
        objectArray[390] = "Qc\u0005P\u000fNTmX<\u00a0s\u0007b_Q\u0010CW-\f\u0006C";
        objectArray[391] = "\bJT63\u000f\rD\tZ\u038d2\fVV5uR\u001fS\u0017>";
        objectArray[392] = "Z\u0006#SLC_\b~?\u0431~\u0005\u0018x\u0007SDEG{R0\u0015VBu\u0005P\u0006S\u0003~?";
        objectArray[393] = "'p\u000b>#wsx\tyq\u0014qx\u0018]w\u007f}x\u0018\u0005!/tt\u001auo$!,d";
        objectArray[394] = "e\u0011AN\bQd\u0006X]\u000b*=\u0006QHYV;\u0000<\u000b\\V \u0016[PH\u0016!G<";
        objectArray[395] = "Z\u001at'$DU\u001di4D\u0414(\rc+:VZ\u0002d6)";
        objectArray[396] = "\u001aa\u0006C}|\u001fo[/\u03b0A\u0019~CJ|x\u000b%_\u0014";
        objectArray[397] = "?Q\u001eUWk6\u001a\u001e\u0010;l8\u001d\u0004\bW^jZ]_\n\t8\n\u0007\f\u000092\r\rR;";
        objectArray[398] = "n3Xzs\u001co6_grm0*\u000efq\u00043P\u000bmp\bi`\u001b~k\u0010W";
        objectArray[399] = "\"af\u000f;x$x(\u0011b\u0013\u055d\u0011a\u001e>*$k:\fcm\u007f";
        objectArray[400] = "<}+Z\u001a#9sv6\u0249\u001e:huSX.*{nK";
        objectArray[401] = "vBR\u000e\u000e\u0007sL\u000fb\u0306:u]\u0017\u0007\u000f\u0003g\u0006\u000bY";
        objectArray[402] = "\u001c wU)C\u0010'6S\u0013\u001e\rns`t\u0005\nzb,x\u001b[q5Lk\u001e\u001az\u000f";
        objectArray[403] = "[\b(\\)}]\b)Oi\r\fR @zZ_\u0003t\u001c\u00164YV5\u001bf2YW&[";
        objectArray[404] = "\f\u0001\u0017\u0004SfV\u0006\u001f\u0001\u0016\u000bMRRb\nw]_.[\t;KO@X\u001a{N?\u001e\u0001\u0000{R\u0002AA\u0001t6";
        objectArray[405] = "UZ\u0004\u0000lwY\u000b\u0004]\u00141[\u001c8m\u007f)\r\u000fS\rl,L\u0004i]/!F\u0004T\u0002o I`";
        objectArray[406] = "C`\u0015H<\t\u0017!\tN[K\u001a9\u0011(aS\u001b!\u0010RfT\u0018$u";
        objectArray[407] = "C\u0014\u001b+\f5\u0002N\b\"},SV\u0019|\u0011\u001e\u0007\u0016B'}y_HAxG9\u0000K\u0014\u001b";
        objectArray[408] = "\u001f^su3y\u001aP.\u0019\u019eD\u001cA6|2}\u000e\u001a*\"";
        objectArray[409] = "\u0010\u0003266c\u0015\roZ\u0532^\u0013\u001cw?7g\u0001Gka";
        objectArray[410] = "V\u0019.\u0007\u0006\fS\u0017sk\u00971\u0000Vl\u0013\b]V[|\u0017";
        objectArray[411] = "7\b\u001cOkU2\u0006A#\u0136hh\u0016G\u001btR(IDN";
        objectArray[412] = "bnp@\u0014>g`-,\u02e2\u00034o*A\u000b3d y\u0016X";
        objectArray[413] = "Y\nZ\u0007 \u0001\u000b\u0000\u0015\u0001Q\u0000I\r\u000e[*m\n\u0010\u0001C4\u0017\r\u0017\u0002FQ]Q\u0012_\\k\u001d\u000e\u0011\n?";
        objectArray[414] = "\u0004\u0007Y}H;X\u000f\u0013j9\u0001~*#Xn\u0001~2/D9bNG\ri[>F\r\u001a";
        objectArray[415] = "\nR),p}\u0000U#rK(\nE*('\u001a^\u0001ptK&\u0004\u0002%u+5\u0001C.O .\\Vp/3+\u001d]J$(v\b\u0003*7-7\u00039'$(.\\\t-#\"pg";
        objectArray[416] = "\u001dt\td*\u0016\u000f/\u0015:WT\u001ch5`;C\u001cru16MIwOqiN\u001c\u0014\u0019a+J\f-\u000b:7\u0014q";
        objectArray[417] = "Dls\u0010% Ab.|\u0479\u001dH.2F!c\u001b-t\u0000";
        objectArray[418] = "3\u0005X9c\u001c6\u000b\u0005U]!7J]1eC$\u0007\n?";
        objectArray[419] = "ETSZJh\u0000VTIK\r\u0013XWh]q\u001dIZ%\u0002l\rX\u0011ZI6\u001c\\B%";
        objectArray[420] = "?\rB\u000b6\u0018|\u000b\u0012\u001eM\u000f.\u000f.\u001f.]+NN\f+\u001c tE\u0017v\t~\u0014V\u00127\u0002D";
        objectArray[421] = " vKI\u0011\u0003~|IL+\u0018O,E\u0015V\u0018!/VUSh";
        objectArray[422] = "I\u001a(lr<L\u0014u\u0000\u01a8\u0001EXi:v\u007f\u0016[/|";
        objectArray[423] = "zN\u0017\u0005\u0019Q~\\VE]j,NW1[\u0016*HK\u0015K'%_J\u0004VjzM\u0016\u001a\u001f\u0016rS\u001a\u0000\u001dj";
        objectArray[424] = "\u001eU\u0007\u001fi&\u001b[Zs\u020a\u001b\u0012\u0017FImeA\u0014\u0000\u000f";
        objectArray[425] = "V/t\fs\u000eS!)`\u02ae3U01\u0005r\nGk-[";
        objectArray[426] = "I^^\u0005?\u0003\u0013YV\u0000zn\u001c\r\u001bjn\u0011s\u0001\u0005\u000bz\u001e\u001d\u0002\u0016K\u007fn";
        objectArray[427] = "\u0010\b\r!:<\u0019C\rdV;\u0017D\u0017|:\tD\u0001N&Vn\u001bZOxl.DY\u001a\u001b";
        objectArray[428] = "Z$?\u0012B Vah\u00199?Pcf\u0019U\r\u0004\":D9j\\}>\u001d\u0003*\u0003~k~";
        objectArray[429] = "{ \"g<\u0015~.\u007f\u000b\u023a(wbc18V$a%w";
        objectArray[430] = "\u0010\u0013Z\t\u001f\u0012\u0015\u001d\u0007e\u020c/\u001cQ\u001b_\u001bQOR]\u0019";
        objectArray[431] = "Y1=-('\u000b6+l+B\u000eo,7.\u0015Y5}lB{_r?9')Xd~:";
        objectArray[432] = "@B=\u001cP)GS?Mi/WT7B\u0012B\u0014I8Z\f8\u0013N;_irOKfES2\u0010H3&";
        objectArray[433] = "S=>aI-\u0001o7wMU\u000fh\"g\u00159=>g;Moj5el\u00021Wj%m\rU";
        objectArray[434] = "/\u0003c1P+*\u0004x4<u~\u0011DlYbw\u0000YdYw\u0013Qm=P$b\u0000gj[\u001a";
        objectArray[435] = "b&z\u0017JRpaxL6\bog|\u001eP\u001fN|c\u001es\u0002vyg\b6\u0007vviK\\\u001b)xgs";
        objectArray[436] = "\njZ5:N\u000fd\u0007Y\u0150s\u0001~_!=N\by\u00124";
        objectArray[437] = "L]\u0013|\u001e)\u000f[Cie+P~\u0016o\u0004>Q_\u007fh\u0006lX\u001e\u001f{\u0003-S$\u0014`^8\rD\u0007e\u001f37";
        objectArray[438] = "r4D/\u0010F}3Y<p\u023a\u0000a\r:\u0000P=>M;\u000f4";
        objectArray[439] = "\u00023\u0005{#\u001a\u000bx\u0005>O\u001d\u0005\u007f\u001f&#/S=C|rx\taO<?\u0016\nr\u000f9O";
        objectArray[440] = "n \r\u0006V@k.Pj\u03b7}bbLPR\u00031a\n\u0016";
        objectArray[441] = "\"]\u0003]+i+\u0016\u0003\u0018Ge)\u0000\u001d\u000b\u00100yQEg=q9\u0012\u0014\n#yp\u0002";
        objectArray[442] = "Y\bTb\"$^\u0019V3\u001b\u0006v&76p,\rZ\\1a.\\";
        objectArray[443] = "mg-\u0001MDd,-D!Cj+7\\Mq:gm\n!\u001f7;hC_^~l6]!";
        objectArray[444] = "Zx\u001d=;bS3\u001dxWe]4\u0007`;W\u000bv[:k\u0000Q*Wz'nR9\u0017\u007fW";
        objectArray[445] = "Y|\u0007<P\u001a\\rZP\u047f'U>FjTY\u0006=\u0000,";
        objectArray[446] = "\u0011u[b> \u001d$[?Ff\u001f3f\u000f-~I \fo>{\b+6?}v\u0002+\u000b`=w\rO";
        objectArray[447] = "5\ny>'F0\u0004$R\u02b2{9H8h#\u0005jK~.";
        objectArray[448] = "\"K\b\\9M$RFB`&\u01a0;\u0006^<\u001ex\u0001F\u0001?K";
        objectArray[449] = ")\u00194X/\u0004,\u0017i4\u025b9*\u0006qQ.\u00008]m\u000f";
        objectArray[450] = "\u001b;qp\u0013P\u0003m.=a\u0013d-xb\u0013\u0018^5.=^";
        objectArray[451] = "7l5y0\u0017by .%zvx$s'z2puye\u000bcz\"r[J5i5qf\u0015uh:\u0015";
        objectArray[452] = "\u000b8Kq\f\"\u001d>\u001fw28\u0010]F&\u000b1\u0000'Jc\\:";
        objectArray[453] = "\u0002$g\u001b\u001d4\u000eugFer\fbO\u0011\u0019h\u0006x\n\u001d\u00062\u000e$j\u000e\u0003s\u0005\u001ea\u0015^f[~r\u0010\u001fmauiM\n3\u0001fl\f\u0001\tQ%a\u0006\u00014\u000ee`\te";
        Object[] objectArray2 = objectArray;
        objectArray[454] = "V\u0003\u00046\u001d\"\t\u001f\u000fx\u0018M\u0014\b\u0001W\u00172o\u0004\u001f6\u0003=\u0001\u0007\fv\u0006M_^\u0016v\u001ap\u0000\u001e\u0017y~";
    }

    private static Class calcClass_433(long l, long l2) {
        Class<?> clazz = null;
        int n = ElytraFly.calcInt_562(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ElytraFly.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1299(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1300(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1301(long l, long l2) {
        int n = ElytraFly.calcInt_562(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ElytraFly.calcClass_433(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ElytraFly.calcClass_433(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ElytraFly.calcField_1299(clazz3, string2, clazz2)) != null) {
                    ElytraFly.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ElytraFly.calcField_1300(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ElytraFly.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ElytraFly.calcClass_433(252945660096242L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1299(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1300(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1301(long l, long l2) {
        int n = ElytraFly.calcInt_562(l, l2);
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
                clazz3 = ElytraFly.calcClass_433(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ElytraFly.calcClass_433(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ElytraFly.calcMethod_1299(clazz, string, clazz2, n2, classArray2)) != null) {
                        ElytraFly.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ElytraFly.calcClass_433(252945660096242L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ElytraFly.calcMethod_1300(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ElytraFly.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ElytraFly.calcClass_433(252945660096242L, 0L);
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

    private static MethodHandle calcMethodHandle_433(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'l' || c == 'a' || c == '\u00a2' || c == '\u00aa') {
                field = ElytraFly.calcField_1301(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ElytraFly.calcMethod_1301(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_562(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ElytraFly.calcMethodHandle_433(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_626(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElytraFly.class, "calcObject_561", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ElytraFly.class, "calcInt_561", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ElytraFly.class, "calcObject_562", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

