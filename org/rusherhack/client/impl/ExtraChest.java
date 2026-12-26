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
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.gui.screens.inventory.CraftingScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.HorseInventoryScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.gui.IMixinAbstractContainerScreen;
import org.rusherhack.client.api.accessors.gui.IMixinScreen;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.CipherUtil17;
import org.rusherhack.client.impl.CipherUtil3;
import org.rusherhack.client.impl.HolderUtil3;
import org.rusherhack.client.impl.ItemStringData;
import org.rusherhack.client.impl.Mode28;
import org.rusherhack.client.impl.Mode5;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil5;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.client.impl.events.game.EventPayload2;
import org.rusherhack.client.impl.events.game.render.EventGuiGraphicsSlot;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ExtraChest
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final ListSetting<Item> listSetting;
    private final BooleanSetting booleanSetting_1;
    private final EnumSetting<Mode5> enumSetting;
    private final NumberSetting<Integer> numberSetting;
    private final EnumSetting<Mode5> enumSetting_1;
    private Mode28 mode28;
    private final ListSetting<Item> listSetting_1;
    private final ListSetting<Item> listSetting_2;
    private final BooleanSetting booleanSetting_2;
    private final EnumSetting<Mode28> enumSetting_2;
    private final VoidUtil5 voidUtil5;
    private final NumberSetting<Integer> numberSetting_1;
    private final EnumSetting<Mode5> enumSetting_3;
    private Button Button;
    private final CipherUtil17 cipherUtil17;
    private final BooleanSetting booleanSetting_3;
    private final CipherUtil3 cipherUtil3;
    private final ListSetting<Item> listSetting_3;
    private final BooleanSetting booleanSetting_4;
    private Button class_4185_1;
    private final NumberSetting<Integer> numberSetting_2;
    private final ListSetting<Item> listSetting_4;
    private EditBox EditBox;
    private final ListSetting<Item> listSetting_5;
    private final ColorSetting colorSetting;
    private final ColorSetting colorSetting_1;
    private final BooleanSetting booleanSetting_5;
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
     * Could not resolve type clashes
     */
    private boolean calcBool_132(ItemStack var1_2) {
        block8: {
            block11: {
                block7: {
                    var2_3 = ExtraChest.longValue ^ 30608647455303L;
                    v0 = this;
                    this = var1_2 /* !! */ ;
                    var1_2 /* !! */  = v0;
                    var13_4 = this;
                    var16_5 = ((ItemStack)var13_4).method_7909();
                    var5_6 = Block.method_9503((Item)var16_5) instanceof ShulkerBoxBlock;
                    var12_7 = var1_2 /* !! */ .EditBox.method_1882().toLowerCase().split(";");
                    var19_8 = this;
                    var7_9 = ((ItemStack)var19_8).method_7954().getString().toLowerCase();
                    var8_10 = 2 & 5;
                    var4_11 = VoidUtil8.getInt_78();
                    var9_12 = var12_7;
                    var10_13 = var12_7.length;
                    v1 = var11_15 = 2 & 5;
                    while (v1 < var10_13) {
                        block10: {
                            block9: {
                                var6_17 = var9_12[var11_15];
                                v2 = var7_9.toLowerCase().contains((CharSequence)var6_17);
                                if (var4_11 != 0 || var4_11 != 0) break block7;
                                if (v2 != 0) break block9;
                                var22_18 = this;
                                var25_19 = ((ItemStack)var22_18).method_7909();
                                v1 = (int)var25_19.method_7876().toLowerCase().contains((CharSequence)var6_17);
                                if (var4_11 != 0) continue;
                                if (v1 == 0) break block10;
                            }
                            v2 = var8_10 = 1;
                            break block7;
                        }
                        v1 = ++var11_15;
                    }
                    v2 = var8_10;
                }
                if (v2 != 0) break block11;
                v3 = var5_6;
                if (var4_11 != 0) break block8;
                if (v3 == 0) break block11;
                var28_20 = this;
                var9_12 = ItemUtils.getContainerItemsFromStack((ItemStack)var28_20).iterator();
                block1: while (true) {
                    v4 = var9_12.hasNext();
                    block2: while (v4) {
                        var31_23 = var10_14 = (ItemStack)var9_12.next();
                        var11_16 = var31_23.method_7954().getString().toLowerCase();
                        var6_17 = var12_7;
                        var0_1 = var12_7.length;
                        v3 = 5 >> 3;
                        if (var4_11 != 0) break block8;
                        v5 = var5_6 = v3;
                        while (true) {
                            block14: {
                                block12: {
                                    block13: {
                                        if (v5 >= var0_1) continue block1;
                                        var7_9 = var6_17[var5_6];
                                        v4 = var11_16.toLowerCase().contains(var7_9);
                                        if (var4_11 != 0) continue block2;
                                        if (var4_11 != 0) break block12;
                                        if (v4) break block13;
                                        var34_21 = var10_14;
                                        var37_22 = var34_21.method_7909();
                                        v5 = (int)var37_22.method_7876().toLowerCase().contains(var7_9);
                                        if (var4_11 != 0) continue;
                                        if (v5 == 0) break block14;
                                    }
                                    v6 = true;
                                }
                                var8_10 = v6;
                                if (var4_11 != 0) ** break;
                                continue block1;
                            }
                            v5 = ++var5_6;
                        }
                    }
                    break;
                }
            }
            v3 = var8_10;
        }
        return (boolean)v3;
    }

    private /* synthetic */ void lambda$onScreenInit$10(Button object) {
        long l = longValue ^ 0x3B362A7931EFL;
        ExtraChest extraChest = extraChest2;
        ExtraChest extraChest2 = object;
        object = extraChest;
        object.mode28 = Mode28.FILL;
    }

    private boolean calcBool_133(Screen object) {
        boolean bl;
        int n;
        block10: {
            block11: {
                boolean bl2;
                block9: {
                    block8: {
                        ExtraChest extraChest;
                        block7: {
                            long l = longValue ^ 0x68F5599BE346L;
                            n = VoidUtil8.getInt_78();
                            ExtraChest extraChest2 = extraChest3;
                            ExtraChest extraChest3 = object;
                            object = extraChest2;
                            extraChest = extraChest3;
                            if (n != 0) break block7;
                            if (extraChest == null) break block8;
                            extraChest = extraChest3;
                        }
                        bl2 = extraChest instanceof RecipeUpdateListener;
                        if (n != 0) break block9;
                        if (bl2) break block8;
                        bl2 = extraChest3 instanceof CreativeModeInventoryScreen;
                        if (n != 0) break block9;
                        if (bl2) break block8;
                        bl = extraChest3 instanceof HorseInventoryScreen;
                        if (n != 0) break block10;
                        if (!bl) break block11;
                    }
                    bl2 = false;
                }
                return bl2;
            }
            bl = extraChest3 instanceof CraftingScreen;
        }
        if (n == 0) {
            if (bl) {
                return 5 >> 3;
            }
            bl = extraChest3 instanceof AnvilScreen;
        }
        if (n == 0) {
            if (bl) {
                return (2 & 5) != 0;
            }
            bl = extraChest3 instanceof AbstractContainerScreen;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(stage=Stage.PRE)
    private void setEventGuiGraphicsSlot(EventGuiGraphicsSlot var1_1) {
        block10: {
            block9: {
                block6: {
                    block8: {
                        block7: {
                            var2_2 = ExtraChest.longValue ^ 50114236187433L;
                            var4_3 = VoidUtil8.getInt_79();
                            var5_4 = this;
                            this = var1_1.getclass_1735();
                            if (!this.method_7681()) {
                                return;
                            }
                            var1_1 = var1_1.getclass_332();
                            var8_5 = this;
                            var11_7 = var6_6 = ((Slot)var8_5).method_7677();
                            var14_8 = var11_7.method_7909();
                            var7_9 = Block.method_9503((Item)var14_8) instanceof ShulkerBoxBlock;
                            v0 = (Boolean)var5_4.booleanSetting_5.getValue();
                            if (var4_3 == 0) break block6;
                            if (!v0) break block7;
                            v1 /* !! */  = var5_4.EditBox;
                            if (var4_3 == 0) break block8;
                            if (v1 /* !! */  == null) break block7;
                            v0 = Globals.Minecraft.screen instanceof AbstractContainerScreen;
                            if (var4_3 == 0) break block6;
                            if (!v0) break block7;
                            v0 = var5_4.EditBox.method_1882().isBlank();
                            if (var4_3 != 0) {
                                if (!v0) {
                                    var18_10 = var6_6;
                                    var17_11 = var5_4;
                                    v0 = var17_11.calcBool_132(var18_10);
                                    if (var4_3 != 0) {
                                        if (v0) {
                                            v2 = this;
                                            8223761822082347375L ^ var2_2;
                                            8951355955221049009L ^ var2_2;
                                            var1_1.method_25294(v2.x, v2.y, this.x + 16, this.y + 16, var5_4.colorSetting.getValueRGB());
                                            return;
                                        } else {
                                            ** GOTO lbl45
                                        }
                                    } else {
                                        ** GOTO lbl44
                                    }
                                } else {
                                    ** GOTO lbl43
                                }
                            }
                            break block6;
lbl43:
                            // 2 sources

                            break block7;
lbl44:
                            // 2 sources

                            break block6;
                        }
                        v1 /* !! */  = var5_4.booleanSetting_1.getValue();
                    }
                    v0 = (Boolean)v1 /* !! */ ;
                }
                if (var4_3 == 0) break block9;
                if (!v0) break block10;
                v0 = var7_9;
            }
            if (v0) {
                v3 = this;
                8951355955221049009L ^ var2_2;
                8951355955221049009L ^ var2_2;
                var1_1.method_25294(v3.x, v3.y, this.x + 16, this.y + 16, var5_4.colorSetting_1.getValueRGB());
            }
        }
    }

    public ExtraChest() {
        int n;
        block27: {
            ItemStringData itemStringData;
            Iterator iterator;
            Iterator iterator2;
            ExtraChest extraChest;
            block26: {
                HolderUtil3 holderUtil3;
                block29: {
                    boolean bl;
                    HolderUtil3 holderUtil32;
                    block28: {
                        long l = longValue ^ 0x229E902F10D2L;
                        extraChest = iterator2;
                        long cfr_ignored_0 = 0xA5B7BB4E8FB3EB5L ^ l;
                        long cfr_ignored_1 = 0x2B73210F16E6ACF0L ^ l;
                        super("ExtraChest", "Automatically steal/fill items from containers", ModuleCategory.MISC);
                        ExtraChest extraChest2 = extraChest;
                        long cfr_ignored_2 = 0x690E4AF86112A178L ^ l;
                        long cfr_ignored_3 = 0x76F4ACFA71D07E81L ^ l;
                        extraChest.booleanSetting = new BooleanSetting("Buttons", "Add Steal/Fill buttons to container guis", (2 ^ 3) != 0);
                        ExtraChest extraChest3 = extraChest;
                        long cfr_ignored_4 = 0x3A5500012BE069CL ^ l;
                        long cfr_ignored_5 = 0x5FA38B4793A8217EL ^ l;
                        extraChest2.booleanSetting_3 = new BooleanSetting("UseConfigs", "Use the Steal/Fill config to determine which items to use", 5 >> 3);
                        ExtraChest extraChest4 = extraChest;
                        long cfr_ignored_6 = 0x577BBEAC0F1452A2L ^ l;
                        extraChest.enumSetting_2 = new EnumSetting<Mode28>("Mode", Mode28.OFF);
                        ExtraChest extraChest5 = extraChest;
                        long cfr_ignored_7 = 0x7AF70C509EE474BCL ^ l;
                        extraChest.enumSetting = new EnumSetting<Mode5>("StealMode", Mode5.ALL);
                        ExtraChest extraChest6 = extraChest;
                        long cfr_ignored_8 = 0x5F70D4CF49C250EEL ^ l;
                        extraChest.enumSetting_1 = new EnumSetting<Mode5>("FillMode", Mode5.WHITELIST);
                        ExtraChest extraChest7 = extraChest;
                        long cfr_ignored_9 = 0x54EB02564E9421C9L ^ l;
                        extraChest.enumSetting_3 = new EnumSetting<Mode5>("DropMode", Mode5.ALL);
                        ExtraChest extraChest8 = extraChest;
                        long cfr_ignored_10 = 0x1C321A95EB01B39DL ^ l;
                        extraChest.listSetting_5 = new ItemListSetting("Steal Whitelist", new Item[2 & 5]).setVisibility(() -> {
                            long l = longValue ^ 0x49CFA9CB449FL;
                            int n = VoidUtil8.getInt_79();
                            boolean bl = ((Mode28)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode28.STEAL);
                            if (n == 0) return bl;
                            if (!bl) return false;
                            bl = ((Mode5)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode5.WHITELIST);
                            if (n == 0) return bl;
                            if (!bl) return false;
                            return (4 ^ 5) != 0;
                        });
                        ExtraChest extraChest9 = extraChest;
                        long cfr_ignored_11 = 0x6AE6E832CEFA1EFFL ^ l;
                        extraChest9.listSetting_2 = new ItemListSetting("Steal Blacklist", new Item[2 & 5]).setVisibility(() -> {
                            long l = longValue ^ 0x391CBAB3FECCL;
                            int n = VoidUtil8.getInt_78();
                            boolean bl = ((Mode28)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode28.STEAL);
                            if (n != 0) return bl;
                            if (!bl) return false;
                            bl = ((Mode5)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode5.BLACKLIST);
                            if (n != 0) return bl;
                            if (!bl) return false;
                            return 3 >> 1;
                        });
                        ExtraChest extraChest10 = extraChest;
                        long cfr_ignored_12 = 0xE25680B82B6C778L ^ l;
                        extraChest10.listSetting_4 = new ItemListSetting("Fill Whitelist", new Item[5 >> 3]).setVisibility(() -> {
                            long l = longValue ^ 0x310798816805L;
                            int n = VoidUtil8.getInt_78();
                            boolean bl = ((Mode28)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode28.FILL);
                            if (n != 0) return bl;
                            if (!bl) return false;
                            bl = ((Mode5)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode5.WHITELIST);
                            if (n != 0) return bl;
                            if (!bl) return false;
                            return (4 ^ 5) != 0;
                        });
                        ExtraChest extraChest11 = extraChest;
                        long cfr_ignored_13 = 0x4337F94A1BD17342L ^ l;
                        extraChest11.listSetting = new ItemListSetting("Fill Blacklist", new Item[3 & 4]).setVisibility(() -> {
                            long l = longValue ^ 0x5E5B7016DF62L;
                            int n = VoidUtil8.getInt_78();
                            boolean bl = ((Mode28)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode28.FILL);
                            if (n != 0) return bl;
                            if (!bl) return false;
                            bl = ((Mode5)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode5.BLACKLIST);
                            if (n != 0) return bl;
                            if (!bl) return false;
                            return (3 & 5) != 0;
                        });
                        ExtraChest extraChest12 = extraChest;
                        long cfr_ignored_14 = 0x2A2B0C560F02D8EFL ^ l;
                        extraChest12.listSetting_1 = new ItemListSetting("Drop Whitelist", new Item[3 >> 2]).setVisibility(() -> {
                            long l = longValue ^ 0x77390FB13E6EL;
                            int n = VoidUtil8.getInt_79();
                            boolean bl = ((Mode28)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode28.DROP);
                            if (n == 0) return bl;
                            if (!bl) return false;
                            bl = ((Mode5)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode5.WHITELIST);
                            if (n == 0) return bl;
                            if (!bl) return false;
                            return (2 ^ 3) != 0;
                        });
                        ExtraChest extraChest13 = extraChest;
                        long cfr_ignored_15 = 0xF71AECDD3029321L ^ l;
                        extraChest13.listSetting_3 = new ItemListSetting("Drop Blacklist", new Item[3 ^ 3]).setVisibility(() -> {
                            long l = longValue ^ 0x37DAFB61434DL;
                            int n = VoidUtil8.getInt_79();
                            boolean bl = ((Mode28)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode28.DROP);
                            if (n == 0) return bl;
                            if (!bl) return false;
                            bl = ((Mode5)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode5.BLACKLIST);
                            if (n == 0) return bl;
                            if (!bl) return false;
                            return (3 & 5) != 0;
                        });
                        n = VoidUtil8.getInt_79();
                        ExtraChest extraChest14 = extraChest;
                        long cfr_ignored_16 = 0x425AAA0E51E2B467L ^ l;
                        long cfr_ignored_17 = 0x2B354734BC9B53FFL ^ l;
                        extraChest.numberSetting_1 = new NumberSetting<Integer>("StealDelay", 4 ^ 5, 2 & 5, 20).setVisibility(() -> {
                            long l = longValue ^ 0x6DD2DF49449L;
                            return ((Mode28)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode28.STEAL);
                        });
                        ExtraChest extraChest15 = extraChest;
                        long cfr_ignored_18 = 0x40270B4902E4C2E4L ^ l;
                        long cfr_ignored_19 = 0x63EBE2782F87AAD2L ^ l;
                        extraChest.numberSetting = new NumberSetting<Integer>("FillDelay", 3 >> 1, 2 & 5, 20).setVisibility(() -> {
                            long l = longValue ^ 0x3D1628695E78L;
                            return ((Mode28)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode28.FILL);
                        });
                        ExtraChest extraChest16 = extraChest;
                        long cfr_ignored_20 = 0x6DFBEE2DD877C11FL ^ l;
                        long cfr_ignored_21 = 0x63EBE2782F87AAD2L ^ l;
                        extraChest.numberSetting_2 = new NumberSetting<Integer>("DropDelay", 3 >> 1, 2 & 5, 20).setVisibility(() -> {
                            long l = longValue ^ 0x7BDBBE12292L;
                            return ((Mode28)((Object)((Object)this.enumSetting_2.getValue()))).equals((Object)Mode28.DROP);
                        });
                        ExtraChest extraChest17 = extraChest;
                        ExtraChest extraChest18 = extraChest;
                        ExtraChest extraChest19 = extraChest;
                        ExtraChest extraChest20 = extraChest;
                        long cfr_ignored_22 = 0x517F758A3A85199L ^ l;
                        long cfr_ignored_23 = 0x1D173CC150DB7BB5L ^ l;
                        extraChest20.booleanSetting_5 = new BooleanSetting("Search", "Adds a search bar to highlight specific items", (3 & 5) != 0);
                        ExtraChest extraChest21 = extraChest;
                        long cfr_ignored_24 = 0x511D9F4B286246F6L ^ l;
                        long cfr_ignored_25 = 0x72A42342D1E3FE41L ^ l;
                        extraChest19.booleanSetting_4 = new BooleanSetting("Save", "Saves the text in the search prompt", (2 ^ 3) != 0);
                        ExtraChest extraChest22 = extraChest;
                        long cfr_ignored_26 = 0x776012DD545C1DB2L ^ l;
                        long cfr_ignored_27 = 0x406028C1593150AFL ^ l;
                        extraChest21.booleanSetting_2 = new BooleanSetting("Filter", "Filter the items for the steal and fill buttons", (2 & 5) != 0);
                        ExtraChest extraChest23 = extraChest;
                        long cfr_ignored_28 = 0x506871DC0CA49716L ^ l;
                        extraChest19.colorSetting = new ColorSetting("Color", Color.CYAN);
                        ExtraChest extraChest24 = extraChest;
                        long cfr_ignored_29 = 0x2974BFE93AAFC67DL ^ l;
                        extraChest19.booleanSetting_1 = new BooleanSetting("ShulkerHighlight", (3 ^ 3) != 0);
                        ExtraChest extraChest25 = extraChest;
                        long cfr_ignored_30 = 0x5BB351339004C582L ^ l;
                        extraChest19.colorSetting_1 = new ColorSetting("Color", Color.RED);
                        ExtraChest extraChest26 = extraChest;
                        extraChest19.voidUtil5 = new VoidUtil5(extraChest);
                        ExtraChest extraChest27 = extraChest;
                        extraChest18.cipherUtil17 = new CipherUtil17(extraChest);
                        ExtraChest extraChest28 = extraChest;
                        extraChest18.cipherUtil3 = new CipherUtil3(extraChest);
                        extraChest18.class_4185_1 = null;
                        extraChest17.Button = null;
                        extraChest.EditBox = null;
                        extraChest17.mode28 = Mode28.OFF;
                        Setting[] settingArray = new Setting[4 ^ 5];
                        settingArray[3 >> 2] = extraChest.booleanSetting_3;
                        extraChest.booleanSetting.addSubSettings(settingArray);
                        Setting[] settingArray2 = new Setting[3];
                        settingArray2[5 >> 3] = extraChest.booleanSetting_4;
                        settingArray2[5 >> 2] = extraChest.booleanSetting_2;
                        settingArray2[2] = extraChest.colorSetting;
                        extraChest.booleanSetting_5.addSubSettings(settingArray2);
                        Setting[] settingArray3 = new Setting[3 & 5];
                        settingArray3[2 & 5] = extraChest.colorSetting_1;
                        extraChest.booleanSetting_1.addSubSettings(settingArray3);
                        long cfr_ignored_31 = 0x7C3995DA10173D4AL ^ l;
                        Setting[] settingArray4 = new Setting[16];
                        settingArray4[3 >> 2] = extraChest.booleanSetting;
                        settingArray4[5 >> 2] = extraChest.enumSetting_2;
                        settingArray4[2] = extraChest.enumSetting;
                        settingArray4[3] = extraChest.enumSetting_1;
                        settingArray4[4] = extraChest.enumSetting_3;
                        settingArray4[5] = extraChest.listSetting_5;
                        long cfr_ignored_32 = 0x1036B75869E0FB21L ^ l;
                        settingArray4[6] = extraChest.listSetting_2;
                        long cfr_ignored_33 = 0x592668B85F59A7CBL ^ l;
                        settingArray4[7] = extraChest.listSetting_4;
                        long cfr_ignored_34 = 0x4B5BCDACEB9E3A50L ^ l;
                        settingArray4[8] = extraChest.listSetting;
                        long cfr_ignored_35 = 0x4849E016AAFDB268L ^ l;
                        settingArray4[9] = extraChest.listSetting_1;
                        long cfr_ignored_36 = 0x5776A3D559F0A4EEL ^ l;
                        settingArray4[10] = extraChest.listSetting_3;
                        long cfr_ignored_37 = 0x3EF09270F068B3EFL ^ l;
                        settingArray4[11] = extraChest.numberSetting_1;
                        long cfr_ignored_38 = 0x37D6A1405AFF6E31L ^ l;
                        settingArray4[12] = extraChest.numberSetting;
                        long cfr_ignored_39 = 0x6D710519E7545F09L ^ l;
                        settingArray4[13] = extraChest.numberSetting_2;
                        long cfr_ignored_40 = 0x18CE2D29F0AB70F8L ^ l;
                        settingArray4[14] = extraChest.booleanSetting_5;
                        long cfr_ignored_41 = 0x4C136ACD17E4CA75L ^ l;
                        settingArray4[15] = extraChest.booleanSetting_1;
                        extraChest.registerSettings(settingArray4);
                        JsonConfigurationUtil.CONST_4221.subscribe(extraChest.voidUtil5);
                        JsonConfigurationUtil.CONST_4221.subscribe(extraChest.cipherUtil17);
                        JsonConfigurationUtil.CONST_4221.subscribe(extraChest.cipherUtil3);
                        long cfr_ignored_42 = 0xF51A0EEF980DA63L ^ l;
                        long cfr_ignored_43 = 0x47D7D9FB93444D71L ^ l;
                        HolderUtil3 holderUtil33 = new HolderUtil3("extrachest", "fill_whitelist");
                        long cfr_ignored_44 = 0x41E252A2BD36F37EL ^ l;
                        long cfr_ignored_45 = 0x7770110621032244L ^ l;
                        HolderUtil3 holderUtil34 = new HolderUtil3("extrachest", "fill_blacklist");
                        long cfr_ignored_46 = 0x41E252A2BD36F37EL ^ l;
                        long cfr_ignored_47 = 0x77586947BB879137L ^ l;
                        HolderUtil3 holderUtil35 = new HolderUtil3("extrachest", "steal_whitelist");
                        long cfr_ignored_48 = 0x41E252A2BD36F37EL ^ l;
                        long cfr_ignored_49 = 0x3D447D737909B0E8L ^ l;
                        HolderUtil3 holderUtil36 = new HolderUtil3("extrachest", "steal_blacklist");
                        long cfr_ignored_50 = 0x41E252A2BD36F37EL ^ l;
                        long cfr_ignored_51 = 0x4C30A6D32D72ECA3L ^ l;
                        HolderUtil3 holderUtil37 = new HolderUtil3("extrachest", "drop_whitelist");
                        long cfr_ignored_52 = 0x41E252A2BD36F37EL ^ l;
                        long cfr_ignored_53 = 0x2E53DB04075D3546L ^ l;
                        holderUtil32 = new HolderUtil3("extrachest", "drop_blacklist");
                        bl = holderUtil33.getFile().exists();
                        if (n != 0) {
                            if (bl) {
                                HolderUtil3 holderUtil38 = holderUtil33;
                                holderUtil38.read(holderUtil38);
                                iterator2 = holderUtil38.getList().iterator();
                                iterator = iterator2;
                                while (iterator.hasNext()) {
                                    itemStringData = (ItemStringData)iterator2.next();
                                    iterator = iterator2;
                                    ItemStringData itemStringData2 = itemStringData;
                                    extraChest.listSetting_4.add(itemStringData2.getclass_1792());
                                    if (n != 0) {
                                        continue;
                                    }
                                    break block26;
                                }
                                JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(extraChest.listSetting_4);
                            }
                            bl = holderUtil34.getFile().exists();
                        }
                        if (n != 0) {
                            if (bl) {
                                HolderUtil3 holderUtil39 = holderUtil34;
                                holderUtil39.read(holderUtil39);
                                Iterator iterator3 = iterator2 = holderUtil39.getList().iterator();
                                while (iterator3.hasNext()) {
                                    itemStringData = (ItemStringData)iterator2.next();
                                    iterator = iterator2;
                                    ItemStringData itemStringData3 = itemStringData;
                                    extraChest.listSetting.add(itemStringData3.getclass_1792());
                                    if (n != 0) {
                                        continue;
                                    }
                                    break block26;
                                }
                                JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(extraChest.listSetting);
                            }
                            bl = holderUtil35.getFile().exists();
                        }
                        if (n != 0) {
                            if (bl) {
                                HolderUtil3 holderUtil310 = holderUtil35;
                                holderUtil310.read(holderUtil310);
                                iterator2 = holderUtil310.getList().iterator();
                                Iterator iterator4 = iterator2;
                                while (iterator4.hasNext()) {
                                    itemStringData = (ItemStringData)iterator2.next();
                                    iterator = iterator2;
                                    ItemStringData itemStringData4 = itemStringData;
                                    extraChest.listSetting_5.add(itemStringData4.getclass_1792());
                                    if (n != 0) {
                                        continue;
                                    }
                                    break block26;
                                }
                                JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(extraChest.listSetting_5);
                            }
                            bl = holderUtil36.getFile().exists();
                        }
                        if (n != 0) {
                            if (bl) {
                                HolderUtil3 holderUtil311 = holderUtil36;
                                holderUtil311.read(holderUtil311);
                                iterator2 = holderUtil311.getList().iterator();
                                Iterator iterator5 = iterator2;
                                while (iterator5.hasNext()) {
                                    itemStringData = (ItemStringData)iterator2.next();
                                    iterator = iterator2;
                                    ItemStringData itemStringData5 = itemStringData;
                                    extraChest.listSetting_2.add(itemStringData5.getclass_1792());
                                    if (n != 0) {
                                        continue;
                                    }
                                    break block26;
                                }
                                JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(extraChest.listSetting_2);
                            }
                            bl = holderUtil37.getFile().exists();
                        }
                        if (n == 0) break block28;
                        if (bl) {
                            HolderUtil3 holderUtil312 = holderUtil37;
                            holderUtil312.read(holderUtil312);
                            iterator2 = holderUtil312.getList().iterator();
                            Iterator iterator6 = iterator2;
                            while (iterator6.hasNext()) {
                                itemStringData = (ItemStringData)iterator2.next();
                                iterator = iterator2;
                                ItemStringData itemStringData6 = itemStringData;
                                extraChest.listSetting_1.add(itemStringData6.getclass_1792());
                                if (n != 0) {
                                    continue;
                                }
                                break block26;
                            }
                            JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(extraChest.listSetting_1);
                        }
                        holderUtil3 = holderUtil32;
                        if (n == 0) break block29;
                        bl = holderUtil3.getFile().exists();
                    }
                    if (!bl) break block27;
                    HolderUtil3 holderUtil313 = holderUtil32;
                    holderUtil3 = holderUtil313;
                    holderUtil313.read(holderUtil313);
                }
                iterator = holderUtil3.getList().iterator();
            }
            iterator2 = iterator;
            Iterator iterator7 = iterator2;
            while (iterator7.hasNext()) {
                itemStringData = (ItemStringData)iterator2.next();
                if (n != 0) {
                    iterator7 = iterator2;
                    ItemStringData itemStringData7 = itemStringData;
                    extraChest.listSetting_3.add(itemStringData7.getclass_1792());
                    continue;
                }
                break block27;
            }
            JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(extraChest.listSetting_3);
        }
        if (n == 0) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    @Subscribe
    private void setEventMouseKey(EventMouse$Key eventMouse$Key) {
        block22: {
            Button class_41852;
            block23: {
                ExtraChest extraChest;
                int n;
                block21: {
                    block19: {
                        block20: {
                            ExtraChest extraChest2;
                            block17: {
                                block18: {
                                    block16: {
                                        block15: {
                                            int n2;
                                            block14: {
                                                long l = longValue ^ 0x4D4EF7DFCF5DL;
                                                n = VoidUtil8.getInt_79();
                                                extraChest = extraChest3;
                                                ExtraChest extraChest3 = Globals.Minecraft.screen;
                                                n2 = extraChest3 instanceof AbstractContainerScreen;
                                                if (n == 0) break block14;
                                                if (n2 == 0) break block15;
                                                AbstractContainerScreen cfr_ignored_0 = (AbstractContainerScreen)extraChest3;
                                                n2 = eventMouse$Key.getAction();
                                            }
                                            if (n2 == (2 ^ 3)) break block16;
                                        }
                                        return;
                                    }
                                    extraChest2 = extraChest;
                                    if (n == 0) break block17;
                                    if (extraChest2.EditBox == null) break block18;
                                    extraChest2 = extraChest;
                                    if (n == 0) break block17;
                                    if (!extraChest2.EditBox.method_49606()) {
                                        extraChest.EditBox.method_25365(5 >> 3);
                                    }
                                }
                                extraChest2 = extraChest;
                            }
                            class_41852 = extraChest2.Button;
                            if (n == 0) break block19;
                            if (class_41852 == null) break block20;
                            class_41852 = extraChest.Button;
                            if (n == 0) break block19;
                            if (!class_41852.method_49606()) {
                                extraChest.Button.method_25365((2 & 5) != 0);
                            }
                        }
                        class_41852 = extraChest.class_4185_1;
                    }
                    if (n == 0) break block21;
                    if (class_41852 == null) break block22;
                    class_41852 = extraChest.class_4185_1;
                }
                if (n == 0) break block23;
                if (class_41852.method_49606()) break block22;
                class_41852 = extraChest.class_4185_1;
            }
            class_41852.method_25365((3 & 4) != 0);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventScreenBuildButtons(EventScreen$BuildButtons var1_1) {
        block16: {
            block15: {
                block11: {
                    block12: {
                        block14: {
                            block13: {
                                var2_2 = ExtraChest.longValue ^ 57281143851256L;
                                var4_3 = VoidUtil8.getInt_78();
                                v0 = this;
                                this = var1_1;
                                var1_1 = v0;
                                var5_4 = this.getScreen();
                                v1 /* !! */  = var5_4;
                                if (var4_3 == 0) {
                                    if (v1 /* !! */  instanceof AbstractContainerScreen) {
                                        v1 /* !! */  = var5_4;
                                    } else {
                                        return;
                                    }
                                }
                                this = (AbstractContainerScreen)v1 /* !! */ ;
                                if (this instanceof CreativeModeInventoryScreen) {
                                    return;
                                }
                                var5_4 = (IMixinAbstractContainerScreen)this;
                                v2 = (Boolean)var1_1.booleanSetting_5.getValue();
                                if (var4_3 != 0) break block11;
                                if (!v2) break block12;
                                v3 = var1_1.EditBox;
                                if (var4_3 != 0) ** GOTO lbl24
                                if (v3 != null) {
                                    v3 = var1_1.EditBox;
lbl24:
                                    // 2 sources

                                    v4 = v3.method_1882();
                                } else {
                                    v4 = "";
                                }
                                var7_5 = v4;
                                var6_6 = var5_4.getImageWidth();
                                var8_7 = 3 >> 2;
                                v5 = var1_1;
                                4030208346751129781L ^ var2_2;
                                5425148334220464722L ^ var2_2;
                                3620262668580524555L ^ var2_2;
                                var1_1.EditBox = new EditBox(Globals.Minecraft.font, this.width / 2 - var6_6 / 2, this.height / 2 - var5_4.getImageHeight() / 2 - 14 + var8_7, var6_6, 12, (Component)Component.method_43470((String)"Search"));
                                if (var4_3 != 0) break block13;
                                if (!((Boolean)v5.booleanSetting_4.getValue()).booleanValue()) break block14;
                                v5 = var1_1;
                            }
                            v5.EditBox.method_1852(var7_5);
                        }
                        ((IMixinScreen)this).invokeAddRenderableWidget(var1_1.EditBox);
                    }
                    v2 = (Boolean)var1_1.booleanSetting.getValue();
                }
                if (var4_3 != 0) break block15;
                if (!v2) break block16;
                v2 = super.calcBool_133((Screen)this);
            }
            if (v2) {
                5023351521970811040L ^ var2_2;
                v6 = net.minecraft.client.gui.components.Button.method_46430((Component)Component.method_43470((String)"Steal"), (Button.class_4241)(Button.class_4241)LambdaMetafactory.metafactory(null, null, null, (Lnet/minecraft/Button;)V, lambda$onScreenInit$9(net.minecraft.client.gui.components.Button ), (Lnet/minecraft/Button;)V)((ExtraChest)var1_1));
                5120728961575161023L ^ var2_2;
                v7 = 2 ^ 3;
                Objects.requireNonNull(Globals.Minecraft.font);
                6343319356233243079L ^ var2_2;
                4763634155510579582L ^ var2_2;
                var1_1.class_4185_1 = v6.method_46437(35, 9 + 6).method_46433(this.width / 2 + var5_4.getImageWidth() / 2, this.height / 2 - var5_4.getImageHeight() / 2).method_46431();
                3421093576176072898L ^ var2_2;
                v8 = net.minecraft.client.gui.components.Button.method_46430((Component)Component.method_43470((String)"Fill"), (Button.class_4241)(Button.class_4241)LambdaMetafactory.metafactory(null, null, null, (Lnet/minecraft/Button;)V, lambda$onScreenInit$10(net.minecraft.client.gui.components.Button ), (Lnet/minecraft/Button;)V)((ExtraChest)var1_1));
                9007251637300785537L ^ var2_2;
                v9 = 3 & 5;
                Objects.requireNonNull(Globals.Minecraft.font);
                5208965546475383362L ^ var2_2;
                1168299129142813451L ^ var2_2;
                v10 = v8.method_46437(35, 9 + 6);
                v11 = this.width / 2 + var5_4.getImageWidth() / 2;
                v12 = this.height / 2 - var5_4.getImageHeight() / 2;
                Objects.requireNonNull(Globals.Minecraft.font);
                5208965546475383362L ^ var2_2;
                4799362193340696889L ^ var2_2;
                var1_1.Button = v10.method_46433(v11, v12 + 9 + 7).method_46431();
                ((IMixinScreen)this).invokeAddRenderableWidget(var1_1.class_4185_1);
                ((IMixinScreen)this).invokeAddRenderableWidget(var1_1.Button);
            }
        }
    }

    private /* synthetic */ void lambda$onScreenInit$9(Button object) {
        long l = longValue ^ 0x43ACA4528E2BL;
        ExtraChest extraChest = extraChest2;
        ExtraChest extraChest2 = object;
        object = extraChest;
        object.mode28 = Mode28.STEAL;
    }

    @Subscribe
    private void setEventPayload2(EventPayload2 eventPayload2) {
        block10: {
            EditBox class_3422;
            block9: {
                ExtraChest extraChest;
                ExtraChest extraChest2;
                int n;
                block7: {
                    block8: {
                        block6: {
                            boolean bl;
                            block5: {
                                long l = longValue ^ 0x7F096999DFB7L;
                                n = VoidUtil8.getInt_79();
                                extraChest2 = extraChest3;
                                ExtraChest extraChest3 = Globals.Minecraft.screen;
                                bl = extraChest3 instanceof AbstractContainerScreen;
                                if (n == 0) break block5;
                                if (!bl) break block6;
                                AbstractContainerScreen cfr_ignored_0 = (AbstractContainerScreen)extraChest3;
                                extraChest = extraChest2;
                                if (n == 0) break block7;
                                bl = (Boolean)extraChest.booleanSetting_5.getValue();
                            }
                            if (bl) break block8;
                        }
                        return;
                    }
                    extraChest = extraChest2;
                }
                class_3422 = extraChest.EditBox;
                if (n == 0) break block9;
                if (class_3422 == null) break block10;
                class_3422 = extraChest2.EditBox;
            }
            if (class_3422.method_25370()) {
                eventPayload2.setCancelled((3 & 5) != 0);
            }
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
                        ExtraChest.longValue = VectorUtil.calcUtil3_2(6404075438534447974L, -2914461547057124385L, MethodHandles.lookup().lookupClass()).calcLong_10(193982432932425L);
                        ExtraChest.listOfObject = new Object[183];
                        ExtraChest.listOfString_2 = new String[183];
                        ExtraChest.doVoid_931();
                        ExtraChest.map = new HashMap<K, V>(13);
                        var11 = ExtraChest.longValue ^ 17380239710493L;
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
                        var20_3 = new String[39];
                        var18_4 = 0;
                        var17_5 = "Cw\u0086\u0015\u00f3+\u009a\u0081\u00f0\u0085'e\u0006.5wW\r\u00f5\u00b5RA\u00f7o\u00d1\u00b4\u00de\u00b1\u0001\u00ec\u00c6\u00a1 \u00a8<o\u00dd\u008fW\u0092\u00eb\u00f2\u0005\u00b5\u0011\u0012\u001e\r\u0091OP{\u00beD\u00cf4\u0013\u00d10\u0006h+\u00fcs\u00a5 @\u00eet\u0005\u00955\u00b2\u00bf/\u00f5\u00ea\u0092\u00d6\fN\u00f0\u00bd\u008aRn\u00ef\u00fd\u00a07\u0000\u008d\u0001t\u009b\u0011u\u00fb D\u00c4\u00ae\u0098\u0018\u00d5j\u00a0\u0003\u001d\u00f0\u00fc\u0007\u00f3\u0098\u00a4^@L(C\u00c5\u0094\u00a8\u00c6\u00fe\u00e0\u00c0\\Y\u000f!\u0010\u00d9\u00bb\u0098\u00b2\u0002|\u00f25\u001f5q\u00bb\u00bdZ\b\u00a6\u0018\u00d7Y\u0016y\u0017\u0082:\u0007\u0095\u00eb\u001d&km\u009eJ\u008a\u0017\u0004-\u00ba\u00cbIh\u0018\u0018\u00d1B\u008d\u00d3\u00ec\u00bd;\u00a0\u00cc\u00e8\u00f9GM\u00bb\u00bb\u00a2vl\u00ff5\u00d9)\u00c2 x\u008d$-\u00ed\u009d\u0007\u00c6\u00ac4Z\u00de\u00be\u008f+\u00d7\b\u00f8C\u0005\u00a6#N\t\u00a3\u00a2Y\u00a2\u00bd\u0099\u009e\u00fe\u0018u\u00e0>\u00cf\u00b0\u00b4\u00932U\u00b6W(\u00ac)\u00c84\u00fc)sP5\u009b-F \u00bc\u0086\u00b6M\u00f5\u00aa\u00f8L\u00c6ty\u0011\u00e9\u00d6\u0094\u009c\u00cfq\u00b3E\u009d\\\f\u00afQ\u00f3\u00a6KcN\u00c8\u00ecH\u00a6\u0006\u0089\u00d0\u0093\u000f\u0018\u0085\u00ad\u009fz\u0081\u00c6\u00bf\u00e7\u0085(\u000f\u001a\t\u00bf\u00bb\u008b\u00e2W\u00e9\u00da\u00a7\u00e14CX\u00cd\u00b4\u00c8G#\u00e8\u00dda\u001c+\u00fb\u0013\u00fbu\u0010\u00b4\u001c}\u007f\u00b9\u001f\u0007\u00c5\u00ea\u00dd\u00d4\u00d9\u0087;\u008a\u00a4\u00b2\u00b4\u00c9K\u008ad\u000e^\u0012HZ\u00a6\u00c7\u00e9\u0006\u00feT\u0016\u0006\u0014\u001b\u00859\u00fc\u00f6x\u00cf*\u00c8+\u00faP\u0019s\u00bb\u00bcP\u0006\u00ca\u0018\u00aen\u0011\u00a9\u00de\u0082\u00f8;-9\u00d3\u00b1\u001d\u00bb>\u00fan\u0006\u00016\u00c2\u00c4\u001d\u0006\u00b9\u00f3\u00eb\u00ba6\u00cc\u00a4\u00be,{L~\u00eb\n=\u00fe\u00c0\u00bc\u0018ib\u0095\u00daQ\u00d1\u00ee\t\u00deS4Ix\u00a5\u00cdr\u00a2<I\u0085\u00bd\u008dS\u00b0(ao\u00c7\u009b\u009d8\u00c2\u00e0B\nW\u00c8\u00b3Rm\u00fa5j\u0092\u00e7n\u00ea.\u00f1 ]\u00c3uD02\u00a7\u00c3J\u008eDU\u00cb\u0089\u00d8\u0010\u000e>\u000fZ^#\u00ff)3\u001d;\u00d0l\u00f1B\u00ca\u0018\u0095\u00ab\u009e\u00f4\u00c6\u009f\u00a6\u00eb\u00f7^\u001a\u00e9\u0097H\u00e2Z\u00bd\u00e0 \u00bf\u0016\u0091\u0081\u00a3 )\u0084\u00e4\u0007\u0092:\u008eO\u008eZ\u00f7\u0002\u008b\u009c \u0090FZ)\u00ad\u00f7\u009d\u00ae\u00bf,\u00d6)m\u00cb\u00e2K\u008f\u0010\u00c68\f\u0080X\u0096 \u00ac4\u00d7t\u001a\u00e1\u00a3\u00f1)H\u00e2\u009eqX\u00d5\u00f4\u00da\u00f6\f\u0002\u0091:\u00ac7X9\u008e\u0004\u0098\u00a8o0\u00d6B\u000e\u000bx\u00e6Pp\u00cf\u00cc\u00befo\u0088\u00d7\u0003\u0087\u0096M\u008e7\u00aa\u00dc^7\u00a4\u00a4\u00d4\u00ad\b\u0013U\u00de\u00ce\u00d4\u000e\u00dd*6\u00fd\u00b3\u0091;z(\u00fc\u00c3\u00ab\u00e4\u00abh\u0088\u00be\u00f2\u00d0.~\u00b5\u00d7\u00cd\u00be\u00begH\u00d3\u00c5\u00f6\u00f1=\u00c41\u00a9\u0098\u00c0\u00c7\u0006\u00fd\u00d8\u0099a\u0080\u00f3E\u00fe\u00c4<\u00de\u00b4^(\u0096\u0017\u009d\u008f!\u00a6\u00aa\u00aa\u00e1\u00a3B\u0094.|\u00a2rX^\u00bd\u00bdp6\b\u00b7\u00e43\u00c6\u001c\u000e\u00ee(\u00ac\u00a7\u000eYJ\u00ccN!zz~>\u0083\u00cb\\v\u00a9\u00d2'\u00a4\u009e\u0000\u0016\u00e8rm\u00a5\u00b3\u0012\u0017\u00af\u0082\u001b\u001e \u00c7x\u008b\u008cs\u009a>\u00dcX\u00e8\u00f6\u00e0G \u00d7\u00edE\u00b0q\u00c7\u0089\u0004a'4NR\u00d6\u00b5H#n C\u00bb\u008d\u00d7\u00da\u0086=\u0006R\u00913N\u0091*A$\u0005XH\u00few\u00b5\u00b3\u00d1Dm\u0014U\u00b2\u00f5pf\u0010\u00b4\u00c5\u00c2(/\u0081\u0004\u00bb\u00aa\u00cag$0\u0015\u0000\u00c3 v\u0006x\u00ef \u00e4\u00ce\u008al\u00f1\u0002[\u00f7s\u0095\u00aa\u00df6;\u00f5\u00cbp\u0092'\u00a7\u0080\u0000\u00e6\u00bdm \u008a\u0010\u009c~X \u0010\u0092\u00a0\u00e8\u00ad n\u0007Z\u00b4\u00d4\u00fa\u0018\u00b5\u008c\u001e\u00a7\u00f82##2\u00de12\u00b5I\u00ca\u00f6\u00ed\u00fa\u00c0u\u0007\u00c5\u00d8k\u00189M\u00a9\u00bc\u0010H\u00a0K\u001b\u00a6\u00e1\u00818\u008fy3\u00dc\u001d\u00ca\u00ba\u0096\u0013n;\u0010\u00c38!\u008b/\u00f9\u0015\u00d8\u0005\u00ad\u00e4\"\u00a5C\u00f4\u0013 z\u00aa*\u00e8=\u0089\u000bR\u00bd\u00a9\u0097\u00dfQ\u00ed\u00bf\u0088\u00cd!\u00c2,\u0007\u00a6\u00af\u0003\t\u0096i\u00d4G\u00ae\u00e2. !H\u0087\u00b0\u0012{\u00dfmn\u00d8\u00e0\u0082\u009c\u0087\u001d\u00af\u00caj}\u00e7=|\u00c4\u0018?\u00c1\u00a6\u00e9{\u00f0\u0088\u00c4\u0018v\u00d9c\u0084\u00da\u00ce\u00ecN\u007f\u00ef/%\u00a4L*c\u001a$E\u00c9Z\u00d8\u00ff\u00e8\u0010\u008c\u0081\u00c8\u0006\u00d3\u000f\u00a2\u001a\u00f2\u00c7\u00df\u0013\u00c4/\u0011\u00c0 e\u009e!\u008b}o\u00b9\u00f0xV\u00c3d\u00c4M\u00d68M\u008f\u00ef\u009b\u00e2U\u00b8\u00de\"\u001b\u0082\t1\u00f9\u00c9\u0006\u0010\u009c\u00c1@\u00e8\u00ff\u0001\u008aC\u00a1t\u0003\u00c5\u0080\u0001r\u0010P\r6\u00a3\u00a1\u0099\u00c4d\u00f31r\u00b1\u00d1\u00e7\u00c7\ro\u0091\u00c2R \u0082\u00b8\u00128E\u000f\u0010.H\u00e3]h\u0000\u00fc\u009d\u008a\u00ba3q\u00e4\u0015\u009d\u00f6]\u00b6\u001e#\u00d8\u00f8P\u0094W|i\u00ac\u00f3\u00a4\u00b3\u00e9\u00cbp\u000e\u00cdb\u0092\u00daG\u00c3q\u0085\u0001\u00e3^#\u0014RT\u00ad\u001b/@R%t2@n\u008b,\u00aa\u00b9r\u00df\u00abx\u0083\u0098k\u0086\u00a6\u00b4\u0003lM\u0006\u00a6\u0015*\u00e0<\u00ff\u0017\u00ac>\u0003;\u0019\u009a\u00b8\u00ea\u0003\u00e4g\u0093#S+\u00f3\u00f9Y\u00c1| y\u00ef#l\u0006\u00e3\u00e3U\u00df\u00a9\u00adc U\u001c\u00d0\u0097\u00a2\u00ba[\u00b15GH\u00ff\u00e7o\u00c0*\u00fc\u00faq@\u00ea\u00dc/\u0090\u0086\u00e0?\u0092\u0090Pp\u00c3";
                        var19_6 = "Cw\u0086\u0015\u00f3+\u009a\u0081\u00f0\u0085'e\u0006.5wW\r\u00f5\u00b5RA\u00f7o\u00d1\u00b4\u00de\u00b1\u0001\u00ec\u00c6\u00a1 \u00a8<o\u00dd\u008fW\u0092\u00eb\u00f2\u0005\u00b5\u0011\u0012\u001e\r\u0091OP{\u00beD\u00cf4\u0013\u00d10\u0006h+\u00fcs\u00a5 @\u00eet\u0005\u00955\u00b2\u00bf/\u00f5\u00ea\u0092\u00d6\fN\u00f0\u00bd\u008aRn\u00ef\u00fd\u00a07\u0000\u008d\u0001t\u009b\u0011u\u00fb D\u00c4\u00ae\u0098\u0018\u00d5j\u00a0\u0003\u001d\u00f0\u00fc\u0007\u00f3\u0098\u00a4^@L(C\u00c5\u0094\u00a8\u00c6\u00fe\u00e0\u00c0\\Y\u000f!\u0010\u00d9\u00bb\u0098\u00b2\u0002|\u00f25\u001f5q\u00bb\u00bdZ\b\u00a6\u0018\u00d7Y\u0016y\u0017\u0082:\u0007\u0095\u00eb\u001d&km\u009eJ\u008a\u0017\u0004-\u00ba\u00cbIh\u0018\u0018\u00d1B\u008d\u00d3\u00ec\u00bd;\u00a0\u00cc\u00e8\u00f9GM\u00bb\u00bb\u00a2vl\u00ff5\u00d9)\u00c2 x\u008d$-\u00ed\u009d\u0007\u00c6\u00ac4Z\u00de\u00be\u008f+\u00d7\b\u00f8C\u0005\u00a6#N\t\u00a3\u00a2Y\u00a2\u00bd\u0099\u009e\u00fe\u0018u\u00e0>\u00cf\u00b0\u00b4\u00932U\u00b6W(\u00ac)\u00c84\u00fc)sP5\u009b-F \u00bc\u0086\u00b6M\u00f5\u00aa\u00f8L\u00c6ty\u0011\u00e9\u00d6\u0094\u009c\u00cfq\u00b3E\u009d\\\f\u00afQ\u00f3\u00a6KcN\u00c8\u00ecH\u00a6\u0006\u0089\u00d0\u0093\u000f\u0018\u0085\u00ad\u009fz\u0081\u00c6\u00bf\u00e7\u0085(\u000f\u001a\t\u00bf\u00bb\u008b\u00e2W\u00e9\u00da\u00a7\u00e14CX\u00cd\u00b4\u00c8G#\u00e8\u00dda\u001c+\u00fb\u0013\u00fbu\u0010\u00b4\u001c}\u007f\u00b9\u001f\u0007\u00c5\u00ea\u00dd\u00d4\u00d9\u0087;\u008a\u00a4\u00b2\u00b4\u00c9K\u008ad\u000e^\u0012HZ\u00a6\u00c7\u00e9\u0006\u00feT\u0016\u0006\u0014\u001b\u00859\u00fc\u00f6x\u00cf*\u00c8+\u00faP\u0019s\u00bb\u00bcP\u0006\u00ca\u0018\u00aen\u0011\u00a9\u00de\u0082\u00f8;-9\u00d3\u00b1\u001d\u00bb>\u00fan\u0006\u00016\u00c2\u00c4\u001d\u0006\u00b9\u00f3\u00eb\u00ba6\u00cc\u00a4\u00be,{L~\u00eb\n=\u00fe\u00c0\u00bc\u0018ib\u0095\u00daQ\u00d1\u00ee\t\u00deS4Ix\u00a5\u00cdr\u00a2<I\u0085\u00bd\u008dS\u00b0(ao\u00c7\u009b\u009d8\u00c2\u00e0B\nW\u00c8\u00b3Rm\u00fa5j\u0092\u00e7n\u00ea.\u00f1 ]\u00c3uD02\u00a7\u00c3J\u008eDU\u00cb\u0089\u00d8\u0010\u000e>\u000fZ^#\u00ff)3\u001d;\u00d0l\u00f1B\u00ca\u0018\u0095\u00ab\u009e\u00f4\u00c6\u009f\u00a6\u00eb\u00f7^\u001a\u00e9\u0097H\u00e2Z\u00bd\u00e0 \u00bf\u0016\u0091\u0081\u00a3 )\u0084\u00e4\u0007\u0092:\u008eO\u008eZ\u00f7\u0002\u008b\u009c \u0090FZ)\u00ad\u00f7\u009d\u00ae\u00bf,\u00d6)m\u00cb\u00e2K\u008f\u0010\u00c68\f\u0080X\u0096 \u00ac4\u00d7t\u001a\u00e1\u00a3\u00f1)H\u00e2\u009eqX\u00d5\u00f4\u00da\u00f6\f\u0002\u0091:\u00ac7X9\u008e\u0004\u0098\u00a8o0\u00d6B\u000e\u000bx\u00e6Pp\u00cf\u00cc\u00befo\u0088\u00d7\u0003\u0087\u0096M\u008e7\u00aa\u00dc^7\u00a4\u00a4\u00d4\u00ad\b\u0013U\u00de\u00ce\u00d4\u000e\u00dd*6\u00fd\u00b3\u0091;z(\u00fc\u00c3\u00ab\u00e4\u00abh\u0088\u00be\u00f2\u00d0.~\u00b5\u00d7\u00cd\u00be\u00begH\u00d3\u00c5\u00f6\u00f1=\u00c41\u00a9\u0098\u00c0\u00c7\u0006\u00fd\u00d8\u0099a\u0080\u00f3E\u00fe\u00c4<\u00de\u00b4^(\u0096\u0017\u009d\u008f!\u00a6\u00aa\u00aa\u00e1\u00a3B\u0094.|\u00a2rX^\u00bd\u00bdp6\b\u00b7\u00e43\u00c6\u001c\u000e\u00ee(\u00ac\u00a7\u000eYJ\u00ccN!zz~>\u0083\u00cb\\v\u00a9\u00d2'\u00a4\u009e\u0000\u0016\u00e8rm\u00a5\u00b3\u0012\u0017\u00af\u0082\u001b\u001e \u00c7x\u008b\u008cs\u009a>\u00dcX\u00e8\u00f6\u00e0G \u00d7\u00edE\u00b0q\u00c7\u0089\u0004a'4NR\u00d6\u00b5H#n C\u00bb\u008d\u00d7\u00da\u0086=\u0006R\u00913N\u0091*A$\u0005XH\u00few\u00b5\u00b3\u00d1Dm\u0014U\u00b2\u00f5pf\u0010\u00b4\u00c5\u00c2(/\u0081\u0004\u00bb\u00aa\u00cag$0\u0015\u0000\u00c3 v\u0006x\u00ef \u00e4\u00ce\u008al\u00f1\u0002[\u00f7s\u0095\u00aa\u00df6;\u00f5\u00cbp\u0092'\u00a7\u0080\u0000\u00e6\u00bdm \u008a\u0010\u009c~X \u0010\u0092\u00a0\u00e8\u00ad n\u0007Z\u00b4\u00d4\u00fa\u0018\u00b5\u008c\u001e\u00a7\u00f82##2\u00de12\u00b5I\u00ca\u00f6\u00ed\u00fa\u00c0u\u0007\u00c5\u00d8k\u00189M\u00a9\u00bc\u0010H\u00a0K\u001b\u00a6\u00e1\u00818\u008fy3\u00dc\u001d\u00ca\u00ba\u0096\u0013n;\u0010\u00c38!\u008b/\u00f9\u0015\u00d8\u0005\u00ad\u00e4\"\u00a5C\u00f4\u0013 z\u00aa*\u00e8=\u0089\u000bR\u00bd\u00a9\u0097\u00dfQ\u00ed\u00bf\u0088\u00cd!\u00c2,\u0007\u00a6\u00af\u0003\t\u0096i\u00d4G\u00ae\u00e2. !H\u0087\u00b0\u0012{\u00dfmn\u00d8\u00e0\u0082\u009c\u0087\u001d\u00af\u00caj}\u00e7=|\u00c4\u0018?\u00c1\u00a6\u00e9{\u00f0\u0088\u00c4\u0018v\u00d9c\u0084\u00da\u00ce\u00ecN\u007f\u00ef/%\u00a4L*c\u001a$E\u00c9Z\u00d8\u00ff\u00e8\u0010\u008c\u0081\u00c8\u0006\u00d3\u000f\u00a2\u001a\u00f2\u00c7\u00df\u0013\u00c4/\u0011\u00c0 e\u009e!\u008b}o\u00b9\u00f0xV\u00c3d\u00c4M\u00d68M\u008f\u00ef\u009b\u00e2U\u00b8\u00de\"\u001b\u0082\t1\u00f9\u00c9\u0006\u0010\u009c\u00c1@\u00e8\u00ff\u0001\u008aC\u00a1t\u0003\u00c5\u0080\u0001r\u0010P\r6\u00a3\u00a1\u0099\u00c4d\u00f31r\u00b1\u00d1\u00e7\u00c7\ro\u0091\u00c2R \u0082\u00b8\u00128E\u000f\u0010.H\u00e3]h\u0000\u00fc\u009d\u008a\u00ba3q\u00e4\u0015\u009d\u00f6]\u00b6\u001e#\u00d8\u00f8P\u0094W|i\u00ac\u00f3\u00a4\u00b3\u00e9\u00cbp\u000e\u00cdb\u0092\u00daG\u00c3q\u0085\u0001\u00e3^#\u0014RT\u00ad\u001b/@R%t2@n\u008b,\u00aa\u00b9r\u00df\u00abx\u0083\u0098k\u0086\u00a6\u00b4\u0003lM\u0006\u00a6\u0015*\u00e0<\u00ff\u0017\u00ac>\u0003;\u0019\u009a\u00b8\u00ea\u0003\u00e4g\u0093#S+\u00f3\u00f9Y\u00c1| y\u00ef#l\u0006\u00e3\u00e3U\u00df\u00a9\u00adc U\u001c\u00d0\u0097\u00a2\u00ba[\u00b15GH\u00ff\u00e7o\u00c0*\u00fc\u00faq@\u00ea\u00dc/\u0090\u0086\u00e0?\u0092\u0090Pp\u00c3".length();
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
                            var20_3[var18_4++] = ExtraChest.calcString_933(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0010s\u0095\u0091\u00eb^\u0004\u00fd\u0094QC$\u00cde\u009a3\u0018;D!s\u00de\u00a0{hZ\u0003\u0017!,\u0090\u001c\u00f9F\u009f\u0013*_\u00988\u009e";
                            var19_6 = "\u0010s\u0095\u0091\u00eb^\u0004\u00fd\u0094QC$\u00cde\u009a3\u0018;D!s\u00de\u00a0{hZ\u0003\u0017!,\u0090\u001c\u00f9F\u009f\u0013*_\u00988\u009e".length();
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
                            var20_3[var18_4++] = ExtraChest.calcString_933(var21_9).intern();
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
                ExtraChest.listOfString = var20_3;
                ExtraChest.listOfString_1 = new String[39];
                ExtraChest.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[21];
                var3_13 = 0;
                var4_14 = "\u0005\u00d0\u00ebQh]-\u0001\u00e1+lb\u00dc\u000f\u00aeO\u001dD\u00f8\u001e3\r\u00d4E\u0096\u00d9\u00aa\u00969&\u00b3\u00be\u00c9\u00df\u0081G\u009f\u0096*\u00c1\u00b3@\u009fDGKE\u00cd[\u009e\u00eb\u00c9M#\u000e\u001f1\u00e9\u009b\u00c2N\u00fc\u008d\u00bc\u00dft\u00e4iY\u00caJH\u008a\u00a9F\u00b8px\u00ce\u00d7\u00ea\u0014\u008fL6\u00d7\u0094.%X \u00e0\u00b6ok\u0091\u001e\u0083\u008e\u009f\u00ae\u00b4~\u00b5\u00c1\u00b4FB\u00d2\u00a4Q$\":d\u0098+\u00e5\u0081\u0005\u00f3J\u00b1\"P\u00cc\u001a\u00f1[w#i\u00cc\u0015\u00a0\u00fd\u0007\u00bf|\u00b4EY\u00c9<ipn\u00d3\u00f0r8\u00f7";
                var5_15 = "\u0005\u00d0\u00ebQh]-\u0001\u00e1+lb\u00dc\u000f\u00aeO\u001dD\u00f8\u001e3\r\u00d4E\u0096\u00d9\u00aa\u00969&\u00b3\u00be\u00c9\u00df\u0081G\u009f\u0096*\u00c1\u00b3@\u009fDGKE\u00cd[\u009e\u00eb\u00c9M#\u000e\u001f1\u00e9\u009b\u00c2N\u00fc\u008d\u00bc\u00dft\u00e4iY\u00caJH\u008a\u00a9F\u00b8px\u00ce\u00d7\u00ea\u0014\u008fL6\u00d7\u0094.%X \u00e0\u00b6ok\u0091\u001e\u0083\u008e\u009f\u00ae\u00b4~\u00b5\u00c1\u00b4FB\u00d2\u00a4Q$\":d\u0098+\u00e5\u0081\u0005\u00f3J\u00b1\"P\u00cc\u001a\u00f1[w#i\u00cc\u0015\u00a0\u00fd\u0007\u00bf|\u00b4EY\u00c9<ipn\u00d3\u00f0r8\u00f7".length();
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
                    var4_14 = "\u00d6\u00b1\u00964\u00b8\u00d4H\u0090@\u0016\u00d1\u0089\u0083N\u00f6l";
                    var5_15 = "\u00d6\u00b1\u00964\u00b8\u00d4H\u0090@\u0016\u00d1\u0089\u0083N\u00f6l".length();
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
        ExtraChest.listOfLong = var6_12;
        ExtraChest.listOfInteger = new Integer[21];
        ExtraChest.listOfString[1] = "\u00e5\u00a9\u0094\u009edc\u00cc\u00dc\u00ee\u00de[\u009f>$=\u00f6";
        ExtraChest.listOfString[4] = "\u00d7\u00b1f\"l>M%";
        ExtraChest.listOfString[23] = "\u0090\u00aa\u00d1\u00a3D^\u00d5\u00b3B\u00e2\"\u009c\u00d1\u00b7\u0098\t";
        ExtraChest.listOfString[38] = "_\u00b2%\u00f1@\u00c9\u0086\u00bc\u00c0}bQ|:qr";
        ExtraChest.listOfString_2[3] = "java/lang/Integer";
        ExtraChest.listOfString_2[7] = "java/lang/Boolean";
        ExtraChest.listOfString_2[8] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_440(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_933(byte[] byArray) {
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

    private static String calcString_934(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7231;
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
            ExtraChest.listOfString_1[n2] = ExtraChest.calcString_933(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1161(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ExtraChest.calcString_934(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1322(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1151(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1BF4;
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
            ExtraChest.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1152(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ExtraChest.calcInt_1151(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1323(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1153(long l, long l2) {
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
            case 1 -> 34;
            case 2 -> 31;
            case 3 -> 33;
            case 4 -> 36;
            case 5 -> 55;
            case 6 -> 44;
            case 7 -> 49;
            case 8 -> 28;
            case 9 -> 1;
            case 10 -> 17;
            case 11 -> 16;
            case 12 -> 24;
            case 13 -> 20;
            case 14 -> 63;
            case 15 -> 7;
            case 16 -> 8;
            case 17 -> 23;
            case 18 -> 10;
            case 19 -> 39;
            case 20 -> 62;
            case 21 -> 38;
            case 22 -> 29;
            case 23 -> 53;
            case 24 -> 46;
            case 25 -> 41;
            case 26 -> 52;
            case 27 -> 61;
            case 28 -> 40;
            case 29 -> 58;
            case 30 -> 56;
            case 31 -> 6;
            case 32 -> 11;
            case 33 -> 47;
            case 34 -> 0;
            case 35 -> 2;
            case 36 -> 59;
            case 37 -> 51;
            case 38 -> 30;
            case 39 -> 4;
            case 40 -> 37;
            case 41 -> 57;
            case 42 -> 12;
            case 43 -> 21;
            case 44 -> 15;
            case 45 -> 42;
            case 46 -> 22;
            case 47 -> 60;
            case 48 -> 5;
            case 49 -> 35;
            case 50 -> 54;
            case 51 -> 32;
            case 52 -> 19;
            case 53 -> 14;
            case 54 -> 9;
            case 55 -> 45;
            case 56 -> 43;
            case 57 -> 13;
            case 58 -> 50;
            case 59 -> 26;
            case 60 -> 3;
            case 61 -> 18;
            case 62 -> 27;
            default -> 48;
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
        ExtraChest.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_931() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0014<*>1Q\b&(b+E\u0018%cs/M\u001e 9>*I\u000b\"c\u0491";
        objectArray[1] = "I\u000ey%L*I\u000eny@%SEng@0T49:\u0019v";
        objectArray[2] = "K6y}L9W,{!V-G/00R%A*j}_<Mj{%[\"P700R%A*j}W\"T1j}{:A*j\u001eQ9W!:\u0018[5";
        objectArray[3] = Integer.TYPE;
        ExtraChest.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "ke'\u0007|\u0013w\u007f%[f\u0007g|nJb\u000fay4\u0007g\u000bt{n\u0355";
        objectArray[5] = "VG\u0011h\u001fPVG\u00064\u0013_L\f\u0006*\u0013JK}TsC";
        objectArray[6] = "i:>HI\u001ai:)\u0014E\u0015sq)\nE\u0000t\u0000yR\u0016";
        objectArray[7] = Boolean.TYPE;
        ExtraChest.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = Void.TYPE;
        ExtraChest.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "/\u007f#\u0012\u0010@/\u007f4N\u001cO544P\u001cZ2Ed\rM";
        objectArray[10] = "W\u0007\u007f5W3W\u0007hi[<MLhw[)J=?(\r";
        objectArray[11] = "\u001d\u0013C?UV\u0001\tAcOB\u0011\n\nrKJ\u0017\u000fP?FS\u001bOc}HA\u0013\rW";
        objectArray[12] = ";M}L,\u0010'W\u007f\u00106\u00047T4\u00011\u00171\u0011i\u0007*\u0011=Q}L\r\u0000 Ks\f9";
        objectArray[13] = "$V9iV\u001b/Y(&7\u0015$R,|";
        objectArray[14] = "Xb\u001bs]cDx\u0019/GwT{R>@dR>\u000f8[b^~\u001bsjxB}/8[b^~\u001b";
        objectArray[15] = " tVXkf<nT\u0004qr,m\u001f\u0015uz*hEXp~?j\u001f\u025a";
        objectArray[16] = "}f'$\u000fHa|%x\u0015\\q\u007fni\u0011Twz4$\u0014Pbxn\u00da";
        objectArray[17] = "4IiY^\u0012*As\u0016?\u00054M|L\u0003";
        objectArray[18] = "Y&O&NnR)^i3vA.W ";
        objectArray[19] = "Lu'\u0012NzLu0NBuV>0PB`QOa\t\u0015\"";
        objectArray[20] = "_\u007f$/f<_\u007f3sj3E43mj&BEd03`\u0015y<`x&n.b5:";
        objectArray[21] = "5oBW225oU\u000b>=/$U\u0015>((U\u0002Hgn\u007fiZ\u0018,(\u0004=\u000eMo";
        objectArray[22] = ",T qc\u000e,T7-o\u00016\u001f73o\u00141n`i;";
        objectArray[23] = "\f;9i\u007fK\u0010!;5e_\u0000\"p$bL\u0006g-\"yJ\n'9iOQ\f%;&cm\u0006=*.cY";
        objectArray[24] = "fv\u000b<\u0014Azl\t`\u000eUjoBq\n]lj\u0018<\u000fYyhB`\u0003Zma\u001e<\u0547";
        objectArray[25] = "g63,&\u0003g6$p*\f}}$n*\u0019z\fr0~Z";
        objectArray[26] = "\u007fJoz6$cPm&,0sS&7(8uV|z%!y\u0016i7'4cKg&7\u007fwMaz\r\u001cy@a:\u00053cLz5'%SWf %8~]z\u0007'#u]f";
        objectArray[27] = ",6nMj<'9\u007f\u0002\u0006?);}M*";
        objectArray[28] = "\n2jA\u001a_\n2}\u001d\u0016P\u0010y}\u0003\u0016E\u0017\b-]@";
        objectArray[29] = "\u0005\u0012e\u0010RB\u0019\bgLHV\t\u000b,]L^\u000f\u000ev\u0010AG\u0003Nd[AC\u001f\u0012g\u0010CX\u0007\rcPD\u0019\u000b\u0012e\u0010eY\t\bcPTe\u000f\u0006gLEY\t\u0005";
        objectArray[30] = "\u001cl\u00130#\u001a\u0000v\u0011l9\u000e\u0010uZ}=\u0006\u0016p\u000000\u001f\u001a0\u0011h4\u0001\u0007mZ}=\u0006\u0016p\u00000\"\f\u0001{\u0011p\u007f*\u0005{\u001aj\u0002\f\u0001{\u0011p";
        objectArray[31] = "#`u \u0017{?zw|\ro/y<m\tg)|f \u0004~%<sm\u0006k?a}|\u0016 +g{ ,C%j{`6m>ww`";
        objectArray[32] = "\u0015ohT=\u0001\u0015o\u007f\b1\u000e\u000f$\u007f\u00161\u001b\bU/Ld";
        objectArray[33] = "$D\"^\rYQd)Q\u001c\u0016,|:V\u0015_D";
        objectArray[34] = "oP5A!GqX/\u000eFF`C\"T`@";
        objectArray[35] = "\u0001Y\u0018\u0005>\t\u0001Y\u000fY2\u0006\u001b\u0012\u000fG2\u0013\u001cc^\u0019gX";
        objectArray[36] = ")K\u0019n/L)K\u000e2#C3\u0000\u000e,#V4q\\w{\u0017";
        objectArray[37] = "Ac1`\\\u001b_k+/>\u0007Xv";
        objectArray[38] = "\r\u0002x\u0004lx\u0011\u0018zXvl\u0001\u001b1Ird\u0007\u001ek\u0004\u007f}\u000b^j^wa\u0011^V^{`7\u0004vFm";
        objectArray[39] = "b\u0014\u0011itqb\u0014\u00065x~x_\u0006+xk\u007f.Tp !";
        objectArray[40] = "*E$\t'5!J5FJ1!V\u0001\rx,%J1\r";
        objectArray[41] = "\u0012\u0019\r\u0017\u0019\u001d\u000e\u0003\u000fK\u0003\t\u001e\u0000DZ\u0004\u001a\u0018E\u000fO\u000e\u0006\tE\u001e@\u001b\rS.\u001c\\\u0005\u001c>\n\u0004Z\u000e\u0004\u0011\n\bU\u000e";
        objectArray[42] = "rZRh9;n@P4#/~C\u001b%''xFAh\"#mD\u001b#=+s\\Fh,/pM\u001b4. yMGh\u055b";
        objectArray[43] = "\u0015nr_Hr\u0015ne\u0003D}\u000f%e\u001dDh\bT7F\u0016.";
        objectArray[44] = "{!*3\u000bhg;(o\u0011|w8c~\u0015tq=93\u0018m}}>x\ri}=*3:rx<?N\u001ci`:#z";
        objectArray[45] = "?$&3 \u000f?$1o,\u0000%o1q,\u0015\"\u001ea.\u007f";
        objectArray[46] = "\u0004\r~\u0007}(\u0019\u0018&%<%\u0001\u001e";
        objectArray[47] = "zd),v\u0004S]56tXII%5?INZ#pbOU\\/0v\u0004rM2*xDF\u0013";
        objectArray[48] = ":d;OT\u001a&~9\u0013N\u000e6}r\u0002I\u001d089\u0017C\u0001!8\u0019\u0017C\u0001!T)\u0012";
        objectArray[49] = "ie\fI\rtbj\u001d\u0006jvwa\u001dMQ";
        objectArray[50] = "8,\u0002z69$6\u0000&,-45K7(%20\u0011z-!'2K\u00af";
        objectArray[51] = "\u0003\u001a\"pE]\u001f\u0000 ,_I\u000f\u0003k=[A\t\u00061p^E\u001c\u0004k\u0202";
        objectArray[52] = "'\u0007BvN^;\u001d@*TJ+\u001e\u000b;PB-\u001bQv][![C=]_=\u0007@vQD,\u0000I=\u0012f'\u0011P4Yh)\u0001@?SY1";
        objectArray[53] = "15\u0005 2\u0007-/\u0007|(\u0013=,Lm,\u001b;)\u0016 )\u001f.+L\u01f3";
        objectArray[54] = "'zj\u001dgU;`hA}A+c#PzR-&~VaT!fj\u001d[U%jhAFE<|d]r";
        objectArray[55] = "/x}Gb!3b\u007f\u001bx5#a4\n|=%dnGq$)$y\u0006~2)m4#c;.Iu\u0007v='\u007fh\bd=/d";
        objectArray[56] = "r}M\u0001a\u0019ngO]{\r~d\u0004L|\u001ex!YJa\u0005|cCUvBT\\O]z\rqfPNq\u0000x";
        objectArray[57] = "7eA~AK+\u007fC\"[_;|\b3\\L=9U5GJ1yA~\u007fW+cu5GJ1yA";
        objectArray[58] = ")\r\u0007\nxC5\u0017\u0005VbW%\u0014NGf_#\u0011\u0014\n\u0455";
        objectArray[59] = ")H?\u0006B\",\u0007\u000f\u000e\u0000.";
        objectArray[60] = "ex2\tF>{p(F\u000e>az0\u0001\u0007%![+\u0007\u0004.nw\u0017\u001d\u0018;cp!\u001a";
        objectArray[61] = "D^*2u\u0000XD(no\u0014HGc\u007fk\u001cNB92n\u0018[@c\u0182";
        objectArray[62] = "uFpl\u001a\u001bi\\r0\u0000\u000fy_9!\u0004\u0007\u007fZcl\t\u001es\u001aq'\t\u001aoFrl\u0005\u0001~A{'F#uPb.\r";
        objectArray[63] = "\u0010Q\u0014@$F9h\bZ&\u001a#|\u0018Ym\u000b$o\u001e\u001c0\r?i\u0012\\$F\u0018x\u000fF*\u0006,&";
        objectArray[64] = "\u00064T\u0005\u0012\u007f\u001a.VY\bk\n-\u001dH\fc\f(G\u0005\tg\u0019*\u001d\u0158";
        objectArray[65] = "\u0002n\u001e7\u000e\u000f\u001et\u001ck\u0014\u001b\u000ewWz\u0010\u0013\br\r7\u0015\u0017\u001dpW\u00f6";
        objectArray[66] = "G\u0014G)Me[\u000eEuWqK\r\u000edPbMHIiKuZ\u0000AdZc\u0006/rbYuZ\u0003NdZqJ\nE";
        objectArray[67] = "\u0004~+#W?\u0018d)\u007fM+\bgbnI#\u000eb8#D:\u0002\"/bK,\u0002kbNJ$\re+xW+\u001fe#c";
        objectArray[68] = "udv\u0019{:i~tEa.y}?Te&\u007fxe\u0019`\"jz?\u02b7";
        objectArray[69] = "]@_\t\u0014}RTW\u0001jk\u0001Gb\r\u0000Y\u0000WE\u0011\fm\u0016+\u0000@PaUBE\u0014\u0004\u007f\u0001+\u0004\u0017P=\u0011\u0015@\u0014\u0003km";
        objectArray[70] = ".#\u0014l5!+a\u0002m\n)z`\u001eaf\u001b+\"B=2L{g\u001f<j>.b\fg\n!'u\u0015|77e~\u001a\u0006g1g|\u001f\u007f5-'s~";
        objectArray[71] = "\u001d\u0006p~R\\\u001aYsyjO\u0012\u000etn=\u001bI\\ 3j\u001bN\u0002w9\u000f\u001d\u0019\n+";
        objectArray[72] = "\u000f#\fH\u0015M[<\u001ap\u040dv\u000f3\u001d\u001f\u000bF]|\u001b\b";
        objectArray[73] = "|)@W44wp\u0015\u001a[\u01b7\u001c+\tQk9\u007f|A\r7[w9IX98 q\u0015\u0004[";
        objectArray[74] = ";5nC\u0019\fo*x{\u00007n,e\u0007RV0*k\u0016i\f.&h@\bR((y{";
        objectArray[75] = "\f\u0016!+&[X\t7\u0013\u015c`\f\u00060|8P^I6k";
        objectArray[76] = "Y\u001b8+>{H\u0005-q^.I\u0000\t|:<I&\u0018_^{\u0019\u001d0.;}N\u0015l\u0015";
        objectArray[77] = "w>oA.}#!yy\u04aeF f/\u0014o!p`z\b=";
        objectArray[78] = "Hv4\u000b\fWTz&B<ANc+\u0016UMwm+\u0006Q+\u0015tu\u001eB\u0016\u0015b-\u000b<";
        objectArray[79] = "F\u0017N\u001ew\u0005\u0014\u000b\u000e\u0011\u0016\u0019F\u0016^\u0019z+\u0017T\u0002E-|\u0011W_\u0019-\u0019\u0017\u0000WE\u0016F\u0016\u000bYEs@A\u0003\u0005~{\u0001[\n_\u0007)\u001d\u001b\u0005>";
        objectArray[80] = "\u0003R'T\u0011\u0006\r\u0004 J!r-+\u0001xey2>JQ\u0011U\u0006Rt_GR\u0018";
        objectArray[81] = "_xD\u000b\u0006\u001c\u000fr\u0019\u001em\u001dOe\u0016\u0013\u0016p\u0007{\u0019K\u0004@Wx\u001e\u000fmLF\"\u001a\tPLPz\u000fw";
        objectArray[82] = "\u0005\u001aQ_\u0013\u007fQ\u0005Gg\u0263DRCP\u0019]x\t\u0002VZ\u001d";
        objectArray[83] = "ZA-a\t\u0004W\u001d:f2E9H>=\u0002\u000bZ\u001fva^iRZ~4P\n\u0005\u0012\"h2";
        objectArray[84] = ".b\u001b.l\u001bz}\r\u0016\u0218 y;\u001ah\"\u001c\"z\u001c+b";
        objectArray[85] = ",g\b\u0015:\u0003xx\u001e-\u050a8,w\u0019B$\b~8\u001fU";
        objectArray[86] = "=t2^rOik$f\u0412t=d#\tlDo+%\u001e";
        objectArray[87] = "j\u0013\u0017\u0013){v\u001f\u0005Z\u0019yb\u0005\u0011\u000e^i\u000b]\u001cY|y6]\n\u0001i\u0007j\u0013\u0017\u0013){v\u001f\u0005Z\u0019";
        objectArray[88] = "Wd\u0007p\u001a\u0002\u0000,[,x\u001d[YY?\u0015\u001bwtE-x\nE$\u000e\"\u001b]\rxR@";
        objectArray[89] = "/'\u0014BiS*e\u0002CV[{d\u001eO:i,%E\u0016k>*hDM(\u0003*~\u001cXV\u0003q\"AThGrq\u0017(";
        objectArray[90] = "~V'\u001dlp*I1%\u03ffK!OeCzzqNb]";
        objectArray[91] = "\u0013r\b\tBI\u0019\u007fX\u0014|\u001d\u001fg&\u0003\u0015\u001d\u001fD\u0006\n\u0000\u0012r!Z\u0007\u001bI\u0017'\r\u000fGr";
        objectArray[92] = "t,1ng7$*dr5P6{w]7+,|jg7,<\u00162=m,u&j<9:+\u001629l=|qb?9!.\u0016";
        objectArray[93] = "\u0017Eu!$~BAp0 C\u03e6y,w|)\u0016Dysy8\u0012";
        objectArray[94] = "eO7R*&2\u0007k\u000eH$u|j\u000b.&\u000e\n~X-;3\nh\u00008E";
        objectArray[95] = "JP}\u0000/\t\u001eOk8\u01002\u001d\t|Fa\u000eFHz\u0005!";
        objectArray[96] = "V}K/_.\u0002b]\u0017\u01bb\u0015VmZxA%\u0004\"\\o";
        objectArray[97] = "\bqkzBRB;ug?W_7LoCYU-\u0005>\u0002YUp`8UQ\tK";
        objectArray[98] = "{ptE\u0017)/ob}\u00a9\u0012$i6\u001b\u0001#th1\u0005";
        objectArray[99] = "=\n\u007f9gnk\u001ai>\u0000\u01d9\u0006[)eg2c]~m;\t";
        objectArray[100] = "3\u0000oc?`%KquFy8\u0002m\u001cw|3Nx,'\u007f4\n\u0011";
        objectArray[101] = "b\rv^D_c\u001e+\u0007\"\u0004r\u001ev_N6 \\&\u0001\"]oXsF\u001f]y\u0000f8";
        objectArray[102] = "\u001a2\t`|SO6\fqxn\u0287\u000e\u001bc/\u0001Y~\u0006`4\u0003#";
        objectArray[103] = "0\u0001\u0003\u0001f9e\u0004\u0010Z\u0006.1\u0006\u0002\\j\u001c`A^\u0004>K7\u0003[\u000bd(`K\u0007W\u0006+%J\u001bVy&1\u0003\b;";
        objectArray[104] = "_izgq&\u001df}d\u0012:L|b;~\b\u001b=8m._\u001b=c;):\u001djkg\u0012e\u001caegwcKi9\\(b@g99.5H;\u0002f/>F;g`x6\u001a\u00008as8\u001ae>6{d!=ef-#\u001fyf5{_";
        objectArray[105] = "U{D4\u0017S\u0015|^l\u00070\u0233EXb\u000f^\u0007{G8\u000eLl";
        objectArray[106] = "\u000f/\u007f\tj3\u0017!sI\u0001i\u0018?nTm[Jr3\u000f\u0001`\u000e\"4Ss5\u000b1o3";
        objectArray[107] = "\u0018.-{\u0011OAn~sL0[|{kRLLkOgUL@w{q)\t\u0011+w2@LE\u007fif)\rF++v\u0017IEx}\n";
        objectArray[108] = "{\u007f\b2\u0005,m4\u0016$|3tv0 \f/\u001d1\u0006w\u0019- 1\u0010/\fS";
        objectArray[109] = "K\u0011kaea\u001f\u000e}Y\u053eZ\u001cBtb.+[\u0010r5j";
        objectArray[110] = "74PLB#3qB\u0011-/h\"T@zx6p\n,O9m&ZBB.w%";
        objectArray[111] = "1\u0007s#D\u00065\u0013dby#\u0003%\u0002\"\u0017\b0T}&\u0003\u001fq";
        objectArray[112] = "\u000f(p(.!\u000e;-qHq\u0013*t\"\u001f Bx*Nr\"\u0013 ++tu\u001b|";
        objectArray[113] = "0:K\u001e3Pk{M]sl`m\\`<\u000fo=YPl\fhy0\\}Vl\u007f\r\\k\u000ey\u0001";
        objectArray[114] = "UU\u00043nt@B\u0016sR\u0442'\tJ0l,]\u000f\u00062+!'\f\u000bx75\u001a\f\u001d \"K";
        objectArray[115] = " \\\u0017W\u0003'tC\u0001o\u050c\u001cw\u0004W\u0002B{'\u0002\u0002\u001e\u0010";
        objectArray[116] = "6\u00177JnU5\u0018g\u0015\u0010Lg\u00057\u0012|~0DlJ()6\tm\u0010n\u00146\u001f5\u0005\u0010";
        objectArray[117] = "9\u001e\r\u001a8}m\u0001\u001b\"\u0162F*\u001b\u0018\u001c(|;\u0005\rF";
        objectArray[118] = "\u001eO\u0000<\u0005\"NE])n\u0015+br\u0004n'\u0017\u0014G+\u0002w\u001dIR";
        objectArray[119] = "\u0006\u00113:o\u0010\u0019K2(\u0004K\u0013]*3hyA\u0011uj\u0004E\u0007\u0018z6g\u0012OD&T";
        objectArray[120] = "\f-=M\u001f<X2+u+\u0007[t<\u000bQ;\u00005:H\u0011";
        objectArray[121] = "ME7\u0016/6NJgIQ/\u001cW7N=\u001dH\u001bg\u0013Q!\b\u0012gK2v@N;)";
        objectArray[122] = "%\u0016NgH+q\tX_\u0482\u00101\u0018EeS/)\u0016I%8,;NQ!\u0005,-\u0016D_";
        objectArray[123] = "{A\u001c\b\u0010Y/^\n0\u042db,\u001c\fZ_\u000f)^\u001a[";
        objectArray[124] = "1}R'\u007fqf5\u000e{\u001di\"`\nk\u001dy#=[u~.ka\u0007\u0017xlj:Rjds48k";
        objectArray[125] = "dB\\Gy\r`VK\u0006D9Jek9;\u001cjR\u0010F?\b}\u0013";
        objectArray[126] = "c\u0015dOm;q\u0011a_\\~n\u0019\"N&dy\u001eY\u0014?c/\u001aiD<dksdBf:oM A5l\u0013";
        objectArray[127] = "tm\u0002\u007fTI5cEw0Rlm\u0006\u007fwB\u00053FsW\u0017`5\u0011{\u000b,tm\u0002\u007fTI5cEw0";
        objectArray[128] = "':@O_5:9[M%\u0265U!N_Tyj4YM\u0014E";
        objectArray[129] = "\u0002\u0012Ii]H\r\u0006Aa#X_\u0005qyGJ_y\u001esE\u000b[INpBO2";
        objectArray[130] = "9n6j\u0002Q>15m:B6f2zm\u0016m4g.:\u0016jj1-_\u0010=bm";
        objectArray[131] = "\u0002]\u001dtnt\u000b[\u0017-~\u001d~$vZ\u0000$\u0003UH\u007fi-\u0005_\u0011o";
        objectArray[132] = "J\r^;X]\u001e\u0012H\u0003\u016ef\u001dV\u0014xYV\u0019\u000e\\;A";
        objectArray[133] = "\u0004\u001b\t )l\u0001Y\u001f!\u0016dPX\u0003-zV\u0001\u0015]r(\u0001\u0001TY/h<\u0001B\u0001:\u0016";
        objectArray[134] = "w$kV\u007f-'.6C\u0014\u000f_\u0000\u0014*}!%8;F-+x-";
        objectArray[135] = "H\u001cLTeC\u000f\u001bW\u001b\u0006\u03bd4\u0003]\\=\u0010MAR[>s";
        objectArray[136] = "\u0007{\ttJ/@y\u0012oYWD,\u0001f!n\u0005x\u000f0Hn\u0000(\u0013h!jY{Wv\u001f.Z(\u0001\n";
        objectArray[137] = "TP\u0001HBS\\\u0016\u001fX)\u0003PD\u001cNU\u0005V)\u0000UW\u001dUV\u0016\u001eI\u000b,";
        objectArray[138] = "-g+\"Sr\u007f{k-2n-f;%^\\|$gy\u000b\u000by%1(\rf|g')2";
        objectArray[139] = "93T!k5:<\u0004~\u0015,h!Tyy\u001e?`\u000f (I9-\u000e{kt9;Vn\u0015tbg\u000bb+0a4]\u001e";
        objectArray[140] = "~GE-Us\u007fT\u0018t3(nTE,_\u001a<\u0016\u001at37oY\u001f \f/aU_K";
        objectArray[141] = "\rJ\u0007xC\t\u0002^\u000fp=\u0192=\u001d\u0011;X\b\u0000\u001d\u0007cMv\u0000F[>AHDE\bh=";
        objectArray[142] = "\u001aN\"MP]NQ4u\u039efM\u0016b\u0018\u0011\u0001\u001d\u00107\u0004C";
        objectArray[143] = "h\u0007m\u0006\u00019|\u0012u\u0002{}~\u000b[\f\u001dm~\u0013t\b\u0017\u0006/\u0007*\u0000\u0005;/\u0011r\u0015{;tM/\u0019E\u007fw\u001eye";
        objectArray[144] = "1kD\\~8etRd\u01c0\u0003f2E\u001a0?=sCYp";
        objectArray[145] = "&*uAN^s.pPJc\u0559\u0016eMK\t.(wIN\u0019";
        objectArray[146] = "\u0018Zj&TJLE|\u001e\u0543qO\u0007zt\u001b\u001cJElu";
        objectArray[147] = "{?A&\u001f1<8Zi|\u0130\u0007#V6\u001ag9\"EkC\u0001";
        objectArray[148] = "d7e\u0014#kk#m\u001c]\u03cfT`sW8ji`e\u000f-\u0014";
        objectArray[149] = "\u0018TZ<O\u001fG\u0013K \u000bcL\u0019P?\u000f\u0018!UA~\u0016\u001d\u001cUW&\u0003c";
        objectArray[150] = "wBgpq-vQ:)\u0017}k@cz@,:\u0012<\u0016-.kJ<s+yc\u0016";
        objectArray[151] = "F|2\b\u00124EsbWl-\u0017n2P\u0000\u001fF#l\u000fRHFbhR\u0012uFt0Gl";
        objectArray[152] = "yUToS])_\tz8}Jr7\u0013QQ+I\u0004\u007f\u0001[v\\";
        objectArray[153] = "\u007f\u000f<@ql}\u0001j^Im}\u0010k[$Ew\u0002VU/`v\u0014eR-aD\u000f`W$p\u001b\u000bhH/k`\u001f7\tt\f~\n|^.wjU=\u0005I";
        objectArray[154] = "\u0002^yQLh\u0003^%A2u\u0016M\fVTf\u0012P!\\H[\u0007\\\"J|`\u001cT\u001cM[q\u00181=]C \u0010\u000e%SO`{I>V]qJAxHM\u001a";
        objectArray[155] = "go9\u000f\r)5sy\u0000l5gn)\b\u0000\u00076,uTSP0/(\bW56x Tlj7s.T\tl`{ro\u0001-zr(\u0016S1:}I";
        objectArray[156] = "(\nn\u001e(9|\u0015x&\u040b\u0002w\u0013,@>3'\u0012+^";
        objectArray[157] = "\u0007`tm$\"Reg6D?\u0006gN+>1\rt\u0015<=i[yvku5\u0007\u001b";
        objectArray[158] = "Zyw3\u0007.\u00018qpG\u0012\u0018/p\u0013Xi\u0002(m)Xn\u0012B5s\u0002n[rmrVx\u0005B5vBl]~n7D/\u001dB";
        objectArray[159] = "Jlf/K\u001c\u001esp\u0017\u01cc'\u0015u$q]\u0016Et#o";
        objectArray[160] = "!?\"wX\u0010,3x7&\u0014'-;g\\\u0003\f3 @[\n.Twe@R#d'fG\u0016Je%`\u001a\u0007z5&g^n";
        objectArray[161] = "u8ERgsv7\u0015\r\u0019j$*E\nuXpf\u0018W\u0019d0o\u0015\u000fz3x3Im$hsiYS`k ?%";
        objectArray[162] = "\u000f\u0017DAH2[\bRy\u0347\t\b\u0015\u0005\u0005SeX\u001fX\u0010";
        objectArray[163] = "\tE\f\u0019^P]Z\u001a!\u01b8k[I\u0016\u001eP\u0017XFFA";
        objectArray[164] = "g\u000f\u0016./Im\u0002F3\u0011\u001dk\u001a8$x\u001dk&\u0014 ~\u0012zfC|p\u0015=\u0003E+xI\u0006";
        objectArray[165] = "=r\u000bN\u000b<3$\fP;K\u0013\u0006fK\u000bo8rXE]h&";
        objectArray[166] = "sx\u00042]9'g\u0012\n\u00cf\u0002$*\u0002j\u0010p&`@jK";
        objectArray[167] = "b~|u#(f;n(L$=hxy\u001bsc8!\u0015s$>b,vp*-c";
        objectArray[168] = "&>ee5@r!s]\u0385{w2}:u\u0018t<n;EG8fz#xG.>o]";
        objectArray[169] = "_\r\u0015\u0002C\u000bG\u0003\u0019B(QH\u001d\u0004_Dc\u001aP\\\t(L\u0015\u0018\nS\u0016SO\u0019\u00188";
        objectArray[170] = "a\\Yi6r:ECp&M7XX_))55\u001d,#5dIBk2) 5";
        objectArray[171] = "qK\u0007)\nu'[\u0011.m\u04dfJ\u001aQu\n)/\u001c\u0006}V\u0012";
        objectArray[172] = "rw\u0013ge\u001c&h\u0005_\u0137'ar\u0006au\u001dpl\u0013;";
        objectArray[173] = "\u001d\u007f2\u001cUVI`$$\u03a3m\u001do#KK]O %\\";
        objectArray[174] = "\u0017\u001f\u0002\u0012ERC\u0000\u0014*\u0246i@F\u0003T\u000bU\u001b\u0007\u0005\u0017K";
        objectArray[175] = "_'9|7>[vex1\u0005\u0238M'e4j\r|/#*zf";
        objectArray[176] = "Up\u0017t^:Bt\r?:!_s\fhV\u0013\u00032T4:<\u0002v\u0002d\u0004#Xw\u0010\u000f];It\bqJ?S?l";
        objectArray[177] = "\f7rv8g\u000e$oo[4\u00024Ub!6\u0002.\u000e659\bxm5;*\tH";
        objectArray[178] = "\u007f|\\H\\9q*[Vljl1XC\u0017\u0007$/W\u001b\u00057t,P_l;evTYQ;s.A'";
        objectArray[179] = "@%9}\r\b\u0017me!o\u0000L:|$\u000e\rP\\{|\rPZ<bs\fR+`pw\n\u0015\u0016`f/\u001fk";
        objectArray[180] = ")-\u0018a<py'EtW[\u000e\u0003#t7'<&O$=z)";
        objectArray[181] = "xnt9\u00121v8s'\"PR\u001fE\u001bfNI\u0002\u0019<\u0012b}n'2Dec";
        Object[] objectArray2 = objectArray;
        objectArray[182] = ":`\u0006\u0013mzpd\u0000V\u001dra[_\u0010}we9[Uo*";
    }

    private static Class calcClass_833(long l, long l2) {
        Class<?> clazz = null;
        int n = ExtraChest.calcInt_1153(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ExtraChest.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2499(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2500(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2501(long l, long l2) {
        int n = ExtraChest.calcInt_1153(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ExtraChest.calcClass_833(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ExtraChest.calcClass_833(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ExtraChest.calcField_2499(clazz3, string2, clazz2)) != null) {
                    ExtraChest.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ExtraChest.calcField_2500(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ExtraChest.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ExtraChest.calcClass_833(972273510029617L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2499(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2500(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2501(long l, long l2) {
        int n = ExtraChest.calcInt_1153(l, l2);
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
                clazz3 = ExtraChest.calcClass_833(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ExtraChest.calcClass_833(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ExtraChest.calcMethod_2499(clazz, string, clazz2, n2, classArray2)) != null) {
                        ExtraChest.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ExtraChest.calcClass_833(972273510029617L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ExtraChest.calcMethod_2500(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ExtraChest.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ExtraChest.calcClass_833(972273510029617L, 0L);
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

    private static MethodHandle calcMethodHandle_833(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'R' || c == 'W' || c == '\u00dc' || c == 'L') {
                field = ExtraChest.calcField_2501(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'W' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ExtraChest.calcMethod_2501(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00df' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1162(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ExtraChest.calcMethodHandle_833(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1324(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ExtraChest.class, "calcObject_1161", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ExtraChest.class, "calcInt_1152", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ExtraChest.class, "calcObject_1162", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

