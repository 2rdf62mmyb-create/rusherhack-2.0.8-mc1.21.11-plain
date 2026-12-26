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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.level.block.AbstractSkullBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.Mode20;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class SelfBlock
extends ToggleableModule {
    private final EnumSetting<Mode20> enumSetting;
    private long longValue;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private boolean boolValue;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private BlockPos BlockPos;
    private final BooleanSetting booleanSetting_6;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final long longValue_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void onDisable() {
        long l = longValue_1 ^ 0x781B76A93C1CL;
        this.boolValue = 3 >> 2;
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive object) {
        block0: {
            long l = longValue_1 ^ 0x6A4A6C6FF4CCL;
            SelfBlock selfBlock = object2;
            Object object2 = object;
            object = selfBlock;
            if (!(((EventPacket)object2).getPacket() instanceof ClientboundPlayerPositionPacket)) break block0;
            ((ToggleableModule)object).toggle();
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        block11: {
            block12: {
                block13: {
                    block10: {
                        var2_3 = SelfBlock.longValue_1 ^ 139800781071639L;
                        var4_4 = FastBreak.getStringArray_12();
                        var5_5 = this;
                        cfr_temp_0 = System.currentTimeMillis() - var5_5.longValue - SelfBlock.longValue_2;
                        v0 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                        if (var4_4 != null) {
                            if (v0 >= 0) {
                                v1 = var5_5;
                                4933595265146270631L ^ var2_3;
                                v1.sendNotification(NotificationType.ERROR, "Timed out!");
                                v1.toggle();
                                return;
                            }
                            v0 = (long)((Mode20)var5_5.enumSetting.getValue()).equals((Object)Mode20.NORMAL);
                        }
                        if (var4_4 == null) break block10;
                        if (v0 == false) break block11;
                        v0 = var5_5.getInt_59();
                    }
                    var1_2 = v0;
                    if (v0 == -1) {
                        v2 = var5_5;
                        6327132491069264651L ^ var2_3;
                        v2.sendNotification(NotificationType.INFO, "You do not have any blocks in your hotbar!");
                        v2.toggle();
                        return;
                    }
                    var7_6 = Globals.Minecraft;
                    var10_7 = var7_6.player;
                    var13_8 = ((Player)var10_7).inventoryMenu.method_7611((int)var1_2);
                    var16_9 = var13_8.method_7677();
                    v3 = var6_10 = var16_9.method_7909();
                    if (var4_4 == null) ** GOTO lbl39
                    if (v3 instanceof BlockItem) {
                        v3 = var6_10;
lbl39:
                        // 2 sources

                        var19_11 = (BlockItem)v3;
                        var22_12 = var19_11.method_7711();
                        var28_13 = Globals.Minecraft;
                        var27_14 = var5_5.BlockPos;
                        var26_15 = var28_13.level;
                        var25_16 = var22_12.method_9564();
                        this = ((BlockBehaviour.class_4971)var25_16).method_26220((BlockGetter)var26_15, var27_14);
                        v4 /* !! */  = this;
                    } else {
                        this = Shapes.method_1077();
                        v4 /* !! */  = this;
                    }
                    v5 = v4 /* !! */ .method_1110();
                    if (var4_4 == null) break block12;
                    if (v5 != 0) break block13;
                    var31_17 = Globals.Minecraft;
                    var35_18 = this.method_1107().method_996(var5_5.BlockPos);
                    var34_19 = var31_17.level;
                    v5 = (int)((CollisionGetter)var34_19).method_18026(var35_18);
                    if (var4_4 == null) break block12;
                    if (v5 == 0) break block11;
                }
                v5 = v6 = var5_5.boolValue;
            }
            if (var4_4 != null) {
                if (v6 == 0) {
                    var5_5.boolValue = 5 >> 2;
                    return;
                }
                v6 = var1_2;
            }
            var5_5.doInt_6(v6, (boolean)(3 ^ 3));
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private Vec3 getclass_243() {
        var1_1 = SelfBlock.longValue_1 ^ 136973638470161L;
        var6_2 = this;
        var9_3 = Globals.Minecraft;
        var12_4 = var9_3.player;
        var4_5 = ((Entity)var12_4).method_73189();
        var5_6 = 5 >> 3;
        this = var4_5.method_1031(0.0, 1.0, 0.0);
        var3_7 = FastBreak.getStringArray_12();
        do lbl-1000:
        // 3 sources

        {
            block0 : switch (var5_6) {
                case 0: {
                    v0 /* !! */  = var4_5;
lbl15:
                    // 2 sources

                    while (true) {
                        this = v0 /* !! */ .method_1031(2.5, 0.0, 0.0);
                        v1 = var5_6;
                        break block0;
                        break;
                    }
                }
                case 1: {
                    this = var4_5.method_1031(-2.5, 0.0, 0.0);
                    v1 = var5_6;
                    break;
                }
                case 2: {
                    this = var4_5.method_1031(0.0, 0.0, 2.5);
                    v1 = var5_6;
                    break;
                }
                case 3: {
                    this = var4_5.method_1031(0.0, 0.0, -2.5);
                }
                default: {
                    v1 = var5_6;
                }
            }
            if (v1 == 3) {
                return this;
            }
            ++var5_6;
            var7_11 = WorldUtils.getBlockPos((Vec3)this).method_10084();
            var8_12 = var7_11.method_10084();
            var23_20 = Globals.Minecraft;
            var27_22 = var7_11;
            var26_21 = var23_20.level;
            var30_23 = Globals.Minecraft;
            var17_16 = var7_11;
            var16_15 = var30_23.level;
            var15_14 = ((Level)var26_21).method_8320(var27_22);
            v2 = ((BlockBehaviour.class_4971)var15_14).method_26234((BlockGetter)var16_15, var17_16);
            if (var3_7 == null) continue;
            if (v2) ** GOTO lbl-1000
            var33_8 = Globals.Minecraft;
            var37_10 = var8_12;
            var36_9 = var33_8.level;
            var40_13 = Globals.Minecraft;
            var22_19 = var8_12;
            var21_18 = var40_13.level;
            var20_17 = ((Level)var36_9).method_8320(var37_10);
            v2 = ((BlockBehaviour.class_4971)var20_17).method_26234((BlockGetter)var21_18, var22_19);
        } while (v2);
        v0 /* !! */  = this;
        ** while (var3_7 == null)
lbl59:
        // 1 sources

        return v0 /* !! */ ;
    }

    public SelfBlock() {
        long l = longValue_1 ^ 0x2D324AA421B7L;
        SelfBlock selfBlock = this;
        long cfr_ignored_0 = 0x5C265A777072C983L ^ l;
        long cfr_ignored_1 = 0x3426ABEA76E6D36FL ^ l;
        super("SelfBlock", "Glitches you inside of a block", ModuleCategory.WORLD);
        SelfBlock selfBlock2 = this;
        long cfr_ignored_2 = 0x70D47AEBA73FADE6L ^ l;
        this.enumSetting = new EnumSetting<Mode20>("Mode", Mode20.INSTANT);
        SelfBlock selfBlock3 = this;
        long cfr_ignored_3 = 0x768AE0586BA2B910L ^ l;
        selfBlock2.booleanSetting_4 = new BooleanSetting("InsideCheck", (2 ^ 3) != 0);
        SelfBlock selfBlock4 = this;
        long cfr_ignored_4 = 0x8ED9482D3B19AD7L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Rotate", 3 >> 1);
        SelfBlock selfBlock5 = this;
        long cfr_ignored_5 = 0x1DC963114F81AFFDL ^ l;
        this.booleanSetting_6 = new BooleanSetting("Center", (3 & 4) != 0);
        SelfBlock selfBlock6 = this;
        long cfr_ignored_6 = 0x2A0D4D9C9A6B7A95L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Only", (2 ^ 3) != 0);
        SelfBlock selfBlock7 = this;
        long cfr_ignored_7 = 0x50F48D4A1DFB6267L ^ l;
        this.booleanSetting_5 = new BooleanSetting("Obsidian", 3 >> 1);
        SelfBlock selfBlock8 = this;
        long cfr_ignored_8 = 0x5815BE43A6DA77FFL ^ l;
        this.booleanSetting_2 = new BooleanSetting("EnderChests", 5 >> 2);
        SelfBlock selfBlock9 = this;
        long cfr_ignored_9 = 0x753DD7B9B2D74C4CL ^ l;
        this.booleanSetting = new BooleanSetting("Skulls", (4 ^ 5) != 0);
        this.longValue = System.currentTimeMillis();
        this.BlockPos = net.minecraft.core.BlockPos.ZERO;
        selfBlock.boolValue = 5 >> 3;
        selfBlock.setNotify(3 >> 2);
        Setting[] settingArray = new Setting[3];
        settingArray[2 & 5] = this.booleanSetting_5;
        settingArray[2 ^ 3] = this.booleanSetting_2;
        settingArray[2] = this.booleanSetting;
        selfBlock.booleanSetting_1.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4];
        settingArray2[2 & 5] = this.booleanSetting_4;
        settingArray2[5 >> 2] = this.booleanSetting_3;
        settingArray2[2] = this.booleanSetting_6;
        settingArray2[3] = this.booleanSetting_1;
        this.registerSettings(settingArray2);
    }

    private void doInt_6(int n, boolean bl) {
        SelfBlock selfBlock;
        int n2;
        InteractionHand class_12682;
        SelfBlock selfBlock2;
        block7: {
            block6: {
                boolean bl2;
                block5: {
                    long l = longValue_1 ^ 0x16C0D835379EL;
                    String[] stringArray = FastBreak.getStringArray_12();
                    int n3 = n;
                    selfBlock2 = this;
                    long cfr_ignored_0 = 0x367843E81EC6A15L ^ l;
                    class_12682 = n3 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                    n2 = InventoryUtils.getSelectedHotbarSlot();
                    if (class_12682 == InteractionHand.MAIN_HAND) {
                        long cfr_ignored_1 = 0x2D9623E1E26BFBBEL ^ l;
                        InventoryUtils.setHotbarSlot(n3 - 36);
                    }
                    bl2 = bl;
                    if (stringArray == null) break block5;
                    if (bl2) break block6;
                    selfBlock = selfBlock2;
                    if (stringArray == null) break block7;
                    bl2 = (Boolean)selfBlock.booleanSetting_3.getValue();
                }
                if (bl2) {
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    LocalPlayer class_7464 = SaveAllCommand.player;
                    Minecraft class_3105 = Globals.Minecraft;
                    LocalPlayer class_7465 = class_3105.player;
                    ServerboundMovePlayerPacket.class_2831 class_28312 = new ServerboundMovePlayerPacket.class_2831(((Entity)ChatTypeDecoration).method_36454(), 90.0f, ((Entity)class_7464).method_24828(), ((Entity)class_7465).horizontalCollision);
                    ClientPacketListener TrapezoidHeight = class_7462.connection;
                    ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28312);
                }
            }
            selfBlock = selfBlock2;
        }
        BlockPos class_23382 = selfBlock.BlockPos.method_10074();
        boolean bl3 = 3 >> 1;
        InteractionHand class_12683 = class_12682;
        BlockHitResult class_39652 = new BlockHitResult(BlockHitResultUtil.calcclass_243_7(class_23382, Direction.UP), Direction.UP, class_23382, (2 & 5) != 0);
        HolderUtil.calcBool_163(class_39652, class_12683, bl3);
        InventoryUtils.setHotbarSlot(n2);
        class_23382 = selfBlock2.getclass_243();
        Minecraft SaveOffCommand = Globals.Minecraft;
        LocalPlayer class_7466 = SaveOffCommand.player;
        Minecraft SaveOnCommand = Globals.Minecraft;
        LocalPlayer class_7467 = SaveOnCommand.player;
        ServerboundMovePlayerPacket.class_2829 class_28292 = new ServerboundMovePlayerPacket.class_2829(class_23382.x, class_23382.y, class_23382.z, (3 ^ 3) != 0, ((Entity)class_7467).horizontalCollision);
        ClientPacketListener VeryBiasedToBottomHeight = class_7466.connection;
        ((ClientCommonPacketListenerImpl)VeryBiasedToBottomHeight).method_52787((Packet)class_28292);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void onEnable() {
        var1_1 = SelfBlock.longValue_1 ^ 96445781391677L;
        var3_2 = FastBreak.getStringArray_12();
        var4_3 = this;
        var10_4 = Globals.Minecraft;
        v0 = var10_4.player;
        if (var3_2 != null) {
            if (v0 == null) {
                var4_3.toggle();
                return;
            }
            var13_5 = Globals.Minecraft;
            v0 = var13_5.player;
        }
        var16_6 = v0;
        this = ((Entity)var16_6).method_24515().method_25503();
        var19_7 = Globals.Minecraft;
        var22_8 = var19_7.player;
        var25_9 = Globals.Minecraft;
        var28_10 = var25_9.player;
        cfr_temp_0 = Math.abs(((Entity)var22_8).method_23318() - Math.floor(((Entity)var28_10).method_23318())) - 0.2;
        v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
        if (var3_2 != null) {
            if (v1 > 0) {
                this = this.method_10084();
            }
            var4_3.longValue = System.currentTimeMillis();
            v1 = (double)((Boolean)var4_3.booleanSetting_4.getValue()).booleanValue();
        }
        if (var3_2 != null) {
            if (v1 != false) {
                var320_11 = Globals.Minecraft;
                var324_12 = this;
                var323_13 = var320_11.level;
                var31_14 = ((Level)var323_13).method_8320((BlockPos)var324_12);
                v1 = (double)((BlockBehaviour.class_4971)var31_14).method_51367();
                if (var3_2 != null) {
                    if (v1 != false) {
                        6013630741564399566L ^ var1_1;
                        v2 = var4_3;
                        v2.sendNotification(NotificationType.ERROR, "You are already inside of a block!", v2.booleanSetting_4.hashCode());
                        v2.toggle();
                        return;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                var34_15 = Globals.Minecraft;
                var37_16 = var34_15.player;
                v1 = (double)((Entity)var37_16).method_24828();
            }
        }
        if (var3_2 != null) {
            if (v1 == false) {
                v3 = var4_3;
                4896529787091359217L ^ var1_1;
                v3.sendNotification(NotificationType.ERROR, "You must be on the ground to toggle this!");
                v3.toggle();
                return;
            }
            v1 = var4_3.getInt_59();
        }
        v4 = var5_17 = v1;
        if (var3_2 != null) {
            if (v4 == -1) {
                v5 = var4_3;
                7427110976412915589L ^ var1_1;
                v5.sendNotification(NotificationType.ERROR, "You do not have any blocks in your hotbar!");
                v5.toggle();
                return;
            }
            v4 = (double)((Boolean)var4_3.booleanSetting_6.getValue()).booleanValue();
        }
        if (var3_2 != null) {
            if (v4 != false) {
                v6 = this;
                var6_18 = (double)v6.method_10263() + 0.5;
                var8_19 = (double)v6.method_10260() + 0.5;
                var40_20 = Globals.Minecraft;
                var43_21 = Globals.Minecraft;
                var46_22 = var43_21.player;
                var54_23 = var8_19;
                var52_24 = ((Entity)var46_22).method_23318();
                var50_25 = var6_18;
                var49_26 = var40_20.player;
                ((Entity)var49_26).method_5814(var50_25, var52_24, var54_23);
                var58_27 = Globals.Minecraft;
                var61_28 = var58_27.player;
                var64_29 = Globals.Minecraft;
                var67_30 = var64_29.player;
                var70_31 = Globals.Minecraft;
                var73_32 = var70_31.player;
                var77_33 = new ServerboundMovePlayerPacket.class_2829(var6_18, ((Entity)var67_30).method_23318(), var8_19, (boolean)(4 ^ 5), ((Entity)var73_32).horizontalCollision);
                var76_34 = var61_28.connection;
                ((ClientCommonPacketListenerImpl)var76_34).method_52787((Packet)var77_33);
            }
            var4_3.BlockPos = this.method_10062();
            v4 = ((Mode20)var4_3.enumSetting.getValue()).ordinal();
        }
        switch (v4) {
            case 0: {
                var80_35 = Globals.Minecraft;
                var83_36 = var80_35.player;
                ((LivingEntity)var83_36).method_6043();
                var4_3.boolValue = 5 >> 3;
                return;
            }
            case 1: {
                var86_37 = Globals.Minecraft;
                var89_38 = var86_37.player;
                var92_39 = Globals.Minecraft;
                var95_40 = var92_39.player;
                var98_41 = Globals.Minecraft;
                var101_42 = var98_41.player;
                var104_43 = Globals.Minecraft;
                var107_44 = var104_43.player;
                var110_45 = Globals.Minecraft;
                var113_46 = var110_45.player;
                var117_47 = new ServerboundMovePlayerPacket.class_2829(((Entity)var95_40).method_23317(), ((Entity)var101_42).method_23318() + 0.42, ((Entity)var107_44).method_23321(), 3 >> 2, ((Entity)var113_46).horizontalCollision);
                var116_48 = var89_38.connection;
                ((ClientCommonPacketListenerImpl)var116_48).method_52787((Packet)var117_47);
                var120_49 = Globals.Minecraft;
                var123_50 = var120_49.player;
                var126_51 = Globals.Minecraft;
                var129_52 = var126_51.player;
                var132_53 = Globals.Minecraft;
                var135_54 = var132_53.player;
                var138_55 = Globals.Minecraft;
                var141_56 = var138_55.player;
                var144_57 = Globals.Minecraft;
                var147_58 = var144_57.player;
                var151_59 = new ServerboundMovePlayerPacket.class_2829(((Entity)var129_52).method_23317(), ((Entity)var135_54).method_23318() + 0.753, ((Entity)var141_56).method_23321(), 5 >> 3, ((Entity)var147_58).horizontalCollision);
                var150_60 = var123_50.connection;
                ((ClientCommonPacketListenerImpl)var150_60).method_52787((Packet)var151_59);
                var154_61 = Globals.Minecraft;
                var157_62 = var154_61.player;
                v7 = var157_62.connection;
                var160_63 = Globals.Minecraft;
                var163_64 = var160_63.player;
                var166_65 = Globals.Minecraft;
                var169_66 = var166_65.player;
                var172_67 = Globals.Minecraft;
                var175_68 = var172_67.player;
                var178_69 = Globals.Minecraft;
                var181_70 = var178_69.player;
                v8 = v9 = new ServerboundMovePlayerPacket.class_2829(((Entity)var163_64).method_23317(), ((Entity)var169_66).method_23318() + 1.0, ((Entity)var175_68).method_23321(), 3 >> 2, ((Entity)var181_70).horizontalCollision);
                if (var3_2 == null) ** GOTO lbl186
                var185_71 = v9;
                var184_72 = v7;
                ((ClientCommonPacketListenerImpl)var184_72).method_52787((Packet)var185_71);
                if (!((Boolean)var4_3.booleanSetting_3.getValue()).booleanValue()) ** GOTO lbl171
                var188_73 = Globals.Minecraft;
                var191_74 = var188_73.player;
                var194_75 = Globals.Minecraft;
                var197_76 = var194_75.player;
                var200_77 = Globals.Minecraft;
                var203_78 = var200_77.player;
                var206_79 = Globals.Minecraft;
                var209_80 = var206_79.player;
                var212_81 = Globals.Minecraft;
                var215_82 = var212_81.player;
                var218_83 = Globals.Minecraft;
                var221_84 = var218_83.player;
                var225_85 = new ServerboundMovePlayerPacket.class_2830(((Entity)var197_76).method_23317(), ((Entity)var203_78).method_23318() + 1.16, ((Entity)var209_80).method_23321(), ((Entity)var215_82).method_36454(), 90.0f, (boolean)(3 ^ 3), ((Entity)var221_84).horizontalCollision);
                var224_86 = var191_74.connection;
                ((ClientCommonPacketListenerImpl)var224_86).method_52787((Packet)var225_85);
                if (var3_2 != null) ** GOTO lbl189
lbl171:
                // 2 sources

                var228_87 = Globals.Minecraft;
                var231_88 = var228_87.player;
                v7 = var231_88.connection;
                var234_89 = Globals.Minecraft;
                var237_90 = var234_89.player;
                var240_91 = Globals.Minecraft;
                var243_92 = var240_91.player;
                var246_93 = Globals.Minecraft;
                var249_94 = var246_93.player;
                var252_95 = Globals.Minecraft;
                var255_96 = var252_95.player;
                v10 = new ServerboundMovePlayerPacket.class_2829(((Entity)var237_90).method_23317(), ((Entity)var243_92).method_23318() + 1.16, ((Entity)var249_94).method_23321(), (boolean)(3 & 4), ((Entity)var255_96).horizontalCollision);
                v9 = v10;
lbl186:
                // 2 sources

                var259_97 = v9;
                var258_98 = v7;
                ((ClientCommonPacketListenerImpl)var258_98).method_52787((Packet)var259_97);
lbl189:
                // 2 sources

                var262_99 = Globals.Minecraft;
                var265_100 = Globals.Minecraft;
                var268_101 = var265_100.player;
                var271_102 = Globals.Minecraft;
                var274_103 = var271_102.player;
                var277_104 = Globals.Minecraft;
                var280_105 = var277_104.player;
                var288_106 = ((Entity)var280_105).method_23321();
                var286_107 = ((Entity)var274_103).method_23318() + 1.16;
                var284_108 = ((Entity)var268_101).method_23317();
                var283_109 = var262_99.player;
                ((Entity)var283_109).method_5814(var284_108, var286_107, var288_106);
                v11 = var4_3;
                v11.doInt_6((int)var5_17, (Boolean)v11.booleanSetting_3.getValue());
                var292_110 = Globals.Minecraft;
                var295_111 = Globals.Minecraft;
                var298_112 = var295_111.player;
                var301_113 = Globals.Minecraft;
                var304_114 = var301_113.player;
                var307_115 = Globals.Minecraft;
                var310_116 = var307_115.player;
                var318_117 = ((Entity)var310_116).method_23321();
                var316_118 = ((Entity)var304_114).method_23318() - 1.16;
                var314_119 = ((Entity)var298_112).method_23317();
                var313_120 = var292_110.player;
                ((Entity)var313_120).method_5814(var314_119, var316_118, var318_117);
            }
        }
    }

    private int getInt_59() {
        int n;
        block18: {
            int n2;
            block17: {
                String[] stringArray;
                long l;
                block16: {
                    block15: {
                        int n3;
                        block9: {
                            block10: {
                                block14: {
                                    int n4;
                                    SelfBlock selfBlock;
                                    block11: {
                                        block13: {
                                            block12: {
                                                l = longValue_1 ^ 0x6C4B91F0D22EL;
                                                selfBlock = this;
                                                n = -1;
                                                stringArray = FastBreak.getStringArray_12();
                                                n3 = ((Boolean)selfBlock.booleanSetting_1.getValue()).booleanValue();
                                                if (stringArray == null) break block9;
                                                if (n3 == 0) break block10;
                                                n2 = ((Boolean)selfBlock.booleanSetting_5.getValue()).booleanValue() ? 1 : 0;
                                                if (stringArray != null) {
                                                    if (n2 != 0) {
                                                        boolean bl = 3 & 5;
                                                        boolean bl2 = bl;
                                                        Item class_17922 = net.minecraft.world.item.Items.OBSIDIAN;
                                                        n = InventoryUtils.findItem(class_17922, bl2, bl);
                                                    }
                                                    n2 = n;
                                                }
                                                n4 = -1;
                                                if (stringArray == null) break block11;
                                                if (n2 != n4) break block12;
                                                n2 = ((Boolean)selfBlock.booleanSetting_2.getValue()).booleanValue() ? 1 : 0;
                                                if (stringArray == null) break block13;
                                                if (n2 != 0) {
                                                    boolean bl = 2 ^ 3;
                                                    boolean bl3 = bl;
                                                    Item class_17923 = net.minecraft.world.item.Items.ENDER_CHEST;
                                                    n = InventoryUtils.findItem(class_17923, bl3, bl);
                                                }
                                            }
                                            n2 = n;
                                        }
                                        if (stringArray == null) break block14;
                                        n4 = -1;
                                    }
                                    if (n2 != n4) break block15;
                                    n2 = ((Boolean)selfBlock.booleanSetting.getValue()).booleanValue() ? 1 : 0;
                                }
                                if (stringArray == null) break block16;
                                if (n2 == 0) break block15;
                                boolean bl = 4 ^ 5;
                                n2 = n = InventoryUtils.findItem(class_17992 -> {
                                    ItemStack class_17993;
                                    long l = longValue_1 ^ 0x2753DAC0E7F6L;
                                    String[] stringArray = FastBreak.getStringArray_12();
                                    ItemStack class_17994 = class_17993 = class_17992;
                                    class_17992 = class_17994.method_7909();
                                    boolean bl = class_17992 instanceof BlockItem;
                                    if (stringArray == null) return bl;
                                    if (!bl) return false;
                                    BlockItem class_17472 = (BlockItem)class_17992;
                                    bl = class_17472.method_7711() instanceof AbstractSkullBlock;
                                    if (stringArray == null) return bl;
                                    if (!bl) return false;
                                    return (3 & 5) != 0;
                                }, bl, bl);
                                break block16;
                            }
                            boolean bl = 4 ^ 5;
                            n3 = InventoryUtils.findItem(class_17992 -> {
                                long l = longValue_1 ^ 0x453A4245386L;
                                ItemStack class_17993 = class_17992;
                                return class_17993.method_7909() instanceof BlockItem;
                            }, bl, bl);
                        }
                        n = n3;
                    }
                    n2 = n;
                }
                long cfr_ignored_0 = 0x329596DC1E3495DBL ^ l;
                int n5 = 36;
                if (stringArray == null) break block17;
                if (n2 >= n5) break block18;
                int n5 = -1;
                n5 = 1;
            }
            return n2;
        }
        return n;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            SelfBlock.longValue_1 = VectorUtil.calcUtil3_2(2862874128203190203L, -6785404364775310264L, MethodHandles.lookup().lookupClass()).calcLong_10(11957219672539L);
                            SelfBlock.listOfObject = new Object[148];
                            SelfBlock.listOfString_2 = new String[148];
                            SelfBlock.doVoid_453();
                            SelfBlock.map = new HashMap<K, V>(13);
                            var16 = SelfBlock.longValue_1 ^ 85091327068083L;
                            var18_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                v2 = v2;
                                v2[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[15];
                            var23_4 = 0;
                            var22_5 = "\u0086\u0086\u0082'\t\u0082}\u0095\u008a#\u0084\u00a5\u0093\u00f6\u0087\u00c8\u00a5\u00d9LN-\u00c9\u00e8k\u00a3\u00c6f\u00dcng\u00c6\u0014\u00ed\u00e1\t\u00bd\u00f5p\u001c\u00f6\u0015V\u0000a;\u00ae\u00b2\u00ed\u00f7\u0016Y\u00c7\u0088o\u00e4\u00aaP\u00b9|\u0000\u00c8\u000e\u00c0\\\u009b\u00b4\u00e0\u00d2\u001ef\u00e9\u0017!A\u000f\u00a0\u0012\bm\u0082\u00c6\u008e\u00bepT\u000f:\f\u00b5z\u00d2\u00a8\u00f4\u00b4\u0018\r\u0088\u00b7R{\u0019\u00a1I>\u00d2\u00d2y\u00a8-\u000b\u000eU\u008dn\u00d4\u0092y/\u0090Z\u00dfQ\u001a_\u00a4\u009aD\u00a3\u00b5\u0003\u00db\u00a7[\u00d9u\u00eaw\u0010\u0094-m\u0083{[\u00f1\u00ec:\u00e5\u0012\u00d8X\b\u0002=\u0010UM\u00c8(\u00ca5\u00ea\u001ae\u0012\u00a58\u0010\f\u00d4X\u00105r\u00b1#o{\u0010\u00e1!\u00c1\u008cK~08\u00c7\u0018\u000f_\u001bR3~\u00ce\u00a6\n\u0001\u008dW\u00a3\u0090\u00ff\u008a\u00e7\u00c3\u00bd\u00d5\u008b\u00c9~a\u0018K\u00ed\u00b2\u0093AG\u0089O\u00e4\u0016&\u00d9V\u00cf5\u008ab^Hk\u00e7@\fx@T\b\u0099'o\u007f\u00ad\u00f2\u00b3\u00d1\u00b7\u00d6\u00a6\u00ccg\u00b3Y\u0089\u00bfQ\u00cd3`)\u0089'\u009b\t\u00d1\u00e7_H\u0004d5\u00fd\u009b\u00f3\u0005l\u00b7\u00c1\u00faoO\u0010J\u0088\u00ee\u009e\u00b2\u0080\u00aa\u00b3\u0016\u00a7\u008f\u00f9i\u00ea\u008aC\u00dd\u001fH\u00b4\u00c0\u0096\u00d1\u00cf\bN\u0011CR\u001d\u00f7\u00efm\u00b5\u00dc\u001f=:t\u00c1`\u0001\u00ce\u00de\u00d3[\u00fb\u00d7\u0086\u0017\u00f5\u00d95\u00b63\u00aaYb\u001b\u00d4\u00b6X!C\u00ea\u0092\u00f6\u00be\u0083\u001a6>n\r\u008cNe\u00fd\u0087-O\u00be{\u0091\u00ab\u00f5\u00eb\u00bc\u00b9+$ \u000f?V]\"\u00e5a\u0092\u00ce\u00e7\u00e3\u0086L\u00ea\u00c0\u00f1\u0090\u0019\u00a0p\u0094\u0016y(\u00b8\u008d\u00dc\u00ae\u00c0+\u00e3\u00da\u0010r`\u00b9v5\u00fa\u00d8\u00c3q\u00b8G\u00ee~ZX\u00afPU\u0017\u00cf5!\u00b8\u00d0\u00e5\u0097\u008f\u00ce\u00d5&\u00c82~\u00cb[>UE\u00a2\\)c1\u00f1\u0089\u00f2ij\u00a8\u00d9(\u00a0X\u0010\u0098\u0098\u00bd\u0086/\u0080\u009f\u007f\u00eb\u00ef\u009bB\u00caKj\u00fe\u00db'c\u00ef\u00ca\u00cc\u00e0g+\u00b0F<\u00e7g\u0084q\u009a\rv\u00ca{?\u0011\u00e3'\u00aa\u00bd \u0084#\u00c8\u00e8\u0094\u00c2S\u0087\u0016J\u00c5\u0085S\u007fB\u0000;\u00b4\u00e5\u00e8\u008f\u00d4\u00cf<\u00d0(\u00a3;g\u00e0K\u00a1";
                            var24_6 = "\u0086\u0086\u0082'\t\u0082}\u0095\u008a#\u0084\u00a5\u0093\u00f6\u0087\u00c8\u00a5\u00d9LN-\u00c9\u00e8k\u00a3\u00c6f\u00dcng\u00c6\u0014\u00ed\u00e1\t\u00bd\u00f5p\u001c\u00f6\u0015V\u0000a;\u00ae\u00b2\u00ed\u00f7\u0016Y\u00c7\u0088o\u00e4\u00aaP\u00b9|\u0000\u00c8\u000e\u00c0\\\u009b\u00b4\u00e0\u00d2\u001ef\u00e9\u0017!A\u000f\u00a0\u0012\bm\u0082\u00c6\u008e\u00bepT\u000f:\f\u00b5z\u00d2\u00a8\u00f4\u00b4\u0018\r\u0088\u00b7R{\u0019\u00a1I>\u00d2\u00d2y\u00a8-\u000b\u000eU\u008dn\u00d4\u0092y/\u0090Z\u00dfQ\u001a_\u00a4\u009aD\u00a3\u00b5\u0003\u00db\u00a7[\u00d9u\u00eaw\u0010\u0094-m\u0083{[\u00f1\u00ec:\u00e5\u0012\u00d8X\b\u0002=\u0010UM\u00c8(\u00ca5\u00ea\u001ae\u0012\u00a58\u0010\f\u00d4X\u00105r\u00b1#o{\u0010\u00e1!\u00c1\u008cK~08\u00c7\u0018\u000f_\u001bR3~\u00ce\u00a6\n\u0001\u008dW\u00a3\u0090\u00ff\u008a\u00e7\u00c3\u00bd\u00d5\u008b\u00c9~a\u0018K\u00ed\u00b2\u0093AG\u0089O\u00e4\u0016&\u00d9V\u00cf5\u008ab^Hk\u00e7@\fx@T\b\u0099'o\u007f\u00ad\u00f2\u00b3\u00d1\u00b7\u00d6\u00a6\u00ccg\u00b3Y\u0089\u00bfQ\u00cd3`)\u0089'\u009b\t\u00d1\u00e7_H\u0004d5\u00fd\u009b\u00f3\u0005l\u00b7\u00c1\u00faoO\u0010J\u0088\u00ee\u009e\u00b2\u0080\u00aa\u00b3\u0016\u00a7\u008f\u00f9i\u00ea\u008aC\u00dd\u001fH\u00b4\u00c0\u0096\u00d1\u00cf\bN\u0011CR\u001d\u00f7\u00efm\u00b5\u00dc\u001f=:t\u00c1`\u0001\u00ce\u00de\u00d3[\u00fb\u00d7\u0086\u0017\u00f5\u00d95\u00b63\u00aaYb\u001b\u00d4\u00b6X!C\u00ea\u0092\u00f6\u00be\u0083\u001a6>n\r\u008cNe\u00fd\u0087-O\u00be{\u0091\u00ab\u00f5\u00eb\u00bc\u00b9+$ \u000f?V]\"\u00e5a\u0092\u00ce\u00e7\u00e3\u0086L\u00ea\u00c0\u00f1\u0090\u0019\u00a0p\u0094\u0016y(\u00b8\u008d\u00dc\u00ae\u00c0+\u00e3\u00da\u0010r`\u00b9v5\u00fa\u00d8\u00c3q\u00b8G\u00ee~ZX\u00afPU\u0017\u00cf5!\u00b8\u00d0\u00e5\u0097\u008f\u00ce\u00d5&\u00c82~\u00cb[>UE\u00a2\\)c1\u00f1\u0089\u00f2ij\u00a8\u00d9(\u00a0X\u0010\u0098\u0098\u00bd\u0086/\u0080\u009f\u007f\u00eb\u00ef\u009bB\u00caKj\u00fe\u00db'c\u00ef\u00ca\u00cc\u00e0g+\u00b0F<\u00e7g\u0084q\u009a\rv\u00ca{?\u0011\u00e3'\u00aa\u00bd \u0084#\u00c8\u00e8\u0094\u00c2S\u0087\u0016J\u00c5\u0085S\u007fB\u0000;\u00b4\u00e5\u00e8\u008f\u00d4\u00cf<\u00d0(\u00a3;g\u00e0K\u00a1".length();
                            var21_7 = 56;
                            var20_8 = -1;
lbl23:
                            // 2 sources

                            while (true) {
                                v3 = ++var20_8;
                                v4 = var22_5.substring(v3, v3 + var21_7);
                                v5 = -1;
                                break block15;
                                break;
                            }
lbl28:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = SelfBlock.calcString_323(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "H\u00d9\u00ab\u000b\u0081\u00a6\u00a4\u0005\u0099\u00a7<u\u00d4\u00e9\u0080\u0097\u0081\"$~\u0007\u00cb\u00d1\u00eao\u0083~\u00e3\u00e2v[\u0003\u0010\u00d5\u00d0\u00ae\u00b6W~\u00af')\u0081>\u00f9\u00df\u00a2kO";
                                var24_6 = "H\u00d9\u00ab\u000b\u0081\u00a6\u00a4\u0005\u0099\u00a7<u\u00d4\u00e9\u0080\u0097\u0081\"$~\u0007\u00cb\u00d1\u00eao\u0083~\u00e3\u00e2v[\u0003\u0010\u00d5\u00d0\u00ae\u00b6W~\u00af')\u0081>\u00f9\u00df\u00a2kO".length();
                                var21_7 = 32;
                                var20_8 = -1;
lbl37:
                                // 2 sources

                                while (true) {
                                    v6 = ++var20_8;
                                    v4 = var22_5.substring(v6, v6 + var21_7);
                                    v5 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl42:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = SelfBlock.calcString_323(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var26_9 = var18_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                    SelfBlock.listOfString = var25_3;
                    SelfBlock.listOfString_1 = new String[15];
                    SelfBlock.map_1 = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        v9 = v9;
                        v9[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[3];
                    var8_13 = 0;
                    var9_14 = "l\u009f),9><\u00c1@\u008d'\u00ff\u001b\u00eeUY\u00c7\u000f\u00b2\u00e7)\u00c4u-";
                    var10_15 = "l\u009f),9><\u00c1@\u008d'\u00ff\u001b\u00eeUY\u00c7\u000f\u00b2\u00e7)\u00c4u-".length();
                    var7_16 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl76:
                    // 1 sources

                    while (true) {
                        var11_12[v10] = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[2] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                        if (var7_16 < var10_15) ** continue;
                        break block18;
                        break;
                    }
                }
                var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                v10 = var8_13++;
                var13_18 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[2] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                ** while (true)
            }
            SelfBlock.listOfLong = var11_12;
            SelfBlock.listOfInteger = new Integer[3];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v13 = v13;
                v13[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block19;
lbl102:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(2, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_22 = 7571080661735134332L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        SelfBlock.longValue_2 = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[2] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        SelfBlock.listOfString[12] = "\u00d4^\u00a0\u0097D,p\u0087\u0085.\u0089\u00d3\u00be\u0097}q";
        SelfBlock.listOfString_2[4] = "java/lang/Long";
        SelfBlock.listOfString_2[5] = "java/lang/Integer";
        SelfBlock.listOfString_2[6] = "java/lang/Boolean";
        SelfBlock.listOfString_2[11] = "java/lang/Double";
        SelfBlock.listOfString_2[13] = "java/lang/Void";
        SelfBlock.listOfString_2[28] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_214(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_323(byte[] byArray) {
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

    private static String calcString_324(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x9F7;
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
            SelfBlock.listOfString_1[n2] = SelfBlock.calcString_323(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_512(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = SelfBlock.calcString_324(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_561(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_498(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2AAD;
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
            SelfBlock.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_499(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = SelfBlock.calcInt_498(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_562(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_500(long l, long l2) {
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
            case 0 -> 0;
            case 1 -> 26;
            case 2 -> 28;
            case 3 -> 48;
            case 4 -> 33;
            case 5 -> 57;
            case 6 -> 58;
            case 7 -> 53;
            case 8 -> 55;
            case 9 -> 13;
            case 10 -> 46;
            case 11 -> 30;
            case 12 -> 25;
            case 13 -> 61;
            case 14 -> 16;
            case 15 -> 1;
            case 16 -> 37;
            case 17 -> 32;
            case 18 -> 40;
            case 19 -> 5;
            case 20 -> 31;
            case 21 -> 49;
            case 22 -> 11;
            case 23 -> 38;
            case 24 -> 19;
            case 25 -> 4;
            case 26 -> 15;
            case 27 -> 63;
            case 28 -> 10;
            case 29 -> 42;
            case 30 -> 3;
            case 31 -> 22;
            case 32 -> 44;
            case 33 -> 18;
            case 34 -> 6;
            case 35 -> 35;
            case 36 -> 2;
            case 37 -> 24;
            case 38 -> 12;
            case 39 -> 14;
            case 40 -> 7;
            case 41 -> 52;
            case 42 -> 17;
            case 43 -> 50;
            case 44 -> 27;
            case 45 -> 21;
            case 46 -> 9;
            case 47 -> 54;
            case 48 -> 29;
            case 49 -> 45;
            case 50 -> 23;
            case 51 -> 39;
            case 52 -> 47;
            case 53 -> 59;
            case 54 -> 56;
            case 55 -> 20;
            case 56 -> 51;
            case 57 -> 43;
            case 58 -> 60;
            case 59 -> 41;
            case 60 -> 8;
            case 61 -> 36;
            case 62 -> 34;
            default -> 62;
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
        SelfBlock.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_453() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0001\u001bFhpk\u0001\u001bQ4|d\u001bPQ*|q\u001c!\u0005r+";
        objectArray[1] = "3d\u0007\u0019]73d\u0010EQ8)/\u0010[Q-.^A\u0004\u0003f";
        objectArray[2] = "#pmbff#pz>ji9;z j|>J+\u007f87ivu-x|\u0012'*\u007f2";
        objectArray[3] = "\u0004:|T@3\u0018 ~\bZ'\b#5\u0019^/\u000e&oT[+\u001b$5\u013a";
        objectArray[4] = Long.TYPE;
        SelfBlock.listOfString_2[4] = "java/lang/Long";
        objectArray[5] = Integer.TYPE;
        SelfBlock.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = Boolean.TYPE;
        SelfBlock.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "&jL\u0002_C&j[^SL<![@SY;P\u000b\u001d\u0002";
        objectArray[8] = "/j\u000e%0>3p\fy**#sGh-9%6\u001an6?)v\u000e%\u0011.4l\u0000e%";
        objectArray[9] = "\u007f:.tJZt5?;+T\u007f>;a";
        objectArray[10] = "\u001bSX8\u001e\b\u0010\\Iw}\u0005\u0005Z";
        objectArray[11] = Double.TYPE;
        SelfBlock.listOfString_2[11] = "java/lang/Double";
        objectArray[12] = "jTa7{-jTvkw\"p\u001fvuw7wn#*.";
        objectArray[13] = Void.TYPE;
        SelfBlock.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "=\u000b'\u0012^V6\u00046]2U8\u00064\u0012\u001e";
        objectArray[15] = "\u0000\fY\u0004Zz\u001c\u0016[X@n\f\u0015\u0010IG}\nPMO\\{\u0006\u0010Y\u0004j`\u0000\u0012[KF\\\n\nJCFh";
        objectArray[16] = ",+\"l#Y,+50/V6`5./C1\u0011dtv\u0000";
        objectArray[17] = "`_2]b\u000e`_%\u0001n\u0001z\u0014%\u001fn\u0014}ep@;";
        objectArray[18] = "w!q!iBw!f}eMmjfceXj\u001b7:=\u001d";
        objectArray[19] = "X#}p\u000f.D9\u007f,\u0015:T:4=\u0012)R\u007ft1\t2Q8y?\t2X?4\u0010\u0012/^7s=\u001c/^>t\n\u0004+R";
        objectArray[20] = "t>Da\u0017Sh$F=\rGx'\r,\tO~\"Wa\fKk \r\u01df";
        objectArray[21] = "-n)zGEXN\"uV\n%V1r_CM";
        objectArray[22] = "\f\u000bn\u0011\u00182\u0007\u0004\u007f^e'\u0015\u001e}\u001d";
        objectArray[23] = "%mM!T\u001e9wO}N\n)t\u0004lJ\u0002/q^!G\u001b#1LjG\u001f?mO!K\u0004.jFj\b&%{_cC";
        objectArray[24] = "Pu{~=\b[zj1@\u0010H}cx";
        objectArray[25] = "y:z\u001e\\\u0006e xBF\u0012u#3SA\u0001sfnUZ\u0007\u007f&z\u001ek\u001dc%NUZ\u0007\u007f&z";
        objectArray[26] = "[8#T\n\u000f[84\b\u0006\u0000As4\u0016\u0006\u0015F\u0002fOV";
        objectArray[27] = "\u000b\u00181Y\ry\u0017\u00023\u0005\u0017m\u0007\u0001x\u0014\u0013e\u0001\u0004\"Y\u0016a\u0014\u0006x\u0259";
        objectArray[28] = Float.TYPE;
        SelfBlock.listOfString_2[28] = "java/lang/Float";
        objectArray[29] = "6.&:9n*4$f#z:7ow'r<25:*k0r'q*o,.$:&t=)-qeO6;&x.z;0$Y$\u007f,0$";
        objectArray[30] = "Al\":KR]v fQFMukwVUK0&{TJOp!:\\_M{5`PH@mkWVJC\u007f+p|_M{5`PH@";
        objectArray[31] = "t\u0000=30<h\u001a?o*(x\u0019t~. ~\u001c.3#9r\\\u001dq-+z\u001e)";
        objectArray[32] = "%i.wnE9s,+tQ)pg:pY/u=w}@#5/<}D?i,w\u007f_'v(7x\u001e+i.wL\\+b,+NU,~;<rS/";
        objectArray[33] = "\u0016\u0006(2]\u000b??4(_W%+$+\u0014F\"8\"nI@9>..]\u000b\u001e/34SK*q";
        objectArray[34] = "j7l\"%cv-n~?wf.%o;\u007f`+\u007f\"6flkmi6bp7n\":ya0giy[j!~`2Ud1nk8d|";
        objectArray[35] = "\bBv<Oc!{j&M?;oz%\u0006.<||`[('zp Oc\u0000km:A#45";
        objectArray[36] = "(a\rUbg(a\u001a\tnh2*\u001a\u0017n}5[HL67";
        objectArray[37] = "u|{\u0012V7u|lNZ8o7lPZ-hF>\u000b\u0002l";
        objectArray[38] = "\u0000do\u0010f$\u001c~mL|0\f}&]x8\nx|\u0010u!\u00068}J}=\u001c8APb4\u0001bgLm\u0004\u001b\u007fdM";
        objectArray[39] = "i\u0011xP${i\u0011o\f(tsZo\u0012(at+>Jz";
        objectArray[40] = "wJT6G\tkPVj]\u001d{S\u001d{Y\u0015}VG6\u0473";
        objectArray[41] = "*\u001aDI\u001d(*\u001aS\u0015\u0011'0QS\u000b\u001127 \u0002TEq";
        objectArray[42] = "`<,\u0011\u001fk`<;M\u0013dzw;S\u0013q}\u0006i\rD:";
        objectArray[43] = "b\u0000`8\u0007U~\u001abd\u001dAn\u0019)u\u0019Ih\u001cs8\u00bf";
        objectArray[44] = "q4fn\u0001.q4q2\r!k\u007fq,\r4l\u000e!yZr";
        objectArray[45] = "T~\u007f%\u0003\u0010Hd}y\u0019\u0004Xg6h\u001d\f^bl%\u0010\u0015R\"m\u007f\u0018\tH\"Od\u0003\t_Ylb\u001d\u0016";
        objectArray[46] = "R#IQlAR#^\r`NHh^\u0013`[O\u0019\fF3\u001a";
        objectArray[47] = "'7M8\u0004I'7Zd\bF=|Zz\bS:\r\b.Y\u0012";
        objectArray[48] = "?s W4\u001f!{:\u0018|\u001f;q\"_u\u0004{B$S~\u00036s\"S";
        objectArray[49] = "!V5\u000f\n2!V\"S\u0006=;\u001d\"M\u0006(<lp\u0016Sl";
        objectArray[50] = "[R)qKe[R>-GjA\u0019>3G\u007fFhom\u00124";
        objectArray[51] = "\u001fy\u000e\u001a\u00068\u001fy\u0019F\n7\u00052\u0019X\n\"\u0002CK\u0003Yb";
        objectArray[52] = "D(\u0006p`pD(\u0011,l\u007f^c\u00112ljY\u0012Ci>,";
        objectArray[53] = "`^f3c\u001c`^qoo\u0013z\u0015qqo\u0006}d (7";
        objectArray[54] = "Zpl~\u0012\u0016Zp{\"\u001e\u0019@;{<\u001e\fGJ*fJ";
        objectArray[55] = ")t=(*\u0003)t*t&\f3?*j&\u00194N{5\u007f";
        objectArray[56] = "j1~'3kv+|{)\u007ff(7j-w`-m' nlm|\u007f$pq07g$jr,kbo[s&w}\u0011\u007ff(|}";
        objectArray[57] = "F\u0004\u0016eW\u0007\u0019W\u001dZ\b\u0016\u0004\n\u00146:ADWJgm\u001c\t\u0018C4]\u0011\u0013\u0018s";
        objectArray[58] = "e2#\u0010\u0012S/0~Uh\bx<%\u000e\u0004:*\u007f|Ph\u001f($+\u0000\u0017\u0004i#8i";
        objectArray[59] = "-+)!8\u001c 1)\u00113A6:<}\u0001\u0016wgc*V\u0015.afq&Tsc'\u0011";
        objectArray[60] = "!}UyE]#~U=,\u04fe\u001b!@pS\u0003x*I9\u0013";
        objectArray[61] = "<M`\u0002\u0019R<J\u007f\u0002%\u0001mG@\u001dO3lWg\u0001C\u0007z+|\u0007YQxSp\u0006O\u0004\u0001\u001ar\\\u0019\u0014oVq\u0019\\h";
        objectArray[62] = "zy\u001f_Qlir\u000bF7bb}\ngKaf\u001b\u001f\u0017\fsm+Y^\bh\u0003'\u000b\u001aW=xa\u001c\\W\f?vZF\u0006wya\u001cF77ar\u0003@Sg3x\u0000&";
        objectArray[63] = "k\u001a\u0010WUIk\u001d\u000fWi\u001c;\u00005\\\r\u000e;|UP\u0014O&\u0016\u0002L\fIV";
        objectArray[64] = "%~@yD\r7~\u001aw/\f6ci,H\b8GD3/\u0019gvIqF\u001d0f\u001aHH\u0012)/MxE\b)\u001f";
        objectArray[65] = "\\=FZtLL-N^\u001a\u0015C=B\\v'\u0011\u007f\u001b\u0002\u001aKL(G]~\u001b\u001e\"D;#HLzY\u0007jLJpP;";
        objectArray[66] = "[t@7\u001cOH\u007fT.zTOjy)\u0006EKlb*\u001dS\"-['\u001fIF}\t-\u001c/\u0013\u007f\u0005r\u0006A_|@7z";
        objectArray[67] = "\u0006$nv\u0003\u0005Cbk|\u0011|PsoU\u0007\u0017\\so\r\u0005\u0019R\u007fy0\u0000@\u0002g\u0013";
        objectArray[68] = "Wos\u0006\u00059\b<x9Z(\u0015aqUh\u007fU1,\t?y\u0004=v\bD?\u0013{v9";
        objectArray[69] = ".JN\u0003c6(\u001f\u0019M\f4rH\u0014\u001f[c-\u0015Os<6\"\u001b\tN4>,D";
        objectArray[70] = "C8TT\r6GoD\u00074:Tx]YX\b\u0000<\u0006\u00074o\bfO\u0006L=\u0003e^>\u0004n[v\u0005FVeXg=\u000e\u0005=K<E\\\u000e>Z\u0004G\u0002]5\u0000mCUMf9";
        objectArray[71] = "|W+78ojEh%\u0001}r[p&hqKUp6l\u0017)Q(+0loFn+\u0001";
        objectArray[72] = ";q\u0011ED\u0017gr\b\u0004Qwg%\u0015\u001eH\u001bUqPF\u0010w;r\u0003\u0007\u0012\u0012y!\u0017\u0015\u0012w";
        objectArray[73] = "~f\u001dG\\iz1\r\u0014ene7\u0010A29?gM-U1f(LU\u0007:e9";
        objectArray[74] = "XJ|\u000fh9\u0011Nz\u0005a\u0005\u0004\u001fbTti6M \u000b,\u0005\u0019\u001du\u0005n=\u0007C/S\u0013";
        objectArray[75] = "x\t: y\u0019'Z1\u001f&\b:\u00078s\u0014Z}^o.C\u001fz\u000e5&*\u001b-\u001ef\u001f";
        objectArray[76] = "X\b:\u00184pZ\u000b:\\]\u043cbT$\t8*\u0006\u0004v\u0003;L";
        objectArray[77] = "cQ`y.[9Ip(\u0013E8\\wn\u0013\u001bmYb,kIfZs\u0014#\u001a>I(lq\u0011=X\u0010";
        objectArray[78] = ".6!&QG/b!<;\u0017?d%-lId9xABHev/q\u0004\u0001am";
        objectArray[79] = "-\u000f\u000e\u0000I((\b\n\u000ey?+\u001eT\u0018\u0015\r{X\u000bOFZ-\u0007Y\u001e\u0013g(^\t\u0006yk/^\b\u0003\u0017',\u001bM\u007f";
        objectArray[80] = "g8=jnqv?lo\u0005BQ\u0005KZ\u0005clnfk{rk?c";
        objectArray[81] = "zW\\~L\u0010%\u0004WA\u0013\u00018Y^-!V\u007f\u0002\u0003xv\\u[Ky\u000e\u000e~XZA";
        objectArray[82] = "[&\u001bSgGC,\u000b\r\u0018YF&\u0000\u000eO\n\u0017r\\bdZXz\u001b\u0012|PH$";
        objectArray[83] = "\u00112\u0007%BM\u0015e\u0017v{J\nc\n#,\u001dP3TOK\u0015\t|V7\u0019\u001e\nm";
        objectArray[84] = "=5pB>\u00160/pr5K&$e\u001e\u0007\u001fb~<IP\u001d8-g\u00144Mj'dr";
        objectArray[85] = "\u0014tR_\u00062\u0002f\u0011M?4\u0014{\u0010Nx$}#\u0000\u001f_{\u0006e\u0017Y_J\u0014tR_\u00062\u0002f\u0011M?";
        objectArray[86] = "\u001e%B\u000eMG\u001c&BJ$\u0228$+E\u0017\u001b\u0000Fs\u000fHE";
        objectArray[87] = "\u001fK\ncq\u000f\u0012Q\nSq^\u0015^\u0014\u0004&\u0007I\n@SxN\n\n\u0016cuT\n";
        objectArray[88] = "\u0016\u000b=v\u000f9\u0014\b=2f\u00c4,\u0005:oY~N]p0\u0007";
        objectArray[89] = "R\u0000~<h\u0015\f\u0013s!\u0016\rP\u0005o\u001fq\n\\\rb2\u007f\n\\\u0004eYz\u0011\f\th'k\u0016]\f\u00039(\u001aW\u001eh!j\u0011Qc20*JA\r~3o\u000f=";
        objectArray[90] = "h-\u001e}Wvl$Ni(\u0149\u0015<\tnYm{+\b~S\u000fi,\u000f3W\u007fq&\u001fm(3x}\u00103Suo;\u0010\u0002\u0014b)!AyRuo!p";
        objectArray[91] = "\u001b\u0001RLn\u0000\u0016ZL\u001b\u000b\u0007\u0000EE\u0014pjG]QL{\u0000\u0010AIJ\u000bV\u0014\u0004LAp\u0010\u0003BLp";
        objectArray[92] = "S\u0010'6\u000f^Q\u0013'rf\u015ci\u001772\b\u0001T\u0013a>\b";
        objectArray[93] = "^Fk o\u0011\\Ekd\u0006Dd@qdg\u001dTQ&'x-\u0005G+96\u001d\u0014\u0010h&\u0006";
        objectArray[94] = "G/c?'*_%saX4Z/xb\u000fg\u000bz,\u000e$7Dsc~<=T-";
        objectArray[95] = "K7\u0005>\u0017uFl\u001birxSb\u001ad\u001b{)5\u0019k\u0017yMeKa\u0014\u001f";
        objectArray[96] = "\u0001Q 9{L\u0003R }\u0012\u05f8;\n1}rA@L&;r";
        objectArray[97] = "@5\u0017+p6Mn\t|\u0015\u001aeV,^Q\\@5\u0017+p6Mn\t|";
        objectArray[98] = "g\u0000Z8\u0004\u001doYX7c\fc\u000f\b\"\u000ep5\t[z\u001f\u001ey\n\u001e?c";
        objectArray[99] = "^\u000e:\u0015YN\u0002\r#TL.\u0002Z>NUB0\u000e{\u0017\n.[Z~N\u0003U\u001dM8N2";
        objectArray[100] = "Gp+u\u001f]\u0013~:%$\u0002@3'~H0\u0017q}#\u001cgR,yiM\u0005J/6'$\u0000\\=ww\u0014\rF=G \u001d\u001f\u0016$'|\u001e\u0006W1G";
        objectArray[101] = "J:\u0015\u0010gZ\u0015i\u001e/8K\b4\u0017C\n\u0018LhK/lOHh\fA L\r-p";
        objectArray[102] = "\u0015\r[+\r\u0003A\u0003J{6\\\u0012NW ZnE\f\r|\n9\u0000Q\t7_[\u0018RFy6^\u000e@\u0007)\u0006S\u0014@7{[\u0005\u001f\u0003L=LC\u001f2";
        objectArray[103] = "\n\u001f#z#v\b\u001c#>J\u04c20\u0011$cu1RIn<+";
        objectArray[104] = "dn\u000fG`wi5\u0011\u0010\u0005\\@\f-2CA\u00065H\u00059xl8\u0013\u001bn";
        objectArray[105] = "de&}\u0006fff&9o\u03b2^e+w_4nh1w";
        objectArray[106] = "\u0001MSH[z^\u001eXw\u0004kCCQ\u001b6<\u0004\u0018\u000fHa6\u000eADO\u0019d\u0005BUw";
        objectArray[107] = "0\u00066\u0013@:jJ9\u001c/-U\u001bh\u0000E|>\u0003*\u000bC\u00015E:\u0006Rj-\u00071\u0000/";
        objectArray[108] = "SY?/8t@R+6^zK]*\u0017\"yO;69,,I\u00049hg+*\u0007+j>%QA<,>\u0014\u0016Vz6ooPA<6^/HR#0:\u007f\u001aX V";
        objectArray[109] = "\u0010\u0017aV!j\u001d\raf*7\u000b\u0006t\n\u0018cO^,ZO=\u0006\u0014#\b\u007f0\u001c\u0014\u0013";
        objectArray[110] = "TDeH/lY^ex$1OUp\u0014\u0016e\u000b\u000f)@AgQ\\r\u001e%7\u0003Vqx";
        objectArray[111] = "'\u0018=LyZxK6s-Gt\u00124$~\u0017&HXO.\u001ayG#\t9\\y";
        objectArray[112] = "R~)\u000e\u0010\u001dT+~@\u007f\u001f\u000e|s\u0012(HP++~A\u001f\n.-\u0002\u001eL\u0001";
        objectArray[113] = "\u0013\u0012\u0011M=\fI\n\u0001\u001c\u0000\u0015F\u0003a\u00101\u001e^@\u0019B:\u001dOxQ\u0011b\u000e\u0014\u0000\u0003\u001aa\u001f,";
        objectArray[114] = "D`\t0m(\u001as\u0004-\u00130F\u007f22o*Erti~wK2\u000f/i1K\u0003E</wWm\t?j2+";
        objectArray[115] = "V01\nM\u0005T31N$\u050el>6\u0013\u001bB\u000ef|LE";
        objectArray[116] = "aI\u000bg:09\u001aYx)H=\u001d\u001ev,$\u000fIZ)tHaI\u001a- (=J\u0003l5H";
        objectArray[117] = "\u0016\u007f8Y!T\u0014|8\u001dH\u01c2,#&H-\u000eHstB.h\u0010uxAy\u0013Vb>AHYE$x]&\u0015Fa=!";
        objectArray[118] = "a\u001aNC\f\u001el\u0000Ns\u0007Cz\u000b[\u001f5\u0017>S\fObIw\u0019\f\u001dRDm\u0019<";
        objectArray[119] = "\\bPE\u0001\"G#WVh8C#TL\u0004\n\u001fb\n\u0017h7\u00113X\u0010Rc\u001f\"\b+";
        objectArray[120] = "\u001es\b!QQ@`\u0005</H\u001c\u007f\u0014?S_\u000bK\u00188SS\u0017\u007f\u000eDHU\r)\f<DT\u001b|uuF\u000eMl\u001b9EK\b\u0010";
        objectArray[121] = "[\u0007\u0005\u001bt\bY\u0004\u0005_\u001dpa\t\u0002\u0002\"O\u0003QH]|";
        objectArray[122] = "1w\na\u0006Dn$\u0001^YUsy\b2k\u0005? S^\f\tmkW&^\u0002nzon\rZ}!\u0017<\u0006Yl\u0019_o^J7a\rd][\u000f(\u0006b\u0000Dad\u0005'E8";
        objectArray[123] = "#\u007f@N`\u0014!|@\n\t\u05a2\u0019b\u0000_c\u0011pfWO0(";
        objectArray[124] = "\u0017IP{:W\u0006N\u0001~Qh=`&\u0011=NJD\no,I\u001bA";
        objectArray[125] = "f\u0013\u000b\b\u000edbD\u001b[7c}B\u0006\u000e`4'\u0012Zb\u0007<~]Z\u001aU7}L";
        objectArray[126] = "C:\t\u0010#`]dSF^=V)\u0002F2\u000f\u0004dZ\u0010^!\nn\u001dOngCj\u0006!";
        objectArray[127] = "\u00168\\\u001aR\t\u001e0RE+QK(\rCGc\u0016oW\u001c+SW&]J\u001b^M&mN\u0014XJoW\u001a\u001aI\u001aT";
        objectArray[128] = "J?Z8f=[eXi\n\u02ee'bN9kiFsJdlV";
        objectArray[129] = "\u0005\u0016\u001cr LA\u001dI6\u001a\u049c~\u001bW<*EN\u0016M<\u001aP\u001dM\u0019\u007feG\u001dEWN`\u0017\u0017\u0016\u001f'd@\u0007E&";
        objectArray[130] = "7\u000e,\u0015%\u0010 \u000e$[\u0014\u0001-\u0000yFCVuU&\u0014\u0014\u0014/\\\"\u001bk\u0003/Tl";
        objectArray[131] = "3Nky)y2\u001akcC)\"\u001cor\u0014w\u007fO5\u001e:vx\u000ee.|?|\u0015";
        objectArray[132] = "i*Q\u0001X\u0017csF\n'\u001bz`Y\u0006A\f[{F\u0006b\u0011c~B\u0010'Knk\\\tD@g\"\u001ck";
        objectArray[133] = "\u0002\u0017w\bGT\n\u001fyW>\f_\u0007&QR>\u000bK~\f\u0000i\u000bA,O\u0003\fI\u00128]\u0003i\u000e\u0016zV\u000f\u0012H\u0001<V>";
        objectArray[134] = "\u001e\u0011j\u0016\u0017s\u0013\u000bj&\u001c.\u0005\u0000\u007fJ.zAX&\u001cy$\b\u0012(HI)\u0012\u0012\u0018";
        objectArray[135] = "O_A-Q!\u001bQP}j~H\u001cM&\u0006L\u0018Y\u0016\u007fU\u001b\u0019\r\u0011![`_\u001aW!j";
        objectArray[136] = "n/8qX/1|3N\f2=%1\u0019]oaq]<\u001e71/a,\u000e?5";
        objectArray[137] = "=n\u007f:bA.ek#\u0004N)p].`L/pk/DF8fo9_E#p\u0006xfH!jb(4B\"\f";
        objectArray[138] = "\u0014Nh\u0013'\u001f\u0016MhWN\u04f6.@o\nqXL\u0018%U/";
        objectArray[139] = "U[\u0017\b8E\n\b\u001c7lX\u0006Q\u001e`9\bW\tr\\o\u0003\u0014\u0005\u0000Yh\u0007\u001a";
        objectArray[140] = ";>yf#\u001cdmrY|\ry0{5NZ>k%i\u0019P42naa\u0002?1\u007fY";
        objectArray[141] = "*.84h#(-8p\u0001\u015a\u0010 ?->drxur`";
        objectArray[142] = "N\b'\u000e\u0005;\u0019N/\u0015zZo)S$zcSCq\u0017D4\u0015Kj";
        objectArray[143] = ",n%G< s=.xc1n`'\u0014Qg,<}D\u0006>h:=Ig./<px";
        objectArray[144] = "xHh;9\u0003&[e&G\u001bzMy\u0018 \u001cvEt5.\u001cvLs^+\u0007&A~ :\u0000wD\u0015>y\f}V~&;\u0007{+.<.\u0005qO~n$\u0006\u0017\u001a|b{\u001cyV\u007f'>`";
        objectArray[145] = "?\"7\u0010nw$qnR\u0007%[rnAmt0j,Jk\t;,<Gzb#n7A\u0007";
        objectArray[146] = "\u0019K\u001eO-#\u0012C\u0017^\u0017&\u00169\u0013L)3\u0012U\u0015\u0019~}";
        Object[] objectArray2 = objectArray;
        objectArray[147] = "zCcr\"t8\u0010w`\"\u0011&\u0014ukx}\u0014H85\u001fv2\u000b9e/{(\u000b\t2%{:Dlpvo(D\t";
    }

    private static Class calcClass_400(long l, long l2) {
        Class<?> clazz = null;
        int n = SelfBlock.calcInt_500(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SelfBlock.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1200(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1201(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1202(long l, long l2) {
        int n = SelfBlock.calcInt_500(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = SelfBlock.calcClass_400(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SelfBlock.calcClass_400(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SelfBlock.calcField_1200(clazz3, string2, clazz2)) != null) {
                    SelfBlock.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SelfBlock.calcField_1201(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SelfBlock.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SelfBlock.calcClass_400(673785804387386L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1200(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1201(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1202(long l, long l2) {
        int n = SelfBlock.calcInt_500(l, l2);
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
                clazz3 = SelfBlock.calcClass_400(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SelfBlock.calcClass_400(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SelfBlock.calcMethod_1200(clazz, string, clazz2, n2, classArray2)) != null) {
                        SelfBlock.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SelfBlock.calcClass_400(673785804387386L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SelfBlock.calcMethod_1201(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SelfBlock.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SelfBlock.calcClass_400(673785804387386L, 0L);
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

    private static MethodHandle calcMethodHandle_400(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'F' || c == 't' || c == '\u00ef' || c == 'P') {
                field = SelfBlock.calcField_1202(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ef' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SelfBlock.calcMethod_1202(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_513(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SelfBlock.calcMethodHandle_400(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_563(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SelfBlock.class, "calcObject_512", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SelfBlock.class, "calcInt_499", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(SelfBlock.class, "calcObject_513", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

