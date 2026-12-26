/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import baritone.api.IBaritoneProvider;
import baritone.api.Settings;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.utils.BetterBlockPos;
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
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.BlockPosUtil;
import org.rusherhack.client.impl.StringUtilsUtil3;
import org.rusherhack.client.impl.Vec3Util;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventPayload6;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AutoHole
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Float> numberSetting;
    private static int intValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_567;
    private static /* synthetic */ CallSite siteCS_568;
    private static /* synthetic */ CallSite siteCS_569;
    private static /* synthetic */ CallSite siteCS_570;
    private static /* synthetic */ CallSite siteCS_571;
    private static /* synthetic */ CallSite siteCS_572;
    private static /* synthetic */ CallSite siteCS_573;
    private static /* synthetic */ CallSite siteCS_574;
    private static /* synthetic */ CallSite siteCS_575;
    private static /* synthetic */ CallSite siteCS_576;
    private static /* synthetic */ CallSite siteCS_577;

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x6BDF108455A0L;
        AutoHole autoHole = object2;
        Object object2 = object;
        object = autoHole;
        ((ToggleableModule)object).toggle();
    }

    @Override
    public void onDisable() {
        block6: {
            boolean bl;
            int n;
            block4: {
                block5: {
                    long l = longValue ^ 0x6552F78AD9A3L;
                    int n2 = AutoHole.getInt_82();
                    super.onDisable();
                    n = n2;
                    bl = StringUtilsUtil3.stringUtilsUtil3.isToggled();
                    if (n == 0) break block4;
                    if (!bl) break block5;
                    StringUtilsUtil3.stringUtilsUtil3.toggle();
                    bl = AutoHole.plainSite_567(-4158695047998739219L, l).getPrimaryBaritone().getCustomGoalProcess().isActive();
                    if (n == 0) break block4;
                    if (bl) {
                        AutoHole.plainSite_568(-4158695047998739219L, l).getPrimaryBaritone().getCustomGoalProcess().setGoal(null);
                    }
                }
                bl = false;
            }
            Vec3Util.boolValue = bl;
            if (!Setting.isEnabled_2549()) break block6;
            AutoHole.setInt_29(++n);
        }
    }

    @Subscribe
    private void setEventPayload6(EventPayload6 object) {
        long l = longValue ^ 0x42DCE513C4F6L;
        AutoHole autoHole = object2;
        Object object2 = object;
        object = autoHole;
        ((ToggleableModule)object).toggle();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        block15: {
            block14: {
                block13: {
                    block11: {
                        block12: {
                            var2_2 = AutoHole.longValue ^ 138370805635694L;
                            v0 = this;
                            this = var1_1;
                            var1_1 = v0;
                            AutoHole.plainSite_569((long)-8818741860516716195L, (long)var2_2).allowBreak.value = (boolean)(2 & 5);
                            var4_3 = AutoHole.getInt_83();
                            v1 = AutoHole.plainSite_570(-8825858549085720800L, var2_2).getPrimaryBaritone().getCustomGoalProcess().isActive();
                            if (var4_3 != 0) break block11;
                            if (v1 != 0) break block12;
                            v1 = ((Boolean)var1_1.booleanSetting.getValue()).booleanValue();
                            if (var4_3 != 0) break block11;
                            if (v1 != 0) {
                                StringUtilsUtil3.stringUtilsUtil3.toggle();
                                v1 = (int)StringUtilsUtil3.stringUtilsUtil3.isToggled();
                                if (var4_3 == 0) {
                                    if (v1 == 0) {
                                        var1_1.toggle();
                                        return;
                                    } else {
                                        ** GOTO lbl23
                                    }
                                } else {
                                    ** GOTO lbl22
                                }
                            }
                            break block12;
lbl22:
                            // 2 sources

                            break block11;
                        }
                        v1 = AutoHole.plainSite_571(-8825858549085720800L, var2_2).getPrimaryBaritone().getCustomGoalProcess().isActive();
                    }
                    if (var4_3 != 0) break block13;
                    if (v1 == 0) break block14;
                    v1 = 5 >> 2;
                }
                Vec3Util.boolValue = v1;
                return;
            }
            this = super.getBetterBlockPos();
            if (this != null) {
                AutoHole.plainSite_572(-8825858549085720800L, var2_2).getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath((Goal)new GoalBlock((BlockPos)this));
                v2 = var1_1;
            } else {
                v3 = var1_1;
                v2 = v3;
                v3.sendNotification(NotificationType.ERROR, RenderContext.calcString_51(AutoHole.plainSite_573(21788, 4015784930454525232L ^ var2_2)));
            }
            if (((Boolean)v2.booleanSetting.getValue()).booleanValue()) break block15;
            var1_1.toggle();
        }
    }

    /*
     * Unable to fully structure code
     */
    private BetterBlockPos getBetterBlockPos() {
        var1_1 = AutoHole.longValue ^ 7310290743797L;
        var6_2 = this;
        var4_3 = 9999999.0;
        var8_4 = null;
        var11_5 = Globals.Minecraft;
        var14_6 = var11_5.player;
        var7_7 = WorldUtils.getSphere((Vec3i)((Entity)var14_6).method_24515(), ((Float)var6_2.numberSetting.getValue()).floatValue()).iterator();
        var3_8 = AutoHole.getInt_82();
        block0: while (true) {
            v0 = var7_7;
            while (v0.hasNext()) {
                block15: {
                    block14: {
                        this = var7_7.next();
                        var17_10 = Globals.Minecraft;
                        var20_11 = var17_10.player;
                        var9_9 = ((Entity)var20_11).method_73189().method_1025(this.method_46558());
                        v1 = BlockPosUtil.calcBool_2((BlockPos)this);
                        if (var3_8 != 0) {
                            if (v1 == 0) continue block0;
                            v1 = var9_9 == var4_3 ? 0 : (var9_9 < var4_3 ? -1 : 1);
                        }
                        if (var3_8 != 0) {
                            if (v1 >= 0) continue block0;
                            v1 = (int)((Boolean)var6_2.booleanSetting_1.getValue()).booleanValue();
                        }
                        if (var3_8 != 0) {
                            if (v1 != 0) {
                                var23_12 = Globals.Minecraft;
                                var26_13 = var23_12.player;
                                cfr_temp_0 = ((Entity)var26_13).method_73189().method_1022(this.method_46558()) - 1.0;
                                v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                if (var3_8 != 0) {
                                    if (v1 <= 0) {
                                        v0 = var7_7;
                                        continue;
                                    } else {
                                        ** GOTO lbl-1000
                                    }
                                }
                            } else lbl-1000:
                            // 3 sources

                            {
                                v1 = (int)((Boolean)var6_2.booleanSetting_2.getValue()).booleanValue();
                            }
                        }
                        if (var3_8 == 0) break block14;
                        if (v1 == 0) break block15;
                        v1 = (int)BlockPosUtil.calcBool_1((BlockPos)this);
                    }
                    if (v1 != 0) {
                        v0 = var7_7;
                        continue;
                    }
                }
                var4_3 = var9_9;
                var8_4 = new BetterBlockPos((BlockPos)this);
                if (var3_8 == 0) break block0;
                continue block0;
            }
            break;
        }
        return var8_4;
    }

    public AutoHole() {
        long l = longValue ^ 0x74E93EE3F60AL;
        int n = AutoHole.getInt_83();
        AutoHole autoHole = this;
        long cfr_ignored_0 = 0x326C345DB401BECL ^ l;
        long cfr_ignored_1 = 0x3C93CAAAD1137EF1L ^ l;
        super("AutoHole", "Automatically move to holes with baritone", ModuleCategory.COMBAT);
        AutoHole autoHole2 = this;
        this.numberSetting = new NumberSetting<Float>(RenderContext.calcString_51(AutoHole.plainSite_574(8612, 0xE4BD725B75B4DEEL ^ l)), Float.valueOf(10.0f), Float.valueOf(1.0f), Float.valueOf(30.0f));
        AutoHole autoHole3 = this;
        autoHole2.booleanSetting = new BooleanSetting(RenderContext.calcString_51(AutoHole.plainSite_575(17768, 0x11E33D11D6EA921L ^ l)), 5 >> 2);
        AutoHole autoHole4 = this;
        this.booleanSetting_1 = new BooleanSetting(RenderContext.calcString_51(AutoHole.plainSite_576(6520, 0x3571986CF2D77537L ^ l)), (3 & 5) != 0);
        AutoHole autoHole5 = this;
        this.booleanSetting_2 = new BooleanSetting(RenderContext.calcString_51(AutoHole.plainSite_577(7020, 0x7278DDD8BEEBF721L ^ l)), (2 ^ 3) != 0);
        autoHole.setNotify(3 >> 2);
        Setting[] settingArray = new Setting[4];
        settingArray[3 >> 2] = this.numberSetting;
        settingArray[3 & 5] = this.booleanSetting;
        settingArray[2] = this.booleanSetting_1;
        settingArray[3] = this.booleanSetting_2;
        autoHole.registerSettings(settingArray);
        int n2 = n;
        if (n2 != 0) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public static void setInt_29(int n) {
        intValue = n;
    }

    public static int getInt_82() {
        return intValue;
    }

    public static int getInt_83() {
        int n = AutoHole.getInt_82();
        if (n == 0) {
            return 116;
        }
        return 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                AutoHole.longValue = VectorUtil.calcUtil3_2(-965456523732591736L, -1176012760438335100L, MethodHandles.lookup().lookupClass()).calcLong_10(66704555104496L);
                var9 = AutoHole.longValue ^ 116061046314693L;
                AutoHole.listOfObject = new Object[89];
                AutoHole.listOfString_2 = new String[89];
                AutoHole.doVoid_765();
                AutoHole.map = new HashMap<K, V>(13);
                AutoHole.setInt_29(6);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[7];
                var5_4 = 0;
                var4_5 = "\u00cf\u00b1q\u00c2\u00c8\u00de1Unb\u00ecr\u00846\u00fc\u00da \u00a2k\u009d8e\u009f\u00e3\u0004rlp\u00c5o\u00d6\u0007LBk\u001aW\u00eaf\u008b3\u0004\u0013\u001e\u00acF\u00c4\u0002x `u\u0096\u00be#V@Kv!~\bmMU\u00a8\u00eaKM<\u0004qd'\u00ab`\u00c8\u00a5\u00148\u0005\u00a0\u0010\u001f\u00e1C\u009dV\u0089tb_\u00d8P\u001b\t\u00ae\u00d8\u00fd \u00f5\u00bc\u00e8\u00e3\u00f5$\u009el\u00fe\t\u00e8\u00ba U\u0085\u008b\u00f7\u0087\u00b7\u0092P\u00b8G\"\u0082.p\u0096O\u001c\u00a9\u0006";
                var6_6 = "\u00cf\u00b1q\u00c2\u00c8\u00de1Unb\u00ecr\u00846\u00fc\u00da \u00a2k\u009d8e\u009f\u00e3\u0004rlp\u00c5o\u00d6\u0007LBk\u001aW\u00eaf\u008b3\u0004\u0013\u001e\u00acF\u00c4\u0002x `u\u0096\u00be#V@Kv!~\bmMU\u00a8\u00eaKM<\u0004qd'\u00ab`\u00c8\u00a5\u00148\u0005\u00a0\u0010\u001f\u00e1C\u009dV\u0089tb_\u00d8P\u001b\t\u00ae\u00d8\u00fd \u00f5\u00bc\u00e8\u00e3\u00f5$\u009el\u00fe\t\u00e8\u00ba U\u0085\u008b\u00f7\u0087\u00b7\u0092P\u00b8G\"\u0082.p\u0096O\u001c\u00a9\u0006".length();
                var3_7 = 16;
                var2_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = AutoHole.calcString_712(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00b2\u00ce\u008al\u0090Hx\u00ef\u00e1\u000f\u007f,\\\u008a\u00cf\u00e1\u0092\u009e\u00f2\u0014\u00b2\u00ed!7\u009f98\u00dd\u00b9\u0088\u00d1b&\u00b7\u0091}\u009e/B\u00e3~\u00ce\u00e1\u00ae'Ry}U\u00953:\u00a7\u009d\u0017A#\u0081\u0001\u00ad\u00ee6i\n\u00c3\u0085\u00d8i8<\u00c0t\u00d3\u009aE\u00dd\u00ee\u009f\u00b2q T\u0085vP\u00e3\u0014\u007f_\u0086d\u001a\u00dd\u00e4\u00e00\u00a1tL-\r\u00f9\u00d7\u0090\u0012\u00f8\u00bcA\u00e0i\u00e7\u0002(";
                    var6_6 = "\u00b2\u00ce\u008al\u0090Hx\u00ef\u00e1\u000f\u007f,\\\u008a\u00cf\u00e1\u0092\u009e\u00f2\u0014\u00b2\u00ed!7\u009f98\u00dd\u00b9\u0088\u00d1b&\u00b7\u0091}\u009e/B\u00e3~\u00ce\u00e1\u00ae'Ry}U\u00953:\u00a7\u009d\u0017A#\u0081\u0001\u00ad\u00ee6i\n\u00c3\u0085\u00d8i8<\u00c0t\u00d3\u009aE\u00dd\u00ee\u009f\u00b2q T\u0085vP\u00e3\u0014\u007f_\u0086d\u001a\u00dd\u00e4\u00e00\u00a1tL-\r\u00f9\u00d7\u0090\u0012\u00f8\u00bcA\u00e0i\u00e7\u0002(".length();
                    var3_7 = 80;
                    var2_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = AutoHole.calcString_712(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        AutoHole.listOfString = var7_3;
        AutoHole.listOfString_1 = new String[7];
    }

    private static IdentifierException calcclass_151_361(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_712(byte[] byArray) {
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

    private static String calcString_713(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5BA;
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
            AutoHole.listOfString_1[n2] = AutoHole.calcString_712(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_927(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoHole.calcString_713(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1050(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_925(long l, long l2) {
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
            case 0 -> 32;
            case 1 -> 44;
            case 2 -> 6;
            case 3 -> 28;
            case 4 -> 60;
            case 5 -> 34;
            case 6 -> 53;
            case 7 -> 30;
            case 8 -> 57;
            case 9 -> 35;
            case 10 -> 62;
            case 11 -> 29;
            case 12 -> 37;
            case 13 -> 2;
            case 14 -> 7;
            case 15 -> 18;
            case 16 -> 20;
            case 17 -> 27;
            case 18 -> 38;
            case 19 -> 48;
            case 20 -> 51;
            case 21 -> 36;
            case 22 -> 22;
            case 23 -> 1;
            case 24 -> 41;
            case 25 -> 19;
            case 26 -> 15;
            case 27 -> 5;
            case 28 -> 16;
            case 29 -> 3;
            case 30 -> 13;
            case 31 -> 55;
            case 32 -> 12;
            case 33 -> 49;
            case 34 -> 52;
            case 35 -> 26;
            case 36 -> 17;
            case 37 -> 4;
            case 38 -> 61;
            case 39 -> 40;
            case 40 -> 11;
            case 41 -> 58;
            case 42 -> 14;
            case 43 -> 59;
            case 44 -> 33;
            case 45 -> 54;
            case 46 -> 50;
            case 47 -> 63;
            case 48 -> 0;
            case 49 -> 10;
            case 50 -> 9;
            case 51 -> 21;
            case 52 -> 24;
            case 53 -> 47;
            case 54 -> 46;
            case 55 -> 31;
            case 56 -> 25;
            case 57 -> 23;
            case 58 -> 56;
            case 59 -> 45;
            case 60 -> 42;
            case 61 -> 39;
            case 62 -> 43;
            default -> 8;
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
        AutoHole.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_765() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001faxi!M\u0003{z5;Y\u0013x1$?Q\u0015}ki2H\u0019=y\"2L\u0005azi>W\u0014fs\"}l\u001ftx+6Y\u0012\u007fz\n<\\\u0005\u007fz";
        objectArray[1] = Void.TYPE;
        AutoHole.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = "r\u0018\u000b^*\\n\u0002\t\u00020H~\u0001B\u00134@x\u0004\u0018^1Dm\u0006B\u03e2";
        objectArray[3] = Integer.TYPE;
        AutoHole.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = ";D\b=Ui'^\naO}7]ApHn1\u0018\u001cvSh=X\b=ty B\u0006}@";
        objectArray[5] = Boolean.TYPE;
        AutoHole.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "%%!0AV)!}8EPi\u00062+\\M(*6\u0018ep";
        objectArray[7] = "OB-M~SCFqEzU\u0003j\u001dExUYL1AZNBU6@oN";
        objectArray[8] = "\u00167OGxf\u001a3\u0013O|`Z\u001f\u007fO~`\u00009SK";
        objectArray[9] = "\u001e=GW!s\u00129\u001b_%uR,GQ6y\u000f/\u001bw\u0016i\u000f(ZS\u0012s\u001d0eL:\u007f\u0019/F";
        objectArray[10] = "|\u0005\u0011X[9p\u0001MP_?0\u0014\u0002EG?p\u0003MV@7r\u0017Mv@7r";
        objectArray[11] = "a&\u0011S\\N}<\u0013\u000fFZm?X\u001eBRk:\u0002SGV~8X\u02e2";
        objectArray[12] = "`\u001ecOSK`\u001et\u0013_DzUt\r_Q}$&T\u000f";
        objectArray[13] = "@;*T]\t\\!(\bG\u001dL\"c\u0019C\u0015J'9TF\u0011_%c\u0519";
        objectArray[14] = "|\u0000\t6V\"`\u001a\u000bjL6p\u0019@{K%v\\\u0000wP>u\u001b\ryP>|\u001c@VK#z\u0014\u0007{E#z\u001d\u0000L]'v";
        objectArray[15] = "!gc;\\N-c?3XHmUt&\\H-abv{D7rx<O";
        objectArray[16] = "W+\b|1=\\$\u00193P3W/\u001di";
        objectArray[17] = "F(ii\u0010\u001fZ2k5\n\u000bJ1 $\u000e\u0003L4zi\u0003\u001a@t|\"\f\u000eL( \u0015\u0007\u0004M?|\u0004\r\u0004]?v3";
        objectArray[18] = "MF\u001b^iAFI\n\u0011\u0014YUN\u0003X";
        objectArray[19] = "x6<_m\bt2`Wi\u000e4\u0004+Bm\u000et0=";
        objectArray[20] = "#@\u0015k\bh/DIc\fnoT\u0013k\u0010toc\u0002v\bb3c\u000bm\u001fl\u0011N\u0014";
        objectArray[21] = "/)\u0014\u000f\u0016\u0018$&\u0005@z\u001b*$\u0007\u000fV";
        objectArray[22] = "<G-3,; ]/o6/0^d~2'6[>3?>:\u001b,x?:&G/33!7@&xp\u0003<Q?q;";
        objectArray[23] = "\u000fE6Oy8\u0013_4\u0013c,\u0003\\\u007f\u0002d?\u0005\u0019\"\u0004\u007f9\tY6OI\"\u000f[4\u0000e\u001e\u0005C%\be*";
        objectArray[24] = "?%\u0010vE\r4*\u00019-\r:%\u0012";
        objectArray[25] = Float.TYPE;
        AutoHole.listOfString_2[25] = "java/lang/Float";
        objectArray[26] = "l1\u000e\u001a\bNp+\fF\u0012Z`(GW\u0016Rf-\u001d\u001a\u001bKjm\u000fQ\u001bOv1\f\u001a\u0017Tg6\u0005QTvl'\u001cX\u001fxb7\fS\u0015Iz";
        objectArray[27] = "\u0016M\rB|\u001d?t\u0011X~A%`\u0001[5P\"s\u0007\u001ehV9u\u000b^|\u001d\u001ed\u0016Dr]*:";
        objectArray[28] = ",4\u00196\u001cf0.\u001bj\u0006r -P{\u0001a&h\r}\u001ag*(\u00196 f.$\u001bj=v72\u0017v\t";
        objectArray[29] = "O~U}\u00195O~B!\u0015:U5B?\u0015/RD\u0016gB";
        objectArray[30] = "0+SB\u0007\u001b0+D\u001e\u000b\u0014*`D\u0000\u000b\u0001-\u0011\u0015_YJ";
        objectArray[31] = "-\u0006Q\u007fl{1\u001cS#vo!\u001f\u00182rg'\u001aB\u007fwc2\u0018\u0018\u0010";
        objectArray[32] = "H3;5)hH3,i%gRx,w%rU\t}/w";
        objectArray[33] = Double.TYPE;
        AutoHole.listOfString_2[33] = "java/lang/Double";
        objectArray[34] = "LM@]!\u0003LMW\u0001-\fV\u0006W\u001f-\u0019Qw\u0007B|";
        objectArray[35] = "<\u000e\u001bR\nf\"\u0006\u0001\u001dmg3\u001d\fGKa";
        objectArray[36] = "x_k?wZfWqp\u0015FaJ";
        objectArray[37] = "\u0003c\b\u000b\u000e \u001fy\nW\u00144\u000fzAF\u0010<\t\u007f\u001b\u000b\u001d%\u0005?\u001aQ\u00159\u001f?8J\u000e9\bD\u001bL\u0010&";
        objectArray[38] = "rUz,\u001bArUmp\u0017Nh\u001emn\u0017[oo<1N\u001a";
        objectArray[39] = "A-\u000b).r]7\tu4fM4Bd0nK1\u0018)=wGq+k3eO3\u001f";
        objectArray[40] = "VX\u001d\u0007J0M\t\u0019^47X\u0015D\tX\u0005\u000fU\u0019W\tRQ\u0002X\u000fW0SSB\u00054";
        objectArray[41] = "x4Zwv09bMrOq+xm-&nF;K$vx |\\z/\n9jO.3a'k\u0012J";
        objectArray[42] = "c\rRB(rb\u0002\fYM!2\u001f3E12>\u0005\u0007SM\"9\u0013\u0019\u00181 9\u0019\u000f(";
        objectArray[43] = "\u001aWz\u0000#>\u0007TsZA\n<.[q\u001dA\u001aWz\u0000#>\u0007TsZ";
        objectArray[44] = "\u0011<\u001059\f\u0016(\u0000:\u0004\u02a6(#F4zQC.\u0012/4";
        objectArray[45] = "x\u0002;wR\u0002{\u0013cq\"\u0004p\u0003jlN6$G01\"\u0004`Nv{A\u0007q\u0016p\u000bD\u0003|Czh[\u0011&\u0001\n";
        objectArray[46] = "/ \u0012\u000b=t)}\u001f\u0017Edye|\u0012!vy\u0019H\u0003?`l|D\u001b=7\u0014";
        objectArray[47] = "V0H'fpR8\u0004t\u0014 \\/\\%},e!\\5yJ\u0000*Zv/0C-Zw\u0014";
        objectArray[48] = ":X\u0005kl(}T\u000ew\u0013v>^\u0019gop83\u0004knq0]X?uhB";
        objectArray[49] = "7$s{\u0017A1y~go\u01da\f&!iQ\u0005ve&iP>ss.o\u0013Umrs\u000b";
        objectArray[50] = "3FHt-i4RX{\u0010\u03ed\n\f[q!7f\u000fFloT";
        objectArray[51] = "'8+%o\u001c<i/|\u0011\u001b)ur+}){2+| ~!t#0a\u001d\"e{6\u0011";
        objectArray[52] = "(7\f\u0005Km*f\u0016\u000f(j! \u0010\u0003DXpbMY\u0018\u000f)!A\u0018Xl*0\u0019\u001e(";
        objectArray[53] = "6a:K\tf6gbNk\u04bc\u0007i8\u001a\u0001bai>B\u0004";
        objectArray[54] = "\u0013OH\u0003|@\u0015\u0012E\u001f\u0004\u053e(M\u001a\u0011:\u0004R\u000e\u001d\u0011;?";
        objectArray[55] = "n6o3g5f9*6\u001a\u0017\u0005\u0012V\u0017\u001ak!6o0uc.sj";
        objectArray[56] = "@\u00050!H(FX==0\u038c{\u0007b3\u000el\u0001De3\u000fW";
        objectArray[57] = "w\u000ey1N\"s\u00065b<fs\u0012t3{v\u001aMk<\u0002#`\u000el<\u0003\u0018w\u000ey1N\"s\u00065b<";
        objectArray[58] = "\b\u0012\\\u0013.\rT\u001a[\u001f\u0016\u02288\u0019A\f(\u0006BZF\f)";
        objectArray[59] = "NK\u0016S\u0003JD\u001fXR?CMIDuXDAAIXVDAHN3\u000eF^QU\\\u0006I\u001bT(XDF\u0010]\u0019\u000b@\u0005P/W]R\\\\DI\\\u000f8";
        objectArray[60] = "p@i*]\u0016wTy%`BI\u0000\u007f*\u0004Sq\u000f}t_+yMd(\u0018\u0013vO:s`";
        objectArray[61] = "\u0000]\f\u0001X|\u0007I\u001c\u000ee\u04849BZ\u0000\u001b!RO\u000e\u001bU";
        objectArray[62] = "PUJq\u0005\u0010P\u0006A\u0013\u001a\tR\u000bK~f\u0011S\tKo\r\u000fRT/";
        objectArray[63] = "]y\u0015MdjB1\u001aY\u000b5Y$\u0013OU2Y>\u00173k\"Fy\nK38R~z";
        objectArray[64] = "\u001aSVPS1\u0018S\\Fc$\u0012QA^)7\u001b\\E!\n2\u0011\nM\u0019\b&\u0012L";
        objectArray[65] = "M*0\u0003j\u0012N;h\u0005\u001a\u0014E+a\u0018v&\u0011o;B\u001a\u0014Uf}\u000fy\u0017D>{\u007f|\u0013Ikq\u001cc\u0001\u0013)\u0001";
        objectArray[66] = "ypE@\"n~dUO\u001f\u01c1@:VE.0,9KX`S";
        objectArray[67] = "3\u0010Gg,fa\u001bDqL7XKV\u007f|ii\u0018R<<\u001b3[S1>*`_\u0010qL";
        objectArray[68] = "W$39sIBf'8\u0018\u01692y1|yIP{`fs*\t\u007f8>#PJx8?\u0018";
        objectArray[69] = "k{w;/Pa/9:\u0013Yhc\u000f<oCknI`q@;$3#v@:\u001f65~Fyt(4#\"";
        objectArray[70] = "6@}A\u001a6lTb]$41P}Wsco\u0007%;GkiTgY\\:m\r";
        objectArray[71] = "\u0004\u001f\u0011\u0010qDEI\u0006\u0015H\u0005WS&J!\u001asI\u0005u!\u0002Z/VD&GHI\u0011Sx\u001e:P\u0007@,\u0002QN\u0006\u001dH";
        objectArray[72] = "j&n\u0004\u0013H6ru\u001da@`3ob\u000b^w(k\u0007\u0007Fu\u007f\u0013";
        objectArray[73] = "1x\u0010U^[;,^TbS2sON\u001eD%GCI\u001eH9sU5\u0000\u00189$IQ\u0007V0`.J\fD;`ET\r\u0019_";
        objectArray[74] = "Gu!\u0015\u001f\u001a\u001b!:\fm\u0014Ik\u001a\u001e\u001d\b +>\u0011SOZh9\u0011Rt";
        objectArray[75] = "tM20K\u0005(\u00134.-U$VD1VF.O@+D^\u0011Ph'@A2*1|U\u0007p\u0010p*B\u0002I";
        objectArray[76] = ",\u001d\u001e3K\u00079_\n2 \u0500I@\u001cvA\u0007+BMlKdrF\u00154\u001b\u001e1A\u00155 ";
        objectArray[77] = "A\u001fXy9\u0002@\u0010\u0006b\\Q\u0010\r:i;@\u001c\u001d\u000fi\\\u0003\u0017\u001f\u0007r\"_M\u0018\t\u0013";
        objectArray[78] = "[9U\u001e\"yY-VXI?[\"OLI+J<YY,'R>\u000e";
        objectArray[79] = "\fP.\u0006}c\u0013\u0018!\u0012\u0012,\u0005\u000e<\u0015U<l\n8\u0003(\"\u0014R\"\u0017/R\fP.\u0006}c\u0013\u0018!\u0012\u0012";
        objectArray[80] = "ODR<{<\u0013\u001eU2\u001a-\u001fRd#{'\u001bTM\u0013s8\u0013R[?wBOI\u0001%|}\u0013\u0017\u0007;\u001a";
        objectArray[81] = "lo}\u00190Hk{m\u0016\r\u0182Ur,\u00194\u001blb\u007fO6u";
        objectArray[82] = "]]?lljZI/cQ\u0425dBim/7\u000fO=va";
        objectArray[83] = "ayM\u0003,[a*Fa.^P/G\u000e+H`H\u0013\u0003-\u001b72P\u0004-\u001a\f";
        objectArray[84] = "E1\r$1+\u0005*[=[%P2?;;'G#d:!;G\u007fT1f$TN\u0004: pM6\\ 4w=6\u000f%>5\u0002q\u0003.\"J";
        objectArray[85] = "-I\u0011_O{*]\u0001Pr\u0413\u0014\u0003\u0002ZC%x\u0000\u001fG\rFkW\u0017]\u000e-uVJ9";
        objectArray[86] = "^^y\u001d'r\u001f\bn\u0018\u001e)\u001b'j\\\u007f6\rn:B|v[\u0014yE|w`";
        objectArray[87] = "(o7Eh}/{'JU\u04d5\u0011}!\u001b+.)mb\u00135";
        Object[] objectArray2 = objectArray;
        objectArray[88] = "\u0016\u0015\u001ac{\"\u0000D\u001azK9\u0007~\u001an/&R\u0012@z0:";
    }

    private static Class calcClass_677(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoHole.calcInt_925(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoHole.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2031(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2032(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2033(long l, long l2) {
        int n = AutoHole.calcInt_925(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoHole.calcClass_677(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoHole.calcClass_677(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoHole.calcField_2031(clazz3, string2, clazz2)) != null) {
                    AutoHole.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoHole.calcField_2032(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoHole.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoHole.calcClass_677(1189830774559576L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2031(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2032(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2033(long l, long l2) {
        int n = AutoHole.calcInt_925(l, l2);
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
                clazz3 = AutoHole.calcClass_677(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoHole.calcClass_677(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoHole.calcMethod_2031(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoHole.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoHole.calcClass_677(1189830774559576L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoHole.calcMethod_2032(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoHole.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoHole.calcClass_677(1189830774559576L, 0L);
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

    private static MethodHandle calcMethodHandle_677(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c3' || c == '\u00a3' || c == '\u00a5' || c == '\u00d5') {
                field = AutoHole.calcField_2033(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoHole.calcMethod_2033(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_928(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoHole.calcMethodHandle_677(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1051(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ IBaritoneProvider plainSite_567(long l, long l2) {
        CallSite callSite = siteCS_567;
        if (callSite == null) {
            callSite = siteCS_567 = AutoHole.calcCallSite_1051(MethodHandles.lookup(), "\u00f3", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_568(long l, long l2) {
        CallSite callSite = siteCS_568;
        if (callSite == null) {
            callSite = siteCS_568 = AutoHole.calcCallSite_1051(MethodHandles.lookup(), "\u00f3", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ Settings plainSite_569(long l, long l2) {
        CallSite callSite = siteCS_569;
        if (callSite == null) {
            callSite = siteCS_569 = AutoHole.calcCallSite_1051(MethodHandles.lookup(), "\u00f3", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/Settings;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_570(long l, long l2) {
        CallSite callSite = siteCS_570;
        if (callSite == null) {
            callSite = siteCS_570 = AutoHole.calcCallSite_1051(MethodHandles.lookup(), "\u00f3", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_571(long l, long l2) {
        CallSite callSite = siteCS_571;
        if (callSite == null) {
            callSite = siteCS_571 = AutoHole.calcCallSite_1051(MethodHandles.lookup(), "\u00f3", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_572(long l, long l2) {
        CallSite callSite = siteCS_572;
        if (callSite == null) {
            callSite = siteCS_572 = AutoHole.calcCallSite_1051(MethodHandles.lookup(), "\u00f3", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_573(int n, long l) {
        CallSite callSite = siteCS_573;
        if (callSite == null) {
            callSite = siteCS_573 = AutoHole.calcCallSite_1050(MethodHandles.lookup(), "q", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_574(int n, long l) {
        CallSite callSite = siteCS_574;
        if (callSite == null) {
            callSite = siteCS_574 = AutoHole.calcCallSite_1050(MethodHandles.lookup(), "q", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_575(int n, long l) {
        CallSite callSite = siteCS_575;
        if (callSite == null) {
            callSite = siteCS_575 = AutoHole.calcCallSite_1050(MethodHandles.lookup(), "q", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_576(int n, long l) {
        CallSite callSite = siteCS_576;
        if (callSite == null) {
            callSite = siteCS_576 = AutoHole.calcCallSite_1050(MethodHandles.lookup(), "q", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_577(int n, long l) {
        CallSite callSite = siteCS_577;
        if (callSite == null) {
            callSite = siteCS_577 = AutoHole.calcCallSite_1050(MethodHandles.lookup(), "q", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoHole.class, "calcObject_927", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoHole.class, "calcObject_928", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

