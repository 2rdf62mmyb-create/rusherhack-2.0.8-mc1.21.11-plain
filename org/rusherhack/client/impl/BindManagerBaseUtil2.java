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
import net.minecraft.world.level.CollisionGetter;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.Vec3Util3;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventKeyMapping;
import org.rusherhack.client.impl.events.game.VoidUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BindManagerBaseUtil2
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    public static BindManagerBaseUtil2 bindManagerBaseUtil2;
    public boolean boolValue;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    public boolean boolValue_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe(priority=-69)
    private void setEventMoveMount(EventMove$Mount object) {
        block3: {
            Object object2;
            Object object3;
            block2: {
                long l = longValue ^ 0x6DFFFAA67E2BL;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                BindManagerBaseUtil2 bindManagerBaseUtil2 = object3;
                object3 = object;
                object2 = object = bindManagerBaseUtil2;
                if (settingArray == null) break block2;
                if (!((Boolean)((BindManagerBaseUtil2)object2).booleanSetting_1.getValue()).booleanValue()) break block3;
                object2 = object;
            }
            Object object4 = object3;
            boolean bl = 3 >> 2;
            Object object5 = object3;
            Entity class_12972 = ((EventMove$Mount)object4).getEntity();
            Object object6 = object2;
            ((BindManagerBaseUtil2)object6).doclass_1297(class_12972, (EventMove)object5, bl);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean isEnabled_658() {
        long l = longValue ^ 0xF98FD127810L;
        Setting[] settingArray = ElytraFly.getSettingArray_18();
        boolean bl = BindManagerBaseUtil2.bindManagerBaseUtil2.boolValue;
        if (settingArray == null) return bl;
        if (!bl) return false;
        bl = BindManagerBaseUtil2.bindManagerBaseUtil2.boolValue_1;
        if (settingArray == null) return bl;
        if (!bl) return false;
        return (3 & 5) != 0;
    }

    public boolean calcBool_26(Entity object, double d, double d2, double d3) {
        long l = longValue ^ 0x170F3541682BL;
        BindManagerBaseUtil2 bindManagerBaseUtil2 = bindManagerBaseUtil22;
        BindManagerBaseUtil2 bindManagerBaseUtil22 = object;
        object = bindManagerBaseUtil2;
        Minecraft class_3102 = Globals.Minecraft;
        BindManagerBaseUtil2 bindManagerBaseUtil23 = bindManagerBaseUtil22;
        AABB HorizontalDirectionalBlock = ((Entity)bindManagerBaseUtil23).method_5829().method_989(d, d2, d3);
        BindManagerBaseUtil2 bindManagerBaseUtil24 = bindManagerBaseUtil23;
        ClientLevel NarrationElementOutput = class_3102.level;
        return ((CollisionGetter)NarrationElementOutput).method_8587((Entity)bindManagerBaseUtil24, HorizontalDirectionalBlock);
    }

    public BindManagerBaseUtil2() {
        long l = longValue ^ 0x64260FBC6734L;
        BindManagerBaseUtil2 bindManagerBaseUtil2 = this;
        long cfr_ignored_0 = 0x551598F0E5B751C0L ^ l;
        long cfr_ignored_1 = 0x66B65A08C9B394D1L ^ l;
        super("Safewalk", "Prevents you from walking off the edge of blocks", ModuleCategory.MOVEMENT);
        BindManagerBaseUtil2 bindManagerBaseUtil22 = this;
        long cfr_ignored_2 = 0x5252F168DF42C23BL ^ l;
        bindManagerBaseUtil2.booleanSetting_2 = new BooleanSetting("Slabs", (2 ^ 3) != 0);
        BindManagerBaseUtil2 bindManagerBaseUtil23 = this;
        long cfr_ignored_3 = 0x1F9E6BBBC5F9D052L ^ l;
        long cfr_ignored_4 = 0x2C292A5A0CEA1565L ^ l;
        bindManagerBaseUtil22.booleanSetting_1 = new BooleanSetting("Riding", "Prevents the entity you are riding from walking off blocks", (3 & 5) != 0);
        BindManagerBaseUtil2 bindManagerBaseUtil24 = this;
        long cfr_ignored_5 = 0x25BA1014785EC27L ^ l;
        bindManagerBaseUtil2.booleanSetting = new BooleanSetting("Sneak", (4 ^ 5) != 0);
        BindManagerBaseUtil2 bindManagerBaseUtil25 = this;
        long cfr_ignored_6 = 0x2516475476F65481L ^ l;
        bindManagerBaseUtil2.booleanSetting_3 = new BooleanSetting("Strict", 3 >> 1);
        BindManagerBaseUtil2.bindManagerBaseUtil2 = bindManagerBaseUtil2;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[2 & 5] = this.booleanSetting_3;
        bindManagerBaseUtil2.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 ^ 3] = this.booleanSetting_2;
        settingArray2[3 >> 1] = this.booleanSetting_1;
        settingArray2[2] = this.booleanSetting;
        this.registerSettings(settingArray2);
    }

    /*
     * Unable to fully structure code
     */
    public void doclass_1297(Entity var1_3, EventMove var2_4, boolean var3_5) {
        block46: {
            block47: {
                block45: {
                    block43: {
                        block44: {
                            block42: {
                                block41: {
                                    var4_7 = BindManagerBaseUtil2.longValue ^ 137677795146146L;
                                    var6_8 = ElytraFly.getSettingArray_18();
                                    var15_9 = this;
                                    var16_10 = var1_3;
                                    v0 = var16_10.method_24828();
                                    if (var6_8 == null) break block41;
                                    if (v0 == 0) break block42;
                                    cfr_temp_0 = var2_4.getY() - 0.0;
                                    v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                }
                                if (var6_8 == null) break block43;
                                if (v0 <= 0) break block44;
                            }
                            return;
                        }
                        v0 = (int)((Boolean)var15_9.booleanSetting_2.getValue()).booleanValue();
                    }
                    var7_11 = v0 != 0 ? -0.5 : -1.0;
                    v1 = var2_4;
                    var9_12 = v1.getX();
                    var11_13 = v1.getZ();
                    var13_14 = 0.05;
                    var19_15 = Globals.Minecraft;
                    var23_16 = var19_15.player;
                    var22_17 = var1_3;
                    v2 = var22_17.equals((Object)var23_16);
                    if (var6_8 == null) break block45;
                    if (!v2) break block46;
                    var26_18 = Globals.Minecraft;
                    var35_19 = var11_13;
                    var33_20 = var7_11;
                    var31_21 = var9_12;
                    var30_22 = var26_18.player;
                    var29_23 = var15_9;
                    var15_9.boolValue_1 = var29_23.calcBool_26((Entity)var30_22, var31_21, var33_20, var35_19);
                    var15_9.boolValue = var3_5;
                    v2 = var15_9.boolValue_1;
                }
                if (var6_8 == null) break block47;
                if (v2) break block46;
                v2 = var3_5;
            }
            if (v2) {
                var39_24 = Globals.Minecraft;
                var42_25 = var39_24.player;
                var45_26 = Globals.Minecraft;
                var51_27 = 4 ^ 5;
                var50_28 = var45_26.player;
                var49_29 = new Vec3(var9_12, 0.0, var11_13);
                var48_30 = ((Entity)var42_25).method_73189();
                var3_6 = Vec3Util3.calcclass_243_1(var48_30, var49_29, (LivingEntity)var50_28, var51_27);
                var54_31 = Globals.Minecraft;
                var57_32 = var54_31.player;
                var0_1 = ((Entity)var57_32).method_17681();
                v3 = var9_12;
                if (var6_8 != null) {
                    v4 = var0_1;
                    v3 = v3 > 0.0 ? (double)v4 : (double)(-v4);
                }
                var60_33 = Globals.Minecraft;
                var63_34 = var60_33.player;
                v5 = ((Entity)var63_34).method_17682();
                v6 = var11_13;
                if (var6_8 != null) {
                    v7 = var0_1;
                    v6 = v6 > 0.0 ? (double)v7 : (double)(-v7);
                }
                var0_2 = var3_6.method_1031(v3, v5, v6);
                var97_35 = Globals.Minecraft;
                var66_36 = Globals.Minecraft;
                var102_37 = new AABB(var3_6, var0_2).method_989(0.0, var7_11, 0.0);
                var101_38 = var66_36.player;
                var100_39 = var97_35.level;
                var15_9.boolValue_1 = ((CollisionGetter)var100_39).method_8587((Entity)var101_38, var102_37);
                return;
            }
        }
        v8 = var9_12;
        while (v8 != 0.0) {
            block50: {
                block48: {
                    block49: {
                        var75_44 = 0.0;
                        var73_43 = var7_11;
                        var71_42 = var9_12;
                        var70_41 = var1_3;
                        var69_40 = var15_9;
                        v9 = (double)var69_40.calcBool_26(var70_41, var71_42, var73_43, var75_44);
                        if (var6_8 == null) ** GOTO lbl117
                        if (var6_8 != null) {
                            if (v9 == false) break;
                            v10 = var9_12 == var13_14 ? 0 : (var9_12 < var13_14 ? -1 : 1);
                        }
                        if (var6_8 == null) break block48;
                        if (v10 >= 0) break block49;
                        cfr_temp_1 = var9_12 - -var13_14;
                        v10 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                        if (var6_8 != null) {
                            if (v10 >= 0) {
                                v8 = var9_12 = 0.0;
                                continue;
                            } else {
                                ** GOTO lbl98
                            }
                        }
                        break block48;
                    }
                    v8 = var9_12;
                    v11 = 0.0;
                    if (var6_8 == null) break block50;
                    cfr_temp_2 = v8 - v11;
                    v10 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                }
                if (v10 > 0) {
                    v8 = var9_12 - var13_14;
                    continue;
                }
                v12 = var9_12 + var13_14;
                v11 = v12;
                v8 = v12;
            }
            var9_12 = v11;
        }
        v13 = var11_13;
        while (true) {
            block53: {
                block51: {
                    block52: {
                        v9 = (cfr_temp_3 = v13 - 0.0) == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
lbl117:
                        // 2 sources

                        if (v9 == false) break;
                        var85_49 = var11_13;
                        var83_48 = var7_11;
                        var81_47 = 0.0;
                        var80_46 = var1_3;
                        var79_45 = var15_9;
                        v14 = (double)var79_45.calcBool_26(var80_46, var81_47, var83_48, var85_49);
                        if (var6_8 == null) ** GOTO lbl156
                        if (var6_8 != null) {
                            if (v14 == false) break;
                            v15 = var11_13 == var13_14 ? 0 : (var11_13 < var13_14 ? -1 : 1);
                        }
                        if (var6_8 == null) break block51;
                        if (v15 >= 0) break block52;
                        cfr_temp_4 = var11_13 - -var13_14;
                        v15 = cfr_temp_4 == 0.0 ? 0 : (cfr_temp_4 > 0.0 ? 1 : -1);
                        if (var6_8 != null) {
                            if (v15 >= 0) {
                                v13 = var11_13 = 0.0;
                                continue;
                            } else {
                                ** GOTO lbl137
                            }
                        }
                        break block51;
                    }
                    v13 = var11_13;
                    v16 = 0.0;
                    if (var6_8 == null) break block53;
                    cfr_temp_5 = v13 - v16;
                    v15 = cfr_temp_5 == 0.0 ? 0 : (cfr_temp_5 > 0.0 ? 1 : -1);
                }
                if (v15 > 0) {
                    v13 = var11_13 - var13_14;
                    continue;
                }
                v17 = var11_13 + var13_14;
                v16 = v17;
                v13 = v17;
            }
            var11_13 = v16;
        }
        v18 = var9_12;
        while (true) {
            block59: {
                block57: {
                    block58: {
                        block56: {
                            block54: {
                                block55: {
                                    v14 = (cfr_temp_6 = v18 - 0.0) == 0.0 ? 0 : (cfr_temp_6 > 0.0 ? 1 : -1);
lbl156:
                                    // 2 sources

                                    if (v14 == false) break;
                                    cfr_temp_7 = var11_13 - 0.0;
                                    v19 = cfr_temp_7 == 0.0 ? 0 : (cfr_temp_7 > 0.0 ? 1 : -1);
                                    if (var6_8 != null) {
                                        if (v19 == false) break;
                                        var95_54 = var11_13;
                                        var93_53 = var7_11;
                                        var91_52 = var9_12;
                                        var90_51 = var1_3;
                                        var89_50 = var15_9;
                                        v19 = (double)var89_50.calcBool_26(var90_51, var91_52, var93_53, var95_54);
                                    }
                                    if (var6_8 != null) {
                                        if (v19 == false) break;
                                        v19 = var9_12 == var13_14 ? 0 : (var9_12 < var13_14 ? -1 : 1);
                                    }
                                    if (var6_8 == null) break block54;
                                    if (v19 >= 0) break block55;
                                    cfr_temp_8 = var9_12 - -var13_14;
                                    v19 = cfr_temp_8 == 0.0 ? 0 : (cfr_temp_8 > 0.0 ? 1 : -1);
                                    if (var6_8 == null) break block54;
                                    if (v19 < 0) break block55;
                                    var9_12 = 0.0;
                                    v20 = var11_13;
                                    break block56;
                                }
                                v21 = var9_12;
                                v22 = 0.0;
                                if (var6_8 == null) ** GOTO lbl192
                                cfr_temp_9 = v21 - v22;
                                v19 = cfr_temp_9 == 0.0 ? 0 : (cfr_temp_9 > 0.0 ? 1 : -1);
                            }
                            if (v19 > 0) {
                                var9_12 -= var13_14;
                                v20 = var11_13;
                            } else {
                                v21 = var9_12;
                                v22 = var13_14;
lbl192:
                                // 2 sources

                                var9_12 = v21 + v22;
                                v20 = var11_13;
                            }
                        }
                        v23 = (cfr_temp_10 = v20 - var13_14) == 0.0 ? 0 : (cfr_temp_10 < 0.0 ? -1 : 1);
                        if (var6_8 == null) break block57;
                        if (v23 >= 0) break block58;
                        cfr_temp_11 = var11_13 - -var13_14;
                        v23 = cfr_temp_11 == 0.0 ? 0 : (cfr_temp_11 > 0.0 ? 1 : -1);
                        if (var6_8 != null) {
                            if (v23 >= 0) {
                                var11_13 = 0.0;
                                v18 = var9_12;
                                continue;
                            } else {
                                ** GOTO lbl206
                            }
                        }
                        break block57;
                    }
                    v24 = var11_13;
                    v25 = 0.0;
                    if (var6_8 == null) break block59;
                    cfr_temp_12 = v24 - v25;
                    v23 = cfr_temp_12 == 0.0 ? 0 : (cfr_temp_12 > 0.0 ? 1 : -1);
                }
                if (v23 > 0) {
                    var11_13 -= var13_14;
                    v18 = var9_12;
                    continue;
                }
                v24 = var11_13;
                v25 = var13_14;
            }
            var11_13 = v24 + v25;
            v18 = var9_12;
        }
        var2_4.setX(var9_12);
        var2_4.setZ(var11_13);
    }

    @Subscribe
    private void setEventInputTick(EventInputTick object) {
        block2: {
            boolean bl;
            block1: {
                long l = longValue ^ 0x2D4EBF3AF552L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                BindManagerBaseUtil2 bindManagerBaseUtil2 = object2;
                Object object2 = object;
                object = bindManagerBaseUtil2;
                bl = (Boolean)((BindManagerBaseUtil2)object).booleanSetting.getValue();
                if (settingArray == null) break block1;
                if (!bl) break block2;
                bl = ((BindManagerBaseUtil2)object).boolValue_1;
            }
            if (bl) {
                ((EventInputTick)object2).getInput().sneak((2 ^ 3) != 0);
            }
        }
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x4FCB8EC1A835L;
        BindManagerBaseUtil2 bindManagerBaseUtil2 = this;
        bindManagerBaseUtil2.boolValue_1 = bindManagerBaseUtil2.boolValue = 5 >> 3;
    }

    @Subscribe(priority=-69)
    public void setEventMove(EventMove object) {
        long l = longValue ^ 0x70A33B9C2B24L;
        BindManagerBaseUtil2 bindManagerBaseUtil2 = object2;
        Object object2 = object;
        object = bindManagerBaseUtil2;
        ((BindManagerBaseUtil2)object).boolValue_1 = 3 & 4;
        Minecraft class_3102 = Globals.Minecraft;
        Object object3 = object;
        boolean bl = (Boolean)((BindManagerBaseUtil2)object3).booleanSetting_3.getValue();
        Object object4 = object2;
        LocalPlayer class_7462 = class_3102.player;
        Object object5 = object3;
        ((BindManagerBaseUtil2)object5).doclass_1297((Entity)class_7462, (EventMove)object4, bl);
    }

    @Subscribe
    private void setVoidUtil(VoidUtil object) {
        block10: {
            Object object2;
            block12: {
                boolean bl;
                block11: {
                    Setting[] settingArray;
                    block9: {
                        block7: {
                            block8: {
                                long l = longValue ^ 0x5840D6EB7718L;
                                settingArray = ElytraFly.getSettingArray_18();
                                BindManagerBaseUtil2 bindManagerBaseUtil2 = object3;
                                Object object3 = object;
                                object = bindManagerBaseUtil2;
                                bl = ((BindManagerBaseUtil2)object).boolValue;
                                if (settingArray == null) break block7;
                                if (!bl) break block8;
                                bl = ((BindManagerBaseUtil2)object).boolValue_1;
                                if (settingArray == null) break block7;
                                if (!bl) break block8;
                                bl = ((EventKeyMapping)object3).getclass_304().equals(Globals.Minecraft.options.keySprint);
                                if (settingArray == null) break block7;
                                if (bl) {
                                    ((VoidUtil)object3).setBool_11(3 >> 2);
                                }
                            }
                            bl = (Boolean)((BindManagerBaseUtil2)object).booleanSetting.getValue();
                        }
                        if (settingArray == null) break block9;
                        if (!bl) break block10;
                        bl = ((BindManagerBaseUtil2)object).boolValue_1;
                    }
                    if (settingArray == null) break block11;
                    if (!bl) break block10;
                    object2 = object3;
                    if (settingArray == null) break block12;
                    bl = ((EventKeyMapping)object2).getclass_304().equals(Globals.Minecraft.options.keyShift);
                }
                if (!bl) break block10;
                object2 = object3;
            }
            ((VoidUtil)object2).setBool_11(3 >> 1);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                BindManagerBaseUtil2.longValue = VectorUtil.calcUtil3_2(3865665440829547531L, 6198952947378076977L, MethodHandles.lookup().lookupClass()).calcLong_10(51626008609619L);
                BindManagerBaseUtil2.listOfObject = new Object[82];
                BindManagerBaseUtil2.listOfString_2 = new String[82];
                BindManagerBaseUtil2.doVoid_364();
                BindManagerBaseUtil2.map = new HashMap<K, V>(13);
                var0 = BindManagerBaseUtil2.longValue ^ 33339794958707L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[7];
                var7_4 = 0;
                var6_5 = "J\u00e3c \u00b2\u00c5sV\u00ff\u001aP{\u00dcc7ZhG\u00a4\u00d4\u00b1N\u00dd\u000f$`\u00dc&U\u00b6r\u00f6\u00a2\u00ebs\u00f4fP\u00f8\u00d9))\u00a2\u00a9\u00a7\u0087\u0093\u00fc>8\u0090\u00b3\u0094\u00b7rNb$\u00ech\u00ce\u009c\u00de\u00d48\u0086\u001d\u0007\u00ea\u0098\u001fVnp\u008dZ\u00d9\u00d5\u0011E\u00a8\u00ad'\u00da\u00f7l\u009d\u0003\u00bd\u0082\u00f9^\u00cf\u00d7[\u00bbK\u00b9?\u0090\u00d6\u009a\u00f7\u00cd\u00d8aR\u00f0\u00f2\u00fd&$\u00d8$\u009d\u0094+l\u00c6\u0089\n`zn\u00bd>g\u0098m*O\u0096\r5\u0082AE\u009d\u00ce\u0003w\u00f6M:\u0083G\u0002i\u00c8\u0005\u00a7\u00a5\u00aa\u00f4|ZI\u00d2\u00a4\u00f2n\u00c1\u008e\u00c7\u0099\\\u008d\u00f2 \u00db\u009d\u0006S\u00a74D\u0010t\u00ea\u00bem-W\f\u00de\u008cD\u00da\u009d\u00fd\u0002\u0099\u008fp\u0084\u00fb\u00ee\u00f7\u00be\u0010\u00ac\u00e1\u001c\u00bb*\u001cW\u00ec\u007fp8\u00d0\"\u00c8\u0089\u0006\u00c6\u00a7\u00107\u0094\u00b74\u00a8g\u00e5I\u00e9x(\u00f8\u0097\u00a3\u0019\u0084 \u00b2R\u00d2,\u0018c\u00b2\u00ba$\u0088\u00b8hta;\u008e\u00cfxl\u00f6\u00ca\u008b,\u001dq{i\u00cf\u001cs\u00b9;";
                var8_6 = "J\u00e3c \u00b2\u00c5sV\u00ff\u001aP{\u00dcc7ZhG\u00a4\u00d4\u00b1N\u00dd\u000f$`\u00dc&U\u00b6r\u00f6\u00a2\u00ebs\u00f4fP\u00f8\u00d9))\u00a2\u00a9\u00a7\u0087\u0093\u00fc>8\u0090\u00b3\u0094\u00b7rNb$\u00ech\u00ce\u009c\u00de\u00d48\u0086\u001d\u0007\u00ea\u0098\u001fVnp\u008dZ\u00d9\u00d5\u0011E\u00a8\u00ad'\u00da\u00f7l\u009d\u0003\u00bd\u0082\u00f9^\u00cf\u00d7[\u00bbK\u00b9?\u0090\u00d6\u009a\u00f7\u00cd\u00d8aR\u00f0\u00f2\u00fd&$\u00d8$\u009d\u0094+l\u00c6\u0089\n`zn\u00bd>g\u0098m*O\u0096\r5\u0082AE\u009d\u00ce\u0003w\u00f6M:\u0083G\u0002i\u00c8\u0005\u00a7\u00a5\u00aa\u00f4|ZI\u00d2\u00a4\u00f2n\u00c1\u008e\u00c7\u0099\\\u008d\u00f2 \u00db\u009d\u0006S\u00a74D\u0010t\u00ea\u00bem-W\f\u00de\u008cD\u00da\u009d\u00fd\u0002\u0099\u008fp\u0084\u00fb\u00ee\u00f7\u00be\u0010\u00ac\u00e1\u001c\u00bb*\u001cW\u00ec\u007fp8\u00d0\"\u00c8\u0089\u0006\u00c6\u00a7\u00107\u0094\u00b74\u00a8g\u00e5I\u00e9x(\u00f8\u0097\u00a3\u0019\u0084 \u00b2R\u00d2,\u0018c\u00b2\u00ba$\u0088\u00b8hta;\u008e\u00cfxl\u00f6\u00ca\u008b,\u001dq{i\u00cf\u001cs\u00b9;".length();
                var5_7 = 16;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = BindManagerBaseUtil2.calcString_229(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "/\u007f\u00d0\u0005\u00d1Z\u00c0\u008e\u0007t\u000f\u0013\u0090\u00877'\u0010\u00e9v\u00d2\u0087\u00b0\u00ce\u00a0\u00a5;\u00cb\u00cbb\u00d4\u00dd\rY";
                    var8_6 = "/\u007f\u00d0\u0005\u00d1Z\u00c0\u008e\u0007t\u000f\u0013\u0090\u00877'\u0010\u00e9v\u00d2\u0087\u00b0\u00ce\u00a0\u00a5;\u00cb\u00cbb\u00d4\u00dd\rY".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = BindManagerBaseUtil2.calcString_229(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        BindManagerBaseUtil2.listOfString = var9_3;
        BindManagerBaseUtil2.listOfString_1 = new String[7];
        BindManagerBaseUtil2.listOfString[0] = "wE;;=q-\u009d";
        BindManagerBaseUtil2.listOfString[5] = "Is\u00e5\u00cd\u009f\u00c4~i";
        BindManagerBaseUtil2.listOfString_2[1] = "java/lang/Boolean";
        BindManagerBaseUtil2.listOfString_2[3] = "java/lang/Void";
        BindManagerBaseUtil2.listOfString_2[17] = "java/lang/Double";
        BindManagerBaseUtil2.listOfString_2[31] = "java/lang/Float";
        BindManagerBaseUtil2.listOfString_2[35] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_168(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_229(byte[] byArray) {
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

    private static String calcString_230(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x384E;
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
            BindManagerBaseUtil2.listOfString_1[n2] = BindManagerBaseUtil2.calcString_229(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_401(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BindManagerBaseUtil2.calcString_230(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_427(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_377(long l, long l2) {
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
            case 1 -> 55;
            case 2 -> 28;
            case 3 -> 18;
            case 4 -> 30;
            case 5 -> 43;
            case 6 -> 36;
            case 7 -> 61;
            case 8 -> 20;
            case 9 -> 32;
            case 10 -> 10;
            case 11 -> 21;
            case 12 -> 40;
            case 13 -> 42;
            case 14 -> 50;
            case 15 -> 53;
            case 16 -> 17;
            case 17 -> 37;
            case 18 -> 27;
            case 19 -> 8;
            case 20 -> 0;
            case 21 -> 15;
            case 22 -> 51;
            case 23 -> 63;
            case 24 -> 22;
            case 25 -> 2;
            case 26 -> 11;
            case 27 -> 41;
            case 28 -> 26;
            case 29 -> 34;
            case 30 -> 24;
            case 31 -> 16;
            case 32 -> 44;
            case 33 -> 47;
            case 34 -> 25;
            case 35 -> 14;
            case 36 -> 46;
            case 37 -> 9;
            case 38 -> 7;
            case 39 -> 56;
            case 40 -> 58;
            case 41 -> 33;
            case 42 -> 6;
            case 43 -> 54;
            case 44 -> 45;
            case 45 -> 38;
            case 46 -> 57;
            case 47 -> 13;
            case 48 -> 35;
            case 49 -> 1;
            case 50 -> 62;
            case 51 -> 49;
            case 52 -> 60;
            case 53 -> 31;
            case 54 -> 29;
            case 55 -> 59;
            case 56 -> 4;
            case 57 -> 52;
            case 58 -> 3;
            case 59 -> 39;
            case 60 -> 19;
            case 61 -> 12;
            case 62 -> 5;
            default -> 23;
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
        BindManagerBaseUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_364() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "TU$?VMHO&cLYXLmrHQ^I7?MUKKm\u00d9";
        objectArray[1] = Boolean.TYPE;
        BindManagerBaseUtil2.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "X\u007f\u001e'\u0016aDe\u001c{\fuTfWj\b}Rc\r'\ryGaWl\u0012qYy\n'\u0003uZhWM";
        objectArray[3] = Void.TYPE;
        BindManagerBaseUtil2.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "kn(>'>wt*b=*gwas9\"ar;><&tpau#.jh<>2*iya\u0596";
        objectArray[5] = "\u0004\u001fFU\f1\u0004\u001fQ\t\u0000>\u001eTQ\u0017\u0000+\u0019%\u0001KU";
        objectArray[6] = "/\b^o3=3\u0012\\3))#\u0011\u0017\".:%TJ$5<)\u0014^o\u0012-4\u000eP/&";
        objectArray[7] = "x-@H[\u0001s\"Q\u0007:\u000fx)U]";
        objectArray[8] = "\bQ\u001e\u000e!\u0006\bQ\tR-\t\u0012\u001a\tL-\u001c\u0015kY\u0011|";
        objectArray[9] = "\u0005\u0001fy?\r\u0005\u0001q%3\u0002\u001fJq;3\u0017\u0018;!fg";
        objectArray[10] = "IZ[C\nWBUJ\ffTLWHCJ";
        objectArray[11] = "@_\u0017\n\r\b\\E\u0015V\u0017\u001cLF^G\u0013\u0014JC\u0004\n\u0016\u0010_A^\u0154";
        objectArray[12] = "DZL2IxmcP(K$ww@+\u00005pdFn]3kbJ.IxLsW4G8x-";
        objectArray[13] = "\u000b\u0000d;Mq\u0017\u001afgWe\u0007\u0019-vSm\u0001\u001cw;^t\r\\DyPf\u0005\u001ep";
        objectArray[14] = "\u00031[\bu&\u001f+YTo2\u000f(\u0012Eh!\tmOCs'\u0005-[\bE<\u0003/YGi\u0000\t7HOi4";
        objectArray[15] = "OKcoW'OKt3[(U\u0000t-[=Rq&t\u000b";
        objectArray[16] = "W48\u0016%\u0018W4/J)\u0017M\u007f/T)\u0002J\u000e~\u000bp";
        objectArray[17] = Double.TYPE;
        BindManagerBaseUtil2.listOfString_2[17] = "java/lang/Double";
        objectArray[18] = "\u0012<1b{0\u0012<&>w?\bw& w*\u000f\u0006t~/n";
        objectArray[19] = "Q'N\u0014f\u000fQ'YHj\u0000KlYVj\u0015L\u001d\f\t3";
        objectArray[20] = "5Sj)*'5S}u&(/\u0018}k&=(i)3q";
        objectArray[21] = "y9{qs4e#y-i u 2<m(s%hq`1\u007fey)d/b82/m o.nqD7s%h\u0012n7s";
        objectArray[22] = "\u001ce\u0000|1M\u0000\u007f\u0002 +Y\u0010|I1/Q\u0016y\u0013|\"H\u001a9\u0012&*T\u00009\b0)]\u0010c\u0014|\u0013T\u0012n\u0002 \nV\u0003b\u0013v\u0001M\u001a{\u000371";
        objectArray[23] = ">`'\u0006A\t\"z%Z[\u001d2ynK_\u00154|4\u0006R\f8<%^V\u0012%anK_\u00154|4\u0006Z\u0012!g4\u0006v\n4|4a]\f$f\u0014AP\u0017";
        objectArray[24] = "i3\u001bA&m@\n\u0007[$1Z\u001e\u0017Xo ]\r\u0011\u001d2&F\u000b\u001d]&ma\u001a\u0000G(-UD";
        objectArray[25] = "\u0003+\u0006S\u0010e\u001f1\u0004\u000f\nq\u000f2O\u001e\u000ey\t7\u0015S\u0003`\u0005w\u0007\u0018\u0003d\u0019+\u0004S\u000f\u007f\b,\r\u0018L]\u0003=\u0014\u0011\u0007S\r-\u0004\u001a\rb\u0015";
        objectArray[26] = "\u0012A-:KD\u000e[/fQP\u001eXdwVC\u0018\u001d(}WUSq#z]|\u001c]+s\\C?R9q";
        objectArray[27] = "}\u001b@O}*v\u0014Q\u0000\u00002e\u0013XI";
        objectArray[28] = "US\u0002\u000b\u0005dII\u0000W\u001fpYJKF\u001bx_O\u0011\u000b\u0016aS\u000f\u0003@\u0016eOS\u0000\u000b\u001a~^T\t@Y\\UE\u0010I\u0012";
        objectArray[29] = "hl\u0005]\u0007]AU\u0019G\u0005\u0001[A\tDN\u0010\\R\u000f\u0001\u0013\u0016GT\u0003A\u0007]`E\u001e[\t\u001dT\u001b";
        objectArray[30] = "\"We(dO>Mgt~[.N,ezS(Kv(wJ$\u000bpcx^(W,Bd[:hmbs";
        objectArray[31] = Float.TYPE;
        BindManagerBaseUtil2.listOfString_2[31] = "java/lang/Float";
        objectArray[32] = "ePG\\qEePP\u0000}J\u007f\u001bP\u001e}_xj\u0001F/";
        objectArray[33] = "Rdj!\u0015\u0003N~h}\u000f\u0017^}#l\u000b\u001fXxy!\u0471";
        objectArray[34] = "9w1C-<9w&\u001f!3#<&\u0001!&$Mt^pl";
        objectArray[35] = Integer.TYPE;
        BindManagerBaseUtil2.listOfString_2[35] = "java/lang/Integer";
        objectArray[36] = "\"CJ-Wy>YHqMm.Z\u0003`Ie(_Y-D|$\u001fHu@b9B\u0003sIm4T_-`z(_YNJz(\u0015`lPb9";
        objectArray[37] = "(;'\u0006gF{kg\u0000\u001b\u0010x;L\u001cq\"y+k\u0000}\u0016oWt\u001bx\u001bh9k_*\u0007\u0014m']wD\u007f8~\u001e*y";
        objectArray[38] = "A\u0004!\u001aG-@\u0018b\u0002!\rf7\u0017-l\u000e}i:\u0005Z:G\f;\u0019\u0019\"";
        objectArray[39] = "\u0011d\b!6gG,\u0017O\u0156\u001eIgP(bc@&\fr";
        objectArray[40] = ";\u0002\u0011x\\\"hRQ~ rj\u0012\u007fvD`jn\u001c!Or;QA&L!\u0007";
        objectArray[41] = "a$Ty\u001d\u000ba&\n!c\u0015=3S(4Bcd\u000bD\u000e\u0011$cR*\n\u0012ab";
        objectArray[42] = ":fW47.>e\u00125R%:pOn>\u0017n3\u00119h@26Qwi\"+7C4R";
        objectArray[43] = "o\u001a\u000bTQJ?\u0011\u001fDn\u0019z\\\rQ\u0015t>\u001f\u000bZRKc\u0018\b\tn\u000f;S\tN\t\u001fq]d";
        objectArray[44] = "d=+\u0012t'`>n\u0013\u0011,d+3H}\u001e0hm\u001f(Ilm-Q*+ul?\u0012\u0011";
        objectArray[45] = "FZ*%8\u000bFXt}F\u0015\u001aM-t\u0011BE\u0010v\u0018*\u0000\u001f\u0010$t*\u0004B\u001f";
        objectArray[46] = "*f=J5\rzm)Z\nV+!2Lfd|ab\u0011:3=e FqT-/.+";
        objectArray[47] = "\u0010IN\u0017y\u0015KY]E\u0016\u0017\u0018HB\u001bz%L\f\u0019E\u0016\u0019N\r\u0013\u001a(\t\t_Z|}IL\u0005DBm\u000e\u001eL\"\u0017-KDR\u001c\u0007j\u0019\r4G\u0001z\u0019\u001aS\u001c\u0011iKu";
        objectArray[48] = "JJ.>fx\u001c\u00021P\u04b1\u0001\u0000K9=wf\u0010\u00017";
        objectArray[49] = "<TKLRv~OGC+&cAQ_|q2\u0012\n3\u0010)=PM]S+s\\";
        objectArray[50] = "F\u001f~c|gG\u0010vy\u001dt\u001e\u0019~htx'\u0017~xp\u001e\u0002Fhhfy\u0012\ff\u0005";
        objectArray[51] = "\u0018\u0004\u001a\u0003:\u000eG\r\u0010\u0019E@y\t\u0004E<\u001dHV\u0002\u0018=l\u0018\u0011C\u00024]G\u0017\u001e\u0003E";
        objectArray[52] = "\b\u0019P_8{\u0011\u001e^\u0019@f\u0007\u0016]\u0019<q\u0010\"Q\u001e<}\f\u0016Gb#f\t\u001b@\f<\"[\u0007<Xp \u0006DW\r)c[y";
        objectArray[53] = "Z>\nkt)\fv\u0015\u0005\u014ePZ>\nkt)\fv\u0015";
        objectArray[54] = "\u001e2+=vVHz4S\u04e2/T3<>gHDy2";
        objectArray[55] = "MK\u0002lx:IHGm\u001d1M]\u001a6q\u0003\u001f\u001aCa,TE\\\u0016:r3\u001eL\u0005h\u001d";
        objectArray[56] = "CY\n\u001e\u0019V\u0015\u0011\u0015p\u04d3/\u001bZR\u0017MR\u0012\u001b\u000eM";
        objectArray[57] = "~)h`%\f4h>eF\u0107Dkk*+O#{!$F\u000et,?e-[-obX";
        objectArray[58] = "3\u001d\rn:\n)^\u001biE\b4]\u0001j):h\u0011P\r.V`\u0010\u00073>\u00112Yaf~ThG_v9\u0006!!\n6|\\?\u001f\u001aq.\u0015YK]a&\u0012>Q\u001ew!m";
        objectArray[59] = "\u0005\u00191\u0004HuWUlX#\u0177>\u0013`W_qPPb\u0019S\t";
        objectArray[60] = "=%c[P)*g\u007f\u001b7\u01af[xxM\\y<#h^\u000e\u0016>`iJXqepz\u00187p&y<SX{9$5!Pwgl}\u001aX-'`\u0005DJz0rb\u001fZib\u001d";
        objectArray[61] = ":1_F\u0015\u001d;>W\\t\u001al4FM3\n\u0005+\u0003R\u0019\u001fb;I\\t[d4]A\rZk<G ";
        objectArray[62] = "lZg*%y:\u0012xD\u046c\u00001Xm%p>aSy5Om>\n~}/cb\u0019gD48/\u000ey#$r!c8tsl`\bm-01]";
        objectArray[63] = "\u001cA\ni\u000bHJ\t\u0015\u0007\u021f1AC\u0000f^\u000f\u0011H\u0014vaZ\u0016A^a_JQ\u0013\u0017\u0007\n\n\u0014I\t9\u001aMF\u0000olZ\b\u001c\u001eQ|\u001dZUx\u0014?\u0013\\V\u001f\u0004u\u001d1";
        objectArray[64] = "}R\tF[[tNH\u00044\nhOx\u0019H\u0004yB5\u0013\u000f\nd\f\u000bC\u0004\u001et3";
        objectArray[65] = "^a-ci~P=>zPq^~\u0016\u001f;%\n3\"!+bXzD";
        objectArray[66] = "hQ#\u0014\u0004s8Z7\u0004;(i\u0016,\u0012W\u001a9ZvD;'8\u0006/\n\\={\u0010(u";
        objectArray[67] = "C\u001fbQR>C\u001d<\t, \u001f\be\u0000{w@T9l\u00126\u0000\u001axRP-\f\u0015";
        objectArray[68] = "8\u001a\u000fZ\u0001anR\u00104\u02e2\u0018`\u0019WSUeiX\u000b\t";
        objectArray[69] = "\r\u001c\u007fd#V\u0003@l}\u001aY\r\u0003F\u0018q\rYNp&aJ\u000b\u0007\u0016";
        objectArray[70] = "}%Is<G+mV\u001d\u03c4>%&\u0011zhC,gM ";
        objectArray[71] = "6\u0002bOA\u001a8^qVx\u00016\u001d[3\u0013AbPm\r\u0003\u00060\u0019\u000b\tHF7\\`\\\u0011\u0005ja";
        objectArray[72] = "9=chj0rlbx\u0001\u00ca\t7|dc}g(86\u007f\u0001";
        objectArray[73] = "Dh\u0005=\u001d\u0010J4\u0016$$\u000bDw>AOK\u0010:\n\u007f_\fBsl{\u0014LE6\u0007.M\u000f\u0018\u000b";
        objectArray[74] = "r\rjk6\u00010\u0016fdOQ-\u0018px\u0018\u0006|N.\u0014t^s\tlz7\\=\u0005";
        objectArray[75] = "\u0006&\f\u0012_E\r\u007fM\u00116\u001f\\F\u000e\u0019UGI6\u000e\u001b\u000b\u001f";
        objectArray[76] = "1G\f\r\u000111CQ\u0002l80@\bZ\u0000\nm\u0001X\u0002l1fS\t\u0002RamG\u0019=\u0006a1_\u0017Z\u001c\"'XhFT/0G\u000fV\u001e!]";
        objectArray[77] = ",G)b\u0003\u0003\"\u001b:{:\f,X\u0011\u001eQXx\u0015& A\u001f*\\@";
        objectArray[78] = "\u0012\u0010VLr\bDXI\"qqJLJC)\u001c\u0019R\u000f^\u0018\u0018FPR\u0013uKX\u0015O\"";
        objectArray[79] = "4ip}V(dxrc7=<z%x7=be!`P-(kLuIz<v\"%Xx\"\u0017";
        objectArray[80] = "\u0011 \u001f\u0015bY\u000e!\u000bD\u0007\u001cr=\u001dD~ACb\u001b\u0019\u007f0\u0013%Z\u0003v\u0001L#\u0007\u0002\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[81] = "6Ce[\u000e2)\u001diC3f4\u0007\u0015]Kt%{:E\u000fo8\u0015jT\rqY";
    }

    private static Class calcClass_323(long l, long l2) {
        Class<?> clazz = null;
        int n = BindManagerBaseUtil2.calcInt_377(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BindManagerBaseUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_969(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_970(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_971(long l, long l2) {
        int n = BindManagerBaseUtil2.calcInt_377(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BindManagerBaseUtil2.calcClass_323(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BindManagerBaseUtil2.calcClass_323(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BindManagerBaseUtil2.calcField_969(clazz3, string2, clazz2)) != null) {
                    BindManagerBaseUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BindManagerBaseUtil2.calcField_970(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BindManagerBaseUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BindManagerBaseUtil2.calcClass_323(526015352346664L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_969(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_970(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_971(long l, long l2) {
        int n = BindManagerBaseUtil2.calcInt_377(l, l2);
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
                clazz3 = BindManagerBaseUtil2.calcClass_323(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BindManagerBaseUtil2.calcClass_323(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BindManagerBaseUtil2.calcMethod_969(clazz, string, clazz2, n2, classArray2)) != null) {
                        BindManagerBaseUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BindManagerBaseUtil2.calcClass_323(526015352346664L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BindManagerBaseUtil2.calcMethod_970(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BindManagerBaseUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BindManagerBaseUtil2.calcClass_323(526015352346664L, 0L);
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

    private static MethodHandle calcMethodHandle_323(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f3' || c == '\u00ca' || c == '\u00ea' || c == '\u00a3') {
                field = BindManagerBaseUtil2.calcField_971(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ca' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BindManagerBaseUtil2.calcMethod_971(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_402(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BindManagerBaseUtil2.calcMethodHandle_323(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_428(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BindManagerBaseUtil2.class, "calcObject_401", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BindManagerBaseUtil2.class, "calcObject_402", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

