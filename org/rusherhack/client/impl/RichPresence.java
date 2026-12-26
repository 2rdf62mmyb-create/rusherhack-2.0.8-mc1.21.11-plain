/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.IPCListener;
import com.jagrosh.discordipc.entities.DiscordBuild;
import com.jagrosh.discordipc.entities.RichPresence;
import com.jagrosh.discordipc.entities.pipe.PipeStatus;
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
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.network.protocol.Packet;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import org.rusherhack.client.CipherUtil10;
import org.rusherhack.client.CipherUtil2;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.CipherUtil14;
import org.rusherhack.client.impl.CipherUtil22;
import org.rusherhack.client.impl.CipherUtil28;
import org.rusherhack.client.impl.CipherUtil29;
import org.rusherhack.client.impl.CipherUtil36;
import org.rusherhack.client.impl.CipherUtil40;
import org.rusherhack.client.impl.CipherUtil41;
import org.rusherhack.client.impl.CipherUtil7;
import org.rusherhack.client.impl.CipherUtil9;
import org.rusherhack.client.impl.Mode27_2;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.ShortListHudElementUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class RichPresence
extends ToggleableModule {
    private final Timer timer;
    private int intValue;
    private final StringSetting stringSetting;
    private final StringSetting stringSetting_1;
    private final SettingUtil settingUtil;
    private final List<SettingUtil> list;
    private final BooleanSetting booleanSetting;
    private final NullSetting nullSetting;
    private final NullSetting nullSetting_1;
    private final StringSetting stringSetting_2;
    private final SettingUtil settingUtil_1;
    private final EnumSetting<Mode27_2> enumSetting;
    private final NumberSetting<Long> numberSetting;
    private int intValue_1;
    private final NullSetting nullSetting_2;
    private final NullSetting nullSetting_3;
    private int intValue_2;
    private static final IPCClient CONST_2742;
    private final StringSetting stringSetting_3;
    private final NullSetting nullSetting_4;
    private final SettingUtil settingUtil_2;
    private int intValue_3;
    private final SettingUtil settingUtil_3;
    private final StringSetting stringSetting_4;
    private static final String CONST_2748;
    private final StringSetting stringSetting_5;
    private final SettingUtil settingUtil_4;
    private static final RichPresence.Builder CONST_2751;
    private long longValue;
    private final Timer timer_1;
    private final BooleanSetting booleanSetting_1;
    private final SettingUtil settingUtil_5;
    private final StringSetting stringSetting_6;
    private final SettingUtil settingUtil_6;
    private final BooleanSetting booleanSetting_2;
    private final StringSetting stringSetting_7;
    private final BooleanSetting booleanSetting_3;
    private final StringSetting stringSetting_8;
    private final SettingUtil settingUtil_7;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Long[] listOfLong_1;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public RichPresence() {
        long l = longValue_1 ^ 0x3F7271E73E80L;
        long cfr_ignored_0 = 0x3718D6BBAF174251L ^ l;
        long cfr_ignored_1 = 0x1D04B594B049A548L ^ l;
        super("RichPresence", "Adds Discord Rich Presence", ModuleCategory.CLIENT);
        RichPresence richPresence = this;
        long cfr_ignored_2 = 0x144DA509DD4249CAL ^ l;
        this.enumSetting = new EnumSetting<Mode27_2>("Mode", Mode27_2.BASIC);
        RichPresence richPresence2 = this;
        long cfr_ignored_3 = 0x79A044B9C672BD17L ^ l;
        long cfr_ignored_4 = 0x261FCED7F8991E1AL ^ l;
        long cfr_ignored_5 = 0x6BD0B9453E751DCL ^ l;
        long cfr_ignored_6 = 0x59F21507D42D28BFL ^ l;
        richPresence.numberSetting = new NumberSetting<Long>("Delay", 2000L, 200L, 10000L);
        RichPresence richPresence3 = this;
        long cfr_ignored_7 = 0x16720189D2D3F80AL ^ l;
        this.booleanSetting = new BooleanSetting("Queue", 5 >> 2);
        RichPresence richPresence4 = this;
        long cfr_ignored_8 = 0x24BFE5CA6F761E4FL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Priority", (3 ^ 3) != 0);
        RichPresence richPresence5 = this;
        long cfr_ignored_9 = 0x460BBA2B8B8600FAL ^ l;
        this.nullSetting_2 = new NullSetting("Basic Customization").setVisibility(() -> {
            long l = longValue_1 ^ 0x1734CE2F30AEL;
            return ((Mode27_2)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode27_2.BASIC);
        });
        RichPresence richPresence6 = this;
        long cfr_ignored_10 = 0x30B0F9B2B4A6137EL ^ l;
        richPresence6.booleanSetting_1 = new BooleanSetting("ServerIP", 3 >> 2);
        RichPresence richPresence7 = this;
        long cfr_ignored_11 = 0x1A4400B7F059FFC7L ^ l;
        richPresence6.nullSetting_3 = new NullSetting("Advanced").setVisibility(() -> {
            long l = longValue_1 ^ 0x50E94F363FF7L;
            return ((Mode27_2)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode27_2.ADVANCED);
        });
        RichPresence richPresence8 = this;
        RichPresence richPresence9 = this;
        long cfr_ignored_12 = 0x30155B1B9AAD932CL ^ l;
        richPresence9.booleanSetting_3 = new BooleanSetting("Globals", 3 >> 2);
        RichPresence richPresence10 = this;
        long cfr_ignored_13 = 0x212913B541753797L ^ l;
        richPresence8.stringSetting_3 = new StringSetting("ImageURL", "");
        RichPresence richPresence11 = this;
        long cfr_ignored_14 = 0x66280A4D507CE5F0L ^ l;
        richPresence10.stringSetting_1 = new StringSetting("GlobalDetails", "");
        RichPresence richPresence12 = this;
        long cfr_ignored_15 = 0x3397ECD008675235L ^ l;
        richPresence8.stringSetting_4 = new StringSetting("GlobalState", "");
        RichPresence richPresence13 = this;
        long cfr_ignored_16 = 0x4CA8C9E5C4FF79D8L ^ l;
        richPresence8.nullSetting = new NullSetting("Main Menu");
        RichPresence richPresence14 = this;
        long cfr_ignored_17 = 0x5DB6DB34D9D31C1AL ^ l;
        long cfr_ignored_18 = 0x4CA8C9E5C4FF79D8L ^ l;
        richPresence8.stringSetting_2 = new StringSetting("Details", "Main Menu").setNameVisible(5 >> 3);
        RichPresence richPresence15 = this;
        long cfr_ignored_19 = 0x75C68A2896261474L ^ l;
        long cfr_ignored_20 = 0x34C4BDB8CAE2ACEAL ^ l;
        richPresence8.stringSetting_6 = new StringSetting("State", "https://rusherhack.org/").setNameVisible((3 & 4) != 0);
        RichPresence richPresence16 = this;
        long cfr_ignored_21 = 0x105773DB5380E33CL ^ l;
        richPresence8.nullSetting_4 = new NullSetting("In Queue").setVisibility(this.booleanSetting::getValue);
        RichPresence richPresence17 = this;
        RichPresence richPresence18 = this;
        RichPresence richPresence19 = this;
        RichPresence richPresence20 = this;
        long cfr_ignored_22 = 0x4AF39CCEED95ECFBL ^ l;
        long cfr_ignored_23 = 0x515FFCE1E70DA83L ^ l;
        richPresence20.stringSetting_5 = new StringSetting("Details", "Playing %server-ip%").setNameVisible(3 >> 2);
        RichPresence richPresence21 = this;
        long cfr_ignored_24 = 0x5424EB4E9647485BL ^ l;
        long cfr_ignored_25 = 0x64D00DC46740B51FL ^ l;
        richPresence19.stringSetting_7 = new StringSetting("State", "In queue").setNameVisible(3 >> 2);
        RichPresence richPresence22 = this;
        long cfr_ignored_26 = 0x16F9D95FB077F747L ^ l;
        richPresence21.nullSetting_1 = new NullSetting("In Game");
        RichPresence richPresence23 = this;
        long cfr_ignored_27 = 0x4AF39CCEED95ECFBL ^ l;
        long cfr_ignored_28 = 0x5DF1D8450A67B53EL ^ l;
        richPresence19.stringSetting_8 = new StringSetting("Details", "Playing %server-ip%").setNameVisible((2 & 5) != 0);
        RichPresence richPresence24 = this;
        long cfr_ignored_29 = 0x5424EB4E9647485BL ^ l;
        long cfr_ignored_30 = 0x34C4BDB8CAE2ACEAL ^ l;
        richPresence19.stringSetting = new StringSetting("State", "https://rusherhack.org/").setNameVisible(5 >> 3);
        RichPresence richPresence25 = this;
        richPresence19.timer_1 = new Timer();
        RichPresence richPresence26 = this;
        richPresence19.timer = new Timer();
        richPresence18.intValue_1 = -1;
        richPresence18.intValue_2 = -1;
        richPresence17.intValue = 3 >> 1;
        richPresence17.intValue_3 = 3 >> 1;
        this.longValue = System.currentTimeMillis();
        RichPresence richPresence27 = this;
        richPresence27.list = new ArrayList<SettingUtil>();
        RichPresence richPresence28 = this;
        long cfr_ignored_31 = 0x7E68FDB2DABDBCCDL ^ l;
        this.settingUtil_6 = new CipherUtil22(this, "server-ip");
        RichPresence richPresence29 = this;
        long cfr_ignored_32 = 0x979DF25BEA7B5ECL ^ l;
        this.settingUtil = new CipherUtil29(this, "dimension");
        RichPresence richPresence30 = this;
        long cfr_ignored_33 = 0x60FD694710B901FDL ^ l;
        this.settingUtil_7 = new CipherUtil36(this, "queue-position");
        RichPresence richPresence31 = this;
        long cfr_ignored_34 = 0x25A1E7C91B49262FL ^ l;
        this.settingUtil_4 = new CipherUtil14(this, "queue-length");
        RichPresence richPresence32 = this;
        long cfr_ignored_35 = 0x6C7C260545FF2B85L ^ l;
        this.settingUtil_3 = new CipherUtil28(this, "username");
        RichPresence richPresence33 = this;
        long cfr_ignored_36 = 0x5E402C2C5CF29082L ^ l;
        this.settingUtil_1 = new CipherUtil40(this, "health");
        RichPresence richPresence34 = this;
        long cfr_ignored_37 = 0x709F344D91259BF5L ^ l;
        this.settingUtil_5 = new CipherUtil7(this, "hunger");
        RichPresence richPresence35 = this;
        long cfr_ignored_38 = 0x484FD792042BE259L ^ l;
        this.settingUtil_2 = new CipherUtil9(this, "saturation");
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.booleanSetting_2;
        this.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3 >> 1];
        settingArray2[3 >> 2] = this.booleanSetting_1;
        this.nullSetting_2.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[4];
        settingArray3[3 ^ 3] = this.booleanSetting_3;
        settingArray3[2 ^ 3] = this.nullSetting;
        settingArray3[2] = this.nullSetting_4;
        settingArray3[3] = this.nullSetting_1;
        this.nullSetting_3.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[3];
        settingArray4[5 >> 3] = this.stringSetting_3;
        settingArray4[5 >> 2] = this.stringSetting_1;
        settingArray4[2] = this.stringSetting_4;
        this.booleanSetting_3.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[2];
        settingArray5[3 & 4] = this.stringSetting_2;
        settingArray5[5 >> 2] = this.stringSetting_6;
        this.nullSetting.addSubSettings(settingArray5);
        Setting[] settingArray6 = new Setting[2];
        settingArray6[5 >> 3] = this.stringSetting_5;
        settingArray6[3 & 5] = this.stringSetting_7;
        this.nullSetting_4.addSubSettings(settingArray6);
        Setting[] settingArray7 = new Setting[2];
        settingArray7[2 & 5] = this.stringSetting_8;
        settingArray7[4 ^ 5] = this.stringSetting;
        this.nullSetting_1.addSubSettings(settingArray7);
        Setting[] settingArray8 = new Setting[5];
        settingArray8[3 >> 2] = this.enumSetting;
        settingArray8[5 >> 2] = this.numberSetting;
        settingArray8[2] = this.booleanSetting;
        settingArray8[3] = this.nullSetting_2;
        settingArray8[4] = this.nullSetting_3;
        this.registerSettings(settingArray8);
        this.doVoid_753();
    }

    private String calcString_702(String string) {
        String string2;
        block2: {
            Iterator<SettingUtil> iterator;
            long l = longValue_1 ^ 0x473EC5CA4FDDL;
            Setting[] settingArray = SettingUtil.getSettingArray_22();
            RichPresence richPresence = settingUtil;
            Iterator<SettingUtil> iterator2 = iterator = richPresence.list.iterator();
            while (iterator2.hasNext()) {
                SettingUtil settingUtil = iterator.next();
                string2 = string.replace(settingUtil.getString(), settingUtil.getString_6());
                if (settingArray != null) {
                    string = string2;
                    iterator2 = iterator;
                    continue;
                }
                break block2;
            }
            string2 = string;
        }
        return string2;
    }

    @Override
    public void onEnable() {
        long l = longValue_1 ^ 0x3036C04EE4BBL;
        RichPresence richPresence = this;
        try {
            richPresence.longValue = System.currentTimeMillis();
            CONST_2742.connect(new DiscordBuild[3 >> 2]);
            return;
        }
        catch (Throwable throwable) {
            RichPresence richPresence2 = richPresence;
            richPresence2.toggle();
            long cfr_ignored_0 = 0x4D90477431D6EF92L ^ l;
            Object[] objectArray = new Object[4 ^ 5];
            objectArray[3 ^ 3] = throwable;
            richPresence2.getLogger().error("Failed to connect to Discord Rich Presence", objectArray);
            long cfr_ignored_1 = 0x3D1DA5FC287E2359L ^ l;
            JsonConfigurationUtil.jsonConfigurationUtil.getCopyOnWriteArrayListManager().send(NotificationType.ERROR, "Discord Rich Presence failed to connect");
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private /* synthetic */ void lambda$onUpdate$2() {
        block32: {
            block31: {
                block30: {
                    block28: {
                        block29: {
                            block26: {
                                block27: {
                                    block25: {
                                        block23: {
                                            block24: {
                                                block20: {
                                                    block18: {
                                                        block21: {
                                                            block19: {
                                                                var1_2 = RichPresence.longValue_1 ^ 100532704582751L;
                                                                var3_3 = SettingUtil.getSettingArray_22();
                                                                var4_4 = this;
                                                                var7_5 = Globals.Minecraft;
                                                                if (var7_5.level == null) {
                                                                    v0 = var4_4;
                                                                    v0.intValue_2 = -1;
                                                                    v0.intValue_1 = -1;
                                                                }
                                                                v1 = var4_4.intValue_1;
                                                                if (var3_3 == null) break block19;
                                                                if (v1 == -1) break block20;
                                                                v1 = (int)((Boolean)var4_4.booleanSetting.getValue()).booleanValue();
                                                            }
                                                            if (var3_3 == null) break block21;
                                                            if (v1 == 0) break block20;
                                                            v1 = (int)var4_4.timer.passed(TimeUnit.MINUTES.toMillis(1L));
                                                        }
                                                        if (v1 == 0) break block20;
                                                        this = ShortListHudElementUtil.getIntArray_23();
                                                        v2 = var4_4;
                                                        v3 = v2;
                                                        v4 /* !! */  = (Boolean)v2.booleanSetting_2.getValue();
                                                        if (var3_3 == null) break block18;
                                                        if (!v4 /* !! */ ) ** GOTO lbl37
                                                        v4 /* !! */  = this[3 & 5];
                                                    }
                                                    try {
                                                        block22: {
                                                            break block22;
lbl37:
                                                            // 1 sources

                                                            v4 /* !! */  = this[3 >> 2];
                                                        }
                                                        v3.intValue_2 = (int)v4 /* !! */ ;
                                                        v5 = var4_4;
                                                    }
                                                    catch (Throwable var0_1) {
                                                        273130657605775774L ^ var1_2;
                                                        v6 = new Object[5 >> 2];
                                                        v6[5 >> 3] = var0_1;
                                                        var4_4.getLogger().warn("Unable to update queue length", v6);
                                                        v5 = var4_4;
                                                    }
                                                    v5.timer.reset();
                                                }
                                                1202038783623753576L ^ var1_2;
                                                this = "large";
                                                v7 = var4_4;
                                                if (var3_3 == null) break block23;
                                                if (!((Mode27_2)v7.enumSetting.getValue()).equals((Object)Mode27_2.BASIC)) break block24;
                                                v8 = Globals.Minecraft;
                                                if (var3_3 == null) ** GOTO lbl80
                                                var10_6 = v8;
                                                if (var10_6.level == null) {
                                                    7131676351436887474L ^ var1_2;
                                                    var5_7 = "Main Menu";
                                                    2333483331534786999L ^ var1_2;
                                                    var6_8 = "https://rusherhack.org/";
                                                    v9 = var4_4;
                                                } else {
                                                    v8 = Globals.Minecraft;
lbl80:
                                                    // 2 sources

                                                    if (v8.method_1558() != null) {
                                                        1650170072743312581L ^ var1_2;
                                                        var5_7 = "Playing on a server";
                                                        if (((Boolean)var4_4.booleanSetting_1.getValue()).booleanValue()) {
                                                            4848615584583014003L ^ var1_2;
                                                            v10 = "On " + Globals.Minecraft.method_1558().ip;
                                                        } else {
                                                            v10 = "";
                                                        }
                                                        var6_8 = v10;
                                                        v9 = var4_4;
                                                    } else {
                                                        2418173816554272320L ^ var1_2;
                                                        var5_7 = "Playing Singleplayer";
                                                        3802403290837192245L ^ var1_2;
                                                        var6_8 = "https://rusherhack.org/";
                                                        v9 = var4_4;
                                                    }
                                                }
                                                break block25;
                                            }
                                            v7 = var4_4;
                                        }
                                        v9 = v7;
                                        var5_7 = v7.getString_2();
                                        var6_8 = v7.getString();
                                    }
                                    v11 = ((Boolean)v9.booleanSetting_3.getValue()).booleanValue();
                                    if (var3_3 == null) break block26;
                                    if (v11 == 0) break block27;
                                    v11 = (int)((String)var4_4.stringSetting_3.getValue()).isBlank();
                                    if (var3_3 == null) break block26;
                                    if (v11 == 0) {
                                        this = (String)var4_4.stringSetting_3.getValue();
                                    }
                                }
                                v12 = var4_4;
                                if (var3_3 == null) break block28;
                                v11 = v12.intValue_1;
                            }
                            if (v11 == -1) break block29;
                            v13 = var4_4;
                            v13.intValue = v13.intValue_2;
                            v13.intValue_3 = v13.intValue_1;
                            if (var3_3 != null) break block30;
                        }
                        v12 = var4_4;
                    }
                    v12.intValue_3 = 3 >> 1;
                    v12.intValue = v12.intValue_3;
                }
                7337093776062291992L ^ var1_2;
                v14 = var4_4;
                RichPresence.CONST_2751.setDetails(var5_7).setState(var6_8).setLargeImage((String)this, CipherUtil10.CONST_4198).setParty("kek", v14.intValue_3, v14.intValue, 3 & 4).setStartTimestamp(var4_4.longValue);
                v15 = RichPresence.CONST_2742;
                if (var3_3 == null) break block31;
                if (!v15.getStatus().equals(PipeStatus.CONNECTED)) break block32;
                v15 = RichPresence.CONST_2742;
            }
            v15.sendRichPresence(RichPresence.CONST_2751.build());
        }
    }

    @Subscribe
    private void setEventRusherHackUnload(EventRusherHack$Unload object) {
        long l = longValue_1 ^ 0x77B3FFB26BF0L;
        RichPresence richPresence = object2;
        Object object2 = object;
        object = richPresence;
        try {
            CONST_2742.close();
            return;
        }
        catch (Throwable throwable) {
            long cfr_ignored_0 = 0x1B24EB7B85987CC2L ^ l;
            Object[] objectArray = new Object[4 ^ 5];
            objectArray[3 >> 2] = throwable;
            ((Module)object).getLogger().error("Failed to close Discord Rich Presence pipe", objectArray);
            return;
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
                        RichPresence.longValue_1 = VectorUtil.calcUtil3_2(3116943694345461735L, -208582969730229429L, MethodHandles.lookup().lookupClass()).calcLong_10(247318258394296L);
                        var20 = RichPresence.longValue_1 ^ 132509738612329L;
                        RichPresence.listOfObject = new Object[189];
                        RichPresence.listOfString_2 = new String[189];
                        RichPresence.doVoid_754();
                        RichPresence.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[54];
                        var16_4 = 0;
                        var15_5 = "p'\u008d\u00af\u00adz\u00b0\u00a5\u00f7\u00efJI\u00fe\u00a7\u00a16\u0010\u00fc\u00e4\u00aa\u00b30\u00b1\u00a6\u001e\u00ed\u00cd\n\u000e\u0099b\u0094\u001e \u00a0\u00f4\u0001\u00cf\u00d6b\u00ac:bm\u00b2A\u0007\u009f\u00ef\u00de\u009bNb\u00a52\u0099:\u0086fW\u00ddn\u00e9i\u00d0\u00e8(\u0000F\u00cbb\u009c\u00a8Y1\u00ffq\u00d9$\u00a5\u008d\u00d6\u00f4\u00d7\u00e8n\u00c0\u001d\u00acU\u00e6\u00de\u001b\u00ac\u00ff\u009e\u00c7{\u00dd\u00d2\u001b\u00eb-\u0018E\u0088\u00b2 aNBPl\u00f0}\u00c2\u00a9\u001a\u00e7\u0083\u001bM\u00e2\u00e3\u0083\u0002h\u00b6_(\u00e3\u00af\u00fe\bf\u0090\u00b6\u0082^|(\u00e7\u00d1\u00e2\u00f2p\u00a8C\u00e3\u00b5\u001e\u00b6)GBT\u0091\u009dw\u00904W\u00b0s\u00dd,K\u008f\u00bch\u00d96\u00ee\u00dc\u00ff\u00c5\u00e2\u00ba\u009a8d0R\u00feFu\u00ed\u00c5\u0095\u00cb\u00d3:\u00f4\u000f\u008dx#\u009f6\u00e3)\u00bd\r67\u00b1\u00cf\u00c8\u00f5\u00d6#\u00a5\u0003\u008c\u00dc\u0017\u009e\u00a01\u00f0 4\u00b7A\u00f6\u009e\u00be\u00d1w\u0012\u0018\u00b5W\u0089\u00da78\u000e\u0097\u00bb^+\u0086\u00d5\u0085I\u0011\u00b5\u00dc*>t\u0011\u00ce\u00a9\u0010D\u00fd\u00e5id\u009b\u0019p\u0085\u00c8\u00952\u008e\u00c1\u0001\u00aa(9\u00cfE&_Bf\u00c6\u00f3\u00f0B\r@\u00c8\u001a\u0085&\u00daCQ\u00c2\u0016C\u00be\u00d2\u00d9\u00f5\u008fe\u0002\u001d\f\u00ad\u0095\u0094\u00dc\u00a4\u0085\u00ee\u00efH\u0085\f\u00d6\u00ef\u00a9t\u00c05\u0017w-\r+\u0096\u00c6\u00a3\u00b7\u001d\u00951\u0003\u008d\u008e5\u00b0\u0083\u00aa\"\u0082\u0084j\u00c0r\u00f6\u0014\u00f7\u001a\u00a4\u00b0\u00c9\u00ba\u009d\u00ce\u00ed\u001f\u00a3X\u00e8\u0014\u001c+\u00f5\u00d1sd\u00a5e06\u000b**C\u0005\u00b8\u00a9*6\u00c5_\u00df}(\u0095#\u00e02<\u0089\u00a9\u009c\\pO\u0097\u00c7\u00c2FM\u00e0\u008aG0\u00981?\u00a8fNN\u00ee\u0092g\\|\u00b1c\u00ffj\u0098\u00b01q\u0010\u00e8\u009f\u00905\u00f1\u00cdw\u0016rf*lE\u00a9Z+\u0010V\u00c1\u009d!\u00a4\u008b,\u00b6|\u00cfM\u0015\u00b5\u00cdg\u00bc\u0018\u00db\u00e0\u0086?\u00fb\u00bf\u00f6N\u001a\u001f8\n\u0084\u009fQ\u001a\u00f96\u00bcHW>,)\u0010\u009e\fu\u0089\u00ab6-\u0012<\u00accB\u0095\u0017\u00bd\u00a4 \u0085L\u00a1\u0012=\u001a,\u0092e\u00f4\u00ee\u00f1\u00d8U\u0086\u0000\u00b7\u0011\u00c3\u0006\u00a9*\u00a8\u009e\u008c\u0019\u00f8W\u00b2c\u00a2\u0000\u0018\u00d6C\f\u0088;\u00cd\u0087\u0081rt\u00be\u00f9\u00ae\u00eb\u00d4[`k\u00d10\u00ecC5!\u0010\u00dd\u00d6\u0018\u00e1\u00ef\u00aa\u00d5={\u00f6\u00cdi\u00a0i0f \u00cf\u00c8\u00bb\u00de\u001f\u0014W8\u0088\u00f1\u0092-\u00df\u00f8\u0093K\u00ae\u00f8\u001c\u0081H\u00f2\u0010!\u00e9\u0013\u00ec7J!\u0006\u00bc \u00ee\u00ce0\u007fR\u00f2\r\u009e\r\u00bd\u00b3\u00e5g\\\u00c4\u00ac9\u00c6\u0017\u00cf\u00c5\u00a0\u00fb|\u00c6\u00b2r@\u0017\u00e6\u00fb\u00d6P\u0090\u00a6\u00c0\u00965\u0005\u000b\u000f\u00e9:\u00df\u00d9\u00aa\u0010Xm\n\u00129\u00a1\nR\u008e\u00d3\u000b\u00ee\u0091\u0096X?\u0017bW\u00a07\u0006z\u000b\u00d124\u000e\u00d0\u0086[\u00be\u0001\u0010\u00151\u00b1B;\u00012\u0084\u00c8[\u00ad\u008d6\u0095\u00dd\u00e2</U\u008c\u00a6*m\u00ff\u009a\u0005\u00ce>\u00dc\u008c\u00c6\u00f0\u0010h\u00ad\u00c2\u0085\u00c6\u001e\u001e\f\u00be9\f14\u00b6y\u00d5(\u00bcq_\u0011\u00a0\u00aa\u0013\u000b\u00f2\u0004\u00fexS(\u00dc\u00e8\u00a0\u00ad\u00b9\u0000\u0019\u00fd\u00cb{:\u0098r\u0012\u00123\u00b8#J\u00a3\u0006}\u0017\u00b2\u00e8k\u0010XR\u00ec\u00a6\u008a\u00de\u00e6\u0018E\u00f3*p\u00c3\u0017\u0087\u00b0\u0010\u009b\"\u00fa\u00edni\u0017\u009b`I\u0088\u0005\u00a4\u00bd\u00ef\u00180,I\u00f1\u00bd\u008d\u001d\u00ffI\u00de^o\u00deF\u00ef\u00a1&\u001b\u008bT\u0093\u00f6\u0014\u00d7\u009eU\u00bd\u00f6\u00ca\u00a4\u00e9\u000b\u000ev\u0089\u00bd\u00daz9\u00dc\u00b0\u0085:\u00c6\u0096\u00b1\u0095\u00fe!\u0010\u0017\u00c9M\u00b7\u00e5\u00d7r\u00e6\u009dYL[PBW\u0012\u0010E\u00f9j~\u0019\u0088\u00f7\u00f7\u00ac\u0014\u0082$\u0011\u00b0)M(\u00b0\u009a`\u00f7\u00c4\u000b\t\u00f0\u00d7VV\u00e2\u0084\u0093L\u00e0u\u00c5M\u00a7\u00e6\u00c2z\u0093\u0011\u00b2\u000bd\b\u0012\u00fd\u00fc\u00f2\u00ee8\u0007H\u00f7\u00a4n(\u00c47\u0017\u0010\u00e8`5X\u00e5\u00f6A\f\u00bcu\u00dd\u0013\u0016\u00b0\u00e4\u00938\u00d0\u0003(4X\u00b1\u0084\u00eb\u00ea1\u00b9\u0094a}*vp\u00cb\u0080P\u009a\u00b7\u00ce\u008bVM\u00c9)\u0099\u001ck\u00eb\u00e8uF?~\u00eb\u0018{\u0094\u0018\u00c7\u0015.D&PGb\u00f4T\u00b9\u00031\u00dfL\u008f\u00ca;\u00b3\u007fZi\u00dac\u00ce\u00c8\u000f\u00ed\u00ca0A\u00eb\u00e1dM]\u008f\u0085jr\u0085]\u000f\u00ba\u00af5-k\u0089\u0019\u00fe\u00a2'\u0004r\u0007Q\u00ee OQXaf1\u0082\u00bc\u00a0Ak\u0088\u00e8t\u00e0\u009dy\u00e7\f?\u00f58P\u0001oX'A=\u0089\u00ab\u008f Yu\u00e1\u00dc\u00d6\u00f3\u0094%\u00b7\u00a209Q\u001f\u008d\u00fc\u0016\u00f7\u00da8\r\u00eaL\"\u00ac\u00f0\u00c3\u00ec\u00e5\u00af\u0087\u0018\u00104\u00bb\u00c1\u00f1\u00dd\u00c6-\u00ae\u00b2\u009fg%8\f\u001e\u00f30\u00ca\n\u00a4ry\u00e8\u0095\u0092\u00fc4\u00b8\u00de\u00da\u00e0S\u00fa\u00d3\u00f0L\u00dbx\u00af\u00f4e\u00b0fE\u0011\u00f9\u0084\nq\u00e9\u00c3\u00fb}\u00b7>\u0006\u0002\u008a\u00d3t\u00d8<\u0083\u00fb!H<f\u001a\u00bb\u00b0\u001cGlzH\u0004\u0081m\u0091A\u0002\u00c9-\u00b0\u008b\u0085\u00f8\u0096:g\u00ffp~\u00f1*\u0091\u0011\u00e1\u00e9\u00bf:\u0011\u00b6\u00adY\u0098\u00bc\u00f0\u00b4\u00a7bm*EAMc\f\u0003\u00f1\u009b\u00a8F\u00e2\u00ee4D\u00ae\u00a9'\u0092\u00830\u00bd\u00d9n[ \u008c-+\u00d4<\u00fa\u0013\u00e3,\u008ar\u00a1Q\u00a4\u009d\u00fb\u00a2\u00ecT!\u00b8\u00c5O\u00b7`\u00dc\u00dc+\u0000+ \u000b(\u00ae\u001f\u001b\u00fe4R\u00ff\u00c5(#3}\u00dc\u00a6Q.\u00b7\u0092e\u0081u\u00a6\u009a\u0096L\u00ae\u00ddqI\u009f\u0086\u00e0\u00dd\u008c\u0094y\"\u00c6A, \u00e4\u0001\u0004\u00e9\u00aa\u00b9\r\u00d9N\u00dc=8f\u00813\u0088\u00eaB\u0010z\u00f9_\u00a9eEJ=\u00a9\u0010\u001c\u0090\u00a5\u0018Bn\u00b5&\u00a4H=\u0011\u00a4\u00cc\u00a4\u00b3i\u00fe6\u00ed\u0006\u00fb\u001d\u00b8\u0002\u00cc\u00ae\u00df\u0010h\u0098\u00a6\u009a\u00b3\u00a9\u00f8If>_x\u00f5\u00e4\u00c5\u00b9\u0010jN\u00a5\u009e<\u00de66\u00f6E=6\u00ac\u001c\u00ee\u00b8 n\u00cf1\u0093\u00d5\u00ec\u008e2#s\u0089\u000e\u00ce!XV\u0002\t\u00bf\u0092\u00bf\u009a\u00aa%N\u00adT\u00df\u00e9E_& \u00a6\u00b1\u00dc\u00e7\u00cfJ\u0003\u0090\u0006\u00cb\u0089\u0082\u0095\u00f0\u0094\u0092\u00137!\u00d0\u00df\u00da's\u00c5\u00f4re\u0099\u008dg\u0004 \u00c3[\u00a9\u00de\u00d3\u00a4Kw\b\u00a0|\u009d\u0096\u00f4\u00fc\u00df`\u0006\u0005\u00c3\u00a9\u00fc\u0092\u00a0\u00fb\u00bd\u001f\u00a2\u00a8\u00be\u0085\u00c6\u0010\u00c7\u00d3\u0013\u00e1\u00dc\u00f2\u00eb\u00a2t?G%E6\u00f5\u0017 \u00ca\u0083g\u00f73\u00e2\u00a8\u0091d\u0099&.\u00a3T=\u00ebJ,@\u0082@g#SJ\u0012k\u00d1\u00a6\u0080\u00b3\t0\u00e1a\u00dd\u00d8\u001d\u0017\u00ed\u0012c\u00e2\u008215\u0013\u0001\u00e3\u00d2\u0012\u00d3\u00a0Y\u00e52])q%?\u00b8\u00a7\u007fEp\u0093\u00fc\u00c789\u00f8x\u00de\u0014\u0091\u00af4\u00fe\u0092\u0006 t\u00c22{\u00ee\u00f8T \u00d4\u009fM\u0018fD\u00f6\u009b\u00e5\u00e52\u00c4)\u00ae\u000f\u00d0\u00166\u00ca\u00ed\u00b5\u00b0\u00b5\u00eb\u00181\u00e2\u00f7~bV\u0096\u00ff4\u00c7\u00a5\u00859:\u00ebY4\u001d\u0018\u001ft.)\u00be\u0010\u00b7R\u00e4o\u001d\u0001\u0093\u00a1\u0007\u00f1\u00ae\u00fd\u00f7\u00dc\u00a01";
                        var17_6 = "p'\u008d\u00af\u00adz\u00b0\u00a5\u00f7\u00efJI\u00fe\u00a7\u00a16\u0010\u00fc\u00e4\u00aa\u00b30\u00b1\u00a6\u001e\u00ed\u00cd\n\u000e\u0099b\u0094\u001e \u00a0\u00f4\u0001\u00cf\u00d6b\u00ac:bm\u00b2A\u0007\u009f\u00ef\u00de\u009bNb\u00a52\u0099:\u0086fW\u00ddn\u00e9i\u00d0\u00e8(\u0000F\u00cbb\u009c\u00a8Y1\u00ffq\u00d9$\u00a5\u008d\u00d6\u00f4\u00d7\u00e8n\u00c0\u001d\u00acU\u00e6\u00de\u001b\u00ac\u00ff\u009e\u00c7{\u00dd\u00d2\u001b\u00eb-\u0018E\u0088\u00b2 aNBPl\u00f0}\u00c2\u00a9\u001a\u00e7\u0083\u001bM\u00e2\u00e3\u0083\u0002h\u00b6_(\u00e3\u00af\u00fe\bf\u0090\u00b6\u0082^|(\u00e7\u00d1\u00e2\u00f2p\u00a8C\u00e3\u00b5\u001e\u00b6)GBT\u0091\u009dw\u00904W\u00b0s\u00dd,K\u008f\u00bch\u00d96\u00ee\u00dc\u00ff\u00c5\u00e2\u00ba\u009a8d0R\u00feFu\u00ed\u00c5\u0095\u00cb\u00d3:\u00f4\u000f\u008dx#\u009f6\u00e3)\u00bd\r67\u00b1\u00cf\u00c8\u00f5\u00d6#\u00a5\u0003\u008c\u00dc\u0017\u009e\u00a01\u00f0 4\u00b7A\u00f6\u009e\u00be\u00d1w\u0012\u0018\u00b5W\u0089\u00da78\u000e\u0097\u00bb^+\u0086\u00d5\u0085I\u0011\u00b5\u00dc*>t\u0011\u00ce\u00a9\u0010D\u00fd\u00e5id\u009b\u0019p\u0085\u00c8\u00952\u008e\u00c1\u0001\u00aa(9\u00cfE&_Bf\u00c6\u00f3\u00f0B\r@\u00c8\u001a\u0085&\u00daCQ\u00c2\u0016C\u00be\u00d2\u00d9\u00f5\u008fe\u0002\u001d\f\u00ad\u0095\u0094\u00dc\u00a4\u0085\u00ee\u00efH\u0085\f\u00d6\u00ef\u00a9t\u00c05\u0017w-\r+\u0096\u00c6\u00a3\u00b7\u001d\u00951\u0003\u008d\u008e5\u00b0\u0083\u00aa\"\u0082\u0084j\u00c0r\u00f6\u0014\u00f7\u001a\u00a4\u00b0\u00c9\u00ba\u009d\u00ce\u00ed\u001f\u00a3X\u00e8\u0014\u001c+\u00f5\u00d1sd\u00a5e06\u000b**C\u0005\u00b8\u00a9*6\u00c5_\u00df}(\u0095#\u00e02<\u0089\u00a9\u009c\\pO\u0097\u00c7\u00c2FM\u00e0\u008aG0\u00981?\u00a8fNN\u00ee\u0092g\\|\u00b1c\u00ffj\u0098\u00b01q\u0010\u00e8\u009f\u00905\u00f1\u00cdw\u0016rf*lE\u00a9Z+\u0010V\u00c1\u009d!\u00a4\u008b,\u00b6|\u00cfM\u0015\u00b5\u00cdg\u00bc\u0018\u00db\u00e0\u0086?\u00fb\u00bf\u00f6N\u001a\u001f8\n\u0084\u009fQ\u001a\u00f96\u00bcHW>,)\u0010\u009e\fu\u0089\u00ab6-\u0012<\u00accB\u0095\u0017\u00bd\u00a4 \u0085L\u00a1\u0012=\u001a,\u0092e\u00f4\u00ee\u00f1\u00d8U\u0086\u0000\u00b7\u0011\u00c3\u0006\u00a9*\u00a8\u009e\u008c\u0019\u00f8W\u00b2c\u00a2\u0000\u0018\u00d6C\f\u0088;\u00cd\u0087\u0081rt\u00be\u00f9\u00ae\u00eb\u00d4[`k\u00d10\u00ecC5!\u0010\u00dd\u00d6\u0018\u00e1\u00ef\u00aa\u00d5={\u00f6\u00cdi\u00a0i0f \u00cf\u00c8\u00bb\u00de\u001f\u0014W8\u0088\u00f1\u0092-\u00df\u00f8\u0093K\u00ae\u00f8\u001c\u0081H\u00f2\u0010!\u00e9\u0013\u00ec7J!\u0006\u00bc \u00ee\u00ce0\u007fR\u00f2\r\u009e\r\u00bd\u00b3\u00e5g\\\u00c4\u00ac9\u00c6\u0017\u00cf\u00c5\u00a0\u00fb|\u00c6\u00b2r@\u0017\u00e6\u00fb\u00d6P\u0090\u00a6\u00c0\u00965\u0005\u000b\u000f\u00e9:\u00df\u00d9\u00aa\u0010Xm\n\u00129\u00a1\nR\u008e\u00d3\u000b\u00ee\u0091\u0096X?\u0017bW\u00a07\u0006z\u000b\u00d124\u000e\u00d0\u0086[\u00be\u0001\u0010\u00151\u00b1B;\u00012\u0084\u00c8[\u00ad\u008d6\u0095\u00dd\u00e2</U\u008c\u00a6*m\u00ff\u009a\u0005\u00ce>\u00dc\u008c\u00c6\u00f0\u0010h\u00ad\u00c2\u0085\u00c6\u001e\u001e\f\u00be9\f14\u00b6y\u00d5(\u00bcq_\u0011\u00a0\u00aa\u0013\u000b\u00f2\u0004\u00fexS(\u00dc\u00e8\u00a0\u00ad\u00b9\u0000\u0019\u00fd\u00cb{:\u0098r\u0012\u00123\u00b8#J\u00a3\u0006}\u0017\u00b2\u00e8k\u0010XR\u00ec\u00a6\u008a\u00de\u00e6\u0018E\u00f3*p\u00c3\u0017\u0087\u00b0\u0010\u009b\"\u00fa\u00edni\u0017\u009b`I\u0088\u0005\u00a4\u00bd\u00ef\u00180,I\u00f1\u00bd\u008d\u001d\u00ffI\u00de^o\u00deF\u00ef\u00a1&\u001b\u008bT\u0093\u00f6\u0014\u00d7\u009eU\u00bd\u00f6\u00ca\u00a4\u00e9\u000b\u000ev\u0089\u00bd\u00daz9\u00dc\u00b0\u0085:\u00c6\u0096\u00b1\u0095\u00fe!\u0010\u0017\u00c9M\u00b7\u00e5\u00d7r\u00e6\u009dYL[PBW\u0012\u0010E\u00f9j~\u0019\u0088\u00f7\u00f7\u00ac\u0014\u0082$\u0011\u00b0)M(\u00b0\u009a`\u00f7\u00c4\u000b\t\u00f0\u00d7VV\u00e2\u0084\u0093L\u00e0u\u00c5M\u00a7\u00e6\u00c2z\u0093\u0011\u00b2\u000bd\b\u0012\u00fd\u00fc\u00f2\u00ee8\u0007H\u00f7\u00a4n(\u00c47\u0017\u0010\u00e8`5X\u00e5\u00f6A\f\u00bcu\u00dd\u0013\u0016\u00b0\u00e4\u00938\u00d0\u0003(4X\u00b1\u0084\u00eb\u00ea1\u00b9\u0094a}*vp\u00cb\u0080P\u009a\u00b7\u00ce\u008bVM\u00c9)\u0099\u001ck\u00eb\u00e8uF?~\u00eb\u0018{\u0094\u0018\u00c7\u0015.D&PGb\u00f4T\u00b9\u00031\u00dfL\u008f\u00ca;\u00b3\u007fZi\u00dac\u00ce\u00c8\u000f\u00ed\u00ca0A\u00eb\u00e1dM]\u008f\u0085jr\u0085]\u000f\u00ba\u00af5-k\u0089\u0019\u00fe\u00a2'\u0004r\u0007Q\u00ee OQXaf1\u0082\u00bc\u00a0Ak\u0088\u00e8t\u00e0\u009dy\u00e7\f?\u00f58P\u0001oX'A=\u0089\u00ab\u008f Yu\u00e1\u00dc\u00d6\u00f3\u0094%\u00b7\u00a209Q\u001f\u008d\u00fc\u0016\u00f7\u00da8\r\u00eaL\"\u00ac\u00f0\u00c3\u00ec\u00e5\u00af\u0087\u0018\u00104\u00bb\u00c1\u00f1\u00dd\u00c6-\u00ae\u00b2\u009fg%8\f\u001e\u00f30\u00ca\n\u00a4ry\u00e8\u0095\u0092\u00fc4\u00b8\u00de\u00da\u00e0S\u00fa\u00d3\u00f0L\u00dbx\u00af\u00f4e\u00b0fE\u0011\u00f9\u0084\nq\u00e9\u00c3\u00fb}\u00b7>\u0006\u0002\u008a\u00d3t\u00d8<\u0083\u00fb!H<f\u001a\u00bb\u00b0\u001cGlzH\u0004\u0081m\u0091A\u0002\u00c9-\u00b0\u008b\u0085\u00f8\u0096:g\u00ffp~\u00f1*\u0091\u0011\u00e1\u00e9\u00bf:\u0011\u00b6\u00adY\u0098\u00bc\u00f0\u00b4\u00a7bm*EAMc\f\u0003\u00f1\u009b\u00a8F\u00e2\u00ee4D\u00ae\u00a9'\u0092\u00830\u00bd\u00d9n[ \u008c-+\u00d4<\u00fa\u0013\u00e3,\u008ar\u00a1Q\u00a4\u009d\u00fb\u00a2\u00ecT!\u00b8\u00c5O\u00b7`\u00dc\u00dc+\u0000+ \u000b(\u00ae\u001f\u001b\u00fe4R\u00ff\u00c5(#3}\u00dc\u00a6Q.\u00b7\u0092e\u0081u\u00a6\u009a\u0096L\u00ae\u00ddqI\u009f\u0086\u00e0\u00dd\u008c\u0094y\"\u00c6A, \u00e4\u0001\u0004\u00e9\u00aa\u00b9\r\u00d9N\u00dc=8f\u00813\u0088\u00eaB\u0010z\u00f9_\u00a9eEJ=\u00a9\u0010\u001c\u0090\u00a5\u0018Bn\u00b5&\u00a4H=\u0011\u00a4\u00cc\u00a4\u00b3i\u00fe6\u00ed\u0006\u00fb\u001d\u00b8\u0002\u00cc\u00ae\u00df\u0010h\u0098\u00a6\u009a\u00b3\u00a9\u00f8If>_x\u00f5\u00e4\u00c5\u00b9\u0010jN\u00a5\u009e<\u00de66\u00f6E=6\u00ac\u001c\u00ee\u00b8 n\u00cf1\u0093\u00d5\u00ec\u008e2#s\u0089\u000e\u00ce!XV\u0002\t\u00bf\u0092\u00bf\u009a\u00aa%N\u00adT\u00df\u00e9E_& \u00a6\u00b1\u00dc\u00e7\u00cfJ\u0003\u0090\u0006\u00cb\u0089\u0082\u0095\u00f0\u0094\u0092\u00137!\u00d0\u00df\u00da's\u00c5\u00f4re\u0099\u008dg\u0004 \u00c3[\u00a9\u00de\u00d3\u00a4Kw\b\u00a0|\u009d\u0096\u00f4\u00fc\u00df`\u0006\u0005\u00c3\u00a9\u00fc\u0092\u00a0\u00fb\u00bd\u001f\u00a2\u00a8\u00be\u0085\u00c6\u0010\u00c7\u00d3\u0013\u00e1\u00dc\u00f2\u00eb\u00a2t?G%E6\u00f5\u0017 \u00ca\u0083g\u00f73\u00e2\u00a8\u0091d\u0099&.\u00a3T=\u00ebJ,@\u0082@g#SJ\u0012k\u00d1\u00a6\u0080\u00b3\t0\u00e1a\u00dd\u00d8\u001d\u0017\u00ed\u0012c\u00e2\u008215\u0013\u0001\u00e3\u00d2\u0012\u00d3\u00a0Y\u00e52])q%?\u00b8\u00a7\u007fEp\u0093\u00fc\u00c789\u00f8x\u00de\u0014\u0091\u00af4\u00fe\u0092\u0006 t\u00c22{\u00ee\u00f8T \u00d4\u009fM\u0018fD\u00f6\u009b\u00e5\u00e52\u00c4)\u00ae\u000f\u00d0\u00166\u00ca\u00ed\u00b5\u00b0\u00b5\u00eb\u00181\u00e2\u00f7~bV\u0096\u00ff4\u00c7\u00a5\u00859:\u00ebY4\u001d\u0018\u001ft.)\u00be\u0010\u00b7R\u00e4o\u001d\u0001\u0093\u00a1\u0007\u00f1\u00ae\u00fd\u00f7\u00dc\u00a01".length();
                        var14_7 = 16;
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
                            var18_3[var16_4++] = RichPresence.calcString_703(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0087\u00c5\u00b5\u00df\u009a\u00a1\u00dd\t_^b\u008b\u009e\u0092tl}\u0011\u00c3h\u00a2\u00bd\u00ef\u00d6\u00c0}\u0084\bw\u00d1\b^\u00f1~\u00adI?\u00f5oj w\u00f2\u00b2\u00e5\u0002n\u00c3\u008f\u00ea\u00dfz\u00a7\u00c6\u0001\u00ce\u00db\u001c~\u008fi<[\u00f13Pu*\u00ec\u00ad\u008b\u00dfz";
                            var17_6 = "\u0087\u00c5\u00b5\u00df\u009a\u00a1\u00dd\t_^b\u008b\u009e\u0092tl}\u0011\u00c3h\u00a2\u00bd\u00ef\u00d6\u00c0}\u0084\bw\u00d1\b^\u00f1~\u00adI?\u00f5oj w\u00f2\u00b2\u00e5\u0002n\u00c3\u008f\u00ea\u00dfz\u00a7\u00c6\u0001\u00ce\u00db\u001c~\u008fi<[\u00f13Pu*\u00ec\u00ad\u008b\u00dfz".length();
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
                            var18_3[var16_4++] = RichPresence.calcString_703(var19_9).intern();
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
                RichPresence.listOfString = var18_3;
                RichPresence.listOfString_1 = new String[54];
                3881866362212976620L ^ var20;
                RichPresence.CONST_2748 = "640331600118153232";
                RichPresence.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "#j\u00ee\u00a3_\u0080\u00f4\u00d3\u0018p|\u0099\u00aa;\u00d5L\"\u00e5*\u00cez\u000f\u0081C";
                var5_15 = "#j\u00ee\u00a3_\u0080\u00f4\u00d3\u0018p|\u0099\u00aa;\u00d5L\"\u00e5*\u00cez\u000f\u0081C".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl80:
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
        RichPresence.listOfLong = var6_12;
        RichPresence.listOfLong_1 = new Long[3];
        8964665064396299921L ^ var20;
        RichPresence.CONST_2742 = new IPCClient(Long.parseLong("640331600118153232"));
        RichPresence.CONST_2751 = new RichPresence.Builder();
        var22_20 = new JsonArray();
        var23_21 = new JsonObject();
        525049573502460450L ^ var20;
        v11 = var23_21;
        1659156667529833024L ^ var20;
        3292673008966349608L ^ var20;
        v11.addProperty("label", "RusherHack");
        3802439202229167107L ^ var20;
        v11.addProperty(PlayerMessage.calcString_112("4\u001a-"), "https://rusherhack.org/");
        var22_20.add((JsonElement)v11);
        RichPresence.CONST_2751.setButtons(var22_20);
        RichPresence.CONST_2742.setListener((IPCListener)new CipherUtil41());
        RichPresence.listOfString[0] = "}YZ\u0083W}\u00e3\u00c2";
        RichPresence.listOfString[1] = "J7\u00d6a\u007f]B\u0099";
        RichPresence.listOfString[2] = "\u00d7<:\u00c1\u00ddT,\u00fe.\u00a8\u00c0\u00a4b\u00ecb\u00af";
        RichPresence.listOfString[7] = "T%F5n\u00ceG@m<\u00d1\u00dd\u00ea\"_\t";
        RichPresence.listOfString[12] = "HS\u00ed\u00f7\u00b1\u00ce\u00c6w";
        RichPresence.listOfString[13] = "zR\u00fcb\u009e'z^";
        RichPresence.listOfString[27] = "\u009f@\u00e3\u00cc\u00c5\u00c5N1";
        RichPresence.listOfString[28] = "9\u00ab\u00e6\u00a6\u00d5'\u00d37";
        RichPresence.listOfString[43] = "\u0088\u00f3@B\u00f7\u00cd\u0098\u00f2\u00fc\u0096RI|P\u00d3z";
        RichPresence.listOfString[49] = "\u00bf\u00a3\u00ba\u00c6m$3\u00c2N\u0099G$\u008e\u00e39\u00d7";
        RichPresence.listOfString_2[2] = "java/lang/Boolean";
        RichPresence.listOfString_2[15] = "java/lang/Integer";
        RichPresence.listOfString_2[22] = "java/lang/Long";
        RichPresence.listOfString_2[27] = "java/lang/Void";
        RichPresence.listOfString_2[31] = "java/lang/Double";
    }

    @Override
    public void onDisable() {
        RichPresence richPresence;
        long l = longValue_1 ^ 0x1F9A3E6DE19AL;
        RichPresence richPresence2 = this;
        try {
            CONST_2742.close();
            richPresence = richPresence2;
        }
        catch (Throwable throwable) {
            long cfr_ignored_0 = 0x582AEBB6F11AD462L ^ l;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[5 >> 3] = throwable;
            richPresence2.getLogger().error("Failed to close Discord Rich Presence pipe", objectArray);
            richPresence = richPresence2;
        }
        richPresence.intValue_1 = -1;
    }

    private void doVoid_753() {
        long l = longValue_1 ^ 0xB8DB888DAC4L;
        RichPresence richPresence = this;
        richPresence.list.add(richPresence.settingUtil_6);
        RichPresence richPresence2 = this;
        richPresence2.list.add(richPresence2.settingUtil);
        RichPresence richPresence3 = this;
        richPresence3.list.add(richPresence3.settingUtil_7);
        RichPresence richPresence4 = this;
        richPresence4.list.add(richPresence4.settingUtil_4);
        RichPresence richPresence5 = this;
        richPresence5.list.add(richPresence5.settingUtil_3);
        RichPresence richPresence6 = this;
        richPresence6.list.add(richPresence6.settingUtil_1);
        RichPresence richPresence7 = this;
        richPresence7.list.add(richPresence7.settingUtil_5);
        RichPresence richPresence8 = this;
        richPresence8.list.add(richPresence8.settingUtil_2);
    }

    private String getString() {
        Minecraft class_3102;
        Setting[] settingArray;
        long l;
        block9: {
            String string;
            block10: {
                boolean bl;
                block8: {
                    l = longValue_1 ^ 0x58C17E6BAECDL;
                    settingArray = SettingUtil.getSettingArray_22();
                    bl = (Boolean)this.booleanSetting_3.getValue();
                    if (settingArray == null) break block8;
                    if (!bl) break block9;
                    string = (String)this.stringSetting_4.getValue();
                    if (settingArray == null) break block10;
                    bl = string.isEmpty();
                }
                if (bl) break block9;
                RichPresence richPresence = this;
                string = richPresence.calcString_702((String)richPresence.stringSetting_4.getValue());
            }
            return string;
        }
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        if (settingArray != null) {
            Minecraft SaveAllCommand = MonsterRoomFeature;
            if (SaveAllCommand.level == null) {
                RichPresence richPresence = this;
                return richPresence.calcString_702((String)richPresence.stringSetting_6.getValue());
            }
            MonsterRoomFeature = class_3102 = Globals.Minecraft;
        }
        if (class_3102.player != null) {
            RichPresence richPresence = this;
            if (settingArray != null) {
                if (richPresence.intValue_1 != -1) {
                    RichPresence richPresence2 = this;
                    return richPresence2.calcString_702((String)richPresence2.stringSetting_7.getValue());
                }
                richPresence = this;
            }
            return richPresence.calcString_702((String)richPresence.stringSetting.getValue());
        }
        long cfr_ignored_0 = 0x6A263F5D4D65E2E9L ^ l;
        return "null state";
    }

    private String getString_2() {
        Minecraft class_3102;
        Setting[] settingArray;
        long l;
        block9: {
            String string;
            block10: {
                boolean bl;
                block8: {
                    l = longValue_1 ^ 0x271B8524448FL;
                    settingArray = SettingUtil.getSettingArray_22();
                    bl = (Boolean)this.booleanSetting_3.getValue();
                    if (settingArray == null) break block8;
                    if (!bl) break block9;
                    string = (String)this.stringSetting_1.getValue();
                    if (settingArray == null) break block10;
                    bl = string.isEmpty();
                }
                if (bl) break block9;
                RichPresence richPresence = this;
                string = richPresence.calcString_702((String)richPresence.stringSetting_1.getValue());
            }
            return string;
        }
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        if (settingArray != null) {
            Minecraft SaveAllCommand = MonsterRoomFeature;
            if (SaveAllCommand.level == null) {
                RichPresence richPresence = this;
                return richPresence.calcString_702((String)richPresence.stringSetting_2.getValue());
            }
            MonsterRoomFeature = class_3102 = Globals.Minecraft;
        }
        if (class_3102.player != null) {
            RichPresence richPresence = this;
            if (settingArray != null) {
                if (richPresence.intValue_1 != -1) {
                    RichPresence richPresence2 = this;
                    return richPresence2.calcString_702((String)richPresence2.stringSetting_5.getValue());
                }
                richPresence = this;
            }
            return richPresence.calcString_702((String)richPresence.stringSetting_8.getValue());
        }
        long cfr_ignored_0 = 0x2B17C566799F47BCL ^ l;
        return "null state";
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block12: {
            Object object;
            Object object2;
            long l;
            block13: {
                boolean bl;
                block10: {
                    Setting[] settingArray;
                    block11: {
                        l = longValue_1 ^ 0x779A6F9CBA90L;
                        settingArray = SettingUtil.getSettingArray_22();
                        Packet<?> class_25962 = object2;
                        if (!((Boolean)class_25962.booleanSetting.getValue()).booleanValue()) {
                            return;
                        }
                        object2 = eventPacket$Receive.getPacket();
                        bl = object2 instanceof ClientboundSetSubtitleTextPacket;
                        if (settingArray == null) break block10;
                        if (!bl) break block11;
                        object2 = ChatUtils.stripFormatting(((ClientboundSetSubtitleTextPacket)object2).text().getString());
                        long cfr_ignored_0 = 0x117C3C733B6DC015L ^ l;
                        if (((String)object2).startsWith("position in queue: ")) {
                            try {
                                long cfr_ignored_1 = 0x2D4E0DB32E4518B4L ^ l;
                                class_25962.intValue_1 = Integer.parseInt(((String)object2).replaceAll("[^0-9]", ""));
                                return;
                            }
                            catch (Throwable throwable) {
                                class_25962.intValue_1 = -1;
                                return;
                            }
                        }
                        break block12;
                    }
                    object2 = eventPacket$Receive.getPacket();
                    object = object2;
                    if (settingArray == null) break block13;
                    bl = object instanceof ClientboundSystemChatPacket;
                }
                if (!bl) break block12;
                object = object2;
            }
            eventPacket$Receive = (ClientboundSystemChatPacket)object;
            if (Dimension.END.isLoaded()) {
                object2 = ChatUtils.stripFormatting(eventPacket$Receive.content().getString().toLowerCase());
                long cfr_ignored_2 = 0x747F6E279180B716L ^ l;
                if (!((String)object2).contains("position in queue: ")) {
                    class_25962.intValue_1 = -1;
                    return;
                }
            } else {
                class_25962.intValue_1 = -1;
            }
        }
    }

    @Subscribe(stage=Stage.PRE)
    private void setEventUpdate(EventUpdate object) {
        long l = longValue_1 ^ 0x46983789E816L;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        RichPresence richPresence = object2;
        Object object2 = object;
        Object object3 = object = richPresence;
        if (settingArray != null) {
            if (!((RichPresence)object3).timer_1.passed(((Long)((RichPresence)object3).numberSetting.getValue()).longValue())) {
                return;
            }
            CipherUtil2.CONST_4143.execute(((RichPresence)object)::lambda$onUpdate$2);
            object3 = object;
        }
        ((RichPresence)object3).timer_1.reset();
    }

    private static Throwable calcThrowable_29(Throwable throwable) {
        return throwable;
    }

    private static String calcString_703(byte[] byArray) {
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

    private static String calcString_704(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7719;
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
            RichPresence.listOfString_1[n2] = RichPresence.calcString_703(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_915(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RichPresence.calcString_704(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1036(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_34(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7BA7;
        if (listOfLong_1[n2] == null) {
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
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            RichPresence.listOfLong_1[n2] = l4;
        }
        return listOfLong_1[n2];
    }

    private static long calcLong_35(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = RichPresence.calcLong_34(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_1037(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_914(long l, long l2) {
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
            case 0 -> 44;
            case 1 -> 16;
            case 2 -> 5;
            case 3 -> 13;
            case 4 -> 31;
            case 5 -> 45;
            case 6 -> 4;
            case 7 -> 48;
            case 8 -> 25;
            case 9 -> 63;
            case 10 -> 24;
            case 11 -> 1;
            case 12 -> 30;
            case 13 -> 21;
            case 14 -> 46;
            case 15 -> 2;
            case 16 -> 17;
            case 17 -> 55;
            case 18 -> 28;
            case 19 -> 38;
            case 20 -> 56;
            case 21 -> 39;
            case 22 -> 59;
            case 23 -> 22;
            case 24 -> 54;
            case 25 -> 3;
            case 26 -> 49;
            case 27 -> 43;
            case 28 -> 8;
            case 29 -> 47;
            case 30 -> 26;
            case 31 -> 7;
            case 32 -> 27;
            case 33 -> 36;
            case 34 -> 35;
            case 35 -> 20;
            case 36 -> 41;
            case 37 -> 19;
            case 38 -> 23;
            case 39 -> 58;
            case 40 -> 6;
            case 41 -> 40;
            case 42 -> 11;
            case 43 -> 10;
            case 44 -> 61;
            case 45 -> 32;
            case 46 -> 42;
            case 47 -> 18;
            case 48 -> 29;
            case 49 -> 9;
            case 50 -> 62;
            case 51 -> 37;
            case 52 -> 34;
            case 53 -> 57;
            case 54 -> 12;
            case 55 -> 60;
            case 56 -> 50;
            case 57 -> 15;
            case 58 -> 52;
            case 59 -> 51;
            case 60 -> 33;
            case 61 -> 0;
            case 62 -> 14;
            default -> 53;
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
        RichPresence.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_754() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "B\u007f1<7A\\w+sU][j";
        objectArray[1] = "!TR_H'*[C\u0010))!PGJ";
        objectArray[2] = Boolean.TYPE;
        RichPresence.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "U\u0013QxeZI\tS$\u007fNY\n\u00185{F_\u000fBx~BJ\r\u0018\u032b";
        objectArray[4] = "8F\u001fJ7\f$\\\u001d\u0016-\u00184_V\u0007)\u00102Z\fJ,\u0014'XV\u023d";
        objectArray[5] = "r\u0019\u000emZ\u0012n\u0003\f1@\u0006~\u0000G D\u000ex\u0005\u001dmI\u0017tE\u001c7A\u000bnE\u0006!B\u0002~\u001f\u001aml\u000ep\u000e\u00070A\bs";
        objectArray[6] = "&op#\u001aL&og\u007f\u0016C<$ga\u0016V;U39D\u001c";
        objectArray[7] = "X#0\u0003W<X#'_[3Bh'A[&E\u0019v\u0018\fd";
        objectArray[8] = "D\u001fVm>\bX\u0005T1$\u001cH\u0006\u001f #\u000fNCB&8\tB\u0003Vm\u000e\u0012D\u0001T\"\".N\u0019E*\"\u001a";
        objectArray[9] = "\u0001Ij!\u0010x\u001dSh}\nl\rP#l\r\u007f\u000b\u0015~j\u0016y\u0007Uj!1h\u001aOda\u0005";
        objectArray[10] = "\u001fq4\u001b4b\u0014~%TIz\u0007y,\u001d";
        objectArray[11] = "'\u0007\u0014)|\u001e\u000e>\b3~B\u0014*\u001805S\u00139\u001euhU\b?\u00125|\u001e/.\u000f/r^\u001bp";
        objectArray[12] = "P#f>6wL9db,c\\:/s(kZ?u>%rV\u007ftd-nL\u007fnr.g\\%r>\u0014n^(db\tgL\"`w!";
        objectArray[13] = "\tOV)*\u0018\u0015UTu0\f\u0005V\u001fd4\u0004\u0003SE)9\u001d\u000f\u0013Tq=\u0003\u0012N\u001fi=\u0019\u0011RClv(\u0010X_s\b\f\u0005VTs";
        objectArray[14] = "\u000b0?H\u0011\u000f\u000b0(\u0014\u001d\u0000\u0011{(\n\u001d\u0015\u0016\nySEP";
        objectArray[15] = Integer.TYPE;
        RichPresence.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "Z8/0\u0000QQ7>\u007flR_5<0@";
        objectArray[17] = "\u001fjZR\u0012\\\u0014eK\u001d\u007fX\u0014y\u007fVME\u0010eOV";
        objectArray[18] = "A.\r\u0014]pJ!\u001c['tY \f\u0014\u0011pN";
        objectArray[19] = "\u001f\f04w|\u0014\u0003!{\u0010~\u0001\b!0+";
        objectArray[20] = "{p-\u0001UCgj/]OWwidLK_ql>\u0001FF},?[NZg,\tGFBAv#CT";
        objectArray[21] = "Y^\u0015[4<Y^\u0002\u000783C\u0015\u0002\u00198&DdTLif";
        objectArray[22] = Long.TYPE;
        RichPresence.listOfString_2[22] = "java/lang/Long";
        objectArray[23] = ";\u0016 m-?;\u001671!0!]7/!%&,grp";
        objectArray[24] = "@\u000456<B@\u0004\"j0MZO\"t0X]>w,c";
        objectArray[25] = ">\t9 0&:\u0014;}2i9\u000f'm559\u000f$mt\u000e\r%\u0017b3\"3\u0012";
        objectArray[26] = "apg\u0012r8emeOpwfvy_w+fvz_6<lkcHq<q1XU{1RmoO}7az";
        objectArray[27] = Void.TYPE;
        RichPresence.listOfString_2[27] = "java/lang/Void";
        objectArray[28] = "\u001f[\u000e\u0001$\u0007\u0003A\f]>\u0013\u0013BGL:\u001b\u0015G\u001d\u00017\u0002\u0019\u0007\u000fJ7\u0006\u0005[\f\u0001;\u001d\u0014\\\u0005Jx?\u001fM\u001cC3";
        objectArray[29] = "bJkQV&~Pi\rL2nS\"\u001cK!h\u0016`\u0010C4dVkQm\u001fb_k\u001aV";
        objectArray[30] = "ae:OL]}\u007f8\u0013VIm|s\u0002QZk9(\u0015WD}9\t\bSM|";
        objectArray[31] = Double.TYPE;
        RichPresence.listOfString_2[31] = "java/lang/Double";
        objectArray[32] = "Xzj $lXz}|(cB1}b(vE@(=q";
        objectArray[33] = "L\r>7RfP\u0017<kHr@\u0014wzOaFQ*|TgJ\u0011>7sgQ\u00167~svW\u000b0wG";
        objectArray[34] = "\u0017\u001e8_w*\t\u0016\"\u0010:0\u0013\u001c;L+:\u0013\u000b`j02\u0018* W-";
        objectArray[35] = "qtWV#\u000emnU\n9\u001a}m\u001e\u001b=\u0012{hDV\u0408";
        objectArray[36] = "S[/v%sWF-+'<T]1; `T]2;aw^@+,&wC\u001a21?w\u001ed+(*ADU6-<";
        objectArray[37] = "\u0004UC,`n\u0018OApzz\bL\na}i\u000e\tHmu|\u0002IC,[W\u0004@";
        objectArray[38] = "\u0001S;1\t5ts0>\u0018z\u0015};5\u001c a";
        objectArray[39] = "\u0003]&|\u000b|\u001fG$ \u0011h\u000fDo1\u0015`\tA5|\u0010d\u001cCo\u038a";
        objectArray[40] = "\u001f\u0005|\u001aa8\u001b\u0018~Gcw\u0018\u0003bWd+\u0018\u0003aW%<\u0012\u001ex@b<\u000fDC]h1,\u0018tGn7\u001f\u000f5v~0\u0010\u000etF";
        objectArray[41] = "*\u00181\n:\u00006\u00023V \u0014&\u0001xG'\u0007 D%A<\u0001,\u00041\n\r\u001b0\u0007\u0005A<\u0001,\u00041";
        objectArray[42] = "@\u0006\t[Gx\\\u001c\u000b\u0007]lL\u001f@\u0016YdJ\u001a\u001a[\\`_\u0018@\u03a7";
        objectArray[43] = "fP";
        objectArray[44] = "\u001d(X=\u0019Z\u00012Za\u0003N\u00111\u0011p\u0007F\u00174K=\n_\u001btx\u007f\u0004M\u00136L";
        objectArray[45] = "\u0001dlW\u0006\u0015(]pM\u0004I2I`NOX5Zf\u000b\u0012^.\\jK\u0006\u0015\tMwQ\bU=\u0013";
        objectArray[46] = "H1}Y~`V9g\u0016\u001fwH5hL#";
        objectArray[47] = "/6P\u001cNa\u0006\u000fL\u0006L=\u001c\u001b\\\u0005\u0007,\u001b\bZ@Z*\u0000\u000eV\u0000Na'\u001fK\u001a@!\u0013A";
        objectArray[48] = "{\u0017\u0001&]'g\r\u0003zG3w\u000eHk@ qK\u0015m[&}\u000b\u0001&a'x\t5m[&}\u000b\u0001";
        objectArray[49] = "V^jHI\u0018JDh\u0014S\fZG#\u0005W\u0004\\ByHZ\u001dP\u0002k\u0003Z\u0019L^hHV\u0002]Ya\u0003\u0015 VHx\n^.XXh\u0001T\u001f@";
        objectArray[50] = "RS\u0003daRY\\\u0012+\u001cGKF\u0010h";
        objectArray[51] = "R\u0002x\u0018v^L\nbW>^V\u0000z\u00107E\u0016!a\u00164NY\r]\f([T\nk\u000b";
        objectArray[52] = "Z3%4\u0017CF)'h\rWV*ly\nDPo1\u007f\u0011B\\/%4+CX#'h6SA5+t\u0002";
        objectArray[53] = "6B\u0014=_2=M\u0005r=12D";
        objectArray[54] = "0(>]2s,2<\u0001(g<1w\u0010/t:t7\u001c4o93:\u00124o04w=/r6<0\u0010!r657'9v:";
        objectArray[55] = "Me9r>68E2}/yYK9v+#-";
        objectArray[56] = "P\tN \\xL\u0013L|Fl\\\u0010\u0007mBdZ\u0015] \u0471";
        objectArray[57] = "4\n\u0010y\u000f\u000b(\u0010\u0012%\u0015\u001f8\u0013Y4\u0011\u0017>\u0016\u0003y\u0014\u0013+\u0014Y\u02fc";
        objectArray[58] = "H\rN\u0016z\u001fT\u0017LJ`\u000bD\u0014\u0007[d\u0003B\u0011]\u0016i\u001aNQO]i\u001eR\rL\u0016e\u0005C\nE]&>H\u0018NTm\u000bE\u0013Lug\u000eR\u0013L";
        objectArray[59] = "\u001e>E\u0015\"G\u0002$GI8S\u0012'\fX<[\u0014\"V\u00151B\u0018bQB#F\u0014!\fr\u001e]\u0005%DR3S\u0005%MU\u001dS\u001f-E^\"";
        objectArray[60] = "QrMNDO`_ISF\u0012b\u0010JHZ\u0002eLJHY\u0002$[@U@\u0015c[]\u000fm\by]ASM#\u007fWBE\u0012";
        objectArray[61] = "\u001b\u0010\u0010\t`f\u0005\u0018\nF\u0007g\u0014\u0003\u0007\u001c!a";
        objectArray[62] = "\u000fI^\\S\u0012\u0003A_\u0017\u001a\u001a\u001fI]\\~\u000e\u0003Hr\u0000F\u001c\u0015";
        objectArray[63] = "\b58nE9\u0004=9%\f1\u00185;nh%\u00044\u0010,G;\u000e4!";
        objectArray[64] = "\u000f3\\,=\u001a\u0003;]gt\u0012\u001f3_,\u0010\u0006\u00032~`0\u0010\u000f(";
        objectArray[65] = "YOC\u0005:v]RAX89^I]H?e^I^H~^jcbB#c_NKY";
        objectArray[66] = "3(~?}f3(icqi)ci}q|.\u0012=%&";
        objectArray[67] = ")e^mhi7mD\"%s-g]~4y-p\u0006I>y q\\c4O&v^e%y";
        objectArray[68] = "|yO\fv\u0019wv^C\n\u0000xvX\u000f4\u0010";
        objectArray[69] = "|\u007f ~m*`e\"\"w>pfi3s6vc3~\u014b";
        objectArray[70] = "b'Lb?>bt\u001beD/0)xz.\u001d19_f\")'E\\y9?75Mb:(\\$_c<y1z_==F";
        objectArray[71] = "\u0013F&\u0004>%M\u0007zJ\\d\u001e_ra=t\u0013adV'r\u0015Rs;=#HIaBex\u000e\u0005\u001eZ {\u000b\u0006s\u0004 %\n9";
        objectArray[72] = "(\u001cOT\u0002%,\u0012\rS=%'\rqIR%'\u000b5MZ&$OX\u0014^!+q";
        objectArray[73] = "nY\u0014\u0017\u000fjo\u001cN\u0019f\u027dTIML\u0014i4Q\u0016\u000fV";
        objectArray[74] = "5\u007f(o3358)dS*89kp?R5</{=1n=owSk,y/t2n(&u\u001d";
        objectArray[75] = "\u0003Q`ht\u001f\u0002\u0014:f\u001d\u02549M8t-\u0016[U{wp";
        objectArray[76] = "=6Z\u001f1fj']OKm0?\u0000\u0013\"a\t1\u0000\u0003&\u0007n%_A\"fk!\u0000\u001bK";
        objectArray[77] = "\u0011t&It8\u00101|G\u001d\u01a1+34V|n\u001br,D-";
        objectArray[78] = "m\u0000>\u001b\b\u001f8Lh\u001bl\nhDx\u001a-\u0014}><\u001d\u0001\nk^f\n\u0007N\u0001T9M\u001e\u0016aLb\u000e\\r";
        objectArray[79] = "\"\u001d$/Xu;]$)`j3\u001e~O_\u007f7\u001cr/\u0005h1X\u0018vZ('\ry=\tt'T\u0018.\u001cq\"[up\u001c/#d";
        objectArray[80] = "dp\r>\u0017\u001fe5W0~\u0181^nSg\f\u0018?n\u0014f\u0007";
        objectArray[81] = "\u0007fq\t\u0016nP4,T\u001b\u0005\u00e4\ry\u0002G}\\j<\u0011\u0019}\u0007";
        objectArray[82] = "8QR{`Ly\u000bO #(L2y\u0004\u000b(8QR{`Ly\u000bO #";
        objectArray[83] = "\u0005\u0004\f--|\u0000\u0011QtD\u0252>R^x<i^\bI~x\u0003";
        objectArray[84] = "(A#&\t\u000f<Z5&y]&]?$.\bx\u000ebHFY*H1(\u001cN,\f";
        objectArray[85] = "v%V\u0007^\u001adt@\u0003&\u0010w2T\\]}7tMX\u001e\u0012|\u007fW\u0002&Dst\u0002QGAw+X8";
        objectArray[86] = "0$ok\u000f*1a5ef\u02cc\nc}t\u0007|:\"efV";
        objectArray[87] = "\u001d3b\u000b\n'J\"e[p8\u001e9!\u00077(wd!QO/\u0016a%\u000e\u0015F\u001d3b\u000b\n'J\"e[p";
        objectArray[88] = "\u0005#;\u0011vx_4=U\u001cbW12\u0000wus-2i#rW1<\tyeQuVVvuB#6\fas\u0006Ii\u0003q`P)3\u0014w$:";
        objectArray[89] = "\u000f=\u001dYCGU*\u001b\u001d)[W\u0013\u0017^D]{>\u000bL)\u0018Z:\bKIBM<L!";
        objectArray[90] = "\u007f\u0019?P\u0014SwD>_\u0010k/E4x\u0017\f>D\"\\\u001ckyC5X\u0007\u000b#T3\u001cmT,D J\r\u000e;Bd \f\u0017\"QgMR\u0017|PX";
        objectArray[91] = "B\u001cU[U\u0010^\u0004A\fi\u0013E\u0007^Qi\u0018\u0004]JB\u0010@_\u001b\u0006=";
        objectArray[92] = "B!0D9\u0002\u0001f8Uo~\u0007z=Qd\u0013{|.ZxA\u0016\".\u0004y~";
        objectArray[93] = "y\u000e\u0007QB.#\u0019\u0001\u0015(/=)\u000fQT?F]\u0017\u0012\u0017''X\u0013MMN";
        objectArray[94] = "sI!\fs<r\f{\u0002\u001a\u0442I\b+U\"26\r>\b{";
        objectArray[95] = "$7wbwZ8/c5KH31@m1O/M'n&K4-}y \u000f^'\">9W>?y}{34w\"v/S,,a4KYdwj`+A?4(\u00041I1+$m-Q%|\u0018";
        objectArray[96] = "vdS\r\u001e*(%\u000fC|k{g/S\u0007l{}\u0006H|)'z[P\u0013*l'\u0000U|qj\u007f\u0013\r\u0011/j!\u00122";
        objectArray[97] = "Fu\t'=]\u0007sI{16\u03b7N\u000b$v\u000e\u000f%J\"6R\u0003";
        objectArray[98] = "'\b\u000e{A/}\u001f\b?+.c(\u0007jM,\u0018[\u001e8\u0014&y^\u001agNO";
        objectArray[99] = "kw`\u0005hpj2:\u000b\u0001\u02b0Q6j\\9~.3\u007f\u0001`";
        objectArray[100] = "\u007f`\u000fpl\u0014hb\u0015(W2IY\"T\u001c6I\u0007\u0011u3\u0019>h\u0006w)A";
        objectArray[101] = "\u0014\u0006>`\\q\u0015Cdn5\\.\u00123zZ*\u0014\u00134|V";
        objectArray[102] = "\u0014\u00140)\u0017,U\u0012pu\u001bG\u0573/2-]yBUou\u00195M/";
        objectArray[103] = "e\u007fwWp]e\u007f!Q\u0010Afq,\\|s20q\u000b\u0010Kzu\"K,_ac\";";
        objectArray[104] = "gczL\u000ekbv'\u0015g\u0218\\5(\u0019\u001f~<o?\u001f[\u0014";
        objectArray[105] = "?t\u007f\u0000HU>1%\u000e!\u0457\u00055uY\u0019[z0`\u0004@";
        objectArray[106] = "\u0019[\u0019pL\u0005\u001cND)%\u02f9\"M_5\\\u0011R\\D6Kz";
        objectArray[107] = "<j7MP;b;=\u001d\u0002\u0006c9\"P??>$2\u0014Pt5>h,";
        objectArray[108] = "[;A\\\\]Z~\u001bR5\u0563a'\u0019@\u0005T\u0003?ZCX";
        objectArray[109] = "~}G\u0003\t7$jAGc-,oN\u0012\b:A|\u001a@\u0007)=e\u0014\u000b\u001fW*'\u0011\u001f\u001d+3)Z\u0007ch+zR\u0011\u00032<|\u0016{";
        objectArray[110] = ")\u00076\u0015f\u0011-\tt\u0012Y\u0004&\u0005-\u0014%\u001311!\u0013%\u001f-\u00057o&\u00006\u0013'\u001f7\u001b5\u0004L\u000e%\u001a3U!P%D2j";
        objectArray[111] = "f[\n44\u0002g\u001eP:]\f\\J\u0014om\u00012N\u001b+8e7\\Se9\u000b3S\u00170]";
        objectArray[112] = "6{\u000b|2\u0005$*\u001dxJ)\tW&\u000e\u0001>\u0003]`; \tqi\u0007)q\u001fu";
        objectArray[113] = "0\u001c7mBgn]k# 67\u0005i?K!PZ2 B&\"\u0011fmE:P\u0002s6Xb=\\shY]";
        objectArray[114] = "KO\u0001\rBN\u0015\u001e\u000b]\u0010s\u0012\u0018\u001f*@\u0003\u000eq]\u0011\u0016L\u001b\u0010X\u0015I\u0016r";
        objectArray[115] = "-\n\u0012\\x\u000f,OHR\u0011\u04ef\u0017K\u0018\u0005)\u0001hN\rXp";
        objectArray[116] = "Mcl3C@L&6=*\u04f0wypj\u0015EM'16[";
        objectArray[117] = "\u0016 ($\u0003u\u0016g)/cn\u001ff}*cu\u000eyhi\u000e+\u000e'iV";
        objectArray[118] = "(\u0003)y\u0006U1C)\u007f>X*\u0000rc>\n:\u0017ms^P-\u0011)\u0019\u0007\u000fm\u0007|xL\\1\u0007%\u0019_I4\u0002*t\u0001Ij\u0003\u0015";
        objectArray[119] = "\u0007\u0007``Pq\u0005\u0003\"ZXbT<$aAn\u0000Soj[48\u0005`a\u000egY\u0000d>T\u000e";
        objectArray[120] = "\r-\u000e5\u000e\u0017SlR{lB\u0000.mv\u0005Q\u0010)6r\u0006FR*Q`WPVR";
        objectArray[121] = "?\u0002d;?t>G>5V\u0551\u0005\u001e<'f}g\u0006\u007f$;";
        objectArray[122] = "\u0014{~z\u001c\u0003\bcj- \u0011\u0003}]q\\\u0003\u000fej\u001c\u001f\u0000\u0003y{|E\u0017\u0005=\u0011fZ\u0005\b=xzB\u0011_\u0001";
        objectArray[123] = "MxP!;*[i\r(ZRjE7\u0005\u0017L+e\u0011c\"v\u0016s\u0000>+";
        objectArray[124] = "vq\u0011\u007f]qw4Kq4\u0259L{\npW&/0\u001c.M";
        objectArray[125] = ":nV\u0003$`*mG\u0001\u0019\u02beF-^K\"w77OYa\u0010";
        objectArray[126] = "/dH\u0017wDw\"]\u001fp|h4E\u0004$;x]O\u00172\u0013*gN\u00104\u001f\u0016d\u0018\u0010'B.<^\u0005/E\u0016";
        objectArray[127] = "]@h\u001f\u0006_\\\u00052\u0011o\u0404g\\0\u0003_V\u0005Ds\u0000\u0002";
        objectArray[128] = "_\u001c\u007f\u0017/u\u001e\rv\u0017T*\u001f)a\u00038&\bm?\u0017ot\r\f:\u00130.d";
        objectArray[129] = "n\\\u0016X;to\u0019LVR\u03c6T\u001d\u001c\u0001jz+\u0018\t\\3";
        objectArray[130] = "8\u001a>f\u0004\u0005<\u001a4*\u0001whI3\u0016TG9\u0014 h\u0001\r>T0\u0016\f\u000be]`{R\u000b;\\_";
        objectArray[131] = "=1\u000e7l\b=bY0\u0017\u001fn/?;s\rnSXig\u0010;<\u0013b}J\u0003";
        objectArray[132] = "\u0002\u001a\u001b\u0005(KQJ\r\rU\u00192I\f\u0011-_R\u0013\u001b\u0017i5\r\u001c\u000b\u0004?UW\u000b\r@U";
        objectArray[133] = "h@HP{23\u0018\u0019\u0005\u000434\u0007~\u0000o?4\u0007&\u0000ie+BX\u00148,:{";
        objectArray[134] = "Fzt\u000f'BG?.\u0001N\u0460|?}\u00036O\u001cej\u0005r%";
        objectArray[135] = ".\u000fUxbk.\u000f\u0003~\u0002|!\u0010\nxU+~MQ\u0014g{y\u0017Pia*;\u0004";
        objectArray[136] = "1gK(\u0005C0\"\u0011&l\u0403\u000b&AqTMt#T,\r";
        objectArray[137] = "OWi8*bYF41K#Ni2$/>R,=.00\u0015\u0016<)6<)B=;$c\u0013C:=(_";
        objectArray[138] = "A\bP|vuC\f\u0012Fvv\u0013ID:pp~\n\u0013#veCTB)&7~";
        objectArray[139] = "4\u0018M%\u001cA=IE?\"Y%YC%lE#FK!^C?L\"bHO!IB8_Ie#\u001d7OZ3CG I\u001eY";
        objectArray[140] = "o=\u0011 z\u007f0}\u001fv#\u0012-l\u0005 D+op[} j5m\u0000>D-<l\u001b&$w+j_L%n2y\\!{nlxc";
        objectArray[141] = "ue3/0r+$oaR#q}p}R)i~s/?wi r\u0010";
        objectArray[142] = ";a\u0012\u0003\u0016H:$H\r\u007f\u020d\u0001&\u0000\u001c\u001e\u001e1g\u0018\u000eO";
        objectArray[143] = "mG\u001d\u0001\u0006\u000bl\u0002G\u000fo\u04caWWDZ\u001d\b7O\u001f\u0019_";
        objectArray[144] = "\u001cWD\u0003Mx\u001d\u0012\u001e\r$\u01bd&\u0012M\u000f\\uFHZ\t\u0018\u001f";
        objectArray[145] = "{RkA\u0006u#\u0014~I\u0001M&\fd@f$&\u0016o/V#9\u0004>\u0015W$?\b\u0002";
        objectArray[146] = "&\u000fK\u001c5\b'J\u0011\u0012\\\u038e\u001c\u001f\u0012G.\u000b|\u0007I\u0004l";
        objectArray[147] = "ut1\u0013*>>bo\t\u001a&hp\u0001\u0011a<om;\u0011f,\u0005~2\u0010{2wac\u001ce]ut1\u0013*>>bo\t\u001a";
        objectArray[148] = "33m\nf`2v7\u0004\u000fK\tt\u007f\u0015n695g\u0007?";
        objectArray[149] = "V z62>J8na\u000e,A&Q9t8A\u001bp9a:,e\u007f=v=L?h;2W\u00130x(d7I'~l\u000e-V5slg1N!$P";
        objectArray[150] = "X{gQ|\u0018Y>=_\u0015\u011fb:m\b-\u0016\u001d?xUt";
        objectArray[151] = "\u0010=<E-Y\u0011xfKDw*xdY~_Uz`\u001b";
        objectArray[152] = "X7\u001c{\u0015aYrFu|\u0441b7\u0005u\u001a:\u000b+\u001daM";
        objectArray[153] = "W\t\u0001]-\nVL[SD\u01dcmJZQ$\u001f\f\u0010\u0003Cy\u0017";
        objectArray[154] = "*6=\u0002)/+sg\f@\u0228\u0010*e\u001ep&r2&\u001d-";
        objectArray[155] = "\"?\u0017{v\u0016zy\u0002sq.co\u0004n%j|`\u0011\u0015wDv~\u0014u-Sp:~{&Ut:Dz!Sx\u0006";
        objectArray[156] = "J#SB{4Kf\tL\u0012\u02c0p?\u000b^\"=\u0012'H]\u007f";
        objectArray[157] = "\u0004k$8_\u001dAxz8\u0004zPr)+@\u0006P\u0002}*_JEn !\u0003\u0000\r\u0002%<Y\u0002\u0002o{<\u0007\u0003=";
        objectArray[158] = "6Y\u007fZe\\lNy\u001e\u000fGuZh^tchOr\"0VdKxBjAb\u000f\u0012\u001br\u00076Zs\u001evXl3";
        objectArray[159] = ")0IR\u0016%(u\u0013\\\u007f\u011a\u0013:R]\u001crpqD\u0003\u0006";
        objectArray[160] = ":\u001f\u007f\u0011\u0002q-\u001deI9T\t#Z89d'\u001cyHVs%\u0006!";
        objectArray[161] = "Y\u0018r3Y\u007fX](=0\u017fc\u0012i<S(\u0000Y\u007fbI";
        objectArray[162] = "PI6\u001f\u0006vQ\fl\u0011o\u052fj\b<FWx\u0015\r)\u001b\u000e";
        objectArray[163] = ";SfVd[v\u0019f\u001d^Zj]\u0001Z$TaNZ\u00194X\u007fK:C#^;!";
        objectArray[164] = "t\u0010@`:*x\u0019\u001cuH{/\u001a\u0006]w.s\u007fBxt`r\u0011\u000f2t+H";
        objectArray[165] = "MY_\u0007\u0005]\r\u0012K\u0001hB_\u0010N\u0006\u0012Ut\u000eU!\u0015\\Vi\n\\\u0018X\n\u0006AW\u0002\u00022P\b\u0017\b\u0000]\u001b\u0003\rR8";
        objectArray[166] = ",\u0010W\u000fej,\u0010\u0001\t\u0005}#\u000f\b\u000fR*}XPc<\"0\rP\u0013|y:X\u0005";
        objectArray[167] = "\u0013vBSLz\r\u007fJP=\u00e7t2I\u0001E{\u0014h^\u0007\u0001";
        objectArray[168] = "<\u000eG\u0001,:=K\u001d\u000fE\u03ae\u0006\u0004\\\u000e&meOJP<";
        objectArray[169] = "&c1\u000fwc'&k\u0001\u001e\u0296\u001c}oVld}}(Wg";
        objectArray[170] = "!W\u001d3P\u00036U\u0007kk\u0001\"M\u00105\u0010lb\u000b\t1S\u0003)\u0000\u0013kkU&\u000bF8\nP\"T\u001cQ";
        objectArray[171] = "\bo\u0010\u000eSc\t*J\u0000:\u021e2sH\u0012\njPk\u000b\u0011W";
        objectArray[172] = "Ut@\f[{T1\u001a\u00022\u0201oh\u0018\u0010\u0002r\rp[\u0013_";
        objectArray[173] = "\u0003PGk}b\u001fHS<Ap\u0014Vbp=w\u001eLS\rx4\u0018ZA\u007f|4\u0012\u0016D\r;q\u0016L\u0014d'i\u0002\u001b(";
        objectArray[174] = "a\u0012\u0013\u007f!\\6\u0006\u0017sHQk\u000f\u000eVr\u0000<Rv=:\u0006|P\u0018pp\u00067j";
        objectArray[175] = "\u000097|\u0011uA(>|j\u0006}\u0004N:\u001b2F3p{\n;F";
        objectArray[176] = "\u0003NcqfU\u001fVw&ZG\u0014HWk3F\u0005hmr7G\u0005]ioZR\u0017Oc+`S\u0010Io\u0017 F\u0016R0~<^\u0002\u0005\f";
        objectArray[177] = "\rp\f\r{\tCh\u000e\n\u0011\"8S:pMi\rp\f\r{\tCh\u000e\n";
        objectArray[178] = "bwIDn.k|\u0016E\n*n\u007fSSl=OdLSO waHE\n/}~F\u00020.zxJ>";
        objectArray[179] = "nUO\u0018\u0018trM[O$fyS{\u0002May/\u001f\u0014Ie~OE\u0003O!\u0014UZ\u0011B!}IB\u0005\u0015\u001d";
        objectArray[180] = "\u000eNH%W!\u0016\rKx98\u0005\ts|\\.6\u0014NtS'\u0005u\fh\u0002|\u0001\u0014\tl]&h\u0013\u000eh\t-\n\u000bMkTC";
        objectArray[181] = "XM)V\u0012_Y\bsX{\u0498bQqJKV\u0000I2I\u0016";
        objectArray[182] = "\u000bgdq4\b\n\">\u007f]\u040f1w=*/\u000bQofim";
        objectArray[183] = "hf2\u0010D\u0012i#h\u001e-\u0442R#;\u001cU\u001f2y,\u001a\u0011umv<\tG\u00157a:M-";
        objectArray[184] = "\u001e:g>8FD-azRMF6v/3@ZPaviB_,xx\"Z!iw}mO@ls\"7&";
        objectArray[185] = "\u0002Jr;\rN\u0003\u000f(5dW8@i4\u0007\u0019[\u000b\u007fj\u001d";
        objectArray[186] = "Nl;\u0019\r(O)a\u0017d\u040etm)\u0013\n?\u001bo \u001f\b";
        objectArray[187] = "\u0007Fc\u0004r\u0006DQ8\u001b\u0019\u0003\u00116=\u000f\"\n\u001aO=\u000ft\f";
        Object[] objectArray2 = objectArray;
        objectArray[188] = "Lm\u0018*nrM(B$\u0007\u0116vv\u0007/\u007f*\u001b(\u0007q~\u0015";
    }

    private static Class calcClass_668(long l, long l2) {
        Class<?> clazz = null;
        int n = RichPresence.calcInt_914(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            RichPresence.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2004(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2005(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2006(long l, long l2) {
        int n = RichPresence.calcInt_914(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = RichPresence.calcClass_668(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RichPresence.calcClass_668(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RichPresence.calcField_2004(clazz3, string2, clazz2)) != null) {
                    RichPresence.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RichPresence.calcField_2005(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RichPresence.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RichPresence.calcClass_668(112646337623246L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2004(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2005(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2006(long l, long l2) {
        int n = RichPresence.calcInt_914(l, l2);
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
                clazz3 = RichPresence.calcClass_668(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RichPresence.calcClass_668(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RichPresence.calcMethod_2004(clazz, string, clazz2, n2, classArray2)) != null) {
                        RichPresence.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RichPresence.calcClass_668(112646337623246L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RichPresence.calcMethod_2005(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RichPresence.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RichPresence.calcClass_668(112646337623246L, 0L);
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

    private static MethodHandle calcMethodHandle_668(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'n' || c == '\u00c1' || c == '\u00ee' || c == '\u00e0') {
                field = RichPresence.calcField_2006(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = RichPresence.calcMethod_2006(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_916(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RichPresence.calcMethodHandle_668(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1038(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RichPresence.class, "calcObject_915", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RichPresence.class, "calcLong_35", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(RichPresence.class, "calcObject_916", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

