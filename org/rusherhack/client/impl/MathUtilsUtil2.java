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
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.TickShiftMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class MathUtilsUtil2
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private float floatValue;
    private final NumberSetting<Integer> numberSetting;
    private final EnumSetting<TickShiftMode> enumSetting;
    public static MathUtilsUtil2 mathUtilsUtil2;
    private int intValue;
    public boolean boolValue;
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
    private void setEventTimerSpeed(EventTimerSpeed object) {
        block6: {
            float f;
            block5: {
                float f2;
                long l = longValue ^ 0x6611131AD0AEL;
                int n = AutoEat.getInt_74();
                MathUtilsUtil2 mathUtilsUtil2 = object2;
                Object object2 = object;
                Object object3 = object = mathUtilsUtil2;
                if (n != 0) {
                    if (((MathUtilsUtil2)object3).enumSetting.getValue() != TickShiftMode.TIMER) {
                        return;
                    }
                    object3 = object;
                }
                f = (f2 = ((MathUtilsUtil2)object3).floatValue - 1.0f) == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
                if (n == 0) break block5;
                if (f == false) break block6;
                f = 5 >> 2;
            }
            Object object4 = object2;
            ((EventTimerSpeed)object4).setSpeed(((MathUtilsUtil2)object).floatValue);
            ((EventTimerSpeed)object4).setOverrideTimer((boolean)f);
        }
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x3E59750853BEL;
        MathUtilsUtil2 mathUtilsUtil2 = this;
        return String.valueOf(Math.min(mathUtilsUtil2.intValue, (Integer)mathUtilsUtil2.numberSetting.getValue()));
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_2) {
        block22: {
            block20: {
                block21: {
                    block19: {
                        var2_3 = MathUtilsUtil2.longValue ^ 30498674407372L;
                        var4_4 = AutoEat.getInt_73();
                        v0 = this;
                        this = var1_2;
                        var1_2 = v0;
                        v1 = var1_2.boolValue;
                        if (var4_4 != 0) break block19;
                        if (v1) {
                            return;
                        }
                        v2 = var1_2;
                        if (var4_4 != 0) break block20;
                        v1 = super.isEnabled_2000();
                    }
                    if (!v1) break block21;
                    switch (((TickShiftMode)var1_2.enumSetting.getValue()).ordinal()) {
                        case 0: {
                            v3 = var1_2.intValue;
                            if (var4_4 != 0) ** GOTO lbl26
                            if (v3 <= 0) ** GOTO lbl45
                            v3 = 5 >> 3;
                            var1_2.boolValue = 3 >> 1;
lbl26:
                            // 2 sources

                            v4 = var0_1 = v3;
                            while (true) {
                                v5 = var1_2;
                                if (v4 >= Math.min(v5.intValue, (Integer)v5.numberSetting.getValue())) break;
                                var5_5 = Globals.Minecraft;
                                var8_6 = var5_5.player;
                                var8_6.method_5773();
                                v4 = ++var0_1;
                                if (var4_4 == 0) {
                                    continue;
                                }
                                ** GOTO lbl43
                                break;
                            }
                            v6 = var1_2;
                            var1_2.boolValue = 3 ^ 3;
                            if (var4_4 != 0) ** GOTO lbl48
                            v4 = (int)((Boolean)v6.booleanSetting_1.getValue()).booleanValue();
lbl43:
                            // 2 sources

                            if (v4 != 0) {
                                var1_2.toggle();
                            }
lbl45:
                            // 4 sources

                            v6 = var1_2;
lbl48:
                            // 2 sources

                            v6.intValue = 3 ^ 3;
                            return;
                        }
                        case 1: {
                            v7 = var1_2.intValue;
                            if (var4_4 != 0) ** GOTO lbl61
                            if (v7 <= 0) break block22;
                            v8 = var1_2;
                            v9 = v8;
                            v8.intValue -= 5 >> 2;
                            if (var4_4 != 0) ** GOTO lbl70
                            v7 = v9.intValue;
lbl61:
                            // 2 sources

                            if (v7 == 0) {
                                v10 = var1_2;
                                if (var4_4 == 0) {
                                    if (((Boolean)v10.booleanSetting_1.getValue()).booleanValue()) {
                                        var1_2.toggle();
                                    }
                                    v10 = var1_2;
                                }
                                v10.floatValue = 1.0f;
                                return;
                            }
                            v9 = var1_2;
lbl70:
                            // 2 sources

                            v9.floatValue = v9.intValue;
                        }
                        default: {
                            return;
                        }
                    }
                }
                v2 = var1_2;
            }
            var1_2.intValue += 3 >> 1;
            v2.floatValue = 1.0f;
        }
    }

    public MathUtilsUtil2() {
        long l = longValue ^ 0x4BADBE7F9763L;
        MathUtilsUtil2 mathUtilsUtil2 = this;
        long cfr_ignored_0 = 0x15F041E884130F22L ^ l;
        long cfr_ignored_1 = 0x74F08027E716E893L ^ l;
        super("TickShift", "Queue up movements while standing still", ModuleCategory.PLAYER);
        MathUtilsUtil2 mathUtilsUtil22 = this;
        long cfr_ignored_2 = 0x166ABDEE6E27C078L ^ l;
        this.enumSetting = new EnumSetting<TickShiftMode>("Mode", TickShiftMode.NORMAL);
        MathUtilsUtil2 mathUtilsUtil23 = this;
        long cfr_ignored_3 = 0x500689E89E27E40L ^ l;
        long cfr_ignored_4 = 0x1061DEFB84F8D238L ^ l;
        long cfr_ignored_5 = 0x587B1B0F62372CEAL ^ l;
        mathUtilsUtil22.numberSetting = new NumberSetting<Integer>("Ticks", 20, 3 >> 1, 100);
        MathUtilsUtil2 mathUtilsUtil24 = this;
        long cfr_ignored_6 = 0x6005E269C799ABECL ^ l;
        this.booleanSetting_1 = new BooleanSetting("AutoDisable", (3 ^ 3) != 0);
        MathUtilsUtil2 mathUtilsUtil25 = this;
        long cfr_ignored_7 = 0x7868883325A7F4F0L ^ l;
        this.booleanSetting = new BooleanSetting("2b2t", (3 & 5) != 0);
        mathUtilsUtil2.floatValue = 1.0f;
        MathUtilsUtil2.mathUtilsUtil2 = mathUtilsUtil2;
        Setting[] settingArray = new Setting[4];
        settingArray[3 & 4] = this.enumSetting;
        settingArray[3 >> 1] = this.numberSetting;
        settingArray[2] = this.booleanSetting_1;
        settingArray[3] = this.booleanSetting;
        mathUtilsUtil2.registerSettings(settingArray);
    }

    private boolean isEnabled_2000() {
        boolean bl;
        block4: {
            block5: {
                double d;
                block2: {
                    block3: {
                        long l = longValue ^ 0x192E0D11E3F5L;
                        int n = AutoEat.getInt_73();
                        MathUtilsUtil2 mathUtilsUtil2 = mathUtilsUtil22;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        MathUtilsUtil2 mathUtilsUtil22 = ((Entity)class_7462).method_18798();
                        double d2 = ((Vec3)mathUtilsUtil22).x - 0.0;
                        d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                        if (n != 0) break block2;
                        if (d != false) break block3;
                        double d3 = Math.abs(((Vec3)mathUtilsUtil22).y) - 0.1;
                        d = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                        if (n != 0) break block2;
                        if (d > 0) break block3;
                        double d4 = ((Vec3)mathUtilsUtil22).z - 0.0;
                        d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                        if (n != 0) break block2;
                        if (d != false) break block3;
                        bl = PlayerUtils.getInput().hasHorizontalInput();
                        if (n != 0) break block4;
                        if (!bl) break block5;
                    }
                    d = 1.0;
                }
                return (boolean)d;
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive object) {
        block14: {
            Object object2;
            block15: {
                int n;
                Object object4;
                block12: {
                    int n2;
                    block13: {
                        block8: {
                            block9: {
                                block11: {
                                    Object object3;
                                    block10: {
                                        long l = longValue ^ 0x49DC4447FB7FL;
                                        n2 = AutoEat.getInt_74();
                                        MathUtilsUtil2 mathUtilsUtil2 = object4;
                                        object4 = object;
                                        object = mathUtilsUtil2;
                                        n = ((EventPacket)object4).getPacket() instanceof ClientboundPlayerPositionPacket;
                                        if (n2 == 0) break block8;
                                        if (n == 0) break block9;
                                        object3 = object;
                                        ((MathUtilsUtil2)object).intValue = 5 >> 3;
                                        if (n2 == 0) break block10;
                                        if (!((Boolean)((MathUtilsUtil2)object3).booleanSetting_1.getValue()).booleanValue()) break block11;
                                        object3 = object;
                                    }
                                    ((ToggleableModule)object3).toggle();
                                }
                                return;
                            }
                            n = ((Boolean)((MathUtilsUtil2)object).booleanSetting.getValue()).booleanValue();
                        }
                        if (n2 != 0) {
                            if (n == 0) {
                                return;
                            }
                            n = super.isEnabled_2000();
                        }
                        if (n2 == 0) break block12;
                        if (n == 0) break block13;
                        n = ((MathUtilsUtil2)object).intValue;
                        if (n2 == 0) break block12;
                        if (n <= 0) break block14;
                    }
                    object2 = object4;
                    if (n2 == 0) break block15;
                    n = ((EventPacket)object2).getPacket() instanceof ClientboundPingPacket;
                }
                if (n == 0) break block14;
                object2 = object4;
            }
            ((EventCancellable)object2).setCancelled(5 >> 2);
        }
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send object) {
        block6: {
            Object object2;
            block7: {
                boolean bl;
                block5: {
                    long l = longValue ^ 0x5687C463FFB9L;
                    int n = AutoEat.getInt_73();
                    MathUtilsUtil2 mathUtilsUtil2 = object3;
                    Object object3 = object;
                    object = mathUtilsUtil2;
                    bl = (Boolean)((MathUtilsUtil2)object).booleanSetting.getValue();
                    if (n == 0) {
                        if (bl) {
                            return;
                        }
                        bl = super.isEnabled_2000();
                    }
                    if (n != 0) break block5;
                    if (bl) break block6;
                    object2 = object3;
                    if (n != 0) break block7;
                    bl = ((EventPacket)object2).getPacket() instanceof ServerboundMovePlayerPacket;
                }
                if (!bl) break block6;
                object2 = object3;
            }
            ((EventCancellable)object2).setCancelled((4 ^ 5) != 0);
        }
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x36499EE1B0ADL;
        MathUtilsUtil2 mathUtilsUtil2 = this;
        mathUtilsUtil2.intValue = 5 >> 3;
        mathUtilsUtil2.floatValue = 1.0f;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        MathUtilsUtil2.longValue = VectorUtil.calcUtil3_2(-2133243862067604627L, -407869085220115035L, MethodHandles.lookup().lookupClass()).calcLong_10(104490617173047L);
                        MathUtilsUtil2.listOfObject = new Object[75];
                        MathUtilsUtil2.listOfString_2 = new String[75];
                        MathUtilsUtil2.doVoid_958();
                        MathUtilsUtil2.map = new HashMap<K, V>(13);
                        var11 = MathUtilsUtil2.longValue ^ 99016379695779L;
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
                        var17_5 = "\u00d2.\u00f7\u008ap\u008a\u00f4^\u00d1[\u0018\u00ec]\u0007\u00bff\u00bd\t\u0013\u00e5\u0085\u00a6DS\u00108\u0015T6\u009e&\n9\u00a5\u00c4\u00cas\b\u00b9jd\u0010\u00ef\u008a\u00e8\u00ef\u0014\u000f\u00e9\u00cc\u00b4\u008d\u00a8)\u001f1KR\u0010\u00e9\u00e8\u00ebp\u00c6\u00b7O\u00e92g\u00d5\u00e7Lq\u00ceJ";
                        var19_6 = "\u00d2.\u00f7\u008ap\u008a\u00f4^\u00d1[\u0018\u00ec]\u0007\u00bff\u00bd\t\u0013\u00e5\u0085\u00a6DS\u00108\u0015T6\u009e&\n9\u00a5\u00c4\u00cas\b\u00b9jd\u0010\u00ef\u008a\u00e8\u00ef\u0014\u000f\u00e9\u00cc\u00b4\u008d\u00a8)\u001f1KR\u0010\u00e9\u00e8\u00ebp\u00c6\u00b7O\u00e92g\u00d5\u00e7Lq\u00ceJ".length();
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
                            var20_3[var18_4++] = MathUtilsUtil2.calcString_964(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00dc\u00ed\u001a\u00d6\u00ee[\u00f9a\u00cf\u00ddj)\u00fb!\u00d7\u0016\u00e5\u0090DT\u009c\u00f4\u00ab|\u00d8\u0014\u008d\u00fb \u008d\u00feE\u00ff#'<\u00d3\u00ed0\u00d6\u00bfRe\u0085,\u00d9\u0011%\u000f\u0097_\u00c1Ew\u001b\u00d0\u0091\u00c4j\u0090\u008f\u00ab\u00fd\u001c \u009e2Q\u00c0\u00df]\u00d6u\u00a8\u00f2L\u00e7\u00afL\u001f\\\u001f7(\u00b3\u0088\u001a\u00a0\u00b3\u00d5.\u00d1,\u009c\u00b7\u001a6";
                            var19_6 = "\u00dc\u00ed\u001a\u00d6\u00ee[\u00f9a\u00cf\u00ddj)\u00fb!\u00d7\u0016\u00e5\u0090DT\u009c\u00f4\u00ab|\u00d8\u0014\u008d\u00fb \u008d\u00feE\u00ff#'<\u00d3\u00ed0\u00d6\u00bfRe\u0085,\u00d9\u0011%\u000f\u0097_\u00c1Ew\u001b\u00d0\u0091\u00c4j\u0090\u008f\u00ab\u00fd\u001c \u009e2Q\u00c0\u00df]\u00d6u\u00a8\u00f2L\u00e7\u00afL\u001f\\\u001f7(\u00b3\u0088\u001a\u00a0\u00b3\u00d5.\u00d1,\u009c\u00b7\u001a6".length();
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
                            var20_3[var18_4++] = MathUtilsUtil2.calcString_964(var21_9).intern();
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
                MathUtilsUtil2.listOfString = var20_3;
                MathUtilsUtil2.listOfString_1 = new String[6];
                MathUtilsUtil2.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u0082\u00f3\u00efeV\u0013vdE\u0097|\u00f8N\u00a00\u00fb";
                var5_15 = "\u0082\u00f3\u00efeV\u0013vdE\u0097|\u00f8N\u00a00\u00fb".length();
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
        MathUtilsUtil2.listOfLong = var6_12;
        MathUtilsUtil2.listOfInteger = new Integer[2];
        MathUtilsUtil2.listOfString[1] = "V\u00c6X\u00cb`\u008ajW";
        MathUtilsUtil2.listOfString[2] = "\u00d3\u00ed\u009d\u0083\u00c6\u00b5\u00ef0";
        MathUtilsUtil2.listOfString_2[2] = "java/lang/Double";
        MathUtilsUtil2.listOfString_2[6] = "java/lang/Integer";
        MathUtilsUtil2.listOfString_2[12] = "java/lang/Boolean";
        MathUtilsUtil2.listOfString_2[16] = "java/lang/Float";
        MathUtilsUtil2.listOfString_2[23] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_455(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_964(byte[] byArray) {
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

    private static String calcString_965(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x55A7;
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
            MathUtilsUtil2.listOfString_1[n2] = MathUtilsUtil2.calcString_964(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1196(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = MathUtilsUtil2.calcString_965(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1362(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1186(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1EB2;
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
            MathUtilsUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1187(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = MathUtilsUtil2.calcInt_1186(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1363(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1188(long l, long l2) {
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
            case 0 -> 26;
            case 1 -> 32;
            case 2 -> 12;
            case 3 -> 60;
            case 4 -> 2;
            case 5 -> 41;
            case 6 -> 22;
            case 7 -> 58;
            case 8 -> 53;
            case 9 -> 55;
            case 10 -> 57;
            case 11 -> 24;
            case 12 -> 50;
            case 13 -> 15;
            case 14 -> 9;
            case 15 -> 33;
            case 16 -> 3;
            case 17 -> 28;
            case 18 -> 25;
            case 19 -> 29;
            case 20 -> 11;
            case 21 -> 30;
            case 22 -> 17;
            case 23 -> 39;
            case 24 -> 23;
            case 25 -> 18;
            case 26 -> 61;
            case 27 -> 42;
            case 28 -> 1;
            case 29 -> 13;
            case 30 -> 6;
            case 31 -> 44;
            case 32 -> 56;
            case 33 -> 8;
            case 34 -> 37;
            case 35 -> 54;
            case 36 -> 14;
            case 37 -> 27;
            case 38 -> 16;
            case 39 -> 10;
            case 40 -> 51;
            case 41 -> 49;
            case 42 -> 7;
            case 43 -> 40;
            case 44 -> 48;
            case 45 -> 63;
            case 46 -> 38;
            case 47 -> 19;
            case 48 -> 0;
            case 49 -> 20;
            case 50 -> 5;
            case 51 -> 47;
            case 52 -> 4;
            case 53 -> 62;
            case 54 -> 31;
            case 55 -> 21;
            case 56 -> 35;
            case 57 -> 43;
            case 58 -> 34;
            case 59 -> 59;
            case 60 -> 52;
            case 61 -> 46;
            case 62 -> 36;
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
        MathUtilsUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_958() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "A\u001a\u000f\b9;A\u001a\u0018T54[Q\u0018J5!\\ L\u0012b";
        objectArray[1] = "a\u0017>\u0006W\u001fa\u0017)Z[\u0010{\\)D[\u0005|-x\u001c\t";
        objectArray[2] = Double.TYPE;
        MathUtilsUtil2.listOfString_2[2] = "java/lang/Double";
        objectArray[3] = "\t\u0005.}|L\t\u00059!pC\u0013N9?pV\u0014?ib!";
        objectArray[4] = "\u001ciibmK\u0017fx-\u000eF\u0002`";
        objectArray[5] = "\u001f\u000e<l.]\u0003\u0014>04I\u0013\u0017u!0A\u0015\u0012/l5E\u0000\u0010u\u025a";
        objectArray[6] = Integer.TYPE;
        MathUtilsUtil2.listOfString_2[6] = "java/lang/Integer";
        objectArray[7] = "2\t1\\d\u0012.\u00133\u0000~\u0006>\u0010x\u0011z\u000e8\u0015\"\\\u007f\n-\u0017x\u04c7";
        objectArray[8] = "\u0001\u0001w\u000b\n-\u0001\u0001`W\u0006\"\u001bJ`I\u00067\u001c;2\u0010V";
        objectArray[9] = "=\br\n6X!\u0012pV,L1\u0011;G(D7\u0014a\n%];T`P-A!TEH%T7\b@P-A!";
        objectArray[10] = "\f;\u001em2_\u0010!\u001c1(K\u0000\"W ,C\u0006'\rm!Z\ng\f7)F\u0010g\u0016!*O\u0000=\nm\u0010F\u00020\u001c1\tD\u0013<\r";
        objectArray[11] = "Im\u00042c<Uw\u0006ny(EtM\u007f} Cq\u00172p9O1$p~+Gs\u0010";
        objectArray[12] = Boolean.TYPE;
        MathUtilsUtil2.listOfString_2[12] = "java/lang/Boolean";
        objectArray[13] = "\u00079n7\u0002F\f6\u007fxeD\u0019=\u007f3^";
        objectArray[14] = "J[*S{9AT;\u001c\u0017:OV9S;";
        objectArray[15] = "ii\u0012\u0006\t6us\u0010Z\u0013\"ep[K\u00141c5\u0006M\u000f7ou\u0012\u00069,iw\u0010I\u0015\u0010co\u0001A\u0015$";
        objectArray[16] = Float.TYPE;
        MathUtilsUtil2.listOfString_2[16] = "java/lang/Float";
        objectArray[17] = "d>j\u0010o\u0006x$hLu\u0012h'#]r\u0001nbxJt\u001fxb@_i\u001b^8dRn";
        objectArray[18] = ">\u0012\u0004\u001c_\\5\u001d\u0015S\"D&\u001a\u001c\u001a";
        objectArray[19] = "xb\u0011J\r dx\u0013\u0016\u00174t{X\u0007\u0010'r>\u0005\u0001\u000b!~~\u0011J:;b}%\u0001\u000b!~~\u0011";
        objectArray[20] = "E6U,+AY,Wp1UI/\u001ca6FOjAg-@C*U,\u0017AG&Wp\nQ^0[l>";
        objectArray[21] = "#\u000fTe(w?\u0015V92c/\u0016\u001d(6k)\u0013Ge;r%SU.;v9\u000fVe7m(\b_.tO#\u0019F'?";
        objectArray[22] = "SU9i \u0017zl%s\"K`x5piZgk354\\|m?u \u0017[|\"o.Wo\"";
        objectArray[23] = Void.TYPE;
        MathUtilsUtil2.listOfString_2[23] = "java/lang/Void";
        objectArray[24] = "\u0015k\u00061\u0013L\tq\u0004m\tX\u0019rO|\rP\u001fw\u00151\bT\nuO\u00c3";
        objectArray[25] = "3F\u001b;\u000fV/\\\u0019g\u0015B?_Rv\u0011J9Z\b;\u03b9";
        objectArray[26] = "}I)\u000ek}aS+RqiqP`CuawU:\u000exx{\u0015(Ex|gI+\u000etgvN\"E7E}_;L|KsO+Gvzk";
        objectArray[27] = "\\Q(B+j@K*\u001e1~PHa\u000f6mV\r<\t-kZM(B\nzGW&\u0002>";
        objectArray[28] = "\u0011\u001cVmh\u000f\u001a\u0013G\"\t\u0001\u0011\u0018Cx";
        objectArray[29] = "\u0019e\u0001 WT\u0005\u007f\u0003|M@\u0015|HmIH\u0013y\u0012 DQ\u001f9\u0000kDU\u0003e\u0003 HN\u0012b\nk\u000bu\u0019p\u0001b@@\u0014{\u0003CJE\u0003{\u0003";
        objectArray[30] = "\u0015\u0019\u001c\r_U\t\u0003\u001eQEA\u0019\u0000U@AI\u001f\u0005\u000f\rLP\u0013E\u001eUHN\u000e\u0018UMHT\r\u0004\tH\u0003e\f\u000e\u0015W}A\u0019\u0000\u001eW";
        objectArray[31] = "JmfqsNJmq-\u007fAP&q3\u007fTWW j'\u0011";
        objectArray[32] = "==G\u0003`\u001c!'E_z\b1$\u000eN}\u001b7aE[w\u0007&aTTb\f|\nVH|\u001d\u0011.NNw\u0005>.BAw";
        objectArray[33] = " )r7uX<3pkoL,0;zkD*5a7f]&upobC;(;zkD*5a7B[*5aMn@*)FibH+";
        objectArray[34] = "gn.|\u0002\u001frjv\u001a\u0005\u0010ugqv7D98'*`D7|x\"\u0011Fb;y\u001a";
        objectArray[35] = "mkZY\u000f\u001e;5\u0014^m\u001d50U\u000e*\r\\hH\u0003\u0000\r$lVZ\ncmkZY\u000f\u001e;5\u0014^m";
        objectArray[36] = "3A;Llfe\bf\u000bS 1\\z]\u00140X\u0004gP>0 \u0000y\t4^3A;Llfe\bf\u000bS";
        objectArray[37] = "( r\u0006P\u0005o*y\u0015)\u000fs#'\b~X-t\u007fdG\b*(!\u0006R\fr";
        objectArray[38] = "GXGxy.\u0006\u001aLu\u0017)\u0017Q6pm-@OXxx'L*\u000f3z}\u0018D\u0007&pq}";
        objectArray[39] = "\u0011r\u000e$\u0000n\t%\u001cxfl\u001eg (\u0002~\u001e\u001b\u001c;\u0006nOu\u0012|\u001dds";
        objectArray[40] = "\u0015\r<V\u007f3O\b:SF\u04b6(\b?I(;F\u000e:[x";
        objectArray[41] = "lmo]\u001fc6hiX&\u0478Qkg\\B6kll^\u001b";
        objectArray[42] = "Q\u0018kDy'\u000b\u001dmA@\u0265l\u001dh[./\u0002\u001bmI~";
        objectArray[43] = "5|D$c83mDy\u001c%<nbvw)<n:z&+,x\u0005\u007fz:h\u0012";
        objectArray[44] = "a\u0005\u0013V+x*\u001d\u0011\u000eK\u0150ZF\r\u000e&z\"B\u0013W,\u0014";
        objectArray[45] = "\u001aC@n\u0002wL\u001d\u000ei`kM\u0000l=\u0004wF|\u000e4\u0000gE\u0004\n*Ym+";
        objectArray[46] = "}qlsd@nu3)]Is*8z4EJ$8j0#$,'g;Br\",q]";
        objectArray[47] = "#'\rb>\n6|W?A\u0010 v\n#=\u00077B\u0006$=\u000b+v\u0010X/\u0007r'\u0013=\"\u0007r{k7(P-cQ1<U&\u0019";
        objectArray[48] = "(\bI\\!hr\rOY\u0018\u0184\u0015XHCubm\\V\u001a\u007f";
        objectArray[49] = "h\u0010\bbz)jEOcB60C\u0017`\u0015aj\u0013J\f{\"<\u0013\u0016bs76\u001f";
        objectArray[50] = "${rbBB7k,9z~\fP\b\u001a>8${rbBB7k,9";
        objectArray[51] = "\u000f\u001bh\u0000\u0000\fRH$\u0003>\f\u0007V\u001e\nX\u001c\u0007N1\u000eRwZK.\u0013X\u0016\fE%\u0005>\u0018\u0003\u00105\u0019\u0004\u001e\u0017\u0015>c";
        objectArray[52] = "K^~.p\fI\u000b9/H\u0013\u0013\ra,\u001fDI]=@q\u0007\u001f]`.y\u0012\u0015Q";
        objectArray[53] = "t\u0012$o&w5P/bH|/\u0006Ub(y#\u000e-f6 )`i>(t \u0018m q~N\\5>%w6X+g/\u0019";
        objectArray[54] = "\bLBz\u001cOCT@\"|\u03e93\u000f\\\"\u0011MK\u000bB{\u001b#";
        objectArray[55] = "x=\u001e9\u0002*$}DdaC]Jt\u0017;\u001bx=\u001e9\u0002*$}Dd";
        objectArray[56] = "^2VY-\\M\"\b\u0002\u0015zp\u0006$2\u0015I@|XPoZP\"\u0003";
        objectArray[57] = "\u0011\u0011O\u000em[\b\u001bUZ\u0012Y\u001a\u0001r\u001f\u007fX\r\u001cY\fNC\u0012\u0010Oa\"C\f\rS\u0000tM\u0007\u001b5\u000e{\u0018\u0017\u0007\u000f\bo\u001d\u001c}";
        objectArray[58] = "3\u0017\u001c\u0002xz1B[\u0003@ekD\u0003\u0000\u001721\u0014]lyqg\u0014\u0002\u0002qdm\u0018";
        objectArray[59] = "Xy\u0005\u0014\u001c\u0003K}ZN%\u001eX!H\u001db\u000e1uT\u000bU\u0006P#Z\u0000C`Xy\u0005\u0014\u001c\u0003K}ZN%";
        objectArray[60] = "\u001b\u0019\n\u0000*\u0011\u000e\u001dRf-\u001e\t\u0010U\n\u001fNJO\tf'\u001aO\u0010H\\!\u000eJ\u001b2";
        objectArray[61] = "CpD{\u0013\u001eHx\u00161lI)k\u0002=\u0010Z\u0011=K`WeByG}S]\u00140\u001a:l";
        objectArray[62] = "XzwPE\u001c\u0002\u007fqU|\u04c2e&wT\f\u001e\u0004py_\u001a";
        objectArray[63] = "\u0019\u0006Rp\u0004wC\u0003Tu=z$WN~EwV\u0000U2D\u0013\u0019\u0017BwYaN\f\u000ev=";
        objectArray[64] = "H \u001a\u001e[nQ*\u0000J$lC0;\tIzBL\n\u0018Zs\u001fv\r\u0013X*.#\tKDm\u0014%\u001dNO\u0017";
        objectArray[65] = "c?\u0010;2\u00069:\u0016>\u000b\u04fe^?\n$4\u0013>\"\u0003\"g";
        objectArray[66] = "3skO|-ivmJE\u0192\u000e\"fQ:pjxcW?";
        objectArray[67] = "x!\u001bS|A\"$\u001dVE\u03f7E E\u0014&\u00158-\b\u0017$";
        objectArray[68] = "O\u001c$F\u0010\u001bG\u001cy\u001cr\nKNvI\u001fvCH#M\bLE\\&Fr";
        objectArray[69] = "]T$`!#\u0012I-m\u00102\u000eJ\\vh \u001f6\"y.'\u0006[pa)%c";
        objectArray[70] = ")1\u0015\n\u000fMs4\u0013\u000f6\u0551\u0014m\u0015\u000eFOu;\u001b\u0005P)";
        objectArray[71] = "! \u00119\u00068 ~E6b3z\u001e\u0015(S4hzR\"X'";
        objectArray[72] = "\u0007w\u0018P\u0003E\f}K\u0014b\u02d5gy\u0003\u0016\u001e\u0006_/JKY9\fkFV]\u0001Z\"\u001b\u0011b";
        objectArray[73] = "T}}URv\u0006ezW7{\u0002o\u0003HMz\u0019s%S^\u007f*r;RK\u001b[u8_Qz\r{3I7";
        Object[] objectArray2 = objectArray;
        objectArray[74] = "\u000b.C\fH\u0001\u0018>\u001dWp\u001c\u001e3\u001d[\u0019\u001fdc\u001c]\u001d\u0015\u001cg\u0002\u0004\u0017{";
    }

    private static Class calcClass_858(long l, long l2) {
        Class<?> clazz = null;
        int n = MathUtilsUtil2.calcInt_1188(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MathUtilsUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2574(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2575(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2576(long l, long l2) {
        int n = MathUtilsUtil2.calcInt_1188(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = MathUtilsUtil2.calcClass_858(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MathUtilsUtil2.calcClass_858(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MathUtilsUtil2.calcField_2574(clazz3, string2, clazz2)) != null) {
                    MathUtilsUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MathUtilsUtil2.calcField_2575(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MathUtilsUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MathUtilsUtil2.calcClass_858(2007172077616536L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2574(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2575(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2576(long l, long l2) {
        int n = MathUtilsUtil2.calcInt_1188(l, l2);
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
                clazz3 = MathUtilsUtil2.calcClass_858(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MathUtilsUtil2.calcClass_858(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MathUtilsUtil2.calcMethod_2574(clazz, string, clazz2, n2, classArray2)) != null) {
                        MathUtilsUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MathUtilsUtil2.calcClass_858(2007172077616536L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MathUtilsUtil2.calcMethod_2575(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MathUtilsUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MathUtilsUtil2.calcClass_858(2007172077616536L, 0L);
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

    private static MethodHandle calcMethodHandle_858(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c0' || c == 'r' || c == '\u00cb' || c == '\u00d6') {
                field = MathUtilsUtil2.calcField_2576(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MathUtilsUtil2.calcMethod_2576(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1197(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MathUtilsUtil2.calcMethodHandle_858(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1364(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MathUtilsUtil2.class, "calcObject_1196", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MathUtilsUtil2.class, "calcInt_1187", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(MathUtilsUtil2.class, "calcObject_1197", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

