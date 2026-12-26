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
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.WitherSkullBlock;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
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
import org.rusherhack.client.impl.BlockHitResultUtil;
import org.rusherhack.client.impl.Mode35_2;
import org.rusherhack.client.impl.StringBufferUtil30;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class AutoWither
extends ToggleableModule {
    private final NumberSetting<Integer> numberSetting;
    private Direction Direction;
    private static final BlockPos[] CONST_3194;
    private final ColorSetting colorSetting;
    private BlockPos BlockPos;
    private static final BlockPos[] CONST_3196;
    private final Timer timer;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final EnumSetting<Mode35_2> enumSetting;
    private final BooleanSetting booleanSetting_3;
    private static final BlockPos[] CONST_3202;
    private static final BlockPos[] CONST_3203;
    private final NumberSetting<Float> numberSetting_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public AutoWither() {
        long l = longValue ^ 0x72975B22AAD9L;
        long cfr_ignored_0 = 0x7203B2469E59571AL ^ l;
        long cfr_ignored_1 = 0x62793DDD2784857L ^ l;
        super("AutoWither", "Automatically spawn a wither", ModuleCategory.PLAYER);
        AutoWither autoWither = this;
        long cfr_ignored_2 = 0x224E5A96997F6B3EL ^ l;
        this.enumSetting = new EnumSetting<Mode35_2>("Mode", Mode35_2.HORIZONTAL);
        AutoWither autoWither2 = this;
        long cfr_ignored_3 = 0x54C566D5B75418BEL ^ l;
        long cfr_ignored_4 = 0x53344BF55864B5B6L ^ l;
        autoWither.numberSetting = new NumberSetting<Integer>("Delay", 2, 2 & 5, 20);
        AutoWither autoWither3 = this;
        long cfr_ignored_5 = 0x1B1309D0F680EA2CL ^ l;
        this.booleanSetting_2 = new BooleanSetting("SilentSwap", (3 & 5) != 0);
        AutoWither autoWither4 = this;
        long cfr_ignored_6 = 0x3A767E11CA4902E8L ^ l;
        this.booleanSetting_1 = new BooleanSetting("StrictDir", (2 ^ 3) != 0);
        AutoWither autoWither5 = this;
        long cfr_ignored_7 = 0x6455E4691F6E0A36L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Rotate", 5 >> 2);
        AutoWither autoWither6 = this;
        long cfr_ignored_8 = 0x5E8F1E27622E4919L ^ l;
        this.numberSetting_1 = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
        AutoWither autoWither7 = this;
        long cfr_ignored_9 = 0x157C93DAFEBE50F3L ^ l;
        this.booleanSetting = new BooleanSetting("Render", (2 ^ 3) != 0);
        AutoWither autoWither8 = this;
        long cfr_ignored_10 = 0x2C67D4E24E564AFFL ^ l;
        long cfr_ignored_11 = 0x75F20412BF040C3EL ^ l;
        this.colorSetting = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, 50)).setThemeSync(5 >> 2);
        AutoWither autoWither9 = this;
        this.timer = new Timer();
        this.BlockPos = null;
        this.Direction = null;
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[3 & 4] = this.colorSetting;
        this.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4 ^ 5];
        settingArray2[3 & 4] = this.numberSetting_1;
        this.booleanSetting_3.addSubSettings(settingArray2);
        long cfr_ignored_12 = 0x51B8936ABCB63A00L ^ l;
        Setting[] settingArray3 = new Setting[6];
        settingArray3[3 ^ 3] = this.enumSetting;
        settingArray3[2 ^ 3] = this.numberSetting;
        settingArray3[2] = this.booleanSetting_2;
        settingArray3[3] = this.booleanSetting_1;
        settingArray3[4] = this.booleanSetting_3;
        settingArray3[5] = this.booleanSetting;
        this.registerSettings(settingArray3);
        this.setNotify((3 & 4) != 0);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static /* synthetic */ boolean lambda$onUpdate$0(ItemStack class_17992) {
        ItemStack class_17993;
        long l = longValue ^ 0x3A1AC8A6E618L;
        int n = AutoEat.getInt_73();
        ItemStack class_17994 = class_17993 = class_17992;
        class_17992 = class_17994.method_7909();
        boolean bl = class_17992 instanceof BlockItem;
        if (n != 0) return bl;
        if (!bl) return false;
        BlockItem class_17472 = (BlockItem)class_17992;
        bl = class_17472.method_7711() instanceof WitherSkullBlock;
        if (n != 0) return bl;
        if (!bl) return false;
        return (4 ^ 5) != 0;
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        block17: {
            IRenderer3D iRenderer3D;
            block23: {
                Object object2;
                BlockHitResult class_39652;
                AutoWither autoWither;
                block22: {
                    BlockPos class_23382;
                    int n;
                    int n2;
                    int n3;
                    int n4;
                    block16: {
                        AutoWither autoWither2;
                        BlockPos[] class_2338Array;
                        AutoWither autoWither3;
                        BlockPos[] class_2338Array2;
                        AutoWither autoWither4;
                        block20: {
                            block21: {
                                block19: {
                                    block18: {
                                        long l = longValue ^ 0x2989C13A5541L;
                                        autoWither = this;
                                        iRenderer3D = ((EventRender3D)object).getRenderer();
                                        n4 = AutoEat.getInt_73();
                                        autoWither4 = autoWither;
                                        if (n4 != 0) break block18;
                                        if (!((Boolean)autoWither4.booleanSetting.getValue()).booleanValue()) break block19;
                                        autoWither4 = autoWither;
                                    }
                                    if (n4 != 0) break block20;
                                    if (autoWither4.BlockPos != null) break block21;
                                }
                                return;
                            }
                            iRenderer3D.begin(((EventRender3D)object).getMatrixStack());
                            autoWither4 = autoWither;
                        }
                        AutoWither autoWither5 = autoWither;
                        object = autoWither4.calcPair(autoWither4.BlockPos, autoWither5.Direction);
                        if (((Mode35_2)((Object)autoWither5.enumSetting.getValue())).equals((Object)Mode35_2.HORIZONTAL)) {
                            class_2338Array2 = CONST_3202;
                            autoWither3 = autoWither;
                        } else {
                            class_2338Array2 = CONST_3196;
                            autoWither3 = autoWither;
                        }
                        class_39652 = autoWither4.calcclass_2338Array(class_2338Array2, autoWither3.Direction);
                        n3 = ((BlockPos[])class_39652).length;
                        n = n2 = 5 >> 3;
                        while (n < n3) {
                            class_23382 = class_39652[n2];
                            iRenderer3D.drawBox(autoWither.BlockPos.method_10081((Vec3i)class_23382), 5 >> 2, (3 & 4) != 0, autoWither.colorSetting.getValueRGB());
                            n = ++n2;
                            if (n4 == 0) {
                                continue;
                            }
                            break block16;
                        }
                        AutoWither autoWither6 = autoWither;
                        if (((Mode35_2)((Object)autoWither6.enumSetting.getValue())).equals((Object)Mode35_2.HORIZONTAL)) {
                            class_2338Array = CONST_3203;
                            autoWither2 = autoWither;
                        } else {
                            class_2338Array = CONST_3194;
                            autoWither2 = autoWither;
                        }
                        class_39652 = autoWither6.calcclass_2338Array(class_2338Array, autoWither2.Direction);
                        n3 = ((BlockPos[])class_39652).length;
                        n = 3 & 4;
                    }
                    int n5 = n2 = n;
                    while (n5 < n3) {
                        class_23382 = class_39652[n2];
                        ++n2;
                        iRenderer3D.drawBox(autoWither.BlockPos.method_10081((Vec3i)class_23382), (4 ^ 5) != 0, (2 & 5) != 0, autoWither.colorSetting.getValueRGB());
                        if (n4 == 0) {
                            n5 = n2;
                            continue;
                        }
                        break block17;
                    }
                    object2 = object;
                    if (n4 != 0) break block22;
                    if (object2 == null) break block23;
                    object2 = ((Pair)object).getA();
                }
                class_39652 = (BlockHitResult)object2;
                Vec3 VanillaChestLoot = class_39652.method_17784();
                IRenderer3D iRenderer3D2 = iRenderer3D;
                iRenderer3D2.drawBox(class_39652.method_17777(), (3 & 4) != 0, 3 >> 1, autoWither.colorSetting.getValueRGB());
                iRenderer3D2.drawBox(VanillaChestLoot.x - 0.1, VanillaChestLoot.y - 0.1, VanillaChestLoot.z - 0.1, 0.2, 0.2, 0.2, (3 & 5) != 0, (3 & 4) != 0, autoWither.colorSetting.getValueRGB());
            }
            iRenderer3D.end();
        }
    }

    private static /* synthetic */ boolean lambda$onUpdate$1(ItemStack class_17992) {
        boolean bl;
        block2: {
            block3: {
                boolean bl2;
                block4: {
                    block5: {
                        BlockItem class_17472;
                        ItemStack class_17993;
                        long l = longValue ^ 0x328417160F61L;
                        int n = AutoEat.getInt_74();
                        ItemStack class_17994 = class_17993 = class_17992;
                        class_17992 = class_17994.method_7909();
                        bl = class_17992 instanceof BlockItem;
                        if (n == 0) break block2;
                        if (!bl) break block3;
                        BlockItem class_17473 = class_17472 = (BlockItem)class_17992;
                        bl2 = class_17473.method_7711().equals(net.minecraft.world.level.block.Blocks.SOUL_SAND);
                        if (n == 0) break block4;
                        if (bl2) break block5;
                        BlockItem class_17474 = class_17472;
                        bl = class_17474.method_7711().equals(net.minecraft.world.level.block.Blocks.SOUL_SOIL);
                        if (n == 0) break block2;
                        if (!bl) break block3;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_5) {
        block61: {
            block62: {
                block60: {
                    block59: {
                        block57: {
                            block58: {
                                block51: {
                                    block52: {
                                        block56: {
                                            block54: {
                                                block55: {
                                                    block53: {
                                                        block50: {
                                                            block48: {
                                                                block49: {
                                                                    block44: {
                                                                        block46: {
                                                                            block47: {
                                                                                block45: {
                                                                                    block43: {
                                                                                        block41: {
                                                                                            block42: {
                                                                                                block40: {
                                                                                                    var2_6 = AutoWither.longValue ^ 99578200633787L;
                                                                                                    var4_7 = AutoEat.getInt_73();
                                                                                                    v0 = this;
                                                                                                    this = var1_5;
                                                                                                    var1_5 = v0;
                                                                                                    v1 = AutoTotem.autoTotem.isEnabled_1070();
                                                                                                    if (var4_7 != 0) break block40;
                                                                                                    if (v1) break block41;
                                                                                                    v1 = AutoSurround.autoSurround.isEnabled_1271();
                                                                                                }
                                                                                                if (var4_7 != 0) break block42;
                                                                                                if (v1) break block41;
                                                                                                v1 = AutoEat.autoEat.isEnabled_1231();
                                                                                            }
                                                                                            if (!v1) break block43;
                                                                                        }
                                                                                        return;
                                                                                    }
                                                                                    if (var1_5.BlockPos != null) break block44;
                                                                                    v2 = var5_8 = Globals.Minecraft.hitResult;
                                                                                    if (var4_7 != 0) break block45;
                                                                                    if (!(v2 instanceof BlockHitResult)) break block46;
                                                                                    v2 = var5_8;
                                                                                }
                                                                                this = (BlockHitResult)v2;
                                                                                v3 /* !! */  = this;
                                                                                if (var4_7 != 0) break block47;
                                                                                if (v3 /* !! */ .method_17783() == HitResult.class_240.MISS) break block46;
                                                                                v3 /* !! */  = this;
                                                                            }
                                                                            if (v3 /* !! */ .method_17780() != net.minecraft.core.Direction.DOWN) break block44;
                                                                        }
                                                                        919452717163422790L ^ var2_6;
                                                                        RusherHackAPI.getNotificationManager().send(NotificationType.ERROR, "You are not looking at the top of a block");
                                                                        var1_5.toggle();
                                                                        return;
                                                                    }
                                                                    v4 = 4 ^ 5;
                                                                    var0_1 = InventoryUtils.getItemCount((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onUpdate$0(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)Z)(), v4, v4);
                                                                    v5 = 5 >> 2;
                                                                    var5_9 = InventoryUtils.getItemCount((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onUpdate$1(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)Z)(), v5, v5);
                                                                    if (var4_7 != 0) break block48;
                                                                    if (var0_1 < 3) break block49;
                                                                    if (var5_9 >= 4) break block50;
                                                                }
                                                                2823668538121594289L ^ var2_6;
                                                                RusherHackAPI.getNotificationManager().send(NotificationType.ERROR, "You do not have enough wither skulls or soul sand in your hotbar");
                                                                var1_5.toggle();
                                                            }
                                                            return;
                                                        }
                                                        v6 = var1_5;
                                                        if (var4_7 != 0) break block51;
                                                        if (v6.BlockPos != null) break block52;
                                                        v7 = Globals.Minecraft.hitResult;
                                                        if (var4_7 != 0) break block53;
                                                        if (v7 == null) break block54;
                                                        v7 = Globals.Minecraft.hitResult;
                                                    }
                                                    v8 = var5_10 = v7;
                                                    if (var4_7 != 0) break block55;
                                                    if (!(v8 instanceof BlockHitResult)) break block54;
                                                    v8 = var5_10;
                                                }
                                                if ((var0_2 = (BlockHitResult)v8).method_17783().equals(HitResult.class_240.BLOCK)) break block56;
                                            }
                                            6290407921833197133L ^ var2_6;
                                            RusherHackAPI.getNotificationManager().send(NotificationType.ERROR, "Please look at a block to place on");
                                            var1_5.toggle();
                                            return;
                                        }
                                        v9 = var1_5;
                                        v9.BlockPos = var0_2.method_17777();
                                        var8_12 = Globals.Minecraft;
                                        var11_13 = var8_12.player;
                                        v9.Direction = ((Entity)var11_13).method_5735();
                                    }
                                    v6 = var1_5;
                                }
                                v10 = var0_3 = super.calcPair(v6.BlockPos, v6.Direction);
                                if (var4_7 == 0) {
                                    if (v10 == null) {
                                        return;
                                    }
                                    v10 = var0_3.getA();
                                }
                                var5_11 = v10;
                                v11 = ((Boolean)var1_5.booleanSetting_3.getValue()).booleanValue();
                                if (var4_7 != 0) break block57;
                                if (v11 == 0) break block58;
                                RusherHackAPI.getRotationManager().updateRotation(var5_11, ((Float)var1_5.numberSetting_1.getValue()).floatValue());
                                v11 = (int)BlockHitResultUtil.blockHitResultUtil.isToggled();
                                if (var4_7 != 0) break block57;
                                if (v11 == 0) {
                                    v11 = (int)RusherHackAPI.getRotationManager().isLookingAt(var5_11);
                                    if (var4_7 == 0) {
                                        if (v11 == 0) {
                                            return;
                                        } else {
                                            ** GOTO lbl115
                                        }
                                    } else {
                                        ** GOTO lbl114
                                    }
                                }
                                break block58;
lbl114:
                                // 2 sources

                                break block57;
                            }
                            v12 = var1_5;
                            v11 = (int)v12.timer.ticksPassed((Integer)v12.numberSetting.getValue());
                        }
                        if (var4_7 == 0) {
                            if (v11 == 0) {
                                return;
                            }
                            v11 = InventoryUtils.getSelectedHotbarSlot();
                        }
                        var7_14 = v11;
                        v13 = 3 & 5;
                        v14 = var0_4 = InventoryUtils.findItem((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onUpdate$2(org.rusherhack.core.utils.Pair net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)Z)((Pair)var0_3), v13, v13);
                        1695558104068738274L ^ var2_6;
                        v15 = 36;
                        if (var4_7 == 0) {
                            if (v14 < v15) {
                                return;
                            }
                            var1_5.timer.reset();
                            v14 = var0_4;
                            3666849460235085708L ^ var2_6;
                            v15 = 45;
                        }
                        v16 /* !! */  = var6_15 = v14 < v15 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                        v17 = InteractionHand.MAIN_HAND;
                        if (var4_7 != 0) break block59;
                        if (v16 /* !! */  == v17) {
                            5743377005936236127L ^ var2_6;
                            InventoryUtils.setHotbarSlot(var0_4 - 36);
                        }
                        var14_16 = 3 >> 1;
                        var13_17 = var6_15;
                        var12_18 = var5_11;
                        HolderUtil.calcBool_163(var12_18, var13_17, var14_16);
                        v16 /* !! */  = var6_15;
                        if (var4_7 != 0) break block60;
                        v17 = InteractionHand.MAIN_HAND;
                    }
                    if (v16 /* !! */  != v17) break block61;
                    v16 /* !! */  = var1_5.booleanSetting_2.getValue();
                }
                v18 = ((Boolean)v16 /* !! */ ).booleanValue();
                if (var4_7 != 0) break block62;
                if (v18 == 0) break block61;
                v18 = var7_14;
            }
            InventoryUtils.setHotbarSlot(v18);
        }
    }

    @Subscribe
    private void setEventEntityAdd(EventEntity$Add object) {
        block0: {
            long l = longValue ^ 0x5522768A70C7L;
            AutoWither autoWither = object2;
            Object object2 = object;
            object = autoWither;
            Object object3 = object2;
            if (!(((EventEntity)object3).getEntity() instanceof WitherBoss)) break block0;
            ((ToggleableModule)object).toggle();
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
                        AutoWither.longValue = VectorUtil.calcUtil3_2(241416429483461090L, -4353232380141870208L, MethodHandles.lookup().lookupClass()).calcLong_10(70480135372030L);
                        var20 = AutoWither.longValue ^ 111271331958423L;
                        AutoWither.listOfObject = new Object[203];
                        AutoWither.listOfString_2 = new String[203];
                        AutoWither.doVoid_867();
                        AutoWither.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[13];
                        var16_4 = 0;
                        var15_5 = "{\u00c2\u0014J\u00f3\u00db\u009ed\u00c6\u0019#:C\u0097#W\u0014k\u0097e\u00dd~\u00dfX\u00b9\u00fd>\u00a7\u0087\u00ab\u008a\u00aas\u00f3B\u0002\u00bc\u00aa\u00fa\u00e2\u00ee\u00c7\u00b4\u00fd\u008aY2\u00df?\u00e8\u00e0\u009d\u0010'\u00da5\u000bD\u0097\u00b0]s\u0006\u009ag)\u00b0(\u00ec\u00d1oJz\u00bf\u001e\u0094\u00a2\u00c2Z\u00e4\u00d4\u00d2\u008c\u0017\u0091!Ts\u0085Lv\u00841\u00b9\u00d8\u00da4M\u0015\u00fd\u00edrRD#\u0082\u00c4iH\u008e\u00c5z\u0010VJ?i\u00a0\n\u009b\u00ed\u00ef4\u000b\u00946c\u00f0) \u00c3\u0084OS\u0011%m[W\u00ad\u00fd[\u00fe;C9\u00b6}V\u0081\u0006\u00f3\u0015\u00bbD}\u00a0\u00a4x\u00dex)\u0010\u00f4\u00ae\u00a3\u0081\u00cc]\u0081\u00edA\u00ccD\u00bc\u00bcM\u00ee\u00d9 `\u00e7\u00ea\u0002n\u0011]\u00a6f|\u00d0\u00bf4.\u007f\u009c\u00a1\u001a\u0086%n\u00e9\u0017\u008fD\u00a7w\u0097#\u00f3jQ \u009e{+\u00ec3\u0092E\u0006\u00d0\u00ec\u0003K\u00e5\u00d5&\u00ae7\u00fbw#\u009e\u0006\u00f2\u00e1\u0000<\u0097\u008b\u0019\u0085\u00d6!H\u008bX\u00ac\u00cb\u0092+\u001b\u00e3\u0089\u00b3\u00db\u0088 \u00d7r\u009c\u00b1`\u00f3\u0094l\u00ca\u0012\u00c1<\u00d1\u00b2\u009e\u00bdw'\u00dc\u00e8\u0091\u00c3\u00aec\u00bcX\u00b6@\u00ba+\u008f\u00d5\u00be\u00c7\u00fc~\u00c07Mw\u00c4-\\\u00fc7\u00e9\u009a$\u00e3;\u00de<\u00046j\u00e7,\b\u00c30#Y^\u0010\u00dd&\u00cf'\u00c3\u00c5\u00a9\u00d6\u00cdC\u00e3m\u00c4S\u00b9\u0080V\u0097\u00c2m)a\u0007s\u00a1\u0000^iR&I+\u0083:}\u00f0\u00bcd\u00a6,\u0011U\u008c\u0016\u0010m4\u00e7\u008d<RwY\u00d8~\u0000\u0014\u00f7\u00ac~\u0017\u0010\u00e6r\u00d5\u00c2\u00a7\u0085\u00bc\u00db\u00e6;>\u00a9\u00932jd@\u00a7\u00f5\u00f2\u00f2\u00ca\u0087Q\rY\u00d0\u00bd\u000e\u0001\u00b8o\u00f7\u00b9U7\u0019.r\u009d<c\u00f5q\u00cb\u00ef?\u00ac\u0091\u00de\u00df\u00c0\u00ad,\u0095\u001cD\u00a0\u0015y\u00e2\u0018\u000b\\\u00b5\u00bd\u00d3?`\u00ae\u00bb\u0005Q\u00a9\u00b6\u0093\u00c6\u00dd\u00c3!d";
                        var17_6 = "{\u00c2\u0014J\u00f3\u00db\u009ed\u00c6\u0019#:C\u0097#W\u0014k\u0097e\u00dd~\u00dfX\u00b9\u00fd>\u00a7\u0087\u00ab\u008a\u00aas\u00f3B\u0002\u00bc\u00aa\u00fa\u00e2\u00ee\u00c7\u00b4\u00fd\u008aY2\u00df?\u00e8\u00e0\u009d\u0010'\u00da5\u000bD\u0097\u00b0]s\u0006\u009ag)\u00b0(\u00ec\u00d1oJz\u00bf\u001e\u0094\u00a2\u00c2Z\u00e4\u00d4\u00d2\u008c\u0017\u0091!Ts\u0085Lv\u00841\u00b9\u00d8\u00da4M\u0015\u00fd\u00edrRD#\u0082\u00c4iH\u008e\u00c5z\u0010VJ?i\u00a0\n\u009b\u00ed\u00ef4\u000b\u00946c\u00f0) \u00c3\u0084OS\u0011%m[W\u00ad\u00fd[\u00fe;C9\u00b6}V\u0081\u0006\u00f3\u0015\u00bbD}\u00a0\u00a4x\u00dex)\u0010\u00f4\u00ae\u00a3\u0081\u00cc]\u0081\u00edA\u00ccD\u00bc\u00bcM\u00ee\u00d9 `\u00e7\u00ea\u0002n\u0011]\u00a6f|\u00d0\u00bf4.\u007f\u009c\u00a1\u001a\u0086%n\u00e9\u0017\u008fD\u00a7w\u0097#\u00f3jQ \u009e{+\u00ec3\u0092E\u0006\u00d0\u00ec\u0003K\u00e5\u00d5&\u00ae7\u00fbw#\u009e\u0006\u00f2\u00e1\u0000<\u0097\u008b\u0019\u0085\u00d6!H\u008bX\u00ac\u00cb\u0092+\u001b\u00e3\u0089\u00b3\u00db\u0088 \u00d7r\u009c\u00b1`\u00f3\u0094l\u00ca\u0012\u00c1<\u00d1\u00b2\u009e\u00bdw'\u00dc\u00e8\u0091\u00c3\u00aec\u00bcX\u00b6@\u00ba+\u008f\u00d5\u00be\u00c7\u00fc~\u00c07Mw\u00c4-\\\u00fc7\u00e9\u009a$\u00e3;\u00de<\u00046j\u00e7,\b\u00c30#Y^\u0010\u00dd&\u00cf'\u00c3\u00c5\u00a9\u00d6\u00cdC\u00e3m\u00c4S\u00b9\u0080V\u0097\u00c2m)a\u0007s\u00a1\u0000^iR&I+\u0083:}\u00f0\u00bcd\u00a6,\u0011U\u008c\u0016\u0010m4\u00e7\u008d<RwY\u00d8~\u0000\u0014\u00f7\u00ac~\u0017\u0010\u00e6r\u00d5\u00c2\u00a7\u0085\u00bc\u00db\u00e6;>\u00a9\u00932jd@\u00a7\u00f5\u00f2\u00f2\u00ca\u0087Q\rY\u00d0\u00bd\u000e\u0001\u00b8o\u00f7\u00b9U7\u0019.r\u009d<c\u00f5q\u00cb\u00ef?\u00ac\u0091\u00de\u00df\u00c0\u00ad,\u0095\u001cD\u00a0\u0015y\u00e2\u0018\u000b\\\u00b5\u00bd\u00d3?`\u00ae\u00bb\u0005Q\u00a9\u00b6\u0093\u00c6\u00dd\u00c3!d".length();
                        var14_7 = 112;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AutoWither.calcString_850(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00f6\f\u00c0#d\u00de\u001c\u00936\u0013\u009b\u00bd\\\u00f5\u0091\u00cd\u0010TF|k+\u00f8\u0099s\u0087u\u0015s9\u008e\u001b8";
                            var17_6 = "\u00f6\f\u00c0#d\u00de\u001c\u00936\u0013\u009b\u00bd\\\u00f5\u0091\u00cd\u0010TF|k+\u00f8\u0099s\u0087u\u0015s9\u008e\u001b8".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl37:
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
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AutoWither.calcString_850(var19_9).intern();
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
lbl54:
                        // 1 sources

                        ** continue;
                    }
                }
                AutoWither.listOfString = var18_3;
                AutoWither.listOfString_1 = new String[13];
                AutoWither.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = "3\u00a0\u00ae_-\u00d7\u00c6\u0094\u00f4\u00a1\u008eT\u00e9\u00f8h\u0002\u000b\u00f3\u0003\u00ad\u00d1&\u0004H&%\u0082\u00fb\u00edQB\u00e9@\u008e\u00f6c\u00f8Q\u00b6\u00ee";
                var5_15 = "3\u00a0\u00ae_-\u00d7\u00c6\u0094\u00f4\u00a1\u008eT\u00e9\u00f8h\u0002\u000b\u00f3\u0003\u00ad\u00d1&\u0004H&%\u0082\u00fb\u00edQB\u00e9@\u008e\u00f6c\u00f8Q\u00b6\u00ee".length();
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
                    var4_14 = "\u00ff\u00e1\u009eq\u0084\u008e\u00d2V\u00f8\u00a4\u00e7Hb\u00fc-\u0092";
                    var5_15 = "\u00ff\u00e1\u009eq\u0084\u008e\u00d2V\u00f8\u00a4\u00e7Hb\u00fc-\u0092".length();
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
        AutoWither.listOfLong = var6_12;
        AutoWither.listOfInteger = new Integer[7];
        v15 = new BlockPos[4];
        v16 = 5 >> 3;
        v15[v16] = new BlockPos(v16, 3 & 5, 3 & 4);
        v15[3 >> 1] = new BlockPos(-1, 2, 3 >> 2);
        v17 = 3 >> 2;
        v15[2] = new BlockPos(v17, 2, v17);
        v15[3] = new BlockPos(2 ^ 3, 2, 3 >> 2);
        AutoWither.CONST_3196 = v15;
        v18 = new BlockPos[3];
        v18[3 >> 2] = new BlockPos(-1, 3, 3 & 4);
        v19 = 3 >> 2;
        v18[5 >> 2] = new BlockPos(v19, 3, v19);
        v18[2] = new BlockPos(2 ^ 3, 3, 5 >> 3);
        AutoWither.CONST_3194 = v18;
        v20 = new BlockPos[4];
        2957560245484446403L ^ var20;
        v20[3 ^ 3] = new BlockPos(-2, 2, 3 >> 2);
        v20[3 >> 1] = new BlockPos(-1, 5 >> 2, 2 & 5);
        v20[2] = new BlockPos(-1, 2, 3 >> 2);
        v20[3] = new BlockPos(-1, 3, 3 & 4);
        AutoWither.CONST_3202 = v20;
        v21 = new BlockPos[3];
        v22 = 2 & 5;
        v21[v22] = new BlockPos(v22, 2 ^ 3, 3 >> 2);
        v23 = 3 ^ 3;
        v21[4 ^ 5] = new BlockPos(v23, 2, v23);
        v24 = 3 & 4;
        v21[2] = new BlockPos(v24, 3, v24);
        AutoWither.CONST_3203 = v21;
        AutoWither.listOfString[1] = "\u00fe+\u00c1\u00db\u00bf\u00d9\u0095#";
        AutoWither.listOfString[2] = "\u00fd9s\u00b53\u00bf\u00a2\u00c7\u009bs{\u00b7\u00f4\u00e7\t\u0093";
        AutoWither.listOfString[5] = "h\"I_\u00dd\u00d3\u009br\u00c2\u00ee\u00ef?\u00c4\u00ce\u00fez";
        AutoWither.listOfString[8] = "\u00b4\u00dc\u00ccG\u00e9\u00d7mX";
        AutoWither.listOfString[9] = "\u00f7m\u00dd\u00d0\u00c4\u00f7N\u0096";
        AutoWither.listOfString_2[3] = "java/lang/Integer";
        AutoWither.listOfString_2[17] = "java/lang/Void";
        AutoWither.listOfString_2[26] = "java/lang/Boolean";
        AutoWither.listOfString_2[28] = "java/lang/Double";
        AutoWither.listOfString_2[55] = "java/lang/Float";
    }

    private static /* synthetic */ boolean lambda$onUpdate$2(Pair pair, ItemStack object) {
        boolean bl;
        block12: {
            block13: {
                boolean bl2;
                block10: {
                    block11: {
                        Item class_17922;
                        int n;
                        block9: {
                            boolean bl3;
                            block8: {
                                long l = longValue ^ 0x62AA1FB04934L;
                                n = AutoEat.getInt_73();
                                Pair pair2 = pair;
                                pair = object;
                                object = pair2;
                                Pair pair3 = pair;
                                class_17922 = ((ItemStack)pair3).method_7909();
                                bl3 = class_17922 instanceof BlockItem;
                                if (n != 0) break block8;
                                if (bl3) break block9;
                                bl3 = false;
                            }
                            return bl3;
                        }
                        pair = (BlockItem)class_17922;
                        bl2 = (Boolean)((Pair)object).getB();
                        if (n == 0) {
                            if (bl2) {
                                Pair pair4 = pair;
                                return ((BlockItem)pair4).method_7711() instanceof WitherSkullBlock;
                            }
                            Pair pair5 = pair;
                            bl2 = ((BlockItem)pair5).method_7711().equals(net.minecraft.world.level.block.Blocks.SOUL_SAND);
                        }
                        if (n != 0) break block10;
                        if (bl2) break block11;
                        Pair pair6 = pair;
                        bl = ((BlockItem)pair6).method_7711().equals(net.minecraft.world.level.block.Blocks.SOUL_SOIL);
                        if (n != 0) break block12;
                        if (!bl) break block13;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x3D511BCF0732L;
        AutoWither autoWither = this;
        autoWither.BlockPos = null;
        autoWither.Direction = null;
    }

    private BlockPos[] calcclass_2338Array(BlockPos[] class_2338Array, Direction class_23502) {
        BlockPos[] class_2338Array2;
        block7: {
            int n;
            long l = longValue ^ 0x25BA99BC2E95L;
            AutoWither autoWither = this;
            BlockPos[] class_2338Array3 = new BlockPos[class_2338Array.length];
            int n2 = AutoEat.getInt_74();
            int n3 = n = 3 & 4;
            while (n3 < class_2338Array.length) {
                BlockPos class_23382 = class_2338Array[n];
                class_2338Array2 = class_2338Array3;
                if (n2 != 0) {
                    int n4 = n;
                    class_2338Array2[n4] = class_23382.method_10070(switch (StringBufferUtil30.CONST_3689[class_23502.ordinal()]) {
                        case 1 -> Rotation.CLOCKWISE_180;
                        case 2 -> Rotation.COUNTERCLOCKWISE_90;
                        case 3 -> Rotation.CLOCKWISE_90;
                        default -> Rotation.NONE;
                    });
                    n3 = ++n;
                    continue;
                }
                break block7;
            }
            class_2338Array2 = class_2338Array3;
        }
        return class_2338Array2;
    }

    private BlockHitResult calcclass_3965_4(BlockPos object, boolean bl) {
        boolean bl2;
        block12: {
            block13: {
                int n;
                int n2;
                block10: {
                    block11: {
                        block9: {
                            block8: {
                                long l = longValue ^ 0x3ED440E6FC24L;
                                n2 = AutoEat.getInt_73();
                                AutoWither autoWither = autoWither2;
                                AutoWither autoWither2 = object;
                                object = autoWither;
                                bl2 = WorldUtils.isReplaceble((BlockPos)autoWither2);
                                if (n2 != 0) break block8;
                                if (!bl2) break block9;
                                bl2 = WorldUtils.checkCollision((BlockPos)autoWither2, Shapes.method_1077(), null);
                            }
                            if (n2 != 0) break block10;
                            if (bl2) break block11;
                        }
                        return null;
                    }
                    bl2 = bl;
                }
                if (n2 != 0) break block12;
                if (!bl2) break block13;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                Vec3 VanillaChestLoot = ((Entity)class_7462).method_33571();
                BlockHitResult class_39652 = null;
                double d = PlayerUtils.getBlockReach();
                Direction[] class_2350Array = net.minecraft.core.Direction.values();
                int n3 = class_2350Array.length;
                int n4 = n = 3 ^ 3;
                while (n4 < n3) {
                    block14: {
                        double d2;
                        Vec3 PlayerWallHeadBlock;
                        BlockPos class_23382;
                        Direction class_23502;
                        block19: {
                            boolean bl3;
                            block18: {
                                block17: {
                                    double d3;
                                    block16: {
                                        block15: {
                                            class_23502 = class_2350Array[n];
                                            class_23382 = autoWither2.method_10093(class_23502);
                                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                                            ClientLevel NarrationElementOutput = MonsterRoomFeature.level;
                                            if (!NarrationElementOutput.method_8621().method_11952(class_23382) && n2 == 0) break block14;
                                            PlayerWallHeadBlock = org.rusherhack.client.BlockHitResultUtil.calcclass_243_6(class_23382, class_23502.method_10153(), (Boolean)object.booleanSetting_1.getValue());
                                            d2 = VanillaChestLoot.method_1022(PlayerWallHeadBlock);
                                            d3 = d2 == d ? 0 : (d2 > d ? 1 : -1);
                                            if (n2 != 0) break block15;
                                            if (d3 > 0 && n2 == 0) break block14;
                                            d3 = (double)((Boolean)object.booleanSetting_1.getValue()).booleanValue();
                                        }
                                        if (n2 != 0) break block16;
                                        if (d3 == false) break block17;
                                        d3 = (double)org.rusherhack.client.BlockHitResultUtil.calcBool_179(class_23382, class_23502.method_10153());
                                    }
                                    if (d3 == false && n2 == 0) break block14;
                                }
                                Minecraft SaveAllCommand = Globals.Minecraft;
                                BlockPos class_23383 = class_23382;
                                ClientLevel NarrationSupplier = SaveAllCommand.level;
                                BlockState class_26802 = ((Level)NarrationSupplier).method_8320(class_23383);
                                Block class_22482 = net.minecraft.world.level.block.Blocks.SOUL_SAND;
                                BlockState class_26803 = class_26802;
                                bl3 = ((BlockBehaviour.class_4971)class_26803).method_27852(class_22482);
                                if (n2 != 0) break block18;
                                if (bl3) break block19;
                                Block class_22483 = net.minecraft.world.level.block.Blocks.SOUL_SOIL;
                                BlockState class_26804 = class_26802;
                                bl3 = ((BlockBehaviour.class_4971)class_26804).method_27852(class_22483);
                            }
                            if (!bl3 && n2 == 0) break block14;
                        }
                        class_39652 = new BlockHitResult(PlayerWallHeadBlock, class_23502.method_10153(), class_23382, (3 & 4) != 0);
                        d = d2;
                    }
                    n4 = ++n;
                }
                return class_39652;
            }
            bl2 = BlockHitResultUtil.blockHitResultUtil.isToggled();
        }
        if (bl2) {
            Minecraft class_3105 = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = class_3105.player;
            Vec3 VanillaEntityLoot = ((Entity)ChatTypeDecoration).method_73189().method_1023((double)autoWither2.method_10263(), (double)autoWither2.method_10264(), (double)autoWither2.method_10260());
            Direction class_23503 = net.minecraft.core.Direction.method_10142((double)VanillaEntityLoot.x, (double)VanillaEntityLoot.y, (double)VanillaEntityLoot.z).method_10153();
            return new BlockHitResult(org.rusherhack.client.BlockHitResultUtil.calcclass_243_6((BlockPos)autoWither2, class_23503, 5 >> 3), class_23503, (BlockPos)autoWither2, (3 ^ 3) != 0);
        }
        double d = PlayerUtils.getBlockReach();
        boolean bl4 = (Boolean)object.booleanSetting_1.getValue();
        boolean bl5 = (Boolean)object.booleanSetting_1.getValue();
        AutoWither autoWither = autoWither2;
        return HolderUtil.calcclass_3965_11((BlockPos)autoWither, bl5, bl4, d);
    }

    @Nullable
    private Pair<BlockHitResult, Boolean> calcPair(BlockPos class_23382, Direction object) {
        int n;
        AutoWither autoWither;
        BlockPos[] class_2338Array;
        BlockHitResult class_39652;
        Object object2;
        Object object3;
        BlockPos class_23383;
        int n2;
        BlockPos[] class_2338Array2;
        AutoWither autoWither2;
        block9: {
            AutoWither autoWither3;
            BlockPos[] class_2338Array3;
            long l = longValue ^ 0x3970CCFD248DL;
            int n3 = AutoEat.getInt_73();
            AutoWither autoWither4 = autoWither2;
            autoWither2 = object;
            Object object4 = object = autoWither4;
            if (((Mode35_2)((Object)((AutoWither)object4).enumSetting.getValue())).equals((Object)Mode35_2.HORIZONTAL)) {
                class_2338Array3 = CONST_3202;
                autoWither3 = autoWither2;
            } else {
                class_2338Array3 = CONST_3196;
                autoWither3 = autoWither2;
            }
            class_2338Array2 = super.calcclass_2338Array(class_2338Array3, (Direction)autoWither3);
            int n4 = class_2338Array2.length;
            int n5 = n2 = 3 & 4;
            while (n5 < n4) {
                BlockPos class_23384 = class_2338Array2[n2];
                class_23383 = class_23382.method_10081((Vec3i)class_23384);
                object3 = object;
                object2 = class_23383;
                if (n3 == 0) {
                    class_39652 = super.calcclass_3965_4((BlockPos)object2, (3 ^ 3) != 0);
                    if (class_39652 != null) {
                        return new Pair<BlockHitResult, Boolean>(class_39652, 5 >> 3);
                    }
                    n5 = ++n2;
                    continue;
                }
                break block9;
            }
            Object object5 = object;
            object3 = object5;
            object2 = ((AutoWither)object5).enumSetting.getValue();
        }
        if (((Mode35_2)((Object)object2)).equals((Object)Mode35_2.HORIZONTAL)) {
            class_2338Array = CONST_3203;
            autoWither = autoWither2;
        } else {
            class_2338Array = CONST_3194;
            autoWither = autoWither2;
        }
        BlockPos[] class_2338Array4 = class_2338Array2 = super.calcclass_2338Array(class_2338Array, (Direction)autoWither);
        n2 = class_2338Array4.length;
        int n6 = n = 3 >> 2;
        while (n6 < n2) {
            class_23383 = class_2338Array4[n];
            class_39652 = class_23382.method_10081((Vec3i)class_23383);
            autoWither2 = super.calcclass_3965_4((BlockPos)class_39652, 5 >> 2);
            if (autoWither2 != null) {
                return new Pair<AutoWither, Boolean>(autoWither2, (3 & 5) != 0);
            }
            n6 = ++n;
        }
        return null;
    }

    private static IdentifierException calcclass_151_409(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_850(byte[] byArray) {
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

    private static String calcString_851(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3C77;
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
            AutoWither.listOfString_1[n2] = AutoWither.calcString_850(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1072(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoWither.calcString_851(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1221(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1066(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2F98;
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
            AutoWither.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1067(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoWither.calcInt_1066(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1222(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1068(long l, long l2) {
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
            case 1 -> 50;
            case 2 -> 3;
            case 3 -> 53;
            case 4 -> 45;
            case 5 -> 49;
            case 6 -> 58;
            case 7 -> 29;
            case 8 -> 36;
            case 9 -> 39;
            case 10 -> 17;
            case 11 -> 32;
            case 12 -> 5;
            case 13 -> 54;
            case 14 -> 40;
            case 15 -> 63;
            case 16 -> 9;
            case 17 -> 42;
            case 18 -> 34;
            case 19 -> 22;
            case 20 -> 48;
            case 21 -> 8;
            case 22 -> 7;
            case 23 -> 24;
            case 24 -> 33;
            case 25 -> 38;
            case 26 -> 6;
            case 27 -> 23;
            case 28 -> 0;
            case 29 -> 14;
            case 30 -> 55;
            case 31 -> 44;
            case 32 -> 46;
            case 33 -> 19;
            case 34 -> 43;
            case 35 -> 60;
            case 36 -> 11;
            case 37 -> 51;
            case 38 -> 21;
            case 39 -> 56;
            case 40 -> 62;
            case 41 -> 31;
            case 42 -> 2;
            case 43 -> 16;
            case 44 -> 35;
            case 45 -> 41;
            case 46 -> 47;
            case 47 -> 57;
            case 48 -> 15;
            case 49 -> 26;
            case 50 -> 61;
            case 51 -> 4;
            case 52 -> 52;
            case 53 -> 28;
            case 54 -> 20;
            case 55 -> 30;
            case 56 -> 1;
            case 57 -> 18;
            case 58 -> 59;
            case 59 -> 10;
            case 60 -> 37;
            case 61 -> 25;
            case 62 -> 13;
            default -> 12;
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
        AutoWither.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_867() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "0\u0002%\u0015\u001190\u00022I\u001d6*I2W\u001d#-8`\fHg";
        objectArray[1] = "M\u001c@fGZM\u001cW:KUWWW$K@P&\u0006z\u001e\u000b";
        objectArray[2] = "\u0007\u0019)\u000f'&\u001b\u0003+S=2\u000b\u0000`B9:\r\u0005:\u000f<>\u0018\u0007`\u0239";
        objectArray[3] = Integer.TYPE;
        AutoWither.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "\u0007j@JP\b\u001bpB\u0016J\u001c\u000bs\t\u0007N\u0014\rvSJK\u0010\u0018t\t\u044e";
        objectArray[5] = "{]\u0019\u0006\n2{]\u000eZ\u0006=a\u0016\u000eD\u0006(fg\\\u001dV";
        objectArray[6] = "t\u001a|\\F\u001et\u001ak\u0000J\u0011nQk\u001eJ\u0004i 9E\u0012N";
        objectArray[7] = "\u0019R*\u000fXc\u0019R=STl\u0003\u0019=MTy\u0004ho\u0016\f8";
        objectArray[8] = "mQ\u0018I.wmQ\u000f\u0015\"xw\u001a\u000f\u000b\"mpk^St.";
        objectArray[9] = ":p7\u001bK>&j5GQ*6i~VU\"0l$\u001bP&%n~\u04c4";
        objectArray[10] = "Y\u001b";
        objectArray[11] = "-\u001dT[Y}-\u001dC\u0007Ur7VC\u0019Ug0'\u0012F\u0007,";
        objectArray[12] = " S\u001e\u001a5W S\tF9X:\u0018\tX9M=iX\u0007m\u000e";
        objectArray[13] = "Lu1\u0003\u0010\"zP1\u0003\u0007~v_+H\u0007`vJ,9V?$\u0001d";
        objectArray[14] = "l\u0003\u0006%[zZ&\u0006%L&V)\u001cnL8V<\u001b\u001f\u001dg\u0004wS";
        objectArray[15] = "\u0017a\u00150)\u000f!D\u00150>S-K\u000f{>M-^\b\no\u0012\u007f\u0015@";
        objectArray[16] = "\u0000\u000bs\u000e<1\u001c\u0011qR&%\f\u0012:C\"-\n\u0017`\u000e/4\u0006WfE  \n\u000b:i\u001c!\u0001\u001dqR+6\\=";
        objectArray[17] = Void.TYPE;
        AutoWither.listOfString_2[17] = "java/lang/Void";
        objectArray[18] = "\u0014z,T\u001e<\b`.\b\u0004(\u0018ce\u0019\u0003;\u001e&8\u001f\u0018=\u0012f,T?,\u000f|\"\u0014\u000b";
        objectArray[19] = "6v\u001c>:U=y\rq[[6r\t+";
        objectArray[20] = "k_Q$/owESx5{gF\u0018i2ha\u0003C~4vw\u0003fk4h";
        objectArray[21] = "\u0004\u0012\u001dy3c\u0018\b\u001f%)w\b\u000bT4-\u007f\u000e\u000e\u000ey f\u0002N\t25b\u0002\u000e\u001dy\u0002y\u0007\u000f\b\u0004$b\u001f\t\u00140";
        objectArray[22] = "H\u000f7zu,~*7zbpr%-1bnr0*@31 {b";
        objectArray[23] = "E^\u0019\u0005@BE^\u000eYLM_\u0015\u000eGLXXd^\u0012\u001b\u001e";
        objectArray[24] = "\u00054~c\u001bF\u00054i?\u0017I\u001f\u007fi!\u0017\\\u0018\u000e8yE";
        objectArray[25] = "\u000b*(-\t\u0015\u0000%9be\u0016\u000e';-I";
        objectArray[26] = Boolean.TYPE;
        AutoWither.listOfString_2[26] = "java/lang/Boolean";
        objectArray[27] = "0\u001e\u00173Cj\u0006;\u00173T6\n4\rxT(\n!\n\t\u0005wXjB";
        objectArray[28] = Double.TYPE;
        AutoWither.listOfString_2[28] = "java/lang/Double";
        objectArray[29] = "gax\u0001\u0003\u0004{{z]\u0019\u0010kx1L\u001e\u0003m=lJ\u0005\u0005a}x\u00014\u001f}~LJ\u0005\u0005a}x";
        objectArray[30] = "zQ\u0017u\u0007lfK\u0015)\u001dxvH^8\u0019ppM\u0004u\u001cteO^\u048c";
        objectArray[31] = "`\n9xO,|\u0010;$U8l\u0013p5Q0j\u0016*x\\)fV; X7{\u000bp$X7k\u001d,xx/j\u0016*\u0004X7k\u001d,ey";
        objectArray[32] = "\u0016&\u000fy\u000e\" \u0003\u000fy\u0019~,\f\u00152\u0019`,\u0019\u0012CH?~RZ";
        objectArray[33] = "{CbX4-{Cu\u00048\"a\bu\u001a87fy$Eav";
        objectArray[34] = "Owd1{mOwsmwbU<sswwRM$*.3";
        objectArray[35] = "\u0016\u0007RF(\u0013\n\u001dP\u001a2\u0007\u001a\u001e\u001b\u000b5\u0014\u001c[F\r.\u0012\u0010\u001bRF\u0018\t\u0016\u0019P\t45\u001c\u0001A\u00014\u0001";
        objectArray[36] = "'\u0011c\u0002z}'\u0011t^vr=Zt@vg:+%\u001f.0*\u0018v_dK{@'";
        objectArray[37] = "~ki\u0014}mbqkHgyrr Ycqtwz\u0014fuau \u0208";
        objectArray[38] = "=6\\i<2=6K50='}K+0( \f\u001fsg";
        objectArray[39] = "\u0019Y\u0012\u001dps\u0005C\u0010Ajg\u0015@[Pno\u0013E\u0001\u001dkk\u0006G[\u027b";
        objectArray[40] = "\u001c0\u0015Ym\u0018\u0000*\u0017\u0005w\f\u0010)\\\u0014s\u0004\u0016,\u0006Y~\u001d\u001al \u0002l\u0005\u00160:\u0016|\u00062\u0012;";
        objectArray[41] = "{M\u00051\u0010ZgW\u0007m\nNwTL|\u000eFqQ\u00161\u0003_}\u0011\u0011f\u0011[qRLV,@`V\u0004v\u0001N`V\rq/Nz^\u0005z\u0010";
        objectArray[42] = "&T\u0000*:::N\u0002v .*MIg$&,H\u0013*)? \b\u0012p!#:\b.j>*'R\bv1\u001a=O\u000bw";
        objectArray[43] = "EVz9^\u0001YLxeD\u0015IO3tC\u0006O\nsxX\u001dLM~vX\u001dEJ3YC\u0000CBttM\u0000CKsCU\u0004O";
        objectArray[44] = "~eNXCBuj_\u0017>ZfmV^";
        objectArray[45] = ">#+\\<E\"9)\u0000&Q2:b\u0011!B4\u007f9\u0006'\\\"\u007f\u0018\u001b#U#";
        objectArray[46] = "73NEQ\u000773Y\u0019]\b-xY\u0007]\u001d*\t\tZ\f";
        objectArray[47] = "%|*I)n%|=\u0015%a?7=\u000b%t8FlT}";
        objectArray[48] = "M%$4^\u0015S->{\u0016\u0015I'&<\u001f\u000e\t\u0014 0\u0014\tD%&0";
        objectArray[49] = "]z6\u007f\u001fX]z!#\u0013WG1!=\u0013B@@scD\t";
        objectArray[50] = " ,RA7\u0016<6P\u001d-\u0002,5\u001b\f)\n*0AA$\u0013&p@\u0006k\u0014&0Q\u00002M,1[\u001b \u001b;pv\u0000+\u0017*&A.&\u0017&1[";
        objectArray[51] = ";I-|$\u0012'S/ >\u00067Pd1:\u000e1U>|\u009c";
        objectArray[52] = "q\u0006zB=fm\u001cx\u001e'r}\u001f3\u000f#z{\u001aiB.cwZ{\t.gk\u0006xB\"|z\u0001q\taGq\u0013z\u0000*r|\u0018x! wk\u0018x";
        objectArray[53] = "Gn\b\u0017cd[t\nKypKwAZ}xMr\u001b\u0017x|XpA\u0194";
        objectArray[54] = "D5\u0003=]fO:\u0012r5fA5\u0001";
        objectArray[55] = Float.TYPE;
        AutoWither.listOfString_2[55] = "java/lang/Float";
        objectArray[56] = "\u0002\u0000\u0000{n\u0000\u001e\u001a\u0002't\u0014\u000e\u0019I6p\u001c\b\u001c\u0013{}\u0005\u0004\\\u0014,o\u0001\b\u001fI\u001cN\u001a\u0019\u0013\u0013<s\u001b \u0013\t4{\u0010\u001f";
        objectArray[57] = "\u000b\u0012\u001f4\u001ca\u0017\b\u001dh\u0006u\u0007\u000bVy\u0001f\u0001N\u000b\u007f\u001a`\r\u000e\u001f4 a\t\u0002\u001dh=q\u0010\u0014\u0011t\t";
        objectArray[58] = "f\"\u0007\u0019\u0010\tm-\u0016Vw\u000bx&\u0016\u001dL";
        objectArray[59] = "9x`$\u0015.%bbx\u000f:5a)i\u000b23ds$\u0006+?$r~\u000e7%$hh\r>5~t$48$ekf\u0005:$";
        objectArray[60] = "PO1s\u00177LU3/\r#\\Vx>\t+ZS\"s\u00042V\u0013\u00111\n ^Q%";
        objectArray[61] = "R1>NE>R1)\u0012I1Hz)\fI$O\u000bxR\u001ca";
        objectArray[62] = "jk=\u0013~\u0003\\N=\u0013i_PA'XiAPT )8\u001e\u0004\u0017h";
        objectArray[63] = "e\u0001+lo;e\u0001<0c4\u007fJ<.c!x;mw;";
        objectArray[64] = " -Ea\u000f| -R=\u0003s:fR#\u0003f=\u0017\u0003yW";
        objectArray[65] = "+|{VY*+|l\nU%17l\u0014U06F9K\f";
        objectArray[66] = "\u0005| ~iX\u0019f\"\"sL\tei3wD\u000f`3~z]\u0003 2$rA\u0019 \u0010?iA\u000e[39w^";
        objectArray[67] = "\u0013R\u0000\\50\u0013R\u0017\u00009?\t\u0019\u0017\u001e9*\u000ehFD`i";
        objectArray[68] = "\t;jc:M\u0015!h? Y\u0005\"#.$Q\u0003'yc\u040e";
        objectArray[69] = "M\u0000;dMIM\u0000,8AFWK,&ASP:}}\u0018\u0014";
        objectArray[70] = "}\u001b28,{a\u00010d6oq\u0002{u2gw\u0007!8?~{G b7baG\u0005z?ww\u001b\u0000b7ba";
        objectArray[71] = "_,_UaNC6]\t{ZS5\u0016\u0018\u007fRU0LUrKYp]\rvUD-\u0016\f|I\\:\u0016>e^^*}\u0015gRD'";
        objectArray[72] = "D\u0013\u000f\u0007gOD\u0013\u0018[k@^X\u0018EkUY)J\u001b3\u0011";
        objectArray[73] = "77g\u000b|e*\"?)=h2$";
        objectArray[74] = ",6c^\u0002$\u0005\u000f\u007fD\u0000x\u001f\u001boGKi\u0018\bi\u0002\u0016o\u0003\u000eeB\u0002$$\u001fxX\fd\u0010A";
        objectArray[75] = "\u000f\u0016L+Fd\u0013\fNw\\p\u0003\u000f\u0005fXx\u0005\n_+Ua\tJM`Ue\u0015\u0016N+Y~\u0004\u0011G`\u001a\\\u000f\u0000^iQ";
        objectArray[76] = "I\b`\\)1`1|F+mz%lE`|}6j\u0000=zf0f@)1A!{Z'qu\u007f";
        objectArray[77] = "5\u001d\t8P\u000b)\u0007\u000bdJ\u001f9\u0004@uM\f?A\u001bbK\u0012)A-yN\u0011(:\u001a\u007fN\r";
        objectArray[78] = "I5}$?+U/\u007fx%?E,4i!7C)n$,.Oi|o,*S5\u007f$ 1B2voc\u0013I#of(\u001dG3\u007fm\",_";
        objectArray[79] = "I\u0017i\u0010<3\u000f\u0006t\u0013]\u03e1s\bm\u0003#=\u001a\u001dxG`BC\u0006q\r rK\rl\f]'\u000b\u0012k\u000342\u001eV(|";
        objectArray[80] = "HJ|y02\u000eI<\u001064\rJ!|\u0004fN\u0013\u007f\u0010jdHOxmk5KZF";
        objectArray[81] = "V\"W\no\u0007\u00103J\t\u000e\u03aal=S\u0019p\t\u0005(F]3";
        objectArray[82] = "M\u0006bcs\u0013^\u0000-aJ@J\u0017\u0004f rK\u0007#z,F]{ft0\u0012F\u001c9w2BW{4!{GEEb\u007f2\u0016&";
        objectArray[83] = "X \u0015\u0002\u007fT\u000b*\u001e\u000fNVZm\u0014\u0004\"d\u000e.KSu3O}\u0018R,A]+E\u0005N";
        objectArray[84] = "BAg\u0001gnF\u00073X]\u03f0:[6\u001b!c[^2\u0012g\u0007";
        objectArray[85] = "\u000eQ\u000fo]&\t\r\u0017p1'\u001aH\u000fl]\u0015J\u000bT61r\u001cP\u001ev\u0001z\u0017M\u001f\u000b";
        objectArray[86] = "\u0006B+R:B\u001f\u001c`\u0017SW\u000b\u0005;K?e_Aa\u0016SR]\t%E#K\u0003B`,1S\rC2\u001cj\nZE[";
        objectArray[87] = "FIt\\G>G\u001auR!jE\rQTExE+@w!?\u0017A`@Md\u0013\u001f4=";
        objectArray[88] = "a\b$Z.\u0011pZdRD\u0015p\u0017Y\u00048\u0004t\u0011B\u0007#\u0012\u001dQ&S+\u0013q\n\"\r\u007fnvQ(\r'P \u000fa\\D";
        objectArray[89] = "[\bwwH\u001b^\u0012,hp@\\\u0012,~\u0019Le\u001c,n\u001d*Z\u001e1o\u0014K_\u001a8)p";
        objectArray[90] = "Jp#w.\u001e\fa>tO\u057epo'd1\u0010\u0019z2 r";
        objectArray[91] = "\u0001[l(\u0014C\u0018\u0005'm}]\u0000\rx:*\nZ]%V\u001fR\nZufD\u000b]\\";
        objectArray[92] = "\u001d:1W\u0019\u0015HcoR\u0012(O3c\u0002\u0003cC7j\b\u001bIC5\u000eY^CY\"w\u000b_\u0013XS7Y\u001aUT7nR\u0011\u0016\u0018S~\u0016[COl\u007f\u0011\r\u0010$2e\u0010\u001cLE7a\u0019Z(";
        objectArray[93] = "t,\u0004#\u0001198\tdm\u0248\u0006fE1\u0010p\u007f4Da\u0011\u0001g=\u0002&\t`b9\u000b`m`m/\u0007>\fei&AZ\u000f`ml\u0012jT9:j{5\\`gg\u001cfVkjV";
        objectArray[94] = "\u0002\u0005!X}\u001bD\u0014<[\u001c\u01d18\u0001lV\"TJ\u00159[u";
        objectArray[95] = ">3\b\u0010-Fdm\u0014\u000f}8_\u0016&!\\b\u0007k\u000e\u0017q\u0004y1P\u000bnT";
        objectArray[96] = "\u0001/vSo\u001f\r5#R\u0005*&\u001e\u00005\u0005\u001a\u0017u{\u0005}\u0016\r z";
        objectArray[97] = "vxrm\u001eo0ion\u007f\u012eLeoc\u0010s+;|9\u0016";
        objectArray[98] = "Z_#f\u0001\u001dN\n.1?\u0013E\u0005\"#g\u0006_\u0015,4?U\u001b^.%S\u000e\u001f\u0000zX^\u0004]\u0012%9[\u0000TTA";
        objectArray[99] = "Z$w\u001e=\u0006\u001c5j\u001d\\\u0529`n5\u0019!\u0006\u0019<4I w\u00015r\u000e8\u0016\u00041{H\\\u0018Q?jC;K[4gr";
        objectArray[100] = "q@\u007f\u0007\u0003@#A/\u0006r\\,\u0002t\u001d\u001enxF.DI9{A$\u0015\u000fU EzAr";
        objectArray[101] = "\u00131&I\u0011\u000eI);\u001e*\u0001\u001a5\u0000FV\u0014\u00169\u001eSC\u0005\u0014I#H\u0016\u0015\u0015,=\u0014LUw";
        objectArray[102] = "\u00122du<\n\u0017(?j\u0004E\u001b+&|CUr.0hx_\u0013+4a>;\u00122du<\n\u0017(?j\u0004";
        objectArray[103] = "6.}w\u0018k\u007f`-z#+G\"$v]x{>zmQ\u0007:8!j\\;&f:f#";
        objectArray[104] = "P\u0018\u001f@K[AFDY(T@A_wOH:JAV\u0012Q\n\u0011\u0018\u0001\u00148XIK\u0007A\b\u0003\u0010\u001c\u0001(Z[C\u001aT\u0018\u0001\u0002\u0014\u001c=JYQ\u0012I\r\u0011\u0000\u0006\u0014 _IS\u0000A\u0010\u0004\u0010\u0004\u0006(B\\C\u0002S\u0018\u0019\u0005\u0014\u0004:IKDT\\[LOM\u00128[CYALY^GP\u0007(\u0002\u0005\u0018O@DY\u0001F\u001b=C\u0002\u000bFC\u0003\u0015\\B\u0017 ";
        objectArray[105] = "|2\u000fCD\u0002ndR\u0014&\u001d}#\n\u0016]ph9\t\u0014\u001a\u0002ka\u0012\u0018&\u0011o'\u001f\u0016G\u0014k.Yr";
        objectArray[106] = "G@QeF \nT\\\"*\u01565U\u001f}K!R\u0006\u0015vF\u0010DZM}Ut\rE@x*q^CRxKtZJ\u0014\u001cK{LFJ}N\u007fE\u0000.";
        objectArray[107] = "/\u0016\u0001\"FA|G\u000e9K&sJ\u0018'\u0011JA\u0017Z}O&/M\u0014}\u0017X-H\u0005\"\u001f&";
        objectArray[108] = ".E`(\u0001f|D0)pzs\u0007k2\u001cH'C3jH\u001f#\u0004jh\u0014&sGo8p/ \u0010v$\t}!@wU";
        objectArray[109] = "X]PW,\u0019\u0011B]RS\u0013HPWZ\u0004@\u0019\u0005\u00036\"\u001dJ\\LRk\u0002GY";
        objectArray[110] = "\"Ou.KL*\u0014l$B0z\u0012e;MUv\u0012r(D0y\u0015e{I\u0000\"L2} \t \u000fa*\\\u0001{\u0016k# ";
        objectArray[111] = "\u001b4hNR5\u0013k8W\u001d\u000f^kmADb\"g8\u001fNl\u001c1fV\u001f\u000f";
        objectArray[112] = "\u000eAi~\u0019#\t\tnhYZ\u02b1yvz^&S\u0018s~W`7";
        objectArray[113] = "\u0003 \u001a\f,Z\u000b+\u0007\rQ\u000f^7\u001e\u001a==\nsGAkjQ*\u0015G8Z\nsBAQ\bR D\u0014aS\u000bwB}3\u000bXq\u0017MhR\u000fw~M:\u000eB6NE1\u0013CK";
        objectArray[114] = "X\u0017\u001b\u0000\u0013)\u0005DURy/XS`<\u0015'_I\u0016N\u0016\u007fDE*";
        objectArray[115] = "\u0007o\nRE\t\u0016=JZ/\u0018\u001aj[*S\u001b\u001e\fG\u0014\u0014\u001d\u00103F\u0013BN{m\\\u0012S\u0012\u001ahX\u001b\u0015v\u001agN\u0017K\u0017\u001fcGQ/LD<X\u0016C\u0017@b\fk";
        objectArray[116] = "1G:+:`9L'*G.hH#7<P8\u0013b;?a8A7''P";
        objectArray[117] = "Dr>SO#Ly#R2v\u0019e:E^DM!c\u001f\t\u0013Dr>SO#Ly#R2";
        objectArray[118] = "<\f:,R\u0019tXi+\u0003z~\u000e+U_\u0006d\r&\u0013Y\u0011|\u001f3r\\\u0015uYWx\u0002Kk\u0000i.\\\u0002:c";
        objectArray[119] = "]p\u000b\u001flt\u001ba\u0016\u001c\r\u0138g3L\bbn\u001b;\u0017\u0011hg";
        objectArray[120] = "!:Qm#!g+LnB\u04e4\u001b%U~</r0@:\u007f";
        objectArray[121] = "B\u001c\u0007%\u001e<\u0007VN\"Y\r\u001eA@:Fa,\u0015\u0004e\u001e\rB\u001cF'Qi\u001b\u0017Md\u001d\r";
        objectArray[122] = ";\u001a\u001aPTFaJ\u0001QT6lE\u001eYCa;\u001cJ\u0004\u00136;\u0019JX\u0011K:HIM";
        objectArray[123] = "o\u001e!'*DnM )L\u0004lZ\u0006&!\u001al}+ '\u007f`M#:(\u001eeI*|L\u00119]; w\u0010j\\5F";
        objectArray[124] = "Z\u001f\u0011\u000f\u0013\u007f\u0012KB\bB\u001c\u0019\u001d\u0013Q\u0002`\u000e\n']\u0005`\u0002\u0016\u0013Ky%\f\nGP\u001ez\u000f\b\u0017AywYA\u0012SG!\u0007\bC0";
        objectArray[125] = "R\f$\tHkNL&\u000e(:DLE\u0016T<UQx\u0017m<OYp\u001cRU\u0010\u000bt\u0000\u0018*V[|L\u0016U";
        objectArray[126] = "\u0018jq1\frO2, \u0018JDnk;\u001b&v9(kAp!:*b\u0019t\\;{a\fJ@hn'\u0018+Elga|";
        objectArray[127] = "yD!t\u0001B`\u001aj1h\\x\u00125f?\u000b\"Bi\n\nSrE8:Q\n%C";
        objectArray[128] = "fl}AL\u000e }`B-4\\&?FP\u000e%t>\u0016Q";
        objectArray[129] = "?\u000e\u0010a\u001d4.PKx~;/WPV\u0019'U\u000e\u0011w\u0003&,\\\u0010'\u0002W4UV`\u001a61Q_&~6>GSx\u001f3:N\u0015\u001cDheQRp\u001fl;\u0005/wDf;]\u0011!\u001a/j>";
        objectArray[130] = "x^k\u0007T<l\u000bfPj4k\u0014dEj%<^gZTsb\u001769";
        objectArray[131] = "!-j\u0010r\u0003|~$B\u0018\u0005!i\u0012,t\r&sg^wU=\u007f[";
        objectArray[132] = "N\u0001\n!E\u001b\u001dP\u0005:H|\u0012]\u0013$\u0012\u0010 \u0000T~M|G\u000e\u00049\u0004\u0005\u0015\u000fT8uE\u001eV\u00054M\u0012F\u000b\u0014 u";
        objectArray[133] = "%s:X%VwrjYTJx11B8x,ui\u0014o/%&5T)\u001f--(UT\u001f+&,T-M*v-%";
        objectArray[134] = "9vS%Fj\u007fgN&'\u04ce\u00035\u00142Hp\u007f=O+By";
        objectArray[135] = "!5\u0011_\b:$vN\u0003n\u015e\u0018wRZS=yr\u0011\u0005\u000f";
        objectArray[136] = "KFR4\u000fYKLS3T)\f\u0015\u000e \u0006n\u001c|Sg\u0006I\nG\u00177PN\u0017|SgS@\u0016\fSmRGM|";
        objectArray[137] = "\u0001\"3\u001a,:S#c\u001b]&\\`8\u00001\u0014\b$`WdCW %X;3[-f\u0015]s\u000fw%\u0016$!\u000e'$g";
        objectArray[138] = "\"\t=FD\u000e3Wf_'\u0007%Vc]'\u000b/\u0005yYB\u0015s_9;LWyWa\u0005\u001a\t0\u0006\u0002";
        objectArray[139] = "8S,\u007fMG~B1|,\u01e5\u0002N1qC[e\u0010\"+E";
        objectArray[140] = "<q[\u0006hb-#\u001b\u000e\u0002r-n=Rfp+n\u000bSBz<x\u000fEYy'nf\u0005=-/o\n^9s{\u0012";
        objectArray[141] = "S\u0015\u001eC3\n\u0000\u001f\u0015N\u0002\bQX\u001fEn:\u0005\u001b@\u0012:m\fO\u001bS\u007f]\u0004D\u0006R\u0002";
        objectArray[142] = "$\u0010\u0010Mr0,\u001b\rL\u000fgn\u0017\u0015Zfd\u0014AK\f`}x\u001aOR4\u0000";
        objectArray[143] = "rO\u007fk`U.C )a,\u04d6% /qQ:\\r.!PK\u0015{ukQ{\u001dphj,*Nim~M/J`+\u001aLpUnxjU.\u001e+\u0011";
        objectArray[144] = "\tA\u0006\u00162~\u0001\u001eV\u000f}DQ\u00020\u0011/+T\u0014\u0000v!/I\u0005\b\u0017$+@Cl";
        objectArray[145] = ";\u0011^\u0014J\u0012i\u0001Y\u0001Ik~\u000bK\u001cQ\u0013k\u000bO\u001cA\u001a\u0002HO\u0006ZP{\u0014M\u001aX\u0004\u0002K\u001dJE\u0016n\u0010\u0019\u0014\u0011k;\u001c^\n\u0011\u0012g\u001eB\bEk";
        objectArray[146] = "+-!A\u007f7y,q@\u000e+vo*[b\u0019\"+p\u00022N!,zSs\"z($\u0007\u000e";
        objectArray[147] = "\u000f:5\u0007\u001d\u001bUj.\u0006\u001dkXe1\u000e\n<\f>d[^k\u000f9e\u000fX\u0016\u000ehf\u001a";
        objectArray[148] = "\u0001\u001f\u001b\n%@]\u001d\u0007\bq9s#.<\u001e\u0000U\u000e\u0017Ag\\W\u0012\u0015\u0015";
        objectArray[149] = ":OWc\u0019B+\u0011\fzzL6\u0013hu@\u0010>\u001cV#\u001eYo\u007f";
        objectArray[150] = "qFDry\t)\u000e\u00100\u0014\u023cO\u0001\u0015ih\u001f CE2e";
        objectArray[151] = "jy[\u001e\r_1\"MH\u0017<-,Q\n\u0011{=E\u000fHLS.)TL\u0012\u0007S|\t\u0019\u0015M0'R\u000fCWS";
        objectArray[152] = "r\u0000lL%=a\u0006#N\u001cht\u0001\u000f]xzt}=Sva%\u000f>\u000bmm\u0019";
        objectArray[153] = "c}j\u0005KJ%lw\u0006*\u053cY7(\u0002WJ e)RV;ilr\u0018W\u000bago\u0019*Va6*\u0003C\u000b2xxi";
        objectArray[154] = "#j+2M)38:(s\u0004Y.d<\fv8>6-\u0016";
        objectArray[155] = "\u001b'0\u0007Yr\u001c{(\u00185s\u000f>0\u0004YAYym\\\f\u0016\u0002y \u001d\\f\u001b'kX5";
        objectArray[156] = "O]a\u001e\u001eYS\u001dc\u0019~\bY\u001d\u001c\u0001\u0002\u0006Z\u00001\u000f\u0002\u0006S\u0007\u001f\u000f\u0018\u000e[\f f\u0002]JZa\r\u0006\u001b\u000eZZ";
        objectArray[157] = "PI\rbh\u0006\u0016X\u0010a\t1jT\u0010lf\u001a\r\n\u00036`";
        objectArray[158] = "\u0006.\u0001N;X\u0003m^\u0012]\u017d?o\u0006C2DS4\u0002\u001df9";
        objectArray[159] = "4BN\u001f9]&\u0007N\b\u0004R*\u0015T\u0018S\u0005uH\u000ft=\r.\u001d\u0000\u0013n\\!\u0006\r";
        objectArray[160] = "B9\u0011I[?F\u007fE\u0010a\u0273::P\u0010\u0002lS>\u0016D[";
        objectArray[161] = "sP1S\rOw\u0016uS6_b\f#hKO>V%\u0010GUkWO\u0015QFq\u0015s\t\u000f]}j$R\u0007JlTr\fN\u001b\u000f";
        objectArray[162] = "/@W\u000fn\u001d(\u001cO\u0010\u0002\u001c;YW\fn.i\u001e\u000e[3y6\u001eG\u0015k\t/@\fP\u0002";
        objectArray[163] = "\u0015R\u0003M\b!E\u0011\u0006\u001dlvI@\u0006\u001c;!\u0011\u0011\\Kl%WL_\u0014Uu\u0014I\u000f";
        objectArray[164] = "S}#*aZ\te>}ZUZy\u001a!<VZ\u007f-6ZP\u0007:=/9AYa$L";
        objectArray[165] = "y\u000fum&ekJuz\u001bjgXojL=9\u000b6\u0006k9{\u0004:|~vt\t";
        objectArray[166] = "&++!\u0015G`:6\"t\u027b\u001c4/2\nIu!:vI";
        objectArray[167] = "N:\bq,H\u00126W3-1\u043fPW5=L\u0006)\u00054mMw`\fo'LGh\u0007r&1\u0016;\u001ew2P\u0013?\u00171V";
        objectArray[168] = "CdX[\u001e\u0016R6\u0018St\u0006R{$\u001e\u0019\ft`\u0018\u0004\biOx^\t\u001fVN\u007f\bZt\bT~\u0019\u0006\u0015\rPw_b\u0015\u0002F{\u0001\u0003\u0010\u0006O=eXKYPz\t\u0003O\u0007\u0004\u0007";
        objectArray[169] = "|\\g\u0010rB)\u00059\u0015y\u007f$N\u0002Cs\u001b,^5Do\u0012E\u0005fEv\u000e<Wg\u0015w\u007f$^!Ro\u001e!Z(\u0014\u000b";
        objectArray[170] = "p`\u0012;}X9\u007f\u001f>\u0002R`m\u00156U\u000119IZs\\ba\u000e>:Cod";
        objectArray[171] = "\btT@lP\u0011*\u001f\u0005\u0005N\t\"@RR\u0019Sr\u001e>gA\u0003uM\u000e<\u0018Ts";
        objectArray[172] = "\u001b\u0014.X\u0013+\u0013\u001f3YnuJ\u0012.E9\"\u0012Gq\u0012n+@\u001b;T^#K\u0006:";
        objectArray[173] = "\u0002NbA|J\u0010\u0018?\u0016\u001eV\u001bOj\u001cI\u0001A\u00194pfT\u0016\u0013l\u0002t\u0002KD";
        objectArray[174] = "\u001bn/%X!\u0019k>zP_Gi#\u007f^3u=f.\u0004e\"4atD.[f`$E_Co&c]>Fk/%9";
        objectArray[175] = "VN%:\r%\u0010_89l\u018el\u000422\u001d)\\\f9/\u001c";
        objectArray[176] = "=l:\u0010\u00107\u007f\u007fz\u0018SZkmx1\b=oc^\u0016\u00051d\u0000f\u001a\u0007`m0=CPf\u0004";
        objectArray[177] = "y=:\u0019Pn)~?I49%/?Hcn}~e\u00184j;#f@\r:x&6";
        objectArray[178] = "c* 8Etdb'.\u0005\r\u02f2\u0012go\u0005bdk`'\u0002t$";
        objectArray[179] = "_orCm]F19\u0006\u0004HR(bZhz\u0006l8\u0006\u0004O^?8T4\u0014\u0007h>=fLTnk\r=\u0015\u0003h\u0002_eF\u0005=2\u0004<\u0011\u0003Tb\u0006tSV${X?\u0016?";
        objectArray[180] = "A4\u001b\u0011/@A>\u001a\u0016t0\u0016jD\u00117n\u0011j^\u0015K\tBcC\u0000pM\u00125D\u001dK";
        objectArray[181] = "fd\u0019D/\u0018 4\u0011\b!g>$6Rx\u0004>9\u001d|cg0n\u0013T.\u0000cd\u0018Y\u001f\u00064&\u000eQ~\u00030/H5";
        objectArray[182] = "\u0003c\u000e-*b\u00031\u00111aZUb\u000e\u00037&[s\u0003Nh6EtBvle_n\nN";
        objectArray[183] = "Jl|Dn\u001e\u0018m,E\u001f\u0002\u0017.w^s0Cj-\u0007'g@m'Vb\u000b\u001biy\u0002\u001f";
        objectArray[184] = "\u0007OZ\u0003\u001dG\u0015\nZ\u0014 H\u0019\u0018@\u0004w\u001fGO\u0018hYC\u0018\u0011H\f^\u001f\u0000\u000e";
        objectArray[185] = "\u0007\u0015rL\tSA\u0004oOh\u01ed=\boB\u0007OZV|\u0018\u0001";
        objectArray[186] = "4&o_k\u0019r7r\\\n\u0136\u000e2+Hk\u000e53xIe";
        objectArray[187] = "|AMfu%,\u0002H6\u0011r SH7F%x\u0002\u0012d\u0011!>_\u0011?(q}ZA";
        objectArray[188] = "N(Tx=v\u001d\"_u\ftLeU~`F\u0018&\n)0\u0011A\"EgeaX|\u000e\"\f";
        objectArray[189] = "\r\"\u0015jx\u0011Vy\u0003<brUx\u0007]`\u0016Is{96B[c\u0017b2\u001c\u000f\u001e";
        objectArray[190] = "-\u0011\u001b\u0018fr?GFO\u0004n4\u0010\u0013ES9nFL)|l9L\u0015[n:d\u001b";
        objectArray[191] = "\u001a:%Y+\u0007\\+8ZJ\u001f {>K'\u000eO0`\tqv\u001b''X2\u0019Pye\u000eJ";
        objectArray[192] = "\u0010iwQ\u0004\r\u0015*(\rb\u0537)s$\u0015\u001e\bHv \u001cXl";
        objectArray[193] = "vf+Sk_0w6P\n\u00fcL\u007fh\u00072\u0012unf\u0006t";
        objectArray[194] = "Nqn*7\u0003F,erF^S4u*=3F.v(zAEvm$FRA0`*'WE9&N";
        objectArray[195] = "H4|\u001cg&Mw#@\u0001\u038dqu{\u0011n:\u001d.\u007fO:G";
        objectArray[196] = "\u0002/\u001bGee\nr\u0010\u001f\u0014\u0015!M(qS\u0013:^-#pm\u0014s\u0018\u0013x0\u001f+";
        objectArray[197] = "lP\u0013a\u0000y2AMmx~=B\u00176\u0014Lo\u000fO`x&>\u0004\u0010/\u0011tmDHQ";
        objectArray[198] = "\u001e^\\$\\\u001fK\u000fXbN`\u000bcO=C\u001eX_ScX\u0012'\u001eU8_\u001f\u001b\u0002\u000b#S`";
        objectArray[199] = "y]\u0007!!z)\u001e\u0002qE-%O\u0002p\u0012z}\u001eX!E~;C[x|.xF\u000b";
        objectArray[200] = "Ry^ NF\u0001sU-\u007fDP4_&\u0013v\u0004w\u0000~@!\rvT<\u000eX_w\u0004=\u007f";
        objectArray[201] = "\u0016A9^\u000fq@\u0001;Z\u0003\u0016J\u0017@YKhDA!K\u000ehS";
        Object[] objectArray2 = objectArray;
        objectArray[202] = "\u000bb\\'/oM2Tk!\u0010O![?c}h>K?cqU?79.qShPj$z^Y\u000elrpJbJ<$wWY\\l.~Qg\n2g/2";
    }

    private static Class calcClass_770(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoWither.calcInt_1068(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoWither.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2310(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2311(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2312(long l, long l2) {
        int n = AutoWither.calcInt_1068(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoWither.calcClass_770(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoWither.calcClass_770(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoWither.calcField_2310(clazz3, string2, clazz2)) != null) {
                    AutoWither.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoWither.calcField_2311(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoWither.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoWither.calcClass_770(1388898447675203L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2310(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2311(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2312(long l, long l2) {
        int n = AutoWither.calcInt_1068(l, l2);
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
                clazz3 = AutoWither.calcClass_770(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoWither.calcClass_770(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoWither.calcMethod_2310(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoWither.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoWither.calcClass_770(1388898447675203L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoWither.calcMethod_2311(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoWither.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoWither.calcClass_770(1388898447675203L, 0L);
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

    private static MethodHandle calcMethodHandle_770(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e9' || c == '\u00e7' || c == 'I' || c == '\u00a5') {
                field = AutoWither.calcField_2312(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoWither.calcMethod_2312(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1073(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoWither.calcMethodHandle_770(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1223(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoWither.class, "calcObject_1072", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoWither.class, "calcInt_1067", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoWither.class, "calcObject_1073", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

