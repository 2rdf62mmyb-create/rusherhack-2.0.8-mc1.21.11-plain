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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.client.Minecraft;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.Aura;
import org.rusherhack.client.impl.AutoSurround;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.HUNGERBOTHMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventItemStackLivingEntity;
import org.rusherhack.client.impl.events.game.EventPayload7;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AutoEat
extends ToggleableModule {
    private final NumberSetting<Integer> numberSetting;
    private final NumberSetting<Integer> numberSetting_1;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    public static AutoEat autoEat;
    private int intValue;
    private final BooleanSetting booleanSetting_4;
    private InteractionHand InteractionHand;
    private final BooleanSetting booleanSetting_5;
    public boolean boolValue;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final BooleanSetting booleanSetting_8;
    private final BooleanSetting booleanSetting_9;
    private final EnumSetting<HUNGERBOTHMode> enumSetting;
    private int intValue_1;
    private static int intValue_2;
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
     * Exception decompiling
     */
    private boolean calcBool_73(ItemStack var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[UNCONDITIONALDOLOOP]], but top level block is 5[DOLOOP]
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

    private boolean calcBool_74(ItemStack object) {
        block4: {
            boolean bl;
            block2: {
                block3: {
                    long l = longValue ^ 0x36030B45BB7BL;
                    int n = AutoEat.getInt_74();
                    AutoEat autoEat = autoEat2;
                    AutoEat autoEat2 = object;
                    object = autoEat;
                    bl = (Boolean)object.booleanSetting_2.getValue();
                    if (n == 0) break block2;
                    if (!bl || object.InteractionHand == null) break block3;
                    AutoEat autoEat3 = autoEat2;
                    bl = ((ItemStack)autoEat3).method_7960();
                    if (n == 0) break block2;
                    if (bl) break block3;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    bl = class_7462.method_6115();
                    if (n == 0) break block2;
                    if (!bl) break block3;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    if (((IMixinLocalPlayer)MonsterRoomFeature.player).getUsingItemHand() != object.InteractionHand) break block3;
                    AutoEat autoEat4 = autoEat2;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    InteractionHand class_12682 = object.InteractionHand;
                    LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                    ItemStack class_17992 = ((LivingEntity)ChatTypeDecoration).method_5998(class_12682);
                    if (((ItemStack)autoEat4).method_7909() == class_17992.method_7909()) break block4;
                }
                bl = false;
            }
            return bl;
        }
        AutoEat autoEat = autoEat2;
        Object object2 = object;
        return ((AutoEat)object2).calcBool_75((ItemStack)autoEat);
    }

    @Subscribe
    private void setEventPayload7(EventPayload7 eventPayload7) {
        AutoEat autoEat;
        block8: {
            AutoEat autoEat2;
            block5: {
                block7: {
                    boolean bl;
                    block6: {
                        int n;
                        block4: {
                            long l = longValue ^ 0x3C7786A984F6L;
                            n = AutoEat.getInt_74();
                            autoEat2 = autoEat3;
                            if (!autoEat2.boolValue) {
                                return;
                            }
                            Minecraft class_3102 = Globals.Minecraft;
                            LocalPlayer class_7462 = class_3102.player;
                            AutoEat autoEat3 = ((LivingEntity)class_7462).method_6030();
                            ItemStack class_17992 = autoEat3;
                            bl = class_17992.method_7960();
                            if (n == 0) break block4;
                            if (bl) break block5;
                            AutoEat autoEat4 = autoEat3;
                            AutoEat autoEat5 = autoEat2;
                            bl = autoEat5.calcBool_73((ItemStack)autoEat4);
                        }
                        if (n == 0) break block6;
                        if (bl) break block7;
                        autoEat = autoEat2;
                        if (n == 0) break block8;
                        AutoEat autoEat6 = autoEat3;
                        AutoEat autoEat7 = autoEat;
                        bl = autoEat7.calcBool_74((ItemStack)autoEat6);
                    }
                    if (!bl) break block5;
                }
                eventPayload7.setCancelled((4 ^ 5) != 0);
                return;
            }
            autoEat = autoEat2;
        }
        autoEat.doVoid_611();
    }

    @Subscribe
    private void setEventBaritoneControl(EventBaritoneControl object) {
        block2: {
            boolean bl;
            block3: {
                int n;
                block1: {
                    long l = longValue ^ 0x3C5E2AD7869EL;
                    n = AutoEat.getInt_73();
                    AutoEat autoEat = object2;
                    Object object2 = object;
                    object = autoEat;
                    bl = JsonConfigurationUtil.CONST_4222;
                    if (n != 0) break block1;
                    if (!bl) break block2;
                    bl = (Boolean)((AutoEat)object).booleanSetting_7.getValue();
                }
                if (n != 0) break block3;
                if (!bl) break block2;
                bl = ((AutoEat)object).isEnabled_1231();
            }
            if (bl) {
                ((EventCancellable)object2).setCancelled((2 ^ 3) != 0);
            }
        }
    }

    private boolean calcBool_75(ItemStack object) {
        long l = longValue ^ 0x25C0A1F4A4DL;
        AutoEat autoEat = autoEat2;
        AutoEat autoEat2 = object;
        object = autoEat;
        DataComponentType class_93312 = DataComponents.CONSUMABLE;
        AutoEat autoEat3 = autoEat2;
        return ((DataComponentHolder)autoEat3).method_57826(class_93312);
    }

    private int getInt_72() {
        Comparator comparator;
        AutoEat autoEat;
        Predicate<ItemStack> predicate;
        block6: {
            int n2;
            block5: {
                long l = longValue ^ 0x424D591C35B7L;
                autoEat = predicate;
                predicate = autoEat::calcBool_73;
                int n3 = AutoEat.getInt_73();
                comparator = (class_17992, object) -> {
                    long l = longValue ^ 0x660B1041A6DBL;
                    AutoEat autoEat = autoEat2;
                    AutoEat autoEat2 = object;
                    object = autoEat;
                    ItemStack class_17993 = class_17992;
                    Object object2 = object;
                    AutoEat autoEat3 = autoEat2;
                    Object object3 = object;
                    return Float.compare(((AutoEat)object2).calcFloat_11(class_17993), ((AutoEat)object3).calcFloat_11((ItemStack)autoEat3));
                };
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                n2 = predicate.test(((LivingEntity)class_7462).method_6079());
                if (n3 == 0) {
                    if (n2 != 0) {
                        long cfr_ignored_0 = 0x2BE9FF3A53519502L ^ l;
                        return 45;
                    }
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    n2 = predicate.test(((LivingEntity)ChatTypeDecoration).method_6047()) ? 1 : 0;
                }
                if (n3 != 0) break block5;
                if (n2 == 0) break block6;
                long cfr_ignored_1 = 0x382CAF05C502A6EFL ^ l;
                n2 = InventoryUtils.getSelectedHotbarSlot() + 36;
            }
            return n2;
        }
        AtomicReference atomicReference = new AtomicReference();
        AtomicInteger atomicInteger = new AtomicInteger(-1);
        boolean bl = 3 >> 1;
        InventoryUtils.loopInventory((n, object) -> {
            int n2;
            block2: {
                block3: {
                    AtomicInteger atomicInteger2;
                    block4: {
                        block5: {
                            int n3;
                            block6: {
                                long l = longValue ^ 0x213C9FB81983L;
                                n3 = AutoEat.getInt_73();
                                Predicate predicate2 = predicate;
                                predicate = object;
                                object = predicate2;
                                n2 = object.test(predicate);
                                if (n3 != 0) break block2;
                                if (n2 == 0) break block3;
                                atomicInteger2 = atomicInteger;
                                if (n3 != 0) break block4;
                                if (atomicInteger2.get() == -1) break block5;
                                n2 = comparator.compare(predicate, (ItemStack)atomicReference.get());
                                if (n3 != 0) break block2;
                                if (n2 <= 0) break block3;
                                n2 = InventoryMenu.method_36211((int)n) ? 1 : 0;
                                if (n3 != 0) break block6;
                                if (n2 != 0) break block5;
                                n2 = InventoryMenu.method_36211((int)atomicInteger.get()) ? 1 : 0;
                            }
                            if (n3 != 0) break block2;
                            if (n2 != 0) break block3;
                        }
                        atomicReference.set(predicate);
                        atomicInteger2 = atomicInteger;
                    }
                    atomicInteger2.set((int)n);
                }
                n2 = 0;
            }
            return n2 != 0;
        }, (Boolean)autoEat.booleanSetting_9.getValue(), 3 >> 2, bl, bl);
        return atomicInteger.get();
    }

    /*
     * Unable to fully structure code
     */
    private void doInt_8(int var1_1, InteractionHand var2_2) {
        block24: {
            block26: {
                block25: {
                    block22: {
                        block23: {
                            block18: {
                                block19: {
                                    block21: {
                                        block20: {
                                            block17: {
                                                block15: {
                                                    block16: {
                                                        var3_3 = AutoEat.longValue ^ 61167349018949L;
                                                        var5_4 = AutoEat.getInt_74();
                                                        v0 = this;
                                                        this = var2_2;
                                                        var2_2 = v0;
                                                        if (var5_4 == 0) break block15;
                                                        if (this != net.minecraft.world.InteractionHand.MAIN_HAND) break block16;
                                                        v1 = var2_2.intValue_1;
                                                        if (var5_4 != 0) {
                                                            if (v1 == -1) {
                                                                var2_2.intValue_1 = InventoryUtils.getSelectedHotbarSlot();
                                                            }
                                                            v1 = (int)InventoryMenu.method_36211((int)var1_1);
                                                        }
                                                        if (var5_4 == 0) ** GOTO lbl26
                                                        if (v1 != 0) {
                                                            1612051562097950480L ^ var3_3;
                                                            InventoryUtils.setHotbarSlot(var1_1 % 9);
                                                            v2 = var2_2;
                                                        } else {
                                                            v1 = var1_1;
lbl26:
                                                            // 2 sources

                                                            var6_5 = v1;
                                                            var8_7 = Globals.Minecraft;
                                                            var11_8 = var8_7.player;
                                                            v3 = ((Player)var11_8).method_45015();
                                                            if (var5_4 != 0) {
                                                                if (v3 != 0) {
                                                                    var6_5 -= 9;
                                                                    var14_9 = Globals.Minecraft;
                                                                    var17_10 = var14_9.player;
                                                                    var6_5 += ContainerUtils.getMenuSize(((Player)var17_10).containerMenu);
                                                                }
                                                                var20_11 = net.minecraft.world.item.Items.AIR;
                                                                v3 = InventoryUtils.findItemHotbar(var20_11);
                                                            }
                                                            v4 = var7_12 = v3;
                                                            v5 = -1;
                                                            if (var5_4 != 0) {
                                                                if (v4 == v5) {
                                                                    var7_12 = InventoryUtils.getSelectedHotbarSlot();
                                                                    var2_2.intValue = var1_1;
                                                                }
                                                                v4 = var6_5;
                                                                v5 = var7_12;
                                                            }
                                                            InventoryUtils.swapSlots(v4, v5);
                                                            InventoryUtils.setHotbarSlot(var7_12);
                                                            v2 = var2_2;
                                                        }
                                                        break block17;
                                                    }
                                                    v6 = var2_2;
                                                    v6.intValue = -1;
                                                    v6.intValue_1 = -1;
                                                }
                                                v2 = var2_2;
                                            }
                                            var23_14 = Globals.Minecraft;
                                            var27_15 = this;
                                            var26_16 = var23_14.player;
                                            var31_17 = ((LivingEntity)var26_16).method_5998((InteractionHand)var27_15);
                                            var30_18 = v2;
                                            v7 = ((AutoEat)var30_18).calcBool_73(var31_17);
                                            if (var5_4 == 0) break block18;
                                            if (v7) break block19;
                                            v8 = var2_2;
                                            if (var5_4 == 0) break block20;
                                            if (((Boolean)v8.booleanSetting_2.getValue()).booleanValue()) break block21;
                                            v8 = var2_2;
                                        }
                                        super.doVoid_611();
                                    }
                                    return;
                                }
                                Globals.Minecraft.options.keyUse.method_23481((boolean)(3 & 4));
                                v9 = var2_2;
                                v9.boolValue = 5 >> 2;
                                v9.InteractionHand = this;
                                v10 = Globals.Minecraft;
                                if (var5_4 == 0) break block22;
                                var34_19 = v10;
                                var37_20 = var34_19.player;
                                var40_21 = ((LivingEntity)var37_20).method_6030();
                                v7 = var40_21.method_7960();
                            }
                            if (v7) break block23;
                            v10 = Globals.Minecraft;
                            if (var5_4 == 0) break block22;
                            var43_22 = v10;
                            if (((IMixinLocalPlayer)var43_22.player).getUsingItemHand() == this) break block24;
                        }
                        v10 = Globals.Minecraft;
                    }
                    var46_23 = Globals.Minecraft;
                    var51_24 = this;
                    var50_25 = var46_23.player;
                    var49_26 = v10.gameMode;
                    v11 = var6_6 = var49_26.method_2919((Player)var50_25, (InteractionHand)var51_24);
                    if (var5_4 == 0) break block25;
                    if (!(v11 instanceof InteractionResult.class_9860)) break block26;
                    v11 = var6_6;
                }
                if ((var7_13 = (InteractionResult.class_9860)v11).swingSource() == InteractionResult.class_9861.CLIENT) {
                    var54_27 = Globals.Minecraft;
                    var58_28 = this;
                    var57_29 = var54_27.player;
                    var57_29.method_6104((InteractionHand)var58_28);
                }
                Globals.Minecraft.gameRenderer.itemInHandRenderer.method_3215((InteractionHand)this);
            }
            var61_30 = Globals.Minecraft;
            var65_31 = this;
            var64_32 = var61_30.player;
            var64_32.method_6019((InteractionHand)var65_31);
        }
    }

    @Subscribe(priority=-50)
    private void setEventUpdate(EventUpdate object) {
        block23: {
            Object object2;
            block22: {
                int n;
                block21: {
                    int n2;
                    int n3;
                    int n4;
                    long l;
                    block17: {
                        block18: {
                            Object object3;
                            block20: {
                                Object object4;
                                block19: {
                                    block16: {
                                        block15: {
                                            Aura aura;
                                            l = longValue ^ 0x1B53FA40ACBAL;
                                            n4 = AutoEat.getInt_73();
                                            AutoEat autoEat = object3;
                                            object3 = object;
                                            object = autoEat;
                                            if (n4 != 0) break block15;
                                            if (!AutoTotem.autoTotem.isEnabled_1070() && !AutoSurround.autoSurround.isEnabled_1271() && (aura = Aura.aura).getclass_1297() == null) break block16;
                                            Object object5 = object;
                                            ((AutoEat)object5).intValue = -1;
                                            ((AutoEat)object5).intValue_1 = -1;
                                            super.doVoid_611();
                                        }
                                        return;
                                    }
                                    if (Globals.Minecraft.gameMode.method_2920() != GameType.SURVIVAL) {
                                        return;
                                    }
                                    n3 = ((AutoEat)object).boolValue;
                                    if (n4 != 0) break block17;
                                    if (n3 == 0) break block18;
                                    object4 = object;
                                    if (n4 != 0) break block19;
                                    if (((AutoEat)object4).InteractionHand != null) break block20;
                                    object4 = object;
                                }
                                super.doVoid_611();
                                return;
                            }
                            Minecraft class_3102 = Globals.Minecraft;
                            InteractionHand class_12682 = ((AutoEat)object).InteractionHand;
                            LocalPlayer class_7462 = class_3102.player;
                            object3 = ((LivingEntity)class_7462).method_5998(class_12682);
                            Object object6 = object;
                            if (n4 == 0) {
                                Object object7 = object6;
                                Object object8 = object3;
                                if (!((AutoEat)object7).calcBool_73((ItemStack)object8)) {
                                    Object object9 = object;
                                    if (n4 == 0) {
                                        Object object10 = object9;
                                        Object object11 = object3;
                                        if (((AutoEat)object10).calcBool_74((ItemStack)object11)) {
                                            return;
                                        }
                                        object9 = object;
                                    }
                                    super.doVoid_611();
                                    return;
                                }
                                object6 = object;
                            }
                            super.doInt_8(InventoryUtils.hotbarToInvSlot(InventoryUtils.getSelectedHotbarSlot()), ((AutoEat)object).InteractionHand);
                        }
                        n3 = super.getInt_72();
                    }
                    n = n2 = n3;
                    if (n4 != 0) break block21;
                    if (n != -1) {
                        int n5 = n2;
                        long cfr_ignored_0 = 0x76BD8A096C95F619L ^ l;
                        super.doInt_8(n5, n5 < 45 ? net.minecraft.world.InteractionHand.MAIN_HAND : net.minecraft.world.InteractionHand.OFF_HAND);
                        return;
                    }
                    object2 = object;
                    if (n4 != 0) break block22;
                    n = ((AutoEat)object2).boolValue ? 1 : 0;
                }
                if (n == 0) break block23;
                object2 = object;
            }
            super.doVoid_611();
        }
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x3BF204CA344EL;
        return this.enumSetting.getDisplayValue();
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe(stage=Stage.POST)
    private void setEventItemStackLivingEntity(EventItemStackLivingEntity var1_2) {
        block22: {
            block17: {
                block18: {
                    block24: {
                        block23: {
                            block20: {
                                block21: {
                                    block19: {
                                        block16: {
                                            block15: {
                                                block14: {
                                                    block13: {
                                                        var2_3 = AutoEat.longValue ^ 25427883387847L;
                                                        var4_4 = AutoEat.getInt_74();
                                                        v0 = this;
                                                        this = var1_2;
                                                        var1_2 = v0;
                                                        var8_5 = this;
                                                        var11_6 = Globals.Minecraft;
                                                        var15_7 = var11_6.player;
                                                        var14_8 = ((EventItemStackLivingEntity)var8_5).getclass_1309();
                                                        v1 = ((Entity)var14_8).equals((Object)var15_7);
                                                        if (var4_4 == 0) break block13;
                                                        if (!v1) break block14;
                                                        v1 = var1_2.boolValue;
                                                    }
                                                    if (v1) break block15;
                                                }
                                                return;
                                            }
                                            var18_9 = this;
                                            this = ((EventItemStackLivingEntity)var18_9).getclass_1799();
                                            var21_10 = var18_9;
                                            var24_11 = ((EventItemStackLivingEntity)var21_10).getclass_1799();
                                            var5_12 = var24_11.method_7909();
                                            var28_14 = this;
                                            var27_15 = var1_2;
                                            v2 = ((AutoEat)var27_15).calcBool_75((ItemStack)var28_14);
                                            if (var4_4 == 0) break block16;
                                            if (!v2) {
                                                return;
                                            }
                                            v3 = var1_2;
                                            if (var4_4 == 0) break block17;
                                            v2 = (Boolean)v3.booleanSetting_6.getValue();
                                        }
                                        if (!v2) break block18;
                                        if (var1_2.enumSetting.getValue() == HUNGERBOTHMode.HUNGER) ** GOTO lbl-1000
                                        v4 = var5_12;
                                        v5 = net.minecraft.world.item.Items.GOLDEN_APPLE;
                                        if (var4_4 == 0) break block19;
                                        if (v4 == v5) ** GOTO lbl-1000
                                        v4 = var5_12;
                                        v5 = net.minecraft.world.item.Items.ENCHANTED_GOLDEN_APPLE;
                                    }
                                    if (v4 == v5) lbl-1000:
                                    // 2 sources

                                    {
                                        v6 = 1;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        v6 = 0;
                                    }
                                    var0_1 = v6;
                                    var5_13 = var1_2.enumSetting.getValue() != HUNGERBOTHMode.HEALTH ? 3 & 5 : 0;
                                    var31_16 = Globals.Minecraft;
                                    var34_17 = var31_16.player;
                                    cfr_temp_0 = ((LivingEntity)var34_17).method_6032() - 20.0f;
                                    v7 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                    if (var4_4 != 0) {
                                        v7 = v7 >= 0 ? (float)(5 >> 2) : (float)false;
                                    }
                                    var6_18 = v7;
                                    var37_19 = Globals.Minecraft;
                                    var40_20 = var37_19.player;
                                    v8 = ((Player)var40_20).method_7344().method_7586();
                                    2582866699441965106L ^ var2_3;
                                    v9 = 20;
                                    if (var4_4 != 0) {
                                        if (v8 >= v9) {
                                            v8 = 4 ^ 5;
                                        } else {
                                            v8 = 0;
                                            v9 = 1;
                                        }
                                    }
                                    var7_21 = v8;
                                    v10 = var0_1;
                                    if (var4_4 == 0) break block20;
                                    if (v10 == 0) break block21;
                                    v10 = (int)var6_18;
                                    if (var4_4 == 0) break block20;
                                    if (v10 == 0) break block22;
                                }
                                v10 = var5_13;
                            }
                            if (var4_4 == 0) break block23;
                            if (v10 == 0) break block24;
                            v10 = var7_21;
                        }
                        if (v10 == 0) break block22;
                    }
                    super.doVoid_611();
                    return;
                }
                v3 = var1_2;
            }
            super.doVoid_611();
        }
    }

    private float calcFloat_11(ItemStack object) {
        long l = longValue ^ 0x40CFBD897ECBL;
        int n = AutoEat.getInt_74();
        AutoEat autoEat = autoEat2;
        AutoEat autoEat2 = object;
        object = autoEat;
        DataComponentType class_93312 = DataComponents.FOOD;
        AutoEat autoEat3 = autoEat2;
        autoEat2 = (FoodProperties)((DataComponentHolder)autoEat3).method_58694(class_93312);
        Object object2 = autoEat2;
        if (n != 0) {
            if (object2 == null) {
                return -1.0f;
            }
            object2 = autoEat2;
        }
        return (float)object2.nutrition() * autoEat2.saturation();
    }

    public boolean isEnabled_1231() {
        long l = longValue ^ 0x7F04FEAE6F7EL;
        return this.calcBool_76(5 >> 3);
    }

    /*
     * Exception decompiling
     */
    private void doVoid_611() {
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

    public boolean calcBool_76(boolean bl) {
        boolean bl2;
        block6: {
            block7: {
                boolean bl3;
                block4: {
                    block5: {
                        AutoEat autoEat;
                        int n;
                        block2: {
                            boolean bl4;
                            block3: {
                                long l = longValue ^ 0xDDDF25BCA5AL;
                                n = AutoEat.getInt_73();
                                bl4 = bl;
                                autoEat = this;
                                bl2 = autoEat.isToggled();
                                if (n != 0) break block2;
                                if (!bl2) break block3;
                                bl3 = autoEat.boolValue;
                                if (n != 0) break block4;
                                if (bl3) break block5;
                            }
                            bl2 = bl4;
                        }
                        if (n != 0) break block6;
                        if (bl2) break block7;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        bl2 = class_7462.method_6115();
                        if (n != 0) break block6;
                        if (!bl2) break block7;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                        ItemStack class_17992 = ((LivingEntity)ChatTypeDecoration).method_6030();
                        AutoEat autoEat2 = autoEat;
                        bl2 = autoEat2.calcBool_75(class_17992);
                        if (n != 0) break block6;
                        if (!bl2) break block7;
                    }
                    bl3 = true;
                }
                return bl3;
            }
            bl2 = false;
        }
        return bl2;
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x33E2EF23D75DL;
        AutoEat autoEat = this;
        this.boolValue = 3 ^ 3;
        autoEat.InteractionHand = null;
        autoEat.intValue = -1;
        autoEat.intValue_1 = -1;
    }

    public AutoEat() {
        int n;
        block5: {
            Setting[] settingArray;
            AutoEat autoEat;
            block4: {
                long l = longValue ^ 0x3D7FAB4E525CL;
                int n2 = AutoEat.getInt_74();
                long cfr_ignored_0 = 0x54AB8F663FA6D4D0L ^ l;
                long cfr_ignored_1 = 0x65CD44E79188CAA6L ^ l;
                super("AutoEat", "Automatically eat when you are hungry", ModuleCategory.PLAYER);
                AutoEat autoEat2 = this;
                long cfr_ignored_2 = 0x2F24AAB4D5D6C755L ^ l;
                this.enumSetting = new EnumSetting<HUNGERBOTHMode>("Mode", HUNGERBOTHMode.HUNGER);
                AutoEat autoEat3 = this;
                long cfr_ignored_3 = 0x4711FC2D960087E0L ^ l;
                long cfr_ignored_4 = 0x13BFE73B6AC0DE75L ^ l;
                long cfr_ignored_5 = 0x7712FF33766021FFL ^ l;
                autoEat2.numberSetting = new NumberSetting<Integer>("Hunger", 14, 3 ^ 3, 19).clampMax().setVisibility(() -> {
                    long l = longValue ^ 0x84905DB5AEBL;
                    if (this.enumSetting.getValue() != HUNGERBOTHMode.HEALTH) {
                        return 5 >> 2;
                    }
                    return false;
                });
                n = n2;
                AutoEat autoEat4 = this;
                long cfr_ignored_6 = 0x25CC4F685D6EEAD8L ^ l;
                long cfr_ignored_7 = 0x9072391DAD55D03L ^ l;
                long cfr_ignored_8 = 0x7DBA4F587E8C3C3L ^ l;
                this.numberSetting_1 = new NumberSetting<Integer>("Health", 14, 3 & 4, 36).setVisibility(() -> {
                    long l = longValue ^ 0x5AAF7CFADAAAL;
                    if (this.enumSetting.getValue() != HUNGERBOTHMode.HUNGER) {
                        return (2 ^ 3) != 0;
                    }
                    return false;
                });
                AutoEat autoEat5 = this;
                AutoEat autoEat6 = this;
                long cfr_ignored_9 = 0x794F31198E3520E4L ^ l;
                long cfr_ignored_10 = 0x248617BBA2B53C77L ^ l;
                autoEat6.booleanSetting_6 = new BooleanSetting("UntilFull", "Keep eating until health or hunger is completely filled", 3 >> 2);
                AutoEat autoEat7 = this;
                long cfr_ignored_11 = 0xFFFC424FB94D238L ^ l;
                long cfr_ignored_12 = 0x7643C8DBC90CD128L ^ l;
                autoEat5.booleanSetting_4 = new BooleanSetting("Return", "Return to last held item", (4 ^ 5) != 0);
                AutoEat autoEat8 = this;
                long cfr_ignored_13 = 0x210B8C4897BA4EEDL ^ l;
                autoEat7.booleanSetting_9 = new BooleanSetting("Inventory", 5 >> 3);
                AutoEat autoEat9 = this;
                long cfr_ignored_14 = 0x556DB0A4F4039310L ^ l;
                long cfr_ignored_15 = 0x16912514C8FDE6BDL ^ l;
                autoEat5.booleanSetting_2 = new BooleanSetting("Finish", "When consuming food, always finish eating even if you no longer need to", (3 & 4) != 0);
                AutoEat autoEat10 = this;
                long cfr_ignored_16 = 0x4C8E1BC20263C69EL ^ l;
                autoEat5.booleanSetting_3 = new BooleanSetting("Milk", 3 >> 2);
                AutoEat autoEat11 = this;
                long cfr_ignored_17 = 0x268D45CA7E8CA64EL ^ l;
                long cfr_ignored_18 = 0x8EE8A4243C8A2EEL ^ l;
                autoEat5.booleanSetting = new BooleanSetting("GoldenApples", "Use golden apples to refill hunger", 3 >> 2);
                AutoEat autoEat12 = this;
                long cfr_ignored_19 = 0x50550B576498D92EL ^ l;
                long cfr_ignored_20 = 0x25152A8F5E418BD2L ^ l;
                autoEat5.booleanSetting_5 = new BooleanSetting("Burning", "Use enchanted golden apples for fire resistance", (2 & 5) != 0);
                AutoEat autoEat13 = this;
                long cfr_ignored_21 = 0x71BF28FCBB0C9CDL ^ l;
                autoEat5.booleanSetting_1 = new BooleanSetting("Chorus", 3 >> 2).setVisibility(() -> {
                    long l = longValue ^ 0x7F87DB3CB6E9L;
                    if (this.enumSetting.getValue() != HUNGERBOTHMode.HEALTH) {
                        return (4 ^ 5) != 0;
                    }
                    return false;
                });
                AutoEat autoEat14 = this;
                long cfr_ignored_22 = 0x776760E451378036L ^ l;
                this.booleanSetting_8 = new BooleanSetting("Poisonous", (3 & 4) != 0).setVisibility(() -> {
                    long l = longValue ^ 0x370D64C8A630L;
                    if (this.enumSetting.getValue() != HUNGERBOTHMode.HEALTH) {
                        return (2 ^ 3) != 0;
                    }
                    return false;
                });
                AutoEat autoEat15 = this;
                long cfr_ignored_23 = 0x1612BEA1580811D1L ^ l;
                autoEat15.booleanSetting_7 = new BooleanSetting("PauseBaritone", (3 & 5) != 0);
                this.intValue_1 = -1;
                this.intValue = -1;
                AutoEat.autoEat = this;
                long cfr_ignored_24 = 0x2FC51C4CF85D180CL ^ l;
                AutoEat autoEat16 = this;
                JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(autoEat16, "isActive", () -> {
                    long l = longValue ^ 0xC45818D92L;
                    return this.calcBool_76(5 >> 2);
                });
                Setting[] settingArray2 = new Setting[4 ^ 5];
                settingArray2[3 & 4] = this.booleanSetting_5;
                this.booleanSetting.addSubSettings(settingArray2);
                autoEat = this;
                long cfr_ignored_25 = 0x399C9C30F3AD5B6AL ^ l;
                Setting[] settingArray3 = new Setting[11];
                settingArray3[3 & 4] = this.enumSetting;
                settingArray3[3 >> 1] = this.numberSetting;
                settingArray3[2] = this.numberSetting_1;
                settingArray3[3] = this.booleanSetting_6;
                settingArray3[4] = this.booleanSetting_4;
                settingArray3[5] = this.booleanSetting_9;
                long cfr_ignored_26 = 0x4CBA20847210F7C9L ^ l;
                settingArray3[6] = this.booleanSetting_2;
                long cfr_ignored_27 = 0x511AEACB7E71C640L ^ l;
                settingArray3[7] = this.booleanSetting_3;
                long cfr_ignored_28 = 0x5ECC5929511D53ACL ^ l;
                settingArray3[8] = this.booleanSetting;
                long cfr_ignored_29 = 0x4DCB6690A8D78249L ^ l;
                settingArray3[9] = this.booleanSetting_1;
                settingArray = settingArray3;
                long cfr_ignored_30 = 0x3F4E64655148DAC0L ^ l;
                settingArray3[10] = this.booleanSetting_8;
                if (n == 0) break block4;
                autoEat.registerSettings(settingArray);
                if (!JsonConfigurationUtil.CONST_4222) break block5;
                autoEat = this;
                Setting[] settingArray4 = new Setting[4 ^ 5];
                settingArray = settingArray4;
                settingArray4[3 ^ 3] = this.booleanSetting_7;
            }
            autoEat.registerSettings(settingArray);
        }
        if (n == 0) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x1C4E1100D27CL;
        this.doVoid_611();
    }

    public static void setInt_24(int n) {
        intValue_2 = n;
    }

    public static int getInt_73() {
        return intValue_2;
    }

    public static int getInt_74() {
        int n = AutoEat.getInt_73();
        if (n == 0) {
            return 107;
        }
        return 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoEat.longValue = VectorUtil.calcUtil3_2(587477835925064419L, 9072143441564099579L, MethodHandles.lookup().lookupClass()).calcLong_10(155700277052475L);
                        var20 = AutoEat.longValue ^ 4603809736100L;
                        AutoEat.listOfObject = new Object[216];
                        AutoEat.listOfString_2 = new String[216];
                        AutoEat.doVoid_612();
                        AutoEat.map = new HashMap<K, V>(13);
                        AutoEat.setInt_24(0);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[21];
                        var16_4 = 0;
                        var15_5 = "3\u00d5\u00bd\u0013\u0081\n\u00cd\u008b\u008cM\u0090\u00a4\u000e\u00c8z\u00ba\u00b5\u00e0\u00b2\u0095t\u00e0#\u00cb\u00da\u00aeR.\u00b9\u0093@\u00cd\u0095\u0092\u00d8p\u0095\u00daHt?tc\u00fc.Y<\u00f2\u0015\u00ba\u00c1\u009fP\n_[\f]\u0090.)\u00c2\u00a4\u007f\u00f4,\u00d0\u0083t]\u00c58 m\u008b\u0089\u0081\u00b3\u00ca\u00c6F\u00af\u0080\u00b5e\u00e3\u0080\u00e8\u00da1\u00cfa\u00fa\u00fc3\u00c99\u00e7\u00c8\u00efz^-o_P\u00b8\u00fa\u00f0\u00dd\u00e4o\u001e\u00b3\u00d9\u00ea\u001f\u0099y\u00d9\u009d\u00cf:s\u009fq\u0087\u00f4G(W\u00c0\u00f7\u0091\u00fe\u00bf\u00f0\u00e1\u00e1\u000e6\u00f9kU\u00dd\u00c5\u00ae\u00ea\u00fd\u00c0\u00f2Lv\u00b2\u0088\u00eb\u00fd\u00fa.\u0006\u00ce\u00b0\u0099\u00dfmo\u00e9\u00b0\u00af@S\u009e0\u00c2j\u0084\u00e1;\u0086\u00e4\u009c\u00c6\u00d6\u00a2G\u00f3p\u00db;\u00ac3a\u00dd\u00f0D\u0014\u00e1\u0087[4\u00e1\u00a1\u00a3\u00e3\u00e8\u008d\u00a0\u008cAX0.J\u00f2\u0087\u00bb\u00bd\u00dd\n\u00e7V\u00c5\u00fe\u00ed\u00e4;}\u00bbh\u00a0\u00a9\u00cb\u00ef\u00d4\u0094\u000eH\u00e5\r[o\u00e1\u00aaL\u009a\u00f2\u00d7\u0090\u007f\u00f8\u0007\u00cc;\u00cb\u00ab\u0092\u00ab\u00d0\u008d\u00c3\u00cf\u00b7\u00910\n\r@\u0095\u00f2\u0087\u00cdJ\u00d4\u00ac2\u0015\u0010V\u00adr\u0014\u008b?t\u008eG\f#l\t\u0086-;\u00a3\u0005\u00dck>S\u0010n\u00e0@\u00bdv\u00a2\u00c6ev\u00dcM '\u00f4\u001f\u00ac8\u001eb^\u00c1\u009a\u00bc\u00fa^\u00b4\u008b\u00c2\u00ba@y\u0011\u00e5\u009c{\u00f0\u0094\u00f0:\u0015^\u00bbJ`/\u00f2`\u007f\u0090\u00d0W$\u00b8$*\u001dm\"\u0013\u009be\u0087\u0096\u001b\u000e\u00d3\u00e4\u00c0\u00cd\u00ce\u00b9uD \u00cfW\u00b1\u00c6\u00f6\bXxa\u00b6Ql&X\u00ccB\u009f\u00dd\u00c6g`~\u0086\u009b\u0001e^s\u000e\u000f\u00e8u\u0010j\u009d\u009c}\u0014\u00e9\u0099{\u00e8\u00d4\u00c0'5\u00e0w\u00cd\u0010\u0011\u00e0\u00a8\u00ae\u001f%\u00c2\u00d1\u0099\u00a4\u00adM\u0018\u0007\u00b6G\u0010\u00ce\u0015>\u00de\u000f|\u00da#{\u00bb\u008a\u00c1L\u00bc\u001d\u0004 \u00a0\u001e\u00f2\u001e\u0018\u00d1\u0004=\t\u00ce\u00db\u00db\u00fd\u0083\u009e\u001f\u0081\u001a17\u00be\u0018\u0099\u001d'\u00d4={s\u00f2\u00ab> \u0001t\u00ca,ON!d9M\u00d7\u00a4z$\u0002\u000b\u00a4\u0013[\r\t\u00d9\u00d1\u0097VQ\u0007\r7\u0086\"\u000f q\u009d\u008a\u00f7\u000f=\u00f6\u00ed\u00c9\u000f\u00cd\u00bf\u00c4\u00fb\u00147\u00e8\u00935\u007f\u00d5\u0011\u00bd\u00ab\u00a2\rDz\u009ab\u00cc\u008d@\u00cb\u00b5b7\u0006y\u0001E\u0085\u007f\u00f0_|\u00b4(\u00d9\u009b#A\u00e8x\u00ae\ng{\u00b54V`\u009bI&\u009f\u0014\u0097\u00d2\u00c0E\u00da\u000bv\u0012B\u00a9\u00e4\u00bb\\1\u00a5tY\u00ae\u00805R\u00e62\r\u00b4\u00ef\u009ee\u0096,\u0010[\u0004\u00bf\u00ce\u00ee\u00cb6N\u0011s\u00bf\u0082O\u009eO\u00e2Xd\\\u00a4\f\u009f\u0081\u00b3v\u0097\u00d0\u00bf\u008e\u00b2<KQ\u00e9\u00d4|kevy\u000b\u00aeg\u0094\u0004\u0006%|\u00ab\u0018\u0017\u001f\u00a6H\u00fb\u001f\u00a4:\u00ff\u008c\u000f\r=\u00e7y\u00b3M\u0010\u00b4\u00e2#W\u00f4\u00ef\u00a94\u00e5\u00d7p\u00e45+\u00f8\u008a\u008d#e\u00d9h\u00da\u0086?\u00b4S\u00c9(\u001f\u0006\u00cbl_\u00e1\u00caJc\u0010\u00df\"g\u000f\u001fb\u001f\u00c0\u00a0R;a\u00b8\u00f4O\u00b1\u0010\u0011WxG\u0003\u001e\u009b\u009e\u0097\u00ef\u0097\u00c8\u008d\u00fc\u009aJ\u0018sR\u00ef2\u00c1\u000f\u00e7\u00c9\u00e9\u00c8.\u008b\"\u00ee\u0000\u00b9\"u\u00c1\u0012\u00a6f\u00ed\u009b";
                        var17_6 = "3\u00d5\u00bd\u0013\u0081\n\u00cd\u008b\u008cM\u0090\u00a4\u000e\u00c8z\u00ba\u00b5\u00e0\u00b2\u0095t\u00e0#\u00cb\u00da\u00aeR.\u00b9\u0093@\u00cd\u0095\u0092\u00d8p\u0095\u00daHt?tc\u00fc.Y<\u00f2\u0015\u00ba\u00c1\u009fP\n_[\f]\u0090.)\u00c2\u00a4\u007f\u00f4,\u00d0\u0083t]\u00c58 m\u008b\u0089\u0081\u00b3\u00ca\u00c6F\u00af\u0080\u00b5e\u00e3\u0080\u00e8\u00da1\u00cfa\u00fa\u00fc3\u00c99\u00e7\u00c8\u00efz^-o_P\u00b8\u00fa\u00f0\u00dd\u00e4o\u001e\u00b3\u00d9\u00ea\u001f\u0099y\u00d9\u009d\u00cf:s\u009fq\u0087\u00f4G(W\u00c0\u00f7\u0091\u00fe\u00bf\u00f0\u00e1\u00e1\u000e6\u00f9kU\u00dd\u00c5\u00ae\u00ea\u00fd\u00c0\u00f2Lv\u00b2\u0088\u00eb\u00fd\u00fa.\u0006\u00ce\u00b0\u0099\u00dfmo\u00e9\u00b0\u00af@S\u009e0\u00c2j\u0084\u00e1;\u0086\u00e4\u009c\u00c6\u00d6\u00a2G\u00f3p\u00db;\u00ac3a\u00dd\u00f0D\u0014\u00e1\u0087[4\u00e1\u00a1\u00a3\u00e3\u00e8\u008d\u00a0\u008cAX0.J\u00f2\u0087\u00bb\u00bd\u00dd\n\u00e7V\u00c5\u00fe\u00ed\u00e4;}\u00bbh\u00a0\u00a9\u00cb\u00ef\u00d4\u0094\u000eH\u00e5\r[o\u00e1\u00aaL\u009a\u00f2\u00d7\u0090\u007f\u00f8\u0007\u00cc;\u00cb\u00ab\u0092\u00ab\u00d0\u008d\u00c3\u00cf\u00b7\u00910\n\r@\u0095\u00f2\u0087\u00cdJ\u00d4\u00ac2\u0015\u0010V\u00adr\u0014\u008b?t\u008eG\f#l\t\u0086-;\u00a3\u0005\u00dck>S\u0010n\u00e0@\u00bdv\u00a2\u00c6ev\u00dcM '\u00f4\u001f\u00ac8\u001eb^\u00c1\u009a\u00bc\u00fa^\u00b4\u008b\u00c2\u00ba@y\u0011\u00e5\u009c{\u00f0\u0094\u00f0:\u0015^\u00bbJ`/\u00f2`\u007f\u0090\u00d0W$\u00b8$*\u001dm\"\u0013\u009be\u0087\u0096\u001b\u000e\u00d3\u00e4\u00c0\u00cd\u00ce\u00b9uD \u00cfW\u00b1\u00c6\u00f6\bXxa\u00b6Ql&X\u00ccB\u009f\u00dd\u00c6g`~\u0086\u009b\u0001e^s\u000e\u000f\u00e8u\u0010j\u009d\u009c}\u0014\u00e9\u0099{\u00e8\u00d4\u00c0'5\u00e0w\u00cd\u0010\u0011\u00e0\u00a8\u00ae\u001f%\u00c2\u00d1\u0099\u00a4\u00adM\u0018\u0007\u00b6G\u0010\u00ce\u0015>\u00de\u000f|\u00da#{\u00bb\u008a\u00c1L\u00bc\u001d\u0004 \u00a0\u001e\u00f2\u001e\u0018\u00d1\u0004=\t\u00ce\u00db\u00db\u00fd\u0083\u009e\u001f\u0081\u001a17\u00be\u0018\u0099\u001d'\u00d4={s\u00f2\u00ab> \u0001t\u00ca,ON!d9M\u00d7\u00a4z$\u0002\u000b\u00a4\u0013[\r\t\u00d9\u00d1\u0097VQ\u0007\r7\u0086\"\u000f q\u009d\u008a\u00f7\u000f=\u00f6\u00ed\u00c9\u000f\u00cd\u00bf\u00c4\u00fb\u00147\u00e8\u00935\u007f\u00d5\u0011\u00bd\u00ab\u00a2\rDz\u009ab\u00cc\u008d@\u00cb\u00b5b7\u0006y\u0001E\u0085\u007f\u00f0_|\u00b4(\u00d9\u009b#A\u00e8x\u00ae\ng{\u00b54V`\u009bI&\u009f\u0014\u0097\u00d2\u00c0E\u00da\u000bv\u0012B\u00a9\u00e4\u00bb\\1\u00a5tY\u00ae\u00805R\u00e62\r\u00b4\u00ef\u009ee\u0096,\u0010[\u0004\u00bf\u00ce\u00ee\u00cb6N\u0011s\u00bf\u0082O\u009eO\u00e2Xd\\\u00a4\f\u009f\u0081\u00b3v\u0097\u00d0\u00bf\u008e\u00b2<KQ\u00e9\u00d4|kevy\u000b\u00aeg\u0094\u0004\u0006%|\u00ab\u0018\u0017\u001f\u00a6H\u00fb\u001f\u00a4:\u00ff\u008c\u000f\r=\u00e7y\u00b3M\u0010\u00b4\u00e2#W\u00f4\u00ef\u00a94\u00e5\u00d7p\u00e45+\u00f8\u008a\u008d#e\u00d9h\u00da\u0086?\u00b4S\u00c9(\u001f\u0006\u00cbl_\u00e1\u00caJc\u0010\u00df\"g\u000f\u001fb\u001f\u00c0\u00a0R;a\u00b8\u00f4O\u00b1\u0010\u0011WxG\u0003\u001e\u009b\u009e\u0097\u00ef\u0097\u00c8\u008d\u00fc\u009aJ\u0018sR\u00ef2\u00c1\u000f\u00e7\u00c9\u00e9\u00c8.\u008b\"\u00ee\u0000\u00b9\"u\u00c1\u0012\u00a6f\u00ed\u009b".length();
                        var14_7 = 72;
                        var13_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AutoEat.calcString_514(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00f0?\u00e3&E\u00e6\u001cm\u00c22\u009a}C\u00ac/r\u0010\u008b9\u00e8\u0094H|\u00d9\u00ca){\u00c0\u0099\u00b3Pbc";
                            var17_6 = "\u00f0?\u00e3&E\u00e6\u001cm\u00c22\u009a}C\u00ac/r\u0010\u008b9\u00e8\u0094H|\u00d9\u00ca){\u00c0\u0099\u00b3Pbc".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl38:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AutoEat.calcString_514(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                AutoEat.listOfString = var18_3;
                AutoEat.listOfString_1 = new String[21];
                AutoEat.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[16];
                var3_13 = 0;
                var4_14 = "[\u00b0\u00c9\u0089\u00ceb\u00b8\u0096\u00be\u0010:]#\u0087\u0010/\u0015\u00c8\u00d1_\u009ft\u00ee\u00d5z_\u00bdA\u00d3\u00e3\u00fes\u00a9\u00a7H2\b\u00f2R\u00874\u00ac~\u0098m\u0086=hP\u00e6\u00a7\u00f4\u00c3|\u0001\u009b\u0003\u00db\u00dfz\u001a\u0019\u00a1\u0015QV\u0095_\u00c0\u0082G\u00c1\u00b9e\u0086\u0099f\u0014\u001f\u0097\u00fc\u00ef\u00d9P>\u00ed\u00d0\u00fb\u0087\u00cf\u0080\b*\u00a9\u0002T)\u001df\u00b4\u00abhS\u00897\u009b\u00db\u00ec\"g\u00f4\u00e1";
                var5_15 = "[\u00b0\u00c9\u0089\u00ceb\u00b8\u0096\u00be\u0010:]#\u0087\u0010/\u0015\u00c8\u00d1_\u009ft\u00ee\u00d5z_\u00bdA\u00d3\u00e3\u00fes\u00a9\u00a7H2\b\u00f2R\u00874\u00ac~\u0098m\u0086=hP\u00e6\u00a7\u00f4\u00c3|\u0001\u009b\u0003\u00db\u00dfz\u001a\u0019\u00a1\u0015QV\u0095_\u00c0\u0082G\u00c1\u00b9e\u0086\u0099f\u0014\u001f\u0097\u00fc\u00ef\u00d9P>\u00ed\u00d0\u00fb\u0087\u00cf\u0080\b*\u00a9\u0002T)\u001df\u00b4\u00abhS\u00897\u009b\u00db\u00ec\"g\u00f4\u00e1".length();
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
lbl82:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "/Rx\u00c6\u00c9\u008e5\u00e7\u001f\u00cb\u00d3\u0090\u00151\u0004\u0098";
                    var5_15 = "/Rx\u00c6\u00c9\u008e5\u00e7\u001f\u00cb\u00d3\u0090\u00151\u0004\u0098".length();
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
lbl95:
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
lbl108:
                // 1 sources

                ** continue;
            }
        }
        AutoEat.listOfLong = var6_12;
        AutoEat.listOfInteger = new Integer[16];
        AutoEat.listOfString[1] = "q\u0092\u0090\u00ba>\u00eama\u00df\u00af(\u009bFN\u009c\u00b0";
        AutoEat.listOfString[8] = "\u00b2\u00f7\u00ec\u009d\\\u00899\u00ae";
        AutoEat.listOfString[9] = "N\"An^\u00a3L\u00dd";
        AutoEat.listOfString[14] = "\u0095{A\u00c7\u0084\u00e2N=";
        AutoEat.listOfString[19] = "G|\u00bdI\u00bf\u00b4)X";
        AutoEat.listOfString_2[8] = "java/lang/Void";
        AutoEat.listOfString_2[10] = "java/lang/Integer";
        AutoEat.listOfString_2[12] = "java/lang/Boolean";
        AutoEat.listOfString_2[14] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_281(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_514(byte[] byArray) {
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

    private static String calcString_515(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x690;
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
            AutoEat.listOfString_1[n2] = AutoEat.calcString_514(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_720(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoEat.calcString_515(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_810(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_724(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7B65;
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
            AutoEat.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_725(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoEat.calcInt_724(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_811(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_726(long l, long l2) {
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
            case 0 -> 28;
            case 1 -> 42;
            case 2 -> 62;
            case 3 -> 55;
            case 4 -> 51;
            case 5 -> 11;
            case 6 -> 13;
            case 7 -> 25;
            case 8 -> 2;
            case 9 -> 58;
            case 10 -> 18;
            case 11 -> 17;
            case 12 -> 1;
            case 13 -> 38;
            case 14 -> 35;
            case 15 -> 54;
            case 16 -> 7;
            case 17 -> 0;
            case 18 -> 24;
            case 19 -> 9;
            case 20 -> 3;
            case 21 -> 8;
            case 22 -> 19;
            case 23 -> 23;
            case 24 -> 33;
            case 25 -> 32;
            case 26 -> 41;
            case 27 -> 36;
            case 28 -> 16;
            case 29 -> 6;
            case 30 -> 30;
            case 31 -> 14;
            case 32 -> 48;
            case 33 -> 22;
            case 34 -> 57;
            case 35 -> 52;
            case 36 -> 31;
            case 37 -> 56;
            case 38 -> 50;
            case 39 -> 27;
            case 40 -> 10;
            case 41 -> 26;
            case 42 -> 63;
            case 43 -> 49;
            case 44 -> 46;
            case 45 -> 12;
            case 46 -> 39;
            case 47 -> 37;
            case 48 -> 15;
            case 49 -> 60;
            case 50 -> 21;
            case 51 -> 20;
            case 52 -> 29;
            case 53 -> 53;
            case 54 -> 47;
            case 55 -> 4;
            case 56 -> 5;
            case 57 -> 45;
            case 58 -> 61;
            case 59 -> 44;
            case 60 -> 40;
            case 61 -> 34;
            case 62 -> 59;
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
        AutoEat.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_612() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0018j\u0004wf\u001d\u0004p\u0006+|\t\u0014sM:x\u0001\u0012v\u0017w}\u0005\u0007tM\u0241";
        objectArray[1] = "\u00130%\u0014'\u0010\u001302H+\u001f\t{2V+\n\u000e\n`\u000f{";
        objectArray[2] = "~_m\tP[bEoUJOrF$DNGtC~\tKCaA$\u027f";
        objectArray[3] = "SC/q4MOY--.Y_Zf<)JY\u001f;:2LU_/q\u0015]HE!1!";
        objectArray[4] = "\u001e\u000f-:H9\u0015\u0000<u)7\u001e\u000b8/";
        objectArray[5] = "{~Q\u0000asgdS\\{gwg\u0018M|tq\"EKgr}bQ\u0000VhaaeKgr}bQ";
        objectArray[6] = "\u001e\u0005D\u0011\tN\u0002\u001fFM\u0013Z\u0012\u001c\r\\\u0017R\u0014\u0019W\u0011\u0012V\u0001\u001b\rZ\r^\u001f\u0003P\u0011\u001cZ\u001c\u0012\r\u015c";
        objectArray[7] = "sR;I\u0018usR,\u0015\u0014zi\u0019,\u000b\u0014onh~PL%";
        objectArray[8] = Void.TYPE;
        AutoEat.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "[R~1[\u0003[RimW\fA\u0019isW\u0019Fh;(\u0006X";
        objectArray[10] = Integer.TYPE;
        AutoEat.listOfString_2[10] = "java/lang/Integer";
        objectArray[11] = "{tR\u00195mgnPE/ywm\u001bT(jq(FR3l}hR\u0019\u0005w{jPV)KqrA^)\u007f";
        objectArray[12] = Boolean.TYPE;
        AutoEat.listOfString_2[12] = "java/lang/Boolean";
        objectArray[13] = "\u0015)y}|0\u0015)n!p?\u000fbn?p*\b\u0013:g'";
        objectArray[14] = Float.TYPE;
        AutoEat.listOfString_2[14] = "java/lang/Float";
        objectArray[15] = "\u0012}}9 ^\u0012}je,Q\b6j{,D\u000fG:&}";
        objectArray[16] = "X=or4AX=x.8NBvx08[E\u0007*oi\u0011";
        objectArray[17] = "\u001d/SHC5\u0016 B\u0007/6\u0018\"@H\u0003";
        objectArray[18] = "O27\bMCO2 TALUy JAYR\br\u001e\u0010\u0018";
        objectArray[19] = "~>\u0006\u0015 y~>\u0011I,vdu\u0011W,cc\u0004C\ft\"";
        objectArray[20] = "\"i]`~\u0016>s_<d\u0002.p\u0014-`\n(uN`m\u0013$5}\"c\u0001,wI";
        objectArray[21] = "\u0006+\u00167\u0004!\r$\u0007xy9\u001e#\u000e1";
        objectArray[22] = "\u007f3NQ\u0012\u000bt<_\u001ez\u000bz3L";
        objectArray[23] = "*\f\u000e~h9*\f\u0019\"d60G\u0019<d#76Kg5c";
        objectArray[24] = "V>p\u0005\u00152V>gY\u0019=LugG\u0019(K\u00045\u001cJh";
        objectArray[25] = "`\rz \u0016h|\u0017x|\f|l\u00143m\btj\u0011i \u0005mfQhz\rq|QT`\u0012xa\u000br|\u001dH{\u0016q}";
        objectArray[26] = "\u0000B};\u0011k\u001cX\u007fg\u000b\u007f\f[4v\u000fw\n^n;\u0002n\u0006\u001eoa\nr\u001c\u001eYz\rj\u000eYtp\u0011K\u001bYvf";
        objectArray[27] = "2 C\u0013a&2 TOm)(kTQm</\u001a\u0006\u000f:w";
        objectArray[28] = ">%\u001b=\u0012\u0017\"?\u0019a\b\u00032<Rp\f\u000b49\b=\u0001\u00128y\u001dp\u0003\u0007\"$\u0013a\u0013L49\bz\u0014\u001b\u007f\u001e1z\u0018\u000b?\u001b\u0013p\u0001\u000e\u0001;\u001dj\u0005\u0010";
        objectArray[29] = "\u001eT9\u00130#\u001eT.O<,\u0004\u001f.Q<9\u0003nz\bj";
        objectArray[30] = "(`\u001dfXG(`\n:TH2+\n$T]5Z^}\f";
        objectArray[31] = "2lEr\u0007Q2lR.\u000b^('R0\u000bK/V\u0007o\\";
        objectArray[32] = "p\u000bn9\n\u0013p\u000bye\u0006\u001cj@y{\u0006\tm1+!RM";
        objectArray[33] = ",r\u00117P ,r\u0006k\\/69\u0006u\\:1HT+\u000bp";
        objectArray[34] = "\r()\u0013ae\r(>Omj\u0017c>Qm\u007f\u0010\u0012l\u000f:5G.1\\\u007f\u007f<te\u000b<";
        objectArray[35] = "-q\u000fY\bN-q\u0018\u0005\u0004A7:\u0018\u001b\u0004T0KJES\u001egw\u0017\u0016\u0016T\u001c-CAT";
        objectArray[36] = "50umt\u000350b1x\f/{b/x\u0019(\n2r,";
        objectArray[37] = "\u000bi\u0015\u0005R\u001d\u000bi\u0002Y^\u0012\u0011\"\u0002G^\u0007\u0016SR\u001b\u000b";
        objectArray[38] = "X\t\f\u000fN\u0018F\u0001\u0016@\u0003\u0002\\\u000b\u000f\u001c\u0012\b\\\u001cT\u000f\u0014\u0002_\u0001\u0019@!\u0019]\u0005\u0013\r)\u0003F\r\u001d\u000b\u0012";
        objectArray[39] = "YNJA*zRA[\u000eMxGJ[Ev";
        objectArray[40] = "\u0015&M$CN\u000b.Wk\u000eT\u0011$N7\u001f^\u00113\u0015$\u0019T\u0012.Xk,O\u0010*R&?^\u0019\"I \u0003X\u001a";
        objectArray[41] = "+\u0013.tbn5\u001b4;*n/\u0011,|#uo\"*p(r\"\u0013,p";
        objectArray[42] = "S\\9<;\u0018MT#sV\u0002TM./t\u0019VO";
        objectArray[43] = "2[\n7~t.A\bkd`>BCz`h8G\u00197el-EC\u022b";
        objectArray[44] = "/Q\u0016?C#3K\u0014cY7#H_r]?%M\u0005?X;0O_\u01e1";
        objectArray[45] = "%Y\u0014\u0007nT%Y\u0003[b[?\u0012\u0003EbN8cQ\u001b:\n";
        objectArray[46] = "v\\hGU\u0012v\\\u007f\u001bY\u001dl\u0017\u007f\u0005Y\bkf-P\u000bO";
        objectArray[47] = "R\u000f1Vt\u0003N\u00153\nn\u0017^\u0016x\u001bj\u001fX\u0013\"Vo\u001bM\u0011x\u01d5";
        objectArray[48] = "\u001aimfA>\u0004aw)\t>\u001ekon\u0000%^JrA\u001a%\u0013|rh\u0001";
        objectArray[49] = "\u000bpydRs\u000bpn8^|\u0011;n&^i\u0016J4y\f+";
        objectArray[50] = "\u0002\u0016@\r\"\u0002\u0002\u0016WQ.\r\u0018]WO.\u0018\u001f,\r\u0010|_";
        objectArray[51] = "@3re\bj@3e9\u0004eZxe'\u0004p]\t2zR7";
        objectArray[52] = "t:QA\u00018h S\u001d\u001b,x#\u0018\f\u001f$~&BA\u0012=rfP\n\u00129n:SA\u001e\"\u007f=Z\n]\u0019t/Q\u0003\u0016,y$S\"\u001c)n$S";
        objectArray[53] = ",x\tr\u000e\u00190b\u000b.\u0014\r a@?\u0013\u001e&$\u000b*\u0019\u00027$\u001a%\f\tmO\u00189\u0012\u0018\u0000k\u0000?\u0019\u0000/k\f0\u0019";
        objectArray[54] = "A[wj'khbkp%7rv{sn&ue}63 ncqv'kIrll)+},";
        objectArray[55] = "7\u000b\u0012yP4+\u0011\u0010%J ;\u0012[4N(=\u0017\u0001yK,(\u0015[\u03df";
        objectArray[56] = "Z)(uOyF3*)UmV0a8R~Pu<>Ix\\5(usyX9*)niA/&5Z";
        objectArray[57] = "\u001aRX:cd\u0004ZBu+d\u001ePZ2\"\u007f^qA4!t\u0011]}.=a\u001cZK)";
        objectArray[58] = "\u0010:z\u001c+F\f x@1R\u001c#3Q5Z\u001a&i\u001c8C\u0016f{W8G\n:x\u001c4\\\u001b=qWw~\u0010,h^<";
        objectArray[59] = "eo-fN\u007fLV1|L#VB!\u007f\u00072QQ':Z4JW+zN\u007fmF6`@?Y\u0018";
        objectArray[60] = "?[H\u000e?\u0005#AJR%\u00113B\u0001C!\u00195G[\u000e\u0412";
        objectArray[61] = "T\";%PqH89yJeX;rhNm^>(%KiK<r\u01a3";
        objectArray[62] = "Kmp49GWwrh#SGt9y'[Aqc4*BM1q\u007f*FQmr4&]@j{\u007fe\u007fK{bv.qEkr}$@]";
        objectArray[63] = "\u007fntPjqctv\fpesw=\u001dtmurgPyty2`\u0007kpuq=7^mupw,}cyog\fa Q\u007fp\u001bkw\u007fn";
        objectArray[64] = ">\u0005x0\f\u0003\"\u001fzl\u0016\u00172\u001c1}\u0012\u001f4\u0019k0\u001f\u00068Ym{\u0010\u00124\u00051Z\f\u0017&:pz\u001b";
        objectArray[65] = "\u0019T\t\u0018\u0005T\u0007\\\u0013WgH\u0000A";
        objectArray[66] = "F\u0019K[b~X\u0011Q\u0014\u0005\u007fI\n\\N#y";
        objectArray[67] = "o\rn.?dd\u0002\u007fa\\iq\u0004";
        objectArray[68] = "e9\u001bLL8e9\f\u0010@7\u007fr\f\u000e@\"x\u0003^P\u0018`";
        objectArray[69] = "\u001c\tX@o-\u001c\tO\u001cc\"\u0006BO\u0002c7\u00013\u001aV:t";
        objectArray[70] = "Ki-\u0014JNUa7['TMd>\u0016\u0010RNf";
        objectArray[71] = "_b\u001d2=\u000b_b\nn1\u0004E)\np1\u0011BXX.iQ";
        objectArray[72] = "74\u0000:x?74\u0017ft0-\u007f\u0017xt%*\u000eE&,b";
        objectArray[73] = "\n-\t%@L\n-\u001eyLC\u0010f\u001egLV\u0017\u0017L;\u001c\u0017P";
        objectArray[74] = "T?*\u001e'\u0014T?=B+\u001bNt=\\+\u000eI\u0005o\u0000{N\b";
        objectArray[75] = "|h<\u0006~I=n'\u000f\u0011<@<x\u0005n\u0012!m&\u0007ux";
        objectArray[76] = "%t8a\u0017\u0017sc!\u0001\u05aey#b4:W\u0019v=89";
        objectArray[77] = "f=\u000enwy)2\bq\r-6a\u0011~Z|j5O\u0012bs8o\u000emg1(b";
        objectArray[78] = "\u0015\u0003X\u001eD\\FA_G(Z\u0017\rE@DhAO\u001f\u001e\u0011?E\u0015\u0015\u0019YB\u0006\u0016GX(\u000f\n\u0014\u001dZKU\u001f\tX'";
        objectArray[79] = "^*N\u000e<\u001f\u000e>]\u0012G\nA1\\+#\u0016B#$O#A\u0000)Y\f \u0013AX\u001b\u0014wOO%X\u0017%\u000e>eX\u001e&\u000fOcJ\u0010|q";
        objectArray[80] = "\u000e`u\u0016.sQv2\u0014CuXg\u0016\u0005)GYw1\u0019%sO\u000btE(fO6-\u0004 d]\u000bp\u0004-}Jzv\u0016#'4";
        objectArray[81] = "H\u001b\u001b\u0002'jJ\u0019\u0007\u0000]:J\u0015\u0005\r\nh\u0013A[a>+YI\u001c\b#(\u0016\n";
        objectArray[82] = "Kxx7#9\u0006:#w\u001c\u03ab6v8,$!U,-1a\\";
        objectArray[83] = "iD\u0005\u00003qa\u0002\r\u0001:\u0017(~X\u000e++?GL\u0019o{P\u0013P\u0013oxi\u0007GW?\u0017";
        objectArray[84] = "\u0019P\u0001i\u0003 OG\u0018\t\u055cN\u001fF\r2C.J\u0019\u00011";
        objectArray[85] = "SsWIN\n\u0005dN)\u03c1dS8UJAZ\u0007bDI\u001e";
        objectArray[86] = "'U/C\u0007\bhZ)\\}W{\u00184X\u0011e(\\k\u000e}\u000f)\u0004+U\u001c^w\u00060?";
        objectArray[87] = "oMD,\u0015\u0012?YW0n\u0007bCn5\u0012\u0016fEu6\t\u0000\u000f\u0000JbP\rrCI0\u0011|2C@3\u0010\r4QNin";
        objectArray[88] = "F\u0005\u0006jLc\u0010\u0012\u001f\n\u0547\rFN\u0004iC3\u0012\u0014\u0015j\u001c";
        objectArray[89] = "S$y\u0004[\u001e\\(/\u0012e\u0019_.!\u0015\f\u0015f !\u0005\bs\b9 @\u0018\u0010R,=\u0005e";
        objectArray[90] = "!\r*\u0011:\u001fw\u001a3q\u0545q(\f3Iv\u0012r\u0019.\f";
        objectArray[91] = "\\qmmb[Nu|e]_Uh{~'Y2<\u007fo9USk:r?4\u0003q{s<UT4fu]\u000bV==f HUo|\u0017";
        objectArray[92] = "$!\u0000,:T%<FvSZ%4\u0007@i\u0000z`\u007fp2X-*\u0007t#\u000b~Q";
        objectArray[93] = "\u0017aJp\u001fUXnLoe\nK,Qk\t8\u0018h\b=e\r\u001f3_3\u0005_@!K\fX\u0013H1O}^\u0001Fk1";
        objectArray[94] = "\fO{\u0017O\fC@}\b5SP\u0002`\fYa\u0003G8W5T\u0004\u001dnTU\u0006[\u000fzk\bJS\u001f~\u001a\u000eX]E\u0000";
        objectArray[95] = "\u0018\n\u0000\\DU\u001d\u0005\\\u0015)T\u000e\u001f`_WN\\\u000f\u000b\u0015\u0011U\\c]\u0019GN\u001d\u0012[\u000bI\u0014c";
        objectArray[96] = ",l8d;\\ne>j;>pd:\u001adZ%;-g'Ywz\\%?\u000e+t!f<\\j\u0005c~k\u0000dx }9A\u0015";
        objectArray[97] = "4 \u001c\u00176\u00041/@^[\u0011\"5|\u0014%\u001fp%\u0017^c\u0004pI";
        objectArray[98] = "2\u00101ChVjTkJ{+Sk\u001ayWq\u000b\u0016lJqYvN(\u0010xJ";
        objectArray[99] = "e)`A=Zlx`^n!9.eB1M\u000b~$\u001dm!l3|\u001a+B6&a_V";
        objectArray[100] = "*3LV\u0010`{mNMzdzpLN\u0016V*3\u001c\u0013D\u0001fm@I\u00170~q\u0016\u0013z1gi\u0014T\u0019krtQ)";
        objectArray[101] = "LEgzs\u0018\u0003Jae\tG\u0010\b|aeuCL'<\t\u0013\u0001\fxghDD\u0011~\u0006";
        objectArray[102] = "\u0000X\u0002\t\u0019y\u000fTT\u001f'j\u0002QC\u0018`zk\u0005N\u0010\u001fi\b_[\rZ\u0014\u0000X\u0002\t\u0019y\u000fTT\u001f'";
        objectArray[103] = "k}~w%]=jg\u0017\u056b3mkr,eS84~/";
        objectArray[104] = "c$\u00173Qw1{\u0005'ny`p\u001019*1%D]\f.bsK=^qpg";
        objectArray[105] = "aUC_\u0011leD\u0010\fjzgYN\\=)<\b\u0010\u000fjsg]EK\u0012wv\u000e\u0016";
        objectArray[106] = "\u0002b*98?\u0002k&1W>\bt(l\u0000`R's\u0000;3\u0011s<eh0\u0000$";
        objectArray[107] = "uX\u001a\u001f1Yn\u0018Z\u001f\n\u02a7\u0005R\u0011D2\\f\b\u0004Yw!";
        objectArray[108] = "YvK\u0014u@\r,Z\u0017*~\u001b!I)*\u0005\u0001&T\u0013*\u0002\u0011L\fL4F\u001as\u0005\u000bv\u0002\fL\fM5\u001d^rX\u0017$\u001e\u0001L";
        objectArray[109] = "ZK\u0018X4~\u001eK\u0000Z~\u0015\u03abvP\u001e~nX\u001d\u0014\u001efl\u0012";
        objectArray[110] = "g:,\u0006M+1-5f\u048aEa, ]\r%4s,^";
        objectArray[111] = "|B\"~\u0015:3M$aoe \u000f9e\u0003WsKd3o9&\u0019$yWd&\teao0=\u0016a\u007f\fj(\u000b$\u0002";
        objectArray[112] = "]h\u001dG\u0019fMl\u0002\u0015fvFn\u001d\u0017\u001cp!1\u001b\u001fYqJ{]\u0004Y\u001d\u001bu\u0004A\nvQ3\u001fAf\"E;[\u000f\u001baFi\u001a~";
        objectArray[113] = "?|\f\u0001\u001d\u00059*\u001fBL<*L\r\u001d]\u0000iu\u0019\n\u0019P\u0006!\u0005\u0000\u0019S?5\u0012DI<";
        objectArray[114] = "\u001b\u0012vQ\u000f~D[x\u0003pn\u0015WL\u0014\u0011g\u0017jm\u0002\u0015A\u0011M}o\u00128\u001bE.\u000f@g\tQ\u0011";
        objectArray[115] = "Kevf#[Nbe'QK\u001dgVx*\\\u0014rkG8@\rv\u001at4\\Lt#`#\u0018\u001c\u001b";
        objectArray[116] = ">dq\u0015\u0017chshu\u04a2\r8q=KWp{ro\n";
        objectArray[117] = "0c~22e0jr:]d:u|g\n:b&\"\u000b1i#rhnbj2%";
        objectArray[118] = "(H\u001dZ@\u007f0C\u0002A0{8B\u0003Ug(a\u0017X\u00040d8C\u0007T\u0001|$\u0015]";
        objectArray[119] = "EzZ(\u0004S\u0019uJ?Cj\u001a&Q2;P\u0002*\u001e\"P\u001aD1\u001eN";
        objectArray[120] = "0Q\f!ij`E\u001f=\u0012j1E\n\u001eni5c\u0001#xm*#\n<jn FY?{9P\u001c\u0002o,u-_\u0001=m\u0004";
        objectArray[121] = "\u0001w;\u001c[\u0018W`\"|\u0579v\u0007bwB\u001b\u000bDa%\u0003j";
        objectArray[122] = "!4e@\u0004F`z0\u00144\u03fe\\;f\u0014JBf!!\u0012_%";
        objectArray[123] = "S\u007f/398\u0011v)=9Z\u000f\u007f;Mf>Z(:0%=\biKr=jTg61>8\u0015\u0016t)id\u001bk7*;%j";
        objectArray[124] = "N|BFO*\u0001sDY5u\u00121Y]YG@v\u0005\u00065.\u0003-W\u0000LvO1B:";
        objectArray[125] = "Z$%\"\u0001\r\u0001dh9I}\u0019uz!\u000b\u0001\u000ebN-\f\u0001\u0002~z;pD^so;M\u001d\u001f{m)p@\u001fvt>\u0001F\rx.@";
        objectArray[126] = "-\u0000fu[\u000fq\u000fvb\u001c6tXfU\tFh1-c\u0001\u000eiRwv\u001cK\u0014";
        objectArray[127] = "}\u0004\u0015?Ts}\r\u00197;rw\u0012\u0017jl,*AH\u0006W\u007fn\u0015\u0003c\u0004|\u007fB";
        objectArray[128] = "j7?4\u0019\u007f%89+c 6z$/\u000f\u0012e>zwct'~ )\u0002#bc&H";
        objectArray[129] = "\u000e\u000b\u00173bcX\u001c\u000eS\u04e9\r\f\u0004\u0007,!r\t\u0003\u0014m";
        objectArray[130] = "\u0006UI(YOTZ\\`G!ZTZq^Mh\u0004\u001b.\b!\u0006RLlB\u0019[R\\-Z!";
        objectArray[131] = "A3\u0012 .r\t6\u0011t@\n%\b2\b\u001aJA3\u0012 .r\t6\u0011t";
        objectArray[132] = "\fN%\u0010\nwDK&Dd\u000fxz\u000e)$O\fN%\u0010\nwDK&D";
        objectArray[133] = "\u000b*]@$s]=D \u0110\u001d\u000b*]@$s]=D";
        objectArray[134] = "\f\u0011\u0011\u0000 eZ\u0006\b`\u0472\u000b\n\u0004]^`vI\u0007\u000f\u001f\u00116I\u000e\f\u001e`0[\u0000V`";
        objectArray[135] = "?/\u0010kY=i8\t\u000b\u0196S9:\\5\u0019.z9\u000et";
        objectArray[136] = "\u0011xyt+g\u0007q{rE0\u000f~'w\u0012oT*~\u001b:5T|-\",<Vz";
        objectArray[137] = "((p9 }x<c%[|%&A*?~#&w+\u001bt40s=\u0000w/&\u001ax?#v+g;<q7Z";
        objectArray[138] = "'$\u001ds\u001372'H$sh/.@r$?pr\u001c\u001e\u0014t \"\\\u007f\u0002cr&";
        objectArray[139] = "}T\u007f6\u0005!&Q,m:5u\u0013slV\u0007\"^)3:/sU|e\u00039zWz\u000b";
        objectArray[140] = "a6\"LRgj?;X*6r!,ZQ[1\"$\u0001F0{d?\u0001*k{9}CI1n$8>";
        objectArray[141] = "z?cg\u0003<+aa|i8*|c\u007f\u0005\nx1= im7e;e\n7\"x~\u0018";
        objectArray[142] = "r3\u001b\u001d\f\u00031zKK\ts*pv\u0011Z\u001c/fFv\u0005\u0003.3W\u0015_\u00163v*";
        objectArray[143] = "KfNM\u0006/Ve\u0001\u000e{#Ee\\\u001b\u0017\u0011\u0013#\u0005A{$\u0011zRC\u001bvNhF|F:FxB\r@(H\"<";
        objectArray[144] = "J8rw3w\u001c/k\u0017\u055c\u0019L.~,sy\u0019qr/";
        objectArray[145] = "m#\u001boEhd7\u001dh85x%\u00183T\u0007/bDd\u0001P%)\u001dlE3\u007f<\u0000)8mi7\u0019*Ik{9CT";
        objectArray[146] = "Tqc@\u007fU\u0002fz \u04e8;Rgo\u001b?[\u00078c\u0018";
        objectArray[147] = "=\u0003Ik&/=\nEcI.7\u0015K>\u001epo@\u0014R%#.\u0012_7v ?E";
        objectArray[148] = "fFrX`+d\u0012e\u0002|R4LoAKig\u001b;9%c8Ro_'b/Tt9";
        objectArray[149] = "I#`AdF\u001f4y!\u008c(Mm|^?I\u001c3~EU\u0019\f*x@4NI7~!";
        objectArray[150] = "0-NZpdf:W:(\n0m\u0003\u0005pib P\u0001A38m\r\u000b\"au>\t:";
        objectArray[151] = "tQ#\u001b#o-DtIQ;x@\u0001\u00147)N]6\u0014Q;%S'\u0002.>gC*yn0%\u00025\u0004-3wCD";
        objectArray[152] = "!E\u00031[?wR\u001aQ\u01d5Q'S\u000fj\u001b1r\f\u0003i";
        objectArray[153] = "Snzb\u001d\u0011\u0017lp)'\u0004@6|\u007f`\u0014)me\"\u0019\u000bT.fpXzSnzb\u001d\u0011\u0017lp)'";
        objectArray[154] = "&\u0007\u0014(G:wY\u00163->vD\u00140A\f&\bJf\u0011[jY\u00187@jrENm-aeYK;F+#BKW";
        objectArray[155] = "(QbN\u000b0wG%Lf0\u007fF\u0004I\u0002\"\u007f:`^\u0007`~Q*\u0018\u001c`\u0012";
        objectArray[156] = "M\u0000C'7>\u001b\u0017ZG\u0142PK\u0015\u000fyw-\b\u0016]8\u0006";
        objectArray[157] = "f'@\"\u000f\u0014s$\u0015uoKn-\u001d#8\u001c0~@O\n\u001ec}F>Q\u001b0&";
        objectArray[158] = "c!4F\u000f88$g\u001d0,kf8\u001c\\\u001e<+aJ0,jtf\tI*eha{Rpetg\u001b\u0000/w`X\u001d]4bh;F\t(?\u001a";
        objectArray[159] = "=CrZC+?Be\\XMe\u000exYO1c\b\u0015\u001a\u00176bM,F\u0018&u\n\u0015";
        objectArray[160] = "e~/\u001ae\u0019$x4\u0013\n\u03c9Y}>\u001exPev7\u0007l(";
        objectArray[161] = "W%7\u0003BT\u001aglC}\u0214*f9M\u0003\u000eO+{\u0016C";
        objectArray[162] = "Lo\u000eAv/\u0013yIC\u001b\u01a4v4FJ#=\u0015nSWf@KxXNe1MjV\u0014\u001b";
        objectArray[163] = "\b\u0001\u0007{\u0004I\u001e\u0006\u001a9v\u001b\u001d\u001a\u0000\u0010LLKExv\n\b\u001e\u001e\u0019!O\u0015\u0018\u007f";
        objectArray[164] = "D\\JaL$\u0017X\u00115\u0015A\u0006\b\\\u0014\u0019'\u0016\bD;\u001d-}UP:H<\u001e\u000fE'\rA@\u0019N>\u000e0F\u000b@dp";
        objectArray[165] = "uu\u0019+-ggsZ\"\u0011gaoavu,2b\u001c5v~s\u0013\\5\u007f}rbZ'q'\f";
        objectArray[166] = "6.Yi\u0015\tf:Jun\u00031;KV\b\u0019;:Op\u0014\u0016V,OjV\u0007f=\tj\u0016gf,V/\u0013\u0004<9KjnW&9\u000bj\r\r3$N\u0017^\u00173dNt\u0004\u0002.!3'\u001e\u0002n!P}\u000b\u001f+\\\u000ek\u0000\u0006(-\by\u000e\\V";
        objectArray[167] = "\t4\u0017\bMg\u0011?\b\u0013=c\u0019>\t\u0007j0CbSW=|\u0019?\r\u0006\fd\u0005iW";
        objectArray[168] = "\u0010rr\u0000\u0010LTrj\u0002Z'\u01b5O:EBKF2{\n\u001aNKO";
        objectArray[169] = "{Y\u0004\u0019W'-N\u001dy\u013aI\u007fT\u0016\u0018\u00188yF\u0018Bf";
        objectArray[170] = ">G\u0005*/\u0002f\u000b\u0019?\u0015\u001emG\u0005#y,?\u0006Uz\u0015Dd\u000b[5h\u0007gY\u001aD";
        objectArray[171] = "\b`R`:2^wK\u0000\u0228\\\u0001aK8v?[tV}\u000blAt\u0016}h6TiS\u0000";
        objectArray[172] = "\u0005gg\"8|Jha=B#Y*|9.\u0011\u000bm'dBvD3$#!,Q.a^r6Qna=(#L+\u001c";
        objectArray[173] = "\u00187\u001b>\u0000TJh\t*?Z\u001bc\u001c<h\tJ7@P]\r\u0019`G0\u000fR\u000bt";
        objectArray[174] = "V\u001ccXz\u001c\t\n$Z\u0017\u03a8lG+S/\u000e\u000f\u001d>Njs";
        objectArray[175] = "^!mQmt\u0011.kN\u0017+\u0002lvJ{\u0019Q(-\u0015\u0017sPpiGv\"\u000err-";
        objectArray[176] = "oN4\u001fi(;\u0014%\u001c6\u0016=\u0010#\u0019/S?\u0004JEmh5Jt\u00117y6\u0015J";
        objectArray[177] = "b=Za\u0016\u00154*C\u0001\u01a6{fsF~M\u001a7-De'K+)\u001e|D\u0011>4[\u0001";
        objectArray[178] = "A%C_t&S#\u0000VH2U?;\u0002,m\u00062FA/?GC";
        objectArray[179] = "O\rEzx5TM\u0005zC\u02e5?G\u0004?}vG\\D\u007f}";
        objectArray[180] = "\u0010&\u0004\u007fqo\u0005%Q(\u00110\u0018,Y~FgF~\u0006\u0012r=\u0003\"G,p?\u001f ";
        objectArray[181] = "j|_}\u0010!\u007fgFqjl|cY\u001cPnp'Iw\u001a(k'%,\u001au)eFv\u000fhl\u0018";
        objectArray[182] = "AV5\nAI\u0017A,j\u0269'G@9Q\u0001G\u0012\u001f5R";
        objectArray[183] = "\u0003@YEisUW@%\u03cc\u001d\u0005VU\u001e)}P\tY\u001d";
        objectArray[184] = "U\f\u0018(\u0011{\u0005\u0018\u000b4juR\u0002\u0018?\u0010IR?\u0014(1qR\u0002ri\u000e%\u000b\u000f\u000f*\rwJ~M2Z+D\u0003\u000e1\bj5";
        objectArray[185] = "T\u00032HZ\u000b\t\u0003\"\tB3\u0006\u000f=Mv\bQYX\u000f_RR\u00043E\u0019IRh";
        objectArray[186] = ";(\u0019\u0003\u0012\u0001t'\u001f\u001ch^ge\u0002\u0018\u0004l7(SOhY3z\f@\b\u000blh\u0018\u007fU\u0004jf\b\u001e\u0004Zh}b";
        objectArray[187] = "\u00168\u0004\u0018\u0010\u0014\u0003;QOpK\u001e2Y\u0019'\u001c@e\u0001uA\u0014\u0004#GO\u000e\u001b\u0002<";
        objectArray[188] = "d` \"Q|+o&=+#8-;9G\u0011omfg\u001bF92#4[#j12c+v%4c#H,0)&^";
        objectArray[189] = ")\u001bI2s(m\u0019CyI\"5[l+->>'\r&y}\"ZN%+<S";
        objectArray[190] = "m^tTPH\"QrK*\u00171\u0013oOF%`R7\u0011\u0017rl\u001fj\u0010W\u00116\nwU*";
        objectArray[191] = "_O\"\u001bZ(\n\u0010.\u0018+3\rT\fAP)\nI6AW9`\u0011i_\u00132_\u0018.\u001dW$`\u00175P\u00109\u0000Bj\\\u0013H";
        objectArray[192] = "\u0017\u0007X=Z7E\u0014\u001bo\u0019[O\u0010K~M'I\u0016&=\u0015 HS\u001fa\u001a0_\u0014&";
        objectArray[193] = "H(fV)P\u001e?\u007f6\u03ea>LfzIr_\u001d8xR\u0018\u000e\u0001<\"K{T\u0014!g6";
        objectArray[194] = "\u001aXz\u000e[DUW|\u0011!\u001bF\u0015a\u0015M)\u0015P8O!N[\f9\u000fB\u0014N\u0011|r";
        objectArray[195] = "Lt\u0004p/#\u001ac\u001d\u0010\u013dM\u0017<\u001b~!-Ec\tj";
        objectArray[196] = "& \tRBkp7\u00102\u0528\u0005/!\u0010\n\u000efu4\rOs";
        objectArray[197] = "*:[z\u007f4<=F8\rf?!\\\u001171i}$yi=f5Y:jo'D";
        objectArray[198] = "-]\u0006.?P{J\u001fN\u03c4>+HJp\u007fChK\u00181\u000e";
        objectArray[199] = "J#,\u0017y\u0007\u001b}.\f\u0013\u0003\u001a`,\u000f\u007f1H-tY\u0013\n\u0014d&\u0018vY\u0017uqh";
        objectArray[200] = "-\u0019DZ3(lV\u001c_>UnJBW')y]cW11x'\u0017H=jxL]\u000e&j\u0014JHN`:-^_\n0U-\u0017\u0016D3$kJ@HaU)[CW\"$/IM\r\\";
        objectArray[201] = "\u0006A\u000f\u0000W\u001dPV\u0016`\u028ds\u0002\u000f\u0013\u001f\f\u0012SQ\u0011\u0004fCOUK\u001d\u0005\u0019ZH\u000e`";
        objectArray[202] = "\u0013`\u0019('Y\u0013i\u0015 HX\u0019v\u001b}\u001f\u0006B D\u0011$U\u0000q\u000ftwV\u0011&";
        objectArray[203] = "A}c\u0012\u0019C\u000036F)\u03c3<q.\u0015\u0012\u0010_0`@F";
        objectArray[204] = "B[1VU;\rT7I/d\u001e\u0016*MCVMRp\u0014/8\u0018\u0014sTCj\u000bW!\u0017/";
        objectArray[205] = ",\u001fK\u0015NMc\u0010M\n4\u0012pRP\u000eX  \u001e\bX4GmK\b\u0014W\u001dxVMi";
        objectArray[206] = "%\\N\u0015k+jSH\n\u0011ty\u0011U\u000e}F*U\nT\u0011,h\u0003T\u0017`*z\r\u000ei";
        objectArray[207] = "\u001d'\u0000[C\u0018U/\u0000[\u0005cJ+\u0003E\u00134\u0019{W\u0011\u007fZO \u0013ZG\u0007O0RB";
        objectArray[208] = "4zk$z^{um;\u0000\u0001h7p?l3;s,g\u0000Y:+o2a\bd)tX";
        objectArray[209] = "yPI\u0006\u0010ToG\u001b\u0002h[\u007fOC\u000b?\f/\u001a\u001bg\u0010O}\u0019Z_\u0019[{\u001e";
        objectArray[210] = "X8eCe\u001d\u001c8}A/v\u01da\u0005$H;N\u001cf~]&\u000b";
        objectArray[211] = "-hS_MN{\u007fJ?\u02db +}\u001f\u0001\r]h~M@|B-zA\u0000\u001c\u0010rhU?A\\zxQNGNt\"/";
        objectArray[212] = "\t\fd:V%\u001f\u000byx$w\u001c\u0017cQ\u001e JI\u001b6TyC\u000fxlAd\u0006r";
        objectArray[213] = "2A\u0014xN*dV\r\u0018\u053bD4W\u0018#\u000e$a\b\u0014 ";
        objectArray[214] = "\u0001/b,d\u0003\u0000.r\"^\u000b\u0007Nb5g\u0003\f\u007fw62T";
        Object[] objectArray2 = objectArray;
        objectArray[215] = "\u0011\u007f{\u001c%xC/$_$\u0007Cvy\u001bL<\u0010  c\"6Ohy\u0005 7Xnbc";
    }

    private static Class calcClass_540(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoEat.calcInt_726(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoEat.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1620(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1621(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1622(long l, long l2) {
        int n = AutoEat.calcInt_726(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoEat.calcClass_540(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoEat.calcClass_540(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoEat.calcField_1620(clazz3, string2, clazz2)) != null) {
                    AutoEat.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoEat.calcField_1621(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoEat.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoEat.calcClass_540(292000920654355L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1620(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1621(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1622(long l, long l2) {
        int n = AutoEat.calcInt_726(l, l2);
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
                clazz3 = AutoEat.calcClass_540(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoEat.calcClass_540(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoEat.calcMethod_1620(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoEat.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoEat.calcClass_540(292000920654355L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoEat.calcMethod_1621(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoEat.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoEat.calcClass_540(292000920654355L, 0L);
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

    private static MethodHandle calcMethodHandle_540(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c1' || c == 'P' || c == '\u00cb' || c == '\u00c5') {
                field = AutoEat.calcField_1622(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoEat.calcMethod_1622(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_721(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoEat.calcMethodHandle_540(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_812(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoEat.class, "calcObject_720", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoEat.class, "calcInt_725", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoEat.class, "calcObject_721", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

