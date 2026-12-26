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
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.HolderLookup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.ProblemReporter;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.StringBufferUtil6;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EntityHitResultUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    public static BlockHitResult BlockHitResult;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventMouseKey(EventMouse$Key var1_1) {
        block22: {
            block27: {
                block24: {
                    block25: {
                        block26: {
                            block23: {
                                block21: {
                                    block19: {
                                        block20: {
                                            block18: {
                                                block17: {
                                                    var2_2 = EntityHitResultUtil.longValue ^ 109169669050207L;
                                                    var4_3 = AutoEat.getInt_73();
                                                    var5_4 = this;
                                                    v0 = var1_1.getButton();
                                                    v1 = 2;
                                                    if (var4_3 != 0) break block17;
                                                    if (v0 != v1) break block18;
                                                    v0 = var1_1.getAction();
                                                    if (var4_3 != 0) break block19;
                                                    v1 = 3 >> 1;
                                                }
                                                if (v0 == v1) break block20;
                                            }
                                            return;
                                        }
                                        v2 = var5_4;
                                        if (var4_3 != 0) break block21;
                                        v0 = (int)((Boolean)v2.booleanSetting_3.getValue()).booleanValue();
                                    }
                                    if (v0 == 0) break block22;
                                    v2 = var5_4;
                                }
                                var7_5 = v2;
                                var1_1 = var7_5.getclass_1657();
                                v3 /* !! */  = var1_1;
                                if (var4_3 != 0) break block23;
                                if (v3 /* !! */  == null) break block22;
                                v3 /* !! */  = var1_1;
                            }
                            var10_6 = v3 /* !! */ ;
                            this = var10_6.method_5477().getString();
                            var6_7 = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager();
                            v4 = var6_7.isFriend((String)this);
                            if (var4_3 != 0) break block24;
                            if (!v4) break block25;
                            v5 = var5_4;
                            var6_7.removeFriend((String)this);
                            if (var4_3 != 0) break block26;
                            if (!((Boolean)v5.booleanSetting_2.getValue()).booleanValue()) break block22;
                            v5 = var5_4;
                        }
                        2396161591370020897L ^ var2_2;
                        1650334155790809874L ^ var2_2;
                        v5.sendNotification(NotificationType.INFO, "Removed " + (String)this + " from your friends list");
                        if (var4_3 == 0) break block22;
                    }
                    var6_7.addFriend((String)this);
                    v6 = var5_4;
                    if (var4_3 != 0) break block27;
                    v4 = (Boolean)v6.booleanSetting_2.getValue();
                }
                if (!v4) break block22;
                v6 = var5_4;
            }
            677071428749139777L ^ var2_2;
            6457256059627035757L ^ var2_2;
            v6.sendNotification(NotificationType.INFO, "Added " + (String)this + " to your friends list");
        }
        if (Globals.Minecraft.hitResult == null) ** GOTO lbl-1000
        switch (StringBufferUtil6.CONST_1410[Globals.Minecraft.hitResult.method_17783().ordinal()]) {
            case 1: {
                var13_8 = (EntityHitResult)Globals.Minecraft.hitResult;
                this = var13_8.method_17782();
                v7 = var5_4;
                if (var4_3 != 0) break;
                if (((Boolean)v7.booleanSetting_4.getValue()).booleanValue()) {
                    var17_9 = var6_7 = TagValueOutput.method_71458((ProblemReporter)ProblemReporter.DISCARDING);
                    var16_10 = this;
                    ((Entity)var16_10).method_5647((ValueOutput)var17_9);
                    var17_9.method_71475().method_68658().ifPresent((Consumer<String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, print(java.lang.String ), (Ljava/lang/String;)V)());
                    return;
                }
                ** GOTO lbl124
            }
            case 2: {
                v8 = (Boolean)var5_4.booleanSetting_6.getValue();
                if (var4_3 == 0) {
                    if (v8) {
                        this = ((BlockHitResult)Globals.Minecraft.hitResult).method_17777();
                        var31_11 = PlayerUtils.getBlockReach();
                        var30_12 = 4 ^ 5;
                        var29_13 = var30_12;
                        var28_14 = this;
                        EntityHitResultUtil.BlockHitResult = HolderUtil.calcclass_3965_7(var28_14, var29_13, var30_12, var31_11);
                        return;
                    }
                    v7 = var5_4;
                    if (var4_3 != 0) break;
                    v8 = (Boolean)v7.booleanSetting_7.getValue();
                }
                if (v8) {
                    this = ((BlockHitResult)Globals.Minecraft.hitResult).method_17777();
                    var35_15 = Globals.Minecraft;
                    var39_16 = this;
                    var38_17 = var35_15.level;
                    var6_7 = ((Level)var38_17).method_8320((BlockPos)var39_16);
                    var20_18 = var6_7;
                    ChatUtils.print(String.valueOf(((StateHolder)var20_18).method_28501()));
                    var23_19 = var6_7;
                    if (((BlockBehaviour.class_4971)var23_19).method_31709()) {
                        var42_20 = Globals.Minecraft;
                        var46_21 = this;
                        var45_22 = var42_20.level;
                        var49_23 = Globals.Minecraft;
                        var52_24 = var49_23.level;
                        var27_25 = ((Level)var52_24).method_30349();
                        var26_26 = ((Level)var45_22).method_8321((BlockPos)var46_21);
                        var26_26.method_38242((HolderLookup.class_7874)var27_25).method_68658().ifPresent((Consumer<String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, print(java.lang.String ), (Ljava/lang/String;)V)());
                    }
                    return;
                }
            }
lbl124:
            // 4 sources

            default: lbl-1000:
            // 2 sources

            {
                v7 = var5_4;
            }
        }
        v7.doVoid_738();
    }

    private void doVoid_738() {
        int n;
        EntityHitResultUtil entityHitResultUtil;
        int n2;
        EntityHitResultUtil entityHitResultUtil2;
        EntityHitResultUtil entityHitResultUtil3;
        long l;
        block15: {
            block17: {
                block18: {
                    HitResult ItemParticleOption;
                    block19: {
                        boolean bl;
                        block16: {
                            block13: {
                                block14: {
                                    l = longValue ^ 0x715364FE77CFL;
                                    entityHitResultUtil2 = entityHitResultUtil3;
                                    entityHitResultUtil3 = null;
                                    n2 = AutoEat.getInt_73();
                                    bl = (Boolean)entityHitResultUtil2.booleanSetting_1.getValue();
                                    if (n2 != 0) break block13;
                                    if (!bl) break block14;
                                    Minecraft class_3102 = Globals.Minecraft;
                                    LocalPlayer class_7462 = class_3102.player;
                                    bl = ((LivingEntity)class_7462).method_6128();
                                    if (n2 != 0) break block13;
                                    if (bl) break block14;
                                    entityHitResultUtil = entityHitResultUtil3 = net.minecraft.world.item.Items.ENDER_PEARL;
                                    break block15;
                                }
                                bl = (Boolean)entityHitResultUtil2.booleanSetting.getValue();
                            }
                            if (n2 != 0) break block16;
                            if (!bl) break block17;
                            bl = (Boolean)entityHitResultUtil2.booleanSetting_5.getValue();
                        }
                        if (!bl) break block18;
                        ItemParticleOption = Globals.Minecraft.hitResult;
                        if (n2 != 0) break block19;
                        if (ItemParticleOption == null) break block18;
                        ItemParticleOption = Globals.Minecraft.hitResult;
                    }
                    if (ItemParticleOption.method_17783() == HitResult.class_240.BLOCK) {
                        return;
                    }
                }
                entityHitResultUtil3 = net.minecraft.world.item.Items.FIREWORK_ROCKET;
            }
            entityHitResultUtil = entityHitResultUtil3;
        }
        if (entityHitResultUtil == null) {
            return;
        }
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        ItemStack class_17992 = ((LivingEntity)ChatTypeDecoration).method_6047();
        int n3 = class_17992.method_7909().equals(entityHitResultUtil3);
        if (n2 == 0) {
            if (n3 != 0) {
                Minecraft SaveAllCommand = Globals.Minecraft;
                InteractionHand class_12682 = InteractionHand.MAIN_HAND;
                LocalPlayer class_7464 = SaveAllCommand.player;
                MultiPlayerGameMode class_6362 = Globals.Minecraft.gameMode;
                class_6362.method_2919((Player)class_7464, class_12682);
                Minecraft class_3105 = Globals.Minecraft;
                InteractionHand class_12683 = InteractionHand.MAIN_HAND;
                LocalPlayer class_7465 = class_3105.player;
                class_7465.method_6104(class_12683);
                return;
            }
            Minecraft SaveOffCommand = Globals.Minecraft;
            LocalPlayer class_7466 = SaveOffCommand.player;
            ItemStack class_17993 = ((LivingEntity)class_7466).method_6079();
            n3 = class_17993.method_7909().equals(entityHitResultUtil3) ? 1 : 0;
        }
        if (n2 == 0) {
            if (n3 != 0) {
                Minecraft SaveOnCommand = Globals.Minecraft;
                InteractionHand class_12684 = InteractionHand.OFF_HAND;
                LocalPlayer class_7467 = SaveOnCommand.player;
                MultiPlayerGameMode class_6363 = Globals.Minecraft.gameMode;
                class_6363.method_2919((Player)class_7467, class_12684);
                Minecraft NetherFortressStructure = Globals.Minecraft;
                InteractionHand class_12685 = InteractionHand.OFF_HAND;
                LocalPlayer class_7468 = NetherFortressStructure.player;
                class_7468.method_6104(class_12685);
                return;
            }
            boolean bl = 2 & 5;
            boolean bl2 = 3 >> 1;
            EntityHitResultUtil entityHitResultUtil4 = entityHitResultUtil3;
            n3 = InventoryUtils.findItem((Item)entityHitResultUtil4, bl2, bl);
        }
        int n4 = n = n3;
        if (n2 == 0) {
            if (n4 == -1) {
                EntityHitResultUtil entityHitResultUtil5 = entityHitResultUtil3;
                long cfr_ignored_0 = 0xCDBF7915D1F4756L ^ l;
                entityHitResultUtil2.sendNotification(NotificationType.ERROR, "Cannot find item: " + ((Item)entityHitResultUtil5).method_7876());
                return;
            }
            n4 = InventoryUtils.invToHotbarSlot(n);
        }
        int n5 = n4;
        int n6 = n;
        if (n2 == 0) {
            if (n6 != n5) {
                int n7 = InventoryUtils.getSelectedHotbarSlot();
                InventoryUtils.setHotbarSlot(n5);
                Globals.Minecraft.gameMode.method_2927();
                Minecraft class_3109 = Globals.Minecraft;
                InteractionHand class_12686 = InteractionHand.MAIN_HAND;
                LocalPlayer class_74610 = class_3109.player;
                MultiPlayerGameMode MainTarget = Globals.Minecraft.gameMode;
                MainTarget.method_2919((Player)class_74610, class_12686);
                Minecraft class_31010 = Globals.Minecraft;
                InteractionHand class_12687 = InteractionHand.MAIN_HAND;
                LocalPlayer class_74611 = class_31010.player;
                class_74611.method_6104(class_12687);
                InventoryUtils.setHotbarSlot(n7);
                return;
            }
            Minecraft class_31011 = Globals.Minecraft;
            LocalPlayer class_74612 = class_31011.player;
            InventoryMenu class_17232 = ((Player)class_74612).inventoryMenu;
            ItemStack class_17994 = ((AbstractContainerMenu)class_17232).method_34255();
            n6 = class_17994.method_7960() ? 1 : 0;
        }
        int n8 = n6;
        InventoryUtils.swapSlots(n, InventoryUtils.getSelectedHotbarSlot());
        Minecraft class_31012 = Globals.Minecraft;
        InteractionHand class_12688 = InteractionHand.MAIN_HAND;
        LocalPlayer class_74613 = class_31012.player;
        MultiPlayerGameMode class_6365 = Globals.Minecraft.gameMode;
        class_6365.method_2919((Player)class_74613, class_12688);
        Minecraft class_31013 = Globals.Minecraft;
        InteractionHand class_12689 = InteractionHand.MAIN_HAND;
        LocalPlayer class_74614 = class_31013.player;
        class_74614.method_6104(class_12689);
        InventoryUtils.swapSlots(n, InventoryUtils.getSelectedHotbarSlot());
    }

    private Player getclass_1657() {
        block3: {
            Object object;
            block5: {
                Object object2;
                int n;
                EntityHitResultUtil entityHitResultUtil;
                block4: {
                    block2: {
                        long l = longValue ^ 0x6EA05D0E8C0DL;
                        EntityHitResultUtil entityHitResultUtil2 = entityHitResultUtil;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        entityHitResultUtil = ((Entity)class_7462).method_33571();
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        float f = 1.0f;
                        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                        Vec3 VanillaChestLoot = ((Entity)ChatTypeDecoration).method_5828(f).method_1021(100.0);
                        n = AutoEat.getInt_74();
                        Vec3 PlayerWallHeadBlock = entityHitResultUtil.method_1019(VanillaChestLoot);
                        Minecraft SaveAllCommand = Globals.Minecraft;
                        LocalPlayer class_7464 = SaveAllCommand.player;
                        VanillaChestLoot = ((Entity)class_7464).method_5829().method_18804(VanillaChestLoot).method_1009(1.0, 1.0, 1.0);
                        Minecraft class_3105 = Globals.Minecraft;
                        double d = Mth.method_33723((double)100.0);
                        Predicate<Entity> predicate = class_12972 -> class_12972 instanceof Player;
                        Vec3 VanillaEntityLoot = VanillaChestLoot;
                        Vec3 PlayerHeadBlock = PlayerWallHeadBlock;
                        EntityHitResultUtil entityHitResultUtil3 = entityHitResultUtil;
                        LocalPlayer class_7465 = class_3105.player;
                        entityHitResultUtil = ProjectileUtil.method_18075((Entity)((Entity)class_7465), (Vec3)((Vec3)entityHitResultUtil3), (Vec3)PlayerHeadBlock, (AABB)((AABB)VanillaEntityLoot), predicate, (double)d);
                        object2 = entityHitResultUtil;
                        if (n == 0) break block2;
                        if (object2 == null) break block3;
                        object2 = entityHitResultUtil;
                    }
                    if (n == 0) break block4;
                    if (object2.method_17783() != HitResult.class_240.ENTITY) break block3;
                    object2 = entityHitResultUtil;
                }
                Object object3 = object2;
                entityHitResultUtil = object3.method_17782();
                object = entityHitResultUtil;
                if (n == 0) break block5;
                if (!(object instanceof Player)) break block3;
                object = entityHitResultUtil;
            }
            return (Player)object;
        }
        return null;
    }

    public EntityHitResultUtil() {
        long l = longValue ^ 0x2B909DBA26BBL;
        EntityHitResultUtil entityHitResultUtil = this;
        long cfr_ignored_0 = 0x439D5BE477193191L ^ l;
        long cfr_ignored_1 = 0x4F1739B0C142B68DL ^ l;
        super("MiddleClick", "Actions for middle clicking", ModuleCategory.PLAYER);
        EntityHitResultUtil entityHitResultUtil2 = this;
        long cfr_ignored_2 = 0x51DAAC35FCF4514DL ^ l;
        long cfr_ignored_3 = 0x738D25BBDE8AA5D3L ^ l;
        entityHitResultUtil.booleanSetting_3 = new BooleanSetting("Friend", "Adds the player you're looking at to the friends list", (4 ^ 5) != 0);
        EntityHitResultUtil entityHitResultUtil3 = this;
        long cfr_ignored_4 = 0x78A30A531EF70EB0L ^ l;
        entityHitResultUtil2.booleanSetting_2 = new BooleanSetting("Notification", 5 >> 3);
        EntityHitResultUtil entityHitResultUtil4 = this;
        long cfr_ignored_5 = 0x5009AF87C78E2417L ^ l;
        long cfr_ignored_6 = 0x7EEFB56FB8504856L ^ l;
        entityHitResultUtil.booleanSetting_1 = new BooleanSetting("Pearl", "Throws an Ender Pearl", (3 ^ 3) != 0);
        EntityHitResultUtil entityHitResultUtil5 = this;
        long cfr_ignored_7 = 0x1EFC382E7BA23416L ^ l;
        long cfr_ignored_8 = 0x337168177BFDBCCFL ^ l;
        entityHitResultUtil.booleanSetting = new BooleanSetting("Firework", "Uses a firework rocket", (3 ^ 3) != 0);
        EntityHitResultUtil entityHitResultUtil6 = this;
        long cfr_ignored_9 = 0x323C0F09CDA5E632L ^ l;
        long cfr_ignored_10 = 0x54A6C480435324BAL ^ l;
        entityHitResultUtil.booleanSetting_5 = new BooleanSetting("BlockCheck", "Don't use a firework if looking at a block", (2 ^ 3) != 0);
        EntityHitResultUtil entityHitResultUtil7 = this;
        long cfr_ignored_11 = 0x41C3BFF35587C3F9L ^ l;
        long cfr_ignored_12 = 0x25A5860C695ECE94L ^ l;
        entityHitResultUtil.booleanSetting_4 = new BooleanSetting("EntityNBT", "Prints entity data to chat", 3 >> 2);
        EntityHitResultUtil entityHitResultUtil8 = this;
        long cfr_ignored_13 = 0x484C7ACEC2F3D410L ^ l;
        long cfr_ignored_14 = 0x7C85BC44A3438F12L ^ l;
        entityHitResultUtil.booleanSetting_7 = new BooleanSetting("BlockNBT", "Prints block data to chat", (2 & 5) != 0);
        EntityHitResultUtil entityHitResultUtil9 = this;
        long cfr_ignored_15 = 0xA66908500A947FEL ^ l;
        entityHitResultUtil.booleanSetting_6 = new BooleanSetting("BlockHitDebug", 5 >> 3).setHidden((2 ^ 3) != 0);
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.booleanSetting_5;
        entityHitResultUtil.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[3 >> 2] = this.booleanSetting_2;
        this.booleanSetting_3.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[(int)longValue_1];
        settingArray3[3 >> 2] = this.booleanSetting_3;
        settingArray3[3 >> 1] = this.booleanSetting_1;
        settingArray3[2] = this.booleanSetting;
        settingArray3[3] = this.booleanSetting_4;
        settingArray3[4] = this.booleanSetting_7;
        settingArray3[5] = this.booleanSetting_6;
        this.registerSettings(settingArray3);
    }

    @Subscribe
    private void setEventRender3D(EventRender3D eventRender3D) {
        block2: {
            BlockHitResult class_39652;
            EntityHitResultUtil entityHitResultUtil;
            block3: {
                long l = longValue ^ 0x566E6D014DADL;
                int n = AutoEat.getInt_74();
                entityHitResultUtil = entityHitResultUtil;
                if (!((Boolean)entityHitResultUtil.booleanSetting_6.getValue()).booleanValue()) break block2;
                class_39652 = BlockHitResult;
                if (n == 0) break block3;
                if (class_39652 == null) break block2;
                class_39652 = BlockHitResult;
            }
            entityHitResultUtil = class_39652.method_17784();
            EventRender3D eventRender3D3 = eventRender3D;
            eventRender3D3 = eventRender3D;
            eventRender3D2.getRenderer().begin(eventRender3D3.getMatrixStack());
            boolean bl = 3 & 5;
            eventRender3D2.getRenderer().drawBox(((Vec3)entityHitResultUtil).x - 0.1, ((Vec3)entityHitResultUtil).y - 0.1, ((Vec3)entityHitResultUtil).z - 0.1, 0.2, 0.2, 0.2, bl, bl, Color.RED.getRGB());
            eventRender3D3.getRenderer().end();
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    EntityHitResultUtil.longValue = VectorUtil.calcUtil3_2(6920261634260224277L, 2187072131480255057L, MethodHandles.lookup().lookupClass()).calcLong_10(25717569503012L);
                    var14 = EntityHitResultUtil.longValue ^ 123597759956042L;
                    EntityHitResultUtil.listOfObject = new Object[172];
                    EntityHitResultUtil.listOfString_2 = new String[172];
                    EntityHitResultUtil.doVoid_739();
                    EntityHitResultUtil.map = new HashMap<K, V>(13);
                    var5_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        v2 = v2;
                        v2[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[21];
                    var10_4 = 0;
                    var9_5 = "\u0083\u00ca\u001e\u0094\u00a9\u00b0\u00b4\u00c8\u00fd\u00d4v\rs\u00d7\u00fb\u00f91E\u00d2\u0017\u00e4#\u00f0\u0092X\u00a4&\u00a3\f9\u00c27%#\u00b9g\u00f2B.,wu\u0007q\n\u00ec\u00a2\u00a8\u00d7}u\u0019\u00db\u00f5\u00ec\n\u00db\u00a3L\u00cf\u00f0\u00faiRI\u00e6\u00fc\u0086\u0083\u00a5]e\u009f\u00b0\u00b9\u00ccP\u008b\u00d6\u00ca\u00e5\u001b(\u00ee\u00ec75f5\u00ben\u00ef\u00aa\u00b0s\u0000=j9G^)\u00db\u0093`\u0001\u0010+\u0002\u00d7\u00e3\u00b7bP\u00df\t\u00c7\u009d\u00ec\u00ea\u00f9B\u0093\u0003c\u00c5\u00d3K\u00fb\u00a3\u00b2\u00cd\u00a8[\u0096#!]2C\u00aa9O\u0012\u00e78|\u00b3G=%\u00d9A\u0086\u0083\u00ee`\u00d4T\u00c9($\u008e\u00d0\u00db\u0080|\u00d1P\u00ff\u0007,\u0089\u00ac\u001a\u00dcZ\n\u0003\u00d82\u009d\u00c9h\u00e2\u00de\u00ec\u00e4\u00fd\u001f=\u00dc7c0\u0004\b\u001blK[\u00f2\u0016\u00a4h\u0082/\u009f\u0094\u00c9\u00a9\u00145\r\u00c9)\u00caj#\u00d9?\u0099\u001e\u00f4\u0097M\u0000H\u0013N7j\u00b3\u00db\u0010yb\b9\u00b2\u00a7\u00bf\u00cb T\u00ceB[\u00be\u00cc\u00e0\\\u00b3|\u00ee$\u009e\u00f35\u00d0\u00fb]Z\u00a9w\u0088-\u00f8\u0080\u00b3\u00fd\u008bt\u000f\u0098y(U\u00c9\u00e7\u00a8\u00c2H\u00fc\u00d8)G\u00a5:\u00c3y\u00a7[\u00de\u008c\\\u00ea\f\u0085\u00ae\u00d1\u0082\u00fe\u00db\u00e0\u00067\u0088\u00ea?\u0084\u0005\u00c18\u001b\u00cch(-\u00c8P,\u00ed\u0083t\u00a7Bg\u00a7\u00fa8\u00f0yG]\u00a8&H\u00fe\u001aU\u00d9\u000f\u00f2\u00adBe\u00d5\"0ha\u00a7\u00ee\b\u00e4\u00a6Z\u0018a*\u00f5\u008ayY\u000e\u00cd\u0017\u0094\u0098\u00f3r\u001b\u00a2\u0093\u0086j\u00b0\u0094\b\u008d)\u00bb ei\u00d6T\"\u00d7|\u0016{\u00cc[\u00bdE\u00e7.\u00f7\n\u00c1\u008bC\u0018\u009a\u0084$w\u00e7\u00c4\u00d1\u00fb}\u0017;\u0010@\u00f7I\u00b2\u00e9\u008bKJw\u00bb\u0015m\u00fd0\u00cb\u00e8 \u0098=5\u008b\u00a5X\u00b5\u00a8j\u0099G\u0007<\\\u00bf\u00e5+\u00e4Kk\u00fd&C\u007f\u00fcb\u0099\u000b\u00d00\u00fd, \u0089O\u0087\u008d\u000b\u00da#\u00e2g\u0084Gz\u00a7\u00a6$\u00a2\u00d7N?\u0090D3w\u00ae\u0012G\u00ca\u0005R\u0096\u00ec10]\u00d0\u009e\u007f\u00e0\u00a88L\u00b3c\u00bd\u00ce,3#\u0099\u008a\u00f8\u00d0\u00da\u00e2\u0015{0!8\u0082\u00d3\u00a5\u0090\u00c2\u00a8\u0091\u0099\u008f\u00e8n#\u0016q\u00cf\u00b7\u00fc\u00f6\u0088a\u00c9\u00ff \u0094\u001c\u00f8\u0091\u00cb\u00c4N\u00d2\u00fd\u008e}\u0005\u008c\u00c7kb5 \u00b9\u001c\u00dc\u0003c\u00fd\u009c\u00c6W*\u00b9\u00d0\u00c0\u00c7(\u00ac\u00d8~R\u0018\u00bfZ\u00fe\t\u00c013`\u00a0\u007fE\u00a8#-L\u0096\u001d\u00da\u0016\u001e*\u00ddB\u0004&9\u0004\u00d6\u00d9N\u0010`\u00ea:L(\u00f2\u001f\u008f\u00d8\u00dc\u00baE\u00fb\u00e9\u00ff`V\u0002*\u00c8\u001f^\u0086\u00b5\u0098\u0097t\u0081\u00a1;\u001c\u000fv\b\u00bcM\u00ed\u00f2\u0084si?H\u00a2L0\u00a5\u00c8\u00f7\\\u00a8\u00be\u00ca\u00c6\u00cf\r\u0090\u00bd\u00df\u00b9\u001f\u00d7fT\u0013\u00abp\u0089\u0093\u00d4\u00e3\u0093*i\u00fe\u0004.\u000eg\u0004\u0014\u00c8K{,\u00e5F\u00b3\u00d6\u00e3Kh\u0087\u00da \u00b24#\u00ff/\u00dc\u00b6B5v\u0007\u00eb\u00b2\u00ae\u00ad\u00a5\"\u009a\u00e6\u00afmq\u00da\u00b9\u00af\u00a8w\u008b\u00c3\u00b7\u00a2\u001c0=\u0095NtI\u00fb\u0018\n\u0002\u00c1}\u00db\u00c1\u00d9\u00dfp\u0087y\u0005\u00fb1\u00fds\u0002\u00a6\u00edM\u008d-e\u00f6\u00ef\u0080\r/\u00c1\u0007\u00e5\f\u00c9\u0010\u00ef,@\u00cb\u00b4\u000f\u00c4";
                    var11_6 = "\u0083\u00ca\u001e\u0094\u00a9\u00b0\u00b4\u00c8\u00fd\u00d4v\rs\u00d7\u00fb\u00f91E\u00d2\u0017\u00e4#\u00f0\u0092X\u00a4&\u00a3\f9\u00c27%#\u00b9g\u00f2B.,wu\u0007q\n\u00ec\u00a2\u00a8\u00d7}u\u0019\u00db\u00f5\u00ec\n\u00db\u00a3L\u00cf\u00f0\u00faiRI\u00e6\u00fc\u0086\u0083\u00a5]e\u009f\u00b0\u00b9\u00ccP\u008b\u00d6\u00ca\u00e5\u001b(\u00ee\u00ec75f5\u00ben\u00ef\u00aa\u00b0s\u0000=j9G^)\u00db\u0093`\u0001\u0010+\u0002\u00d7\u00e3\u00b7bP\u00df\t\u00c7\u009d\u00ec\u00ea\u00f9B\u0093\u0003c\u00c5\u00d3K\u00fb\u00a3\u00b2\u00cd\u00a8[\u0096#!]2C\u00aa9O\u0012\u00e78|\u00b3G=%\u00d9A\u0086\u0083\u00ee`\u00d4T\u00c9($\u008e\u00d0\u00db\u0080|\u00d1P\u00ff\u0007,\u0089\u00ac\u001a\u00dcZ\n\u0003\u00d82\u009d\u00c9h\u00e2\u00de\u00ec\u00e4\u00fd\u001f=\u00dc7c0\u0004\b\u001blK[\u00f2\u0016\u00a4h\u0082/\u009f\u0094\u00c9\u00a9\u00145\r\u00c9)\u00caj#\u00d9?\u0099\u001e\u00f4\u0097M\u0000H\u0013N7j\u00b3\u00db\u0010yb\b9\u00b2\u00a7\u00bf\u00cb T\u00ceB[\u00be\u00cc\u00e0\\\u00b3|\u00ee$\u009e\u00f35\u00d0\u00fb]Z\u00a9w\u0088-\u00f8\u0080\u00b3\u00fd\u008bt\u000f\u0098y(U\u00c9\u00e7\u00a8\u00c2H\u00fc\u00d8)G\u00a5:\u00c3y\u00a7[\u00de\u008c\\\u00ea\f\u0085\u00ae\u00d1\u0082\u00fe\u00db\u00e0\u00067\u0088\u00ea?\u0084\u0005\u00c18\u001b\u00cch(-\u00c8P,\u00ed\u0083t\u00a7Bg\u00a7\u00fa8\u00f0yG]\u00a8&H\u00fe\u001aU\u00d9\u000f\u00f2\u00adBe\u00d5\"0ha\u00a7\u00ee\b\u00e4\u00a6Z\u0018a*\u00f5\u008ayY\u000e\u00cd\u0017\u0094\u0098\u00f3r\u001b\u00a2\u0093\u0086j\u00b0\u0094\b\u008d)\u00bb ei\u00d6T\"\u00d7|\u0016{\u00cc[\u00bdE\u00e7.\u00f7\n\u00c1\u008bC\u0018\u009a\u0084$w\u00e7\u00c4\u00d1\u00fb}\u0017;\u0010@\u00f7I\u00b2\u00e9\u008bKJw\u00bb\u0015m\u00fd0\u00cb\u00e8 \u0098=5\u008b\u00a5X\u00b5\u00a8j\u0099G\u0007<\\\u00bf\u00e5+\u00e4Kk\u00fd&C\u007f\u00fcb\u0099\u000b\u00d00\u00fd, \u0089O\u0087\u008d\u000b\u00da#\u00e2g\u0084Gz\u00a7\u00a6$\u00a2\u00d7N?\u0090D3w\u00ae\u0012G\u00ca\u0005R\u0096\u00ec10]\u00d0\u009e\u007f\u00e0\u00a88L\u00b3c\u00bd\u00ce,3#\u0099\u008a\u00f8\u00d0\u00da\u00e2\u0015{0!8\u0082\u00d3\u00a5\u0090\u00c2\u00a8\u0091\u0099\u008f\u00e8n#\u0016q\u00cf\u00b7\u00fc\u00f6\u0088a\u00c9\u00ff \u0094\u001c\u00f8\u0091\u00cb\u00c4N\u00d2\u00fd\u008e}\u0005\u008c\u00c7kb5 \u00b9\u001c\u00dc\u0003c\u00fd\u009c\u00c6W*\u00b9\u00d0\u00c0\u00c7(\u00ac\u00d8~R\u0018\u00bfZ\u00fe\t\u00c013`\u00a0\u007fE\u00a8#-L\u0096\u001d\u00da\u0016\u001e*\u00ddB\u0004&9\u0004\u00d6\u00d9N\u0010`\u00ea:L(\u00f2\u001f\u008f\u00d8\u00dc\u00baE\u00fb\u00e9\u00ff`V\u0002*\u00c8\u001f^\u0086\u00b5\u0098\u0097t\u0081\u00a1;\u001c\u000fv\b\u00bcM\u00ed\u00f2\u0084si?H\u00a2L0\u00a5\u00c8\u00f7\\\u00a8\u00be\u00ca\u00c6\u00cf\r\u0090\u00bd\u00df\u00b9\u001f\u00d7fT\u0013\u00abp\u0089\u0093\u00d4\u00e3\u0093*i\u00fe\u0004.\u000eg\u0004\u0014\u00c8K{,\u00e5F\u00b3\u00d6\u00e3Kh\u0087\u00da \u00b24#\u00ff/\u00dc\u00b6B5v\u0007\u00eb\u00b2\u00ae\u00ad\u00a5\"\u009a\u00e6\u00afmq\u00da\u00b9\u00af\u00a8w\u008b\u00c3\u00b7\u00a2\u001c0=\u0095NtI\u00fb\u0018\n\u0002\u00c1}\u00db\u00c1\u00d9\u00dfp\u0087y\u0005\u00fb1\u00fds\u0002\u00a6\u00edM\u008d-e\u00f6\u00ef\u0080\r/\u00c1\u0007\u00e5\f\u00c9\u0010\u00ef,@\u00cb\u00b4\u000f\u00c4".length();
                    var8_7 = 24;
                    var7_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var7_8;
                        v4 = var9_5.substring(v3, v3 + var8_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = EntityHitResultUtil.calcString_678(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u001e\u00c3\u0007H\u00bf\u007f\u0091\u00a3y\u00c1\u00ee\u00a8:\u00f9k\u00cc\u0010P\u00f8Q\u00d2\u009e\u0086\u00c6]B\u00a9\u00b2d\u0088m\u00ba\u00fd";
                        var11_6 = "\u001e\u00c3\u0007H\u00bf\u007f\u0091\u00a3y\u00c1\u00ee\u00a8:\u00f9k\u00cc\u0010P\u00f8Q\u00d2\u009e\u0086\u00c6]B\u00a9\u00b2d\u0088m\u00ba\u00fd".length();
                        var8_7 = 16;
                        var7_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var7_8;
                            v4 = var9_5.substring(v6, v6 + var8_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = EntityHitResultUtil.calcString_678(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            EntityHitResultUtil.listOfString = var12_3;
            EntityHitResultUtil.listOfString_1 = new String[21];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = 4225697331854185398L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        EntityHitResultUtil.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        EntityHitResultUtil.BlockHitResult = null;
        EntityHitResultUtil.listOfString[9] = "\u00e3\u00e0\u0099\u00e5\u00d5\u00c9\u008f#";
        EntityHitResultUtil.listOfString[11] = ")\u00fc\u00e0{\u00f3@\u008c\u00f5\u00f1\u00cdT\u00f2\u008c\u008b\u00a8\u00d4";
        EntityHitResultUtil.listOfString[16] = "i\u00c7:\u00ff\u00f9N\u00cc;\u00ab\u009a\u00d5\u0093\u00b8~\u00fe\u00af\u00a0B\u00c0\u008c\u00a0Y\u00c2(";
        EntityHitResultUtil.listOfString[20] = "\u00d3\u008d\u00d0\u0085\u00ff\r\u008ah";
        EntityHitResultUtil.listOfString_2[2] = "java/lang/Boolean";
        EntityHitResultUtil.listOfString_2[7] = "java/lang/Integer";
        EntityHitResultUtil.listOfString_2[13] = "java/lang/Void";
        EntityHitResultUtil.listOfString_2[35] = "java/lang/Double";
        EntityHitResultUtil.listOfString_2[49] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_344(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_678(byte[] byArray) {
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

    private static String calcString_679(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1F8F;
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
            EntityHitResultUtil.listOfString_1[n2] = EntityHitResultUtil.calcString_678(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_891(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityHitResultUtil.calcString_679(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1007(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_890(long l, long l2) {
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
            case 1 -> 11;
            case 2 -> 25;
            case 3 -> 21;
            case 4 -> 52;
            case 5 -> 24;
            case 6 -> 4;
            case 7 -> 3;
            case 8 -> 15;
            case 9 -> 45;
            case 10 -> 40;
            case 11 -> 13;
            case 12 -> 37;
            case 13 -> 28;
            case 14 -> 41;
            case 15 -> 56;
            case 16 -> 58;
            case 17 -> 29;
            case 18 -> 43;
            case 19 -> 7;
            case 20 -> 62;
            case 21 -> 18;
            case 22 -> 46;
            case 23 -> 22;
            case 24 -> 26;
            case 25 -> 54;
            case 26 -> 9;
            case 27 -> 33;
            case 28 -> 57;
            case 29 -> 2;
            case 30 -> 34;
            case 31 -> 8;
            case 32 -> 50;
            case 33 -> 49;
            case 34 -> 53;
            case 35 -> 48;
            case 36 -> 39;
            case 37 -> 31;
            case 38 -> 1;
            case 39 -> 0;
            case 40 -> 32;
            case 41 -> 5;
            case 42 -> 35;
            case 43 -> 17;
            case 44 -> 30;
            case 45 -> 23;
            case 46 -> 60;
            case 47 -> 20;
            case 48 -> 12;
            case 49 -> 19;
            case 50 -> 38;
            case 51 -> 36;
            case 52 -> 55;
            case 53 -> 59;
            case 54 -> 6;
            case 55 -> 47;
            case 56 -> 27;
            case 57 -> 42;
            case 58 -> 14;
            case 59 -> 16;
            case 60 -> 44;
            case 61 -> 61;
            case 62 -> 63;
            default -> 10;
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
        EntityHitResultUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_739() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "|lCJL$`vA\u0016V0pu\n\u0007R8vpPJW<cr\n\u01d8";
        objectArray[1] = "&\u001d!+k\u0006-\u00120d\u0016\u001e>\u00159-";
        objectArray[2] = Boolean.TYPE;
        EntityHitResultUtil.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = ";\u001a1+\f\u001e;\u001a&w\u0000\u0011!Q&i\u0000\u0004& v<WA";
        objectArray[4] = "]|&\u0001J|]|1]FsG71CFf@Fc\u001d\u001e\"";
        objectArray[5] = "\u001b\u0000kZB\u0012\u0010\u000fz\u0015#\u001c\u001b\u0004~O";
        objectArray[6] = "U'SOZ9I=Q\u0013@-Y>\u001a\u0002D%_;@OI<S{Q\u0017M\"N&\u001a\u0002D%_;@OA\"J @Om:_;@,G9I0\u0010*M5";
        objectArray[7] = Integer.TYPE;
        EntityHitResultUtil.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = "\u001ek\u00166a\u001c\u001ek\u0001jm\u0013\u0004 \u0001tm\u0006\u0003QS)?CB";
        objectArray[9] = "bC\u0018VSsbC\u000f\n_|x\b\u000f\u0014_i\u007fy^L\u0006-";
        objectArray[10] = " \\\u0002}\u0017\u0006 \\\u0015!\u001b\t:\u0017\u0015?\u001b\u001c=fDeB_";
        objectArray[11] = "m5p\u0006*\u001bs=jIG\u0001k8c\u0004p\u0007h:";
        objectArray[12] = "\u0015\u0003W\u0012{&\t\u0019UNa2\u0019\u001a\u001e_e:\u001f\u001fD\u0012`>\n\u001d\u001e\u028b";
        objectArray[13] = Void.TYPE;
        EntityHitResultUtil.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "C\fe\u001e;d_\u0016gB!pO\u0015,S&cIPqU=eE\u0010e\u001e\u001atX\nk^.";
        objectArray[15] = "Jg\n\u000f\u001fVJg\u001dS\u0013YP,\u001dM\u0013LW]O\u0017G\b";
        objectArray[16] = "\t\u0006Oyc\u001d\t\u0006X%o\u0012\u0013MX;o\u0007\u0014<\u0003n:F";
        objectArray[17] = "WsEZm:KiG\u0006w.[j\f\u0017s&]oVZv\"Hm\f\u026c";
        objectArray[18] = "qzlc6{qz{?:tk1{!:al@)|h%-";
        objectArray[19] = "UHd$lDUHsx`KO\u0003sf`^Hr\"?9\u001b";
        objectArray[20] = "\u0002\u0000CO\u0002t\u0002\u0000T\u0013\u000e{\u0018KT\r\u000en\u001f:\u0000S](H\u0006[\u0000\u001cn3R\u000fV[";
        objectArray[21] = "\u007f^\u0005%j\u0019\u007f^\u0012yf\u0016e\u0015\u0012gf\u0003bdB:7";
        objectArray[22] = "25.\rKf259QGi(~9OG|/\u000fl\u0010\u001e";
        objectArray[23] = "\u007fS^@lE\u007fSI\u001c`Je\u0018I\u0002`_bi\u001fZ4\u0019";
        objectArray[24] = "k\u000f\t'J\u007fw\u0015\u000b{Pkg\u0016@jTca\u0013\u001a'Qgt\u0011@\u0148";
        objectArray[25] = "@1";
        objectArray[26] = ">n/da>5a>+\r=;c<d!";
        objectArray[27] = "I\u000e\nPdPI\u000e\u001d\fh_SE\u001d\u0012hJT4LK?\b";
        objectArray[28] = "yY?k6leC=7,xu@v&+ks\u0005+ 0m\u007fE?k\u0006vyG=$*Js_,,*~";
        objectArray[29] = "\u001558{?m\u00155/'3b\u000f~/93w\b\u000f}`c";
        objectArray[30] = "h\u001dj=d4t\u0007ha~ d\u0004#py3bAc|b(a\u0006nrb(h\u0001#]y5n\tdpw5n\u0000cGo1b";
        objectArray[31] = "t\tTw|Kt\tC+pDnBC5pQi3\u0012j(";
        objectArray[32] = "8CN<9\u00048CY`5\u000b\"\bY~5\u001e%y\b!gU";
        objectArray[33] = "\u0012yA)i{\u0012yVuet\b2Vkea\u000fC\u00074=6\u001fpTtwMN(\u0005";
        objectArray[34] = "=k\u001b4\u001d7!q\u0019h\u0007#1rRy\u0003+7w\b4\u00a5";
        objectArray[35] = Double.TYPE;
        EntityHitResultUtil.listOfString_2[35] = "java/lang/Double";
        objectArray[36] = "4\u0006O|A\u001c4\u0006X M\u0013.MX>M\u0006)<\bk\u001a@";
        objectArray[37] = "|/\u0015@n\u000b`5\u0017\u001ct\u001fp6\\\rp\u0017v3\u0006@}\u000ezs\u0014\u000b}\nf/\u0017@q\u0011w(\u001e\u000b23|9\u0007\u0002y";
        objectArray[38] = "T_A\u000e8_JW[AYZJWX\u0001wF";
        objectArray[39] = "52b?\\\u0013)(`cF\u00079++rB\u000f?.q?O\u00163npeG\n)nU}O\u001f?2PeG\n)";
        objectArray[40] = "7Ap\u000b\u0015\u0016+[rW\u000f\u0002;X9F\u000b\n=]c\u000b\u0006\u00131\u001dbQ\u000e\u000f+\u001dTM\u0006\u0017\rG~I\u0014";
        objectArray[41] = "~~\b\u00143\u0014`v\u0012[{\u0014z|\n\u001cr\u000f:\\\u0011\u001bn\u0014yz\f";
        objectArray[42] = "[7ry\u001d\u001dG-p%\u0007\tW.;4\u0003\u0001Q+ay\u0430";
        objectArray[43] = "\r%X^\u0007?\u0011?Z\u0002\u001d+\u0001<\u0011\u0013\u0019#\u00079K^\u0014:\u000byx\u001c\u001a(\u0003;L";
        objectArray[44] = "\u000eF(FtY\u000eF?\u001axV\u0014\r?\u0004xC\u0013|m^.\u0005";
        objectArray[45] = "0pR-_\\0pEqSS*;EoSF-J\u00147\u0001";
        objectArray[46] = "\u0006~G\tuL\u0006~PUyC\u001c5PKyV\u001bD\u0001\u0014 ";
        objectArray[47] = "$'\u0001\u0004\u0007\":/\u001bKO\" %\u0003\fF9`\u0016\u0005\u0000M>-'\u0003\u0000";
        objectArray[48] = "\u0011L\u0015\u0018:\u0002\u0011L\u0002D6\r\u000b\u0007\u0002Z6\u0018\fvV\u0002a";
        objectArray[49] = Float.TYPE;
        EntityHitResultUtil.listOfString_2[49] = "java/lang/Float";
        objectArray[50] = "gNO\u0013]\u001dgNXOQ\u0012}\u0005XQQ\u0007zt\b\b\u0003F";
        objectArray[51] = "\"Sdl\r0>If0\u0017$.J-!\u0013,(Owl\u001e5$\u000fq'\u0011!(S-\u000b- #Ef0\u001a7~e";
        objectArray[52] = "\u001bw^@C)\u001bwI\u001cO&\u0001<I\u0002O3\u0006M\u001e[\u0016w";
        objectArray[53] = "\u0010\r]\b\u000fA\f\u0017_T\u0015U\u001c\u0014\u0014E\u0011]\u001a\u0011N\b\u001cD\u0016Q_P\u0018Z\u000b\f\u0014T\u0018Z\u001b\u001aH\b8B\u001a\u0011Nt\u0018Z\u001b\u001aH\u00159";
        objectArray[54] = "\u0018(9\u001e`\f\u0005=a<!\u0001\u001d;";
        objectArray[55] = "}fnP}Va|l\fgBq\u007f'\u001dcJwz}PnS{:|\nfOa:@\u0010yF|`f\fvvf}e\r";
        objectArray[56] = "INcI@HINt\u0015LGS\u0005t\u000bLRTt&P\u0014\u0013";
        objectArray[57] = "C<=\\WnC<*\u0000[aYw*\u001e[t^\u0006xE\u0003>";
        objectArray[58] = "M^ujZyM^b6VvW\u0015b(VcPd7w\u0001";
        objectArray[59] = "@t\u001a\u007fT @t\r#X/Z?\r=X:]N_i\t{";
        objectArray[60] = "\u0000+\u001bgh0\u0000+\f;d?\u001a`\f%d*\u001d\u0011^{3a";
        objectArray[61] = "t[\u0005\u000e#\u0007t[\u0012R/\bn\u0010\u0012L/\u001dia@\u0012xW";
        objectArray[62] = ";b;\u0015\\P;b,IP_!),WPJ&X~\f\u0003\n";
        objectArray[63] = "@/\tN\\si\u0016\u0015T^/s\u0002\u0005W\u0015>t\u0011\u0003\u0012H8o\u0017\u000fR\\sH\u0006\u0012HR3|X";
        objectArray[64] = "e67pTty,5,N`i/~=Jho*$pOlz(~,Con!\"p\u013f";
        objectArray[65] = "0E]bJ\u000f\u0019|AxHS\u0003hQ{\u0003B\u0004{W>^D\u001f}[~J\u000f8lFdDO\f2";
        objectArray[66] = "P0\u007f\r&XL*}Q<L\\)6@;_Zl}U1CKlkV6^\\0qA1\u0003l7zP7_V }Q\u0016LL'";
        objectArray[67] = "@`\f'KT\\z\u000e{Q@LyEjUHJ|\u001f'XQF<\rlXUZ`\u000e'TNKg\u0007l\u0017l@v\u001ee\\bNf\u000enVSV";
        objectArray[68] = "^\u0006\u0001EA}XVH\u007f\u0011ow\u0016Y\u0012\u0016x9UT\u0014\u0016eI\u0012E\u0002\t\u0014\u0000\rQ\u0000\u000e}R\b\b\u0000p";
        objectArray[69] = "kv\u0010\u0015l{l3I\u0010%D)3\u0018\n\u000e 50\nrh)/(\u0015K862rqO896(H\u001f'$lL@\u0012,?\"s\u001b\u000e%-R";
        objectArray[70] = "!B<VNnhM{\f?:|\\[KU\b}L|WY<k09\u0007^8!HkSD)m01VF(`\u000fjJO:\u0010";
        objectArray[71] = "\u000fY\u00044\u000f&\u000e\n\u0002u\u001cD\u04d3iEf\b\"G\u0019\u0002w\u001e=6P\u0010a\u00055F\u0017\u0001w\u001aD";
        objectArray[72] = "G\u0000\u007fk^RV\u0003cw`SZ\u001csn\fa\tX,8`\u000f\f\u0006(t\u000f\u000f\\\u000fk``";
        objectArray[73] = "\u0006f]F\u0000d[1\u000f@k\u03936`\u0004\u001b\u0012$T3]CRZ";
        objectArray[74] = "!j\u0001\u0015}4d{\u0017\u0015\u001d1qd\u000f\nq\u0003#!SP-Tv`S\u0007}-}y\u0002P\u001dinv\u0017\r},\u007f`\u0017m";
        objectArray[75] = "vk@=\u001dk+<\u0012;v\u04c5Ff\u00102\u00170yh\u0003!J";
        objectArray[76] = "Y:\u001eGC?^\u007fGB\n\u0000\u001bm\u0003`\u001d|\ni\u0005{\u001eg\u001c\u0000BM\u0007d\u00049\u0012R\u001a>`1\u001fY\u0001p_j\u0003P\u0013\u0000";
        objectArray[77] = "`\u0007&/\u0014bg[j=p`c\u001d4!\u001cR5YozA\u0005`\u0013,&\boe\u0019>4p";
        objectArray[78] = "GxTY\t\u0010\\9\bZjFA'U\u000f\u0003Jx)U\u001f\u0007,\u001f!X\u001d\u0014EM$\u0001\u001dj";
        objectArray[79] = "i\u0010C>eya\u0013\u0017(.\u0001>LD(yV`\u0013\u0012p\u00158k\u0017Pps9<\u0010D0";
        objectArray[80] = "3Y\u0013\t \u00125\u0004W\u0013_\u0004,W\u000e\u0019\bSv\u0007Su8\u0012}S\u0015\u00056W?A";
        objectArray[81] = "_\u0001\u0019aY3N\u0002\u0005}g2B\u001d\u0015d\u000b\u0000\u0011XM?gn\u0011Y\u0015a\b&W\u0007\u000f>gfO\u0018\u000esX=S\u0011\u001c\u0003";
        objectArray[82] = "\"Phs\u001dw\u007f\u0007:uv\u0205\u0012]8|\u0017,-S+oJ";
        objectArray[83] = "ka\u000f8:@8b\b?o-\nO|\u0004\u001ewR2_o>D?a\\h9\u0011";
        objectArray[84] = "cI~}m#hP/*\r4h\\&{Zd1\n~'\r0q\r(wt;h\\\u007f";
        objectArray[85] = ";=xs\u0018J$ \"r(b\u0002\u0015\u0004W(L*t==MS7.<";
        objectArray[86] = "p/\fd,8g)H2Ul`*\u0017>9^4fOfh\t6h\u00053)87m\u001dgUwn/\u000b&-q3k\u0011Y+jt*\b!-700w&6c42\u0011!;miV\b ;btk\u0005h?w\r1\u000fi<v}?J+.\t7:\u001e:6c1(\u0013!U";
        objectArray[87] = "\u0014yyfLY\u0013%5t([\u0017ckhDiJ$16([\u0015ye7O_Aow\u000fD_G$q`EB\u0017|\u000b";
        objectArray[88] = "g``\u000en'd3$HcN14!372$8--\"'5:]Of ? f\u001c#3&h]";
        objectArray[89] = "2\u0000BQd&)A\u001eR\u0007d:\\Z\u0007@tS\u0001F\u0003xd:SCZx\u001a2\u0000BQd&)A\u001eR\u0007";
        objectArray[90] = "\n\u001b:GSC\u0007\u00038M3F\u0002\u0013+7TZx\u001d,MZU\b\u0013i\u000fH*\u001f\u0002d\u0014LZ\u0011G&\u00063M\u0000J=\u0002CCE\b/}TRH\u0013+\rZ\u0017\n\u0001T\u001aK\u001a\u0011\u0005$\u0014\u000eX\u0003z3\u0005\u0003C\u0007\n=@AQxC5\u0014LT\u0011\u00110ML*A\u001b=\u0002MC\u0013\u001ed\u00023\u0017\u0015\u00070\u0019\nG\n\u001aj}\u0002J\u0001\u0001$BYV\b\u0013T";
        objectArray[91] = "\fZLTBPS_\u001a]:\u0005_]\u0015HV7\f\u0011K\u0012\n`KL\u000e\u0015^\u0006XM\u001aE:";
        objectArray[92] = "\u000efPdf\u001d\tk^9\u0002\u001e\u001cyZ:n,H5\ne>{\u000ffC!}\u0003\t;\u0007;\u0002\u0004\u0012o\u00039d\u0003\u001fa^]";
        objectArray[93] = "xR\nl=N0\u0014Tvb!/\r_h3v|\\\n<_\u0018\u007fTRn0P9\nH1";
        objectArray[94] = "w\u00151N\u0000\u0004g\u0001bIp\u03f4\u000b\u000f<G\u0012L3\u001f(\u0014\u0015";
        objectArray[95] = "\u0012H\u001c58%O\u001f]9`G\u0007yZ32!Z\t\u001d\"$>+@\u000f4?6[\u0007\u001e\" G";
        objectArray[96] = ")4`\u0001]yn%v\u001e,wy<v\nkg\u0010cr\b\u001clv``\u000e\u0010\t)4`\u0001]yn%v\u001e,";
        objectArray[97] = "(\tbp\u0016V/S+uxZyKY$\u0004TsQ\u0010r\u0015HpS)\"\nU*7";
        objectArray[98] = "SfSf'W\\!Zo_[\u0001!Uf3iVm\b9f>\\d\ry0\u0005Qa\t1_";
        objectArray[99] = "9z76\u0000L>?n3Isa&(\r^3g<<8C(d'*Q\u0004\u001e}$2hT\u0001`~VlT\u000ed$o<K\u0013>@";
        objectArray[100] = "Oa,9x\u0004H;e<\u0016\b\u001e#\u0014{j\u001b\u00149^;{\u001a\u0017;gkd\u0007M_";
        objectArray[101] = "\u00061cye\u001c\u0007,3!\u001f\u0016\u0007,>%s$Q`d~%s\u00071&\u007f}\u0014\u0005m>2\u001fM\u0011i%:/\u0012\u0014?,B";
        objectArray[102] = "8\u000e\u001f\u0013#\u0011p\f\u001cQX\u0017-\u0013\u000fQ$\u0000:'\u0003V$\f&\u0013\u0015*a\\!\u0017_R3\b;\u0006\u0013*i\r9\u0007\u001e\u00152\u00110\u0015n";
        objectArray[103] = "R\u0019\u0011s!hTDUi^~M\u0017\fc\t)\u0017GP\u000f9h\u001c\u0013\u0017\u007f7-^\u0001";
        objectArray[104] = "w'\u000046\nrqT4lx\u0014S\"YjA s\u000b+o\u0017tsQ";
        objectArray[105] = "X\"\u001c\u0007\u00170_~P\u0015s2[8\u000e\t\u001f\u0000\u0006\u007fTVs2Y\"\u0000V\u00146\r4\u0012nLlP#\u0016\u0007C+Y*n";
        objectArray[106] = "ZZq8k]\u0007\r#>\u0000\u02fcjW!7a\u0006UY2$<";
        objectArray[107] = "V6\u007f10#\r;o<R\"R)f \u0005u\b\u007f;L7>N9`#l3^4";
        objectArray[108] = "\u0002a\u007fb\u0014N\u000fy}htM\u001dop>t\u001eHnp!OM\r}iit\u0016\u0010yj(KM\fpxX";
        objectArray[109] = "*\u0013\u0015\u000fi7>\f\u0004\u001eP\u0420L\b\b\u0019>u+\f\\\u000f,Mu\f\u000e\u0000.$'\tW\u0000Pt-\u0004\u0018\u00019&(]\u0018\u007f75|\u0004\u0018\u000f9p>\u0016g\u00071}q\u0007\u0007E4<vm";
        objectArray[110] = "F@k49pA\u000521pO\u0010\u0017v\bm+\u0012\u0011v>l\u000f\u0018\u0006`:z\u0014\u001b\u001dvS=\"\u0002\u001enjm=\u001fD\n";
        objectArray[111] = "9&\u007fx)Y9vv;=6epe#3ZW\"(}l69|p<*_ky)<T";
        objectArray[112] = "\fJ\u001a+E@\r\u001d\u001d?\u0005&P\u001c\\2\u001eJbN\u0010mG&\f\u001dK4\bVK\f]+y";
        objectArray[113] = "\u000b\u0000\be\t!\rPA_B%\t\rO2v2\r\u0007W38q\u0000\u0001W.H6\u0011\u0017H_\t(\u0015\u0011A`R4\u001c\u00031";
        objectArray[114] = "\u0004-\u0004\u0019@{\u00149W\u001e0\u049dx,\u0005B\nr\u0011*U\u000b0";
        objectArray[115] = "NR!\u0005J$H\u0002h?\u0012!Evb^\u0016+E8!S\u0010+XHfB\u00064)\txF\u0000=\u0016RdO\u0012M";
        objectArray[116] = "gHnB(faZcYKi0XgF'[d\u001b8\u0011q\ff\u001auK7=g\u001fm\u001fK";
        objectArray[117] = ",k3tR}!s1~2y8f]\u007fRm%zb$Nd7\n";
        objectArray[118] = "v,\rWl(3=\u001bW\f-&\"\u0003H`\u001ftg_\u00101Hu%ZTtx* \f]\f";
        objectArray[119] = "ot~\u000fK1h1'\n\u0002\u000e8/y\u00043r;+\u001fQI4/ryP\u001e3;2\u001fQ\u0013g)0v\u0003\u0016>)N&\t\u001bq('t\fBqVsr\u0015\u0016jo#m\bL\u000e";
        objectArray[120] = "ReF\u0019'\u0013CfZ\u0005\u0019\u0012OyJ\u001cu \u001c<\u0010K\u0019NClU\u0005p\u001cF5U{";
        objectArray[121] = "+H\u0000x9tbGG\"H&wFbq,4w:\u0007a'y\u007f\\\u0004s!u\u001a";
        objectArray[122] = "]>\u000e.N,L=\u00122p-@\"\u0002+\u001c\u001f\u0016e_sIHS=\u001b0\u000f0U`_*p";
        objectArray[123] = "+\u00165\u0006Di$J/\f(\u0112@\u0010'\u001dL2y@8\u0000\u0016V";
        objectArray[124] = "$:\u0002jtz6k\u0002|\u0012-+iW}Ezu:\n\u0011+\u007fu~Brx<%9^";
        objectArray[125] = "MB(h]\tLG0<!]\u001b\u0000:eMoKBf=!S\u0006\u0010$cE\u0007\u0016F&\u0002\u0010X\u000f\u0007*=KD\u0006\u0015Z";
        objectArray[126] = "D(q+p8Vyq=\u0016oK{$<A8\u0014&\u007fPxgX\u007f$7\u007f;\u0014m";
        objectArray[127] = "\"a{~\u001bs3bgb%r?}w{I@o1-,%fb|{vNt-9}\u001c[t+}hd])og\u0017";
        objectArray[128] = "%$P'7@vg\u0000`+#yu\u0013=!OK\"^dw#u\u007fW$8A&&\u000fdF\u001a\" \u000f?)Rd~\u0015`F\u001a\"h\u0003mx_m&\u0017<F";
        objectArray[129] = "\u001a\u0007Vi\u0004ZGP\u0004oo\u04af*\n\u0006f\u000e\u0001\u0015\u0004\u0015uS";
        objectArray[130] = "<=7ZH_aje\\#\u0212\f0gUB\u00043>tF\u001f";
        objectArray[131] = "]\u0003UZ\tCORULo\u0014RP\u0000M8C\f\u0003Y!\u000b\u001fTE\u0000\u0010W\u000bYD";
        objectArray[132] = "an(YK8b=l\u001fFQ7:i{\u001674:oL\u0001Q*6{\u001b\u001b8'.y\u0011{";
        objectArray[133] = "L9\u0005u#E\u0004\u007f[o|*\u001bfPq-}H7\u0004-A\u0013K?]w.[\raG(";
        objectArray[134] = "\u0002$Id*~\u0004y\r~Uh\u001d*Tt\u0002?Gz\n\u00182~L.Oh<;\u000e<";
        objectArray[135] = "\u007fu-\u000eN=y(i\u00141 lj4\u0015]\u00128.nK1\"y&=\rA,<d/rO&xj+\nI{<pT";
        objectArray[136] = "?~.=\fbl=~z\u0010\u0001c/m'\u001amQx }B\u00017\"h<\r>l>a.}";
        objectArray[137] = "i\u0000\r4]>2\r\u001d9??m\u001f\u0014%hh7IJIZ#q\u000f\u0012&\u0001.a\u0002";
        objectArray[138] = "\"?)DHI\u007fh{B#\u03d2\u0012(v\u0011\u001e\u001drjsP\u0019";
        objectArray[139] = "O]2\u0007\r\n\u0007_1Ev\rZI/x\u0011\nVA\"U\u001f\nVH%>\u0015\u0004\fQs[\n\u0019VPC\u0007\u001a\u001dQ^3@\u000b\u000bN/r^\u000f\rG\u0010)B\u0006\u001f7";
        objectArray[140] = "`k\u0010`8\ffy\u001d{[\u00037{\u0019d71c8F3`f?u\u0004~9\tdx\u0014s[";
        objectArray[141] = "B\u007f:\nSZ\u0019r*\u00071R]a&\u0011XQ'0*\nUQ\u001e`5\u0017\u000f5";
        objectArray[142] = "=N^N|b-AG\u0012@<*\u0002j\u0016'8$$M\u001b+3G\u0019XB),7\u0017\u001d\u0000;S";
        objectArray[143] = "\u007f\u0013\u0010\u0011r\u0002l\u0012\u0004A\u0016\u0005h&\u0011Fm\t`\u0002kPx\u0002l\u0012\u000eL|\u001ex~ZKo\u001fvA\u0001Wf\r\u0006";
        objectArray[144] = "W&}s_&Q{9i ;D9dhL\t\u0010}=>  J<xpX&\u0017xb\u000f^=P9{wX`\u0014#\u0004";
        objectArray[145] = "$\u001a\u001c\u001cIEyMN\u001a\"\u0198\u0014\u0017L\u0013C\u001e+\u0019_\u0000\u001e";
        objectArray[146] = "\u0003pc\u0006\u001e4\rcp[{p\fbI\u0006\u0017g\fx\t^\u001ab\u001e``\f\u001f;\u001e\u001ek\t\u0011j\u0004!e\u001a\u00027a";
        objectArray[147] = "\u0019j9U\t\b\u00157?N7\u0003\u0016z\rXM\r\u001diV\u001d[\u0007\u001dw&ZJ\u0011\u0002\u0006";
        objectArray[148] = "$5L$\u0019,yb\u001e\"r\u0196\u0014k\u00128\tb+0\u000e1\u001b\u0012";
        objectArray[149] = "+0hVWt9ah@1#$c=Aftz4e-A-)lgIP.5p";
        objectArray[150] = "cHzUUMl\u000fs\\-A1\u000f|UAsgJ#\n\u001c$e\u0012uMSM7\u0017,M-";
        objectArray[151] = ">pf\tYk;:>\u0018a\u018d^!1\u0011\u0013o ,=F\u0007";
        objectArray[152] = "2n|Y9fpk=^Sc's,\u0003?Qs0sTo\u00064l5\u0018,~21q\u0002S";
        objectArray[153] = "\u0019\u0019\u001d\u0016\"2\u0013\u0010A\u0014\u001d<\u0005\u0014B\u0010q\u000eSS\u001dM&Y\u000f\u0010\u0012\u001eb)\u0001UP\f\u001d>\u0010XK\bm0U\u001aYw";
        objectArray[154] = "o\u001c\u0006tIC<E^47Dk\u0007^j[v;G\u000127Cj\u0014O3SO7\u0012T\r";
        objectArray[155] = "T|?H;3\t+mNPddphD7s\u0016ce\u0011!\r\u0007zhJ.\u007f\u0014w=\\P";
        objectArray[156] = "cPcK\rP|M9J=tFl\u001f5^G;\\hPAZa]";
        objectArray[157] = "\u001cW\u0006MI\u000e\u0013\u000b\u001cG%\u03fbwQ\u0014VAUN\u0001\u000bK\u001b1";
        objectArray[158] = "l\u0019^R+/lIW\u0011?@0OD\t1,\u0002\u001d\tQg@l\u0019\u0002\u0010j&mN\u0005\u0004*@";
        objectArray[159] = ";\u0007p#%{3\u0004$5n\u0003l[w59T2\u0004!`U:9\u0000cm3;n\u0007w-";
        objectArray[160] = "FR3zz|\u001aF>{\u001e(OK4er\u001a\u001b\bk2%MGE)\u007f|\"\u001cH9r\u001e";
        objectArray[161] = ":(\";\u0000s{/s4Y\u0001fz08YmT,pb\u0003<\u0003.w>\u0005|l.'7Fh\u0003";
        objectArray[162] = ":R|zsa+Q`fMk+_tt\u001a:v\u0003 \u0018t:$Q.j5=u^w";
        objectArray[163] = "`\t\bTvHe_\\T,:6]\u001ac\\pY\r\u000bDw^`]\u0014Y-:";
        objectArray[164] = " \u0015T\u000frg}B\u0006\t\u0019\u0227\u0010\u0018\u0004\u0000x</\u0016\u0017\u0013%";
        objectArray[165] = "a5!w\u0010'p6=k.&|)-rB\u0014,ew$.<r?tqH;\u007f1)\u0015";
        objectArray[166] = "l\u0018Jo\u0000\\}\u001bVs>]q\u0004FjRo\"@\u001a2>\u0001'\u001e\u001dpQ\u0001w\u0017^d>";
        objectArray[167] = "I\t0%\u0013iN\u0004>xwj[\u0016:{\u001bX\u000fRb-whNZ3c\u0007f\u000b\u0018!\u001c\u0010w\u0006\u0003%l\u001e2D\u0011Z{\u000f?_\u0015*uJ}Mj%\u007f\u001d6R\f\"r\u0013k6";
        objectArray[168] = "*1\f\u000b;0wf^\rP\u04ae\u001a<\\\u00041k%2O\u0017l";
        objectArray[169] = "\u0019`\u0007vF<[eFq,9\f}W,@\u000bX>\bt\u0013\\\u0004nQ%\u0014;\u0000:G7,";
        objectArray[170] = "{Z\u0015~Y\u0012<\u001e\u0017?3\u000ez\u0002\ty3Ol\b\ttC\b}\u001e\u0016\u0005\u0002\u0016y\u0018\u001f:Y\np\no";
        Object[] objectArray2 = objectArray;
        objectArray[171] = "P5{]\u001b\u0012@67W!\u001cF_)\f\u0010\u0002Kf;]\u0010\u0014";
    }

    private static Class calcClass_655(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityHitResultUtil.calcInt_890(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityHitResultUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1965(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1966(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1967(long l, long l2) {
        int n = EntityHitResultUtil.calcInt_890(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityHitResultUtil.calcClass_655(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityHitResultUtil.calcClass_655(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityHitResultUtil.calcField_1965(clazz3, string2, clazz2)) != null) {
                    EntityHitResultUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityHitResultUtil.calcField_1966(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityHitResultUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityHitResultUtil.calcClass_655(379301337386284L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1965(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1966(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1967(long l, long l2) {
        int n = EntityHitResultUtil.calcInt_890(l, l2);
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
                clazz3 = EntityHitResultUtil.calcClass_655(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityHitResultUtil.calcClass_655(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityHitResultUtil.calcMethod_1965(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityHitResultUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityHitResultUtil.calcClass_655(379301337386284L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityHitResultUtil.calcMethod_1966(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityHitResultUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityHitResultUtil.calcClass_655(379301337386284L, 0L);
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

    private static MethodHandle calcMethodHandle_655(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fc' || c == '\u00ff' || c == 'e' || c == '\u00a4') {
                field = EntityHitResultUtil.calcField_1967(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityHitResultUtil.calcMethod_1967(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'w' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_892(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityHitResultUtil.calcMethodHandle_655(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1008(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityHitResultUtil.class, "calcObject_891", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityHitResultUtil.class, "calcObject_892", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

