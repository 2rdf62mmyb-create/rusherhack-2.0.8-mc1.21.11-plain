/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.world.IMixinClientLevel;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.BlockStringsData;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.HolderUtil2;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.Mode21;
import org.rusherhack.client.impl.Mode29;
import org.rusherhack.client.impl.Mode33;
import org.rusherhack.client.impl.Mode42;
import org.rusherhack.client.impl.Mode52;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Nuker
extends ToggleableModule {
    private final Timer timer;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Float> numberSetting;
    private final ListSetting<Block> listSetting;
    private final NumberSetting<Integer> numberSetting_1;
    private final EnumSetting<Mode29> enumSetting;
    private BlockPos BlockPos;
    private final BooleanSetting booleanSetting_2;
    private final EnumSetting<Mode52> enumSetting_1;
    private final NumberSetting<Float> numberSetting_2;
    private final List<BlockPos> list;
    private Block Block;
    private final BooleanSetting booleanSetting_3;
    private final EnumSetting<Mode42> enumSetting_2;
    private final EnumSetting<Mode33> enumSetting_3;
    private final EnumSetting<Mode21> enumSetting_4;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        var2_2 = Nuker.longValue ^ 129145931137092L;
        var4_3 = FastBreak.getStringArray_12();
        v0 = var5_4 = this;
        v0.list.clear();
        v1 = var5_4;
        v2 = v1;
        v0.list.addAll(v1.getList());
        if (var4_3 == null) ** GOTO lbl13
        switch (((Mode33)v2.enumSetting_3.getValue()).ordinal()) {
            case 1: {
                v2 = var5_4;
lbl13:
                // 2 sources

                v3 = var1_1 = v2.list.iterator();
                while (v3.hasNext()) {
                    this = (BlockPos)var1_1.next();
                    v3 = var1_1;
                    var5_4.setclass_3965(new BlockHitResult(Vec3.method_24953((Vec3i)this), Direction.UP, (BlockPos)this, (boolean)(3 & 4)));
                }
                break;
            }
            case 0: {
                v4 = var5_4;
                v5 = v4;
                v6 = v4;
                if (var4_3 == null) ** GOTO lbl33
                if (!v5.timer.ticksPassed((Integer)v6.numberSetting_1.getValue())) ** GOTO lbl35
                v7 = var5_4;
                v5 = v7;
                v6 = v7;
lbl33:
                // 2 sources

                v6.BlockPos = v5.getclass_2338();
                v5.timer.reset();
lbl35:
                // 2 sources

                if (var5_4.BlockPos == null) ** GOTO lbl42
                var6_5 = Globals.Minecraft;
                var10_6 = var5_4.BlockPos;
                var9_7 = var6_5.level;
                v8 = ((LevelReader)var9_7).method_22347(var10_6);
                if (var4_3 == null) ** GOTO lbl47
                if (!v8) ** GOTO lbl44
lbl42:
                // 2 sources

                Globals.Minecraft.gameMode.method_2925();
                return;
lbl44:
                // 1 sources

                v9 = var5_4;
                if (var4_3 == null) ** GOTO lbl59
                v8 = (Boolean)v9.booleanSetting_1.getValue();
lbl47:
                // 2 sources

                if (v8) {
                    var1_1 = RusherHackAPI.getRotationManager();
                    v10 = var5_4;
                    var1_1.updateRotation(v10.BlockPos, ((Float)v10.numberSetting.getValue()).floatValue());
                    this = var1_1.getLookRaycast(var5_4.BlockPos);
                    if (this.method_17783() == HitResult.class_240.MISS) {
                        return;
                    }
                    var5_4.setclass_3965((BlockHitResult)this);
                    return;
                }
                v9 = var5_4;
lbl59:
                // 2 sources

                v9.setclass_3965(new BlockHitResult(Vec3.method_24953((Vec3i)var5_4.BlockPos), Direction.UP, var5_4.BlockPos, 3 >> 2));
            }
        }
    }

    public Nuker() {
        block5: {
            Object object;
            String[] stringArray;
            Nuker nuker;
            block6: {
                long l = longValue ^ 0x33C305BD49BL;
                nuker = this;
                String[] stringArray2 = FastBreak.getStringArray_12();
                long cfr_ignored_0 = 0x2DBA58E94D4413BFL ^ l;
                long cfr_ignored_1 = 0x5FC57B785E29D4AAL ^ l;
                super("Nuker", "Destroy blocks around you", ModuleCategory.WORLD);
                Nuker nuker2 = nuker;
                long cfr_ignored_2 = 0x10822EA61B761055L ^ l;
                nuker.enumSetting_3 = new EnumSetting<Mode33>("Mode", Mode33.SURVIVAL);
                Nuker nuker3 = nuker;
                long cfr_ignored_3 = 0x270B7E8C633FB23CL ^ l;
                nuker2.enumSetting_2 = new EnumSetting<Mode42>("Targeting", Mode42.SELECTIVE);
                Nuker nuker4 = nuker;
                long cfr_ignored_4 = 0x593EB1959891FF2FL ^ l;
                long cfr_ignored_5 = 0x681497D973ED6347L ^ l;
                nuker.listSetting = new BlockListSetting("Whitelist", "Configure Nuker Whitelist", new Block[3 & 4]).setVisibility(() -> {
                    long l = longValue ^ 0x5E7907AE18FAL;
                    return ((Mode42)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode42.WHITELIST);
                });
                Nuker nuker5 = nuker;
                long cfr_ignored_6 = 0xABB15167EDF20D7L ^ l;
                nuker5.enumSetting_4 = new EnumSetting<Mode21>("ClickType", Mode21.LEFT);
                Nuker nuker6 = nuker;
                long cfr_ignored_7 = 0x88E43958757F2FAL ^ l;
                nuker5.enumSetting = new EnumSetting<Mode29>("Break", Mode29.NORMAL).setVisibility(() -> {
                    long l = longValue ^ 0x10CFA8D125A9L;
                    return ((Mode21)((Object)((Object)this.enumSetting_4.getValue()))).equals((Object)Mode21.LEFT);
                });
                stringArray = stringArray2;
                Nuker nuker7 = nuker;
                Nuker nuker8 = nuker;
                Nuker nuker9 = nuker;
                long cfr_ignored_8 = 0x40E11EA93C120CBEL ^ l;
                nuker9.enumSetting_1 = new EnumSetting<Mode52>("Priority", Mode52.CLOSEST);
                Nuker nuker10 = nuker;
                long cfr_ignored_9 = 0x3026FCB55053744AL ^ l;
                nuker8.numberSetting_2 = new NumberSetting<Float>("Range", Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
                Nuker nuker11 = nuker;
                long cfr_ignored_10 = 0x798541438D27B736L ^ l;
                long cfr_ignored_11 = 0x996577FC91B4784L ^ l;
                nuker10.numberSetting_1 = new NumberSetting<Integer>("Delay", 2 ^ 3, 2 & 5, 20);
                Nuker nuker12 = nuker;
                long cfr_ignored_12 = 0x3A1AB3955D39B9BL ^ l;
                nuker8.booleanSetting_2 = new BooleanSetting("Strict", (2 ^ 3) != 0);
                Nuker nuker13 = nuker;
                long cfr_ignored_13 = 0x698692D47C27AD41L ^ l;
                nuker8.booleanSetting = new BooleanSetting("Flatten", (3 & 4) != 0);
                Nuker nuker14 = nuker;
                long cfr_ignored_14 = 0x2FCD299878F4775CL ^ l;
                nuker8.booleanSetting_1 = new BooleanSetting("Rotate", 3 >> 1);
                Nuker nuker15 = nuker;
                long cfr_ignored_15 = 0x5A04F77B12663090L ^ l;
                nuker8.numberSetting = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
                Nuker nuker16 = nuker;
                long cfr_ignored_16 = 0x1AF95E941713FF00L ^ l;
                nuker8.booleanSetting_3 = new BooleanSetting("Render", 3 >> 1);
                Nuker nuker17 = nuker;
                long cfr_ignored_17 = 0x45499D4C1DECF7E6L ^ l;
                long cfr_ignored_18 = 0x51C7157EE3D835AL ^ l;
                nuker8.colorSetting = new ColorSetting("Color", ColorUtils.transparency(Color.RED, 35));
                Nuker nuker18 = nuker;
                nuker7.timer = new Timer();
                Nuker nuker19 = nuker;
                nuker7.list = new ArrayList<BlockPos>();
                nuker7.BlockPos = null;
                long cfr_ignored_19 = 0x5DDA13BE2D11819CL ^ l;
                Nuker nuker20 = nuker;
                JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(nuker20, "isActive", () -> {
                    long l = longValue ^ 0x7251D2DD4985L;
                    String[] stringArray = FastBreak.getStringArray_12();
                    int n = this.isToggled();
                    if (stringArray == null) return n != 0;
                    if (n != 0) {
                        n = this.list.isEmpty();
                        if (stringArray == null) return n != 0;
                        if (n == 0) {
                            n = 2 ^ 3;
                            return n != 0;
                        }
                    }
                    n = 0;
                    return n != 0;
                });
                Setting[] settingArray = new Setting[5 >> 2];
                settingArray[2 & 5] = nuker.numberSetting;
                nuker.booleanSetting_1.addSubSettings(settingArray);
                Setting[] settingArray2 = new Setting[2 ^ 3];
                settingArray2[2 & 5] = nuker.colorSetting;
                nuker.booleanSetting_3.addSubSettings(settingArray2);
                long cfr_ignored_20 = 0x7086AB331FB487FEL ^ l;
                Setting[] settingArray3 = new Setting[12];
                settingArray3[5 >> 3] = nuker.enumSetting_3;
                settingArray3[2 ^ 3] = nuker.enumSetting_2;
                settingArray3[2] = nuker.listSetting;
                settingArray3[3] = nuker.enumSetting_4;
                settingArray3[4] = nuker.enumSetting;
                settingArray3[5] = nuker.enumSetting_1;
                long cfr_ignored_21 = 0x24CA89A77BA57121L ^ l;
                settingArray3[6] = nuker.numberSetting_2;
                long cfr_ignored_22 = 0x7A90D67A2734A03FL ^ l;
                settingArray3[7] = nuker.numberSetting_1;
                long cfr_ignored_23 = 0x7D13D03B5DACD212L ^ l;
                settingArray3[8] = nuker.booleanSetting_2;
                long cfr_ignored_24 = 0x5C1AFE9272A1C0A9L ^ l;
                settingArray3[9] = nuker.booleanSetting;
                long cfr_ignored_25 = 0x129EE0D2996751C2L ^ l;
                settingArray3[10] = nuker.booleanSetting_1;
                long cfr_ignored_26 = 0x11D0D462BDCFB0F2L ^ l;
                settingArray3[11] = nuker.booleanSetting_3;
                nuker.registerSettings(settingArray3);
                long cfr_ignored_27 = 0x4746497A645AAA62L ^ l;
                long cfr_ignored_28 = 0x24B652E343F06B87L ^ l;
                object = this = new HolderUtil2("nuker", "whitelist");
                if (stringArray == null) break block6;
                if (!((Configuration)object).getFile().exists()) break block5;
                Object object2 = this;
                object = object2;
                ((JsonConfiguration)object2).read((ISerializable<?>)object2);
            }
            Object object3 = this = ((JsonArrayUtil2)object).getList().iterator();
            while (object3.hasNext()) {
                BlockStringsData blockStringsData = (BlockStringsData)this.next();
                if (stringArray != null) {
                    object3 = this;
                    nuker.listSetting.add(blockStringsData.getclass_2248());
                    continue;
                }
                break block5;
            }
            JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(nuker.listSetting);
        }
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        block6: {
            String[] stringArray;
            block9: {
                block8: {
                    boolean bl;
                    block7: {
                        long l = longValue ^ 0x605625A1860AL;
                        stringArray = FastBreak.getStringArray_12();
                        Nuker nuker = iterator;
                        Iterator<BlockPos> iterator = object;
                        object = nuker;
                        bl = (Boolean)((Nuker)object).booleanSetting_3.getValue();
                        if (stringArray == null) break block7;
                        if (!bl) break block8;
                        bl = ((Nuker)object).list.isEmpty();
                    }
                    if (!bl) break block9;
                }
                return;
            }
            IRenderer3D iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
            iRenderer3D.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
            Iterator<BlockPos> iterator = iterator = ((Nuker)object).list.iterator();
            while (iterator.hasNext()) {
                BlockPos class_23382 = iterator.next();
                if (stringArray != null) {
                    iterator = iterator;
                    BlockPos class_23383 = class_23382;
                    iRenderer3D.drawBox(class_23383, class_23383.equals((Object)((Nuker)object).BlockPos), 5 >> 2, ((Nuker)object).colorSetting.getValueRGB());
                    continue;
                }
                break block6;
            }
            iRenderer3D.end();
        }
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x3448F41F69D8L;
        Nuker nuker = this;
        nuker.BlockPos = null;
        nuker.Block = null;
    }

    private List<BlockPos> getList() {
        long l = longValue ^ 0x33F0F5EC3E39L;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        return WorldUtils.getSphere((Vec3i)((Entity)class_7462).method_24515(), ((Float)this.numberSetting_2.getValue()).floatValue(), this::lambda$getTargetBlocks$3);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private BlockPos getclass_2338() {
        block20: {
            var1_1 = Nuker.longValue ^ 33583828574769L;
            var4_2 = this;
            var7_3 = null;
            var3_4 = FastBreak.getStringArray_12();
            var8_5 = 999.0f;
            var6_6 = var4_2.list.iterator();
            block5: while (true) {
                v0 = var6_6;
                while (v0.hasNext()) {
                    block22: {
                        block21: {
                            this = var6_6.next();
                            var18_14 = Globals.Minecraft;
                            var22_16 = this;
                            var21_15 = var18_14.level;
                            var9_9 = ((Level)var21_15).method_8320((BlockPos)var22_16);
                            var5_7 = ((BlockBehaviour.class_4971)var9_9).method_26204();
                            v1 = var7_3;
                            if (var3_4 == null) break block20;
                            if (var3_4 == null) break block21;
                            if (v1 != null) break block22;
                            v2 = this;
                        }
                        var7_3 = v2;
                        v0 = var6_6;
                        continue;
                    }
                    v3 = FastBreak.fastBreak.isToggled();
                    if (var3_4 != null) {
                        if (v3 != 0) {
                            v3 = FastBreak.fastBreak.calcBool_57((BlockPos)this);
                            if (var3_4 != null) {
                                if (v3 != 0) continue block5;
                                v3 = (int)FastBreak.fastBreak.calcBool_59((BlockPos)this);
                            }
                            if (var3_4 != null) {
                                if (v3 != 0) {
                                    v0 = var6_6;
                                    continue;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            v3 = ((Mode52)var4_2.enumSetting_1.getValue()).ordinal();
                        }
                    }
                    switch (v3 ? 1 : 0) {
                        case 0: {
                            v4 = this.equals(var4_2.BlockPos);
                            if (var3_4 != null) {
                                if (v4 != 0) {
                                    var7_3 = this;
                                    continue block5;
                                }
                                cfr_temp_0 = Vec3Util.calcFloat_5((Vec3i)var7_3) - Vec3Util.calcFloat_5((Vec3i)var7_3);
                                v4 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
                            }
                            if (v4 >= 0) continue block5;
                            var7_3 = this;
                            if (var3_4 != null) continue block5;
                        }
                        case 1: {
                            v5 = this;
                            if (var3_4 != null) {
                                if (v5.method_10264() <= var7_3.method_10264()) continue block5;
                                v5 = this;
                            }
                            var7_3 = v5;
                            continue block5;
                        }
                        case 2: {
                            var12_10 = var5_7;
                            var25_17 = Globals.Minecraft;
                            var17_13 = this;
                            var16_12 = var25_17.level;
                            var15_11 = var12_10.method_9564();
                            v6 = ((BlockBehaviour.class_4971)var15_11).method_26214((BlockGetter)var16_12, (BlockPos)var17_13);
                            if (var3_4 == null) break;
                            if (!(v6 < var8_5)) continue block5;
                            var7_3 = this;
                            v6 = var8_5 = var5_8;
                        }
                    }
                    if (var3_4 == null) break block5;
                    continue block5;
                }
                break;
            }
            v1 = var7_3;
        }
        return v1;
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x140293F25A83L;
        Nuker nuker = object2;
        Object object2 = object;
        object = nuker;
        ((Nuker)object).Block = null;
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x3C581FF68ACBL;
        return this.enumSetting_3.getDisplayValue();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private /* synthetic */ boolean lambda$getTargetBlocks$3(BlockPos var1_1) {
        block32: {
            block33: {
                block31: {
                    block29: {
                        block30: {
                            block27: {
                                block28: {
                                    var2_2 = Nuker.longValue ^ 90192293682154L;
                                    var4_3 = FastBreak.getStringArray_12();
                                    v0 = this;
                                    this = var1_1 /* !! */ ;
                                    var1_1 /* !! */  = v0;
                                    var27_4 = Globals.Minecraft;
                                    var31_5 = this;
                                    var30_6 = var27_4.level;
                                    var7_8 = var5_7 = ((Level)var30_6).method_8320((BlockPos)var31_5);
                                    var6_9 = ((BlockBehaviour.class_4971)var7_8).method_26204();
                                    var10_10 = var5_7;
                                    v1 = ((BlockBehaviour.class_4971)var10_10).method_26215();
                                    if (var4_3 == null) break block27;
                                    if (v1) break block28;
                                    v1 = var6_9 instanceof LiquidBlock;
                                    if (var4_3 == null) break block27;
                                    if (v1) break block28;
                                    var34_11 = Globals.Minecraft;
                                    var15_12 = this;
                                    var14_13 = var34_11.level;
                                    var13_14 = var5_7;
                                    v2 = ((BlockBehaviour.class_4971)var13_14).method_26218((BlockGetter)var14_13, (BlockPos)var15_12).method_1110();
                                    if (var4_3 == null) break block29;
                                    if (v2 == 0) break block30;
                                }
                                v1 = false;
                            }
                            return v1;
                        }
                        v2 = ((Boolean)var1_1 /* !! */ .booleanSetting_2.getValue()).booleanValue();
                    }
                    if (var4_3 != null) {
                        if (v2 != 0) {
                            v2 = BlockHitResultUtil.calcBool_182((BlockPos)this);
                            if (var4_3 != null) {
                                if (v2 != 0) {
                                    return (boolean)(2 & 5);
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            v2 = ((Mode42)var1_1 /* !! */ .enumSetting_2.getValue()).equals((Object)Mode42.SELECTIVE);
                        }
                    }
                    if (var4_3 != null) {
                        if (v2 != 0) {
                            v2 = var6_9.equals(var1_1 /* !! */ .Block);
                            if (var4_3 != null) {
                                if (v2 == 0) {
                                    return 3 >> 2;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            v2 = ((Mode42)var1_1 /* !! */ .enumSetting_2.getValue()).equals((Object)Mode42.WHITELIST);
                        }
                    }
                    if (var4_3 == null) break block31;
                    if (v2 == 0) break block32;
                    v2 = var1_1 /* !! */ .listSetting.contains(var6_9);
                }
                if (var4_3 == null) break block33;
                if (v2 != 0) break block32;
                v2 = 5 >> 3;
            }
            return (boolean)v2;
        }
        v3 /* !! */  = Globals.Minecraft.gameMode.method_2920();
        if (var4_3 == null) ** GOTO lbl82
        if (v3 /* !! */  == GameType.SURVIVAL) {
            var37_15 = Globals.Minecraft;
            var20_16 = this;
            var19_17 = var37_15.level;
            var18_18 = var5_7;
            cfr_temp_0 = ((BlockBehaviour.class_4971)var18_18).method_26214((BlockGetter)var19_17, (BlockPos)var20_16) - 0.0f;
            v4 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
            if (var4_3 != null) {
                if (v4 < 0) {
                    return (boolean)(3 ^ 3);
                } else {
                    ** GOTO lbl-1000
                }
            }
        } else lbl-1000:
        // 3 sources

        {
            v3 /* !! */  = var1_1 /* !! */ .booleanSetting.getValue();
lbl82:
            // 2 sources

            v4 = ((Boolean)v3 /* !! */ ).booleanValue();
        }
        if (var4_3 != null) {
            if (v4 != 0) {
                var23_19 = Globals.Minecraft;
                var26_20 = var23_19.player;
                cfr_temp_1 = (double)this.method_10264() - ((Entity)var26_20).method_23318();
                v4 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                if (var4_3 != null) {
                    if (v4 < 0) {
                        return (boolean)(2 & 5);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v4 = 1;
            }
        }
        return (boolean)v4;
    }

    @Subscribe
    private void setEventMouseKey(EventMouse$Key object) {
        block10: {
            HitResult ItemParticleOption;
            long l;
            block9: {
                HitResult KelpBlock;
                String[] stringArray;
                block8: {
                    block6: {
                        Object object2;
                        block7: {
                            int n;
                            block5: {
                                l = longValue ^ 0x56D4CBC97B6EL;
                                stringArray = FastBreak.getStringArray_12();
                                Nuker nuker = object3;
                                Object object3 = object;
                                object = nuker;
                                n = ((EventMouse$Key)object3).getButton();
                                if (stringArray == null) break block5;
                                if (n != 0) break block6;
                                object2 = object3;
                                if (stringArray == null) break block7;
                                n = ((EventMouse$Key)object2).getAction();
                            }
                            if (n != (3 & 5)) break block6;
                            object2 = ((Nuker)object).enumSetting_2.getValue();
                        }
                        if (object2 == Mode42.SELECTIVE) break block8;
                    }
                    return;
                }
                ItemParticleOption = KelpBlock = Globals.Minecraft.hitResult;
                if (stringArray == null) break block9;
                if (!(ItemParticleOption instanceof BlockHitResult)) break block10;
                ItemParticleOption = KelpBlock;
            }
            if ((object3 = (BlockHitResult)ItemParticleOption).method_17783() == HitResult.class_240.BLOCK) {
                Minecraft class_3102 = Globals.Minecraft;
                BlockPos class_23382 = object3.method_17777();
                ClientLevel NarrationElementOutput = class_3102.level;
                BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23382);
                ((Nuker)object).Block = ((BlockBehaviour.class_4971)class_26802).method_26204();
                Object object4 = object;
                long cfr_ignored_0 = 0x31250E877A65EC75L ^ l;
                ((Module)object4).sendNotification(NotificationType.INFO, "Set Nuker selective block to " + ((Nuker)object4).Block.method_9518().getString(), object.hashCode());
            }
        }
    }

    private void setclass_3965(BlockHitResult class_39652) {
        long l = longValue ^ 0x26321330B83L;
        String[] stringArray = FastBreak.getStringArray_12();
        Nuker nuker = this;
        if (stringArray != null) {
            switch (((Mode21)((Object)nuker.enumSetting_4.getValue())).ordinal()) {
                case 0: {
                    BlockHitResult class_39653 = class_39652;
                    BlockPos class_23382 = class_39653.method_17777();
                    Direction class_23502 = class_39653.method_17780();
                    switch (((Mode29)((Object)nuker.enumSetting.getValue())).ordinal()) {
                        case 0: {
                            Globals.Minecraft.gameMode.method_2902(class_23382, class_23502);
                            if (stringArray != null) break;
                        }
                        case 1: {
                            Minecraft class_3102 = Globals.Minecraft;
                            Nuker nuker2 = this = ((IMixinClientLevel)class_3102.level).invokeGetBlockStatePredictionHandler();
                            int n = nuker2.method_41937().method_41942();
                            nuker2.close();
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer class_7462 = MonsterRoomFeature.player;
                            ServerboundPlayerActionPacket class_28462 = new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.class_2847.START_DESTROY_BLOCK, class_23382, class_23502, n);
                            ClientPacketListener TrapezoidHeight = class_7462.connection;
                            ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28462);
                            Minecraft SaveAllCommand = Globals.Minecraft;
                            LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                            ServerboundPlayerActionPacket class_28463 = new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.class_2847.STOP_DESTROY_BLOCK, class_23382, class_23502, n);
                            ClientPacketListener VeryBiasedToBottomHeight = ChatTypeDecoration.connection;
                            ((ClientCommonPacketListenerImpl)VeryBiasedToBottomHeight).method_52787((Packet)class_28463);
                            nuker.BlockPos = null;
                        }
                    }
                    break;
                }
                case 1: {
                    Minecraft class_3105 = Globals.Minecraft;
                    BlockHitResult class_39654 = class_39652;
                    InteractionHand class_12682 = InteractionHand.MAIN_HAND;
                    LocalPlayer class_7464 = class_3105.player;
                    MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
                    class_6362.method_2896(class_7464, class_12682, class_39654);
                    nuker.BlockPos = null;
                }
            }
            Minecraft SaveOffCommand = Globals.Minecraft;
            InteractionHand class_12683 = InteractionHand.MAIN_HAND;
            LocalPlayer class_7465 = SaveOffCommand.player;
            class_7465.method_6104(class_12683);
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
                        Nuker.longValue = VectorUtil.calcUtil3_2(-6972095054680569836L, -2181843013496408127L, MethodHandles.lookup().lookupClass()).calcLong_10(80969090052337L);
                        Nuker.listOfObject = new Object[222];
                        Nuker.listOfString_2 = new String[222];
                        Nuker.doVoid_644();
                        Nuker.map = new HashMap<K, V>(13);
                        var11 = Nuker.longValue ^ 90294736969880L;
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
                        var17_5 = "x\u000fL\u009c\u00a5\u00b4\u0002\u00fd\u0088N\u00dfhM<e\u00ee\u0010\u00b2\u00fd\u00ec\u0096\u009aZ\u00eb\u00d6\u0086e\u0013\u0005J\u00a9\u00af\u009b8\u00a7\f\u00d0\u000b\u00d4\u00d7\u00ea\u00a5\u00b0]\u00acsb\u0004\u00bf\u00d2\u008f\\-\u001a\u00ad2\u00b0\u00b1\u0016\u00a9\u00bf\u00bd\u00bf\u00fa\u00dd\u0001\u00cc\u00d5B'\u00be5\u00d3l\u00d4`_\u008dH'\u0093\u00fcx\u00f4#\u00ca8T\u00fd\u0081\u0010\u00c1\u00e2:\u00bfM\u00c3\f\u0089Q\u0096c\u00a7H6#O \u000e\u00dc\u0081:\u00ae\u008c\u00d2\u00dbL+\u00a4\u00ad\u00d6~\u00b6\u0096\u00117U7\u0013C9\u00e9\u00dc/\b\u00b2QR:\u0010\u0010]\u00a0\u0000N\u00dd\u009dH\u00f7\u00b8\u00f0c\\5\u00cb\u00fc]8\u00d1\u00b8.\u00ec\u00ef\u0098'vi\u00a4\u00aa\u00a7j\u001f\u00bf\u00c4\u0095\u0086D\u00a6\u001f\u00b0\u0015/\u00f8\u001a\u00f2\u00d7\u00bb\u0083c\u00bdx\u00db/pe'k7t\u000f\u0006\u001e\u00e8\u007f jO\u0005\u001e\u00d7C\u00bc\u00e8\u00b5\u0010y\u00b5\u0019B\u00da\u00f9\\\u009a<\u00c4\u009a9JP\u00ea\u00b9 J2\u00e0}r<fF\u00d8\u00da2\u0003f\u00d5\u00c6\u00f7~4\u008dq1k.\u00e6\u00ba \u0017\u00fa\u00b9\u00da^l E\u008c\u00fb\u00aaC]\u0010O\u00a4\u00b524n\u00d8\u00eb|\u0098\u000e\u00bdt\u00c7B4\u00ff\u00a6\u009f\u00d9\u00e6\u0018\u00e8O9\u00105A\u00d3\u001bu\u0095Q\u00c6\u00b1\u00cc\u00a2\u0086\u00b1\u0087M\u00f0\u0010=p\u00f1\u00fa\u00f5\u0018\u00ef\u00cd\\\u0019\u008b\u00cd\u00e3^Mg\u0010\u00e3\u00f0W9R^\u00ed\u0087\u00fd \u001c\u00ae\u0089\u009ac\u00b70\u0090$\u00c2A\u0018\u0007\u00e3\u00b0vK7F\u00f9\u00a9\u00b6\u00bd\u0093\u008c\u00d3\u00e9\u0086\u00d4i\u00ad\u00d6\u00fc\u00fdPo)\u00e7}\u00aa\u00d6\u00ecW\u00ca\u00c5\u00b5\u001a\u00f1\u00b4Nx{L-\u00bd\u0018\u00bfD\u0097\u00b5t0\u00a7\u00fbr\u00fd\u00b8\u00e8\u00ed\u00b8 %m\u0095\u00c1l\u00de\u0003>\u0093\u0018\u00e3\u00a0\u00f9\u00fe\u00f3Z+G\u00fc\u00d9nqA\u0099\u0087\u00cf\u0019\u001f\u00e6\u00a4y\u00den\u00c2\u0010\u00fe\u0092\u00ac\u00d2o_a\u0006S\u00c2[\u0082\u00deY\u00f0\u0085 ]*o\u001a\u00ef\u009ar\u008c\u0006\u00d7\u00f7\u00a6\u0019M\u00bb\u0004\u00ec\u0097g\u00e3#-y\u00b0@\u00e0\u00e9\u00db\u00b2,{6\u0010\u00e6\u00fa\u00e5L\u0003\u00a1\u00da\u00d0\u0099\u00e1\u00b75\u0098\u0097f\u00cf";
                        var19_6 = "x\u000fL\u009c\u00a5\u00b4\u0002\u00fd\u0088N\u00dfhM<e\u00ee\u0010\u00b2\u00fd\u00ec\u0096\u009aZ\u00eb\u00d6\u0086e\u0013\u0005J\u00a9\u00af\u009b8\u00a7\f\u00d0\u000b\u00d4\u00d7\u00ea\u00a5\u00b0]\u00acsb\u0004\u00bf\u00d2\u008f\\-\u001a\u00ad2\u00b0\u00b1\u0016\u00a9\u00bf\u00bd\u00bf\u00fa\u00dd\u0001\u00cc\u00d5B'\u00be5\u00d3l\u00d4`_\u008dH'\u0093\u00fcx\u00f4#\u00ca8T\u00fd\u0081\u0010\u00c1\u00e2:\u00bfM\u00c3\f\u0089Q\u0096c\u00a7H6#O \u000e\u00dc\u0081:\u00ae\u008c\u00d2\u00dbL+\u00a4\u00ad\u00d6~\u00b6\u0096\u00117U7\u0013C9\u00e9\u00dc/\b\u00b2QR:\u0010\u0010]\u00a0\u0000N\u00dd\u009dH\u00f7\u00b8\u00f0c\\5\u00cb\u00fc]8\u00d1\u00b8.\u00ec\u00ef\u0098'vi\u00a4\u00aa\u00a7j\u001f\u00bf\u00c4\u0095\u0086D\u00a6\u001f\u00b0\u0015/\u00f8\u001a\u00f2\u00d7\u00bb\u0083c\u00bdx\u00db/pe'k7t\u000f\u0006\u001e\u00e8\u007f jO\u0005\u001e\u00d7C\u00bc\u00e8\u00b5\u0010y\u00b5\u0019B\u00da\u00f9\\\u009a<\u00c4\u009a9JP\u00ea\u00b9 J2\u00e0}r<fF\u00d8\u00da2\u0003f\u00d5\u00c6\u00f7~4\u008dq1k.\u00e6\u00ba \u0017\u00fa\u00b9\u00da^l E\u008c\u00fb\u00aaC]\u0010O\u00a4\u00b524n\u00d8\u00eb|\u0098\u000e\u00bdt\u00c7B4\u00ff\u00a6\u009f\u00d9\u00e6\u0018\u00e8O9\u00105A\u00d3\u001bu\u0095Q\u00c6\u00b1\u00cc\u00a2\u0086\u00b1\u0087M\u00f0\u0010=p\u00f1\u00fa\u00f5\u0018\u00ef\u00cd\\\u0019\u008b\u00cd\u00e3^Mg\u0010\u00e3\u00f0W9R^\u00ed\u0087\u00fd \u001c\u00ae\u0089\u009ac\u00b70\u0090$\u00c2A\u0018\u0007\u00e3\u00b0vK7F\u00f9\u00a9\u00b6\u00bd\u0093\u008c\u00d3\u00e9\u0086\u00d4i\u00ad\u00d6\u00fc\u00fdPo)\u00e7}\u00aa\u00d6\u00ecW\u00ca\u00c5\u00b5\u001a\u00f1\u00b4Nx{L-\u00bd\u0018\u00bfD\u0097\u00b5t0\u00a7\u00fbr\u00fd\u00b8\u00e8\u00ed\u00b8 %m\u0095\u00c1l\u00de\u0003>\u0093\u0018\u00e3\u00a0\u00f9\u00fe\u00f3Z+G\u00fc\u00d9nqA\u0099\u0087\u00cf\u0019\u001f\u00e6\u00a4y\u00den\u00c2\u0010\u00fe\u0092\u00ac\u00d2o_a\u0006S\u00c2[\u0082\u00deY\u00f0\u0085 ]*o\u001a\u00ef\u009ar\u008c\u0006\u00d7\u00f7\u00a6\u0019M\u00bb\u0004\u00ec\u0097g\u00e3#-y\u00b0@\u00e0\u00e9\u00db\u00b2,{6\u0010\u00e6\u00fa\u00e5L\u0003\u00a1\u00da\u00d0\u0099\u00e1\u00b75\u0098\u0097f\u00cf".length();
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
                            var20_3[var18_4++] = Nuker.calcString_553(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "1\u00b7\u00f8\u00b8\u0003\f\u00ca\u00ca=\u00d1\u00aa\u00b8\u001c\u00a3m\u00b1\u0010\u00f3d\u000b\u00f3\u00ab/\u008d>\u00c6\u00c7P\u0089\u00e5\u00a8\u00d5\u00d1";
                            var19_6 = "1\u00b7\u00f8\u00b8\u0003\f\u00ca\u00ca=\u00d1\u00aa\u00b8\u001c\u00a3m\u00b1\u0010\u00f3d\u000b\u00f3\u00ab/\u008d>\u00c6\u00c7P\u0089\u00e5\u00a8\u00d5\u00d1".length();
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
                            var20_3[var18_4++] = Nuker.calcString_553(var21_9).intern();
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
                Nuker.listOfString = var20_3;
                Nuker.listOfString_1 = new String[21];
                Nuker.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00bd\u00c6\u008c*<\u00d3\u00d6:\u007f\u00b3\u0084\u0005\u0098(\\I\u00d6a\u00dc\u00bbSZ\b\u00ec\u00fcz7\u00fc=\u00f6\u00ee\u008eo\u00c4\u00a39\u0089;\u00f8#^\u00e2\u00b6b\u00ce^\r\u00e9\f\u00f0P\u00e6qe$\u00e3";
                var5_15 = "\u00bd\u00c6\u008c*<\u00d3\u00d6:\u007f\u00b3\u0084\u0005\u0098(\\I\u00d6a\u00dc\u00bbSZ\b\u00ec\u00fcz7\u00fc=\u00f6\u00ee\u008eo\u00c4\u00a39\u0089;\u00f8#^\u00e2\u00b6b\u00ce^\r\u00e9\f\u00f0P\u00e6qe$\u00e3".length();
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
                    var4_14 = "Y\u00b3\u00f3\u0019\u0007\u000e\u00fc\u00d4^\u00fd\u008e>\u0002v\u00c1\u00cb";
                    var5_15 = "Y\u00b3\u00f3\u0019\u0007\u000e\u00fc\u00d4^\u00fd\u008e>\u0002v\u00c1\u00cb".length();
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
        Nuker.listOfLong = var6_12;
        Nuker.listOfInteger = new Integer[9];
        Nuker.listOfString[4] = "\u00d25\u00af\u00ba\u009a\u00dep\u00fe\u00d1\u00ec\u00ac\u00a8a\u00c2\u00a9-";
        Nuker.listOfString[5] = "\u00c7\u00bd;\u00e2\u008c\u00ccgI";
        Nuker.listOfString[11] = "t\u008ai\u00fa\u00ed\u00ac\u0082\u00d0";
        Nuker.listOfString[17] = "\u00db\u0082\u00e63\u00a4\u00c1\u00c5Az!\u00f8?c\u00bbA\u00cf";
        Nuker.listOfString[20] = "\u00c5Be\u00f3\u0084\u008e2l";
        Nuker.listOfString_2[2] = "java/lang/Integer";
        Nuker.listOfString_2[14] = "java/lang/Void";
        Nuker.listOfString_2[24] = "java/lang/Boolean";
        Nuker.listOfString_2[39] = "java/lang/Float";
        Nuker.listOfString_2[60] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_294(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_553(byte[] byArray) {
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

    private static String calcString_554(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x686F;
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
            Nuker.listOfString_1[n2] = Nuker.calcString_553(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_762(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Nuker.calcString_554(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_858(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_766(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x43A3;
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
            Nuker.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_767(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Nuker.calcInt_766(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_859(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_768(long l, long l2) {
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
            case 0 -> 44;
            case 1 -> 47;
            case 2 -> 16;
            case 3 -> 45;
            case 4 -> 31;
            case 5 -> 54;
            case 6 -> 6;
            case 7 -> 51;
            case 8 -> 56;
            case 9 -> 29;
            case 10 -> 24;
            case 11 -> 55;
            case 12 -> 13;
            case 13 -> 34;
            case 14 -> 4;
            case 15 -> 2;
            case 16 -> 49;
            case 17 -> 26;
            case 18 -> 37;
            case 19 -> 43;
            case 20 -> 60;
            case 21 -> 58;
            case 22 -> 35;
            case 23 -> 32;
            case 24 -> 12;
            case 25 -> 46;
            case 26 -> 57;
            case 27 -> 38;
            case 28 -> 36;
            case 29 -> 52;
            case 30 -> 53;
            case 31 -> 0;
            case 32 -> 28;
            case 33 -> 5;
            case 34 -> 25;
            case 35 -> 50;
            case 36 -> 61;
            case 37 -> 42;
            case 38 -> 48;
            case 39 -> 18;
            case 40 -> 59;
            case 41 -> 39;
            case 42 -> 33;
            case 43 -> 27;
            case 44 -> 9;
            case 45 -> 15;
            case 46 -> 8;
            case 47 -> 3;
            case 48 -> 19;
            case 49 -> 62;
            case 50 -> 17;
            case 51 -> 40;
            case 52 -> 23;
            case 53 -> 63;
            case 54 -> 22;
            case 55 -> 30;
            case 56 -> 20;
            case 57 -> 7;
            case 58 -> 14;
            case 59 -> 21;
            case 60 -> 1;
            case 61 -> 41;
            case 62 -> 10;
            default -> 11;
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
        Nuker.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_644() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "bm6h\r\u0017bm!4\u0001\u0018x&!*\u0001\r\u007fWp~TH(k.'\u0013\rS:zrW";
        objectArray[1] = "Q\nf\t\u0010[M\u0010dU\nO]\u0013/D\u000eG[\u0016u\t\u000bCN\u0014/\u0217";
        objectArray[2] = Integer.TYPE;
        Nuker.listOfString_2[2] = "java/lang/Integer";
        objectArray[3] = "H>*9[\u0017T$(eA\u0003D'ctE\u000bB\"99H\u0012Nb,tJ\u0007T?\"eZLP#?{MLn\u0001$o@\fd $rG\u0016k);rE";
        objectArray[4] = "^\u0003\u001f5kH^\u0003\bigGDH\bwgRC9\\)6\u0013";
        objectArray[5] = "Y%ei\u0005 Y%r5\t/Cnr+\t:D\u001f\"vX";
        objectArray[6] = "\u001fQe'\u0002/\u001fQr{\u000e \u0005\u001are\u000e5\u0002k&=Y";
        objectArray[7] = "{cu\u000f\u0004}gywS\u001eiwz<B\u001aaq\u007ff\u000f\u001fed}<\u0263";
        objectArray[8] = "\u000eH;\u0000m\u0000\u0012R9\\w\u0014\u0002QrMp\u0007\u0004\u0014/Kk\u0001\bT;\u0000Z\u001b\u0014W\u000fKk\u0001\bT;";
        objectArray[9] = "\u0013v~>j]\u000fl|bpI\u001fo7swZ\u0019*jul\\\u0015j~>KM\bpp~\u007f";
        objectArray[10] = "`\\\u001e]D-kS\u000f\u0012%#`X\u000bH";
        objectArray[11] = "b^b3\"Xb^uo.Wx\u0015uq.B\u007fd .y";
        objectArray[12] = "c.\"Jz\tc.5\u0016v\u0006ye5\bv\u0013~\u0014`W/";
        objectArray[13] = "J;PB\u0005YJ;G\u001e\tVPpG\u0000\tCW\u0001\u0015^^\b";
        objectArray[14] = Void.TYPE;
        Nuker.listOfString_2[14] = "java/lang/Void";
        objectArray[15] = "?M\u0019y!V?M\u000e%-Y%\u0006\u000e;-L\"w^nz\n";
        objectArray[16] = "\u00144xxD^\u00144o$HQ\u000e\u007fo:HD\t\u000e=d\u001f\u000e";
        objectArray[17] = "FPHFSPFP_\u001a__\\\u001b_\u0004_J[j\r]\u000f";
        objectArray[18] = "JIsC(4JId\u001f$;P\u0002d\u0001$.Ws1^q";
        objectArray[19] = "<\u0013i\n\f\u0005<\u0013~V\u0000\n&X~H\u0000\u001f!)/\u0011XZ";
        objectArray[20] = "\u0014\u0006R\u0005n!\b\u001cPYt5\u0018\u001f\u001bHp=\u001e\u001aA\u0005u9\u000b\u0018\u001b\u01bb";
        objectArray[21] = "d`2HA\u001b\u0011@9GPTlX*@Y\u001d\u0004";
        objectArray[22] = "\u0014j[c\u00189\u0014jL?\u00146\u000e!L!\u0014#\tP\u001d~@`";
        objectArray[23] = "|/\fX4S|/\u001b\u00048\\fd\u001b\u001a8Ia\u0015JEj\u0002";
        objectArray[24] = Boolean.TYPE;
        Nuker.listOfString_2[24] = "java/lang/Boolean";
        objectArray[25] = "3V\u001a/`\u000f/L\u0018sz\u001b?OSb~\u00139J\t/{\u0017,HS\u0240";
        objectArray[26] = "\u001e_i\u0006;F\u0002EkZ!R\u0012F K%Z\u0014Cz\u0006(C\u0018\u0003ID&Q\u0010A}";
        objectArray[27] = "m\u001ae2rRm\u001arn~]wQrp~Hp #/&\u001f`\u0013pold1K!";
        objectArray[28] = ":gJ}jv&}H!pb6~\u00030wq0;X'qo&;y:uf'";
        objectArray[29] = "1\u0005g\u0018\u007f!/\r}W\u001d=(\u0010";
        objectArray[30] = "I\u0011C\u001f^eW\u0019YP9dF\u0002T\n\u001fb";
        objectArray[31] = "t{IRP#haK\u000eJ7xb\u0000\u001fM$~']\u0019V\"rgIRl#vkK\u000eq3o}G\u0012E";
        objectArray[32] = "%^\u001a-\u001c`.Q\u000bb{b;Z\u000b)@";
        objectArray[33] = "\u0018\tM\u0014\u001eV\u0013\u0006\\[rU\u001d\u0004^\u0014^";
        objectArray[34] = "|)\u0007~6ab!\u001d1[{z$\u0014|l}y&";
        objectArray[35] = "\u0002\u001d >Pw\u001e\u0007\"bJc\u000e\u0004isNk\b\u00013>Cr\u0004A\u0015eQj\b\u001d\u000fqAi,?\u000e";
        objectArray[36] = "aJ\u00127-\u000f}P\u0010k7\u001bmS[z3\u0013kV\u00017>\ng\u0016\u0006`,\u000ekU[P\r\u0015zY\u0001p0\u0014CY\u001bx8\u001f|";
        objectArray[37] = "!X0!-\u000b!X'}!\u0004;\u0013'c!\u0011<bv;s";
        objectArray[38] = "3t7\u0007D<3t [H3)? EH&.Nq\u001a\u0011g";
        objectArray[39] = Float.TYPE;
        Nuker.listOfString_2[39] = "java/lang/Float";
        objectArray[40] = "@p\u0012 <TK\u007f\u0003oTTEp\u0010";
        objectArray[41] = "1\u00004_z\u0017-\u001a6\u0003`\u0003=\u0019}\u0012g\u0010;\\ \u0014|\u00167\u001c4_J\r1\u001e6\u0010f1;\u0006'\u0018f\u0005";
        objectArray[42] = ")Gm(\bm5]ot\u0012y%^$e\u0016q#[~(\u0013u6Y$\u03b6";
        objectArray[43] = "L7)|T'P-+ N3@.`1J;F+:|G\"Jk=7R&J+)|e=O*<\u0001C&W, 5";
        objectArray[44] = "5#s^|p\u001c\u001aoD~,\u0006\u000e\u007fG5=\u0001\u001dy\u0002h;\u001a\u001buB|p=\nhXr0\tT";
        objectArray[45] = "XJ\u0011{(SDP\u0013'2GTSX66ORV\u0002{3KGTX'?HS]\u0004{\u0143";
        objectArray[46] = "Od\u001d\u0012RwDk\f]/oWl\u0005\u0014";
        objectArray[47] = "j8\u000e\u0003fvv\"\f_|bf!GNxj`$\u001d\u0003}nu&G\u00d6";
        objectArray[48] = "\u0019\u0010\u0000\u00168;\u0005\n\u0002J\"/\u0015\tI[&'\u0013\f\u0013\u0016##\u0006\u000eI\u0264";
        objectArray[49] = "u@N v\u0001iZL|l\u0015yY\u0007mh\u001d\u007f\\] m\u0019j^\u0007\u03fd";
        objectArray[50] = "\u0005RC%\r \u0019HAy\u00174\tK\nh\u0013<\u000fNP%\u001e%\u0003\u000eGd\u00113\u0003G\nA\f:\u0004cKe\u0019<\rUVj\u000b<\u0005N";
        objectArray[51] = "0k>=s],q<aiI<rwpnZ:7*vsA>u0id\u0006\u0016J<ahI3p#rcD:";
        objectArray[52] = "6$\"2w\"*> nm6:=k\u007fi><812l:):k\u03d6";
        objectArray[53] = "8Bv\u0003\u0019\f8Ba_\u0015\u0003\"\taA\u0015\u0016%x0\u001f@]";
        objectArray[54] = "]\u0017\u0001<\u001ftC\u001f\u001bsWtY\u0015\u00034^o\u00194\u00182]dV\u0018$(Aq[\u001f\u0012/";
        objectArray[55] = "t|x66\u000ehfzj,\u001axe1{(\u0012~`k6\u041b";
        objectArray[56] = "N\u0014\u0018$J\u0013R\u000e\u001axP\u0007B\rQiT\u000fD\b\u000b$Q\u000bQ\nQ\u01a2";
        objectArray[57] = "F{C\r'>C4s\u0005e2";
        objectArray[58] = ";\u0002cO[|'\u0018a\u0013Ah7\u001b*\u0002E`1\u001epOHy=^q\b\u0007~=\u001e`\u000e^'7\u001fj\u0015Lq ^G\u000eG}1\bp J}=\u001fj";
        objectArray[59] = "\u001b\u000f<Lv\u0013\u0007\u0015>\u0010l\u0007\u0017\u0016u\u0001h\u000f\u0011\u0013/Lm\u000b\u0004\u0011u\u0575";
        objectArray[60] = Double.TYPE;
        Nuker.listOfString_2[60] = "java/lang/Double";
        objectArray[61] = "r\u0002A\u001akXn\u0018CFqL~\u001b\bWv_x^UQmYt\u001eA\u001aUDn\u0004uQmYt\u001eA";
        objectArray[62] = "*GoeM\u000e6]m9W\u001a&^&(S\u0012 [|e^\u000b,\u001bn.^\u000f0GmeR\u0014!@d.\u00116*Q}'Z";
        objectArray[63] = "u@\u001cD\u000f]\\y\u0000^\r\u0001Fm\u0010]F\u0010A~\u0016\u0018\u001b\u0016Zx\u001aX\u000f]}i\u0007B\u0001\u001dI7";
        objectArray[64] = "\u0012;V\r=f\u000f.\u000e/|k\u0017(";
        objectArray[65] = "m\u00141Q'jq\u000e3\r=~a\rx\u001c:mgH?\u0011!zp\u00007\u001c0l,/\u0004\u001a3zp\u00038\u001c0~`\n3";
        objectArray[66] = "=Yjk\u0003\r!Ch7\u0019\u00191@#&\u001d\u00117Eyk\u0010\b;\u0005~<\u0002\f7F#\f7\u00117Gi\u0017\u0014\u001f;Xy7\b\\\u0013Hn \u0002\u000b=Y";
        objectArray[67] = "(\u000f\u0015\u0019\u0011Q4\u0015\u0017E\u000bE$\u0016\\T\u000fM\"\u0013\u0006\u0019\u0002T.S\u0011X\rB.\u001a\\t\fJ!\u0014\u0015B\u0011E3\u0014\u001dY";
        objectArray[68] = "/\u001dx\"}J3\u0007z~g^#\u00041ocV%\u0001k\"fR0\u00031\u028c";
        objectArray[69] = "*gR\u0011Z\b6}PM@\u001c&~\u001b\\D\u0014 {A\u0011I\r,;SZI\t0gP\u0011E\u0012!`YZ\u00060*q@SM>$aPXG\u000f<";
        objectArray[70] = "r<0Lj.n&2\u0010p:~%y\u0001w)x`\"\u0016q7n`\u0014\rt4o\u001b#\u000bt(";
        objectArray[71] = "}`\u0000v8U}`\u0017*4Zg+\u001744O`ZFnm\f";
        objectArray[72] = "k\u001f#Idgw\u0005!\u0015~sg\u0006j\u0004z{a\u00030I\u0450";
        objectArray[73] = "0B>\u0014\u001e\u000b0B)H\u0012\u0004*\t)V\u0012\u0011-x{\u0003@V";
        objectArray[74] = "\u000en\u00020=\t\u000en\u0015l1\u0006\u0014%\u0015r1\u0013\u0013TG'bR";
        objectArray[75] = "M\u000f\u001cq@^M\u000f\u000b-LQWD\u000b3LDP5Zi\u0018";
        objectArray[76] = "C2r\u000e\u0005\u001e_(pR\u001f\nO+;C\u001b\u0002I.a\u000e\u0016\u001bEn`T\u001e\u0007_nBO\u0005\u0007H\u0015aI\u001b\u0018";
        objectArray[77] = "_::\u001eZIA2 Q\u0012I[88\u0016\u001bR\u001b\u000b>\u001a\u0010UV:8\u001a";
        objectArray[78] = "usfNT}iid\u0012Niyj/\u0003Ja\u007fouNGxs/g\u0005G|osdNKg~tm\u0005\b\\uff\fCixmd-Ilomd";
        objectArray[79] = "\u000f\u00056Zq+\u0013\u001f4\u0006k?\u0003\u001c\u007f\u0017o7\u0005\u0019%Zb.\tY4\u0002f0\u0014\u0004\u007f\u0017o7\u0005\u0019%Zj0\u0010\u0002%ZF(\u0005\u0019%9l+\u0013\u0012u?f'";
        objectArray[80] = "0o\u0003m@(0o\u00141L'*$\u0014/L2-UBq\u0018q";
        objectArray[81] = "X\u0015}@\u001b<D\u000f\u007f\u001c\u0001(T\f4\r\u0006;RIt\u0001\u001d Q\u000ey\u000f\u001d X\t4 \u0006=^\u0001s\r\b=^\bt:\u00109R";
        objectArray[82] = "\u0000+xZ\u0018&\u0000+o\u0006\u0014)\u001a`o\u0018\u0014<\u001d\u0011>GL";
        objectArray[83] = "M-\u0019d\u000ejQ7\u001b8\u0014~A4P)\u0010vG1\nd\u001doKq\f/\u0012{G-P\u0003.zL;\u001b8\u0019m\u0011\u001b";
        objectArray[84] = "u+\fn\u0018Nu+\u001b2\u0014Ao`\u001b,\u0014Th\u0011LuM\u0010";
        objectArray[85] = "?nffz\t#td:`\u001d3w/+d\u00155rufi\f92d>m\u0012$o/:m\u00124ysfM\n5ru\u001am\u00124ys{L";
        objectArray[86] = "\u0002T*|]\u0005\u001eN( G\u0011\u000eMc1C\u0019\bH9|m";
        objectArray[87] = "qc\u001a\u0007\b\u001f#t\u001e\u0014\u0002v\u0014\u0004Y\u0005\u0015L1o\u0010\t\u0003IH~L\u0006\r\u0010\"t\u0010\u000f\u0003v";
        objectArray[88] = "0ua\u001cE\u00193k!X#\u00b2\rffVZ\u0004ca [C";
        objectArray[89] = "9~9*\u0001]yy`%y\fkt[9\u0013>jd|%\u001f\n|\u00189{\u0000\u000fxy:9H]w\u001816\u001e^gt85\u001d\u001a\u0007";
        objectArray[90] = "\u001a\u0019\u001ad\f~\u0013J\u001a\u001d\u0000`\u001a\u001fIJW;FE\u0015\u001d\u0003cH\u0002Gb\n0H";
        objectArray[91] = "x9.Y\u0018}|k6Ug\u04e0\u0006(yP\u0016cg/*X\u0016\u0005yfq\u0018\u0001d~5y\u0018g";
        objectArray[92] = "^}<\u001f\flS/|C18Zo#\u001d]\n\u000e,|J\n]U#s\u0015\f2Qby\u00191";
        objectArray[93] = "\b\u0016)&m?\u000b\bib\u000b\u05065\u001a(\";?Q\u00183edN";
        objectArray[94] = "|\u001eIO6){XDVZ(m\u001e'_>:m86|Z~q\u001cA\u000bj#yX\u00166";
        objectArray[95] = "h\u007fw==&&{\u007f0B\u0001T_J\u0004\u001e\u001bGV\u0007>&*kd{p\"\"f";
        objectArray[96] = "F*SD4I\f{F\u0013RN\u0010mL\u0013>|A(\u001dHh+D`RLo\u001b\u0019h\u0016\u001bR";
        objectArray[97] = "yK40NQ)J:'\u0007;\u04d6sap\u0004F!\u001940MA;s";
        objectArray[98] = "cVj#I</R:!5z3U_yN`4HeyIp^\u00108cIb=Sx{Rz^\u0014~s\u000e}cXz#\f\u0001";
        objectArray[99] = "\u0006\u000f\rF\u001dv\u0005\u0011M\u0002{\u0172;]\tW@{\u0006\u0011\r\u0007B";
        objectArray[100] = "P\u0010\u0002ej:U\u0002B<\u0001\"Q\u0015\u00168h.h\u001b\u0016(lHY\u000eN/<y]\u0014\u001e:\u0001";
        objectArray[101] = "`M\u0017>e*.I\u001f3\u001a\tQh;\u0001^\u0017Jug=~&cV\u001bsz.n";
        objectArray[102] = "[\u0014]\u001f]D\rLX\u001d \u001f\nUA\u0003L-Y\u0010\u0019X K\u000eIA\u0014\u001fC\u000eE_d\u0011\b\u0000\u0012A\b\u0018\u000b\u0003V!";
        objectArray[103] = ">A\u001eON$>ENw5\u0006\rb\u007f\n\u000e*{\u0001\u0010\n\nz";
        objectArray[104] = "wMX!S]-\u0018\u000f;\\9%\u0014W<XX(\b1\u007fXC%\u0001@q\f^%s^<\rCsBZ&]VN";
        objectArray[105] = "Vl\n#{oUrJg\u001dwki\u00038-~\u000bhL%}\u001e\u0001q\u0010i}~\u0000>\r9\u001d";
        objectArray[106] = "\u001a'Z\u0006a\u0016\u0007eZY\nR\u00190D\u0012RG\u0003 J\u0005\n\u0017\t%\u001fT:J\u0001aHieRD!\u001aXaH\u00144'";
        objectArray[107] = "\u0002\\\u0019j\u000f\u007f\u001dA\u000ens*\u0017A!r\u0014& T\u0014~\u001a>\u0006=\nq\u001c{\u0002MZzH=zT\u000bj\u0016xKYY*JE";
        objectArray[108] = "@\u0004^ux\u001bB\u0005\u0019u\u0013\u000eU\u0005Bm\u007f<\u0002E\u00137(kA\u0016[0j\u0000\b\u001aM5\u0013\u0013E\u0005]ac\u0011DB]\n";
        objectArray[109] = "G9^~).M=\t#P\u04ac+(Qtn4[xZ (LD;\tam}@!YtP";
        objectArray[110] = "XH\u0013Dp$\u0001H\u0017\u001e8\u001b\u000eC\u000e:`g\u001bO\u0002$ur\nMrFlc\fP\u0000\u001chg\u0005Wr";
        objectArray[111] = "v{{Drmsi;\u001d\u0019ay}v\u0019^q\u0010vwHc\"!rm\u0018v\u001fv{{Drmsi;\u001d\u0019";
        objectArray[112] = "t]#m-40\u001d'?<Kaa6bx:+\u000011p:M\u001exj0-,\u0019+b0K";
        objectArray[113] = "L\u0012\u0011w\u007fpJ]\u0013a$N>knT\b\u0015)/\u00102}6O\u0011\u0016}\u007f \u0014";
        objectArray[114] = "\u0002mav\u0018\u0016\u0004\"c`C(\\*5oDA_P`\u007f\\\u0010\u0006`=w\u0018G;";
        objectArray[115] = "\u0003!X@&K\u000b!T^V\u001aS%\\L\u0001I\u0002p\b g\u001dR(H\u001fo\u001d^6";
        objectArray[116] = "d\u0003\u001f4C\n\u007f\u001a]n|\rf\u0016\u001dg\u0019\u0001f\u0001\u000en|U=\u0004\np\r\u0007?G\u001es|\b~\u0005Y5\u001a\u0013gG\u0003\n";
        objectArray[117] = "CyF\u0018\u0011XAf\\OK6\u001f{^E\u0011Z-/\u001b\u001cN6\u0015j\u001e_K\u0007\u0011pNJv";
        objectArray[118] = "\u000b\u00135=D\u0015\f\u0016<;\u0007/\u03fa)`zRRH\u0013g\u007f[T\u000b";
        objectArray[119] = "\u0012IEP{uRF_Dj\u0004NHR]vh|\u001f\u0010\u0007(8+\u001c@P\u007f5[\u0018GV,9+JJR/|[\u001aA\u0006i\u0004QIB\\wn[\u0015KR\u0011";
        objectArray[120] = "@x5<kf\fq.+\u0014~Fw45}}<\"$-,$\f\u007f,i{\u0019";
        objectArray[121] = "}5\u0012\u000b\u000e\u0018{mQ\u0004Rc+:S?\b\u001f%0IvZ\u0012:o\u0012F\u0007\u001a~8/";
        objectArray[122] = "w||\u0012\u000b_+.!\r5\\+9y\u0016Xr ;T\u0011RV.\u001cb\u001cIP\u0015=s\u0019TV1&y\u0013uT++z\u0018O=v|aES_<-t\u00125";
        objectArray[123] = "5wrd\u001axuxhp\u000b\tivei\u0017e[!'3H5\f\" 1\rhfw`x\nr\f";
        objectArray[124] = "\u0000-4hHDL)dj4\u0016P.\u00132O\u0001Y;.\r]\u001d@?_,\u0005@L4>+VHLR";
        objectArray[125] = "@\u000eM\u001092C\u001b\u0011\u0004\\)N\u0002\u000bkc&Y\u0019\u0005\u001amrD\u0019w";
        objectArray[126] = "Po\b+L\u0002Wj\u0001-\u000f8\u02cdU\u001b-D\u0003\u000b%\u001b/\u0006\u0002i";
        objectArray[127] = "MC}Ir\u000bK\u001b>F.p\u001bL<~b\f\bF&4&\u0001\n\u0019}\u0004{\tNN@";
        objectArray[128] = "=WQ\u0006W'h\u0017\u0018\u0001MMa\u0003\u0015\u001bQ!S_TE\nM=\u0002\u0002\u0016\\<}\r\u0018\u0002MM";
        objectArray[129] = "Ea\u0007H:\n\u001b;B\r0o\u00063TS0\u0013\u0011$`_7\u0013\u001d8TIKVC'QM*U\u0001o\u0003BK^\u000e9\u0000R'W\r:D2";
        objectArray[130] = "P|\tBwDV*\u0011UJ\u0016Zl\"C6\u0010Kq\u001fB\u000f\u0010Qy\u0017I0yOq\u0004[6CPl\u0013_J";
        objectArray[131] = "q\u001booCqr\u000e3{&l{\u001c\u0013yVp\u0012\b)(\\1#\f3xI\f";
        objectArray[132] = "\u0007jo\u0014_\u001d\u0005q(K.\u0012\u0000}x^.H\u0016w*DBA\u0015tn$";
        objectArray[133] = "F\f\u0004L\u0013wF\bTtAaF\u001a\u0001\u000f,'R\t\u000e\u0006])\u0006\u0014\u000etCd\u0007\tXEG~W\u001ce";
        objectArray[134] = "IW~r\u001dD\u0014W'&\u001d5\u001cIr74R\u00003t,\u0011\u000b\bC$'EMp\\gt\u0004\bAX}$\u00115\u001fO'2C\u0004\u001bUw'~\f\u0001M#uNQ\t\ttHOG\u0017\b{$FD\u0014L\u001b";
        objectArray[135] = ">=\u000btL!<h\u001d3\u001cP]@:HH`z1K9J5lv\u001b";
        objectArray[136] = "N_|>Q{S\u001d|a:9AXl-:r^D:1V{]G~Q";
        objectArray[137] = "bUB1\u000e$8\u0000\u0015+\u0001@2\u0007GPS)!\u0000Y!]}<\u0000+?\u0010|!V\u001a;\n,4k";
        objectArray[138] = "y6\u000f/bj9/U7\u0007\u0411\tjT3u!u/\u0018*e)\t<\u0019n}%88\u0003>h\u0018";
        objectArray[139] = " [^zqr,TE\"\u001a*}EN{v\u0018 \u0002\u0014$\u001a tV\u0010djp\u007f\u0002V\u001c##{TDmc,a@U\u001c";
        objectArray[140] = "+G\u0007t`&!CP)\u0019\u02fcGT\u0014j{u,\u0004Ri D";
        objectArray[141] = "s<ug&:uzs=\u001a>`'vk].\t9gj{&c3;cu@s<ug&:uzs=\u001a";
        objectArray[142] = "\u0019)S\"po\u00119Tve\u0016\u01c0D^+e(X4\u000e 1n +Msp+\u0011/W#e\u0016";
        objectArray[143] = "h\t-8C2,\u000eot\u0010\u000f?\u0006~-\u001eX`]*tr6?YbxOr8\u001b.+";
        objectArray[144] = "eo8SlN)f#D\u0013jDV\u0006}Mx]\f$_s^fshVhI";
        objectArray[145] = "\u0007&\b_GAZ&Q\u000bG0T/\u0002\u0004B0\u0007'\u0015\bZB]#\u0011\u0001]0\u000f0\n^D\\\u00063\t\u001a$";
        objectArray[146] = "60K%zYcp\u0002\"`3jd\u000f8|_X8Na+36k\u0015i'Z3c\u0010b|3";
        objectArray[147] = "(0\\\b`H%b\u001cT]\u001c,\"C\n1.xa\u001c]ey/'\u001dW<\u001a$!\u001d\u000f]";
        objectArray[148] = "\u000f&\u0001plJ\u0006u\u0001\t`T\u000f R^7\u000fS{\u0005\tcW]=\\vj\u0004]";
        objectArray[149] = "aEw\"3 b[7fU\u04c6\\Eh7k),\u0015cc-";
        objectArray[150] = "[MFj\u0002+XS\u0006.d\u02fdfFChZe\u0000]Z*\u0000";
        objectArray[151] = "XaM%f8\u0018nW1wI\u0004`Z(k%67\u0018r5tabZtvtPf@$cI";
        objectArray[152] = "6r\u0002D#B} \nN\u0018\u001ek5\u0012Xt,<xH\u0007\u0018Bhw\u0003\u000e%\u0006o5O]\u0018";
        objectArray[153] = "'?\rGrT+0\u0016\u001f\u0019\fz!\u001dFu>-gF\u001d&ix9\u0012\u001fa\u0019(2FY\u0019\u0006ka\u0007\u001c(\u0002q1\u0012!";
        objectArray[154] = "\\P\u0018\u001fKm\u001c_\u0002\u000bZ\u001c\u0000Q\u000f\u0012Fp2\u0006MH\u0018,e\u0005\u001d\u001fO-\u0015\u0001\u001a\u0019\u001c!eS\u0017\u001d\u001fd\u0015\u0003\u001cIY\u001c\\S\u0017OFr^L\r\u0018\u001c\u001c";
        objectArray[155] = " HR.D?&C\u0004gJPxR4xJ?}D\u0004\u001fJ,%SU.N6uFh";
        objectArray[156] = "A:\u0003\u0019i6[ [\u0005\f<[1Z\u0006e?!dJ\u001e4f\u00119BZc[";
        objectArray[157] = "\n;.9'\fAi&3\u001cPW|>%pb\u00001d\u007f\u001c\u0004Hge\"p\rKd!B";
        objectArray[158] = "*\u0017?k^fv\u0005+a\u001a\u000bo\u0006-fZsz\u0006)fJz\u0013Et}\u001d6bG!kZf\u0013E5~\u00196#\u0018=:N\u000b*L9<\u001cz(\u0019/{L\u000b";
        objectArray[159] = "<2&\\\u001a\u0018=,$\u0019\u0007hj0'y\u0002\bh'6\"\u0003\u0007|g\"IJ\u000bjb[X\u0016\u0004d;1RJ\rj]bB\u0005\u0007}6eA\u0000Tz]8X\u0004Xt9:CC\u0007\u0005";
        objectArray[160] = "`\u0019`!%Fc\u0007 eC\u03da]\n krTlNq\"*";
        objectArray[161] = "A\u0012(O7.\u0011\u0019|\tO;C\n'\u0016#\t\u0017N}Os^\u0017\u00079IrnJ\u000f}\u001eO";
        objectArray[162] = "\u0014O)?\u0007wB\u0017,=z,E\u000e5#\u0016\u001e\u0012Nh}GIG\u0016:z\u00029\u0017\u001dn<z";
        objectArray[163] = "(rq)A*ur(}A[|px\u0013\u0013)v-t\u007f\u001a*ui\u0014";
        objectArray[164] = "lB\n\"R@<I^d*]z[\fxQ0<O\u001fwXA2\u001b\u0002w*_\u007f\u001a\u001f!\u001b[eJ\n\u001c";
        objectArray[165] = "-nG~NL2qA&4\b!wYus\u0018H*Uf\fKxw]\"[v-nG~NL2qA&4";
        objectArray[166] = "&S?i,_&Q}hN\u020fYX(83J+\u00181b+/";
        objectArray[167] = "Bzx5Y\u000f\u0002}!:!X\u0011`\u001f2EJ\u0011\u001c~2[\\\u000empfF\\|";
        objectArray[168] = "y\u0016\u0015-Z\u0011\"Q_|jF#\u0006I!=\u0011}U\u0014MZ\u00132\u0010\u0016t\u0011A:\u001a";
        objectArray[169] = "J\u001c\"\u0005\r?\u0011[hT=h\u0010\f~\tj?OQ%e\rd\u0001\u0007qX\u0001k\u001a_";
        objectArray[170] = "!*@1\u0017-\"h\u000e<l,>ySM\u001e,>\u007fX\"\u000el5r?|\u001e1hpSu\u001d2,\u0010";
        objectArray[171] = "xsE\u0016S\u001fzh\u0002I\"\u001agdAO^\u001ca\tXZ\u0018\u0000~t[OD\u0014\u001b";
        objectArray[172] = "WFsi\rqU]46||XPD=\u0018\u0015RAd$\u0000oP\u0004`2|zH\u0000wdM~RPbY";
        objectArray[173] = "^\u001cL\u0013he[\u0014I\u00183\f\b\u0013Vy(v\u0006\u0018E\"+=^\u000fLC,nV\u000f*";
        objectArray[174] = "Y\u007flQ\u0012|\u0012-d[) \u00048|ME\u0012St-\u0014)yT8gW\u0017/\f=e*\u0018,\t$l\u0015\u0010,\u0005:\u001cCG:\fy-N\u0015zPDvNV(\r#-\u0013E:i";
        objectArray[175] = "6K0d\u000651N9bE\u000f\u0193qe\"FhkIet\u0015rlq";
        objectArray[176] = "Hz|.\u0019\u0019\u0013=6\u007f)N\u0012j \"~\u0019L9yN\u0010D\u001ca(*C^\u00186&";
        objectArray[177] = "\u0017.\u0013\u001cL?N.\u0017F\u0004\u0000A%\u000e}XfB%\bJO\u0000\u0017,\u0017\u001dVqJ,NIV\u0000";
        objectArray[178] = "n5+' `<hp`]eh+r91W8m-nb\u0000i;b&49;%)0]1w0)>18t3m^";
        objectArray[179] = "\u0014\u0012i<\u0012\u001f\u0010Sc0/\u001e\u0017O=?xIM\u0019cSM@FMd<I\u0001LA";
        objectArray[180] = "]Gz>VO\u001c\u0012&,K \t\u000b'>T[d\u0014:yR\u001dU\u0010 )G ";
        objectArray[181] = "\\\u001a1\u0004L4\u0016K$S*=\u0003F5Y*g\u0015FuTFn\u0016E14";
        objectArray[182] = "C15WvQI5b\n\u000f\u0270/ :]1K_p1\tw3@3bH2\u0002D)2]\u000f";
        objectArray[183] = "\u0012Hly\u0013k\u0011V,=u\u0527/Ci{K%IXp9\u0011";
        objectArray[184] = "h?\u000em\u001dlny\b7!xv'\u0019p\u007f\u007fv=\u001d\f[z~!\u0016fQ&w/p";
        objectArray[185] = ",\t<\t&\u001dv\\k\u0013)ynZ)6%\u0002t]4\f%\u0005d7lQ?\u0005vT/\u0011'\u001en7lV-\u0018wS6\u0003z\u0002x7";
        objectArray[186] = "\u0014[\u007fgpu\u0014_/_(`\u0005Ex6+\u001aPU`gr*\r]$0O";
        objectArray[187] = "\u0013\"\u0011Ew;\u0010<Q\u0001\u0011\u0276./\u0016B~!\u00162TB!";
        objectArray[188] = "Z\u0007(]\u0019<\u0001@b\f)k\u0000\u0017tQ~<^@,=\u00158\u001d\u0001m\u0003C`\u0018\u0003";
        objectArray[189] = "E\u001e}e\u0005^F\u0000=!c\u01eexLytXSE\u0000}$Z";
        objectArray[190] = "UsH5U-Vm\bq3\u018ehxM7\rc\u000ecTuW";
        objectArray[191] = "[NzW&mXP:\u0013@\u0106f\u001c~F{`[Pz\u0016y";
        objectArray[192] = "iJli%D'NddZUaSu\u007f!8'Gfp(I)\u0013{pZWd\u0012f&kS~Bs\u001b";
        objectArray[193] = "\"AW\u001b&(=^QC\\s!@j\u00148o*<\r\f\"*z\fP\u0004f}G";
        objectArray[194] = "\u001d\u0011a&\f@\u001f\n&y}E\u0005&zn\u0001U~\u0004c*\u0007\u0019O\u0000yz\u0012$";
        objectArray[195] = "MT($q\"NJh`\u0017\u0521pR=!rnA_oa.SAI4ew?HJ7!\u0017";
        objectArray[196] = "#N=?Xy9Te#=R\u0004s@\u000fy\u0014#N=?Xy9Te#";
        objectArray[197] = "YHV\u001dS4]\t\\\u0011n5Z\u0015\u0002\u001e9b\u0000C]r\fk\u000b\u0017[\u001d\b*\u0001\u001b";
        objectArray[198] = "X)4@gV[7t\u0004\u0001\u026de:t\n0DT~%Ch";
        objectArray[199] = "j$hnrDi:(*\u0014\u017fW7($%Vfsym}";
        objectArray[200] = "n\u00172|TX$F'+2_8P-+^mi\u0015|w\r:n\u00172|TX$F'+2";
        objectArray[201] = "rJW\";\b2\u0014Q$m5\no{\u001d\u0007\f(KMf:LvMK0";
        objectArray[202] = "\u0012Dp*\u001eT\u0011Z0nx\u01d1/\u0016t;CY\u0012ZpkA";
        objectArray[203] = "z$.x7^zr}b0f9r{~(\u001a.eZ~>\u0002/\u001f+v)\r1n%\"4\rC`%&\"\u0000\"gv.\"fzvyg8\u0016\u007f}.u=frms$3\n{np`S";
        objectArray[204] = "g`tnD?#6>2TO1g3D[+3\nv6\u00064 e7cZ&=\n";
        objectArray[205] = "/Qhccy$Wh;\u0002t E25U#x\u0010mg\u0002t8\u0016l8a\u007f>\u00164";
        objectArray[206] = "#>W]p\u0000  \u0017\u0019\u0016\u048b\u001e2VY&\u0000z0M\u001ey";
        objectArray[207] = "$cM2%(.g\u001ao\\\u01b7HqX<93*{\\kd";
        objectArray[208] = "d\u000b\u0007vT4g\u0015G22\u02d2Y\u0018G<\u0003&h\\\u0016u[";
        objectArray[209] = "9[aF\u0002$r\tiL9xd\u001cqZUJ3Q)\u00079rm\u000f/EI\"f[i=Wd7Zp^\\b7\u0002\u0011RE!s] V_qf`";
        objectArray[210] = "\ny%H\u001a)\u000f-rSNI\u026d\u0013)R\nyBw+IM&3";
        objectArray[211] = "C3-\u001dJR@-mY,\u021c~eo_QB\u00140/\u0016VX";
        objectArray[212] = "1+\b\u0006$Kgs\r\u0004Y\u001bl{\u0010\u0011\u000eN<*H}2\u00174o\t\u001d`Jo(";
        objectArray[213] = "|\u0018;X\np*@>Zw+-Y'D\u001b\u0019z\u001e|\u001aGNy\u0018>N\r?+\u001a}Z\u000eN";
        objectArray[214] = "c}z[i1?)x\u001euU\u0005QL$]Uc}z[i1?)x\u001eu";
        objectArray[215] = "KYRF)\u000fHG\u0012\u0002O\u0109v\u000f\u0017U.\u001c\u0012UB\u00024\u0013";
        objectArray[216] = "\u0013\b\u00018\u0013gMRD}\u0019\u0002QZ[.$eVVS#\tkVVZ$b;IUE~_{\u0017SC(b}\u001b\u000eL$\u0003zH\u0006LB[sT\u000f\u0000r\u0006{\u0010X=s\u0010e\u0011WQz\u0013fU7";
        objectArray[217] = ":q65\";%l!1^|:|#63[%l#6?f$\u0010%.1?:`u%eyBj&&?g(`z/1\u0001sb-q>mza.5^";
        objectArray[218] = "\u000b5\u007f\u001fa\u0004\u0006g?C\\P\u000f'`\u001d0b[d?Ec5\r?oD$E]4;\u0002\\";
        objectArray[219] = "1&\u0013t~\u0012!2Q%\u0013\u000e;@U6+\u000b`y\u000eqaZ";
        objectArray[220] = ")>wvKl* 72-\u03c5\u0014>hc\u0013ednc7U\u001d";
        Object[] objectArray2 = objectArray;
        objectArray[221] = "-vP\u001a\u001cx.h\u0010^z\u0390\u0010$T\u000bAu-hP[C";
    }

    private static Class calcClass_569(long l, long l2) {
        Class<?> clazz = null;
        int n = Nuker.calcInt_768(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Nuker.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1707(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1708(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1709(long l, long l2) {
        int n = Nuker.calcInt_768(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Nuker.calcClass_569(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Nuker.calcClass_569(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Nuker.calcField_1707(clazz3, string2, clazz2)) != null) {
                    Nuker.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Nuker.calcField_1708(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Nuker.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Nuker.calcClass_569(741274923422460L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1707(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1708(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1709(long l, long l2) {
        int n = Nuker.calcInt_768(l, l2);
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
                clazz3 = Nuker.calcClass_569(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Nuker.calcClass_569(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Nuker.calcMethod_1707(clazz, string, clazz2, n2, classArray2)) != null) {
                        Nuker.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Nuker.calcClass_569(741274923422460L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Nuker.calcMethod_1708(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Nuker.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Nuker.calcClass_569(741274923422460L, 0L);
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

    private static MethodHandle calcMethodHandle_569(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Z' || c == 'U' || c == 'h' || c == '\u00f4') {
                field = Nuker.calcField_1709(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'h' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Nuker.calcMethod_1709(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_763(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Nuker.calcMethodHandle_569(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_860(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Nuker.class, "calcObject_762", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Nuker.class, "calcInt_767", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Nuker.class, "calcObject_763", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

