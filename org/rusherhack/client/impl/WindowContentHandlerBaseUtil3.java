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
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventEntity;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class WindowContentHandlerBaseUtil3
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Float> numberSetting_1;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final NumberSetting<Integer> numberSetting_2;
    private final BooleanSetting booleanSetting_5;
    private final NumberSetting<Integer> numberSetting_3;
    private final StringSetting stringSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public WindowContentHandlerBaseUtil3() {
        block0: {
            long l = longValue ^ 0x73D6D681358AL;
            long cfr_ignored_0 = 0x63F6E6623173EBD0L ^ l;
            long cfr_ignored_1 = 0x2194F7BC75260D19L ^ l;
            super("RotationLock", "Lock your yaw and pitch", ModuleCategory.PLAYER);
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil3 = this;
            long cfr_ignored_2 = 0x33A5C557A78CFC83L ^ l;
            this.booleanSetting_3 = new BooleanSetting("Yaw", (2 ^ 3) != 0);
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil32 = this;
            long cfr_ignored_3 = 0x51CC589C91C82696L ^ l;
            windowContentHandlerBaseUtil3.booleanSetting_4 = new BooleanSetting("Custom", (3 & 4) != 0);
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil33 = this;
            long cfr_ignored_4 = 0x59E980A7ADC8097DL ^ l;
            this.numberSetting = new NumberSetting<Float>("Yaw", Float.valueOf(0.0f), Float.valueOf(-180.0f), Float.valueOf(180.0f)).incremental(45.0);
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil34 = this;
            long cfr_ignored_5 = 0x7313AE4925BC3DBAL ^ l;
            long cfr_ignored_6 = 0x5C47BBA357D7DB5FL ^ l;
            long cfr_ignored_7 = 0x2534D1C496A2365CL ^ l;
            this.numberSetting_2 = new NumberSetting<Integer>("Angles", 8, 4, 24).setVisibility(() -> {
                long l = longValue ^ 0x2E6B977FF17AL;
                int n = AutoEat.getInt_73();
                boolean bl = (Boolean)this.booleanSetting_4.getValue();
                if (n == 0) {
                    if (!bl) {
                        return 3 >> 1;
                    }
                    bl = false;
                }
                return bl;
            });
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil35 = this;
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil36 = this;
            long cfr_ignored_8 = 0x4A7222CCDD8AB350L ^ l;
            windowContentHandlerBaseUtil36.booleanSetting_2 = new BooleanSetting("Pitch", (2 & 5) != 0);
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil37 = this;
            long cfr_ignored_9 = 0x4EB2BBDC7C06859BL ^ l;
            windowContentHandlerBaseUtil35.booleanSetting = new BooleanSetting("Custom", (3 ^ 3) != 0);
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil38 = this;
            long cfr_ignored_10 = 0x5FE91CC3303BD4DL ^ l;
            windowContentHandlerBaseUtil37.numberSetting_1 = new NumberSetting<Float>("Pitch", Float.valueOf(0.0f), Float.valueOf(-90.0f), Float.valueOf(90.0f)).incremental(1.0);
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil39 = this;
            long cfr_ignored_11 = 0x378115A168DFA175L ^ l;
            long cfr_ignored_12 = 0x3A4E77B6760BAC52L ^ l;
            long cfr_ignored_13 = 0x53DD138B87C61865L ^ l;
            windowContentHandlerBaseUtil35.numberSetting_3 = new NumberSetting<Integer>("Angles", 8, 4, 24).setVisibility(() -> {
                long l = longValue ^ 0x2F08C3A596C2L;
                int n = AutoEat.getInt_74();
                boolean bl = (Boolean)this.booleanSetting.getValue();
                if (n != 0) {
                    if (!bl) {
                        return (2 ^ 3) != 0;
                    }
                    bl = false;
                }
                return bl;
            });
            int n = AutoEat.getInt_74();
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil310 = this;
            long cfr_ignored_14 = 0x245195F2FEE5985AL ^ l;
            windowContentHandlerBaseUtil310.booleanSetting_5 = new BooleanSetting("WaypointLock", (3 ^ 3) != 0);
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil311 = this;
            long cfr_ignored_15 = 0x5F4C76DE9E760204L ^ l;
            long cfr_ignored_16 = 0x65959A5CF33E168AL ^ l;
            this.stringSetting = new StringSetting("Name", "waypoint name here").setNameVisible((3 ^ 3) != 0);
            WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil312 = this;
            long cfr_ignored_17 = 0x156B46C2108A042L ^ l;
            windowContentHandlerBaseUtil311.booleanSetting_1 = new BooleanSetting("Hard", 3 >> 2);
            Setting[] settingArray = new Setting[2];
            settingArray[3 ^ 3] = this.numberSetting_2;
            settingArray[3 >> 1] = this.booleanSetting_4;
            this.booleanSetting_3.addSubSettings(settingArray);
            Setting[] settingArray2 = new Setting[4 ^ 5];
            settingArray2[3 ^ 3] = this.numberSetting;
            this.booleanSetting_4.addSubSettings(settingArray2);
            Setting[] settingArray3 = new Setting[2];
            settingArray3[3 >> 2] = this.numberSetting_3;
            settingArray3[3 & 5] = this.booleanSetting;
            this.booleanSetting_2.addSubSettings(settingArray3);
            int n2 = n;
            Setting[] settingArray4 = new Setting[5 >> 2];
            settingArray4[3 & 4] = this.numberSetting_1;
            this.booleanSetting.addSubSettings(settingArray4);
            Setting[] settingArray5 = new Setting[4 ^ 5];
            settingArray5[3 & 4] = this.stringSetting;
            this.booleanSetting_5.addSubSettings(settingArray5);
            Setting[] settingArray6 = new Setting[4];
            settingArray6[5 >> 3] = this.booleanSetting_3;
            settingArray6[2 ^ 3] = this.booleanSetting_2;
            settingArray6[2] = this.booleanSetting_5;
            settingArray6[3] = this.booleanSetting_1;
            this.registerSettings(settingArray6);
            if (Setting.isEnabled_2550()) break block0;
            AutoEat.setInt_24(++n2);
        }
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        long l = longValue ^ 0x4A866B9D2C7FL;
        WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil3 = object2;
        Object object2 = object;
        object = windowContentHandlerBaseUtil3;
        super.doVoid_842();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doVoid_842() {
        block21: {
            block22: {
                block18: {
                    block20: {
                        block19: {
                            block15: {
                                block17: {
                                    block16: {
                                        var1_3 = WindowContentHandlerBaseUtil3.longValue ^ 115304075957195L;
                                        var4_4 = this;
                                        2449747286864626658L ^ var1_3;
                                        var0_1 = 360 / (Integer)var4_4.numberSetting_2.getValue();
                                        1770126963580336271L ^ var1_3;
                                        var5_5 = 360 / (Integer)var4_4.numberSetting_3.getValue();
                                        var3_7 = AutoEat.getInt_74();
                                        v0 = ((Boolean)var4_4.booleanSetting_4.getValue()).booleanValue();
                                        if (var3_7 == 0) ** GOTO lbl24
                                        if (v0 != 0) {
                                            v1 = ((Float)var4_4.numberSetting.getValue()).floatValue();
                                        } else {
                                            var7_8 = Globals.Minecraft;
                                            var10_9 = var7_8.player;
                                            v0 = Math.round(((Entity)var10_9).method_36454() / (float)var0_1) * var0_1;
lbl24:
                                            // 2 sources

                                            v1 = v0;
                                        }
                                        var6_10 = v1;
                                        v2 = ((Boolean)var4_4.booleanSetting.getValue()).booleanValue();
                                        if (var3_7 == 0) ** GOTO lbl34
                                        if (v2 != 0) {
                                            v3 = ((Float)var4_4.numberSetting_1.getValue()).floatValue();
                                        } else {
                                            var13_11 = Globals.Minecraft;
                                            var16_12 = var13_11.player;
                                            v2 = Math.round(((Entity)var16_12).method_36455() / (float)var5_5) * var5_5;
lbl34:
                                            // 2 sources

                                            v3 = v2;
                                        }
                                        var0_2 = v3;
                                        v4 = (Boolean)var4_4.booleanSetting_5.getValue();
                                        if (var3_7 == 0) break block15;
                                        if (!v4) break block16;
                                        var5_6 = JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypointForCurrentServer((String)var4_4.stringSetting.getValue());
                                        v5 /* !! */  = var5_6;
                                        if (var3_7 == 0) break block17;
                                        if (v5 /* !! */  != null) {
                                            v6 = RotationUtils.getRotations(var5_6.getPos());
                                            var6_10 = v6[3 & 4];
                                            var0_2 = v6[5 >> 2];
                                        }
                                    }
                                    v5 /* !! */  = var4_4.booleanSetting_3.getValue();
                                }
                                v4 = (Boolean)v5 /* !! */ ;
                            }
                            if (var3_7 == 0) break block18;
                            if (!v4) break block19;
                            var19_13 = Globals.Minecraft;
                            var23_14 = var6_10;
                            var22_15 = var19_13.player;
                            ((Entity)var22_15).method_36456(var23_14);
                            var26_16 = Globals.Minecraft;
                            var29_17 = var26_16.player;
                            v7 /* !! */  = ((Entity)var29_17).method_49694();
                            if (var3_7 == 0) break block20;
                            if (v7 /* !! */  != null) {
                                var32_18 = Globals.Minecraft;
                                var35_19 = var32_18.player;
                                var39_20 = var6_10;
                                var38_21 = ((Entity)var35_19).method_49694();
                                var38_21.method_36456(var39_20);
                            }
                        }
                        v7 /* !! */  = var4_4.booleanSetting_2.getValue();
                    }
                    v4 = (Boolean)v7 /* !! */ ;
                }
                if (!v4) break block21;
                var42_22 = Globals.Minecraft;
                var46_23 = var0_2;
                var45_24 = var42_22.player;
                ((Entity)var45_24).method_36457(var46_23);
                var49_25 = Globals.Minecraft;
                var52_26 = var49_25.player;
                v8 = ((Entity)var52_26).method_49694();
                if (var3_7 == 0) break block22;
                if (v8 == null) break block21;
                var55_27 = Globals.Minecraft;
                var58_28 = var55_27.player;
                v8 = ((Entity)var58_28).method_49694();
            }
            var62_29 = var0_2;
            var61_30 = v8;
            var61_30.method_36457(var62_29);
        }
    }

    @Subscribe
    private void setEventEntity(EventEntity object) {
        block3: {
            Object object2;
            block7: {
                Object object3;
                block8: {
                    int n;
                    block9: {
                        int n2;
                        block5: {
                            block6: {
                                block4: {
                                    block2: {
                                        long l = longValue ^ 0x3C4FA7C8CFL;
                                        n2 = AutoEat.getInt_74();
                                        WindowContentHandlerBaseUtil3 windowContentHandlerBaseUtil3 = object3;
                                        object3 = object;
                                        object = windowContentHandlerBaseUtil3;
                                        Object object4 = object3;
                                        Minecraft class_3102 = Globals.Minecraft;
                                        LocalPlayer class_7462 = class_3102.player;
                                        Entity class_12972 = ((EventEntity)object4).getclass_1297();
                                        n = class_12972.equals((Object)class_7462);
                                        if (n2 == 0) break block2;
                                        if (n == 0) break block3;
                                        n = ((Boolean)((WindowContentHandlerBaseUtil3)object).booleanSetting_1.getValue()).booleanValue();
                                    }
                                    if (n2 == 0) break block4;
                                    if (n == 0) break block3;
                                    Object object4 = object;
                                    super.doVoid_842();
                                    n = ((Boolean)((WindowContentHandlerBaseUtil3)object4).booleanSetting_3.getValue()).booleanValue() ? 1 : 0;
                                }
                                if (n2 == 0) break block5;
                                if (n == 0) break block6;
                                object2 = object3;
                                if (n2 == 0) break block7;
                                if (Math.abs(((EventEntity)object2).getDouble_4()) > 0.0) break block8;
                            }
                            n = ((Boolean)((WindowContentHandlerBaseUtil3)object).booleanSetting_2.getValue()).booleanValue() ? 1 : 0;
                        }
                        if (n2 == 0) break block9;
                        if (n == 0) break block3;
                        object2 = object3;
                        if (n2 == 0) break block7;
                        double d = Math.abs(((EventEntity)object2).getDouble_5()) - 0.0;
                        n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
                    }
                    if (n <= 0) break block3;
                }
                object2 = object3;
            }
            ((EventCancellable)object2).setCancelled(5 >> 2);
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
                        WindowContentHandlerBaseUtil3.longValue = VectorUtil.calcUtil3_2(-4942123493100126536L, 2430542454436038007L, MethodHandles.lookup().lookupClass()).calcLong_10(259404072242348L);
                        WindowContentHandlerBaseUtil3.listOfObject = new Object[90];
                        WindowContentHandlerBaseUtil3.listOfString_2 = new String[90];
                        WindowContentHandlerBaseUtil3.doVoid_843();
                        WindowContentHandlerBaseUtil3.map = new HashMap<K, V>(13);
                        var11 = WindowContentHandlerBaseUtil3.longValue ^ 15514282980797L;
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
                        var20_3 = new String[14];
                        var18_4 = 0;
                        var17_5 = "\u00bd\u0089\u00aa!|\u00fd\u0080\u0088MC*\u00de\u00df\u00bb\u00c2.\u0010\u00f7i\u00b5\u0082\u0013\u00f2\\\u009b\u00e5\u00c9:}2F\u00f6C\u0010\u00a5\u0006-a\u00d7u\u00ce\u00baG\u0080p\u00db\u009c\u00d8\u00ab\u00c4\u0010\u0090\u00d2\u0092\u00cc\u008f\u00a7\u0096\u00c2a\u00fc\u00fa4\u00c1|\u00a6\u00d2\u0010\u0001(}qN\u0007\u00f7,m!\u00f6J\u00e4S\u00162(\u00ab\u00e3\u009d#\u008a\u00ba\u00873\u00bfw\u00b4\u000eu\u00f1\u0086\u009a(W\u00caA\u001a%(\u00e1\u00e3\u00cd0\u00cc,\u008e\u0096L\u0083g\u00cb\u00ad\u00e6\u00f1/\u00c1 \u008fE .\u0084/\u00d8e\u00a8\u008d\u00ab&d\u00be\u00f7\u0091\u00f6tI\u00a5U\t*g\u0088\u00f9/\u008c\u0093(p\n\u0010\u00e6\u000b\u00b2\f\u00cb\u0004\u0085wQ\u0014Q\u009d\u0007\u0000\u00c4\u00a4\u0010]\u00c3\u00b8uQ\u00a0\u00c0|B\u00df8\u0098m\u0016B\u00f3\u0010\u00cbpn\u00b8\u0087\u0005\u00a1\u00e4\b\u00be\u00ed*W0n\u00c1\u0010\u00c6`\u0084\u0095)\u00e7\u008f6\tH\u001d\u00f7\u00b91\u00d4\"(\u0094Z{&S\u00ab\b\u00ee\u00b0t\u0084/f\u0088-\u0090\u0015y\u0095\u00da\u00bf\u00b4i_P\u0012:U\u0084\u008c3\u00d6..\u00cdB]\u0019fL";
                        var19_6 = "\u00bd\u0089\u00aa!|\u00fd\u0080\u0088MC*\u00de\u00df\u00bb\u00c2.\u0010\u00f7i\u00b5\u0082\u0013\u00f2\\\u009b\u00e5\u00c9:}2F\u00f6C\u0010\u00a5\u0006-a\u00d7u\u00ce\u00baG\u0080p\u00db\u009c\u00d8\u00ab\u00c4\u0010\u0090\u00d2\u0092\u00cc\u008f\u00a7\u0096\u00c2a\u00fc\u00fa4\u00c1|\u00a6\u00d2\u0010\u0001(}qN\u0007\u00f7,m!\u00f6J\u00e4S\u00162(\u00ab\u00e3\u009d#\u008a\u00ba\u00873\u00bfw\u00b4\u000eu\u00f1\u0086\u009a(W\u00caA\u001a%(\u00e1\u00e3\u00cd0\u00cc,\u008e\u0096L\u0083g\u00cb\u00ad\u00e6\u00f1/\u00c1 \u008fE .\u0084/\u00d8e\u00a8\u008d\u00ab&d\u00be\u00f7\u0091\u00f6tI\u00a5U\t*g\u0088\u00f9/\u008c\u0093(p\n\u0010\u00e6\u000b\u00b2\f\u00cb\u0004\u0085wQ\u0014Q\u009d\u0007\u0000\u00c4\u00a4\u0010]\u00c3\u00b8uQ\u00a0\u00c0|B\u00df8\u0098m\u0016B\u00f3\u0010\u00cbpn\u00b8\u0087\u0005\u00a1\u00e4\b\u00be\u00ed*W0n\u00c1\u0010\u00c6`\u0084\u0095)\u00e7\u008f6\tH\u001d\u00f7\u00b91\u00d4\"(\u0094Z{&S\u00ab\b\u00ee\u00b0t\u0084/f\u0088-\u0090\u0015y\u0095\u00da\u00bf\u00b4i_P\u0012:U\u0084\u008c3\u00d6..\u00cdB]\u0019fL".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = WindowContentHandlerBaseUtil3.calcString_815(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00fb\u00a84m\u00bc\u008f\u0004nw\u009cc\u00b7\u00ca\u0089[\u00ba \u0018n\u008d2\u00b7|\u00adu\u00caI\u00d1\u000b%\u0084y\u00ec\u00b7\u00ee\u00c4\u00c3uX\u00d2\u0000\u00c3-\u00e4\u00c3\u0086\u00e4\u00f6\u00f9";
                            var19_6 = "\u00fb\u00a84m\u00bc\u008f\u0004nw\u009cc\u00b7\u00ca\u0089[\u00ba \u0018n\u008d2\u00b7|\u00adu\u00caI\u00d1\u000b%\u0084y\u00ec\u00b7\u00ee\u00c4\u00c3uX\u00d2\u0000\u00c3-\u00e4\u00c3\u0086\u00e4\u00f6\u00f9".length();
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
                            var20_3[var18_4++] = WindowContentHandlerBaseUtil3.calcString_815(var21_9).intern();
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
                WindowContentHandlerBaseUtil3.listOfString = var20_3;
                WindowContentHandlerBaseUtil3.listOfString_1 = new String[14];
                WindowContentHandlerBaseUtil3.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "l\u0096\u0089J\u00f7\u009cdz\u00a2T\u0099\u0080\u00be/\u00a2\\Np\u00f5\u00c0\fo\u0007\u00d9;\u00f5R\u001e\u00c6\u00914\u0098";
                var5_15 = "l\u0096\u0089J\u00f7\u009cdz\u00a2T\u0099\u0080\u00be/\u00a2\\Np\u00f5\u00c0\fo\u0007\u00d9;\u00f5R\u001e\u00c6\u00914\u0098".length();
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
                    var4_14 = "\u00c5\u0092SR\u00aaF\u00ec\u00c4\u00b2\u00a0\u00f8\u00c8\u0015kg\u00ae";
                    var5_15 = "\u00c5\u0092SR\u00aaF\u00ec\u00c4\u00b2\u00a0\u00f8\u00c8\u0015kg\u00ae".length();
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
        WindowContentHandlerBaseUtil3.listOfLong = var6_12;
        WindowContentHandlerBaseUtil3.listOfInteger = new Integer[6];
        WindowContentHandlerBaseUtil3.listOfString[2] = "\u00a7^\r\u00d3\u00ef@\u008c\u0090";
        WindowContentHandlerBaseUtil3.listOfString[12] = "\r\"\u00bf\u008a\u0092\u00b1Q\u0089";
        WindowContentHandlerBaseUtil3.listOfString_2[4] = "java/lang/Void";
        WindowContentHandlerBaseUtil3.listOfString_2[7] = "java/lang/Integer";
        WindowContentHandlerBaseUtil3.listOfString_2[16] = "java/lang/Float";
        WindowContentHandlerBaseUtil3.listOfString_2[17] = "java/lang/Boolean";
        WindowContentHandlerBaseUtil3.listOfString_2[20] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_396(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_815(byte[] byArray) {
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

    private static String calcString_816(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7877;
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
            WindowContentHandlerBaseUtil3.listOfString_1[n2] = WindowContentHandlerBaseUtil3.calcString_815(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1035(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WindowContentHandlerBaseUtil3.calcString_816(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1175(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1026(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7DE0;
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
            WindowContentHandlerBaseUtil3.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1027(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = WindowContentHandlerBaseUtil3.calcInt_1026(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1176(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1028(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 58;
            case 2 -> 60;
            case 3 -> 5;
            case 4 -> 31;
            case 5 -> 27;
            case 6 -> 1;
            case 7 -> 26;
            case 8 -> 37;
            case 9 -> 47;
            case 10 -> 30;
            case 11 -> 40;
            case 12 -> 3;
            case 13 -> 51;
            case 14 -> 23;
            case 15 -> 52;
            case 16 -> 16;
            case 17 -> 57;
            case 18 -> 32;
            case 19 -> 17;
            case 20 -> 0;
            case 21 -> 19;
            case 22 -> 25;
            case 23 -> 9;
            case 24 -> 39;
            case 25 -> 49;
            case 26 -> 34;
            case 27 -> 15;
            case 28 -> 12;
            case 29 -> 4;
            case 30 -> 63;
            case 31 -> 29;
            case 32 -> 28;
            case 33 -> 42;
            case 34 -> 46;
            case 35 -> 48;
            case 36 -> 54;
            case 37 -> 59;
            case 38 -> 35;
            case 39 -> 43;
            case 40 -> 20;
            case 41 -> 38;
            case 42 -> 36;
            case 43 -> 14;
            case 44 -> 18;
            case 45 -> 10;
            case 46 -> 33;
            case 47 -> 7;
            case 48 -> 13;
            case 49 -> 41;
            case 50 -> 62;
            case 51 -> 6;
            case 52 -> 2;
            case 53 -> 22;
            case 54 -> 56;
            case 55 -> 50;
            case 56 -> 61;
            case 57 -> 45;
            case 58 -> 11;
            case 59 -> 44;
            case 60 -> 53;
            case 61 -> 8;
            case 62 -> 24;
            default -> 55;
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
        WindowContentHandlerBaseUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_843() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "I\u0001P#AKU\u001bR\u007f[_E\u0018\u0019n_WC\u001dC#ZSV\u001f\u0019\u040b";
        objectArray[1] = "$/G\u0010\u0010z85EL\nn(6\u000e]\r}.sS[\u0016{\"3G\u0010 `$1E_\f\\.)TW\fh";
        objectArray[2] = "i1i+xRu+kwbFe( feUcm}`~So-i+YBr7gkm";
        objectArray[3] = "0\u000euQ\u0012\u001b\u00197iK\u0010G\u0003#yH[V\u00040\u007f\r\u0006P\u001f6sM\u0012\u001b8'nW\u001c[\fy";
        objectArray[4] = Void.TYPE;
        WindowContentHandlerBaseUtil3.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "F\u0018)M\u00186Z\u0002+\u0011\u0002\"J\u0001`\u0000\u00051LD=\u0006\u001e7@\u0004)M$6D\b+\u00119&]\u001e'\r\r";
        objectArray[6] = "\u00163\u0011\u0017w-\u001d<\u0000X\u0010/\b7\u0000\u0013+";
        objectArray[7] = Integer.TYPE;
        WindowContentHandlerBaseUtil3.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = "0IS(s~,SQtij<P\u001aemb:U@(`{6\u0015Rc`\u007f*IQ(ld;NXc/F0_Ajd";
        objectArray[9] = "$$A:\u001au\r\u001d] \u0018)\u0017\tM#S8\u0010\u001aKf\u000e>\u000b\u001cG&\u001au,\rZ<\u00145\u0018S";
        objectArray[10] = "H.\u007f\u007f \u0002H.h#,\rReh=,\u0018U\u0014:d|";
        objectArray[11] = "(Z5,oy4@7pum$C|aqe\"F&,||.\u0006'k3{.F6mj\"\u0010A<fr{\u0004G<vxb3`3ly`\"Z\u0010cni";
        objectArray[12] = " .k\u00025\u0017+!zMH\u000f8&s\u0004";
        objectArray[13] = "(GwB1:4]u\u001e+.$^>\u000f/&\"[dB*\"7Y>\u0274";
        objectArray[14] = "#\u0014\u0012B\u0018l?\u000e\u0010\u001e\u0002x/\r[\u000f\u0006p)\b\u0001B\u000bi%H\u0013\t\u000bm9\u0014\u0010B\u0007v(\u0013\u0019\tDT#\u0002\u0000\u0000\u000fZ-\u0012\u0010\u000b\u0005k5";
        objectArray[15] = "\\1k-\u0017IW>zb\u007fIY1i";
        objectArray[16] = Float.TYPE;
        WindowContentHandlerBaseUtil3.listOfString_2[16] = "java/lang/Float";
        objectArray[17] = Boolean.TYPE;
        WindowContentHandlerBaseUtil3.listOfString_2[17] = "java/lang/Boolean";
        objectArray[18] = "\u00157n#/^\u001e8\u007flC]\u0010:}#o";
        objectArray[19] = "!\u0013)1i`=\t+mst-\n`|tg+O=zoa'\u000f)1Ha<\b xHp:\u0015'q|";
        objectArray[20] = Double.TYPE;
        WindowContentHandlerBaseUtil3.listOfString_2[20] = "java/lang/Double";
        objectArray[21] = ".v<I\u0018\u00030~&\u0006P\u0003*t>AY\u0018jU%GZ\u0013%y\u0019]F\u0006(~/Z";
        objectArray[22] = "Dcfd(lXyd82xHz/)6pN\u007fud;iB?g/;m^cdd9vF|`$>7Jcfd\nuJhd8\b|Mts/4zN";
        objectArray[23] = "-w%\ta\u0012&x4F\u0000\u001c-s0\u001c";
        objectArray[24] = "<w\u001b9-f<w\fe!i&<\f{!|!M\\&p";
        objectArray[25] = ";\u001e$$K\\;\u001e3xGS!U3fGF&$g>\u0010";
        objectArray[26] = "\u001d4(k%}\u001d4?7)r\u0007\u007f?))g\u0000\u000emwq#";
        objectArray[27] = "}Y1\u0003I0aC3_S$q@xNW,wE\"\u0003R(bGx\u051a";
        objectArray[28] = "X\tkPAcD\u0013i\f[wT\u0010\"\u001d_\u007fR\u0015xPRf^U\u007f\u0007@bR\u0016\"\tRoG\u0014e\u0010G8`\u001au\u000e\\\u007fY\u000f";
        objectArray[29] = "-\u0010z-la&\u001fkb\u000fl3\u0019";
        objectArray[30] = "|^*PHi`D(\fR}pGc\u001dVuvB9P[lz\u00028\nSp`\u0002\u001f\u0011N}gE\"\u0010ohz@>";
        objectArray[31] = "\u0015]&WSS\u0015]1\u000b_\\\u000f\u00161\u0015_I\bg`M\r";
        objectArray[32] = "Ey";
        objectArray[33] = "L\u0006-\u0017SaP\u001c/KIu@\u001fdZM}F\u001a>\u0017@dJZ\rUNvB\u00189";
        objectArray[34] = "3clM\u001aa/yn\u0011\u0000u?z%\u0000\u0004}9\u007f\u007fM\u0437";
        objectArray[35] = "\u0019z#{1E\u0005`!'+Q\u0015cj6/Y\u0013f0{*]\u0006dj05U\u0018|7{$Q\u001bmj\u0382";
        objectArray[36] = "\u0006\u0003JTD~\u001a\u0019H\b^j\n\u001a\u0003\u0019Yy\f_H\fSe\u001d_Y\u0003FnG4[\u001fX\u007f*\u0010C\u0019Sg\u0005\u0010O\u0016S";
        objectArray[37] = "jiu\u0017#3|pk&\u03c9K7=0\u001b'50|jC";
        objectArray[38] = "h`\u007f%\u0007gja\u007f\"jc=rM3\u0000Q<bj/\fe*\u001e($\u0018n,}|/\u000f1Q$i>\u000f3o#rv\u001a\n";
        objectArray[39] = "#@Yr6P)]Y{[\u0512DT\u0007pa\u0000.F\u0001lf:";
        objectArray[40] = "mFy\u0001\u0001;hMh\u0018k~8Gt\u0013,nQ\u001e3\u0003\u00070hAdBQ\u0000mFy\u0001\u0001;hMh\u0018k";
        objectArray[41] = "0t\u0012\\p(2u\u0012[\u001d*dv%^y8d\n\u0014Wm+p;@It?\t";
        objectArray[42] = "(OS\u0017#\u0002\"RS\u001eN\u024cO[\r\u0015tR%I\u000b\tsh";
        objectArray[43] = "\b?`v~[Tt`5\u001e\u01739;'7r\u0007\u0000dpv$7";
        objectArray[44] = "\u000f| \"\u0012]T\u007f09)X\u0002\u007f1.EjT=mt\u0016=\u0005=35\u0019]\u0013`?-)\u0007\u0010s4p\u0017\u0000\u000b;!I";
        objectArray[45] = "H9\n\u007f\rVT0]6kZD*\u0007i\u0007h\u0012h[3T?Ch\u0005r[_U5\tjk\u0005V&\u00027U\u0002Mn\u0017\u000e";
        objectArray[46] = ":%dP)P=hvQMD60\u007fG$H\u000f>\u007fW .;)cC1\u0015,9qOM";
        objectArray[47] = "\f\u0001cXn\u0014\u000fMc\r\u0000\t\u0019AB\tf\u0019\u0019Ym\rlr\u001eCq\t|I\tSc\u0005\u0000H\u000bMlY>O\u0010\u0005y`";
        objectArray[48] = "}|\u001fO\u0010Ike\u0001~\u00051&&\u000e\u001e\u0016\bg'\u0014\u0013l\u000e(|\u0005\u0004UO)f\b~";
        objectArray[49] = "B&\u001c>`\u001cT?\u0002\u000f\u0218d\u001d0[},\u000fT5\u001ej";
        objectArray[50] = "\u001b\n&.Ia\u001c\u00194$-r$K )\u001d.\u0014\u0016!1\u0017^\u0014\u0002$d]nI\u0003<n-";
        objectArray[51] = "(\u0014gtV\u001ay\u0000{rf/]$V\u0006<w(\u0014gtV\u001ay\u0000{r";
        objectArray[52] = "H\f.7\u001d^\u0013\u000f>,&[E\u000f?;Ji\u0014Bam\u001a>I\u001c2-@WU\u0015ed&";
        objectArray[53] = ":\u00008\u0018f'8\u00018\u001f\u000b\u0391\u0003\u0014/\u000bb68\u0003?\u0019nJ";
        objectArray[54] = "+\"\f/\u0010*,o\u001e.t*)4\u000e83:@:\r-\u001d({-\u001d?\u0011T+\"\f/\u0010*,o\u001e.t";
        objectArray[55] = "(X8'pO4Qon\u0016C$K51zqr\tik(&#\t7*&F5T;2\u0016\u001c6G0o(\u001b-\u000f%V";
        objectArray[56] = "WK\u000f\bw[AR\u00119\u03c8#\b]HK;HAX\r\\";
        objectArray[57] = "#n0&PKjku1`A~xw9\u0005M~od0`M\"\u007f7n\n_$c0T[]%a=?\u0012X`v\r";
        objectArray[58] = "mb\u001f>}:6a\u000f%F?`a\u000e2*\r6#RhxZg#\f)v:q~\u00001F`rm\u000blxgi%\u001eU";
        objectArray[59] = "\f5\u001a0qw\u000fiS3\u0016e\u0003(3nm\n\n6Zbz2U?Qs\u0016";
        objectArray[60] = "\n>\u001a\u001cU\u001e\u001a6\u001a\rhM\u0007=I\u001f6J\u0007'Mc\u0002\u001d\u0001&\u0010\u0003\u0014@\r> ";
        objectArray[61] = "\u0006\u0000\u0015/X\u0012\u0010\u0019\u000b\u001e\u03c3j[TP#\\\u0014\\\u0015\n{";
        objectArray[62] = "5L@Q\u0017y|I\u0005F'icM#B\\sdP\u0019B[c\u000e\\\rGF\"hS\u0018JC\u00125L@Q\u0017y|I\u0005F'";
        objectArray[63] = "?.^\"LZ=pE/*\u03a8Xy\t.A\u0006b{W5L";
        objectArray[64] = "CNh k*A\u0010s-\r\u01e6$\u001cc1`wH\u001bm)r\u0010";
        objectArray[65] = "\u00000\u001b%\u00196\u00174\u001f&`&n\u007f\u0018gPz^\"\u0019\u007fZ\n^6\u001c*\u0010:\u00037\u0004 `";
        objectArray[66] = "6J%x\u0017| S;I\u04be\u0004k\u001e`t\u0013zl_:,";
        objectArray[67] = "M4#X\u0013%[-=i\u0477]\u0012\"d\u001b_6['!\f";
        objectArray[68] = ".Rt)`98Kj\u0018\u0257AqD3j,*8Av}";
        objectArray[69] = "5\u007f|D\u0018)5h)B##;b Itte5x%C2+d\u007fE\u00181;\u007f";
        objectArray[70] = "/\u0006x\u0015>\u0006&GvJ^U&\u0005I\u001fdPvD#\rbLq~$H2\u0006v\u00146N.\u0001L";
        objectArray[71] = "\u0011]k$\u0017j\rT<mqn\tOo1\n\u0003\u001fRv;\b2KLo/qi\u000eJo)J~\u001eXcU";
        objectArray[72] = "$B~.##._~'N\u04ecCZu-?/*F|zvI";
        objectArray[73] = "\u001fgq}^K\u001al`d4\u0011E~_kP\rN\u0002<8I\u001c\u0013;co\bJ#";
        objectArray[74] = "0\u0002z <\u0000?_ +\u0006\u0001cQ\"=z\u0016te.:z\u001ahQ8F8\u0011|Z>%l\u001ak\u0005C|y\u000bk\u0007}{bC~>";
        objectArray[75] = "\r=K0g\u0003\n3S\"\u0000\u0000\u0002-n4q\u0017\b0W!N\b\u0015\u001aL'z\u0002\t-j0z\u0011\u0002+1my\u0012_!\u00010x\nUQS<qV\b,P`8Uo";
        objectArray[76] = "-Qr\"xFq\u001ara\u0018\u03e0\u001cU5ct\u001a%\nb\"\"*";
        objectArray[77] = "!B\u000fYc\u0005(\u0003\u0001\u0006\u0003E%GXR\u0003U|XB\u000ecC!TZ>>\u0005?V\u000e\u0007aR~\u0000>";
        objectArray[78] = "\u0016\u001ec~\u0004\u0010\u0006\u0016co9S\u0016\u001e$l~C\u007f\u0010gcE\u001d\u001f\u0006:o]-\u0016\u001ec~\u0004\u0010\u0006\u0016co9";
        objectArray[79] = "=\u0007ob)LaLo!I\u0443\f\u0003(#%\u00105\\\u007fbs 6Ab;p\u001e1Z*.I";
        objectArray[80] = "2_h1\tWi\\x*2R?\\y=^`i\u001e%g\u000f78\u001e{&\u0002W.Cw>2";
        objectArray[81] = " 2 :9\u000e*m%mX\u0007!!\u001b?=\u0011\u0012<&72\u0018!]7( \u00150f 82\u0019L12+4\u001d>;m.c|";
        objectArray[82] = "g<y\u000e\u001d\u0001q%g?\u046fy:h<\u0002\u0019\u0007=)fZ";
        objectArray[83] = "\\Hc#H-\u0007Ks8s(QKr/\u001f\u001a\u0007\t.uOMV\tp4C-@T|,s";
        objectArray[84] = "\u001fe['\u001fU\u001d+[`fV\u0011f1~\u001aP\u0000{\f\u007f\u001d9\u0018xZr\n\u0001GqQcf\\\u0006u\biXH@a\n\u0019";
        objectArray[85] = "8q\u000e\u0002-H.h\u00103\u012b0e%K\u000e)Nbd\u0011V";
        objectArray[86] = "3GH@B_%^Vq\u007f'mSB\u0014\u0007\u0019jH\n\u0001>";
        objectArray[87] = "\u0018F(\u001fV_\f]+\n-Q\u0015'z\u0010\u0015UECz\u0007@S";
        objectArray[88] = "wQ70V\u001daH)\u0001\u015ae*\u0005r<R\u001b-D(d";
        Object[] objectArray2 = objectArray;
        objectArray[89] = "\u0011\u000e\u001a4\b~\u0007\u0017\u0004\u0005\u0096\u0006\u0019\n\u001di\u0015t\u0013U\u0018>";
    }

    private static Class calcClass_748(long l, long l2) {
        Class<?> clazz = null;
        int n = WindowContentHandlerBaseUtil3.calcInt_1028(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WindowContentHandlerBaseUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2244(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2245(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2246(long l, long l2) {
        int n = WindowContentHandlerBaseUtil3.calcInt_1028(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowContentHandlerBaseUtil3.calcClass_748(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowContentHandlerBaseUtil3.calcClass_748(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowContentHandlerBaseUtil3.calcField_2244(clazz3, string2, clazz2)) != null) {
                    WindowContentHandlerBaseUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowContentHandlerBaseUtil3.calcField_2245(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowContentHandlerBaseUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowContentHandlerBaseUtil3.calcClass_748(1675538431689267L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2244(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2245(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2246(long l, long l2) {
        int n = WindowContentHandlerBaseUtil3.calcInt_1028(l, l2);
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
                clazz3 = WindowContentHandlerBaseUtil3.calcClass_748(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowContentHandlerBaseUtil3.calcClass_748(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowContentHandlerBaseUtil3.calcMethod_2244(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowContentHandlerBaseUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowContentHandlerBaseUtil3.calcClass_748(1675538431689267L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowContentHandlerBaseUtil3.calcMethod_2245(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowContentHandlerBaseUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowContentHandlerBaseUtil3.calcClass_748(1675538431689267L, 0L);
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

    private static MethodHandle calcMethodHandle_748(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c7' || c == 'A' || c == '\u00fb' || c == '\u00e1') {
                field = WindowContentHandlerBaseUtil3.calcField_2246(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WindowContentHandlerBaseUtil3.calcMethod_2246(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1036(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WindowContentHandlerBaseUtil3.calcMethodHandle_748(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1177(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WindowContentHandlerBaseUtil3.class, "calcObject_1035", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WindowContentHandlerBaseUtil3.class, "calcInt_1027", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(WindowContentHandlerBaseUtil3.class, "calcObject_1036", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

