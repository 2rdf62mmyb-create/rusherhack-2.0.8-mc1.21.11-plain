/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2LongMap;
import it.unimi.dsi.fastutil.objects.Object2LongOpenHashMap;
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
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec2;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.Mode34_2;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.StringBufferUtil14;
import org.rusherhack.client.impl.Vec3PlayerData;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class LogoutSpots
extends ToggleableModule {
    private final EnumSetting<Mode34_2> enumSetting;
    private final Map<String, Vec3PlayerData> map;
    private final Object2LongMap<Player> object2LongMap;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Integer> numberSetting;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Float> numberSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final ColorSetting colorSetting_1;
    private final NumberSetting<Float> numberSetting_2;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    public static LogoutSpots logoutSpots;
    private final BooleanSetting booleanSetting_8;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map_1;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_2;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void onDisable() {
        long l = longValue ^ 0x4E54E609B7F9L;
        this.map.clear();
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        IRenderer3D iRenderer3D;
        Iterator<Vec3PlayerData> iterator;
        String string;
        block10: {
            block9: {
                boolean bl;
                block8: {
                    long l = longValue ^ 0x57608896535DL;
                    string = Search.getString();
                    LogoutSpots logoutSpots = iterator;
                    iterator = object;
                    object = logoutSpots;
                    bl = (Boolean)((LogoutSpots)object).booleanSetting_8.getValue();
                    if (string == null) break block8;
                    if (!bl) break block9;
                    bl = (Boolean)((LogoutSpots)object).booleanSetting_4.getValue();
                }
                if (bl) break block10;
            }
            return;
        }
        IRenderer3D iRenderer3D2 = iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
        iRenderer3D2.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
        iRenderer3D2.setLineWidth(((Float)((LogoutSpots)object).numberSetting_1.getValue()).floatValue());
        iterator = ((LogoutSpots)object).map.values().iterator();
        block0: while (true) {
            Iterator<Vec3PlayerData> iterator2 = iterator;
            while (iterator2.hasNext()) {
                float f;
                Vec3PlayerData vec3PlayerData;
                Vec3PlayerData vec3PlayerData2 = iterator.next();
                if (string != null) {
                    Vec3PlayerData vec3PlayerData3 = vec3PlayerData2;
                    Player class_16572 = vec3PlayerData3.Player;
                    Level class_19372 = ((Entity)class_16572).method_73183();
                    Minecraft class_3102 = Globals.Minecraft;
                    ClientLevel NarrationElementOutput = class_3102.level;
                    if (class_19372.method_27983() != ((Level)NarrationElementOutput).method_27983()) continue block0;
                    vec3PlayerData2 = vec3PlayerData;
                }
                float f2 = (f = Vec3Util.calcFloat(vec3PlayerData2.Vec3) - 200.0f) == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                if (string != null) {
                    if (f2 > 0) {
                        iterator2 = iterator;
                        continue;
                    }
                    f2 = (float)((Boolean)((LogoutSpots)object).booleanSetting_4.getValue()).booleanValue();
                }
                if (f2 == false) continue block0;
                iRenderer3D.drawBox(vec3PlayerData.Vec3.x - 0.3, vec3PlayerData.Vec3.y, vec3PlayerData.Vec3.z - 0.3, 0.6, 2.0, 0.6, 5 >> 3, (4 ^ 5) != 0, ((LogoutSpots)object).colorSetting.getValueRGB());
                if (string == null) break block0;
                continue block0;
            }
            break;
        }
        iRenderer3D.end();
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x176047B64B35L;
        LogoutSpots logoutSpots = object2;
        Object object2 = object;
        object = logoutSpots;
        ((LogoutSpots)object).map.clear();
    }

    public Map<String, Vec3PlayerData> getMap() {
        long l = longValue ^ 0x23B196962D53L;
        return this.map;
    }

    public LogoutSpots() {
        long l = longValue ^ 0xE3830AAA89AL;
        LogoutSpots logoutSpots = this;
        long cfr_ignored_0 = 0xCB118838D695A84L ^ l;
        long cfr_ignored_1 = 0x6CA60FBA5385988CL ^ l;
        super("LogoutSpots", "Highlights where players have logged out", ModuleCategory.RENDER);
        LogoutSpots logoutSpots2 = this;
        long cfr_ignored_2 = 0x621978DA106EB08EL ^ l;
        logoutSpots.enumSetting = new EnumSetting<Mode34_2>("Mode", Mode34_2.COORDS);
        LogoutSpots logoutSpots3 = this;
        long cfr_ignored_3 = 0x7D5411E2D987A885L ^ l;
        logoutSpots2.booleanSetting_3 = new BooleanSetting("Message", 3 >> 1);
        LogoutSpots logoutSpots4 = this;
        long cfr_ignored_4 = 0x30DDA6DA73279E2DL ^ l;
        logoutSpots.booleanSetting_8 = new BooleanSetting("Render", 3 >> 1);
        LogoutSpots logoutSpots5 = this;
        long cfr_ignored_5 = 0x6D987CBB3AB933E3L ^ l;
        logoutSpots.booleanSetting = new BooleanSetting("Ghost", 5 >> 3);
        LogoutSpots logoutSpots6 = this;
        long cfr_ignored_6 = 0x539A98A8C63CEC0EL ^ l;
        long cfr_ignored_7 = 0x6E6E01B8632F1F18L ^ l;
        long cfr_ignored_8 = 0x233C63C82388D553L ^ l;
        logoutSpots.numberSetting = new NumberSetting<Integer>("Opacity", 20, 2 & 5, 100);
        LogoutSpots logoutSpots7 = this;
        long cfr_ignored_9 = 0x7EAF1EF00959CEA1L ^ l;
        logoutSpots.booleanSetting_4 = new BooleanSetting("Box", (4 ^ 5) != 0);
        LogoutSpots logoutSpots8 = this;
        long cfr_ignored_10 = 0x74C555F4023ECC2FL ^ l;
        logoutSpots.colorSetting = new ColorSetting("Color", Color.RED).setThemeSync(3 >> 1);
        LogoutSpots logoutSpots9 = this;
        long cfr_ignored_11 = 0x42206064E94A956L ^ l;
        logoutSpots.numberSetting_1 = new NumberSetting<Float>("LineWidth", Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(5.0f));
        LogoutSpots logoutSpots10 = this;
        long cfr_ignored_12 = 0x56AA80D658F26BBL ^ l;
        logoutSpots.booleanSetting_1 = new BooleanSetting("Text", 3 >> 1);
        LogoutSpots logoutSpots11 = this;
        long cfr_ignored_13 = 0x6922AAAEBFCC6B7FL ^ l;
        logoutSpots.numberSetting_2 = new NumberSetting<Float>("Scale", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f));
        LogoutSpots logoutSpots12 = this;
        long cfr_ignored_14 = 0x5DD40C9AE2B3E0C4L ^ l;
        logoutSpots.booleanSetting_5 = new BooleanSetting("Health", (2 ^ 3) != 0);
        LogoutSpots logoutSpots13 = this;
        long cfr_ignored_15 = 0x597947FC8BAA7427L ^ l;
        logoutSpots.booleanSetting_6 = new BooleanSetting("Time", 5 >> 2);
        LogoutSpots logoutSpots14 = this;
        long cfr_ignored_16 = 0xA98F8B514CFF62DL ^ l;
        logoutSpots.booleanSetting_7 = new BooleanSetting("CustomFont", 5 >> 2);
        LogoutSpots logoutSpots15 = this;
        long cfr_ignored_17 = 0x661BBC8F710369D9L ^ l;
        logoutSpots.colorSetting_1 = new ColorSetting("Color", Color.WHITE).setAlphaAllowed((3 ^ 3) != 0);
        LogoutSpots logoutSpots16 = this;
        long cfr_ignored_18 = 0x2E244850F600342DL ^ l;
        logoutSpots.booleanSetting_2 = new BooleanSetting("Delete", (2 ^ 3) != 0);
        LogoutSpots logoutSpots17 = this;
        logoutSpots.map = new ConcurrentHashMap<String, Vec3PlayerData>();
        LogoutSpots logoutSpots18 = this;
        logoutSpots.object2LongMap = new Object2LongOpenHashMap();
        LogoutSpots.logoutSpots = logoutSpots;
        long cfr_ignored_19 = 0xF6C63B950282030L ^ l;
        LogoutSpots logoutSpots19 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getIFieldRegistryUtil().registerField(logoutSpots19, "spots", () -> {
            long l = longValue ^ 0x2EFAB7251943L;
            LogoutSpots logoutSpots = hashMap;
            HashMap hashMap = new HashMap();
            logoutSpots.map.forEach((string, object2) -> {
                long l = longValue ^ 0x1FF76AE01B6AL;
                HashMap hashMap = hashMap;
                hashMap = object2;
                object2 = hashMap;
                ((HashMap)object2).put(string, ((Vec3PlayerData)object).Vec3);
            });
            return hashMap;
        });
        Setting[] settingArray = new Setting[3];
        settingArray[2 & 5] = this.booleanSetting_4;
        settingArray[5 >> 2] = this.booleanSetting_1;
        settingArray[2] = this.booleanSetting_2;
        this.booleanSetting_8.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2 ^ 3];
        settingArray2[3 & 4] = this.numberSetting;
        this.booleanSetting.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2];
        settingArray3[2 & 5] = this.colorSetting;
        settingArray3[4 ^ 5] = this.numberSetting_1;
        this.booleanSetting_4.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[5];
        settingArray4[2 & 5] = this.numberSetting_2;
        settingArray4[2 ^ 3] = this.booleanSetting_5;
        settingArray4[2] = this.booleanSetting_6;
        settingArray4[3] = this.booleanSetting_7;
        settingArray4[4] = this.colorSetting_1;
        this.booleanSetting_1.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 & 4] = this.enumSetting;
        settingArray5[5 >> 2] = this.booleanSetting_3;
        settingArray5[2] = this.booleanSetting_8;
        this.registerSettings(settingArray5);
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        long l = longValue ^ 0x525ECAA34080L;
        LogoutSpots logoutSpots = object2;
        Object object2 = object;
        object = logoutSpots;
        ((LogoutSpots)object).object2LongMap.object2LongEntrySet().removeIf(entry -> {
            long l = longValue ^ 0x55D164082B88L;
            String string = Search.getString();
            long l2 = System.currentTimeMillis() - entry.getLongValue() - longValue_1;
            long l3 = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
            if (string != null) {
                if (l3 > 0) {
                    return 3 >> 1;
                }
                l3 = 0;
            }
            return (boolean)l3;
        });
    }

    @Subscribe
    private void setEventRender2D(EventRender2D object) {
        Object object3;
        long l = longValue ^ 0x18AFF0D7BE07L;
        String string = Search.getString();
        LogoutSpots logoutSpots = object3;
        if (!((Boolean)logoutSpots.booleanSetting_1.getValue()).booleanValue()) {
            return;
        }
        Matrix3x2fStack matrix3x2fStack = ((EventRender2D)((Object)object)).getMatrixStack();
        IRenderer2D iRenderer2D = RusherHackAPI.getRenderer2D();
        IFontRenderer iFontRenderer = (Boolean)logoutSpots.booleanSetting_7.getValue() != false ? RusherHackAPI.fonts().getCustomFontRenderer() : RusherHackAPI.fonts().getVanillaFontRenderer();
        iRenderer2D.begin(((EventRender2D)((Object)object)).getGraphics(), iFontRenderer);
        object = logoutSpots.map.values().iterator();
        block4: while (true) {
            Iterator<Vec3PlayerData> iterator = object;
            block5: while (true) {
                int n = iterator.hasNext();
                while (n != 0) {
                    IFontRenderer iFontRenderer2;
                    Vec3PlayerData vec3PlayerData;
                    Vec3PlayerData vec3PlayerData2 = vec3PlayerData = object.next();
                    Player class_16572 = vec3PlayerData2.Player;
                    Level class_19372 = ((Entity)class_16572).method_73183();
                    Minecraft class_3102 = Globals.Minecraft;
                    ClientLevel NarrationElementOutput = class_3102.level;
                    if (class_19372.method_27983() != ((Level)NarrationElementOutput).method_27983()) continue block4;
                    float f = Vec3Util.calcFloat(vec3PlayerData.Vec3) - 200.0f;
                    n = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
                    if (string == null) continue;
                    if (n > 0) {
                        iterator = object;
                        continue block5;
                    }
                    object3 = RusherHackAPI.getRenderer3D().projectToScreen(vec3PlayerData.Vec3.method_1031(0.0, 2.3, 0.0));
                    if (object3 == null) {
                        iterator = object;
                        continue block5;
                    }
                    double d = Globals.Minecraft.gameRenderer.method_19418().method_71156().method_1022(vec3PlayerData.Vec3);
                    d = Math.max((double)((Float)logoutSpots.numberSetting_2.getValue()).floatValue() / 1.5, (double)((Float)logoutSpots.numberSetting_2.getValue()).floatValue() / 1.5 * (8.0 / d));
                    matrix3x2fStack.pushMatrix();
                    LogoutSpots logoutSpots2 = object3;
                    matrix3x2fStack.translate(((Vec2)logoutSpots2).x, ((Vec2)logoutSpots2).y);
                    matrix3x2fStack.scale((float)d, (float)d);
                    object3 = vec3PlayerData.gameProfile.name();
                    int n2 = ((Boolean)logoutSpots.booleanSetting_5.getValue()).booleanValue();
                    if (string != null) {
                        if (n2 != 0) {
                            Vec3PlayerData vec3PlayerData3 = vec3PlayerData;
                            Player class_16573 = vec3PlayerData3.Player;
                            long cfr_ignored_2 = 0x71A8A0142D204D91L ^ l;
                            cfr_ignored_2 = 0x1502FA83D7E0F49L ^ l;
                            object3 = (String)object3 + ", " + MathUtils.round((double)((LivingEntity)class_16573).method_6032(), 2 ^ 3) + "HP";
                        }
                        n2 = ((Boolean)logoutSpots.booleanSetting_6.getValue()).booleanValue();
                    }
                    if (string != null) {
                        if (n2 != 0) {
                            long cfr_ignored_4 = 0x30A4C288F7D50C70L ^ l;
                            cfr_ignored_4 = 0x1223C122974B860AL ^ l;
                            object3 = (String)object3 + ", " + TimeUnit.MILLISECONDS.toMinutes(System.currentTimeMillis() - vec3PlayerData.longValue) + "m ago";
                        }
                        n2 = ((Mode34_2)((Object)logoutSpots.enumSetting.getValue())).ordinal();
                    }
                    switch (n2) {
                        case 0: {
                            long cfr_ignored_5 = 0x1479D8E8260645E3L ^ l;
                            Object[] objectArray = new Object[4];
                            objectArray[5 >> 3] = ChatFormatting.GRAY;
                            objectArray[3 & 5] = vec3PlayerData.Vec3.x;
                            objectArray[2] = vec3PlayerData.Vec3.y;
                            objectArray[3] = vec3PlayerData.Vec3.z;
                            object3 = (String)object3 + String.format(" %s(%.1f, %.1f, %.1f)", objectArray);
                            iFontRenderer2 = iFontRenderer;
                            break;
                        }
                        case 1: {
                            long cfr_ignored_6 = 0x29699DE9E9196464L ^ l;
                            Object[] objectArray = new Object[2];
                            objectArray[3 & 4] = ChatFormatting.GRAY;
                            objectArray[5 >> 2] = Float.valueOf(Vec3Util.calcFloat(vec3PlayerData.Vec3));
                            object3 = (String)object3 + String.format(" %s(%.1f meters)", objectArray);
                        }
                        default: {
                            iFontRenderer2 = iFontRenderer;
                        }
                    }
                    iFontRenderer2.drawString((String)object3, -(iFontRenderer.getStringWidth((String)object3) / 2.0), 0.0, logoutSpots.colorSetting_1.getValueRGB());
                    matrix3x2fStack.popMatrix();
                    iterator = object;
                    continue block5;
                }
                break;
            }
            iRenderer2D.end();
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventPlayerConnection(EventPlayerConnection var1_1) {
        var2_2 = LogoutSpots.longValue ^ 60542472349774L;
        var4_3 = Search.getString();
        v0 = this;
        this = var1_1;
        var1_1 = v0;
        switch (StringBufferUtil14.CONST_2371[this.getAction().ordinal()]) {
            case 1: {
                var5_4 = null;
                block4: for (Player v1 : var1_1.object2LongMap.keySet()) {
                    v2 = v1;
                    v3 = v1;
                    do {
                        var7_6 = v2;
                        var8_7 = v3;
                        if (!var8_7.method_5477().getString().equals(this.getName())) continue block4;
                        v4 = var7_6;
                        v2 = v4;
                        v3 = v4;
                    } while (var4_3 == null);
                    var5_4 = v2;
                    ** GOTO lbl23
                }
                v3 = var5_4;
lbl23:
                // 2 sources

                if (v3 == null) ** GOTO lbl30
                var11_8 = Globals.Minecraft;
                var15_9 = var11_8.player;
                var14_10 = var5_4;
                v5 = ((Entity)var14_10).equals((Object)var15_9);
                if (var4_3 == null) ** GOTO lbl37
                if (!v5) ** GOTO lbl31
lbl30:
                // 2 sources

                return;
lbl31:
                // 1 sources

                v6 = var1_1;
                v6.object2LongMap.removeLong((Object)var5_4);
                v7 = (Boolean)v6.booleanSetting_3.getValue();
                if (var4_3 == null) ** GOTO lbl45
                v5 = v7.booleanValue();
lbl37:
                // 2 sources

                if (v5) {
                    8330942453803574300L ^ var2_2;
                    var1_1.sendNotification(NotificationType.INFO, this.getName() + " has logged out", var1_1.hashCode() + this.getName().hashCode());
                }
                var18_11 = var5_4;
                var21_12 = var5_4;
                v7 = var1_1.map.put(this.getName(), new Vec3PlayerData(var18_11.method_7334(), ((Entity)var21_12).method_73189(), var5_4, System.currentTimeMillis()));
lbl45:
                // 2 sources

                return;
            }
            case 2: {
                v8 = var1_1.map.containsKey(this.getName());
                if (var4_3 != null) {
                    if (!v8) break;
                    v8 = (Boolean)var1_1.booleanSetting_3.getValue();
                }
                if (var4_3 != null) {
                    if (v8) {
                        4159479782119963776L ^ var2_2;
                        var1_1.sendNotification(NotificationType.INFO, this.getName() + " has logged back in", var1_1.hashCode() + this.getName().hashCode());
                    }
                    v9 = (Boolean)var1_1.booleanSetting_2.getValue();
                    if (var4_3 == null) break;
                    v8 = v9.booleanValue();
                }
                if (!v8) break;
                v9 = var1_1.map.remove(this.getName());
            }
        }
    }

    @Subscribe
    private void setEventEntityAdd(EventEntity$Add object) {
        long l = longValue ^ 0x2A269A7C3961L;
        String string = Search.getString();
        LogoutSpots logoutSpots = object2;
        Object object2 = object;
        object = logoutSpots;
        Object object3 = (Boolean)((LogoutSpots)object).booleanSetting_2.getValue();
        if (string != null && ((Boolean)object3).booleanValue()) {
            Object object4 = object2;
            Entity class_12972 = ((EventEntity)object4).getEntity();
            object3 = ((LogoutSpots)object).map.remove(class_12972.method_5477().getString());
        }
    }

    @Subscribe
    private void setEventEntityRemove(EventEntity$Remove object) {
        block3: {
            Entity class_12972;
            Object object2;
            block2: {
                Entity class_12973;
                long l = longValue ^ 0x1CAFEE090348L;
                String string = Search.getString();
                LogoutSpots logoutSpots = object2;
                object2 = object;
                object = logoutSpots;
                Object object3 = object2;
                class_12972 = class_12973 = ((EventEntity)object3).getEntity();
                if (string == null) break block2;
                if (!(class_12972 instanceof Player)) break block3;
                class_12972 = class_12973;
            }
            object2 = (Player)class_12972;
            ((LogoutSpots)object).object2LongMap.put(object2, System.currentTimeMillis());
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block19: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            LogoutSpots.longValue = VectorUtil.calcUtil3_2(-6466299569141619383L, -7266600080355813362L, MethodHandles.lookup().lookupClass()).calcLong_10(119999752794256L);
                            LogoutSpots.listOfObject = new Object[206];
                            LogoutSpots.listOfString_2 = new String[206];
                            LogoutSpots.doVoid_941();
                            LogoutSpots.map_1 = new HashMap<K, V>(13);
                            var16 = LogoutSpots.longValue ^ 132429190138218L;
                            var18_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var16 >>> 56);
                            for (var19_2 = 1; var19_2 < 8; ++var19_2) {
                                v2 = v2;
                                v2[var19_2] = (byte)(var16 << var19_2 * 8 >>> 56);
                            }
                            var18_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var25_3 = new String[26];
                            var23_4 = 0;
                            var22_5 = "\u0083\u008b\u00c4z\u0080+}\u009e_`\u00ddp\u0014\u00ff\u00fb\u00c6\u0010v\u00d4\u000bfh\u00f8V\u007f<dm P/\u00cb\u009e\u0010\u0084\r\u00e1>2b\rl\u00dc\u0080\u00a4${\u00a2r\u00f4\u0010\u0091\u0018r\u00f9+\u00d7%\u00c9\u00c5\u00e3\u00ff\u00e0*\u00f6%a\u0010HE\u00af\u0004s\u0084-\u00991\u00a2\u00a1\u00f9\u00db\u00d3\u00eb\u00b4\u0010M\u00f0\u00ad\u00845\u00aa\u008f\u00b8\u00f6\u00ba\u0094\u00f4\u00ca\u00fc\u0019\u001e k\u00da\u0005\n\u00c5^\u0000\u0013\u00e1\u00e3\u00e6\bS\u00d9\u00d4b[+\u0011>\u00f1\u00dc\u00e7%a9\u00e5\u00b0\u00c0\u00b4\u00b4-\u0010$\u001aY\u00d0\u0096\u00a8\u001fZ=\u00c5\u00e2\u00bd\tA[\u0002\u0010B\u00db\u00eb\u0010\u00c9\u009a\u00eeD!\u000f|A\u00eaV\u00f8,\u0010\u001d\u00f0\u009f\u000e\u00bc\u001c\u001f\u0080\u00c6UX\u00d1,>wD\u0010\u00a3\"\u00d7;\u00c3\u008b\u00ff\\FO\u0017\u00ab\u00a72\u00fd\u0018\u0010\u00eb\u00c4\u00bd<,\u00b7\u0000t\u0004'\u00a5\u0085=\u00bc\u00aeL\u0010\u0012\u009a\u00c3\u00c0>\u00d5\n9-;\u0016\u00ab\u00f9P\u00e1O\u0018\u00de)\u0004\u00bd\u00e5\u00d9H\u00d0;\u0015\u00da\u000f\u0085\u00ef\u00e0\u000e\u00a9\u00f6\u0099k\u00ee\u0010\u00e6{\u0010\u00af\u00fc\u009d\u00ea\u00db\u00bec\f\u0011UE\u0089(\u00c7\u001c#\u0010P4F\u00d4\u00d4\u00b1\u00f7E\u00c1Q\u00fcj(=\u0095}\u0010QP\u00fc`C\u00b6\u0092\u00b9\u00df\u00df\u00f6\u00fc\u007f!a\u00f8 \u0004~\u0088\u00c1\u00c2_\u00e3X\u00e2\u0013\u0093\u00f9\u00e3y\u00df\u00b7\u0086\u00dfv,k\u00a5\u00c2\u0089\u0007\u00ea\u00c2\u00c1\u00ddA\u001d\u00ea(\u00aa\u0013\u009b\u00fe<_7\b\u00e2Oqa\u00e0\u00a7\u0095\u0093\u00b8)\u008c\u00b7\u0019\u00f9Y^\u00fe\u0093v\u001a\u00dfI=\u008a\u00df\u0080\u00e1\u00a0\u00de\u00114L\u00107r\fd\u00d2\u0000\u00b06\u008e\u00af,\u0093\u00d0\u00e0\u00a2\u0016\u00104\u009e\u00d8_\u00fe\u00d2V+\u00b2\u0017\u0088:C\u00cd\u00ea\u00f3H\u00dcr\u0088*\u00cf#\u00fa\u001b\u0092zd5\u00d6p\u00ab\u0010\u001b;\u0092\u000f\u00db\u0007\u00f4\u00e8N\u0094q\u009a\u00a7\u0019k\u00e7\u00d6\u00c7\u0015\u00bf\u00af/\u0088\u00e1\u00c3y\u00f0\u00b2b\u008c\u001a\u00bd\u0088Y\u00c4\n\u009d<\u00e5\u00a7\u00d7\u00d5oS\u00dc\u00bd-\u00beP\u00b1\u00d6i\u009b\u0018V;\u0010\u00d4\u0080\u00ef\u00b8cuI\u00b5;t7$\u00f1\u007fvP(\u00e6S\u00c0\u0080\u008f\u00fc}\u00f1\u00ce\u00fa\u00bf^\u008c\u0091\u00a0\u0089Z\u00c6\u0013T\u009b\u00a3\u0095N%\u00a7\u009eu\u000b\n\u00ce\u00fd\u0088\u008a\f?\u0096\u00acr\u00a2";
                            var24_6 = "\u0083\u008b\u00c4z\u0080+}\u009e_`\u00ddp\u0014\u00ff\u00fb\u00c6\u0010v\u00d4\u000bfh\u00f8V\u007f<dm P/\u00cb\u009e\u0010\u0084\r\u00e1>2b\rl\u00dc\u0080\u00a4${\u00a2r\u00f4\u0010\u0091\u0018r\u00f9+\u00d7%\u00c9\u00c5\u00e3\u00ff\u00e0*\u00f6%a\u0010HE\u00af\u0004s\u0084-\u00991\u00a2\u00a1\u00f9\u00db\u00d3\u00eb\u00b4\u0010M\u00f0\u00ad\u00845\u00aa\u008f\u00b8\u00f6\u00ba\u0094\u00f4\u00ca\u00fc\u0019\u001e k\u00da\u0005\n\u00c5^\u0000\u0013\u00e1\u00e3\u00e6\bS\u00d9\u00d4b[+\u0011>\u00f1\u00dc\u00e7%a9\u00e5\u00b0\u00c0\u00b4\u00b4-\u0010$\u001aY\u00d0\u0096\u00a8\u001fZ=\u00c5\u00e2\u00bd\tA[\u0002\u0010B\u00db\u00eb\u0010\u00c9\u009a\u00eeD!\u000f|A\u00eaV\u00f8,\u0010\u001d\u00f0\u009f\u000e\u00bc\u001c\u001f\u0080\u00c6UX\u00d1,>wD\u0010\u00a3\"\u00d7;\u00c3\u008b\u00ff\\FO\u0017\u00ab\u00a72\u00fd\u0018\u0010\u00eb\u00c4\u00bd<,\u00b7\u0000t\u0004'\u00a5\u0085=\u00bc\u00aeL\u0010\u0012\u009a\u00c3\u00c0>\u00d5\n9-;\u0016\u00ab\u00f9P\u00e1O\u0018\u00de)\u0004\u00bd\u00e5\u00d9H\u00d0;\u0015\u00da\u000f\u0085\u00ef\u00e0\u000e\u00a9\u00f6\u0099k\u00ee\u0010\u00e6{\u0010\u00af\u00fc\u009d\u00ea\u00db\u00bec\f\u0011UE\u0089(\u00c7\u001c#\u0010P4F\u00d4\u00d4\u00b1\u00f7E\u00c1Q\u00fcj(=\u0095}\u0010QP\u00fc`C\u00b6\u0092\u00b9\u00df\u00df\u00f6\u00fc\u007f!a\u00f8 \u0004~\u0088\u00c1\u00c2_\u00e3X\u00e2\u0013\u0093\u00f9\u00e3y\u00df\u00b7\u0086\u00dfv,k\u00a5\u00c2\u0089\u0007\u00ea\u00c2\u00c1\u00ddA\u001d\u00ea(\u00aa\u0013\u009b\u00fe<_7\b\u00e2Oqa\u00e0\u00a7\u0095\u0093\u00b8)\u008c\u00b7\u0019\u00f9Y^\u00fe\u0093v\u001a\u00dfI=\u008a\u00df\u0080\u00e1\u00a0\u00de\u00114L\u00107r\fd\u00d2\u0000\u00b06\u008e\u00af,\u0093\u00d0\u00e0\u00a2\u0016\u00104\u009e\u00d8_\u00fe\u00d2V+\u00b2\u0017\u0088:C\u00cd\u00ea\u00f3H\u00dcr\u0088*\u00cf#\u00fa\u001b\u0092zd5\u00d6p\u00ab\u0010\u001b;\u0092\u000f\u00db\u0007\u00f4\u00e8N\u0094q\u009a\u00a7\u0019k\u00e7\u00d6\u00c7\u0015\u00bf\u00af/\u0088\u00e1\u00c3y\u00f0\u00b2b\u008c\u001a\u00bd\u0088Y\u00c4\n\u009d<\u00e5\u00a7\u00d7\u00d5oS\u00dc\u00bd-\u00beP\u00b1\u00d6i\u009b\u0018V;\u0010\u00d4\u0080\u00ef\u00b8cuI\u00b5;t7$\u00f1\u007fvP(\u00e6S\u00c0\u0080\u008f\u00fc}\u00f1\u00ce\u00fa\u00bf^\u008c\u0091\u00a0\u0089Z\u00c6\u0013T\u009b\u00a3\u0095N%\u00a7\u009eu\u000b\n\u00ce\u00fd\u0088\u008a\f?\u0096\u00acr\u00a2".length();
                            var21_7 = 16;
                            var20_8 = -1;
lbl23:
                            // 2 sources

                            while (true) {
                                v3 = ++var20_8;
                                v4 = var22_5.substring(v3, v3 + var21_7);
                                v5 = -1;
                                break block15;
                                break;
                            }
lbl28:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = LogoutSpots.calcString_946(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                var22_5 = "!g\u00ee\u00c5\u00a4\u0096\u00a4\u001e\u001cVO\u00bf\u00a1\u00cen\u00fc\u00b3./x\u0083\t\r\u00b6\u0018\u00f7t\u00dd(\u00ac\u00a1\u00ea\u00fa\tJ\u0019\u0017\u00ca\u00f5\r \u00f8mi\u00c66\u00cbc\u009d:L\u00f29\u00e1\u000f\u000f\u0088\u0085\u0081\u0001mS\u00d7\u00ca\u0000\u0096u7\u0085^\u0093U\f";
                                var24_6 = "!g\u00ee\u00c5\u00a4\u0096\u00a4\u001e\u001cVO\u00bf\u00a1\u00cen\u00fc\u00b3./x\u0083\t\r\u00b6\u0018\u00f7t\u00dd(\u00ac\u00a1\u00ea\u00fa\tJ\u0019\u0017\u00ca\u00f5\r \u00f8mi\u00c66\u00cbc\u009d:L\u00f29\u00e1\u000f\u000f\u0088\u0085\u0081\u0001mS\u00d7\u00ca\u0000\u0096u7\u0085^\u0093U\f".length();
                                var21_7 = 40;
                                var20_8 = -1;
lbl37:
                                // 2 sources

                                while (true) {
                                    v6 = ++var20_8;
                                    v4 = var22_5.substring(v6, v6 + var21_7);
                                    v5 = 0;
                                    break block15;
                                    break;
                                }
                                break;
                            }
lbl42:
                            // 1 sources

                            while (true) {
                                var25_3[var23_4++] = LogoutSpots.calcString_946(var26_9).intern();
                                if ((var20_8 += var21_7) < var24_6) {
                                    var21_7 = var22_5.charAt(var20_8);
                                    ** continue;
                                }
                                break block16;
                                break;
                            }
                        }
                        var26_9 = var18_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                    LogoutSpots.listOfString = var25_3;
                    LogoutSpots.listOfString_1 = new String[26];
                    LogoutSpots.map_2 = new HashMap<K, V>(13);
                    var5_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var16 >>> 56);
                    for (var6_11 = 1; var6_11 < 8; ++var6_11) {
                        v9 = v9;
                        v9[var6_11] = (byte)(var16 << var6_11 * 8 >>> 56);
                    }
                    var5_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                    var11_12 = new long[2];
                    var8_13 = 0;
                    var9_14 = "\u0095\u00ff\n\u00c7\u001b\u00b7\u00df\u00b6E\u0018\u0010\u00ea\u00a5=je";
                    var10_15 = "\u0095\u00ff\n\u00c7\u001b\u00b7\u00df\u00b6E\u0018\u0010\u00ea\u00a5=je".length();
                    var7_16 = 0;
                    while (true) {
                        break block17;
                        break;
                    }
lbl76:
                    // 1 sources

                    while (true) {
                        var11_12[v10] = ((long)var15_19[0] & 255L) << 56 | ((long)var15_19[1] & 255L) << 48 | ((long)var15_19[2] & 255L) << 40 | ((long)var15_19[3] & 255L) << 32 | ((long)var15_19[4] & 255L) << 24 | ((long)var15_19[5] & 255L) << 16 | ((long)var15_19[6] & 255L) << 8 | (long)var15_19[7] & 255L;
                        if (var7_16 < var10_15) ** continue;
                        break block18;
                        break;
                    }
                }
                var12_17 = var9_14.substring(var7_16, var7_16 += 8).getBytes("ISO-8859-1");
                v10 = var8_13++;
                var13_18 = ((long)var12_17[0] & 255L) << 56 | ((long)var12_17[1] & 255L) << 48 | ((long)var12_17[2] & 255L) << 40 | ((long)var12_17[3] & 255L) << 32 | ((long)var12_17[4] & 255L) << 24 | ((long)var12_17[5] & 255L) << 16 | ((long)var12_17[6] & 255L) << 8 | (long)var12_17[7] & 255L;
                var15_19 = var5_10.doFinal(new byte[]{(byte)(var13_18 >>> 56), (byte)(var13_18 >>> 48), (byte)(var13_18 >>> 40), (byte)(var13_18 >>> 32), (byte)(var13_18 >>> 24), (byte)(var13_18 >>> 16), (byte)(var13_18 >>> 8), (byte)var13_18});
                ** while (true)
            }
            LogoutSpots.listOfLong = var11_12;
            LogoutSpots.listOfInteger = new Integer[2];
            var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var16 >>> 56);
            for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                v13 = v13;
                v13[var1_21] = (byte)(var16 << var1_21 * 8 >>> 56);
            }
            break block19;
