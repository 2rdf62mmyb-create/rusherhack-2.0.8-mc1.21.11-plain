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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.ToDoubleFunction;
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
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.Nullable;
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
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.AutoSurround;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.AutoWebMode;
import org.rusherhack.client.impl.AutoWebMode2;
import org.rusherhack.client.impl.AutoWebMode3;
import org.rusherhack.client.impl.BlockPosUtil;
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

public final class EntityUtil5
extends ToggleableModule {
    private final NumberSetting<Integer> numberSetting;
    private final EnumSetting<AutoWebMode3> enumSetting;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private int intValue;
    private final BooleanSetting booleanSetting_4;
    private BlockHitResult BlockHitResult;
    private final EnumSetting<AutoWebMode> enumSetting_1;
    private final ColorSetting colorSetting;
    private final NumberSetting<Float> numberSetting_1;
    private BlockPos BlockPos;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private List<BlockPos> list;
    private final NumberSetting<Float> numberSetting_2;
    private final BooleanSetting booleanSetting_7;
    private final EnumSetting<AutoWebMode2> enumSetting_2;
    private final NumberSetting<Integer> numberSetting_3;
    private final NumberSetting<Float> numberSetting_4;
    private final Timer timer;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x752E5FA5F333L;
        return this.enumSetting_1.getDisplayValue();
    }

    private void doclass_3965_4(BlockHitResult class_39652, int n) {
        block19: {
            int n2;
            EntityUtil5 entityUtil5;
            block18: {
                EntityUtil5 entityUtil54;
                int[] nArray;
                long l;
                block17: {
                    block15: {
                        EntityUtil5 entityUtil52;
                        block16: {
                            int n3;
                            block13: {
                                block14: {
                                    block12: {
                                        block11: {
                                            l = longValue ^ 0xBAB171D2E6L;
                                            nArray = AutoTotem.getIntArray_18();
                                            entityUtil5 = entityUtil54;
                                            n3 = RusherHackAPI.getRotationManager().isLookingAt(class_39652);
                                            if (nArray != null) break block11;
                                            if (n3 == 0) break block12;
                                            EntityUtil5 entityUtil53 = entityUtil5;
                                            n3 = entityUtil53.timer.ticksPassed((Integer)entityUtil53.numberSetting_3.getValue()) ? 1 : 0;
                                        }
                                        if (nArray != null) break block13;
                                        if (n3 != 0) break block14;
                                    }
                                    return;
                                }
                                n3 = n;
                            }
                            long cfr_ignored_0 = 0x4F7DAAF7D1E6D272L ^ l;
                            entityUtil54 = n3 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                            entityUtil52 = entityUtil5;
                            if (nArray != null) break block15;
                            if (entityUtil52.intValue == -1) break block16;
                            entityUtil52 = entityUtil5;
                            if (nArray != null) break block15;
                            if (!((Boolean)entityUtil52.booleanSetting_4.getValue()).booleanValue()) break block17;
                        }
                        entityUtil52 = entityUtil5;
                    }
                    entityUtil52.intValue = InventoryUtils.getSelectedHotbarSlot();
                }
                EntityUtil5 entityUtil55 = entityUtil54;
                if (nArray == null) {
                    if (entityUtil55 == InteractionHand.MAIN_HAND) {
                        long cfr_ignored_1 = 0x5E5C8C5E0417A6DL ^ l;
                        InventoryUtils.setHotbarSlot(n - 36);
                    }
                    boolean bl = 5 >> 2;
                    EntityUtil5 entityUtil56 = entityUtil54;
                    BlockHitResult class_39653 = class_39652;
                    HolderUtil.calcBool_163(class_39653, (InteractionHand)entityUtil56, bl);
                    entityUtil5.timer.reset();
                    entityUtil55 = entityUtil5.booleanSetting_4.getValue();
                }
                n2 = ((Boolean)((Object)entityUtil55)).booleanValue();
                if (nArray != null) break block18;
                if (n2 == 0) break block19;
                n2 = -1;
            }
            InventoryUtils.setHotbarSlot(entityUtil5.intValue);
            entityUtil5.intValue = n2;
        }
    }

    @Nullable
    private Player getclass_1657() {
        long l = longValue ^ 0x594C7455A0FBL;
        int[] nArray = AutoTotem.getIntArray_18();
        EntityUtil5 entityUtil5 = entityUtil53;
        if (entityUtil5.enumSetting_2.getValue() == AutoWebMode2.SELF) {
            Minecraft class_3102 = Globals.Minecraft;
            return class_3102.player;
        }
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer class_7462 = MonsterRoomFeature.player;
        block0: for (Object object : WorldUtils.getEntitiesSorted((Entity)class_7462)) {
            EntityUtil5 entityUtil52;
            do {
                if (nArray == null) {
                    if (!(object instanceof Player)) continue block0;
                    object = entityUtil53;
                }
                EntityUtil5 entityUtil53 = (Player)object;
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                Player class_16572 = entityUtil53;
                boolean bl = ((Entity)class_16572).equals((Object)ChatTypeDecoration);
                if (nArray == null) {
                    if (bl) continue block0;
                    EntityUtil5 entityUtil54 = entityUtil53;
                    bl = RusherHackAPI.getRelationManager().isFriend(((Player)entityUtil54).method_5477().getString());
                }
                if (bl) continue block0;
                entityUtil52 = entityUtil53;
            } while (nArray != null);
            return entityUtil52;
        }
        return null;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private List<BlockPos> getList() {
        block21: {
            block22: {
                block23: {
                    block20: {
                        block19: {
                            block18: {
                                var1_1 = EntityUtil5.longValue ^ 40928878305929L;
                                var13_3 = var5_2 = this;
                                var4_4 = var13_3.getclass_1657();
                                var3_5 = AutoTotem.getIntArray_18();
                                this = null;
                                v0 /* !! */  = var4_4;
                                if (var3_5 != null) break block18;
                                if (v0 /* !! */  == null) break block19;
                                v0 /* !! */  = var5_2.enumSetting_2.getValue();
                            }
                            v1 /* !! */  = (AutoWebMode2)v0 /* !! */ ;
                            if (var3_5 != null) ** GOTO lbl16
                            switch (v1 /* !! */ .ordinal()) {
                                case 1: {
                                    v1 /* !! */  = var5_2.numberSetting_2.getValue();
lbl16:
                                    // 2 sources

                                    var6_6 = ((Float)v1 /* !! */ ).floatValue();
                                    var8_8 = null;
                                    var16_9 = var4_4;
                                    var9_10 = WorldUtils.getSphere((Vec3i)((Entity)var16_9).method_24515(), ((Float)var5_2.numberSetting_1.getValue()).floatValue()).iterator();
                                    block4: while (true) {
                                        v2 = var9_10;
                                        while (v2.hasNext()) {
                                            v3 = var9_10.next();
                                            if (var3_5 != null) ** GOTO lbl47
                                            v4 = BlockPosUtil.calcBool_2(v3);
                                            if (var3_5 == null) {
                                                if (v4 == 0) continue block4;
                                                v4 = (int)((Boolean)var5_2.booleanSetting_3.getValue()).booleanValue();
                                            }
                                            if (var3_5 != null) ** GOTO lbl33
                                            if (v4 == 0) ** GOTO lbl36
                                            cfr_temp_0 = Vec3Util.calcFloat_5((Vec3i)var10_11) - 1.0f;
                                            v4 = cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1);
lbl33:
                                            // 2 sources

                                            if (v4 <= 0) {
                                                v2 = var9_10;
                                                continue;
                                            }
lbl36:
                                            // 3 sources

                                            var19_13 = var4_4;
                                            v5 = ((Entity)var19_13).method_73189().method_1022(Vec3.method_24953((Vec3i)var10_11));
                                            if (var3_5 == null) {
                                                if (!(v5 <= var6_6)) continue block4;
                                                v5 = var11_12;
                                            }
                                            var6_6 = v5;
                                            var8_8 = var10_11;
                                            if (var3_5 != null) break block4;
                                            continue block4;
                                        }
                                        break;
                                    }
                                    v3 = var8_8;
lbl47:
                                    // 2 sources

                                    this = v3;
                                    break;
                                }
                                case 0: 
                                case 2: {
                                    var22_14 = var4_4;
                                    this = ((Entity)var22_14).method_24515();
                                }
                            }
                        }
                        var6_7 = new ArrayList<BlockPos>();
                        v6 /* !! */  = this;
                        if (var3_5 != null) break block20;
                        if (v6 /* !! */  == null) {
                            return var6_7;
                        }
                        var6_7.add((BlockPos)this);
                        if (var3_5 != null) break block21;
                        v6 /* !! */  = var5_2.numberSetting.getValue();
                    }
                    if ((Integer)v6 /* !! */  <= 3 >> 1) break block22;
                    v7 = var5_2.enumSetting_2.getValue();
                    if (var3_5 != null) break block23;
                    if (v7 == AutoWebMode2.HOLES) break block22;
                    var6_7.add(this.method_10084());
                    v7 = var5_2.numberSetting.getValue();
                }
                v8 = (Integer)v7;
                if (var3_5 == null) {
                    if (v8 > 2) {
                        v8 = (int)var6_7.add(this.method_10086(2));
                    }
                }
            }
            var6_7.sort(Comparator.comparingDouble((ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, calcFloat_3(net.minecraft.core.Vec3i ), (Lnet/minecraft/BlockPos;)D)()));
        }
        return var6_7;
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block40: {
            Object object2;
            int n;
            block39: {
                Boolean bl;
                block38: {
                    Object object3;
                    int[] nArray;
                    block33: {
                        block34: {
                            block37: {
                                Object object4;
                                Object object5;
                                block35: {
                                    block36: {
                                        Object object6;
                                        block20: {
                                            block32: {
                                                block29: {
                                                    block30: {
                                                        boolean bl2;
                                                        block31: {
                                                            int n2;
                                                            block25: {
                                                                block26: {
                                                                    block28: {
                                                                        Object object7;
                                                                        block27: {
                                                                            long l;
                                                                            block21: {
                                                                                block22: {
                                                                                    block24: {
                                                                                        Object object8;
                                                                                        block23: {
                                                                                            Object object9;
                                                                                            l = longValue ^ 0x1A991710865DL;
                                                                                            nArray = AutoTotem.getIntArray_18();
                                                                                            EntityUtil5 entityUtil5 = object9;
                                                                                            object9 = object;
                                                                                            object = entityUtil5;
                                                                                            boolean bl3 = 2 ^ 3;
                                                                                            boolean bl4 = bl3;
                                                                                            Item class_17922 = net.minecraft.world.item.Items.COBWEB;
                                                                                            n2 = n = InventoryUtils.findItem(class_17922, bl4, bl3);
                                                                                            if (nArray != null) break block21;
                                                                                            long cfr_ignored_0 = 0x5E5D2E646202ED6L ^ l;
                                                                                            if (n2 >= 36) break block22;
                                                                                            object8 = object;
                                                                                            if (nArray != null) break block23;
                                                                                            if (((EntityUtil5)object8).enumSetting_1.getValue() != AutoWebMode.MACRO) break block24;
                                                                                            Object object10 = object;
                                                                                            object8 = object10;
                                                                                            long cfr_ignored_1 = 0x133A305AD5D5A415L ^ l;
                                                                                            ((Module)object10).sendNotification(NotificationType.ERROR, "You have no webs in your hotbar!");
                                                                                        }
                                                                                        ((ToggleableModule)object8).toggle();
                                                                                    }
                                                                                    return;
                                                                                }
                                                                                n2 = ((Boolean)((EntityUtil5)object).booleanSetting.getValue()).booleanValue() ? 1 : 0;
                                                                            }
                                                                            if (nArray != null) break block25;
                                                                            if (n2 != 0) break block26;
                                                                            n2 = n;
                                                                            if (nArray != null) break block25;
                                                                            long cfr_ignored_2 = 0x5E5D2E646202ED6L ^ l;
                                                                            if (n2 == InventoryUtils.getSelectedHotbarSlot() + 36) break block26;
                                                                            n2 = n;
                                                                            if (nArray != null) break block25;
                                                                            long cfr_ignored_3 = 0x4F7DB0D4778786C9L ^ l;
                                                                            if (n2 == 45) break block26;
                                                                            object7 = object;
                                                                            if (nArray != null) break block27;
                                                                            if (((EntityUtil5)object7).enumSetting_1.getValue() != AutoWebMode.MACRO) break block28;
                                                                            Object object11 = object;
                                                                            object7 = object11;
                                                                            long cfr_ignored_4 = 0x5353F8E5E60B7CBAL ^ l;
                                                                            ((Module)object11).sendNotification(NotificationType.ERROR, "You are not holding a web!");
                                                                        }
                                                                        ((ToggleableModule)object7).toggle();
                                                                    }
                                                                    return;
                                                                }
                                                                ((EntityUtil5)object).list = super.getList();
                                                                ((EntityUtil5)object).BlockHitResult = null;
                                                                if (nArray != null) break block29;
                                                                n2 = AutoTotem.autoTotem.isEnabled_1070() ? 1 : 0;
                                                            }
                                                            if (n2 != 0) break block30;
                                                            bl2 = AutoSurround.autoSurround.isEnabled_1271();
                                                            if (nArray != null) break block31;
                                                            if (bl2) break block30;
                                                            bl2 = AutoEat.autoEat.isEnabled_1231();
                                                        }
                                                        if (!bl2) break block32;
                                                    }
                                                    ((EntityUtil5)object).BlockPos = null;
                                                }
                                                return;
                                            }
                                            for (BlockPos class_23382 : ((EntityUtil5)object).list) {
                                                double d = ((Float)((EntityUtil5)object).numberSetting_2.getValue()).floatValue();
                                                boolean bl5 = (Boolean)((EntityUtil5)object).booleanSetting_1.getValue();
                                                boolean bl6 = (Boolean)((EntityUtil5)object).booleanSetting_5.getValue();
                                                VoxelShape class_2652 = Shapes.method_1073();
                                                BlockPos class_23383 = class_23382;
                                                ((EntityUtil5)object).BlockHitResult = HolderUtil.calcclass_3965_12(class_23383, class_2652, bl6, bl5, d);
                                                object6 = object;
                                                while (((EntityUtil5)object6).BlockHitResult != null) {
                                                    object6 = object;
                                                    ((EntityUtil5)object).BlockPos = class_23382;
                                                    if (nArray != null) continue;
                                                    break block20;
                                                }
                                            }
                                            object6 = object;
                                        }
                                        object3 = ((EntityUtil5)object6).BlockHitResult;
                                        if (nArray != null) break block33;
                                        if (object3 != null) break block34;
                                        object5 = (Boolean)((EntityUtil5)object).booleanSetting_7.getValue();
                                        if (nArray != null) break block35;
                                        if (!((Boolean)object5).booleanValue()) break block36;
                                        object5 = object;
                                        if (nArray != null) break block35;
                                        if (((EntityUtil5)object5).intValue != -1) {
                                            InventoryUtils.setHotbarSlot(((EntityUtil5)object).intValue);
                                            ((EntityUtil5)object).intValue = -1;
                                        }
                                    }
                                    object4 = object;
                                    if (nArray != null) break block37;
                                    object5 = ((EntityUtil5)object4).enumSetting_1.getValue();
                                }
                                if (object5 == AutoWebMode.MACRO) {
                                    ((ToggleableModule)object).toggle();
                                }
                                object4 = object;
                            }
                            ((EntityUtil5)object4).BlockPos = null;
                            return;
                        }
                        object3 = ((EntityUtil5)object).booleanSetting_2.getValue();
                    }
                    bl = (Boolean)object3;
                    if (nArray != null) break block38;
                    if (bl.booleanValue()) {
                        Object object12 = object;
                        RusherHackAPI.getRotationManager().updateRotation(((EntityUtil5)object12).BlockHitResult, ((Float)((EntityUtil5)object12).numberSetting_4.getValue()).floatValue());
                    }
                    object2 = object;
                    if (nArray != null) break block39;
                    bl = ((EntityUtil5)object2).enumSetting.getValue();
                }
                if (bl != AutoWebMode3.VANILLA) break block40;
                object2 = object;
            }
            super.doclass_3965_4(((EntityUtil5)object2).BlockHitResult, n);
        }
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        block6: {
            int[] nArray;
            block9: {
                block8: {
                    Object object2;
                    block7: {
                        long l = longValue ^ 0x679A5FE94690L;
                        nArray = AutoTotem.getIntArray_18();
                        EntityUtil5 entityUtil5 = iterator;
                        Iterator<BlockPos> iterator = object;
                        object2 = object = entityUtil5;
                        if (nArray != null) break block7;
                        if (!((Boolean)((EntityUtil5)object2).booleanSetting_6.getValue()).booleanValue()) break block8;
                        object2 = object;
                    }
                    if (((EntityUtil5)object2).BlockPos != null) break block9;
                }
                return;
            }
            IRenderer3D iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
            iRenderer3D.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
            Iterator<BlockPos> iterator = iterator = ((EntityUtil5)object).list.iterator();
            while (iterator.hasNext()) {
                BlockPos class_23382 = iterator.next();
                if (nArray == null) {
                    iterator = iterator;
                    BlockPos class_23383 = class_23382;
                    iRenderer3D.drawBox(class_23383, class_23383.equals((Object)((EntityUtil5)object).BlockPos), 5 >> 2, ((EntityUtil5)object).colorSetting.getValueRGB());
                    continue;
                }
                break block6;
            }
            iRenderer3D.end();
        }
    }

    public EntityUtil5() {
        long l = longValue ^ 0x3A307421EA90L;
        long cfr_ignored_0 = 0x69BED7774DFD9477L ^ l;
        long cfr_ignored_1 = 0x31CB143FC5E09826L ^ l;
        super("AutoWeb", "Automatically places web", ModuleCategory.COMBAT);
        EntityUtil5 entityUtil5 = this;
        long cfr_ignored_2 = 0x889B46BB1A4B555L ^ l;
        this.enumSetting_1 = new EnumSetting<AutoWebMode>("Mode", AutoWebMode.ACTIVE);
        EntityUtil5 entityUtil52 = this;
        long cfr_ignored_3 = 0x742730369C768F55L ^ l;
        entityUtil5.enumSetting_2 = new EnumSetting<AutoWebMode2>("Target", AutoWebMode2.HOLES);
        EntityUtil5 entityUtil53 = this;
        long cfr_ignored_4 = 0x6EFA68F621C271A0L ^ l;
        this.numberSetting_1 = new NumberSetting<Float>("WebDistance", Float.valueOf(2.5f), Float.valueOf(1.0f), Float.valueOf(6.0f)).setVisibility(() -> {
            long l = longValue ^ 0x44103B61A32BL;
            if (this.enumSetting_2.getValue() == AutoWebMode2.HOLES) {
                return 5 >> 2;
            }
            return false;
        });
        EntityUtil5 entityUtil54 = this;
        long cfr_ignored_5 = 0x538CD2D76BE5A2F3L ^ l;
        this.booleanSetting_3 = new BooleanSetting("IgnoreOwnHole", 3 >> 1).setVisibility(() -> {
            long l = longValue ^ 0x32855E638F06L;
            if (this.enumSetting_2.getValue() == AutoWebMode2.HOLES) {
                return (3 & 5) != 0;
            }
            return false;
        });
        EntityUtil5 entityUtil55 = this;
        long cfr_ignored_6 = 0x4DC69BEBA23B3D2FL ^ l;
        this.numberSetting = new NumberSetting<Integer>("Height", 3 >> 1, 3 & 5, 3).setVisibility(() -> {
            long l = longValue ^ 0x46AE43E7893CL;
            if (this.enumSetting_2.getValue() != AutoWebMode2.HOLES) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        EntityUtil5 entityUtil56 = this;
        EntityUtil5 entityUtil57 = this;
        long cfr_ignored_7 = 0x48FF84CB164856C7L ^ l;
        entityUtil57.numberSetting_2 = new NumberSetting<Float>("Range", Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        EntityUtil5 entityUtil58 = this;
        long cfr_ignored_8 = 0xBCBA31BC6C486E6L ^ l;
        long cfr_ignored_9 = 0x1C5AFEAC701AD26BL ^ l;
        entityUtil56.numberSetting_3 = new NumberSetting<Integer>("Delay", 3 ^ 3, 2 & 5, 20);
        EntityUtil5 entityUtil59 = this;
        long cfr_ignored_10 = 0x6B42632CFCB9AB69L ^ l;
        entityUtil58.booleanSetting_5 = new BooleanSetting("StrictDir", 5 >> 2);
        EntityUtil5 entityUtil510 = this;
        long cfr_ignored_11 = 0x73D409FC1E9138CEL ^ l;
        entityUtil56.booleanSetting_1 = new BooleanSetting("Raytrace", 5 >> 3);
        EntityUtil5 entityUtil511 = this;
        long cfr_ignored_12 = 0x13C655C60A411BB5L ^ l;
        entityUtil56.booleanSetting_2 = new BooleanSetting("Rotate", (4 ^ 5) != 0);
        EntityUtil5 entityUtil512 = this;
        long cfr_ignored_13 = 0x1E6D5653D3900B46L ^ l;
        entityUtil56.numberSetting_4 = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
        EntityUtil5 entityUtil513 = this;
        long cfr_ignored_14 = 0x15CEE852D33EB739L ^ l;
        long cfr_ignored_15 = 0x38572C3F6A1D4204L ^ l;
        entityUtil56.enumSetting = new EnumSetting<AutoWebMode3>("Timing", "Rotation timing method used for placements", AutoWebMode3.VANILLA);
        EntityUtil5 entityUtil514 = this;
        long cfr_ignored_16 = 0x61EE5C20848100BEL ^ l;
        long cfr_ignored_17 = 0x3486DD8FF6D0978BL ^ l;
        entityUtil56.booleanSetting = new BooleanSetting("Swap", "Automatically swaps to obsidian", 3 >> 1);
        EntityUtil5 entityUtil515 = this;
        long cfr_ignored_18 = 0x61CEAE91350C3AA1L ^ l;
        long cfr_ignored_19 = 0x1C6FCA0641CB10D2L ^ l;
        entityUtil56.booleanSetting_4 = new BooleanSetting("Silent", "Swap server side only", (3 & 5) != 0);
        EntityUtil5 entityUtil516 = this;
        long cfr_ignored_20 = 0xB627BB5FCD3A2A3L ^ l;
        long cfr_ignored_21 = 0x4786A8768EDE9C97L ^ l;
        entityUtil56.booleanSetting_7 = new BooleanSetting("Return", "Returns to the previous item you were holding", 5 >> 2).setVisibility(() -> {
            long l = longValue ^ 0x1925FDC45E01L;
            int[] nArray = AutoTotem.getIntArray_18();
            boolean bl = (Boolean)this.booleanSetting_4.getValue();
            if (nArray == null) {
                if (!bl) {
                    return (3 & 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        EntityUtil5 entityUtil517 = this;
        long cfr_ignored_22 = 0x1A2C1D4045415745L ^ l;
        entityUtil517.booleanSetting_6 = new BooleanSetting("Render", 3 >> 1);
        EntityUtil5 entityUtil518 = this;
        long cfr_ignored_23 = 0x7A17B44199CFFE8BL ^ l;
        long cfr_ignored_24 = 0x1192024EDF4EE2F6L ^ l;
        entityUtil517.colorSetting = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, 50)).setThemeSync(5 >> 2);
        EntityUtil5 entityUtil519 = this;
        entityUtil518.timer = new Timer();
        EntityUtil5 entityUtil520 = this;
        this.list = new ArrayList<BlockPos>();
        this.intValue = -1;
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.booleanSetting_4;
        settingArray[3 >> 1] = this.booleanSetting_7;
        this.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = this.numberSetting_4;
        settingArray2[3 >> 1] = this.enumSetting;
        this.booleanSetting_2.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[5 >> 3] = this.colorSetting;
        this.booleanSetting_6.addSubSettings(settingArray3);
        long cfr_ignored_25 = 0x1FAA8A53B3472A11L ^ l;
        Setting[] settingArray4 = new Setting[12];
        settingArray4[5 >> 3] = this.enumSetting_1;
        settingArray4[4 ^ 5] = this.enumSetting_2;
        settingArray4[2] = this.numberSetting_1;
        settingArray4[3] = this.booleanSetting_3;
        settingArray4[4] = this.numberSetting;
        settingArray4[5] = this.numberSetting_2;
        long cfr_ignored_26 = 0x261743FC441D001BL ^ l;
        settingArray4[6] = this.numberSetting_3;
        long cfr_ignored_27 = 0x575FE070F4BF7375L ^ l;
        settingArray4[7] = this.booleanSetting_5;
        long cfr_ignored_28 = 0x1820BFC57DC17E5EL ^ l;
        settingArray4[8] = this.booleanSetting_1;
        long cfr_ignored_29 = 0x2CB2818999D9A1C8L ^ l;
        settingArray4[9] = this.booleanSetting_2;
        long cfr_ignored_30 = 0x8C65DBDA3CF89F3L ^ l;
        settingArray4[10] = this.booleanSetting;
        long cfr_ignored_31 = 0x45DC6D4F5B87328BL ^ l;
        settingArray4[11] = this.booleanSetting_6;
        this.registerSettings(settingArray4);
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
                                    l = longValue ^ 0xC82079A945BL;
                                    nArray = AutoTotem.getIntArray_18();
                                    EntityUtil5 entityUtil5 = object4;
                                    object4 = object;
                                    object3 = object = entityUtil5;
                                    if (nArray != null) break block2;
                                    if (((EntityUtil5)object3).enumSetting.getValue() != AutoWebMode3.SEQUENTIAL) break block3;
                                    object3 = object;
                                }
                                if (((EntityUtil5)object3).BlockHitResult == null) break block3;
                                boolean bl = 3 >> 1;
                                boolean bl2 = bl;
                                Item class_17922 = net.minecraft.world.item.Items.COBWEB;
                                n4 = n = InventoryUtils.findItem(class_17922, bl2, bl);
                                if (nArray != null) break block4;
                                long cfr_ignored_0 = 0x5C85436CDF18785L ^ l;
                                if (n4 < 36) break block5;
                                object2 = object;
                                if (nArray != null) break block6;
                                n4 = ((Boolean)((EntityUtil5)object2).booleanSetting.getValue()).booleanValue() ? 1 : 0;
                            }
                            if (n4 != 0) break block7;
                            n3 = n;
                            long cfr_ignored_1 = 0x5E5C4FD56AA3CD0L ^ l;
                            n2 = InventoryUtils.getSelectedHotbarSlot() + 36;
                            if (nArray != null) break block8;
                            if (n3 == n2) break block7;
                            n3 = n;
                            long cfr_ignored_2 = 0x31AE0AD96EA0A76EL ^ l;
                            n2 = 45;
                        }
                        if (n3 == n2) break block7;
                    }
                    return;
                }
                object2 = object;
            }
            super.doclass_3965_4(((EntityUtil5)object2).BlockHitResult, n);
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
                        long l = longValue ^ 0x52924A6F1501L;
                        nArray = AutoTotem.getIntArray_18();
                        Minecraft class_3102 = Globals.Minecraft;
                        object = class_3102.player;
                        if (nArray != null) break block2;
                        if (object == null) break block3;
                        object = this.booleanSetting_7.getValue();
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

    @Override
    public void onEnable() {
        long l = longValue ^ 0x7D3EB44C1020L;
        EntityUtil5 entityUtil5 = this;
        this.list.clear();
        entityUtil5.BlockPos = null;
        entityUtil5.intValue = -1;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EntityUtil5.longValue = VectorUtil.calcUtil3_2(1072569682290037982L, 3888070557605742676L, MethodHandles.lookup().lookupClass()).calcLong_10(18325968309029L);
                        EntityUtil5.listOfObject = new Object[173];
                        EntityUtil5.listOfString_2 = new String[173];
                        EntityUtil5.doVoid_942();
                        EntityUtil5.map = new HashMap<K, V>(13);
                        var11 = EntityUtil5.longValue ^ 64960549250425L;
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
                        var20_3 = new String[25];
                        var18_4 = 0;
                        var17_5 = "J\u00b8\u00b4\u0080\u00abe\u00fa\u00be;\u00045\u00a5\u0015_\u0002\u00d6P\u00cf\u0094\u00de\u00f3n\u008fuf\u008e\u00d5\u0091\u00dcA\u008d9\u0097\u0015\u007f\u00c3\u00cb\u00d3k\u00ec\u00d3\u00d95\u00c7\u009c\u00c2\u000bqs\u0095\u0016`\u00f5\u00a3n\u0010\u00a0\u00faX\u00dcR\u00e5\u008c?\u00b3 \u00c9m\r,\u00ddm\u00a9e\u009f.c\u00e5\u0084\u00c5\u00ab\u001a.\u00e2\u001a\r$a\u00e89[\u00e3\u00a3\u00e1\f\u0016T \u0088I\u008b\u00f9$\u0015\u0093jZ\u00fb\u0002\u000f{g\u00bd\u00db7\u009a4\u00c4\u00a0\u0091h\u0097\u00af\u00aa*\u009f?\u00d1i\u00d7\u0018p\u0090I\u00d0:\u00be\u00e8!\u0094\u0006Gt\u00f4\u0095\u00f6\u00abp\u0004\u0099\u0093E\u0097\u00c0\u00e4@\u009b\u00bd?Bx\u0010\u00db\u00e6\u0017&\u00b3\u00f8G<\u00dc\u0013\u00b5\u00f8\u000e\u0019\u00ea\u000b\u007fx\u00f4\u00b8\u00baG\u00e3\u00cdP\u00f5\u00a0G\u00a7*\u00d8\u00a2J!T\u0012\u00ebXB 9!,\u008c;p\u00bb\u00a4*\u009b7\u0088\u0011\u00a7/N}1\u0010\u00f2hv\u00ae\u0019\u009c\u0002I\u00ec\u00ee\u0098\u00e4\u0002Y\u0007\u00c0\u0010\u00ae\u00f6\u0089K]\u00db\u00ab\u0093\u0095\u009c4\u00d3C\u00eb\u00ab\u00078tH-M\u00a4{\u00a3\u00f8\u0007\u009e\u00ca\u00d9\u0091f\u00c1\u00de\u00ce\u00c9\u0003\u00a6K\u00b1\u00d33\u00e5\u00a8\u00f6\u00ed\u0014\u00e7\u00d3[\u00e3\u0002z\u008bA\u0013\u00eb\u00f2q]\u00e7\u009f\u00e9\u00d5\n\u00a0@hL\u001bC\u009fT\u0019\u0010\u00dfQ\u0002\u00d9\u00ef?\u000b[2\u00bf\u00c2\u00bc\u00bd8\u00dee\u0010\u00da\u00b7\u00c6\u00f58\u00bbnLNF\u0018$\u0084:\u00a0'\u0018i\u00ca\u0088\u00e7\u00e8\u00e7\u0006_)z\u00ad\u00f9`8L\u0015+\u0011\u007fN\u00eb>\\\u00d2\u0010r\u00d88(/\u008b\u00cf\u00ba\u00df\u00c5\u00aa\u00ab\u0087\u008b\u0087)\u0010'\u00ec\u0082\u0092\u00db\u00a0\"#\u00e5\u0010\u00b8\u00e0\u00d9\u00ba\u00d5R\u0010\u009c\u00fe\u00b2#\t\u00e2RYg\u0002\u00c8\u00c5\u00d3\u00c4\u00e6\u00e6\u0018q\u00c2\u00dd\u00c2\u00cbR\u00b5\u0089Q\u00cf\u008d\u0082\u009a\u00aa\u00fb\u00d0\u0013M<\u00f9\u00a5ZT[(\u00ee\u00df(Z1\u0000\u008c\u00ff:Y\u00af2\u0014\u00d8\u00f2hM\u00e5['N\u00bb#-\u0089\u008a<Q-\u0011P\u00abA\u00f7\u0010\u000ej\u00d6\u00a9\u009f\u0010\u001f\u0007\u00fd\u00fd$\u0004r\u008f\u00c4\u00dc4\u00ee\u00f4\u000e\u00c6\u0083\u0010rp\u00d3\u00c1;\u00d3':\u0088\u00d8\u00a5/\u0098a\u0010q\u0010\u0083}z\u00f0\u00ef\u00b1\u00ff\u0016\u00ed\u00be\u00a7\u00e9\u0094.\u00ea5\u0010\u0097\u00b1\"\u0098\u00f0I\u001e+\u00bf!BDuQ\t\u00d5P\u00b1+l\u001a\u00efy\u00a9\u00ba\u00b9\u00b7\u00b4\u00a2[X\u009a\u000f\u001e\u00bdf\n\u0017v\u0081\u0082'w\u0095\u00fc\u00ba|;\u00b6\u000f\u00be\u00b8\u00f2\u00d6\u00de\u00e7>\u0086\u00f2<\u00c38\u00c5\u00ecl\u00da\rlT\r\u001dF\u0017\u00de\u00c9$\u00f0\u00c3\u00b0\n\u00aae\u00d3\u00e8\u00c9[K\f\u0098\u0083$J\u00ef\u0092E\u0085=8\u00cd\u00eb\u00cb\u00ff\u00e0\u00afv\u0013e\u0012})4r\"\u0088V\u0003\u0000Y.{^\u00cc\u00ec\u00aa\u0007\u00fbG\u00a2<\u00aa%\u00fe\u0003!\u00ac\u0089\u00a4\u00063\u00cdS\u0082r\u000f\u00b7\u009e\u00b4\u0007\u00f8\u00e2\n_\u008a\u00988\u0007\u0007\u00ad\u00c9A\u008b\u0081\u000b(O\u00e0\u00f4\u0089\u001a\u00d0n\u00a8\u00ba\u00d9\u00aai\u00ae\u00d9y\u000bz\u00bc\u00f5\u001f\u00b6g\u009c\u001f\u000b\u00cd\u00f6_\u00f9.\t\u00f4\u00d4;^tm\u00a3Dt\u00ca\u00ed\u0003\u0091\u0097]9";
                        var19_6 = "J\u00b8\u00b4\u0080\u00abe\u00fa\u00be;\u00045\u00a5\u0015_\u0002\u00d6P\u00cf\u0094\u00de\u00f3n\u008fuf\u008e\u00d5\u0091\u00dcA\u008d9\u0097\u0015\u007f\u00c3\u00cb\u00d3k\u00ec\u00d3\u00d95\u00c7\u009c\u00c2\u000bqs\u0095\u0016`\u00f5\u00a3n\u0010\u00a0\u00faX\u00dcR\u00e5\u008c?\u00b3 \u00c9m\r,\u00ddm\u00a9e\u009f.c\u00e5\u0084\u00c5\u00ab\u001a.\u00e2\u001a\r$a\u00e89[\u00e3\u00a3\u00e1\f\u0016T \u0088I\u008b\u00f9$\u0015\u0093jZ\u00fb\u0002\u000f{g\u00bd\u00db7\u009a4\u00c4\u00a0\u0091h\u0097\u00af\u00aa*\u009f?\u00d1i\u00d7\u0018p\u0090I\u00d0:\u00be\u00e8!\u0094\u0006Gt\u00f4\u0095\u00f6\u00abp\u0004\u0099\u0093E\u0097\u00c0\u00e4@\u009b\u00bd?Bx\u0010\u00db\u00e6\u0017&\u00b3\u00f8G<\u00dc\u0013\u00b5\u00f8\u000e\u0019\u00ea\u000b\u007fx\u00f4\u00b8\u00baG\u00e3\u00cdP\u00f5\u00a0G\u00a7*\u00d8\u00a2J!T\u0012\u00ebXB 9!,\u008c;p\u00bb\u00a4*\u009b7\u0088\u0011\u00a7/N}1\u0010\u00f2hv\u00ae\u0019\u009c\u0002I\u00ec\u00ee\u0098\u00e4\u0002Y\u0007\u00c0\u0010\u00ae\u00f6\u0089K]\u00db\u00ab\u0093\u0095\u009c4\u00d3C\u00eb\u00ab\u00078tH-M\u00a4{\u00a3\u00f8\u0007\u009e\u00ca\u00d9\u0091f\u00c1\u00de\u00ce\u00c9\u0003\u00a6K\u00b1\u00d33\u00e5\u00a8\u00f6\u00ed\u0014\u00e7\u00d3[\u00e3\u0002z\u008bA\u0013\u00eb\u00f2q]\u00e7\u009f\u00e9\u00d5\n\u00a0@hL\u001bC\u009fT\u0019\u0010\u00dfQ\u0002\u00d9\u00ef?\u000b[2\u00bf\u00c2\u00bc\u00bd8\u00dee\u0010\u00da\u00b7\u00c6\u00f58\u00bbnLNF\u0018$\u0084:\u00a0'\u0018i\u00ca\u0088\u00e7\u00e8\u00e7\u0006_)z\u00ad\u00f9`8L\u0015+\u0011\u007fN\u00eb>\\\u00d2\u0010r\u00d88(/\u008b\u00cf\u00ba\u00df\u00c5\u00aa\u00ab\u0087\u008b\u0087)\u0010'\u00ec\u0082\u0092\u00db\u00a0\"#\u00e5\u0010\u00b8\u00e0\u00d9\u00ba\u00d5R\u0010\u009c\u00fe\u00b2#\t\u00e2RYg\u0002\u00c8\u00c5\u00d3\u00c4\u00e6\u00e6\u0018q\u00c2\u00dd\u00c2\u00cbR\u00b5\u0089Q\u00cf\u008d\u0082\u009a\u00aa\u00fb\u00d0\u0013M<\u00f9\u00a5ZT[(\u00ee\u00df(Z1\u0000\u008c\u00ff:Y\u00af2\u0014\u00d8\u00f2hM\u00e5['N\u00bb#-\u0089\u008a<Q-\u0011P\u00abA\u00f7\u0010\u000ej\u00d6\u00a9\u009f\u0010\u001f\u0007\u00fd\u00fd$\u0004r\u008f\u00c4\u00dc4\u00ee\u00f4\u000e\u00c6\u0083\u0010rp\u00d3\u00c1;\u00d3':\u0088\u00d8\u00a5/\u0098a\u0010q\u0010\u0083}z\u00f0\u00ef\u00b1\u00ff\u0016\u00ed\u00be\u00a7\u00e9\u0094.\u00ea5\u0010\u0097\u00b1\"\u0098\u00f0I\u001e+\u00bf!BDuQ\t\u00d5P\u00b1+l\u001a\u00efy\u00a9\u00ba\u00b9\u00b7\u00b4\u00a2[X\u009a\u000f\u001e\u00bdf\n\u0017v\u0081\u0082'w\u0095\u00fc\u00ba|;\u00b6\u000f\u00be\u00b8\u00f2\u00d6\u00de\u00e7>\u0086\u00f2<\u00c38\u00c5\u00ecl\u00da\rlT\r\u001dF\u0017\u00de\u00c9$\u00f0\u00c3\u00b0\n\u00aae\u00d3\u00e8\u00c9[K\f\u0098\u0083$J\u00ef\u0092E\u0085=8\u00cd\u00eb\u00cb\u00ff\u00e0\u00afv\u0013e\u0012})4r\"\u0088V\u0003\u0000Y.{^\u00cc\u00ec\u00aa\u0007\u00fbG\u00a2<\u00aa%\u00fe\u0003!\u00ac\u0089\u00a4\u00063\u00cdS\u0082r\u000f\u00b7\u009e\u00b4\u0007\u00f8\u00e2\n_\u008a\u00988\u0007\u0007\u00ad\u00c9A\u008b\u0081\u000b(O\u00e0\u00f4\u0089\u001a\u00d0n\u00a8\u00ba\u00d9\u00aai\u00ae\u00d9y\u000bz\u00bc\u00f5\u001f\u00b6g\u009c\u001f\u000b\u00cd\u00f6_\u00f9.\t\u00f4\u00d4;^tm\u00a3Dt\u00ca\u00ed\u0003\u0091\u0097]9".length();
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
                            var20_3[var18_4++] = EntityUtil5.calcString_948(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00ed\u0019+H7\u0083\u0096\u00f6~@\u00f9\u00de(\u00ed\u0001\u00c4\u0010\u00d5\u00f1\u00931r\u00ed9\u001b\u00ed\u009d*\u00b9z\u0012\u009e\u00e7";
                            var19_6 = "\u00ed\u0019+H7\u0083\u0096\u00f6~@\u00f9\u00de(\u00ed\u0001\u00c4\u0010\u00d5\u00f1\u00931r\u00ed9\u001b\u00ed\u009d*\u00b9z\u0012\u009e\u00e7".length();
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
                            var20_3[var18_4++] = EntityUtil5.calcString_948(var21_9).intern();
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
                EntityUtil5.listOfString = var20_3;
                EntityUtil5.listOfString_1 = new String[25];
                EntityUtil5.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00c1\u00ac_\u00e7\u00d1\u00d2\u00deR\fE\u0003|\u0019\u00d6\u0006^\u009d\u00af\u008b\u00d1\u00195\u00f1\u0094\u00a3\u00dc2O\u00ddu\u001f \u00f6\u0086C\u00c7O\u0095\\\u008e\u00bc5j\u009c(3\u00ee\u0018\u001c\u0092w\u0015\u00a8$q\u0003N\u0090\u00c6F`[\u001fn\u00d9\u00c19fc'\t\u00eaI\u0091\u0087f\u00b1l\u00bd\u00f11\u00ea\u00cd\u00be\u0099\u0015\u00fez";
                var5_15 = "\u00c1\u00ac_\u00e7\u00d1\u00d2\u00deR\fE\u0003|\u0019\u00d6\u0006^\u009d\u00af\u008b\u00d1\u00195\u00f1\u0094\u00a3\u00dc2O\u00ddu\u001f \u00f6\u0086C\u00c7O\u0095\\\u008e\u00bc5j\u009c(3\u00ee\u0018\u001c\u0092w\u0015\u00a8$q\u0003N\u0090\u00c6F`[\u001fn\u00d9\u00c19fc'\t\u00eaI\u0091\u0087f\u00b1l\u00bd\u00f11\u00ea\u00cd\u00be\u0099\u0015\u00fez".length();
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
                    var4_14 = "\u00a9\u00f5\u0003\u00ac\t\u001e\u00e4\u00cb\u00c9\u008f\u00f1\u009a\u0004\u00d2\u00ec\u0004";
                    var5_15 = "\u00a9\u00f5\u0003\u00ac\t\u001e\u00e4\u00cb\u00c9\u008f\u00f1\u009a\u0004\u00d2\u00ec\u0004".length();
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
        EntityUtil5.listOfLong = var6_12;
        EntityUtil5.listOfInteger = new Integer[13];
        EntityUtil5.listOfString[1] = "\u00f2\u00964\u008f\u00eb\u00b0\u008a\u00cd\u00c9\u00a6\u00da\u00b6iZ$q+\u00e5\u00c7=<s\u0087\u00e2\u00cc\u00f8,\u00e9\u0093\u0086 b\u00fb2<n\u00e9\u00f0iP\u00f0\u0083\u00e6\u00aeW\u00cck3";
        EntityUtil5.listOfString[6] = "\u00dd\u008b}\u00ab2\u0088Q\u00fb";
        EntityUtil5.listOfString[9] = "C\u0086SV\u00a0J.\u00e2";
        EntityUtil5.listOfString[17] = "\u00c8\u00dffv\u0092\u0087\u00b5\u00b6";
        EntityUtil5.listOfString[23] = "\u00d8*G9{\u00a6#\u00e4";
        EntityUtil5.listOfString_2[2] = "java/lang/Integer";
        EntityUtil5.listOfString_2[4] = "java/lang/Void";
        EntityUtil5.listOfString_2[19] = "java/lang/Boolean";
        EntityUtil5.listOfString_2[27] = "java/lang/Float";
        EntityUtil5.listOfString_2[29] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_447(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_948(byte[] byArray) {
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

    private static String calcString_949(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6E8A;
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
            EntityUtil5.listOfString_1[n2] = EntityUtil5.calcString_948(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1177(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityUtil5.calcString_949(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1341(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1167(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5B0;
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
            EntityUtil5.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1168(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = EntityUtil5.calcInt_1167(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1342(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1169(long l, long l2) {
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
            case 1 -> 47;
            case 2 -> 53;
            case 3 -> 8;
            case 4 -> 48;
            case 5 -> 54;
            case 6 -> 59;
            case 7 -> 4;
            case 8 -> 20;
            case 9 -> 61;
            case 10 -> 6;
            case 11 -> 17;
            case 12 -> 13;
            case 13 -> 2;
            case 14 -> 33;
            case 15 -> 43;
            case 16 -> 34;
            case 17 -> 24;
            case 18 -> 44;
            case 19 -> 16;
            case 20 -> 62;
            case 21 -> 58;
            case 22 -> 52;
            case 23 -> 3;
            case 24 -> 60;
            case 25 -> 0;
            case 26 -> 38;
            case 27 -> 37;
            case 28 -> 21;
            case 29 -> 51;
            case 30 -> 27;
            case 31 -> 45;
            case 32 -> 56;
            case 33 -> 42;
            case 34 -> 39;
            case 35 -> 26;
            case 36 -> 15;
            case 37 -> 36;
            case 38 -> 50;
            case 39 -> 46;
            case 40 -> 12;
            case 41 -> 5;
            case 42 -> 9;
            case 43 -> 32;
            case 44 -> 30;
            case 45 -> 11;
            case 46 -> 1;
            case 47 -> 40;
            case 48 -> 28;
            case 49 -> 63;
            case 50 -> 49;
            case 51 -> 18;
            case 52 -> 31;
            case 53 -> 7;
            case 54 -> 29;
            case 55 -> 41;
            case 56 -> 23;
            case 57 -> 55;
            case 58 -> 14;
            case 59 -> 10;
            case 60 -> 35;
            case 61 -> 22;
            case 62 -> 19;
            default -> 57;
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
        EntityUtil5.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_942() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "t}7U\bohg5\t\u0012{xd~\u0018\u0016s~a$U\u0013wkc~\u04e7";
        objectArray[1] = ",$Rs]\u001f,$E/Q\u00106oE1Q\u00051\u001e\u0014n\u0003N";
        objectArray[2] = Integer.TYPE;
        EntityUtil5.listOfString_2[2] = "java/lang/Integer";
        objectArray[3] = "\\\u0010'bvXB\u0018=-\u0014DE\u0005";
        objectArray[4] = Void.TYPE;
        EntityUtil5.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "\u0000AP#\bQ\u001c[R\u007f\u0012E\fX\u0019n\u0016M\n]C#\u0013I\u001f_\u0019\u041e";
        objectArray[6] = "WtCp\u0001gKnA,\u001bs[m\n=\u001c`](W;\u0007fQhCp wLrM0\u0014";
        objectArray[7] = "\u001fYm:yo\u0014V|u\u0018a\u001f]x/";
        objectArray[8] = "a\n\u0010\u0015\u0000B}\u0010\u0012I\u001aVm\u0013YX\u001dEkV\u0004^\u0006Cg\u0016\u0010\u00157Y{\u0015$^\u0006Cg\u0016\u0010";
        objectArray[9] = "\u0006((g\u0000P\u0006(?;\f_\u001cc?%\fJ\u001b\u0012m|\\";
        objectArray[10] = "6`x:kU*zzfqA:y1wvR<<lqmT0|x:[O6~zuws<fk}wG";
        objectArray[11] = "\u0010\u0014\u001bdE0\r\u0001CF\u0004=\u0015\u0007";
        objectArray[12] = "`P/\u007f4+Ii3e6wS}#f}fTn%# `Oh)c4+hy4y:k\\'";
        objectArray[13] = "k*I0\u000eX`%X\u007fiZu.X4R";
        objectArray[14] = "3.\u001aN((/4\u0018\u00122<?7S\u00036492\tN;-5r\u001b\u0005;)).\u0018N728)\u0011\u0005t\u001038\b\f?\u001e=(\u0018\u00075/%";
        objectArray[15] = "kT#zttwN!&n`gMj7jhaH0zgqm\b1 omw\b+6ldgR7zVme_!&OotS0";
        objectArray[16] = "{j\u0019KW\u0001pe\b\u0004*\u0019cb\u0001M";
        objectArray[17] = "R}X\u0017\f2NgZK\u0016&^d\u0011Z\u0012.XaK\u0017\u0017*Mc\u0011\u00e3";
        objectArray[18] = "L2Z\u00176+P(XK,?@+\u0013Z(7F.I\u0017%.JnN\\0*J.Z\u0017\u00071O/Oj!*W)S^";
        objectArray[19] = Boolean.TYPE;
        EntityUtil5.listOfString_2[19] = "java/lang/Boolean";
        objectArray[20] = "c\u0000\frqq\u007f\u001a\u000e.keo\u0019E?lvi\\\u00189wpe\u001c\frMqa\u0010\u000e.Pax\u0006\u00022d";
        objectArray[21] = "Tp075\u0004Jx*x}\u0004Pr2?t\u001f\u0010S)9w\u0014_\u007f\u0015#k\u0001Rx#$";
        objectArray[22] = "\u0007Vw\\\r\u0017\u001bLu\u0000\u0017\u0003\u000bO>\u0011\u0013\u000b\rJd\\\u001e\u0012\u0001\nv\u0017\u001e\u0016\u001dVu\\\u0012\r\fQ|\u0017Q/\u0007@e\u001e\u001a";
        objectArray[23] = "\u000b&\u0012<]\u000b\"\u001f\u000e&_W8\u000b\u001e%\u0014F?\u0018\u0018`I@$\u001e\u0014 ]\u000b\u0003\u000f\t:SK7Q";
        objectArray[24] = "Wu\r\bBUKo\u000fTXA[lDE\\I]i\u001e\bYMHkD\u041f";
        objectArray[25] = ";\u0014hd&]'\u000ej8<I7\r!);Z1Hl%9E5\bkd$Z;\u0005j9'A:\u0001!\t;E9\u0007a.\u0004Z;\u0005j9'A:\u0001\\#:C";
        objectArray[26] = "AG1%\u0002\u0016JH jj\u0016DG3";
        objectArray[27] = Float.TYPE;
        EntityUtil5.listOfString_2[27] = "java/lang/Float";
        objectArray[28] = "'\u0001VH'T,\u000eG\u0007KW\"\fEHg";
        objectArray[29] = Double.TYPE;
        EntityUtil5.listOfString_2[29] = "java/lang/Double";
        objectArray[30] = "Od\u0007mi\tS~\u00051s\u001dC}N t\u000eE8\u00157r\u0010S8#,w\u0013RC\u0014*w\u000f";
        objectArray[31] = "7\u0002\u000e~\fJ7\u0002\u0019\"\u0000E-I\u0019<\u0000P*8IaQ";
        objectArray[32] = ",'\f9o2,'\u001bec=6l\u001b{c(1\u001dO#4";
        objectArray[33] = "\u0004!;dgo\u0018;98}{\b8r)ys\u000e=(dtj\u0002})>|v\u0018}\u0015$c\u007f\u0005'38lO\u001f:09";
        objectArray[34] = ";l04\u001b\"'v2h\u000167uyy\u0005>1p#4\u0000:$ry\u01b7";
        objectArray[35] = "y\u001e";
        objectArray[36] = "Ul\u0001P\u0001pIv\u0003\f\u001bdYuH\u001d\u001fl_p\u0012P\u0012uS0!\u0012\u001cg[r\u0015";
        objectArray[37] = "&\u007ff?`\u0000:edcz\u0014*f/r~\u001c,cu?s\u0005 #Sda\u001d,\u007fIpq\u001e\b]H";
        objectArray[38] = "Z#V\u0001)tF9T]3`V:\u001fL7hP?E\u0001:q\\\u007fBV(uP<\u001ff\tdY0EF4ox0_N<dG";
        objectArray[39] = "i\u0017\u0000\u000bX?i\u0017\u0017WT0s\\\u0017IT%t-E\u0013\u0000a";
        objectArray[40] = "\u001f6\u0013\u0000\rN\u0001>\tOjO\u0010%\u0004\u0015LI";
        objectArray[41] = "VY7pW\u0010VY ,[\u001fL\u0012 2[\nKcqk\fH";
        objectArray[42] = "0iEK8y,sG\u0017\"m<p\f\u0006&e:uVK+|65W\u0011#`,5u\n8`;NV\f&\u007f";
        objectArray[43] = "Wi\u000b{,\u001cWi\u001c' \u0013M\"\u001c9 \u0006JSNgxB";
        objectArray[44] = "tiAqTvhsC-Nbxp\b<Jj~uRqOnkw\b\u026d";
        objectArray[45] = "]@6M2\u0001]@!\u0011>\u000eG\u000b!\u000f>\u001b@zsTfZ";
        objectArray[46] = "[F)\u0010W\u001b[F>L[\u0014A\r>R[\u0001F|l\u0006\n@";
        objectArray[47] = "3\u0007+?\u0019\u00053\u0007<c\u0015\n)L<}\u0015\u001f.=m$M";
        objectArray[48] = ".\u0006J!\u001b{.\u0006]}\u0017t4M]c\u0017a3<\f9C";
        objectArray[49] = "IW\u001c\u0006GBUM\u001eZ]VENUKY^CK\u000f\u0006TGO\u000b\bQFCCHUagXRD\u000fAZYkD\u0015IRRT";
        objectArray[50] = "Z&-|\u0001)F</ \u001b=V?d1\u001f5P:>|\u001a1E8d\u024a";
        objectArray[51] = "!\\T;PL=FVgJX-E\u001dvNP+@G;\u00e8";
        objectArray[52] = "7&\u001a5Z\u00137&\riV\u001c-m\rwV\t*\u001c]\"\u0001O";
        objectArray[53] = "\u0003\\x]B[\u001fFz\u0001XO\u000fE1\u0010_\\\t\u0000q\u001cDG\nG|\u0012DG\u0003@1=_Z\u0005Hv\u0010QZ\u0005Aq'I^\t";
        objectArray[54] = "BuS|2\u001f^oQ (\u000bNl\u001a1,\u0003Hi@|!\u001aD)R7!\u001eXuQ|-\u0005IrX7n>B`S>%\u000bOkQ\u001f/\u000eXkQ";
        objectArray[55] = "Hvioz(Tlk3`<Do \"d4BjzoJ";
        objectArray[56] = "L\u001eF:\u000e[L\u001eQf\u0002TVUQx\u0002AQ$\u0000'[\u0000";
        objectArray[57] = "W\u007f\rm\u0017cW\u007f\u001a1\u001blM4\u001a/\u001byJEKwI";
        objectArray[58] = "L\u0007!\u0017k\u0007P\u001d#Kq\u0013@\u001ehZu\u001bF\u001b2\u0017p\u001fS\u0019hx";
        objectArray[59] = "|x\u0016\"]mbp\fm0w{i\u00011\u0012lyk";
        objectArray[60] = "nW7A\u0013\u0018p_-\u000e[\u0018jU5IR\u0003*b.dR\u0018fZ$fH\u0003gB(OS";
        objectArray[61] = "\u0006w\u0016!C~\u001am\u0014}Yj\nn_l^y\f+\u0004{Xg\u001a+%f\\n\u001b";
        objectArray[62] = "*^B0/\\*^Ul#S0\u0015Ur#F7d\u0007,t\r";
        objectArray[63] = "z\u001850,\u0014f\u00027l6\u0000v\u0001|}2\bp\u0004&0?\u0011|D {0\u0005p\u0018|W\f\u0004{\u000e7l;\u0013&.";
        objectArray[64] = "^\u0018dkac^\u0018s7mlDSs)myC\"$p4=";
        objectArray[65] = "Vz0RH;J`2\u000eR/Zcy\u001fV'\\f#R[>P&2\n_ M{y\u000e_ ]m%R\u007f8\\f#._ ]m%O~";
        objectArray[66] = "\u0001}|6;bV=++/\u0004dG#m*i\u0005>v+,8\u0001G{*9;]:tk7?8";
        objectArray[67] = "8R{0#u;\\hfOdhTK|%ViDl`)b\u007f8\u007fl 3zVv<w\u007f\u0004\u0002a<5koFo:#\r";
        objectArray[68] = "[.=\u000b\u0003l\u001avg\u000eneLn9\u0017\u0002W\u001e)`@_\u0000\u0018.g\u001eSzX|(\n\u0004\u0000";
        objectArray[69] = "> P,7\u0010u+\u000fcT?H\u0015\"Z\bt> P,7\u0010u+\u000fc";
        objectArray[70] = "B\u0015\u001fX^yP\u000bEY:\u03f5?\u001dKM^c\\\u0010KCS\u0002";
        objectArray[71] = "}\u0013mun3=A\"a9I!B/{4%\u0013\u0016k!iI}\u0013mun3=A\"a9I'U1rip\u007f@(\u007fS";
        objectArray[72] = "l\u001e.;\u0002S5P'y9G\u0005\nseIPw\u0002tv\u0005ko] {\u0002\u0019gZ379";
        objectArray[73] = "WN@4\u001c\u0006\u0005\fGq\u0017a\u0005\u0014Kv\u0004\u001b\u000f\u0015AB\n\u001c\u0004\u0017C\u000eT\\\u0014\u0013Qo\u000e\u0007\tBV\u000eT\\\u0000I_i\u0006\u001e\u0007\fT\u000e";
        objectArray[74] = "y\u0006\u00054CNnJZc<~X&{\u0000q7y\u0006\u00054CNnJZc";
        objectArray[75] = "\t|ewN\f\u0012b$\u001c\u0418pSr$eL\u0016\t}q$ ";
        objectArray[76] = "|$b\u0006\t\u0003|u%\u0002c\u0019wd\\\f\u001f\bsbG\u000f\u0004\u001e\u001a!x\b\u0004Se$v\u001b\nb i!\u0011\u0005\tdg'\u0007c";
        objectArray[77] = "T7\u001b_ibY7S\u000f\u001bbR6|\\\u007fpR\u0010m\u007f\u001b4[)E\u0004d1U:K5";
        objectArray[78] = "%'hX&->9)3\u018fQ{2+X4hy<,B";
        objectArray[79] = "\u0005\u0016\u0005\u0015\u0001?\u001e\bD~\u0536C\u000e\fF\u0014\u001d,\u0003\f\u000eD";
        objectArray[80] = "-\u0013<Tg(\u007f\u0011bF\u0001\u001e[.\u0013=:<w\u0003;Ph>)\u0011";
        objectArray[81] = "$6bk V%3/~RT64=e>fbpb9RA#1\">lU)1e\u0002";
        objectArray[82] = "|A! =\u001fpG4y\fKyY<peG@W<`a!r\u000f'ymB\u007f\u000f)t\f";
        objectArray[83] = "x/\u001b\u0012dPi/\u0004\u000b\u0014hZ\u0006+8RoV\u00162u{Cz8\u0006\u0016jCe!";
        objectArray[84] = "\u0002O,MK|TM5Sr\u0198dT9L\u0018<\\A'GJ\u0002";
        objectArray[85] = " \u0016=O^\\dP-B9VtW!\u0015Ud \u0013yB\u00073 O\"\u0015\bL%A1\u001b9\n$W|\u0015VNbGqr";
        objectArray[86] = "S\t9\u0010_\u001b\u0012Qc\u00152\u0012DI=\f^ \u0013\t`R\u000fw\u0010\b!VU\u0018TN1[2";
        objectArray[87] = ",Bf*}i|\u0014dl{PX!P\u0015CP,Bf*}i|\u0014dl{";
        objectArray[88] = "f\u000fU<5*}\u0011\u0014W\u03b5VkU]/01m\n\u00158";
        objectArray[89] = "u(3\"\u001e\u0017q*3l\u000ep0w:p\u001b(%m*~\fpur2tQ\u000fp|!z`\u001c}i5r\u0003\u0011}g8\u0013";
        objectArray[90] = "\u00100\u000eet0PbAq#JLaLk.&~6\f:tq)5\nu$wP`Lsus)5\f5'wSu^z3 )";
        objectArray[91] = "q?\u0004\u0003w\u0015'o\u0003\u0015jq'cE!b\r2oI?w\u0018#m9];\f#7_\bd@3t9";
        objectArray[92] = "'Efk)~+Cs2\u0018>,^b;_.EV.)|!&[.'q@'Efk)~+Cs2\u0018";
        objectArray[93] = "^\u001e\u0007\tn\u0013B\u0017\nK\u001c\u016f,U\u0003AeHCPX@x\u0014,U\u0004\u0011mH\u001d\u000f^B Y,\u0000\n\u0004xHO\r\n\nu)@]D\u001f}JM]J\u0012\u001c";
        objectArray[94] = "ng\r5Ia4=^xXP99\n D\u0007jh_t(ih2\u0016%\u001932a[4";
        objectArray[95] = "iGGT\u0004$o\u0018\u000fCo\"b\u0011OA\n.b\u0006\\Ho ~\u0018\\\u0016Vxk\u0001Q,\u0002~v\u0002^K\u0004!>\u00155";
        objectArray[96] = "K\u000bbY\u0007C\u0016\\fW\u0004s\u000eUqR\u0002\u001er\bo\u0000\u001c\u0015\u0019La\u0006\ns";
        objectArray[97] = "VIlSDj\u0000KuM}\u02920Y6L\u0019uST6B\u0014\u0014";
        objectArray[98] = "\nA>#\u0010l\f\u001ev4{p\n\u0000\u0012:\u0000j\r\u001d(:\u0007zg\u0012|:\u0017bW\u001bv \u0016\u000b\nA>#\u0010l\f\u001ev4{";
        objectArray[99] = "Xm>w\u0016G_sfjdV\bh\u0010u\u001fA\u0001}-J\r]\u0018y\\~YW\u0015/.v^DY\u0014";
        objectArray[100] = "=J\u000e\u0004An$P\u0010Xzz*B\u0002hGuwVDQ\u001ep8\u000b~";
        objectArray[101] = "j,gz^nq2&\u0011\u0152\u00123/~v\u0001m6!mx";
        objectArray[102] = "]ca^\u00035HleS8%B|cSo{\u001c!9?F5\u001ba>\u0003\t(\u001f,";
        objectArray[103] = "M]eZaP\t\u001buW\u0006Z\u0019\u001cy\u0000jhMX!W:?M]eZaP\t\u001buW\u0006";
        objectArray[104] = "V\u0012~R7>[\u00126\u0002E*P\u0013\u001bX(4P46^.QQ^8\\$2\\^6QE:@V-J*7@\u001e}8";
        objectArray[105] = "*_ \u0010w)z@'[Mo)N?Z1x>z3]1t\"N%!\"x+\u001f O+(|S^\u001b<(>G5_2.(!";
        objectArray[106] = "T<3(\u001b,Cpl\u007fd\u0010w\u000bV\u0005d?B\u007ff=\u001d(\u000e 1";
        objectArray[107] = "(\\(\u001b\u0017\n2PyM+Y=GBDW_,Z\u007fEn_6RwNQ6!\u000b`\u0018\u0012\biDyQ+";
        objectArray[108] = "\u0012W{\u0017c\u0004\u000bMeKX\u0016\u0001TM\u0016(\nhC:\u0004<\u0017\u000bN:\n1v";
        objectArray[109] = "K\u001f\"1.\u0001\u0011\u0010wpB\f\u0015\u001bp2B]\u0000Kc.)\u0019\u000eMuH";
        objectArray[110] = "@6B7\fS\\?Ou~\u041a2}C9C\u000e]9\u0005)NiB<\u0007:BWV6\u0007}~\u0005\u0003;\u001a$\u001d\b\u00035\u0017E\u0012XM \u001f&\u001fXC-~&\u0004\u000b[~G~\u0011\u0012VDG}D\u0010S+B&E\r\u000fD";
        objectArray[111] = "J\u0004V\rYoI\u0004I\u0004R\u0000\u001fAXKtg\u0003;\b\tB=\u0014TLOR0sW\u0000KZa\u0010Z\u0000EW\u0000\u001f\nNP_c\u0012\n@]>9\u0017XV\u0005A<\u0019KX4\u0004qNAW_@\u007fHW1";
        objectArray[112] = "Th\u0007Z5FPj\u0007\u0014%!\u0017;\u001e\u00067!W'X\u0011-J\u0013)^\u0007K";
        objectArray[113] = "\u0007Nu\u000bz`UL+\u0019\u001cM{sY9\u001c6EV}\u0004qdG\bo";
        objectArray[114] = "Jn7\u0015L\u000eU#3\t)\u0000B6,\u0000n\u0010+3,\u0000\u0016\u001bV<m\u000e\u0012~Jn7\u0015L\u000eU#3\t)";
        objectArray[115] = "y=<\u0002<Tw64\u0013U\u016e\u000bte\t<\u00024zn\u0001-";
        objectArray[116] = "V\bnX\u001a\u000eU\bqQ\u0011a\u0005Zf\u0000\u001baV\u0007t\nD\u0007\u0003X8\u001a\u0007aUF4\u001b\u001b\n\u0011H2\r}";
        objectArray[117] = "!k_\u001fu\u0004{d\n^\u0019\u000bwnd[pR\u007f8]\u0002u\u001d\"\u0002\bWf\u0006za\u0005Wh\u000b\u001b";
        objectArray[118] = "s _u)-h>\u001e\u001e\u02c2Q~zWf,6x%\u001fq";
        objectArray[119] = ")4*xFQ38{.z\u0002</@-\u001e\u0004-2}&?\u00047:u-\u0000m+kv0\u0001P,k*qz";
        objectArray[120] = "\u0006E=\u001b\t\u001a\u0006\u0014z\u001fc\u0014\r\u0005\u0018\u001b\u0007\u0016\u000b\u0005.\u001a#\u001c\u001c\u0013*\f8\u001f\u0007\u0005CO\u0007\u0018\u0007H<J\t\u000b\ty";
        objectArray[121] = "7A08\u001fk,_qS\u0173\u0017-\u001a.(\u001c{lBt-q";
        objectArray[122] = "\"U-R^%&\u0006#\u000b2/3CILR-$R\u0012\r\b>3\u0002kXN8b\u0006\u0012UO-aZoZ\u000e#e?(]\t92YrR\\x^";
        objectArray[123] = "\u0001CFM\u0015w\u0019\u0017\u0005N-i\u001f\u0014[UU|\u001f\u0010[E\\\u0015Z\u0006M\u0011F.[\u001aZA-,\u0001\u001eZ\u001fR)\u000f\rT.\u0012n\u0015BV\u0015\u0013r\u0002\u0012=";
        objectArray[124] = "U\u001ed}>zN\u0000%\u0016\u044d\u0006\u000b\u000b'},?\t\u0005 g";
        objectArray[125] = "#0<3v\u001a8.}X\u0210fzo|!y\t\u007f4}<%fz3%?)\u0019\u007f=61\u0018\\2j<>s\u0018<l*X";
        objectArray[126] = "\"0Y\u00191.9.\u0018r\u0511R|%\u001a\u0019#k~+\u001d\u0003";
        objectArray[127] = "aw/I_\u0007`k8\u00194w\u000fE\u0019v\u000bG.34M\n[9c";
        objectArray[128] = "\u0017kR4F_\fu\u0013_\u0125#N2JnVDJ0J F";
        objectArray[129] = "nm\t\u0011):mm\u0016\u0018\"U:4\u0002(t$j(\bC0*l>n";
        objectArray[130] = "9\u0018Jy\u007fT}^Zt\u0018VyX_ c;=L\u0006 \"\u0002dII}\u0018W1ZR%{Z1T_D";
        objectArray[131] = "A/-ek\u001e\u0013#88\u000eZ\u0019{+4IJp&2:i\u0015\u000f#<)g$A/-ek\u001e\u0013#88\u000e";
        objectArray[132] = "d<z?\u000endm=;dacfh\u0013\u0018bg\u0000z,\\\u007f;<51X2\u0002l5-\u0000naa5#\r\u000fn1{6\u0005lc1u;d6fccc\u001b3hpmR";
        objectArray[133] = "\u0000;;G\f\u0003\u00035(\u0011`\u0014Q-\u000e\u001f\u0004\u0006QQm\u001fP\u001f\u0006h4\u001a\u001fB<";
        objectArray[134] = "\u0006!\rC\f$\u001d?L(\u04fcX[?\u0015K\u0010&\\!MV";
        objectArray[135] = "N}q 5\u0005Uc0K\u02d5yC'y30\u001eEx1$";
        objectArray[136] = "H!\u00030\u0014o\u0012.Vqxh\u000e%B \u0004n\bHB1\beI:[+\u00169r";
        objectArray[137] = "('k\"9d:91#]\u023aU>j-7{.,tw6";
        objectArray[138] = "\u0019\u001d9Z5{\u001dN7\u0003Yq\b\u000bKZ%\u007f\u0019\u0016kG\u0002y\u001f\u000bkPYc\u0005\u001czXft\u000eK{<cw^\u000ejZ9x\u000bO\u0006";
        objectArray[139] = "F\t\u0014D!\u0001]\u0017U/&}\u0018\u000fPU%B\u001e\u001f\u0005SOCGP\u0014EpEW\u0005\u0012/";
        objectArray[140] = "&z\u0004}0z=dE\u0016\u01d3\u0006|tEo2`&{\u0010.";
        objectArray[141] = ";[\u001c?_n=W_kg&[\\Y5\u00171)T^&[\n1\u000b\n+\\x9\f\u0019gg";
        objectArray[142] = "\u00186+z-'Nf,l0CNjjG<%Mjlp+C\u00188q$6,\u001b8n-=C";
        objectArray[143] = "Yt\u0017QcuBjV:_\t\u0004j\u000fY\u007fw\u0003tWD";
        objectArray[144] = "\u0001bmt\u0011K[8>9\u0000zV<ja\u001c-\u0005m>=pC\u00077vdA\u0019]d;u";
        objectArray[145] = "pA\u001ac\fj ^\u001d(6-sY\b\u0014Q*\u007fQ\u00059_*\u007fX\u0002R\u000forG\u0000k_9p\u0001\u0006R\\kpO_ Tlc\u0003dhGkdY\u000f,Imr?";
        objectArray[146] = "L\u0019\u0007\u001a\u001dhW\u0007Fq\u051e\u0014AC\u000f\t\u0018sG\u001cG\u001e";
        objectArray[147] = "X9I\u001c%#C'\bw\u054d_\u0006,\n\u001c7f\u0004\"\r\u0006";
        objectArray[148] = ",I9,\u000f~~Kg>itm\\9#\u0000w\u0017\t<&\u000e\"h\f25\u0000\u0013";
        objectArray[149] = "@K\u0001\u000etq\u0016I\u0018\u0010M\u02a7&Q\u0016\u0005-6X\u0007\u0014\u001c3";
        objectArray[150] = "NB\u0005`1JQ\u000f\u0001|TTK\u0019\nd\nSK\u0003\u000e\u00185GBA\u0006e:\u0006LEc";
        objectArray[151] = "&\u0011-\u000ex\u000b=\u000fle\u04fdwx\u0004n\u000ejNz\ni\u0014";
        objectArray[152] = "L\f{KC\u0002W\u0012: \u04b0~AVsXF\u0019G\t;O";
        objectArray[153] = "!!\u001c5\u001cP:?]^\u03cf,x~\\'\u0013C}%]:O";
        objectArray[154] = "v0k<q`vo#a\u001cr`.\tqf|k=Rg!s}i o&`1R";
        objectArray[155] = "W\u0010d\u0011$Z\u001f_}X\u001d\u0005]d{M~\u0005@OUV\u001d]\u001e\u001aeKrXE\u001bx\u0017\u001d\b\u0017_xK~\u0005\u0017Qu*";
        objectArray[156] = "_\u001fq\u0015|I\u0016\u0013v\u0011>#\u0125#4\u00100\u001e\u0001LpV \u0013fO<R(B\u0005B<\\%#";
        objectArray[157] = "[\u007fs%\u0012N\u00060!zsN^l,,$\u0019\u0000;t@\u0016\\\u000fc*>NP\u0003z";
        objectArray[158] = "o\u0012@6\u0012@t\f\u0001]\u014d<6HF`\u001bSr\u000eVm";
        objectArray[159] = "\u0001\u001bM\u0014 w\u001a\u0005\f\u007f\u02e6\u000b_\u000e\u000e\u001422]\u0000\t\u000e";
        objectArray[160] = "}s-\u0011'r<+w\u0014Js~2 \u000e1\u001e:&y\u000ep'c#6SJr60-\u000b)\u007f6> j";
        objectArray[161] = "IhX\t7\u001aRv\u0019b\u0223f\u0017}\u001b\t%_\u0015s\u001c\u0013";
        objectArray[162] = "}2\u0007vV7/>\u0012+3l*~\"#Wp!\u0002E.Pj}}@ CdL";
        objectArray[163] = "AxK}:yCvLgF;\u0012v,w=!\u0015k\u0016w:1\u007fdBw*)OmHm+@AxK}:yCvLgF";
        objectArray[164] = "[:e=<1\u001ab?8Q8Lza!=\n\u001c:>yQ&C?0+,&\u001cwmF";
        objectArray[165] = "\u0016>;M\u001b\u0019\u0007>$Tk$0\b\u0017n/3y!&G\f\n\u001a0&X\u0015";
        objectArray[166] = "SL{}\u0013J]Gslz\u052e!\u001b(k\u001e\u0014B\u0016(e\u0013u";
        objectArray[167] = "%w4$l\u000e>iuO\u015arxi,,p\f\u007fwt1";
        objectArray[168] = "Fz\f\rb=]dMf\u039fA\u0018oO\rpx\u001aaH\u0017";
        objectArray[169] = "\u0010kEC\r\u0011\u0007#Y\u0003f\u000b\u0003ZG\u0001]\u000b\t4\u001aN\u000fT";
        objectArray[170] = "K:\u001fVi^L:C\u0017\u0012\u0002JL\tG\u007f\u0005]\u0002\u0019\u001b|\u0013\np\u0011\u001co_1nBYv\u0002RcBW{c";
        objectArray[171] = "\u00166%Yfu^y<\u0010_6\u001fj4\u001e2\u0011\u0000z4\u001e>,\u0001\u0006dZe2\u0006ia\u0001d/Z\u0006<\u001f2t\u0002{3^<pg<,_%-\fx\"Y3K";
        Object[] objectArray2 = objectArray;
        objectArray[172] = "b!Z\fMK8.\u000fM!V?2\u001du\u0018\u00106r\u0010\u0012JR17\u001bu\u001b\\e2\u0007\u001e_Rc$a";
    }

    private static Class calcClass_843(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityUtil5.calcInt_1169(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2529(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2530(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2531(long l, long l2) {
        int n = EntityUtil5.calcInt_1169(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityUtil5.calcClass_843(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityUtil5.calcClass_843(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityUtil5.calcField_2529(clazz3, string2, clazz2)) != null) {
                    EntityUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityUtil5.calcField_2530(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityUtil5.calcClass_843(536683631768209L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2529(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2530(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2531(long l, long l2) {
        int n = EntityUtil5.calcInt_1169(l, l2);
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
                clazz3 = EntityUtil5.calcClass_843(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityUtil5.calcClass_843(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityUtil5.calcMethod_2529(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityUtil5.calcClass_843(536683631768209L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityUtil5.calcMethod_2530(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityUtil5.calcClass_843(536683631768209L, 0L);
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

    private static MethodHandle calcMethodHandle_843(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dd' || c == 'F' || c == 'z' || c == '\u00ef') {
                field = EntityUtil5.calcField_2531(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'F' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityUtil5.calcMethod_2531(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1178(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityUtil5.calcMethodHandle_843(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1343(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil5.class, "calcObject_1177", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil5.class, "calcInt_1168", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil5.class, "calcObject_1178", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

