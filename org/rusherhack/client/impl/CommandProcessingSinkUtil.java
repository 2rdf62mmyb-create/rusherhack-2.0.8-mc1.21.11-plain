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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.HolderUtil3;
import org.rusherhack.client.impl.InventoryCleanerMode;
import org.rusherhack.client.impl.ItemStringData;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class CommandProcessingSinkUtil
extends ToggleableModule {
    private final ListSetting<Item> listSetting;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final Timer timer;
    private final BooleanSetting booleanSetting_2;
    private final NullSetting nullSetting;
    private final BooleanSetting booleanSetting_3;
    private final NumberSetting<Integer> numberSetting;
    private final ListSetting<Item> listSetting_1;
    private final EnumSetting<InventoryCleanerMode> enumSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private boolean calcBool_5(ItemStack object) {
        long l = longValue ^ 0x7F9BAB5AF9E7L;
        int n = AutoEat.getInt_74();
        CommandProcessingSinkUtil commandProcessingSinkUtil = commandProcessingSinkUtil2;
        CommandProcessingSinkUtil commandProcessingSinkUtil2 = object;
        object = commandProcessingSinkUtil;
        boolean bl = ((InventoryCleanerMode)((Object)object.enumSetting.getValue())).equals((Object)InventoryCleanerMode.BLACKLIST);
        if (n != 0) {
            if (bl) {
                CommandProcessingSinkUtil commandProcessingSinkUtil3 = commandProcessingSinkUtil2;
                return object.listSetting.contains(((ItemStack)commandProcessingSinkUtil3).method_7909());
            }
            CommandProcessingSinkUtil commandProcessingSinkUtil4 = commandProcessingSinkUtil2;
            bl = object.listSetting_1.contains(((ItemStack)commandProcessingSinkUtil4).method_7909());
        }
        if (n != 0) {
            if (!bl) {
                return (4 ^ 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    private /* synthetic */ Boolean lambda$onUpdate$2(AbstractContainerMenu class_17032, Integer object, ItemStack class_17992) {
        boolean bl;
        block6: {
            block7: {
                long l = longValue ^ 0x3891924CF5EDL;
                int n = AutoEat.getInt_73();
                CommandProcessingSinkUtil commandProcessingSinkUtil = object2;
                Object object2 = object;
                object = commandProcessingSinkUtil;
                ItemStack class_17993 = class_17992;
                bl = class_17993.method_7960();
                if (n != 0) break block6;
                if (bl) break block7;
                ItemStack class_17994 = class_17992;
                Object object3 = object;
                bl = ((CommandProcessingSinkUtil)object3).calcBool_5(class_17994);
                if (n != 0) break block6;
                if (!bl) break block7;
                Object object4 = object;
                bl = ((CommandProcessingSinkUtil)object4).timer.ticksPassed((Integer)((CommandProcessingSinkUtil)object4).numberSetting.getValue());
                if (n != 0) break block6;
                if (bl) {
                    Minecraft class_3102 = Globals.Minecraft;
                    if (n == 0) {
                        Minecraft MonsterRoomFeature = class_3102;
                        LocalPlayer class_7462 = MonsterRoomFeature.player;
                        if (((Player)class_7462).method_45015()) {
                            long cfr_ignored_0 = 0x46D8DFE898B1D1BBL ^ l;
                            object2 = (Integer)object2 - 9;
                            long cfr_ignored_1 = 0x5075DFF232038730L ^ l;
                            object2 = (Integer)object2 + (class_17032.slots.size() - 36);
                        }
                        class_3102 = Globals.Minecraft;
                    }
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                    ClickType class_17132 = ClickType.THROW;
                    int n2 = 5 >> 2;
                    int n3 = (Integer)object2;
                    int n4 = class_17032.containerId;
                    MultiPlayerGameMode class_6362 = class_3102.gameMode;
                    class_6362.method_2906(n4, n3, n2, class_17132, (Player)ChatTypeDecoration);
                    ((CommandProcessingSinkUtil)object).timer.reset();
                }
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        long l = longValue ^ 0x7086F23ABD64L;
        CommandProcessingSinkUtil commandProcessingSinkUtil = object2;
        Object object2 = object;
        object = commandProcessingSinkUtil;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        object2 = ((Player)class_7462).containerMenu;
        int n = AutoEat.getInt_73();
        Object object3 = object;
        Object object4 = object2;
        if (n == 0) {
            if (!super.calcBool_6((AbstractContainerMenu)object4)) {
                return;
            }
            object3 = object;
            object4 = object2;
        }
        InventoryUtils.loopInventory((arg_0, arg_1) -> ((CommandProcessingSinkUtil)object3).lambda$onUpdate$2((AbstractContainerMenu)object4, arg_0, arg_1), (2 ^ 3) != 0, (3 & 4) != 0, (Boolean)((CommandProcessingSinkUtil)object).booleanSetting.getValue(), (3 & 4) != 0);
    }

    public CommandProcessingSinkUtil() {
        block10: {
            ItemStringData itemStringData;
            Iterator iterator;
            Iterator iterator2;
            int n;
            CommandProcessingSinkUtil commandProcessingSinkUtil;
            block9: {
                HolderUtil3 holderUtil3;
                block12: {
                    boolean bl;
                    HolderUtil3 holderUtil32;
                    block11: {
                        long l = longValue ^ 0x46F47FD28194L;
                        commandProcessingSinkUtil = iterator2;
                        long cfr_ignored_0 = 0x342234979F6825D9L ^ l;
                        long cfr_ignored_1 = 0x30F44AA4D4CC88BAL ^ l;
                        super("InventoryCleaner", "Cleans your inventory of items you specify", ModuleCategory.PLAYER);
                        CommandProcessingSinkUtil commandProcessingSinkUtil2 = commandProcessingSinkUtil;
                        long cfr_ignored_2 = 0x4462A1C60F33F024L ^ l;
                        commandProcessingSinkUtil.enumSetting = new EnumSetting<InventoryCleanerMode>("Mode", InventoryCleanerMode.BLACKLIST);
                        CommandProcessingSinkUtil commandProcessingSinkUtil3 = commandProcessingSinkUtil;
                        long cfr_ignored_3 = 0x4F491A1D955F4E2AL ^ l;
                        commandProcessingSinkUtil2.listSetting_1 = new ItemListSetting("Whitelist", new Item[2 & 5]).setVisibility(() -> {
                            long l = longValue ^ 0x22F5E62F1B04L;
                            return ((InventoryCleanerMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)InventoryCleanerMode.WHITELIST);
                        });
                        CommandProcessingSinkUtil commandProcessingSinkUtil4 = commandProcessingSinkUtil;
                        long cfr_ignored_4 = 0x465DB6FD4CA358BFL ^ l;
                        commandProcessingSinkUtil4.listSetting = new ItemListSetting("Blacklist", new Item[2 & 5]).setVisibility(() -> {
                            long l = longValue ^ 0x7A52AAF86DB3L;
                            return ((InventoryCleanerMode)((Object)((Object)this.enumSetting.getValue()))).equals((Object)InventoryCleanerMode.BLACKLIST);
                        });
                        int n2 = AutoEat.getInt_73();
                        CommandProcessingSinkUtil commandProcessingSinkUtil5 = commandProcessingSinkUtil;
                        long cfr_ignored_5 = 0x40919461C61C4DFFL ^ l;
                        long cfr_ignored_6 = 0xD7472BD22E119DCL ^ l;
                        commandProcessingSinkUtil5.numberSetting = new NumberSetting<Integer>("Delay", 2 ^ 3, 3 & 4, 20);
                        CommandProcessingSinkUtil commandProcessingSinkUtil6 = commandProcessingSinkUtil;
                        long cfr_ignored_7 = 0x38726A9CDDA011ECL ^ l;
                        long cfr_ignored_8 = 0x1F6FFD3B97E81446L ^ l;
                        commandProcessingSinkUtil.booleanSetting = new BooleanSetting("Hotbar", "Clean items from hotbar slots", (3 & 5) != 0);
                        CommandProcessingSinkUtil commandProcessingSinkUtil7 = commandProcessingSinkUtil;
                        long cfr_ignored_9 = 0x2757ECDA44CC7DAL ^ l;
                        long cfr_ignored_10 = 0x5BB3539808828C83L ^ l;
                        commandProcessingSinkUtil6.nullSetting = new NullSetting("Screens", "Choose what screens the inventory cleaner will run in");
                        CommandProcessingSinkUtil commandProcessingSinkUtil8 = commandProcessingSinkUtil;
                        long cfr_ignored_11 = 0x960438E7CD647E4L ^ l;
                        long cfr_ignored_12 = 0x4E538C5F9F3F4160L ^ l;
                        commandProcessingSinkUtil.booleanSetting_1 = new BooleanSetting("Inventory", "Run while the inventory is open", (4 ^ 5) != 0);
                        CommandProcessingSinkUtil commandProcessingSinkUtil9 = commandProcessingSinkUtil;
                        long cfr_ignored_13 = 0x78A16C5C2CD718F5L ^ l;
                        long cfr_ignored_14 = 0x5E1EDC48BAB572F9L ^ l;
                        commandProcessingSinkUtil.booleanSetting_2 = new BooleanSetting("CraftingTable", "Run while in a crafting table", (3 & 5) != 0);
                        CommandProcessingSinkUtil commandProcessingSinkUtil10 = commandProcessingSinkUtil;
                        long cfr_ignored_15 = 0x37B5F7409A6BBF56L ^ l;
                        long cfr_ignored_16 = 0x33A0B162C04FBA0FL ^ l;
                        commandProcessingSinkUtil.booleanSetting_3 = new BooleanSetting("Containers", "Run while inside containers", (3 & 4) != 0);
                        CommandProcessingSinkUtil commandProcessingSinkUtil11 = commandProcessingSinkUtil;
                        commandProcessingSinkUtil.timer = new Timer();
                        Setting[] settingArray = new Setting[3];
                        settingArray[5 >> 3] = commandProcessingSinkUtil.booleanSetting_1;
                        settingArray[4 ^ 5] = commandProcessingSinkUtil.booleanSetting_2;
                        settingArray[2] = commandProcessingSinkUtil.booleanSetting_3;
                        commandProcessingSinkUtil.nullSetting.addSubSettings(settingArray);
                        long cfr_ignored_17 = 0x3C8461898C8E83C9L ^ l;
                        Setting[] settingArray2 = new Setting[6];
                        settingArray2[3 >> 2] = commandProcessingSinkUtil.enumSetting;
                        settingArray2[4 ^ 5] = commandProcessingSinkUtil.listSetting_1;
                        settingArray2[2] = commandProcessingSinkUtil.listSetting;
                        settingArray2[3] = commandProcessingSinkUtil.numberSetting;
                        settingArray2[4] = commandProcessingSinkUtil.booleanSetting;
                        settingArray2[5] = commandProcessingSinkUtil.nullSetting;
                        commandProcessingSinkUtil.registerSettings(settingArray2);
                        long cfr_ignored_18 = 0x153A223B55A637A2L ^ l;
                        long cfr_ignored_19 = 0x5D404CF9A8C2900AL ^ l;
                        HolderUtil3 holderUtil33 = new HolderUtil3("inventorycleaner", "whitelist");
                        long cfr_ignored_20 = 0x5B670C82C4840CEDL ^ l;
                        long cfr_ignored_21 = 0x25D1C803E9BE1E41L ^ l;
                        holderUtil32 = new HolderUtil3("inventorycleaner", "blacklist");
                        n = n2;
                        bl = holderUtil33.getFile().exists();
                        if (n != 0) break block11;
                        if (bl) {
                            HolderUtil3 holderUtil34 = holderUtil33;
                            holderUtil34.read(holderUtil34);
                            iterator2 = holderUtil34.getList().iterator();
                            iterator = iterator2;
                            while (iterator.hasNext()) {
                                itemStringData = (ItemStringData)iterator2.next();
                                iterator = iterator2;
                                ItemStringData itemStringData2 = itemStringData;
                                commandProcessingSinkUtil.listSetting_1.add(itemStringData2.getclass_1792());
                                if (n == 0) {
                                    continue;
                                }
                                break block9;
                            }
                            JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(commandProcessingSinkUtil.listSetting_1);
                        }
                        holderUtil3 = holderUtil32;
                        if (n != 0) break block12;
                        bl = holderUtil3.getFile().exists();
                    }
                    if (!bl) break block10;
                    HolderUtil3 holderUtil35 = holderUtil32;
                    holderUtil3 = holderUtil35;
                    holderUtil35.read(holderUtil35);
                }
                iterator = holderUtil3.getList().iterator();
            }
            iterator2 = iterator;
            Iterator iterator3 = iterator2;
            while (iterator3.hasNext()) {
                itemStringData = (ItemStringData)iterator2.next();
                if (n == 0) {
                    iterator3 = iterator2;
                    ItemStringData itemStringData3 = itemStringData;
                    commandProcessingSinkUtil.listSetting.add(itemStringData3.getclass_1792());
                    continue;
                }
                break block10;
            }
            JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil().calcBool_83(commandProcessingSinkUtil.listSetting);
        }
    }

    private boolean calcBool_6(AbstractContainerMenu object) {
        long l = longValue ^ 0x4EDB256DF433L;
        int n = AutoEat.getInt_74();
        CommandProcessingSinkUtil commandProcessingSinkUtil = commandProcessingSinkUtil2;
        CommandProcessingSinkUtil commandProcessingSinkUtil2 = object;
        object = commandProcessingSinkUtil;
        boolean bl = Globals.Minecraft.screen instanceof AbstractContainerScreen;
        if (n != 0) {
            if (!bl) {
                return 5 >> 2;
            }
            bl = commandProcessingSinkUtil2 instanceof InventoryMenu;
        }
        if (n != 0) {
            if (bl) {
                return (Boolean)object.booleanSetting_1.getValue();
            }
            bl = commandProcessingSinkUtil2 instanceof CraftingMenu;
        }
        if (n != 0) {
            if (bl) {
                return (Boolean)object.booleanSetting_2.getValue();
            }
            bl = (Boolean)object.booleanSetting_3.getValue();
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        CommandProcessingSinkUtil.longValue = VectorUtil.calcUtil3_2(6794118590135107939L, 8611183274740038929L, MethodHandles.lookup().lookupClass()).calcLong_10(17171558372774L);
                        CommandProcessingSinkUtil.listOfObject = new Object[109];
                        CommandProcessingSinkUtil.listOfString_2 = new String[109];
                        CommandProcessingSinkUtil.doVoid_202();
                        CommandProcessingSinkUtil.map = new HashMap<K, V>(13);
                        var11 = CommandProcessingSinkUtil.longValue ^ 113577619579105L;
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
                        var20_3 = new String[20];
                        var18_4 = 0;
                        var17_5 = "t\u00d9\u00b8qJ}b\u00e0bk\u00far\u00c3\u00ac\u00ee\u00fbp\u0087@H\u00a9j\u00b2\u00be\u0085\\&\u0091\u0084O\u00cd\u00d5(\u00a9\u000e\u00b7\u00c4\u000e\u000fF)\u00bd\u00b2x\u00eb\u00ec\u0013m\u00ef\u00f3\u0015\u0096y\u00d0\u0013DU\u00ad\u00fdG\u00ab\u00f3\u00e3\u00b2\u00cb\u00bf\u001d\u00e0\u00d0\u00cc\u0093\u008c\u00ba \u00f7\u008f\u00bd\u0083\u0088\u00fa\u00b4\u0094\u009a\u00fe\u00db&h\u00e6\u00c6\u00fax\u0001\u00cf\u0089\u0017\u0014r\u00f8\t\u00d7\u008e\u00aa\u00c9\u00a29R\u0010\u00a7\u00a9'\u00a5*S}F\u00ba#\u008cdW\u00a0\u009a\u0016\u0010\rG*;7\u00d2\u0086\u00f5\u0013G\u00bc>l\u00ee\u0094!(\u00f8.:\u001d\u0016\u001f\u00f5\u0001l\u00de\b\u00b2\u00be\u00e0\u00ccU\u0016\u001f\u00c6\u00a1\u00b5\u00a1U\u00ee\u00a8\u00b0\u008aY\u009f\u0014\u009cK\u00e2\u0096\u00d8/\u00e9S\u0094\u00b8\u0018ET.B3x\u00b6\u007f\u00b6{\u00f9\u0086g|u\u0096g\u000e\u007f\u00f7g\u00dd\u0002\u0095  \u00b4\u00d0\u0013\"\u00fa\u0006\u00e2_2~w\u00ea\u00f3\u007f\u00e2\u000es\u00ec\u00b6\u00c5;c\u00ff\u00f5\u00c63z\u0091\"\u00c1\u00bf@+\u00f8\u008b\u00c2\u00de\u00cc>\u0001\u008b.=\u00ed\u00e08\u0014\u00df\u000b\u0093\u00beY\u00e0r\u00ec\u00be\u0099\u00a83\u0004\u00aaV\u0018\u000f\u00b8\u00e5\u0010\u00faw\u00c3\u0015+\u0011\u00d4x5\u00d6i\t%3\u00b0\u0082\u00b8\u00da\u00dd\u00af\u00bf\u0002Y\u00aa$\u00f9DB\r\u0010\u00b5\u00af\u001f\u00ff\u00ed\u001dFe\u00f6+1\u00c3)\u00e0\u000f\u0015\u0010\u008c\\\u0018\u00c6\u00db\u00fc\u00c1\u0081\u00ec\u00a9\u00a9\u00cb\u00c7\u00ed,p(8*\u00fd\u00e5\u001cS\u0088wW\"\u0091\u00bf\u001b^\u0014\u00af7\u00fd\u00b4^\u00ab\u00a0\u001b\u00d9*\rL\r\u007f\b\u00b0\u00b0E\u00b8\u0014\u00d5\u00dc\u00c1&\u00fb8Q\u00ef\u00bd\u0081\u0010\u00ec?_I\u000fk\u0003\nK\u0094\u00c1v\u008c\u00a5/\be['\u00f7\u0092\t\u00dc@\t\u00b5\u0091\u00ce\u001d;2\u00a6[Oz\u009f.m\u00f4\u008f)&8\u00cd\u00bd3\u00dd\u00b2gN\u00f0 \u001c\u00df)1\u00cc}\u0084\u00daBq\u00ccP\u00ec\u009e]\u00a0\u00d7\u00e1\u00fa\u00a3\u00e2d\r\u000f]\u00bd\u00d2,Z\u00f4\u00d3\u00f78E\u0014\u00b2J\u00e5\u0086\u00b6,GPM\u00017\u0006\u008b\u00dbx1xn\u00c3\"2K\u00bb\t\rX8\u00be\r\u00d3\u009c\u00c2Y/\u008f_f\u00d7@\r5\u00d8\u00b1\u00a3%\u0083X\u0089\u00ba`\ttCH \u0005^3\u00af|\u0094iL\u00ce\u0018\u00fa4\u00a6\u00d2PC1\u00bb\u00a3\u0007\u0011\u00ea=e3)\u00a9G\u00fd\u00a1\u00a7\u0082\u0018j\u0004\bF\u00ca\u0006^\u00a9i/-\u00d5v\u00e7R-\u0084\u001d\u0093L\u00fds\"|8@\u009f\u0098\u007f\u00acK9v\n\u008c%I\r\u00d6\u000f\u00fc\u0011\u007f\u0014\u00ff\u00e6\u00e3\u0085\u0013>W\u00f9\\\rk\u00da\u008f\u0091\u00b53c\u00fa\u0013t\u00aa=\u0089\u00f2\u0096\u0088\u009f\u00d23\u00d9^\u00a9\u0080\u00d5\u008b\u00dfe";
                        var19_6 = "t\u00d9\u00b8qJ}b\u00e0bk\u00far\u00c3\u00ac\u00ee\u00fbp\u0087@H\u00a9j\u00b2\u00be\u0085\\&\u0091\u0084O\u00cd\u00d5(\u00a9\u000e\u00b7\u00c4\u000e\u000fF)\u00bd\u00b2x\u00eb\u00ec\u0013m\u00ef\u00f3\u0015\u0096y\u00d0\u0013DU\u00ad\u00fdG\u00ab\u00f3\u00e3\u00b2\u00cb\u00bf\u001d\u00e0\u00d0\u00cc\u0093\u008c\u00ba \u00f7\u008f\u00bd\u0083\u0088\u00fa\u00b4\u0094\u009a\u00fe\u00db&h\u00e6\u00c6\u00fax\u0001\u00cf\u0089\u0017\u0014r\u00f8\t\u00d7\u008e\u00aa\u00c9\u00a29R\u0010\u00a7\u00a9'\u00a5*S}F\u00ba#\u008cdW\u00a0\u009a\u0016\u0010\rG*;7\u00d2\u0086\u00f5\u0013G\u00bc>l\u00ee\u0094!(\u00f8.:\u001d\u0016\u001f\u00f5\u0001l\u00de\b\u00b2\u00be\u00e0\u00ccU\u0016\u001f\u00c6\u00a1\u00b5\u00a1U\u00ee\u00a8\u00b0\u008aY\u009f\u0014\u009cK\u00e2\u0096\u00d8/\u00e9S\u0094\u00b8\u0018ET.B3x\u00b6\u007f\u00b6{\u00f9\u0086g|u\u0096g\u000e\u007f\u00f7g\u00dd\u0002\u0095  \u00b4\u00d0\u0013\"\u00fa\u0006\u00e2_2~w\u00ea\u00f3\u007f\u00e2\u000es\u00ec\u00b6\u00c5;c\u00ff\u00f5\u00c63z\u0091\"\u00c1\u00bf@+\u00f8\u008b\u00c2\u00de\u00cc>\u0001\u008b.=\u00ed\u00e08\u0014\u00df\u000b\u0093\u00beY\u00e0r\u00ec\u00be\u0099\u00a83\u0004\u00aaV\u0018\u000f\u00b8\u00e5\u0010\u00faw\u00c3\u0015+\u0011\u00d4x5\u00d6i\t%3\u00b0\u0082\u00b8\u00da\u00dd\u00af\u00bf\u0002Y\u00aa$\u00f9DB\r\u0010\u00b5\u00af\u001f\u00ff\u00ed\u001dFe\u00f6+1\u00c3)\u00e0\u000f\u0015\u0010\u008c\\\u0018\u00c6\u00db\u00fc\u00c1\u0081\u00ec\u00a9\u00a9\u00cb\u00c7\u00ed,p(8*\u00fd\u00e5\u001cS\u0088wW\"\u0091\u00bf\u001b^\u0014\u00af7\u00fd\u00b4^\u00ab\u00a0\u001b\u00d9*\rL\r\u007f\b\u00b0\u00b0E\u00b8\u0014\u00d5\u00dc\u00c1&\u00fb8Q\u00ef\u00bd\u0081\u0010\u00ec?_I\u000fk\u0003\nK\u0094\u00c1v\u008c\u00a5/\be['\u00f7\u0092\t\u00dc@\t\u00b5\u0091\u00ce\u001d;2\u00a6[Oz\u009f.m\u00f4\u008f)&8\u00cd\u00bd3\u00dd\u00b2gN\u00f0 \u001c\u00df)1\u00cc}\u0084\u00daBq\u00ccP\u00ec\u009e]\u00a0\u00d7\u00e1\u00fa\u00a3\u00e2d\r\u000f]\u00bd\u00d2,Z\u00f4\u00d3\u00f78E\u0014\u00b2J\u00e5\u0086\u00b6,GPM\u00017\u0006\u008b\u00dbx1xn\u00c3\"2K\u00bb\t\rX8\u00be\r\u00d3\u009c\u00c2Y/\u008f_f\u00d7@\r5\u00d8\u00b1\u00a3%\u0083X\u0089\u00ba`\ttCH \u0005^3\u00af|\u0094iL\u00ce\u0018\u00fa4\u00a6\u00d2PC1\u00bb\u00a3\u0007\u0011\u00ea=e3)\u00a9G\u00fd\u00a1\u00a7\u0082\u0018j\u0004\bF\u00ca\u0006^\u00a9i/-\u00d5v\u00e7R-\u0084\u001d\u0093L\u00fds\"|8@\u009f\u0098\u007f\u00acK9v\n\u008c%I\r\u00d6\u000f\u00fc\u0011\u007f\u0014\u00ff\u00e6\u00e3\u0085\u0013>W\u00f9\\\rk\u00da\u008f\u0091\u00b53c\u00fa\u0013t\u00aa=\u0089\u00f2\u0096\u0088\u009f\u00d23\u00d9^\u00a9\u0080\u00d5\u008b\u00dfe".length();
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
                            var20_3[var18_4++] = CommandProcessingSinkUtil.calcString_136(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00ab\u00cf\u00ea\u001c\u0099\u001d/[aB\u00f5\u0080\u00db_}\u00b0\u00a7*\"bXuUA\u00ef\u00f9\u00fbT\u0093oZH\u000e*\t\bV\u00b1QCY[\u00d7\u0089eoN\u0002\u00ff\")>\u00a9n\u009f\u0083\u00d2\u0013\u00dbCT\u0099\u0097]\u00da\u00c4-\u00ec\u00ab\u009dd\u00fb6R\u00f4\u00ffO3]\u0013X\u00cc\u00af\u00c2\u0017\u0017\u00b7\u009a\u00fc0\u00a1\u00a8\u00cc)\u0088$-\nZ\r\u0002dOa\u00be\u0012;\u00d7@\u0003\u000f\u00885\u00ea\u00b7\u00db\u00cf\u008ef\u00a1\u0019\u00f6\u00072\u00d3\u00ea\u001e\u0098{\u00fac\u0015\u0094\u00bbP\u00c4\u00fe\u009c\u0096\u00ce\u0012\u0084\u00deD\u0082\u0099\u0090\u00b1j\u00a2Z3\f7\u0004l\u00deo\u0013^\u00a3s\u00ab\u009f\u00f9\u00f8\u00e3\u0083m";
                            var19_6 = "\u00ab\u00cf\u00ea\u001c\u0099\u001d/[aB\u00f5\u0080\u00db_}\u00b0\u00a7*\"bXuUA\u00ef\u00f9\u00fbT\u0093oZH\u000e*\t\bV\u00b1QCY[\u00d7\u0089eoN\u0002\u00ff\")>\u00a9n\u009f\u0083\u00d2\u0013\u00dbCT\u0099\u0097]\u00da\u00c4-\u00ec\u00ab\u009dd\u00fb6R\u00f4\u00ffO3]\u0013X\u00cc\u00af\u00c2\u0017\u0017\u00b7\u009a\u00fc0\u00a1\u00a8\u00cc)\u0088$-\nZ\r\u0002dOa\u00be\u0012;\u00d7@\u0003\u000f\u00885\u00ea\u00b7\u00db\u00cf\u008ef\u00a1\u0019\u00f6\u00072\u00d3\u00ea\u001e\u0098{\u00fac\u0015\u0094\u00bbP\u00c4\u00fe\u009c\u0096\u00ce\u0012\u0084\u00deD\u0082\u0099\u0090\u00b1j\u00a2Z3\f7\u0004l\u00deo\u0013^\u00a3s\u00ab\u009f\u00f9\u00f8\u00e3\u0083m".length();
                            var16_7 = 80;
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
                            var20_3[var18_4++] = CommandProcessingSinkUtil.calcString_136(var21_9).intern();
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
                CommandProcessingSinkUtil.listOfString = var20_3;
                CommandProcessingSinkUtil.listOfString_1 = new String[20];
                CommandProcessingSinkUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u00e5\u00816X\u0088\u0085\u00d1\u008cb\u009f&l\u00d2M;\u00c1";
                var5_15 = "\u00e5\u00816X\u0088\u0085\u00d1\u008cb\u009f&l\u00d2M;\u00c1".length();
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
                    var4_14 = "\u000fX\u0013\u0090R\u0092\u00ef\u001f:\u00cd\u00e1\u00a2G\u0015\u009bi";
                    var5_15 = "\u000fX\u0013\u0090R\u0092\u00ef\u001f:\u00cd\u00e1\u00a2G\u0015\u009bi".length();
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
        CommandProcessingSinkUtil.listOfLong = var6_12;
        CommandProcessingSinkUtil.listOfInteger = new Integer[4];
        CommandProcessingSinkUtil.listOfString[3] = "\u00b7\u00851%[\u0098u]";
        CommandProcessingSinkUtil.listOfString[10] = "o\t_@\u00f6\u00e1\u0092A";
        CommandProcessingSinkUtil.listOfString[15] = "5\u00ca\u00e7\u00f4p\u00eb\u00e9K\u00fc\u00ddN\u00d8]\u00d5\u00a8\u00f5";
        CommandProcessingSinkUtil.listOfString_2[6] = "java/lang/Boolean";
        CommandProcessingSinkUtil.listOfString_2[11] = "java/lang/Integer";
        CommandProcessingSinkUtil.listOfString_2[18] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_117(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_136(byte[] byArray) {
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

    private static String calcString_137(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1ABB;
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
            CommandProcessingSinkUtil.listOfString_1[n2] = CommandProcessingSinkUtil.calcString_136(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_248(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandProcessingSinkUtil.calcString_137(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_258(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_222(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x58A1;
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
            CommandProcessingSinkUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_223(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CommandProcessingSinkUtil.calcInt_222(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_259(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_224(long l, long l2) {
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
            case 0 -> 18;
            case 1 -> 16;
            case 2 -> 37;
            case 3 -> 7;
            case 4 -> 15;
            case 5 -> 63;
            case 6 -> 3;
            case 7 -> 0;
            case 8 -> 43;
            case 9 -> 42;
            case 10 -> 61;
            case 11 -> 29;
            case 12 -> 1;
            case 13 -> 8;
            case 14 -> 26;
            case 15 -> 49;
            case 16 -> 44;
            case 17 -> 36;
            case 18 -> 25;
            case 19 -> 14;
            case 20 -> 62;
            case 21 -> 60;
            case 22 -> 4;
            case 23 -> 6;
            case 24 -> 45;
            case 25 -> 22;
            case 26 -> 51;
            case 27 -> 53;
            case 28 -> 40;
            case 29 -> 19;
            case 30 -> 59;
            case 31 -> 56;
            case 32 -> 17;
            case 33 -> 12;
            case 34 -> 28;
            case 35 -> 11;
            case 36 -> 34;
            case 37 -> 33;
            case 38 -> 57;
            case 39 -> 31;
            case 40 -> 47;
            case 41 -> 24;
            case 42 -> 39;
            case 43 -> 27;
            case 44 -> 58;
            case 45 -> 13;
            case 46 -> 52;
            case 47 -> 32;
            case 48 -> 41;
            case 49 -> 9;
            case 50 -> 23;
            case 51 -> 20;
            case 52 -> 50;
            case 53 -> 10;
            case 54 -> 21;
            case 55 -> 55;
            case 56 -> 30;
            case 57 -> 46;
            case 58 -> 54;
            case 59 -> 35;
            case 60 -> 2;
            case 61 -> 48;
            case 62 -> 5;
            default -> 38;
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
        CommandProcessingSinkUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_202() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "aPmFVi}Jo\u001aL}mI$\u000bKnk\fy\rPhgLmFwyzVc\u0006C";
        objectArray[1] = "\u0011#\u0004\u0012`c\u001a,\u0015]\u0001m\u0011'\u0011\u0007";
        objectArray[2] = "6FuG@E*\\w\u001bZQ:_<\n^Y<ZfG[])X<#";
        objectArray[3] = ",TGR\t\u0012,TP\u000e\u0005\u001d6\u001fP\u0010\u0005\b1n\u0002IU";
        objectArray[4] = "p8~h\u001enl\"|4\u0004z|!7%\u0003izdj#\u0018ov$~h.tp&|'\u0002Hz>m/\u0002|";
        objectArray[5] = "Xr~gHFS}o($E]\u007fmg\b";
        objectArray[6] = Boolean.TYPE;
        CommandProcessingSinkUtil.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "}JJZ8\u001c}J]\u00064\u0013g\u0001]\u00184\u0006`p\rEe";
        objectArray[8] = "\u00076_|(4\u00076H $;\u001d}H>$.\u001a\f\u001far";
        objectArray[9] = "\u0005*qz\u001dV\u00190s&\u0007B\t387\u0003J\u000f6bz\u000eS\u0003vQ8\u0000A\u000b4e";
        objectArray[10] = "FuyF\u0015HZo{\u001a\u000f\\Jl0\u000b\u000bTLijF\u000ePYk0\u0270";
        objectArray[11] = Integer.TYPE;
        CommandProcessingSinkUtil.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = "jy#F\u001cqvc!\u001a\u0006ef`j\u000b\u0001v`%7\r\u001aple#F\"mv\u007f\u0017\r\u001aple#";
        objectArray[13] = "\r.\u0014W&n\u00114\u0016\u000b<z\u00017]\u001a8r\u00072\u0007W=v\u00120]\u0432";
        objectArray[14] = "0.\"\"6},4 ~,i<7ko+z:r6i0|62\"\"\u0001f*1\u0016i0|62\"";
        objectArray[15] = "\u0016u\u0003*=M\u0016u\u0014v1B\f>\u0014h1W\u000bOF3i\u001d";
        objectArray[16] = "1\u0004E\u000b,L1\u0004RW C+ORI V,>\u0000\u0012x\u0017";
        objectArray[17] = "\u0001\u0012,^\u001a\u001b(+0D\u0018G2? GSV5,&\u0002\u000eP.**B\u001a\u001b\t;7X\u0014[=e";
        objectArray[18] = Void.TYPE;
        CommandProcessingSinkUtil.listOfString_2[18] = "java/lang/Void";
        objectArray[19] = "i*%\b1\u0007b%4GV\u0005w.4\fm";
        objectArray[20] = "\u0011\b\u0006KB\\\r\u0012\u0004\u0017XH\u001d\u0011O\u0006_[\u001bT\u0012\u0000D]\u0017\u0014\u0006K~\\\u0012\u00162\u0000D]\u0017\u0014\u0006";
        objectArray[21] = "\b2MzB\u0000\u0014(O&X\u0014\u0004+\u00047\\\u001c\u0002.^zY\u0018\u0017,\u0004\u00af";
        objectArray[22] = "{B\u0000(F\u0011gX\u0002t\\\u0005w[IeX\rq^\u0013(]\td\\I\u025a";
        objectArray[23] = "@mU\u0012K\u0014^eO],\u0015O~B\u0007\n\u0013";
        objectArray[24] = "a(0\u001b}+}22Gg?m1yV`,kt$P{*g40\u001bA+c82G\\;z.>[h";
        objectArray[25] = "}\u0006\u001d6;Ia\u001c\u001fj!]q\u001fT{%Uw\u001a\u000e6\u0416";
        objectArray[26] = "]\u0003\u001c\u0016i|A\u0019\u001eJshQ\u001aU[w`W\u001f\u000f\u0016zy[_\u0018Wuo[\u0016Urhf\\2\u0014V}`U\u0004\tYo`]\u001f";
        objectArray[27] = "\buBu\u00114\u0014o@)\u000b \u0004l\u000b8\f3\u0002)V>\u0011(\u0006kL!\u0006o.T@)\n \u000bn_:\u0001-\u0002";
        objectArray[28] = "$!Dm\u0000%8;F1\u001a1(8\r \u001e9.=Wm\u001b=;?\r\u01dd";
        objectArray[29] = "3\b\b\u0013EO-\u0000\u0012\\'S*\u001d";
        objectArray[30] = "\u0004uIqZX\u0018oK-@L\bl\u0000<DD\u000eiZqI]\u0002)H:IY\u001euKqEB\u000frB:\u0006`\u0004c[3M";
        objectArray[31] = "'^=sS\u0010\u000eg!iQL\u0014s1j\u001a]\u0013`7/G[\bf;oS\u0010/w&u]P\u001b)";
        objectArray[32] = " S\u001b[Lt<I\u0019\u0007V`,JR\u0016Qs*\u000f\u001f\u001aSl.O\u0018[Ns B\u0019\u0006Mh!FR6Ql\"@\u0012\u0011ns B\u0019\u0006Mh!F/\u001cPj";
        objectArray[33] = "c_JW+ChP[\u0018V[{WRQ";
        objectArray[34] = "h2fm;Bt(d1!Vd+/ %^b.um(Gnnt7 [tnn!#Rd4rm\u001aTu/m/+Vu";
        objectArray[35] = "\u001f(\u0003\u0006/K\u00032\u0001Z5_\u00131JK1W\u00154\u0010\u0006<N\u0019t\u0002M<J\u0005(\u0001\u00060Q\u0014/\bMss\u001f>\u0011D8}\u0011.\u0001O2L\t";
        objectArray[36] = "x\u0010\u0002W\u000b>d\n\u0000\u000b\u0011*t\tK\u001a\u00169rL\f\u0017\r.e\u0004\u0004\u001a\u001c89+7\u001c\u001f.e\u0007\u000b\u001a\u001c*u\u000e\u0000";
        objectArray[37] = "-\u0000\u0002\u0003c31\u001a\u0000_y'!\u0019KN}/'\u001c\u0011\u0003p6+\\\u0006B\u007f +\u0015Kn~($\u001b\u0002Xc'6\u001b\nC";
        objectArray[38] = "\u001dD;=1c\u0018\u000b\u000b5so";
        objectArray[39] = "&9m4u.:#oho:* $yk2,%~4n69'$\u029a";
        objectArray[40] = "O0Y\u000fD\u0002Q8C@\f\u0002K2[\u0007\u0005\u0019\u000b\u0013@\u0001\u0006\u0012D?|\u001b\u001a\u0007I8J\u001c";
        objectArray[41] = "S\n:}P=S\n-!\\2IA-?\\'N0yg\u000b";
        objectArray[42] = "01i~{r01~\"w}*z~<wh-\u000b,g&(";
        objectArray[43] = "wj;%\nskp9y\u0010g{srh\u0014o}v(%\u0019vq6)\u007f\u0011jk6\u0015e\u000ecvl3y\u0001Slq0x";
        objectArray[44] = "'isbv^9ai->^#kqj7EcJlE-E.|ll6";
        objectArray[45] = "\u00189o\u0001mw\u0004#m]wc\u0014 &Lpp\u0012e}[vn\u0004e\\Frg\u0005";
        objectArray[46] = "fw3P@\u000efw$\fL\u0001|<$\u0012L\u0014{MvI\u001cT";
        objectArray[47] = "QbHhT,Qb_4X#K)_*X6LX\u000eu\u000et";
        objectArray[48] = ".1\u0016G\u007f\u0003.1\u0001\u001bs\f4z\u0001\u0005s\u00193\u000bTZ$";
        objectArray[49] = "^02/\u0000\u001e^0%s\f\u0011D{%m\f\u0004C\nw7X@";
        objectArray[50] = "SA`\u0004.\u0005B\nh\u0006Q\u0011I^t\b\u0006@\u0015\n*d-\u0010\u0019S ]0G\u0019\r";
        objectArray[51] = "Ihc%qYD2<\u0015r^O\b\"\u007f@__/>stI#7!nfY\\+9(+2H- svUGl;{\u001b";
        objectArray[52] = "NO\u001a^O\r\u001aPFI$\u001dKNXTc\r\"\u001a\u001a\u0004Y\u001bB\u0014W\u0005JcNO\u001a^O\r\u001aPFI$";
        objectArray[53] = "\"/&<\u0015\u0013i+qvu\u04d3\u001b#&{M[ <,z\u001c";
        objectArray[54] = ".\u001b\u001fUyP>R\u0014J\u001eZ0F\u0019KI\u000bn\u001a@'a\u00043Y\u001aCqM8F";
        objectArray[55] = "$+E7\u001a\u00199|Ei*N9)\u0010;}\u001fgzOW\u001a\u001fe9\f7\u0014Rd*";
        objectArray[56] = "}`\t0Z2\u007f'\u0013,#\u026c\u0010q\u0014*Js.e\u00108XL";
        objectArray[57] = "#$fR]\u0019.~9bX\u001f5A3\u0006J\u001fIa$\rX\u000b+|`_7";
        objectArray[58] = "\u001dY!O\u000b\u000b\u0012\u000e}\u0001{\u012b\"\u0007s\u0000\u0006\u0017B\t>\u0001\u0015o";
        objectArray[59] = "=I88W\\vMor7\u01f1\u0004G$>^]eL88[";
        objectArray[60] = "8PObR+k\u0012Qf\"%eOQnur;\u001c\f\u0002R2iZY\u007f\u001a(>\\";
        objectArray[61] = ":$D\u0001n\u000b #GC\u0013\u0001+i\u0011>#Ewf\u0004^-\bvu|";
        objectArray[62] = "^xFn,;Mt\\&M:R-N\u0017/+Z/\u001es,!G5\"|3?Y)Esr$QD";
        objectArray[63] = "^\u0014F\u001f;{\u0013NB@IJ+?6<\rA4*}N+;\u000f\u0004\u0006\u0003q?P";
        objectArray[64] = "\u0007qk16Y\u0002py}\f^[nr.eRb`r>a4\u0000c,&`\bXkrr\f";
        objectArray[65] = "sa[\u0018\\c8e\fR<\u0362JiX_^k!a^\u0013C";
        objectArray[66] = "n+n'\u000bZ7r4'4Wq%s4HQwHfc\bJj8j0PP\r";
        objectArray[67] = "\u0016p83#z[*<lQl^oj7*\u0001Yll<(cD(>Smk\u001dwoo5cC#\u0003";
        objectArray[68] = "/<Im\u00076/!N<z/x(Yh\u001b\"dN[\u007f\u0015+f,F;GD#$\u001fd\u0016x{,A0z";
        objectArray[69] = "'r$\u0006_-=)d\u0005%}Bu/\u0002\u001co!ty\u000e\u0018Q$\"}X\u001b2%tq\\%";
        objectArray[70] = "\u0019&A? b\u00032B(Rv\u00023A\u000e4l\b2E((ce)E#>}\u0003+X\"0\u0012Y>\u0003*>.\u00016]~R.\u000fn\\#nv\u00070\bOnx_1Us6p\u0001e9s8(\u00008\u0005+0vTTR1-t\b3]p6|e";
        objectArray[71] = "ZJc\u0018KhD\\~\u0015 \u000bymU;zSZJc\u0018KhD\\~\u0015";
        objectArray[72] = "\u001cg<\n\u000f\u0011Wck@o.%6 \u001c\u0003\u0014W6=\u001bR";
        objectArray[73] = "\u001123|[E\n0rvf[\u000eg/h>N\u0014w!\u007ff\u0017P11k\u0006\u0019\u001d0\"\u0013ZMUi /\u0002E\u000b=L";
        objectArray[74] = "\t&&y=[\f'45\u0007H[:&f@X2b11bZ\u000e:9o66\t&&y=[\f'45\u0007";
        objectArray[75] = "4$\fas,(`L$\u0017x=<Mfl\u0015q7\f\u007f{))?R+\u0017";
        objectArray[76] = "?\u000b]<lut\u000f\nv\f\u04a9\u0006Q\u000b>u}t\u0006\t!u";
        objectArray[77] = "~\u001638s\\5\u0012dr\u0013\u0524GLe:jT5\u001bg%j";
        objectArray[78] = "!%y\u0019p0p'o@\u0012\u0393A*p\u0018u9*{r\u000e,";
        objectArray[79] = "YR\u000fu#]\u0012VX?C\u04bb`\bYw:U\u0012_[h:";
        objectArray[80] = "3LR\u0015:\u00043QUDG\rnB`\u0018<\u0017i_Z\u0018;\u0007\u0003DO\u0003,\tzU[C*v3LR\u0015:\u00043QUDG";
        objectArray[81] = "ntZn\"\u007f#.^1P[\u001fW=C\u0014E\u0004Ja?2??d\u001arh;`";
        objectArray[82] = "ia$C\t9:#:Gy74~:O.`j)b#\u0002+%s!Y\u0013`-q";
        objectArray[83] = ".-BY\n;e)\u0015\u0013j*\u0017vVC\f8i7JAWC-6LE\u0011=l*N\u001ej";
        objectArray[84] = "wvn\u007f0\u0001<r95P\u03e4N~aw:\u00196u~l/yr}:`<E*ud4P";
        objectArray[85] = "B'\u0004XF)Nt\\B!?@iD$_'BvAFBc\u0010\u0019";
        objectArray[86] = "|p9_\rs7tn\u0015m\u04bcEoiZ\u00026'tk\u001b\b";
        objectArray[87] = "C>qKQ\u0014\u0012<g\u00123\u02db#<hNR\u0006]>/TN\u007f";
        objectArray[88] = "\u00163Y\u0007\u001a\u0017B,\u0005\u0010q\u0018\u001c*8\t\u0015\u0004\u0017VV_L\u0004\u00026X\u0012M\u0017z";
        objectArray[89] = "cL[_}Cg@X\u0002\u000f\u0222\u0001W\r\bk@|\f\u001cV?}";
        objectArray[90] = "O0(-l\u0016^{ /\u0013\tY>8*\u007f;\b\u007f`t.l\b(b(\u007fPP <|\u0013";
        objectArray[91] = "ce7,1L6n,p\t_j`6muH}T:juDa`,\u0016m[|r<iqC:?W}wZab0r6Ai\u000f";
        objectArray[92] = "\u0019\u001bxC,\f\u0015H YK\u001c\u001f^\u0002R;\u0000v\u0019.\u0005.\u0010JA&[z|";
        objectArray[93] = "Z\u001dP>N \t_N:>.\u0007\u0002N2iyYR\u0017^\u00038\u0002\r[.T=[\u0000";
        objectArray[94] = "yTK\u0016\u000fhv\u0003\u0017X\u007f\u03c6F\n\u0019Y\u0002t&\u0004TX\u0011\f";
        objectArray[95] = "-\u0001|GH\"f\u0005+\r(\u0264\u0014[*EQ*f\f(ZQ";
        objectArray[96] = "S\u0000TxO\"H\u0002\u0015rr:@EFkr+SAMz\u0015$\u0012ZE\u0017";
        objectArray[97] = "F\u0012+\u0002\b)M\r0\u0017h4B\u000f9\u000f\u0004\u0006\u0010BaYh;C\u0015=U\u0015`RKih";
        objectArray[98] = "[\u001ev57GA\u0005a3\u000f\u000e=\u0003+76\u001c^\u0002};2\"[Tym1AZ\u0002ui\u000f";
        objectArray[99] = ";\u001d4uG\u0006;\u00003$:\u001dg\u0003XgD\u001bd\u0016:z\u0000I\u000bS2#_\u00187\u000b:}\u000bt";
        objectArray[100] = "cn8,\u001c,wj*>#\u041b\riz9A,\u007f!85H\u00121{y O.is't#";
        objectArray[101] = "&3Mw'H:=\u0018~\u001d@2&2syB_#\u0005(fKf?Ah#/";
        objectArray[102] = "_\u0002u\u0016?rBUuH\u000f%B\u0000 \u001aXt\u001cS}v\u007ft\u001bR9\u0007es\u0018\u0010";
        objectArray[103] = "C4\u0007Np7\u0006g\u0010\r\u0014\u02599=\u001cPn8UdE\nn\u0007";
        objectArray[104] = "Ce@q\bZ\ba\u0017;h\u00dfzxA:\b\u0012Ce\u0016:V\"Fn\u0014n\u0004\u001e\u001efJ:h";
        objectArray[105] = "\u00191<w[\u0012\u0012.'b;\u000f\u001d,.zW=Oap%;V\u001aj+q\u0007\u000e\u00124\u007f\u001d";
        objectArray[106] = "\"Py7H,iT.}(\u02c7\u001b\u0001e!D)i\u0001x&\u0015";
        objectArray[107] = "fnY\\'}.t\u000eZKe{kTC'W,&\f\u001aK0)*I\\+>d+Z${?+jLDur*y4\u0014t=koT\u001a9<x\u0017K\u0014)rqs[]\"m\u0016fVN4p/oEE:\u0000}iKB&gr(PJK";
        Object[] objectArray2 = objectArray;
        objectArray[108] = "g6F\u0014i+>wC\u0004\ns2K\u0013\u0007pv)+@Enr";
    }

    private static Class calcClass_202(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandProcessingSinkUtil.calcInt_224(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandProcessingSinkUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_606(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_607(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_608(long l, long l2) {
        int n = CommandProcessingSinkUtil.calcInt_224(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandProcessingSinkUtil.calcClass_202(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandProcessingSinkUtil.calcClass_202(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandProcessingSinkUtil.calcField_606(clazz3, string2, clazz2)) != null) {
                    CommandProcessingSinkUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandProcessingSinkUtil.calcField_607(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandProcessingSinkUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandProcessingSinkUtil.calcClass_202(89919536776781L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_606(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_607(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_608(long l, long l2) {
        int n = CommandProcessingSinkUtil.calcInt_224(l, l2);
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
                clazz3 = CommandProcessingSinkUtil.calcClass_202(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandProcessingSinkUtil.calcClass_202(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandProcessingSinkUtil.calcMethod_606(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandProcessingSinkUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandProcessingSinkUtil.calcClass_202(89919536776781L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandProcessingSinkUtil.calcMethod_607(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandProcessingSinkUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandProcessingSinkUtil.calcClass_202(89919536776781L, 0L);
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

    private static MethodHandle calcMethodHandle_202(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'k' || c == '\u00c8' || c == 'r' || c == 'y') {
                field = CommandProcessingSinkUtil.calcField_608(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandProcessingSinkUtil.calcMethod_608(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'A' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_249(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandProcessingSinkUtil.calcMethodHandle_202(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_260(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandProcessingSinkUtil.class, "calcObject_248", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandProcessingSinkUtil.class, "calcInt_223", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CommandProcessingSinkUtil.class, "calcObject_249", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

