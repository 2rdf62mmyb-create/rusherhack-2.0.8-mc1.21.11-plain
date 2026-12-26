/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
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
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.client.Minecraft;
import net.minecraft.server.level.BlockDestructionProgress;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.accessors.render.IMixinLevelRenderer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.BreakESPMode;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.Mode24;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.Util;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class BlockPosUtil3
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final ColorSetting colorSetting;
    private float floatValue;
    private final EnumSetting<BreakESPMode> enumSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final WeakHashMap<BlockPos, Float> weakHashMap;
    private final NumberSetting<Float> numberSetting;
    private final ColorSetting colorSetting_1;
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
    private void setEventUpdate(EventUpdate object) {
        long l = longValue ^ 0x6B1E2DA29293L;
        BlockPosUtil3 blockPosUtil3 = object2;
        Object object2 = object;
        object = blockPosUtil3;
        ((BlockPosUtil3)object).weakHashMap.entrySet().removeIf(entry -> {
            long l = longValue ^ 0x783F4D86BA64L;
            Minecraft class_3102 = Globals.Minecraft;
            BlockPos class_23382 = (BlockPos)entry.getKey();
            ClientLevel NarrationElementOutput = class_3102.level;
            return ((LevelReader)NarrationElementOutput).method_22347(class_23382);
        });
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void doclass_2338_1(BlockPos var0, int var1_2, int var2_4, double var3_6, boolean var5_7, boolean var6_8, boolean var7_9, BreakESPMode var8_10, IRenderer3D var9_11) {
        block11: {
            block10: {
                var10_12 = BlockPosUtil3.longValue ^ 124958592523690L;
                var12_13 = Search.getString();
                var0_1 = var1_2;
                var1_3 = var0;
                v0 = FastBreak.fastBreak.isToggled();
                if (var12_13 != null) {
                    if (v0 != 0 && FastBreak.fastBreak.enumSetting_3.getValue() == Mode24.NORMAL) {
                        var3_6 = Math.min(1.0, var3_6 / (double)(1.0f - ((Float)FastBreak.fastBreak.numberSetting.getValue()).floatValue()));
                    }
                    v0 = ColorUtils.interpolateColor(var0_1, var2_4, var3_6);
                }
                var0_1 = v0;
                var17_14 = Globals.Minecraft;
                var21_15 = var1_3;
                var20_16 = var17_14.level;
                var24_17 = Globals.Minecraft;
                var16_18 = var1_3;
                var15_19 = var24_17.level;
                var14_20 = ((Level)var20_16).method_8320(var21_15);
                var2_5 = ((BlockBehaviour.class_4971)var14_20).method_26218((BlockGetter)var15_19, var16_18);
                v1 = var8_10;
                v2 = BreakESPMode.STATIC;
                if (var12_13 != null) {
                    if (v1 == v2) {
                        if (!var2_5.method_1110()) {
                            var9_11.drawShape(var2_5, var1_3.method_10263(), var1_3.method_10264(), var1_3.method_10260(), var5_7, (boolean)var6_8, var0_1);
                            return;
                        }
                        var9_11.drawBox(var1_3, var5_7, (boolean)var6_8, var0_1);
                        return;
                    }
                    v1 = var8_10;
                    v2 = BreakESPMode.OUT;
                }
                if (v1 == v2) {
                    var3_6 = 1.0 - var3_6;
                }
                v3 = new VoxelShape[1];
                v3[3 >> 2] = Shapes.method_1073();
                var13_21 = v3;
                var2_5.method_1089((Shapes.class_260)LambdaMetafactory.metafactory(null, null, null, (DDDDDD)V, lambda$renderBreakESP$2(double org.rusherhack.client.impl.BreakESPMode net.minecraft.world.phys.shapes.VoxelShape[] double double double double double double ), (DDDDDD)V)((double)var3_6, (BreakESPMode)var8_10, (VoxelShape[])var13_21));
                v4 = var13_21[2 & 5];
                v5 = var1_3.method_10263();
                v6 = var1_3.method_10264();
                v7 = var1_3.method_10260();
                v8 = var6_8;
                if (var12_13 == null) ** GOTO lbl63
                if (v8 == 0) ** GOTO lbl-1000
                v8 = var7_9;
                if (var12_13 != null) {
                    ** if (v8 != 0) goto lbl-1000
lbl-1000:
                    // 1 sources

                    {
                        v8 = 5 >> 2;
                        v9 = var0_1;
                        ** GOTO lbl64
                    }
                }
                ** GOTO lbl63
lbl-1000:
                // 2 sources

                {
                    v8 = 0;
lbl63:
                    // 3 sources

                    v9 = var0_1;
                }
lbl64:
                // 2 sources

                var9_11.drawShape(v4, v5, v6, v7, var5_7, (boolean)v8, v9);
                v10 = var6_8;
                if (var12_13 == null) break block10;
                if (v10 == 0) break block11;
                v10 = var7_9;
            }
            if (v10 != 0) {
                var9_11.drawShape(var2_5, var1_3.method_10263(), var1_3.method_10264(), var1_3.method_10260(), (boolean)(3 ^ 3), 3 >> 1, var0_1);
            }
        }
    }

    @Subscribe(priority=-401)
    public void setEventRender3D(EventRender3D eventRender3D) {
        Int2ObjectMap.Entry entry;
        Int2ObjectMap<BlockDestructionProgress> int2ObjectMap;
        String string;
        IRenderer3D iRenderer3D;
        BlockPosUtil3 blockPosUtil3;
        block14: {
            Minecraft class_3102;
            block13: {
                block12: {
                    float f;
                    int n;
                    block11: {
                        long l = longValue ^ 0x921B10DAC10L;
                        blockPosUtil3 = this;
                        iRenderer3D = eventRender3D.getRenderer();
                        string = Search.getString();
                        IRenderer3D iRenderer3D2 = iRenderer3D;
                        iRenderer3D2.begin(eventRender3D.getMatrixStack());
                        iRenderer3D2.setLineWidth(((Float)blockPosUtil3.numberSetting.getValue()).floatValue());
                        iRenderer3D.setDepthTest((Boolean)blockPosUtil3.booleanSetting_3.getValue());
                        n = ((Boolean)blockPosUtil3.booleanSetting_1.getValue()).booleanValue();
                        if (string == null) break block11;
                        if (n != 0) break block12;
                        class_3102 = Globals.Minecraft;
                        if (string == null) break block13;
                        float f2 = ((IMixinMultiPlayerGameMode)class_3102.gameMode).getDestroyProgress() - 0.0f;
                        n = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                    }
                    if (n <= 0) break block12;
                    blockPosUtil3.floatValue = f = (float)MathUtils.interpolate(((IMixinMultiPlayerGameMode)Globals.Minecraft.gameMode).getDestroyProgress(), blockPosUtil3.floatValue, eventRender3D.getPartialTicks());
                    int2ObjectMap = ((IMixinLevelRenderer)Globals.Minecraft.levelRenderer).getDestroyingBlocks();
                    if (string == null) break block14;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer class_7462 = MonsterRoomFeature.player;
                    entry = (BlockDestructionProgress)int2ObjectMap.get(((Entity)class_7462).method_5628());
                    if (entry != null) {
                        BlockPosUtil3.doclass_2338_1(entry.method_13991(), blockPosUtil3.colorSetting_1.getValueRGB(), blockPosUtil3.colorSetting.getValueRGB(), f, (Boolean)blockPosUtil3.booleanSetting_2.getValue(), (Boolean)blockPosUtil3.booleanSetting_4.getValue(), (Boolean)blockPosUtil3.booleanSetting.getValue(), (BreakESPMode)((Object)blockPosUtil3.enumSetting.getValue()), iRenderer3D);
                    }
                }
                class_3102 = Globals.Minecraft;
            }
            int2ObjectMap = ((IMixinLevelRenderer)class_3102.levelRenderer).getDestroyingBlocks();
        }
        ObjectIterator objectIterator = int2ObjectMap.int2ObjectEntrySet().iterator();
        block0: while (true) {
            ObjectIterator objectIterator2 = objectIterator;
            block1: while (true) {
                int n = objectIterator2.hasNext();
                while (n != 0) {
                    entry = (Int2ObjectMap.Entry)objectIterator.next();
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                    if (entry.getKey().equals(((Entity)ChatTypeDecoration).method_5628())) continue block0;
                    BlockDestructionProgress class_31912 = (BlockDestructionProgress)entry.getValue();
                    if (string != null) {
                        n = class_31912.method_13988();
                        if (string == null) continue;
                        if (n == -1) {
                            objectIterator2 = objectIterator;
                            continue block1;
                        }
                        class_31912 = (BlockDestructionProgress)entry.getValue();
                    }
                    eventRender3D = class_31912.method_13991();
                    int n2 = blockPosUtil3.weakHashMap.containsKey(eventRender3D);
                    if (string != null) {
                        if (n2 == 0) {
                            blockPosUtil3.weakHashMap.put((BlockPos)eventRender3D, Float.valueOf(((BlockDestructionProgress)entry.getValue()).method_13988()));
                        }
                        n2 = ((BlockDestructionProgress)entry.getValue()).method_13988();
                    }
                    float f = (float)MathUtils.interpolate(n2, blockPosUtil3.weakHashMap.get(eventRender3D).floatValue(), 0.07);
                    BlockPosUtil3 blockPosUtil32 = blockPosUtil3;
                    EventRender3D eventRender3D2 = eventRender3D;
                    blockPosUtil32.weakHashMap.put((BlockPos)eventRender3D2, Float.valueOf(f));
                    BlockPosUtil3.doclass_2338_1((BlockPos)eventRender3D2, blockPosUtil32.colorSetting_1.getValueRGB(), blockPosUtil3.colorSetting.getValueRGB(), f / 10.0f, (Boolean)blockPosUtil3.booleanSetting_2.getValue(), (Boolean)blockPosUtil3.booleanSetting_4.getValue(), (Boolean)blockPosUtil3.booleanSetting.getValue(), (BreakESPMode)((Object)blockPosUtil3.enumSetting.getValue()), iRenderer3D);
                    objectIterator2 = objectIterator;
                    continue block1;
                }
                break;
            }
            iRenderer3D.end();
            return;
        }
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x60C7A56FD999L;
        return this.enumSetting.getDisplayValue();
    }

    public BlockPosUtil3() {
        long l = longValue ^ 0x3DC468449B46L;
        long cfr_ignored_0 = 0x4A597AD3798BDCEDL ^ l;
        long cfr_ignored_1 = 0x7C9739BD9797718BL ^ l;
        super("BreakESP", "Highlights blocks that are being broken", ModuleCategory.RENDER);
        BlockPosUtil3 blockPosUtil3 = this;
        long cfr_ignored_2 = 0x50B22E1F05BF3C45L ^ l;
        this.booleanSetting_1 = new BooleanSetting("IgnoreSelf", 5 >> 2);
        BlockPosUtil3 blockPosUtil32 = this;
        long cfr_ignored_3 = 0x301E834E64DE90DFL ^ l;
        blockPosUtil3.enumSetting = new EnumSetting<BreakESPMode>("Mode", BreakESPMode.IN);
        BlockPosUtil3 blockPosUtil33 = this;
        long cfr_ignored_4 = 0x3C4834FFBD85804AL ^ l;
        long cfr_ignored_5 = 0x14637489BFC568FFL ^ l;
        this.colorSetting_1 = new ColorSetting("StartColor", ColorUtils.transparency(Color.CYAN, 50));
        BlockPosUtil3 blockPosUtil34 = this;
        long cfr_ignored_6 = 0xB1EBDD21714CA9FL ^ l;
        long cfr_ignored_7 = 0x17BFBB204AA1B5BEL ^ l;
        this.colorSetting = new ColorSetting("EndColor", ColorUtils.transparency(Color.CYAN, 50));
        BlockPosUtil3 blockPosUtil35 = this;
        long cfr_ignored_8 = 0x5EB4C32766321CA5L ^ l;
        long cfr_ignored_9 = 0x366F140E1346DD6EL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Fill", "Fill the box", 5 >> 2);
        BlockPosUtil3 blockPosUtil36 = this;
        long cfr_ignored_10 = 0x5F301007F945CDCDL ^ l;
        long cfr_ignored_11 = 0x63D70067068CF9D9L ^ l;
        this.booleanSetting_4 = new BooleanSetting("Outline", "Outline the box", 3 >> 1);
        BlockPosUtil3 blockPosUtil37 = this;
        long cfr_ignored_12 = 0x4F2A0FC8C50CBA78L ^ l;
        long cfr_ignored_13 = 0x135E539695818F0AL ^ l;
        this.numberSetting = new NumberSetting<Float>("Width", "Width of outline", Float.valueOf(2.0f), Float.valueOf(0.1f), Float.valueOf(3.0f));
        BlockPosUtil3 blockPosUtil38 = this;
        long cfr_ignored_14 = 0x961C55439E28C1EL ^ l;
        this.booleanSetting = new BooleanSetting("Static", (3 & 4) != 0).setVisibility(() -> {
            long l = longValue ^ 0x51D410787657L;
            if (this.enumSetting.getValue() != BreakESPMode.STATIC) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        BlockPosUtil3 blockPosUtil39 = this;
        long cfr_ignored_15 = 0x3DBA74EDE7EF8335L ^ l;
        long cfr_ignored_16 = 0x69F44510CBCC9779L ^ l;
        blockPosUtil39.booleanSetting_3 = new BooleanSetting("DepthTest", "Hide hidden sides", 3 >> 2);
        blockPosUtil39.weakHashMap = new WeakHashMap();
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.numberSetting;
        settingArray[3 & 5] = this.booleanSetting;
        this.booleanSetting_4.addSubSettings(settingArray);
        long cfr_ignored_17 = 0x7DBC93663AAD3C2EL ^ l;
        Setting[] settingArray2 = new Setting[7];
        settingArray2[5 >> 3] = this.booleanSetting_1;
        settingArray2[5 >> 2] = this.enumSetting;
        settingArray2[2] = this.colorSetting_1;
        settingArray2[3] = this.colorSetting;
        settingArray2[4] = this.booleanSetting_2;
        settingArray2[5] = this.booleanSetting_4;
        long cfr_ignored_18 = 0x7089448046524410L ^ l;
        settingArray2[6] = this.booleanSetting_3;
        this.registerSettings(settingArray2);
    }

    /*
     * Unable to fully structure code
     */
    private static /* synthetic */ void lambda$renderBreakESP$2(double var0, BreakESPMode var2_1, VoxelShape[] var3_2, double var4_3, double var6_4, double var8_5, double var10_6, double var12_7, double var14_8) {
        var16_9 = BlockPosUtil3.longValue ^ 133986808104705L;
        v0 = var2_1;
        var2_1 = var3_2;
        var3_2 = v0;
        var19_10 = var4_3;
        var21_11 = var6_4;
        var23_12 = var8_5;
        var18_13 = Search.getString();
        var4_3 = var10_6 - var4_3;
        var6_4 = var12_7 - var6_4;
        var8_5 = var14_8 - var8_5;
        var10_6 = var0 * var4_3;
        var12_7 = var0 * var6_4;
        v1 = var0 * var8_5;
        if (var18_13 != null) {
            var14_8 = v1;
            if (var3_2 != BreakESPMode.IN_OUT) {
                var10_6 /= 2.0;
                var12_7 /= 2.0;
                var14_8 /= 2.0;
            }
            v1 = var19_10 + var10_6;
        }
        var25_14 = v1;
        var4_3 = var19_10 + var4_3 - var10_6;
        var10_6 = var21_11 + var12_7;
        var6_4 = var21_11 + var6_4 - var12_7;
        var12_7 = var23_12 + var14_8;
        var8_5 = var23_12 + var8_5 - var14_8;
        v2 = var4_3;
        v3 = var25_14;
        if (var18_13 == null) ** GOTO lbl36
        if (v2 >= v3) {
            v4 = Shapes.method_1081((double)var25_14, (double)var10_6, (double)var12_7, (double)var4_3, (double)var6_4, (double)var8_5);
        } else {
            v2 = var4_3;
            v3 = var6_4;
lbl36:
            // 2 sources

            v4 = Shapes.method_1081((double)v2, (double)v3, (double)var8_5, (double)var25_14, (double)var10_6, (double)var12_7);
        }
        var3_2 = v4;
        v5 = var2_1;
        v5[3 & 4] = Shapes.method_1082((VoxelShape)v5[3 & 4], (VoxelShape)var3_2, (BooleanOp)BooleanOp.OR);
    }

    @Subscribe(stage=Stage.PRE)
    private void setUtil(Util object) {
        long l = longValue ^ 0x2E56FAAFB904L;
        BlockPosUtil3 blockPosUtil3 = object2;
        Object object2 = object;
        object = blockPosUtil3;
        ((BlockPosUtil3)object).floatValue = ((IMixinMultiPlayerGameMode)Globals.Minecraft.gameMode).getDestroyProgress();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        BlockPosUtil3.longValue = VectorUtil.calcUtil3_2(-6409363394972335502L, -5386740049934556700L, MethodHandles.lookup().lookupClass()).calcLong_10(195200598332180L);
                        BlockPosUtil3.listOfObject = new Object[149];
                        BlockPosUtil3.listOfString_2 = new String[149];
                        BlockPosUtil3.doVoid_436();
                        BlockPosUtil3.map = new HashMap<K, V>(13);
                        var11 = BlockPosUtil3.longValue ^ 102591305032231L;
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
                        var20_3 = new String[15];
                        var18_4 = 0;
                        var17_5 = "\u00bd\u0089\u00e5\\#\u00a4m\u00c6\u009d\u00d1\u00b6Y\u00c1\u0011\u00c1\u00e1/\u0084\u00e9Mh\u009f\"\u0091\u0018\u00e4E\u0014=\u00e5s\u00b4[\u00d7\u0004G]Vl\u00d1I$)\u00ab\u00b5^\u00f4;!(\u00d2-EMt\u00e3\u009a\u0081L\u00e4\u00c2\u00d8V\u00d0\u00e1\u00a0\u001bi\u00e1\u00c4\u0002\u00d6vC\u00e3\u00eb\"\u00a0\u00c1\u00b1\n(5d\u00f8\u00808\u00f6x\u00fa \\J\u00c1\u0082\u00b99\u00f3~d\u00f5\u0091\u00d9\u00fb\u00d9m\u00f5\u0095\u00ab\u00afl\u00b6\u0010\u00f6\"\u0099\u00e1\u00ef3\u008f\u00d3Y\u00ed\u0010\u008c\u00b9>\u0081\u00f5\u00fb\u0002\u00b9\u009e \u00fe\u00b0\u00cfJ\u0003F\u0010H|8\u0099U\u00ed\u00c7\u00efg\u00a4|g\u0080\u00b0\u00cbr\u0010\u00feu\u009d\u00ef\u00a0\u00f8\u00c7\u00f5\u00ae\u00cc\u00d9\u00f5\u0004\u009f\u00f0e \u00c4\u00e5.!\u009e\u00d1\u001ab\u00dd;\u0095\u000b>\u0013\u00ac=\u00e1\u008f\u00d3\u00ff*\u008a\u00f6j\u00fa]NM\u00f0\u0098\u00c8\u0000\u00107\u00f0\u00c2\u0080A\u00bf\u0018\u00dcf\u00aefZ\u00c9\u001c=\u00d0 \u0015\u00b6\u00f5Q\u008e\u00b1;\u00ee\u00c0\u00f6M\u00bc\u00fbp\"\u00dbt#\u00fb\u00e0~94W\u00f6'k\u00fdD\u00e9/\u00c6 r0&\u00ac7\u00ce\u0089ax.\u0082\u00d6\u001cW\u0096L\f1i\u0016\u00cd\u0084\u00df\u0099\u009e&sz\u00ad\u009c@7\u0010\u007f\u00bb'\u0094\u00e3x\u00c1\u0095t\u00beH\u00a4\u00a9\u0086\u00e2\u008bH\t\u007f.K\u00da\u001b\u001c\u00d1\u00de\u0000\u00e4v\u00d4x\u00e6qN%\u0086\u00e5\u009e\u0093\u0080^\u00b3\u007f*\u00acf\u00beL`\u00d9O;I,!C\u00b2\u00bdN\u0082\u00b6\u00d0\u001eG\u0002\u00f5\u00a4\u000b\u00a6l\u009d\u00f1\u00e3\u00ba\u000e@\u00df?\u00d0Mc382\u000eU_\u00ea\u001d";
                        var19_6 = "\u00bd\u0089\u00e5\\#\u00a4m\u00c6\u009d\u00d1\u00b6Y\u00c1\u0011\u00c1\u00e1/\u0084\u00e9Mh\u009f\"\u0091\u0018\u00e4E\u0014=\u00e5s\u00b4[\u00d7\u0004G]Vl\u00d1I$)\u00ab\u00b5^\u00f4;!(\u00d2-EMt\u00e3\u009a\u0081L\u00e4\u00c2\u00d8V\u00d0\u00e1\u00a0\u001bi\u00e1\u00c4\u0002\u00d6vC\u00e3\u00eb\"\u00a0\u00c1\u00b1\n(5d\u00f8\u00808\u00f6x\u00fa \\J\u00c1\u0082\u00b99\u00f3~d\u00f5\u0091\u00d9\u00fb\u00d9m\u00f5\u0095\u00ab\u00afl\u00b6\u0010\u00f6\"\u0099\u00e1\u00ef3\u008f\u00d3Y\u00ed\u0010\u008c\u00b9>\u0081\u00f5\u00fb\u0002\u00b9\u009e \u00fe\u00b0\u00cfJ\u0003F\u0010H|8\u0099U\u00ed\u00c7\u00efg\u00a4|g\u0080\u00b0\u00cbr\u0010\u00feu\u009d\u00ef\u00a0\u00f8\u00c7\u00f5\u00ae\u00cc\u00d9\u00f5\u0004\u009f\u00f0e \u00c4\u00e5.!\u009e\u00d1\u001ab\u00dd;\u0095\u000b>\u0013\u00ac=\u00e1\u008f\u00d3\u00ff*\u008a\u00f6j\u00fa]NM\u00f0\u0098\u00c8\u0000\u00107\u00f0\u00c2\u0080A\u00bf\u0018\u00dcf\u00aefZ\u00c9\u001c=\u00d0 \u0015\u00b6\u00f5Q\u008e\u00b1;\u00ee\u00c0\u00f6M\u00bc\u00fbp\"\u00dbt#\u00fb\u00e0~94W\u00f6'k\u00fdD\u00e9/\u00c6 r0&\u00ac7\u00ce\u0089ax.\u0082\u00d6\u001cW\u0096L\f1i\u0016\u00cd\u0084\u00df\u0099\u009e&sz\u00ad\u009c@7\u0010\u007f\u00bb'\u0094\u00e3x\u00c1\u0095t\u00beH\u00a4\u00a9\u0086\u00e2\u008bH\t\u007f.K\u00da\u001b\u001c\u00d1\u00de\u0000\u00e4v\u00d4x\u00e6qN%\u0086\u00e5\u009e\u0093\u0080^\u00b3\u007f*\u00acf\u00beL`\u00d9O;I,!C\u00b2\u00bdN\u0082\u00b6\u00d0\u001eG\u0002\u00f5\u00a4\u000b\u00a6l\u009d\u00f1\u00e3\u00ba\u000e@\u00df?\u00d0Mc382\u000eU_\u00ea\u001d".length();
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
                            var20_3[var18_4++] = BlockPosUtil3.calcString_302(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0016\u00ed{\u00a4B\u00d9\u00bf \u00e2\u00c8zL\u009ep\u0089-\u0084G\u0004\u00a7\u001eXn\u009c\u0007~\u00e5Y\u00b7S\u00e7.(C\u00f4\u00c4l\u00a4\u00b0\u00a5e\u00ad#\u00c4u\u00b7\u0014~\u00a6\u0017\u00ee\u0090$\u00f6{\u00dej\u0013[7\u00e1\u00ba\u00c3\u009a\u008e\u0088\u00cf\u008e\u00d2\u00ae\u00c4k\u0083";
                            var19_6 = "\u0016\u00ed{\u00a4B\u00d9\u00bf \u00e2\u00c8zL\u009ep\u0089-\u0084G\u0004\u00a7\u001eXn\u009c\u0007~\u00e5Y\u00b7S\u00e7.(C\u00f4\u00c4l\u00a4\u00b0\u00a5e\u00ad#\u00c4u\u00b7\u0014~\u00a6\u0017\u00ee\u0090$\u00f6{\u00dej\u0013[7\u00e1\u00ba\u00c3\u009a\u008e\u0088\u00cf\u008e\u00d2\u00ae\u00c4k\u0083".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = BlockPosUtil3.calcString_302(var21_9).intern();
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
                BlockPosUtil3.listOfString = var20_3;
                BlockPosUtil3.listOfString_1 = new String[15];
                BlockPosUtil3.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u009c$\u00d7b\u00a9\u00df2\u00d5\u0018\u000f\u00a5\u008a0\u008c\u00c6\u00f7";
                var5_15 = "\u009c$\u00d7b\u00a9\u00df2\u00d5\u0018\u000f\u00a5\u008a0\u008c\u00c6\u00f7".length();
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
                    var4_14 = "\u0005\u00d2y\u0097\u0085u\u001c\u0083\u009adEB\u00a22\u0007.";
                    var5_15 = "\u0005\u00d2y\u0097\u0085u\u001c\u0083\u009adEB\u00a22\u0007.".length();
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
        BlockPosUtil3.listOfLong = var6_12;
        BlockPosUtil3.listOfInteger = new Integer[4];
        BlockPosUtil3.listOfString[5] = "\n\u0099\u009a\u0098\u00c7\u00c67x";
        BlockPosUtil3.listOfString[6] = "\u00a2\u00a6\u008f\u00b3g\u0097\u00b7\u00b8";
        BlockPosUtil3.listOfString_2[1] = "java/lang/Float";
        BlockPosUtil3.listOfString_2[13] = "java/lang/Boolean";
        BlockPosUtil3.listOfString_2[17] = "java/lang/Integer";
        BlockPosUtil3.listOfString_2[20] = "java/lang/Void";
        BlockPosUtil3.listOfString_2[22] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_203(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_302(byte[] byArray) {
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

    private static String calcString_303(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x94E;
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
            BlockPosUtil3.listOfString_1[n2] = BlockPosUtil3.calcString_302(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_489(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockPosUtil3.calcString_303(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_534(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_474(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5FB4;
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
            BlockPosUtil3.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_475(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockPosUtil3.calcInt_474(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_535(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_476(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 18;
            case 2 -> 51;
            case 3 -> 39;
            case 4 -> 12;
            case 5 -> 49;
            case 6 -> 23;
            case 7 -> 2;
            case 8 -> 13;
            case 9 -> 59;
            case 10 -> 28;
            case 11 -> 29;
            case 12 -> 9;
            case 13 -> 61;
            case 14 -> 53;
            case 15 -> 45;
            case 16 -> 15;
            case 17 -> 21;
            case 18 -> 17;
            case 19 -> 0;
            case 20 -> 60;
            case 21 -> 34;
            case 22 -> 48;
            case 23 -> 27;
            case 24 -> 5;
            case 25 -> 38;
            case 26 -> 46;
            case 27 -> 36;
            case 28 -> 7;
            case 29 -> 3;
            case 30 -> 35;
            case 31 -> 32;
            case 32 -> 56;
            case 33 -> 57;
            case 34 -> 4;
            case 35 -> 8;
            case 36 -> 11;
            case 37 -> 14;
            case 38 -> 44;
            case 39 -> 42;
            case 40 -> 55;
            case 41 -> 20;
            case 42 -> 31;
            case 43 -> 54;
            case 44 -> 30;
            case 45 -> 50;
            case 46 -> 63;
            case 47 -> 62;
            case 48 -> 16;
            case 49 -> 1;
            case 50 -> 41;
            case 51 -> 58;
            case 52 -> 52;
            case 53 -> 6;
            case 54 -> 26;
            case 55 -> 10;
            case 56 -> 19;
            case 57 -> 33;
            case 58 -> 22;
            case 59 -> 47;
            case 60 -> 37;
            case 61 -> 43;
            case 62 -> 40;
            default -> 24;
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
        BlockPosUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_436() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "ju62:)vo4n =fl\u007f\u007f$5`i%2!1uk\u007f\u013a";
        objectArray[1] = Float.TYPE;
        BlockPosUtil3.listOfString_2[1] = "java/lang/Float";
        objectArray[2] = "\b+*b``\u00141(>zt\u00042c/~|\u000279bse\u000ew,/qp\u0014*\">a;\u00045$)|aI\u0010\u0000%j|\t\u00148 f|75,5wg 8 )_z\u0003<";
        objectArray[3] = "%g,9+7%g;e'8?,;{'-8]k&v";
        objectArray[4] = "Dn,O,YDn;\u0013 V^%;\r CYTnRw";
        objectArray[5] = "N.M\u0012\u001f}R4ON\u0005iB7\u0004_\u0001aD2^\u0012\fxHrmP\u0002j@0Y";
        objectArray[6] = " #/B\u0019| #8\u001e\u0015s:h8\u0000\u0015f=\u0019jYE";
        objectArray[7] = "~Yz7)8bCxk3,r@3z4?t\u0005n|/9xEz7\u001e#dFN|/9xEz";
        objectArray[8] = "2\u001b5yH@.\u00017%RT>\u0002|4UG8G!2NA4\u00075yiP)\u001d;9]";
        objectArray[9] = "aR\u0011\u0014(|j]\u0000[IraV\u0004\u0001";
        objectArray[10] = "\u001f4i$\n\u0004\u0003.kx\u0010\u0010\u0013- i\u0014\u0018\u0015(z$\u0011\u001c\u0000* \u0498";
        objectArray[11] = "T<n1wxT<ym{wNwys{bI\u0006,,\"";
        objectArray[12] = "Y[1w\u000e(Y[&+\u0002'C\u0010&5\u00022DawjPy";
        objectArray[13] = Boolean.TYPE;
        BlockPosUtil3.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = "/`^\u007fVt1hD05`5%mp\fs<";
        objectArray[15] = ".^=\u007f\rG0V'0tW%T\u0003\u007fPZ\t^;";
        objectArray[16] = "L.\u0001ShwL.\u0016\u000fdxVe\u0016\u0011dmQ\u0014BI3";
        objectArray[17] = Integer.TYPE;
        BlockPosUtil3.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "\u0002\u0019R \u001bZ\u001e\u0003P|\u0001N\u000e\u0000\u001bm\u0005F\b\u0005A \b_\u0004EPx\fA\u0019\u0018\u001b|\fA\t\u000eG ,Y\b\u0005A\\\fA\t\u000eG";
        objectArray[19] = "+\u0003u\u0000?R7\u0019w\\%F'\u001a<M!N!\u001ff\u0000,W-_`K#C!\u0003<g\u001fB*\u0015w\\(Uw5";
        objectArray[20] = Void.TYPE;
        BlockPosUtil3.listOfString_2[20] = "java/lang/Void";
        objectArray[21] = "\u0016z\u0015-%n\n`\u0017q?z\u001ac\\`8i\u001c&\u0007w>w\n&?b#s,|\u001bo$";
        objectArray[22] = Double.TYPE;
        BlockPosUtil3.listOfString_2[22] = "java/lang/Double";
        objectArray[23] = "OR[#\u001f\u0018D]Jlx\u001aQVJ'C";
        objectArray[24] = "5u\u0014]\u001a~1h\u0014L\u0007~rg[[\u0000b(hV\u0006\u001bu6dY\\\u00079\u0013cPM\u0017c\u000fdN";
        objectArray[25] = "7;X\u000fzV3&X\u001egVp)\u0017\t`J*&\u001aT{]4*\u0015\u000eg\u0011\u0011-\u001c\u001fwK\u0017;\u0013\buK1=";
        objectArray[26] = ".\u000f4\b3Z2\u00156T)N\"\u0016}E-F$\u0013'\b _(S C5[(\u00134\b\u0002@-\u0012!u$[5\u0014=A";
        objectArray[27] = "C&]DQ4C&J\u0018];YmJ\u0006].^\u001c\u001a[\u0005l";
        objectArray[28] = "/5\u007f\u000ez\u00071=eA\u001d\u0006 &h\u001b;\u0000";
        objectArray[29] = "F$F`k<Z>D<q(J=\u000f-u L8U`x9@x@-z,Z%N<jg[3O*|;\u0007\u001fl'a G\u001aD8|%{3O*|;L$";
        objectArray[30] = "}7in\u0011*y*i\u007f\f*:%&h\u000b6`*+5\u0016-`0iR\u00117&\f%q\u001a `\u000e&k";
        objectArray[31] = "0}\u000bT*.,g\t\b0:<dB\u00197):!\u001f\u001f,/6a\u000bT\u001a40c\t\u001b6\b:{\u0018\u00136<";
        objectArray[32] = "\u0018.\u0003t\u001b%\u0013!\u0012;w&\u001d#\u0010t[";
        objectArray[33] = "9CVb\u001e\\%YT>\u0004H5Z\u001f/\u0000@3_Eb\rY?\u001fT:\tG\"B\u001f>\tG2TCb)_3_E\u001e\tG2TC\u007f(";
        objectArray[34] = "@k=xb|Kd,7\n|Ek?";
        objectArray[35] = "7zfg\u001cg7zq;\u0010h-1q%\u0010}*@&|I9";
        objectArray[36] = "\u001b@W#97\u001f]W2$7\\R\u0018%#+\u0006]\u0015x>0\u0006GW\u001f9*@{\u001b<2=\u0006y\u0018&s\u001b\u001c@\u000b/";
        objectArray[37] = "mk48svmk#d\u007fyw #z\u007flpQw /";
        objectArray[38] = "\n*\t\u000f~\u0018\u00160\u000bSd\f\u00063@B`\u0004\u00006\u001a\u000fe\u0000\u00154@\u0351";
        objectArray[39] = "0\u000eIl\t.;\u0001X#t6(\u0006Qj";
        objectArray[40] = "j*aIwFv0c\u0015mRf3(\u0004jA`vu\u0002qGl6aIKFh:c\u0015VVq,o\tb";
        objectArray[41] = ">D[\u001f7y#Q\u0003=vt;W";
        objectArray[42] = "E.5\u0004?\u0018Y47X%\fI7|I!\u0004O2&\u0004,\u001dCr4O,\u0019_.7\u0004 \u0002N)>Oc E8'F(.K(7M\"\u001fS";
        objectArray[43] = "3\u0017,X{i\u001a.0By5\u0000: A2$\u0007)&\u0004o\"\u001c/*D{i;>7^u)\u000f`";
        objectArray[44] = "\u0010\u0007\u000b,zR\f\u001d\tp`F\u001c\u001eBadN\u001a\u001b\u0018,aJ\u000f\u0019BpmI\u001b\u0010\u001e,\u0529";
        objectArray[45] = "<H\u0004W:l R\u0006\u000b x0QM\u001a'k6\u0014\u0016\r!u \u00145\u001c:j:U\r";
        objectArray[46] = "2\u001fw\u0015i_,\u0017mZ!_6\u001du\u001d(Dv<n\u001b+O9\u0010R\u00017Z4\u0017d\u0006";
        objectArray[47] = ",jxC\u0017)0pz\u001f\r= s1\u000e\t5&vkC\u0004,*6y\b\u0004(6jzC\b3'ms\bK\u0011,|j\u0001\u0000";
        objectArray[48] = "<f\u000f.\u0017y\u0015_\u00134\u0015%\u000fK\u00037^4\bX\u0005r\u00032\u0013^\t2\u0017y4O\u0014(\u00199\u0000\u0011";
        objectArray[49] = "\\2i\u001c\u000e/@(k@\u0014;P+ Q\u0013(Vn{F\u00156@nM]\u00105A\u0015z[\u0010)";
        objectArray[50] = "mIY)JssACf7cs";
        objectArray[51] = "\u000f\u001240\u0015;\u0011\u001a.\u007f];\u000b\u001068T K#04_'\u0006\u001264";
        objectArray[52] = "-P9&)V-P.z%Y7\u001b.d%L0j\u007f<s";
        objectArray[53] = ":\u0000\u0013?z;:\u0000\u0004cv4 K\u0004}v!':U$.";
        objectArray[54] = "7!\u0002K\u0003-7!\u0015\u0017\u000f\"-j\u0015\t\u000f7*\u001bDS[";
        objectArray[55] = "q$\u001bfM3z+\n).>o-";
        objectArray[56] = "M9\u0018KkiQ#\u001a\u0017q}A Q\u0006uuG%\u000bKpqR'Q\u01f5";
        objectArray[57] = "7*7Mg,7* \u0011k#-a \u000fk6*\u0010qU2u";
        objectArray[58] = "59N[\u0005959Y\u0007\t6/rY\u0019\t#(\u0003\b@Qt80[\u0006\u001b\u000fij\n";
        objectArray[59] = "\u001e\u0004VrO\u0006\u0002\u001eT.U\u0012\u0012\u001d\u001f?Q\u001a\u0014\u0018ErT\u001e\u0001\u001a\u001f\u0190";
        objectArray[60] = "$\"\u0005\u001a]f$\"\u0012FQi>i\u0012XQ|9\u0018@\r\u0002=";
        objectArray[61] = "+MBTC!7W@\bY5'T\u000b\u0019]=!QQTP$-\u0011C\u001fP 1M@T\\; JI\u001f\u001f\u0000+XB\u0016T5&S@7^01S@";
        objectArray[62] = "JS\u0002(k{HP\u001c(\nhNK|,wyS[\r.xx\u00187BotwOF@`u<#";
        objectArray[63] = "\u0012!r)\u0004BG6z'e\u001a\u0015:s2\t(Ex)ee\u0014C-p:\u0005\u0018\u0016<#U";
        objectArray[64] = "\u0011R\u0011.:T\u0000_\u0000/V`;f=\u0011-V\u0000\u0010\u0017n<[\u0011\u0011";
        objectArray[65] = "R;\"!\u0014>\u000589cu=X/RuNjE?#v\u000b=ZC";
        objectArray[66] = "&po&\u0016}9&v+*l.3c7Rj,&r *c4ug=Fa4v2MDqr&~!Fqqs\u000e#V7!?b!V4tO`1\u0010d8#b1\u00131H";
        objectArray[67] = "BM%!\u0013.\u0002F(5c%\u0013Q\u00149\t\u0017\u0012A3%\u0005#\u0004=?$\u000evE[\u007f/\u00017\u007fPt~\u00180\u000eS1)\u0007L";
        objectArray[68] = "a\u0016ff\u0007:r\u00061a9zg\u0012qh~j\u000e\u001d7nZkn\u0011b\u007f\t\u0004a\u0016ff\u0007:r\u00061a9";
        objectArray[69] = "{(08Q/;#=,!\"+$\u00044E0+Xd _=*)f/^vF";
        objectArray[70] = "K(8X\u0012\u0016\fo;[\u0007q\u0017s:)\u0018\rH{,E\u001a\rK.\\G\nK\u001bb0E\nHN\u00122UL\u0018\u0002~0UOMr";
        objectArray[71] = "\u00009B\u007fTBM4\u001d|2\u01c4}3\u00169I\u0015\u00143\u0013hW(\u0007s\u0017y\u000fA\u0007vFg2";
        objectArray[72] = "\u001cC )\"-\u0002T,'K)\u0010G\u00112/;\u0010a\u0000\u0011K-FP,4+!\u0013A\u007f[";
        objectArray[73] = "\u0011!\f\t\u0007yOwQ\u0003;o\u001faz^@|\bzGR]o8yQXX{ry\rAY~\faTMK\u0000";
        objectArray[74] = "Qh0kO\\\rt49#\t\n|n8t^T/3T\u0018\b[+k5M\\P(";
        objectArray[75] = "O79_\u0016\u001d\u0013+=\rzH\u0014#g\f-\u001fK~<`E_\r%o[\u0015_\u0010t";
        objectArray[76] = "\u0004\u000fZ\u0015VBP\rPL\u001b>\u05134AF\u001e[YE@\u001a\t\u0002";
        objectArray[77] = "\u0013>Hw\u0006V\u0011~X\u0006\u00139M~\u0004<\u000f\tB9D`";
        objectArray[78] = "\u0016]\u0007\u0000b\u0003L\nA\u000b{sA\u0004W\u0001r$\u0016^\u0004[\u001eJ\u0017X_\u0019n\u0010@\u001eT\u0000";
        objectArray[79] = "D\u0017\u001f^Q\u001c\u0017\u0011IFWz\u0018CRC\t\u0016*\u0017\u0016\u001cUzD\u0017\\O_\u0014\u001cH\\J\u0013z";
        objectArray[80] = ";6^>Z\u000e#oR,$\u00119q\u0016\u001bN\u00122fP\u0011B\f%|w1Xp?=K;\u001f\f#4E?$";
        objectArray[81] = "J=^qX\u0017W(W4c\u001dH>K`\n\u0011q0Kp\u000ew\u001e?^0\u000e\u0015C4P`c";
        objectArray[82] = "eOfx/Gg\u000fv\t\u020b(?L{{=C![wu";
        objectArray[83] = "\u0015u@\u00133\u001c\u0017v^\u0013R\u0018\u0001m>\u0017/\u001e\f}O\u0015 \u001fG\u0011\u0000T,\u0010\u0010`\u0002[-[|/CW\"\f\r-LVi`";
        objectArray[84] = "lKrW'U`\u0001<FK@g\u000fVS-Cg\taDKCr\u00035_%\u0014q\u0018w>";
        objectArray[85] = "wtq(!ku4aY\u0212\u0004q6d'1yrv9!";
        objectArray[86] = "w\u0015,c+euU<\u0012\u0444\nu\u0007>qj2}\tdh";
        objectArray[87] = "\u0001yI}#*Z Ez\u00194\\e\u0014~u\u0006\b!N'\"QZ\"\u001fzv1Vw\u000e)\u0019";
        objectArray[88] = "|p\\g|2$/\\b0\\ $Rk*0\u0012p\u0016;|\\|u\u001ei$c+3\u0014j=\\(r\u0014p1-+7CoM";
        objectArray[89] = "\rzM#T\u001f\u00010\u000328\n\u0006>v#D\u001f\n2h6Q\u000e\bBT3QYV:IzUXk";
        objectArray[90] = "De\u0005_=^^e\rACQQ$\"I'CQXB]=NP)@R<\u0005<";
        objectArray[91] = "2\u000bup&\u000f/\u001e|5\u001d\u0011>\u000byaZ\u0001W^b} \u00025\u0003ispo2\u000bup&\u000f/\u001e|5\u001d";
        objectArray[92] = "7+EQ555kU \u04e2Ze4I\u001a/&g7W\u001a";
        objectArray[93] = "{qF7\u0012Sy1VF\u009f<%1\n|\u001b\f*vJ ";
        objectArray[94] = "ap)s[\u0019p`*?cS\u001fdmt\u0018Bvdh%\u0006\u007fe$l4^\u0016e!=*c";
        objectArray[95] = "\u0018_\u0003\u001f(~KYU\u0007.\u0018D\u000bN\u0002ptv_\nR.\u0018O\u001a\b\u000bgtM\u001a\u000b^\u0017v]\\[\u0012{t]_\u000ebyd\u001b\u000fB\u000e{d\u0018Z2\fk\"H\u0016^\u000ek!\u001df\\\u001e-qQ\n^\u001e.$!\bNX~hM\nN[+\u0018\u0018_@\u000e&v@\u0000@\u000bj\u0018";
        objectArray[96] = "qP#~_Rs\u00103\u000f\u03d5=/\u0010o5V\r W/i";
        objectArray[97] = "E\u00055yk;\u001dZ5|'U\u0019Q;u=9+\u0005~,bUMZ6(77\u0010Q8xZ";
        objectArray[98] = "_L\u0004&^o]\f\u0014W\u0553\u0000\u001f[\u000f2Aq\u001e\u0007\u0018k";
        objectArray[99] = "\u0013,|;\b\u0002\u0015n`y7\f\u0010prxi\u000b\u0010jv\u0004\u000e\u000b\u0014t!<\u0006\u0005Nm\u001b";
        objectArray[100] = ";U>I[\b!U6W%\u0007.\u0014\u0004[Th,\b-U\u001bV?\u0018zR%";
        objectArray[101] = "n0V=Wb: N;fmh3wl\u001c~d&KY\u0007if4/<\u000fbfu\u00174\u00018\u007fO";
        objectArray[102] = "*#.T\u0000\u0012} 5\u0016a\u0007+'\u0012\u0000\u0019\u0000&\u00073\u0016\u001d|w=/P\f\u001e*6!\u0000a\u0011}a%\u0011\u0010\u001286:m";
        objectArray[103] = "%\u0014p%xbfSca\u0011tq\u0016Qrjgf\rlGk|s\u0010pdj\u001b%\u0003}|+#-\r'e\u0011";
        objectArray[104] = "^6xM\u0019p\u0005otJ#n\u0003*%NO\\Wn\u007f\u0017\u001b\u000b\u0005m.JLk\t8?\u0019#";
        objectArray[105] = "t[\u001bd=\u0012(G\u001f6QG/OE7\u0006\u0010q\u0018\u001d[;N/^@fnY'P";
        objectArray[106] = "\u0004I\u0005C\u0017p\u0007\tXE|bT\f.\\\u0007u]\u0019\u0013c\u0015iD\u001dbGF6BM\u000bGCg\\p";
        objectArray[107] = "gRaXn\u007f{[o\\Ub{\u000f|V)d}bfPob`\u0002cY/`\u0007";
        objectArray[108] = "cnI=\u007f\u001da.YL\u0257r9mT>m\u0019'zX0";
        objectArray[109] = "9( \u0005x\u000be\"\"\u000e\u0001`Z\u0005\u0010=J;9( \u0005x\u000be\"\"\u000e";
        objectArray[110] = "bG\u0016Q'McE\u001fVFXnG\u0010T*j:\u0000A\u0002\u007f=3[MW|Fh\u0002APF";
        objectArray[111] = "t_(c\u0006\u000bsB.!:\\{^,\u001a\u0004Gh^<k\u0006Hi\u0015P";
        objectArray[112] = "&pH\u0013\u0005dzzJ\u0018|\u0015_Cc7 T&pH\u0013\u0005dzzJ\u0018";
        objectArray[113] = "\u000egQ\u000f\u0019a\u0001 \u0011Sk*\u0006 1T\u00100\u0001=\u000bT\u0017 k#\u0001W\u0019n\u000b0\u0000MWQ\u000egQ\u000f\u0019a\u0001 \u0011Sk";
        objectArray[114] = "_#\u0000> \u0010\f%V&&v\u0003wM#x\u001a1#\ts%v_#C/.\u0018\u0007|C*bv_#C/.\u0018\u0007|C*bv_\"\f&c\u0006\u0005uJ-zv_#C/.\u0018\u0007|C*bv";
        objectArray[115] = "(\u0005|(`]\u007f\u0003;6^[t\u0005\u0000;/4'\u0004=&2E%\u000b<m^";
        objectArray[116] = "2\u0011;op\t5K~u\u000bH \u001b#rw_7//uwS+\u001b9\t{R Nxo;Y/\u000fBd0\b6\b3gu_)t";
        objectArray[117] = "R\u0000YC\u0011vP@I2\u02f1\u0019Y\u001b\u0016VPb\u0002B\u001aQjrR\u0010H]\n~\u0007\u0001\u001b2\u0001\"\u0002\u0018DR\rw\u0013K+\\\u0016#\u0000\u000bG^\u0016 U{\u001aT\u001b$\u0004\u0019G_\u0015tiJMCWt\u000b\u0017FM\u0007\u0019X\u001dZ\u000f\u0007{\u0005\u0016T_j&\r\u0017RKZz\u0007\u0015Y2\u0006a\u0019BJ\\Qb\u0002\u0000+_Q#\u0012\u0007Z\\\u0014t\r{";
        objectArray[118] = "\u001cOJLiv\u001bRL\u000eU'\u0017EtX%;~\u000fTDh*\u001cR_J8G";
        objectArray[119] = ";\u0012b}u*g\u0018`v\f[Bv1``c}Fmjbh";
        objectArray[120] = "-\u0007ZEzn\"\fYN\u0002n1\u001bSAoU2~FN>-1\u0000_^sy\\ORN?y>\u0012Y@o\u0014";
        objectArray[121] = "'\u0013\u0013D**p\u0010\b\u0006K(1\u0002\u001c7,4K[\u0003@/~0\u0000ZL(Dz\r\u0012@&&'\u0006\u001c\u0010Ku-\u001a^\u0010)(&\u0014\u000e} \u007f \b\f\u001d,*1[c\u0010p~0\u0017\u0012\u00135)/k";
        objectArray[122] = "KSw@\u001d0\u001cPl\u0002|2]Bx\"\u001c7_F\u0007@E,K\u001ai\u0018\u001a,NV\u0007\u0017\u0000dN[k\u0015\u0000g\u001b+i\u0005F7WGk\u0005Eb'E{C\u0015.KG{@@^\u0016MvD\u0011<KFx\u0014|oAZ:\u0014\u001e2JTjy\u0017eLHh\u0019\u001b0]\u001b\u0007\u0014Gd\\Wv\u0017\u00023C+";
        objectArray[123] = "\u0005\u0003|kH`\u001dZpy6q\fD\u000eb\ru\u0002WnnXdQ80tHn\rI2{I%a";
        objectArray[124] = "\u0012b\\g\u001eHBbA6r\u0016@gDk\u001e$\u001d \u001e4rCM&@6\t\u0018\u0014*G\fKHSvY7I\f\u0016qI\f";
        objectArray[125] = "\n>h/\u00198\b~x^\u000bW\r&ea\u001b/\u000e,kgbkR:%'\u001ahX4#^";
        objectArray[126] = "j\t9\u0013iY}\f;\u001cPb[/\u001c2\n8j\t9\u0013iY}\f;\u001c";
        objectArray[127] = "N~\u00160r?H<\nrM!@!\fb\n1)|\u0018o.e\u0011t\u001657_N~\u00160r?H<\nrM";
        objectArray[128] = "yk^Y\u001fU-iT\u0000R)\u0266P\u0003_IW+-\u0000\u001f\u0014Q";
        objectArray[129] = "ckgcg[ahyc\u0006Jlsc(]Jv\u000fh h]rug+kV\n";
        objectArray[130] = "%F\u001c7(\u001drE\u0007uI\u0019$Q\rhI\u00140WP31\tySQ\u000e$HsE\u0010\u007f'\r$Zl";
        objectArray[131] = "u\u0012\u0010$,c!\u0010\u001a}a\u001f\u01b1)I } }U\u001d\"wy0";
        objectArray[132] = "\"iql\u000e\u000e )a\u001d\u03eaa|)='\u0007Qsn}{";
        objectArray[133] = "7\r\u001c6V1k\u0011\u0018d:dl\u0019Bem32J\u0017\tC5<K[h\u0003h4\u0019";
        objectArray[134] = "_\u0011`+b\u0002]\u0012~+\u0003\u0015Q\u0013bxb\u0018M6s`\u0003@K\u000bn}rBD\n%\u00112\u0018GHsso\u0013I\u0018\u001e";
        objectArray[135] = "A\u0013\u0005\u0016\u001aO\u0003\u0005\u0012V\u007f\u053e8\u000eX\u0012\u0004LQ\u000e]C\u001aq";
        objectArray[136] = "(\u001e?\t\u0017\u0005:\u0011?\u0000~\u0005?\u000bi\u0002\u0006\u0003=\u001ex\u00155\u0003=\u0010~x\u0015_2\u0014k\u0018\u0019\n#G\u0004\u0013E\u000f:\u0018d\u001f\u0010\u001eiwj\u0004D\r)\u001bh\u0004GXY\u001c?\u0013\u001d\u000b9\u0010j\u0002Nd";
        objectArray[137] = "2C \u0014\u001a>!Sw\u0013$m$^#\u0013_\u0000c^4\u0007HqaQ5L$1;Rw\u001aFl0\\'w";
        objectArray[138] = "4:\u001e%5\u0002d:\u0003tY\\f?\u0006)5n1y]rf9;#[*cB`zW-Y\bm2[#;Uf<\u000bN";
        objectArray[139] = "bG=g(\u0011a\u0003`x1!\u001d=[R\u0000e[C<+9@k@xv&Y";
        objectArray[140] = "a\u00194F[\u0000c]qAK;=O6KAW\u000f\u0018t\u0011\u001f\u000bX\u001bwQYB&\u001b(L\u0018\u0000X\u0012*\u0016B\u0001#Is\u001aE;a\u001b8G\u0017U9D8B[;";
        objectArray[141] = "*m|;PTy.bl\nlr(Qb\u000e\u0003w>a\u0005P\nbn`g\r\u0001l>\r";
        objectArray[142] = "2\fR\u001e\u0000\u001c0LBo\u04b8slL\u001eU\tCc\u000b^\t";
        objectArray[143] = "c:Rxv\u007fq5Rq\u001fbh:\u000frgwh>\u000fbn\u001ei.\u00036sax#\u00127\u001fu)8\nf\u007fy|)Y\tdcxl\u0005vunimi";
        objectArray[144] = "k*;\u0002\b+j(2\u0005i>g*=\u0007\u0005\f3mlPY[am6\u0003\u0006;m8'Pi";
        objectArray[145] = "W&p\u000f\u000eB\u000b,r\u0004w55\u001e\u001cI\u0013\u001e\u0011;,\u0015\u0019\u001c\u001a";
        objectArray[146] = "i\u001b\u00114Tw>\u0018\nv5bh\u001f%lStZ\u0002\rqU\u0019<\n\u0001n\u000f!4\u0004[w5t>Y\u001aqDw{\u000e\u0005\r";
        objectArray[147] = "r0b5fu-pcw\u001e`\"N=w$:%uak h";
        Object[] objectArray2 = objectArray;
        objectArray[148] = " \r\rW[2{T\u0001Pa,}\u0011PT\r\u001e)U\n\r]I{V[P\u000e)w\u0003J\u0003a";
    }

    private static Class calcClass_385(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockPosUtil3.calcInt_476(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockPosUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1155(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1156(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1157(long l, long l2) {
        int n = BlockPosUtil3.calcInt_476(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockPosUtil3.calcClass_385(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockPosUtil3.calcClass_385(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockPosUtil3.calcField_1155(clazz3, string2, clazz2)) != null) {
                    BlockPosUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockPosUtil3.calcField_1156(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockPosUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockPosUtil3.calcClass_385(696495003538611L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1155(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1156(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1157(long l, long l2) {
        int n = BlockPosUtil3.calcInt_476(l, l2);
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
                clazz3 = BlockPosUtil3.calcClass_385(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockPosUtil3.calcClass_385(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockPosUtil3.calcMethod_1155(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockPosUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockPosUtil3.calcClass_385(696495003538611L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockPosUtil3.calcMethod_1156(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockPosUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockPosUtil3.calcClass_385(696495003538611L, 0L);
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

    private static MethodHandle calcMethodHandle_385(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'n' || c == 'O' || c == 'w' || c == '\u00a3') {
                field = BlockPosUtil3.calcField_1157(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'w' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockPosUtil3.calcMethod_1157(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_490(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockPosUtil3.calcMethodHandle_385(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_536(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockPosUtil3.class, "calcObject_489", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockPosUtil3.class, "calcInt_475", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BlockPosUtil3.class, "calcObject_490", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

