/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.Pair;
import it.unimi.dsi.fastutil.ints.IntObjectPair;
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
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.Vec3Util2;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractArrow;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.AutoSurround;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.DrawModeUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPayload7;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ItemStackUtil4
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BindSetting bindSetting;
    private final BooleanSetting booleanSetting_1;
    private boolean boolValue;
    private InteractionHand InteractionHand;
    private boolean boolValue_1;
    private final Map<Player, Map<MobEffect, IntObjectPair<Timer>>> map;
    private int intValue;
    private final BooleanSetting booleanSetting_2;
    private IntObjectPair<ItemStack> intObjectPair;
    private final Timer timer;
    private MobEffectInstance MobEffectInstance;
    private final BooleanSetting booleanSetting_3;
    private final Map<Arrow, Pair<BlockPos, MobEffectInstance>> map_1;
    private final NumberSetting<Integer> numberSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map_2;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_3;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private /* synthetic */ boolean lambda$onPostPlayerUpdate$1(ItemStack object) {
        long l = longValue ^ 0x2C9C7CC80487L;
        ItemStackUtil4 itemStackUtil4 = itemStackUtil42;
        ItemStackUtil4 itemStackUtil42 = object;
        object = itemStackUtil4;
        ItemStack class_17992 = (ItemStack)object.intObjectPair.right();
        ItemStackUtil4 itemStackUtil43 = itemStackUtil42;
        return ItemStack.method_31577((ItemStack)((ItemStack)itemStackUtil43), (ItemStack)class_17992);
    }

    @Subscribe
    private void setEventEntityRemove(EventEntity$Remove object) {
        block8: {
            Object object2;
            Object object3;
            MobEffectInstance class_12932;
            block11: {
                Object object4;
                int[] nArray;
                block10: {
                    Object object5;
                    Map<Arrow, Pair<BlockPos, MobEffectInstance>> map;
                    Object object6;
                    block9: {
                        MobEffectInstance class_12933;
                        block7: {
                            long l = longValue ^ 0x126E10D073A6L;
                            nArray = AutoTotem.getIntArray_18();
                            ItemStackUtil4 itemStackUtil4 = object6;
                            object6 = object;
                            object = itemStackUtil4;
                            Object object7 = object6;
                            class_12933 = class_12932 = ((EventEntity)object7).getEntity();
                            if (nArray != null) break block7;
                            if (!(class_12933 instanceof Arrow)) break block8;
                            class_12933 = class_12932;
                        }
                        object6 = (Arrow)class_12933;
                        map = ((ItemStackUtil4)object).map_1;
                        object5 = object6;
                        if (nArray != null) break block9;
                        if (!map.containsKey(object5)) break block8;
                        map = ((ItemStackUtil4)object).map_1;
                        object5 = object6;
                    }
                    class_12932 = map.get(object5);
                    Object object8 = object6;
                    if (nArray == null) {
                        if (((IMixinAbstractArrow)object8).rh_invokeIsInGround()) {
                            Pair<BlockPos, MobEffectInstance> pair = (Pair<BlockPos, MobEffectInstance>)class_12932.left();
                            if (nArray == null) {
                                if (pair.equals((Object)PlayerUtils.getEyeBlockPos())) {
                                    return;
                                }
                                pair = ((ItemStackUtil4)object).map_1.remove(object6);
                            }
                            return;
                        }
                        object8 = object6;
                    }
                    Object object9 = object8;
                    object3 = ((Entity)object9).method_73189();
                    Object object10 = object8;
                    Vec3 VanillaChestLoot = ((Entity)object10).method_18798();
                    Minecraft class_3102 = Globals.Minecraft;
                    Vec3 PlayerWallHeadBlock = object3;
                    Object object11 = object6;
                    Predicate<Entity> predicate = class_12972 -> class_12972 instanceof LivingEntity;
                    AABB InfestedBlock = ((Entity)object11).method_5829().method_18804(VanillaChestLoot).method_1014(1.0);
                    Vec3 VanillaEntityLoot = PlayerWallHeadBlock.method_1019(VanillaChestLoot);
                    Vec3 PlayerHeadBlock = PlayerWallHeadBlock;
                    Object object12 = object11;
                    ClientLevel NarrationElementOutput = class_3102.level;
                    object6 = ProjectileUtil.method_18077((Level)((Level)NarrationElementOutput), (Projectile)((Projectile)object12), (Vec3)PlayerHeadBlock, (Vec3)VanillaEntityLoot, (AABB)InfestedBlock, predicate);
                    object4 = object6;
                    if (nArray != null) break block10;
                    if (object4 == null) break block8;
                    object4 = object6;
                }
                EntityHitResult class_39662 = object4;
                object3 = class_39662.method_17782();
                object2 = object3;
                if (nArray != null) break block11;
                if (!(object2 instanceof RemotePlayer)) break block8;
                object2 = object3;
            }
            object3 = ((ItemStackUtil4)object).map.getOrDefault(object6 = (RemotePlayer)object2, new HashMap());
            MobEffectInstance class_12934 = class_12932 = (MobEffectInstance)class_12932.right();
            MobEffectInstance class_12935 = class_12932;
            object3.put((MobEffect)class_12934.method_5579().value(), IntObjectPair.of((int)class_12935.method_5584(), (Object)new Timer()));
            ((ItemStackUtil4)object).map.put((Player)object6, (Map<MobEffect, IntObjectPair<Timer>>)object3);
        }
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x13E58798D0EDL;
        ItemStackUtil4 itemStackUtil4 = this;
        ItemStackUtil4 itemStackUtil42 = this;
        itemStackUtil42.boolValue_1 = 3 & 4;
        itemStackUtil42.boolValue = 5 >> 3;
        itemStackUtil4.InteractionHand = null;
        itemStackUtil4.intValue = -1;
        this.intObjectPair = null;
        Object var4_2 = null;
        ItemStackUtil4 itemStackUtil43 = this;
        itemStackUtil43.MobEffectInstance = var4_2;
        this.map_1.clear();
        itemStackUtil43.map.clear();
    }

    public ItemStackUtil4() {
        long l = longValue ^ 0x422A586D5A6BL;
        long cfr_ignored_0 = 0x2248568B327DF322L ^ l;
        long cfr_ignored_1 = 0x5EBE2AE5C884D6A6L ^ l;
        super("Quiver", "Shoots yourself with positive potion effects", ModuleCategory.COMBAT);
        ItemStackUtil4 itemStackUtil4 = this;
        long cfr_ignored_2 = 0x5F8A86A5C208E5D6L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Self", 3 >> 1);
        ItemStackUtil4 itemStackUtil42 = this;
        long cfr_ignored_3 = 0x2EFA4B3F89336331L ^ l;
        long cfr_ignored_4 = 0x575AE8F0A7E56690L ^ l;
        itemStackUtil4.numberSetting = new NumberSetting<Integer>("Cooldown", 3 & 4, 3 ^ 3, 20);
        ItemStackUtil4 itemStackUtil43 = this;
        long cfr_ignored_5 = 0x6D309BDA04578F06L ^ l;
        this.booleanSetting_2 = new BooleanSetting("WhileMoving", 5 >> 2);
        ItemStackUtil4 itemStackUtil44 = this;
        long cfr_ignored_6 = 0x69BE547442B40222L ^ l;
        this.booleanSetting_3 = new BooleanSetting("Automatic", (4 ^ 5) != 0);
        ItemStackUtil4 itemStackUtil45 = this;
        long cfr_ignored_7 = 0x8F5BB76F230A425L ^ l;
        this.bindSetting = new BindSetting("Macro", NullKey.INSTANCE).setVisibility(() -> {
            long l = longValue ^ 0x25831A2B1EB3L;
            int[] nArray = AutoTotem.getIntArray_18();
            boolean bl = (Boolean)this.booleanSetting_3.getValue();
            if (nArray == null) {
                if (!bl) {
                    return (3 & 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        ItemStackUtil4 itemStackUtil46 = this;
        long cfr_ignored_8 = 0x3926DC8717864539L ^ l;
        itemStackUtil46.booleanSetting = new BooleanSetting("Others", (2 & 5) != 0);
        ItemStackUtil4 itemStackUtil47 = this;
        itemStackUtil46.timer = new Timer();
        ItemStackUtil4 itemStackUtil48 = this;
        itemStackUtil47.map_1 = new HashMap<Arrow, Pair<BlockPos, MobEffectInstance>>();
        ItemStackUtil4 itemStackUtil49 = this;
        this.map = new HashMap<Player, Map<MobEffect, IntObjectPair<Timer>>>();
        this.intValue = -1;
        Setting[] settingArray = new Setting[4];
        settingArray[3 >> 2] = this.numberSetting;
        settingArray[3 & 5] = this.booleanSetting_2;
        settingArray[2] = this.booleanSetting_3;
        settingArray[3] = this.bindSetting;
        this.booleanSetting_1.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 >> 2] = this.booleanSetting_1;
        settingArray2[3 >> 1] = this.booleanSetting;
        this.registerSettings(settingArray2);
    }

    private boolean calcBool_104(int n) {
        long l = longValue ^ 0x518E011FD184L;
        int[] nArray = AutoTotem.getIntArray_18();
        int n2 = n;
        ItemStackUtil4 itemStackUtil4 = this;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        Item class_17922 = net.minecraft.world.item.Items.BOW;
        ItemStack class_17992 = ((LivingEntity)class_7462).method_6030();
        boolean bl = class_17992.method_31574(class_17922);
        if (nArray == null) {
            if (!bl) {
                return (2 & 5) != 0;
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            double d = (double)BowItem.method_7722((int)(((LivingEntity)ChatTypeDecoration).method_6048() + n2)) - 0.1;
            bl = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        if (nArray == null) {
            if (bl >= false) {
                return (4 ^ 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    private void doInt_10(int n, InteractionHand object) {
        block10: {
            block12: {
                InteractionResult class_12692;
                block11: {
                    InteractionResult class_12693;
                    Minecraft class_3102;
                    int[] nArray;
                    block8: {
                        block9: {
                            long l = longValue ^ 0x3499C7F6B7FFL;
                            nArray = AutoTotem.getIntArray_18();
                            ItemStackUtil4 itemStackUtil4 = itemStackUtil42;
                            ItemStackUtil4 itemStackUtil42 = object;
                            object = itemStackUtil4;
                            if (itemStackUtil42 == net.minecraft.world.InteractionHand.MAIN_HAND) {
                                int n2 = object.intValue;
                                if (nArray == null) {
                                    if (n2 == -1) {
                                        object.intValue = InventoryUtils.getSelectedHotbarSlot();
                                    }
                                    n2 = n;
                                }
                                InventoryUtils.setHotbarSlot(n2);
                                v2 = object;
                            } else {
                                v2 = object;
                                object.intValue = -1;
                            }
                            v2.boolValue_1 = true;
                            object.InteractionHand = itemStackUtil42;
                            Globals.Minecraft.options.keyUse.method_23481(5 >> 3);
                            class_3102 = Globals.Minecraft;
                            if (nArray != null) break block8;
                            Minecraft MonsterRoomFeature = class_3102;
                            LocalPlayer class_7462 = MonsterRoomFeature.player;
                            ItemStack class_17992 = ((LivingEntity)class_7462).method_6030();
                            if (class_17992.method_7960()) break block9;
                            class_3102 = Globals.Minecraft;
                            if (nArray != null) break block8;
                            Minecraft SaveAllCommand = class_3102;
                            if (((IMixinLocalPlayer)SaveAllCommand.player).getUsingItemHand() == itemStackUtil42) break block10;
                        }
                        class_3102 = Globals.Minecraft;
                    }
                    Minecraft class_3105 = Globals.Minecraft;
                    ItemStackUtil4 itemStackUtil4 = itemStackUtil42;
                    LocalPlayer ChatTypeDecoration = class_3105.player;
                    MultiPlayerGameMode class_6362 = class_3102.gameMode;
                    class_12692 = class_12693 = class_6362.method_2919((Player)ChatTypeDecoration, (InteractionHand)itemStackUtil4);
                    if (nArray != null) break block11;
                    if (!(class_12692 instanceof InteractionResult.class_9860)) break block12;
                    class_12692 = class_12693;
                }
                if (((InteractionResult.class_9860)class_12692).swingSource() == InteractionResult.class_9861.CLIENT) {
                    Minecraft SaveOffCommand = Globals.Minecraft;
                    ItemStackUtil4 itemStackUtil4 = itemStackUtil42;
                    LocalPlayer class_7464 = SaveOffCommand.player;
                    class_7464.method_6104((InteractionHand)itemStackUtil4);
                }
                Globals.Minecraft.gameRenderer.itemInHandRenderer.method_3215((InteractionHand)itemStackUtil42);
            }
            Minecraft SaveOnCommand = Globals.Minecraft;
            ItemStackUtil4 itemStackUtil4 = itemStackUtil42;
            LocalPlayer class_7465 = SaveOnCommand.player;
            class_7465.method_6019((InteractionHand)itemStackUtil4);
        }
    }

    @Subscribe
    private void setEventEntityAdd(EventEntity$Add object) {
        block6: {
            Object object2;
            BlockPos class_23382;
            Object object3;
            block7: {
                Arrow class_16672;
                Entity class_12972;
                int[] nArray;
                block5: {
                    Entity class_12973;
                    long l = longValue ^ 0x7ABE9F0E4EBL;
                    nArray = AutoTotem.getIntArray_18();
                    ItemStackUtil4 itemStackUtil4 = object4;
                    Object object4 = object;
                    object = itemStackUtil4;
                    Object object5 = object4;
                    class_12972 = class_12973 = ((EventEntity)object5).getEntity();
                    if (nArray != null) break block5;
                    if (!(class_12972 instanceof Arrow)) break block6;
                    class_12972 = class_12973;
                }
                if (!(((Projectile)(class_16672 = (object4 = (Arrow)class_12972))).method_24921() instanceof LocalPlayer)) break block6;
                object3 = object;
                if (nArray != null) break block7;
                Object object6 = object3;
                if (((ItemStackUtil4)object6).MobEffectInstance == null) break block6;
                object3 = object;
            }
            Map<Arrow, Pair<BlockPos, MobEffectInstance>> map = ((ItemStackUtil4)object3).map_1;
            if (PlayerUtils.getInput().hasHorizontalInput()) {
                class_23382 = BlockPos.ZERO;
                object2 = object;
            } else {
                class_23382 = PlayerUtils.getEyeBlockPos();
                object2 = object;
            }
            Object object7 = object2;
            map.put((Arrow)object4, (Pair<BlockPos, MobEffectInstance>)Pair.of((Object)class_23382, (Object)((ItemStackUtil4)object7).MobEffectInstance));
            Object var19_9 = null;
            Object object8 = object;
            ((ItemStackUtil4)object8).MobEffectInstance = var19_9;
        }
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x3C4979BBD5CCL;
        this.doVoid_762();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private Player getclass_1657() {
        block19: {
            block20: {
                block18: {
                    block15: {
                        block17: {
                            block16: {
                                var1_1 = ItemStackUtil4.longValue ^ 22952075986629L;
                                var3_2 = AutoTotem.getIntArray_18();
                                var4_3 = this;
                                v0 = (Boolean)var4_3.booleanSetting.getValue();
                                if (var3_2 != null) break block15;
                                if (!v0) break block16;
                                var6_4 = Globals.Minecraft;
                                var9_5 = var6_4.player;
                                var13_6 = net.minecraft.world.item.Items.BOW;
                                var12_7 = ((LivingEntity)var9_5).method_6030();
                                v0 = var12_7.method_31574(var13_6);
                                if (var3_2 != null) break block15;
                                if (!v0) break block16;
                                var16_8 = DrawModeUtil.drawModeUtil;
                                v1 = var5_9 = var16_8.getclass_1309();
                                if (var3_2 == null) {
                                    if (v1 instanceof Player) {
                                        this = (Player)var5_9;
                                        return this;
                                    }
                                    var19_10 = DrawModeUtil.drawModeUtil;
                                    v1 = var19_10.getclass_1309();
                                }
                                if (v1 != null) {
                                    return null;
                                }
                                var22_11 = Globals.Minecraft;
                                3664817994089015172L ^ var1_1;
                                var27_12 = 150;
                                var26_13 = 2 & 5;
                                var25_14 = var22_11.player;
                                this = Vec3Util2.calcListHitResultData_2((LivingEntity)var25_14, var26_13, var27_12);
                                v2 /* !! */  = this;
                                if (var3_2 != null) break block17;
                                if (v2 /* !! */  == null) break block16;
                                this = this.getclass_239();
                                v0 = this instanceof EntityHitResult;
                                if (var3_2 == null) {
                                    if (v0) {
                                        var5_9 = (EntityHitResult)this;
                                        var30_15 = var5_9;
                                        this = var30_15.method_17782();
                                        v0 = this instanceof Player;
                                        if (var3_2 == null) {
                                            if (v0) {
                                                return (Player)this;
                                            } else {
                                                ** GOTO lbl53
                                            }
                                        } else {
                                            ** GOTO lbl52
                                        }
                                    } else {
                                        ** GOTO lbl51
                                    }
                                }
                                break block15;
lbl51:
                                // 2 sources

                                break block16;
lbl52:
                                // 2 sources

                                break block15;
                            }
                            v2 /* !! */  = var4_3.booleanSetting_1.getValue();
                        }
                        v0 = (Boolean)v2 /* !! */ ;
                    }
                    if (var3_2 != null) break block18;
                    if (!v0) break block19;
                    v3 = Globals.Minecraft;
                    if (var3_2 != null) break block20;
                    v0 = v3.gameMode.method_2920().method_8388();
                }
                if (!v0) break block19;
                v3 = Globals.Minecraft;
            }
            var33_16 = v3;
            return var33_16.player;
        }
        return null;
    }

    @Subscribe
    private void setEventPayload7(EventPayload7 object) {
        block2: {
            boolean bl;
            block1: {
                long l = longValue ^ 0x50F3CEA397D3L;
                int[] nArray = AutoTotem.getIntArray_18();
                ItemStackUtil4 itemStackUtil4 = object2;
                Object object2 = object;
                object = itemStackUtil4;
                bl = ((ItemStackUtil4)object).boolValue_1;
                if (nArray != null) break block1;
                if (!bl) break block2;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                Item class_17922 = net.minecraft.world.item.Items.BOW;
                ItemStack class_17992 = ((LivingEntity)class_7462).method_6030();
                bl = class_17992.method_31574(class_17922);
            }
            if (bl) {
                ((EventCancellable)object2).setCancelled((3 & 5) != 0);
            }
        }
    }

    private boolean calcBool_105(Player class_16572, Holder<MobEffect> class_68802) {
        block16: {
            Map<MobEffect, IntObjectPair<Timer>> map;
            boolean bl;
            ItemStackUtil4 itemStackUtil4;
            block15: {
                Object object;
                Map<MobEffect, IntObjectPair<Timer>> map2;
                int[] nArray;
                block13: {
                    block14: {
                        block12: {
                            block11: {
                                long l = longValue ^ 0x78C8199D2517L;
                                nArray = AutoTotem.getIntArray_18();
                                itemStackUtil4 = this;
                                Object object2 = class_16572;
                                if (nArray == null) {
                                    if (object2 instanceof LocalPlayer) {
                                        Minecraft class_3102 = Globals.Minecraft;
                                        Holder<MobEffect> class_68803 = class_68802;
                                        LocalPlayer class_7462 = class_3102.player;
                                        return ((LivingEntity)class_7462).method_6059(class_68803);
                                    }
                                    object2 = itemStackUtil4.map.get(class_16572);
                                }
                                map2 = this = (Map)object2;
                                if (nArray != null) break block11;
                                if (map2 == null) break block12;
                                map2 = this;
                            }
                            object = class_68802.value();
                            if (nArray != null) break block13;
                            if (map2.containsKey(object)) break block14;
                        }
                        return false;
                    }
                    map2 = this;
                    object = class_68802.value();
                }
                IntObjectPair intObjectPair = (IntObjectPair)map2.get(object);
                int n = intObjectPair.leftInt();
                bl = ((Timer)intObjectPair.right()).ticksPassed(n);
                if (nArray != null) break block15;
                if (!bl) {
                    return (3 & 5) != 0;
                }
                Map<MobEffect, IntObjectPair<Timer>> map3 = this;
                map = map3;
                map3.remove(class_68802.value());
                if (nArray != null) break block16;
                bl = map.isEmpty();
            }
            ItemStackUtil4 itemStackUtil42 = itemStackUtil4;
            if (bl) {
                itemStackUtil42.map.remove(class_16572);
            } else {
                map = itemStackUtil42.map.put(class_16572, this);
            }
        }
        return false;
    }

    private boolean calcBool_106(Player class_16572) {
        int n;
        block17: {
            int n2;
            int n3;
            int[] nArray;
            int n4;
            Predicate predicate;
            ItemStackUtil4 itemStackUtil4;
            long l;
            block18: {
                block19: {
                    int n5;
                    block20: {
                        block21: {
                            block25: {
                                block24: {
                                    block23: {
                                        int n6;
                                        block22: {
                                            l = longValue ^ 0x5FDE3F06819BL;
                                            itemStackUtil4 = this;
                                            itemStackUtil4.map_1.entrySet().removeIf(entry -> {
                                                long l = longValue ^ 0x2717B7180879L;
                                                Map.Entry entry2 = entry;
                                                entry = (Arrow)entry2.getKey();
                                                int[] nArray = AutoTotem.getIntArray_18();
                                                BlockPos class_23382 = (BlockPos)((Pair)entry2.getValue()).left();
                                                boolean bl = ((IMixinAbstractArrow)((Object)entry)).rh_invokeIsInGround();
                                                if (nArray == null) {
                                                    if (!bl) {
                                                        Map.Entry entry3 = entry;
                                                        bl = ((Entity)entry3).method_31481();
                                                        if (nArray != null) return bl;
                                                        if (!bl) return false;
                                                    }
                                                    bl = class_23382.equals((Object)PlayerUtils.getEyeBlockPos());
                                                }
                                                if (nArray != null) return bl;
                                                if (bl) return false;
                                                return (2 ^ 3) != 0;
                                            });
                                            ProjectileWeaponItem class_18112 = (ProjectileWeaponItem)net.minecraft.world.item.Items.BOW;
                                            Predicate predicate2 = class_18112.method_20310();
                                            ProjectileWeaponItem class_18113 = (ProjectileWeaponItem)net.minecraft.world.item.Items.BOW;
                                            predicate = class_18113.method_19268();
                                            long cfr_ignored_0 = 0x6DC9E5CE5E83042FL ^ l;
                                            n4 = -999;
                                            nArray = AutoTotem.getIntArray_18();
                                            Minecraft class_3102 = Globals.Minecraft;
                                            LocalPlayer class_7462 = class_3102.player;
                                            n3 = predicate2.test(((LivingEntity)class_7462).method_6079());
                                            if (nArray == null) {
                                                if (n3 != 0) {
                                                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                                                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                                    Player class_16573 = class_16572;
                                                    ItemStack class_17992 = ((LivingEntity)ChatTypeDecoration).method_6079();
                                                    ItemStackUtil4 itemStackUtil42 = itemStackUtil4;
                                                    int n7 = itemStackUtil42.calcBool_107(class_17992, class_16573);
                                                    if (nArray == null) {
                                                        if (n7 != 0) {
                                                            return 5 >> 2;
                                                        }
                                                        long cfr_ignored_1 = 0x1314178A8530CE2BL ^ l;
                                                        n7 = 45;
                                                    }
                                                    n4 = n7;
                                                }
                                                Minecraft SaveAllCommand = Globals.Minecraft;
                                                LocalPlayer class_7464 = SaveAllCommand.player;
                                                n3 = predicate2.test(((LivingEntity)class_7464).method_6047());
                                            }
                                            if (nArray != null) break block18;
                                            if (n3 == 0) break block19;
                                            Minecraft class_3105 = Globals.Minecraft;
                                            LocalPlayer class_7465 = class_3105.player;
                                            Player class_16574 = class_16572;
                                            ItemStack class_17993 = ((LivingEntity)class_7465).method_6047();
                                            ItemStackUtil4 itemStackUtil43 = itemStackUtil4;
                                            n5 = itemStackUtil43.calcBool_107(class_17993, class_16574);
                                            if (nArray != null) break block20;
                                            if (n5 == 0) break block21;
                                            n6 = n4;
                                            long cfr_ignored_2 = 0x3FB9714945B05EABL ^ l;
                                            int n8 = -999;
                                            if (nArray != null) break block22;
                                            if (n6 != n8) break block23;
                                            int n6 = 2 ^ 3;
                                            n6 = n6;
                                            n6 = n9;
                                        }
                                        return n6 != 0;
                                    }
                                    ItemStackUtil4 itemStackUtil42 = itemStackUtil4;
                                    if (nArray != null) break block24;
                                    if (itemStackUtil42.intObjectPair != null) break block25;
                                    itemStackUtil42 = itemStackUtil4;
                                }
                                Minecraft SaveOffCommand = Globals.Minecraft;
                                LocalPlayer class_7466 = SaveOffCommand.player;
                                int n10 = n4;
                                Slot class_17352 = ((Player)class_7466).inventoryMenu.method_7611(n10);
                                itemStackUtil42.intObjectPair = IntObjectPair.of((int)n10, (Object)class_17352.method_7677());
                            }
                            InventoryUtils.swapSlots(n4, InventoryUtils.getSelectedHotbarSlot());
                            return 5 >> 2;
                        }
                        long cfr_ignored_3 = 0x6E253062FA6EFACDL ^ l;
                        n5 = InventoryUtils.getSelectedHotbarSlot() + 36;
                    }
                    n4 = n5;
                }
                n3 = 0;
            }
            n = n2 = n3;
            while (true) {
                block26: {
                    int n11;
                    block27: {
                        block28: {
                            block32: {
                                block31: {
                                    block30: {
                                        int n12;
                                        block29: {
                                            Minecraft SaveOnCommand = Globals.Minecraft;
                                            LocalPlayer class_7467 = SaveOnCommand.player;
                                            if (n >= ((Player)class_7467).method_31548().method_5439()) break;
                                            Minecraft NetherFortressStructure = Globals.Minecraft;
                                            LocalPlayer class_7468 = NetherFortressStructure.player;
                                            int n13 = n2;
                                            Inventory class_16612 = ((Player)class_7468).method_31548();
                                            ItemStack class_17994 = class_16612.method_5438(n13);
                                            n = predicate.test(class_17994);
                                            if (nArray != null) break block17;
                                            if (nArray != null) continue;
                                            if (n == 0) break block26;
                                            Player class_16575 = class_16572;
                                            ItemStack class_17995 = class_17994;
                                            ItemStackUtil4 itemStackUtil45 = itemStackUtil4;
                                            n11 = itemStackUtil45.calcBool_107(class_17995, class_16575);
                                            if (nArray != null) break block27;
                                            if (n11 == 0) break block28;
                                            n12 = n4;
                                            long cfr_ignored_4 = 0x3FB9714945B05EABL ^ l;
                                            int n14 = -999;
                                            if (nArray != null) break block29;
                                            if (n12 != n14) break block30;
                                            int n12 = 3 >> 1;
                                            n12 = n12;
                                            n12 = n15;
                                        }
                                        return n12 != 0;
                                    }
                                    ItemStackUtil4 itemStackUtil43 = itemStackUtil4;
                                    if (nArray != null) break block31;
                                    if (itemStackUtil43.intObjectPair != null) break block32;
                                    itemStackUtil43 = itemStackUtil4;
                                }
                                Minecraft class_3109 = Globals.Minecraft;
                                LocalPlayer class_74610 = class_3109.player;
                                int n16 = n4;
                                Slot class_17353 = ((Player)class_74610).inventoryMenu.method_7611(n16);
                                itemStackUtil43.intObjectPair = IntObjectPair.of((int)n16, (Object)class_17353.method_7677());
                            }
                            InventoryUtils.swapSlots(n4, n2);
                            return 3 >> 1;
                        }
                        n11 = InventoryUtils.hotbarToInvSlot(n2);
                    }
                    n4 = n11;
                }
                n = ++n2;
            }
            n = 0;
        }
        return n != 0;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(stage=Stage.POST, priority=-100)
    private void setEventPlayerUpdate(EventPlayerUpdate var1_2) {
        block72: {
            block70: {
                block71: {
                    block64: {
                        block65: {
                            block68: {
                                block69: {
                                    block66: {
                                        block67: {
                                            block60: {
                                                block61: {
                                                    block63: {
                                                        block62: {
                                                            block58: {
                                                                block59: {
                                                                    block56: {
                                                                        block57: {
                                                                            block55: {
                                                                                block54: {
                                                                                    block49: {
                                                                                        block50: {
                                                                                            block53: {
                                                                                                block52: {
                                                                                                    block51: {
                                                                                                        block47: {
                                                                                                            block48: {
                                                                                                                block46: {
                                                                                                                    block45: {
                                                                                                                        var2_5 = ItemStackUtil4.longValue ^ 16963151964739L;
                                                                                                                        var4_6 = AutoTotem.getIntArray_18();
                                                                                                                        v0 = var5_7 = this;
                                                                                                                        v1 = v0.timer.ticksPassed((Integer)v0.numberSetting.getValue());
                                                                                                                        if (var4_6 == null) {
                                                                                                                            if (v1 == 0) {
                                                                                                                                return;
                                                                                                                            }
                                                                                                                            v1 = AutoTotem.autoTotem.isEnabled_1070();
                                                                                                                        }
                                                                                                                        if (var4_6 != null) break block45;
                                                                                                                        if (v1 != 0) break block46;
                                                                                                                        v1 = AutoSurround.autoSurround.isEnabled_1271();
                                                                                                                    }
                                                                                                                    if (var4_6 != null) break block47;
                                                                                                                    if (v1 == 0) break block48;
                                                                                                                }
                                                                                                                var5_7.intValue = -1;
                                                                                                                var5_7.doVoid_762();
                                                                                                                var5_7.boolValue = 3 >> 2;
                                                                                                                return;
                                                                                                            }
                                                                                                            v1 = var5_7.boolValue_1;
                                                                                                        }
                                                                                                        if (var4_6 != null) break block49;
                                                                                                        if (v1 != 0) break block50;
                                                                                                        v1 = var5_7.intValue;
                                                                                                        if (var4_6 == null) {
                                                                                                            if (v1 != -1) {
                                                                                                                InventoryUtils.setHotbarSlot(var5_7.intValue);
                                                                                                                var5_7.intValue = -1;
                                                                                                            }
                                                                                                            var6_8 = Globals.Minecraft;
                                                                                                            var9_9 = var6_8.player;
                                                                                                            var13_10 = net.minecraft.world.item.Items.BOW;
                                                                                                            var12_11 = ((LivingEntity)var9_9).method_6030();
                                                                                                            v1 = (int)var12_11.method_31574(var13_10);
                                                                                                        }
                                                                                                        if (var4_6 != null) break block49;
                                                                                                        if (v1 != 0) break block50;
                                                                                                        v1 = (int)var5_7.boolValue;
                                                                                                        if (var4_6 != null) break block49;
                                                                                                        if (v1 != 0) break block50;
                                                                                                        v2 = var5_7;
                                                                                                        if (var4_6 != null) break block51;
                                                                                                        if (v2.intObjectPair == null) break block50;
                                                                                                        v2 = var5_7;
                                                                                                    }
                                                                                                    var1_3 = v2.intObjectPair.leftInt();
                                                                                                    v3 = var0_1 = InventoryUtils.findItem((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onPostPlayerUpdate$1(net.minecraft.world.item.ItemStack ), (Lnet/minecraft/ItemStack;)Z)((ItemStackUtil4)v2), 3 >> 2, 5 >> 2);
                                                                                                    v4 = -1;
                                                                                                    if (var4_6 != null) break block52;
                                                                                                    if (v3 == v4) break block53;
                                                                                                    v3 = var0_1;
                                                                                                    v4 = InventoryUtils.invToHotbarSlot(var1_3);
                                                                                                }
                                                                                                InventoryUtils.swapSlots(v3, v4);
                                                                                            }
                                                                                            var5_7.intObjectPair = null;
                                                                                        }
                                                                                        var18_12 = 3 & 5;
                                                                                        var17_13 = var18_12;
                                                                                        var16_14 = net.minecraft.world.item.Items.BOW;
                                                                                        v1 = InventoryUtils.findItem(var16_14, var17_13, var18_12);
                                                                                    }
                                                                                    v5 = var1_4 = v1;
                                                                                    5921815732432489663L ^ var2_5;
                                                                                    v6 = 36;
                                                                                    if (var4_6 != null) break block54;
                                                                                    if (v5 >= v6) break block55;
                                                                                    v5 = 2;
                                                                                    v6 = 5;
                                                                                }
                                                                                var5_7.doVoid_762();
                                                                                var5_7.boolValue = v5 & v6;
                                                                                return;
                                                                            }
                                                                            var21_15 = var5_7;
                                                                            this = var21_15.getclass_1657();
                                                                            v7 /* !! */  = this;
                                                                            if (var4_6 == null) {
                                                                                if (v7 /* !! */  == null) {
                                                                                    var5_7.doVoid_762();
                                                                                    var5_7.boolValue = 3 & 4;
                                                                                    return;
                                                                                }
                                                                                v7 /* !! */  = this;
                                                                            }
                                                                            v8 = v7 /* !! */  instanceof LocalPlayer;
                                                                            if (var4_6 != null) break block56;
                                                                            if (!v8) break block57;
                                                                            v8 = (Boolean)var5_7.booleanSetting_3.getValue();
                                                                            if (var4_6 != null) break block58;
                                                                            if (v8) break block59;
                                                                            v8 = ((IKey)var5_7.bindSetting.getValue()).isKeyDown();
                                                                            if (var4_6 != null) break block58;
                                                                            if (v8) break block59;
                                                                            v8 = var5_7.boolValue;
                                                                            if (var4_6 != null) break block58;
                                                                            if (!v8) {
                                                                                return;
                                                                            }
                                                                            break block59;
                                                                        }
                                                                        var24_16 = Globals.Minecraft;
                                                                        var27_17 = var24_16.player;
                                                                        var31_18 = net.minecraft.world.item.Items.BOW;
                                                                        var30_19 = ((LivingEntity)var27_17).method_6030();
                                                                        v8 = var30_19.method_31574(var31_18);
                                                                    }
                                                                    if (var4_6 == null) {
                                                                        if (!v8) {
                                                                            return;
                                                                        } else {
                                                                            ** GOTO lbl134
                                                                        }
                                                                    }
                                                                    break block58;
                                                                }
                                                                var35_20 = this;
                                                                var34_21 = var5_7;
                                                                v8 = var34_21.calcBool_106((Player)var35_20);
                                                            }
                                                            if (var4_6 != null) break block60;
                                                            if (v8) break block61;
                                                            v9 = var5_7;
                                                            v10 = v9;
                                                            v9.doVoid_762();
                                                            if (var4_6 != null) break block62;
                                                            if (!v10.map_1.isEmpty()) break block63;
                                                            v10 = var5_7;
                                                        }
                                                        v10.boolValue = 5 >> 3;
                                                    }
                                                    return;
                                                }
                                                v8 = var5_7.boolValue = this instanceof LocalPlayer;
                                            }
                                            if (var4_6 == null) {
                                                if (!v8) {
                                                    return;
                                                }
                                                v8 = var5_7.boolValue_1;
                                            }
                                            if (var4_6 != null) break block64;
                                            if (!v8) break block65;
                                            v11 = var5_7;
                                            if (var4_6 != null) break block66;
                                            if (v11.InteractionHand == null) break block67;
                                            var38_22 = Globals.Minecraft;
                                            var42_23 = var5_7.InteractionHand;
                                            var41_24 = var38_22.player;
                                            var46_25 = net.minecraft.world.item.Items.BOW;
                                            var45_26 = ((LivingEntity)var41_24).method_5998(var42_23);
                                            v8 = var45_26.method_31574(var46_25);
                                            if (var4_6 != null) break block68;
                                            if (v8) break block69;
                                        }
                                        v11 = var5_7;
                                    }
                                    var5_7.doVoid_762();
                                    v11.boolValue = 3 ^ 3;
                                    return;
                                }
                                v8 = var5_7.calcBool_104(5 >> 3);
                            }
                            if (var4_6 != null) break block70;
                            if (v8) {
                                var5_7.doVoid_761();
                                return;
                            }
                            break block71;
                        }
                        var49_27 = Globals.Minecraft;
                        var52_28 = var49_27.player;
                        v8 = var52_28.method_6115();
                    }
                    if (var4_6 == null) {
                        if (v8) {
                            return;
                        } else {
                            ** GOTO lbl198
                        }
                    }
                    break block70;
                }
                v12 = var5_7;
                if (var4_6 != null) break block72;
                v8 = (Boolean)v12.booleanSetting_2.getValue();
            }
            if (!v8 && PlayerUtils.getInput().hasHorizontalInput()) {
                return;
            }
            v12 = var5_7;
        }
        6204645281758446674L ^ var2_5;
        8028157406895197944L ^ var2_5;
        v12.doInt_10(var1_4 % 9, var1_4 < 45 ? net.minecraft.world.InteractionHand.MAIN_HAND : net.minecraft.world.InteractionHand.OFF_HAND);
    }

    @Subscribe
    private void setEventUpdate(EventUpdate eventUpdate) {
        int[] nArray;
        block7: {
            block6: {
                boolean bl;
                block5: {
                    long l = longValue ^ 0x781C5988A191L;
                    nArray = AutoTotem.getIntArray_18();
                    ItemStackUtil4 itemStackUtil4 = itemStackUtil4;
                    bl = itemStackUtil4.boolValue_1;
                    if (nArray != null) break block5;
                    if (!bl) break block6;
                    bl = itemStackUtil4.calcBool_104(4 ^ 5);
                }
                if (bl) break block7;
            }
            return;
        }
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        float f = ((Entity)class_7462).method_36454();
        float f2 = -90.0f;
        if (nArray == null) {
            if (PlayerUtils.getInput().hasHorizontalInput()) {
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                ItemStackUtil4 itemStackUtil4 = ((Entity)ChatTypeDecoration).method_18798();
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer class_7464 = SaveAllCommand.player;
                Minecraft class_3105 = Globals.Minecraft;
                LocalPlayer class_7465 = class_3105.player;
                Minecraft SaveOffCommand = Globals.Minecraft;
                LocalPlayer class_7466 = SaveOffCommand.player;
                f = RotationUtils.getRotations(new Vec3(((Entity)class_7464).method_23317() + ((Vec3)itemStackUtil4).x, ((Entity)class_7465).method_23318(), ((Entity)class_7466).method_23321() + ((Vec3)itemStackUtil4).z))[5 >> 3];
                f2 = -60.0f;
            }
            RusherHackAPI.getRotationManager().updateRotation(f, f2);
        }
    }

    /*
     * Exception decompiling
     */
    private boolean calcBool_107(ItemStack var1_1, Player var2_2) {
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

    private void doVoid_761() {
        block5: {
            Minecraft class_3102;
            ItemStackUtil4 itemStackUtil4;
            block6: {
                boolean bl;
                block4: {
                    long l = longValue ^ 0x16033C99DD9L;
                    int[] nArray = AutoTotem.getIntArray_18();
                    itemStackUtil4 = itemStackUtil42;
                    if (!itemStackUtil4.boolValue_1) {
                        return;
                    }
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer class_7462 = MonsterRoomFeature.player;
                    ItemStackUtil4 itemStackUtil42 = ((LivingEntity)class_7462).method_6030();
                    Item class_17922 = net.minecraft.world.item.Items.BOW;
                    ItemStack class_17992 = itemStackUtil42;
                    bl = class_17992.method_31574(class_17922);
                    if (nArray != null) break block4;
                    if (!bl) break block5;
                    class_3102 = Globals.Minecraft;
                    if (nArray != null) break block6;
                    Minecraft SaveAllCommand = class_3102;
                    ItemStackUtil4 itemStackUtil43 = itemStackUtil42;
                    Item class_17923 = ((ItemStack)itemStackUtil43).method_7909();
                    LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                    bl = ((LivingEntity)ChatTypeDecoration).method_24518(class_17923);
                }
                if (!bl) break block5;
                class_3102 = Globals.Minecraft;
            }
            Minecraft class_3105 = Globals.Minecraft;
            LocalPlayer class_7464 = class_3105.player;
            MultiPlayerGameMode class_6362 = class_3102.gameMode;
            class_6362.method_2897((Player)class_7464);
            itemStackUtil4.timer.reset();
        }
        itemStackUtil4.boolValue_1 = 5 >> 3;
        itemStackUtil4.InteractionHand = null;
    }

    private void doVoid_762() {
        block4: {
            ItemStackUtil4 itemStackUtil4;
            block6: {
                block5: {
                    long l = longValue ^ 0x642D4BB6A146L;
                    int[] nArray = AutoTotem.getIntArray_18();
                    if (nArray != null) break block4;
                    Minecraft class_3102 = Globals.Minecraft;
                    if (class_3102.player == null) break block5;
                    itemStackUtil4 = this;
                    if (nArray != null) break block6;
                    if (itemStackUtil4.intValue != -1) {
                        InventoryUtils.setHotbarSlot(this.intValue);
                    }
                }
                itemStackUtil4 = this;
            }
            ItemStackUtil4 itemStackUtil42 = this;
            this.boolValue_1 = 3 >> 2;
            itemStackUtil42.InteractionHand = null;
            itemStackUtil42.intValue = -1;
            Object var8_4 = null;
            ItemStackUtil4 itemStackUtil43 = itemStackUtil4;
            itemStackUtil43.MobEffectInstance = var8_4;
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
                        ItemStackUtil4.longValue = VectorUtil.calcUtil3_2(-5810895467639691522L, 5416929078816961367L, MethodHandles.lookup().lookupClass()).calcLong_10(84656575798992L);
                        ItemStackUtil4.listOfObject = new Object[258];
                        ItemStackUtil4.listOfString_2 = new String[258];
                        ItemStackUtil4.doVoid_763();
                        ItemStackUtil4.map_2 = new HashMap<K, V>(13);
                        var11 = ItemStackUtil4.longValue ^ 94589445274885L;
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
                        var20_3 = new String[8];
                        var18_4 = 0;
                        var17_5 = "\u00c3Eu3\u00fd aa\u0014\u008cA\u00a3^\u00e6\u00fc\u00dc\u008c[9f\u00f2\u009e\u0088\u00f3.\u00c9\u001e$y\u00d9\u00e1h \u0090:\u0088V\u00e7]a\u00b7/\u0084\u0097\u00fe\u00e8\u00bfI\u00e7\u00d5\u000f>\u0081\u00e6\u00c5\u0016bn\u0095\u00e2U\u00bc\u0093\u0091\u00fd\u0010Y\u00d6\u00a2\u00d5\u0090MI\r7d-}\u0013V\u00a2\u00b2 n\u00b1\u0011\u009fV\u00d2\u00f8a\f\u009f\u00fa\u0002\u00dd\rA\u00da\u00f1\u0099J\u00e4\u0088\u00e3\u00ae\u008f\u009c\u00db\u00ba\u0014\u00db\u00e5\u00cbhP3\u0089\u00f4_\u00f0ji\u0093\u00922J\u0087\u00e7J\u00ec\u00cd\u001f\u00e1\u00d5\u00a1\u00d7\u001cG\u0099\u00fc9\u00a8\u0081S\u0013DW\u0019\u0001\u001a\u00c3\u009c54)\u00a8\"\u0002z\u0085s\u0005y\u00fa(\u000f_\u00b1\u00daJM2\u00c6\u0090Rt\u00c1E\u00d4w\u00f4c\u00c1\u009b\u00f2\u0018\u00ba\u009b\u00a0\u00f5\u001fDj<e\u0010\u00ef3\u0088\r\u001c\u00ec\u00b4\u00b7\u001ary\u00a7;|\u00ca\u00a4";
                        var19_6 = "\u00c3Eu3\u00fd aa\u0014\u008cA\u00a3^\u00e6\u00fc\u00dc\u008c[9f\u00f2\u009e\u0088\u00f3.\u00c9\u001e$y\u00d9\u00e1h \u0090:\u0088V\u00e7]a\u00b7/\u0084\u0097\u00fe\u00e8\u00bfI\u00e7\u00d5\u000f>\u0081\u00e6\u00c5\u0016bn\u0095\u00e2U\u00bc\u0093\u0091\u00fd\u0010Y\u00d6\u00a2\u00d5\u0090MI\r7d-}\u0013V\u00a2\u00b2 n\u00b1\u0011\u009fV\u00d2\u00f8a\f\u009f\u00fa\u0002\u00dd\rA\u00da\u00f1\u0099J\u00e4\u0088\u00e3\u00ae\u008f\u009c\u00db\u00ba\u0014\u00db\u00e5\u00cbhP3\u0089\u00f4_\u00f0ji\u0093\u00922J\u0087\u00e7J\u00ec\u00cd\u001f\u00e1\u00d5\u00a1\u00d7\u001cG\u0099\u00fc9\u00a8\u0081S\u0013DW\u0019\u0001\u001a\u00c3\u009c54)\u00a8\"\u0002z\u0085s\u0005y\u00fa(\u000f_\u00b1\u00daJM2\u00c6\u0090Rt\u00c1E\u00d4w\u00f4c\u00c1\u009b\u00f2\u0018\u00ba\u009b\u00a0\u00f5\u001fDj<e\u0010\u00ef3\u0088\r\u001c\u00ec\u00b4\u00b7\u001ary\u00a7;|\u00ca\u00a4".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = ItemStackUtil4.calcString_710(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0085\u00c2\u00114^\u0010\u00a83,3\u0000\u00e5:\u00d7\u00f6;\u0010\u0089e>\u00c4\u0015\u00bf\u0003e\u009be\u0085\u008d\u0005\u0011\u00f7k";
                            var19_6 = "\u0085\u00c2\u00114^\u0010\u00a83,3\u0000\u00e5:\u00d7\u00f6;\u0010\u0089e>\u00c4\u0015\u00bf\u0003e\u009be\u0085\u008d\u0005\u0011\u00f7k".length();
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
                            var20_3[var18_4++] = ItemStackUtil4.calcString_710(var21_9).intern();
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
                ItemStackUtil4.listOfString = var20_3;
                ItemStackUtil4.listOfString_1 = new String[8];
                ItemStackUtil4.map_3 = new HashMap<K, V>(13);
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
                var4_14 = "\u00b1j\u0088\u00f7\u0085\u008e\u00bb\u009a_\u00d0^DE\u00ed]\b\u00b8]\u00dc\u0004\u00f9j4\u00d4\u000b\u00aa\u00b36\u00bf\u0012\u0007\u0087B\u00ec\u00f6\u00c4\u008a\u00fa\u00a9x\u00c8P(#\u0001,a\u00b0\u00f2\"4 \u00f4\u00f8\u000e\u0088";
                var5_15 = "\u00b1j\u0088\u00f7\u0085\u008e\u00bb\u009a_\u00d0^DE\u00ed]\b\u00b8]\u00dc\u0004\u00f9j4\u00d4\u000b\u00aa\u00b36\u00bf\u0012\u0007\u0087B\u00ec\u00f6\u00c4\u008a\u00fa\u00a9x\u00c8P(#\u0001,a\u00b0\u00f2\"4 \u00f4\u00f8\u000e\u0088".length();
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
                    var4_14 = "9o\u00d9\u00b9\u00bd\u0002\u00dbFiC\u0002\u0003\u00a1C\u00b5\u00e2";
                    var5_15 = "9o\u00d9\u00b9\u00bd\u0002\u00dbFiC\u0002\u0003\u00a1C\u00b5\u00e2".length();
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
        ItemStackUtil4.listOfLong = var6_12;
        ItemStackUtil4.listOfInteger = new Integer[9];
        ItemStackUtil4.listOfString[2] = "\u00b9nW\u0087\u00d4\u00bbD\u00ca";
        ItemStackUtil4.listOfString[6] = "\u00fe\u00d5l'd $\u0089";
        ItemStackUtil4.listOfString_2[5] = "java/lang/Boolean";
        ItemStackUtil4.listOfString_2[7] = "java/lang/Integer";
        ItemStackUtil4.listOfString_2[17] = "java/lang/Void";
        ItemStackUtil4.listOfString_2[83] = "java/lang/Double";
        ItemStackUtil4.listOfString_2[86] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_360(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_710(byte[] byArray) {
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

    private static String calcString_711(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x275C;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_2.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_2.put(l2, objectArray);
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
            ItemStackUtil4.listOfString_1[n2] = ItemStackUtil4.calcString_710(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_924(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemStackUtil4.calcString_711(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1046(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_921(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3552;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_3.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_3.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            ItemStackUtil4.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_922(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ItemStackUtil4.calcInt_921(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1047(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_923(long l, long l2) {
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
            case 0 -> 59;
            case 1 -> 14;
            case 2 -> 15;
            case 3 -> 56;
            case 4 -> 33;
            case 5 -> 12;
            case 6 -> 53;
            case 7 -> 18;
            case 8 -> 16;
            case 9 -> 34;
            case 10 -> 35;
            case 11 -> 46;
            case 12 -> 22;
            case 13 -> 32;
            case 14 -> 1;
            case 15 -> 20;
            case 16 -> 55;
            case 17 -> 3;
            case 18 -> 60;
            case 19 -> 2;
            case 20 -> 51;
            case 21 -> 54;
            case 22 -> 21;
            case 23 -> 24;
            case 24 -> 40;
            case 25 -> 4;
            case 26 -> 41;
            case 27 -> 39;
            case 28 -> 58;
            case 29 -> 9;
            case 30 -> 63;
            case 31 -> 61;
            case 32 -> 44;
            case 33 -> 50;
            case 34 -> 19;
            case 35 -> 17;
            case 36 -> 26;
            case 37 -> 43;
            case 38 -> 25;
            case 39 -> 11;
            case 40 -> 6;
            case 41 -> 47;
            case 42 -> 8;
            case 43 -> 27;
            case 44 -> 38;
            case 45 -> 30;
            case 46 -> 45;
            case 47 -> 13;
            case 48 -> 0;
            case 49 -> 42;
            case 50 -> 5;
            case 51 -> 49;
            case 52 -> 48;
            case 53 -> 31;
            case 54 -> 62;
            case 55 -> 29;
            case 56 -> 23;
            case 57 -> 28;
            case 58 -> 52;
            case 59 -> 7;
            case 60 -> 36;
            case 61 -> 37;
            case 62 -> 57;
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
        ItemStackUtil4.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_763() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "'0ix\u000e=;*k$\u0014)+) 5\u0010!-,zx\u0015%8. \u03d9";
        objectArray[1] = "\u0018\u0013^(W(\u0018\u0013It['\u0002XIj[2\u0005)\u001b3\u000b";
        objectArray[2] = "U.f0#\u001aU.ql/\u0015Oeqr/\u0000H\u0014$&vC";
        objectArray[3] = " \u001a\u0001\u0012qQ+\u0015\u0010]\u0010_ \u001e\u0014\u0007";
        objectArray[4] = "k\u0019)Y\r\u001eu\u00113\u0016n\nq";
        objectArray[5] = Boolean.TYPE;
        ItemStackUtil4.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "5D\u0015\u001a%C)^\u0017F?W9]\\W8D?\u0018\u0007@>Z)\u0018&]:S(";
        objectArray[7] = Integer.TYPE;
        ItemStackUtil4.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = "+t\u000b \u0010%+t\u001c|\u001c*1?\u001cb\u001c?6NL?M";
        objectArray[9] = "\u00102cr \u000f\u00102t.,\u0000\nyt0,\u0015\r\b h{";
        objectArray[10] = "\u0013M\u0002'q)\u0017P\u00026l)T_M!k5\u000eP@|v.\u000eJ\u0002\u001bq45[F7|4*XE ";
        objectArray[11] = "X5\u0012>g>D/\u0010b}*T,[sy\"R)\u0001>|&G+[\u01bd";
        objectArray[12] = "]L";
        objectArray[13] = "21/c\u00075.+-?\u001d!>(f.\u0019)8-<c\u001404m\u000f!\u001a\"</;";
        objectArray[14] = ")=cB]4)=t\u001eQ;3vt\u0000Q.4\u0007&^\u0006e";
        objectArray[15] = "iD\u0013g ju^\u0011;:~e]Z*=mc\u0018\u0016 <{(]\u00110|VMS\r";
        objectArray[16] = " />\u000b?R<5<W%F,6wF!N*3-\u000b,W&s,Q$K<s\u0010K;B!)6W4r;45V";
        objectArray[17] = Void.TYPE;
        ItemStackUtil4.listOfString_2[17] = "java/lang/Void";
        objectArray[18] = "(4d:4l(4sf8c2\u007fsx8v5\u000e!#`<";
        objectArray[19] = "vQ/f\n\njK-:\u0010\u001ezHf+\u0014\u0016|M<f\u0011\u0012iOf\u027a";
        objectArray[20] = "?g\\h}\\?gK4qS%,K*qF\"]\u0019q)\u0007";
        objectArray[21] = "\u000e\u007f\u007fz_~\u0012e}&Ej\u0002f67By\u0004#k1Y\u007f\bc\u007fz~n\u0015yq:J";
        objectArray[22] = "H\u0015Z\u000et{T\u000fXRnoD\f\u0013CjgB\tI\u000eg~NINErzN\tZ\u000eDgI\u0003nErzN\tZ";
        objectArray[23] = "1\u0005A[2\u00141\u0005V\u0007>\u001b+NV\u0019>\u000e,?\u0004CjJ";
        objectArray[24] = "[E.\u0010w^G_,LmJW\\g]jYQ\u0019:[q_]Y.\u0010GD[[,_kxQC=WkL";
        objectArray[25] = "du3y}/oz\"6\u001a-zq\"}!";
        objectArray[26] = "\t~\u0016j$x\u0002q\u0007%H{\fs\u0005jd";
        objectArray[27] = "3oe%\u0016\u0005/ugy\f\u0011?v,h\u000b\u000293qn\u0010\u00045se%*\u00051\u007fgy7\u0015(ike\u0003";
        objectArray[28] = "\u0011\u0001Dl7@\u0011\u0001S0;O\u000bJS.;Z\f;\u0001zj\u001b";
        objectArray[29] = "XH\u0000\r8\u0019DR\u0002Q\"\rTQI@&\u0005RT\u0013\r+\u001c^\u0014\u0012W#\u0000D\u00147O+\u0015RH2W#\u0000D";
        objectArray[30] = "t,4(\u0005Sh66t\u001fGx5}e\u001bO~0'(\u0016Vrp&r\u001eJhp<d\u001dCx* ('Jz'6t>Hk+'";
        objectArray[31] = "O^gtR|QV};\u001a|K\\e|\u0013g\u000bocp\u0018`F^ep";
        objectArray[32] = "\u0006<b-\u007f@\u0006<uqsO\u001cwuosZ\u001b\u0006'5$\u001e";
        objectArray[33] = "Uw3FAkUw$\u001aMdO<$\u0004MqHMvZ\u00155";
        objectArray[34] = "\u001e5@!?t\u0002/B}%`\u0012,\tl!h\u0014)S!,q\u0018iBy(o\u00054\tx\"s\u001d#\tJ;d\u001f3ba9h\u0005>";
        objectArray[35] = "`CUk\u001f8`CB7\u00137z\bB)\u0013\"}y\u0013vAi";
        objectArray[36] = "E\u0018d\u0005\u0004\fA\u0005d\u0014\u0019\f\u0002\n+\u0003\u001e\u0010X\u0005&^:\u0004E\u001e";
        objectArray[37] = "\u000fm\n-L]\u000fm\u001dq@R\u0015&\u001do@G\u0012WO1\u0018\u0007";
        objectArray[38] = "7\"sgHS7\"d;D\\-id%DI*\u00181z\u0013";
        objectArray[39] = "ggS1\fQ{}Qm\u0016Ek~\u001a|\u0011Vm;Qi\u001bJ|;@f\u000eA&PBz\u0010PKtZ|\u001bHdtVs\u001b";
        objectArray[40] = "\u001eYW\u0017H\u000f7`K\rJS-t[\u000e\u0001B*g]K\\D1aQ\u000bH\u000f\u0016pL\u0011FO\".";
        objectArray[41] = "w9#d\u0014Tk#!8\u000e@{ j)\nH}%0d\u0007Qqe\"/\u0007Um9!d\u000bN|>(/Hlw/1&\u0003by?!-\tSa";
        objectArray[42] = "0a[6.\u0005,{Yj4\u0011<x\u0012{0\u0019:}H6=\u00006=Z}=\u0004*aY6?\u001f2~]v8^>a[6\u001e\u001c0pWJ9\u0016:aYv?\u0015";
        objectArray[43] = "!\t2\u000f|\u001b*\u0006#@\u0001\u00039\u0001*\t";
        objectArray[44] = "6Ar\f@C*[pPZW:X;A^_<]a\fSF0\u001dsGSB,Ap\f_Y=FyG\u001c{6W`NW";
        objectArray[45] = "Ep8CB\u0016lI$Y@Jv]4Z\u000b[qN2\u001fV]jH>_B\u0016MY#ELVy\u0007";
        objectArray[46] = "\u00014\u0004lB\u0000\u001d.\u00060X\u0014\r-M!_\u0007\u000bh\u0000-]\u0018\u000f(\u0007lQ\u0007\t3\u000e'^\u0001@\u0015\u00170Y\u001b\t\u0005\u00022D\u0000\u001c#";
        objectArray[47] = "k\u0012d4\u0004\u0004u\u001a~{L\u0004o\u0010f<E\u001f/1}:F\u0014`\u001dA Z\u0001m\u001aw'";
        objectArray[48] = "^\u0017B$LXB\r@xVLR\u000e\u000biQ_TKGcPI\u001f\u000e@s\u0010cD\tIA[T";
        objectArray[49] = "#\u0010}8\u0010s#\u0010jd\u001c|9[jz\u001ci>*8.I.";
        objectArray[50] = "\bv{L,r\u0003yj\u0003Kj\u0007elOn{";
        objectArray[51] = "pbJ8\u0000Xpb]d\fWj)]z\fBmX\u000f$T\u0000";
        objectArray[52] = "\u0011\u0018\u0010\u000f6D\u0011\u0018\u0007S:K\u000bS\u0007M:^\f\"]\u0012h\u0019";
        objectArray[53] = "=>U#Z\r=>B\u007fV\u0002'uBaV\u0017 \u0004\u0018>\u0004U";
        objectArray[54] = "MK&M@7SC<\u0002! MO3X\u001d";
        objectArray[55] = "{\u0004\u001cl(#e\f\u0006#E9}\t\u000fnr?~\u000b";
        objectArray[56] = "?\u0015}\t0)#\u000f\u007fU*=3\f4D.55\tn\t#,9IHR145\u0015RF!7\u00117S";
        objectArray[57] = "!1w3(@=+uo2T-(>~6\\+-d3;E'mcd)A+.>T\bP\"\"dt5[\u0003\"~|=P<";
        objectArray[58] = "Q\u001b\u0000pz\nO\u0013\u001a?\u0018\u0016H\u000e";
        objectArray[59] = "\u007fl\u0007\u001evpad\u001dQ\u0011qp\u007f\u0010\u000b7w";
        objectArray[60] = "ykV@,PgcL\u000fdP}iTHmK=IOOqP~oR";
        objectArray[61] = "\u0018N]\u0019gt\u0018NJEk{\u0002\u0005J[kn\u0005t\u001a\u000e<+";
        objectArray[62] = "g\u001a7\u001cb%{\u00005@x1k\u0003~Q|9m\u0006$\u001cy=x\u0004~S";
        objectArray[63] = "Qf\u0019kQbQf\u000e7]mK-\u000e)]xL\\\\|\u000f?";
        objectArray[64] = "Jq65jgVk4ipsFh\u007fxt{@m%5\u046f";
        objectArray[65] = "\u001c\fJ\u0011?\u0003\u001c\f]M3\f\u0006G]S3\u0019\u00016\f\fk";
        objectArray[66] = "#~eBQW#~r\u001e]X95r\u0000]M>D _\f\u0007";
        objectArray[67] = "`=1`\u0014\u0010|'3<\u000e\u0004l$x-\n\fj!\"`\u02c1";
        objectArray[68] = ",q:/w\u007f2y `\u0014k64\t -x?";
        objectArray[69] = "7Ia!%-+Sc}?9;P(l;1=Ur!6(1\u0015gl4=+Hi}$v=Urf#!vrKf/16zd|#*9XrN%*7L";
        objectArray[70] = "*|\u000fZO*6f\r\u0006U>&eF\u0017Q6 `\u001cZ\\/, \t\u0017^:6}\u0007\u0006Nq `\u001c\u001dI&kG%\u001dE6+B\u0007\u0017\\3\u0015b\t\rX-";
        objectArray[71] = "$i\u0010u\u0010{$i\u0007)\u001ct>\"\u00077\u001ca9SSnJ";
        objectArray[72] = "x'\u000fP\b\u0013x'\u0018\f\u0004\u001cbl\u0018\u0012\u0004\te\u001dLK\\";
        objectArray[73] = "EdM\u0017S\nEdZK_\u0005_/ZU_\u0010X^\b\u000b\bZ";
        objectArray[74] = "IfV'EbIfA{ImS-AeIxT\\\u0013;\u001e2\u0003`Nh[xx:\u001a?\u0018";
        objectArray[75] = "C>q\u0011M\\C>fMASYufSAF^\u00044\r\u0016\f\t8i^SFrb=\t\u0011";
        objectArray[76] = ";vj:I4;v}fE;!=}xE.&L-%\u0011";
        objectArray[77] = "\t5s\u0006{\u001a\t5dZw\u0015\u0013~dDw\u0000\u0014\u000f4\u0018\"";
        objectArray[78] = "TF\u0013^k0TF\u0004\u0002g?N\r\u0004\u001cg*I|VF1l";
        objectArray[79] = "\u000fr%>M[\u000fr2bAT\u001592|AA\u0012H`)\u0013\u0005";
        objectArray[80] = "Q&f3\\\u000fQ&qoP\u0000KmqqP\u0015L\u001c#+\u0006P";
        objectArray[81] = "kYiN\u0005@kY~\u0012\tOq\u0012~\f\tZvc/T[";
        objectArray[82] = "_V\rEa^_V\u001a\u0019mQE\u001d\u001a\u0007mDBlKX4";
        objectArray[83] = Double.TYPE;
        ItemStackUtil4.listOfString_2[83] = "java/lang/Double";
        objectArray[84] = "68JV*\u001b68]\n&\u0014,s]\u0014&\u0001+\u0002\bK\u007f";
        objectArray[85] = "%0\r\bH[%0\u001aTDT?{\u001aJDA8\nH\u0011\u0010\u0001";
        objectArray[86] = Float.TYPE;
        ItemStackUtil4.listOfString_2[86] = "java/lang/Float";
        objectArray[87] = "e-VA\bgy7T\u001d\u0012si4\u001f\f\u0016{o1EA\u001bbcqB\u0016\tfo2\u001f&(}~>E\u0006\u0015|G>_\u000e\u001dwx";
        objectArray[88] = "t:zv)Th x*3@x#3;7H~&iv:Qrfh,2MhfO7/@o!r6\u000eUr$n";
        objectArray[89] = "u$";
        objectArray[90] = "0\u0018~\u0007|70\u0018i[p8*SiEp--\";\u0011 o";
        objectArray[91] = "E(??VK[ %p+[[";
        objectArray[92] = "%:\u0010e8h%:\u000794g?q\u0007'4r8\u0000U|g2";
        objectArray[93] = "\u0019i/sia\u0019i8/en\u0003\"81e{\u0004Sjj7=";
        objectArray[94] = "=)o|R-=)x ^\"'bx>^7 \u0013*d\tu";
        objectArray[95] = "i\t]\u0014T\u0002m\b\u0015r\u0226:=\f]\r\u0010Zg\u000fW\u001f";
        objectArray[96] = "q\u000e\u000e\u0014O)v\u0001\u000e\u0013~cd\f\u0017t\u001a\u007fg\u001eo\u0012\u0015j+\u001e_\u0011A}eeRD\f(`UQ\u0010\u001bf\u001b\u000eWRFgf\u001f\u000eH\u001e\u0018";
        objectArray[97] = ")(\u001e\u0012z\u0017bs\u001e\u00144'~q\u0019L)p,!J\u0015|'))LN{@\u007f{\u000eJ9";
        objectArray[98] = "\u000f\u00046$4s\b\t+&\nvSS*?k{Ov;'\n'SMj,ez\t\u0005hV1lQL3'qb\tUV";
        objectArray[99] = "3\u007fG\u0006,V &X\u0016]\u00012vx\u0016733f_\n;\u0007%\u001a]\f2\u000eagRT#\n^q\u001b\u0016e\u0017#`B\f=h";
        objectArray[100] = "_-Jy<\u0019[,\u0002\u001f\u0443!\u0007>I/{\u0011\u0004j^a\u0000\u001aK0BzqZEh[\u001f";
        objectArray[101] = "\u0012\u001f{/^N\u0004\u001du?>\u03c3~Ig7GQ\u000f\tio^4";
        objectArray[102] = "W`@*M(V`I1 \u0013kGm\u001e|XW`@*M(V`I1";
        objectArray[103] = "\u001a@:G{\u000b\u001a\u0011l\u0013vvMM8Ly!\u001f\u0014l\u0012\u0015OOS%Uo\u0011OV:\u0015";
        objectArray[104] = "P\r|\u0018`\u0000\u0019\u001ea\u001df~\f\u0019lAx\u0012>N(\u001a&Fi\u0010mNx\u0005\u0013\u0016,Yd~";
        objectArray[105] = "\\\u001e`q~u\u001e\u0000y5\u0014u\u000f\u0007c/xG\\C<y\u0014|X\u001biq$o\u0002\u0011<H";
        objectArray[106] = "\u00184yh,\u001eFizoro\u0141\u000b}juREz#7vU\u001b";
        objectArray[107] = "nY\u000eM\u0017Z1UV\u001e+MfO_HG\u007f4\b\u0006\u001f\u001a(2PDJVNi\b\u0001MR(";
        objectArray[108] = "X\u0006a!{\b\\\u0007)G\u04e70\u0002D!z \tC\u0017s7";
        objectArray[109] = "\u0018\bah\u001f-\u001f\u0005|j!.EE{kz._98`E'GC~$O}Z9";
        objectArray[110] = "MW\u001e7NfIVVQ\u021a^G\u0010V4\u000b9Y_\u0017ar";
        objectArray[111] = "T\"eH\u0002s\u0015)lM\u0015\u000b\b4pP\u001cg:f2\tB\u000bP2~\u0000\u0000;SfiN{2\u0016;m\r\u001f3\u000740S{";
        objectArray[112] = "\u0003j\u001dYY7\u0004e\u001d^h}\u0004}<\u0005\u0014l\u0000{'\u0006\u000fzi<\u0017\u0010X}Y?C\u0007\u0016\u0006\u00029\u0001Z\u0017{\u0013`\u001b\u0002h";
        objectArray[113] = "dmNnWi%>\u001c#0*:8\u001f/0j</C)_7fgAS";
        objectArray[114] = ",8Y\ti\tj6\u0017Lldp)\u0014Sm\bByT\b:d(/\u001a\u0003qT+{\rM\n\b/$\u0002\n:\u001bu.W3";
        objectArray[115] = "D\u0016f\u001a\u000bE@\u0017.|\u024f}X\u0007pAF\u0017J\u0010hE";
        objectArray[116] = "\u0010d\u0004q\"XOh\\\"\u001eO\u0018rUtr}L>\n\".*LmNvcL\u00175\u000bqg*";
        objectArray[117] = "~&'5g~%vr7Y\u007fx\u007f&>0sAq&.4\u0015$i'*<ddg\u007f3Y";
        objectArray[118] = "\"=xo\u000e.$h&oWVp4y|>l*k-\u0004P9u1yvQ2\u007fm%\u0004";
        objectArray[119] = "V&I*\u0011>\\!G>z\u01cdf(\u000b(\u001bl\n`\u001f\"\u0004W";
        objectArray[120] = "H8Qp\u001cV\n&H4vV\u001b!R.\u001adHe\u000bxv\u0002\u000b,M1\u0016X\b&_I\u001d\u000b\u000beM4\fR\u0011=2";
        objectArray[121] = "`\u0005\u001f]QS\"\u001b\u0006\u0019;S3\u001c\u001c\u0003Wa`YDX;\u0007#\u0011\u0003\u001c[] \u001b\u0011dP\u000e#X\u0003\u0019AW9\u0000|";
        objectArray[122] = "~=\u0004]\n]83J\u0018\u000f0\",I\u0007\u000e\\\u0010|\t\\X0z*GW\u0012\u0000y~P\u0019i";
        objectArray[123] = "<\u0007_3{FpOZ3B]#\t\u00071.osHXmB\u0003?\u0010\u001e33C1H\u0007V";
        objectArray[124] = "C\r\u0006QK\u0010PW\f\u0004rEBK\u0006\\\u001ew\u0012\bV\u0001L \u0016\u000e^]LG@\\\u001cY\u000e \u0014F\u0003B\u0017QTH[[r";
        objectArray[125] = "\u001cMpS\bzFSdBwzA\\~B/o[LpUw;KE-BG8\u001fRc9LwENxH\fy\u001dW\u001d";
        objectArray[126] = "\u0003g\\y\f5AyE=f5P~_'\n\u0007\u00079\u0004z_P\u0004f]:[oA}S\u007f\u0007P";
        objectArray[127] = "T({v;fP)3\u0010\u025b^\r*gzx\"W4sk";
        objectArray[128] = "TG\u0002`Xc\u000b\u0007\u0019!)uZ\u00077kDPS\u001c\u0011yq}L{\u001dwI+F\u001cDgUw7";
        objectArray[129] = "u@u\u001f-P9\bp\u001f\u0014KjN-\u001dxy:\u000fsC\u0014\u0015vW4\u001feUx\u000f-z";
        objectArray[130] = "\u001a\t@K\u0007\u000fAY\u0015I9\u001a\u0012SX@~\n{\fTH@\u0001\nLZ\u0010Yd\u001a\t@K\u0007\u000fAY\u0015I9";
        objectArray[131] = "\u007fi\u001c\u001c\u0014\u0016&y\u0000@e\u001fyi\u0018A2H 5L\u0015e\u0016udM\\\u0002Oex\u0011";
        objectArray[132] = "U5]\u0010\u0010\\L4D\u0005sIC\u000e\u0019\u001e\u000b\u0012WaDDC\u0010-4D\u0001OTBi\u001eIM.U5]\u0010\u0010\\L4D\u0005s";
        objectArray[133] = "6yG\u0003p\u001e2x\u000fe\u04d5&?;V\u000fu\u0016,a\\ZLIl8S\u001c+W#y\u0006ewW6xS\u00147Yna6";
        objectArray[134] = "% UUC_!!\u001d3\u0474g{)AJ\u001a\u0016;'\u0019S";
        objectArray[135] = "^?eJB\u0006\u0003dkL\u0006`\u00026)N\u0018\f0be\u001eG\\gb6U\u001a\u001d\u00019n\u0010\u001d\u0019gb1\u001e\u001b]\u0001?j\u0010\u001d\u0019g";
        objectArray[136] = "\u0015iGF-JOjMTUDEyRU\u0002\u0017\u0014,\u00069dWUkNY>T_y";
        objectArray[137] = "R\u0002\r1npS\t\u0007m2\u0002\u0005\f\u000e7gUVW_i4\u0002R\u0002\r1npS\t\u0007m2";
        objectArray[138] = "aS\u0002n\\6sD\u001aj-9uF\u00054A\u000b%\u0007Uo-asHU(\u001db'_\u001bS";
        objectArray[139] = "euhy7Uorfm\\\u02baUp&r%Y$0(*<<";
        objectArray[140] = "? V`\u0005:}>O$o:l9U>\u0003\b:|\be__89\u0004c\f2~7J&\t_";
        objectArray[141] = "\t\u0014\u000b(\u00175K\n\u0012l}5Z\r\bv\u0011\u0007\tIU }iO\u0017\u0013p\u0010<X\u0001\u0011\u0011F!R\b\r`\u0006/\n\u0011h";
        objectArray[142] = ":'qe7f>&9\u0003\u0139^?6\u007fq:95/r8";
        objectArray[143] = "\u000e,Nj3\u0007\t#Nm\u0002X\u0005!C\u0010~[\u0001GK,mQ\u001f=MmzMd|^4{S\u0015<Plb6_6J(gG\u001f8\u00121\u0002\u000b\u000f5\u001f*2\b[\"QQ";
        objectArray[144] = "\u0002K\u0002Q xZ\tE\u001dN{\u000f\r|F4z\u0014\u0011Z]'\u007f'\u0010D\\2\u001b]\u0007YX+j\u001d\t\u0001AN";
        objectArray[145] = "uj\u0003lz:7t\u001a(\u0010:&s\u00002|\bq4[l/_rk\u0002/-`7p\fjq_";
        objectArray[146] = "QSVEZtUR\u001e#\u000fL\rB]D\u00177\tZG\u001dfu]Q@R\u001dqEK\u0019#";
        objectArray[147] = "x0G%$\u0010~+[o2.</V< C\u001b0F< O&1:l;\u0016x3Q8\"\u0016=(:l;\u0016x3Q8\"\u0016=(:>dSy(G/=I!W";
        objectArray[148] = "LM#\u0010bf\u0013A{C^qD[r\u00152C\u0013\u001b#Hg\u0014OE`\b.w\u0010[kM^";
        objectArray[149] = "<\r<|\r91\u0007zlo  A'q\u0003\u0012p\u0002|'PE<[,fV'!Y7so";
        objectArray[150] = "YZ.\u0014V2\\N>\u0003igM[ \u001c\u0005U\u001a\u0017qDim\u001f\u001e%\u0002\u000esP_p{\u0002:]\u001f?\u0006\u0013cGG@";
        objectArray[151] = "4{Ru@8i \\s\u0004^hr\u001eq\u001a2Z&Z(A^4{\u0000k@aq`\u000e.\u001c^4{Ru@8i \\s\u0004^";
        objectArray[152] = "{,4f<pr\"2i\"\u0002-+#I2f?+_-<z~<0pf2|F";
        objectArray[153] = "{\tssg< \u0005xlfX-\b4L 9$\n\tm6=\u0002\f.}[i?\u00147i;3<\u001e%\u0011";
        objectArray[154] = "\u0002\u0004K^Hx\u0005\tV\\vwBxNT\ng9\u000eZI\u000fsHNT\u0011\u0016\u0016";
        objectArray[155] = "6ws0\u0001\"1xs70r:bNlpt v{qkw;`\u00126[alg\"5\u000fv\"\u001c/`B#',,4Um\\";
        objectArray[156] = "C~\ruF\u0006\u0002-_8!X\u0012D\u0001#S\u000f\u0007t\u0002wDA|~[0\u001dE\u0013#\u0001x\u001f?C~\ruF\u0006\u0002-_8!";
        objectArray[157] = "\u001c~K!\u00141\u0005\u007fR4w'\t+IHM$\u001cyO'\u0010~T{5";
        objectArray[158] = "&vuf5)m0b!\u007fOy&i'Gux3%!((\"{'[";
        objectArray[159] = "</\b]mV8.@;\u04f4n2o\u0004\u0003.\u0013#6\u001e[Q";
        objectArray[160] = "T\u0010$\u0018rKEP*[\u001e\u000eGF!_b\u0019Pr-Xb\u0015LF;$`\u0013EO\u007fYoKTK@O&\t\u0012V=^\u007f\u0013J)";
        objectArray[161] = "S?sM\u001ftQd|\u0015O\u0004\u0005ibwCx\u0003x\u007fJBA\u0003bwBI~j=yPT|T;bL\u001ejj";
        objectArray[162] = "#UP<%\u001ch\u0013G{ozz\u0001GG:\nfh\u0007p2\u0003\u007f\u0019G~j\u001a\u001a";
        objectArray[163] = "\u0004\u0002@gg\nQD_\u007f\u0004\u0013\u0007\u0000zt\u007f\t\u0000\u001d@tx\u0019j\u0003Zp|\bW\u0002Bk>h\u0004\u0002@gg\nQD_\u007f\u0004";
        objectArray[164] = "4N_ \u000b|o\u0016\u001a'\u000f\u001acLI!\u001aM4\u0016\u0019}v#iO^xIfrA\u001b$";
        objectArray[165] = "DK:`a]V\\\"d\u0010RP^=:|`\u0000\u001fbl\u0010\u000eED&<}[RR$]";
        objectArray[166] = "\u007f<J6Cc{=\u0002P\u01c2['/I`\u0004k${^.\u007fjg5D(\u001f0d?VP\u0014cg|D-\u0005:}$;";
        objectArray[167] = "I\u0001fX\u0019H\u0013\u001frIfN\u0018\u0000fNf_M\u00063M\u001bN\u0014\u001ck2";
        objectArray[168] = "b\"3)/!f#{O\u0599\u0019g3==\"~m*0t";
        objectArray[169] = " >@\r\u0018?\u007f2\u0018^$(((\u0011\bH\u001axdK^$t!d\u0015RB)zj\u0013\u0016$";
        objectArray[170] = "8\u0012\u001a\u0016vN:I\u0015N&>nD\u000b, ZhU\u0016\u0011+{hO\u001e\u0019 D\u0001\u0010L\u0012tS\u007fIF\u001f5R\u0001";
        objectArray[171] = "#\u0011\u000e|He'\u0010F\u001a\u03a5]{\u0002\r*\u000fmxV\u001ad";
        objectArray[172] = "\u0015/\u0005ZBY\u0012 \u0005]s\u0007\u00128?\f\u0017\u0005\u00148\t\r3\u000f\u0003.\r\u001b(\f\u00188d\\\u0018\u001aO?T_L\r\u0001D";
        objectArray[173] = "Eu\u00034\u0004{AtKR\u0220CB6\u0019)H.YwH<";
        objectArray[174] = "\u007f\u0007Hwbwz\u0013X`]\"k\u0006F\u007f1\u0010<K\u001c ]~6EJ&#'~\u001cFb]";
        objectArray[175] = "\u0018I\u0012x8`\u0018C\u0014\u007f\u0002sD\\\f+U$\u001b\u0000PG;}\u001e\u000eY(9fNA\u0012";
        objectArray[176] = "\u0016|\u00186r;\u0005&\u0012cKn\u0017:\u0018;'\\EwFdK0\u000b#\u00019:p\u0005{\u0018\\";
        objectArray[177] = "\u001b\r1\u0013h\u0010\u001f\fyu\u0152(ED \u0007jFBI=\u0005";
        objectArray[178] = "KE=*Vy\u0010\u0014e.G\u0013\u02d6uf{\u0004+\u0014\r1s\b)\u001fu";
        objectArray[179] = "\u000b\u000f\rEt?\b\u0017[\b}\u0000W\u0004\u001cW\"leV_\r\u007f\u0000\u000f\u0002\u0012\u0007>0\fV\u0005IE9UQYS.mLQ\u001cHE";
        objectArray[180] = "s0\u000e\u007f\u0013W{%UrB2%%HB\u0019N#4U\u007f\u0018IJqWc\u001bO,*\u000f&\u001cKJqLiCB5$Rq\u001c\\J";
        objectArray[181] = ">\u0014T]5`aTO\u001cDv0TmA<d!(H\u001azi3K\u0010X=%]";
        objectArray[182] = "D_\u0004K,/\u001dU\t\n-Q\u001c\u001f.\b <\u001b\b`\u0014##\u0007\u0014\u0003K=(Bd[\u0003$(\u0018\u0015\u001b\r|1}";
        objectArray[183] = "Vwo\u0017\u0007R\bwj\bG(\nvl\u0007\u001dD8 *^G(^fa\u0018\u0002H\u0004ek\nzCWf(\u0018\u0007R\u000e|pg";
        objectArray[184] = "\u0011bt>k\u000f\u0017{gpjdMoy/3\b\u007f8>sd](9t*-\u0001Yyzr4dC:xw+\u0019Rcb/T";
        objectArray[185] = "\u001em;\u001e/vV5,\u001e%\u000eB>?D:bpj|\u001bm4'5!V'~Dj?]b\u000e";
        objectArray[186] = "\n++~\u000bTH52:aTY2( \rf\r~wvQ1\r-3\"\u001cWVuv%\u00181";
        objectArray[187] = "?evkA\u0018j9ar'A-Ap{kG)d\u001d1VE/glqX\u001d6\u0002";
        objectArray[188] = "ldcG#|5t\u007f\u001bRvrtj\u0012)\u001b1n{J(tl43HR zlz\u0013#`t4cv";
        objectArray[189] = "n\u0007L;2McYReU\u000fg\rTf\u0012\u001f\u000eTBye\n>W\u0016n+qn\u0007L;2McYReU";
        objectArray[190] = "=\ft\u0015\u001b\u0019:\u0003t\u0012*F6\u0001yoVE2gy\\\u0017T9\u0019eQU\u0014W\\dKSM&\u001cj\u0013J(l\u0016pWOY,\u0018(N*\u0015<\u0015%U\u001a\u0016h\u0002k.";
        objectArray[191] = "\u00021|Q8.\u0011kv\u0004\u0001{\u0003w|\\mIS;\"\n=\u001eW2$]?y\u0001`fY}\u001eTld\u0007{q\t6,\u0005\u0001";
        objectArray[192] = "J^o\u0013\u001b;Y\u0007p\u0003jjJGU\u0017\u000exJ;1\u0019\u00129]TlCZ;'";
        objectArray[193] = "\u0015F~%+O\u0012Kc'\u0015[C\u0012y)x!\u0014\u0010fkoNIJ.i\u0015\u001bI\u000f\"-zF\u0013G W";
        objectArray[194] = "8Q\u001b\u0005C\u0003<PSc\u0452;=@\u0015\u0011N\\7Y\u0018X";
        objectArray[195] = "0GdU~z{FfX`\u0005r\u001a)J\u001a8b\tk\\*;6\u001e%'";
        objectArray[196] = "T\u000euZ1/S\u0003hX\u000f*\u000bR|R\u000f*WB-Wr;\u000eXu(";
        objectArray[197] = "i~G\"G\u0013itA%}\u00005kYq*Wk8\u0004\u001d\u0004\u0013:i\u0002-\u0001\u0007*~";
        objectArray[198] = "\u0011 FIu\u001a\u0011*@NO\tM5X\u001a\u0018^\u0012h\u0003vv\u0002K3EK,\u0004B$\\";
        objectArray[199] = "\r\u000f\bt%`\b\u001b\u0018c\u001a5\u0019\u000e\u0006|v\u0007NC_*\u001a?KK\u0003b}!\u0004\nV\u001b+-\u0005\r\u001e{q.\u000f\u001ff\"ta\u0016\u0010\u0002#z;\u0015\u0015f";
        objectArray[200] = "\u001f<m5FJ\u0002>v \u007fF\t K,\u0014Hnc;8\u0002S^\"f&\u0019Un1>8GW\u0013 g\"\u001f(";
        objectArray[201] = "K\u0010x<\n1]\u0012v,j\u026e'\u0011x,\u0017+]\u0007z\"\u0007";
        objectArray[202] = "\u000eWP]D,\u0013\u0013U\u0000<zq\u0012G\u001f_+\u0016\u000fH\u0018\u0004V\r\u001fL\u0006A1\u0010\u0010K]<";
        objectArray[203] = "5@\u0004s\u0017\u00154Q\u000b.IqiV\u001arM\u001d[\u0004X-\u0015q`\u0001\u0006x\u0013As[\f-*";
        objectArray[204] = "g\u001a\u0011!\u00198#\u0016@(c p\u0006f.\u00050p\u001eI*\u000f[&\u000bH>\u0006*f\u0005\u0010'c0%\u0007\u00158\u001e!|\u001dMG";
        objectArray[205] = "l%BA\u001f/k(_C!.:heIm,9}_W]AmsZ\u000f[.0)\u0012\r!{0l\u001eIN&j$\u001c3\u001b&/(X\\F|g*\"";
        objectArray[206] = "RZ@\u0012LuV[\bt\u0098M\f\u0013Q\u0006N#\u000b\u001eL\u0004";
        objectArray[207] = "F<3Q'o\u000f/.T!\u0011\u001a(#\b?}(|nRf!\u007f!\"\u0007?j\u0005'c\u0010#\u0011";
        objectArray[208] = ",Zfm%\u0007m\t4 BZ~\u000e+\u0011$B\u0013]<\"rE#^h5<>";
        objectArray[209] = "9\bCi\u0017\u0015gU@nId\u01277G=C\u001c0\f\u0006j\u0018\u001bx7";
        objectArray[210] = "\u001e3zVm&D0pD\u0015(N#oEB{\u001fw3)$;^1sI~8T#";
        objectArray[211] = "6r[u`]1\u007fFw^Md'Fj%34yV8!\\u#\u0001w13";
        objectArray[212] = "ur\u001d4c\u0003.*X3ge\"p\u000b5r2u*[k\u001e\\(s\u001cl!\u00193}Y0";
        objectArray[213] = "_\"e\u001dkU[#-{\u01ebmZ3k\tf\nP*f@";
        objectArray[214] = "uz\u0003\u0019G*7d\u001a]-*&c\u0000GA\u0018u'[\u0018-#q\u007f\n\u0019\u001d0+u_ ";
        objectArray[215] = "7\"2\u0010N |#0\u001dP_asqb\u00174|.vR\u0014`k`\rXM'2db\u0005\u0017o0\u001e";
        objectArray[216] = "\u0017DM|\u0010\u0010\u0013E\u0005\u001a\u03d6(\u001d\u0003\u0005\u007fUO\u0003LD*,\u0011\nZG{AD\u001dLE\u001a\u0017Y\u0017EYkWWO\\<";
        objectArray[217] = "[Y.t5iQ^ `^\u02a8kW/%0k\u0002](+$";
        objectArray[218] = "4_\u0019IJ\\4U\u001fNpOhJ\u0007\u001a'\u00186\u0018XvIMfH\r\u000bI\u001c0\u001c\u0000";
        objectArray[219] = "\u00063Jk\u001bJ\u0010l^9`p0\u000f}\u001e&z;TQ0\u000b\r\r/Go\u001f_";
        objectArray[220] = "\"~W[\u001c[y&\u0012\\\u0018=~pP^\u0006QL$\u0014\u0007P=\"~W[\u001c[y&\u0012\\\u0018=\"~W[\u001c[y&\u0012\\\u0018=";
        objectArray[221] = "\u001bn[$9[\u001d/L8B]\u0012hHCxF\u0007/N,%\u001cO-4x3D\u0006vE8=\u001c\u001f\u0013";
        objectArray[222] = "ZNF_'D\u0003\u0006\u001fSc:\u0006\u0013\u0005S~V4NB\u0003):X\u000f\u001cJ|K\u0018\u0001DS\u0019";
        objectArray[223] = "k\u0011x`V8>\u0006nb7>5\ffL\fici$|Oi(\u0006y&\u0007kR";
        objectArray[224] = "S('\u0012C\u001fT''\u0015rN^?,@\br^\u0002 W)J^?F\u0014\u0019\\\t8v\u0017MKGC{B\u0000\u001eBsx\u0016\u0017P9";
        objectArray[225] = "0k\b`s\u001e7w[;g|lg\u001dek\u0010^3Q=3C\t3\u0000{cCpiPjt\u0002\t3\u0003j~\u0018p3\u0000?l\u0000\t3\u0002~i\u0001ohZ;n\u0005\t3\u0002~i\u0001ohZ;n\u0005\t3\u00055hAon^;n\u0005\tn\u001cjk\u0007sh]}w|04\u0019?~\u0004xl\u000e?t|";
        objectArray[226] = "ZUhT\b\u001b\u0018Kq\u0010b\u001b\tLk\n\u000e)Y\u0001:]bO\u0019At\u0015\u0002\u0015\u001aKfm\u000eD\u0004Z2]\u001d\u001e\u000e\u000f\u000b";
        objectArray[227] = "H`+j3\"Om6h\r#\u001e-K\"j4O+$\u007f0|MQq\u007fup\t>,%=rs";
        objectArray[228] = "o\u0003BL\u0012P?FX\u0013\nn,W[U\f\u0014;|EN+\u00132^\"\u0012\n\u0016j@MOP^h:\u0018O\u0015R,UE\u0015]PV";
        objectArray[229] = "\u001eodhlN\t70y\t@\u0015u\u0018duN\u0004xUdk]\u0002y6;uVG\t";
        objectArray[230] = "Lm\u0010nV6_7\u001a;ocM+\u0010c\u0003Q\u001bnM;P\u0006Lm\u0010nV6_7\u001a;oj\u001a7\u001a=_y@=O\u0004TwE.\u0015u\u0014y\u001d7p";
        objectArray[231] = "gBF8@HgH@?z[;WXk-\fe\u0000\u0000\u0007DP9\u0003Vb\u0006N G";
        objectArray[232] = "RIdM\u0010\u0005VH,+\u0459=YOqYO_\f\tnA";
        objectArray[233] = "\u0004\b*3 $F\u00163wJ$W\u0011)m&\u0016\u0000Qt3zAV\u001ftv$?J\u001266JzK\b0o;:EP)\n";
        objectArray[234] = "\u0012^\u0018\f\u0007\u001b_\u000b\u000b\fy\bnH\u000b\u0004\u001aY\tU\u0004\u0003A$\u0012E\u0000\u001d\u0004C\u000fJ\u0007Fy";
        objectArray[235] = "KOgN!s\tQ~\nKs\u0018Vd\u0010'AK\u00128GK+\u001eX4\f{(JOzw";
        objectArray[236] = "(YU{FC,X\u001d\u001d\u01dd{vPAd\u001f\n6^\u0019}";
        objectArray[237] = "^\u0019&w:gSG8)]:X\u000b\u001d.9&Sw~,/kEG}x8%>";
        objectArray[238] = "\u000b\u001e(J/oJD\u007f\u0005?\u0000SX(\u000f9|U^ELml\u000fV#\u0007+{H\u001cE";
        objectArray[239] = "\fk=mrw\u001f178K\"\r-=`'\u0010[h`8wG\f#`{%9\u0010.\";K|\u00114$b:<\u001fl=\u0007";
        objectArray[240] = "=Sl8\u0015\u00174]j7\u000bekT{\n\u001f\u0014\u0004\u0003`1N\u001fk^:yLe";
        objectArray[241] = "mxly\u0019\u0017/fu=s\u0017>ao'\u001f%m$6}sI\"xv%\u0002\t, o@";
        objectArray[242] = "\b\u0019#'DzN])}Y\u0000K\u000e\"$^mp\rG']oV\u0018=!\u001cxJc|2EyT\u0012<<\u001d`1";
        objectArray[243] = "&V.\u0018\u000eY5\f$M7\f'\u0010.\u0015[>u]vC7\u00058Q2\u001cI\u00195\u0013rr";
        objectArray[244] = "nP&byBi];`GT(\u001dF* Ti\u001b)wz\u001cka|w?\u0010/\u000e!-w\u0012U[!h{V:\u0006{ y,";
        objectArray[245] = "C3w\u0005'\u0010\u001c?/V\u001b\u0007K%&\u0000w5\u001d`zW\"b\u001d(#\u001e~\u0013]&{\u0007\u001b";
        objectArray[246] = "\u001e+:d\u001aP\\5# p[A#=1'\n\u001c\u007fi]INI6 %\bE@37";
        objectArray[247] = "YN/JNo@O6_-g@\u001a1_-'F\rmYBz\u001cEo#";
        objectArray[248] = "\u0014FLS3<\u0010GEMO\"\u0017KPN\u0018|O\u001e\u000e\"#>KZZ\\?3\t\u001a";
        objectArray[249] = "R\u000bP*{\u0013\u0010\u0015In\u0011\u0013\u0001\u0012St}!VU\b*!vU\nQi,I\u0010\u0011_,pv";
        objectArray[250] = "vbq'sg4|hc\u0019g%{ryuUv?.!\u0019nrgx')}(m-\u001e";
        objectArray[251] = "/b\u001fM@L+cW+\u01b0t%%WN\u0005\u0013;j\u0016\u001b|O;\u007f\u0017N\r\u000f5'\u000e+";
        objectArray[252] = "n)q)\u0004\t3#tu\u0017q-\"Mq\u0018\u000f0!wQ\u000501\r`w\u0003\u0017;B!a\u001b\b23aoC\u0011W";
        objectArray[253] = "QAn\tu\u0004SZ>F>k\u0006@8R(<Q\u0010m\nDR\bP$\t/T\u0011Cj\b";
        objectArray[254] = "=QMO\u0013*\u007fOT\u000by*nHN\u0011\u0015\u00188\n\u0012KEO:S\u0016O\u001d$nJ\u0016\n\u0006O";
        objectArray[255] = "'\f\u000e;7;#\rF]\u0410\u0003)L\u0002et~8\u0015\u0018=\u000b";
        objectArray[256] = "-G\u0007:\fJgB\u001eho\u001ew|Bs\u0015D&\u0001By\u0013C";
        Object[] objectArray2 = objectArray;
        objectArray[257] = "v)*MUE.<nL\u00168\u041bC+\u0018\u0018@\u007fxjOCG7C)\u0000MA*2i\u000e\u0015XO~y\u0003\u0018C\u007f}-\u0014V8vsp\u0011GR-\"(\u0015V8";
    }

    private static Class calcClass_675(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemStackUtil4.calcInt_923(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemStackUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2025(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2026(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2027(long l, long l2) {
        int n = ItemStackUtil4.calcInt_923(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemStackUtil4.calcClass_675(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemStackUtil4.calcClass_675(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemStackUtil4.calcField_2025(clazz3, string2, clazz2)) != null) {
                    ItemStackUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemStackUtil4.calcField_2026(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemStackUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemStackUtil4.calcClass_675(272796022934646L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2025(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2026(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2027(long l, long l2) {
        int n = ItemStackUtil4.calcInt_923(l, l2);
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
                clazz3 = ItemStackUtil4.calcClass_675(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemStackUtil4.calcClass_675(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemStackUtil4.calcMethod_2025(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemStackUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemStackUtil4.calcClass_675(272796022934646L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemStackUtil4.calcMethod_2026(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemStackUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemStackUtil4.calcClass_675(272796022934646L, 0L);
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

    private static MethodHandle calcMethodHandle_675(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'm' || c == 'd' || c == 'A' || c == '\u00d4') {
                field = ItemStackUtil4.calcField_2027(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemStackUtil4.calcMethod_2027(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_925(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemStackUtil4.calcMethodHandle_675(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1048(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemStackUtil4.class, "calcObject_924", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemStackUtil4.class, "calcInt_922", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ItemStackUtil4.class, "calcObject_925", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

