/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.common.collect.Lists;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.client.Minecraft;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BlockTweaks
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private int intValue;
    private boolean boolValue;
    private final List<Item> list;
    public static BlockTweaks blockTweaks;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventPacketSend(EventPacket$Send object) {
        BlockTweaks blockTweaks = object2;
        Object object2 = object;
        object = blockTweaks;
    }

    public BlockTweaks() {
        long l = longValue ^ 0x25B9C9A2ABD3L;
        long cfr_ignored_0 = 0x62F0212EE9984530L ^ l;
        long cfr_ignored_1 = 0x209EDEABA17173E5L ^ l;
        long cfr_ignored_2 = 0x41970C04E4456D81L ^ l;
        super("BlockTweaks", "Tweaks for block related actions", ModuleCategory.WORLD);
        BlockTweaks blockTweaks = this;
        long cfr_ignored_3 = 0x28B5D23D80382154L ^ l;
        long cfr_ignored_4 = 0x369E825D6CAAF8B4L ^ l;
        this.booleanSetting = new BooleanSetting("Abort", "Allows you to stop and continue mining at the same break progress", (2 ^ 3) != 0);
        Object[] objectArray = new Item[12];
        objectArray[3 >> 2] = net.minecraft.world.item.Items.FLINT_AND_STEEL;
        objectArray[4 ^ 5] = net.minecraft.world.item.Items.END_CRYSTAL;
        objectArray[2] = net.minecraft.world.item.Items.OAK_DOOR;
        objectArray[3] = net.minecraft.world.item.Items.DARK_OAK_DOOR;
        objectArray[4] = net.minecraft.world.item.Items.ACACIA_DOOR;
        objectArray[5] = net.minecraft.world.item.Items.IRON_DOOR;
        long cfr_ignored_5 = 0x1313B50EDC2D7ACFL ^ l;
        objectArray[6] = net.minecraft.world.item.Items.BIRCH_DOOR;
        long cfr_ignored_6 = 0x3FA7EA593666A304L ^ l;
        objectArray[7] = net.minecraft.world.item.Items.JUNGLE_DOOR;
        long cfr_ignored_7 = 0x276D5B3898387FE9L ^ l;
        objectArray[8] = net.minecraft.world.item.Items.SPRUCE_DOOR;
        long cfr_ignored_8 = 0x25A63DFA4C43F02BL ^ l;
        objectArray[9] = net.minecraft.world.item.Items.REDSTONE;
        long cfr_ignored_9 = 0x2FAF9695BFFB2A3EL ^ l;
        objectArray[10] = net.minecraft.world.item.Items.REPEATER;
        long cfr_ignored_10 = 0x9C1B1AC469A0FCFL ^ l;
        objectArray[11] = net.minecraft.world.item.Items.COMPARATOR;
        this.list = Lists.newArrayList((Object[])objectArray);
        BlockTweaks blockTweaks2 = this;
        this.boolValue = 3 ^ 3;
        blockTweaks2.intValue = -1;
        BlockTweaks.blockTweaks = blockTweaks2;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.booleanSetting;
        blockTweaks2.registerSettings(settingArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isEnabled_1597() {
        long l = longValue ^ 0x1AF3422CCFF3L;
        String[] stringArray = FastBreak.getStringArray_12();
        boolean bl = this.isToggled();
        if (stringArray == null) return bl;
        if (!bl) return false;
        bl = (Boolean)this.booleanSetting.getValue();
        if (stringArray == null) return bl;
        if (!bl) return false;
        bl = this.boolValue;
        if (stringArray == null) return bl;
        if (bl) return false;
        return 3 >> 1;
    }

    @Subscribe(stage=Stage.PRE)
    private void setEventUpdate_2(EventUpdate object) {
        block11: {
            block12: {
                Object object2;
                int n;
                int n2;
                block10: {
                    String[] stringArray;
                    block9: {
                        block7: {
                            block8: {
                                long l = longValue ^ 0x2594149F443EL;
                                stringArray = FastBreak.getStringArray_12();
                                BlockTweaks blockTweaks = object3;
                                Object object3 = object;
                                object = blockTweaks;
                                if (stringArray == null) break block7;
                                Minecraft class_3102 = Globals.Minecraft;
                                if (class_3102.level == null) break block8;
                                Minecraft MonsterRoomFeature = Globals.Minecraft;
                                if (MonsterRoomFeature.player != null) break block9;
                            }
                            ((BlockTweaks)object).boolValue = 3 >> 2;
                            ((BlockTweaks)object).intValue = -1;
                        }
                        return;
                    }
                    n2 = ((BlockTweaks)object).intValue;
                    n = InventoryUtils.getSelectedHotbarSlot();
                    if (stringArray == null) break block10;
                    if (n2 == n) break block11;
                    object2 = object;
                    if (stringArray == null) break block12;
                    n2 = ((BlockTweaks)object2).intValue;
                    n = -1;
                }
                if (n2 != n) {
                    Object object4 = object;
                    ((BlockTweaks)object4).boolValue = 3 >> 1;
                    Globals.Minecraft.gameMode.method_2925();
                    ((BlockTweaks)object4).boolValue = 3 & 4;
                }
                object2 = object;
            }
            ((BlockTweaks)object2).intValue = InventoryUtils.getSelectedHotbarSlot();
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
                        BlockTweaks.longValue = VectorUtil.calcUtil3_2(7916206395787521072L, -6915404176820203656L, MethodHandles.lookup().lookupClass()).calcLong_10(140771112885489L);
                        BlockTweaks.listOfObject = new Object[62];
                        BlockTweaks.listOfString_2 = new String[62];
                        BlockTweaks.doVoid_766();
                        BlockTweaks.map = new HashMap<K, V>(13);
                        var11 = BlockTweaks.longValue ^ 78102064174959L;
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
                        var20_3 = new String[4];
                        var18_4 = 0;
                        var17_5 = "+p_\u008a#\u007f\u00f3P\u00f1\u00e2t\u00ec/S\u00ea\u00f6\u00beWk\b\u009c\u00cf\u00e9\u00ae\u0005#\u00c0\u00abd\u00a0]\u00bb\u0010m\u001d\u00ccax2\u001bR\u0099q\u001b\u0018a5t\u00c9";
                        var19_6 = "+p_\u008a#\u007f\u00f3P\u00f1\u00e2t\u00ec/S\u00ea\u00f6\u00beWk\b\u009c\u00cf\u00e9\u00ae\u0005#\u00c0\u00abd\u00a0]\u00bb\u0010m\u001d\u00ccax2\u001bR\u0099q\u001b\u0018a5t\u00c9".length();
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
                            var20_3[var18_4++] = BlockTweaks.calcString_714(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "_fX\u0083\u009f\u00d2F\r\u0012\u00f2\u0096\u00ce^'\u00f7\u00f2&\u00c8\u0013kp\u0005)\u00adJ~\u009d\u00f2\u0004\u00ab\u00f5\u00c2/TDm=\u0085#O\u00f8\u00e1=(0\u00fe=\u00f5r:x\u00be\u0080\u00ae\u0019\u0012T-\u00d4\u00d4\u009a\u0089\u0083\u00fap\u00b1\u00f6Z\u00c6\u00bb\u0081\u00ae\u00e3\u00e3\u00a3\f`\u0083\u00a5\\\u00a1b\u00edE4\u00a18\u00eb\u00c5)\u00a83\u001a\u00fd\u00bf\u00f9\u008acB-\u00ba#\u0094\u00d5i\u00a7\u0084\u00c8\u00c6\u001d9\u0097IC<0\u00d2#^Y=\u00b6\u00bbm\u00f6{\u00c2\u008cA\u0098;\u00b1\u0084{\u0081\u00ea\u000f\u0091\u0010\u00b64\u00a3\u0080K\u00c7\u00b6C\u00967\u00a2\u00eb\u00e2*\u00c9nM\u00e2\"%\u008b\b\u00d1\u0092\u00ce\u0086\u00c8\u00f6\u0088\u000fg3\u00bc\u00ab\fJU\u008b";
                            var19_6 = "_fX\u0083\u009f\u00d2F\r\u0012\u00f2\u0096\u00ce^'\u00f7\u00f2&\u00c8\u0013kp\u0005)\u00adJ~\u009d\u00f2\u0004\u00ab\u00f5\u00c2/TDm=\u0085#O\u00f8\u00e1=(0\u00fe=\u00f5r:x\u00be\u0080\u00ae\u0019\u0012T-\u00d4\u00d4\u009a\u0089\u0083\u00fap\u00b1\u00f6Z\u00c6\u00bb\u0081\u00ae\u00e3\u00e3\u00a3\f`\u0083\u00a5\\\u00a1b\u00edE4\u00a18\u00eb\u00c5)\u00a83\u001a\u00fd\u00bf\u00f9\u008acB-\u00ba#\u0094\u00d5i\u00a7\u0084\u00c8\u00c6\u001d9\u0097IC<0\u00d2#^Y=\u00b6\u00bbm\u00f6{\u00c2\u008cA\u0098;\u00b1\u0084{\u0081\u00ea\u000f\u0091\u0010\u00b64\u00a3\u0080K\u00c7\u00b6C\u00967\u00a2\u00eb\u00e2*\u00c9nM\u00e2\"%\u008b\b\u00d1\u0092\u00ce\u0086\u00c8\u00f6\u0088\u000fg3\u00bc\u00ab\fJU\u008b".length();
                            var16_7 = 64;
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
                            var20_3[var18_4++] = BlockTweaks.calcString_714(var21_9).intern();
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
                BlockTweaks.listOfString = var20_3;
                BlockTweaks.listOfString_1 = new String[4];
                BlockTweaks.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = "\u00cc\u00a8\u00a0<tG\u00136h\u0015\u0085\u008bD\u00f7\u008dt\u00a8H\u00a7 \n\u00bdm\u001d\u00b9a\u001f/4\u00e1#\u00b1Cs\u00bb\u008d+\u0097u\u00ec";
                var5_15 = "\u00cc\u00a8\u00a0<tG\u00136h\u0015\u0085\u008bD\u00f7\u008dt\u00a8H\u00a7 \n\u00bdm\u001d\u00b9a\u001f/4\u00e1#\u00b1Cs\u00bb\u008d+\u0097u\u00ec".length();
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
                    var4_14 = "2\u0016d\u009dvT\u00eb\u00a2\u00a8\u0018Xu\u0005\u00b4\u00fb\t";
                    var5_15 = "2\u0016d\u009dvT\u00eb\u00a2\u00a8\u0018Xu\u0005\u00b4\u00fb\t".length();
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
        BlockTweaks.listOfLong = var6_12;
        BlockTweaks.listOfInteger = new Integer[7];
        BlockTweaks.listOfString_2[5] = "java/lang/Boolean";
        BlockTweaks.listOfString_2[13] = "java/lang/Integer";
        BlockTweaks.listOfString_2[16] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_362(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_714(byte[] byArray) {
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

    private static String calcString_715(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xFE2;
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
            BlockTweaks.listOfString_1[n2] = BlockTweaks.calcString_714(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_929(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BlockTweaks.calcString_715(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1052(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_926(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x44E3;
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
            BlockTweaks.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_927(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BlockTweaks.calcInt_926(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1053(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_928(long l, long l2) {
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
            case 0 -> 44;
            case 1 -> 13;
            case 2 -> 21;
            case 3 -> 9;
            case 4 -> 53;
            case 5 -> 18;
            case 6 -> 50;
            case 7 -> 51;
            case 8 -> 17;
            case 9 -> 12;
            case 10 -> 11;
            case 11 -> 39;
            case 12 -> 52;
            case 13 -> 38;
            case 14 -> 35;
            case 15 -> 59;
            case 16 -> 10;
            case 17 -> 33;
            case 18 -> 4;
            case 19 -> 45;
            case 20 -> 3;
            case 21 -> 49;
            case 22 -> 47;
            case 23 -> 1;
            case 24 -> 42;
            case 25 -> 41;
            case 26 -> 30;
            case 27 -> 15;
            case 28 -> 16;
            case 29 -> 25;
            case 30 -> 28;
            case 31 -> 55;
            case 32 -> 60;
            case 33 -> 19;
            case 34 -> 43;
            case 35 -> 20;
            case 36 -> 6;
            case 37 -> 37;
            case 38 -> 14;
            case 39 -> 63;
            case 40 -> 2;
            case 41 -> 22;
            case 42 -> 36;
            case 43 -> 0;
            case 44 -> 27;
            case 45 -> 29;
            case 46 -> 56;
            case 47 -> 24;
            case 48 -> 31;
            case 49 -> 57;
            case 50 -> 40;
            case 51 -> 62;
            case 52 -> 5;
            case 53 -> 7;
            case 54 -> 34;
            case 55 -> 23;
            case 56 -> 8;
            case 57 -> 48;
            case 58 -> 58;
            case 59 -> 54;
            case 60 -> 46;
            case 61 -> 32;
            case 62 -> 61;
            default -> 26;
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
        BlockTweaks.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_766() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ")R?\f%P5H=P?D%KvA;L#N,\f>H6Lv\u01b2";
        objectArray[1] = "hfdFEd\u001dFoIT+`^|N]b\b";
        objectArray[2] = "\u001c$5XxX\u0000>7\u0004bL\u0010=|\u0015e_\u0016x!\u0013~Y\u001a85XYH\u0007\";\u0018m";
        objectArray[3] = "k\n\u001d~*p`\u0005\f1K~k\u000e\bk";
        objectArray[4] = "\u0004\u001b\u0015;\u0006\u0015\u000f\u0014\u0004tj\u0016\u0001\u0016\u0006;F";
        objectArray[5] = Boolean.TYPE;
        BlockTweaks.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "h\"\rKb\"t8\u000f\u0017x6d;D\u0006|>b>\u001eKq'n~\f\u0000q#r\"\u000fK}8c%\u0006\u0000>\u0003h7\r\tu6e<\u000f(\u007f3r<\u000f";
        objectArray[7] = "\u00044H\u000fW.\u0018.JSM:\b-\u0001BI2\u000e([\u000fL6\u001b*\u0001\u03b4";
        objectArray[8] = "\u001bT,]'m\u0007N.\u0001=y\u0017Me\u0010:j\u0011\b8\u0016!l\u001dH,]\u0017w\u001bJ.\u0012;K\u0011R?\u001a;\u007f";
        objectArray[9] = "GU26qtGU%j}{]\u001e%t}nZow--";
        objectArray[10] = "M\u001e]Sw\u001fM\u001eJ\u000f{\u0010WUJ\u0011{\u0005P$\u001aL*";
        objectArray[11] = "KXM,:eKXZp6jQ\u0013Zn6\u007fVb\u000e6a";
        objectArray[12] = "rI9d-MnS;87Y~Pp)3QxU*d>Ht\u0015+>6Tn\u0015\u0017$)]sO18&miR29";
        objectArray[13] = Integer.TYPE;
        BlockTweaks.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = "kuX\u001d&kkuOA*dq>O_*qvO\u001a\u0000}";
        objectArray[15] = "\u001cjE\u0000Z\u0015\u001cjR\\V\u001a\u0006!RBV\u000f\u0001P\u0007\u001d\u000f";
        objectArray[16] = Void.TYPE;
        BlockTweaks.listOfString_2[16] = "java/lang/Void";
        objectArray[17] = "j0\u007f\u0001\u0000?v*}]\u001a+f)6L\u001e#`,l\u0001\u0013:ll_C\u001d(d.k";
        objectArray[18] = "\\\u0017\t~\u0005_\\\u0017\u001e\"\tPF\\\u001e<\tEA-LhX\u0004";
        objectArray[19] = "\u0018\"2t*8\u0018\"%(&7\u0002i%6&\"\u0005\u0018wm~c";
        objectArray[20] = "\u0004mQ@\"Q\beP\u000bk]\boQ\u0001+\u0010\u0004mP\u0002 ]\u0013,p\u00076J\u0014";
        objectArray[21] = "Zl\u0019\u001f\tM/L\u0012\u0010\u0018\u0002NB\u0019\u001b\u001cX:";
        objectArray[22] = "<~N\u0011Ge\"vT^(b$~A<\u0000c\"";
        objectArray[23] = "\n\u0019dZz#\u0016\u0003f\u0006`7\u0006\u0000-\u0017d?\u0000\u0005wZa;\u0015\u0007-\u0006m8\u0001\u000eqZ\u0529";
        objectArray[24] = "\u0007K`[\u0001X\fDq\u0014|@\u001fCx]";
        objectArray[25] = "Su]Z&*Oo_\u0006<>_l\u0014\u001786YiNZ5/U)\\\u00115+Iu_Z90XrV\u0011z\u0012ScO\u00181\u001c]s_\u0013;-E";
        objectArray[26] = "\r5Y7mm\u0011/[kwy\u0001,\u0010zpj\u0007i\\pq|L\u0005Ww{U\u0003)_~zj &M|";
        objectArray[27] = "\u0005+<\u0004\u001ea\u00191>X\u0004u\t2uI\u0000}\u000f7/\u0004\rd\u0003w=O\r`\u001f+>\u0004\u0001{\u000e,7OBY\u0005=.F\t";
        objectArray[28] = "U'XWXz|\u001eDMZ&f\nTN\u00117a\u0019R\u000bL1z\u001f^KXz]\u000eCQV:iP";
        objectArray[29] = "Dot!HI\b908,\u04aayhqxJK\u001f$'<S";
        objectArray[30] = "2]Ika?=XOxQj8QGy\u00064i\u0001\u001c\u0015=niY]%jy#N";
        objectArray[31] = "pW%\u0018Qh%V%E!lpI\u000b\u000e[clr#\u000f]\npNxJS1zM:\u0010!d\u007f]y\f\u0018vvI?t";
        objectArray[32] = "hr.X^\u0013)'-\u001ff\u0006<j\u0014M\u0002\u0014<\u0016pB\u0007Q+f0\u001e\t\u0012Q";
        objectArray[33] = "C.W\u0015P\u0004\u0017=\r\u0010;\u0000\u001d(\u000e\u0007lWC\u007fVk\u0004\u001fExPVI\u0015\u0016#";
        objectArray[34] = "s\u0004<;:\u0000qWk6]\u0193\u001cY3a<\u0012vIo!,\u007f|\u00061=0\u0015lZq-]";
        objectArray[35] = "v\b\u001cX\u0001!\"\u001bF]j%(\u000eEJ=rv]\u0018&[2q\b\\L\u000f\"6\u001e";
        objectArray[36] = "3\u001e\u0011Ng%g\rKK\f!m\u0018H\\[v2E\u00130e/h\u0018CTaq|\n";
        objectArray[37] = "y8W3P9v=Q `ls4Y!72,`\fM\fh\"<C}[\u007fh+";
        objectArray[38] = "\u0015\b?zfvU\u00049z\\{I\u0001=h5wp\u000f=x1\u0011\u0015\u001f:t'+\u0016W%=\\";
        objectArray[39] = "D$ApDWCs\u0013w8\u0004%)N'YEO9\u0012gI(EvL{UBU*\fk8";
        objectArray[40] = "H\u0010_K0:Q\b\u001cL\u000b*D\u000eLVw=S:@Qw1O\u000eV-i+RZVGp4C]-Gh7Q\u000eIJzn\u0014a";
        objectArray[41] = "r\u000e\u0015tX(>XQm<\u048aO\u0005FwEw=VAtX";
        objectArray[42] = "\u0002\u0019iC%U\r\u001coP\u0015\u0000\b\u0015gQB^PI2=y\u0004Y\u001d}\r.\u0013\u0013\n";
        objectArray[43] = "Rez\n\u0019G\u001e3>\u0013}\u00cbob:WA^\u0015=t\u0016\u0011";
        objectArray[44] = "0`\n\u0004bT|6N\u001d\u0006[\rdO\u001dhSf7\bS~23 J\fgY`g\u0004\u001a\u0006";
        objectArray[45] = "9Y%\u0005\u0015=6\\#\u0016%h3U+\u0017r6l\tv{Ilb]1K\u001e{(J";
        objectArray[46] = "\f\u001b\u001au($\u0003\u001e\u001cf\u0018q\u0006\u0017\u0014gO/ZKL\u000btuW\u001f\u000e;#b\u001d\b";
        objectArray[47] = "X&eFtb\u0014p!_\u0010\u0415e'#Ca\u007f_$k\\(";
        objectArray[48] = "F7\u001b\u000b.$I2\u001d\u0018\u001eqL;\u0015\u0019I/\u0016nHuru\u001d3\u000fE%bW$";
        objectArray[49] = "\u000eC\"=eh\u0001F$.U=\u0004O,/\u0002cZ\u0018uC99UG6sn.\u001fP";
        objectArray[50] = "\u0014F\u001e\u001a\u0004B^KG%\u02d3!VB\u0006\u0014VN\u0015J\u0007%";
        objectArray[51] = "-t\u0000\u001e%dmx\u0006\u001e\u001f}\u007f~\u001b\fXm\u0016!\u001f\u0002nx,\"W\u001d'\u0003-t\u0000\u001e%dmx\u0006\u001e\u001f";
        objectArray[52] = "9@\u0002vQ\u0016q@B-!\u0001dB`#E\u0003bBV\"a\tuTR4z\nnB;\u007fM\u000bp\u0007I,J\bm>";
        objectArray[53] = "zH\u0017eX\fuM\u0011vhYpD\u0019w?\u0007!\u0019A\u001b\u0004]!L\u0003+SJk[";
        objectArray[54] = "1D>1Ol>A8\"\u007f9;H0#(gg\u001ckO\u0013=j@*\u007fD* W";
        objectArray[55] = "6\u001fC\tvU9\u001aE\u001aF\u0000<\u0013M\u001b\u0011^aE\u0019w*\u0004m\u001bWG}\u0013'\f";
        objectArray[56] = "\nS~\u0016\r \u0005Vx\u0005=u\u0000_p\u0004j+X\f)hQqQWjX\u0006f\u001b@";
        objectArray[57] = "a\u000eBx;(n\u000bDk\u000b}k\u0002Lj\\#5R\u0018\u0006gy:\nV60np\u001d";
        objectArray[58] = "\u0017\u000b#`\u001a\u0004\u001aH2**#0.\u0018\u001d*\u001c\b\u000bmaR\u0011K\u001a'";
        objectArray[59] = "?VOp_Do[\u0011x?Jxk\u0019&POn[~rFHrLDq\u000eW;7";
        objectArray[60] = "D\u001fe>~<\u0010\u000f\"(\u00033\u0018\u001a=2o\u0001OWgh\u0003<\u0016\u0001%:g1\u0004X`U";
        Object[] objectArray2 = objectArray;
        objectArray[61] = "rftJ|4g\"5Z\u00114s\u001d{J,/sw/Yv*";
    }

    private static Class calcClass_678(long l, long l2) {
        Class<?> clazz = null;
        int n = BlockTweaks.calcInt_928(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BlockTweaks.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2034(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2035(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2036(long l, long l2) {
        int n = BlockTweaks.calcInt_928(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BlockTweaks.calcClass_678(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BlockTweaks.calcClass_678(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BlockTweaks.calcField_2034(clazz3, string2, clazz2)) != null) {
                    BlockTweaks.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BlockTweaks.calcField_2035(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BlockTweaks.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BlockTweaks.calcClass_678(269417685439036L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2034(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2035(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2036(long l, long l2) {
        int n = BlockTweaks.calcInt_928(l, l2);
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
                clazz3 = BlockTweaks.calcClass_678(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BlockTweaks.calcClass_678(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BlockTweaks.calcMethod_2034(clazz, string, clazz2, n2, classArray2)) != null) {
                        BlockTweaks.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BlockTweaks.calcClass_678(269417685439036L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BlockTweaks.calcMethod_2035(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BlockTweaks.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BlockTweaks.calcClass_678(269417685439036L, 0L);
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

    private static MethodHandle calcMethodHandle_678(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cc' || c == '\u00a5' || c == '\u00c3' || c == 'B') {
                field = BlockTweaks.calcField_2036(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BlockTweaks.calcMethod_2036(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_930(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BlockTweaks.calcMethodHandle_678(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1054(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BlockTweaks.class, "calcObject_929", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BlockTweaks.class, "calcInt_927", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BlockTweaks.class, "calcObject_930", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

