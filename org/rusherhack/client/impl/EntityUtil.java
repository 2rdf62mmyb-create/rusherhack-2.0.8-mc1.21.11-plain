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
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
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
import net.minecraft.world.level.EntityGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.AutoSurround;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.AutoTrapMode;
import org.rusherhack.client.impl.AutoTrapMode2;
import org.rusherhack.client.impl.AutoTrapMode3;
import org.rusherhack.client.impl.LogoutSpots;
import org.rusherhack.client.impl.Vec3PlayerData;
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

public final class EntityUtil
extends ToggleableModule {
    private BlockHitResult BlockHitResult;
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting;
    private final Timer timer;
    private final Timer timer_1;
    private final NumberSetting<Integer> numberSetting_1;
    private final NumberSetting<Float> numberSetting_2;
    private final NumberSetting<Integer> numberSetting_3;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final EnumSetting<AutoTrapMode2> enumSetting;
    private int intValue;
    private Player Player;
    private final EnumSetting<AutoTrapMode> enumSetting_1;
    private final BooleanSetting booleanSetting_7;
    private final NumberSetting<Float> numberSetting_4;
    private final BooleanSetting booleanSetting_8;
    private final EnumSetting<AutoTrapMode3> enumSetting_2;
    private final NumberSetting<Float> numberSetting_5;
    private BlockPos BlockPos;
    private final ColorSetting colorSetting;
    private SortedSet<BlockPos> sortedSet;
    private final BooleanSetting booleanSetting_9;
    private final BooleanSetting booleanSetting_10;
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_89(BlockPos var1_1) {
        var2_2 = EntityUtil.longValue ^ 115908432591285L;
        v0 = this;
        this = var1_1 /* !! */ ;
        var1_1 /* !! */  = v0;
        this = Shapes.method_1077().method_1096((double)this.method_10263(), (double)this.method_10264(), (double)this.method_10260());
        var21_3 = Globals.Minecraft;
        var26_4 = this.method_1107();
        var25_5 = null;
        var24_6 = var21_3.level;
        var5_7 = ((EntityGetter)var24_6).method_8335((Entity)var25_5, var26_4).iterator();
        var4_8 = AutoTotem.getIntArray_18();
        block0: while (true) {
            v1 = var5_7;
            block1: while (true) {
                v2 = v1.hasNext();
                do {
                    if (v2 == false) return true;
                    var6_9 = (Entity)var5_7.next();
                    var7_10 /* !! */  = var1_1 /* !! */ ;
                    var11_12 = ((EntityUtil)var7_10 /* !! */ ).Player;
                    var10_11 = var6_9;
                    v3 = var10_11.equals((Object)var11_12);
                    if (var4_8 != null) return v3;
                    if (var4_8 == null) {
                        if (!v3) {
                            v1 = var5_7;
                            continue block1;
                        }
                        var14_13 = var6_9;
                        v3 = var14_13.method_31481();
                    }
                    if (var4_8 == null) {
                        if (v3) continue block0;
                        var17_14 = var6_9;
                        v3 = var17_14.blocksBuilding;
                    }
                    if (var4_8 == null) {
                        if (!v3) {
                            v1 = var5_7;
                            continue block1;
                        }
                        var20_15 = var6_9;
                        v3 = Shapes.method_1074((VoxelShape)this, (VoxelShape)Shapes.method_1078((AABB)var20_15.method_5829()), (BooleanOp)BooleanOp.AND);
                    }
                    if (v3) ** break;
                    continue block0;
                    v2 = 5 >> 3;
                } while (var4_8 != null);
                break;
            }
            break;
        }
        return v2;
    }

    private boolean calcBool_90(Entity object) {
        double d;
        block7: {
            block8: {
                double d2;
                block5: {
                    block6: {
                        long l = longValue ^ 0x7FFD5A7D0009L;
                        int[] nArray = AutoTotem.getIntArray_18();
                        EntityUtil entityUtil = entityUtil2;
                        EntityUtil entityUtil2 = object;
                        object = entityUtil;
                        EntityUtil entityUtil3 = entityUtil2;
                        if (nArray == null) {
                            if (entityUtil3 == null) {
                                return (3 & 4) != 0;
                            }
                            entityUtil3 = entityUtil2;
                        }
                        EntityUtil entityUtil4 = entityUtil3;
                        entityUtil2 = ((Entity)entityUtil4).method_18798();
                        double d3 = ((Vec3)entityUtil2).x - 0.0;
                        d2 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                        if (nArray != null) break block5;
                        if (d2 != false) break block6;
                        double d4 = ((Vec3)entityUtil2).y - 0.0;
                        d2 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                        if (nArray != null) break block5;
                        if (d2 > 0) break block6;
                        double d5 = ((Vec3)entityUtil2).z - 0.0;
                        d = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                        if (nArray != null) break block7;
                        if (d == false) break block8;
                    }
                    d2 = 1.0;
                }
                return (boolean)d2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        block3: {
            long l = longValue ^ 0x4CF6DD277ED9L;
            int[] nArray = AutoTotem.getIntArray_18();
            EntityUtil entityUtil = iterator;
            Iterator iterator = object;
            object = entityUtil;
            if (!((Boolean)((EntityUtil)object).booleanSetting_9.getValue()).booleanValue()) {
                return;
            }
            IRenderer3D iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
            iRenderer3D.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
            Iterator iterator2 = iterator = ((EntityUtil)object).sortedSet.iterator();
            while (iterator2.hasNext()) {
                BlockPos class_23382 = (BlockPos)iterator.next();
                if (nArray == null) {
                    iterator2 = iterator;
                    BlockPos class_23383 = class_23382;
                    iRenderer3D.drawBox(class_23383, class_23383.equals((Object)((EntityUtil)object).BlockPos), 5 >> 2, ((EntityUtil)object).colorSetting.getValueRGB());
                    continue;
                }
                break block3;
            }
            iRenderer3D.end();
        }
    }

    private SortedSet<BlockPos> calcSortedSet(Player object) {
        block12: {
            boolean bl;
            Iterator iterator;
            BlockPos class_23383;
            EntityUtil entityUtil;
            int[] nArray;
            block11: {
                boolean bl2;
                TreeSet<Object> treeSet3;
                HashSet<BlockPos> hashSet;
                EntityUtil entityUtil2;
                block10: {
                    long l = longValue ^ 0x3546206D3E39L;
                    nArray = AutoTotem.getIntArray_18();
                    entityUtil = entityUtil2;
                    Object class_16572 = object;
                    entityUtil2 = ((Entity)class_16572).method_24515();
                    Object class_16573 = class_16572;
                    Object class_16574 = object;
                    if (Math.abs(((Entity)class_16573).method_23318() - Math.floor(((Entity)class_16574).method_23318())) > 0.2) {
                        entityUtil2 = entityUtil2.method_10084();
                    }
                    object = new TreeSet<BlockPos>(Comparator.comparingDouble(BlockHitResultUtil::calcFloat_22));
                    TreeSet<BlockPos> treeSet2 = new TreeSet<BlockPos>(Comparator.comparingDouble(BlockHitResultUtil::calcFloat_22));
                    hashSet = new HashSet<BlockPos>();
                    hashSet.add((BlockPos)entityUtil2);
                    entityUtil.doclass_2338_5((BlockPos)entityUtil2, treeSet2, hashSet);
                    entityUtil2 = (BlockPos)treeSet2.first();
                    block0: for (TreeSet<Object> treeSet3 : treeSet2) {
                        do {
                            class_23383 = (BlockPos)treeSet3;
                            if (WorldUtils.isReplaceble(class_23383.method_10086(2))) continue block0;
                            entityUtil2 = class_23383;
                            treeSet3 = treeSet2;
                        } while (nArray != null);
                        break block10;
                    }
                    treeSet3 = treeSet2;
                }
                iterator = treeSet3.iterator();
                while (iterator.hasNext()) {
                    class_23383 = (BlockPos)iterator.next();
                    bl2 = class_23383.equals((Object)entityUtil2);
                    if (nArray == null) {
                        if (nArray == null && (bl2 || entityUtil.enumSetting_2.getValue() != AutoTrapMode3.EXPOSED)) {
                            object.add(class_23383);
                        }
                        boolean bl3 = class_23383.equals((Object)entityUtil2);
                        if (nArray == null) {
                            if (!bl3 && entityUtil.enumSetting_2.getValue() == AutoTrapMode3.MINIMAL) continue;
                            bl3 = object.add(class_23383.method_10086(5 >> 2));
                        }
                        if (nArray == null) continue;
                    }
                    break block11;
                }
                bl2 = object.add(entityUtil2.method_10086(2));
                iterator = hashSet.iterator();
            }
            while (iterator.hasNext()) {
                class_23383 = (BlockPos)iterator.next();
                object.add(class_23383.method_10086(2));
                bl = (Boolean)entityUtil.booleanSetting_4.getValue();
                if (nArray == null) {
                    if (nArray == null) {
                        if (!bl) continue;
                        object.add(class_23383.method_10086(3));
                    }
                    if (nArray == null) continue;
                }
                break block12;
            }
            bl = object.removeIf(class_23382 -> {
                long l = longValue ^ 0x6508DBB41AE6L;
                int[] nArray = AutoTotem.getIntArray_18();
                boolean bl = WorldUtils.isReplaceble(class_23382);
                if (nArray == null) {
                    if (!bl) {
                        return (2 ^ 3) != 0;
                    }
                    bl = false;
                }
                return bl;
            });
        }
        return object;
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
                        long l = longValue ^ 0xE63A69109A8L;
                        nArray = AutoTotem.getIntArray_18();
                        Minecraft class_3102 = Globals.Minecraft;
                        object = class_3102.player;
                        if (nArray != null) break block2;
                        if (object == null) break block3;
                        object = this.booleanSetting_10.getValue();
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
        long l = longValue ^ 0x21CF58B20C89L;
        EntityUtil entityUtil = this;
        EntityUtil entityUtil2 = this;
        entityUtil2.sortedSet.clear();
        Object var4_2 = null;
        EntityUtil entityUtil3 = entityUtil2;
        entityUtil3.Player = var4_2;
        entityUtil.BlockPos = null;
        entityUtil.intValue = -1;
    }

    public EntityUtil() {
        long l = longValue ^ 0x6EA96C7BB21CL;
        long cfr_ignored_0 = 0x353D92AE685B98F5L ^ l;
        long cfr_ignored_1 = 0x11541BD1DE375C98L ^ l;
        super("AutoTrap", "Automatically traps enemies with obsidian", ModuleCategory.COMBAT);
        EntityUtil entityUtil = this;
        long cfr_ignored_2 = 0x11B83202488063AAL ^ l;
        this.enumSetting_1 = new EnumSetting<AutoTrapMode>("Mode", AutoTrapMode.ACTIVE);
        EntityUtil entityUtil2 = this;
        long cfr_ignored_3 = 0x22B91D6FD91E93E7L ^ l;
        long cfr_ignored_4 = 0x196D5528E362B335L ^ l;
        long cfr_ignored_5 = 0x4CD36446E1EC47C9L ^ l;
        entityUtil.numberSetting_1 = new NumberSetting<Integer>("MoveDelay", 10, 3 ^ 3, 20).setVisibility(() -> {
            long l = longValue ^ 0x5DDA56CEC17AL;
            if (this.enumSetting_1.getValue() == AutoTrapMode.ACTIVE) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        EntityUtil entityUtil3 = this;
        EntityUtil entityUtil4 = this;
        long cfr_ignored_6 = 0x25889F950CB3F6CEL ^ l;
        entityUtil4.enumSetting_2 = new EnumSetting<AutoTrapMode3>("TrapType", AutoTrapMode3.NORMAL);
        EntityUtil entityUtil5 = this;
        long cfr_ignored_7 = 0x628A802674AED2B2L ^ l;
        entityUtil3.booleanSetting_5 = new BooleanSetting("FriendProtect", 5 >> 2);
        EntityUtil entityUtil6 = this;
        long cfr_ignored_8 = 0x16D5CCC07C6ADD29L ^ l;
        entityUtil5.booleanSetting_7 = new BooleanSetting("IgnoreSelf", (4 ^ 5) != 0);
        EntityUtil entityUtil7 = this;
        long cfr_ignored_9 = 0x380113F4CA21A326L ^ l;
        entityUtil3.booleanSetting_3 = new BooleanSetting("LogoutSpots", (3 & 4) != 0);
        EntityUtil entityUtil8 = this;
        long cfr_ignored_10 = 0x3EAED9F7CA7652C9L ^ l;
        entityUtil3.booleanSetting_8 = new BooleanSetting("Dynamic", (3 & 4) != 0);
        EntityUtil entityUtil9 = this;
        long cfr_ignored_11 = 0x1EA5732FDA87BEDBL ^ l;
        entityUtil3.booleanSetting_4 = new BooleanSetting("AntiStep", 5 >> 3);
        EntityUtil entityUtil10 = this;
        long cfr_ignored_12 = 0x42CEC33D889CE0C9L ^ l;
        entityUtil3.numberSetting_4 = new NumberSetting<Float>("EnemyRange", Float.valueOf(5.0f), Float.valueOf(0.0f), Float.valueOf(6.0f));
        EntityUtil entityUtil11 = this;
        long cfr_ignored_13 = 0x5827C2123AD969C3L ^ l;
        entityUtil3.numberSetting = new NumberSetting<Float>("PlaceRange", Float.valueOf(4.5f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        EntityUtil entityUtil12 = this;
        long cfr_ignored_14 = 0x453FC4646664AEF5L ^ l;
        entityUtil3.numberSetting_5 = new NumberSetting<Float>("WallRange", Float.valueOf(3.0f), Float.valueOf(1.0f), Float.valueOf(6.0f));
        EntityUtil entityUtil13 = this;
        long cfr_ignored_15 = 0x55A7F6AAABBB20A3L ^ l;
        long cfr_ignored_16 = 0x12D6DDB5627F55BCL ^ l;
        entityUtil3.numberSetting_3 = new NumberSetting<Integer>("PlaceDelay", 3 >> 2, 2 & 5, 20);
        EntityUtil entityUtil14 = this;
        long cfr_ignored_17 = 0x10AB0DA8C01FDAB2L ^ l;
        entityUtil3.booleanSetting_6 = new BooleanSetting("StrictDir", (2 ^ 3) != 0);
        EntityUtil entityUtil15 = this;
        long cfr_ignored_18 = 0x34DD8A1D37999E17L ^ l;
        entityUtil3.booleanSetting_1 = new BooleanSetting("Rotate", (3 & 5) != 0);
        EntityUtil entityUtil16 = this;
        long cfr_ignored_19 = 0x1B16A376B4D2800AL ^ l;
        entityUtil3.numberSetting_2 = new NumberSetting<Float>("Speed", Float.valueOf(180.0f), Float.valueOf(20.0f), Float.valueOf(180.0f)).incremental(1.0);
        EntityUtil entityUtil17 = this;
        long cfr_ignored_20 = 0x3722C68B745DDFD3L ^ l;
        long cfr_ignored_21 = 0x234866A4D84385D8L ^ l;
        entityUtil3.enumSetting = new EnumSetting<AutoTrapMode2>("Timing", "Rotation timing method used for placements", AutoTrapMode2.VANILLA);
        EntityUtil entityUtil18 = this;
        long cfr_ignored_22 = 0x6C35913097BE4F53L ^ l;
        long cfr_ignored_23 = 0x5765F40B9BCEB225L ^ l;
        entityUtil3.booleanSetting_2 = new BooleanSetting("Swap", "Automatically swaps to obsidian", (4 ^ 5) != 0);
        EntityUtil entityUtil19 = this;
        long cfr_ignored_24 = 0x147577DA789DD91BL ^ l;
        long cfr_ignored_25 = 0x77EFB0F0029FB3CFL ^ l;
        entityUtil3.booleanSetting = new BooleanSetting("Silent", "Swap server side only", 5 >> 2);
        EntityUtil entityUtil20 = this;
        long cfr_ignored_26 = 0x24058321832A430CL ^ l;
        long cfr_ignored_27 = 0x4EB6041B4594C9F0L ^ l;
        entityUtil3.booleanSetting_10 = new BooleanSetting("Return", "Returns to the previous item you were holding", 3 >> 1).setVisibility(() -> {
            long l = longValue ^ 0x5239A8486CC2L;
            int[] nArray = AutoTotem.getIntArray_18();
            boolean bl = (Boolean)this.booleanSetting.getValue();
            if (nArray == null) {
                if (!bl) {
                    return 3 >> 1;
                }
                bl = false;
            }
            return bl;
        });
        EntityUtil entityUtil21 = this;
        EntityUtil entityUtil22 = this;
        long cfr_ignored_28 = 0x5176BE006AAA14C8L ^ l;
        entityUtil22.booleanSetting_9 = new BooleanSetting("Render", (4 ^ 5) != 0);
        EntityUtil entityUtil23 = this;
        long cfr_ignored_29 = 0x396E4183AE7375B2L ^ l;
        long cfr_ignored_30 = 0x61676499CA92CE6L ^ l;
        entityUtil21.colorSetting = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, 50)).setThemeSync(3 >> 1);
        EntityUtil entityUtil24 = this;
        entityUtil23.timer_1 = new Timer();
        EntityUtil entityUtil25 = this;
        entityUtil21.timer = new Timer();
        EntityUtil entityUtil26 = this;
        this.sortedSet = new TreeSet<BlockPos>();
        this.intValue = -1;
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.numberSetting_2;
        settingArray[3 >> 1] = this.enumSetting;
        this.booleanSetting_1.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 >> 2] = this.booleanSetting;
        settingArray2[3 & 5] = this.booleanSetting_10;
        this.booleanSetting_2.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[3 & 4] = this.colorSetting;
        this.booleanSetting_9.addSubSettings(settingArray3);
        long cfr_ignored_31 = 0x28BE5CEDD6A139F1L ^ l;
        Setting[] settingArray4 = new Setting[16];
        settingArray4[5 >> 3] = this.enumSetting_1;
        settingArray4[5 >> 2] = this.numberSetting_1;
        settingArray4[2] = this.enumSetting_2;
        settingArray4[3] = this.booleanSetting_5;
        settingArray4[4] = this.booleanSetting_7;
        settingArray4[5] = this.booleanSetting_3;
        long cfr_ignored_32 = 0x69D580B60A3607C5L ^ l;
        settingArray4[6] = this.booleanSetting_8;
        long cfr_ignored_33 = 0x5CDE2AAFBE59E9C6L ^ l;
        settingArray4[7] = this.booleanSetting_4;
        long cfr_ignored_34 = 0x461D2423B76F1DF1L ^ l;
        settingArray4[8] = this.numberSetting_4;
        long cfr_ignored_35 = 0x302F9E8A3B9A1CECL ^ l;
        settingArray4[9] = this.numberSetting;
        long cfr_ignored_36 = 0x582E3DF273F416ACL ^ l;
        settingArray4[10] = this.numberSetting_5;
        long cfr_ignored_37 = 0x2BFA4EDFBC0901F4L ^ l;
        settingArray4[11] = this.numberSetting_3;
        long cfr_ignored_38 = 0x7BA3B11BC0A656AL ^ l;
        settingArray4[12] = this.booleanSetting_6;
        long cfr_ignored_39 = 0x1EFC8C116C30B13L ^ l;
        settingArray4[13] = this.booleanSetting_1;
        long cfr_ignored_40 = 0x6B0AAC19149C1C61L ^ l;
        settingArray4[14] = this.booleanSetting_2;
        long cfr_ignored_41 = 0x5F9E026555376005L ^ l;
        settingArray4[15] = this.booleanSetting_9;
        this.registerSettings(settingArray4);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doclass_3965_3(BlockHitResult var1_3, int var2_4) {
        block22: {
            block21: {
                block20: {
                    block18: {
                        block19: {
                            block16: {
                                block17: {
                                    block13: {
                                        block14: {
                                            block15: {
                                                var3_6 = EntityUtil.longValue ^ 87480568041004L;
                                                var5_7 = AutoTotem.getIntArray_18();
                                                var0_1 = var2_4;
                                                v0 = var2_5 = this;
                                                v1 = v0.timer_1.ticksPassed((Integer)v0.numberSetting_3.getValue());
                                                if (var5_7 == null) {
                                                    if (v1 == 0) {
                                                        return;
                                                    }
                                                    v1 = 0;
                                                }
                                                var7_8 = v1;
                                                var6_9 = RusherHackAPI.getRotationManager().getLookRaycast(var1_3.method_17777());
                                                v2 /* !! */  = var6_9.method_17783();
                                                if (var5_7 != null) break block13;
                                                if (v2 /* !! */  == HitResult.class_240.MISS) break block14;
                                                v3 = var1_3;
                                                if (var5_7 != null) break block15;
                                                if (v3.method_17780() != var6_9.method_17780()) ** GOTO lbl40
                                                v3 = var6_9;
                                            }
                                            var1_3 = v3;
                                            v4 = var0_1;
                                            break block16;
                                        }
                                        v2 /* !! */  = var2_5.booleanSetting_1.getValue();
                                    }
                                    v5 /* !! */  = (Boolean)v2 /* !! */ ;
                                    if (var5_7 != null) break block17;
                                    if (!v5 /* !! */ .booleanValue()) ** GOTO lbl40
                                    v5 /* !! */  = var2_5.enumSetting.getValue();
                                }
                                if (v5 /* !! */  == AutoTrapMode2.INSTANT) {
                                    var7_8 = 5 >> 2;
                                    v4 = var0_1;
                                } else {
                                    return;
lbl40:
                                    // 2 sources

                                    v4 = var0_1;
                                }
                            }
                            3843570257953616839L ^ var3_6;
                            var6_9 = v4 < 45 ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                            v6 = var2_5;
                            if (var5_7 != null) break block18;
                            if (v6.intValue == -1) break block19;
                            v6 = var2_5;
                            if (var5_7 != null) break block18;
                            if (!((Boolean)v6.booleanSetting.getValue()).booleanValue()) break block20;
                        }
                        v6 = var2_5;
                    }
                    v6.intValue = InventoryUtils.getSelectedHotbarSlot();
                }
                if (var6_9 == InteractionHand.MAIN_HAND) {
                    1836177802991864590L ^ var3_6;
                    InventoryUtils.setHotbarSlot(var0_1 - 36);
                }
                v7 = var7_8;
                if (var5_7 == null) {
                    if (v7 != 0) {
                        var0_2 = RotationUtils.getRotations(var1_3.method_17784());
                        var8_10 = Globals.Minecraft;
                        var11_11 = var8_10.player;
                        var14_12 = Globals.Minecraft;
                        var17_13 = var14_12.player;
                        var20_14 = Globals.Minecraft;
                        var23_15 = var20_14.player;
                        var27_16 = new ServerboundMovePlayerPacket.class_2831(var0_2[5 >> 3], var0_2[3 >> 1], ((Entity)var17_13).method_24828(), ((Entity)var23_15).horizontalCollision);
                        var26_17 = var11_11.connection;
                        ((ClientCommonPacketListenerImpl)var26_17).method_52787((Packet)var27_16);
                        ((IMixinMultiPlayerGameMode)Globals.Minecraft.gameMode).invokeEnsureHasSentCarriedItem();
                        var30_18 = Globals.Minecraft;
                        var33_19 = var30_18.player;
                        v8 = 2 & 5;
                        var37_20 = new ServerboundUseItemPacket((InteractionHand)var6_9, v8, var0_2[v8], var0_2[3 >> 1]);
                        var36_21 = var33_19.connection;
                        ((ClientCommonPacketListenerImpl)var36_21).method_52787((Packet)var37_20);
                    }
                    var40_22 = 3 & 5;
                    var39_23 = var6_9;
                    var38_24 = var1_3;
                    HolderUtil.calcBool_163(var38_24, (InteractionHand)var39_23, var40_22);
                    var2_5.timer_1.reset();
                    v7 = (int)((Boolean)var2_5.booleanSetting.getValue()).booleanValue();
                }
                if (var5_7 != null) break block21;
                if (v7 == 0) break block22;
                v7 = -1;
            }
            InventoryUtils.setHotbarSlot(var2_5.intValue);
            var2_5.intValue = v7;
        }
    }

    private void doclass_2338_5(BlockPos class_23382, Set<BlockPos> set, Set<BlockPos> set2) {
        int n;
        long l = longValue ^ 0x3D0ADD8B5AA5L;
        EntityUtil entityUtil = entityUtil2;
        Direction[] class_2350Array = Direction.values();
        int n2 = class_2350Array.length;
        int[] nArray = AutoTotem.getIntArray_18();
        int n3 = n = 5 >> 3;
        while (n3 < n2) {
            block5: {
                block6: {
                    block7: {
                        EntityUtil entityUtil2 = class_2350Array[n];
                        if (entityUtil2.method_10166() == Direction.class_2351.Y && nArray == null) break block5;
                        entityUtil2 = class_23382.method_10081(entityUtil2.method_62675());
                        n3 = entityUtil.calcBool_89((BlockPos)entityUtil2) ? 1 : 0;
                        if (nArray != null) break block6;
                        if (n3 == 0) break block7;
                        set.add((BlockPos)entityUtil2);
                        if (nArray == null) break block5;
                    }
                    n3 = ((Boolean)entityUtil.booleanSetting_8.getValue()).booleanValue() ? 1 : 0;
                }
                if (nArray != null) continue;
                if (n3 != 0 && (set2.add((BlockPos)entityUtil2) || nArray != null)) {
                    entityUtil.doclass_2338_5((BlockPos)entityUtil2, set, set2);
                }
            }
            n3 = ++n;
        }
    }

    @Override
    public String getMetadata() {
        block3: {
            Player class_16572;
            block2: {
                long l = longValue ^ 0x29DFB35BEF9AL;
                int[] nArray = AutoTotem.getIntArray_18();
                EntityUtil entityUtil = this;
                class_16572 = entityUtil.Player;
                if (nArray != null) break block2;
                if (class_16572 == null) break block3;
                EntityUtil entityUtil2 = this;
                class_16572 = entityUtil2.Player;
            }
            Player class_16573 = class_16572;
            return class_16573.method_5477().getString();
        }
        return "";
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(priority=-3)
    public void setEventUpdate(EventUpdate var1_2) {
        block68: {
            block67: {
                block66: {
                    block61: {
                        block62: {
                            block65: {
                                block63: {
                                    block64: {
                                        block46: {
                                            block60: {
                                                block56: {
                                                    block59: {
                                                        block57: {
                                                            block58: {
                                                                block54: {
                                                                    block55: {
                                                                        block51: {
                                                                            block52: {
                                                                                block53: {
                                                                                    block48: {
                                                                                        block49: {
                                                                                            block50: {
                                                                                                block47: {
                                                                                                    var2_3 = EntityUtil.longValue ^ 128807364894393L;
                                                                                                    var4_4 = AutoTotem.getIntArray_18();
                                                                                                    v0 = this;
                                                                                                    this = var1_2;
                                                                                                    var1_2 = v0;
                                                                                                    var9_5 = 4 ^ 5;
                                                                                                    var8_6 = var9_5;
                                                                                                    var7_7 = net.minecraft.world.item.Items.OBSIDIAN;
                                                                                                    v1 = var0_1 = InventoryUtils.findItem(var7_7, var8_6, var9_5);
                                                                                                    if (var4_4 != null) break block47;
                                                                                                    8978107348873390433L ^ var2_3;
                                                                                                    if (v1 < 36) {
                                                                                                        v2 = var1_2;
                                                                                                        if (var4_4 == null) {
                                                                                                            if (v2.enumSetting_1.getValue() == AutoTrapMode.MACRO) {
                                                                                                                v3 = var1_2;
                                                                                                                1170368554418374570L ^ var2_3;
                                                                                                                v3.sendNotification(NotificationType.ERROR, "You have no obsidian in your hotbar!");
                                                                                                                v3.toggle();
                                                                                                            }
                                                                                                            v2 = var1_2;
                                                                                                        }
                                                                                                        var13_8 = null;
                                                                                                        var12_9 = v2;
                                                                                                        ((EntityUtil)var12_9).Player = var13_8;
                                                                                                        return;
                                                                                                    }
                                                                                                    v4 = var1_2;
                                                                                                    if (var4_4 != null) break block48;
                                                                                                    v1 = (int)((Boolean)v4.booleanSetting_2.getValue()).booleanValue();
                                                                                                }
                                                                                                if (v1 != 0) break block49;
                                                                                                v5 = var0_1;
                                                                                                1836152867000277915L ^ var2_3;
                                                                                                v6 = InventoryUtils.getSelectedHotbarSlot() + 36;
                                                                                                if (var4_4 != null) break block50;
                                                                                                if (v5 == v6) break block49;
                                                                                                v5 = var0_1;
                                                                                                9094471274714527208L ^ var2_3;
                                                                                                v6 = 45;
                                                                                            }
                                                                                            if (v5 != v6) {
                                                                                                v7 = var1_2;
                                                                                                if (var4_4 == null) {
                                                                                                    if (v7.enumSetting_1.getValue() == AutoTrapMode.MACRO) {
                                                                                                        v8 = var1_2;
                                                                                                        4486117659081969491L ^ var2_3;
                                                                                                        v8.sendNotification(NotificationType.ERROR, "You are not holding obsidian!");
                                                                                                        v8.toggle();
                                                                                                    }
                                                                                                    v7 = var1_2;
                                                                                                }
                                                                                                var17_10 = null;
                                                                                                var16_11 = v7;
                                                                                                ((EntityUtil)var16_11).Player = var17_10;
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                        v9 = var1_2;
                                                                                        v4 = var20_12 = v9;
                                                                                        var24_13 = ((EntityUtil)var20_12).getclass_1657();
                                                                                        var23_14 = v9;
                                                                                        ((EntityUtil)var23_14).Player = var24_13;
                                                                                    }
                                                                                    if (var4_4 == null) {
                                                                                        var27_15 = v4;
                                                                                        if (((EntityUtil)var27_15).Player == null) {
                                                                                            return;
                                                                                        }
                                                                                        v4 = var1_2;
                                                                                    }
                                                                                    var30_16 = var1_2;
                                                                                    var34_17 = ((EntityUtil)var30_16).Player;
                                                                                    var33_18 = var30_16;
                                                                                    var30_16.sortedSet = ((EntityUtil)var33_18).calcSortedSet(var34_17);
                                                                                    v4.BlockHitResult = null;
                                                                                    if (var4_4 != null) break block51;
                                                                                    if (AutoTotem.autoTotem.isEnabled_1070()) break block52;
                                                                                    v10 = AutoSurround.autoSurround.isEnabled_1271();
                                                                                    if (var4_4 != null) break block53;
                                                                                    if (v10) break block52;
                                                                                    v11 = AutoEat.autoEat;
                                                                                    if (var4_4 != null) break block54;
                                                                                    v10 = v11.isEnabled_1231();
                                                                                }
                                                                                if (!v10) break block55;
                                                                            }
                                                                            var1_2.BlockPos = null;
                                                                        }
                                                                        return;
                                                                    }
                                                                    v11 = var1_2.enumSetting_1.getValue();
                                                                }
                                                                v12 = AutoTrapMode.ACTIVE;
                                                                if (var4_4 != null) break block56;
                                                                if (v11 != v12) break block57;
                                                                var37_19 = var1_2;
                                                                var41_20 = ((EntityUtil)var37_19).Player;
                                                                var40_21 = var37_19;
                                                                v13 = ((EntityUtil)var40_21).calcBool_90((Entity)var41_20);
                                                                if (var4_4 != null) break block58;
                                                                if (v13) {
                                                                    var1_2.timer.reset();
                                                                }
                                                                v11 = var1_2;
                                                                if (var4_4 != null) break block59;
                                                                v13 = v11.timer.ticksPassed((Integer)v11.numberSetting_1.getValue());
                                                            }
                                                            if (!v13) {
                                                                var1_2.sortedSet.clear();
                                                                return;
                                                            }
                                                        }
                                                        v14 = var1_2;
                                                        if (var4_4 != null) break block60;
                                                        v11 = v14.enumSetting_1.getValue();
                                                    }
                                                    v12 = AutoTrapMode.UNTIL_MOVE;
                                                }
                                                if (v11 == v12) {
                                                    v14 = var1_2;
                                                    if (var4_4 == null) {
                                                        var44_22 = v14;
                                                        var47_24 = v14;
                                                        var48_23 = ((EntityUtil)var44_22).Player;
                                                        if (((EntityUtil)var47_24).calcBool_90((Entity)var48_23)) {
                                                            var1_2.toggle();
                                                            return;
                                                        } else {
                                                            ** GOTO lbl-1000
                                                        }
                                                    }
                                                } else lbl-1000:
                                                // 3 sources

                                                {
                                                    v14 = var1_2;
                                                }
                                            }
                                            for (BlockPos var6_26 : v14.sortedSet) {
                                                var53_30 = ((Float)var1_2.numberSetting_5.getValue()).floatValue();
                                                var51_29 = ((Float)var1_2.numberSetting.getValue()).floatValue();
                                                var50_28 = (Boolean)var1_2.booleanSetting_6.getValue();
                                                var49_27 = var6_26;
                                                var1_2.BlockHitResult = HolderUtil.calcclass_3965_9(var49_27, var50_28, var51_29, var53_30);
                                                v15 = var1_2;
                                                while (v15.BlockHitResult != null) {
                                                    v15 = var1_2;
                                                    var1_2.BlockPos = var6_26;
                                                    if (var4_4 != null) continue;
                                                    break block46;
                                                }
                                            }
                                            v15 = var1_2;
                                        }
                                        v16 /* !! */  = v15.BlockHitResult;
                                        if (var4_4 != null) break block61;
                                        if (v16 /* !! */  != null) break block62;
                                        v17 = (Boolean)var1_2.booleanSetting_10.getValue();
                                        if (var4_4 != null) break block63;
                                        if (!v17.booleanValue()) break block64;
                                        v17 = var1_2;
                                        if (var4_4 != null) break block63;
                                        if (v17.intValue != -1) {
                                            InventoryUtils.setHotbarSlot(var1_2.intValue);
                                            var1_2.intValue = -1;
                                        }
                                    }
                                    v18 = var1_2;
                                    if (var4_4 != null) break block65;
                                    v17 = v18.enumSetting_1.getValue();
                                }
                                if (v17 == AutoTrapMode.MACRO) {
                                    var1_2.toggle();
                                }
                                v18 = var1_2;
                            }
                            v18.BlockPos = null;
                            return;
                        }
                        v16 /* !! */  = var1_2.booleanSetting_1.getValue();
                    }
                    v19 /* !! */  = (Boolean)v16 /* !! */ ;
                    if (var4_4 != null) break block66;
                    if (v19 /* !! */ .booleanValue()) {
                        v20 = var1_2;
                        RusherHackAPI.getRotationManager().updateRotation(v20.BlockHitResult, ((Float)v20.numberSetting_2.getValue()).floatValue());
                    }
                    v21 = var1_2;
                    if (var4_4 != null) break block67;
                    v19 /* !! */  = v21.enumSetting.getValue();
                }
                if (v19 /* !! */  == AutoTrapMode2.SEQUENTIAL) break block68;
                v21 = var1_2;
            }
            super.doclass_3965_3(v21.BlockHitResult, var0_1);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private Player getclass_1657() {
        block15: {
            block16: {
                var1_1 = EntityUtil.longValue ^ 17280852519724L;
                var3_2 = AutoTotem.getIntArray_18();
                var4_3 = this;
                if (((Boolean)var4_3.booleanSetting_7.getValue()).booleanValue()) {
                    v0 = null;
                } else {
                    var10_4 = Globals.Minecraft;
                    v0 = var10_4.player;
                }
                var7_5 /* !! */  = v0;
                var5_6 = ((Float)var4_3.numberSetting_4.getValue()).floatValue();
                v1 /* !! */  = (Boolean)var4_3.booleanSetting_3.getValue();
                if (var3_2 != null) break block15;
                if (!v1 /* !! */ .booleanValue()) break block16;
                this = LogoutSpots.logoutSpots.getMap().values().iterator();
                block0: while (true) {
                    v2 = this;
                    while (v2.hasNext()) {
                        block18: {
                            block17: {
                                var13_9 = var8_7 = (Vec3PlayerData)this.next();
                                var16_10 = var13_9.getclass_1657();
                                v3 = RusherHackAPI.getRelationManager().isFriend(var16_10.method_5477().getString());
                                if (var3_2 != null) ** GOTO lbl54
                                if (var3_2 != null) break block17;
                                if (!v3) break block18;
                                v4 = (Boolean)var4_3.booleanSetting_5.getValue();
                            }
                            if (v4) {
                                v2 = this;
                                continue;
                            }
                        }
                        var19_11 = var8_7;
                        var22_12 = var19_11.getclass_1657();
                        var9_8 = BlockHitResultUtil.calcFloat_24((Entity)var22_12);
                        v5 = var9_8;
                        if (var3_2 == null) {
                            if (!(v5 <= var5_6)) continue block0;
                            v5 = var9_8;
                        }
                        var5_6 = v5;
                        var25_13 = var8_7;
                        var7_5 /* !! */  = var25_13.getclass_1657();
                        if (var3_2 != null) break block0;
                        continue block0;
                    }
                    break;
                }
            }
            v1 /* !! */  = var4_3.numberSetting_4.getValue();
        }
        var5_6 = ((Float)v1 /* !! */ ).floatValue();
        var32_14 = Globals.Minecraft;
        var35_15 = var32_14.level;
        this = var35_15.method_18456().iterator();
        block2: while (true) {
            v6 = this;
            while (true) {
                v3 = v6.hasNext();
lbl54:
                // 2 sources

                if (!v3) break block2;
                v7 = (Player)this.next();
                if (var3_2 != null) return v7;
                v8 = v7 instanceof LocalPlayer;
                if (var3_2 == null) {
                    if (v8) {
                        v6 = this;
                        continue;
                    }
                    var28_16 = var8_7;
                    v8 = RusherHackAPI.getRelationManager().isFriend(((Player)var28_16).method_5477().getString());
                }
                if (var3_2 == null) {
                    if (!v8) break;
                    v8 = (Boolean)var4_3.booleanSetting_5.getValue();
                }
                if (!v8) break;
                v6 = this;
            }
            var31_17 = var8_7;
            var9_8 = BlockHitResultUtil.calcFloat_24((Entity)var31_17);
            v9 = var9_8;
            if (var3_2 == null) {
                if (!(v9 <= var5_6)) continue;
                v9 = var9_8;
            }
            var5_6 = v9;
            var7_5 /* !! */  = var8_7;
            if (var3_2 != null) break;
        }
        v7 = var7_5 /* !! */ ;
        return v7;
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
                                    l = longValue ^ 0x3D48D26CEA17L;
                                    nArray = AutoTotem.getIntArray_18();
                                    EntityUtil entityUtil = object4;
                                    object4 = object;
                                    object3 = object = entityUtil;
                                    if (nArray != null) break block2;
                                    if (((EntityUtil)object3).enumSetting.getValue() != AutoTrapMode2.SEQUENTIAL) break block3;
                                    object3 = object;
                                }
                                if (((EntityUtil)object3).BlockHitResult == null) break block3;
                                boolean bl = 3 >> 1;
                                boolean bl2 = bl;
                                Item class_17922 = net.minecraft.world.item.Items.OBSIDIAN;
                                n4 = n = InventoryUtils.findItem(class_17922, bl2, bl);
                                if (nArray != null) break block4;
                                long cfr_ignored_0 = 0x197B1B23418BAF35L ^ l;
                                if (n4 < 36) break block5;
                                object2 = object;
                                if (nArray != null) break block6;
                                n4 = ((Boolean)((EntityUtil)object2).booleanSetting_2.getValue()).booleanValue() ? 1 : 0;
                            }
                            if (n4 != 0) break block7;
                            n3 = n;
                            long cfr_ignored_1 = 0x197B1B23418BAF35L ^ l;
                            n2 = InventoryUtils.getSelectedHotbarSlot() + 36;
                            if (nArray != null) break block8;
                            if (n3 == n2) break block7;
                            n3 = n;
                            long cfr_ignored_2 = 0x35576811ECD6D7FCL ^ l;
                            n2 = 45;
                        }
                        if (n3 == n2) break block7;
                    }
                    return;
                }
                object2 = object;
            }
            super.doclass_3965_3(((EntityUtil)object2).BlockHitResult, n);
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
                        EntityUtil.longValue = VectorUtil.calcUtil3_2(-4689942696834655626L, 1133940225702790939L, MethodHandles.lookup().lookupClass()).calcLong_10(270956373204740L);
                        EntityUtil.listOfObject = new Object[245];
                        EntityUtil.listOfString_2 = new String[245];
                        EntityUtil.doVoid_678();
                        EntityUtil.map = new HashMap<K, V>(13);
                        var11 = EntityUtil.longValue ^ 64781398364565L;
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
                        var17_5 = "\u00e6\u0086\u0010\u008fSE\u00c4'#\u00acm\u00a4u\u00ca\u00e3\u0099-\u00faC\u0089Y\u00f5\u0082@'\u00a8\u00dc;\u0005\b\u00e9\u00d8\u00951\u00fe\u00fd\u00daw\u0082[s\u00fe0\u00b1\u0095\u00f5\u00a2\u00d3\u0012\u00bd\u00c3\u00d1\u00d8f\u009c\u00a3\u001e\u00fai\u00b1\u00d4\u0087\u000f\u00ccT\u00fd\u00e3B\u0093\u00a8Q\u000e\u00109\u0002\u00e3\u008aL\u009c\u00a4`\u00d6\u00ee\u0081\u00a3\u0094\u00a7J\u00bc G3\u00d7\u0099Xc\u00f4\u00a4\u009f\u00de\u0006\u0011uv\u008d\u00c8\u00c5>'\u00b3$\r\u00af\rI\u00c3\u00ec/\u0001QK\u0001 B\u0095\u0004\u0089\u00d2]\u00bb\u00eb\u00ea\u009a\u00b2\u00d1F\u0087U\bE`\u008bgf\u00d3\u00b1AU\u00ae\u00a1\u00e9F\u00c0E\u00f28\u00bfx\u0005\u001f,\u00d5\u0092\u007f\u00ad Kc\\\u00dc\u00b8\u0005\u00b7\u00dcW\u00e2.\u00f5\nS\u00ea\u00c7\u009b\"L\u001c\u0012\u00a0e\u00a1\u00a8a\u00e6.\n\u000bk/\u00f5\u0011\u009e\u00f7\u00c9\u00d3\u00c4\u001b\u00a2P\u00ed\u0005aA\u0010\u00b4(\u00b2\u008c\u0087n\u00bd\u00e6c\u00f7\u00ab\u0001iv'O )\u0084f\u007f\u00e9\u00ba\u00c3\n\u00c65\u00f4\u00c9\r\u008eH[l\u00d9\u00138I\u00dd\u00bd\u00b6n'G\u001d\u0096\u00b9\u00c0\f \u00dc\u001f\u00b7$\u00fbov\u00e0\u0015\u0005\u0011\u00b4 X0\u00aa#\u0016=\u0091\u0003\u00a1@\u00d1\t^\u00e3\u00faJ\u00a6\u00ac\u0088\u0010X\u00b2\u0007\u00ab\u0001x\u000esn\u008d\u00a7\u00fbs4\u001d\u00a0\u0018\u00e71=\u00da9\r\u00bb\u00ac\u0095\u00199bA\u00a50[h8$\u0001\u00e874\u008f \u00ec\u0015N\u00d3\u0012\u001c\u00f8\t\u0099Q\u00ae*\u0086\u008eYY\u00ed\u00ea\u0014\u00a2\u0015\u0019p\u00e0\u00d2WO\u00a6\u00e8\u0001\u0005\u00c7\u0010X\u00f5A\u00e8\u0012=l\u00eb\u009f2%\u00e8\u0016wl\u00990\"q\u0085\u001b;]\u00eb\u00cby\t\u00ca\u00ec{\u001c\u0013\u00b4\u0091\u00ec\u0085\u00ffF\u00d4\u00b7\u00aa\u00a2\u008bmaY\u0019OY\u00ea\\\u00e9\u00e3\u00ee\u0083\u0088\u00fb\u00db\u00a6q\u00ac\u00e3)?\u00b1P\u008e\u00b6\u00ba7\u00d1\\j\u00c9\u0089\u00b6\t6\u0005\u00ec\u00b2\u00dc\u00f7\u001ec!f_).D'[\u00f7\b\u0005{\u00c2\u00e9$\u001d\rbo#\u0091'\u00bct\u0083\u0010\u00c8\u00e4=\u00deIKN+k\u00f5\u00a4\u00f0\u001b\u00e9\r\u009e$\u00fd'\u00ef\u00b3\u0081\u00ae/\u00a8\u009dw\u00c2\u00d4\u001c'\u00bc\u00eb\u0007-@II\u0005\u00c3]\u00e6\u0099\u0006\u00f4\u00ba\n\u00f1kh\u001f;\u0005C\u00bc=\u00f8\u00a5\u0082\u00edhMa`\n\u00d5ZY6\u00b6\u00e4\u00fes\u00e4\u00fc1x\u00c9r\u00cf\u00045\u00c6>\u001e\u00d0}\u001e\u00b3;Z\u008a\u008d\u00cb\u00f4\u00a8(\u0088a\u00be\u0010\u0004$J&g/\u00be\u00fb\u00a9\u00ba\b\u00f1%\u00b3$\u00c7 \u00f7\u0019:\u0017\u00db\u009blS;X}\u00c4\u00ea\u00ed\u00e3\u00dc\u00e8\u00a7\u009e\u00f7J\u00d3/\u0084\u00be\u008b\u00045/\u00f3Bo\u0018g\u0001\u0096\u009b*U\u00cc\u0005\u00ea\u0002\u00b2(\u0091}\u00f1\u0094\u001c(\u0080\u00da\u007fL\u0085d\u0018]s\u00cd\u00c5\u00eb\u00ac\u001d*\u00b73\u00f6d\u00ec\u00b1\u0091\u00c8\u00d8/\u0010?6<\u00d5k bE>\u00a2\u007f\u00a8\f\u00faA\u00b7d\u00b1\nz\u009a\r\u00cf}\u00caO\u00f7\u00ce\u00f6\u00a5B\u001f\u00af\u00e9\u001b\u00a3\u00c8\u00c8 \u00ed\u0091n\u00ab{\u00ddR\u00d3\u00c2%7~\u0000M\u00b3\u00eb\u000ey\u00d9\u001en<\u00f1\u00ca\u00b7\u0007\u00a4V\u00b0\u00dd\u00d5\u00ea\u0010v\u00ffA\u00c8\u00df\u007f}\u00bd\n\u008c-\u00b8\u009b\u00a2\u00bf\u00df\u0010\u0088j\u00da\u0018\u00a3\u00f2Z0\u009d\u00de\u00d1\u00b7\u00b5xb,\u0010\u001f\u00e6\u00f3\u0088y\u0010\u00e0kD\b\u00feQ\u0082\u0097\u00ec\u00d4P5\u001f\u00b0:\u009by\u007f\u00a6&S\u00a7\u00d1\u00f0\u0082\u001a\u00f2\u00c5\u001cy\u00bf\u00c5\u00a5\u00a6\u00e2\u0019\u00d7\u00cf\u00d1]U\u00db\u00eb\f\u00969upX\u0087\u00b2&\u00da\u00ef\u0081\u0088\u00f4w\u00f0\u0002\u0085\u00ecR\u00f5mp\u00be\u0019\t]zL3\u00af\u0006T\u00a3+\u0087+\u00f1\u00a8d\u000b\u00e1\u00a6\u00aeZ}{\u001e\u0010\u008a\u00c1yQ\u00b1\u00e0F\u00a6\u0095q,\u00ee\u00af\u0084\u001f)\u0010\u00cb\u00b4\u00f4\u0096\u008c\u00b7\u0004\u00a1\u00f9\u00fe\u00af\u009am\u00f6-\u00f3";
                        var19_6 = "\u00e6\u0086\u0010\u008fSE\u00c4'#\u00acm\u00a4u\u00ca\u00e3\u0099-\u00faC\u0089Y\u00f5\u0082@'\u00a8\u00dc;\u0005\b\u00e9\u00d8\u00951\u00fe\u00fd\u00daw\u0082[s\u00fe0\u00b1\u0095\u00f5\u00a2\u00d3\u0012\u00bd\u00c3\u00d1\u00d8f\u009c\u00a3\u001e\u00fai\u00b1\u00d4\u0087\u000f\u00ccT\u00fd\u00e3B\u0093\u00a8Q\u000e\u00109\u0002\u00e3\u008aL\u009c\u00a4`\u00d6\u00ee\u0081\u00a3\u0094\u00a7J\u00bc G3\u00d7\u0099Xc\u00f4\u00a4\u009f\u00de\u0006\u0011uv\u008d\u00c8\u00c5>'\u00b3$\r\u00af\rI\u00c3\u00ec/\u0001QK\u0001 B\u0095\u0004\u0089\u00d2]\u00bb\u00eb\u00ea\u009a\u00b2\u00d1F\u0087U\bE`\u008bgf\u00d3\u00b1AU\u00ae\u00a1\u00e9F\u00c0E\u00f28\u00bfx\u0005\u001f,\u00d5\u0092\u007f\u00ad Kc\\\u00dc\u00b8\u0005\u00b7\u00dcW\u00e2.\u00f5\nS\u00ea\u00c7\u009b\"L\u001c\u0012\u00a0e\u00a1\u00a8a\u00e6.\n\u000bk/\u00f5\u0011\u009e\u00f7\u00c9\u00d3\u00c4\u001b\u00a2P\u00ed\u0005aA\u0010\u00b4(\u00b2\u008c\u0087n\u00bd\u00e6c\u00f7\u00ab\u0001iv'O )\u0084f\u007f\u00e9\u00ba\u00c3\n\u00c65\u00f4\u00c9\r\u008eH[l\u00d9\u00138I\u00dd\u00bd\u00b6n'G\u001d\u0096\u00b9\u00c0\f \u00dc\u001f\u00b7$\u00fbov\u00e0\u0015\u0005\u0011\u00b4 X0\u00aa#\u0016=\u0091\u0003\u00a1@\u00d1\t^\u00e3\u00faJ\u00a6\u00ac\u0088\u0010X\u00b2\u0007\u00ab\u0001x\u000esn\u008d\u00a7\u00fbs4\u001d\u00a0\u0018\u00e71=\u00da9\r\u00bb\u00ac\u0095\u00199bA\u00a50[h8$\u0001\u00e874\u008f \u00ec\u0015N\u00d3\u0012\u001c\u00f8\t\u0099Q\u00ae*\u0086\u008eYY\u00ed\u00ea\u0014\u00a2\u0015\u0019p\u00e0\u00d2WO\u00a6\u00e8\u0001\u0005\u00c7\u0010X\u00f5A\u00e8\u0012=l\u00eb\u009f2%\u00e8\u0016wl\u00990\"q\u0085\u001b;]\u00eb\u00cby\t\u00ca\u00ec{\u001c\u0013\u00b4\u0091\u00ec\u0085\u00ffF\u00d4\u00b7\u00aa\u00a2\u008bmaY\u0019OY\u00ea\\\u00e9\u00e3\u00ee\u0083\u0088\u00fb\u00db\u00a6q\u00ac\u00e3)?\u00b1P\u008e\u00b6\u00ba7\u00d1\\j\u00c9\u0089\u00b6\t6\u0005\u00ec\u00b2\u00dc\u00f7\u001ec!f_).D'[\u00f7\b\u0005{\u00c2\u00e9$\u001d\rbo#\u0091'\u00bct\u0083\u0010\u00c8\u00e4=\u00deIKN+k\u00f5\u00a4\u00f0\u001b\u00e9\r\u009e$\u00fd'\u00ef\u00b3\u0081\u00ae/\u00a8\u009dw\u00c2\u00d4\u001c'\u00bc\u00eb\u0007-@II\u0005\u00c3]\u00e6\u0099\u0006\u00f4\u00ba\n\u00f1kh\u001f;\u0005C\u00bc=\u00f8\u00a5\u0082\u00edhMa`\n\u00d5ZY6\u00b6\u00e4\u00fes\u00e4\u00fc1x\u00c9r\u00cf\u00045\u00c6>\u001e\u00d0}\u001e\u00b3;Z\u008a\u008d\u00cb\u00f4\u00a8(\u0088a\u00be\u0010\u0004$J&g/\u00be\u00fb\u00a9\u00ba\b\u00f1%\u00b3$\u00c7 \u00f7\u0019:\u0017\u00db\u009blS;X}\u00c4\u00ea\u00ed\u00e3\u00dc\u00e8\u00a7\u009e\u00f7J\u00d3/\u0084\u00be\u008b\u00045/\u00f3Bo\u0018g\u0001\u0096\u009b*U\u00cc\u0005\u00ea\u0002\u00b2(\u0091}\u00f1\u0094\u001c(\u0080\u00da\u007fL\u0085d\u0018]s\u00cd\u00c5\u00eb\u00ac\u001d*\u00b73\u00f6d\u00ec\u00b1\u0091\u00c8\u00d8/\u0010?6<\u00d5k bE>\u00a2\u007f\u00a8\f\u00faA\u00b7d\u00b1\nz\u009a\r\u00cf}\u00caO\u00f7\u00ce\u00f6\u00a5B\u001f\u00af\u00e9\u001b\u00a3\u00c8\u00c8 \u00ed\u0091n\u00ab{\u00ddR\u00d3\u00c2%7~\u0000M\u00b3\u00eb\u000ey\u00d9\u001en<\u00f1\u00ca\u00b7\u0007\u00a4V\u00b0\u00dd\u00d5\u00ea\u0010v\u00ffA\u00c8\u00df\u007f}\u00bd\n\u008c-\u00b8\u009b\u00a2\u00bf\u00df\u0010\u0088j\u00da\u0018\u00a3\u00f2Z0\u009d\u00de\u00d1\u00b7\u00b5xb,\u0010\u001f\u00e6\u00f3\u0088y\u0010\u00e0kD\b\u00feQ\u0082\u0097\u00ec\u00d4P5\u001f\u00b0:\u009by\u007f\u00a6&S\u00a7\u00d1\u00f0\u0082\u001a\u00f2\u00c5\u001cy\u00bf\u00c5\u00a5\u00a6\u00e2\u0019\u00d7\u00cf\u00d1]U\u00db\u00eb\f\u00969upX\u0087\u00b2&\u00da\u00ef\u0081\u0088\u00f4w\u00f0\u0002\u0085\u00ecR\u00f5mp\u00be\u0019\t]zL3\u00af\u0006T\u00a3+\u0087+\u00f1\u00a8d\u000b\u00e1\u00a6\u00aeZ}{\u001e\u0010\u008a\u00c1yQ\u00b1\u00e0F\u00a6\u0095q,\u00ee\u00af\u0084\u001f)\u0010\u00cb\u00b4\u00f4\u0096\u008c\u00b7\u0004\u00a1\u00f9\u00fe\u00af\u009am\u00f6-\u00f3".length();
                        var16_7 = 72;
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
                            var20_3[var18_4++] = EntityUtil.calcString_606(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0001\u0014qYK\u0014\u009cN\u00dcUN\u0097\u00c3\u00c5\u00f1>\u00ab\u00ab\u00f7\u00dc\u00f4gt\u009e\u0090\u0006&\u00ff)J\u00fe\u00e5<\u0085\u00b0Q\u00d3o\u00edX6\u00b0a\u00eb\u00df\u00c0\u0014N \u00c8\u00f8\u008fk\u009f\u00b0\u009a\u00aa\u001a\u00ff^XRI\u0084\u00c5\u0012<ln\u0007\u00fe\u0089\u00e8r#\u00b4^s\u00bd\u00ed\u001a";
                            var19_6 = "\u0001\u0014qYK\u0014\u009cN\u00dcUN\u0097\u00c3\u00c5\u00f1>\u00ab\u00ab\u00f7\u00dc\u00f4gt\u009e\u0090\u0006&\u00ff)J\u00fe\u00e5<\u0085\u00b0Q\u00d3o\u00edX6\u00b0a\u00eb\u00df\u00c0\u0014N \u00c8\u00f8\u008fk\u009f\u00b0\u009a\u00aa\u001a\u00ff^XRI\u0084\u00c5\u0012<ln\u0007\u00fe\u0089\u00e8r#\u00b4^s\u00bd\u00ed\u001a".length();
                            var16_7 = 48;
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
                            var20_3[var18_4++] = EntityUtil.calcString_606(var21_9).intern();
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
                EntityUtil.listOfString = var20_3;
                EntityUtil.listOfString_1 = new String[29];
                EntityUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[19];
                var3_13 = 0;
                var4_14 = "Sd\u00fc\u009bbpLoQ?\u0095!\u0085\u008bj_\bkl\u0011\u00fc\u009aX\u0085\u00e3\u009d\u00eeX\"\u00a2\u00fd\u00100\u001e\u00bfH\u00eb\u00c1\u0099Z~Nx\u00afM\u008e\u00ef\b\u00827\u00ee,\u001d\u00cd\u0082\u00da\r\u00bb\u00c9\u00f2\u000b\u00c4\u00e2\u0011\u00dbJ\u008b\u00abx\u00f6ghY\u00c7\u008c\u00e4\u0000r8\u0017\u00a1\u00e3\u00b5\u0010\u00dc\u000f\u00c5\u0098\"\u0094ib\u00fa\u00a51J\u0016\u00d3\u00cb\u00864\u00be\u00e7\u00d0\u0090\u0081 \u00d5\u00d7x\u001e><+\u00cd\u00f26s\u00f7\u0016\u00cc]\u00b6\u00e6:nO\u00e6\u00d0m\u0099\u00dd\u0094\u00db~c";
                var5_15 = "Sd\u00fc\u009bbpLoQ?\u0095!\u0085\u008bj_\bkl\u0011\u00fc\u009aX\u0085\u00e3\u009d\u00eeX\"\u00a2\u00fd\u00100\u001e\u00bfH\u00eb\u00c1\u0099Z~Nx\u00afM\u008e\u00ef\b\u00827\u00ee,\u001d\u00cd\u0082\u00da\r\u00bb\u00c9\u00f2\u000b\u00c4\u00e2\u0011\u00dbJ\u008b\u00abx\u00f6ghY\u00c7\u008c\u00e4\u0000r8\u0017\u00a1\u00e3\u00b5\u0010\u00dc\u000f\u00c5\u0098\"\u0094ib\u00fa\u00a51J\u0016\u00d3\u00cb\u00864\u00be\u00e7\u00d0\u0090\u0081 \u00d5\u00d7x\u001e><+\u00cd\u00f26s\u00f7\u0016\u00cc]\u00b6\u00e6:nO\u00e6\u00d0m\u0099\u00dd\u0094\u00db~c".length();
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
                    var4_14 = "\u0089\u00bf#\u00cd\"\u00de\u00df\u001e\u00e7\u00bb\u00824\u0086\u0007N4";
                    var5_15 = "\u0089\u00bf#\u00cd\"\u00de\u00df\u001e\u00e7\u00bb\u00824\u0086\u0007N4".length();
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
        EntityUtil.listOfLong = var6_12;
        EntityUtil.listOfInteger = new Integer[19];
        EntityUtil.listOfString[1] = "XF \u009c\u009c\u0099+\u00d1";
        EntityUtil.listOfString[19] = "\u00d8X\u00e4\u00e3Y\u00bd\u00bc\u0098\u009bz\u00b1\u0095\u00ab\u00a5Z\u00ef";
        EntityUtil.listOfString[23] = "d\u00d2\\\u00e2pD\u0085\u00e1";
        EntityUtil.listOfString_2[3] = "java/lang/Void";
        EntityUtil.listOfString_2[6] = "java/lang/Boolean";
        EntityUtil.listOfString_2[13] = "java/lang/Integer";
        EntityUtil.listOfString_2[19] = "java/lang/Double";
        EntityUtil.listOfString_2[68] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_314(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_606(byte[] byArray) {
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

    private static String calcString_607(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x34A6;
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
            EntityUtil.listOfString_1[n2] = EntityUtil.calcString_606(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_810(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityUtil.calcString_607(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_912(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_810(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1403;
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
            EntityUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_811(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = EntityUtil.calcInt_810(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_913(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_812(long l, long l2) {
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
            case 0 -> 2;
            case 1 -> 30;
            case 2 -> 58;
            case 3 -> 3;
            case 4 -> 51;
            case 5 -> 25;
            case 6 -> 50;
            case 7 -> 12;
            case 8 -> 55;
            case 9 -> 4;
            case 10 -> 14;
            case 11 -> 23;
            case 12 -> 8;
            case 13 -> 24;
            case 14 -> 22;
            case 15 -> 5;
            case 16 -> 34;
            case 17 -> 10;
            case 18 -> 61;
            case 19 -> 16;
            case 20 -> 45;
            case 21 -> 42;
            case 22 -> 63;
            case 23 -> 56;
            case 24 -> 53;
            case 25 -> 13;
            case 26 -> 60;
            case 27 -> 31;
            case 28 -> 1;
            case 29 -> 0;
            case 30 -> 15;
            case 31 -> 43;
            case 32 -> 21;
            case 33 -> 33;
            case 34 -> 49;
            case 35 -> 9;
            case 36 -> 48;
            case 37 -> 59;
            case 38 -> 62;
            case 39 -> 28;
            case 40 -> 32;
            case 41 -> 35;
            case 42 -> 26;
            case 43 -> 40;
            case 44 -> 37;
            case 45 -> 52;
            case 46 -> 39;
            case 47 -> 36;
            case 48 -> 44;
            case 49 -> 17;
            case 50 -> 18;
            case 51 -> 29;
            case 52 -> 57;
            case 53 -> 41;
            case 54 -> 7;
            case 55 -> 46;
            case 56 -> 6;
            case 57 -> 11;
            case 58 -> 20;
            case 59 -> 38;
            case 60 -> 27;
            case 61 -> 47;
            case 62 -> 54;
            default -> 19;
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
        EntityUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_678() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001b\u0016O\u0007j-\u0007\fM[p9\u0017\u000f\u0006Jt1\u0011\n\\\u0007q5\u0004\b\u0006\u0246";
        objectArray[1] = "hQnl3BvYt#NXpD}iNRv";
        objectArray[2] = "\r-\n3w:\u00117\bom.\u00014C~i&\u00071\u00193d?\u000bq\u001fxk+\u0007-CTW*\f;\bo`=Q\u001b";
        objectArray[3] = Void.TYPE;
        EntityUtil.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "cng/NOcnpsB@y%pmBU~T!2\u0010\u001e";
        objectArray[5] = "o#_Z\u0002+d,N\u0015c%o'JO";
        objectArray[6] = Boolean.TYPE;
        EntityUtil.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = ",\\\u0004%\bt,\\\u0013y\u0004{6\u0017\u0013g\u0004n1fD>]*";
        objectArray[8] = "\fjc\b\u000b.\u0010paT\u0011:\u0000s*E\u00152\u0006vp\b\u0018+\n6aP\u001c5\u0017k*T\u001c5\u0007}v\b<-\u0006vpt\u001c5\u0007}v\u0015=";
        objectArray[9] = "F+\u0019\u000f\u0013nZ1\u001bS\tzJ2PB\u000eiLw\rD\u0015o@7\u0019\u000f2~]-\u0017O\u0006";
        objectArray[10] = "\u0007P\"{\f\u0005\u0007P5'\u0000\n\u001d\u001b59\u0000\u001f\u001ajg`P";
        objectArray[11] = "tg-\u0002Jbh}/^Pvx~dOT~~{>\u0002Ygr;9ILcr{-\u0002{xwz8\u007f]co|$K";
        objectArray[12] = "\u001c\u0003m\u0011Q)\u0002\u000bw^6(\u0013\u0010z\u0004\u0010.";
        objectArray[13] = Integer.TYPE;
        EntityUtil.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = "JY1>diVC3b~}F@xsyn@\u0005%ubhLE1>TsJG3qxO@_\"yx{";
        objectArray[15] = "Jwo&#KAx~iOHOz|&c";
        objectArray[16] = "#;JZpL?!H\u0006jX/\"\u0003\u0017nP)'YZkT<%\u0003\u01d9";
        objectArray[17] = "ek";
        objectArray[18] = "\u0000GAwd\u0016\u0000GV+h\u0019\u001a\fV5h\f\u001d}\u0007o<";
        objectArray[19] = Double.TYPE;
        EntityUtil.listOfString_2[19] = "java/lang/Double";
        objectArray[20] = "m\u001e*0Ypm\u001e=lU\u007fwU=rUjp$h-\f";
        objectArray[21] = "N\u001aU[\u0011;N\u001aB\u0007\u001d4TQB\u0019\u001d!S \u0010GEe";
        objectArray[22] = "[B,d\u0004\u0013[B;8\b\u001cA\t;&\b\tFxjyQ";
        objectArray[23] = "-pxF\u0018`3xb\tz|4e";
        objectArray[24] = "\u0012jJ[\u001d\r\u0012j]\u0007\u0011\u0002\b!]\u0019\u0011\u0017\u000fP\f@I";
        objectArray[25] = "\u0010?4Df~\u0010?#\u0018jq\nt#\u0006jd\r\u0005s[;";
        objectArray[26] = "\u0016Fk\u0001S\u0011\u0016F|]_\u001e\f\r|C_\u000b\u000b|-\u001b\t";
        objectArray[27] = "\u0007\u0004n\u0004\u0018\\\u0007\u0004yX\u0014S\u001dOyF\u0014F\u001a>+\u001c@\u0002";
        objectArray[28] = "jGqFg\u0015v]s\u001a}\u0001f^8\u000by\t`[bFt\u0010l\u001bQ\u0004z\u0002dYe";
        objectArray[29] = "JsO\t?EJsXU3JP8XK3_WI\b\u001ed\u0019";
        objectArray[30] = "\u0012p7U\u001bj\u0012p \t\u0017e\b; \u0017\u0017p\u000fJqHO'\u001fy\"\b\u0005\\N!s";
        objectArray[31] = "91S18 91Dm4/#zDs4:$\u000b\u0010+c";
        objectArray[32] = "\"~uA\u0000,>dw\u001d\u001a8.g<\f\u001e0(bfA\u0013)$\"g\u001b\u001b5>\"[\u0001\u0004<#x}\u001d\u000b\f9e~\u001c";
        objectArray[33] = "]%\u0013<`\b]%\u0004`l\u0007Gn\u0004~l\u0012@\u001fQ!;";
        objectArray[34] = "$D\u000eM6@$D\u0019\u0011:O>\u000f\u0019\u000f:Z9~HWh";
        objectArray[35] = "]l\b\fR\u0015Vc\u0019C5\u0017Ch\u0019\b\u000e";
        objectArray[36] = "`sx\u0015hv|izIrblj1Xvjjok\u0015{sf/MNikjsWZyhNQV";
        objectArray[37] = ",\u0014R\u001et\u00100\u000ePBn\u0004 \r\u001bSj\f&\bA\u001eg\u0015*HFIu\u0011&\u000b\u001byT\n7\u0007AYi\u000b\u000e\u0007[Qa\u00001";
        objectArray[38] = "\u0005\u0006R!\n\u0002\u0019\u001cP}\u0010\u0016\t\u001f\u001bl\u0014\u001e\u000f\u001aA!\u0011\u001a\u001a\u0018\u001b\u043c";
        objectArray[39] = "sHV5a oRTi{4\u007fQ\u001fx|'y\u0014Doz9o\u0014er~0n";
        objectArray[40] = "\u0007\u007fy\u001ehd\u0007\u007fnBdk\u001d4n\\d~\u001aE;\u00031";
        objectArray[41] = "\u0010f?=`!\u0010f(al.\n-(\u007fl;\r\\y&4~";
        objectArray[42] = "!a)\u0018hW={+DrC-x`UuP+==SnV'})\u0018TW#q+DIG:g'X}";
        objectArray[43] = "\u001cA vlE\u001cA7*`J\u0006\n74`_\u0001{ej7\u0014";
        objectArray[44] = "7`44Yh+z6hC|;y}yGt=|'4Jm1<2yHx+a<hX3;~:\u007fEiv[\u001esSt6_&v_t\b~2cNo\u001fs>\u007ffr<w";
        objectArray[45] = "dC$\u001c\u0005ddC3@\tk~\b3^\t~yyb\u0001]=";
        objectArray[46] = "l6TF` p,V\u001az4`/\u001d\u000b}'fj@\rf!j*TFW;v)`\rf!j*T";
        objectArray[47] = "m:!\u0017!rq #K;fa#hZ?ng&2\u0017\u0099";
        objectArray[48] = ",50g\u0017\u00130/2;\r\u0007 ,y*\t\u000f&)#g\u0004\u0016*i\"=\f\n0i\u0005&\u0011\u00077.8'0\u0012*+$";
        objectArray[49] = "<[";
        objectArray[50] = ":\\\u0019KTp$T\u0003\u0004)`$";
        objectArray[51] = "b<u.\u0015\u0004T\u0019u.\u0002XX\u0016oe\u0002FX\u0003h\u0014S\u0019\f@ ";
        objectArray[52] = "J=\\%LsJ=Ky@|PvKg@iW\u0007\u001a8\u0019(";
        objectArray[53] = "@X\u001c2AT@X\u000bnM[Z\u0013\u000bpMN]bZ/\u0019\r\n^\u0004}_Nq\u000f[)\u001d";
        objectArray[54] = "iS=V\u001c\u0001b\\,\u0019\u007f\fwZ";
        objectArray[55] = "F\f{6&\u0015X\u0004ayK\u000fA\u001dl%i\u0014C\u001f";
        objectArray[56] = "\u0018p,sXF\u0006x6<\u0010F\u001cr.{\u0019]\\E5V\u0019F\u0010}?T\u0003]\u0011e3}\u0018";
        objectArray[57] = "c\u00123L&n}\u001a)\u0003nng\u00101Dgu'#7Hlrj\u00121H";
        objectArray[58] = "\\^ \u0019\u001b\f@D\"E\u0001\u0018PGiT\u0005\u0010VB3\u0019\u0000\u0014C@i\u04d0";
        objectArray[59] = "X\u001aP=tCD\u0000RanWT\u0003\u0019pj_R\u0006C=gF^FBgoZDF`|tZS=CzjE";
        objectArray[60] = "\n9]&\u001d\u0003\n9Jz\u0011\f\u0010rJd\u0011\u0019\u0017\u0003\u001b=F[";
        objectArray[61] = "H:=FaIC5,\t\u001cQP2%@";
        objectArray[62] = "~M\u000ev;\"bW\f*!6rTG;%>tQ\u001dv :aSG\u04f6";
        objectArray[63] = "y>H9_^g6Rv2D\u007f3[;\u0005B|1";
        objectArray[64] = " uMU]\t>}W\u001a>\u001d:";
        objectArray[65] = "\fk,V\u001b\u0016\u0010q.\n\u0001\u0002\u0000re\u001b\u0005\n\u0006w?V\b\u0013\n78\u0001\u001a\u0017\u0006te1;\u0006\u000fx?\u0011\u0006\r.x%\u0019\u000e\u0006\u0011";
        objectArray[66] = "3e\u000b\u001e-\u0002/\u007f\tB7\u0016?|BS3\u001e9y\u0018\u001e6\u001a,{B\u04a8";
        objectArray[67] = "\u001d!5Hsh\u0001;7\u0014i|\u00118|\u0005mt\u0017=&H\u0447";
        objectArray[68] = Float.TYPE;
        EntityUtil.listOfString_2[68] = "java/lang/Float";
        objectArray[69] = "+r\u0005\u0018\u0005n }\u0014Wmn.r\u0007";
        objectArray[70] = "\u0012\u001d\u0005\u001b\u0002\\\u000e\u0007\u0007G\u0018H\u001e\u0004LV\u001c@\u0018\u0001\u0016\u001b\u0019D\r\u0003L\u0286";
        objectArray[71] = "l|+s,Ypf)/6M`eb>2Ef`8s7Asbb\u026f";
        objectArray[72] = "vp\u000bl\u00161vp\u001c0\u001a>l;\u001c.\u001a+kJNuBj";
        objectArray[73] = ">3\u0019DW!>3\u000e\u0018[.$x\u000e\u0006[;#\t\\R\nz";
        objectArray[74] = "P7%\b$\u0004L-'T>\u0010\\.lE9\u0003Zk,I\"\u0018Y,!G\"\u0018P+lh9\u0005V#+E7\u0005V*,r/\u0001Z";
        objectArray[75] = "\u001a\u0018k\u0017Sx\u0006\u0002iKIl\u0016\u0001\"ZMd\u0010\u0004x\u0017@}\u001cDj\\@y\u0000\u0018i\u0017Lb\u0011\u001f`\\\u000f@\u001a\u000eyUD";
        objectArray[76] = "4\f;YF2(\u00169\u0005\\&8\u0015r\u0014X.>\u0010(YU72P:\u0012U3.\f9YY(?\u000b0\u0012\u001a\u00134\u0019;\u001bQ&9\u00129:[#.\u00129";
        objectArray[77] = "\u0015Y 54 \tC\"i.4\u0019@ix*<\u001fE35'%\u0013\u00052rh\u0010\u0016N*~(!8J4~";
        objectArray[78] = ".\u007f9n+\u001f2e;21\u000b\"fp#6\u0018$#<)7\u000eoO7.=' c?'<\u0018\u0003l-%";
        objectArray[79] = "0fU\f\u0019\u0018,|WP\u0003\f<\u007f\u001cA\u0007\u0004:zF\f\u0002\u0000/x\u001c\u023a";
        objectArray[80] = ">E,p\u0001d#PtR@i;V";
        objectArray[81] = "N\u0011d^8jg(xD:6}<hGq'z/n\u0002,!a)bB8jF8\u007fX6*rf";
        objectArray[82] = " W8a\u0003G<M:=\u0019S,Nq,\u001d[*K+a\u0010B&\u000b9*\u0010F:W:a\u001c]+P3*_\u007f A*#\u0014q.Q:(\u001e@6";
        objectArray[83] = "2\u0017Y]\u0017V,\u001fC\u0012_V6\u0015[UVMv4@SUF9\u0018|IIS4\u001fJN";
        objectArray[84] = "vpft\u000f[_Izn\r\u0007E]jmF\u0016BNl(\u001b\u0010YH`h\u000f[~Y}r\u0001\u001bJ\u0007";
        objectArray[85] = "(cA\rM\u001b4yCQW\u000f$z\b@P\u001c\"?SWV\u00024?eLS\u00015DRJS\u001d";
        objectArray[86] = "L#MP\u0004@\u00109\u0018.\u01e6)N5L\u0014\n\u0014\u0018?\u0017Aj\u0015J>\u001eD\bV\raM.";
        objectArray[87] = "\u0016\"].Q>O<\u0012%0:D276Z\bE\"\u0010*V<S^U.T,D1\u0010:Y<P^Vu\n9L2\\u@=(";
        objectArray[88] = "X\u0005ung?\u0005\u000bx1\f$V\u0016eg`\u0016\u0002U:07A_\u0000ki4~I\u000b8c\f";
        objectArray[89] = "Goz}\u0015`\u001c<sc\u0007Q\u0389\u0003!$\u001c:\u0014abcCi~";
        objectArray[90] = "+2u\u0010\u0007ocl#V\u000f\u000fY\u0011\u000fe/S\u0012o.\u0010Ynr'pF\u001ff";
        objectArray[91] = "\u000fh~FL\u0002\t,%NNz]5'L\u001f\u0000W4-x\u0011\u0007\\6/4OA\u000e(3W\u001f\u0011Zmz4O@\n xLI\u0004Q(z4";
        objectArray[92] = "m}\u0004 s^jdHs\u0018Z?gkp|H?AzS\u0018\u0004jqM)`X8eQ\u0019";
        objectArray[93] = "|ss\u0014xu# ?G\u00196teN\u0010e'pcU\u0013~1\u0019(6\u001da}atd\t}M#'4\u001d}!)'~\u0019\u0019";
        objectArray[94] = "'z\\q#:zcKjGa.`[p+Sy \u000b-w\u0004\u007f#]|-f<d\u0002/G";
        objectArray[95] = "3\u0015+/\u0013h4S/5+y=\u000bw<Bu\u0004\u0005w,F\u0013fSu:Aq%\u0014*i+";
        objectArray[96] = "\u0010\u0006/G\b2L\u001cz9\u01b1[@Eg\u0006W)PC&Z";
        objectArray[97] = "MN2M:)\u0016_+\u0016\u0002\u01c9'_cOakD\rc\u000e\u007fS";
        objectArray[98] = "\u0019!\u0019?\u001en@&Ulon\u001e6\fo89DfQ\u0003\u0003eN+\u0002m\u0011o\u0002$";
        objectArray[99] = "<;^<\u000bVz:B'i}\b\u0006{\u001a/z\u0004\u0016bW\u0010B=4D'VC!/";
        objectArray[100] = "\u001452O#tB?i\u001aC,B$k\u0012/\u001e\u0016`3E}I\u001e`a\rs1B2u\u0011CrBa1\u0015~$H:du";
        objectArray[101] = "w.\t\u001a=R+4\\d\u04f9;#6T\n\"Isl\b\\S\u0007q3Z\u000e1D6l\td";
        objectArray[102] = "?\u0011G1c\u00133\u001eB[d\u00189\u0017T[1\u0018,\u0010E6i\u00003\u0000(";
        objectArray[103] = "0f-K#el|x5\u03ee\fjre[&r7|h\u0004";
        objectArray[104] = "\u0013\u0013p\u001b+\u0011OF'\u0019')D\u001c&\u0012-~\u001aG{OA\u0010G\u001c!\u0007qYJLs\u000b";
        objectArray[105] = "f2{[_<:kn\u000489ip\u007fZT\u000b>0\"\u0004\u0005\\?a&\u0007Xaik}R8";
        objectArray[106] = "B\u001d\u001e\u001e\u001cK\u001bCRM\u001346)57)4B\u001d\u001e\u001e\u001cK\u001bCRM\u0013";
        objectArray[107] = "/\u000b\n\u00014r9\u0000\u0002\u001fM14\u0001\u0013\u001a\u0015$.\u0011\u001d\rM|m\u0000\bQ5 ?\u0014\u0014aqr3\u0001\u001a\u000325lRp";
        objectArray[108] = "<qg\u0017\"\u0000,r\u007fNI\r(gEJ.\u0001\u001frpF \u00199\u001b:@pX%&lJ+\rExn]'\t;%`Pxb";
        objectArray[109] = "j*\u001d\u0003n\u000760H}\u0570n)0_\u001dyQ?;W\u0003";
        objectArray[110] = "U'.)\u0016\u0019\u0003-u|vA\u00036wt\u001asWr--M$_r}kF\\\u0003 iwv";
        objectArray[111] = "2\u0001y(d\u0017%Z\u007f-\u0018\u00102F!#t\"f\n}y&u0^{\u007fiI.V:.\u0018";
        objectArray[112] = "\u0010cM_/NJt\n\u001fAG@y1\u000e=RLu/\u001b(CN\u0005IY>\u0014F8\u0011\u001d J-";
        objectArray[113] = "\bK\rO'YTQX1\u03eb0MPZ\u000f YXTU\\";
        objectArray[114] = "daZf\u0010\u001bc'^|(\u001ed|\u001fuo\u000e\r$]~C\nog\u001a!\u0010`daZf\u0010\u001bc'^|(";
        objectArray[115] = "P`\u0017\u0016'\u000b\fzBh\u0147b\u0000#_Wx\u0010\u0010%\u001e\u000b";
        objectArray[116] = "Ru3h\u0014\u0012Zb1kx\u0005Pn2}\u00147\u0004*m*x\u000eQ.7`\u0001\tMx<\u001a\u0013\u0003]v*}\u001b\u0012YyR";
        objectArray[117] = "\u0015r/|=\u001c]!t-\u0003\u0138e!x4m\u0015\u001b|v92~\u0018.&\u007f~@\u001b\"v\u007f\u0003BZ$|.a\u0001\u001d{/D?A\u0003)}&|\u0006\\z\u0017";
        objectArray[118] = "wYy\u0018A\u0000tU)\u0018<PkX,Ok\u0003:\rx#AR;\u000e5\u001dB^k\u000e";
        objectArray[119] = "H%I\u0019is]!FJ\u0000{R.\\JewR9OC\u0000vQtVMnd[8Y'|z[{ONi~T(&";
        objectArray[120] = "\b[^wAK\u0003\u000e[q?K\bYQxh\u001cW\u0004\u0004*?D\u0006_VjQOSZP";
        objectArray[121] = ">:O4YZb \u001aJ\u015a3{!\u0018t^Zn%\u0017'";
        objectArray[122] = "\u0006\u001fG8>\u0006Q\u0010X;hgC\u0017Q-`\n?J\u0000xn\u0003S@\u00002jg";
        objectArray[123] = "]$H\u0001fW\u00065QZ^\u02ab7b\u0017Y5GU!P\u0006f-";
        objectArray[124] = "M*3\u0013jf\u00110fm\u0518\u000f\u000e0q\r}0\u0018;y\u0013";
        objectArray[125] = "J[@\u0017\\f\u0016A\u0015i\u02aa\u000f\u000f@\u0017W[f\u001aD\u0018\u0004";
        objectArray[126] = "E[Ewl\u000fP_J$\u0005\u001dTGt(~\u0007SZN(y\u00179\u0002N5oY[\u0003X-g\u00029GJ&;\u000fPRN)hf";
        objectArray[127] = "\u000f\u0017z\u001b\fFM\u0014x\u0005Y9\u001aw:^W\u0007_\u0007r\rKZGw:^W\u0007_\u0007r\rKZGw";
        objectArray[128] = "/E,\n~|s_ytq\u0015\u007f\u0006dK!go\u0000%\u0017";
        objectArray[129] = "4\u001b[\u00163\u00107NY\u001aI\n#\u0016I\u00162t8\u0016\bE6\t0HJ\u001dI";
        objectArray[130] = "*h^G-~z2\u0002\u0011\\a>vRM'\f|jTU1a$rKE\\0xmPC>s?2\u0003)";
        objectArray[131] = "[f$\u001e<'Wm BG0\u0006f2'|7\u0004j#J$/\u001bzN";
        objectArray[132] = "\\e<\u0016XrTr>\u00154e^~=\u0003XW\n:b[4kPb9\u001cScAf6d";
        objectArray[133] = "\u000ei\u0016\u0001mxXcMT\r XxO\\a\u0012\f<\u0017\u000b1E\u000ei\u0016\u0001mxXcMT\r";
        objectArray[134] = "m\u0014k5\\\u001fj\r'f7\u000f?\u000e\u0006lZ\u0011?)+j\\tnM<g]\u0016-\nc47K4Ccg\\L-\u000f0\f";
        objectArray[135] = "9\u000fI!mIe\u0015\u001c_\u044a iL\u0001`2RyJ@<";
        objectArray[136] = "\rhx~\u00156\fez?CDNj|c\u00048Y}Ho\u00038Ua|y\u007f}Qcln\u00108En|z\u007f~\n=yf\u0013t\nw}\u0002";
        objectArray[137] = "}S\u0011HVV!ID6\u02a8?&\u0016MP__zOX\u000f";
        objectArray[138] = "\u0014oS\"W\u0015Q\u007fQ'-\u0018\u0001y`9Q\u001e\u0010d]8h\u001e\nlU3Ww\u0015o\\dF\u0015\u0005lD=-";
        objectArray[139] = "rM\u0014(\u0001D.WAV\u057e-(Y\\8\u0004SuWQgo\u001cs\\Tf\u0017@!HHVU\u0013q\\H:_\u0013;X,";
        objectArray[140] = "|=#jS?p6'6(.%6\u000f>X2Lqv5C$.21j\u0010N";
        objectArray[141] = "GH#9F\rKG&SU\n^R2>n\t;\fw2EVFMvlR\u0003;\ts5D\rYJ4j\u0017g";
        objectArray[142] = "(\u007f)a \u0000g~z4L\u001d%loe0\u001b#\u0001%|&E\"p)w\"\u0019Y";
        objectArray[143] = "b\u0005\bRG\u0001$\u0004\u0014I%0]:,pc-\u001b\u0018\u0014AN\u0013k^\u0015]U";
        objectArray[144] = "lNt\u0007(W>\ng\u000eZG/^`\"=[U\frQ`KhZx\n5+i\by\u00030I*O&PZ\u0017jQt\u00028T-\u000e'hk\u0013?O/\u00107A+S\u001fRd\u0011?SsXd[;7";
        objectArray[145] = "h=\tV\u0007^1:E\u0005v^o*\u001c\u0006!\t5z@j\u001aU?7\u0012\u0004\b_s8";
        objectArray[146] = "D\u000f)wT;R\u0004!i-~S\u0015>k->\u0000T9sA4\u0000\u001e=\u0017";
        objectArray[147] = "\u0005L;q\u0001e\\N>-V\ty1\u0016\rz@xpipT4\u0002\u001c0rQhU";
        objectArray[148] = "\n:g:gMJ*#l|5\u0136[ b|\fV#`r8ZM";
        objectArray[149] = "o\u0013ei=)5\nl+>Y(\u0011ok/\u001e8x2|84;Hbxr hx2},&)\bhd%d*x";
        objectArray[150] = "\u0005|+\u0010$\u0003SvpED[SmrM(i\u0007)*\u001a}>\u0007),\u001auBQ.pD$>\u0005|+\u0010$\u0003SvpED";
        objectArray[151] = "q<v\u0004?\u0012(>sXh~\u0005PE~Z3\u0004\u0000$\u0005jCvl}\u0007o\u001f!";
        objectArray[152] = "\u0016\u001dXq\u0004hDYKxv~B\u000bRxv)\u0011\u001b\u000fuKqU\u0005Q\u001eL*\u0015\u000eWrF*_\n3";
        objectArray[153] = "C[*'k\u0000OT/Mk\u0006S&~,m\u0016RK&4r\u0006?\u001az+i\u0000]Y=t:j";
        objectArray[154] = "\u0006~Ur\u007f\u001eCnWw\u0005\u0013\u0013hfca\u0015\u0002u[h@\u0015\u0018}Sc\u007f|G%X?gD\u0002q\u00025b|";
        objectArray[155] = "Hq!\u0015\u001a5\u0018+}Ck\"Hn$\u001c\u0007\u0010\u001e+xKRG\u0019-\"\u0010\u0001%Zj}Ck";
        objectArray[156] = " v:@;A\u007f%v\u0013Z\u0016(`\u001cN>\u0014.`*O\u001a\u001e9v.Y\u0001\u001d\"`G\u0012b\u0013=,?N0\u0007!\u001c";
        objectArray[157] = "WhAy$4\nfL&O/Y{Qp#\u001d\r8\u000e'wJJn^z5.I;\\vO";
        objectArray[158] = "X\u0014\u001d \u001f\u001f\u0004M\b\u007fx\u001aWV\u0019!\u0014(\u0000\u0011B\u007fH\u007fVOH6\u0012\u0011DE\u00049x";
        objectArray[159] = "d\"\f^]m88Y \u00e5\u0004\"4Q\u0019P<7fMQ";
        objectArray[160] = "7O\"\bTE+\u0015y\t0\u0011*UI\u000eL\u0017;Ht\u000fK~!SbUA\u0010xT.\u00060\u000fvKy\u0010Q\u0013-Dxi";
        objectArray[161] = "%?D,N\u0006 0X>RvU\u001fe\u0013h;\u001cmR/H\u000elh]3Z\u0012";
        objectArray[162] = "{\u001d\f$\u0010h'\u0007YZ\u011c\u0001=\u000bQc\u001d9(YM+";
        objectArray[163] = "\"\u0006\f\u0003 gfM\u0004\u001a8\u001cu^\f\u0007+K\"\u0006Y^}\u001c\"\u0006\f\u0003 gfM\u0004\u001a8";
        objectArray[164] = "\u0016FlF0\u0011P\u001cxP=pSYtZz\bFYpZj\u0001/\u001a\u007fLpMN\u0012t\u0004y\u0017/\u0012%Vy@WNwBep\u0016AmM<\u0011\u001eJ%Dfp";
        objectArray[165] = "^ws\u000f;E\u0002m&q\u01b8,\u000e4;Nd^\u001e2z\u0012";
        objectArray[166] = "~'f}\u000e1(-=(ni(6? \u0002[|reyR\ftr5?^t( !#n";
        objectArray[167] = "D(i*a\u000e\u00182<T\u03a0g\u0014k!k>\u0015\u0004m`7";
        objectArray[168] = "\u0003\u0000CZ<S\u000b\u000b\u000bSf2q3zm\u0001\u000bX\u0012B\u0016`\u0003SZKL";
        objectArray[169] = "B\u001dw<bX\u001e\u0007\"B\u05551\u0007\u001b (e[\u000b\u0014%";
        objectArray[170] = "\u00013]5\"hSwN<Py^&6`n.R.ZjndVJ";
        objectArray[171] = "O\u007fB**V\u0019u\u0019\u007fJ\u0006\ro\u0012t1kOs\u0014l'\u0006\u0017k\u000b|JWKt\u0010z(\u0014\f+C\u0010";
        objectArray[172] = "YX/\u00038\u007f\u0005Bz}\u055e\u0016\t\u001bgBgd\u0019\u001d&\u001e";
        objectArray[173] = "nfNT\u007f,ye@G\u001ai`bAG]y\t7\u0004@b'qkVT~\u0017nfNT\u007f,ye@G\u001a";
        objectArray[174] = "CCi\b9Y\u001c\u0010%[X\u000fGOx*$\fC)-\u00069\u000bW\u0019d\u000biY[)(T>\nLKk\u0013aY&\u0015+\r3\u000bDVlR`a\u0017\u0011~\u0013h\u0019KCj\u000fX";
        objectArray[175] = "Vh#\u0006u@\u000fvl\r\u0014B\u0005hL\npP\u0005\u0014)\u0002{Q\u0005yq\u001adAh";
        objectArray[176] = "s\u0003=6BN{\u001299:Lu\u001c=5V~!Xll:E}Q-8TWw\u001d\"RVL)\u00107<DFe\u001f]>_\u0018h\n3,UTg`61ZM`\u0007> ^B\u0018";
        objectArray[177] = "G7\\`$m\u001b-\t\u001e\u02d1\u0004\u0017t\u0014!{v\u0007rU}";
        objectArray[178] = ")U\u0019m{`*\u0000\u001ba\u0001a:@\u0016gmSn\u0004O>?\u0004n\u0005\u001b`f\u007f*N\u0013y~\u0004";
        objectArray[179] = "\u000eV(\u001c\rWRL}b\u04c7>KM\u007f\\\nW^Ip\u000f";
        objectArray[180] = "9|x)J*5s}CH$(hmC\u0019~\u007fks/\u0013~5o\u0017";
        objectArray[181] = "\u0002\u0013\u001cY \u0014\u000bX\u001a\u001bCF\u0003\u0004\u0007\r\u0014\u0011]WZa%\u0010\u0004S\u000fZ'Q]\r";
        objectArray[182] = "7&NHv0>mH\n\u0015b61U\u001cB5il\u000epx7o0M\u0012oli5";
        objectArray[183] = "\rvK)\"WQl\u001eW\u0422>]5\u0003h}LM3B4";
        objectArray[184] = "&a\u0010s\u00069\u007f.\u0004-\u0016DN^\u0018.\u0010\"x>Dw\u0005}\u001f";
        objectArray[185] = "4Cz\u001a\u0000\u0014<R~\u0015x\u00162\\z\u0019\u0014$f\u0019\"Ax\u001d3\u001c\u007f\u0004\u0001\u001a/Jt~";
        objectArray[186] = ">*$a\u0016) \"e0gt-#d3\u001br+N.*\r,*?\"!\tpQ";
        objectArray[187] = "\t\u0011pzM=RByd_\f\u0215}.pEj_Lu#LtM";
        objectArray[188] = "_'\u0006WJ@\u0006%\u0003\u000b\u001d, \\7/=hf\"Q\u0001I\u0012\n{S\u0004\u0015E";
        objectArray[189] = "B`P4\u000f,\u0018w\u0017ta%\u0012z3a\u0007&\u0012|\u0004vas\u0006m\u0006~\u001d!B~\u000f\f";
        objectArray[190] = "3;cV?Zca?\u0000NM3$f_\"\u007fgh9\t~(8\"w\u0004?Fa%;WN";
        objectArray[191] = "t\u0005u\u0012Dr*\u000e-KY\u0015#[+\u001c@\u0015!Z}\u000bP{3P1\u0004:y(\u000e<\u0011Tk\"B3{";
        objectArray[192] = "]D\u0013][\u0003\u0017\u000fXB>YJBJGRk\u001a\u0004\u0015\u0010\u0001<[\u0006JG\u0005GN\\\u0012G>\u0006\u0019\u0004@DR\f\u0019ND ";
        objectArray[193] = "E9R;\u001ax\u0019#\u0007E\u01c6\u0011G/S\u007f\u0014,\u0011%\b*t`\u0002~\u0007)\b/\u0003-RE\u0005o@/\u00069Jn\u0013zj\u007fJ+\u0016&\u0006uJa\u0012B";
        objectArray[194] = "\u001e%-A\u0019|Ug<C^\u0005Fc\u0016P\u001eaNs!W\u0002h'#!\u0004\\e\u001au+_\t\u0005\u001b'*V\fgX`u\u0005f";
        objectArray[195] = "xF_Unv$\\\n+\u01b6\u001f=]\b\u0015iv(Y\u0007F";
        objectArray[196] = "\b\u0005>>M\u0014\r\n\",Qdt'\b\u001ard\b\u0005>>M\u0014\r\n\",Q";
        objectArray[197] = "\bFBZZ\u0014NG^A8:8d{u|-q[^IS\u0006\u0001\u001d_UH";
        objectArray[198] = "\u0002O\u0013N=\n\u0001CCN@Z\u001eNF\u0019\u0017\tO\u001a\u001au=XN\u0018_K>T\u001e\u0018";
        objectArray[199] = "Y#&C\u001cp\tw$\u001aT\u001d\u001ez,\u000eHf`*x\u0019O'\u0005qu\u001e\u001al`";
        objectArray[200] = "e#\u0014L\u0016\u0001<$X\u001fg\u0001b4\u0001\u001c0V8d_p\u000b\n2)\u000f\u001e\u0019\u0000~&";
        objectArray[201] = "\u0005\u001201\u007fM\u001e\u0003e0NU\u001e\u0011i0#y\u001e\u0014s)#t\u0011\u0014U>(H3\u0006t)/Y\u0014.r>+4BQ49*XHQ~=N";
        objectArray[202] = "_Fg|\u007fK\u0003\\2\u0002\u04d0\"Y[n;zI^B\"h";
        objectArray[203] = "\u001b3`t*MDns&,(\u01b0\u0002&{(\u0016_gy&;DY";
        objectArray[204] = "WV{`BDV[y!\u00146\u0015TvpnQ\u0012X~}C_\u0012Xwz(\u000f\u0000H~sWV^\u0004-|(\u000fP^.uXG\u0003Bsm(\fP\u0003zxD\u0006PI~\u001c";
        objectArray[205] = "{g\u00178XT$:\u0004j^1\u0544VQ6K\u0001{;\u0001bIX3V";
        objectArray[206] = "ET:RX\u0002\u0019No,\u03a6kGB;\u0016VV\u0011H`C";
        objectArray[207] = "j\u001bR.Ww6\u0001\u0007P\u01ab\u001e/\u0000\u0005nPw:\u0004\n=";
        objectArray[208] = "Q\u000fEo\u0013\u007f\n\u001e\\4+\u02ad;\u001f_1\u0015=ADN(N";
        objectArray[209] = " \fz\u0013\u0016/z\u0015sQ\u0015_w\u0003s\u0005\u0015\u0001p\u0003i\u0001ifs\u001dy\u0001Y6wWmRi";
        objectArray[210] = "\n\nbIU\u0011\rFw\u001bGp\\Zy)P\nRQjr\u0015NT\tl\u0002]\u001dHTtr";
        objectArray[211] = "zG\n\u00152\u0015,MQ@RM,VSH>\u007fx\u0012\t\u0011j(p\u0012YWbP,@MKR";
        objectArray[212] = "\u0007\u001c84\rBZ\u0005//i\u0012\u0002\u0017;>>AREaRUC\u0005\u001150\u0016\u0004ZB";
        objectArray[213] = "5\u00066QG`<M0\u0013$24\u0011-\u0005sejFui@:2\u001a-W\u001d#%\u0001";
        objectArray[214] = "w\u0004\u001d^#5)\u000fE\u0007>R'T_717\u007fNNY#=3A$[8c>TJI2/1>";
        objectArray[215] = "Pr\u001fIlv\fhJ7\u019b\u001fX1MO2g\u0004cYS";
        objectArray[216] = "\u0010fFy\u000b\u000f@<\u001a/z\u0013\u001chG{-GF5\u001b(zABcH}\u0018\u0002\u0005<\u001b";
        objectArray[217] = "J\r{nPP\u0017\u0003v1;KD\u001ekgWy\u0010]40\u0007.O\u0018z<J@\u0016\u001f6o;";
        objectArray[218] = "wXDf\u0015,`[JupvvDhq\u0014j}8\u0007 \u001ao @[r\u000es\u0010";
        objectArray[219] = "\u0002N)4\f\u001eWMs?_#\u0017/q`S\u001dR_93O@J/q`S\u001dR_93O@J/";
        objectArray[220] = "Wik.n6\fdl{%S\u000f%l>=/\t#\u0001t$9W\"px/=\u000bY";
        objectArray[221] = "\u0005n\u0016jq$\u0015hW6@-\u0001*84;7\u00067\u00024<'lo\u0002)*i\u000en\u00141\"2l?^%\u007fg\u001e/Xd#V";
        objectArray[222] = "\u000f\u000b\t{\u0002\u001b\u0019\u0000Zq:J\n\f\u0003~m\u001dPZ\\\u0012^N\u0005\b_-HEV\u0002";
        objectArray[223] = "(:\b8V'tc\u001dg1\"'x\f9]\u0010w8Sa1~wcW'Py;v\u000551";
        objectArray[224] = "F,q?~`C#m-b\u0010\"\u0001P\u0000BG:\u0000R\f\u0006)\u0014:r9v,\u001b&`%";
        objectArray[225] = "s8\u000e.rm/\"[P\u0517\u0004(}R6{dt$Gi\u001c";
        objectArray[226] = "\u0016,ybsgV<=4h\u001f\u0574M;dptE/x#/'/";
        objectArray[227] = "A\u001cW\u000f\u001aPM\u0013Re\u0012FP\u001bQ\u0019\u0014@=QH\u000fJAL]C\u000b\u0016:";
        objectArray[228] = "\u001aY\rK8wFCX5\u04be\u001eA\u001cQS1~\u001dED\fVb^M_\\<nQH5";
        objectArray[229] = "\u0001n\u0011j\u0018)\ty\u0013it>\u0003u\u0010\u007f\u0018\fW1O$t0\ri\u0014`\u00138\u001cm\u001b\u0018\u001f8\u000em\b\u007f\u0017)\nbpy\u001b0\rw\u001erN5\u000b\tL'\u00120\u0004k\u000f`Mcn";
        objectArray[230] = "_A!\u0004%[H\u001a'\u0001Y\\_\u0006y\u000f5n\u0002A\"UYTQ\u001fw\u0019+\u0004\u000bC!h7U\u000e\u001fc\u00110IX\u0014\u0019\u0007=\u0003\t\u000b%\u00195BXz";
        objectArray[231] = "\u0013\u001aSXkx\\\u001b\u0000\r\u0007m\u000e\bo\u000efk\u001e\t\u0002V~t\u000edS\nao\b\u0006\u0010M><b";
        objectArray[232] = "0lM[Q*lv\u0018%VC6,\u0014L\u0006-8*KI?|2v\u001c\u001cQr4)\u0019%";
        objectArray[233] = "&1:,W\u001fz+oR\u0507v`'gkZNuu{#";
        objectArray[234] = "$f\u001fI}u#f\u0017Ld\u0016\u01b3\fKHsxl~\u001b\u0012/.\u001d5LQ{{-eH\u001bo(\u001d";
        objectArray[235] = "k\u007fBpv?;%\u001e&\u0007(k`Gyk\u001a;,\u001d/\u0007#j Bd~$vvI\u001e";
        objectArray[236] = "\\6i>a\r\u0001/~%\u0005]Y=j4R\b\tl2X\u007fI\u0001-kg5\u0002J2";
        objectArray[237] = "'&\u0004K71{<Q5!XweL\nh*gc\rV";
        objectArray[238] = "S[z+f|\u001b\b!zX\u03d2#P/*b~\u001e\u0006%q7\u001e\u001fT$x2|\\\u0013{+XrFZ2y6`L\u0016=\u00134{\u0012\u001b(}&q^\u0014Bp7nM\u0000<-9c\u0012k";
        objectArray[239] = ")\u0011fgKmu\u000b3\u0019\u0476\u0004yR.&\u0014viToz";
        objectArray[240] = "jo\u0013mDS7a\u001e2/Hd|\u0003dCz0?\\<\u0010-2mZ9O\u0010dg\u0001l/";
        objectArray[241] = "x2L; \u0011#2T-\u0019Kq_M.f\u0016ycDe`T";
        objectArray[242] = "[nB5Ik\u001e:\u0018?LS\u0003$h~J>\u00043&=\u00154\\6VuF(\u0001.&8\u00145\t5D{SjZ_";
        objectArray[243] = "\u001c$\u000fg@;\u001fq\rk::\u000f1\u0000mV\b\\w^5\u0007_[u^:\u000b#\rr\u0002dZ_";
        Object[] objectArray2 = objectArray;
        objectArray[244] = ",+yr\u0018.<(a+s1--v4\u001e\u00162=v4\u0012+3A|'\u0003\">?!)\u000e}Uxu2\u001e!e(qx\nrU{!r\u0019(9q!8\u001dL";
    }

    private static Class calcClass_600(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityUtil.calcInt_812(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1800(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1801(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1802(long l, long l2) {
        int n = EntityUtil.calcInt_812(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityUtil.calcClass_600(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityUtil.calcClass_600(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityUtil.calcField_1800(clazz3, string2, clazz2)) != null) {
                    EntityUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityUtil.calcField_1801(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityUtil.calcClass_600(356777672661841L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1800(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1801(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1802(long l, long l2) {
        int n = EntityUtil.calcInt_812(l, l2);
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
                clazz3 = EntityUtil.calcClass_600(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityUtil.calcClass_600(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityUtil.calcMethod_1800(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityUtil.calcClass_600(356777672661841L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityUtil.calcMethod_1801(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityUtil.calcClass_600(356777672661841L, 0L);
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

    private static MethodHandle calcMethodHandle_600(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c5' || c == '\u00c2' || c == '\u00fb' || c == 'u') {
                field = EntityUtil.calcField_1802(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityUtil.calcMethod_1802(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_811(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityUtil.calcMethodHandle_600(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_914(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityUtil.class, "calcObject_810", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil.class, "calcInt_811", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(EntityUtil.class, "calcObject_811", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

