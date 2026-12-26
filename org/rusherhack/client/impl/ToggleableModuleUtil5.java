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
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.FlightMode;
import org.rusherhack.client.impl.SettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ToggleableModuleUtil5
extends ToggleableModule {
    private final NumberSetting<Double> numberSetting;
    private final NumberSetting<Float> numberSetting_1;
    private final BooleanSetting booleanSetting;
    private int intValue;
    private final NumberSetting<Double> numberSetting_2;
    private final NumberSetting<Float> numberSetting_3;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private double doubleValue;
    private int intValue_1;
    private final EnumSetting<FlightMode> enumSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ToggleableModuleUtil5() {
        long l = longValue ^ 0x77785EB22D16L;
        long cfr_ignored_0 = 0x289F3A78F930B10AL ^ l;
        long cfr_ignored_1 = 0x56A2B5E098E73701L ^ l;
        super("Flight", "Fly like a bird", ModuleCategory.MOVEMENT);
        ToggleableModuleUtil5 toggleableModuleUtil5 = this;
        long cfr_ignored_2 = 0x6CF206748BFE0488L ^ l;
        this.enumSetting = new EnumSetting<FlightMode>("Mode", FlightMode.NORMAL);
        ToggleableModuleUtil5 toggleableModuleUtil52 = this;
        long cfr_ignored_3 = 0x113049D12DBEFFF5L ^ l;
        toggleableModuleUtil5.numberSetting_3 = new NumberSetting<Float>("Speed", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(10.0f)).incremental(0.1);
        ToggleableModuleUtil5 toggleableModuleUtil53 = this;
        long cfr_ignored_4 = 0x7498AE5E47532403L ^ l;
        this.numberSetting_1 = new NumberSetting<Float>("VerticalSpeed", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(10.0f)).setVisibility(() -> {
            long l = longValue ^ 0x42AFEB26AF90L;
            if (this.enumSetting.getValue() == FlightMode.NORMAL) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        ToggleableModuleUtil5 toggleableModuleUtil54 = this;
        ToggleableModuleUtil5 toggleableModuleUtil55 = this;
        long cfr_ignored_5 = 0x3D1D91BA744114C3L ^ l;
        toggleableModuleUtil55.booleanSetting_2 = new BooleanSetting("AntiKick", (2 ^ 3) != 0);
        ToggleableModuleUtil5 toggleableModuleUtil56 = this;
        long cfr_ignored_6 = 0x28FBAEB7AE850D77L ^ l;
        toggleableModuleUtil54.booleanSetting_1 = new BooleanSetting("BobFix", (3 & 5) != 0).setHidden(3 >> 1);
        ToggleableModuleUtil5 toggleableModuleUtil57 = this;
        long cfr_ignored_7 = 0x4F7A1D8A8DEF63CBL ^ l;
        toggleableModuleUtil56.booleanSetting = new BooleanSetting("Acceleration", (2 & 5) != 0);
        ToggleableModuleUtil5 toggleableModuleUtil58 = this;
        long cfr_ignored_8 = 0x5BCA61E376347B9CL ^ l;
        toggleableModuleUtil54.numberSetting = new NumberSetting<Double>("Speed", 1.0, 0.0, 2.0).incremental(0.05);
        ToggleableModuleUtil5 toggleableModuleUtil59 = this;
        long cfr_ignored_9 = 0x3E976494D2FE6A0FL ^ l;
        toggleableModuleUtil54.numberSetting_2 = new NumberSetting<Double>("MaxSpeed", 2.0, 1.0, 10.0).incremental(0.1);
        this.doubleValue = 0.0;
        this.intValue_1 = 2 & 5;
        Setting[] settingArray = new Setting[2];
        settingArray[3 ^ 3] = this.numberSetting;
        settingArray[2 ^ 3] = this.numberSetting_2;
        this.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[3 >> 2] = this.booleanSetting_1;
        this.booleanSetting_2.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5];
        settingArray3[3 >> 2] = this.enumSetting;
        settingArray3[2 ^ 3] = this.numberSetting_3;
        settingArray3[2] = this.numberSetting_1;
        settingArray3[3] = this.booleanSetting_2;
        settingArray3[4] = this.booleanSetting;
        this.registerSettings(settingArray3);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private double getDouble_33() {
        var1_1 = ToggleableModuleUtil5.longValue ^ 75884922001013L;
        var3_2 = ElytraFly.getSettingArray_18();
        v0 = ((Boolean)this.booleanSetting_1.getValue()).booleanValue();
        if (var3_2 != null) {
            if (v0 != 0) {
                v0 = PlayerUtils.getInput().hasHorizontalInput();
                if (var3_2 != null) {
                    if (v0 == 0) {
                        switch (this.intValue) {
                            case 0: {
                                return -0.04;
                            }
                            case 1: {
                                return 0.04;
                            }
                        }
                        return 0.0;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                var4_3 = Globals.Minecraft;
                var7_4 = var4_3.player;
                v0 = ((Entity)var7_4).tickCount % 2;
            }
        }
        if (v0 == 0) {
            return 0.04;
        }
        return -0.04;
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x6F3C3C9D4EABL;
        return this.enumSetting.getDisplayValue();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventMove(EventMove var1_1) {
        block23: {
            block26: {
                block25: {
                    block24: {
                        block22: {
                            block21: {
                                block20: {
                                    block19: {
                                        var2_2 = ToggleableModuleUtil5.longValue ^ 105556379617581L;
                                        var4_3 = ElytraFly.getSettingArray_18();
                                        var5_4 = this;
                                        v0 = SettingUtil2.util9.isEnabled_15();
                                        if (var4_3 == null) break block19;
                                        if (v0 != 0) break block20;
                                        v0 = var5_4.intValue_1;
                                    }
                                    if (v0 <= 0) break block21;
                                }
                                return;
                            }
                            this = PlayerUtils.getInput();
                            v1 = var5_4;
                            var6_5 = v1.calcDouble_10(((Float)v1.numberSetting_3.getValue()).floatValue());
                            switch (((FlightMode)var5_4.enumSetting.getValue()).ordinal()) {
                                case 0: {
                                    block4: while (true) {
                                        v2 = false;
                                        do {
                                            if (v2) continue block4;
                                            v2 = true;
                                        } while (var4_3 == null);
                                        break;
                                    }
                                    var8_6 = 0;
                                    v3 = this.jumping();
                                    if (var4_3 != null) {
                                        if (v3 != 0) {
                                            ++var8_6;
                                        }
                                        v3 = this.sneaking();
                                    }
                                    if (var4_3 != null) {
                                        if (v3 != 0) {
                                            // empty if block
                                        }
                                        v3 = --var8_6;
                                    }
                                    if (var4_3 == null) ** GOTO lbl39
                                    if (v3 != 0) ** GOTO lbl40
                                    v3 = (int)((Boolean)var5_4.booleanSetting_2.getValue()).booleanValue();
lbl39:
                                    // 2 sources

                                    if (v3 != 0) ** GOTO lbl41
lbl40:
                                    // 2 sources

                                    var1_1.setY((float)var8_6 * ((Float)var5_4.numberSetting_1.getValue()).floatValue());
lbl41:
                                    // 2 sources

                                    this = PlayerUtils.getDirectionalSpeed(var6_5);
                                    v4 = var5_4;
                                    v5 = var1_1;
                                    v5.setX((double)this[3 >> 2]);
                                    v5.setZ((double)this[5 >> 2]);
                                    break;
                                }
                                case 1: {
                                    var9_8 = Globals.Minecraft;
                                    var12_9 = var9_8.player;
                                    var8_7 = ((Player)var12_9).method_31549();
                                    ((Player)var12_9).method_31549().flying = 3 >> 1;
                                    ((Player)var12_9).method_31549().mayfly = ((Player)var12_9).method_31549().flying;
                                    var8_7.method_7248((float)(0.05000000074505806 * var6_5));
                                }
                                default: {
                                    v4 = var5_4;
                                }
                            }
                            v6 = ((Boolean)v4.booleanSetting_2.getValue()).booleanValue();
                            if (var4_3 == null) break block22;
                            if (v6 == 0) break block23;
                            var15_10 = Globals.Minecraft;
                            var18_11 = var15_10.player;
                            v6 = (int)((Entity)var18_11).method_24828();
                        }
                        if (var4_3 == null) break block24;
                        if (v6 != 0) break block23;
                        var21_12 = Globals.Minecraft;
                        var24_13 = var21_12.player;
                        8923494014592296277L ^ var2_2;
                        v6 = ((Entity)var24_13).tickCount % 20;
                    }
                    if (var4_3 == null) break block25;
                    if (v6 != 0) break block23;
                    v7 = var1_1;
                    if (var4_3 == null) break block26;
                    cfr_temp_0 = v7.getY() - Math.max(0.0, var5_4.getDouble_33());
                    v6 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                }
                if (v6 <= 0) break block23;
                v7 = var1_1;
            }
            v7.setY(-0.04);
        }
    }

    @Subscribe(stage=Stage.POST, priority=-100)
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block3: {
            int n;
            Packet<?> class_25962;
            block5: {
                Setting[] settingArray;
                block4: {
                    block2: {
                        long l = longValue ^ 0x60F8227DAF24L;
                        settingArray = ElytraFly.getSettingArray_18();
                        class_25962 = class_25963;
                        Packet<?> class_25963 = eventPacket$Receive.getPacket();
                        n = class_25963 instanceof ClientboundSetEntityMotionPacket;
                        if (settingArray == null) break block2;
                        if (n == 0) break block3;
                        n = ((ClientboundSetEntityMotionPacket)class_25963).method_11818();
                    }
                    if (settingArray == null) break block4;
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    if (n != ((Entity)class_7462).method_5628()) break block3;
                    n = eventPacket$Receive.isCancelled() ? 1 : 0;
                }
                if (settingArray == null) break block5;
                if (n != 0) break block3;
                n = 4;
            }
            Packet<?> class_25964 = class_25962;
            class_25964.doubleValue = 0.0;
            class_25964.intValue_1 = n;
        }
    }

    private double calcDouble_10(double d) {
        long l = longValue ^ 0x64B71FFB66F6L;
        double d2 = d;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        ToggleableModuleUtil5 toggleableModuleUtil5 = this;
        if (settingArray != null) {
            if (((Boolean)toggleableModuleUtil5.booleanSetting.getValue()).booleanValue()) {
                double d3;
                double d4 = this.doubleValue - d;
                double d5 = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                if (settingArray != null) {
                    if (d5 > 0) {
                        d = this.doubleValue;
                    }
                    d5 = (double)PlayerUtils.getInput().hasHorizontalInput();
                }
                if (d5 != false) {
                    d += (Double)this.numberSetting.getValue() / 20.0;
                } else {
                    this.doubleValue = d2;
                    return d2;
                }
                if (d3 > (Double)this.numberSetting_2.getValue()) {
                    d = (Double)this.numberSetting_2.getValue();
                }
                this.doubleValue = d;
                return d;
            }
            toggleableModuleUtil5 = this;
        }
        toggleableModuleUtil5.doubleValue = d2;
        return d;
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x48802957A899L;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        ToggleableModuleUtil5 toggleableModuleUtil5 = toggleableModuleUtil52;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        if (settingArray != null) {
            if (class_7462 == null) {
                return;
            }
            toggleableModuleUtil5.intValue_1 = 5 >> 3;
            toggleableModuleUtil5.doubleValue = ((Float)toggleableModuleUtil5.numberSetting_3.getValue()).floatValue();
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            class_7462 = MonsterRoomFeature.player;
        }
        LocalPlayer ChatTypeDecoration = class_7462;
        ToggleableModuleUtil5 toggleableModuleUtil52 = ((Player)ChatTypeDecoration).method_31549();
        Globals.Minecraft.gameMode.method_2920().method_8382((Abilities)toggleableModuleUtil52);
        toggleableModuleUtil52.method_7248(0.05f);
        Minecraft SaveAllCommand = Globals.Minecraft;
        double d = 0.0;
        double d2 = 0.0;
        double d3 = 0.0;
        LocalPlayer class_7464 = SaveAllCommand.player;
        ((Entity)class_7464).method_18800(d3, d2, d);
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block9: {
            LocalPlayer class_7462;
            block11: {
                int n;
                block10: {
                    Setting[] settingArray;
                    long l;
                    block8: {
                        l = longValue ^ 0x2DB8911E4783L;
                        settingArray = ElytraFly.getSettingArray_18();
                        ToggleableModuleUtil5 toggleableModuleUtil5 = object2;
                        Object object2 = object;
                        object = toggleableModuleUtil5;
                        n = SettingUtil2.util9.isEnabled_15();
                        if (settingArray != null) {
                            if (n != 0) {
                                Object object3 = object;
                                ((ToggleableModuleUtil5)object3).doubleValue = 0.0;
                                ((ToggleableModuleUtil5)object3).intValue_1 = 4;
                                return;
                            }
                            n = ((ToggleableModuleUtil5)object).intValue_1;
                        }
                        if (settingArray != null) {
                            if (n > 0) {
                                ((ToggleableModuleUtil5)object).intValue_1 -= 5 >> 2;
                                return;
                            }
                            n = ((Boolean)((ToggleableModuleUtil5)object).booleanSetting_2.getValue()).booleanValue() ? 1 : 0;
                        }
                        if (settingArray == null) break block8;
                        if (n == 0) break block9;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer ChatTypeDecoration = class_3102.player;
                        n = ((Entity)ChatTypeDecoration).method_24828() ? 1 : 0;
                    }
                    if (settingArray == null) break block10;
                    if (n != 0) break block9;
                    ((ToggleableModuleUtil5)object).intValue += 5 >> 2;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    class_7462 = MonsterRoomFeature.player;
                    if (settingArray == null) break block11;
                    LocalPlayer class_7464 = class_7462;
                    long cfr_ignored_0 = 0x6EF477595B3DAAADL ^ l;
                    n = ((Entity)class_7464).tickCount % 20;
                }
                if (n == 0) {
                    ((ToggleableModuleUtil5)object).intValue = 3 & 4;
                }
                Minecraft SaveAllCommand = Globals.Minecraft;
                class_7462 = SaveAllCommand.player;
            }
            Minecraft class_3105 = Globals.Minecraft;
            LocalPlayer class_7465 = class_3105.player;
            Minecraft SaveOffCommand = Globals.Minecraft;
            LocalPlayer class_7466 = SaveOffCommand.player;
            double d = ((Entity)class_7466).method_18798().z;
            double d2 = super.getDouble_33();
            double d3 = ((Entity)class_7465).method_18798().x;
            LocalPlayer class_7467 = class_7462;
            ((Entity)class_7467).method_18800(d3, d2, d);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ToggleableModuleUtil5.longValue = VectorUtil.calcUtil3_2(3813262368002747552L, 321161971634062376L, MethodHandles.lookup().lookupClass()).calcLong_10(5377902503142L);
                        ToggleableModuleUtil5.listOfObject = new Object[108];
                        ToggleableModuleUtil5.listOfString_2 = new String[108];
                        ToggleableModuleUtil5.doVoid_687();
                        ToggleableModuleUtil5.map = new HashMap<K, V>(13);
                        var11 = ToggleableModuleUtil5.longValue ^ 8289899247064L;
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
                        var20_3 = new String[10];
                        var18_4 = 0;
                        var17_5 = "}\u00e9\u00d3o\u0004\u00dc,#\u00e9I\u00e3\u00f6\u00c0RNL\u0010b3B\u00de\u00e2\u00b7f\u00b3\u009c6\u00b7\u00fa\u0099^sy Oi\u00e2\u00d3\u0080L\u00c7\u009e\u0090\u00ca\u00e4X\u00d7g\f\u00b9\u0006\u00f2\u00c2\u00a8\u0018860\u0097\u00c5\u009cJ\u008d\u00d4\u00c9?\u0010]3\u00c6S\u00f0w\u00d7r\u00e0\u00c6|\n\u00f1\u0013\u00c5\u0000\u0010\u00c2\u00c1#\u000b\u00cc-f\u0082\t\u00d6W\u00f9\u00f8\u0017\u0095m \u00f9\u00fe\u00edY%\u0003\u0019\u00d3J\u008b\u00cb\u00ae\u0010v\u00b1\u00ecs\u0093\u000fG\u0084\u0019\u00a7Wp\u0095z[\u00c3\u0094\u00den \u00dd07\u0094\u00824\u00db\u00f0ZZ\u0080/\u00d1Dw\u0007R\u00ea\u00cf\u00c5\u0096\u00ca\u00f9\u00e1\u00cb'\u0017\u00e6~\u00aa'\u0004 d\u00e6\u008e~\u00a9qm\u009e\u0010\u00be\u0099\u0097p\u00bf\u00b2\u00be\u0080\u009e\u00c8\u00fe\u001b\u00b4[!\u00b2r*(L\u00fbhP";
                        var19_6 = "}\u00e9\u00d3o\u0004\u00dc,#\u00e9I\u00e3\u00f6\u00c0RNL\u0010b3B\u00de\u00e2\u00b7f\u00b3\u009c6\u00b7\u00fa\u0099^sy Oi\u00e2\u00d3\u0080L\u00c7\u009e\u0090\u00ca\u00e4X\u00d7g\f\u00b9\u0006\u00f2\u00c2\u00a8\u0018860\u0097\u00c5\u009cJ\u008d\u00d4\u00c9?\u0010]3\u00c6S\u00f0w\u00d7r\u00e0\u00c6|\n\u00f1\u0013\u00c5\u0000\u0010\u00c2\u00c1#\u000b\u00cc-f\u0082\t\u00d6W\u00f9\u00f8\u0017\u0095m \u00f9\u00fe\u00edY%\u0003\u0019\u00d3J\u008b\u00cb\u00ae\u0010v\u00b1\u00ecs\u0093\u000fG\u0084\u0019\u00a7Wp\u0095z[\u00c3\u0094\u00den \u00dd07\u0094\u00824\u00db\u00f0ZZ\u0080/\u00d1Dw\u0007R\u00ea\u00cf\u00c5\u0096\u00ca\u00f9\u00e1\u00cb'\u0017\u00e6~\u00aa'\u0004 d\u00e6\u008e~\u00a9qm\u009e\u0010\u00be\u0099\u0097p\u00bf\u00b2\u00be\u0080\u009e\u00c8\u00fe\u001b\u00b4[!\u00b2r*(L\u00fbhP".length();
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
                            var20_3[var18_4++] = ToggleableModuleUtil5.calcString_618(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00d3\u0010i\u001f\u0018\u0094S\u000fx)#\u00aai4CA\u0091:\u0093\u00e6>\tF%\u0014\u00a8R\u0099\u0088\u00c8b\u008d\u0010\u0019+j\u000f\u00fc\u00ac\u00da\u00da\u00a9\u00b5\u00b5\u0092\u008e\u00fa?\u00b4";
                            var19_6 = "\u00d3\u0010i\u001f\u0018\u0094S\u000fx)#\u00aai4CA\u0091:\u0093\u00e6>\tF%\u0014\u00a8R\u0099\u0088\u00c8b\u008d\u0010\u0019+j\u000f\u00fc\u00ac\u00da\u00da\u00a9\u00b5\u00b5\u0092\u008e\u00fa?\u00b4".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = ToggleableModuleUtil5.calcString_618(var21_9).intern();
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
                ToggleableModuleUtil5.listOfString = var20_3;
                ToggleableModuleUtil5.listOfString_1 = new String[10];
                ToggleableModuleUtil5.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "\u00c8=\u009f%\u00e6}f;e\u00e8\u00aa\u00f4\u00f3\u00bd\u0015.";
                var5_15 = "\u00c8=\u009f%\u00e6}f;e\u00e8\u00aa\u00f4\u00f3\u00bd\u0015.".length();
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
        ToggleableModuleUtil5.listOfLong = var6_12;
        ToggleableModuleUtil5.listOfInteger = new Integer[2];
        ToggleableModuleUtil5.listOfString[0] = ".\u00bbe\u00dc\u0097\u00afFw";
        ToggleableModuleUtil5.listOfString_2[5] = "java/lang/Float";
        ToggleableModuleUtil5.listOfString_2[9] = "java/lang/Void";
        ToggleableModuleUtil5.listOfString_2[12] = "java/lang/Double";
        ToggleableModuleUtil5.listOfString_2[13] = "java/lang/Integer";
        ToggleableModuleUtil5.listOfString_2[15] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_318(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_618(byte[] byArray) {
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

    private static String calcString_619(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x56A2;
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
            ToggleableModuleUtil5.listOfString_1[n2] = ToggleableModuleUtil5.calcString_618(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_823(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableModuleUtil5.calcString_619(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_929(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_826(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x41D6;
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
            ToggleableModuleUtil5.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_827(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ToggleableModuleUtil5.calcInt_826(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_930(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_828(long l, long l2) {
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
            case 0 -> 10;
            case 1 -> 27;
            case 2 -> 2;
            case 3 -> 14;
            case 4 -> 8;
            case 5 -> 34;
            case 6 -> 3;
            case 7 -> 56;
            case 8 -> 58;
            case 9 -> 9;
            case 10 -> 40;
            case 11 -> 16;
            case 12 -> 62;
            case 13 -> 0;
            case 14 -> 36;
            case 15 -> 19;
            case 16 -> 45;
            case 17 -> 42;
            case 18 -> 7;
            case 19 -> 25;
            case 20 -> 46;
            case 21 -> 37;
            case 22 -> 32;
            case 23 -> 51;
            case 24 -> 30;
            case 25 -> 60;
            case 26 -> 29;
            case 27 -> 53;
            case 28 -> 49;
            case 29 -> 50;
            case 30 -> 35;
            case 31 -> 38;
            case 32 -> 17;
            case 33 -> 61;
            case 34 -> 4;
            case 35 -> 54;
            case 36 -> 26;
            case 37 -> 33;
            case 38 -> 59;
            case 39 -> 1;
            case 40 -> 44;
            case 41 -> 6;
            case 42 -> 13;
            case 43 -> 21;
            case 44 -> 52;
            case 45 -> 11;
            case 46 -> 48;
            case 47 -> 24;
            case 48 -> 57;
            case 49 -> 18;
            case 50 -> 22;
            case 51 -> 41;
            case 52 -> 47;
            case 53 -> 31;
            case 54 -> 23;
            case 55 -> 39;
            case 56 -> 28;
            case 57 -> 20;
            case 58 -> 15;
            case 59 -> 43;
            case 60 -> 63;
            case 61 -> 12;
            case 62 -> 55;
            default -> 5;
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
        ToggleableModuleUtil5.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_687() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Dm2\u0005+CXw0Y1WHt{H6DN1&N-BBq2\u0005\u001cX^r\u0006N-BBq2";
        objectArray[1] = "~0w\u0000$au?fOYyf8o\u0006";
        objectArray[2] = ">\u0006jR(&\"\u001ch\u000e222\u001f#\u001f6:4\u001ayR3>!\u0018#\u0207";
        objectArray[3] = "O?C\u0011n\u0000S%AMt\u0014C&\n\\p\u001cE#P\u0011u\u0018P!\nMy\u001bD(V\u0011\u0271";
        objectArray[4] = "2UrK649Zc\u0004^47Up";
        objectArray[5] = Float.TYPE;
        ToggleableModuleUtil5.listOfString_2[5] = "java/lang/Float";
        objectArray[6] = "\u0019\u001dZ-`D\u0005\u0007XqzP\u0015\u0004\u0013`}C\u0013ANffE\u001f\u0001Z-\\D\u001b\rXqAT\u0002\u001bTmu";
        objectArray[7] = "h!ubc:t;w>y.d8</~=b}a)e;n=ubB*s'{\"v";
        objectArray[8] = "BJ\u0015}i<ks\tgk`qg\u0019d qvt\u001f!}wmr\u0013ai<Jc\u000e{g|~=";
        objectArray[9] = Void.TYPE;
        ToggleableModuleUtil5.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "\u0006$\u0007|\u00013\u001a>\u0005 \u001b'\n=N1\u001f/\f8\u0014|\u00126\u0000x\u00067\u00122\u001c$\u0005|\u001e)\r#\f7]\u000b\u00062\u0015>\u0016\u0005\b\"\u00055\u001c4\u0010";
        objectArray[11] = "s+jXQLx${\u0017;Ol(p\\";
        objectArray[12] = Double.TYPE;
        ToggleableModuleUtil5.listOfString_2[12] = "java/lang/Double";
        objectArray[13] = Integer.TYPE;
        ToggleableModuleUtil5.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = "\u001d*\u000f8j\f\u0016%\u001ew\u0006\u000f\u0018'\u001c8*";
        objectArray[15] = Boolean.TYPE;
        ToggleableModuleUtil5.listOfString_2[15] = "java/lang/Boolean";
        objectArray[16] = "W|f1$\u000eKfdm>\u001a[e/|9\t] rz\"\u000fQ`f1\u0014\u0014Wbd~8(]zuv8\u001c";
        objectArray[17] = "{K,M\u0004]gQ.\u0011\u001eIwRe\u0000\u001aAqW?M\u001fEdUe\u00a2";
        objectArray[18] = "ZSP(\nFFIRt\u0010RVJ\u0019e\u0014ZPOC(\u0019C\\\u000fQc\u0019G@SR(\u0015\\QT[cV~ZEBj\u001d";
        objectArray[19] = "_=MPyLv\u0004QJ{\u0010l\u0010AI0\u0001k\u0003G\fm\u0007p\u0005KLyLW\u0014VVw\fcJ";
        objectArray[20] = "'#p5e\u001d;9ri\u007f\t+:9x{\u0001-?c5~\u00058=9\u01bb";
        objectArray[21] = "Z2%'vRD:?h>R^0'/7I\u001e\u0011<)4BQ=\u00003(W\\:64";
        objectArray[22] = "*T=\u001f#q*T*C/~0\u001f*]/k7n~\u0005x";
        objectArray[23] = " \u001b)b\u0000\u0015 \u001b>>\f\u001a:P> \f\u000f=!o{YO";
        objectArray[24] = "P:hXa\u001eP:\u007f\u0004m\u0011Jq\u007f\u001am\u0004M\u0000/G<";
        objectArray[25] = "B;W/Q\u0005^!UsK\u0011N\"\u001ebO\u0019H'D/B\u0000DgUwF\u001eY:\u001eoF\u0004Z&Bj\r5[,^us\u0011N\"Uu";
        objectArray[26] = "axg/\r=axps\u00012{3pm\u0001'|B!4Yb";
        objectArray[27] = "^1?x7oB+=$-{R(v5)sT-,x,wA/v\u0126";
        objectArray[28] = "\u0013=\fUP}:\u0004\u0010OR! \u0010\u0000L\u00190'\u0003\u0006\tD6<\u0005\nIP}\u001b\u0014\u0017S^=/J";
        objectArray[29] = "a[\u0001C\u00122a[\u0016\u001f\u001e={\u0010\u0016\u0001\u001e(|aDXN";
        objectArray[30] = ")}J7E\u001d5gHk_\t%d\u0003zX\u001a#!HoR\u00062!Y`G\rhJ[|Y\u001c\u0005nCzR\u0004*nOuR";
        objectArray[31] = "W\"0G\u00178K82\u001b\r,[;y\n\t$]>#G\u0004=Q~\u0010\u0005\n/Y<$";
        objectArray[32] = "HHXQv;CGI\u001e\u00175HLMD";
        objectArray[33] = "h\u001b0i\u0017ot\u000125\r{d\u0002y$\tsb\u0007#i\u0004jnG\"3\fvtG8%\u000f\u007fd\u001d$i5vf\u001025,tw\u001c#";
        objectArray[34] = ":ylt H1v};CE$p";
        objectArray[35] = "zYM\"2\fzYZ~>\u0003`\u0012Z`>\u0016gc\b:jS";
        objectArray[36] = "\u001dkr<\u0007\u0017\u0001qp`\u001d\u0003\u0011r;q\u0019\u000b\u0017wa<\u001c\u000f\u0002u;\u03d7";
        objectArray[37] = "\u000f&\u001es\u0013+\u0013<\u001c/\t?\u0003?W>\r7\u0005:\rs\b3\u00108W\u01ae";
        objectArray[38] = "v|h}\u0001<jfj!\u001b(ze!0\u001f |`{}\u00129p j%\u0016'm}!#\u001f(`k}}6?|`{\u001e\u001c?|";
        objectArray[39] = "\u001ak4k\u0004_\u0006q67\u001eK\u0016r}&\u001aC\u0010w'k\u0017Z\u001c7&1\u001fF\u00067\u0003)\u0017S\u0010k\u00061\u001fF\u0006";
        objectArray[40] = "Qr";
        objectArray[41] = ";\u000fOP\u000eW;\u000fX\f\u0002X!DX\u0012\u0002M&5\tJP";
        objectArray[42] = "\u007f~'\rVM\u007f~0QZBe50OZWbDe\u0010\r";
        objectArray[43] = "X\"6z^EX\"!&RJBi!8R_E\u0018sm\u0000\u0018";
        objectArray[44] = "Bpf@11\u0012h-D@9Awv\\,\u000b\u00115,\u000b@mJysGy Wb*;";
        objectArray[45] = "\u0018\t\u0012\u000b!\u0004H\u0011Y\u000fP\f\u001b\u000e\u0002\u0017<>OB]A`i\r\t\u0001@ \b\u001d\nS@P";
        objectArray[46] = "?V):.HfI.m\\CnTN~6qoDib:Ey8wz,\u0015>\u0001vc\"Z\u0002\u0006tbfLeSt`b*";
        objectArray[47] = "\u0014\u0014B4\u001b\u0005\u0010\u0012\u0018hr\u007fl(3\u0010?|wvA7N[BIE1\u0014\u0007";
        objectArray[48] = "{\u0007`<{6p\nh2G9\"_q`\u0000)K\u000brr;|5T70<G{\u0007`<{6p\nh2G";
        objectArray[49] = "Y\u001c\u0006s\u00191\u0000\u0003\u0001$k<\t\u000ed#\u000f.\tr_3\u0015+\u0016\u001eD{\u00105d";
        objectArray[50] = "}I{\u0005D&%\nm\u001b-\"pGQ\u0013F.pG\t\u001bD6dU8\u001fUv\u007f;";
        objectArray[51] = "TFQx\u00199\u0004^\u001a|h1WAAd\u0004\u0003\u0000\u0001\u00119XTSRAb\u0012.PT[ch";
        objectArray[52] = "]P\u0007&\u0019,L\u0016\u0011-|$\\\u0001\u0019z+s\u0002RD\u0016\u0000(Y\u0006EvD2B\u001c";
        objectArray[53] = "^$NJ^u\u0016;\fY1\u00fbg=KTXm\\.JN";
        objectArray[54] = "\u00013\f\u0007*p\u0006`A\u0015R~\u000fh\u0015\u0014;r6f\u0015\u0004?\u0014\u0001`\u0011\u0018(n\u0002f\u000b\u0019R";
        objectArray[55] = "H\u000b\u0004Z}\u0004C\u0006\fTA\u0019\u001fJ\u0002\u000f,+\u0011S\u0015\u0006AE\u0006H\u0014P?\u001aC\n\u0013k";
        objectArray[56] = "E\u0006\f\u0003RgJ\u0018ND?Yo=q5{\u001fE\u0006\f\u0003RgJ\u0018ND";
        objectArray[57] = "c#\u0005*rg+<G9\u001dpZ:Glak';\u00126b\u00199e@+od80\u001a(\u001d";
        objectArray[58] = "\u0015n* ]o\u001aphg0p\u0002cs9Ysx>t-UkAsi6\f\u0017";
        objectArray[59] = "6Qnc\u001f\u001dt\u0015*hv\u0242\f\u001c8x\u0018\u0019k\n90v\u0017b\u001e8t\u0011\u0001cVV";
        objectArray[60] = "\u001bF \u0015\nwSYb\u0006e\u015b\"\f \u0017\u00192\\SeU\u001e\t\u0012B!\u0014^wM\u0007c\u0013e";
        objectArray[61] = "oC!\nw\u0000'\\c\u0019\u0018\u046dV\u00054LtA,Zd\u0012#";
        objectArray[62] = "V{5M\u0012\u001d\b#oH#\u000eM&rCE\u00030*eBB\u0016J)cXCl";
        objectArray[63] = "\u001d-M\u0003Z%\u0016*\u0011Tb!\t1}>R$\u001b1\u0017@\raY6,\u0000\u0003;^+KU\u00039ZM";
        objectArray[64] = "?&<\u000bX~/%n\u000b(q%0;W\u007f&\u007f`e;\u0018a;!dEG$y&";
        objectArray[65] = "Du\frE\u0011C&A`=\u000bD-\faz\u001b- \u001el\\\u000fW#\u0018v]uDu\frE\u0011C&A`=";
        objectArray[66] = "1&\nhfF-0A9_@;!\u0010f3rigL1_\u0019jc\u000e9c\u00149-\u0015\u0001aD7g\u0016f4D5cp";
        objectArray[67] = "Wz\u00008'k\b*^o\u0018p\rzA9}|\rmR0\u0018!\u0015nGof~P,@T$zP}\u0004.{*\u000e*;";
        objectArray[68] = "YuLGDZ\tm\u0007C5YVcXPb\t\u000f7\u0006<\u0004QEk@\u0005IL^2";
        objectArray[69] = "P\\#Q\b%@\u0010~\u0005m4G\u001cU\u000b\u00176A\u001cx\r\u000b2N;a\u0007\u00007*Pg\u0015\u0011`T\u000f\"W\u0016[P\u001c!\b\u00000E[b\u0018m";
        objectArray[70] = "3m,B7J8jp\u0015\u000fN'q\u001f\u007f?K5qv\u0001`\u000ewvMAnTpk*\u0014nVt\r";
        objectArray[71] = "\u0006`yZ'9Vx2^V1\u0005giF:\u0003Q+9\u0019nTXev]m*\u0007 4ZVd\u0016du\u001a(;S&r!f*\u0017g2_9oU`\t\u001f75R}nJ77V\u001b";
        objectArray[72] = "i\u0001\u0016\u0002\u0012\u0003{^\u0002\u0004t\u0013n\u001f(Z\u0018\u0004n\u0005hR\u001b\bb\u0019\u0012Q\u001d\u0012cc\u0002Y\nQe\b\u0010\u0006\u001eW\u0003";
        objectArray[73] = "\u0001A mwy\u0006O'=\u001dh\u001ec*jvd\u0001L.`\u001d`\nH\"vgc\fR#\f";
        objectArray[74] = ")K\u0000\\\r\u001bv\u0005HG|\u0007wR\u001bZ\"\u0000wH\u001f&@U-KJ\u001aM\u0006cPr";
        objectArray[75] = "\u000e\u001bw\u001em\bQK)IR\t_\f\u0012\u0013)\u0013X\u0011(\u0013.\u00032\u001d4\u001foH\u000b\f1\u00135r\u000e\u001bw\u001em\bQK)IR";
        objectArray[76] = "wJ}\u001a\u001c,?U?\ts\u0247N\fh\\\u001fm4S8\u0002H";
        objectArray[77] = "8\u000e.L^^fVtIoO7MQD\u0015N,Qw_\u0006K\u001fPi^\u0013/7YqB\u0015U4_kCo";
        objectArray[78] = "\u0005\f+!9h\u0007\u001d##If\u0007\u001f(>%TSZx`y\u0003[\u0005:<5:\u0016\u0018!eI";
        objectArray[79] = "?\u007f\b9^Va'R<o\\?*^5\u000eA6G^9\u000fF#=]?\u0015GY";
        objectArray[80] = "18x\u0018D=\"9bqMk.\u000fz\nZb;2E\u0018F{?Ck\u001fPh,$}\u001e\u0018\u0006";
        objectArray[81] = "\u0010H}%+\u0013XW?6D\u01b3)\u0003e*!\u0011\u0010Nx1x";
        objectArray[82] = "cf%/a\u000br 3$\u0004\u0003b7;sST<`c\u001fj\u0016s!.r:\u000e8%";
        objectArray[83] = "\u001a{#\u000f\u001a/\u0010~=_~{\u0015qF\u0002\u0000a\u0000:8]E#\u0007\u0001vL\u0001bG\u007f)\tCe|18M\u0002%\u0002n}\u000f\u0005\u001e";
        objectArray[84] = "6BUfZ)~]\u0017u5\u01d6\u000fRIe\f1d@\u0016q\n";
        objectArray[85] = "H1\u001a\u001f@>T'QNy3N'\u0004\u001a.b\u0013uQv\u00102O+\u001a\f\u00134U*";
        objectArray[86] = "\u0004,G\u0003[OL3\u0005\u00104\u0434=<[\u0000\rWV.\u0004\u0014\u000b";
        objectArray[87] = "\"\u001c\u0010%|Y&\u0019RdG\u0495I\u0003Ck)\u001d.\u0015B#G\u0013'\u0001Cg \u0005&I-";
        objectArray[88] = "ATlIt\u0010\u0016UaRNQGKaN2FP\u007fmI2JLK{5,RZ\u001b<\f-KTT\u0000\u000b/J\u0010Bg^/H\u0014$";
        objectArray[89] = "u0\u001at?\u0016=/XgP\u0412Lv\u000f2<W6)_lk";
        objectArray[90] = "E6x\\B}U5*\\2r_ \u007f\u0000e%\u0005p#l\u0002bA1 \u0012]'\u00036";
        objectArray[91] = "Jbg+nO\u0002}%8\u0001\u0161s(g)}\n\rw\"kz";
        objectArray[92] = "\u0001uT19s\u000bs^%X\u02c2y7H7>;\u001a \u0002$ ";
        objectArray[93] = "/_gCmig@%P\u0002\u04ba\u0016\u0014\u007fLgk/YbW>";
        objectArray[94] = "-\u001e\u001c\u0014qirPT\u000f\u0000e~\u0004\u0013\u0003Gu\u0017\\RP~#+Q\u0001\u001ee\u001b-\u001e\u001c\u0014qirPT\u000f\u0000";
        objectArray[95] = "i\r@#C3~GS=s\u02fe\u0011\u001eF%\u0012*k\u001d@?\u0013P";
        objectArray[96] = "A&\u0010.i1\t9R=\u0006\u0152x6\f-?)\u0013$S99";
        objectArray[97] = "\u0019\\\\\u0010^aQC\u001e\u00031\u0183 \u0016\\\u0012M$^I\u0019PJ\u001f";
        objectArray[98] = "/\u0010h_g&k\nsE_#>\u000elR3\u0011iC6\r_;bJn\u0005`\u007f6\rv5";
        objectArray[99] = "\u0013i#,9$\u0018n\u007f{\u0001 \u0007u\u0012\u00111%\u0015uyon`WrB/`:Po%z`8T\t";
        objectArray[100] = "\u0014[@VN\u0018M\u000fL\u0014-\u00ebv\u0004D]\u0012\u001cO\u0005]S] ";
        objectArray[101] = "\"P%\u00119Z2\u001cxE\\K5\u0010^L$Y$ly\u0012cKi\u001d'J9NX";
        objectArray[102] = ";\u00009N\u0001i'\u0016r\u001f8d=\u0016'Ko5`Ds'Qe<\u001a9]Rc&\u001b";
        objectArray[103] = "']:\u0004JFoBx\u0017%\u00cf\u001e\u001b/BI\u0007dD\u007f\u001c\u001e";
        objectArray[104] = "WA-zM\u0006\fFjh.\u001dX>r8THVXc~BC";
        objectArray[105] = ";Q~=n(0V\"jV8/MN\u0000f)=M$~9l\u007fJ\u001f";
        objectArray[106] = "x\u0016G\u0000!1(\u000e\f\u0004P9{\u0011W\u001c<\u000b-T\nGa\\q\u0016M\u0012i?m\u0000\u0006CP";
        Object[] objectArray2 = objectArray;
        objectArray[107] = "\u001fB_P\u0007:[\u0016\u0018H7`\u000f\u000f\u0007U[RRHW\b7b\u0019\t\u000e\u000bT~\u000fB_2\td\u0003I\u0001U\\d\u0001Mg";
    }

    private static Class calcClass_608(long l, long l2) {
        Class<?> clazz = null;
        int n = ToggleableModuleUtil5.calcInt_828(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ToggleableModuleUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1824(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1825(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1826(long l, long l2) {
        int n = ToggleableModuleUtil5.calcInt_828(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableModuleUtil5.calcClass_608(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableModuleUtil5.calcClass_608(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableModuleUtil5.calcField_1824(clazz3, string2, clazz2)) != null) {
                    ToggleableModuleUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableModuleUtil5.calcField_1825(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableModuleUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableModuleUtil5.calcClass_608(2310153752554583L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1824(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1825(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1826(long l, long l2) {
        int n = ToggleableModuleUtil5.calcInt_828(l, l2);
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
                clazz3 = ToggleableModuleUtil5.calcClass_608(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableModuleUtil5.calcClass_608(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableModuleUtil5.calcMethod_1824(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableModuleUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableModuleUtil5.calcClass_608(2310153752554583L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableModuleUtil5.calcMethod_1825(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableModuleUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableModuleUtil5.calcClass_608(2310153752554583L, 0L);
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

    private static MethodHandle calcMethodHandle_608(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d5' || c == '\u00e9' || c == '\u00c2' || c == 'Z') {
                field = ToggleableModuleUtil5.calcField_1826(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ToggleableModuleUtil5.calcMethod_1826(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ca' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'h' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_824(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ToggleableModuleUtil5.calcMethodHandle_608(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_931(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil5.class, "calcObject_823", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil5.class, "calcInt_827", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil5.class, "calcObject_824", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