lbl102:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_20.init(2, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_22 = -8858483914808410523L;
        var4_23 = var0_20.doFinal(new byte[]{(byte)(var2_22 >>> 56), (byte)(var2_22 >>> 48), (byte)(var2_22 >>> 40), (byte)(var2_22 >>> 32), (byte)(var2_22 >>> 24), (byte)(var2_22 >>> 16), (byte)(var2_22 >>> 8), (byte)var2_22});
        ** while (true)
        LogoutSpots.longValue_1 = ((long)var4_23[0] & 255L) << 56 | ((long)var4_23[1] & 255L) << 48 | ((long)var4_23[2] & 255L) << 40 | ((long)var4_23[3] & 255L) << 32 | ((long)var4_23[4] & 255L) << 24 | ((long)var4_23[5] & 255L) << 16 | ((long)var4_23[6] & 255L) << 8 | (long)var4_23[7] & 255L;
        LogoutSpots.listOfString[4] = "2F\ni\u0095\u00bd+\u00e0";
        LogoutSpots.listOfString[9] = "_\u0096\n\u00fb\u00e3or&";
        LogoutSpots.listOfString[10] = "(ABy\\<|\u009b";
        LogoutSpots.listOfString[11] = "\u00e8\u00a8\u00d0\u008fL\u00dc8V";
        LogoutSpots.listOfString[12] = "\u00c3\u009e\u00db\u00ae4\u00817\u00af";
        LogoutSpots.listOfString[14] = "L\u008fg\u00cfZ\u00be\u00d7u";
        LogoutSpots.listOfString[15] = "C\u0097^\u008e\u00b8\u00c0\u00e7\u00cf";
        LogoutSpots.listOfString[16] = "\u00e9j\u0097\u0089\u00ce)/5";
        LogoutSpots.listOfString[17] = "\u00c8\u00edD\u00c6\u0084H\u00c9LL$\u008a}\u00ba\u00e7\u0089\u00fb";
        LogoutSpots.listOfString[22] = "\u008a)\u009c&\u00f4b^1";
        LogoutSpots.listOfString_2[1] = "java/lang/Double";
        LogoutSpots.listOfString_2[6] = "java/lang/Void";
        LogoutSpots.listOfString_2[11] = "java/lang/Integer";
        LogoutSpots.listOfString_2[18] = "java/lang/Float";
        LogoutSpots.listOfString_2[20] = "java/lang/Boolean";
        LogoutSpots.listOfString_2[40] = "java/lang/Long";
    }

    private static IdentifierException calcclass_151_446(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_946(byte[] byArray) {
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

    private static String calcString_947(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x19D2;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l2, objectArray);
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
            LogoutSpots.listOfString_1[n2] = LogoutSpots.calcString_946(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1175(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = LogoutSpots.calcString_947(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1338(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1164(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7625;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_2.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_2.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            LogoutSpots.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1165(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = LogoutSpots.calcInt_1164(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1339(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1166(long l, long l2) {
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
            case 0 -> 62;
            case 1 -> 16;
            case 2 -> 23;
            case 3 -> 43;
            case 4 -> 0;
            case 5 -> 4;
            case 6 -> 12;
            case 7 -> 57;
            case 8 -> 38;
            case 9 -> 11;
            case 10 -> 21;
            case 11 -> 55;
            case 12 -> 60;
            case 13 -> 25;
            case 14 -> 17;
            case 15 -> 6;
            case 16 -> 42;
            case 17 -> 5;
            case 18 -> 48;
            case 19 -> 37;
            case 20 -> 56;
            case 21 -> 59;
            case 22 -> 53;
            case 23 -> 10;
            case 24 -> 40;
            case 25 -> 47;
            case 26 -> 3;
            case 27 -> 28;
            case 28 -> 33;
            case 29 -> 51;
            case 30 -> 27;
            case 31 -> 49;
            case 32 -> 9;
            case 33 -> 35;
            case 34 -> 44;
            case 35 -> 14;
            case 36 -> 61;
            case 37 -> 45;
            case 38 -> 63;
            case 39 -> 20;
            case 40 -> 41;
            case 41 -> 58;
            case 42 -> 15;
            case 43 -> 32;
            case 44 -> 13;
            case 45 -> 22;
            case 46 -> 1;
            case 47 -> 50;
            case 48 -> 19;
            case 49 -> 31;
            case 50 -> 39;
            case 51 -> 54;
            case 52 -> 26;
            case 53 -> 34;
            case 54 -> 52;
            case 55 -> 7;
            case 56 -> 2;
            case 57 -> 46;
            case 58 -> 30;
            case 59 -> 18;
            case 60 -> 8;
            case 61 -> 29;
            case 62 -> 36;
            default -> 24;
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
        LogoutSpots.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_941() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "2.h\u0016t]9!yY\u001e^--r\u0012";
        objectArray[1] = Double.TYPE;
        LogoutSpots.listOfString_2[1] = "java/lang/Double";
        objectArray[2] = "-=hH\u0011_-=\u007f\u0014\u001dP7v\u007f\n\u001dE0\u0007.RO";
        objectArray[3] = "H}bA\u00142Tg`\u001d\u000e&Dd+\f\n.BaqA\u00077N!w\n\b#B}+&4\"Ik`\u001d\u00035\u0015K";
        objectArray[4] = "$\t|6p$$\tkj|+>Bkt|>93;+/";
        objectArray[5] = "\u001dz9\u0019;\u0007\u0001`;E!\u0013\u0011cpT%\u001b\u0017f*\u0019(\u0002\u001b&,R'\u0016\u0017zpQ&\u001c\u0006&\u0017q&\u001c\u0006Z;Y-\u0017\u0000m,";
        objectArray[6] = Void.TYPE;
        LogoutSpots.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "R!_P@7N;]\fZ#^8\u0016\u001d]0X}K\u001bF6T=_Pa'I'Q\u0010U";
        objectArray[8] = "\t`H\u000eOK\u0002oYA.E\td]\u001b";
        objectArray[9] = "\b\u0000\u0016\u0012\u0004?\u0003\u000f\u0007]y'\u0010\b\u000e\u0014";
        objectArray[10] = "Jd^x*sV~\\$0gF}\u001754o@xMx9vL8J3,rLx^x\u001biIyK\u0005=rQ\u007fW1";
        objectArray[11] = Integer.TYPE;
        LogoutSpots.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = "1dDdbS1dS8n\\+/S&nI,^\u0001x;";
        objectArray[13] = "Q\u000be|\u0011;M\u0011g \u000b/]\u0012,1\u000f'[\u0017v|\n#N\u0015,\u04ca";
        objectArray[14] = "\"n\u0004\"\t\u0014\"n\u0013~\u0005\u001b8%\u0013`\u0005\u000e?TA9U";
        objectArray[15] = "(A-\u001cFD(A:@JK2\n:^J^5{j\u0003\u001b";
        objectArray[16] = "$}R!sA$}E}\u007fN>6Ec\u007f[9G\u0010<&";
        objectArray[17] = "\u0016;KdND\n!I8TP\u001a\"\u0002)PX\u001c'Xd~";
        objectArray[18] = Float.TYPE;
        LogoutSpots.listOfString_2[18] = "java/lang/Float";
        objectArray[19] = "d|k^N\u0004osz\u0011\"\u0007aqx^\u000e";
        objectArray[20] = Boolean.TYPE;
        LogoutSpots.listOfString_2[20] = "java/lang/Boolean";
        objectArray[21] = "\u00196!]@\u000e\u0007>;\u0012#\u001a\u0003";
        objectArray[22] = "P\u0017a\u0000\u0003IL\rc\\\u0019]\\\u000e(M\u001eNZKsZ\u0018PLKKO\u0005Tj\u0011oB\u0002";
        objectArray[23] = ">zPpJ\u001c\"`R,P\b2c\u0019=W\u001b4&D;L\u001d8fPpz\u0006>dR?V:4|C7V\u000e";
        objectArray[24] = "M\u0000[P/\u0016Q\u001aY\f5\u0002A\u0019\u0012\u001d1\nG\u001cHP<\u0013K\\I\u0017s\u0014K\u001cX\u0011*Mu\u001bR\u001a2\u0014a\u001dR\n8\rV:]\u00109\u000fG\u0000~\u001f.\u0006";
        objectArray[25] = "OM-\r@\u000bQE7B-\u0011I@>\u000f\u001a\u0017JB";
        objectArray[26] = "B3d\fJQ^)fPPEN*-ATMH/w\fYTDoqGV@H3-kjAC%fP]V\u001e\u0005";
        objectArray[27] = "\u001e(MI+\u0014\u001e(Z\u0015'\u001b\u0004cZ\u000b'\u000e\u0003\u0012\u000bSw";
        objectArray[28] = "k(\u000b;MEw2\tgWQg1BvSYa4\u0018;V]t6B\u04ab";
        objectArray[29] = "^\u00110\n\nb^\u0011'V\u0006mDZ'H\u0006xC+q\u0017U:";
        objectArray[30] = "6]y\tb\u001f(UcF/\u00052_z\u001a>\u000f2H!<%\u00079ia\u00018";
        objectArray[31] = "8\u001fZJu\u0005:\u0001\u0013)~\u001e%\u0004EWgX1>I\u0005|\u0001";
        objectArray[32] = "F\"'o)0D<n\f\"+[98r;mO";
        objectArray[33] = "\u001en\u0001\u001b\u0003t\u001en\u0016G\u000f{\u0004%\u0016Y\u000fn\u0003TD\u0003[*";
        objectArray[34] = "(O\u001a\u0012)-4U\u0018N39$VS_71\"S\t\u0012257QS\u0492";
        objectArray[35] = "A;moU>A;z3Y1[pz-Y$\\\u0001.t\u000f";
        objectArray[36] = "xoK >\u0013\rO@//\\lAK$+\u0006\u0018";
        objectArray[37] = "]r\u0004hw]V}\u0015'\u001f]Xr\u0006";
        objectArray[38] = "j;yn{Lj;n2wCppn,wVw\u0001<y%\u0012";
        objectArray[39] = "\bm\u0013SRV\bm\u0004\u000f^Y\u0012&\u0004\u0011^L\u0015WSL\u0007\u000b";
        objectArray[40] = Long.TYPE;
        LogoutSpots.listOfString_2[40] = "java/lang/Long";
        objectArray[41] = "\u0016Ndp\u0018\\\nTf,\u0002H\u001aW-=\u0006@\u001cRwp\u000bY\u0010\u0012p'\u0019]\u001cQ-\u0018\u0005G\rO";
        objectArray[42] = "\b\u001a@W\u0004\u001a\u0016\u0012Z\u0018c\u001b\u0007\tWBE\u001d";
        objectArray[43] = "8\u0018\u0010\u0007ew1\u0016\u0013N&y.\u0003\u0015Eazu0\u001cDmH)\u0018\u001b@d}";
        objectArray[44] = "8h4:f)3g%u\u0005$&a";
        objectArray[45] = ")e\u0005c\u0003z5\u007f\u0007?\u0019n%|L.\u001df#y\u0016c\u0010\u007f/908\u0002g#e*,\u0012d\u0007G+";
        objectArray[46] = ":g\u0015TK\u0013&}\u0017\bQ\u00076~\\\u0019V\u00140;\u0001\u001fM\u0012<{\u0015T|\b x!\u001fM\u0012<{\u0015";
        objectArray[47] = "`0>nvAk?/!\u000bTy%-b";
        objectArray[48] = "(f\u001b\u000e6v4|\u0019R,b$\u007fRC(j\"z\b\u000e-n7xR\u0350";
        objectArray[49] = "O7\u0005l{VS-\u00070aBC.L!fQEk\u00176`OSk16{JN\"76`OS";
        objectArray[50] = "Pe8<4$L\u007f:`.0\\|qq*8Zy+<'!V9:d#?Kdq`#?[r-<\u0003'Zy+@#?[r- \u0002";
        objectArray[51] = "\u0005\u0003\\0S\u000b\u0019\u0019^lI\u001f\t\u001a\u0015}N\f\u000f_H{U\n\u0003\u001f\\0o\u000b\u0007\u0013^lr\u001b\u001e\u0005RpF";
        objectArray[52] = "\u0003\u0003k=\u0012x\u001f\u0019ia\bl\u000f\u001a\"p\fd\t\u001fx=\u0001}\u0005_K\u007f\u000fo\r\u001d\u007f";
        objectArray[53] = "\u0001\u0011?6r4\u0005\f?'o4F\u0003p0h(\u001c\f}ms?\u0002\u0000r7os'\u0007{&\u007f)Z)~-{\u0010\t\u00155\u0006r)\u001a\u001c";
        objectArray[54] = "+\r\u0002~E\u0016/\u0010\u0002oX\u0016l\u001fMx_\n6\u0010@%D\u001d(\u001cO\u007fXQ\r\u001bFnH\u000bp5CeL2#\t";
        objectArray[55] = "D6/}R\u0016D68!^\u0019^}8?^\fY\flg\t";
        objectArray[56] = "?_\t*P\u001c;B\t;M\u001cxMF,J\u0000\"BKqQ\u0017<ND+M[\u0019IM:]\u0001\u0005NS";
        objectArray[57] = "Kh}m;\u0002Ou}|&\u0002\fz2k!\u001eVu?6:\tHy0l&Em~9}6\u001fkh6j4\u001fMn";
        objectArray[58] = "xMk\u001c5PxM|@9_b\u0006|^9Jew-\u0007n\b";
        objectArray[59] = "P+M#h&L1O\u007fr2\\2\u0004nu!ZwDbn:Y0Iln:P7\u0004Cu'V?Cn{'V6DYc#Z";
        objectArray[60] = "\u001e\\n\r\u0003T\u0002FlQ\u0019@\u0012E'@\u001dH\u0014@}\r\u0018L\u0001B'\u026c";
        objectArray[61] = "Y@";
        objectArray[62] = "P\fqV0OL\u0016s\n*[\\\u00158\u001b.SZ\u0010bV#JVPs\u000e'TK\r8\u0016'NH\u0011d\u0013l\u007fI\u001bx\f\u0012V^\u0007s\n\u0001UQ\u0010s\u001b6SP\u0010";
        objectArray[63] = "\"\u001fK)\u007fk>\u0005Iue\u007f.\u0006\u0002daw(\u0003X)ln$CIqhp9\u001e\u0002ihj:\u0002^l#[;\bBs]r,\u0014IuNq#\u0003Idyw\"\u0003\bFnj$\u0002B";
        objectArray[64] = "!\u0007\nS\u000b\u0019=\u001d\b\u000f\u0011\r-\u001eC\u001e\u0015\u0005+\u001b\u0019S\u0018\u001c'[\u000b\u0018\u0018\u0018;\u0007\bS\u0014\u0003*\u0000\u0001\u0018W!!\u0011\u0018\u0011\u001c";
        objectArray[65] = "?G\u0013\u0005\u0005\u0003?G\u0004Y\t\f%\f\u0004G\t\u0019\"}V\u0019Q]";
        objectArray[66] = "\u0000CSu$\n\u001cYQ)>\u001e\fZ\u001a8:\u0016\n_@u7\u000f\u0006\u001fQ-3\u0011\u001bB\u001a,9\r\u0003U\u001a\u001e \u001a\u0001Eq5\"\u0016\u001bH";
        objectArray[67] = "wW\u0013\u0018UAi_\tW\u001dAsU\u0011\u0010\u0014Z3f\u0017\u001c\u001f]~W\u0011\u001c";
        objectArray[68] = "{|'gF\u0002RE;}D^HQ+~\u000fOOB-;RITD!{F\u0002sU<aHBG\u000b";
        objectArray[69] = "1\u000b!7\u0014r:\u00040xsp/\u000f03H";
        objectArray[70] = "+5\u000e0\u000fJ\u0002\f\u0012*\r\u0016\u0018\u0018\u0002)F\u0007\u001f\u000b\u0004l\u001b\u0001\u0004\r\b,\u000fJ#\u001c\u00156\u0001\n\u0017B";
        objectArray[71] = "r{\u0019\u007fg[onA]&Vwh";
        objectArray[72] = "-#\u0004E=o19\u0006\u0019'{!:M\b#s'?\u0017E\u0410";
        objectArray[73] = "8\"[\u0001\tQ$8Y]\u0013E4;\u0012L\u0017M2>H\u0001\u0012I'<\u0012\u0187";
        objectArray[74] = "\u001dqlV\u0018)\u0001kn\n\u0002=\u0011h%\u001b\u00065\u0017m\u007fV\u000b,\u001b-m\u001d\u000b(\u0007qnV\u00073\u0016vg\u001dD\u0011\u001dg~\u0014\u000f\u001f\u0013wn\u001f\u0005.\u000b";
        objectArray[75] = "3 \u001c7\u0015\u001e/:\u001ek\u000f\n?9Uz\u000b\u00029<\u000f7\u0006\u001b5|\b`\u0014\u001f9?UP!\u00029>\u001fK\u0002\f5!\u000fk\u001eO\u001d1\u0018|\u0014\u00183 ";
        objectArray[76] = "N\u0004'lAPP\f=#\tPJ\u0006%d\u0000K\n'8N\u0000KW\u0010<h\u001d";
        objectArray[77] = "\u0010myXb\u001e\fw{\u0004x\n\u001ct0\u0015|\u0002\u001aqjXq\u001b\u00161{\u0000u\u0005\u000bl0\u0004u\u0005\u001bzlXU\u001d\u001aqj$u\u0005\u001bzlET";
        objectArray[78] = "}?]H.w}?J\u0014\"xgtJ\n\"m`\u0005\u001dS{)";
        objectArray[79] = "=HH&e\u001f#@Ri\u0003\u000b$As&;";
        objectArray[80] = " G`\u001dM\u0006|A!H.U*Z\"DOX6\u007f3\\.\u0000}\u00039M\u0012BrXo-CT=W#JCP6E^";
        objectArray[81] = "Kp\u0016B\u001avOt\u001a\b*g\u001a\"&D@U\u001b2\u0001XLa\rNDRS1\u0018!\u0005^\u0010gGNA\bL~\r\"\u001e^F~v";
        objectArray[82] = "_~W(\u001dy\u0001b\u000fR\u001e.\u0007z\u0001\u0015\u000eGZ9UmY \u0012g\u000f;`{\u001a<\u0016/^%\u0006dl";
        objectArray[83] = "Md\\\tou\u0015>A\u0012\u001fsF)^\u001esA\u0014n\u0007I.\u0016\u00123\u000f\u001f'{Jn\u0007\t\u001f";
        objectArray[84] = "g#\u0001\u0007n#0!\u001e\u0011\u0012!Vt]\u001csgk)_\bo,";
        objectArray[85] = "nVEgS96\u000bMqk1:L\u0014f\u0007\u0003n\bN;km1\u0001\u00129\u00065l\t\u0004\u0001Rjn\u000fMf\u001a44Yt";
        objectArray[86] = "f\u001d\u001cw^R!\u0017ZfgZ1\u0012\u0002pg\u000bl\u001c\u0019k\u0017\f<L\u000e\u0016\\I>\u0002\u0002i^\u000e<\u000fc*VV,\u0006\u000fu\u0000\\,}";
        objectArray[87] = "\u0014U\u001c./\u0005GT[/MBF\u0015+%5YB \u0006%*FF\u0005b,'I@\u0014\u0005,#BRi]}3VIU\u000e|tW+";
        objectArray[88] = "|\u0004nY\u000bM~ClTj]*\u0001WZ\u0010S!\u0012SG\u0006N'}2L\u0000^&\u0001v\\\u0003\nGD2\u001fU\u000b \flE\u00032";
        objectArray[89] = "\r\u0005|\u0002TM\u0001\th\u0000(l(!^7s'\r\u0005|\u0002TM\u0001\th\u0000";
        objectArray[90] = "\f\u0007wRpP_\u00060S\u0012\u0003^GWTv\u0011^aFw\u0012SI\u0005h\u0006l\u0017L\u00033=";
        objectArray[91] = "\u0003+]\u0015W`U5\u0001_34R#[Idc\u000b~\u0007%\u0003?Q~[\u001fU!\r4";
        objectArray[92] = "\u0011o\u000bg2\bFm\u0014qN\u001e hU=tL\u001akQ:'wI:R;uMJ>UhN";
        objectArray[93] = "7F#\u001d!$o\u001b+\u000b\u0019,c\\r\u001cu\u001e7\u0018)B\u0019p0\u0019-B~8nC{{ w7\u001f+\u001ch)mI\u0012B'p1\u0019u\ny*g +\u001d(/6Ms@ 9\u000e";
        objectArray[94] = "ZbG\u0003uQJl@\f\u001eQQ5\u001a\u000fw]h;\u001a\u001fs;[8\u000e\tc\\[<\u0005\u001b\u001e";
        objectArray[95] = "x\t05eN T8#]M \u0002e?\n\u001azR8Sd\u001dxP84,C\"\u0006";
        objectArray[96] = "\u0010F\u000bUWBGD\u0014C+\u02ae!GTZ@CNB\nL\u0013";
        objectArray[97] = "p\fr\u0017\u001c\"rKp\u001a}11\u001co3\u0001'*\u0013\u007fhC7!\u0019q\u0014\u0007'\"M\u0010QCdtLw\u0019\u001d>\"u)VDbr\u0012a\b\u001e4KJjV\u001cf5\u000eoPG]rK)WD::\u0015s\u0001}";
        objectArray[98] = "XT$\"].\u0004Rew>xRUW{Uv5\u0016uuAhNO!,Nh5\u0013+tNmYL}~N\u0016";
        objectArray[99] = "\u001bx\u000b\u0011P\u0019\\rM\u0000i\u0016GttLX\u001dQc\u0018\u0013\u000e\u0017Q\u0018";
        objectArray[100] = "s[<*1\u001b+X$}ZG\u0013_)'6\no\u001b9$bk-\u000b)!;\u0017i\u001b*uZ";
        objectArray[101] = "^\u0007\u0006\u000b(t\t\u0005\u0019\u001dT\u0234o\u0006Y\u0004?u\u0000\u0003\u0007\u0012l";
        objectArray[102] = "_K\u007f}mM\u001c\u0016y|3,\tFcC9P\u001cJo],E\rH\u001f?1EXEc9l^\u0003\u0010\u001f";
        objectArray[103] = "<3J\"xz0?^ \u0004w$<S=mt^oHee+ +Mc>\u0010";
        objectArray[104] = "O%\u000f#J#_+\b,!7JqK/f'#x\\2J4DxX9XIO%\u000f#J#_+\b,!";
        objectArray[105] = "\u000eg~\u001az+Yea\f\u0006\u0187?{b\u001378\u00054~\u0018a";
        objectArray[106] = "&\u001e?quY'\u001d,mMW=K9D*KG\u001bx7r\u0002 S&m$;~\u001c\u007f1t\\6B%gM\u0002y\u001by7*J'A/\u000et\u0005~\u001d\u007fi<[$KF7s\u0002x\u001b!\u007f-X.\"\u007f0t\u0004~E7n.RGO,~&F O(u4;*H6e0\\*L=wM\u0004=\u001c'53@8\u001a|\u000eq\n!R=b.\\+RF";
        objectArray[107] = "mj>?De:h!)8\u0208\\;g'Wx`hf`V";
        objectArray[108] = "b\u0014n\u001b\f8i]7Lr\u0003Gh\u001ac)\u000bMk\u0018n)Fb\u0014n\u001b\f8i]7L";
        objectArray[109] = "g\u001f6\u001f\u0002Rd\u001cz\u001dF61L8:\u0012J?F\"s@\u0006c[!LC_1O's";
        objectArray[110] = "b$v\f\n\u0018?&b\u0010A%<wi\u0000ZYaYl\u000b^h=aq\u001cjH'\u001d2V\t\u0019\"$3UL];\u001d";
        objectArray[111] = "!/\u0007D(Yyu\u001a_X_*b\u0005S4mx%^\bXF;n]QfA\u007f\"\u001f4";
        objectArray[112] = "m\u0014\fdw\u0011,J\nfgw;A\u000b_i\u0011;r\u001e\u007fs\u001aTW\u001b*i\u0012?B\u001c kw";
        objectArray[113] = "q)[O$\tw(\u001a^X\u043e\u0016q\u0011L(Gu)KQ3";
        objectArray[114] = "\\f\u0019K</\u0018v\u001a\u001f]=\u0005v\u0016N!S\\f\u0019K</\u0018v\u001a\u001f]+\u0002q\u001eW:.\u000fvI'c9\b`\u0012[')\u000b4s";
        objectArray[115] = "fc\u0002j4'si\u0005/\frre\u0005p`@%&T'7\u0017|{\u0001*wqm\"\u0019~\f";
        objectArray[116] = "7J\tr(`3@Y\u007fn\u0003\u03c6'\u0000tahwD\u0004~1e1";
        objectArray[117] = "se\u0001\u0004\u0004\u0019tuW\n\b|2z\u0011z_Lu`\rF\u001dC.6mDQC-gQ\u0006^\u0018{\u0007SJ^\u001b*;\u0011E\u0005MJ";
        objectArray[118] = "Lqc\t\u001e(\u001bql\u0012\u0007Z\u0010-\u007f\u0018\u00106\"}?GHZL|d\u001a\u00135\u0004x9A\u0013Z";
        objectArray[119] = "X\u0018^<#+P_^cGmZZk1;o\\R.=}eYF\u00105:e\u0006\"";
        objectArray[120] = "x\u0018;\"/c;\u0018,vM}n\u0005\u001a26nd\u001c\u001f(+nY\u00147# hn\u0003Qt4p|\u0018.vsrqy";
        objectArray[121] = "& \u000e5(2f1JcM171J^sge&Vb1h>p6";
        objectArray[122] = "8if1)%>h' U\u0361_+a m~a,%l/";
        objectArray[123] = "^6pdf(\r77e\u0004o\fvRkiq\fQ\u007fmo\u0014\f`~`ys\fdur\u0004+]tai8x\\3`\u000b";
        objectArray[124] = "Gqaw3\u001e\u0003:zydo\u0004,twy\u0013\u0013;@{~\u0013\u001f'tm\u0002V\u00158$xm\u0017\u0019{r'\u0002SO'kmn\f\u0019-k\u0016";
        objectArray[125] = "yS\u001dQcO9BY\u0007\u0006JlIcWvV\u0005_OJmWb_KA\u007f*";
        objectArray[126] = "P!Wj<6\u0007#H|@\u0511a \be+7\u000e%Vsx";
        objectArray[127] = "bA\u0011hU\u000b5C\u000e~)7S\u0010HpF\u0016oCI7G";
        objectArray[128] = "~\u001f~K\u0016\u001b;\u001et\u0012iEm\u0006U\u001e\u000fFm\u0000b\tRf\u0000\u001b3\n\u0016\u0012b\u001a0\u0019\n*";
        objectArray[129] = "G;m>_-\u001ffe(g.\u001f0840yE`dX^~Gbe?\u0016 \u001d4";
        objectArray[130] = "_v.1y ^x.5$_<W\fP~3\b{~/\u007f=\b\u007f#";
        objectArray[131] = "+/W\u0005\u0005\u0015h/@Qg\u000b=2c\u0001\u0001\u00054*T&\u0000\u0002,\u0014P\u000e\u000b\t*#Gh\\\u001d21\\\u0017^Z0<=";
        objectArray[132] = "O\u001cK`pf]\fWk\u001f)^\u0005WfX97\nJh\u007f.\f\rUmaWO\u001cK`pf]\fWk\u001f";
        objectArray[133] = "@~T#D}K7\rt:\u007fC\u0003\u0005|G\u007fI=daV2C#\u000ftQ8AF\u001fv\u000bdA-\nq\u0001f$";
        objectArray[134] = "5\u0001d rR4\u0002w<JZ9R|9J\t5T#16\u000fhOxdJ\fe[m$&S3Qm_";
        objectArray[135] = "lo\u0019y\u0019%;m\u0006oe\u00aa]s\u0005pT6g<\u0019{\u0002";
        objectArray[136] = "ge\u0019E\u0017$:g\rY\\\u0019=1\u0015\u007fAe^e_\u001c\u0010`gd\\YTy^";
        objectArray[137] = "h+K\u0001(r-*AXW,{2`T1/{4WCm\u000f\u0016tZF6zt3P\u0000'C";
        objectArray[138] = "Xu8jm\u0019\u000fw'|\u0011\u0257itgez\u0018\u0006q9s)";
        objectArray[139] = "\b>UqZ(L.V%;9O)Vy@T\bd\u0000z[hJk[,;9\\$T`\\9X/F\u001d";
        objectArray[140] = "/)a[lU,p3Ojjqc0@o\u0003r\u0019c[7\u000b-g'^1P\u0016";
        objectArray[141] = ".\u0019wyTm:Ss+*,_\u001dvzFa#Yfy\u0012\u0000aIv|K|%Yu(*";
        objectArray[142] = "pL\u00110\u0018O'N\u000e&d\u047fAP\r9U\\{\u001f\u00112\u0003";
        objectArray[143] = "\b97Qq^L)4\u0005\u0010B_(=vwN[SbG.C\r-&B(\u00186";
        objectArray[144] = "'#O;=5b\"EbBj> BxB\u007f8,Sa3<8;\u0007\u0003";
        objectArray[145] = "M\u007fCEci\u001a}\\S\u001f\u016b|~\u001cJth\u0013{B\\'";
        objectArray[146] = "Fj\u0005H.[Gi\u0016T\u0016TA:|\u000b'_W-\u0010TqUWV";
        objectArray[147] = "*%U\u000b0@w'A\u0017{}iqM\ru\u0010W{N\u0005\u000bC##O\n7\u0001,x\u0019jp\u0011\"{M\u0001e\u0016(y(";
        objectArray[148] = ">\u0005d\u007f6Fh\u001fse+?y\u0006ra+xio)fx^<\u0011mc~\u0005\u0007V|n%O~\u0000fy?R\u0007";
        objectArray[149] = "*,OYmY.(C\u0013]NznzK9\\z\u0012\u001a\u0012bFw.X\u001d9\u0010\u0017";
        objectArray[150] = "j?Ui\rU69\u0014<n\u0017j!\f'\u0003m9tT>\u000eQ{{\u000fhnS7{\f9R\u00118 ZY";
        objectArray[151] = "i#30L45%re/g`5dz/05>}{Coc4}\u0000";
        objectArray[152] = "Z\u00164\u0001q\u001c]JhC\f\u0016R\u001d`U[A\r@;9f\u0012N\u001f9\b3\u001eH\u001b";
        objectArray[153] = "\u007f\u0012<\nsZi\u001c\u007f^L\u03f1\u0015Ug\u0006*^x\r:\u000e<f~\fbW5]y\u0013gIL";
        objectArray[154] = "\u0017s_\u0019B\u001b@q@\u000f>\u04f7&pAA\u000e\u0007\u001e,G\u0000[";
        objectArray[155] = "Ii\u0000\u001f+hK)\u0014\u0007T,@j\n\u0013To\u0019.SF3'Gt\u0005\u007fk,\u0019vW\u0001/)\u001f-lFjo\u0018.\u000b\u000e45N\u0017";
        objectArray[156] = "r\u0005\u000emH<%\u0007\u0011{4\u00afC\u0004Qb_=,\u0001\u000ft\f";
        objectArray[157] = "\u0006w\n\u0018j\u0010\u0002}Z\u0015,s\u01a3\u001a\u0003\u001eiH\u0007f^\u0002|\u0018G\u001a";
        objectArray[158] = ")ko2\u0006\u0000j6i3Xa\u007ffs\u0013V\u0007|fu$Aaq7v6\u0003\u0003p4e*;";
        objectArray[159] = "^p\u0019Q\u001b\t\tr\u0006Gg\u04c9oqF^\f\b\u0000t\u0018H_";
        objectArray[160] = ";V[}EcgP\u001a(&%?I\u0018 ][7\u0015\\pM?9K\u000b?&";
        objectArray[161] = "\tuF<'wQ(N*\u001ftQ~\u00136H#\u000b.MZ&$\t,N=nzSz";
        objectArray[162] = "*\b~,j\u007f+\u000bm0Re1Se>9a\u0017S\\8(p&R\u0007j4,-\fj2i$;4ej/\u007f.\n`k2bK";
        objectArray[163] = "(4=\u00072\u007f\u007f6\"\u0011N\u0192\u0019k6\u0004(|f<4\u001b>";
        objectArray[164] = "+Q\u0001% S|S\u001e3\\\u0352\u001aP^*7RuU\u0000<d";
        objectArray[165] = "\u001d\u00060k~=H\n6oCi\u001a\u0010-c/[MS|4x\f\u0014\u000e)98j\u0005W1mC";
        objectArray[166] = "Na>B{\u001d\u0019c!T\u0007\u0516\u007f`aMl\u001c\u0010e?[?";
        objectArray[167] = "\u0002&W\u000fK\u0007\naWP/B\fuC\u0006/R\u0007\u007fG\u0012\u0014U\u0018zYkDY\u0004|^PCF\u0001b'\u000eM_\\{\u001d\u0002CW\u001f\u001c";
        objectArray[168] = "n\u0019Cu\u0007 o\u001a\u00061\u001e\u0019-O\u001e.\u0000t\u0016L{p\u0017z'\u001c\u00024\u0012|8K{$\u0014i<_\u001c$\u0010b.\"";
        objectArray[169] = "Zv\u0017`u^R1\u0017?\u0011\u001cE%\u0001\u007fu\tC!goq\u0003_5\\hn\u0006AL\fdr\u0000Fw\u000b{w\u001e?)\u0005b*\u0007\u0005%\u000bji`";
        objectArray[170] = "Q5\u0001\u001aF\u001e\to\u001c\u00016\u0018Zx\u0003\rZ*\t<XP6\u0016Wg\u0003\u0013\r\u0011Hb\u001dj";
        objectArray[171] = "r)\u0018q8\bw(\u0005l]Xq}\u0001\u007f\n\u000f+,^\u00136Vsp\u001c(1Ivn";
        objectArray[172] = "\u000ex\bbfqSz\u001c~-LO<\t\u0003c|\b&\u0015?!sSpux1}P$\u001em6wRA\u000eol+R*\u001bhf)7";
        objectArray[173] = "\u00184QRdR\u001fh\r\u0010\u0019X\u0010?\u0005\u0006N\u000fNmZj~F\u0018>Q\u0015uJ\u000fi";
        objectArray[174] = "L[50dgD\u001c5o\u0000!T\u001a%\u0011i%S\u00005TecY\u0005!jm$YZE";
        objectArray[175] = "\u0018cG\u0011[$\ns[\u001a4{\u0004yO\u0006j|\u0004cKz_u\u0003~_AXj\u0006`&";
        objectArray[176] = "\u001c\u0006#l\u0012V\u0017\n4;\"L\u0016\n*gN~BGv9\u0012)\u0001L#8GK\u0005\f0e\"";
        objectArray[177] = "g\u0019\\a;xb\u0018A|^(dMEo\t\u007f>\u001c\u001b\u00035&f@X829c^";
        objectArray[178] = "TA\u0014F\fd\u001cEI\u001d\f\u000b\u0002\u0010\u000f\u007f\u0014q\f\u001b\u001c$Va\u0007\u0011\u0012X\u0012q\u0004Es";
        objectArray[179] = "v\u0006}^\u001bLp\u0007<Og\u03f3\u0011Cj\u000e\u0000\u0017zVm\u0004\u0002";
        objectArray[180] = "- Y-bNkx\u001e-r\"{|_\u0019{^umRT$\u0013t`J&s\u0013{{ST";
        objectArray[181] = "f&$\u000f\u001e#`'e\u001eb\u03ef\u0001!9_\u0004%lydW\u0012";
        objectArray[182] = "\u0002Uhp\u0000P\u0005\t42}Z\n^<$*\rT\tdHD\u000e\u0010\b;t\u001eN\u0010\f\"";
        objectArray[183] = "\u0005%\r\u001dD2\u0004&HY]\u000b]bX[Tw[d5\u0018\u00015\u0002cVAPo\u0006\"5";
        objectArray[184] = "zMiGk(}\t%\u0005\u000epoTt\u007f0|l]x\u0003tlo\t\u0019";
        objectArray[185] = "t^&\u001fHI,\u0004;\u00048Gk\u0012-\u000bC*,_{\bX\u0016nP ^8Gx\u001f/\u0012_G|\u0014=o";
        objectArray[186] = " \u0014Lh1[!\u0002\\i@]4\u0015 n~\u0001b\\G& [4e\u0019iy\u0007d\u0002Q7#Q]\\\u001en\u007f\u0001:\u0014@4)8";
        objectArray[187] = "Z2|\u0011\u0013gTl+^xbGg?E\u0004dA\n9M@h^oy\\\u0004>;";
        objectArray[188] = "\nF=>ujR\u001c %\u0005l\u0001\u000b?)i^QK`q\u00050P\u0010=*jxTMf*\u0005";
        objectArray[189] = "ToF(}kS?_qhW,\u0014kS\u001anP1\u0019s&i\u0000(@f";
        objectArray[190] = "]{];EnY;Nf iJ=TdL[\u0018x\r>\u001e\f\u001e'\u0005e\u0018aFz\rs ";
        objectArray[191] = "\u001e\u000f_\u0019\u0014fYX\fE\u0018\\},t40\u0006'X\\\u0015\u001c5\u001d\u001f\u000bF@9";
        objectArray[192] = "\u0017F|kzRJZi;:.TFi19RCQH1/JB+8`}IN\u0017zo&\u001f.\u0015l:.ORQ|9z.\u0017D?-sOJ\u0013o7+.\u0012\u001a` 9BMLj B";
        objectArray[193] = "iwWI:k5q\u0016\u001cY+ypiGilclU\u0005f75\fWIf4d0\u0015F=b\u00042YF>38pV\u001dhS";
        objectArray[194] = "'][v%Lp_D`Y\u04a8\u0016L_ygY(\f\u000f}'";
        objectArray[195] = "{<V+[\u0013|e\u0002+6Cy#BzPTX8]zsI`=Yl6Shh_r]Fob]\u0017";
        objectArray[196] = "40\u0001AA<0p\u001aX\u0015X\u0136\r@\u0019\u0014gm5@^\u0006$2";
        objectArray[197] = ")b\u000f@\u00134(l\u000fDNKON }`K)b\u000f@\u00134(l\u000fDN";
        objectArray[198] = "*q01eM?l,a\u0017\u053fZ??2{\u0011&{/1/p";
        objectArray[199] = "2M8\u0007rM1Nt\u00056)d\u001e6-`Lfst\u0001cEj\u000f0\u0011`\u0011\u000b";
        objectArray[200] = "\u0010'e\\z$Tl~R-URzyQ\r2Uvq\\ <Uvx[Kl\u0014t#ZwkDmzOKkC}s\\7/S~'=t/\u0017v$C0*\u0011-\u001f\u0001z3Yls^,9Y\u0017";
        objectArray[201] = "V)^\\].\u000esCG-(]d\\KA\u001a\u000f#\u0005\u001c\u0016MIb[Q\u0015}\\h\\\u0014-";
        objectArray[202] = "2\u0014Q}$}}VCt]b-Xtw!w!Tjb4f#$T$-i$\u001a\\c-6@";
        objectArray[203] = "V\u0015M\\grW\u0016^@_kZUpB9}hHX_?\u0010\\IWC&+[VR]_,\u0006ODX3sPED#";
        objectArray[204] = "H@hH^L\u0001\u001f>X_=\u0014\u0013\u0003O@\rI\u0005gH\u001cQ\u000b";
        Object[] objectArray2 = objectArray;
        objectArray[205] = "l\u000e}m,*#LodU5sBRt<\"~_vuUa._gs%f~\u000fp\u000e";
    }

    private static Class calcClass_842(long l, long l2) {
        Class<?> clazz = null;
        int n = LogoutSpots.calcInt_1166(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LogoutSpots.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2526(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2527(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2528(long l, long l2) {
        int n = LogoutSpots.calcInt_1166(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = LogoutSpots.calcClass_842(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LogoutSpots.calcClass_842(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LogoutSpots.calcField_2526(clazz3, string2, clazz2)) != null) {
                    LogoutSpots.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LogoutSpots.calcField_2527(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LogoutSpots.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LogoutSpots.calcClass_842(632530447201197L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2526(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2527(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2528(long l, long l2) {
        int n = LogoutSpots.calcInt_1166(l, l2);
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
                clazz3 = LogoutSpots.calcClass_842(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LogoutSpots.calcClass_842(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LogoutSpots.calcMethod_2526(clazz, string, clazz2, n2, classArray2)) != null) {
                        LogoutSpots.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LogoutSpots.calcClass_842(632530447201197L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LogoutSpots.calcMethod_2527(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LogoutSpots.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LogoutSpots.calcClass_842(632530447201197L, 0L);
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

    private static MethodHandle calcMethodHandle_842(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c9' || c == 'l' || c == 'p' || c == 'f') {
                field = LogoutSpots.calcField_2528(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LogoutSpots.calcMethod_2528(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ca' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1176(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LogoutSpots.calcMethodHandle_842(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1340(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LogoutSpots.class, "calcObject_1175", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LogoutSpots.class, "calcInt_1165", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(LogoutSpots.class, "calcObject_1176", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

