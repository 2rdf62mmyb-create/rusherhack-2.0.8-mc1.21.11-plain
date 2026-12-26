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
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ClientboundSetHealthPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import org.rusherhack.client.BlockPosUtil2;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.AutoReconnect;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.MinecartTNTUtil;
import org.rusherhack.client.impl.ModuleCommandUtil8;
import org.rusherhack.client.impl.NullSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil13;
import org.rusherhack.client.impl.events.game.EventPlayer;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ServerboundSetCarriedItemPacketUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final NumberSetting<Integer> numberSetting_1;
    private final NumberSetting<Float> numberSetting_2;
    private double doubleValue;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final BooleanSetting booleanSetting_8;
    private final NumberSetting<Integer> numberSetting_3;
    private final BooleanSetting booleanSetting_9;
    private final BooleanSetting booleanSetting_10;
    private final BooleanSetting booleanSetting_11;
    private double doubleValue_1;
    private final BooleanSetting booleanSetting_12;
    private final BooleanSetting booleanSetting_13;
    private final BooleanSetting booleanSetting_14;
    private final NumberSetting<Integer> numberSetting_4;
    private final BooleanSetting booleanSetting_15;
    public static ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil;
    private final NumberSetting<Integer> numberSetting_5;
    private final NumberSetting<Integer> numberSetting_6;
    private String string;
    private final NumberSetting<Float> numberSetting_7;
    private final BooleanSetting booleanSetting_16;
    private final SimpleDateFormat simpleDateFormat;
    private final BooleanSetting booleanSetting_17;
    private final NullSetting nullSetting;
    private final BooleanSetting booleanSetting_18;
    private double doubleValue_2;
    private final BooleanSetting booleanSetting_19;
    public final BooleanSetting booleanSetting_20;
    private final BooleanSetting booleanSetting_21;
    private final DecimalFormat decimalFormat;
    private final BooleanSetting booleanSetting_22;
    public boolean boolValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1611;

    private /* synthetic */ boolean lambda$onUpdate$0(ItemStack object) {
        int n;
        int[] nArray;
        block7: {
            block8: {
                block6: {
                    ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil;
                    block5: {
                        long l = longValue ^ 0x6ECAEA6B6BB6L;
                        nArray = AutoTotem.getIntArray_18();
                        ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil2 = serverboundSetCarriedItemPacketUtil3;
                        ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil3 = object;
                        object = serverboundSetCarriedItemPacketUtil2;
                        serverboundSetCarriedItemPacketUtil = serverboundSetCarriedItemPacketUtil3;
                        if (nArray != null) break block5;
                        if (serverboundSetCarriedItemPacketUtil == null) break block6;
                        serverboundSetCarriedItemPacketUtil = serverboundSetCarriedItemPacketUtil3;
                    }
                    Item class_17922 = net.minecraft.world.item.Items.ELYTRA;
                    ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil4 = serverboundSetCarriedItemPacketUtil;
                    n = ((ItemStack)serverboundSetCarriedItemPacketUtil4).method_31574(class_17922);
                    if (nArray != null) break block7;
                    if (n != 0) break block8;
                }
                return false;
            }
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil = serverboundSetCarriedItemPacketUtil3;
            n = (int)(ItemUtils.getDurability((ItemStack)serverboundSetCarriedItemPacketUtil) * 100.0f);
        }
        int n2 = (Integer)object.numberSetting_6.getValue();
        if (nArray == null) {
            if (n > n2) {
                return 5 >> 2;
            }
            n = 0;
            n2 = 1;
        }
        return n != 0;
    }

    private static /* synthetic */ boolean lambda$onUpdate$1(BlockPos class_23382) {
        long l = longValue ^ 0x42FC0020954CL;
        Minecraft class_3102 = Globals.Minecraft;
        BlockPos class_23383 = class_23382;
        ClientLevel NarrationElementOutput = class_3102.level;
        Block class_22482 = net.minecraft.world.level.block.Blocks.NETHER_PORTAL;
        BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23383);
        return ((BlockBehaviour.class_4971)class_26802).method_27852(class_22482);
    }

    /*
     * Unable to fully structure code
     */
    private void doVoid_684() {
        var1_1 = ServerboundSetCarriedItemPacketUtil.longValue ^ 94637709392253L;
        var3_2 = AutoTotem.getIntArray_18();
        if (var3_2 == null) {
            if (((Boolean)this.booleanSetting_10.getValue()).booleanValue()) {
                v0 = Globals.Minecraft;
                if (var3_2 == null) {
                    var4_3 = Globals.Minecraft;
                    var7_4 = var4_3.method_1562();
                    if (!v0.method_1548().method_1676().equals(var7_4.method_2879().name())) {
                        return;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                var10_5 = Globals.Minecraft;
                var13_6 = var10_5.player;
                var17_7 = String.valueOf(3 >> 2);
                var16_8 = var13_6.connection;
                var16_8.method_45729(var17_7);
                var20_9 = Globals.Minecraft;
                var23_10 = var20_9.player;
                7423793587113777554L ^ var1_1;
                var27_11 = new ServerboundSetCarriedItemPacket(10);
                var26_12 = var23_10.connection;
                ((ClientCommonPacketListenerImpl)var26_12).method_52787((Packet)var27_11);
                v0 = Globals.Minecraft;
            }
            var30_13 = v0;
            var33_14 = var30_13.player;
            var36_15 = var33_14.connection;
            var36_15.method_48296().method_10754();
        }
    }

    private boolean isEnabled_1406() {
        block3: {
            boolean bl;
            block2: {
                long l = longValue ^ 0x5B3E13C1B7F9L;
                int[] nArray = AutoTotem.getIntArray_18();
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                bl = ((Player)class_7462).method_7325();
                if (nArray != null) break block2;
                if (!bl && Globals.Minecraft.gameMode.method_2920() != GameType.SPECTATOR) break block3;
                bl = true;
            }
            return bl;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    private void setString(String var1_1) {
        block17: {
            block16: {
                block14: {
                    block15: {
                        var2_2 = ServerboundSetCarriedItemPacketUtil.longValue ^ 40301212694936L;
                        var4_3 = AutoTotem.getIntArray_18();
                        var6_4 = this;
                        if (var6_4.boolValue) {
                            // empty if block
                        }
                        var6_4.boolValue = 3 >> 1;
                        var9_5 = Globals.Minecraft;
                        var12_6 = var9_5.player;
                        var5_7 = ((Entity)var12_6).method_24515();
                        v0 = var6_4;
                        if (var4_3 != null) ** GOTO lbl14
                        if (((Boolean)v0.booleanSetting_19.getValue()).booleanValue()) {
                            v0 = var6_4;
lbl14:
                            // 2 sources

                            v1 = "\n" + v0.simpleDateFormat.format(new Date());
                        } else {
                            v1 = "";
                        }
                        var7_8 = v1;
                        var8_9 = var1_1;
                        6494249705152258414L ^ var2_2;
                        var1_1 = "AutoDisconnect has disconnected you because " + var8_9 + (String)var7_8;
                        3154295256880902806L ^ var2_2;
                        this = Component.method_43470((String)("[rusherhack] " + (String)var1_1));
                        v2 = Globals.Minecraft.method_1542();
                        if (var4_3 != null) break block14;
                        if (!v2) break block15;
                        var22_10 = Globals.Minecraft;
                        var26_11 = ClientLevel.DEFAULT_QUIT_MESSAGE;
                        var25_12 = var22_10.level;
                        var25_12.method_8525(var26_11);
                        Globals.Minecraft.method_52703((Screen)new GenericMessageScreen((Component)this));
                        Globals.Minecraft.method_1507((Screen)new TitleScreen());
                        v3 = var6_4;
                        break block16;
                    }
                    v3 = var6_4;
                    if (var4_3 != null) break block16;
                    v2 = (Boolean)v3.booleanSetting_16.getValue();
                }
                if (v2) {
                    var6_4.doVoid_684();
                }
                try {
                    var15_13 = Globals.Minecraft;
                    var18_14 = var15_13.player;
                    var21_15 = var18_14.connection;
                    var21_15.method_48296().method_10747((Component)this);
                    v3 = var6_4;
                }
                catch (Exception v4) {
                    900101094242569729L ^ var2_2;
                    Globals.Minecraft.method_1507((Screen)new DisconnectedScreen((Screen)new JoinMultiplayerScreen((Screen)new TitleScreen()), (Component)Component.method_43470((String)"[rusherhack] AutoDisconnect"), (Component)this));
                    v3 = var6_4;
                }
            }
            v3.sendNotification(NotificationType.DEBUG, (String)var1_1);
            v5 = (Boolean)var6_4.booleanSetting_18.getValue();
            if (var4_3 == null) {
                if (v5) {
                    7119494848152928846L ^ var2_2;
                    v6 = new Object[3];
                    v6[3 ^ 3] = var5_7.method_10263();
                    v6[3 >> 1] = var5_7.method_10264();
                    v6[2] = var5_7.method_10260();
                    var6_4.getLogger().info(String.format("AutoDisconnected at X %s Y %s Z %s", v6));
                }
                v5 = (Boolean)var6_4.booleanSetting_9.getValue();
            }
            if (var4_3 == null) {
                if (v5) {
                    var6_4.toggle();
                    var6_4.doubleValue_1 = -1.0;
                    var6_4.doubleValue_2 = -1.0;
                }
                v5 = (Boolean)var6_4.booleanSetting_20.getValue();
            }
            if (!v5) break block17;
            AutoReconnect.autoReconnect.setToggled(3 >> 2);
        }
    }

    public ServerboundSetCarriedItemPacketUtil() {
        block0: {
            long l = longValue ^ 0x6FAB91D0B5A3L;
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil = this;
            long cfr_ignored_1 = 0x7D200257077D3FFDL ^ l;
            cfr_ignored_1 = 0x7F83AFCC3C3E5C6EL ^ l;
            super("AutoDisconnect", "Automatically logs you out when you have low health", ModuleCategory.COMBAT);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil2 = this;
            long cfr_ignored_3 = 0x313548B8F53DDE79L ^ l;
            cfr_ignored_3 = 0x348E116DC4E050AEL ^ l;
            this.booleanSetting_9 = new BooleanSetting("AutoToggle", "Disable after disconnecting", 3 >> 1);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil3 = this;
            long cfr_ignored_5 = 0x317236924F782F05L ^ l;
            cfr_ignored_5 = 0x7610C613E88A11E3L ^ l;
            serverboundSetCarriedItemPacketUtil2.booleanSetting_16 = new BooleanSetting("IllegalDisconnect", "Disconnects by kicking the player from the server", 5 >> 3);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil4 = this;
            long cfr_ignored_6 = 0x1F11A899809BD2CFL ^ l;
            this.booleanSetting_22 = new BooleanSetting("AlwaysOn", 3 >> 2);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil5 = this;
            long cfr_ignored_7 = 0x22FD58276E0F0C85L ^ l;
            this.booleanSetting_10 = new BooleanSetting("DisableOnProxy", (3 & 4) != 0);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil6 = this;
            long cfr_ignored_9 = 0x700E57442B108750L ^ l;
            cfr_ignored_9 = 0x71EB65E79E0C127BL ^ l;
            this.booleanSetting_20 = new BooleanSetting("StopAutoRC", "Disable AutoReconnect", 3 >> 2);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil7 = this;
            long cfr_ignored_11 = 0x7C9F7A76A2B124A5L ^ l;
            cfr_ignored_11 = 0x367AA607FE06548L ^ l;
            this.booleanSetting_19 = new BooleanSetting("Timestamp", "Adds a timestamp to the disconnect screen", 3 >> 1);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil8 = this;
            long cfr_ignored_13 = 0x1DEA1F135F886388L ^ l;
            cfr_ignored_13 = 0xA6561858249C827L ^ l;
            this.booleanSetting_18 = new BooleanSetting("LogCoords", "Logs the coordinates you disconnected at", (3 & 4) != 0);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil9 = this;
            long cfr_ignored_14 = 0xC987025F2587FAEL ^ l;
            this.booleanSetting_3 = new BooleanSetting("Health", 5 >> 2);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil10 = this;
            long cfr_ignored_15 = 0x7CD970963A1A2C64L ^ l;
            this.numberSetting_7 = new NumberSetting<Float>("Amount", Float.valueOf(6.0f), Float.valueOf(0.0f), Float.valueOf(19.0f));
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil11 = this;
            long cfr_ignored_17 = 0x67ABADFA69758D72L ^ l;
            cfr_ignored_17 = 0x31713025E980E63L ^ l;
            this.booleanSetting_15 = new BooleanSetting("TotemCheck", "Don't disconnect if holding totem", (4 ^ 5) != 0);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil12 = this;
            long cfr_ignored_20 = 0x7576F7C82BB82D55L ^ l;
            cfr_ignored_20 = 0x1AEC52A3B14B2513L ^ l;
            cfr_ignored_20 = 0x19B87613AFAECF61L ^ l;
            this.numberSetting_1 = new NumberSetting<Integer>("Threshold", "Number of totems that must be in inventory", 4 ^ 5, 3 >> 2, 36);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil13 = this;
            long cfr_ignored_21 = 0x330EE02E787AE2C1L ^ l;
            this.booleanSetting_17 = new BooleanSetting("TotemPop", (3 ^ 3) != 0);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil14 = this;
            long cfr_ignored_22 = 0x2636EE3255C5615BL ^ l;
            this.booleanSetting_8 = new BooleanSetting("LethalCrystal", 5 >> 2);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil15 = this;
            long cfr_ignored_24 = 0x51F12D3E5CF4CED5L ^ l;
            cfr_ignored_24 = 0x44FC88AABCC1C81BL ^ l;
            this.booleanSetting_11 = new BooleanSetting("TotemCheck", "Don't disconnect if holding totem", 3 >> 2);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil16 = this;
            long cfr_ignored_25 = 0x3C2DB3204FBB3E49L ^ l;
            this.booleanSetting_2 = new BooleanSetting("Thundering", 5 >> 3);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil17 = this;
            long cfr_ignored_26 = 0x10567BAD92E9E24L ^ l;
            this.booleanSetting_5 = new BooleanSetting("Elytra", (3 & 4) != 0);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil18 = this;
            long cfr_ignored_28 = 0x1AC2AE7D06C086CBL ^ l;
            cfr_ignored_28 = 0x647B3BF891D2667FL ^ l;
            this.booleanSetting_6 = new BooleanSetting("Durability", "Log when all elytras in inventory run low", (2 & 5) != 0);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil19 = this;
            long cfr_ignored_30 = 0x35CBDF01EAF0AEF4L ^ l;
            cfr_ignored_30 = 0x69B31BC9A4C2AB0EL ^ l;
            this.numberSetting_6 = new NumberSetting<Integer>("Threshold", 5, 4 ^ 5, 99);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil20 = this;
            long cfr_ignored_32 = 0x77CB5F865EC855B1L ^ l;
            cfr_ignored_32 = 0x5C8C476E0DD41B6BL ^ l;
            this.booleanSetting = new BooleanSetting("Fireworks", "Log when fireworks run low", (3 ^ 3) != 0);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil21 = this;
            long cfr_ignored_34 = 0x79639DF82F71584DL ^ l;
            cfr_ignored_34 = 0x3666B28859A249A4L ^ l;
            this.numberSetting_5 = new NumberSetting<Integer>("Threshold", 3 >> 2, 5 >> 3, 64);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil22 = this;
            long cfr_ignored_35 = 0x6A21CF4CD3759C38L ^ l;
            this.booleanSetting_1 = new BooleanSetting("YLevel", 3 >> 2);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil23 = this;
            long cfr_ignored_39 = 0x68B9CBCEF76256E8L ^ l;
            cfr_ignored_39 = 0x1E2CDF55413513CEL ^ l;
            cfr_ignored_39 = 0x690AC285D3222753L ^ l;
            cfr_ignored_39 = 0x3E6FCB2F163E3C82L ^ l;
            this.numberSetting_4 = new NumberSetting<Integer>("Level", "Log when going below value", -128, 2 & 5, 320);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil24 = this;
            long cfr_ignored_40 = 0xA0E3CB83104FCFL ^ l;
            this.booleanSetting_12 = new BooleanSetting("Ceiling", (3 & 4) != 0);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil25 = this;
            long cfr_ignored_45 = 0xF8617B495F0CF4L ^ l;
            cfr_ignored_45 = 0x73B49BEA6E5120B2L ^ l;
            cfr_ignored_45 = 0x7AF0A85F44CC689AL ^ l;
            cfr_ignored_45 = 0x7AF0A85F44CC689AL ^ l;
            cfr_ignored_45 = 0x5FF99233F462D9A7L ^ l;
            this.numberSetting_3 = new NumberSetting<Integer>("Level", "Log when going above value", 320, 320, 1000);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil26 = this;
            long cfr_ignored_46 = 0x21607422D18B0CB9L ^ l;
            boolean bl = 3 ^ 3;
            this.nullSetting = new MinecartTNTUtil(this, "Proximity", "").calcNullSetting_12(bl, bl, (2 ^ 3) != 0, bl, 5 >> 3).calcNullSetting(3 >> 2).calcNullSetting_10((3 ^ 3) != 0).calcNullSetting_3((3 ^ 3) != 0, (3 & 4) != 0).calcNullSetting_4((3 ^ 3) != 0);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil27 = this;
            long cfr_ignored_47 = 0x6CA9CDB86D457D11L ^ l;
            this.booleanSetting_7 = new BooleanSetting("Enemies", (3 ^ 3) != 0);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil28 = this;
            long cfr_ignored_48 = 0x680FBC0D9C2A6BE4L ^ l;
            this.booleanSetting_14 = new BooleanSetting("Wardens", 5 >> 3);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil29 = this;
            long cfr_ignored_50 = 0x3C8D50552C25860BL ^ l;
            cfr_ignored_50 = 0x15BFEDC1118E78E1L ^ l;
            this.booleanSetting_13 = new BooleanSetting("Portal", "Disconnect before entering a portal", 3 >> 2);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil30 = this;
            long cfr_ignored_51 = 0x74E82E3DFAC55666L ^ l;
            this.booleanSetting_4 = new BooleanSetting("TNTMinecarts", 3 >> 2);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil31 = this;
            long cfr_ignored_52 = 0x7FD3E8BCD0227FA3L ^ l;
            this.numberSetting = new NumberSetting<Float>("Range", Float.valueOf(6.0f), Float.valueOf(0.0f), Float.valueOf(20.0f));
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil32 = this;
            long cfr_ignored_53 = 0x1185400FE5706227L ^ l;
            this.booleanSetting_21 = new BooleanSetting("Coordinates", 3 >> 2);
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil33 = this;
            long cfr_ignored_54 = 0x60ACC94B8FE7D5DAL ^ l;
            this.numberSetting_2 = new NumberSetting<Float>("Range", Float.valueOf(500.0f), Float.valueOf(0.0f), Float.valueOf(1000.0f));
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil34 = this;
            long cfr_ignored_55 = 0x7BDD7C1195C67D4BL ^ l;
            this.simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss a");
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil35 = this;
            long cfr_ignored_56 = 0x1533EDEA118F216CL ^ l;
            this.decimalFormat = new DecimalFormat("#.#");
            serverboundSetCarriedItemPacketUtil.doubleValue_2 = -1.0;
            serverboundSetCarriedItemPacketUtil.doubleValue_1 = -1.0;
            this.doubleValue = 65.0;
            this.string = null;
            ServerboundSetCarriedItemPacketUtil.serverboundSetCarriedItemPacketUtil = this;
            Setting[] settingArray = new Setting[2];
            settingArray[2 & 5] = this.numberSetting_7;
            settingArray[4 ^ 5] = this.booleanSetting_15;
            this.booleanSetting_3.addSubSettings(settingArray);
            Setting[] settingArray2 = new Setting[5 >> 2];
            settingArray2[3 & 4] = this.numberSetting_1;
            this.booleanSetting_15.addSubSettings(settingArray2);
            Setting[] settingArray3 = new Setting[4];
            settingArray3[5 >> 3] = this.booleanSetting_13;
            settingArray3[4 ^ 5] = this.booleanSetting_4;
            settingArray3[2] = this.numberSetting;
            settingArray3[3] = this.booleanSetting_21;
            this.nullSetting.addSubSettings(settingArray3);
            Setting[] settingArray4 = new Setting[2 ^ 3];
            settingArray4[3 ^ 3] = this.booleanSetting_7;
            this.nullSetting.getBooleanSetting_2().addSubSettings(settingArray4);
            Setting[] settingArray5 = new Setting[2 ^ 3];
            settingArray5[5 >> 3] = this.booleanSetting_14;
            this.nullSetting.getBooleanSetting().addSubSettings(settingArray5);
            Setting[] settingArray6 = new Setting[5 >> 2];
            settingArray6[3 ^ 3] = this.numberSetting_2;
            this.booleanSetting_21.addSubSettings(settingArray6);
            Setting[] settingArray7 = new Setting[2];
            settingArray7[3 >> 2] = this.numberSetting_4;
            settingArray7[3 >> 1] = this.booleanSetting_12;
            this.booleanSetting_1.addSubSettings(settingArray7);
            Setting[] settingArray8 = new Setting[4 ^ 5];
            settingArray8[3 >> 2] = this.numberSetting_3;
            this.booleanSetting_12.addSubSettings(settingArray8);
            Setting[] settingArray9 = new Setting[4 ^ 5];
            settingArray9[2 & 5] = this.booleanSetting_11;
            this.booleanSetting_8.addSubSettings(settingArray9);
            int[] nArray = AutoTotem.getIntArray_18();
            Setting[] settingArray10 = new Setting[2];
            settingArray10[2 & 5] = this.booleanSetting_6;
            settingArray10[3 & 5] = this.booleanSetting;
            this.booleanSetting_5.addSubSettings(settingArray10);
            Setting[] settingArray11 = new Setting[4 ^ 5];
            settingArray11[3 ^ 3] = this.numberSetting_6;
            this.booleanSetting_6.addSubSettings(settingArray11);
            Setting[] settingArray12 = new Setting[3 >> 1];
            settingArray12[2 & 5] = this.numberSetting_5;
            this.booleanSetting.addSubSettings(settingArray12);
            Setting[] settingArray13 = new Setting[2];
            settingArray13[5 >> 3] = this.booleanSetting_22;
            settingArray13[3 >> 1] = this.booleanSetting_10;
            this.booleanSetting_16.addSubSettings(settingArray13);
            long cfr_ignored_57 = 0xDEC42303C52BFA4L ^ l;
            Setting[] settingArray14 = new Setting[12];
            settingArray14[2 & 5] = this.booleanSetting_9;
            settingArray14[1] = this.booleanSetting_16;
            settingArray14[2] = this.booleanSetting_20;
            settingArray14[3] = this.booleanSetting_19;
            settingArray14[4] = this.booleanSetting_18;
            settingArray14[5] = this.booleanSetting_3;
            long cfr_ignored_58 = 0x549798FCDF5ACBAFL ^ l;
            settingArray14[6] = this.booleanSetting_17;
            long cfr_ignored_59 = 0x55306E647BAD34FFL ^ l;
            settingArray14[7] = this.booleanSetting_8;
            long cfr_ignored_60 = 0x5BC0EA114114368DL ^ l;
            settingArray14[8] = this.booleanSetting_2;
            long cfr_ignored_61 = 0x6B4C9100B8702024L ^ l;
            settingArray14[9] = this.booleanSetting_1;
            long cfr_ignored_62 = 0x216A92D67302C33BL ^ l;
            settingArray14[10] = this.booleanSetting_5;
            long cfr_ignored_63 = 0x1FB48129C2CF679EL ^ l;
            settingArray14[11] = this.nullSetting;
            this.registerSettings(settingArray14);
            int[] nArray2 = nArray;
            RusherHackAPI.getEventBus().subscribe(new VoidUtil13(this));
            if (!Setting.isEnabled_2549()) break block0;
            AutoTotem.setIntArray_18(new int[3]);
        }
    }

    public ModuleCommand getModuleCommand() {
        ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil = this;
        return new ModuleCommandUtil8(serverboundSetCarriedItemPacketUtil, serverboundSetCarriedItemPacketUtil);
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.POST, priority=-900)
    private void setEventUpdate(EventUpdate var1_4) {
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void setFloat_17(float f) {
        ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil;
        float f2;
        long l;
        block10: {
            int n;
            ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil2;
            int[] nArray;
            block9: {
                l = longValue ^ 0x2EDC7CDE9B8DL;
                nArray = AutoTotem.getIntArray_18();
                f2 = f;
                serverboundSetCarriedItemPacketUtil2 = this;
                n = ((Boolean)serverboundSetCarriedItemPacketUtil2.booleanSetting_3.getValue()).booleanValue();
                if (nArray == null) {
                    if (n == 0) return;
                    float f3 = f2 - ((Float)serverboundSetCarriedItemPacketUtil2.numberSetting_7.getValue()).floatValue();
                    n = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                }
                if (nArray == null) {
                    if (n > 0) return;
                    float f4 = f2 - 0.0f;
                    n = f4 == 0.0f ? 0 : (f4 < 0.0f ? -1 : 1);
                }
                if (nArray == null) {
                    if (n <= 0) return;
                    n = Globals.Minecraft.screen instanceof DeathScreen;
                }
                if (nArray != null) break block9;
                if (n != 0) {
                    return;
                }
                serverboundSetCarriedItemPacketUtil = serverboundSetCarriedItemPacketUtil2;
                if (nArray != null) break block10;
                n = ((Boolean)serverboundSetCarriedItemPacketUtil.booleanSetting_15.getValue()).booleanValue() ? 1 : 0;
            }
            if (n != 0) {
                boolean bl = 5 >> 2;
                boolean bl2 = 3 & 4;
                Item class_17922 = net.minecraft.world.item.Items.TOTEM_OF_UNDYING;
                int n2 = InventoryUtils.getItemCount(class_17922, bl2, bl);
                if (nArray != null) return;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                Item class_17923 = net.minecraft.world.item.Items.TOTEM_OF_UNDYING;
                if (((LivingEntity)class_7462).method_24518(class_17923) && n2 >= (Integer)serverboundSetCarriedItemPacketUtil2.numberSetting_1.getValue()) {
                    return;
                }
            }
            serverboundSetCarriedItemPacketUtil = serverboundSetCarriedItemPacketUtil2;
        }
        long cfr_ignored_2 = 0x7B2AC5717FE6F858L ^ l;
        long cfr_ignored_3 = 0x157ACA0F7965828L ^ l;
        serverboundSetCarriedItemPacketUtil.setString("you only have " + serverboundSetCarriedItemPacketUtil.decimalFormat.format(f2) + " health left");
    }

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        long l = longValue ^ 0x7D2430E63085L;
        ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil = object2;
        Object object2 = object;
        object = serverboundSetCarriedItemPacketUtil;
        ((ServerboundSetCarriedItemPacketUtil)object).doubleValue = 65.0;
    }

    private void setString_2(String object) {
        long l = longValue ^ 0x730BABCE0E6CL;
        ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil = object2;
        Object object2 = object;
        object = serverboundSetCarriedItemPacketUtil;
        ((ServerboundSetCarriedItemPacketUtil)object).string = object2;
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x3E46A19F1F82L;
        this.doubleValue = 65.0;
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x36564A76FC91L;
        return String.valueOf(this.numberSetting_7.getValue());
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block4: {
            long l = longValue ^ 0x3BA332F1BA23L;
            int[] nArray = AutoTotem.getIntArray_18();
            Packet<?> class_25962 = class_25963;
            Packet<?> class_25963 = eventPacket$Receive.getPacket();
            boolean bl = class_25963 instanceof ClientboundSetHealthPacket;
            if (nArray == null) {
                if (bl) {
                    ClientboundSetHealthPacket class_27492 = (ClientboundSetHealthPacket)class_25963;
                    Packet<?> class_25964 = class_25962;
                    if (nArray == null) {
                        if (super.isEnabled_1406()) {
                            return;
                        }
                        class_25964 = class_25962;
                    }
                    super.setFloat_17(class_27492.method_11833());
                    return;
                }
                bl = eventPacket$Receive.getPacket() instanceof ClientboundDisconnectPacket;
            }
            if (!bl) break block4;
            class_25962.boolValue = 3 >> 1;
        }
    }

    @Subscribe
    private void setEventPlayer(EventPlayer object) {
        block6: {
            Object object2;
            long l;
            block7: {
                boolean bl;
                block5: {
                    l = longValue ^ 0xD19A68C1DA9L;
                    int[] nArray = AutoTotem.getIntArray_18();
                    ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil = object3;
                    Object object3 = object;
                    object = serverboundSetCarriedItemPacketUtil;
                    bl = super.isEnabled_1406();
                    if (nArray == null) {
                        if (bl) {
                            return;
                        }
                        Object object4 = object3;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        Player class_16572 = ((EventPlayer)object4).getclass_1657();
                        bl = ((Entity)class_16572).equals((Object)class_7462);
                    }
                    if (nArray != null) break block5;
                    if (!bl) break block6;
                    object2 = object;
                    if (nArray != null) break block7;
                    bl = (Boolean)((ServerboundSetCarriedItemPacketUtil)object2).booleanSetting_17.getValue();
                }
                if (!bl) break block6;
                object2 = object;
            }
            long cfr_ignored_0 = 0x607EB38D33E3343EL ^ l;
            super.setString_2("you have popped a totem");
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ServerboundSetCarriedItemPacketUtil.longValue = VectorUtil.calcUtil3_2(-2646457548106500311L, -5891470084077896334L, MethodHandles.lookup().lookupClass()).calcLong_10(213919726071156L);
                        ServerboundSetCarriedItemPacketUtil.listOfObject = new Object[230];
                        ServerboundSetCarriedItemPacketUtil.listOfString_2 = new String[230];
                        ServerboundSetCarriedItemPacketUtil.doVoid_685();
                        ServerboundSetCarriedItemPacketUtil.map = new HashMap<K, V>(13);
                        var11 = ServerboundSetCarriedItemPacketUtil.longValue ^ 124440276457887L;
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
                        var20_3 = new String[65];
                        var18_4 = 0;
                        var17_5 = "q'1\b\u00c4)\u0098\u00df\u0084\u00e3xe\u001b\u00da\u0012\u0082\u00d5m\u001cc\u00f3\u00d9\u00c7\u00f0\u00ef\u00d7\u0012\u000f\u00a2\u00a7\u001a\u00ad\u0096>\u0013\u0080\u00df\u000b\u00f7\u00a0 \u00e62<\u0097\u00e8J{\u00a9\u0088\u00a5\u00dbw\u0000\u00c94w\u00d6\u00a7\u00c4\u00de\u00e5\u00a2(Hv4\u00cc\u00ae\u001a[Pn\u0010\u00e4\u00cd\u0084\u0006\u00d7\u0015\u008c\u008e\u0012\u00db\u00efi5js\\\u00184>_\u000e\u009d\u00beNB\f\u00fc\u00adX\u0014\u00b2@p\u00c9\u0013\u001aA\u00ff\u00fa>\u009f@GP\u00ea\\\u0097o:K\\\u00dc\u00f3\u00f5Mqa\n\u0080s;^lb\u00b8=\u00a0-.\u00f3\u008a\u0015n\u00b6\u0010\u00a0\u00e9_\u00d6\u00ed\u009a0o\u00d6\u0015$\u0012Wo\u0099\u00ec\u00dc\u00dc0JlT\u00daI\u008e\t\u00df4\u009flT0J\u00ed\u00a08\u0005\u0089\u001d\u00d1\u0088\u00e5\u0085\u009b=6m\u00bb\u00bc\u00cb\u00b1\u00afY\u00eb\u00f3\u0091\u00b6W9\u00a8r\u008d\u00ec\u000f\u0082u $\u00f6\u00ee\u00a5\u00ad\u00d8\u00aa\u0089\u00a2\u0001\u0003=\u00d60\u0097\u00f4\u000e\u00a1%\u0013\u0007\u00fcU\u007f :\u00ae\u0095<\u00e4\u00f9\u009fjBWF>8C=\u00d8:\u00b0\u0090\u00ce\u00d3\u009a\u0015.T<)4e\u009d\u00d5%2\u00f5\u00fd\u0019? `\u00a6\u0098W#}{l{\u008d\u008cJ?\u00e8\u00a2\u00dc\u0007\u00d4\u00de\u0092\u00c8\u00a0\r\u000b!^\u00f3\u00aeob\u00e4\u00e9 CA\u00f7\to\u001f\u00c2\u0001\\\u00e3~\u008ez\u00de\u00bc\u007fd[@\u00d3\u0093\u00cfm~m\u0081\tt|I\fw \u00de\u00c3\u0012\u00d26+\u00b4#Y\u0010\u0013\u0092g\u00e7\u001c\u007f\u00f1\u00da\u00b7\u007f}\u00e4\u00af\u00e9\u0002\u00b9\u0080\u009f\u00ff\u00c5S\u008f\u00101Xt\u00a1]\u0095\u00da\u00c5\t\u00fe\u009c\u00c78\\\u0001\u001cP4\u00f4.#ry\u009c\u00ef\u000bx)\u00dcv\u009aL2F\u000f'w\t\u00dfc\u00dc0\u009f\u008c.8\u00be\u00ac\u00cf\u00ef\u00b2\u00c7m\u00a5_)\u0017\u00c4+\u00c0\u00d6\u0005\u0097'\u00dcj6\u00c0\u00ca\u00fd\u00a6\u0089\u00e2\u00b9\u00c9\u00e7\u00aco\u00a5p\u00aa\u001ae\u00cc\u000b\u009b\u008aI-\u00a1\u00f1\u00b0\u00d0\u009c\u001e\u0083\u00a4H\u007f\u00f8\u0081A\u008f\u00b8oT+\u00a5\u00a92\b> \u00f7\u00c5fu!Q-\u0013*\u00f6/\u0089\u0092I$\u00ce\u00d6\u00b2%\u0006\u00b6Zu\u0019\u00e4\u0016\u00853\u00e8D\u001b^\u00b7rh\u00e8>7\u0080\u00ea\u009bV\u00dd[\u007f\u00e0\u00fe\u00e2\u00d8\u009a\u001f,\u0013\u00e2\u0092\u008f3\u0018\u00f2\u00bb\u00d6\bZ\u00af\u0005\u00db\u00b3W{\u0002\u00f6\u00df@\u00d3I2%a[\u001b\u00e9V \u00ae#[ \u0013\u00c5\u008513\u00fe\u00f6\u00a1  \u00cb\u00ab\u0087]L\u00e4Sv\u007f_o\u00ba\u00e4\u00eb\u0082\t{\u000f8\rS=i\u00f3\u00d8\u001e\u0014\u00eb\nf\u00f4\u00c6\u00a1B\u00ae>n^\u00c9Z\u00c2\u0091\u007f\u00acCy\u00e9\u00e8\u00eda\u00d3+C\u00c2\u009cF\u00efD\u00d8\u00c0\u00a9aV\u00cf6o\u00ccZ\u0083I\u00b3\u0017\u0014\n[ [\u00bd\u001d\u00bf\u00f1\u00a2\u00aa\u000b-\u00e4U\u00ec\u0080\u000e\u0081\u000bz~\u00e2L\u0087\u00ce\u00f1\u00ce)\u00e3q\u00c3\u00efB\u00f5\u00ff@i\u007fX\t\u00cc\u00d1#\u00c74\u0092A\u00f8\u00a4~`vZ\u0083\u00f15\u00f3\u00b5\u0085\u00c6wtH\u000f\u00db\u0084CR\u0093\b \u00b4?\u009c|$\t\u00ffkI\u007f\u00e9\u00cf\u00c5\u00b5|\u00c5\u0018\u00c2\u00cbf\u00b9\u00dec.pLS\f\u00b8\u0010\u00f8\u00c9#\\&;\u00ff29\u00a31\u00b47\u00e2\u0095\u00d1\u0018\u0098\u0002ir+\u00dc\u00d1M<\u0095\u00a3\u0001\u0007\u009e{\u00e43\u00a8X\u00a5\u00ff\u000ee\u00100\u00bdl7_\u0003\u00ea\u000f\u00b1\u0080K\rn,\u00b8j\u00cf\u009c\u0091\u00cd]\u000fM^\u0094\u0001\u0092\u00b55\u00ef\u0092[\u00d0]&\np\u00beq\u00e1\u0081D\u00d4\u00df$\u008f\u00da\u007f\u00a6X\u00b5\u00ca\u00f2\u008f\u00dd\u0003`Le\u0000;_@.3y]X\u0087\u00f1b'([\u00ea\u00e7\u00e7\u00ec\u00df\u00d8\u00f2\u00bf>\u00c7\u00a8\u00b3\u00e7\u0013\u00be\u00ec\u00e3\u001e\u00d3\u00d3=\u001c:\u00a3mgf%f\u00a6\u00f35OX3W\u00e8\u000f\u00df\u00bc\u009e\u00e8%\u00df\u00d9\u00bf\u00cc\u00daS\u00fd\u0019m\u00b8\u00d2\u000b\u00b9[b\u0018\u00ea\u00b2\u0007\u0011\u00f10=\u00cf\u008c\u00b3d\u00f7\u0081\u00eaB\u0018p\u00aa\u008a\u008b\u0015\u00ba\u00a8\u00d1\u00bf\u00f4\u00ee\u00b2A\u00f5\u0011Y\u008fv\u00e4xTi\u0094\u0000\u00d9F\u0088\u00e4\u001d\u00d5\u0080F_6\u0089\u00d9{\u00a8P\u00d9{jm2\u00d4\u00d7\u0095\u008a\u00be7\bu\u007f\\T}i\u001b\u007f\u00f7\u0004J[\u00fe\u00d9\u00cab0Jm\u00a7\u0081n\u001c\u0016\u00dc@=\u001d&\u0082\u00ac\u00e2\u00c9\u009b\u00f76\u0019\u00fd\u0019\u00a3\u00d9\u00b8|\u008azY0\u00d1\u00e0\u0013jo\u00b0\u00eav\u00a89\u00aa\u0019ND/\u007fs\u00a0\u009fS\u00af@\u00f28W\u00a8\u00ef\u00c7Fxkz\u00c4\u00a5`\u0085+\u00fe\u00c9\u00ae\u0018\u001a\u00bd0\u00c0\u00d6\u00a1\f\u00d6\u00b3?\u0093d\u0085\u00dc\u00f8l\u00a26R\u00fbp\u00f0\u00cc\u007f\u0091t\u000e\u009d\u00cb\u00b5X\u00f4\u0007\u00ee\u008d\u00de\u009c2\u000f\u00c1,\u0019v.H <\u0012\u0086\u00d1-\u001e\u0016T\u00e8\u00ae\u00c8R\u00cd\u0094\n\u00a5\u009d\u00db\u00a1\u009c\u00e5\u00f6I7\u0007P\u00151j\u00ad\u00a1\u00a5\u0010\u00f8S\u00b4F \u00f1\u0002\u00b3\u0093\u00ff\u00e0\u00ea\u00b5,3\u00ffP<OW\u00efc\u0098\u00aeja\u001e\u00fb\u008f\u001d\u00c8B\u009e\u00a0\u000f\u008b\u0000[\u00beNt\u0019\u00b0\u00a9^\u0007\b^\u0005\u00dc\u00d0\u0012\u00c6\u00e4\u00ac\u0088\u001cLN'\u009b\u0099\u00a2\u00e6\u00da\u00fe\u00aa/G\u00bd\u00b9s<\u00a1\u00e8\u00f8U<\u00daf\u00ad\u00b4\u00d2\u0016,\u001e\u007ff)\u0006g\u00b2$\u00b2\u0094\u00b3U \u0095\u0011FW\u00d2\u00d1\u00fa\u00d5\"\u00e8\u00d5g\u00fd+\"lF\u00d1.l\u00f5\u0097t\u0088\u00dd\u00f1\u0088ZV\u000b\u0095\u0080@\u00a4\u00f4\u0016q\u00adV\u00c9M\u0089d\u00f0\u00d0>\u00c5\u00f8\u00da\u00f4u{\u00a04\u0084\u001e\u00ea\u00bf\u000e\u00ae\u00ec\u00dc\u00b7SS\u00d1\u00b0\u00c8\u001d2\u00f7d\u00c7\u001c\u00ab\u00adG&\u0013RYu3\u00d2\u00a3\u0085\u00d4\u00e6\u000f]U>\u009f\u001b\u000e\u00f7\u00fa8\u0010\u00ec\u00c2\u00ef\u00f8J\u00d9\u0001\u0011I \u00d6\u00f0\u00be\u00cb\u0007\u001b\u00c9\u00f3\u00a3\u00f5 2:\u00a0\u007fkK\u000bZ\u001e}e\u009f\u008b\u00c2Z \u00af\u00e1\u00bbo\u00b8=\u00c4\u00e4%\u00bfOn\u0086\u001en\u001dSD \u00bda\u0095\u00d0\u00e7\u0004\u007f\u00ddsr`A\u00c7\u00f7\u00f1\u00f7x\u00c4\u00a5\u00cb\u00d1\u00dd^\u000bl,\u00e5\u00b8\u00cb@\u00c4\u00b28\u001eG\u00fdD\u00ddjd\u0085<\u00ed,\u0010\u00ac\u00d3\u00f1\u00ef\u0007b\u00a6\u0090\u00c9\u00e2\u00eaS\u008a\u00c0C*\u0087M\u0018>~\u0001\u00de\u00b2\u00e7\u0013\u00b9\u00b7\u0013\u00a1I\u00c3\u00d3\u0001\u00f7\u00d1\u00b5\u00d0\u00e8\u00a5\u0090\u0092\u00e9\t(I\\\u00be\u00ef\u0018w\u0019\u00c3\u00cf\u0019Z\u0088\u0082\u00c1\u00ecJ\u00f0\u00bc\br\u00b13\u0017d\u0080\u00a9\u0084\u00e2\u00df\u00c9B\u0018%\u0011\u00ae\u009e\u00ba\u00e2\u00d6\u00f7\u0010ld\u00f0\u00b2\u00dcy}\u0013\u0091\u0001\u00dc\u00cd\u00b68})\u0010.\u0092I\u00da\u0080\u0002\u0081\u00d3\\hr\u00da#\nQ\u001b C9#\u00d7\u0082N:\u0004\u0003\u00b3B\u00e7\u0017\u00eb\u00c9\u00c77E7G\u0093\u00a9\u00a2?\u00b9\u00ac\u0016\u0097\r6!\u000b@\u00e0v\u00c4I\u0085HN\u00ed\u0083+\"\u00d8\u00ea`s\u00a8Q\u00bc\u00a4\u0085a\u00bf\u001dk\u00b2\u000fI\u00e5\u00004\u00d7\u008d\u0086\u00e2}:\u009e\u00b1\u00efM;=\u00b2,\u00be\\\u00a2\u0003\u0004\u00ce\u00c7\u001f\u0011\u00e5\u00f0\u00bb/\u001c\u00b2\u0084q\u001d\u00fd5H\u00b5\u00af\u00e3S\u00f0\u0001>\u0000\u000b\u00ee\u009d\u001b5L\u00cd\u00bf<\u00c5\t;EF\u00a9\u00c7\u0092\u00e6\u0001DL\u00ae1\u00f0\u0012\u00baUy\u00e8\u009cK\u009eD\u00a7\u00b2\u00a8.d\u00c2r\u00d7\u0002\u007f\u00ba\u0096,\u00b4\u001c\tY\u00a4\u00f5\u00f6v_\u0011=o\u0005P\u00b3\u0015\u009e?8\u00b8\u00aan\u00b6Z1\u00f8\u00d3T\u00a7\u0093xfp8\u00c21\u00a5\u00a8]\u00d0\u00e6D\u0091\u009eu\u00c6T\u00f8\u00c6I\u00fd7\t(V\u00aa\u00f4w\u00d5\u00f0?\u00d0v\u0015\u0094\u0093G}R\u00ce\u008f\u00a8\u00d8\u00c8K \u001d\u00b6\f\u0099\u0006\u0017Y\u008f\u00cf\u0095\u0006\u00e8\u00a0\u00fbc/\u00c3\u00df\u0089\u00ae\u0015\u0018\u00869p\u00d0g\u00b2\u001a\u00d9\u00c1\u00bd\u0010\u0013\u00da\u00b0\u008d[\u00ac\u001a\u0012+d\u00af>I\u00eb\u0087BXA\u00ec\u0091N)q\u00ab\u00cdS\u00d4\u0004\u0089v\u00a0\u00f0\u001d \u0099\u0091\u000f\u00cai\u0006d\u00c4\u00bd\u00ac\u00d5\u001f\u00d5\u000b\u0006\u00d1\u008f\u00bd\u00a2%\u001a\u00ebt\u00e5\u00af\u0006<=#\u00a4\u0082\u00ba\u001fl\u00b3LGv.\u0004\u00d9E\u00cf$\u00cb)c\u00af\u00b9\b\u0011Wkgx\u000e\u00bc\u0085\u00fc\u0089\u00c0\u0012z6\u00a8\u001d\u00c8\u00d4k\u000e\u008d\u0018E\u00e9\u0004\u0083\u00c8\u0086\u00d5fb\u00f3\u0019?Z\fs\u00cfR\u00b6\u00a8\u00bf@\u0085)\u00ce\u0010m\u00d1L\u0006\u00a6\u00ba\u0016\u000b0!\u00c3R\u008f\u00b1\u008e\u0083\u0010B*\u0082\u0017\u0092\u00c2/\u008a\u008cs\u00c2\u00c7\t\u0013_\u00800\u001d\u0006\u0011\u00a7\u0097\u00a9\u0006^N\u00dd\u00b5\u0010\u008bQ\u00bc\u00a4\b\u0015N\u000e\u00ea\u00c4[0\u001f\u0016)!\u00ed\u00c7\u0004\u0015ND\u00bbM\u0087nQ\u0095\u00881\u0015H\u00a1\u0089PD8\u00d3\u00be\u00dft\u00193\u00c6\u00e3\u0083l\u00ff\u00ab\u00e4q\n\u0004\u00ee\u00ef\u0000\u00cf\u00b0\u0086=\u0012g\u009aJ\u00baJ\u00ba\u00e9\u00d5}\u00e7\u008c\u009c'\u00cc\u0096\u00a33\u00e4{\u0084h[\u00d6\u00f3\u00a9)\u00c7\u0019\u009cC\u00eex\u0010\u0013\u00beZ\u008d\u00a1)\u008e\r\u0005\"\u00c8\u00131\u00bcM\u0086\u0010\u00d33\u008c\u00a5\u00f8\u0092X6\u008a\u00bf\u001f\u0012/C\b]8\u00bb\u00f8\u0003\u009d\u0083\u00d6nn\u00c8`\u00b5\u00ec\u0000\u00af \u00bd\u008d<\u00aby\u00d5nJ\u00fa\u0004\u001da\u0007\u00ec\u00af\u00b5'J\u0017\u00aa5&\u008f\u001b\u008b\u009b\u008d\u007f\u0019CK9>>\u0083\u001d\u00a1\u00ff}\u0005.\u0010\u00b9\u00dc\u00a4%\u0011h\u0006\u00e3\u00a7\u00d7\u00c0\u00a9\u00a4Yg\u00bf r\u00ff\u00c6y\u0099\u00965\u00d7\u00c8\u0002FI\f\u001fe\u00eb]fT\r\u00e4m>\u0094\u00a6\u00db&5\u00e8\u000e\u0003) G\u008b\u00b1F\u009e\u00e0\u0010\u009d\u00af\u0080\u0018\b#\u0093\u008b\u00caKCi\u00de\u00f2\u00b6\u00b2\u00ac\u00a4\u00b6\u0014\u00f8\u00a6\u00b7\u00a5\u0002Px\u0082\u0014-\b'\u0019-\u001d/\u00f7\u00c6\u00b9\u0091\u00a0*\u00ccX\u00b4c\u00bdB\u00b7DI\u00f0\u009b\u00e1mc\u001b\u008c)\u0085\u00a2lEF\u00c3\u00c3\u00be\u00d0k\u0087\u00a3\u00f5\u0000\u00bb>\u00a9;>\u00c1\u00ea}4\u0088nIm\u00b7\u00d6\u00b3>KN\u00aelA\u00b6\u00a5\u0089\u0081cQ\u00feZv\u00c3\u00b0 rmE3k\u00030\u00c1\u00b9\u00ba\u0006d9~\u00e2\u0091\u00fan\u00c2\u00fd;\u00a9\u0081\u0095\u008c\u00b7\u00cf*\u00bb\u00d9q\u00aaX\u00dfV\u00dd\u00f9\u00e6\u0006\u00a7\u0001\u0010:\u0099\u0085\u0013$\"\u00dac\u0087;\r\u0003~\u0001\u00adc\u00e3Y\u00f4j\u000f\u0090H\u00e1\u00be-\u00c2e\\L[\u00c9Q\u0090\u008f@\u00c6\u00a3h\u00d6S_D3\u000e\u0007}\u00cb\u001b\u00f2\u0086\u00e1\u001a\u00f7\u0083\u00fb\nq\u0082\u00d9\u0087\\\u00ea\u00e1\u000b\u00c7\u001a\r\u0090\u00ac.\u0086\u0087H\u008d;\u0097#\u00a9PN\u00a2q\u00c4\u0082\u00b7Ng\u008a\u00c3\u00f56E)\u00e9\u00e6\u008b\u00ef\u00b5g\u00bc\u00e8A4\u00f7\u0001@\u0080\u00be\u000fDo*B\u00c2\u00bb:W\u0093\u00de\u00de\u00e3\u0094i\u00f6\u00e9\u0082 \u00a8\u0099:\u0019q\u0085g\u00d3\u00a7\u00bd\u00cc\u00b0\u009fh\u00a7\u00ae*Jl\u00e6h\u0093{Q\u000ec\u001bx\u00a1\u00c9\f\u00ec\u0018\u00df\u008c7H\u00b7\\+r\u00dc\u00cfX\u00fb\u00f6\u0083\u000b\u00fe\u00bc-i\u00bd\u00d5\u00a0\u00d6\u009a\u0018\u0086W\u00fe\u00ad\u00fd\u00e8>\u00c6\u00f4]@\u00e0\u00e5\u00ebL\u008a\u00e0glJ\u0012*\u00021\u0018\u00a5\u0085\u00b3\u009bJ\u00f6|#\u00d8\u00d5J\u0005\u0018&qQ\u00af\u0089\u0090;U\u0092\u00bbE \u00ef\u00ddK>\u00897(\u00d9\u009d\u0080(\u0085o\u00f2Dnl\u00c5\u0086\u00f8\u00d7\u00f9N\u00b9>KE\u009c\u00ec\u001b\u00f9\u00c6 \u0001\u00e6i\u000f\u00b3y\u00c8)\r\u0080\u00d7XL\u00a5\u00d5\u00d0'#\u00a3\u0084\n\u00ad\u00fe\u0014\u00df\u00a5\u001eA#W/r";
                        var19_6 = "q'1\b\u00c4)\u0098\u00df\u0084\u00e3xe\u001b\u00da\u0012\u0082\u00d5m\u001cc\u00f3\u00d9\u00c7\u00f0\u00ef\u00d7\u0012\u000f\u00a2\u00a7\u001a\u00ad\u0096>\u0013\u0080\u00df\u000b\u00f7\u00a0 \u00e62<\u0097\u00e8J{\u00a9\u0088\u00a5\u00dbw\u0000\u00c94w\u00d6\u00a7\u00c4\u00de\u00e5\u00a2(Hv4\u00cc\u00ae\u001a[Pn\u0010\u00e4\u00cd\u0084\u0006\u00d7\u0015\u008c\u008e\u0012\u00db\u00efi5js\\\u00184>_\u000e\u009d\u00beNB\f\u00fc\u00adX\u0014\u00b2@p\u00c9\u0013\u001aA\u00ff\u00fa>\u009f@GP\u00ea\\\u0097o:K\\\u00dc\u00f3\u00f5Mqa\n\u0080s;^lb\u00b8=\u00a0-.\u00f3\u008a\u0015n\u00b6\u0010\u00a0\u00e9_\u00d6\u00ed\u009a0o\u00d6\u0015$\u0012Wo\u0099\u00ec\u00dc\u00dc0JlT\u00daI\u008e\t\u00df4\u009flT0J\u00ed\u00a08\u0005\u0089\u001d\u00d1\u0088\u00e5\u0085\u009b=6m\u00bb\u00bc\u00cb\u00b1\u00afY\u00eb\u00f3\u0091\u00b6W9\u00a8r\u008d\u00ec\u000f\u0082u $\u00f6\u00ee\u00a5\u00ad\u00d8\u00aa\u0089\u00a2\u0001\u0003=\u00d60\u0097\u00f4\u000e\u00a1%\u0013\u0007\u00fcU\u007f :\u00ae\u0095<\u00e4\u00f9\u009fjBWF>8C=\u00d8:\u00b0\u0090\u00ce\u00d3\u009a\u0015.T<)4e\u009d\u00d5%2\u00f5\u00fd\u0019? `\u00a6\u0098W#}{l{\u008d\u008cJ?\u00e8\u00a2\u00dc\u0007\u00d4\u00de\u0092\u00c8\u00a0\r\u000b!^\u00f3\u00aeob\u00e4\u00e9 CA\u00f7\to\u001f\u00c2\u0001\\\u00e3~\u008ez\u00de\u00bc\u007fd[@\u00d3\u0093\u00cfm~m\u0081\tt|I\fw \u00de\u00c3\u0012\u00d26+\u00b4#Y\u0010\u0013\u0092g\u00e7\u001c\u007f\u00f1\u00da\u00b7\u007f}\u00e4\u00af\u00e9\u0002\u00b9\u0080\u009f\u00ff\u00c5S\u008f\u00101Xt\u00a1]\u0095\u00da\u00c5\t\u00fe\u009c\u00c78\\\u0001\u001cP4\u00f4.#ry\u009c\u00ef\u000bx)\u00dcv\u009aL2F\u000f'w\t\u00dfc\u00dc0\u009f\u008c.8\u00be\u00ac\u00cf\u00ef\u00b2\u00c7m\u00a5_)\u0017\u00c4+\u00c0\u00d6\u0005\u0097'\u00dcj6\u00c0\u00ca\u00fd\u00a6\u0089\u00e2\u00b9\u00c9\u00e7\u00aco\u00a5p\u00aa\u001ae\u00cc\u000b\u009b\u008aI-\u00a1\u00f1\u00b0\u00d0\u009c\u001e\u0083\u00a4H\u007f\u00f8\u0081A\u008f\u00b8oT+\u00a5\u00a92\b> \u00f7\u00c5fu!Q-\u0013*\u00f6/\u0089\u0092I$\u00ce\u00d6\u00b2%\u0006\u00b6Zu\u0019\u00e4\u0016\u00853\u00e8D\u001b^\u00b7rh\u00e8>7\u0080\u00ea\u009bV\u00dd[\u007f\u00e0\u00fe\u00e2\u00d8\u009a\u001f,\u0013\u00e2\u0092\u008f3\u0018\u00f2\u00bb\u00d6\bZ\u00af\u0005\u00db\u00b3W{\u0002\u00f6\u00df@\u00d3I2%a[\u001b\u00e9V \u00ae#[ \u0013\u00c5\u008513\u00fe\u00f6\u00a1  \u00cb\u00ab\u0087]L\u00e4Sv\u007f_o\u00ba\u00e4\u00eb\u0082\t{\u000f8\rS=i\u00f3\u00d8\u001e\u0014\u00eb\nf\u00f4\u00c6\u00a1B\u00ae>n^\u00c9Z\u00c2\u0091\u007f\u00acCy\u00e9\u00e8\u00eda\u00d3+C\u00c2\u009cF\u00efD\u00d8\u00c0\u00a9aV\u00cf6o\u00ccZ\u0083I\u00b3\u0017\u0014\n[ [\u00bd\u001d\u00bf\u00f1\u00a2\u00aa\u000b-\u00e4U\u00ec\u0080\u000e\u0081\u000bz~\u00e2L\u0087\u00ce\u00f1\u00ce)\u00e3q\u00c3\u00efB\u00f5\u00ff@i\u007fX\t\u00cc\u00d1#\u00c74\u0092A\u00f8\u00a4~`vZ\u0083\u00f15\u00f3\u00b5\u0085\u00c6wtH\u000f\u00db\u0084CR\u0093\b \u00b4?\u009c|$\t\u00ffkI\u007f\u00e9\u00cf\u00c5\u00b5|\u00c5\u0018\u00c2\u00cbf\u00b9\u00dec.pLS\f\u00b8\u0010\u00f8\u00c9#\\&;\u00ff29\u00a31\u00b47\u00e2\u0095\u00d1\u0018\u0098\u0002ir+\u00dc\u00d1M<\u0095\u00a3\u0001\u0007\u009e{\u00e43\u00a8X\u00a5\u00ff\u000ee\u00100\u00bdl7_\u0003\u00ea\u000f\u00b1\u0080K\rn,\u00b8j\u00cf\u009c\u0091\u00cd]\u000fM^\u0094\u0001\u0092\u00b55\u00ef\u0092[\u00d0]&\np\u00beq\u00e1\u0081D\u00d4\u00df$\u008f\u00da\u007f\u00a6X\u00b5\u00ca\u00f2\u008f\u00dd\u0003`Le\u0000;_@.3y]X\u0087\u00f1b'([\u00ea\u00e7\u00e7\u00ec\u00df\u00d8\u00f2\u00bf>\u00c7\u00a8\u00b3\u00e7\u0013\u00be\u00ec\u00e3\u001e\u00d3\u00d3=\u001c:\u00a3mgf%f\u00a6\u00f35OX3W\u00e8\u000f\u00df\u00bc\u009e\u00e8%\u00df\u00d9\u00bf\u00cc\u00daS\u00fd\u0019m\u00b8\u00d2\u000b\u00b9[b\u0018\u00ea\u00b2\u0007\u0011\u00f10=\u00cf\u008c\u00b3d\u00f7\u0081\u00eaB\u0018p\u00aa\u008a\u008b\u0015\u00ba\u00a8\u00d1\u00bf\u00f4\u00ee\u00b2A\u00f5\u0011Y\u008fv\u00e4xTi\u0094\u0000\u00d9F\u0088\u00e4\u001d\u00d5\u0080F_6\u0089\u00d9{\u00a8P\u00d9{jm2\u00d4\u00d7\u0095\u008a\u00be7\bu\u007f\\T}i\u001b\u007f\u00f7\u0004J[\u00fe\u00d9\u00cab0Jm\u00a7\u0081n\u001c\u0016\u00dc@=\u001d&\u0082\u00ac\u00e2\u00c9\u009b\u00f76\u0019\u00fd\u0019\u00a3\u00d9\u00b8|\u008azY0\u00d1\u00e0\u0013jo\u00b0\u00eav\u00a89\u00aa\u0019ND/\u007fs\u00a0\u009fS\u00af@\u00f28W\u00a8\u00ef\u00c7Fxkz\u00c4\u00a5`\u0085+\u00fe\u00c9\u00ae\u0018\u001a\u00bd0\u00c0\u00d6\u00a1\f\u00d6\u00b3?\u0093d\u0085\u00dc\u00f8l\u00a26R\u00fbp\u00f0\u00cc\u007f\u0091t\u000e\u009d\u00cb\u00b5X\u00f4\u0007\u00ee\u008d\u00de\u009c2\u000f\u00c1,\u0019v.H <\u0012\u0086\u00d1-\u001e\u0016T\u00e8\u00ae\u00c8R\u00cd\u0094\n\u00a5\u009d\u00db\u00a1\u009c\u00e5\u00f6I7\u0007P\u00151j\u00ad\u00a1\u00a5\u0010\u00f8S\u00b4F \u00f1\u0002\u00b3\u0093\u00ff\u00e0\u00ea\u00b5,3\u00ffP<OW\u00efc\u0098\u00aeja\u001e\u00fb\u008f\u001d\u00c8B\u009e\u00a0\u000f\u008b\u0000[\u00beNt\u0019\u00b0\u00a9^\u0007\b^\u0005\u00dc\u00d0\u0012\u00c6\u00e4\u00ac\u0088\u001cLN'\u009b\u0099\u00a2\u00e6\u00da\u00fe\u00aa/G\u00bd\u00b9s<\u00a1\u00e8\u00f8U<\u00daf\u00ad\u00b4\u00d2\u0016,\u001e\u007ff)\u0006g\u00b2$\u00b2\u0094\u00b3U \u0095\u0011FW\u00d2\u00d1\u00fa\u00d5\"\u00e8\u00d5g\u00fd+\"lF\u00d1.l\u00f5\u0097t\u0088\u00dd\u00f1\u0088ZV\u000b\u0095\u0080@\u00a4\u00f4\u0016q\u00adV\u00c9M\u0089d\u00f0\u00d0>\u00c5\u00f8\u00da\u00f4u{\u00a04\u0084\u001e\u00ea\u00bf\u000e\u00ae\u00ec\u00dc\u00b7SS\u00d1\u00b0\u00c8\u001d2\u00f7d\u00c7\u001c\u00ab\u00adG&\u0013RYu3\u00d2\u00a3\u0085\u00d4\u00e6\u000f]U>\u009f\u001b\u000e\u00f7\u00fa8\u0010\u00ec\u00c2\u00ef\u00f8J\u00d9\u0001\u0011I \u00d6\u00f0\u00be\u00cb\u0007\u001b\u00c9\u00f3\u00a3\u00f5 2:\u00a0\u007fkK\u000bZ\u001e}e\u009f\u008b\u00c2Z \u00af\u00e1\u00bbo\u00b8=\u00c4\u00e4%\u00bfOn\u0086\u001en\u001dSD \u00bda\u0095\u00d0\u00e7\u0004\u007f\u00ddsr`A\u00c7\u00f7\u00f1\u00f7x\u00c4\u00a5\u00cb\u00d1\u00dd^\u000bl,\u00e5\u00b8\u00cb@\u00c4\u00b28\u001eG\u00fdD\u00ddjd\u0085<\u00ed,\u0010\u00ac\u00d3\u00f1\u00ef\u0007b\u00a6\u0090\u00c9\u00e2\u00eaS\u008a\u00c0C*\u0087M\u0018>~\u0001\u00de\u00b2\u00e7\u0013\u00b9\u00b7\u0013\u00a1I\u00c3\u00d3\u0001\u00f7\u00d1\u00b5\u00d0\u00e8\u00a5\u0090\u0092\u00e9\t(I\\\u00be\u00ef\u0018w\u0019\u00c3\u00cf\u0019Z\u0088\u0082\u00c1\u00ecJ\u00f0\u00bc\br\u00b13\u0017d\u0080\u00a9\u0084\u00e2\u00df\u00c9B\u0018%\u0011\u00ae\u009e\u00ba\u00e2\u00d6\u00f7\u0010ld\u00f0\u00b2\u00dcy}\u0013\u0091\u0001\u00dc\u00cd\u00b68})\u0010.\u0092I\u00da\u0080\u0002\u0081\u00d3\\hr\u00da#\nQ\u001b C9#\u00d7\u0082N:\u0004\u0003\u00b3B\u00e7\u0017\u00eb\u00c9\u00c77E7G\u0093\u00a9\u00a2?\u00b9\u00ac\u0016\u0097\r6!\u000b@\u00e0v\u00c4I\u0085HN\u00ed\u0083+\"\u00d8\u00ea`s\u00a8Q\u00bc\u00a4\u0085a\u00bf\u001dk\u00b2\u000fI\u00e5\u00004\u00d7\u008d\u0086\u00e2}:\u009e\u00b1\u00efM;=\u00b2,\u00be\\\u00a2\u0003\u0004\u00ce\u00c7\u001f\u0011\u00e5\u00f0\u00bb/\u001c\u00b2\u0084q\u001d\u00fd5H\u00b5\u00af\u00e3S\u00f0\u0001>\u0000\u000b\u00ee\u009d\u001b5L\u00cd\u00bf<\u00c5\t;EF\u00a9\u00c7\u0092\u00e6\u0001DL\u00ae1\u00f0\u0012\u00baUy\u00e8\u009cK\u009eD\u00a7\u00b2\u00a8.d\u00c2r\u00d7\u0002\u007f\u00ba\u0096,\u00b4\u001c\tY\u00a4\u00f5\u00f6v_\u0011=o\u0005P\u00b3\u0015\u009e?8\u00b8\u00aan\u00b6Z1\u00f8\u00d3T\u00a7\u0093xfp8\u00c21\u00a5\u00a8]\u00d0\u00e6D\u0091\u009eu\u00c6T\u00f8\u00c6I\u00fd7\t(V\u00aa\u00f4w\u00d5\u00f0?\u00d0v\u0015\u0094\u0093G}R\u00ce\u008f\u00a8\u00d8\u00c8K \u001d\u00b6\f\u0099\u0006\u0017Y\u008f\u00cf\u0095\u0006\u00e8\u00a0\u00fbc/\u00c3\u00df\u0089\u00ae\u0015\u0018\u00869p\u00d0g\u00b2\u001a\u00d9\u00c1\u00bd\u0010\u0013\u00da\u00b0\u008d[\u00ac\u001a\u0012+d\u00af>I\u00eb\u0087BXA\u00ec\u0091N)q\u00ab\u00cdS\u00d4\u0004\u0089v\u00a0\u00f0\u001d \u0099\u0091\u000f\u00cai\u0006d\u00c4\u00bd\u00ac\u00d5\u001f\u00d5\u000b\u0006\u00d1\u008f\u00bd\u00a2%\u001a\u00ebt\u00e5\u00af\u0006<=#\u00a4\u0082\u00ba\u001fl\u00b3LGv.\u0004\u00d9E\u00cf$\u00cb)c\u00af\u00b9\b\u0011Wkgx\u000e\u00bc\u0085\u00fc\u0089\u00c0\u0012z6\u00a8\u001d\u00c8\u00d4k\u000e\u008d\u0018E\u00e9\u0004\u0083\u00c8\u0086\u00d5fb\u00f3\u0019?Z\fs\u00cfR\u00b6\u00a8\u00bf@\u0085)\u00ce\u0010m\u00d1L\u0006\u00a6\u00ba\u0016\u000b0!\u00c3R\u008f\u00b1\u008e\u0083\u0010B*\u0082\u0017\u0092\u00c2/\u008a\u008cs\u00c2\u00c7\t\u0013_\u00800\u001d\u0006\u0011\u00a7\u0097\u00a9\u0006^N\u00dd\u00b5\u0010\u008bQ\u00bc\u00a4\b\u0015N\u000e\u00ea\u00c4[0\u001f\u0016)!\u00ed\u00c7\u0004\u0015ND\u00bbM\u0087nQ\u0095\u00881\u0015H\u00a1\u0089PD8\u00d3\u00be\u00dft\u00193\u00c6\u00e3\u0083l\u00ff\u00ab\u00e4q\n\u0004\u00ee\u00ef\u0000\u00cf\u00b0\u0086=\u0012g\u009aJ\u00baJ\u00ba\u00e9\u00d5}\u00e7\u008c\u009c'\u00cc\u0096\u00a33\u00e4{\u0084h[\u00d6\u00f3\u00a9)\u00c7\u0019\u009cC\u00eex\u0010\u0013\u00beZ\u008d\u00a1)\u008e\r\u0005\"\u00c8\u00131\u00bcM\u0086\u0010\u00d33\u008c\u00a5\u00f8\u0092X6\u008a\u00bf\u001f\u0012/C\b]8\u00bb\u00f8\u0003\u009d\u0083\u00d6nn\u00c8`\u00b5\u00ec\u0000\u00af \u00bd\u008d<\u00aby\u00d5nJ\u00fa\u0004\u001da\u0007\u00ec\u00af\u00b5'J\u0017\u00aa5&\u008f\u001b\u008b\u009b\u008d\u007f\u0019CK9>>\u0083\u001d\u00a1\u00ff}\u0005.\u0010\u00b9\u00dc\u00a4%\u0011h\u0006\u00e3\u00a7\u00d7\u00c0\u00a9\u00a4Yg\u00bf r\u00ff\u00c6y\u0099\u00965\u00d7\u00c8\u0002FI\f\u001fe\u00eb]fT\r\u00e4m>\u0094\u00a6\u00db&5\u00e8\u000e\u0003) G\u008b\u00b1F\u009e\u00e0\u0010\u009d\u00af\u0080\u0018\b#\u0093\u008b\u00caKCi\u00de\u00f2\u00b6\u00b2\u00ac\u00a4\u00b6\u0014\u00f8\u00a6\u00b7\u00a5\u0002Px\u0082\u0014-\b'\u0019-\u001d/\u00f7\u00c6\u00b9\u0091\u00a0*\u00ccX\u00b4c\u00bdB\u00b7DI\u00f0\u009b\u00e1mc\u001b\u008c)\u0085\u00a2lEF\u00c3\u00c3\u00be\u00d0k\u0087\u00a3\u00f5\u0000\u00bb>\u00a9;>\u00c1\u00ea}4\u0088nIm\u00b7\u00d6\u00b3>KN\u00aelA\u00b6\u00a5\u0089\u0081cQ\u00feZv\u00c3\u00b0 rmE3k\u00030\u00c1\u00b9\u00ba\u0006d9~\u00e2\u0091\u00fan\u00c2\u00fd;\u00a9\u0081\u0095\u008c\u00b7\u00cf*\u00bb\u00d9q\u00aaX\u00dfV\u00dd\u00f9\u00e6\u0006\u00a7\u0001\u0010:\u0099\u0085\u0013$\"\u00dac\u0087;\r\u0003~\u0001\u00adc\u00e3Y\u00f4j\u000f\u0090H\u00e1\u00be-\u00c2e\\L[\u00c9Q\u0090\u008f@\u00c6\u00a3h\u00d6S_D3\u000e\u0007}\u00cb\u001b\u00f2\u0086\u00e1\u001a\u00f7\u0083\u00fb\nq\u0082\u00d9\u0087\\\u00ea\u00e1\u000b\u00c7\u001a\r\u0090\u00ac.\u0086\u0087H\u008d;\u0097#\u00a9PN\u00a2q\u00c4\u0082\u00b7Ng\u008a\u00c3\u00f56E)\u00e9\u00e6\u008b\u00ef\u00b5g\u00bc\u00e8A4\u00f7\u0001@\u0080\u00be\u000fDo*B\u00c2\u00bb:W\u0093\u00de\u00de\u00e3\u0094i\u00f6\u00e9\u0082 \u00a8\u0099:\u0019q\u0085g\u00d3\u00a7\u00bd\u00cc\u00b0\u009fh\u00a7\u00ae*Jl\u00e6h\u0093{Q\u000ec\u001bx\u00a1\u00c9\f\u00ec\u0018\u00df\u008c7H\u00b7\\+r\u00dc\u00cfX\u00fb\u00f6\u0083\u000b\u00fe\u00bc-i\u00bd\u00d5\u00a0\u00d6\u009a\u0018\u0086W\u00fe\u00ad\u00fd\u00e8>\u00c6\u00f4]@\u00e0\u00e5\u00ebL\u008a\u00e0glJ\u0012*\u00021\u0018\u00a5\u0085\u00b3\u009bJ\u00f6|#\u00d8\u00d5J\u0005\u0018&qQ\u00af\u0089\u0090;U\u0092\u00bbE \u00ef\u00ddK>\u00897(\u00d9\u009d\u0080(\u0085o\u00f2Dnl\u00c5\u0086\u00f8\u00d7\u00f9N\u00b9>KE\u009c\u00ec\u001b\u00f9\u00c6 \u0001\u00e6i\u000f\u00b3y\u00c8)\r\u0080\u00d7XL\u00a5\u00d5\u00d0'#\u00a3\u0084\n\u00ad\u00fe\u0014\u00df\u00a5\u001eA#W/r".length();
                        var16_7 = 40;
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
                            var20_3[var18_4++] = ServerboundSetCarriedItemPacketUtil.calcString_615(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0004\"\u00aeqt.\u0085\u00a3\u00fb;\u007f\u008afk\u00e70 lg\u00e8!?\u00ef8&\u008a#\u001f5\u0001V0\u00841\u00bc\u00da\u0004/\u00e3m\u0090\u00f6\u0085\u008b\u00cf\u00b4\u00deT/";
                            var19_6 = "\u0004\"\u00aeqt.\u0085\u00a3\u00fb;\u007f\u008afk\u00e70 lg\u00e8!?\u00ef8&\u008a#\u001f5\u0001V0\u00841\u00bc\u00da\u0004/\u00e3m\u0090\u00f6\u0085\u008b\u00cf\u00b4\u00deT/".length();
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
                            var20_3[var18_4++] = ServerboundSetCarriedItemPacketUtil.calcString_615(var21_9).intern();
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
                ServerboundSetCarriedItemPacketUtil.listOfString = var20_3;
                ServerboundSetCarriedItemPacketUtil.listOfString_1 = new String[65];
                ServerboundSetCarriedItemPacketUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[15];
                var3_13 = 0;
                var4_14 = "F\u00b1~F\"]\u00c2\u00e2E\u0003\u00f2Sn\u000f\u00cc(\u00eb\u00a00\u00c60;\u00eb\u00df$\u0090\u00ce\u00e3\u00e0\u00a6\u00aa\u00f3T&\u009c\u001d\u00804\u00fe\u00a6\u00e0\u00c1]\u00c02F\u008e\u001aW!\u00a5(\u00e3\u008e\u00f5r\u00ef\u00ad\u00b2\u00ff\u00e3u\u00f11@\u00fd\u00cd\u0083\u00efI:\u00f0\bv#\u00d5h\u007f\u008e\u00a0\u009f\u0000\b\u0003\u008f\u009dz\u00a2,\u0092\u008f+@\u00c36N+n\u00ec<\u00bf$\u00e0|";
                var5_15 = "F\u00b1~F\"]\u00c2\u00e2E\u0003\u00f2Sn\u000f\u00cc(\u00eb\u00a00\u00c60;\u00eb\u00df$\u0090\u00ce\u00e3\u00e0\u00a6\u00aa\u00f3T&\u009c\u001d\u00804\u00fe\u00a6\u00e0\u00c1]\u00c02F\u008e\u001aW!\u00a5(\u00e3\u008e\u00f5r\u00ef\u00ad\u00b2\u00ff\u00e3u\u00f11@\u00fd\u00cd\u0083\u00efI:\u00f0\bv#\u00d5h\u007f\u008e\u00a0\u009f\u0000\b\u0003\u008f\u009dz\u00a2,\u0092\u008f+@\u00c36N+n\u00ec<\u00bf$\u00e0|".length();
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
                    var4_14 = "\u0014\u00a1y%\u00cf\u00a6\u0090\u009b\u00b8\u0015]\u00f6\u0010\u00ef\u00e2\u00ed";
                    var5_15 = "\u0014\u00a1y%\u00cf\u00a6\u0090\u009b\u00b8\u0015]\u00f6\u0010\u00ef\u00e2\u00ed".length();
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
        ServerboundSetCarriedItemPacketUtil.listOfLong = var6_12;
        ServerboundSetCarriedItemPacketUtil.listOfInteger = new Integer[15];
        ServerboundSetCarriedItemPacketUtil.listOfString[0] = "\u00bem\u0081{\u00c1S$k\u00c6\u00f2\u00c5=4`,\u00f9x\u0082\u00efxBA\u00d7\u00d4";
        ServerboundSetCarriedItemPacketUtil.listOfString[7] = "i\u00cf)\u00b6\u00d6\u00a3\u00d6z\u00e2u$\u00bb\u00c0B%\t";
        ServerboundSetCarriedItemPacketUtil.listOfString[9] = "4vv\u0087t\u00be\u00cd\u008e\u00e0\u00bf\u00ec0\u00ea\u009d\u00ebg";
        ServerboundSetCarriedItemPacketUtil.listOfString[14] = "\u00a5r\u00df\u00f24E\u00c7^\u00f7\u00c0\u00c6`\u00f2\u00de\u00c4\u008d";
        ServerboundSetCarriedItemPacketUtil.listOfString[18] = "\u00bd\u00deu\u00c8\u00e3\u00e9\u00c4\u0084";
        ServerboundSetCarriedItemPacketUtil.listOfString[34] = "!\u00a39\u00c2\u00efv\u00b6\u0081";
        ServerboundSetCarriedItemPacketUtil.listOfString[36] = "\u00ca\u0091\u00ba`\u00c2\u00cfM\u008b\u00e5\u008b\u0090\u00c9\u00d2n$\u009a";
        ServerboundSetCarriedItemPacketUtil.listOfString[40] = "\u00ba\u0098B:\u00af\u0080\u00e8\u00d5T\u00a7L&\u00a8\u00ca\n+";
        ServerboundSetCarriedItemPacketUtil.listOfString[45] = "\u00f9\u0098\u00ea\u008fU\u00c2#\u00ad";
        ServerboundSetCarriedItemPacketUtil.listOfString[48] = "\n'`\u00d3x\u00b8\u00b6\u00ba";
        ServerboundSetCarriedItemPacketUtil.listOfString[49] = "\u007f\u00fa\u00dbBw\u00ffL\u00c9";
        ServerboundSetCarriedItemPacketUtil.listOfString[55] = ">\u00c1\u00e1\u00be#4\u00d7\u008f\u0082\u00ea|a\u00d1\u009c\u00e50";
        ServerboundSetCarriedItemPacketUtil.listOfString[57] = "+\u00c6\u00e5\u00d0\u00f2C\u00936/\u00b4\u00a4K\u009b\u00c0\u00f4\u00d9\u00d8&\u00c0\u00c1FG\u00a4n\u00e5\u008ad\u0088l6b\u00f5\u008f\u00c1\u00abB8\"\"\u00feS0\u00e4\u00deg\n\u00c6\u00ef";
        ServerboundSetCarriedItemPacketUtil.listOfString[61] = "l\u00fa]\u00b9*\u00d0J\u00ef+\u0089\u00ce\u0085G\u00d2B\u00cc";
        ServerboundSetCarriedItemPacketUtil.listOfString[62] = "H\u00ab\u00db\u00af2\u00e7\u00f1Y\u00cd!4\u00cb\u00a5E\u00f9\u00e1";
        ServerboundSetCarriedItemPacketUtil.listOfString[63] = "I\u00e6\u00a2\u00f8p\u0095\u009d[";
        ServerboundSetCarriedItemPacketUtil.listOfString_2[4] = "java/lang/Boolean";
        ServerboundSetCarriedItemPacketUtil.listOfString_2[6] = "java/lang/Float";
        ServerboundSetCarriedItemPacketUtil.listOfString_2[9] = "java/lang/Void";
        ServerboundSetCarriedItemPacketUtil.listOfString_2[15] = "java/lang/Integer";
        ServerboundSetCarriedItemPacketUtil.listOfString_2[22] = "java/lang/Double";
        ServerboundSetCarriedItemPacketUtil.listOfString_2[58] = "java/lang/Character";
    }

    private static Exception calcException_8(Exception exception) {
        return exception;
    }

    private static String calcString_615(byte[] byArray) {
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

    private static String calcString_616(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4421;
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
            ServerboundSetCarriedItemPacketUtil.listOfString_1[n2] = ServerboundSetCarriedItemPacketUtil.calcString_615(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_820(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ServerboundSetCarriedItemPacketUtil.calcString_616(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_925(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_822(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x344;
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
            ServerboundSetCarriedItemPacketUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_823(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ServerboundSetCarriedItemPacketUtil.calcInt_822(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_926(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_824(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 19;
            case 2 -> 22;
            case 3 -> 48;
            case 4 -> 12;
            case 5 -> 44;
            case 6 -> 62;
            case 7 -> 8;
            case 8 -> 63;
            case 9 -> 57;
            case 10 -> 59;
            case 11 -> 5;
            case 12 -> 49;
            case 13 -> 61;
            case 14 -> 24;
            case 15 -> 33;
            case 16 -> 42;
            case 17 -> 15;
            case 18 -> 16;
            case 19 -> 40;
            case 20 -> 47;
            case 21 -> 32;
            case 22 -> 4;
            case 23 -> 1;
            case 24 -> 34;
            case 25 -> 6;
            case 26 -> 30;
            case 27 -> 27;
            case 28 -> 3;
            case 29 -> 23;
            case 30 -> 46;
            case 31 -> 2;
            case 32 -> 58;
            case 33 -> 10;
            case 34 -> 37;
            case 35 -> 53;
            case 36 -> 26;
            case 37 -> 38;
            case 38 -> 60;
            case 39 -> 54;
            case 40 -> 17;
            case 41 -> 55;
            case 42 -> 9;
            case 43 -> 45;
            case 44 -> 52;
            case 45 -> 13;
            case 46 -> 18;
            case 47 -> 28;
            case 48 -> 41;
            case 49 -> 43;
            case 50 -> 20;
            case 51 -> 36;
            case 52 -> 0;
            case 53 -> 35;
            case 54 -> 39;
            case 55 -> 29;
            case 56 -> 21;
            case 57 -> 14;
            case 58 -> 31;
            case 59 -> 51;
            case 60 -> 56;
            case 61 -> 50;
            case 62 -> 7;
            default -> 11;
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
        ServerboundSetCarriedItemPacketUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_685() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "W =\u0006e!K:?Z\u007f5[9tK{=]<.\u0006~9H>t\u0251";
        objectArray[1] = "L\nl#-aG\u0005}lFuE\u000ej6jbH";
        objectArray[2] = "OJ(\u0013%\u0007SP*O?\u0013CSa^;\u001bEV;\u00136\u0002I\u0016*K2\u001cTKaS2\u0006WW=Vy7V]!I\u0007\u0013CS*I";
        objectArray[3] = "\u001dK\u00151\u0015\u0015\u001dK\u0002m\u0019\u001a\u0007\u0000\u0002s\u0019\u000f\u0000qS*AJ";
        objectArray[4] = Boolean.TYPE;
        ServerboundSetCarriedItemPacketUtil.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "4K\u001dc\u001d-4K\n?\u0011\".\u0000\n!\u00117)q[zD}";
        objectArray[6] = Float.TYPE;
        ServerboundSetCarriedItemPacketUtil.listOfString_2[6] = "java/lang/Float";
        objectArray[7] = "DN0F-=XT2\u001a7)HWy\u000b3!NR#F6%[Py\u01c5";
        objectArray[8] = ">D";
        objectArray[9] = Void.TYPE;
        ServerboundSetCarriedItemPacketUtil.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "0>\u0002\r\u0005\u001a,$\u0000Q\u001f\u000e<'K@\u0018\u001d:b\u0016F\u0003\u001b6\"\u0002\r9\u001a2.\u0000Q$\n+8\fM\u0010";
        objectArray[11] = "%\u0011[5\u001e79\u000bYi\u0004#)\b\u0012x\u00030/MO~\u00186#\r[5.-%\u000fYz\u0002\u0011/\u0017Hr\u0002%";
        objectArray[12] = "\nR{\u00128\"\u0016HyN\"6\u0006K2_%%\u0000\u000eoY>#\fN{\u0012\u00192\u0011TuR-";
        objectArray[13] = ",$S\t_e\u0005\u001dO\u0013]9\u001f\t_\u0010\u0016(\u0018\u001aYUK.\u0003\u001cU\u0015_e$\rH\u000fQ%\u0010S";
        objectArray[14] = "\u001e\u0016.\bS[\u0015\u0019?G4Y\u0000\u0012?\f\u000f";
        objectArray[15] = Integer.TYPE;
        ServerboundSetCarriedItemPacketUtil.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "x\u00023E\n)d\u00181\u0019\u0010=t\u001bz\b\u00145r\u001e E\u0019,~^2\u000e\u0019(b\u00021E\u00153s\u00058\u000eV\u0011x\u0014!\u0007\u001d\u001fv\u00041\f\u0017.n";
        objectArray[17] = "\u0004s45{P\u0018i6iaD\bj}xeL\u000eo'5`H\u001bm}\u021c";
        objectArray[18] = "XFt\u001eo-D\\vBu9T_=Sq1RZg\u001e|(^\u001aAEn0RF[Q~3vdZ";
        objectArray[19] = "\t&\u0002\u0019=I\u0015<\u0000E']\u0005?KT N\u0003z\u0000A*R\u0012z,r9Y\b 'B<";
        objectArray[20] = "\u0018w|~\u0010M\u0013xm1mU\u0000\u007fdx";
        objectArray[21] = "#n";
        objectArray[22] = Double.TYPE;
        ServerboundSetCarriedItemPacketUtil.listOfString_2[22] = "java/lang/Double";
        objectArray[23] = "(\u0010\u0001_ud#\u001f\u0010\u0010\u0019g-\u001d\u0012_5";
        objectArray[24] = "\t\u001a*\u0003*+\u0015\u0000(_0?\u0005\u0003cN7,\u0003F8Y12\u0015F\u001bH*-\u000f\u0007#";
        objectArray[25] = "z\u001aq~<`f\u0000s\"&tv\u000383\"|p\u0006b~/e|Fd5 qp\u001a8\u0014<tb%y4+";
        objectArray[26] = "\u0016ZS:3N\u001dUBuR@\u0016^F/";
        objectArray[27] = "\u001d]_v?\b\u0001G]*%\u001c\u0011D\u0016;!\u0014\u0017ALv,\r\u001b\u0001^=,\t\u0007]]v \u0012\u0016ZT=c0\u001dKM4(";
        objectArray[28] = "\u0006k\u001a#E#/R\u00069G\u007f5F\u0016:\fn2U\u0010\u007fQh)S\u001c?E#\u000eB\u0001%Kc:\u001c";
        objectArray[29] = "#\r<\"\fz(\u0002-mdz&\r>";
        objectArray[30] = "({S\u0015\u001c^4aQI\u0006J$b\u001aX\u0002B\"g@\u0015\u0007F7e\u001a\u010e";
        objectArray[31] = "\"2\u0001\u000eAz\"2\u0016RMu8y\u0016LM`?\bB\u0014\u001a";
        objectArray[32] = "yTZ# FyTM\u007f,Ic\u001fMa,\\dn\u001c>~\u0017";
        objectArray[33] = "1t#\u001aw\u007f-n!Fmk=mjWic;h0\u001adz7(\"Qd~+t!\u001ahe:s(Q+^1a#X`k<j!yjn+j!";
        objectArray[34] = "L6j\u001e,+L6}B $V}}\\ 1Q\f-\u0001q";
        objectArray[35] = "b\u000e\u000f\u001d:'b\u000e\u0018A6(xE\u0018_6=\u007f4M\u0000o";
        objectArray[36] = "2,$F\n+2,3\u001a\u0006$(g3\u0004\u00061/\u0016b]Qs";
        objectArray[37] = " 6\u001e)Pb<,\u001cuJv,/WdMe*j\u0015hEp&*\u001e)k[ #\u001ebP";
        objectArray[38] = "\u0016<OD0W\u0019%M\u000bMJ\u0011-U@ZB\b8\u007fJlN\u001d)";
        objectArray[39] = "\u000fC]n\u0012}\u0011KG!xi\u0011G";
        objectArray[40] = "M9VkX^M9A7TQWrA)TDP\u0003\u0017w\u0000\u0007";
        objectArray[41] = "\"q%\r,\u001a>k'Q6\u000e.hl@1\u001d(-,L*\u0006+j!B*\u0006\"mlm1\u001b$e+@?\u001b$l,w'\u001f(";
        objectArray[42] = "\u001a$_)\u0010!\u001a$Hu\u001c.\u0000oHk\u001c;\u0007\u001e\u001f4J";
        objectArray[43] = "V\u0013Pi\u0002oJ\tR5\u0018{Z\n\u0019$\u001fh\\O[(\u0017}P\u000fPi9VV\u0006";
        objectArray[44] = "'\u0010W&){'\u0010@z%t=[@d%a:*\u0015;p";
        objectArray[45] = "*RD/6\u0013*RSs:\u001c0\u0019Sm:\t7h\u00024hO";
        objectArray[46] = "Bc\u001b\b4%7C\u0010\u0007%jVM\u001b\f!0\"";
        objectArray[47] = "3\\\u0015^;\u0005/F\u0017\u0002!\u0011?E\\\u0013%\u00199@\u0006^(\u00005\u00005\u001c&\u0012=B\u0001";
        objectArray[48] = "\u001c^\u0012B}U\u001c^\u0005\u001eqZ\u0006\u0015\u0005\u0000qO\u0001dWT \u000e";
        objectArray[49] = "\\)d<+k\\)s`'dFbs~'qA\u0013!%\u007f0";
        objectArray[50] = "e>YIQqy$[\u0015Kei'\u0010\u0004Omo\"JIBtcbK\u0013Jhybw\u0013Fi_8W\u000bP";
        objectArray[51] = "&\u001cnU{o&\u001cy\tw`<Wy\u0017wu;&+L/?";
        objectArray[52] = "\u0016\u0013s\u0017&\u0000\n\tqK<\u0014\u001a\n:Z8\u001c\u001c\u000f`\u00175\u0005\u0010Or\\5\u0001\f\u0013q\u00177\u001a\u0014\fuW0[4\u000epL8\u0010:\u000eyT5\u001b\u001d";
        objectArray[53] = "\nkNo\"\u0007\nkY3.\b\u0010 Y-.\u001d\u0017Q\bww^";
        objectArray[54] = "[ZY,\u000f|[ZNp\u0003sA\u0011Nn\u0003fF`\u001f0V#";
        objectArray[55] = "\u0011U\n\u0005>k\u0011U\u001dY2d\u000b\u001e\u001dG2q\foL\u0019g:";
        objectArray[56] = "B`7FkaKn4\u000f(oT{2\u0004ol\u000fH;\u0005c^S`<\u0001jk";
        objectArray[57] = "\ro%\fa\u0017\ro2Pm\u0018\u0017$2Nm\r\u0010Ub\u0010<";
        objectArray[58] = Character.TYPE;
        ServerboundSetCarriedItemPacketUtil.listOfString_2[58] = "java/lang/Character";
        objectArray[59] = "\u001eI}?p,\u0002S\u007fcj8\u0012P4rn0\u0014Un?c)\u0018\u0015oek5\u0002\u0015S\u007ft<\u001fOuc{\f\u0005Rvb";
        objectArray[60] = "\u000b2JKo:\u0017(H\u0017u.\u0007+\u0003\u0006q&\u0001.YK_";
        objectArray[61] = "\\&\u001eWa<\\&\t\u000bm3Fm\t\u0015m&A\u001cXM?";
        objectArray[62] = "\n\u001a'\u0005iC\u0014\u0012=J\u000b_\u0013\u000f";
        objectArray[63] = "!4\u00073\u0017\u001d?<\u001d|p\u001c.'\u0010&V\u001a";
        objectArray[64] = "\u0012\u001b\u0010lT{\u0012\u001b\u00070Xt\bP\u0007.Xa\u000f!Uq\t&";
        objectArray[65] = "B\u0000G&M\u0019B\u0000PzA\u0016XKPdA\u0003_:\u0002:\u0019G";
        objectArray[66] = "oD\u0002OlyqL\u0018\u0000$ykF\u0000G-b+u\u0006K&efD\u0000K";
        objectArray[67] = ",.qM[\u001804s\u0011A\f 78\u0000E\u0004&2bMH\u001d*rc\u0017@\u00010rA\f[\u0001'\tb\nE\u001e";
        objectArray[68] = "r_GH\u001b$nEE\u0014\u00010~F\u000e\u0005\u00058xCTH\u0557";
        objectArray[69] = "\u0005>\"\u001fW@\u0005>5C[O\u001fu5][Z\u0018\u0004g\u0004\u000b\u0018";
        objectArray[70] = "D&\u001b\u0003\r=D&\f_\u00012^m\fA\u0001'Y\u001c^\u001ePm";
        objectArray[71] = "\u0000Uec.t\u0000Ur?\"{\u001a\u001er!\"n\u001do {v*";
        objectArray[72] = "\u001fhiz\u007fS\u0003rk&eG\u0013q 7aO\u0015tzzlV\u00194{ dJ\u00034K:yO\u0004c[ dJ\u0003";
        objectArray[73] = "\u0017~\u0007[5s\u0017~\u0010\u00079|\r5\u0010\u00199i\nDAF`(";
        objectArray[74] = "2mx}Ir2mo!E}(&o?Eh/W:`\u0012";
        objectArray[75] = "u\u0011)p\u0019\ru\u0011>,\u0015\u0002oZ>2\u0015\u0017h+lgGP";
        objectArray[76] = "++#>\u0007\u0010$2!qm\u0001\"#8>E\".88>]";
        objectArray[77] = "<bnZ?\u0002 xl\u0006%\u00160{'\u0017!\u001e6~}Z$\u001a#|'\u0011;\u0012=dzZ*\u0016>u'\u014a";
        objectArray[78] = "\u0002R^G^\u0003\\MB\u001a \u014aaCU\u000f\u0011\u0003\u001f\u001dJ\u0013L";
        objectArray[79] = "\u000f`\u001e\b2#\u001cy\b7\u047e^P/_G`9\nu\r\n";
        objectArray[80] = "\u0006G'S\b|\u0007\u001diPewZ@\u0002\u0015\u000fE[P%\t\u0003qM,;\f\u0015a\u000bC:\u0014\u0003r6\u0012<\u0002T%L\u001d(\b\u0015\u001e";
        objectArray[81] = "`\u0005\u0019X\u0013t;\u0015\u001bHz\u0002M\"4o&I`\u0005\u0019X\u0013t;\u0015\u001bH";
        objectArray[82] = "(nTD\u0005_;wB{\u02d3\"w!\u0015\u000bWE-{GF";
        objectArray[83] = "\b0.[43UupM_1\u00010!Q3\u0003Sw{\u000b_n\u0011p#X?0\tq<6";
        objectArray[84] = "\u001cd'dgvA+qb-\u000bJ4`]if@\u0012{asw%(!{-u\u001ehs|y\u000b\u001f$ ~{kA<!a\u00151Xe~ruo@da\u001c|n\u00183dgql\u0014\"\u001c";
        objectArray[85] = "=`ui,_\"op;IH1lSd&H1j\u0017z \u0016!t'mw\u001ee\u0010";
        objectArray[86] = "[ct\u0017'/Hzb(\u02ccR\u0004,5Xu5^vg\u0015";
        objectArray[87] = "uS\u001b{Gu>\u0000[%\u001dO\"\u000b\f!N\u0018uRZ|\u001cOuP\u0003;\u0018qp\u0018\u001a:R";
        objectArray[88] = "\t\u0018jU\u00056\u001a\u0001|j\u055cK\n\u0014*\u0007\nq^\u0000\u007f\u000b";
        objectArray[89] = "bx\u0014weRv(\u0012o\u000f\u0006jt\bkf\nSz\b{bl7nPda\fivQ{\u000f";
        objectArray[90] = "\n]:\u0000o\u0004\u0015\u0018&\u0007\u0003s<k\u001e$\u0003D\rX(\u00078[HD/";
        objectArray[91] = "\u001arvKUu_fr\u000b$\u0183&ndW[y\u0017ln\u000bM\u0019";
        objectArray[92] = ",U><l9?L(\u0003\u04d2Ds\u001a\u007fs>#)@->";
        objectArray[93] = "U\u000eQN\u0006\u0014F\u0017Gq\u04fei\nA\u0010\u0001T\u000eP\u001bBL";
        objectArray[94] = "v8\u00052c+wbK1\u000e\u0548Fi\u00065l'&7\u001e4sI";
        objectArray[95] = "gC\u0006-E`;\u0004\u000308bm\u0001\u00044TP9@Zi8za\u0005\u001d4Fl?M\u001eS";
        objectArray[96] = "[\u000eP\u001c\"\u001f\u0006K\u000e\nI\u001dR\u000e_\u0016%/\u0001K\u0006AIA\u000f\u0011X\u001f7@B\b^OI\nB\bN\u0011*\u0016A\u001f_q";
        objectArray[97] = "9JH\tzS*S^6\u00c5.oX\u000b\u0006{JjCSGr";
        objectArray[98] = "e\u0005{W@lv\u001cmh\u043c\u00115\u001djTLrw\u00123P";
        objectArray[99] = "PIvK%GGEn\u000eL\u001eJ[k1 \u0001\u0014Xo\u000bt\u0015AT\f\u000f)\u0015\u001d\u000ev\u0000=\u001f\\5";
        objectArray[100] = "N}2\u000f\u0006G\u00138l\u0019mEG}=\u0005\u0001w\u0010:fXT Dfm\u001d\u0017EN0&\u000em";
        objectArray[101] = "w<Q\f|ed%G3\u019c\u0018r<[\t/cgr\u0012K";
        objectArray[102] = "\fi\u007f\u0000`%\u001fpi?\u0230XS&>O2?\t|l\u0002";
        objectArray[103] = "mq\u00154^f04K\"5ddq\u001a>YV75Ac5=jrF`Yo9l\u0018Y";
        objectArray[104] = "\u0003[\u001f^@\"\u0003\u0006ZP-?\u000bC@\\A\r_\u0007\u001a\u0005\u0016Z\u000fZ\u001dQU!\u0002X\u0011@-";
        objectArray[105] = "\u001b~\u0000;[I\u000f.\u0006#1\t\u001dq\u0005'v\u0019t/\u0005vS\u0019\u0014q\u001dwLw\u001b~\u0000;[I\u000f.\u0006#1";
        objectArray[106] = "\u000e9;8\\t\u001d -\u0007\u04ad\tQvzw\u000en\u000b,(:";
        objectArray[107] = "\u007f7!\u0001K\r+#t\r(Iz-d\u0001oY\u0013p%\u0001YMl0x\u0017VJ\u0013%gTET)qs\u0001I7";
        objectArray[108] = "\u0013\u0003~\u001f_[\u0000\u001ah \u01cb&C\u001bo\u001cSE\u0001\u00146\u0018";
        objectArray[109] = "Edeo*@Anl/,0\u00198ys6\\+h5+l0F(9q?P\u001808nQ";
        objectArray[110] = "\t>\\)O\u0018\u001a'J\u0016\u0416eVq\u001df\u001d\u0002\f+O+";
        objectArray[111] = "\u001f#|Ye\u0018\u0003.7\u0012]\u0004\u001e\"*\u00060xG(/Sf\u0002H<%\u0012]";
        objectArray[112] = "B\u0017\u0001\u0019\u0001\u0015O\u001f\u0012]n\u0003]Z&\u001a\u0014\u0005ZG\u000e\u0006\u0012\u001d0T\u0017\u001d\u001f\fSH\u0014\n\u000el\fE\u0015[W\u0000^\u0016\u000b\u0005n";
        objectArray[113] = "A\u0013\u00006oD\u0003^\u001ch\u0005XRP\u001c`ij\u0006\u0014C;:=G\u0011\u0002giVDH@j\u0005\u0003ZFM<\u007f\fNL\f\u0007";
        objectArray[114] = "iTVX, =@\u0003TOtbP\u000b\\3\u001aiTVX, =@\u0003TOe?\u001b\u0014R3#uQ\u00135#d=G\r\u000fwphKn";
        objectArray[115] = "7n\u0003ft\u001c$w\u0015Y\u04b6abaG;v\u0001<yF$\u0018";
        objectArray[116] = "\u0001=,\u0010D\u001f\u0012$:/\u0351b\u0000(dPR\u0007\n~/C";
        objectArray[117] = "s@D\u0016A\u0017v[\u001cWHs$G\u0005CE\u000fJN\u0018\u0016S\t/DN]@s&^GKOIrJ\u0012G,";
        objectArray[118] = "uo\u001d<*\u0004h2\u0013h\u001bG\u0015o\u0007`v\b/;\u00135zky}A5xQ-i\u00149\u001b";
        objectArray[119] = "u\u007fW*r9(:\t<\u0019;|\u007fX u\t+8\u0003~&^\u007fd\b8c;u2C+\u0019";
        objectArray[120] = "6\u0016u\u001ee3kY#\u0018/NaJ(\nV2bNN_&0h\u0015?\u0018p%b\u001aN\\jrmE.\u0002rsr+t\u001b+,aK*\u0003*3\u000fB+[}6tO)WlN";
        objectArray[121] = "c\f\u0018s78?K\u001dnJ:iN\u001aj&\b=\u000fF=Jf?O\u0010j&g5\u000f\u00101J";
        objectArray[122] = "m2Cy\u001bK9&\u0016ux\u000fh(\u0006y?\u001f\u0001-G.\u0011\u0011~&K,Gqm2Cy\u001bK9&\u0016ux";
        objectArray[123] = "B\u001c\u00055y\u0018Q\u0005\u0013\n|eC\tMuo\u0000I_\u0006f";
        objectArray[124] = "!dE\r\u001d22}S2\u0415O~+\u0004BO($qV\u000f";
        objectArray[125] = "(}l\u0019\u001f\u0016/pg\u0019\f|~yj>\u0017\u0000phw\u001e\n|(+x\u000f\u001cL|uk\b\u0013|";
        objectArray[126] = "\u000b0^ba<\u001e~\u0017 ^\u013ear\u0011a.y\u0006(K3cG";
        objectArray[127] = "r\u0019'n\u0018$mB(nc0x\u00018g\u000f\u0002%@b=c-(\u00038l\b.qA5\u0000]0\u007fLczR$u\rX";
        objectArray[128] = "v\u001bskV`+_s}S\u0001)Iyn8`s\u001e`rGk\u007f\u001c6\u0012";
        objectArray[129] = "m\bA\"s%xF\b`L0\u0007C\u0002x0%wG\bqp#\u0007@N$.0g\u001eV%1^";
        objectArray[130] = "}?f'\u001b\n?)94'\u0019c:32[w~x$jE\t}2-;'\u001bzx;8\u001dOn-7[";
        objectArray[131] = "jJ\u001db\u0000\u0018j\u0017Xlm\u0005bRB`\u000176\u0016\u001a7Q`jJ\u001db\u0000\u0018j\u0017Xlm";
        objectArray[132] = "$rz+99'+8&U713d,9\u0005`t8tmR01<&6hd%i*U)`0o:*4-7oK";
        objectArray[133] = "Y\u0010Pj&\u0004J\tFU\u0523y\t\bAi*\u001aK\u0007\u0018m";
        objectArray[134] = "|Y1\u001e3.cV4LV,pF2\u000f*;gr>\b*7{F(t42mVn\u001b5*{ESJ3<,\u0012)E'6m)";
        objectArray[135] = "\u0006\u0011a\u0014K\u001f\u0015\bw+\u00f2b\u0010\u001c)W\u001b\u001fR\nvD";
        objectArray[136] = "(L\u0011_i\u0001;U\u0007`\u0166|w\u0003P\u0010;\u001b-Y\u0002]";
        objectArray[137] = "\u0016\u0001\b\u0004gX\u0012\u0004\\\ryaJUI\u0001y\rx\u0002\nQ#[/\u0001\u000f\u0003`[\u0011\u0004G\u001aa\u0011/\u0002H]|\u000fO\\P\\ca";
        objectArray[138] = "p\u001a)Du--^)RpL)L({v<5%i@'.'E7X&1I";
        objectArray[139] = "mH)<8a0\rw*ScdH&6?Q7\fxnS:jKzh?h9U$Q";
        objectArray[140] = "\u00140\u000bROj\u0013=\u0000R\\\u0000L\"-X\\fA4\u000bYGo-c\f\u0004CnM=\u0014\u0005\\\u0000";
        objectArray[141] = "\u0014#\u0011\u000e\u0001\u0003\u0007:\u00071\u0287~KlPAS\u0019\u00116\u0002\f";
        objectArray[142] = "Xr'\nx0G)(\n\u0003$Rj8\u0003o\u0016\u000f-b\\\u0003$[)=\t{$\u0006l3d:x\u0002s!]>}Vz?d";
        objectArray[143] = "Y\u0001@WXAS\u0012\u0019\r7OS\u001c[\u0007p_:DE\u0015\u000b\bV\u0016\u0016\u000bU1Y\u0001@WXAS\u0012\u0019\r7";
        objectArray[144] = "\u00197lz(aI\"te/\u0006E6ux*jwf5's\u0006Xfwx!m[?5uM";
        objectArray[145] = "I6U,\\\u0011Z/C\u0013\u056cl\u0016y\u0014c\u000e\u000bL#F.";
        objectArray[146] = "\u0016<\u0003t\u0003\u0003\u0000bKwd\u0018\u0006!\u001bj\b*W`D7U}\u0007#C`\u0007GS7\u0016ldC\u000e7J6\u001eL\u001a=\u000b\r";
        objectArray[147] = "hr.;u\t<y,xqe>ro\u0003 \u0000<Qt?\u0004\u0003-~o4I\\`\u007fo>9Xjv/8I\t/'~&s];rrE";
        objectArray[148] = "CV6\u0011]\u001f\u0011U8\u001b\u0013v\u001fU5\u0003E\u001a-\u0002xY\u001avCWs\fZ\u0019\u0011\u0000v\u0011Yv";
        objectArray[149] = "%v}k\u0016\f6okT\u03feqz9<$D\u0016 cni";
        objectArray[150] = "/\u000f\u0013+\u000fG9Q[(h\\?\u0012\u000b5\u0004nn^QcV9,Q\u0017c\u0002@n\u001c\u000b=h";
        objectArray[151] = "(&-C\u001c\b|2xO\u007f_=%|J\u00042%d/G\u001fM.h-\u0011\u007f\b9dw@\u001fV!eh.";
        objectArray[152] = "XG0_nGK^&`o:\b_!\\bYJPxX";
        objectArray[153] = "\u001d\u0013$BSB\u0002H+B(]\u001b\u001a?@\u007f\rCOa\u0015(KG\t;@CH\u001eK6";
        objectArray[154] = "Y\u001cY\u0015HL\u0007\u0001\u001e\u0013T|\u00ac|\u001c\u001cU\u001e\u0005\u001bL\tM\u0001\u0002|";
        objectArray[155] = "T|\u0007\u00119*Ge\u0011.\u00bdW\u000b3F^k0Qi\u0014\u0013";
        objectArray[156] = "X+q\u0011q\bMe8SN\u05632i>\u0012>MU3d@ss";
        objectArray[157] = "K\f1\\\ntX\u0015'c\u0471\t\u001b\u0014 _\u0006jY\u001by[";
        objectArray[158] = "cG\u00031\u0017\tp^\u0015\u000e\u010ftcG\u00031\u0017\tp^\u0015";
        objectArray[159] = "T]5&&kSP>&5\u0001\u0002Y3\u00170a\u0000N\"Lql\u0013N-&31R\b2Ltb\u0012\bv &1\fVOuy\u007f\n\n>2/j\u0000\u0005Ouwo\u0011Y\u007f!)|\u0016VO";
        objectArray[160] = "\u000bAov\u0012o\u0018XyI\u048c\u0012T\u000e.9@u\u000eT|t";
        objectArray[161] = "\u007f\u0011\u0001tX{j_H6g\u03e4\u0015Y\u000er\u0005nu\u0007\u0016s\u001a\u0000/\u001eO,\t`q\u0006N3gjg\u0011Iq\u001c\u007f)X\u000bN";
        objectArray[162] = "1\u0007?\u0002lb1Zz\f\u0001\u007f9\u001f`\u0000mMm[:Y=\u001a=\u0006=\rya0\u00041\u001c\u0001";
        objectArray[163] = "mKnI!0~Rxv\u01aaM=S\u007fJ-.\u007f\\&N";
        objectArray[164] = "6[H~e+k\u001e\u0016h\u000e)?[Gtb\u001bh\u001b\u001a*3L7C\u0018vc47\u001e]x\u000e";
        objectArray[165] = "n\\\u0007@nQ}E\u0011\u007f\u0186,8\u0016C\u0013{\u0014<M\r\u0013=,";
        objectArray[166] = "PYHRa>FZ\b\u0015\u001c<P\u0004LD[,9\tT\u0014v:B\u0004V\u0018gBPYHRa>FZ\b\u0015\u001c";
        objectArray[167] = "ye\u000e\"M<j|\u0018\u001d\u054cAziNpB{.}\u001b|!\u007fs}G&[pgw\u0006\u001d";
        objectArray[168] = "w:k.\u0012Id#}\u0011\u03b84(u*a@Sr/x,";
        objectArray[169] = "Z>{,0\u0016[d5/]\u001b\u0007)[~9\t\u0007Ud+g\u001d\n*o'eKj";
        objectArray[170] = "\u0018~\u0002kx\u0006Yt\u0011{\u0019QLb'xr]Lb\u007f+|\u0004EpOid\u0006B\u001e";
        objectArray[171] = "6\n\feZA#DE'e\u0159\\B\u0003c\u0007T<\u001c\u001bb\u0018:6\n\feZA#DE'e";
        objectArray[172] = "#\u0002]\u00151E0\u001bK*\u02058v\r\u0019H3X(\u0015\u0018W";
        objectArray[173] = "\r0^N\u007fvQw[S\u0002\u007f\u000bcX\\U(U0\u00050;\u007f\u0015|CYi|\u001bv\r";
        objectArray[174] = "C:\bGZu\u001f8\u0001IeeB}=V\blSK\rSef@~HH^u_;I(";
        objectArray[175] = "Wb\u0007!;\b\u000b%\u0002<F\u0001Q1\u00013\u0011V\u000elZ_!\u000bO2\u001e.>P@2";
        objectArray[176] = "U\f's41F\u00151L\u0433L\u0005\u00146p8/G\u001bot";
        objectArray[177] = "\u0000=\u0012?s\\\u00072M&sl\u03ae\u0003\u0013e{\u000bI|\u0010+h\r\u0006\u0003\u00168mP\u0000oDks\u000e9";
        objectArray[178] = "rm5nq*at#Q\u0468W-\"t!#0wx&l";
        objectArray[179] = "nfQo\u0015\u0016:8Bh\u001a&6%Ri\u0011Z0#?*G\\.7^w\u0003\\82?";
        objectArray[180] = "3\u001a$I\u001d\u000b&Tm\u000b\"\u0487YR+O@\u001e9\f3N_p3\u001a$I\u001d\u000b&Tm\u000b\"";
        objectArray[181] = "\u0004Va\u0000S\u0019\u0017Ow?\u03ecd[\u0019 O\u0001\u0003\u0001Cr\u0002";
        objectArray[182] = "_\b\u0014\rz0IV\\\u000e\u001d+O\u0015\f\u0013q\u0019\u001fSSD\"N\u0018\fV\u0010s~Z\u0014T\u0017\u001dpG\u0003]Og\u007fS\t\u001ct";
        objectArray[183] = "s!$Ub\u0016`82jgk%i5\tjU~( \u0010\u000eR&:?\u000e0\tg/&j";
        objectArray[184] = "7\u0006\u001fQq#r\u0012\u001b\u0011\u0000\u02c3\u000b\u001a\rM\u007f/:\u0018\u0007\u0011iO5\u0012\u0015\u0010;5:\u0006\u001fQ\u0000";
        objectArray[185] = "h\u0019l*?\u0015{\u0000z\u0015\u022ehi\f$j)\rcZoy";
        objectArray[186] = "0ew\bR\u0019#|a7\u0145do*6G\u0000\u00035pd\n";
        objectArray[187] = "3MN\u00046C,BKVS@?[@(4G3SM\u0005:G3ZJn(G+V@U7\u00027Q,\u0002-\u0003?^\u0016V9V3=\u0012\u000b9\niG\u001d\u001f3KR";
        objectArray[188] = "<W\u001bC\u000eZ'\u0017\f\u000fnG\\\u0001\u0003G\u0003\bfU\u0017\u0012\u000fk0\u0013E\u0012\rQd\u0007\u0010\u001en";
        objectArray[189] = "_\u0014\u000eo\u0007CL\r\u0018P\u0096>\u0000[O UYZ\u0001\u001dm";
        objectArray[190] = "\u0005\u007f~ekF\u0016fhZ\u0133;Z0?*9\\\u0000jmg";
        objectArray[191] = ":m\u0003@L@)t\u0015\u007f\u0128=kz\u0011N\u001bGdn\u001b\u000f ";
        objectArray[192] = "V(N\u000266\noK\u001fK4\\jL\u001b'\u0006\b+\u0014CK-_,C\u0002{!WpM|u4['\u0017\u0006z Qf,";
        objectArray[193] = "NsA\bX\u001d\t%T\u0002Wl\u000b/D\u0013f\rKxV\u000f\u0019\u0006Gz\u0000o\\\u0011K Q\u000f\u0002\tJ??";
        objectArray[194] = "q6m[$6{%4\u0001K(v(b\u001a\u0015/v2ffw%ms2\n%vs-\u000b";
        objectArray[195] = "S\u001a\u00118-BPCS5AFF[4$;HMHo4?\u0011FDU`+DJ'";
        objectArray[196] = " @RoW;<M\u0019$o +R73\u00004\"C\u0007TU&zL\u00054\u000b>{Skj\n1w\u0015\u0011e\u001e;6.";
        objectArray[197] = "\u0004!\u0010ic_\u0004|Ug\u000eB\f9OkbpX}\u001526'\b \u0012fv\\\u0005\"\u001ew\u000e";
        objectArray[198] = "\bN3\u0013g\u0016T\t6\u000e\u001a\u001f\u000e\u001d5\u0001MHPJmm~\r\u0000\u001d:\n#H^\u000b";
        objectArray[199] = "N?\u0019=\u0003,\u0013zG+h.G?\u00167\u0004\u001c\u0010\u007fKiXK[~\u0011h\u0016p\u001b,\u0016<hqW\u007f\u0014>\b/O~\u000bP";
        objectArray[200] = "r5LRgC;\u007fCM)~-fVZ\u0019\u001257^T#F!bR7";
        objectArray[201] = "E\u0015z\f\u001et\u0015\u0000b\u0013\u0019\u0013\u0011\u0000b\u0007\u001fh|\u0018#T\u0012s\u0003\u0013/VD\u0013F\u0004#\f\u0015s\u0018\u001c\"\u0013{";
        objectArray[202] = "j\u001cT2\u0010\u0007y\u0003\u00113pG{\u0019Pa\n]l\u001e+kL\u0006o\u0013T`@\u00049s\u0015o\u001a\r=\t\u001a{\u0010L\u0006";
        objectArray[203] = "ST9va;R\u0019 p1E\u0004\u00057uc\u0012T]e-\u000f|Z\u0007=\u007fq}\u0017\u001e;/";
        objectArray[204] = "*j]T1#a8\u0012P1\u001d\u02aa\u0000UE %kdVN1mo\u0000UD2,.g\n\u0015ozn\u0000VRm\u007f}`\bJl`\u0013i\t\u0012;ehd\u000b\u001e*\u001d/c\u0013\u0013hq}0\rMQ";
        objectArray[205] = "r\u0005:n\u00186 R?s\u001bY%\u000bme\f\u000ezP90``$Poy\u000f2sUrz";
        objectArray[206] = "\u000bF#@'\u000f\u0018_5\u007f\u04d1r\bJc\u0012(H\\^6\u001eKL\u0001^jD1C\u0015T+\u007f";
        objectArray[207] = "\u0007Y\u001eeju\u0011Z^\"\u0017h\b\u001c9wst\u0003`\u000e{*c\u0016\u001b\u0003y&rn";
        objectArray[208] = "&\u007fj\u001ca0r!y\u001bn\u0000~;I\u0005t|n@>\u001d0bq `\u00051}\u001f";
        objectArray[209] = "=}\u0005k5-al\u0018iNwkn\u001fs\"E?+O/u\u0012:q\u0000(w~h\"\u001evN";
        objectArray[210] = "GLUaH.[OBp((XMOwD\u001a\u000e\b\u0012/\u0014MD\fH(Vv\u0004^O|(wH\rM~H)P\fR\u0010";
        objectArray[211] = "i\u0016S0\u0018\u001b5QV-e\u0019cTQ)\t+7\u0015\rteFs\u0014S \u0005\u0018k\u0015LN";
        objectArray[212] = "\u001643\u000e1ATy/P[]\u0005w/X7oQ3p\u0002g8Vn%\u000e`BYz/O[";
        objectArray[213] = "2\u0017Nu\u0005\"nPKhx+4DHg/|j\u0014\u0011\u000b\u0004+oFR;\b#3H";
        objectArray[214] = "eccJ<Qvzuu\u0250,6rdIi@d!z\u0017P\u0012o{*N*\u001d{qku";
        objectArray[215] = "NYWN7S\u0012\u001eRSJQD\u001bUW&c\u0014]\n\bq4U\t\u000f_4\u0004Y\u0001SQJ\nL\r\u0004\u000b0\u0005X\u0007E0";
        objectArray[216] = "$UM\u001co57L[#\u023eH{\u001a\fS=/!@^\u001e";
        objectArray[217] = "\u0007j7As\u0003\u0012$~\u0003L\u0406m\"8G.\u0016\r| F1x\u0007j7As\u0003\u0012$~\u0003L";
        objectArray[218] = "\u0007f%6\u0016t\u0014\u007f3\t1\tX)dyDn\u0002s64";
        objectArray[219] = "Ox\rDIHY&EG.S_e\u0015ZBa\b)J\f.\u000f\bf\u0010C\u0013FBi\u000f\r.";
        objectArray[220] = "\u001e:BZ\u000fa\u0011![[sb\u000f1[G$<Pg\u000e+\u00021\tdA\u0010Bc\u000e0";
        objectArray[221] = "HW\u000fb#G[N\u0019]\u0000:\u0018O\u001ea/YZ@Ge";
        objectArray[222] = "\u00146/]}\u0000\u001b-6\\\u0001\u0003\u0005=6@V]Tki,pP\u0003h,\u00170\u0002\u0004<";
        objectArray[223] = "jpr\u0000\u0018I75,\u0016s@oay\u0001$\u0015?0!m\u000eOvuz\u0013\u0018\u0011>v";
        objectArray[224] = "Z8r\u0011jQ\u0007},\u0007\u0001SS8}\u001bma\u0004\u007f&E16P#-\u0003{SZuf\u0010\u0001";
        objectArray[225] = "d9D]b`9|\u001aK\tbm9KWeP=z\u0010\u0001\t>1%WKy:;,\u0017M\t;c:\u0017\tei0$I0";
        objectArray[226] = "\u0000$|kTt\u0001.<k\u000f\u0018\\r}aTtn&?>\r\u0018Ua9lP\"\u0001ul`3";
        objectArray[227] = "OKluzLZ\u0005%7E\u03f3%\u0003cs'YE]{r87\u001fD\"-+WA\\#2E\rX\u0005|!%S@\u0004cO\u007fJ\u0019[p/!R\u0018D\u001eu8\u000bGW~+ \nX9t=7\r\u001aBas~O%";
        objectArray[228] = "YA\u0012}$6K\u001bR;H.B}\u000e;*5T\u001aR|/(";
        Object[] objectArray2 = objectArray;
        objectArray[229] = "rV\\\u0018g\u001d}ME\u0019\u001b\u001ec]E\u0005L@8\u0000\u0011ijMe\b_R*\u001fb\\";
    }

    private static Class calcClass_606(long l, long l2) {
        Class<?> clazz = null;
        int n = ServerboundSetCarriedItemPacketUtil.calcInt_824(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ServerboundSetCarriedItemPacketUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1818(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1819(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1820(long l, long l2) {
        int n = ServerboundSetCarriedItemPacketUtil.calcInt_824(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ServerboundSetCarriedItemPacketUtil.calcClass_606(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ServerboundSetCarriedItemPacketUtil.calcClass_606(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ServerboundSetCarriedItemPacketUtil.calcField_1818(clazz3, string2, clazz2)) != null) {
                    ServerboundSetCarriedItemPacketUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ServerboundSetCarriedItemPacketUtil.calcField_1819(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ServerboundSetCarriedItemPacketUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ServerboundSetCarriedItemPacketUtil.calcClass_606(1839543238009159L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1818(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1819(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1820(long l, long l2) {
        int n = ServerboundSetCarriedItemPacketUtil.calcInt_824(l, l2);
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
                clazz3 = ServerboundSetCarriedItemPacketUtil.calcClass_606(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ServerboundSetCarriedItemPacketUtil.calcClass_606(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ServerboundSetCarriedItemPacketUtil.calcMethod_1818(clazz, string, clazz2, n2, classArray2)) != null) {
                        ServerboundSetCarriedItemPacketUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ServerboundSetCarriedItemPacketUtil.calcClass_606(1839543238009159L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ServerboundSetCarriedItemPacketUtil.calcMethod_1819(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ServerboundSetCarriedItemPacketUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ServerboundSetCarriedItemPacketUtil.calcClass_606(1839543238009159L, 0L);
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

    private static MethodHandle calcMethodHandle_606(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dd' || c == '\u00d3' || c == 'N' || c == '\u00e8') {
                field = ServerboundSetCarriedItemPacketUtil.calcField_1820(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ServerboundSetCarriedItemPacketUtil.calcMethod_1820(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_821(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ServerboundSetCarriedItemPacketUtil.calcMethodHandle_606(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_927(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_1611_init() {
        return ServerboundSetCarriedItemPacketUtil.calcCallSite_927(MethodHandles.lookup(), "\u00aa", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;ZIJJ)F", null));
    }

    private static /* synthetic */ float plainSite_1611(Object object, Object object2, boolean bl, int n, long l, long l2) {
        return BlockPosUtil2.calcFloat_25((EndCrystal)object, (LivingEntity)object2, bl, n);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ServerboundSetCarriedItemPacketUtil.class, "calcObject_820", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ServerboundSetCarriedItemPacketUtil.class, "calcInt_823", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ServerboundSetCarriedItemPacketUtil.class, "calcObject_821", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

