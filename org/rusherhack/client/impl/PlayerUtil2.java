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
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.BlockStringsData;
import org.rusherhack.client.impl.HolderUtil2;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.LlamaUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.client.impl.events.game.EventPayload;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class PlayerUtil2
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BlockListSetting blockListSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final BooleanSetting booleanSetting_8;
    public static PlayerUtil2 playerUtil2;
    private final BooleanSetting booleanSetting_9;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean calcBool_88(Entity var1_1) {
        block17: {
            block18: {
                block21: {
                    block22: {
                        block19: {
                            block20: {
                                var2_2 = PlayerUtil2.longValue ^ 100536912495248L;
                                var4_3 = VoidUtil8.getInt_78();
                                v0 = this;
                                this = var1_1 /* !! */ ;
                                var1_1 /* !! */  = v0;
                                v1 = this instanceof Player;
                                if (var4_3 != 0) break block17;
                                if (!v1) break block18;
                                v1 = (Boolean)var1_1 /* !! */ .booleanSetting_5.getValue();
                                if (var4_3 != 0) break block17;
                                if (!v1) break block18;
                                v2 = (Boolean)var1_1 /* !! */ .booleanSetting_9.getValue();
                                if (var4_3 != 0) break block19;
                                if (!v2) break block20;
                                var6_4 = this;
                                var5_5 = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager();
                                v3 = ((IRelationManager)var5_5).isFriend((Entity)var6_4);
                                if (var4_3 != 0) break block21;
                                if (!v3) break block22;
                            }
                            v2 = true;
                        }
                        return v2;
                    }
                    v3 = false;
                }
                return v3;
            }
            v1 = this instanceof EndCrystal;
        }
        if (var4_3 == 0) {
            if (v1) {
                return (Boolean)var1_1 /* !! */ .booleanSetting_2.getValue();
            }
            var10_6 = this;
            var9_7 = LlamaUtil.llamaUtil;
            v1 = var9_7.isHostileMob((Entity)var10_6);
        }
        if (var4_3 == 0) {
            if (v1) {
                return (Boolean)var1_1 /* !! */ .booleanSetting_4.getValue();
            }
            var14_8 = this;
            var13_9 = LlamaUtil.llamaUtil;
            v1 = var13_9.isNeutralMob((Entity)var14_8);
        }
        if (var4_3 == 0) {
            if (v1) {
                return (Boolean)var1_1 /* !! */ .booleanSetting_6.getValue();
            }
            var18_10 = this;
            var17_11 = LlamaUtil.llamaUtil;
            v1 = var17_11.isPassiveMob((Entity)var18_10);
        }
        if (var4_3 == 0) {
            if (v1) {
                return (Boolean)var1_1 /* !! */ .booleanSetting_3.getValue();
            }
            v1 = (Boolean)var1_1 /* !! */ .booleanSetting_1.getValue();
        }
        if (var4_3 == 0) {
            if (v1) {
                var22_12 = this;
                var21_13 = LlamaUtil.llamaUtil;
                v1 = var21_13.isVehicleEntity((Entity)var22_12);
                if (var4_3 == 0) {
                    if (v1) {
                        return (boolean)(2 ^ 3);
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v1 = false;
            }
        }
        return v1;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventPayload(EventPayload var1_1) {
        block29: {
            block30: {
                block28: {
                    block27: {
                        block26: {
                            block25: {
                                block23: {
                                    block24: {
                                        block22: {
                                            var2_4 = PlayerUtil2.longValue ^ 15485157040980L;
                                            var5_5 = this;
                                            var1_2 = var1_1.getFloat_10();
                                            var4_6 = VoidUtil8.getInt_78();
                                            this = Globals.Minecraft.hitResult;
                                            if (this == null) break block22;
                                            var10_7 = Globals.Minecraft;
                                            v0 /* !! */  = var10_7.player;
                                            if (var4_6 != 0) break block23;
                                            if (v0 /* !! */  != null) break block24;
                                        }
                                        return;
                                    }
                                    v0 /* !! */  = var5_5.booleanSetting.getValue();
                                }
                                v1 = (Boolean)v0 /* !! */ ;
                                if (var4_6 == 0) {
                                    if (v1) {
                                        var13_8 = Globals.Minecraft;
                                        var16_9 = var13_8.player;
                                        var19_10 = ((LivingEntity)var16_9).method_6047();
                                        v1 = ItemUtils.isPickaxe(var19_10);
                                        if (var4_6 == 0) {
                                            if (!v1) {
                                                return;
                                            } else {
                                                ** GOTO lbl-1000
                                            }
                                        }
                                    } else lbl-1000:
                                    // 3 sources

                                    {
                                        v1 = (Boolean)var5_5.booleanSetting_8.getValue();
                                    }
                                }
                                if (var4_6 != 0) break block25;
                                if (!v1) break block26;
                                v1 = Globals.Minecraft.options.keyUse.method_1434();
                            }
                            if (v1) {
                                return;
                            }
                        }
                        v2 = this.method_17783();
                        v3 = HitResult.class_240.ENTITY;
                        if (var4_6 != 0) break block27;
                        if (v2 == v3) {
                            v4 = this;
                            if (var4_6 == 0) {
                                if (v4 instanceof EntityHitResult) {
                                    var7_11 = (EntityHitResult)this;
                                    if (!((Boolean)var5_5.booleanSetting_7.getValue()).booleanValue()) {
                                        return;
                                    }
                                    var25_16 = var5_5;
                                    var22_12 = var7_11;
                                    var6_13 = var22_12.method_17782();
                                    var26_15 = var6_13;
                                    if (!var25_16.calcBool_88(var26_15)) {
                                        return;
                                    }
                                    var8_17 = PlayerUtils.getBlockReach();
                                    var29_19 = Globals.Minecraft;
                                    var36_20 = 2 & 5;
                                    var35_21 = var1_2;
                                    var33_22 = var8_17;
                                    var32_23 = var29_19.method_1560();
                                    Globals.Minecraft.hitResult = var32_23.method_5745(var33_22, var35_21, var36_20);
                                    return;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            v4 = this;
                        }
                        if (var4_6 != 0) break block28;
                        v2 = v4.method_17783();
                        v3 = HitResult.class_240.BLOCK;
                    }
                    if (v2 != v3) break block29;
                    v4 = this;
                }
                if (var4_6 != 0) break block30;
                if (!(v4 instanceof BlockHitResult)) break block29;
                v4 = this;
            }
            var1_3 = (BlockHitResult)v4;
            if (!var5_5.blockListSetting.isToggled()) {
                return;
            }
            var6_14 = var1_3.method_17777();
            var40_24 = Globals.Minecraft;
            var43_26 = var40_24.level;
            var44_25 = var6_14;
            var8_18 = ((Level)var43_26).method_8320(var44_25);
            var39_27 = var8_18;
            if (var5_5.blockListSetting.contains(((BlockBehaviour.class_4971)var39_27).method_26204())) {
                Globals.Minecraft.hitResult = null;
            }
        }
    }

    public PlayerUtil2() {
        block4: {
            long l = longValue ^ 0x7321D09B0C44L;
            PlayerUtil2 playerUtil2 = object;
            long cfr_ignored_0 = 0x5A4B06940DDE2822L ^ l;
            long cfr_ignored_1 = 0x2659677413D5851CL ^ l;
            super("HitboxIgnore", "Ignore entity hitboxes when mining", ModuleCategory.MISC);
            PlayerUtil2 playerUtil22 = playerUtil2;
            long cfr_ignored_2 = 0x6EBB71928279E8C2L ^ l;
            playerUtil2.booleanSetting = new BooleanSetting("PickaxeOnly", 5 >> 2);
            PlayerUtil2 playerUtil23 = playerUtil2;
            long cfr_ignored_3 = 0x1285F4FA3E1932FCL ^ l;
            playerUtil22.booleanSetting_8 = new BooleanSetting("RightClickCompatibility", (4 ^ 5) != 0);
            PlayerUtil2 playerUtil24 = playerUtil2;
            long cfr_ignored_4 = 0x146D2F7011D133E8L ^ l;
            playerUtil2.booleanSetting_7 = new BooleanSetting("Entities", (4 ^ 5) != 0);
            PlayerUtil2 playerUtil25 = playerUtil2;
            long cfr_ignored_5 = 0x599F833A922D4E3BL ^ l;
            playerUtil2.booleanSetting_5 = new BooleanSetting("Players", 5 >> 2);
            PlayerUtil2 playerUtil26 = playerUtil2;
            long cfr_ignored_6 = 0x20F08F81559F15A0L ^ l;
            playerUtil2.booleanSetting_9 = new BooleanSetting("OnlyFriends", (3 ^ 3) != 0);
            PlayerUtil2 playerUtil27 = playerUtil2;
            long cfr_ignored_7 = 0x5DE212D8274F97AL ^ l;
            playerUtil2.booleanSetting_2 = new BooleanSetting("Crystals", 3 >> 1);
            PlayerUtil2 playerUtil28 = playerUtil2;
            long cfr_ignored_8 = 0x40AFDF24FD5F91C8L ^ l;
            playerUtil2.booleanSetting_4 = new BooleanSetting("Hostiles", (2 & 5) != 0);
            PlayerUtil2 playerUtil29 = playerUtil2;
            long cfr_ignored_9 = 0x736D87C9F071485CL ^ l;
            playerUtil2.booleanSetting_3 = new BooleanSetting("Passives", (2 & 5) != 0);
            PlayerUtil2 playerUtil210 = playerUtil2;
            long cfr_ignored_10 = 0x6912302F1A89CFE5L ^ l;
            playerUtil2.booleanSetting_6 = new BooleanSetting("Neutrals", 3 >> 2);
            PlayerUtil2 playerUtil211 = playerUtil2;
            long cfr_ignored_11 = 0x32F536F5BFA9271EL ^ l;
            playerUtil2.booleanSetting_1 = new BooleanSetting("Vehicles", (3 ^ 3) != 0);
            PlayerUtil2 playerUtil212 = playerUtil2;
            long cfr_ignored_12 = 0x12DFFABD8CD82C2L ^ l;
            long cfr_ignored_13 = 0x224613AE0888A5EDL ^ l;
            playerUtil2.blockListSetting = new BlockListSetting("Blocks", "Configure the blocks for HitboxIgnore", 3 >> 1, new Block[3 >> 2]);
            int n = VoidUtil8.getInt_78();
            PlayerUtil2.playerUtil2 = playerUtil2;
            String[] stringArray = new String[3 & 5];
            long cfr_ignored_14 = 0x7AE7437581F2BB93L ^ l;
            stringArray[3 >> 2] = "NoEntityMine";
            PlayerUtil2.playerUtil2.addAliases(stringArray);
            playerUtil2.blockListSetting.setToggled(3 >> 2);
            int n2 = n;
            if (n2 == 0) {
                long cfr_ignored_15 = 0x5B36F2BC338E992DL ^ l;
                long cfr_ignored_16 = 0x10230F09E01F0A63L ^ l;
                Object object = new HolderUtil2("hitboxignore", "blocks");
                if (((Configuration)object).getFile().exists()) {
                    INamed iNamed = object;
                    ((JsonConfiguration)iNamed).read((ISerializable<?>)((Object)iNamed));
                    Object object2 = object = ((JsonArrayUtil2)iNamed).getList().iterator();
                    while (object2.hasNext()) {
                        BlockStringsData blockStringsData = (BlockStringsData)object.next();
                        if (n2 == 0) {
                            object2 = object;
                            playerUtil2.blockListSetting.add(blockStringsData.getclass_2248());
                            continue;
                        }
                        break block4;
                    }
                }
                Setting[] settingArray = new Setting[2 ^ 3];
                settingArray[5 >> 3] = playerUtil2.booleanSetting_9;
                playerUtil2.booleanSetting_5.addSubSettings(settingArray);
                Setting[] settingArray2 = new Setting[(int)longValue_1];
                settingArray2[5 >> 3] = playerUtil2.booleanSetting_5;
                settingArray2[2 ^ 3] = playerUtil2.booleanSetting_2;
                settingArray2[2] = playerUtil2.booleanSetting_4;
                settingArray2[3] = playerUtil2.booleanSetting_3;
                settingArray2[4] = playerUtil2.booleanSetting_6;
                settingArray2[5] = playerUtil2.booleanSetting_1;
                playerUtil2.booleanSetting_7.addSubSettings(settingArray2);
                Setting[] settingArray3 = new Setting[4];
                settingArray3[5 >> 3] = playerUtil2.booleanSetting;
                settingArray3[2 ^ 3] = playerUtil2.booleanSetting_8;
                settingArray3[2] = playerUtil2.booleanSetting_7;
                settingArray3[3] = playerUtil2.blockListSetting;
                playerUtil2.registerSettings(settingArray3);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    PlayerUtil2.longValue = VectorUtil.calcUtil3_2(-8567482481749828748L, -2833714536562807385L, MethodHandles.lookup().lookupClass()).calcLong_10(100038969835739L);
                    PlayerUtil2.listOfObject = new Object[116];
                    PlayerUtil2.listOfString_2 = new String[116];
                    PlayerUtil2.doVoid_673();
                    PlayerUtil2.map = new HashMap<K, V>(13);
                    var5 = PlayerUtil2.longValue ^ 129402305438230L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[17];
                    var12_4 = 0;
                    var11_5 = "*\u00ef\u0093\u00f3Sj\u001a\u00e1\u00da\u00d0\u0097C\u001f\u000e\u001by\u0011[\u00e6h\u0082}\u00f42@t\u001af\u00d1\b\u0001\u00a7eZ>\u00c6{Q\u00c70z\u0018W\u009eV\u00f7\u00ffk\u0012>\u0011\u00c9\u00a96h\u00e4$\u00cc\u00de\u00be\u00a7(\u00ab3yB\u00c8\u00d9\u00f4\u00a2\u00aa\u00f7\u00a3u\u00cbh\u0084\u00ea\u00feJ\u00b6\u00da\u00e6jKI\u00e2N\u0096\u0018_}\u009bX\u000f\u008b\u0089K\u00903\u00de\u0085z)\u00e2\u00e8[$\u009b\u0010em\u00ef\u00f2(\u00e3\u008a\u008at\u00027\u00c7\u00e2^3+i.\u0004\u00f0\u0013X=T\u00e8\u0082;5\u0002\u0097 \u00f73\u00d9][\u00b1Z\u009a\u0011OPR4~ \u009e\u00bc\u001a0h\u001a\u009fym\u00c0\u00d6!\u00b3\u008e\u00f2\u0089\u001b\u009c\u00f9\u0006\u0012\u00a3\u000f\u0010\u008fC\u00c5\u001aw\u0005e\u009c\u0010\u009fOi\u008d*-\u0097&\u009b\u00b8\u00fcc\u00bbC\u00eb\u0012 Q\u00ff\u0085\u00abs\u001b6\u00f6j0\u00b2\u0083\u001c(\u009aL\u00dc\u00cd\u00dc\u00f4dp\u0097\u00da\u00fd\u0080\u00fc\u00c1\u00cd\u009d`\u00b8\u0018\u00c0L\u00ba\u00d5\u009c\u0088\u0016\u00cc#\u00c8\u0019\u00db\u001e@'v\u00d5\u00bd\u0010\u00bcV\u009c\u00f0`\u0010\u00a1\u00aaG\u000b\u009d\u00f7\u00a2E4\u008b\u00fe'\u00ea\u008a8\u0096 u.\u00bd\u00e9T\u00b9\u0084\u00c9+\u0093O\u0001\u001e+\u00fc\u009e\u0017\u0087{s\u009b\u0004\u00d7p\u0096\u0006\u00fd\u00a7W\u0019\u00f7r\u0018o\u0016\u00c6\u00ed\u008b6\u0094\u00d88\u00fe\u00cc\u00d9}R\u00bf\u0001\u000e\u0001\u0097)\t\t\u00a1/@\u001c\u009e\u00bd\u0088\u00c5\u00a6~\u0097\u00dbj\u0016\u000b\u00bc\u00bd\n\u008b\u00c3\u00d6}\u00dbT\u00f2\u00d0\u000b(\u00b6\u00b9#(\u0001\u00b1\u009aH\u00abq\u00a9:~@Y\u001a\u00a5}+\u00e3a\u00d6N\u0097\u00e8V\u00de\u0006\u0000\u0095\u00b5\t\u0017(\u00c5\u0019\u0013)\u00f6\u0018/?\u00f9\u00fa\u00d7dr2\u0081q\u009co~\u00e51g\u008b\u0085PsA\u001fY\u00aa \u00c4=\u00ee\u00aeO\u0083\u00f4\t\u00e9t\u00b7\u009a!\u0016\u00fe\"\u00a9\u0015\nC\u009d\u000f\u00ac\u00f1WN\u00f6+\u0092\u0007\u000f\u00e5\u0018\u00b0\u00fc(\u0004a\u00bf9U\u00cf\u00f3\u0092C\u0000\u009b)\u00d3G{\u00aa\u000eyil<";
                    var13_6 = "*\u00ef\u0093\u00f3Sj\u001a\u00e1\u00da\u00d0\u0097C\u001f\u000e\u001by\u0011[\u00e6h\u0082}\u00f42@t\u001af\u00d1\b\u0001\u00a7eZ>\u00c6{Q\u00c70z\u0018W\u009eV\u00f7\u00ffk\u0012>\u0011\u00c9\u00a96h\u00e4$\u00cc\u00de\u00be\u00a7(\u00ab3yB\u00c8\u00d9\u00f4\u00a2\u00aa\u00f7\u00a3u\u00cbh\u0084\u00ea\u00feJ\u00b6\u00da\u00e6jKI\u00e2N\u0096\u0018_}\u009bX\u000f\u008b\u0089K\u00903\u00de\u0085z)\u00e2\u00e8[$\u009b\u0010em\u00ef\u00f2(\u00e3\u008a\u008at\u00027\u00c7\u00e2^3+i.\u0004\u00f0\u0013X=T\u00e8\u0082;5\u0002\u0097 \u00f73\u00d9][\u00b1Z\u009a\u0011OPR4~ \u009e\u00bc\u001a0h\u001a\u009fym\u00c0\u00d6!\u00b3\u008e\u00f2\u0089\u001b\u009c\u00f9\u0006\u0012\u00a3\u000f\u0010\u008fC\u00c5\u001aw\u0005e\u009c\u0010\u009fOi\u008d*-\u0097&\u009b\u00b8\u00fcc\u00bbC\u00eb\u0012 Q\u00ff\u0085\u00abs\u001b6\u00f6j0\u00b2\u0083\u001c(\u009aL\u00dc\u00cd\u00dc\u00f4dp\u0097\u00da\u00fd\u0080\u00fc\u00c1\u00cd\u009d`\u00b8\u0018\u00c0L\u00ba\u00d5\u009c\u0088\u0016\u00cc#\u00c8\u0019\u00db\u001e@'v\u00d5\u00bd\u0010\u00bcV\u009c\u00f0`\u0010\u00a1\u00aaG\u000b\u009d\u00f7\u00a2E4\u008b\u00fe'\u00ea\u008a8\u0096 u.\u00bd\u00e9T\u00b9\u0084\u00c9+\u0093O\u0001\u001e+\u00fc\u009e\u0017\u0087{s\u009b\u0004\u00d7p\u0096\u0006\u00fd\u00a7W\u0019\u00f7r\u0018o\u0016\u00c6\u00ed\u008b6\u0094\u00d88\u00fe\u00cc\u00d9}R\u00bf\u0001\u000e\u0001\u0097)\t\t\u00a1/@\u001c\u009e\u00bd\u0088\u00c5\u00a6~\u0097\u00dbj\u0016\u000b\u00bc\u00bd\n\u008b\u00c3\u00d6}\u00dbT\u00f2\u00d0\u000b(\u00b6\u00b9#(\u0001\u00b1\u009aH\u00abq\u00a9:~@Y\u001a\u00a5}+\u00e3a\u00d6N\u0097\u00e8V\u00de\u0006\u0000\u0095\u00b5\t\u0017(\u00c5\u0019\u0013)\u00f6\u0018/?\u00f9\u00fa\u00d7dr2\u0081q\u009co~\u00e51g\u008b\u0085PsA\u001fY\u00aa \u00c4=\u00ee\u00aeO\u0083\u00f4\t\u00e9t\u00b7\u009a!\u0016\u00fe\"\u00a9\u0015\nC\u009d\u000f\u00ac\u00f1WN\u00f6+\u0092\u0007\u000f\u00e5\u0018\u00b0\u00fc(\u0004a\u00bf9U\u00cf\u00f3\u0092C\u0000\u009b)\u00d3G{\u00aa\u000eyil<".length();
                    var10_7 = 24;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = PlayerUtil2.calcString_602(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00e5\u00d7~.\u0003\u0082:\u00f1%Yf\u009b|\u00bc\u00c54 \u00c8\u00b7\u0085\u0004\u00d6\u00acz5{\u00b4\u00d7w\u00ddbc=\u009e+\u00c5\u0001\u00d7\u00f1\u00e7\u009b\u0086\u00f1{;\u00fe_I\u00e5";
                        var13_6 = "\u00e5\u00d7~.\u0003\u0082:\u00f1%Yf\u009b|\u00bc\u00c54 \u00c8\u00b7\u0085\u0004\u00d6\u00acz5{\u00b4\u00d7w\u00ddbc=\u009e+\u00c5\u0001\u00d7\u00f1\u00e7\u009b\u0086\u00f1{;\u00fe_I\u00e5".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = PlayerUtil2.calcString_602(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            PlayerUtil2.listOfString = var14_3;
            PlayerUtil2.listOfString_1 = new String[17];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -3875069059482670781L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        PlayerUtil2.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        PlayerUtil2.listOfString[0] = "\n;cB\u00c0\u00c1k\u00a6B\u00b5\u00faRu\r\u00b6\u00b4";
        PlayerUtil2.listOfString[5] = "\u00c9\u0089\u00f9\u0093\u00d2\u00b2(\u0081";
        PlayerUtil2.listOfString[6] = "\u00bbl\u00eekv\u00f1\u00f9\u00fb\u00ba\u00e7\u009e<\u00fd\u0086\u00b1\u00d8";
        PlayerUtil2.listOfString[8] = "P\u00b0bz\u00cf\u00f2(\u00c3";
        PlayerUtil2.listOfString_2[4] = "java/lang/Boolean";
        PlayerUtil2.listOfString_2[11] = "java/lang/Double";
        PlayerUtil2.listOfString_2[12] = "java/lang/Float";
        PlayerUtil2.listOfString_2[15] = "java/lang/Integer";
        PlayerUtil2.listOfString_2[32] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_310(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_602(byte[] byArray) {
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

    private static String calcString_603(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xB89;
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
            PlayerUtil2.listOfString_1[n2] = PlayerUtil2.calcString_602(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_804(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerUtil2.calcString_603(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_906(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_805(long l, long l2) {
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
            case 0 -> 54;
            case 1 -> 34;
            case 2 -> 36;
            case 3 -> 46;
            case 4 -> 6;
            case 5 -> 12;
            case 6 -> 8;
            case 7 -> 27;
            case 8 -> 0;
            case 9 -> 29;
            case 10 -> 45;
            case 11 -> 4;
            case 12 -> 25;
            case 13 -> 52;
            case 14 -> 43;
            case 15 -> 17;
            case 16 -> 55;
            case 17 -> 38;
            case 18 -> 41;
            case 19 -> 26;
            case 20 -> 3;
            case 21 -> 15;
            case 22 -> 44;
            case 23 -> 20;
            case 24 -> 1;
            case 25 -> 35;
            case 26 -> 31;
            case 27 -> 32;
            case 28 -> 58;
            case 29 -> 56;
            case 30 -> 14;
            case 31 -> 49;
            case 32 -> 60;
            case 33 -> 28;
            case 34 -> 42;
            case 35 -> 21;
            case 36 -> 63;
            case 37 -> 22;
            case 38 -> 40;
            case 39 -> 53;
            case 40 -> 50;
            case 41 -> 9;
            case 42 -> 18;
            case 43 -> 51;
            case 44 -> 57;
            case 45 -> 47;
            case 46 -> 37;
            case 47 -> 33;
            case 48 -> 24;
            case 49 -> 39;
            case 50 -> 19;
            case 51 -> 5;
            case 52 -> 2;
            case 53 -> 59;
            case 54 -> 61;
            case 55 -> 7;
            case 56 -> 62;
            case 57 -> 10;
            case 58 -> 11;
            case 59 -> 23;
            case 60 -> 16;
            case 61 -> 13;
            case 62 -> 48;
            default -> 30;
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
        PlayerUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_673() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0004Dr,9>\u0004Dep51\u001e\u000fen5$\u0019~5;ba";
        objectArray[1] = "\u0000\bXD$\u0006\u0000\bO\u0018(\t\u001aCO\u0006(\u001c\u001d2\u001dXpX";
        objectArray[2] = "^n|g7!Bt~;-5Rw5*)=Trog$$X2n=,8B2R= 9dhr%6";
        objectArray[3] = "\u001eQO:\u001a\u0003\u001eQXf\u0016\f\u0004\u001aXx\u0016\u0019\u0003k\n#NS";
        objectArray[4] = Boolean.TYPE;
        PlayerUtil2.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "Yl\u0000\u0016V\u0016Yl\u0017JZ\u0019C'\u0017TZ\fDVG\t\u000b";
        objectArray[6] = "\u0014\f\u0007\n\u0006\u000f\u0014\f\u0010V\n\u0000\u000eG\u0010H\n\u0015\t6D\u0010]";
        objectArray[7] = "\u0002Qv)+I\u001eKtu1]\u000eH?d6N\b\rbb-H\u0004Mv)\nY\u0019Wxi>";
        objectArray[8] = "M3y9B?F<hv#1M7l,";
        objectArray[9] = "T_9\"f[T_.~jTN\u0014.`jAIe\u007f:3\u0002";
        objectArray[10] = ".v\u0014\u001c/\u001e.v\u0003@#\u00114=\u0003^#\u00043LR\u0000vO";
        objectArray[11] = Double.TYPE;
        PlayerUtil2.listOfString_2[11] = "java/lang/Double";
        objectArray[12] = Float.TYPE;
        PlayerUtil2.listOfString_2[12] = "java/lang/Float";
        objectArray[13] = "JWQ1g\u001aJWFmk\u0015P\u001cFsk\u0000Wm\u0017,3";
        objectArray[14] = "9 ^\u0005\u001c\u0005%:\\Y\u0006\u001159\u0017H\u0002\u00193<M\u0005\u0007\u001d&>\u0017\u0357";
        objectArray[15] = Integer.TYPE;
        PlayerUtil2.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "5\u0015w+[.5\u0015`wW!/^`iW4(/56\u000e";
        objectArray[17] = "~\u001a\"Zt;u\u00153\u0015\u00188{\u00171Z4";
        objectArray[18] = "+\u001f\u000b\u0006\b\r7\u0005\tZ\u0012\u0019'\u0006BK\u0016\u0011!\u0003\u0018\u0006\u0013\u00154\u0001B\u024d";
        objectArray[19] = "t\\dt./hFf(4;xE-93(~\u0000p?(.r@dt\u001e5tBf;2\t~Zw32=";
        objectArray[20] = "Bs\u000fH0]^i\r\u0014*INjF\u0005-ZH/\u001b\u00036\\Do\u000fH\u000eA^u;\u00036\\Do\u000f";
        objectArray[21] = "\rG{p4\n\rGl,8\u0005\u0017\fl28\u0010\u0010}=mj[";
        objectArray[22] = "+E\n\u001c8\t+E\u001d@4\u00061\u000e\u001d^4\u00136\u007fL\u0001lD&L\u001fA&?w\u0014N";
        objectArray[23] = "lzTt;VlzC(7Yv1C67Lq@\u0013jb";
        objectArray[24] = "t )\u0012kfh:+Nqrx9`_uz~<:\u0012xcr|=Ymgr<)\u0012[\u007ft1%pp`o\u0001+Hmzu5";
        objectArray[25] = "B`CzpIB`T&|FX+T8|S_Z\u0006a,";
        objectArray[26] = "\u0011\u0011b\u001fZI\u0011\u0011uCVF\u000bZu]VS\f+%\u0000\u0002";
        objectArray[27] = "Q\u0005sj^?M\u001fq6D+]\u001c:'@#[\u0019`jE'N\u001b:!Z/P\u0003gjK+S\u0012:\u01d8";
        objectArray[28] = "F\u0015|gVqZ\u000f~;LeJ\f5*HmL\togEt@In=MhZIK%E}L\u0015N=MhZ";
        objectArray[29] = "x\u000fh*Z%x\u000f\u007fvV*bD\u007fhV?e5/=\u0001y";
        objectArray[30] = "b\u001d\u0014 sv~\u0007\u0016|ibn\u0004]mmjh\u0001\u0007 `sdA4bnal\u0003\u0000";
        objectArray[31] = "g/\u007fmv0N\u0016cwtlT\u0002st?}S\u0011u1b{H\u0017yqv0o\u0006dkxp[X";
        objectArray[32] = Void.TYPE;
        PlayerUtil2.listOfString_2[32] = "java/lang/Void";
        objectArray[33] = "3PZ;>L/JXg$X?I\u0013v P9LI;-I5\fHa%U/\fRw&\\?VN;\u001cU=[Xg\u0005W,WI";
        objectArray[34] = "x(&l/'s'7#R?` >j";
        objectArray[35] = "Gi\f\u0013F\u0013[s\u000eO\\\u0007KpE^X\u000fMu\u001f\u0013U\u0016A5\rXU\u0012]i\u000e\u0013Y\tLn\u0007X\u001a+G\u007f\u001eQQ%Io\u000eZ[\u0014Q";
        objectArray[36] = "\u001e\\\u0018blm\u0000T\u0002-\u000bl\u0011O\u000fw-j";
        objectArray[37] = "\u0007BvWk\u0005\u001bXt\u000bq\u0011\u000b[?\u001au\u0019\r^eWx\u0000\u0001\u001er\u0016w\u0016\u0001W?3j\u001f\u0006s~\u0017\u007f\u0019\u000fEc\u0018m\u0019\u0007^";
        objectArray[38] = "\u0019,e\u0014S9\u00056gHI-\u00155,YN>\u0013pq_S%\u00172k@Db?\rgHH-\u001a7x[C \u0013";
        objectArray[39] = "\b\fh4\u0002\u007f\u0014\u0016jh\u0018k\u0004\u0015!y\u001cc\u0002\u0010{4\u0019g\u0017\u0012!\u03d0";
        objectArray[40] = "\u0000j|\u0018\u0001Q\u001cp~D\u001bE\fs5U\u001cV\n6y_\u001d@AZrX\u0017i\u000evzQ\u0016V-yhS";
        objectArray[41] = "vt00\u0002Zh|*\u007f`Foa";
        objectArray[42] = "\u0012}v\u000e\u001de\u000egtR\u0007q\u001ed?C\u0003y\u0018ae\u000e\u000e`\u0014!wE\u000ed\b}t\u000e\u0002\u007f\u0019z}EA]\u0012kdL\n";
        objectArray[43] = "\u001e\u000f >'w76<$%+-\",'n:*1*b3<17&\"'w\u0016&;8)7\"x";
        objectArray[44] = "1T,OX[-N.\u0013BO=Me\u0002FG;H?OK^7\b(\u000eDH7Ae\"E@8O,\u0014XO*O$\u000f";
        objectArray[45] = "Ok;=\u0017\u000fJ$\u000b5U\u0003";
        objectArray[46] = "\u0019dQ\u0003tPlDZ\fe\u001f\u0011\\I\u000blVy";
        objectArray[47] = "('\n\u0014M\u000f4=\bHW\u001b$>CYS\u0013\";\u0019\u0014V\u001779C\u02ba";
        objectArray[48] = "\u00030\u0017e\u001c!\u001f*\u00159\u00065\u000f)^(\u0002=\t,\u0004e\u00079\u001c.^\u046c";
        objectArray[49] = "u\u0004\u000er\u0011\u001bi\u001e\f.\u000b\u000fy\u001dG?\u000f\u0007\u007f\u0018\u001dr\u0002\u001esX\u001a%\u0010\u001a\u007f\u001bG\u00151\u000bv\u0017\u001d5\f\u0000W\u0017\u0007=\u0004\u000bh";
        objectArray[50] = "Sd{WK\u0012O~y\u000bQ\u0006_}2\u001aU\u000eYxhW\u0466";
        objectArray[51] = "N\u0010\u0019f\nHR\n\u001b:\u0010\\B\tP+\u0014TD\f\nf\u0011PQ\u000eP\u01f4";
        objectArray[52] = "\u0007R\t^\u0006F\u0013VHb\u0000[\u0012K\u0010\u000e2\u000fQ\u0014GXe\u000fTPO^\u0015TTS\u001cb";
        objectArray[53] = "tn\u0012'8D4o\u0006uQP%o4k;b$\u007f\u0013w7V2\u0003\u0012'lS7{\u000em0BIf\u000b{0\u0002\"3\u000el(9";
        objectArray[54] = "jlYF/P)&\u000bSDW+\u000e\t\\'_ ;h\r*H?2\u001aO8I7VS\u0007.Z\"g\u0011N5IP";
        objectArray[55] = "JVNy%J\nWZ+LX\u001aGm!(J\u001a;\u000e++T\u0011EAx.Kw";
        objectArray[56] = "\u007fXqAu^}B?T\u001a\u0003\u0019Ty\u0013qCv\f1Kb/~\u000b}Dv@&C%W\u001a";
        objectArray[57] = "4Pe\u0017,ei@t\u001cTK\u0012w^f3r#]m\rnb2V";
        objectArray[58] = "\u0013\r,ZX%\u0016\rxY%tN[$Ir#\u0011\u0006\u007f%O$\u0011Ty]TjUZ";
        objectArray[59] = "9<H1TB qVv&T-jGN_L<=\u0014q\u001b\u0017?b++BC!8@~GT9\u0003";
        objectArray[60] = "Ws\u0000&;{S4P&^\u049c-v\u0001*.2\u0017-\rx2\n";
        objectArray[61] = "UUb@\b=G\u0015-DvhY\b8C\u001fd`\u00068S\u001b\u0002\u0005_6B\u00043G\u0016-Qv";
        objectArray[62] = "?<\u0002g_P|\"^\u007f?C8-\u0018wCE>@\u001a'R\u0018}?\u0004/SED";
        objectArray[63] = "T\u000f\u000e0DX\u0001\r\u0016>&\u04588Y\u0005/\u001a^FO\n,V";
        objectArray[64] = "\u0006`f*5\u0018Za\"l\u000e\u000e\f9e~o\u0003\u0010_$ti\u0006\r!k'l\u0019kd)}b\u0017Z&`fqe";
        objectArray[65] = "Gn\\\\te\u0012lDR\u0016\u04db+8WC*cU.X@f";
        objectArray[66] = "K \u007f SqN +#. \u0016vw3ywH%._\u001f)\u000f!cdB(I`";
        objectArray[67] = "\u001fYXbqCCX\u001c$J_\t:@0%Z\u001f\n'dzT\u001e\u0014\u0016&3O\rf";
        objectArray[68] = "\u0019d+n\u0016sLf3`t\u027dugwqL2\u0005<wr\u001f\u000eNn'f\u0006?\f'<ut";
        objectArray[69] = "\u0014v+cW'At3m5\u0474x  |\t!\u00066/\u007fE";
        objectArray[70] = "*Y\u00187\u0010q?J\u00123/l(L\t(C^|\fRs/2uZ\u0005=\u001ep<A\u0016O";
        objectArray[71] = "3KT\u007f\tk>APleh8fZ~\u0019h'Kxb\u000f\tz\u001cF=Yy!\u001cEne2sLQwTp:WB\u0005";
        objectArray[72] = " F\u00104}3uD\b:\u001f\u0213L\u0013\n9|.%\u0005Hm\"";
        objectArray[73] = "v\u001a\fI\u0005#s\u0010\u0003V93y\u001bXGnd#M\u0006+W1(\u0014\u0000UR;'\u000b";
        objectArray[74] = "C:&|!\u000fQzix_NAde\u007f\u0018^(;(x3B\u0019yac 0C:&|!\u000fQzix_";
        objectArray[75] = "}N~7B[lJbd;ZsU{\"@78\u0004j2I\u0006zMq!;";
        objectArray[76] = "ld\u0015G\u0007)9f\rIe=\u0000>\u0013\u001f\nl9bME\u0018T`>OL]m<`\u0015^e";
        objectArray[77] = "pF|f$xs\u0007r4C\u043b\u0012Kaf,kw\u0003m6(\u001b";
        objectArray[78] = "Hj\u0000<\u001b@\u0014kDz FH)#fORA8\u0013\u0001\u001b\rO9\r0YDT*\u007fdDPDn\u00141AG\\U";
        objectArray[79] = "\t\u0012\u0015UIj\u0006JYOqc\u0007WnM\u0016g\tqI@\u001alj\u001bN\u0019H5\u0014NAG\u0016\f";
        objectArray[80] = "`iRXz\"t/\u0012\u0003\u001c\u0384\u0012!RZ$*|5\u0014\u001a\u007f";
        objectArray[81] = "\u001b{f\u0006=d\u0016qb\u0015Qg\u0010Hb\u001c0m\u000f{B\u001a-g\u0017g\u000fEk}S*\u007f\u001ek~\u0000\u00164L;j\u0019'v\u0005 yk";
        objectArray[82] = "+x&F%J~z>HG\u0409G.-Y{L98\"Z7";
        objectArray[83] = "}g\u0019:-bpm\u001d)AavL\u001d==zdn5'+\u000040\u000bx}po0\b+A;=`\u001c2pyt{\u000f@";
        objectArray[84] = "b\u0007V0Yz7\u0005N>;\u028b\u000eQ]/\u0007|pGR,K";
        objectArray[85] = "l'\u001fy=\u0017a-\u001bjQ\u04c4\u001c:\u001bj+\u0019~7\u0011n8";
        objectArray[86] = "w&~\r\u0013\u0010r&*\u000enA*pv\u001e9\u0016t'.rRS'\u007fu\u000b\u0017R!g";
        objectArray[87] = "BWU\u007f-\u0010CHVvWD\u0011V\b`;vF\u0014R?k!C@\u0001wo\u001b\u0018LSkW";
        objectArray[88] = "h\u0012k\u001d)53\u0012hN\u0015 <TpBy\u0012l\u0017,\u0018\u0015u;\u0018)\u001ck 4Fw%%)>G`@m%nC\u0010\u001e%/=Z!\\l4.(!Bm\u007f!\u0013|C+>Q";
        objectArray[89] = "N*-rfe\u001b(5|\u0004\u00c8\"|&m8c\\j)nt";
        objectArray[90] = "\u0003a6\r/M\bd#\bW\u01e3j1(F/PP:-X*3";
        objectArray[91] = "-t\u0006oVc3|\u00072oz8=\u0017UR\u007f2.\r+\u001d,71k";
        objectArray[92] = "e;z#\u00153yf{z.\"\u001ea%{Ebq9m#V\u000ey>!,Ba!vy?.";
        objectArray[93] = "\u000f?52Tv\u0013d}h24\u001e6lwN#\t\u0002`pN/\u00156v\fO\u007fN3stS5\u0012\"\riV#\u0012bf<S4\nY";
        objectArray[94] = "W5\u0014|o\u000e\u00027\fr\r\u03df;c\u001fc1\bEu\u0010`}";
        objectArray[95] = "|k>p\u000f=bc?-6\"m)\u0015'F>\u0004ic Z05+*;IB";
        objectArray[96] = "m\u0011\u000fVX\u0003h\u0011[U%Y<V\u0003NIkh\u0017]\u0011%\u0005kQ[\u0015U^kR\b)";
        objectArray[97] = "ApF0+{\u0014r^>I\u03c7-&M/u}S0B,9";
        objectArray[98] = "\u0016z~4SrJ{:rhf\u0017)\u00014\u000bh\u0018#\u007f{Xm\u0007E:9\u0002c\ttxp\u0019p{";
        objectArray[99] = "s$UT!Jhj\u0011Z\u0018Wtf\u000bQte)!Q\u000e\u0018_eq\u0019\ra@'}\u00056&O$b\u0011\u0007'P'kk";
        objectArray[100] = "\rA6#.EKF&<\u001fG\u001e\u0006\u0017%{Es\u0004#:vQ\u001f\u0015'&%(";
        objectArray[101] = "mOAS_bhENLcrbN\u0015]4%8\u0018H1\rp3AMO\bz<^";
        objectArray[102] = "E\u0011f \b;\u0018\u0010 axe\u0019\n~}\u0014WMI!*C\u0000\u001a\u001a.xD~\u001f\u0010!gx";
        objectArray[103] = "$\b`USZ8S(\u000f5\u000b4\u0002\u0011\u000fT\u000b#\u0003#kJ\u000e*\u000b%S[\r$\u0001X\u000eQ\u000f9U3[T\u0018!n";
        objectArray[104] = "I|6X9e\u001c~.V[\u02b3%*=Ggc[<2D+";
        objectArray[105] = "N_\u0011J/\u0004\nI\u001d\u0012L\u02261[]\u00125\u0018C\u0018CN-x";
        objectArray[106] = "\u001f\u0003\u00118]4Z\u0002\u0017 :(N\u0003\u001d=V\u001a\u001dGAe:wM\u0001\u0012>H5_\u0000\u001aZ";
        objectArray[107] = "[\u0011o\u0014\u001d\u000f^\u0011;\u0017`^\u0006Gg\u00077\tY\u001b;k\u0001T\u000b\u0016r\u0002\u000f[\\X";
        objectArray[108] = "PH}*p[\u0005Je$\u0012\u00f0<\u001e!(vDAK#0x";
        objectArray[109] = "\u007frx\\ Wq}/\u0012QP\u007f{p\f\u0006\u0007/.(`>Won+\u0018+Dej";
        objectArray[110] = "?R\u0015}n#jP\rs\f\u0234S\u0004\u001eb0%-\u0012\u0011a|";
        objectArray[111] = "\u0007U0C#b\u001aC1\u0013S=\fiz\u0012>:\u001b'9I(dKWbI+7w\u001c0\u0019?.F^y\u0002,\\";
        objectArray[112] = "x^gWJZ Vh\u000e6RvEc\nZ`\"\u0006<R\t7vEh\u001f\rNi\u0007d\u00036";
        objectArray[113] = "\u0011Yg}b\u000bLRu#\u0018\u0003\u001e3%(t\u0019\b\f ( \u001a";
        objectArray[114] = "d_}Z-\u0015iUyIA\u0016oj}[:\u0016j_QG+w-\bo\u0018}\u0007v\blKAL$XxRp\u000emCk ";
        Object[] objectArray2 = objectArray;
        objectArray[115] = "7W\u0002\u0015,,#\u0011BNJ\u049cE\u001fYV2rz\u0011\u0000\u0012qB";
    }

    private static Class calcClass_595(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerUtil2.calcInt_805(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1785(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1786(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1787(long l, long l2) {
        int n = PlayerUtil2.calcInt_805(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerUtil2.calcClass_595(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerUtil2.calcClass_595(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerUtil2.calcField_1785(clazz3, string2, clazz2)) != null) {
                    PlayerUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerUtil2.calcField_1786(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerUtil2.calcClass_595(566147701510409L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1785(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1786(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1787(long l, long l2) {
        int n = PlayerUtil2.calcInt_805(l, l2);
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
                clazz3 = PlayerUtil2.calcClass_595(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerUtil2.calcClass_595(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerUtil2.calcMethod_1785(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerUtil2.calcClass_595(566147701510409L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerUtil2.calcMethod_1786(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerUtil2.calcClass_595(566147701510409L, 0L);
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

    private static MethodHandle calcMethodHandle_595(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e1' || c == '\u00ea' || c == 'g' || c == '\u00fa') {
                field = PlayerUtil2.calcField_1787(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerUtil2.calcMethod_1787(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_805(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerUtil2.calcMethodHandle_595(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_907(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerUtil2.class, "calcObject_804", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerUtil2.class, "calcObject_805", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

