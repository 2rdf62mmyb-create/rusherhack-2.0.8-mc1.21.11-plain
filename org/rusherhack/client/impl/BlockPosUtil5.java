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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.AutoSurround;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.BlockPosUtil;
import org.rusherhack.client.impl.HoleFillerMode;
import org.rusherhack.client.impl.HoleFillerMode2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class BlockPosUtil5
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final EnumSetting<HoleFillerMode> enumSetting;
    private BlockHitResult BlockHitResult;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Integer> numberSetting;
    private final BooleanSetting booleanSetting_3;
    private final ColorSetting colorSetting;
    private final NumberSetting<Float> numberSetting_1;
    private final BooleanSetting booleanSetting_4;
    private final NumberSetting<Float> numberSetting_2;
    private final NumberSetting<Float> numberSetting_3;
    private final BooleanSetting booleanSetting_5;
    private final Timer timer;
    private List<BlockPos> list;
    private final BooleanSetting booleanSetting_6;
    private BlockPos BlockPos;
    private final NumberSetting<Float> numberSetting_4;
    private final BooleanSetting booleanSetting_7;
    private final BooleanSetting booleanSetting_8;
    private final EnumSetting<HoleFillerMode2> enumSetting_1;
    private int intValue;
    private final NumberSetting<Float> numberSetting_5;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    public void setEventUpdate(EventUpdate object) {
        block46: {
            Object object2;
            int n;
            block45: {
                Boolean bl;
                block44: {
                    Object object3;
                    int[] nArray;
                    block39: {
                        block40: {
                            block43: {
                                Object object4;
                                Object object5;
                                block41: {
                                    block42: {
                                        Object object6;
                                        block24: {
                                            Object object7;
                                            block38: {
                                                int n2;
                                                block36: {
                                                    block37: {
                                                        block34: {
                                                            block35: {
                                                                block33: {
                                                                    block29: {
                                                                        block30: {
                                                                            block32: {
                                                                                Object object8;
                                                                                block31: {
                                                                                    long l;
                                                                                    block25: {
                                                                                        block26: {
                                                                                            block28: {
                                                                                                Object object9;
                                                                                                block27: {
                                                                                                    Object object10;
                                                                                                    l = longValue ^ 0x380BBE47272CL;
                                                                                                    nArray = AutoTotem.getIntArray_18();
                                                                                                    BlockPosUtil5 blockPosUtil5 = object10;
                                                                                                    object10 = object;
                                                                                                    object = blockPosUtil5;
                                                                                                    boolean bl2 = 2 ^ 3;
                                                                                                    boolean bl3 = bl2;
                                                                                                    Item class_17922 = net.minecraft.world.item.Items.OBSIDIAN;
                                                                                                    n2 = n = InventoryUtils.findItem(class_17922, bl3, bl2);
                                                                                                    if (nArray != null) break block25;
                                                                                                    long cfr_ignored_0 = 0x2BAC6563A051DC65L ^ l;
                                                                                                    if (n2 >= 36) break block26;
                                                                                                    object9 = object;
                                                                                                    if (nArray != null) break block27;
                                                                                                    if (((BlockPosUtil5)object9).enumSetting.getValue() != HoleFillerMode.MACRO) break block28;
                                                                                                    Object object11 = object;
                                                                                                    object9 = object11;
                                                                                                    long cfr_ignored_1 = 0x7725AFBD55242B5BL ^ l;
                                                                                                    ((Module)object11).sendNotification(NotificationType.ERROR, "You have no obsidian in your hotbar!");
                                                                                                }
                                                                                                ((ToggleableModule)object9).toggle();
                                                                                            }
                                                                                            return;
                                                                                        }
                                                                                        n2 = ((Boolean)((BlockPosUtil5)object).booleanSetting_1.getValue()).booleanValue() ? 1 : 0;
                                                                                    }
                                                                                    if (nArray != null) break block29;
                                                                                    if (n2 != 0) break block30;
                                                                                    n2 = n;
                                                                                    if (nArray != null) break block29;
                                                                                    long cfr_ignored_2 = 0x2CCCB04DE5E821AEL ^ l;
                                                                                    if (n2 == InventoryUtils.getSelectedHotbarSlot() + 36) break block30;
                                                                                    n2 = n;
                                                                                    if (nArray != null) break block29;
                                                                                    long cfr_ignored_3 = 0xA658F45BA890F6EL ^ l;
                                                                                    if (n2 == 45) break block30;
                                                                                    object8 = object;
                                                                                    if (nArray != null) break block31;
                                                                                    if (((BlockPosUtil5)object8).enumSetting.getValue() != HoleFillerMode.MACRO) break block32;
                                                                                    Object object12 = object;
                                                                                    object8 = object12;
                                                                                    long cfr_ignored_4 = 0xCB520A15B1FD62FL ^ l;
                                                                                    ((Module)object12).sendNotification(NotificationType.ERROR, "You are not holding obsidian!");
                                                                                }
                                                                                ((ToggleableModule)object8).toggle();
                                                                            }
                                                                            return;
                                                                        }
                                                                        ((BlockPosUtil5)object).list = super.getList();
                                                                        ((BlockPosUtil5)object).BlockHitResult = null;
                                                                        n2 = AutoTotem.autoTotem.isEnabled_1070() ? 1 : 0;
                                                                    }
                                                                    if (nArray != null) break block33;
                                                                    if (n2 != 0) break block34;
                                                                    n2 = AutoSurround.autoSurround.isEnabled_1271() ? 1 : 0;
                                                                }
                                                                if (nArray != null) break block35;
                                                                if (n2 != 0) break block34;
                                                                n2 = AutoEat.autoEat.isEnabled_1231() ? 1 : 0;
                                                            }
                                                            if (nArray != null) break block36;
                                                            if (n2 == 0) break block37;
                                                        }
                                                        return;
                                                    }
                                                    object7 = object;
                                                    if (nArray != null) break block38;
                                                    n2 = ((Boolean)((BlockPosUtil5)object7).booleanSetting_2.getValue()).booleanValue() ? 1 : 0;
                                                }
                                                if (n2 != 0 && PlayerUtils.getInput().hasHorizontalInput()) {
                                                    return;
                                                }
                                                object7 = object;
                                            }
                                            for (BlockPos class_23382 : ((BlockPosUtil5)object7).list) {
                                                double d = ((Float)((BlockPosUtil5)object).numberSetting_2.getValue()).floatValue();
                                                double d2 = ((Float)((BlockPosUtil5)object).numberSetting_1.getValue()).floatValue();
                                                boolean bl4 = (Boolean)((BlockPosUtil5)object).booleanSetting.getValue();
                                                BlockPos class_23383 = class_23382;
                                                ((BlockPosUtil5)object).BlockHitResult = HolderUtil.calcclass_3965_9(class_23383, bl4, d2, d);
                                                object6 = object;
                                                while (((BlockPosUtil5)object6).BlockHitResult != null) {
                                                    object6 = object;
                                                    ((BlockPosUtil5)object).BlockPos = class_23382;
                                                    if (nArray != null) continue;
                                                    break block24;
                                                }
                                            }
                                            object6 = object;
                                        }
                                        object3 = ((BlockPosUtil5)object6).BlockHitResult;
                                        if (nArray != null) break block39;
                                        if (object3 != null) break block40;
                                        object5 = (Boolean)((BlockPosUtil5)object).booleanSetting_3.getValue();
                                        if (nArray != null) break block41;
                                        if (!((Boolean)object5).booleanValue()) break block42;
                                        object5 = object;
                                        if (nArray != null) break block41;
                                        if (((BlockPosUtil5)object5).intValue != -1) {
                                            InventoryUtils.setHotbarSlot(((BlockPosUtil5)object).intValue);
                                            ((BlockPosUtil5)object).intValue = -1;
                                        }
                                    }
                                    object4 = object;
                                    if (nArray != null) break block43;
                                    object5 = ((BlockPosUtil5)object4).enumSetting.getValue();
                                }
                                if (object5 == HoleFillerMode.MACRO) {
                                    ((ToggleableModule)object).toggle();
                                }
                                object4 = object;
                            }
                            ((BlockPosUtil5)object4).BlockPos = null;
                            return;
                        }
                        object3 = ((BlockPosUtil5)object).booleanSetting_5.getValue();
                    }
                    bl = (Boolean)object3;
                    if (nArray != null) break block44;
                    if (bl.booleanValue()) {
                        Object object13 = object;
                        RusherHackAPI.getRotationManager().updateRotation(((BlockPosUtil5)object13).BlockHitResult, ((Float)((BlockPosUtil5)object13).numberSetting_5.getValue()).floatValue());
                    }
                    object2 = object;
                    if (nArray != null) break block45;
                    bl = ((BlockPosUtil5)object2).enumSetting_1.getValue();
                }
                if (bl != HoleFillerMode2.VANILLA) break block46;
                object2 = object;
            }
            super.doclass_3965_2(((BlockPosUtil5)object2).BlockHitResult, n);
        }
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        block3: {
            long l = longValue ^ 0x4D2C609E3E71L;
            int[] nArray = AutoTotem.getIntArray_18();
            BlockPosUtil5 blockPosUtil5 = iterator;
            Iterator<BlockPos> iterator = object;
            object = blockPosUtil5;
            if (!((Boolean)((BlockPosUtil5)object).booleanSetting_8.getValue()).booleanValue()) {
                return;
            }
            IRenderer3D iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
            iRenderer3D.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
            Iterator<BlockPos> iterator2 = iterator = ((BlockPosUtil5)object).list.iterator();
            while (iterator2.hasNext()) {
                BlockPos class_23382 = iterator.next();
                if (nArray == null) {
                    iterator2 = iterator;
                    BlockPos class_23383 = class_23382;
                    iRenderer3D.drawBox(class_23383, class_23383.equals((Object)((BlockPosUtil5)object).BlockPos), 3 >> 1, ((BlockPosUtil5)object).colorSetting.getValueRGB());
                    continue;
                }
                break block3;
            }
            iRenderer3D.end();
        }
    }

    public BlockPosUtil5() {
        long l = longValue ^ 0x1D7BBDC591E5L;
        long cfr_ignored_0 = 0x39C5BD76140957C6L ^ l;
        long cfr_ignored_1 = 0x38D6F7E5C91AB4F9L ^ l;
        super("HoleFiller", "Automatically places blocks in holes", ModuleCategory.COMBAT);
        BlockPosUtil5 blockPosUtil5 = this;
        long cfr_ignored_2 = 0x720123CABE0A4DA4L ^ l;
        this.enumSetting = new EnumSetting<HoleFillerMode>("Mode", HoleFillerMode.ACTIVE);
        BlockPosUtil5 blockPosUtil52 = this;
        long cfr_ignored_3 = 0x77A57487AD11EDAFL ^ l;
        long cfr_ignored_4 = 0x56DF3750788E42E1L ^ l;
        blockPosUtil5.booleanSetting_7 = new BooleanSetting("Smart", "Only fill holes near players", (2 & 5) != 0);
        BlockPosUtil5 blockPosUtil53 = this;
        long cfr_ignored_5 = 0x12E9050DA5D8B5F5L ^ l;
        this.numberSetting_4 = new NumberSetting<Float>("Distance", Float.valueOf(5.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        BlockPosUtil5 blockPosUtil54 = this;
        long cfr_ignored_6 = 0x7970926C28E10E33L ^ l;
        long cfr_ignored_7 = 0x304F7C312635B815L ^ l;
        this.booleanSetting_2 = new BooleanSetting("WhileIdle", "Only fill holes while you aren't moving", (3 & 5) != 0);
        BlockPosUtil5 blockPosUtil55 = this;
        long cfr_ignored_8 = 0x1143541E27482118L ^ l;
        long cfr_ignored_9 = 0xFA48504FA364EADL ^ l;
        this.booleanSetting_4 = new BooleanSetting("Doubles", "Fill double holes", (3 & 4) != 0);
        BlockPosUtil5 blockPosUtil56 = this;
        long cfr_ignored_10 = 0x63486A86DE06B383L ^ l;
        long cfr_ignored_11 = 0x79C6513F10AE2356L ^ l;
        this.numberSetting_3 = new NumberSetting<Float>("SafeRange", "Minimum distance to target holes", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(3.0f));
        BlockPosUtil5 blockPosUtil57 = this;
        long cfr_ignored_12 = 0x792FDC6FAE80BB9DL ^ l;
        this.numberSetting_1 = new NumberSetting<Float>("Range", Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        BlockPosUtil5 blockPosUtil58 = this;
        long cfr_ignored_13 = 0x2146DFD0F3D9C00CL ^ l;
        this.numberSetting_2 = new NumberSetting<Float>("WallRange", Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        BlockPosUtil5 blockPosUtil59 = this;
        long cfr_ignored_14 = 0x7DA16206623A8D6FL ^ l;
        long cfr_ignored_15 = 0xE49DC8132CED92CL ^ l;
        this.numberSetting = new NumberSetting<Integer>("Delay", 5 >> 3, 5 >> 3, 20);
        BlockPosUtil5 blockPosUtil510 = this;
        long cfr_ignored_16 = 0x2BA30022C2B07B94L ^ l;
        this.booleanSetting = new BooleanSetting("StrictDir", (2 ^ 3) != 0);
        BlockPosUtil5 blockPosUtil511 = this;
        long cfr_ignored_17 = 0x17034AEE727047F7L ^ l;
        this.booleanSetting_5 = new BooleanSetting("Rotate", (2 ^ 3) != 0);
        BlockPosUtil5 blockPosUtil512 = this;
        long cfr_ignored_18 = 0x5653B6558EC2D5ACL ^ l;
        this.numberSetting_5 = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
        BlockPosUtil5 blockPosUtil513 = this;
        long cfr_ignored_19 = 0x6DD9B128C4B5190BL ^ l;
        long cfr_ignored_20 = 0x37DD53F1FFB41E87L ^ l;
        this.enumSetting_1 = new EnumSetting<HoleFillerMode2>("Timing", "Rotation timing method used for placements", HoleFillerMode2.VANILLA);
        BlockPosUtil5 blockPosUtil514 = this;
        long cfr_ignored_21 = 0x2F074B17B90C180DL ^ l;
        long cfr_ignored_22 = 0x64C5BD9CACB55942L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Swap", "Automatically swaps to obsidian", 5 >> 2);
        BlockPosUtil5 blockPosUtil515 = this;
        long cfr_ignored_23 = 0x2A80F89C47023DB7L ^ l;
        long cfr_ignored_24 = 0x45D2404E182D7FCL ^ l;
        this.booleanSetting_6 = new BooleanSetting("Silent", "Swap server side only", 5 >> 2);
        BlockPosUtil5 blockPosUtil516 = this;
        long cfr_ignored_25 = 0x404EA02CBA00B97FL ^ l;
        long cfr_ignored_26 = 0x42E85401DE72D8BBL ^ l;
        this.booleanSetting_3 = new BooleanSetting("Return", "Returns to the previous item you were holding", 3 >> 1).setVisibility(() -> {
            long l = longValue ^ 0x555F7699D675L;
            int[] nArray = AutoTotem.getIntArray_18();
            boolean bl = (Boolean)this.booleanSetting_6.getValue();
            if (nArray == null) {
                if (!bl) {
                    return 3 >> 1;
                }
                bl = false;
            }
            return bl;
        });
        BlockPosUtil5 blockPosUtil517 = this;
        long cfr_ignored_27 = 0xD1B357EC34435B7L ^ l;
        blockPosUtil517.booleanSetting_8 = new BooleanSetting("Render", (3 & 5) != 0);
        BlockPosUtil5 blockPosUtil518 = this;
        long cfr_ignored_28 = 0x2B7DE08E36976676L ^ l;
        long cfr_ignored_29 = 0x607BD2E30CF5D444L ^ l;
        blockPosUtil517.colorSetting = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, 50)).setThemeSync((2 ^ 3) != 0);
        BlockPosUtil5 blockPosUtil519 = this;
        blockPosUtil518.timer = new Timer();
        BlockPosUtil5 blockPosUtil520 = this;
        this.list = new ArrayList<BlockPos>();
        this.intValue = -1;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 ^ 3] = this.numberSetting_4;
        this.booleanSetting_7.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 & 4] = this.numberSetting_5;
        settingArray2[4 ^ 5] = this.enumSetting_1;
        this.booleanSetting_5.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 ^ 3] = this.booleanSetting_6;
        settingArray3[3 & 5] = this.booleanSetting_3;
        this.booleanSetting_1.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[3 >> 2] = this.colorSetting;
        this.booleanSetting_8.addSubSettings(settingArray4);
        long cfr_ignored_30 = 0x346CDA661C151170L ^ l;
        Setting[] settingArray5 = new Setting[12];
        settingArray5[3 ^ 3] = this.enumSetting;
        settingArray5[2 ^ 3] = this.booleanSetting_7;
        settingArray5[2] = this.booleanSetting_2;
        settingArray5[3] = this.booleanSetting_4;
        settingArray5[4] = this.numberSetting_3;
        settingArray5[5] = this.numberSetting_1;
        long cfr_ignored_31 = 0x4FAF26A7A4379D7AL ^ l;
        settingArray5[6] = this.numberSetting;
        long cfr_ignored_32 = 0x4BAD4394203AE075L ^ l;
        settingArray5[7] = this.numberSetting_2;
        long cfr_ignored_33 = 0x248A612022F0D741L ^ l;
        settingArray5[8] = this.booleanSetting;
        long cfr_ignored_34 = 0x779306D8095AD325L ^ l;
        settingArray5[9] = this.booleanSetting_5;
        long cfr_ignored_35 = 0x69328E7AA9224CB6L ^ l;
        settingArray5[10] = this.booleanSetting_1;
        long cfr_ignored_36 = 0x1404F05FE6E1DFL ^ l;
        settingArray5[11] = this.booleanSetting_8;
        this.registerSettings(settingArray5);
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x4BD9546A0977L;
        BlockPosUtil5 blockPosUtil5 = this;
        this.list.clear();
        blockPosUtil5.BlockPos = null;
        blockPosUtil5.intValue = -1;
    }

    private void doclass_3965_2(BlockHitResult class_39652, int n) {
        block25: {
            int n2;
            BlockPosUtil5 blockPosUtil5;
            block24: {
                BlockPosUtil5 blockPosUtil53;
                int[] nArray;
                long l;
                block23: {
                    block21: {
                        BlockPosUtil5 blockPosUtil52;
                        block22: {
                            int n3;
                            block18: {
                                block19: {
                                    Object object;
                                    block20: {
                                        block16: {
                                            block17: {
                                                l = longValue ^ 0xAE969503FB9L;
                                                nArray = AutoTotem.getIntArray_18();
                                                BlockPosUtil5 blockPosUtil54 = blockPosUtil5 = blockPosUtil53;
                                                if (!blockPosUtil54.timer.ticksPassed((Integer)blockPosUtil54.numberSetting.getValue())) {
                                                    return;
                                                }
                                                blockPosUtil53 = RusherHackAPI.getRotationManager().getLookRaycast(class_39652.method_17777());
                                                object = blockPosUtil53;
                                                if (nArray != null) break block16;
                                                if (object.method_17783() != HitResult.class_240.MISS) break block17;
                                                n3 = ((Boolean)blockPosUtil5.booleanSetting_5.getValue()).booleanValue() ? 1 : 0;
                                                if (nArray != null) break block18;
                                                if (n3 != 0) {
                                                    return;
                                                }
                                                break block19;
                                            }
                                            object = class_39652;
                                        }
                                        if (nArray != null) break block20;
                                        if (object.method_17780() != blockPosUtil53.method_17780()) break block19;
                                        object = blockPosUtil53;
                                    }
                                    class_39652 = object;
                                }
                                n3 = n;
                            }
                            long cfr_ignored_0 = 0x668C32E1F8DFD6A7L ^ l;
                            blockPosUtil53 = n3 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                            blockPosUtil52 = blockPosUtil5;
                            if (nArray != null) break block21;
                            if (blockPosUtil52.intValue == -1) break block22;
                            blockPosUtil52 = blockPosUtil5;
                            if (nArray != null) break block21;
                            if (!((Boolean)blockPosUtil52.booleanSetting_6.getValue()).booleanValue()) break block23;
                        }
                        blockPosUtil52 = blockPosUtil5;
                    }
                    blockPosUtil52.intValue = InventoryUtils.getSelectedHotbarSlot();
                }
                BlockPosUtil5 blockPosUtil55 = blockPosUtil53;
                if (nArray == null) {
                    if (blockPosUtil55 == InteractionHand.MAIN_HAND) {
                        long cfr_ignored_1 = 0x2CCC82AF32FF393BL ^ l;
                        InventoryUtils.setHotbarSlot(n - 36);
                    }
                    boolean bl = 2 ^ 3;
                    BlockPosUtil5 blockPosUtil56 = blockPosUtil53;
                    BlockHitResult class_39653 = class_39652;
                    HolderUtil.calcBool_163(class_39653, (InteractionHand)blockPosUtil56, bl);
                    blockPosUtil5.timer.reset();
                    blockPosUtil55 = blockPosUtil5.booleanSetting_6.getValue();
                }
                n2 = ((Boolean)((Object)blockPosUtil55)).booleanValue();
                if (nArray != null) break block24;
                if (n2 == 0) break block25;
                n2 = -1;
            }
            InventoryUtils.setHotbarSlot(blockPosUtil5.intValue);
            blockPosUtil5.intValue = n2;
        }
    }

    @Subscribe(stage=Stage.POST)
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block3: {
            Object object2;
            int n;
            block6: {
                block7: {
                    block5: {
                        int n2;
                        int n3;
                        block8: {
                            int n4;
                            int[] nArray;
                            long l;
                            block4: {
                                Object object3;
                                block2: {
                                    Object object4;
                                    l = longValue ^ 0x7D08D88B71B8L;
                                    nArray = AutoTotem.getIntArray_18();
                                    BlockPosUtil5 blockPosUtil5 = object4;
                                    object4 = object;
                                    object3 = object = blockPosUtil5;
                                    if (nArray != null) break block2;
                                    if (((BlockPosUtil5)object3).enumSetting_1.getValue() != HoleFillerMode2.SEQUENTIAL) break block3;
                                    object3 = object;
                                }
                                if (((BlockPosUtil5)object3).BlockHitResult == null) break block3;
                                boolean bl = 4 ^ 5;
                                boolean bl2 = bl;
                                Item class_17922 = net.minecraft.world.item.Items.OBSIDIAN;
                                n4 = n = InventoryUtils.findItem(class_17922, bl2, bl);
                                if (nArray != null) break block4;
                                long cfr_ignored_0 = 0x2CCCF54E8324773AL ^ l;
                                if (n4 < 36) break block5;
                                object2 = object;
                                if (nArray != null) break block6;
                                n4 = ((Boolean)((BlockPosUtil5)object2).booleanSetting_1.getValue()).booleanValue() ? 1 : 0;
                            }
                            if (n4 != 0) break block7;
                            n3 = n;
                            long cfr_ignored_1 = 0x2CCCF54E8324773AL ^ l;
                            n2 = InventoryUtils.getSelectedHotbarSlot() + 36;
                            if (nArray != null) break block8;
                            if (n3 == n2) break block7;
                            n3 = n;
                            long cfr_ignored_2 = 0x668C4500490498A6L ^ l;
                            n2 = 45;
                        }
                        if (n3 == n2) break block7;
                    }
                    return;
                }
                object2 = object;
            }
            super.doclass_3965_2(((BlockPosUtil5)object2).BlockHitResult, n);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private List<BlockPos> getList() {
        int[] nArray;
        ArrayList<BlockPos> arrayList;
        BlockPosUtil5 blockPosUtil5;
        block12: {
            BlockPosUtil5 blockPosUtil52;
            block11: {
                long l = longValue ^ 0x19420695F05DL;
                blockPosUtil5 = blockPosUtil54;
                arrayList = new ArrayList<BlockPos>();
                nArray = AutoTotem.getIntArray_18();
                blockPosUtil52 = blockPosUtil5;
                if (nArray != null) break block11;
                if (((Boolean)blockPosUtil52.booleanSetting_7.getValue()).booleanValue()) break block12;
                blockPosUtil52 = blockPosUtil5;
            }
            Minecraft class_3102 = Globals.Minecraft;
            ArrayList<BlockPos> arrayList2 = arrayList;
            LocalPlayer class_7462 = class_3102.player;
            BlockPosUtil5 blockPosUtil53 = blockPosUtil52;
            blockPosUtil53.doclass_1657_1((Player)class_7462, (List<BlockPos>)arrayList2);
            return arrayList;
        }
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        Iterator<Entity> iterator = WorldUtils.getEntitiesSorted((Entity)ChatTypeDecoration).iterator();
        block0: while (true) {
            int n;
            block9: {
                block10: {
                    Iterator<Entity> iterator2 = iterator;
                    while (iterator2.hasNext()) {
                        Object object = iterator.next();
                        if (nArray == null) {
                            if (!(object instanceof Player)) continue block0;
                            object = blockPosUtil54;
                        }
                        BlockPosUtil5 blockPosUtil54 = (Player)object;
                        Minecraft SaveAllCommand = Globals.Minecraft;
                        LocalPlayer class_7464 = SaveAllCommand.player;
                        Player class_16572 = blockPosUtil54;
                        n = ((Entity)class_16572).equals((Object)class_7464);
                        if (nArray == null) {
                            if (n != 0) continue block0;
                            BlockPosUtil5 blockPosUtil55 = blockPosUtil54;
                            n = RusherHackAPI.getRelationManager().isFriend(((Player)blockPosUtil55).method_5477().getString()) ? 1 : 0;
                        }
                        if (nArray != null) break block9;
                        if (n != 0) {
                            iterator2 = iterator;
                            continue;
                        }
                        break block10;
                    }
                    return arrayList;
                }
                Minecraft class_3105 = Globals.Minecraft;
                BlockPosUtil5 blockPosUtil56 = blockPosUtil54;
                LocalPlayer class_7465 = class_3105.player;
                float f = ((Entity)class_7465).method_5739((Entity)blockPosUtil56) - ((Float)blockPosUtil5.numberSetting_4.getValue()).floatValue();
                n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
            }
            if (n >= 0) continue;
            ArrayList<BlockPos> arrayList3 = arrayList;
            BlockPosUtil5 blockPosUtil57 = blockPosUtil54;
            BlockPosUtil5 blockPosUtil58 = blockPosUtil5;
            blockPosUtil58.doclass_1657_1((Player)blockPosUtil57, (List<BlockPos>)arrayList3);
        }
    }

    @Override
    public void onDisable() {
        block3: {
            int n;
            block5: {
                int[] nArray;
                block4: {
                    Object object;
                    block2: {
                        long l = longValue ^ 0x6475AA490C56L;
                        nArray = AutoTotem.getIntArray_18();
                        Minecraft class_3102 = Globals.Minecraft;
                        object = class_3102.player;
                        if (nArray != null) break block2;
                        if (object == null) break block3;
                        object = this.booleanSetting_3.getValue();
                    }
                    n = ((Boolean)object).booleanValue();
                    if (nArray != null) break block4;
                    if (n == 0) break block3;
                    n = this.intValue;
                }
                if (nArray != null) break block5;
                if (n == -1) break block3;
                n = this.intValue;
            }
            InventoryUtils.setHotbarSlot(n);
        }
    }

    public void doclass_1657_1(Player object, List<BlockPos> list) {
        long l = longValue ^ 0x10CDDBEEE96EL;
        BlockPosUtil5 blockPosUtil5 = object2;
        Object object2 = object;
        object = blockPosUtil5;
        BlockPosUtil5 blockPosUtil52 = object2;
        object2 = WorldUtils.getSphere((Vec3i)((Entity)blockPosUtil52).method_24515(), ((Float)object.numberSetting_1.getValue()).floatValue()).iterator();
        int[] nArray = AutoTotem.getIntArray_18();
        block0: while (true) {
            Object object3 = object2;
            while (object3.hasNext()) {
                BlockPos class_23382 = (BlockPos)object2.next();
                int n = org.rusherhack.client.BlockPosUtil.calcBool_176(class_23382);
                if (nArray == null) {
                    if (n == 0) {
                        object3 = object2;
                        continue;
                    }
                    float f = Vec3Util.calcFloat_5((Vec3i)class_23382) - ((Float)object.numberSetting_3.getValue()).floatValue();
                    n = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
                }
                if (nArray == null) {
                    if (n < 0) {
                        object3 = object2;
                        continue;
                    }
                    n = BlockPosUtil.calcBool_2(class_23382) ? 1 : 0;
                }
                if (nArray == null) {
                    if (n == 0) {
                        n = ((Boolean)object.booleanSetting_4.getValue()).booleanValue() ? 1 : 0;
                        if (nArray == null) {
                            if (n == 0) continue block0;
                            n = BlockPosUtil.calcBool_4(class_23382) ? 1 : 0;
                        }
                        if (nArray == null) {
                            if (n == 0) continue block0;
                        }
                    } else {
                        n = list.add(class_23382) ? 1 : 0;
                    }
                }
                if (nArray != null) break block0;
                continue block0;
            }
            break;
        }
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x43C9BF83EA64L;
        return this.enumSetting.getDisplayValue();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        BlockPosUtil5.longValue = VectorUtil.calcUtil3_2(-8646833932070887740L, -3295240425163370931L, MethodHandles.lookup().lookupClass()).calcLong_10(176844266737817L);
                        BlockPosUtil5.listOfObject = new Object[168];
                        BlockPosUtil5.listOfString_2 = new String[168];
                        BlockPosUtil5.doVoid_655();
                        BlockPosUtil5.map = new HashMap<K, V>(13);
                        var11 = BlockPosUtil5.longValue ^ 11270394812124L;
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
                        var20_3 = new String[30];
                        var18_4 = 0;
                        var17_5 = "\u0092SNbw\u00ad\u00e9\u00b1t\u000ej\u0019F\u0087Q\u00ff\u00b7\u009f\u00a4\u0004\u0082\u0098\u00cf\u009e\u0010$\u00d6\u00ba\u009f3\b8\u00f7\u00ba\u00f2\u008c\u0017\u0004\u0082\u00e4\u00f6\u0018\u00ed\u00ad\u0087MY{\u008c-N\f\u00e2\u00bf\u001d\u00ca0\u00c6u\u0099\u00fe\u00fa\u00d6\u00cc>\u00a7\u0018\u00cb\u00f7\u00a0^\u0093\u0090^D|\t\u00dfI\u00e7\u0002\u00d9}\u008a\u0002\u007fH\u00e4\u0007\u0090\u00b6\u0010\u008b\fLM\u00ef\u00e9\u00aa\u0096\u008f\u001bGz\u00c02B\u0090H&\u0014^\n\u00d0\u00daWuT\u00bf\u00cb\u009c~\u008a\u00fbe\u0010/\u00cc}\u00db\u00f1\u0098\u001c\u0001-\b5\u0089\u00c7\u00d2\u00bb\u00b5x\u00b5&\u001b\u0014\u0095\u00ab\u00bdN\u0016\u00b9\u0092\u0015\u0014\u0090\u00acu\u00c3t\u00b7\u00ed\u009a\u001f\u0092\u00e25\u00a7\u00a2J\u00b8[\u0003\u00c0\u00b8E\u0090BL\u00e20\u00d1~\u008e\u00e0X@}\u00dc\u00c5X\u00fb-\u0000\u0011\u00few\u00b0\u00b1\u00ba[\u00a0\u00aa\u0007fS\u0005\u00c74\fRHl\u0099\u00b7n\u0018\u00b7\u00c2\f(e3n\u0086L\u0081\u00cf6\u0018\u00fdf\u00e4\u0097P\u009e\u0014\u00f5\u00e9\u00d8\u0094\u00fa\u009b\u00c0\u0089\u0095\u00be\bFm\u00ac\u00d2b\u00c3H\u00c9$\u0007\u00e4\u0091\u00de\u00d1\u00b7\u00ac\u00e2\u008a\u00ae7\u00b2\u00a2^&\u00fb\u00863\u0018\u00ff\u00c4S\u00f9s V\u00f5e\u00e6S\u00e9\u0087}%k\u0097\u00c0\u009e\u00cf\u00e0{AR\u008b8\u00ca+\f\u00a0\u0082\n)\u0018\u00c5\u00d9c`ab\u00efUZ\u0004[\u007fs\u0088\u00d0\u00e7\u00d3\u0010\u0015\u00c3\n\u00cd\u0019\u0099\u00d5\u001dz\u00d8[E>X\u008e\u00ff\u0010v>\u001eD\u00a2\u00aa\u00c2\u000b\u0010\u009f\r\u008d\u0087\u00a9\u0007YH\u00e0\u0085!T\u00b0\u00df\u0015\u001bB\"\u00c6\u00efm\u00e2\u00a1\u000b\th^!\u0092\u008a\u00f0\u0081\u00c0\u00d7E\u0000%\u00ac\u00c4\u00b3\u0013s\u00ae\u00f1\u0010\u00e0\u0019\u00c5nS\u0080\u00ae\u00a7\u00f1@\u00d5\u009d\u00b8S{\u00f3D\u00de\u0002\\$\u001e\u00a8\u0004\u00132\u0010\n\u009d|\u00c4\u00a4X\u00d2n\u0010FWk\u0000\u00dd\\\u00dcN\u00b4\u000b\u00c7\f\u0095\u0097\u00e7\"0\u00c2\u00d1\u00f9\u0001\u0088?\u00e7\u00be\u00f3\u001c\u00bb\u0098he7\u000em\u0011\u0092\u00dd\u00a3\u0019l*\u009f\u00a8+\u00c9\u00a5\u00a7\u00aax\u000e\u0097g\u00db\u0099\u00acg\u0014\u00a1\u00f1\u001f\u0000\u00f8\f\u009e*(Es\u00b1\u00c8-k\u00fb\u00d8\u0003\u0005\u00f1E\u00be\u00b5\b\u00d2C<Y\u0081/6\u00c7LkkeQb\u00fe\u00f5\u00d4\u00a1C\u0082\u007fu\u00ec\u00e9\u00a5\u0010C\u008c3\u000e\u009c\u00d8\u00bb\u0092\u007f\u00e4^$_\u00d6\u00a8\u00fc\u0018\u00f3Sy\u000ex\u00cb<\u000e\u00e5\u0015\u001di)\u00bfd\u00e3\t\u00bf!\u00a0\u000e\u00f5\r\" \u0083\u000e\u00c6X#V\u00e9\u00c9\u00041\u00d2\u009d\u00fe\u00ddBS\u00cf\u009f\u00ec\u0016\u00e9)\u00a3^}PKRMD\u008b\u0014\u0010X\u00d3`\u00b1'\u0004o5\u00d3$\u000bR\u0007\u00f7\rD\u0010\u00d3\u00b4\u0098J\u0001\u00e7\u00826\u008e:\u00c6\u00d7\u00cc\u001bke\u0010\t\u008a\u00dd\u000b\u00a7Z\u0002\u000b{\u00ab\u00ce(Y\u007fIL8\u0095~\u00b4\u001f\u00ce.M\u0007\u00e6\u009f\u00e1\b\u00e0\u00c4K|\u0003\u0096\u00ca\u0088\u009d\u0010)\u0093\u0099\u0094\u00ea\u0018Z\u00b8uf\u00d9\u00ffK\u0089\u008e/\u00f1\u00e0o\f\u00e9L?\u00abk\b\u0084RaLZ\u0099\u00a3@@\u0016%\u0098\u00aaE9ZNh\u00aa\u0002\u001a^C\u00a3\u00e5e\u00e1J\u00a3\u00ea?6\u00bc\u00c3\u0086\u00c55\u00c7k'8\u00c8U\u00c1\u0015\u0090\u00b4\u0099\u00f6up\u0087_\u00cc`\u00c4q\u00139q\u0081\u00f6\u00ad\u00cb\u007f\u00bc\u0018\u0080\u009d\u0088\u00aa\u008e6@X\u00ba\u0094\u00e2\u00a9\u00ea\u00067\u00b2\u00f1\u00bf\u00f1\u00b9\u00dc:\u00bb\u00e9M\u00dc\u00f1\u0087\u00ce\u007f\u0016\u00f2l\u00f7\u00e8\u00b8\u0094^nj\u00f1\r\u00d3.\u00904\u00a2L\u00bc\u0005\u009e$\u0091\u00dd\u0007\u009f\u00fcr\u00f8\u00a6F\u00be3\u00ab\u0003'\u0090w\u00e8+7\u0010B\u00e5Z\u00fe\u00e0?\u00cb\u0010A;\u00c8\u0095\u00aa\u00d5\u00f6\u00be0\u00a0\u0016\u00ee\u00d4\u0091\u00d5\u00cb\u001d!\u0095\t\u00d4\u0002\u001bF\u00ab\t\u0098U9\u00af\u000e\u00c2\u00d9>\u009a\u009e\\\u0096\u0095\u000e\u001d\u008c\u00da\u008cq\u0007\u00fb\u00de\u0097\u00eb\u00b4\u00e8c\u00e9\u0091T\u00e0H\u00ceV8\u00b0\u009a\u00c0\u0005\u008e\"\u00ac\u0084\u00ea\u009b\u0018V\u00b0\u00b2\u00c5\u00bcg\u00b3\u00ec\u009dN\u009f\u0080\u00ab\u00c3\u00bek\u00cbW4C\u00b0p\u00c6qmt\u0012\u00b7\u0019\u00d9\u0019@C\u0014t\u0080\u00cc\u00ee\u00d7\u00920\u00dc\u000e\u0003_2\u0087\u00a0\u00d1\u0089\u00e6\u00ff\u001d\u00b7\u00b7\u00e5M\u00ce\u0010R\u00c4\u00c0\u0018\u0088\u008c\u0081:<\u008f\u00f9\u0012\u0095\u00ef^\u00ca";
                        var19_6 = "\u0092SNbw\u00ad\u00e9\u00b1t\u000ej\u0019F\u0087Q\u00ff\u00b7\u009f\u00a4\u0004\u0082\u0098\u00cf\u009e\u0010$\u00d6\u00ba\u009f3\b8\u00f7\u00ba\u00f2\u008c\u0017\u0004\u0082\u00e4\u00f6\u0018\u00ed\u00ad\u0087MY{\u008c-N\f\u00e2\u00bf\u001d\u00ca0\u00c6u\u0099\u00fe\u00fa\u00d6\u00cc>\u00a7\u0018\u00cb\u00f7\u00a0^\u0093\u0090^D|\t\u00dfI\u00e7\u0002\u00d9}\u008a\u0002\u007fH\u00e4\u0007\u0090\u00b6\u0010\u008b\fLM\u00ef\u00e9\u00aa\u0096\u008f\u001bGz\u00c02B\u0090H&\u0014^\n\u00d0\u00daWuT\u00bf\u00cb\u009c~\u008a\u00fbe\u0010/\u00cc}\u00db\u00f1\u0098\u001c\u0001-\b5\u0089\u00c7\u00d2\u00bb\u00b5x\u00b5&\u001b\u0014\u0095\u00ab\u00bdN\u0016\u00b9\u0092\u0015\u0014\u0090\u00acu\u00c3t\u00b7\u00ed\u009a\u001f\u0092\u00e25\u00a7\u00a2J\u00b8[\u0003\u00c0\u00b8E\u0090BL\u00e20\u00d1~\u008e\u00e0X@}\u00dc\u00c5X\u00fb-\u0000\u0011\u00few\u00b0\u00b1\u00ba[\u00a0\u00aa\u0007fS\u0005\u00c74\fRHl\u0099\u00b7n\u0018\u00b7\u00c2\f(e3n\u0086L\u0081\u00cf6\u0018\u00fdf\u00e4\u0097P\u009e\u0014\u00f5\u00e9\u00d8\u0094\u00fa\u009b\u00c0\u0089\u0095\u00be\bFm\u00ac\u00d2b\u00c3H\u00c9$\u0007\u00e4\u0091\u00de\u00d1\u00b7\u00ac\u00e2\u008a\u00ae7\u00b2\u00a2^&\u00fb\u00863\u0018\u00ff\u00c4S\u00f9s V\u00f5e\u00e6S\u00e9\u0087}%k\u0097\u00c0\u009e\u00cf\u00e0{AR\u008b8\u00ca+\f\u00a0\u0082\n)\u0018\u00c5\u00d9c`ab\u00efUZ\u0004[\u007fs\u0088\u00d0\u00e7\u00d3\u0010\u0015\u00c3\n\u00cd\u0019\u0099\u00d5\u001dz\u00d8[E>X\u008e\u00ff\u0010v>\u001eD\u00a2\u00aa\u00c2\u000b\u0010\u009f\r\u008d\u0087\u00a9\u0007YH\u00e0\u0085!T\u00b0\u00df\u0015\u001bB\"\u00c6\u00efm\u00e2\u00a1\u000b\th^!\u0092\u008a\u00f0\u0081\u00c0\u00d7E\u0000%\u00ac\u00c4\u00b3\u0013s\u00ae\u00f1\u0010\u00e0\u0019\u00c5nS\u0080\u00ae\u00a7\u00f1@\u00d5\u009d\u00b8S{\u00f3D\u00de\u0002\\$\u001e\u00a8\u0004\u00132\u0010\n\u009d|\u00c4\u00a4X\u00d2n\u0010FWk\u0000\u00dd\\\u00dcN\u00b4\u000b\u00c7\f\u0095\u0097\u00e7\"0\u00c2\u00d1\u00f9\u0001\u0088?\u00e7\u00be\u00f3\u001c\u00bb\u0098he7\u000em\u0011\u0092\u00dd\u00a3\u0019l*\u009f\u00a8+\u00c9\u00a5\u00a7\u00aax\u000e\u0097g\u00db\u0099\u00acg\u0014\u00a1\u00f1\u001f\u0000\u00f8\f\u009e*(Es\u00b1\u00c8-k\u00fb\u00d8\u0003\u0005\u00f1E\u00be\u00b5\b\u00d2C<Y\u0081/6\u00c7LkkeQb\u00fe\u00f5\u00d4\u00a1C\u0082\u007fu\u00ec\u00e9\u00a5\u0010C\u008c3\u000e\u009c\u00d8\u00bb\u0092\u007f\u00e4^$_\u00d6\u00a8\u00fc\u0018\u00f3Sy\u000ex\u00cb<\u000e\u00e5\u0015\u001di)\u00bfd\u00e3\t\u00bf!\u00a0\u000e\u00f5\r\" \u0083\u000e\u00c6X#V\u00e9\u00c9\u00041\u00d2\u009d\u00fe\u00ddBS\u00cf\u009f\u00ec\u0016\u00e9)\u00a3^}PKRMD\u008b\u0014\u0010X\u00d3`\u00b1'\u0004o5\u00d3$\u000bR\u0007\u00f7\rD\u0010\u00d3\u00b4\u0098J\u0001\u00e7\u00826\u008e:\u00c6\u00d7\u00cc\u001bke\u0010\t\u008a\u00dd\u000b\u00a7Z\u0002\u000b{\u00ab\u00ce(Y\u007fIL8\u0095~\u00b4\u001f\u00ce.M\u0007\u00e6\u009f\u00e1\b\u00e0\u00c4K|\u0003\u0096\u00ca\u0088\u009d\u0010)\u0093\u0099\u0094\u00ea\u0018Z\u00b8uf\u00d9\u00ffK\u0089\u008e/\u00f1\u00e0o\f\u00e9L?\u00abk\b\u0084RaLZ\u0099\u00a3@@\u0016%\u0098\u00aaE9ZNh\u00aa\u0002\u001a^C\u00a3\u00e5e\u00e1J\u00a3\u00ea?6\u00bc\u00c3\u0086\u00c55\u00c7k'8\u00c8U\u00c1\u0015\u0090\u00b4\u0099\u00f6up\u0087_\u00cc`\u00c4q\u00139q\u0081\u00f6\u00ad\u00cb\u007f\u00bc\u0018\u0080\u009d\u0088\u00aa\u008e6@X\u00ba\u0094\u00e2\u00a9\u00ea\u00067\u00b2\u00f1\u00bf\u00f1\u00b9\u00dc:\u00bb\u00e9M\u00dc\u00f1\u0087\u00ce\u007f\u0016\u00f2l\u00f7\u00e8\u00b8\u0094^nj\u00f1\r\u00d3.\u00904\u00a2L\u00bc\u0005\u009e$\u0091\u00dd\u0007\u009f\u00fcr\u00f8\u00a6F\u00be3\u00ab\u0003'\u0090w\u00e8+7\u0010B\u00e5Z\u00fe\u00e0?\u00cb\u0010A;\u00c8\u0095\u00aa\u00d5\u00f6\u00be0\u00a0\u0016\u00ee\u00d4\u0091\u00d5\u00cb\u001d!\u0095\t\u00d4\u0002\u001bF\u00ab\t\u0098U9\u00af\u000e\u00c2\u00d9>\u009a\u009e\\\u0096\u0095\u000e\u001d\u008c\u00da\u008cq\u0007\u00fb\u00de\u0097\u00eb\u00b4\u00e8c\u00e9\u0091T\u00e0H\u00ceV8\u00b0\u009a\u00c0\u0005\u008e\"\u00ac\u0084\u00ea\u009b\u0018V\u00b0\u00b2\u00c5\u00bcg\u00b3\u00ec\u009dN\u009f\u0080\u00ab\u00c3\u00bek\u00cbW4C\u00b0p\u00c6qmt\u0012\u00b7\u0019\u00d9\u0019@C\u0014t\u0080\u00cc\u00ee\u00d7\u00920\u00dc\u000e\u0003_2\u0087\u00a0\u00d1\u0089\u00e6\u00ff\u001d\u00b7\u00b7\u00e5M\u00ce\u0010R\u00c4\u00c0\u0018\u0088\u008c\u0081:<\u008f\u00f9\u0012\u0095\u00ef^\u00ca".length();
                        var16_7 = 24;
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
                            var20_3[var18_4++] = BlockPosUtil5.calcString_571(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "SB\u00afX\u00eb\u001b\u00a4j\u00046,\u0088%\u00fa\u008a\u00ed\u0010p\u0085\u00f0Y\u0097^\u009df\u00b0\u0099F\u00ca\u00eb(\u00d5~";
                            var19_6 = "SB\u00afX\u00eb\u001b\u00a4j\u00046,\u0088%\u00fa\u008a\u00ed\u0010p\u0085\u00f0Y\u0097^\u009df\u00b0\u0099F\u00ca\u00eb(\u00d5~".length();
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
                            var20_3[var18_4++] = BlockPosUtil5.calcString_571(var21_9).intern();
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
                BlockPosUtil5.listOfString = var20_3;
                BlockPosUtil5.listOfString_1 = new String[30];
                BlockPosUtil5.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[13];
                var3_13 = 0;
                var4_14 = "\u0011\u000f\b\u00d3\u00b7q\u0017L}\u0082\u00fdj\u00e1iC\u00de\u00c9\u00e3k\u0086z\u00bdi\u00a1\u001bDl\u00f9Q\u0013\u0016\u00ea\u0085\u00fa\"p\u008dB&\u00bb\u00d8\u00d3|\u00e1\r\u00b2\u00f53\u00b7\u0013\u0085\u000e\u00e9\u009c\u00c9\u009e\u00df\u00c1i:\u00ff\u0098\u00c8\u00b5\u0097\u0095\u00c6\u008e\u00a6\u0080\u009cN>\u00ed\u008e?\u00e2\u007f\u00c1g\u00aa\u00c97\u0085@\u00cd^\u001e";
                var5_15 = "\u0011\u000f\b\u00d3\u00b7q\u0017L}\u0082\u00fdj\u00e1iC\u00de\u00c9\u00e3k\u0086z\u00bdi\u00a1\u001bDl\u00f9Q\u0013\u0016\u00ea\u0085\u00fa\"p\u008dB&\u00bb\u00d8\u00d3|\u00e1\r\u00b2\u00f53\u00b7\u0013\u0085\u000e\u00e9\u009c\u00c9\u009e\u00df\u00c1i:\u00ff\u0098\u00c8\u00b5\u0097\u0095\u00c6\u008e\u00a6\u0080\u009cN>\u00ed\u008e?\u00e2\u007f\u00c1g\u00aa\u00c97\u0085@\u00cd^\u001e".length();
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
                    var4_14 = "\u00a8\u00156)a\u00cfG-\u00aaW\u0099Xy\n#f";
                    var5_15 = "\u00a8\u00156)a\u00cfG-\u00aaW\u0099Xy\n#f".length();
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
        BlockPosUtil5.listOfLong = var6_12;
        BlockPosUtil5.listOfInteger = new Integer[13];
        BlockPosUtil5.listOfString[9] = "\u00b4\u00cb\u00ed\u00f1\u00f75\u00ff\u00b5";
        BlockPosUtil5.listOfString[10] = "W[\u0088\u0091\u00b7\u0088\r'";
        BlockPosUtil5.listOfString[17] = "\\0\u00day0{\u00caa\u00a4k\u00aa\u00f9G\u0090\u00d4\u00a7";
        BlockPosUtil5.listOfString[18] = "\u00c9\u00c6\u00da\u00f8GrE\u0080";
        BlockPosUtil5.listOfString[19] = "\u00d2\u0099\u0095\u00ca\u00d4#[\u00db";
        BlockPosUtil5.listOfString[24] = "\u0080\u00c0p\u00b2w'\u00ff\"";
        BlockPosUtil5.listOfString_2[2] = "java/lang/Boolean";
        BlockPosUtil5.listOfString_2[7] = "java/lang/Float";
        BlockPosUtil5.listOfString_2[30] = "java/lang/Void";
        BlockPosUtil5.listOfString_2[33] = "java/lang/Integer";
        BlockPosUtil5.listOfString_2[46] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_301(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_571(byte[] byArray) {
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

    private static String calcString_572(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D96;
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
            BlockPosUtil5.listOfString_1[n2] = BlockPosUtil5.calcString_571(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_777(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockPosUtil5.calcString_572(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_875(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_780(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x392;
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
            BlockPosUtil5.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_781(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockPosUtil5.calcInt_780(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_876(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_782(long l, long l2) {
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
            case 0 -> 61;
            case 1 -> 23;
            case 2 -> 45;
            case 3 -> 38;
            case 4 -> 27;
            case 5 -> 8;
            case 6 -> 51;
            case 7 -> 16;
            case 8 -> 26;
            case 9 -> 5;
            case 10 -> 35;
            case 11 -> 53;
            case 12 -> 43;
            case 13 -> 21;
            case 14 -> 4;
            case 15 -> 29;
            case 16 -> 41;
            case 17 -> 22;
            case 18 -> 46;
            case 19 -> 28;
            case 20 -> 42;
            case 21 -> 44;
            case 22 -> 48;
            case 23 -> 50;
            case 24 -> 62;
            case 25 -> 30;
            case 26 -> 1;
            case 27 -> 10;
            case 28 -> 11;
            case 29 -> 40;
            case 30 -> 49;
            case 31 -> 31;
            case 32 -> 19;
            case 33 -> 3;
            case 34 -> 57;
            case 35 -> 55;
            case 36 -> 63;
            case 37 -> 18;
            case 38 -> 60;
            case 39 -> 47;
            case 40 -> 9;
            case 41 -> 36;
            case 42 -> 34;
            case 43 -> 33;
            case 44 -> 14;
            case 45 -> 2;
            case 46 -> 15;
            case 47 -> 58;
            case 48 -> 25;
            case 49 -> 32;
            case 50 -> 7;
            case 51 -> 59;
            case 52 -> 13;
            case 53 -> 24;
            case 54 -> 20;
            case 55 -> 17;
            case 56 -> 52;
            case 57 -> 12;
            case 58 -> 6;
            case 59 -> 54;
            case 60 -> 56;
            case 61 -> 39;
            case 62 -> 0;
            default -> 37;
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
        BlockPosUtil5.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_655() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "m\u0007\u0015\u001d8qq\u001d\u0017A\"ea\u001e\\P&mg\u001b\u0006\u001d\u03f9";
        objectArray[1] = "\u000b\u000fXL|1\u000b\u000fO\u0010p>\u0011DO\u000ep+\u00165\u001eQ\"`";
        objectArray[2] = Boolean.TYPE;
        BlockPosUtil5.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "}G>_\u0013^a]<\u0003\tJq^w\u0012\rBw[-_\bFbYw\u0220";
        objectArray[4] = "^\u0004+=qx^\u0004<a}wDO<\u007f}bC>n&-";
        objectArray[5] = "]:sy\u0001FA q%\u001bRQ#:4\u001fZW&`y1";
        objectArray[6] = "{:\u0012,R\u0001{:\u0005p^\u000eaq\u0005n^\u001bf\u0000T1\u0007Z";
        objectArray[7] = Float.TYPE;
        BlockPosUtil5.listOfString_2[7] = "java/lang/Float";
        objectArray[8] = "@\u001fkD\nq\\\u0005i\u0018\u0010eL\u0006\"\t\u0014mJ\u0003xD\u0011i_\u0001\"+";
        objectArray[9] = "CFKdIT_\\I8S@O_\u0002)TSI\u001a_/OUEZKduTAVI8hDX@E$\\";
        objectArray[10] = "<#\u0005kKx\"+\u001f$)d%6";
        objectArray[11] = ">tVe_L5{G*>B>pCp";
        objectArray[12] = "F]\u001d\u0007m,ZG\u001f[w8JDTJp+L\u0001\tLk-@A\u001d\u0007L<][\u0013Gx";
        objectArray[13] = "zdr\u007fjqdlh0\rpuwej+v";
        objectArray[14] = "\u0003\u001bp`r\u0006\b\u0014a/\u001e\u0005\u0006\u0016c`2";
        objectArray[15] = "\u0000GukM\u001a\u001c]w7W\u000e\f^<&S\u0006\n[fk^\u001f\u0006\u001bg1V\u0003\u001c\u001bE*M\u0003\u000b`f,S\u001c";
        objectArray[16] = "A\f.+Hb]\u0016,wRvM\u0015gfV~K\u0010=+Sz^\u0012g\u01a8";
        objectArray[17] = "sO";
        objectArray[18] = "%[\u007fu8l9A})\"x)B68%k/\u0007k>>m#G\u007fu\bv%E}:$J/]l2$~";
        objectArray[19] = "&3.q\u0012 -<?>z #3,";
        objectArray[20] = "w0_K\u0003\u0005w0H\u0017\u000f\nm{H\t\u000f\u001fj\n\u001aS[[";
        objectArray[21] = "Hu2_uFTo0\u0003oRDl{\u0012hAB)&\u0014sGNi2_B]Rj\u0006\u0014sGNi2";
        objectArray[22] = "\tOlRoF\u0002@}\u001d\u0012^\u0011GtT";
        objectArray[23] = "f+\u001f9HMf+\beDB|`\b{DW{\u0011X&\u0015";
        objectArray[24] = "\b\u000efzxj\b\u000eq&te\u0012Eq8tp\u00154%`#";
        objectArray[25] = "2\rl*}\b.\u0017nvg\u001c>\u0014%gc\u00148\u0011\u007f*n\r4QYq|\u00158\rCel\u0016\u001c/B";
        objectArray[26] = "$\\@I\u0010\u001d8FB\u0015\n\t(E\t\u0004\u000e\u0001.@SI\u0003\u0018\"\u0000T\u001e\u0011\u001c.C\t.0\r'OS\u000e\r\u0006\u0006OI\u0006\u0005\r9";
        objectArray[27] = "7xcT\u0005\u00147xt\b\t\u001b-3t\u0016\t\u000e*B&HQJ";
        objectArray[28] = "W\u0010\u0007\u0005HUW\u0010\u0010YDZM[\u0010GDOJ*A\u001e\u0013\r";
        objectArray[29] = "<\u0017#@W6 \r!\u001cM\"0\u000ej\rI*6\u000b0@D3:K\u0003\u0002J!2\t7";
        objectArray[30] = Void.TYPE;
        BlockPosUtil5.listOfString_2[30] = "java/lang/Void";
        objectArray[31] = "QY\t\u0017$\u0012MC\u000bK>\u0006]@@Z:\u000e[E\u001a\u00177\u0017W\u0005\u001bM?\u000bM\u0005'W \u0002P_\u0001K/2JB\u0002J";
        objectArray[32] = "~].&\u001d<~]9z\u00113d\u00169d\u0011&cgk?Ig";
        objectArray[33] = Integer.TYPE;
        BlockPosUtil5.listOfString_2[33] = "java/lang/Integer";
        objectArray[34] = "Jkm?dQVqoc~EFr$rzM@w~?\u007fIUu$\u03a4";
        objectArray[35] = "\u001f!\u0003,<,\u001f!\u0014p0#\u0005j\u0014n06\u0002\u001bD;gp";
        objectArray[36] = "ErG\u0011@NErPMLA_9PSLTXH\u0002\u0007\u001d\u0015";
        objectArray[37] = "%\u0001\u00123t?9\u001b\u0010on+)\u0018[~j#/\u001d\u00013o':\u001f[\u0285";
        objectArray[38] = "U6c1\u00119H#;\u0013P4P%";
        objectArray[39] = "L\u000fJ\u0002\u0015JP\u0015H^\u000f^@\u0016\u0003O\u000bVF\u0013Y\u0002\u0006OJS^I\u0013KJ\u0013J\u0002$PO\u0012_\u007f\u0002KW\u0014CK";
        objectArray[40] = "P<\u0004m<=y\u0005\u0018w>ac\u0011\btupd\u0002\u000e1(v\u007f\u0004\u0002q<=X\u0015\u001fk2}lK";
        objectArray[41] = "\u0003\u0006R\t\u001f~\b\tCFx|\u001d\u0002C\rC";
        objectArray[42] = "4)r\u0013$\u000e(3pO>\u001a80;^:\u0012>5a\u00137\u000b2usX7\u000f.)p\u0013;\u0014?.yXx64?`Q38:/pZ9\t\"";
        objectArray[43] = "-\\\u001aC\u0013\u00063T\u0000\f[\u0006)^\u0018KR\u001di\u007f\u0003MQ\u0016&S?WM\u0003+T\tP";
        objectArray[44] = "Q:yz\bEM {&\u0012Q]#07\u0016Y[&jz\u001b@Wfx1\u001bDK:{z\u0017_Z=r1T}Q,k8\u001f";
        objectArray[45] = "\u0010y\f-409@\u001076l#T\u00004}}$G\u0006q {?A\n140\u0018P\u0017+:p,\u000e";
        objectArray[46] = Double.TYPE;
        BlockPosUtil5.listOfString_2[46] = "java/lang/Double";
        objectArray[47] = "M\u0017\u0005\u00015aQ\r\u0007]/uA\u000eLL(fGK\u0017[.xQK!@+{P0\u0016F+g";
        objectArray[48] = "\u000eoJ{S\u001e\u0012uH'I\n\u0002v\u00036M\u0002\u0004sY{\u03e5";
        objectArray[49] = "\u0004Jk\u001cf\u001c\u0018Pi@|\b\bS\"Qx\u0000\u000eVx\u001cu\u0019\u0002\u0016~Wz\r\u000eJ\"{F\f\u0005\\i@q\u001bX|";
        objectArray[50] = "yNL\b[jyN[TWec\u0005[JWpdt\f\u0013\u000e4";
        objectArray[51] = "\byJE['\u0014cH\u0019A3\u0004`\u0003\bE;\u0002eYEH\"\u000e%H\u001dL<\u0013x\u0003\u0019L<\u0003n_El$\u0002eY9L<\u0003n_Xm";
        objectArray[52] = " \"v\u0015Yk<8tIC\u007f,;?XGw*>e\u0015Bs?<?\u0209";
        objectArray[53] = "\u0012\f\u0010)<\u0015\u000e\u0016\u0012u&\u0001\u001e\u0015Yd\"\t\u0018\u0010\u0003)/\u0010\u0014P\u0004~=\u0014\u0018\u0013YN\u001c\u000f\t\u001f\u0003n!\u000e0\u001f\u0019f)\u0005\u000f";
        objectArray[54] = "k^\\-1WwD^q+CgG\u0015`/KaBO-*Ot@\u0015\u021b";
        objectArray[55] = "-#\u0017,my19\u0015pwm!:^ap~'\u007f\u001emke$8\u0013cke-?^Lpx+7\u0019a~x+>\u001eVf|'";
        objectArray[56] = "EQCD\u0011,YKA\u0018\u000b8IH\n\t\u000f0OMPD\u00a9";
        objectArray[57] = "(Z\u001axO\u00184@\u0018$U\f$CS5Q\u0004\"F\tx\\\u001d.\u0006\u001b3\\\u00192Z\u0018xP\u0002#]\u00113\u00139(O\u001a:X\f%D\u0018\u001bR\t2D\u0018";
        objectArray[58] = "4u/M \b(o-\u0011:\u001c8lf\u0000>\u0014>i<M3\r2)=\u0017;\u0011()\u0018\u000f3\u0004>u\u001d\u0017;\u0011(";
        objectArray[59] = "k\n-sPww\u0010//Jcg\u0013d>Nka\u0016>sCrmV?)KnwV%?Hgg\f9srne\u0001//klt\r>";
        objectArray[60] = "W;A^F\u0019K!C\u0002\\\r[\"\b\u0013[\u001e]gS\u0004]\u0000Kgr\u0019Y\tJ";
        objectArray[61] = " ]W:\f\u000f ]@f\u0000\u0000:\u0016@x\u0000\u0015=g\u0012&W^";
        objectArray[62] = "kfysB\u001dkfn/N\u0012q-n1N\u0007v\\?n\u0016Pfol.\\+77=";
        objectArray[63] = "\u007f$NiY{\u007f$Y5UteoY+Uab\u001e\bt\u0001\"";
        objectArray[64] = "h\u0016\u0019=`\u0000w\u0010E%\u000f)[08\u001cB`h\u0016\u0019=`\u0000w\u0010E%";
        objectArray[65] = "\u0010E'\u001dH\u000fV\u0018yR#h+\u001bu[\u001d\u0005\u0014_yS\u001f4\u0016\u0017#^\u001eOS]h\u0000#";
        objectArray[66] = "\n\u001259Hu^@#&yrV\u0011\u001f5\u0013@W\u00018)\u001ftA}:3D\"P\u0003?!I%:\u0019$t\u001f*\u0000\u0005</\u0013\u001b";
        objectArray[67] = "\u0002\u0011b.\u001d0\\Fc4d$\b\\?.\b\u0016\\\u001f`y_A\\\u001f3p\n}\u001aQ05XA";
        objectArray[68] = "{]Lz9O?T\u0011!Pk@ua\t\f {]Lz9O?T\u0011!";
        objectArray[69] = "\u0016k\b>W/_jA}PR\u03d8S\n&_+H+\u000f-Bc/";
        objectArray[70] = "_0$\u001f\u0011I\\5 \b/VH\"\u0017\u0013KDH\u0004\u00060/_J&%\u0014HIA76z";
        objectArray[71] = "zQv$\"\b}H\"#\u0013LsL\\#o]wJG tK\u001eVs<\u007fYy@x-l7zP \"\"\rfH{.\u0013";
        objectArray[72] = "Zg86DmQ\";+#iT;f8Jem5f(N\u0003\n:m,D{\u000f1pd#";
        objectArray[73] = "\u0002s\u000f\u001eU-\u0002r\u001dF*\u01c6ha\u0010KU Uo\u0017\u001e\u0015\\";
        objectArray[74] = "x'v\u001b\u0012\u0017%&'\u0010\"\u0456B%pP^O#0:UE(|92SL\u0019}86\r\"L\"t-[\u0018P:/!j";
        objectArray[75] = "~r,g/%=&.&R!g$.2\u0005\u007f<ys^7,f-)dkq{s";
        objectArray[76] = "\u0018\u0018lv\u0013B\rRimtF\u0018_6m\u0018tO\u001fk3I#\u0004@naNZE[j\n";
        objectArray[77] = "\u0011Xx._(AYn-\u0012Fe8Y\u000byF\u0011Xx._(AYn-\u0012";
        objectArray[78] = "D\u0001nADt\u000f\u0001nDAK\u0001^>\u0019B\u0013\u0014D.\u0017UK\u001bP-\u0016W,\r[<\u00059r\u001bP,\u001dAw\u0010Mdz";
        objectArray[79] = "D\t3\u0019wK\u001f\\r^it\u0012]\u007f!p\u0013\u001ejj\u0014|\u001d\u0006L\u0003\u0014tL\u0016\nzUoH}W2Xp\r\f\teYjt";
        objectArray[80] = "u\u0007(c>hk\u00026cLvj\u0017\u0017w0cf\u001b\tb%rdk #tawWie)r\u0007";
        objectArray[81] = "\u000ehl[Bz\u0005-oF%j\u000e7+Ubzgj0W\\s\u001fo;J\u0014\u0014\u000ehl[Bz\u0005-oF%";
        objectArray[82] = "\u0006z\u0000\u0007)C[{Q\f\u0019\u0436<+D\u001fk\u0012N+FLk";
        objectArray[83] = "R:\u0013ZzJ\u0000{WY#z\u012d\u0001K\u0004w\u001d\u0012p\u0015Sv\u0007k8\u0012I!\u000b\u000fbED0Gk8JZ3\u001d\u0013=AG{zRgCL-\u0002Wl^\u0004J";
        objectArray[84] = "\u001fx7=\u001ctByf6,\u0268%{13Br^-1rS";
        objectArray[85] = "h\u0006M&->2Q@7aZ?Y\\)0\rl\b\t}\\coDZ<898IKp";
        objectArray[86] = "^uS-DD^w\u0000-*W\u0006g@2O[\u0006pS;*IZe\u000b3Z\t\u0006l\u0000_\u0014O\t~T-\u0014MZ~:";
        objectArray[87] = "6\bJ\u0001rf)\u000e\u0016\u0019\u001dC\u00079p9\u001d~4\u0012U\u0011}a2NM";
        objectArray[88] = "o[T2`\u001dk\u001c\u0016:xo*\u0007C0b\u0002V\u0004Lc`^l\u0018T8lo";
        objectArray[89] = "\t[\u0001\\Ss\tZ\u0013\u0004,\u0284c\u001a\u0005\rUe\u001b\u001f\u000e\u0010\u001d\u0002";
        objectArray[90] = "k{#7j\b\"jp~\u001b\u0294\u001bxfgrFbtfcpxuixo%\u0001yi|m\u001b";
        objectArray[91] = "\u001f\u007f\u0018\u007f k\u001ax\u0017+wVF+\tR,,G0\u0015t7?B\u0003\u0014j6*&{\u0014}21^~\u001f`zV";
        objectArray[92] = "/b_*?5sjZ\u0010\u04d8\\8{\u0006{x%y`\u0002\u0010{:&aYh~1;)>";
        objectArray[93] = "}qL-\"K p\u001d&\u0012\u0250GrJ#|M<$Jbm";
        objectArray[94] = "kuq{eUis`b\nDh0^sqSa%cLcOx!\u0012|uJlrkpuNnL";
        objectArray[95] = ":Qk\u001eM\u0003gP:\u0015}l\u0000Rm\u0010\u0013\u0005{\u0004mQ\u0002";
        objectArray[96] = "\u001e*\f0-S_.Bi\u0012VB?\u000f\t\"\u0001\u001f%O`-BDws";
        objectArray[97] = "xB\u001dl4\u000b%CLg\u0004\u00ecBC\u0019~m[<A\u001fot";
        objectArray[98] = "EV+K\u007f_FS/\\ATRD\u001aN,JRc7H*/\u0006^)W&W\u0003U4\u001fAUQU#\u00101VTQ4.";
        objectArray[99] = "\u0007\u001ak%\u000e8\u0005\\3do8\u0014M0.\u0013/\u0003y<)\u0013#\u001fM*U\u00119D\u001b;+\u0014+I\u001cQ1\u000f~\u001f\u0013k-\u0017%\u0013\"";
        objectArray[100] = "\u0004\fB\u0019>?\u0006\u000b\u000f\u0003Lk\t\u001de\u001e0m\u0018\u0000X\u001f\tm\u0002\bP\u00146\u0004]X\u000f\u0005,;\u0006\rNB2\u0004";
        objectArray[101] = "xoa\fEb9k/Uza qXX\n}I3xZ\u0003f16sGK\u0001";
        objectArray[102] = "]-\u0018i#k\\,\u001c7M1\u00071\b*M>\u0003`\u0007aw\"\u001b;\u000bP";
        objectArray[103] = "SB\u001eg[\u000e@_\tj&\u0000XH\f]A\u001c\"P\u0010/MV[\u0011\u000b+&UDN\np^POSB\u0017\u001f\nMX\u0014o\u001a\u0001P\u0010sqI\u0014NO\u0014gB\u0005]!\u0017w\u001a\n\u0013\u001b\u000boA\u0006\"";
        objectArray[104] = "[{yz]#\u0010{y\u007fX\u001c\u0018(9,\\\u001c\u0006%~'\u0011&\u001a=%+ ";
        objectArray[105] = "1:e}\bnl;4v8\u02dc\u000bk!eJ?yk#6J";
        objectArray[106] = "{11C.t)+,WBa~4!A\u0005q\u0017ml\u0015\u007f\"l(&^!\u001f{11C.t)+,WB";
        objectArray[107] = "\u000f)au\u007fF\nhow;&\u0133\u0010; $J\u000ep>a*HJ";
        objectArray[108] = "0y\u00193\u0004'#d\u000e>y/,u\u0015%y7|\"\f3E~:\u007f\u001fC\u001d%}|Ey\u0001=&pt";
        objectArray[109] = ",\u0017\u0002ER!-\u0016\u0006\u001b<y~\n{L\r xZ\u0012CN{*fB\u001aSiu\u001eG\u0011N!\u0012";
        objectArray[110] = "lnG>#Kni\n$Q\u001fa\u007f`35\u0019pb]8\u0014\u0019jjU3+pm>\n#a\u000b6z\u0001<Q";
        objectArray[111] = "`dMo\u000eRg}\u0019h?\u0002iy|b[\u0000oyJc\u007f\nxoNud\tcy'iP\u0015hk@\u007f[\u0004{\u0005";
        objectArray[112] = "%& \bKC{q!\u00122W/k}\b^e{(\"_\n2{' \u000f\b\\.vz\u0000\u00022";
        objectArray[113] = ")\b,|Gjt\t}ww\u04f7\u0013\u000b*r\u0019lh]*3\b";
        objectArray[114] = "\u0014Us'6S\u0002L6#\ty?~\u0016\u0001O~3n\u000fLoPJLt=yI\u000fH";
        objectArray[115] = "mhIdZH0i\u0018oj\u042cWv\u0017-\u0001M.7\f)";
        objectArray[116] = "R\bS\u001cRo\u0007\u000b\u0012O;9V\u000e2U[;A\u001fi\u0011Tn\u0005CVUXf\u0007rT\u001d\u0002k\u0006\t\u0011WI5;L\u0018T\u00028\nM\u0019P\\V";
        objectArray[117] = "\u0005\u000b\u001a_s\u001aQ\u0006\u001cK5vSZ\u0005p*\u000eAKy\bq\u001cQ\\D\rv\u0013\u0005\u000by";
        objectArray[118] = "\rg\u0014}yB\u001f4\u001cgGE\u00070\u0016c?P\u00074\u0016s69\u0004:\u0016t5HB7\u0015iG_\u0012!\u001cv I\u00190\u000f\u0018>Z\u001b5\u0002ixW\u0018(p";
        objectArray[119] = "?q[fDbbp\nmt\u0549\u0005 \u0017nM34!\u0016j\u0013]";
        objectArray[120] = "Z]T\u0019zU\u0007\\\u0005\u0012J\u05e6`UXU-\u0013\u0011\u000b\u000fT7";
        objectArray[121] = "{t2\u000b\f\r&uc\u0000<\u03f0A%~\u0003\u0005\\p$\u007f\u0007[";
        objectArray[122] = "\fy|AF\u0016Qx-Jv@6-.\u000b\u0006DFq&L\u000f)\ryz@\u001bYQq=Iv";
        objectArray[123] = "$[X}/PbV[`]j\fqx\u0011$B;TL`bO8I";
        objectArray[124] = "H08\n/Y[-/\u0007RV_?U\u001e2\u0007_bo\u0002*\\SS";
        objectArray[125] = "C*t#`\u0014\u00021pH7\u0014O (3Z]\u0003y&t3R@\"tHc\u000b]0+0f\u0000@xL";
        objectArray[126] = "6`\u0016\u000bZM)g\u001d\u00023_$c\u0000\u0002tOMa\u0012\u0017_O*w\u0019\u0006L!6`\u0016\u000bZM)g\u001d\u00023";
        objectArray[127] = "Dh%e*<Cqqb\u001bmAo#DgnE\t*f{gC3v;f9 0)jbdX5\"w*\u0003\u0019o ||{\u001cd=4\u001beOq#k|sD`0\u0005";
        objectArray[128] = "w)\u001dRD[#{\u000bMuZ*:2J\u0011H*F\\\u0012E_{/SQ\u001e\rG";
        objectArray[129] = "\u00038)\u001eM_^9x\u0015}\u04359;/\u0010\u0013YBm/Q\u0002";
        objectArray[130] = "}u2\t\u0007C|t6Wi\u0013?i1Y\u0015\u00159\u0004zU\u0016K|g;QX\u0012C";
        objectArray[131] = "\u0001%O\u001c\\IH$\u0006_[4\u021d\u001dMZ\u0000J_`\u0004[I\tX";
        objectArray[132] = "\u000b[aPhU^X \u0003\u0001\u0003\u000f]\u0016\u0007}\r\u001e@6\u001aZ\u000b\u0018]6\r\u0001\r\u001fL=\u0019a\u0005\u0019\u001a0a?\u001d\u001b\u00185P>\u001c\u001fF[";
        objectArray[133] = "Bp\u001cR\t\u007f\\u\u0002R{a]`<B\u001db]f\u000bU{\u007fSq\u0016R\u0019lNf\u001b/";
        objectArray[134] = "~V7!\n\u0015$\u0001:0Fq)\t&.\u0017&zXrr{Hy\u0014 ;\u001f\u0012.\u00191w";
        objectArray[135] = "I3ZQPD\u00142\u000bZ`\u0553sb\u001eI\u0012\u0015\u0001b\u001c\u001a\u0012";
        objectArray[136] = "\u0007a1G\u0014\rZ``L$\u051d=0u_V\\O0w\fV";
        objectArray[137] = "X\u001dB86 Z[\u001ayW!KC\u0014\u000e0&GK\u0019#>&GB\u001eHn`]G\u0004&>aKDIH9%GLF15%CNx,7f@\u0014B0/=L%";
        objectArray[138] = "+\f)g\t]v\rxl9\u04a6\u0011\u0005{nU\fv\u0013p\u007fF";
        objectArray[139] = "\"G\u0017:\n\u007f\u007fFF1:\u0416\u0018\u0016S\"H.j\u0016QqH";
        objectArray[140] = "Zy\u0002OLQZx\u0010\u00173\u02880k\u0018\u0013\r_Ak\u0019\u0001U";
        objectArray[141] = "%Zp3cgx[!8S\u01a9\u001fYv==ad\u000fv|,";
        objectArray[142] = "\u0001e\u0013\ra^\\dB\u0006Q\u0097;4W\u0015#\u000fI4UF#";
        objectArray[143] = "U{#_^O\bzrTn\u025eox%Q\u0000I\u0014.%\u0010\u0011";
        objectArray[144] = "1uR\u0018u>coO\f\u0019;9sV\u000bG<9iRw$ed)\u0002\fa//w?";
        objectArray[145] = "6<C\u0002}8?=@]Bh9:g\u001b8f2)<\t=f=xE\u0005=b?F";
        objectArray[146] = "?\u0016\u000bT^\u007fb\u0017Z_n\u03af\u0005\u0003XH\u000b~u\u0000]L\u001c";
        objectArray[147] = "'fdQxY '1]\u001b\u0123\u001ai7\u000epZc(,\n\u001bY|w-Qc\\wje6";
        objectArray[148] = "0\u0000p8\u007fT6\u0006}\"\u000f]>\fv$X\n`[.H`H P\"paTa_";
        objectArray[149] = "r\u000bv3\u000e\u0017d\u00123718]?\u000f\u001cu/\u0014\u001f<`ZYe\t%%^";
        objectArray[150] = "r<^$\u000e[gv[?iWfz\r<\u0012:/6T2US u\u000f`i\u0003yh\u001d?\u0011\u0006ruUX";
        objectArray[151] = "M:9z>\fR=2sW\u0001P!\fw3\u001d[]4q/\fX:\"z>\u001f6";
        objectArray[152] = "\u0010hq\u0015KHFh0\u0004rH\u0011/P\u001a\tR\u00162j\u001a\u000eB|.1\u001e\u0013\f\u0019.n\u0012M3\u0010hq\u0015KHFh0\u0004r";
        objectArray[153] = ":l\u0019t;F|\"\u001a1izm2\u0018)9-:hNvUC<?L#i\u0005r<\tq";
        objectArray[154] = "$\u0004'\u0019\u0018`1N\"\u0002\u007fd$C}\u0002\u0013Vt\u0003\"Z\u007fc3@xZ@j2C'e";
        objectArray[155] = "g\f6\u000bGf:\rg\u0000w\u012b]\u0004:G\u0010 ,ZmF\nY;\fs\u0016\u0019>-\u0007b\u0005w==_mKM!%\u0004az";
        objectArray[156] = "J\u0003_Pfl\u0017\u0002\u000e[V\u0237p\u0000Y^8j\u000bVY\u001f)";
        objectArray[157] = "\u000bgr/-\f\u000e&|-il\u0569^(%z\u0015U&-.g]2";
        objectArray[158] = "h\f\u0006K^15\rW@nKR\u000f\u0000E\u00007)Y\u0000\u0004\u0011";
        objectArray[159] = "\u0004RmRH\u0015YS<Yx\u01d3>\u0004n\u0018CW\u0001On\u0018FR";
        objectArray[160] = "(\u0016\u0007#5$zWC l\u0014\u03dd-I/=\u007f+T\b49\u0014(KW5bl-@J}\u0005k+D\t u+wM\u0002Lz.x\u001cT<:rq\u00178+4)vTIuc(l-";
        objectArray[161] = "yVx5\u0000nxJ9:03{Qgc\\\u0001+\u0012<507k@a|P?m\u0016l\u0004\rf/\u0010:\u007fH,dN\u0007";
        objectArray[162] = "x\u001cX\u001a&M\u007f]\r\u0016E\u04adE\u0013\u000bE.N<R\u0010AEM#\r\u0011\u001a=H(\u0010Y}";
        objectArray[163] = "%.\"96^x/s2\u0006\u000e\u001f/&+o\u000ea- :v";
        objectArray[164] = "~\u0010\u001f)25 G\u001e3K!t]B)'\u0013 \u001e\u001dqtDhB\u001a%q=)Y\u001eN";
        objectArray[165] = "&\u0016,'^C}R'8nY<ef;\u0003^++r%\u000fQyR~%\u000bSG\u0012z5\u0017_?\u0017q(_8";
        objectArray[166] = "Gnm1t\bYov.\u000f\u000bOPb/m\u001eT7d)`\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[167] = "Hr\u000e7S\u0001\u0013'OpM>\f3R\"OS+,B\"O_\u0016->,\u0002\u0003\u00162OrU\u0002\fK\u0003{\n\u0003L0F1A]q/^wU\u000fK3F,Y>";
    }

    private static Class calcClass_579(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockPosUtil5.calcInt_782(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockPosUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1737(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1738(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1739(long l, long l2) {
        int n = BlockPosUtil5.calcInt_782(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockPosUtil5.calcClass_579(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockPosUtil5.calcClass_579(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockPosUtil5.calcField_1737(clazz3, string2, clazz2)) != null) {
                    BlockPosUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockPosUtil5.calcField_1738(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockPosUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockPosUtil5.calcClass_579(838520759466144L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1737(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1738(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1739(long l, long l2) {
        int n = BlockPosUtil5.calcInt_782(l, l2);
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
                clazz3 = BlockPosUtil5.calcClass_579(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockPosUtil5.calcClass_579(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockPosUtil5.calcMethod_1737(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockPosUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockPosUtil5.calcClass_579(838520759466144L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockPosUtil5.calcMethod_1738(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockPosUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockPosUtil5.calcClass_579(838520759466144L, 0L);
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

    private static MethodHandle calcMethodHandle_579(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'X' || c == '\u00e3' || c == 'H' || c == '\u00f5') {
                field = BlockPosUtil5.calcField_1739(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockPosUtil5.calcMethod_1739(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_778(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockPosUtil5.calcMethodHandle_579(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_877(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockPosUtil5.class, "calcObject_777", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockPosUtil5.class, "calcInt_781", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BlockPosUtil5.class, "calcObject_778", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

