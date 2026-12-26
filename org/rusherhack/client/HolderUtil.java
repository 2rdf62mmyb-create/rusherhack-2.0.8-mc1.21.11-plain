/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import com.google.common.collect.ImmutableList;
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
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.BottleItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.FoodOnAStickItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EmptyMapItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.EnderEyeItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.KnowledgeBookItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.WritableBookItem;
import net.minecraft.world.item.PlaceOnWaterBlockItem;
import net.minecraft.world.item.WrittenBookItem;
import net.minecraft.world.level.storage.loot.predicates.CompositeLootItemCondition;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.EntityGetter;
import net.minecraft.world.level.Level;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.data.loot.packs.VanillaBlockLoot;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.entity.ItemSteerable;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.item.BundleItem;
import net.minecraft.world.item.SpyglassItem;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.world.level.storage.loot.entries.CompositeEntryBase;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.InstrumentItem;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.component.predicates.DataComponentPredicate;
import net.minecraft.core.component.predicates.DataComponentPredicates;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.core.component.DataComponentGetter;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.BlockHitResultUtil;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.LootParamsUtil;
import org.rusherhack.client.StringBufferUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.world.IMixinBucketItem;
import org.rusherhack.client.api.accessors.world.IMixinInstrumentItem;
import org.rusherhack.client.api.accessors.world.level.storage.loot.IMixinLootPool;
import org.rusherhack.client.api.accessors.world.level.storage.loot.IMixinLootTable$Builder;
import org.rusherhack.client.api.accessors.world.level.storage.loot.entries.IMixinCompositeEntryBase;
import org.rusherhack.client.api.accessors.world.level.storage.loot.entries.IMixinLootPoolEntryContainer;
import org.rusherhack.client.api.accessors.world.level.storage.loot.entries.IMixinLootPoolSingletonContainer;
import org.rusherhack.client.api.accessors.world.level.storage.loot.functions.IMixinApplyBonusCount;
import org.rusherhack.client.api.accessors.world.level.storage.loot.predicates.IMixinCompositeLootItemCondition;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.FastUse;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class HolderUtil
implements Globals {
    private static final HashSet<Block> CONST_4117;
    private static final HashSet<Block> CONST_4118;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public static boolean calcBool_160(BlockPos class_23382, InteractionHand class_12682, boolean bl, boolean bl2) {
        BlockHitResult class_39652;
        long l = longValue ^ 0x6F7F2DF8FB62L;
        int n = BlockHitResultUtil.getInt_98();
        boolean bl3 = bl;
        BlockPos class_23383 = class_23382;
        double d = PlayerUtils.getBlockReach();
        boolean bl4 = bl2;
        boolean bl5 = bl3;
        BlockPos class_23384 = class_23383;
        BlockHitResult class_39653 = class_39652 = HolderUtil.calcclass_3965_7(class_23384, bl5, bl4, d);
        if (n != 0) {
            if (class_39653 == null) {
                return (3 & 4) != 0;
            }
            class_39653 = class_39652;
        }
        boolean bl6 = 3 & 4;
        InteractionHand class_12683 = class_12682;
        BlockHitResult class_39654 = class_39653;
        return HolderUtil.calcBool_163(class_39654, class_12683, bl6);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        longValue = VectorUtil.calcUtil3_2(2500718167234670882L, -8774246961171522225L, MethodHandles.lookup().lookupClass()).calcLong_10(78873824127142L);
        long l = longValue ^ 0x13C49CECA1F8L;
        listOfObject = new Object[296];
        listOfString_2 = new String[296];
        HolderUtil.doVoid_1097();
        map = new HashMap(13);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u0095\u00d7L\u001edD\u00b8WV\u00caO\u00e9\u0081\u00af\u00ee\u00120?O\u00b7\u00a6_\u00a5(n$\u00e5&\u00d7\u00b4\u00bb\u00a5Jf\u00a53R\u0013\u00b6\u00cet\u00ab\u009d7zS\u00b6\u00fc\u001a\u009f\u0097q\u00d4\u0085\u00ce\u0081\u001avW\u00ee\u0093^\u0086+\u00b58@w$$9'3\u001c\u00a2F\u00beVOe\u00e5\u00ec\u00c2VT]\u00c6\u00b8\u00a3\u00db\u00f3\u00dc;\b\u00daV6Tth8\u00a8\r8t50\u0091\u000ew5+\u00e5\u00eb'c\u0095\u00f37\u00b0\u00e5\u0084";
        int n2 = "\u0095\u00d7L\u001edD\u00b8WV\u00caO\u00e9\u0081\u00af\u00ee\u00120?O\u00b7\u00a6_\u00a5(n$\u00e5&\u00d7\u00b4\u00bb\u00a5Jf\u00a53R\u0013\u00b6\u00cet\u00ab\u009d7zS\u00b6\u00fc\u001a\u009f\u0097q\u00d4\u0085\u00ce\u0081\u001avW\u00ee\u0093^\u0086+\u00b58@w$$9'3\u001c\u00a2F\u00beVOe\u00e5\u00ec\u00c2VT]\u00c6\u00b8\u00a3\u00db\u00f3\u00dc;\b\u00daV6Tth8\u00a8\r8t50\u0091\u000ew5+\u00e5\u00eb'c\u0095\u00f37\u00b0\u00e5\u0084".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = HolderUtil.calcString_1145(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        listOfString = stringArray;
        listOfString_1 = new String[3];
        CONST_4118 = new HashSet();
        CONST_4117 = new HashSet();
        VanillaBlockLoot class_24302 = new VanillaBlockLoot(VanillaRegistries.method_46817());
        try {
            BiConsumer<ResourceKey, LootTable.class_53> biConsumer = (class_53212, class_532) -> {
                long l = longValue ^ 0x2E48DB8A1B0AL;
                int n = BlockHitResultUtil.getInt_99();
                ResourceKey class_53213 = class_53212;
                try {
                    LootTable.class_53 class_533;
                    ResourceKey class_53214 = class_53213;
                    ResourceKey class_53215 = class_53213;
                    Identifier class_29602 = class_53215.method_29177();
                    long cfr_ignored_0 = 0x34345172EB6E8735L ^ l;
                    String string = "5+8$<4x";
                    String string2 = "";
                    String string3 = "blocks/";
                    String string4 = class_29602.method_12832();
                    String string5 = string4.replace(string3, string2);
                    Identifier class_29603 = class_53214.method_29177();
                    Identifier class_29604 = class_29603.method_45136(string5);
                    DefaultedRegistry class_79222 = BuiltInRegistries.BLOCK;
                    Optional optional = ((Registry)class_79222).method_10223(class_29604);
                    Holder.class_6883 class_68832 = (Holder.class_6883)optional.get();
                    class_53212 = (Block)class_68832.value();
                    IMixinLootTable$Builder iMixinLootTable$Builder = (IMixinLootTable$Builder)class_532;
                    ImmutableList.Builder<LootPool> builder = iMixinLootTable$Builder.getPools();
                    ImmutableList immutableList = builder.build();
                    class_532 = immutableList.iterator();
                    while (((Iterator)(class_533 = class_532)).hasNext()) {
                        LootTable.class_53 RootSpectatorMenuCategory = class_532;
                        LootPool class_552 = (LootPool)((Iterator)RootSpectatorMenuCategory).next();
                        ResourceKey class_53216 = Enchantments.FORTUNE;
                        LootPool BatModel = class_552;
                        boolean bl = HolderUtil.calcBool_162(BatModel, (ResourceKey<Enchantment>)class_53216);
                        if (n == 0) {
                            if (bl) {
                                ResourceKey class_53217 = class_53212;
                                HashSet<Block> hashSet = CONST_4117;
                                hashSet.add((Block)class_53217);
                            }
                            ResourceKey class_53218 = Enchantments.SILK_TOUCH;
                            LootPool BoatModel = class_552;
                            bl = HolderUtil.calcBool_162(BoatModel, (ResourceKey<Enchantment>)class_53218);
                        }
                        if (n != 0) continue;
                        if (!bl) continue;
                        ResourceKey class_53219 = class_53212;
                        HashSet<Block> hashSet = CONST_4118;
                        bl = hashSet.add((Block)class_53219);
                    }
                }
                catch (Throwable throwable) {
                    ResourceKey class_532110 = class_53213;
                    long cfr_ignored_1 = 0x33D1481C19FF5A08L ^ l;
                    Object[] objectArray = new Object[2 ^ 3];
                    objectArray[5 >> 3] = throwable;
                    Object[] objectArray2 = objectArray;
                    String string = "Failed to load data for block: " + String.valueOf(class_532110.method_29177());
                    Logger logger = JsonConfigurationUtil.CONST_4230;
                    ((ILog)logger).warn(string, objectArray2);
                }
            };
            VanillaBlockLoot class_24303 = class_24302;
            ((BlockLootSubProvider)class_24303).method_10399(biConsumer);
            return;
        }
        catch (Throwable throwable) {
            long cfr_ignored_0 = 0x7E3DAAEF4F6E3DD8L ^ l;
            String string2 = "[TtYxQ=Ar\u0015qZ|Q=WqZ~^=Q|A|";
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 ^ 3] = throwable;
            Object[] objectArray2 = objectArray;
            String string3 = "Failed to load block data";
            Logger logger = JsonConfigurationUtil.CONST_4230;
            ((ILog)logger).warn(string3, objectArray2);
            HolderUtil.listOfString[0] = "Rrl\u00cbL\u00cd:\u00f8";
            HolderUtil.listOfString_2[11] = "java/lang/Boolean";
            HolderUtil.listOfString_2[16] = "java/lang/Void";
            HolderUtil.listOfString_2[22] = "java/lang/Integer";
            HolderUtil.listOfString_2[54] = "java/lang/Double";
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean calcBool_161(ItemStack var0, @Nullable HitResult var1_1) {
        block94: {
            block95: {
                block92: {
                    block93: {
                        block86: {
                            block87: {
                                block88: {
                                    block89: {
                                        block90: {
                                            block91: {
                                                block80: {
                                                    block81: {
                                                        block84: {
                                                            block85: {
                                                                block82: {
                                                                    block83: {
                                                                        block78: {
                                                                            block79: {
                                                                                block76: {
                                                                                    block77: {
                                                                                        block74: {
                                                                                            block75: {
                                                                                                block73: {
                                                                                                    var2_2 = HolderUtil.longValue ^ 49303168193306L;
                                                                                                    var8_4 = var5_3 = var0;
                                                                                                    var0 = var8_4.method_7909();
                                                                                                    var4_5 = BlockHitResultUtil.getInt_99();
                                                                                                    if (var1_1 == null) ** GOTO lbl-1000
                                                                                                    var11_6 = var1_1;
                                                                                                    var14_7 = var11_6.method_17783();
                                                                                                    switch (StringBufferUtil.CONST_4127[((Enum)var14_7).ordinal()]) {
                                                                                                        case 1: {
                                                                                                            while (false) {
                                                                                                            }
                                                                                                            var6_8 = (EntityHitResult)var1_1;
                                                                                                            var23_9 = var6_8;
                                                                                                            var7_10 = var23_9.method_17782();
                                                                                                            v0 = var5_3;
                                                                                                            break;
                                                                                                        }
                                                                                                        case 2: {
                                                                                                            var6_8 = (BlockHitResult)var1_1;
                                                                                                            var26_11 = var6_8;
                                                                                                            var7_10 = var26_11.method_17777();
                                                                                                            var29_12 = var5_3;
                                                                                                            v1 = var29_12.method_7960();
                                                                                                            if (var4_5 != 0) ** GOTO lbl30
                                                                                                            if (v1) ** GOTO lbl34
                                                                                                            v2 = Globals.Minecraft;
                                                                                                            if (var4_5 != 0) ** GOTO lbl35
                                                                                                            var38_13 = v2;
                                                                                                            var41_14 = var38_13.player;
                                                                                                            v1 = ((Player)var41_14).method_21823();
lbl30:
                                                                                                            // 2 sources

                                                                                                            if (v1) {
                                                                                                                v0 = var5_3;
                                                                                                                break;
                                                                                                            }
lbl34:
                                                                                                            // 3 sources

                                                                                                            v2 = Globals.Minecraft;
lbl35:
                                                                                                            // 2 sources

                                                                                                            var50_15 = v2;
                                                                                                            var54_16 = var7_10;
                                                                                                            var53_17 = var50_15.level;
                                                                                                            var57_18 = var1_1 = ((Level)var53_17).method_8320(var54_16);
                                                                                                            var61_19 = ((BlockBehaviour.class_4971)var57_18).method_26204();
                                                                                                            var60_20 = FastUse.CONST_1052;
                                                                                                            v3 = var60_20.contains(var61_19);
                                                                                                            if (var4_5 != 0) ** GOTO lbl47
                                                                                                            if (v3 == 0) ** GOTO lbl48
                                                                                                            v3 = 2 ^ 3;
lbl47:
                                                                                                            // 2 sources

                                                                                                            return (boolean)v3;
                                                                                                        }
lbl48:
                                                                                                        // 2 sources

                                                                                                        default: lbl-1000:
                                                                                                        // 2 sources

                                                                                                        {
                                                                                                            v0 = var5_3;
                                                                                                        }
                                                                                                    }
                                                                                                    var70_21 = v0;
                                                                                                    v4 = var70_21.method_7960();
                                                                                                    if (var4_5 == 0) {
                                                                                                        if (v4) {
                                                                                                            return 3 >> 2;
                                                                                                        }
                                                                                                        var80_22 = DataComponents.FOOD;
                                                                                                        var79_23 = var5_3;
                                                                                                        v4 = ((DataComponentHolder)var79_23).method_57826(var80_22);
                                                                                                    }
                                                                                                    if (var4_5 != 0) break block73;
                                                                                                    if (v4) {
                                                                                                        var86_24 = Globals.Minecraft;
                                                                                                        var90_25 = DataComponents.FOOD;
                                                                                                        var89_26 = var5_3;
                                                                                                        var93_27 = (FoodProperties)((DataComponentHolder)var89_26).method_58694(var90_25);
                                                                                                        var97_28 = var93_27.canAlwaysEat();
                                                                                                        var96_29 = var86_24.player;
                                                                                                        return ((Player)var96_29).method_7332(var97_28);
                                                                                                    }
                                                                                                    v5 = var5_3;
                                                                                                    if (var4_5 != 0) break block74;
                                                                                                    var103_30 = v5;
                                                                                                    v4 = ItemUtils.isArmor(var103_30);
                                                                                                }
                                                                                                if (v4) break block75;
                                                                                                var109_31 = var5_3;
                                                                                                v6 = ItemUtils.isElytra(var109_31);
                                                                                                if (var4_5 != 0) break block76;
                                                                                                if (!v6) break block77;
                                                                                            }
                                                                                            var118_32 = Globals.Minecraft;
                                                                                            var121_33 = Globals.Minecraft;
                                                                                            var125_34 = var5_3;
                                                                                            var124_35 = var121_33.player;
                                                                                            var129_36 = ((LivingEntity)var124_35).method_32326(var125_34);
                                                                                            var128_37 = var118_32.player;
                                                                                            v5 = ((LivingEntity)var128_37).method_6118(var129_36);
                                                                                        }
                                                                                        var6_8 = v5;
                                                                                        var135_38 = v5;
                                                                                        v7 = LootParamsUtil.calcBool_174(var135_38);
                                                                                        if (var4_5 == 0) {
                                                                                            if (!v7) {
                                                                                                var142_39 = var6_8;
                                                                                                var141_40 = var5_3;
                                                                                                v7 = ItemStack.method_7973((ItemStack)var141_40, (ItemStack)var142_39);
                                                                                                if (var4_5 == 0) {
                                                                                                    if (!v7) {
                                                                                                        return 5 >> 2;
                                                                                                    } else {
                                                                                                        ** GOTO lbl-1000
                                                                                                    }
                                                                                                }
                                                                                            } else lbl-1000:
                                                                                            // 3 sources

                                                                                            {
                                                                                                v7 = false;
                                                                                            }
                                                                                        }
                                                                                        return v7;
                                                                                    }
                                                                                    v6 = var0 instanceof BoatItem;
                                                                                }
                                                                                if (var4_5 == 0) {
                                                                                    if (v6) {
                                                                                        var157_41 = Globals.Minecraft;
                                                                                        var160_42 = Globals.Minecraft;
                                                                                        var163_45 = var157_41.level;
                                                                                        var164_44 = var160_42.player;
                                                                                        var165_43 = ClipContext.class_242.ANY;
                                                                                        var168_46 = Item.method_7872((Level)((Level)var163_45), (Player)((Player)var164_44), (ClipContext.class_242)var165_43);
                                                                                        if (var168_46.method_17783() != HitResult.class_240.MISS) {
                                                                                            return (boolean)(4 ^ 5);
                                                                                        }
                                                                                        return false;
                                                                                    }
                                                                                    v6 = var0 instanceof BottleItem;
                                                                                }
                                                                                if (var4_5 == 0) {
                                                                                    if (v6) {
                                                                                        var180_47 = Globals.Minecraft;
                                                                                        v8 = var180_47.level;
                                                                                        if (var4_5 == 0) {
                                                                                            var186_48 = Globals.Minecraft;
                                                                                            var189_49 = var186_48.player;
                                                                                            var193_50 = 2.0;
                                                                                            var192_51 = ((Entity)var189_49).method_5829();
                                                                                            var200_52 = (Predicate<AreaEffectCloud>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$willItemInteract$0(net.minecraft.world.entity.AreaEffectCloud ), (Lnet/minecraft/AreaEffectCloud;)Z)();
                                                                                            var197_55 = v8;
                                                                                            var198_54 = AreaEffectCloud.class;
                                                                                            var199_53 = var192_51.method_1014(var193_50);
                                                                                            var203_56 = ((EntityGetter)var197_55).method_8390(var198_54, var199_53, var200_52);
                                                                                            if (!var203_56.isEmpty()) {
                                                                                                return (boolean)(4 ^ 5);
                                                                                            }
                                                                                            var212_57 = Globals.Minecraft;
                                                                                            v8 = var212_57.level;
                                                                                        }
                                                                                        var215_58 = Globals.Minecraft;
                                                                                        var218_61 = v8;
                                                                                        var219_60 = var215_58.player;
                                                                                        var220_59 = ClipContext.class_242.SOURCE_ONLY;
                                                                                        var223_62 = Item.method_7872((Level)((Level)var218_61), (Player)((Player)var219_60), (ClipContext.class_242)var220_59);
                                                                                        if (var223_62.method_17783() != HitResult.class_240.MISS) {
                                                                                            return (boolean)(4 ^ 5);
                                                                                        }
                                                                                    }
                                                                                    v6 = var0 instanceof BowItem;
                                                                                }
                                                                                if (var4_5 == 0) {
                                                                                    if (v6) {
                                                                                        var232_63 = Globals.Minecraft;
                                                                                        var236_64 = var5_3;
                                                                                        var235_65 = var232_63.player;
                                                                                        var239_66 = ((Player)var235_65).method_18808(var236_64);
                                                                                        v9 = var239_66.method_7960();
                                                                                        if (var4_5 == 0) {
                                                                                            if (!v9) {
                                                                                                return (boolean)(2 ^ 3);
                                                                                            }
                                                                                            v9 = false;
                                                                                        }
                                                                                        return v9;
                                                                                    }
                                                                                    v6 = var0 instanceof BucketItem;
                                                                                }
                                                                                if (var4_5 == 0) {
                                                                                    if (v6) {
                                                                                        var6_8 = (BucketItem)var0;
                                                                                        var254_67 = Globals.Minecraft;
                                                                                        var257_68 = Globals.Minecraft;
                                                                                        var266_72 = var254_67.level;
                                                                                        var267_71 = var257_68.player;
                                                                                        var260_69 = (IMixinBucketItem)var6_8;
                                                                                        var268_70 = var260_69.getContent() == Fluids.EMPTY ? ClipContext.class_242.SOURCE_ONLY : ClipContext.class_242.NONE;
                                                                                        var271_73 = Item.method_7872((Level)((Level)var266_72), (Player)((Player)var267_71), (ClipContext.class_242)var268_70);
                                                                                        if (var271_73.method_17783() != HitResult.class_240.MISS) {
                                                                                            return (boolean)(2 ^ 3);
                                                                                        }
                                                                                        return false;
                                                                                    }
                                                                                    v6 = var0 instanceof BundleItem;
                                                                                }
                                                                                if (var4_5 != 0) break block78;
                                                                                if (!v6) break block79;
                                                                                var281_74 = DataComponents.BUNDLE_CONTENTS;
                                                                                var280_75 = var5_3;
                                                                                var6_8 = (BundleContents)((DataComponentHolder)var280_75).method_58694(var281_74);
                                                                                v10 = var6_8;
                                                                                if (var4_5 != 0) ** GOTO lbl195
                                                                                if (v10 != null) {
                                                                                    v10 = var6_8;
lbl195:
                                                                                    // 2 sources

                                                                                    var287_76 = v10;
                                                                                    v11 = var287_76.method_57429();
                                                                                    if (var4_5 == 0) {
                                                                                        if (!v11) {
                                                                                            return 3 >> 1;
                                                                                        } else {
                                                                                            ** GOTO lbl-1000
                                                                                        }
                                                                                    }
                                                                                } else lbl-1000:
                                                                                // 3 sources

                                                                                {
                                                                                    v11 = false;
                                                                                }
                                                                                return v11;
                                                                            }
                                                                            v6 = var0 instanceof CrossbowItem;
                                                                        }
                                                                        if (var4_5 != 0) break block80;
                                                                        if (!v6) break block81;
                                                                        var299_77 = var5_3;
                                                                        v12 = CrossbowItem.method_7781((ItemStack)var299_77);
                                                                        if (var4_5 != 0) break block82;
                                                                        if (v12) break block83;
                                                                        var308_78 = Globals.Minecraft;
                                                                        var312_79 = var5_3;
                                                                        var311_80 = var308_78.player;
                                                                        var315_81 = ((Player)var311_80).method_18808(var312_79);
                                                                        v13 = var315_81.method_7960();
                                                                        if (var4_5 != 0) break block84;
                                                                        if (v13) break block85;
                                                                    }
                                                                    v12 = true;
                                                                }
                                                                return v12;
                                                            }
                                                            v13 = false;
                                                        }
                                                        return v13;
                                                    }
                                                    v6 = var0 instanceof FireworkRocketItem;
                                                }
                                                if (var4_5 == 0) {
                                                    if (v6) {
                                                        var330_82 = Globals.Minecraft;
                                                        var333_83 = var330_82.player;
                                                        return ((LivingEntity)var333_83).method_6128();
                                                    }
                                                    v6 = var0 instanceof FoodOnAStickItem;
                                                }
                                                if (var4_5 == 0) {
                                                    if (v6) {
                                                        var342_84 = Globals.Minecraft;
                                                        var345_85 = var342_84.player;
                                                        return ((Entity)var345_85).method_49694() instanceof ItemSteerable;
                                                    }
                                                    v6 = var0 instanceof InstrumentItem;
                                                }
                                                if (var4_5 == 0) {
                                                    if (v6) {
                                                        var6_8 = (InstrumentItem)var0;
                                                        var354_86 = Globals.Minecraft;
                                                        var357_87 = var354_86.player;
                                                        var362_88 = ((Entity)var357_87).method_56673();
                                                        var361_89 = var5_3;
                                                        var360_90 = (IMixinInstrumentItem)var6_8;
                                                        var365_91 = var360_90.invokeGetInstrument(var361_89, (HolderLookup.class_7874)var362_88);
                                                        return var365_91.isPresent();
                                                    }
                                                    v6 = var0 instanceof KnowledgeBookItem;
                                                }
                                                if (var4_5 == 0) {
                                                    if (v6) {
                                                        var373_92 = List.of();
                                                        var372_93 = DataComponents.RECIPES;
                                                        var371_94 = var5_3;
                                                        var376_95 = (List)((DataComponentHolder)var371_94).method_58695(var372_93, var373_92);
                                                        v14 = var376_95.isEmpty();
                                                        if (var4_5 == 0) {
                                                            if (!v14) {
                                                                return (boolean)(3 & 5);
                                                            }
                                                            v14 = false;
                                                        }
                                                        return v14;
                                                    }
                                                    v6 = var0 instanceof PlaceOnWaterBlockItem;
                                                }
                                                if (var4_5 == 0) {
                                                    if (v6) {
                                                        var391_96 = Globals.Minecraft;
                                                        var394_97 = Globals.Minecraft;
                                                        var397_100 = var391_96.level;
                                                        var398_99 = var394_97.player;
                                                        var399_98 = ClipContext.class_242.SOURCE_ONLY;
                                                        var402_101 = Item.method_7872((Level)((Level)var397_100), (Player)((Player)var398_99), (ClipContext.class_242)var399_98);
                                                        if (var402_101.method_17783() != HitResult.class_240.MISS) {
                                                            return (boolean)(2 ^ 3);
                                                        }
                                                        return false;
                                                    }
                                                    v6 = var0 instanceof TridentItem;
                                                }
                                                if (var4_5 != 0) break block86;
                                                if (!v6) break block87;
                                                var414_102 = var5_3;
                                                v15 = var414_102.method_7919();
                                                var417_103 = var5_3;
                                                v16 = var417_103.method_7936() - (4 ^ 5);
                                                if (var4_5 != 0) break block88;
                                                if (v15 >= v16) break block89;
                                                var426_104 = var5_3;
                                                v17 = LootParamsUtil.calcBool_172(var426_104);
                                                if (var4_5 != 0) break block90;
                                                if (!v17) break block91;
                                                var435_105 = Globals.Minecraft;
                                                var438_106 = var435_105.player;
                                                v15 = ((Entity)var438_106).method_5721();
                                                if (var4_5 != 0) break block88;
                                                if (!v15) break block89;
                                            }
                                            v17 = true;
                                        }
                                        return v17;
                                    }
                                    v15 = false;
                                    v16 = 1;
                                }
                                return v15;
                            }
                            v6 = var0 instanceof EggItem;
                        }
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0 instanceof EmptyMapItem;
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0 instanceof EnderEyeItem;
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0 instanceof EnderpearlItem;
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0 instanceof ExperienceBottleItem;
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0 instanceof FishingRodItem;
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0.equals(net.minecraft.world.item.Items.HONEY_BOTTLE);
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0 instanceof PotionItem;
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0.equals(net.minecraft.world.item.Items.MILK_BUCKET);
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0 instanceof ShieldItem;
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0 instanceof SnowballItem;
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0 instanceof SpyglassItem;
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v6 = var0 instanceof WritableBookItem;
                        if (var4_5 != 0) break block92;
                        if (v6) break block93;
                        v18 = var0 instanceof WrittenBookItem;
                        if (var4_5 != 0) break block94;
                        if (!v18) break block95;
                    }
                    v6 = true;
                }
                return v6;
            }
            v18 = false;
        }
        return v18;
    }

    @Nullable
    public static BlockHitResult calcclass_3965_7(BlockPos class_23382, boolean bl, boolean bl2, double d) {
        int n;
        long l = longValue ^ 0x77E06387E2B5L;
        BlockPos class_23383 = class_23382;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        Vec3 VanillaChestLoot = ((Entity)class_7462).method_33571();
        BlockHitResult class_39652 = null;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        BlockPos class_23384 = class_23383;
        ClientLevel NarrationElementOutput = MonsterRoomFeature.level;
        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23384);
        Direction[] class_2350Array = Direction.values();
        int n2 = class_2350Array.length;
        int n3 = BlockHitResultUtil.getInt_99();
        int n4 = n = 3 >> 2;
        while (n4 < n2) {
            block4: {
                BlockHitResult class_39653;
                double d2;
                block7: {
                    Vec3 PlayerWallHeadBlock;
                    block6: {
                        double d3;
                        block5: {
                            block3: {
                                class_23382 = class_2350Array[n];
                                boolean bl3 = bl2;
                                BlockPos class_23385 = class_23382;
                                BlockPos class_23386 = class_23383;
                                Vec3 VanillaEntityLoot = PlayerWallHeadBlock = BlockHitResultUtil.calcclass_243_6(class_23386, (Direction)class_23385, bl3);
                                Vec3 PlayerHeadBlock = VanillaChestLoot;
                                d2 = PlayerHeadBlock.method_1022(VanillaEntityLoot);
                                d3 = d2 == d ? 0 : (d2 > d ? 1 : -1);
                                if (n3 != 0) break block3;
                                if (d3 > 0 && n3 == 0) break block4;
                                d3 = (double)bl;
                            }
                            if (n3 != 0) break block5;
                            if (d3 == false) break block6;
                            BlockPos class_23387 = class_23382;
                            BlockPos class_23388 = class_23383;
                            d3 = (double)BlockHitResultUtil.calcBool_179(class_23388, (Direction)class_23387);
                        }
                        if (d3 == false && n3 == 0) break block4;
                    }
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                    CollisionContext class_37262 = CollisionContext.method_16195((Entity)((Entity)ChatTypeDecoration));
                    ClipContext.class_242 BlockListReport = ClipContext.class_242.SOURCE_ONLY;
                    ClipContext.class_3960 class_39602 = ClipContext.class_3960.OUTLINE;
                    BlockState class_26803 = class_26802;
                    BlockPos class_23389 = class_23383;
                    Vec3 PoweredBlock = PlayerWallHeadBlock;
                    Vec3 VanillaFishingLoot = VanillaChestLoot;
                    class_23382 = BlockHitResultUtil.calcclass_3965_16(VanillaFishingLoot, PoweredBlock, class_23389, class_26803, class_39602, BlockListReport, class_37262);
                    class_39653 = class_23382;
                    if (n3 != 0) break block7;
                    if (class_39653 == null && n3 == 0) break block4;
                    class_39653 = class_23382;
                }
                class_39652 = class_39653;
                d = d2;
            }
            n4 = ++n;
        }
        return class_39652;
    }

    private static boolean calcBool_162(LootPool object, ResourceKey<Enchantment> class_53212) {
        Object object2;
        Object object3;
        long l = longValue ^ 0x46A1A2808E2AL;
        Object class_552 = object;
        IMixinLootPool iMixinLootPool = (IMixinLootPool)class_552;
        List<LootPoolEntryContainer> list = iMixinLootPool.getEntries();
        object = list.iterator();
        int n = BlockHitResultUtil.getInt_99();
        while (((Iterator)(object3 = object)).hasNext()) {
            LootPoolEntryContainer class_792;
            Object object4 = object;
            LootPoolEntryContainer cfr_ignored_0 = (LootPoolEntryContainer)((Iterator)object4).next();
            ResourceKey<Enchantment> class_53213 = class_53212;
            boolean bl = HolderUtil.calcBool_164(class_792, class_53213);
            while (bl) {
                bl = 5 >> 2;
                if (n != 0) continue;
                return bl;
            }
        }
        IMixinLootPool iMixinLootPool2 = (IMixinLootPool)class_552;
        List<LootItemCondition> list2 = iMixinLootPool2.getConditions();
        object = list2.iterator();
        while (((Iterator)(object2 = object)).hasNext()) {
            LootItemCondition class_53412;
            Object object5 = object;
            LootItemCondition cfr_ignored_1 = (LootItemCondition)((Iterator)object5).next();
            ResourceKey<Enchantment> class_53214 = class_53212;
            boolean bl = HolderUtil.calcBool_170(class_53412, class_53214);
            while (bl) {
                bl = 2 ^ 3;
                if (n != 0) continue;
                return bl;
            }
        }
        return false;
    }

    @Nullable
    public static BlockHitResult calcclass_3965_8(Vec3 VanillaChestLoot, BlockPos class_23382, VoxelShape class_2652, boolean bl, double d, double d2) {
        int n;
        Vec3 PlayerWallHeadBlock;
        int n2;
        block11: {
            block10: {
                boolean bl2;
                block9: {
                    long l = longValue ^ 0x37051C93CADBL;
                    n2 = BlockHitResultUtil.getInt_99();
                    PlayerWallHeadBlock = VanillaChestLoot;
                    BlockPos class_23383 = class_23382;
                    bl2 = WorldUtils.isReplaceble(class_23383);
                    if (n2 != 0) break block9;
                    if (!bl2) break block10;
                    Object var32_10 = null;
                    VoxelShape ClientboundContainerSetSlotPacket = class_2652;
                    BlockPos class_23384 = class_23382;
                    bl2 = WorldUtils.checkCollision(class_23384, ClientboundContainerSetSlotPacket, var32_10);
                }
                if (bl2) break block11;
            }
            return null;
        }
        class_2652 = null;
        double d3 = d;
        Direction[] class_2350Array = Direction.values();
        int n3 = class_2350Array.length;
        int n4 = n = 3 >> 2;
        while (n4 < n3) {
            block13: {
                double d4;
                block17: {
                    BlockHitResult class_39652;
                    double d5;
                    block19: {
                        BlockState class_26802;
                        Direction class_23502;
                        block18: {
                            BlockHitResult class_39653;
                            double d6;
                            Direction class_23503;
                            block16: {
                                block15: {
                                    boolean bl3;
                                    block14: {
                                        block12: {
                                            Direction class_23504 = class_23503 = class_2350Array[n];
                                            BlockPos class_23385 = class_23382;
                                            VanillaChestLoot = class_23385.method_10093(class_23504);
                                            Direction class_23505 = class_23503;
                                            class_23502 = class_23505.method_10153();
                                            Minecraft class_3102 = Globals.Minecraft;
                                            ClientLevel NarrationElementOutput = class_3102.level;
                                            Vec3 VanillaEntityLoot = VanillaChestLoot;
                                            WorldBorder class_27842 = NarrationElementOutput.method_8621();
                                            bl3 = class_27842.method_11952((BlockPos)VanillaEntityLoot);
                                            if (n2 != 0) break block12;
                                            if (!bl3 && n2 == 0) break block13;
                                            bl3 = bl;
                                        }
                                        if (n2 != 0) break block14;
                                        if (!bl3) break block15;
                                        Direction class_23506 = class_23502;
                                        Vec3 PlayerHeadBlock = VanillaChestLoot;
                                        bl3 = BlockHitResultUtil.calcBool_179((BlockPos)PlayerHeadBlock, class_23506);
                                    }
                                    if (!bl3 && n2 == 0) break block13;
                                }
                                Minecraft MonsterRoomFeature = Globals.Minecraft;
                                Vec3 PoweredBlock = VanillaChestLoot;
                                ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                                BlockState class_26803 = class_26802 = ((Level)NarrationSupplier).method_8320((BlockPos)PoweredBlock);
                                n4 = ((BlockBehaviour.class_4971)class_26803).method_45474() ? 1 : 0;
                                if (n2 != 0) continue;
                                if (n4 != 0) break block13;
                                Minecraft SaveAllCommand = Globals.Minecraft;
                                BlockState class_26804 = class_26802;
                                ClientLevel NarrationThunk = SaveAllCommand.level;
                                Vec3 VanillaFishingLoot = VanillaChestLoot;
                                VoxelShape class_2654 = ((BlockBehaviour.class_4971)class_26804).method_26220((BlockGetter)NarrationThunk, (BlockPos)VanillaFishingLoot);
                                if (class_2654.method_1110() && n2 == 0) break block13;
                                double d7 = d2 == d ? 0 : (d2 < d ? -1 : 1);
                                if (n2 == 0) {
                                    d7 = d7 < 0 ? (double)(3 >> 1) : 0.0;
                                }
                                double d8 = d7;
                                Direction class_23507 = class_23502;
                                Vec3 LootTableProvider = VanillaChestLoot;
                                BlockState class_26805 = class_26802 = BlockHitResultUtil.calcclass_243_6((BlockPos)LootTableProvider, class_23507, (boolean)d8);
                                Vec3 PotatoBlock = PlayerWallHeadBlock;
                                d5 = PotatoBlock.method_1022((Vec3)class_26805);
                                d6 = d5 == d3 ? 0 : (d5 > d3 ? 1 : -1);
                                if (n2 != 0) break block16;
                                if (d6 > 0 && n2 == 0) break block13;
                                d4 = d5;
                                if (n2 != 0) break block17;
                                double d9 = d4 - d2;
                                d6 = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                            }
                            if (d6 <= 0) break block18;
                            Minecraft class_3105 = Globals.Minecraft;
                            LocalPlayer class_7462 = class_3105.player;
                            ClipContext.class_242 BlockListReport = ClipContext.class_242.NONE;
                            ClipContext.class_3960 class_39602 = ClipContext.class_3960.OUTLINE;
                            BlockState class_26806 = class_26802;
                            Vec3 class_24310 = PlayerWallHeadBlock;
                            BlockHitResult class_39654 = class_39653 = BlockHitResultUtil.calcclass_3965_17(class_24310, (Vec3)class_26806, class_39602, BlockListReport, (Entity)class_7462);
                            Vec3 class_24311 = VanillaChestLoot;
                            BlockPos class_23386 = class_39654.method_17777();
                            int n5 = ((Vec3i)class_23386).equals((Object)class_24311);
                            if (n2 == 0) {
                                n5 = n5 == 0 ? 5 >> 2 : 0;
                            }
                            int n6 = n5;
                            BlockHitResult class_39655 = class_39653;
                            Direction class_23508 = class_23503;
                            int n7 = class_39655.method_17780() != class_23508.method_10153() ? 3 & 5 : 0;
                            class_39652 = class_39653;
                            if (n2 != 0) break block19;
                            BlockHitResult class_39656 = class_39652;
                            if (class_39656.method_17783() != HitResult.class_240.BLOCK) break block18;
                            n4 = n6;
                            if (n2 != 0) continue;
                            if (n4 != 0 || n7 != 0 && n2 == 0) break block13;
                        }
                        class_39652 = new BlockHitResult((Vec3)class_26802, class_23502, (BlockPos)VanillaChestLoot, (3 ^ 3) != 0);
                    }
                    class_2652 = class_39652;
                    d4 = d5;
                }
                d3 = d4;
            }
            n4 = ++n;
        }
        return class_2652;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static /* synthetic */ boolean lambda$willItemInteract$0(AreaEffectCloud class_12952) {
        long l = longValue ^ 0x51CF914C2506L;
        int n = BlockHitResultUtil.getInt_99();
        AreaEffectCloud class_12953 = class_12952;
        if (n == 0) {
            if (class_12953 == null) return false;
            class_12953 = class_12952;
        }
        AreaEffectCloud class_12954 = class_12953;
        boolean bl = ((Entity)class_12954).method_5805();
        if (n != 0) return bl;
        if (!bl) return false;
        AreaEffectCloud class_12955 = class_12952;
        bl = class_12955.method_5601() instanceof EnderDragon;
        if (n != 0) return bl;
        if (!bl) return false;
        return (3 & 5) != 0;
    }

    @Nullable
    public static BlockHitResult calcclass_3965_9(BlockPos class_23382, boolean bl, double d, double d2) {
        long l = longValue ^ 0x6A4C2036525CL;
        boolean bl2 = bl;
        BlockPos class_23383 = class_23382;
        double d3 = d2;
        double d4 = d;
        boolean bl3 = bl2;
        VoxelShape class_2652 = Shapes.method_1077();
        BlockPos class_23384 = class_23383;
        return HolderUtil.calcclass_3965_10(class_23384, class_2652, bl3, d4, d3);
    }

    public static boolean calcBool_163(BlockHitResult class_39652, InteractionHand class_12682, boolean bl) {
        long l = longValue ^ 0x383723C3DD20L;
        boolean bl2 = bl;
        BlockHitResult class_39653 = class_39652;
        int n = 3 & 4;
        boolean bl3 = 2 ^ 3;
        boolean bl4 = bl2;
        InteractionHand class_12683 = class_12682;
        BlockHitResult class_39654 = class_39653;
        return HolderUtil.calcBool_168(class_39654, class_12683, bl4, bl3, n);
    }

    private static boolean calcBool_164(LootPoolEntryContainer object, ResourceKey<Enchantment> class_53212) {
        Object object2;
        LootPoolEntryContainer class_792;
        Object object3;
        Object BlockModel;
        long l = longValue ^ 0x1A9140CF17AEL;
        int n = BlockHitResultUtil.getInt_99();
        Object object4 = BlockModel = object;
        if (n == 0) {
            if (object4 instanceof CompositeEntryBase) {
                Object object42;
                object3 = (CompositeEntryBase)BlockModel;
                IMixinCompositeEntryBase iMixinCompositeEntryBase = (IMixinCompositeEntryBase)object3;
                List<LootPoolEntryContainer> list = iMixinCompositeEntryBase.getChildren();
                object = list.iterator();
                while (((Iterator)(object42 = object)).hasNext()) {
                    Object object5 = object;
                    class_792 = (LootPoolEntryContainer)((Iterator)object5).next();
                    ResourceKey<Enchantment> class_53213 = class_53212;
                    LootPoolEntryContainer class_795 = class_792;
                    boolean bl = HolderUtil.calcBool_164(class_795, class_53213);
                    while (bl) {
                        bl = 3 >> 1;
                        if (n != 0) continue;
                        return bl;
                    }
                }
            }
            object4 = BlockModel;
        }
        IMixinLootPoolEntryContainer iMixinLootPoolEntryContainer = (IMixinLootPoolEntryContainer)object4;
        List<LootItemCondition> list = iMixinLootPoolEntryContainer.getConditions();
        object3 = list.iterator();
        while (((Iterator)(object2 = object3)).hasNext()) {
            Object object6 = object3;
            object = (LootItemCondition)((Iterator)object6).next();
            ResourceKey<Enchantment> class_53214 = class_53212;
            LootItemCondition class_53412 = object;
            boolean bl = HolderUtil.calcBool_170(class_53412, class_53214);
            while (bl) {
                bl = 2 ^ 3;
                if (n != 0) continue;
                return bl;
            }
        }
        boolean bl = BlockModel instanceof LootPoolSingletonContainer;
        if (n == 0) {
            if (bl) {
                Object object7;
                object3 = (LootPoolSingletonContainer)BlockModel;
                IMixinLootPoolSingletonContainer iMixinLootPoolSingletonContainer = (IMixinLootPoolSingletonContainer)object3;
                List<LootItemFunction> list2 = iMixinLootPoolSingletonContainer.getFunctions();
                object = list2.iterator();
                block4: while (((Iterator)(object7 = object)).hasNext()) {
                    boolean bl2;
                    Object object8 = object;
                    class_792 = (LootItemFunction)((Iterator)object8).next();
                    boolean bl3 = class_792 instanceof ApplyBonusCount;
                    do {
                        if (n == 0) {
                            if (!bl3) continue block4;
                            IMixinApplyBonusCount iMixinApplyBonusCount = (IMixinApplyBonusCount)((ApplyBonusCount)class_792);
                            ResourceKey<Enchantment> class_53215 = class_53212;
                            Holder<Enchantment> class_68802 = iMixinApplyBonusCount.getEnchantment();
                            bl3 = class_68802.method_40225(class_53215);
                        }
                        if (!bl3) continue block4;
                        bl2 = 4 ^ 5;
                    } while (n != 0);
                    return bl2;
                }
            }
            bl = false;
        }
        return bl;
    }

    public static boolean calcBool_165(BlockState class_26802, ItemStack class_17992) {
        boolean bl;
        block7: {
            block8: {
                boolean bl2;
                block5: {
                    block6: {
                        BlockState class_26803;
                        long l = longValue ^ 0x49430EB6991DL;
                        BlockState class_26804 = class_26803 = class_26802;
                        class_26802 = ((BlockBehaviour.class_4971)class_26804).method_26204();
                        int n = BlockHitResultUtil.getInt_98();
                        BlockState class_26805 = class_26802;
                        HashSet<Block> hashSet = CONST_4118;
                        bl2 = hashSet.contains(class_26805);
                        if (n != 0) {
                            if (!bl2) {
                                return 5 >> 3;
                            }
                            BlockState class_26806 = class_26803;
                            bl2 = ((BlockBehaviour.class_4971)class_26806).method_29291();
                        }
                        if (n == 0) break block5;
                        if (!bl2) break block6;
                        BlockState class_26807 = class_26803;
                        ItemStack class_17993 = class_17992;
                        bl = ItemUtils.isCorrectToolForDrops(class_17993, class_26807);
                        if (n == 0) break block7;
                        if (!bl) break block8;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Nullable
    public static BlockHitResult calcclass_3965_10(BlockPos class_23382, VoxelShape class_2652, boolean bl, double d, double d2) {
        long l = longValue ^ 0x3190D1E6F6A1L;
        boolean bl2 = bl;
        BlockPos class_23383 = class_23382;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        double d3 = d2;
        double d4 = d;
        boolean bl3 = bl2;
        VoxelShape ClientboundContainerSetSlotPacket = class_2652;
        BlockPos class_23384 = class_23383;
        Vec3 VanillaChestLoot = ((Entity)class_7462).method_33571();
        return HolderUtil.calcclass_3965_8(VanillaChestLoot, class_23384, ClientboundContainerSetSlotPacket, bl3, d4, d3);
    }

    @Nullable
    public static BlockHitResult calcclass_3965_11(BlockPos class_23382, boolean bl, boolean bl2, double d) {
        long l = longValue ^ 0x4BBC2141BF20L;
        boolean bl3 = bl2;
        BlockPos class_23383 = class_23382;
        double d2 = d;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        VoxelShape class_2652 = Shapes.method_1077();
        BlockPos class_23384 = class_23383;
        return HolderUtil.calcclass_3965_12(class_23384, class_2652, bl5, bl4, d2);
    }

    public static boolean calcBool_166(BlockPos class_23382, InteractionHand class_12682, boolean bl, boolean bl2) {
        BlockHitResult class_39652;
        long l = longValue ^ 0x8215A72EDBDL;
        int n = BlockHitResultUtil.getInt_98();
        boolean bl3 = bl;
        BlockPos class_23383 = class_23382;
        double d = PlayerUtils.getBlockReach();
        boolean bl4 = bl2;
        boolean bl5 = bl3;
        BlockPos class_23384 = class_23383;
        BlockHitResult class_39653 = class_39652 = HolderUtil.calcclass_3965_11(class_23384, bl5, bl4, d);
        if (n != 0) {
            if (class_39653 == null) {
                return 3 >> 2;
            }
            class_39653 = class_39652;
        }
        boolean bl6 = 3 & 5;
        InteractionHand class_12683 = class_12682;
        BlockHitResult class_39654 = class_39653;
        return HolderUtil.calcBool_163(class_39654, class_12683, bl6);
    }

    @Nullable
    public static BlockHitResult calcclass_3965_12(BlockPos class_23382, VoxelShape class_2652, boolean bl, boolean bl2, double d) {
        long l = longValue ^ 0x7E2940C3B5BDL;
        boolean bl3 = bl2;
        BlockPos class_23383 = class_23382;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        double d2 = d;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        VoxelShape ClientboundContainerSetSlotPacket = class_2652;
        BlockPos class_23384 = class_23383;
        Vec3 VanillaChestLoot = ((Entity)class_7462).method_33571();
        return HolderUtil.calcclass_3965_13(VanillaChestLoot, class_23384, ClientboundContainerSetSlotPacket, bl5, bl4, d2);
    }

    public static boolean calcBool_167(Entity class_12972, InteractionHand class_12682) {
        long l = longValue ^ 0x2F8925B594DCL;
        Entity class_12973 = class_12972;
        boolean bl = 3 >> 1;
        Entity class_12974 = class_12973;
        class_12972 = new EntityHitResult(class_12974, BlockHitResultUtil.calcclass_243_4(class_12974, bl));
        int n = BlockHitResultUtil.getInt_98();
        Minecraft class_3102 = Globals.Minecraft;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        InteractionHand class_12683 = class_12682;
        Entity class_12975 = class_12972;
        Entity class_12976 = class_12973;
        LocalPlayer class_7462 = MonsterRoomFeature.player;
        MultiPlayerGameMode class_6362 = class_3102.gameMode;
        class_12972 = class_6362.method_2917((Player)class_7462, class_12976, (EntityHitResult)class_12975, class_12683);
        InteractionResult class_12692 = class_12972;
        boolean bl2 = class_12692.method_23665();
        if (n != 0) {
            if (!bl2) {
                Minecraft SaveAllCommand = Globals.Minecraft;
                Minecraft class_3105 = Globals.Minecraft;
                InteractionHand class_12684 = class_12682;
                Entity class_12977 = class_12973;
                LocalPlayer ChatTypeDecoration = class_3105.player;
                MultiPlayerGameMode class_6363 = SaveAllCommand.gameMode;
                class_12972 = class_6363.method_2905((Player)ChatTypeDecoration, class_12977, class_12684);
            }
            bl2 = class_12972 instanceof InteractionResult.class_9860;
        }
        if (n != 0) {
            InteractionResult.class_9860 class_98602;
            if (bl2 && (class_98602 = (InteractionResult.class_9860)class_12972).swingSource() == InteractionResult.class_9861.CLIENT) {
                Minecraft SaveOffCommand = Globals.Minecraft;
                InteractionHand class_12685 = class_12682;
                LocalPlayer class_7464 = SaveOffCommand.player;
                class_7464.method_6104(class_12685);
                return 3 >> 1;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Exception decompiling
     */
    public static boolean calcBool_168(BlockHitResult var0, InteractionHand var1_1, boolean var2_2, boolean var3_3, int var4_4) {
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

    public static boolean calcBool_169(BlockState class_26802, ItemStack class_17992) {
        boolean bl;
        block7: {
            block8: {
                boolean bl2;
                block5: {
                    block6: {
                        BlockState class_26803;
                        long l = longValue ^ 0xC3EFE486916L;
                        BlockState class_26804 = class_26803 = class_26802;
                        class_26802 = ((BlockBehaviour.class_4971)class_26804).method_26204();
                        int n = BlockHitResultUtil.getInt_99();
                        BlockState class_26805 = class_26802;
                        HashSet<Block> hashSet = CONST_4117;
                        bl2 = hashSet.contains(class_26805);
                        if (n == 0) {
                            if (!bl2) {
                                return 5 >> 3;
                            }
                            BlockState class_26806 = class_26803;
                            bl2 = ((BlockBehaviour.class_4971)class_26806).method_29291();
                        }
                        if (n != 0) break block5;
                        if (!bl2) break block6;
                        BlockState class_26807 = class_26803;
                        ItemStack class_17993 = class_17992;
                        bl = ItemUtils.isCorrectToolForDrops(class_17993, class_26807);
                        if (n != 0) break block7;
                        if (!bl) break block8;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Nullable
    public static BlockHitResult calcclass_3965_13(Vec3 VanillaChestLoot, BlockPos class_23382, VoxelShape class_2652, boolean bl, boolean bl2, double d) {
        long l = longValue ^ 0x6AE83B22EF4EL;
        boolean bl3 = bl2;
        Vec3 PlayerWallHeadBlock = VanillaChestLoot;
        double d2 = bl3 ? -1.0 : d;
        double d3 = d;
        boolean bl4 = bl;
        VoxelShape ClientboundContainerSetSlotPacket = class_2652;
        BlockPos class_23383 = class_23382;
        Vec3 VanillaEntityLoot = PlayerWallHeadBlock;
        return HolderUtil.calcclass_3965_8(VanillaEntityLoot, class_23383, ClientboundContainerSetSlotPacket, bl4, d3, d2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static boolean calcBool_170(LootItemCondition var0, ResourceKey<Enchantment> var1_1) {
        block32: {
            block33: {
                block38: {
                    block36: {
                        block37: {
                            block34: {
                                block35: {
                                    var2_2 = HolderUtil.longValue ^ 6971502191754L;
                                    var4_3 = BlockHitResultUtil.getInt_99();
                                    var6_4 = var0;
                                    v0 = var6_4 instanceof CompositeLootItemCondition;
                                    if (var4_3 == 0) {
                                        if (v0) {
                                            var14_5 = (IMixinCompositeLootItemCondition)((CompositeLootItemCondition)var6_4);
                                            var17_6 = var14_5.getTerms();
                                            var8_7 = var17_6.iterator();
                                            while (((Iterator)(var20_8 = var8_7)).hasNext()) {
                                                var23_9 = var8_7;
                                                var0 = (LootItemCondition)((Iterator)var23_9).next();
                                                var27_11 = var1_1;
                                                var26_10 = var0;
                                                v1 = HolderUtil.calcBool_170(var26_10, var27_11);
                                                while (v1) {
                                                    v1 = 3 & 5;
                                                    if (var4_3 != 0) continue;
                                                    return v1;
                                                }
                                            }
                                        }
                                        v0 = var6_4 instanceof MatchTool;
                                    }
                                    if (var4_3 != 0) break block32;
                                    if (!v0) break block33;
                                    var33_12 = (MatchTool)var6_4;
                                    var8_7 = var33_12.predicate();
                                    var36_13 = var8_7;
                                    v0 = var36_13.isPresent();
                                    if (var4_3 != 0) break block32;
                                    if (!v0) break block33;
                                    var42_14 = var8_7;
                                    var0 = (ItemPredicate)((Optional)var42_14).get();
                                    var7_15 = new ItemEnchantments.class_9305(ItemEnchantments.EMPTY);
                                    var45_16 = var1_1;
                                    v2 /* !! */  = var5_17 = LootParamsUtil.calcOptional(var45_16);
                                    if (var4_3 == 0) {
                                        var48_18 = v2 /* !! */ ;
                                        if (((Optional)var48_18).isEmpty()) {
                                            return 3 >> 2;
                                        }
                                        var57_19 = var5_17;
                                        v2 /* !! */  = ((Optional)var57_19).get();
                                    }
                                    var5_17 = v2 /* !! */ ;
                                    var62_20 = 3 & 5;
                                    var61_21 = var5_17;
                                    var60_22 = var7_15;
                                    var60_22.method_57547((Holder)var61_21, var62_20);
                                    var65_23 = var7_15;
                                    var70_24 = var65_23.method_57549();
                                    var69_25 = DataComponents.ENCHANTMENTS;
                                    var68_26 = DataComponentMap.method_57827();
                                    var73_27 = var68_26.method_57840(var69_25, (Object)var70_24);
                                    var9_28 = var73_27.method_57838();
                                    var76_29 = var7_15;
                                    var81_30 = var76_29.method_57549();
                                    var80_31 = DataComponents.STORED_ENCHANTMENTS;
                                    var79_32 = DataComponentMap.method_57827();
                                    var84_33 = var79_32.method_57840(var80_31, (Object)var81_30);
                                    var7_15 = var84_33.method_57838();
                                    var87_34 = var0;
                                    var90_35 = ((ItemPredicate)var87_34).components();
                                    v0 = var90_35.method_68680();
                                    if (var4_3 == 0) {
                                        if (!v0) {
                                            var96_36 = var0;
                                            var100_37 = var9_28;
                                            var99_38 = ((ItemPredicate)var96_36).components();
                                            v0 = var99_38.method_68682((DataComponentGetter)var100_37);
                                            if (var4_3 == 0) {
                                                if (v0) {
                                                    return 3 >> 1;
                                                } else {
                                                    ** GOTO lbl-1000
                                                }
                                            }
                                        } else lbl-1000:
                                        // 3 sources

                                        {
                                            var112_39 = var0;
                                            var115_40 = ((ItemPredicate)var112_39).components();
                                            v0 = var115_40.method_68680();
                                        }
                                    }
                                    if (var4_3 != 0) break block32;
                                    if (v0) break block33;
                                    var121_41 = var0;
                                    var124_42 = ((ItemPredicate)var121_41).components();
                                    var127_43 = var124_42.exact();
                                    var131_44 = DataComponents.ENCHANTMENTS;
                                    var130_45 = var127_43.method_57870();
                                    v3 /* !! */  = var10_46 = var130_45.method_57845(var131_44);
                                    if (var4_3 != 0) break block34;
                                    if (v3 /* !! */  == null) break block35;
                                    v3 /* !! */  = var10_46;
                                    if (var4_3 != 0) break block34;
                                    var140_47 = v3 /* !! */ ;
                                    if (var140_47.isPresent()) {
                                        v3 /* !! */  = var10_46;
                                        if (var4_3 == 0) {
                                            var149_48 = v3 /* !! */ ;
                                            var153_49 = var5_17;
                                            var152_50 = (ItemEnchantments)var149_48.get();
                                            if (var152_50.method_57536((Holder)var153_49) > 0) {
                                                return 3 >> 1;
                                            } else {
                                                ** GOTO lbl109
                                            }
                                        } else {
                                            ** GOTO lbl108
                                        }
                                    }
                                    break block35;
lbl108:
                                    // 2 sources

                                    break block34;
                                }
                                var162_51 = var0;
                                var165_52 = ((ItemPredicate)var162_51).components();
                                var168_53 = var165_52.exact();
                                var172_54 = DataComponents.STORED_ENCHANTMENTS;
                                var171_55 = var168_53.method_57870();
                                v3 /* !! */  = var10_46 = var171_55.method_57845(var172_54);
                            }
                            if (var4_3 != 0) break block36;
                            if (v3 /* !! */  == null) break block37;
                            v3 /* !! */  = var10_46;
                            if (var4_3 != 0) break block36;
                            var181_56 = v3 /* !! */ ;
                            if (var181_56.isPresent()) {
                                var187_57 = var10_46;
                                v3 /* !! */  = (ItemEnchantments)var187_57.get();
                                if (var4_3 == 0) {
                                    var193_59 /* !! */  = v3 /* !! */ ;
                                    var194_58 = var5_17;
                                    if (((ItemEnchantments)var193_59 /* !! */ ).method_57536((Holder)var194_58) > 0) {
                                        return 3 >> 1;
                                    } else {
                                        ** GOTO lbl134
                                    }
                                } else {
                                    ** GOTO lbl133
                                }
                            }
                            break block37;
lbl133:
                            // 2 sources

                            break block36;
                        }
                        var203_60 = var0;
                        var206_61 = ((ItemPredicate)var203_60).components();
                        var210_62 = DataComponentPredicates.ENCHANTMENTS;
                        var209_63 = var206_61.partial();
                        v3 /* !! */  = var209_63.get(var210_62);
                    }
                    var5_17 = (DataComponentPredicate)v3 /* !! */ ;
                    v4 = var5_17;
                    if (var4_3 == 0) {
                        if (v4 != null) {
                            v4 = var5_17;
                            if (var4_3 == 0) {
                                var219_65 = v4;
                                var220_64 = var9_28;
                                if (var219_65.method_58161((DataComponentGetter)var220_64)) {
                                    return (boolean)(3 & 5);
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            var229_66 = var0;
                            var232_67 = ((ItemPredicate)var229_66).components();
                            var236_68 = DataComponentPredicates.STORED_ENCHANTMENTS;
                            var235_69 = var232_67.partial();
                            v4 = (DataComponentPredicate)var235_69.get(var236_68);
                        }
                    }
                    var0 = v4;
                    v5 = var0;
                    if (var4_3 != 0) break block38;
                    if (v5 == null) break block33;
                    v5 = var0;
                }
                var243_70 = var7_15;
                var242_71 = v5;
                v0 = var242_71.method_58161((DataComponentGetter)var243_70);
                if (var4_3 == 0) {
                    if (v0) {
                        return (boolean)(2 ^ 3);
                    } else {
                        ** GOTO lbl176
                    }
                } else {
                    ** GOTO lbl175
                }
                break block33;
lbl175:
                // 2 sources

                break block32;
            }
            v0 = var6_4 instanceof BonusLevelTableCondition;
        }
        if (var4_3 == 0) {
            if (v0) {
                var255_72 = (BonusLevelTableCondition)var6_4;
                var8_7 = var255_72.enchantment();
                var259_73 = var1_1;
                var258_74 = var8_7;
                v0 = var258_74.method_40225(var259_73);
                if (var4_3 == 0) {
                    if (v0) {
                        return (boolean)(2 ^ 3);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v0 = false;
            }
        }
        return v0;
    }

    private static Throwable calcThrowable_45(Throwable throwable) {
        return throwable;
    }

    private static String calcString_1145(byte[] byArray) {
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

    private static String calcString_1146(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7031;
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
            HolderUtil.listOfString_1[n2] = HolderUtil.calcString_1145(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1388(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = HolderUtil.calcString_1146(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1584(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1370(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 32;
            case 2 -> 39;
            case 3 -> 53;
            case 4 -> 0;
            case 5 -> 7;
            case 6 -> 59;
            case 7 -> 36;
            case 8 -> 26;
            case 9 -> 29;
            case 10 -> 15;
            case 11 -> 31;
            case 12 -> 38;
            case 13 -> 17;
            case 14 -> 10;
            case 15 -> 20;
            case 16 -> 16;
            case 17 -> 40;
            case 18 -> 42;
            case 19 -> 48;
            case 20 -> 51;
            case 21 -> 35;
            case 22 -> 27;
            case 23 -> 22;
            case 24 -> 30;
            case 25 -> 50;
            case 26 -> 9;
            case 27 -> 28;
            case 28 -> 11;
            case 29 -> 44;
            case 30 -> 61;
            case 31 -> 6;
            case 32 -> 25;
            case 33 -> 37;
            case 34 -> 63;
            case 35 -> 62;
            case 36 -> 34;
            case 37 -> 45;
            case 38 -> 54;
            case 39 -> 5;
            case 40 -> 41;
            case 41 -> 8;
            case 42 -> 1;
            case 43 -> 55;
            case 44 -> 23;
            case 45 -> 12;
            case 46 -> 47;
            case 47 -> 19;
            case 48 -> 58;
            case 49 -> 49;
            case 50 -> 57;
            case 51 -> 24;
            case 52 -> 21;
            case 53 -> 43;
            case 54 -> 13;
            case 55 -> 18;
            case 56 -> 2;
            case 57 -> 52;
            case 58 -> 3;
            case 59 -> 14;
            case 60 -> 56;
            case 61 -> 4;
            case 62 -> 33;
            default -> 60;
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
        HolderUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1097() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "3@)3\u0016y8O8|ka+H15";
        objectArray[1] = "\r#LH\u001a\u0005\u0006,]\u0007{\u000b\r'Y]";
        objectArray[2] = "\u001d\u0007\u0010\u001b M\u001d\u0007\u0007G,B\u0007L\u0007Y,W\u0000=U\rt\u0017";
        objectArray[3] = "V\t\u0001\u000e|_V\t\u0016RpPLB\u0016LpEK3@\u0013#\u0007";
        objectArray[4] = "\"c(^>1<k2\u0011Y0-p?K\u007f6";
        objectArray[5] = "~}#r#\u0011bg!.9\u0005rdj?=\rta0r\u009b";
        objectArray[6] = "HS0 l\u0013V[*o\n\u0007QZ\u0015$6";
        objectArray[7] = "\u001ccx$58\u0000yzx/,\u0010z1i+$\u0016\u007fk$\u0418";
        objectArray[8] = "\u0013\u0007\u001aH{\u0005\u000f\u001d\u0018\u0014a\u0011\u001f\u001eS\u0005f\u0002\u0019[\u0011\tn\u0017\u0015\u001b\u001aHE\u001f\u001b\u0012\u0018\u0014";
        objectArray[9] = "0|T\u0015\t&;sEZd\";oq\u0011V??sA\u0011";
        objectArray[10] = "K\u0005\u0018*EgK\u0005\u000fvIhQN\u000fhI}V?Y1";
        objectArray[11] = Boolean.TYPE;
        HolderUtil.listOfString_2[11] = "java/lang/Boolean";
        objectArray[12] = "N8@U6MP0Z\u001aWHP0YZyT";
        objectArray[13] = "\u0017]O>N[\u000bGMbTO\u001bD\u0006sPG\u001dA\\>UC\bC\u0006\u00d1";
        objectArray[14] = "Z@\u0011M\u0006VFZ\u0013\u0011\u001cBVYX\u0000\u001bQP\u001c\u001a\f\u0013D\\\\\u0011M=oZU";
        objectArray[15] = "!\u0010.\u001cj~T0%\u0013{15>.\u0018\u007fkA";
        objectArray[16] = Void.TYPE;
        HolderUtil.listOfString_2[16] = "java/lang/Void";
        objectArray[17] = "j\u0017\u0005\u0001B-j\u0017\u0012]N\"p\\\u0012CN7w-C\u0016\u0019t";
        objectArray[18] = "=OB\u0006.-1GCMg!1MBG'l=OCD,!*\u000efE$7*AMD,\u000e7S[\f\u000b77LKM;";
        objectArray[19] = "\u0013>\u0016z%\u001a\u001f6\u00171l\u0016\u001f<\u0016;,[\u0013>\u00178'\u0016\u0004\u007f29/\u0000\u00040\u00198'9\u0019\"\u000f";
        objectArray[20] = "\u000bB\u0010\u0002x\u0003\u0007J\u0011I1\u000f\u0007@\u0010CqB\u000bB\u0011@z\u000f\u001c\u0003(Br\u0003\fD\u001bE~\u000e\u0004H4Xz\u001e\tY\u0012^";
        objectArray[21] = " ,2u\u0005\u0016<60)\u001f\u0002,5{8\u001b\n*0!u\u0431";
        objectArray[22] = Integer.TYPE;
        HolderUtil.listOfString_2[22] = "java/lang/Integer";
        objectArray[23] = "^\u001dc'A&B\u0007a{[2R\u0004*j_:T\u0001p'R#XAejP6B\u001ck{@}F\u0000veW}]\nrl_}B\u001bk{R4TAhf\\'\u001f&I`K:_#kfG\u0007P\rhl\u0017\u0011D\u0006hmV!";
        objectArray[24] = "c\u0017`\u007f$\"c\u0017w#(-y\\w=(8~-#h{y";
        objectArray[25] = "+z\u001f\u0006\u000f\u0005+z\bZ\u0003\n11\bD\u0003\u001f6@\\\u0011P_";
        objectArray[26] = "U\u0016\u0016\u00065\u0006^\u0019\u0007IO\u0002M\u0018\u0017\u0006y\u0006Z";
        objectArray[27] = "\u00057&y\u001d\\\u000571%\u0011S\u001f|1;\u0011F\u0018\rdoH\u0005O1>6\u0003F4djoC";
        objectArray[28] = "gl?rD={v=.^)kuv?Z!mp,rW8a0-(_${0\u0011(S%]j10E";
        objectArray[29] = "l)87[Bl)/kWMvb/uWXq\u0013}.\u000f\u0012";
        objectArray[30] = "7\u00112U=\u00117\u0011%\t1\u001e-Z%\u00171\u000b*+tMhH";
        objectArray[31] = "\u001e;P\u00056W\u001e;GY:X\u0004pGG:M\u0003\u0001\u0016\u0019o\u0006";
        objectArray[32] = "zZV\u0012\f1zZAN\u0000>`\u0011AP\u0000+g`\u0014\u000fU";
        objectArray[33] = "\rQOs[\u000e\rQX/W\u0001\u0017\u001aX1W\u0014\u0010k\th\u000fQ";
        objectArray[34] = "*WD7Na*WSkBn0\u001cSuB{7m\u0007-\u0015";
        objectArray[35] = "e\u0003){0Ue\u0003>'<Z\u007fH>9<Ox9lgk\u0004";
        objectArray[36] = "X\u001173{mX\u0011 owbBZ qwwE+q./";
        objectArray[37] = "\b~?\u0011\u0014O\b~(M\u0018@\u00125(S\u0018U\u0015Dx\u000eI";
        objectArray[38] = "T\u0011;\u0004\u00113H\u000b9X\u000b'X\brI\u000f/^\r(\u0004\u00026RM=I\u0000#H\u00103X\u0010hX\u000f5O\r2\u0015*\u0011C\u001b/U.)F\u0017/k\u000f=S\u00064|\u00021O.)_\u0006";
        objectArray[39] = "{# s=:g9\"/'.w:i>#&q?3s.?}\u007f4$<;q<i\u0014\u001c*f'\"/\u001c;u%\"";
        objectArray[40] = "\u001c\u001dq >:\u001c\u001df|25\u0006Vfb2 \u0001'4<ej";
        objectArray[41] = "G:8\u0004a]G:/XmR]q/FmGZ\u0000}\u0018:\r\r< K\u007fGvft\u001c<";
        objectArray[42] = "j95\u001a@mj9\"FLbpr\"XLww\u0003p\u0004\u001c<1";
        objectArray[43] = "/<V& B/<Az,M5wAd,X2\u0006\u0014;{";
        objectArray[44] = ",.\u0004\u0001x\u0014,.\u0013]t\u001b6e\u0013Ct\u000e1\u0014A\u001d#Df(\u001cNf\u000e\u001drH\u0019$";
        objectArray[45] = "\u0003&\u0004m\u001a\u000f\u001f<\u00061\u0000\u001b\u000f?M \u0004\u0013\t:\u0017m\t\n\u0005z\u00167\u0001\u0016\u001fz*-\u0018\u000f\u0018\u0016\u0016*\u0004\u001e\t&";
        objectArray[46] = "0BF\u0001e*,XD]\u007f><[\u000fL{6:^U\u0001v/6\u001efCx=>\\R";
        objectArray[47] = "! \u0019{0B! \u000e'<M;k\u000e9<X<\u001a^lk\u001e";
        objectArray[48] = "s\u0006qTd0o\u001cs\b~$\u007f\u001f8\u0019z,y\u001abTw5uZD\u000fe-y\u0006^\u001bu.]$_";
        objectArray[49] = "1}\u0015lz01}\u00020v?+6\u0002.v*,GWq/";
        objectArray[50] = "\n:WI\u001d\u001f\n:@\u0015\u0011\u0010\u0010q@\u000b\u0011\u0005\u0017\u0000\u0011TCN";
        objectArray[51] = "&\u0002dp<f&\u0002s,0i<Is20|;8\"md?";
        objectArray[52] = "BM\u0013OH!th\u0013O_}xg\t\u0004_cxr\u000eu\u000e<,1F";
        objectArray[53] = "\fmG\u0015\u0005\f\fmPI\t\u0003\u0016&PW\t\u0016\u0011W\u0001\u000f[";
        objectArray[54] = Double.TYPE;
        HolderUtil.listOfString_2[54] = "java/lang/Double";
        objectArray[55] = "y_\u0013\bH\u0015y_\u0004TD\u001ac\u0014\u0004JD\u000fdeT\u001f\u0010E3Y\u000bGV\u000fH\bS\u0014";
        objectArray[56] = ";\u000b\u0011\u001bnx;\u000b\u0006Gbw!@\u0006Ybb&1V\u00021'";
        objectArray[57] = "0P\t\u0004I10P\u001eXE>*\u001b\u001eFE+-jL\u0018\u001do";
        objectArray[58] = "xTf\u007fO\u0007xTq#C\bb\u001fq=C\u001den!h\u0017W2R~0Q\u001dI\u0002+g\u0012";
        objectArray[59] = "yA\u0007\u001a``yA\u0010Floc\n\u0010Xlzd{B\u00064<";
        objectArray[60] = "Fm\u0018L(MFm\u000f\u0010$B\\&\u000f\u000e$W[W]Qu\u001d";
        objectArray[61] = "v\u0013\f%D>j\t\u000ey^*z\nEhZ\"|\u000f\u001f%W;pO\u001e\u007f_'jO;gW2|\u0013>\u007f_'j";
        objectArray[62] = "\u0015-\u001cEi2\u0015-\u000b\u0019e=\u000ff\u000b\u0007e(\b\u0017ZX=\u007f\u0018$\t\u0018w\u0004I|X";
        objectArray[63] = "-8e0db1\"gl~v!!,}z~'$v0wg+dwj\u007f{1dUqd{&\u001fvwzd";
        objectArray[64] = "2X:\u001cf\u00152X-@j\u001a(\u0013-^j\u000f/b|\u0004>";
        objectArray[65] = ",k./\u0011\u001d2c4`Y\u001d(i,'P\u0006hZ*+[\u0001%k,+";
        objectArray[66] = "R\u0014\u0007GlNR\u0014\u0010\u001b`AH_\u0010\u0005`TO.A^9\u0013";
        objectArray[67] = "F&G;;.F&Pg7!\\mPy74[\u001c\u0002,du";
        objectArray[68] = "lp_\u001f&rlpHC*}v;H]*hqJ\u001c\b";
        objectArray[69] = "/P\u0013C\u0010&3J\u0011\u001f\n2#IZ\u000e\u000e:%L\u0000C\u0003#)\f\u0015\u000e\u000163Q\u001b\u001f\u0011}7M\u0006\u0001\u0006},G\u0002\b\u000e}3V\u001b\u001f\u00034%\f\u0018\u0002\r'nk9\u0004\u001a:.n\u001b\u0002\u0016\u0003/M\u0018";
        objectArray[70] = "I/\u0014]\u0011wW'\u000e\u0012skP:";
        objectArray[71] = "y\\5b~Zy\\\">rUc\u0017\" r@dft\u007f'\u0002";
        objectArray[72] = ",i\u0000EW),i\u0017\u0019[&6\"\u0017\u0007[31SF^\u0003";
        objectArray[73] = "Hf\u0006^J\u0010Hf\u0011\u0002F\u001fR-\u0011\u001cF\nU\\CF\u0012N";
        objectArray[74] = "^^CS\nB^^T\u000f\u0006MD\u0015T\u0011\u0006XCd\u0004DQ\u001d";
        objectArray[75] = "Ks;F[sKs,\u001aW|Q8,\u0004WiVIv[\u0000+";
        objectArray[76] = "AvW\u000f/\u0012Av@S#\u001d[=@M#\b\\L\u001a\u0012tK\u000bpO@1\bp+\u0014\u0015w";
        objectArray[77] = "'PX%\u0017\u00109XBjt\u0004=";
        objectArray[78] = "7\u0004T;u97\u0004Cgy6-OCyy#*>\u0011%!am";
        objectArray[79] = "s2k\u0012wHs2|N{Giy|P{Rn\b&\u000f(\u001294s]iRBn,\u000e.";
        objectArray[80] = "p\\s\t\u0000Mp\\dU\fBj\u0017dK\fWmf>\u0014_\u0017";
        objectArray[81] = "lXP\u001bIIlXGGEFv\u0013GYESqb\u001d\u0006\u0014\u0014&^HTWS]\u0004\u0017\u0005\u0011";
        objectArray[82] = "Ov*Jt;Ov=\u0016x4U==\bx!RLgW)f";
        objectArray[83] = "\u000fL\fnH\u001f\u0013V\u000e2R\u000b\u0003UE#V\u0003\u0005P\u001fn[\u001a\t\u0010\n#Y\u000f\u0013M\u00042ID\u0017Q\u0019,^D\f[\u001d%VD\u0013J\u00042[\r\u0005\u0010\u0007/U\u001eNN\u0019%^\u0003\u0003_\u001f%ID)s\u00028S\u0004#Q\u00060U\u0019\tJ\u000e\fU\u0005\u0014w\u001f%W)\u000fP\u000f)N\u0003\u000fP";
        objectArray[84] = "|y\u0011~\u0019h|y\u0006\"\u0015gf2\u0006<\u0015raCW`C2";
        objectArray[85] = "4\u0005`\f4\u001c4\u0005wP8\u0013.NwN8\u0006)?-\u0011jA";
        objectArray[86] = "\".P `S\".G|l\\8eGblI?\u0014\u001d=>\u000b";
        objectArray[87] = "mrP\u0004\u0014YmrGX\u0018Vw9GF\u0018CpH\u0012\u0012A\u0000";
        objectArray[88] = "\u0016p\u0018\u00067@\u0016p\u000fZ;O\f;\u000fD;Z\u000bJ^\u001ai";
        objectArray[89] = "\u0001jzJ<Y\u0001jm\u00160V\u001b!m\b0C\u001cP7Wc\t";
        objectArray[90] = "\u0013a\u0014T'H\u0013a\u0003\b+G\t*\u0003\u0016+R\u000e[YIx\u0017";
        objectArray[91] = ",cr\u0019\u000f\u0001,ceE\u0003\u000e6(e[\u0003\u001b1Y?\u0004TX";
        objectArray[92] = "\t_[\u0012]\u001b\t_LNQ\u0014\u0013\u0014LPQ\u0001\u0014e\u0016\b\u0007A";
        objectArray[93] = ";\u0000X\u0004E\u0000'\u001aZX_\u00147\u0019\u0011I[\u001c1\u001cK\u0004\u0141";
        objectArray[94] = "33T\u000bK[33CWGT)xCIGA.\t\u0011\u001d\u0014";
        objectArray[95] = ".\u000f\u0005i#W.\u000f\u00125/X4D\u0012+/M35Cs}\u000e";
        objectArray[96] = "<_\u0004H\u0001!\"W\u001e\u0007I!8]\u0006@@:x|\u001bj@:%K\u001fL]";
        objectArray[97] = "c^s\u0014;nc^dH7ay\u0015dV7t~d0\u0002n0";
        objectArray[98] = "[lCSJe[lT\u000fFjA'T\u0011F\u007fFV\u0000O\u00159\u0011j[\u001cT\u007fj>\u000fJ\u0013";
        objectArray[99] = "=\\\u0001!\u0012G!F\u0003}\bS1EHl\f[7@\u0012!\u03a4";
        objectArray[100] = "\u000e(\r~o\u001e\u000e(\u001a\"c\u0011\u0014c\u001a<c\u0004\u0013\u0012Hc2C";
        objectArray[101] = "a`fsC\u001da`q/O\u0012{+q1O\u0007|Z#j\u0018@";
        objectArray[102] = "{SS[?5{SD\u00073:a\u0018D\u00193/fi\u0016Bkn";
        objectArray[103] = ":ZY=l\u0002:ZNa`\r \u0011N\u007f`\u0018'`\u001c*2\\";
        objectArray[104] = "\u000b\u0005tfTw\u0017\u001fv:Nc\u0007\u001c=+Jk\u0001\u0019gfGr\rYr+Eg\u0017\u0004|:U,\u0013\u0018a$B,-:z0Ol&\u0002p#Cv-\u0003v%";
        objectArray[105] = "w|D:\u0017\u0016w|Sf\u001b\u0019m7Sx\u001b\fjF\u0003\"KN";
        objectArray[106] = "\u0002mj)\u001f:\u0002m}u\u00135\u0018&}k\u0013 \u001fW,4J";
        objectArray[107] = "7Om>IC<@|q$C<]h";
        objectArray[108] = "\n\u00026k;5\u0016\u001847!!\u0006\u001b\u007f&%)\u0000\u001e%k\u015c";
        objectArray[109] = "(\u0012";
        objectArray[110] = "\u0012(^\u001c-)\u0012(I@!&\bcI^!3\u000f\u0012\u0019\u0004qr";
        objectArray[111] = "*Qu-9\u0012*Qbq5\u001d0\u001abo5\b7k47aN";
        objectArray[112] = "\u001c1\u0002EG{\u001c1\u0015\u0019Kt\u0006z\u0015\u0007Ka\u0001\u000bBZ\u001d&";
        objectArray[113] = "\u001aA\b\u00105=\u001aA\u001fL92\u0000\n\u001fR9'\u0007{M\u0006hf";
        objectArray[114] = "7)\u0015^cT+3\u0017\u0002y@;0\\\u0013}H=5\u0006^xL(7\\\u00b6";
        objectArray[115] = "+j6P[\u001a7p4\fA\u000e's\u007f\u001dE\u0006!v%PH\u001f-60\u001dJ\n7k>\fZA3w#\u0012MA\rU8\u0006@\u0001\rv\"\n[\u001a)}?\n`\u001b!u";
        objectArray[116] = "yl\u001c\u0012(\u000fyl\u000bN$\u0000c'\u000bP$\u0015dVQ\u000erP";
        objectArray[117] = "!w\u0018N,3=m\u001a\u00126'-nQ\u00032/+k\u000bN?6'+\u001e\u0003=#=v\u0010\u0012-h9j\r\f:h\"`\t\u00052h=q\u0010\u0012?!++\u0013\u000f12`c\n\u000e=2'j\u0011\u0013p\u000f\u0003l\u0007\t0\u0007>u\u0013\u0019\u001c) p\f#13 q";
        objectArray[118] = "G< \f#/[&\"P9;K%iA=3M 3\f0*A`&A2?[=(P\"t_!5N5tD+1G=t[:(P0=M`+M>.\u0006+)V#3M=ik\u001c3P')n>5\\\u001e(M=\tA  N4.G \u0004M?.I')G#";
        objectArray[119] = "-\u0012R$*\f1\bPx0\u0018!\u000b\u001bi4\u0010'\u000eA$9\t+NTi;\u001c1\u0013Zx+W5\u000fGf<W.\u0005Co4W1\u0014Zx9\u001e'NYe7\rl\u0005[~*\u0010'\u0013\u001bC\u0015\u0010:\t[I7\u00142\u000fFc,\u001c\u0007\u000eAx!;#\u0013P";
        objectArray[120] = "~sCZ{\u0014biA\u0006a\u0000rj\n\u0017e\btoPZh\u0011x/E\u0017j\u0004brK\u0006zOfnV\u0018mO}dR\u0011eObuK\u0006h\u0006t/H\u001bf\u0015?dJ\u0000{\btr\n=D\bihJ8f\u000eeQK\u001be$\u007fuV\rJ\u000e\u007fuE\u001dg\u0004c";
        objectArray[121] = "T+9@MWO*bI(MF49\u001fD\u007f\u0012wfH\u0013(\u0012w6IWWK0;@Y(";
        objectArray[122] = "(\u001b\u000f<<j)\u001a\u0002}<\u0010tO\u001ae |F\u001b^?}\u0010(\u001b\u000f<<j)\u001a\u0002}<\u0010(\u001b\u001dlypx\u001b\b=8\u0010";
        objectArray[123] = "yCYt/d{\u0005Ym\u0014yx%\u0005beuy&\u0007f}{b\u001b\u000e\u000b+dsDZz(b>\u0010a";
        objectArray[124] = "U\u0006X;Q\f\u0003\u0004]pk\u0384nA\u0003s\u0019SQ\u0010\u00117P";
        objectArray[125] = "N\r\u001e\u000e\nQ\u0018\u0016MYeA\u00054\\S\u001eM\u0018\u0010&\u0001\u0019PGWW\u0002\u001f\u001d\u0013l";
        objectArray[126] = "\nI3DP1ZQ#QV\u0001XK=@l;\b\u0013d8\u0002`\\P!XU>\rI'8";
        objectArray[127] = "\u001cA`#\u001f\u0011\u0005H7in\u0001\u00044k\"\u0012\u001a\u0016yl9\u000b\f\u0018\u0004>:\u0014\u0011\u007fFs#W[\u000eEun\u0003`";
        objectArray[128] = "Xat\f=@F2p\rWGQ$i\u000f;u\u0006i3Yn\"\u0003$yQlS\u0000\"4\u0005W";
        objectArray[129] = "\u0002REjw\u0017TI\u0016=\u0018\t_O}!q_QO\u0019;a\f2";
        objectArray[130] = "\u0004\u001e~U\u0012\rA\u001c.^\b2XNm\u0004\u000b^j\u001e!\\Q2\u0002_a]WC\u0001Y,\tl";
        objectArray[131] = "(XCiL.~ZF\"v\r\u0013\u001aAqO:i\u001b@|\u000e:\u0013QBz\u001a}bO\u0012rLA*\u0013\u0018q\u001d=#\u001e\u001e#\u0012A,_\b!M0/YEuvx*X\u0011&\u0016(*M@gvx*X\u0011&\u0016(*M@gv>pC@}\t%q\u0018I\u0018";
        objectArray[132] = "j\u0019sso4!@`c\u0005ev\u001af^??)N\u001et~cx\u001fulapz\u007f";
        objectArray[133] = "rS_hY[$QZ#c\u027dIZ^{\u000f\b8D\u000esY4vT\u0014 XEuRYtc\u000b5X]\"\u0012\b3\u0015\t\u0019Z\r2AZy\n\r'\u0010\u001b\u0019\u001cW)\u0010\u0001f\u0007Vr\u0019d";
        objectArray[134] = "j\u001e\u0012dI\u007f6M\u001em\u0007\u001c8NBlUW4JKfM}4H/u\f~?\u0012^k\\vi.\u00167Vu8R\u001f:P'7.\u00166\fp,SMbJ 4.\u0010{F%h_\u0013}\u000bqS";
        objectArray[135] = "@\\ax3#EYagM&@\u0019`\u001ev2\u0019\u001coq4#)\nd$}d\u0014\u0006ft7YC\\\u007fos4\u0016\\7bM";
        objectArray[136] = "W\u0014ME\u0016\u0001[\u0018\u001c\u001d-\u0019\\\u0014\u001cCA+\u000fQD\u0018-\u001bM\b\u001e\u001c\u0010\u0017_\u0019L$GCH\u0019BI\u0012C\u0000\u0014|";
        objectArray[137] = "a6MpA~74H;{\u01c2Z?Lc\u0017-+!\u001ckA\u0011c}\u0016h\u0010mjp\u0010:\u001f\u0011e1\u00068@`f7Kl{(c6\u001f?\u001bxc#N~{(c6\u001f?\u001bxc#N~{n9-Nd\u0004u8vG\u0001";
        objectArray[138] = "\u000fS`fC\f\fBja\u0014aZT-\u0014K\u0007YX->K\u0007N9h4J\u001eJC?=K\u0006J9";
        objectArray[139] = "\u0015{~\t-\u0002\u0019w/Q\u0016\u001a\u001e{/\u000fz(M>vX\u0016F\u0003m?\fz\u0007\u0017\u007f W\u0016\u001c\u0019b#\u000fkN\u001a}>h";
        objectArray[140] = "v8n\u0000\\#7f%\u0003U\u001d#d\"+Cv,`8\u001a@p*u^_Br)ob\u000f\u001cpu0^";
        objectArray[141] = "\u0007*%\tS\u001aU):\u00144\u0002\t< \u0002X0Y\u007fp_\ng]'~\u0005F\u0003X2*\nQg[<0\\\u000f\u0016X:}\b4";
        objectArray[142] = "+)*s\u000e@2 }9\u007fP3Z\"y\u0005\\#m\u0019d\u0018U\u0006v?O\u0005V0jE`\u0015T$v82\u0016K9\u0011!:\u0002U\"s?i\u0006TH.9sF\n9-?>\u00121";
        objectArray[143] = "\u0014Oe\\<\u0017\u0003\u001a`\u001eP\u0014\u0016VS\u00077\u001f\u0000*`\u0003?\u0001\u001ePjQ3\u000b{";
        objectArray[144] = "N2<1Y}\u001el>m\u0006A\u00128/4X- ikn\u0005|wo>2Y \u0014.3i\u0003AH)#m\u00040K/n9?";
        objectArray[145] = "$T-r\\=s\n|kZ]vR'vrf-\u000ey\u000e\u001c$vN'q_'`\r'\u000e";
        objectArray[146] = "2'\u0015Y\tdz,\u0015V\u000b\u001cn3\u0019P\u001cp\\cZ\u0000G!\u000bg\u0002\u000e\u001bnob\u0017Z\u0014y\u000bn\u0004\bKsz8\u001f[\u001c\u001c";
        objectArray[147] = "\u0000\u000f\u0013(A\u001dB\u001c\b!\fs\\\u0001\u00158\u0016\u001fnQVeML9U\u000e7\u0014\u0015\u0005\u0005P5HJ9\u0002\u000fc\u000f\u0015\u0007S\u00153\u0017sSS\u0010)O\u001e\u0006SX$q";
        objectArray[148] = "\u000e[%\u0006)!XY M\u0013\u01085_}\u0017++JD|L\"NR\\~\u0015+s^NoG\u0013qIP'LbrO\u001dsw,2E\u0019%\u0006/4\bM\u001e";
        objectArray[149] = "\u0003?\nD`k\u0017?J\u001f\u001fh\u001f-QBsZBo\u000b\u001c\u001f4\u001bhCXf<J*OJ\u001f";
        objectArray[150] = "KGv1.ESXe3N@WQ\u007f4\u0019\u0013\f\u0000!gNSMQr8%KRBp";
        objectArray[151] = "\u0007.tt9QP&su~?Q(3\\#YR$3v#YEEv|\"@A?!u#XAE";
        objectArray[152] = "bx!NZ15&pW\\Q>t2RD=\f'~\f\u0013k[ 4O\u001fh\"~ V[l[&2B\u001aj*%4\u000fNQ";
        objectArray[153] = "\u0016dF\u000ebB@\u007f\u0015Y\rR]H\u001bFqB&:\u0002N4\bW9\u0004\u0003`3";
        objectArray[154] = "\u001fpzBy\u0007\u0016}|\u0010v{C-fKu\u0017qy#\u0012*{\u0019<j\u0012)\n\u001a:'F\u0012";
        objectArray[155] = "4i\u0000\u0002\u0019z*:\u0004\u0003s}=,\u001d\u0001\u001fOjnG\\K\u0018i9\u0003\r\u001fa)i\u0002\u0007I\u0018\"j\u001f\nOi<:\u0017\\s!`0\u0014\r\u000f(m6F\u0002s";
        objectArray[156] = "`0N:<E39E7 ,<,U&;@\u000e~\u0019yf,`3L$;F>*Y~b,`/\u0010\u007f&M'9U*!,`{K:lR&.@*6,&\"I~9S=#\u0012w\\";
        objectArray[157] = "[ycpF\n\u000e{s?\u0006j\u000e}}\n\u001b\u000b\u0005|{,\u001djX{g>\u0004\u0010\u000frf&\u0004j";
        objectArray[158] = "tL8%\u007fO*Cc?e4\u02a13g-6K$\\%<\u0006\u000f&\u0003#/iM73";
        objectArray[159] = "\u0005JpCidWIo^\u000e|\u000b\\uHbNY\u0011*\u0014\u000ez\fEyHs(\u000fZd/ms\u0003LrR?p\u001cQ\u0015\u0010ri_\u001bd\u0013t$\u000b ";
        objectArray[160] = "0\u0015\u001a\u0002z{;F\u0003WK\u017f]\u0018\u000eW5#cI\u0014\u0007-E";
        objectArray[161] = "%\f\u0013v\u0014.g\u001d#w\u0014%c\ndg}:w^@u\u0019 g\r#2\u0016qa\u000eLp\u0007A";
        objectArray[162] = "/`\u0011P6\u0015i5\u001a@lkx;\u001eHj</aO\u001c\u0006R,8\u000f\u001cx\u0014y3\u001fF";
        objectArray[163] = "XGs\u00057p\r\u0007o\u001f.\u0014\u0007\u0013o\u001e6x5G+Gm\u0014[Gh\u0017ot\u000bG}F.\u0014XGs\u00057p\r\u0007o\u001f.\u0014";
        objectArray[164] = "\u0011Hr=\u001d?\u0000Bq!&-\nB2+]SZ\u001eq>\u0016-XE$~\u001aS";
        objectArray[165] = "h\n,SMpy\u0000/Ovyw\u0018qO\u001aK#\\(\u0015M\u001ch\n,SMpy\u0000/Ov";
        objectArray[166] = "\u0016\u000e^\n-EAP\u000f\u0013+%J\u0002M\u00163IxQ\u0001Hd\u001d/PM\u0006m\u001e^SKK9%";
        objectArray[167] = "}$\u0001W]\u001bx{\u0001\u0014Hf!(\u0000OB\n\u0013xC\u001f\u001eVD|\u001e_H\\4|LKWYD";
        objectArray[168] = "\u0006h 'PZ\u001fawm!J\u001e\u001952FQe3%2ML\u0018a&-P+Z,?n\u001aZY*r:!";
        objectArray[169] = "\u0003\u000b\u000bLD\u001d\u001dX\u000fM.\u001a\nN\u0016OB(]\fL\u0010\u0012\u007f\u0002\n\u0019\u0017\u0016D\u0019P\u0004Q.";
        objectArray[170] = "]_q$h\u0017\u000eXs!lv\nX&$\u007f!Y\u0001s\u007f.v]^u a\u0012XK!/v";
        objectArray[171] = "&nJa^P2n\n:!S:|\u0011gMag;@8!\fmf\u0001p@T%=Lr!\fn`\nfEY.|\u0010\u007f!\u000ff:\u001d\u007f\\T2|Mg!\u000f<f\u000e\u007f[X5g\u0016\u007f!";
        objectArray[172] = "\u001a\\B=\u0017K\u0016P\u0013e,S\u0011\\\u0013;@aE\u0010Cd\u001c6\u001fJ\u00160KKMI\t-,U\u0016E\u001f;Q\u0007\u0015Z\u0002\\";
        objectArray[173] = "lI&\u0010 O3\u000fm\u0018P\u0016:\u0006c|+\u0019n\u0015c\u00181\t=v";
        objectArray[174] = "7\u0004Isd\"w\u0005W)8\u0019k\u0004U#;uYP\u0011|c\u00197YI*7e>TOx8\u0019";
        objectArray[175] = "\u000f\rO'J7ON\u000fm$\u057c2\b@>K`@K^=Y";
        objectArray[176] = "\nm\u000e-\u0001J\\o\u000bf;\u035b1/YcIXW\u007f[3UE1,X:]DRmUa\u0007%\u000ejEe\u0000T\rl\b1;";
        objectArray[177] = "\u0014^y+b^VOI.fIK\\\"9\u000b\u000fOI%(3NIG)T5QSY5ltW]UIo`\u0001P\\&-q1";
        objectArray[178] = "cAx\"\u007fg;\u001fjbC\u04f8RKnc<g=\t\u007fSxeb\u000fl<:tR";
        objectArray[179] = "rYeS\u001anr@8Qq6bEeT\u001d\u00045\b=\u000eqja\u0000<I\u0010-wEiNqj4G\u007fA\u001e2kH=Vq4sYg\u000bL8aH53\n?5Ix\n\b?e\u0000\u0005";
        objectArray[180] = "E*\u0007~w\u0005\u001a#\u0013{N\u0012\u001d)\u001aw\u0019ME\u007fF\u001bt\u0011\u001a\"\u001fx5\u001cAx";
        objectArray[181] = "\u001bCe,E\u0013D\u0005.$5LI\u0007\u001a-EP C 0\f\u0017Q@&}X,";
        objectArray[182] = "\u0006\b\u0003:HY_W\u0003:\u0001\"\u01273R{\u001b[@\u000fW}\u0000]Z";
        objectArray[183] = "y\u000b\u001aOkLsY\u0016E\u000e\\o\t\u0011Y\u000eZjT\u0015Jn\t*SL5";
        objectArray[184] = "Oy,^H/\u0019{)\u0015r\u0433tp-M\u001e|\u0005n}EH@M2wF\u0019<D?q\u0014\u0016@K~g\u0016I1Hx*Br\u007f\br.\u0014\u0003|\u000e?z/Ky\u000fk)O\u001by\u001a:h/\r#\u0014:rP\u0016\"O3\u0017";
        objectArray[185] = "@{k'/5Lw:\u007f\u0014-K{:!x\u001f\u001b8`\u007f\u0014wZwc}et\\:7F";
        objectArray[186] = "EM\n#\u000b\u0019\u0016J\b&\u000fx\u0012J]#\u001c/@\u001a\u000e|KxEL\u000e'\u0002\u001c@YZ(\u0015";
        objectArray[187] = "9v\u0005\rT]-vEV+^%d^\u000bGlx#\u0004T+IrzRPZW\"r\u0004lO\u00025|T\u000eQQ1}>";
        objectArray[188] = "s\u000fL\fT0m_DZh$lIN\u0007\u0004\u00168\r\u0016QSAs[\u0013\u001bS-bQ\u0010\u0007h3;WB\\\u0019-k_\u0014`";
        objectArray[189] = ">yJSJ_ipKKJ%`|,\u0015^CxmVBWB`m,";
        objectArray[190] = "[r !cSP!9tR\u052b6\u007f4t,\u000b\b..$4m";
        objectArray[191] = "M:h*\u0012i\t.o+TW\u03c3Ar/\r;\u0013< ,\u0012&t~m5Ql\u0005}kx\u0005W";
        objectArray[192] = "+\u00012:\rZq\u0013bk[`y\u001e6~3Y\"Io\u0006T\u0001*I<w\u0002\u001ay\u001eS";
        objectArray[193] = "~\u0014?\u0018Uh(\u0016:So\u0589E\fn\f\u0003`8^m\u0013\u001e\u0007=\f`W\u0006k{\u0000{\u0004o89\u001f=R\u001e;?Rii";
        objectArray[194] = "yD'9\u0005\u0011/F\"r?\u0413BM&*SB3Sv\"\u0005~}Clq\u0004\u000f~E!%?A>O%sNB8\u0002qH\u0006G9V\"(VG,\u0007cH@\u001d\"\u0007y7[\u001cy\u000e\u001c";
        objectArray[195] = "8\u0013\u0010UU\u0011j\u0015DWWsd\u0004SS[\u001fVT\u001f\n\u0002J\u0001PUN\u0000Jx\u000eAWDN\u0001VSC\u0005HpUU\u000eQs";
        objectArray[196] = "\u001b\u0012!ED@AH\u007f\\)\u001c\u0016T\"^E.B\u0010x\u0003\u0012y\u0010\u00179G\u0013\u0013\u0006V|\u0004)I\u001a\u0010rVX\u001f\u0001C%9";
        objectArray[197] = "\u000fiLTT+\u0014h\u0017]11\u001dvL\u000b]\u0003I5\u0013\\\tT\u0002d\u0011\u0017\n8\u0013n\u0012\u000b1";
        objectArray[198] = "\u0006fZOGL\u000ffSL~G\u0007wNO)\u0015_#\u0015\u001e~I\\yVNG\u0013\u0006'O";
        objectArray[199] = "\u007f XA.P((_@i>)&\u001fo5B<*\u000eYS\u0007--\u001c])P$,\u0004]S";
        objectArray[200] = "xbPpq\u0010zb\u00009\fLnr\ng`~95T>1)<r\u001a97X?tWm\f";
        objectArray[201] = "0\u001f(a\u0018ab\u001c7|\u007fy>\t-j\u0013KlDs5\u007f#/\u0005t6\u000e )H \r";
        objectArray[202] = "{h2A>Up;+\u0014\u000f\u04f6\u0016yzMcWgg*E5kde}T4\u0007uo~H\u000fTj{y\u0014~Wl6-/6R\u007f2;U7Srs;/";
        objectArray[203] = "4?\u0002Pe)v{HNY<7 VAY*!yM]%np,J-";
        objectArray[204] = "l>_\u000b\u0002\u0001;`\u000e\u0012\u0004a>8U\u000f,Zed\fwB\u00015oQM\u001b\u00012.\u000fw";
        objectArray[205] = "V(#N\u001aJ\u0005p.\fX/\rq,W@B#z.qET\u0010m/UNI\u0010\u00171ZFC\u000bjcYY^l.-\u000bY_\u001drmWJ\u0011l'3\b\u0013@\u001dq([D/";
        objectArray[206] = "xG\u001fh\u001a:.E\u001a# \u04f9C\u0000D Re|QVd\u001b";
        objectArray[207] = "rJw8'\u0000/\u001a!b:f&\u0015|671xM)i[_9\u0013m22\f0\u0018`.";
        objectArray[208] = "i\u000eh\u0011\u0017Oh\u0000n\u001f\u001d56Sv\u0003@Y\u0004\u00035_\u001d\u0004S\u0001v\u0013\u001e\u000e\"\u0002p^J5";
        objectArray[209] = "\u0016^\b@~;RJ\u000fA8\u0005\u0392%\u0012EaiHX@F~t/\u001a\r_=>^\u0019\u000b\u0012i\u0005";
        objectArray[210] = "WR\u0004J\u0013\u000b\u0003[\u0019N\u0012b\u000bQ\u0018\u0010\u0011\u000e9\u0005[OFXn\u0005_\u000e\f\u0010\u0001]\u0000\u0001N\u0007n";
        objectArray[211] = "XEr|s2F\u0015z*O.S\u0002yt4CQ\u0016)s3'K\u0006z\u0010p?ZF+as9\u0017\u0012\u0010";
        objectArray[212] = "pm@\u0007\u00185\"n_\u001a\u007f-~{E\f\u0013\u001f.7\u001bZCH*`\u001b\u000b\r,/uO\u0004\u001aHhn\u001c\b\u0003,r~Ok";
        objectArray[213] = "\u0019xE^ss\u0015t\u0014\u0006Hk\u0012x\u0014X$YA=N\u000fH1\u0003tM\u000492\u00059\u0019?";
        objectArray[214] = "\t@\u0005?\u001c8O\u0015\u000e/FF^\u001b\n'@\u0011\tA[~,\u007f\n\u0018\u001bsR9_\u0013\u000b)";
        objectArray[215] = "=o\u0019B$z1cH\u001a\u001fb6oHDsP`(\u0015\u001c&\u0007b*A\u001ad}c+L[d\u0007";
        objectArray[216] = "Q\u0004\u001a\"\u001csSB\u001a;'`FFc;_rW:^6\u001fp[F\u001agJw+";
        objectArray[217] = ">;z'}Z>in8x*b4v* FPd5z}\u0015\u0007`k7?Rze47|G\u0007";
        objectArray[218] = "\u001dv-gMR\u001bs2d$S\u0005 4zs\u0004[si\u0016Y]\u0004-;+YDY/";
        objectArray[219] = "Q\u0000\u001a$WsW\u0005\u0005'>rIV\u00039i%\u0016\u000bXUOr\u0013Z\u00183[rS\u0001";
        objectArray[220] = "B%\u0004n\u0011%\u0014'\u0001%+\u0259y`M`B-\u0016!D!QJC3YyJ)\u0002>\u0002#+u\u0005.\u0006$Zv\u0003cR\u001f";
        objectArray[221] = "[Qu\u001be\u000b\fXt\u0003eq\u0003F~\u001es\r\u0005@\u0013_%H\u000eJ,\u0000c\u0003\u0006:";
        objectArray[222] = "-S>V\u001cX(\f>\u0015\t%q_?N\u0003IC\u000f|\u001eX\u001d\u0014\u000b$\u0010\u0004Wp\u000e1D\u000b@\u0014I*\u0017\u0007YpS:Dd\u001cuO;V\u0019\u0019*OxCd";
        objectArray[223] = "Bij7SrBp758*Ruj0T\u0018\u00059;i8)C8klE%Oi3W_3_k2jS!N9\n([/\u0007lu3Zt\u000e\tq;\u0002?B0s;Rv?";
        objectArray[224] = "B\u0003+u\b\u0016N\u000fz-3\u000eI\u0003zs_<\u001eF*.\bk\u001b\u0003j-\b\u001a\u0018\u0005'y3";
        objectArray[225] = "\f\u000b24~rM\u0006in\u001ft[\u001a45sF\fWmm \u0011]Y/,%{K\u0018jo\u001f";
        objectArray[226] = "$.(u\u0013_/}1 \"\u0429I?`yN]8!0q\u0018a;#g`\u0019\r*)d|\"^5=c S]3p7\u001b";
        objectArray[227] = "v(V}`C(sX6Y\u001c~1\tj5..wV=fyv2\u000bufIh3\u00116Y\u0013,4\u001834F,|\u0015\r";
        objectArray[228] = "'Yru\t<gXtl\u0018\u0002{P5n\u0014nI\u0000v3H<\u001e\u0004.a\u0016d\"TpcJ;\u001eS/5\rd \u00025e\u0015\u0002";
        objectArray[229] = "\u0019\u0002\u00029UxEQ\u000e0\u001b\u001bAIe7R\u007fIYR0Nv @\u00058F'Q^U0\u0010\u001b\u001fNOc\u0011j\u001cH\u00027*";
        objectArray[230] = "#o\"}>~#v\u007f\u007fU&3s\"z9\u0014d>{\"Uz06{g4=&s.`Uzeq8o:\":~zxUz0oxx<.9r|yU$\"o %h(0~r\u001d./d\u007f?$,/46B";
        objectArray[231] = "h\u0005\u0014WC\t9\u0017P\u001es_8\t-^\u001a\u000f7\u0019ID\n\\TZQUJ\r%YW\u0018\u001e6";
        objectArray[232] = "-MnPW,!A?\bl4&M?V\u0000\u0006t\nd\u000bln7Af\n\u001dm1\f21S-;\bd@P+v\\_";
        objectArray[233] = "Q1W\\V\u000b]=\u0006\u0004m\u0013Z1\u0006Z\u0001!\u000b|X\fQv\u000ev\u0018G\u001f\u0019V)\u0017\u0005\bv";
        objectArray[234] = "\u0010*n3eB\u0017'th\u0001C\u000f?vmlo\u000f:ltlb\u0000:Jcg^\"(kt`O\u0005\u0000mcd\"\u0003~h\u007f?OV~ r\u0001";
        objectArray[235] = "GxzA\u0004A\u001e?wH\n>\u0010&x\u0014\u0017iG|.J{\u0007A($\u000f\u0004^\u0006%-\u0001";
        objectArray[236] = "e\rc\n$\u001bi\u00012R\u001f\u0003n\r2\fs18KiQ!f`\u001b7\u0007x\u001b2\u0018(\u001a\u001f_s\u001b\"\u000fs\u001eg\t=T\u001f";
        objectArray[237] = "?@iW\u0015\u0015?D\"H\u0003yc\u0016,M\u000b\u0015QBn\u0014]D\u0006BkS\u0016\u000bi\u001a4\\T\u001c\u0006Bk\u0014\u0016\u0000jBo_\t\u0016\u0006";
        objectArray[238] = "/r]+\u001f\u0013}2Gr\u0018ssnB\"\u0000\u001fA<\u0001r^sui[.\u0000\u000e'jD3gLjs\u0007y\u0016Ol>SB";
        objectArray[239] = "J\u0011\u0010bBD\\PU!xKLR\u000b{\u0014y\u001d\u0013R'F.\u001aE[c\u0011AXTkwGU_\u0014\u0001a\u0006\u0010\u001c.";
        objectArray[240] = "2<oi\u001c\n0<? a](=1u6\u000eyio\u0019\u001aU$*?#Q\f7:";
        objectArray[241] = "\u0019DFn(&\u0011\u0015\u0004b:_E@\u0003|23w\u0014F-he _E~9cQA\u0015vo_\u001fQ\u000f%n.\u001cWBqU";
        objectArray[242] = "hS\t?\u001b\u0004:P\u0016\"|\u001cfE\f4\u0010.4\bWm|\u0017m\u0002\u00125BFwR\nS";
        objectArray[243] = "E)V}\tu\u0013+S63s~3\ttJa\u0004b\r2^\u001a\u001f6\u0015uH`N2Sa3";
        objectArray[244] = "a\u0015t\\v^8RyUx!?Pw\foH<*u\u000b2_>\u0014$\u0011bGX";
        objectArray[245] = "\u0006\u001bz\b@\"Y[9]A@PHy,^'TF_\u000bS+_%<_A)\u0001El_Tx@%";
        objectArray[246] = "\u00073&aR\u0013\u00075<7\u0012,Rf8@LJAf\"w+\u0016\u0004g5lI\u0016W74l+";
        objectArray[247] = "\u0002{o]y0\u000ew>\u0005B(\t{>[.\u001aY6o\fB*\u0018g<\u0004\u007f&\nvn<!'\u0001k9As$\u001ev^";
        objectArray[248] = "\"-[g|Ef!\b>m=u#Tapj's\t=,=\"-C{m\u0001j,K|u";
        objectArray[249] = "VDP5.\u001e\u000fDWtp$\u0000IL\u00054MVGLa.]\u0005$KlvG\u0013@Q|%$";
        objectArray[250] = "k#n,\t\u0012?a>zE,73{v^@\u0005g?-\b\u001dRgzdT^(b6\u007fF\u0017R48oH\u0012?a8'E,";
        objectArray[251] = "U'|fQ\u0012VhrvIm\t41\u007fH\u0001;es/\u0016Rl`2$U\u001d\u001d<rxFSl";
        objectArray[252] = "]\u0012\f(tr\u0018\u0010\\#nM\u0001B\u001fym!3\u0012]!3M]\u0012\u001d'o3\u0006\u0014\u0007dlM";
        objectArray[253] = "x`\"\u001146'i6\u0014\r! c?\u0018Z~y?jt7\"'h:\u0017v/|2";
        objectArray[254] = "T0cN6\u0014R5|M_\u0015LfzS\bB\u00121\"?9\u0007\u001cj%B5\u000bM2";
        objectArray[255] = "W<2C0C\u0015/)J}-\u000b24SgA9bw\u000e<\u001cnf,\b{WP&-\u000ebFn";
        objectArray[256] = "5\r&\u0016\u0006S+^\"\u0017lT<H;\u0015\u0000fm\tgMP1nH+KW@mNf\u001fl";
        objectArray[257] = "kn(\u001aR\u0011.sjQG)=g-wRS7qQ\u0012TO-u+E]N5uQ";
        objectArray[258] = "B@\\3?\u0001I\u0013Ef\u000e\u03fb/\u001a\u001747DU\u001b\u00169vD/\u001a\u001747DU\u001b\u00169vD/Q\u0014?b\u0003^OD74?K\u001aS9d]UIW8\u000e\u0006\u0013OH;eS\u0016\u001d\u0015a\u000e\u0006\u0015ARmp@@JB7\u000e\u0006\u0014\u001aT$b\u0006\u0010QK2\u000e@LC\u00168q[M\u0018\u001f]";
        objectArray[259] = "\bj\u001f>PV^h\u001auj\u01ea3nG/R\\LuFt[9TmD-R\u0004X\u007fU\u007fj\u0006Oa\u001dt\u001b\u0005I,IOUEC(\u001f>VC\u000e|$!\f\u0002Mw\u001ap\u0016RU\u0011\u001b3\u001a\u0000\b`\u00185WT3";
        objectArray[260] = "w\u0017G 'E \u001eF8'?/\u0007l: C?|\u001e#(\u0006u\r\u001d%eRN";
        objectArray[261] = "~8hvSM'\u007fe\u007f]2)fj#@e~<<|,\u000bxh68SR?e?6";
        objectArray[262] = "\u0000/\u007f|(.S(}y,OW((|?\u0018\u0005x{$hO\u0000.{x!+\u0005;/w6";
        objectArray[263] = "<z<K\u0015Io}>N\u0011(k}kK\u0002\u007f9-8\u0012V(<{8O\u001cL9nl@\u000b";
        objectArray[264] = "|\u001aqs\rnj[407azYjj[S.\u001f:6\r\u0004,N:r^kn_\n";
        objectArray[265] = "\u0017;Mj&CJ|I-)!CfYw;v\u0014:\u0005+i!\u0017>Xb0C\u0017m\bc0";
        objectArray[266] = "Tlb?pW_?{jA\u021096)8x\u0012C7(59\u001296)8x\u0012C7(59\u001296,='\u000fRc)ozU96*3=YGp\u007f8-\u000396+/;\u001bVnt y\f9ps1y\fFkrjpi";
        objectArray[267] = "21!ANr9b8\u0014\u007f\u02ee_khQ\u0005>037^G)_m/_Fw.n)\u0012\u0012Lfk:\u0016\u00046gj7W\u0004L";
        objectArray[268] = "G)l\r\u0016H\u0001|g\u001dL6\u0010rc\u0015JaG(2N&\u000fDqrAXI\u0011zb\u001b";
        objectArray[269] = "\u0019\u0018\fNWhK\u001b\u0013S0p\u0017\u000e\tE\\BGBW\u0013\r\u0015C\u0015WBBqF\u0000\u0003MU\u0015\u0001\u001bPALq\u001b\u000b\u0003\"K|C\u0011\u0015FQl\u0010r";
        objectArray[270] = "gvY8Xh6d\u001dqh<<p\u001c#\t1 \u0016\u001b#Q4'r\u00013\u0002Wdj\u0010sS&gl]'h";
        objectArray[271] = "8*f]*Xj)y@M@6<cV!rdq;\u0000M\u001c*'\u007fQ$O#,rMM";
        objectArray[272] = "x\u0003rq^x+Cu(!yh\u00164x]\u007fn{#,Qdw\u00030wNg\u0014";
        objectArray[273] = "\u0000\u001c\u0004\u000e\u0019dS\u001b\u0006\u000b\u001d\u0005W\u001bS\u000e\u000eR\u0005K\u0000SY\u0005\u0000\u001d\u0000\n\u0010a\u0005\bT\u0005\u0007";
        objectArray[274] = "Za=*\u007f>\fc8aE\u0328a#lg?8\u0011`g*u`a k=#0\u0002affyQ^fvb~ ]`;6E";
        objectArray[275] = "T!6[FO\u0014 0BWq\u0003$`DP&Qt6\u0010\u0001qT!6[FO\u0014 0BW";
        objectArray[276] = "q\r\tu;\u00017\u0001\u0012&R\bd\u0012\r,>:0QR{im0Q\u0002z-\u0012i\u0016\u000fs#m";
        objectArray[277] = "a\u00133\u007f!>m\u001fb'\u001a&j\u0013byv\u0014:Q<!!C=R?aw{lQ8e\u007fC";
        objectArray[278] = "CEBMF?OI\u0013\u0015},DT\u0017@*y\u0014\u0005O,\u0018'\u001aIJ\u0016F|\u0014\u0002";
        objectArray[279] = "m\u0019$J/e8\u001cv\u0017u\u000e:D%H%Ym\u001au\u0011x\u000em\u0019$J/e8\u001cv\u0017u";
        objectArray[280] = "w?\u000eRkR{3_\nPJ|?_T<x,s\u0005\u0002P\u0015(#DU4@h?^LP";
        objectArray[281] = "NIF\u0002uC\u001cJY\u001f\u0012[@_C\t~i\u0012\u0012\u001a_\u0012PK\u0018]\b,\u0001QHEn";
        objectArray[282] = "J0\rm\u001fa@c\n`\u0016\u0007\u001f4H^\u0000a\u001b%Uw\u001b|p`_v\u0002x\n7Vw\u001axp";
        objectArray[283] = "zio #\rz`onM\u0000\u007f<,\u0006vW)Y/8t\bd=5('k";
        objectArray[284] = "7Nd\u00051-3\u0010bR3Df\u00178\u0014\u001c~1Aflt8}If\u001dw>0\u001d]";
        objectArray[285] = "\u0010<p\u0010/;T(w\u0011i\u0005\u019cG3\u00123cH$r\u001fh9)whGejX!s\u00142\u0005";
        objectArray[286] = "`#\u0016I\u0016u=s@\u0013\u000b\u00134|\u001dG\u0006D`%L\u001aU\u0013cl\u0017_\nz0e\u001cR\u0016";
        objectArray[287] = "Tf%\u001e*U\u0017e3]**\br2\u0005(F:\"qUp\u0012m&7\u0015&X\u0015n<\u0015)Zm";
        objectArray[288] = "\u00033\\qv\u0018G?\u000f(g`T=Swz7\u0006m\u000e+)`\u00033Dmg\\K2Lj\u007f";
        objectArray[289] = "1_reEu*^)l o#@r:L]w\u0003-b\u001f\n<\u0006p1\u001c{\"Vxg ";
        objectArray[290] = "oxk\fxi7yo\u000bq\u000b\u0246Gk\r:yex:\u001f~0";
        objectArray[291] = "Q=vgk\u0013K,md\u000f\u0016ETw`r\u0002G;qem\u0001";
        objectArray[292] = "\u001bzF;\u0016vMxCp,\u0116 8D#\u0015bZ9E.Tb sG(@%Qm\u0017 \u0016\u0019\u00191\u001d#Ge\u0010<\u001bqH\u0019\u001f}\rs\u0017h\u001c{@',&\\qDq]%Z<\u0010J\u0015 [hC*E N9\u0002JSz@9\u00185H{\u001b0}";
        objectArray[293] = "P?J\u0002\nBQ=QU[2\u0002$VKm\u000bY}\f3\u0003U\u0006&U\u000fS\u000b\u0004z\n3";
        objectArray[294] = "7\u0003'_%*(IsM\u001c**\u000fMPf;*\tMAu9*sl\u0003$:|\u000fnE$#G";
        Object[] objectArray2 = objectArray;
        objectArray[295] = "FD\u0000GXg\u0004\u0000JYdcX[^Fd'DJ\t\u0001\u0015$B\u0007]:\u001af\bG\fEX\"BY0";
    }

    private static Class calcClass_984(long l, long l2) {
        Class<?> clazz = null;
        int n = HolderUtil.calcInt_1370(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            HolderUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2952(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2953(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2954(long l, long l2) {
        int n = HolderUtil.calcInt_1370(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = HolderUtil.calcClass_984(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = HolderUtil.calcClass_984(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = HolderUtil.calcField_2952(clazz3, string2, clazz2)) != null) {
                    HolderUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = HolderUtil.calcField_2953(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        HolderUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = HolderUtil.calcClass_984(79778154868499L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2952(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2953(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2954(long l, long l2) {
        int n = HolderUtil.calcInt_1370(l, l2);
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
                clazz3 = HolderUtil.calcClass_984(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = HolderUtil.calcClass_984(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = HolderUtil.calcMethod_2952(clazz, string, clazz2, n2, classArray2)) != null) {
                        HolderUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = HolderUtil.calcClass_984(79778154868499L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = HolderUtil.calcMethod_2953(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        HolderUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = HolderUtil.calcClass_984(79778154868499L, 0L);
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

    private static MethodHandle calcMethodHandle_984(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00b5' || c == '\u00c5' || c == '\u00df' || c == 'U') {
                field = HolderUtil.calcField_2954(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = HolderUtil.calcMethod_2954(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1389(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = HolderUtil.calcMethodHandle_984(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1585(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(HolderUtil.class, "calcObject_1388", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(HolderUtil.class, "calcObject_1389", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

