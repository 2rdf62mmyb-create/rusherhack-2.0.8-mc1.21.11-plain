/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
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
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import com.mojang.blaze3d.platform.Lighting;
import net.minecraft.util.Mth;
import com.mojang.math.Axis;
import org.joml.Quaternionfc;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.Mode30;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.EventHumanoidArmPoseStack;
import org.rusherhack.client.impl.events.game.render.EventPoseStackSubmitNodeCollector;
import org.rusherhack.client.impl.render.SubmitNodeCollectionUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ViewModel
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Integer> numberSetting;
    public final NumberSetting<Float> numberSetting_1;
    private final NumberSetting<Float> numberSetting_2;
    private final NumberSetting<Float> numberSetting_3;
    private final NumberSetting<Float> numberSetting_4;
    private final NumberSetting<Float> numberSetting_5;
    private final BooleanSetting booleanSetting_2;
    private final EnumSetting<Mode30> enumSetting;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final NumberSetting<Integer> numberSetting_6;
    private final BooleanSetting booleanSetting_5;
    private final NumberSetting<Float> numberSetting_7;
    private final NumberSetting<Integer> numberSetting_8;
    private final NumberSetting<Integer> numberSetting_9;
    private final BooleanSetting booleanSetting_6;
    private final NumberSetting<Float> numberSetting_10;
    private final BooleanSetting booleanSetting_7;
    private GpuBufferSlice gpuBufferSlice;
    private final NumberSetting<Integer> numberSetting_11;
    private final NumberSetting<Float> numberSetting_12;
    public static ViewModel viewModel;
    private final BooleanSetting booleanSetting_8;
    private final NumberSetting<Float> numberSetting_13;
    private final SubmitNodeCollectionUtil submitNodeCollectionUtil;
    private final NumberSetting<Float> numberSetting_14;
    private final GpuBuffer gpuBuffer;
    private final NumberSetting<Float> numberSetting_15;
    private final BooleanSetting booleanSetting_9;
    private final NumberSetting<Float> numberSetting_16;
    private final NumberSetting<Integer> numberSetting_17;
    private final BooleanSetting booleanSetting_10;
    private final BooleanSetting booleanSetting_11;
    private final NumberSetting<Float> numberSetting_18;
    private final BooleanSetting booleanSetting_12;
    private final BooleanSetting booleanSetting_13;
    private final NumberSetting<Integer> numberSetting_19;
    private final BooleanSetting booleanSetting_14;
    private final NumberSetting<Integer> numberSetting_20;
    private final BooleanSetting booleanSetting_15;
    private final BooleanSetting booleanSetting_16;
    private final BooleanSetting booleanSetting_17;
    private final ColorSetting colorSetting;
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
    private void setEventHumanoidArmPoseStack(EventHumanoidArmPoseStack var1_1) {
        block30: {
            block32: {
                block33: {
                    block35: {
                        block37: {
                            block36: {
                                block34: {
                                    block31: {
                                        block22: {
                                            block23: {
                                                block24: {
                                                    block25: {
                                                        block27: {
                                                            block29: {
                                                                block28: {
                                                                    block26: {
                                                                        var2_2 = ViewModel.longValue ^ 5030763403942L;
                                                                        var4_3 = Search.getString();
                                                                        var6_4 = this;
                                                                        var7_5 = Globals.Minecraft;
                                                                        var10_6 = var7_5.player;
                                                                        var5_7 = var1_1.getclass_1306().equals(((Avatar)var10_6).method_6068()) != false ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
                                                                        var13_8 = Globals.Minecraft;
                                                                        var17_9 = var5_7;
                                                                        var16_10 = var13_8.player;
                                                                        ((LivingEntity)var16_10).method_5998(var17_9);
                                                                        this = var1_1.getclass_4587();
                                                                        v0 = ((Boolean)var6_4.booleanSetting_12.getValue()).booleanValue();
                                                                        if (var4_3 != null) {
                                                                            if (v0 == 0) {
                                                                                v0 = var1_1.isEnabled_276();
                                                                                if (var4_3 != null) {
                                                                                    if (v0 != 0) {
                                                                                        return;
                                                                                    } else {
                                                                                        ** GOTO lbl-1000
                                                                                    }
                                                                                }
                                                                            } else lbl-1000:
                                                                            // 3 sources

                                                                            {
                                                                                v0 = var1_1.getclass_1306().equals(HumanoidArm.LEFT);
                                                                            }
                                                                        }
                                                                        if (var4_3 == null) break block22;
                                                                        if (v0 == 0) break block23;
                                                                        v1 = ((Boolean)var6_4.booleanSetting_9.getValue()).booleanValue();
                                                                        if (var4_3 != null) {
                                                                            if (v1 == 0) {
                                                                                return;
                                                                            }
                                                                            v1 = ((Boolean)var6_4.booleanSetting_10.getValue()).booleanValue();
                                                                        }
                                                                        if (var4_3 == null) break block24;
                                                                        if (v1 == 0) break block25;
                                                                        v1 = ((Boolean)var6_4.booleanSetting_4.getValue()).booleanValue();
                                                                        if (var4_3 == null) break block26;
                                                                        if (v1 != 0) break block27;
                                                                        var20_11 = Globals.Minecraft;
                                                                        var23_12 = var20_11.player;
                                                                        v1 = (int)var23_12.method_6115();
                                                                    }
                                                                    if (var4_3 == null) break block28;
                                                                    if (v1 == 0) break block27;
                                                                    var26_13 = Globals.Minecraft;
                                                                    var29_14 = var26_13.player;
                                                                    v1 = ((LivingEntity)var29_14).method_6048();
                                                                }
                                                                if (var4_3 == null) break block29;
                                                                if (v1 <= 0) break block27;
                                                                var32_15 = Globals.Minecraft;
                                                                var35_16 = var32_15.player;
                                                                v1 = (int)var35_16.method_6058().equals(var5_7);
                                                            }
                                                            if (var4_3 == null) break block24;
                                                            if (v1 != 0) break block25;
                                                        }
                                                        this.method_46416(((Float)var6_4.numberSetting_3.getValue()).floatValue(), ((Float)var6_4.numberSetting_13.getValue()).floatValue(), ((Float)var6_4.numberSetting_18.getValue()).floatValue());
                                                    }
                                                    v1 = ((Boolean)var6_4.booleanSetting_3.getValue()).booleanValue();
                                                }
                                                if (var4_3 != null) {
                                                    if (v1 != 0) {
                                                        this.method_22905(((Float)var6_4.numberSetting_16.getValue()).floatValue(), ((Float)var6_4.numberSetting_15.getValue()).floatValue(), ((Float)var6_4.numberSetting_5.getValue()).floatValue());
                                                    }
                                                    v1 = ((Boolean)var6_4.booleanSetting_14.getValue()).booleanValue();
                                                }
                                                if (v1 != 0) {
                                                    this.method_22907((Quaternionfc)Axis.XP.rotationDegrees((float)((Integer)var6_4.numberSetting_20.getValue()).intValue()));
                                                    this.method_22907((Quaternionfc)Axis.YP.rotationDegrees((float)((Integer)var6_4.numberSetting_11.getValue()).intValue()));
                                                    this.method_22907((Quaternionfc)Axis.ZP.rotationDegrees((float)((Integer)var6_4.numberSetting_17.getValue()).intValue()));
                                                    return;
                                                }
                                                break block30;
                                            }
                                            v0 = var1_1.getclass_1306().equals(HumanoidArm.RIGHT);
                                        }
                                        if (var4_3 == null) break block31;
                                        if (v0 == 0) break block30;
                                        v0 = ((Boolean)var6_4.booleanSetting_16.getValue()).booleanValue();
                                    }
                                    if (var4_3 != null) {
                                        if (v0 == 0) {
                                            return;
                                        }
                                        v0 = ((Boolean)var6_4.booleanSetting_7.getValue()).booleanValue();
                                    }
                                    if (var4_3 == null) break block32;
                                    if (v0 == 0) break block33;
                                    v0 = ((Boolean)var6_4.booleanSetting_13.getValue()).booleanValue();
                                    if (var4_3 == null) break block34;
                                    if (v0 != 0) break block35;
                                    var38_17 = Globals.Minecraft;
                                    var41_18 = var38_17.player;
                                    v0 = (int)var41_18.method_6115();
                                }
                                if (var4_3 == null) break block36;
                                if (v0 == 0) break block35;
                                var44_19 = Globals.Minecraft;
                                var47_20 = var44_19.player;
                                v0 = ((LivingEntity)var47_20).method_6048();
                            }
                            if (var4_3 == null) break block37;
                            if (v0 <= 0) break block35;
                            var50_21 = Globals.Minecraft;
                            var53_22 = var50_21.player;
                            v0 = (int)var53_22.method_6058().equals(var5_7);
                        }
                        if (var4_3 == null) break block32;
                        if (v0 != 0) break block33;
                    }
                    this.method_46416(((Float)var6_4.numberSetting_7.getValue()).floatValue(), ((Float)var6_4.numberSetting_14.getValue()).floatValue(), ((Float)var6_4.numberSetting_2.getValue()).floatValue());
                }
                v0 = ((Boolean)var6_4.booleanSetting_15.getValue()).booleanValue();
            }
            if (var4_3 != null) {
                if (v0 != 0) {
                    this.method_22905(((Float)var6_4.numberSetting_10.getValue()).floatValue(), ((Float)var6_4.numberSetting_4.getValue()).floatValue(), ((Float)var6_4.numberSetting_12.getValue()).floatValue());
                }
                v0 = ((Boolean)var6_4.booleanSetting_11.getValue()).booleanValue();
            }
            if (v0 == 0) break block30;
            this.method_22907((Quaternionfc)Axis.XP.rotationDegrees((float)((Integer)var6_4.numberSetting_9.getValue()).intValue()));
            this.method_22907((Quaternionfc)Axis.YP.rotationDegrees((float)((Integer)var6_4.numberSetting.getValue()).intValue()));
            this.method_22907((Quaternionfc)Axis.ZP.rotationDegrees((float)((Integer)var6_4.numberSetting_19.getValue()).intValue()));
        }
    }

    public ViewModel() {
        block0: {
            long l = longValue ^ 0x3410DE0D269FL;
            ViewModel viewModel = this;
            long cfr_ignored_0 = 0x14FA0D5101DAE05DL ^ l;
            long cfr_ignored_1 = 0x6CB22990E9B7398DL ^ l;
            super("ViewModel", "Modify your viewmodel", ModuleCategory.RENDER);
            ViewModel viewModel2 = viewModel;
            long cfr_ignored_2 = 0x4E53A035CA86436FL ^ l;
            long cfr_ignored_3 = 0x68BB4315520AA3F0L ^ l;
            viewModel.booleanSetting = new BooleanSetting("Shader", "Use outline shader from ESP module", (2 & 5) != 0);
            ViewModel viewModel3 = viewModel;
            long cfr_ignored_4 = 0x2A21EC36ECD7B621L ^ l;
            long cfr_ignored_5 = 0x275E49EE6710FEE8L ^ l;
            viewModel2.colorSetting = new ColorSetting("Color", "Color of the shader", Color.RED).setAlphaAllowed((3 ^ 3) != 0).setThemeSync((3 & 4) != 0).setRainbow((4 ^ 5) != 0);
            ViewModel viewModel4 = viewModel;
            long cfr_ignored_6 = 0x33D053578CC8930FL ^ l;
            viewModel.booleanSetting_17 = new BooleanSetting("RainbowGradient", 3 >> 1).setVisibility(viewModel.colorSetting::isRainbow);
            String string = Search.getString();
            ViewModel viewModel5 = viewModel;
            ViewModel viewModel6 = viewModel;
            long cfr_ignored_7 = 0x98D775A82929A93L ^ l;
            long cfr_ignored_8 = 0x4D52571365D1EDB0L ^ l;
            viewModel6.booleanSetting_8 = new BooleanSetting("Fill", "Fill the inside of the object", (4 ^ 5) != 0);
            ViewModel viewModel7 = viewModel;
            long cfr_ignored_9 = 0x3F1D7A6CF2C9C07AL ^ l;
            long cfr_ignored_10 = 0x4ADD5A52FFD9E977L ^ l;
            viewModel5.enumSetting = new EnumSetting<Mode30>("Filling", "How the inside of the object should be filled", Mode30.FLAT);
            ViewModel viewModel8 = viewModel;
            long cfr_ignored_11 = 0x5CCCEF1F7D7691B4L ^ l;
            long cfr_ignored_12 = 0x2534F029D7EFBF6DL ^ l;
            long cfr_ignored_13 = 0x22C511E104588291L ^ l;
            viewModel7.numberSetting_6 = new NumberSetting<Integer>("Opacity", 80, 3 ^ 3, 255);
            ViewModel viewModel9 = viewModel;
            long cfr_ignored_14 = 0x6220FAFD2B440182L ^ l;
            long cfr_ignored_15 = 0x3A3CCBE19EBBAFAFL ^ l;
            viewModel5.booleanSetting_2 = new BooleanSetting("Outline", "Outline the object", (2 ^ 3) != 0);
            ViewModel viewModel10 = viewModel;
            long cfr_ignored_16 = 0x44A0C2B61A82EA85L ^ l;
            long cfr_ignored_17 = 0x3979412B026A1497L ^ l;
            viewModel5.numberSetting_8 = new NumberSetting<Integer>("Width", 3, 3 & 5, 50);
            ViewModel viewModel11 = viewModel;
            long cfr_ignored_18 = 0x48A644E13E21B233L ^ l;
            long cfr_ignored_19 = 0x7CE3A063F1AF5432L ^ l;
            viewModel5.booleanSetting_5 = new BooleanSetting("Fade", "Fade the outline", (4 ^ 5) != 0);
            ViewModel viewModel12 = viewModel;
            long cfr_ignored_20 = 0x2AF29CFEBC04EFBCL ^ l;
            viewModel5.numberSetting_1 = new NumberSetting<Float>("FOV", Float.valueOf(75.0f), Float.valueOf(10.0f), Float.valueOf(150.0f)).incremental(1.0);
            ViewModel viewModel13 = viewModel;
            long cfr_ignored_21 = 0x1E3A54F4B14C3A82L ^ l;
            viewModel5.booleanSetting_12 = new BooleanSetting("Hands", 5 >> 3);
            ViewModel viewModel14 = viewModel;
            long cfr_ignored_22 = 0x7209E4E1B52E2B93L ^ l;
            long cfr_ignored_23 = 0x239756AEB6A5410CL ^ l;
            viewModel5.booleanSetting_1 = new BooleanSetting("Sway", "Toggle vanilla motion sway", (2 ^ 3) != 0);
            ViewModel viewModel15 = viewModel;
            long cfr_ignored_24 = 0x2F62180AF15BF240L ^ l;
            long cfr_ignored_25 = 0x56A38E910F7F08C4L ^ l;
            viewModel5.booleanSetting_6 = new BooleanSetting("Shadow", "Toggle vanilla shadow", 5 >> 2);
            ViewModel viewModel16 = viewModel;
            long cfr_ignored_26 = 0x1F2E9E8E3A8143C6L ^ l;
            viewModel5.booleanSetting_9 = new BooleanSetting("Left", (2 ^ 3) != 0);
            ViewModel viewModel17 = viewModel;
            long cfr_ignored_27 = 0x6DD0F1AC2673668DL ^ l;
            viewModel5.booleanSetting_3 = new BooleanSetting("Scale", (4 ^ 5) != 0);
            ViewModel viewModel18 = viewModel;
            viewModel5.numberSetting_16 = new NumberSetting<Float>("X", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
            ViewModel viewModel19 = viewModel;
            viewModel5.numberSetting_15 = new NumberSetting<Float>("Y", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
            ViewModel viewModel20 = viewModel;
            viewModel5.numberSetting_5 = new NumberSetting<Float>("Z", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
            ViewModel viewModel21 = viewModel;
            long cfr_ignored_28 = 0x2FBBA6045AF39618L ^ l;
            viewModel5.booleanSetting_14 = new BooleanSetting("Rotate", (3 & 5) != 0);
            ViewModel viewModel22 = viewModel;
            long cfr_ignored_29 = 0x4F361D4D59608CB8L ^ l;
            viewModel5.numberSetting_20 = new NumberSetting<Integer>("X", 5 >> 3, 3 ^ 3, 360);
            ViewModel viewModel23 = viewModel;
            long cfr_ignored_30 = 0x39386A21C4EFD23FL ^ l;
            viewModel5.numberSetting_11 = new NumberSetting<Integer>("Y", 3 & 4, 2 & 5, 360);
            ViewModel viewModel24 = viewModel;
            long cfr_ignored_31 = 0x39386A21C4EFD23FL ^ l;
            viewModel5.numberSetting_17 = new NumberSetting<Integer>("Z", 2 & 5, 3 >> 2, 360);
            ViewModel viewModel25 = viewModel;
            long cfr_ignored_32 = 0x32304D461F86B453L ^ l;
            viewModel5.booleanSetting_10 = new BooleanSetting("Offset", (3 & 5) != 0);
            ViewModel viewModel26 = viewModel;
            long cfr_ignored_33 = 0x7FA7C4A9619999DAL ^ l;
            viewModel5.booleanSetting_4 = new BooleanSetting("WhileEating", 3 >> 2);
            ViewModel viewModel27 = viewModel;
            viewModel5.numberSetting_3 = new NumberSetting<Float>("X", Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
            ViewModel viewModel28 = viewModel;
            viewModel5.numberSetting_13 = new NumberSetting<Float>("Y", Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
            ViewModel viewModel29 = viewModel;
            viewModel5.numberSetting_18 = new NumberSetting<Float>("Z", Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
            ViewModel viewModel30 = viewModel;
            long cfr_ignored_34 = 0x746B5963F642A694L ^ l;
            viewModel5.booleanSetting_16 = new BooleanSetting("Right", (2 ^ 3) != 0);
            ViewModel viewModel31 = viewModel;
            long cfr_ignored_35 = 0x645A016A3FECCC7BL ^ l;
            viewModel5.booleanSetting_15 = new BooleanSetting("Scale", 3 >> 1);
            ViewModel viewModel32 = viewModel;
            viewModel5.numberSetting_10 = new NumberSetting<Float>("X", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
            ViewModel viewModel33 = viewModel;
            viewModel5.numberSetting_4 = new NumberSetting<Float>("Y", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
            ViewModel viewModel34 = viewModel;
            viewModel5.numberSetting_12 = new NumberSetting<Float>("Z", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(2.0f)).incremental(0.1);
            ViewModel viewModel35 = viewModel;
            long cfr_ignored_36 = 0x31E4A66AE0E06A57L ^ l;
            viewModel5.booleanSetting_11 = new BooleanSetting("Rotate", (2 ^ 3) != 0);
            ViewModel viewModel36 = viewModel;
            long cfr_ignored_37 = 0x39386A21C4EFD23FL ^ l;
            viewModel5.numberSetting_9 = new NumberSetting<Integer>("X", 3 ^ 3, 3 & 4, 360);
            ViewModel viewModel37 = viewModel;
            long cfr_ignored_38 = 0x39386A21C4EFD23FL ^ l;
            viewModel5.numberSetting = new NumberSetting<Integer>("Y", 2 & 5, 2 & 5, 360);
            ViewModel viewModel38 = viewModel;
            long cfr_ignored_39 = 0x39386A21C4EFD23FL ^ l;
            viewModel5.numberSetting_19 = new NumberSetting<Integer>("Z", 3 >> 2, 5 >> 3, 360);
            ViewModel viewModel39 = viewModel;
            long cfr_ignored_40 = 0xDCDE0FD5C17D98AL ^ l;
            viewModel5.booleanSetting_7 = new BooleanSetting("Offset", (4 ^ 5) != 0);
            ViewModel viewModel40 = viewModel;
            long cfr_ignored_41 = 0x6455DFA00C325BFAL ^ l;
            viewModel5.booleanSetting_13 = new BooleanSetting("WhileEating", (2 & 5) != 0);
            ViewModel viewModel41 = viewModel;
            viewModel5.numberSetting_7 = new NumberSetting<Float>("X", Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
            ViewModel viewModel42 = viewModel;
            viewModel5.numberSetting_14 = new NumberSetting<Float>("Y", Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
            ViewModel viewModel43 = viewModel;
            viewModel5.numberSetting_2 = new NumberSetting<Float>("Z", Float.valueOf(0.0f), Float.valueOf(-3.0f), Float.valueOf(3.0f)).incremental(0.1);
            ViewModel viewModel44 = viewModel;
            viewModel5.submitNodeCollectionUtil = new SubmitNodeCollectionUtil(3 >> 1);
            ViewModel.viewModel = viewModel5;
            Setting[] settingArray = new Setting[2];
            settingArray[2 & 5] = viewModel.enumSetting;
            settingArray[3 >> 1] = viewModel.numberSetting_6;
            viewModel5.booleanSetting_8.addSubSettings(settingArray);
            Setting[] settingArray2 = new Setting[2];
            settingArray2[3 >> 2] = viewModel.numberSetting_8;
            settingArray2[4 ^ 5] = viewModel.booleanSetting_5;
            viewModel.booleanSetting_2.addSubSettings(settingArray2);
            Setting[] settingArray3 = new Setting[4];
            settingArray3[3 >> 2] = viewModel.colorSetting;
            settingArray3[3 & 5] = viewModel.booleanSetting_17;
            settingArray3[2] = viewModel.booleanSetting_8;
            settingArray3[3] = viewModel.booleanSetting_2;
            viewModel.booleanSetting.addSubSettings(settingArray3);
            Setting[] settingArray4 = new Setting[3];
            settingArray4[5 >> 3] = viewModel.booleanSetting_3;
            settingArray4[3 >> 1] = viewModel.booleanSetting_14;
            settingArray4[2] = viewModel.booleanSetting_10;
            viewModel.booleanSetting_9.addSubSettings(settingArray4);
            Setting[] settingArray5 = new Setting[3];
            settingArray5[3 ^ 3] = viewModel.numberSetting_16;
            settingArray5[4 ^ 5] = viewModel.numberSetting_15;
            settingArray5[2] = viewModel.numberSetting_5;
            viewModel.booleanSetting_3.addSubSettings(settingArray5);
            Setting[] settingArray6 = new Setting[3];
            settingArray6[2 & 5] = viewModel.numberSetting_20;
            settingArray6[2 ^ 3] = viewModel.numberSetting_11;
            settingArray6[2] = viewModel.numberSetting_17;
            viewModel.booleanSetting_14.addSubSettings(settingArray6);
            Setting[] settingArray7 = new Setting[4];
            settingArray7[5 >> 3] = viewModel.booleanSetting_4;
            settingArray7[3 >> 1] = viewModel.numberSetting_3;
            settingArray7[2] = viewModel.numberSetting_13;
            settingArray7[3] = viewModel.numberSetting_18;
            viewModel.booleanSetting_10.addSubSettings(settingArray7);
            Setting[] settingArray8 = new Setting[3];
            settingArray8[3 >> 2] = viewModel.booleanSetting_15;
            settingArray8[2 ^ 3] = viewModel.booleanSetting_11;
            settingArray8[2] = viewModel.booleanSetting_7;
            viewModel.booleanSetting_16.addSubSettings(settingArray8);
            Setting[] settingArray9 = new Setting[3];
            settingArray9[5 >> 3] = viewModel.numberSetting_10;
            settingArray9[3 >> 1] = viewModel.numberSetting_4;
            settingArray9[2] = viewModel.numberSetting_12;
            viewModel.booleanSetting_15.addSubSettings(settingArray9);
            Setting[] settingArray10 = new Setting[3];
            settingArray10[3 ^ 3] = viewModel.numberSetting_9;
            settingArray10[2 ^ 3] = viewModel.numberSetting;
            settingArray10[2] = viewModel.numberSetting_19;
            viewModel.booleanSetting_11.addSubSettings(settingArray10);
            Setting[] settingArray11 = new Setting[4];
            settingArray11[3 >> 2] = viewModel.booleanSetting_13;
            settingArray11[3 & 5] = viewModel.numberSetting_7;
            settingArray11[2] = viewModel.numberSetting_14;
            settingArray11[3] = viewModel.numberSetting_2;
            viewModel.booleanSetting_7.addSubSettings(settingArray11);
            long cfr_ignored_42 = 0x3AF0C208864D7149L ^ l;
            Setting[] settingArray12 = new Setting[7];
            settingArray12[3 >> 2] = viewModel.booleanSetting;
            settingArray12[4 ^ 5] = viewModel.numberSetting_1;
            settingArray12[2] = viewModel.booleanSetting_12;
            settingArray12[3] = viewModel.booleanSetting_1;
            settingArray12[4] = viewModel.booleanSetting_6;
            settingArray12[5] = viewModel.booleanSetting_9;
            long cfr_ignored_43 = 0x620E654A366473EBL ^ l;
            settingArray12[6] = viewModel.booleanSetting_16;
            viewModel.registerSettings(settingArray12);
            int n = Mth.method_28139((int)Lighting.UBO_SIZE, (int)RenderSystem.getDevice().getUniformOffsetAlignment());
            String string2 = string;
            long cfr_ignored_44 = 0x41436749EEFAFB8AL ^ l;
            viewModel.gpuBuffer = RenderSystem.getDevice().createBuffer(() -> {
                long l = longValue ^ 0x33F6BD67353EL;
                long cfr_ignored_0 = 0x7BDA041C8F5E7753L ^ l;
                return "RH ViewModel Lighting UBO";
            }, 136, (long)n);
            if (!Setting.isEnabled_2549()) break block0;
            Search.setString("kDaj1b");
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL)
    private void setEventPoseStackSubmitNodeCollector(EventPoseStackSubmitNodeCollector var1_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ViewModel.longValue = VectorUtil.calcUtil3_2(6104825335666629480L, 8335602874755177653L, MethodHandles.lookup().lookupClass()).calcLong_10(21542500339176L);
                        ViewModel.listOfObject = new Object[206];
                        ViewModel.listOfString_2 = new String[206];
                        ViewModel.doVoid_1077();
                        ViewModel.map = new HashMap<K, V>(13);
                        var11 = ViewModel.longValue ^ 10871654484857L;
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
                        var20_3 = new String[35];
                        var18_4 = 0;
                        var17_5 = "7\u0097Z\u00c4G\u00a1\u00a6\u0086O\u009c\u001f\n\u00d7\u00bd\u00a0\u00a5\u008b\u0006t3\u00be`7\u0099_\u00c3_\u00b9\u00e49\u00a8%(!SuE\u00df\u00b4\u000fUi\u00f6\u00b6M\u00e1\u00d0\u00a7\u0003\u008b\u0017\u00ef\"H^9\u00dd1+C=\u00d1\u00dd\u0091VG=g\u00a2\u00e4lM\u00ae(\u00a7\u0019\u00e1\u00fb\u00e3\u00b6;\u0006\u00cc\u00bd1\u0000\u00f2\u00a9U\u00cc#=\u0019R\u001f\u0083+\u00f6\u0095\u00dag4 )\u00b8\u00cb7[\u00bf\u00b0\u00e0\u00d4/\u00b3H\u000b\u009d\u0013\u00a8\u00a3N?\u0011\u00c8\u00d1$|L\u00f4B\u00ab\u00f7\u008e\u0081\u00e0\u00c2\u00ba\u0087\u00d6\u00c3\u00f6\u0005\u00f17\u00b9C5\u00a3\u0011\u008a\t7u\u00b7\u0000\u008ca\u00c1\u00d3\u00fb\u0083$\u00daK\u0082_\u00bb{\u00d5\u008b\u00c2y\u00a8%X\u00d2\u00f1\u001aP\u00b6\u00a9*0F\u00c4F\u00ba\u0010\u0001b\u008aZ&\u00b1E\u00bek\u00d5\u00d2nd\u00c4\u00bb\u00cf\u0010\u00a2`\u00c2\u00a6B\u00aa\u00ae\u00bb\u00e8\u0093\u00d5\u00bc{\u00ca\u0007\u009f\u0010\u00c8\u00b4q\u00ffQJ5\u00f9\u00c5\u008e\u00e5\u00a5E}\u00be\u00d9\u0010\u00e0b'\u00e1\u00d8\u00cdBN:\u00bfB\u00ac\u00e1\n\u00cc\u00df\u0010\u0013\u00d40\t\r\u00d8\u00ffK\u0084)\u00a6\u00e9\u00bc\u0082\u00e7w\u0010tT[\u008cY\u009b4Q^dWjR\u00faF\u0086\u0010\u00ee\u0096+\u001aDS\u00d0P\u0001\u001c\u00f5\u0010X\u00ce\u00a2\u00f5\u0010\u0014\u00c4EW\u00ef\u00a3\u00ad\u00d6\u00f0/\u00e4\u00f41\u0081\u008f\u00aa\u0010\u00aa\u00c53\u00c2\u0017\u00da\u00a7\u00d1\u00c5\u0005\u00b1j\u009e\u0006\u00c6\u00998\u00d0\u00e5]\u00a8\u00a99\u001b\u00c5\u00a3\u00eb\u00ddo\u00a9FJ<\u00b8.\u00e3\u00a9\u0082\u00be\u00b2I\u0095\u0094\u00ad\u0019\u000b8M\u00b5o\"\u0012\u00d2\u0091\"O;\u0003\u0089\u00a5\u00df\u008c(w9\"MZg\u00ad\u00cf\u00d4\u0084 w@a\u00f7\u00c2\u00ed\u00d1\u0085\u008b\u00c88\u001b\u0080V}vC>qT5\u0003\u009a`LFy\u001c\u00c9\u0003\u00b08@\u0019S\u00a3\u00b3X\u0099M\u00f57\u00a3\u0084\f\u00abN[[\u00f1B\u000b_\u00e0\u00d5?[E\u00cc\u0091\u00f8#\u0098\u009f\u0089CA\u00a8\u0096\u00aa\u00d8\nf\u00b1#\u00e4$\u0080E;\u00c5\u00b7\u00b3\u009f\u00d3P\u008e\u00ef\u00e3\u0093}\u009b'x\u0012 \u00138K\u0096\u0010\u00a22\u0000\u00c9&\u0002\u000e,\u0016bY\u00ec\u000f/\u00fc\u00dc\u00cc'6q&\u00a8\u00f8!\u001f\u00ff\u0090\u0082\u0017<\u00a6G\u0012+\u00e3ag\u00b2\u00b1\u0088B\u0080/\u00f0\u0083\u0097~\u00e8\u0097q\u00dd\u00fb\u008d\u0018\u00ccG0\u0093)B\u0081\u0092~Mk\u00bf\u00a0\u0082\u00e8T\u00b5z\u00d7\u00c5\u001a\u00f5\u0096\u00fc@\u0002\u000b\u0002\u00e2\u00b6\u009d\u009c\u00ae\u00ca\u00e5\u00dc\"\u00d9[\u001f\u00bb\u0095 C\u00d0\u00c1\u00ac\u008e\u00aao\u00a4\u0091\u00b67\u0090\u00e5z\u00c4\u00e1A\u00fe&\u00a4\u0005I\u00b7\u00f3\u00b5\u0082Q\u00b6vHv\u00efM\u0092\b\u00bau~\u0017\u0095\u00a7\u00e8\u00f3\u00c26\u009a(&U\u00978A/o\u00a5\u00bd\u0005\u008f\u0093X\u00cf\u001ae\u00de\u0013$\u00a9\u009c\u00d35\u00a9.G,A\u0089\u00f6m\u00d1yA\u00beY\u00b5\u00981\u00b8\u0010Ha\u00b6\u001c\u00f9\u0006\u00a1\u00b8:\u00e4Y\u00feKp\u00aa\u00d8(\u00a3\u0093\"\u00ab\u0011\u00ca\u00abJ1\u00b44\u00df\u00b2\u0081\u009e]5\u00c2\u00fc\u00d0\u00c6M\u00fa\u0088K\u00c8\u00ba\u0088\u0085\u0093\u00e6Cq\u00eb\u0001\u00bd\u00cc\u0000\u00f9\u00ba\u0010\u00e5 \u009d8I\u001b\u00b9\u009b\u0004r\u001d\u0005\u0006\u00a9\u00bd\u00ee\u00109M\u00d1_\u0081c\u00f9>\u00b3\u0084\u008ao\u00bc\u0084Sh\u0010\u00b8\u00bf\u00e2vE9\u0005\u00bd\u00af\u00fb\u0012+{\u00e5\u0005J\u0010Z\u0096\u0097:\u009a\u00f3y9\u00f5\u00e1\u00ad+\u00df\u00bc\u00e8\\(o\u00b1D'\u008e\u009f%\u00df\u009eKwt?\u0019\u00c1\u00a8\u00a2\u00c7\u00e8\"i1u\u001c\u00a9\u00c20\u00a8z\u00d29|\u00ffr\u00c2 \u00e7E\u00d8A\u0010^\u0084\u0082r\u00c9\u00e5\u0006\u001c\n\tVf\u0016K}\u00888\u00c5at\u00bb\u008b\u001eM\"\u0083\u00a7(\u00cfSL\u00e3k\u0095\u00cf\u00aaZ\u00aa\u00aa 3]9\u0084\u00ba\u0093\u009c\u00ea\u0019\u00d1\u00fbp{\u00f0\u00bd\u0091\u00d2L\u000b\u00b3/\u0096\u00bb\u001fe<dqV(\u00ba\u0094\u00f1\u0010\u00e4L\u00ef\u0007\u0011\b@~\u000e\u00cb\u0006!L2\u001a\u00c5\u0018\u00d3%\u00c8\u00a9\u00de1D5\u008f\u00b6\u000f\u00d5r\u00d6\u00deaS\n\u00bay\u0098h\u00f3}\u0010\u000b\u0001\u00b2*\u0003\u00ea8L\u0080 \u0081\u00a3\u00d3\u00c8\u00b4\u009f\u0010T\u00fc\u00edv$Sodt\u00d7\u00b9\u00cc\u00fe\u00989\u00e3";
                        var19_6 = "7\u0097Z\u00c4G\u00a1\u00a6\u0086O\u009c\u001f\n\u00d7\u00bd\u00a0\u00a5\u008b\u0006t3\u00be`7\u0099_\u00c3_\u00b9\u00e49\u00a8%(!SuE\u00df\u00b4\u000fUi\u00f6\u00b6M\u00e1\u00d0\u00a7\u0003\u008b\u0017\u00ef\"H^9\u00dd1+C=\u00d1\u00dd\u0091VG=g\u00a2\u00e4lM\u00ae(\u00a7\u0019\u00e1\u00fb\u00e3\u00b6;\u0006\u00cc\u00bd1\u0000\u00f2\u00a9U\u00cc#=\u0019R\u001f\u0083+\u00f6\u0095\u00dag4 )\u00b8\u00cb7[\u00bf\u00b0\u00e0\u00d4/\u00b3H\u000b\u009d\u0013\u00a8\u00a3N?\u0011\u00c8\u00d1$|L\u00f4B\u00ab\u00f7\u008e\u0081\u00e0\u00c2\u00ba\u0087\u00d6\u00c3\u00f6\u0005\u00f17\u00b9C5\u00a3\u0011\u008a\t7u\u00b7\u0000\u008ca\u00c1\u00d3\u00fb\u0083$\u00daK\u0082_\u00bb{\u00d5\u008b\u00c2y\u00a8%X\u00d2\u00f1\u001aP\u00b6\u00a9*0F\u00c4F\u00ba\u0010\u0001b\u008aZ&\u00b1E\u00bek\u00d5\u00d2nd\u00c4\u00bb\u00cf\u0010\u00a2`\u00c2\u00a6B\u00aa\u00ae\u00bb\u00e8\u0093\u00d5\u00bc{\u00ca\u0007\u009f\u0010\u00c8\u00b4q\u00ffQJ5\u00f9\u00c5\u008e\u00e5\u00a5E}\u00be\u00d9\u0010\u00e0b'\u00e1\u00d8\u00cdBN:\u00bfB\u00ac\u00e1\n\u00cc\u00df\u0010\u0013\u00d40\t\r\u00d8\u00ffK\u0084)\u00a6\u00e9\u00bc\u0082\u00e7w\u0010tT[\u008cY\u009b4Q^dWjR\u00faF\u0086\u0010\u00ee\u0096+\u001aDS\u00d0P\u0001\u001c\u00f5\u0010X\u00ce\u00a2\u00f5\u0010\u0014\u00c4EW\u00ef\u00a3\u00ad\u00d6\u00f0/\u00e4\u00f41\u0081\u008f\u00aa\u0010\u00aa\u00c53\u00c2\u0017\u00da\u00a7\u00d1\u00c5\u0005\u00b1j\u009e\u0006\u00c6\u00998\u00d0\u00e5]\u00a8\u00a99\u001b\u00c5\u00a3\u00eb\u00ddo\u00a9FJ<\u00b8.\u00e3\u00a9\u0082\u00be\u00b2I\u0095\u0094\u00ad\u0019\u000b8M\u00b5o\"\u0012\u00d2\u0091\"O;\u0003\u0089\u00a5\u00df\u008c(w9\"MZg\u00ad\u00cf\u00d4\u0084 w@a\u00f7\u00c2\u00ed\u00d1\u0085\u008b\u00c88\u001b\u0080V}vC>qT5\u0003\u009a`LFy\u001c\u00c9\u0003\u00b08@\u0019S\u00a3\u00b3X\u0099M\u00f57\u00a3\u0084\f\u00abN[[\u00f1B\u000b_\u00e0\u00d5?[E\u00cc\u0091\u00f8#\u0098\u009f\u0089CA\u00a8\u0096\u00aa\u00d8\nf\u00b1#\u00e4$\u0080E;\u00c5\u00b7\u00b3\u009f\u00d3P\u008e\u00ef\u00e3\u0093}\u009b'x\u0012 \u00138K\u0096\u0010\u00a22\u0000\u00c9&\u0002\u000e,\u0016bY\u00ec\u000f/\u00fc\u00dc\u00cc'6q&\u00a8\u00f8!\u001f\u00ff\u0090\u0082\u0017<\u00a6G\u0012+\u00e3ag\u00b2\u00b1\u0088B\u0080/\u00f0\u0083\u0097~\u00e8\u0097q\u00dd\u00fb\u008d\u0018\u00ccG0\u0093)B\u0081\u0092~Mk\u00bf\u00a0\u0082\u00e8T\u00b5z\u00d7\u00c5\u001a\u00f5\u0096\u00fc@\u0002\u000b\u0002\u00e2\u00b6\u009d\u009c\u00ae\u00ca\u00e5\u00dc\"\u00d9[\u001f\u00bb\u0095 C\u00d0\u00c1\u00ac\u008e\u00aao\u00a4\u0091\u00b67\u0090\u00e5z\u00c4\u00e1A\u00fe&\u00a4\u0005I\u00b7\u00f3\u00b5\u0082Q\u00b6vHv\u00efM\u0092\b\u00bau~\u0017\u0095\u00a7\u00e8\u00f3\u00c26\u009a(&U\u00978A/o\u00a5\u00bd\u0005\u008f\u0093X\u00cf\u001ae\u00de\u0013$\u00a9\u009c\u00d35\u00a9.G,A\u0089\u00f6m\u00d1yA\u00beY\u00b5\u00981\u00b8\u0010Ha\u00b6\u001c\u00f9\u0006\u00a1\u00b8:\u00e4Y\u00feKp\u00aa\u00d8(\u00a3\u0093\"\u00ab\u0011\u00ca\u00abJ1\u00b44\u00df\u00b2\u0081\u009e]5\u00c2\u00fc\u00d0\u00c6M\u00fa\u0088K\u00c8\u00ba\u0088\u0085\u0093\u00e6Cq\u00eb\u0001\u00bd\u00cc\u0000\u00f9\u00ba\u0010\u00e5 \u009d8I\u001b\u00b9\u009b\u0004r\u001d\u0005\u0006\u00a9\u00bd\u00ee\u00109M\u00d1_\u0081c\u00f9>\u00b3\u0084\u008ao\u00bc\u0084Sh\u0010\u00b8\u00bf\u00e2vE9\u0005\u00bd\u00af\u00fb\u0012+{\u00e5\u0005J\u0010Z\u0096\u0097:\u009a\u00f3y9\u00f5\u00e1\u00ad+\u00df\u00bc\u00e8\\(o\u00b1D'\u008e\u009f%\u00df\u009eKwt?\u0019\u00c1\u00a8\u00a2\u00c7\u00e8\"i1u\u001c\u00a9\u00c20\u00a8z\u00d29|\u00ffr\u00c2 \u00e7E\u00d8A\u0010^\u0084\u0082r\u00c9\u00e5\u0006\u001c\n\tVf\u0016K}\u00888\u00c5at\u00bb\u008b\u001eM\"\u0083\u00a7(\u00cfSL\u00e3k\u0095\u00cf\u00aaZ\u00aa\u00aa 3]9\u0084\u00ba\u0093\u009c\u00ea\u0019\u00d1\u00fbp{\u00f0\u00bd\u0091\u00d2L\u000b\u00b3/\u0096\u00bb\u001fe<dqV(\u00ba\u0094\u00f1\u0010\u00e4L\u00ef\u0007\u0011\b@~\u000e\u00cb\u0006!L2\u001a\u00c5\u0018\u00d3%\u00c8\u00a9\u00de1D5\u008f\u00b6\u000f\u00d5r\u00d6\u00deaS\n\u00bay\u0098h\u00f3}\u0010\u000b\u0001\u00b2*\u0003\u00ea8L\u0080 \u0081\u00a3\u00d3\u00c8\u00b4\u009f\u0010T\u00fc\u00edv$Sodt\u00d7\u00b9\u00cc\u00fe\u00989\u00e3".length();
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
                            var20_3[var18_4++] = ViewModel.calcString_1112(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00aa\u00a3^\u00a0\u00ae\u00f4a\u0091\u00b0\u00fd\u00f9\u00a6)%\u00ee\u001b\u0010N\u0083z\u00a6\u00d1\u00d7\u00f7\u0091\u00fe\u00d2\u00aaP\u00d1RZ\u0018";
                            var19_6 = "\u00aa\u00a3^\u00a0\u00ae\u00f4a\u0091\u00b0\u00fd\u00f9\u00a6)%\u00ee\u001b\u0010N\u0083z\u00a6\u00d1\u00d7\u00f7\u0091\u00fe\u00d2\u00aaP\u00d1RZ\u0018".length();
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
                            var20_3[var18_4++] = ViewModel.calcString_1112(var21_9).intern();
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
                ViewModel.listOfString = var20_3;
                ViewModel.listOfString_1 = new String[35];
                ViewModel.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u00a3\u00c0\u001f\u008c4\u00d3\u00ab,\u00b7\u00c0\u00bc\u00de\u0019\u0085\n\u00f5X\u00a1k\u00ca.E\u008b\u00b4F\u000e\u0013$K\u00ae\u00b8\u0000z\u000f&\u00ae#pc\u00f8\u00e6\u00bba\u00d6-hi\u0019";
                var5_15 = "\u00a3\u00c0\u001f\u008c4\u00d3\u00ab,\u00b7\u00c0\u00bc\u00de\u0019\u0085\n\u00f5X\u00a1k\u00ca.E\u008b\u00b4F\u000e\u0013$K\u00ae\u00b8\u0000z\u000f&\u00ae#pc\u00f8\u00e6\u00bba\u00d6-hi\u0019".length();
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
                    var4_14 = ":\u00da5`\u009b\u008e7\u00de\u0091\u00da\u00fd\u0003S\u00de\u00a8\u009e";
                    var5_15 = ":\u00da5`\u009b\u008e7\u00de\u0091\u00da\u00fd\u0003S\u00de\u00a8\u009e".length();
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
        ViewModel.listOfLong = var6_12;
        ViewModel.listOfInteger = new Integer[8];
        ViewModel.listOfString[4] = "\u00b1\u0083<gEj-X";
        ViewModel.listOfString[6] = "\u0092\u0097\u00f1\u00a3\"\u0094\u00efl";
        ViewModel.listOfString[7] = "\u00c9!m}\u00d6\u00a0-x";
        ViewModel.listOfString[9] = "V]W\u0088\u00c5\u008f\u008f\u00b6";
        ViewModel.listOfString[20] = "\u00e2zu\u008cue\u00e2}";
        ViewModel.listOfString[25] = "\u00eb\u00e4\u00c7/z\u0084q\u0095";
        ViewModel.listOfString[33] = "Ki\u00f5\u0091\u00ad\\G\u00c4";
        ViewModel.listOfString[34] = "I2q\u00c8v\u00b3\u00b6\u007f";
        ViewModel.listOfString_2[5] = "java/lang/Integer";
        ViewModel.listOfString_2[9] = "java/lang/Void";
        ViewModel.listOfString_2[15] = "java/lang/Float";
        ViewModel.listOfString_2[17] = "java/lang/Boolean";
        ViewModel.listOfString_2[20] = "java/lang/Double";
        ViewModel.listOfString_2[30] = "java/lang/Long";
    }

    private static Throwable calcThrowable_44(Throwable throwable) {
        return throwable;
    }

    private static String calcString_1112(byte[] byArray) {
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

    private static String calcString_1113(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5A95;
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
            ViewModel.listOfString_1[n2] = ViewModel.calcString_1112(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1355(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ViewModel.calcString_1113(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1548(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1344(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2DEA;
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
            ViewModel.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1345(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ViewModel.calcInt_1344(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1549(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1346(long l, long l2) {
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
            case 1 -> 58;
            case 2 -> 19;
            case 3 -> 17;
            case 4 -> 31;
            case 5 -> 34;
            case 6 -> 12;
            case 7 -> 10;
            case 8 -> 52;
            case 9 -> 22;
            case 10 -> 14;
            case 11 -> 55;
            case 12 -> 37;
            case 13 -> 9;
            case 14 -> 53;
            case 15 -> 21;
            case 16 -> 35;
            case 17 -> 16;
            case 18 -> 39;
            case 19 -> 59;
            case 20 -> 48;
            case 21 -> 4;
            case 22 -> 60;
            case 23 -> 2;
            case 24 -> 49;
            case 25 -> 44;
            case 26 -> 25;
            case 27 -> 38;
            case 28 -> 13;
            case 29 -> 26;
            case 30 -> 51;
            case 31 -> 30;
            case 32 -> 57;
            case 33 -> 33;
            case 34 -> 54;
            case 35 -> 7;
            case 36 -> 28;
            case 37 -> 36;
            case 38 -> 18;
            case 39 -> 41;
            case 40 -> 29;
            case 41 -> 23;
            case 42 -> 5;
            case 43 -> 43;
            case 44 -> 24;
            case 45 -> 0;
            case 46 -> 40;
            case 47 -> 20;
            case 48 -> 63;
            case 49 -> 8;
            case 50 -> 3;
            case 51 -> 27;
            case 52 -> 42;
            case 53 -> 15;
            case 54 -> 1;
            case 55 -> 32;
            case 56 -> 47;
            case 57 -> 56;
            case 58 -> 11;
            case 59 -> 45;
            case 60 -> 50;
            case 61 -> 46;
            case 62 -> 61;
            default -> 62;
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
        ViewModel.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1077() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ":i@rjq&sB.pe6p\t?tm0uSryt<5T9lp<u@r[k9tU\u000f}p!rI;";
        objectArray[1] = "*3\u000646&7&^\u0016w+/ ";
        objectArray[2] = ">7\u007f\u0005l\u001f\"-}Yv\u000b2.6Hr\u00034+l\u0005w\u0007!)6\u0547";
        objectArray[3] = "#S\u001f2\u0013:?I\u001dn\t./JV\u007f\u000e=)\u000f\u000by\u0015;%O\u001f2# #M\u001d}\u000f\u001c)U\fu\u000f(";
        objectArray[4] = "\u000ew80VR\u0012m:lLF\u0002nq}HN\u0004k+0MJ\u0011iq\u041f";
        objectArray[5] = Integer.TYPE;
        ViewModel.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = "d\u001d8\u0011}ex\u0007:Mgqh\u0004q\\`bnA,Z{db\u00018\u0011\\u\u007f\u001b6Qh";
        objectArray[7] = "cQ6l1hh^'#PfcU#y";
        objectArray[8] = "\u0001p%Y\tG\u0004e.Y\u0016I\u001dv'\u001aK}\u000bo-\u0005\u001cc\u001ac!\u001c";
        objectArray[9] = Void.TYPE;
        ViewModel.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "\tSYe\u007fz\u0015I[9en\u0005J\u0010(af\u0003OJel\u007f\u000f\u000fX.l{\u0013S[e``\u0002TR.#B\tEK'h";
        objectArray[11] = "k(\u001ad'!w2\u00188=5g1S):&at\u0011%23m4\u001ad\u001c\u0018k=\u001a/'";
        objectArray[12] = "YV\u0016\u00023/EL\u0014^);UO_O.(S\n\u0002I5._J\u0016\u0002\u000f/[F\u0014^\u0012?BP\u0018B&";
        objectArray[13] = "d$\u00141lud$\u0003m`z~o\u0003s`oy\u001eS/9";
        objectArray[14] = "e\u001d\u00197x\u0014g\u0003POw\u0018~\u0000\f*t";
        objectArray[15] = Float.TYPE;
        ViewModel.listOfString_2[15] = "java/lang/Float";
        objectArray[16] = "1]'h\u0013W:R6'\u007fT4P4hS";
        objectArray[17] = Boolean.TYPE;
        ViewModel.listOfString_2[17] = "java/lang/Boolean";
        objectArray[18] = "\u0019m\u0018r[G\u0005w\u001a.AS\u0015tQ?E[\u0013q\u000br@_\u0006sQ.L\\\u0012z\rr\u0107";
        objectArray[19] = "-z\u001dG\u0011f-z\n\u001b\u001di71\n\u0005\u001d|0@Z\\O=";
        objectArray[20] = Double.TYPE;
        ViewModel.listOfString_2[20] = "java/lang/Double";
        objectArray[21] = "\u007fgt8oEviwq,Hpics1N2jlpdOn{7EvN-<)TwCpl|d";
        objectArray[22] = "}V2\u0007\u0019\u0010\u007fH{\u007f\u0016\u001cfK'\u001a\u0015\u001c";
        objectArray[23] = "\u001d?U\u001cGn\u0001%W@]z\u0011&\u001cQYr\u0017#F\u001c\\v\u0002!\u001cWC~\u001c9A\u001cRz\u001f(\u001c@Pu\u0016(@\u001c\u00f8";
        objectArray[24] = "PjPe%\u0012LpR9?\u0006\\s\u0019(8\u0015Z6R=2\tK6D?6\u0000Z6d?6\u0000Z";
        objectArray[25] = "b'\u000eG^.b'\u0019\u001bR!xl\u0019\u0005R4\u007f\u001dM]\u0005";
        objectArray[26] = "u8zw\u001c\u0010i\"x+\u0006\u0004y!3:\u0002\f\u007f$iw\u0007\bj&3\u042e";
        objectArray[27] = "Q4";
        objectArray[28] = "\u0016d}U\u0003<\u001fj~\u001c@1\u0019jj\u001e]7[ie\u001d\b6\u0007x><\u001e&7~v\u001d\u000b!&gy\u0018\u000b";
        objectArray[29] = "H, YCtT6\"\u0005Y`D5i\u0014]hB03Y\u046e";
        objectArray[30] = Long.TYPE;
        ViewModel.listOfString_2[30] = "java/lang/Long";
        objectArray[31] = "=;#dN\u0002642+4\u0006%5\"d\u0002\u00022";
        objectArray[32] = ";\u0013]y\nW2\u001d^0IZ4\u001dJ2T\\v\u000fI$\u0013]5\u000f\u001e\u0005\u0002V<\u0019B\u0004\u001eK,\u0019]";
        objectArray[33] = "$F_e%\u0006-H\\,f\u000b+HH.{\riKG-.\f5Z\u001c\f8\u001c\u0005\\T--\u001b";
        objectArray[34] = "_\u001f8\u000bY\u0018C\u0005:WC\fS\u0006qFG\u0004U\u0003+\u000bB\u0000@\u0001q\u0143";
        objectArray[35] = "Q#U_\u0003.X-V\u0016@#^-B\u0014]%\u001c?A\u0002\u001a$_?\u00166\u001e4v)N\u0018\r$";
        objectArray[36] = "-xU8\u0005|$vVqFq\"vBs[w`dAe\u001cv#d\u0016U\u0007~#vVr-}-x\\s\u001a";
        objectArray[37] = ",!\u0012bJ#,!\u0005>F,6j\u0005 F91\u001bU}\u0017";
        objectArray[38] = "T-rhusH7p4ogX4;%ht^qf#srR1rhBhN2F#srR1r";
        objectArray[39] = "'JO\u0012x^,E^]\u001f\\9N^\u0016$";
        objectArray[40] = "a@t:\u001e(}Zvf\u0004<mY=w\u00004k\\g:\u00050~^=f\t3jWa:\u0406";
        objectArray[41] = "\u000flR\u0006\u0012;\u0013vPZ\b/\u0003u\u001bK\u000f<\u00050YG\u0007)\tpR\u0006)\u0002\u000fy";
        objectArray[42] = "/IKH\ti$FZ\u0007tq7ASN";
        objectArray[43] = "/\u000f$b%\u001bZ//m4T;!$f0\u000eO";
        objectArray[44] = "\u0006\u001a()|T\r\u00159f\u0001A\u001f\u000f;%";
        objectArray[45] = "\u001a\u0013Sj{H\u0011\u001cB%\u0018E\u0004\u001a";
        objectArray[46] = "\u0010z<e\u0001\u0003\f`>9\u001b\u0017\u001ccu(\u001f\u001f\u001af/e\u001a\u001b\u000fdu\u033b";
        objectArray[47] = "I~w#VOI~`\u007fZ@S5`aZUTD2<\r\u0013\u001e";
        objectArray[48] = "\u001fj|g\u0004\b\u001cd$DS\u0012\u0010I\u007f`L\u0003\u0007";
        objectArray[49] = "L\u0019F\n\u0019xP\u0003DV\u0003l@\u0000\u000fG\u0004\u007fFEOK\u001fdE\u0002BE\u001fdL\u0005\u000fP\u0012}FEoK\u001fdE\u0002BE\u001fdL\u0005";
        objectArray[50] = "U\u000e\u000by\r;I\u0014\t%\u0017/Y\u0017B4\u0013'_\u0012\u0018y\u001e>SR+;\u0010,[\u0010\u001f";
        objectArray[51] = "^\u0006D}Z?B\u001cF!@+R\u001f\r0D#T\u001aW}I:XZE6I>D\u0006F}K%\\\u0019B=LdP\u0006D}j&^\u0017H\u0001M,T\u0006F=K/";
        objectArray[52] = "\\\u007f\u0015f\u0016a\\\u007f\u0002:\u001anF4\u0002$\u001a{AEU}C?";
        objectArray[53] = "\foa7(g\fovk$h\u0016$vu$}\u0011U$+s6";
        objectArray[54] = "uE\u00029j]i_\u0000epIy\\KttA\u007fY\u00119qEj[KrnMtC\u00169\u007fIwRKe}F~R\u00179\u0148";
        objectArray[55] = "\u0005\\\rgPl\u0005\\\u001a;\\c\u001f\u0017\u001a%\\v\u0018fHz\r3";
        objectArray[56] = "hX|BzJcWm\r\u0012JmX~";
        objectArray[57] = "\u0006;O\u007fMV\u0006;X#AY\u001cpX=AL\u001b\u0001\nf\u0019\u0006";
        objectArray[58] = "B27'\u0003\u0015B2 {\u000f\u001aXy e\u000f\u000f_\bt1]O";
        objectArray[59] = "#}xi\nY!c1\u0016\u0015W8jm)\tY\"i|";
        objectArray[60] = "S\u0019\u0014\u00152yQ\u0007]j-wH\u000e\u0001U1yR\r";
        objectArray[61] = "0\\@\u000eW\u001e\u0019e\\\u0014UB\u0003qL\u0017\u001eS\u0004bJRCU\u001fdF\u0012W\u001e8u[\bY^\f+";
        objectArray[62] = "?\u0011mK\t.!\u0019w\u0004h9?\u0015x^T";
        objectArray[63] = "\u0019\tg8+`\u0007\u0001}wc`\u001d\u000be0j{]*~6ip\u0012\u0006B,ue\u001f\u0001t+";
        objectArray[64] = "\u000fD\u000fW:,&}\u0013M8p<i\u0003Nsa;z\u0005\u000b.g |\tK:,\u0007m\u0014Q4l33";
        objectArray[65] = "2\u0011\u001d]Ww.\u000b\u001f\u0001Mc>\bT\u0010Ik8\r\u000e]Dr4M\u001c\u0016Dv(\u0011\u001f]Hm9\u0016\u0016\u0016\u000bO2\u0007\u000f\u001f@A<\u0017\u001f\u0014Jp$";
        objectArray[66] = "\u001c;[\u0004\u0006b\u00023AKNb\u00189Y\fGyX\tX\u0015X{\u001f?_";
        objectArray[67] = "X=i\u001fE(\u001f)9]\"(\b*\t\u0010H\u001a\t:.\fD.\u001fFk\\\u001b{X>9\u0017\u0013#\u001eFl\u0004\u001a1\n\"j\u001d@(d";
        objectArray[68] = "\u000eI\f9D=ZG\u0012.*\u01887\u001c\u0016.U6S\u0018\u00114M";
        objectArray[69] = "+Qii+\u0010\u007f_w~E\u048c\u0012\u0004s~:\u001bv\u0000td\"";
        objectArray[70] = "^\u000by/,\u0012\n\u0005g8B\u0221g^c8=\u0019\u0003Zd\"%";
        objectArray[71] = "T<\tDyk\u0006sXy;o\u0019DU\u0001 k,iU\u001e?o\t\r[\u0002#k\u00004]\u0007.|e<\u0000A};\fnO\u0010@";
        objectArray[72] = ".':Gj\nz)$P\u0004\u04e3\u0017r P{\u0001sv'Jc";
        objectArray[73] = "1\u001fRhy.v\u001dO8\u0000#h\u0000X?\u0000ve_S<dp|\u0005JR";
        objectArray[74] = "`(2onK!,#xP\u001a2i\u001dy?\u001a2oY.9\u0016=i |2\n.\u0015";
        objectArray[75] = "\u001b[\r!r\u000fRD\u001e8\u001c\u0018KY\u0000,KH\u0012\f^z\u001cJ\u0010F\u001e<rOC^\u0007";
        objectArray[76] = "&\u0016Z} \u00021DSdGV+\u001dFw.Z\u0012\u0013Fg*<&\u0001As\"\u0005 \u0004LdG";
        objectArray[77] = "X,3X\u0013#\u000b>:Z}*Y<3M\u0011\u0018\r}h\u0014GOX?<G\u0004vT+cK}%\r%lCA1Y-.*";
        objectArray[78] = "T\u00124\u001a2\u0004\u0000\u001c*\r\\\u0104mG.\r#\u000f\tC)\u0017;";
        objectArray[79] = "C\"\u0002t]\u0002\u0014\"F~-\u0003S/%)F@.=\u00016B\u001cO\"\u0005*G{C\"\u0002t]\u0002\u0014\"F~-";
        objectArray[80] = ";\u007f.\u0010\u0011q|k~Rv\u0519\u0007nn\u0001\u001f}>hk\f\b\u0018";
        objectArray[81] = ":'*\t|@9}0\u0003\u0000A)+ \u0016\u0000@j)d\u0004<T>!&mj\u00136s2Q~G>1[\u00079Ol%g\u0013mG.L2\u0006qN/&1\\kDS";
        objectArray[82] = ": 4&\u0001q'>&g?|83\u0011cV|8O%`O*+-//\u0001iU";
        objectArray[83] = "q!+\u001d\u001e\u001du'r\bb\u045c\u0010&j\u001f\u0004NtvxI\u001e";
        objectArray[84] = "~6WH/c*8I_A\u0283GiP\\?az#WJq";
        objectArray[85] = "%[!\u0018\u0007-2\t(\u0001`m&S$\u0012'}O]\"\u001c\tvv['\u0011\u001e\u0013%[!\u0018\u0007-2\t(\u0001`";
        objectArray[86] = "\nuKwk\u0013\u0000:\u00054\u0015\u0016\u001ffZ(|\u0015e6\u0001<o\r\u000b3R$vq";
        objectArray[87] = "\u0005z,|!\u0001\u0005?\u007f*?1R\"}'2f\u0001s(s^\b\u0005\u007f/<n\b@,y\"";
        objectArray[88] = "MsbbNIDtb)\u0015(\u0506J8c\u0013\u0011I b`KZ\u001aJ";
        objectArray[89] = "\u0007sZ\u00198\u0003MtLWW_QbY\n2SQuJ\u0003WRHfN\u001en^\\9BggDNwLZ-CX9#";
        objectArray[90] = "(.\\5i\u0000'8Pu\u0011_)<R$F\nyh\nH{\b-n_to\\%,";
        objectArray[91] = "Aj:3(I\u0015d$$F\u00cbx? $9B\u001c;'>!";
        objectArray[92] = "7%7&K\u0005c+)1%\u0279\u000ep-1Z\u000ejt*+B";
        objectArray[93] = "2D\bRm#fJ\u0016E\u0003\u01a9\u000b\u001b\u000fF}!6Q\bP3";
        objectArray[94] = "\u001aRobehN\\qu\u000b\u04c0#\rhvuj\u001eGo`;";
        objectArray[95] = "xE\u0016QJ\"\"FN\u001a\u0019H$\u0010W\b\u0010$\u0016A\u0015TNvA\u0017\u0012\rH!}\u0003F\u0005\nH+DNW\u001et?\u0010F\u0015w\"x\u0018\u0014\u0001K6,\u0010VhI!y\rE\fO8#\u0014+";
        objectArray[96] = "[Q\u001c\n\u0014PAZ\u0006\u0002s\u0016^W\n\u0000\t)_Q\u0006\u0011?\fDS\r\u0011\u0012\nXEf\u000f\b\t\u000eR\u001a\\\tVR";
        objectArray[97] = "/\\r\u0003Ik-\u001c%\u0013#\u00e6IBd\u0012\\x0@$EL";
        objectArray[98] = "h\u0007\u001eA2E;\u0007\u001cFL\u0511\u0004\u0007DM6\u0001j\u0002\u0017U/}:RFO\"\u0019<K\u001cVL";
        objectArray[99] = "_\u00077\u0017QfZ\u001c(V6=B\u0001%\u0012[\u001d_\t)\u0007P:u\n'\tZ;Bl+\u001cS(\u0006\tu\u0005\fk8";
        objectArray[100] = "yx\u0013I2\u0010-v\r^\\\u0123@.\u0001Y1\u0013-z\u000fG&";
        objectArray[101] = "Z(-\u007f4e\bg|Blw1pt$gk\u0014\u0019\u007f9ne\u000e y<crk";
        objectArray[102] = "]\u000f\r>\u001c\u0010\t\u0001\u0013)r\u021fd\u0019\u001cb\u000f\u0016X\u0006@(\u001c";
        objectArray[103] = "E\t~Q\u000f.AX=\u001e\u001aW\u0012Tj\u0004\u0011\u0000@\r8YMWE\t~Q\u000f.AX=\u001e\u001a";
        objectArray[104] = "|2@/6>+2\u0004%F w\u0018Ev-$\u0011~An|>w9Cs,G-yKe:)(*S|F*`:\to?}`~\u0003\u001f";
        objectArray[105] = "u\u000eUO)~q_\u0016\u0000<\u0007\"SA\u001a7Pp\n\u0013Gg\u0007u\u000eUO)~q_\u0016\u0000<";
        objectArray[106] = "\u00142\u0007~\u0010\rF}VCR\tY__.L\t~rY()\u000e^`V&\u0010\b[mAC\u0018U\u001d>\u0006*J\u001aL\u0003";
        objectArray[107] = "2]hBr%fSvU\u001c\u01c2\u000b\u0002oVb'6Hh@,";
        objectArray[108] = "JLW?\u001d\u000b\u000bHF(#O\u0018\u001e]5_X\u000f*Q2_T\u0013\u001eGN\u001a\u0004LK\u00006HOD\u0013FN\u001d\\M\u0001R*\u001bE\u0017\u0018<";
        objectArray[109] = ":/\u0010{s\u0012}-\r+\n\u000f{>\n\"R\t|7a|r\u0005=.\u0007;p\u0018mW";
        objectArray[110] = "\u0016[gHI=\u0011\u001b`%c\n$gs\u0019S*\u0018\u001dtYT";
        objectArray[111] = "9\u0016XeXv:LBo$w*\u001aRz$r*\u000fFfEm.\u0013C\u0001Mw!\u0019UkN-;\u0013)";
        objectArray[112] = ":9j@\t\u001ad|j\u0014\u000ee}kb\f\\\"m\u0002lHTZj>x\u001c\\\u0018\u0003;=\u001d\u0000]|ex\u001dTZ\u0003";
        objectArray[113] = "\u0006M\u0005;k\u000eRC\u001b,\u0005\u02e4?\u0012\u0002/{\f\u0002X\u000595";
        objectArray[114] = "u3\u007f:;R0v4{\u000bVsqb}\u000bGibw=i\u0000ua;\u0007v\nq{\u007f6tD16\u00059b\u0003yea?{Y`\u000b";
        objectArray[115] = ":\u001fnC\u0003\u0019~If\u0002Epn\\\u007f\u0014\u001d\u000b\u0003\u0018c\u0003D\u0014f\u001bl\u001b\u001cpi^a\u0014\u001cIo[l\u0003y";
        objectArray[116] = "!A[GRWe\u0017S\u0006\u0014>v\u001aZ\u001dDi&B\u0007B(\u0007\"\u0017\t\u0003ACt\u001fHE";
        objectArray[117] = "\u00147!\u0010Mj\u000e<;\u0018*8\u001c$\u0017\u001aT6\u001a5[\u0010A,\b?k\u0015Z3IX";
        objectArray[118] = "\u0019U8-/C\u001b\u0015o=E\u05b6\u007f\u001d,+;UBW+=u";
        objectArray[119] = "DAd\u001a\u0000\u0000\u001aX;Y>\u001aYR}\tb\u0002iNo\nS\u001f#Qz\u0000\u000e\t_\u0002{_ReSMd\u0015B\u0002\u0012Yx_>[J\u000bq\nZ]SQhd";
        objectArray[120] = "g\u0012~%u63\u001c`2\u001b2^\u00188\"|k4\u0018~'q[;Fi/+1;\u0000l\"\u001b";
        objectArray[121] = "|5\u0007Kn~(;\u0019\\\u0000\u017bEj\u0000_~|x \u0007I0";
        objectArray[122] = "|\u0005RxI\b(\u000bLo'\u0156EPHoX\u0003!TOu@";
        objectArray[123] = "\u0016lpm\u0014o\u00021lv.yg-pg\\o\u0005jld\u0010U\u001b1y|\u00147\\-z0.";
        objectArray[124] = "=`[\t5)o/\n4c-p\u000f\nPq-\f/_^a0v(\u001fY\f";
        objectArray[125] = "+\u0013\u001b'[\u0018\u007f\u001d\u000505\u0271\u0012F\u00010J\u0013vB\u0006*R";
        objectArray[126] = "x\u000eAu7z3\u0018\u001c\u007f\ft8\u001e\u0019(ewBNB<vo,K\u0011$o\u0013";
        objectArray[127] = "u4\u0005>\u0019U>\"X4\"r\u000b\u0001`\u0005\u0018@vs\u0007lSV+y";
        objectArray[128] = "E4,\u0001P;So#\u0006 .V`1\u0010g>?8v\u000fZ,Q=%\u0017CPE4,\u0001P;So#\u0006 ";
        objectArray[129] = "XyHz\u00182\fwVmv\u04dca,Rm\t9\u0005(Uw\u0011";
        objectArray[130] = "O1\u0018 KH\b%Hb,N\u001e6};H\\\u001eJ\u001e3R\u001c\u0017/\u001d<JDs";
        objectArray[131] = "\u001e,#\u0013x<M>*\u0011\u00165\u001f<#\u0006z\u0007HpzZ'PNz1\u001bj>K))\u0002\u0016lH29\u001dxi\u001b* a*j\u0000:?\u000f/9\u0018#C";
        objectArray[132] = "?\u001aR2\u0016,k\u0014L%x\u0111\u0006EU&\u0006.;\u000fR0H";
        objectArray[133] = "q2a\\\u0003\f#}0aA\b<Y0\u0000\\\u000f'|Y\u000bA\u0006)f`\rD\u000b>\u0003hP\u0002Xyj:\u001fSe";
        objectArray[134] = "uD)~\u001dX/Gq5N2)\u0011h'G^\u001bF.v\u0018\u000fL\u0016-\"\u001f[p\u0002y*]2&EqxI\u000e2\u0011y: Xu\u0019+.\u001cL!\u0011iG\u001e[t\fz#\u0018B.\u0015\u0014";
        objectArray[135] = "dD'Z]\u000f0J9M3\u03a8]\u001b NM\r`Q'X\u0003";
        objectArray[136] = "Ll4\"\u0006h\u0018b*5h\u04dcu336\u0016jHy4 X";
        objectArray[137] = "hOS_G\u0014k\u0015IU;\u001b|@\"Q\u0002\u001b>M\u001eEV\u0013|$KPJ\u001a}NH\nP\u0010\u0001";
        objectArray[138] = "\u001f*\u0010\u0013\u0007PL*\u0012\u0014y\u0412s(\u0019U\t\u0006\u0017.\u0000\u000f\u0010h";
        objectArray[139] = "}I\u001b\u001cD>)G\u0005\u000b*\u025cD\u0016\u001c\bT<y\\\u001b\u001e\u001a";
        objectArray[140] = "vx+V\"<\"v5AL\u0153O',B2>rm+T|";
        objectArray[141] = "Y.\u0003V u\r \u001dAN\u03f9`q\u0004B0w];\u0003T~";
        objectArray[142] = "6R@-\u0006\u001c6\u0017\u0013{\u0018,a\n\u0011v\u0015{2[E*y\u00156WCmI\u0015s\u0004\u0015s";
        objectArray[143] = "2}0]\u0011F=k<\u001di\u00193o>L>Lc;d \u0003N7=3\u001c\u0017\u001a?\u007f";
        objectArray[144] = "};7\n\u001d8)5)\u001ds\u0190De{_Nl-74\u000e";
        objectArray[145] = "E2GY4}L5G\u0012o\u001c\u015f\u000b\u001dZ8\"\u0006bY\f0c@\u000b";
        objectArray[146] = "p\u000f\u0014M>\u001e4Y\u001c\fxw'T\u0015\u0017( w\fHIDNsYF\t-\n%Q\u0007O";
        objectArray[147] = "\u0019\u0016(r+\u0007J\u0016*uU\u054bu@3o<ZLF6b+?\u001f\u0013-3<\u0003\u000bG%qU\u0003OX2p;\u0006\u001c@+\f?D\u0016C-59A\u001bTH0oM\u000fV&5<U\u0016*\"w6V\u0010\u0013$r;Au@3o<ZLF6b+?\u001f\u0013-3<\u0003\u000bG%qUULOweiA\u0018G5\f7D\u0011\u001a$pdENFH";
        objectArray[148] = "T#\u0019+|!\u0000-\u0007<\u0012\u03e8mv\u0003<m*\tr\u0004&u";
        objectArray[149] = "V66\u001cw:\u00028(\u000b\u0019\u0493o5w\u0011g)Wfw\u0013`";
        objectArray[150] = "\u000e\"~\u0006^v\u0017cn\u0018>\u04f0my|\u0004Yr\u0012%y\rC";
        objectArray[151] = "E\u0019J*,!\u0011\u0017T=B\u01cf|FM><#A\fJ(r";
        objectArray[152] = "\u0012\u001d4r;;F\u0013*eU\u02c1+B3f+9\u0016\b4pe";
        objectArray[153] = "*9]g:K%/Q'B\u0014++Sv\u0015A{}\u000e\u001a(C/y^&<\u0017';";
        objectArray[154] = "uG\u000ew\u001cep\\\u00116{:\u007fP(h\u001a;uV\u0010I\u0015;iA\tG\u001f4}J\u0010c\u001d)\u0012\u0010O|\u0001)|\u0015\u001cd\u0018U";
        objectArray[155] = "Q8\u0010\rT<Q~\u0015\u0000d?Xo!\u0017\u001c.Nn\u0001\u0011\t:4fA\u0000\u0003f^f\u0007\u0005\u000eV\njB\u001a\n2\fs\u0018\u0003d";
        objectArray[156] = "z\u0007VH8z$BV\u001c?\u0005-X]\u0010|[*XG\u0014\u0000ozY\u0005\u0010<{.QGy";
        objectArray[157] = "UOqEB(ODkM%n]\\PBLy]ZOCJuL[\u000b@^q\u0000Lw\u0013_.\\ 5K\u001de^D3RG|0";
        objectArray[158] = " (>*wFt& =\u0019d\u0019!x:a\u0017c|s~(";
        objectArray[159] = "QNi\u0019#\\Q\u000b:O=l\u0005\u000e(O8\u0017hJ4Xa\b\rI;@9l\u0002\f6O9U\u0004\t;X\\";
        objectArray[160] = ")2E\u000f\u0019-&$IOay$1O\u0015\rKwu\u0011Ba%s!\u0011\b\ba%)PNa";
        objectArray[161] = "FRx\u001e}uIDt^\u0005*G@v\u000fR\u007f\u0017\u0016(co}C\u0012{_{)KP";
        objectArray[162] = "3e\u0016G=w<s\u001a\u0007E#>f\u001c])\u0011n+M\nE\u007fj&CEu\u007f/u\u0015[E\u007fh\u007f\u0003\u0007)6c&\u001eWE";
        objectArray[163] = "fZS\u0006{=c\u0014B\u001a$O%\bK\u0019z52#U\u0002]2;\u00012Yz1b\u0001WZu):e\u000f\u0005er;\u0000\f\n}*_";
        objectArray[164] = "|pbvC'(~|a-\u03e7E/ebS%xebt\u001d";
        objectArray[165] = "fQD\u0014\u0014'fE]\fw0\u007fD@\u0011 g!\u0013\u0018}\u0017!tT\\L\u00187x\u0014";
        objectArray[166] = "^+=\b\u0002\u0006\u0006w4O^eK\u0013y\u0016T\u0017]q>\nW[goe\u001fO_\u0005(y\u001c\u0003e";
        objectArray[167] = "]pr(UrRf~h-&Psx2A\u0014\u00037$e-\u007f\u0007}b)CzTe{U";
        objectArray[168] = "}BU\u001dUVm\u0010\u0012\u001bn\u03cc\u0002T\f\f\u001c\u000b`\u0013\u0010\u000fP1<AT\u0015\u0000U:X\u000e\fn";
        objectArray[169] = "\u0014$U$z\u000e\u0002\u007fZ#\n\u0004\bhk1n\u0018\u0003\u0014\tbx\u001f\u0012z\f1`\u0006n";
        objectArray[170] = "qG\r\u001d\r\u0012u@\u0017\u0005k\r&\\)\u0003\u0010\u0017!A\u0013\u0003\u0017\u0007K\u0019G\\\u000f\u0007,\u001d\u000fR\u0006\u0018K\u001a\u0010\u0018\u0014\u0010/\u001e\u0017\u0002\fv";
        objectArray[171] = "HS\u0003UizAT\u0003\u001e2\u001b\u0112j\n\u0017jr\u0014S\f\u0012geq";
        objectArray[172] = "hc5=Qz<m+*?\u00f3Q6/*@q52(0X";
        objectArray[173] = "}6\u00018t\u001cr \rx\fHp5\u000b\"`z#pRx\fGf*\u0002 5Ac'\u0015E";
        objectArray[174] = "E\u0001mo4k\u0011\u000fsxZ\u015b|Twx%`\u0018Ppb=";
        objectArray[175] = "9\u00117\nf\u0019j\u00115\r\u0018\u011fUV>\u001da\u001f%A/\u0019e!";
        objectArray[176] = "%_$@H!qQ:W&\u025f\u001c\u0000#TX#!J$B\u0016";
        objectArray[177] = "e^\u0007\u001cw\u00181P\u0019\u000b\u0019\u02e3\\\u000b\u001d\u000bf\u00138\u000f\u001a\u0011~";
        objectArray[178] = "aHG'\u001ah5FY0t\u01d5X\u001d]0\u000bc<\u0019Z*\u0013";
        objectArray[179] = "\\}kw80\u00146}fr\u000f?\u0001AV\u0007Ueu6v'}Z=}`67";
        objectArray[180] = "y>I\u00118'$5\rX\u0004&{d_\u0004\u0004?da\u0004\u0005xle>Xi";
        objectArray[181] = "uF{-V7!He:8\u04c8L\u0019|9F5qS{/\b";
        objectArray[182] = "G=6{6pHg8)N{G!3*(lf:,*\u000bq^?(<NtV<..1(S54G";
        objectArray[183] = "N#\u0006:nm\u0014 ^q=\u0007\u0012vGc4k !\u00012k8w\"\u000688\u007f\rw\u0004h)dw%R;#i\u0013#Ka:\u0007";
        objectArray[184] = "y7loX\u001cv!`/ Ht4fuLz'p;\" \u0014 t9m\u0010\u0014e'os ";
        objectArray[185] = "-Eh\u0001]xk\u0013e\u0019$v4qf\u000eEc5P\u000f\u000e[e>R6\u0002O:2+c\u001dKg*\u0012o\t\u0014kS";
        objectArray[186] = "&\u000b\u000f7h*r\u0005\u0011 \u0006\u046a\u001f\u0006\t>6+cU\baj";
        objectArray[187] = "S\n\u0002=YdTJ\u0005PFsQl'\u001a)\"\u0017D\u0012,G'D\\\u000bP";
        objectArray[188] = "m=0xFBb+<8>\u0016`>:bR$6|f8\u0003sg{?:WOs/7x>";
        objectArray[189] = "\u0012\u0015:0DY\u0002G}6\u007f\u0571m\u0003c!\r\u0004\u000fD\u007f\"A>";
        objectArray[190] = "';r\u001bB?:%`Z|\u0552H+iB\u001c<**u\u0013\u0015]v=4R\u00129p$nK|";
        objectArray[191] = "Oo%;\u00188K>ft\rA\u001821n\u0006\u0016Jkc3TAOo%;\u00188K>ft\r";
        objectArray[192] = "X\u001d%dZ(W\u000b)$\"|U\u001e/~NN\u0003\\s$\u001e\u0019R[*&K%F\u000f\"d\"";
        objectArray[193] = "K\u00141uf?N\u000f.4\u0001dV\u0012#plEQ\u0011$a{\u000f\u0015\u0016vlh3K\u000e(hh\u000f\u0010E8v}a\u0015\u0016 o\u0001k@\u0018-e~7E\u00117\fg4Q\u0007vv:?\u0015NJ";
        objectArray[194] = "vQAO\r\br\u0000\u0002\u0000\u0018q5\nD\u0017\u0003\u0010(\u000bt\u0013\u0010\u000b\"\u0000C~\u0015H*RQB\u0001\u001c\"\u00108GB\u0015!\t\u0004\u001c\u0005\u000e~\n8";
        objectArray[195] = "vX\u0014DsK\"V\nS\u001d\u0547O\r\u000eSb@+\t\tIz";
        objectArray[196] = "\t\u0017 \u00025|Z\u0005)\u0000[u\b\u0007 \u00177G\\F{Og\u0010\t\u0004/\u001d\")\u0005\u0010p\u0011[z\\\u001e\u007f\u0019gn\b\u0016=p";
        objectArray[197] = "$1_F\u0018/p?AQv\u0448\u001dnXR\b- $_DF";
        objectArray[198] = "OYatWV\u001bW\u007fc9\u03a7v\f{cF]\u0012\b|y^";
        objectArray[199] = "@\u001dR{1}\u0014\u0013Ll_\u053dyBUo!\u007fD\bRyo";
        objectArray[200] = "U<\u001c&av\u00142\u0006q\u0003uO[\u0000ccyG\"\u0000wza";
        objectArray[201] = "\u0018\u001bVTw\u000e\u001bAL^\u000b\u0002\u0016\nBYo\u0005\u0003\u001d'Y`\u0015\u0015\fMZ:\u000f\u001fp";
        objectArray[202] = "`\u0016|\n\r*4\u0018b\u001dc\u05cbYI{\u001e\u001d(d\u0003|\bS";
        objectArray[203] = "\u0019o$\u001eb$Ma:\t\f\u014f 0#\nr&\u001dz$\u001c<";
        objectArray[204] = "N`\u0002ph`\u0019`Fz\u0018vNm{0f|Rm\u001cqr`\u0018\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[205] = "\u0015\u0003)k_MA\r7|1\u026e,V3|NFHR4fV";
    }

    private static Class calcClass_964(long l, long l2) {
        Class<?> clazz = null;
        int n = ViewModel.calcInt_1346(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ViewModel.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2892(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2893(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2894(long l, long l2) {
        int n = ViewModel.calcInt_1346(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ViewModel.calcClass_964(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ViewModel.calcClass_964(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ViewModel.calcField_2892(clazz3, string2, clazz2)) != null) {
                    ViewModel.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ViewModel.calcField_2893(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ViewModel.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ViewModel.calcClass_964(561021241716418L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2892(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2893(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2894(long l, long l2) {
        int n = ViewModel.calcInt_1346(l, l2);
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
                clazz3 = ViewModel.calcClass_964(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ViewModel.calcClass_964(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ViewModel.calcMethod_2892(clazz, string, clazz2, n2, classArray2)) != null) {
                        ViewModel.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ViewModel.calcClass_964(561021241716418L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ViewModel.calcMethod_2893(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ViewModel.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ViewModel.calcClass_964(561021241716418L, 0L);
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

    private static MethodHandle calcMethodHandle_964(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cd' || c == 't' || c == '\u00dd' || c == 'J') {
                field = ViewModel.calcField_2894(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ViewModel.calcMethod_2894(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'c' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1356(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ViewModel.calcMethodHandle_964(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1550(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ViewModel.class, "calcObject_1355", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ViewModel.class, "calcInt_1345", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ViewModel.class, "calcObject_1356", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

