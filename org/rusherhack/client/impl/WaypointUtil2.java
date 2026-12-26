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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.LevelReader;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.AutoReconnect;
import org.rusherhack.client.impl.CommandExceptionUtil2;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.PlayerUtil3;
import org.rusherhack.client.impl.ServerboundSetCarriedItemPacketUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WaypointsMode;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class WaypointUtil2
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final ColorSetting colorSetting;
    private final NumberSetting<Float> numberSetting;
    private final NumberSetting<Float> numberSetting_1;
    private final BooleanSetting booleanSetting_4;
    private final EnumSetting<WaypointsMode> enumSetting;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private HashMap<Waypoint, Vec3> getHashMap() {
        long l = longValue ^ 0x171CD9896167L;
        WaypointUtil2 waypointUtil2 = object;
        HashMap<Waypoint, Vec3> hashMap = new HashMap<Waypoint, Vec3>();
        Object object = LinkedListUtil.CONST_2329.getServerIP();
        object = JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypointsForServer((String)object);
        Dimension dimension = Dimension.getLoaded();
        String[] stringArray = FastBreak.getStringArray_12();
        object = object.iterator();
        block0: while (true) {
            Object object2 = object;
            block1: while (true) {
                boolean bl = object2.hasNext();
                while (bl) {
                    HashMap<Waypoint, Vec3> hashMap2;
                    Vec3 VanillaChestLoot;
                    Waypoint waypoint;
                    block19: {
                        block21: {
                            boolean bl2;
                            block20: {
                                block17: {
                                    block18: {
                                        Waypoint waypoint2;
                                        block16: {
                                            block15: {
                                                boolean bl3;
                                                block14: {
                                                    waypoint = (Waypoint)object.next();
                                                    bl = waypoint.isEnabled();
                                                    if (stringArray != null) {
                                                        if (!bl) {
                                                            object2 = object;
                                                            continue block1;
                                                        }
                                                        bl = dimension.isEnd();
                                                    }
                                                    if (stringArray != null) {
                                                        if (bl && !waypoint.getDimension().isEnd()) continue block0;
                                                        bl = dimension.isEnd();
                                                        if (stringArray == null) continue;
                                                    }
                                                    if (stringArray == null) break block14;
                                                    if (bl) break block15;
                                                    waypoint2 = waypoint;
                                                    if (stringArray == null) break block16;
                                                    bl3 = waypoint2.getDimension().isEnd();
                                                }
                                                if (bl3) {
                                                    object2 = object;
                                                    continue block1;
                                                }
                                            }
                                            waypoint2 = waypoint;
                                        }
                                        VanillaChestLoot = waypoint2.getPos();
                                        bl2 = waypoint2.getDimension().isOverworld();
                                        if (stringArray == null) break block17;
                                        if (!bl2) break block18;
                                        bl2 = dimension.isNether();
                                        if (stringArray == null) break block17;
                                        if (!bl2) break block18;
                                        VanillaChestLoot = new Vec3(VanillaChestLoot.x / 8.0, VanillaChestLoot.y, VanillaChestLoot.z / 8.0);
                                        hashMap2 = hashMap;
                                        break block19;
                                    }
                                    bl2 = waypoint.getDimension().isNether();
                                }
                                if (stringArray == null) break block20;
                                if (!bl2) break block21;
                                bl2 = dimension.isOverworld();
                            }
                            if (bl2) {
                                VanillaChestLoot = new Vec3(VanillaChestLoot.x * 8.0, VanillaChestLoot.y, VanillaChestLoot.z * 8.0);
                            }
                        }
                        hashMap2 = hashMap;
                    }
                    hashMap2.put(waypoint, VanillaChestLoot);
                    object2 = object;
                    continue block1;
                }
                break;
            }
            return hashMap;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Subscribe
    private void setEventRender3D_1(EventRender3D object) {
        block9: {
            Iterator<Map.Entry<Waypoint, Vec3>> iterator;
            WaypointUtil2 object3;
            long l = longValue ^ 0x77245F20F4E0L;
            String[] stringArray = FastBreak.getStringArray_12();
            WaypointUtil2 waypointUtil2 = object3;
            HashMap<Waypoint, Vec3> hashMap = waypointUtil2.getHashMap();
            if (hashMap.isEmpty()) {
                return;
            }
            IRenderer3D iRenderer3D = ((EventRender3D)((Object)iterator)).getRenderer();
            int n = (Integer)Globals.Minecraft.options.method_42503().method_41753();
            iRenderer3D.begin(((EventRender3D)((Object)iterator)).getMatrixStack());
            for (Map.Entry<Waypoint, Vec3> entry : hashMap.entrySet()) {
                WaypointUtil2 waypointUtil22;
                void var0_6;
                double d;
                double d2;
                block11: {
                    double d3;
                    block10: {
                        entry.getKey();
                        Vec3 VanillaChestLoot = entry.getValue();
                        if (stringArray == null) break block9;
                        if (((Boolean)waypointUtil2.booleanSetting_2.getValue()).booleanValue()) {
                            iRenderer3D.drawBox(VanillaChestLoot.x - 0.3, VanillaChestLoot.y, VanillaChestLoot.z - 0.3, 0.6, 2.0, 0.6, 5 >> 3, (2 ^ 3) != 0, ((Color)waypointUtil2.colorSetting.getValue()).getRGB());
                        }
                        Vec3 PlayerWallHeadBlock = Globals.Minecraft.gameRenderer.method_19418().method_71156();
                        d2 = PlayerWallHeadBlock.method_1022(VanillaChestLoot);
                        d = ((float)n - (float)n / 8.0f) * 16.0f;
                        d3 = d2 == d ? 0 : (d2 > d ? 1 : -1);
                        if (stringArray != null) {
                            if (d3 > 0) {
                                Vec3 VanillaEntityLoot = VanillaChestLoot.method_1020(PlayerWallHeadBlock).method_1029();
                                Vec3 PlayerHeadBlock = PlayerWallHeadBlock.method_1031(VanillaEntityLoot.x * d, VanillaEntityLoot.y * d, VanillaEntityLoot.z * d);
                            }
                            d3 = (double)((Boolean)waypointUtil2.booleanSetting_4.getValue()).booleanValue();
                        }
                        if (stringArray == null) break block10;
                        if (d3 != false) {
                            iRenderer3D.drawLine(PlayerUtil3.getclass_243(), (Vec3)var0_6, ((Color)waypointUtil2.colorSetting.getValue()).getRGB());
                        }
                        waypointUtil22 = waypointUtil2;
                        if (stringArray == null) break block11;
                        d3 = (double)((Boolean)waypointUtil22.booleanSetting_5.getValue()).booleanValue();
                    }
                    if (d3 == false) continue;
                    waypointUtil22 = waypointUtil2;
                }
                void v2 = var0_6;
                d2 = v2.x;
                d = WorldUtils.getMinY();
                double d4 = v2.z;
                Minecraft class_3102 = Globals.Minecraft;
                ClientLevel NarrationElementOutput = class_3102.level;
                double d5 = ((LevelReader)NarrationElementOutput).method_31605();
                long cfr_ignored_0 = 0x3CE343A938476659L ^ l;
                Color color = ColorUtils.transparency((Color)waypointUtil22.colorSetting.getValue(), 75);
                iRenderer3D.drawBox(d2 - 0.1, d, d4 - 0.1, 0.2, d5, 0.2, 3 >> 1, (3 ^ 3) != 0, color.getRGB());
                if (stringArray != null) continue;
            }
            iRenderer3D.end();
        }
    }

    @Subscribe
    private void setEventRender2D(EventRender2D object) {
        block15: {
            WaypointUtil2 waypointUtil2;
            long l = longValue ^ 0x2A0D8FF1AF69L;
            String[] stringArray = FastBreak.getStringArray_12();
            WaypointUtil2 waypointUtil22 = waypointUtil2 = iterator;
            if (stringArray != null) {
                if (!((Boolean)waypointUtil22.booleanSetting.getValue()).booleanValue()) {
                    return;
                }
                waypointUtil22 = waypointUtil2;
            }
            if (((HashMap)((Object)(iterator = waypointUtil22.getHashMap()))).isEmpty()) {
                return;
            }
            Matrix3x2fStack matrix3x2fStack = ((EventRender2D)object).getMatrixStack();
            IRenderer3D iRenderer3D = RusherHackAPI.getRenderer3D();
            IRenderer2D iRenderer2D = RusherHackAPI.getRenderer2D();
            IFontRenderer iFontRenderer = (Boolean)waypointUtil2.booleanSetting_3.getValue() != false ? RusherHackAPI.fonts().getCustomFontRenderer() : RusherHackAPI.fonts().getVanillaFontRenderer();
            int n = (Integer)Globals.Minecraft.options.method_42503().method_41753();
            iRenderer2D.begin(((EventRender2D)object).getGraphics(), iFontRenderer);
            Object object2 = object = ((HashMap)((Object)iterator)).entrySet().iterator();
            block4: while (object2.hasNext()) {
                Iterator iterator = (Map.Entry)object.next();
                Object object3 = (Waypoint)iterator.getKey();
                iterator = (Vec3)iterator.getValue();
                Object object4 = iterator;
                Object object5 = Globals.Minecraft.gameRenderer.method_19418().method_71156();
                double d = object5.method_1022((Vec3)iterator);
                double d2 = ((float)n - (float)n / 8.0f) * 16.0f;
                if (stringArray != null) {
                    WaypointUtil2 waypointUtil23;
                    Vec2 VanillaAdventureAdvancements;
                    if (d > d2) {
                        VanillaAdventureAdvancements = iterator.method_1020((Vec3)object5).method_1029();
                        object4 = object5.method_1031(VanillaAdventureAdvancements.x * d2, VanillaAdventureAdvancements.y * d2, VanillaAdventureAdvancements.z * d2);
                    }
                    Object object6 = iRenderer3D.projectToScreen((Vec3)object4);
                    if (stringArray != null) {
                        if (object6 == null) {
                            object2 = object;
                            continue;
                        }
                        d = object5.method_1022((Vec3)iterator);
                        object6 = waypointUtil2.numberSetting_1.getValue();
                    }
                    d = Math.max((double)((Float)object6).floatValue() / 1.5, (double)((Float)waypointUtil2.numberSetting_1.getValue()).floatValue() / 1.5 * (8.0 / d));
                    matrix3x2fStack.pushMatrix();
                    Vec2 MagmaBlock = VanillaAdventureAdvancements;
                    matrix3x2fStack.translate(MagmaBlock.x, MagmaBlock.y);
                    matrix3x2fStack.scale((float)d, (float)d);
                    object4 = new ArrayList();
                    object5 = (Boolean)waypointUtil2.booleanSetting_6.getValue() != false ? "" : ((Waypoint)object3).getName() + " ";
                    switch (((WaypointsMode)((Object)waypointUtil2.enumSetting.getValue())).ordinal()) {
                        case 0: {
                            long cfr_ignored_0 = 0x3AF13EDDD18C8397L ^ l;
                            Object[] objectArray = new Object[4];
                            objectArray[3 >> 2] = ChatFormatting.GRAY;
                            objectArray[3 >> 1] = ((Vec3)iterator).x;
                            objectArray[2] = ((Vec3)iterator).y;
                            objectArray[3] = ((Vec3)iterator).z;
                            object5 = (String)object5 + String.format("%s(%.1f, %.1f, %.1f)", objectArray);
                            waypointUtil23 = waypointUtil2;
                            break;
                        }
                        case 1: {
                            long cfr_ignored_1 = 0xB5FD0AE5A490747L ^ l;
                            Object[] objectArray = new Object[2];
                            objectArray[5 >> 3] = ChatFormatting.GRAY;
                            Minecraft class_3102 = Globals.Minecraft;
                            LocalPlayer class_7462 = class_3102.player;
                            objectArray[5 >> 2] = ((Entity)class_7462).method_73189().method_1022(iterator);
                            object5 = (String)object5 + String.format("%s(%.1f meters)", objectArray);
                        }
                        default: {
                            waypointUtil23 = waypointUtil2;
                        }
                    }
                    boolean bl = (Boolean)waypointUtil23.booleanSetting_6.getValue();
                    if (stringArray != null) {
                        if (bl) {
                            object4.add(((Waypoint)object3).getName());
                        }
                        bl = object4.add(object5);
                        d = 0.0;
                    }
                    Iterator iterator2 = iterator = object4.iterator();
                    while (iterator2.hasNext()) {
                        object3 = (String)iterator.next();
                        object2 = iterator;
                        IFontRenderer iFontRenderer2 = iFontRenderer;
                        iFontRenderer2.drawString((String)object3, -(iFontRenderer2.getStringWidth((String)object3) / 2.0), d, Color.WHITE.getRGB(), (4 ^ 5) != 0);
                        d += iFontRenderer.getFontHeight();
                        if (stringArray == null) continue block4;
                    }
                    matrix3x2fStack.popMatrix();
                    object2 = object;
                    continue;
                }
                break block15;
            }
            iRenderer2D.end();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        BooleanSetting booleanSetting;
        block7: {
            boolean bl;
            long l = longValue ^ 0x44A5D5313B5L;
            String[] stringArray = FastBreak.getStringArray_12();
            WaypointUtil2 waypointUtil2 = object2;
            Object object2 = object;
            object = waypointUtil2;
            if ((Boolean)((WaypointUtil2)object).booleanSetting_1.getValue() == false) return;
            object2 = LinkedListUtil.CONST_2329.getServerIP();
            object2 = JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypointsForServer((String)object2);
            Dimension dimension = Dimension.getLoaded();
            object2 = object2.iterator();
            block0: while (true) {
                Object object3 = object2;
                block1: while (true) {
                    bl = object3.hasNext();
                    do {
                        Waypoint waypoint;
                        if (!bl) return;
                        Waypoint waypoint2 = (Waypoint)object2.next();
                        if (stringArray != null) {
                            if (!waypoint2.isEnabled()) {
                                object3 = object2;
                                continue block1;
                            }
                            waypoint2 = waypoint;
                        }
                        if (waypoint2.getDimension() != dimension) {
                            object3 = object2;
                            continue block1;
                        }
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        Vec3 VanillaChestLoot = new Vec3(waypoint.getPos().x, ((Entity)class_7462).method_23318(), waypoint.getPos().z);
                        if (!(Vec3Util.calcFloat(VanillaChestLoot) <= ((Float)((WaypointUtil2)object).numberSetting.getValue()).floatValue())) continue block0;
                        booleanSetting = ServerboundSetCarriedItemPacketUtil.serverboundSetCarriedItemPacketUtil.booleanSetting_20;
                        if (stringArray == null) break block7;
                        bl = (Boolean)booleanSetting.getValue();
                    } while (stringArray == null);
                    break;
                }
                break;
            }
            if (bl) {
                AutoReconnect.autoReconnect.setToggled((3 ^ 3) != 0);
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            ClientPacketListener TrapezoidHeight = ChatTypeDecoration.connection;
            long cfr_ignored_0 = 0x276F5C4EE8A3175DL ^ l;
            TrapezoidHeight.method_48296().method_10747((Component)Component.method_43470((String)"[rusherhack] Disconnected from Waypoints Range"));
            booleanSetting = ((WaypointUtil2)object).booleanSetting_1;
        }
        booleanSetting.setValue((3 & 4) != 0);
    }

    public WaypointUtil2() {
        long l = longValue ^ 0x1243358E3F65L;
        WaypointUtil2 waypointUtil2 = this;
        long cfr_ignored_0 = 0x530E53F51E8AC9A8L ^ l;
        long cfr_ignored_1 = 0x5D53A7D656082BC3L ^ l;
        super("Waypoints", "Save points in the world and view them", ModuleCategory.WORLD);
        WaypointUtil2 waypointUtil22 = this;
        long cfr_ignored_2 = 0x115540CB9127431DL ^ l;
        waypointUtil2.enumSetting = new EnumSetting<WaypointsMode>("Mode", WaypointsMode.COORDS);
        WaypointUtil2 waypointUtil23 = this;
        long cfr_ignored_3 = 0x5D3652E9A07CCA16L ^ l;
        waypointUtil22.booleanSetting = new BooleanSetting("Nametag", (2 ^ 3) != 0);
        WaypointUtil2 waypointUtil24 = this;
        long cfr_ignored_4 = 0x3763EE6A30F3C310L ^ l;
        waypointUtil2.booleanSetting_3 = new BooleanSetting("CustomFont", 5 >> 2);
        WaypointUtil2 waypointUtil25 = this;
        long cfr_ignored_5 = 0x68BB218165728BFL ^ l;
        waypointUtil2.booleanSetting_6 = new BooleanSetting("Vertical", (3 & 5) != 0);
        WaypointUtil2 waypointUtil26 = this;
        long cfr_ignored_6 = 0x784CCCF57A720228L ^ l;
        waypointUtil2.numberSetting_1 = new NumberSetting<Float>("Scale", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f));
        WaypointUtil2 waypointUtil27 = this;
        long cfr_ignored_7 = 0x3C141DD132B73905L ^ l;
        waypointUtil2.booleanSetting_5 = new BooleanSetting("Beam", (3 & 5) != 0);
        WaypointUtil2 waypointUtil28 = this;
        long cfr_ignored_8 = 0x576354F751563265L ^ l;
        waypointUtil2.booleanSetting_2 = new BooleanSetting("Box", (2 & 5) != 0);
        WaypointUtil2 waypointUtil29 = this;
        long cfr_ignored_9 = 0x32AABCE1F016A52CL ^ l;
        waypointUtil2.booleanSetting_4 = new BooleanSetting("Tracer", 5 >> 3);
        WaypointUtil2 waypointUtil210 = this;
        long cfr_ignored_10 = 0x7DD9E458C36A1020L ^ l;
        waypointUtil2.booleanSetting_1 = new BooleanSetting("AutoDisconnect", 5 >> 3);
        WaypointUtil2 waypointUtil211 = this;
        long cfr_ignored_11 = 0x55AC0FDE53FCD0ABL ^ l;
        waypointUtil2.numberSetting = new NumberSetting<Float>("Range", Float.valueOf(20.0f), Float.valueOf(0.0f), Float.valueOf(100.0f));
        WaypointUtil2 waypointUtil212 = this;
        long cfr_ignored_12 = 0x5CFEA5419CABA945L ^ l;
        waypointUtil2.colorSetting = new ColorSetting("Color", Color.CYAN).setThemeSync((4 ^ 5) != 0);
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.booleanSetting_3;
        settingArray[4 ^ 5] = this.booleanSetting_6;
        settingArray[2] = this.numberSetting_1;
        waypointUtil2.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 ^ 3] = this.numberSetting;
        this.booleanSetting_1.addSubSettings(settingArray2);
        long cfr_ignored_13 = 0x5367D78A23F7922DL ^ l;
        Setting[] settingArray3 = new Setting[7];
        settingArray3[3 & 4] = this.enumSetting;
        settingArray3[2 ^ 3] = this.booleanSetting;
        settingArray3[2] = this.booleanSetting_5;
        settingArray3[3] = this.booleanSetting_2;
        settingArray3[4] = this.booleanSetting_4;
        settingArray3[5] = this.booleanSetting_1;
        long cfr_ignored_14 = 0x1144CDD5730FB500L ^ l;
        settingArray3[6] = this.colorSetting;
        this.registerSettings(settingArray3);
    }

    public ModuleCommand getModuleCommand() {
        WaypointUtil2 waypointUtil2 = this;
        return new CommandExceptionUtil2(waypointUtil2, waypointUtil2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        WaypointUtil2.longValue = VectorUtil.calcUtil3_2(3409684644335048402L, -8443519351296520668L, MethodHandles.lookup().lookupClass()).calcLong_10(187913595639492L);
                        WaypointUtil2.listOfObject = new Object[191];
                        WaypointUtil2.listOfString_2 = new String[191];
                        WaypointUtil2.doVoid_799();
                        WaypointUtil2.map = new HashMap<K, V>(13);
                        var11 = WaypointUtil2.longValue ^ 9732331451492L;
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
                        var20_3 = new String[16];
                        var18_4 = 0;
                        var17_5 = "V\u00b9\u00c5\u00e6\u00a6\u00b5\u009b\u00d7\u00140n\u00d8C\u009c\u009b\u00efx\u00dd\u00d5\u00cf\u00bb\u00e7![\u00f7\u00ee\u0004\u0000\u00be\u00cd(\u0080t\u0085n\u009e\u00e8\u00d7C\u00f6\u0010%i[Y\u0098%\u00f9~\u00f9\u00ce\u00af\u00db\u0098\u00bc\u00ac\f\u0018M\u001a\u00f26\u00c6\u00d7\u00f8\u00c9\u00f0f\u008e\u00ad\u0015\u0085\u0086\u0016-8T\u00fa\u009aV\u0080\u00f5\u0010\u00ae\u00c7\u00d8{\u00b3h\u00c68\u0013\u00bb0\n\u00b9\u00af>z\u0010dM\u00f9\u000e\u00cap$\u00b4mg\u00c3\u00d3\u008d\u009f\u009a\u0086Hi\u00e8O\u00812\u00ad\u00d6\u0097\u009d\u0092\u00c3\u009fi\u00a2.\u0085p-\u00e2\u00f8\u00e7\u00bf\u0016\u00fcQ\u00e3\u00f9y\u00ab\u00b8\u0014\u0087\u00b7l\u001b\u009at\u00b75\u0097\u00ba\u00da\u00d6\u00a8\u00dd\u00b9L\u00daLf\u0005\u00cc\u001d[\u00c6_R;W\u00e7-\u00da\u00100\ba+rO\u00efy6\u0010Wx\u00fd!\u00be\u001c\u009a\u00e19\\L\u00d7\u0093^\u00b9$\u0010\u008f\u00e6\u00c1\u009aD,\u0014_\u0080y\t\u008f\u00d6K\u0087W \u00e1\u0081\u0005[@'T\u00de\u0093\u00e5p6\u00b5\u00c9\u008f-\u00baE\u00bd\u00d0\u0091P\u00a7\u0087\u00d9u.\u00dfm\u00a8\u00e3WH\u00aa40q\r\u0019.\u0087N9\u0006?\u00dfjo\u00c5\u00a8\u00e1\u00a9\u00df\b\u008c\u000f\u00ddz\\\u00ff/\u00e8\u00ca\u00cax\u0006llS\u00e0\u00efn\u009d\u0081\u008bo0\u0013\u00e0(\u00c5\u00f8\u00aa\u00d8\u00c8\u00a9\u00ce\u0001\u00f0v\u00ccX\u0005A\u0091\u0089\u00d4\u001d2l\u00eb[\u0000\u00e1\u00c3\u0010\u00c7\u008c\u00ad\u0089\u00b8>m\u00c7x\u00fc\u001d\u00e9\u000e3\u00db/\u0010\u00c5\u0010b+\u00e9^\u00b8\u00dc<\u00e0N\u00e3\u0089\u00c43\u00b4 \u00d9D(Dwn\u00be\u00cd\u00e4\u00d79^\u0092\u00cekc%\u0091\u0007h\u008a\u0016\u008a.\u00b5{\u00d7u`\u0080\u008f\u00d6\u0018T0\u008a\u009a\u00a2b\u00f3\u0013\u009eXy\u0000\u00dc\u00cb\u00bb\u0089A\u00c2U\u00f9\u00d0\u0094\u0095F";
                        var19_6 = "V\u00b9\u00c5\u00e6\u00a6\u00b5\u009b\u00d7\u00140n\u00d8C\u009c\u009b\u00efx\u00dd\u00d5\u00cf\u00bb\u00e7![\u00f7\u00ee\u0004\u0000\u00be\u00cd(\u0080t\u0085n\u009e\u00e8\u00d7C\u00f6\u0010%i[Y\u0098%\u00f9~\u00f9\u00ce\u00af\u00db\u0098\u00bc\u00ac\f\u0018M\u001a\u00f26\u00c6\u00d7\u00f8\u00c9\u00f0f\u008e\u00ad\u0015\u0085\u0086\u0016-8T\u00fa\u009aV\u0080\u00f5\u0010\u00ae\u00c7\u00d8{\u00b3h\u00c68\u0013\u00bb0\n\u00b9\u00af>z\u0010dM\u00f9\u000e\u00cap$\u00b4mg\u00c3\u00d3\u008d\u009f\u009a\u0086Hi\u00e8O\u00812\u00ad\u00d6\u0097\u009d\u0092\u00c3\u009fi\u00a2.\u0085p-\u00e2\u00f8\u00e7\u00bf\u0016\u00fcQ\u00e3\u00f9y\u00ab\u00b8\u0014\u0087\u00b7l\u001b\u009at\u00b75\u0097\u00ba\u00da\u00d6\u00a8\u00dd\u00b9L\u00daLf\u0005\u00cc\u001d[\u00c6_R;W\u00e7-\u00da\u00100\ba+rO\u00efy6\u0010Wx\u00fd!\u00be\u001c\u009a\u00e19\\L\u00d7\u0093^\u00b9$\u0010\u008f\u00e6\u00c1\u009aD,\u0014_\u0080y\t\u008f\u00d6K\u0087W \u00e1\u0081\u0005[@'T\u00de\u0093\u00e5p6\u00b5\u00c9\u008f-\u00baE\u00bd\u00d0\u0091P\u00a7\u0087\u00d9u.\u00dfm\u00a8\u00e3WH\u00aa40q\r\u0019.\u0087N9\u0006?\u00dfjo\u00c5\u00a8\u00e1\u00a9\u00df\b\u008c\u000f\u00ddz\\\u00ff/\u00e8\u00ca\u00cax\u0006llS\u00e0\u00efn\u009d\u0081\u008bo0\u0013\u00e0(\u00c5\u00f8\u00aa\u00d8\u00c8\u00a9\u00ce\u0001\u00f0v\u00ccX\u0005A\u0091\u0089\u00d4\u001d2l\u00eb[\u0000\u00e1\u00c3\u0010\u00c7\u008c\u00ad\u0089\u00b8>m\u00c7x\u00fc\u001d\u00e9\u000e3\u00db/\u0010\u00c5\u0010b+\u00e9^\u00b8\u00dc<\u00e0N\u00e3\u0089\u00c43\u00b4 \u00d9D(Dwn\u00be\u00cd\u00e4\u00d79^\u0092\u00cekc%\u0091\u0007h\u008a\u0016\u008a.\u00b5{\u00d7u`\u0080\u008f\u00d6\u0018T0\u008a\u009a\u00a2b\u00f3\u0013\u009eXy\u0000\u00dc\u00cb\u00bb\u0089A\u00c2U\u00f9\u00d0\u0094\u0095F".length();
                        var16_7 = 40;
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
                            var20_3[var18_4++] = WaypointUtil2.calcString_759(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00ec\u009c\u00d3u\u0087\u00bcb\u00ddx\u008d\u00c5u\u008aUP7W.\u0084v~'\u00bc\u0096\u0010\u007ff\u00c0a2(0.\u00a2\"|\u0018\u0093\u00ccJ\u00d5";
                            var19_6 = "\u00ec\u009c\u00d3u\u0087\u00bcb\u00ddx\u008d\u00c5u\u008aUP7W.\u0084v~'\u00bc\u0096\u0010\u007ff\u00c0a2(0.\u00a2\"|\u0018\u0093\u00ccJ\u00d5".length();
                            var16_7 = 24;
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
                            var20_3[var18_4++] = WaypointUtil2.calcString_759(var21_9).intern();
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
                WaypointUtil2.listOfString = var20_3;
                WaypointUtil2.listOfString_1 = new String[16];
                WaypointUtil2.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u00da\u00c9I\u00da\u008c\u0092\u00a1\u007f\u00e8Z^\u0006\u00e0\u001c\u00c8\u00c8\u00ael\u00be\t~\u0088\u00e2 ";
                var5_15 = "\u00da\u00c9I\u00da\u008c\u0092\u00a1\u007f\u00e8Z^\u0006\u00e0\u001c\u00c8\u00c8\u00ael\u00be\t~\u0088\u00e2 ".length();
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
        WaypointUtil2.listOfLong = var6_12;
        WaypointUtil2.listOfInteger = new Integer[3];
        WaypointUtil2.listOfString[11] = "\u00bb\u00ee\u0099\u00c6p\u0085lA";
        WaypointUtil2.listOfString[12] = "\t\u00ce' \r\u00f0\u00d3\u009epJ\u00cb\u00ef\u00f7\u0097\u00ac\u0096";
        WaypointUtil2.listOfString[14] = ",K\u009c<F7\u00cd\u0082d\u00fdf67^\u0087c";
        WaypointUtil2.listOfString[15] = "\u00fc\u00a7\u00c8\u009bw/\u008b\u00c6";
        WaypointUtil2.listOfString_2[2] = "java/lang/Boolean";
        WaypointUtil2.listOfString_2[3] = "java/lang/Void";
        WaypointUtil2.listOfString_2[13] = "java/lang/Float";
        WaypointUtil2.listOfString_2[20] = "java/lang/Double";
        WaypointUtil2.listOfString_2[41] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_377(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_759(byte[] byArray) {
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

    private static String calcString_760(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x28F9;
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
            WaypointUtil2.listOfString_1[n2] = WaypointUtil2.calcString_759(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_976(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WaypointUtil2.calcString_760(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1106(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_971(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x72B7;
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
            WaypointUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_972(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = WaypointUtil2.calcInt_971(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1107(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_973(long l, long l2) {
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
            case 0 -> 29;
            case 1 -> 44;
            case 2 -> 0;
            case 3 -> 22;
            case 4 -> 35;
            case 5 -> 18;
            case 6 -> 42;
            case 7 -> 9;
            case 8 -> 56;
            case 9 -> 49;
            case 10 -> 57;
            case 11 -> 38;
            case 12 -> 63;
            case 13 -> 4;
            case 14 -> 25;
            case 15 -> 62;
            case 16 -> 6;
            case 17 -> 43;
            case 18 -> 60;
            case 19 -> 41;
            case 20 -> 52;
            case 21 -> 19;
            case 22 -> 40;
            case 23 -> 11;
            case 24 -> 55;
            case 25 -> 1;
            case 26 -> 27;
            case 27 -> 14;
            case 28 -> 15;
            case 29 -> 24;
            case 30 -> 30;
            case 31 -> 17;
            case 32 -> 37;
            case 33 -> 21;
            case 34 -> 7;
            case 35 -> 28;
            case 36 -> 8;
            case 37 -> 13;
            case 38 -> 33;
            case 39 -> 20;
            case 40 -> 23;
            case 41 -> 26;
            case 42 -> 34;
            case 43 -> 39;
            case 44 -> 51;
            case 45 -> 12;
            case 46 -> 53;
            case 47 -> 47;
            case 48 -> 10;
            case 49 -> 59;
            case 50 -> 31;
            case 51 -> 48;
            case 52 -> 54;
            case 53 -> 2;
            case 54 -> 36;
            case 55 -> 45;
            case 56 -> 58;
            case 57 -> 32;
            case 58 -> 16;
            case 59 -> 5;
            case 60 -> 61;
            case 61 -> 50;
            case 62 -> 46;
            default -> 3;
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
        WaypointUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_799() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "4z\u0017R4\u0014(`\u0015\u000e.\u00008c^\u001f*\b>f\u0004R/\f+d^\u0149";
        objectArray[1] = "\u0011aD\u000b Z\r{FW:N\u001dx\rF>F\u001b}W\u000b3_\u0017=E@3[\u000baF\u000b?@\u001afO@|{\u0011tDI7N\u001c\u007fFh=K\u000b\u007fF";
        objectArray[2] = Boolean.TYPE;
        WaypointUtil2.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = Void.TYPE;
        WaypointUtil2.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "^?T]\u0007t^?C\u0001\u000b{DtC\u001f\u000bnC\u0005\u0013BZ";
        objectArray[5] = "6vz\u0019Z\u00166vmEV\u0019,=m[V\f+L9\u0003\u0001";
        objectArray[6] = "eCc!??yYa}%+iZ*l\"8o\u001fwj9>c_c!\u001e/~Ema*";
        objectArray[7] = "|\u0013SZ\u001fpw\u001cB\u0015~~|\u0017FO";
        objectArray[8] = "\u001e2s-\u00172\u0000:ibp3\u0011!d8V5";
        objectArray[9] = "{\u0015\\'m\"g\u000f^{w6w\f\u0015js>q\tO'~'}IHpl#q\n\u0015~~.d\bRgkyC\u0006Byp>z\u0013";
        objectArray[10] = "Ox\u007f6lJSb}jv^Ca6{rVEdl6\u007fOI$mlwSS$wztZC~k6ZVMovkwPN";
        objectArray[11] = "QYj\u0000<\u0019MCh\\&\r]@#M\"\u0005[Ey\u0000\f";
        objectArray[12] = "k]7\r<'k] Q0(q\u0016 O0=vgq\u0017b";
        objectArray[13] = Float.TYPE;
        WaypointUtil2.listOfString_2[13] = "java/lang/Float";
        objectArray[14] = "o.v\t\u0003So.aU\u000f\\ueaK\u000fIr\u00140\u0012X\u000b";
        objectArray[15] = "\r\\^&]B\u0006SOi Z\u0015TF ";
        objectArray[16] = "= sg#8= d;/7'kd%/\" \u001a2{{a";
        objectArray[17] = "s}#\u000eE)xr2A)*vp0\u000e\u0005";
        objectArray[18] = "^$\u0004\\\u0013\u0004B>\u0006\u0000\t\u0010R=M\u0011\r\u0018T8\u0017\\\b\u001cA:M\u024d";
        objectArray[19] = "(=e\u0006d\"65\u007fI\u0006>1(";
        objectArray[20] = Double.TYPE;
        WaypointUtil2.listOfString_2[20] = "java/lang/Double";
        objectArray[21] = "L^LD\u001f\u0004PDN\u0018\u0005\u0010@G\u0005\t\u0001\u0018FB_D\u0004\u001cS@\u0005\u03ac";
        objectArray[22] = "s\u0013p5#\u0019o\tri9\r\u007f\n9x>\u001eyOd~%\u0018u\u000fp5\u001f\u0019q\u0003ri\u0002\th\u0015~u6";
        objectArray[23] = "wMMj\f\u001fkWO6\u0016\u000b{T\u0004'\u0012\u0003}Q^j\u0017\u0007hS\u0004\u023d";
        objectArray[24] = "\u0011Ji}\u000f0\rPk!\u0015$\u001dS 0\u00127\u001b\u0016}6\t1\u0017Vi}?*\u0011Tk2\u0013\u0016\u001bLz:\u0013\"";
        objectArray[25] = "k\u000b(>|3w\u0011*bf'g\u0012asb/a\u0017;>g+t\u0015a\u0180";
        objectArray[26] = "\u0002Q[Ys\u0006wqPVbI\niCQk\u0000b";
        objectArray[27] = "t\b\u0002~+;h\u0012\u0000\"1/x\u0011K36<~T\u0004>0#z\u000e\f?7`Z\u0014\f=8:r\u0015\u000b";
        objectArray[28] = "5]<0l}5]+l`r/\u0016+r`g(gy+0";
        objectArray[29] = "\u0015z`^`f\t`b\u0002zr\u0019c)\u0013~z\u001ffs^{~\nd)\u0547";
        objectArray[30] = "<\u0013QCYF<\u0013F\u001fUI&XF\u0001U\\!)\u0013^\u0000";
        objectArray[31] = "_0XM\"\"_0O\u0011.-E{O\u000f.8B\n\u001eV|~";
        objectArray[32] = "'\u001dC\\rH,\u0012R\u0013\u001aH\"\u001dA";
        objectArray[33] = "=\u001fS\u0011W%!\u0005QMM11\u0006\u001a\\I97\u0003@\u0011D ;CsSJ23\u0001G";
        objectArray[34] = "UjqLxhIps\u0010b|Ys8\u0001ft_vbL\u0455";
        objectArray[35] = "\u0001\rlWyU\u001d\u0017n\u000bcA\r\u0014%\u001agI\u000b\u0011\u007fWjP\u0007Qx\u001c\u007fT\u0007\u0011lWHO\u0002\u0010y*nT\u001a\u0016e\u001e";
        objectArray[36] = ":b\u0003\tUu'w[+\u0014x?q";
        objectArray[37] = "E\u007fh_o\u0001[wr\u0010\t\u0015\\vS_1";
        objectArray[38] = "&q$m+98y>\"H-<4\u0017bq>5";
        objectArray[39] = "LH}k\u0001jPR\u007f7\u001b~@Q4&\u001fvFTnk\u0012oJ\u0014h \u001d{FH4\f!zM^\u007f7\u0016m\u0010~";
        objectArray[40] = "LMoX\u0000zLMx\u0004\fuV\u0006x\u001a\f`Qw-EU";
        objectArray[41] = Integer.TYPE;
        WaypointUtil2.listOfString_2[41] = "java/lang/Integer";
        objectArray[42] = "-}%Q\u0006C&r4\u001eaA3y4UZ";
        objectArray[43] = "$n\u000bcAq8t\t?[e(wB._m.r\u0018cRt\"2\u00199Zh82;\"Ah/I\u0018$_w";
        objectArray[44] = "\u0015Qz\u0000\bJ\u000bY`OuZ\u000b";
        objectArray[45] = "{h:\u0018mLgr8DwXwqsUsPqt)\u0018~I}48@zW`isDzWp\u007f/\u0018ZOqt)dzWp\u007f/\u0005[";
        objectArray[46] = "m\u0019im6wm\u0019~1:xwR~/:mp#)rc*";
        objectArray[47] = "|; ~Dj|;7\"Hefp7<Hpa\u0001`e\u00114";
        objectArray[48] = "d>qTr;d>f\b~4~uf\u0016~!y\u00042K(`";
        objectArray[49] = "\fDx8\u00039\fDod\u000f6\u0016\u000foz\u000f#\u0011~?'[";
        objectArray[50] = "9&\u0000]#\u000b%<\u0002\u00019\u001f5?I\u0010=\u00173:\u0013]8\u0013&8I\u04e4";
        objectArray[51] = "f\u0016]B5\u001cz\f_\u001e/\bj\u000f\u0014\u000f(\u001blJO\u0018.\u0005zJy\u0003+\u0006{1N\u0005+\u001a";
        objectArray[52] = "<\u007f7by\f<\u007f >u\u0003&4  u\u0016!Ety#";
        objectArray[53] = "v2w)o\u0001_\u000bk3m]E\u001f{0&LB\f}u{JY\nq5o\u0001~\u001bl/aAJE";
        objectArray[54] = "\u000eFuDH-\u0012\\w\u0018R9\u0002_<\tU*\u0004\u001aa\u000fN,\bZuD\u007f6\u0014YA\u000fN,\bZu";
        objectArray[55] = "r%OQ\u0002{n?M\r\u0018o~<\u0006\u001c\u001cgx9\\Q\u0019cm;\u0006\u0518";
        objectArray[56] = "\u001d\u00181D-\b\u0001\u00023\u00187\u001c\u0011\u0001x\t3\u0014\u0017\u0004\"D>\r\u001bD0\u000f>\t\u0007\u00183D2\u0012\u0016\u001f:\u000fq0\u001d\u000e#\u0006:>\u0013\u001e3\r0\u000f\u000b";
        objectArray[57] = "}\u0015\n\u0014?Aa\u000f\bH%Uq\fCY\"FwI\u0018N$XaI>N?]|\u00008N$Xa";
        objectArray[58] = ";)\t]kF'3\u000b\u0001qR70@\u0010uZ15\u001a]xC=u\b\u0016xG!)\u000b]t\\0.\u0002\u00167~;?\u001b\u001f|";
        objectArray[59] = "\u001c_\u0001\rG?5f\u001d\u0017Ec/r\r\u0014\u000er(a\u000bQSt3g\u0007\u0011G?\u0014v\u001a\u000bI\u007f (";
        objectArray[60] = "ql:J\u0006@zc+\u0005lCno N";
        objectArray[61] = "I^\u0007cD2UD\u0005?^&EGN.Z.CB\u0014cW7O\u0002\u0012(X#C^N\u0004d\"HH\u0005?S5\u0014h";
        objectArray[62] = "@~#;kh@~4gggZ54ygr]Dd&4";
        objectArray[63] = "%\u000b\r1u$9\u0011\u000fmo0)\u0012D|k8/\u0017\u001e1f!#W\u0018zi5/\u000bDyh?>W#Yh?>+\u000fqc48\u001c\u0018";
        objectArray[64] = "Lfa4T\nLfvhX\u0005V-vvX\u0010Q\\$(\r";
        objectArray[65] = "E]=|\t9E]* \u00056_\u0016*>\u0005#Xg{fU";
        objectArray[66] = "4vaOF^6h(,ME)m~RT\u0003=Wr\u0000OZ";
        objectArray[67] = "i\u000b!k\u001c\fk\u0015h\b\u0017\u0017t\u0010>v\u000eQ`";
        objectArray[68] = "gH|Rlo\u0012hw]} sf|Vyz\u0007";
        objectArray[69] = "=}14\u0007\u001d!g3h\u001d\t1dxy\u0019\u00017a\"4\u0014\u0018;!%c\u0006\u001c7bx\\\u001a\u0006&|";
        objectArray[70] = "\u0011\u00004peP\u001a\u000f%?\u0006]\u000f\t";
        objectArray[71] = "y!;A\u0001\u000be;9\u001d\u001b\u001fu8r\f\u001f\u0017s=(A\u0012\u000e\u007f}\u000e\u001a\u0000\u0016s!\u0014\u000e\u0010\u0015W\u0003\u0015";
        objectArray[72] = " SA2\t&<ICn\u00132,J\b\u007f\u0017:*OR2\u001a#&\u000fCj\u001e=;R\bn\u001e=+DT2>%*ORN\u001e=+DT.?";
        objectArray[73] = "8$\tFw\u0017$>\u000b\u001am\u00034=@\u000bi\u000b28\u001aFd\u0012>x\b\rd\u0016\"$\u000bFf\r:;\u000f\u0006aL\u001a9\n\u001di\u0007\u00149\u0003\u0005d\f3";
        objectArray[74] = "IN^F8f\tIK6\u0165[IN^F8f\tIK";
        objectArray[75] = "\u0013c\u0017Bg?P{W\r\u0019nCs5Ms\\Bc\u0012Q\u007fhT\u001fW\r%l]\u007f\u0003\u000bw=U\u001fTQg`\u001eu\u000e\rg9/";
        objectArray[76] = "\r_,BR6P\f`LEFJ\u000b5CQ\u0001Zb=LE\u007f\n\u000b0\u000f@64[lC@(D\u0006?\u000fN?4";
        objectArray[77] = "P\\$w^l\u0010\u0004%3'9\rG&jK\u000bY\u0003|7'l\u0007Y<t\u0017,_Xx\rK.\u0019\u0002xdFm\u001cKF";
        objectArray[78] = "\u0019D?l)Q\u001c\u001d;`$?J\u00172s ?\u0019E?r*\u000eO\u0016b(\"?\u0019J4k \u000f\u001f\u0000-n<?\u001a\u001b#uwU@G#,F";
        objectArray[79] = "`\b\"\tM\u0012fB;\fQ\"6U7+WX8^$/JN%XK\u0019D\u001faR7O\u0010E!8'\u0002R\u001bgQ*AWRY";
        objectArray[80] = "n\u0007F2g\f3H\u0012)o59VE&abn\u000f\u0018z\r\fgYX(4Q(\rC ";
        objectArray[81] = "\u001aH\u0012\u0013hbZ\u0010\u0013W\u00117GS\u0010\u000e}\u0005\u0013\u0017KP\u0011>XVIWx3\u001bS\u0000i} S\u0016N\u0000pcV_p\u0005c+\u0013\u0011\u0019\b .Z/@\u000es(S\u001f\u0000Vrl*";
        objectArray[82] = "\tfR{V-\u001d&\u0003*8v\u0005:[\u007fQz<4[oU\u001c[<V|[{\u0002m\\}8";
        objectArray[83] = "`03a\u0011T h2%h\n1:5w?]kjh\u001b\u0004\u0016)nor\tU,'";
        objectArray[84] = "2\u0012x\fRC7K|\u0000_-fJvr\u0007LuK+\u0018]\u0010u\u0012\u001a";
        objectArray[85] = "\u0019\u007f\u0013\u0014Dc\u001ak\u000e\u0005!9\\O\u0005\u0010K<Jnc@@1Ia\u0004\u0019\u0011;H\u0002";
        objectArray[86] = " ^$M\u0004(4\u000b+W4%3K\u0002NH0?G\u001c[]!=78][0:\u000e>DPw^";
        objectArray[87] = "(\u0011q2kX<Q c\u0005\u0017*Na6B\u0007C\u0013}2k\n$J,8ji(\u0011q2kX<Q c\u0005";
        objectArray[88] = "y9fV\u000fq\u007f9f\u0011a\u056d\u0014\"iY\u0013zj%,D\u0001";
        objectArray[89] = "=\u001br/\u0001>.Ck.q)=Il\u0001\u00165GLa2H{.A\"7\u0001E+RjrO,&\u0011o;q)5Y*u\u0018$v\\cK\u001d7>\u0019-\"\u0010t;P\u0013'\u0003<~\u001ez*@97 \u007f9\b|yIrz\r5G\u0019r\"\u001f& @#(\u001eE~Az%\u0012\"'\u0010p$q>=\u001a/q\nt(PvKK$9G\"!\u0011x9\u001e\u0013";
        objectArray[90] = "(sJ)L\u0006,+\u0017\u007f\u000bjv3Kr\u0010\u0003uI\\iLV+2\u0016|\u0006\u000f\u0011";
        objectArray[91] = "\u0004<FBnG\u0003>\u0019B\u0013C\r#\u001a@\u007fqYgE\u001b,&\tn\u001c\u0019bBPnG\u001d\u0013\u001c\u0001!\u001d\u0016yF]!D'";
        objectArray[92] = "q)L\u0000I*wcU\u0005U\u001a$cL\u0006tf2xC\u0016/s'$\u001d\u0013S%s~]yCh1 \u001b\u0010N+4i%\u0015]cq'L\u0018\u001ef8\u0019^\u0003\u0015&rb\u0014\u0016_\u007fH D\u0010Ay/y\u0015\u001a@\u001a$k\\@\u0011s)(Y\t/";
        objectArray[93] = "ID`U4u\u001f\u0010:\u0015^gGQ8\u0004\"\tID`U4u\u001f\u0010:\u0015^0JE-S'p[S0\u0003^`O\u0016e\u0007\"6\u001bL%m";
        objectArray[94] = "k|{\rVh|!j\u0014i\u03ca\f#8\r\u0012=f4e\u001c\u000b";
        objectArray[95] = "\u0001\\\u0002\u0000D\r\u0016\u0001\u0013\u0019{\u0191f\u0007D\u0017\u001c\u0007\u001cT\u0003\t\ng";
        objectArray[96] = "6-\u001fb5\u000e0-\u001f%[\u051a[6\u0010m)\u0005%1Up;";
        objectArray[97] = "]}l\u0007\u001fE\u000114\u0002o\u0014\u0019\f7\u0010oL\u0003(?\u001f\b\u0015R\">|";
        objectArray[98] = "Sl\n\u0012^bUl\nU0\u03ea>w\u0005\u001dBi@p@\u0000P";
        objectArray[99] = "\n4$O|sO=gA\u0003m\u000e\"\u001e\u0000b\u007fK7tLl\u007f\u0011^#\\i-\u001a4oRiwsc\u007fW;|\u0019/qWa\u0015";
        objectArray[100] = "-C*mC\t?H8>;\u00149_\b<_\u00069#k4QC=I':Q\u0019T";
        objectArray[101] = "+}Al\rtuu\u0015?R\fjs\u0006F\u000bphu\u000e\u0003[e-{\u0011{\u0005my(N\u0003";
        objectArray[102] = "J'\u0016=6L\b=\u0005?n*\u001c!\u0000\u0018)Q\u000f+\u0019\u001d3L\u000f\u0016\u001158G\t!\u0006Sm\u001a\u001a5\u001ackP\u00030\u0006S";
        objectArray[103] = "/\u0000B`/5+X\u001f6hY]}h\u0000Y\u0002\u0016\u0003\u00157/cz\u0007Mjy$";
        objectArray[104] = "ATbg\u0019>\u0010\u00014.bh\u0012\u001d&\u0017_o\u0015U3}\u0013a\u0015\u000fZ";
        objectArray[105] = "z:Ix\f^#:\u0012|}_~wO!\u0011m/0\u0013yE:zd\u0012~\u0017F,0H>}P\"1\u001ey\u0002\u0002\u007ftIF";
        objectArray[106] = "Af3UHdHa6\u0013,`K{QMA~K\\|KG\u001b\u001ffdCO|F7nB,|G9uISu@<3-";
        objectArray[107] = "Is=*\u0019`\u0014u=+\u001b\u0005\n\"?p\u0002y\u001d5\u000b|\u0005y\u0011)?jy<Ms;c\u0019hK!jky?\u001117 \u0013eM1n\u0011";
        objectArray[108] = "\f\u000btmzFPG,h\n\u0017Hp7{p\tTM-z\nOR^'um\u0016\u0003T&\u0016";
        objectArray[109] = "X$S\"\u0007\u0015\tq\u0005k|E\u000ff-?\fYf$\n;\u0012F\u0001}[1\u0013%";
        objectArray[110] = "/7}oosnr\"&V.-ga~*(+\n%.n?*:t{8vQ";
        objectArray[111] = "<\u00157.\u0018E|M6ja\u001bm\u001f186L7OmT\r\u0007uKk=\u0000Dp\u0002";
        objectArray[112] = "#\u001d,\u001b5%h\u0012qN5Fu\u001c0{9 v\u001c6L.}Vq6\u001a5\"j\n%B,#\u001a";
        objectArray[113] = "yhn9hL;r};0*/nx\tcL!g`>DM&\u007f^:lF-yi-\n\u0013pj}1:\u0015:sx-\n";
        objectArray[114] = "g\u001f<6H1'G=r1d:\u0004>+]Vn@dt110\u001a$5\u0001qh\u001b`L\u0001f5\u0002'|A>4F^";
        objectArray[115] = "g VAPJ7sS\u001e+\u0293\u0007.JDNI9qM@\u0012+";
        objectArray[116] = "5mR&\u001c81eV:&/9g\u0012&a?P2\u0002*O;<\u007fR1\u001aQ5mR&\u001c81eV:&";
        objectArray[117] = "\u0012\u0001\u000eo\u0002)NMVjrv@Aws\u001bu@Q3+N$VM\u0003w\u0002|S=";
        objectArray[118] = "%\u000eQ\u0005\u0005\u00156VH\u0004u\u00042ZQ\u0007u\u0011%ZJ\u0005L\u0017<Q\raO\u000f!R\u0001\u000b\u0015S!\u000b0";
        objectArray[119] = "X96v\u0010<\u001b!v9n\u007f\t9\u0011m\ny\tEre\u0004<\r/>k\u0004fd\u007f.z\t5\u000e%rzP\u0004";
        objectArray[120] = "}?2EtQ{?2\u0002\u001aQ\u0010&f\u0005*^o/sFx8r!<\n|G{4\u007fX\u001a";
        objectArray[121] = "G\u001f?^'AB\u00194QL\u0015G\u001a\u000f\u0005-\u0016\u0013\u001feI#\u0016Iv6Y%\u0012H\u0011o\b/\u0013+";
        objectArray[122] = "h.H6\u000f]4b\u00103\u007f\f,T\u00181\u001f\u0000-\u0012L,\u0016\u00034u\u0015}\u001c\u0002W";
        objectArray[123] = "\u0014t51%C]i-g\u0014Y\tp-?xkX5re/<Ym'`}V\u0015c':\u0014";
        objectArray[124] = "LEJ#L\u0001K\u0006Kxs\u0003\u0016\u0015O-$TII\u0013A\u0002R\u000f\tB \b\u0015\r\u0003";
        objectArray[125] = "\u0011IF'\u00142\u001b\t\u0007*o\u0574cD_y\u0015tS\u0004\u0007xQ\r";
        objectArray[126] = "5W]9hE~X\u0000lh&cVAYd@`VGns\u001c@;\u0004=kXcU\u0001doTn;";
        objectArray[127] = "9\u000b\u001a\u0003b\u0018?ZGW\u000fD0L@\bcva\u0000\u001a^1!9S\u001c\nr@>QC\n\u000f";
        objectArray[128] = "\u0015\u0017Cy8VB]\u0014 DS\u0013\u0011sw>B\u0013\u0017iBDU\u0011P\u0010p8\u0003E\nP\u001a";
        objectArray[129] = ":Ita[Ss\u000fl5W,/rc3\b\u0014i\u000e5gRT\u0003\u001bea\rF\u007fM1;M,";
        objectArray[130] = "?\u0014g3'z?\\8cHh7\r=r0}7\t=b9\u00145U*w5q1Z`iHo7^g33%\"\u0014>\t0%<\u001a&l4*v\u0004[";
        objectArray[131] = "ZbA\"SSP%C(:WF!Y4Ve\u0017g\u0004k\u00012[%A:\u000bM\u00128Yl:";
        objectArray[132] = "\u0002B0\u0004k<\u0004H-\u0015\u0013\u0176mL/\u0000izSJ%\u001dx";
        objectArray[133] = "\u000fG\bL'iDHU\u0019'\nXL\u000e\n=\n\u000f@\u0002\u0018$lMZ\u0011\u001a|\n";
        objectArray[134] = "D\u0010lD\u0018\u0015M\u0017i\u0002|\u0005N\r\fU\u0018\u0017Nq*\r\r\u0014^\u0014.\u0002G\n#";
        objectArray[135] = "?J\u0010\".\t;EZ<S'\u00162'\\+]6\u0005\u001c9/R|\u001b";
        objectArray[136] = "l\u0006t\u007fB\u0001)\u000f7q=\u0006n!+uA\u0016\u0015U/dS\u0004r\f~nRg";
        objectArray[137] = "\t\tJ2{'\u001aQS3\u000b1\u0015^+lj\"\u0014\u0003A66\"M2";
        objectArray[138] = "[J\bO<Y\u0018RH\u0000B\u000e\nJ/T&\u001c\n6L\\(Y\u000e\\\u0000R(\u0003g";
        objectArray[139] = "T.S\u0014A4GvJ\u00151#T|M4P)C\u0015\u0002\u0017S5W%BORq.%U\u0012K6\u001ee\r\u0013\u000fOUo\bL\u000b4\u001fzB\u00151uOkUA[/\u0013k\fp";
        objectArray[140] = "\u001eb5\u0011c\u0013\u001dv(\u0000\u0006GMc\u0003\u0015cE v*A>B\\ ~\u001b~(";
        objectArray[141] = "i!>dP_nb??o]3q;j8\nl,`\u0006\u0014\r=u-h\u0011_\"{";
        objectArray[142] = "\u0007\u0010\u0019/[!EK\u000b} \u03d77\u001c\u0015.Z9\u0007\\M/\u001e@\u0006A\u0013%J,K\u0011\bp ";
        objectArray[143] = "*\u0010\r\u000f^q,\u0010\rH0\u0486G\u000b\u0002\u0000Bz9\fG\u001dP";
        objectArray[144] = "E\u001d4y Z@\u001b?vK\u0006U\u0019~v7\u0000St:&s\u0017RDks%^)";
        objectArray[145] = "\nc\u001d(\u001cs\u000fx\u00142#n\\c\u0011(O\\\u000e$H\u007f\u0012\u000b\u0001x\u00135Z;A \u0012q#";
        objectArray[146] = "|Aj.\u0019>h\u0014e4)3oTS)O0oRd>)&9Im4R5aPlD";
        objectArray[147] = "=\u0015\u000f2\u000bl;\u0015\u000fue`P\u000e\u0000=\u0017g.\tE \u0005";
        objectArray[148] = "T8K%\u0000a\u00111\b+\u007fjK.\u000b&$jQR\u000fj\u0019\u007f\u0014nN/F6-";
        objectArray[149] = "t\n\u001d\u0018^\u0013j\u0001E\u00027Y\u0016\n\u0015\\\u000f\u001fj\\A\u0006Ou\u007f\fGY]\t)X\u001d\u00197";
        objectArray[150] = "\u0007y;x;\u0016G!:<BCZb9e.q\u000e&c3B\u0016P|#{rV\b}g\u0002";
        objectArray[151] = "\u000e\u001e$\u0012\u000f0NF%Vvn_\u0014\"\u0004!9\u0005D|h\u001arG@x\u0001\u00171B\t";
        objectArray[152] = "y]4^^\u0014j\u0005-_.\u0017y\u00017WE\u0013_\u0001\u000eQT\u0002n\u0000U\nI\ry\u001feJ\u0011\f=fl\u000b\u001e\u0016f\u001dn\\H\u001ehf";
        objectArray[153] = "'\u0003O/+\u0007!\u0003OhE\u01f4J\u0018@ 7\f4\u001f\u0005=%";
        objectArray[154] = "\fi\u0012qGP\ni\u00126)\u04eaar\u001d~[[\u001fuXcI";
        objectArray[155] = "\u001c}J%$IBu\u001ev{1^\u007f\u001c.&1\u0014y\u0014#!]Y)\u000fvK\u0000Hu\u001c 'M\u0018nIJrXC(\u0011,1\u000fTm\tJ";
        objectArray[156] = "\u0004~\u001f/1k\u0007j\u0002>T?W\u007f7%/P\nd\r8-`J<\f|T";
        objectArray[157] = "iiPt\u0010\b7a\u0004'Op,z\u0006}\u0004\u00149|\u0002\u001bN\u001d1i\u0005w\u0003M*<o*\u0012\u00119j\u0003gB\nl\u0000Vr\u0019L4f\u0015%\u000e\t,\u0000";
        objectArray[158] = "ts9Pt)v$oXzR##dM}\u0005ty5\u0012\u0011c #`C}.p85";
        objectArray[159] = "\u001e9\u0017v E\u0019z\u0016-\u001fGDi\u0012xH\u0010\u001a;M\u0014&\u0011Ot\u000b-zD\u001fc\u0018";
        objectArray[160] = "a\\+.\u0002/eT/28(`U\u007f?f/`O{C\t+e[|/D{~\u000e\u0016";
        objectArray[161] = "\u0014\u0013\nQ.\nJ\u001b^\u0002qrU\u0007N^\u0004\u001bQ\u0000TNAKDEZQ9\u0015L\u0011\t\u000eA";
        objectArray[162] = "x\u007f3Xpo$*cOcV$*%Hj:\u0016~h\u00144fA9)\u0019a<0,hBkV";
        objectArray[163] = "z3.FFRxdxNH)-cs[O~z9\"\u0005#\u0018.cwUOU~x\"";
        objectArray[164] = "Cn\u007f\rBe\b-~t\u0006gNH{\u001b\u0012n_x\u001cM\u001cc\\w{\u0014Mi]\u0014&\u0015\u0003m\u0003~|I\u000342";
        objectArray[165] = "\u0006\n\u0007yC~\u0000\n\u0007>-\u03a1k\u001fO\u007f\u0011z\b\u000fWcW";
        objectArray[166] = "\u0005eznY\u001c\u0002&{5f\u001e_5\u007f`1I\u0001b'\f]\fR?$tX\u0017[%";
        objectArray[167] = "\u001aU`\tX\u000f\u001f\u0007\u007f\u0007*\u0004\f\u0017o\u0007F6ZR1X\u0017a\u001a\u00115\\\u0010\u001aP\u0004\u007f\u0005*";
        objectArray[168] = "\u000f\u0010\u000f\u00194$\t\u0010\u000f^Z\u046eb\f_X\")\u001d\u0005X]d";
        objectArray[169] = "saygL>)na!UQ/ck\u001bA#33%rL`6z\u001bw_(s4rz\u001c-:\nwiThtcz*Q!J";
        objectArray[170] = "\u0011ki:\n6\u0012\u007ft+obBjU6\n`Imx0\t\r\u0010*$,\u001f=Lf|)o";
        objectArray[171] = "<gd\u0007\u0002\u00100m:\fiI&pU\u0002\rU-\fp\u0011S\u0014zw:\u0004\u0019M@";
        objectArray[172] = "\u000f\u0016=]C&X\\j\u0004?\u0427d\u0007,U\\0\u000ePf\u0002\u0005";
        objectArray[173] = "p\u0006e$U|<\u001blx9ma\u0005R\"_S\f\u0002my\u00058wHx3\\\u0002";
        objectArray[174] = ">Y\"H\u000fJ,R0\u001bwW*E\u001d\u001d\u00068zX4H\u001eR6V4\u0012w";
        objectArray[175] = "\u0014Q\u0007\u0006&W\u0012Q\u0007AH\u043ayS\\C:A\u001f\u0016U\u00004>";
        objectArray[176] = "\u0001@x7b9\u0007@xp\f\u03f6lU010=\u000fE(-v";
        objectArray[177] = "Uh\r4k'Sb\u0010%\u0013R:iM>a{Dn\b#s";
        objectArray[178] = "\u007f\u0004xZ\u0010\u0011jE#Pz\u0005l\b)Q\u00167>Mp\u000bD`1\u0013+L\u0003PqK*\bz";
        objectArray[179] = "\u0001\u001cQ=.g\u0007\u001cQz@\u04f2l^Y8)s\u0006\u0004\u0011'8>";
        objectArray[180] = "\bF\u0006goS\fILy\u0012i06+T\u0012NA\u0006\tdwJNL\u0017";
        objectArray[181] = "<e\u0013m-5o\"\r{M 2$ c<789\u0019v6\u00018\"$g712\"\u007fc\"rg2\u00035v('X\u0013c})4e\u0016ev&_";
        objectArray[182] = "|\u0017%co\u0014x\u0018o}\u0012\u001eiZ\u000eRXq\u007f\\n!(\n5I$x\u0012";
        objectArray[183] = "-z?\u007f&R+z?8H\u0239@8`96[.|bl/W@";
        objectArray[184] = "\u0005\u001eL\b6\u001b\u0000\u0005E\u0012\t\r_\u000fD\u0003^X\u000f^\u001comX\u0004\u000eMVk\tYZ";
        objectArray[185] = "J&\u000e\"\u000fFO=\u000780[\u001c&\u0002\"\\iKaY|\u0000>\u001d(\u001b|\u000eW\u0010k\u001e50";
        objectArray[186] = "\u000bQ^\u001aa:K\u0011\u0000\u001aj^m-k\"@^\u000bQ^\u001aa:K\u0011\u0000\u001aj";
        objectArray[187] = "QK%G6S\t\u00168\f0o\u0007K92f\u0013\u0012G5,s\u0006\u0003EENfP\u0007I=\u0010n\u0004T\u0016E";
        objectArray[188] = "3!/Z]d53j\u0004ez>NlZ\u0004}j\"k\u0019\u0005&";
        objectArray[189] = "hfF\u001ecKn,_\u001b\u007f{>;S)b\u001d-\u0016B\u0006j\u001b-VC\u0015|Bo?NVy\u000bQ";
        Object[] objectArray2 = objectArray;
        objectArray[190] = "ML/CXJ\u0015\u00112\b^v\u001bL3<\u001b\u001f\fA.\u0018\u001avM\u001e-\u0013\rG\u001bMpI\u0005v";
    }

    private static Class calcClass_709(long l, long l2) {
        Class<?> clazz = null;
        int n = WaypointUtil2.calcInt_973(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WaypointUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2127(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2128(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2129(long l, long l2) {
        int n = WaypointUtil2.calcInt_973(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WaypointUtil2.calcClass_709(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WaypointUtil2.calcClass_709(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WaypointUtil2.calcField_2127(clazz3, string2, clazz2)) != null) {
                    WaypointUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WaypointUtil2.calcField_2128(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WaypointUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WaypointUtil2.calcClass_709(559442392226335L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2127(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2128(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2129(long l, long l2) {
        int n = WaypointUtil2.calcInt_973(l, l2);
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
                clazz3 = WaypointUtil2.calcClass_709(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WaypointUtil2.calcClass_709(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WaypointUtil2.calcMethod_2127(clazz, string, clazz2, n2, classArray2)) != null) {
                        WaypointUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WaypointUtil2.calcClass_709(559442392226335L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WaypointUtil2.calcMethod_2128(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WaypointUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WaypointUtil2.calcClass_709(559442392226335L, 0L);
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

    private static MethodHandle calcMethodHandle_709(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'y' || c == 'K' || c == '\u00cf' || c == 'x') {
                field = WaypointUtil2.calcField_2129(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'K' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cf' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WaypointUtil2.calcMethod_2129(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_977(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WaypointUtil2.calcMethodHandle_709(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1108(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WaypointUtil2.class, "calcObject_976", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WaypointUtil2.class, "calcInt_972", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(WaypointUtil2.class, "calcObject_977", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

