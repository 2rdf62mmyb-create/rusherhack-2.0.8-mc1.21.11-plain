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
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.gui.render.state.pip.PictureInPictureRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Pose;
import net.minecraft.client.player.LocalPlayer;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.accessors.render.IMixinGuiRenderer;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ResizeableHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.client.impl.PictureInPictureRendererUtil;
import org.rusherhack.client.impl.QuaternionfScreenRectangleData;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventEntity;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class PlayerviewHudElement
extends ResizeableHudElement {
    private final BooleanSetting booleanSetting;
    private double doubleValue;
    private double doubleValue_1;
    public static boolean boolValue;
    private static Setting[] listOfSetting;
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
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-7573856936659036258L, 3653953512431316337L, MethodHandles.lookup().lookupClass()).calcLong_10(262465315051086L);
        long l = longValue ^ 0x6BED9EB52E87L;
        listOfObject = new Object[121];
        listOfString_2 = new String[121];
        PlayerviewHudElement.doVoid_863();
        map = new HashMap(13);
        PlayerviewHudElement.setSettingArray_25(null);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u0013L\u0015d\u0082\u0085\u0007.z8v5\u00fe\u001b\u0092\u0007\u0003\u00e1\u0096+\u00bdC\u0093j\u008bqf\u0089d\u00d8\u009d(\u00f3\u00c4x\u0089Q\u0016\u000f\u0081\u0011+6C|\u00f1 \u00d1\u0018ow\u0010\u00b1\u00d0`B]\u00a8_\u0083\u0091$A]\u00d9\u00b93W\u0092[)\u00b5\u00bb\u0010\u0088\u00e7\u00b8\u00d5\u00bd\u00de\u0013]\u00c0\u0083*\u00dblB\u0019E";
        int n2 = "\u0013L\u0015d\u0082\u0085\u0007.z8v5\u00fe\u001b\u0092\u0007\u0003\u00e1\u0096+\u00bdC\u0093j\u008bqf\u0089d\u00d8\u009d(\u00f3\u00c4x\u0089Q\u0016\u000f\u0081\u0011+6C|\u00f1 \u00d1\u0018ow\u0010\u00b1\u00d0`B]\u00a8_\u0083\u0091$A]\u00d9\u00b93W\u0092[)\u00b5\u00bb\u0010\u0088\u00e7\u00b8\u00d5\u00bd\u00de\u0013]\u00c0\u0083*\u00dblB\u0019E".length();
        int n3 = 48;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PlayerviewHudElement.calcString_846(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        listOfString = stringArray;
        listOfString_1 = new String[3];
        map_1 = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n6 = 0;
        String string2 = "@y\u00ba\u0015\u00fdT\u0080p<\u00c6D\u00f5\u00b9\u0085\u00d1\u0014a\u001eV[f\u00fa\u00ba\u0016";
        int n7 = "@y\u00ba\u0015\u00fdT\u0080p<\u00c6D\u00f5\u00b9\u0085\u00d1\u0014a\u001eV[f\u00fa\u00ba\u0016".length();
        int n8 = 0;
        do {
            byte[] byArray6 = string2.substring(n8, n8 += 8).getBytes("ISO-8859-1");
            int n9 = n6++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n9] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n8 < n7);
        listOfLong = lArray;
        listOfInteger = new Integer[3];
        boolValue = 5 >> 3;
        PlayerviewHudElement.listOfString_2[5] = "java/lang/Void";
        PlayerviewHudElement.listOfString_2[7] = "java/lang/Double";
        PlayerviewHudElement.listOfString_2[9] = "java/lang/Boolean";
        PlayerviewHudElement.listOfString_2[26] = "java/lang/Integer";
        PlayerviewHudElement.listOfString_2[27] = "java/lang/Float";
        PlayerviewHudElement.listOfString_2[31] = "java/lang/Long";
    }

    /*
     * Unable to fully structure code
     */
    public static void doclass_332_9(GuiGraphics var0, int var1_1, int var2_2, int var3_3, int var4_4, int var5_5, float var6_6, float var7_7, float var8_8, LivingEntity var9_9) {
        block3: {
            block2: {
                var10_10 = PlayerviewHudElement.longValue ^ 6566937118333L;
                var15_11 = var0;
                var13_12 = (float)(var1_1 + var3_3) / 2.0f;
                var14_14 = (float)(var2_2 + var4_4) / 2.0f;
                var7_7 = (float)Math.atan((var13_12 - var7_7) / 40.0f);
                var12_16 = PlayerviewHudElement.getSettingArray_25();
                var8_8 = (float)Math.atan((var14_14 - var8_8) / 40.0f);
                var13_13 = new Quaternionf().rotateZ(3.1415927f);
                var14_15 = new Quaternionf().rotateX(var8_8 * 20.0f * 0.017453292f);
                var13_13.mul((Quaternionfc)var14_15);
                var17_17 = var9_9;
                var16_18 = Globals.Minecraft.method_1561();
                var22_19 = 1.0f;
                var21_20 = var9_9;
                var20_21 = var16_18.method_3953((Entity)var17_17);
                var9_9 = var20_21.method_62425((Entity)var21_20, var22_19);
                4970080923687816134L ^ var10_10;
                var9_9.lightCoords = 0xF000F0;
                var9_9.shadowPieces.clear();
                var9_9.outlineColor = 5 >> 3;
                v0 = var9_9;
                if (var12_16 != null) break block2;
                if (!(v0 instanceof LivingEntityRenderState)) break block3;
                v0 = var9_9;
            }
            v1 = var0 = (LivingEntityRenderState)v0;
            var0.bodyRot = 180.0f + var7_7 * 20.0f;
            var0.yRot = var7_7 * 20.0f;
            if (var12_16 != null) ** GOTO lbl40
            if (v1.pose != Pose.FALL_FLYING) {
                v2 = var0;
                var0.xRot = -var8_8 * 20.0f;
            } else {
                v1 = var0;
lbl40:
                // 2 sources

                v2 = v1;
                v1.xRot = 0.0f;
            }
            v3 = var0;
            v2.boundingBoxWidth = v3.boundingBoxWidth / v3.scale;
            var0.boundingBoxHeight /= var0.scale;
            var0.scale = 1.0f;
        }
        var0 = new Vector3f(0.0f, var9_9.boundingBoxHeight / 2.0f + var6_6, 0.0f);
        9111123370185292243L ^ var10_10;
        2075023214775090604L ^ var10_10;
        2075023214775090604L ^ var10_10;
        2075023214775090604L ^ var10_10;
        PlayerviewHudElement.doclass_332_10(var15_11, (EntityRenderState)var9_9, var5_5, (Vector3f)var0, var13_13, var14_15, var1_1 - 50, var2_2 - 50, var3_3 + 50, var4_4 + 50);
    }

    @Subscribe
    private void setEventEntity(EventEntity object) {
        long l = longValue ^ 0x3B3AD000036CL;
        PlayerviewHudElement playerviewHudElement = object2;
        Object object2 = object;
        object = playerviewHudElement;
        Object object3 = object2;
        double d = ((EventEntity)object3).getDouble_4() / 360.0;
        double d2 = ((EventEntity)object3).getDouble_5() / 360.0;
        Object object4 = object;
        ((PlayerviewHudElement)object4).doubleValue = MathUtils.clamp(((PlayerviewHudElement)object4).doubleValue + d2, -2.0, 2.0);
        ((PlayerviewHudElement)object4).doubleValue_1 = MathUtils.clamp(((PlayerviewHudElement)object4).doubleValue_1 + d, -2.0, 2.0);
    }

    @Override
    public double getHeight() {
        return 70.0;
    }

    private static void doclass_332_10(GuiGraphics object, EntityRenderState class_100172, float f, Vector3f vector3f, Quaternionf quaternionf, Quaternionf quaternionf2, int n, int n2, int n3, int n4) {
        long l = longValue ^ 0x15716055D16AL;
        GuiGraphics class_3322 = object;
        PlayerviewHudElement.doVoid_862();
        object = (IMixinGuiGraphics)class_3322;
        object.getGuiRenderState().method_70922((PictureInPictureRenderState)new QuaternionfScreenRectangleData(class_100172, vector3f, quaternionf, quaternionf2, n, n2, n3, n4, f, object.getScissorStack().method_70863()));
    }

    @Override
    public double getWidth() {
        return 50.0;
    }

    public PlayerviewHudElement() {
        long l = longValue ^ 0x230B4D7ACEE8L;
        PlayerviewHudElement playerviewHudElement = this;
        long cfr_ignored_0 = 0x742F1CE2A4CEDC46L ^ l;
        PlayerviewHudElement playerviewHudElement2 = this;
        long cfr_ignored_1 = 0x6453A5A4B4C8AF50L ^ l;
        super("PlayerView");
        PlayerviewHudElement playerviewHudElement3 = this;
        long cfr_ignored_2 = 0x2EAEB29A3B40423L ^ l;
        playerviewHudElement3.booleanSetting = new BooleanSetting("Forward", (3 ^ 3) != 0);
        playerviewHudElement2.doubleValue_1 = 0.0;
        playerviewHudElement2.doubleValue = 0.0;
        playerviewHudElement.setDescription(BindManagerBase.calcString_1178(":b\b/\u001a.\u0017'\tb\r'\t1\u0012-\u0015b\u0014$[6\u0013'[2\u0017#\u0002'\t"));
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[3 ^ 3] = this.booleanSetting;
        playerviewHudElement.registerSettings(settingArray);
    }

    private static void doVoid_862() {
        long l = longValue ^ 0x28C96415906EL;
        IMixinGameRenderer iMixinGameRenderer = (IMixinGameRenderer)Globals.Minecraft.gameRenderer;
        IMixinGuiRenderer iMixinGuiRenderer = (IMixinGuiRenderer)iMixinGameRenderer.getGuiRenderer();
        Map<Class<PictureInPictureRenderState>, PictureInPictureRenderer<?>> map = iMixinGuiRenderer.getPictureInPictureRenderers();
        if (map.containsKey(QuaternionfScreenRectangleData.class)) {
            return;
        }
        map = new HashMap(map);
        map.put(QuaternionfScreenRectangleData.class, new PictureInPictureRendererUtil(iMixinGuiRenderer.getBufferSource(), Globals.Minecraft.method_1561()));
        iMixinGuiRenderer.setPictureInPictureRenderers(map);
    }

    @Override
    public void renderContent(RenderContext object, double d, double d2) {
        double d3;
        double d4;
        block6: {
            block7: {
                Setting[] settingArray;
                block5: {
                    int n;
                    block4: {
                        long l = longValue ^ 0x652B8BFE9333L;
                        PlayerviewHudElement playerviewHudElement = object2;
                        Object object2 = object;
                        object = playerviewHudElement;
                        d4 = -InputUtils.getMouseX();
                        d3 = -InputUtils.getMouseY();
                        settingArray = PlayerviewHudElement.getSettingArray_25();
                        n = ((Boolean)((PlayerviewHudElement)object).booleanSetting.getValue()).booleanValue();
                        if (settingArray != null) break block4;
                        if (n == 0) break block5;
                        n = 3 >> 1;
                    }
                    boolValue = n;
                    d4 = 0.0;
                    d3 = 0.0;
                    if (settingArray == null) break block6;
                }
                if (Globals.Minecraft.screen == null) break block7;
                d4 += ((HudElement)object).getStartX() + ((ScaledElementBase)object).getScaledWidth() / 2.0;
                d3 += ((HudElement)object).getStartY() + ((ScaledElementBase)object).getScaledHeight() / 2.0 - 20.0;
                if (settingArray == null) break block6;
            }
            Object object3 = object;
            d4 = (int)(-(((PlayerviewHudElement)object3).doubleValue_1 * 100.0));
            d3 = (int)(-(((PlayerviewHudElement)object3).doubleValue * 100.0));
        }
        float f = 0.0625f;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        if (((LivingEntity)class_7462).method_6128()) {
            f = 1.0f;
        }
        Object object4 = object;
        double d5 = ((HudElement)object4).getStartX();
        double d6 = ((HudElement)object4).getStartY();
        double d7 = d5 + ((ScaledElementBase)object).getScaledWidth();
        double d8 = d6 + ((ScaledElementBase)object).getScaledHeight();
        float f2 = (float)((d5 + d7) / 2.0 - d4);
        float f3 = (float)((d6 + d8) / 2.0 - d3);
        int n = Math.max(2 ^ 3, (int)Math.round(30.0 * ((ResizeableHudElement)object).getScale()));
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        float f4 = f3;
        float f5 = f2;
        float f6 = f;
        int n2 = n;
        int n3 = (int)Math.ceil(d8);
        int n4 = (int)Math.ceil(d7);
        int n5 = (int)Math.floor(d6);
        int n6 = (int)Math.floor(d5);
        GuiGraphics class_3322 = ((RenderContext)object2).graphics();
        PlayerviewHudElement.doclass_332_9(class_3322, n6, n5, n4, n3, n2, f6, f5, f4, (LivingEntity)ChatTypeDecoration);
        boolValue = 5 >> 3;
    }

    public static void setSettingArray_25(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_25() {
        return listOfSetting;
    }

    private static IdentifierException calcclass_151_406(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_846(byte[] byArray) {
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

    private static String calcString_847(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x56A1;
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
            PlayerviewHudElement.listOfString_1[n2] = PlayerviewHudElement.calcString_846(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1066(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerviewHudElement.calcString_847(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1213(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1058(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2180;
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
            PlayerviewHudElement.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1059(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PlayerviewHudElement.calcInt_1058(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1214(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1060(long l, long l2) {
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
            case 0 -> 2;
            case 1 -> 50;
            case 2 -> 55;
            case 3 -> 10;
            case 4 -> 49;
            case 5 -> 33;
            case 6 -> 9;
            case 7 -> 58;
            case 8 -> 26;
            case 9 -> 44;
            case 10 -> 1;
            case 11 -> 59;
            case 12 -> 29;
            case 13 -> 35;
            case 14 -> 12;
            case 15 -> 0;
            case 16 -> 54;
            case 17 -> 36;
            case 18 -> 56;
            case 19 -> 8;
            case 20 -> 24;
            case 21 -> 23;
            case 22 -> 57;
            case 23 -> 45;
            case 24 -> 15;
            case 25 -> 28;
            case 26 -> 22;
            case 27 -> 5;
            case 28 -> 53;
            case 29 -> 13;
            case 30 -> 41;
            case 31 -> 51;
            case 32 -> 42;
            case 33 -> 31;
            case 34 -> 40;
            case 35 -> 27;
            case 36 -> 52;
            case 37 -> 18;
            case 38 -> 19;
            case 39 -> 21;
            case 40 -> 16;
            case 41 -> 30;
            case 42 -> 14;
            case 43 -> 43;
            case 44 -> 32;
            case 45 -> 47;
            case 46 -> 11;
            case 47 -> 63;
            case 48 -> 48;
            case 49 -> 39;
            case 50 -> 61;
            case 51 -> 6;
            case 52 -> 4;
            case 53 -> 34;
            case 54 -> 37;
            case 55 -> 38;
            case 56 -> 46;
            case 57 -> 25;
            case 58 -> 60;
            case 59 -> 7;
            case 60 -> 3;
            case 61 -> 62;
            case 62 -> 20;
            default -> 17;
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
        PlayerviewHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_863() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = " :s?+;< qc1/,#:r5'*&`?8>&fur:+<;{c*`=-zu<<a\u0001Yx!'!\u000fax\u001e<.8|x:=";
        objectArray[1] = "U@~*h=U@ivd2O\u000bihd'Hz;57`\r";
        objectArray[2] = "(\u001e:,,;(\u001e-p 42U-n !5$}1sv%\u0017/q2\r~I\u007f6";
        objectArray[3] = "h8\u0001j!Ih8\u00166-Frs\u0016(-Su\u0002Mt\u007f\u0010";
        objectArray[4] = "fFi+\u001a.z\\kw\u0000:j_ f\u00042lZz+\u00016yX \u0420";
        objectArray[5] = Void.TYPE;
        PlayerviewHudElement.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "\u0005\u001fh@9G\u0005\u001f\u007f\u001c5H\u001fT\u007f\u00025]\u0018%-_f\u001b]";
        objectArray[7] = Double.TYPE;
        PlayerviewHudElement.listOfString_2[7] = "java/lang/Double";
        objectArray[8] = "_r*ZOyT};\u0015#zZ\u007f9Z\u000f";
        objectArray[9] = Boolean.TYPE;
        PlayerviewHudElement.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "NI\u0019M\t\u0001RS\u001b\u0011\u0013\u0015BPP\u0000\u0017\u001dDU\nM\u0012\u0019QWP\u0011\u001e\u001aE^\fM\u055a";
        objectArray[11] = "\u0001M\u0000\u001a97\nB\u0011UD/\u0019E\u0018\u001c";
        objectArray[12] = "$<c<\u0010\t8&a`\n\u001d(%*q\u000e\u0015. p<\u0003\f\"`bw\u0003\b><a<\n\t/`Lg\u00069'+iw\f\b";
        objectArray[13] = "\u0002@ad8&\u001eZc8\"2\u000eY()%!\b\u001cd#$7Cpo$.\u001e\f\\g-/!/Su/";
        objectArray[14] = "qo\u0007\\Y\u001amu\u0005\u0000C\u000e}vN\u0011D\u001d{3\u0013\u0017_\u001bws\u0007\\i\u0000qq\u0005\u0013E<{i\u0014\u001bE\b";
        objectArray[15] = "n\u0016yz0\u007fr\f{&*kb\u000f07-xdJx1#~t\u0016{z\u000bLd\u0005j!0oB\u000bp2+mt\u0016\u007f6.o";
        objectArray[16] = "(RRPxO\u0001kNJz\u0013\u001b\u007f^I1\u0002\u001clX\fl\u0004\u0007jTLxO {IVv\u000f\u0014%";
        objectArray[17] = "\b\u0018@si\u0012\u0014\u0002B/s\u0006\u0004\u0001\t>w\u000e\u0002\u0004Ssz\u0017\u000eDR454\u0004\u000bK8\u007f\"\u000b\u000fJ8u\u0013%\u000bT8";
        objectArray[18] = "@=l]e6@={\u0001i9Zv{\u001fi,]\u0007/G>";
        objectArray[19] = " B(8Oy B?dCv:\t?zCc=xo'\u0012";
        objectArray[20] = "\u0002\u000e;\u0007\u0018\u001f\u001e\u00149[\u0002\u000b\u000e\u0017rJ\u0005\u0018\bR/L\u001e\u001e\u0004\u0012;\u00079\u000f\u0019\b5G\r";
        objectArray[21] = "\f&F0\u001eN\u0007)W\u007f\u007f@\f\"S%";
        objectArray[22] = "\u0019\n/A#7\u0005\u0010-\u001d9#\u0015\u0013f\f=+\u0013\u0016<A02\u001fV:\n?&\u0013\nf=4,\u0012\u001d:,>,\u0002\u001d0\u001b";
        objectArray[23] = ",\u001bwv<J,\u001b`*0E6P`40P1!0kc";
        objectArray[24] = "/\u007fk\ns\\3eiViH#f\"Gm@%cx\n`Y)#yPhE3#EJq\\4XxMmZ";
        objectArray[25] = "#_9@s\u000e(P(\u000f\u0010\u0003=V";
        objectArray[26] = Integer.TYPE;
        PlayerviewHudElement.listOfString_2[26] = "java/lang/Integer";
        objectArray[27] = Float.TYPE;
        PlayerviewHudElement.listOfString_2[27] = "java/lang/Float";
        objectArray[28] = ";\u001fc\u0010`];\u001ftLlR!TtRlG&%&\r=\r";
        objectArray[29] = "rNM1'5rNZm+:h\u0005Zs+/ot\r,}";
        objectArray[30] = "u?$NvAi%&\u0012lUy&m\u0003h]\u007f#7NeDsc%\u0005e@o?&NlA~c\u0011\u0005w]`(\"\u0002hQR8'%hQw(-\u0014";
        objectArray[31] = Long.TYPE;
        PlayerviewHudElement.listOfString_2[31] = "java/lang/Long";
        objectArray[32] = "+RKU8r+R\\\t4}1\u0019\\\u00174h6h\u000eNd";
        objectArray[33] = "WB\u0010GYmKX\u0012\u001bCy[[Y\nGq]^\u0003GJhQ\u001e0\u0005DzY\\\u0004";
        objectArray[34] = " u\u001f\f\b<\tL\u0003\u0016\n`\u0013X\u0013\u0015Aq\u0014K\u0015P\u001cw\u000fM\u0019\u0010\b<(\\\u0004\n\u0006|\u001c\u0002";
        objectArray[35] = "=u\"\"\u000bG=u5~\u0007H'>5`\u0007] Og<V\u001aa";
        objectArray[36] = ":'a\r$u:'vQ(z lvO(o'\u001d-\u001aq";
        objectArray[37] = "\u001f\u0013<)7\\\u001f\u0013+u;S\u0005X+k;F\u0002)y5c\u0002";
        objectArray[38] = "OrPmk'OrG1g(U9G/g=RH\u001cz1";
        objectArray[39] = "\u0010\\^|\"m\u0012B\u0017\u0003=c\u000bKK<!m\u0011H";
        objectArray[40] = "'\u0016(7S\u0019%\baHL\u0017<\u0001=wP\u0019&\u0002,";
        objectArray[41] = "FGr\u001c)~FGe@%q\\\fe^%d[}7\u0002t&\u001f";
        objectArray[42] = "F\r'E\u001d\fX\u0005=\n\u007f\u0010_\u0018";
        objectArray[43] = "\u0011Tm98\u000e\u0011Tze4\u0001\u000b\u001fz{4\u0014\fn-'`W";
        objectArray[44] = "\u0005\u0007Rl9\u001a\u0007\u0019\u001b\u00146\u0016\u001e\u001aGq5";
        objectArray[45] = "dt^9{ixn\\ea}hm\u0017teunhM9`q{j\u0017r\u007fyerJ9n}fc\u0017\u03c0";
        objectArray[46] = "QXB\tJ\u0012MB@UP\u0006]A\u000bDW\u0015[\u0004PSQ\u000bM\u0004hFL\u000fk^LKK";
        objectArray[47] = "o\u0010\u0000\u001d}{q\u0018\u001aR\u001eou";
        objectArray[48] = "gNUCq7{TW\u001fk#kW\u001c\u000eo+mRFCb2a\u0012S\u000e`'{O]\u001fplzY\\\tf0&u\u007f\u0004{+f{G\u0004Q'fXW\u001ff0";
        objectArray[49] = "u\u001ebWMEu\u001eu\u000bAJoUu\u0015A_h$\"L\u0019\u001b?\u0018z\u0018S_DO#@\u0018";
        objectArray[50] = "Ua3i%JUa$5)EO*$+)PH[pr\u007f";
        objectArray[51] = "\u0010u\"A\u0006\u0007\fo \u001d\u001c\u0013\u001clk\f\u0018\u001b\u001ai1A\u0015\u0002\u0016)$\f\u0017\u0017\ft*\u001d\u0007\\\rb+\u000b\u0011\u0000QN\b\u0006\f\u001b\u0011@$\u0002\u0011 \u001ai!\n\u0006\u0017\r";
        objectArray[52] = "\u0016T3>Zf\u0016T$bVi\f\u001f$|V|\u000bnv!\u0005=@";
        objectArray[53] = " }yb`%\tDexby\u0013Pu{)h\u0014Cs>tn\u000fE\u007f~`%(Tbdne\u001c\n";
        objectArray[54] = "d\u00014i\fhd\u0019~\u0003\u0012l!-;b'l;\u000e+y&}4\u001e+\u0003\u0000o#\u000f/2\f:2b";
        objectArray[55] = "V#i^\\IS?=\u000eb\u01adlci\u0016[L\u0014!o\u0013\u0019";
        objectArray[56] = "T\u0012,+\u001a7G\u0001;|`\u0522*LdkYtR\u000ebn\u001b\n";
        objectArray[57] = "~sB\u0017\u0000\rz8I\u001dc\u0001fdG\u000e\u0002\fzAV\u0016c\u0004<bC\f\u001a\rpc\u0004g][>oG\u001e\\U:g;";
        objectArray[58] = "\u0017',\u0017p\n\u0018t\"\f\n\u000b\u00119,\nf9B|v]\nPMz!\u0011sQC~)m";
        objectArray[59] = "C/Z6,`\u0011,^e]>Ciyn9,C\u0015I:=)El@v<n.";
        objectArray[60] = "\u0004wRX\nN\u001cs\r\u000e3F\u0002fW^d\u0015X0\t\u00033JS2JW\t\u0017\u0003o\f";
        objectArray[61] = "/\t\u0010$G\u0003iZ\u00062?\u0192\u0010\n\u00152\u000e\u001fw\b\u0016dG~/H\u0003h^\u0019-KU!?";
        objectArray[62] = "9\u0002]q\u0010 j\u0014R\u007f+1-\u0012O{J5,{XvVf;\u0005Id\u0013 W";
        objectArray[63] = "\u000f$<dpA\u001c7+3\n\u0258qzt$3\u0002\t8r!q|";
        objectArray[64] = "h1[t\u0017yshGqka\u007fuU/\u0007S,3\trV\u0004ju\u000f3U\u007fh1K8kf\"0L-Q;rm\nH\u0010jocI!\u0017~#q5";
        objectArray[65] = "!\u0006*\fSA!\u001b>SiV<\u0005\tS\u0002E,\u0003<s\u000fa0\u0012-O\u0013T\u000b\u00147^\u0004C<\u0003*2\u0016H(\t2U\u0012\u0003#\u0003Q";
        objectArray[66] = "V^'`O(P])43:\fB.<Z65L.,^PU\u0014u<O)T\u001aq43";
        objectArray[67] = "3sm|>\u0002+mm6[@7ba|'W Vm{'[<b{\u0007b\u0002#hi{ \u00055`1\u0007`B5m<\u007f>T*3\u0000";
        objectArray[68] = "\u001d\u000bErf.\u0018\u0017\u0011\"X\u048d'M\u0007-8i_\u0013\u00112fU";
        objectArray[69] = "+R*iWXw\u0012;,jR&\u0013\u0006s\u0017F&>C)PEr\u0011;kV@0o";
        objectArray[70] = ",D6\u0005_\u0019+Pz\u0017#\u001e6G/\u0003tMl\u0011pW#\u0012g\u00132\n\u0019O7Nt";
        objectArray[71] = "\u0005\u0002\n\u001cpk\u0006\f\u000eTO>\u0001\u0019\u0015\\Om_\u0006KX7/Y\u0003\t&rj\u001dG\f^0l\u0018\u0005r";
        objectArray[72] = "dEe4\"ggKa|\u001d5xP{\u000e f|\u0000cvb`yB\u001d3'$=Geq!!\u007f9";
        objectArray[73] = "V)\u0015\t0\u0016\\)\u0016\u0002\u000f\u0005X(-\u0007f\u000eXTKVwSK,\tPr\u00115";
        objectArray[74] = "LWm@*MW\u001fj\u0000\u0010AK\t\u0011J(CQ\f~^wXMmk\u000blU\f\u0004pCk\u00156";
        objectArray[75] = "\u0007\u0012\u001eo%d\u0001\u0011\u0010;YbS\r\u000e3\u001er:WBa4`CVLe<\u001c\u0007\u0012\u001eo%d\u0001\u0011\u0010;Y";
        objectArray[76] = "\\.\u000bV\f,\\3\u001f\t6/A-(\t](Q+\u001d)P\fM:\f\u0015L9v<\u0016\u0004[.A+\u000bhI%U!\u0013\u000fMn^+pSN;Lm\b\rX$\u0012Q";
        objectArray[77] = "NStT[\u0001K\u001db\u000ed\u001eR\u000eo\b3I\u0003[4[d\r\u0003\u001c;[\u0015\bM\na";
        objectArray[78] = "t(\u007fz)mt5k%\u0013zi+N9}{i-_#noo:\u00045)yij;&#{4W";
        objectArray[79] = "|\u000e\u0001WL\u000bd\n^\u0001u\u0003z\u001f\u0004Q\"P N\\\u0002u\u000f+K\u0019XOR{\u0016_";
        objectArray[80] = "\u001dQ\u000e\u007f(\u0000\u0018MZ/\u0016\u03bc'\u001dFrd\u0014N^Sr{";
        objectArray[81] = "#N4l5B!I<aLS.\u001c?r\u001b\u0004pN`\u001e>\u0006)\f<'+O+\u001d";
        objectArray[82] = "+<=\u0016eW'i,{i\u000b*2$\u0017[YncyA\fZi9-FaZ'0z{7\u001e92\u007f\u0003i\b&lC";
        objectArray[83] = "\f2K\u0006VU\u000b&\u0007\u0014*R\u00161R\u0000}\u0002Nl\fU*]\u001a?\u000f\nS\u0002\u000e?\u000b";
        objectArray[84] = "-G2n c*S~|\\d7D+h\u000b4o\u0019u<\\k;Jvb%4/Jr";
        objectArray[85] = "E`b\u0003\u0010Z@|6S.\u02a3\u007f$`JKH\u0003fg\\C\u0010\u007f";
        objectArray[86] = "gNyw/94Zl4@&:WKr)3+z\u00103z1nUhq|4,+";
        objectArray[87] = "&,\u0002B%e>(]\u0014\u001cm =\u0007DK>zl_\u0016\u001caqi\u001aM&<!4\\";
        objectArray[88] = "g_{*u-`\u0011$(\r<a\u0012\u001d#d7a\u0002\u0006%l<l\u0012Fu7+5\u0010>71.wn";
        objectArray[89] = "t\tP\u0004Z\u0007l\r\u000fRc\u000fr\u0018U\u00024\\(I\r^c\u0003#LH\u000bY^s\u0011\u000e";
        objectArray[90] = "8\f'\u0010SX~Vv\u0015cW-@(\u000e\u000fe{\ruRcJ<\u00063W\u0018HxB8i\u0019\n.\u00004\u0014\u0002S2\u0005H";
        objectArray[91] = ">\u007f\fR^Umo\u000bW2\rj~\r\f^?8:]U\th=e\u001f\u0005[\r;a\u0016W2";
        objectArray[92] = "6gYu&]4`Qx_L;5Rk\b\u001beb\n\u00074@:\"Lc;\u001349";
        objectArray[93] = "K\u0001\u0018?\u000f\u0000L\u0015T-s\u0007Q\u0002\u00019$W\t__ns\u0015\\\u0015\u0006*\u001e\u0013Q_\u000e";
        objectArray[94] = "-{\"hmM4(ij\u000bZ6/=,\u000b\fh>a*sNn;#T6\u000b*\u007f&,t\r/=Xi1Ik8 +7L)Fens\b,>'hvJR";
        objectArray[95] = "\u00180\u0017O?CDp\u0006\n\u0002I\u0015q;U\u007f]\u0015]~\u000f8^As\u0006M>[\u0003\r";
        objectArray[96] = "&-jn;0$*bcB*'ne{.\u0018s/;%B7z}|,(q ,y\u001c";
        objectArray[97] = "RrO\u000e=AQ|KF\u0002\u001f[~7Uo\u0019\u000bhN\n{\u0019\u000f\u000eVYaCTw\tMaG2oZW;\u001cK0NW?z";
        objectArray[98] = "O\u0000\t-'bW\u0004V{\u001ejI\u0011\f+I9\u0013@U|\u001ef\u0018E\u0011\"$;H\u0018W";
        objectArray[99] = ".Ft\u0015<*f\u0016b\u0000S>\u001fBt\u0011bsx@wG+\u0012 \u0000bK2u\"\u00034\u0002S";
        objectArray[100] = "n:m*u|k&9zK\u051eT~oc.n(<hu&6T|/u+;,\"9ju\u0007";
        objectArray[101] = "t6BdK$o~E$q7ipWi\u001c\u001d\u000en\u000e,\b(43^qNMt6BdK$o~E$q";
        objectArray[102] = "\u0001.kLEi\u00042?\u001c{\u03dd;<<\u0001C~E-.D\u0005\u0012Z>2E\u001dk\u0005*2A{sV0h\u001a\u0002,B0l|\u001a\u007fXj7\u0005EkXnQ\u001d\u0016q\u00025(B\u0002q\u0006S0\u0011\u0018+]*o\u0005\u0018/;1aE\u0002w\u0001l1\u0018D\u0012Ych\u0005\u001e(\u000435C{p\u000bj(\u0019A-[7n|\u0019l\u00011+F\u000b(\u0006#QG\u0003}[o)\u0019\u0015b\u0005S";
        objectArray[103] = "pB\u0014\u0018sU#V\u0001[\u001cJ-[&\u001du_<w}\\&]yY\u0005\u001e X;'";
        objectArray[104] = "Y\u0012w\u000e)\u001c^\\(\fQ\r__\u0011\u00078\u0006_O\u0015\r=\u001eR#wV)[L[5P,\u00192";
        objectArray[105] = "`\u001e ]\f]b\u0019(PuLmL+C\"\u001b3\u001cr/\u0016D6A\"J\u0004S2Y";
        objectArray[106] = "\u001d\u00186\u0019\u001eL\u001b\u0015|\u0011aJ\u0005\u0019%\u0000a\u001a\u0019\u001b,F\u0019D\u000f\u0004rz";
        objectArray[107] = ";@,bH\u001d \b+\"r\u000e&\u00069o\u001f&A\u0018`*\u000b\u0011{E0wMt;@,bH\u001d \b+\"r";
        objectArray[108] = "%\u0015\u0002T[thG\u0015P?y:\u00063\u0015^L:\u001c\u0010\u0005E{-zEP\u0000j>\u0000\u0017\u0011U{0z";
        objectArray[109] = "&j=+!R#vi{\u001f\u01d5\u001c)6$rUe(8 z";
        objectArray[110] = "0\u000b=\u0004jm4@6\u000e\tr2\u0006D\u001a4j7\u0011=\u0013xkpz*Iir$\u0003#\u0005h5O\u0014y\u0014qa6\u001d5\u00156\n";
        objectArray[111] = "JN\\{E2OR\b+{\u01b7p\u000e\\3B7\bLZ6\u0000";
        objectArray[112] = "E\\W\u0000S1FRSHlaHAK:Q0]\u0019QB\u00136X[/\u0007Vr\u001c^WEPw^ ";
        objectArray[113] = "*eO\u0019\u0015\u000e2a\u0010O,\u0006,tJ\u001f{Uv\"\u0015K,\n} W\u0016\u0016W-}\u0011";
        objectArray[114] = "n2}S{U=&h\u0010\u0014^3+XGoN$6lVuB8W+W\u007f\u0014?0)T)]^llEt\u0019&2zZ*%";
        objectArray[115] = "%\u001d^z}p&\u0013Z2B1\"\u001c@,Bv\u007f\u0019\u001f>:4y\u001c]@&;\"]\u001d}.v,^&";
        objectArray[116] = "\u000eF_e\u0001X\u000bZ\u000b5?I4^\u00042\u0007JMQ\u0014'\u000e#QZ\u0002mVZ^J\u0017d?";
        objectArray[117] = "&BQ lj#^\u0005pR\u0503\u001cP\u0006mj}bA\u0014(,\u0011gQ\u0016z.x`EZhRs,\u0006\u0012uh.|[T\u0010/wyRQ)9qn\u0004kjhmm\u0005\u0002q j-?\u0011*.`&V\nb) \u001c^\u0006skwe\u0001\u0012so\u0011}R\b)4h\"F\b-Rpq\\Rv+/e\\V\u00103|\u007f\u0006\rilh\u007f\u0002k+*~|\u0003\u0013u<a\"?";
        objectArray[118] = "'6h[$5'.\"1:1b\u000eqP.'y/AM<7}U#L4erhp\\3`\u001e";
        objectArray[119] = "\u0010\u0007Dh&$F\u001c[y^+\u001dmO/1<\u000f\u0012M(91";
        Object[] objectArray2 = objectArray;
        objectArray[120] = "\u0000%gB[\b\u0018!8\u0014b\u0000\u00064bD5S\\e8\u0015b\u0013W&6\u0017\u0013\u0016\u00190l";
    }

    private static Class calcClass_766(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerviewHudElement.calcInt_1060(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerviewHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2298(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2299(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2300(long l, long l2) {
        int n = PlayerviewHudElement.calcInt_1060(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerviewHudElement.calcClass_766(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerviewHudElement.calcClass_766(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerviewHudElement.calcField_2298(clazz3, string2, clazz2)) != null) {
                    PlayerviewHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerviewHudElement.calcField_2299(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerviewHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerviewHudElement.calcClass_766(1538892280340143L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2298(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2299(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2300(long l, long l2) {
        int n = PlayerviewHudElement.calcInt_1060(l, l2);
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
                clazz3 = PlayerviewHudElement.calcClass_766(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerviewHudElement.calcClass_766(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerviewHudElement.calcMethod_2298(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerviewHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerviewHudElement.calcClass_766(1538892280340143L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerviewHudElement.calcMethod_2299(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerviewHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerviewHudElement.calcClass_766(1538892280340143L, 0L);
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

    private static MethodHandle calcMethodHandle_766(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'm' || c == '\u00c3' || c == '\u00ff' || c == 'F') {
                field = PlayerviewHudElement.calcField_2300(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerviewHudElement.calcMethod_2300(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1067(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerviewHudElement.calcMethodHandle_766(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1215(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerviewHudElement.class, "calcObject_1066", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerviewHudElement.class, "calcInt_1059", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(PlayerviewHudElement.class, "calcObject_1067", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

