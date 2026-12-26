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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.GameProfileUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class NullSetting
extends org.rusherhack.core.setting.NullSetting
implements Globals {
    public BooleanSetting booleanSetting;
    public BooleanSetting booleanSetting_1;
    public BooleanSetting booleanSetting_2;
    public BooleanSetting booleanSetting_3;
    public BooleanSetting booleanSetting_4;
    public BooleanSetting booleanSetting_5;
    public boolean boolValue;
    public BooleanSetting booleanSetting_6;
    public BooleanSetting booleanSetting_7;
    public BooleanSetting booleanSetting_8;
    public BooleanSetting booleanSetting_9;
    public BooleanSetting booleanSetting_10;
    public BooleanSetting booleanSetting_11;
    public BooleanSetting booleanSetting_12;
    public BooleanSetting booleanSetting_13;
    public BooleanSetting booleanSetting_14;
    public BooleanSetting booleanSetting_15;
    private static int[] listOfInt;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public NullSetting calcNullSetting(boolean bl) {
        NullSetting nullSetting;
        long l = longValue ^ 0x95A0ACA92E1L;
        int[] nArray = NullSetting.getIntArray_20();
        boolean bl2 = bl;
        NullSetting nullSetting2 = nullSetting = this;
        if (nArray == null) {
            if (nullSetting2.booleanSetting_10 != null) {
                nullSetting.getSubSettings().remove(nullSetting.booleanSetting_10);
            }
            long cfr_ignored_0 = 0x10C1219B73FB20D4L ^ l;
            nullSetting.booleanSetting_10 = new BooleanSetting("Hostiles", bl2);
            Setting[] settingArray = new Setting[3 >> 1];
            settingArray[3 >> 2] = nullSetting.booleanSetting_10;
            nullSetting.addSubSettings(settingArray);
            nullSetting2 = nullSetting;
        }
        return nullSetting2;
    }

    /*
     * Unable to fully structure code
     */
    public NullSetting calcNullSetting_1(boolean var1_2, boolean var2_4) {
        var3_5 = NullSetting.longValue ^ 129338286614625L;
        var5_6 = NullSetting.getIntArray_20();
        var0_1 = var1_2;
        var1_3 = this;
        v0 = var0_1;
        if (var5_6 != null) ** GOTO lbl18
        if (v0 == 0) {
            v0 = 5 >> 2;
            v1 = var0_1;
        } else {
            v0 = 0;
lbl18:
            // 2 sources

            v1 = var0_1;
        }
        v2 = var0_1;
        var1_3.calcNullSetting_12(5 >> 2, (boolean)v0, (boolean)v1, (boolean)v2, (boolean)v2);
        var1_3.calcNullSetting((boolean)(4 ^ 5));
        v3 = var0_1;
        if (var5_6 != null) ** GOTO lbl37
        if (v3 == 0) {
            v3 = 5 >> 2;
            v4 = var0_1;
        } else {
            v3 = 0;
lbl37:
            // 2 sources

            v4 = var0_1;
        }
        var1_3.calcNullSetting_3((boolean)v3, (boolean)v4);
        v5 = var0_1;
        if (var5_6 == null) {
            v5 = v5 == 0 ? 3 >> 1 : 0;
        }
        var1_3.calcNullSetting_10((boolean)v5);
        v6 = var0_1;
        if (var5_6 == null) {
            v6 = v6 == 0 ? 5 >> 2 : 0;
        }
        var1_3.calcNullSetting_7((boolean)v6);
        if (var5_6 == null) {
            v7 = var1_3;
            if (var0_1 == 0) {
                v7.calcNullSetting_4(3 >> 2);
                var1_3.calcNullSetting_2(3 >> 1);
                var1_3.calcNullSetting_9(5 >> 2);
                var1_3.calcNullSetting_11(var2_4);
                return var1_3;
            }
            v7.getNullSetting_2();
            var1_3.calcNullSetting_5(5 >> 3);
        }
        if (var5_6 != null) {
            Setting.setBool_49(Setting.isEnabled_2549() == false);
        }
        return var1_3;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean calcBool_43(Entity var1_1) {
        block166: {
            block167: {
                block168: {
                    block163: {
                        block164: {
                            block165: {
                                block160: {
                                    block161: {
                                        block162: {
                                            block157: {
                                                block158: {
                                                    block159: {
                                                        block153: {
                                                            block154: {
                                                                block156: {
                                                                    block155: {
                                                                        block150: {
                                                                            block151: {
                                                                                block152: {
                                                                                    block147: {
                                                                                        block148: {
                                                                                            block149: {
                                                                                                block134: {
                                                                                                    block135: {
                                                                                                        block145: {
                                                                                                            block146: {
                                                                                                                block144: {
                                                                                                                    block142: {
                                                                                                                        block143: {
                                                                                                                            block138: {
                                                                                                                                block141: {
                                                                                                                                    block140: {
                                                                                                                                        block139: {
                                                                                                                                            block137: {
                                                                                                                                                block136: {
                                                                                                                                                    block130: {
                                                                                                                                                        block133: {
                                                                                                                                                            block132: {
                                                                                                                                                                block131: {
                                                                                                                                                                    block129: {
                                                                                                                                                                        block126: {
                                                                                                                                                                            block128: {
                                                                                                                                                                                block127: {
                                                                                                                                                                                    block125: {
                                                                                                                                                                                        block123: {
                                                                                                                                                                                            block124: {
                                                                                                                                                                                                block122: {
                                                                                                                                                                                                    block120: {
                                                                                                                                                                                                        block121: {
                                                                                                                                                                                                            block118: {
                                                                                                                                                                                                                block119: {
                                                                                                                                                                                                                    var2_2 = NullSetting.longValue ^ 29321445530254L;
                                                                                                                                                                                                                    var4_3 = NullSetting.getIntArray_20();
                                                                                                                                                                                                                    v0 = this;
                                                                                                                                                                                                                    this = var1_1;
                                                                                                                                                                                                                    var1_1 = v0;
                                                                                                                                                                                                                    var8_4 = this;
                                                                                                                                                                                                                    v1 = ((Entity)var8_4).method_5805();
                                                                                                                                                                                                                    if (var4_3 == null) {
                                                                                                                                                                                                                        if (!v1) {
                                                                                                                                                                                                                            return (boolean)(3 ^ 3);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        v1 = var1_1.boolValue;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    if (var4_3 != null) break block118;
                                                                                                                                                                                                                    if (!v1) break block119;
                                                                                                                                                                                                                    v1 = this instanceof LivingEntity;
                                                                                                                                                                                                                    if (var4_3 != null) break block118;
                                                                                                                                                                                                                    if (v1) {
                                                                                                                                                                                                                        var5_5 = (LivingEntity)this;
                                                                                                                                                                                                                        var11_6 = var5_5;
                                                                                                                                                                                                                        v1 = var11_6.method_29504();
                                                                                                                                                                                                                        if (var4_3 == null) {
                                                                                                                                                                                                                            if (v1) {
                                                                                                                                                                                                                                return 5 >> 3;
                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                ** GOTO lbl29
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                            ** GOTO lbl28
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    break block119;
lbl28:
                                                                                                                                                                                                                    // 2 sources

                                                                                                                                                                                                                    break block118;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                v1 = this instanceof LocalPlayer;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            if (var4_3 != null) break block120;
                                                                                                                                                                                                            if (!v1) break block121;
                                                                                                                                                                                                            v2 /* !! */  = var1_1.booleanSetting_5;
                                                                                                                                                                                                            if (var4_3 != null) ** GOTO lbl38
                                                                                                                                                                                                            if (v2 /* !! */  != null) {
                                                                                                                                                                                                                v2 /* !! */  = var1_1.booleanSetting_5.getValue();
lbl38:
                                                                                                                                                                                                                // 2 sources

                                                                                                                                                                                                                v3 = (Boolean)v2 /* !! */ ;
                                                                                                                                                                                                                if (var4_3 == null) {
                                                                                                                                                                                                                    if (v3) {
                                                                                                                                                                                                                        return (boolean)(2 ^ 3);
                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                        ** GOTO lbl-1000
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } else lbl-1000:
                                                                                                                                                                                                            // 3 sources

                                                                                                                                                                                                            {
                                                                                                                                                                                                                v3 = false;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            return v3;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v4 = this;
                                                                                                                                                                                                        if (var4_3 != null) break block122;
                                                                                                                                                                                                        v1 = v4 instanceof GameProfileUtil;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (!v1) break block123;
                                                                                                                                                                                                    v4 = this;
                                                                                                                                                                                                }
                                                                                                                                                                                                var5_5 = (GameProfileUtil)v4;
                                                                                                                                                                                                var14_7 = var5_5;
                                                                                                                                                                                                v5 = var14_7.isEnabled_2390();
                                                                                                                                                                                                if (var4_3 != null) break block124;
                                                                                                                                                                                                if (v5 != 0) break block123;
                                                                                                                                                                                                v5 = 2 & 5;
                                                                                                                                                                                            }
                                                                                                                                                                                            return (boolean)v5;
                                                                                                                                                                                        }
                                                                                                                                                                                        var17_8 = Globals.Minecraft;
                                                                                                                                                                                        v6 = var17_8.player;
                                                                                                                                                                                        if (var4_3 != null) break block125;
                                                                                                                                                                                        if (v6 == null) break block126;
                                                                                                                                                                                        var20_9 = Globals.Minecraft;
                                                                                                                                                                                        var23_10 = var20_9.player;
                                                                                                                                                                                        v6 = ((Entity)var23_10).method_5854();
                                                                                                                                                                                    }
                                                                                                                                                                                    if (var4_3 != null) break block127;
                                                                                                                                                                                    if (v6 == null) break block126;
                                                                                                                                                                                    var26_11 = Globals.Minecraft;
                                                                                                                                                                                    var29_12 = var26_11.player;
                                                                                                                                                                                    v6 = ((Entity)var29_12).method_5854();
                                                                                                                                                                                }
                                                                                                                                                                                var33_13 = this;
                                                                                                                                                                                var32_14 = v6;
                                                                                                                                                                                v7 = ((Entity)var32_14).equals((Object)var33_13);
                                                                                                                                                                                if (var4_3 != null) break block128;
                                                                                                                                                                                if (v7 == 0) break block126;
                                                                                                                                                                                v7 = 3 >> 2;
                                                                                                                                                                            }
                                                                                                                                                                            return (boolean)v7;
                                                                                                                                                                        }
                                                                                                                                                                        v8 /* !! */  = var1_1.booleanSetting_7;
                                                                                                                                                                        if (var4_3 != null) break block129;
                                                                                                                                                                        if (v8 /* !! */  == null) break block130;
                                                                                                                                                                        v8 /* !! */  = var1_1.booleanSetting_7.getValue();
                                                                                                                                                                    }
                                                                                                                                                                    v9 = ((Boolean)v8 /* !! */ ).booleanValue();
                                                                                                                                                                    if (var4_3 != null) break block131;
                                                                                                                                                                    if (v9 == 0) break block130;
                                                                                                                                                                    v9 = this instanceof Player;
                                                                                                                                                                }
                                                                                                                                                                if (var4_3 != null) break block132;
                                                                                                                                                                if (v9 != 0) break block130;
                                                                                                                                                                var36_15 = this;
                                                                                                                                                                v9 = ((Entity)var36_15).method_16914();
                                                                                                                                                            }
                                                                                                                                                            if (var4_3 != null) break block133;
                                                                                                                                                            if (v9 == 0) break block130;
                                                                                                                                                            v9 = 3 ^ 3;
                                                                                                                                                        }
                                                                                                                                                        return (boolean)v9;
                                                                                                                                                    }
                                                                                                                                                    var5_5 = RusherHackAPI.entities();
                                                                                                                                                    v10 /* !! */  = var1_1.booleanSetting_6;
                                                                                                                                                    if (var4_3 != null) break block134;
                                                                                                                                                    if (v10 /* !! */  == null) break block135;
                                                                                                                                                    v11 = this;
                                                                                                                                                    if (var4_3 != null) break block136;
                                                                                                                                                    if (!(v11 instanceof Player)) break block135;
                                                                                                                                                    v11 = this;
                                                                                                                                                }
                                                                                                                                                var7_16 = (Player)v11;
                                                                                                                                                v12 = var1_1.booleanSetting_6;
                                                                                                                                                if (var4_3 == null) {
                                                                                                                                                    if (!((Boolean)v12.getValue()).booleanValue()) {
                                                                                                                                                        return 5 >> 3;
                                                                                                                                                    }
                                                                                                                                                    v12 = var1_1.booleanSetting_9;
                                                                                                                                                }
                                                                                                                                                if (var4_3 != null) break block137;
                                                                                                                                                if (v12 == null) break block138;
                                                                                                                                                v12 = var1_1.booleanSetting_9;
                                                                                                                                            }
                                                                                                                                            v13 = v12.isHidden();
                                                                                                                                            if (var4_3 != null) break block139;
                                                                                                                                            if (v13 != 0) break block138;
                                                                                                                                            v13 = ((Boolean)var1_1.booleanSetting_9.getValue()).booleanValue();
                                                                                                                                        }
                                                                                                                                        if (var4_3 != null) break block140;
                                                                                                                                        if (v13 == 0) break block138;
                                                                                                                                        var39_17 = var7_16;
                                                                                                                                        v13 = var39_17.method_68878();
                                                                                                                                    }
                                                                                                                                    if (var4_3 != null) break block141;
                                                                                                                                    if (v13 == 0) break block138;
                                                                                                                                    v13 = 3 ^ 3;
                                                                                                                                }
                                                                                                                                return (boolean)v13;
                                                                                                                            }
                                                                                                                            var6_18 = RusherHackAPI.getRelationManager();
                                                                                                                            v14 = var1_1;
                                                                                                                            if (var4_3 != null) break block142;
                                                                                                                            if (v14.booleanSetting_4 == null) break block143;
                                                                                                                            v15 = var1_1.booleanSetting_4.isHidden();
                                                                                                                            if (var4_3 != null) break block144;
                                                                                                                            if (v15) break block143;
                                                                                                                            v15 = (Boolean)var1_1.booleanSetting_4.getValue();
                                                                                                                            if (var4_3 == null) {
                                                                                                                                if (v15) {
                                                                                                                                    var42_20 = var7_16;
                                                                                                                                    v15 = var6_18.isFriend(var42_20.method_5477().getString());
                                                                                                                                    if (var4_3 == null) {
                                                                                                                                        if (v15) {
                                                                                                                                            return (boolean)(2 & 5);
                                                                                                                                        } else {
                                                                                                                                            ** GOTO lbl175
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        ** GOTO lbl174
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    ** GOTO lbl173
                                                                                                                                }
                                                                                                                            }
                                                                                                                            break block144;
lbl173:
                                                                                                                            // 2 sources

                                                                                                                            break block143;
lbl174:
                                                                                                                            // 2 sources

                                                                                                                            break block144;
                                                                                                                        }
                                                                                                                        v14 = var1_1;
                                                                                                                    }
                                                                                                                    v15 = v14.isEnabled_1194();
                                                                                                                }
                                                                                                                if (var4_3 != null) break block145;
                                                                                                                if (!v15) break block146;
                                                                                                                v15 = (Boolean)var1_1.booleanSetting_13.getValue();
                                                                                                                if (var4_3 != null) break block145;
                                                                                                                if (v15) {
                                                                                                                    var45_21 = var7_16;
                                                                                                                    v15 = var6_18.isEnemy(var45_21.method_5477().getString());
                                                                                                                    if (var4_3 == null) {
                                                                                                                        if (!v15) {
                                                                                                                            return 3 >> 2;
                                                                                                                        } else {
                                                                                                                            ** GOTO lbl194
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        ** GOTO lbl193
                                                                                                                    }
                                                                                                                }
                                                                                                                break block146;
lbl193:
                                                                                                                // 2 sources

                                                                                                                break block145;
                                                                                                            }
                                                                                                            v15 = true;
                                                                                                        }
                                                                                                        return v15;
                                                                                                    }
                                                                                                    v10 /* !! */  = var1_1.booleanSetting_10;
                                                                                                }
                                                                                                if (var4_3 != null) break block147;
                                                                                                if (v10 /* !! */  == null) break block148;
                                                                                                var49_22 = this;
                                                                                                var48_23 = var5_5;
                                                                                                v16 = ((Entities)var48_23).isHostileMob((Entity)var49_22);
                                                                                                if (var4_3 != null) break block149;
                                                                                                if (!v16) break block148;
                                                                                                v16 = (Boolean)var1_1.booleanSetting_10.getValue();
                                                                                            }
                                                                                            return v16;
                                                                                        }
                                                                                        v10 /* !! */  = var1_1.booleanSetting_8;
                                                                                    }
                                                                                    if (var4_3 != null) break block150;
                                                                                    if (v10 /* !! */  == null) break block151;
                                                                                    var53_24 = this;
                                                                                    var52_25 = var5_5;
                                                                                    v17 = ((Entities)var52_25).isNeutralMob((Entity)var53_24);
                                                                                    if (var4_3 != null) break block152;
                                                                                    if (!v17) break block151;
                                                                                    v17 = (Boolean)var1_1.booleanSetting_8.getValue();
                                                                                }
                                                                                return v17;
                                                                            }
                                                                            v10 /* !! */  = var1_1.booleanSetting_14;
                                                                        }
                                                                        if (var4_3 != null) break block153;
                                                                        if (v10 /* !! */  == null || !((Entities)(var56_27 = var5_5)).isPassiveMob((Entity)(var57_26 = this))) break block154;
                                                                        v18 /* !! */  = var1_1.booleanSetting_1;
                                                                        if (var4_3 != null) break block155;
                                                                        if (v18 /* !! */  == null) ** GOTO lbl-1000
                                                                        v19 = (Boolean)var1_1.booleanSetting_1.getValue();
                                                                        if (var4_3 != null) break block156;
                                                                        if (v19) {
                                                                            v19 = this instanceof TamableAnimal;
                                                                            if (var4_3 == null) {
                                                                                if (v19) {
                                                                                    var60_28 = var6_19 = (TamableAnimal)this;
                                                                                    v19 = var60_28.method_6181();
                                                                                    if (var4_3 == null) {
                                                                                        if (v19) {
                                                                                            return 3 >> 2;
                                                                                        } else {
                                                                                            ** GOTO lbl-1000
                                                                                        }
                                                                                    }
                                                                                } else lbl-1000:
                                                                                // 3 sources

                                                                                {
                                                                                    v19 = this instanceof AbstractHorse;
                                                                                }
                                                                            }
                                                                            if (var4_3 == null) {
                                                                                if (v19) {
                                                                                    var6_19 = (AbstractHorse)this;
                                                                                    var63_29 = var6_19;
                                                                                    v19 = var63_29.method_6727();
                                                                                    if (var4_3 == null) {
                                                                                        if (v19) {
                                                                                            return 3 >> 2;
                                                                                        } else {
                                                                                            ** GOTO lbl-1000
                                                                                        }
                                                                                    }
                                                                                } else lbl-1000:
                                                                                // 3 sources

                                                                                {
                                                                                    v19 = this instanceof OwnableEntity;
                                                                                }
                                                                            }
                                                                            if (var4_3 == null) {
                                                                                ** if (!v19) goto lbl-1000
lbl-1000:
                                                                                // 1 sources

                                                                                {
                                                                                    var6_19 = (OwnableEntity)this;
                                                                                    v18 /* !! */  = var6_19.method_66287();
                                                                                    if (var4_3 == null) {
                                                                                        if (v18 /* !! */  != null) {
                                                                                            return (boolean)(3 ^ 3);
                                                                                        } else {
                                                                                            ** GOTO lbl-1000
                                                                                        }
                                                                                    } else {
                                                                                        ** GOTO lbl270
                                                                                    }
lbl270:
                                                                                    // 2 sources

                                                                                    ** GOTO lbl274
                                                                                }
                                                                            } else {
                                                                                ** GOTO lbl272
                                                                            }
                                                                        }
                                                                        ** GOTO lbl-1000
lbl272:
                                                                        // 2 sources

                                                                        break block156;
lbl-1000:
                                                                        // 5 sources

                                                                        {
                                                                            v18 /* !! */  = var1_1.booleanSetting_14.getValue();
                                                                        }
                                                                    }
                                                                    v19 = (Boolean)v18 /* !! */ ;
                                                                }
                                                                return v19;
                                                            }
                                                            v10 /* !! */  = var1_1.booleanSetting_12;
                                                        }
                                                        if (var4_3 != null) break block157;
                                                        if (v10 /* !! */  == null) break block158;
                                                        var67_30 = this;
                                                        var66_31 = var5_5;
                                                        v20 = ((Entities)var66_31).isVehicleEntity((Entity)var67_30);
                                                        if (var4_3 != null) break block159;
                                                        if (!v20) break block158;
                                                        v20 = (Boolean)var1_1.booleanSetting_12.getValue();
                                                    }
                                                    return v20;
                                                }
                                                v10 /* !! */  = var1_1.booleanSetting_2;
                                            }
                                            if (var4_3 != null) break block160;
                                            if (v10 /* !! */  == null) break block161;
                                            v21 = this instanceof EndCrystal;
                                            if (var4_3 != null) break block162;
                                            if (!v21) break block161;
                                            v21 = (Boolean)var1_1.booleanSetting_2.getValue();
                                        }
                                        return v21;
                                    }
                                    v10 /* !! */  = var1_1.booleanSetting_3;
                                }
                                if (var4_3 != null) break block163;
                                if (v10 /* !! */  == null) break block164;
                                v22 = this instanceof ItemEntity;
                                if (var4_3 != null) break block165;
                                if (!v22) break block164;
                                v22 = (Boolean)var1_1.booleanSetting_3.getValue();
                            }
                            return v22;
                        }
                        v10 /* !! */  = var1_1.booleanSetting;
                    }
                    if (var4_3 != null) break block166;
                    if (v10 /* !! */  == null) break block167;
                    var71_32 = this;
                    var70_33 = var5_5;
                    v23 = ((Entities)var70_33).isProjectileEntity((Entity)var71_32);
                    if (var4_3 != null) break block168;
                    if (!v23) break block167;
                    v23 = (Boolean)var1_1.booleanSetting.getValue();
                }
                return v23;
            }
            v10 /* !! */  = var1_1.booleanSetting_15;
        }
        if (var4_3 != null) ** GOTO lbl332
        if (v10 /* !! */  != null) {
            v10 /* !! */  = var1_1.booleanSetting_15.getValue();
lbl332:
            // 2 sources

            v24 = (Boolean)v10 /* !! */ ;
            if (var4_3 == null) {
                if (v24) {
                    return 5 >> 2;
                } else {
                    ** GOTO lbl-1000
                }
            }
        } else lbl-1000:
        // 3 sources

        {
            v24 = false;
        }
        return v24;
    }

    public NullSetting calcNullSetting_2(boolean bl) {
        NullSetting nullSetting;
        long l = longValue ^ 0x382CFF659648L;
        int[] nArray = NullSetting.getIntArray_20();
        boolean bl2 = bl;
        NullSetting nullSetting2 = nullSetting = this;
        if (nArray == null) {
            if (nullSetting2.booleanSetting_3 != null) {
                nullSetting.getSubSettings().remove(nullSetting.booleanSetting_3);
            }
            long cfr_ignored_0 = 0x38BFCF4312F66913L ^ l;
            nullSetting.booleanSetting_3 = new BooleanSetting("Items", bl2);
            Setting[] settingArray = new Setting[4 ^ 5];
            settingArray[3 >> 2] = nullSetting.booleanSetting_3;
            nullSetting.addSubSettings(settingArray);
            nullSetting2 = nullSetting;
        }
        return nullSetting2;
    }

    public NullSetting() {
        long l = longValue ^ 0x7FAB355D0941L;
        long cfr_ignored_0 = 0x60BBF3F597A66426L ^ l;
        long cfr_ignored_1 = 0x3EBB7A83CFDE2DDFL ^ l;
        this("Targets", "Configure the entity types to target");
    }

    public NullSetting(String string, String object) {
        block0: {
            long l = longValue ^ 0x1D5FBE1261DAL;
            NullSetting nullSetting = object2;
            Object object2 = object;
            Object object3 = object = nullSetting;
            Object object4 = object;
            Object object5 = object;
            Object object6 = object;
            Object object7 = object;
            Object object8 = object;
            Object object9 = object;
            Object object10 = object;
            ((org.rusherhack.core.setting.NullSetting)object)(string, (String)object2);
            ((NullSetting)object).booleanSetting_6 = null;
            ((NullSetting)object10).booleanSetting_5 = null;
            ((NullSetting)object10).booleanSetting_4 = null;
            ((NullSetting)object9).booleanSetting_11 = null;
            ((NullSetting)object9).booleanSetting_13 = null;
            ((NullSetting)object8).booleanSetting_9 = null;
            ((NullSetting)object8).booleanSetting_10 = null;
            ((NullSetting)object7).booleanSetting_14 = null;
            ((NullSetting)object7).booleanSetting_1 = null;
            ((NullSetting)object6).booleanSetting_8 = null;
            ((NullSetting)object6).booleanSetting_12 = null;
            ((NullSetting)object5).booleanSetting_2 = null;
            ((NullSetting)object5).booleanSetting_3 = null;
            ((NullSetting)object4).booleanSetting = null;
            ((NullSetting)object4).booleanSetting_15 = null;
            ((NullSetting)object3).booleanSetting_7 = null;
            ((NullSetting)object3).boolValue = 5 >> 3;
            int[] nArray = NullSetting.getIntArray_20();
            if (Setting.isEnabled_2550()) break block0;
            NullSetting.setIntArray_20(new int[4]);
        }
    }

    public BooleanSetting getBooleanSetting() {
        long l = longValue ^ 0x536EB160A0CFL;
        return this.booleanSetting_10;
    }

    public NullSetting getNullSetting() {
        long l = longValue ^ 0x540331D35328L;
        int[] nArray = NullSetting.getIntArray_20();
        NullSetting nullSetting = this;
        if (nArray == null) {
            if (nullSetting.booleanSetting_5 != null) {
                this.booleanSetting_5.setValue((4 ^ 5) != 0);
            }
            nullSetting = this;
        }
        return nullSetting;
    }

    public NullSetting getNullSetting_2() {
        long l = longValue ^ 0x622550FE9519L;
        this.boolValue = 3 >> 1;
        return this;
    }

    public NullSetting calcNullSetting_3(boolean bl, boolean bl2) {
        NullSetting nullSetting;
        long l = longValue ^ 0x3A2ED9ED2CA5L;
        int[] nArray = NullSetting.getIntArray_20();
        boolean bl3 = bl;
        NullSetting nullSetting2 = nullSetting = this;
        if (nArray == null) {
            if (nullSetting2.booleanSetting_14 != null) {
                nullSetting.getSubSettings().remove(nullSetting.booleanSetting_14);
            }
            nullSetting2 = nullSetting;
        }
        long cfr_ignored_0 = 0x5B5766AAF789529L ^ l;
        nullSetting2.booleanSetting_14 = new BooleanSetting("Passives", bl3);
        if (nArray == null) {
            if (bl2) {
                BooleanSetting booleanSetting;
                long cfr_ignored_1 = 0x5806490B2A35C4C6L ^ l;
                nullSetting.booleanSetting_1 = booleanSetting = new BooleanSetting("IgnoreTamed", (3 & 5) != 0);
                Setting[] settingArray = new Setting[5 >> 2];
                settingArray[3 >> 2] = booleanSetting;
                nullSetting.booleanSetting_14.addSubSettings(settingArray);
            }
            Setting[] settingArray = new Setting[2 ^ 3];
            settingArray[3 >> 2] = nullSetting.booleanSetting_14;
            nullSetting.addSubSettings(settingArray);
        }
        return nullSetting;
    }

    public NullSetting calcNullSetting_4(boolean bl) {
        NullSetting nullSetting;
        long l = longValue ^ 0x32BFC4A2A0A0L;
        int[] nArray = NullSetting.getIntArray_20();
        boolean bl2 = bl;
        NullSetting nullSetting2 = nullSetting = this;
        if (nArray == null) {
            if (nullSetting2.booleanSetting_2 != null) {
                nullSetting.getSubSettings().remove(nullSetting.booleanSetting_2);
            }
            long cfr_ignored_0 = 0x5770069C94A27295L ^ l;
            nullSetting.booleanSetting_2 = new BooleanSetting("EndCrystals", bl2);
            Setting[] settingArray = new Setting[4 ^ 5];
            settingArray[5 >> 3] = nullSetting.booleanSetting_2;
            nullSetting.addSubSettings(settingArray);
            nullSetting2 = nullSetting;
        }
        return nullSetting2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isEnabled_1194() {
        long l = longValue ^ 0x2D1976019748L;
        int[] nArray = NullSetting.getIntArray_20();
        BooleanSetting booleanSetting = this.booleanSetting_11;
        if (nArray == null) {
            if (booleanSetting == null) return false;
            booleanSetting = this.booleanSetting_11;
        }
        boolean bl = booleanSetting.isHidden();
        if (nArray != null) return bl;
        if (bl) return false;
        bl = (Boolean)this.booleanSetting_11.getValue();
        if (nArray != null) return bl;
        if (!bl) return false;
        return (2 ^ 3) != 0;
    }

    public NullSetting calcNullSetting_5(boolean bl) {
        BooleanSetting booleanSetting;
        long l = longValue ^ 0x5ADBA308C78DL;
        int[] nArray = NullSetting.getIntArray_20();
        boolean bl2 = bl;
        NullSetting nullSetting = this;
        BooleanSetting booleanSetting2 = nullSetting.booleanSetting_7;
        if (nArray == null) {
            if (booleanSetting2 != null) {
                nullSetting.getSubSettings().remove(nullSetting.booleanSetting_7);
            }
            long cfr_ignored_0 = 0x1C930DA8B0ADBCFAL ^ l;
            booleanSetting2 = new BooleanSetting("IgnoreNamed", bl2);
        }
        nullSetting.booleanSetting_7 = booleanSetting = booleanSetting2;
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 & 4] = booleanSetting;
        nullSetting.addSubSettings(settingArray);
        return nullSetting;
    }

    public BooleanSetting getBooleanSetting_2() {
        long l = longValue ^ 0x64DD6FD64138L;
        return this.booleanSetting_6;
    }

    public NullSetting calcNullSetting_6(BooleanSupplier object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
        return (NullSetting)super.setVisibility((BooleanSupplier)object2);
    }

    public NullSetting calcNullSetting_7(boolean bl) {
        NullSetting nullSetting;
        long l = longValue ^ 0x38B2C2318A2DL;
        int[] nArray = NullSetting.getIntArray_20();
        boolean bl2 = bl;
        NullSetting nullSetting2 = nullSetting = this;
        if (nArray == null) {
            if (nullSetting2.booleanSetting_12 != null) {
                nullSetting.getSubSettings().remove(nullSetting.booleanSetting_12);
            }
            long cfr_ignored_0 = 0x498541685694EDDL ^ l;
            nullSetting.booleanSetting_12 = new BooleanSetting("Vehicles", bl2);
            Setting[] settingArray = new Setting[3 & 5];
            settingArray[3 & 4] = nullSetting.booleanSetting_12;
            nullSetting.addSubSettings(settingArray);
            nullSetting2 = nullSetting;
        }
        return nullSetting2;
    }

    public NullSetting calcNullSetting_8(Runnable runnable) {
        long l = longValue ^ 0x344BAFC557F9L;
        NullSetting nullSetting = this;
        Object object = this = nullSetting.getAllSubSettings().iterator();
        while (object.hasNext()) {
            ((Setting)this.next()).onChange(runnable);
            object = this;
        }
        return nullSetting;
    }

    public NullSetting calcNullSetting_9(boolean bl) {
        NullSetting nullSetting;
        long l = longValue ^ 0x6D6B1F2875F6L;
        int[] nArray = NullSetting.getIntArray_20();
        boolean bl2 = bl;
        NullSetting nullSetting2 = nullSetting = this;
        if (nArray == null) {
            if (nullSetting2.booleanSetting != null) {
                nullSetting.getSubSettings().remove(nullSetting.booleanSetting);
            }
            long cfr_ignored_0 = 0x3593ABE1E31F448CL ^ l;
            nullSetting.booleanSetting = new BooleanSetting("Projectiles", bl2);
            Setting[] settingArray = new Setting[3 >> 1];
            settingArray[5 >> 3] = nullSetting.booleanSetting;
            nullSetting.addSubSettings(settingArray);
            nullSetting2 = nullSetting;
        }
        return nullSetting2;
    }

    public NullSetting calcNullSetting_10(boolean bl) {
        NullSetting nullSetting;
        long l = longValue ^ 0x2C4D0C8B1B80L;
        int[] nArray = NullSetting.getIntArray_20();
        boolean bl2 = bl;
        NullSetting nullSetting2 = nullSetting = this;
        if (nArray == null) {
            if (nullSetting2.booleanSetting_8 != null) {
                nullSetting.getSubSettings().remove(nullSetting.booleanSetting_8);
            }
            long cfr_ignored_0 = 0x2FC9D3720469F0F3L ^ l;
            nullSetting.booleanSetting_8 = new BooleanSetting("Neutrals", bl2);
            Setting[] settingArray = new Setting[4 ^ 5];
            settingArray[3 & 4] = nullSetting.booleanSetting_8;
            nullSetting.addSubSettings(settingArray);
            nullSetting2 = nullSetting;
        }
        return nullSetting2;
    }

    public NullSetting calcNullSetting_11(boolean bl) {
        NullSetting nullSetting;
        long l = longValue ^ 0x743287406681L;
        int[] nArray = NullSetting.getIntArray_20();
        boolean bl2 = bl;
        NullSetting nullSetting2 = nullSetting = this;
        if (nArray == null) {
            if (nullSetting2.booleanSetting_15 != null) {
                nullSetting.getSubSettings().remove(nullSetting.booleanSetting_15);
            }
            long cfr_ignored_0 = 0x458C664425BA5982L ^ l;
            nullSetting.booleanSetting_15 = new BooleanSetting("Others", bl2);
            Setting[] settingArray = new Setting[5 >> 2];
            settingArray[3 >> 2] = nullSetting.booleanSetting_15;
            nullSetting.addSubSettings(settingArray);
            nullSetting2 = nullSetting;
        }
        return nullSetting2;
    }

    public NullSetting calcNullSetting_12(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        NullSetting nullSetting;
        long l = longValue ^ 0x74D8128288FAL;
        int[] nArray = NullSetting.getIntArray_20();
        boolean bl6 = bl;
        NullSetting nullSetting2 = nullSetting = this;
        if (nArray == null) {
            if (nullSetting2.booleanSetting_6 != null) {
                nullSetting.getSubSettings().remove(nullSetting.booleanSetting_6);
            }
            nullSetting2 = nullSetting;
        }
        long cfr_ignored_0 = 0x54056C021D414BF4L ^ l;
        nullSetting2.booleanSetting_6 = new BooleanSetting("Players", bl6);
        boolean bl7 = bl2;
        if (nArray == null) {
            if (bl7) {
                long cfr_ignored_1 = 0x7552D0D9330CBE16L ^ l;
                BooleanSetting booleanSetting = new BooleanSetting("Self", (2 & 5) != 0);
                Setting[] settingArray = new Setting[3 & 5];
                settingArray[5 >> 3] = booleanSetting;
                nullSetting.booleanSetting_6.addSubSettings(settingArray);
                nullSetting.booleanSetting_5 = booleanSetting;
            }
            bl7 = bl3;
        }
        if (nArray == null) {
            if (bl7) {
                long cfr_ignored_2 = 0x235B87654EC11781L ^ l;
                BooleanSetting booleanSetting = new BooleanSetting("FriendProtect", 5 >> 2);
                Setting[] settingArray = new Setting[3 & 5];
                settingArray[3 ^ 3] = booleanSetting;
                nullSetting.booleanSetting_6.addSubSettings(settingArray);
                nullSetting.booleanSetting_4 = booleanSetting;
            }
            bl7 = bl4;
        }
        if (nArray == null) {
            if (bl7) {
                long cfr_ignored_3 = 0x68DC4EF772865894L ^ l;
                BooleanSetting booleanSetting = new BooleanSetting("PrioritizeEnemies", (2 ^ 3) != 0);
                long cfr_ignored_4 = 0x7CF59629832B1ADL ^ l;
                BooleanSetting booleanSetting2 = new BooleanSetting("EnemiesOnly", 5 >> 3);
                Setting[] settingArray = new Setting[3 >> 1];
                settingArray[5 >> 3] = booleanSetting;
                nullSetting.booleanSetting_6.addSubSettings(settingArray);
                nullSetting.booleanSetting_11 = booleanSetting;
                Setting[] settingArray2 = new Setting[4 ^ 5];
                settingArray2[2 & 5] = booleanSetting2;
                nullSetting.booleanSetting_11.addSubSettings(settingArray2);
                nullSetting.booleanSetting_13 = booleanSetting2;
            }
            bl7 = bl5;
        }
        if (bl7) {
            long cfr_ignored_5 = 0x612E7E0875F29374L ^ l;
            BooleanSetting booleanSetting = new BooleanSetting("IgnoreCreative", 3 >> 1);
            Setting[] settingArray = new Setting[3 >> 1];
            settingArray[5 >> 3] = booleanSetting;
            nullSetting.booleanSetting_6.addSubSettings(settingArray);
            nullSetting.booleanSetting_9 = booleanSetting;
        }
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[5 >> 3] = nullSetting.booleanSetting_6;
        nullSetting.addSubSettings(settingArray);
        return nullSetting;
    }

    public static void setIntArray_20(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_20() {
        return listOfInt;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                NullSetting.longValue = VectorUtil.calcUtil3_2(3171385665638614348L, -4499582045033627814L, MethodHandles.lookup().lookupClass()).calcLong_10(46330185306968L);
                var9 = NullSetting.longValue ^ 23294246075495L;
                NullSetting.listOfObject = new Object[108];
                NullSetting.listOfString_2 = new String[108];
                NullSetting.doVoid_602();
                NullSetting.map = new HashMap<K, V>(13);
                NullSetting.setIntArray_20(null);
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
                var7_3 = new String[18];
                var5_4 = 0;
                var4_5 = "&\u00a8\u0099E\u00eb\t\u00d6\u00ae\u00e6\"I\u00e6\u00ac\u00b4wI\u0016P\u0084X\u00dc9\u0083\u0002 ,e\"\u00d6\u00d6\u00fb\u00c9(\u000e\u00a8\u0004\u008cf5j\u001b\u00ba\u00e20N\u009a=k\u009d\u00f16\u0092z\u00b6\u0007\u00ff\u00ec \u00eeao\u0099d\u00b5\u00ee\u0093SK\u00be|\n\u0097\u00caU{\u00b2,\td\u00838\u00e9Mv5Y\u00ba\u00a5\u00ad;@\u00ee\u00d1\u0082\u00cc:\u00e1\u00c0s\u00f7\u00bc\u007f5\u00ed\u00bb:\u00f5z\u00da\u00cc\u00892\u00d7\u00e5\u0089\u00b6\u00e4gy\u00f0g\u0013\u007f\u0017%\u0083X\u000b\u00e6EQ\u0081\u00c5\u0094\r\u00af&\u009d\u008c@\u00f1 p\u00cb\u00be\u00fa@\u00c7\u00f8\u00ef\u00ee\u00d1\u0095\u001f\u0083 -Q#\u00b6\u00bc\u0010\u001b\nQ:\u0019JrXM\u00dcq=x\u00b6\u0012uN\f\u00b1\u0012\u00a2\u0082E\u00f5Pz\u0010\u0012\u00f9\u0098\u0006\u00f0-\u00f3c\u00ad\u00105\u00f1f<\u00cb\u0092\u0018\u00ec\u00ef\u0084n\u0089\u0015J\u00ba\u00d6\u00bf \u00b9\u00f7\u009e/+\u00f2\u0001\u00ae\u00bb\u0099\u0012\u0084\u008f\u0010\u00f3v\u008bi\u0003\u0007\u00c0\u00c4Ns_>w\u00ba*{\u0010a\u00f6V_8\u00a7\u00f1\u00c1E=\u0083\u00032\u00ac\u00cf\u0099 \u00e4};\u00a5\u008e\u00af\u00dd\u00eb\u00a9\\r\u009a\u00a1u\u00f7\u00d00\u008a\f\u00fd\u009b%\u00ce\u0013\r)S8X\u000fb/ \u0092\u00d6f!\u00fbO\u00af,\u00afy>\u00ee\u00c5\u0099\u000b\u00e4\u000e:1\u00e5R6\u00e6\u0090\u00eb\u00b1\u00e6\u00c548\u008e\u0006\u0010\u00aa\u008d\u00d8\u0011\u001d\u00db\u00f5\u000e\u008a!\u00ac\u009e\\6Mh B\u0005Kt\u00b4[\u0012&\u000b2\u0087x\u00ea\u0081\u00abbl\u00a9R\u007fh\u009d\u00cc\u00cfP\u00f6\u0017\u000f\u0006\u0099\u0017\u00e8 \u009ci.\u00e0a\u00ff]\u00e1\u00ee\u00ea\u00a7\u0011\u000b\u00b4$\u0096v\u009c\u00c4\u0085\u00ecU\u0085\u00bc\u0091\u00b2\u00cb\u00b6\u00c3\u00a6\u00bav \u0090b\u00fa\u009b_\u001d\u00a7\u0004_\u00eb\u00afz\u00f7fk\u00bb<\u00f7\u009a\u00f1-\u0099;/\u00a9\u00f3h\u0011%v\u0087\u00c9\u0018\u0006\u00d8\u00ba\u00dd\u00d9\u00e5\u00f2\u00c7 \u00b7\u00f4\b\u0085\u000f\u00c0\u00d1\u0013\u0097D\u00d7\u00ce,Mj";
                var6_6 = "&\u00a8\u0099E\u00eb\t\u00d6\u00ae\u00e6\"I\u00e6\u00ac\u00b4wI\u0016P\u0084X\u00dc9\u0083\u0002 ,e\"\u00d6\u00d6\u00fb\u00c9(\u000e\u00a8\u0004\u008cf5j\u001b\u00ba\u00e20N\u009a=k\u009d\u00f16\u0092z\u00b6\u0007\u00ff\u00ec \u00eeao\u0099d\u00b5\u00ee\u0093SK\u00be|\n\u0097\u00caU{\u00b2,\td\u00838\u00e9Mv5Y\u00ba\u00a5\u00ad;@\u00ee\u00d1\u0082\u00cc:\u00e1\u00c0s\u00f7\u00bc\u007f5\u00ed\u00bb:\u00f5z\u00da\u00cc\u00892\u00d7\u00e5\u0089\u00b6\u00e4gy\u00f0g\u0013\u007f\u0017%\u0083X\u000b\u00e6EQ\u0081\u00c5\u0094\r\u00af&\u009d\u008c@\u00f1 p\u00cb\u00be\u00fa@\u00c7\u00f8\u00ef\u00ee\u00d1\u0095\u001f\u0083 -Q#\u00b6\u00bc\u0010\u001b\nQ:\u0019JrXM\u00dcq=x\u00b6\u0012uN\f\u00b1\u0012\u00a2\u0082E\u00f5Pz\u0010\u0012\u00f9\u0098\u0006\u00f0-\u00f3c\u00ad\u00105\u00f1f<\u00cb\u0092\u0018\u00ec\u00ef\u0084n\u0089\u0015J\u00ba\u00d6\u00bf \u00b9\u00f7\u009e/+\u00f2\u0001\u00ae\u00bb\u0099\u0012\u0084\u008f\u0010\u00f3v\u008bi\u0003\u0007\u00c0\u00c4Ns_>w\u00ba*{\u0010a\u00f6V_8\u00a7\u00f1\u00c1E=\u0083\u00032\u00ac\u00cf\u0099 \u00e4};\u00a5\u008e\u00af\u00dd\u00eb\u00a9\\r\u009a\u00a1u\u00f7\u00d00\u008a\f\u00fd\u009b%\u00ce\u0013\r)S8X\u000fb/ \u0092\u00d6f!\u00fbO\u00af,\u00afy>\u00ee\u00c5\u0099\u000b\u00e4\u000e:1\u00e5R6\u00e6\u0090\u00eb\u00b1\u00e6\u00c548\u008e\u0006\u0010\u00aa\u008d\u00d8\u0011\u001d\u00db\u00f5\u000e\u008a!\u00ac\u009e\\6Mh B\u0005Kt\u00b4[\u0012&\u000b2\u0087x\u00ea\u0081\u00abbl\u00a9R\u007fh\u009d\u00cc\u00cfP\u00f6\u0017\u000f\u0006\u0099\u0017\u00e8 \u009ci.\u00e0a\u00ff]\u00e1\u00ee\u00ea\u00a7\u0011\u000b\u00b4$\u0096v\u009c\u00c4\u0085\u00ecU\u0085\u00bc\u0091\u00b2\u00cb\u00b6\u00c3\u00a6\u00bav \u0090b\u00fa\u009b_\u001d\u00a7\u0004_\u00eb\u00afz\u00f7fk\u00bb<\u00f7\u009a\u00f1-\u0099;/\u00a9\u00f3h\u0011%v\u0087\u00c9\u0018\u0006\u00d8\u00ba\u00dd\u00d9\u00e5\u00f2\u00c7 \u00b7\u00f4\b\u0085\u000f\u00c0\u00d1\u0013\u0097D\u00d7\u00ce,Mj".length();
                var3_7 = 24;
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
                    var7_3[var5_4++] = NullSetting.calcString_496(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "=;\u00e7\u00acUg\u0007\u00f6\u00f1|\u00d8@2<c\u00acC\u008cu\u00a5\u00bf\u00b8\u0001\u001bv\u00da}\u00b7\fR\u00a0N\u00dd\t\u00e2\u009a\u008b\u001d3\u00c9\u0018\u00a3KW\u000e\u00b0\u00ce\"#\u00ebt\u00e2\u00ac\u00dd\u001e\u00ad\u00a7\u00ec\u00fc,\u0089\u00d5k\u0003)";
                    var6_6 = "=;\u00e7\u00acUg\u0007\u00f6\u00f1|\u00d8@2<c\u00acC\u008cu\u00a5\u00bf\u00b8\u0001\u001bv\u00da}\u00b7\fR\u00a0N\u00dd\t\u00e2\u009a\u008b\u001d3\u00c9\u0018\u00a3KW\u000e\u00b0\u00ce\"#\u00ebt\u00e2\u00ac\u00dd\u001e\u00ad\u00a7\u00ec\u00fc,\u0089\u00d5k\u0003)".length();
                    var3_7 = 40;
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
                    var7_3[var5_4++] = NullSetting.calcString_496(var8_9).intern();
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
        NullSetting.listOfString = var7_3;
        NullSetting.listOfString_1 = new String[18];
        NullSetting.listOfString[6] = ".\u00872\u009eQ\u00ed\u00e0{&\u00efH\u00e9ua@\n";
        NullSetting.listOfString[10] = "\u00b9\u00c6M\u00e0\u00e1\\\u0081sL\u00b2\u00a1\u009d\u00ea\u00c4\u00f6\u00f6";
        NullSetting.listOfString[11] = "\u00b6\u00a0\u00d9\u0087\u00a1\u00d6\u0098M";
        NullSetting.listOfString[13] = "\u00b9\u00bf\u00a9u\u00c4\t@3gs%\u0090\u00b2\u009c\u00bf:";
        NullSetting.listOfString[17] = "\u00b4\u0084\u0094\u00e9\u00d6\u009a\u00dc\u008f";
        NullSetting.listOfString_2[2] = "java/lang/Void";
        NullSetting.listOfString_2[7] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_275(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_496(byte[] byArray) {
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

    private static String calcString_497(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x22E9;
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
            NullSetting.listOfString_1[n2] = NullSetting.calcString_496(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_705(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NullSetting.calcString_497(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_793(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_711(long l, long l2) {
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
            case 0 -> 16;
            case 1 -> 54;
            case 2 -> 36;
            case 3 -> 28;
            case 4 -> 44;
            case 5 -> 41;
            case 6 -> 7;
            case 7 -> 52;
            case 8 -> 40;
            case 9 -> 46;
            case 10 -> 32;
            case 11 -> 26;
            case 12 -> 30;
            case 13 -> 62;
            case 14 -> 24;
            case 15 -> 50;
            case 16 -> 20;
            case 17 -> 14;
            case 18 -> 22;
            case 19 -> 19;
            case 20 -> 15;
            case 21 -> 25;
            case 22 -> 11;
            case 23 -> 53;
            case 24 -> 34;
            case 25 -> 48;
            case 26 -> 47;
            case 27 -> 0;
            case 28 -> 5;
            case 29 -> 8;
            case 30 -> 13;
            case 31 -> 59;
            case 32 -> 38;
            case 33 -> 63;
            case 34 -> 6;
            case 35 -> 55;
            case 36 -> 49;
            case 37 -> 27;
            case 38 -> 42;
            case 39 -> 56;
            case 40 -> 39;
            case 41 -> 23;
            case 42 -> 61;
            case 43 -> 2;
            case 44 -> 60;
            case 45 -> 9;
            case 46 -> 43;
            case 47 -> 12;
            case 48 -> 1;
            case 49 -> 35;
            case 50 -> 45;
            case 51 -> 57;
            case 52 -> 3;
            case 53 -> 33;
            case 54 -> 31;
            case 55 -> 18;
            case 56 -> 58;
            case 57 -> 51;
            case 58 -> 21;
            case 59 -> 17;
            case 60 -> 37;
            case 61 -> 10;
            case 62 -> 29;
            default -> 4;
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
        NullSetting.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_602() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "+kVy~G7qT%dS'r\u001f4c@!7B2xF-wVy_W0mX9k";
        objectArray[1] = "|;.eb\u0017U\u00022\u007f`KO\u0016\"|+ZH\u0005$9v\\S\u0003(yb\u0017t\u00125clW@L";
        objectArray[2] = Void.TYPE;
        NullSetting.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u0005<\u0014 #l\u0019&\u0016|9x\t%]m=p\u000f \u0007 8t\u001a\"]\u0386";
        objectArray[4] = ";uM\u00075?0z\\HH'#}U\u0001";
        objectArray[5] = "Y4\u0001gGlG<\u001b(%p@!";
        objectArray[6] = "^+j6nAU${y\u0002B[&y6.";
        objectArray[7] = Boolean.TYPE;
        NullSetting.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = "Rp=>\n\u0019Nj?b\u0010\r^its\u0014\u0005Xl.>\u0011\u0001Mnt\u0217";
        objectArray[9] = "0\t";
        objectArray[10] = "\u0010D\u000e\u0015DE\u0010D\u0019IHJ\n\u000f\u0019WH_\r~K\u000e\u0018";
        objectArray[11] = "Ed$\ru\u001fY~&Qo\u000bI}m@h\u0018O80Fs\u001eCx$\rE\u0005Ez&Bi9Ob7Ji\r";
        objectArray[12] = "8Eb=~\u001a3Jsr\u001f\u00148Aw(";
        objectArray[13] = "u0\u001aZ'<k8\u0000\u0015o<q2\u0018Rf'1\u0013\u0003Te,~??Ny9s8\tI";
        objectArray[14] = "#\u0001S\\rO(\u000eB\u0013\u000eV'\u000eD_0F";
        objectArray[15] = "ROS0Q\nNUQlK\u001e^V\u001a}O\u0016XS@0B\u000fT\u0013Aw\r\bTSPqTQ^RZjF\u0007I\u0013wqM\u000bXE@_@\u000bTRZ";
        objectArray[16] = "W:9!C>I2#n$?X).4\u00029";
        objectArray[17] = "\u001dk";
        objectArray[18] = "<\u000b\u0010]^Q \u0011\u0012\u0001DE0\u0012Y\u0010@M6\u0017\u0003]\u028a";
        objectArray[19] = "\u000f\u0010\u001e^\u001d8\u000f\u0010\t\u0002\u00117\u0015[\t\u001c\u0011\"\u0012*]DF";
        objectArray[20] = "C]X<W&C]O`[)Y\u0016O~[<^g\u001d \u0003x";
        objectArray[21] = "\u0006G\u001b`H\u000b\u001a]\u0019<R\u001f\n^R-V\u0017\f[\b`[\u000e\u0000\u001b.;I\u0016\fG4/Y\u0015(e5";
        objectArray[22] = "23_\nGp.)]V]d>*\u0016GYl8/L\nTu4oK]Fq8,\u0016a[q45QAF";
        objectArray[23] = "5\f^^\u001a\u001e5\fI\u0002\u0016\u0011/GI\u001c\u0016\u0004(6\u0019AG";
        objectArray[24] = "g!w\r@\u0014{;uQZ\u0000k8>@^\bm=d\rS\u0011a}cZA\u0015m>>j`\u0004d2dJ]\u000fE2~BU\u0004z";
        objectArray[25] = "4\u0019\u0013~484\u0019\u0004\"87.R\u0004<8\")#Vcih";
        objectArray[26] = "B!\u0010:?\u0007B!\u0007f3\bXj\u0007x3\u001d_\u001bU'`_";
        objectArray[27] = "+T/{:8+T8'671\u001f896\"6njcbf";
        objectArray[28] = "\u0013`\u0001!*J\u0013`\u0016}&E\t+\u0016c&P\u000eZG:q\u0012";
        objectArray[29] = "lw?e\u001frlw(9\u0013}v<('\u0013hqM}{@.";
        objectArray[30] = "0G_m}|0GH1qs*\fH/qf-}\u001as%-m";
        objectArray[31] = "@\u0019x^\u0006m@\u0019o\u0002\nbZRo\u001c\nw]#=DR2";
        objectArray[32] = "X^x1\u0000lDDzm\u001axTG1|\u001epRBk1\u0013i^\u0002Xs\u001d{V@l";
        objectArray[33] = "/p$\u001987z&oVQ\u0129D+%_8r:}(\u0001:\n";
        objectArray[34] = "R\u0006\u0002rY`W[\u001f\u001d_kWl\u0006wmjGK\u001a{Y|;\u000eE~K=C\t\u0006`F\u0007\u0002H\u0000{J}\\^Cb6";
        objectArray[35] = "L#\rOgYKuJ\n\u0003BM3\u0017\u0010op\u001d\u007fJK\u0003JK0I\rf\u001dJ2Nw";
        objectArray[36] = "\u001e#T\u0007\"=\u001a \\\f@.$'\u0019\u0018|/IvX\u001f.V\u001f!]]9;N`Z\u000f@";
        objectArray[37] = "3|RfTW6!O\tT]&\u0013BmF]Z}NcT\f<<\u0012cV0";
        objectArray[38] = "`WY\u001e\u001f2<FS\u0010}\u0136]\u001aX\u0018\u0014-#LUF\u0016U`WY\u001e\u001f2<FS\u0010}";
        objectArray[39] = "w\u0001:\u0013_N+\u00100\u001d=\u01c6J@1AF[/N1V\u0002)w\u0001:\u0013_N+\u00100\u001d=";
        objectArray[40] = "JeHlU\u0001\u0016tBb7\u01e7w%Gh\u000f\\\u0006l\u001a/Q";
        objectArray[41] = "6da\"\u0017#juk,u\u0080\u000b$n&M~zm3a\u0013";
        objectArray[42] = "Y\u0018`uji[AmwWhLnq1+s^LY+=\tZCcr-l\rBauW4\u0007\u0010u4)b\nNwL";
        objectArray[43] = "\u0013gk>NiN\u007f4mprHjio\u0019~qdi\u007f\u001d\u0018\u0012=5k\bfD0kip";
        objectArray[44] = "7\u000bG\u001c\tC1P\u0017\u0011t\u001cp\u0003\fD\b\u001avn\u001c\u0012\u0019\u00075T\u001a_O\u001f\f";
        objectArray[45] = "Sy:0\u0006ZP%)9cT_>7>\u000ff\f{g`c\f\u0002z>!\u001dZ\u000f$<Y";
        objectArray[46] = "n\u0017\u0007=Y;2\u0006\r3;\u04abSZ\u0006;R$-\f\u000beP\\n\u0017\u0007=Y;2\u0006\r3;";
        objectArray[47] = "\u001a^I\\Ka\u001f\u0003T3\u01c0\u0006N_\bZ\\x\u0018RVX$?\f\u0014VO^a\u001aWO3";
        objectArray[48] = "sUDTO>.CQ@4;|@\\UX\t/\f\f\r\u0004^,\f\u0004[L z\u0001ZY4";
        objectArray[49] = "MDV\u0013~\u0015\u0011U\\\u001d\u001c\u0170p\u0004Y\u0017$H\u0001M\u0004Pz";
        objectArray[50] = "~\u001c\u000e\u000ea\u0004{A\u0013a\u050fc*\u001dO\bv\u001d|\u0010\u0011\n\u000e";
        objectArray[51] = "\u001ehA 4(ByK.V\u04f1#%@&?7]sMx=O\u001ehA 4(ByK.V";
        objectArray[52] = "\n&\u0003\u0001\r\u0014V7\t\u000fo\u013f7kB\u000eQ\u0011P7S\u0004_s";
        objectArray[53] = "+_SW\u000b\u001awNYYi\u04d1\u0016\u001f\\SQGgV\u0001\u0014\u000f";
        objectArray[54] = "=39vQ\u001b3<:s4N3-:*X|`o`}\u000b+:>((\u000e\u001ankep4";
        objectArray[55] = "(Bt'P[-\u001fiHPQ=(p\"dQ=\u000fl.PGAHhy\u000eA\u007fN3)\u0003<";
        objectArray[56] = ")|64[Tum<:9\u0473\u0014<90\u0001\teudw_";
        objectArray[57] = "17J.l*m&@ \u000e\u021f\fzK(g5r,FveM";
        objectArray[58] = ".[\r\u0006P\b+\u0006\u0010i\u03e4ozZL\u0000G\u0011,W\u0012\u0002?";
        objectArray[59] = "rRZ\u001e7w/J\u0005M\tx'\\AONhN\u0005\f\u001a`~0S\u0001Db\u0006rRZ\u001e7w/J\u0005M\t";
        objectArray[60] = "E\u0015nK \u0017I[~Y@K,\\:P|\u001eA\r{W.g\u0017Z~\u00159\nF\u001byG@";
        objectArray[61] = "\u001165\u0017(*F77\u0010R*\u0011!*N>\u0018Amr\u0014RrLe#Q,$A;!)";
        objectArray[62] = "\"\u0013q\f90~\u0002{\u0002[\u01ba\u001fS~\bcmn\u001a#O=";
        objectArray[63] = "o\u0015Y\u0004\u000ePjHDk\u0006QMDI\r\u000eZ\u0006M\u001bR\u0019Q{\u001e\u0010\t\u001c7o\u0015Y\u0004\u000ePjHDk";
        objectArray[64] = "\u0010TKnq\u001f\u0016\u000f\u001bc\f[FT\u001d!a!\u001bT\u001000GZ\b\u00102\f\u001c\u001b\t\u0013'rJ\u0016W\u0011_";
        objectArray[65] = "\tv%\u0002\u0012bUg/\fp\u057946*\u0006H?E\u007fwA\u0016";
        objectArray[66] = "\bm\u0017W)?T|\u001dYK\u02715-\u0018SsbDdE\u0014-";
        objectArray[67] = "+W\u0004\u000bY3\"\u0011T\u0017%?$Q4\u0015_1/BoR\u0018)uT\u0002\u0003Y.'-";
        objectArray[68] = "G|Mf&N\u001bmGhD\u0456z<Bb|\u0013\u000bu\u001f%\"";
        objectArray[69] = "d'\u000b)\u0007886U8=.o*W)\\.rVXeAz46Z<Lx\t";
        objectArray[70] = "i\u000f>Ml\u00075\u001e4C\u000e\u0243T\u0014e\u00146\\7\u001d`\u0001?`m\u0000t\u0015r\u001a3\u00167\f\u000e";
        objectArray[71] = "l}|LdS;+\u007fL\u001d]b/ KJ\n<xx'q_yz Yv\t>?";
        objectArray[72] = "M[\u001e\u001a\r5\u0011J\u0014\u0014o\u032dp@ECWn\u0013I@V^R";
        objectArray[73] = "Uo2Z\u0007I\t~8Te\u0398hv8]\u001dH\u0015%3\u0006\u0018.Uo2Z\u0007I\t~8Te";
        objectArray[74] = ".*A\u0005:$,sL\u0007\u0007%;BG[e)+f\\Xj\t&f\\@vD-qB\u0002}!zp@\u0005\u0007yp\"TDy/}|V<";
        objectArray[75] = "\u00159\b$.j\u0017`\u0005&\u0013k\u0000I\u0013fok\u001fd1zy\n\u0016b\u000b#ioAc\t$\u00137K1\u001demaFo\u001f\u001d";
        objectArray[76] = "B\u0019\u0015.\u0013h\u0015\u0018\u0017)i`V\u000f\u0003t\u0012\r\u001f\u0017\u0000\u007fUk^K\u0000}i0\u001fJ\u0003h\u0017f\u0012\u0014\u0001\u0010";
        objectArray[77] = "Z\u001cdx\u0000=\\Q2`9a]Su\u0002\tbZL5dH>ZN\t";
        objectArray[78] = "\u0004{gp-9\u0004xb%\u0014h\u0010Ok,qxk908(p\u0006hq?z\tV25(lw\u0000?k*\u0014";
        objectArray[79] = "]:M~D}\u0001+Gp&q`uC)\u0016f\u0019,A\"_\u001a_u\u0015pZc\u0006w\u001e9&";
        objectArray[80] = "jA\u001e\u00109Hh\u0018\u0013\u0012\u0004I\u007f)\u000bR\u007fIz\u001c'Nn(i\u001a\u001d\u0017~M>\u001b\u001f\u0010\u0004\u00154I\u000bQzC9\u0017\t)";
        objectArray[81] = "\u001b7VGzX\u001d3\b]\u0015A\u0016)\r]ysAdP\u0002)$FeUSmZ\u0010h\u000bQ\u0015";
        objectArray[82] = "0rM[{TlcGU\u0019\u028e\r?L]pKsiA\u0003r30rM[{TlcGU\u0019";
        objectArray[83] = "r(J\u0012\u0016[.9@\u001ct\u0542OhE\u0016L\u0006>!\u0018Q\u0012";
        objectArray[84] = "}\u001e{w\u0003'*\u001fypy'}\td.\u0015\u0015)K5pEB-E< \u0001<{Hb\"y";
        objectArray[85] = "LT\u0001\u007fx8I\t\u001c\u0010v$e\u0004\u0014|z9%XH(~'[\u000eEv|_";
        objectArray[86] = "\u0015SYK]\u001eHEL_&\u001b\u001aFAJJ)J\u0006\u001e\u0012&\u001c\rQCQE\u0015K\u0001_-";
        objectArray[87] = "\u0017EH$\u0019\u0005\u0011\b\u001e< _\u0014\u0001c3PC}G\u0015fIG\u0003\u0011\u00188K?";
        objectArray[88] = "tNoV\bp(_eXj\u0257I\u000e`RR-8G=\u0015\f";
        objectArray[89] = "S~v\u000b{\u0011V#kd{\u001bF\u0006k\u0000O\u000bP\u0014b\u0018h\u0017\\ td/\u0013\u000b~rZ)H[s\u000f";
        objectArray[90] = "\u000fh496\u0010Sy>7T\u02ee2%5?=\u000fLs8a?w\u000fh496\u0010Sy>7T";
        objectArray[91] = "n\u0011I\u001e9H2\u0000C\u0010[\u0451S\\H\u00182W-\nEF0/n\u0011I\u001e9H2\u0000C\u0010[";
        objectArray[92] = "t\u001b\u0011C\"5(\n\u001bM@\u0482IV\u0010E)*7\u0000\u001d\u001b+Rt\u001b\u0011C\"5(\n\u001bM@";
        objectArray[93] = "N'\r'e\u0010\u00126\u0007)\u0007\u012asj\f!n\u000f\r<\u0001\u007flwN'\r'e\u0010\u00126\u0007)\u0007";
        objectArray[94] = "@%\u0018+\u0019_Ex\u0005D\rUUJ\b \u000bU)$\u0004.\u0019\u0004OeX.\u001b8\u0010k\u001a\"\nBN}Y;v";
        objectArray[95] = "nz\u000677;2k\f9U\u021aS:\t3mf\"sTt3";
        objectArray[96] = "?^r\u0001=lcO,\u0010\u0007x?S\u0015\u0010c~.N(\u001bB~4F \u0010}\u0017=V%L>'=U \u0019\u0007";
        objectArray[97] = "JA\u0000%\u0013]\u0016P\n+q\u03eaw\u0001\u000f!I\u0000\u0006HRf\u0017";
        objectArray[98] = "79?WW4k(5Y5\u0433\ny0S\ri{0m\u0014S";
        objectArray[99] = "\u001a\b\u001es`OBT\u001e=\f\u001a\u0012INj`(A\n\u00142\fBO\rGur\u0014BSE\r";
        objectArray[100] = "kR\u0002iT$i\u000b\u000fki%~<\u00130\b/a\u000f36\u0015%y\u0013~=\u0002;;\u0018\u001bj\u00039<bC`Q-}\u001c\u0015m\u000f/\u0005";
        objectArray[101] = ":_\u0015;,^fN\u001f5N\u04b1\u0007\u001f\u001a?v\u0003vVGx(";
        objectArray[102] = "\u0017pUX\u0018\u001fKa_Vz\u03bc*=T^\u0013\u0000TkY\u0000\u0011x\u00170\\\u000f\u0002\u0006A=\u0002\rzE\u001a8\r\u001e\u0004\u0013\u0017f\u000ffGH\u0012i\u001c\u0018\u0011ELkd[J@Cx\u001a\rG\u001eA\u0000Y\u0016KFHg\u0005\u0007AH*";
        objectArray[103] = "6NyP\u000erj_s^l\u02fc\u000b\u000evTT/zG+\u0013\n";
        objectArray[104] = "z\r^\u0010  &\u001cT\u001eB\u0084G@_\u0016+?9\u0016RH)";
        objectArray[105] = "c\u000b\tVSNc\b\f\u0003j\u001fw<\u0019\u0006\u0007\u0018`rXZ\u0013Bu\u001f\t\u001b\u0014\u0010\fOS_\u0003\u0006r\u0019^\u0001\u0001~";
        objectArray[106] = "\u0013`\u007fN\rC\u0004 |\u001c1_\u001d\u001dn\u0018\tQ\u000f}9N\nQ";
        Object[] objectArray2 = objectArray;
        objectArray[107] = "y\u0001\u0014IL\n%\u0010\u001eG.\u0389DL\u0015OG\u0015:\u001a\u0018\u0011EmyA\u001d\u001eV\u0013/LC\u001c.P4@\u001b\u0015I\f%J\u0015w";
    }

    private static Class calcClass_531(long l, long l2) {
        Class<?> clazz = null;
        int n = NullSetting.calcInt_711(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NullSetting.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1593(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1594(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1595(long l, long l2) {
        int n = NullSetting.calcInt_711(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = NullSetting.calcClass_531(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NullSetting.calcClass_531(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NullSetting.calcField_1593(clazz3, string2, clazz2)) != null) {
                    NullSetting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NullSetting.calcField_1594(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NullSetting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NullSetting.calcClass_531(875441187717674L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1593(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1594(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1595(long l, long l2) {
        int n = NullSetting.calcInt_711(l, l2);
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
                clazz3 = NullSetting.calcClass_531(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NullSetting.calcClass_531(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NullSetting.calcMethod_1593(clazz, string, clazz2, n2, classArray2)) != null) {
                        NullSetting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NullSetting.calcClass_531(875441187717674L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NullSetting.calcMethod_1594(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NullSetting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NullSetting.calcClass_531(875441187717674L, 0L);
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

    private static MethodHandle calcMethodHandle_531(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fb' || c == '\u00c5' || c == '\u00dd' || c == '\u00d6') {
                field = NullSetting.calcField_1595(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NullSetting.calcMethod_1595(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_706(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NullSetting.calcMethodHandle_531(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_794(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NullSetting.class, "calcObject_705", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NullSetting.class, "calcObject_706", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

