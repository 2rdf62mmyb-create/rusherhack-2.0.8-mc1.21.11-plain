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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.GoalBlockUtil2;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.Mode17;
import org.rusherhack.client.impl.SettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AutoWalk
extends ToggleableModule {
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final EnumSetting<Mode17> enumSetting;
    private final BooleanSetting booleanSetting_2;
    public static AutoWalk autoWalk;
    private final BooleanSetting booleanSetting_3;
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
    private void setEventInputTick(EventInputTick object) {
        block4: {
            block3: {
                boolean bl;
                block2: {
                    long l = longValue ^ 0x281304B2DDADL;
                    Setting[] settingArray = ElytraFly.getSettingArray_18();
                    AutoWalk autoWalk = object2;
                    Object object2 = object;
                    object = autoWalk;
                    bl = ((AutoWalk)object).isEnabled_1452();
                    if (settingArray == null) break block2;
                    if (!bl) break block3;
                    bl = ((Mode17)((Object)((AutoWalk)object).enumSetting.getValue())).equals((Object)Mode17.NORMAL);
                }
                if (bl) break block4;
            }
            return;
        }
        ((EventInputTick)object2).getInput().forward((3 & 5) != 0);
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        Object object2;
        long l = longValue ^ 0x17F1A6A90F3AL;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        AutoWalk autoWalk = object2;
        object2 = object;
        object = autoWalk;
        int n = ((Mode17)((Object)((AutoWalk)object).enumSetting.getValue())).equals((Object)Mode17.BARITONE);
        if (settingArray != null) {
            if (n == 0) {
                return;
            }
            n = ((AutoWalk)object).isEnabled_1452();
        }
        if (settingArray != null) {
            if (n == 0) {
                return;
            }
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            long cfr_ignored_0 = 0x6BCE703AF836A891L ^ l;
            n = ((Entity)class_7462).tickCount % 20;
        }
        if (settingArray != null) {
            if (n != 0) {
                return;
            }
            long cfr_ignored_1 = 0x18BBCD13A6C061B2L ^ l;
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            long cfr_ignored_2 = 0x1D3BCC5515E22311L ^ l;
            n = Math.round(((Entity)ChatTypeDecoration).method_36454() / 45.0f) * 45;
        }
        object2 = Vec3Util.calcclass_243(n, 10.0f);
        Minecraft SaveAllCommand = Globals.Minecraft;
        LocalPlayer class_7464 = SaveAllCommand.player;
        Vec3 VanillaChestLoot = ((Entity)class_7464).method_73189().method_1031(0.0, 0.2, 0.0);
        object2 = new BlockPos(Mth.method_15357((double)VanillaChestLoot.x), Mth.method_15357((double)VanillaChestLoot.y), Mth.method_15357((double)VanillaChestLoot.z)).method_10069((int)((Vec3)object2).x, 3 ^ 3, (int)((Vec3)object2).z);
        SettingUtil2.util9.setClass_2338((BlockPos)object2);
    }

    public AutoWalk() {
        long l = longValue ^ 0x7B77C9C8FC4EL;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        AutoWalk autoWalk = this;
        long cfr_ignored_0 = 0x14DF5CBF79BC50F6L ^ l;
        long cfr_ignored_1 = 0x34764A110AA18B3L ^ l;
        super("AutoWalk", "Automatically walks", ModuleCategory.MOVEMENT);
        AutoWalk autoWalk2 = this;
        long cfr_ignored_2 = 0x6140973CF0430370L ^ l;
        autoWalk.enumSetting = new EnumSetting<Mode17>("Mode", Mode17.NORMAL);
        AutoWalk autoWalk3 = this;
        long cfr_ignored_3 = 0x1D4E157927794670L ^ l;
        autoWalk2.booleanSetting_2 = new BooleanSetting("OnlyElytra", (3 ^ 3) != 0);
        AutoWalk autoWalk4 = this;
        long cfr_ignored_4 = 0x621DDFAE06A18BD6L ^ l;
        autoWalk.booleanSetting_1 = new BooleanSetting("PauseWhileEating", (2 ^ 3) != 0);
        AutoWalk autoWalk5 = this;
        long cfr_ignored_5 = 0x3E34C6881A3177FL ^ l;
        autoWalk.booleanSetting = new BooleanSetting("PauseOnLag", (3 ^ 3) != 0);
        AutoWalk autoWalk6 = this;
        long cfr_ignored_6 = 0x68386C3C0C3EC637L ^ l;
        autoWalk.numberSetting = new NumberSetting<Float>("Delay", Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(5.0f));
        AutoWalk autoWalk7 = this;
        long cfr_ignored_7 = 0x3F6283F9ADD61356L ^ l;
        autoWalk.booleanSetting_3 = new BooleanSetting("Debug", 5 >> 3).setHidden((3 & 5) != 0);
        AutoWalk.autoWalk = autoWalk;
        Setting[] settingArray2 = settingArray;
        if (settingArray2 != null) {
            if (JsonConfigurationUtil.CONST_4222) {
                Setting[] settingArray3 = new Setting[3 & 5];
                settingArray3[3 & 4] = this.enumSetting;
                this.registerSettings(settingArray3);
            }
            Setting[] settingArray4 = new Setting[2 ^ 3];
            settingArray4[3 & 4] = this.numberSetting;
            this.booleanSetting.addSubSettings(settingArray4);
            Setting[] settingArray5 = new Setting[4];
            settingArray5[3 >> 2] = this.booleanSetting_2;
            settingArray5[5 >> 2] = this.booleanSetting_1;
            settingArray5[2] = this.booleanSetting;
            settingArray5[3] = this.booleanSetting_3;
            this.registerSettings(settingArray5);
        }
    }

    /*
     * Unable to fully structure code
     */
    public boolean isEnabled_1452() {
        block30: {
            block31: {
                block29: {
                    block27: {
                        block28: {
                            block26: {
                                block25: {
                                    block24: {
                                        var1_1 = AutoWalk.longValue ^ 30256383790762L;
                                        var3_2 = ElytraFly.getSettingArray_18();
                                        var4_3 = this;
                                        v0 = var4_3.isToggled();
                                        if (var3_2 == null) break block24;
                                        if (v0 != 0) break block25;
                                        v0 = 3 & 4;
                                    }
                                    return (boolean)v0;
                                }
                                var5_4 = Globals.Minecraft;
                                if (var5_4.player == null) break block26;
                                v1 = var4_3.isEnabled_1453();
                                if (var3_2 == null) break block27;
                                if (!v1) break block28;
                            }
                            return false;
                        }
                        v1 = ((Mode17)var4_3.enumSetting.getValue()).equals((Object)Mode17.NORMAL);
                    }
                    if (var3_2 == null) break block29;
                    if (!v1) break block30;
                    v1 = SettingUtil2.util9.isEnabled_15();
                }
                if (var3_2 == null) break block31;
                if (!v1) break block30;
                v1 = (Boolean)var4_3.booleanSetting_3.getValue();
            }
            if (var3_2 != null) {
                if (v1) {
                    1426741261348446777L ^ var1_1;
                    ChatUtils.print("baritone active " + GoalBlockUtil2.getString());
                }
                v1 = false;
            }
            return v1;
        }
        var8_5 = Globals.Minecraft;
        var12_6 = EquipmentSlot.CHEST;
        var11_7 = var8_5.player;
        this = ((LivingEntity)var11_7).method_6118(var12_6);
        v2 = (Boolean)var4_3.booleanSetting_2.getValue();
        if (var3_2 != null) {
            if (v2) {
                var15_8 = this;
                v2 = ItemUtils.isGlideable((ItemStack)var15_8);
                if (var3_2 != null) {
                    if (v2) {
                        return 5 >> 3;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v2 = (Boolean)var4_3.booleanSetting_1.getValue();
            }
        }
        if (var3_2 != null) {
            if (v2) {
                v2 = AutoEat.autoEat.isEnabled_1231();
                if (var3_2 != null) {
                    if (v2) {
                        return (boolean)(3 ^ 3);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v2 = true;
            }
        }
        return v2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean isEnabled_1453() {
        long l = longValue ^ 0x64E64D7BD24EL;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        int n = ((Boolean)this.booleanSetting.getValue()).booleanValue();
        if (settingArray == null) return n != 0;
        if (n == 0) return 0 != 0;
        float f = (float)(System.currentTimeMillis() - LinkedListUtil.CONST_2329.getLastUpdate()) - ((Float)this.numberSetting.getValue()).floatValue() * 1000.0f;
        n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
        if (settingArray == null) return n != 0;
        if (n <= 0) return 0 != 0;
        return (4 ^ 5) != 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        AutoWalk.longValue = VectorUtil.calcUtil3_2(7507917157029588480L, 7606959424246573775L, MethodHandles.lookup().lookupClass()).calcLong_10(152089147768761L);
                        AutoWalk.listOfObject = new Object[102];
                        AutoWalk.listOfString_2 = new String[102];
                        AutoWalk.doVoid_711();
                        AutoWalk.map = new HashMap<K, V>(13);
                        var11 = AutoWalk.longValue ^ 77528501761249L;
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
                        var20_3 = new String[9];
                        var18_4 = 0;
                        var17_5 = "\t\u00a0\u00fe\u001e\u0016\u00c9\"\u0014\u00e5C\u0083A\u0003\u00de\u00ea\u00cce\u0099\u008e\u0006r\u00d2\u00f5\u00c9 |\u001a\u00cd{{\u0080Y\u00da6\u000f\u00b2\u00d06zJ\u00c2\u0011l\u00b1\u00f3\u00bb\u0082\u008b9\u00ef\u00c1\u0000\u00f9\u00e4\u0085Q\u00f4(T\u0094\u00b4T\\`\u00a5\u0006\u00a0\u001b\u00ad\u0089\u00a7a\u00e4SPKC1\u00b3 Y.8 \"\u009cR\u00a2H\u00eb\u00cc\u00ad\f*`\u00ef\u00d4\u00e9\u0010xs=4\u000e<\u00d2\u009e\u00bf\u00eaZ\u00a7w\u00ee\u00dd\u00b8 \u00a51K0\u00d2\u007f\u00ffW\u00fd\u00c4\u0089s\u0015X\u00f2\u00b6\u00e7. Mq\u0084!\u0010z\u0014V\u00fc\u00a8\u00ba(\u00b9(\u0012h\u00fd\u00e2\u00ac\u0018l|\u00f8\u00dd\u00ac\u00e6\f\u00eb\u000e\u009b:]\u00dc\u00c5\u0012k\u009eG\u00cb\u00d2s\u0084\u00ca\u0095\u00ed\u007fZ\u00e6\u0019\u00f1Yx&\u00e0\u0010k\u007fc\u00e0\u0015\u0005\u00c4&O\u00df\u00a0\u00e6\u00abt\u00a1\u000b";
                        var19_6 = "\t\u00a0\u00fe\u001e\u0016\u00c9\"\u0014\u00e5C\u0083A\u0003\u00de\u00ea\u00cce\u0099\u008e\u0006r\u00d2\u00f5\u00c9 |\u001a\u00cd{{\u0080Y\u00da6\u000f\u00b2\u00d06zJ\u00c2\u0011l\u00b1\u00f3\u00bb\u0082\u008b9\u00ef\u00c1\u0000\u00f9\u00e4\u0085Q\u00f4(T\u0094\u00b4T\\`\u00a5\u0006\u00a0\u001b\u00ad\u0089\u00a7a\u00e4SPKC1\u00b3 Y.8 \"\u009cR\u00a2H\u00eb\u00cc\u00ad\f*`\u00ef\u00d4\u00e9\u0010xs=4\u000e<\u00d2\u009e\u00bf\u00eaZ\u00a7w\u00ee\u00dd\u00b8 \u00a51K0\u00d2\u007f\u00ffW\u00fd\u00c4\u0089s\u0015X\u00f2\u00b6\u00e7. Mq\u0084!\u0010z\u0014V\u00fc\u00a8\u00ba(\u00b9(\u0012h\u00fd\u00e2\u00ac\u0018l|\u00f8\u00dd\u00ac\u00e6\f\u00eb\u000e\u009b:]\u00dc\u00c5\u0012k\u009eG\u00cb\u00d2s\u0084\u00ca\u0095\u00ed\u007fZ\u00e6\u0019\u00f1Yx&\u00e0\u0010k\u007fc\u00e0\u0015\u0005\u00c4&O\u00df\u00a0\u00e6\u00abt\u00a1\u000b".length();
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
                            var20_3[var18_4++] = AutoWalk.calcString_640(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "<\u0092_\u00a1\u0015\u0093\u0089\u001c\u008d9u\u00f1\u008d\u00db\u001b\u00d9(,\u0004<\u00f3\u008dT\u008b\u00dal/\u00b5\u0086K\u00e0\u00c9\u00ed#\u0007v\u00b6=-\u001b\u00d5\u00f8\u00d4r,\u00b8\u0017W6/k\u00069\u009b`?(";
                            var19_6 = "<\u0092_\u00a1\u0015\u0093\u0089\u001c\u008d9u\u00f1\u008d\u00db\u001b\u00d9(,\u0004<\u00f3\u008dT\u008b\u00dal/\u00b5\u0086K\u00e0\u00c9\u00ed#\u0007v\u00b6=-\u001b\u00d5\u00f8\u00d4r,\u00b8\u0017W6/k\u00069\u009b`?(".length();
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
                            var20_3[var18_4++] = AutoWalk.calcString_640(var21_9).intern();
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
                AutoWalk.listOfString = var20_3;
                AutoWalk.listOfString_1 = new String[9];
                AutoWalk.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u0097\u0098A>\u00e3C<ol\u0092\u0095\u009b\u0091?\u00a8\u00d9\u00b9\u0010\u0007\u00fd\u001c\u00c0\b\u00c4";
                var5_15 = "\u0097\u0098A>\u00e3C<ol\u0092\u0095\u009b\u0091?\u00a8\u00d9\u00b9\u0010\u0007\u00fd\u001c\u00c0\b\u00c4".length();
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
        AutoWalk.listOfLong = var6_12;
        AutoWalk.listOfInteger = new Integer[3];
        AutoWalk.listOfString[1] = "P\u00be\u00c7\u00a0\u00e8%\u00b6\"\u0087\u00f06aZm6\u00d4";
        AutoWalk.listOfString[3] = "\u00das\u00e2\u00bej\u00d0\u00ec-";
        AutoWalk.listOfString[6] = "\u00b8\u00eb\u00e3\u00a3\u00ca+\u00f7b";
        AutoWalk.listOfString_2[7] = "java/lang/Boolean";
        AutoWalk.listOfString_2[21] = "java/lang/Void";
        AutoWalk.listOfString_2[28] = "java/lang/Float";
        AutoWalk.listOfString_2[38] = "java/lang/Integer";
        AutoWalk.listOfString_2[41] = "java/lang/Double";
        AutoWalk.listOfString_2[45] = "java/lang/Long";
    }

    private static IdentifierException calcclass_151_328(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_640(byte[] byArray) {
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

    private static String calcString_641(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5143;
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
            AutoWalk.listOfString_1[n2] = AutoWalk.calcString_640(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_850(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoWalk.calcString_641(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_960(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_852(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5D04;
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
            AutoWalk.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_853(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoWalk.calcInt_852(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_961(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_854(long l, long l2) {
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
            case 0 -> 48;
            case 1 -> 49;
            case 2 -> 28;
            case 3 -> 60;
            case 4 -> 15;
            case 5 -> 50;
            case 6 -> 23;
            case 7 -> 30;
            case 8 -> 16;
            case 9 -> 0;
            case 10 -> 46;
            case 11 -> 8;
            case 12 -> 25;
            case 13 -> 43;
            case 14 -> 55;
            case 15 -> 19;
            case 16 -> 27;
            case 17 -> 61;
            case 18 -> 13;
            case 19 -> 33;
            case 20 -> 14;
            case 21 -> 29;
            case 22 -> 11;
            case 23 -> 47;
            case 24 -> 1;
            case 25 -> 53;
            case 26 -> 2;
            case 27 -> 59;
            case 28 -> 3;
            case 29 -> 62;
            case 30 -> 26;
            case 31 -> 58;
            case 32 -> 6;
            case 33 -> 52;
            case 34 -> 34;
            case 35 -> 4;
            case 36 -> 42;
            case 37 -> 36;
            case 38 -> 54;
            case 39 -> 44;
            case 40 -> 63;
            case 41 -> 41;
            case 42 -> 31;
            case 43 -> 38;
            case 44 -> 32;
            case 45 -> 12;
            case 46 -> 7;
            case 47 -> 5;
            case 48 -> 35;
            case 49 -> 20;
            case 50 -> 45;
            case 51 -> 57;
            case 52 -> 18;
            case 53 -> 56;
            case 54 -> 22;
            case 55 -> 51;
            case 56 -> 24;
            case 57 -> 17;
            case 58 -> 9;
            case 59 -> 40;
            case 60 -> 39;
            case 61 -> 21;
            case 62 -> 10;
            default -> 37;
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
        AutoWalk.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_711() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "XI(\u0016O_XI?JCPB\u0002?TCEEsk\f\u0014";
        objectArray[1] = "\u0011L\u0014kx\u001e\u0011L\u00037t\u0011\u000b\u0007\u0003)t\u0004\fvQv%C";
        objectArray[2] = "GLM\n\u0019kGLZV\u0015d]\u0007ZH\u0015qZv\b\u0013M;";
        objectArray[3] = "O>/7*\u0016S$-k0\u0002C'fz4\nE\"<71\u000eP f\u0201";
        objectArray[4] = "\nLk\u0019C\u0002\u0016ViEY\u0016\u0006U\"T]\u001e\u0000Px\u0019X\u001a\u0015R\"\u02a2";
        objectArray[5] = "TAk~Q\u000fH[i\"K\u001bXX\"3L\b^\u001d\u007f5W\u000eR]k~a\u0015T_i1M)^Gx9M\u001d";
        objectArray[6] = "XPcbq\u0018DJa>k\fTI*/o\u0004RLpbj\u0000GN*\u01bf";
        objectArray[7] = Boolean.TYPE;
        AutoWalk.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = "\f)f\bj\u0018\f)qTf\u0017\u0016bqJf\u0002\u0011\u0013!\u00177";
        objectArray[9] = "0%\b\b:5,?\nT !<<AE'2:y\u001cC<469\b\b\u001b%+#\u0006H/";
        objectArray[10] = "\u001a\u0015\fJ0O\u0011\u001a\u001d\u0005QA\u001a\u0011\u0019_";
        objectArray[11] = "MZ#\u001b\nFMZ4G\u0006IW\u00114Y\u0006\\P`f\u0000V";
        objectArray[12] = "'<\r[u\u0013;&\u000f\u0007o\u0007+%D\u0016k\u000f- \u001e[n\u000b8\"D\u018c";
        objectArray[13] = "vnD}^7}aU224scW}\u001e";
        objectArray[14] = "SI}:K\u0005OS\u007ffQ\u0011_P4wU\u0019YUn:P\u001dLW4\u0164";
        objectArray[15] = "\u0015\u0001Y5A}<8E/C!&,U,\b0!?SiU6:9_)A}\u001d(B3O=)v";
        objectArray[16] = " (BG==<2@\u001b'),1\u000b\n#!*4QG.8&tC\f.<:(@G\"'+/I\fa\u001c =B\u0005*)-6@$ ,:6@";
        objectArray[17] = "ree(J\rn\u007fgtP\u0019~|,eW\nx9qcL\ftye(}\u0016hzQcL\ftye";
        objectArray[18] = "iD\u007fQWlu^}\rMxe]6\u001cIpcXlQDio\u0018m\u000bLuu\u0018Q\u000b@tSBq\u0013V";
        objectArray[19] = "eCcj!pyYa6;diZ*'?lo_pj2uc\u001fq0:iy\u001fG,2q_Em( ";
        objectArray[20] = "} xs\u007fvv/i<\u0002ne(`u";
        objectArray[21] = Void.TYPE;
        AutoWalk.listOfString_2[21] = "java/lang/Void";
        objectArray[22] = "}\u007f\u00160'\u0006ae\u0014l=\u0012qf_}9\u001awc\u000504\u0003{#6r:\u0011sa\u0002";
        objectArray[23] = "\b[9Xk\u007f\u0014A;\u0004qk\u0004Bp\u0015uc\u0002G*Xpg\u0017Ep\u043b";
        objectArray[24] = "mya\u001a<\\qccF&Ha`(W\"@ger\u001a'Drg(\u03f1";
        objectArray[25] = "!Z$\u000b@;=@&WZ/-CmF^'+F7\u000bS>'\u00066Q[\"=\u0006,GX+-\\0\u000bb\"/Q&W{ >]7\u0001p;'D'@@";
        objectArray[26] = ",Z3\u0010\u0001E0@1L\u001bQ Cz]\u001fY&F \u0010\u0012@*\u00061H\u0016^7[z]\u001fY&F \u0010\u001a^3] \u00106F&F w\u001d@6\\\u0000W\u0010[";
        objectArray[27] = "Nw+j>cEx:%VcKw)";
        objectArray[28] = Float.TYPE;
        AutoWalk.listOfString_2[28] = "java/lang/Float";
        objectArray[29] = ":\u0015R7&!\u0013,N-$}\t8^.ol\u000e+Xk2j\u0015-T+&!2<I1(a\u0006b";
        objectArray[30] = "#<1?g\u0003?&3c}\u0017/%xry\u001f) \"?t\u0006%`0tt\u00029<3?x\u0019(;:t;;#*#}p5-:3vz\u00045";
        objectArray[31] = "8u\u0006f5)$o\u0004:/=4lO++52i\u0015f&,>)\u0013-)82uO\u001a\"23b\u0013\u000b(2#b\u0019<";
        objectArray[32] = "K\u0013\neS\u0011W\t\b9I\u0005G\nC(N\u0016AO\u001e.U\u0010M\u000f\neo\u0011I\u0003\b9r\u0001P\u0015\u0004%F";
        objectArray[33] = "\u000f-\r@\u001d(\u00137\u000f\u001c\u0007<\u00034D\r\u00034\u00051\u001e@\u0430";
        objectArray[34] = "Act\u0003]o]yv_G{Mz=NCsK\u007fg\u0003NjG?uHNn[cv\u0003BuJd\u007fH\u0001WAufAJ";
        objectArray[35] = "97k$X#\u0010\u000ew>Z\u007f\n\u001ag=\u0011n\r\taxLh\u0016\u000fm8X#1\u001ep\"Vc\u0005@";
        objectArray[36] = "6L@EEi*VB\u0019_}:U\t\b[u<PSE\u03f3";
        objectArray[37] = "FDyFf\u000bMKh\t\u0005\u0006XM";
        objectArray[38] = Integer.TYPE;
        AutoWalk.listOfString_2[38] = "java/lang/Integer";
        objectArray[39] = "H<d\u0001\u001d\bH<s]\u0011\u0007RwsC\u0011\u0012U\u0006\"\u001cCY";
        objectArray[40] = "\u0010\u0012;\u0017\u0017)\u0010\u0012,K\u001b&\nY,U\u001b3\r(|\fIr";
        objectArray[41] = Double.TYPE;
        AutoWalk.listOfString_2[41] = "java/lang/Double";
        objectArray[42] = "`N{nS}`Nl2_rz\u0005l,_g}t=t\r";
        objectArray[43] = "(\\\u0018Ky\u00074F\u001a\u0017c\u0013$EQ\u0006g\u001b\"@\u000bKI";
        objectArray[44] = "K(\n66P@'\u001byKER=\u0019:";
        objectArray[45] = Long.TYPE;
        AutoWalk.listOfString_2[45] = "java/lang/Long";
        objectArray[46] = "dcrN\u0000fxyp\u0012\u001arhz;\u0003\u001ezn\u007faN\u001b~{};\u025f";
        objectArray[47] = "E/(\u007fX \u0000sh# -\u0017/McJ\u001f\u0016?j\u007fF+\u0000CqaA|\u0015{uc\u0011){.fw\u001c|\u0019#gc\u001cD";
        objectArray[48] = "4\rBq\ti<PP<wC\u0017jo\u0004:@\f4Fx\u00176.[N%\u0005{";
        objectArray[49] = "K>q-+P\u000eb1qS[\u0018.\u0011%7I\u0018Rp|4E\u00176& (Zu";
        objectArray[50] = "oF@\n{k8\u0002W_\u0002\u04cfT\u001e[Xy,=\u0003\u0016\u0019`";
        objectArray[51] = "Vp\u0005C$hPb\u0006J\u00188Dl.Fc+th\u0006Fd:)n\u0012\u0010v1[z\u0014\u0014|W";
        objectArray[52] = "0\u0013np.Z<_'!\u0015G!Q6)yuu\u0015mw\u0015Y+A--vYwG9NnE V5-n\u0019&BV5rN7N55.H#-*p-\u001cwU&<dML";
        objectArray[53] = "\u00106\u000e*X~Yw\u001e-$%Fa\u0010+M)\u007fo\u0010;IO\u001dw\u001a7Ip@t\u0011:$";
        objectArray[54] = "N\u0004>\u00189*BHwI\u0002<SWbJUk\t\u0007?&y5^AeEyiXU";
        objectArray[55] = "CoV\u00161N\u0014+ACH\u0429xi\f\u001f&I\u0006>H\bs";
        objectArray[56] = "tI\u0014=Ng}H\u0013P\u0010`1\u0018J<\"2vA\u001dauqs@\u0013k\r}?\tBP";
        objectArray[57] = "\u0001dswZ\"\bet\u001a\u0004%D5-v6v\u0001lz\u001aXw_5{t\u0007+F(J#\u001a8Q9 ![*FU";
        objectArray[58] = "/oP\u0006N\u0012##\u0019Wu\u00042<\fT\"ShlR8\u000e\r?*\u000b[\u000eQ9>";
        objectArray[59] = "%\u001c\u000eGk\u0010l]\u001e@\u0017_}H\tFPO\u0014\u0010\u0005EfL+M\u0006Nk!%\u001c\u000eGk\u0010l]\u001e@\u0017";
        objectArray[60] = "?\u0013E`\u001dj8\u001bB,\"\u0240C\u0001\u000b?\\gy\r\u001e1L\u000b!\u0011\u0018 N1-\u0004\u00160\"w}[GeZ{1\u0012\u0016^";
        objectArray[61] = "}3S/E\u00187&\u000e(%:\n\u0017&^a|}3S/E\u00187&\u000e(";
        objectArray[62] = "ub`\u001f0\u000e\"&wJI\u0019Nd|\u0001+L4aw\u001b%";
        objectArray[63] = "0\u0015M\u00138c9\u0014J~mhd@\u0018)=10\u001et\u0007c5r\u0018\t\u0013{pe";
        objectArray[64] = "i\b\u001b'\u00145#\u001dF t< \u000bB{\u000fQfFLn\u001650\u001aPqtm(\u0018ZrK0+\u0013W\u001f";
        objectArray[65] = "\u001dk#&Z[J/4s#\u0431&=)*BGG*{'R";
        objectArray[66] = "Ue\rg;\u0016Z>Hb[\u0011EL\u0015m7\u001dWi\u0015a[IEs\u0018`1K\u0004a\u000f\fg\u0001Pr\u001c3:\u0002[\u007fq";
        objectArray[67] = "7\ft=;,2\u0007n3\u0007-a\u000bD>k:a\u0011\u0004cv8}\u001a;>u3pw?$w40\r:/m:\f";
        objectArray[68] = "kju\u0003\u001f\u00051l/\u0003b\u0005m2\u007fD<\u0002m({8\u0000\u0019h+z\u0002\f\ff;\u0016";
        objectArray[69] = "F.i\\\u001ahAr,Rs\u02e0>xfG\u00121\u0001})P\u0001\fRd|LN3W+k_s";
        objectArray[70] = "L4\u000f\\\u0010\u001f\u0014k\u0018\\}\u03b0p(@\u0006\f\u0013\u001e(\u0018\u001d\u0010\u007f\u001d\"\u0017_E\u001d\u0010#\u0003_}";
        objectArray[71] = "X\\\"Nfc\u0003P,G\u001bsTFRKcaE:sU\"%VT-Bfz9";
        objectArray[72] = "2oo*\u0006\u0010,k+flM%m31\u0000\u007fq,hkS(3v?-\u000fK3*99lQ(-(j\u0011E0h?V";
        objectArray[73] = "R\u001c\u0014+!t\u0005X\u0003~X\u0154i\u001a\b5:6\u0013\u001f\u0003/4";
        objectArray[74] = "4Y[TH\u0005,O^A8\u0012PRQFY\u0003oW\u001eQJ><NKM\u0005\u00019\u0001\\^8";
        objectArray[75] = "6>0P.9w&&\u0013Smj\"/\u0007\u0004:4uwkj22\"p\u0001c35";
        objectArray[76] = "pR\u0006:v\"'\u0016\u0011o\u000f\u01d0KT\u001a$m`1Q\u0011>c";
        objectArray[77] = "Tc]BrS\u0003'J\u0017\u000bDoaA\u0012pQT!\u0001Bp-P%\u0004Ww\u0016\u0010eTW\u000b";
        objectArray[78] = "\u0006W!\u0018\b]Y\u000b8\u00059]^\u0005\"\u0014n\r\u0006Wzx\u0000\fX\bw\u0016_PA\u0015";
        objectArray[79] = "yjQ_uc..F\n\f\u0294BlMAn!8iF[`";
        objectArray[80] = "\u0010\u000b^\u001f\"\u0005\u0016\u0019]\u0016\u001e\u0451o\u0014Q\u001cr\u0006P\u0012C\u001f{";
        objectArray[81] = "q\u0014\u0006ZE`&P\u0011\u000f<\u01f3J\u0015\u0010ZMsuH\u0013Q@\u001e";
        objectArray[82] = "\u0015/9\u0018\u0010\u000e\u0010+/[,\u0015\u001e# \u001cP\u0002\t\u0017,\u001bP\u000e\u0015#:gK\u0010\u0012t/_O\u0012B!A\n\\\u0006Ot#\u0007]\u0012OL";
        objectArray[83] = "Ap$\u0001\tH\u001b)8Q4\u0572{*/TEDDw,_H)";
        objectArray[84] = "YqvaV@\u0007f2>9@^s01CB95>6HC\u0006h==E.YqvaV@\u0007f2>9";
        objectArray[85] = "BLur\u001b\u0018N\u0000<# \u000e_\u001f) wY\u0005OuL[\u0007R\t./[[T\u001d";
        objectArray[86] = "Ku.WU\u001a\u001b#-\u0013m\u02ed+s4]RIK+kJR";
        objectArray[87] = "m\u0003T\u007f\u0019xwO\u0005twgsNRxw\u007ffRJxMss\\Z\u0014\u000e}(H\bi\u001aem_4";
        objectArray[88] = "i,\u0012\u001fuNit\t\u0003\u0019E~n\u0017\tuw**OP( jrK\u0015%]~j\u000e\u0002\u0019Ys.\fRdMkk\u001bn`@/iK\u0013tXj~w\u0014'Eb~\u0019\u0014\u007f^~\u0012";
        objectArray[89] = "M)9DEZ\u0017p%\u0014x\u013ewu%\u0005C\u0006\u0016/|\u0019\u0013";
        objectArray[90] = "y%]+A\u0016##\u0007+<\u0006r~C}{\u0016\u001bxLqB\u0014!tY\u007fRxy%]+A\u0016##\u0007+<";
        objectArray[91] = "]E(_<]\u0005\u001a?_Q\u0293a\u001f(\u000e P^B+\u0005-=";
        objectArray[92] = "mX\u0001*\u001a\u0007p\u001eSs%\u0014m^D$C\u0003LE[$`\u001et@_2%\u0001h\u001bP/W\u0015n\u001fZI";
        objectArray[93] = "-(%\u001a\u007fxzl2O\u0006\u03f4\u0016)3\u001awk)t0\u0011z\u0006";
        objectArray[94] = "\u0001,J9\u0018\f\b-MTF\u000bD}\u00148t]\u0006!Nh#\u0004J|\r8\u0019\b_r\u001dT";
        objectArray[95] = "`+\u0004@{%ghHP\u001f\u01e0\u0005e\tSn6:8\nXc";
        objectArray[96] = "\u0002X]y\\\u0018\rX_\"m\u00aak\u0002R!U\u000fS\u0006Pq\u0000a";
        objectArray[97] = "n\u0001\u0019EY_?T\u0002FaY\u007fb\u0001V\u000e\\iRf\u0005\u0010VuSYX\u0013]x>";
        objectArray[98] = "{TH\u00015pf\u000f\u000b\\_qmTR\u0019_eg_UX``(HFe2y~\t\f\u0007?xj\t4";
        objectArray[99] = "\u000e\f\u0003g\u00108\u001b\u0007[aol\u000bj_w\u00142\u001dP\u001eo\u0002q";
        objectArray[100] = "^$,3n?A#.c\u000e\u04f61r'cok\u000ewht|V";
        Object[] objectArray2 = objectArray;
        objectArray[101] = "i{qv`\u0007#n,q\u0000)\u0010_\u0000\u0012G%\u0014\u0005q00[9a;%m\\";
    }

    private static Class calcClass_628(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoWalk.calcInt_854(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoWalk.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1884(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1885(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1886(long l, long l2) {
        int n = AutoWalk.calcInt_854(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoWalk.calcClass_628(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoWalk.calcClass_628(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoWalk.calcField_1884(clazz3, string2, clazz2)) != null) {
                    AutoWalk.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoWalk.calcField_1885(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoWalk.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoWalk.calcClass_628(735444511089999L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1884(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1885(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1886(long l, long l2) {
        int n = AutoWalk.calcInt_854(l, l2);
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
                clazz3 = AutoWalk.calcClass_628(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoWalk.calcClass_628(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoWalk.calcMethod_1884(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoWalk.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoWalk.calcClass_628(735444511089999L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoWalk.calcMethod_1885(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoWalk.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoWalk.calcClass_628(735444511089999L, 0L);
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

    private static MethodHandle calcMethodHandle_628(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f3' || c == 's' || c == 'I' || c == 'a') {
                field = AutoWalk.calcField_1886(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 's' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoWalk.calcMethod_1886(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_851(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoWalk.calcMethodHandle_628(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_962(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoWalk.class, "calcObject_850", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoWalk.class, "calcInt_853", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoWalk.class, "calcObject_851", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

