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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.entity.BeaconBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.level.block.entity.SpawnerBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LevelReader;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.world.IMixinBeaconBlockEntity;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.BordersMode;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class ItemUtilsUtil2
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final EnumSetting<BordersMode> enumSetting;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final BooleanSetting booleanSetting_8;
    private final BooleanSetting booleanSetting_9;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting_10;
    private final ColorSetting colorSetting_1;
    private final ColorSetting colorSetting_2;
    private final BooleanSetting booleanSetting_11;
    private final BooleanSetting booleanSetting_12;
    private final ColorSetting colorSetting_3;
    private final ColorSetting colorSetting_4;
    private final BooleanSetting booleanSetting_13;
    private final BooleanSetting booleanSetting_14;
    private final ColorSetting colorSetting_5;
    private final BooleanSetting booleanSetting_15;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1307;

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x2DC90BDEE646L;
        return this.enumSetting.getDisplayValue();
    }

    public ItemUtilsUtil2() {
        long l = longValue ^ 0x676224A29744L;
        ItemUtilsUtil2 itemUtilsUtil2 = this;
        long cfr_ignored_0 = 0x7E838BDAD77F2416L ^ l;
        long cfr_ignored_1 = 0x32E9DF413A8B941DL ^ l;
        super("Borders", "Shows chunk and region borders", ModuleCategory.RENDER);
        ItemUtilsUtil2 itemUtilsUtil22 = this;
        long cfr_ignored_2 = 0x1106BBD02F983CC4L ^ l;
        long cfr_ignored_3 = 0x3209C162D603AE4EL ^ l;
        itemUtilsUtil2.enumSetting = new EnumSetting<BordersMode>("YLevel", "Render position", BordersMode.VOID);
        ItemUtilsUtil2 itemUtilsUtil23 = this;
        long cfr_ignored_4 = 0x6543789ED1A221FFL ^ l;
        long cfr_ignored_5 = 0x3B36BF71F146CC40L ^ l;
        itemUtilsUtil22.booleanSetting_10 = new BooleanSetting("Chunk", "Current chunk border", (4 ^ 5) != 0);
        ItemUtilsUtil2 itemUtilsUtil24 = this;
        long cfr_ignored_6 = 0x68D5304B487AADD0L ^ l;
        long cfr_ignored_7 = 0x290D316568C19042L ^ l;
        long cfr_ignored_8 = 0x286B95321E41161FL ^ l;
        itemUtilsUtil2.colorSetting_2 = new ColorSetting("Color", "Color of the border", ColorUtils.transparency(Color.RED, 64));
        ItemUtilsUtil2 itemUtilsUtil25 = this;
        long cfr_ignored_9 = 0x2FFFFB3ED0FF8C3DL ^ l;
        long cfr_ignored_10 = 0x44030B347CD379BCL ^ l;
        itemUtilsUtil2.booleanSetting_12 = new BooleanSetting("Fill", "Fill the border", (2 & 5) != 0);
        ItemUtilsUtil2 itemUtilsUtil26 = this;
        long cfr_ignored_11 = 0x5568DA6525BAF554L ^ l;
        long cfr_ignored_12 = 0x1B87E54DBE0DE691L ^ l;
        itemUtilsUtil2.booleanSetting_9 = new BooleanSetting("Outline", "Outline the border", (2 ^ 3) != 0);
        ItemUtilsUtil2 itemUtilsUtil27 = this;
        long cfr_ignored_13 = 0x5BB9F2439A08A029L ^ l;
        long cfr_ignored_14 = 0x458E1893FD546065L ^ l;
        itemUtilsUtil2.booleanSetting_1 = new BooleanSetting("MapArt", "Current map art border", (4 ^ 5) != 0);
        ItemUtilsUtil2 itemUtilsUtil28 = this;
        long cfr_ignored_15 = 0x126DABC2E80277C5L ^ l;
        long cfr_ignored_16 = 0x32200F1F04D53219L ^ l;
        long cfr_ignored_17 = 0x2F571020543A5A68L ^ l;
        itemUtilsUtil2.colorSetting_5 = new ColorSetting("Color", "Color of the border", ColorUtils.transparency(Color.YELLOW, 64));
        ItemUtilsUtil2 itemUtilsUtil29 = this;
        long cfr_ignored_18 = 0x7FDAE63AE09796C4L ^ l;
        long cfr_ignored_19 = 0x508249DCE83B247CL ^ l;
        itemUtilsUtil2.booleanSetting_5 = new BooleanSetting("Fill", "Fill the border", 3 >> 2);
        ItemUtilsUtil2 itemUtilsUtil210 = this;
        long cfr_ignored_20 = 0x503352A476C8F9F0L ^ l;
        long cfr_ignored_21 = 0x4C18AFD0342E896DL ^ l;
        itemUtilsUtil2.booleanSetting_7 = new BooleanSetting("Outline", "Outline the border", (3 & 5) != 0);
        ItemUtilsUtil2 itemUtilsUtil211 = this;
        long cfr_ignored_22 = 0x795922DBB2AD6101L ^ l;
        long cfr_ignored_23 = 0x7FC48AE78827BC61L ^ l;
        itemUtilsUtil2.booleanSetting = new BooleanSetting("Region", "Current region border", (4 ^ 5) != 0);
        ItemUtilsUtil2 itemUtilsUtil212 = this;
        long cfr_ignored_24 = 0x126DABC2E80277C5L ^ l;
        long cfr_ignored_25 = 0x32200F1F04D53219L ^ l;
        long cfr_ignored_26 = 0x2F571020543A5A68L ^ l;
        itemUtilsUtil2.colorSetting_4 = new ColorSetting("Color", "Color of the border", ColorUtils.transparency(Color.BLUE, 64));
        ItemUtilsUtil2 itemUtilsUtil213 = this;
        long cfr_ignored_27 = 0x7FDAE63AE09796C4L ^ l;
        long cfr_ignored_28 = 0x508249DCE83B247CL ^ l;
        itemUtilsUtil2.booleanSetting_2 = new BooleanSetting("Fill", "Fill the border", 3 >> 2);
        ItemUtilsUtil2 itemUtilsUtil214 = this;
        long cfr_ignored_29 = 0x503352A476C8F9F0L ^ l;
        long cfr_ignored_30 = 0x4C18AFD0342E896DL ^ l;
        itemUtilsUtil2.booleanSetting_8 = new BooleanSetting("Outline", "Outline the border", (4 ^ 5) != 0);
        ItemUtilsUtil2 itemUtilsUtil215 = this;
        long cfr_ignored_31 = 0x2671456CCACA0D8L ^ l;
        long cfr_ignored_32 = 0x24FF3F664C424F6AL ^ l;
        itemUtilsUtil2.booleanSetting_6 = new BooleanSetting("Axis", "Axis lines", (3 & 5) != 0);
        ItemUtilsUtil2 itemUtilsUtil216 = this;
        long cfr_ignored_33 = 0x126DABC2E80277C5L ^ l;
        long cfr_ignored_34 = 0xBCC46F62BB4F887L ^ l;
        itemUtilsUtil2.colorSetting_3 = new ColorSetting("Color", "Color of the line", Color.GREEN).setAlphaAllowed((2 & 5) != 0);
        ItemUtilsUtil2 itemUtilsUtil217 = this;
        long cfr_ignored_35 = 0x698DE09F0B4C0A41L ^ l;
        long cfr_ignored_36 = 0xDDD6574CF17BFE2L ^ l;
        itemUtilsUtil2.booleanSetting_11 = new BooleanSetting("Beacon", "Beacon effect border", (3 & 5) != 0);
        ItemUtilsUtil2 itemUtilsUtil218 = this;
        long cfr_ignored_37 = 0x126DABC2E80277C5L ^ l;
        long cfr_ignored_38 = 0x32200F1F04D53219L ^ l;
        long cfr_ignored_39 = 0x2F571020543A5A68L ^ l;
        itemUtilsUtil2.colorSetting_1 = new ColorSetting("Color", "Color of the border", ColorUtils.transparency(Color.ORANGE, 64));
        ItemUtilsUtil2 itemUtilsUtil219 = this;
        long cfr_ignored_40 = 0x7FDAE63AE09796C4L ^ l;
        long cfr_ignored_41 = 0x508249DCE83B247CL ^ l;
        itemUtilsUtil2.booleanSetting_15 = new BooleanSetting("Fill", "Fill the border", (3 ^ 3) != 0);
        ItemUtilsUtil2 itemUtilsUtil220 = this;
        long cfr_ignored_42 = 0x503352A476C8F9F0L ^ l;
        long cfr_ignored_43 = 0x4C18AFD0342E896DL ^ l;
        itemUtilsUtil2.booleanSetting_14 = new BooleanSetting("Outline", "Outline the border", (2 ^ 3) != 0);
        ItemUtilsUtil2 itemUtilsUtil221 = this;
        long cfr_ignored_44 = 0x56F078BD0153B73CL ^ l;
        long cfr_ignored_45 = 0x7C057197BA430A14L ^ l;
        itemUtilsUtil2.booleanSetting_13 = new BooleanSetting("SpawnerActivation", "Spawner activation border", (3 & 5) != 0);
        ItemUtilsUtil2 itemUtilsUtil222 = this;
        long cfr_ignored_46 = 0x126DABC2E80277C5L ^ l;
        long cfr_ignored_47 = 0x32200F1F04D53219L ^ l;
        long cfr_ignored_48 = 0x2F571020543A5A68L ^ l;
        itemUtilsUtil2.colorSetting = new ColorSetting("Color", "Color of the border", ColorUtils.transparency(Color.PINK, 64));
        ItemUtilsUtil2 itemUtilsUtil223 = this;
        long cfr_ignored_49 = 0x7FDAE63AE09796C4L ^ l;
        long cfr_ignored_50 = 0x508249DCE83B247CL ^ l;
        itemUtilsUtil2.booleanSetting_4 = new BooleanSetting("Fill", "Fill the border", 5 >> 3);
        ItemUtilsUtil2 itemUtilsUtil224 = this;
        long cfr_ignored_51 = 0x503352A476C8F9F0L ^ l;
        long cfr_ignored_52 = 0x4C18AFD0342E896DL ^ l;
        itemUtilsUtil2.booleanSetting_3 = new BooleanSetting("Outline", "Outline the border", (4 ^ 5) != 0);
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = this.colorSetting_2;
        settingArray[4 ^ 5] = this.booleanSetting_12;
        settingArray[2] = this.booleanSetting_7;
        itemUtilsUtil2.booleanSetting_10.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[2 & 5] = this.colorSetting_5;
        settingArray2[3 >> 1] = this.booleanSetting_5;
        settingArray2[2] = this.booleanSetting_9;
        this.booleanSetting_1.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[3];
        settingArray3[2 & 5] = this.colorSetting_4;
        settingArray3[2 ^ 3] = this.booleanSetting_2;
        settingArray3[2] = this.booleanSetting_8;
        this.booleanSetting.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[5 >> 3] = this.colorSetting_3;
        this.booleanSetting_6.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 ^ 3] = this.colorSetting_1;
        settingArray5[3 >> 1] = this.booleanSetting_15;
        settingArray5[2] = this.booleanSetting_14;
        this.booleanSetting_11.addSubSettings(settingArray5);
        Setting[] settingArray6 = new Setting[3];
        settingArray6[5 >> 3] = this.colorSetting;
        settingArray6[5 >> 2] = this.booleanSetting_4;
        settingArray6[2] = this.booleanSetting_3;
        this.booleanSetting_13.addSubSettings(settingArray6);
        long cfr_ignored_53 = 0x3E184A7E79AAFE39L ^ l;
        Setting[] settingArray7 = new Setting[7];
        settingArray7[5 >> 3] = this.enumSetting;
        settingArray7[3 & 5] = this.booleanSetting_10;
        settingArray7[2] = this.booleanSetting_1;
        settingArray7[3] = this.booleanSetting;
        settingArray7[4] = this.booleanSetting_6;
        settingArray7[5] = this.booleanSetting_11;
        long cfr_ignored_54 = 0x7BE180667ECF08D1L ^ l;
        settingArray7[6] = this.booleanSetting_13;
        this.registerSettings(settingArray7);
    }

    @Subscribe
    private void setEventRender3D(EventRender3D eventRender3D) {
        block25: {
            boolean bl;
            double d;
            double d2;
            double d3;
            String string;
            ItemUtilsUtil2 itemUtilsUtil2;
            long l;
            block24: {
                block28: {
                    boolean bl2;
                    block26: {
                        block27: {
                            double d4;
                            l = longValue ^ 0x2368EBCA5A9FL;
                            itemUtilsUtil2 = iRenderer3D;
                            IRenderer3D iRenderer3D = eventRender3D.getRenderer();
                            string = Search.getString();
                            IRenderer3D iRenderer3D2 = iRenderer3D;
                            iRenderer3D2.begin(eventRender3D.getMatrixStack());
                            iRenderer3D2.setLineWidth(2.0f);
                            Minecraft class_3102 = Globals.Minecraft;
                            LocalPlayer class_7462 = class_3102.player;
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                            d3 = MathUtils.interpolate(((Entity)class_7462).method_23317(), ((Entity)ChatTypeDecoration).xOld, eventRender3D.getPartialTicks());
                            Minecraft SaveAllCommand = Globals.Minecraft;
                            LocalPlayer class_7464 = SaveAllCommand.player;
                            Minecraft class_3105 = Globals.Minecraft;
                            LocalPlayer class_7465 = class_3105.player;
                            double d5 = MathUtils.interpolate(((Entity)class_7464).method_23318(), ((Entity)class_7465).yOld, eventRender3D.getPartialTicks());
                            Minecraft SaveOffCommand = Globals.Minecraft;
                            LocalPlayer class_7466 = SaveOffCommand.player;
                            Minecraft SaveOnCommand = Globals.Minecraft;
                            LocalPlayer class_7467 = SaveOnCommand.player;
                            d2 = MathUtils.interpolate(((Entity)class_7466).method_23321(), ((Entity)class_7467).zOld, eventRender3D.getPartialTicks());
                            d = switch (((BordersMode)((Object)itemUtilsUtil2.enumSetting.getValue())).ordinal()) {
                                default -> throw new MatchException(null, null);
                                case 0 -> WorldUtils.getMinY();
                                case 1 -> d5 + 20.0;
                                case 2 -> d5;
                            };
                            bl2 = (Boolean)itemUtilsUtil2.booleanSetting.getValue();
                            if (string != null) {
                                if (bl2) {
                                    long cfr_ignored_0 = 0x24C99196E1311C91L ^ l;
                                    d5 = Mth.method_15357((double)(d3 / 512.0)) * 512;
                                    long cfr_ignored_1 = 0x19F51D759A0EE099L ^ l;
                                    d4 = Mth.method_15357((double)(d2 / 512.0)) * 512;
                                    iRenderer3D.drawPlane(d5, d, d4, 512.0, 512.0, Direction.UP, (Boolean)itemUtilsUtil2.booleanSetting_2.getValue(), (Boolean)itemUtilsUtil2.booleanSetting_8.getValue(), itemUtilsUtil2.colorSetting_4.getValueRGB());
                                }
                                bl2 = (Boolean)itemUtilsUtil2.booleanSetting_1.getValue();
                            }
                            if (string != null) {
                                if (bl2) {
                                    long cfr_ignored_2 = 0xE5EAFCD7AD68125L ^ l;
                                    long cfr_ignored_3 = 0x2F57542A9B5297B3L ^ l;
                                    d5 = Mth.method_15357((double)((d3 + 64.0) / 128.0)) * 128 - 64;
                                    long cfr_ignored_4 = 0x452D991332A7AAABL ^ l;
                                    long cfr_ignored_5 = 0x2F57542A9B5297B3L ^ l;
                                    d4 = Mth.method_15357((double)((d2 + 64.0) / 128.0)) * 128 - 64;
                                    iRenderer3D.drawPlane(d5, d, d4, 128.0, 128.0, Direction.UP, (Boolean)itemUtilsUtil2.booleanSetting_5.getValue(), (Boolean)itemUtilsUtil2.booleanSetting_7.getValue(), itemUtilsUtil2.colorSetting_5.getValueRGB());
                                }
                                bl2 = (Boolean)itemUtilsUtil2.booleanSetting_10.getValue();
                            }
                            if (string != null) {
                                if (bl2) {
                                    Minecraft NetherFortressStructure = Globals.Minecraft;
                                    LocalPlayer class_7468 = NetherFortressStructure.player;
                                    ChunkPos class_19232 = ((Entity)class_7468).method_31476();
                                    long cfr_ignored_6 = 0x54532E7AEEE06E85L ^ l;
                                    d5 = class_19232.x * 16;
                                    Minecraft class_3109 = Globals.Minecraft;
                                    LocalPlayer class_74610 = class_3109.player;
                                    ChunkPos class_19233 = ((Entity)class_74610).method_31476();
                                    long cfr_ignored_7 = 0x59891CF043886609L ^ l;
                                    d4 = class_19233.z * 16;
                                    iRenderer3D.drawPlane(d5, d, d4, 16.0, 16.0, Direction.UP, (Boolean)itemUtilsUtil2.booleanSetting_12.getValue(), (Boolean)itemUtilsUtil2.booleanSetting_9.getValue(), itemUtilsUtil2.colorSetting_2.getValueRGB());
                                }
                                bl2 = (Boolean)itemUtilsUtil2.booleanSetting_11.getValue();
                            }
                            if (string == null) break block26;
                            if (bl2) break block27;
                            bl = (Boolean)itemUtilsUtil2.booleanSetting_13.getValue();
                            if (string == null) break block24;
                            if (!bl) break block28;
                        }
                        bl2 = false;
                    }
                    for (BlockEntity class_25862 : WorldUtils.getBlockEntities(bl2)) {
                        SpawnerBlockEntity class_26362;
                        BlockEntity class_25863;
                        block32: {
                            boolean bl3;
                            block31: {
                                block29: {
                                    block30: {
                                        bl = (Boolean)itemUtilsUtil2.booleanSetting_11.getValue();
                                        if (string == null) break block24;
                                        if (string == null) break block29;
                                        if (!bl) break block30;
                                        bl3 = class_25862 instanceof BeaconBlockEntity;
                                        if (string == null) break block29;
                                        if (bl3) {
                                            BeaconBlockEntity class_25802 = (BeaconBlockEntity)class_25862;
                                            long cfr_ignored_8 = 0x499F4A9524B23BD3L ^ l;
                                            long cfr_ignored_9 = 0x775A2404055A2283L ^ l;
                                            double d6 = ((IMixinBeaconBlockEntity)class_25802).getLevels() * 10 + 10;
                                            BeaconBlockEntity class_25803 = class_25802;
                                            Minecraft class_31010 = Globals.Minecraft;
                                            ClientLevel NarrationElementOutput = class_31010.level;
                                            AABB InfestedBlock = new AABB(((BlockEntity)class_25803).method_11016()).method_1014(d6).method_1012(0.0, (double)((LevelReader)NarrationElementOutput).method_31605(), 0.0);
                                            iRenderer3D.drawShape(Shapes.method_1078((AABB)InfestedBlock), 0.0, 0.0, 0.0, (Boolean)itemUtilsUtil2.booleanSetting_15.getValue(), (Boolean)itemUtilsUtil2.booleanSetting_14.getValue(), itemUtilsUtil2.colorSetting_1.getValueRGB());
                                        }
                                    }
                                    bl3 = (Boolean)itemUtilsUtil2.booleanSetting_13.getValue();
                                }
                                if (string == null) break block31;
                                if (!bl3) continue;
                                class_25863 = class_25862;
                                if (string == null) break block32;
                                bl3 = class_25863 instanceof SpawnerBlockEntity;
                            }
                            if (!bl3) continue;
                            class_25863 = class_25862;
                        }
                        SpawnerBlockEntity class_26363 = class_26362 = (SpawnerBlockEntity)class_25863;
                        AABB WritableRegistry = new AABB(((BlockEntity)class_26363).method_11016()).method_1014(16.0);
                        iRenderer3D.drawShape(Shapes.method_1078((AABB)WritableRegistry), 0.0, 0.0, 0.0, (Boolean)itemUtilsUtil2.booleanSetting_4.getValue(), (Boolean)itemUtilsUtil2.booleanSetting_3.getValue(), itemUtilsUtil2.colorSetting.getValueRGB());
                        if (string != null) continue;
                    }
                }
                iRenderer3D.end();
                bl = (Boolean)itemUtilsUtil2.booleanSetting_6.getValue();
            }
            if (bl) {
                int n;
                PoseStack class_45872 = eventRender3D.getMatrixStack();
                double d7 = d3 + 500.0;
                double d8 = d3 - 500.0;
                double d9 = d2 + 500.0;
                d3 = d2 - 500.0;
                eventRender3D = new Vec3(0.0, d, 0.0);
                Vec3[] class_243Array = new Vec3[ItemUtilsUtil2.plainSite_1307(10976, 0x793E50AC4D7B83CCL ^ l)];
                class_243Array[3 ^ 3] = new Vec3(d7, d, 0.0);
                class_243Array[4 ^ 5] = new Vec3(d8, d, 0.0);
                class_243Array[2] = new Vec3(0.0, d, d9);
                class_243Array[3] = new Vec3(0.0, d, d3);
                class_243Array[4] = new Vec3(d7, d, d9);
                class_243Array[5] = new Vec3(d8, d, d3);
                long cfr_ignored_10 = 0x2DB2D63106A02C25L ^ l;
                class_243Array[6] = new Vec3(d7, d, d3);
                long cfr_ignored_11 = 0x7FA63FEE261AB0E6L ^ l;
                class_243Array[7] = new Vec3(d8, d, d9);
                iRenderer3D.begin(class_45872);
                Vec3[] class_243Array2 = class_243Array;
                int n2 = class_243Array.length;
                int n3 = n = 5 >> 3;
                while (n3 < n2) {
                    class_45872 = class_243Array2[n];
                    ++n;
                    iRenderer3D.drawLine((Vec3)eventRender3D, (Vec3)class_45872, 4.0f, itemUtilsUtil2.colorSetting_3.getValueRGB());
                    if (string != null) {
                        n3 = n;
                        continue;
                    }
                    break block25;
                }
                iRenderer3D.end();
            }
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
                        ItemUtilsUtil2.longValue = VectorUtil.calcUtil3_2(-6802132888842420463L, 2217378992884110632L, MethodHandles.lookup().lookupClass()).calcLong_10(105048249913368L);
                        ItemUtilsUtil2.listOfObject = new Object[128];
                        ItemUtilsUtil2.listOfString_2 = new String[128];
                        ItemUtilsUtil2.doVoid_465();
                        ItemUtilsUtil2.map = new HashMap<K, V>(13);
                        var11 = ItemUtilsUtil2.longValue ^ 59003189813580L;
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
                        var20_3 = new String[29];
                        var18_4 = 0;
                        var17_5 = "\u00b3\u00ca\u0017\u00e4\u00c4k\u00aa\u00d3\u00c6=H7\u0084\u0016\u0015\u00bc\u0010p\u0082\tf%\u00b7\u00c6J\u008c0\u00b9\u0094\u00ba\u007f\n\u00cb0\u00e8\u00a5\u0011j\u0005\"\u00d5@\u000b\u00c5We\"\u00ab\u009f^\u00bc\u00f2\u00d7\r\u00db4\u00f1\u008a\r\u00e6\u00b9\u00d2\u00de~~\u00bcX+\u00b2[\u0017\u00ce^y\u00d2)\u001c\u0010Kvd\u008f \u00ee\u00fb\u009fe\u00e8\u0087\u0019\u00dc5\u0083\u0097\u001bGn'B8}\u001f\u00bbv#\u00ac\u00c9eG1\u00aea|\u001f](\u00db_Gvgd%\u00bc\u008a(^1\u009c\u008a\u0015\u0082\u00f5\u00a7P\u00cfl\u00a7\u00e24\u00b2\u00a2\u00a6y]\u00d8=\u001a\u000fe\u00b6\u0014\u00balB\u00b7\u0010\u00be\u0016|\u008eJ\u00b51_\u008b\u00af\u00dc\u008c\u00b4\u00e4\u0014f(_\u0095yi\u0093\u00a9\u00b2\u0012\u000e\u0096?\u00fa\u00d9\u0097\u0007\u0000\u0091\u0018\u0096,\u00b7\u00cf\u00a9\u00d2T;\u00c4$\u0010\\L\u0012\u0016w\u001f\u0089T\u00c7$\u00960\u00b9\u00fdlB\u0007V\u00b4cw\u0004\u00da\u00ed\u0080c\u00e6i\u001f3\u00a7\u00a9\u0002\u00a8\u00d2fI\u008a3s\u00fd\u0013\u00ed\u00d3(\u00d8<\u009cn\u00e2\u00d9\u0019\u00b4\u00bcn\u00ee\u00a8\u0088:\u00c4 6\u001e\u00e2'\u00fc\u0007\u00be\u0007J\u009cH?<\u0012\u0010T\u00bd+\u00f2P+\bkhL\u008b\u00f2\u0015\u00f8\u000f\u00a7\u00a3(o\u0006\u00d4\u00d8!.~\u00aeY\u00ff\u0081\u00f7\\dAkET\u00ed\u001b|\u00b3;\u0019\u00dc\u00e9\u0004\u0019\u0089\u00b0\u009f\u00e8w*\u00e3@\u00cdr\u00e8\u00a3\u0010l\u0091T\u00b0\u0083\u000b\u00ad\u00d7\u00dd\u00d4`4\u00c9\u00fbN\u0083\u0010\u00b5\u00a9Oby\u00a9\u00c4\u009bw\u00bd\u00e4i\u001e\u00ee\u009d\u00cd\u0018>\u00a0\u008d\u00a1\u00c6;\f\u00890$\u0017F\u00a2\u001d\u00de\u00b1\u00824B\u0002K\u00b5\u0081n\u0010\u0005\u00ce\u00ea3\\\u00c3\u001c\u00ef\u00bd!\u00c5]\u00d6\u0095f\u00a5(\u008b\u00ab\u00bc\u0080,[o\u00a9\u009d\u00a1\"\u00a7\u000e\u00caU(\u00d3Nc\u001eF\u008b\u0080eFV\u0093\u0003'\\\u001e-\u00d2\u0093\u0088\u00b2\u00f0\u00f5\u00a2\u00a9(\u0098[b?u>\u00b8\u00be\u00f4\u0086\u009a\u00ce`-1\u00dc\u007f\u008c\u000b\u0014\nS\u00e2O\u00fd\u00e6\u0085J\u00b3\u009d\u00fb\u001b\u00fd\u008e\u009bk\u00b83\u0087k0\u0000\u00a2qVt|h\u00d7]6K\u00bd:_\u00f4\u00a2\u00d2\u0098\u0019\u001d\u00cd\u0092/|\u007f2\u00daE\u009a\u0000\u00e3\u0007\u008f\u0014d\u00fftsu\"\u0096\u00a1\u008d\u0002\u00c4\u00d4\u0083\u00ce(\u00ef\u0011ic\u00a8\u00cc\u0088\u0081\u00e4\u0090\u00bfx\"\\\u008eM\u009b\u00bd\u0013\u0014\u0000\b\u00d2\u0017\u00f2{\u001d\u00de\u00cf)]\u0086\u00d0j\u0095\u00db\u0007&\u008d\u00c3(\u0002?Nq\u00ca\u0084\u0094\u00ef\u0089\u00a4g\u0092\u00d1X@Fv\u0088H%\u00ab\u00d924r]\u008f:\u00b3B\u00cf\u00bd\u008aG|\u00f4\u00cf\u00ff[\u00f3\u0010H\u00cd\u009c\u00b9\u0000,7\u00c9\u00edgm\f\u00aa\u00899l\u0018@\u0099*#\u009dg\u00a0\u000b\u00f4\u00de\u00991\u001d\u0082\u00d7\u00f5\u001c\u0092~\u00e9o\u00a62f\u0018\u00ed\u00a6\u00c5dR\u00f7\u00cau\u0097\u00c4\u00d3ny%\u00b1\u008b\u00d6\u00c4\u0081\u00c0G\u00c7P\\\u0010\u0014=\u0088^\u00dd\u00ac\u00c5\u0017^(?=lu\u00b0n(,Z\u008a5-\u00dfv\u00ae\u00d4L\u008e\u00f4\u00d8\u00e5E\u0081E\u00a79N\u00f9%\u00c117z\u00d0\u0005\u00af\u00bf\u00acG\u00b8\u001c\u00f9\u00e2U\u00d5O)\u0010Z0`\u009b\u0015kH\u00bf\f\u00a4~\u00e7&\u00a8&\u009a(D\u0093\u009e#\u00ff}]\u009c\u00ab\u00d9\u00f1)\u00e1\u00ca.\u0091\u00e8\u0090\u00c3\u00beR \u00c09\u00869\u00f8\u00fd\u00c8\u00efs\u00a7\u00c7\u00f3\u00c9\u00b2\u0016'\u0018\u0018\u0010!H_\u00ed\u001c\u00ff\u00c8B0\u00b6\u00d4\u00ca\\\u0010\u008f\u00a2";
                        var19_6 = "\u00b3\u00ca\u0017\u00e4\u00c4k\u00aa\u00d3\u00c6=H7\u0084\u0016\u0015\u00bc\u0010p\u0082\tf%\u00b7\u00c6J\u008c0\u00b9\u0094\u00ba\u007f\n\u00cb0\u00e8\u00a5\u0011j\u0005\"\u00d5@\u000b\u00c5We\"\u00ab\u009f^\u00bc\u00f2\u00d7\r\u00db4\u00f1\u008a\r\u00e6\u00b9\u00d2\u00de~~\u00bcX+\u00b2[\u0017\u00ce^y\u00d2)\u001c\u0010Kvd\u008f \u00ee\u00fb\u009fe\u00e8\u0087\u0019\u00dc5\u0083\u0097\u001bGn'B8}\u001f\u00bbv#\u00ac\u00c9eG1\u00aea|\u001f](\u00db_Gvgd%\u00bc\u008a(^1\u009c\u008a\u0015\u0082\u00f5\u00a7P\u00cfl\u00a7\u00e24\u00b2\u00a2\u00a6y]\u00d8=\u001a\u000fe\u00b6\u0014\u00balB\u00b7\u0010\u00be\u0016|\u008eJ\u00b51_\u008b\u00af\u00dc\u008c\u00b4\u00e4\u0014f(_\u0095yi\u0093\u00a9\u00b2\u0012\u000e\u0096?\u00fa\u00d9\u0097\u0007\u0000\u0091\u0018\u0096,\u00b7\u00cf\u00a9\u00d2T;\u00c4$\u0010\\L\u0012\u0016w\u001f\u0089T\u00c7$\u00960\u00b9\u00fdlB\u0007V\u00b4cw\u0004\u00da\u00ed\u0080c\u00e6i\u001f3\u00a7\u00a9\u0002\u00a8\u00d2fI\u008a3s\u00fd\u0013\u00ed\u00d3(\u00d8<\u009cn\u00e2\u00d9\u0019\u00b4\u00bcn\u00ee\u00a8\u0088:\u00c4 6\u001e\u00e2'\u00fc\u0007\u00be\u0007J\u009cH?<\u0012\u0010T\u00bd+\u00f2P+\bkhL\u008b\u00f2\u0015\u00f8\u000f\u00a7\u00a3(o\u0006\u00d4\u00d8!.~\u00aeY\u00ff\u0081\u00f7\\dAkET\u00ed\u001b|\u00b3;\u0019\u00dc\u00e9\u0004\u0019\u0089\u00b0\u009f\u00e8w*\u00e3@\u00cdr\u00e8\u00a3\u0010l\u0091T\u00b0\u0083\u000b\u00ad\u00d7\u00dd\u00d4`4\u00c9\u00fbN\u0083\u0010\u00b5\u00a9Oby\u00a9\u00c4\u009bw\u00bd\u00e4i\u001e\u00ee\u009d\u00cd\u0018>\u00a0\u008d\u00a1\u00c6;\f\u00890$\u0017F\u00a2\u001d\u00de\u00b1\u00824B\u0002K\u00b5\u0081n\u0010\u0005\u00ce\u00ea3\\\u00c3\u001c\u00ef\u00bd!\u00c5]\u00d6\u0095f\u00a5(\u008b\u00ab\u00bc\u0080,[o\u00a9\u009d\u00a1\"\u00a7\u000e\u00caU(\u00d3Nc\u001eF\u008b\u0080eFV\u0093\u0003'\\\u001e-\u00d2\u0093\u0088\u00b2\u00f0\u00f5\u00a2\u00a9(\u0098[b?u>\u00b8\u00be\u00f4\u0086\u009a\u00ce`-1\u00dc\u007f\u008c\u000b\u0014\nS\u00e2O\u00fd\u00e6\u0085J\u00b3\u009d\u00fb\u001b\u00fd\u008e\u009bk\u00b83\u0087k0\u0000\u00a2qVt|h\u00d7]6K\u00bd:_\u00f4\u00a2\u00d2\u0098\u0019\u001d\u00cd\u0092/|\u007f2\u00daE\u009a\u0000\u00e3\u0007\u008f\u0014d\u00fftsu\"\u0096\u00a1\u008d\u0002\u00c4\u00d4\u0083\u00ce(\u00ef\u0011ic\u00a8\u00cc\u0088\u0081\u00e4\u0090\u00bfx\"\\\u008eM\u009b\u00bd\u0013\u0014\u0000\b\u00d2\u0017\u00f2{\u001d\u00de\u00cf)]\u0086\u00d0j\u0095\u00db\u0007&\u008d\u00c3(\u0002?Nq\u00ca\u0084\u0094\u00ef\u0089\u00a4g\u0092\u00d1X@Fv\u0088H%\u00ab\u00d924r]\u008f:\u00b3B\u00cf\u00bd\u008aG|\u00f4\u00cf\u00ff[\u00f3\u0010H\u00cd\u009c\u00b9\u0000,7\u00c9\u00edgm\f\u00aa\u00899l\u0018@\u0099*#\u009dg\u00a0\u000b\u00f4\u00de\u00991\u001d\u0082\u00d7\u00f5\u001c\u0092~\u00e9o\u00a62f\u0018\u00ed\u00a6\u00c5dR\u00f7\u00cau\u0097\u00c4\u00d3ny%\u00b1\u008b\u00d6\u00c4\u0081\u00c0G\u00c7P\\\u0010\u0014=\u0088^\u00dd\u00ac\u00c5\u0017^(?=lu\u00b0n(,Z\u008a5-\u00dfv\u00ae\u00d4L\u008e\u00f4\u00d8\u00e5E\u0081E\u00a79N\u00f9%\u00c117z\u00d0\u0005\u00af\u00bf\u00acG\u00b8\u001c\u00f9\u00e2U\u00d5O)\u0010Z0`\u009b\u0015kH\u00bf\f\u00a4~\u00e7&\u00a8&\u009a(D\u0093\u009e#\u00ff}]\u009c\u00ab\u00d9\u00f1)\u00e1\u00ca.\u0091\u00e8\u0090\u00c3\u00beR \u00c09\u00869\u00f8\u00fd\u00c8\u00efs\u00a7\u00c7\u00f3\u00c9\u00b2\u0016'\u0018\u0018\u0010!H_\u00ed\u001c\u00ff\u00c8B0\u00b6\u00d4\u00ca\\\u0010\u008f\u00a2".length();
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
                            var20_3[var18_4++] = ItemUtilsUtil2.calcString_334(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00b1\u00f6\u009c\u0097q\u00df\u0096W\u0010\u009e\u000f\u0083R\u0093\u00068\u0010\u00a6\u00c5e\u00a7\b\u00ce{\u00bf\u000e\u00f2\u0090\u0081D]\u00ad\u00ab";
                            var19_6 = "\u00b1\u00f6\u009c\u0097q\u00df\u0096W\u0010\u009e\u000f\u0083R\u0093\u00068\u0010\u00a6\u00c5e\u00a7\b\u00ce{\u00bf\u000e\u00f2\u0090\u0081D]\u00ad\u00ab".length();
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
                            var20_3[var18_4++] = ItemUtilsUtil2.calcString_334(var21_9).intern();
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
                ItemUtilsUtil2.listOfString = var20_3;
                ItemUtilsUtil2.listOfString_1 = new String[29];
                ItemUtilsUtil2.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[15];
                var3_13 = 0;
                var4_14 = "\u00805\u0007\u00df6\u0090\u00ee<\u00d0\u00a4\u00f3G\u00d8c\u00a3\u00caZ N\u0091\u009c\u00c3t\r\u001a\u0004\u00ce\u0085\u00ad\u0080\u00adL\u00a3\u00b9\u0090\u00e7\u0095\u00f9\u0093\u00dc\u0015 %\u0014\u00a7\u00c1\u00a9z\u00d0\u00cfS\u0096\u00feU\u0099\u00dfB\u000b\u009a\u001f\b\u00dc?\u00cf\u00cf\u0013\u00deh\u009cY2R\u001d5g\u008e2\u00c3<i\u00fb\u00a4y0\"uj\u0081\u00d1\u0090\u00a0\u00e4L\u008b2\u00f8s\u00c5\u009d$;\u0017\u0089b";
                var5_15 = "\u00805\u0007\u00df6\u0090\u00ee<\u00d0\u00a4\u00f3G\u00d8c\u00a3\u00caZ N\u0091\u009c\u00c3t\r\u001a\u0004\u00ce\u0085\u00ad\u0080\u00adL\u00a3\u00b9\u0090\u00e7\u0095\u00f9\u0093\u00dc\u0015 %\u0014\u00a7\u00c1\u00a9z\u00d0\u00cfS\u0096\u00feU\u0099\u00dfB\u000b\u009a\u001f\b\u00dc?\u00cf\u00cf\u0013\u00deh\u009cY2R\u001d5g\u008e2\u00c3<i\u00fb\u00a4y0\"uj\u0081\u00d1\u0090\u00a0\u00e4L\u008b2\u00f8s\u00c5\u009d$;\u0017\u0089b".length();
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
                    var4_14 = "A\u0084\u0010J\u000eV\u0092\u00a3\u00e1P\u00f3\u00bb*,b\u000f";
                    var5_15 = "A\u0084\u0010J\u000eV\u0092\u00a3\u00e1P\u00f3\u00bb*,b\u000f".length();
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
        ItemUtilsUtil2.listOfLong = var6_12;
        ItemUtilsUtil2.listOfInteger = new Integer[15];
        ItemUtilsUtil2.listOfString[5] = "\u00ff\u0094K\u00e5\u00c9o\u0088\\";
        ItemUtilsUtil2.listOfString[8] = "0\u009a\u0097\u00c6\u00af\u00d5a\u008f\u0094\u00af\u008e#\u00c1qNU";
        ItemUtilsUtil2.listOfString[10] = "\u00da5\u00f2@a\u00eble";
        ItemUtilsUtil2.listOfString[11] = "\u00ad\u0094H]n76\u00f2";
        ItemUtilsUtil2.listOfString[17] = "mN>\u0095!\u00e0\u00af1L\u00ec\u00c1\u0085>\u00d5$\u009d\u00df\u00ca`D\u00a3_\u00d1b";
        ItemUtilsUtil2.listOfString[24] = "\u00a6\u009e6\u00f0\u00f9uy\u00ea";
        ItemUtilsUtil2.listOfString[26] = "\u0091`\u00bfq\u0087\u00a9M\u00ff";
        ItemUtilsUtil2.listOfString[27] = "[[yE\u00d5\u00a0\u008b\u00b2";
        ItemUtilsUtil2.listOfString_2[1] = "java/lang/Void";
        ItemUtilsUtil2.listOfString_2[3] = "java/lang/Double";
        ItemUtilsUtil2.listOfString_2[7] = "java/lang/Integer";
        ItemUtilsUtil2.listOfString_2[17] = "java/lang/Boolean";
        ItemUtilsUtil2.listOfString_2[29] = "java/lang/Float";
    }

    private static MatchException calcMatchException_5(MatchException matchException) {
        return matchException;
    }

    private static String calcString_334(byte[] byArray) {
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

    private static String calcString_335(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x722;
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
            ItemUtilsUtil2.listOfString_1[n2] = ItemUtilsUtil2.calcString_334(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_528(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemUtilsUtil2.calcString_335(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_579(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_515(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x359F;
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
            ItemUtilsUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_516(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ItemUtilsUtil2.calcInt_515(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_580(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_517(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 4;
            case 2 -> 18;
            case 3 -> 5;
            case 4 -> 15;
            case 5 -> 35;
            case 6 -> 8;
            case 7 -> 21;
            case 8 -> 22;
            case 9 -> 40;
            case 10 -> 62;
            case 11 -> 2;
            case 12 -> 14;
            case 13 -> 52;
            case 14 -> 24;
            case 15 -> 37;
            case 16 -> 51;
            case 17 -> 44;
            case 18 -> 13;
            case 19 -> 46;
            case 20 -> 60;
            case 21 -> 53;
            case 22 -> 25;
            case 23 -> 27;
            case 24 -> 20;
            case 25 -> 54;
            case 26 -> 63;
            case 27 -> 59;
            case 28 -> 56;
            case 29 -> 49;
            case 30 -> 31;
            case 31 -> 26;
            case 32 -> 36;
            case 33 -> 61;
            case 34 -> 3;
            case 35 -> 58;
            case 36 -> 16;
            case 37 -> 10;
            case 38 -> 50;
            case 39 -> 29;
            case 40 -> 17;
            case 41 -> 32;
            case 42 -> 34;
            case 43 -> 38;
            case 44 -> 12;
            case 45 -> 1;
            case 46 -> 0;
            case 47 -> 42;
            case 48 -> 9;
            case 49 -> 23;
            case 50 -> 33;
            case 51 -> 19;
            case 52 -> 11;
            case 53 -> 7;
            case 54 -> 28;
            case 55 -> 30;
            case 56 -> 39;
            case 57 -> 45;
            case 58 -> 57;
            case 59 -> 41;
            case 60 -> 47;
            case 61 -> 48;
            case 62 -> 6;
            default -> 43;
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
        ItemUtilsUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_465() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Y!j\u0015)3E;hI3'U8#X7/S=y\u0015:6_}\u007f^5\"S!#r\t#X7hI>4\u0005\u0017";
        objectArray[1] = Void.TYPE;
        ItemUtilsUtil2.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = "zZaxgxf@c$}lvC(5z\u007fp\u0006s\"|af\u0006K7ae@\\o:f";
        objectArray[3] = Double.TYPE;
        ItemUtilsUtil2.listOfString_2[3] = "java/lang/Double";
        objectArray[4] = "u\u001duo+\u000ei\u0007w31\u001ay\u0004<\"6\t\u007fAa$-\u000fs\u0001uo\n\u001en\u001b{/>";
        objectArray[5] = "Fhw\u001e\t\nMgfQh\u0004Flb\u000b";
        objectArray[6] = "eC_=MUyY]aWAiZ\u0016pSIo_L=VMz]\u0016\u03c9";
        objectArray[7] = Integer.TYPE;
        ItemUtilsUtil2.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = "\u001bC\u0003q2\u0000\u001bC\u0014->\u000f\u0001\b\u00143>\u001a\u0006yFfmZ";
        objectArray[9] = "#M\u0018vL??W\u001a*V+/TQ;R#)Q\u000bv_:%\u0011\f=J>%Q\u0018v}% P\r\u000b[>8V\u0011?";
        objectArray[10] = "\u001fs&\\+h\u0003i$\u00001|\u0013jo\u00115t\u0015o5\\0p\u0000mo\u0122";
        objectArray[11] = "_\u0000}QUAC\u001a\u007f\rOUS\u00194\u001cHFU\\i\u001aS@Y\u001c}Qe[_\u001e\u007f\u001eIgU\u0006n\u0016IS";
        objectArray[12] = "pS8B\u0010]pS/\u001e\u001cRj\u0018/\u0000\u001cGmi\u007f]M";
        objectArray[13] = ".*e\\\u0005\u0001.*r\u0000\t\u000e4ar\u001e\t\u001b3\u0010'AP";
        objectArray[14] = "\u007fbR\u001d?\u001f\u007fbEA3\u0010e)E_3\u0005bX\u0014\u0005a@";
        objectArray[15] = "\u0001_\u0015%TZ\u0001_\u0002yXU\u001b\u0014\u0002gX@\u001ceS8\n\u000b";
        objectArray[16] = "kzeUk+`ut\u001a\u0007(nwvU+";
        objectArray[17] = Boolean.TYPE;
        ItemUtilsUtil2.listOfString_2[17] = "java/lang/Boolean";
        objectArray[18] = "i6\u0015\u0012\u0001-w>\u000f]c1p#";
        objectArray[19] = "\u000f]+dtC\u0011U1+\u0013B\u0000N<q5D";
        objectArray[20] = "h\u0010-\u0006\u00183t\n/Z\u0002'd\tdK\u0006/b\f>\u0006\u000b6nL/^\u000f(s\u0011dZ\u000f(c\u00078\u0006/0b\f>z\u000f(c\u00078\u001b.";
        objectArray[21] = "u\b@BG>i\u0012B\u001e]*y\u0011\t\u000fY\"\u007f\u0014SBT;sTF\u000fV.i\tH\u001eFem\u0015U\u0000QeS7N\u0014\\%X\u001fF\u000fZ%X\u0016H\u000f^\u000et\u000eN\u0018L";
        objectArray[22] = "\u007f\u000f\u0018h7p\u007f\u000f\u000f4;\u007feD\u000f*;jb5[rl";
        objectArray[23] = "\u000bB[X4Q\u000bBL\u00048^\u0011\tL\u001a8K\u0016x\u001bCa\u000f";
        objectArray[24] = "^ge7$y^grk(vD,ru(cC]#,p";
        objectArray[25] = "\f(\r1in\f(\u001amea\u0016c\u001aset\u0011\u0012K,<";
        objectArray[26] = "tP2hXQtP%4T^n\u001b%*TKijtp\u0000";
        objectArray[27] = "\u000f=\u0007}*%\u00042\u00162I(\u0011?\u0019Y|*\u0000,\u0005uk'";
        objectArray[28] = "\u0013A|u\u001e\u0013\u000f[~)\u0004\u0007\u001fX58\u0000\u000f\u0019]ou\r\u0016\u0015\u001d~-\t\b\b@5)\t\b\u0018Viu)\u0010\u0019]o\t\t\b\u0018Vi";
        objectArray[29] = Float.TYPE;
        ItemUtilsUtil2.listOfString_2[29] = "java/lang/Float";
        objectArray[30] = "+E]\u0010v&+EJLz)1\u000eJRz<6\u007f\u001a\u000b(}";
        objectArray[31] = "zYN<=$fCL`'0v@\u0007q #p\u0005Zw;%|EN<\n?`Fzw;%|EN";
        objectArray[32] = "\u0017.N5l\u001a\u000b4Liv\u000e\u001b7\u0007xr\u0006\u001d2]5\u007f\u001f\u0011r\\ow\u0003\u000br~tl\u0003\u001c\t]rr\u001c";
        objectArray[33] = "W:D\u0018\u0005YW:SD\tVMqSZ\tCJ\u0000\u0002\u0003P\u0000";
        objectArray[34] = "Sh%@%\nSh2\u001c)\u0005I#2\u0002)\u0010NRc]}S";
        objectArray[35] = "\u0013%LH\u0014^\u000f?N\u0014\u000eJ\u001f<\u0005\u0005\nB\u00199_H\u000fF\f;\u0005\u0316";
        objectArray[36] = "cg D\n=hh1\u000bw%{o8B";
        objectArray[37] = "R\u001e?pM#N\u0004=,W7^\u0007v=S?X\u0002,p^&TB\u001f2P4\\\u0000+";
        objectArray[38] = "`(\\\u0013^-`(KOR\"zcKQR7}\u0012\u001a\t\u0000";
        objectArray[39] = "$\u001c-Bb\u00029\tu`#\u000f!\u000f";
        objectArray[40] = "<^uaj\n\u0015gi{hV\u000fsyx#G\b`\u007f=~A\u0013fs}j\n4wngdJ\u0000)";
        objectArray[41] = "%5\u0000\u0011we9/\u0002Mmq),I\\iy/)\u0013\u0011d`#i\u0012Kl|9i.K`}\u001f3\u000eSv";
        objectArray[42] = "`IJ9H\u001e|SHeR\nlP\u0003tV\u0002jUY9[\u001bf\u0015XcS\u0007|\u0015dyJ\u001e{yX~V\u000fjI";
        objectArray[43] = "<1I-S\u0013 +KqI\u00070(\u0000`M\u000f6-Z-@\u0016:mHf@\u0012&1K-L\t76Bf\u000f+<'[oD";
        objectArray[44] = "\u0011f6FRX8_*\\P\u0004\"K:_\u001b\u0015%X<\u001aF\u0013>^0ZRX\u0019O-@\\\u0018-\u0011";
        objectArray[45] = "#T0\\\u001fV?N2\u0000\u0005B/My\u0011\u0001J)H#\\\fS%\b1\u0017\fW9T2\\\u0000L(S;\u0017Cn#B\"\u001e\b`-R2\u0015\u0002Q5";
        objectArray[46] = "wmvO\u0003\tkwt\u0013\u0019\u001d{t?\u0002\u001e\u000e}1d\u0015\u0018\u0010k1R\u000e\u001d\u0013jJe\b\u001d\u000f";
        objectArray[47] = "y6\u000b0z\rr\"K\u000fiUuK\rceXb0\bemC\u0019";
        objectArray[48] = "+\u00001Yodr\f*G\u001f:t\u001c5^g<v\t$I\u001favX B gt\tg$%?*\u0018>\u001b#={_X\u001e{cj\u0006g\u0018y2-`b@'#t_dBvd\u0012";
        objectArray[49] = "zy:W1\u0010!|:\u0015\\\u0002-+\u0004\u001260,;#\u000e:\u0004:G\"\u0011bS=-6\u0016\"\u0004A~3\u000e7\u0010:{5\u0006,k";
        objectArray[50] = "im\u0014hMPo$Y<|\u0001\u0012mHo\u001eP(-\\f\u0012-jxKc\u0001\u0017*lBo|";
        objectArray[51] = ";P\u0000\u0015\u0019H`U\u0000Wt\\m\u0012;D\u0010Nmn^V\u0014Br\u0014X@\u000eW\u0000";
        objectArray[52] = ")u,\u000fyBhyh\u001c\u001bXo)v\u0006r[\u0015x'\u001ct\u000ez4+Y ?";
        objectArray[53] = "V#\r\u000bMl\u000er\u0013H#)\u00055%\u0012[2\u0001\u0000\b\u0012D-\u0005%l\u001c^2\u0007s\u0006JSj\u000eIR\u001cB/\u0006w\nM\\lh";
        objectArray[54] = "M\u001fy\u0001\b\u000b\u0011]!\u001c5\u001c\u0011\r \u0016bCIP}z\bB\f\u000fu\u0015DNI[";
        objectArray[55] = "V\u0006\u0013l,7\u000eW\r/Bf\u0005\u0010,x&t\u00056=[B4X\u0010\u001d -xTUI\u0011";
        objectArray[56] = "/k\u0004\u0003G!s)\\\u001ez6sy]\u0014-i+$\u0001xGhn{\b\u0017\u000bd+/";
        objectArray[57] = "\u0000w<\u0018_\u0001Nbj\u0015a\u01da?-c\u000b\u0006\u0004\u0007mb\u0015\r";
        objectArray[58] = "FoO7E\u0012\u0007c\u000b$'1=\u001e8X\u001b_A0\u0016%ZS\u0005#";
        objectArray[59] = "qt\u0019+TPqqM'>\u0007 bD\"iP\u007f?\u001fN\u000f\r>u[/R\u0014(o";
        objectArray[60] = "p\u0011\bK\u0012\u0017.Q\u0000U-\u001b,\u0016\u000bJA)xSS\u0014\u0013~(\u000e\u0015V@\u0010|Z\fP-";
        objectArray[61] = "\n&|o=X\u001e7f#P\u0002\u0007+s?9\u000e>%s/=h\n1w=j\u0002\\</4P";
        objectArray[62] = "\u0018cniz\u001b\u000en!}\u000b\u001e\u000fm*fw\u0018\t\u0000<d1\u0007\u001ci.ud\u0007s";
        objectArray[63] = "\u0012@\\d\u001e_QRUld'2fz@)`\u0012@\\d\u001e_QRUl";
        objectArray[64] = "<\u0004u3bHr\u0011#>\\\u018d\u0003^* ;M;\u001e+>0";
        objectArray[65] = "DKj\u0003x1\u0007Yc\u000b\u0002AdiG.\u0002tQDa\u0012=7CMi";
        objectArray[66] = "*8$\u0003)Cd-r\u000e\u0017\u01ae\u0015l(\u0013jA+4y\r)";
        objectArray[67] = "\u0005\u00009F2kT\u001arH\u000e<\u0005\u001d\u0018Oh?\u0005\u001b/X\u000e3\u0015^}\\08\u0001\u001eB";
        objectArray[68] = "\u0010u\u0002>'UDo\u0011(J^\u0010v;74\\\u0019q\u007fgzM\u0012;\u0010+v\bF\n";
        objectArray[69] = "VAv\f`_E\u001a<\u0010\u001e\u0000UZg\u0019r2\u0002\u001d<D'e\u0002B?\u0006xZ\u0004@nA\u001e";
        objectArray[70] = "BL\u0017e[\u000b\u0013V\\kg\\BQ)h\u001bIN]7}\u000eXL-\u00039\u001c\nBO\u001ez\u0016\f/";
        objectArray[71] = "\u001bM4D$'\u000f\\.\bIi\u0018C\"\u0014\u000eyqM\"\u0019&-\u001b\u001b/A/\u0017\u001bM4D$'\u000f\\.\bI";
        objectArray[72] = "~AbXU\u00160T4Uk\u0435A\u001b=K\f\u0013y[<U\u0007";
        objectArray[73] = "nE/\u0001&ieN`ZLglK=\\ U8\u000fb\u000bLb`\t,Qq2`Yb;-k}Q#G63~N]";
        objectArray[74] = "\u001aR\ni,\u007fTG\\d\u0012z%ZTvn#E\\\u0007\"l\u0013G\u0000\u0002d\"sASVf\u0012";
        objectArray[75] = "^\u001emc\u0000E\u0010\u000b;n>\u0192aD2pY@Y\u00043nR";
        objectArray[76] = "Ao\u0017%Ox\u000fzA(q\u04d5~;\u001b5\fz@cJ+O";
        objectArray[77] = ">\u001f3WSvp\neZm\u03d3\u0001ElD\ns9\u0005mZ\u0001";
        objectArray[78] = "F\f};zp\b\u0019+6D\u02a7yV\"(#uA\u0016#6(";
        objectArray[79] = "I@/;4\\Z\u001be'J\u0003J[>.&1\u001d\u001cepuf\u001dCf1,Y\u001bA7vJ";
        objectArray[80] = "@g4r\\,B,}h-zOkWjWiC~k_L~Al\u000f`@.\u001ate=V,^\u0017";
        objectArray[81] = "\u0010\u001d]\u001d;?^\b\u000b\u0010\u0005\u0419/G\u0002\u000eb:\u0017\u0007\u0003\u0010i";
        objectArray[82] = "*c\u0016O\u0004kiq\u001fG~\f\u0011J5$\u0004;0g\f\u001bG)9o";
        objectArray[83] = "\u0018pw\u0002K\u0012\u000b+=\u001e5F\u0017zb\u001cb\u0016N,6p\u000fLNo`O\tN\u001f(";
        objectArray[84] = "6DOGf}hK^\u0005\u001c\u007f?\u0007LYpMkF\u0017\u0003#\u001ah\u001f\u0014Fz%n\u001dE\u0001\u001c'b\u0007C\u000fsknB\u0017>";
        objectArray[85] = "Z\fW=\tC\n\f\u0007sc\u001bW\u0011\t+\u000f)\u0003UPpcD^U\u0011*\\B\\\u0004VL\u0003\u001f\u0004\u001c\u0003qS\u001fTRi";
        objectArray[86] = "s}#\u0006\u001dV=hu\u000b#\u023bLs \u0019\u001cH5-\u007f\u0007\\";
        objectArray[87] = "\f\u0010TV9,B\u0005\u0002[\u0007\u05303DXFz.\r\u001c\tX9";
        objectArray[88] = "a\u0019WoOja\u001c\u0003c%=0\u000f\nfrjnXR\nK4 \u0010\u00100Xoj\f";
        objectArray[89] = "<}x\u0011\u0006.b\"fQt85dZO\u000f/<qgp\u001d3%u\u0016V\u00199:e,\u0016\r06\u0018";
        objectArray[90] = "5-s7\u00149y5w?{\u007fI?g=\u0019.s\u007fs4\u0015S1*d1\u0006iq>m={";
        objectArray[91] = "\u0007J,\u0002TAZS:\u0018/E[R3\u001fCw\r\u0017m@\u0012 \u000b\u001e/\u0017\u001eOG\u0012jC/";
        objectArray[92] = "1\u0002D\u0012}++SI\u0012\u0006$9\u001egNa 7/KVg75\u000fV*l64\r\u0017@:;l\u0004-Aeu2\u0013IWh:&b";
        objectArray[93] = "2\u0012\u001d\u00171\u0016|\u0007K\u001a\u000f\u02dc\rHB\u0004h\u00135\bC\u001ac";
        objectArray[94] = "I<\u0011|2yL/@pN}B+Oi\"O\u0016n\u00177p\u0018F3Qu#v\u0012gHsN";
        objectArray[95] = "AXeP[\u0004SI0P4\u000b@C#(\u000f\u0016MB-R\t\u0000WW_";
        objectArray[96] = "~U1@a)0@gM_\u03dbA\u000fnS8,yOoM3";
        objectArray[97] = ">E6)hm$\u0014;)\u0013b6Y\u001apu\\[\u0018om|<4Tc((\r";
        objectArray[98] = "\u0005N\nC\u0005\u0013\u0007\f\u0012\u001f:\u000b\u0015\u0011\u0001_F\u001c\u0002%\rXF\u0010\u001e\u0011\u001b$G\u000fFF\u001cNS\b\u0006\u0011`\u001dV\u0010\u0013\u0005\u001b\u0018P\u0018\b~";
        objectArray[99] = "?txJU]-e-J:T:d\u0004_JHSu?RU\u000e9#2\n\\4";
        objectArray[100] = "\u0014huK0mZ}#F\u000e\u0284+2*Xih\u0013r+Fb";
        objectArray[101] = "#,;\u0016bP`>2\u001e\u0018%\u001d\u001e\u0016}b\u00009(!B!\u00120 ";
        objectArray[102] = "w$;UcW462]\u00199@\u000f\u001fyFhw$;UcW462]";
        objectArray[103] = "G\"M\u001bpOL6\r$b\u000bN )Dg\tJ_\u0013Mr\u0017Y#\b\u0015q\b'e\u0016\u001cv\u0017\u0018c\u0014M1q\u001d;J\\hN\u001b9\u001b\u001b\u000eKCg\nB1MA6M$d\fG0HN2\u0001\u001f9rNs\u0011He\u0018\u0018~IA_O\u0014r\u001e\u00160\u0003\u00187J'f\u001eEe\n\\c\u0018M~q";
        objectArray[104] = "\u0006l\u000fx0\u000f\u00157EdN[\tf\u001af\u0019\bY;O\ntQPs\u00185rS\u00014";
        objectArray[105] = "mVf$\u001b5.Do,aPZu\u00065\u000ej|C9v\u001cct";
        objectArray[106] = "I\u0002 \\=\u001dZYj@CBJ\u00191I/p\u001c\\m\u0011}'\u001a\u001alU~^FX4HC";
        objectArray[107] = "79{;\u001d\u001d3f#qs{\u0004\u001a\bM)!79{;\u001d\u001d3f#q";
        objectArray[108] = ")X.]0aw\u001d \u000eY`.O{]\u000e7v\u001a$\u000fYh5\u0013sX66p\u001d ";
        objectArray[109] = "\u0000.6c|h\u0013u|\u007f\u0002<\u000f$#}Uo_v~\u001186V1!.>4\u0007v";
        objectArray[110] = "g&Bn9}l2\u0002Q-.h:\u001bQ({|b\u0010358vd}h+\"l \u0006m-*w[";
        objectArray[111] = "X&\u0015\u001d_l\u00163C\u0010a\u04a4g|J\u000e\u0006i_<K\u0010\r";
        objectArray[112] = "\u0011A\\/i/_T\n\"W\u0573.\u001b\u0003<0*\u0016[\u0002\";";
        objectArray[113] = "k\u001d\u001c4,Po\u0001\u00067H\u0520\f\u0018\u000f%*\u00126X\u001b,&o";
        objectArray[114] = "cB\u001e\u0006\f!-WH\u000b2\u009e\\\u0016\u0012\u0016O#bNC\b\f";
        objectArray[115] = "g&if;\u0015t}#zEJd=xs)x3z#-u/3% l#\u00105'q+E";
        objectArray[116] = "\n\u0019R\u001ahHD\f\u0004\u0017V\u02565C\r\t1M\r\u0003\f\u0017:";
        objectArray[117] = "7 \u0016#Q91+\u001c0l*2'\u00023\u0014?2#\u0002#\u001dV2!\u0004#\u0016iq3\r+lkx2\u000by\u0003'tw_H\u00169(%\u001ewU+!-d";
        objectArray[118] = "z\u0006o\f{\u0000*\u0006?B\u0011Xw\u001b1\u001a}j#_hG\u0011\u0007~_)\u001b.\u0001|\u000en}+Y\"\u001f7B-[sXQGu\u0005b\u0001nAwT%g1\u001c/LpZa\u001c\u007f\u0002\u001a";
        objectArray[119] = "n\u0017NGEI \u0002\u0018J{\u019aQCBW\u0006Ko\u001b\u0013IE";
        objectArray[120] = "\u000b\u0017\u0007MR\u0003E\u0002Q@l\u03c64MX^\u000b\u0006\f\rY@\u0000";
        objectArray[121] = ".7iM\u0011f`\"?@/\u04ce\u0011m6^Hc)-7@C";
        objectArray[122] = "\\U>X\f3WA~g\t`@l`\u0001\u001fR]D}\u0007rnQ\u00139\u0004\u00183G\u0011}gKa]Cz\u001cNgUX\u0001";
        objectArray[123] = "e~PWG$nj\u0010hU`l|7\fP|h\u0003U\f\u0001bc<S\u000eP%\u00059\u000bPA|:?\t\u0001\u0006\u001a?gW\u0010_%9e\u0006W9 a;\u0017\u000e\u0006&cjPh\u0003~={\tW\u0005|l<o\u000eC+ij\u0000P\u0006%:\u0003\u0005\u0015Yu?iS\u0018\u0001|\u0005i\u0012\bV o?\u001fP_\u001a83\u0013\u0007\but?VS9#ib\u0004\u0013B&oj\u001fh";
        objectArray[124] = "\u0000\u000b\u0007?\u0006\u000e\u0003NO8o\u000e\u00127\u000f#V\u000e\u0013\u000e\u000f&\u0002\u0002";
        objectArray[125] = "AoU\tn&\u000fz\u0003\u0004P\u055b~5\n\u001a7#Fu\u000b\u0004<";
        objectArray[126] = "%\rO/>vk\u0018\u0019\"\u0000\u0363\u001aYC?}t$\u0001\u0012!>";
        Object[] objectArray2 = objectArray;
        objectArray[127] = "xdx\u0019\u00195sp8&\u000bqqf\u0003G\u0001f\u0018` ^\u001crrw%\u0017\u0017\u000ba~?]\u001eav{vVghu\"\u007fE\r5c ;&Z;dvvI\u00167!\"G\u001f\u000bjsb<\u001a\rbh\u0019";
    }

    private static Class calcClass_412(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemUtilsUtil2.calcInt_517(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemUtilsUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1236(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1237(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1238(long l, long l2) {
        int n = ItemUtilsUtil2.calcInt_517(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemUtilsUtil2.calcClass_412(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemUtilsUtil2.calcClass_412(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemUtilsUtil2.calcField_1236(clazz3, string2, clazz2)) != null) {
                    ItemUtilsUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemUtilsUtil2.calcField_1237(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemUtilsUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemUtilsUtil2.calcClass_412(385079310721281L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1236(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1237(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1238(long l, long l2) {
        int n = ItemUtilsUtil2.calcInt_517(l, l2);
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
                clazz3 = ItemUtilsUtil2.calcClass_412(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemUtilsUtil2.calcClass_412(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemUtilsUtil2.calcMethod_1236(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemUtilsUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemUtilsUtil2.calcClass_412(385079310721281L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemUtilsUtil2.calcMethod_1237(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemUtilsUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemUtilsUtil2.calcClass_412(385079310721281L, 0L);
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

    private static MethodHandle calcMethodHandle_412(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00b5' || c == '\u00f8' || c == 'j' || c == '\u00c6') {
                field = ItemUtilsUtil2.calcField_1238(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemUtilsUtil2.calcMethod_1238(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_529(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemUtilsUtil2.calcMethodHandle_412(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_581(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ int plainSite_1307(int n, long l) {
        CallSite callSite = siteCS_1307;
        if (callSite == null) {
            callSite = siteCS_1307 = ItemUtilsUtil2.calcCallSite_580(MethodHandles.lookup(), "y", MethodType.fromMethodDescriptorString("(IJ)I", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemUtilsUtil2.class, "calcObject_528", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemUtilsUtil2.class, "calcInt_516", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ItemUtilsUtil2.class, "calcObject_529", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

