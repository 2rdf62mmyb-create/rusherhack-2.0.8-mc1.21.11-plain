/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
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
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.client.impl.ColorSetting8;
import org.rusherhack.client.impl.EntityTypeStringData;
import org.rusherhack.client.impl.EntityTypeUtil2;
import org.rusherhack.client.impl.EntityUtil7;
import org.rusherhack.client.impl.Mode13;
import org.rusherhack.client.impl.Mode22;
import org.rusherhack.client.impl.Mode36;
import org.rusherhack.client.impl.NullSetting;
import org.rusherhack.client.impl.StringJoinerUtil2;
import org.rusherhack.client.impl.StringJoinerUtil3;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EntitylistHudElement
extends ListHudElement {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final EnumSetting<Mode13> enumSetting;
    private final BooleanSetting booleanSetting_2;
    private final EnumSetting<Mode36> enumSetting_1;
    private final HashMap<EntityType<?>, EntityUtil7> hashMap;
    private final HashMap<Item, StringJoinerUtil2> hashMap_1;
    private final ListSetting<Item> listSetting;
    private final ListSetting<Item> listSetting_1;
    private final HashSet<Entity> hashSet;
    private final BooleanSetting booleanSetting_3;
    private final ListSetting<EntityType<?>> listSetting_2;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final ListSetting<EntityType<?>> listSetting_3;
    private final Queue<Entity> queue;
    private boolean boolValue;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final EnumSetting<Mode22> enumSetting_2;
    private final NullSetting nullSetting;
    private final Int2ObjectMap<StringJoinerUtil3> int2ObjectMap;
    private final BooleanSetting booleanSetting_8;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting_9;
    private static String[] listOfString;
    private static final long longValue;
    private static final String[] listOfString_1;
    private static final String[] listOfString_2;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_3;

    @Subscribe
    private void setEventEntityRemove(EventEntity$Remove object) {
        long l = longValue ^ 0x421B341671CAL;
        EntitylistHudElement entitylistHudElement = object2;
        Object object2 = object;
        object = entitylistHudElement;
        Object object3 = object2;
        if (((EntitylistHudElement)object).queue.remove(object2 = ((EventEntity)object3).getEntity())) {
            return;
        }
    }

    private void setclass_1297(Entity class_12972) {
        StringJoinerUtil3 stringJoinerUtil3;
        EntitylistHudElement entitylistHudElement;
        block5: {
            block16: {
                boolean bl;
                block17: {
                    Object object;
                    Object object2;
                    block14: {
                        block15: {
                            Object object3;
                            String[] stringArray;
                            block12: {
                                block13: {
                                    boolean bl2;
                                    block6: {
                                        block7: {
                                            block10: {
                                                boolean bl3;
                                                StringJoinerUtil2 stringJoinerUtil2;
                                                block11: {
                                                    StringJoinerUtil2 stringJoinerUtil22;
                                                    block8: {
                                                        block9: {
                                                            block4: {
                                                                long l = longValue ^ 0x1FC1E1242505L;
                                                                stringArray = EntitylistHudElement.getStringArray_21();
                                                                entitylistHudElement = object2;
                                                                bl2 = (Boolean)entitylistHudElement.booleanSetting_4.getValue();
                                                                if (stringArray != null) break block4;
                                                                if (!bl2) break block5;
                                                                bl2 = class_12972 instanceof ItemEntity;
                                                            }
                                                            if (stringArray != null) break block6;
                                                            if (!bl2) break block7;
                                                            stringJoinerUtil3 = (ItemEntity)class_12972;
                                                            bl2 = (Boolean)entitylistHudElement.booleanSetting_1.getValue();
                                                            if (stringArray != null) break block6;
                                                            if (bl2) break block7;
                                                            StringJoinerUtil3 stringJoinerUtil32 = stringJoinerUtil3;
                                                            ItemStack class_17992 = ((ItemEntity)stringJoinerUtil32).method_6983();
                                                            object2 = class_17992.method_7909();
                                                            stringJoinerUtil22 = stringJoinerUtil2 = entitylistHudElement.hashMap_1.get(object2);
                                                            if (stringArray != null) break block8;
                                                            if (stringJoinerUtil22 == null) break block9;
                                                            bl3 = stringJoinerUtil2.list.isEmpty();
                                                            if (stringArray != null) break block10;
                                                            if (!bl3) break block11;
                                                        }
                                                        stringJoinerUtil22 = new StringJoinerUtil2(entitylistHudElement, (Item)object2);
                                                    }
                                                    stringJoinerUtil2 = stringJoinerUtil22;
                                                    entitylistHudElement.members.add(stringJoinerUtil2);
                                                    entitylistHudElement.hashMap_1.put((Item)object2, stringJoinerUtil2);
                                                }
                                                bl3 = stringJoinerUtil2.list.add(class_12972);
                                            }
                                            return;
                                        }
                                        object3 = class_12972;
                                        if (stringArray != null) break block12;
                                        bl2 = object3 instanceof Player;
                                    }
                                    if (!bl2) break block13;
                                    object3 = (Boolean)entitylistHudElement.booleanSetting_5.getValue();
                                    if (stringArray != null) break block12;
                                    if (!((Boolean)object3).booleanValue()) break block5;
                                }
                                Entity class_12973 = class_12972;
                                object3 = entitylistHudElement.hashMap.get(class_12973.method_5864());
                            }
                            object = object2 = (EntityUtil7)object3;
                            if (stringArray != null) break block14;
                            if (object == null) break block15;
                            bl = ((EntityUtil7)object2).list.isEmpty();
                            if (stringArray != null) break block16;
                            if (!bl) break block17;
                        }
                        Entity class_12974 = class_12972;
                        EntityUtil7 entityUtil7 = new EntityUtil7(entitylistHudElement, class_12974.method_5864());
                        object = entityUtil7;
                    }
                    object2 = object;
                    entitylistHudElement.members.add((ListHudElement$ListItem)object2);
                    Entity class_12975 = class_12972;
                    entitylistHudElement.hashMap.put(class_12975.method_5864(), (EntityUtil7)object2);
                }
                bl = ((EntityUtil7)object2).list.add(class_12972);
            }
            return;
        }
        stringJoinerUtil3 = new StringJoinerUtil3(entitylistHudElement, class_12972);
        Entity class_12976 = class_12972;
        entitylistHudElement.int2ObjectMap.put(class_12976.method_5628(), (Object)stringJoinerUtil3);
        entitylistHudElement.members.add(stringJoinerUtil3);
    }

    public static /* synthetic */ ColorSetting calcColorSetting(EntitylistHudElement entitylistHudElement) {
        long l = longValue ^ 0x4268A02C9A54L;
        return entitylistHudElement.color;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean calcBool_138(Entity var1_1) {
        block35: {
            block36: {
                block34: {
                    block33: {
                        var2_2 = EntitylistHudElement.longValue ^ 112778600813193L;
                        var4_3 = EntitylistHudElement.getStringArray_21();
                        v0 = this;
                        this = var1_1 /* !! */ ;
                        var1_1 /* !! */  = v0;
                        v1 = this;
                        if (var4_3 != null) break block33;
                        if (v1 == null) break block34;
                        v1 = this;
                    }
                    v2 = v1 instanceof LocalPlayer;
                    if (var4_3 != null) break block35;
                    if (v2 == 0) break block36;
                }
                return false;
            }
            v2 = this instanceof LivingEntity;
        }
        if (var4_3 == null) {
            if (v2 != 0) {
                var6_5 = var5_4 = (LivingEntity)this;
                v2 = (int)var6_5.method_29504();
                if (var4_3 == null) {
                    if (v2 != 0) {
                        return (boolean)(3 ^ 3);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v2 = this instanceof ItemEntity;
            }
        }
        if (var4_3 == null) {
            if (v2 != 0) {
                var5_4 = (ItemEntity)this;
                v2 = (int)((Boolean)var1_1 /* !! */ .booleanSetting.getValue()).booleanValue();
                if (var4_3 == null) {
                    if (v2 != 0) {
                        var9_6 = var5_4;
                        var12_7 = ((ItemEntity)var9_6).method_6983();
                        var5_4 = var12_7.method_7909();
                        v3 = ((Mode22)var1_1 /* !! */ .enumSetting_2.getValue()).equals((Object)Mode22.WHITELIST);
                        if (var4_3 == null) {
                            if (v3) {
                                v3 = var1_1 /* !! */ .listSetting_1.contains((Item)var5_4);
                                if (var4_3 == null) {
                                    if (!v3) {
                                        return (boolean)(2 & 5);
                                    } else {
                                        ** GOTO lbl-1000
                                    }
                                }
                            } else lbl-1000:
                            // 3 sources

                            {
                                v3 = ((Mode22)var1_1 /* !! */ .enumSetting_2.getValue()).equals((Object)Mode22.BLACKLIST);
                            }
                        }
                        if (var4_3 == null) {
                            if (v3) {
                                v3 = var1_1 /* !! */ .listSetting.contains((Item)var5_4);
                                if (var4_3 == null) {
                                    if (v3) {
                                        return 5 >> 3;
                                    } else {
                                        ** GOTO lbl-1000
                                    }
                                }
                            } else lbl-1000:
                            // 3 sources

                            {
                                v3 = true;
                            }
                        }
                        return v3;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v2 = ((Mode13)var1_1 /* !! */ .enumSetting.getValue()).ordinal();
            }
        }
        if (var4_3 == null) {
            switch (v2 ? 1 : 0) {
                default: {
                    throw new MatchException(null, null);
                }
                case 0: {
                    var16_8 = this;
                    var15_9 = var1_1 /* !! */ .nullSetting;
                    return var15_9.calcBool_43((Entity)var16_8);
                }
                case 1: {
                    var17_10 = this;
                    return var1_1 /* !! */ .listSetting_3.contains(((Entity)var17_10).method_5864());
                }
                case 2: 
            }
            var20_11 = this;
            v2 = (int)var1_1 /* !! */ .listSetting_2.contains(((Entity)var20_11).method_5864());
        }
        if (var4_3 == null) {
            if (v2 == 0) {
                return (boolean)(3 & 5);
            }
            v2 = 0;
        }
        return (boolean)v2;
    }

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        long l = longValue ^ 0x45D265A0CF88L;
        EntitylistHudElement entitylistHudElement = object2;
        Object object2 = object;
        object = entitylistHudElement;
        super.setBool_38(5 >> 2);
    }

    @Subscribe
    private void setEventEntityAdd(EventEntity$Add object) {
        long l = longValue ^ 0x784BE5FBD10DL;
        EntitylistHudElement entitylistHudElement = object2;
        Object object2 = object;
        object = entitylistHudElement;
        Object object3 = object2;
        object2 = ((EventEntity)object3).getEntity();
        RusherHackAPI.schedule(() -> ((EntitylistHudElement)object).lambda$onEntityAdd$20((Entity)object2));
    }

    public EntitylistHudElement() {
        String[] stringArray;
        block11: {
            EntityTypeStringData entityTypeStringData;
            Iterator iterator;
            Iterator iterator2;
            EntityTypeUtil2 entityTypeUtil2;
            EntitylistHudElement entitylistHudElement;
            block10: {
                EntityTypeUtil2 entityTypeUtil22;
                block13: {
                    boolean bl;
                    block12: {
                        long l = longValue ^ 0x49BA8DE031C3L;
                        entitylistHudElement = iterator2;
                        String[] stringArray2 = EntitylistHudElement.getStringArray_21();
                        long cfr_ignored_0 = 0x77D33B2D0D87C169L ^ l;
                        super("EntityList", (2 & 5) != 0);
                        EntitylistHudElement entitylistHudElement2 = entitylistHudElement;
                        long cfr_ignored_1 = 0x63CA9C5A34C92E5L ^ l;
                        entitylistHudElement.enumSetting = new EnumSetting<Mode13>("Mode", Mode13.TARGETS).onChange(() -> {
                            long l = longValue ^ 0x71665EDF7938L;
                            this.setBool_38((4 ^ 5) != 0);
                        });
                        EntitylistHudElement entitylistHudElement3 = entitylistHudElement;
                        long cfr_ignored_2 = 0x2E7F6E0E3065CECFL ^ l;
                        long cfr_ignored_3 = 0x5CA029BED83CC5D1L ^ l;
                        entitylistHudElement.nullSetting = new NullSetting("Targets", "Select the types of entities to add").calcNullSetting_12(3 >> 1, 5 >> 3, (2 & 5) != 0, 5 >> 3, (3 ^ 3) != 0).calcNullSetting_3(5 >> 2, (3 ^ 3) != 0).calcNullSetting_7((3 ^ 3) != 0).calcNullSetting_4(3 >> 2).calcNullSetting_11((3 & 4) != 0).calcNullSetting_6(() -> {
                            long l = longValue ^ 0x5AF198968139L;
                            return ((Mode13)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode13.TARGETS);
                        }).calcNullSetting_8(() -> {
                            long l = longValue ^ 0x147A80BF9380L;
                            this.setBool_38((3 & 5) != 0);
                        });
                        EntitylistHudElement entitylistHudElement4 = entitylistHudElement;
                        long cfr_ignored_4 = 0x37FCF7F63865C42FL ^ l;
                        entitylistHudElement4.listSetting_3 = ((ListSetting)new EntityTypeListSetting("Whitelist", new EntityType[3 ^ 3]).setVisibility(() -> {
                            long l = longValue ^ 0x7B711079AB1FL;
                            return ((Mode13)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode13.WHITELIST);
                        })).onChange(object -> {
                            long l = longValue ^ 0x26CCEC1148L;
                            EntitylistHudElement entitylistHudElement = object2;
                            Object object2 = object;
                            object = entitylistHudElement;
                            super.setBool_38((3 & 5) != 0);
                        });
                        stringArray = stringArray2;
                        EntitylistHudElement entitylistHudElement5 = entitylistHudElement;
                        long cfr_ignored_5 = 0x45CFDB55C95406E3L ^ l;
                        EntityType[] class_1299Array = new EntityType[3];
                        class_1299Array[2 & 5] = EntityType.BLOCK_DISPLAY;
                        class_1299Array[2 ^ 3] = EntityType.ITEM_DISPLAY;
                        class_1299Array[2] = EntityType.TEXT_DISPLAY;
                        entitylistHudElement5.listSetting_2 = ((ListSetting)new EntityTypeListSetting("Blacklist", class_1299Array).setVisibility(() -> {
                            long l = longValue ^ 0x6CC6D367ECA5L;
                            return ((Mode13)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode13.BLACKLIST);
                        })).onChange(object -> {
                            long l = longValue ^ 0x29384D503659L;
                            EntitylistHudElement entitylistHudElement = object2;
                            Object object2 = object;
                            object = entitylistHudElement;
                            super.setBool_38((4 ^ 5) != 0);
                        });
                        EntitylistHudElement entitylistHudElement6 = entitylistHudElement;
                        long cfr_ignored_6 = 0x481E4941C73C569FL ^ l;
                        entitylistHudElement6.booleanSetting = new BooleanSetting("Items", (2 ^ 3) != 0);
                        EntitylistHudElement entitylistHudElement7 = entitylistHudElement;
                        long cfr_ignored_7 = 0x2205FEDCBDF873FBL ^ l;
                        entitylistHudElement6.enumSetting_2 = new EnumSetting<Mode22>("Mode", Mode22.ALL).onChange(() -> {
                            long l = longValue ^ 0x442E23BA954BL;
                            this.setBool_38((3 & 5) != 0);
                        });
                        EntitylistHudElement entitylistHudElement8 = entitylistHudElement;
                        long cfr_ignored_8 = 0x39668A63C1AC203CL ^ l;
                        long cfr_ignored_9 = 0x2A2F28034703C2D8L ^ l;
                        String string = "shulkers";
                        entitylistHudElement.listSetting_1 = ((ListSetting)new ItemListSetting("Item Whitelist", ItemRegistry.getItems(string)).setVisibility(() -> {
                            long l = longValue ^ 0x509141D1FA87L;
                            return ((Mode22)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode22.WHITELIST);
                        })).onChange(object -> {
                            long l = longValue ^ 0x44A69D76E7C5L;
                            EntitylistHudElement entitylistHudElement = object2;
                            Object object2 = object;
                            object = entitylistHudElement;
                            super.setBool_38((2 ^ 3) != 0);
                        });
                        EntitylistHudElement entitylistHudElement9 = entitylistHudElement;
                        long cfr_ignored_10 = 0x6559AF95703AD72AL ^ l;
                        entitylistHudElement9.listSetting = ((ListSetting)new ItemListSetting("Item Blacklist", new Item[2 & 5]).setVisibility(() -> {
                            long l = longValue ^ 0x20451D890183L;
                            return ((Mode22)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode22.BLACKLIST);
                        })).onChange(object -> {
                            long l = longValue ^ 0x1FAF24975C58L;
                            EntitylistHudElement entitylistHudElement = object2;
                            Object object2 = object;
                            object = entitylistHudElement;
                            super.setBool_38((4 ^ 5) != 0);
                        });
                        EntitylistHudElement entitylistHudElement10 = entitylistHudElement;
                        long cfr_ignored_11 = 0x6EDE825967F691BEL ^ l;
                        entitylistHudElement.enumSetting_1 = new EnumSetting<Mode36>("SortMode", Mode36.LEXICOGRAPHICAL).onChange(entitylistHudElement::resort);
                        EntitylistHudElement entitylistHudElement11 = entitylistHudElement;
                        long cfr_ignored_12 = 0x2B770C2E9958DA03L ^ l;
                        long cfr_ignored_13 = 0x154E0BF133D73BE8L ^ l;
                        entitylistHudElement.booleanSetting_4 = new BooleanSetting("Compact", "Group entities of the same type together", (3 & 5) != 0).onChange(() -> {
                            long l = longValue ^ 0x7541108544BAL;
                            this.setBool_38(3 >> 1);
                        });
                        EntitylistHudElement entitylistHudElement12 = entitylistHudElement;
                        long cfr_ignored_14 = 0x118CEBDC30FE17D1L ^ l;
                        entitylistHudElement.booleanSetting_5 = new BooleanSetting("CombinePlayers", 5 >> 3).onChange(() -> {
                            long l = longValue ^ 0x753705A8F973L;
                            this.setBool_38(3 >> 1);
                        });
                        EntitylistHudElement entitylistHudElement13 = entitylistHudElement;
                        long cfr_ignored_15 = 0xECE129746CB3AB4L ^ l;
                        long cfr_ignored_16 = 0x1D47E9D9D2C8D3ECL ^ l;
                        entitylistHudElement.booleanSetting_1 = new BooleanSetting("CombineAllItems", "Combines all items into one group", 3 >> 2).onChange(() -> {
                            long l = longValue ^ 0x58461E5BE7AFL;
                            this.setBool_38(3 >> 1);
                        });
                        EntitylistHudElement entitylistHudElement14 = entitylistHudElement;
                        long cfr_ignored_17 = 0x2DE7CF7851849A91L ^ l;
                        entitylistHudElement14.booleanSetting_6 = new BooleanSetting("Metadata", (2 ^ 3) != 0);
                        EntitylistHudElement entitylistHudElement15 = entitylistHudElement;
                        long cfr_ignored_18 = 0x1C22A2F0C1317281L ^ l;
                        long cfr_ignored_19 = 0x2586F86A12CCE049L ^ l;
                        entitylistHudElement14.booleanSetting_9 = new BooleanSetting("Count", "Count for how many items there are in the group", (2 ^ 3) != 0);
                        EntitylistHudElement entitylistHudElement16 = entitylistHudElement;
                        long cfr_ignored_20 = 0x6D6CFCE8E1652356L ^ l;
                        entitylistHudElement15.booleanSetting_7 = new BooleanSetting("Health", (2 & 5) != 0).setVisibility(() -> {
                            long l = longValue ^ 0x6665BEB66BCAL;
                            String[] stringArray = EntitylistHudElement.getStringArray_21();
                            boolean bl = (Boolean)this.booleanSetting_4.getValue();
                            if (stringArray == null) {
                                if (!bl) {
                                    return (3 & 5) != 0;
                                }
                                bl = false;
                            }
                            return bl;
                        });
                        EntitylistHudElement entitylistHudElement17 = entitylistHudElement;
                        long cfr_ignored_21 = 0xB744DC4A21CA221L ^ l;
                        entitylistHudElement17.booleanSetting_3 = new BooleanSetting("Distance", (2 ^ 3) != 0);
                        EntitylistHudElement entitylistHudElement18 = entitylistHudElement;
                        long cfr_ignored_22 = 0x6F4D5B5EC940A3A4L ^ l;
                        entitylistHudElement17.booleanSetting_8 = new BooleanSetting("Ping", 3 >> 2).setVisibility(() -> {
                            long l = longValue ^ 0xEE76B1E1484L;
                            String[] stringArray = EntitylistHudElement.getStringArray_21();
                            boolean bl = (Boolean)this.booleanSetting_4.getValue();
                            if (stringArray == null) {
                                if (!bl) {
                                    return 3 >> 1;
                                }
                                bl = false;
                            }
                            return bl;
                        });
                        EntitylistHudElement entitylistHudElement19 = entitylistHudElement;
                        long cfr_ignored_23 = 0x10553DC714E10D1BL ^ l;
                        entitylistHudElement.booleanSetting_2 = new BooleanSetting("Pops", 5 >> 3).setVisibility(() -> {
                            long l = longValue ^ 0x4D4FC4F077B6L;
                            String[] stringArray = EntitylistHudElement.getStringArray_21();
                            boolean bl = (Boolean)this.booleanSetting_4.getValue();
                            if (stringArray == null) {
                                if (!bl) {
                                    return 5 >> 2;
                                }
                                bl = false;
                            }
                            return bl;
                        });
                        EntitylistHudElement entitylistHudElement20 = entitylistHudElement;
                        long cfr_ignored_24 = 0x1648344E1123B931L ^ l;
                        long cfr_ignored_25 = 0x23E75654DBE407F7L ^ l;
                        long cfr_ignored_26 = 0x1BB10308F5544856L ^ l;
                        entitylistHudElement.colorSetting = ((ColorSetting)new ColorSetting8(entitylistHudElement, "Color", new Color(255, 255, 255)).setVisibility(() -> {
                            long l = longValue ^ 0x6EAF6C2B49EFL;
                            String[] stringArray = EntitylistHudElement.getStringArray_21();
                            boolean bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                            if (stringArray == null) {
                                if (!bl) {
                                    return 5 >> 2;
                                }
                                bl = false;
                            }
                            return bl;
                        })).setAlphaAllowed(3 >> 2);
                        long cfr_ignored_27 = 0x60B531FA41EAC705L ^ l;
                        EntitylistHudElement entitylistHudElement21 = entitylistHudElement;
                        EntitylistHudElement entitylistHudElement22 = entitylistHudElement;
                        EntitylistHudElement entitylistHudElement23 = entitylistHudElement;
                        entitylistHudElement23.hashMap = new HashMap();
                        EntitylistHudElement entitylistHudElement24 = entitylistHudElement;
                        entitylistHudElement22.hashMap_1 = new HashMap();
                        EntitylistHudElement entitylistHudElement25 = entitylistHudElement;
                        entitylistHudElement24.int2ObjectMap = new Int2ObjectOpenHashMap();
                        EntitylistHudElement entitylistHudElement26 = entitylistHudElement;
                        entitylistHudElement22.hashSet = new HashSet();
                        EntitylistHudElement entitylistHudElement27 = entitylistHudElement;
                        entitylistHudElement22.queue = new ConcurrentLinkedQueue<Entity>();
                        entitylistHudElement21.boolValue = 3 >> 2;
                        entitylistHudElement21.setDescription(RenderContext.calcString_51("F,y1ye~-oeo+~,~,o6*,de~-oex d!o7*!c6~$d&o"));
                        entitylistHudElement21.colorMode.setVisibility(() -> (3 & 5) != 0);
                        Setting[] settingArray = new Setting[3];
                        settingArray[3 >> 2] = entitylistHudElement.enumSetting_2;
                        settingArray[3 >> 1] = entitylistHudElement.listSetting_1;
                        settingArray[2] = entitylistHudElement.listSetting;
                        entitylistHudElement.booleanSetting.addSubSettings(settingArray);
                        long cfr_ignored_28 = 0x74EA4C324FD36204L ^ l;
                        Setting[] settingArray2 = new Setting[6];
                        settingArray2[3 & 4] = entitylistHudElement.booleanSetting_9;
                        settingArray2[3 & 5] = entitylistHudElement.booleanSetting_7;
                        settingArray2[2] = entitylistHudElement.booleanSetting_3;
                        settingArray2[3] = entitylistHudElement.booleanSetting_8;
                        settingArray2[4] = entitylistHudElement.booleanSetting_2;
                        settingArray2[5] = entitylistHudElement.colorSetting;
                        entitylistHudElement.booleanSetting_6.addSubSettings(settingArray2);
                        Setting[] settingArray3 = new Setting[2];
                        settingArray3[5 >> 3] = entitylistHudElement.booleanSetting_5;
                        settingArray3[3 >> 1] = entitylistHudElement.booleanSetting_1;
                        entitylistHudElement.booleanSetting_4.addSubSettings(settingArray3);
                        long cfr_ignored_29 = 0x3165DB1BFC0992CAL ^ l;
                        Setting[] settingArray4 = new Setting[8];
                        settingArray4[3 ^ 3] = entitylistHudElement.enumSetting;
                        settingArray4[2 ^ 3] = entitylistHudElement.nullSetting;
                        settingArray4[2] = entitylistHudElement.listSetting_3;
                        settingArray4[3] = entitylistHudElement.listSetting_2;
                        settingArray4[4] = entitylistHudElement.booleanSetting;
                        settingArray4[5] = entitylistHudElement.enumSetting_1;
                        long cfr_ignored_30 = 0x5917DF8C73F02AD3L ^ l;
                        settingArray4[6] = entitylistHudElement.booleanSetting_4;
                        long cfr_ignored_31 = 0x328A87AD25D04EFCL ^ l;
                        settingArray4[7] = entitylistHudElement.booleanSetting_6;
                        entitylistHudElement.registerSettings(settingArray4);
                        long cfr_ignored_32 = 0x29E7BDA6F6547FFAL ^ l;
                        long cfr_ignored_33 = 0x2A567BFE267531BFL ^ l;
                        EntityTypeUtil2 entityTypeUtil23 = new EntityTypeUtil2("hud/entitylist", "whitelist");
                        long cfr_ignored_34 = 0x76FBEFB888971C8L ^ l;
                        long cfr_ignored_35 = 0x74BCA243DB1C67C8L ^ l;
                        entityTypeUtil2 = new EntityTypeUtil2("hud/entitylist", "blacklist");
                        bl = entityTypeUtil23.getFile().exists();
                        if (stringArray != null) break block12;
                        if (bl) {
                            EntityTypeUtil2 entityTypeUtil24 = entityTypeUtil23;
                            entityTypeUtil24.read(entityTypeUtil24);
                            iterator2 = entityTypeUtil24.getList().iterator();
                            iterator = iterator2;
                            while (iterator.hasNext()) {
                                entityTypeStringData = (EntityTypeStringData)iterator2.next();
                                iterator = iterator2;
                                EntityTypeStringData entityTypeStringData2 = entityTypeStringData;
                                entitylistHudElement.listSetting_3.add(entityTypeStringData2.getclass_1299());
                                if (stringArray == null) {
                                    continue;
                                }
                                break block10;
                            }
                            entityTypeUtil23.getFile().delete();
                        }
                        entityTypeUtil22 = entityTypeUtil2;
                        if (stringArray != null) break block13;
                        bl = entityTypeUtil22.getFile().exists();
                    }
                    if (!bl) break block11;
                    EntityTypeUtil2 entityTypeUtil25 = entityTypeUtil2;
                    entityTypeUtil22 = entityTypeUtil25;
                    entityTypeUtil25.read(entityTypeUtil25);
                }
                iterator = entityTypeUtil22.getList().iterator();
            }
            iterator2 = iterator;
            Iterator iterator3 = iterator2;
            while (iterator3.hasNext()) {
                entityTypeStringData = (EntityTypeStringData)iterator2.next();
                if (stringArray == null) {
                    iterator3 = iterator2;
                    EntityTypeStringData entityTypeStringData3 = entityTypeStringData;
                    entitylistHudElement.listSetting_2.add(entityTypeStringData3.getclass_1299());
                    continue;
                }
                break block11;
            }
            entityTypeUtil2.getFile().delete();
        }
        if (stringArray != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public static /* synthetic */ EnumSetting calcEnumSetting_1(EntitylistHudElement entitylistHudElement) {
        long l = longValue ^ 0x14932819B250L;
        return entitylistHudElement.colorMode;
    }

    private /* synthetic */ void lambda$onEntityAdd$20(Entity object) {
        long l = longValue ^ 0x59C490EB3509L;
        String[] stringArray = EntitylistHudElement.getStringArray_21();
        EntitylistHudElement entitylistHudElement = entitylistHudElement2;
        EntitylistHudElement entitylistHudElement2 = object;
        object = entitylistHudElement;
        EntitylistHudElement entitylistHudElement3 = entitylistHudElement2;
        Object object2 = object;
        boolean bl = ((EntitylistHudElement)object2).calcBool_138((Entity)entitylistHudElement3);
        if (stringArray == null && bl) {
            bl = object.queue.add((Entity)entitylistHudElement2);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean shouldUpdateAlignment() {
        long l = longValue ^ 0x1CD85A3CCE45L;
        String[] stringArray = EntitylistHudElement.getStringArray_21();
        boolean bl = super.shouldUpdateAlignment();
        if (stringArray != null) return bl;
        if (!bl) return false;
        bl = this.isDragging();
        if (stringArray != null) return bl;
        if (!bl) return false;
        return 3 >> 1;
    }

    @Override
    public void tick() {
        EntitylistHudElement entitylistHudElement;
        EntitylistHudElement entitylistHudElement2;
        EntitylistHudElement entitylistHudElement3;
        String[] stringArray;
        block11: {
            long l = longValue ^ 0x750404947DAAL;
            stringArray = EntitylistHudElement.getStringArray_21();
            EntitylistHudElement entitylistHudElement4 = entitylistHudElement3 = entitylistHudElement2;
            super.tick();
            boolean bl = entitylistHudElement4.isToggled();
            if (stringArray == null) {
                if (!bl) {
                    return;
                }
                EntitylistHudElement entitylistHudElement5 = entitylistHudElement3;
                entitylistHudElement5.hashSet.clear();
                bl = entitylistHudElement5.hashSet.addAll(WorldUtils.getEntities(entitylistHudElement3::calcBool_138));
            }
            EntitylistHudElement entitylistHudElement6 = entitylistHudElement3;
            while (!entitylistHudElement6.queue.isEmpty()) {
                EntitylistHudElement entitylistHudElement7;
                entitylistHudElement2 = entitylistHudElement3.queue.poll();
                entitylistHudElement = entitylistHudElement3;
                EntitylistHudElement entitylistHudElement8 = entitylistHudElement2;
                entitylistHudElement7.setclass_1297((Entity)entitylistHudElement8);
                if (stringArray == null) {
                    continue;
                }
                break block11;
            }
            entitylistHudElement = entitylistHudElement3;
        }
        if (stringArray == null) {
            if (!entitylistHudElement.boolValue) {
                return;
            }
            entitylistHudElement = entitylistHudElement3;
        }
        entitylistHudElement2 = entitylistHudElement;
        synchronized (entitylistHudElement) {
            block12: {
                EntitylistHudElement entitylistHudElement9;
                Iterator<Entity> iterator;
                EntitylistHudElement entitylistHudElement10 = entitylistHudElement3;
                entitylistHudElement10.hashMap.clear();
                entitylistHudElement10.hashMap_1.clear();
                entitylistHudElement10.int2ObjectMap.clear();
                entitylistHudElement10.members.clear();
                Iterator<Entity> iterator2 = iterator = WorldUtils.getEntities().iterator();
                while (iterator2.hasNext()) {
                    Entity class_12972 = iterator.next();
                    entitylistHudElement9 = entitylistHudElement3;
                    if (stringArray == null) {
                        Entity class_12973 = class_12972;
                        if (stringArray == null) {
                            EntitylistHudElement entitylistHudElement11 = entitylistHudElement9;
                            Entity class_12974 = class_12973;
                            if (!entitylistHudElement11.calcBool_138(class_12974)) {
                                iterator2 = iterator;
                                continue;
                            }
                            entitylistHudElement9 = entitylistHudElement3;
                            class_12973 = class_12972;
                        }
                        Entity class_12975 = class_12973;
                        EntitylistHudElement entitylistHudElement12 = entitylistHudElement9;
                        entitylistHudElement12.setclass_1297(class_12975);
                        iterator2 = iterator;
                        continue;
                    }
                    break block12;
                }
                entitylistHudElement3.boolValue = 5 >> 3;
                entitylistHudElement9 = entitylistHudElement2;
            }
            // ** MonitorExit[v7] (shouldn't be in output)
            return;
        }
    }

    public Comparator getComparator() {
        long l = longValue ^ 0x3FDB2E98E24AL;
        return ((Mode36)((Object)this.enumSetting_1.getValue())).comparator;
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x6BC5C791BB17L;
        EntitylistHudElement entitylistHudElement = this;
        super.onDisable();
        entitylistHudElement.setBool_38((3 & 5) != 0);
    }

    public static /* synthetic */ EnumSetting calcEnumSetting_2(EntitylistHudElement entitylistHudElement) {
        long l = longValue ^ 0x25910C4AD873L;
        return entitylistHudElement.colorMode;
    }

    private void setBool_38(boolean bl) {
        long l = longValue ^ 0x6BC0067B431AL;
        String[] stringArray = EntitylistHudElement.getStringArray_21();
        boolean bl2 = bl;
        EntitylistHudElement entitylistHudElement = this;
        if (stringArray == null) {
            EntitylistHudElement entitylistHudElement2 = entitylistHudElement;
            entitylistHudElement2.hashMap.clear();
            entitylistHudElement2.hashMap_1.clear();
            entitylistHudElement2.int2ObjectMap.clear();
            if (bl2) {
                EntitylistHudElement entitylistHudElement3 = entitylistHudElement;
                entitylistHudElement3.hashSet.clear();
                entitylistHudElement3.hashSet.addAll(WorldUtils.getEntities(entitylistHudElement::calcBool_138));
                entitylistHudElement.members.clear();
            }
            entitylistHudElement.boolValue = 3 >> 1;
        }
    }

    public static /* synthetic */ ColorSetting calcColorSetting_1(EntitylistHudElement entitylistHudElement) {
        long l = longValue ^ 0x61EE8F664CCBL;
        return entitylistHudElement.color;
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x446939B2BE36L;
        EntitylistHudElement entitylistHudElement = this;
        entitylistHudElement.setBool_38((2 ^ 3) != 0);
        super.onEnable();
    }

    public static void setStringArray_21(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_21() {
        return listOfString;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        EntitylistHudElement.longValue = VectorUtil.calcUtil3_2(8654933199748913927L, -5282629691950754803L, MethodHandles.lookup().lookupClass()).calcLong_10(263686268131617L);
                        var20 = EntitylistHudElement.longValue ^ 60429557355405L;
                        EntitylistHudElement.listOfObject = new Object[171];
                        EntitylistHudElement.listOfString_3 = new String[171];
                        EntitylistHudElement.doVoid_981();
                        EntitylistHudElement.map = new HashMap<K, V>(13);
                        EntitylistHudElement.setStringArray_21(null);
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
                        var18_3 = new String[30];
                        var16_4 = 0;
                        var15_5 = "\u0092\u0014\u00e0\u0089s\u0003D\u0011\u00b2!}`\u00f06|\u0086<S\u00e0`sn \u009e /\u00ac\u00b1\u00f8\u009f\u00f44\u00ff\u00f2+\u00f0\u0085+EU\u00cc*_\u00e6y\u00f2\u00fdN\u0099$\u00df\u00f8ab\u00e09\n\u0010\u00e3X(M\u00a0?\u0098\u00e1_\u00bb\u00d1\u009b\u00de\u00aa\u00ab\u00b1 \u00dd\u00c1&[Z\u00c4S#\u0084\f\u0011\u00f0XU>\u0019\u000f\u000e\u001c\u0081\u00c5\u001c\u009e\u00f8\u0090\u00cd\u00c6\u00ab\u001c\u0002\u00da\u00e2\u0010\u00ab>\u00b5\u0014\u009c\u00c0\u0001{\u0080\b\u00c9W\u00c9\u0098qN \u00f1\u00ff7\u00b1E\u00fbJ\u008d\u0096K\u00baP\u0003\u00b5*\u009b\u00a1\u00db\u00b0i\u007fuw\u00c8\u000621\"\u00c9\u0015\u00fe\u00c8 \u00cb\u00b4\u00f1}\u00b4*K@j\u00c0\u00c1\u00a0\u00d2\u008f\u00ddL\rn\rq\u00cf\u0083\u00dc\u00bf\u0086'\u00fa\u00c8\u00aa<\u0081|\u0010:\u0088\u00caB\u001f\u00f04\u00de\u00f8!\u00fc\u00c7\u0013\u008boPH\u00cc2\u008bv1\u00e4\u00bfI\u00b9\u0001==\u0089\u00fe\u0098\u00c7\u00e9B\u00a0\u00c6[\u00fb\u0095\u00f7n\u001b\u00d0\u0015H\u00b8\f3\u0099\u00f33{P\u0003\r\u00fb\u009a\u008e\u00f7\u0097\u0086\u00c2sH\u0003\u0094\u00b3\u00ef\u00e4\u00d73F\u00dd\u00ea\u00e0\u009c\u00df\u001d!\u0081\u00dc\u00c7\u00f1\u00fc7\u00d7v\u00b9 \u00a5l\u00ec\u0098\u00d0k\b3\u00cc2\u00cb\u00a8\u00e4\u00d4n\u00a2^p\u00f3\u00f3\u00ac\u00e0\u000f\u00c9\u0012\u0098y\u0005\u00b4\u0019v\u0095P\u000e\u00a6\u000bl\u009e\u00d2\u008e_\u00cd|\u00aa\u0011\u00bc\u00be?\u00de\u0098\u00cf\u00db\u0093\u00c0\u0087\u0006\u00eeB\\\u0012\u00a7\u0018q^\u00b8\u00d14\u0010\rB\u000b\u00a1\u00ee\u0003\u00b2c,r\u008b\u00be\u00cca\u00f8\u0098\u00d5\u00c5\u0091#\u00ab\u00d6k6\u009a\u0084\u00f7y\u0012\u00da\u00c8@kM\u009d\u00dd\u000f\u009aB9\u00eb\u00ad` :\u0010\u00df\u00f9>\u00b5\u00d5\u00dc\u0082\u008e\u00b5\u0007_`\u00b6\u00b1\u008b\u00ab\u0010\rA\u0097\u0093Fa$\u00bb^~\u0096\u009e`\u00a7\u00b4\u009e \b\u00a2\u0083\u001a{\u00d0\u00fc\u00cd\u009bY>\u00bc\u0090\u00ba\u009f\u00f1O\u00a0k\u00a2~R\u0004l\u0004<\u00fa\u00cb#\u00a5\u008a\u0091\u0010k\u0084\u0016\f\u00b23.\u00d8~\u0015\u00b8!\u00e8Rs\u009f@|S\u0007\u00179\u0093a+\u007f\u0012a>\b\u0010\u00daq\u0081@\u00a7\u00f6#M\u00a9\bm\u00ef\f\u0001\u00d4e\u00c9\u00ac\u00c3\u0083\u0095#gc\u0083\u000f\u0096\u001c#I,'\u0088}\u00bbe!\u00a5\u00aa%\u0093\u000e\u00edvP\u008a\u00f6w\u00dd\u008b\u0010\u009a\u00be 1\u00b8^\u00fb!\u00daw\u00e0P\fRsLP~eTt\u00a2\u008ei1\u00a9\u00f6\u00df\u00cc\u00d1?|\u00c6\u00dch(\u0085\u00a0&\u0005\u00a0\\\u00e3\u0096w\u00bb\u00ce\u00fd,v\u00ca{\u009eq\u00b8!\u009f{HvF\u009bwd\u008f\u00da\u00ad\u008b\u00df\u0016\u00d6\u00ba\u00a9\u00fc]\u00b7O\u00b1r\u008a\u0006-T\u000eT\u00f6J\u008b3\u0089\u00a6j\u00a0\u00deL,g\u0018\u00f7Y]\u00de\u00a2\u0085\u00c5\u0002\u0087\u000fT#\u00ec\r\u0013mT\u0087\u00c0\u0000\u00b5\u00d7\u0083{ \u0007\u00fb\u0089\u001b\u0095\u00d5I\u00d8\u0087\u00e4XGc:(g\u00ac\u00d6\u00d6\u008b\u00d6S*\u0002O\u0003\u00ee\ff\u00d9X\u00f8 \u000b\u0080\u00f9/\u0083\u0086(\u00c6\u00c8\u00ed%\u0096\u00b8\u00d1\u009a\u00da\u00f9>#\u00b6\u00d3*\u0005\u00a2d1\u00ac\u001b\u009bA\u00a8\u00fb 6\u00fa\u0088\u0081%\u0089O#\u00f1\u00e5\u001e\u00b3\u00a5\u00b4\u00f8\u0099\u00c7\u00ea\u001b\u00bcf\u00d5\u0017\u00b2m\u0018~;\u00dcO\u00ee\u00ce 1zm\u00001\u00b2~r\u00f8\u0083\u00c1\u00ea\u009a\u00d1\u00b8^t\u00f2j\u00f1\u0086\u00eak\u00b9k`\u00e0\u00f1\u000fi\u00aa`\u0018\u00de\u00dfD\u0003\u00ee\u0097\u00f8\u00d0\u00e6[9\u00f8\u00f1\u0096\u0088\u00b2\u0089\u00de\u00b5 \u00a3\u001c\u000ev i\u00b7l\u0015X\u00c1\u0000\u00c3\u00b0\u00f7v\u00ca\u00e2C)[\u00fa\u008a-wg\u00e0J\u00d9\u00a3\u00cf\u00d4`9*V\u00af\u0010\u0090\u00eb\u009a\u00fbG\u00cc\"]P4\u0017\u00a7_\u001b\u00a6]\u0010H\u008d\u009dD\u009f/\u008fx\u001c'1e!\u00b7|{@\u00dan\u00c7\u00d0 B\u00ab\u00ca\u00b14\u0000\u0014\u0015\u00a6\u0013,\u0018\u00f4\u0097'\u00dc\u00b6@t\u00b5\u00f0\u00e0\u00a7\u007f\r\u00033\f\u00fa\u0019\u0000\u0087\u00a7\u00e5\u00ee\u0087\u00ce\u00d3\u00c0\u00c1\u0083\u009cn\u00f7\u00c4\u00e2\u00f3\u00916evWIkx\u0095\u001f\u009c\u000e";
                        var17_6 = "\u0092\u0014\u00e0\u0089s\u0003D\u0011\u00b2!}`\u00f06|\u0086<S\u00e0`sn \u009e /\u00ac\u00b1\u00f8\u009f\u00f44\u00ff\u00f2+\u00f0\u0085+EU\u00cc*_\u00e6y\u00f2\u00fdN\u0099$\u00df\u00f8ab\u00e09\n\u0010\u00e3X(M\u00a0?\u0098\u00e1_\u00bb\u00d1\u009b\u00de\u00aa\u00ab\u00b1 \u00dd\u00c1&[Z\u00c4S#\u0084\f\u0011\u00f0XU>\u0019\u000f\u000e\u001c\u0081\u00c5\u001c\u009e\u00f8\u0090\u00cd\u00c6\u00ab\u001c\u0002\u00da\u00e2\u0010\u00ab>\u00b5\u0014\u009c\u00c0\u0001{\u0080\b\u00c9W\u00c9\u0098qN \u00f1\u00ff7\u00b1E\u00fbJ\u008d\u0096K\u00baP\u0003\u00b5*\u009b\u00a1\u00db\u00b0i\u007fuw\u00c8\u000621\"\u00c9\u0015\u00fe\u00c8 \u00cb\u00b4\u00f1}\u00b4*K@j\u00c0\u00c1\u00a0\u00d2\u008f\u00ddL\rn\rq\u00cf\u0083\u00dc\u00bf\u0086'\u00fa\u00c8\u00aa<\u0081|\u0010:\u0088\u00caB\u001f\u00f04\u00de\u00f8!\u00fc\u00c7\u0013\u008boPH\u00cc2\u008bv1\u00e4\u00bfI\u00b9\u0001==\u0089\u00fe\u0098\u00c7\u00e9B\u00a0\u00c6[\u00fb\u0095\u00f7n\u001b\u00d0\u0015H\u00b8\f3\u0099\u00f33{P\u0003\r\u00fb\u009a\u008e\u00f7\u0097\u0086\u00c2sH\u0003\u0094\u00b3\u00ef\u00e4\u00d73F\u00dd\u00ea\u00e0\u009c\u00df\u001d!\u0081\u00dc\u00c7\u00f1\u00fc7\u00d7v\u00b9 \u00a5l\u00ec\u0098\u00d0k\b3\u00cc2\u00cb\u00a8\u00e4\u00d4n\u00a2^p\u00f3\u00f3\u00ac\u00e0\u000f\u00c9\u0012\u0098y\u0005\u00b4\u0019v\u0095P\u000e\u00a6\u000bl\u009e\u00d2\u008e_\u00cd|\u00aa\u0011\u00bc\u00be?\u00de\u0098\u00cf\u00db\u0093\u00c0\u0087\u0006\u00eeB\\\u0012\u00a7\u0018q^\u00b8\u00d14\u0010\rB\u000b\u00a1\u00ee\u0003\u00b2c,r\u008b\u00be\u00cca\u00f8\u0098\u00d5\u00c5\u0091#\u00ab\u00d6k6\u009a\u0084\u00f7y\u0012\u00da\u00c8@kM\u009d\u00dd\u000f\u009aB9\u00eb\u00ad` :\u0010\u00df\u00f9>\u00b5\u00d5\u00dc\u0082\u008e\u00b5\u0007_`\u00b6\u00b1\u008b\u00ab\u0010\rA\u0097\u0093Fa$\u00bb^~\u0096\u009e`\u00a7\u00b4\u009e \b\u00a2\u0083\u001a{\u00d0\u00fc\u00cd\u009bY>\u00bc\u0090\u00ba\u009f\u00f1O\u00a0k\u00a2~R\u0004l\u0004<\u00fa\u00cb#\u00a5\u008a\u0091\u0010k\u0084\u0016\f\u00b23.\u00d8~\u0015\u00b8!\u00e8Rs\u009f@|S\u0007\u00179\u0093a+\u007f\u0012a>\b\u0010\u00daq\u0081@\u00a7\u00f6#M\u00a9\bm\u00ef\f\u0001\u00d4e\u00c9\u00ac\u00c3\u0083\u0095#gc\u0083\u000f\u0096\u001c#I,'\u0088}\u00bbe!\u00a5\u00aa%\u0093\u000e\u00edvP\u008a\u00f6w\u00dd\u008b\u0010\u009a\u00be 1\u00b8^\u00fb!\u00daw\u00e0P\fRsLP~eTt\u00a2\u008ei1\u00a9\u00f6\u00df\u00cc\u00d1?|\u00c6\u00dch(\u0085\u00a0&\u0005\u00a0\\\u00e3\u0096w\u00bb\u00ce\u00fd,v\u00ca{\u009eq\u00b8!\u009f{HvF\u009bwd\u008f\u00da\u00ad\u008b\u00df\u0016\u00d6\u00ba\u00a9\u00fc]\u00b7O\u00b1r\u008a\u0006-T\u000eT\u00f6J\u008b3\u0089\u00a6j\u00a0\u00deL,g\u0018\u00f7Y]\u00de\u00a2\u0085\u00c5\u0002\u0087\u000fT#\u00ec\r\u0013mT\u0087\u00c0\u0000\u00b5\u00d7\u0083{ \u0007\u00fb\u0089\u001b\u0095\u00d5I\u00d8\u0087\u00e4XGc:(g\u00ac\u00d6\u00d6\u008b\u00d6S*\u0002O\u0003\u00ee\ff\u00d9X\u00f8 \u000b\u0080\u00f9/\u0083\u0086(\u00c6\u00c8\u00ed%\u0096\u00b8\u00d1\u009a\u00da\u00f9>#\u00b6\u00d3*\u0005\u00a2d1\u00ac\u001b\u009bA\u00a8\u00fb 6\u00fa\u0088\u0081%\u0089O#\u00f1\u00e5\u001e\u00b3\u00a5\u00b4\u00f8\u0099\u00c7\u00ea\u001b\u00bcf\u00d5\u0017\u00b2m\u0018~;\u00dcO\u00ee\u00ce 1zm\u00001\u00b2~r\u00f8\u0083\u00c1\u00ea\u009a\u00d1\u00b8^t\u00f2j\u00f1\u0086\u00eak\u00b9k`\u00e0\u00f1\u000fi\u00aa`\u0018\u00de\u00dfD\u0003\u00ee\u0097\u00f8\u00d0\u00e6[9\u00f8\u00f1\u0096\u0088\u00b2\u0089\u00de\u00b5 \u00a3\u001c\u000ev i\u00b7l\u0015X\u00c1\u0000\u00c3\u00b0\u00f7v\u00ca\u00e2C)[\u00fa\u008a-wg\u00e0J\u00d9\u00a3\u00cf\u00d4`9*V\u00af\u0010\u0090\u00eb\u009a\u00fbG\u00cc\"]P4\u0017\u00a7_\u001b\u00a6]\u0010H\u008d\u009dD\u009f/\u008fx\u001c'1e!\u00b7|{@\u00dan\u00c7\u00d0 B\u00ab\u00ca\u00b14\u0000\u0014\u0015\u00a6\u0013,\u0018\u00f4\u0097'\u00dc\u00b6@t\u00b5\u00f0\u00e0\u00a7\u007f\r\u00033\f\u00fa\u0019\u0000\u0087\u00a7\u00e5\u00ee\u0087\u00ce\u00d3\u00c0\u00c1\u0083\u009cn\u00f7\u00c4\u00e2\u00f3\u00916evWIkx\u0095\u001f\u009c\u000e".length();
                        var14_7 = 24;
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
                            var18_3[var16_4++] = EntitylistHudElement.calcString_993(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "m\u0087\u00cef8\u0013Yg)j\u00a6\u008d\u009d\u0005\u0085S \u00fe \u00a5\u00af\u00da\u008c\u00f4.\u0013\u00a5n\u00d9\u00f4\u00b5\u00a7_8\u00ech\u00aa\u00f0V\u0006&\u0014\u00ae\u00a7\u00e8\u00fc*\u0085q";
                            var17_6 = "m\u0087\u00cef8\u0013Yg)j\u00a6\u008d\u009d\u0005\u0085S \u00fe \u00a5\u00af\u00da\u008c\u00f4.\u0013\u00a5n\u00d9\u00f4\u00b5\u00a7_8\u00ech\u00aa\u00f0V\u0006&\u0014\u00ae\u00a7\u00e8\u00fc*\u0085q".length();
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
                            var18_3[var16_4++] = EntitylistHudElement.calcString_993(var19_9).intern();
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
                EntitylistHudElement.listOfString_1 = var18_3;
                EntitylistHudElement.listOfString_2 = new String[30];
                EntitylistHudElement.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "z=\u00d8*\u00dc:P/\u00a2\u00cf\u00ac\u00ddP\u00b8\u008c\u00f9z\u00f5\u00ff,\u0098\u00d7&\u009d\u0087\u009a&5%&2?";
                var5_15 = "z=\u00d8*\u00dc:P/\u00a2\u00cf\u00ac\u00ddP\u00b8\u008c\u00f9z\u00f5\u00ff,\u0098\u00d7&\u009d\u0087\u009a&5%&2?".length();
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
                    var4_14 = "\u00d2\u0015\u001f=X;\u00fa\u00cc\u0091\u009e\u00fa\u0014DZ\u009e\u00a1";
                    var5_15 = "\u00d2\u0015\u001f=X;\u00fa\u00cc\u0091\u009e\u00fa\u0014DZ\u009e\u00a1".length();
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
        EntitylistHudElement.listOfLong = var6_12;
        EntitylistHudElement.listOfInteger = new Integer[6];
        EntitylistHudElement.listOfString_1[4] = "\u0091\u00b2\u0095[\u00fb=\u00ad!";
        EntitylistHudElement.listOfString_1[9] = "kD\u00ba[[)\u00f0\u00a8\u00d1\u008f\u00be\u00e1\u0085`/\u00b4";
        EntitylistHudElement.listOfString_1[16] = "!\u00cd\u00b9\u00c1$\u00c4 @";
        EntitylistHudElement.listOfString_1[22] = "\u00a3\u0080\u00ae5%\u0093\t \u0093i\u00d5\u00ce\u00a2\u00ebb1";
        EntitylistHudElement.listOfString_1[28] = "!\u00a5\u00c8\u00a9Ds\u0087f";
        EntitylistHudElement.listOfString_1[29] = "\u00ee\u00c9\u00ae\u00da\u0087v1zA3\u00eeb\u00d26\u00f1R";
        EntitylistHudElement.listOfString_3[1] = "java/lang/Boolean";
        EntitylistHudElement.listOfString_3[4] = "java/lang/Void";
        EntitylistHudElement.listOfString_3[46] = "java/lang/Integer";
    }

    private static MatchException calcMatchException_14(MatchException matchException) {
        return matchException;
    }

    private static String calcString_993(byte[] byArray) {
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

    private static String calcString_994(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6CB4;
        if (listOfString_2[n2] == null) {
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
            byte[] byArray2 = listOfString_1[n2].getBytes("ISO-8859-1");
            EntitylistHudElement.listOfString_2[n2] = EntitylistHudElement.calcString_993(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_2[n2];
    }

    private static Object calcObject_1229(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntitylistHudElement.calcString_994(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1401(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1221(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2F2;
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
            EntitylistHudElement.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1222(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = EntitylistHudElement.calcInt_1221(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1402(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1223(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_3[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 6;
            case 2 -> 40;
            case 3 -> 49;
            case 4 -> 21;
            case 5 -> 62;
            case 6 -> 28;
            case 7 -> 38;
            case 8 -> 0;
            case 9 -> 13;
            case 10 -> 17;
            case 11 -> 26;
            case 12 -> 20;
            case 13 -> 61;
            case 14 -> 39;
            case 15 -> 58;
            case 16 -> 46;
            case 17 -> 52;
            case 18 -> 9;
            case 19 -> 10;
            case 20 -> 29;
            case 21 -> 8;
            case 22 -> 18;
            case 23 -> 36;
            case 24 -> 53;
            case 25 -> 50;
            case 26 -> 23;
            case 27 -> 55;
            case 28 -> 59;
            case 29 -> 3;
            case 30 -> 54;
            case 31 -> 51;
            case 32 -> 43;
            case 33 -> 15;
            case 34 -> 5;
            case 35 -> 19;
            case 36 -> 4;
            case 37 -> 14;
            case 38 -> 45;
            case 39 -> 42;
            case 40 -> 32;
            case 41 -> 37;
            case 42 -> 25;
            case 43 -> 60;
            case 44 -> 22;
            case 45 -> 44;
            case 46 -> 12;
            case 47 -> 35;
            case 48 -> 31;
            case 49 -> 56;
            case 50 -> 41;
            case 51 -> 57;
            case 52 -> 7;
            case 53 -> 48;
            case 54 -> 16;
            case 55 -> 30;
            case 56 -> 27;
            case 57 -> 11;
            case 58 -> 47;
            case 59 -> 33;
            case 60 -> 2;
            case 61 -> 1;
            case 62 -> 34;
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
        EntitylistHudElement.listOfString_3[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_981() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "~K\u001ej\u0003}bQ\u001c6\u0019irRW'\u001datW\rj\u0018eaUW\u049a";
        objectArray[1] = Boolean.TYPE;
        EntitylistHudElement.listOfString_3[1] = "java/lang/Boolean";
        objectArray[2] = "(we\u0016N-6\u007f\u007fY1-'cv";
        objectArray[3] = "0<\\=/n4!\\,2nw.\u0013;5r-!\u001ef(i-;\\\u0001/sk\u0007\u0010\"$d-\u0005\u00138";
        objectArray[4] = Void.TYPE;
        EntitylistHudElement.listOfString_3[4] = "java/lang/Void";
        objectArray[5] = "h\u00108=-Uv\u0018\"rKAq\u0019\u0003=s";
        objectArray[6] = "y>SIg\u000ee$Q\u0015}\u001au'\u001a\u0004y\u0012s\"@It\u000b\u007fbA\u0013|\u0017ebc\bg\u0017r\u0019@\u000ey\b";
        objectArray[7] = "F\u0010e\u001452X\u0018\u007f[W._\u0005";
        objectArray[8] = "\u0015\u0005c\u0016+Z\u000b\ryYcZ\u0011\u0007a\u001ejAQ4g\u0012aF\u001c\u0005a\u0012";
        objectArray[9] = "P\u001c\u007f\u007fa\u001cN\u0014e0\u0007\bI\u0015Z{;";
        objectArray[10] = "c6eBX\u000f}>\u007f\r5\u0015e;v@\u0002\u0013f9";
        objectArray[11] = "[\u0011\u0010s\r\u001aE\u0019\n<j\u001bT\u0002\u0007fL\u001d";
        objectArray[12] = "dr$O\u001c\u0018o}5\u0000}\u0016dv1Z";
        objectArray[13] = ":\u0013)\u0010Cg&\t+LYs6\n`]]{0\u000f:\u0010Pb<O([Pf \u0013+\u0010Yg1O\u0002WBf\u001d\u0014*{]w8\u0004 J";
        objectArray[14] = "\tS!\u0018Y_|s*\u0017H\u0010\u0001k9\u0010AYi";
        objectArray[15] = "~\u001eslahu\u0011b#\u0002e`\u001cmH7gq\u000fqd j";
        objectArray[16] = "/<Ng3//<Y;? 5wY%?52\u0006\u000b{gq";
        objectArray[17] = "C5\u0019j!=_/\u001b6;)O,P'?!I)\nj28Ei\u0018!2<Y5\u001bj;=Hi617\r@\"\u0013!=<";
        objectArray[18] = "Djw'&TXpu{<@Hs>j;SN6cl UBvw'\u0007D_lyg3";
        objectArray[19] = "\u0007-\u001ap~\u0000\u001b7\u0018,d\u0014\u000b4S=`\u001c\r1\tpe\u0018\u00183S\u010c";
        objectArray[20] = "\t\u0013;\f1\u0018\u0015\t9P+\f\u0005\nrA,\u001f\u0003O/G7\u0019\u000f\u000f;\f\u0006\u0003\u0013\f\u000fG7\u0019\u000f\u000f;";
        objectArray[21] = "(V`]3r4Lb\u0001)f$O)\u0010.u\"\nt\u00165s.J`]\u0003h(Hb\u0012/T\"Ps\u001a/`";
        objectArray[22] = "Z\f7\"E=Q\u0003&m)>_\u0001$\"\u0005";
        objectArray[23] = "/NIg&\u001b3TK;<\u000f#W\u0000*8\u0007%RZg5\u001e)\u0012], \u001a)RIg\u0017\u0001,S\\\u001a1\u001a4U@.";
        objectArray[24] = "v\"Qghw_\u001bM}j+E\u000f]~!:B\u001c[;|<Y\u001aW{hw~\u000bJaf7JU";
        objectArray[25] = "W->X\u000blK7<\u0004\u0011x[4w\u0015\u0015p]1-X\u0010tH3w\u0271";
        objectArray[26] = ". k\u007f\u001fB0(q0WB*\"iw^Yj\u0003rq]R%/NkAG((xl";
        objectArray[27] = "mk\"B\\\u0017qq \u001eF\u0003ark\u000fB\u000bgw1BO\u0012k7&\u0003@\u0004k~k&]\rlZ*\u0002H\u000bel7\rZ\u000bmw";
        objectArray[28] = "0F\u0012*H\u001b,\\\u0010vR\u000f<_[gU\u001c:\u001a\u0006aH\u0007>X\u001c~_@\u0016g\u0010vS\u000f3]\u000feX\u0002:";
        objectArray[29] = "SRV\nT1OHTVN%_K\u001fGI6Y\u000eBAR0UNV\nj-OTbAR0UNV";
        objectArray[30] = "|O\u0001/}L`U\u0003sgXpVHb`Kv\u0013\u0000dnMfO\u0003/F\u007fv\\\u0012t}\\PR\bgf^fO\u0007cc\\";
        objectArray[31] = ",\u0007^T=~\u0005>BN?\"\u001f*RMt3\u00189T\b)5\u0003?XH=~$.ER3>\u0010p";
        objectArray[32] = "S6\u001b\u001a^DX9\nU\"]W9\f\u0019\u001cM";
        objectArray[33] = "Z36\t\u0006~_|\u0006\u0001Dr";
        objectArray[34] = "\\\u0015\u0010U\t\u0006\\\u0015\u0007\t\u0005\tF^\u0007\u0017\u0005\u001cA/UI]V";
        objectArray[35] = "2B?J}v.X=\u0016gb>[v\u0007cj8^,Jns4\u001e>\u0001nw(B=Jll0]9\nk-<B?JFw8]\n\u0001if/U6\u0007j";
        objectArray[36] = "M\u0017h'N3F\u0018yh3+U\u001fp!";
        objectArray[37] = "|@'\u0010?5`Z%L%!pYn]!)v\\4\u0010$-c^n\u01b4";
        objectArray[38] = "8\u000b0W\\-$\u00112\u000bF94\u0012y\u001aB12\u0017#WO(>W%\u001c@<2\u000by+K63\u001c%:A6#\u001c/\r";
        objectArray[39] = "W\f:\u0002}'K\u00168^g3[\u0015sOc;]\u0010)\u0002n\"QP(Xf>KP/Ih;K\n/U!\u001bL\u001b0~j5Q\r)^v";
        objectArray[40] = "F\u0019Q,yUp<Q,n\t|3Kgn\u0017|&L\u0016<L$g\u0004";
        objectArray[41] = "\u000etN\u00135\u001a\u0010|T\\}\u001a\nvL\u001bt\u0001JVW\u001ch\u001a\tpJ";
        objectArray[42] = "\u001e+\u007fPEQ\u00021}\f_E\u001226\u001d[M\u00147lPVT\u0018w{\u0011YB\u0018>6=XJ\u00170\u007f\u000bEE\u00050w\u0010";
        objectArray[43] = "\u0018U`U\u00107\u0004Ob\t\n#\u0014L)\u0018\u000e+\u0012IsU\u000b/\u0007K)\u02fb";
        objectArray[44] = "J\u0003 J\u001b}V\u0019\"\u0016\u0001iF\u001ai\u0007\u0005a@\u001f3J\u0000eU\u001di\u045b";
        objectArray[45] = "D\u0006;`\r>X\u001c9<\u0017*H\u001fr-\u0013\"N\u001a(`\u0016&[\u0018r\u0130";
        objectArray[46] = Integer.TYPE;
        EntitylistHudElement.listOfString_3[46] = "java/lang/Integer";
        objectArray[47] = "Vko~Y~Jqm\"CjZr&3Gb\\w|~BfIu&\u0515";
        objectArray[48] = "~\u0014\fT|\u0014~\u0014\u001b\bp\u001bd_\u001b\u0016p\u000ec.IO%O";
        objectArray[49] = "\u00131dhR\u0002\u00131s4^\r\tzs*^\u0018\u000e\u000b!q\u0006R";
        objectArray[50] = "-\rrm;.-\re17!7Fe/74077tou";
        objectArray[51] = "R#\t>9;R#\u001eb54Hh\u001e|5!O\u0019L#dk";
        objectArray[52] = "\u001ab2!\u000e\"\u0006x0}\u00146\u0016{{l\u0010>\u0010~!!\u001d'\u001c>0y\u00199\u0001c{x\u0013%\u0019t{J\n2\u001bd\u0010a\b>\u0001i";
        objectArray[53] = "h`\u0000;\nYtz\u0002g\u0010MdyIv\u0014Eb|\u0013;\u0019\\n<5`\u000bDb`/t\u001bGFB.";
        objectArray[54] = "g\u0010T\u0014\"t{\nVH8`k\t\u001dY<hm\fG\u00141qaL@C#um\u000f\u001ds\u0018tl/RT1fm\u0010";
        objectArray[55] = "LP?]\u0003A9p4R\u0012\u000eDh'U\u001bG,";
        objectArray[56] = "\\\u000fpB\u0012TB\u0007j\r\u007fN[\u001egQ]UY\u001c";
        objectArray[57] = "Vd4LM\u000e\f{v\"\u00b1c\u0017$w^N\u0006\u0019j7";
        objectArray[58] = "F#\n\bSRE$_^1^Fu;\u001a[lGe\u001c\u0006WXQ\u0019\u0004\u0019[[Sc\u0005\u001bI\b*\"\u000b_Q\rSi\u001f\u0018\b7";
        objectArray[59] = "z\u001c ,my9\u001b?{R+$\u0010+lR{+E\",+0?\u0002{\u0016";
        objectArray[60] = "\u0016M2-isVHzpdH@\u00187\u000bd$j\u001c-\"v%Uurr`(\u001e\u0018)6&-]u";
        objectArray[61] = "\bB\f\u001a\u0011K\u0016B\u0007\u001a}y$2ai9g?/=HL\u0017Z\u001fPVL\u001cZ";
        objectArray[62] = "}=R\u0000J`c=Y\u0000&GUE(}bLJPcR\u0017</`\u000eL\u00177/";
        objectArray[63] = ",\u001b\u0004*Z;~@\u000bb+..\u0002swS5*7^wL*.\u0012:c\u0014l?A_mZ,C\u0011_-\u0012$-C\u0004\"ZU";
        objectArray[64] = "\u001feA_b\u0010I\u007fAUY\u0014@tV\u001eYDO!_^ \u000f[f\u0006d";
        objectArray[65] = "\u0005+.\u0014i:_4lz\u000fWZn5\u0013'fY/9D";
        objectArray[66] = "HA\n<$&FPW7G%HSn&<?ONT&;/%NV,-aYD@>-^HA\n<$&FPW7G";
        objectArray[67] = "{;\u0014-\u001a\u0000qi\u001fw*\u0012r6K\"C\u001eK8K2Gxen\u00163\u0015\u001dk VO";
        objectArray[68] = "^\u0010}\u0013WJ^\u0005!\u0014'J\n\u0012~\u000eJ0W\u0014 \u000e\u0016W\u0003\u001d)\u0001'@XNeOBN\u0016\u000e\u0019";
        objectArray[69] = "N8D&X%O6A&?.G;N%C9P\u000fB\"C5L;T^[*@8V$Z(Rk/eTlJnV.@+\u0013T";
        objectArray[70] = "\b\u0007?p#\fR\u0018}\u001e\u00e2aWB$wmPT\u0003( ";
        objectArray[71] = "Y\u0002\u0005b\u001f7\u0003\u001dG\fJZ\u0001\f\u0018`L4WM\u000f|#3\u0019\u001a\u0013cMeX\r\u000f\f";
        objectArray[72] = "+>\u0012\u0014~I%/O\u001f\u001dV \u001bH\u0006{^+PM\u000et\t%2SSo@F=FUfR>3W\bm1";
        objectArray[73] = "&4[\u0000OA84P\u0000#p\u0003_%s\u007fwJi[\u000f\u001d@'w[\u0004\u001d";
        objectArray[74] = "Z\r'oGhD\r,o+hOA\u007f5P\u0005\u0006_//\u001abRV& +u\t\u0005jnN{GE\u0016";
        objectArray[75] = "M][MK>^\u0002QO(1I\u0007A[I<Ua\rQ\u0011$\u001f\u0006YX\u0018+.\u0011\u0002\u000bTeK\u001fLK(";
        objectArray[76] = "#\"O\u001b\u0015vrx@Vk~3A\u0018D\u0004{%q\u007f[T&4\"\u001aU\u001afH";
        objectArray[77] = "\u001fu)\u0014b?Ejkz0R\u0015v-Ae=Cl-K";
        objectArray[78] = "\u0006l[qr\u0011\\s\u0019\u001f\u03e6|T/G`-\u0018GpMb";
        objectArray[79] = ":Kq\u0003?90\u0019zY\u000f?=E7\fH/TQuXs~1_;\u0018\u000f/>\u001a(Qw%l\u0011ra";
        objectArray[80] = "|hu=K\u0001&w7S\u01e7l#-n:\u0005] lbm";
        objectArray[81] = "]6x\u00170>\u0007):y\u051eSU.f\u001a|)U;:\u001d";
        objectArray[82] = "Df;6 4\u001eyyX\u04caY\u001b# 1nh\u0018b,f";
        objectArray[83] = "r\u001bz3O6w\f:10z\u0015\u00040u\f*i\u001d~pZVmL=tL*t\u00028\"0";
        objectArray[84] = "C.Ky9a\u00191\t\u0017\u03fa\fKkTht0\u0015;\u000f,`\f";
        objectArray[85] = "*\u000bU\u001az\u0010*\u001e\t\u001d\n\u0003\u007f\u00001IiSm]V\u001d`ZblAF3\u0016,\tO\bsj";
        objectArray[86] = "A\u0004\u0010b*X\u001b\u001bR\f\u024f5\u001a\u0001\u0018`lUH\u0010\u00054\u0016\u000e\u001bC\n6oE\u000f\u0004S\f";
        objectArray[87] = "\u000bw\"Xw\t]m\"RL\u001eMw\\S/_N:;\u0007&VA\u000bl\u0000u\u0018\u0001l8\t|\u00170;?Z2WWo6S=f";
        objectArray[88] = "*eF=\u0006<pz\u0004S\u0109Q{dDbX7f`Y8";
        objectArray[89] = "\u001183\u0017gEK'qy\u03c6(N}(\u0010)\u0019M<$G";
        objectArray[90] = "F+'\u00025CGva\u001ePO\u00170\u0015\u0014,A\u0006-5\tP\u001dE<)\u001f`\u0019Ct9r";
        objectArray[91] = "#\u0006I\u0016f\"y\u0019\u000bx\u014bObF\n\u0004e*l\bJxa$*\u0019\t\u0001*0m@3";
        objectArray[92] = "\u0004MF\"8\u001a\u001bSNg\u0000\u001e\u0013W~`m\u0014\u0005+G,=M\u0002W^b8\u001b~QFb0\u0000\u0002@_%>q";
        objectArray[93] = "_p3pEp\u0005oq\u001e\u00bf\u001d\u00005(w\u000b,\u0003t$ ";
        objectArray[94] = "\u001ed>\tE!\u001bm4Yt'Les9D\"\u0018k>^\u0010+\u0011d\u000f";
        objectArray[95] = "-jR\u0003zMwu\u0010m\u038f %/M\u00127\u001c{\u007f\u0016V# '~\u0010\r|YljWTF";
        objectArray[96] = "zF); IgB4aBA\u001aR+x.Uz\u0000:ez/j\u0007hv}JdI(\n";
        objectArray[97] = "+\u0017\u0013\u0017;T)P\u0013\u0016X\f4\u0015\u0017\u001e4>cXJAdi)VN\u0005g\f'\u0018\u000ey";
        objectArray[98] = "%u\u001abkO |\u00102ZOs\u007fm?*S\u001at\u0014k&\u0010\u007fzZ+Z";
        objectArray[99] = ">?l1o\u0013:9$!\u0002Hgmu:\u0002\u0018h8|z{S|\u007f%@";
        objectArray[100] = "\fW?w\u0015uQ\u0015h:yu\u0004L;:\u0014\u0019\u0019\u0017o:F|\u0017Y/F";
        objectArray[101] = "\u0011\u007f\u001cM\u000eR\u0002 \u0016Om_\u001e/z\u0002\u000e\u000f\fr\u001dV\u0007\u0006\u0003C\n\rTJM&\u0004C\u00146";
        objectArray[102] = "zE_qrw Z\u001d\u001f\u0146\u001a%\u0000Dv<+&AH!";
        objectArray[103] = "\u0003\tp\u0017\u000b)\u0006I.R3(\u0005^w\u0001dz^\u000f.R3!^PiU\\$\u001e\u000e,";
        objectArray[104] = "\u001e}\u0013A\n&\u0003y\u000e\u001bh\u0490~sTI\u0014\u007f\u001b}\u001a\th \u0000{Z\u0012\u000e=\u0004f\u0000p";
        objectArray[105] = "AQQ\\a'EW\u0019L\f~\u0010\u0002!\u001do.\u0002_FIf'\rnQ\u00125kC\u000b_\\u\u0017";
        objectArray[106] = "\u0004|\t12)\u0006 \u0011;P?V!:54V\u0005)\u001f`7*H$\u001d!P&\u0005t\u000fn5(K4s";
        objectArray[107] = "{0\u0019\u001aW%87\u0006Mhd<-{_S{xn\u0019G\u0014&>QKCQbp6\u001fJXmAa\u0018\u0019\u0016-&5\u0011\u0010\u0019\u001c";
        objectArray[108] = "w\u001d]\u001a&$&GRWX6q^!G#&fC\u0015V9*z\"\u0015\u001aeq`^\fT`'\u001c\u0019\u0006\u00128weR\u0012UaM";
        objectArray[109] = "z(\u0015t\u0019Zxt\r~{N t\u0006n{\u001e/!\u000f.\u0002U;fV\u0014";
        objectArray[110] = "qe\"#[)n\u007fv4;\u04b9\u000fxq>A/`}1`\u0004\u0017";
        objectArray[111] = "uY\u000e((6|]\\.P!u\u001f_0+L<\u0001\u000f*a+h\b\u0006%P<3[Jk52}\u001b6";
        objectArray[112] = "eO\u000ee'8xK\u0013?E\u03ba\u0005AIm9a`O\u0007-E.:\b\nk  tHv4;&4S\u0010)?;n1";
        objectArray[113] = "V.\u007fxK7\f1=\u0016\u045bZY`\u007fv\u0015%[<g|";
        objectArray[114] = "\u0017;*^F2M$h0\u01f2_K*jK\u0019'E;7@";
        objectArray[115] = "]J8D\u0004^CJ3DhTK\u0017h\u001c\u0001W1\u00042\u001dQ\fS\u001cu@\u00173";
        objectArray[116] = "Lx\\O\u0005~O\u007f\t\u0019gtM>hI\u0003fMB\u0006C^e\u0011%RJWj ";
        objectArray[117] = "\u001e\u000bg(3\u001aD\u0014%F\u0192w@\u0011#\u007f~\u0019\u0012J,7";
        objectArray[118] = "Z*\tVDk_.Y_(bCqKSR`XsI:\u00112\u001f+\b]MiTf\n";
        objectArray[119] = "5Or{U.d\u0015}6+&%<8\"D(?\u0016-K[xg\f}.U6'p";
        objectArray[120] = "Mby\n`sEaq]\u0011f\u0011b#Wkx|:vJ`nL>p\u0002p";
        objectArray[121] = ";MJ$<~&IW~^\u01f7[RT~4''XBl4\u0018;MJ$<~&IW~^";
        objectArray[122] = "\u001b\u000f@L/FA\u0010\u0002\"\u03d9+DJ[Ka\u001aG\u000bW\u001c";
        objectArray[123] = "J\u001d<}f=\u0012\u001agi\u001a5E\u0018n\u0018x/\u0017\ned%6TI\u0002#qwHK{he0\u0011q";
        objectArray[124] = "\u001f ]\u00012QE?\u001fo\u00ec<McA\u0010mX^<K\u0012";
        objectArray[125] = "K\u001f%PbDO\u0019m@\u000f\u0015\nM/Hs\u0013\f jP>DG@oY4\u0014v";
        objectArray[126] = "'HE>E;:LXd'\u04aaGF\u00026[b\"HLv'=9N\fmA =SV\u000f";
        objectArray[127] = " 7?uKa#0j#)\u01e0L}j#U;)s$c)?'55 Pt3rl\u001a";
        objectArray[128] = ":LCcp\f`S\u0001\r\u049daf]\u0003v/\u0019hL^}";
        objectArray[129] = "\u0010O\u0016\u001b%t\u0019KD\u001d]D-=e$\u0019O2(.\u001ef6\u0015\fT\u0017bd\u0013";
        objectArray[130] = "\u0016`23@QDq/g:T\u0011f 8VfA$zo:NG}y`XV\u0000 ?_";
        objectArray[131] = "e]f2\b\u0007xY{hj\u04df\u0005S!:\u0016^`]ozj\u0001{[/a\f\u001c\u007fFu\u0003";
        objectArray[132] = "u\u0014\u0006{M?u\u0001Z|=$7>\u0007`A4L\u0003]!Az)\r\u0013a=";
        objectArray[133] = "Paa\u0000inSf4V\u000b\u03d0<+4Vw4Y%z\u0016\u000b";
        objectArray[134] = "t(B:Fw)j\u0015w*va6PwQ\u001bah\u0012w\u0015~o&R\u000b";
        objectArray[135] = "$\u0016;,\u001a\u007f%K}0\u007fsu\r\t:\u0003}d\u0010)'\u007f\"$\u0013?=\u001bez\u001a/\\B#h\u0000)lF% \u0010D";
        objectArray[136] = "\u000bB!\u001aS+]X!\u0010h+]B_\u0011\u000b}N\u000f8E\u0002tA>oBQ:\u0001Y;KX50";
        objectArray[137] = "\u001f/p(\u007f@\u001f:,/\u000fBA,pK?Y\u001f6%,kP\u00169\u0014";
        objectArray[138] = "&XP\u0012\u000b\u0006#\u0018\u000eW3\u0007 \u000fW\u0004dU{^\u000eV3\u000e{\u0001IP\\\u000b;_\f";
        objectArray[139] = ")\u0006!'\u0007\u001bs\u0019cI\u0429v{E=6X\u0012h\u001a74";
        objectArray[140] = "\u0003/@!PS\n+\u0012'(`>Px$\u0013\u0011\u0006l\u0002-\u0017C\u0000";
        objectArray[141] = "p\t\u0002\r\u000b9cV\b\u000fh&~I:\u0013\u0013<yT\u0000\u0013\u0014,\u0013T\u0002\u0019\u0002bo^\u0014\u000b\u0002]p\t\u0002\r\u000b9cV\b\u000fh";
        objectArray[142] = "k[Hh@*1D\n\u0006\u0381G0^@j\u0006'bO]>|7e\u001dN9\u00199+]2";
        objectArray[143] = ";\u0003v`\u0001zi\u0012k4{\u007f<\u0005dk\u0017MlI:0{}k\u001a~4\u0014x+D;\f";
        objectArray[144] = "\u007f\u0005=L68`\u0006\"M]%\u0006\u001dq\nauz\u0004?\u000f7\t~U|\u000b!ug\u001by]]";
        objectArray[145] = "L]#Y\u0010)\u0016Ba7\u0242D\u0013\u00188^^u\u0010Y4\t";
        objectArray[146] = "\u0007\u0014\\3QRS\u0011]!\u000e,QAO\u0007XP_PBJTVL@I*\u0006GQ\u00143";
        objectArray[147] = "5\nw<Z\u0004<\u000e%:\"!\fp\u0013\rf?\u0017mO9\u0019F0I50\u001d\u00146";
        objectArray[148] = "bC\u000b~\u000fc0\u0018\u00046~v`Zk&\u0005lgGQ&\u0002|\rGS,\u00142qME>\u0014\rbC\u000b~\u000fc0\u0018\u00046~";
        objectArray[149] = "NW\"g<zSS?=^\u03aa.L;?f\u007fLRf$/\u001cNW\"g<zSS?=^";
        objectArray[150] = "V{\u0002ak0\fd@\u000f\u04c8]\\x\u00064l2\nb\u0006>";
        objectArray[151] = "@<QC#4D:\u0019SNe\u0006NDJ2u}s\u001e\u000b2;\u0018}PKN";
        objectArray[152] = "/n8:PC,/4m\"\t,(\u00072Y\u0013+5=2^\u0003A5?8HM=?)*Hr/n8:PC,/4m\"";
        objectArray[153] = "96G$p3*iM&\u00130<AA2u87\nZ6l'?r_jn3Zi\u001d=l4>zB7nW";
        objectArray[154] = "\u00133\"ZXh\u001b0*\r)sE2u\u0010l\u007fN;\u0012\u0007G\"Y5j\tV\u007fR";
        objectArray[155] = "2p|Im%70\"\fU$4'{_\u0002vov!\u000bU-o)e\u000b:(/w ";
        objectArray[156] = "dS.Q\u0011m?\u0017hTR\u0000<\u0011\u000bQMe0!0UGz\u0006\u001b1ZMl]\u001ah\b\\?8\u0014&H ";
        objectArray[157] = "R$UznZ@`\u0000~\u0015\u052d-c\u0006cdU\u001dg\u0000+t";
        objectArray[158] = "\u0003?7(S\t\u001co7sj\u001d\u001e\"n+\u0006/Mo>wj\t\u00194o+T\u0007C&uL";
        objectArray[159] = "z\u007f)n^, `k\u0000\u01ccA(<5\u007f\u0001%;c?}";
        objectArray[160] = "vz^\u0019\u001czx L\u0003{!jlT\u001f\u0017\u00138!\fI{5}.M\u001bBy=w_x";
        objectArray[161] = "m\u0001<oZ\u0010\u007fX'/$E|\u0019\u0018~@G\u0011\u0000)v\u0015F}]k!X*";
        objectArray[162] = "psIwJ\u007fxpA ;d&r\u001e=;`$(@6U2\u007f'\b";
        objectArray[163] = "S3\u000e,*S\t,LB\u04e2>X-\u0016x)\u0007\u001b*\t/";
        objectArray[164] = "9\u0000Mh&By\u0005\u00055+y{STc:\u0004dU4k7\u00108[Vuj\u000bq8\u000fen\u0019:ADq)@\u0000";
        objectArray[165] = "\u0005@\u0002O\u000fj__@!\u00cf\u0007YQBZP\u007fW@\u001fQ";
        objectArray[166] = "\fp\u0000Eaj\fp\u0017\b\u001f\u0257q}ZEndAy\\\r~\t";
        objectArray[167] = "]^c!\u0018&^\u001fovjpU/b!\fx^dg)\u0003/P\u0006yt\u0018f3\n8)\u0003e\u0002\ty%T\u0017";
        objectArray[168] = "\u0001|;0\u001ct\u0004xk9pR2\u0012@\u00177Y%\u000bY\u001c1]6\u0006\u0001\"N,\u0013.c'J|\u001a";
        objectArray[169] = "YKE\u0003\u0010}DOXYr\u03df9E\u0002\u000b\u000e$\\KLKrk\u0006\fA\r\u0017eHL=BM\"E\nXL\u0003b9E\u0002\u000b\u000e$\\KLKrk\u0006\fA\r\u0017eHL=R\fc\bW[O\b~R5";
        Object[] objectArray2 = objectArray;
        objectArray[170] = "My@M;\u001b\u0017f\u0002#\u03fav\u0012<[JuG\u0011}W\u001d";
    }

    private static Class calcClass_880(long l, long l2) {
        Class<?> clazz = null;
        int n = EntitylistHudElement.calcInt_1223(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntitylistHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_3[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2640(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2641(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2642(long l, long l2) {
        int n = EntitylistHudElement.calcInt_1223(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_3[n];
            int n2 = string.indexOf(8);
            Class clazz = EntitylistHudElement.calcClass_880(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntitylistHudElement.calcClass_880(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntitylistHudElement.calcField_2640(clazz3, string2, clazz2)) != null) {
                    EntitylistHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntitylistHudElement.calcField_2641(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntitylistHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntitylistHudElement.calcClass_880(869048281413682L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2640(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2641(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2642(long l, long l2) {
        int n = EntitylistHudElement.calcInt_1223(l, l2);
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
                String string2 = listOfString_3[n];
                int n3 = string2.indexOf(8);
                clazz3 = EntitylistHudElement.calcClass_880(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntitylistHudElement.calcClass_880(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntitylistHudElement.calcMethod_2640(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntitylistHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntitylistHudElement.calcClass_880(869048281413682L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntitylistHudElement.calcMethod_2641(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntitylistHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntitylistHudElement.calcClass_880(869048281413682L, 0L);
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

    private static MethodHandle calcMethodHandle_880(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d4' || c == 'U' || c == '\u00d9' || c == '\u00e4') {
                field = EntitylistHudElement.calcField_2642(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntitylistHudElement.calcMethod_2642(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'l' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1230(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntitylistHudElement.calcMethodHandle_880(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1403(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntitylistHudElement.class, "calcObject_1229", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntitylistHudElement.class, "calcInt_1222", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(EntitylistHudElement.class, "calcObject_1230", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

