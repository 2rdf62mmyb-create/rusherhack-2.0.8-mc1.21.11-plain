/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import java.awt.Color;
import java.io.File;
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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.resources.ResourceKey;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.FileWriterUtil;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.Vec3ResourceKeyData;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ServerboundMovePlayerPacketUtil2
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private static final File CONST_999;
    private final ColorSetting colorSetting;
    private final NumberSetting<Integer> numberSetting;
    private final NumberSetting<Float> numberSetting_1;
    private final List<Vec3ResourceKeyData> list;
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
    private void setEventUpdate(EventUpdate object) {
        block6: {
            Object object2;
            int n;
            block5: {
                long l = longValue ^ 0x7E99484920B4L;
                String string = Search.getString();
                ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil2 = object3;
                Object object3 = object;
                Object object4 = object = serverboundMovePlayerPacketUtil2;
                NumberSetting<Integer> numberSetting = ((ServerboundMovePlayerPacketUtil2)object4).numberSetting;
                Integer n2 = (Integer)((Setting)numberSetting).getValue();
                n = n2;
                if (string == null) break block5;
                if (n == 0) {
                    return;
                }
                Object object5 = object;
                object2 = ((ServerboundMovePlayerPacketUtil2)object5).list;
                if (string == null) break block6;
                List<Vec3ResourceKeyData> list = object2;
                n = list.size();
            }
            Object object6 = object;
            NumberSetting<Integer> numberSetting = ((ServerboundMovePlayerPacketUtil2)object6).numberSetting;
            Integer n3 = (Integer)((Setting)numberSetting).getValue();
            if (n > n3) {
                Object object7 = object;
                int n4 = 3 >> 2;
                List<Vec3ResourceKeyData> list = ((ServerboundMovePlayerPacketUtil2)object7).list;
                object2 = list.remove(n4);
            }
        }
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        block3: {
            int n;
            long l = longValue ^ 0x256644CE9137L;
            ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil2 = object2;
            Object object2 = object;
            object = serverboundMovePlayerPacketUtil2;
            Object object3 = object2;
            IRenderer3D iRenderer3D = ((EventRender3D)object3).getRenderer();
            String string = Search.getString();
            Object object4 = object2;
            PoseStack class_45872 = ((EventRender3D)object4).getMatrixStack();
            IRenderer3D iRenderer3D2 = iRenderer3D;
            iRenderer3D2.begin(class_45872);
            Object object5 = object;
            NumberSetting<Float> numberSetting = ((ServerboundMovePlayerPacketUtil2)object5).numberSetting_1;
            Float f = (Float)((Setting)numberSetting).getValue();
            float f2 = f.floatValue();
            IRenderer3D iRenderer3D3 = iRenderer3D2;
            iRenderer3D3.setLineWidth(f2);
            String string2 = string;
            int n2 = n = 2 & 5;
            while (true) {
                block4: {
                    Object object6;
                    block6: {
                        ResourceKey class_53212;
                        block5: {
                            Object object7 = object;
                            List<Vec3ResourceKeyData> list = ((ServerboundMovePlayerPacketUtil2)object7).list;
                            if (n2 >= list.size() - (3 & 5)) break;
                            if (string2 == null) break block3;
                            Object object8 = object;
                            NumberSetting<Integer> numberSetting2 = ((ServerboundMovePlayerPacketUtil2)object8).numberSetting;
                            Integer n3 = (Integer)((Setting)numberSetting2).getValue();
                            if (n >= n3 && string2 != null) break block4;
                            Object object9 = object;
                            int n4 = n;
                            List<Vec3ResourceKeyData> list2 = ((ServerboundMovePlayerPacketUtil2)object9).list;
                            Vec3ResourceKeyData vec3ResourceKeyData = list2.get(n4);
                            object6 = vec3ResourceKeyData.ResourceKey;
                            Minecraft class_3102 = Globals.Minecraft;
                            LocalPlayer class_7462 = class_3102.player;
                            Level class_19372 = ((Entity)class_7462).method_73183();
                            class_53212 = class_19372.method_27983();
                            if (string2 == null) break block5;
                            if (object6 != class_53212) break block4;
                            Object object10 = object;
                            int n5 = n + (5 >> 2);
                            List<Vec3ResourceKeyData> list3 = ((ServerboundMovePlayerPacketUtil2)object10).list;
                            Vec3ResourceKeyData vec3ResourceKeyData2 = list3.get(n5);
                            object6 = vec3ResourceKeyData2.ResourceKey;
                            if (string2 == null) break block6;
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                            Level class_19373 = ((Entity)ChatTypeDecoration).method_73183();
                            class_53212 = class_19373.method_27983();
                        }
                        if (object6 != class_53212 && string2 != null) break block4;
                        Object object11 = object;
                        int n6 = n;
                        List<Vec3ResourceKeyData> list = ((ServerboundMovePlayerPacketUtil2)object11).list;
                        object6 = list.get(n6);
                    }
                    Vec3ResourceKeyData vec3ResourceKeyData = (Vec3ResourceKeyData)object6;
                    Vec3 VanillaChestLoot = vec3ResourceKeyData.Vec3;
                    Object object12 = object;
                    int n7 = n + (2 ^ 3);
                    List<Vec3ResourceKeyData> list = ((ServerboundMovePlayerPacketUtil2)object12).list;
                    Vec3ResourceKeyData vec3ResourceKeyData3 = list.get(n7);
                    Vec3 PlayerWallHeadBlock = vec3ResourceKeyData3.Vec3;
                    Object object13 = object;
                    ColorSetting colorSetting = ((ServerboundMovePlayerPacketUtil2)object13).colorSetting;
                    int n8 = colorSetting.getValueRGB();
                    Vec3 VanillaEntityLoot = PlayerWallHeadBlock;
                    Vec3 PlayerHeadBlock = VanillaChestLoot;
                    IRenderer3D iRenderer3D4 = iRenderer3D;
                    iRenderer3D4.drawLine(PlayerHeadBlock, VanillaEntityLoot, n8);
                }
                n2 = ++n;
            }
            IRenderer3D iRenderer3D5 = iRenderer3D;
            iRenderer3D5.end();
        }
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send eventPacket$Send) {
        double d;
        double d2;
        double d3;
        ISerializable<JsonElement> iSerializable;
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil2;
        String string;
        block7: {
            block9: {
                Packet<?> class_25962;
                block8: {
                    boolean bl;
                    Packet<?> class_25963;
                    block5: {
                        block6: {
                            long l = longValue ^ 0x456AF6AB5B51L;
                            string = Search.getString();
                            ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil22 = serverboundMovePlayerPacketUtil2 = iSerializable;
                            BooleanSetting booleanSetting = serverboundMovePlayerPacketUtil22.booleanSetting;
                            Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                            if (!bl2.booleanValue()) {
                                return;
                            }
                            EventPacket$Send eventPacket$Send2 = eventPacket$Send;
                            class_25963 = ((EventPacket)eventPacket$Send2).getPacket();
                            bl = class_25963 instanceof ServerboundMovePlayerPacket;
                            if (string == null) break block5;
                            if (!bl) break block6;
                            iSerializable = (ServerboundMovePlayerPacket)class_25963;
                            ServerboundMovePlayerPacket class_28282 = iSerializable;
                            bl = class_28282.method_36171();
                            if (string == null) break block5;
                            if (!bl) break block6;
                            Minecraft class_3102 = Globals.Minecraft;
                            LocalPlayer class_7462 = class_3102.player;
                            double d4 = ((Entity)class_7462).method_23317();
                            ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil23 = iSerializable;
                            d3 = ((ServerboundMovePlayerPacket)serverboundMovePlayerPacketUtil23).method_12269(d4);
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                            double d5 = ((Entity)ChatTypeDecoration).method_23318();
                            ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil24 = serverboundMovePlayerPacketUtil23;
                            d2 = ((ServerboundMovePlayerPacket)serverboundMovePlayerPacketUtil24).method_12268(d5);
                            Minecraft SaveAllCommand = Globals.Minecraft;
                            LocalPlayer class_7464 = SaveAllCommand.player;
                            double d6 = ((Entity)class_7464).method_23321();
                            ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil25 = serverboundMovePlayerPacketUtil23;
                            d = ((ServerboundMovePlayerPacket)serverboundMovePlayerPacketUtil25).method_12274(d6);
                            if (string != null) break block7;
                        }
                        EventPacket$Send eventPacket$Send3 = eventPacket$Send;
                        class_25962 = class_25963 = ((EventPacket)eventPacket$Send3).getPacket();
                        if (string == null) break block8;
                        bl = class_25962 instanceof ServerboundMoveVehiclePacket;
                    }
                    if (!bl) break block9;
                    class_25962 = class_25963;
                }
                ServerboundMoveVehiclePacket class_28332 = (ServerboundMoveVehiclePacket)class_25962;
                Vec3 VanillaChestLoot = class_28332.position();
                d3 = VanillaChestLoot.x;
                ServerboundMoveVehiclePacket class_28333 = class_28332;
                Vec3 PlayerWallHeadBlock = class_28333.position();
                d2 = PlayerWallHeadBlock.y;
                ServerboundMoveVehiclePacket class_28334 = class_28332;
                Vec3 VanillaEntityLoot = class_28334.position();
                d = VanillaEntityLoot.z;
                if (string != null) break block7;
            }
            return;
        }
        Minecraft class_3105 = Globals.Minecraft;
        LocalPlayer class_7465 = class_3105.player;
        Level class_19372 = ((Entity)class_7465).method_73183();
        iSerializable = new Vec3ResourceKeyData((ResourceKey<Level>)class_19372.method_27983(), new Vec3(d3, d2, d));
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil26 = serverboundMovePlayerPacketUtil2;
        ISerializable<JsonElement> iSerializable2 = iSerializable;
        List<Vec3ResourceKeyData> list = serverboundMovePlayerPacketUtil26.list;
        boolean bl = list.contains(iSerializable2);
        if (string != null && !bl) {
            ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil27 = serverboundMovePlayerPacketUtil2;
            ISerializable<JsonElement> iSerializable3 = iSerializable;
            List<Vec3ResourceKeyData> list2 = serverboundMovePlayerPacketUtil27.list;
            bl = list2.add((Vec3ResourceKeyData)iSerializable3);
        }
    }

    public ModuleCommand getModuleCommand() {
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil2 = this;
        return new FileWriterUtil(serverboundMovePlayerPacketUtil2, serverboundMovePlayerPacketUtil2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ServerboundMovePlayerPacketUtil2.longValue = VectorUtil.calcUtil3_2(6858670841489099212L, -2839909914029434962L, MethodHandles.lookup().lookupClass()).calcLong_10(179489876391204L);
                        var20 = ServerboundMovePlayerPacketUtil2.longValue ^ 82628577076091L;
                        ServerboundMovePlayerPacketUtil2.listOfObject = new Object[96];
                        ServerboundMovePlayerPacketUtil2.listOfString_2 = new String[96];
                        ServerboundMovePlayerPacketUtil2.doVoid_345();
                        ServerboundMovePlayerPacketUtil2.map = new HashMap<K, V>(13);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[7];
                        var16_4 = 0;
                        var15_5 = "\nH \u0016\u00f5\u00b5\u0016\u00f45n\u00d5\u009a\u009fG\u00ab$\u001aK\u0012O\u00ea\u0018L\u00a9\u00aa!\u00dc+\u00ad&]\u0006\u0010\u00e9\u00e7\u00be\u00db\u00d7\u00de\u00107\u00ca\u0090\\\u0087\u00c7\b\u00a4\u0000 \u009c\u00e60\u00db4(\u00a8\b\u008b\u00a6\u00f8Z\u00ba_\u00ce2\u00f2\u008c\u00d0\u00bd-\u00f2\u00e4\u00eb\u008bn\u009bh\u00c6\u008e;n\u0010\u00ca\u00d1W)\u0082\u00aeju\u00e1\u00b0\u009e\u00140\u000b\u00bf\u0084\u0010\u00b9&w%\u008c/\u00fd\u00d7\u00cd\u0014\u00d1\u00c8\u000f\u008e\u0092\u0093";
                        var17_6 = "\nH \u0016\u00f5\u00b5\u0016\u00f45n\u00d5\u009a\u009fG\u00ab$\u001aK\u0012O\u00ea\u0018L\u00a9\u00aa!\u00dc+\u00ad&]\u0006\u0010\u00e9\u00e7\u00be\u00db\u00d7\u00de\u00107\u00ca\u0090\\\u0087\u00c7\b\u00a4\u0000 \u009c\u00e60\u00db4(\u00a8\b\u008b\u00a6\u00f8Z\u00ba_\u00ce2\u00f2\u008c\u00d0\u00bd-\u00f2\u00e4\u00eb\u008bn\u009bh\u00c6\u008e;n\u0010\u00ca\u00d1W)\u0082\u00aeju\u00e1\u00b0\u009e\u00140\u000b\u00bf\u0084\u0010\u00b9&w%\u008c/\u00fd\u00d7\u00cd\u0014\u00d1\u00c8\u000f\u008e\u0092\u0093".length();
                        var14_7 = 32;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ServerboundMovePlayerPacketUtil2.calcString_213(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0014\u00ca\u008a\u00ba\u00c8\u00c3@\u0017\u00b2u\u00ac\u00a7\u00e8\u00d3\u00a4\u0000\u00dd?7\u008fS,\u001d{\u00a4vbt \u0012v\u009d\u00a0\u00ea\u001a\u0084v\u0087\u00d7\n\u0010\u00c3\u00ed\u00b2$j7\u00c0\u0099\u008f\u0094\u00be2\u0097\u00ac\u00a5w";
                            var17_6 = "\u0014\u00ca\u008a\u00ba\u00c8\u00c3@\u0017\u00b2u\u00ac\u00a7\u00e8\u00d3\u00a4\u0000\u00dd?7\u008fS,\u001d{\u00a4vbt \u0012v\u009d\u00a0\u00ea\u001a\u0084v\u0087\u00d7\n\u0010\u00c3\u00ed\u00b2$j7\u00c0\u0099\u008f\u0094\u00be2\u0097\u00ac\u00a5w".length();
                            var14_7 = 40;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ServerboundMovePlayerPacketUtil2.calcString_213(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                ServerboundMovePlayerPacketUtil2.listOfString = var18_3;
                ServerboundMovePlayerPacketUtil2.listOfString_1 = new String[7];
                ServerboundMovePlayerPacketUtil2.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "\u009f\u00eert7Ok\u00ef\u0086\u00d4\u00c4\u000bJ\u00e6\u00186";
                var5_15 = "\u009f\u00eert7Ok\u00ef\u0086\u00d4\u00c4\u000bJ\u00e6\u00186".length();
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
        ServerboundMovePlayerPacketUtil2.listOfLong = var6_12;
        ServerboundMovePlayerPacketUtil2.listOfInteger = new Integer[2];
        3011846524099761285L ^ var20;
        var23_20 = "breadcrumbs";
        var22_21 = Configuration.CONFIG_DIRECTORY;
        var26_22 = var22_21.resolve(var23_20);
        ServerboundMovePlayerPacketUtil2.CONST_999 = var26_22.toFile();
        ServerboundMovePlayerPacketUtil2.listOfString[3] = "KpX\u00e6w\u00ff\u00b1d";
        ServerboundMovePlayerPacketUtil2.listOfString[4] = "0oN\u00f54H\u00e9\u00f9";
        ServerboundMovePlayerPacketUtil2.listOfString_2[2] = "java/lang/Void";
        ServerboundMovePlayerPacketUtil2.listOfString_2[6] = "java/lang/Float";
        ServerboundMovePlayerPacketUtil2.listOfString_2[8] = "java/lang/Integer";
        ServerboundMovePlayerPacketUtil2.listOfString_2[10] = "java/lang/Boolean";
        ServerboundMovePlayerPacketUtil2.listOfString_2[23] = "java/lang/Double";
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x21C5C06DA245L;
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil2 = this;
        List<Vec3ResourceKeyData> list = serverboundMovePlayerPacketUtil2.list;
        list.clear();
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        long l = longValue ^ 0x240733BC2C97L;
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil2 = object2;
        Object object2 = object;
        Object object3 = object = serverboundMovePlayerPacketUtil2;
        List<Vec3ResourceKeyData> list = ((ServerboundMovePlayerPacketUtil2)object3).list;
        list.clear();
    }

    public ServerboundMovePlayerPacketUtil2() {
        long l = longValue ^ 0xA2AFAE35FADL;
        long cfr_ignored_0 = 0x26DD833D1A9EC894L ^ l;
        long cfr_ignored_1 = 0x7E4A2BD8F79A22DCL ^ l;
        super("BreadCrumbs", "Draws a line behind you", ModuleCategory.RENDER);
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil2 = this;
        long cfr_ignored_2 = 0x4F23286B2D5C7F16L ^ l;
        this.booleanSetting = new BooleanSetting("Active", (3 & 5) != 0);
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil22 = this;
        long cfr_ignored_3 = 0x4DD275888EB07347L ^ l;
        serverboundMovePlayerPacketUtil2.numberSetting_1 = new NumberSetting<Float>("Width", Float.valueOf(1.0f), Float.valueOf(0.1f), Float.valueOf(5.0f));
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil23 = this;
        long cfr_ignored_4 = 0x7CA22CD82B225E33L ^ l;
        long cfr_ignored_5 = 0x4E9B4251CF4FF046L ^ l;
        long cfr_ignored_6 = 0x4FBEB7B69120446BL ^ l;
        this.numberSetting = new NumberSetting<Integer>("Limit", 500, 3 >> 2, 5000);
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil24 = this;
        long cfr_ignored_7 = 0x3BB79488E6B1940L ^ l;
        this.colorSetting = new ColorSetting("Color", Color.CYAN);
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil25 = this;
        this.list = new ArrayList<Vec3ResourceKeyData>();
        Setting[] settingArray = new Setting[4];
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil26 = this;
        settingArray[5 >> 3] = serverboundMovePlayerPacketUtil26.booleanSetting;
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil27 = this;
        settingArray[3 & 5] = serverboundMovePlayerPacketUtil27.numberSetting_1;
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil28 = this;
        settingArray[2] = serverboundMovePlayerPacketUtil28.numberSetting;
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil29 = this;
        settingArray[3] = serverboundMovePlayerPacketUtil29.colorSetting;
        Setting[] settingArray2 = settingArray;
        ServerboundMovePlayerPacketUtil2 serverboundMovePlayerPacketUtil210 = this;
        ((Module)serverboundMovePlayerPacketUtil210).registerSettings(settingArray2);
    }

    private static IdentifierException calcclass_151_161(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_213(byte[] byArray) {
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

    private static String calcString_214(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2FEC;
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
            ServerboundMovePlayerPacketUtil2.listOfString_1[n2] = ServerboundMovePlayerPacketUtil2.calcString_213(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_382(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ServerboundMovePlayerPacketUtil2.calcString_214(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_404(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_356(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x44D6;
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
            ServerboundMovePlayerPacketUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_357(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ServerboundMovePlayerPacketUtil2.calcInt_356(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_405(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_358(long l, long l2) {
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
            case 0 -> 33;
            case 1 -> 10;
            case 2 -> 50;
            case 3 -> 0;
            case 4 -> 41;
            case 5 -> 5;
            case 6 -> 9;
            case 7 -> 24;
            case 8 -> 37;
            case 9 -> 1;
            case 10 -> 39;
            case 11 -> 20;
            case 12 -> 54;
            case 13 -> 45;
            case 14 -> 22;
            case 15 -> 26;
            case 16 -> 63;
            case 17 -> 61;
            case 18 -> 14;
            case 19 -> 15;
            case 20 -> 56;
            case 21 -> 18;
            case 22 -> 47;
            case 23 -> 25;
            case 24 -> 3;
            case 25 -> 19;
            case 26 -> 35;
            case 27 -> 60;
            case 28 -> 23;
            case 29 -> 58;
            case 30 -> 40;
            case 31 -> 46;
            case 32 -> 8;
            case 33 -> 16;
            case 34 -> 48;
            case 35 -> 43;
            case 36 -> 12;
            case 37 -> 52;
            case 38 -> 62;
            case 39 -> 34;
            case 40 -> 57;
            case 41 -> 7;
            case 42 -> 17;
            case 43 -> 28;
            case 44 -> 21;
            case 45 -> 31;
            case 46 -> 6;
            case 47 -> 29;
            case 48 -> 30;
            case 49 -> 4;
            case 50 -> 59;
            case 51 -> 27;
            case 52 -> 2;
            case 53 -> 13;
            case 54 -> 51;
            case 55 -> 55;
            case 56 -> 53;
            case 57 -> 44;
            case 58 -> 32;
            case 59 -> 36;
            case 60 -> 11;
            case 61 -> 42;
            case 62 -> 49;
            default -> 38;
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
        ServerboundMovePlayerPacketUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_345() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0000\u0013bq?\u000f\u001c\t`-%\u001b\f\n+<!\u0013\n\u000fqq$\u0017\u001f\r+)";
        objectArray[1] = "\u00182IDU\u0018\u0006:S\u000b7\u0004\u0001'";
        objectArray[2] = Void.TYPE;
        ServerboundMovePlayerPacketUtil2.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u0002[mVew\u001fN5t$z\u0007H";
        objectArray[4] = "Y_O\n[lEEMVAxUF\u0006GEpSC\\\nHi_\u0003NAHmC_M\nDvRXDA\u0007TYI]HLZWYMCFkO";
        objectArray[5] = "1\u00123\u001a6Q:\u001d\"U^Q4\u00121";
        objectArray[6] = Float.TYPE;
        ServerboundMovePlayerPacketUtil2.listOfString_2[6] = "java/lang/Float";
        objectArray[7] = "#9eZ&@(6t\u0015AB==t^z";
        objectArray[8] = Integer.TYPE;
        ServerboundMovePlayerPacketUtil2.listOfString_2[8] = "java/lang/Integer";
        objectArray[9] = "NwE'OGExTh#DKzV'\u000f";
        objectArray[10] = Boolean.TYPE;
        ServerboundMovePlayerPacketUtil2.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "AC\f\u0017h4]Y\u000eKr MZEZv(K_\u001f\u0017{1G\u001f\u0018\\n5G_\f\u0017Y.B^\u0019j\u007f5ZX\u0005^";
        objectArray[12] = "55M-*t)/Oq0`9,\u0004`7s?iYf,u3)M-\u0016t7%Oq\u000bd.3Cm?";
        objectArray[13] = "\u001dI7NIy\u0001S5\u0012Sm\u0011P~\u0003T~\u0017\u0015#\u0005Ox\u001bU7Nyc\u001dW5\u0001U_\u0017O$\tUk";
        objectArray[14] = "wP_Q|)kJ]\rf={I\u0016\u001cb5}LLQo,q\f^\u001ao(mP]Qc3|WT\u001a \u0011wFM\u0013k";
        objectArray[15] = "i1\u0017X\u0010j@\b\u000bB\u00126Z\u001c\u001bAY']\u000f\u001d\u0004\u0004!F\t\u0011D\u0010ja\u0018\f^\u001e*UF";
        objectArray[16] = "l\u0016\u0012K]\"p\f\u0010\u0017G6`\u000f[\u0006C>f\n\u0001K\u03eb";
        objectArray[17] = "esd%!\fn|uj\\\u0014}{|#";
        objectArray[18] = "q@\u0015\u000b\u007f\u000emZ\u0017We\u001a}Y\\Fb\t{\u001c\u0007Qd\u0017m\u001c&L`\u001el";
        objectArray[19] = "QTbU\u000b:MN`\t\u0011.]M+\u0018\u0015&[HqU\u0018?W\bf\u0014\u0017)WA+8\u0016!XOb\u000e\u000b.JOj\u0015";
        objectArray[20] = "(\u001c+9vq+\u0012s>1s'S\r9,w";
        objectArray[21] = "\u0013P&e\n7\u0016\u001f\u0016mH;";
        objectArray[22] = "vh^\u00004\u001cvhI\\8\u0013l#IB8\u0006kR\u001d\u001ao";
        objectArray[23] = Double.TYPE;
        ServerboundMovePlayerPacketUtil2.listOfString_2[23] = "java/lang/Double";
        objectArray[24] = "}P8V96}P/\n59g\u001b/\u00145,`j~@fg";
        objectArray[25] = "a\u000eQ\r5\u000ea\u000eFQ9\u0001{EFO9\u0014|4\u0017\u0017k";
        objectArray[26] = ")\u0016K8\u0015\f\"\u0019Zwt\u0002)\u0012^-";
        objectArray[27] = "Rx+hp0Rx<4|?H3<*|*OBlw-";
        objectArray[28] = "e\u0002\u001f\u001b\bZy\u0018\u001dG\u0012Ni\u001bVV\u0015]o^\u000bP\u000e[c\u001e\u001f\u001b)J~\u0004\u0011[\u001d";
        objectArray[29] = "\u001c-Dz\u0011=\u001c-S&\u001d2\u0006fS8\u001d'\u0001\u0017\u0001mOc";
        objectArray[30] = "\u000fMt/k#\u0013Wvsq7\u0003T=bu?\u0005Qg/p;\u0010S=\u0371";
        objectArray[31] = "\u0012\u001cLbs\u0014\u000e\u0006N>i\u0000\u001e\u0005\u0005/m\b\u0018\u0000_b`\u0011\u0014@N:d\u000f\t\u001d\u0005\"d\u0015\n\u0001Y'/$\u000b\u000bE8Q\u0000\u001e\u0005N8";
        objectArray[32] = "\r\u001b8)l\u001b\r\u001b/u`\u0014\u0017P/k`\u0001\u0010!~28D";
        objectArray[33] = "dtD\nS&dtSV_)~?SH_<yN\u0001\u0011\u000f";
        objectArray[34] = ")d\u00137w\u001b)d\u0004k{\u00143/\u0004u{\u00014^U!)A";
        objectArray[35] = "?9[\u001d1\u0010##YA+\u00043 \u0012P/\f5%H\u001d\"\u00159e{_,\u00071'O";
        objectArray[36] = "Z\u0011fcZEZ\u0011q?VJ@Zq!V_G+'~\u0005\u001d";
        objectArray[37] = "C\"\u001f(\u0002\u0006_8\u001dt\u0018\u0012O;Ve\u001c\u001aI>\f(\u0011\u0003E~\nc\u001e\u0017I\"VO\"\u0016B4\u001dt\u0015\u0001\u001f\u0014";
        objectArray[38] = "l*\r\t\u001f0l*\u001aU\u0013?va\u001aK\u0013*q\u0010M\u0012Jn";
        objectArray[39] = "\u0015o\u0018`Y^\tu\u001a<CJ\u0019vQ-GB\u001fs\u000b`J[\u00133\u001a8NE\u000enQ<NE\u001ex\r`n]\u001fs\u000b\u001cNE\u001ex\r}o";
        objectArray[40] = "h\u0016e=w\nt\fgam\u001ed\u000f,pi\u0016b\nv=l\u0012w\b,\u0591";
        objectArray[41] = "T^J%l]HDHyvIXG\u0003hrA^BY%\u007fXR\u0002Kn\u007f\\N^H%}GVALez\u0006vCI~rMxC@f\u007fF_";
        objectArray[42] = "zN\u001byi\u000b0I@xP+\u0011a7\u0003j\u0006*RHh \u0001qS";
        objectArray[43] = "gk\u001f\u0001\u00036t/\u000b\u0012|`x>gJ\u00000}8YB\u0001ubR";
        objectArray[44] = ":\u0007+\u0007\r0jIh\u001er,o\u0013m\u00185<\u0006Jh\u0016\n+{GjH\bR:\u0007+\u0007\r0jIh\u001er";
        objectArray[45] = "x&q\u0002M$\"<g\u00045*w @\u0016Q8w\\\u007f\u001f\b.'b`\u0002V|\u001a";
        objectArray[46] = "\u000f'\u0004\u0007F!X,\u0001\u001aw\"\u0005\u0003\u001c\u001f\u001a^\u000f1\u001aCOa\u0001!\u0004\u001fw";
        objectArray[47] = "\u0016j24\u001e[\u0013|3O\u0019\u0007\u001b|Ur\u001a\u0005\u0011h(\u007f\u0018[\u0013\u0011";
        objectArray[48] = "B\u0006<@\u0017^QB(Sh\tAV;v\t\u0003V?$M\u0012]TS*V\u0013\u0015;_;HP\nWQ I\u0018e\u0006G'J\u0011\u0018\u000bEyHh\\G\u0002'XVTFG82";
        objectArray[49] = "E\u0015K!\bJ\\\u0006\u0006)1\u001eL\u0013,pZ\u0012L\u0013t|OJ]P\u0012uKMJo";
        objectArray[50] = "0(VpgX0qC,^Imnxt:[mHiW^\u001bxq^d#\u0016z/\\\u001d";
        objectArray[51] = "\u001b{![&r\u0013(' s\u001bL)l\u001c\u007frH<%A\u001a}GuaEsyR<< ";
        objectArray[52] = ">\u000e'*j#;\u0018&Qls$\u0012><\u0016#9\u00168(k.;H:Qw~|\u001e}ohc\"L@";
        objectArray[53] = "HW\u000eM_+FZQ\u000f$p\u0011VU\u001bM|(XU\u000bI\u001aI\bQ\u001b\u0019jH\tS\u001f$";
        objectArray[54] = "4pF#f\":kGk\t 5bXw^wo2\u0005\u001bf+1uAwi.ka";
        objectArray[55] = ":R\u001d1i_pRJ Q\\-@.#7_-F\u00194QJyD\u00061jY=P\u0015N";
        objectArray[56] = "r\u0001\n1F,r\u0017\n,z*q\u0013\u0004/\u0016\u0018&T_rCOs\n\u00012\u0007#|\u000f[&z";
        objectArray[57] = "[x1Q]gSt\"\u00003nYb8[_\\\r$b\u0002\u0003\u000b[{=FNgT~gR3dQ{\"A_kT!6<";
        objectArray[58] = "\fg\u0015]e\u0004\u0002|\u0014\u0015\n\u0006\ru\u000b\t]QW%Uee\r\tb\u0012\tj\bSv";
        objectArray[59] = "J$_<phB(Lm\u001eaH>V6rS\u001cx\fn\"\u0004J'S+chE\"\t?\u001ek@'L,rdE}XQ";
        objectArray[60] = "Ry\u0002&^(\u0018yU7f+Ek.0\u001a>Ig0%\u000f/K\u0017\u0012%\n>TwVa\u00038(";
        objectArray[61] = "\u000e+\u00161v?\u0000&Is\rpY)TgJ`0r\u0010j`3@s\u0011hd\u000e\u000e+\u00161v?\u0000&Is\r";
        objectArray[62] = "VZ+#r\u000b\u0001Q.>C\u000eVK5;=\u0019;Z)-1\u0015\u0003O\"g-tVZ+#r\u000b\u0001Q.>C";
        objectArray[63] = "!\u0017\u0000\u001fq[$\u0001\u0001df\u00018\u0010\u000e\u0005k\u001d^\r\u0007Yf[`\u0012\u001a\u00074faU\u0007\t0\u0016`T\u0005\r\r";
        objectArray[64] = "FC#/h>CU\"T{nE8y,w{@Et.)y9Y$i\u007f>\u0007F97-\u0003";
        objectArray[65] = ":bM\u001cw92n^M\u001908xD\u0016u\u0002l>\u001eO(U:aA\u000bd95d\u001b\u001f\u0019:0a^\fu55;Jq";
        objectArray[66] = "h}'&\u001bt,h\"$+t7~rgus7dv\u001b\u0017p.$*b[h:c\u001b";
        objectArray[67] = "/gShq6|r\tj\u0011>!r\u000f5}\fv1^b*[4`\u001d-vd.n\u0003)\u0011";
        objectArray[68] = "V%;\u0010k\u0017N\"b^\u001a\u029e<-\u007f]h\u0013\u00048t\u0017trV<v]{JC7<A\u001a";
        objectArray[69] = "bbgG\u000bX{{wTa\u0018\tpgX\u0013U1el\u0012\u000f4canX\u0000\fvj$Da";
        objectArray[70] = "rJ*W9fr\\*J\u0005`qX$IiR&\u001f\u007f\u0017:\u0005sA!Txi|D{@\u0005";
        objectArray[71] = "\u0004P$<\u000f2\u0007\u00154>p9\u0007\u0002;.'nYUcB\u001e9\b\u0016c!\u001e/\b\u000b";
        objectArray[72] = "MG\u000e$h\\\u001d\tM=\u0017_\u0017Kk?sC\u001c7\b.tF\bJ\u0005,*Dq";
        objectArray[73] = "tgbY\u0018):teUh\"(t<E\u00145?@0B\u00149#t&>\u0001:?`eE\u0010:{}]\u0007\u0014e&qc\u000f\u0015 9\u001b";
        objectArray[74] = "C`\u001a*DO]8\t|/\u04598:\u001fm\u0017IT4\u0004l_";
        objectArray[75] = "z\n9Uly\u007f\u001c8.{ h\u0018$.)88\u00124\u0010!9}\r^";
        objectArray[76] = "\u0003WTR\u001c\u007f\u001aM\u0005\u0019%t\u0002HFt\u001e$X\u0015>CZe]BRMAd\u0015-";
        objectArray[77] = ".7 \u0013K\u000e ,![$\f/%>Gs[uub+K\u0007+2'GD\u0002q&";
        objectArray[78] = "q\u0001q\u0011W\u0000yRwj\u01dfi;@c\bQ\bp\\r\u0010k";
        objectArray[79] = "_\u0011Uewi^NM<\u0014U)gx\u0016N\u000f_\u0011Uewi^NM<";
        objectArray[80] = "+\u0003A+'7o\u0016D)\u0017'y\u0003\u0000{P7\u0010[\u0017k*hi\u0017\u000f\u007fmY+\u0003A+'7o\u0016D)\u0017";
        objectArray[81] = "a:U\u001fz^r~A\f\u0005\u000fulL\u000b\u0005\u001cdoW\u0011eX fQm<\u0019%`GS4\u0018`\u007f-";
        objectArray[82] = "\u0014oS:2#\u0011yRA'r\u0007\u0014U!suV*J<-'k+\r!##\u001b*\f#'\u001e";
        objectArray[83] = "<S\u0007il\"=\u0013\u0019d\u000e\u0007\u0017h+EA\u001b\u001co?IE\u0010\u0017t4\u0004c&)RT{4-,O";
        objectArray[84] = "@\u0010$32v@\u0006$.\u000epC\u0002*-bB\u0011Esz5\u0015M\u0017vpnx\u001e\u0002,r\u000e";
        objectArray[85] = "L(L\u001djHD{Jf\u0520!M-@\u000bo_MtUW";
        objectArray[86] = "v*.Pij~y(+\u02d1\u0003wk5S'f9+iZ";
        objectArray[87] = "!\u001czz+y)O|\u0001\u03c1\u0010 ]ayeun\u001d=p";
        objectArray[88] = "=\u0000\fI\u001aM+Z\\\b \u053cY\u0001\u0018\u0004R\u0012a\u0014\u0013NNs";
        objectArray[89] = "\u0013<,A\u0007f\u001bo*:\u03bf\u000f]x7AG2Xn6";
        objectArray[90] = "|3H.\u001dq|%H3!w\u007f!F0ME(f\u001dn\u0011\u0012}8C-\\~r=\u00199!";
        objectArray[91] = "rd\u0013\u0011K\u0006z7\u0015j\u00baor6QV\u0019T2?_\u0014";
        objectArray[92] = "\r!v)\u0012W\u0013ye\u007fytvcbf\u0006YIylx\u0002";
        objectArray[93] = "Pj%=/mC.1.P-D/\u0019.6;v2130V\u00159 ra/Y!45PoUn>%ngT+!O";
        objectArray[94] = "\riTAJe\fpT_'o\u0001\u000eU\u0000\\t\u0015kVELv";
        Object[] objectArray2 = objectArray;
        objectArray[95] = "H\u0019%w\u0018(@\u00156&v!J\u0003,}\u001a\u0013\u001cAu%OD\u0018F,wK4\u0019G.sv";
    }

    private static Class calcClass_310(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundMovePlayerPacketUtil2.calcInt_358(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundMovePlayerPacketUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_930(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_931(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_932(long l, long l2) {
        int n = ServerboundMovePlayerPacketUtil2.calcInt_358(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundMovePlayerPacketUtil2.calcClass_310(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundMovePlayerPacketUtil2.calcClass_310(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundMovePlayerPacketUtil2.calcField_930(clazz3, string2, clazz2)) != null) {
                    ServerboundMovePlayerPacketUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundMovePlayerPacketUtil2.calcField_931(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundMovePlayerPacketUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundMovePlayerPacketUtil2.calcClass_310(1876456344561265L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_930(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_931(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_932(long l, long l2) {
        int n = ServerboundMovePlayerPacketUtil2.calcInt_358(l, l2);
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
                clazz3 = ServerboundMovePlayerPacketUtil2.calcClass_310(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundMovePlayerPacketUtil2.calcClass_310(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundMovePlayerPacketUtil2.calcMethod_930(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundMovePlayerPacketUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundMovePlayerPacketUtil2.calcClass_310(1876456344561265L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundMovePlayerPacketUtil2.calcMethod_931(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundMovePlayerPacketUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundMovePlayerPacketUtil2.calcClass_310(1876456344561265L, 0L);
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

    private static MethodHandle calcMethodHandle_310(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == '\u00c2' || c == 'g' || c == 'V') {
                field = ServerboundMovePlayerPacketUtil2.calcField_932(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundMovePlayerPacketUtil2.calcMethod_932(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'a' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_383(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundMovePlayerPacketUtil2.calcMethodHandle_310(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_406(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil2.class, "calcObject_382", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil2.class, "calcInt_357", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ServerboundMovePlayerPacketUtil2.class, "calcObject_383", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

