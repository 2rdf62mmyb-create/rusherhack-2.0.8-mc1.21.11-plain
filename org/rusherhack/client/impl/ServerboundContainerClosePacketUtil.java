/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.StringBufferUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ServerboundContainerClosePacketUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    public final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    public static ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil;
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
    @Subscribe
    private void setEventPacketSend(EventPacket$Send var1_1) {
        block34: {
            block33: {
                block29: {
                    block30: {
                        block32: {
                            block31: {
                                var2_2 = ServerboundContainerClosePacketUtil.longValue ^ 1750441486963L;
                                var4_3 = AutoEat.getInt_73();
                                var5_4 = this;
                                var6_5 = var1_1.getPacket();
                                v0 = var6_5 instanceof ServerboundContainerClosePacket;
                                if (var4_3 != 0) break block29;
                                if (v0 == 0) break block30;
                                v0 = ((ServerboundContainerClosePacket)var6_5).method_36168();
                                if (var4_3 != 0) break block31;
                                if (v0 == 0) break block32;
                                v0 = (int)((Boolean)var5_4.booleanSetting_2.getValue()).booleanValue();
                            }
                            if (var4_3 != 0) break block29;
                            if (v0 == 0) break block30;
                        }
                        var1_1.setCancelled((boolean)(3 & 5));
                        return;
                    }
                    v1 = var6_5 = var1_1.getPacket();
                    if (var4_3 != 0) break block33;
                    v0 = v1 instanceof ServerboundContainerClickPacket;
                }
                if (v0 == 0) break block34;
                v1 = var6_5;
            }
            this = (ServerboundContainerClickPacket)v1;
            v2 = this.containerId();
            if (var4_3 == 0) {
                if (v2 != 0) {
                    return;
                }
                v2 = StringBufferUtil2.CONST_1093[this.clickType().ordinal()];
            }
            switch (v2) {
                case 1: {
                    v3 = ((Boolean)var5_4.booleanSetting.getValue()).booleanValue();
                    if (var4_3 != 0) ** GOTO lbl40
                    if (v3 == 0) ** GOTO lbl57
                    v3 = this.slotNum();
lbl40:
                    // 2 sources

                    8000982171625217776L ^ var2_2;
                    v4 = 9;
                    if (var4_3 != 0) ** GOTO lbl55
                    if (v3 < v4) ** GOTO lbl57
                    v3 = this.slotNum();
                    4637285079548209237L ^ var2_2;
                    v4 = 45;
lbl55:
                    // 2 sources

                    if (var4_3 != 0) ** GOTO lbl62
                    if (v3 < v4) ** GOTO lbl58
lbl57:
                    // 3 sources

                    return;
lbl58:
                    // 1 sources

                    v3 = -1;
                    v4 = 1;
lbl62:
                    // 2 sources

                    var6_6 = v3;
                    v5 = var7_8 = 2 ^ 3;
                    while (true) {
                        if (v5 >= 5) break;
                        var8_10 = Globals.Minecraft;
                        var11_11 = var8_10.player;
                        var14_12 = ((Player)var11_11).inventoryMenu.method_7611(var7_8);
                        var17_9 = var14_12.method_7677();
                        v6 = (int)var17_9.method_7960();
                        if (var4_3 != 0) ** GOTO lbl85
                        if (var4_3 != 0) continue;
                        if (v6 == 0) ** GOTO lbl80
                        v6 = var6_6 = var7_8;
                        ** GOTO lbl85
lbl80:
                        // 1 sources

                        v5 = ++var7_8;
                    }
                    v6 = var6_6;
lbl85:
                    // 3 sources

                    if (v6 == -1) {
                        return;
                    }
                    var20_13 = Globals.Minecraft;
                    var23_14 = var20_13.player;
                    var26_15 = ((Player)var23_14).inventoryMenu.method_7611((int)this.slotNum());
                    var29_16 = var26_15.method_7677();
                    v7 = ItemUtils.isArmor(var29_16);
                    if (var4_3 == 0) {
                        if (v7 != 0) {
                            return;
                        }
                        var1_1.setCancelled(5 >> 2);
                        v7 = var6_6;
                    }
                    InventoryUtils.swapSlots(v7, InventoryUtils.invToHotbarSlot(this.slotNum()));
                    return;
                }
                case 2: {
                    v8 = ((Boolean)var5_4.booleanSetting_1.getValue()).booleanValue();
                    if (var4_3 != 0) ** GOTO lbl104
                    if (v8 == 0) ** GOTO lbl118
                    v8 = this.slotNum();
lbl104:
                    // 2 sources

                    v9 = 5;
                    if (var4_3 != 0) ** GOTO lbl117
                    if (v8 < v9) ** GOTO lbl118
                    v8 = this.slotNum();
                    if (var4_3 != 0) ** GOTO lbl120
                    3587920915176185699L ^ var2_2;
                    v9 = 9;
lbl117:
                    // 2 sources

                    if (v8 < v9) ** GOTO lbl119
lbl118:
                    // 3 sources

                    return;
lbl119:
                    // 1 sources

                    v8 = (int)var5_4.calcBool_149(this.slotNum());
lbl120:
                    // 2 sources

                    if (var4_3 == 0) {
                        if (v8 != 0) {
                            return;
                        }
                        v10 = 3 >> 1;
                        v8 = InventoryUtils.findItem((Predicate<ItemStack>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, method_7960(), (Lnet/minecraft/ItemStack;)Z)(), v10, v10);
                    }
                    v11 = var6_7 = v8;
                    v12 = -1;
                    if (var4_3 == 0) {
                        if (v11 == v12) {
                            return;
                        }
                        var1_1.setCancelled(3 >> 1);
                        InventoryUtils.clickSlot(var6_7, 5 >> 3);
                        v11 = var6_7;
                        v12 = InventoryUtils.invToHotbarSlot(this.slotNum());
                    }
                    InventoryUtils.swapSlots(v11, v12);
                    return;
                }
                case 3: {
                    v13 = ((Boolean)var5_4.booleanSetting_1.getValue()).booleanValue();
                    if (var4_3 != 0) ** GOTO lbl147
                    if (v13 == 0) ** GOTO lbl161
                    v13 = this.slotNum();
lbl147:
                    // 2 sources

                    v14 = 5;
                    if (var4_3 != 0) ** GOTO lbl160
                    if (v13 < v14) ** GOTO lbl161
                    v13 = this.slotNum();
                    if (var4_3 != 0) ** GOTO lbl163
                    3587920915176185699L ^ var2_2;
                    v14 = 9;
lbl160:
                    // 2 sources

                    if (v13 < v14) ** GOTO lbl162
lbl161:
                    // 3 sources

                    return;
lbl162:
                    // 1 sources

                    v13 = (int)var5_4.calcBool_149(this.slotNum());
lbl163:
                    // 2 sources

                    if (var4_3 == 0) {
                        if (v13 != 0) {
                            return;
                        }
                        var1_1.setCancelled(5 >> 2);
                        v13 = InventoryUtils.hotbarToInvSlot(this.buttonNum());
                    }
                    InventoryUtils.swapSlots(v13, InventoryUtils.invToHotbarSlot(this.slotNum()));
                }
            }
        }
    }

    public ServerboundContainerClosePacketUtil() {
        long l = longValue ^ 0x2BDC74ED42F7L;
        ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil = this;
        long cfr_ignored_0 = 0x188B3DFCB87D421DL ^ l;
        long cfr_ignored_1 = 0x409DFF6FC5B29DF5L ^ l;
        super("XCarry", "Hold items in your crafting table slots", ModuleCategory.PLAYER);
        ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil2 = this;
        long cfr_ignored_2 = 0x62B95B1D0B7B228AL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Cancel", (3 ^ 3) != 0);
        ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil3 = this;
        long cfr_ignored_3 = 0x6E0BF1049128C732L ^ l;
        serverboundContainerClosePacketUtil2.booleanSetting = new BooleanSetting("ShiftClick", 3 >> 2);
        ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil4 = this;
        long cfr_ignored_4 = 0x7CEA986C98AB139AL ^ l;
        serverboundContainerClosePacketUtil.booleanSetting_1 = new BooleanSetting("ArmorSlots", 3 >> 2);
        ServerboundContainerClosePacketUtil.serverboundContainerClosePacketUtil = serverboundContainerClosePacketUtil;
        Setting[] settingArray = new Setting[3];
        settingArray[2 & 5] = this.booleanSetting_2;
        settingArray[4 ^ 5] = this.booleanSetting;
        settingArray[2] = this.booleanSetting_1;
        serverboundContainerClosePacketUtil.registerSettings(settingArray);
    }

    private boolean calcBool_149(int n) {
        int n2;
        block4: {
            block5: {
                boolean bl;
                block2: {
                    block3: {
                        long l = longValue ^ 0xE12303A2680L;
                        int n3 = AutoEat.getInt_74();
                        ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil = serverboundContainerClosePacketUtil2;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        Slot class_17352 = ((Player)class_7462).inventoryMenu.method_7611(n);
                        ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil2 = class_17352.method_7677();
                        ItemStack class_17992 = serverboundContainerClosePacketUtil2;
                        bl = class_17992.method_7960();
                        if (n3 == 0) break block2;
                        if (bl) break block3;
                        n2 = n;
                        if (n3 == 0) break block4;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil3 = serverboundContainerClosePacketUtil2;
                        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                        if (InventoryUtils.getEquipmentSlot(n2) != ((LivingEntity)ChatTypeDecoration).method_32326((ItemStack)serverboundContainerClosePacketUtil3)) break block5;
                    }
                    bl = true;
                }
                return bl;
            }
            n2 = 0;
        }
        return n2 != 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ServerboundContainerClosePacketUtil.longValue = VectorUtil.calcUtil3_2(-3763735819008127527L, -6815319628408017607L, MethodHandles.lookup().lookupClass()).calcLong_10(20630291688217L);
                        ServerboundContainerClosePacketUtil.listOfObject = new Object[72];
                        ServerboundContainerClosePacketUtil.listOfString_2 = new String[72];
                        ServerboundContainerClosePacketUtil.doVoid_1040();
                        ServerboundContainerClosePacketUtil.map = new HashMap<K, V>(13);
                        var11 = ServerboundContainerClosePacketUtil.longValue ^ 89526726958195L;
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
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "\u00995\u00e2o\u00fa\u00ef\u00ea\u009f*h\u0099]\u007fO\u00ba\u00bc%\u00bf\u00b9\u00e5\u00e0\u000e\u00ee\u00b3hp\u00cd\u00e9q.\u00c2\u00c8\u0010{\u00d0\u008a\u0085\u00d4\u0017 m\u00bd=\u00ff\u00aa\u001c\u00c9\u00a5- \u00b1&\u00bc2\u00bd\u00e9r\u0012\u00eb\u0019\u00a4\u000e\u00d8\u00d1qg\u00aaK4\u000b\u0016\u0099\u00b0h^^\u00bb\u001f\u00bd\u00eeL\u000b";
                        var19_6 = "\u00995\u00e2o\u00fa\u00ef\u00ea\u009f*h\u0099]\u007fO\u00ba\u00bc%\u00bf\u00b9\u00e5\u00e0\u000e\u00ee\u00b3hp\u00cd\u00e9q.\u00c2\u00c8\u0010{\u00d0\u008a\u0085\u00d4\u0017 m\u00bd=\u00ff\u00aa\u001c\u00c9\u00a5- \u00b1&\u00bc2\u00bd\u00e9r\u0012\u00eb\u0019\u00a4\u000e\u00d8\u00d1qg\u00aaK4\u000b\u0016\u0099\u00b0h^^\u00bb\u001f\u00bd\u00eeL\u000b".length();
                        var16_7 = 32;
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
                            var20_3[var18_4++] = ServerboundContainerClosePacketUtil.calcString_1054(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "c\u00ca\u009f\u001c\u0018\u00c2\u000f\u00f4\u00b6\u009a\u0004\u008f\u00ec\u00f2\u00c3}@\u00a0\u00f1\u00a7\u0019\u009b\u007fV\u008f\u00adv\u00f3\u0001\u0004g\u00f7\u00df'\u00ael\u0001\u0084,\u00ac\u00c4\u0005\u00d0\u00f8d<?V\u0004/\u0080*\u00d8\u0016\u0013\u00ca\u000e\u00fa\u00ed\u00f9\u00af\u00cf\u000e2>\u00e1\u0098\u0016\u00b3\u0092\u00c9\t\u0089]\u00ec\u00a3f\u00d6\u00e3\u001d\u00b8";
                            var19_6 = "c\u00ca\u009f\u001c\u0018\u00c2\u000f\u00f4\u00b6\u009a\u0004\u008f\u00ec\u00f2\u00c3}@\u00a0\u00f1\u00a7\u0019\u009b\u007fV\u008f\u00adv\u00f3\u0001\u0004g\u00f7\u00df'\u00ael\u0001\u0084,\u00ac\u00c4\u0005\u00d0\u00f8d<?V\u0004/\u0080*\u00d8\u0016\u0013\u00ca\u000e\u00fa\u00ed\u00f9\u00af\u00cf\u000e2>\u00e1\u0098\u0016\u00b3\u0092\u00c9\t\u0089]\u00ec\u00a3f\u00d6\u00e3\u001d\u00b8".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = ServerboundContainerClosePacketUtil.calcString_1054(var21_9).intern();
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
                ServerboundContainerClosePacketUtil.listOfString = var20_3;
                ServerboundContainerClosePacketUtil.listOfString_1 = new String[5];
                ServerboundContainerClosePacketUtil.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00b7\u00a7\u00c4k\u00c7\u00b2\u00ad\u0018Dp\u00ec\u00d6U<\u0007@;O\u000b\u00b3:\u00b8/\u0096";
                var5_15 = "\u00b7\u00a7\u00c4k\u00c7\u00b2\u00ad\u0018Dp\u00ec\u00d6U<\u0007@;O\u000b\u00b3:\u00b8/\u0096".length();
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
        ServerboundContainerClosePacketUtil.listOfLong = var6_12;
        ServerboundContainerClosePacketUtil.listOfInteger = new Integer[3];
        ServerboundContainerClosePacketUtil.listOfString[2] = "5j\u008f\u00bc\u00ad\u00e4.\u00b9\u00e5\u00ae\u00f7\u00e2\n-\u0086\u0097";
        ServerboundContainerClosePacketUtil.listOfString_2[3] = "java/lang/Boolean";
        ServerboundContainerClosePacketUtil.listOfString_2[8] = "java/lang/Void";
        ServerboundContainerClosePacketUtil.listOfString_2[11] = "java/lang/Integer";
        ServerboundContainerClosePacketUtil.listOfString_2[22] = "java/lang/Byte";
        ServerboundContainerClosePacketUtil.listOfString_2[31] = "java/lang/Short";
    }

    private static IdentifierException calcclass_151_494(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1054(byte[] byArray) {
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

    private static String calcString_1055(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x293F;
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
            ServerboundContainerClosePacketUtil.listOfString_1[n2] = ServerboundContainerClosePacketUtil.calcString_1054(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1300(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ServerboundContainerClosePacketUtil.calcString_1055(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1485(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1296(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x11CD;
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
            ServerboundContainerClosePacketUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1297(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ServerboundContainerClosePacketUtil.calcInt_1296(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1486(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1298(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 13;
            case 2 -> 52;
            case 3 -> 14;
            case 4 -> 57;
            case 5 -> 15;
            case 6 -> 51;
            case 7 -> 20;
            case 8 -> 33;
            case 9 -> 31;
            case 10 -> 4;
            case 11 -> 46;
            case 12 -> 0;
            case 13 -> 25;
            case 14 -> 63;
            case 15 -> 27;
            case 16 -> 54;
            case 17 -> 12;
            case 18 -> 17;
            case 19 -> 28;
            case 20 -> 44;
            case 21 -> 3;
            case 22 -> 43;
            case 23 -> 47;
            case 24 -> 10;
            case 25 -> 55;
            case 26 -> 49;
            case 27 -> 2;
            case 28 -> 11;
            case 29 -> 24;
            case 30 -> 21;
            case 31 -> 1;
            case 32 -> 40;
            case 33 -> 59;
            case 34 -> 32;
            case 35 -> 39;
            case 36 -> 41;
            case 37 -> 19;
            case 38 -> 60;
            case 39 -> 61;
            case 40 -> 7;
            case 41 -> 5;
            case 42 -> 48;
            case 43 -> 56;
            case 44 -> 50;
            case 45 -> 18;
            case 46 -> 53;
            case 47 -> 6;
            case 48 -> 35;
            case 49 -> 34;
            case 50 -> 9;
            case 51 -> 38;
            case 52 -> 37;
            case 53 -> 58;
            case 54 -> 36;
            case 55 -> 22;
            case 56 -> 16;
            case 57 -> 42;
            case 58 -> 23;
            case 59 -> 8;
            case 60 -> 29;
            case 61 -> 26;
            case 62 -> 62;
            default -> 45;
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
        ServerboundContainerClosePacketUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1040() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u000etqZ\u00191\u0012ns\u0006\u0003%\u0002m8\u0017\u0007-\u0004hbZ\u0002)\u0011j8\u0550";
        objectArray[1] = "ZyDns\u0012FcF2i\u0006V`\r#n\u0015P%P%u\u0013\\eDnC\bZgF!o4P\u007fW)o\u0000";
        objectArray[2] = "/\u001d08r\u0005$\u0012!w\u001e\u0006*\u0010#82";
        objectArray[3] = Boolean.TYPE;
        ServerboundContainerClosePacketUtil.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "\u001aS\u0017\u0018Bi\u0006I\u0015DX}\u0016J^U_n\u0010\u000f\u0013Y]q\u0014O\u0014\u0018ss\u0018L\u0011XTI\u0001H\u001cE";
        objectArray[5] = "Z!\u0013\u001aUXQ.\u0002U(@B)\u000b\u001c";
        objectArray[6] = "\u00135\t\u0013/\u0018\u000f/\u000bO5\f\u001f,@^1\u0004\u0019)\u001a\u0013<\u001d\u0015i\bX<\u0019\t5\u000b\u00130\u0002\u00182\u0002Xs \u0013#\u001bQ8";
        objectArray[7] = "V\u0003\u0018~rv\u007f:\u0004dp*e.\u0014g;;b=\u0012\"f=y;\u001ebrv^*\u0003x|6jt";
        objectArray[8] = Void.TYPE;
        ServerboundContainerClosePacketUtil.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "'>AD%\u0014;$C\u0018?\u0000+'\b\t;\b-\"RD6\u0011!b@\u000f6\u0015=>CD:\u000e,9J\u000fy,'(S\u00062\")8C\r8\u00131";
        objectArray[10] = "RxI8\fSNbKd\u0016G^a\u0000u\u0012OXdZ8\u001fVT$[b\u0017JN$gx\bCS~Ad\u0007sIcBe";
        objectArray[11] = Integer.TYPE;
        ServerboundContainerClosePacketUtil.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = "l0\ryy p*\u000f%c4`)D4g<f,\u001eyj%jl\u001f#b9pl##n8V6\u0003;x";
        objectArray[13] = "bFpx\u0017\u0016bFg$\u001b\u0019x\rg:\u001b\f\u007f|5aCF";
        objectArray[14] = "65\"\u001c\u000fK655@\u0003D,~5^\u0003Q+\u000fe\u0003R";
        objectArray[15] = "H}!GJNH}6\u001bFAR66\u0005FTUGb]\u0011";
        objectArray[16] = "J*`L6gV0b\u0010,sF3)\u0001+`@vt\u00070fL6`L\u0017wQ,n\f#";
        objectArray[17] = "(Z\u000bD\u0013q#U\u001a\u000br\u007f(^\u001eQ";
        objectArray[18] = "&>-_\u0016Z&>:\u0003\u001aU<u:\u001d\u001a@;\u0004kIJ\u0006";
        objectArray[19] = "\u0007\u00026|\u0010+\u0007\u0002! \u001c$\u001dI!>\u001c1\u001a8seOq";
        objectArray[20] = "[u\u000b\u001b y[u\u001cG,vA>\u001cY,cFON\u0002~%";
        objectArray[21] = "]3-\u0018;\u0018]3:D7\u0017Gx:Z7\u0002@\tk\u000egB";
        objectArray[22] = Byte.TYPE;
        ServerboundContainerClosePacketUtil.listOfString_2[22] = "java/lang/Byte";
        objectArray[23] = "K\u001c>$m%W\u0006<xw1G\u0005wis9A\u0000-$~ M@<|z>P\u001dwdz$S\u0001+a1\u0015R\u000b7~O1G\u0005<~";
        objectArray[24] = "s\u000b\u0002&][s\u000b\u0015zQTi@\u0015dQAn1D=\t\u0004";
        objectArray[25] = "\u0004_B\f\u001cS\u0018E@P\u0006G\bF\u000bA\u0002O\u000eCQ\f\u0007K\u001bA\u000b\u023a";
        objectArray[26] = "\rtE\u001e]%\rtRBQ*\u0017?R\\Q?\u0010N\u0000\u0007\u0001\u007f";
        objectArray[27] = "\u001b;Y\fp#\u0007![Pj7\u0017\"\u0010An?\u0011'J\fk;\u0004%\u0010\u00f1";
        objectArray[28] = "LQ";
        objectArray[29] = "\u001b\u0019{\u0000-b\u0007\u0003y\\7v\u0017\u00002M0e\u0011EyX:y\u0000EhW/rZ.jK1c7\nrM:{\u0018\n~B:";
        objectArray[30] = "q~n\u000fooq~ySc`k5yMculD+\u00143";
        objectArray[31] = Short.TYPE;
        ServerboundContainerClosePacketUtil.listOfString_2[31] = "java/lang/Short";
        objectArray[32] = "z\u0001\tX\fgf\u001b\u000b\u0004\u0016sv\u0018@\u0015\u0012{p\u001d\u001aX\u001fb|])\u001a\u0011pt\u001f\u001d";
        objectArray[33] = "tKjm2\u0010jCp\"z\u0010pIhes\u000b0znix\f}Khi";
        objectArray[34] = "m1I\u001de/m1^Ai wz^_i5p\u000b\f\u00008r";
        objectArray[35] = "*\bZPmgzIXP\nurH@\u0002pIruL\u0015QqrH*TmjsNA\u0007ixr4\u0015\fuso_F\bgr\u0015";
        objectArray[36] = "ou\u000b\u001f#\u0003?4\t\u001fD\n/ \u0003\u007f \u0016,2{\u001b#\u000e63\u0010H'\u001c7IDC;\u0017*\"\u0017G)\u0016PwDMu\fj/\tJ9q";
        objectArray[37] = "\u001d4f;\t\rJ'<;h\u0016V\u0001& \u000f\r-ye\u007f\u0016GD#.(\u0004w\u0017s= \u0002GU77;h";
        objectArray[38] = "F.qR\u0007RN 6Z`ZNs,Q7\r\u0010$t=\tH\u0012lyXP\u0004Rf";
        objectArray[39] = "lzqUvBcmo\u0017\u001dBkjNCyPk\u0016{\u0017r\u0014{i(MsG\u0006";
        objectArray[40] = "V\u0019[\u001a:mR\u0017Bg\u0117]\u0000[C\u0007#a\u0006\\\u0006\u001b";
        objectArray[41] = "C[w\u007f&l\u0013\u001au\u007fA\u007f\u001a\u0019[#\u0001y\u0000\rn>\u001az\u001b\u001b\u0007{&a\u001a\u001dl(\"s\u001bg8#>x\u0006\fk',y|";
        objectArray[42] = "D$:yPXU!o{;\u0002Ed1$W0\u0013&h}\u000bg\u0017\u007f.%A\fD{<$;";
        objectArray[43] = "Z<1T\u000b{\n9r]{%[)*]\u0017\u0017\tks\u0003{\u007fQ*,@\u0010,U8-:\u0017>H$:\u0005\u0006q\\4J";
        objectArray[44] = "-s\u001dIg]*q[L\rO'f\\q6\u0014|>$Hq\u0015qj\u001aE`I*\u0003";
        objectArray[45] = "\t\u001e@opM\u0018GS&\u000fE\u000b[t~dI\u000b[,xsZ\u0003UH+o[\u0004'";
        objectArray[46] = "$+S\u0001=-,uX\u000e@\u0100E,]\u001b&>.\u007fY\t'D";
        objectArray[47] = "[\f|#\u001e\u0012_\u0018<kx\u000f@\u0005-t\u0011\f:V+m\u001e\u0012Q\u0005/\u007f\u001fh";
        objectArray[48] = "-{f5&\u0014}ll6\u0016\u020eLay5r\u0014,iz?r";
        objectArray[49] = " {[_g\rv#\u0019\u000b\u0019\u001c}%\u0000Xp\u0010D+\u0000Htv y\u0005PsFb=\u000fK\u0019";
        objectArray[50] = "cz/S\u0001k>-s\t{j2y(B\u0007}%M$E\u0007q9y29F)0r;X\u0007`:rI\u0007Dynks_\t~\"\u0016";
        objectArray[51] = "\u0014\u001e\"\u0014>\fD_ \u0014Y\u0015OC9L\u0002\u001aL^R\u0010>\u0001MX9C:\u0013L\"h\u00148\u001bA\u0012*P2\u0000+\u001cmFh\u0003\u0011D A$~";
        objectArray[52] = "8wT)a3<yMTq\u0003n5L4x?h2\t(";
        objectArray[53] = "\u0014 /R<I\u0005o;BL\u0013\u0015\"1D !G`n\u001cLGAd/\u0013%\u001d\n3=#";
        objectArray[54] = "\u0018\")RKo\u0005l)N%d\u0016o\u0010ACt\u0016w?EI\u001fA(:MO/\u0003l0V%!DzjU\u001fy\t}&(";
        objectArray[55] = "Au%NN\u000fE{<3\\?J3<\tZC\u0015w&Z5[\u0014r}\\I\u0004Ph.3";
        objectArray[56] = "\u001c\u0018\u0011y'G\u0014F\u001avZ\u03e4}\u001f\u001fc<T\u0016L\u001bq=.";
        objectArray[57] = "3\b\u001d\u0016,Un\u001fJA\u001d5I,!1Gm3\b\u001d\u0016,Un\u001fJA";
        objectArray[58] = "fj)C@(bd0>\u055c\u0018fj)C@(bd0";
        objectArray[59] = "=~\u000b)m\u000b9p\u0012T\u0418;k<\u00134t\u0007m;V(";
        objectArray[60] = "r-vjP'u/0o:5x87R\u0001n#gO:]!y'$iY3x]";
        objectArray[61] = "v\u0018#_F4 @a\u000b81%EaX\u007f!L\u001b'T]%|Yc^FOv\u0018#_F4 @a\u000b8";
        objectArray[62] = "\u0013|\u000fQY*J0O[h!\u001bmVO?pF1\u0002#\u0004&\u0001nB\u0018T#Bg";
        objectArray[63] = "*j=\u0017f s&}\u001dW .j`\u0002;\u0012x,;_iEr/:\u001bg,(dm\tW\"\u007fs>U))9hke";
        objectArray[64] = "}\u001d\u0010?J[/Z\by%\u000fF\u001c\u000e+[\u0019|HZx^#}B\u0001?\u001f\u0019)\u0016R:%";
        objectArray[65] = ")\u001ay(O9-\u0014`U\u0101\ty\u0001d3Nb*\u0005v243}\u0007~?\u0004q9\reU";
        objectArray[66] = "u(\u0010\u0006\nQr*V\u0003`C\u007f=Q>[\u0018$d)\r\u0002Yw\"L\t[I)X";
        objectArray[67] = "@t;aND\u001a?ls~H\u001c1ax\u0012zN|?'~\u0017J,duNU\u000e&\u007f\u001f";
        objectArray[68] = "\u0016)\u0017VMF\u0011+QS'T\u001c<Vn\u001c\u000fGg.XB\u000fJ?T\\VO\u0002Y";
        objectArray[69] = "+#\rBY\f 8\b\u0000#\u0003%_]\t\u001a\t)9U\u0007]\u0001";
        objectArray[70] = "J2aF#T\u001ascFDI\u0018r\\\u00049G\rk|\u001b8}\u0011im}{A\nhk\u0016(E\u0018i\u0011\u001axCK>o\u0011>X\u001e\u000e";
        Object[] objectArray2 = objectArray;
        objectArray[71] = "Y \u001cp\u0018;\ta\u001ep\u007f'\u0007z\u0000\n\u0003$\u0003\u001c\nq\u0016x\u0014|\u0014{\u0010)f&W*\u001a#Vd\u0013 \u0001I\\'\r.\u0015y\u001ec\u00075\u007fv\u0001c\n1\u0014%\u0005q\u000bK";
    }

    private static Class calcClass_930(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundContainerClosePacketUtil.calcInt_1298(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundContainerClosePacketUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2790(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2791(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2792(long l, long l2) {
        int n = ServerboundContainerClosePacketUtil.calcInt_1298(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundContainerClosePacketUtil.calcClass_930(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundContainerClosePacketUtil.calcClass_930(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundContainerClosePacketUtil.calcField_2790(clazz3, string2, clazz2)) != null) {
                    ServerboundContainerClosePacketUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundContainerClosePacketUtil.calcField_2791(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundContainerClosePacketUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundContainerClosePacketUtil.calcClass_930(1234082900730791L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2790(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2791(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2792(long l, long l2) {
        int n = ServerboundContainerClosePacketUtil.calcInt_1298(l, l2);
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
                clazz3 = ServerboundContainerClosePacketUtil.calcClass_930(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundContainerClosePacketUtil.calcClass_930(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundContainerClosePacketUtil.calcMethod_2790(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundContainerClosePacketUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundContainerClosePacketUtil.calcClass_930(1234082900730791L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundContainerClosePacketUtil.calcMethod_2791(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundContainerClosePacketUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundContainerClosePacketUtil.calcClass_930(1234082900730791L, 0L);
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

    private static MethodHandle calcMethodHandle_930(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e1' || c == '\u00fb' || c == 'w' || c == 'm') {
                field = ServerboundContainerClosePacketUtil.calcField_2792(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'w' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundContainerClosePacketUtil.calcMethod_2792(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'R' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1301(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundContainerClosePacketUtil.calcMethodHandle_930(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1487(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundContainerClosePacketUtil.class, "calcObject_1300", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerboundContainerClosePacketUtil.class, "calcInt_1297", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ServerboundContainerClosePacketUtil.class, "calcObject_1301", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

