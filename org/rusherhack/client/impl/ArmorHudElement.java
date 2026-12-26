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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.Minecraft;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.Mode27;
import org.rusherhack.client.impl.Mode7;
import org.rusherhack.client.impl.Nametags;
import org.rusherhack.client.impl.PlayerviewHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class ArmorHudElement
extends ResizeableHudElement {
    private final BooleanSetting booleanSetting;
    private final EnumSetting<Mode7> enumSetting;
    private final BooleanSetting booleanSetting_1;
    private double doubleValue;
    private final EnumSetting<Mode27> enumSetting_1;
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
     */
    @Override
    public void renderContent(RenderContext var1_1, double var2_2, double var4_4) {
        block22: {
            block24: {
                block23: {
                    var6_6 = ArmorHudElement.longValue ^ 25183468007455L;
                    var13_7 = this;
                    var2_3 = ((Mode7)var13_7.enumSetting.getValue()).equals((Object)Mode7.X);
                    var8_8 = PlayerviewHudElement.getSettingArray_25();
                    v0 = ((Mode27)var13_7.enumSetting_1.getValue()).equals((Object)Mode27.OFF);
                    if (var8_8 == null) {
                        v0 = v0 == 0 ? 2 ^ 3 : 0;
                    }
                    var3_9 = v0;
                    v1 = var13_7;
                    v1.getRenderer();
                    var4_5 = v1.getFontRenderer();
                    v2 = var1_1;
                    var1_1 = v2.pose();
                    var5_10 = v2.graphics();
                    v1.doubleValue = var10_11 = var4_5.getFontHeight();
                    v3 = ((Boolean)v1.booleanSetting.getValue()).booleanValue();
                    if (var8_8 != null) break block23;
                    if (v3 == 0) break block24;
                    v3 = var2_3;
                }
                if (v3 != 0) {
                    var9_12 = Globals.Minecraft.method_22683();
                    v4 = var13_7;
                    v4.setStartX((double)var9_12.method_4486() / 2.0 + 11.0);
                    8130658646176320264L ^ var6_6;
                    v4.setStartY((double)(var9_12.method_4502() - 55) - (var3_9 != 0 ? var10_11 + 1.0 : 0.0) - (double)var13_7.getInt_94());
                }
            }
            var1_1.pushMatrix();
            var9_13 = 3 ^ 3;
            var12_14 = PlayerUtils.getArmorStacks().iterator();
            block0: while (true) {
                v5 = var12_14;
                while (v5.hasNext()) {
                    this = var12_14.next();
                    if (var8_8 != null) break block22;
                    v6 = var2_3;
                    if (var8_8 == null) {
                        v6 = v6 != 0 ? var9_13 : 0;
                    }
                    var14_15 = v6;
                    v7 = var2_3;
                    if (var8_8 != null) ** GOTO lbl54
                    if (v7 == 0) {
                        v7 = var9_13;
                    } else {
                        v7 = var3_9;
lbl54:
                        // 2 sources

                        if (var8_8 == null) {
                            v7 = v7 != 0 ? (int)var10_11 + (2 ^ 3) : 0;
                        }
                    }
                    var15_16 = v7;
                    var18_19 = this;
                    v8 = ((ItemStack)var18_19).method_7960();
                    var9_13 += 19;
                    if (var8_8 == null) {
                        if (v8 != 0) {
                            v5 = var12_14;
                            continue;
                        }
                        var24_23 = var15_16;
                        var23_22 = var14_15;
                        var22_21 = this;
                        var21_20 = var5_10;
                        var21_20.method_51427((ItemStack)var22_21, var23_22, var24_23);
                        var31_28 = var15_16;
                        var30_27 = var14_15;
                        var29_26 = this;
                        var28_25 = Globals.Minecraft.font;
                        var27_24 = var21_20;
                        var27_24.method_51431(var28_25, (ItemStack)var29_26, var30_27, var31_28);
                        v8 = var3_9;
                    }
                    if (var8_8 == null) {
                        if (v8 == 0) {
                            v5 = var12_14;
                            continue;
                        }
                        var34_29 = this;
                        v8 = (int)(ItemUtils.getDurability((ItemStack)var34_29) * 100.0f);
                    }
                    v9 = var16_17 = v8;
                    if (var8_8 == null) {
                        if (v9 < 0) continue block0;
                        v9 = (int)((Mode27)var13_7.enumSetting_1.getValue()).equals((Object)Mode27.PERCENTAGE);
                    }
                    if (var8_8 != null) ** GOTO lbl93
                    if (v9 != 0) {
                        v10 = String.valueOf(var16_17);
                    } else {
                        var37_30 = this;
                        var40_31 = this;
                        v9 = ((ItemStack)var37_30).method_7936() - ((ItemStack)var40_31).method_7919();
lbl93:
                        // 2 sources

                        v10 = String.valueOf(v9);
                    }
                    var17_18 = v10;
                    v11 = var2_3;
                    v12 = var14_15;
                    if (var8_8 != null) ** GOTO lbl113
                    if (v11 != 0) {
                        1169565020174842889L ^ var6_6;
                        v13 = (double)(v12 + 8) - var4_5.getStringWidth(var17_18) / 2.0;
                        v14 = var2_3;
                    } else {
                        7214510047854495115L ^ var6_6;
                        v11 = 19;
lbl113:
                        // 2 sources

                        v13 = v12 + v11;
                        v14 = var2_3;
                    }
                    if (v14 != 0) {
                        v15 = (double)var15_16 - var10_11 - 1.0;
                        v16 = this;
                    } else {
                        v15 = var15_16 + 3;
                        v16 = this;
                    }
                    var43_32 = v16;
                    var4_5.drawString(var17_18, v13, v15, Nametags.calcInt_1283((ItemStack)var43_32));
                    if (var8_8 != null) break block0;
                    continue block0;
                }
                break;
            }
            var1_1.popMatrix();
        }
    }

    public ArmorHudElement() {
        long l = longValue ^ 0x575EFB21F27EL;
        long cfr_ignored_0 = 0x7CA0D7C733F5A1DAL ^ l;
        super("Armor");
        ArmorHudElement armorHudElement = this;
        long cfr_ignored_1 = 0x426A169FCD9C1707L ^ l;
        this.enumSetting_1 = new EnumSetting<Mode27>("Durability", Mode27.OFF);
        ArmorHudElement armorHudElement2 = this;
        long cfr_ignored_2 = 0x37477C2BB728641DL ^ l;
        armorHudElement.enumSetting = new EnumSetting<Mode7>("Axis", Mode7.X);
        ArmorHudElement armorHudElement3 = this;
        long cfr_ignored_3 = 0x36F822985AA6FA1EL ^ l;
        this.booleanSetting = new BooleanSetting("HotbarLock", (2 ^ 3) != 0).setVisibility(() -> {
            long l = longValue ^ 0x16E05EB02815L;
            return ((Mode7)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode7.X);
        });
        ArmorHudElement armorHudElement4 = this;
        long cfr_ignored_4 = 0x6D3D6A2E96ED0948L ^ l;
        this.booleanSetting_1 = new BooleanSetting("AutoAdjust", (4 ^ 5) != 0).setVisibility(() -> {
            long l = longValue ^ 0xBA446D0AD7L;
            return ((Mode7)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode7.X);
        });
        long cfr_ignored_5 = 0x91F033A82EC7547L ^ l;
        ArmorHudElement armorHudElement5 = this;
        armorHudElement5.doubleValue = 9.0;
        armorHudElement5.setDescription(MathUtils.calcString_1248("HNy\u0006}TqIn\u0006hN}R<RtC<VpGeCn\u0006uU<EiTnCrRp_<QyGnOrA"));
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[5 >> 3] = this.booleanSetting_1;
        armorHudElement5.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[2 & 5] = this.enumSetting_1;
        settingArray2[5 >> 2] = this.enumSetting;
        settingArray2[2] = this.booleanSetting;
        this.registerSettings(settingArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getWidth() {
        long l = longValue ^ 0x6699E7F6E330L;
        Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
        if (((Mode7)((Object)this.enumSetting.getValue())).equals((Object)Mode7.X)) {
            return 76.0;
        }
        ArmorHudElement armorHudElement = this;
        if (settingArray == null) {
            if (((Mode27)((Object)armorHudElement.enumSetting_1.getValue())).equals((Object)Mode27.OFF)) return 19.0;
            armorHudElement = this;
        }
        double d = armorHudElement.doubleValue;
        return 19.0 + d;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getHeight() {
        long l = longValue ^ 0x78D79BAA56DAL;
        Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
        if (((Mode7)((Object)this.enumSetting.getValue())).equals((Object)Mode7.Y)) {
            return 76.0;
        }
        ArmorHudElement armorHudElement = this;
        if (settingArray == null) {
            if (((Mode27)((Object)armorHudElement.enumSetting_1.getValue())).equals((Object)Mode27.OFF)) return 19.0;
            armorHudElement = this;
        }
        double d = armorHudElement.doubleValue;
        return 19.0 + d;
    }

    @Override
    public boolean shouldUpdateAlignment() {
        return (3 ^ 3) != 0;
    }

    private int getInt_94() {
        int n;
        int n2;
        Setting[] settingArray;
        long l;
        block20: {
            block21: {
                int n3;
                block22: {
                    int n4;
                    block23: {
                        int n5;
                        LivingEntity class_13092;
                        LocalPlayer class_7462;
                        ArmorHudElement armorHudElement;
                        block16: {
                            block17: {
                                int n6;
                                block18: {
                                    block19: {
                                        l = longValue ^ 0x1A08514BD9F3L;
                                        settingArray = PlayerviewHudElement.getSettingArray_25();
                                        armorHudElement = armorHudElement;
                                        int n7 = ((Boolean)armorHudElement.booleanSetting_1.getValue()).booleanValue();
                                        if (settingArray == null) {
                                            if (n7 == 0) {
                                                return 3 >> 2;
                                            }
                                            n7 = 0;
                                        }
                                        n2 = n7;
                                        Minecraft class_3102 = Globals.Minecraft;
                                        class_7462 = class_3102.player;
                                        if (settingArray != null) break block16;
                                        LocalPlayer ChatTypeDecoration = class_7462;
                                        if (((Player)ChatTypeDecoration).method_68878()) break block17;
                                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                                        TagKey class_68622 = FluidTags.WATER;
                                        LocalPlayer class_7464 = MonsterRoomFeature.player;
                                        n6 = ((Entity)class_7464).method_5777(class_68622);
                                        if (settingArray != null) break block18;
                                        if (n6 != 0) break block19;
                                        Minecraft SaveAllCommand = Globals.Minecraft;
                                        class_7462 = SaveAllCommand.player;
                                        if (settingArray != null) break block16;
                                        LocalPlayer class_7465 = class_7462;
                                        Minecraft class_3105 = Globals.Minecraft;
                                        LocalPlayer class_7466 = class_3105.player;
                                        Minecraft SaveOffCommand = Globals.Minecraft;
                                        LocalPlayer class_7467 = SaveOffCommand.player;
                                        if (Math.min(((Entity)class_7465).method_5669(), ((Entity)class_7466).method_5748()) >= ((Entity)class_7467).method_5748()) break block17;
                                    }
                                    long cfr_ignored_0 = 0x456974CB53DD67DFL ^ l;
                                    n6 = 10;
                                }
                                n2 = n6;
                            }
                            Minecraft SaveOnCommand = Globals.Minecraft;
                            LocalPlayer class_7468 = SaveOnCommand.player;
                            class_7462 = ((Entity)class_7468).method_5854();
                        }
                        armorHudElement = class_7462;
                        n = class_7462 instanceof LivingEntity;
                        if (settingArray != null) break block20;
                        if (n == 0) break block21;
                        LivingEntity class_13093 = class_13092 = (LivingEntity)armorHudElement;
                        int n8 = ((Entity)class_13093).method_5709();
                        if (settingArray == null) {
                            if (n8 != 0) {
                                LivingEntity class_13094 = class_13092;
                                n8 = (int)(class_13094.method_6063() + 0.5f) / 2;
                            } else {
                                n8 = 0;
                            }
                        }
                        int n9 = n5 = n8;
                        if (settingArray == null) {
                            long cfr_ignored_1 = 0x4C9890DF325F98F2L ^ l;
                            if (n9 > 30) {
                                long cfr_ignored_2 = 0x705D8F98044686F6L ^ l;
                                n5 = 30;
                            }
                            n9 = (int)Math.ceil((double)n5 / 10.0);
                        }
                        n4 = n9;
                        n3 = n5;
                        if (settingArray != null) break block22;
                        if (n3 != 0) break block23;
                        n3 = Globals.Minecraft.gameMode.method_2908() ? 1 : 0;
                        if (settingArray != null) break block22;
                        if (n3 != 0) {
                            n4 = 3 >> 1;
                        }
                    }
                    long cfr_ignored_4 = 0x5B95A020B478C75CL ^ l;
                    cfr_ignored_4 = 0x5B95A020B478C75CL ^ l;
                    n3 = n2 + 10 * n4 - 10;
                }
                return n3;
            }
            Minecraft NetherFortressStructure = Globals.Minecraft;
            LocalPlayer MessageSignature = NetherFortressStructure.player;
            n = ((Player)MessageSignature).method_68878() ? 1 : 0;
        }
        if (settingArray == null) {
            if (n != 0) {
                long cfr_ignored_5 = 0x3A2815FEC9B25A12L ^ l;
                return -16;
            }
            n = n2;
        }
        return n;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ArmorHudElement.longValue = VectorUtil.calcUtil3_2(-3825252524941286946L, 5377512742088593973L, MethodHandles.lookup().lookupClass()).calcLong_10(162854163772192L);
                        ArmorHudElement.listOfObject = new Object[111];
                        ArmorHudElement.listOfString_2 = new String[111];
                        ArmorHudElement.doVoid_1080();
                        ArmorHudElement.map = new HashMap<K, V>(13);
                        var11 = ArmorHudElement.longValue ^ 129656754168927L;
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
                        var20_3 = new String[6];
                        var18_4 = 0;
                        var17_5 = "Q7\u008cn\u00a0\u009d\u0093\u00a8?\u00a6\u0086_kekN`\u00f1\u001bgkmi>\u009a\u0018SUf\u00c3\u00f1\u0099\u0010\u00e3\u00947\u00a0\u00b3\u00ab\u008aH\u00bc\u00c4\u00df\u00b4\u000b\u000e\u00dc%P\u0016Y\u0083n;{_\u00e5\u00f3\u00fc>\u0001\u0010`\u00fa4\u00c5\u000bK\u00f0\u00c3\u00a2H\u00f6>\u00ae\u00bc\u00e1\u00fd\u00e2\u00fb7'\u00ce\u001f\u008fPp93\u00c5\u00d0\u00eb( \u009aeX\u00de\u001b\u00ab\u00ff\u00d3\u0099\u0094\u00ab\u00a0-\u0000\u0004\u00f6\u00a9\u00b1\u0080v\u00c7\u00bf\u00c6\u009c\u00da\u00fb\u000b\u00ea\u00bbVQx\u001b\u009a\u0017 5Nm&\u007fp\u00b8`\u001dx\n\u0083\u00a7g\u00b8\u00bd\u00b7\u00be\u00f2\u00a7d\u00c6\u00eb\u00f5\u00bdV}\u00fa2\u00b2\u0015\u00ba";
                        var19_6 = "Q7\u008cn\u00a0\u009d\u0093\u00a8?\u00a6\u0086_kekN`\u00f1\u001bgkmi>\u009a\u0018SUf\u00c3\u00f1\u0099\u0010\u00e3\u00947\u00a0\u00b3\u00ab\u008aH\u00bc\u00c4\u00df\u00b4\u000b\u000e\u00dc%P\u0016Y\u0083n;{_\u00e5\u00f3\u00fc>\u0001\u0010`\u00fa4\u00c5\u000bK\u00f0\u00c3\u00a2H\u00f6>\u00ae\u00bc\u00e1\u00fd\u00e2\u00fb7'\u00ce\u001f\u008fPp93\u00c5\u00d0\u00eb( \u009aeX\u00de\u001b\u00ab\u00ff\u00d3\u0099\u0094\u00ab\u00a0-\u0000\u0004\u00f6\u00a9\u00b1\u0080v\u00c7\u00bf\u00c6\u009c\u00da\u00fb\u000b\u00ea\u00bbVQx\u001b\u009a\u0017 5Nm&\u007fp\u00b8`\u001dx\n\u0083\u00a7g\u00b8\u00bd\u00b7\u00be\u00f2\u00a7d\u00c6\u00eb\u00f5\u00bdV}\u00fa2\u00b2\u0015\u00ba".length();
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
                            var20_3[var18_4++] = ArmorHudElement.calcString_1116(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u001e\u009f\u009d\u00184\u00a0X,C\u00a9\u00ef4\u009f\u00e9\u0091ft\u007f|w\u001aX\u0099+\u0010\u0098\u00eaP-\u00ac\u0082\u00b7\u00fb}\u00ea\u00a0 \u00aa}\u00c0\u00e6";
                            var19_6 = "\u001e\u009f\u009d\u00184\u00a0X,C\u00a9\u00ef4\u009f\u00e9\u0091ft\u007f|w\u001aX\u0099+\u0010\u0098\u00eaP-\u00ac\u0082\u00b7\u00fb}\u00ea\u00a0 \u00aa}\u00c0\u00e6".length();
                            var16_7 = 24;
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
                            var20_3[var18_4++] = ArmorHudElement.calcString_1116(var21_9).intern();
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
                ArmorHudElement.listOfString = var20_3;
                ArmorHudElement.listOfString_1 = new String[6];
                ArmorHudElement.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[8];
                var3_13 = 0;
                var4_14 = "\u0002\u0085\u00db\u00fc\u00b6E\u0087\u00eds'\u00a9i\u009b\u00f2\u00efT9\u00a7}\u00de\u001d\u001f\u00fd\u00b7\u001c\u00e5\u00b0\u00e7q\u0086\u00e1\u0083>\u00f5tm\u00a34;\u007f\u0097\u00ea\u001ez\u009f\u00ed\u0010\u008d";
                var5_15 = "\u0002\u0085\u00db\u00fc\u00b6E\u0087\u00eds'\u00a9i\u009b\u00f2\u00efT9\u00a7}\u00de\u001d\u001f\u00fd\u00b7\u001c\u00e5\u00b0\u00e7q\u0086\u00e1\u0083>\u00f5tm\u00a34;\u007f\u0097\u00ea\u001ez\u009f\u00ed\u0010\u008d".length();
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
                    var4_14 = "\u00bf E\u0081*17F\u00f9\u00ee(>9\u00dc\u00b8\u00e6";
                    var5_15 = "\u00bf E\u0081*17F\u00f9\u00ee(>9\u00dc\u00b8\u00e6".length();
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
        ArmorHudElement.listOfLong = var6_12;
        ArmorHudElement.listOfInteger = new Integer[8];
        ArmorHudElement.listOfString[0] = "\u00c4\u0097=\u00c1(y\u00cf\u00be\u00a3\u008b\u009a\u00ba\u00aa6\u00e7\u00b7";
        ArmorHudElement.listOfString[1] = "\u0093\u00b9\r\u00aa\u0085C\u00ec\u00fa";
        ArmorHudElement.listOfString_2[4] = "java/lang/Boolean";
        ArmorHudElement.listOfString_2[8] = "java/lang/Double";
        ArmorHudElement.listOfString_2[12] = "java/lang/Float";
        ArmorHudElement.listOfString_2[16] = "java/lang/Integer";
        ArmorHudElement.listOfString_2[38] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_515(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1116(byte[] byArray) {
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

    private static String calcString_1117(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2B91;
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
            ArmorHudElement.listOfString_1[n2] = ArmorHudElement.calcString_1116(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1360(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ArmorHudElement.calcString_1117(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1554(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1349(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x74BE;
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
            ArmorHudElement.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1350(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ArmorHudElement.calcInt_1349(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1555(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1351(long l, long l2) {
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
            case 0 -> 6;
            case 1 -> 27;
            case 2 -> 53;
            case 3 -> 28;
            case 4 -> 61;
            case 5 -> 18;
            case 6 -> 5;
            case 7 -> 46;
            case 8 -> 54;
            case 9 -> 20;
            case 10 -> 13;
            case 11 -> 34;
            case 12 -> 47;
            case 13 -> 49;
            case 14 -> 56;
            case 15 -> 0;
            case 16 -> 57;
            case 17 -> 7;
            case 18 -> 16;
            case 19 -> 26;
            case 20 -> 44;
            case 21 -> 24;
            case 22 -> 32;
            case 23 -> 29;
            case 24 -> 43;
            case 25 -> 42;
            case 26 -> 52;
            case 27 -> 38;
            case 28 -> 11;
            case 29 -> 50;
            case 30 -> 58;
            case 31 -> 10;
            case 32 -> 60;
            case 33 -> 15;
            case 34 -> 25;
            case 35 -> 9;
            case 36 -> 23;
            case 37 -> 19;
            case 38 -> 63;
            case 39 -> 51;
            case 40 -> 21;
            case 41 -> 8;
            case 42 -> 14;
            case 43 -> 59;
            case 44 -> 1;
            case 45 -> 33;
            case 46 -> 36;
            case 47 -> 55;
            case 48 -> 39;
            case 49 -> 4;
            case 50 -> 22;
            case 51 -> 62;
            case 52 -> 45;
            case 53 -> 40;
            case 54 -> 37;
            case 55 -> 30;
            case 56 -> 35;
            case 57 -> 41;
            case 58 -> 2;
            case 59 -> 17;
            case 60 -> 12;
            case 61 -> 3;
            case 62 -> 48;
            default -> 31;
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
        ArmorHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1080() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "NEG\rY<NEPQU3T\u000ePOU&S\u007f\u0000\u0017\fc";
        objectArray[1] = "\t#K2\u0003\u007f\t#\\n\u000fp\u0013h\\p\u000fe\u0014\u0019\t$X$";
        objectArray[2] = "r\u001eV5(\u0000r\u001eAi$\u000fhUAw$\u001ao$\u0015/s";
        objectArray[3] = "\u000ediX\u001c\u0002\u000ed~\u0004\u0010\r\u0014/~\u001a\u0010\u0018\u0013^,DH\\";
        objectArray[4] = Boolean.TYPE;
        ArmorHudElement.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "\u001fN&+q=\u001fN1w}2\u0005\u00051i}'\u0002ta4,";
        objectArray[6] = "\u0004,~\"V*\u0004,i~Z%\u001egi`Z0\u0019\u0016<?\r";
        objectArray[7] = "[Tt'\u0014BP[ehwOE]";
        objectArray[8] = Double.TYPE;
        ArmorHudElement.listOfString_2[8] = "java/lang/Double";
        objectArray[9] = "K.e#>~W4g\u007f$jG7,n#yArqh8\u007fM2e#\u001fnP(kc+";
        objectArray[10] = "*2W71I!=FxPG*6B\"";
        objectArray[11] = "y\u00031#Q?y\u0003&\u007f]0cH&a]%d9t>\fo";
        objectArray[12] = Float.TYPE;
        ArmorHudElement.listOfString_2[12] = "java/lang/Float";
        objectArray[13] = "N^GD2\u0010RDE\u0018(\u0004BG\u000e\t,\fDBTD)\bQ@\u000e\u051e";
        objectArray[14] = "_a1>=Z_a&b1UE*&|1@B[t%a";
        objectArray[15] = " Dl`\u0006P+K}/jS%I\u007f`F";
        objectArray[16] = Integer.TYPE;
        ArmorHudElement.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "\u001c'-\u0018\u007f\u001a\u0000=/De\u000e\u0010>dUb\u001d\u0016{9Sy\u001b\u001a;-\u0018O\u0000\u001c9/Wc<\u0016!>_c\b";
        objectArray[18] = "Dmi\u001b\u0002JXwkG\u0018^Ht V\u001cVNqz\u001b\u0011OB1IY\u001f]Js}";
        objectArray[19] = "atb@\u0002\u0017}n`\u001c\u0018\u0003mm+\r\u001c\u000bkhq@\u0019\u000f~j+\u044b";
        objectArray[20] = "HbRx{&a[Nbyz{O^a2k|\\X$omgZTd{&@KI~uft\u0015";
        objectArray[21] = "^\\@4?\u0015BFBh%\u0001RE\ty\"\u0012T\u0000T\u007f9\u0014X@@4\b\u000eDCt\u007f9\u0014X@@";
        objectArray[22] = "/m(%j\u001c3w*yp\b#taht\u0000%q;%q\u00040sa\u00e8";
        objectArray[23] = "Y\u0002\u000b\n/^E\u0018\tV5JU\u001bBG1BS\u001e\u0018\n4FF\u001cB\u0202";
        objectArray[24] = "lXZ#4\u001fpBX\u007f.\u000b`A\u0013n*\u0003fDI#'\u001aj\u0004Oh(\u000efX\u0013D\u0014\u000fmNX\u007f'\boO\u000fI";
        objectArray[25] = "+a9T/\u001f7{;\b5\u000b'xp\u00191\u0003!}*T<\u001a-=,\u001f3\u000e!ap3\u000f\u000f*w;\b8\u0018vW";
        objectArray[26] = "\u0006\u0000\u0005PDm\u001a\u001a\u0007\f^y\n\u0019L\u001dZq\f\u001c\u0016PWh\u0000\\\u0017\n_t\u001a\\2\u0012Wa\f\u00007\n_t\u001a";
        objectArray[27] = "\u0019SIrI0\u0007[S=+,\u0000F";
        objectArray[28] = "1w0;%Q3iyX.J,l/&7\f8V#t,U";
        objectArray[29] = "V2\u0007\u00104|]=\u0016_IdN:\u001f\u0016";
        objectArray[30] = "hS+,\u001e\u001fhS<p\u0012\u0010r\u0018<n\u0012\u0005uin2GG";
        objectArray[31] = "D{\u007f\"6\u0002Xa}~,\u0016Hb6o(\u001eNgl\"%\u0007B'ji*\u0013N{6^!\u0019OljO+\u0019_l`x";
        objectArray[32] = "\u000f.{7BY\u000f.lkNV\u0015eluNC\u0012\u0014<*\u001d";
        objectArray[33] = "j03h$\tv*14>\u001df)z%:\u0015`, h?\u0011u.z\u055c";
        objectArray[34] = "H\u0006\u001aw{nH\u0006\r+waRM\r5wtU<_n/>";
        objectArray[35] = "tShQn=hIj\rt)xJ!\u001cp!~O{Q}8r\u000f}\u001ar,~S!\u0019s&o\u000fF9s&osj\u0011x-iD}";
        objectArray[36] = "&E\"@Wi8M8\u000f0h)V5U\u0016n";
        objectArray[37] = "\u0015Y*I\u0001+\u0015Y=\u0015\r$\u000f\u0012=\u000b\r1\bcmU[";
        objectArray[38] = Void.TYPE;
        ArmorHudElement.listOfString_2[38] = "java/lang/Void";
        objectArray[39] = "]=Q'z|A'S{`hQ$\u0018jd`W!B'iy[aPli}G=S'`|Va~|lL^*[lf}";
        objectArray[40] = "\u0007Y\u0014v\u000bz\u001bC\u0016*\u0011n\u000b@];\u0015f\rE\u0007v\u0018\u007f\u0001\u0005\u0006,\u0010c\u001b\u0005:,\u001cb=_\u001a4\n";
        objectArray[41] = "Z'nwtss\u001ermv/i\nbn=>n\u0019d+`8u\u001fhktsR\u000euqz3fP";
        objectArray[42] = "29\t\u0000+\f.#\u000b\\1\u0018> @M6\u000b8e\u001bZ0\u0015.e#O-\u0011\b?\u0007B*";
        objectArray[43] = "5lm\u000bit+dwD!t1no\u0003(oqOt\u0005+d>cH\u001f7q3d~\u0018";
        objectArray[44] = "v#P|Toj9R N{z:\u00191Ih|\u007fQ7Gnl#R|o\\|0C'T\u007fZ>Y4O}l#V0J\u007f";
        objectArray[45] = "e:E5qrL\u0003Y/s.V\u0017I,8?Q\u0004Oie9J\u0002C)qrm\u0013^3\u007f2YM";
        objectArray[46] = "i6$\u0011PDu,&MJPe/m\\NXc*7\u0011CAoj%ZCEs6&\u0011A^k)\"QF\u001fg6$\u0011g_e,\"QVcc\"&MG_e!";
        objectArray[47] = "{w\u0002?b)hj\u0007~\t4yze#o7y|R4\t;i?V3t=dvDN";
        objectArray[48] = "u\u0002\u0010\r\u007fS+[\u0010G\u001f\\'\b+Jun&\u0018\fVyZ0d\u000eXnLwY\u000f\\t^K\u001d\u001cKdH)\r\u000eT|5";
        objectArray[49] = "\f{\u000f\u0006\u0015\fVk]\u0017uXX|\u0004\u001c\u0019j\b0YGu\u0007P}\u001f\u0014\f\\\t9\u0006{";
        objectArray[50] = "'tQl_J!)A52Z-/B;uJD!P/\rB}7^mY$'tQl_J!)A52";
        objectArray[51] = "J{miP'\u0010k?x0s\u001e|fs\\AM06+\u0000\u0016Hkb*Vq\u0019\u007faq0";
        objectArray[52] = "E_\f/\u000et\u001bVM\"|~\u0014F\u00149\u0010LC\u000bLn| \u0012^J8\u001bq\u0006]\u0011^";
        objectArray[53] = "T_\"j\u00147\n\u0006\" t>\u0007E\u001c9\u0010,\u00079}`\u001fnV\b-2\u001a6j";
        objectArray[54] = "\u001c\u0011\u0011\n\fU\tA\u000e\u0018wY\u0015\u0000\u0017\u000e\u001bkD@GWwV\u0017\u0005H\u000fN@\u0019G\u001ci";
        objectArray[55] = "\"\u001ct\u001cG\u000e2\u0012~X97L\u0010q@\u0002\u0019%\u0000\u007fJF";
        objectArray[56] = "4W\u000eAf\u001b$Y\u0004\u0005\u0018#Z[\u000b\u001d#\f3K\u0005\u0017g";
        objectArray[57] = "N\u0007)i<\\V\u0003fc\u0000UP\bnsaQQassiJA\u0001&~r[*";
        objectArray[58] = "\u0018i,s~sDsy}\u0012a\u0012eKoho\u0019vOr~r\u001f\u0019s,|4\u0012wuqlm\u007f$sy~b\u0019`r(u\u000e";
        objectArray[59] = "\u0007B\"MZEDF5G$D]P<Ds\u0013\u0003\u0003a(\u0018ODL*GFF\u0005A";
        objectArray[60] = "\u0003\u0002\u0010#G9QGH#)1^BH6E\u0003\r\u0006\u0016j)dM]Z4N1Z\u0006EQ";
        objectArray[61] = "\u000ejnuf?[gud\r:\u0006vgba\bV3;>4_\u00125~`so\u00123}b\r9\rxm?ge\u0012u?\u0005g0\u00125a<q>Pa\u0007ob&Tl>yld\u0000\n~iq$\u0016hn{n<k";
        objectArray[62] = "?Wp0k\u001d9V&d\u0002G1I\u007flkK\bG\u007f|o-mE\u007f?dJ<Q|d\u0002";
        objectArray[63] = "63uAl1-4p[U=(`hK);.\rj\u001a.357c\u0018?6T";
        objectArray[64] = "uc%29Z~kihU\u0472Dneh;H)d&\"(";
        objectArray[65] = "wbd\tZ>s-'\u0010d8d0:\u000e\u0018/s\u00046\t\u0018#o0 u\u001a-x&gH\u001b)b4[\f\b>r\"9\u001c\u001a!j_";
        objectArray[66] = "L)F\u0002;R\u00103\u0013\fWCQ0\u00059+UJ?\u0015b4\u0010Ec\u0017\f2MU:z_4EG5\u001c\u001b5\u0014LYG\u0001=CG?\u0003\u0000lH+3\u0015\u001bhI\u0012%\u001bY</\u0016:\u0010\u000e;IR;A\u0005W";
        objectArray[67] = "o\u000flgz`0Te`E:3R\fw*&mR5a$d94fr<`4\rp|~4R^cdz9kHm&._";
        objectArray[68] = "{l\u0010IYpkb\u001a\r'tls\u001e\u0016\\\u0019*>\u001cM\u001b(zl\u0019\u0015'\"~jI\u0014@sji\u0012r";
        objectArray[69] = "[x\u001f\"\u007f9@u\u001a4@~$v\u001f#z?JpB3#RG*Nw-<Aw^.@";
        objectArray[70] = "RtSj_lVd\u0004*1nEh$3W}ry\f8\\{Enj3A=Hx\u0017o[hF\u0014";
        objectArray[71] = "\u001a0M\fby\u001e \u001aL\fo\r,/Nen\u001c\u0001t\u000fo~\f<\u0012Kn/\u0007P\r^po\u001d2\u001dLow`";
        objectArray[72] = "\u00117\u0003\u0013\u0000M\u001c%]h\u0000\u0017\u001c\"\u000e?WKL\u007f]hWO\u0017v\u0006\u0003\u001c\tI\u007f";
        objectArray[73] = "'\\7T&J!]a\u0000O\u0004'A!\b\b\u0014N\u001e7\u0001q\u001c)O#\u0002*z'\\7T&J!]a\u0000O";
        objectArray[74] = "\u000e5,?=X\u00161c5\u0001F\r(~EcN\u00031p$>[\u0005?\u0013";
        objectArray[75] = "[\u001d\u0018[U=\u0007\u0002\u0015\to2P\u0007\nV\u0003\u0000\u0002JQ\u000fo=R\u0002UWV+\\@\u00011";
        objectArray[76] = "B\u0015L6y\u0013I\u001d\u0000l\u0015\u0017sC\u0000'rA\u001e\u001d\u001e+x}B\u0000\u00020)\u0010\u001c\u001e\u000e:\u0015";
        objectArray[77] = "VWcd\u001b\"\u0013K4;|<AW\u001f%\u0006:FJ79\u0000\",M5*\u0016iF\u0011*'DS\u001cU0*\u00194IBk5|";
        objectArray[78] = "\u0002-\u0007<\u0004\u001cA)\u00106z\u0016T.\u001d>\u0016$\u0003hCiAs]?\u001b:\u0001\u001aHo\u0004(z";
        objectArray[79] = "Pw(J\u0014{\ngz[t/\u0004p#P\u0018\u001dT2}\u0006t \u0006u|QM6\b7(7";
        objectArray[80] = "xH9<T_h\u0013~-&6Z/O\u001b`2^:IVIS*\u001fvgY\bm\u000e";
        objectArray[81] = "\u0019Akl\n@DTmbiY\u0006JbK\u0000]\u0001Pr\u000e\u000bQ\u0012SaoVD\u0014]\u0002";
        objectArray[82] = "#\u0006\u0016_Hd3]QN:\u0012\u0002u+Z\u0007h&I\u001aJ\\/7";
        objectArray[83] = "9/G0\"\u00069zI2O\u02ebU<D>6Uh=@$$i";
        objectArray[84] = "L\u001dCAoZ@\u0013K\u0019\tU@\u0001i]l]W&\\NbYV}B\u0019nY\u0014\u0010Y\u001ekC-";
        objectArray[85] = "no\fM\u0001e3z\nCb|kg F\u001e~moeM\u0012mn|\u0004\u0010\u0007k`\u001f";
        objectArray[86] = "yx<\u0011+C:|+\u001bUB#j\"\u0018\u0002\u0015}=ztlW)z&E6G{k";
        objectArray[87] = "\u001fu\u00113f'\u0017pSk\u0003\u0129y|L|i\u007f\u0013 Sq;E\u0013uS1e|\u0005{\u0011e\u0003";
        objectArray[88] = "l9\u0003=\u0000ue;\u00128a)yq\u0004R^\u007f\u007f>Dc\u000e-zfx";
        objectArray[89] = "bm1\t\\Fie}S0\u00ddS7l\u0002\\D5smSW";
        objectArray[90] = "l\u0017z\u0007\n\u0018g\u001f6]f\u04b0]\u001a+\u001fY\u0010d\f%]\rv";
        objectArray[91] = "'fLVDm-%\u0006E8{ d)YCa'y\u0013YDqMd\u0007]\u0003or \u0007HR\u0000'fLVDm-%\u0006E8";
        objectArray[92] = "$\u0018,T\u0004qv]tTjyyXtA\u0006K)\u001b,\u0017j'\u007f@*@\rvkCq&";
        objectArray[93] = "\b\u0017>\u000657\u0018Ly\u0017Gk\u001eWj\b<\u0006X\u001ahS{7\bHm\u000bG=\fN=\n l\u0018Mfl";
        objectArray[94] = "a\u000eP'\u0013|;\u001e\u00026s(5\t[=\u001f\u001aeJ\u0004esta\u0013\u000b>\u0018?'M\u0002ZH&<K]=\u00192?\u0010;";
        objectArray[95] = "fMJF\u0017`oO[Cv:w\u000ewD\u0006&\u001eNZMH<y\u001fNN\u0013Z";
        objectArray[96] = "\u0002:/L\u0018r\t2c\u0016t\u03af37o\u0016\u001a`^=,\\\t";
        objectArray[97] = "62\\#N-u6K)0,l B*g{2r\u001cFI}t(XvI{w*";
        objectArray[98] = "F\u0001x\u001dv1\u001c\u0011*\f\u0016e\u0012\u0006s\u0007zWBE/P\u0016j\u0010\u0003,\u0006/|\u001eAx`";
        objectArray[99] = "\u0004\u0015\u0018\u007f\u0001-\u000f\u001dT%m\u04bb5\u001c\u001bw\u0014)\r\rKn\u0000";
        objectArray[100] = "\u0010i?bZfO26ee2@3;\u0018X:G>3~\u001c;\u00165_%\u00063A>9a\u0007bJR";
        objectArray[101] = ";\fLZ\u0013g0\u0004\u0000\u0000\u007f\u01f9\n\u0005OR\u0006c2\u0014\u001fK\u0012";
        objectArray[102] = "(&.\u0001-\u0003}+5\u0010F\u0006 :'\u0016*4p\u007f{Kyc+ 5\u001b|\tw?8IF\t\"?x\u0017\u007f\u001f,},q,\f4y!H:\u0002v-G\b*\u001f6;%\u00188\u0000.F";
        objectArray[103] = "8\u0010\u0011ow4<\u0000F/\u0019\"/\fd<b28\u0011P-x>$pKnwc/\u001eM3g:B\tD-b$ \u0019V2zY";
        objectArray[104] = "(xI<8PlnN'A\rTp\r.{L:vP>\"!7,\\z,O1qL#A";
        objectArray[105] = "\u0006y\u0014\u000eW\bZf\u0019\\m\u0007\rc\u0006\u0003\u00015_.X\\mY\u000b{X\u0002\n\b\u001fx\u0003d";
        objectArray[106] = ">?E6\u001c\tb Hd&\u00065%W;J4gh\u000em&\t7 \b:\u001f\u001f9b\\\\";
        objectArray[107] = "51\u0012\t\u000b. a\r\u001bp\"< \u0014\r\u001c\u0010maLPp->%K\fI;0g\u001fj";
        objectArray[108] = "^B%.K&ZRrn%0I^GlL1Xr\u001c-F!HNziGpC\"e|Y0Y@unF($";
        objectArray[109] = "09).\u007f$:1vl\u0012'0^+jh'%1hn\u007f-";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "`EL'\u0015h<_\u0019)yzjI> \u001fiGX\u0011(\u0019i\u0007\b\u0013-\u0015yaL\u0012|\u001e\u0015";
    }

    private static Class calcClass_967(long l, long l2) {
        Class<?> clazz = null;
        int n = ArmorHudElement.calcInt_1351(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ArmorHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2901(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2902(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2903(long l, long l2) {
        int n = ArmorHudElement.calcInt_1351(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ArmorHudElement.calcClass_967(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArmorHudElement.calcClass_967(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArmorHudElement.calcField_2901(clazz3, string2, clazz2)) != null) {
                    ArmorHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArmorHudElement.calcField_2902(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArmorHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArmorHudElement.calcClass_967(734444441136996L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2901(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2902(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2903(long l, long l2) {
        int n = ArmorHudElement.calcInt_1351(l, l2);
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
                clazz3 = ArmorHudElement.calcClass_967(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArmorHudElement.calcClass_967(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArmorHudElement.calcMethod_2901(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArmorHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArmorHudElement.calcClass_967(734444441136996L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArmorHudElement.calcMethod_2902(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArmorHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArmorHudElement.calcClass_967(734444441136996L, 0L);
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

    private static MethodHandle calcMethodHandle_967(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == '\u00c8' || c == 'Q' || c == 't') {
                field = ArmorHudElement.calcField_2903(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ArmorHudElement.calcMethod_2903(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1361(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ArmorHudElement.calcMethodHandle_967(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1556(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ArmorHudElement.class, "calcObject_1360", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ArmorHudElement.class, "calcInt_1350", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ArmorHudElement.class, "calcObject_1361", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

