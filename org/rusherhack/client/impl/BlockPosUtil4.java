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
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class BlockPosUtil4
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting_2;
    private final Map<BlockPos, Block> map;
    private final ColorSetting colorSetting;
    private final NumberSetting<Integer> numberSetting_1;
    private BlockPos BlockPos;
    private Block Block;
    private final BooleanSetting booleanSetting_3;
    private final Timer timer;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map_1;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventRender3D(EventRender3D var1_1) {
        block21: {
            block22: {
                block20: {
                    block19: {
                        var2_2 = BlockPosUtil4.longValue ^ 127082683366902L;
                        var4_3 = AutoEat.getInt_74();
                        var5_4 = this;
                        v0 = (Boolean)var5_4.booleanSetting_3.getValue();
                        if (var4_3 == 0) break block19;
                        if (!v0) break block20;
                        v1 = var5_4.map;
                        if (var4_3 == 0) break block21;
                        v0 = v1.isEmpty();
                    }
                    if (!v0) break block22;
                }
                return;
            }
            v2 = var1_1;
            v2.getMatrixStack().method_22903();
            v2.getRenderer().begin(var1_1.getMatrixStack());
            v2.getRenderer().setLineWidth(2.0f);
            v1 = var5_4.map;
        }
        var7_5 = v1.entrySet().iterator();
        block0: while (true) {
            block18: {
                v3 = var7_5;
                block1: while (true) {
                    v4 = v3.hasNext();
                    while (v4) {
                        var6_6 = var7_5.next();
                        this = var6_6.getKey();
                        var6_6 = var6_6.getValue();
                        if (var4_3 != 0) {
                            cfr_temp_0 = Vec3Util.calcFloat_5((Vec3i)this) - ((Float)var5_4.numberSetting.getValue()).floatValue() * 2.0f;
                            v5 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                            if (var4_3 != 0) {
                                if (v5 > 0) {
                                    v3 = var7_5;
                                    continue block1;
                                }
                                var12_11 = Globals.Minecraft;
                                var16_13 = this;
                                var15_12 = var12_11.level;
                                v5 = (float)((LevelReader)var15_12).method_22347((BlockPos)var16_13);
                            }
                            v6 = var8_7 = v5;
                            if (var4_3 != 0) {
                                if (v6 != false) {
                                    if (!((Boolean)var5_4.booleanSetting.getValue()).booleanValue()) continue block0;
                                    v4 = var6_6 instanceof CropBlock;
                                    if (var4_3 == 0) continue;
                                    if (var4_3 != 0) {
                                        if (!v4) {
                                            v3 = var7_5;
                                            continue block1;
                                        } else {
                                            ** GOTO lbl-1000
                                        }
                                    }
                                } else lbl-1000:
                                // 3 sources

                                {
                                    v6 = var8_7;
                                }
                            }
                            if (v6 != false) {
                                v7 = Shapes.method_1077();
                            } else {
                                var19_14 = Globals.Minecraft;
                                var23_16 = this;
                                var22_15 = var19_14.level;
                                var26_17 = Globals.Minecraft;
                                var11_10 = this;
                                var10_9 = var26_17.level;
                                var9_8 = ((Level)var22_15).method_8320((BlockPos)var23_16);
                                v7 = ((BlockBehaviour.class_4971)var9_8).method_26218((BlockGetter)var10_9, (BlockPos)var11_10);
                            }
                            var6_6 = v7;
                            4086226504359586378L ^ var2_2;
                            var8_7 = ColorUtils.transparency(var8_7 != false ? Color.GREEN : Color.RED, 50).getRGB();
                            v3 = var7_5;
                            v8 = 2 ^ 3;
                            var1_1.getRenderer().drawShape((VoxelShape)var6_6, this.method_10263(), this.method_10264(), this.method_10260(), v8, v8, (int)var8_7);
                            continue block1;
                        }
                        break block18;
                    }
                    break;
                }
                v9 = var1_1;
                v9.getRenderer().end();
                v9.getMatrixStack().method_22909();
            }
            return;
        }
    }

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        long l = longValue ^ 0x1C67E56135EBL;
        BlockPosUtil4 blockPosUtil4 = object2;
        Object object2 = object;
        object = blockPosUtil4;
        ((BlockPosUtil4)object).BlockPos = null;
        ((BlockPosUtil4)object).Block = null;
        ((BlockPosUtil4)object).map.clear();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doVoid_439() {
        var1_1 = BlockPosUtil4.longValue ^ 28958176283086L;
        var3_2 = AutoEat.getInt_74();
        var4_3 = this;
        v0 = 3 >> 1;
        7776443263871636642L ^ var1_1;
        if (InventoryUtils.findItem((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$bonemealCrops$2(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)Z)(), v0, v0) < 36) {
            return;
        }
        this = WorldUtils.getSphere((Vec3i)PlayerUtils.getEyeBlockPos(), ((Float)var4_3.numberSetting.getValue()).floatValue(), (Predicate<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$bonemealCrops$3(net.minecraft.core.BlockPos ), (Lnet/minecraft/BlockPos;)Z)((BlockPosUtil4)var4_3)).iterator();
        block0: while (true) {
            v1 = this;
            while (v1.hasNext()) {
                v2 /* !! */  = this.next();
                do {
                    var5_4 = (BlockPos)v2 /* !! */ ;
                    var15_12 = Globals.Minecraft;
                    var19_14 = var5_4;
                    var18_13 = var15_12.level;
                    var8_7 = var6_5 = ((Level)var18_13).method_8320(var19_14);
                    var7_6 = ((BlockBehaviour.class_4971)var8_7).method_26204();
                    v3 = var7_6 instanceof BonemealableBlock;
                    if (var3_2 != 0) {
                        if (!v3) continue block0;
                        var22_15 = Globals.Minecraft;
                        var14_11 = var6_5;
                        var13_10 = var5_4;
                        var12_9 = var22_15.level;
                        var11_8 = (BonemealableBlock)var7_6;
                        v3 = var11_8.method_9651((LevelReader)var12_9, var13_10, var14_11);
                    }
                    if (!v3) ** break;
                    continue block0;
                    v2 /* !! */  = this;
                } while (var3_2 == 0);
            }
            break;
        }
    }

    private static /* synthetic */ boolean lambda$plantCrops$1(CropBlock class_23022, ItemStack class_17992) {
        long l = longValue ^ 0x446EF516D471L;
        CropBlock class_23023 = class_23022;
        class_23022 = class_17992;
        class_17992 = class_23023;
        boolean bl = 5 >> 3;
        Object var7_4 = null;
        Object var6_5 = null;
        Object var5_6 = null;
        ItemStack class_17993 = class_17992;
        ItemStack class_17994 = ((CropBlock)class_17993).method_9574((LevelReader)var5_6, (BlockPos)var6_5, (BlockState)var7_4, bl);
        CropBlock class_23024 = class_23022;
        return ItemStack.method_7984((ItemStack)((ItemStack)class_23024), (ItemStack)class_17994);
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        block12: {
            block11: {
                var2_2 = BlockPosUtil4.longValue ^ 40595199058568L;
                var4_3 = AutoEat.getInt_74();
                v0 = this;
                this = var1_1;
                v1 = var1_1 = v0;
                v2 = v1.timer.ticksPassed((Integer)v1.numberSetting_1.getValue());
                if (var4_3 != 0) {
                    if (!v2) {
                        v3 = var1_1;
                        if (var4_3 != 0) {
                            if (v3.BlockPos != null) {
                                return;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        v3 = var1_1;
                    }
                    v2 = super.isEnabled_838();
                }
                if (var4_3 == 0) break block11;
                if (v2) {
                    return;
                }
                v4 = var1_1;
                if (var4_3 == 0) break block12;
                v2 = super.isEnabled_837();
            }
            if (v2) {
                return;
            }
            v4 = var1_1;
        }
        super.doVoid_439();
    }

    private static /* synthetic */ boolean lambda$bonemealCrops$2(ItemStack class_17992) {
        long l = longValue ^ 0x7CDEC360CA82L;
        Item class_17922 = net.minecraft.world.item.Items.BONE_MEAL;
        ItemStack class_17993 = class_17992;
        return class_17993.method_31574(class_17922);
    }

    public BlockPosUtil4() {
        long l = longValue ^ 0x62F1EF1CAA6FL;
        BlockPosUtil4 blockPosUtil4 = this;
        long cfr_ignored_0 = 0x75BEF14EF60825BFL ^ l;
        long cfr_ignored_1 = 0x220C39592901BD96L ^ l;
        super("AutoFarm", "Farms animals and crops around you", ModuleCategory.PLAYER);
        BlockPosUtil4 blockPosUtil42 = this;
        long cfr_ignored_2 = 0x6C584CA3EE7EA394L ^ l;
        blockPosUtil4.booleanSetting = new BooleanSetting("Replant", (4 ^ 5) != 0);
        BlockPosUtil4 blockPosUtil43 = this;
        long cfr_ignored_3 = 0x25DB8C359A78C090L ^ l;
        blockPosUtil42.booleanSetting_3 = new BooleanSetting("Render", 3 >> 1);
        BlockPosUtil4 blockPosUtil44 = this;
        long cfr_ignored_4 = 0x3CA7C7DDA1A83172L ^ l;
        long cfr_ignored_5 = 0x6EADE4D1C7628F5BL ^ l;
        blockPosUtil4.colorSetting = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, 50)).setThemeSync((3 & 5) != 0);
        BlockPosUtil4 blockPosUtil45 = this;
        long cfr_ignored_6 = 0x3463CC2FEECAA9A1L ^ l;
        long cfr_ignored_7 = 0x6DB69670F6C59791L ^ l;
        blockPosUtil4.numberSetting_1 = new NumberSetting<Integer>("Delay", 3 ^ 3, 2 & 5, 20);
        BlockPosUtil4 blockPosUtil46 = this;
        long cfr_ignored_8 = 0x5B2FBE5D0CF729A5L ^ l;
        blockPosUtil4.booleanSetting_2 = new BooleanSetting("SilentSwap", 5 >> 2);
        BlockPosUtil4 blockPosUtil47 = this;
        long cfr_ignored_9 = 0x4639A9FBC760D514L ^ l;
        blockPosUtil4.numberSetting = new NumberSetting<Float>("Range", Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        BlockPosUtil4 blockPosUtil48 = this;
        long cfr_ignored_10 = 0x60ECA581B754BF8FL ^ l;
        blockPosUtil4.booleanSetting_1 = new BooleanSetting("Rotate", (3 & 5) != 0);
        BlockPosUtil4 blockPosUtil49 = this;
        blockPosUtil4.timer = new Timer();
        BlockPosUtil4 blockPosUtil410 = this;
        blockPosUtil4.map = new HashMap<BlockPos, Block>();
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 ^ 3] = this.colorSetting;
        blockPosUtil4.booleanSetting_3.addSubSettings(settingArray);
        long cfr_ignored_11 = 0x74F17DE947D2D258L ^ l;
        Setting[] settingArray2 = new Setting[6];
        settingArray2[3 >> 2] = this.booleanSetting;
        settingArray2[2 ^ 3] = this.booleanSetting_3;
        settingArray2[2] = this.numberSetting_1;
        settingArray2[3] = this.booleanSetting_2;
        settingArray2[4] = this.numberSetting;
        settingArray2[5] = this.booleanSetting_1;
        this.registerSettings(settingArray2);
    }

    private int calcInt_479(int n, boolean n2) {
        int n3;
        block9: {
            int n4;
            int n5;
            int n6;
            block10: {
                int n7;
                block7: {
                    block8: {
                        long l = longValue ^ 0x15CFCA9F2851L;
                        BlockPosUtil4 blockPosUtil4 = this;
                        n6 = -1;
                        int n8 = AutoEat.getInt_73();
                        int n9 = InventoryMenu.method_36211((int)n);
                        if (n8 == 0) {
                            if (n9 != 0) {
                                long cfr_ignored_0 = 0x51698AEF4068ED17L ^ l;
                                InventoryUtils.setHotbarSlot(n % 9);
                                return n6;
                            }
                            n9 = n;
                        }
                        n5 = n9;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        int n10 = ((Player)class_7462).method_45015();
                        if (n8 == 0) {
                            if (n10 != 0) {
                                n5 -= 9;
                                Minecraft MonsterRoomFeature = Globals.Minecraft;
                                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                n5 += ContainerUtils.getMenuSize(((Player)ChatTypeDecoration).containerMenu);
                            }
                            Item class_17922 = net.minecraft.world.item.Items.AIR;
                            n10 = InventoryUtils.findItemHotbar(class_17922);
                        }
                        n7 = n4 = n10;
                        if (n8 != 0) break block7;
                        if (n7 == -1) break block8;
                        n3 = n2;
                        if (n8 != 0) break block9;
                        if (n3 == 0) break block10;
                    }
                    n4 = InventoryUtils.getSelectedHotbarSlot();
                    n7 = n;
                }
                n6 = n7;
            }
            InventoryUtils.swapSlots(n5, n4);
            InventoryUtils.setHotbarSlot(n4);
            n3 = n6;
        }
        return n3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ boolean lambda$breakCrops$0(BlockPos object) {
        long l = longValue ^ 0x15F932197765L;
        int n = AutoEat.getInt_74();
        BlockPosUtil4 blockPosUtil4 = blockPosUtil42;
        BlockPosUtil4 blockPosUtil42 = object;
        BlockPosUtil4 blockPosUtil43 = blockPosUtil4;
        Minecraft class_3102 = Globals.Minecraft;
        BlockPosUtil4 blockPosUtil44 = blockPosUtil42;
        ClientLevel NarrationElementOutput = class_3102.level;
        int n2 = ((LevelReader)NarrationElementOutput).method_22347((BlockPos)blockPosUtil44);
        if (n == 0) return n2 != 0;
        if (n2 != 0) return 0 != 0;
        float f = BlockHitResultUtil.calcFloat_22((BlockPos)blockPosUtil42) - ((Float)blockPosUtil43.numberSetting.getValue()).floatValue();
        n2 = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
        if (n == 0) return n2 != 0;
        if (n2 > 0) return 0 != 0;
        return 5 >> 2;
    }

    /*
     * Exception decompiling
     */
    private boolean isEnabled_837() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[UNCONDITIONALDOLOOP]], but top level block is 1[WHILELOOP]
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

    @Override
    public void onEnable() {
        long l = longValue ^ 0x7EE79B7F3ECCL;
        this.BlockPos = null;
        this.Block = null;
        this.map.clear();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ boolean lambda$bonemealCrops$3(BlockPos object) {
        long l = longValue ^ 0x3E06BE9F9105L;
        int n = AutoEat.getInt_74();
        BlockPosUtil4 blockPosUtil4 = blockPosUtil42;
        BlockPosUtil4 blockPosUtil42 = object;
        BlockPosUtil4 blockPosUtil43 = blockPosUtil4;
        Minecraft class_3102 = Globals.Minecraft;
        BlockPosUtil4 blockPosUtil44 = blockPosUtil42;
        ClientLevel NarrationElementOutput = class_3102.level;
        int n2 = ((LevelReader)NarrationElementOutput).method_22347((BlockPos)blockPosUtil44);
        if (n == 0) return n2 != 0;
        if (n2 != 0) return 0 != 0;
        float f = BlockHitResultUtil.calcFloat_22((BlockPos)blockPosUtil42) - ((Float)blockPosUtil43.numberSetting.getValue()).floatValue();
        n2 = f == 0.0f ? 0 : (f < 0.0f ? -1 : 1);
        if (n == 0) return n2 != 0;
        if (n2 > 0) return 0 != 0;
        return (4 ^ 5) != 0;
    }

    /*
     * Exception decompiling
     */
    private boolean isEnabled_838() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[UNCONDITIONALDOLOOP]], but top level block is 1[WHILELOOP]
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
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        BlockPosUtil4.longValue = VectorUtil.calcUtil3_2(-8101578221215608209L, -5569178578897406817L, MethodHandles.lookup().lookupClass()).calcLong_10(35000853753740L);
                        BlockPosUtil4.listOfObject = new Object[182];
                        BlockPosUtil4.listOfString_2 = new String[182];
                        BlockPosUtil4.doVoid_440();
                        BlockPosUtil4.map_1 = new HashMap<K, V>(13);
                        var11 = BlockPosUtil4.longValue ^ 16871547223008L;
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
                        var20_3 = new String[9];
                        var18_4 = 0;
                        var17_5 = "\u009f\u00adL\u00da\u00a1&\u00fb\u0005\u00b1\u00ac\u00dax1\u00ed\u00b5C@\n\u00f7\u00d7\u00d6\u001e-\u0083\u00dd\u00c9h\u00b1\u001a\u00e7\u00d1\u00d4\u0091sdo\u0081lG_\u00caH\u008d\u0018t\u00f7\u00b6MM}\u00a8\u00a8_\u008b[\u00bc\u0095X\u00fc\u00a8uV\u001dR\u0081q\u0098S\\j\u00d91\u00e6\u00f0\u009b\u0011\u009c\u0013\u00ec\u00ad\u00f4 hP\u00b0|\u008e\u0082A \u001c\u00c2 \u00c5A\u008d@\u00adw\n\u001dL\u00e7\u00b9t\u00e2\u00c9\u00e1\u00f4\u0006Q\u00a6\u00da\u0010\u0010*~\u00eagI\u00bb\u0011|\u00b3\u00d2\u00aa\u00ce\u00dd~\u0016\u00e7\u0018\u00f2\u0007D\u00b4\u00d2\b\\}m'\u00d9!\u00d7\r\u0011\u00eehr\u00132\u0099\u0002?j\u0010\u00a2\u00a78Mfn\u0098d\u0018yK$\u0016M\u00df\u00fb\u0010=\u00caQ.\u00df\u001c2\u00f9\u008a\t+5W\u0099\u009dD";
                        var19_6 = "\u009f\u00adL\u00da\u00a1&\u00fb\u0005\u00b1\u00ac\u00dax1\u00ed\u00b5C@\n\u00f7\u00d7\u00d6\u001e-\u0083\u00dd\u00c9h\u00b1\u001a\u00e7\u00d1\u00d4\u0091sdo\u0081lG_\u00caH\u008d\u0018t\u00f7\u00b6MM}\u00a8\u00a8_\u008b[\u00bc\u0095X\u00fc\u00a8uV\u001dR\u0081q\u0098S\\j\u00d91\u00e6\u00f0\u009b\u0011\u009c\u0013\u00ec\u00ad\u00f4 hP\u00b0|\u008e\u0082A \u001c\u00c2 \u00c5A\u008d@\u00adw\n\u001dL\u00e7\u00b9t\u00e2\u00c9\u00e1\u00f4\u0006Q\u00a6\u00da\u0010\u0010*~\u00eagI\u00bb\u0011|\u00b3\u00d2\u00aa\u00ce\u00dd~\u0016\u00e7\u0018\u00f2\u0007D\u00b4\u00d2\b\\}m'\u00d9!\u00d7\r\u0011\u00eehr\u00132\u0099\u0002?j\u0010\u00a2\u00a78Mfn\u0098d\u0018yK$\u0016M\u00df\u00fb\u0010=\u00caQ.\u00df\u001c2\u00f9\u008a\t+5W\u0099\u009dD".length();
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
                            var20_3[var18_4++] = BlockPosUtil4.calcString_306(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "g\u00d8\u00ecr\u00f8\u000e\u00d8\u0007wC\u008c\u00f4i\u0016\u00cf{\u0010\u00fb\u0005\u0097\u0011\u0088S\u0098\u0000\u00f1\u00f5\u00b3\u00d0N\u009f\u0085\u00a6";
                            var19_6 = "g\u00d8\u00ecr\u00f8\u000e\u00d8\u0007wC\u008c\u00f4i\u0016\u00cf{\u0010\u00fb\u0005\u0097\u0011\u0088S\u0098\u0000\u00f1\u00f5\u00b3\u00d0N\u009f\u0085\u00a6".length();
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
                            var20_3[var18_4++] = BlockPosUtil4.calcString_306(var21_9).intern();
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
                BlockPosUtil4.listOfString = var20_3;
                BlockPosUtil4.listOfString_1 = new String[9];
                BlockPosUtil4.map_2 = new HashMap<K, V>(13);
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
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = " \u008b_3S\u008d)\u0087\u00ad\u00c1FE\u00b3'\u0000w\u00c6\u0085\u00b8\u0012\f\u00c6\u00e3aA\u00b1\u0007\u000f\u0095\u00c2\u001e\u0087m\u00c5\u00eb%\u00024o\u0080";
                var5_15 = " \u008b_3S\u008d)\u0087\u00ad\u00c1FE\u00b3'\u0000w\u00c6\u0085\u00b8\u0012\f\u00c6\u00e3aA\u00b1\u0007\u000f\u0095\u00c2\u001e\u0087m\u00c5\u00eb%\u00024o\u0080".length();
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
                    var4_14 = ":\u00f81\u00bf\u000b\u001cn\u00ff\u00cd\u00ef\u00a0\u0081\u00aa\u00b8\u00b9\u00a7";
                    var5_15 = ":\u00f81\u00bf\u000b\u001cn\u00ff\u00cd\u00ef\u00a0\u0081\u00aa\u00b8\u00b9\u00a7".length();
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
        BlockPosUtil4.listOfLong = var6_12;
        BlockPosUtil4.listOfInteger = new Integer[7];
        BlockPosUtil4.listOfString[3] = "\u00f1\u00c9\u00dbL\u008f/\u00a37";
        BlockPosUtil4.listOfString[7] = "\u00f5\u00c7\u00c7\u00cebRw\u00fb";
        BlockPosUtil4.listOfString[8] = "ddPm\u00e5J\u00e8\u00b0";
        BlockPosUtil4.listOfString_2[3] = "java/lang/Float";
        BlockPosUtil4.listOfString_2[16] = "java/lang/Integer";
        BlockPosUtil4.listOfString_2[20] = "java/lang/Boolean";
        BlockPosUtil4.listOfString_2[26] = "java/lang/Void";
        BlockPosUtil4.listOfString_2[44] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_206(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_306(byte[] byArray) {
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

    private static String calcString_307(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1C44;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l2, objectArray);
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
            BlockPosUtil4.listOfString_1[n2] = BlockPosUtil4.calcString_306(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_494(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockPosUtil4.calcString_307(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_540(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_480(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2003;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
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
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            BlockPosUtil4.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_481(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockPosUtil4.calcInt_480(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_541(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_482(long l, long l2) {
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
            case 0 -> 51;
            case 1 -> 47;
            case 2 -> 34;
            case 3 -> 7;
            case 4 -> 29;
            case 5 -> 55;
            case 6 -> 28;
            case 7 -> 38;
            case 8 -> 18;
            case 9 -> 61;
            case 10 -> 26;
            case 11 -> 25;
            case 12 -> 49;
            case 13 -> 56;
            case 14 -> 13;
            case 15 -> 36;
            case 16 -> 5;
            case 17 -> 57;
            case 18 -> 60;
            case 19 -> 40;
            case 20 -> 53;
            case 21 -> 44;
            case 22 -> 23;
            case 23 -> 48;
            case 24 -> 50;
            case 25 -> 0;
            case 26 -> 37;
            case 27 -> 42;
            case 28 -> 1;
            case 29 -> 33;
            case 30 -> 58;
            case 31 -> 4;
            case 32 -> 39;
            case 33 -> 6;
            case 34 -> 45;
            case 35 -> 21;
            case 36 -> 19;
            case 37 -> 9;
            case 38 -> 54;
            case 39 -> 27;
            case 40 -> 24;
            case 41 -> 15;
            case 42 -> 52;
            case 43 -> 3;
            case 44 -> 12;
            case 45 -> 35;
            case 46 -> 8;
            case 47 -> 17;
            case 48 -> 16;
            case 49 -> 2;
            case 50 -> 10;
            case 51 -> 46;
            case 52 -> 63;
            case 53 -> 14;
            case 54 -> 30;
            case 55 -> 59;
            case 56 -> 62;
            case 57 -> 31;
            case 58 -> 41;
            case 59 -> 22;
            case 60 -> 43;
            case 61 -> 11;
            case 62 -> 32;
            default -> 20;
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
        BlockPosUtil4.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_440() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "$,P;1>$,Gg=1>gGy=$9\u0016\u0016&ig";
        objectArray[1] = "\u0010\u001cGoCl\f\u0006E3Yx\u001c\u0005\u000e\"]p\u001a\u0000To\u0477";
        objectArray[2] = "2\u001dRgts2\u001dE;x|(VE%xi/'\u0014z*\"";
        objectArray[3] = Float.TYPE;
        BlockPosUtil4.listOfString_2[3] = "java/lang/Float";
        objectArray[4] = "^h@GQk^hW\u001b]dD#W\u0005]qCR\u0007P\n7";
        objectArray[5] = "]Z1\u0019\fc]Z&E\u0000lG\u0011&[\u0000y@`w\u0004X.PS$D\u0012U\u0001\u000bu";
        objectArray[6] = "\u0015i\u0005r_\u0002\u0015i\u0012.S\r\u000f\"\u00120S\u0018\bSFh\u0004";
        objectArray[7] = "5\u0007sp(o5\u0007d,$`/Ld2$u(=4ou";
        objectArray[8] = "t|!wm{hf#+woxeh:p|~ 5<kzr`!wLkoz/7x";
        objectArray[9] = "%<zU\\b.3k\u001a=l%8o@";
        objectArray[10] = "b\fj\u001f\u0017*b\f}C\u001b%xG}]\u001b0\u007f6,\u0007Bs";
        objectArray[11] = "6\u001a\u000eW2L6\u001a\u0019\u000b>C,Q\u0019\u0015>V+ HKk\u001d";
        objectArray[12] = "p\u0019 (,hl\u0003\"t6||\u0000ie2tz\u00053(7po\u0007i\u012f";
        objectArray[13] = "3c\u0005oS!/y\u00073I5?zL\"N&9?\u00175H8/?6(L1.";
        objectArray[14] = "v\u001dZbm\u001fh\u0015@-\n\u001ey\u000eMw,\u0018";
        objectArray[15] = "x\u001d4\u0014\u0014\u0013d\u00076H\u000e\u0007t\u0004}Y\n\u000fr\u0001'\u0014\u000f\u000bg\u0003}\u0222";
        objectArray[16] = Integer.TYPE;
        BlockPosUtil4.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "\u001d56Cl`\u001d5!\u001f`o\u0007~!\u0001`z\u0000\u000ft^7";
        objectArray[18] = "/:Mg#I/:Z;/F5qZ%/S2\u0000\u000fzv";
        objectArray[19] = "\\\f\u007f|S[W\u0003n3?XY\u0001l|\u0013";
        objectArray[20] = Boolean.TYPE;
        BlockPosUtil4.listOfString_2[20] = "java/lang/Boolean";
        objectArray[21] = "\u0013 \u000bE5}\r(\u0011\nWa\n5";
        objectArray[22] = "0<!V:<,&#\n (<%h\u001b';:`5\u001d<=6 !V\u0006<2,#\n\u001b,+:/\u0016/";
        objectArray[23] = "Bf|'}c^|~{gwN\u007f5jc\u007fHzo'nfD:I||~HfShl}lDR";
        objectArray[24] = "\u00039/;\u0005t\u001f#-g\u001f`\u000f fv\u001bh\t%<;\u0016q\u0005e;l\u0004u\t&f\\%n\u0018*<|\u0018o!*&t\u0010d\u001e";
        objectArray[25] = "G%!mNoG%61B`]n6/BuZ\u001fdq\u0015>";
        objectArray[26] = Void.TYPE;
        BlockPosUtil4.listOfString_2[26] = "java/lang/Void";
        objectArray[27] = "rq9=y\trq.au\u0006h:.\u007fu\u0013oK\u007f''";
        objectArray[28] = "\u007f2q \u0001\u0003\u007f2f|\r\feyfb\r\u0019b\b4;]";
        objectArray[29] = "Y\u001f\u0011Js\fG\u0017\u000b\u0005\u0010\u0018C";
        objectArray[30] = ";D95\u0019\u000e'^;i\u0003\u001a7]px\u0007\u00121X*5\u0002\u0016$Zp\u018b";
        objectArray[31] = "\u0018a)-T^\u0004{+qNJ\u0014x``JB\u0012}:-G[\u001e=;wOG\u0004=\u001eoGR\u0012a\u001bwOG\u0004";
        objectArray[32] = "\u001a\u007f]&Uf\u001a\u007fJzYi\u00004JdY|\u0007E\u001b:\f9";
        objectArray[33] = "}\u001fz\u0002:-a\u0005x^ 9q\u00063O'*wCnI<,{\u0003z\u0002\n7}\u0001xM&\u000bw\u0019iE&?";
        objectArray[34] = "\tVlJ\u000f3\u0002Y}\u0005g3\fVn";
        objectArray[35] = "B(\u0007/\u0011]^2\u0005s\u000bIN1Nb\u000fAH4\u0014/\u0002XDt\u0015u\nD^t7n\u0011DI\u000f\u0014h\u000f[";
        objectArray[36] = "Ob\u0006\\$)Ob\u0011\u0000(&U)\u0011\u001e(3RX@Aqr";
        objectArray[37] = "b\u0016M\"S0|\u001eWm\u001b0f\u0014O*\u0012+&'I&\u0019,k\u0016O&";
        objectArray[38] = "5\u0002\u001c\u001bjm)\u0018\u001eGpy9\u001bUVtq?\u001e\u000f\u001byh3^<Ywz;\u001c\b";
        objectArray[39] = "(\u007f\u000fY\u0017c(\u007f\u0018\u0005\u001bl24\u0018\u001b\u001by5EIDJ8";
        objectArray[40] = "$13<G^:9)s$J>t\u00003\u001dY7";
        objectArray[41] = "Y\u001c}\u007fWCG\u0014g0*SG";
        objectArray[42] = "\u0007`p\u007f2\u0014\u001bzr#(\u0000\u000by92,\b\r|c\u007f!\u0011\u0001<b%)\r\u001b<^?6\u0004\u0006fx#94\u001c{{\"";
        objectArray[43] = "$P\u0001A\u0012e8J\u0003\u001d\bq(IH\f\fy.L\u0012A\u00aa";
        objectArray[44] = Double.TYPE;
        BlockPosUtil4.listOfString_2[44] = "java/lang/Double";
        objectArray[45] = "`7\f\b~@`7\u001bTrOz|\u001bJrZ}\rI\u0011#\u001a";
        objectArray[46] = "it\u001enqXit\t2}Ws?\t,}BtN[w.\u0002";
        objectArray[47] = "\u00173s-\u0012n\u000b)qq\bz\u001b*:`\fr\u001d/`-\u0001k\u0011oaw\tw\u000boWl\u000eo\u0019(zf\u0012N\f(xp";
        objectArray[48] = "*d<wWP*d++[_0/+5[J7^ya\n\u000b";
        objectArray[49] = "6ue\f\u0010u6urP\u001cz,>rN\u001co+O \u0015D.";
        objectArray[50] = "LX[E1:PBY\u0019+.@A\u0012\b/&FDHE\u0001";
        objectArray[51] = "\u0000)h}]U\u001c3j!GA\f0!0CI\n5{}NP\u0006u}6AD\n)!\u001a}E\u0001?j!JR\\\u001f";
        objectArray[52] = "\r]\u0004\u0013\"<\r]\u0013O.3\u0017\u0016\u0013Q.&\u0010gB\bv";
        objectArray[53] = "\u0004\u0000C03=\u0004\u0000Tl?2\u001eKTr?'\u0019:\u0005(k";
        objectArray[54] = "\\\u0000T&N4A\u0015\f\u0004\u000f9Y\u0013";
        objectArray[55] = "60U\u0004[\b**WXA\u001c:)\u001cIE\u0014<,F\u0004H\r0lW\\L\u0013-1\u001cXL\u0013='@\u0004l\u000b<,FxL\u0013='@\u0019m";
        objectArray[56] = "Aom&\u0002\"Aozz\u000e-[$zd\u000e8\\U-=W|";
        objectArray[57] = "\u0017M|&\u001d9\u0017Mkz\u00116\r\u0006kd\u0011#\nw91Bb";
        objectArray[58] = ";eHzf\u0018'\u007fJ&|\f7|\u00017{\u001f19Z }\u0001'9l;x\u0002&B[=x\u001e";
        objectArray[59] = "c^Sh\u0003dc^D4\u000fky\u0015D*\u000f~~d\u0016qW4";
        objectArray[60] = "%L\u0013K\u001ea%L\u0004\u0017\u0012n?\u0007\u0004\t\u0012{8vSP@0";
        objectArray[61] = "\fu\u001atk^%L\u0006ni\u0002?X\u0016m\"\u00138K\u0010(\u007f\u0015#M\u001chk^\u0004\\\u0001re\u001e0\u0002";
        objectArray[62] = "qh1B$^mr3\u001e>J}qx\u000f:B{t\"B7[w4$\t8O{hx>3Ez\u007f$/9Ej\u007f.\u0018";
        objectArray[63] = "g\u000e\u000bK_Kl\u0001\u001a\u0004\"S\u007f\u0006\u0013M";
        objectArray[64] = "{j,`T\\pe=/3^en=d\b";
        objectArray[65] = "\t}w>\u007fz\u0015guben\u0005d>saf\u0003ad>l\u007f\u000f!cuy{\u000faw>N`\n`bCh{\u0012f~w";
        objectArray[66] = "H\u0015%\u0004P=T\u000f'XJ)D\flIN!B\t6\u0004C8NI$OC<R\u0015'\u0004O'C\u0012.O\f\u0005H\u00037FG";
        objectArray[67] = "\u001a'0\u0018\u000b(3\u001e,\u0002\tt)\n<\u0001Be.\u0019:D\u001fc5\u001f6\u0004\u000b(\u0012\u000e+\u001e\u0005h&P";
        objectArray[68] = "KEAN#7W_C\u00129#G\\\b\u0003=+AYRN02M\u0019@\u000506QECN2-IZG\u000e5lEEAN\u00186AZt\u00057'VRH\u00034";
        objectArray[69] = "`(\nV\u0007V|2\b\n\u001dBl1C\u001b\u0019Jj4\u0019V\u0014Sft\u000b\u001d\u0014Wz(\bV\u0018Lk/\u0001\u001d[n`>\u0018\u0014\u0010`n.\b\u001f\u001aQv";
        objectArray[70] = "\u0006\\.D\"\u000f\u0006\\9\u0018.\u0000\u001c\u00179\u0006.\u0015\u001bfhXzP";
        objectArray[71] = "i\u007f?Vj\u0011vrt_\u001bp\u001b$5\\iCj96Ne,!|%\u0014~Lq<5\u0011\u001b";
        objectArray[72] = "7\u00071\u0003c4kXgOZ;j[d\u0013\rj6\u000f:\u007f$euDa\u001dd<m\b";
        objectArray[73] = "M\u0011Hp\u0012\tJQ^tb\u0015^\u0013Z/\u000e'\bQ\u0000q[pY\u0006Jy\u0001\u001cK\u0004\u0000#b\u001cA_\u0006x\u0000\u001fU\u0014\u0005H";
        objectArray[74] = "'I?.xRgFai\u0017D$E|IsX'W\u0004x~OjOhj|\u00050,n{g\u000e8@|y-T[M;hwBeWhn,?";
        objectArray[75] = ")\u000fy\u0017>+i^nY_:{^\\V5\bzN{J9<l2>B\"=~Qm\u0012:!o2f\u0014%3j\f|G#h\u0017";
        objectArray[76] = "@y[}lF\u00031\u0011/RR\u0016?\u0001!>`B|^vi7@$Q-0Z\u001f\"\u0002(R";
        objectArray[77] = "\u000fJ\u0016lQvS\u0015@ hr^\u0007Gw\u0004@\u000eD\u001c-hz\u000fD\u0017tVoKC'";
        objectArray[78] = "4Du\f)\u0006&@.\u0004\u0012\u00161Vo\u0019I\u0016+*n\r-A/Qi\u001a,\tW";
        objectArray[79] = "yk\u001f\u001bbR/z\tC\u001e\u03a5Ir\u0014A.]te\t\u0007~";
        objectArray[80] = "Z\u00064Eo\u001e\u001a\tj\u0002\u0000\bK\u001fO\u001e|\u0019O\u0019T\u001dg\u000f&\tf\t1\u0010J\u001bdCksG\\u\u0019}M]\u000fsB\u0000";
        objectArray[81] = "(-\rv\u007f&&:\u0005jA##&\rv(/\u001a(\rf,I(3Y'q++'\u0012$A";
        objectArray[82] = "\b#i#\b%^2\u007f{t\u03d882j%\n{Gcr2\b";
        objectArray[83] = "Z(\"6?]\f94nC\u0240jn8h1\u0005\u0018m+.z";
        objectArray[84] = "~(E)_\u00193>\f>b\u0234\u0002n@x\u0010\u001apmS>[}n%\f{R\u001fm1Gxb\u0011pg\u0000w\u0000\u0012d,\u0003G\u001f\u0004:hX;]L|'<|XG9iM?\u0010\rkW";
        objectArray[85] = "K^S\u000b\u0017\u000e\u0017\u0001\u0005G.\n\u001a\u0013\u0002\u0010B8IVZK.\u000f\u000fQ\u0000\u000bB\u0001\u0019WRwOP\r\u000f\u001fIU\u0003\u000bTb";
        objectArray[86] = "$uXr8['$Pg#gEZ(F\u0014=\u001d'\n.<\u0006!$[&)\u001d";
        objectArray[87] = "Vf/j\u001f\n\u000e;}v`\u0004\u0006nwa8\u0011\u001c~yv`\u0012\u000eu%y\f\u0000\f?\u007f\u001a\f\nW9$x\u000f\u001e\u001c:\u0014";
        objectArray[88] = "E9\r\u0019(\t\u00118K\u0014\u0014\bG52\u0011s\u0004p \u0007\u001d}\u001cVIO\n+\u0015M;L\u0019m^*rLL/Y[1\u0004\u0006}g";
        objectArray[89] = "|qp~mMht#o\\\u001ct5Qw19}.we\u0004\u0014bI%zc\u0001~;&i%J\u0019";
        objectArray[90] = "\u0016w3\u0013W\u001d\t?tO9\u0485rw4IK\u0002\u0000t'\u000f\u0000e\u001e<xJ\t\u0007\u001d(3I9";
        objectArray[91] = "-\u0010\u0011\u00112\u0015.\u0003WZU\u0002y\u0010N\u000490-T\u0014]ng~\u0005^R6\u000bl\u0007\u0014\bU";
        objectArray[92] = "|LO5\u0010r(\nJ>\u001d\u0018*\u001bZ\u001e\u0017d?\u0017V\u0000\u0002q.\u0015&bEv(\u0016Gd\u001bw4\u0019&";
        objectArray[93] = "Kw\u001em|nE`\u0016qB\u007fN\u007f\u0007m\u0005o'w\b0~1Et\u001c{}\u0001Kw\u001em|nE`\u0016qB";
        objectArray[94] = "(>+a<Ae(bv\u0001\u0163Tzh5:\u001b%9 \u007fh%49lm}I:/j?\u0001I&qn?cJ2:m\u000fmWd}bmnC/~R";
        objectArray[95] = "XYVhbtVOP:\u001evYL\ffI%\b\u0019X\n~`\u0006C\u0014fpv\u0000\u0011";
        objectArray[96] = "\u001b>:^\u0014\u000bM/,\u0006h\u051b+'1\u0004X\u0004\u00160,B\b";
        objectArray[97] = "\r1k\u0011a\nR;cZa7\u0018[>\u0014i\b\u00056xS(\rT[>\u0014i\b\u00056xS(\rT[";
        objectArray[98] = "PH R\u001db[A0[bbG\r=M\u000eP\u001bAg\u0017b8\u001a\r:S\u0004y\u0017L$*\u000eu\u001aMmH\raQN]";
        objectArray[99] = "8$\"\u00173|x+|P\\\u007f%'uj |!AaT:{~-\"S'jD-k\u001b`!&.\u007fPc\u0011(3)\u0017ls+'b\u0014\\{-1(H0i/{r+";
        objectArray[100] = "29-jbi1*k!\u0005~f9r\u007fiL2}*'9\u001b29-jbi1*k!\u0005";
        objectArray[101] = "iIx'aY|\r\u007f\u0017`\nx\u0015 {R^<Lz,\u0005\n8Jws;\u001f|MG";
        objectArray[102] = "=]T2;V!]\u00177[P*Zwd?B*&\u0017n)\u0000=E\u001312XG";
        objectArray[103] = "R=N#sm@9\u0015+HqJ\u001eK?4a1?\\wt S<H<w\u0010";
        objectArray[104] = "\u0015!Hv\u0017\u0016T,\thn\u0015GmTv\u0002'\u0010/\u000e)Rp\u0015i\r \u0015\nT.\u000f{n";
        objectArray[105] = "#+4\u0010t}/|#\u001aIs2*6\u0004\u001e-jyhh8|j{#U$`1'";
        objectArray[106] = "&\nIZQ\rvOY\u001d1\u001b\"GN`\u000f\u001e=\bH\u0003\u000bA&P2";
        objectArray[107] = "P\u000f5[E*\u001b\\(_P\u0012\fZ.Y[~>\u000ej\u0006\u0003\u0012P\u000emTZ*\u0012H#G\u0006\u0012";
        objectArray[108] = "\u000bla3M-Kc?t\".\u0016o6N^-\u0012I=sH)\r\t+n\u001b|\u000647r@ wc3\u007f\u0013#\u001bq15I@";
        objectArray[109] = "}t\u001f7\u0002/x#\u000e<\u0006N?(\u0003Q\t#!($|\u000f%D)\r=U~&*\u0019vVN}t\u001f7\u0002/x#\u000e<\u0006N";
        objectArray[110] = "\r\u0003w$\n\u001d\u0004\f $\u000b|N\u0007) \u001b\u0000Y\u0010\u001d,\u001c\u0000U\f):`E]\u0017((\u0003\u0016\r\u000f49`\u001d\u000b\u0010&<^\u0007X\u0016}A";
        objectArray[111] = "h\u00052\u0018Z\"|\u0000,_\"=j@\b\u0004^;{]5\u0005g;aU=\u000eXRhL)\f\u001e<<Mo\u0001\"";
        objectArray[112] = "L\u001c2\u001f#i\r\u0011s\u0001Zj\u001eP.\u001f6XI\u0013~E`\u000fLTwI!u\r\u0013u\u0012Zc\u0001\u001crH8`\u0015Wqx";
        objectArray[113] = "[.\u0000\u0004Pf\u000bk\u0010C0v[h=S@j2\u007f\t\u000e\f&P|\u001dE\u000f\u0016";
        objectArray[114] = "R4\t@\u0002!U#\b\bz;U<L\u0013\u0006=SQ_G\u0001`I!\u000f\u0002\u0011')";
        objectArray[115] = "V8B\u000bO6\u001dkA\u0003,8^=Z3L=\\9%Q\u0015kI2\u001d\u0013S%Zn%\u0015Ul\u001b0YW\u001d*TTX\u0011\u0014k@(\u001aYR$$)\\P\u00130Xk\u0014\u0016\\TH&\u0015T\u001c6K2^W,8Vd\u0019XN;B/\u001ahF=TeF\u0004T?\u001e?%\t\u0013.D)\u001b\u0013@(\u001fT";
        objectArray[116] = "/>\u001aLc\u0017$7\nE\u001c\u00178{\u0007Sp%d:X\b\u001cKha\u0000\nv\u0017l;\u0017V\u001cK)8\u0015SnH:~^4#B)`\u001eRbOh~gXnBi7\u0005[z\tj\u0007^\t!\u0011k~^Y\u007fH'\u0007";
        objectArray[117] = "t\u0005\u000fNaX$^\nI$'\u0017rxq#\u001dv\u0000O\u000esFs\u0007\n";
        objectArray[118] = "\"\u007fI\u0003}\u0002z\"\u001b\u001f\u0002\n~g\u001f\u000f\u0002\u0011,f\u0012\u000e<\u000b\u007f`Is";
        objectArray[119] = "J\u0010b\u001b'\u0018\u001c\u0001tC[\u03c3zV5\u001aaL\u001bSb\u000bjH";
        objectArray[120] = ":WKhc\u0011<\tJtlpf\u0001Yed\u001cTV\u001f4;K\u0003\r\u001a\u007fc\r=\u0017Iy8p";
        objectArray[121] = "\b\n\u0001s\u001d2]\u0005H2f>\u000e\u0007Y.\n\fS@\u0003qfb\u001fDK.\u0014a\f\u0002\u0000IYk\u001f\u001c@/\u0018f^\u00029";
        objectArray[122] = "//;\u001d\u0006\f(!:H6\u000b :|Oq\u001bId>C\f\u0010)4~S\tu//;\u001d\u0006\f(!:H6";
        objectArray[123] = "pf3^</;50V_'oe5[_t9d9]>rge%R_,=p4@a6nvo=";
        objectArray[124] = "AV^DSw\u0001RFA\f\u0010\u001dPX_\u0004|/\f\u001a\u0002Z\u0010A\u0000BX]z\u001d\u0004\u0018O\u0001\u0010AA\u001bM\u0004bBR]\u0006c/HACF\u0005nE\u0000]?\u000fbH\u0001\u0014]\fv\u0003\u0002$";
        objectArray[125] = "\u0013\u001d\u000f;M$S\u0012Q|\"&\u0002\u0004ojF$\u0004\u0004Ykb.\u0013\u0012]}y-\b\u00044mK9^\u001bX\u007fIs\u0004x";
        objectArray[126] = "E\u000f+\u0004\\\u0019\u0006GaVb\r\u0013IqX\u000e?G\n.\u000fZh\u0013\t.\u000f\u0006V\u0006M)?";
        objectArray[127] = "jt\u001a&G\u000b?{Sg<\u0007lyB{P5;?\u0019 \u0003b8y\u001dn[\u0010;j[%<\u000es5\u001e,^\rg~\u001d\u001c";
        objectArray[128] = "\u0017Co>\u0016\u001a\u0011\u001dn\"\u0019{K\u0015}3\u0011\u0017yB;bNJ.\u0019>)\u0016\u0006\u0010\u0003m/M{";
        objectArray[129] = "o}!\u001c\rH.p`\u0002tK=1=\u001c\u0018yjsgBD.iv'\u0010\u001eB-17\t\u001e.i1b\t\u0013\\j\"$Bt\u0017ir0\u001dLU/<#At";
        objectArray[130] = "$|L)<m 2I~4\u0017a:Gw\u007fot:Cwof\u001dy\u0014*;lb)O/<)\u001d*Ga5tq8E+o\u0017$z\u0015.\u007fht!\u0010):\u0017";
        objectArray[131] = "*\u000f?mdmw\u001f#eXc \u001e\u0018|8a7\u000fCc)~?\r2~*l3by;96(\u0002){)3M\u001a<b26!Y;\u007f#\f \u001d?a8p<\u0010{mX";
        objectArray[132] = "h 3(UDhpmq\u0019=4pr+\fQ\u0006\"?{W=h 3(UDhpmq\u0019=h 3(UDhpmq\u0019==o>w[_>{utk";
        objectArray[133] = "#\u001eCzXMu\u000fU\"$\u04bf\u0013\rW+\u0018Bq\u000eC`\u001br";
        objectArray[134] = "\u0016?$54i\u0015,b~S~B?{ ?L\u0016{!yo\u001bE*kv0wW(!,S";
        objectArray[135] = " -\u001fY^\rpv\u001a^\u001brRFm %K#,\u001b\u001dZ\u001bx)\u001cX";
        objectArray[136] = "[6~\u001blTP<'\u0006\u001c_Fq[\nzMpll\n\u001cN\u001bsl\u0006~\u000eBk gvY[<}\u000bd[\u0011f\u001e";
        objectArray[137] = "5\u0000%\"nE~S&*\rJ!\u0000B 2]'\u0011|:a[|l";
        objectArray[138] = "gW$\u001fv\u001c7\u00119\n\t\u03b3^Q>\\{@,R-\u001a0'dW#YlG4\u00173\\\t";
        objectArray[139] = "/U\u0000\u0001;gn\u0006\u001d\u001f9\u0006h\f\u001a\u0003,Axe\u0014\u001717u\t\u0006\u0015{m\u0016\\N\u0000>|w\u001d\u001d\u001d ~\u0016";
        objectArray[140] = "U!E,\u0012V\u0015pRbsA\u0006`ey\u0017S\u0006\u001c\u0005s\u0001\u0011\u0011\u007f\u0001,\u001aIk";
        objectArray[141] = "5F%NN(>@s\u0003w\u0105\\I!CF\"0[#\t\u001cA";
        objectArray[142] = "D\u001a\u0010->dV\u001eK%\u0005rC\u0019\u00193\u0005x\u0018\u000e\u00104;bK\bKI";
        objectArray[143] = "P4z\u0006\u0015q\\cm\f(\u007fA5x\u0012\u007f!\u001bb ~Yp\u0019dmCElB8";
        objectArray[144] = "Gu9'\f$\u0019zt&t8\u001af-p#oD5p\u001c\u001fm\u0017s4|\u0010'Ak";
        objectArray[145] = "7\u001a\u007f\u000f~Ii\u00152\u000e\u0006Uj\tkXQ\u00025T04mJ3^t]8Ez\u001f";
        objectArray[146] = "\\UihN\u0003\nD\u007f02\u04a6lF}9\u000e\f\u000eEir\r<";
        objectArray[147] = "(]9\u0003l,~L/[\u0010\u059a\u0018\u001d'[!hb\\`Yz";
        objectArray[148] = "FQ\u001er\u0003OZ\\Z~cRWC\u0018~\u001fTQ.\u000b*\u0018\tK^[o\bN+";
        objectArray[149] = "%4\u0001+\b@uo\u0004,M?STwY5?%4\u0001+\b@uo\u0004,M";
        objectArray[150] = "?Oc%\u000f*k\tf.\u0002@i\u0018v\u0011\f&j\u0018p&\u001b@t\u0019m(\u0002\"?Jn a";
        objectArray[151] = "\r/J| l\u00039L.\\n\f:\u0010r\u000b=]nL\u001e<xS5\br2nUg";
        objectArray[152] = "0 Aw\u001b\b8!N{~\u000741[})Ukf\u000f*~V-e\u000ej\u0004\u0017jgU";
        objectArray[153] = "a\u0016*>@$5\u0017l3|7v\n8-\u0011\u0010i\u001a8-\u001d-hfh-C8i\u0014k>\u0005s\u000e\u0007n+\u001c70\u001d=-GJ";
        objectArray[154] = "\u000fsK\u0013=@\b}JF\rW\re\u0018PSP\r\u007f\u001c,7\u0006\b8\u0014LgF\u0018=q";
        objectArray[155] = "\u001fvhT9XIg~\fE\u0434/j`U!\\Rxd\u000e)";
        objectArray[156] = "\u001b^IOj\u001bO_\u000fBV\u0014\u000fjUG5\u0014\u0012A{\\VNN\u0014\t\u001e'\r\u0006^[ :\u0007D\u0012\u0002B9\u0013\u000f\u00112";
        objectArray[157] = "\u001e)%m6J\u0016&fj*-\u000b\u0016&0-\u0012\u0016{`wl\u0017G\u0016&0-\u0012\u0016{`wl\u0017G\u0016";
        objectArray[158] = "d?\u0011OqKg,W\u0004\u0016\\0?NZznd{\u0014\u0003.97*^\fuU%(\u0014V\u0016";
        objectArray[159] = "a\u000fa$\"\n?\u0000,%Z\u0016<\u001cus\rAbK-\u001ffIl\r(~:\u0016:A";
        objectArray[160] = "pZ81\u000b\u0016&K.iw\u0535@\u0014=k\u0007V2L`9\u001b";
        objectArray[161] = "\u0010 _^c+F1I\u0006\u001f\u041d >\u0006E\u007fi\u001e$UC$\u0014";
        objectArray[162] = "u3\u000faU,#\"\u00199)\u0449E*\u0004;\u0019#x=\u0019}I";
        objectArray[163] = "\u001dXB/K\u0003\\\u000b_1IbE\u000e@\u000eX\u0006Y\u0005<:X\u0012\u0015\u000bP(ZXOh";
        objectArray[164] = "a5\u001d})e7$\u000b%U\u045aQ \u0012ld9=2\u0010&>Z=8K e8>,\u0000#U08:J\u007f9\":p\u0010\u001c";
        objectArray[165] = "\u0017B#\u001cILK\u001duPpHF\u000fr\u0007\u001cz\u0017N*YM-G\u0001\"\\@OD\u0015i_p";
        objectArray[166] = "\bh\u0007vo-\u0014hDs\u000f+\u001fo9$~DLp\bvu'H/\u0013.\u000f";
        objectArray[167] = "\u0004&\f\u000eY>\u0004vRW\u0015GXvM\r\u0000+j \bPX{=jPT[6\u0000vL\u000f\u0007GQi\u0001QW%R}JRg";
        objectArray[168] = "c\njA?\u0004<\f9D]\u00079\u0000>F\nPcVa*f\u000eh\u00068G9\b;\u0003";
        objectArray[169] = "w\u0019h\"tg|\u001f>oM\u03c4\u001e\u0016l/|mr\u0004ne&\u000e";
        objectArray[170] = "bcHB=E2%UWB\u04c9[eR\u00010\u0019)fAG{~6`\u0011\u000e&@#$\u0016>#\u0001'#\u0010\u0004/\u001e6:.";
        objectArray[171] = ".3~CSOx\"h\u001b/\u0412\u001e\"}EQ\u0011aseRS";
        objectArray[172] = "\u001bR\"OanMC4\u0017\u001d8+O;\u0015v;\u0014P!QoQIR\u007fEwnVH;\\\u001d";
        objectArray[173] = "eK\nK\u0003dwOQC8a{Yj\u0011[k9_\t\u0015\u0004pa%TLJ&|FP\u0013Q~\u0006\u001b\t]\u0007ce\u001fVF_\u0019";
        objectArray[174] = "\u0016)i'bV\ta.{\f\u01d3rt+9i@\nkc~5";
        objectArray[175] = "rbt3q\\\"9q44#$53VEiK2&|;@' $6a#";
        objectArray[176] = "G?$IuA\u0011.2\u0011\t w&/\u00139NJ12Ui";
        objectArray[177] = "\u007f-ItYNpg\u001fl$KyjEkHy.'\u001d6$\u0017h)WkV\u0014{o\u001c\fI\u0012+&A2\\V,\u0016I~\u0014\u0012$tJj_\u0011\u0014";
        objectArray[178] = ")\u0005|5h!*\u0016:~\u000f6}\u0005# c\u0004)A{w0Sz\u00103vl?h\u0012y,\u000fjlF1 }i\u007f\u0000zG";
        objectArray[179] = "\u0017!8K\u0002l\\r;Cau\b1\u001bI\u0007c:,3T\u0001\u000e_r>\u0012\u0004n\u000f2.\u0017aoZ7?U_u\t1d(";
        objectArray[180] = "z\"@~;ql=\u001d/P+h_An u{-\u001famt";
        Object[] objectArray2 = objectArray;
        objectArray[181] = "J\t()\u0018|\u001e\bn$$o]\u0015::IHB\u0005::EuCyh|\u001e)\u001b\b+4T{%Cl'\u001ewE\u0013,7\u001b\u0012DF)&Y,^\u0015/}$";
    }

    private static Class calcClass_388(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockPosUtil4.calcInt_482(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockPosUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1164(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1165(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1166(long l, long l2) {
        int n = BlockPosUtil4.calcInt_482(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockPosUtil4.calcClass_388(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockPosUtil4.calcClass_388(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockPosUtil4.calcField_1164(clazz3, string2, clazz2)) != null) {
                    BlockPosUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockPosUtil4.calcField_1165(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockPosUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockPosUtil4.calcClass_388(668541587657280L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1164(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1165(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1166(long l, long l2) {
        int n = BlockPosUtil4.calcInt_482(l, l2);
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
                clazz3 = BlockPosUtil4.calcClass_388(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockPosUtil4.calcClass_388(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockPosUtil4.calcMethod_1164(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockPosUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockPosUtil4.calcClass_388(668541587657280L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockPosUtil4.calcMethod_1165(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockPosUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockPosUtil4.calcClass_388(668541587657280L, 0L);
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

    private static MethodHandle calcMethodHandle_388(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == 'c' || c == '\u00fd' || c == '\u00e2') {
                field = BlockPosUtil4.calcField_1166(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockPosUtil4.calcMethod_1166(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_495(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockPosUtil4.calcMethodHandle_388(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_542(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockPosUtil4.class, "calcObject_494", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockPosUtil4.class, "calcInt_481", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BlockPosUtil4.class, "calcObject_495", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

