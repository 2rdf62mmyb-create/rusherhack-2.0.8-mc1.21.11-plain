/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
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
import java.util.Optional;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.util.Mth;
import net.minecraft.resources.ResourceKey;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.AutoTrader;
import org.rusherhack.client.impl.Object2IntOpenHashMapItemData;
import org.rusherhack.client.impl.StringUtilsUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommandUtil7
extends ModuleCommand {
    public final /* synthetic */ AutoTrader autoTrader;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ModuleCommandUtil7(AutoTrader autoTrader, IModule iFeature) {
        ModuleCommandUtil7 moduleCommandUtil7 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = moduleCommandUtil7;
        ((ModuleCommandUtil7)iFeature).autoTrader = autoTrader;
        super((IModule)iFeature2);
    }

    @Override
    @CommandExecutor(subCommand={"trades list"})
    public String getString() {
        long l = longValue ^ 0x2C78DDE9B439L;
        ModuleCommandUtil7 moduleCommandUtil7 = iterator;
        long cfr_ignored_0 = 0x6C630CF0815F28CEL ^ l;
        StringJoiner stringJoiner = new StringJoiner("\n " + String.valueOf(ChatFormatting.GREEN));
        stringJoiner.add("");
        AutoTrader autoTrader = moduleCommandUtil7.autoTrader;
        Iterator iterator = autoTrader.stringUtilsUtil.getList().iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            Object2IntOpenHashMapItemData object2IntOpenHashMapItemData = (Object2IntOpenHashMapItemData)iterator.next();
            AutoTrader autoTrader2 = moduleCommandUtil7.autoTrader;
            long cfr_ignored_1 = 0x74D7EEEFBC3C4AE6L ^ l;
            stringJoiner.add(autoTrader2.stringUtilsUtil.getList().indexOf(object2IntOpenHashMapItemData) + ". " + object2IntOpenHashMapItemData.toString());
            iterator2 = iterator;
        }
        long cfr_ignored_2 = 0x5F2094810D859603L ^ l;
        Object[] objectArray = new Object[3];
        objectArray[3 ^ 3] = AutoTrader.autoTrader.getDisplayName();
        AutoTrader autoTrader3 = moduleCommandUtil7.autoTrader;
        objectArray[3 & 5] = autoTrader3.stringUtilsUtil.getList().size();
        objectArray[2] = stringJoiner;
        return String.format("%s whitelist {%s}:%s", objectArray);
    }

    @CommandExecutor(subCommand={"trades remove", "trades rm", "trades del", "trades delete"})
    @CommandExecutor.Argument(value={"index"})
    public String calcString_906(int n) {
        ModuleCommandUtil7 moduleCommandUtil7;
        long l;
        block4: {
            block3: {
                int n2;
                block2: {
                    l = longValue ^ 0x25FF80C480D8L;
                    int n3 = VoidUtil8.getInt_79();
                    moduleCommandUtil7 = object2IntOpenHashMapItemData;
                    n2 = n;
                    if (n3 == 0) break block2;
                    if (n2 < 0) break block3;
                    n2 = n;
                }
                AutoTrader autoTrader = moduleCommandUtil7.autoTrader;
                if (n2 >= autoTrader.stringUtilsUtil.getList().size()) break block3;
                AutoTrader autoTrader2 = moduleCommandUtil7.autoTrader;
                Object2IntOpenHashMapItemData object2IntOpenHashMapItemData = (Object2IntOpenHashMapItemData)autoTrader2.stringUtilsUtil.getList().remove(n);
                if (object2IntOpenHashMapItemData != null) break block4;
            }
            long cfr_ignored_0 = 0x382486EC1ED7BA03L ^ l;
            return "Invalid trade index";
        }
        AutoTrader autoTrader = moduleCommandUtil7.autoTrader;
        autoTrader.stringUtilsUtil.setObject2IntOpenHashMapItemData(object2IntOpenHashMapItemData);
        long cfr_ignored_1 = 0x4CF587B221B9D5F2L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[3 & 4] = object2IntOpenHashMapItemData;
        objectArray[4 ^ 5] = AutoTrader.autoTrader.getDisplayName();
        return String.format("Removed %s from %s whitelist", objectArray);
    }

    @CommandExecutor(subCommand={"trades clear"})
    public String getString_2() {
        long l = longValue ^ 0x55D20A36A315L;
        long cfr_ignored_0 = 0x6991EB3153126DA5L ^ l;
        AutoTrader autoTrader = this.autoTrader;
        autoTrader.stringUtilsUtil.doVoid_514();
        Object[] objectArray = new Object[4 ^ 5];
        objectArray[5 >> 3] = AutoTrader.autoTrader.getDisplayName();
        return String.format(MathUtils.calcString_1248("_JyGnCx\u00069U<QtOhCpOoR"), objectArray);
    }

    @CommandExecutor(subCommand={"trades add"})
    @CommandExecutor.Argument(value={"firstToSell", "firstToSellMaxPrice", "secondToSell", "secondToSellMaxPrice", "toBuy", "toBuyEnchants"})
    public String calcString_907(Item class_17922, Optional<Integer> optional, Optional<Item> optional2, Optional<Integer> optional3, Optional<Item> optional4, Optional<EnchantReference> optional5) {
        Object object;
        int n;
        Object2IntOpenHashMap object2IntOpenHashMap;
        ModuleCommandUtil7 moduleCommandUtil7;
        long l;
        block7: {
            int n2;
            Object object2;
            block6: {
                l = longValue ^ 0x43B25C7A0302L;
                moduleCommandUtil7 = object;
                object2IntOpenHashMap = new Object2IntOpenHashMap();
                n = VoidUtil8.getInt_78();
                object2 = optional5;
                if (n != 0) break block6;
                if (!((Optional)object2).isPresent()) break block7;
                object2 = optional5.get();
            }
            object = (EnchantReference)object2;
            int n3 = n2 = 3 >> 2;
            while (n3 < ((EnchantReference)object).enchantments().length) {
                object2IntOpenHashMap.put(((EnchantReference)object).enchantments()[n2], ((EnchantReference)object).levels()[n2++]);
                n3 = n2;
            }
        }
        long cfr_ignored_0 = 0x1D7BAA7E6AB41AE1L ^ l;
        long cfr_ignored_1 = 0x3B37EE3BD6689CFL ^ l;
        long cfr_ignored_2 = 0x3B37EE3BD6689CFL ^ l;
        long cfr_ignored_3 = 0x3B37EE3BD6689CFL ^ l;
        long cfr_ignored_4 = 0x218A22665AC39E1FL ^ l;
        object = new Object2IntOpenHashMapItemData(class_17922, Mth.method_15340((int)optional.orElse(64), (int)(3 & 5), (int)64), optional2.orElse(net.minecraft.world.item.Items.AIR), Mth.method_15340((int)optional3.orElse(64), (int)(3 >> 1), (int)64), optional4.orElse(net.minecraft.world.item.Items.AIR), (Object2IntOpenHashMap<ResourceKey<Enchantment>>)object2IntOpenHashMap, Short.MAX_VALUE);
        AutoTrader autoTrader = moduleCommandUtil7.autoTrader;
        StringUtilsUtil stringUtilsUtil = autoTrader.stringUtilsUtil;
        if (n == 0) {
            if (stringUtilsUtil.getList().contains(object)) {
                long cfr_ignored_5 = 0x4A87A166D51FBA79L ^ l;
                return "This trade is already on the whitelist";
            }
            AutoTrader autoTrader2 = moduleCommandUtil7.autoTrader;
            stringUtilsUtil = autoTrader2.stringUtilsUtil;
        }
        stringUtilsUtil.setObject2IntOpenHashMapItemData_2((Object2IntOpenHashMapItemData)object);
        long cfr_ignored_6 = 0x29BDBB784AAEAC49L ^ l;
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = object;
        objectArray[3 & 5] = AutoTrader.autoTrader.getDisplayName();
        return String.format("Added %s to %s whitelist", objectArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ModuleCommandUtil7.longValue = VectorUtil.calcUtil3_2(4596137283361060277L, -2247015588023384150L, MethodHandles.lookup().lookupClass()).calcLong_10(118926196333341L);
                        ModuleCommandUtil7.listOfObject = new Object[65];
                        ModuleCommandUtil7.listOfString_2 = new String[65];
                        ModuleCommandUtil7.doVoid_915();
                        ModuleCommandUtil7.map = new HashMap<K, V>(13);
                        var11 = ModuleCommandUtil7.longValue ^ 5527143545254L;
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
                        var17_5 = "!cZ\u0014\u00dc\u0003\u008a\u00fa9x\u00c2f\u00f7\u00fb\u0018R(\u00ea\u00a0\u00b8U\u00eb\u0001C\u0093\u00a9\u00048kq\u007f\u0001b%\u0000\u0003\u008a\u00b4q\u0006\u00f5\u0087[\u00ae\u00f9\u0004\u00c9\u008b3\f\u0005\u0099\u00f7\u00ca*I\u00b0\u0010\u0090\u00061\n\u00a4\u0005\u0092\u00dc\u009d\u00a0p\u0097\u00baVq#8\u00d7\u00ea\u0003\u00e3-\u0084\u00a9\u00cf\u0084BJ\u00b4E N\u00c9\u00a8\u00ad\u00fc\u00a5\u00e3|\u0010\u0085,\u00ff\u00c2\u00c20)KH!;5e\u00bd 3\u00cf\u00d3Q\u00d6|\u00d2\u00f2\u00ae\u00c3\u00a0\u00da\u001e\u00dc\u00c2\u00c8E\u00dd8i\u0090-D\u008b\u001c\u00f1\u0086\u00c6\u00ee$\u00cfL\u0012\u00ff{\u0096\u0016\u0001\u001e\u00cc\u0007\u00f2\u00d74\u00adbl\u00a72\u00dcy\u00a1\u00c4eVa>W\u00e9\u00ba\u00c7\u00ad\u00c9\u0098&\u00e7nA\u00f2\u000e\u00c36\u00ba]L(\u0013\u0010<p\u008a\u00f3\u00a7S\u0007\u00af\u00d8e,z\r\u00a4Y\u0081\u00b2-P\u00fe\u00c5\u0092mFx\u00c9\u008a\u000fw\u0016y\u00e7\u009f\u00b1\u001e_\u008c\u009a";
                        var19_6 = "!cZ\u0014\u00dc\u0003\u008a\u00fa9x\u00c2f\u00f7\u00fb\u0018R(\u00ea\u00a0\u00b8U\u00eb\u0001C\u0093\u00a9\u00048kq\u007f\u0001b%\u0000\u0003\u008a\u00b4q\u0006\u00f5\u0087[\u00ae\u00f9\u0004\u00c9\u008b3\f\u0005\u0099\u00f7\u00ca*I\u00b0\u0010\u0090\u00061\n\u00a4\u0005\u0092\u00dc\u009d\u00a0p\u0097\u00baVq#8\u00d7\u00ea\u0003\u00e3-\u0084\u00a9\u00cf\u0084BJ\u00b4E N\u00c9\u00a8\u00ad\u00fc\u00a5\u00e3|\u0010\u0085,\u00ff\u00c2\u00c20)KH!;5e\u00bd 3\u00cf\u00d3Q\u00d6|\u00d2\u00f2\u00ae\u00c3\u00a0\u00da\u001e\u00dc\u00c2\u00c8E\u00dd8i\u0090-D\u008b\u001c\u00f1\u0086\u00c6\u00ee$\u00cfL\u0012\u00ff{\u0096\u0016\u0001\u001e\u00cc\u0007\u00f2\u00d74\u00adbl\u00a72\u00dcy\u00a1\u00c4eVa>W\u00e9\u00ba\u00c7\u00ad\u00c9\u0098&\u00e7nA\u00f2\u000e\u00c36\u00ba]L(\u0013\u0010<p\u008a\u00f3\u00a7S\u0007\u00af\u00d8e,z\r\u00a4Y\u0081\u00b2-P\u00fe\u00c5\u0092mFx\u00c9\u008a\u000fw\u0016y\u00e7\u009f\u00b1\u001e_\u008c\u009a".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = ModuleCommandUtil7.calcString_908(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0084:3D\u00fd\u001b\u00ado\u00f9\u008bg\u00bca\u00c8_\u00afMl\u00a2\u009c\u008a\u00a3\u00c9\\?\u00075j\u00a6\u00a2\u009c@\u00f1>\u00ba\u00ab\u00af@hxQ)\u00b6\u00a7\u00d0UF^\u00f2p+\u000f\u00eb\u00f8\u0017\u00da\u00f1V\u008e\u00f5i@\u00e2\u00aa(\u00b4Z~\u000f\\\u00ad\u00b1\u00c1\u00dd$0\u00181\u00b5\u0080\u0019{\u008f~\u00ae.M\u00ad_Qr\u00d2b\u0005\u00b0\u001f\u008e\u00b8\u00fc\u00b9D\u00cf\u00cfa\u00ee";
                            var19_6 = "\u0084:3D\u00fd\u001b\u00ado\u00f9\u008bg\u00bca\u00c8_\u00afMl\u00a2\u009c\u008a\u00a3\u00c9\\?\u00075j\u00a6\u00a2\u009c@\u00f1>\u00ba\u00ab\u00af@hxQ)\u00b6\u00a7\u00d0UF^\u00f2p+\u000f\u00eb\u00f8\u0017\u00da\u00f1V\u008e\u00f5i@\u00e2\u00aa(\u00b4Z~\u000f\\\u00ad\u00b1\u00c1\u00dd$0\u00181\u00b5\u0080\u0019{\u008f~\u00ae.M\u00ad_Qr\u00d2b\u0005\u00b0\u001f\u008e\u00b8\u00fc\u00b9D\u00cf\u00cfa\u00ee".length();
                            var16_7 = 64;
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
                            var20_3[var18_4++] = ModuleCommandUtil7.calcString_908(var21_9).intern();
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
                ModuleCommandUtil7.listOfString = var20_3;
                ModuleCommandUtil7.listOfString_1 = new String[8];
                ModuleCommandUtil7.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u009b\u0019^\u00d1\u00ca\u0099|I\u009b}\u008f\"\u00abI\u0087mS~\u00dd\u0081\bY\u001d\u0017";
                var5_15 = "\u009b\u0019^\u00d1\u00ca\u0099|I\u009b}\u008f\"\u00abI\u0087mS~\u00dd\u0081\bY\u001d\u0017".length();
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
        ModuleCommandUtil7.listOfLong = var6_12;
        ModuleCommandUtil7.listOfInteger = new Integer[3];
        ModuleCommandUtil7.listOfString_2[6] = "java/lang/Integer";
        ModuleCommandUtil7.listOfString_2[12] = "java/lang/Boolean";
        ModuleCommandUtil7.listOfString_2[18] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_430(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_908(byte[] byArray) {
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

    private static String calcString_909(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2973;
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
            ModuleCommandUtil7.listOfString_1[n2] = ModuleCommandUtil7.calcString_908(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1135(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ModuleCommandUtil7.calcString_909(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1293(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1129(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7777;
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
            ModuleCommandUtil7.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1130(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ModuleCommandUtil7.calcInt_1129(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1294(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1131(long l, long l2) {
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
            case 1 -> 5;
            case 2 -> 15;
            case 3 -> 42;
            case 4 -> 53;
            case 5 -> 0;
            case 6 -> 43;
            case 7 -> 4;
            case 8 -> 8;
            case 9 -> 24;
            case 10 -> 13;
            case 11 -> 63;
            case 12 -> 7;
            case 13 -> 39;
            case 14 -> 44;
            case 15 -> 40;
            case 16 -> 35;
            case 17 -> 16;
            case 18 -> 11;
            case 19 -> 58;
            case 20 -> 32;
            case 21 -> 50;
            case 22 -> 21;
            case 23 -> 23;
            case 24 -> 52;
            case 25 -> 6;
            case 26 -> 22;
            case 27 -> 12;
            case 28 -> 28;
            case 29 -> 49;
            case 30 -> 47;
            case 31 -> 3;
            case 32 -> 51;
            case 33 -> 59;
            case 34 -> 41;
            case 35 -> 56;
            case 36 -> 18;
            case 37 -> 54;
            case 38 -> 37;
            case 39 -> 27;
            case 40 -> 19;
            case 41 -> 31;
            case 42 -> 55;
            case 43 -> 1;
            case 44 -> 30;
            case 45 -> 57;
            case 46 -> 10;
            case 47 -> 60;
            case 48 -> 25;
            case 49 -> 17;
            case 50 -> 9;
            case 51 -> 26;
            case 52 -> 14;
            case 53 -> 62;
            case 54 -> 29;
            case 55 -> 20;
            case 56 -> 38;
            case 57 -> 45;
            case 58 -> 33;
            case 59 -> 46;
            case 60 -> 36;
            case 61 -> 48;
            case 62 -> 34;
            default -> 61;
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
        ModuleCommandUtil7.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_915() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0006\u000fm$\u001cD\u001a\u0015ox\u0006P\n\u0016$i\u0002X\f\u0013~$\u0007\\\u0019\u0011$\u0460";
        objectArray[1] = "s4[\u0012e{o.YN\u007fo\u007f-\u0012_{gy(H\u0012~cl*\u0012\u0089";
        objectArray[2] = "f1\u001c\u0001D\u0007m>\rN9\u001f~9\u0004\u0007";
        objectArray[3] = "04BITk;;S\u00065e00W\\";
        objectArray[4] = "aoQ840}uSd.$mv\u0018u*,ksB8'5g3Ps'1{oS8+*jhZsh\bayCz#";
        objectArray[5] = "&EH09\\-JY\u007f^^8AY4e";
        objectArray[6] = Integer.TYPE;
        ModuleCommandUtil7.listOfString_2[6] = "java/lang/Integer";
        objectArray[7] = "f\u007fmz\u000bnxww5ir\u007fj";
        objectArray[8] = "\u0005%RVb\u0001\u0019?P\nx\u0015\t<\u001b\u001b|\u001d\u000f9AVq\u0004\u0003yS\u001dq\u0000\u001f%PVs\u001b\u0007:T\u0016tZ\u000b%RVR\u0018\u00054^*u\u0012\u000f%P\u0016s\u0011";
        objectArray[9] = ".7\u001a\rkq0?\u0000B\fp!$\r\u0018*v";
        objectArray[10] = "^<\u001aj\u0007VB&\u00186\u001dBR%S'\u0019JT \tj\u001cNA\"S\u02c4";
        objectArray[11] = "\u001bR}\u0018.s\u001bRjD\"|\u0001\u0019jZ\"i\u0006h8\u0004w";
        objectArray[12] = Boolean.TYPE;
        ModuleCommandUtil7.listOfString_2[12] = "java/lang/Boolean";
        objectArray[13] = ";\u0014\u000bmq)'\u000e\t1k=7\rB o51\b\u0018mj1$\nB\u00a2";
        objectArray[14] = "\u0019Q\\;,plqW4=?\r\u007f\\?9ey";
        objectArray[15] = "+{\u000e'c\n5s\u0014h\u001e\u000b3s\u0016!\u0007\u0010(t\u001d4";
        objectArray[16] = "yXYZDFrWH\u0015)BrK|^\u001b_vWL^";
        objectArray[17] = "\u007f\u0004ftZ\u0002c\u001ed(@\u0016s\u001d/9D\u001eu\u0018utA\u001a`\u001a/\u01de";
        objectArray[18] = Void.TYPE;
        ModuleCommandUtil7.listOfString_2[18] = "java/lang/Void";
        objectArray[19] = "\bn'c/i\u0014t%?5}\u0004wn.2n\u00022594p\u00142\r,)t2h)!.";
        objectArray[20] = "\u0015r\rS\u0017T\u0015r\u001a\u000f\u001b[\u000f9\u001a\u0011\u001bN\bHHHK";
        objectArray[21] = "gk4\u0016\b&{q6J\u00122kr}[\u0016:mw'\u0016\u0013>xu}\u0344";
        objectArray[22] = "` f|)h|:d 3|l9/17tj<u|:mf|g7:iz d|8rb?`<?3n f|\u001esl:`</Oj4d >sl7";
        objectArray[23] = "\u0011 ";
        objectArray[24] = "\\\u001e\u0017X%0B\u0016\r\u0017D5B\u0016\u000eWj)";
        objectArray[25] = "\u0001\u0000\u000e8{p\u0001\u0000\u0019dw\u007f\u001bK\u0019zwj\u001c:K.&+";
        objectArray[26] = "\u0011S\f4Td\u0011S\u001bhXk\u000b\u0018\u001bvX~\fiI-\u0000?";
        objectArray[27] = "~A~\u0017\u0010\u001a~AiK\u001c\u0015d\niU\u001c\u0000c{9\fNA";
        objectArray[28] = "\u0019/L\u0007@f\u001d2L\u0016]f^=\u0003\u0001Zz\u00042\u000e\\Am\u001a>\u0001\u0006]!?9\b\u0017M{B\u0012\f\u0006a\u007f\u00155*\u0013]g=:\u0012";
        objectArray[29] = "ne\u0013|X\u0010X@\u0013|OLTO\t7ORTZ\u000eF\u0019\r\u0007\u0018F";
        objectArray[30] = "_g.d-Y_*7eBY\u000fq!l\u0005If/?;9K\u0017h0?.'_g.d-Y_*7eB";
        objectArray[31] = "u<\u0015=2de9R,\u000fpv(G+t\u0014t4E.oyi,\u0011$\u000f";
        objectArray[32] = "u0POoOz(S%\u01bbtu0POoOz(S";
        objectArray[33] = "@lmEzA\u001b `B\u0002\u0128+9}\u001cfNB*`Gr-";
        objectArray[34] = "B4k\u0002GbA:`\u00177u\u00156\u0017\u0011Lb\u001c#*6^\u007f\u0015Jb\u0002E\u007f\u00174bO\\~x";
        objectArray[35] = "]>%\u001a\u0011h[<b\u000elm\u000f!%\u001d+}fy2A\na^/?\u0010\n\u0013]>%\u001a\u0011h[<b\u000el";
        objectArray[36] = "\u0002\u001cjEcF\u001dD,\"0y\nK4\\>\u0006\u001bM*\u0012]\u0014\u000bC.A\"\u0005\r]`\"";
        objectArray[37] = "Z\u000bS\u0012XIIG\u001fV$VO6\t\u0011I1\u000f\u0018W\u0011H@H\u0017S\u0006$\u000bVA\u0016\u0006ULYE\u0001j";
        objectArray[38] = "\u0001\u0007RiL\u0002_\u000f\u0005*+\u0007\u0000\u000e\u000e;|YX]PWJS\u001d]\u0010kI\u0011\u0013\b";
        objectArray[39] = "\u001cJ]lN9LDY6(z@\t[Q\u0014k\u0010\u001dDiBfA\u001d6";
        objectArray[40] = "k\u0016\u0014p\u0004}j\u0003\t5y4VH\t}\u001cw(HDd\u001d\u0018o\u0003\tj\u0016foN\u0010ky";
        objectArray[41] = "5FPr\u0014PwTLq+\u0006fM@\n\u0011\u00031FP{V\f5Q<";
        objectArray[42] = "\"@\u000f\u001c?;w\u0010\f\u0003\u0002\u018cLF\u0014Pd.t\u0010\u0019\u0001d\\";
        objectArray[43] = "S#yo\u001f\u007f\u0003-}5y=\u0003wu,\u0014GRx#4\u000b\u007f\u0004ur4y}\r(i>\b:\u0002,~R";
        objectArray[44] = "<\u000fEkM=l\u0001A1+dgRC&lk\u0001\u0004MlPipCBhG\u0005=T\u001f0Y=kYN0+";
        objectArray[45] = "\u001a,%j\u0010/\t`i.l6\u000e\u0004a\u007f\u0017:\u0013 \u001b\"\u0015jK'j}\u001d0K\\";
        objectArray[46] = "\u0003a\u001eW!l\u0005cYC\\v^f=T8jU\u001a_WmqJ\"\tZ<q8";
        objectArray[47] = "{O\"?.$%M<nIde\u000bF:*&c\u001b7}%\"twzjxzjO,g)z\u0018K,1/n \u001d!`/\u001c";
        objectArray[48] = "f((UMU=d%R5\u04f6\r'zJIFwo:]K9fm}VVPup&B5";
        objectArray[49] = "-%=\u001b(A= z\n\u0015\\%$b\u0000sM&\"d\u0015n1 +hV-T..{S\u0015";
        objectArray[50] = "\u001foQ'@\u007fOaU}&&^3@sZ X^\u0004aJ?\u001dnFsV<\"";
        objectArray[51] = "PXZQ)!C\u0014\u0016\u0015U6RTd\u00136cDD\u0015T9gS(";
        objectArray[52] = "eMtuy\u0006'_hvFV2M^`6J[\u0006a0xM*Yijx6";
        objectArray[53] = "$n\u001ac\u0004bl.\ra{dr\f\u001ee\u001a~zW[m\t}z)[ \u0010|\u0015";
        objectArray[54] = "\u000fu\u0001Y[,\u0000m\u00023\u046f\u0017\u00154\u000bT\u001c{Nx\u0006S";
        objectArray[55] = "bte\u000f0f},#h\u0425Yv0>\u00021by(=";
        objectArray[56] = "Pl\u001e\u0001U\u0014\u000b \u0013\u0006-\u0490;cL\u001eQ\u0007A+\f\tSxP)K\u0002N\u0011C4\u0010\u0016-";
        objectArray[57] = "{+\u0004KlQ.{\u0007TQ\u04fb\u0015-\u001f\u00077D-{\u0012V76";
        objectArray[58] = "'k\u0017.nru>W(\u0014k(}\u0007rxY|<\\),\u000eykVsf6/f\u0007s\u00142/0\u0001g,d\"a\u0001\u0015(dtg\u0015-~i%gg)~?#s_\u007fsn#\u0001";
        objectArray[59] = "\u001d=E\tfy@&\u0011\u0006\u001e\u0217\"k\u001bS#/\u001a;\u0015WyI";
        objectArray[60] = "\u001b\u0001\u001c\u0007w>\u000e\u0019\u0011K\u0012hw^\u0005Dw+\t^H]vDN\u0015\u0005S}:NX\u001cR\u0012";
        objectArray[61] = "lZ@\u0012T'<TDH2t6\rWFSy*k\u0011L\bd=\u001aVC\fsQ[R\u0012\fd \u0004ZH\f\u001f";
        objectArray[62] = " \u0001\nb+5`B\b#\u0015&~\u0011\u00124Bq'BNX*5cFH%jva\u0007";
        objectArray[63] = "t\u0016\u001b/H\u0019t[\u0002.'\t*\u001e\f#[gt\u0016\u001b/H\u0019t[\u0002.'\u000erZ\u0007*\u001e]7\u0003SJ\u001e\u0015?\u0001\u00064\u001eX&\u0000i";
        Object[] objectArray2 = objectArray;
        objectArray[64] = "\u000e\u0017Rx@5\u001d\u0012V:9'\u000b\u0002ioSr\u0000\u0000\rjR)\u000en\u0000|\u00023\u001e\u0015\u0013y\u0006qg";
    }

    private static Class calcClass_817(long l, long l2) {
        Class<?> clazz = null;
        int n = ModuleCommandUtil7.calcInt_1131(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ModuleCommandUtil7.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2451(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2452(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2453(long l, long l2) {
        int n = ModuleCommandUtil7.calcInt_1131(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommandUtil7.calcClass_817(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommandUtil7.calcClass_817(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommandUtil7.calcField_2451(clazz3, string2, clazz2)) != null) {
                    ModuleCommandUtil7.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommandUtil7.calcField_2452(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommandUtil7.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommandUtil7.calcClass_817(259760634303541L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2451(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2452(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2453(long l, long l2) {
        int n = ModuleCommandUtil7.calcInt_1131(l, l2);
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
                clazz3 = ModuleCommandUtil7.calcClass_817(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCommandUtil7.calcClass_817(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommandUtil7.calcMethod_2451(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommandUtil7.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommandUtil7.calcClass_817(259760634303541L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommandUtil7.calcMethod_2452(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommandUtil7.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommandUtil7.calcClass_817(259760634303541L, 0L);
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

    private static MethodHandle calcMethodHandle_817(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == '\u00d5' || c == 'S' || c == 'X') {
                field = ModuleCommandUtil7.calcField_2453(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'S' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ModuleCommandUtil7.calcMethod_2453(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1136(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ModuleCommandUtil7.calcMethodHandle_817(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1295(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommandUtil7.class, "calcObject_1135", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModuleCommandUtil7.class, "calcInt_1130", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ModuleCommandUtil7.class, "calcObject_1136", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

