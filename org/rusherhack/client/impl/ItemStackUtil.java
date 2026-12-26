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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.client.Minecraft;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.AutoSorter;
import org.rusherhack.client.impl.EXACTCOLORMode;
import org.rusherhack.client.impl.ItemStackUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ItemStackUtil
extends ItemStackUtil2 {
    private List<ItemStack> list;
    public final /* synthetic */ AutoSorter autoSorter;
    private ItemStack ItemStack;
    private static final long longValue = VectorUtil.calcUtil3_2(942231512932628256L, -6227563171471368705L, MethodHandles.lookup().lookupClass()).calcLong_10(249213396041612L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1265;
    private static /* synthetic */ CallSite siteCS_1266;
    private static /* synthetic */ CallSite siteCS_1267;
    private static /* synthetic */ CallSite siteCS_1268;
    private static /* synthetic */ CallSite siteCS_1269;
    private static /* synthetic */ CallSite siteCS_1270;
    private static /* synthetic */ CallSite siteCS_1271;
    private static /* synthetic */ CallSite siteCS_1273;
    private static /* synthetic */ CallSite siteCS_1274;
    private static /* synthetic */ CallSite siteCS_1275;
    private static /* synthetic */ CallSite siteCS_1276;
    private static /* synthetic */ CallSite siteCS_1277;

    public boolean isEnabled_1103() {
        Iterator<ItemStack> iterator;
        Iterator<ItemStack> iterator2;
        ItemStackUtil itemStackUtil;
        long l = longValue ^ 0x1EF0C1476A54L;
        ItemStackUtil itemStackUtil2 = itemStackUtil = iterator2;
        List<ItemStack> list = ((ItemStackUtil2)itemStackUtil2).getList_2();
        iterator2 = list.iterator();
        String string = ItemStackUtil.plainSite_1265(-8677983596251582151L, l);
        while (((Iterator)(iterator = iterator2)).hasNext()) {
            Object iterator3 = iterator2;
            ItemStack class_17992 = (ItemStack)((Iterator)iterator3).next();
            boolean bl = class_17992.method_7960();
            while (bl) {
                bl = 3 >> 2;
                if (string != null) continue;
                return bl;
            }
        }
        return true;
    }

    private boolean calcBool_63(List<ItemStack> list, List<ItemStack> list2) {
        boolean bl;
        block7: {
            List<ItemStack> list3;
            long l = longValue ^ 0x28C58DA89BCFL;
            String string = ItemStackUtil.plainSite_1266(8505801958969180322L, l);
            ItemStackUtil itemStackUtil = itemStackUtil2;
            List<ItemStack> list4 = list;
            int n = list4.size();
            List<ItemStack> list5 = list2;
            int n2 = list5.size();
            if (string == null) {
                if (n != n2) {
                    return 5 >> 3;
                }
                n2 = 0;
                n = 0;
            }
            int n3 = n2;
            while (n < (list3 = list2).size()) {
                int n4 = n3;
                List<ItemStack> list6 = list2;
                ItemStackUtil itemStackUtil2 = list6.get(n4);
                int n5 = n3;
                List<ItemStack> list7 = list;
                ItemStack class_17992 = list7.get(n5);
                ItemStackUtil itemStackUtil3 = itemStackUtil2;
                if (string == null) {
                    ItemStack class_17993 = class_17992;
                    ItemStackUtil itemStackUtil4 = itemStackUtil3;
                    bl = net.minecraft.world.item.ItemStack.method_7984((ItemStack)((ItemStack)itemStackUtil4), (ItemStack)class_17993);
                    if (string != null) break block7;
                    if (!bl) {
                        return 3 >> 2;
                    }
                    itemStackUtil3 = itemStackUtil2;
                }
                ItemStackUtil itemStackUtil5 = itemStackUtil3;
                itemStackUtil2 = ((ItemStack)itemStackUtil5).method_58657();
                ItemStack class_17994 = class_17992;
                ItemStack class_17995 = class_17992 = class_17994.method_58657();
                ItemStackUtil itemStackUtil6 = itemStackUtil2;
                n = ((ItemEnchantments)itemStackUtil6).equals((Object)class_17995) ? 1 : 0;
                if (string != null) continue;
                if (n == 0) {
                    return (2 & 5) != 0;
                }
                n = ++n3;
            }
            bl = true;
        }
        return bl;
    }

    @Override
    public void setIRenderer3D(IRenderer3D object) {
        ItemStackUtil itemStackUtil = object2;
        Object object2 = object;
        object = itemStackUtil;
        super.setIRenderer3D((IRenderer3D)object2);
    }

    public void doVoid_561() {
        block10: {
            long l;
            block7: {
                block8: {
                    ItemStackUtil itemStackUtil;
                    block9: {
                        ItemStackUtil itemStackUtil2;
                        ItemStackUtil itemStackUtil3;
                        String string;
                        block6: {
                            l = longValue ^ 0x51ACF99D9EF8L;
                            string = ItemStackUtil.plainSite_1267(8304027181426345365L, l);
                            ItemStackUtil itemStackUtil4 = itemStackUtil3 = iterator;
                            if (string == null) {
                                BooleanSetting booleanSetting = ItemStackUtil.plainSite_1269(ItemStackUtil.plainSite_1268(itemStackUtil4, 8296918535125903384L, l), 8302654422351111004L, l);
                                Boolean bl = (Boolean)((Setting)booleanSetting).getValue();
                                if (bl.booleanValue()) {
                                    long cfr_ignored_0 = 0x49E5CBE92B244FACL ^ l;
                                    String string2 = System.currentTimeMillis() + " update reference item";
                                    ILogger iLogger = ItemStackUtil.plainSite_1271(ItemStackUtil.plainSite_1270(itemStackUtil3, 8296918535125903384L, l), 8304597315188113064L, l);
                                    ((ILog)iLogger).info(string2);
                                }
                                itemStackUtil4 = itemStackUtil3;
                                Object var22_8 = null;
                                ItemStackUtil itemStackUtil5 = itemStackUtil3;
                                itemStackUtil5.ItemStack = var22_8;
                                Object var26_10 = null;
                                ItemStackUtil itemStackUtil6 = itemStackUtil5;
                                itemStackUtil6.list = var26_10;
                            }
                            if (string != null) break block6;
                            ItemStackUtil itemStackUtil7 = itemStackUtil4;
                            List<ItemStack> list = ((ItemStackUtil2)itemStackUtil7).getList();
                            Iterator<ItemStack> iterator = list.iterator();
                            Iterator<ItemStack> iterator2 = iterator;
                            if (iterator2.hasNext()) {
                                Iterator<ItemStack> iterator3 = iterator;
                                Iterator<ItemStack> iterator4 = iterator = (ItemStack)((Iterator)iterator3).next();
                                ItemStackUtil itemStackUtil8 = itemStackUtil3;
                                itemStackUtil8.ItemStack = iterator4;
                            }
                            long cfr_ignored_1 = 0x5AEB5C21C927A9CBL ^ l;
                            String string3 = "~SkIlImRzT1SoB~RzymCyCmCqEzyvRzK";
                            String string4 = "autosorter.update_reference_item";
                            ProfilerFiller class_36952 = Profiler.method_64146();
                            class_36952.method_15396(string4);
                            if (string != null) break block7;
                            itemStackUtil4 = itemStackUtil2 = itemStackUtil3;
                        }
                        if (itemStackUtil2.ItemStack == null) break block8;
                        itemStackUtil = itemStackUtil3;
                        if (string != null) break block9;
                        ItemStackUtil itemStackUtil9 = itemStackUtil;
                        ItemStack class_17992 = itemStackUtil9.ItemStack;
                        Item class_17922 = class_17992.method_7909();
                        if (!(Block.method_9503((Item)class_17922) instanceof ShulkerBoxBlock)) break block8;
                        itemStackUtil = itemStackUtil3;
                    }
                    ItemStackUtil itemStackUtil10 = itemStackUtil;
                    ItemStack class_17993 = itemStackUtil10.ItemStack;
                    List<ItemStack> list = ItemUtils.getContainerItemsFromStack(class_17993);
                    ItemStackUtil itemStackUtil11 = itemStackUtil;
                    itemStackUtil11.list = list;
                }
                ProfilerFiller class_36953 = Profiler.method_64146();
                class_36953.method_15407();
            }
            if (!Setting.isEnabled_2549()) break block10;
            ItemStackUtil.plainSite_1273("ebXHK", 8297671499347360829L, l);
        }
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ItemStackUtil(AutoSorter autoSorter, BlockPos class_23382, List object) {
        long l = longValue ^ 0x5BC50ADDC0ECL;
        ItemStackUtil itemStackUtil = object2;
        Object object2 = object;
        object = itemStackUtil;
        ((ItemStackUtil)object).autoSorter = autoSorter;
        ((ItemStackUtil2)object)(class_23382, (List<ItemStack>)object2);
        Object var7_5 = null;
        Object object3 = object;
        ((ItemStackUtil)object3).ItemStack = var7_5;
        Object var11_7 = null;
        Object object4 = object3;
        ((ItemStackUtil)object4).list = var11_7;
        Object object5 = object3;
        ((ItemStackUtil)object5).doVoid_561();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean calcBool_64(ItemStack class_17992) {
        ItemStackUtil itemStackUtil;
        ItemStackUtil itemStackUtil2;
        String string;
        long l;
        block27: {
            boolean bl;
            block26: {
                l = longValue ^ 0x5C9D96489AE3L;
                string = ItemStackUtil.plainSite_1274(8585788922025345422L, l);
                itemStackUtil2 = this;
                ItemStack class_17993 = class_17992;
                bl = class_17993.method_7960();
                if (string != null) break block26;
                if (bl) {
                    return 5 >> 3;
                }
                itemStackUtil = itemStackUtil2;
                if (string != null) break block27;
                ItemStackUtil itemStackUtil3 = itemStackUtil;
                bl = itemStackUtil3.isEnabled_1103();
            }
            if (bl) {
                return 3 >> 2;
            }
            itemStackUtil = itemStackUtil2;
        }
        ItemStackUtil itemStackUtil4 = itemStackUtil;
        ItemStack class_17994 = itemStackUtil4.ItemStack;
        if (string == null) {
            if (class_17994 == null) return false;
            ItemStackUtil itemStackUtil5 = itemStackUtil2;
            class_17994 = itemStackUtil5.ItemStack;
        }
        ItemStack class_17995 = class_17994;
        boolean bl = class_17995.method_7960();
        if (string == null) {
            if (bl) {
                return false;
            }
            ItemStack class_17996 = class_17992;
            Item class_17922 = class_17996.method_7909();
            bl = Block.method_9503((Item)class_17922) instanceof ShulkerBoxBlock;
        }
        boolean bl2 = bl;
        ItemStackUtil itemStackUtil6 = itemStackUtil2;
        ItemStack class_17997 = itemStackUtil6.ItemStack;
        Item class_17923 = class_17997.method_7909();
        boolean bl3 = Block.method_9503((Item)class_17923) instanceof ShulkerBoxBlock;
        EnumSetting enumSetting = ItemStackUtil.plainSite_1276(ItemStackUtil.plainSite_1275(itemStackUtil2, 8592760627051473923L, l), 8591507894692949117L, l);
        EXACTCOLORMode eXACTCOLORMode = (EXACTCOLORMode)((Object)((Setting)enumSetting).getValue());
        boolean bl4 = ((Enum)eXACTCOLORMode).ordinal();
        if (string == null) {
            switch (bl4) {
                case 2: {
                    boolean bl5 = bl2;
                    if (string != null) return bl5;
                    if (bl5) {
                        bl5 = bl3;
                        if (string != null) return bl5;
                        if (bl5) {
                            ItemStack class_17998 = class_17992;
                            List<ItemStack> list = ItemUtils.getContainerItemsFromStack(class_17998);
                            ItemStackUtil itemStackUtil7 = itemStackUtil2;
                            List<ItemStack> list2 = itemStackUtil7.list;
                            List<ItemStack> list3 = list;
                            ItemStackUtil itemStackUtil8 = itemStackUtil7;
                            return itemStackUtil8.calcBool_63(list3, list2);
                        }
                    }
                    ItemStackUtil itemStackUtil9 = itemStackUtil2;
                    ItemStack class_17999 = class_17992;
                    ItemStack class_179910 = itemStackUtil9.ItemStack;
                    bl5 = net.minecraft.world.item.ItemStack.method_31577((ItemStack)class_179910, (ItemStack)class_17999);
                    return bl5;
                }
                case 1: {
                    boolean bl6;
                    if (bl2) {
                        bl6 = bl3;
                        if (string != null) return bl6;
                        if (bl6) {
                            boolean bl7;
                            Iterator iterator;
                            int n;
                            Item class_17924 = null;
                            ItemStackUtil itemStackUtil10 = itemStackUtil2;
                            List<ItemStack> list = itemStackUtil10.list;
                            Iterator iterator2 = list.iterator();
                            block4: while (true) {
                                Iterator<ItemStack> iterator3 = iterator2;
                                n = iterator3.hasNext();
                                while (n != 0) {
                                    ItemStack class_179911;
                                    ItemStack class_179912;
                                    Iterator<ItemStack> iterator4 = iterator2;
                                    ItemStack class_179913 = class_179912 = iterator4.next();
                                    n = class_179913.method_7960() ? 1 : 0;
                                    if (string != null) return n != 0;
                                    if (string != null) continue;
                                    if (n != 0) continue block4;
                                    Item class_17925 = class_17924;
                                    if (string == null) {
                                        if (class_17925 == null) {
                                            ItemStack class_179914 = class_179912;
                                            class_17924 = class_179914.method_7909();
                                            if (string == null) continue block4;
                                        }
                                        class_17925 = class_17924;
                                    }
                                    if (class_17925 != (class_179911 = class_179912).method_7909()) return (2 & 5) != 0;
                                    continue block4;
                                }
                                break;
                            }
                            if (class_17924 == null) {
                                n = 3 ^ 3;
                                return n != 0;
                            }
                            ItemStack class_179915 = class_17992;
                            iterator2 = ItemUtils.getContainerItemsFromStack(class_179915);
                            bl3 = 3 ^ 3;
                            Iterator iterator5 = iterator2;
                            Iterator iterator6 = iterator2 = ((List)((Object)iterator5)).iterator();
                            while ((iterator = iterator6).hasNext()) {
                                ItemStack class_179916;
                                Iterator iterator7 = iterator2;
                                ItemStack class_179917 = (ItemStack)iterator7.next();
                                if (string == null) {
                                    ItemStack class_179918;
                                    ItemStack class_179919 = class_179917;
                                    bl7 = class_179919.method_7960();
                                    if (string != null) return bl7;
                                    if (bl7) {
                                        iterator6 = iterator2;
                                        continue;
                                    }
                                    class_179917 = class_179918;
                                }
                                if ((class_179916 = class_179917).method_7909() != class_17924) {
                                    return (3 ^ 3) != 0;
                                }
                                bl3 = true;
                                iterator6 = iterator2;
                            }
                            bl7 = bl3;
                            return bl7;
                        }
                    }
                    ItemStackUtil itemStackUtil11 = itemStackUtil2;
                    ItemStack class_179920 = class_17992;
                    ItemStack class_179921 = itemStackUtil11.ItemStack;
                    bl6 = net.minecraft.world.item.ItemStack.method_7984((ItemStack)class_179921, (ItemStack)class_179920);
                    return bl6;
                }
            }
            ItemStackUtil itemStackUtil12 = itemStackUtil2;
            ItemStack class_179922 = class_17992;
            ItemStack class_179923 = itemStackUtil12.ItemStack;
            bl4 = net.minecraft.world.item.ItemStack.method_7984((ItemStack)class_179923, (ItemStack)class_179922);
        }
        if (string != null) return bl4;
        if (!bl4) return false;
        return 5 >> 2;
    }

    @Override
    public int getInt_65() {
        long l = longValue ^ 0x2A471F6EF895L;
        Color color = Color.GREEN;
        return ColorUtils.transparency(color.getRGB(), 0.25f);
    }

    @Override
    public void setClass_4587(PoseStack class_45872) {
        ItemStackUtil itemStackUtil;
        block4: {
            block3: {
                ItemStack class_17992;
                ItemStack class_17993;
                block2: {
                    long l = longValue ^ 0x13D11A24E9FDL;
                    String string = ItemStackUtil.plainSite_1277(304158745311736464L, l);
                    ItemStackUtil itemStackUtil2 = itemStackUtil = itemStackUtil4;
                    class_17993 = itemStackUtil2.ItemStack;
                    if (string != null) break block2;
                    if (class_17993 == null) break block3;
                    ItemStackUtil itemStackUtil3 = itemStackUtil;
                    class_17993 = itemStackUtil3.ItemStack;
                }
                if (!(class_17992 = class_17993).method_7960()) break block4;
            }
            return;
        }
        Minecraft class_3102 = Globals.Minecraft;
        GameRenderer class_7572 = class_3102.gameRenderer;
        Camera class_41842 = class_7572.method_19418();
        ItemStackUtil itemStackUtil4 = class_41842.method_71156();
        ItemStackUtil itemStackUtil5 = itemStackUtil;
        BlockPos class_23382 = ((ItemStackUtil2)itemStackUtil5).BlockPos;
        double d = (double)((Vec3i)class_23382).method_10263() + 0.5;
        ItemStackUtil itemStackUtil6 = itemStackUtil5;
        BlockPos class_23383 = ((ItemStackUtil2)itemStackUtil6).BlockPos;
        double d2 = (double)((Vec3i)class_23383).method_10264() + 0.8;
        ItemStackUtil itemStackUtil7 = itemStackUtil5;
        BlockPos class_23384 = ((ItemStackUtil2)itemStackUtil7).BlockPos;
        double d3 = (double)((Vec3i)class_23384).method_10260() + 0.5;
        ItemStackUtil itemStackUtil8 = itemStackUtil;
        ItemStackUtil itemStackUtil9 = itemStackUtil4;
        ItemStackUtil itemStackUtil10 = itemStackUtil4;
        ItemStackUtil itemStackUtil11 = itemStackUtil4;
        ItemStackUtil itemStackUtil12 = itemStackUtil;
        BlockPos class_23385 = ((ItemStackUtil2)itemStackUtil12).BlockPos;
        int n = ((Vec3i)class_23385).hashCode();
        float f = 0.25f;
        double d4 = d3 - ((Vec3)itemStackUtil11).z;
        double d5 = d2 - ((Vec3)itemStackUtil10).y;
        double d6 = d - ((Vec3)itemStackUtil9).x;
        ItemStack class_17994 = itemStackUtil8.ItemStack;
        PoseStack class_45873 = class_45872;
        ItemStackUtil2.doclass_4587_40(class_45873, class_17994, d6, d5, d4, f, n);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[92];
        listOfString_2 = new String[92];
        ItemStackUtil.doVoid_562();
        map = new HashMap(13);
        long l = longValue ^ 0x3F4418587FACL;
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00e0\u00e2\u00bd\u0080\u0005\u008fO\u00ee\u00c9\u0000\u00ab\u00c8\u001b\u00e7\u00fc\u00d3\u00d5\u00da\u00dd\u00e5e]\u00b6o\u00cf\u00fb!\u00a0\u008c\f@S\u0015h\u0001\u00a0\u00e5\u00fd!\u00fa!\u00b59\u0006\u00aa\u00cc\u00cd\u00bd-\u00dd\u001aO\u00ae\u0088H\u0081}<\u0015+O\u00f3\u0004oM\u00a55\u00dd\u00d9\u000b\u00e5v(\u00e2L\u0081`R\u0091?2:\u00f0(\u00df\u001a\u00c9\u0096\u0096\u00cd\u009d\u0002\u000e& '\u00a5\u009c\u001aJ\u00ef\u0081\u00a2\u0096\u0099eOhi\u00ea5d\t";
        int n2 = "\u00e0\u00e2\u00bd\u0080\u0005\u008fO\u00ee\u00c9\u0000\u00ab\u00c8\u001b\u00e7\u00fc\u00d3\u00d5\u00da\u00dd\u00e5e]\u00b6o\u00cf\u00fb!\u00a0\u008c\f@S\u0015h\u0001\u00a0\u00e5\u00fd!\u00fa!\u00b59\u0006\u00aa\u00cc\u00cd\u00bd-\u00dd\u001aO\u00ae\u0088H\u0081}<\u0015+O\u00f3\u0004oM\u00a55\u00dd\u00d9\u000b\u00e5v(\u00e2L\u0081`R\u0091?2:\u00f0(\u00df\u001a\u00c9\u0096\u0096\u00cd\u009d\u0002\u000e& '\u00a5\u009c\u001aJ\u00ef\u0081\u00a2\u0096\u0099eOhi\u00ea5d\t".length();
        int n3 = 72;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ItemStackUtil.calcString_447(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                ItemStackUtil.listOfString_2[5] = "java/lang/Boolean";
                ItemStackUtil.listOfString_2[9] = "java/lang/Integer";
                ItemStackUtil.listOfString_2[11] = "java/lang/Float";
                ItemStackUtil.listOfString_2[15] = "java/lang/Double";
                ItemStackUtil.listOfString_2[18] = "java/lang/Void";
                ItemStackUtil.listOfString_2[32] = "java/lang/Long";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_260(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_447(byte[] byArray) {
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

    private static String calcString_448(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4302;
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
            ItemStackUtil.listOfString_1[n2] = ItemStackUtil.calcString_447(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_653(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemStackUtil.calcString_448(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_732(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_656(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 32;
            case 2 -> 36;
            case 3 -> 8;
            case 4 -> 35;
            case 5 -> 37;
            case 6 -> 63;
            case 7 -> 13;
            case 8 -> 61;
            case 9 -> 7;
            case 10 -> 58;
            case 11 -> 17;
            case 12 -> 12;
            case 13 -> 30;
            case 14 -> 40;
            case 15 -> 14;
            case 16 -> 31;
            case 17 -> 57;
            case 18 -> 62;
            case 19 -> 41;
            case 20 -> 9;
            case 21 -> 28;
            case 22 -> 15;
            case 23 -> 46;
            case 24 -> 45;
            case 25 -> 60;
            case 26 -> 19;
            case 27 -> 21;
            case 28 -> 2;
            case 29 -> 23;
            case 30 -> 39;
            case 31 -> 3;
            case 32 -> 49;
            case 33 -> 4;
            case 34 -> 26;
            case 35 -> 22;
            case 36 -> 6;
            case 37 -> 52;
            case 38 -> 51;
            case 39 -> 43;
            case 40 -> 47;
            case 41 -> 53;
            case 42 -> 48;
            case 43 -> 16;
            case 44 -> 29;
            case 45 -> 44;
            case 46 -> 0;
            case 47 -> 24;
            case 48 -> 38;
            case 49 -> 56;
            case 50 -> 5;
            case 51 -> 50;
            case 52 -> 11;
            case 53 -> 34;
            case 54 -> 10;
            case 55 -> 27;
            case 56 -> 1;
            case 57 -> 25;
            case 58 -> 55;
            case 59 -> 33;
            case 60 -> 20;
            case 61 -> 54;
            case 62 -> 18;
            default -> 59;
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
        ItemStackUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_562() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "^4Vd\u00117@<L+v6Q'AqP0";
        objectArray[1] = "\u001dRoqE7\u0016]~>$9\u001dVzd";
        objectArray[2] = "W&A(xwK<Ctbc[?\befk]:R(coH8\b\u01e3";
        objectArray[3] = "P\u0012]wHrN\u001aG8*nI\u0007";
        objectArray[4] = "\u0003bN*%W\u0003bYv)X\u0019)Yh)M\u001eX\u000b3q\u0007";
        objectArray[5] = Boolean.TYPE;
        ItemStackUtil.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "SU\u0002*)\u001aOO\u0000v3\u000e_LKg7\u0006YI\u0011*2\u0002LKK\u0404";
        objectArray[7] = "@IcYF\u0011KFr\u0016;\tXA{_";
        objectArray[8] = "\u0014\u0017_\u000e\u0018\f\t\u0002\u0007,Y\u0001\u0011\u0004";
        objectArray[9] = Integer.TYPE;
        ItemStackUtil.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = "c,=T-.\u007f6?\b7:o5t\u00190)ip/\u000e67\u007fp\u0019\u001534~\u000b.\u00133(";
        objectArray[11] = Float.TYPE;
        ItemStackUtil.listOfString_2[11] = "java/lang/Float";
        objectArray[12] = "\u0010V\u001dbIS\u0010V\n>E\\\n\u001d\n EI\rl]}\u001c\u000e";
        objectArray[13] = "VLAK<CVLV\u00170LL\u0007V\t0YKv\u0007Qb";
        objectArray[14] = "  sbV%<:q>L1,9:/H9*<`bM=?>:\u0183";
        objectArray[15] = Double.TYPE;
        ItemStackUtil.listOfString_2[15] = "java/lang/Double";
        objectArray[16] = "Rp1B\u0001wRp&\u001e\rxH;&\u0000\rmOJw__&";
        objectArray[17] = "PNw}\u000f4PN`!\u0003;J\u0005`?\u0003.Mt7fZj";
        objectArray[18] = Void.TYPE;
        ItemStackUtil.listOfString_2[18] = "java/lang/Void";
        objectArray[19] = "j,o\b#ej,xT/jpgxJ/\u007fw\u0016*\u0013\u007f";
        objectArray[20] = "gG-E\u0017mgG:\u0019\u001bb}\f:\u0007\u001bwz}jZJ";
        objectArray[21] = "b<PgPQb<G;\\^xwG%\\K\u007f\u0006\u0013|\n";
        objectArray[22] = "\u0005\u001a\u0000\u0018\u0018\u0016\u0019\u0000\u0002D\u0002\u0002\t\u0003IU\u0006\n\u000f\u0006\u0013\u0018\u000b\u0013\u0003F Z\u0005\u0001\u000b\u0004\u0014";
        objectArray[23] = "Gt\u0002Qx\u0013[n\u0000\rb\u0007KmK\u001ce\u0014M(\u0016\u001a~\u0012Ah\u0002QY\u0003\\r\f\u0011m";
        objectArray[24] = "^;{\u0013K8B!yOQ,R\"2^V?TgoXM9X'{\u0013|#D$OXM9X'{";
        objectArray[25] = "%M|[^B%Mk\u0007RM?\u0006k\u0019RX8w:G\u0007\u0013";
        objectArray[26] = "!z2\u0010]$!z%LQ+;1%RQ><@w\t\t\u007f";
        objectArray[27] = "\u0002\u0007t!jo\u001e\u001dv}p{\u000e\u001e=lts\b\u001bg!yj\u0004[f{qv\u001e[Z{}w8\u0001zck";
        objectArray[28] = "~iS\u0013\u000b/bsQO\u0011;rp\u001a^\u00153tu@\u0013\u00107aw\u001a\u040d";
        objectArray[29] = "\u0017$xgyT\u000b>z;c@\u001b=1*dS\u001dxl,\u007fU\u00118xgIN\u0017:z(er\u001d\"k eF";
        objectArray[30] = "\u0017P\u0017g\u001b+\u000bJ\u0015;\u0001?\u001bI^*\u0006,\u001d\f\u001c&\u000e9\u0011L\u0017g \u0012\u0017E";
        objectArray[31] = "\u0003~;J\u0018m\bq*\u0005ex\u001ak(F";
        objectArray[32] = Long.TYPE;
        ItemStackUtil.listOfString_2[32] = "java/lang/Long";
        objectArray[33] = "|WSbD\u0003`MQ>^\u0017pN\u001a/Z\u001fvK@b_\u001bcI\u001a\u03e5";
        objectArray[34] = "@\u0012j\u000f\u001fB@\u0012}S\u0013MZY}M\u0013X](-\u0017K\u001e";
        objectArray[35] = "aSQ8Cgj\\@w/dd^B8\u0003";
        objectArray[36] = "6sh,`~*ijpzj:j!a}y</cmul0oh,[G6fhg`";
        objectArray[37] = "% \u001f1-[% \bm!T?k\bs!A8\u001aZ/r\u0002r";
        objectArray[38] = "yGG_w\u0016yGP\u0003{\u0019c\fP\u001d{\fd}\nB*K";
        objectArray[39] = "\"\u0005\u00077l1._\n-\u000f\u0238\u001e\u0003\u000b&c:\"\u0005\u0006.j";
        objectArray[40] = "uD4N\u0007/\"L`\u0013|\u00bbD\u00074\u0015\u0003<)Ng\u001a\u0018";
        objectArray[41] = "K\u0016J\n\u00100KB]Xn'IUsZ\n5I)\u0014\u000f\b4XLBM\u00109$";
        objectArray[42] = "TK5f\u0004\u0005\u0002\u0015>bn\u01f1n\u001877V\u0014\r\t5aRzULgx\f\u0017\u001c\u001fhcn\u0013\u0001\u00017n\u0001\u0017\t\u00173\u0007\u0007\u0015\u001c\u001c1h\u0003\u001d\n\u0018Xn\u0001\b\u0001\u001a7j\t\u001e\u0005sgb\u0001\u0011\u0010\t*m\u0004\u0005nM37\f\u0006\u0017\u00185:\u0016z\u0005\f4nU\u0013S\u0013?kn";
        objectArray[43] = "\u0000LiO)vWD=\u0012R\u043d1\u000e:\u0013-nUT.Dk";
        objectArray[44] = "MZ\u001b\"\u001bN\u0017NLdrQ\u0016DN]LAGT_$\u0019GJN#";
        objectArray[45] = "\u0011\u001bR\u0016%$N_\u0003IA\u007f\u0011\u0004X\u001a(s(\nX\n,\u0015M\u001eS\u0019/s\u0013\u0011[\u0017A";
        objectArray[46] = "=YH\u0004pXgM\u001fB\u0019]{X\n\u0012e[}5O\u0011 B9\bA\u001au<";
        objectArray[47] = "\u0017\\\u000e\u00100\u0001\\\n\u0015\u0006W\fG\r\u0016\r\u0000[\u001d]Ka>\rT\u000f\u001b\u000e:\u0005B\u000b";
        objectArray[48] = "g^J\u001f%)\"BO\u0011\\\t\u0000nc6\\{'GA\t3>;BO";
        objectArray[49] = "n:{ou>av67\u00194v$+mp7\fv!;{/u#'6aS";
        objectArray[50] = "\u0000\u007fy2\u0015\u0014I,v)w\u001cV<&*\u001b.\u0006pxpHyB!)}\r\u0018Ux;!w";
        objectArray[51] = "2~\u000ee^\t>$\u0003\u007f=\u01bd\u000e'\u0013y\u0000Xwz\u0007o\u0002d";
        objectArray[52] = "u\u0017}A\u0018\u0006uCj\u0013f\u057f\u001a\u0013g\u0017\b\u0010|Mh\u001f\u0006~";
        objectArray[53] = "\u001b|!\f\nRNr6CkJ\u0019\"+2WU\u001bqpK\nA\rsLY\u0014G\u0016w%\u000f\u000bL\u0013L";
        objectArray[54] = "}9e^\u0014I6o~HsD-h}C$\u0013w8#/\u001aE>jp@\u001eM(n";
        objectArray[55] = "H\u001aM`bRA\u001bM3\u0000\nO[V9l8\u001b\u001f\f`;o\u001cL\u0006<|\u0016IJ\u000b&\u0000";
        objectArray[56] = "\u0005|A*TnS\"J.>\u0237?~@sAx[$T$\u0007\u0011";
        objectArray[57] = "\\\u001c\u0002\u0006\u0004R\u0006\bU@mY\u000b\f:G\u0006\u0006\u0004\fC\u0012\u0000\u000b\u001ep\u0003E\u000bJ\u001a\u0015U\u0007\u0013Gf";
        objectArray[58] = "@\u001c]\u0016\u001a+\u001c^F\u001fduL\u001av\t\u0002fH\u0007[\u0003\u001e[]\u000bX\u0015*`F\u0003f\u0012\rqBf\u0006Q[eC\u000bO\u0002T~!\\QV\u001bsE\u0006E\u0001]\u001a";
        objectArray[59] = "\b\u0006\u0012\u0018}q\u0004\\\u001f\u0002\u001e\u01a74_\u0014\u0003f\u007fYSN\u000e|\u001cL\f\u001c\u001d}g\bS\rP\u001e";
        objectArray[60] = "b\u0015V?\u0019?5\u001d\u0002bb$S\u0001\u0010$\u0012w3\n\u0010#\u001fN?\u0014\u0016+[.4\u0014\u0011&b";
        objectArray[61] = "tK)Y\r6\"\u0006g\\3=x\u001bq\u000fdj&I.c]ltJlY\rb|\u0014";
        objectArray[62] = "U0\t\u0000\u0002(Bi\u001b\\x$U,\u000fT\u0003I\u0015m\u0000L\u0004,C/\u0018AxrQ>\b^\u001e,^6\u00060";
        objectArray[63] = ";\u007fY\u000e::2e\u000fFG6.d\u0006\u0010+\u0004}$_KyS%}W\u0017-#}$\u0018\u0015G";
        objectArray[64] = "E\\I.nZ\u0015RAp\u0017\u0005F\u001fDu{7\u0012R\u0018+'`\u001b\u0003Umo\u000fN\u001cZ+\u0017";
        objectArray[65] = "\u000e7\u0003$w\\C7\u0002'\u000fBK2\u001f6wWK6\u001f&~>\u000f0I/sGZ6D5\u000f\u0001T4\u00123uL[1\u0006M1U\u00019\u00054dS\f#y";
        objectArray[66] = "DQ\u001aRNlMP\u001a\u0001,4C\u0010\u0001\u000b@\u0006\u0017T[R\u0014Q\u0010\u0007Q\u000eP(E\u0001\\\u0014,";
        objectArray[67] = "O\u0004\u0003V\u0013Z\u0006W\fMqR\u0019G\\N\u001d`O\u0002\u0001\u0016N7O\u0004\u0003V\u0013Z\u0006W\fMq\fK\u0004CK\u001cE\u0018\u000bX)JJ\u001bURO\u0014E\u0013[<";
        objectArray[68] = "\u0000Z_+s\\\f\u0000R1\u0010\u050b<PB2(\u000e\u0006P\u00065u";
        objectArray[69] = "z$lqVq\"}#s<dq==vPV%|a)\u0003\u0001w>1x\u0007h!!:}<";
        objectArray[70] = "p3\u0005C>.~8P=f~?%<\u0004<u3%YR~m>Y";
        objectArray[71] = "H3<l\u0007hA2<?e5Ku'\u0019\u00029O\u000ey9U7^w,?X-\"";
        objectArray[72] = "\u007fmqT\u001du(e%\tf\u03a4N/\"\b\u0019m*u6__\u0004tyvO\u000f`.m!\tf?3z ^\u0000a<r.0";
        objectArray[73] = "_+)D&BQ |:x\u0016\u001b\u0007}Jd\u007f[<\u007fTv\u0019\u00053wZ\u0018";
        objectArray[74] = "\u00119dF\u00167Zo\u007fPq:Ah|[&m\u001b8 7\u0018;RjqX\u001c3Dn";
        objectArray[75] = "cb\u0010('n*1\u001f3Ef5!O0)Tgl\u0017fEb58B<<;!,VW";
        objectArray[76] = "\rUaL?HZ]5\u0011D\u025d<F!D-\u0002U\u0010>O(9";
        objectArray[77] = "\u0011\u0010\u0003\u001a;tD\u000f\f\\C~L\f\u0012\u0002/L\u001eIKX}\u001b\u0010L\u000e\u0014$x[\u001a\u0015\u0002C";
        objectArray[78] = "YT.Ev|^\u0015'\u001f\u0010h@^dNv\u007faE{NUbY@\u007fX\u0010fDXuAb:P\u0014q#";
        objectArray[79] = "y_1\"\u0019v/\u0001:&s\u03abC]0{\f`'\u0007$,J\t";
        objectArray[80] = "SE0^t\u0016\u0016Y5P\r\u0016\u0003D\u000e~GyPSdSq\u0000\u0005UiI\r";
        objectArray[81] = "\u0018G\"Z[\rOOv\u0007 \u056d)\u0004`QN\u0012OZoY@|";
        objectArray[82] = "\u007fJzvB%!\u001b|n&\u001d\u0019Nf`\u001b|`\u0013rv\u0019@%\f|9\u001a9x\u0018j;&";
        objectArray[83] = "&m`\u0018z#p3k\u001c\u0010\u0263\u001c?0\u0002.>!61\u0002}";
        objectArray[84] = "~T\u0003d\f_nR\u0013{mHsT\u001cs\u0001z/\u0015D/mLsM\u0011\u007f\u0014\u0015gY\u0005\u0014\rQaX\u001df\u001dWqG|";
        objectArray[85] = "\fW:yfcE\u00045b\u0004kZ\u0014eahY\bY;>\u00045J\u0007khbkE\u000fe\u0006";
        objectArray[86] = "/;o>v\u0001x3;c\r\u01f2\u001e\u007f59u\u0013sso4o";
        objectArray[87] = "K\u007fSX <\u0013&\u001cZJ)@f\u0002_&\u001b\u0014'Y\ttL\u0011d\u0006\u0005v5Lp\u0010\u0007J'Rv\u000b\u0003#qM}\u000e8";
        objectArray[88] = "J\u000elx\u0000_G\u001aa6?\u0006Oaqu\u0003Y\u001a\u0004'8M\\";
        objectArray[89] = ",dv3~f >{)\u001d\u056d\u0010=k/ 7i`\u007f9\"\u000b{~y\"&b-ar'\u001d";
        objectArray[90] = ">>G\n\u0003'wmH\u0011a/h}\u0018\u0012\r\u001d:0HIaq:>\u0007\u0017\f8i1\u001cuZu:~\u001a\u0018\u0013&5exN\u001c%ko\u001e\u0010\u0013-e\u0001";
        Object[] objectArray2 = objectArray;
        objectArray[91] = ":3yG#s32y\u0014A+=rb\u001e-\u0019i68G}Nne2\u001b=7;c?\u0001A";
    }

    private static Class calcClass_496(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemStackUtil.calcInt_656(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemStackUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1488(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1489(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1490(long l, long l2) {
        int n = ItemStackUtil.calcInt_656(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemStackUtil.calcClass_496(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemStackUtil.calcClass_496(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemStackUtil.calcField_1488(clazz3, string2, clazz2)) != null) {
                    ItemStackUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemStackUtil.calcField_1489(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemStackUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemStackUtil.calcClass_496(114711690018670L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1488(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1489(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1490(long l, long l2) {
        int n = ItemStackUtil.calcInt_656(l, l2);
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
                clazz3 = ItemStackUtil.calcClass_496(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemStackUtil.calcClass_496(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemStackUtil.calcMethod_1488(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemStackUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemStackUtil.calcClass_496(114711690018670L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemStackUtil.calcMethod_1489(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemStackUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemStackUtil.calcClass_496(114711690018670L, 0L);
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

    private static MethodHandle calcMethodHandle_496(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cb' || c == '\u00cf' || c == '\u00b5' || c == 'T') {
                field = ItemStackUtil.calcField_1490(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cf' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00b5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemStackUtil.calcMethod_1490(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_654(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemStackUtil.calcMethodHandle_496(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_733(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_1265(long l, long l2) {
        CallSite callSite = siteCS_1265;
        if (callSite == null) {
            callSite = siteCS_1265 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "d", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1266(long l, long l2) {
        CallSite callSite = siteCS_1266;
        if (callSite == null) {
            callSite = siteCS_1266 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "d", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1267(long l, long l2) {
        CallSite callSite = siteCS_1267;
        if (callSite == null) {
            callSite = siteCS_1267 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "d", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ AutoSorter plainSite_1268(Object object, long l, long l2) {
        CallSite callSite = siteCS_1268;
        if (callSite == null) {
            callSite = siteCS_1268 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "\u00cb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/AutoSorter;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ BooleanSetting plainSite_1269(Object object, long l, long l2) {
        CallSite callSite = siteCS_1269;
        if (callSite == null) {
            callSite = siteCS_1269 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "\u00cb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ AutoSorter plainSite_1270(Object object, long l, long l2) {
        CallSite callSite = siteCS_1270;
        if (callSite == null) {
            callSite = siteCS_1270 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "\u00cb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/AutoSorter;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ ILogger plainSite_1271(Object object, long l, long l2) {
        CallSite callSite = siteCS_1271;
        if (callSite == null) {
            callSite = siteCS_1271 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "d", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ void plainSite_1273(Object object, long l, long l2) {
        CallSite callSite = siteCS_1273;
        if (callSite == null) {
            callSite = siteCS_1273 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "d", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)V", null));
        }
        callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ String plainSite_1274(long l, long l2) {
        CallSite callSite = siteCS_1274;
        if (callSite == null) {
            callSite = siteCS_1274 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "d", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ AutoSorter plainSite_1275(Object object, long l, long l2) {
        CallSite callSite = siteCS_1275;
        if (callSite == null) {
            callSite = siteCS_1275 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "\u00cb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/AutoSorter;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ EnumSetting plainSite_1276(Object object, long l, long l2) {
        CallSite callSite = siteCS_1276;
        if (callSite == null) {
            callSite = siteCS_1276 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "\u00cb", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ String plainSite_1277(long l, long l2) {
        CallSite callSite = siteCS_1277;
        if (callSite == null) {
            callSite = siteCS_1277 = ItemStackUtil.calcCallSite_733(MethodHandles.lookup(), "d", MethodType.fromMethodDescriptorString("(JJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemStackUtil.class, "calcObject_653", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemStackUtil.class, "calcObject_654", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

