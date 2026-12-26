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
import com.mojang.blaze3d.platform.Window;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.ui.notification.RenderableNotification;
import org.rusherhack.client.impl.CopyOnWriteArrayListManager;
import org.rusherhack.client.impl.HUD;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RenderableNotificationUtil
extends RenderableNotification {
    private double doubleValue;
    private double doubleValue_1;
    private final CopyOnWriteArrayListManager copyOnWriteArrayListManager;
    private long longValue;
    private static final int CONST_1218;
    private double doubleValue_2;
    private double doubleValue_3;
    private static final int CONST_1221;
    private static Setting[] listOfSetting;
    private static final long longValue_1;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final long[] listOfLong_1;
    private static final Long[] listOfLong_2;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private double getDouble_26() {
        long l = longValue_1 ^ 0x125B239C1826L;
        RenderableNotificationUtil renderableNotificationUtil = this;
        double d = this.getFontRenderer().getStringWidth(renderableNotificationUtil.getText());
        if (renderableNotificationUtil.isEnabled_752()) {
            d += 30.0;
        }
        return d += 10.0;
    }

    private boolean isEnabled_752() {
        return (4 ^ 5) != 0;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue_1 ^ 0x3757B5DF38F3L;
        Setting[] settingArray = RenderableNotificationUtil.getSettingArray_16();
        int n2 = n;
        RenderableNotificationUtil renderableNotificationUtil = this;
        boolean bl = renderableNotificationUtil.isHovered(d, d2);
        if (settingArray == null) {
            if (bl) {
                long cfr_ignored_0 = 0x310EA6B67217EA30L ^ l;
                renderableNotificationUtil.getTimer().setTime(System.currentTimeMillis() - renderableNotificationUtil.getLifeSpan() + 700L);
                return (4 ^ 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    public RenderableNotificationUtil(Component object, NotificationType notificationType, int n, CopyOnWriteArrayListManager copyOnWriteArrayListManager) {
        block0: {
            long l = longValue_1 ^ 0xB058D10C103L;
            RenderableNotificationUtil renderableNotificationUtil = renderableNotificationUtil2;
            RenderableNotificationUtil renderableNotificationUtil2 = object;
            object = renderableNotificationUtil;
            Setting[] settingArray = RenderableNotificationUtil.getSettingArray_16();
            Object object2 = object;
            Object object3 = object;
            super((Component)renderableNotificationUtil2, notificationType, n);
            ((RenderableNotificationUtil)object3).longValue = System.currentTimeMillis();
            ((RenderableNotificationUtil)object2).copyOnWriteArrayListManager = copyOnWriteArrayListManager;
            renderableNotificationUtil2 = Globals.Minecraft.method_22683();
            ((RenderableNotificationUtil)object3).doubleValue = (double)renderableNotificationUtil2.method_4486() + super.getDouble_26();
            ((RenderableNotificationUtil)object2).doubleValue_1 = renderableNotificationUtil2.method_4502();
            Setting[] settingArray2 = settingArray;
            if (!Setting.isEnabled_2549()) break block0;
            RenderableNotificationUtil.setSettingArray_16(new Setting[1]);
        }
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = longValue_1 ^ 0x1C7127DD4C00L;
        return this.copyOnWriteArrayListManager.getFontRenderer();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isHovered(double d, double d2) {
        long l = longValue_1 ^ 0x1CBFE3DEBE36L;
        Setting[] settingArray = RenderableNotificationUtil.getSettingArray_16();
        double d3 = d - (this.doubleValue - this.getDouble_26() * (double)((Float)HUD.CONST_3760.getValue()).floatValue());
        double d4 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
        if (settingArray != null) return (boolean)d4;
        if (d4 >= 0) {
            double d5 = d - this.doubleValue;
            d4 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
            if (settingArray != null) return (boolean)d4;
            if (d4 <= 0) {
                double d6 = d2 - (this.doubleValue_1 - (double)(24.0f * ((Float)HUD.CONST_3760.getValue()).floatValue()));
                d4 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                if (settingArray != null) return (boolean)d4;
                if (d4 >= 0) {
                    double d7 = d2 - this.doubleValue_1;
                    d4 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                    if (settingArray != null) return (boolean)d4;
                    if (d4 <= 0) {
                        return (3 & 5) != 0;
                    }
                }
            }
        }
        d4 = 0.0;
        return (boolean)d4;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        long l = longValue_1 ^ 0xE33034D48C1L;
        RenderableNotificationUtil renderableNotificationUtil = object2;
        Object object2 = object;
        object = renderableNotificationUtil;
        Setting[] settingArray = RenderableNotificationUtil.getSettingArray_16();
        Object object3 = object;
        IRenderer2D iRenderer2D = object3.getRenderer();
        IFontRenderer iFontRenderer = ((RenderableNotificationUtil)object3).getFontRenderer();
        object2 = ((RenderContext)object2).graphics().method_51448();
        super.doVoid_402();
        double d3 = ((RenderableNotificationUtil)object3).doubleValue - super.getDouble_26() * (double)((Float)HUD.CONST_3760.getValue()).floatValue();
        Setting[] settingArray2 = settingArray;
        double d4 = ((RenderableNotificationUtil)object).doubleValue_1 - (double)(24.0f * ((Float)HUD.CONST_3760.getValue()).floatValue());
        Object object4 = object2;
        object2.pushMatrix();
        object4.translate((float)d3, (float)d4);
        object4.scale(((Float)HUD.CONST_3760.getValue()).floatValue(), ((Float)HUD.CONST_3760.getValue()).floatValue());
        long cfr_ignored_0 = 0x5EAABB34145E03F9L ^ l;
        iRenderer2D.drawRoundedRectangle(0.0, 0.0, super.getDouble_26(), 24.0, 3.0, Integer.MIN_VALUE);
        IGraphic iGraphic = (IGraphic)CopyOnWriteArrayListManager.immutableMap.get((Object)((Notification)object).getType());
        iRenderer2D.drawGraphicRectangle(iGraphic, 5.0, 2.0, 20.0, 20.0);
        iFontRenderer.drawString((FormattedText)((RenderableNotification)object).getComponent(), 30.0, 12.0 - iFontRenderer.getFontHeight() / 2.0 + 1.0, -1, (2 & 5) != 0);
        object2.popMatrix();
        if (settingArray2 != null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    private void doVoid_402() {
        block19: {
            RenderableNotificationUtil renderableNotificationUtil;
            double d;
            double d2;
            double d3;
            RenderableNotificationUtil renderableNotificationUtil2;
            block18: {
                double d4;
                block17: {
                    Setting[] settingArray;
                    block15: {
                        double d5;
                        double d6;
                        double d7;
                        block16: {
                            int n;
                            long l = longValue_1 ^ 0x48B7EB9A2E7L;
                            settingArray = RenderableNotificationUtil.getSettingArray_16();
                            renderableNotificationUtil2 = this;
                            long cfr_ignored_6 = 0x6F859C51AB8AE634L ^ l;
                            if (System.currentTimeMillis() - renderableNotificationUtil2.longValue < 16L) {
                                return;
                            }
                            RenderableNotificationUtil renderableNotificationUtil3 = renderableNotificationUtil2;
                            d3 = renderableNotificationUtil3.doubleValue;
                            d2 = renderableNotificationUtil3.doubleValue_1;
                            d7 = renderableNotificationUtil3.getDouble_26();
                            int n2 = renderableNotificationUtil3.copyOnWriteArrayListManager.getList().indexOf(renderableNotificationUtil2);
                            long cfr_ignored_7 = 0x434349287B627583L ^ l;
                            int n3 = 20;
                            int n4 = n = 3 & 4;
                            while (n4 < renderableNotificationUtil2.copyOnWriteArrayListManager.getList().size()) {
                                n4 = n;
                                if (settingArray != null) continue;
                                if (n4 <= n2) {
                                    n3 += (int)(26.0f * ((Float)HUD.CONST_3760.getValue()).floatValue());
                                }
                                n4 = ++n;
                            }
                            Window net.minecraft.client.data.models.model.package-info = Globals.Minecraft.method_22683();
                            d6 = (double)net.minecraft.client.data.models.model.package-info.method_4502() - 24.0 * (double)((Float)HUD.CONST_3760.getValue()).floatValue() - (double)n3;
                            long cfr_ignored_8 = 0x9F9540B66FB4936L ^ l;
                            d5 = net.minecraft.client.data.models.model.package-info.method_4486() - 20;
                            RenderableNotificationUtil renderableNotificationUtil4 = renderableNotificationUtil2;
                            d = (float)(System.currentTimeMillis() - renderableNotificationUtil4.longValue) / 1000.0f;
                            float f = (float)(renderableNotificationUtil4.getLifeSpan() - renderableNotificationUtil2.getTimer().getTime()) / 1000.0f;
                            double d8 = (double)f - 0.7;
                            d4 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                            if (settingArray == null) {
                                double d9;
                                if (d4 < 0) {
                                    d5 -= 50.0;
                                }
                                d4 = (d9 = (double)f - 0.2) == 0.0 ? 0 : (d9 < 0.0 ? -1 : 1);
                            }
                            if (settingArray == null) {
                                if (d4 < 0) {
                                    d5 += d7 * 3.0;
                                }
                                d7 = d * 17.5;
                                d3 += renderableNotificationUtil2.doubleValue_3 * d7;
                                renderableNotificationUtil2.doubleValue_2 += (d6 -= (d2 += renderableNotificationUtil2.doubleValue_2 * d7)) * d7;
                                double d10 = Math.abs(d6) - 2.0;
                                d4 = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
                            }
                            if (settingArray != null) break block15;
                            if (d4 >= 0) break block16;
                            double d11 = Math.abs(renderableNotificationUtil2.doubleValue_2) - 0.1;
                            d4 = d11 == 0.0 ? 0 : (d11 < 0.0 ? -1 : 1);
                            if (settingArray != null) break block15;
                            if (d4 < 0) {
                                renderableNotificationUtil2.doubleValue_2 = 0.0;
                            }
                        }
                        d6 = d5 - d3;
                        renderableNotificationUtil2.doubleValue_3 += d6 * d7;
                        double d12 = Math.abs(d6) - 2.0;
                        d4 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                    }
                    if (settingArray != null) break block17;
                    if (d4 >= 0) break block18;
                    renderableNotificationUtil = renderableNotificationUtil2;
                    if (settingArray != null) break block19;
                    double d13 = Math.abs(renderableNotificationUtil.doubleValue_3) - 0.1;
                    d4 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                }
                if (d4 < 0) {
                    renderableNotificationUtil2.doubleValue_3 = 0.0;
                }
            }
            renderableNotificationUtil = renderableNotificationUtil2;
            RenderableNotificationUtil renderableNotificationUtil5 = renderableNotificationUtil2;
            RenderableNotificationUtil renderableNotificationUtil6 = renderableNotificationUtil2;
            renderableNotificationUtil6.doubleValue_3 *= 0.9 - d * 8.0;
            renderableNotificationUtil6.doubleValue_2 *= 0.9 - d * 8.0;
            renderableNotificationUtil5.doubleValue = d3;
            renderableNotificationUtil5.doubleValue_1 = d2;
        }
        renderableNotificationUtil.longValue = System.currentTimeMillis();
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        int n2 = n;
        RenderableNotificationUtil renderableNotificationUtil = this;
    }

    public RenderableNotificationUtil(Component class_25612, NotificationType notificationType, CopyOnWriteArrayListManager iRenderable2D) {
        RenderableNotificationUtil renderableNotificationUtil = iRenderable2D2;
        IRenderable2D iRenderable2D2 = iRenderable2D;
        iRenderable2D = renderableNotificationUtil;
        NotificationType notificationType2 = notificationType;
        super(class_25612, notificationType2, notificationType2.getTypeID(), (CopyOnWriteArrayListManager)iRenderable2D2);
    }

    public static void setSettingArray_16(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_16() {
        return listOfSetting;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    block11: {
                        RenderableNotificationUtil.longValue_1 = VectorUtil.calcUtil3_2(8470312764124810010L, 2825645351881773379L, MethodHandles.lookup().lookupClass()).calcLong_10(124218044309403L);
                        var22 = RenderableNotificationUtil.longValue_1 ^ 5555588867921L;
                        RenderableNotificationUtil.listOfObject = new Object[89];
                        RenderableNotificationUtil.listOfString = new String[89];
                        RenderableNotificationUtil.doVoid_403();
                        RenderableNotificationUtil.map = new HashMap<K, V>(13);
                        RenderableNotificationUtil.setSettingArray_16(null);
                        var11_1 = Cipher.getInstance("DES/CBC/NoPadding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var22 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var22 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var17_3 = new long[5];
                        var14_4 = 0;
                        var15_5 = "W\u0018,6\u0089\u00bf'\u0087\u00d5\u00c9\u00ea\u00c6\u0000\u00a5\u00d4\u00fci\u0005\u00dd\u0097\u00c7\u0001\u00c3\u00ac";
                        var16_6 = "W\u0018,6\u0089\u00bf'\u0087\u00d5\u00c9\u00ea\u00c6\u0000\u00a5\u00d4\u00fci\u0005\u00dd\u0097\u00c7\u0001\u00c3\u00ac".length();
                        var13_7 = 0;
                        while (true) {
                            var18_8 = var15_5.substring(var13_7, var13_7 += 8).getBytes("ISO-8859-1");
                            v3 = var17_3;
                            v4 = var14_4++;
                            v5 = ((long)var18_8[0] & 255L) << 56 | ((long)var18_8[1] & 255L) << 48 | ((long)var18_8[2] & 255L) << 40 | ((long)var18_8[3] & 255L) << 32 | ((long)var18_8[4] & 255L) << 24 | ((long)var18_8[5] & 255L) << 16 | ((long)var18_8[6] & 255L) << 8 | (long)var18_8[7] & 255L;
                            v6 = -1;
                            break block11;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            v3[v4] = v7;
                            if (var13_7 < var16_6) ** continue;
                            var15_5 = "\u00e1\u00ea\u008b\u000eS\u00fd\u00e6\"1\u008e\u00ddF\"\\DA";
                            var16_6 = "\u00e1\u00ea\u008b\u000eS\u00fd\u00e6\"1\u008e\u00ddF\"\\DA".length();
                            var13_7 = 0;
                            while (true) {
                                var18_8 = var15_5.substring(var13_7, var13_7 += 8).getBytes("ISO-8859-1");
                                v3 = var17_3;
                                v4 = var14_4++;
                                v5 = ((long)var18_8[0] & 255L) << 56 | ((long)var18_8[1] & 255L) << 48 | ((long)var18_8[2] & 255L) << 40 | ((long)var18_8[3] & 255L) << 32 | ((long)var18_8[4] & 255L) << 24 | ((long)var18_8[5] & 255L) << 16 | ((long)var18_8[6] & 255L) << 8 | (long)var18_8[7] & 255L;
                                v6 = 0;
                                break block11;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            v3[v4] = v7;
                            if (var13_7 < var16_6) ** continue;
                            break block12;
                            break;
                        }
                    }
                    var19_9 = v5;
                    var21_10 = var11_1.doFinal(new byte[]{(byte)(var19_9 >>> 56), (byte)(var19_9 >>> 48), (byte)(var19_9 >>> 40), (byte)(var19_9 >>> 32), (byte)(var19_9 >>> 24), (byte)(var19_9 >>> 16), (byte)(var19_9 >>> 8), (byte)var19_9});
                    v7 = ((long)var21_10[0] & 255L) << 56 | ((long)var21_10[1] & 255L) << 48 | ((long)var21_10[2] & 255L) << 40 | ((long)var21_10[3] & 255L) << 32 | ((long)var21_10[4] & 255L) << 24 | ((long)var21_10[5] & 255L) << 16 | ((long)var21_10[6] & 255L) << 8 | (long)var21_10[7] & 255L;
                    switch (v6) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                RenderableNotificationUtil.listOfLong = var17_3;
                RenderableNotificationUtil.listOfInteger = new Integer[5];
                var22 ^ 2200580006685932192L;
                RenderableNotificationUtil.CONST_1221 = 24;
                var22 ^ 5234598703545719913L;
                RenderableNotificationUtil.CONST_1218 = 20;
                RenderableNotificationUtil.map_1 = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                v8 = SecretKeyFactory.getInstance("DES");
                v9 = new byte[8];
                v10 = v9;
                v9[0] = (byte)(var22 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    v10 = v10;
                    v10[var1_12] = (byte)(var22 << var1_12 * 8 >>> 56);
                }
                var0_11.init(2, (Key)v8.generateSecret(new DESKeySpec(v10)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[2];
                var3_14 = 0;
                var4_15 = "\u00a9p\u00bc7\u00b1\u0098\"\u00e3\u00b7S+\u00a0\u000f^\u00a7\u001b";
                var5_16 = "\u00a9p\u00bc7\u00b1\u0098\"\u00e3\u00b7S+\u00a0\u000f^\u00a7\u001b".length();
                var2_17 = 0;
                while (true) {
                    break block13;
                    break;
                }
lbl86:
                // 1 sources

                while (true) {
                    var6_13[v11] = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[2] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
                    if (var2_17 < var5_16) ** continue;
                    break block14;
                    break;
                }
            }
            var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
            v11 = var3_14++;
            var8_19 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            ** while (true)
        }
        RenderableNotificationUtil.listOfLong_1 = var6_13;
        RenderableNotificationUtil.listOfLong_2 = new Long[2];
        RenderableNotificationUtil.listOfString[1] = "java/lang/Boolean";
        RenderableNotificationUtil.listOfString[3] = "java/lang/Long";
        RenderableNotificationUtil.listOfString[5] = "java/lang/Double";
        RenderableNotificationUtil.listOfString[7] = "java/lang/Integer";
        RenderableNotificationUtil.listOfString[11] = "java/lang/Void";
        RenderableNotificationUtil.listOfString[29] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_189(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_431(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2DE;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            RenderableNotificationUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_432(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RenderableNotificationUtil.calcInt_431(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_486(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_19(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3B28;
        if (listOfLong_2[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong_1[n2];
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
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            RenderableNotificationUtil.listOfLong_2[n2] = l4;
        }
        return listOfLong_2[n2];
    }

    private static long calcLong_20(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = RenderableNotificationUtil.calcLong_19(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_487(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_433(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 56;
            case 1 -> 28;
            case 2 -> 20;
            case 3 -> 43;
            case 4 -> 55;
            case 5 -> 30;
            case 6 -> 0;
            case 7 -> 41;
            case 8 -> 51;
            case 9 -> 53;
            case 10 -> 33;
            case 11 -> 60;
            case 12 -> 48;
            case 13 -> 13;
            case 14 -> 17;
            case 15 -> 9;
            case 16 -> 31;
            case 17 -> 52;
            case 18 -> 42;
            case 19 -> 16;
            case 20 -> 7;
            case 21 -> 6;
            case 22 -> 37;
            case 23 -> 63;
            case 24 -> 26;
            case 25 -> 57;
            case 26 -> 50;
            case 27 -> 44;
            case 28 -> 12;
            case 29 -> 36;
            case 30 -> 25;
            case 31 -> 47;
            case 32 -> 8;
            case 33 -> 61;
            case 34 -> 40;
            case 35 -> 45;
            case 36 -> 11;
            case 37 -> 27;
            case 38 -> 10;
            case 39 -> 34;
            case 40 -> 2;
            case 41 -> 22;
            case 42 -> 62;
            case 43 -> 19;
            case 44 -> 18;
            case 45 -> 49;
            case 46 -> 5;
            case 47 -> 46;
            case 48 -> 21;
            case 49 -> 14;
            case 50 -> 39;
            case 51 -> 3;
            case 52 -> 38;
            case 53 -> 15;
            case 54 -> 54;
            case 55 -> 24;
            case 56 -> 23;
            case 57 -> 4;
            case 58 -> 1;
            case 59 -> 32;
            case 60 -> 35;
            case 61 -> 29;
            case 62 -> 59;
            default -> 58;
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
        RenderableNotificationUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_403() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ")n;5j\u00045t9ip\u0010%wrxw\u0003#2/~l\u0005/r;5K\u00142h5u\u007f";
        objectArray[1] = Boolean.TYPE;
        RenderableNotificationUtil.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "D\u000b=eGwO\u0004,*:b]\u001e.i";
        objectArray[3] = Long.TYPE;
        RenderableNotificationUtil.listOfString[3] = "java/lang/Long";
        objectArray[4] = "htXq?itnZ-%}dm\u0011<!ubhKq$qwj\u0011\u00a0";
        objectArray[5] = Double.TYPE;
        RenderableNotificationUtil.listOfString[5] = "java/lang/Double";
        objectArray[6] = "~\n9bq;~\n.>}4dA. }!c0||(c";
        objectArray[7] = Integer.TYPE;
        RenderableNotificationUtil.listOfString[7] = "java/lang/Integer";
        objectArray[8] = "Z\u000fNPRMZ\u000fY\f^B@DY\u0012^WG5\u000bK\u000e";
        objectArray[9] = "1F,^Z\u001a\u0018\u007f0DXF\u0002k G\u0013W\u0005x&\u0002NQ\u001e~*BZ\u001a9o7XTZ\r1";
        objectArray[10] = "*T\u007f\u001bj\f\u0003mc\u0001hP\u0019ys\u0002#A\u001ejuG~G\u0005ly\u0007j\f\"}d\u001ddL\u0016#";
        objectArray[11] = Void.TYPE;
        RenderableNotificationUtil.listOfString[11] = "java/lang/Void";
        objectArray[12] = "\u00196\"RbT\u001965\u000en[\u0003}5\u0010nN\u0004\feM?";
        objectArray[13] = "[(3`9!G21<#5W1z-'=Q4 `*$]t\u0013\"$6U6'";
        objectArray[14] = ":]s {C&Gq|aW6D:me_0A` hF<\u0001fkgR0]:G[S;Kq|hT9J&J";
        objectArray[15] = "\"Rj\u0011PY>HhMJM.K#\\NE(Ny\u0011C\\$\u000e\u007fZLH(R#vpI#DhMG^\u007fd";
        objectArray[16] = "fXQJ}\u000bzBS\u0016g\u001fjA\u0018\u0007`\fl\u0004X\u000b{\u0017oCU\u0005{\u0017fD\u0018\u0010v\u000el\u0004x\u000b{\u0017oCU\u0005{\u0017fD";
        objectArray[17] = "Vt\u0013e9GJn\u00119#SZmZ($@\\(\u001a$?[_o\u0017*?[VhZ\u0005$FP`\u001d(*FPi\u001a\u001f2B\\";
        objectArray[18] = "v(1\u000b>St6xh5Hk3.\u0016,\u000e\u007f\t\"D7W";
        objectArray[19] = "\f\u0013O\u001bmI\u0007\u001c^T\fG\f\u0017Z\u000e";
        objectArray[20] = ".9&=o#2#$au7\" opq?$%5=|&(e3vs2$9our85e\bUr85\u0019$}y33.3";
        objectArray[21] = "5/X9o\u001a)5Zeu\u000e96\u0011tq\u0006?3K9|\u001f3sMrs\u000b?/\u0011Ex\u0001>8MTr\u0001.8Gc";
        objectArray[22] = "\u0018.6&\u0013U\u0018.!z\u001fZ\u0002e!d\u001fO\u0005\u0014q;L";
        objectArray[23] = "fa,z\u001aHz{.&\u0000\\jxe7\u0004Tl}?z\u0001Py\u007fe\u04ab";
        objectArray[24] = "DIM*g\u007fXSOv}kHP\u0004gzxN\u0015Yaa~BUM*[\u007fFYOvFo_OCjr";
        objectArray[25] = "C\u001c)\u001f\u000e!_\u0006+C\u00145O\u0005`R\u0010=I\u0000:\u001f\u00159\\\u0002`\u029a";
        objectArray[26] = "I\u0000r;\u0010=E\bspY1E\u0002rz\u0019|I\u0000sy\u00121^AVx\u001a'^\u000e}y\u0012\u001fK\u001f";
        objectArray[27] = "\nzn(wc\u0016`ltmw\u0006c'ei\u007f\u0000f}(df\f&|o+x\n|``lu\u0004|`ik87mgb`d\u0004jecKy\u0011aoofw\u0011afh";
        objectArray[28] = "iRPy\"|iRG%.ss\u0019G;.fth\u0016by$";
        objectArray[29] = Float.TYPE;
        RenderableNotificationUtil.listOfString[29] = "java/lang/Float";
        objectArray[30] = "cEa\u001d\u0019ea[(~\u0012~~^~\u0000\u000b8j";
        objectArray[31] = "\u0003;D5Q|\b4Uz9|\u0006;F";
        objectArray[32] = "Wl/i\u000b\u0002Kv-5\u0011\u0016[uf$\u0015\u001e]p<i\u0018\u0007Q0:\"\u0017\u0013]lf \u000b\u0016Hv!$W>\u007fl)7\u0011\u001e[";
        objectArray[33] = "\nWL\u0016B\u0005\nW[JN\n\u0010\u001c[TN\u001f\u0017m\r\u000b\u001bT";
        objectArray[34] = "\\+\u0007B(dW$\u0016\rU|D#\u001fD";
        objectArray[35] = "#\u0016PXG5(\u0019A\u0017$8=\u001f";
        objectArray[36] = "DH\u0000#eiZ@\u001al\u0007u]]";
        objectArray[37] = "v.&)\u0000/j4$u\u001a;z7od\u001d(|r/h\u00063\u007f5\"f\u00063v2os\u000b*|r\rn\u00043w;\u000fh\u00063\u007f5\"f\u00063v2";
        objectArray[38] = ":\u0017\nf#q&\r\b:9e6\u000eC+>v0K\u0018<8h&K9!<a'";
        objectArray[39] = "0*,!z\u001d?i6t\u001fNl)\u0013 yMl/$7\u001fH|-r<s\u001bj2%M";
        objectArray[40] = "iro!)#5<(dG\u043dR#q#5'#)d;:";
        objectArray[41] = "x\u001f\u000b@\u0005C A\u001fW|\\)\r\u0000K\u0010nxMP\u0012|\u0004\u007fO\u0002B\u0012H{M^,";
        objectArray[42] = "\\fWMU6\u00126M,X6\u001c\u0007@HJ6`5BF^0\u0000>HME[";
        objectArray[43] = "\u0015n:eO_I } !Y.b9#HQA%.aC0\u0013%xq@_T2:z!";
        objectArray[44] = "_\u007fLBa\u001f\f8\b\u000bYAK)\rS8EJ@\u001bT+@\u0000!\u001aUaG1";
        objectArray[45] = "\u000fsX`i\bZx\u0000b\u0002\u001c\u000f5`~x\u0012\u0004&dcn\u000f\u0002I]y|\u0013\u00043\u00048{\tbrJ2\u007f\t\u0013v\\`ms";
        objectArray[46] = "P\tR}\tRG_T&j\u0016IB@\u0016WV\u0016RCx\u001bR\u0014\u000e-";
        objectArray[47] = "RhoU$w\u000e&(\u0010J\u019aify\u0016,r\u0019a-Pr\u0018";
        objectArray[48] = "\u00050*7yq\bvn$A\u04ecj`/$.t\rs*9,";
        objectArray[49] = "\u0002\u001dJV\u0017:\r^P\u0003ri^\u001ea]\u0014zi\u000fIV\u001f|^\u0018/WHeQ\tT\u0002C=Sb";
        objectArray[50] = "\u001b\u001dc-h9GS$h\u0006\u008e \u0013un`<P\u0014!(>V\u001fK!)f8IQg5\u0006";
        objectArray[51] = "cp\u000f*\u0018r- \u0015K\u019e\u001ff%\u0013-\b#\"$Lsz 8t\b+\u0014v\"2\u0014K";
        objectArray[52] = "YV\u001dVR\u0014SC\u0005Y9\u01eb9PYO^\u0001RI\fHS";
        objectArray[53] = "\u0016\u0004*\u001a/AXT0{\u054c,\u0013Q6\u001d?\u0010WPiCM";
        objectArray[54] = "?/8OQ<ca\u007f\n?\u0142\u0004%0\u0002B)u!&PP";
        objectArray[55] = "b1D;\u0007\u0003>\u007f\u0003~i\u0404Y9W$\u000f\u001ee}V{Ql";
        objectArray[56] = "9j+F{\u0017e$l\u0003\u0015\u0019y\u001b5Ex\u0002o7R\u0000dH\u007f!#\u0004r\u001am[iJ%\u0005x*m\\w\u0017\u0002b8Ys\n>&9\u0006-x";
        objectArray[57] = "\rcI\u0003I3XbH\u0007 r\rvV\u000b j\bmS\u0002\u001d9\fgRfCg\u0014~V[\u0010c\u001e\u007f2\u0002Jd^qX_Yb\r\u001f";
        objectArray[58] = "RX~\u000b\u0002q\u000e\u00169Nl\u0530iRvF\u0011d\u0018V`\u0014\u0003\u001e";
        objectArray[59] = "0B.\u000e}\u0019)\u0017)\u0003\u0019\u001d<\u0005E\u0005r\u00188\u0012%\u000ex\u0013#y)\u0002s\u001b:\u0019\"\bx\u0000Q";
        objectArray[60] = "ff+h\u001b\u001a/7wly\u0016;{wd\u0015$l=)3Bsji|o\u0000\t27hxy";
        objectArray[61] = "CFi\u0019NS\u0016Gh\u001d'\u0015RSt\u0007C\u0000TW\u0012\u001fI\u001bI^/LM\u0011H:q\u0012U\bL\u0007\"\u0016_\t(^x\u0011\u001f\u0007B\u0003k\u0017Li";
        objectArray[62] = "!Bbb\u001fOtCcfv\r7EyB\u001f\t0_i\u0007\u001d\t1[p=H\b0_\u0019";
        objectArray[63] = "X\u0017+T\u0015*C^.\bx|X\u0001\u007f\u0014&{X\u001b{h\u001b|N\u0007rUHxD\u0006\u0016";
        objectArray[64] = "\u001bcV\u0001\u0018tG-\u0011Dv\u0231 i^L\u000baQmH\u001e\u0019";
        objectArray[65] = "P\r!\u001c>f\u0003\u001b>KOfC\u0019&h5cA\u00108L\u0015gR\f0A nTp<N\u007fvSOf^3l9K(\u00172pHO>E \n\u0002\u0001iZ5{\u0006\u0017;HO1H@$]>5^\u00126't{\t\r#Vpm[\u001fY\u0018(1@\u00107N2w\\p";
        objectArray[66] = "\u0005\u0013#\u0017>L\u0013Le\u0016@S\u0002\u000bD\u00068Qo\u001ddK\u007fBV\u0018z\u000b,<";
        objectArray[67] = "^-mV\u001eI\u000b,lRw\u000bR)SZ\u000b\tT!\u0016X\u000b\bP8,\r\n\tTQ";
        objectArray[68] = "^\u0016\u0016B7JB\n\u0007Q\t\bJ\u001b1Ll\u001e']\u000ePy\u0015G\u001f\u0000Fcs\u0018\u0000VTi\u001dN\u001a\u0010H\t";
        objectArray[69] = "\u0010\u000e\u0004p;\u000fL@C5U\u04c4+\u0004\f=(\u001aZ\u0000\u001ao:";
        objectArray[70] = "\u00072\u007f\u000e )\u000b 0VN\"\n)\u0000\n?{\u001d(q\u000e))\u000fR;@~6\u001a#?V,$`";
        objectArray[71] = "J~V\u0007{#\u00160\u0011B\u0015#\u001c3a\u001ds0+\"I\u0016x6\u001c5/\u0017//\u0013$TB$w\u0011O";
        objectArray[72] = "@e_\u0016,\u0000\u001c+\u0018SB\u02c4{oW[?\u0015\nkA\t-";
        objectArray[73] = "u39\u0007Tdbe?\\7:kf+\u001cp5\rf-\u0006^0mm'\rE[01x\u000eY5|5zR7";
        objectArray[74] = "jn\u0017e\u0010H6 P ~\u0231Q`\t#\u0007G?6\u0013e\u001b'";
        objectArray[75] = "^M\r0O\u0012\u001aV\u000eg=MKOr>SO}K_9=\u0018ENF9]ZKX\\_";
        objectArray[76] = ".\u0006\u0018\u0004;B2\u001a\t\u0017\u0005\u0014:\u000b?\n`\u0016WM\u0000\u0016u\u001d7\u000f\u000e\u0000o{";
        objectArray[77] = "&S)?\u007fI,F10\u0014\u0409FLo2\u007f[y[94$8";
        objectArray[78] = "+F7BWs-\u0004-T'eoA6IArNZ)Ibov_-_'4qF<BGv\u007fP&$";
        objectArray[79] = " c\u0007Q(S|-@\u0014F\u01b9\u001bh\u001dQ6Z{*\u0013G,";
        objectArray[80] = "\u001f-\u0013U\u0013K\u0018.\u0012O/\u001c\u0013()NJ\u000b\u00192\u000fOSs\u001c,\u0012GD\u000bE,\u000eP/";
        objectArray[81] = "DZ`\u0010\u0013\u0012\u0000AcGaMQX\u0007\u001e\u0004OF$\"\u000e\u001aM\u0002\u001d>\u0012\u000b^<";
        objectArray[82] = "T\u0011\u001aKvb\fO\u000e\\\u000f}\u0005\u0003\u0011@cOTBI\u001d\u000f%SA\u0013IaiWCO'";
        objectArray[83] = "}w\n\u007f9p.a\u0015(Hpnc\r\u001e/arf\u001f(\u0012q\u007fv\u001b\"'xy\nI5xan{M#*s\u00141\u0003t5fe5\u0015&'\u001c/{B92m+m\u0010+H'e:\u000f>9#sh\u001dDsm$w\b5w{verys\"vd\u001c5w *\nM#setd\u001b95y\u0014";
        objectArray[84] = "z\u0014\u0013\f\u0019r{\u0015Y\u000b(vy\u000f\u0001\u0005DD)J]^\u0018\u0013\u007f\u000f\u001a\u0007A)*\u000e\u001b\u0003(";
        objectArray[85] = "xg9\u0019\u0006q*:!C`v\"[kC\\x+2\"\u0012\u0000|";
        objectArray[86] = "\u000e\f3-\u0012~[\u0007k/yj\u000eJ\u001e(\u001fy#[1 \u0019yc\r!\u007f\u0004\u007f\u0012\t7-\u0016\u0005";
        objectArray[87] = "kV\"L:/}\tdMD0lNEA4#\u0001TbR$9{\r#U>_";
        Object[] objectArray2 = objectArray;
        objectArray[88] = "X\fy\u000fM\u001c\r\u0007!\r&\u000bO_e6Z\u001dTPum@[P\u000eh\u0012\u0019\u0005[\u000b\u001aVWWHLkRA\u0005Z6!\u001c\u0016\u001aOG%\nD\b5\u000b!SD\t[G%Q\u0018g\f\\x\u000bT[H]'U&\\D\u0006g\u0017WXRTum";
    }

    private static Class calcClass_358(long l, long l2) {
        Class<?> clazz = null;
        int n = RenderableNotificationUtil.calcInt_433(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            RenderableNotificationUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1074(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1075(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1076(long l, long l2) {
        int n = RenderableNotificationUtil.calcInt_433(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderableNotificationUtil.calcClass_358(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderableNotificationUtil.calcClass_358(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderableNotificationUtil.calcField_1074(clazz3, string2, clazz2)) != null) {
                    RenderableNotificationUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderableNotificationUtil.calcField_1075(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderableNotificationUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderableNotificationUtil.calcClass_358(1355017284498635L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1074(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1075(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1076(long l, long l2) {
        int n = RenderableNotificationUtil.calcInt_433(l, l2);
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
                String string2 = listOfString[n];
                int n3 = string2.indexOf(8);
                clazz3 = RenderableNotificationUtil.calcClass_358(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderableNotificationUtil.calcClass_358(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderableNotificationUtil.calcMethod_1074(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderableNotificationUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderableNotificationUtil.calcClass_358(1355017284498635L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderableNotificationUtil.calcMethod_1075(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderableNotificationUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderableNotificationUtil.calcClass_358(1355017284498635L, 0L);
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

    private static MethodHandle calcMethodHandle_358(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'x' || c == '\u00fb' || c == '\u00dd') {
                field = RenderableNotificationUtil.calcField_1076(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = RenderableNotificationUtil.calcMethod_1076(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_451(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RenderableNotificationUtil.calcMethodHandle_358(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_488(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RenderableNotificationUtil.class, "calcInt_432", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RenderableNotificationUtil.class, "calcLong_20", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(RenderableNotificationUtil.class, "calcObject_451", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

