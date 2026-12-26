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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.core.NonNullList;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlaceRecipePacket;
import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Tuple;
import net.minecraft.resources.ResourceKey;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.tags.TagKey;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.data.recipes.packs.VanillaRecipeProvider;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.world.item.crafting.IMixinShapedRecipe;
import org.rusherhack.client.api.accessors.world.item.crafting.IMixinShapedRecipePattern;
import org.rusherhack.client.api.accessors.world.item.crafting.IMixinShapelessRecipe;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.CraftingRecipeUtil;
import org.rusherhack.client.impl.ModuleCommandUtil;
import org.rusherhack.client.impl.StringSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ExtraCraft
extends ToggleableModule {
    private final NumberSetting<Integer> numberSetting;
    public static ExtraCraft extraCraft;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    public final HashMap<String, RecipeHolder<?>> hashMap;
    private final Queue<Runnable> queue;
    private final org.rusherhack.core.setting.StringSetting stringSetting;
    private final BooleanSetting booleanSetting_2;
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

    private static /* synthetic */ void lambda$onUpdate$9(int n) {
        long l = longValue ^ 0x388220B00B8AL;
        InventoryUtils.clickSlot(n + (4 ^ 5), (3 ^ 3) != 0);
    }

    public static NonNullList<Optional<Ingredient>> calcclass_2371(Recipe<?> object, int n, int n2) {
        NonNullList class_23712;
        block7: {
            ShapedRecipePattern.class_8958 class_89582;
            int n3;
            block8: {
                boolean bl;
                ShapedRecipePattern.class_8958 class_89583;
                block5: {
                    block6: {
                        long l = longValue ^ 0x73DF39C3EE38L;
                        class_89583 = object;
                        class_23712 = NonNullList.method_10213((int)(n * n2), Optional.empty());
                        n3 = VoidUtil8.getInt_79();
                        bl = class_89583 instanceof ShapelessRecipe;
                        if (n3 == 0) break block5;
                        if (!bl) break block6;
                        ShapelessRecipe class_18672 = (ShapelessRecipe)class_89583;
                        int n4 = 3 ^ 3;
                        Object object2 = object = ((IMixinShapelessRecipe)class_18672).getIngredients().iterator();
                        while (object2.hasNext()) {
                            Ingredient class_18562 = (Ingredient)object.next();
                            object2 = object;
                            class_23712.set(n4, Optional.of(class_18562));
                            ++n4;
                        }
                        break block7;
                    }
                    class_89582 = class_89583;
                    if (n3 == 0) break block8;
                    bl = class_89582 instanceof ShapedRecipe;
                }
                if (!bl) break block7;
                class_89582 = class_89583;
            }
            IMixinShapedRecipe iMixinShapedRecipe = (IMixinShapedRecipe)((ShapedRecipe)class_89582);
            Object object3 = iMixinShapedRecipe.getPattern();
            ShapedRecipePattern.class_8958 class_89584 = object = ((IMixinShapedRecipePattern)object3).getData().get();
            Map map = class_89584.key();
            int n5 = 3 >> 2;
            ShapedRecipePattern.class_8958 class_89585 = object;
            object3 = class_89585.pattern().iterator();
            Iterator iterator = object3;
            block1: while (true) {
                int n6 = iterator.hasNext();
                block2: while (n6 != 0) {
                    object = ((String)object3.next()).toCharArray();
                    int n7 = 3 ^ 3;
                    while (n7 < ((ShapedRecipePattern.class_8958)object).length) {
                        int n8;
                        ShapedRecipePattern.class_8958 class_89586 = object[n8];
                        int n9 = n5 * n + n8;
                        class_23712.set(n9, Optional.ofNullable((Ingredient)map.get(Character.valueOf((char)class_89586))));
                        n6 = ++n8;
                        if (n3 == 0) continue block2;
                    }
                    ++n5;
                    iterator = object3;
                    continue block1;
                }
                break;
            }
        }
        return class_23712;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_3) {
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

    private static ItemStack calcclass_1799_1(SlotDisplay object) {
        block12: {
            SlotDisplay class_103022;
            int n;
            block11: {
                boolean bl;
                SlotDisplay class_103023;
                block10: {
                    long l = longValue ^ 0x1C0817B8C3DAL;
                    n = VoidUtil8.getInt_79();
                    class_103023 = object;
                    bl = class_103023 instanceof SlotDisplay.class_10306;
                    if (n != 0) {
                        if (bl) {
                            SlotDisplay.class_10306 class_103062 = (SlotDisplay.class_10306)class_103023;
                            Item class_17922 = (Item)class_103062.item().value();
                            return class_17922.method_7854();
                        }
                        bl = class_103023 instanceof SlotDisplay.class_10307;
                    }
                    if (n != 0) {
                        if (bl) {
                            SlotDisplay.class_10307 class_103072 = (SlotDisplay.class_10307)class_103023;
                            return class_103072.stack();
                        }
                        bl = class_103023 instanceof SlotDisplay.class_10311;
                    }
                    if (n == 0) break block10;
                    if (bl) {
                        SlotDisplay.class_10311 class_103112;
                        SlotDisplay.class_10311 class_103113 = class_103112 = (SlotDisplay.class_10311)class_103023;
                        object = BuiltInRegistries.ITEM.method_46733(class_103113.tag());
                        Item class_17923 = (Item)((Holder)((HolderSet.class_6888)((Optional)object).get()).method_40239().findFirst().get()).value();
                        return class_17923.method_7854();
                    }
                    class_103022 = class_103023;
                    if (n == 0) break block11;
                    bl = class_103022 instanceof SlotDisplay.class_10304;
                }
                if (!bl) break block12;
                class_103022 = class_103023;
            }
            SlotDisplay.class_10304 class_103042 = (SlotDisplay.class_10304)class_103022;
            object = class_103042.contents().iterator();
            while (object.hasNext()) {
                ItemStack class_17992;
                SlotDisplay class_103024;
                SlotDisplay cfr_ignored_0 = (SlotDisplay)object.next();
                ItemStack class_17993 = ExtraCraft.calcclass_1799_1(class_103024);
                while (!(class_17992 = class_17993).method_7960()) {
                    ItemStack class_17994;
                    class_17993 = class_17994;
                    if (n == 0) continue;
                    return class_17993;
                }
            }
        }
        return ItemStack.EMPTY;
    }

    private static /* synthetic */ boolean lambda$onUpdate$3(Integer n) {
        long l = longValue ^ 0x1A06236EC58FL;
        int n2 = VoidUtil8.getInt_79();
        boolean bl = n.intValue();
        if (n2 != 0) {
            if (bl <= false) {
                return (4 ^ 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    private static /* synthetic */ Integer lambda$onUpdate$2(SlotDisplay object, Integer n) {
        long l = longValue ^ 0x1E4576D36C2L;
        SlotDisplay class_103022 = object;
        object = n;
        n = class_103022;
        return Math.max((Integer)object - (3 >> 1), 3 & 4);
    }

    private static /* synthetic */ void lambda$onUpdate$8(int n) {
        long l = longValue ^ 0x594FC2E4E1A3L;
        InventoryUtils.clickSlot(n, 5 >> 3);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive var1_1) {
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

    public static Tuple<NonNullList<ItemStack>, ItemStack> calcclass_3545(Recipe<?> class_18602, int n, int n2) {
        SlotDisplay class_103022;
        Object object;
        RecipeDisplay class_102952;
        NonNullList class_23712;
        block3: {
            long l = longValue ^ 0x560F62DAB931L;
            int n3 = n;
            Recipe<?> class_18603 = class_18602;
            class_23712 = NonNullList.method_10213((int)(n3 * n2), (Object)ItemStack.EMPTY);
            int n4 = 3 ^ 3;
            int n5 = VoidUtil8.getInt_79();
            int n6 = n2;
            int n7 = n3;
            Recipe<?> class_18604 = class_18603;
            RecipeDisplay class_102953 = class_102952 = ExtraCraft.calcclass_2371(class_18604, n7, n6).iterator();
            while (class_102953.hasNext()) {
                object = (Optional)class_102952.next();
                if (n5 != 0) {
                    if (n5 != 0 && ((Optional)object).isPresent()) {
                        Optional optional;
                        Ingredient class_18562 = (Ingredient)optional.get();
                        SlotDisplay class_103023 = class_18562.method_64673();
                        object = class_23712.set(n4, (Object)ExtraCraft.calcclass_1799_1(class_103023));
                    }
                    ++n4;
                    class_102953 = class_102952;
                    continue;
                }
                break block3;
            }
            Recipe<?> class_18605 = class_18603;
            object = class_18605.method_64664().getFirst();
        }
        RecipeDisplay class_102954 = class_102952 = (RecipeDisplay)object;
        SlotDisplay class_103024 = class_103022 = class_102954.result();
        class_102952 = ExtraCraft.calcclass_1799_1(class_103024);
        return new Tuple((Object)class_23712, (Object)class_102952);
    }

    public ModuleCommand getModuleCommand() {
        ExtraCraft extraCraft = this;
        return new ModuleCommandUtil(extraCraft, extraCraft);
    }

    private static /* synthetic */ void lambda$onUpdate$0() {
        long l = longValue ^ 0x58B07B4F3BA4L;
        InventoryUtils.clickSlot(5 >> 3, (4 ^ 5) != 0);
    }

    private static boolean calcBool_152(ItemStack object, SlotDisplay class_103022) {
        long l = longValue ^ 0x1D014A70BE20L;
        Object object2 = object;
        object = class_103022;
        class_103022 = object2;
        int n = 3 ^ 3;
        int n2 = VoidUtil8.getInt_79();
        int n3 = object instanceof SlotDisplay.class_10306;
        if (n2 != 0) {
            if (n3 != 0) {
                SlotDisplay.class_10306 class_103062;
                SlotDisplay.class_10306 class_103063 = class_103062 = (SlotDisplay.class_10306)object;
                Holder class_68802 = class_103063.item();
                Object class_103023 = class_103022;
                boolean bl = ((ItemStack)class_103023).method_41406(class_68802);
                n = bl ? 1 : 0;
                return bl;
            }
            n3 = object instanceof SlotDisplay.class_10307;
        }
        if (n2 != 0) {
            if (n3 != 0) {
                SlotDisplay.class_10307 class_103072;
                SlotDisplay.class_10307 class_103073 = class_103072 = (SlotDisplay.class_10307)object;
                ItemStack class_17993 = class_103073.stack();
                Object class_103024 = class_103022;
                boolean bl = ItemStack.method_7973((ItemStack)((ItemStack)class_103024), (ItemStack)class_17993);
                n = bl ? 1 : 0;
                return bl;
            }
            n3 = object instanceof SlotDisplay.class_10311;
        }
        if (n2 != 0) {
            Object object3 = object;
            if (n3 != 0) {
                SlotDisplay.class_10311 class_103112;
                SlotDisplay.class_10311 class_103113 = class_103112 = (SlotDisplay.class_10311)object3;
                TagKey class_68622 = class_103113.tag();
                Object class_103025 = class_103022;
                boolean bl = ((ItemStack)class_103025).method_31573(class_68622);
                n = bl ? 1 : 0;
                return bl;
            }
            n3 = object3 instanceof SlotDisplay.class_10304;
        }
        if (n2 != 0) {
            if (n3 != 0) {
                SlotDisplay.class_10304 class_103042 = (SlotDisplay.class_10304)object;
                object = class_103042.contents().iterator();
                while (object.hasNext()) {
                    SlotDisplay class_103026;
                    SlotDisplay class_103027 = class_103026 = (SlotDisplay)object.next();
                    Object class_103028 = class_103022;
                    boolean bl = ExtraCraft.calcBool_152((ItemStack)class_103028, class_103027);
                    while (bl) {
                        bl = 4 ^ 5;
                        if (n2 == 0) continue;
                        return bl;
                    }
                }
            }
            n3 = n;
        }
        return n3 != 0;
    }

    private static /* synthetic */ void lambda$onUpdate$7(RecipeDisplayEntry class_102972) {
        long l = longValue ^ 0x53E4A2B4EE3DL;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        RecipeDisplayEntry class_102973 = class_102972;
        ServerboundPlaceRecipePacket class_28402 = new ServerboundPlaceRecipePacket(((Player)ChatTypeDecoration).containerMenu.containerId, class_102973.id(), 5 >> 2);
        ClientPacketListener TrapezoidHeight = class_7462.connection;
        ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28402);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static /* synthetic */ Integer lambda$onUpdate$1(SlotDisplay object, Integer object2) {
        int n;
        long l = longValue ^ 0x398475B08B0EL;
        int n2 = VoidUtil8.getInt_79();
        Object object3 = object;
        object = object2;
        object2 = object3;
        Object object4 = object;
        if (n2 != 0) {
            if (object4 == null) {
                n = 5 >> 2;
                return n;
            }
            object4 = object;
        }
        n = (Integer)object4 + (2 ^ 3);
        return n;
    }

    public ExtraCraft() {
        block2: {
            long l = longValue ^ 0x52EA59F2AE80L;
            ExtraCraft extraCraft = iterator;
            int n = VoidUtil8.getInt_79();
            ExtraCraft extraCraft2 = extraCraft;
            long cfr_ignored_0 = 0x6BF13FECA5B75220L ^ l;
            long cfr_ignored_1 = 0x4024E2D469B754FAL ^ l;
            super("ExtraCraft", "Modifications to crafting", ModuleCategory.MISC);
            ExtraCraft extraCraft3 = extraCraft;
            long cfr_ignored_2 = 0x457905234F9D1DA0L ^ l;
            extraCraft2.booleanSetting = new BooleanSetting("AutoCraft", 5 >> 3);
            ExtraCraft extraCraft4 = extraCraft;
            long cfr_ignored_3 = 0x2A5D747A772E51EAL ^ l;
            long cfr_ignored_4 = 0x36469F1F5C914F8DL ^ l;
            extraCraft3.stringSetting = new StringSetting(extraCraft, "Recipe", "minecraft:map");
            ExtraCraft extraCraft5 = extraCraft;
            long cfr_ignored_5 = 0x331D9C59534C66D1L ^ l;
            extraCraft2.booleanSetting_1 = new BooleanSetting("FastCraft", (3 & 5) != 0);
            ExtraCraft extraCraft6 = extraCraft;
            long cfr_ignored_6 = 0x7E40A5529CE18A6L ^ l;
            extraCraft2.booleanSetting_2 = new BooleanSetting("Inventory", 3 >> 2);
            ExtraCraft extraCraft7 = extraCraft;
            long cfr_ignored_7 = 0x3365E1BA848315A8L ^ l;
            long cfr_ignored_8 = 0x7E0F1DAB2815F81DL ^ l;
            extraCraft2.numberSetting = new NumberSetting<Integer>("Delay", 5, 3 >> 2, 20);
            ExtraCraft extraCraft8 = extraCraft;
            extraCraft2.timer = new Timer();
            ExtraCraft extraCraft9 = extraCraft;
            extraCraft2.queue = new ConcurrentLinkedQueue<Runnable>();
            ExtraCraft extraCraft10 = extraCraft;
            extraCraft2.hashMap = new HashMap();
            ExtraCraft.extraCraft = extraCraft2;
            long cfr_ignored_9 = 0x2B4728E5B66A93E2L ^ l;
            long cfr_ignored_10 = 0x35FB8642B2BC7ED7L ^ l;
            long cfr_ignored_11 = 0x3338425B4355A07BL ^ l;
            long cfr_ignored_12 = 0x4D34477D07CDC85DL ^ l;
            Item class_17922 = net.minecraft.world.item.Items.PAPER;
            Item class_17923 = net.minecraft.world.item.Items.GUNPOWDER;
            Item class_17924 = net.minecraft.world.item.Items.GUNPOWDER;
            Item class_17925 = net.minecraft.world.item.Items.GUNPOWDER;
            extraCraft2.hashMap.put("fd3fireworks", new RecipeHolder(ResourceKey.method_29179((ResourceKey)Registries.RECIPE, (Identifier)Identifier.method_60655((String)"rusherhack", (String)"fd3fireworks")), (Recipe)new ShapelessRecipe("fd3fireworks", CraftingBookCategory.MISC, new ItemStack((ItemLike)net.minecraft.world.item.Items.FIREWORK_ROCKET), List.of(Ingredient.method_8101((ItemLike)((ItemLike)class_17922)), Ingredient.method_8101((ItemLike)((ItemLike)class_17923)), Ingredient.method_8101((ItemLike)((ItemLike)class_17924)), Ingredient.method_8101((ItemLike)((ItemLike)class_17925))))));
            VanillaRecipeProvider class_78032 = new VanillaRecipeProvider(VanillaRegistries.method_46817(), (RecipeOutput)new CraftingRecipeUtil(extraCraft));
            class_78032.method_10419();
            Iterator<String> iterator = extraCraft.hashMap.keySet().iterator();
            int n2 = n;
            Iterator<String> iterator2 = iterator;
            while (iterator2.hasNext()) {
                String string = (String)iterator.next();
                String[] stringArray = new String[3 & 5];
                stringArray[5 >> 3] = string;
                extraCraft.stringSetting.addOptions(stringArray);
                if (n2 != 0) {
                    iterator2 = iterator;
                    continue;
                }
                break block2;
            }
            Setting[] settingArray = new Setting[4 ^ 5];
            settingArray[3 >> 2] = extraCraft.stringSetting;
            extraCraft.booleanSetting.addSubSettings(settingArray);
            Setting[] settingArray2 = new Setting[4];
            settingArray2[2 & 5] = extraCraft.booleanSetting;
            settingArray2[2 ^ 3] = extraCraft.booleanSetting_1;
            settingArray2[2] = extraCraft.booleanSetting_2;
            settingArray2[3] = extraCraft.numberSetting;
            extraCraft.registerSettings(settingArray2);
        }
    }

    private static /* synthetic */ Boolean lambda$onUpdate$6(HashMap hashMap, Integer object2, ItemStack class_17992) {
        HashMap hashMap2;
        HashMap hashMap3;
        block2: {
            long l = longValue ^ 0x16949FA8C15BL;
            hashMap3 = hashMap;
            object2 = hashMap3.keySet().iterator();
            int n2 = VoidUtil8.getInt_78();
            while (object2.hasNext()) {
                HashMap hashMap4;
                ItemStack class_17993;
                hashMap2 = object2.next();
                while (ExtraCraft.calcBool_152(class_17993 = class_17992, (SlotDisplay)(hashMap4 = (hashMap = (SlotDisplay)hashMap2)))) {
                    hashMap3.compute(hashMap, (object, n) -> {
                        long l = longValue ^ 0x2E7A8AD698DDL;
                        SlotDisplay class_103022 = object;
                        object = n;
                        n = class_103022;
                        return (Integer)object - (3 >> 1);
                    });
                    hashMap2 = hashMap3;
                    if (n2 != 0) continue;
                    break block2;
                }
            }
            hashMap2 = hashMap3;
        }
        hashMap2.values().removeIf(n -> {
            long l = longValue ^ 0x4464922DE74BL;
            int n2 = VoidUtil8.getInt_78();
            boolean bl = n.intValue();
            if (n2 == 0) {
                if (bl <= false) {
                    return 3 >> 1;
                }
                bl = false;
            }
            return bl;
        });
        return hashMap3.isEmpty();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ExtraCraft.longValue = VectorUtil.calcUtil3_2(3235054672202511224L, -3913362008736169326L, MethodHandles.lookup().lookupClass()).calcLong_10(223649084761819L);
                        ExtraCraft.listOfObject = new Object[249];
                        ExtraCraft.listOfString_2 = new String[249];
                        ExtraCraft.doVoid_1047();
                        ExtraCraft.map = new HashMap<K, V>(13);
                        var11 = ExtraCraft.longValue ^ 121579829114979L;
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
                        var20_3 = new String[12];
                        var18_4 = 0;
                        var17_5 = "\b\u00a1\u0015f\u0096\u0083p!^X\u0016\u00d8\u00e0\u0086^\u00db\u00e5M\u00f8\u00f0\u0085\u0086\u00ae\u0091 \u00d2\u00b8\u0004\u000fhH\u0088\u0084\u0014\u00e0\u0089\u009d\u0003\u008f\u000e\u0002$\u00b8\u00f8\u0014\u00c4\u00ea\u0081\u00cd\u0087\u0002\u00c5\u00f4LAS\u00ab\u0010t\u008b\u00beR\u00c7\u00cc\u00b1\u00d4\u00ae\\\u0096\u00ce\u009b\u0095\u00d3\u00d0 <\u00ea)b\u00a8s\u009bTb|nz\u00d4sa-\u0018\u001c\u00ea\u001cuCH\u00d5\u00aez\u00b8\u00984c\u0004\u0003 \u0003\u0097\u00112V\u001d\u00fa\u00ef\u009b\u009eFa\u0018\u0000B&\u000b\u00f3\u0019\u00ee\u00f8\u00fa\u00f4\u008d\u00a0\u00ad\u00f8\u00b7R\u007fN? \u00a0l\u001c\u000eP\u00af\u00ad\u00a8\u000e\u008d$\u00a3\u00d0\u00adc\u00f4\u00c9\u00d1OG*\u00ef\u00fa\u00cb\u0019=\u00c5Y\u00d7\u00af_] \u00b1\u0082&\u000e\u0089\u009c\u00b7\f\u00cd\u00d2 \u0082\u00d01L\u00c6x(\u00a3\u0015\u00dc\u00f8\u00c1Z\t\u001f\u009a\u00abK\u00b0\b?\u0018}r\u00bf\u00a5 \u008a\u00ed!\u009aL-\u00b4}\u00e9\u00841\u0096l\u00bf\u00ea\u00b3\u00df$\u00918Gr\u00cc\u00ba+^\u00fb[Zd\u0086U\u00a9\u0087-pz\u00d8\u000e(\u0018\u0098k#\u0010\u00b8\u009b\n\u00d4\"}\u0095\u00b1\u00ac\u0090\u000ei\u000e\u00b79\u00fa\u00ca\u000bTQ\u00c51\u00eb\u00a9J\u0019n\u00f4\u001fS\u0006\u0010\u00e4\u00c12\u00c8V\u0087\n\u00e4\u00ac\u00b2\u00c2\u009f\u001d\u00b2\u00c9\u00e2";
                        var19_6 = "\b\u00a1\u0015f\u0096\u0083p!^X\u0016\u00d8\u00e0\u0086^\u00db\u00e5M\u00f8\u00f0\u0085\u0086\u00ae\u0091 \u00d2\u00b8\u0004\u000fhH\u0088\u0084\u0014\u00e0\u0089\u009d\u0003\u008f\u000e\u0002$\u00b8\u00f8\u0014\u00c4\u00ea\u0081\u00cd\u0087\u0002\u00c5\u00f4LAS\u00ab\u0010t\u008b\u00beR\u00c7\u00cc\u00b1\u00d4\u00ae\\\u0096\u00ce\u009b\u0095\u00d3\u00d0 <\u00ea)b\u00a8s\u009bTb|nz\u00d4sa-\u0018\u001c\u00ea\u001cuCH\u00d5\u00aez\u00b8\u00984c\u0004\u0003 \u0003\u0097\u00112V\u001d\u00fa\u00ef\u009b\u009eFa\u0018\u0000B&\u000b\u00f3\u0019\u00ee\u00f8\u00fa\u00f4\u008d\u00a0\u00ad\u00f8\u00b7R\u007fN? \u00a0l\u001c\u000eP\u00af\u00ad\u00a8\u000e\u008d$\u00a3\u00d0\u00adc\u00f4\u00c9\u00d1OG*\u00ef\u00fa\u00cb\u0019=\u00c5Y\u00d7\u00af_] \u00b1\u0082&\u000e\u0089\u009c\u00b7\f\u00cd\u00d2 \u0082\u00d01L\u00c6x(\u00a3\u0015\u00dc\u00f8\u00c1Z\t\u001f\u009a\u00abK\u00b0\b?\u0018}r\u00bf\u00a5 \u008a\u00ed!\u009aL-\u00b4}\u00e9\u00841\u0096l\u00bf\u00ea\u00b3\u00df$\u00918Gr\u00cc\u00ba+^\u00fb[Zd\u0086U\u00a9\u0087-pz\u00d8\u000e(\u0018\u0098k#\u0010\u00b8\u009b\n\u00d4\"}\u0095\u00b1\u00ac\u0090\u000ei\u000e\u00b79\u00fa\u00ca\u000bTQ\u00c51\u00eb\u00a9J\u0019n\u00f4\u001fS\u0006\u0010\u00e4\u00c12\u00c8V\u0087\n\u00e4\u00ac\u00b2\u00c2\u009f\u001d\u00b2\u00c9\u00e2".length();
                        var16_7 = 24;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ExtraCraft.calcString_1065(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "t\u00fdX\u00a3\u0011\u00bc\u00d6\u00a0\u00c5\u008d\u00a0\u008b\u00fd;7&\u0087\u00da.\u00cb\u00a7\u00e9'6 \u00ad\u009e\u00e3\u00f6\u0005\u00ed\u0090\u0095\u00af\f\u00f0jCGZp\u00b0i\u00ca\u001d\u0081\u00ad\u0088\u000f \u001e\u00da\u0015\u0001n\u0083#";
                            var19_6 = "t\u00fdX\u00a3\u0011\u00bc\u00d6\u00a0\u00c5\u008d\u00a0\u008b\u00fd;7&\u0087\u00da.\u00cb\u00a7\u00e9'6 \u00ad\u009e\u00e3\u00f6\u0005\u00ed\u0090\u0095\u00af\f\u00f0jCGZp\u00b0i\u00ca\u001d\u0081\u00ad\u0088\u000f \u001e\u00da\u0015\u0001n\u0083#".length();
                            var16_7 = 24;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ExtraCraft.calcString_1065(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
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
                ExtraCraft.listOfString = var20_3;
                ExtraCraft.listOfString_1 = new String[12];
                ExtraCraft.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u00c2\u0081w\u0012H\u00fd}*F\u00b0d\u00d1=(J\u0001_qp\u008e\u00ad\u0013\u00fa\u00e9";
                var5_15 = "\u00c2\u0081w\u0012H\u00fd}*F\u00b0d\u00d1=(J\u0001_qp\u008e\u00ad\u0013\u00fa\u00e9".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ExtraCraft.listOfLong = var6_12;
        ExtraCraft.listOfInteger = new Integer[3];
        ExtraCraft.listOfString[1] = "\u0082\u00bd\u00c8vCa\u00f4\u00cc0\u008f\u00aa\u008c\u00bd+\u00f2\u0098";
        ExtraCraft.listOfString[2] = "HOp\u00c5\u00f5\u00b3O\u007f";
        ExtraCraft.listOfString[3] = "\u00fd\u00a2y\u00ee\u00f4\t\u00eb`\u009b\u008a\u00bfh^\u00fe\u009c1";
        ExtraCraft.listOfString[9] = "\u0097\u00cc\u00e9[n\u00d2\u0081\u00a0";
        ExtraCraft.listOfString_2[1] = "java/lang/Boolean";
        ExtraCraft.listOfString_2[5] = "java/lang/Integer";
        ExtraCraft.listOfString_2[30] = "java/lang/Void";
        ExtraCraft.listOfString_2[68] = "java/lang/Character";
    }

    private static IdentifierException calcclass_151_498(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1065(byte[] byArray) {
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

    private static String calcString_1066(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x19F0;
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
            ExtraCraft.listOfString_1[n2] = ExtraCraft.calcString_1065(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1311(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ExtraCraft.calcString_1066(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1498(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1306(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1DA9;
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
            ExtraCraft.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1307(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ExtraCraft.calcInt_1306(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1499(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1308(long l, long l2) {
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
            case 0 -> 29;
            case 1 -> 48;
            case 2 -> 28;
            case 3 -> 49;
            case 4 -> 11;
            case 5 -> 16;
            case 6 -> 20;
            case 7 -> 26;
            case 8 -> 54;
            case 9 -> 17;
            case 10 -> 22;
            case 11 -> 44;
            case 12 -> 42;
            case 13 -> 10;
            case 14 -> 35;
            case 15 -> 14;
            case 16 -> 18;
            case 17 -> 24;
            case 18 -> 58;
            case 19 -> 13;
            case 20 -> 1;
            case 21 -> 41;
            case 22 -> 0;
            case 23 -> 27;
            case 24 -> 21;
            case 25 -> 52;
            case 26 -> 2;
            case 27 -> 8;
            case 28 -> 38;
            case 29 -> 50;
            case 30 -> 55;
            case 31 -> 19;
            case 32 -> 30;
            case 33 -> 60;
            case 34 -> 34;
            case 35 -> 9;
            case 36 -> 25;
            case 37 -> 23;
            case 38 -> 56;
            case 39 -> 37;
            case 40 -> 32;
            case 41 -> 47;
            case 42 -> 53;
            case 43 -> 46;
            case 44 -> 51;
            case 45 -> 15;
            case 46 -> 45;
            case 47 -> 62;
            case 48 -> 6;
            case 49 -> 31;
            case 50 -> 63;
            case 51 -> 39;
            case 52 -> 43;
            case 53 -> 33;
            case 54 -> 12;
            case 55 -> 57;
            case 56 -> 5;
            case 57 -> 61;
            case 58 -> 59;
            case 59 -> 36;
            case 60 -> 4;
            case 61 -> 40;
            case 62 -> 3;
            default -> 7;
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
        ExtraCraft.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1047() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "-\u0013\u0010:)|3\u001b\nuOh4\u001a+:w";
        objectArray[1] = Boolean.TYPE;
        ExtraCraft.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "7>\u0003%\t37>\u0014y\u0005<-u\u0014g\u0005)*\u0004@?R";
        objectArray[3] = ",7-)<>,7:u016|:k0$1\rh0ad";
        objectArray[4] = "mn~MnKqt|\u0011t_aw7\u0000pWgrmM}Nk2l\u0017uRq2Z\frJcuw\u0006nkvuu\u0010";
        objectArray[5] = Integer.TYPE;
        ExtraCraft.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = "GZ.T\u0018\u0002LU?\u001b\u007f\u0000Y^?PD";
        objectArray[7] = "&p\n!%;8x\u0010nH! }\u0019#\u007f'#\u007f";
        objectArray[8] = "*N\u0016\u001eya4F\fQ1a.L\u0014\u00168zn\u007f\u0012\u001a3}#N\u0014\u001a";
        objectArray[9] = "g\u001d\u0019\u0005\u00055{\u0007\u001bY\u001f!k\u0004PH\u00182mA\rN\u00034a\u0001\u0019\u0005$%|\u001b\u0017E\u0010";
        objectArray[10] = "}/\"\n)$v 3EH*}+7\u001f";
        objectArray[11] = "(,DYo\u000f6$^\u0016'\u000f,.FQ.\u0014l\u000f[~4\u0014!9[W/";
        objectArray[12] = "Ztv\u0012\u0013]ZtaN\u001fR@?aP\u001fGGN3\u000bL\u0007";
        objectArray[13] = "\u001b~&G{\u0019\u001b~1\u001bw\u0016\u000151\u0005w\u0003\u0006Dc^%E";
        objectArray[14] = "D{_\u0015Z[ZsEZ8G]n";
        objectArray[15] = "RS~Z\u0018NRSi\u0006\u0014AH\u0018i\u0018\u0014TOi?EC";
        objectArray[16] = "H\u0018k%8+H\u0018|y4$RS|g41U\"-8bs";
        objectArray[17] = "c\u000fdv\b.c\u000fs*\u0004!yDs4\u00044~5!hVw=";
        objectArray[18] = "d-\u001bcq9o\"\n,\u001d:a \bc1";
        objectArray[19] = "Q#yXq^O+c\u0017\u0016_^0nM0Y";
        objectArray[20] = "\u0002fTCA\u0000\u001e|V\u001f[\u0014\u000e\u007f\u001d\u000e_\u001c\bzGCZ\u0018\u001dx\u001d\u0558";
        objectArray[21] = "B>nH4\"\\6t\u0007K\"M*}";
        objectArray[22] = "V{\u0019\u0014^ZV{\u000eHRUL0\u000eVR@KAU\u000f\u0005\u0005";
        objectArray[23] = "1\n<5@B1\n+iLM+A+wLX,0y,\u0014\u0012";
        objectArray[24] = "\f\u001aM_:\u0019\u0012\u0012W\u0010G\t\u0012";
        objectArray[25] = "\t#:iHy\t#-5Dv\u0013h-+Dc\u0014\u0019\u007f\u007f\u0013 ";
        objectArray[26] = "\u0004l\u001f\u0016%9\u0004l\bJ)6\u001e'\bT)#\u0019VX\r|e";
        objectArray[27] = "\u000f\u0006\r/]>\u000f\u0006\u001asQ1\u0015M\u001amQ$\u0012<H1\u0002nV";
        objectArray[28] = "Y\u0018Gy\u0006lY\u0018P%\ncCSP;\nvD\"\u0002gY<\u0002";
        objectArray[29] = "OK47\u0000@SQ6k\u001aTCR}z\u001e\\EW'7\u0013EI\u0017&m\u001bYS\u0017\u001aw\u0004PNM<k\u000b`TP?j";
        objectArray[30] = Void.TYPE;
        ExtraCraft.listOfString_2[30] = "java/lang/Void";
        objectArray[31] = "!C^R&s!CI\u000e*|;\bI\u0010*i<y\u0019E~/";
        objectArray[32] = "\u0014P\rb\u0006>\nX\u0017-[?\fT\u001an\u0006\u0018\nC\u001ebE";
        objectArray[33] = "V\"\u000esw]H*\u0014<\u0011IO++w-";
        objectArray[34] = "\u000b`\n}\u001a2\u000b`\u001d!\u0016=\u0011+\u001d?\u0016(\u0016ZGkOo";
        objectArray[35] = "\"\u0013\u0014~La>\t\u0016\"Vu.\n]3Qf(O\u0006$Wx>O'9Sq?";
        objectArray[36] = "G8\u000b9MaG8\u001ceAn]s\u001c{A{Z\u0002N'\u00138\u001b";
        objectArray[37] = "h\u0013\u0010\"\r\u0003h\u0013\u0007~\u0001\frX\u0007`\u0001\u0019u)V5Y";
        objectArray[38] = "B\u001a\u0014\u00138?B\u001a\u0003O40XQ\u0003Q4%_ Q\rgn\u001b";
        objectArray[39] = "L`s\"6\u0015Pzq~,\u0001@y:o+\u0012F<gi0\u0014J|s\"\u0006\u000fL~qm*3Ff`e*\u0007";
        objectArray[40] = "c4R,\"\u0019h;Cc^\u0000g;E/`\u0010";
        objectArray[41] = "k,'r\u001e1k,0.\u0012>qg00\u0012+v\u0016biB";
        objectArray[42] = ",>\u001bur\u0018,>\f)~\u00176u\f7~\u00021\u0004^k,As";
        objectArray[43] = "`M$+K0`M3wG?z\u00063iG*}wa5\u0015i<\f3iG*}wa5\u0015i9";
        objectArray[44] = "N\f\u00111\u001dwR\u0016\u0013m\u0007cB\u0015X|\u0000pDP\u0005z\u001bvH\u0010\u00111!wL\u001c\u0013m<gU\n\u001fq\b";
        objectArray[45] = "\u0001Qb\u001d0^\u001fYxRQI\u0001Uw\bm";
        objectArray[46] = "\u001a)\u001f`,0\u001a)\b< ?\u0000b\b\" *\u0007\u0013X\u007fq";
        objectArray[47] = "2$4h0O.>64*[>=}%-H8x #6N484h\u0011N/?=!\u0011_)\":(%";
        objectArray[48] = "AE\u007fwarAEh+m}[\u000eh5mh\\\u007f=a4+";
        objectArray[49] = "}{bv\u007f?aa`*e+qb+;a#wgqvl:{'d;n/azj*~du|lvD\u0007{ql6L(a}w9n>Q{d>y#|nH=c?";
        objectArray[50] = "}3lwX\u0000}3{+T\u000fgx{5T\u001a`\t)n\f[";
        objectArray[51] = "\u0003:Tf#\u0003\u0003:C:/\f\u0019qC$/\u0019\u001e\u0000\u0014{y";
        objectArray[52] = "I4[N\u001b3U.Y\u0012\u0001'E-\u0012\u0003\u0005/C(HN\u0000+V*\u0012\u031c";
        objectArray[53] = "S:\u0000;x;S:\u0017gt4Iq\u0017yt!N\u0000L\"-d";
        objectArray[54] = "(\r&=^\b(\r1aR\u00072F1\u007fR\u001257c#\u0000QtL1\u007fR\u001257c#\u0000Qp";
        objectArray[55] = "3\u001a=d\u000bS/\u0000?8\u0011G?\u0003t)\u0015O9\u0006.d\u0018V5F\u001d&\u0016D=\u0004)";
        objectArray[56] = ">\u0006\u00079Q\u0017>\u0006\u0010e]\u0018$M\u0010{]\r#<B'\u000fKe";
        objectArray[57] = "l\t:\u001d\u0006nl\t-A\navB-_\ntq3x\u0000_";
        objectArray[58] = "-\u0005W0$&-\u0005@l()7N@r(<0?\u0011+py";
        objectArray[59] = "8\u001d\u001fS\u0002z8\u001d\b\u000f\u000eu\"V\b\u0011\u000e`%'ZM]*n";
        objectArray[60] = "5\u0002}\u001c2_+\ngSQK/";
        objectArray[61] = "\u001a\r.!!<\u0006\u0017,};(\u0016\u0014gl? \u0010\u0011=!29\u001cQ(l0,\u0006\f&} g\u0002\u0010;c7g\u001c\u000b,b}*\u0007\u001e/{:'\u0012Q\u0000B:1\u001c\u0011\u001ag29\u0010\u0013,| \u001b\u0010\u001c \u007f6";
        objectArray[62] = "\u001c,\u0004Bj4\u001c,\u0013\u001ef;\u0006g\u0013\u0000f.\u0001\u0016HU2jV*\u001c\rt.-qIY?";
        objectArray[63] = ">b<b\u0002c\"x>>\u0018w2{u/\u001c\u007f4~/b\u0011f8>:/\u0013s\"c4>\u00038&\u007f) \u001488d>!^u#q=8\u0019x6>\u0012\u0001\u0019n8~\b$\u0011f4t\t)\u0013\u007f!u\u000b-\u0004b4b5";
        objectArray[64] = "\u001c&(\"!>\u0002.2m@;\u0002.1-n'";
        objectArray[65] = "d1\u0007|U~x+\u0005 Ojh(N1Kbn-\u0014|F{bm\u00011Dnx0\u000f T%|,\u0012>C%b7\u0005?\thy\"\u0006&Nelm)\u001fNsb-3:F{n'27Db{&";
        objectArray[66] = "\u0016f\u0000AO\u000f\u0016f\u0017\u001dC\u0000\f-\u0017\u0003C\u0015\u000b\\LV\u0017Q";
        objectArray[67] = "G\u0010qx\u000f|L\u001f`7bxL\u0003fzUu_";
        objectArray[68] = Character.TYPE;
        ExtraCraft.listOfString_2[68] = "java/lang/Character";
        objectArray[69] = "G/85I)L )z41_' 3";
        objectArray[70] = "mz";
        objectArray[71] = "C$\u001aF(\u007fC$\r\u001a$pYo\r\u0004$e^\u001e_Pp ";
        objectArray[72] = "[8TL{7G\"V\u0010a#W!\u001d\u0001e+Q$GLh2]dU\u0007h6A8VLj-Y'R\fmly%W\u0017e'w%^\u000fh,P";
        objectArray[73] = "w\u001b2N(F\u0002;9A9\t\u007f#*F0@\u0017";
        objectArray[74] = "&\u0018:\u000f@_\u000f!&\u0015B\u0003\u001556\u0016\t\u0012\u0012&0ST\u0014\t <\u0013@_.1!\tN\u001f\u001ao";
        objectArray[75] = "{y!\u001af?{y6Fj0a26Xj%fCb\f3a";
        objectArray[76] = "oUG\u0004x\u0011oUPXt\u001eu\u001ePFt\u000bro\u0004\u0018'M%S_Kf\u000b^\u0007\u000b\u001d!";
        objectArray[77] = "\u001a&&\u0017{:\u0006<$Ka.\u0016?oZe&\u0010:5\u0017h?\u001cz4M`#\u0006z.[c*\u0016 2\u0017Y#\u0014-$K@!\u0005!5";
        objectArray[78] = "$p,R4p$p;\u000e8\u007f>;;\u00108j9JoDi*";
        objectArray[79] = "N~d\u0019UkRdfEO\u007fBg-TKwDbw\u0019FnH\"eRFjT~f\u0019JqEyoR\tSNhv[B]@xfPHlX";
        objectArray[80] = "\u0001Jc\u0013qa\u001dPaOku\rS*^o}\u000bVp\u0013bd\u0007\u0016qT-c\u0007V`Rt:9QjYlc8QaJKu\u0000\\hXqV\u000fKa";
        objectArray[81] = "\u000eyGs\u0019k\u000eyP/\u0015d\u00142P1\u0015q\u0013C\u0004jE2";
        objectArray[82] = "8o\u000e5\u0007b8o\u0019i\u000bm\"$\u0019w\u000bx%UH\"\\;";
        objectArray[83] = "@\u0000\u0014D\b\u0018\\\u001a\u0016\u0018\u0012\fL\u0019]\t\u0016\u0004J\u001c\u0007D\u001b\u001dF\\\u0015\u000f\u001b\u0019Z\u0000\u0016D\u0017\u0002K\u0007\u001f\u000fT @\u0016\u0006\u0006\u001f";
        objectArray[84] = "\bTEQb,!mYK`p;yIH+a<jO\rvg'lCMb,\u0000}^Wll4#";
        objectArray[85] = "\u0018q\u0012W+f\u0018q\u0005\u000b'i\u0002:\u0005\u0015'|\u0005KWAv=";
        objectArray[86] = "YAV\u000f\u0012&YAAS\u001e)C\nAM\u001e<D{\u0015\u0018M{";
        objectArray[87] = "L<zKk3L<m\u0017g<Vwm\tg)Q\u0006;V4k";
        objectArray[88] = "\u00142u\u0011\u000e$\u00142bM\u0002+\u000eybS\u0002>\t\b0\u0006Px";
        objectArray[89] = "\u0015U*D~R\u0015U=\u0018r]\u000f\u001e=\u0006rH\booZ \u000bI\u0014=\u0006rH\booZ \nJ";
        objectArray[90] = "i0\"6\u0002-i05j\u000e\"s{5t\u000e7t\n` Yv";
        objectArray[91] = "\u0006qI\u001dU\"\u0006q^AY-\u001c:^_Y8\u001bK\f\u0003\u000b{Z0^_Y8\u001bK\f\u0003\u000b{\\";
        objectArray[92] = "u\u001f3~Fcu\u001f$\"JloT$<Jyh%pi\u00199";
        objectArray[93] = "m\u0001c(\\6m\u0001ttP9wJtjP,p; ?\u0003m";
        objectArray[94] = "\u0000V${:\u0005\u0000V3'6\n\u001a\u001d396\u001f\u001dlfmoYJP<4$\u001f1\u0005hmo";
        objectArray[95] = "I\u0004S\u00064uI\u0004DZ8zSODD8oT>\u0015\u001el/";
        objectArray[96] = "\u0015)-29\u000f\t3/n#\u001b\u00190d\u007f'\u0013\u001f5>2*\n\u0013u/j.\u0014\u000e(dr.\u000e\r48we?\f>$h\u001b\u001b\u00190/h";
        objectArray[97] = ",!md\u001fT,!z8\u0013[6jz&\u0013N1\u001b/yD";
        objectArray[98] = "\u0000As%\u0018)\u0000Ady\u0014&\u001a\ndg\u00143\u001d{6<Ds";
        objectArray[99] = "r\"UT*4r\"B\b&;hiB\u0016&.o\u0018\u0010Lrj";
        objectArray[100] = "c Q!azh/@n\u0002w})";
        objectArray[101] = "2 IoG\tj4F\u007f&\u001fj7PnqN6c\u000e\u0002\u001c\u0016f7MoXM4a";
        objectArray[102] = "vPV\u000b]\u00100]_\u001c4\u0015$\\|\u001a^'%L[\u0006R\u001330\u001e\u0002I\u001ex\u0000\u0019XQ\u0018(0C_R\u00050\\KX\n\u0018H";
        objectArray[103] = "f+i.:\u001c>?f>[\u00012-t$73aa$|kdfa.}?\u0016ams![";
        objectArray[104] = "4\u0017+R\u0018Qy\u0016fUgVd\u001epB\nmg{*_\u0000P2\u0003mF\u001eT\tB'\u0006YH{E+[\u0005,";
        objectArray[105] = "2|f\u007f3grp~> \u0018'\u001c#lbu:s$`3)n\u001c#lbu:s$`3)n\u001c";
        objectArray[106] = "[\u000b~Rk\u0016\t\u00184QS)7\u00164\u0012(RKD'X+";
        objectArray[107] = "\u0001\t|W\u0010*QR#\\-p\\\u0011\u007f\u000bAB\u000eS&U-.PTe\rB/LS%l\u001ctA\u0012x\u0001]wU\u000e\u001f";
        objectArray[108] = "Q\u00112#\t\t\u0005\f;}_9Dsk&]TY\u001cl*\f\b\rsk&]TY\u001cl*\f\b\rs";
        objectArray[109] = "=z#\u0004 7oii\u0007\u0018\u01c1Qq)\u0011xp,n)\u0016)";
        objectArray[110] = "M+]\u0018!\u001bH&\u0014LA\u001aF?A'z\u0000\u001e7MH{\u001c\u0019w,";
        objectArray[111] = "8.Ch}\u0006`'\u0006o%{`edu(\u0000lx@\u000f|K; X}{Gf|<";
        objectArray[112] = "\u0011)Z~xGK)\u0005)\u001e\u0015\u001c<\u001bN%DEic\"\u007fG\u00018\f#c@AY";
        objectArray[113] = "\b%\u0019q42Y+\u001b3O;\u0004\"\u001f &7=,\u001f0\"QZuAs+#]y\u001c/O";
        objectArray[114] = "\u0016Ya\r\u000b`NP$\nS\u001d@\u0004bj\f'N\u0004ePPwE\r\u001e";
        objectArray[115] = "@\u0003\u0006\u001a'VH\u0000\u0012\ty?\u001c\n\u0017\u0004$S.YSZ~\u0002y^\u0000Z.\u000e\u0016Y\f\u000brZy^\u0000Z.\u000e\u0016Y\f\u000brZy^\u000f\t=[\u0010V\f\u001d.\u0005y";
        objectArray[116] = "\u007f\u007f\u001c,q\n-lV/I\u03b7\u0013cD5v\u0014zk^1%";
        objectArray[117] = ",\u0016Y*Spt\u001f\u001c-\u000b\rxC^1\u001a\r,\u0016Y*Spt\u001f\u001c-\u000b\r";
        objectArray[118] = "i\b3V\\5a\u00127\u0005>;j\u0005<\u0013>c>\n<\u0012\u0004?n\u00015i\u0007l>U5\u001b\u0000`c\tQ";
        objectArray[119] = "o[*C)$=H`@\u0011\u026d\u0003Jn\u0006!(dT,H|X8K(Bp79W/\u0002\u0011cb\u0013kY~b~\u0014+8pf\u007f\u0014-\u0004s1{\u0017\u0011";
        objectArray[120] = "tw\u001a(j\u0002muM)\u0006\bq,\u0005\u0004=Y(r}1y\u0018-\"\u0016.>\u001fjI";
        objectArray[121] = "p\u0013\t\u0001\b71\u0010\u001d\u001do4 \u001f\u001d\u00128eqME~T;x\b\u0018\u0011U'\u007fH";
        objectArray[122] = "\u0014=HZ]\u000eA%\n\u0000_?C;\u001f\u0004\\h\u0010`K_\u0000?\u0014=\u000eQ@[\u0011j\u001f\u001eA";
        objectArray[123] = "Y\u000bWu\u0007v[K^%gzP\u000eY(\u000bH\u0003N\u0007q[\u001fTNU6\f!E\u0003^3g";
        objectArray[124] = "eGqj\byx\u00170=r\u007fo\u0004nc\u001eM=F7=r!cAte\u001d \u007fF4\u0004C{r\u0007ii\u0002xf\u001b\u000e";
        objectArray[125] = "9MVlG\u00057\u0017Po7F?@\u000btoS%P\u0005c7\u0001?\u0012\u0012nX\u0000#\u0015R\u000f\u000e\nd\u0015\f}\t\u00069Ih";
        objectArray[126] = "W5w\u000b@<\n7e\u001cG\u0004\u0005+{\u001dy?Ts#e\u0017}\u0011't\u0003On\u0005 le";
        objectArray[127] = "b\rsg\u0001H3\u0003q%zU`\tl6=E\tT!aDO{S-<\u0018+b\rsg\u0001H3\u0003q%z";
        objectArray[128] = "\u001ci\u0017`\u0000>\u0019d^4`+\u001bsfd\u0001}\fn\te\u001dzL\u000fYe\u0001)\r5\u00055\n v";
        objectArray[129] = "\\\u000fCj5_CHD-^_Y\u0015@\u0006e\u000e\u0003@86/I\u0004\u001cR0:ERp";
        objectArray[130] = "V@ \u001bAsG\r+\u001e*&X\u001a0\u000bK+D|sXK DF/\b@)?E|X\u0014)MBp\u0005HM";
        objectArray[131] = "D)5]\u0004\nC%d\u0001Pe\u0001%@P\\\u001f48qYDeD)i\u000b\u000e\u0004\u001a 3H\re";
        objectArray[132] = "\u0016.L+>\u0015\u0012'Hq\u0006\f\u0010$\"s>\u0010\u0014:N{9H\tB";
        objectArray[133] = "sH:A}5jJm@\u0011?v\u0013%m*n/L]\u0003,j!N3Hl,n\u0018]";
        objectArray[134] = "rZn\"tkh\u000e,8\u0006kiQm\u000e=:1\r\u00150:lw_+!wgr4";
        objectArray[135] = "n\u0004s[`epF=\u0006\u0010gc\u0007-\f|U0GsU,\u0002gG!\u0012{<v\n*\u0017\u0010";
        objectArray[136] = "\t\u001b|:e-\\B}eZ)\u000bZ}e6\u001bY\u0017\"9Z#[G%=;v\u0002Fz\u00025q\u0007\u001e\"c`(\u0006A\u001d;jvXBo<f+\u0004&";
        objectArray[137] = ";q>#\t\u007fk3:F\rx,Jo|\u0014h+p3,\u001faPuj'\u0018~j):,\u0011\u0005op1+\u000e?3 :\"u";
        objectArray[138] = "\"K,AaEwI%[n*~J5KwFL\u0019u\u0015/\u0011\u001b@8V*FqF-Z|*";
        objectArray[139] = "BAkG|\u0012O\u0014;M\u0017\u0015^\u0012GEk\u001dU\u0018{=.\u0012\nE<W.\u0003]\u0018~=sDT\u0007xQ{C\f\u001a\u0000";
        objectArray[140] = "}\\X34\u00048\u001eS6+:!LD76V\u0013\u0018\u0001kl\u0002D\u001aYn+[+\u001bEik:";
        objectArray[141] = "\u0011\u0014\u001dK'\t\tW\u001eMK\u001f\u0015L\u0013;*\u000b\u000fV\u007fL{\u000e\u0013\u0012\u0002\u0014rK\u0014J\u007f";
        objectArray[142] = "DxwHFs\u0001:|MYM\u0018hkLD!*<.\u0010\u001f|}j*M\u001br\u001c?sLDM";
        objectArray[143] = "p\u0017{s$\u0011s@\u007fp\u0018H|Ug*tz(\u0014;q\"-.\u0013f c\u0017rCm)\u0018";
        objectArray[144] = "F_&\u0001x\u000b\u0014Ll\u0002@\u040b*^\"\u0011:\u001cDSwA0";
        objectArray[145] = "\u001d\u000eI\\XP\u0018\u0003\u0000\b8Q\u001a\u00148XY\u0013\r\tWYE\u0014Mh\u0007YYG\fR[\tRNwW\u0002\u0002UQM\u000bR\t\\*";
        objectArray[146] = "\u001e__\t\r{YS\u000b\r\u0002\u0015IX\u0002\u0011\u0001B\u0017\u0000QOmg\u001d\u0001\nI\u0002(X\u0007W";
        objectArray[147] = "H\u0013g\u001564\u001dJfJ\t0JRfJe\u0002\u001b\u0017:\u00157UW@;FheXBtB\tl\u0017\u00148I{k\u001bId-";
        objectArray[148] = "V\u001aIt\u0013$\u0007\u0017Ou,rWZQ\u0018\u0013.[GV\"O~PN-";
        objectArray[149] = ";1jn52lf*g1L\u01d2\t`m66cfaq1v\u0002";
        objectArray[150] = "=__\u0016]qg_\u0000A;#0J\u001e&\u0000rh\u0017f\u0018\u0007$.DX\tJ/+/";
        objectArray[151] = "O?e~\u001aK\u0014w{o\u001a:\u0013&r\u0006_[O5ci^GHu\u0002=\u0005\u0003\f.m<\u0019\u0004LO9g]@\u0017 8{Z\u0000v";
        objectArray[152] = "~p\u007f\u001e?ovj{M]mw~t[]b+udY1j,-y!";
        objectArray[153] = "Vv\u00055\\8Vb\u0000lMG\u0015~R4J;\u0002if8M;\u000euR.1~\nn_e\u0001yPvY51#WuD-]+P-YU";
        objectArray[154] = "b#xthc3.~uW3ghZu'/\u000e*,\"i7|- \u007f5S";
        objectArray[155] = "Q@\\]mg\u0001\u0003\u0001\nQeBP\u0017X-cD=\u0001\u00015h\u0001\rP\f3i>";
        objectArray[156] = "(7PUyg-:\u0019\u0001\u0019|><[\u0003ez8QMZ}q}a\u001cW{pB";
        objectArray[157] = "J\u0017^\u000fp$DMX\f\u0000a@\n\r\u0010\u0000\u007f\u0015\u0017\u0019\u0014lw\u0012O\u0004l";
        objectArray[158] = "Y0)\b&fZu&\bb\u001a\u000fc? |u\u001ac/\u0000w|\u001cuC\b&v\u0019e}\u0019k}\u001c\u000e";
        objectArray[159] = "B4~CILZw}E%]CnY\u0014Y_G\n!\u001eBH\u001crf\u0007\\L'3,G\u001bPU4 \u001aG4";
        objectArray[160] = "\u0016qq\u0017F\u000fT)!U^iD)(\u0011lS\u0017~siRUC7&WC\u0018H2M";
        objectArray[161] = "tKFP\u0011y!\u001cH\u0007\u0012\u001c\"\u0016\u0005\"\n`${@^\u001c{u\u0006\u0018WY|-{";
        objectArray[162] = "\u0013\u0007\u000f3,v\u000eWNdVp\u0019D\u0010::BJ\u0001Nfn\u0015OYI'7zNENgV";
        objectArray[163] = "cV$e\nm!\u000et'\u0012\u000b1\u000e}c 1bY%\u001bN5bQfv\n0+\u0005'\u001b";
        objectArray[164] = "F\fqy;(WAz|PyBLSa*mS0\":1{T\n~j:r/";
        objectArray[165] = "\\\u001b\u0014#5\u0014\u000e\b^ \r\u050c0\u0010\u001e6mSM\u000f\u001e1<";
        objectArray[166] = "\u0007(\u007feLGP79-s\u001c\u0004/d;\u001f.Tj?dNy\u0000oh%\u0018G\u0011\"c s";
        objectArray[167] = "/t6i2\u000bz-76\r\u000f-576a=\u007fxii\rSpsi5\u007fT|.5Q";
        objectArray[168] = "p\u0013N\u000f\u00054mC\u000fX\u007f2zPQ\u0006\u0013\u0000)\u0015\u000f[@W&MA\u001e\u0018:gNU\u0002\u007f";
        objectArray[169] = "LL\u0001\u0016\u0005v\u001e_K\u0015=\u0570 ZK\u0010\u0007fJ\\^\u001cQ\nO\u0000[U\u0002k\u001aYZ\n=";
        objectArray[170] = "kmK\u0003{^3d\u000e\u0004##53r\u0019'G;7P\tC\u001ch<Y\u001fy@87Pdz\u0013-:\f\u0019\"\u001ah=Td";
        objectArray[171] = "-\u001ak\u001cK[xCjCt_/[jC\u0018m}\u0016:\u0018tU\u007fF2\u001b\u0015\u0000&Gm$\u001b\u0007#\u001f5EN^\"@\n\u001dD\u0000|Cx\u001aH] '";
        objectArray[172] = "f@@\u0005lQcM\tQ\fNaZQ]`|5\u001e\u000b\u00037+7G\b@mD6[\u000f\u0000\f\u00146G\\A6HfLU:fM}\u0019Q@c@4M1";
        objectArray[173] = "jZx\u0004Gx:\u0018|aZyL\u0004n\u001dJ\u00028Q,__p?]q\u0003;";
        objectArray[174] = "{/`a;{0zqrU}-oUt3o\u001brbtU('~}`8l|,+\u0019nsyiqvoo~)\u0010";
        objectArray[175] = "\f\u0013Av:RJN\\0\u0004\u0012YFF\"C\u00020\u0019Zv~\r_\u0018Fq>l\f\u0013Av:RJN\\0\u0004";
        objectArray[176] = "&\rJIg5bV\u0018\u001f\u001e6}\u0007CHIg#T\u001c$%9%\u0010FK$%\"P";
        objectArray[177] = "<\u0011>Q9Ez\u001c7FPFo\r\u0011T4Toqp\u00071DyK,W:M\u0002";
        objectArray[178] = "<)r\u0012}'lkvwj:2ja\u000bl]h(}\u001azg4xv\u0013\u0001mjc \u0010falpmw>g6\u007fgMb7=v\u001c";
        objectArray[179] = "\u001cW\r\u007fJnXI^}CS@[\u0018mH?r\u000f\\1\u0016b%R\\kV+IZ[3KS";
        objectArray[180] = "\u001e[Vnh[\u001eG\u0018?m bx2\u0014\t\u0019E\u0006X>r\u0019YH\t;";
        objectArray[181] = "}`U\u000f\u0015\u001dl-^\n~Xu.TvEB-&X\u0019D^*f9";
        objectArray[182] = "J\u0002h^El\u0013\u0004>\u0001\u0015\\\u001c\u0011,9\u001d7\u0010\u0011,aM`\u0013\u0018j\u0003\u0012`\f\u001c\"a";
        objectArray[183] = "\u001eigN\u001e=H?6Yo2\u0019/l[\u0003\u0000Nm1\u0004o>H?uWQ/\u00054p<";
        objectArray[184] = ".FCPcykJB@Rt0E_C\u0005#n\u0016\u0002/kd-\u0018\u0002P+dmHQ";
        objectArray[185] = "\u0002vQJZ\"\u0002{\u0018B\tMEu\rU\u000f\nU\u001cPB\u000e(TzY\u0017] \u0007\u001cPBZ/\u0003sPO\u0013'P\u001c";
        objectArray[186] = "\u0011Mw\u0013\u0007w\u0010B%\u001e\u0017\u0015FO'\u000b\u0010B\u0014\u0016pRE\u0015\u0011Mw\u0013\u0007w\u0010B%\u001e\u0017";
        objectArray[187] = "T\u0018n\u000f-UEUe\nF\nAIx\u001f:\fG$nF\"\u0007\u0002\u0014?K$\u0006=";
        objectArray[188] = "\u00136lHL\u0005\r6`[v\r\u00145kJ-\u0002\u0017(\u0000\u0012\u0017_\n5o\u0013\u000bXJT9\u0019LX\u0014&>\u0015\u0011\u0004p08O\u000f\u001e\u001c8?\u0017\u0012f";
        objectArray[189] = "\u000eR2k\u0005)YMt#:r\rU)5V@]\u0015rb:,\u0001\u001033U-\u001d\u0017sRU*\u0001\u0011v3\u0000s\u0000NI";
        objectArray[190] = "\u0014E\\\u0018\flUFH\u0004kdHXL\u0000\u0007V\u001a\u001a\u0013Xkn\u0018E\u0014X\n;ADKg";
        objectArray[191] = "K:P\bDs\u001bxTm[dQZS\u00118f]0RQ[6\u001em\u0005m";
        objectArray[192] = "I'|sf\u0003\u0011.9t>~\u0017y\u0003+d\u001f\u001dl9w4\u0014\u0014\u0017:$!\u0019Hjb-d\u001e\u0010\u0017";
        objectArray[193] = "i\n7l\u00154w\n;\u007f/3m\u000f#LI)g\u000e'jU&\nXf|\u00130mT`o^W3Xa3K%4T<o/n:Rei]i6\u000f9\r\u0016g0V?\u007f\u0011km\n[4\u001fm4\f)3\u00130hh?5I.r\u000472\u00113\n";
        objectArray[194] = "\t\u000e^eA>BI\ra\u000e\\U_\u001eo\u00180g\u000fX0Oc0\u000b^o\u001bfRT^p\u001f.0VZi\u0006$\\^]1\u001b\\";
        objectArray[195] = "*\u0002o-`s/\u000f&y\u0000r<\u001es{e\t%Z|,lq=\u0019\u007f*\u0000";
        objectArray[196] = "|\u0016||W\u0006)\u0014ufXi \u0017evA\u0005\u0012J .\u001fi|\u0002 *\u001e\u0003 \u0006u(Bi|\u0016||W\u0006)\u0014ufXi";
        objectArray[197] = "?L@2A\u001e?\u001d[h0\u00125\u00188j\n\u001a4\u000f\u00026Z\u0011=t\u0001e\nE=\u0006\u0006iW\u0019Y";
        objectArray[198] = "J=,\u00140BB'(GRJ\\\u0013+S.Z'g~\u0011lOU`rL0+";
        objectArray[199] = "\u000bXMz)i\u000e\u000f\\5(\rWRM+>ae\u0005\u0000rf<2\u0006V7h}V\u0003\u0001&'|2\u0006U&'i[\u000eV2472\u0006V7h}V\u0003\u0001&'|2";
        objectArray[200] = "f\u0003F\n\u0018i6ABo\u000b~q8\u0017U\u0005~v\u0002K\u0005\u000ew\r\u0007\u0012\u000e\th7[B\u0005\u0000\u0013";
        objectArray[201] = "j\u001b!].n8\bk^\u0016\u0192\u0006\u0001!Hsn|QcL";
        objectArray[202] = "%^hM]\u00069D>Cb\u001a0\\a\u001b\u000e(d\u001b0Bb\u0006%\u0011kC\u0019\u0015#\u0011;|\u000bC1YjB\u001a\u000e:\\\u0001";
        objectArray[203] = "9\u00116$yTk\u0002|'A\u0515U\u0007ka\"Xj\t1g!";
        objectArray[204] = "jeC`{V2qLp\u001aK>c^jvyh&\u00055\u001aV-v\u000f2cJ7 \u0001\r";
        objectArray[205] = "1*\u001f+c\u0005ah\u001bNt\u0018<m\u0018/y\u0004\u0019|\u0000N E;|\nt|\u00150uqw/Edu\u0003p#\u00188\u0011";
        objectArray[206] = "[f\u0003EWfS|\u0007\u00165wQa\u0005z\n5Wh\u001a@Ve\\aa";
        objectArray[207] = "\b\u000eI|YHGKO!eB\u0017H\u0011~\tpE\u0004L%eHGUI&\u0004\u001d\u001eT\u0016\u0019";
        objectArray[208] = "\r/\r|\u0013\u000bN*\fy\u000f`Z1Zc\u000f7\u000bo\u0006;cYKjLw\b\u001aNkIk";
        objectArray[209] = "Z\bu\u0006}A\b\u001b?\u0005E\u020b6\u0003\u007f\u0013%\u0006K\u001c\u007f\u0014t";
        objectArray[210] = "NBKvL\u000e\u001cQ\u0001ut\u001b\"H\u001d\u007fK\u0013BQ\f7\u0015rY^\u00022\u0015\u0012@OJlt";
        objectArray[211] = "hI\bO\u0016&*J\u0018Zt<rE\u001bqOm*\u001ccII6-\u001f\u0002\u001c\u00107r ";
        objectArray[212] = "AjT\u0004p\u0006\u0013y\u001e\u0007H\u01ab-f\u001d\u001b:\u0014\u001d\"W\u0018%";
        objectArray[213] = "\u000b}[#?;Yn\u0011 \u0007\u01beg5\r1{#\\7\u001b :)g";
        objectArray[214] = "\u007f$=LX\u0003p&rH9Xh/xp\u0002\u000f>J?\u001dX^tpcMSW\u000f";
        objectArray[215] = "M/V@\u007f\t\u000bxUG\u001e\u001f^;\u0013Yd\bu%\b~c\u0001WBQ\u0002\u007f\bHx\rRt\u00013}TYs\u001e\t!\u0004Rze";
        objectArray[216] = "7\u0010l\n\fos\u0015%^M\u0002aC(2M8oC/\b\u0011hdJT\rHccUnQ\u0018hj.";
        objectArray[217] = "DKpz\u007f\r\u0011\u0012q%@\u0002J\u001bu.\u0017\\\u0013M.B/QJN.#z\bK\u0011";
        objectArray[218] = "c_NXFr>[\u0002@C\u0018?]\u000fCDt\r\fM\u0013\u001a'Z\t\u0013\u0012Q|eJ\u0002]Z#Z";
        objectArray[219] = "U\u0005`Yu~\u000f\u0005?\u000e\u0013,X\u0010!i(}\u0001DY\u0005r~E\u00146\u0004ny\u0005u";
        objectArray[220] = "8~Ci\u000by}rBy:t&}_zm#x*\u0007\u0016\u0003`:}Zn[t5m";
        objectArray[221] = "aQ\u000fg\r\u00055\u0010Hw\u0005d7\rNU]\u0018$\rHk4]1\\IbMU=\u0011^}4";
        objectArray[222] = "~Gs\u0000sVtU+\u001dL\u0007bW\u0004\u001e%\u0006sp+\u00030\u0013\u000fE4\u001fuW1\u0012+Y=h";
        objectArray[223] = "\u0018S3o_F^\u000e.)a\u0019B\u001e\u0017?\u0005\u0005Ibr7X\u0002E\rs+_B$";
        objectArray[224] = "1Y\u001dg\n\u0016d\u0000\u001c85\u00123\u0018\u001c8Y e]A`\tw,^D:\t\u0018c\u001bBg5Nn^B;GIb\u0003\u001e_";
        objectArray[225] = "\r9c\\\"S\f*9\u0018nh_$d\u001aKS\u000e|;buTX:j\\d\u0019S?\u0001";
        objectArray[226] = "\u007fz?)\u0014*8vk-\u001bD(}b1\u0018\u0013v$2it6|$ji\u001by9\"7";
        objectArray[227] = "dh5\n)]!d4\u001a\u0018Pzk)\u0019O\u0007$;pujG|;v\u000f(_rx";
        objectArray[228] = "&`X\u0014e\u001e;0\u0019C\u001f\u0018,#G\u001ds*\u007ff\u0019@.}z>\u001e\u0000~\u0012{\"\u0019@\u001f";
        objectArray[229] = "\u001b\u001ee\u0005!a\u001bO~_Po\u001a@a\u000b1b\u0006&\"X1i\u0006\u001c~\b:`}\u001f-Xn`\u000f\u0018!\u00052\u0004";
        objectArray[230] = ".\u001d=0#K~\u0010=5/9r\f8.yU@]|t%\b\u0017\u0004z, Uo\u001c9/&9";
        objectArray[231] = "\u00149^s\u001f5A`_, 1\u0016x_,L\u0003D5\u0007z &A<ZwOi\u0004:\u0007K";
        objectArray[232] = "-8WX\u001b,<u\\]pu*\u0004\u0004\u001b\u0011\u007f?>XK\u001avD;\u0001@\u001di~gQK\u0014\u0012{>ZL\u000b('nQEp-~eVZJq.n_!\u0019.(}P\u001f\bc#x;";
        objectArray[233] = "e-`a]-\"!4eRC2*=yQ\u0014luk,=1fs5!R~#uh";
        objectArray[234] = "#Okm>Et\u0018+d:;\u04d7wan=A{\u0018`r:\u0001\u001a";
        objectArray[235] = "<\"4\u0002\u001f\u0011d6;\u0012~\u0007d5-\u0003)V9iyoN\rfctP\u001eV9h";
        objectArray[236] = "DH\u0001q'`\u0011\u0011\u0000.\u0018dF\t\u0000.tV\u0010L]v#\u0001\u0012\f\u001f\"rgJ\u001f\u000b%j\u0001\u0012EZw|s\u0015I\u0007+\u0018";
        objectArray[237] = "\u0007==B2y_)2RSo_*$C\u0004:\u000f{|/j=\u0002-~M!zQ)1";
        objectArray[238] = "m\u000b*$W\u001d4N0!\u000et?T18fMe\bo@Q\u000bj\u0003$'OI$^T";
        objectArray[239] = "i\u0006z\u0005dX;\u00150\u0006\\\u0385\u0005\u0018|\u001fd\u001bdM%\u001e;$b\u0006<D0Nd\u00130\u0012\\\u001d5M\u007f\u001a.\u001a9\u0010#~";
        objectArray[240] = "_\u000ep\u0001\u0004E\u001f\u000e0QW:\u0003\u001dpQZV1J=\t\u0003:]\u00115K\\U\\\r2\u000b=\u0001\u0007IvPR\u0000\u001bN61\u0006[_\nm^\u0007GXJ\f\bB\u0000\u001d\u0000gKG\u0001\u0018\u001c\f\bBDW\u0017wI^\u0002\u001c\f\fU\u0005\\\u001f\b`]\u0002\u0004\u0002p";
        objectArray[241] = "u\u001c\u001b=\u001bP/KFg\u001f<'B\u001c.&\u0007v\u001aBV\u0001RqN\u0018f\u000eP>Jy";
        objectArray[242] = "\u0006o@m\u001e\u001bAc\u0014i\u0011uQh\u001du\u0012\"\u000f5H.~\u0007\u00051\u0015-\u0011H@7H";
        objectArray[243] = ";[5s}]8\u0011sbx3l@$~qd>\u0018p%-3;Z2x-\tbL;q~";
        objectArray[244] = "{\u001f}\fd?\"\tt\u00057\u0005'\tz\u000e3i\u0015X8Qo>B]\u007f\u0011?o$\u0005l\u00058wB]6\u00113=?\u0005?T4eB";
        objectArray[245] = ";\u0017N\u0007:qkPIE8\u000egF*A/v}\u001cI\u0004#wm";
        objectArray[246] = ",+(\u0019X=.k!I81%.&DT\u0003vnx\u001d\bTqi&OD3*8vR\u0004T";
        objectArray[247] = "\u0005V.\u000b\u0014\u0017WEd\b,\u0167iGjN\u001c\u001b\u000eY(\u0000AkRF,\nM\u0004SZ+J,P\b\u001eo\u0011CQ\u0014\u0019/pF\r\u0018\u0018u\nC\u0000QL\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[248] = "x[\u0003Sz\u0011(\u0019\u00076x\u0002w\u001d\u0000M\u0006V\u007f\\\u0003I{\u001b~\u0011\u00046";
    }

    private static Class calcClass_936(long l, long l2) {
        Class<?> clazz = null;
        int n = ExtraCraft.calcInt_1308(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ExtraCraft.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2808(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2809(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2810(long l, long l2) {
        int n = ExtraCraft.calcInt_1308(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtraCraft.calcClass_936(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtraCraft.calcClass_936(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ExtraCraft.calcField_2808(clazz3, string2, clazz2)) != null) {
                    ExtraCraft.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtraCraft.calcField_2809(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtraCraft.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtraCraft.calcClass_936(718004643760209L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2808(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2809(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2810(long l, long l2) {
        int n = ExtraCraft.calcInt_1308(l, l2);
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
                clazz3 = ExtraCraft.calcClass_936(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtraCraft.calcClass_936(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtraCraft.calcMethod_2808(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtraCraft.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtraCraft.calcClass_936(718004643760209L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtraCraft.calcMethod_2809(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtraCraft.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtraCraft.calcClass_936(718004643760209L, 0L);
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

    private static MethodHandle calcMethodHandle_936(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'h' || c == 'I' || c == 'P' || c == '\u00a3') {
                field = ExtraCraft.calcField_2810(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ExtraCraft.calcMethod_2810(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1312(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ExtraCraft.calcMethodHandle_936(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1500(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ExtraCraft.class, "calcObject_1311", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ExtraCraft.class, "calcInt_1307", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ExtraCraft.class, "calcObject_1312", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

