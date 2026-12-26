/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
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
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.GreeterMode;
import org.rusherhack.client.impl.GreeterMode2;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class EventPlayerConnectionUtil
extends ToggleableModule {
    private final NumberSetting<Float> numberSetting;
    private File file;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final EnumSetting<GreeterMode2> enumSetting;
    private final WeakHashMap<String, EventPlayerConnection$Action> weakHashMap;
    private File file_1;
    private final EnumSetting<GreeterMode> enumSetting_1;
    private final Timer timer;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventPlayerConnection(EventPlayerConnection var1_1) {
        block19: {
            block21: {
                block20: {
                    block17: {
                        block18: {
                            var2_2 = EventPlayerConnectionUtil.longValue ^ 9802388987444L;
                            var4_3 = PlayerInfoUtil.getString_4();
                            var5_4 = this;
                            v0 = var1_1;
                            var1_1 = v0.getAction();
                            this = v0.getName();
                            v1 = StringUtil.method_57179((String)this);
                            if (var4_3 == null) {
                                if (!v1) {
                                    return;
                                }
                                v1 = ((GreeterMode2)var5_4.enumSetting.getValue()).equals((Object)GreeterMode2.FRIENDS);
                            }
                            if (var4_3 == null) {
                                if (v1) {
                                    v1 = RusherHackAPI.getRelationManager().isFriend(this);
                                    if (var4_3 == null) {
                                        if (!v1) {
                                            return;
                                        } else {
                                            ** GOTO lbl-1000
                                        }
                                    }
                                } else lbl-1000:
                                // 3 sources

                                {
                                    v1 = var5_4.weakHashMap.containsKey(this);
                                }
                            }
                            if (var4_3 == null) {
                                if (v1) {
                                    v1 = var5_4.weakHashMap.get(this).equals(var1_1);
                                    if (var4_3 == null) {
                                        if (v1) {
                                            return;
                                        } else {
                                            ** GOTO lbl-1000
                                        }
                                    }
                                } else lbl-1000:
                                // 3 sources

                                {
                                    v1 = (Boolean)var5_4.booleanSetting.getValue();
                                }
                            }
                            if (var4_3 != null) break block17;
                            if (!v1) break block18;
                            v1 = var1_1.equals((Object)EventPlayerConnection$Action.LEAVE);
                            if (var4_3 != null) break block17;
                            if (!v1) break block18;
                            v2 = var5_4;
                            v3 = v2;
                            v2.doString_5(this, v2.file_1);
                            break block19;
                        }
                        v1 = (Boolean)var5_4.booleanSetting_1.getValue();
                    }
                    if (var4_3 != null) break block20;
                    if (!v1) break block21;
                    v1 = var1_1.equals((Object)EventPlayerConnection$Action.JOIN);
                }
                if (v1) {
                    v4 = var5_4;
                    v4.doString_5(this, v4.file);
                }
            }
            v3 = var5_4;
        }
        v3.weakHashMap.put(this, (EventPlayerConnection$Action)var1_1);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void doString_5(String var1_2, File var2_3) {
        block11: {
            var3_4 = EventPlayerConnectionUtil.longValue ^ 25943503557920L;
            var5_5 = PlayerInfoUtil.getString_4();
            v0 = this;
            this = var2_3;
            v1 = var2_3 = v0;
            if (var5_5 != null) ** GOTO lbl18
            if (!((GreeterMode)v1.enumSetting_1.getValue()).equals((Object)GreeterMode.OFF)) break block11;
            v2 = var2_3;
            v3 = v2;
            v4 = v2;
            if (var5_5 == null) {
                if (!v3.timer.passed(((Float)v4.numberSetting.getValue()).floatValue() * 1000.0f)) {
                    return;
                } else {
                    ** GOTO lbl15
                }
            }
            ** GOTO lbl20
        }
        try {
            v1 = var2_3;
lbl18:
            // 2 sources

            v3 = v1;
            v4 = v1;
lbl20:
            // 2 sources

            this = super.calcString_995(var1_2, (File)this);
            switch (((GreeterMode)v4.enumSetting_1.getValue()).ordinal()) {
                case 0: {
                    var6_6 = Globals.Minecraft;
                    var9_7 = var6_6.player;
                    var13_8 = this;
                    var12_9 = var9_7.connection;
                    var12_9.method_45729((String)var13_8);
                    v5 = var2_3;
                    break;
                }
                case 1: {
                    ChatUtils.print((Component)Component.method_43470((String)this).method_27692(ChatFormatting.GRAY));
                    v5 = var2_3;
                    break;
                }
                case 2: {
                    var2_3.sendNotification(NotificationType.INFO, (String)this, var1_2.hashCode());
                }
                default: {
                    v5 = var2_3;
                }
            }
            v5.timer.reset();
            return;
        }
        catch (Throwable var0_1) {
            return;
        }
    }

    private String calcString_995(String string, File object) {
        Object object2;
        block2: {
            String string2;
            long l = longValue ^ 0x68207FED5E12L;
            EventPlayerConnectionUtil eventPlayerConnectionUtil = object3;
            Object object3 = object;
            object = eventPlayerConnectionUtil;
            object3 = new FileInputStream(((File)object3).getAbsolutePath());
            object3 = new DataInputStream((InputStream)object3);
            object3 = new BufferedReader(new InputStreamReader((InputStream)object3));
            String string3 = PlayerInfoUtil.getString_4();
            ArrayList<String> arrayList = new ArrayList<String>();
            object2 = object3;
            while ((string2 = ((BufferedReader)object2).readLine()) != null) {
                long cfr_ignored_0 = 0x313FD94C579C42D1L ^ l;
                string2 = string2.replaceAll("!p", string);
                object2 = object3;
                arrayList.add(string2);
                if (string3 == null) {
                    continue;
                }
                break block2;
            }
            ((BufferedReader)object3).close();
            ArrayList<String> arrayList2 = arrayList;
            ArrayList<String> arrayList3 = arrayList;
            object2 = arrayList3.get(new Random().nextInt(arrayList3.size()));
        }
        return (String)object2;
    }

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        long l = longValue ^ 0x47FF7B5D92ECL;
        EventPlayerConnectionUtil eventPlayerConnectionUtil = object2;
        Object object2 = object;
        object = eventPlayerConnectionUtil;
        ((EventPlayerConnectionUtil)object).weakHashMap.clear();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public EventPlayerConnectionUtil() {
        EventPlayerConnectionUtil eventPlayerConnectionUtil;
        EventPlayerConnectionUtil eventPlayerConnectionUtil2;
        block7: {
            long l = longValue ^ 0xBC72358F615L;
            eventPlayerConnectionUtil2 = file;
            long cfr_ignored_0 = 0x2832D878DB2F4B35L ^ l;
            long cfr_ignored_1 = 0x213873A784802033L ^ l;
            super("Greeter", "Send a message when players join or leave the server", ModuleCategory.CHAT);
            EventPlayerConnectionUtil eventPlayerConnectionUtil3 = eventPlayerConnectionUtil2;
            long cfr_ignored_2 = 0x460C14D6604F256AL ^ l;
            long cfr_ignored_3 = 0x37A4E46227CD21A8L ^ l;
            eventPlayerConnectionUtil2.enumSetting_1 = new EnumSetting<GreeterMode>("ClientSide", "Whether the messages should be written locally or in public game chat", GreeterMode.CHAT);
            EventPlayerConnectionUtil eventPlayerConnectionUtil4 = eventPlayerConnectionUtil2;
            long cfr_ignored_4 = 0x1689DD76583E8911L ^ l;
            eventPlayerConnectionUtil3.enumSetting = new EnumSetting<GreeterMode2>("Filter", GreeterMode2.ALL);
            EventPlayerConnectionUtil eventPlayerConnectionUtil5 = eventPlayerConnectionUtil2;
            long cfr_ignored_5 = 0x24F75B54EE3DDB27L ^ l;
            eventPlayerConnectionUtil2.booleanSetting_1 = new BooleanSetting("Joins", (4 ^ 5) != 0);
            EventPlayerConnectionUtil eventPlayerConnectionUtil6 = eventPlayerConnectionUtil2;
            long cfr_ignored_6 = 0x72EEF738A89E8BF9L ^ l;
            eventPlayerConnectionUtil2.booleanSetting = new BooleanSetting("Leaves", 3 >> 1);
            EventPlayerConnectionUtil eventPlayerConnectionUtil7 = eventPlayerConnectionUtil2;
            long cfr_ignored_7 = 0x496C523183D00BCFL ^ l;
            eventPlayerConnectionUtil2.numberSetting = new NumberSetting<Float>("Delay", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(10.0f)).setVisibility(() -> {
                long l = longValue ^ 0x7F8933D4374BL;
                if (this.enumSetting_1.getValue() != GreeterMode.OFF) {
                    return (3 & 5) != 0;
                }
                return false;
            });
            EventPlayerConnectionUtil eventPlayerConnectionUtil8 = eventPlayerConnectionUtil2;
            eventPlayerConnectionUtil8.weakHashMap = new WeakHashMap();
            EventPlayerConnectionUtil eventPlayerConnectionUtil9 = eventPlayerConnectionUtil2;
            eventPlayerConnectionUtil8.timer = new Timer();
            String string = PlayerInfoUtil.getString_4();
            try {
                BufferedWriter bufferedWriter;
                long cfr_ignored_8 = 0x55C0BFD05760DAD7L ^ l;
                File file = RusherHackAPI.getConfigPath().resolve("greeter").toFile();
                file.mkdirs();
                EventPlayerConnectionUtil eventPlayerConnectionUtil10 = eventPlayerConnectionUtil2;
                long cfr_ignored_9 = 0x6293495AB236D679L ^ l;
                eventPlayerConnectionUtil2.file = new File(file, "JoinMessages.txt");
                boolean bl = eventPlayerConnectionUtil2.file.exists();
                if (string == null) {
                    if (!bl) {
                        eventPlayerConnectionUtil2.file.createNewFile();
                        bufferedWriter = new BufferedWriter(new FileWriter(eventPlayerConnectionUtil2.file));
                        long cfr_ignored_10 = 0x402C5605CE97BF4EL ^ l;
                        bufferedWriter.write(ContextAction.calcString_94("9L\u001dE\u001e\u0005Q\b\u0001${~\u0014E\u0012F\u001cL]\tPY|#6[\u0014L\u0005@\u001fN\u0002\u0005Q\b\u0001"));
                        bufferedWriter.close();
                    }
                    eventPlayerConnectionUtil = eventPlayerConnectionUtil2;
                    long cfr_ignored_11 = 0x45F7DBF701FA88FL ^ l;
                    eventPlayerConnectionUtil2.file_1 = new File(file, "LeaveMessages.txt");
                    if (string != null) break block7;
                    bl = eventPlayerConnectionUtil.file_1.exists();
                }
                if (!bl) {
                    eventPlayerConnectionUtil2.file_1.createNewFile();
                    bufferedWriter = new BufferedWriter(new FileWriter(eventPlayerConnectionUtil2.file_1));
                    long cfr_ignored_12 = 0x66278458F468573AL ^ l;
                    bufferedWriter.write(ContextAction.calcString_94("6F\u001eM\u0013P\u0014\u0005Q\b\u0001${k\bL]\tPY|#2P\u0010\u0005Q\b\u0001"));
                    bufferedWriter.close();
                }
            }
            catch (Throwable throwable) {
                long cfr_ignored_13 = 0x45A5F26B492E87F1L ^ l;
                Object[] objectArray = new Object[3 & 5];
                objectArray[3 >> 2] = throwable;
                eventPlayerConnectionUtil2.getLogger().error("Failed to generate Greeter files", objectArray);
            }
            eventPlayerConnectionUtil = eventPlayerConnectionUtil2;
        }
        Setting[] settingArray = new Setting[5];
        settingArray[3 >> 2] = eventPlayerConnectionUtil2.enumSetting_1;
        settingArray[4 ^ 5] = eventPlayerConnectionUtil2.enumSetting;
        settingArray[2] = eventPlayerConnectionUtil2.booleanSetting_1;
        settingArray[3] = eventPlayerConnectionUtil2.booleanSetting;
        settingArray[4] = eventPlayerConnectionUtil2.numberSetting;
        eventPlayerConnectionUtil.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                EventPlayerConnectionUtil.longValue = VectorUtil.calcUtil3_2(-122161561298011404L, -8644558080047094647L, MethodHandles.lookup().lookupClass()).calcLong_10(277736140045112L);
                EventPlayerConnectionUtil.listOfObject = new Object[122];
                EventPlayerConnectionUtil.listOfString_2 = new String[122];
                EventPlayerConnectionUtil.doVoid_982();
                EventPlayerConnectionUtil.map = new HashMap<K, V>(13);
                var0 = EventPlayerConnectionUtil.longValue ^ 41126260637493L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[15];
                var7_4 = 0;
                var6_5 = "`\u00b8\u00f0\u000f\u0094T\u009d\u009cb\u00bb\u00f1\np\u0090'\u0006@\u001f-@\u00a1\u0005\u00a0?\u00e8\u00d0\u00d9\u0005\u00da\u00fdG1\u0092'\u00ac%>\u00f6\u00cf\u0010\u00f1D\u0094\u00c1\u00c4\u00fd4N\u00b88\u00ca\u00c3\u0099\u00ae`\u00d2\u001c\u00eb\u00e7\t\u00a4K\\\u00f4\u0080\u0014\u00a75\r\u00aeR\u00bdm\u00d6#\u009c\u00c3\u001f\u00d35\u00e5(\u00ba\u00ae\u0010\u00c3\u00c4/\u00d9\u00c6\u007f\u00ae\u008dm\u001e$B\u00c4\u0019\u0004\u00d1\u0002\u00b8\u0080;\u007f\u00d95\u00c1\u00fb\u00d3\u00a8u\u00e4\u008f:/\u00f8\u00b14f\u00048\u000b(VCD\u0002\u0099\u00e7|#\u0087y.\u008b\u000e\u0084\u00ea)\u00b7\u00a4A\u009c\u0002\u00956\u00f7\u00c4\u00d8\u00c7NoH\u0091j\u0097\u00c1S\u00d3\u00b78\u00c4\u00f0\u00aa\u00ea\u00cb$\u0014\u00b25\u00a5\u00aa\u00daC\u00d4R\u00d6 \u0001\u00fbN\u00c0z\u0093'`i\u00b6\nc\u00b2\u0011\u00da\b\u00ads\u00bf\u00a5\u00e3\u00b7O\u00b8\u00a5\u00b1\u00d4\u00eb\ts`\u0004\u0010kF\u00cf\u0090}\u00d5\u0098M'-\u00da\u00dc;F\u00b8\u0013X\u00ce\u00d7\u0091\u0018R_\u009b\u00a8\u00943\u00ce\u0081v\u00c9\u0081\u00d4\u0084\u00e3Y\f\u00e4^\u0081\u001e\u00b9]\u00d7yD\u0085-*\u00d7hi\u00ab\u00a4\u0087\u0001\u007f\u001c\u00c3l\u00f6\u001c\t\u00fb\u00f4\u00197\u00b6\u000e\u00c4\u001cm\u00bf\u0017\u001dd\u0002\u00e1(\u00bd\u00c5\u00a2\u00ad\u009f:>\u00ed\u007f!\u00f5\u007f\u0000\u0016\u008fk\u00d7\u00ff\u00db\u00e4\u00f6\u00c4;\u00e9J\u0084@igIzLm\u00fe\u0084\u00a0\u00a8_X\u0091\u00e4&})\bF\u000eag\u00fa\u00f8\u0002\u0098\r\u008fl\u00e4\u00b0\u0093\u00a4\u0083\u0001?\u0080\u00ca\u00afy\u00ed\u00ed\u009a\u000e\u00f8\u00a5(~3\u008d&\u00e2\u00fd\u00ed\u008b\u0003Zn\u0091:\u00a1G\u00b2\t\u0010A\u00bdC_&\u009fY8\u00aa\u00f4)\u0091\u00be\u00a2\u00bcc\u0010\u0084\u00a0\u0010x\u00d3\u0006\u00ab\u00f1\u00b7\u001a\u00bc~D\u00b6\u0088\u008ap\u00c1Uy\u00a0\u001f;\u00c5B\u00f6\u00fe\u00ff'\u009e\u009c\u00854S\u00d6\u00daf\u00d0e\u00f3\u00cd\u00ab\u00e1\u001b\u00a08BBUk\u0080\u00b6;O\u00e13I\u00c0mh?w\"jxh\u00c7\u0089\u00db\u00da\u00c7\u0003\u009cr\u0082\u001f\u0000\u0006\u0088N\u00a0(\u0090\u0080\u00e8\u00cd\u00a8p\u00f8}\u001c\u001e^\u001d\u00d3\u00b9\u0005-\u000e5pm\u0099\u00fb\u00e9\u0089\\\u0001s\u00133\u00d1\u00cb\u008ai\u0004\u00c7\u00c6,\u00b8k\u008d\u001cA\u00dfYh\u008e5\u0010Sn\u0000P\u00e7\t\u008d\u009b\u00f8G\u00dc6\u00ba#xe(\u00e4\u00a0\u00ce\u00a3\u00ba\u00d9{\u0097[T\n\u00bf\\/\u00d7\u00a1\u00c1\u00abY\u007f[m\u0015\u00d3nd\f\u00f2\u00d6.\u008br`U\u00d7\u000b\u00a4\"\u00e0\u00e1";
                var8_6 = "`\u00b8\u00f0\u000f\u0094T\u009d\u009cb\u00bb\u00f1\np\u0090'\u0006@\u001f-@\u00a1\u0005\u00a0?\u00e8\u00d0\u00d9\u0005\u00da\u00fdG1\u0092'\u00ac%>\u00f6\u00cf\u0010\u00f1D\u0094\u00c1\u00c4\u00fd4N\u00b88\u00ca\u00c3\u0099\u00ae`\u00d2\u001c\u00eb\u00e7\t\u00a4K\\\u00f4\u0080\u0014\u00a75\r\u00aeR\u00bdm\u00d6#\u009c\u00c3\u001f\u00d35\u00e5(\u00ba\u00ae\u0010\u00c3\u00c4/\u00d9\u00c6\u007f\u00ae\u008dm\u001e$B\u00c4\u0019\u0004\u00d1\u0002\u00b8\u0080;\u007f\u00d95\u00c1\u00fb\u00d3\u00a8u\u00e4\u008f:/\u00f8\u00b14f\u00048\u000b(VCD\u0002\u0099\u00e7|#\u0087y.\u008b\u000e\u0084\u00ea)\u00b7\u00a4A\u009c\u0002\u00956\u00f7\u00c4\u00d8\u00c7NoH\u0091j\u0097\u00c1S\u00d3\u00b78\u00c4\u00f0\u00aa\u00ea\u00cb$\u0014\u00b25\u00a5\u00aa\u00daC\u00d4R\u00d6 \u0001\u00fbN\u00c0z\u0093'`i\u00b6\nc\u00b2\u0011\u00da\b\u00ads\u00bf\u00a5\u00e3\u00b7O\u00b8\u00a5\u00b1\u00d4\u00eb\ts`\u0004\u0010kF\u00cf\u0090}\u00d5\u0098M'-\u00da\u00dc;F\u00b8\u0013X\u00ce\u00d7\u0091\u0018R_\u009b\u00a8\u00943\u00ce\u0081v\u00c9\u0081\u00d4\u0084\u00e3Y\f\u00e4^\u0081\u001e\u00b9]\u00d7yD\u0085-*\u00d7hi\u00ab\u00a4\u0087\u0001\u007f\u001c\u00c3l\u00f6\u001c\t\u00fb\u00f4\u00197\u00b6\u000e\u00c4\u001cm\u00bf\u0017\u001dd\u0002\u00e1(\u00bd\u00c5\u00a2\u00ad\u009f:>\u00ed\u007f!\u00f5\u007f\u0000\u0016\u008fk\u00d7\u00ff\u00db\u00e4\u00f6\u00c4;\u00e9J\u0084@igIzLm\u00fe\u0084\u00a0\u00a8_X\u0091\u00e4&})\bF\u000eag\u00fa\u00f8\u0002\u0098\r\u008fl\u00e4\u00b0\u0093\u00a4\u0083\u0001?\u0080\u00ca\u00afy\u00ed\u00ed\u009a\u000e\u00f8\u00a5(~3\u008d&\u00e2\u00fd\u00ed\u008b\u0003Zn\u0091:\u00a1G\u00b2\t\u0010A\u00bdC_&\u009fY8\u00aa\u00f4)\u0091\u00be\u00a2\u00bcc\u0010\u0084\u00a0\u0010x\u00d3\u0006\u00ab\u00f1\u00b7\u001a\u00bc~D\u00b6\u0088\u008ap\u00c1Uy\u00a0\u001f;\u00c5B\u00f6\u00fe\u00ff'\u009e\u009c\u00854S\u00d6\u00daf\u00d0e\u00f3\u00cd\u00ab\u00e1\u001b\u00a08BBUk\u0080\u00b6;O\u00e13I\u00c0mh?w\"jxh\u00c7\u0089\u00db\u00da\u00c7\u0003\u009cr\u0082\u001f\u0000\u0006\u0088N\u00a0(\u0090\u0080\u00e8\u00cd\u00a8p\u00f8}\u001c\u001e^\u001d\u00d3\u00b9\u0005-\u000e5pm\u0099\u00fb\u00e9\u0089\\\u0001s\u00133\u00d1\u00cb\u008ai\u0004\u00c7\u00c6,\u00b8k\u008d\u001cA\u00dfYh\u008e5\u0010Sn\u0000P\u00e7\t\u008d\u009b\u00f8G\u00dc6\u00ba#xe(\u00e4\u00a0\u00ce\u00a3\u00ba\u00d9{\u0097[T\n\u00bf\\/\u00d7\u00a1\u00c1\u00abY\u007f[m\u0015\u00d3nd\f\u00f2\u00d6.\u008br`U\u00d7\u000b\u00a4\"\u00e0\u00e1".length();
                var5_7 = 16;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = EventPlayerConnectionUtil.calcString_996(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "<\u00c7r\u00dck\u00b2\u00eb\u0095\u009f\b\u008f\n\u00f1R\u00a9\u00eb\u0010\u00ab\u0010\u00c2\u00be\u00ac\u00f6\u0086\u00e0\u000e\u00d9W\u0000\u00ce>c\u000e";
                    var8_6 = "<\u00c7r\u00dck\u00b2\u00eb\u0095\u009f\b\u008f\n\u00f1R\u00a9\u00eb\u0010\u00ab\u0010\u00c2\u00be\u00ac\u00f6\u0086\u00e0\u000e\u00d9W\u0000\u00ce>c\u000e".length();
                    var5_7 = 16;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = EventPlayerConnectionUtil.calcString_996(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        EventPlayerConnectionUtil.listOfString = var9_3;
        EventPlayerConnectionUtil.listOfString_1 = new String[15];
        EventPlayerConnectionUtil.listOfString[14] = "V\u0099dl\u0082\u00f9\u00ee\u00ab";
        EventPlayerConnectionUtil.listOfString_2[2] = "java/lang/Void";
        EventPlayerConnectionUtil.listOfString_2[16] = "java/lang/Integer";
        EventPlayerConnectionUtil.listOfString_2[18] = "java/lang/Double";
        EventPlayerConnectionUtil.listOfString_2[19] = "java/lang/Boolean";
        EventPlayerConnectionUtil.listOfString_2[26] = "java/lang/Float";
    }

    private static Throwable calcThrowable_36(Throwable throwable) {
        return throwable;
    }

    private static String calcString_996(byte[] byArray) {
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

    private static String calcString_997(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3DDB;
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
            EventPlayerConnectionUtil.listOfString_1[n2] = EventPlayerConnectionUtil.calcString_996(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1231(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EventPlayerConnectionUtil.calcString_997(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1404(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1224(long l, long l2) {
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
            case 0 -> 1;
            case 1 -> 48;
            case 2 -> 15;
            case 3 -> 19;
            case 4 -> 40;
            case 5 -> 47;
            case 6 -> 54;
            case 7 -> 14;
            case 8 -> 62;
            case 9 -> 8;
            case 10 -> 37;
            case 11 -> 33;
            case 12 -> 41;
            case 13 -> 42;
            case 14 -> 5;
            case 15 -> 21;
            case 16 -> 55;
            case 17 -> 49;
            case 18 -> 36;
            case 19 -> 10;
            case 20 -> 12;
            case 21 -> 53;
            case 22 -> 50;
            case 23 -> 9;
            case 24 -> 11;
            case 25 -> 26;
            case 26 -> 51;
            case 27 -> 29;
            case 28 -> 25;
            case 29 -> 22;
            case 30 -> 18;
            case 31 -> 27;
            case 32 -> 44;
            case 33 -> 52;
            case 34 -> 43;
            case 35 -> 6;
            case 36 -> 7;
            case 37 -> 32;
            case 38 -> 13;
            case 39 -> 38;
            case 40 -> 58;
            case 41 -> 0;
            case 42 -> 57;
            case 43 -> 39;
            case 44 -> 2;
            case 45 -> 45;
            case 46 -> 35;
            case 47 -> 56;
            case 48 -> 4;
            case 49 -> 59;
            case 50 -> 28;
            case 51 -> 30;
            case 52 -> 3;
            case 53 -> 17;
            case 54 -> 23;
            case 55 -> 60;
            case 56 -> 20;
            case 57 -> 31;
            case 58 -> 63;
            case 59 -> 24;
            case 60 -> 61;
            case 61 -> 16;
            case 62 -> 34;
            default -> 46;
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
        EventPlayerConnectionUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_982() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0017K\u000e<\u0017^\u000bQ\f`\rJ\u001bRGq\tB\u001dW\u001d<\fF\bUG\u04cd";
        objectArray[1] = "5\u0013^k\nb+\u001bD$sr>\u0019`kW\u007f\u0012\u0013X";
        objectArray[2] = Void.TYPE;
        EventPlayerConnectionUtil.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u00128\tk\n|\u00128\u001e7\u0006s\bs\u001e)\u0006f\u000f\u0002HwR%";
        objectArray[4] = "B\u001bO\"O\u0016B\u001bX~C\u0019XPX`C\f_!\n>\u0016";
        objectArray[5] = "'A\u001d\u0003\u0000(,N\fL}0?I\u0005\u0005";
        objectArray[6] = "(DK\rnb-\u000b{\u0005,n";
        objectArray[7] = "7&f\u0001Ly7&q]@v-mqC@c*\u001c!\u001e\u0011";
        objectArray[8] = "\u0007>u%[\t\u0007>byW\u0006\u001dubgW\u0013\u001a\u00046?\u0000";
        objectArray[9] = "2@DYVc.ZF\u0005Lw>Y\r\u0014Kd8\u001cP\u0012Pb4\\DYws)FJ\u0019C";
        objectArray[10] = "3\u000b\u0004g7c8\u0004\u0015(Vm3\u000f\u0011r";
        objectArray[11] = "\\S,\u000bTd@I.WNpPJeFIcV\u000f8@ReZO,\u000bhd^C.WutGU\"KA";
        objectArray[12] = "-\u00009\n]\u00131\u001a;VG\u0007!\u0019pGC\u000f'\u001c*\nF\u000b2\u001ep\u020d";
        objectArray[13] = "5wvFV;)mt\u001aL/9n?\u000bK<?+b\rP:3kvFa /hB\rP:3kv";
        objectArray[14] = ";c@\u0010g*'yBL}>7z\t]y61\u007fS\u0010|2$}\t\u046a";
        objectArray[15] = "\n\".KaU\n\"9\u0017mZ\u0010i9\tmO\u0017\u0018lV8";
        objectArray[16] = Integer.TYPE;
        EventPlayerConnectionUtil.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "%\u0006\u00000\u0012_9\u001c\u0002l\bK)\u001fI}\u000fX/Z\u0012j\tF9Z3w\rO8";
        objectArray[18] = Double.TYPE;
        EventPlayerConnectionUtil.listOfString_2[18] = "java/lang/Double";
        objectArray[19] = Boolean.TYPE;
        EventPlayerConnectionUtil.listOfString_2[19] = "java/lang/Boolean";
        objectArray[20] = "\u0005QTg\u007f*\u000e^E(\u0005.\u001d_Ug3*\n";
        objectArray[21] = "\u0002\b\t2Hd\u001e\u0012\u000bnRp\u000e\u0011@\u007fVx\b\u0014\u001a2[a\u0004T\u001bhS}\u001eT-t[e8\u000e\u0007pI";
        objectArray[22] = "9{Q9\u001eA9{Fe\u0012N#0F{\u0012[$A\u0017\"E\u0019";
        objectArray[23] = "\u000e$8\u0011\">\u0012>:M8*\u0002=q\\<\"\u00048+\u00111;\bx9Z1?\u0014$:\u0011=$\u0005#3Z~\u0006\u000e2*S5";
        objectArray[24] = "\u0002W$?Hr\u001eM&cRf\u000eNmrUu\b\u000b-~Nn\u000bL pNn\u0002Km_Us\u0004C*r[s\u0004J-ECw\b";
        objectArray[25] = "C\\z\u001a]*HSkU5*F\\x";
        objectArray[26] = Float.TYPE;
        EventPlayerConnectionUtil.listOfString_2[26] = "java/lang/Float";
        objectArray[27] = "qOWS\u00041mUU\u000f\u001e%}V\u001e\u001e\u001a-{SDS\u00174w\u0013w\u0011\u0019&\u007fQC";
        objectArray[28] = ":[8\u0013\u0005\b&A:O\u001f\u001c6Bq^\u0018\u000f0\u0007,X\u0003\t<G8\u00135\u0012:E:\\\u0019.0]+T\u0019\u001a";
        objectArray[29] = "n>q?n m0)8)\"aqW?4&";
        objectArray[30] = "z3\u0014w\u0012yf)\u0016+\bmv*]:\u000f~po\u001f6\u0007k|/\u0014w)@z&\u0014<\u0012";
        objectArray[31] = "W4LC^\u0015~\rPY\\Id\u0019@Z\u0017Xc\nF\u001fJ^x\fJ_^\u0015_\u001dWEPUkC";
        objectArray[32] = "J3\u0003RLMO|7F\u0004BE \u0010W5VI&\u0010A";
        objectArray[33] = "i4\u001c\u007f`\u0010u.\u001e#z\u0004e-U2~\fc(\u000f\u007fs\u0015oh\u001d4s\u0011s4\u001e\u007f\u007f\nb3\u00174<(i\"\u000e=w&g2\u001e6}\u0017\u007f";
        objectArray[34] = "9=4\u0013{z%'6Oan5$}^f}3a?Rnh?!4\u0013@C9(";
        objectArray[35] = "\u0001w\u0015l\u0012<tW\u001ec\u0003s\u0015Y\u0015h\u0007)a";
        objectArray[36] = "\u00075\u0001@1_\u001b/\u0003\u001c+K\u000b,H\r/C\r)\u0012@*G\u0018+H\u0551";
        objectArray[37] = "\f&\u001aB0a\u0010<\u0018\u001e*u\u0000?S\u000f.}\u0006:\tB#d\nz/\u00191|\u0006&5\r!\u007f\"\u00044";
        objectArray[38] = "\u0002y&<u{\tv7s\u0019x\u0007t5<5";
        objectArray[39] = "\u0019\u000f\u0011IN&\u0005\u0015\u0013\u0015T2\u0015\u0016X\u0004P:\u0013\u0013\u0002I]#\u001fS\u0003\u000e\u0012$\u001f\u0013\u0012\bK}\u0015\u0012\u0018\u0013Y+\u0002S5\bR'\u0013\u0005\u0002&_'\u001f\u0012\u0018";
        objectArray[40] = "Z/\u00132\u0000yF5\u0011n\u001amV6Z\u007f\u001eeP3\u00002\u001baE1Z\u0160";
        objectArray[41] = "o#o\u0001 Wq+uNhWk!m\taL+\u0000v\u000fbGd,J\u0015~Ri+|\u0012";
        objectArray[42] = "<Ahy\u0000; [j%\u001a/0X!4\u001e'6]{y\u0013>:\u001dj!\u0017 '@!9\u0017:$\\}<\\\u000b%Va#\"\"2Jj%1!=]j4\u0006'<]+\u0016\u0011::\\a";
        objectArray[43] = "%ulc\u0011U9on?\u000bA)l%.\u000fI/i\u007fc\u0002P#)x4\u0010T/j%\u00041E&f\u007f$\fN\u0007fe,\u0004E8";
        objectArray[44] = "us\u0016}a2us\u0001!m=o8\u0001?m(hIQf8o";
        objectArray[45] = "t8,/G\u0018h\".s]\fx!ebY\u0004~$?/T\u001drd.wP\u0003o9eoP\u0019l%9j\u001b(m/%ue\u0001z3.sv\u0002u$.bA\u0004t$";
        objectArray[46] = "\u0000\u001d\u0007/lR\u001e\u0015\u001d`\u0003U\u0018\u001d\b\u0002+T\u001e";
        objectArray[47] = "S\u0017\u001c\u000e%$VX(\u001am+\\\u0004\u000f\u000bY(X\u0012\u000f\u001d";
        objectArray[48] = "\u001d\u001bk]5\u0013\u0003\u0013q\u0012I\u0007\u0019\u001erQ";
        objectArray[49] = "XR\u0013`\u0001DLW\u0005P\nM[2P4\\\u001cA\b\u000fkTB'\r\u000biYF\u001dRTa\u0007 ";
        objectArray[50] = "\u00009\u0019wh.\u0015sMj\u0003(\u0013es-gxCoIr8p\u001d\t\u001ft:,\u0014f\u000bhm\u007f\u007f";
        objectArray[51] = "]\u0010a2wzP\u0011alN.\u0002\u0007ys5K\r\r!d%$\u0019\u0011v7N";
        objectArray[52] = "0fg2]\u00120:tN\u01aer5l`1CCi\u007f*$$Nuz!w\u0015Ctz\u007fN\u001f\u001dt|}\u007fC\u000e>i\u001a";
        objectArray[53] = "KB*?Z%I\u0012j635\u0018WD=W'\u0018+%0\nf\u0013\u0011zo\u00028u";
        objectArray[54] = "U20v\u001fzUn#\n\u03ca\u001a[n {\u001c\"\u00199u2";
        objectArray[55] = "!jNO\u001fh;dXG\u007fq%AAQ\u0012\r~tY\u000eF<suYP\u007f";
        objectArray[56] = "k<fR\u001do}hkR%=ipSGJ=iv\u0017CYn<0'\u001d\u001bn4\f";
        objectArray[57] = "HN\u0013FJ8RSGC)~KG\u0002SE\u0006IY\u0005LKo@P\u001a])jD\u0005\u0014UF~XRG>";
        objectArray[58] = "V-Z5P^S,\u0002'iH\fxY:>\u001fU%\u0005VR\u001e\nv\u0004.W\u001fRd";
        objectArray[59] = "i\u0018e[I\u001biDv'Y{:BgFR\u0014f\u0011qL0\u0016h\u0002yE_J;\u0014s'";
        objectArray[60] = "<m\u0002>_c/,Sf'u\"vYjNy\u001bxYzJ\u001f)w\u0004jLp=kS9'";
        objectArray[61] = "\u0004R4Fm\u0000^X*Q\u000fB\u001bS/E\u000f\u0006\u000eH,O>Z\u001d\u00029(6ZQ\u0003/TnA\u001c\bS";
        objectArray[62] = "gBmlW\u0005xI}j9\u0019uYnEX\u0005u09nC\u001c\u007f\u0001e}\t\t\u0018";
        objectArray[63] = "6\u0004s\u00068+\"\u0001e6$25d0Res/^o\rm-I[k\u000f`)s\u00044\u0007>Ov\u00006\n:u)_>T\\";
        objectArray[64] = "\"7p\u007fL\u001d)0z0r+\u0004EJ\u000e\u0014[\"}(s\u001f\\(2";
        objectArray[65] = "*L F8>4\u0018tEQ\u0011\u0011<\u000b*-b;\u0011$G36o\u0012";
        objectArray[66] = "1]~\\po8S9K\u001fB\u0013x\u000fcSWIA&\u0019fc*H(^q";
        objectArray[67] = "\u001f.Tj\u0018/\u001frG\u0016\u0563O\u00103\u0013h\u0018t\u001dqBn";
        objectArray[68] = "%\u0012\u0014\rX;%N\u0007q\u048d[ \u0018\u0013\u000eFj|\u000bY\u001b!g`\u000eRH\u0010ja\u000e\fq\u0018<+F\u0015\r@'fMi";
        objectArray[69] = "}\rs$\u0013\u0011hG'9x\u0011oA\u0019+\u0015\fyOz0AC~=&%ABd\u0007yzI\u001c\u0002";
        objectArray[70] = "1%u:\u0019@'\u007ft2!C%iX,GB)zK\"]LHvv%[L-lx3S,";
        objectArray[71] = "3]\u000b;nI \u001cZc\u0016K#EIoQ[JMR;{^%YNl(53]\u000b;nI \u001cZc\u0016";
        objectArray[72] = "#=JrE1x7\u000ewz+\u0013t_o\u0005-\"(L%\u0010J";
        objectArray[73] = "\u000e@y\u0011)K\u0003AyO\u0010\u0017BZ{Vkz^]9G{\u0015JAn\u0014\u0010";
        objectArray[74] = "\t^\u001d0[D\u0010H\u001bf<Qs\t\u001f#C\u001aBU\fiV}H]\n&[L\u0014N@3<";
        objectArray[75] = "}ORc^\u0006!\\\u0018v9M+XLuRZ\u000fDL\u001c\u0002X<_O-^KvJ('VM9G\u0019{E\u0007, \u0013sCH!\u0011O`\t]F";
        objectArray[76] = "I\u0003tl\u0012vS\rbdriG\u001d}r\f~*]ul\rt\u001b\u0001f&\u0018\u0013I\u0003tl\u0012vS\rbdr";
        objectArray[77] = "Mo\u0012\u0007_wQj\u0013\u001f<|^s'\t@rTin\u001e\r~_f\u0003\u0000Y*\\\u000f";
        objectArray[78] = "o=r7s\u0013oaaK\u00eds3;c'7\u001d62qw";
        objectArray[79] = "6\u007food\u0013-fl/\u0001\u00032jz#_\u00042p~_`R=fv&p\u001d;b\u0013";
        objectArray[80] = "*l&\u001d]\u0006h;sT'Ew)\u0015\r\\_p4/\r[O\u001a.,\u0015\u001dWq72\u0000X>*l&\u001d]\u0006h;sT'";
        objectArray[81] = "K2OB+m\u00118QUI;J5SAIiIb\u0019P51R/\u0012,";
        objectArray[82] = "~HNe\b+~\u0014]\u0019\u0194K\"N_uL%'GM%";
        objectArray[83] = "J8\nGk;C6MP\u00045K!_Z\u007fX\r8\u000f\u0002bbRg\u0007\\\u00044Te[Uk H2\b>";
        objectArray[84] = "N9\u0005-.N\bk]0\u0010Y\u0012=\u0001\"G\u000eLjYN-O\u0001)Y,-P\u0015;";
        objectArray[85] = "\u000eN\u001982?\u000e\u0012\nD\u04d6_\u0001S^:2d\f\u0011\u000f<";
        objectArray[86] = "\b_'H@a\u0005\u001b.O:\u007f\u0018X7HVMH\u001bn\u0010\u000b\u001aNK-P]+\u0012XgE:v\u0013\u001d:DUb\u000fJi/";
        objectArray[87] = "ekk\b\u0000}5unI}!.us\u001f\u0014\"Ts\u007f\u000b\u000647h+D\u0001F";
        objectArray[88] = "\u007f8o)s^/&jh\u000e\b77\u007f<ueq./dh_.q':\u000e\t(s{3a\u001d4$(X";
        objectArray[89] = "/&g\u0014\u0006P\"3\"\u0015yT,%=\b\u0015f}baPA1z6'\u0010\u001e\u0000&%m\u0005y\u000b8 b\u0016\u001aC3:fo";
        objectArray[90] = "D\u0010ag>4QZ5zU ZRf\u0002?6I[ya$b\u0006\\\u000b";
        objectArray[91] = "r:/\u0018|*dn\"\u0018Dmpe?\u00118zgQ3\u00168v{e%j ope9\u0013#x`i^S#',v\"\u000b8j'\n";
        objectArray[92] = "3\u0006*\u00195g9\u0002%\u0006\nF\u001a2\u0007ge}6\u0002\u007f\u0007oy9\u001d";
        objectArray[93] = "y\u007f8Ezty#+9\u03b0\u0014{a<\u0002:%v`<\\";
        objectArray[94] = "\f\f~\r\u007fR\u0016\u0011*\b\u001c\u0016\u000b\u0005y\t\u001cU\u0001N%\t`\r\u001a\u0003.u";
        objectArray[95] = "Lv(\u0004/_Wo+DJ_E`)Y\rO,ek_!DUu$Y%!Lv(\u0004/_Wo+DJ";
        objectArray[96] = "\f\r4mK\u0006\u0006\u0012\"=u\u0017\u0010\n5wuA\u0005\n-jD\u001d\u0016@8\r\u0012\u0005\u000b\bmb\u0012F\b\u000eR4\u0012J[\f.l\t\u0007Pp";
        objectArray[97] = "1a\u0005:=uyj\u001f>Dsfd\u001cb(A1'B4~\u00160 \u001bf}n5!CtD,raC|'dy{G\u0005";
        objectArray[98] = "\u0015uH\r\u001f_\u001c{\u000f\u001apu)Ut\f\u0014\u0000\u0014~\u0017\u0005\u001aG\u0003";
        objectArray[99] = "9\u0017\"\u000e*B/M#\u0006\u0012A-[\u001e\u0012vG<F#\u0019WG&N+\u0012h.=\u0019{Ft@{F'C\u0012";
        objectArray[100] = "c(aG%>36d\u0006XB\u001c\u0014\u0018\u0007*|#'#W4yb";
        objectArray[101] = "\u0004q6D\"b\u001a%bGKb\u0001=2L0\u000fG$b\u0014-5\u0018{jJKc\u001ey6C$w\u0002.e(";
        objectArray[102] = "\u007fWg<\u0003hkRq\f\fkfKrm\u0001wCZj\fXh9\u000b}6\u000771U\u001b`\u00015m\\tt\u001db>7";
        objectArray[103] = "}\\\u001b$VBrE_g)\u0017y]E~E%(\u001c\u001a#\u0018r/N_fNCs]\u0015s)Ks\u0011\u0014eU\u0013h\\\u001f\u0019";
        objectArray[104] = ">e\fbfv>z\u0018pZzbp\u001aw\r/2!B\u001b3i= \u0001+<pyc";
        objectArray[105] = "`i\u001a Io|l\u001b8*dsu ,Of\u001e2\t?Ul/n\u001au@\u000b";
        objectArray[106] = "\u007f\u00136\u001c\u0019Vr\u00126B \f9\u0005&[M!.\u0017\u0001FD\nC\u0004)\u001eM\f,\u00105I\u001eg";
        objectArray[107] = "!^*F7k6@9GS,6E-KS:3\u001e0H27&[17j3|\u00157K2(1\u001eK";
        objectArray[108] = "O;Uw=;YoXw\u0005}MmHCbzAeEnlzAlB\u0005j|Ju\u001be`xEj$>j|_l\u0015by6J\u000bNhw}RhU<8z 2C54z\\jXx?\u0006";
        objectArray[109] = "\n#\u0000\u0005W&\u0007\"\u0000[nx[$0T\u0015pR%\u0005S6~J8y\u0005\u0001mI?HY\u0012'\\X";
        objectArray[110] = "fQ\u0010G \u001ef\r\u0003;\u023d~dO\u0014\u0000`OiN\u0014^";
        objectArray[111] = "qyh(uvo-<+\u001c_@\u0001[\t\u001cg<%i-qyhqj";
        objectArray[112] = "c0\u0016\u00041!cl\u0005x\u057eA\"5\u0017H,%60\u0001";
        objectArray[113] = "D\u0018\u0006)En\u0018\u000bL<\"?\u0016\f\u001c\u001dE3\u0012w\u0016;P$\r\u0014\ro\u001f#\u007f";
        objectArray[114] = "Va`\u007f_K\u0006\u007fe>\";'ZE\u000e\u0013\u0002\u001ebd5C\u001c\u001b#";
        objectArray[115] = "$oQR\u0017?5z\t\u0007v\u0177^/\\A\t9osO\u000b\u001c^e{ID\u0011o9h\u0003Qv";
        objectArray[116] = "382Z\u001513d!&\u0113Qg/%^\u000fo}2q[";
        objectArray[117] = "avod\u0010[bui2\u007f\\k\u000b-2\u001fZ>rk`GG";
        objectArray[118] = "\u0012Jmsc!T\u00151v\u0005.\u0014:(+h)\u0003ti%\u007f0\bE565%o\u00184sh$\u0000\f($;O";
        objectArray[119] = "|\u0001u)Oqc\ne/!|g\u0014a)!.dC+8]v\u007f\u000e D";
        objectArray[120] = "\u000e-\u0010UO/\u001a(\u0006e@/\u001c$\u0016e\u0012,A|\u0010\u0019J7\fwl";
        Object[] objectArray2 = objectArray;
        objectArray[121] = "PpBTH=Qd\\Pv=MiDs\u0010' sU@\r)Ch\u0001\u000f\n[JtJI\u00048Q \u0005Nv";
    }

    private static Class calcClass_881(long l, long l2) {
        Class<?> clazz = null;
        int n = EventPlayerConnectionUtil.calcInt_1224(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventPlayerConnectionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2643(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2644(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2645(long l, long l2) {
        int n = EventPlayerConnectionUtil.calcInt_1224(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EventPlayerConnectionUtil.calcClass_881(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventPlayerConnectionUtil.calcClass_881(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventPlayerConnectionUtil.calcField_2643(clazz3, string2, clazz2)) != null) {
                    EventPlayerConnectionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventPlayerConnectionUtil.calcField_2644(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventPlayerConnectionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventPlayerConnectionUtil.calcClass_881(770251470907591L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2643(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2644(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2645(long l, long l2) {
        int n = EventPlayerConnectionUtil.calcInt_1224(l, l2);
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
                clazz3 = EventPlayerConnectionUtil.calcClass_881(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventPlayerConnectionUtil.calcClass_881(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventPlayerConnectionUtil.calcMethod_2643(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventPlayerConnectionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventPlayerConnectionUtil.calcClass_881(770251470907591L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventPlayerConnectionUtil.calcMethod_2644(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventPlayerConnectionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventPlayerConnectionUtil.calcClass_881(770251470907591L, 0L);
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

    private static MethodHandle calcMethodHandle_881(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'O' || c == '\u00c9' || c == 'k' || c == '\u00f9') {
                field = EventPlayerConnectionUtil.calcField_2645(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventPlayerConnectionUtil.calcMethod_2645(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ba' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1232(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventPlayerConnectionUtil.calcMethodHandle_881(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1405(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventPlayerConnectionUtil.class, "calcObject_1231", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EventPlayerConnectionUtil.class, "calcObject_1232", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

