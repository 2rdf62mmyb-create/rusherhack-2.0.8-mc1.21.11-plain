/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.PopupMenu;
import java.awt.SystemTray;
import java.awt.TrayIcon;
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
import javax.imageio.ImageIO;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.client.internal.EventNotification;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.client.impl.events.game.EventPayload6;
import org.rusherhack.client.impl.events.game.EventPlayer;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Notifier
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final BooleanSetting booleanSetting_8;
    private final BooleanSetting booleanSetting_9;
    private final BooleanSetting booleanSetting_10;
    private static TrayIcon trayIcon;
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
    private void setEventPayload6(EventPayload6 object) {
        block3: {
            Object object2;
            long l;
            block2: {
                l = longValue ^ 0x554A872E509BL;
                int n = VoidUtil8.getInt_78();
                Notifier notifier = object3;
                Object object3 = object;
                object2 = object = notifier;
                if (n != 0) break block2;
                Object object4 = object2;
                if (!((Boolean)((Notifier)object4).booleanSetting_3.getValue()).booleanValue()) break block3;
                object2 = object;
            }
            long cfr_ignored_0 = 0x1B6FB3C69A825D06L ^ l;
            String string = "p[\\\u0014AU_Q\tP@QM";
            super.setString("You have died");
        }
    }

    private void setString(String object) {
        block4: {
            long l;
            block3: {
                boolean bl;
                block2: {
                    l = longValue ^ 0xAEE298C1A70L;
                    int n = VoidUtil8.getInt_79();
                    Notifier notifier = object2;
                    Object object2 = object;
                    object = notifier;
                    TrayIcon trayIcon = Notifier.trayIcon;
                    if (n != 0) {
                        if (trayIcon == null) {
                            return;
                        }
                        Object object3 = object;
                        trayIcon = ((Notifier)object3).booleanSetting_6.getValue();
                    }
                    bl = (Boolean)((Object)trayIcon);
                    if (n == 0) break block2;
                    if (!bl) break block3;
                    bl = Globals.Minecraft.method_1569();
                }
                if (bl) break block4;
            }
            long cfr_ignored_0 = 0x188F7A532FCF692L ^ l;
            trayIcon.displayMessage("rusherhack", (String)object2, TrayIcon.MessageType.INFO);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive var1_1) {
        block25: {
            block27: {
                block26: {
                    block16: {
                        block17: {
                            block24: {
                                block22: {
                                    block23: {
                                        block20: {
                                            block21: {
                                                block18: {
                                                    block19: {
                                                        var2_2 = Notifier.longValue ^ 83902922135200L;
                                                        var4_3 = VoidUtil8.getInt_78();
                                                        var6_4 = this;
                                                        this = var1_1.getPacket();
                                                        v0 = this instanceof ClientboundSetTitleTextPacket;
                                                        if (var4_3 == 0) {
                                                            if (v0 != 0) {
                                                                var5_5 = (ClientboundSetTitleTextPacket)this;
                                                                var10_6 = var6_4;
                                                                v0 = (int)((Boolean)((Notifier)var10_6).booleanSetting_1.getValue()).booleanValue();
                                                                if (var4_3 == 0) {
                                                                    if (v0 != 0) {
                                                                        6097410627234957737L ^ var2_2;
                                                                        super.setString("New server message: " + var5_5.text().getString());
                                                                        return;
                                                                    } else {
                                                                        ** GOTO lbl-1000
                                                                    }
                                                                }
                                                            } else lbl-1000:
                                                            // 3 sources

                                                            {
                                                                this = var1_1.getPacket();
                                                                v0 = this instanceof ClientboundSystemChatPacket;
                                                            }
                                                        }
                                                        if (var4_3 != 0) break block16;
                                                        if (v0 == 0) break block17;
                                                        this = ((ClientboundSystemChatPacket)this).content().getString();
                                                        var22_7 = var6_4;
                                                        v1 = (Boolean)((Notifier)var22_7).booleanSetting_10.getValue();
                                                        if (var4_3 != 0) break block18;
                                                        if (!v1) break block19;
                                                        v1 = Dimension.END.isLoaded();
                                                        if (var4_3 != 0) break block18;
                                                        if (v1) {
                                                            5018732066355979581L ^ var2_2;
                                                            var34_8 = "j[GZLW]]GS\t@F\u0014]\\L\u0014ZQ[BLF\u0007\u001a\u0007";
                                                            v1 = this.contains("Connecting to the server...");
                                                            if (var4_3 == 0) {
                                                                if (v1) {
                                                                    2998565103612461219L ^ var2_2;
                                                                    var43_9 = "\u0011F=\t H>LhO!G!Z L,\t9\\-\\-@&N";
                                                                    super.setString("You have finished queueing");
                                                                    return;
                                                                } else {
                                                                    ** GOTO lbl48
                                                                }
                                                            } else {
                                                                ** GOTO lbl47
                                                            }
                                                        }
                                                        break block19;
lbl47:
                                                        // 2 sources

                                                        break block18;
                                                    }
                                                    var49_10 = var6_4;
                                                    v1 = (Boolean)((Notifier)var49_10).booleanSetting_9.getValue();
                                                }
                                                if (var4_3 != 0) break block20;
                                                if (!v1) break block21;
                                                var55_11 = Globals.Minecraft;
                                                var58_12 = var55_11.player;
                                                v1 = this.toLowerCase().contains(((Player)var58_12).method_5477().getString().toLowerCase());
                                                if (var4_3 != 0) break block20;
                                                if (v1) {
                                                    var67_13 = Globals.Minecraft;
                                                    var70_14 = var67_13.player;
                                                    v1 = this.contains("<" + ((Player)var70_14).method_5477().getString() + ">");
                                                    if (var4_3 == 0) {
                                                        if (!v1) {
                                                            609006281385098297L ^ var2_2;
                                                            var79_15 = "p[\\\u0014AU_Q\tVLQG\u0014DQG@@[GQM\u0014@Z\tWAU]";
                                                            super.setString("You have been mentioned in chat");
                                                            return;
                                                        } else {
                                                            ** GOTO lbl73
                                                        }
                                                    } else {
                                                        ** GOTO lbl72
                                                    }
                                                }
                                                break block21;
lbl72:
                                                // 2 sources

                                                break block20;
                                            }
                                            var85_16 = var6_4;
                                            v1 = (Boolean)((Notifier)var85_16).booleanSetting_4.getValue();
                                        }
                                        if (var4_3 != 0) break block22;
                                        if (!v1) break block23;
                                        8729029244299676565L ^ var2_2;
                                        var91_17 = "^ @;Y-[;\u0013";
                                        v1 = this.contains("whispers:");
                                        if (var4_3 != 0) break block22;
                                        if (v1) {
                                            var100_18 = "\u0015";
                                            v1 = this.startsWith("<");
                                            if (var4_3 == 0) {
                                                if (!v1) {
                                                    1095748989696828330L ^ var2_2;
                                                    var109_19 = "p'\\hA)_-\t:L+L!_-MhHhD-Z;H/L";
                                                    super.setString("You have received a message");
                                                    return;
                                                } else {
                                                    ** GOTO lbl101
                                                }
                                            } else {
                                                ** GOTO lbl100
                                            }
                                        }
                                        break block23;
lbl100:
                                        // 2 sources

                                        break block22;
                                    }
                                    var115_20 = var6_4;
                                    v1 = (Boolean)((Notifier)var115_20).booleanSetting_1.getValue();
                                }
                                if (var4_3 != 0) break block24;
                                if (!v1) break block25;
                                6166806125420943363L ^ var2_2;
                                var121_21 = "oZQ[BLFt";
                                v1 = this.toLowerCase().startsWith("[server]");
                            }
                            if (v1) {
                                3519657405129043538L ^ var2_2;
                                super.setString("New server message: " + (String)this);
                                return;
                            }
                            break block25;
                        }
                        var130_22 = var6_4;
                        v0 = ((Boolean)((Notifier)var130_22).booleanSetting_8.getValue()).booleanValue();
                    }
                    if (var4_3 != 0) break block26;
                    if (v0 == 0) break block25;
                    this = var1_1.getPacket();
                    v0 = this instanceof ClientboundDamageEventPacket;
                }
                if (var4_3 != 0) break block27;
                if (v0 == 0) break block25;
                v0 = ((ClientboundDamageEventPacket)this).entityId();
            }
            var142_23 = Globals.Minecraft;
            var145_24 = var142_23.player;
            if (v0 == ((Entity)var145_24).method_5628()) {
                8807189704667101659L ^ var2_2;
                var148_25 = "p'\\hA)_-\t<H#L&\t,H%H/L";
                super.setString("You have taken damage");
            }
        }
    }

    @Subscribe
    private void setEventQuit(EventQuit object) {
        block0: {
            long l = longValue ^ 0x689D75D460F4L;
            Notifier notifier = object2;
            Object object2 = object;
            Object object3 = object = notifier;
            if (!((Boolean)((Notifier)object3).booleanSetting_2.getValue()).booleanValue() || ((EventQuit)object2).getReason() != EventQuit$Reason.DISCONNECT) break block0;
            long cfr_ignored_0 = 0xF2718156509728L ^ l;
            String string = "\u0011F=\t H>LhK-L&\t,@;J'G&L+]-MhO:F%\t<A-\t;L:_-[";
            super.setString("You have been disconnected from the server");
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void onDisable() {
        long l = longValue ^ 0x6514A46ECE9L;
        int n = VoidUtil8.getInt_79();
        Notifier notifier = this;
        if (n == 0) return;
        if (trayIcon == null) return;
        try {
            SystemTray.getSystemTray().remove(trayIcon);
            return;
        }
        catch (Throwable throwable) {
            long cfr_ignored_0 = 0x63E60C15D27B29L ^ l;
            String string = "\u000eH!E-Mh]'\t:L%F>Lh]:H1\t!J'G";
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 ^ 3] = throwable;
            notifier.getLogger().error("Failed to remove tray icon", objectArray);
        }
    }

    @Subscribe
    private void setEventPlayer(EventPlayer object) {
        block2: {
            boolean bl;
            long l;
            block1: {
                l = longValue ^ 0x16BFD95A5102L;
                int n = VoidUtil8.getInt_79();
                Notifier notifier = object2;
                Object object2 = object;
                Object object3 = object = notifier;
                bl = (Boolean)((Notifier)object3).booleanSetting_5.getValue();
                if (n == 0) break block1;
                if (!bl) break block2;
                Object object4 = object2;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                Player class_16572 = ((EventPlayer)object4).getclass_1657();
                bl = ((Entity)class_16572).equals((Object)class_7462);
            }
            if (bl) {
                long cfr_ignored_0 = 0x3D168063FBF0C519L ^ l;
                String string = "mFA\t\\HBL\u0014Y[YDLP\tU\t@F@LY\b";
                super.setString("You have popped a totem!");
            }
        }
    }

    public Notifier() {
        long l = longValue ^ 0x437D29852633L;
        long cfr_ignored_0 = 0x51C96C03DF6B5DB7L ^ l;
        long cfr_ignored_1 = 0x3B610E9C4FE2C20DL ^ l;
        super("Notifier", "Get toast notifications on your computer", ModuleCategory.MISC);
        Notifier notifier = this;
        long cfr_ignored_2 = 0xA83F38A7447F1EBL ^ l;
        String string = "}GsHYL";
        this.booleanSetting = new BooleanSetting("InGame", (3 ^ 3) != 0);
        Notifier notifier2 = this;
        long cfr_ignored_3 = 0x14655B886923B39L ^ l;
        String string2 = "\u0001G.F";
        notifier.booleanSetting_7 = new BooleanSetting("Info", (3 & 5) != 0);
        Notifier notifier3 = this;
        long cfr_ignored_4 = 0x2E1DAC27BDC2B3FDL ^ l;
        String string3 = "xALAL";
        this.booleanSetting_10 = new BooleanSetting("Queue", (4 ^ 5) != 0);
        Notifier notifier4 = this;
        long cfr_ignored_5 = 0x49F613D5BF7E3F8L ^ l;
        String string4 = "\fH%H/L";
        this.booleanSetting_8 = new BooleanSetting("Damage", (3 & 5) != 0);
        Notifier notifier5 = this;
        long cfr_ignored_6 = 0x18217C678669CC69L ^ l;
        String string5 = "mQH@A";
        this.booleanSetting_3 = new BooleanSetting("Death", (2 ^ 3) != 0);
        Notifier notifier6 = this;
        long cfr_ignored_7 = 0x25282A8FC60505C3L ^ l;
        String string6 = "\f@;J'G&L+]";
        this.booleanSetting_2 = new BooleanSetting("Disconnect", (4 ^ 5) != 0);
        Notifier notifier7 = this;
        long cfr_ignored_8 = 0x25775B434277ED32L ^ l;
        String string7 = "dQG@@[G";
        this.booleanSetting_9 = new BooleanSetting("Mention", 3 >> 1);
        Notifier notifier8 = this;
        long cfr_ignored_9 = 0x1855DE768D6308C4L ^ l;
        String string8 = "~ @;Y-[";
        this.booleanSetting_4 = new BooleanSetting("Whisper", 5 >> 2);
        Notifier notifier9 = this;
        long cfr_ignored_10 = 0x45DBBC1E438D87A0L ^ l;
        String string9 = "`F@LYy[Y";
        this.booleanSetting_5 = new BooleanSetting("TotemPop", 3 >> 1);
        Notifier notifier10 = this;
        long cfr_ignored_11 = 0x1CECD5F8E035A274L ^ l;
        String string10 = "\u000eF+\\;L,j L+B";
        this.booleanSetting_6 = new BooleanSetting("FocusedCheck", (2 ^ 3) != 0);
        Notifier notifier11 = this;
        long cfr_ignored_12 = 0x48F6639433F85191L ^ l;
        String string11 = "gLF_Q[yLGZUNQZ";
        this.booleanSetting_1 = new BooleanSetting("ServerMessages", 3 >> 1);
        String[] stringArray = new String[2 ^ 3];
        long cfr_ignored_13 = 0x77AE341F94BA1FDL ^ l;
        String string12 = "g']!O!J)]!F&Z";
        stringArray[3 ^ 3] = "Notifications";
        this.addAliases(stringArray);
        Notifier notifier12 = this;
        Setting[] settingArray = new Setting[2 ^ 3];
        Notifier notifier13 = this;
        settingArray[3 >> 2] = notifier13.booleanSetting_7;
        notifier12.booleanSetting.addSubSettings(settingArray);
        long cfr_ignored_14 = 0x3CDFE35310F3F37FL ^ l;
        Setting[] settingArray2 = new Setting[10];
        Notifier notifier14 = this;
        settingArray2[3 ^ 3] = notifier14.booleanSetting;
        Notifier notifier15 = this;
        settingArray2[3 & 5] = notifier15.booleanSetting_10;
        Notifier notifier16 = this;
        settingArray2[2] = notifier16.booleanSetting_8;
        Notifier notifier17 = this;
        settingArray2[3] = notifier17.booleanSetting_3;
        Notifier notifier18 = this;
        settingArray2[4] = notifier18.booleanSetting_2;
        Notifier notifier19 = this;
        settingArray2[5] = notifier19.booleanSetting_9;
        long cfr_ignored_15 = 0x7378628CA587502AL ^ l;
        Notifier notifier20 = this;
        settingArray2[6] = notifier20.booleanSetting_4;
        long cfr_ignored_16 = 0xA88B9DDD9A1D0EFL ^ l;
        Notifier notifier21 = this;
        settingArray2[7] = notifier21.booleanSetting_5;
        long cfr_ignored_17 = 0x51365C54316337C0L ^ l;
        Notifier notifier22 = this;
        settingArray2[8] = notifier22.booleanSetting_6;
        long cfr_ignored_18 = 0x1109F5385952D10BL ^ l;
        Notifier notifier23 = this;
        settingArray2[9] = notifier23.booleanSetting_1;
        this.registerSettings(settingArray2);
    }

    @Override
    public void onEnable() {
        Notifier notifier;
        long l;
        block5: {
            block4: {
                l = longValue ^ 0x29FDB465E9C8L;
                int n = VoidUtil8.getInt_78();
                notifier = this;
                if (n != 0) break block4;
                if (SystemTray.isSupported() && trayIcon != null) break block5;
                notifier.toggle();
                long cfr_ignored_0 = 0xF60059042B2FD4AL ^ l;
                String string = "\u0011F=[hf\u001b\t,F-ZhG']hZ=Y8F:]h]'H;]hG']!O!J)]!F&Z";
                RusherHackAPI.getNotificationManager().error("Your OS does not support toast notifications");
            }
            return;
        }
        try {
            SystemTray.getSystemTray().remove(trayIcon);
            SystemTray.getSystemTray().add(trayIcon);
            return;
        }
        catch (Throwable throwable) {
            long cfr_ignored_1 = 0x4EFDE2B1F853C658L ^ l;
            String string = "oU@XLP\t@F\u0014HPM\u0014]FHM\t]J[G";
            Object[] objectArray = new Object[5 >> 2];
            objectArray[3 >> 2] = throwable;
            notifier.getLogger().error("Failed to add tray icon", objectArray);
            notifier.toggle();
            return;
        }
    }

    @Subscribe
    private void setEventNotification(EventNotification object) {
        block5: {
            Object object2;
            block6: {
                boolean bl;
                block4: {
                    long l = longValue ^ 0x4154E26BF262L;
                    int n = VoidUtil8.getInt_79();
                    Notifier notifier = object3;
                    Object object3 = object;
                    Object object4 = object = notifier;
                    bl = (Boolean)((Notifier)object4).booleanSetting.getValue();
                    if (n == 0) break block4;
                    if (!bl) break block5;
                    object2 = object;
                    if (n == 0) break block6;
                    Object object5 = object2;
                    bl = (Boolean)((Notifier)object5).booleanSetting_7.getValue();
                }
                if (!bl && ((EventNotification)object3).getType().equals((Object)NotificationType.INFO)) {
                    return;
                }
                object2 = object;
            }
            String string = ((EventNotification)object3).getText().getString();
            super.setString(ChatUtils.stripFormatting(string));
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block23: {
            block22: {
                block21: {
                    block20: {
                        Notifier.longValue = VectorUtil.calcUtil3_2(7385271215375131997L, 9186066426040847392L, MethodHandles.lookup().lookupClass()).calcLong_10(267735396161122L);
                        var20 = Notifier.longValue ^ 39507842364466L;
                        Notifier.listOfObject = new Object[116];
                        Notifier.listOfString_2 = new String[116];
                        Notifier.doVoid_1046();
                        Notifier.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[33];
                        var16_4 = 0;
                        var15_5 = "k\u0013n\u00f6UI\u0086\u008dK\u00d4\u00cb.q\u00bb\u00bb\u0016\u00def\u00b7\u0007\u0083\u0002\u00d2\u001fJ\u00cc(`l\u00fdH\u009b\u0003.+\u008d:\u00d3c7\u00f8N\u0098!\u00cf\u00d92\u00a58\u0003z\u00d6\u00f8\u00fc\u00a1,\u00d8\u00d3\u00fb \u00ab\u0081\u00bb\u0015\u001cY\u0012H\u00bf\u001e\u00f9\u00ce\u00af\u000bE\u00f0\u000e\u00cd\u00c5^we\u00bf\u00ed\u00f26\u00ff$\u00d1\u008b\u00bd\u00b5\u00f5\u00ecB?\u0015\u00d5\u00dd\u00c9\u000fz\u00ae\u00fb\u00ef s\u00fdB]B\u000e\u0001\u00c4\u0012\u00dd\u0006xg1\u00e7\u00a6\u00aca{\u00c2A\u00dc\u00d0\u00e2\u00e9\u0018\u00fd\u00d9k\u0099E\u000ePt\u00cb\u0004\u00f1K\u001c>\fx\u00c7N\u00b3\u00bf\u0007*RQ\"\u00ac\u00f0qsvC\"\u00c6 \u00a6\u009a\u00be\u008e\u00a1/\u00ddD?4\u0014G\u00ba\u00d2\u00fb\\\u001e\u0083L\u00fb]\u00c7\u001717\u00ac\u00c2\u0084C\u00f0\u0083\u0005:^V\u0015\u00b0\u00bd_\u00e3\u0094\u00de\u009b\u00e49r\u00f1\u00a84-\u00db)\u001f\u0010Z\u00cb94\u00c5\u00c8>\u0017\u008bD\u00aa\u0088@\u0085\u00bc\u00ca8\u00a0\u0090\u00a5\u00ff\u00b7\u0080\u00f5\u0090\u00bda Z\u0089I1\u00cd\u001d\u00cb\u00ae\u0092P\u00bb\u00e8p\u00d4ua6\u00c5\u0099\u00ef\u0000\u001c\u00f3\u00ec >a;!\u00b6+\u00cfE\u0018\u0093[\u009ee\u00c90\u00e3\u00c4[>\u00a6P\u00acTS\u00d1\u00b5\u001a\u00f9D!\u00c3\u00e9`\u0015=\u00e1\u00e9\u0087'\u00cfh\u001d\u00f2&) \u00bf^H\u00b2V\u0010#\u0094\u00c3\u008f\"O\u00f6`Z;\u009b\u0083Y4G9-El\u00b4\u00826%\u00a7\u00fc+\u00bf*T\u00a0\u001b\u009dvVc\u00aeS\u00beT\u00f98\u001f(\u00e2\u009f]5\u00c1\u00fc\u0010\u00ab'\u00cb\u00d5x'\u00f1\u00b6A\u009d9\u00b3\u00d6#\u0098\u0091\u0010\u00be\u00d1n\"G\u00c4a2e\u00cf\u0095F.\u00b0\u0083\u00e5 \u001aR\u0088A#\u000feM\u00f4P`\u0092\u00ab\u00bd\u00cd\u00c69a[(\u008b\u0092\u00ad\\\u00f1\"0\u00a0f~\u00d1q\u0018pD\u00b7\u00c5,R\u00c6\u00df|\u00a7\u0098\u00d9\u00b9\u0085X\u0083.\u00c9C\u0007\u00e7\u00d0#@ \u0017l\u00f1{p\\\u00bfy+\u00b0B\u00baqU\u00ef\u00e65\u001a&Fx\u0003\u001fs\u00df<\u00ad\u00d5Ox\u00b7\u0002\u0010\u0089\u00f0\u0098\u00c1 \u0081|\u0090\u0086J\u00d4\u00d4\u00d4\u009d\u00d5\u00e00'\u00ee\u00fcp\f\u00eeRZ\u00a5\u001d\u00d9\u00d6\u00da\u00ae}\u00e76-\u00cd\t\u0005\u00eeo\u00d4\u00c5\u00fa\u00e32\u008d,i\u00ec\u00c2\u0004\u001b^\u00a9\u00f2\u0005hq\u00a7\u001dIw\u00d04q \u00afy\u00a1\u0087\u00ce:\u00c1W\u00c1\u00b2\u0099\u001a\u00b57\u001bR\u00e3\u0085r}E\u0006\u00dc\u0084z\u00f8\u0002\u00ddX\u00abQ\u00aa@\u00f0\u00ae\u00b9\u0016*\u009d\u00e3h\u00d1\u008f\u00af\u00f6= \u00f7\u00f2F\u00f2\u0000\u00ef\u00d5\u00af\u00ba8\u00d5v\u0088\\\u0083\u00c5Ia^\u009c\u00e3\u00e4,\u00d5wn\u00db\u00eb\u00a6ha\u00b0\u00cc\t3-AV\"\u00e4\u00dd\u00c7\u00fe\u00ee\u00a7\u008c\u0095\u00c7\u001bH\u0018\u0086\u00a4g\u0000#\u00e5W\u00a0\u0003-_\u009d(\u0093\u00acj<\u007f\u00ab*\u0015\u00ea\u00b3\"\u0018e\u00ab\u000f\u00d5B^\u00dbi[Z\u0004\u0092\u0090\u001f9s\u00b72w\u00c5/(\u00a5\n0\u00c4\u00d4\u00f5\u00d3$\u009f\u001f\f\u0096\u009c\u007f\"\u00cee\u00ebf\u00063\u008e\u008c\u0099\u00986`\u00b7'\u00a2\u00ed)\u00bb\u00d3P:\u00f3\u00a2\u00ba\u00c2\u00ef?\u00db\u009d\u00a8\u00bb[T\u00eb\u0093\u00b1PQ:\u00b1{\f\u00d3hw\u00ae\u00fe\u0083\u00a5\u0080\u0086\u001d\u00f5\"\u0085=5\u00b3\u00d6\u008d\u00cdpng{?\u008aK\u00db94\u009bB\u00b5\u00aa\u0090W\u00ba\u00bf\u00d3\u0096p|\u00c7\u00d8\u00b6\u001b\u00d2\u00b3\u00a3d\u008f\u00bd\u00b2\u00a5\u00e6W\u00e6\u00cf\u00f7{\u00e2L(\u00d1\u00e8\u00fc\u00baq\u009c\u00deQ}\u00c0=U\t\u0010\n\u008d\u0013\u00c6\"\u008e\u00db\u008d\u000b/'@\u0005R\u00b3\u00cc(UA\u0011\u00c4\u00d9\u00b0!R\u008f\u0014&@-\u00a7G&U\u0085+'\u00c8\u0098\u00ebe\u0017\u00db\u001dn1JT\u00f7\u0089\u00d4m&)x\u00c1\u0084(W\u0018\u0014\u00d4i\u00e83/\u00df\u00d4\u00c0\u00fc\u00d4\u007fM\u00c6\u0001\u0006\u00df\u00fdi*\u00d6l\u00d5\u00a4\u00ad\u000f\u0098\u0007\u00f8\u00bdp\u00e1\u00b7\u00cfH\u00b0\f\u00d2\u0018\u00b7]\u00cfN]w\u0002\u00b8\u00dc~\u00b3\u0098$\u0015y_\u00cf^%\u0089\u00f5S\u00ef\u00828\u00fc\u001f\u000f&m#\u00c4\u00bf\u00d8\u0001\u0090A\u0088\u00e7\u00db|\u00b0I\u0097`>(\u00c8\u0080j\u008f=\u00dbU\u00f3\u00feeZ\u0089\u00db\u0002*\u0092\u00fd\u00ed\u0097(9\u00e7Jr\u001f\u00cf\u00b2`,\u0007\u00e0J\u00e8S\u0018VZ\"\u008bx\u00b3\u008bkV\u00ee\u00dc\u00bc\u00a8\u00d8\u00902\u00fa<\u0018\u001c\u0001Q#\u00fe\u00101Z\u0087L%:\u00d8\u00b95\u00a5\u00c42{7\u00e85\u0010\u00f7\u00ce{{R\u00f6\u00fe\u00c3\u0015\u00d6!y\u00b5\u009aH\u009f(.\u0094H\u001c\u00d1\u00e2%\u00da\u00da\u00ea\u008f\u00fe\u00ef%3\u00e8\u0004\u0094\u00b0\u00fetm`\u00c8\u0098\u00b2\u00d3)+s\u00cf\u009a=)(j\u0080{\u00a0\u00cf \u00c3\u00ee\u00a8Qk\u0001?X\u00e5\u0018\u00beN.\u00e1\u00ed\b8\u0083\u008c\u00bc\u00ecp\u00f7\u00e7]\u00aa\u0093k\u0002+n\u00f5(\u008b\u0088\u0018sOn\u009dW\u00dbO\u00d7\u00cb\u0002{+\u000bS\u00f1\u0013\u00c9\u00b6qS\r\u0091\fW\u00a6\u00d7\u00aa\u00c3Jk\u00c82\u0014\u00b1)i\u00fa";
                        var17_6 = "k\u0013n\u00f6UI\u0086\u008dK\u00d4\u00cb.q\u00bb\u00bb\u0016\u00def\u00b7\u0007\u0083\u0002\u00d2\u001fJ\u00cc(`l\u00fdH\u009b\u0003.+\u008d:\u00d3c7\u00f8N\u0098!\u00cf\u00d92\u00a58\u0003z\u00d6\u00f8\u00fc\u00a1,\u00d8\u00d3\u00fb \u00ab\u0081\u00bb\u0015\u001cY\u0012H\u00bf\u001e\u00f9\u00ce\u00af\u000bE\u00f0\u000e\u00cd\u00c5^we\u00bf\u00ed\u00f26\u00ff$\u00d1\u008b\u00bd\u00b5\u00f5\u00ecB?\u0015\u00d5\u00dd\u00c9\u000fz\u00ae\u00fb\u00ef s\u00fdB]B\u000e\u0001\u00c4\u0012\u00dd\u0006xg1\u00e7\u00a6\u00aca{\u00c2A\u00dc\u00d0\u00e2\u00e9\u0018\u00fd\u00d9k\u0099E\u000ePt\u00cb\u0004\u00f1K\u001c>\fx\u00c7N\u00b3\u00bf\u0007*RQ\"\u00ac\u00f0qsvC\"\u00c6 \u00a6\u009a\u00be\u008e\u00a1/\u00ddD?4\u0014G\u00ba\u00d2\u00fb\\\u001e\u0083L\u00fb]\u00c7\u001717\u00ac\u00c2\u0084C\u00f0\u0083\u0005:^V\u0015\u00b0\u00bd_\u00e3\u0094\u00de\u009b\u00e49r\u00f1\u00a84-\u00db)\u001f\u0010Z\u00cb94\u00c5\u00c8>\u0017\u008bD\u00aa\u0088@\u0085\u00bc\u00ca8\u00a0\u0090\u00a5\u00ff\u00b7\u0080\u00f5\u0090\u00bda Z\u0089I1\u00cd\u001d\u00cb\u00ae\u0092P\u00bb\u00e8p\u00d4ua6\u00c5\u0099\u00ef\u0000\u001c\u00f3\u00ec >a;!\u00b6+\u00cfE\u0018\u0093[\u009ee\u00c90\u00e3\u00c4[>\u00a6P\u00acTS\u00d1\u00b5\u001a\u00f9D!\u00c3\u00e9`\u0015=\u00e1\u00e9\u0087'\u00cfh\u001d\u00f2&) \u00bf^H\u00b2V\u0010#\u0094\u00c3\u008f\"O\u00f6`Z;\u009b\u0083Y4G9-El\u00b4\u00826%\u00a7\u00fc+\u00bf*T\u00a0\u001b\u009dvVc\u00aeS\u00beT\u00f98\u001f(\u00e2\u009f]5\u00c1\u00fc\u0010\u00ab'\u00cb\u00d5x'\u00f1\u00b6A\u009d9\u00b3\u00d6#\u0098\u0091\u0010\u00be\u00d1n\"G\u00c4a2e\u00cf\u0095F.\u00b0\u0083\u00e5 \u001aR\u0088A#\u000feM\u00f4P`\u0092\u00ab\u00bd\u00cd\u00c69a[(\u008b\u0092\u00ad\\\u00f1\"0\u00a0f~\u00d1q\u0018pD\u00b7\u00c5,R\u00c6\u00df|\u00a7\u0098\u00d9\u00b9\u0085X\u0083.\u00c9C\u0007\u00e7\u00d0#@ \u0017l\u00f1{p\\\u00bfy+\u00b0B\u00baqU\u00ef\u00e65\u001a&Fx\u0003\u001fs\u00df<\u00ad\u00d5Ox\u00b7\u0002\u0010\u0089\u00f0\u0098\u00c1 \u0081|\u0090\u0086J\u00d4\u00d4\u00d4\u009d\u00d5\u00e00'\u00ee\u00fcp\f\u00eeRZ\u00a5\u001d\u00d9\u00d6\u00da\u00ae}\u00e76-\u00cd\t\u0005\u00eeo\u00d4\u00c5\u00fa\u00e32\u008d,i\u00ec\u00c2\u0004\u001b^\u00a9\u00f2\u0005hq\u00a7\u001dIw\u00d04q \u00afy\u00a1\u0087\u00ce:\u00c1W\u00c1\u00b2\u0099\u001a\u00b57\u001bR\u00e3\u0085r}E\u0006\u00dc\u0084z\u00f8\u0002\u00ddX\u00abQ\u00aa@\u00f0\u00ae\u00b9\u0016*\u009d\u00e3h\u00d1\u008f\u00af\u00f6= \u00f7\u00f2F\u00f2\u0000\u00ef\u00d5\u00af\u00ba8\u00d5v\u0088\\\u0083\u00c5Ia^\u009c\u00e3\u00e4,\u00d5wn\u00db\u00eb\u00a6ha\u00b0\u00cc\t3-AV\"\u00e4\u00dd\u00c7\u00fe\u00ee\u00a7\u008c\u0095\u00c7\u001bH\u0018\u0086\u00a4g\u0000#\u00e5W\u00a0\u0003-_\u009d(\u0093\u00acj<\u007f\u00ab*\u0015\u00ea\u00b3\"\u0018e\u00ab\u000f\u00d5B^\u00dbi[Z\u0004\u0092\u0090\u001f9s\u00b72w\u00c5/(\u00a5\n0\u00c4\u00d4\u00f5\u00d3$\u009f\u001f\f\u0096\u009c\u007f\"\u00cee\u00ebf\u00063\u008e\u008c\u0099\u00986`\u00b7'\u00a2\u00ed)\u00bb\u00d3P:\u00f3\u00a2\u00ba\u00c2\u00ef?\u00db\u009d\u00a8\u00bb[T\u00eb\u0093\u00b1PQ:\u00b1{\f\u00d3hw\u00ae\u00fe\u0083\u00a5\u0080\u0086\u001d\u00f5\"\u0085=5\u00b3\u00d6\u008d\u00cdpng{?\u008aK\u00db94\u009bB\u00b5\u00aa\u0090W\u00ba\u00bf\u00d3\u0096p|\u00c7\u00d8\u00b6\u001b\u00d2\u00b3\u00a3d\u008f\u00bd\u00b2\u00a5\u00e6W\u00e6\u00cf\u00f7{\u00e2L(\u00d1\u00e8\u00fc\u00baq\u009c\u00deQ}\u00c0=U\t\u0010\n\u008d\u0013\u00c6\"\u008e\u00db\u008d\u000b/'@\u0005R\u00b3\u00cc(UA\u0011\u00c4\u00d9\u00b0!R\u008f\u0014&@-\u00a7G&U\u0085+'\u00c8\u0098\u00ebe\u0017\u00db\u001dn1JT\u00f7\u0089\u00d4m&)x\u00c1\u0084(W\u0018\u0014\u00d4i\u00e83/\u00df\u00d4\u00c0\u00fc\u00d4\u007fM\u00c6\u0001\u0006\u00df\u00fdi*\u00d6l\u00d5\u00a4\u00ad\u000f\u0098\u0007\u00f8\u00bdp\u00e1\u00b7\u00cfH\u00b0\f\u00d2\u0018\u00b7]\u00cfN]w\u0002\u00b8\u00dc~\u00b3\u0098$\u0015y_\u00cf^%\u0089\u00f5S\u00ef\u00828\u00fc\u001f\u000f&m#\u00c4\u00bf\u00d8\u0001\u0090A\u0088\u00e7\u00db|\u00b0I\u0097`>(\u00c8\u0080j\u008f=\u00dbU\u00f3\u00feeZ\u0089\u00db\u0002*\u0092\u00fd\u00ed\u0097(9\u00e7Jr\u001f\u00cf\u00b2`,\u0007\u00e0J\u00e8S\u0018VZ\"\u008bx\u00b3\u008bkV\u00ee\u00dc\u00bc\u00a8\u00d8\u00902\u00fa<\u0018\u001c\u0001Q#\u00fe\u00101Z\u0087L%:\u00d8\u00b95\u00a5\u00c42{7\u00e85\u0010\u00f7\u00ce{{R\u00f6\u00fe\u00c3\u0015\u00d6!y\u00b5\u009aH\u009f(.\u0094H\u001c\u00d1\u00e2%\u00da\u00da\u00ea\u008f\u00fe\u00ef%3\u00e8\u0004\u0094\u00b0\u00fetm`\u00c8\u0098\u00b2\u00d3)+s\u00cf\u009a=)(j\u0080{\u00a0\u00cf \u00c3\u00ee\u00a8Qk\u0001?X\u00e5\u0018\u00beN.\u00e1\u00ed\b8\u0083\u008c\u00bc\u00ecp\u00f7\u00e7]\u00aa\u0093k\u0002+n\u00f5(\u008b\u0088\u0018sOn\u009dW\u00dbO\u00d7\u00cb\u0002{+\u000bS\u00f1\u0013\u00c9\u00b6qS\r\u0091\fW\u00a6\u00d7\u00aa\u00c3Jk\u00c82\u0014\u00b1)i\u00fa".length();
                        var14_7 = 48;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block20;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Notifier.calcString_1063(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u008b\u001e\u001aI\u0016\u00fc\u0088R\u008e\u00f3\u00aa\u0019\u00b3e\u00b2\u00fe^\u0085K\u00cft\u00cb\u00ab\u00e3\u00e4\u00dd\u00e6\u00a5S\u0088\"\u00dd\u00ecn-U\u00b2\u00e6\u00c9\u00b1 \u00e5\u00b1\u00a0U\u00f8U- \u001a\u00f3\u008f\u001b\u0007\u009a\u00f5\u00ba\u00ab\u00ab\u0018\u00de'\u00a3\u00ea\u008d`/\u00e6^W\u0013\u0015\u00b5\u00acZ\u00e9\u00d7\u0019\u00cd\u00f9,";
                            var17_6 = "\u008b\u001e\u001aI\u0016\u00fc\u0088R\u008e\u00f3\u00aa\u0019\u00b3e\u00b2\u00fe^\u0085K\u00cft\u00cb\u00ab\u00e3\u00e4\u00dd\u00e6\u00a5S\u0088\"\u00dd\u00ecn-U\u00b2\u00e6\u00c9\u00b1 \u00e5\u00b1\u00a0U\u00f8U- \u001a\u00f3\u008f\u001b\u0007\u009a\u00f5\u00ba\u00ab\u00ab\u0018\u00de'\u00a3\u00ea\u008d`/\u00e6^W\u0013\u0015\u00b5\u00acZ\u00e9\u00d7\u0019\u00cd\u00f9,".length();
                            var14_7 = 48;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block20;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = Notifier.calcString_1063(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block21;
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
                Notifier.listOfString = var18_3;
                Notifier.listOfString_1 = new String[33];
                Notifier.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "wbFr\u00afg\u009f\u0003~o\u007f\u009d'\u00ca\u00bb\u009c\u00c5\u00fc\u00d4<\u00b0E\\\u00d8";
                var5_15 = "wbFr\u00afg\u009f\u0003~o\u007f\u009d'\u00ca\u00bb\u009c\u00c5\u00fc\u00d4<\u00b0E\\\u00d8".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block22;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "*\u00e9\u0080\u00e9\u001c\u0010!\u0007\u00b0\\R\u00be\u00a8\u001ap~";
                    var5_15 = "*\u00e9\u0080\u00e9\u001c\u0010!\u0007\u00b0\\R\u00be\u00a8\u001ap~".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block22;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block23;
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
        Notifier.listOfLong = var6_12;
        Notifier.listOfInteger = new Integer[5];
        Notifier.trayIcon = null;
        try {
            5662714498585525694L ^ var20;
            var23_20 = "[AZ\\LFAUJ_\u0006S[UY\\@WZ\u001b[\\\u0004\\LUMk\u0018\u0002Q\u0005\u001f\u001aYZN";
            var26_21 = Notifier.class.getClassLoader().getResourceAsStream("rusherhack/graphics/rh-head_16x16.png");
            1617035226617465264L ^ var20;
            Notifier.trayIcon = new TrayIcon(ImageIO.read(var26_21), "rusherhack", new PopupMenu());
        }
        catch (Throwable var22_22) {
            5343832481210881043L ^ var20;
            var29_23 = "o)@$L,\t<FhZ-]=Yh]:H1\t!J'G";
            v15 = new Object[4 ^ 5];
            v15[3 ^ 3] = var22_22;
            JsonConfigurationUtil.CONST_4230.error("Failed to setup tray icon", v15);
            Notifier.listOfString[26] = "\u008e\u008f\u00b3\u00b3.\u00edc\u008b";
            Notifier.listOfString_2[3] = "java/lang/Integer";
            Notifier.listOfString_2[5] = "java/lang/Boolean";
            Notifier.listOfString_2[19] = "java/lang/Void";
        }
    }

    private static Throwable calcThrowable_40(Throwable throwable) {
        return throwable;
    }

    private static String calcString_1063(byte[] byArray) {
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

    private static String calcString_1064(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2BB3;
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
            Notifier.listOfString_1[n2] = Notifier.calcString_1063(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1309(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Notifier.calcString_1064(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1495(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1303(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x24AD;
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
            Notifier.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1304(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Notifier.calcInt_1303(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1496(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1305(long l, long l2) {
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
            case 1 -> 6;
            case 2 -> 13;
            case 3 -> 16;
            case 4 -> 8;
            case 5 -> 33;
            case 6 -> 60;
            case 7 -> 45;
            case 8 -> 15;
            case 9 -> 44;
            case 10 -> 5;
            case 11 -> 17;
            case 12 -> 32;
            case 13 -> 1;
            case 14 -> 47;
            case 15 -> 23;
            case 16 -> 57;
            case 17 -> 3;
            case 18 -> 46;
            case 19 -> 28;
            case 20 -> 39;
            case 21 -> 63;
            case 22 -> 19;
            case 23 -> 30;
            case 24 -> 22;
            case 25 -> 26;
            case 26 -> 51;
            case 27 -> 11;
            case 28 -> 53;
            case 29 -> 41;
            case 30 -> 56;
            case 31 -> 62;
            case 32 -> 27;
            case 33 -> 34;
            case 34 -> 21;
            case 35 -> 4;
            case 36 -> 9;
            case 37 -> 58;
            case 38 -> 61;
            case 39 -> 7;
            case 40 -> 0;
            case 41 -> 43;
            case 42 -> 55;
            case 43 -> 52;
            case 44 -> 36;
            case 45 -> 31;
            case 46 -> 37;
            case 47 -> 10;
            case 48 -> 25;
            case 49 -> 59;
            case 50 -> 49;
            case 51 -> 50;
            case 52 -> 48;
            case 53 -> 38;
            case 54 -> 54;
            case 55 -> 42;
            case 56 -> 18;
            case 57 -> 12;
            case 58 -> 2;
            case 59 -> 40;
            case 60 -> 20;
            case 61 -> 35;
            case 62 -> 14;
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
        Notifier.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1046() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001d\u007fMx\u000bz\u0001eO$\u0011n\u0011f\u00045\u0016}\u0017#_\"\u0010c\u0001#z7\u0010}";
        objectArray[1] = "\u001b<>\u001e>\u0015\u00103/QC\r\u00034&\u0018";
        objectArray[2] = "*\n)oxJ*\n>3tE0A>-tP70ju#";
        objectArray[3] = Integer.TYPE;
        Notifier.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "LX\u0004\u0003-\u0000PB\u0006_7\u0014@AMN3\u001cFD\u0017\u0003>\u0005J\u0004\u0016Y6\u0019P\u0004\fO5\u0010@^\u0010\u0003\u001b\u001cNO\r^6\u001aM";
        objectArray[5] = Boolean.TYPE;
        Notifier.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "F\u0003Juk3F\u0003])g<\\H]7g)[9\to5c";
        objectArray[7] = "u<~9v\u0016u<iez\u0019owi{z\fh\u00068\"-N";
        objectArray[8] = "Oq6nwEOq!2{JU:!,{_RKwy*\u0018";
        objectArray[9] = "vC\u0010)Q\u0013vC\u0007u]\u001cl\b\u0007k]\tkyW6\f";
        objectArray[10] = "@\u0015zT[5@\u0015m\bW:Z^m\u0016W/]/6K\u0002o";
        objectArray[11] = "\u0005\bNi/G\u0019\u0012L55S\t\u0011\u0007$2@\u000fTZ\")F\u0003\u0014Ni\u000eW\u001e\u000e@):";
        objectArray[12] = "xh+5$zsg:zEtxl> ";
        objectArray[13] = "T\u001cJzZiH\u0006H&@}X\u0005\u00037Du^\u0000YzIlR@X ApH@d:XiO,X=Dx^\u001c";
        objectArray[14] = "|E\rR\f&`_\u000f\u000e\u00162p\\D\u001f\u0012:vY\u001eR\u0017>c[D\u054f";
        objectArray[15] = "\b,>\u0015A\u0018\u00146<I[\f\u00045wX\\\u001f\u0002p*^G\u0019\u000e0>\u0015q\u0002\b2<Z]>\u0002*-R]\n";
        objectArray[16] = "\u0004%i\u0015S0\u0018?kII$\b< XM,\u000e9z\u0015H(\u001b; \u0347";
        objectArray[17] = "i&9\f\u0005bu<;P\u001fve?pA\u001b~c:*\f\u0016goz;T\u0012yr'pL\u0012cq;,IYRp10V've?;V";
        objectArray[18] = "MJ\u0019\u0000OoMJ\u000e\\C`W\u0001\u000eBCuPp_\u001b\u001b0";
        objectArray[19] = Void.TYPE;
        Notifier.listOfString_2[19] = "java/lang/Void";
        objectArray[20] = "\u007f0ezF&t?t5*%z=vz\u0006";
        objectArray[21] = "\br7sa\u001a\u0003}&<\u001b\u001e\u0010|6s-\u001a\u0007";
        objectArray[22] = "\u000fc\u0015G&}\u0004l\u0004\bKy\u0004p0Cyd\u0000l\u0000C";
        objectArray[23] = "\n_V\u001fg=\u0016ETC})\u0006F\u001fRy!\u0000CE\u001ft8\f\u0003v]z*\u0004AB";
        objectArray[24] = "![\u0011CA#=A\u0013\u001f[7-BX\u000e_?+G\u0002CR&'\u0007\u0013\u001bV8:ZX\u000e_?+G\u0002CZ8:L\u0004\u0003R:`l\u0000\b]\"\u0000F\u0002\u0004U?-H\u0002\u0004\\8";
        objectArray[25] = "r\u001b=\" Xn\u0001?~:L~\u0002to=_xG4c&D{\u00009m&Dr\u0007tB=Yt\u000f3o3Yt\u00064X+]x";
        objectArray[26] = "VK+\u00013aJQ)])uZRbL-}\\W8\u0001 dP\u00179[(xJ\u0017\u000fG `lM%C2";
        objectArray[27] = "Bzu\u0007nr_o-22rQR`\t.";
        objectArray[28] = "4F\u0012?}\u0016)SJ\n!\u0016'n\u00071=S\u0013B\u0017-2\u0010;s\u001d.6";
        objectArray[29] = "c\\\u0006ZnQ\u007fF\u0004\u0006tEoEO\u0017pMi@\u0015Z}Te\u0000\u0004\u0002yJx]O\u0017pMi@\u0015ZYRi@\u0015%iMx";
        objectArray[30] = "ID+\u0018u)U^)Do=E]bUk5CX8\u0018f,O\u0018)@b2REbUk5CX8\u0018B*CX8gr5R\u0012\u001eSf/IX";
        objectArray[31] = ",\u001c@&(P1\t\u0018\u0014\u007fB2\u0018[\u0013tP?";
        objectArray[32] = "N/\u001e \nHR5\u001c|\u0010\\B6Wm\u0017ODs\u0015a\u001fZH3\u001e 1qN:";
        objectArray[33] = "e6F.Mt\u0010\u0016M!\\;q\u0018F*Xa\u0005";
        objectArray[34] = "\u001c)*,ma\u00003(pwu\u00100cas}\u001659,~d\u001au+g~`\u0006)(,r{\u0017.!g1Y\u001c?8nz";
        objectArray[35] = "-\r`\u000f\u0015\u001e1\u0017bS\u000f\n!\u0014)B\b\u0019'QkN\u0000\f+\u0011`\u000f.'-\u0018`D\u0015";
        objectArray[36] = "h8)mQ\u001ft\"+1K\u000bd!` O\u0003b$:mB\u001and=:P\u001eb'`\nm\u0005s#(*@\u000bs#!-n\u000bi+)&Q";
        objectArray[37] = "\u007fu\u0002\u000f=\u001cco\u0000S'\bslKB#\u0000ui\u0011\u000f.\u0019y)7T<\u0001uu-@,\u0002QW,";
        objectArray[38] = "I^\u000e\u0011eiUD\fM\u007f}EGG\\{uCB\u001d\u0011vlO\u0002\u000fZvhS^\f\u0011zsBY\u0005Z9HIK\u000eSr}D@\frxxS@\f";
        objectArray[39] = "\u000egf@\r\\\u0005hw\u000f`\\\u0005ucmLQ\u0000cb";
        objectArray[40] = "\u0011\"\\@\u0005u\u0014mcO[i\u000f\u0010^SN}\u0016";
        objectArray[41] = "<\u0007;\u000bN\u0005 \u001d9WT\u00110\u001erFP\u00196\u001b(\u000b\u0463";
        objectArray[42] = "p{\f[\u0003\u001cla\u000e\u0007\u0019\b|bE\u0016\u001e\u001bz'\u0007\u001a\u0016\u000evg\f[=\u0006xn\u000e\u0007";
        objectArray[43] = "s\u001f(lLjx\u00109#!jx\r-";
        objectArray[44] = "\u000f%P\u0018\u001dW\f)G\u001e\u0000\u0010\njo\u0014\u0004\u001e\u0000\ri";
        objectArray[45] = "N%HbP\u000eS0\u0010j\u0013\u000eC!\u0010A\u000b\tB!Lf\u001a&I%Yf";
        objectArray[46] = "2EqTcW2Ef\boX(\u000ef\u0016oM/\u007f4L;\t";
        objectArray[47] = "\n:\u001c\"F\u0001\u0016 \u001e~\\\u0015\u0006#UoX\u001d\u0000&\u000f\"]\u0019\u0015$UiB\u0011\u000b<\b\"S\u0015\b-U\u0132";
        objectArray[48] = "BU&:*Zkl: (\u0006qx*#c\u0017vk,f>\u0011mm &*ZJ|=<$\u001a~\"";
        objectArray[49] = "-s\u0012b}\u00141i\u0010>g\u0000!j[/c\b'o\u0001bn\u0011+/\u0013)n\u00157s\u0010bb\u000e&t\u0019)!,-e\u0000 j\"#u\u0010+`\u0013;";
        objectArray[50] = "\u0011\u001ar{`Sd:ytq\u001c\u0019\"jsxUq";
        objectArray[51] = "B\u000e)3Hgk75)J;q#%*\u0001*v0#o\\,m6//HgJ'25F'~y";
        objectArray[52] = "TAs\u0007,0\n\\y\u0001\u0017i\u0000O\u007fX{[P\r%\u000f\u00176PSyG'rRY!?";
        objectArray[53] = "\u001aw:%Ca\u001c-t$>o\u00174\u00183Fmz(( E|\u0019$|+\u000e\u0000";
        objectArray[54] = "\u000b5mr\u001dqAi`kr,KNwg\u001e \\\n+p\u001c+\\4/g\u0002&0";
        objectArray[55] = "\"H;\u0018{?\u007f\u001cl\u0012\u0007?~\u001c\f_m\r\u007f\f+Ca9ip%M:2b\u00195\u0012b'\u0012\u001c.M|/|\u000f1\u001bvV";
        objectArray[56] = "Ou\re\u0019M\u0001|S8bA\u001cqU?\u000esH0\u000bib\u001f\u000fcS4\\\u001b\u0018}^X";
        objectArray[57] = "zVZ:^\"=\nU1d0\"WC\u000f]a{\r;bY;#J\u000b&[1{2";
        objectArray[58] = "l\u001aSudz1N\u0004\u007f\u0018|1^a&|n1\"\u000f?i)3D\u00005)s\\";
        objectArray[59] = "?>*\u001dn>0%5\u0019R\u0015\u000f\u0001\u0004{#4+<s\u0015,/48";
        objectArray[60] = "d\t(h-Em\u0013i(O\u0012q\u0013\u001223\u001cr\u000e?<3\u001c{\t\u0011<)\u0014s\u0002.U7\u0016y\u0013%'t\r~\u0016T";
        objectArray[61] = "lmnT~\n>u.UB\u021b]|)\t#\b<zy[>";
        objectArray[62] = "\u0005t\u0011U-E\u00004P\u0015\u0010\u0017\u0002xt\u0002{\u001b\u0002x,\u0000k\u0015\u001fuA\u0001p\u0001\u000b\u0004";
        objectArray[63] = "H\nB\u0010\u000ek\u0011\u0012\u001f\u0016voC\u000b>\t\u0019oC\rz\t\u0006aB\u0019E\u0010KiDw";
        objectArray[64] = ",%\u0006\t\u0017(~=F\b+\u01e8\u001dgE\n\u0012gd#ES\u0017\u0017q'\u0015\u0014Ryb8C\u001e+";
        objectArray[65] = "X\u001d!YRzP\u0018.\u0004+aRA.\u000fBmkO.\u001fF\u000b\u000eX$\u0004G5\nO:\t+";
        objectArray[66] = "c\u0018!N\u0003/1\u0000aO?yR\u000e-R\u0003l+\\0DX\u0010?\u0013'\u0014Cim\u000e1O?";
        objectArray[67] = "\u001b]nB\bsIE.C4\u0406*Gc\u0014\u0005sI]mJH";
        objectArray[68] = "a\u00119lJKn\u0015&k)S|T;kgOzK3oUIfAZ*\u0016M9^#n\u0016\u0014<.c,L\u0011pW',\u0015\u0014\u0000";
        objectArray[69] = "\u000b`OG\u001c[Jo\u0014@~\u001b\u001boF \u0005\\\u001dlEGE\u0005\u0012z*^\u001aP\u001c9C]\u0014\u0002G\u0006";
        objectArray[70] = "\\\u001cSC_p\u000e\u0004\u0013Bc\u048dm\r\u0014\u001e\u0002r\f\u000bDL\u001f";
        objectArray[71] = "k\u0005\u0011\t6d9\u001dQ\b\n\u0144Z\u0014VTkf;\u0012\u0006\u0006v";
        objectArray[72] = "1UVmS\ncM\u0016lo\u0417\u0000D\u00110\u000e\baBAb\u0013";
        objectArray[73] = "+/\u0016(Mh#*\u0019u4g/p\u0000~swF/\u0003}Rux+\u0014c_\u0019+/\u0016(Mh#*\u0019u4";
        objectArray[74] = "\u007f11?[\u001atir%5+[\u0019\fFW\fg.%6\\T$4";
        objectArray[75] = "ZCo\u000e+u\u001eC6\u000b[p\u00048mH6v(\u0015qZ[5\\\u00193G\"q\\@67";
        objectArray[76] = "\b\u0007\ri7wZ\u001fMh\u000b\u02da9\u0016J4juX\u0010\u001afw";
        objectArray[77] = "\u001a%|N\u000b\u001dS,vAv\b\u00041w\u001a\u001bt\u000f'w\u0005\u000f\u001a\u001c8!\u000fv";
        objectArray[78] = "\u000e\u0016\u007f\u0013\u001aCJ\u0016&\u0016jAK@`V\u0011eVUz*S\u0005R\u0010jS\u0017\u0005\u000b\u0015\u001a\u0011\u0014TQE$\u0015\u0003J\\)";
        objectArray[79] = "#^HA{\u0002/\nC\n\u0007\f:OC^|asB[\u0000h\u0007|H\u001bZ\u0007Z=\\LV9^*BA:";
        objectArray[80] = "\u0006,u@:\u0005P|b\u0019T\u0013ViT\u0003.\u001d]z\u000fFk\u0019\u0002ev\u0002k@\u0007\u0015";
        objectArray[81] = "kfDDD<h1\u0017?R\u0006n>\u0019\u0006\u000e\u007f*>@\u0003~?hdEO\u0007{h=@?";
        objectArray[82] = "\tE\u0002*|C\u0013K\\gCL\tOJ\u007f*Q-YI`*O\u00054\u000b$&\u0019\u0018MO$\u007f\u001ch\r\r~zP\u0011I\r'\u007f \nRHb-P\u0001\n\u000bxCL\u0011[Ib-_\u000e\rC\u001b";
        objectArray[83] = "d32d\u0000P~9va=Nm&,qP4a2{>\u0002W{<%s=Xy,0vSKfz:\u000f";
        objectArray[84] = "K$\u001eI\u000bH\u0012:\u000e\\d\u0018E:=O\r\fO gF_\rX\"\u0005G\u0007\u001dNF";
        objectArray[85] = "\"\u000f|XY+.\u0005~Y>%y\u0011jd\u0001p%t/\nDqp\ryZS(\u001e";
        objectArray[86] = "l\u00039!x\u0016.Z3q\u0001\u00026\u0000q\u001f;Sa\\\tu8\u0013n\u000bp#h\u00047e";
        objectArray[87] = "7;v\\|7y2(\u0001\u00070h.*\rPg6yra>,e{u]`1o}";
        objectArray[88] = "N_mc\u0007j\u0010Bge<3\u001aQa<P\u0001J\u0011>d<kNW>5E=\u001e@g[";
        objectArray[89] = "\u000fqy\u0011!F\\#u\u000bQQ>+-\u001eh\rGo-Gm}\u0007-wB!\u0004C-.GQ";
        objectArray[90] = "*QYJ-\u0019<J\u001e]\u0016\u01f4@\u000b^Fp\\pO\\L($";
        objectArray[91] = "\u0002CWj9<\u0003\u0013Wo^=\u0004\u0003\u0004i%PM\u000e\u001c716B\u0004\\m^k\u0003\u0010\u000ba`o\u0014\u000e\u0006\r";
        objectArray[92] = "\u0016=nA,b\f7*D\u0011i\u001f1L[jz\u001f(KPxwr)gSz;\u00163m\u0017\u007f\u0006";
        objectArray[93] = "t#:\u0001\u0002\bq9&\u0001\u007f\u051f\u000f/=\u0017\u0007Xdl\"\u001aO";
        objectArray[94] = "bu\tW\u0003}0mIV?\u01feSdN\n^\u007f2b\u001eXC";
        objectArray[95] = "wcVjj\u0007mi\u0012oW\u0002hHRy/\u0004ioBmWXm}Imi\\zcD\u0001";
        objectArray[96] = "#\u0007`]Opz\u001f=[7a(\u00159XKv?!5_Kz#\u0015##Etx\u001e(JU+ \u000bXONt>\u00036\\Q\"4z";
        objectArray[97] = "&%\u0016{H<t=Vzt\u01fb\u00174Q&\u0015>v2\u0001t\b";
        objectArray[98] = "0I'1\"{<\u001d,z^Y\u0016k\u0002J>t2^9)2 9\u0015";
        objectArray[99] = "rG\u0005\u0018SJ8\u001b\b\u0001<;\u000f4x_\u0003\u000b5\u0017D\u0015_\u0006,";
        objectArray[100] = "oQr\u001cxz0\u00032@@npI$\u0006@:5Vz\f9~5\u000f\u007f|%sk\b.\u0018#zc\\C\u00109lqJ-\u0003&:{3";
        objectArray[101] = "8\u0004Um\u001d#.\u001f\u0012z&\u04d3R^Ra@fb\u001aPk\u0018\u001e";
        objectArray[102] = "Ih7LNhO2yM3fD+\u0015FCu)jpQ\fgP< FU\t";
        objectArray[103] = "U\b\u0010\u001e\u0011=\u0016\u0013\u0017\u001b`\"W\u0019\u0012\u0018`v\u0012\u0006L\u0012\u00192\u0012_Ib\f6B\u0018\f\f\u001f)\u0014\u0012u";
        objectArray[104] = "@!qp}X\u001291qA\u055aq06- Z\u00106f\u007f=";
        objectArray[105] = "Hin\"[X\u001aq.#g\u026dyx)\u007f\u0006Z\u0018~y-\u001b";
        objectArray[106] = "b+\u007f]xu;3\"[\u0000wh:\u000eGaw\u007f;<#r.}2vHq'4&GOyq\u007f/)\\f'uV";
        objectArray[107] = "4&z\noj%5?H^t#5\u001fZ%|33.Z\u0017`\u00155?Z7~NpzRgk74z\u000bb\u001b5t.]1|u-!K^";
        objectArray[108] = "(\u000e\u001ciIc%\u0006](6w8\u0018*5_c. \u00068Zu/d\u001b>\t%d\u0015\n-LgU";
        objectArray[109] = "#\u0013\u00016\u0002\u0002&\rI&s\u00bf\\\nE|\u0014\u00140\u000b\u0015|\u0011s";
        objectArray[110] = "x(\u0015\u0004~]<(L\u0001\u000eO&q\fToB:\u0017\u001e@v@;)\u0014V~EA,\u000eShH\u007f(\u0019Me$";
        objectArray[111] = "D\u0014f\u0003=L\u0016\f&\u0002\u0001\u04ceu\u0005!^`N\u0014\u0003q\f}";
        objectArray[112] = "4p`\u000bv=!pb\rJ50J9Orm #wF,0";
        objectArray[113] = "!B'#\u007f, \u001a75\u001b\u0002\u0004\"\u0016\u0014]\b\b2\u0001S\u007fu?\t91~-/\u001f";
        objectArray[114] = "\u0018>jj\u0014j\u00024.o)g\u0010\"\u0013`X>MqpzV`\u0000N\u007fxFu\u0005 lg\u0010\u007f|";
        Object[] objectArray2 = objectArray;
        objectArray[115] = "\u000b\u001d\u0013\r:TY\u0005S\f\u0006\u04a3:\fTPgV[\n\u0004\u0002z";
    }

    private static Class calcClass_935(long l, long l2) {
        Class<?> clazz = null;
        int n = Notifier.calcInt_1305(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Notifier.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2805(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2806(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2807(long l, long l2) {
        int n = Notifier.calcInt_1305(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Notifier.calcClass_935(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Notifier.calcClass_935(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Notifier.calcField_2805(clazz3, string2, clazz2)) != null) {
                    Notifier.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Notifier.calcField_2806(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Notifier.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Notifier.calcClass_935(908246021889221L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2805(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2806(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2807(long l, long l2) {
        int n = Notifier.calcInt_1305(l, l2);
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
                clazz3 = Notifier.calcClass_935(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Notifier.calcClass_935(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Notifier.calcMethod_2805(clazz, string, clazz2, n2, classArray2)) != null) {
                        Notifier.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Notifier.calcClass_935(908246021889221L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Notifier.calcMethod_2806(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Notifier.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Notifier.calcClass_935(908246021889221L, 0L);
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

    private static MethodHandle calcMethodHandle_935(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'w' || c == 'Z' || c == '\u00e3' || c == '$') {
                field = Notifier.calcField_2807(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'w' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'Z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Notifier.calcMethod_2807(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'I' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1310(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Notifier.calcMethodHandle_935(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1497(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Notifier.class, "calcObject_1309", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Notifier.class, "calcInt_1304", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Notifier.class, "calcObject_1310", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

