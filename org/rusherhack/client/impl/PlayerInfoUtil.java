/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import java.util.Random;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.CipherUtil37;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.ModuleCommandUtil4;
import org.rusherhack.client.impl.SpammerMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class PlayerInfoUtil
extends ToggleableModule {
    private int intValue;
    private TextConfiguration textConfiguration;
    private final EnumSetting<SpammerMode> enumSetting;
    private final CipherUtil37 cipherUtil37;
    private final NumberSetting<Double> numberSetting;
    private final StringSetting stringSetting;
    private final Timer timer;
    private final BooleanSetting booleanSetting;
    private final StringSetting stringSetting_1;
    private final NumberSetting<Double> numberSetting_1;
    private static String string;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x6F73CF7121C6L;
        PlayerInfoUtil playerInfoUtil = this;
        return playerInfoUtil.intValue + "/" + playerInfoUtil.cipherUtil37.getList().size();
    }

    @Override
    public void onDisable() {
        long l = longValue ^ 0x48CFDABBC7F4L;
        this.intValue = 2 & 5;
    }

    private String calcString_529(Predicate<net.minecraft.client.multiplayer.PlayerInfo> object) {
        String string;
        Object object2;
        block6: {
            Predicate predicate;
            block5: {
                long l = longValue ^ 0x78A999D28FA2L;
                PlayerInfoUtil playerInfoUtil = object3;
                Object object3 = object;
                object = playerInfoUtil;
                object2 = ServerMetricsSamplersProvider -> {
                    long l = longValue ^ 0x7ED10EB01F4AL;
                    String string = PlayerInfoUtil.getString_4();
                    Minecraft class_3102 = Globals.Minecraft;
                    LocalPlayer class_7462 = class_3102.player;
                    boolean bl = ServerMetricsSamplersProvider.method_2966().equals((Object)((Player)class_7462).method_7334());
                    if (string == null) {
                        if (!bl) {
                            return 3 >> 1;
                        }
                        bl = false;
                    }
                    return bl;
                };
                string = PlayerInfoUtil.getString_4();
                predicate = object3;
                if (string != null) break block5;
                if (predicate == null) break block6;
                predicate = object2.and(object3);
            }
            object2 = predicate;
        }
        Object object4 = object3 = LinkedListUtil.CONST_2329.getOnlinePlayers().stream().filter((Predicate<net.minecraft.client.multiplayer.PlayerInfo>)object2).toList();
        if (string == null) {
            if (object4.isEmpty()) {
                return null;
            }
            object4 = object3.get(new Random().nextInt(object3.size()));
        }
        return ((net.minecraft.client.multiplayer.PlayerInfo)object4).method_2966().name();
    }

    private void setBool_30(boolean n) {
        long l = longValue ^ 0x2A2ADE192D4CL;
        String string = PlayerInfoUtil.getString_4();
        int n2 = n;
        PlayerInfoUtil playerInfoUtil = this;
        int n3 = n2;
        if (string == null) {
            if (n3 != 0) {
                PlayerInfoUtil playerInfoUtil2 = playerInfoUtil;
                playerInfoUtil2.textConfiguration.write(playerInfoUtil2.cipherUtil37);
            }
            long cfr_ignored_0 = 0x2B96B20BE219B60CL ^ l;
            long cfr_ignored_1 = 0x3EF47165BEE39D03L ^ l;
            TextConfiguration textConfiguration = TextConfiguration.createConfiguration("spammer", ((String)playerInfoUtil.stringSetting.getValue()).replace(".txt", "")).allowNewLines();
            PlayerInfoUtil playerInfoUtil3 = playerInfoUtil;
            playerInfoUtil3.textConfiguration = textConfiguration;
            n3 = 5 >> 3;
        }
        PlayerInfoUtil playerInfoUtil4 = playerInfoUtil;
        playerInfoUtil4.textConfiguration.read(playerInfoUtil.cipherUtil37);
        playerInfoUtil.intValue = n3;
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        var2_2 = PlayerInfoUtil.longValue ^ 67236220685788L;
        var4_3 = PlayerInfoUtil.getString_4();
        v0 = this;
        this = var1_1;
        v1 = var1_1 = v0;
        if (var4_3 == null) {
            if (!v1.timer.passed(((Double)v1.numberSetting.getValue() + new Random().nextDouble() * (Double)var1_1.numberSetting_1.getValue()) * 1000.0)) {
                return;
            }
            v1 = var1_1;
        }
        this = v1.cipherUtil37.getList();
        v2 = this.isEmpty();
        if (var4_3 == null) {
            if (v2 != 0) {
                return;
            }
            v2 = ((SpammerMode)var1_1.enumSetting.getValue()).ordinal();
        }
        block0 : switch (v2 ? 1 : 0) {
            case 0: {
                v3 = var1_1;
                while (true) lbl-1000:
                // 2 sources

                {
                    v4 = v3.intValue;
                    v5 = this.size();
                    if (var4_3 != null) ** GOTO lbl36
                    if (v4 >= v5) {
                        var1_1.intValue = 5 >> 3;
                    }
                    super.setString(this.get(var1_1.intValue));
                    v6 = var1_1;
                    v3 = v6;
                    v6.intValue += 4 ^ 5;
                    if (var4_3 != null) ** GOTO lbl41
                    v4 = v3.intValue;
                    v5 = this.size();
lbl36:
                    // 2 sources

                    if (v4 < v5) ** GOTO lbl50
                    v3 = var1_1;
                    var1_1.intValue = 3 >> 2;
lbl41:
                    // 2 sources

                    if (var4_3 == null) break block0;
                    ** while (true)
                    break;
                }
            }
            case 1: {
                v7 = this;
                v8 = this;
                super.setString(v8.get(new Random().nextInt(v8.size())));
            }
lbl50:
            // 3 sources

            default: {
                v3 = var1_1;
            }
        }
        v3.timer.reset();
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x67632498C2D5L;
        PlayerInfoUtil playerInfoUtil = this;
        playerInfoUtil.setBool_30((3 ^ 3) != 0);
        playerInfoUtil.doVoid_623();
    }

    public void doVoid_623() {
        block6: {
            int n;
            File[] fileArray;
            String string;
            PlayerInfoUtil playerInfoUtil;
            long l;
            block5: {
                l = longValue ^ 0x6F38E812344BL;
                playerInfoUtil = fileArray2;
                String string2 = PlayerInfoUtil.getString_4();
                playerInfoUtil.stringSetting.getOptions().clear();
                string = string2;
                long cfr_ignored_0 = 0x4BD207B63FA8284L ^ l;
                fileArray = fileArray2 = Configuration.CONFIG_DIRECTORY.resolve("spammer").toFile();
                if (string != null) break block5;
                if (!fileArray.exists()) break block6;
                fileArray = fileArray2;
            }
            File[] fileArray2 = fileArray.listFiles();
            int n2 = fileArray2.length;
            int n3 = n = 2 & 5;
            while (n3 < n2) {
                File file = fileArray2[n];
                long cfr_ignored_1 = 0x7C9DD4148D7D7903L ^ l;
                n3 = file.getName().endsWith(".txt") ? 1 : 0;
                if (string != null) continue;
                if (n3 != 0) {
                    String[] stringArray = new String[3 >> 1];
                    stringArray[3 ^ 3] = file.getName();
                    playerInfoUtil.stringSetting.addOptions(stringArray);
                }
                n3 = ++n;
            }
        }
    }

    public PlayerInfoUtil() {
        long l = longValue ^ 0x4CE2C736CCA2L;
        long cfr_ignored_0 = 0x3C34DF34C9B2991FL ^ l;
        long cfr_ignored_1 = 0x1BD4A2C41A9134B8L ^ l;
        super("Spammer", "Spams chat", ModuleCategory.CHAT);
        PlayerInfoUtil playerInfoUtil = this;
        long cfr_ignored_2 = 0x5D82BEF943DF67B8L ^ l;
        long cfr_ignored_3 = 0x41A04C49703DE782L ^ l;
        long cfr_ignored_4 = 0x160FC4BB5AA2FCECL ^ l;
        this.stringSetting = new StringSetting("File", "Choose which file to use for spammer", "default.txt").onChange(object -> {
            long l = longValue ^ 0x417A4188DC6BL;
            PlayerInfoUtil playerInfoUtil = object2;
            Object object2 = object;
            Object object3 = object = playerInfoUtil;
            super.setBool_30((3 & 4) != 0);
            super.doVoid_623();
        });
        String string = PlayerInfoUtil.getString_4();
        long cfr_ignored_5 = 0xAEFF92BEFFC7287L ^ l;
        PlayerInfoUtil playerInfoUtil2 = this;
        PlayerInfoUtil playerInfoUtil3 = this;
        PlayerInfoUtil playerInfoUtil4 = this;
        PlayerInfoUtil playerInfoUtil5 = this;
        long cfr_ignored_6 = 0x7758DF6430F49679L ^ l;
        long cfr_ignored_7 = 0x54458708CC8FA3DDL ^ l;
        playerInfoUtil5.enumSetting = new EnumSetting<SpammerMode>("Mode", "Choose how messages are picked from the spammer file", SpammerMode.IN_ORDER);
        PlayerInfoUtil playerInfoUtil6 = this;
        long cfr_ignored_8 = 0x1D16DCF00C0DB6F4L ^ l;
        long cfr_ignored_9 = 0x844F6098619EAF9L ^ l;
        playerInfoUtil4.booleanSetting = new BooleanSetting("Whisper", "Privately message players on the server rather than post in public chat", (3 & 4) != 0);
        PlayerInfoUtil playerInfoUtil7 = this;
        long cfr_ignored_10 = 0x2B0C446C79F427FL ^ l;
        long cfr_ignored_11 = 0x1F13D42EADCF95B8L ^ l;
        playerInfoUtil6.stringSetting_1 = new StringSetting("Command", "msg");
        PlayerInfoUtil playerInfoUtil8 = this;
        long cfr_ignored_12 = 0x77544921F89B482L ^ l;
        playerInfoUtil4.numberSetting = new NumberSetting<Double>("Delay", 5.0, 0.1, 30.0);
        PlayerInfoUtil playerInfoUtil9 = this;
        long cfr_ignored_13 = 0x2222338A57FCEAFCL ^ l;
        playerInfoUtil3.numberSetting_1 = new NumberSetting<Double>("RandomDelay", 0.0, 0.0, 10.0);
        PlayerInfoUtil playerInfoUtil10 = this;
        playerInfoUtil3.timer = new Timer();
        playerInfoUtil3.intValue = 3 >> 2;
        PlayerInfoUtil playerInfoUtil11 = this;
        playerInfoUtil2.cipherUtil37 = new CipherUtil37();
        long cfr_ignored_14 = 0x6C613249EED45F1CL ^ l;
        TextConfiguration textConfiguration = TextConfiguration.createConfiguration(EnchantReference.calcString_21("1A#\\/T0"), "default").allowNewLines();
        PlayerInfoUtil playerInfoUtil12 = playerInfoUtil2;
        playerInfoUtil12.textConfiguration = textConfiguration;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[5 >> 3] = this.stringSetting_1;
        playerInfoUtil2.booleanSetting.addSubSettings(settingArray);
        String string2 = string;
        PlayerInfoUtil playerInfoUtil13 = this;
        int n = playerInfoUtil13.textConfiguration.getFile().exists();
        if (string2 == null) {
            n = n == 0 ? 5 >> 2 : 0;
        }
        playerInfoUtil13.setBool_30(n != 0);
        PlayerInfoUtil playerInfoUtil14 = this;
        playerInfoUtil14.doVoid_623();
        Setting[] settingArray2 = new Setting[5];
        settingArray2[5 >> 3] = this.stringSetting;
        settingArray2[5 >> 2] = this.enumSetting;
        settingArray2[2] = this.booleanSetting;
        settingArray2[3] = this.numberSetting;
        settingArray2[4] = this.numberSetting_1;
        playerInfoUtil14.registerSettings(settingArray2);
    }

    private void setString(String object) {
        Object object3;
        block35: {
            int n;
            block34: {
                String string;
                String string2;
                block31: {
                    Object object2;
                    block33: {
                        block32: {
                            long l;
                            block28: {
                                Object object4;
                                block30: {
                                    block29: {
                                        block25: {
                                            Object object5;
                                            block27: {
                                                block26: {
                                                    block22: {
                                                        Object object6;
                                                        block24: {
                                                            block23: {
                                                                l = longValue ^ 0x259B4457C5AL;
                                                                string2 = PlayerInfoUtil.getString_4();
                                                                PlayerInfoUtil playerInfoUtil = object3;
                                                                object3 = object;
                                                                object = playerInfoUtil;
                                                                long cfr_ignored_0 = 0x7742DCD535E76708L ^ l;
                                                                n = ((String)object3).contains("<random_player>");
                                                                if (string2 != null) break block22;
                                                                if (n == 0) break block23;
                                                                string = super.calcString_529(null);
                                                                object6 = string;
                                                                if (string2 != null) break block24;
                                                                if (object6 != null) {
                                                                    long cfr_ignored_1 = 0x570E5B8216A6E25L ^ l;
                                                                    object3 = ((String)object3).replace("<random_player>", string);
                                                                }
                                                            }
                                                            object6 = object3;
                                                        }
                                                        long cfr_ignored_2 = 0x25E26334AB7DADB6L ^ l;
                                                        n = ((String)object6).contains("<random_player_friend>");
                                                    }
                                                    if (string2 != null) break block25;
                                                    if (n == 0) break block26;
                                                    string = super.calcString_529(ServerMetricsSamplersProvider -> {
                                                        long l = longValue ^ 0x70DD282D14B1L;
                                                        return RusherHackAPI.getRelationManager().isFriend(ServerMetricsSamplersProvider.method_2966().name());
                                                    });
                                                    object5 = string;
                                                    if (string2 != null) break block27;
                                                    if (object5 != null) {
                                                        long cfr_ignored_3 = 0x7127A07828F61899L ^ l;
                                                        object3 = ((String)object3).replace("<random_player_friend>", string);
                                                    }
                                                }
                                                object5 = object3;
                                            }
                                            long cfr_ignored_4 = 0xCA70684113A1890L ^ l;
                                            n = ((String)object5).contains("<random_player_nonfriend>");
                                        }
                                        if (string2 != null) break block28;
                                        if (n == 0) break block29;
                                        string = super.calcString_529(ServerMetricsSamplersProvider -> {
                                            long l = longValue ^ 0x608B82F1D9B9L;
                                            String string = PlayerInfoUtil.getString_4();
                                            boolean bl = RusherHackAPI.getRelationManager().isFriend(ServerMetricsSamplersProvider.method_2966().name());
                                            if (string == null) {
                                                if (!bl) {
                                                    return (2 ^ 3) != 0;
                                                }
                                                bl = false;
                                            }
                                            return bl;
                                        });
                                        object4 = string;
                                        if (string2 != null) break block30;
                                        if (object4 != null) {
                                            long cfr_ignored_5 = 0x65355BE1AD811F22L ^ l;
                                            object3 = ((String)object3).replace("<random_player_nonfriend>", string);
                                        }
                                    }
                                    object4 = object3;
                                }
                                long cfr_ignored_6 = 0x7B1A60311212BBA2L ^ l;
                                n = ((String)object4).contains("<random_player_enemy>");
                            }
                            if (string2 != null) break block31;
                            if (n == 0) break block32;
                            string = super.calcString_529(ServerMetricsSamplersProvider -> {
                                long l = longValue ^ 0x480A785E261BL;
                                return RusherHackAPI.getRelationManager().isEnemy(ServerMetricsSamplersProvider.method_2966().name());
                            });
                            object2 = string;
                            if (string2 != null) break block33;
                            if (object2 != null) {
                                long cfr_ignored_7 = 0x32E46434FD70A4C5L ^ l;
                                object3 = ((String)object3).replace("<random_player_enemy>", string);
                            }
                        }
                        object2 = ((PlayerInfoUtil)object).booleanSetting.getValue();
                    }
                    n = ((Boolean)object2).booleanValue();
                }
                if (string2 == null) {
                    if (n != 0) {
                        string = super.calcString_529(null);
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        String string3 = (String)((PlayerInfoUtil)object).stringSetting_1.getValue() + " " + string + " " + (String)object3;
                        ClientPacketListener TrapezoidHeight = class_7462.connection;
                        TrapezoidHeight.method_45730(string3);
                        return;
                    }
                    n = ((String)object3).startsWith("/");
                }
                if (string2 != null) break block34;
                if (n == 0) break block35;
                n = ((String)object3).length();
            }
            if (n > (2 ^ 3)) {
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                String string = ((String)object3).substring(3 & 5);
                ClientPacketListener VeryBiasedToBottomHeight = ChatTypeDecoration.connection;
                VeryBiasedToBottomHeight.method_45730(string);
                return;
            }
        }
        Minecraft SaveAllCommand = Globals.Minecraft;
        LocalPlayer class_7464 = SaveAllCommand.player;
        Object object7 = object3;
        ClientPacketListener NoopRenderer = class_7464.connection;
        NoopRenderer.method_45729((String)object7);
    }

    public ModuleCommand getModuleCommand() {
        PlayerInfoUtil playerInfoUtil = this;
        return new ModuleCommandUtil4(playerInfoUtil, playerInfoUtil);
    }

    public static void setString_2(String string) {
        PlayerInfoUtil.string = string;
    }

    public static String getString_4() {
        return string;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                PlayerInfoUtil.longValue = VectorUtil.calcUtil3_2(5379969599485329323L, 305260122535343656L, MethodHandles.lookup().lookupClass()).calcLong_10(9879999273272L);
                var9 = PlayerInfoUtil.longValue ^ 40435249003480L;
                PlayerInfoUtil.listOfObject = new Object[126];
                PlayerInfoUtil.listOfString_2 = new String[126];
                PlayerInfoUtil.doVoid_624();
                PlayerInfoUtil.map = new HashMap<K, V>(13);
                PlayerInfoUtil.setString_2(null);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[27];
                var5_4 = 0;
                var4_5 = "\u00f2*\u00e1W\u0085%\u00af\u00ed\u00b5\u00dc\b\u00ffO\u00dc`,\u00d8\u00f2\u009b\u00fb\u0083\u00dc\u00b1G\u00df\u00b9\u00d0bl}\u00876\u0096\u0016\bA\u00bf\u00b71\u00f8\u001e\u0098n\b\u009e\u00dd\u0005|2\u0083\u00c8\f)\u007f\u0094\u00f1R\u0007\u00d5\u0086\u00ecv\u0019=(\u0018\u00de\u0002\u0002V6*\u00ef\u00a6I\u00aes\u00f3\u00f1\u008ah1\u000b\u00af\u00889\u001f\u009aX\u0087T2\u00f8\u00db\u00e4\u00fc~\u008fS\u0088\u009e\u00d9\u001f8h \u00ba\u00b6\u00b8\u00dd\u00df\u008cz\u0003\u00c8\u00d2\u00c8d\u0094x\u00bf\u00d9\u00b1\u00ccb\u009a\u00fc\u00c6\u00bd\t\u0000\u00d5\u0083\u00cd:\u00a6\u00a5\u009b\u0010,\u009f\u00f0\u00f1Vs\u0082\u00ed<\u0019\u00f8\u00d9(\u001e.d(\u00a3\u00e88\u00915\u001e\u0083\u00d3A[\u00c4\u009f=\u00f2\u00ed\u0013\u00e9%\u00f3\u00c0\u0095\u0017\u0093\u00afY\u00c8\u00bc\u00a7G\u009e\u00f2\u00beW\f\u00ebFxj\u008c\u00af \u00d3{>q\u0084\u0095\u00d6-`j\u00a7)x*\u00a61\u007f\u00cc\u00a1\"\u00c3\u007f\u001f8\u0003m\u008b.\u0086\u00c6\u00cc. \u0085\u00c7\u00c6j\u001exE\u00c8z\u00b6\u00b0\u0096k\u00e6\u00ca\u00eeKAp)U!\u00965\u00f2\u00d5\u00af\\N;\u00c7\u00c3 \u00fc\u0084\u0083\u0093\u000e\u00a9l6\u00bb\u0097Z\u00bb\u0019\n\u00f9~\u009c\u00b4.\"\u00fe\u00de\u00b5\u0011\u0080\"\u0094\u00da\u00a7I7d\u0010\u00e3\b&l\u007f\u0087\f\u0000\u00c5\u00e4\u00de\u00c0\u00c7w\u00c0`\u0010C\u0085B\u0099\u00a1\u00c0\u00ab\u00ae\u00a8\u0005\u00c8\u00dd\u0006Y\u009ch\u0010\u00dd\u0084\u0095\u00d72\u0007\u009a\u008f&\u00b8\u00b2\u00e9\u00b6W\u00f85\u0010\u00fe\u001c\u00fd\u0017\u00eb\u00d4\u00b0\u0088MW\u00b0}\u00e9\u0000\u00cc=\u0010\u00fe\u00cdo\u00af4W\u00ae\u00ec_\u00ed~C\u00e6\u00d4\u00ec\u0084\u0010\u00ea85\u00df\u00ab\u00ba\r.k\u009cu\u00ba\u009a\u000e\u008f\t\u0010\u00cb\u00f4\u0091\u00c5#a\u00da\u0004\u00ac\u00fa\u009bp<\u0005PH0\u00cc\u00b8\u0017\u0004\u0002z\u00fa\u00d3\u00ff\u0001\u00ac\u00cd\u0082[\u0083\u00fd\u009c$\u00bb\f\u008b$\u00bfo\u00c4`\u00ea\u001dq\u00adK\u008e\u0001\u0018]'=SP\u00c4\u00e0\u00acHGM,\u008d\u009e(\u001a-zx\u00bb\u001c\u00a1\u00db\u0010\u00aa\u00c01\u0006_\u00d1{\u00fa\u00c4\u00ce;AM7\u001a\u00fc\u0006\u0095^\u00f0Kk\u0084\u00d8\u00deU\u009a{\u009d\u00d3\u009a \u009b\u00f9\u0001\u00bf(Q\u0002d\u00aa\u001a\u0018\u00d0\u00ba\u00bd\u0085p4|\u00cb\u00e2#\u0088]N\u00d0$}<\u0007\u00f5rs\u0010\u00e9\u00d5f`\u00c1\u00a7\u0011\u00a7\u009bE\u00b4\u00ef\u00f2\u00d9\u0000\u00c0\u00800\u00c8\u0099S\u00f5\u00bbQ\u00e58gk\u00dd\u00ef\u00cb\u00aa\u00ef\u00b3\u00c5\u001e\u00d3\t\u0010\u0087\u00c9\u00f2o\u00b2\u00e1\u00bc\u00edk\u001aY\u0006Y\u00c1\u00a4b\u00b9\u000e\u00e1\u00c9\u00ba\u00a9\u009c\u001d\u001f\u008c\u009bj_\u0001l\u00ccF\u0016\u0091H\u00f5,\"\u0006u\u009dy\u008e\u000fK\u009e\u00fb\u008eD\u00bbh\u00e6\u0096\u0004\u00fe\\\u00b4\u008bB\u00d2\u0087\u00c3\u00b4S\u001b\u0014tt\rR\"\u00da\u0089\u00b9\u009e\u00bc\u00e0\u009aJ\u008bx\u008a\u008aw\u00e2\u00fd4\u00f0Q\u00bc\u0085\u00ae\u00dd\u001d\u00b3E\u00fe\u001d\u00ba*\u00f0\u00b5\u0095TB\u0010k\u0017sn\u00b0\u000f\u00d8s\u0086\u00a7\u00dc\u00e0\u00f3.\u009f\u001f\u0010)\u00cdS\u0097\u00cf\u0013@\u00bd\fD\u00a9$\u0085\u0019\u0017+`-lS\u0018\u00b5\u0097\u008a\u00a9\u00f5\u00a8\u008c%\u00a8\u009f\u00a3\u00a0k\u00d2\u00e7\u001f\u0004cl\u00e0\u0003\u00a8\u00a2\u00b4\u00b2\u00bc\u00b1\n\u0012\u00cc\b>\u0088G\u00cbr\u009a\u00daX\u00ae\u00a3\u00a5\u000b\u00cf\u00fc\u00fc7D\u00d0\u008f|\u00dcr\u00da\u00888])\u0015\u00dd\f\u009b\u00b3Nq\u0095\u001ck'2\u00c08\u00de[\u0092\u00eax\u00df\u00afa\u009b\u00e9\u001f\u00b5\u00ebU\u001b\\\u00c1i\u00ef/\u0010\r\u00d3\u008d\u00ac\u0010[Xh\u00ed\u00f9s\u0097.\u00fb\u009b[8\u00d1\u0098\u00b2\u008a4'\u000b\u0097\u0010Wo\u00f7\u00c3\u00966B x\u00efI{\u0006\u000b\u00a3\u00dd6]\u0014\u00fc\u00ac\u00f4\u0090\u00fd$rp/\u008b*{\u00edx\u0015&\u00a3\u0015y\u00b6\u0005-\u00e7\u00ac\u00a8\u00af\u00da\u00a8";
                var6_6 = "\u00f2*\u00e1W\u0085%\u00af\u00ed\u00b5\u00dc\b\u00ffO\u00dc`,\u00d8\u00f2\u009b\u00fb\u0083\u00dc\u00b1G\u00df\u00b9\u00d0bl}\u00876\u0096\u0016\bA\u00bf\u00b71\u00f8\u001e\u0098n\b\u009e\u00dd\u0005|2\u0083\u00c8\f)\u007f\u0094\u00f1R\u0007\u00d5\u0086\u00ecv\u0019=(\u0018\u00de\u0002\u0002V6*\u00ef\u00a6I\u00aes\u00f3\u00f1\u008ah1\u000b\u00af\u00889\u001f\u009aX\u0087T2\u00f8\u00db\u00e4\u00fc~\u008fS\u0088\u009e\u00d9\u001f8h \u00ba\u00b6\u00b8\u00dd\u00df\u008cz\u0003\u00c8\u00d2\u00c8d\u0094x\u00bf\u00d9\u00b1\u00ccb\u009a\u00fc\u00c6\u00bd\t\u0000\u00d5\u0083\u00cd:\u00a6\u00a5\u009b\u0010,\u009f\u00f0\u00f1Vs\u0082\u00ed<\u0019\u00f8\u00d9(\u001e.d(\u00a3\u00e88\u00915\u001e\u0083\u00d3A[\u00c4\u009f=\u00f2\u00ed\u0013\u00e9%\u00f3\u00c0\u0095\u0017\u0093\u00afY\u00c8\u00bc\u00a7G\u009e\u00f2\u00beW\f\u00ebFxj\u008c\u00af \u00d3{>q\u0084\u0095\u00d6-`j\u00a7)x*\u00a61\u007f\u00cc\u00a1\"\u00c3\u007f\u001f8\u0003m\u008b.\u0086\u00c6\u00cc. \u0085\u00c7\u00c6j\u001exE\u00c8z\u00b6\u00b0\u0096k\u00e6\u00ca\u00eeKAp)U!\u00965\u00f2\u00d5\u00af\\N;\u00c7\u00c3 \u00fc\u0084\u0083\u0093\u000e\u00a9l6\u00bb\u0097Z\u00bb\u0019\n\u00f9~\u009c\u00b4.\"\u00fe\u00de\u00b5\u0011\u0080\"\u0094\u00da\u00a7I7d\u0010\u00e3\b&l\u007f\u0087\f\u0000\u00c5\u00e4\u00de\u00c0\u00c7w\u00c0`\u0010C\u0085B\u0099\u00a1\u00c0\u00ab\u00ae\u00a8\u0005\u00c8\u00dd\u0006Y\u009ch\u0010\u00dd\u0084\u0095\u00d72\u0007\u009a\u008f&\u00b8\u00b2\u00e9\u00b6W\u00f85\u0010\u00fe\u001c\u00fd\u0017\u00eb\u00d4\u00b0\u0088MW\u00b0}\u00e9\u0000\u00cc=\u0010\u00fe\u00cdo\u00af4W\u00ae\u00ec_\u00ed~C\u00e6\u00d4\u00ec\u0084\u0010\u00ea85\u00df\u00ab\u00ba\r.k\u009cu\u00ba\u009a\u000e\u008f\t\u0010\u00cb\u00f4\u0091\u00c5#a\u00da\u0004\u00ac\u00fa\u009bp<\u0005PH0\u00cc\u00b8\u0017\u0004\u0002z\u00fa\u00d3\u00ff\u0001\u00ac\u00cd\u0082[\u0083\u00fd\u009c$\u00bb\f\u008b$\u00bfo\u00c4`\u00ea\u001dq\u00adK\u008e\u0001\u0018]'=SP\u00c4\u00e0\u00acHGM,\u008d\u009e(\u001a-zx\u00bb\u001c\u00a1\u00db\u0010\u00aa\u00c01\u0006_\u00d1{\u00fa\u00c4\u00ce;AM7\u001a\u00fc\u0006\u0095^\u00f0Kk\u0084\u00d8\u00deU\u009a{\u009d\u00d3\u009a \u009b\u00f9\u0001\u00bf(Q\u0002d\u00aa\u001a\u0018\u00d0\u00ba\u00bd\u0085p4|\u00cb\u00e2#\u0088]N\u00d0$}<\u0007\u00f5rs\u0010\u00e9\u00d5f`\u00c1\u00a7\u0011\u00a7\u009bE\u00b4\u00ef\u00f2\u00d9\u0000\u00c0\u00800\u00c8\u0099S\u00f5\u00bbQ\u00e58gk\u00dd\u00ef\u00cb\u00aa\u00ef\u00b3\u00c5\u001e\u00d3\t\u0010\u0087\u00c9\u00f2o\u00b2\u00e1\u00bc\u00edk\u001aY\u0006Y\u00c1\u00a4b\u00b9\u000e\u00e1\u00c9\u00ba\u00a9\u009c\u001d\u001f\u008c\u009bj_\u0001l\u00ccF\u0016\u0091H\u00f5,\"\u0006u\u009dy\u008e\u000fK\u009e\u00fb\u008eD\u00bbh\u00e6\u0096\u0004\u00fe\\\u00b4\u008bB\u00d2\u0087\u00c3\u00b4S\u001b\u0014tt\rR\"\u00da\u0089\u00b9\u009e\u00bc\u00e0\u009aJ\u008bx\u008a\u008aw\u00e2\u00fd4\u00f0Q\u00bc\u0085\u00ae\u00dd\u001d\u00b3E\u00fe\u001d\u00ba*\u00f0\u00b5\u0095TB\u0010k\u0017sn\u00b0\u000f\u00d8s\u0086\u00a7\u00dc\u00e0\u00f3.\u009f\u001f\u0010)\u00cdS\u0097\u00cf\u0013@\u00bd\fD\u00a9$\u0085\u0019\u0017+`-lS\u0018\u00b5\u0097\u008a\u00a9\u00f5\u00a8\u008c%\u00a8\u009f\u00a3\u00a0k\u00d2\u00e7\u001f\u0004cl\u00e0\u0003\u00a8\u00a2\u00b4\u00b2\u00bc\u00b1\n\u0012\u00cc\b>\u0088G\u00cbr\u009a\u00daX\u00ae\u00a3\u00a5\u000b\u00cf\u00fc\u00fc7D\u00d0\u008f|\u00dcr\u00da\u00888])\u0015\u00dd\f\u009b\u00b3Nq\u0095\u001ck'2\u00c08\u00de[\u0092\u00eax\u00df\u00afa\u009b\u00e9\u001f\u00b5\u00ebU\u001b\\\u00c1i\u00ef/\u0010\r\u00d3\u008d\u00ac\u0010[Xh\u00ed\u00f9s\u0097.\u00fb\u009b[8\u00d1\u0098\u00b2\u008a4'\u000b\u0097\u0010Wo\u00f7\u00c3\u00966B x\u00efI{\u0006\u000b\u00a3\u00dd6]\u0014\u00fc\u00ac\u00f4\u0090\u00fd$rp/\u008b*{\u00edx\u0015&\u00a3\u0015y\u00b6\u0005-\u00e7\u00ac\u00a8\u00af\u00da\u00a8".length();
                var3_7 = 64;
                var2_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = PlayerInfoUtil.calcString_530(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00bc\u00cc\u0099V\u00bb\u00d7Q-\u0018\u0012\u001a\u00c5|h\u0015\u00c0\u00ec\u0092qi\u00aeJg\u00df\u00e5?\u00b4\u00c3iP.\u00c6\u001c\u00c7\u00d6*\u00e2\u00bc\u0094\u00b3\u0010\u00eb3\u001fE\u00c4s*F\u0004\u00a3\u0003\u007f\u00f2\u0000\u00f4-";
                    var6_6 = "\u00bc\u00cc\u0099V\u00bb\u00d7Q-\u0018\u0012\u001a\u00c5|h\u0015\u00c0\u00ec\u0092qi\u00aeJg\u00df\u00e5?\u00b4\u00c3iP.\u00c6\u001c\u00c7\u00d6*\u00e2\u00bc\u0094\u00b3\u0010\u00eb3\u001fE\u00c4s*F\u0004\u00a3\u0003\u007f\u00f2\u0000\u00f4-".length();
                    var3_7 = 40;
                    var2_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = PlayerInfoUtil.calcString_530(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        PlayerInfoUtil.listOfString = var7_3;
        PlayerInfoUtil.listOfString_1 = new String[27];
        PlayerInfoUtil.listOfString[5] = "\u00f1\u00f3\u00de\u0080\u00b9\u0093\u00e4\u00acD\u008d\u00a7PvI\u00b1\u00c6";
        PlayerInfoUtil.listOfString[8] = "d\u0095\u00af\u0093\u008a\u0096\u00f1Q";
        PlayerInfoUtil.listOfString[9] = "*\u008a\u00fa-KK2\u00ed";
        PlayerInfoUtil.listOfString[11] = "\u00d1T\u00be\u0093\u009d\u0098\u00b2\u00ca";
        PlayerInfoUtil.listOfString[12] = "\u00db\u00d1<.\u009f\n.+";
        PlayerInfoUtil.listOfString[13] = "\u00a9\u00deF/\u00ff3\u0083\u00fa";
        PlayerInfoUtil.listOfString[20] = "\u00c0\u00df\u00dcM\u00dd0:\u00ef";
        PlayerInfoUtil.listOfString_2[2] = "java/lang/Integer";
        PlayerInfoUtil.listOfString_2[4] = "java/lang/Void";
        PlayerInfoUtil.listOfString_2[5] = "java/lang/Boolean";
        PlayerInfoUtil.listOfString_2[18] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_287(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_530(byte[] byArray) {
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

    private static String calcString_531(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x597B;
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
            PlayerInfoUtil.listOfString_1[n2] = PlayerInfoUtil.calcString_530(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_737(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerInfoUtil.calcString_531(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_829(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_740(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 13;
            case 2 -> 43;
            case 3 -> 16;
            case 4 -> 30;
            case 5 -> 4;
            case 6 -> 9;
            case 7 -> 2;
            case 8 -> 62;
            case 9 -> 25;
            case 10 -> 46;
            case 11 -> 44;
            case 12 -> 26;
            case 13 -> 31;
            case 14 -> 27;
            case 15 -> 18;
            case 16 -> 49;
            case 17 -> 32;
            case 18 -> 51;
            case 19 -> 63;
            case 20 -> 15;
            case 21 -> 21;
            case 22 -> 33;
            case 23 -> 24;
            case 24 -> 22;
            case 25 -> 54;
            case 26 -> 53;
            case 27 -> 28;
            case 28 -> 1;
            case 29 -> 12;
            case 30 -> 19;
            case 31 -> 29;
            case 32 -> 41;
            case 33 -> 61;
            case 34 -> 60;
            case 35 -> 42;
            case 36 -> 34;
            case 37 -> 36;
            case 38 -> 10;
            case 39 -> 56;
            case 40 -> 0;
            case 41 -> 7;
            case 42 -> 20;
            case 43 -> 50;
            case 44 -> 35;
            case 45 -> 57;
            case 46 -> 37;
            case 47 -> 40;
            case 48 -> 48;
            case 49 -> 11;
            case 50 -> 14;
            case 51 -> 38;
            case 52 -> 52;
            case 53 -> 5;
            case 54 -> 17;
            case 55 -> 6;
            case 56 -> 58;
            case 57 -> 55;
            case 58 -> 45;
            case 59 -> 23;
            case 60 -> 39;
            case 61 -> 47;
            case 62 -> 59;
            default -> 8;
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
        PlayerInfoUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_624() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "g\nj\u0015\"\"{\u0010hI86k\u0013#X<>m\u0016y\u00159:x\u0014#\u057d";
        objectArray[1] = "]y~8XVCqdw:JDl";
        objectArray[2] = Integer.TYPE;
        PlayerInfoUtil.listOfString_2[2] = "java/lang/Integer";
        objectArray[3] = "'\u0000Z=*e;\u001aXa0q+\u0019\u0013p4y-\u001cI=1}8\u001e\u0013\u023a";
        objectArray[4] = Void.TYPE;
        PlayerInfoUtil.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = Boolean.TYPE;
        PlayerInfoUtil.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "-{}fX\u00031a\u007f:B\u0017!b4+F\u001f'gnfK\u0006+'y'D\u0010+n4\u001cO\u000e6Ju&L\u001f%|h)^\u001f-g";
        objectArray[7] = "r^A&\u0017`nDCz\rt~G\bk\ngx\u0002Um\u0017||@Or\u0000;T\u007fCz\ftqE\\i\u0007yx";
        objectArray[8] = "iC\nT\t]uY\b\b\u0013IeZC\u0019\u0014Zc\u001f\u001e\u001f\u000f\\o_\nT(\\tX\u0003\u001d(MrE\u0004\u0014\u001c";
        objectArray[9] = "OS\f\u0011//SI\u000eM5;CJE\\2(E\u000f\u0018Z).IO\f\u0011\u000e?TU\u0002Q:";
        objectArray[10] = "\u0003#~\tz-\b,oF\u001b#\u0003'k\u001c";
        objectArray[11] = "M\u0003N\\7XF\f_\u0013J@U\u000bVZ";
        objectArray[12] = "zb[\u0005RvfxYYHbv{\u0012HLjp~H\u0005As|>IB\u000et|~XDW-ByROOtCyY\\hb{tPNRAtcY";
        objectArray[13] = "\u0016\u0015,s\u0014G\u001d\u001a=<yC\u001d\u0006\twK^\u0019\u001a9w";
        objectArray[14] = "F\u0018\u0006h62F\u0018\u00114:=\\S\u0011*:([\"Csj";
        objectArray[15] = "a=H\u001b=J}'JG'^m$\u0001V#Vk![\u001b.OgaIP.K{=J\u001b,Pc\"N[+\u0011o=H\u001b\nQm'N[;mk)JG*Qm*";
        objectArray[16] = "v16\u0007*)_\b*\u001d(uE\u001c:\u001ecdB\u000f<[>bY\t0\u001b*)~\u0018-\u0001$iJF";
        objectArray[17] = "&T#;{\u0014-[2t\u0011\u00179W9?";
        objectArray[18] = Double.TYPE;
        PlayerInfoUtil.listOfString_2[18] = "java/lang/Double";
        objectArray[19] = "~(Mf\u001e8b2O:\u0004,r1\u0004+\u0003?ttY-\u00189x4Mf\"8|8O:?(e.C&\u000b";
        objectArray[20] = ",of\u0010\u0003/0udL\u0019; v/]\u001e(&3r[\u0005.*sf\u0010446pR[\u0005.*sf";
        objectArray[21] = "j8\u000b<\u001d]v\"\t`\u0007If!Bq\u0003A`$\u0018<\u0006Eu&B\u0596";
        objectArray[22] = "F\u0013{yB@Z\ty%XTJ\n24_GLOo2DA@\u000f{yrZF\ry6^fL\u0015h>^R";
        objectArray[23] = "d)\u0003N\u0018[x3\u0001\u0012\u0002Oh0J\u0003\u0006Gn5\u0010N\u000b^bu\u0002\u0005\u000bZ~)\u0001N\u0007Ao.\b\u0005Dcd?\u0011\f\u000f";
        objectArray[24] = "\u000b\u0010\u007fNWF\")cTU\u001a8=sW\u001e\u000b?.u\u0012C\r$(yRWF\u00039dHY\u00067g";
        objectArray[25] = "N%hw\u0000+P-r8H+J'j\u007fA0\n\u0007qx]+I!l";
        objectArray[26] = "OJ6\u0006Q]SP4ZKICS\u007fKOAEV%\u0006BXI\u00167MB\\UJ4\u0006NGDM=M\reO\\$DFkAL4OLZY";
        objectArray[27] = "/U\u0017:Fo3O\u0015f\\{#L^wXs%I\u0004:Uj)\t\u0013{Z|)@^W[t&N\u0017aF{4N\u001fz";
        objectArray[28] = "qH\u001cmC\u0014t\u0007,e\u0001\u0018";
        objectArray[29] = ":\fBS%\u00021\u0003S\u001cI\u0001?\u0001QSe";
        objectArray[30] = "Vb1X\b\u0001Hj+\u0017@\u0001R`3PI\u001a\u0012S5\\B\u001d_b3\\";
        objectArray[31] = "E!`K\u007f\"E!w\u0017s-_jw\ts8X\u001b'T\"";
        objectArray[32] = ":]Gpf\u0001:]P,j\u000e \u0016P2j\u001b'g\u0004j=";
        objectArray[33] = "y>\u000eyJ\u0019y>\u0019%F\u0016cu\u0019;F\u0003d\u0004Ld\u0013";
        objectArray[34] = "Aa\u0007\u000e(L]{\u0005R2XMxNC6PK}\u0014\u000e;IG='L5[O\u007f\u0013";
        objectArray[35] = "~\t8~cHw\u0007;7 Fh\u0012=<gE3!4=kwo\t39bB";
        objectArray[36] = "\u001aD\f5^L\u001aD\u001biRC\u0000\u000f\u001bwRV\u0007~N/\u0003";
        objectArray[37] = "4fR!\u000f\u001f(|P}\u0015\u000b8\u007f\u001bl\u0011\u0003>zA!\u001c\u001a2:gz\u000e\u0002>f}n\u001e\u0001\u001aD|";
        objectArray[38] = "\u0012-\u0019G)\"\u000e7\u001b\u001b36\u001e4P\n7>\u00181\nG:'\u0014q\r\u0010(#\u00182P \t2\u0011>\n\u0000490>\u0010\b<2\u000f";
        objectArray[39] = "%{\rd@HP[\u0006kQ\u0007-C\u0015lXNE";
        objectArray[40] = "}\u0019e\"\u001a*c\u0011\u007fmx6y\u0013v'|>d\u0010@&@";
        objectArray[41] = "{XOh\u000b!xV\u0017oL#t\u0017ihQ'";
        objectArray[42] = "\u0013kSX\u0002\u0001fNV\u00172\t$B\u0002";
        objectArray[43] = "UsJ\"w~IiH~mjYj\u0003oib_oY\"lfJm\u0003\u0233";
        objectArray[44] = "8\u000b ASg&\u0003:\u000e>}>\u00063C\t{=\u0004";
        objectArray[45] = "Jr\u001b7UMTz\u0001x\bLRv\f;UkTa\b7\u0016";
        objectArray[46] = "\u0015D\u0000\u0004bH\u000bL\u001aK\u001e\\\u0011A\u0019\b";
        objectArray[47] = "\nS\t\u0001,G\u0016I\u000b]6S\u0006J@L1@\u0000\u000f\u001b[7^\u0016\u000f:F3W\u0017";
        objectArray[48] = "qvs\u0014=,mlqH'8}o:Y#0{j`\u0014.)w*r_.-kvq\u0014,6siuT+wSkpO#<]kyW.7z";
        objectArray[49] = ",c(li&*x6,\u0002(;u9sk+A !$z$  6%9O";
        objectArray[50] = "i>#Z2{f${U\u0002.;6\u001dCh\u001c:&:_d(,Z)Xe\u007f-$4\u0001?xWavYp$4a'S`G";
        objectArray[51] = "C\u0004>0\u0005t\u0015\u000f0'<jA\f/-{z(\u0004i8ViB\u0016?.Z\u0014C\u0004>0\u0005t\u0015\u000f0'<";
        objectArray[52] = "$n\u000fA\u0007,~hU\u0000;1um\u00058\u0006{%mRX\u0007!v?i\u0003\u000b,jg\n\u0003Z&z\u0004";
        objectArray[53] = "']sc\\9 Rs~.\u03cc\u001d]b6\u0017\u007fzM4oP";
        objectArray[54] = "'9`\t\u007f\n<8i_\u0004\u001a(5]\\a\u0018Evd[h\u001c5y+^`u";
        objectArray[55] = "X!Qu\u0011SW;\tz!\u0000\u000b9jxE\u0012\u000bE\u000b{\u001f\u001e\u0005{P)\u001eRf";
        objectArray[56] = "\u0006obDVBFtr N\u001d\u000ea\f\u0019LM\u0004gm\u0019[LG\f";
        objectArray[57] = ".\u0014[rlclKYi\u00160\u001eIJuzunF\u0005pr\u001c!\t[w\u007fl.F^\u007f\u0016";
        objectArray[58] = "k:\u001e8?\u001eha\u0003{\u0001]w\u0013\u0019'l!r-\u0003\u007fz^i,\n)\u0001";
        objectArray[59] = "dv?\u0011W\u001ak9:\u0019>\u0007=e*\"_\u0016;\tn\u0002P\u00062yaMU\u000e[2(F\u000e\rkbi\u0018Rj";
        objectArray[60] = "FVTNM\u0015C\u001aP\u0017=\u0017P]\u0010BQoU\u001d\u0013E@\u0005GK\u0005I=T@\u001d[H\r\u0004\u0001C\u0007/";
        objectArray[61] = "o\u0006?5h\u007f5\u0000etTs)\u0001009S4\n7-;e)\u0005%-3~SS&\"8q#\\i'0\u0018l\u00137 =hc\\2(T$9\n p3~?PaL";
        objectArray[62] = "\u0016\u000e/XfP\u001e\u001crA\u0007G\u0012\u0010&\\nK+\u001e&Lj-N\u000ey\u0001`\u001d\u001eO']\u0007";
        objectArray[63] = "}y`Xe\u001df\u007f:\u001e\u0007\u001d\u007f80Nbf}-8\u001b?]g(gW\u0007";
        objectArray[64] = "SI$\u0004\u0013{HH-Rh`PB#v\t`\\B_D\u0013i\tRaQ\u0002h\r9";
        objectArray[65] = "4\r5f9&3\u00025{K\u0116\u000e_2d'w~P}a/\u001e5P*x(}5\u0001 hK";
        objectArray[66] = "Z+&t_n\f (cfbV: `\u000bPX#7ifb\n? y\fp\\),\u0004";
        objectArray[67] = "\u0017\u001fl\u000e\u0019J\r\u001a3B!\r\u000e4hI]q\u0013\u0013gVBOS\bw2";
        objectArray[68] = "2\t\rPE?=F\bX,4p\u001c\u0018@V.k\u0019c\u0005U~u\u001d\u0002\u0005B\u007f6v\\CB#d\u0006S\fG+\r";
        objectArray[69] = "~\u0010\u0007iq9*\tI;\u001b|\u0017KG?w9gD\b:\u007fP(\u000bV=r 'DS5\u001b";
        objectArray[70] = "GC\u0016J~\u000e@L\u0016W\f\u05ba}B\u0004\u0017|Q\u0013AW\u0017r";
        objectArray[71] = ".#+\u001f\u00113pk~F/\u001d\u000fS\u0019{No!~{\u001e\u0010't'";
        objectArray[72] = "eu[\u0011GZ\"%QY\"Fw;U,E]p/D`N\u001bb!T\n\\Mt-)";
        objectArray[73] = "\r]\bfeb\u0018\u0018\u0013i\t5\u001c]1mm;\u0017L.o`+\u001c[\r\u000bwaL^\u0014plg\u0016\u0018v";
        objectArray[74] = "\u0007k{\u001dO\u0018\u000fy&\u0004.\u001b\rvk\u0019i\u000bd)oO\u001e\u0002Ty.\u0011Be\u0007k{\u001dO\u0018\u000fy&\u0004.";
        objectArray[75] = "[B\u0017r:Z\\M\u0017oH\u0003a\u0010\u0010p$\u000b\u0011\u001f_u,b";
        objectArray[76] = "Uk\u0005\u0014{\u0000Nj\fB\u0000\u0012Gz\u0005T{\u007f\fbE\u0018gO\\#\u001bD\u0000";
        objectArray[77] = "\u001e\u0012\u0012I5/E\u0018TT\u0004.\u0016\u0005ILh\u001cDB\u0012\u0017\u0004,\u001cB\u0011Wxw\u001d\u0007H+";
        objectArray[78] = "Tj1yX\u0016D!{lc\u001bK<ijcK\u001f6rs\u0000KN<b\u0010";
        objectArray[79] = "0e\u0005svrjc_2Jjvn\u001fgJ(<2\n1*)faX\nq%k}\u0000iqtamc";
        objectArray[80] = "&!h/I<%zulwy0=i0\tn]yq:\u001bj-v>?\u0013\u0003&!h/I<%zulw";
        objectArray[81] = "3A\u0004*(0sZ\u0014N$c5\"S7zv\"CS {5I\u001d\u0000p:mwFRqv\u000e";
        objectArray[82] = "\u000f6>ZV\u007f\b9>G$\u01a45$6\tE7O!z\r\u001c";
        objectArray[83] = "p?_(_aw0_5-\u012bJ4_-\u0013?w J}";
        objectArray[84] = "\u0005>k\u00160E\u001d57\u0014VN\u000e 5J:|_aj\u0016n+\\#;A?[Sl>IV\u0010S;'N5\u0010\u000217-";
        objectArray[85] = ",C9#|\u0004#\f<+\u0015\u0010~Z83ut*Ef7~\u0015*Rgt\u0015";
        objectArray[86] = "\u00160\u00199I|\u0019\u007f\u001c1 wU&\r)[SH3\u0017U\u001fsG#\u001e%\u0010<B+wnY7\u0019(G>\u0018iEO";
        objectArray[87] = "^-\tV\u0015\u001a\u0005q\u0004E*\u000b\rk(LV\u0005\u0007q\u00144Q_Q~TRA\u0014\u001bko";
        objectArray[88] = "Q\u000e.\bF\u001c\nR#\u001by\u000b\u0003X\u000f\u0012\u0005\u0003\bR3j\u0003R\t\fy\u000f\u0003XRMHQI\u0005\u001dW+Q\u0018\u000f\r4";
        objectArray[89] = "SS/\ff?GF\u007f2\u024c\u0002OH(Vc<\u000fS82";
        objectArray[90] = "\u0019;\n3uK\u001e4\n.\u0007\u023a#:\u0018nw\u0014M9Kny";
        objectArray[91] = "%\u0011Mp@.#\nS0+\u0006\u000e<zSg\n\u0012kPs[>#\u0002VhE~";
        objectArray[92] = "H\\\u0005o\u0010m^O\u0006zv2MN\u0001g!e\u0013\u0019Y\u000b\u00137\u0017AToH=Q\\";
        objectArray[93] = "\u0017W]+`\u0018\u0010X]6\u0012\u0151-TA>tF\u0010\u0006\u0014{v";
        objectArray[94] = "x\tee\u001a^#\b <fDv\u000b3]Y]q\u00027-V\u0012t\n^";
        objectArray[95] = "%\u0019Z|$Wd\u001cH|\u001f\f'(_az\u001c\\ZFbs\u0004,U\tg{mg\u001c\u0002<x]7]\\`\u001f";
        objectArray[96] = "\u000fWT,|lOLDH~)8QB4nRNM\u0001xxb\u001e\f_$\u001f";
        objectArray[97] = "H\u0004>eV\u0006GK;m?\f\u001a\u00034`T\u001bwJ3hUFL\u0007i3\\vF\u00181c\u000fM\u000bBjj?I\b\u0015<`OFG\u00104\t";
        objectArray[98] = "rg?*\u0019\u0002g\"$%u\u0451\u000eg=9\u0018V6rx\"\u0017";
        objectArray[99] = "-\u0015{fHbs\u0015yz)&/C&bU18w*eU=$C<\u0019F:%\u0014=g[c\u007f\u0013G\"\u0019;0O$\"H1 ,";
        objectArray[100] = "];@\u000e\t\rZ4@\u0013{\u0253gmAYKRW=\u0000\u0007\u00175\\f_\u0010\u0018V\\7U\u0000{";
        objectArray[101] = "X;\\S\t\\\u0003gQ@6E\u0000JZXPM\u000b\u0001Z]DA_\u007fJ\b\u0006Of?\u0000WT\u001d\u0018d\\ZG\"";
        objectArray[102] = "CKbMD\u000bYN=\u0001|^\\@{\u001c\u00060YKx\u0003E]RF9\u0012|NRA;IGTW\u001ewq";
        objectArray[103] = "tA(yi\u0018q\r, \u0019\u0018fJzd\u0019Y;Ve{zYj\\u\u0018";
        objectArray[104] = "RjCBBNUeC_0\u0471h8D@\\\u001f\u00187\u000bETvS7\\\\S\u0015SfVL0";
        objectArray[105] = "UnlB+!Ral_Y\u0544os{\u001f8fW`)\u0012?\u0019";
        objectArray[106] = "\u0017&I!r{\u001d*\u001c:\tp\u001b*;>mrv4\u0005$5d\t/\u0004-c\u001f";
        objectArray[107] = "\tP\"\u0002s[\u000e_\"\u001f\u0001\u020d3\u0003`\bc\\MX<\u0005p";
        objectArray[108] = "w\u0002\u0017:t\u0003p\r\u0017'\u0006\u03e7M\u000b\u0000)t\u0002 \u0000\rhe;r\u0010\u0001:oK}_\u00042\u0006";
        objectArray[109] = "\u0002\n+\u0018\u007fpY\u000bnA\u0003a\u001c\u0010yDx\fZ\u0007.Q`2\u0001U/\u001d\u00037\u001cV G3g]\b| ";
        objectArray[110] = "68M\u0015\u0010?17M\bb\u04e9\fk\u000f\u001f\u00008r0S\u0012\u0013";
        objectArray[111] = "cYF3\u0015\u0006`\u001bT0o\u000fv]nc\u000b\tg@Sh*\t}H[c\u0015`b]W~TZ#XE~o";
        objectArray[112] = "d:m\f\u0007tn68\u0017|[B\f\u001f33GI\u000b\u000b?7LB\u0010\u0000r\u0007wc1oM\u0004,~r";
        objectArray[113] = "\u007f',1A\u0017%!vp}\u0019')-7;\u001d<\t+.\u0010\u000bCq .\u0004L$+&tEp";
        objectArray[114] = "\u0014To{\u0006`\u001fY.j?d\u0016W\u0010mPr\u0002\u0002}f]3\u0013;tf@\u007fIV\u007fk\u0001np";
        objectArray[115] = "*+',K\u00152 {.-\u001e!5ypA,pt&-\u001c{s6w{D\u000b|yrs-@|.ktN@-${\u0017";
        objectArray[116] = "\u0002Z\u0018VJ\u0011\u0005U\u0018K8\u03b28\fP]JJ[\f\u0001WZ)";
        objectArray[117] = "i\u00024\u0002h.2\br\u001fY$m\u0004k\f\u000eq=U3`?(2Ri\u000e'#nP";
        objectArray[118] = "\u0016\u001b\u001a\u0018\u0019W\u0011\u0014\u001a\u0005k\u0382,O\u001bE\u0013\u0004MO\fDP";
        objectArray[119] = "^oc<\u007f\fQ f4\u0016\u0017\u0006vq9w\u001a\u001a\u0010<3w\u0016Q+qi,\u001fa+tk&\u001bQ{55z|";
        objectArray[120] = ".f\u001e\b)Ir}F\u0005F\\#\u0016FG&].'PT%H";
        objectArray[121] = "i\u001d\u00136\u0001t(\u0018\u00016:/k/\n'W(|aO9T\"y\u0011@vQ*\u0010Z\t}\n) \nH#VN";
        objectArray[122] = "3\rv)!k4\u0002v4S:\tQ|{:mwQa$/S8\u00120,m-8\u000fo9S";
        objectArray[123] = "-:h\f\u00001*2+X}08,2U\u0011\u0002oal\f}22kjN\u0001i3.32";
        objectArray[124] = "&\u001a_\u0013~:aJU[\u001b&4TQ#}<Y\u001dTSc+8\u001dCR @`]\u001c\u001ap!`J\u001dY\u001b";
        Object[] objectArray2 = objectArray;
        objectArray[125] = "v}hJ\n*qrhWx\u0573L,z@\u0001.+v|\u001a@";
    }

    private static Class calcClass_551(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerInfoUtil.calcInt_740(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerInfoUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1653(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1654(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1655(long l, long l2) {
        int n = PlayerInfoUtil.calcInt_740(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerInfoUtil.calcClass_551(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerInfoUtil.calcClass_551(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerInfoUtil.calcField_1653(clazz3, string2, clazz2)) != null) {
                    PlayerInfoUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerInfoUtil.calcField_1654(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerInfoUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerInfoUtil.calcClass_551(742497321626177L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1653(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1654(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1655(long l, long l2) {
        int n = PlayerInfoUtil.calcInt_740(l, l2);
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
                clazz3 = PlayerInfoUtil.calcClass_551(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerInfoUtil.calcClass_551(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerInfoUtil.calcMethod_1653(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerInfoUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerInfoUtil.calcClass_551(742497321626177L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerInfoUtil.calcMethod_1654(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerInfoUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerInfoUtil.calcClass_551(742497321626177L, 0L);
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

    private static MethodHandle calcMethodHandle_551(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Y' || c == 'Q' || c == '\u00ed' || c == 'y') {
                field = PlayerInfoUtil.calcField_1655(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Y' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ed' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerInfoUtil.calcMethod_1655(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_738(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerInfoUtil.calcMethodHandle_551(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_830(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerInfoUtil.class, "calcObject_737", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerInfoUtil.class, "calcObject_738", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

