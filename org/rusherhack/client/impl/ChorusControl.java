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
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.Vec3Util;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.PlayerUtil3;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ChorusControl
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private BlockPos BlockPos;
    private ClientboundPlayerPositionPacket ClientboundPlayerPositionPacket;
    private final BooleanSetting booleanSetting_2;
    private boolean boolValue;
    private final ColorSetting colorSetting;
    private final BindSetting bindSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe(stage=Stage.ALL)
    private void setEventUpdate(EventUpdate object) {
        block6: {
            block2: {
                Object object2;
                block7: {
                    Object object3;
                    int n;
                    block5: {
                        int n2;
                        block3: {
                            block4: {
                                Object object4;
                                long l = longValue ^ 0x781741FE82F8L;
                                n = AutoEat.getInt_74();
                                ChorusControl chorusControl = object4;
                                object4 = object;
                                object = chorusControl;
                                if (((EventUpdate)object4).getStage() != Stage.ON) break block2;
                                Minecraft class_3102 = Globals.Minecraft;
                                LocalPlayer class_7462 = class_3102.player;
                                Item class_17922 = net.minecraft.world.item.Items.CHORUS_FRUIT;
                                ItemStack class_17992 = ((LivingEntity)class_7462).method_6030();
                                n2 = class_17992.method_31574(class_17922);
                                if (n == 0) break block3;
                                if (n2 == 0) break block4;
                                Minecraft MonsterRoomFeature = Globals.Minecraft;
                                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                                n2 = ((LivingEntity)ChatTypeDecoration).method_6048();
                                if (n == 0) break block3;
                                long cfr_ignored_0 = 0x395387EA895C16E3L ^ l;
                                if (n2 > 15) {
                                    ((ChorusControl)object).boolValue = 5 >> 2;
                                }
                            }
                            object3 = object;
                            if (n == 0) break block5;
                            n2 = ((ChorusControl)object3).boolValue;
                        }
                        if (n2 == 0) break block6;
                        object3 = object;
                    }
                    object2 = ((ChorusControl)object3).ClientboundPlayerPositionPacket;
                    if (n == 0) break block7;
                    if (object2 == null) break block6;
                    object2 = ((ChorusControl)object).bindSetting.getValue();
                }
                if (((IKey)object2).isKeyDown()) {
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    LocalPlayer class_7464 = SaveAllCommand.player;
                    ClientboundPlayerPositionPacket class_27082 = ((ChorusControl)object).ClientboundPlayerPositionPacket;
                    ClientPacketListener TrapezoidHeight = class_7464.connection;
                    TrapezoidHeight.method_11157(class_27082);
                    Object object4 = object;
                    ((ChorusControl)object4).boolValue = 2 & 5;
                    ((ChorusControl)object4).ClientboundPlayerPositionPacket = null;
                    return;
                }
                break block6;
            }
            Minecraft class_3105 = Globals.Minecraft;
            if (class_3105.level != null) break block6;
            Object object5 = object;
            ((ChorusControl)object).boolValue = 5 >> 3;
            ((ChorusControl)object5).ClientboundPlayerPositionPacket = null;
            ((ChorusControl)object5).BlockPos = null;
        }
    }

    @Override
    public void onDisable() {
        block4: {
            ChorusControl chorusControl;
            block5: {
                block6: {
                    ChorusControl chorusControl2;
                    block7: {
                        LocalPlayer class_7462;
                        block8: {
                            int n;
                            block2: {
                                block3: {
                                    long l = longValue ^ 0x36EDBE0AD180L;
                                    n = AutoEat.getInt_73();
                                    chorusControl2 = this;
                                    if (n != 0) break block2;
                                    if (chorusControl2.boolValue) break block3;
                                    chorusControl = this;
                                    if (n != 0) break block4;
                                    if (chorusControl.ClientboundPlayerPositionPacket == null) break block5;
                                }
                                chorusControl2 = this;
                            }
                            if (n != 0) break block6;
                            if (chorusControl2.ClientboundPlayerPositionPacket == null) break block7;
                            Minecraft class_3102 = Globals.Minecraft;
                            class_7462 = class_3102.player;
                            if (n != 0) break block8;
                            if (class_7462 == null) break block7;
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            class_7462 = MonsterRoomFeature.player;
                        }
                        LocalPlayer ChatTypeDecoration = class_7462;
                        ClientboundPlayerPositionPacket class_27082 = this.ClientboundPlayerPositionPacket;
                        ClientPacketListener TrapezoidHeight = ChatTypeDecoration.connection;
                        TrapezoidHeight.method_11157(class_27082);
                    }
                    chorusControl2 = this;
                }
                this.boolValue = 3 ^ 3;
                chorusControl2.ClientboundPlayerPositionPacket = null;
            }
            chorusControl = this;
        }
        chorusControl.BlockPos = null;
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send object) {
        block3: {
            Object object2;
            block4: {
                block5: {
                    boolean bl;
                    int n;
                    block2: {
                        long l = longValue ^ 0x6929FAC59F56L;
                        n = AutoEat.getInt_74();
                        ChorusControl chorusControl = object3;
                        Object object3 = object;
                        object = chorusControl;
                        bl = ((ChorusControl)object).boolValue;
                        if (n == 0) break block2;
                        if (!bl) break block3;
                        object2 = object3;
                        if (n == 0) break block4;
                        bl = ((EventPacket)object2).getPacket() instanceof ServerboundAcceptTeleportationPacket;
                    }
                    if (bl) break block5;
                    object2 = object3;
                    if (n == 0) break block4;
                    if (!(((EventPacket)object2).getPacket() instanceof ServerboundMovePlayerPacket)) break block3;
                }
                object2 = object3;
            }
            ((EventCancellable)object2).setCancelled((3 & 5) != 0);
        }
    }

    public ChorusControl() {
        long l = longValue ^ 0x1AB103CBB88DL;
        long cfr_ignored_0 = 0x687F8D01DC9FEEDEL ^ l;
        long cfr_ignored_1 = 0x21EBBFB7FBA1D64DL ^ l;
        super("ChorusControl", "Know where chorus fruit will teleport you", ModuleCategory.PLAYER);
        ChorusControl chorusControl = this;
        long cfr_ignored_2 = 0x56CEDF25EF076418L ^ l;
        long cfr_ignored_3 = 0x633E4ECDF0907A35L ^ l;
        this.bindSetting = new BindSetting("Accept", new KeyboardKey(257));
        ChorusControl chorusControl2 = this;
        long cfr_ignored_4 = 0x2AD4F8994F16D20DL ^ l;
        chorusControl.booleanSetting = new BooleanSetting("Others", (3 ^ 3) != 0);
        ChorusControl chorusControl3 = this;
        long cfr_ignored_5 = 0x73FB8E2DB7B85F92L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Box", (3 & 5) != 0);
        ChorusControl chorusControl4 = this;
        long cfr_ignored_6 = 0x2CE767BBDBE59D28L ^ l;
        this.booleanSetting_2 = new BooleanSetting("Tracer", (3 & 4) != 0);
        ChorusControl chorusControl5 = this;
        long cfr_ignored_7 = 0x7A2D3B16B7BB4A61L ^ l;
        this.colorSetting = new ColorSetting("Color", Color.GREEN);
        Setting[] settingArray = new Setting[5];
        settingArray[5 >> 3] = this.bindSetting;
        settingArray[2 ^ 3] = this.booleanSetting;
        settingArray[2] = this.booleanSetting_1;
        settingArray[3] = this.booleanSetting_2;
        settingArray[4] = this.colorSetting;
        this.registerSettings(settingArray);
    }

    @Subscribe
    private void setEventRender3D(EventRender3D eventRender3D) {
        IRenderer3D iRenderer3D;
        block13: {
            int n;
            ChorusControl chorusControl;
            int n2;
            ChorusControl chorusControl2;
            block12: {
                block10: {
                    block11: {
                        long l = longValue ^ 0x6AEF0C7744BAL;
                        chorusControl2 = iRenderer3D;
                        iRenderer3D = eventRender3D.getRenderer();
                        n2 = AutoEat.getInt_74();
                        ChorusControl chorusControl = chorusControl2;
                        chorusControl = chorusControl;
                        iRenderer3D.begin(eventRender3D.getMatrixStack());
                        long cfr_ignored_0 = 0x5CC6287BA759F042L ^ l;
                        n = ColorUtils.transparency(chorusControl3.colorSetting.getValueRGB(), 64);
                        if (n2 == 0) break block10;
                        if (!((Boolean)chorusControl.booleanSetting.getValue()).booleanValue()) break block11;
                        chorusControl = chorusControl2;
                        if (n2 == 0) break block10;
                        if (chorusControl.BlockPos != null) {
                            boolean bl = 5 >> 2;
                            iRenderer3D.drawBox(chorusControl2.BlockPos, bl, bl, n);
                        }
                    }
                    chorusControl = chorusControl2;
                }
                if (n2 == 0) break block12;
                if (chorusControl.ClientboundPlayerPositionPacket == null) break block13;
                chorusControl = chorusControl2;
            }
            Vec3 VanillaChestLoot = chorusControl.ClientboundPlayerPositionPacket.change().position();
            boolean bl = (Boolean)chorusControl.booleanSetting_1.getValue();
            if (n2 != 0) {
                if (bl) {
                    boolean bl2 = 3 >> 1;
                    iRenderer3D.drawBox(VanillaChestLoot.x, VanillaChestLoot.y, VanillaChestLoot.z, 1.0, 2.0, 1.0, bl2, bl2, n);
                }
                bl = (Boolean)chorusControl2.booleanSetting_2.getValue();
            }
            if (bl) {
                iRenderer3D.setLineWidth(((Float)PlayerUtil3.playerUtil3.numberSetting.getValue()).floatValue());
                iRenderer3D.drawLine(PlayerUtil3.getclass_243(), VanillaChestLoot.method_1031(0.5, 1.0, 0.5), n);
            }
        }
        iRenderer3D.end();
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block9: {
            Entity class_12972;
            Entity class_12973;
            block14: {
                Entity class_12974;
                int n;
                block13: {
                    Entity class_12975;
                    block12: {
                        boolean bl;
                        block10: {
                            block11: {
                                Entity class_12976;
                                block6: {
                                    block7: {
                                        block8: {
                                            long l = longValue ^ 0x56D991B1DC2DL;
                                            n = AutoEat.getInt_73();
                                            class_12973 = class_12976;
                                            class_12976 = eventPacket$Receive.getPacket();
                                            bl = class_12976 instanceof ClientboundPlayerPositionPacket;
                                            if (n != 0) break block6;
                                            if (!bl) break block7;
                                            ClientboundPlayerPositionPacket class_27082 = (ClientboundPlayerPositionPacket)class_12976;
                                            if (n != 0) break block8;
                                            if (!class_12973.boolValue) break block9;
                                            class_12973.ClientboundPlayerPositionPacket = class_27082;
                                            eventPacket$Receive.setCancelled(5 >> 2);
                                        }
                                        return;
                                    }
                                    class_12976 = eventPacket$Receive.getPacket();
                                    bl = class_12976 instanceof ClientboundSoundPacket;
                                }
                                if (n != 0) break block10;
                                if (!bl) break block11;
                                ClientboundSoundPacket class_27672 = (ClientboundSoundPacket)class_12976;
                                bl = (Boolean)class_12973.booleanSetting.getValue();
                                if (n != 0) break block10;
                                if (!bl) break block11;
                                if (class_27672.method_11894().value() == SoundEvents.CHORUS_FRUIT_TELEPORT) {
                                    BlockPos class_23382;
                                    class_12976 = new BlockPos((int)class_27672.method_11890(), (int)class_27672.method_11889(), (int)class_27672.method_11893());
                                    if (Vec3Util.calcFloat_5((Vec3i)class_23382) <= 1.0f) {
                                        return;
                                    }
                                    class_12973.BlockPos = class_12976;
                                    return;
                                }
                                break block9;
                            }
                            class_12975 = class_12976 = eventPacket$Receive.getPacket();
                            if (n != 0) break block12;
                            bl = class_12975 instanceof ClientboundTeleportEntityPacket;
                        }
                        if (!bl) break block9;
                        class_12975 = class_12976;
                    }
                    eventPacket$Receive = (ClientboundTeleportEntityPacket)class_12975;
                    class_12974 = class_12973;
                    if (n != 0) break block13;
                    if (!((Boolean)class_12974.booleanSetting.getValue()).booleanValue()) break block9;
                    class_12974 = class_12973;
                }
                if (class_12974.BlockPos == null) break block9;
                Minecraft class_3102 = Globals.Minecraft;
                int n2 = eventPacket$Receive.id();
                ClientLevel NarrationElementOutput = class_3102.level;
                class_12972 = class_12976 = NarrationElementOutput.method_8469(n2);
                if (n != 0) break block14;
                if (class_12972 == null) break block9;
                class_12972 = class_12976;
            }
            double d = class_12973.BlockPos.method_10260();
            double d2 = class_12973.BlockPos.method_10264();
            Entity class_12977 = class_12972;
            double d3 = class_12973.BlockPos.method_10263();
            if (Math.sqrt(class_12977.method_5649(d3, d2, d)) <= 1.0) {
                class_12973.BlockPos = null;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ChorusControl.longValue = VectorUtil.calcUtil3_2(-8266929461996303907L, 8036704187925206459L, MethodHandles.lookup().lookupClass()).calcLong_10(204628262084368L);
                        ChorusControl.listOfObject = new Object[122];
                        ChorusControl.listOfString_2 = new String[122];
                        ChorusControl.doVoid_638();
                        ChorusControl.map = new HashMap<K, V>(13);
                        var11 = ChorusControl.longValue ^ 91696464759597L;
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
                        var20_3 = new String[7];
                        var18_4 = 0;
                        var17_5 = "z\u00d9h\u00ef\u00c8\u00b3aq\u00a1\u0012:\u007fy9\u00bd\u008b\u0010^\u00b5\u00f63C\u00af|\u00a8\u00e3aey*wr\u00b3\u00109)\u00f2\u00f6\u0080\rv+\u00dciM\u00fb\u00aa\u00e6X\u00db\u0010\u0090(\u0086\u0016\u00fcN\u00ae\u0004\u008b\u0012\u00cf\u00ac\u0000M\u00c8\u0004H\u00b0\u0086\u001dc~:\u000b\u000eAr{\u008c\u008e\u00b7\u00acN\u00b8|m\u0017\u0081\u00c6d~<=\u001d\u00a7\u00d5\u008d\u00c0[\u00ba\u0017\u00b8O1\u001dp\\ g\u00c1\u00b6\u008c\u00d6\u00ab\u00a7\u00bc\u008d\u0085\u00c1\u001b\u00c1\u0004\n\u00dd\u00d2\u00a1\u00e2EC\u001a0\u000e\u00d8\u009dq\u00cb0\u00da6";
                        var19_6 = "z\u00d9h\u00ef\u00c8\u00b3aq\u00a1\u0012:\u007fy9\u00bd\u008b\u0010^\u00b5\u00f63C\u00af|\u00a8\u00e3aey*wr\u00b3\u00109)\u00f2\u00f6\u0080\rv+\u00dciM\u00fb\u00aa\u00e6X\u00db\u0010\u0090(\u0086\u0016\u00fcN\u00ae\u0004\u008b\u0012\u00cf\u00ac\u0000M\u00c8\u0004H\u00b0\u0086\u001dc~:\u000b\u000eAr{\u008c\u008e\u00b7\u00acN\u00b8|m\u0017\u0081\u00c6d~<=\u001d\u00a7\u00d5\u008d\u00c0[\u00ba\u0017\u00b8O1\u001dp\\ g\u00c1\u00b6\u008c\u00d6\u00ab\u00a7\u00bc\u008d\u0085\u00c1\u001b\u00c1\u0004\n\u00dd\u00d2\u00a1\u00e2EC\u001a0\u000e\u00d8\u009dq\u00cb0\u00da6".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = ChorusControl.calcString_545(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00acI\u0002\u000b\u0012{\u00dc?\u0096\u00d9\u00cd\u00ab\u00dc\u008d\u00f8\u00ac\u0013\u00bf\u009c\u001c|l\u0007\u00e6\\\u0091\u00b8\u00b0\u0097\u001ba{\u0010\u0005\u008e,y\u0091\u00aa\u009d\u00be\u00d0@d\u00b6m5\u00e5\u00c5";
                            var19_6 = "\u00acI\u0002\u000b\u0012{\u00dc?\u0096\u00d9\u00cd\u00ab\u00dc\u008d\u00f8\u00ac\u0013\u00bf\u009c\u001c|l\u0007\u00e6\\\u0091\u00b8\u00b0\u0097\u001ba{\u0010\u0005\u008e,y\u0091\u00aa\u009d\u00be\u00d0@d\u00b6m5\u00e5\u00c5".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = ChorusControl.calcString_545(var21_9).intern();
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
                ChorusControl.listOfString = var20_3;
                ChorusControl.listOfString_1 = new String[7];
                ChorusControl.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "x\u00a5\u00e9\u00a0\u00e8\u0003\u00fc\u00ab\u0010\u00ca{;\u00a5\u0095\u00caq@\u00bd\u00a5'\u000f\u00e1g\u009a";
                var5_15 = "x\u00a5\u00e9\u00a0\u00e8\u0003\u00fc\u00ab\u0010\u00ca{;\u00a5\u0095\u00caq@\u00bd\u00a5'\u000f\u00e1g\u009a".length();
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
        ChorusControl.listOfLong = var6_12;
        ChorusControl.listOfInteger = new Integer[3];
        ChorusControl.listOfString[0] = "\u00bf\u00d5\u00b2h\u0095OL\u00ee";
        ChorusControl.listOfString[6] = "/\u00b0s\u0096\u00a9F\n\u00b5";
        ChorusControl.listOfString_2[5] = "java/lang/Integer";
        ChorusControl.listOfString_2[8] = "java/lang/Void";
        ChorusControl.listOfString_2[9] = "java/lang/Boolean";
        ChorusControl.listOfString_2[16] = "java/lang/Float";
        ChorusControl.listOfString_2[20] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_291(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_545(byte[] byArray) {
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

    private static String calcString_546(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3E04;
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
            ChorusControl.listOfString_1[n2] = ChorusControl.calcString_545(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_754(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ChorusControl.calcString_546(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_847(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_755(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x24BE;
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
            ChorusControl.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_756(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ChorusControl.calcInt_755(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_848(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_757(long l, long l2) {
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
            case 0 -> 40;
            case 1 -> 46;
            case 2 -> 10;
            case 3 -> 5;
            case 4 -> 59;
            case 5 -> 54;
            case 6 -> 25;
            case 7 -> 36;
            case 8 -> 32;
            case 9 -> 57;
            case 10 -> 17;
            case 11 -> 43;
            case 12 -> 30;
            case 13 -> 15;
            case 14 -> 45;
            case 15 -> 34;
            case 16 -> 12;
            case 17 -> 38;
            case 18 -> 47;
            case 19 -> 18;
            case 20 -> 51;
            case 21 -> 33;
            case 22 -> 20;
            case 23 -> 28;
            case 24 -> 3;
            case 25 -> 6;
            case 26 -> 21;
            case 27 -> 22;
            case 28 -> 35;
            case 29 -> 27;
            case 30 -> 2;
            case 31 -> 29;
            case 32 -> 48;
            case 33 -> 55;
            case 34 -> 8;
            case 35 -> 50;
            case 36 -> 11;
            case 37 -> 39;
            case 38 -> 31;
            case 39 -> 14;
            case 40 -> 13;
            case 41 -> 53;
            case 42 -> 24;
            case 43 -> 19;
            case 44 -> 60;
            case 45 -> 56;
            case 46 -> 26;
            case 47 -> 58;
            case 48 -> 44;
            case 49 -> 42;
            case 50 -> 41;
            case 51 -> 7;
            case 52 -> 61;
            case 53 -> 1;
            case 54 -> 16;
            case 55 -> 49;
            case 56 -> 9;
            case 57 -> 0;
            case 58 -> 52;
            case 59 -> 62;
            case 60 -> 37;
            case 61 -> 4;
            case 62 -> 23;
            default -> 63;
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
        ChorusControl.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_638() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "xoJL'WduH\u0010=Ctv\u0003\u00019KrsYL<Ogq\u0003\u025e";
        objectArray[1] = "5_B\u0003Qj5_U_]e/\u0014UA]p(e\u0004\u001e\u000f;";
        objectArray[2] = "9A\b*B}9A\u001fvNr#\n\u001fhNg${O5\u001f";
        objectArray[3] = "\u0000y\n93\u001d\u0000y\u001de?\u0012\u001a2\u001d{?\u0007\u001dCI#h";
        objectArray[4] = "?3;\\\u0017$#)9\u0000\r03*r\u0011\t85/(\\\f< -r\u026a";
        objectArray[5] = Integer.TYPE;
        ChorusControl.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = ":Gqh\fP:Gf4\u0000_ \ff*\u0000J'}3uU";
        objectArray[7] = "`Zo_ty`Zx\u0003xvz\u0011x\u001dxc}`)F)(";
        objectArray[8] = Void.TYPE;
        ChorusControl.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = Boolean.TYPE;
        ChorusControl.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "\u00018KM\u0018\u0015\u001d\"I\u0011\u0002\u0001\r!\u0002\u0000\u0006\t\u000b$XM\u000b\u0010\u0007dk\u000f\u0005\u0002\u000f&_";
        objectArray[11] = "W\u001a\u001d\u0017kYW\u001a\nKgVMQ\nUgCJ X\f7";
        objectArray[12] = "+\u0000/Co\n+\u00008\u001fc\u00051K8\u0001c\u00106:mU:S";
        objectArray[13] = "p?\u0010y~\n{0\u00016\u001f\u0004p;\u0005l";
        objectArray[14] = "V:\u0002UR\fJ \u0000\tH\u0018Z#K\u0018L\u0010\\&\u0011Ub";
        objectArray[15] = "<z'\u0012NC<z0NBL&10PBY!@a\u000f\u001b\u0018";
        objectArray[16] = Float.TYPE;
        ChorusControl.listOfString_2[16] = "java/lang/Float";
        objectArray[17] = "G\u0004Eb2mG\u0004R>>b]OR >wZ>\u0003{h3";
        objectArray[18] = "I*yG_nU0{\u001bEzE30\nBiCvm\fYoO6yG~~R,w\u0007J";
        objectArray[19] = "GDv@1nGDa\u001c=a]\u000fa\u0002=tZ~0Yj0";
        objectArray[20] = Double.TYPE;
        ChorusControl.listOfString_2[20] = "java/lang/Double";
        objectArray[21] = "bF$Y\f\u001d~\\&\u0005\u0016\tn_m\u0014\u0012\u0001hZ7Y\u001f\u0018d\u001a&\u0001\u001b\u0006yGm\u0019\u001b\u001cz[1\u001cP-{Q-\u0003.\tn_&\u0003";
        objectArray[22] = "\u001dT0pP$\u001dT',\\+\u0007\u001f'2\\>\u0000nvk\u0004{";
        objectArray[23] = "\u001b1'6e]\u001b10jiR\u0001z0tiG\u0006\u000be+0";
        objectArray[24] = ".I]~na%FL1\u0002b+DN~.";
        objectArray[25] = "\u000b[\u007faF7\u0017A}=\\#\u0007B6,[0\u0001\u0007}9Q,\u0010\u0007l6D'Jln*Z6'Hv,Q.\bHz#Q";
        objectArray[26] = " cIw*$ c^+&+:(^5&>=Y\u000emvz";
        objectArray[27] = "\u0017\u0019\u00033\u0018f\u0017\u0019\u0014o\u0014i\rR\u0014q\u0014|\n#D)D;";
        objectArray[28] = "+z R4<+z7\u000e83117\u00108&6@eN`b";
        objectArray[29] = "0R\u0011\u007f\u0010e,H\u0013#\nq<KX2\rb:\u000e\u00054\u0016d6N\u0011\u007f \u007f0L\u00130\fC:T\u00028\fw";
        objectArray[30] = "\u0011W1w\u007f\u000e\u001aX 8\u001c\u0003\u000f^";
        objectArray[31] = "v\u0000a\u0019\u0015Fj\u001acE\u000fRz\u0019(T\u000bZ|\u001cr\u0019\u0006Cp\\tR\tW|\u0000(~5Vw\u0016cE\u0002A*6";
        objectArray[32] = "\\;;@ah@!9\u001c{|P\"r\r\u007ftV'(@zpC%r\u04f9";
        objectArray[33] = "OYSI\u000e{OYD\u0015\u0002tU\u0012D\u000b\u0002aRc\u0015SP";
        objectArray[34] = "\u0010oz\u000e1\u000f\fuxR+\u001b\u001cv3C/\u0013\u001asi\u000e\"\n\u00163nE7\u000e\u0016sz\u000e\u0000\u0015\u0013ros&\u000e\u000btsG";
        objectArray[35] = "\u0006M@:DZ\u001aWBf^N\nT\twY]\f\u0011R`_C\u001a\u0011d{Z@\u001bjS}Z\\";
        objectArray[36] = "|s/g8\u001f`i-;\"\u000bpjf*&\u0003vo<g+\u001az/-?/\u0004grf;/\u0004wd:g\u000f\u001cvo<\u001b/\u0004wd:z\u000e";
        objectArray[37] = "|\u000fjAh;|\u000f}\u001dd4fD}\u0003d!a5/_4j ";
        objectArray[38] = "~n\r\\\u001d0~n\u001a\u0000\u0011?d%\u001a\u001e\u0011*cTMGHn";
        objectArray[39] = "\tCW\rE\u001b\u0015YUQ_\u000f\u0005Z\u001e@X\u001c\u0003\u001fCFC\u001a\u000f_W\ry\u001b\u000bSUQd\u000b\u0012EYMP";
        objectArray[40] = "O;2@\u000f5D4#\u000fg5J;0";
        objectArray[41] = "\u001bi\u000ew\r\u0003\u0007s\f+\u0017\u0017\u0017pG:\u0013\u001f\u0011u\u001dw\u001e\u0006\u001d5\u001c-\u0016\u001a\u00075 7\u000f\u0003\u0000Y\u001c0\u0013\u0012\u0011i";
        objectArray[42] = " \\P#\u001a\u001f+SAlg\u00078TH%";
        objectArray[43] = "\u0004Qsa\u0018{\u0018Kq=\u0002o\bH:,\u0006g\u000eM`a\u000b~\u0002\rg*\u001ez\u0002Msa(g\u0005GG*\u001ez\u0002Ms";
        objectArray[44] = "5\u0006\u001dd\tA)\u001c\u001f8\u0013U9\u001fT)\u0017]?\u001a\u000ed\u001aD3Z\u001c/\u001a@/\u0006\u001fd\u0016[>\u0001\u0016/Uy5\u0010\u000f&\u001e";
        objectArray[45] = "cD ]\b]J}<G\n\u0001Pi,DA\u0010Wz*\u0001\u001c\u0016L|&A\b]km;[\u0006\u001d_3";
        objectArray[46] = "!\b\u0005\u0016NS<\u001d]4\u000f^$\u001b";
        objectArray[47] = "ueYU;Bi\u007f[\t!Vy|\u0010\u0018%^\u007fyJU(Gs9K\u0012grvrS\u001e'CXvM\u001e";
        objectArray[48] = "\u0011\u000ew2Fc\r\u0014un\\w\u001d\u0017>\u007fX\u007f\u001b\u0012d2Uf\u0017RvyUb\u000b\u000eu2Yy\u001a\t|y\u001a[\u0011\u0018epQU\u001f\bu{[d\u0007";
        objectArray[49] = "\u0013vk6\\E\u000flijFQ\u001fo\"{AB\u0019*nq@TRoia\u0000y7au";
        objectArray[50] = "\u0018yN!9]\u0018yY}5R\u00022Yc5G\u0005C\u000b7d\u0006";
        objectArray[51] = "T \u000f\u0015a\u0013T \u0018Im\u001cNk\u0018Wm\tI\u001aJ\f5H";
        objectArray[52] = "L\u0007kK#%L\u0007|\u0017/*VL|\t/?Q=.Rwu";
        objectArray[53] = "%}c#\"(9ga\u007f8<)d*n?//!a{53>!wy1:/!Wy1:/";
        objectArray[54] = ".\u000fIT<\u00192\u0015K\b&\r\"\u0016\u0000\u0019\"\u0005$\u0013ZT/\u001c(SK\f+\u00025\u000e\u0000\u0019\"\u0005$\u0013ZT\u000b\u001a$\u0013Z/>\b \tK";
        objectArray[55] = "\"\u00034\u00136\u000e'P9A\u000fiKV>\u00075VwBl\u000355!Z?\u0002u\u000e9R4\u0001\u000f";
        objectArray[56] = "v\u0013\\k\u0013\u0002cCFou\rz\u001cCVN\\&F;=N\u0018~\u0003R{LVfy";
        objectArray[57] = "\u000b\u0015y\u00143h\u0000\u001dtH\n2\u00012d\u0004F4\u0005\u0017\tKk:J\u00129\f29\u0019q";
        objectArray[58] = "-S\u001bm\u0001\u001e*GFsmK/Gw2RYqEMr\u0010Zv+";
        objectArray[59] = "t\u0003pbe*y\rm5\u0015\"r\u000eS5q0rr<8+3|\u0016m?*p\u001f";
        objectArray[60] = "2\u0019\u000b\u0001\u000e\u001bm\u0004\u0000Ua\u02e7W\u0019\u000b\n\u000f\u00103F\u0016\u0001[";
        objectArray[61] = "d&j\u0005%-c27\u001bIyz7y (sm^`_0e8n=\tu.\u00008=\u001d9-0ekXr\u0015<ex\u00073|zg6\u001fI+?!>\nsk}\"9d";
        objectArray[62] = "Z3xh`uT5#a\u0010&YsCz{*Ys\u001b}\u007f+^4!mb.\u0004\u000f";
        objectArray[63] = "\u0015\u000b{0\\5\u001dKl-#9\u001e\fN8G+\u001e*_\u001b#jH\u000es+J,J@kQ";
        objectArray[64] = "\u000f\u0007SjY \bYWke\u010d4T\u000b.\u00063]\u0012\t`\u001eI";
        objectArray[65] = "n=*a^%8o{Z\u0392_j:b\"\u00160dew?";
        objectArray[66] = "Wx!Ih=Pde\u0012\u000b?\u0006h{\u0012g\rR-\"H4ZVuk\b;$\u000b{v\u0013\u000bdTk#\u001b1$\u0016h$u";
        objectArray[67] = "\u001c+Sw\u0003?C-\u0017~y(D;J\".\u007f\u001bf\u0011N\u0016xU$G\u007f\u0015>_.";
        objectArray[68] = "Z<\t\n+\u0011\u0007jLA\u0013DQ{\u0010\u001d\u007fv\u0005?KC\u0013L\u0004>\u0012G-\u001fL7\rz~\u0019\u0005eMD-Q\fzp\u0017+\u0018^:NDc\u0011A\u0007\u0016AjQ\u00047K\u0017/\u001a<";
        objectArray[69] = "xgS+NOxbA?7\u0014\u007f>U4^\u0018F0U$Z~&8XiTNaa[:7";
        objectArray[70] = "\u007f)\"\u0013L: *!H3*b=!\fK?b9!\u001cBV$o9\u0014I?bmw\f3j#*$\rZ,!d<w\u000fmf7=\u001eIo(/G";
        objectArray[71] = " \f\u0012=\u0003=}ZWv;c'Z\u000f!l4}\nRMV5\u007fUVs\u0005}vJ";
        objectArray[72] = "\u0000\u0011\u0018&k\u0006\u001a\u001aY}\u0010G\r\u0014#wvW\r\f\fs|<^\t\u0001.s\f\u0019P\u0002}\u0010\u0002_\u0017Pp*B\u001d\u0014W\u001e";
        objectArray[73] = "\\\u007fF(X\u001dXp^>\"my^s\b\"]OkX4\u001dY@sN";
        objectArray[74] = "LS%1\u000e\u000e\u001a\u0001t\nWt\u001bY!i\u0004\u0012\u0014\u0014/l>D\u001aV|0XKWXy\n";
        objectArray[75] = "h=YD\u0018A(n\\VvJ}xmX\u0010I}~ZOvAhhVYNF|5H5";
        objectArray[76] = "\n@;HN?@F9C+\u001d>dRlqE\n@;HN?@F9C";
        objectArray[77] = "K\u0015 sF|\u001dGqH\u0125\u0006Q_wxHiG\u0014v";
        objectArray[78] = "\u0014kiKC\u007f\u00171aN,v\u000bhx|\u0017$P=\u0000M\u0017d\u001c50\u0010A!W\r";
        objectArray[79] = "%\"\r\u001d'-&d\u0007\u0017Ny'`\u001d\b\"Kz C^N qb\u001e\u0015'fs,\u0006o,{:wF\u001e*vq}}";
        objectArray[80] = "*}LODaw+\t\u0004|?-+QS+hw{\u000f?\u0011iu$\b\u0001B!|;";
        objectArray[81] = "A+#b]TW`\"R\u0006V@:)>4\u0002\u0004`pic\u0007\u0007$-(\nA\u0005j5R";
        objectArray[82] = "ZwmN8\u001d\u001a$h\\V\u0016O2FV*\u0003C>XC?\u0012ANz\\<\u0002^u3@m\u001a\"";
        objectArray[83] = "_+\u00144B\r_.\u0006 ;BVq\u000b+|R?+\u0017/\u000b_\u000flN,X<_+\u00144B\r_.\u0006 ;";
        objectArray[84] = "Xv1QkY^t=V\u0001G\u000fi0Hmu\\-k\u0017\u0001\u001bZ%>Q9_S/,M\u0001";
        objectArray[85] = " \u0005Q\u0016.,}\u000bL\r\u001e9z\u0001Y<%h'T!\u0013x;}\u000bC\u0010\"3xd";
        objectArray[86] = "\"[W\u0014\u0002z%O\n\nn.<JD?\t2FN\u0003L\f\u007fx\u001dKE\u0013B+\u001b\u0002\u0017S|xS\u000b\bn/~\u001aYHP|6\u0013Fu\u0003z\u007fA\u0006KP2v^;\u0018V{$\u001e\u0005K\u001er;#VMW {\u001d\u0005\u0005^?F\u001dZ\u001c^!vZ\u0003\u001f\rBxBRE\rr?\u001bQ\u0016n~}]X\u000f\u00078\u007f\u0013@uP}9\u001bUO\u0010?:\u001c;";
        objectArray[87] = "ID\u00007O\u0010\u0002\u0001\u0004:\u0001+7:}j\u0005V\u0014\u000eF!@R\u0019@";
        objectArray[88] = "8)~\u0000\u0006vn{/;\u012d\fbs4F\u0006r?})]";
        objectArray[89] = "_k\u0013Bh\u000f\t9By\u01fbu^+B\u0018'\u0016VkU\u0005";
        objectArray[90] = ")L\u007f7\u0004Z\u007f\u001e.\f\u0264 p\u0016,<W\u00107O/o";
        objectArray[91] = "O2(JCwEg*\t#~Ry14N=\u0012ap\n\u001du\u001b~MY\u001b<I>s\nS5V\u0003";
        objectArray[92] = "*E\u001c\u0002\u0011w\u007f\u001c^Epu+PE\u001a\u001cG\u007f\u0015\u0015LL\u0010vO@\u0014\u0010ty\\\u001fDp";
        objectArray[93] = "2.TW/\u0005(2LTW\u0014,;C\u0016\t\u0013,!Gj=\u001f'!PQ%\u0017,\"*";
        objectArray[94] = "\u00069=oQa\u001b6?:+vy:y0P8A<xz\u001aZ\u0005<9qIb\u0003=s;+";
        objectArray[95] = "[^aef2TM>5\u0006=\fX|[=jZ=5h8(\bYdo9kk";
        objectArray[96] = "c%\u0015V\u0019hun\u0014fBjb4\u001f\np>&nF^';%*\u001b\u001cN}'d\u0003f";
        objectArray[97] = ">_YZ\u007fXaY\u001dS\u0005OfO@\u000fR\u00188\u0018\u0018c?Bf\\N\u00189@j[";
        objectArray[98] = "\fzu \u0013\u000eY#7gr\f\ro,8\u001e>Y*|oCi\r+u=OW^c|\"r";
        objectArray[99] = "-6\u0003w$q4n\u0001l\u001b2V/\u00000`|n)\u0001z*\u001e*)@qy&,(\n;\u001b";
        objectArray[100] = "Y\u0006\r>hN_\u0004\u00019\u0002P\u000e\u0019\f'nb]]Pp\u0002\tX\u001b\u000f:kOZU\u0017@";
        objectArray[101] = "Tu\u0011h<7\u0002'@SRMN$K3v T7P!";
        objectArray[102] = "xPjH,J-\t(\u000fMHyE3P!z-\u0000c\u0006u-y\u0001jUp\u0013*IcJM";
        objectArray[103] = "\t\u001b\u000fBQU\u0001_\bDH8_O\r|WQ_Oq\u001e\u0013ETPJUVAY\u001eq";
        objectArray[104] = "-xCQ$\u0010,}\u0003[J\u0004>,\u0018F6\u0013)\u0018\u0014A6\u001f5,\u0002=4\u001b!8\u0014\\1\u0013=(y\u0003u\u0001k-CC7\u0002lC";
        objectArray[105] = "m?gl%m)6m~9U1j+b<9\u0003<n?diTu'?8ief<l*Ujf>28e-?=a[";
        objectArray[106] = "`SE\u001dI\u001a=\u0005\u0000VqDg\u0005X\u0001&\u0013=U\u0004m\u001c\u0012?\n\u0001SOZ6\u0015";
        objectArray[107] = ")H\u000fd(s.\\RzD'7Y\u001cO#;MM\u0012htu\"[YiDu,YSft2uZ\u0000\u0005z*$\u0000\u00005=s'Sc9\u007f5.J\n\u007f}{60]:;s#\n\u001dx8tM";
        objectArray[108] = ";]sp\u0003\u0005=\u00174\"lP;\u0001mv;\u0007f\\8\"l\\b\u0013ovR\u00075\u00019";
        objectArray[109] = "%7\"!6\u0011\"i& \n\u03b2\u001edzei\u0002w\"x+qx";
        objectArray[110] = "!p9MzH'}rGA\\.k)A-n~)u\u0017AT{.+\u001b\u007f\u00073'4&,\u0001zut\u0018\u007fIsjIKy\u0000!*w\u00181\t>\u0017$\u001ex[~)wVqDC";
        objectArray[111] = "NR\ny -\u0000P\u000e/\u001d ]\u0001\u000f$J~\u0006WPHo>\u0001\u000fWy|%R\u001d";
        objectArray[112] = "@u\u0018\u0014f*\u0016'I/\u0170PDrPW.?J-EJ";
        objectArray[113] = "j7Vdt\u0005m#\u000bz\u0018Wc [c\u0018Dm%Ay#\rqtY\u0005&\u0002qwT?f@rp:";
        objectArray[114] = "@\u0006Q^\u0006(F\u0004]Yl=\u001b\bTL;hKY\f P?@YSGW#\u0004\u0002";
        objectArray[115] = "\u000b\r\u007fF.\u0001T\u0010t\u0012A\u051cn\u000e!Q1]^Sw\u0014ze";
        objectArray[116] = "-!\u001banH{sJZ\u01b52)&S\"&]'yF?";
        objectArray[117] = "Z\\'kSw\u0005A,?<\u048d?C'i\u0000u\u000eFsb\u0006";
        objectArray[118] = "NAG1\r.\u001b\u0018\u0005vl,OT\u001e)\u0000\u001e\u001b\u0011N\u007fWIO\u0010G,Qw\u001cXN3l";
        objectArray[119] = "&-\u001d>\u0006-!9@ jn/)5>\fx\u001d4\u001d#\n\u0015(0\u001e\"\u0010.08\u0015!j+}*I1Pk?)N_";
        objectArray[120] = "( \u0013CD-p%A[.v|BFWS*m;\u0019Q\u0017#";
        Object[] objectArray2 = objectArray;
        objectArray[121] = "NQho4\fX\u001ai_o\u000eO@b3]Z\u000b\u001a;c\n_\b^f%c\u0019\n\u0010~_";
    }

    private static Class calcClass_564(long l, long l2) {
        Class<?> clazz = null;
        int n = ChorusControl.calcInt_757(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ChorusControl.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1692(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1693(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1694(long l, long l2) {
        int n = ChorusControl.calcInt_757(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ChorusControl.calcClass_564(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ChorusControl.calcClass_564(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ChorusControl.calcField_1692(clazz3, string2, clazz2)) != null) {
                    ChorusControl.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ChorusControl.calcField_1693(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ChorusControl.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ChorusControl.calcClass_564(973821828724097L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1692(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1693(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1694(long l, long l2) {
        int n = ChorusControl.calcInt_757(l, l2);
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
                clazz3 = ChorusControl.calcClass_564(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ChorusControl.calcClass_564(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ChorusControl.calcMethod_1692(clazz, string, clazz2, n2, classArray2)) != null) {
                        ChorusControl.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ChorusControl.calcClass_564(973821828724097L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ChorusControl.calcMethod_1693(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ChorusControl.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ChorusControl.calcClass_564(973821828724097L, 0L);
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

    private static MethodHandle calcMethodHandle_564(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'E' || c == 'p' || c == 'X' || c == '\u00cd') {
                field = ChorusControl.calcField_1694(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ChorusControl.calcMethod_1694(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_755(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ChorusControl.calcMethodHandle_564(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_849(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ChorusControl.class, "calcObject_754", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ChorusControl.class, "calcInt_756", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ChorusControl.class, "calcObject_755", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

