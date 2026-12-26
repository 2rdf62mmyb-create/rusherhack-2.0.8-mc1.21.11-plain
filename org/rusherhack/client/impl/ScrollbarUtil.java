/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.projectile.hurtingprojectile.Fireball;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.Vec3Util2;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractArrow;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.NullSetting;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ScrollbarUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final NumberSetting<Integer> numberSetting;
    private final ColorSetting colorSetting;
    private final NullSetting nullSetting;
    private final BooleanSetting booleanSetting_8;
    private final BooleanSetting booleanSetting_9;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ScrollbarUtil() {
        long l = longValue ^ 0x3D607D1C305DL;
        ScrollbarUtil scrollbarUtil = this;
        long cfr_ignored_0 = 0x52D94B342ABAE21L ^ l;
        long cfr_ignored_1 = 0x34A042C94B70A894L ^ l;
        super("Trajectories", "Draws a line to where projectiles will land.", ModuleCategory.RENDER);
        ScrollbarUtil scrollbarUtil2 = this;
        long cfr_ignored_2 = 0x19CD0712110BA87DL ^ l;
        scrollbarUtil.booleanSetting = new BooleanSetting("Prediction", (2 ^ 3) != 0);
        ScrollbarUtil scrollbarUtil3 = this;
        long cfr_ignored_3 = 0x4542F05C49D5B934L ^ l;
        scrollbarUtil2.booleanSetting_6 = new BooleanSetting("Others", (2 ^ 3) != 0);
        ScrollbarUtil scrollbarUtil4 = this;
        scrollbarUtil.nullSetting = new NullSetting().calcNullSetting_12(5 >> 2, 5 >> 3, 3 >> 2, 5 >> 3, (3 ^ 3) != 0).calcNullSetting((3 ^ 3) != 0);
        ScrollbarUtil scrollbarUtil5 = this;
        long cfr_ignored_4 = 0x6AE44A205C01AF56L ^ l;
        scrollbarUtil.booleanSetting_3 = new BooleanSetting("AirBorne", (4 ^ 5) != 0);
        ScrollbarUtil scrollbarUtil6 = this;
        long cfr_ignored_5 = 0x45ABF160395362DFL ^ l;
        scrollbarUtil.booleanSetting_2 = new BooleanSetting("Arrows", (2 ^ 3) != 0);
        ScrollbarUtil scrollbarUtil7 = this;
        long cfr_ignored_6 = 0x2F084E61EFF37357L ^ l;
        scrollbarUtil.booleanSetting_4 = new BooleanSetting("Fireballs", 3 >> 1);
        ScrollbarUtil scrollbarUtil8 = this;
        long cfr_ignored_7 = 0xBE38A745CBB00C7L ^ l;
        scrollbarUtil.booleanSetting_7 = new BooleanSetting("Pearls", (3 & 5) != 0);
        ScrollbarUtil scrollbarUtil9 = this;
        long cfr_ignored_8 = 0x4361A3BF62E60446L ^ l;
        scrollbarUtil.booleanSetting_1 = new BooleanSetting("BowDraw", (2 & 5) != 0);
        ScrollbarUtil scrollbarUtil10 = this;
        long cfr_ignored_9 = 0x5BD5ABC136A54F90L ^ l;
        scrollbarUtil.booleanSetting_8 = new BooleanSetting("Target", 5 >> 2);
        ScrollbarUtil scrollbarUtil11 = this;
        long cfr_ignored_10 = 0x1B1897430D74B362L ^ l;
        scrollbarUtil.booleanSetting_5 = new BooleanSetting("Fill", (4 ^ 5) != 0);
        ScrollbarUtil scrollbarUtil12 = this;
        long cfr_ignored_11 = 0x1153E1F6DBAE2129L ^ l;
        scrollbarUtil.booleanSetting_9 = new BooleanSetting("Outline", 3 >> 1);
        ScrollbarUtil scrollbarUtil13 = this;
        long cfr_ignored_12 = 0xEF650347904F4C3L ^ l;
        scrollbarUtil.numberSetting = new NumberSetting<Integer>("Width", 2, 2 ^ 3, 5);
        ScrollbarUtil scrollbarUtil14 = this;
        long cfr_ignored_13 = 0x104D627C47B0EF4CL ^ l;
        long cfr_ignored_14 = 0x5B094BD30B7AD051L ^ l;
        scrollbarUtil.colorSetting = new ColorSetting("Color", ColorUtils.transparency(Color.CYAN, 64));
        Setting[] settingArray = new Setting[3];
        settingArray[3 >> 2] = this.booleanSetting_2;
        settingArray[4 ^ 5] = this.booleanSetting_4;
        settingArray[2] = this.booleanSetting_7;
        scrollbarUtil.booleanSetting_3.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[3 ^ 3] = this.booleanSetting_5;
        settingArray2[4 ^ 5] = this.booleanSetting_9;
        this.booleanSetting_8.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[5 >> 3] = this.nullSetting;
        this.booleanSetting_6.addSubSettings(settingArray3);
        long cfr_ignored_15 = 0x1056A5BB95797B72L ^ l;
        Setting[] settingArray4 = new Setting[7];
        settingArray4[2 & 5] = this.booleanSetting;
        settingArray4[4 ^ 5] = this.booleanSetting_6;
        settingArray4[2] = this.booleanSetting_3;
        settingArray4[3] = this.booleanSetting_1;
        settingArray4[4] = this.booleanSetting_8;
        settingArray4[5] = this.numberSetting;
        long cfr_ignored_16 = 0x4B96B78C592E2313L ^ l;
        settingArray4[6] = this.colorSetting;
        this.registerSettings(settingArray4);
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventRender3D(EventRender3D var1_4) {
        var2_5 = ScrollbarUtil.longValue ^ 133020063687799L;
        var5_6 = this;
        var12_7 = var1_4.getRenderer();
        var4_8 = Search.getString();
        v0 = var5_6;
        var13_9 = v0.colorSetting.getValue().getRGB();
        var7_10 = ColorUtils.transparency(v0.colorSetting.getValue().getRGB(), 1.0f);
        v1 = var12_7;
        v1.begin(var1_4.getMatrixStack());
        v1.setLineWidth(((Integer)var5_6.numberSetting.getValue()).intValue());
        var1_4 = WorldUtils.getEntities().iterator();
        block0: while (true) {
            v2 = var1_4;
            while (v2.hasNext()) {
                block49: {
                    block47: {
                        block48: {
                            block46: {
                                block45: {
                                    block40: {
                                        block41: {
                                            var8_12 = (Entity)var1_4.next();
                                            v3 = var8_12 instanceof Projectile;
                                            if (var4_8 == null) break block40;
                                            if (!v3) break block41;
                                            var9_13 = (Projectile)var8_12;
                                            v4 = (Boolean)var5_6.booleanSetting_3.getValue();
                                            if (var4_8 != null) {
                                                if (!v4) {
                                                    v2 = var1_4;
                                                    continue;
                                                }
                                                var15_17 = var9_13;
                                                var14_16 = var5_6;
                                                v4 = var14_16.calcBool_38(var15_17);
                                            }
                                            if (!v4) {
                                                v2 = var1_4;
                                                continue;
                                            }
                                            8025798814684184759L ^ var2_5;
                                            var19_19 = 100;
                                            var18_18 = var9_13;
                                            v5 = Vec3Util2.calcListHitResultData_1(var18_18, var19_19);
                                            if (var4_8 != null) {
                                                if (v5 == null) {
                                                    v2 = var1_4;
                                                    continue;
                                                }
                                                v5 = var10_14;
                                            }
                                            var11_15 = v5.getList();
                                            v6 = 3 ^ 3;
                                            v7 = v6;
                                            v8 = v6;
                                            block2: while (true) {
                                                var0_1 = v7;
                                                while (true) {
                                                    block44: {
                                                        block43: {
                                                            block42: {
                                                                if (v8 >= var11_15.size()) continue block0;
                                                                var6_11 = var11_15.get(var0_1);
                                                                if (var4_8 == null) break block42;
                                                                v8 = var0_1;
                                                                v7 = var11_15.size() - (3 >> 1);
                                                                if (var4_8 == null || var4_8 == null) continue block2;
                                                                if (v8 != v7) break block43;
                                                                v9 = var6_11;
                                                                var12_7.drawLine(v9, v9.method_1031(0.0, 0.1, 0.0), var7_10);
                                                            }
                                                            if (var4_8 != null) break block44;
                                                        }
                                                        var12_7.drawLine(var6_11, var11_15.get(var0_1 + (4 ^ 5)), var7_10);
                                                    }
                                                    v8 = ++var0_1;
                                                }
                                                break;
                                            }
                                        }
                                        v10 = var8_12;
                                        if (var4_8 == null) break block45;
                                        v3 = v10 instanceof LivingEntity;
                                    }
                                    if (!v3) continue block0;
                                    v10 = var8_12;
                                }
                                var8_12 = (LivingEntity)v10;
                                v11 = (Boolean)var5_6.booleanSetting.getValue();
                                if (var4_8 != null) {
                                    if (!v11) {
                                        v2 = var1_4;
                                        continue;
                                    }
                                    v11 = (Boolean)var5_6.booleanSetting_6.getValue();
                                }
                                if (var4_8 != null) {
                                    if (!v11) {
                                        v11 = var8_12 instanceof LocalPlayer;
                                        if (var4_8 != null) {
                                            if (!v11) {
                                                v2 = var1_4;
                                                continue;
                                            } else {
                                                ** GOTO lbl-1000
                                            }
                                        }
                                    } else lbl-1000:
                                    // 3 sources

                                    {
                                        v11 = (Boolean)var5_6.booleanSetting_6.getValue();
                                    }
                                }
                                if (var4_8 == null) break block46;
                                if (!v11) break block47;
                                var23_21 = var8_12;
                                var22_20 = var5_6.nullSetting;
                                v11 = var22_20.calcBool_43(var23_21);
                            }
                            if (var4_8 == null) break block48;
                            if (v11) break block47;
                            v12 = var8_12;
                            if (var4_8 == null) break block49;
                            v11 = v12 instanceof LocalPlayer;
                        }
                        if (!v11) {
                            v2 = var1_4;
                            continue;
                        }
                    }
                    v12 = var8_12;
                }
                2629615099157996902L ^ var2_5;
                var28_24 = 150;
                var27_23 = (Boolean)var5_6.booleanSetting_1.getValue();
                var26_22 = v12;
                v13 = Vec3Util2.calcListHitResultData_2((LivingEntity)var26_22, var27_23, var28_24);
                if (var4_8 != null) {
                    if (v13 == null) {
                        v2 = var1_4;
                        continue;
                    }
                    v13 = var10_14;
                }
                var11_15 = v13.getList();
                v14 = 3 >> 2;
                v15 = v14;
                v16 = v14;
                block4: while (true) {
                    var0_2 = v15;
                    while (v16 < var11_15.size()) {
                        block52: {
                            block51: {
                                block50: {
                                    var6_11 = var11_15.get(var0_2);
                                    if (var4_8 == null) break block50;
                                    v16 = var0_2;
                                    v15 = var11_15.size() - (4 ^ 5);
                                    if (var4_8 == null) continue block4;
                                    if (v16 != v15) break block51;
                                    v17 = var6_11;
                                    var12_7.drawLine(v17, v17.method_1031(0.0, 0.1, 0.0), var7_10);
                                }
                                if (var4_8 != null) break block52;
                            }
                            var12_7.drawLine(var6_11, var11_15.get(var0_2 + (2 ^ 3)), var7_10);
                        }
                        v16 = ++var0_2;
                    }
                    break;
                }
                v18 = var10_14.getclass_239();
                if (var4_8 != null) {
                    if (!(v18 instanceof BlockHitResult)) continue block0;
                    v18 = var6_11;
                }
                var0_3 = (BlockHitResult)v18;
                if (!((Boolean)var5_6.booleanSetting_8.getValue()).booleanValue()) continue block0;
                var6_11 = var0_3.method_17777();
                var12_7.drawBox((BlockPos)var6_11, (Boolean)var5_6.booleanSetting_5.getValue(), (Boolean)var5_6.booleanSetting_9.getValue(), var13_9);
                if (var4_8 == null) break block0;
                continue block0;
            }
            break;
        }
        var12_7.end();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean calcBool_38(Projectile object) {
        long l = longValue ^ 0x3EFADF65554L;
        String string = Search.getString();
        ScrollbarUtil scrollbarUtil = scrollbarUtil2;
        ScrollbarUtil scrollbarUtil2 = object;
        ScrollbarUtil scrollbarUtil3 = scrollbarUtil;
        boolean bl = scrollbarUtil2 instanceof Arrow;
        if (string != null) {
            if (bl) {
                Arrow class_16672 = (Arrow)scrollbarUtil2;
                boolean bl2 = (Boolean)scrollbarUtil3.booleanSetting_2.getValue();
                if (string == null) return bl2;
                if (!bl2) return false;
                bl2 = ((IMixinAbstractArrow)class_16672).rh_invokeIsInGround();
                if (string == null) return bl2;
                if (bl2) return false;
                return (3 & 5) != 0;
            }
            bl = scrollbarUtil2 instanceof Fireball;
        }
        if (string != null) {
            if (bl) {
                Fireball cfr_ignored_0 = (Fireball)scrollbarUtil2;
                return (Boolean)scrollbarUtil3.booleanSetting_4.getValue();
            }
            bl = scrollbarUtil2 instanceof ThrownEnderpearl;
        }
        if (string == null) return bl;
        if (!bl) return false;
        ThrownEnderpearl cfr_ignored_1 = (ThrownEnderpearl)scrollbarUtil2;
        return (Boolean)scrollbarUtil3.booleanSetting_7.getValue();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ScrollbarUtil.longValue = VectorUtil.calcUtil3_2(-2954994313120541430L, -2624669115088450985L, MethodHandles.lookup().lookupClass()).calcLong_10(280237710537552L);
                        ScrollbarUtil.listOfObject = new Object[95];
                        ScrollbarUtil.listOfString_2 = new String[95];
                        ScrollbarUtil.doVoid_405();
                        ScrollbarUtil.map = new HashMap<K, V>(13);
                        var11 = ScrollbarUtil.longValue ^ 5294347601619L;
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
                        var17_5 = "\u00d1*\u00fc\u00df\b\\)\u00f3#<T\u00c56\u00d9o\u0010\u0010{\u00a3\u0014\u00fb\u007fV\u0093fm\u0001G\u00fc\u0087\u00b0\u00ed\u00bfP\u00af\u00da\u00d5Y\u0085>4\u009a\u009cp\u0017\u00f0\u0000\u00fc\u00db9vI\u00dby{{Z)\u00b6/ \u0001[\u0014\u00f2\u00e5\u0087\u00f9[\u00ff\u00d4\n\u0010'E/\u00f0\u00d2\u00ec\u0000&S!^Nh\u0006:=R\u0004\u008a2I\u0000\u00f9.\u00e2Q\u00b3\u00a1\u00ed%\u0003\"K\u00a4D%\\kz\u00ad\u0000\u0010\u00d3G=\u00cb~w\u00e5\u00dc\u0094\u009b5\u00dc,\u00ed\u00c7\u0089 0YwFW\u00c5\u00bc\u00ff\u00e9y1\f\u00cd\u00b4\u0090g(\u001bwj\u0017\u00bc\u00ed\u0001\u00a0\u001d\u00b9\u00ad\u0006\u00d5\u007f\u00e1\u0010,\u008el5,\u00b1\u00fb\u0016W\u00c0\u0019\u00bb\u00ebH\u0087\u00b4\u0010\u000b\u00b0\u00b2O\u0092\u007f\u0007\u00e3\u0087\u00c1\u00d8\u00a6\u0017R\u0002\u00ac\u0010\u0080\u00b4\u00fe\u009c{l\u00c4\u00f2\u0089\u00dczIvg\u00e9I\u0010\u00d5\f\u00dbO\u0082\u0099\u00888SJBnk\u001dw\u009f \u0082R\u00c9\u00e9\u00db\u00c9\u00e9,\u00e1\u007f\u00a3\u0097\u0017\u00ed\u0097\u008b\u00c3\u00e5+\u00936lJ\u0083\u001e^\u0089\rF\u00b7n_\u0010?\u0015\u0013gmG\u00e9Bx\u00d4\u00e7\u009a_&\u00ed\u00ba\u00103\u00f6\u0086\u00be\u00ef\u009d\u00b2\u00b9\u00d6\u00c4\\\u009d,K\u0086\u00c7";
                        var19_6 = "\u00d1*\u00fc\u00df\b\\)\u00f3#<T\u00c56\u00d9o\u0010\u0010{\u00a3\u0014\u00fb\u007fV\u0093fm\u0001G\u00fc\u0087\u00b0\u00ed\u00bfP\u00af\u00da\u00d5Y\u0085>4\u009a\u009cp\u0017\u00f0\u0000\u00fc\u00db9vI\u00dby{{Z)\u00b6/ \u0001[\u0014\u00f2\u00e5\u0087\u00f9[\u00ff\u00d4\n\u0010'E/\u00f0\u00d2\u00ec\u0000&S!^Nh\u0006:=R\u0004\u008a2I\u0000\u00f9.\u00e2Q\u00b3\u00a1\u00ed%\u0003\"K\u00a4D%\\kz\u00ad\u0000\u0010\u00d3G=\u00cb~w\u00e5\u00dc\u0094\u009b5\u00dc,\u00ed\u00c7\u0089 0YwFW\u00c5\u00bc\u00ff\u00e9y1\f\u00cd\u00b4\u0090g(\u001bwj\u0017\u00bc\u00ed\u0001\u00a0\u001d\u00b9\u00ad\u0006\u00d5\u007f\u00e1\u0010,\u008el5,\u00b1\u00fb\u0016W\u00c0\u0019\u00bb\u00ebH\u0087\u00b4\u0010\u000b\u00b0\u00b2O\u0092\u007f\u0007\u00e3\u0087\u00c1\u00d8\u00a6\u0017R\u0002\u00ac\u0010\u0080\u00b4\u00fe\u009c{l\u00c4\u00f2\u0089\u00dczIvg\u00e9I\u0010\u00d5\f\u00dbO\u0082\u0099\u00888SJBnk\u001dw\u009f \u0082R\u00c9\u00e9\u00db\u00c9\u00e9,\u00e1\u007f\u00a3\u0097\u0017\u00ed\u0097\u008b\u00c3\u00e5+\u00936lJ\u0083\u001e^\u0089\rF\u00b7n_\u0010?\u0015\u0013gmG\u00e9Bx\u00d4\u00e7\u009a_&\u00ed\u00ba\u00103\u00f6\u0086\u00be\u00ef\u009d\u00b2\u00b9\u00d6\u00c4\\\u009d,K\u0086\u00c7".length();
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
                            var20_3[var18_4++] = ScrollbarUtil.calcString_270(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00d6\u00adC{\u0012s\u0083\u0095\u0015\u0099n\u00bfnEt\u008a\u0013\u00c3\u001b\u00e8\u0019}\f\u00dc\u00d8\u00c8D\u00a6\u00cdN\u00cf\u0091\u0018\u00d3?\u00fd\u009b\u00d7<\u00aa\t\u008b\u00f1\u00b2\u0085\u0097\u00f4\u00fa\u00a8\u00d6\u00a8\u00d1\u0004\u00fa\u00dc\u00a8m";
                            var19_6 = "\u00d6\u00adC{\u0012s\u0083\u0095\u0015\u0099n\u00bfnEt\u008a\u0013\u00c3\u001b\u00e8\u0019}\f\u00dc\u00d8\u00c8D\u00a6\u00cdN\u00cf\u0091\u0018\u00d3?\u00fd\u009b\u00d7<\u00aa\t\u008b\u00f1\u00b2\u0085\u0097\u00f4\u00fa\u00a8\u00d6\u00a8\u00d1\u0004\u00fa\u00dc\u00a8m".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = ScrollbarUtil.calcString_270(var21_9).intern();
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
                ScrollbarUtil.listOfString = var20_3;
                ScrollbarUtil.listOfString_1 = new String[14];
                ScrollbarUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "j\u00cd\r\u0018%\u00fe\u0001\u00bf3\u00a0\u00a2\u00dey\u00cfr\u0083\u0012\u00183\u0080}b\u00d5\u00d2";
                var5_15 = "j\u00cd\r\u0018%\u00fe\u0001\u00bf3\u00a0\u00a2\u00dey\u00cfr\u0083\u0012\u00183\u0080}b\u00d5\u00d2".length();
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
                    var4_14 = "\u009c\u009b3\u0083\u00f3i\u00d4^8\u00e0I\u0099\u0012\u0087\u00fe?";
                    var5_15 = "\u009c\u009b3\u0083\u00f3i\u00d4^8\u00e0I\u0099\u0012\u0087\u00fe?".length();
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
        ScrollbarUtil.listOfLong = var6_12;
        ScrollbarUtil.listOfInteger = new Integer[5];
        ScrollbarUtil.listOfString[0] = "\u00b4l\u0097\u00d8\u009fl%P";
        ScrollbarUtil.listOfString[3] = "\u00b5u|\u0086\u00ed\u00d9c\u00f7";
        ScrollbarUtil.listOfString[4] = "\u009b\u00fdD\u00f5\u00ec\u00ab\u00a5\u00c2r\u00884l\u00c5\n\u00de\u0094";
        ScrollbarUtil.listOfString[5] = "\u00b5f^\u00f0D\u008fO\u00b6";
        ScrollbarUtil.listOfString[8] = "\u00fd\u007f\u00bf\u00a37*%\u00cb";
        ScrollbarUtil.listOfString[11] = "f%JB\u00f8hu\t";
        ScrollbarUtil.listOfString_2[4] = "java/lang/Void";
        ScrollbarUtil.listOfString_2[11] = "java/lang/Integer";
        ScrollbarUtil.listOfString_2[16] = "java/lang/Boolean";
        ScrollbarUtil.listOfString_2[17] = "java/lang/Double";
        ScrollbarUtil.listOfString_2[31] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_191(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_270(byte[] byArray) {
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

    private static String calcString_271(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7F2A;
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
            ScrollbarUtil.listOfString_1[n2] = ScrollbarUtil.calcString_270(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_454(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ScrollbarUtil.calcString_271(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_492(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_437(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xF79;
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
            ScrollbarUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_438(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ScrollbarUtil.calcInt_437(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_493(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_439(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 39;
            case 2 -> 57;
            case 3 -> 53;
            case 4 -> 40;
            case 5 -> 34;
            case 6 -> 50;
            case 7 -> 63;
            case 8 -> 43;
            case 9 -> 42;
            case 10 -> 1;
            case 11 -> 44;
            case 12 -> 5;
            case 13 -> 13;
            case 14 -> 3;
            case 15 -> 45;
            case 16 -> 33;
            case 17 -> 38;
            case 18 -> 9;
            case 19 -> 37;
            case 20 -> 8;
            case 21 -> 29;
            case 22 -> 18;
            case 23 -> 11;
            case 24 -> 17;
            case 25 -> 26;
            case 26 -> 52;
            case 27 -> 12;
            case 28 -> 58;
            case 29 -> 30;
            case 30 -> 41;
            case 31 -> 27;
            case 32 -> 62;
            case 33 -> 59;
            case 34 -> 19;
            case 35 -> 51;
            case 36 -> 54;
            case 37 -> 32;
            case 38 -> 7;
            case 39 -> 56;
            case 40 -> 20;
            case 41 -> 60;
            case 42 -> 2;
            case 43 -> 31;
            case 44 -> 55;
            case 45 -> 23;
            case 46 -> 4;
            case 47 -> 48;
            case 48 -> 6;
            case 49 -> 14;
            case 50 -> 47;
            case 51 -> 0;
            case 52 -> 35;
            case 53 -> 21;
            case 54 -> 49;
            case 55 -> 15;
            case 56 -> 22;
            case 57 -> 10;
            case 58 -> 25;
            case 59 -> 36;
            case 60 -> 16;
            case 61 -> 61;
            case 62 -> 24;
            default -> 28;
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
        ScrollbarUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_405() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u007f3~2+\u0010c)|n1\u0004s*7\u007f5\fu/m28\u0015yojy-\u0011y/~2\u001a\n|.kO<\u0011d(w{";
        objectArray[1] = "i\u0003[;@Lt\u0016\u0003\u0019\u0001Al\u0010";
        objectArray[2] = "{JW<9lgPU`#xwS\u001eq'pqVD<\"tdT\u001e\u0111";
        objectArray[3] = "1pTTS!-jV\bI5=i\u001d\u0019M=;lGT@$7,A\u001fO0;p\u001d3s10fV\bD&mF";
        objectArray[4] = Void.TYPE;
        ScrollbarUtil.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "\"y\u0004IDL>c\u0006\u0015^X.`M\u0004YK(%\u0010\u0002BM$e\u0004IxL i\u0006\u0015e\\9\u007f\n\tQ";
        objectArray[6] = "EcZ=_hYyXaE|Iz\u0013pAtO\u007fI=LmC?HgDqY?j|_qNDIzAn";
        objectArray[7] = "&R_\u0006Is8ZEI+o?G";
        objectArray[8] = "n`PJ\u0007\u001erzR\u0016\u001d\nby\u0019\u0007\u001a\u0019d<D\u0001\u0001\u001fh|PJ7\u0004n~R\u0005\u001b8dfC\r\u001b\f";
        objectArray[9] = "+\u001axW(T7\u0000z\u000b2@'\u00031\u001a5S!Fl\u001c.U-\u0006xW\tD0\u001cv\u0017=";
        objectArray[10] = "s@\u0000k\u007f xO\u0011$\u001e.sD\u0015~";
        objectArray[11] = Integer.TYPE;
        ScrollbarUtil.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = "X\n\u0018/z\\X\n\u000fsvSBA\u000fmvFE0^5$";
        objectArray[13] = "zF\u001a\u0006\u0016tdN\u0000IquuU\r\u0013Ws";
        objectArray[14] = "*\u0012P\u0015h/6\bRIr;&\u000b\u0019Xv3 \u000eC\u0015s75\f\u0019\u023c";
        objectArray[15] = "\u007f;h>(%\u007f;\u007fb$*ep\u007f|$?b\u0001-\"|{";
        objectArray[16] = Boolean.TYPE;
        ScrollbarUtil.listOfString_2[16] = "java/lang/Boolean";
        objectArray[17] = Double.TYPE;
        ScrollbarUtil.listOfString_2[17] = "java/lang/Double";
        objectArray[18] = "h\u0016\u001cm\u0010dc\u0019\r\"wfv\u0012\riL";
        objectArray[19] = "<F$BH%7I5\r$&9K7B\b";
        objectArray[20] = "\u0019bk\n3/\u0019b|V? \u0003)|H?5\u0004X-\u0017m~";
        objectArray[21] = "X;w{\u0003[D!u'\u0019OT\">6\u001dGR'd{\u0010^^gu#\u0014@C:>'\u0014@S,b{4XR'd\u0007\u0014@S,bf5";
        objectArray[22] = "b{\u0017rzrb{\u0000.v}x0\u00000vh\u007fARi&";
        objectArray[23] = "\f \u000ew?n\f \u0019+3a\u0016k\u001953t\u0011\u001aKoe1";
        objectArray[24] = "EPK\u0016\u0011\u0001YJIJ\u000b\u0015II\u0002[\u000f\u001dOLX\u0016\u02c4";
        objectArray[25] = "\u0011='3CL\r'%oYX\u001d$n~]P\u001b!43\u0446";
        objectArray[26] = "\u0016Hv$N\u0000\u0016HaxB\u000f\f\u0003afB\u001a\u000br6?\u001b^";
        objectArray[27] = "eay4&Jy{{h<^ix0y8Vo}j4=Rz\u007f0\u036a";
        objectArray[28] = "-_!\u000fA@&P0@<X5W9\t";
        objectArray[29] = "Us\u0012^S1Us\u0005\u0002_>O8\u0005\u001c_+HITC\u0007";
        objectArray[30] = "\u0019r%cQ3\u0019r2?]<\u000392!])\u0004Hbt\no";
        objectArray[31] = Float.TYPE;
        ScrollbarUtil.listOfString_2[31] = "java/lang/Float";
        objectArray[32] = "E\u001ev\u001c<rE\u001ea@0}_Ua^0hX$3\u0001a\"";
        objectArray[33] = "LX\u0014{\u001cAPB\u0016'\u0006U@A]6\u0001FF\u0004\u0006!\u0007XP\u00040:\u0002[Q\u007f\u0007<\u0002G";
        objectArray[34] = "9\b\u0019O\u0006K%\u0012\u001b\u0013\u001c_5\u0011P\u0002\u0018W3\u0014\nO\u0015N?T\u0018\u0004\u0015J#\b\u001bO\u0019Q2\u000f\u0012\u0004Zs9\u001e\u000b\r\u0011}7\u000e\u001b\u0006\u001bL/";
        objectArray[35] = "GB\u0006D\u001d!n{\u001a^\u001f}to\n]Tls|\f\u0018\tjhz\u0000X\u001d!Ok\u001dB\u0013a{5";
        objectArray[36] = "!\u0018l\u0010\nS=\u0002nL\u0010G-\u0001%]\u0014O+\u0004\u007f\u0010\u0019V'Dm[\u0019R;\u0018n\u0010\u001bI#\u0007jP\u001c\b/\u0018l\u0010:J!\t`l\u001d@+\u0018nP\u001bC";
        objectArray[37] = "i\\\u001cXT6uF\u001e\u0004N\"eEU\u0015J*c@\u000fXG3o\u0000\u001d\u0013G7s\\\u001eXK,b[\u0017\u0013\b\u000eiJ\u000e\u001aC";
        objectArray[38] = "+\t\fO@\u0001\u00020\u0010UB]\u0018$\u0000V\tL\u001f7\u0006\u0013TJ\u00041\nS@\u0001# \u0017INA\u0017~";
        objectArray[39] = "\"aAe-\u0001>{C97\u0015.x\b(3\u001d(}Re>\u0004$=S?6\u0018>=I)5\u0011.gUe\f\u0017?|J'=\u0015?";
        objectArray[40] = "\tjqZq\u0016\u0015ps\u0006k\u0002\u0005s8\u0017o\n\u0003vbZb\u0013\u000f6w\u0017`\u0006\u0015ky\u0006pM\u0003vb\u001dw\u001aHQ[\u001d{\n\bYt\u0007w\u0011\u0007{b5q\u0011\to";
        objectArray[41] = "\u0005\u001a@\u001f\u00151\b@\u0018y\u0016a\u0010z\u0013\u001d\u0004al\u001d\u0011\u0001\u0014l\u001e\u001c\u0011F\u0012\f";
        objectArray[42] = "74]z h64\u001a|@Q_\u0016c\u0017yqv2Eexq14";
        objectArray[43] = "mo_2\u0016O)gA'sF1h3d\u001eL8~R#\u001eBo\u0004";
        objectArray[44] = "/)\u0003Ox?+6\u0002A\u001a(}%7Mp\u001a|5\u0010Q|.jI\u0015O%?nqVHf0\u0011r\u0001Wu;p5\u0001Y\"A";
        objectArray[45] = ")\u0015l!\u0018?s\u000ek4jq+\u0011k4-aBE)gU5>\u0010d9\u0001\u000f)\u0015l!\u0018?s\u000ek4j";
        objectArray[46] = "7_\u0012IwotA\u0019M\r\u0461\u000e\u0012\u0015BumaQH@j";
        objectArray[47] = "\u0018\u001f\bp~D\u001c\u0000\t~\u001cUK\u00039fxGK\u007fY~}\u0004E\u0003^m`\u0004&";
        objectArray[48] = "\u00059#\u0012EEF'(\u0016?\u0522<t$\u0019GGS7y\u001bX";
        objectArray[49] = "KX>HHEKX?Q3^\u0017\u00173/\u0003\u001aHZdSVW\u0016\u000e^";
        objectArray[50] = "\"06.)Ff8(;LNb2%\u0007-Du[j.tG|43~4\u0012\u0018k7{)Fw2g;|\"(dd|v^}):(L\u0019u<59-^u2bC";
        objectArray[51] = "\u0016'\u0011\bD\u001aOwQ] \u0010K6I\nL\"\u001fr\u0012T \u001fX1K\u001fX\tO+OmJ\u000b]([\u0015\\\u001cG,)\u0007^\u000eD8Q\u0011I\u0014@J\u0019\u0000\u0018\u0010B%@PXE&";
        objectArray[52] = "yE8Vo<p\u0018}P\r9r\u0013`\u0005d5K\u001d`\u0015`S\u007f\u0018>SolgLeT\r";
        objectArray[53] = "\"$U\u0018&r\"$T\u0001]sctO\u0016!ue\u0019\u0004\u0010:`s)K\u001f=+\u001f";
        objectArray[54] = "VK+s;xR\u000bsy\u0006uVGO/`vVAx8\u0006 PWx'bdXImB";
        objectArray[55] = "\u0000B*3\u001fDC\\!7eC9\\,5\u0018F@_23\u0019*WU*)\tSTK,(e";
        objectArray[56] = "LY!Z9oH\u0019yP\u0004bLUZ\u0002xw@YD\u0017mfB)~\fi|\u0011Y\"\u0016mm!";
        objectArray[57] = "l\u001ap=\u00174eG5;u%iO1n25\u0000A 9N9?YtbI[l\u001ap=\u00174eG5;u";
        objectArray[58] = ".\u00178y~A.\u00179`\u0005N~VX.:\u001f,\u0010${wAx*fod\u001fpVa|y\u001f\u0013";
        objectArray[59] = "8l\u001b zU{r\u0010$\u0000\u024e\u0001uAv0^d|D9y";
        objectArray[60] = "/\u001ee3ldl\u0000n7\u0016\u029b\u0016Sb8nfy\u0010?:q";
        objectArray[61] = "{Y\bwDmzD\u001c3xjdN\u001c0\u0000\u007fdJ\u001c \t\u0016.\u0018DtBj{U\u001a xrcMJs\u0011pzY\bKH) \u0018@7\u001dd~Lz";
        objectArray[62] = ".eO8k\u0018m{D<\u0011\u0538\u0017|\u0010ew\u001a*qJ=";
        objectArray[63] = "\u000fUm\u0012\\NLKf\u0016&\u04fa6\u0018j\u0019^LY[7\u001bA";
        objectArray[64] = "8tk!JZ{j`%0\u017a\u000187*^Lmh3/K";
        objectArray[65] = "MOFTV\b\u001f\u0014S\u001d?\f\u001cP{BC\u0002\rM[_?^LLQ__^LMH$";
        objectArray[66] = "i\blZn~*\u0016g^\u0014\u00c4PEkQl|?\u00066Ss";
        objectArray[67] = "\u001e\u0004ak,%]\u001ajoV\u0249'If`.'H\n;b1";
        objectArray[68] = ";3\u0014*\u0004e9z\u0004\u007fc,\\#\u0012&]1d?\u001b*\u0006\u0000>'\u0015yR8\".\u0019\"c";
        objectArray[69] = "\u0001[\fA5\u0000NT\u000b\nYV]D\u00173gAQ\n\bO`RL\nk";
        objectArray[70] = "\u0012\f|2;0\u001b\t3{^;{^(ln7\u0014EthcU\u0011[w9<j\t\u000f,>^";
        objectArray[71] = "s\u0006.F\u0004X)\u001d)Sv\t~\u001a\nW\u0012\u0015ufd\u0001HW\"\u001a1L\u0016\u0003\u0018";
        objectArray[72] = "\n$Yl} Jo^3D(\u001ezRt8?\tN^s83\u0015zH\u000f=-LkL7~*\u000fd34)5\u001coRs);K\u0015";
        objectArray[73] = "i\t)\u007fI\u0019&\u0006.4%I1\u001d\b`UUX\f\"7\u001eKg\u0014vl\u0019)";
        objectArray[74] = "\u0011G\\7z;RYW3\u0000\u014b(\n[<x9GI\u0006>g";
        objectArray[75] = "c<)r\f\u0013'47gi\u001b#>:U\u000e\u0007Y:.p\u0000\u000fh+~d\bw3;\u007f$\u000bH+o$#i\u001d5m~}V\u0005a6y\u001fYHgh\u007fc\f\u00059<E$\u0004\u00106-$c\u0004\u001eaW";
        objectArray[76] = "P.M9\fbN9\u0003j|(**U`B5\u00126\\l\u0019\u0004H.R?M<T'^d|";
        objectArray[77] = "^E*\u0014\u0019\\\u001d[!\u0010c[gZ+\u000fX\u000eVW \f\u00052\rYqH\u0001\r\u0015\r*Oc";
        objectArray[78] = "\u001e\u0016\u0005D\u000eTA\u0016\bR3w4j/si-\u001e\u0016\u0005D\u000eTA\u0016\bR";
        objectArray[79] = "K\u0004QX}\u0007B\u0001\u001e\u0011\u0018\u041c\"U\fR#\u0000\u001dMX\t$bK\u0004QX}\u0007B\u0001\u001e\u0011\u0018";
        objectArray[80] = " \t#\u0015v:)\u000f/D\r\u0435O\u001f1X66~\u0012:[k\n\u007fOo\u001b7v*\u00021O\rj+M=\u001ek5s\u0012/$";
        objectArray[81] = "-\u000e([s+i\u00066N\u0016%z\n%P\u0016.p\b5\u0006frj\f$6-\"p\n>Wj\"~]D";
        objectArray[82] = ")SZ\u0011&gv\u000b\u0005\u0003\u001c\u0575I\nZ\u001d{z)\nZ\u001cb\u0001";
        objectArray[83] = "\u0014\u0007\u0013\u0016`1\u0015\u0007T\u0010\u0000,@\u001014JC\u001dSUD:?H\u001e\u000b\u0010\u0000";
        objectArray[84] = ">\u0003 7G\u0003$\u0013{;v\u0526_\u0011 5HXg\r)9\u0013i";
        objectArray[85] = "y\u0002\u001c6tg:\u001c\u00172\u000e\u0575@O\u001b=ve/\fF?i";
        objectArray[86] = "\u0005\u001a\u0006\u000155OUR\u001aI5\u001f?\n\f7(\u001c\u0005*\u0011\b)0\u0012\f\u0017/#\u007f\u0002\u0007Pr-@\u001aS\u000buO";
        objectArray[87] = "v\u0011\u0000y0\")I_k\n\u02e0\u0016\u0016\\{r{lH]-{D";
        objectArray[88] = ".7=mr\u001c/*))N\u001b1 )*6\u000e1$):?gr\"7<.\u0015s\"p:NWtwpk2\u00029)$Qw\f3$/#v\ft\"O";
        objectArray[89] = "9Oc[-\u00000\u0014z^\u0010\u00040\u000fs\u0007|6dL,_/a0\u0018|\thP!Hh\u0001\u0010";
        objectArray[90] = "mKZ\rO/dN\u0015D*\u038e\u0004\u001a\u0007\u0007\u0011(;\u0002S\\\u0016Jn\u001cQ\u0006HuvH\n\u0001* hJP_\u00158<\u0011W=@&>K\t\u0002XreLkWFp?\u0012TO\u0012+8p\u0002\u0006\u001bza\u0015\u000b\u0003T3\u0004";
        objectArray[91] = "UlY\u0006\n[\u0016rR\u0002p\u018bl!^\r\bY\u0003b\u0003\u000f\u0017";
        objectArray[92] = "6k\u0017&\u001fMrc\t3zRa|?*\u001cDSa\u00177\u001a)h}\u0011{B@jd\u00059z\u0012ag\u00141\u001bUaiCK";
        objectArray[93] = "U\u0002\u000e\u001efE\u0016\u001c\u0005\u001a\u001c\u0492lO\t\u0015dG\u0003\fT\u0017{";
        Object[] objectArray2 = objectArray;
        objectArray[94] = "$$g\u001e+\u0004-\"kOP\u0460K8q\u001e3N/awW04!1/\u00142\u000b9et\u0013P\u0004tc*\u0015,Q9=~/0Pv1/Io\b)#\u0015";
    }

    private static Class calcClass_360(long l, long l2) {
        Class<?> clazz = null;
        int n = ScrollbarUtil.calcInt_439(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ScrollbarUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1080(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1081(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1082(long l, long l2) {
        int n = ScrollbarUtil.calcInt_439(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ScrollbarUtil.calcClass_360(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScrollbarUtil.calcClass_360(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScrollbarUtil.calcField_1080(clazz3, string2, clazz2)) != null) {
                    ScrollbarUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScrollbarUtil.calcField_1081(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScrollbarUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScrollbarUtil.calcClass_360(706702350616458L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1080(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1081(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1082(long l, long l2) {
        int n = ScrollbarUtil.calcInt_439(l, l2);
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
                clazz3 = ScrollbarUtil.calcClass_360(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScrollbarUtil.calcClass_360(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScrollbarUtil.calcMethod_1080(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScrollbarUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScrollbarUtil.calcClass_360(706702350616458L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScrollbarUtil.calcMethod_1081(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScrollbarUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScrollbarUtil.calcClass_360(706702350616458L, 0L);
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

    private static MethodHandle calcMethodHandle_360(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'K' || c == '\u00e8' || c == '\u00dd' || c == '\u00cc') {
                field = ScrollbarUtil.calcField_1082(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ScrollbarUtil.calcMethod_1082(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'S' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_455(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ScrollbarUtil.calcMethodHandle_360(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_494(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScrollbarUtil.class, "calcObject_454", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ScrollbarUtil.class, "calcInt_438", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ScrollbarUtil.class, "calcObject_455", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

