/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.common.collect.LinkedListMultimap;
import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentHolder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.EnchantmentTags;
import org.rusherhack.client.CipherUtil4;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.ArmorStandUtil2;
import org.rusherhack.client.impl.IKeyUtil;
import org.rusherhack.client.impl.Mode215;
import org.rusherhack.client.impl.Mode28_2;
import org.rusherhack.client.impl.Mode37;
import org.rusherhack.client.impl.NullSetting;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.StringBufferUtil4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Nametags
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final EnumSetting<Mode37> enumSetting;
    private final NumberSetting<Float> numberSetting;
    private final NumberSetting<Float> numberSetting_1;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final EnumSetting<Mode28_2> enumSetting_1;
    private final BooleanSetting booleanSetting_7;
    private final ColorSetting colorSetting;
    private final EnumSetting<Mode28_2> enumSetting_2;
    private final ChatFormatting[] listOfclass_124;
    private final NumberSetting<Float> numberSetting_2;
    private final BooleanSetting booleanSetting_8;
    private final BooleanSetting booleanSetting_9;
    private final BooleanSetting booleanSetting_10;
    private final ColorSetting colorSetting_1;
    private final BooleanSetting booleanSetting_11;
    private final NumberSetting<Float> numberSetting_3;
    private final BooleanSetting booleanSetting_12;
    private final EnumSetting<Mode215> enumSetting_3;
    private final ColorSetting colorSetting_2;
    private final EnumSetting<Mode28_2> enumSetting_4;
    private final ColorSetting colorSetting_3;
    private final NumberSetting<Float> numberSetting_4;
    private final BooleanSetting booleanSetting_13;
    private final NumberSetting<Float> numberSetting_5;
    private final BooleanSetting booleanSetting_14;
    private final BooleanSetting booleanSetting_15;
    private final BooleanSetting booleanSetting_16;
    private final NullSetting nullSetting;
    private final BooleanSetting booleanSetting_17;
    private final NumberSetting<Integer> numberSetting_6;
    private final BooleanSetting booleanSetting_18;
    private final BooleanSetting booleanSetting_19;
    private final BooleanSetting booleanSetting_20;
    private final BooleanSetting booleanSetting_21;
    private final NumberSetting<Double> numberSetting_7;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private void doclass_1297_1(Entity object, IRenderer2D iRenderer2D, IFontRenderer iFontRenderer, GuiGraphics class_3322) {
        block9: {
            boolean bl;
            double d;
            Object object2;
            block10: {
                Nametags nametags;
                String string;
                block8: {
                    boolean bl2;
                    block7: {
                        long l = longValue ^ 0x4026C0DF782AL;
                        Nametags nametags2 = object2;
                        object2 = object;
                        object = nametags2;
                        d = 0.0;
                        string = Search.getString();
                        bl2 = (Boolean)object.booleanSetting_21.getValue();
                        if (string == null) break block7;
                        if (bl2) {
                            double d2 = d;
                            IFontRenderer iFontRenderer2 = iFontRenderer;
                            IRenderer2D iRenderer2D2 = iRenderer2D;
                            Nametags nametags3 = object2;
                            Object object3 = object;
                            d += ((Nametags)object3).calcDouble_14((Entity)nametags3, iRenderer2D2, iFontRenderer2, d2);
                        }
                        nametags = object2;
                        if (string == null) break block8;
                        bl2 = nametags instanceof LivingEntity;
                    }
                    if (!bl2) break block9;
                    nametags = object2;
                }
                object2 = (LivingEntity)nametags;
                bl = (Boolean)object.booleanSetting_20.getValue();
                if (string != null) {
                    if (bl) {
                        double d3 = d;
                        GuiGraphics class_3323 = class_3322;
                        IFontRenderer iFontRenderer3 = iFontRenderer;
                        IRenderer2D iRenderer2D3 = iRenderer2D;
                        Nametags nametags4 = object2;
                        Object object4 = object;
                        d += ((Nametags)object4).calcDouble_13((LivingEntity)nametags4, iRenderer2D3, iFontRenderer3, class_3323, d3);
                    }
                    bl = (Boolean)object.booleanSetting_9.getValue();
                }
                if (string == null) break block10;
                if (!bl) break block9;
                Nametags nametags5 = object2;
                ItemStack class_17992 = ((LivingEntity)nametags5).method_6047();
                bl = class_17992.method_7960();
            }
            if (!bl) {
                iRenderer2D = class_3322.method_51448();
                float f = ((Float)object.numberSetting_3.getValue()).floatValue();
                IFontRenderer iFontRenderer4 = iFontRenderer;
                double d4 = iFontRenderer4.getFontHeight();
                Nametags nametags = object2;
                ItemStack class_17993 = ((LivingEntity)nametags).method_6047();
                object2 = class_17993.method_7964().getString();
                double d5 = iFontRenderer4.getStringWidth((String)object2);
                iRenderer2D.pushMatrix();
                iRenderer2D.translate(0.0f, (float)(-d));
                float f2 = f;
                iRenderer2D.scale(f2, f2);
                iFontRenderer.drawString((String)object2, -(d5 / 2.0), -d4, -1);
                iRenderer2D.popMatrix();
                d += d4 * (double)f + 1.0;
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private String[] calcStringArray_1(Entity var1_1) {
        block51: {
            block52: {
                block49: {
                    block50: {
                        block42: {
                            block43: {
                                block47: {
                                    block48: {
                                        block44: {
                                            block46: {
                                                block45: {
                                                    var2_2 = Nametags.longValue ^ 129745176454056L;
                                                    v0 = this;
                                                    this = var1_1 /* !! */ ;
                                                    var1_1 /* !! */  = v0;
                                                    var7_3 = ((Boolean)var1_1 /* !! */ .booleanSetting_14.getValue()).booleanValue();
                                                    var4_4 = Search.getString();
                                                    var6_5 = new ArrayList<Object>();
                                                    var14_6 = this;
                                                    var6_5.add(EntityUtils.getNameForEntity((Entity)var14_6));
                                                    var5_7 = new StringBuilder();
                                                    v1 = this instanceof Player;
                                                    if (var4_4 == null) break block42;
                                                    if (v1 == 0) break block43;
                                                    var17_8 = Globals.Minecraft;
                                                    var20_9 = var17_8.player;
                                                    var23_10 = this;
                                                    var27_11 = ((Entity)var23_10).method_5667();
                                                    var26_12 = var20_9.connection;
                                                    var8_13 = var26_12.method_2871(var27_11);
                                                    v1 = (int)((Boolean)var1_1 /* !! */ .booleanSetting_1.getValue()).booleanValue();
                                                    if (var4_4 == null) break block44;
                                                    if (v1 == 0) break block45;
                                                    v2 /* !! */  = var8_13;
                                                    if (var4_4 == null) break block46;
                                                    if (v2 /* !! */  != null) {
                                                        block0 : switch (StringBufferUtil4.CONST_1243[var8_13.method_2958().ordinal()]) {
                                                            default: {
                                                                throw new MatchException(null, null);
                                                            }
                                                            case 1: {
                                                                418245557320812715L ^ var2_2;
                                                                v3 = "<}O{";
lbl35:
                                                                // 2 sources

                                                                while (true) {
                                                                    if (false) {
                                                                        continue;
                                                                    }
                                                                    v4 = MathUtils.calcString_1248(v3);
                                                                    break block0;
                                                                    break;
                                                                }
                                                            }
                                                            case 2: {
                                                                1774684926889805264L ^ var2_2;
                                                                v4 = " [C]";
                                                                break;
                                                            }
                                                            case 3: {
                                                                3927553234275372883L ^ var2_2;
                                                                v4 = " [A]";
                                                                if (var4_4 != null) break;
                                                                ** continue;
                                                            }
                                                            case 4: {
                                                                3902047776940284263L ^ var2_2;
                                                                v4 = " [SP]";
                                                            }
                                                        }
                                                        var9_15 /* !! */  = v4;
                                                        var5_7.append((String)var9_15 /* !! */ );
                                                    }
                                                }
                                                v2 /* !! */  = var1_1 /* !! */ .booleanSetting_3.getValue();
                                            }
                                            v1 = (int)((Boolean)v2 /* !! */ ).booleanValue();
                                        }
                                        if (var4_4 == null) break block47;
                                        if (v1 == 0) break block48;
                                        v5 = var8_13;
                                        if (var4_4 == null) ** GOTO lbl72
                                        if (v5 != null) {
                                            v5 = var8_13;
lbl72:
                                            // 2 sources

                                            v6 = v5.method_2959();
                                        } else {
                                            v6 = -1;
                                        }
                                        var9_16 = v6;
                                        1319434568332796748L ^ var2_2;
                                        var5_7.append(" ").append(var9_16).append("ms");
                                    }
                                    v1 = (int)((Boolean)var1_1 /* !! */ .booleanSetting_15.getValue()).booleanValue();
                                }
                                if (var4_4 == null) break block42;
                                if (v1 == 0) break block43;
                                var31_17 = this;
                                var30_18 = CipherUtil4.CONST_4152;
                                v1 = var30_18.calcInt_1392((Entity)var31_17);
                                if (var4_4 == null) break block42;
                                if (v1 > 0) {
                                    var35_19 = this;
                                    var34_20 = CipherUtil4.CONST_4152;
                                    var5_7.append(" ").append(ChatFormatting.RED).append("-").append(var34_20.calcInt_1392((Entity)var35_19)).append(ChatFormatting.RESET);
                                }
                            }
                            v1 = ((Boolean)var1_1 /* !! */ .booleanSetting_10.getValue()).booleanValue();
                        }
                        if (var4_4 != null) {
                            if (v1 != 0) {
                                7826786564344085505L ^ var2_2;
                                var38_21 = this;
                                var5_7.append(" ID:").append(((Entity)var38_21).method_5628());
                            }
                            v1 = this instanceof LivingEntity;
                        }
                        if (var4_4 == null) break block49;
                        if (v1 == 0) break block50;
                        var8_13 = (LivingEntity)this;
                        v1 = (int)((Mode37)var1_1 /* !! */ .enumSetting.getValue()).equals((Object)Mode37.OFF);
                        if (var4_4 == null) break block49;
                        if (v1 == 0) {
                            var42_22 = var8_13;
                            var41_23 /* !! */  = var1_1 /* !! */ ;
                            var9_15 /* !! */  = ((Nametags)var41_23 /* !! */ ).calcclass_124(var42_22);
                            v7 = var5_7.append(" ").append(var9_15 /* !! */ );
                            if (var1_1 /* !! */ .enumSetting.getValue() == Mode37.HP) {
                                var45_24 = var8_13;
                                var48_25 = var8_13;
                                v8 = (int)(var45_24.method_6032() + var48_25.method_6067());
                            } else {
                                var51_26 = var8_13;
                                var54_27 = var8_13;
                                var57_28 = var8_13;
                                v8 = (int)((var51_26.method_6032() + var54_27.method_6067()) / var57_28.method_6063() * 100.0f) + "%";
                            }
                            v7.append(v8).append(ChatFormatting.RESET);
                        }
                    }
                    v1 = var5_7.toString().isBlank();
                }
                if (var4_4 != null) {
                    if (v1 == 0) {
                        var6_5.add(var5_7.toString().trim());
                    }
                    v1 = this instanceof AbstractHorse;
                }
                if (var4_4 == null) break block51;
                if (v1 == 0) break block52;
                v1 = (int)((Boolean)var1_1 /* !! */ .booleanSetting_18.getValue()).booleanValue();
                if (var4_4 == null) break block51;
                if (v1 != 0) {
                    block41: {
                        var61_29 = Attributes.MOVEMENT_SPEED;
                        var60_30 = (AbstractHorse)this;
                        var8_14 = ((LivingEntity)var60_30).method_45325(var61_29) * 43.05;
                        var10_31 = 0.0;
                        var65_32 = Attributes.JUMP_STRENGTH;
                        var64_33 = (AbstractHorse)this;
                        v9 = var12_34 = ((LivingEntity)var64_33).method_45325(var65_32);
                        while (v9 > 0.0) {
                            var10_31 += var12_34;
                            v9 = var12_34 = (var12_34 -= 0.08) * 0.98;
                            if (var4_4 != null) {
                                continue;
                            }
                            break block41;
                        }
                        v9 = MathUtils.round(var8_14, 2);
                    }
                    5229625888821170067L ^ var2_2;
                    var12_35 = "Speed: " + v9;
                    6125809865356893954L ^ var2_2;
                    var13_36 = "JumpHeight: " + MathUtils.round(var10_31, 2);
                    var6_5.add(var12_35 + " " + var13_36);
                }
            }
            v1 = var7_3;
        }
        if (var4_4 != null) {
            if (v1 != 0) {
                return var6_5.toArray(new String[3 & 4]);
            }
            v1 = 1;
        }
        v10 = new String[v1];
        v10[3 ^ 3] = String.join((CharSequence)" ", var6_5);
        return v10;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private double calcDouble_13(LivingEntity var1_1, IRenderer2D var2_2, IFontRenderer var3_3, GuiGraphics var4_4, double var5_5) {
        block38: {
            block37: {
                block36: {
                    var7_8 = Nametags.longValue ^ 71177014983619L;
                    v0 = this;
                    this = var1_1 /* !! */ ;
                    var1_1 /* !! */  = v0;
                    var2_2 = (Mode215)var1_1 /* !! */ .enumSetting_3.getValue();
                    var10_9 = ((Boolean)var1_1 /* !! */ .booleanSetting_6.getValue()).booleanValue();
                    var11_10 = var3_3.getFontHeight() * (double)((Float)var1_1 /* !! */ .numberSetting.getValue()).floatValue() + 1.0;
                    var13_11 = LinkedListMultimap.create();
                    var9_12 = Search.getString();
                    v1 = ((Boolean)var1_1 /* !! */ .booleanSetting_17.getValue()).booleanValue();
                    if (var9_12 != null) {
                        if (v1 != 0) {
                            var23_13 = this;
                            var14_14 = ((LivingEntity)var23_13).method_6047();
                            var28_18 = var14_14;
                            var27_19 = var13_11;
                            var26_20 /* !! */  = var1_1 /* !! */ ;
                            ((Nametags)var26_20 /* !! */ ).doLinkedListMultimap((LinkedListMultimap<ItemStack, String[]>)var27_19, var28_18);
                        }
                        v1 = ((Boolean)var1_1 /* !! */ .booleanSetting_16.getValue()).booleanValue();
                    }
                    if (var9_12 != null) {
                        if (v1 != 0) {
                            if (!((Boolean)var1_1 /* !! */ .booleanSetting_11.getValue()).booleanValue()) {
                                var31_21 = this;
                                v2 = PlayerUtils.getArmorStacks((LivingEntity)var31_21);
                            } else {
                                var34_22 = this;
                                v2 = Lists.reverse(PlayerUtils.getArmorStacks((LivingEntity)var34_22));
                            }
                            v3 = var14_14 = v2.iterator();
                            while (v3.hasNext()) {
                                var15_26 = (ItemStack)var14_14.next();
                                v3 = var14_14;
                                var39_25 = var15_26;
                                var38_24 = var13_11;
                                var37_23 /* !! */  = var1_1 /* !! */ ;
                                ((Nametags)var37_23 /* !! */ ).doLinkedListMultimap((LinkedListMultimap<ItemStack, String[]>)var38_24, var39_25);
                                if (var9_12 != null) {
                                    continue;
                                }
                                break;
                            }
                        } else {
                            v3 = var1_1 /* !! */ .booleanSetting_19.getValue();
                        }
                        v1 = ((Boolean)v3).booleanValue();
                    }
                    if (var9_12 != null) {
                        if (v1 != 0) {
                            var42_28 = this;
                            var14_14 = ((LivingEntity)var42_28).method_6079();
                            var47_29 = var14_14;
                            var46_30 = var13_11;
                            var45_31 /* !! */  = var1_1 /* !! */ ;
                            ((Nametags)var45_31 /* !! */ ).doLinkedListMultimap((LinkedListMultimap<ItemStack, String[]>)var46_30, var47_29);
                        }
                        v1 = 1;
                    }
                    var14_15 = v1;
                    for (Object this : var13_11.keySet()) {
                        var50_32 = this;
                        v4 = var50_32.method_7960();
                        while (v4 == 0) {
                            v4 = 3 & 4;
                            if (var9_12 == null) continue;
                            break block36;
                        }
                    }
                    v4 = var14_15;
                }
                if (v4 != 0) {
                    return 0.0;
                }
                var15_27 = 0;
                for (String[] var14_16 : var13_11.values()) {
                    v5 = (int)((double)var14_16.length * (var3_3.getFontHeight() * (double)((Float)var1_1 /* !! */ .numberSetting_2.getValue()).floatValue()));
                    if (var9_12 != null) {
                        if (var9_12 != null) {
                            if (v5 <= var15_27) continue;
                            v6 = var15_27 = var16_33;
                        }
                        if (var9_12 != null) continue;
                    }
                    break block37;
                }
                v5 = var2_2.equals((Object)Mode215.ON);
            }
            if (v5 != 0) {
                var15_27 -= 16;
            }
            this = var4_4.method_51448();
            7808525453304396740L ^ var7_8;
            var14_17 = 18 + Math.max(var15_27, 3 & 4);
            this.pushMatrix();
            3337118476660411735L ^ var7_8;
            this.translate(-((float)(var13_11.size() * 16) / 2.0f), (float)(-var5_5 - (double)var14_17));
            var16_34 = var13_11.entries().iterator();
            v7 = var16_34;
            block4: while (v7.hasNext()) {
                block42: {
                    block43: {
                        block41: {
                            block39: {
                                block40: {
                                    v8 = var16_34.next();
                                    block5: while (true) {
                                        var2_2 = (Map.Entry)v8;
                                        var13_11 = (ItemStack)var2_2.getKey();
                                        var53_48 = var13_11;
                                        v9 = (int)var53_48.method_7960();
                                        if (var9_12 == null) break block38;
                                        if (v9 != 0) {
                                            v7 = var16_34;
                                            this.translate(16.0f, 0.0f);
                                            continue block4;
                                        }
                                        v10 = var3_3;
                                        var59_52 = 3 & 4;
                                        var58_51 = 5 >> 3;
                                        var57_50 = var13_11;
                                        var56_49 = var4_4;
                                        var56_49.method_51427((ItemStack)var57_50, var58_51, var59_52);
                                        if (var9_12 == null) ** GOTO lbl126
                                        if (v10 instanceof IllegalStateExceptionUtil) {
                                            v10 = var3_3;
lbl126:
                                            // 2 sources

                                            var79_42 = var5_6 = (IllegalStateExceptionUtil)v10;
                                            v11 = var79_42.getclass_327();
                                            v12 = var13_11;
                                        } else {
                                            v11 = Globals.Minecraft.font;
                                            v12 = var13_11;
                                        }
                                        var66_37 = 3 ^ 3;
                                        var65_36 = 0;
                                        var64_35 = v12;
                                        var63_54 = v11;
                                        var62_53 = var4_4;
                                        var62_53.method_51431(var63_54, (ItemStack)var64_35, var65_36, var66_37);
                                        v13 = (Boolean)var1_1 /* !! */ .booleanSetting_8.getValue();
                                        if (var9_12 == null) break block39;
                                        if (!v13) break block40;
                                        8990289384653892866L ^ var7_8;
                                        var5_5 = var3_3.getStringWidth("max");
                                        var18_44 = 0.0;
                                        v14 = this;
                                        v14.pushMatrix();
                                        v14.translate(0.0f, ((Mode215)var1_1 /* !! */ .enumSetting_3.getValue()).equals((Object)Mode215.BELOW) != false ? 16.0f : 0.0f);
                                        this.scale(((Float)var1_1 /* !! */ .numberSetting_2.getValue()).floatValue(), ((Float)var1_1 /* !! */ .numberSetting_2.getValue()).floatValue());
                                        var2_2 = (String[])var2_2.getValue();
                                        var15_27 = ((String[])var2_2).length;
                                        v15 = 3 >> 2;
                                        while (v15 < var15_27) {
                                            var21_46 = var2_2[var20_45];
                                            v8 = var3_3;
                                            5989336192761658205L ^ var7_8;
                                            var22_47 = var21_46.equals("max");
                                            if (var9_12 == null) continue block5;
                                            if (var22_47 != 0) {
                                                v16 = var5_5 / 2.0;
                                                v17 = var18_44;
                                            } else {
                                                v16 = 0.0;
                                                v17 = var18_44;
                                            }
                                            v18 = var22_47;
                                            if (var9_12 != null) {
                                                v18 = v18 != 0 ? var1_1 /* !! */ .colorSetting_2.getValueRGB() : -1;
                                            }
                                            v8.drawString((String)var21_46, v16, v17, v18, true);
                                            var18_44 += var3_3.getFontHeight();
                                            v15 = ++var20_45;
                                        }
                                        break;
                                    }
                                    this.popMatrix();
                                }
                                var69_38 = var13_11;
                                v13 = ((ItemStack)var69_38).method_7963();
                            }
                            if (var9_12 == null) break block41;
                            if (!v13) break block42;
                            v19 /* !! */  = var1_1 /* !! */ ;
                            if (var9_12 == null) break block43;
                            v13 = (Boolean)v19 /* !! */ .booleanSetting_6.getValue();
                        }
                        if (!v13) break block42;
                        v19 /* !! */  = var1_1 /* !! */ ;
                    }
                    v20 = this;
                    this.pushMatrix();
                    v20.translate(8.0f, 0.0f);
                    v20.scale(((Float)v19 /* !! */ .numberSetting.getValue()).floatValue(), ((Float)var1_1 /* !! */ .numberSetting.getValue()).floatValue());
                    var72_39 = var13_11;
                    var5_7 = (int)(ItemUtils.getDurability((ItemStack)var72_39) * 100.0f);
                    var17_43 = var5_7 + "%";
                    v21 = var3_3;
                    v22 = -(v21.getStringWidth(var17_43) / 2.0);
                    v23 = -var11_10;
                    var75_40 = var13_11;
                    v24 = ((ItemStack)var75_40).method_31578();
                    if (var9_12 != null) {
                        if (v24 != 0) {
                            var78_41 = var13_11;
                            v24 = ((ItemStack)var78_41).method_31580();
                        } else {
                            4373550232324751397L ^ var7_8;
                            v24 = 65280;
                        }
                    }
                    v21.drawString(var17_43, v22, v23, v24, true);
                    this.popMatrix();
                }
                this.translate(16.0f, 0.0f);
                v7 = var16_34;
            }
            this.popMatrix();
            v9 = var10_9;
        }
        if (var9_12 != null) {
            if (v9 != 0) {
                var14_17 += (int)(var11_10 * (double)((Float)var1_1 /* !! */ .numberSetting.getValue()).floatValue() + 1.0);
            }
            v9 = var14_17;
        }
        return v9;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    private double calcDouble_14(Entity var1_1, IRenderer2D var2_2, IFontRenderer var3_3, double var4_4) {
        block37: {
            block36: {
                block35: {
                    block34: {
                        block33: {
                            block32: {
                                block31: {
                                    block29: {
                                        block30: {
                                            var6_5 = Nametags.longValue ^ 62300259419748L;
                                            var8_6 = Search.getString();
                                            v0 = this;
                                            this = var1_1 /* !! */ ;
                                            var1_1 /* !! */  = v0;
                                            v1 = this instanceof Player;
                                            if (var8_6 == null) break block30;
                                            if (v1 == 0) ** GOTO lbl-1000
                                            var25_7 = this;
                                            var24_8 = RusherHackAPI.getRelationManager();
                                            v1 = var24_8.isFriend((Entity)var25_7);
                                            if (var8_6 == null) break block30;
                                            if (v1 != 0) ** GOTO lbl-1000
                                            var29_9 = this;
                                            var28_10 = RusherHackAPI.getRelationManager();
                                            v1 = var28_10.isEnemy((Entity)var29_9);
                                            if (var8_6 != null) {
                                                ** if (v1 == 0) goto lbl-1000
                                            }
                                            break block30;
lbl-1000:
                                            // 2 sources

                                            {
                                                v1 = 1;
                                                ** GOTO lbl27
                                            }
lbl-1000:
                                            // 2 sources

                                            {
                                                v1 = 0;
                                            }
                                        }
                                        var9_11 = v1;
                                        var34_12 = Colors$ColorMode.STATIC;
                                        var33_13 = this;
                                        var32_14 = RusherHackAPI.colors();
                                        var10_15 = var32_14.getEntityColor((Entity)var33_13, var34_12).getRGB();
                                        var38_16 = this;
                                        var37_17 /* !! */  = var1_1 /* !! */ ;
                                        this = ((Nametags)var37_17 /* !! */ ).calcStringArray_1((Entity)var38_16);
                                        var11_18 = 0.0;
                                        var13_19 = this;
                                        var14_21 = this.length;
                                        v2 = var15_22 = 2 & 5;
                                        while (v2 < var14_21) {
                                            var16_24 = var13_19[var15_22];
                                            ++var15_22;
                                            var11_18 = Math.max(var11_18, var3_3.getStringWidth(var16_24));
                                            if (var8_6 != null) {
                                                v2 = var15_22;
                                                continue;
                                            }
                                            break block29;
                                        }
                                        var11_18 += 4.0;
                                    }
                                    var13_20 = 2.0 + (var3_3.getFontHeight() + 1.0) * (double)this.length;
                                    var15_23 = -var11_18 / 2.0;
                                    var4_4 -= var13_20;
                                    v3 = ((Boolean)var1_1 /* !! */ .booleanSetting_5.getValue()).booleanValue();
                                    if (var8_6 == null) break block31;
                                    if (v3 == 0) ** GOTO lbl122
                                    v3 = ((Mode28_2)var1_1 /* !! */ .enumSetting_1.getValue()).ordinal();
                                }
                                if (var8_6 == null) break block32;
                                switch (v3 ? 1 : 0) {
                                    default: {
                                        throw new MatchException(null, null);
                                    }
                                    case 0: {
                                        v3 = var1_1 /* !! */ .colorSetting_3.getValueRGB();
                                        v4 /* !! */  = var1_1 /* !! */ ;
                                        break block33;
                                    }
                                    case 1: {
                                        v3 = var10_15;
                                        v4 /* !! */  = var1_1 /* !! */ ;
                                        break block33;
                                    }
                                    case 2: {
                                        v3 = var9_11;
                                    }
                                }
                            }
                            if (var8_6 == null) ** GOTO lbl82
                            if (v3 != 0) {
                                v3 = var10_15;
                                v4 /* !! */  = var1_1 /* !! */ ;
                            } else {
                                v3 = var1_1 /* !! */ .colorSetting_3.getValueRGB();
lbl82:
                                // 2 sources

                                v4 /* !! */  = var1_1 /* !! */ ;
                            }
                        }
                        var17_25 = ColorUtils.transparency(v3, ((Float)v4 /* !! */ .numberSetting_5.getValue()).floatValue());
                        var18_26 = ((Boolean)var1_1 /* !! */ .booleanSetting_12.getValue()).booleanValue();
                        var19_27 = ((Float)var1_1 /* !! */ .numberSetting_4.getValue()).floatValue() / 2.0f;
                        v5 = ((Mode28_2)var1_1 /* !! */ .enumSetting_2.getValue()).ordinal();
                        if (var8_6 == null) break block34;
                        switch (v5) {
                            default: {
                                throw new MatchException(null, null);
                            }
                            case 0: {
                                v5 = var1_1 /* !! */ .colorSetting_1.getValueRGB();
                                v6 /* !! */  = var1_1 /* !! */ ;
                                break block35;
                            }
                            case 1: {
                                v5 = var10_15;
                                v6 /* !! */  = var1_1 /* !! */ ;
                                break block35;
                            }
                            case 2: {
                                v5 = var9_11;
                            }
                        }
                    }
                    if (var8_6 == null) ** GOTO lbl110
                    if (v5 != 0) {
                        v5 = var10_15;
                        v6 /* !! */  = var1_1 /* !! */ ;
                    } else {
                        v5 = var1_1 /* !! */ .colorSetting_1.getValueRGB();
lbl110:
                        // 2 sources

                        v6 /* !! */  = var1_1 /* !! */ ;
                    }
                }
                var20_29 = ColorUtils.transparency(v5, ((Float)v6 /* !! */ .numberSetting_1.getValue()).floatValue());
                v7 = ((Boolean)var1_1 /* !! */ .booleanSetting.getValue()).booleanValue();
                if (var8_6 == null) ** GOTO lbl117
                if (v7 != 0) {
                    v7 = (Integer)var1_1 /* !! */ .numberSetting_6.getValue();
lbl117:
                    // 2 sources

                    var21_31 = v7;
                    v8 /* !! */  = var1_1 /* !! */ ;
                    var2_2.drawRoundedRectangle(var15_23, var4_4, var11_18, var13_20, var21_31, var19_27, var17_25, var20_29);
                } else {
                    var2_2.drawRectangle(var15_23, var4_4, var11_18, var13_20, var19_27, var17_25, var20_29);
lbl122:
                    // 2 sources

                    v8 /* !! */  = var1_1 /* !! */ ;
                }
                v9 = ((Mode28_2)v8 /* !! */ .enumSetting_4.getValue()).ordinal();
                if (var8_6 == null) break block36;
                switch (v9) {
                    default: {
                        throw new MatchException(null, null);
                    }
                    case 0: {
                        v9 = var1_1 /* !! */ .colorSetting.getValueRGB();
                        break block37;
                    }
                    case 1: {
                        v9 = var10_15;
                        break block37;
                    }
                    case 2: {
                        v9 = var9_11;
                    }
                }
            }
            if (var8_6 != null) {
                v9 = v9 != 0 ? var10_15 : var1_1 /* !! */ .colorSetting.getValueRGB();
            }
        }
        var17_25 = v9;
        v10 = var18_26 = 3 ^ 3;
        while (v10 < this.length) {
            var19_28 = this[var18_26];
            var20_30 = var15_23 + var11_18 / 2.0 - var3_3.getStringWidth(var19_28) / 2.0;
            var22_32 = var4_4 + (double)var18_26 * (var3_3.getFontHeight() + 1.0) + 2.0;
            ++var18_26;
            v11 = var3_3.drawString(var19_28, var20_30, var22_32, var17_25);
            if (var8_6 == null) return v11;
            v10 = var18_26;
        }
        v11 = var13_20;
        return v11;
    }

    @Subscribe
    private void setEventRenderEntityNametag(EventRenderEntity$Nametag eventRenderEntity$Nametag) {
        block1: {
            long l = longValue ^ 0x26F45268EAF3L;
            Nametags nametags = nametags2;
            if (!((Boolean)nametags.booleanSetting_21.getValue()).booleanValue()) {
                return;
            }
            NullSetting nullSetting = nametags.nullSetting;
            EventRenderEntity$Nametag eventRenderEntity$Nametag2 = eventRenderEntity$Nametag;
            Nametags nametags2 = eventRenderEntity$Nametag2.getEntity();
            Nametags nametags3 = nametags2;
            if (!nullSetting.calcBool_43((Entity)nametags3)) break block1;
            eventRenderEntity$Nametag.setCancelled((3 & 5) != 0);
        }
    }

    private ChatFormatting calcclass_124(LivingEntity object) {
        ChatFormatting V1483;
        block3: {
            int n;
            long l = longValue ^ 0x38750873E7D4L;
            ChatFormatting[] class_124Array = class_124Array2;
            ChatFormatting[] class_124Array2 = object;
            object = class_124Array;
            ChatFormatting[] class_124Array3 = class_124Array2;
            ChatFormatting[] class_124Array4 = class_124Array2;
            double d = ((LivingEntity)class_124Array3).method_6032() + ((LivingEntity)class_124Array4).method_6067();
            ChatFormatting[] class_124Array5 = class_124Array2;
            double d2 = ((LivingEntity)class_124Array5).method_6063() / (float)object.listOfclass_124.length;
            String string = Search.getString();
            ChatFormatting[] class_124Array6 = class_124Array2;
            double d3 = ((LivingEntity)class_124Array6).method_6063();
            class_124Array2 = object.listOfclass_124;
            int n2 = object.listOfclass_124.length;
            int n3 = n = 3 & 4;
            while (n3 < n2) {
                V1483 = class_124Array2[n];
                if (string != null) {
                    ChatFormatting V1510 = V1483;
                    n3 = d == d3 ? 0 : (d > d3 ? 1 : -1);
                    if (string == null) continue;
                    if (n3 >= 0) {
                        return V1510;
                    }
                    d3 -= d2;
                    n3 = ++n;
                    continue;
                }
                break block3;
            }
            V1483 = ChatFormatting.DARK_RED;
        }
        return V1483;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventRender2D(EventRender2D var1_1) {
        var2_2 = Nametags.longValue ^ 44074475996988L;
        var10_3 = this;
        var11_4 = var1_1.getGraphics();
        var6_5 = var11_4.method_51448();
        var4_6 = Search.getString();
        var7_7 = RusherHackAPI.getRenderer3D();
        var8_8 = RusherHackAPI.getRenderer2D();
        var9_9 = (Boolean)var10_3.booleanSetting_2.getValue() != false ? RusherHackAPI.fonts().getCustomFontRenderer() : RusherHackAPI.fonts().getVanillaFontRenderer();
        v0 = this = Lists.reverse(WorldUtils.getEntitiesSorted()).iterator();
        while (v0.hasNext()) {
            var16_14 = var10_3.nullSetting;
            var5_10 = (Entity)this.next();
            var17_15 = var5_10;
            if (!var16_14.calcBool_43(var17_15)) {
                v0 = this;
                continue;
            }
            var21_17 = var1_1.getPartialTicks();
            var20_16 = var5_10;
            var24_18 = var5_10;
            var12_11 = EntityUtils.interpolateEntityVec(var20_16, var21_17).method_1031(0.0, (double)var24_18.method_17682() + 0.5, 0.0);
            var13_12 = var7_7.projectToScreen(var12_11);
            if (var13_12 == null) {
                v0 = this;
                continue;
            }
            var14_13 = Globals.Minecraft.gameRenderer.method_19418().method_71156().method_1022(var12_11);
            v1 = (Double)var10_3.numberSetting_7.getValue() / 1.5;
            v2 /* !! */  = (Boolean)var10_3.booleanSetting_7.getValue();
            if (var4_6 == null) ** GOTO lbl31
            if (v2 /* !! */ .booleanValue()) {
                v2 /* !! */  = var10_3.numberSetting_7.getValue();
lbl31:
                // 2 sources

                v3 = (Double)v2 /* !! */  / 1.5 * (8.0 / var14_13);
            } else {
                v3 = 0.0;
            }
            var14_13 = Math.max(v1, v3) * (double)IKeyUtil.iKeyUtil.getFloat_29();
            v0 = this;
            var8_8.begin(var11_4, var9_9);
            var6_5.pushMatrix();
            v4 = var13_12;
            var6_5.translate(v4.x, v4.y);
            var6_5.scale((float)var14_13, (float)var14_13);
            var31_23 = var11_4;
            var30_22 = var9_9;
            var29_21 = var8_8;
            var28_20 = var5_10;
            var27_19 = var10_3;
            var27_19.doclass_1297_1(var28_20, var29_21, var30_22, var31_23);
            var6_5.popMatrix();
            var8_8.end();
        }
    }

    public static int calcInt_1283(ItemStack class_17992) {
        long l = longValue ^ 0x487EAECBCDB4L;
        String string = Search.getString();
        ItemStack class_17993 = class_17992;
        int n = class_17993.method_31578();
        if (string != null) {
            if (n != 0) {
                ItemStack class_17994 = class_17992;
                long cfr_ignored_0 = 0x20AEB33A6F4F9851L ^ l;
                return class_17994.method_31580() | 0xFF000000;
            }
            long cfr_ignored_1 = 0x33A840CEF5040F0DL ^ l;
            n = -16711936;
        }
        return n;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doLinkedListMultimap(LinkedListMultimap<ItemStack, String[]> var1_1, ItemStack var2_2) {
        block21: {
            block23: {
                block22: {
                    var3_3 = Nametags.longValue ^ 51806407949181L;
                    var5_4 = Search.getString();
                    var6_5 = this;
                    v0 = (Boolean)var6_5.booleanSetting_8.getValue();
                    if (var5_4 == null) break block22;
                    if (v0) break block23;
                    v0 = var1_1.put((Object)var2_2, (Object)new String[3 ^ 3]);
                }
                return;
            }
            var12_6 = var2_2;
            var11_7 = var12_6.method_58657();
            var7_9 = new ArrayList<Object2IntMap.Entry>();
            var8_10 = 3 >> 2;
            var15_11 = var11_7;
            var11_7 = var15_11.method_57539().iterator();
            v1 /* !! */  = var11_7;
            while (v1 /* !! */ .hasNext()) {
                block27: {
                    block34: {
                        block35: {
                            block32: {
                                block33: {
                                    block30: {
                                        block31: {
                                            block28: {
                                                block29: {
                                                    block25: {
                                                        block26: {
                                                            block24: {
                                                                var9_12 /* !! */  = (Object2IntMap.Entry)var11_7.next();
                                                                var10_14 = (Holder)var9_12 /* !! */ .getKey();
                                                                this = (Enchantment)var10_14.value();
                                                                var9_13 = var9_12 /* !! */ .getIntValue();
                                                                v2 = (int)((Boolean)var6_5.booleanSetting_4.getValue()).booleanValue();
                                                                if (var5_4 == null) break block21;
                                                                if (var5_4 == null) break block24;
                                                                if (v2 == 0) ** GOTO lbl121
                                                                v3 = (int)var10_14.method_40225(Enchantments.PROTECTION);
                                                            }
                                                            if (var5_4 == null) break block25;
                                                            if (v3 == false) break block26;
                                                            v3 = var9_13;
                                                            if (var5_4 == null) break block25;
                                                            var18_15 = this;
                                                            if (v3 != ((Enchantment)var18_15).method_8183()) break block26;
                                                            var21_16 = var2_2;
                                                            v3 = (int)ItemUtils.isArmor(var21_16);
                                                            if (var5_4 == null) break block25;
                                                            if (v3 == 0) break block26;
                                                            v4 = this;
                                                            ++var8_10;
                                                            break block27;
                                                        }
                                                        v3 = (int)var10_14.method_40225(Enchantments.BLAST_PROTECTION);
                                                    }
                                                    if (var5_4 == null) break block28;
                                                    if (v3 == 0) break block29;
                                                    v3 = var9_13;
                                                    if (var5_4 == null) break block28;
                                                    var24_17 = this;
                                                    if (v3 != ((Enchantment)var24_17).method_8183()) break block29;
                                                    var27_18 = var2_2;
                                                    v3 = (int)ItemUtils.isArmor(var27_18);
                                                    if (var5_4 == null) break block28;
                                                    if (v3 == 0) break block29;
                                                    var31_20 = DataComponents.EQUIPPABLE;
                                                    var30_19 = var2_2;
                                                    v3 = (int)((DataComponentHolder)var30_19).method_57826(var31_20);
                                                    if (var5_4 == null) break block28;
                                                    if (v3 == 0 || (var38_23 = (Equippable)((DataComponentHolder)(var34_21 = var2_2)).method_58694(var35_22 = DataComponents.EQUIPPABLE)).slot() != EquipmentSlot.LEGS) break block29;
                                                    v4 = this;
                                                    ++var8_10;
                                                    break block27;
                                                }
                                                v3 = (int)var10_14.method_40225(Enchantments.SHARPNESS);
                                            }
                                            if (var5_4 == null) break block30;
                                            if (v3 == 0) break block31;
                                            v3 = var9_13;
                                            if (var5_4 == null) break block30;
                                            var41_24 = this;
                                            if (v3 != ((Enchantment)var41_24).method_8183()) break block31;
                                            v4 = this;
                                            ++var8_10;
                                            break block27;
                                        }
                                        v3 = (int)var10_14.method_40225(Enchantments.EFFICIENCY);
                                    }
                                    if (var5_4 == null) break block32;
                                    if (v3 == 0) break block33;
                                    v3 = var9_13;
                                    if (var5_4 == null) break block32;
                                    var44_25 = this;
                                    if (v3 != ((Enchantment)var44_25).method_8183()) break block33;
                                    v4 = this;
                                    ++var8_10;
                                    break block27;
                                }
                                v3 = (int)var10_14.method_40225(Enchantments.UNBREAKING);
                            }
                            if (var5_4 == null) break block34;
                            if (v3 == 0) break block35;
                            v3 = var9_13;
                            if (var5_4 == null) break block34;
                            var47_26 = this;
                            if (v3 != ((Enchantment)var47_26).method_8183()) break block35;
                            v4 = this;
                            ++var8_10;
                            break block27;
                        }
                        v3 = (int)var10_14.method_40225(Enchantments.PUNCH);
                    }
                    if (var5_4 == null) ** GOTO lbl119
                    if (v3 == 0) ** GOTO lbl-1000
                    v3 = var9_13;
                    if (var5_4 != null) {
                        var50_27 = this;
                        ** if (v3 != ((Enchantment)var50_27).method_8183()) goto lbl-1000
lbl-1000:
                        // 1 sources

                        {
                            v4 = this;
                            ++var8_10;
                            ** GOTO lbl122
                        }
                    }
                    ** GOTO lbl119
lbl-1000:
                    // 2 sources

                    {
                        v3 = (int)var10_14.method_40225(Enchantments.MENDING);
lbl119:
                        // 3 sources

                        if (v3 != 0) {
                            ++var8_10;
                        }
lbl121:
                        // 4 sources

                        v4 = this;
                    }
                }
                var53_28 = v4;
                var9_12 /* !! */  = ((Enchantment)var53_28).description().method_10858(2).toLowerCase() + var9_13;
                var7_9.add((Object2IntMap.Entry)(var10_14.method_40220(EnchantmentTags.CURSE) != false ? String.valueOf(ChatFormatting.DARK_RED) + (String)var9_12 /* !! */  : var9_12 /* !! */ ));
                v1 /* !! */  = var11_7;
            }
            v2 = ((Boolean)var6_5.booleanSetting_4.getValue()).booleanValue();
        }
        if (var5_4 == null) ** GOTO lbl156
        if (v2 == 0) ** GOTO lbl-1000
        var56_29 = var2_2;
        v2 = (int)ItemUtils.isElytra(var56_29);
        if (var5_4 != null) {
            ** if (v2 == 0) goto lbl-1000
lbl-1000:
            // 1 sources

            {
                v2 = var8_10;
                v5 = 2;
                if (var5_4 != null) {
                    if (v2 >= v5) {
                        v2 = 2 ^ 3;
                    } else {
                        v2 = 0;
                        v5 = 1;
                    }
                } else {
                    ** GOTO lbl153
                }
lbl153:
                // 3 sources

                ** GOTO lbl169
            }
        }
        ** GOTO lbl156
lbl-1000:
        // 2 sources

        {
            v2 = var8_10;
lbl156:
            // 3 sources

            v6 = 3;
            if (var5_4 != null) {
                if (v2 >= v6) {
                    v2 = 3 & 5;
                } else {
                    v2 = 0;
                    v6 = 1;
                }
            }
        }
lbl169:
        // 6 sources

        v7 = var11_8 = v2;
        if (var5_4 != null) {
            v8 = var1_1;
            if (v7 != 0) {
                v9 = new String[2 ^ 3];
                478847297684149789L ^ var3_3;
                v9[3 >> 2] = "max";
                v8.put((Object)var2_2, (Object)v9);
                return;
            }
            v7 = (int)v8.put((Object)var2_2, (Object)var7_9.toArray(new String[3 >> 2]));
        }
    }

    public Nametags() {
        long l = longValue ^ 0x21409DE77F84L;
        long cfr_ignored_1 = 0xE43AAB8A052EE27L ^ l;
        cfr_ignored_1 = 0x43CD893042F8B0D3L ^ l;
        super("Nametags", "Renders nametags above entities", ModuleCategory.RENDER);
        Nametags nametags = this;
        long cfr_ignored_2 = 0x292CE4327F69E271L ^ l;
        this.numberSetting_7 = new NumberSetting<Double>("Scale", 1.5, 0.5, 10.0).incremental(0.1);
        Nametags nametags2 = this;
        long cfr_ignored_4 = 0x5287320F39E2C22AL ^ l;
        cfr_ignored_4 = 0x4F500B1E8031C041L ^ l;
        nametags.booleanSetting_7 = new BooleanSetting("DistanceScaling", "Scale larger when you move closer to the entity", 5 >> 2);
        Nametags nametags3 = this;
        long cfr_ignored_5 = 0x7DD6230E18ABA64DL ^ l;
        this.booleanSetting_2 = new BooleanSetting("CustomFont", 3 >> 1);
        Nametags nametags4 = this;
        long cfr_ignored_6 = 0xD08DCD753E031DEL ^ l;
        this.booleanSetting_14 = new BooleanSetting("MultiLine", (3 & 4) != 0);
        Nametags nametags5 = this;
        long cfr_ignored_7 = 0x7B9B0BDEB68B2358L ^ l;
        this.booleanSetting_21 = new BooleanSetting("Nameplate", 3 >> 1);
        Nametags nametags6 = this;
        long cfr_ignored_8 = 0x1DE99520CF56E83DL ^ l;
        this.booleanSetting_5 = new BooleanSetting("Background", (4 ^ 5) != 0);
        Nametags nametags7 = this;
        long cfr_ignored_9 = 0x62ED278A2A2360EFL ^ l;
        this.booleanSetting = new BooleanSetting("Rounded", (2 & 5) != 0);
        Nametags nametags8 = this;
        long cfr_ignored_11 = 0x25F4DDE78C92051FL ^ l;
        cfr_ignored_11 = 0xC542DA24892E63DL ^ l;
        this.numberSetting_6 = new NumberSetting<Integer>("Radius", 3, 3 ^ 3, 10);
        Nametags nametags9 = this;
        long cfr_ignored_12 = 0x6BE5E533304FE81DL ^ l;
        this.enumSetting_1 = new EnumSetting<Mode28_2>("ColorMode", Mode28_2.STATIC);
        Nametags nametags10 = this;
        long cfr_ignored_14 = 0x5A5CFED28931418BL ^ l;
        cfr_ignored_14 = 0x6089455C8F1AA526L ^ l;
        this.colorSetting_3 = new ColorSetting("Color", ColorUtils.transparency(Color.BLACK, 100)).setVisibility(() -> {
            long l = longValue ^ 0x3BB843664F21L;
            String string = Search.getString();
            boolean bl = ((Mode28_2)((Object)((Object)((Object)this.enumSetting_1.getValue())))).equals((Object)Mode28_2.DYNAMIC);
            if (string != null) {
                if (!bl) {
                    return 3 >> 1;
                }
                bl = false;
            }
            return bl;
        });
        Nametags nametags12 = this;
        nametags12 = this;
        long cfr_ignored_15 = 0x77436E58ADED0AF7L ^ l;
        nametags12.numberSetting_5 = new NumberSetting<Float>("Alpha", Float.valueOf(0.4f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.01f);
        Nametags nametags13 = this;
        long cfr_ignored_16 = 0x209360CE58A24A51L ^ l;
        nametags11.booleanSetting_12 = new BooleanSetting("Outline", (3 & 5) != 0);
        Nametags nametags14 = this;
        long cfr_ignored_17 = 0x28EC9A9F4B612987L ^ l;
        nametags13.enumSetting_2 = new EnumSetting<Mode28_2>("ColorMode", Mode28_2.DYNAMIC);
        Nametags nametags15 = this;
        long cfr_ignored_18 = 0x367931910FF47C1CL ^ l;
        nametags11.colorSetting_1 = new ColorSetting("Color", Color.BLACK).setVisibility(() -> {
            long l = longValue ^ 0x48CDA9E1AC30L;
            String string = Search.getString();
            boolean bl = ((Mode28_2)((Object)((Object)((Object)this.enumSetting_2.getValue())))).equals((Object)Mode28_2.DYNAMIC);
            if (string != null) {
                if (!bl) {
                    return (2 ^ 3) != 0;
                }
                bl = false;
            }
            return bl;
        });
        Nametags nametags17 = this;
        nametags17 = this;
        long cfr_ignored_19 = 0x69C286FB76CC8D18L ^ l;
        nametags17.numberSetting_1 = new NumberSetting<Float>("Alpha", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.01f);
        Nametags nametags18 = this;
        long cfr_ignored_20 = 0x780CB9FF511D15D4L ^ l;
        nametags16.numberSetting_4 = new NumberSetting<Float>("Width", Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(5.0f)).incremental(0.5);
        Nametags nametags19 = this;
        long cfr_ignored_21 = 0x646BCFA62BF68AF4L ^ l;
        nametags18.enumSetting = new EnumSetting<Mode37>("Health", Mode37.HP);
        Nametags nametags20 = this;
        long cfr_ignored_22 = 0x6B9185408159E94BL ^ l;
        nametags16.booleanSetting_1 = new BooleanSetting("Gamemode", (3 & 5) != 0);
        Nametags nametags21 = this;
        long cfr_ignored_23 = 0x35905D76F7F628CL ^ l;
        nametags16.booleanSetting_3 = new BooleanSetting("Ping", 5 >> 2);
        Nametags nametags22 = this;
        long cfr_ignored_24 = 0x4FF1902C6FCE5996L ^ l;
        nametags16.booleanSetting_15 = new BooleanSetting("TotemPops", (3 & 4) != 0);
        Nametags nametags23 = this;
        long cfr_ignored_25 = 0x46C6425B75B91002L ^ l;
        nametags16.booleanSetting_10 = new BooleanSetting("EntityID", 5 >> 3);
        Nametags nametags24 = this;
        long cfr_ignored_26 = 0x7BAB57FE0169975DL ^ l;
        nametags16.booleanSetting_18 = new BooleanSetting("HorseInfo", (3 & 5) != 0);
        Nametags nametags25 = this;
        long cfr_ignored_27 = 0x5C3E24FF2822DE84L ^ l;
        nametags16.enumSetting_4 = new EnumSetting<Mode28_2>("TextColorMode", Mode28_2.STATIC);
        Nametags nametags26 = this;
        long cfr_ignored_28 = 0x367931910FF47C1CL ^ l;
        nametags16.colorSetting = ((ColorSetting)new ColorSetting("Color", Color.WHITE).setVisibility(() -> {
            long l = longValue ^ 0x55969FE82B62L;
            String string = Search.getString();
            boolean bl = ((Mode28_2)((Object)((Object)((Object)this.enumSetting_4.getValue())))).equals((Object)Mode28_2.DYNAMIC);
            if (string != null) {
                if (!bl) {
                    return 5 >> 2;
                }
                bl = false;
            }
            return bl;
        })).setAlphaAllowed(3 >> 2);
        long cfr_ignored_29 = 0x5999C1D8736593B4L ^ l;
        Nametags nametags29 = this;
        nametags29 = this;
        nametags29 = this;
        long cfr_ignored_30 = 0x462421605D5FA54AL ^ l;
        nametags29.booleanSetting_20 = new BooleanSetting("Items", 5 >> 2);
        Nametags nametags30 = this;
        long cfr_ignored_31 = 0x1EFBEEB67E48100CL ^ l;
        nametags28.booleanSetting_16 = new BooleanSetting("Armor", (4 ^ 5) != 0);
        Nametags nametags31 = this;
        long cfr_ignored_32 = 0x634E4F42E46B232BL ^ l;
        nametags30.booleanSetting_11 = new BooleanSetting("Reversed", (3 ^ 3) != 0);
        Nametags nametags32 = this;
        long cfr_ignored_33 = 0x3AC9F2ADA9EF2387L ^ l;
        nametags28.booleanSetting_17 = new BooleanSetting("MainHand", 5 >> 2);
        Nametags nametags33 = this;
        long cfr_ignored_34 = 0x138E274C229523AFL ^ l;
        nametags28.booleanSetting_19 = new BooleanSetting("OffHand", (4 ^ 5) != 0);
        Nametags nametags34 = this;
        long cfr_ignored_35 = 0x6AA53B66F94F30AL ^ l;
        nametags28.booleanSetting_6 = new BooleanSetting("Durability", (2 ^ 3) != 0);
        Nametags nametags35 = this;
        long cfr_ignored_36 = 0x3FC5A755762C969FL ^ l;
        nametags28.numberSetting = new NumberSetting<Float>("Scale", Float.valueOf(0.5f), Float.valueOf(0.25f), Float.valueOf(1.0f)).incremental(0.05f);
        Nametags nametags36 = this;
        long cfr_ignored_37 = 0x5FD075A6E747CCB7L ^ l;
        nametags28.booleanSetting_8 = new BooleanSetting("Enchants", (3 & 5) != 0);
        Nametags nametags37 = this;
        long cfr_ignored_38 = 0x379A2590FC9CCF4AL ^ l;
        nametags28.enumSetting_3 = new EnumSetting<Mode215>("Mode", Mode215.BELOW);
        Nametags nametags38 = this;
        long cfr_ignored_39 = 0x66D0FD93BB823664L ^ l;
        nametags28.booleanSetting_4 = new BooleanSetting("Simple", (2 ^ 3) != 0);
        Nametags nametags39 = this;
        long cfr_ignored_40 = 0x3A63DB8DE7C2B74DL ^ l;
        nametags28.colorSetting_2 = new ColorSetting("Color", Color.RED);
        Nametags nametags40 = this;
        long cfr_ignored_41 = 0x5E58EE519E4FD1BFL ^ l;
        nametags28.numberSetting_2 = new NumberSetting<Float>("Scale", Float.valueOf(0.5f), Float.valueOf(0.25f), Float.valueOf(1.0f)).incremental(0.05f);
        Nametags nametags41 = this;
        long cfr_ignored_42 = 0x20DE61F4D8011B14L ^ l;
        nametags28.booleanSetting_9 = new BooleanSetting("ItemName", 5 >> 2);
        Nametags nametags42 = this;
        long cfr_ignored_43 = 0x5E58EE519E4FD1BFL ^ l;
        nametags28.numberSetting_3 = new NumberSetting<Float>("Scale", Float.valueOf(0.5f), Float.valueOf(0.25f), Float.valueOf(1.0f)).incremental(0.05f);
        Nametags nametags43 = this;
        long cfr_ignored_44 = 0x79883CC4F9F4952L ^ l;
        nametags27.booleanSetting_13 = new BooleanSetting("ArmorStands", 3 >> 2);
        Nametags nametags44 = this;
        boolean bl = 4 ^ 5;
        nametags27.nullSetting = new ArmorStandUtil2(this).calcNullSetting_12(bl, bl, (2 & 5) != 0, 3 >> 2, 3 >> 2).calcNullSetting((3 ^ 3) != 0).calcNullSetting_3((3 ^ 3) != 0, (3 & 4) != 0).calcNullSetting_10((3 & 4) != 0).calcNullSetting_2((3 ^ 3) != 0);
        ChatFormatting[] class_124Array = new ChatFormatting[6];
        class_124Array[2 & 5] = ChatFormatting.GREEN;
        class_124Array[2 ^ 3] = ChatFormatting.DARK_GREEN;
        class_124Array[2] = ChatFormatting.YELLOW;
        class_124Array[3] = ChatFormatting.GOLD;
        class_124Array[4] = ChatFormatting.RED;
        class_124Array[5] = ChatFormatting.DARK_RED;
        nametags27.listOfclass_124 = class_124Array;
        long cfr_ignored_45 = 0x562F7BE8DF19A218L ^ l;
        Setting[] settingArray = new Setting[9];
        settingArray[3 ^ 3] = this.booleanSetting_5;
        settingArray[2 ^ 3] = this.enumSetting;
        settingArray[2] = this.booleanSetting_1;
        settingArray[3] = this.booleanSetting_3;
        settingArray[4] = this.booleanSetting_15;
        settingArray[5] = this.booleanSetting_10;
        long cfr_ignored_46 = 0x581CFA1B5011A75AL ^ l;
        settingArray[6] = this.booleanSetting_18;
        long cfr_ignored_47 = 0x2DF74865D15EFE87L ^ l;
        settingArray[7] = this.enumSetting_4;
        long cfr_ignored_48 = 0x63706A8EEBEDA842L ^ l;
        settingArray[8] = this.colorSetting;
        this.booleanSetting_21.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5];
        settingArray2[5 >> 3] = this.booleanSetting;
        settingArray2[4 ^ 5] = this.enumSetting_1;
        settingArray2[2] = this.colorSetting_3;
        settingArray2[3] = this.numberSetting_5;
        settingArray2[4] = this.booleanSetting_12;
        this.booleanSetting_5.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[4 ^ 5];
        settingArray3[3 ^ 3] = this.numberSetting_6;
        this.booleanSetting.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[4];
        settingArray4[3 ^ 3] = this.enumSetting_2;
        settingArray4[5 >> 2] = this.colorSetting_1;
        settingArray4[2] = this.numberSetting_1;
        settingArray4[3] = this.numberSetting_4;
        this.booleanSetting_12.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[5];
        settingArray5[3 >> 2] = this.booleanSetting_16;
        settingArray5[3 >> 1] = this.booleanSetting_17;
        settingArray5[2] = this.booleanSetting_19;
        settingArray5[3] = this.booleanSetting_6;
        settingArray5[4] = this.booleanSetting_8;
        this.booleanSetting_20.addSubSettings(settingArray5);
        Setting[] settingArray6 = new Setting[5 >> 2];
        settingArray6[3 >> 2] = this.booleanSetting_11;
        this.booleanSetting_16.addSubSettings(settingArray6);
        Setting[] settingArray7 = new Setting[3 & 5];
        settingArray7[5 >> 3] = this.numberSetting;
        this.booleanSetting_6.addSubSettings(settingArray7);
        Setting[] settingArray8 = new Setting[3];
        settingArray8[2 & 5] = this.enumSetting_3;
        settingArray8[4 ^ 5] = this.booleanSetting_4;
        settingArray8[2] = this.numberSetting_2;
        this.booleanSetting_8.addSubSettings(settingArray8);
        Setting[] settingArray9 = new Setting[5 >> 2];
        settingArray9[3 ^ 3] = this.colorSetting_2;
        this.booleanSetting_4.addSubSettings(settingArray9);
        Setting[] settingArray10 = new Setting[3 >> 1];
        settingArray10[3 & 4] = this.numberSetting_3;
        this.booleanSetting_9.addSubSettings(settingArray10);
        Setting[] settingArray11 = new Setting[5 >> 2];
        settingArray11[2 & 5] = this.booleanSetting_13;
        this.nullSetting.addSubSettings(settingArray11);
        long cfr_ignored_49 = 0xB3E25ED5C9898A4L ^ l;
        Setting[] settingArray12 = new Setting[8];
        settingArray12[2 & 5] = this.booleanSetting_21;
        settingArray12[4 ^ 5] = this.booleanSetting_20;
        settingArray12[2] = this.booleanSetting_9;
        settingArray12[3] = this.numberSetting_7;
        settingArray12[4] = this.booleanSetting_7;
        settingArray12[5] = this.booleanSetting_2;
        long cfr_ignored_50 = 0x581CFA1B5011A75AL ^ l;
        settingArray12[6] = this.booleanSetting_14;
        long cfr_ignored_51 = 0x1F803B371499698L ^ l;
        settingArray12[7] = this.nullSetting;
        this.registerSettings(settingArray12);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Nametags.longValue = VectorUtil.calcUtil3_2(-8237840036549082857L, -6355036762497668245L, MethodHandles.lookup().lookupClass()).calcLong_10(251067993726454L);
                        Nametags.listOfObject = new Object[329];
                        Nametags.listOfString_2 = new String[329];
                        Nametags.doVoid_1030();
                        Nametags.map = new HashMap<K, V>(13);
                        var11 = Nametags.longValue ^ 4706448658307L;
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
                        var20_3 = new String[51];
                        var18_4 = 0;
                        var17_5 = "~\u0083\u00e5\u001f\u00e4\u0093\u00daU_Q\u0088\u009c\u008a\u00bfg*\u0010\u008e\u001d\u00b1A\u00ba\u009c0\u00dc\u0016Y\u001b5|\u00bd\u00dd\u00cf\u0010,9x\u00fc)\u00d8(\u0088\u00b8\u00bc\u00c0+J\u00c8\u00b9\u0082 \u00fa\u00fc\u00b1\u00e7\u00e0Q\u00c5\u0007\u00de\u00bbd\u00df\u00b3H?\u0018\u00cb\u00bff\u00a6\u008d}\u00e8\u008b9e#N\u00fd;\u007f\u009f \u00ea\u00fa#\u00fc\u00b5\u00be\u00d9\tF\u00bd\u00b8\u000b\u008fB\u0080g\u0018\u0096\b\u00ef\u0094\u00aeI\u00bf-1r\u00e4\u00ea;G\u00b2\u0010\u00c0\u0011\u00ca\u00e4\u00bd\u00d9,\u001b1\u0093\u00ad\u00ef\u008f\u00a4\u001a:\u0018\u0003\u008f\u0090\b\u00de\u00d7\u0086\u00d0\u008a\u00d9\u00db\u00aa\u0098&\u0094\u00faM\u00cd\u008d]\u001d\u00dfJ\u00ee\u0010\"\u00da\u0013\u00a8\u00fa\u001f\u00be\"Ad\u00c8\u00f8\u00ebO#\u000e\u0018r,\u000b\u0096+\u00d4L\u0091\u0083N\u00c8\u0001\u00b7\u0013/\u0090\u00d6/{H\u000b\u00f6s\u0080\u0010b\u00b6\u00d1Y_V\u00c7\u00e0\u009aS\u0001.\u00ad\u00c7\\JH(@\u000f\u00a0\u008d%\u0010\u0003\t\u00ac\u00b6\u009b \u008am\u0011\u00e05\u00d3\u00b6si)\u008f>\u0010\u000e\u00dc\u0016\u00f6\u00a28\u0014\u00ae\u0094\u0002\u0017\u00ff\u00a2 \u00bb\u00f4\u00f5\u00fc\u00c9>}\u0095>\u00c7\u0086\u00d1\u00cd\u00df\u00d8{_t\u008b\u00e7T1<\u00f7\u00b7\to\u00a4\u008e*\u0088\u00ba \u0016\u00d1\u00b8~\u00eb\r%\u0010\u0019U\u00b6\u008a\u009a\u00dc9\u00d7-y\u00e6=\u00ed\u000ez\u0089P\u00c0u\u001et\u00c7\u00c1\u0011 \u00d7\u0092\u009c\u00d9N\u001d\";\u0083>\u00b1JAZ\u00d8\u0085\u00a5G\u00c5)\u00a7\u00b8\u00dd\u00b1\u00d6\u0087\u0094K\u00cb\u000e\u00f8l\u0010\u00c3\u0015,\u00bbIA[\u0002\u008ex>F\u00cb\u0095\u00e1\u00e6\u0010B\u008c\u00adV\u001dw\u0087Dk+,\u00af\u00c0\u00bd\u00eaA\u0010\u0001\u00e2\u00f1r\u00f8\rC\u00f6\u00c6@\u008b&s{\u00b2\u001b \u00c9\u0015\u009c\u00bbuE\u0096\u00d3\u009c\u00e5\u00e3\r\u00ee\u0018){\u000e\u00fe\u001e\u00d9\u007f\u00df\u00bc\u000fsLs\u00d1\u00da\u00b9\u00ae\u0097\u0010\u00bdD\ng\u00fdf\u0098\u00e7q\u00c4&\u00f5\u00f3\u0083\u00da\u0082\u0010\u00fat\u0015\u00bdfnt\u00af\b\u001a;\u00f3k\u00ba\u0093)\u0010\u00f5\u0086*\u00d2\u00eb\u001a\u009c\u00c2\u00e5\u0094,\u0005\u00ad\u00d5P}\u0010\u00d7gI\u00a4\n\u00e8\u00c4\u00f3b~lWS\u00a7\u0086q\u0010R\u009f\u00f91\u00d4\u0098m\u00b6\u0094\u0014\u00f4\u00bb0H\u008e\u0016\u0010\t\u00c3\u0016\u008a\u00a0a-\u0000\u00d1T\u00df\u00c7\u00ae,\u008b\u001f\u0010\u00d2\u00d5\u00e0:\u0082\u000ec.{\"\u00bf\u008fi\u00af\u0002V\u0010\u00ae\u00f40\u0086\u00af^\u0085\r\u00e5\u00f6\u00ad=\u00b2\u00a8\u00c2\u00ca\u0010\u001f\u00c6_jf\u00a2G\u0082\u00ea4O\u00b8\u009a\u00c8\u008f\u009d\u0018f8Z\u0086 :\u00e7,\u00fb\u00cc9\u009e1\u00bd\u0095E\u009c\u0085\u00d3\u0016I \u0003\u00a8\u00183\u0019\u00cf\u00b4N\u00d2\u00f8\u00dd\u00ba\u00edI\u0000[)DTh}.\\x\u00d9\u0092@\u0010\u008a!.\u00bd\u00f1\u00d7\u00cd\u00be\u0005\u00d7\f\u0012\u00e1\u00a3\u0004\u00db\u0010\u00b3\u00dcAae\u00db\u00e3\u00dbM\u0007B\u00809Ch\u00d9 \u0019\u001bIy\u00f43\u0082l+\u000f\u00d5?\u001b8\u00be\u00b0u\u00eb\u00d5,\u008c\u00ba\u00b8\u009d\u0082\u009b\u00e8\u00e14\u00a3 \u009b F\u00f2%\u001c\u0012\u00f7\u00ad\u0080\u0016\u00f01\u00ef\u00cd\bd\u00fb\u0085\u00d3\u00d4\u00b6\u0006o\u008f\u00d5\u0017\u0000\u00e9\u00ab\u0092\u0001\u00f9\u00ce 3\u00ca\u000ed\u00b1\u009d\u00f3\u0000\u00e4\u0002l\u0017\u00b0\u00be\u00cc\u0099\u00a5fk\u0084!\u00f4n\u00d4\"g+\u001e\u00e6U\u0083\u00f2\u0010\u00f0\u0087\u00b1M\u0018T\u00f8v\u00e9f\u00fd\u00cey_\u00ee\u009e\u0010\u00b7\u0018d\u00b7\u0097y\u00db\u00ddAW\u00bf\u00189P\u00e8\u00d7\u0010k\u0093_\u0015\u0011$\u00c5y+\u0081\u00b1\u0081\u00e4\u0099\u009f\u0087 KuBm\u00a2\u00cd\u00e4Em\u00ac\u0003\u00c2\u008e\u00af\u00b8\u00b5LtW\u000fx\u00be\u00ebD\u0012A\u00b8\u00c2\u007f9\u00f1\u00b4 \u00de\u00a5\u00d6\u00e7\u00c3\u00c6=~\u00cf\u0003\u00c6y\u0090?\u00e1\u0015\u00fd\u00a6\u00b7\"\u00cd\u001c\fD\u0011\r\u00c4\u0093\u001f\u0086\u00d2M \u00b8\u00c0\u0001\u00d4\u00c3Z\u00f1\u0002s\u00b0\u00db\u001fH\u00ac/\u001f\u0091`.\u00965\u00d0\u00ff\u000eG\u009a\u00da\u00f0\u00822p\u00a1\u0010U\u001c\u00ca\u00b4\u00f8\u0085\u008aQjN\u00af\u00b4\u00c9\u00f3\u008d\u0089 ;\"(~VT\u00b6\u0012\u00a5<\u00ec\u00c5'r\u00c5\u0015f\u00cfTn\u0083i\u00b6B\u00ba\u00e3?\u009aF8\u00fc\u00a48\u00df\u00c2\u0087:\u00dd!1\u00f6\u00dce\u00ae\u00bf\u0094\u009e\u0099\u0012z\u009a\u00d1\u00e8\u00e4L\u00a6\u00a8Z6eB\u00e2`\u0004(J\u00f2n+R\u00d8\u00e4\u00ea\u00be\u00cc%\u00a60,\u00eacp\u00de\u00adp\u00bd#\u00ddd\u0010\u00cd\u00ef\u00fb\u00cd\u001d\u000fi\u00e1\u0080\u000e\u0004=\u00dfN&\t \u00b2\f\u0093\u00eb\u0000:\u00132\u00cf\u0000\u001f\u0092K\u0003K/\u00d4\u000fK\u00c0!\u0088g\u00bd\u0090\u00ad\u00d5\u00bd\u009f\u00f7\u00e5\u00d7 \u00c8f\u001c\u00d7]\u0085i\u00c77\u0086.X!\u00da\u00972\u00bd\u00cd\u007f\u0002\u00dd\u00fc\f\u00a7\u007fh\u00e9\u0081\u00dc\u00dd\u00a7k\u0010\u00bdBoO\u008a\u00ce\u008a_\u00ac\u00b1\u00da\u00d15\u00f6F\u00cb ~\u0007\u0017B\u00df\u000e\u0083Wg\u009a\u00e92EpEs\u00c0\u00b2\u00a2\u008f\u00acel\u00067\u008e\u0018\u00a9\u00f8{\u009fL\u0010\u00bf\u001c\u00c5]\u008f.ub5Do\u009aI\u00db\u00c9\u00ff \b)q\u001a \u00e8\u00f8\u00b6k2\u0007\u00fc\u00ac-\u008dHz\u00dd\u008f z\u00b7Z\u00b7r\u00a9\u00b2\u0084\u0089\u0092\u00c2\u00b3";
                        var19_6 = "~\u0083\u00e5\u001f\u00e4\u0093\u00daU_Q\u0088\u009c\u008a\u00bfg*\u0010\u008e\u001d\u00b1A\u00ba\u009c0\u00dc\u0016Y\u001b5|\u00bd\u00dd\u00cf\u0010,9x\u00fc)\u00d8(\u0088\u00b8\u00bc\u00c0+J\u00c8\u00b9\u0082 \u00fa\u00fc\u00b1\u00e7\u00e0Q\u00c5\u0007\u00de\u00bbd\u00df\u00b3H?\u0018\u00cb\u00bff\u00a6\u008d}\u00e8\u008b9e#N\u00fd;\u007f\u009f \u00ea\u00fa#\u00fc\u00b5\u00be\u00d9\tF\u00bd\u00b8\u000b\u008fB\u0080g\u0018\u0096\b\u00ef\u0094\u00aeI\u00bf-1r\u00e4\u00ea;G\u00b2\u0010\u00c0\u0011\u00ca\u00e4\u00bd\u00d9,\u001b1\u0093\u00ad\u00ef\u008f\u00a4\u001a:\u0018\u0003\u008f\u0090\b\u00de\u00d7\u0086\u00d0\u008a\u00d9\u00db\u00aa\u0098&\u0094\u00faM\u00cd\u008d]\u001d\u00dfJ\u00ee\u0010\"\u00da\u0013\u00a8\u00fa\u001f\u00be\"Ad\u00c8\u00f8\u00ebO#\u000e\u0018r,\u000b\u0096+\u00d4L\u0091\u0083N\u00c8\u0001\u00b7\u0013/\u0090\u00d6/{H\u000b\u00f6s\u0080\u0010b\u00b6\u00d1Y_V\u00c7\u00e0\u009aS\u0001.\u00ad\u00c7\\JH(@\u000f\u00a0\u008d%\u0010\u0003\t\u00ac\u00b6\u009b \u008am\u0011\u00e05\u00d3\u00b6si)\u008f>\u0010\u000e\u00dc\u0016\u00f6\u00a28\u0014\u00ae\u0094\u0002\u0017\u00ff\u00a2 \u00bb\u00f4\u00f5\u00fc\u00c9>}\u0095>\u00c7\u0086\u00d1\u00cd\u00df\u00d8{_t\u008b\u00e7T1<\u00f7\u00b7\to\u00a4\u008e*\u0088\u00ba \u0016\u00d1\u00b8~\u00eb\r%\u0010\u0019U\u00b6\u008a\u009a\u00dc9\u00d7-y\u00e6=\u00ed\u000ez\u0089P\u00c0u\u001et\u00c7\u00c1\u0011 \u00d7\u0092\u009c\u00d9N\u001d\";\u0083>\u00b1JAZ\u00d8\u0085\u00a5G\u00c5)\u00a7\u00b8\u00dd\u00b1\u00d6\u0087\u0094K\u00cb\u000e\u00f8l\u0010\u00c3\u0015,\u00bbIA[\u0002\u008ex>F\u00cb\u0095\u00e1\u00e6\u0010B\u008c\u00adV\u001dw\u0087Dk+,\u00af\u00c0\u00bd\u00eaA\u0010\u0001\u00e2\u00f1r\u00f8\rC\u00f6\u00c6@\u008b&s{\u00b2\u001b \u00c9\u0015\u009c\u00bbuE\u0096\u00d3\u009c\u00e5\u00e3\r\u00ee\u0018){\u000e\u00fe\u001e\u00d9\u007f\u00df\u00bc\u000fsLs\u00d1\u00da\u00b9\u00ae\u0097\u0010\u00bdD\ng\u00fdf\u0098\u00e7q\u00c4&\u00f5\u00f3\u0083\u00da\u0082\u0010\u00fat\u0015\u00bdfnt\u00af\b\u001a;\u00f3k\u00ba\u0093)\u0010\u00f5\u0086*\u00d2\u00eb\u001a\u009c\u00c2\u00e5\u0094,\u0005\u00ad\u00d5P}\u0010\u00d7gI\u00a4\n\u00e8\u00c4\u00f3b~lWS\u00a7\u0086q\u0010R\u009f\u00f91\u00d4\u0098m\u00b6\u0094\u0014\u00f4\u00bb0H\u008e\u0016\u0010\t\u00c3\u0016\u008a\u00a0a-\u0000\u00d1T\u00df\u00c7\u00ae,\u008b\u001f\u0010\u00d2\u00d5\u00e0:\u0082\u000ec.{\"\u00bf\u008fi\u00af\u0002V\u0010\u00ae\u00f40\u0086\u00af^\u0085\r\u00e5\u00f6\u00ad=\u00b2\u00a8\u00c2\u00ca\u0010\u001f\u00c6_jf\u00a2G\u0082\u00ea4O\u00b8\u009a\u00c8\u008f\u009d\u0018f8Z\u0086 :\u00e7,\u00fb\u00cc9\u009e1\u00bd\u0095E\u009c\u0085\u00d3\u0016I \u0003\u00a8\u00183\u0019\u00cf\u00b4N\u00d2\u00f8\u00dd\u00ba\u00edI\u0000[)DTh}.\\x\u00d9\u0092@\u0010\u008a!.\u00bd\u00f1\u00d7\u00cd\u00be\u0005\u00d7\f\u0012\u00e1\u00a3\u0004\u00db\u0010\u00b3\u00dcAae\u00db\u00e3\u00dbM\u0007B\u00809Ch\u00d9 \u0019\u001bIy\u00f43\u0082l+\u000f\u00d5?\u001b8\u00be\u00b0u\u00eb\u00d5,\u008c\u00ba\u00b8\u009d\u0082\u009b\u00e8\u00e14\u00a3 \u009b F\u00f2%\u001c\u0012\u00f7\u00ad\u0080\u0016\u00f01\u00ef\u00cd\bd\u00fb\u0085\u00d3\u00d4\u00b6\u0006o\u008f\u00d5\u0017\u0000\u00e9\u00ab\u0092\u0001\u00f9\u00ce 3\u00ca\u000ed\u00b1\u009d\u00f3\u0000\u00e4\u0002l\u0017\u00b0\u00be\u00cc\u0099\u00a5fk\u0084!\u00f4n\u00d4\"g+\u001e\u00e6U\u0083\u00f2\u0010\u00f0\u0087\u00b1M\u0018T\u00f8v\u00e9f\u00fd\u00cey_\u00ee\u009e\u0010\u00b7\u0018d\u00b7\u0097y\u00db\u00ddAW\u00bf\u00189P\u00e8\u00d7\u0010k\u0093_\u0015\u0011$\u00c5y+\u0081\u00b1\u0081\u00e4\u0099\u009f\u0087 KuBm\u00a2\u00cd\u00e4Em\u00ac\u0003\u00c2\u008e\u00af\u00b8\u00b5LtW\u000fx\u00be\u00ebD\u0012A\u00b8\u00c2\u007f9\u00f1\u00b4 \u00de\u00a5\u00d6\u00e7\u00c3\u00c6=~\u00cf\u0003\u00c6y\u0090?\u00e1\u0015\u00fd\u00a6\u00b7\"\u00cd\u001c\fD\u0011\r\u00c4\u0093\u001f\u0086\u00d2M \u00b8\u00c0\u0001\u00d4\u00c3Z\u00f1\u0002s\u00b0\u00db\u001fH\u00ac/\u001f\u0091`.\u00965\u00d0\u00ff\u000eG\u009a\u00da\u00f0\u00822p\u00a1\u0010U\u001c\u00ca\u00b4\u00f8\u0085\u008aQjN\u00af\u00b4\u00c9\u00f3\u008d\u0089 ;\"(~VT\u00b6\u0012\u00a5<\u00ec\u00c5'r\u00c5\u0015f\u00cfTn\u0083i\u00b6B\u00ba\u00e3?\u009aF8\u00fc\u00a48\u00df\u00c2\u0087:\u00dd!1\u00f6\u00dce\u00ae\u00bf\u0094\u009e\u0099\u0012z\u009a\u00d1\u00e8\u00e4L\u00a6\u00a8Z6eB\u00e2`\u0004(J\u00f2n+R\u00d8\u00e4\u00ea\u00be\u00cc%\u00a60,\u00eacp\u00de\u00adp\u00bd#\u00ddd\u0010\u00cd\u00ef\u00fb\u00cd\u001d\u000fi\u00e1\u0080\u000e\u0004=\u00dfN&\t \u00b2\f\u0093\u00eb\u0000:\u00132\u00cf\u0000\u001f\u0092K\u0003K/\u00d4\u000fK\u00c0!\u0088g\u00bd\u0090\u00ad\u00d5\u00bd\u009f\u00f7\u00e5\u00d7 \u00c8f\u001c\u00d7]\u0085i\u00c77\u0086.X!\u00da\u00972\u00bd\u00cd\u007f\u0002\u00dd\u00fc\f\u00a7\u007fh\u00e9\u0081\u00dc\u00dd\u00a7k\u0010\u00bdBoO\u008a\u00ce\u008a_\u00ac\u00b1\u00da\u00d15\u00f6F\u00cb ~\u0007\u0017B\u00df\u000e\u0083Wg\u009a\u00e92EpEs\u00c0\u00b2\u00a2\u008f\u00acel\u00067\u008e\u0018\u00a9\u00f8{\u009fL\u0010\u00bf\u001c\u00c5]\u008f.ub5Do\u009aI\u00db\u00c9\u00ff \b)q\u001a \u00e8\u00f8\u00b6k2\u0007\u00fc\u00ac-\u008dHz\u00dd\u008f z\u00b7Z\u00b7r\u00a9\u00b2\u0084\u0089\u0092\u00c2\u00b3".length();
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
                            var20_3[var18_4++] = Nametags.calcString_1039(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00ce\u00be\u0089sV9~\u0092\u00de5\u00a3\u00d6\u00af\u00ab\u008ey\u0010\u00d7H\u0097q\u001eKlT\u00ce\u008a\u00f1y[\u00c9\u00e3\u00ee";
                            var19_6 = "\u00ce\u00be\u0089sV9~\u0092\u00de5\u00a3\u00d6\u00af\u00ab\u008ey\u0010\u00d7H\u0097q\u001eKlT\u00ce\u008a\u00f1y[\u00c9\u00e3\u00ee".length();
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
                            var20_3[var18_4++] = Nametags.calcString_1039(var21_9).intern();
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
                Nametags.listOfString = var20_3;
                Nametags.listOfString_1 = new String[51];
                Nametags.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[14];
                var3_13 = 0;
                var4_14 = "\t\u00ac2\u00b2\u00a4\u00c9\u00ad\u00ba\u0014_\u00c0r\u00ed\u00f5H\u000f9\u0098\u00e3\u001f\u00d3\u000b\u00bf\u00bd\u000b\u00d9\u0010\u00b2\u00e3\u00a4\u00ae\u00c1\u0082\np\u0003\u00d7\u00feR79x\u00b4\u00bdNx9\u00d8\u00bf\u00fb1P\u009d\u0085\u00ca\u00a8\u00f6\u009b\u00b4\u009a8$\u001f\u00ba8\u00de[X\u00dd{z9)\u0087\u00d8\u00b3zkI\u00e1\u00c4\u00f2\u00e71\u00fa\u00fb\u00d6M{5!Z\u0010\u00a6\u0093\u0015";
                var5_15 = "\t\u00ac2\u00b2\u00a4\u00c9\u00ad\u00ba\u0014_\u00c0r\u00ed\u00f5H\u000f9\u0098\u00e3\u001f\u00d3\u000b\u00bf\u00bd\u000b\u00d9\u0010\u00b2\u00e3\u00a4\u00ae\u00c1\u0082\np\u0003\u00d7\u00feR79x\u00b4\u00bdNx9\u00d8\u00bf\u00fb1P\u009d\u0085\u00ca\u00a8\u00f6\u009b\u00b4\u009a8$\u001f\u00ba8\u00de[X\u00dd{z9)\u0087\u00d8\u00b3zkI\u00e1\u00c4\u00f2\u00e71\u00fa\u00fb\u00d6M{5!Z\u0010\u00a6\u0093\u0015".length();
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
                    var4_14 = "w<\u0081\u00a3[\u00f2n>\u00d5\u00ac\u00f5\u0091\u00dbk\u008bI";
                    var5_15 = "w<\u0081\u00a3[\u00f2n>\u00d5\u00ac\u00f5\u0091\u00dbk\u008bI".length();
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
        Nametags.listOfLong = var6_12;
        Nametags.listOfInteger = new Integer[14];
        Nametags.listOfString[0] = "=\u008e\u00a0\u00a3c/\u00dfn";
        Nametags.listOfString[16] = "AD\u00cf;\u00ab\u00b7\u0098\u008a\u00b4Juy<\u009a8\u0089";
        Nametags.listOfString[19] = "2\u0080\u00f4\u00a8\u009f\u00ae\u00d6Z";
        Nametags.listOfString[22] = "\u00c1\u00d6\u00d9\u00cb\u00c0E\u00ff^";
        Nametags.listOfString[23] = "Q\u0085\u00898s\u00eee\u00eb";
        Nametags.listOfString[25] = "\u009c\u00fc\u00f0a\u00b9\u00f8\u00d4\u0087";
        Nametags.listOfString[28] = "^\u00ba %\u00f5\u00cc\u0096\u00bf";
        Nametags.listOfString[39] = "f\u007f\u00cc\u00bc\u0093w\u0090\u00ac";
        Nametags.listOfString[43] = "\u00ed\u00c9\u00b9Q\u00ba\u0099\u00dc\u0090\u00fa1|0\u008e\u008dCc";
        Nametags.listOfString[45] = "O\u00dch\u0085\u00cd<\u00f8\u00c1";
        Nametags.listOfString_2[1] = "java/lang/Float";
        Nametags.listOfString_2[3] = "java/lang/Integer";
        Nametags.listOfString_2[10] = "java/lang/Boolean";
        Nametags.listOfString_2[12] = "java/lang/Double";
        Nametags.listOfString_2[43] = "java/lang/Void";
    }

    private static MatchException calcMatchException_17(MatchException matchException) {
        return matchException;
    }

    private static String calcString_1039(byte[] byArray) {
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

    private static String calcString_1040(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x215B;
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
            Nametags.listOfString_1[n2] = Nametags.calcString_1039(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1287(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Nametags.calcString_1040(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1470(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1284(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x320;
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
            Nametags.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1285(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Nametags.calcInt_1284(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1471(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1286(long l, long l2) {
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
            case 0 -> 11;
            case 1 -> 17;
            case 2 -> 29;
            case 3 -> 16;
            case 4 -> 49;
            case 5 -> 40;
            case 6 -> 30;
            case 7 -> 32;
            case 8 -> 3;
            case 9 -> 33;
            case 10 -> 55;
            case 11 -> 25;
            case 12 -> 1;
            case 13 -> 4;
            case 14 -> 61;
            case 15 -> 31;
            case 16 -> 18;
            case 17 -> 50;
            case 18 -> 34;
            case 19 -> 57;
            case 20 -> 54;
            case 21 -> 52;
            case 22 -> 7;
            case 23 -> 44;
            case 24 -> 42;
            case 25 -> 20;
            case 26 -> 58;
            case 27 -> 5;
            case 28 -> 37;
            case 29 -> 0;
            case 30 -> 41;
            case 31 -> 51;
            case 32 -> 45;
            case 33 -> 9;
            case 34 -> 23;
            case 35 -> 22;
            case 36 -> 27;
            case 37 -> 2;
            case 38 -> 26;
            case 39 -> 62;
            case 40 -> 12;
            case 41 -> 19;
            case 42 -> 38;
            case 43 -> 48;
            case 44 -> 21;
            case 45 -> 6;
            case 46 -> 43;
            case 47 -> 14;
            case 48 -> 39;
            case 49 -> 8;
            case 50 -> 47;
            case 51 -> 28;
            case 52 -> 15;
            case 53 -> 53;
            case 54 -> 10;
            case 55 -> 13;
            case 56 -> 60;
            case 57 -> 36;
            case 58 -> 63;
            case 59 -> 59;
            case 60 -> 35;
            case 61 -> 46;
            case 62 -> 24;
            default -> 56;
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
        Nametags.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1030() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "t-\u001f#Cvt-\b\u007fOynf\baOli\u0017Z>\u001e&";
        objectArray[1] = Float.TYPE;
        Nametags.listOfString_2[1] = "java/lang/Float";
        objectArray[2] = "Iz\u001e\u0019\u0010\u0019Bu\u000fVw\u001bW~\u000f\u001dL";
        objectArray[3] = Integer.TYPE;
        Nametags.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "\u0005lRX\u0017\u001a\u0019vP\u0004\r\u000e\tu\u001b\u0015\t\u0006\u000fpAX\f\u0002\u001ar\u001b\u056c";
        objectArray[5] = "+TX\u001aT}7NZFNi'M\u0011WIz!\bLQR|-HX\u001adg+JZUH[!RK]Ho";
        objectArray[6] = "_\u0013jM\u00190C\th\u0011\u0003$S\n#\u0000\u00047UO~\u0006\u001f1Y\u000fjM8 D\u0015d\r\f";
        objectArray[7] = "&b\u001c);\u0019-m\rfZ\u0017&f\t<";
        objectArray[8] = "3&\r6KI8)\u001cy(D-$\u0013\u0012\u001dF<7\u000f>\nK";
        objectArray[9] = "K\u0018'`nV@\u00176/\u0002UN\u00154`.";
        objectArray[10] = Boolean.TYPE;
        Nametags.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "@!Sk,4\\;Q76 L8\u001a&13J}A17-\\}y$*)z'])-";
        objectArray[12] = Double.TYPE;
        Nametags.listOfString_2[12] = "java/lang/Double";
        objectArray[13] = "\u0000K2@7s\u0000K%\u001c;|\u001a\u0000%\u0002;i\u001dqw\\c-";
        objectArray[14] = "`$Q@#-|>S\u001c99l=\u0018\r=1j8B@\u0243";
        objectArray[15] = "Kc;E8(Kc,\u00194'Q(,\u000742VYy_e";
        objectArray[16] = "F\u0019`Z\u00186F\u0019w\u0006\u00149\\Rw\u0018\u0014,[#%MFk";
        objectArray[17] = "%-)\u0016`V.\"8Y\u001dN=%1\u0010";
        objectArray[18] = "\u000e{\u001e9+e\u000e{\te'j\u00140\t{'\u007f\u0013A_&u8";
        objectArray[19] = "T+\u0007pYfT+\u0010,UiN`\u00102U|I\u0011Ef\f?";
        objectArray[20] = "\f_BXg:\u0007PS\u0017\u001a\"\u0014WZ^\u000b#\u000fRP\\;";
        objectArray[21] = "\u001fg\u0004*`I\u0001o\u001ee\u0002U\u0006r";
        objectArray[22] = "{\u007f\t\u000fd\u0004\u000e_\u0002\u0000uKoQ\t\u000bq\u0011\u001b";
        objectArray[23] = "W\\)W\u007fy\"|\"Xn6Cr)Sjl7";
        objectArray[24] = "\u001e\u0012wjtF\u001e\u0012`6xI\u0004Y`(x\\\u0003(0u)";
        objectArray[25] = "\u0003V\u0003\u0010bV\u0003V\u0014LnY\u0019\u001d\u0014RnL\u001el@\n9";
        objectArray[26] = "ek5;Z&{c/t!\u0006FN";
        objectArray[27] = "`\u000f\u0011@\t`|\u0015\u0013\u001c\u0013tl\u0016X\r\u0017|j\u0013\u0002@\u0012x\u007f\u0011X\u0168";
        objectArray[28] = "7b";
        objectArray[29] = "R7 \u0011X`N-\"MBt^.i\\F|X+3\u0011CxM)i\u04ee";
        objectArray[30] = "'Xqc^\u000b,W`,3\u000f,KTg\u0001\u0012(Wdg";
        objectArray[31] = "\r4Sl\\q\u0006;B#;i\u0002'Do\u001ex";
        objectArray[32] = "\u0013LXb*-\u000fVZ>09\u001fU\u0011/7*\u0019\u0010L),,\u0015PXb\u001d6\tSl),,\u0015PX";
        objectArray[33] = "6N\u001a A/6N\r|M ,\u0005\rbM5+t_<\u0018";
        objectArray[34] = "e\u00018I\u00100e\u0001/\u0015\u001c?\u007fJ/\u000b\u001c*x;zTI";
        objectArray[35] = "@.!\b8|\\4#T\"hL7hE&`J22\b#d_0h\u0356";
        objectArray[36] = "\u0016Uf\u0007eo\nOd[\u007f{\u001aL/J{s\u001cIu\u0007vj\u0010\tt]~v\n\tDGcs\r^T]~v\n";
        objectArray[37] = "pq;t`[lk9(zO|hr9}\\z-25fGyj?;fGpmr.k^z-\u00125fGyj?;fGpm";
        objectArray[38] = "\u0001i4\u0001\u0019r\u0001i#]\u0015}\u001b\"#C\u0015h\u001cSq\u001bM-";
        objectArray[39] = "\u00103X#V\u000b\f)Z\u007fL\u001f\u001c*\u0011nH\u0017\u001a/K#E\u000e\u0016oxaK\u001c\u001e-L";
        objectArray[40] = "\u001b=v\u0007}Q\u0007't[gE\u0017$?JcM\u0011!e\u0007nT\u001dat_jJ\u0000<?[jJ\u0010*c\u0007JR\u0011!e{jJ\u0010*claP\u001d;h\rAE\u0019*eHh";
        objectArray[41] = "=u&\u007f\nA!o$#\u0010U1lo2\u0014]7i5\u007f\u0011Y\"ko\u0256";
        objectArray[42] = "kXG9\u0005\fwBEe\u001f\u0018gA\u000et\u0018\u000ba\u0004Ea\u0012\u0017p\u0004Tn\u0007\u001c*oVr\u0019\rGKNt\u0012\u0015hKB{\u0012";
        objectArray[43] = Void.TYPE;
        Nametags.listOfString_2[43] = "java/lang/Void";
        objectArray[44] = ".R\u0015a\u0011).R\u0002=\u001d&4\u0019\u0002#\u001d33hPxEy";
        objectArray[45] = "\u0012\u0006\u0014zA\u0010\u000e\u001c\u0016&[\u0004\u001e\u001f]7_\f\u0018\u001a\u0007zZ\b\r\u0018]\u03b7";
        objectArray[46] = "\u000339:LD\u001f);fVP\u000f*pwRX\t/*:_A\u0005o-qJE\u0005/9:}^\u0000.,G[E\u0018(0s";
        objectArray[47] = "A7\u0011GBG4\u0017\u001aHS\bI\u000f\tOZA!";
        objectArray[48] = "Lx\u0001\u0013[SPb\u0003OAG@aH^EOFd\u0012\u0013HVJ$\u0014XGBFxH[FHW$/{FHWX\u0003SMCQo\u0014";
        objectArray[49] = "Q\"M s\u0000M8O|i\u0014];\u0004mm\u001c[>^ `\u0005W~x{r\u001d[\"bob\u001e\u007f\u0000c";
        objectArray[50] = "\n fk|\u0018\u0016:d7f\f\u00069/&b\u0004\u0000<uko\u001d\f|r<}\u0019\u0000?/\u0006a\u0001\n r";
        objectArray[51] = "X39$D\u0013S<(k'\u001eF:";
        objectArray[52] = "\t\u001b^=\u001c\u001a\u0015\u0001\\a\u0006\u000e\u0005\u0002\u0017p\u0001\u001d\u0003GJv\u001a\u001b\u000f\u0007^= \u001a\u000b\u000b\\a=\n\u0012\u001dP}\t";
        objectArray[53] = "6\u0018GHj\f*\u0002E\u0014p\u0018:\u0001\u000e\u0005t\u0010<\u0004THy\t0DS\u001fk\r<\u0007\u000e/J\u001c5\u000bT\u000fw\u0017\u0014\u000bN\u0007\u007f\u001c+";
        objectArray[54] = "/i\u001c&g\u00043s\u001ez}\u0010#pUky\u0018%u\u000f&t\u0001)5\tm{\u0015%iUAG\u0014.\u007f\u001ezp\u0003r_";
        objectArray[55] = "+\u0003^UMP6\u0016\u0006w\f].\u0010";
        objectArray[56] = "E#}~49Y9\u007f\".-I:43*%O?n~'<C\u007fi)58O<4\u0013) E#it\u0005#F>h\u001d)(O";
        objectArray[57] = "o\u007f \u001a\u0001\ndp1Ui\nj\u007f\"";
        objectArray[58] = "\u0019(~\u0012/+\u00052|N5?\u001517_2,\u0013tlH42\u0005tZS11\u0004\u000fmU1-";
        objectArray[59] = "g\u0003%/tJy\u000b?`\u001bM\u007f\u0003*\u00023Ly";
        objectArray[60] = "JLFXomJLQ\u0004cbP\u0007Q\u001acwWv\u000bE15";
        objectArray[61] = "I2\u001c\u001c`1U(\u001e@z%E+UQ~-C.\u000f\u001cs4On\u000eF{(Un2Fw)s4\u0012^a";
        objectArray[62] = "m\u0002VlJ\u0000m\u0002A0F\u000fwIA.F\u001ap8\u0013z\u001eZ";
        objectArray[63] = "2W\u0011\r\u0011B2W\u0006Q\u001dM(\u001c\u0006O\u001dX/mP\u0010N\u001a";
        objectArray[64] = "uM\u0001\u001bU6uM\u0016GY9o\u0006\u0016YY,hwD\u0005\tf)";
        objectArray[65] = "\u0001^\u001b8AA\u0001^\fdMN\u001b\u0015\fzM[\u001cd^%\u001c\u001c";
        objectArray[66] = "\u0013:\u0000\u0002m6\r2\u001aM\n7\u001c)\u0017\u0017,1";
        objectArray[67] = "#d\u0018+2\u0019VD\u0013$#V7J\u0018/'\fC";
        objectArray[68] = "N\u001a\u001e25[;:\u0015=$\u0014Z4\u001e6 N.";
        objectArray[69] = "~Q\u0010f\u0014CzL\u0010w\tC9C_`\u000e_cLR=\u0015H}@]g\t\u0004XGTv\u0019^%lPg7Kg\u0001{}\u000eXn";
        objectArray[70] = "w=7\u000f.\u001c{56Dg\u0010{?7N']w=6M,\u0010`|\u0016H'\u0018q6\u0016H:\u0007Y'6U \u001eu\"";
        objectArray[71] = "(\u000b\u0001p>A6\u0003\u001b?CQ6";
        objectArray[72] = "\u001f!OmW\u001c\u001f!X1[\u0013\u0005jX/[\u0006\u0002\u001b\u0002p\nA";
        objectArray[73] = "j8\u0015,=Vj8\u0002p1Yps\u0002n1Lw\u0002P:h\b";
        objectArray[74] = "1m4QIH1m#\rEG+&#\u0013ER,WrJ\u0012\u0010";
        objectArray[75] = ")k=-&2)k*q*=3 *o*(4Q\u007f;}i";
        objectArray[76] = "4]]\\=a4]J\u00001n.\u0016J\u001e1{)g\u0010Dc>";
        objectArray[77] = " ~>+\u0005J ~)w\tE:5)i\tP=Ds6[\u0017";
        objectArray[78] = "?\u001e:fhk?\u001e-:dd%U-$dq\"$}{7";
        objectArray[79] = "I~]2a\u0016I~Jnm\u0019S5Jpm\fTD\u001a.;";
        objectArray[80] = "p\u0017yS_\u0005l\r{\u000fE\u0011|\u000e0\u001eA\u0019z\u000bjSD\u001do\t0\u040d";
        objectArray[81] = "O:+\u0019\u0010\u0010M$bz\u001b\u000bR!4\u0004\u0002MF\u001b8V\u0019\u0014";
        objectArray[82] = "#h\\hEm!v\u0015\u000bNv>sCuW0*";
        objectArray[83] = "2\u0014-A\u0017\u0010,\u001c7\u000et\u0004(Q\u001eNM\u0017!";
        objectArray[84] = "\u0010|!d\u00145\u001ct /]9\u001c~!%\u001dt\u0010| &\u00169\u0007=\u0000#\u0000.\u0000";
        objectArray[85] = "\u0019tQ\u007f,%\u0005nS#61\u0015m\u0018229\u0013hB\u007f7=\u0006j\u0018#;>\u0012cD\u007f\u012f";
        objectArray[86] = "\u001fb8\u0018?\t\u0003x:D%\u001d\u0013{qU!\u0015\u0015~+\u0018,\f\u0019>*B$\u0010\u0003>\u000fZ,\u0005\u0015b\nB$\u0010\u0003";
        objectArray[87] = "\u0004#&\\0_2\u0006&\\'\u0003>\t<\u0017'\u001d>\u001c;fuCkT";
        objectArray[88] = "\u007fQ\"c\u0011\u0004Vh>y\u0013XL|.zXIKo(?\u0005OPi$\u007f\u0011\u0004wx9e\u001fDC&";
        objectArray[89] = "kZrj\u0005Y`Uc%oZtYhn";
        objectArray[90] = "VK%@TUHC?\u000f\u001cURI'H\u0015N\u0012h<N\u0016E]D\u0000T\nPPC6S";
        objectArray[91] = "W.\u0002\u001dS\u000eK4\u0000AI\u001a[7KPM\u0012]2\u0011\u001d@\u000bQr\u0003V@\u000fM.\u0000\u001dL\u0014\\)\tV\u000f6W8\u0010_D";
        objectArray[92] = "C\u000f\u0013\u0000\u0002\u0019j6\u000f\u001a\u0000Ep\"\u001f\u0019KTw1\u0019\\\u0016Rl7\u0015\u001c\u0002\u0019K&\b\u0006\fY\u007fx";
        objectArray[93] = "B\u001d6[@,^\u00074\u0007Z8N\u0004\u007f\u0016^0H\u0001%[S)DA7\u0010S-X\u001d4[_6I\u001a=\u0010\u001c\u0014B\u000b$\u0019W\u001aL\u001b4\u0012]+T";
        objectArray[94] = "\u0005pxn]\u0001\u0019jz2G\u0015\ti1#C\u001d\u000flknN\u0004\u0003,z6J\u001a\u001eq12J\u001a\u000egmnj\u0002\u000flk\u0012J\u001a\u000egm";
        objectArray[95] = "iD(@21u^*\u001c(%e]a\r,-cX;@!4o\u0018<\u001730c[a(/*rE";
        objectArray[96] = "j10_./j1'\u0003\" pz'\u001d\"5w\u000bvEp";
        objectArray[97] = "&|/)H\u001a:f-uR\u000e*efdV\u0006,`<)S\u00029bf\u0211";
        objectArray[98] = "1'~\u0005/\u0018-=|Y5\f=>7H1\u0004;;m\u0005<\u001d7{kN3\t;'7b\u000f\b01|Y8\u001fm\u0011";
        objectArray[99] = "YmM>\u0014kYmZb\u0018dC&Z|\u0018qDW\r!A6";
        objectArray[100] = "\u0004|nPO|\u0004|y\fCs\u001e7y\u0012Cf\u0019F(J\u0013";
        objectArray[101] = "eb\u0016i8\u0006yx\u00145\"\u0012i{_$&\u001ao~\u0005i+\u0003c>\u00043#\u001fy>&(8\u001fnE\u0005.&\u0000";
        objectArray[102] = "$;e\u0013y\u0010$;rOu\u001f>prQu\n9\u0001&\b#";
        objectArray[103] = "!g\u001f\n^\u0006=}\u001dVD\u0012-~VG@\u001a+{\f\nM\u0003';\u001dRI\u001d:fVVI\u001d*p\n\ni\u0005+{\fvI\u001d*p\n\u0016h";
        objectArray[104] = "hm\u001e}z\u0019=9BbC\u01caS~J<|F.`\u0017~)";
        objectArray[105] = "i\b x[ChK9eZs5\u0018=c\u0000\u001f\u0007Ly9]si\b x[ChK9eZs`\u0004!x\u0015\u0014 N#}g";
        objectArray[106] = "3q<w\nve..z\u0017\u001b`%0q\u000b\u001b3):`\r\u007ff1ds]\u001bzy\"m\bud14`mgt)#n\u0000iq0#\u0010";
        objectArray[107] = ";iyoX=%4;:=;)-\f4E -\u0018!4Z?)=EnLz-0|*Q (Q:h\u0001\u007f!,$5C*D";
        objectArray[108] = "\u0000<x.eeUh$1\\\u04e3;+q0m2I6pb?";
        objectArray[109] = "N\t%\u001e3dOJ<\u00032T\u0012\u00198\u0005h8 M|^6TG\u0005$\u001e}3\u0007O&\u001b\u000fd\u0006\u0014?\u0017h$L\u0016:e?%\u0017\u000f6\u0002\u007fo\u0015\nD\\r5\fHt]1,\u0011ID";
        objectArray[110] = "\u001cp\u0014x\u001e7As\u0014+\u0015SD5?$\t/_'r=\u0007*C0\u0000 G=ANL1B:Dw\b,\u0018?%";
        objectArray[111] = " =,oT!uippm\u0128\u001bj\"kUar \"{\u001c";
        objectArray[112] = "\\7\\/XP\\/\b,:C\u0005+\u0002zSO<%\u0002jW)\\=\\~[\u0010\u0018 \u0006{:";
        objectArray[113] = "S\u0015qr\u0004j\u0003\b0jK\u0000\u0007\u000eqr\u001e{jJep@}Z\u0014b*B\u0000T\u00066r\u001b9\u0010\u001blwz";
        objectArray[114] = "\u0002{XOW\u0010\u001c3NB2\u0012\b#ZiN\u0004\u0013,J2Y\u0012\u001brN\nK\u0017\u001f;%\u0002C\u001e\t8BB\t\u001c\fJ\u0015CR\u0005\u0000-U\tP\u0000rp\u0018NN\u0015\br]\u000eM~B;EI@\u0019\u0002qGL2";
        objectArray[115] = "(\u0013y;T?!J'$\u000b[\u007fMt>]\f \u0015\"c1b.Qk!Cgu\u0012ed";
        objectArray[116] = "\u001e\"Z\u00120\u000f\u0003bM\u0010N\u0018\u000e!C\u0013\"*^m\u001dIq}Z0OK?\rS%LNp}";
        objectArray[117] = "\u000fU&)E\u001cY\n4$Xq[\n)N^\u000fW\u0010;#P\nN\u0010E";
        objectArray[118] = "2n\u000bO\u0014\u0000?8\u001c\rk\u0517[6CN\u0013\u00137;\u0015YQ";
        objectArray[119] = "BO]\u000f\u0015XK\u0016\u0003\u0010J<\u0015\u0011P\n\u001ckJI\u0005Wp\u0005D\rO\u0015\u0002\u0000\u001fNAP";
        objectArray[120] = "|\u00066^gc)RjA^\u0479GSb\u001fef$\u000f+J1&";
        objectArray[121] = "u\u0012MHf,u\n\u0019K\u0004+\"\r\n\u001dC;KW\u0006Jm4r\u0013\u001b\u0010hUu\u0012MHf,u\n\u0019K\u0004";
        objectArray[122] = "\u0003m\u0017G\u001f\r\\m\u0017H\u0014gUj\u0014t\u0012\u0016::\u0001\\E\u001a\nd\u0006\u0006Gg";
        objectArray[123] = "@1\u001b\u0003\u0001;B1w\u001e\u001c\"O7\u001b,Of\u0011owBOeE,\u001c\u0015\r`SP";
        objectArray[124] = "!@\\\u001b*<w\u001fN\u00167Qt\u0003V\u0003\u0017<s\u0005V\u001a\"5uy\u000f\r-*j\u001eOG//\u0018IN\u001c6#\u007f\t\u0004\u001e3Q(\b_\u0007?6hB]\u0002Mai\u0019D\u000e*!#\u001bA|to#\u0013C\u0017#-&\u0005?Fp-d\u0012ED5mgy\u0005A1-s\u0003\u0007\u0004q.\u0018\u0005A\u001d1/u\u000bD\u00041Q";
        objectArray[125] = "d(g)I,z`q$,.npe\u000fP8u\u007fuTG.}!qlU+yh\u001ad]\"ok}$\u0017 j\u0019*%L9f~joN<\u0014#'(P)n!bhSB*h =M{nuz8,reya&K2/{dT";
        objectArray[126] = "\nZ\u000e\u000e9\bOY\u000e\u0005llXP\u0012\u001cTV\r\u0007Id:\u0002PQ\r\u0004l\u0007V\tLd";
        objectArray[127] = ".A}2w <Dy{\u001cy>gpcz{E\u0013e0uy|Wxjp\u0018";
        objectArray[128] = "'QV\u0016-\u001f.\b\b\tr{p\u000f[\u0013$,/W\u000fFHB!\u0013D\f:GzPJI";
        objectArray[129] = "\u001b5\bSxL]n\u001eGev^s\u000fG}\u000eKs\u000bGm\u0007\"3[]z\u001dX1\u001e\u001dyv\u001b7]Kz\u001dLuX]\u0006L\u001fu\u001aJ|NZ5\u0019!";
        objectArray[130] = "\\\u0010\u001d$\nl\tDA;3\u01a6gG\u0013 \u000b,\u000e\r\u00130B";
        objectArray[131] = "Ux\u0018LbW\n)\rOwl\u0007/\u0010TOWUwI,!]P/IV'U\u000b7\u001c,";
        objectArray[132] = "u\u0003\u0011V{^rJ\u001bE},*_\u0013T\u0019\u0011%YYU)O\"\u0003[(";
        objectArray[133] = "p\u0012QWU)v\u001a\nO\u0000S'B\u0000T\u0005\u0004w\u001aR\nijx\u001f\n\f\u0013lpD\u0012Y";
        objectArray[134] = "\u001c l\b{_\u0015y2\u0017$;K~a\rrl\u0014&5W\u001e\u0002\u001ab~\u0012l\u0007A!pW";
        objectArray[135] = "R(,\u000f?1\u0007|p\u0010\u0006\u040ai+!\u001e~{\f)!r?2\n#'\u001fim\u0018.:rv:\u00149%\u001chr\u00024@Kgn\u0019$$\u001e\u007f0\nt@Bwk\u00126'\u0002=i\u0017Dp\u0003fp\u001b#0Idui";
        objectArray[136] = "\u00158H\u0006#\"\u0019>T\u0013@\n8\u001d*\u001c+/\u000f0E\u0010-3\u001a";
        objectArray[137] = "Y-hT\u007f`\fy4KF\u03febxoM>4\u0003z5\u0019;;b<{P $\u0010!;G\"Z\u001e?eU87\u0010:|UF";
        objectArray[138] = "\u001c\r\u000f34H\u001bD\u0005 2:EU\u0006\u000b;JY<C<lSD\u0005\u0007!6V%";
        objectArray[139] = "%5Vb@#/oZl.+9p1sH(9v\u0006d\u0015\bT5\u0014qJ*h|\u0005$\u00165T";
        objectArray[140] = "N)\nG\u001cz\u000b*\nLI\u001e\u0012)\u000fMAr tJ\u001d\u001d\u001eMy\u000fQMdO<OR&";
        objectArray[141] = "\u001c!]H\u0018\nIu\u0001W!\u02a3'\"PYY@B P5DB]tT\b^_Nu1";
        objectArray[142] = "\u001bKs.xW]\u000b5~yh\\\u0019hoq/Lp5,'\u0002^\u001bbn\"\u0014\"I7m \f\u001d\u000fw+p\r\"";
        objectArray[143] = "\u0019t\bHeM\u0000$\f[^\u001c\u000f58_\"\u0012\u001e8u\bdCY6\u000fT<\u000b\u0005I";
        objectArray[144] = "ar~iGlk(rg)d}7\u0019xMbl*$slbv\",xS\u000b)r{gM`mr-yY\u000b";
        objectArray[145] = "+\u0002\u0001 \u000f\u007f~\u001a_3_\u001bw\u000e\u00180\bwE^]lU$\u0012\u001e\u001b)\te`\u0003[>\u000b\u001b(^\u0018,\u0004a*\u001bX/o!/\u001f\u0018;\u0015#j_\u001bP\u0013es\u001f\u001a=\u001d`j\u001fd";
        objectArray[146] = "]\u001e\u00034G;P\u000b\u001d4?4I\u0016\u0010 S]Z\u0002\u0014~TeH\u0007\u00107?1A\u0010\u000f>Y<T\u000e\u000fF";
        objectArray[147] = "n\r~L\"3|\bz\u0005If|\u001c~\u00102\u000b8\b|N4;f\u000f&LI5t[~\u0015pqi\u0001{t";
        objectArray[148] = "s#\\m \\7#\ns47+a*e%Z,vd.~\u0007qe\u001er&O-\u001aZn~^+#\u001es$[J";
        objectArray[149] = "\u0018!\u0001\u0018nt\b5\u0012\t\u0002}\f'\u0019\u001enO]fBC?\u0018\r>\u000b\u00028h\u0019dF\b\u0002(\u0010;\u0002\u000behZ9\u0007y";
        objectArray[150] = "8\f^\u0017|B1U\u0000\b#&oRS\u0012uq0\n\u0007O\u0019\u001f>NL\rk\u001ae\rBH";
        objectArray[151] = "@TL\u0011\u0002\f\u0015\u0000\u0010\u000e;\u042a{\u0001\u0018P\u0000\t\u0018]Q\u0005TI";
        objectArray[152] = "eM?D$:\u007fP,EAiaR!\u0011\u0016>8\u0000t}$uz\u0006 @>hi\u0007";
        objectArray[153] = "\u0012?'liGGk{sP\u04b1),s-o\u0018T2.o:";
        objectArray[154] = "O\u0018X\u0012XKO\u0011]\u001eaM\u001cE[\u0011&]u\u001b\u001b\u0000\u001dX\u000f\u0019^@\u001e3O\u0018X\u0012XKO\u0011]\u001ea";
        objectArray[155] = "bX\u0002\u000e\u001c\\eXY\u0019~I3G=\u001f\u001a[3;^\u001f\u0015\u001c#\u000b\u0000\u0018O\u001e^";
        objectArray[156] = "59\u0012>}p(8@l\u0010\u0161Nb\u00005ycw&\u001do|\u000259\u0012>}p(8@l\u0010";
        objectArray[157] = "HDb8y\u001cJD\u000e%d\u0005GBb\u00177A\u0019\u001e\u000ey7BMYe.uG[%";
        objectArray[158] = "m7t!m58/*2=Q1;m1j=\u0003k(m6hTos;p-*n+i}`T+n(k/&6.?iQnkm-f+l.-.\rki*m:wi,jnQq/5*o<\u007f*,*\u0011";
        objectArray[159] = "LC:j\u0018\u0012\u001f[=atT\u0014A2\u007ft\u001e\u0002\\/a\u0013^H^*\u0013N\u0013\u000f@?iLVOCT#\u0005N\bN3cOL\r<";
        objectArray[160] = "#RBjE\u0018v\u0006\u001eu|\u035b\u0018\u000f\u0014'G]bSLo\u001b\"!\u0007Mp\u001bOwX_}\u0006\"h\u000fSj\u0019LvGEg|\u0012i^Ue\u001bR#\\P\u0017LSxE\\p\f\u0019z@.";
        objectArray[161] = "&w(7C\u001e\u007f7=x\u001dssh2m\u001f\u001eAf+z\u0016s/~/|\t\u0014o4-y{";
        objectArray[162] = "}hHV%h0u\u000bHN/lvzG(?lnUC\"T?{\u000bG/m{fQBN(\u007fkMP#&zrM.";
        objectArray[163] = "\u0006q\u0001}cFVl@e,,xU|-\u007fQVm\u0016}b\u0010N\"";
        objectArray[164] = "\u0003>#H(oVj\u007fW\u0011\u04c68i-L)/Q#-\\`";
        objectArray[165] = "<7\u000evH^x+S.9O;2\u0003/B\"\u007f&\u0001qD\u0012!![s9\u001c3u\u0003*\u0000X./\u0006K";
        objectArray[166] = "u+\u000bx\u00045<:^$\u001b\t4.\u0003~\u0007b0\b\u0003G\u0001s!9\u0002\u001cSt-/X,R742Y\u001cSy<*_$\u0016434\u000b\u001c";
        objectArray[167] = "\u007f`|Iqq}},F\u000fw{s-AcE,>p\u0016\u000fxzew\u001ceut25&";
        objectArray[168] = ";G#>\u001e\u0015n\u0013\u007f!'f\u0000\u0010-:\u001fUiZ-*V";
        objectArray[169] = "\u0011d;<\n*\u000by(=oy\u0015{%i8.L(y\u0005\ne\u000e/$8\u0010x\u001d.";
        objectArray[170] = "\u001d,sSF]Hx/L\u007f\u0085&y'\u0012DXE%nG\u0010\u0018";
        objectArray[171] = "Hq-\u0014uB\u001d%q\u000bL\u0450s$yUwG\u0010x0\u0000#\u0007";
        objectArray[172] = "!!j\u0000\rB!,iQ_!d8gZ\u001dEq>c<_\u001f#(rW\b]&>\u000e\u0005X\u001ar>eR\u001a\u001fdB7X]S),nF\bBcB";
        objectArray[173] = "j@\n]\nX=^\u001e\beG`J\u0017\n2\u0013:\u0018IVeEdU\b\\\u0015Q>\u0018\u0002";
        objectArray[174] = "L?<j\u001a\u001fA*\"jb\u0010X7/~\u000ey\u001d&)\"\u001fIC!s b\u0015P10`\u0004\u0018E/0\u0018";
        objectArray[175] = "5bu]\u0016w|+}S\u0001\u0007W\u0005U}8L\f`'H\u0005h|)n@\u000b\u007f";
        objectArray[176] = "b_8\"&:'\u00127<r\u00025N%8qUb\u0014tg\u001d;e\u0014\" vl'\u00114";
        objectArray[177] = "a\b\u001d\u00036/'H[S7\u00106W\u0005V.N1W\u001fRR)f\b\bC9~$\r\u001e?";
        objectArray[178] = "{-a&kn{ bw9\r:3~zEd>4dj\u00004!*9qc4,)h#\u0000";
        objectArray[179] = "\u0002\u001dAwtk_\u0010Hvs[^\u0001O&r7lU\u0002z,k;UL>n2QSX/m7;";
        objectArray[180] = "nh\u001e;D\u0019z2S1~\u0002eh\u0014\u0017EU3\rQ)\u0015S\u007f=\u000f.OQ\u0002";
        objectArray[181] = "<LlxiF?\ni!/\"j]qE9XyQdy\fCnSv\u001di\u001c>Zqv>^;L\r";
        objectArray[182] = "\"wX\n^ ) \u0000\nct,}\u0003\u00194#r*[u\u0003v/{[\u001a\u001a}?-";
        objectArray[183] = "S;Y\f!9\u0006o\u0005\u0013\u0018\u0174h2S\u0015hf\u000bkJ\u001dd";
        objectArray[184] = ",sJV?.6nYWZ}(lT\u0003\r*q<\fo?a38UR%| 9";
        objectArray[185] = "1spU\u0004@/.2\u0000aF#7\u0012\u000b\u001a\\$*(\u000b\u001dLNr5\u0016\u0019Cs.,\r\u0001LN4tV^X3*)\u0014\u000b=";
        objectArray[186] = "\u001e\u0000\u001cW\u0015q\u0014Z\u0010Y{}\b]FQ\u0000\u0016\u001d\b\u001eS\u0006+\u0000\u0003HD{";
        objectArray[187] = "P'I4Oc\u0000:\b,\u0000\t#\bp\u001an\tP'I4Oc\u0000:\b,\u0000";
        objectArray[188] = " #[6)Q *^:\u0010H|f{1tTw\u001a\u001felUq`\u001d ,V\u001a";
        objectArray[189] = "j!\u000fL\u000eUi,\u001c\u001bC9/z9\\HP\"\u001dILX\bc}\u0014^NV)\u001dILX\bc}\u0014^NV)\u001d";
        objectArray[190] = "- Tm\"\"/ 8p?;\"&TBl\u007f~~8h->$?Jum)&A";
        objectArray[191] = "C/]\u00160\u001f\u0016{\u0001\t\t\u056fxz\tW2\u001a\u001b&@\u0002fZ";
        objectArray[192] = "\u0019\u0007A+\u001bH\u001aY_ \u0010uZ\u000fD4\u000f\u000eMbTd\u0014\u001fK\u0019YhI\u000e \f\u00078\u001f\u001e[\u0001\u000be\u000eu";
        objectArray[193] = "tk\u001fT-e(3W\bRz(-O\b>Hxo\u0011PR~'6JPhx>4@o";
        objectArray[194] = "`\u0003@Naz7^ADb\n6\u000b\u0001lc{Y[\u0014D4wi\u0005\u0013\u001e6\n";
        objectArray[195] = "}9\u0017\u001cw4(mK\u0003N\u04cdF0\u001d\u0005>k%i\u0004\r2";
        objectArray[196] = "\u0010K\u0001?}\u0014\u0012\u0011U:ruBZ\b.o\u0018)\u0019\u000e#k\u001bH\u001bTwn\u0014)";
        objectArray[197] = "\u00137^+#\"\u0017pK*(\u001dp\u0001h\u0006\u001cG*uU:0o\u0015q\u0012/1d";
        objectArray[198] = "\u000eX43|v\u0013Yfa\u0011\u047au\u0003&8xeLG;b}\u0004\u000eX43|v\u0013Yfa\u0011";
        objectArray[199] = "#\u001br\\\u007fm%\u000fc_z\u0007\u007f\tvGqkM[3\u001e+9\u001a]wFm;*\\4_p:\u001a";
        objectArray[200] = "_GUd\u001b\u0019B\u0007Bfe\u000eODLe\t<\u0019\u0001\u0011=Uk\u001cI\u0016k\u0004RXTLne";
        objectArray[201] = "\u001eC\u0013t[^HF\u0015,\u001a>B@\frFRp\u0014H\"\u001c\u000e'\u0017Mn]U]\u0015\b.^>LA\u0019*J\u0006^D\u001dc!";
        objectArray[202] = "w\u00112yf\f{\u0017.l\u0005#Lz3kg\u001aw\u0015?m{\u000f";
        objectArray[203] = "+ V2]81=E38k/?Hgo<vl\u0015\u000b]w4kI6Gj'j";
        objectArray[204] = "czxnk(nofn\u00132hQzfr(`\nmpzvd2\u007fu~?\u000f";
        objectArray[205] = "q7XWinem\u0015]S{p.JK?I!j\u0010\u0016k\u001e$=KV\"#-lE^2\u001e##\u0010E2'g>J@S";
        objectArray[206] = "\r:Cct\u007f\u0005\u007fWbx@k@n\u0003D@\r:Cct\u007f\u0005\u007fWbx";
        objectArray[207] = "\u0017\u0005E<!:N\u0019^gB\u051ap\rN4z>H\u001fK03U";
        objectArray[208] = "l\u000fg?\u0000]?\u0017`4lMS\u001be/T\nk\t`+\u001da8\u001c`~\u0007Y*\u0019d7l";
        objectArray[209] = "\u00171\u001cLk}Be@SR\u00aa,f\u0012Hj=E,\u0012X#";
        objectArray[210] = "O\u000fI4p8\u001a\u0017\u0017' \\\u0013\u0003P$w0!S\u0015x,lvWO ,7\u0015WB#}ev";
        objectArray[211] = "]Yr<<K\b\r.#\u0005\u014af\u000e|8=\u000b\u000fD|(t";
        objectArray[212] = "tX|$\u001f\u0013iY.vr\u03a5\u000f\u0003n/\u001b\u00006Gsu\u001ea1L%|\u0013XuQ\u007fyr_~\u0007vtK\u001bc]s\u0015L\u00105T~,\b\roQ\u001f+\u0003[f\\&o\u001e\u0001c=dp\u0011PbOyqC\u0002\u000f";
        objectArray[213] = "{VjWGee\u001e|Z\"df\u001bYMDwK\nvEBw\u000bWfJYyl\u0017,H\\\u000b";
        objectArray[214] = "\u0014V5\u001d[vA\u0002i\u0002b\u00bd/\u0001;\u0019Z6FK;\t\u0013";
        objectArray[215] = "6S\u0001RA\u0005c\u0007]Mx\u03c7\rZ\u000bK\bZn\u0003\u0012C\u0004";
        objectArray[216] = "\u0002u\u007f\ff6Khg\u001a7_Tjx2,6Cge\u0016-_\u0002fa\r6;W~?\u001ef_";
        objectArray[217] = "v\tDmp\u0012!\u0017P8\u001f\r|\u0003Y:HY&Q\u0004g\u001f\u000fx\u001cFlo\u001b\"QL";
        objectArray[218] = "6\r\u0010J`\u0015r\u0011M\u0012\u0011\u000e2\u0019\u0015\u0011x\rHOI\u000bm\u00022M\fKni";
        objectArray[219] = "\u0003VZ+~1\u0004V\u0001<\u001c\"SY`.v\u0010RIG2z$D5\u0002)b9^N\u0003?l+]5G-}7AXI(d7?";
        objectArray[220] = "S\u001fD{sLQ\u001f(fnU\\\u0019DT=\u0011\u0007D(:=\u0012V\u0002Cm\u007f\u0017@~";
        objectArray[221] = "U*\f1\u00067\fj\u0019~XZ\u0012;\u000f|S\u001d\u0002R[p^!\u001e5\u001b:\\$lk\u0013f\u000eb\u00012SsA<l";
        objectArray[222] = "s\b;\u0013b#zQe\f=G$V6\u0016k\u0010{\u000ebB\u0007~uJ)\tu{.\t'L";
        objectArray[223] = "&R\u0000_/\u0004s\u0006\\@\u0016\u03c7\u001d\u000fV\u0012-AgS\u000eZq>m\u000e\u0015G,Fm^SC\u0016";
        objectArray[224] = "u88qY\u001f ldn`\u03fbN12h\u0010@-h+`\u001c";
        objectArray[225] = "=.\bK^|#f\u001eF;} c.JAs+p*WWn-\u001f\u001eZR*&'\f_VcM/\u0004V@`*oNTE\u0012";
        objectArray[226] = "\u000b\u0003MAMs\u0015^\u000f\u0014(a\u0019G/\u0017Ls\u0019a>4(4IG\r\u0015R6\f\u0007\u000e~";
        objectArray[227] = "NHmh\u001f:\u001b\u001c1w&iu\u0019q(Mb\t_`*M\u0000HT<~D|\u000eE>~&";
        objectArray[228] = "yVh:;W&Vh50=/Qk\u000b=A\u001eUs76=z\u0001k60GxD+5[";
        objectArray[229] = "]k6B#j\b?j]\u001a\u0516f<8F\"*\u000fv8Vk";
        objectArray[230] = "b\u0017_]`K>O\u0017\u0001\u001fT>Q\u000f\u0001sfj\u0012QV%1j\u0013T\fcZ=QQ\u001a\u001f";
        objectArray[231] = "\u0018m@)8u\\m\u00167,\u001e@/5=1{PTIal%^.\u00159$y!j\ta5\u007f\u0018.\u0014;0\u001e";
        objectArray[232] = "+y:u\u001bvqxi)M\u0015\u04b2\u0007j/O\u007fnl=mJi\u0012";
        objectArray[233] = "\f\tl^.)Y]0A\u0017\u03927^bZ/i^\u0014bJf";
        objectArray[234] = "!o/6\u0002]</84|J1l67\u0010xa/fjB/e.f,\u0005Dgj)3\u001e/bal9\u001d\u0016&|6<|";
        objectArray[235] = "\u0019D\"Foo\u0010\u001d|Y0\u000bN\u001a/Cf\\\u0011Bz\u0018\n2\u001f\u00060\\x7DE>\u0019";
        objectArray[236] = "ry\n\nHHf#G\u0000r]s`\u0018\u0016\u001eo\"$BKO8'#\u0005\u0003\tJ\"xF\rL8 mB\u0018\u0013\u0001dp\u0018\u001dr";
        objectArray[237] = "K[\u001f\u0018j\u001fI[s\u0005w\u0006D]\u001f7$B\u001b\u000bs\u001de\u0003BD\u0001\u0000%\u0014@:";
        objectArray[238] = "9\u0001#zk.+\u0004'3\u0000j(\f/Bkz;U!zy\u007f?\u001cJ";
        objectArray[239] = "-OB\u001d\u001cEx\u001b\u001e\u0002%\u049b\u0016\u0018L\u0019\u001d\u0005\u007fRL\tT";
        objectArray[240] = "/\u001cuQuj=\u0019q\u0018\u001e.#4{\u0016s(\u000f\u0019g\u0004\u001e9(\u0019$\u0002&+-\u001dmi";
        objectArray[241] = "AJ:\u001c\u0018\u0007\\\n-\u001ef\u0010QI#\u001d\n\"\u0003\u0004}FfLRV%\u0000\u0006\u001aWP}Af";
        objectArray[242] = "HRlC\u0005'\u0014\u001b9\u0017ED\u0010\f;\u0002W!\u001c\f,\u0011^DA\u001b0\u0003H#\u0001Q2\u0006:}IVkGY!\u0000\u0003?\u0007:";
        objectArray[243] = "\u0015\u00109C\u007fK\u001c\u0005:F0;I\u0010)\u001ciW{@jA5\n,D9\u0004i\u000b\u001d\u001c8\u00015I,";
        objectArray[244] = "#{^,2\u0018~x^\u007f9|u(DX)\u0006s/Yp5\u0000kEEk-\u001ad7X+:\u0018\u001a|\u0006/>\u0000q+D*(|";
        objectArray[245] = "m|\u0004y@T8(Xfy\u046fV+\n}A\u0014?a\nm\b";
        objectArray[246] = "J.\u007f/\u0001m\u001fz#08\u045dqyq+\u0000-\u00183q;I";
        objectArray[247] = "X\u001d\f\u0001UlJ\u0018\bH>*Z\u0015\u0018Ty:3L\fR\u0004)\u0003\u0012\u000b\b\u0006TX\u001d\f\u0001UlJ\u0018\bH>";
        objectArray[248] = "\u000362@\u0003\fTk3J\u0000|U>s\u007f\u0005\u0018G>\u000f\u001c\u0005\u0017\u0000.?B\u0002M\u0002S";
        objectArray[249] = "\u000be-z-W\u000bh.+\u007f4Ja1\u0003/HHg9F\u007fWV:\"%\u007fZUkpF";
        objectArray[250] = "YfUH+H\f2\tW\u0012\u0558b1[L*\b\u000b{[\\c";
        objectArray[251] = "NMJf'P\u0012[\u0011e)>\u0018]\\I:E\u000bWEL X\u000bjMd+S\r]Z\u00027\u000f\nMEl)G\u001c@ ";
        objectArray[252] = "B\f\u001ez\u0006q\u001f\u000f\u001e)\r\u0015\u001aI18\u0005r\u00012\u0005=\u0019s\u0005@\u0018}\u000eq{\f\tx\ttBH\u0014\"\f\u0015";
        objectArray[253] = "}L\rdFA`M_6+]\u0006\u0018Te\u0010L|D\f-L38XT<J\n|E\u000e9+";
        objectArray[254] = "\u007f1#\u00055\u0011rwr\u000fI\u0018d=\u0018Tt\u0001q&bV1ArM\"S5\u0001f7 \u0016u\u0002\rw%\u00125\u0016wu`R6}";
        objectArray[255] = "+<\u0018,L|6|\u000f.2k;?\u0001-^Yir_q20'y\b+\u000bt:#\rJ";
        objectArray[256] = "LLfI#E\u0019\u0018:V\u001a\u011cw\u001bhM\"\u0005\u001eQh]k";
        objectArray[257] = "bbeno|o4r,\u0010\u013b\u000bb&&+oq>~nw\u00101n`j{j3+ i\u0010";
        objectArray[258] = "-6\u007f\u001d\u001d\u001307-Op\u02dcVmm\u0016\u0019\u0000o)pL\u001ca-6\u007f\u001d\u001d\u001307-Op";
        objectArray[259] = "13(G&\ndgtX\u001f\u012c\nd&C'Jc.&Sn";
        objectArray[260] = "x$8xP\u0011(#%?T/;33a\u0015S,$\u0007m\u0012S 83{n\u0016; .a\u0015\u0017-.<bnS?? ~\u0003]:& \u0000";
        objectArray[261] = "EUAe\u001bzG\u000f\u0015`\u0014\u001b\u0004CY\u001dHr\u0017\u0004X-\u0016uM\u0006% \u001cpFC\u0015~\u001b*D>\u001blOr\u001d\u0007_q\u0015w|";
        objectArray[262] = ")\t\u001c\u0012$_3\u0014\u000f\u0013A\f-\u0016\u0002G\u0016[tDY+$\u00106B\u0003\u0016>\r%C";
        objectArray[263] = "{e}x\u0017B.1!g.\u01c2@2s|\u0016\u0002)xsl_";
        objectArray[264] = "\u0012(rVH-J)w\n\n\u001cJ8gK\u0011`L>\n\bInU&x\u000f\u0000dF \n";
        objectArray[265] = "4shJ\u0005e?$0J81:y3Yofd+m5\u0001=1i+K\u0000ecdf";
        objectArray[266] = "L)]sn\u0017DlIrb(/^}O*\u0012\u0019/Lp\"W\r.@";
        objectArray[267] = "6nn,\u0018744:)\u0017Vqln)\u001b-\u000fk75\u001c=tf;h\rV";
        objectArray[268] = "\u0019aRF\u001dZEw\tE\u00134OqD|\u0014RAx\\K3SF`bO\u001bXMfUX}D\u0011aEG\u0013ZYwH\"";
        objectArray[269] = "5uCKSP8y\u001eZ8B7$\"\u001cQ@a5\u0012BV\u001acH\u001cP\u0002B:qXMXG[";
        objectArray[270] = "AvKd_!C,\u001faP@\u001bp^G\\<x$CdVpI|Ba\n2x";
        objectArray[271] = "zn\u001bTf,?{Q[\u007fG-`\rYk\u0010~8]\u0000>Gzn\u0001Gvzs?\u000fOf";
        objectArray[272] = "M\f\u001eK\u0011!\u0013\u000e\u0006RC\u001e\u001a\r\tPEIIP]\u0005\u0017\u001eMRTHPuO\u0016\u001bWK";
        objectArray[273] = "0Ho9Q&y_sk;7%^X?^5\u0006Ed\u001b]$)^oV\nbx\u0019a,V:0E\u001e=W1pI&/R59\"";
        objectArray[274] = "(sBe\u0010\u0016}'\u001ez)\u0217\u0013&\u0016$\u0012\u0013pz_qFS";
        objectArray[275] = "b`5\u0000)<\u007f \"\u0002W+rc,\u0001;\u0019 .r^Wpn%%\u0007n4s\u007f f";
        objectArray[276] = "0rd:?\\:(h4QT,7\u0003+7W,14<kwAr`%6\\,$?7;AA";
        objectArray[277] = "Ip@\u000e9\u000bDe^\u000eA\u0004]xS\u001a-m\u001f=B\u0000*\u0017\u001dx\u0002\u0003A\u0001U~L\u0004'\f@`L|";
        objectArray[278] = "H[M\u0001<YO\u0017\u0016W&e\u001eGW\"%\u0019\u0010VJ\u00028>\u0016PW\u0002/e\u001f\u0017J\u0005(\u001e\u0012\u001b\u0017\u0014C";
        objectArray[279] = "o\u001bD(\u0017yy\bA$-%\u0017\u000fQ-\u0015b/\u001dT)\\\t|\bT|F1n\rP5-";
        objectArray[280] = "<U&)c/z\u000e0=~\u0015y\u0013!=fml\u0013%=vd\u0005Pr7!h:X7# d\u0005Su'a~\u007fQ0gb\u0015<S$g`*4\u00160fl\u0015";
        objectArray[281] = "\u0004)|YX\u0013\t'+\u001bb\u001e\u0014)w\u0005\u000b\u001dn\u007f+\u001f\u001e\u0012\u0014}n_\u001dy";
        objectArray[282] = "\u0010A8W\u001cU\u001a\u001b4Yr\\\u0006\u001eyPr\u000b\u001c\u0012aK\u001cW\nIbEr";
        objectArray[283] = "?bt<n\\\"c&n\u0003\u03caD9f7jO}}{mo.zv-db\u0017>kwa\u0003U!d&`qH 6t\r";
        objectArray[284] = "WJM%\u00145TG^rYY\u0007\u001a^O\u00150\u0005LO\u007fK7_N2qYc\u0007\u0017\u000b5D9\u0002v";
        objectArray[285] = "%@~\u001f&<p\u0014\"\u0000\u001f\u0103\u001e\u0017p\u001b'|w]p\u000bn";
        objectArray[286] = "Q\u0004Iy\\\u007fLD^{\"hA\u0007PxNZ\u0011K\u000e.\u001e\r\u0015E\u0000c[f\u0017\u0001O|@\r\u0011\u0012[%_=O\u0015\u0001'\"";
        objectArray[287] = "H+V]8\u0005UkA_F\u0012X(O\\* \u000em\u0012\u000b~w\u000fiSG-\r\r,\u0013DF";
        objectArray[288] = ".`]\roej|\u0000U\u001eB\fQeqU\u0019.`]\roej|\u0000U";
        objectArray[289] = "#Z6e\u0001c.Vktjy1\n-f\u0016\u007f7gn>\u0018f/\u0015iw\u0012u)g";
        objectArray[290] = ".\nciR=t\u000b05\u0004^\u02fet3sT:x\u0017ir\u0007f.";
        objectArray[291] = ")$;R7Z|pgM\u000e\u040d\u0012-1K~\u0005qt(Cr";
        objectArray[292] = "\u0001uU;\u0010%Ei\bca\u0015.KxC \u0012\u007fsIb\\(\u00037U?\u0004";
        objectArray[293] = "\u000e\u001eWX\u0017$RF\u001f\u0004h;RX\u0007\u0004\u0004\t\u0002\u001a]Shd\u0002X\u001b\b\u0012fG\u0018\u0018c";
        objectArray[294] = "wM\u001e-r\u001f\"\u0019B2K\u0181L\u0018Jlp\u001a/D\u00039$Z";
        objectArray[295] = "\u001e>jbV\u0001\u001c#:m(\u0007\u001a-;jD5M`f<(XJ-'fRZ\u000fm$\r";
        objectArray[296] = "\bD:q\u0007C\u0000\u0001.p\u000b|{:\u001f\u00069|\bD:q\u0007C\u0000\u0001.p\u000b";
        objectArray[297] = "\u0016405gY\u001693d5:T<=ma:\u0016iocpQA+ju\f\u0003\u0011l>ugTSi(\t5^\u0014%egl@A4/\t";
        objectArray[298] = "}9g\u0004XS(m;\u001ba\u0236Fl3EZV%0z\u0010\u000e\u0016";
        objectArray[299] = "6;9\feCcoe\u0013\\\u0279\rl7\bd\u0003d&7\u0018-";
        objectArray[300] = "\u001cv?a\u000fX\u0001}ivr\n\u0003;M\u007f\u000e\u0004\u00126K~\u0016\u0002\u0014G1#B^\u0011=m{\n\u0002n~;p\u000e\n\u001e7rx\u0000\u001dn~:uN\u0018Qv\u007faO\u0014n";
        objectArray[301] = "\u0010\u00176@\u00137ECj_*\u01a6+@8D\u0012wB\n8T[";
        objectArray[302] = "\u000f%5GL\u0004\u0004rmGqP\u0001/nT&\u0007_}18HO\u0012sk\b\u0015B\u001brl";
        objectArray[303] = "aVI\u0002A=7SOZ\u0000]7UV?G'9^EdP11\u0000A\\B45I*";
        objectArray[304] = "[d_i\"'\u001e)Pwv\u001f\fuBsuH[/\u0013-\u0019&\\/Ekrq\u001e*S";
        objectArray[305] = "L\u001eI\u007fFXA\u0012\u0014n-_EjRoDR\"\u001aB\u007f\u001c\u0013BGPiBY\"\u001aB\u007f\u001c\u0013BGPiBY\"";
        objectArray[306] = "cT\u0001{\u001e|6\u0000]d'\u01b9X\u0001\na\u001a7#\u0004\u0004~C&";
        objectArray[307] = "D\u001d0\u0017\u0006\u000f\u0011Il\b?\u051d\u007f\u000edV\u0000P\u0002\u00109\u0014U";
        objectArray[308] = "Z\f\u0001ZMAWJPP1HA\u0000:\u0001@MS\u0002]A\nOVp\n@QVZ\u0017J\nSS(@KQJ_O\u0000\u0001SO-";
        objectArray[309] = "d&<\u0007\u0001v1r`\u00188\u038d_5hF\u0007)\"+5\u0004R";
        objectArray[310] = "d]mU\u0012\u00051\t1J+\u0145_\ncQ\u0013E6@cAZ";
        objectArray[311] = "w)F3&(>>ZaL7i?Z&41k*K1\u00010s\"K-\u0012;dC\u0006f|mp9Z>41\u000fz\tg&*d-Kb0V6>V'pf7}O:qV";
        objectArray[312] = "\u0016M5\u001a\u007f\u0000HGe\u001f\u001e\u0395w^j^f\u0007\u000e\fr\t!";
        objectArray[313] = "b^NJ\u001d\u001ep[J\u0003vDnSAr\u0012\u0019hVNK\u0004AyW'\u0016\bHf\u000e[\u0014\u0017A02L\u001e\u001f\u001eb\n^\u001b\u001bW\t";
        objectArray[314] = "\u000f'%KJZZsyTs\u03a34p+OK\u001a]:+_\u0002";
        objectArray[315] = "w,\u0004\u000fSsm1\u0017\u000e6 s3\u001aZaw*`C6S<hg\u001b\u000bI!{f";
        objectArray[316] = "\u0011\u0003+\u001fsfE\t,Kr\t\u03c8es\u0013!tT\u001brKsy\u0019e";
        objectArray[317] = "Wc6d&\u0005\u000bkql\u001a]\\{)jvo\u000b7v4\u001aYS`,2 _Jb&\rsW\u0000h7nqJPgI";
        objectArray[318] = "\t\u0019f]\\'_FtPAJ\\ZlEa-MFiWW\u0010]KyS]%TM\u0005\nJ*KRbJ\u0000(N 5K[1BGu\u0001Y40\u0010tZ@8WP>XEJ\u0000QeAI-@\u001bgD;zA@~H\\:\u000bB{:\u0002t\u000bJyQU6\u000e\\\u0005\u0000\u00066LK\u007f\u0002CvO ?\u0007G6[Z=B\u000750\\{[G4]R~BGJ";
        objectArray[319] = "\u0016\u0005sJ|n\u0014_j\u001e<\u0010@\u000erf|uH\u0019USo{L\u0018\u000e@g|W\u0013kBg\u0010A^oEmkLR2T\u0006";
        objectArray[320] = "wV]~;\u0002u\f\t{4c#[E|4\u000e5=W;4\t%FZ7i\u0018N";
        objectArray[321] = "\\\u00100WF#\tDlH\u007fcgMf\u001aDf\u001d\u0011>R\u0018\u0019^E?M\u0018t\b\u001a-@\u0005\u0019\u0017M!W\u001aw\t\u00057Z\u007f \u0006\u0019,J\u001bu\u001eG?\u001a\u007fe\u0019\u001d T\u0012k\u001c\u0004 *";
        objectArray[322] = "-o\u0011_ /!i\rJC-7y\u001aB8@sm\u0018\u001c>p-jB\u001eC~?>\u001aGz:\"d\u001f&";
        objectArray[323] = "e6\u0017#.!ms\u0003\"\"\u001e3a\u0007E\u001cT\\6Fc/u&4\u0003#,\u001e";
        objectArray[324] = "'4G{af>?W-]g&5A|\n2vd\u0019\u0010;m81\u0019-ge\u007f9";
        objectArray[325] = "\u001e(8U&TK|dJ\u001f\u03a5%\u007f6Q'\u0014L56An";
        objectArray[326] = "UJ:kj\u0006OW)j\u000fUQU$>X\u0002\b\u0007xRjIJ\u0001%opTY\u0000";
        objectArray[327] = ")\u0000>Rq\u0015+ZjW~tk\n(G\u001fN-\u0017&AeLhW%*";
        Object[] objectArray2 = objectArray;
        objectArray[328] = "\rIbC\u001bvHY2@+.\u001c <X\u00144J\u001a7\u000fL4";
    }

    private static Class calcClass_922(long l, long l2) {
        Class<?> clazz = null;
        int n = Nametags.calcInt_1286(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Nametags.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2766(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2767(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2768(long l, long l2) {
        int n = Nametags.calcInt_1286(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Nametags.calcClass_922(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Nametags.calcClass_922(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Nametags.calcField_2766(clazz3, string2, clazz2)) != null) {
                    Nametags.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Nametags.calcField_2767(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Nametags.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Nametags.calcClass_922(536957434325556L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2766(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2767(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2768(long l, long l2) {
        int n = Nametags.calcInt_1286(l, l2);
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
                clazz3 = Nametags.calcClass_922(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Nametags.calcClass_922(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Nametags.calcMethod_2766(clazz, string, clazz2, n2, classArray2)) != null) {
                        Nametags.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Nametags.calcClass_922(536957434325556L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Nametags.calcMethod_2767(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Nametags.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Nametags.calcClass_922(536957434325556L, 0L);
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

    private static MethodHandle calcMethodHandle_922(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c6' || c == '\u00dd' || c == 'i' || c == 'a') {
                field = Nametags.calcField_2768(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00dd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Nametags.calcMethod_2768(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1288(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Nametags.calcMethodHandle_922(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1472(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Nametags.class, "calcObject_1287", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Nametags.class, "calcInt_1285", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Nametags.class, "calcObject_1288", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

