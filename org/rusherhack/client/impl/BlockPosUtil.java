/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.BlockPosUtil2;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.HoleESPMode;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.CameraRenderStateUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class BlockPosUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting_1;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Float> numberSetting_1;
    private final ColorSetting colorSetting_1;
    private final List<BlockPos> list;
    private final NumberSetting<Float> numberSetting_2;
    private final EnumSetting<HoleESPMode> enumSetting;
    private final NumberSetting<Float> numberSetting_3;
    private final List<BlockPos> list_1;
    private final NumberSetting<Float> numberSetting_4;
    private final ColorSetting colorSetting_2;
    private final List<BlockPos> list_2;
    private final ColorSetting colorSetting_3;
    private final BooleanSetting booleanSetting_3;
    private final NumberSetting<Float> numberSetting_5;
    private final ColorSetting colorSetting_4;
    private final List<BlockPos> list_3;
    private final BooleanSetting booleanSetting_4;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_748;

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        block14: {
            var2_2 = BlockPosUtil.longValue ^ 39371043723642L;
            var5_3 = this;
            var5_3.list_2.removeIf((Predicate<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onUpdate$0(net.minecraft.core.BlockPos ), (Lnet/minecraft/BlockPos;)Z)((BlockPosUtil)var5_3));
            v0 = Search.getString();
            var5_3.list_3.removeIf((Predicate<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onUpdate$1(net.minecraft.core.BlockPos ), (Lnet/minecraft/BlockPos;)Z)((BlockPosUtil)var5_3));
            var6_4 = Globals.Minecraft;
            var9_5 = var6_4.player;
            var1_1 = WorldUtils.getSphere((Vec3i)((Entity)var9_5).method_24515(), ((Float)var5_3.numberSetting_1.getValue()).floatValue()).iterator();
            var4_6 = v0;
            while (var1_1.hasNext()) {
                this = (BlockPos)var1_1.next();
                v1 = BlockPosUtil.calcBool_2((BlockPos)this);
                if (var4_6 != null) {
                    if (var4_6 != null) {
                        if (v1) {
                            v2 = var5_3.list_2.contains(this);
                            if (var4_6 != null) {
                                if (!v2) {
                                    var5_3.list_2.add((BlockPos)this);
                                    if (var4_6 != null) continue;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 4 sources

                        {
                            v2 = (Boolean)var5_3.booleanSetting.getValue();
                        }
                    }
                    if (var4_6 != null) {
                        if (!v2) continue;
                        v2 = BlockPosUtil.calcBool_4((BlockPos)this);
                    }
                    if (var4_6 != null) {
                        if (!v2) continue;
                        v2 = var5_3.list_3.contains(this);
                    }
                    if (var4_6 != null) {
                        if (v2) continue;
                        v2 = var5_3.list_3.add((BlockPos)this);
                    }
                    if (var4_6 != null) continue;
                }
                break block14;
            }
            v1 = (Boolean)var5_3.booleanSetting_3.getValue();
        }
        if (v1) {
            var12_7 = Globals.Minecraft;
            var15_8 = var12_7.player;
            var1_1 = org.rusherhack.client.BlockPosUtil.calcList_4(((Entity)var15_8).method_24515(), ((Float)var5_3.numberSetting_4.getValue()).floatValue());
            var5_3.list.removeIf((Predicate<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onUpdate$2(java.util.List net.minecraft.core.BlockPos ), (Lnet/minecraft/BlockPos;)Z)(var1_1));
            this = var1_1.iterator();
            while (this.hasNext()) {
                var1_1 = (BlockPos)this.next();
                v3 = BlockPosUtil.calcInt_214(var1_1.method_25503());
                if (var4_6 != null) {
                    if (v3 == -1) continue;
                    v3 = (int)var5_3.list.contains(var1_1);
                }
                if (var4_6 != null) {
                    if (v3 != 0) continue;
                    v3 = (int)var5_3.list.add(var1_1);
                }
                if (var4_6 != null) continue;
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int calcInt_214(BlockPos.class_2339 class_23392) {
        int n;
        long l = longValue ^ 0x62348696C962L;
        String string = Search.getString();
        BlockPos.class_2339 class_23393 = class_23392;
        int n2 = n = WorldUtils.getMinY();
        while (true) {
            BlockState class_26802;
            if (n2 >= 5) return 5;
            class_23393.method_33098(n);
            Minecraft class_3102 = Globals.Minecraft;
            BlockPos.class_2339 class_23394 = class_23393;
            ClientLevel NarrationElementOutput = class_3102.level;
            BlockState class_26803 = class_26802 = ((Level)NarrationElementOutput).method_8320((BlockPos)class_23394);
            Block class_22482 = ((BlockBehaviour.class_4971)class_26803).method_26204();
            BlockState class_26804 = class_26802;
            n2 = ((BlockBehaviour.class_4971)class_26804).method_26215() ? 1 : 0;
            if (string == null) return n2;
            if (string == null) continue;
            if (n2 == 0) {
                int n3 = n;
                if (string == null) return n3;
                if (n3 == WorldUtils.getMinY()) {
                    n3 = class_22482.equals(net.minecraft.world.level.block.Blocks.BEDROCK) ? 1 : 0;
                    if (string == null) return n3;
                    if (n3 != 0) {
                        return -1;
                    }
                }
                n3 = n;
                return n3;
            }
            n2 = ++n;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean calcBool_1(BlockPos class_23382) {
        long l = longValue ^ 0x17075309A1B9L;
        BlockPos class_23383 = class_23382;
        Minecraft class_3102 = Globals.Minecraft;
        BlockPos class_23384 = class_23383.method_10074();
        ClientLevel NarrationElementOutput = class_3102.level;
        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23384);
        Block class_22482 = ((BlockBehaviour.class_4971)class_26802).method_26204();
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        BlockPos class_23385 = class_23383.method_10069(3 ^ 3, 3 & 5, -1);
        ClientLevel NarrationSupplier = MonsterRoomFeature.level;
        BlockState class_26803 = ((Level)NarrationSupplier).method_8320(class_23385);
        Block class_22483 = ((BlockBehaviour.class_4971)class_26803).method_26204();
        Minecraft SaveAllCommand = Globals.Minecraft;
        int n = 3 & 5;
        BlockPos class_23386 = class_23383.method_10069(n, n, 3 ^ 3);
        ClientLevel NarrationThunk = SaveAllCommand.level;
        BlockState class_26804 = ((Level)NarrationThunk).method_8320(class_23386);
        Block class_22484 = ((BlockBehaviour.class_4971)class_26804).method_26204();
        Minecraft class_3105 = Globals.Minecraft;
        int n2 = 5 >> 2;
        BlockPos class_23387 = class_23383.method_10069(3 >> 2, n2, n2);
        ClientLevel ScreenNarrationCollector = class_3105.level;
        BlockState class_26805 = ((Level)ScreenNarrationCollector).method_8320(class_23387);
        Block class_22485 = ((BlockBehaviour.class_4971)class_26805).method_26204();
        Minecraft SaveOffCommand = Globals.Minecraft;
        BlockPos class_23388 = class_23383.method_10069(-1, 3 >> 1, 3 >> 2);
        ClientLevel class_6386 = SaveOffCommand.level;
        BlockState class_26806 = ((Level)class_6386).method_8320(class_23388);
        class_23382 = ((BlockBehaviour.class_4971)class_26806).method_26204();
        String string = Search.getString();
        Minecraft SaveOnCommand = Globals.Minecraft;
        BlockPos class_23389 = class_23383;
        ClientLevel class_6387 = SaveOnCommand.level;
        boolean bl = ((LevelReader)class_6387).method_22347(class_23389);
        if (string == null) return bl;
        if (!bl) return false;
        Minecraft NetherFortressStructure = Globals.Minecraft;
        BlockPos class_233810 = class_23383.method_10084();
        ClientLevel class_6388 = NetherFortressStructure.level;
        bl = ((LevelReader)class_6388).method_22347(class_233810);
        if (string == null) return bl;
        if (!bl) return false;
        Minecraft class_3109 = Globals.Minecraft;
        BlockPos class_233811 = class_23383.method_10084().method_10084();
        ClientLevel net.minecraft.client.gui.narration.package-info = class_3109.level;
        bl = ((LevelReader)net.minecraft.client.gui.narration.package-info).method_22347(class_233811);
        if (string == null) return bl;
        if (!bl) return false;
        bl = BlockPosUtil.calcBool_3(class_22482);
        if (string == null) return bl;
        if (!bl) return false;
        bl = BlockPosUtil.calcBool_3(class_22483);
        if (string == null) return bl;
        if (!bl) return false;
        bl = BlockPosUtil.calcBool_3(class_22484);
        if (string == null) return bl;
        if (!bl) return false;
        bl = BlockPosUtil.calcBool_3(class_22485);
        if (string == null) return bl;
        if (!bl) return false;
        bl = BlockPosUtil.calcBool_3((Block)class_23382);
        if (string == null) return bl;
        if (!bl) return false;
        return (4 ^ 5) != 0;
    }

    private /* synthetic */ boolean lambda$onUpdate$0(BlockPos object) {
        boolean bl;
        block4: {
            block5: {
                float f;
                block2: {
                    block3: {
                        long l = longValue ^ 0x4AE6DF6FB088L;
                        String string = Search.getString();
                        BlockPosUtil blockPosUtil = blockPosUtil2;
                        BlockPosUtil blockPosUtil2 = object;
                        object = blockPosUtil;
                        float f2 = Vec3Util.calcFloat_5((Vec3i)blockPosUtil2) - ((Float)object.numberSetting_1.getValue()).floatValue();
                        f = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                        if (string == null) break block2;
                        if (f > 0) break block3;
                        bl = BlockPosUtil.calcBool_2((BlockPos)blockPosUtil2);
                        if (string == null) break block4;
                        if (bl) break block5;
                    }
                    f = 1.0f;
                }
                return (boolean)f;
            }
            bl = false;
        }
        return bl;
    }

    private static /* synthetic */ boolean lambda$onUpdate$2(List list, BlockPos object) {
        boolean bl;
        block4: {
            boolean bl2;
            block5: {
                boolean bl3;
                block2: {
                    block3: {
                        long l = longValue ^ 0x44B836E41580L;
                        String string = Search.getString();
                        List list2 = list;
                        list = object;
                        object = list2;
                        bl3 = object.contains(list);
                        if (string == null) break block2;
                        if (!bl3) break block3;
                        boolean bl2 = BlockPosUtil.calcInt_214(list.method_25503());
                        bl2 = -1 != 0;
                        if (string == null) break block4;
                        if (bl != bl2) break block5;
                    }
                    bl3 = true;
                }
                return bl3;
            }
            boolean bl2 = false;
            bl2 = true;
        }
        return bl;
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x24FF3D8A1967L;
        long cfr_ignored_0 = 0x168B04EA01E7AB62L ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[3 ^ 3] = this.list_2.size();
        return String.format("Holes: %s", objectArray);
    }

    private /* synthetic */ boolean lambda$onUpdate$1(BlockPos object) {
        boolean bl;
        block4: {
            block5: {
                int n;
                block2: {
                    block3: {
                        long l = longValue ^ 0x71715088C9A8L;
                        String string = Search.getString();
                        BlockPosUtil blockPosUtil = blockPosUtil2;
                        BlockPosUtil blockPosUtil2 = object;
                        object = blockPosUtil;
                        n = ((Boolean)object.booleanSetting.getValue()).booleanValue();
                        if (string == null) break block2;
                        if (n == 0) break block3;
                        float f = Vec3Util.calcFloat_5((Vec3i)blockPosUtil2) - ((Float)object.numberSetting_1.getValue()).floatValue();
                        n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                        if (string == null) break block2;
                        if (n > 0) break block3;
                        bl = BlockPosUtil.calcBool_4((BlockPos)blockPosUtil2);
                        if (string == null) break block4;
                        if (bl) break block5;
                    }
                    n = 1;
                }
                return n != 0;
            }
            bl = false;
        }
        return bl;
    }

    public BlockPosUtil() {
        long l = longValue ^ 0xC93C8E1F7BAL;
        long cfr_ignored_0 = 0x41320A9C206D5BD7L ^ l;
        long cfr_ignored_1 = 0x653CFBFAD8C234D1L ^ l;
        super("HoleESP", "ESP for crystal-safe holes", ModuleCategory.RENDER);
        BlockPosUtil blockPosUtil = this;
        long cfr_ignored_2 = 0x6492189C8F45D322L ^ l;
        this.numberSetting_1 = new NumberSetting<Float>("Range", Float.valueOf(6.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        BlockPosUtil blockPosUtil2 = this;
        long cfr_ignored_3 = 0x463557521BBA0F47L ^ l;
        blockPosUtil.numberSetting_5 = new NumberSetting<Float>("Height", Float.valueOf(0.01f), Float.valueOf(0.01f), Float.valueOf(1.0f));
        BlockPosUtil blockPosUtil3 = this;
        long cfr_ignored_4 = 0x4B8926E4C2D083ADL ^ l;
        this.booleanSetting_4 = new BooleanSetting("Outline", 5 >> 2);
        BlockPosUtil blockPosUtil4 = this;
        long cfr_ignored_5 = 0x4DA55F8E90D86A24L ^ l;
        this.numberSetting_3 = new NumberSetting<Float>("Thickness", Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(5.0f));
        BlockPosUtil blockPosUtil5 = this;
        long cfr_ignored_6 = 0x7187B97BAEC85DBDL ^ l;
        this.booleanSetting_1 = new BooleanSetting("Glow", (3 ^ 3) != 0);
        BlockPosUtil blockPosUtil6 = this;
        long cfr_ignored_7 = 0x3534AE4562BA427L ^ l;
        this.enumSetting = new EnumSetting<HoleESPMode>("Mode", HoleESPMode.BOTTOM);
        BlockPosUtil blockPosUtil7 = this;
        long cfr_ignored_8 = 0x142610F722E2D61BL ^ l;
        this.numberSetting = new NumberSetting<Float>("Height", Float.valueOf(1.0f), Float.valueOf(0.01f), Float.valueOf(2.0f));
        BlockPosUtil blockPosUtil8 = this;
        long cfr_ignored_9 = 0x461FF15D5FB46CCEL ^ l;
        this.booleanSetting = new BooleanSetting("Doubles", 3 >> 2);
        BlockPosUtil blockPosUtil9 = this;
        long cfr_ignored_10 = 0x1AEA921C53465218L ^ l;
        long cfr_ignored_11 = 0x2D91C0E46AB3B972L ^ l;
        this.colorSetting_2 = new ColorSetting("ObsidianColor", ColorUtils.transparency(Color.RED, 35));
        BlockPosUtil blockPosUtil10 = this;
        long cfr_ignored_12 = 0x2529CCA9EDD43D85L ^ l;
        long cfr_ignored_13 = 0x15D7821B99271D91L ^ l;
        this.colorSetting_1 = new ColorSetting("BedrockColor", ColorUtils.transparency(Color.GREEN, 35));
        BlockPosUtil blockPosUtil11 = this;
        long cfr_ignored_14 = 0x263014AB48ED8D1AL ^ l;
        long cfr_ignored_15 = 0x15D7821B99271D91L ^ l;
        this.colorSetting = new ColorSetting("DoubleColor", ColorUtils.transparency(Color.YELLOW, 35)).setVisibility(this.booleanSetting::getValue);
        BlockPosUtil blockPosUtil12 = this;
        long cfr_ignored_16 = 0x1EB9823B27C7BE59L ^ l;
        blockPosUtil12.booleanSetting_2 = new BooleanSetting("CityESP", (3 & 4) != 0);
        BlockPosUtil blockPosUtil13 = this;
        long cfr_ignored_17 = 0x676D929F804A8E7CL ^ l;
        this.numberSetting_2 = new NumberSetting<Float>("Range", Float.valueOf(6.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        BlockPosUtil blockPosUtil14 = this;
        long cfr_ignored_18 = 0x1A114B2946E5308FL ^ l;
        long cfr_ignored_19 = 0x32FEEFF7587D883L ^ l;
        blockPosUtil13.colorSetting_4 = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, 100));
        BlockPosUtil blockPosUtil15 = this;
        long cfr_ignored_20 = 0x6E82CD35A7CBD028L ^ l;
        this.booleanSetting_3 = new BooleanSetting("VoidESP", (2 & 5) != 0);
        BlockPosUtil blockPosUtil16 = this;
        long cfr_ignored_21 = 0x67640B5AADDD737FL ^ l;
        this.numberSetting_4 = new NumberSetting<Float>("Range", Float.valueOf(6.0f), Float.valueOf(1.0f), Float.valueOf(10.0f));
        BlockPosUtil blockPosUtil17 = this;
        long cfr_ignored_22 = 0x8C03BD485D73BC2L ^ l;
        long cfr_ignored_23 = 0x6197EE4443A53DBAL ^ l;
        this.colorSetting_3 = new ColorSetting("Color", ColorUtils.transparency(Color.MAGENTA, 100));
        BlockPosUtil blockPosUtil18 = this;
        this.list_2 = new ArrayList<BlockPos>();
        BlockPosUtil blockPosUtil19 = this;
        this.list_3 = new ArrayList<BlockPos>();
        BlockPosUtil blockPosUtil20 = this;
        this.list_1 = new ArrayList<BlockPos>();
        BlockPosUtil blockPosUtil21 = this;
        this.list = new ArrayList<BlockPos>();
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[2 & 5] = this.numberSetting_3;
        this.booleanSetting_4.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 >> 2] = this.enumSetting;
        settingArray2[2 ^ 3] = this.numberSetting;
        this.booleanSetting_1.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[3 >> 2] = this.numberSetting_2;
        settingArray3[3 >> 1] = this.colorSetting_4;
        this.booleanSetting_2.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[2];
        settingArray4[3 & 4] = this.numberSetting_4;
        settingArray4[2 ^ 3] = this.colorSetting_3;
        this.booleanSetting_3.addSubSettings(settingArray4);
        long cfr_ignored_24 = 0x1E61250B88774EB9L ^ l;
        Setting[] settingArray5 = new Setting[10];
        settingArray5[3 & 4] = this.numberSetting_1;
        settingArray5[2 ^ 3] = this.numberSetting_5;
        settingArray5[2] = this.booleanSetting_4;
        settingArray5[3] = this.booleanSetting_1;
        settingArray5[4] = this.booleanSetting;
        settingArray5[5] = this.colorSetting_2;
        long cfr_ignored_25 = 0x329578A95AC1F716L ^ l;
        settingArray5[6] = this.colorSetting_1;
        long cfr_ignored_26 = 0x3D158288315D4F88L ^ l;
        settingArray5[7] = this.colorSetting;
        long cfr_ignored_27 = 0x27C225F9426E5925L ^ l;
        settingArray5[8] = this.booleanSetting_2;
        long cfr_ignored_28 = 0x8F099F6FCA2697FL ^ l;
        settingArray5[9] = this.booleanSetting_3;
        this.registerSettings(settingArray5);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean calcBool_2(BlockPos class_23382) {
        long l = longValue ^ 0x7C0E18218D4L;
        BlockPos class_23383 = class_23382;
        Minecraft class_3102 = Globals.Minecraft;
        BlockPos class_23384 = class_23383.method_10074();
        ClientLevel NarrationElementOutput = class_3102.level;
        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23384);
        Block class_22482 = ((BlockBehaviour.class_4971)class_26802).method_26204();
        String string = Search.getString();
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        BlockPos class_23385 = class_23383.method_10069(5 >> 3, 3 ^ 3, -1);
        ClientLevel NarrationSupplier = MonsterRoomFeature.level;
        BlockState class_26803 = ((Level)NarrationSupplier).method_8320(class_23385);
        Block class_22483 = ((BlockBehaviour.class_4971)class_26803).method_26204();
        Minecraft SaveAllCommand = Globals.Minecraft;
        BlockPos class_23386 = class_23383.method_10069(3 & 5, 3 ^ 3, 3 & 4);
        ClientLevel NarrationThunk = SaveAllCommand.level;
        BlockState class_26804 = ((Level)NarrationThunk).method_8320(class_23386);
        Block class_22484 = ((BlockBehaviour.class_4971)class_26804).method_26204();
        Minecraft class_3105 = Globals.Minecraft;
        BlockPos class_23387 = class_23383.method_10069(3 >> 2, 3 & 4, 2 ^ 3);
        ClientLevel ScreenNarrationCollector = class_3105.level;
        BlockState class_26805 = ((Level)ScreenNarrationCollector).method_8320(class_23387);
        Block class_22485 = ((BlockBehaviour.class_4971)class_26805).method_26204();
        Minecraft SaveOffCommand = Globals.Minecraft;
        BlockPos class_23388 = class_23383.method_10069(-1, 2 & 5, 3 >> 2);
        ClientLevel class_6386 = SaveOffCommand.level;
        BlockState class_26806 = ((Level)class_6386).method_8320(class_23388);
        class_23382 = ((BlockBehaviour.class_4971)class_26806).method_26204();
        Minecraft SaveOnCommand = Globals.Minecraft;
        BlockPos class_23389 = class_23383;
        ClientLevel class_6387 = SaveOnCommand.level;
        boolean bl = ((LevelReader)class_6387).method_22347(class_23389);
        if (string == null) return bl;
        if (!bl) return false;
        Minecraft NetherFortressStructure = Globals.Minecraft;
        BlockPos class_233810 = class_23383.method_10084();
        ClientLevel class_6388 = NetherFortressStructure.level;
        bl = ((LevelReader)class_6388).method_22347(class_233810);
        if (string == null) return bl;
        if (!bl) return false;
        Minecraft class_3109 = Globals.Minecraft;
        BlockPos class_233811 = class_23383.method_10084().method_10084();
        ClientLevel net.minecraft.client.gui.narration.package-info = class_3109.level;
        bl = ((LevelReader)net.minecraft.client.gui.narration.package-info).method_22347(class_233811);
        if (string == null) return bl;
        if (!bl) return false;
        bl = BlockPosUtil.calcBool_3(class_22482);
        if (string == null) return bl;
        if (!bl) return false;
        bl = BlockPosUtil.calcBool_3(class_22483);
        if (string == null) return bl;
        if (!bl) return false;
        bl = BlockPosUtil.calcBool_3(class_22484);
        if (string == null) return bl;
        if (!bl) return false;
        bl = BlockPosUtil.calcBool_3(class_22485);
        if (string == null) return bl;
        if (!bl) return false;
        bl = BlockPosUtil.calcBool_3((Block)class_23382);
        if (string == null) return bl;
        if (!bl) return false;
        return (2 ^ 3) != 0;
    }

    private static boolean calcBool_3(Block class_22482) {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x15B53FD720ABL;
                        String string = Search.getString();
                        bl2 = class_22482.equals(net.minecraft.world.level.block.Blocks.OBSIDIAN);
                        if (string == null) break block2;
                        if (bl2) break block3;
                        bl = class_22482.equals(net.minecraft.world.level.block.Blocks.BEDROCK);
                        if (string == null) break block4;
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

    public static boolean calcBool_4(BlockPos class_23382) {
        long l = longValue ^ 0x613BBBC11022L;
        if (BlockPosUtil.calcclass_2338(class_23382) != null) {
            return 3 >> 1;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventRender3D(EventRender3D var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[UNCONDITIONALDOLOOP]], but top level block is 4[WHILELOOP]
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

    /*
     * Unable to fully structure code
     */
    private void doDouble(double var1_2, double var3_3, double var5_4, double var7_5, double var9_6, double var11_7, int var13_8) {
        var14_9 = BlockPosUtil.longValue ^ 19814572517479L;
        var18_10 = this;
        var17_11 = CameraRenderStateUtil.CONST_935;
        var16_12 = Search.getString();
        v0 = var0_1 = ((HoleESPMode)var18_10.enumSetting.getValue()).equals((Object)HoleESPMode.BOTTOM);
        if (var16_12 != null) {
            v0 = v0 != 0 ? ColorUtils.transparency(var13_8, 3 & 4) : var13_8;
        }
        var19_13 = v0;
        v1 = var0_1;
        if (var16_12 == null) ** GOTO lbl17
        if (v1 != 0) {
            v2 = var13_8;
        } else {
            v1 = var13_8;
lbl17:
            // 2 sources

            v2 = ColorUtils.transparency(v1, 2 & 5);
        }
        var0_1 = v2;
        var7_5 = var1_2 + var7_5;
        var9_6 = var3_3 + var9_6;
        var11_7 = var5_4 + var11_7;
        var48_14 = var0_1;
        var46_15 = var11_7;
        var44_16 = var3_3;
        var42_17 = var1_2;
        var41_18 = var0_1;
        var39_19 = var11_7;
        var37_20 = var3_3;
        var35_21 = var7_5;
        var34_22 = var0_1;
        var32_23 = var5_4;
        var30_24 = var3_3;
        var28_25 = var7_5;
        var27_26 = var0_1;
        var25_27 = var5_4;
        var23_28 = var3_3;
        var21_29 = var1_2;
        var20_30 = var17_11;
        var20_30.drawQuad(var21_29, var23_28, var25_27, var27_26, var28_25, var30_24, var32_23, var34_22, var35_21, var37_20, var39_19, var41_18, var42_17, var44_16, var46_15, var48_14);
        var79_31 = var19_13;
        var77_32 = var11_7;
        var75_33 = var9_6;
        var73_34 = var1_2;
        var72_35 = var19_13;
        var70_36 = var11_7;
        var68_37 = var9_6;
        var66_38 = var7_5;
        var65_39 = var19_13;
        var63_40 = var5_4;
        var61_41 = var9_6;
        var59_42 = var7_5;
        var58_43 = var19_13;
        var56_44 = var5_4;
        var54_45 = var9_6;
        var52_46 = var1_2;
        var51_47 = var17_11;
        var51_47.drawQuad(var52_46, var54_45, var56_44, var58_43, var59_42, var61_41, var63_40, var65_39, var66_38, var68_37, var70_36, var72_35, var73_34, var75_33, var77_32, var79_31);
        var110_48 = var19_13;
        var108_49 = var5_4;
        var106_50 = var9_6;
        var104_51 = var1_2;
        var103_52 = var19_13;
        var101_53 = var5_4;
        var99_54 = var9_6;
        var97_55 = var7_5;
        var96_56 = var0_1;
        var94_57 = var5_4;
        var92_58 = var3_3;
        var90_59 = var7_5;
        var89_60 = var0_1;
        var87_61 = var5_4;
        var85_62 = var3_3;
        var83_63 = var52_46;
        var82_64 = var17_11;
        var82_64.drawQuad(var83_63, var85_62, var87_61, var89_60, var90_59, var92_58, var94_57, var96_56, var97_55, var99_54, var101_53, var103_52, var104_51, var106_50, var108_49, var110_48);
        var141_65 = var19_13;
        var139_66 = var5_4;
        var137_67 = var9_6;
        var135_68 = var7_5;
        var134_69 = var19_13;
        var132_70 = var11_7;
        var130_71 = var9_6;
        var128_72 = var7_5;
        var127_73 = var0_1;
        var125_74 = var11_7;
        var123_75 = var3_3;
        var121_76 = var7_5;
        var120_77 = var0_1;
        var118_78 = var5_4;
        var116_79 = var3_3;
        var114_80 = var7_5;
        var113_81 = var82_64;
        var113_81.drawQuad(var114_80, var116_79, var118_78, var120_77, var121_76, var123_75, var125_74, var127_73, var128_72, var130_71, var132_70, var134_69, var135_68, var137_67, var139_66, var141_65);
        var172_82 = var19_13;
        var170_83 = var11_7;
        var168_84 = var9_6;
        var166_85 = var1_2;
        var165_86 = var19_13;
        var163_87 = var11_7;
        var161_88 = var9_6;
        var159_89 = var7_5;
        var158_90 = var0_1;
        var156_91 = var11_7;
        var154_92 = var3_3;
        var152_93 = var7_5;
        var151_94 = var0_1;
        var149_95 = var11_7;
        var147_96 = var3_3;
        var145_97 = var1_2;
        var144_98 = var17_11;
        var144_98.drawQuad(var145_97, var147_96, var149_95, var151_94, var152_93, var154_92, var156_91, var158_90, var159_89, var161_88, var163_87, var165_86, var166_85, var168_84, var170_83, var172_82);
        var203_99 = var19_13;
        var201_100 = var5_4;
        var199_101 = var9_6;
        var197_102 = var1_2;
        var196_103 = var19_13;
        var194_104 = var11_7;
        var192_105 = var9_6;
        var190_106 = var1_2;
        var189_107 = var0_1;
        var187_108 = var11_7;
        var185_109 = var3_3;
        var183_110 = var1_2;
        var182_111 = var0_1;
        var180_112 = var5_4;
        var178_113 = var3_3;
        var176_114 = var1_2;
        var175_115 = var144_98;
        var175_115.drawQuad(var176_114, var178_113, var180_112, var182_111, var183_110, var185_109, var187_108, var189_107, var190_106, var192_105, var194_104, var196_103, var197_102, var199_101, var201_100, var203_99);
    }

    public static BlockPos calcclass_2338(BlockPos class_23382) {
        block29: {
            int n;
            block33: {
                String string;
                Block class_22482;
                block32: {
                    int n2;
                    int n3;
                    Block class_22483;
                    Block class_22484;
                    Block class_22485;
                    Block class_22486;
                    BlockPos class_23383;
                    block31: {
                        block30: {
                            block28: {
                                long l = longValue ^ 0x47B7C7111A4EL;
                                class_23383 = class_23382;
                                Minecraft class_3102 = Globals.Minecraft;
                                int n4 = 3 ^ 3;
                                BlockPos class_23384 = class_23383.method_10069(n4, -1, n4);
                                ClientLevel NarrationElementOutput = class_3102.level;
                                BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23384);
                                class_22482 = ((BlockBehaviour.class_4971)class_26802).method_26204();
                                Minecraft MonsterRoomFeature = Globals.Minecraft;
                                BlockPos class_23385 = class_23383.method_10069(2 & 5, 3 ^ 3, -1);
                                ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                                BlockState class_26803 = ((Level)NarrationSupplier).method_8320(class_23385);
                                class_22486 = ((BlockBehaviour.class_4971)class_26803).method_26204();
                                Minecraft SaveAllCommand = Globals.Minecraft;
                                BlockPos class_23386 = class_23383.method_10069(3 >> 1, 3 >> 2, 3 ^ 3);
                                ClientLevel NarrationThunk = SaveAllCommand.level;
                                BlockState class_26804 = ((Level)NarrationThunk).method_8320(class_23386);
                                class_22485 = ((BlockBehaviour.class_4971)class_26804).method_26204();
                                Minecraft class_3105 = Globals.Minecraft;
                                BlockPos class_23387 = class_23383.method_10069(3 ^ 3, 3 >> 2, 5 >> 2);
                                ClientLevel ScreenNarrationCollector = class_3105.level;
                                BlockState class_26805 = ((Level)ScreenNarrationCollector).method_8320(class_23387);
                                class_22484 = ((BlockBehaviour.class_4971)class_26805).method_26204();
                                Minecraft SaveOffCommand = Globals.Minecraft;
                                BlockPos class_23388 = class_23383.method_10069(-1, 5 >> 3, 3 & 4);
                                ClientLevel class_6386 = SaveOffCommand.level;
                                BlockState class_26806 = ((Level)class_6386).method_8320(class_23388);
                                class_22483 = ((BlockBehaviour.class_4971)class_26806).method_26204();
                                n3 = 3 & 4;
                                class_23382 = null;
                                string = Search.getString();
                                if (!BlockPosUtil.calcBool_3(class_22486)) {
                                    int n5 = 5 >> 2;
                                    ++n3;
                                    class_23382 = class_23383.method_10069(5 >> 3, 2 & 5, -1);
                                }
                                n2 = BlockPosUtil.calcBool_3(class_22485);
                                if (string != null) {
                                    if (n2 == 0) {
                                        int n6 = 2 ^ 3;
                                        ++n3;
                                        class_23382 = class_23383.method_10069(4 ^ 5, 2 & 5, 3 ^ 3);
                                    }
                                    n2 = BlockPosUtil.calcBool_3(class_22484);
                                }
                                if (string != null) {
                                    if (n2 == 0) {
                                        int n7 = 2 ^ 3;
                                        ++n3;
                                        class_23382 = class_23383.method_10069(5 >> 3, 3 >> 2, 5 >> 2);
                                    }
                                    n2 = BlockPosUtil.calcBool_3(class_22483);
                                }
                                if (string != null) {
                                    if (n2 == 0) {
                                        int n8 = 4 ^ 5;
                                        class_23382 = class_23383.method_10069(-1, 2 & 5, 5 >> 3);
                                    }
                                    n2 = ++n3;
                                }
                                if (string != null) {
                                    if (n2 != (3 & 5)) {
                                        return null;
                                    }
                                    n2 = BlockPosUtil.calcBool_3(class_22482) ? 1 : 0;
                                }
                                if (string != null) {
                                    if (n2 == 0) {
                                        return null;
                                    }
                                    Minecraft SaveOnCommand = Globals.Minecraft;
                                    BlockPos class_23389 = class_23383;
                                    ClientLevel class_6387 = SaveOnCommand.level;
                                    n2 = ((LevelReader)class_6387).method_22347(class_23389) ? 1 : 0;
                                }
                                if (string != null) {
                                    if (n2 == 0) {
                                        return null;
                                    }
                                    Minecraft NetherFortressStructure = Globals.Minecraft;
                                    int n9 = 3 ^ 3;
                                    BlockPos class_233810 = class_23383.method_10069(n9, 5 >> 2, n9);
                                    ClientLevel class_6388 = NetherFortressStructure.level;
                                    n2 = ((LevelReader)class_6388).method_22347(class_233810) ? 1 : 0;
                                }
                                if (string != null) {
                                    if (n2 == 0) {
                                        return null;
                                    }
                                    Minecraft class_3109 = Globals.Minecraft;
                                    int n10 = 3 ^ 3;
                                    BlockPos class_233811 = class_23383.method_10069(n10, 2, n10);
                                    ClientLevel net.minecraft.client.gui.narration.package-info = class_3109.level;
                                    n2 = ((LevelReader)net.minecraft.client.gui.narration.package-info).method_22347(class_233811) ? 1 : 0;
                                }
                                if (string != null) {
                                    if (n2 == 0) {
                                        return null;
                                    }
                                    Minecraft class_31010 = Globals.Minecraft;
                                    BlockPos class_233812 = class_23382;
                                    ClientLevel class_63810 = class_31010.level;
                                    n2 = ((LevelReader)class_63810).method_22347(class_233812) ? 1 : 0;
                                }
                                if (string == null) break block28;
                                if (n2 == 0) break block29;
                                Minecraft class_31011 = Globals.Minecraft;
                                int n11 = 2 & 5;
                                BlockPos class_233813 = class_23382.method_10069(n11, 4 ^ 5, n11);
                                ClientLevel class_63811 = class_31011.level;
                                n2 = ((LevelReader)class_63811).method_22347(class_233813) ? 1 : 0;
                            }
                            if (string == null) break block30;
                            if (n2 == 0) break block29;
                            Minecraft class_31012 = Globals.Minecraft;
                            int n12 = 3 & 4;
                            BlockPos class_233814 = class_23382.method_10069(n12, 2, n12);
                            ClientLevel class_63812 = class_31012.level;
                            n2 = ((LevelReader)class_63812).method_22347(class_233814) ? 1 : 0;
                        }
                        if (string == null) break block31;
                        if (n2 == 0) break block29;
                        Minecraft class_31013 = Globals.Minecraft;
                        int n13 = 3 >> 2;
                        BlockPos class_233815 = class_23382.method_10069(n13, -1, n13);
                        ClientLevel class_63813 = class_31013.level;
                        BlockState class_26807 = ((Level)class_63813).method_8320(class_233815);
                        class_22482 = ((BlockBehaviour.class_4971)class_26807).method_26204();
                        Minecraft class_31014 = Globals.Minecraft;
                        BlockPos class_233816 = class_23382.method_10069(3 ^ 3, 3 ^ 3, -1);
                        ClientLevel class_63814 = class_31014.level;
                        BlockState class_26808 = ((Level)class_63814).method_8320(class_233816);
                        class_22486 = ((BlockBehaviour.class_4971)class_26808).method_26204();
                        Minecraft class_31015 = Globals.Minecraft;
                        BlockPos class_233817 = class_23382.method_10069(5 >> 2, 3 >> 2, 2 & 5);
                        ClientLevel class_63815 = class_31015.level;
                        BlockState class_26809 = ((Level)class_63815).method_8320(class_233817);
                        class_22485 = ((BlockBehaviour.class_4971)class_26809).method_26204();
                        Minecraft class_31016 = Globals.Minecraft;
                        BlockPos class_233818 = class_23382.method_10069(3 ^ 3, 3 & 4, 3 & 5);
                        ClientLevel class_63816 = class_31016.level;
                        BlockState class_268010 = ((Level)class_63816).method_8320(class_233818);
                        class_22484 = ((BlockBehaviour.class_4971)class_268010).method_26204();
                        Minecraft class_31017 = Globals.Minecraft;
                        BlockPos class_233819 = class_23382.method_10069(-1, 2 & 5, 3 ^ 3);
                        ClientLevel class_63817 = class_31017.level;
                        BlockState class_268011 = ((Level)class_63817).method_8320(class_233819);
                        class_22483 = ((BlockBehaviour.class_4971)class_268011).method_26204();
                        n2 = 3 >> 2;
                    }
                    n3 = n2;
                    BlockPos class_233820 = null;
                    if (!BlockPosUtil.calcBool_3(class_22486)) {
                        int n14 = 3 & 5;
                        ++n3;
                        class_233820 = class_23382.method_10069(2 & 5, 3 ^ 3, -1);
                    }
                    n = BlockPosUtil.calcBool_3(class_22485);
                    if (string != null) {
                        if (n == 0) {
                            int n15 = 5 >> 2;
                            ++n3;
                            class_233820 = class_23382.method_10069(2 ^ 3, 3 >> 2, 3 >> 2);
                        }
                        n = BlockPosUtil.calcBool_3(class_22484);
                    }
                    if (string != null) {
                        if (n == 0) {
                            int n16 = 5 >> 2;
                            ++n3;
                            class_233820 = class_23382.method_10069(3 & 4, 5 >> 3, 3 & 5);
                        }
                        n = BlockPosUtil.calcBool_3(class_22483);
                    }
                    if (string != null) {
                        if (n == 0) {
                            int n17 = 2 ^ 3;
                            class_233820 = class_23382.method_10069(-1, 2 & 5, 3 >> 2);
                        }
                        n = ++n3;
                    }
                    if (string == null) break block32;
                    if (n != (2 ^ 3)) break block29;
                    n = class_23383.equals(class_233820) ? 1 : 0;
                }
                if (string == null) break block33;
                if (n == 0) break block29;
                n = BlockPosUtil.calcBool_3(class_22482) ? 1 : 0;
            }
            if (n != 0) {
                return class_23382;
            }
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        BlockPosUtil.longValue = VectorUtil.calcUtil3_2(1954370651294929784L, -4350915548349157080L, MethodHandles.lookup().lookupClass()).calcLong_10(262775485268359L);
                        BlockPosUtil.listOfObject = new Object[181];
                        BlockPosUtil.listOfString_2 = new String[181];
                        BlockPosUtil.doVoid_197();
                        BlockPosUtil.map = new HashMap<K, V>(13);
                        var11 = BlockPosUtil.longValue ^ 981585681820L;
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
                        var20_3 = new String[20];
                        var18_4 = 0;
                        var17_5 = "U\u00b7\u00c9%\u00cb\u00af>\u001bi\u00f1\u00e0h\u00c1X\u00afS\u0010\u00d1\u00916\u00dd\u0007\u008c\u00b3\u0014\u00b4\u00ba\u00f9y>#\u00137 E(\u009a\u000b4\u000b\u00ea\u00a8\u00b5|\u00f8lV\u0018\"\u00a4\u00da\u00e0\u00e5\u0090\u00bd\u00d3\u00fb\u0017i\u00c2)RZ\u00b3W\u000f\u0018=uW6\u00c1\u00be\u00fd\u0084G\u00c4{\u0016\u0094l9\u00cc\u00fdi\u00df-\u00d6\u00f9\u0017! \u0001\u00a8;\u0085\u0099\u0004\u00b4\u0012\u00b9\u00e1\u0081\u00b8j\u00d3\u00e4\u00c5\u00fal\u0012\u008c\u00a8}\u00a4:)t\u0015&\u0096\u009c\u00eb\u0081\u0010Y8\u00bd\u0092\u001e[\u0093\u00cd\u00ae80\u00ed\u0017\u00d3\u001a\u00e7\u0010\u00a6\u0089\u00bc\u0004V$\u0088\u0005\u0085^\u0001;\u00db\u00c4\u008a\u00aa\u0018-\u00b6\u00ba\u00cbf(\"C\u00ec\u0015\u00ecl\u00f1\u0086y\u009e0\u00df\b\u00f5\u00e5\u00d0:>8\u0090*\u00c3(t\b\u000bj\u00c2\u0094\u00c41\u0093*\u0098:\u008e\u00c5\u001c5y\u0094\u0081\u0003{*=z\u00b3\u008f\u00b0\u00ffH\u00b5\u00a0%\u001c\u00af\u00c8\u008e\u00e9\u00c4Q\u0003\u0006\u001dN\u0012\u00be}\u001a\u00993\u001c\u00d1\u0089\u0010\u00ca\u00ddCa\u0007\u00f7!\u00ec\u0015\u00b2l\u00b8bR+,\u0010I\u00ba\u00da\u00cb^\u0002=\u00d5\u007fX\u00b6\u001b\u00d9\u00b1\u009en\u0010?\u0001\u00a5\u0096\u00d9\n\u0002\u0096T\u00ca0\u00bd\u00beD^\u0095\u0010\b\u00a1\u00a8vd\u00fb\u00a8\u00ed\u00f8a`\u00edo8\u00bb\u00c3\u0010\u00dd\u0006\u00a7K\u0083\u00f8\u0007\fc\u00fc\u00b9z\u00ec\u00c8;\u00de\u0010$7\u00f4\u008d\u00d0\u00a0N\u000f`p\u00a0\u0091h\u00f56\u0005\u0010zS~\u00eb\u00c3\u0013\u0096W\u0006r-\u00cd\f\u00cb\u00d1\"\u00180J\u00f7O\u0011`n\u00d3a\u00d1\u00d9V7\u00b4\bry\u00f2\u008d\u00d9\u00b5T\u00e1?\u00101\u008cr\u00f1o\u00f1e\u00afG8\f\"\u000e\u00a7\u00e0\f";
                        var19_6 = "U\u00b7\u00c9%\u00cb\u00af>\u001bi\u00f1\u00e0h\u00c1X\u00afS\u0010\u00d1\u00916\u00dd\u0007\u008c\u00b3\u0014\u00b4\u00ba\u00f9y>#\u00137 E(\u009a\u000b4\u000b\u00ea\u00a8\u00b5|\u00f8lV\u0018\"\u00a4\u00da\u00e0\u00e5\u0090\u00bd\u00d3\u00fb\u0017i\u00c2)RZ\u00b3W\u000f\u0018=uW6\u00c1\u00be\u00fd\u0084G\u00c4{\u0016\u0094l9\u00cc\u00fdi\u00df-\u00d6\u00f9\u0017! \u0001\u00a8;\u0085\u0099\u0004\u00b4\u0012\u00b9\u00e1\u0081\u00b8j\u00d3\u00e4\u00c5\u00fal\u0012\u008c\u00a8}\u00a4:)t\u0015&\u0096\u009c\u00eb\u0081\u0010Y8\u00bd\u0092\u001e[\u0093\u00cd\u00ae80\u00ed\u0017\u00d3\u001a\u00e7\u0010\u00a6\u0089\u00bc\u0004V$\u0088\u0005\u0085^\u0001;\u00db\u00c4\u008a\u00aa\u0018-\u00b6\u00ba\u00cbf(\"C\u00ec\u0015\u00ecl\u00f1\u0086y\u009e0\u00df\b\u00f5\u00e5\u00d0:>8\u0090*\u00c3(t\b\u000bj\u00c2\u0094\u00c41\u0093*\u0098:\u008e\u00c5\u001c5y\u0094\u0081\u0003{*=z\u00b3\u008f\u00b0\u00ffH\u00b5\u00a0%\u001c\u00af\u00c8\u008e\u00e9\u00c4Q\u0003\u0006\u001dN\u0012\u00be}\u001a\u00993\u001c\u00d1\u0089\u0010\u00ca\u00ddCa\u0007\u00f7!\u00ec\u0015\u00b2l\u00b8bR+,\u0010I\u00ba\u00da\u00cb^\u0002=\u00d5\u007fX\u00b6\u001b\u00d9\u00b1\u009en\u0010?\u0001\u00a5\u0096\u00d9\n\u0002\u0096T\u00ca0\u00bd\u00beD^\u0095\u0010\b\u00a1\u00a8vd\u00fb\u00a8\u00ed\u00f8a`\u00edo8\u00bb\u00c3\u0010\u00dd\u0006\u00a7K\u0083\u00f8\u0007\fc\u00fc\u00b9z\u00ec\u00c8;\u00de\u0010$7\u00f4\u008d\u00d0\u00a0N\u000f`p\u00a0\u0091h\u00f56\u0005\u0010zS~\u00eb\u00c3\u0013\u0096W\u0006r-\u00cd\f\u00cb\u00d1\"\u00180J\u00f7O\u0011`n\u00d3a\u00d1\u00d9V7\u00b4\bry\u00f2\u008d\u00d9\u00b5T\u00e1?\u00101\u008cr\u00f1o\u00f1e\u00afG8\f\"\u000e\u00a7\u00e0\f".length();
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
                            var20_3[var18_4++] = BlockPosUtil.calcString_126(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0010y\u00c2\u00cd\u00fa+\u00b1\u008fu^\u00a4\u00b7`\u0002#\u0086\u0010\u0088}\u00e7\u00862T\u00cc\u001c+\u00cdi\u0084I\u00af\u00cbE";
                            var19_6 = "\u0010y\u00c2\u00cd\u00fa+\u00b1\u008fu^\u00a4\u00b7`\u0002#\u0086\u0010\u0088}\u00e7\u00862T\u00cc\u001c+\u00cdi\u0084I\u00af\u00cbE".length();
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
                            var20_3[var18_4++] = BlockPosUtil.calcString_126(var21_9).intern();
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
                BlockPosUtil.listOfString = var20_3;
                BlockPosUtil.listOfString_1 = new String[20];
                BlockPosUtil.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00b72[\u00ec&\u0080\u00a8\u00b0\u0015\u00d1P\u00f5^\u00f1 /\u008b\u000e1\u007f\u0099\u00f2\u00b6J\u0002\u00c0\u00b7}%\u0086Y\u00f9\u000f5\u0003\\s\u0001\u00d0\\\u00e6{3b\u0080d1\u0006\u00b3Z\u00cf\u00e3\u007f\u00bd\u00bb\u00e8";
                var5_15 = "\u00b72[\u00ec&\u0080\u00a8\u00b0\u0015\u00d1P\u00f5^\u00f1 /\u008b\u000e1\u007f\u0099\u00f2\u00b6J\u0002\u00c0\u00b7}%\u0086Y\u00f9\u000f5\u0003\\s\u0001\u00d0\\\u00e6{3b\u0080d1\u0006\u00b3Z\u00cf\u00e3\u007f\u00bd\u00bb\u00e8".length();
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
                    var4_14 = "\u00a8U\u008a\u0013e\u001aM!\u0001h\u00956H\u00de\u00bfF";
                    var5_15 = "\u00a8U\u008a\u0013e\u001aM!\u0001h\u00956H\u00de\u00bfF".length();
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
        BlockPosUtil.listOfLong = var6_12;
        BlockPosUtil.listOfInteger = new Integer[9];
        BlockPosUtil.listOfString[0] = "S3(\u00dd\u00d5\u00a8&\u00e3";
        BlockPosUtil.listOfString[5] = "\u00da/\u00b1\u0092;1O.";
        BlockPosUtil.listOfString[11] = "\u00d2\u00b88\u00ad\u00d8_]\u00f7";
        BlockPosUtil.listOfString[12] = "\u00b7UY\u009bI~\u00ceU";
        BlockPosUtil.listOfString[14] = "\u00b7\u0093hQ\u00a6\u0096\u00ef\u008d";
        BlockPosUtil.listOfString[15] = "\u00d4\u00f2}\u00be}>I_";
        BlockPosUtil.listOfString_2[3] = "java/lang/Float";
        BlockPosUtil.listOfString_2[8] = "java/lang/Boolean";
        BlockPosUtil.listOfString_2[14] = "java/lang/Integer";
        BlockPosUtil.listOfString_2[27] = "java/lang/Void";
        BlockPosUtil.listOfString_2[47] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_114(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_126(byte[] byArray) {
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

    private static String calcString_127(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x51C2;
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
            BlockPosUtil.listOfString_1[n2] = BlockPosUtil.calcString_126(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_238(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockPosUtil.calcString_127(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_246(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_215(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x27C9;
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
            BlockPosUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_216(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockPosUtil.calcInt_215(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_247(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_217(long l, long l2) {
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
            case 0 -> 36;
            case 1 -> 24;
            case 2 -> 56;
            case 3 -> 7;
            case 4 -> 58;
            case 5 -> 8;
            case 6 -> 41;
            case 7 -> 4;
            case 8 -> 34;
            case 9 -> 43;
            case 10 -> 12;
            case 11 -> 62;
            case 12 -> 9;
            case 13 -> 19;
            case 14 -> 39;
            case 15 -> 54;
            case 16 -> 20;
            case 17 -> 50;
            case 18 -> 10;
            case 19 -> 18;
            case 20 -> 32;
            case 21 -> 47;
            case 22 -> 30;
            case 23 -> 38;
            case 24 -> 15;
            case 25 -> 0;
            case 26 -> 33;
            case 27 -> 42;
            case 28 -> 37;
            case 29 -> 44;
            case 30 -> 46;
            case 31 -> 13;
            case 32 -> 23;
            case 33 -> 22;
            case 34 -> 6;
            case 35 -> 3;
            case 36 -> 55;
            case 37 -> 26;
            case 38 -> 21;
            case 39 -> 16;
            case 40 -> 45;
            case 41 -> 52;
            case 42 -> 57;
            case 43 -> 31;
            case 44 -> 17;
            case 45 -> 28;
            case 46 -> 40;
            case 47 -> 53;
            case 48 -> 51;
            case 49 -> 11;
            case 50 -> 27;
            case 51 -> 61;
            case 52 -> 59;
            case 53 -> 29;
            case 54 -> 25;
            case 55 -> 14;
            case 56 -> 60;
            case 57 -> 48;
            case 58 -> 49;
            case 59 -> 63;
            case 60 -> 5;
            case 61 -> 2;
            case 62 -> 35;
            default -> 1;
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
        BlockPosUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_197() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "$~]s}\u0013$~J/q\u001c>5J1q\t9D\u001ei&";
        objectArray[1] = "-\u0000L0%\f-\u0000[l)\u00037K[r)\u00160:\n-{]";
        objectArray[2] = "\u0011\b\u001dXln\r\u0012\u001f\u0004vz\u001d\u0011T\u0015rr\u001b\u0014\u000eX\u03ad";
        objectArray[3] = Float.TYPE;
        BlockPosUtil.listOfString_2[3] = "java/lang/Float";
        objectArray[4] = "kh\u00142g\u001au`\u000e}\u0005\u0006r}";
        objectArray[5] = "(\u0001\u0010H\":4\u001b\u0012\u00148.$\u0018Y\u0005<&\"\u001d\u0003H9\"7\u001fY'";
        objectArray[6] = "i\u001f1V(\u0015u\u00053\n2\u0001e\u0006x\u001b5\u0012cC%\u001d.\u0014o\u00031V\u0018\u000fi\u00013\u001943c\u0019\"\u00114\u0007";
        objectArray[7] = "!3\u0011K&M!3\u0006\u0017*B;x\u0006\t*W<\tWVx\u001ck5\t\u00048W\u0010dVVr";
        objectArray[8] = Boolean.TYPE;
        BlockPosUtil.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "{S<^\u0003j{S+\u0002\u000fea\u0018+\u001c\u000fpfi{A^";
        objectArray[10] = "(V\u001444L4L\u0016h.X$O]y)K\"\n\u0000\u007f2M.J\u00144\u0015\\3P\u001at!";
        objectArray[11] = "5^Yx;Z>QH7ZT5ZLm";
        objectArray[12] = "9lIN!\r9l^\u0012-\u0002#'^\f-\u0017$V\fU}";
        objectArray[13] = "\r\u0015'T\u001cM\u0013\u001d=\u001b{L\u0002\u00060A]J";
        objectArray[14] = Integer.TYPE;
        BlockPosUtil.listOfString_2[14] = "java/lang/Integer";
        objectArray[15] = ";J\n:p30E\u001bu\u001c0>G\u0019:0";
        objectArray[16] = "VG\\{D\u0000HOF4\f\u0000RE^s\u0005\u001b\u0012vX\u007f\u000e\u001c_G^\u007f";
        objectArray[17] = "kk\u00015\\1wq\u0003iF%grHxA6a7\u0015~Z0mw\u00015`1i{\u0003i}!pm\u000fuI";
        objectArray[18] = "2\u001cQ;(,.\u0006Sg28>\u0005\u0018v608\u0000B;34-\u0002\u0018\u0365";
        objectArray[19] = "!ex?uJ*jip\bR9m`9";
        objectArray[20] = "yi\u001e_G\nes\u001c\u0003]\u001eupW\u0012Y\u0016su\r_T\u000f\u007f5\f\u0005\\\u0013e5.\u001eG\u0013rN\r\u0018Y\f";
        objectArray[21] = "6\n\"\"[\u001b6\n5~W\u0014,A5`W\u0001+0d?\u000e@";
        objectArray[22] = "\u001d|h7S~\u0016syx;~\u0018|j";
        objectArray[23] = "!sKT\u0005Y=iI\b\u001fM-j\u0002\u0019\u001bE+oXT\u0016\\'/k\u0016\u0018N/m_";
        objectArray[24] = "c^Nc\u001a'~K\u0016A[*fM";
        objectArray[25] = "i\u001b.x{&u\u0001,$a2e\u0002g5e:c\u0007=x`>v\u0005g\u0122";
        objectArray[26] = "5Y\u0004U\u0004r\u001c`\u0018O\u0006.\u0006t\bLM?\u0001g\u000e\t\u00109\u001aa\u0002I\u0004r=p\u001fS\n2\t.";
        objectArray[27] = Void.TYPE;
        BlockPosUtil.listOfString_2[27] = "java/lang/Void";
        objectArray[28] = "\ts1\u0006an\u0017{+I\u0000y\tw$\u0013<";
        objectArray[29] = "K6\u000b\u001aB/W,\tFX;G/BW\\3A*\u0018\u001aQ*Mj\u0019@Y6Wj%@U7q0\u0005XC";
        objectArray[30] = "\f\u001a\u0001(8;\u0010\u0000\u0003t\"/\u0000\u0003He&'\u0006\u0006\u0012(+>\nF\u0015c>:\n\u0006\u0001(\t!\u000f\u0007\u0014U/:\u0017\u0001\ba";
        objectArray[31] = "*\u001cU%4\u00144\u0014Oj|\u0014.\u001eW-u\u000fn?L+v\u0004!\u0013p1j\u0011,\u0014F6";
        objectArray[32] = "Zk)R.\u001eFq+\u000e4\nVr`\u001f3\u0019P7=\u0019(\u001f\\w)R\u0019\u0005@t\u001d\u0019(\u001f\\w)";
        objectArray[33] = "hcb(v\u0011ty`tl\u0005dz+eh\rb\u007fq(e\u0014n?cce\u0010rc`(i\u000bcdic*)hupja";
        objectArray[34] = "{\rp~\t\u0000R4ld\u000b\\H |g@MO3z\"\u001dKT5vb\t\u0000s$kx\u0007@Gz";
        objectArray[35] = "R_\f\u0015P\u0015NE\u000eIJ\u0001^FEXN\tXC\u001f\u0015C\u0010T\u0003\r^C\u0014H_\u000e\u0015O\u000fYX\u0007^\f-RI\u001eWG#\\Y\u000e\\M\u0012D";
        objectArray[36] = "\r>-\nM=\u0011$/VW)\u0001'dGP:\u0007b$KK!\u0004%)EK!\r\"dPF8\u0007b\u0004KK!\u0004%)EK!\r\"";
        objectArray[37] = "^6m?MtB,ocW`R/$rPsTj\u007feVmBjI~SnC\u0011~xSr";
        objectArray[38] = "VK&Tp6VK1\b|9L\u00001\u0016|,KqdI%";
        objectArray[39] = "]\u0018?]K1]\u0018(\u0001G>GS(\u001fG+@\"yE\u001eh";
        objectArray[40] = "}Q\u0014`3U}Q\u0003<?Zg\u001a\u0003\"?O`kR|j\u0004";
        objectArray[41] = "\u000f\n&a\u0007j\u0013\u0010$=\u001d~\u0003\u0013o,\u0019v\u0005\u00165a7";
        objectArray[42] = "+\u0012Pr\"X7\bR.8L'\u000b\u0019?<D!\u000eCr1]-NE9>I!\u0012\u0019\u0015\u0002H*\u0004R.5_w$";
        objectArray[43] = "a^\"W\n\u0007a^5\u000b\u0006\b{\u00155\u0015\u0006\u001d|ddJR^+X:\u0018\u0014\u001dP\teLV";
        objectArray[44] = "\r]cQ\tf\r]t\r\u0005i\u0017\u0016t\u0013\u0005|\u0010g#IT;";
        objectArray[45] = "\nkA#A0\nkV\u007fM?\u0010 VaM*\u0017Q\u0007>\u0014";
        objectArray[46] = "2n;/uc2n,syl(%,myy/T}7-";
        objectArray[47] = Double.TYPE;
        BlockPosUtil.listOfString_2[47] = "java/lang/Double";
        objectArray[48] = ".:A>Pz2 CbJn\"#\bsNf$&R>\u051c";
        objectArray[49] = "W7V\u000b_1a\u0012V\u000bHmm\u001dL@Hsm\bK1\u0019,?C\u0003";
        objectArray[50] = "\u0006Wb\u001ce\u001e\u001aM`@\u007f\n\nN+Q{\u0002\fKq\u001cv\u001b\u0000\u000b`Dr\u0005\u001dV+@r\u0005\r@w\u001cR\u001d\fKq`r\u0005\r@w\u0001S";
        objectArray[51] = "35w;\u0005N35`g\tA)~`y\tT.\u000f2#]\u0010";
        objectArray[52] = "\u0012yz\u0004OP\u0012ymXC_\b2mFCJ\u000fC<\u001e\u0011";
        objectArray[53] = "[<Z<3&[<M`?)AwM~?<F\u0006\u001a'fx";
        objectArray[54] = "(M1\u001b|K(M&GpD2\u0006&YpQ5ww\u0000(";
        objectArray[55] = "a?\u0011eIP}%\u00139SDm&X(WLk#\u0002eRH~!X\u0006";
        objectArray[56] = "@ny`k<@nn<g3Z%n\"g&]T?{0d";
        objectArray[57] = "Va1,$\u0010J{3p>\u0004Zxxa:\f\\}\",?\bI\u007fxp3\u000b]v$,\u039d";
        objectArray[58] = "\u0017\u0003iE0D\u0017\u0003~\u0019<K\rH~\u0007<^\n9/Yi\u001b";
        objectArray[59] = ")SfT5d5Id\b/p%J/\u0019+x#OuT&a/\u000fS\u000f4y#SI\u001b$z\u0007qH";
        objectArray[60] = "Rv7(\u001d2Nl5t\u0007&^o~e\u0003.Xj$(\u000e7T*#\u007f\u001c3Xi~O=\"Qe$o\u0000)pe>g\b\"O";
        objectArray[61] = "P\b3xZlP\b$$VcJC$:VvM2vd\u000e2";
        objectArray[62] = "\u0007\u0011j3l\u0002\f\u001e{|\u000b\u0000\u0019\u0015{70";
        objectArray[63] = "!|Jnp\u001cT\\AaaS5RJje\tA";
        objectArray[64] = "S]OkNOW\n\u0013c\u0013!\u0006\u001b\u001fr'\\\u0003\rv}EYQ^\u0004p\u0002\u001a\u0010a\u00066\u0006\u001aU\u0013\u000bqE[j\u0011MuE\u001e\u0018\u001c\n6\u0004![\u0018La\u001c\u001b[\u000bIu~QQ\u0019M2\f\\\u0016Z\f\r\u000e\u001a\u0012ZI\u007f\u0003]Q\u001bv}EYQ^\u0004p\u0002\u001a\u0010aGtDM\b[GgAYj\u0011MuE\u001e\u0018\u001c\n6\u0004!\u001aZ\u000e6AS\u0017\u001dMw~QQ\u0019M2\f\\\u0016Z\f\rOXP\r\u00147OKU\u0019v}EYQ^\u0004p\u0002\u001a\u0010a\u00066\u0006\u001aU\u0013\u000bqE[j\u0011MuE\u001e\u0018\u001c\n6\u0004![\u0018La\u001c\u001b[\u000bIu~C\u0000\u0007\u00133\u0011F\u0004YH\r";
        objectArray[65] = "9oAt(uxlJeRCBp\nm#m)b\u00163\"\u001fx-\u0015v*x} \u0010qR";
        objectArray[66] = "\u000f\u001axpn\u001f^\u0016blT\u001c\\\u001cIp>.]\fnl2\u001aKpu0oEH\rm09O0\u0012xk1K_\u0017|5ju";
        objectArray[67] = "oO3\bj\u000e{\b>K\u000e\u0007s\u001d;\u0019YP+HbL\u000e\u0014-\u001c\"\u0011i\u0000j\u0011a";
        objectArray[68] = "\u0002\\FtGG\u0019@Q~}K\u0012YCs\u0011yE\u001e\u001b%F.\u0001\\Su\u0013\u0016\u0005LS-}\u0013\u0001\u001aRq\rO\u0002\u001c^\u0014";
        objectArray[69] = ":NZ\u0017X3~M\u0012\u001d\"<\u0006EZ\u001bLo=J[\u0003OU6\u0004U\u000b\u0018n9\u0005M\b\"";
        objectArray[70] = "\u0012J)\"\u0018|\u0006\r$a|u\u000e\u0018!3+\"VMyo|fP\u00198;\u001br\u0017\u0014{";
        objectArray[71] = "o\u0011#W\u0019,rPb\u001d$#a\u0011\u0001\u0004@1a7\u0010'$}uW3\u000f\u001e}fR'm";
        objectArray[72] = "Jq\u0005\t{\u000b\u000erM\u0003\u0001\u0235v:O\u0003:R\u00047\b@{m\u0006q\f@>\u001f\u000b6O\u0001\u0001\u001dM2ODs\u0010\nq\u000e{qV\u000eqK\t|\u0011M0t\u000b:\u0015Mu\u0006\u0006}V\fJ\u0004@yVI8\t\u0007:\u0017v{\rAm\u000fL{\u001eDym\u0014 \u0012\u001e?\u0002\u0011$LE\u0001";
        objectArray[73] = "9r\u001b?7o}qS5M\u04b7\u0005,\r7pc8(\r#!";
        objectArray[74] = "7\u0014m\u0015\u000e\u0017.\n\u007f\u00046\u0214GU}\u0000_A+\b-\n[-z\u0012.\u001bS]&\u0011(\u00176\\~\tq\u000eWN>\u0017ij";
        objectArray[75] = "/dUFh':s\u0007\u0017\u0001s!x\u000eEh\u007f\u0018v\u000eUl\u0019{aUYdi'bSU\u0001";
        objectArray[76] = "b6\bx_{&5@r%\u0100^n\u0005v\u001f >sD7U";
        objectArray[77] = "I*\\*`vZ3\u001e.YmK3\n7!xK7\n'(\u0011\u0000#V ;+\u00000S4Y H`\u0000.c [e\u0014Lhh\u000b6\u000evh{\u000e\"l";
        objectArray[78] = "\u000e)w >\u0015\u0019-b=W\u000f\u00112|\";=Fr!|jjE\"v,;\u0006\u0018r|(W";
        objectArray[79] = "u\u0017'E\u0010\u0014<\u0007.F/\u0002#\u001b$GB9 ~)CQ\u001f)\u0018\"\t\u0016GNC=\u0006^\u001d>\u001f>\u0000Rx";
        objectArray[80] = "\bfe~X(N2%3XQT3%bC=fde3\u0019j13)`U#Z!5>TQ\bfe~X(N2%3XQ";
        objectArray[81] = "\fTR0\f\bQ\u0004X4`\u0001XDX>\f3\f\u0000\u0002g[d\u0004A\u00025\u0002^\u0004R\u0007!`";
        objectArray[82] = "jF\u0012Au2#\u001b\u001b\u001d\u001b'u\u00034Og2y\u000f*Zr#{\u007fH\u001f \"}\u0015\u0012\\|7e\u007f";
        objectArray[83] = "Q\u00196`o\rD\u000ed1\u0006MQ\u0006tcA]8_w1wVH\u0003t7{3Q\u00196`o\rD\u000ed1\u0006";
        objectArray[84] = "]Le\u0014\rg]\\\u007f\u000b<:[^z$[&!G>\u0016\u0007iSJyUFVQ\f}U\u0003$\\K>\u0014<&\u001aO>QN+]\f\u007fnLmY\f:\u001cA*\u001aM\u0005\u001e\u0007.\u001a\bw\u0013@m[7uUDm\u001eEx\u0012\u0007,!\n{QM3QVxWAV\u001cI:\u001fY&@J<\u0013<gX\ri\f\u0006gK\b}n^<GR;\u0001[8\u0019\t\u0005";
        objectArray[85] = "w$bUw!>4kVH&++z@)+7M6\u0017\"})$~\u0017t'Lpx\u00169(<,{\u00105M";
        objectArray[86] = "?bC}4\u0001gbTr1;c6FmlWQb\u00022;;x\"Jle\u0003|2J4\u000bEw0D|y_6a]\r";
        objectArray[87] = "JV\u001d9K'\u0012\b[7v(\u001aJ\u0001.\u001a\u001aL\rYxFMFO[%\u0014wF\\^1vp\u0017J\u0011t\u001c(I\f\u001fI";
        objectArray[88] = "V*O[>0[4\u0013\u001aQ\u000ep\u001fcm\r\u00029?TJ!$B2J\u0016`";
        objectArray[89] = "\u0017\u0007y\b5z\u0016B{Q5\u0019d=|\u0003 pBQ!S*t.\u0004\u007fS-fM\u0005:Qtf.";
        objectArray[90] = "cc\u0002\u0014\u007f77r\u0018SE!hx\u0007\u00049Occ\u0002\u0014\u007f77r\u0018SEv0r[\r<sub\u0012\u001cE#nb\u001bW=w\u007fx\\m";
        objectArray[91] = "\u001c%>\fT\nX&v\u0006.\u03e2 us\u0007_\n^ (\u000fD";
        objectArray[92] = "*p?1\u0001]w 55mT~`5?\u0001f*$mgQ1*p?1\u0001]w 55m";
        objectArray[93] = "$Ml0dr`N$:\u001e\u00d9\u0018Mt&b+t\u0004d/a";
        objectArray[94] = "XLDavu\u000bO\u000fqJyX\u000b0m6wI\u0016\u0010pJ-\\\u0013\u00014&dL\u001a\u0002\u000b";
        objectArray[95] = "u,7\n\u0001-c(9\tmwbl)\u0000\u0001E5.s_Q\u0012ul2\f\\+`()\bm";
        objectArray[96] = ".!U~M\u007fj\"\u001dt7\u01ed\u0012!MhK&~h]aH";
        objectArray[97] = "pg6\tsL<{w_N[,opb~\u0003+/i\u000b6\u0003}u\f";
        objectArray[98] = "0\u0017T\"-dt\u0014\u001c(W\u04c6\f\u0017L4+=`^\\=(";
        objectArray[99] = "0i2\u001f+pm98\u001bGydy8\u0011+K0=`F{\u001c0i2\u001f+pm98\u001bG";
        objectArray[100] = "*u^\u0010.\u0015>!K\u0018\\\u0013!![\t \u00046\u0015W\u000e \b*!Ar;Tw~B\u000f#T!t:\u00106\u000f)pU\u00152QrN";
        objectArray[101] = "?\u000f[KM4{\f\u0013A7\u0139\u0003\bL\bXn~LREM";
        objectArray[102] = "\u0001_l\rA\u0016MC-[|\u0007Y\\\u0010\u000b\f\u001b0\u001a(Y\r\u0002@F+_\u0001g";
        objectArray[103] = "x?\bT)z1/\u0001W\u0016}';\u0005R\u0016t)0\t\u0016yq-nR(";
        objectArray[104] = "U:vt\u001f\u0005U*lk.XS(iDID)xzdGXE%*nC4\u0014?)\u007fKDH</s.\tW~gk^UTxk\u000e\u001fM\u0013-t4\u001f^\u00169\u0016lDRL\u007fyi@\f\u0017A";
        objectArray[105] = "r\f\"aYar\u001c8~h<t\u001e=@\b9v\u001aBe\u0019;p\u00060\u007fXjiw2 \u0010k1\u0005?gS*\u000e\u0007ycSo|\n> \u0012P~L: W\"s\u000byahmpH3~\u00181sN?\u001bU.1\u0006'k\t-7\nB*\u0011jb\u0015x*\u0002ovw q\u000e50\u0018%uPn\u000e";
        objectArray[106] = ">U).G73Kuo(\u0016\u001ccH1R-!@3<Lq`";
        objectArray[107] = "\u0017-_d'\rS.\u0017n]\u04c6+uRjgVKh\u0013+-";
        objectArray[108] = ")b\u001eQ@*maV[:\u025f\u0015#\u0013XQ},6WCUL('PR_<t$V^:";
        objectArray[109] = "~ T}RB:#\u001cw(\u0509B\"IeAH.\u007f\u0019oE${wOfDH&'Eb(";
        objectArray[110] = "\u0012T)t\u0018.\u0016\u0003u|E@\u04f3h).\u0011&\u001b\u0006-yM.F";
        objectArray[111] = "lo&\t\u001e>h}'\bw<x}?\u000f\u001b\u000e%:ePw`yk6\u0004\u001b=)a2h\rekl3W\u001baeo_";
        objectArray[112] = "\u0019\u0015t\u0015 \u0006DE~\u0011L\u000fM\u0005~\u001b =\u0019A&B}j\u0011\u0000$\u0010.P\u0011\u0013!\u0004L[YCr\u001ev[JFf|}\u0013\u001a\u0015|F}\u0000\u001f\u0001\u001eE \u0000I\u0015r\u0018p\nMy";
        objectArray[113] = "(\u0013\u0003lwq:\u0004\rgHs/\r\u001d`\u000fcFSPb1u!V]g6\r(\u0013\u0003lwq:\u0004\rgH";
        objectArray[114] = "\u0001\u0003\u0002\u0003R;\u001bBS\u001a#,\u0012\u000e\t\u001aO\u001eFKQ@#4@\u001e\u0014\u0019D \u0007\u0013W}Sr\u0007IV\u000f^5D\bi";
        objectArray[115] = "o'w1,\u007f+$?;V\u0420Sw::'\u007f-\"a2<";
        objectArray[116] = "\n\u001e0\u0002Lt\n\u000e*\u001d}/\u001b\n1\u001e}|O^:\u001d\u0017&\f\u0002/\u0005}'\u001c\u00035F\u0012\"\u0018]nx";
        objectArray[117] = "b\u001d.]\u0005V+\r'^:S5\u0018J\u0011\u0004Pi\u0011#Y\u0004\u00063tw_\u0005K<\u0004+\\\u0003GY";
        objectArray[118] = "Kk>\f})J.<U}J8\u001cN1E\u00011Q;Q>-\r2:\u0014<t\r";
        objectArray[119] = "\u001c(9F\u0016\u0012Jd6II)JxzyFMLigDMlLsoLFS%,;[\u0015\u0011I%{B\u001aS%";
        objectArray[120] = "T]c2\u0011LBYm1}\u0016C\u001d}8\u0011$\u0014_'f@s\u0013\u001f\".\u0018\u0003O\u001c$\"}";
        objectArray[121] = "D1\u0013l\u0017r@#\u0012m~pP#\nj\u0012B\u0007eQ1A\u0015\u00043\u0000d\u0012yYc\n`~(C`\u001bh\u000et@f\u0017\r";
        objectArray[122] = "\u0004\u0001JoB\u0007W\u0002\u0001\u007f~\u000b\u0004F(}\u001e\t\u0013Wsh\u000e\u0006\u0018H\u0018z\u0012X\u0019:I5\u0011\u001d\u0011]L8\u0014\u001ai\u0001\u001aa\u0002[\u0005H\nh\u0001d";
        objectArray[123] = "\u0015o\u000fhNPQlGb4\u046c)h\u0018+[\nT,\u0006fN";
        objectArray[124] = "%z\u0002\u001dV*bgX\u001a't]r\u0005\u0017^b%&\u0014\r\u0019X1\u007f\u0004\u000e\u001d en\u001eI'";
        objectArray[125] = "))e\u0013\t\u0015:0'\u00170\u000e+03\u000eH\u001b+43\u001eAr>#4\u0005_\t3=hD0C(c9\u0017\nC;f-u_\b0):\u000eR\u0016lhU";
        objectArray[126] = "\u0011\t>\u0002\u0013\u0003U\nv\bi\u026e-Q3\fSXMLrM\u0019";
        objectArray[127] = "\u0013#Wj0BNs]n\\KG3]d0y\u0013w\u0007=`.\u001b6\u0007o>\u0014\u001b%\u0002{\\";
        objectArray[128] = "z\u001a\u00053\u001ezw\u0004YrqJD)\"C\u001e{t\u0010\u000b8\u0013e(Q";
        objectArray[129] = "\u001d,r\u007f\"\r\u0000m35\u001f\u0002\u0013,P,{\u0010\u0013Pa?~\u001d\u0011+l!\"\\~";
        objectArray[130] = "P>3XP+^2p?O\u007fC8nS}(\u0003e0\u0002*+S2`SFv\u00038d?";
        objectArray[131] = "\u0018^8M&\u0001B\u0007+A\u0018(!\u0000%Uq\rM]u_ua\u001b\t&F`\u0006\u001e\u0004#A\u0018ZH]5\u0000t\u0013XT6?";
        objectArray[132] = "\u0011|\u0007Pf\u0015U\u007fOZ\u001c\u04e8-{\u0010\u0013sOP?\u000e^f";
        objectArray[133] = ")\u0005#-swtU))\u001f~}\u0015)#sL*Tt|$\u001b-\t54\"quWs:\u001f";
        objectArray[134] = "3.<\u0013\u0013zn~6\u0017\u007f{s??\u001e\u0004\u0016:|<J\u001a\u007fr|j\u0010\u007f+t}'\u001f\u000fww{+z";
        objectArray[135] = ":U \u001b(^:E:\u0004\u0019\u0002 B@\u0003s\t#\u0010/\u0006wWx.";
        objectArray[136] = "V\fR\t\u0012W\nZ\u000eE\u000fm\u0011Z\u000bJ\u001a*\u00013^NM\u0001\r\t^]H\u0015o\nP\nI\bUV\u0006V\u0005\u0015o";
        objectArray[137] = "5/r\u00034bl}\u007f\u0005\n(V~a\u000es>.*p\u00144\u0004:s`\u00170|nbzP\n";
        objectArray[138] = "\u007f:\u0018\\]n.6\u0002@gk-,,H\u0003y-PB\u001f\r4%9\n\u001f[n@";
        objectArray[139] = "2\bW\u001bB\u0006(I\u0006\u00023\u0011!\u0005\\\u0002_#uA\r[3\u0004w\u0001\u0007ZA\t0BFeCO4B\u0003\u0017N\bw\u0003<\u0015\b\fwFN\u0018OO6yB\u0014X\n=\u000bXU\t\u0013L";
        objectArray[140] = "i\bh\u0005g\u0004 \u0018a\u0006X\u00133\u0013ayi\u0011h\rnCi\u0002m\u0019\f";
        objectArray[141] = "\u0010+3FF-T({L<\u03b2,-\"HLvFu|\u000eBK\u001dixX^q\u001dz}L<";
        objectArray[142] = "<+\b<seh![,\fwc\"\u0001)[ <\u007fZEuw{.\f\"qez/";
        objectArray[143] = "\f<\u0007\u0015pfE,\u000e\u0016OkK8\u0019\u00003mMUR\u0011ua\n$\u001e\r477";
        objectArray[144] = "N2k$\u0006OHv7);@W5d&@-\u001evgr^DVv1(;\u0010Pw|'KLSqpB";
        objectArray[145] = "\u007f?\u0004z5\u007fr!X;ZKJ\b(LZkj$\u0015e!ftxT";
        objectArray[146] = "S\u001a\u0004uF\u0018\u001aG\r)(\rL_=\u007fN\u000eLY\nh(\u001eZC\u001d#\u0019\u001eJY\u0002\u0012";
        objectArray[147] = "2BeVP{vA-\\*\u02a2\u000eEr\u0015E!s\u0001lXP";
        objectArray[148] = "7\u0012\u00191Z's\u0011Q; \u0227\u000bBT:Q'u\u0017\u000f2J";
        objectArray[149] = "ON\u007fxv\u001a\u000bM7r\f\u03e8s\u001e2s}\u001a\rKi{f";
        objectArray[150] = "J\ndG}gN\u001ad\u001f\u0013:Y\u000ftA\u007f\b\u000fK,\u001a#_\rK(Zo&K\u001fh\u0017o_DHl\u001d,-I\u000f/\\\u0013/\u000f\u000b/\u0019a\"HHn&cdLH+Tn#\u000f\t\u0014Xj/U\u001d,\\z/\rs";
        objectArray[151] = "\u0013]}j\u00014\u0001Jsa>&\u0019@ww`!\u0019Zs\u000b\u0004x\u0012^fl\u0001u\u0017Y\u001e";
        objectArray[152] = "xP9ef\f \u000e?,t2.\u0007;\u000fpH \f(T`S!\u0013},4B;TG";
        objectArray[153] = "V\u001c|ARl\u0012\u001f4K(\u04ffj\u001cdWT5\u0006Ut^W";
        objectArray[154] = "x\u0002Fud)~F\u001axY\u0001_$|T\u001cKx\u0002Fud)~F\u001ax";
        objectArray[155] = "G\u0005\u0010_J\u000bY\f\u0019\u0003{\u0011H\u0007\bX\u0001\u0006c\u0019\u0013\u007f\u0006\u000fA~E\u0007\u0011[@\u0017\r\u0007G\u0001%NKSK\u000eL\u0006K\u0005\u0011k";
        objectArray[156] = "A?M`\u000fU\u0005<\u0005ju\u0170}=Px\u001c_\u0011`\u0000r\u00183@z\u0003c\u0010C\u001cy\u0005ou";
        objectArray[157] = "\u000e{<^\n+S+6Zf\"Zk6P\n\u0010\u000e/l\t^G\u0006nl[\u0004}\u0006}iOf";
        objectArray[158] = "YxB7Qx\u001d{\n=+\u03b9e\u007fUtD\"\u0018;K9Q";
        objectArray[159] = "v=O\u00191x\"7\u001c\tNj)4F\f\u0019=wc\u001e`!br>XY/n1";
        objectArray[160] = "o;|\u0018korz=RVta;^C-nf&dC*~\f#~\u00120ou cNg\u000fo;|\u0018korz=RV";
        objectArray[161] = "\rQh7\u0000n\u001aU}*i|\u0006Kj6\u0012\u0011O\bib\fx\u0007\b?8i,\u0001\tr7\u0019p\u0002\u000f~R";
        objectArray[162] = "Q5)T\u001eQ\u00026bD\"]QrU_Dc<?i\u0004NP\u0006?z\u0001Z2";
        objectArray[163] = "L<\u0012et\u000f\b?Zo\u000e\u0209pd\u001fk4T\u0010y^*~";
        objectArray[164] = "o51,_\u001ax1$16\u0000p.:.Z2 nev6\\',k#\b\u0004y*\"16";
        objectArray[165] = "Z\u001aL%\u0015B\u001e\u0019\u0004/o\u04fafBA+U\u0019\u0006_\u0000j\u001f";
        objectArray[166] = "Z<\u001c\rkcW\"@L\u0004Ix\u00029:[\u0018Z<\u001c\rkcW\"@L";
        objectArray[167] = "X'[XkE\\p\u0007P6+\u01a3\u001b\u001fG>K[r\u0004[)Aa";
        objectArray[168] = "xCv.gm8\u0006+1m\u0003/\u001ew(zTxG'p.\u0003;\u0003a'':.Gz#";
        objectArray[169] = "\u001c&\u001aTQ\u001f\u0003rD\u0015=z6\n9gg \u001c&\u001aTQ\u001f\u0003rD\u0015";
        objectArray[170] = ",{J\u0015Uo(kJM;2?~Z\u0013W\u0000c3\u0003tE.\"cTLA>\";:\nB'3l\u0002\u000eR'k\u0002";
        objectArray[171] = " p\u0014nQ>ds\\d+\u016d\u001c YeZ>bu\u0002mA";
        objectArray[172] = "U\f4>/\u000eX\u0012h\u007f@\u001aW\n\u000f\u0001\nu\u000b\u000fo\"\"O\u000b\u001cj6@";
        objectArray[173] = "\u001ab\u000e-[0\t;\u001av$\u054eqo\u0002&];\t;\u0013<\u001a\u0001";
        objectArray[174] = "}\u0000^<d\u001f9\u0003\u00166\u001e\u01b8AP\u00137o\u001f?\u0005H?t";
        objectArray[175] = "\u000erv+Yb\u0000~5LF6\u001dt+ tf^/}L\u001ae\u001dtr#D4\u001aj!L\u0019k\u000em4+\u001cf\u000bjL";
        objectArray[176] = "v?}x\u0016e6z g\u001c\u000b!b|~\u000b\\~2!%gq3xz+^dwc~";
        objectArray[177] = "&\u0004*x+mb\u0007brQ\u04d2\u001a\u00067`8gv[gj<\u000b'Ad{4{{BbwQ";
        objectArray[178] = "q!\u000f\u0000\u0018dq1\u0015\u001f).`&+\u001bO8R;\u0003\u0006IU7j\u0000\u0003Q22g\u0005\u0004)7g<\nDF2cbQz";
        objectArray[179] = "5AXp'`9\u0012E{\u001781\"\u0019mz$%^Mg)4";
        Object[] objectArray2 = objectArray;
        objectArray[180] = "M\u00194>MkDY-1\u000f\u0007\u0015_\u0002z\u0014j\u0012HLl\u0014g\r\u001e48\u0005}J$q~Jv\u0011T-}Lzt";
    }

    private static Class calcClass_197(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockPosUtil.calcInt_217(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockPosUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_591(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_592(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_593(long l, long l2) {
        int n = BlockPosUtil.calcInt_217(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockPosUtil.calcClass_197(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockPosUtil.calcClass_197(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockPosUtil.calcField_591(clazz3, string2, clazz2)) != null) {
                    BlockPosUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockPosUtil.calcField_592(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockPosUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockPosUtil.calcClass_197(830287081082171L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_591(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_592(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_593(long l, long l2) {
        int n = BlockPosUtil.calcInt_217(l, l2);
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
                clazz3 = BlockPosUtil.calcClass_197(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockPosUtil.calcClass_197(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockPosUtil.calcMethod_591(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockPosUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockPosUtil.calcClass_197(830287081082171L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockPosUtil.calcMethod_592(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockPosUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockPosUtil.calcClass_197(830287081082171L, 0L);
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

    private static MethodHandle calcMethodHandle_197(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'g' || c == '\u00a4' || c == '\u00ce' || c == '\u00b5') {
                field = BlockPosUtil.calcField_593(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ce' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockPosUtil.calcMethod_593(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_239(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockPosUtil.calcMethodHandle_197(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_248(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_748_init() {
        return BlockPosUtil.calcCallSite_248(MethodHandles.lookup(), "v", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;ZJJ)[Lnet/minecraft/BlockPos;", null));
    }

    private static /* synthetic */ BlockPos[] plainSite_748(Object object, boolean bl, long l, long l2) {
        return BlockPosUtil2.calcclass_2338Array_1((BlockPos)object, bl);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockPosUtil.class, "calcObject_238", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockPosUtil.class, "calcInt_216", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BlockPosUtil.class, "calcObject_239", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

