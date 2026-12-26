/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.api.utils.objects.PlayerMessage$Whisper;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class GCMParameterSpecUtil
extends ToggleableModule {
    private static final int CONST_3898 = 1;
    private final SecureRandom secureRandom;
    private final BooleanSetting booleanSetting;
    private static final String CONST_3901;
    private static final byte byte = 1;
    private static final int CONST_3902;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private static final int CONST_3904;
    private final StringSetting stringSetting;
    private static final int CONST_3906;
    private final NumberSetting<Integer> numberSetting;
    private final AtomicBoolean atomicBoolean;
    private final BooleanSetting booleanSetting_3;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1183;

    private String calcString_1069(String object) {
        long l = longValue ^ 0x3936351A3524L;
        String string = PlayerInfoUtil.getString_4();
        GCMParameterSpecUtil gCMParameterSpecUtil = object2;
        Object object2 = object;
        object = gCMParameterSpecUtil;
        byte[] byArray = ((String)object2).getBytes(StandardCharsets.UTF_8);
        object2 = byArray;
        Object object3 = GCMParameterSpecUtil.calcByteArray(byArray);
        int n = ((byte[])object3).length;
        int n2 = ((Object)object2).length;
        if (string == null) {
            if (n < n2) {
                n = 3 & 5;
            } else {
                n = 0;
                n2 = 1;
            }
        }
        int n3 = n;
        Object object4 = (byte[])(n3 != 0 ? object3 : (byte[])object2);
        long cfr_ignored_0 = 0x5B5AD503830FBD25L ^ l;
        object2 = new byte[12];
        String string2 = GCMParameterSpecUtil.plainSite_1183(17306, 0x6540C1075A8A395FL ^ l);
        ((GCMParameterSpecUtil)object).secureRandom.nextBytes((byte[])object2);
        object3 = Cipher.getInstance(PlayerReference.calcString_23(string2));
        Object object5 = object3;
        long cfr_ignored_1 = 0x7EA4E8892228053EL ^ l;
        ((Cipher)object5).init(3 >> 1, (Key)super.getSecretKeySpec(), new GCMParameterSpec(128, (byte[])object2));
        object3 = ((Cipher)object5).doFinal((byte[])object4);
        Object object6 = object4 = (Object)ByteBuffer.allocate(2 + ((Object)object2).length + ((byte[])object3).length);
        int n4 = n3;
        ((ByteBuffer)object6).put((byte)(3 & 5));
        if (string == null) {
            n4 = n4 != 0 ? 5 >> 2 : 0;
        }
        ((ByteBuffer)object6).put((byte)n4);
        ((ByteBuffer)object4).put((byte[])object2);
        ((ByteBuffer)object4).put((byte[])object3);
        long cfr_ignored_2 = 0x682B5EB8C83236D3L ^ l;
        return "=RH=" + Base64.getUrlEncoder().withoutPadding().encodeToString(((ByteBuffer)object4).array());
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private String calcString_1070(String var1_2) {
        block8: {
            block11: {
                block12: {
                    block10: {
                        block9: {
                            var2_3 = GCMParameterSpecUtil.longValue ^ 133745760047630L;
                            var4_4 = PlayerInfoUtil.getString_4();
                            v0 = this;
                            this = var1_2;
                            var1_2 = v0;
                            v1 = ((String)var1_2.stringSetting.getValue()).isBlank();
                            if (var4_4 != null) break block9;
                            if (v1 != 0) break block10;
                            v1 = this.isBlank();
                        }
                        if (var4_4 != null) break block11;
                        if (v1 == 0) break block12;
                    }
                    return null;
                }
                try {
                    v2 = this = super.calcString_1069((String)this);
                    if (var4_4 != null) ** GOTO lbl59
                    v1 = v2.length();
                }
                catch (Throwable var0_1) {
                    block13: {
                        8672114218786510881L ^ var2_3;
                        v3 = new Object[2 ^ 3];
                        v3[5 >> 3] = var0_1;
                        var1_2.getLogger().error("Failed to encrypt chat message", v3);
                        if (!((Boolean)var1_2.booleanSetting_3.getValue()).booleanValue()) break block13;
                        4222013412587681130L ^ var2_3;
                        ChatUtils.print("Failed to encrypt chat message", Style.EMPTY.method_10977(ChatFormatting.RED));
                    }
                    return null;
                }
            }
            if (v1 <= (Integer)var1_2.numberSetting.getValue()) ** GOTO lbl58
            v4 = ((Boolean)var1_2.booleanSetting_3.getValue()).booleanValue();
            if (var4_4 != null) break block8;
            if (v4 == 0) ** GOTO lbl57
            v4 = this.length();
        }
        3440500450009121018L ^ var2_3;
        ChatUtils.print("Encrypted message is too long for chat: " + v4 + "/" + String.valueOf(var1_2.numberSetting.getValue()), Style.EMPTY.method_10977(ChatFormatting.RED));
lbl57:
        // 2 sources

        return null;
lbl58:
        // 1 sources

        v2 = this;
lbl59:
        // 2 sources

        return v2;
    }

    @Subscribe
    private void setEventAddChat(EventAddChat eventAddChat) {
        PlayerMessage playerMessage;
        int n;
        Object object;
        GCMParameterSpecUtil gCMParameterSpecUtil;
        String string;
        long l;
        block11: {
            boolean bl;
            block10: {
                l = longValue ^ 0x4D46134F57F0L;
                string = PlayerInfoUtil.getString_4();
                gCMParameterSpecUtil = object;
                if (!((Boolean)gCMParameterSpecUtil.booleanSetting_1.getValue()).booleanValue()) {
                    return;
                }
                object = ChatFormatting.method_539((String)eventAddChat.getChatComponent().getString());
                long cfr_ignored_0 = 0x55126470D7EF5614L ^ l;
                n = ((String)object).indexOf("=RH=");
                if (n == -1) {
                    return;
                }
                playerMessage = PlayerMessage.parse((String)object, (3 & 4) != 0);
                bl = playerMessage instanceof PlayerMessage$Whisper;
                if (string != null) break block10;
                if (!bl) break block11;
                bl = (Boolean)gCMParameterSpecUtil.booleanSetting_2.getValue();
            }
            if (!bl) {
                return;
            }
        }
        String string2 = ((String)object).substring(n).split(" ", 2)[3 ^ 3];
        String string3 = string2 = gCMParameterSpecUtil.calcString_1071(string2);
        if (string == null) {
            if (string3 == null) {
                return;
            }
            string3 = ((String)object).substring(3 ^ 3, n);
        }
        object = Component.method_43470((String)string3);
        if (string == null) {
            long cfr_ignored_1 = 0x42CE42380045DCA5L ^ l;
            object.method_10852((Component)Component.method_43470((String)"[decrypted] ").method_27692(ChatFormatting.GREEN));
            object.method_10852((Component)Component.method_43470((String)string2));
            if (playerMessage instanceof PlayerMessage$Whisper) {
                object.method_27692(ChatFormatting.LIGHT_PURPLE);
            }
            eventAddChat.setChatComponent((Component)object);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private String calcString_1071(String object) {
        long l = longValue ^ 0x103C87F4A27EL;
        String string = PlayerInfoUtil.getString_4();
        GCMParameterSpecUtil gCMParameterSpecUtil = object2;
        Object object2 = object;
        object = gCMParameterSpecUtil;
        String string2 = (String)((GCMParameterSpecUtil)object).stringSetting.getValue();
        if (string != null) return string2;
        if (string2.isBlank()) {
            return null;
        }
        try {
            string2 = super.calcString_1072((String)object2);
            return string2;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static byte[] calcByteArray(byte[] object) {
        long l = longValue ^ 0x58C86C961DFFL;
        byte[] byArray = object;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String string = PlayerInfoUtil.getString_4();
        object = new DeflaterOutputStream(byteArrayOutputStream);
        ((FilterOutputStream)object).write(byArray);
        ((DeflaterOutputStream)object).close();
        return byteArrayOutputStream.toByteArray();
    }

    private String calcString_1072(String object) {
        Cipher cipher;
        long l = longValue ^ 0x35A96F5C9051L;
        String string = PlayerInfoUtil.getString_4();
        GCMParameterSpecUtil gCMParameterSpecUtil = object2;
        Object object2 = object;
        object = gCMParameterSpecUtil;
        long cfr_ignored_0 = 0x55121C9FABFC91B5L ^ l;
        if (!((String)object2).startsWith("=RH=")) {
            long cfr_ignored_1 = 0x3FB1F7BA3421A336L ^ l;
            throw new IllegalArgumentException("Missing prefix");
        }
        long cfr_ignored_2 = 0x55121C9FABFC91B5L ^ l;
        byte[] byArray = Base64.getUrlDecoder().decode(((String)object2).substring("=RH=".length()));
        Object object3 = byArray;
        object2 = byArray;
        if (string == null) {
            long cfr_ignored_3 = 0x2A8430D73CFA12B1L ^ l;
            if (((byte[])object3).length <= 14) {
                long cfr_ignored_4 = 0x6A5A0F95E63687AL ^ l;
                throw new IllegalArgumentException("Invalid payload");
            }
            object3 = object2;
        }
        object2 = ByteBuffer.wrap(object3);
        int n = Byte.toUnsignedInt(((ByteBuffer)object2).get());
        if (n != (2 ^ 3)) {
            long cfr_ignored_5 = 0x126FA455466049CBL ^ l;
            throw new IllegalArgumentException("Unsupported version: " + n);
        }
        Object object4 = object2;
        n = ((ByteBuffer)object4).get();
        long cfr_ignored_6 = 0x4983A0CA1807424FL ^ l;
        byte[] byArray2 = new byte[12];
        ((ByteBuffer)object4).get(byArray2);
        Object object5 = object2;
        byte[] byArray3 = new byte[((Buffer)object5).remaining()];
        object2 = byArray3;
        ((ByteBuffer)object5).get(byArray3);
        long cfr_ignored_7 = 0x4F390A6F5DDE6170L ^ l;
        Cipher cipher2 = cipher = Cipher.getInstance("AES/GCM/NoPadding");
        long cfr_ignored_8 = 0x7ACC212486E9C7A2L ^ l;
        cipher2.init(2, (Key)super.getSecretKeySpec(), new GCMParameterSpec(128, byArray2));
        object2 = cipher2.doFinal((byte[])object2);
        Object object6 = (n & (2 ^ 3)) != 0 ? (Object)GCMParameterSpecUtil.calcByteArray_1((byte[])object2) : object2;
        return new String((byte[])object6, StandardCharsets.UTF_8);
    }

    @Subscribe
    private void setEventChatCommand(EventChatCommand object) {
        GCMParameterSpecUtil gCMParameterSpecUtil;
        block25: {
            block27: {
                int n;
                long l;
                block26: {
                    String string;
                    block24: {
                        int n2;
                        String[] stringArray;
                        String string3;
                        block23: {
                            block21: {
                                boolean bl;
                                block22: {
                                    block20: {
                                        l = longValue ^ 0x71A3CDAC82A5L;
                                        string = PlayerInfoUtil.getString_4();
                                        gCMParameterSpecUtil = string3;
                                        bl = (Boolean)gCMParameterSpecUtil.booleanSetting.getValue();
                                        if (string != null) break block20;
                                        if (!bl) break block21;
                                        bl = (Boolean)gCMParameterSpecUtil.booleanSetting_2.getValue();
                                    }
                                    if (string != null) break block22;
                                    if (!bl) break block21;
                                    bl = gCMParameterSpecUtil.atomicBoolean.get();
                                }
                                if (!bl) break block23;
                            }
                            return;
                        }
                        String string2 = ((EventChatCommand)object).getCommand().trim();
                        String[] stringArray2 = stringArray = string2.split(" ");
                        if (string == null) {
                            if (stringArray2.length == 0) {
                                return;
                            }
                            stringArray2 = stringArray;
                        }
                        string3 = stringArray2[2 & 5].toLowerCase();
                        int n3 = ChatUtils.MESSAGE_COMMANDS.contains(string3);
                        if (string == null) {
                            if (n3 == 0) {
                                return;
                            }
                            n3 = ChatUtils.REPLY_COMMANDS.contains(string3);
                        }
                        int n4 = n3;
                        int n6 = stringArray.length;
                        n6 = n4;
                        if (string == null) {
                            n6 = n6 != 0 ? 2 : 3;
                        }
                        if (n5 < n6) {
                            return;
                        }
                        int n7 = 0;
                        int n8 = n2 = 5 >> 3;
                        while (true) {
                            int n9;
                            if (n4 != 0) {
                                n9 = 5 >> 2;
                                if (string == null) {
                                    // empty if block
                                }
                            } else {
                                n9 = 2;
                            }
                            if (n8 >= n9) break;
                            int n10 = stringArray[n2].length();
                            n7 += n10 + (3 & 5);
                            n8 = ++n2;
                        }
                        String string4 = gCMParameterSpecUtil.calcString_1070(string2.substring(n7));
                        Object object2 = string4;
                        if (string == null) {
                            if (object2 == null) {
                                ((EventCancellable)object).setCancelled((3 & 5) != 0);
                                return;
                            }
                            ((EventCancellable)object).setCancelled(5 >> 2);
                            object2 = string2.substring(3 & 4, n7) + string4;
                        }
                        object = object2;
                        n = ((String)object2).length();
                        if (string != null) break block24;
                        if (n <= (Integer)gCMParameterSpecUtil.numberSetting.getValue()) break block25;
                        n = ((Boolean)gCMParameterSpecUtil.booleanSetting_3.getValue()).booleanValue() ? 1 : 0;
                    }
                    if (string != null) break block26;
                    if (n == 0) break block27;
                    n = ((String)object).length();
                }
                long cfr_ignored_0 = 0x19248787AA7788E1L ^ l;
                ChatUtils.print("Encrypted command is too long for chat: " + n + "/" + String.valueOf(gCMParameterSpecUtil.numberSetting.getValue()), Style.EMPTY.method_10977(ChatFormatting.RED));
            }
            return;
        }
        GCMParameterSpecUtil gCMParameterSpecUtil2 = gCMParameterSpecUtil;
        gCMParameterSpecUtil2.atomicBoolean.set(3 >> 1);
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        Object object3 = object;
        ClientPacketListener TrapezoidHeight = class_7462.connection;
        TrapezoidHeight.method_45730((String)object3);
        gCMParameterSpecUtil2.atomicBoolean.set((3 & 4) != 0);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public String getMetadata() {
        var1_1 = GCMParameterSpecUtil.longValue ^ 50871834826266L;
        var3_2 = PlayerInfoUtil.getString_4();
        v0 = (Boolean)this.booleanSetting.getValue();
        if (var3_2 == null) {
            if (v0) {
                v0 = (Boolean)this.booleanSetting_1.getValue();
                if (var3_2 == null) {
                    if (v0) {
                        8301838205016217479L ^ var1_1;
                        return "Encrypt, Decrypt";
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v0 = (Boolean)this.booleanSetting.getValue();
            }
        }
        if (v0) {
            6663826806267545635L ^ var1_1;
            return "Encrypt";
        }
        983239219444481561L ^ var1_1;
        return "Decrypt";
    }

    private boolean calcBool_153(String object) {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x3580D8B3ED7CL;
                        String string = PlayerInfoUtil.getString_4();
                        GCMParameterSpecUtil gCMParameterSpecUtil = object2;
                        Object object2 = object;
                        object = gCMParameterSpecUtil;
                        long cfr_ignored_0 = 0x55121CB61C13EC98L ^ l;
                        bl2 = ((String)object2).startsWith("=RH=");
                        if (string != null) break block2;
                        if (bl2) break block3;
                        bl2 = ((String)object2).startsWith("!");
                        if (string != null) break block2;
                        if (bl2) break block3;
                        bl2 = ((String)object2).startsWith("#");
                        if (string != null) break block2;
                        if (bl2) break block3;
                        bl = ((String)object2).startsWith(".");
                        if (string != null) break block4;
                        if (!bl) break block5;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe
    private void setEventChatMessage(EventChatMessage eventChatMessage) {
        EventChatMessage eventChatMessage2;
        block12: {
            Object object;
            block11: {
                GCMParameterSpecUtil gCMParameterSpecUtil;
                String string;
                block10: {
                    block9: {
                        boolean bl;
                        block8: {
                            long l = longValue ^ 0x80C75C17589L;
                            string = PlayerInfoUtil.getString_4();
                            gCMParameterSpecUtil = object2;
                            bl = (Boolean)gCMParameterSpecUtil.booleanSetting.getValue();
                            if (string != null) break block8;
                            if (!bl) break block9;
                            bl = gCMParameterSpecUtil.atomicBoolean.get();
                        }
                        if (!bl) break block10;
                    }
                    return;
                }
                Object object2 = eventChatMessage.getMessage();
                GCMParameterSpecUtil gCMParameterSpecUtil2 = gCMParameterSpecUtil;
                Object object3 = object2;
                if (string == null) {
                    if (gCMParameterSpecUtil2.calcBool_153((String)object3)) {
                        return;
                    }
                    gCMParameterSpecUtil2 = gCMParameterSpecUtil;
                    object3 = object2;
                }
                object = object2 = gCMParameterSpecUtil2.calcString_1070((String)object3);
                eventChatMessage2 = eventChatMessage;
                if (string != null) break block11;
                if (object == null) break block12;
                object = object2;
            }
            eventChatMessage2.setMessage((String)object);
            return;
        }
        eventChatMessage2.setCancelled(true);
    }

    private static byte[] calcByteArray_1(byte[] byArray) {
        ByteArrayOutputStream byteArrayOutputStream;
        block2: {
            long l = longValue ^ 0x52677457707DL;
            byte[] byArray2 = byArray;
            byteArrayOutputStream = new ByteArrayOutputStream();
            String string = PlayerInfoUtil.getString_4();
            InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(byArray2));
            long cfr_ignored_0 = 0x4C00C00322AF580FL ^ l;
            byArray = new byte[256];
            while (true) {
                int n = inflaterInputStream.read(byArray);
                if (n == -1) break;
                byteArrayOutputStream.write(byArray, 3 ^ 3, n);
                if (string == null) {
                    continue;
                }
                break block2;
                break;
            }
            inflaterInputStream.close();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public GCMParameterSpecUtil() {
        long l = longValue ^ 0x7A5D6A018079L;
        GCMParameterSpecUtil gCMParameterSpecUtil = this;
        long cfr_ignored_0 = 0x492C20E0296BE0E8L ^ l;
        long cfr_ignored_1 = 0x2B04D182D07992FDL ^ l;
        super("RusherCrypt", "Encrypt your chat messages so that they can only be viewed by users with the key", ModuleCategory.CHAT);
        GCMParameterSpecUtil gCMParameterSpecUtil2 = this;
        long cfr_ignored_2 = 0x50D7A7D010271A3CL ^ l;
        long cfr_ignored_3 = 0x53ABCF7712F55A13L ^ l;
        gCMParameterSpecUtil.stringSetting = new StringSetting("Key", "rusherhack");
        GCMParameterSpecUtil gCMParameterSpecUtil3 = this;
        long cfr_ignored_4 = 0x1FA6DBBEBA3886CEL ^ l;
        gCMParameterSpecUtil2.booleanSetting = new BooleanSetting("Encrypt", (2 ^ 3) != 0);
        GCMParameterSpecUtil gCMParameterSpecUtil4 = this;
        long cfr_ignored_5 = 0xEA02C27461B523CL ^ l;
        gCMParameterSpecUtil.booleanSetting_1 = new BooleanSetting("Decrypt", (4 ^ 5) != 0);
        GCMParameterSpecUtil gCMParameterSpecUtil5 = this;
        long cfr_ignored_6 = 0x5298EB8B74EDFEFDL ^ l;
        long cfr_ignored_7 = 0x496B0359BA4C578EL ^ l;
        gCMParameterSpecUtil.booleanSetting_2 = new BooleanSetting("Private Messages", "Encrypt and decrypt private messages", (2 ^ 3) != 0);
        GCMParameterSpecUtil gCMParameterSpecUtil6 = this;
        long cfr_ignored_8 = 0x53EBA7D06ECBACC5L ^ l;
        long cfr_ignored_9 = 0x54EF64346653CD97L ^ l;
        gCMParameterSpecUtil.booleanSetting_3 = new BooleanSetting("Notice", "Show a local warning when encrypted text is too long", (3 & 5) != 0);
        GCMParameterSpecUtil gCMParameterSpecUtil7 = this;
        long cfr_ignored_10 = 0x1DB95C892245FC00L ^ l;
        long cfr_ignored_11 = 0x1F2B5EA35260F541L ^ l;
        long cfr_ignored_12 = 0x14FBC2569343C1L ^ l;
        long cfr_ignored_13 = 0x3BECB27E7EB4F448L ^ l;
        long cfr_ignored_14 = 0x14FBC2569343C1L ^ l;
        gCMParameterSpecUtil.numberSetting = new NumberSetting<Integer>("Max Length", "Maximum encrypted chat length to send", 256, 64, 256);
        GCMParameterSpecUtil gCMParameterSpecUtil8 = this;
        gCMParameterSpecUtil.atomicBoolean = new AtomicBoolean(3 >> 2);
        GCMParameterSpecUtil gCMParameterSpecUtil9 = this;
        gCMParameterSpecUtil.secureRandom = new SecureRandom();
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.booleanSetting_2;
        settingArray[3 >> 1] = this.booleanSetting_3;
        settingArray[2] = this.numberSetting;
        gCMParameterSpecUtil.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 ^ 3] = this.stringSetting;
        settingArray2[5 >> 2] = this.booleanSetting;
        settingArray2[2] = this.booleanSetting_1;
        this.registerSettings(settingArray2);
    }

    private SecretKeySpec getSecretKeySpec() {
        long l = longValue ^ 0x3BE8ADA27AA6L;
        GCMParameterSpecUtil gCMParameterSpecUtil = object;
        long cfr_ignored_0 = 0x2D9BE59E6A1A0BCL ^ l;
        Object object = MessageDigest.getInstance("SHA-256").digest(((String)gCMParameterSpecUtil.stringSetting.getValue()).getBytes(StandardCharsets.UTF_8));
        long cfr_ignored_1 = 0x23FCD01535B878F0L ^ l;
        return new SecretKeySpec((byte[])object, "AES");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        GCMParameterSpecUtil.longValue = VectorUtil.calcUtil3_2(-3184481753848164403L, 4214432298899118511L, MethodHandles.lookup().lookupClass()).calcLong_10(10630603236868L);
                        GCMParameterSpecUtil.listOfObject = new Object[175];
                        GCMParameterSpecUtil.listOfString_2 = new String[175];
                        GCMParameterSpecUtil.doVoid_1051();
                        GCMParameterSpecUtil.map = new HashMap<K, V>(13);
                        var11 = GCMParameterSpecUtil.longValue ^ 78171642481221L;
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
                        var20_3 = new String[30];
                        var18_4 = 0;
                        var17_5 = "WL\u00a7D*Fg\u00ba\u00b0N\r\u00bd\u00ea\u00f7\u00d3\u0097 \u00d9\u0010l\u0088\u00f8\u00bf\u0002\\\u00cc\u00aa\u00a2k\u00b4}\u0005\u0000\u009ey\u009b\u00cdf\u0098\u00fb$\u001f'!\u009c\u00c6\u00c8l\u0015 Z\u00d7\u009c\u009cB~_\u00db\u00ab\u00cd\u00c1\"[\u00c2\u00b5\u00b1\u009e\u00e3Q~)\u00b7\u0012\u00b0\u00f9\u00c02\u007f\u0088\u00f57\u00e5\u0010aN\u00fd\r\u00d1d/V-X<\u00aaDuO\u00de8M@D\u008eL\u00cc\u0085\u001cs\u0089\u00d3+3\u00f5\u00a5\u00cd\u0092\u00a0\u00e6p\u00dd\u0085\u00ae\u0004\u00c0\u00a9YT\u008a\u00a4\u00d6]|GY~\u0092\u00f7\u009a\u007f\u00b0\u00dc\rR\u00f4\u0000-(#{\u009d\u0005\u008f\u00a5\u00d4\u00e8\u0010mS\u00df\u00ef\u008b\u007f\u001b/~\u00fe\t%\u00beJ\u00b6u\u0010\u0006b\u007f5\u00db\u0081\u00f1\u001f\u0017+\u00b0\u00a1\u00cb\u007f-4\u0010\u00e7i\u0016E5\u00e1`\u00fd\u0014x\u000e\u00bf\u00f6gw<(uM\u00f0)\u0088'\u00ce\u00c0\u00f4\u00b8\b\rh\u00de\u00ff\u00a7d\u00e3\u00ca)\u0012\u0019<\u00e9\u008a\u00ec\u0019\u009f\u00b6B\u00ba\\\u00cdD\u008c\u00dc\u00f2V\u00c3~\u0018\u00d1\u00d4\u00adwa\u0092\u00aaQ\u0006\u0016\u00c1\u0085^\u00e0\u00d9U=rEq\u00c1K\u00c7\u0099\u0010\u00fb\u009fO\u00a4\u00e3\u0080J\u00c7\u00a7/\u00e6\u0003\u00c4\u0004\u0002\u00cf\u0010\u00f6Sc\u009e45{\u00da\u0096Q\u00a9\u009a\u0098P\u0005+(\u00ef3I:E\u009e\u00fb\u001bgM{\u00cd\u0087\u00e9|\u00dcO\u00ad\u00b6z\u00c2\u007f\u00ceHM\u00b1+\u0007t\u001a\fW\u0089\u00c8\u00e0.(\u0007kZ\u0010\u001d\u0088t\u00e9\u00c3\u00c9\u009a\u00cfG+\u00f0\u007fd\u00f8\u009aW\u00108\u00f9\u00ad\u00cfNF\u0093\u0004\u00d6\u008ee\u0002\tY\u00f2\u0017\u0088\u0017\u0011\u00fc\u00bb\u00e6\u0004\u00e5ik\u0081J=\u00aa\u0097/\u00e1`\u00fey\u00de\u0095\u0006\u009b\u0084Q\u00db\u00e0u\u00edY\u00d8!\u00dd\r\u00f2\u001e\u00dbv\u00ca\b\u008a12\u00ad\u00bb0\u0010\u007ff\u00ad\u00a19\u00e8\u00f1\u00c2\u00fa\u00e3Z[\u00a4\u00c8\u0098\u00a3\u00b17\u00c4HV,o\u0081$\u00c5*d\u0081\u00d5\u00df\u0004\u00eb\u00a5U\u00e0\u001b(\u0004\u0002\u00fcF\u0099\u00c5\u00bb\u0099\u00a5\u009aAw\u00a0\u001e\u00e8A\u00dc\u00f1\u00bc\u00855`\u0093.\u00bc\f\u00d9\u00c0\u00b9D\u00e9\u00c42Z\u00024\u001fJ\u00fe\u0082\u00a0[\u00ae\u00de\u00c5\u00ea\u00b6\u00c4a\u00dat\u0018\u0018\u00a7(a\u00d4\u0083\u00ca[\u00c8\u00b6\u0086\u00bfK\u00a3\u00a5\n\u00ed|dJ\u00f3\u0086\u0013\u00dc(\u00c7M/K\u0010s\u00a2\u001bo\u00f7Q\u00a5\u009e\u00a4(\u00d6\u00df]n\u00b2\u00a1\u00d7\u00b2\u00c2\u00ba]\u00e0\u00bc\u00c5d9Z- MN\u00d1\u0085T\u00b8@zxa\u0081\u0090\u00f0d\u00a5\u00920\u001b\u00c4\t\u0091\u0093\u0017\u0097q\u00fa\u000e\u00a2\u00b1dCu\u00ee\u00ca\u00d7.\u00abU}\u0005\u0012\u00d9;\u001aB\u00caE;^x\u00e0\u00bc\u00d0|_\u00d2Av~l\u0085(\u0081l\u00a7\u00ae\u00c7\u0091f\u00ab\u00f2@I\u00882kF\u00b5\u0093\u008b\u0005\u0086\u00f6o\u00e2\u009eh\u001f\u00e0\u00d1k\u00fbg`#\u00c8\u0007\u00e2\u00171q\u008e|\u0083Db\u0084\u00a0\u00a8\u00c8\u00d0\u0093\u0015\u0089R\u000bp\u00d6\u00f5\u00b5\u00aas\u00e7\u009c,\u00f3\u00fe\u00e8p!Z\u00f5\u00af#$\u001e(`\u00a3]@\u007f\u009c\u00a5\u008e^\u001a-\u0004\u00b1\u0019\u00f7E&\u0093nJ\u001d\u0085\u000b\f\u0092\u00a5'\u00fb\u0096\u0011\u00ef\u00dfs\u0018\u0016\u00f0\u00aa\u009c\u00ca\u00ae \u0007\u0089\u00ea\u0010\u00df\u00f2\u007f\u00b9M\u00e88\u008f\u00f7\u00ea\u009e\u00e2\u0084\u000eu\u00b5\t}\u00fa?\u0086\u0015\u00c4X\u00dc\u00f0@\u0083(\u0012\r\u00f9cL:O\u00f6*\u00b18\u0098\u00df2\u00cc5\u00f4\u00d8]\u0011Z\u00fb\u00c3\u009b\u0084\u00e8\u0089\u0001\u00a7\u0006\u0093\u00dc\u00f7y\u00e4\u001d\u00066\u00e6\u00d9`\u00e2\u0097\u00ebqfQ\u009a3\u00a5\u001et\u00e0\u00f9\u00bf\u00a4\u00fa\u00dd4\u00ee-<|\u00e2`c\u007fWg\u00d8u\u0097o\u00db\u00e4L*\u0089\u0003\u0014\u00f3R\u0081\u001d\u00f8\u00dej\u00c4\u00e8\u00ea\u00f8\u0019Cx\u00e5{\u00de\u0012(\u00b5&\u0091\u008b\u00bbHK\u00d8\u00e9\u0012\u00bc\u00b6\t\u0000\u000b\u0014\u00c91\u0085]\u0081\u00b6\u00df=\u0015C\u0018\u009dc\u00a4+h=\u00b7\u00aa\u00ba\u00c1.\u0010D\u00b6\u00f5\u00bf\u00a4\u00bcq\u00c4\u008b\u00fe\u001d\u000f\u0002^\u00ac\u00d5\u0010S2\u00a17\u0017 @u\u00b6#\u009a\u009e\u0080\u00ae\u00d6\u00bdP\u00dd\u00cfY\u00c0\u001b`p}\u0083\u0017n\u00fb\u00db\u00b9m==z\u009b\u00f1\u0014\u009b\u00062\u0099\"\u0003\u0082.\u0003Z7P6$\u00ffYMd\u00da\u008ek*Q]\u00f9\u00a3^P\u009f\u0080\u00e5\u00d2\u00de\u00ces.\fb\u00e1$\u00cb\u008b\u00b2\u00d2\u0013na_ \u00b1\u00ee\"\u00df\u0019(\u00d5\u00ce\u0006\u00e2\u0018\u00f99IM\u00e7\u0019\t\u0001\fx\u00046\u00aaG\u00b7\u00fc\u00cf \u00d0\u00d2o\u00f7\u00e3\u0086";
                        var19_6 = "WL\u00a7D*Fg\u00ba\u00b0N\r\u00bd\u00ea\u00f7\u00d3\u0097 \u00d9\u0010l\u0088\u00f8\u00bf\u0002\\\u00cc\u00aa\u00a2k\u00b4}\u0005\u0000\u009ey\u009b\u00cdf\u0098\u00fb$\u001f'!\u009c\u00c6\u00c8l\u0015 Z\u00d7\u009c\u009cB~_\u00db\u00ab\u00cd\u00c1\"[\u00c2\u00b5\u00b1\u009e\u00e3Q~)\u00b7\u0012\u00b0\u00f9\u00c02\u007f\u0088\u00f57\u00e5\u0010aN\u00fd\r\u00d1d/V-X<\u00aaDuO\u00de8M@D\u008eL\u00cc\u0085\u001cs\u0089\u00d3+3\u00f5\u00a5\u00cd\u0092\u00a0\u00e6p\u00dd\u0085\u00ae\u0004\u00c0\u00a9YT\u008a\u00a4\u00d6]|GY~\u0092\u00f7\u009a\u007f\u00b0\u00dc\rR\u00f4\u0000-(#{\u009d\u0005\u008f\u00a5\u00d4\u00e8\u0010mS\u00df\u00ef\u008b\u007f\u001b/~\u00fe\t%\u00beJ\u00b6u\u0010\u0006b\u007f5\u00db\u0081\u00f1\u001f\u0017+\u00b0\u00a1\u00cb\u007f-4\u0010\u00e7i\u0016E5\u00e1`\u00fd\u0014x\u000e\u00bf\u00f6gw<(uM\u00f0)\u0088'\u00ce\u00c0\u00f4\u00b8\b\rh\u00de\u00ff\u00a7d\u00e3\u00ca)\u0012\u0019<\u00e9\u008a\u00ec\u0019\u009f\u00b6B\u00ba\\\u00cdD\u008c\u00dc\u00f2V\u00c3~\u0018\u00d1\u00d4\u00adwa\u0092\u00aaQ\u0006\u0016\u00c1\u0085^\u00e0\u00d9U=rEq\u00c1K\u00c7\u0099\u0010\u00fb\u009fO\u00a4\u00e3\u0080J\u00c7\u00a7/\u00e6\u0003\u00c4\u0004\u0002\u00cf\u0010\u00f6Sc\u009e45{\u00da\u0096Q\u00a9\u009a\u0098P\u0005+(\u00ef3I:E\u009e\u00fb\u001bgM{\u00cd\u0087\u00e9|\u00dcO\u00ad\u00b6z\u00c2\u007f\u00ceHM\u00b1+\u0007t\u001a\fW\u0089\u00c8\u00e0.(\u0007kZ\u0010\u001d\u0088t\u00e9\u00c3\u00c9\u009a\u00cfG+\u00f0\u007fd\u00f8\u009aW\u00108\u00f9\u00ad\u00cfNF\u0093\u0004\u00d6\u008ee\u0002\tY\u00f2\u0017\u0088\u0017\u0011\u00fc\u00bb\u00e6\u0004\u00e5ik\u0081J=\u00aa\u0097/\u00e1`\u00fey\u00de\u0095\u0006\u009b\u0084Q\u00db\u00e0u\u00edY\u00d8!\u00dd\r\u00f2\u001e\u00dbv\u00ca\b\u008a12\u00ad\u00bb0\u0010\u007ff\u00ad\u00a19\u00e8\u00f1\u00c2\u00fa\u00e3Z[\u00a4\u00c8\u0098\u00a3\u00b17\u00c4HV,o\u0081$\u00c5*d\u0081\u00d5\u00df\u0004\u00eb\u00a5U\u00e0\u001b(\u0004\u0002\u00fcF\u0099\u00c5\u00bb\u0099\u00a5\u009aAw\u00a0\u001e\u00e8A\u00dc\u00f1\u00bc\u00855`\u0093.\u00bc\f\u00d9\u00c0\u00b9D\u00e9\u00c42Z\u00024\u001fJ\u00fe\u0082\u00a0[\u00ae\u00de\u00c5\u00ea\u00b6\u00c4a\u00dat\u0018\u0018\u00a7(a\u00d4\u0083\u00ca[\u00c8\u00b6\u0086\u00bfK\u00a3\u00a5\n\u00ed|dJ\u00f3\u0086\u0013\u00dc(\u00c7M/K\u0010s\u00a2\u001bo\u00f7Q\u00a5\u009e\u00a4(\u00d6\u00df]n\u00b2\u00a1\u00d7\u00b2\u00c2\u00ba]\u00e0\u00bc\u00c5d9Z- MN\u00d1\u0085T\u00b8@zxa\u0081\u0090\u00f0d\u00a5\u00920\u001b\u00c4\t\u0091\u0093\u0017\u0097q\u00fa\u000e\u00a2\u00b1dCu\u00ee\u00ca\u00d7.\u00abU}\u0005\u0012\u00d9;\u001aB\u00caE;^x\u00e0\u00bc\u00d0|_\u00d2Av~l\u0085(\u0081l\u00a7\u00ae\u00c7\u0091f\u00ab\u00f2@I\u00882kF\u00b5\u0093\u008b\u0005\u0086\u00f6o\u00e2\u009eh\u001f\u00e0\u00d1k\u00fbg`#\u00c8\u0007\u00e2\u00171q\u008e|\u0083Db\u0084\u00a0\u00a8\u00c8\u00d0\u0093\u0015\u0089R\u000bp\u00d6\u00f5\u00b5\u00aas\u00e7\u009c,\u00f3\u00fe\u00e8p!Z\u00f5\u00af#$\u001e(`\u00a3]@\u007f\u009c\u00a5\u008e^\u001a-\u0004\u00b1\u0019\u00f7E&\u0093nJ\u001d\u0085\u000b\f\u0092\u00a5'\u00fb\u0096\u0011\u00ef\u00dfs\u0018\u0016\u00f0\u00aa\u009c\u00ca\u00ae \u0007\u0089\u00ea\u0010\u00df\u00f2\u007f\u00b9M\u00e88\u008f\u00f7\u00ea\u009e\u00e2\u0084\u000eu\u00b5\t}\u00fa?\u0086\u0015\u00c4X\u00dc\u00f0@\u0083(\u0012\r\u00f9cL:O\u00f6*\u00b18\u0098\u00df2\u00cc5\u00f4\u00d8]\u0011Z\u00fb\u00c3\u009b\u0084\u00e8\u0089\u0001\u00a7\u0006\u0093\u00dc\u00f7y\u00e4\u001d\u00066\u00e6\u00d9`\u00e2\u0097\u00ebqfQ\u009a3\u00a5\u001et\u00e0\u00f9\u00bf\u00a4\u00fa\u00dd4\u00ee-<|\u00e2`c\u007fWg\u00d8u\u0097o\u00db\u00e4L*\u0089\u0003\u0014\u00f3R\u0081\u001d\u00f8\u00dej\u00c4\u00e8\u00ea\u00f8\u0019Cx\u00e5{\u00de\u0012(\u00b5&\u0091\u008b\u00bbHK\u00d8\u00e9\u0012\u00bc\u00b6\t\u0000\u000b\u0014\u00c91\u0085]\u0081\u00b6\u00df=\u0015C\u0018\u009dc\u00a4+h=\u00b7\u00aa\u00ba\u00c1.\u0010D\u00b6\u00f5\u00bf\u00a4\u00bcq\u00c4\u008b\u00fe\u001d\u000f\u0002^\u00ac\u00d5\u0010S2\u00a17\u0017 @u\u00b6#\u009a\u009e\u0080\u00ae\u00d6\u00bdP\u00dd\u00cfY\u00c0\u001b`p}\u0083\u0017n\u00fb\u00db\u00b9m==z\u009b\u00f1\u0014\u009b\u00062\u0099\"\u0003\u0082.\u0003Z7P6$\u00ffYMd\u00da\u008ek*Q]\u00f9\u00a3^P\u009f\u0080\u00e5\u00d2\u00de\u00ces.\fb\u00e1$\u00cb\u008b\u00b2\u00d2\u0013na_ \u00b1\u00ee\"\u00df\u0019(\u00d5\u00ce\u0006\u00e2\u0018\u00f99IM\u00e7\u0019\t\u0001\fx\u00046\u00aaG\u00b7\u00fc\u00cf \u00d0\u00d2o\u00f7\u00e3\u0086".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = GCMParameterSpecUtil.calcString_1073(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00c0\u0087\u00f1\u00d9Uj\u001e\u00e9\u00ac\u0092j\u00fe\u00b7-\u00e9\"\"\u00ecdv\u00f2%\u008d\u009b\u001f2n]c\u00cd?\u009eOR\u0083x\u008f#\u0014\u00f5\u0002'\u00a9!0\u00ba\u00c6\u00f5\u00c3-\u00d5\u0081t\u00b68\u00c1\u001c\u00e4\u008c\u00aa\u0092\u00a9D\u0010\u00e3\u008cT8\u009c\u00d7\u0003edl\u0084\u00b4\u0004Sv\u00ab8\u00ab\u0087u\u00f2#a\u0090\u00d3\u00d1\u008aT\u00be\u00b6\u0092^\u0014\u009e\u00cb\u00de\u00ac\u0099\u00bb\u0002\u00ae\u00d7hP\u00f0A\u0013\u00bc\u00fb\u0001mW\u00cf\u009d\u001aRe\u00fb\u00b9\u00ba*\u0011F~\\Wr\u0082\u00f5\u0096/\u0097x";
                            var19_6 = "\u00c0\u0087\u00f1\u00d9Uj\u001e\u00e9\u00ac\u0092j\u00fe\u00b7-\u00e9\"\"\u00ecdv\u00f2%\u008d\u009b\u001f2n]c\u00cd?\u009eOR\u0083x\u008f#\u0014\u00f5\u0002'\u00a9!0\u00ba\u00c6\u00f5\u00c3-\u00d5\u0081t\u00b68\u00c1\u001c\u00e4\u008c\u00aa\u0092\u00a9D\u0010\u00e3\u008cT8\u009c\u00d7\u0003edl\u0084\u00b4\u0004Sv\u00ab8\u00ab\u0087u\u00f2#a\u0090\u00d3\u00d1\u008aT\u00be\u00b6\u0092^\u0014\u009e\u00cb\u00de\u00ac\u0099\u00bb\u0002\u00ae\u00d7hP\u00f0A\u0013\u00bc\u00fb\u0001mW\u00cf\u009d\u001aRe\u00fb\u00b9\u00ba*\u0011F~\\Wr\u0082\u00f5\u0096/\u0097x".length();
                            var16_7 = 80;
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
                            var20_3[var18_4++] = GCMParameterSpecUtil.calcString_1073(var21_9).intern();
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
                GCMParameterSpecUtil.listOfString = var20_3;
                GCMParameterSpecUtil.listOfString_1 = new String[30];
                6795416555136523158L ^ var11;
                GCMParameterSpecUtil.CONST_3901 = "=RH=";
                GCMParameterSpecUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[11];
                var3_13 = 0;
                var4_14 = "BIVX\u00bb\u00ba\u000f\u00ec\u0092L\u001c\u00e0\u00f9\u00a7\u0014\"\u00de\u00df\u009b\u00e5\u00b9\u00ce\u00a4\u0017vH\u009c\u00dbP)2 bi\u00da\u00aeA\u001a\u00f4\u00e6\u00c3\u0083\u00eb%\u00f6\u00ef\u00d9\u00c5Sx\u00a7P|\u00ec\u0007\u0091\u000e\u00dc\u0011\u0006|\u00e1\u00d5\u001ee\u0088\u00a3\u009fA\u00a3\u0086\u00cc";
                var5_15 = "BIVX\u00bb\u00ba\u000f\u00ec\u0092L\u001c\u00e0\u00f9\u00a7\u0014\"\u00de\u00df\u009b\u00e5\u00b9\u00ce\u00a4\u0017vH\u009c\u00dbP)2 bi\u00da\u00aeA\u001a\u00f4\u00e6\u00c3\u0083\u00eb%\u00f6\u00ef\u00d9\u00c5Sx\u00a7P|\u00ec\u0007\u0091\u000e\u00dc\u0011\u0006|\u00e1\u00d5\u001ee\u0088\u00a3\u009fA\u00a3\u0086\u00cc".length();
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
lbl85:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "-B\u00ba\u0013\u009d\u00a7\u00e6\u0084\u00a6\b\u00cfh\u000f\u00b7\"0";
                    var5_15 = "-B\u00ba\u0013\u009d\u00a7\u00e6\u0084\u00a6\b\u00cfh\u000f\u00b7\"0".length();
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
lbl98:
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
lbl111:
                // 1 sources

                ** continue;
            }
        }
        GCMParameterSpecUtil.listOfLong = var6_12;
        GCMParameterSpecUtil.listOfInteger = new Integer[11];
        var11 ^ 1639987450766685882L;
        GCMParameterSpecUtil.CONST_3902 = 12;
        var11 ^ 5353359593598076081L;
        GCMParameterSpecUtil.CONST_3904 = 256;
        var11 ^ 8912401431436203923L;
        GCMParameterSpecUtil.CONST_3906 = 128;
        GCMParameterSpecUtil.listOfString[0] = "\u00b9!`h\u00a2\u00bd\u00cb#";
        GCMParameterSpecUtil.listOfString[1] = "m:N\nK\u00d3\u00d3\u00d0\u00fc\u0090\u00c5n\u00ea\t\u0097\u00d7";
        GCMParameterSpecUtil.listOfString[3] = "\u0089\u00ba\u0089\u00f4HVAz";
        GCMParameterSpecUtil.listOfString[10] = "H\u0091\u00d9\u00aatP`\u00e2";
        GCMParameterSpecUtil.listOfString[14] = "Z\u00ae\u00b2\u00b3q\u00b9;a";
        GCMParameterSpecUtil.listOfString_2[12] = "java/lang/Byte";
        GCMParameterSpecUtil.listOfString_2[13] = "java/lang/Integer";
        GCMParameterSpecUtil.listOfString_2[18] = "java/lang/Boolean";
        GCMParameterSpecUtil.listOfString_2[21] = "java/lang/Void";
    }

    private static Throwable calcThrowable_41(Throwable throwable) {
        return throwable;
    }

    private static String calcString_1073(byte[] byArray) {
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

    private static String calcString_1074(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3982;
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
            GCMParameterSpecUtil.listOfString_1[n2] = GCMParameterSpecUtil.calcString_1073(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1316(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = GCMParameterSpecUtil.calcString_1074(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1504(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1311(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6E89;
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
            GCMParameterSpecUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1312(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = GCMParameterSpecUtil.calcInt_1311(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1505(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1313(long l, long l2) {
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
            case 0 -> 10;
            case 1 -> 33;
            case 2 -> 34;
            case 3 -> 32;
            case 4 -> 62;
            case 5 -> 8;
            case 6 -> 15;
            case 7 -> 29;
            case 8 -> 22;
            case 9 -> 9;
            case 10 -> 37;
            case 11 -> 7;
            case 12 -> 12;
            case 13 -> 30;
            case 14 -> 52;
            case 15 -> 11;
            case 16 -> 58;
            case 17 -> 48;
            case 18 -> 38;
            case 19 -> 17;
            case 20 -> 57;
            case 21 -> 28;
            case 22 -> 39;
            case 23 -> 53;
            case 24 -> 13;
            case 25 -> 6;
            case 26 -> 55;
            case 27 -> 0;
            case 28 -> 21;
            case 29 -> 36;
            case 30 -> 27;
            case 31 -> 61;
            case 32 -> 20;
            case 33 -> 18;
            case 34 -> 5;
            case 35 -> 46;
            case 36 -> 24;
            case 37 -> 43;
            case 38 -> 40;
            case 39 -> 1;
            case 40 -> 25;
            case 41 -> 31;
            case 42 -> 60;
            case 43 -> 19;
            case 44 -> 56;
            case 45 -> 63;
            case 46 -> 26;
            case 47 -> 50;
            case 48 -> 45;
            case 49 -> 54;
            case 50 -> 14;
            case 51 -> 2;
            case 52 -> 42;
            case 53 -> 3;
            case 54 -> 23;
            case 55 -> 47;
            case 56 -> 59;
            case 57 -> 49;
            case 58 -> 41;
            case 59 -> 44;
            case 60 -> 4;
            case 61 -> 51;
            case 62 -> 16;
            default -> 35;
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
        GCMParameterSpecUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1051() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "=$`fl{>*8E;a2\u0007ca$p%";
        objectArray[1] = "\u000fe";
        objectArray[2] = "\u001a[\u000f\u001dof\u0006A\rAur\u0016BFPqz\u0010G\u001c\u001dt~\u0005EF\u050a";
        objectArray[3] = "\n\b";
        objectArray[4] = "t\u0001";
        objectArray[5] = "\ng8/I=\u0016}:sS)\u0006~qbW!\u0000{+/R%\u0015yq\u0228";
        objectArray[6] = "4=5<+O?2$sVW,5-:";
        objectArray[7] = "5F:\u0006K;6Hb\u0004\r4-T)\u0013K\u0006+F\"\u0003\u0004';d$\u0006\u0017&:S?";
        objectArray[8] = "\u001f\u001awQoz\u001c\u0014/S)u\u0007\bdDoW\u001d\u001asC$`";
        objectArray[9] = "B->*b\r\\%$e\u000e\u0019[)~\u007fh<M/'/)\n";
        objectArray[10] = "\u0006\u007f";
        objectArray[11] = "9WWXyS2XF\u0017\u0015F'S";
        objectArray[12] = Byte.TYPE;
        GCMParameterSpecUtil.listOfString_2[12] = "java/lang/Byte";
        objectArray[13] = Integer.TYPE;
        GCMParameterSpecUtil.listOfString_2[13] = "java/lang/Integer";
        objectArray[14] = "}%\bf:&c-\u0012)V2d!H3";
        objectArray[15] = "u\u001a";
        objectArray[16] = "WN\u0013[mq^]\u001cJa0\u0013\\\u0015_vqnJ\u0006Hp+vJ\u001cie:^";
        objectArray[17] = "\u001fAUY\u0002\u0012\u0016RZH\u000eS[cJH\u0012Y\u0007";
        objectArray[18] = Boolean.TYPE;
        GCMParameterSpecUtil.listOfString_2[18] = "java/lang/Boolean";
        objectArray[19] = "\u0019{\u001a\u001dEp\u0016y\u0019\u000e\u0002w\n4'\u0019\u0012";
        objectArray[20] = "Y;q\u000fj_V9r\u001c-XJtt\u001e!O\u001d\u001bk\t+^Z.o\u0003\u0014MA;j\u000b0IA\tw\u000b'";
        objectArray[21] = Void.TYPE;
        GCMParameterSpecUtil.listOfString_2[21] = "java/lang/Void";
        objectArray[22] = "nG'4\u0005/r]%h\u001f;b^ny\u001b3d[44\u0016*h\u001b5sY-h[$u\u0000tV\\.~\u0018-BZ.n\u00124u}!t\u00136dG\u0002{\u0004?";
        objectArray[23] = "\u0018\u0003\u0005P|b\u0013\f\u0014\u001f\u0006f\u0000\r\u0004P0b\u0017";
        objectArray[24] = ",B?)K/0X=uQ; [vdU3&^,)X**\u001e>bX.6B=)Z5.]9i]t\"B?)i6\"I=uk?%U*bW9&";
        objectArray[25] = "<_";
        objectArray[26] = "H~";
        objectArray[27] = "xZz\u001a&]d@xF<ItC3W;Zr\u0006nQ \\~Fz\u001a\u0007Mc\\tZ3";
        objectArray[28] = "!7\u0013@=\"*8\u0002\u000f\\,!3\u0006U";
        objectArray[29] = "'zng\u00025(xmtE245Uc_5,|}BE!(hl";
        objectArray[30] = "*'";
        objectArray[31] = " >";
        objectArray[32] = "R[";
        objectArray[33] = "|; |\n=`!\" \u0010)p\"i1\u0017:vg47\f<z' |+<a )5+-g=.<\u001f";
        objectArray[34] = "\u000boS`S2\u0004mPs\u00145\u0018 vd\u001e4\u0013kw`\u0013%\u000ec";
        objectArray[35] = "T\u0003Du\u000b$J\u000b^:g0M\u0007\u0004 \u0001\u0014P\u0001]p@#";
        objectArray[36] = "Ze";
        objectArray[37] = "aM";
        objectArray[38] = "4\u0007";
        objectArray[39] = "\u001bu";
        objectArray[40] = "\u0014'";
        objectArray[41] = "+^";
        objectArray[42] = "j\u0005jK\u001cmj\u0005}\u0017\u0010bpN}\t\u0010ww?,PI7";
        objectArray[43] = "G]q\u0010OUG]fLCZ]\u0016fRCOZg4\f\u0016";
        objectArray[44] = "\u0013f\u001eJ2j\u000f|\u001c\u0016(~\u001f\u007fW\u0007/m\u0019:\u0015\u000b'x\u0015z\u001eJ\tS\u0013s";
        objectArray[45] = " ]O\u00117uU}D\u001e&:4sO\u0015\"`@";
        objectArray[46] = "7pr,\u007f\u0015+jppe\u0001;i;aa\t=la,l\u00101,`vd\f+,Vjl\u0014\rv|n~";
        objectArray[47] = "[Y\t\\\u0012\u0019GC\u000b\u0000\b\rW@@\u0011\f\u0005QE\u001a\\\u0001\u001c]\u0005\b\u0017\u0001\u0018AY\u000b\\\r\u0003P^\u0002\u0017N![O\u001b\u001e\u0005";
        objectArray[48] = "D\u0012~}sDX\b|!iPH\u000b70nCNNu<fVB\u000e~}H}D\u0007~6s";
        objectArray[49] = "--|(;T17~t!@!45e&S'qhc=U+1|(\u0007T/=~t\u001aD6+rh.";
        objectArray[50] = "y`.\u0007\u0017`ro?Hpbgd?\u0003K";
        objectArray[51] = "\u0002\"o*+%\t-~eG&\u0007/|*k";
        objectArray[52] = "/F\u001dGSB3\\\u001f\u001bIV#_T\nNE%\u001a\t\fUC)Z\u001dGcX/X\u001f\bOd%@\u000e\u0000OP";
        objectArray[53] = "b2\u0012\u0004\rP|:\bKYLx} \u0000EIi'\u0001\u0017lP|#\u0011\u0011pQz6\u0005\b";
        objectArray[54] = "\u0002\u0005";
        objectArray[55] = "7uLJ{^2:xR!R\u001cfHJ,x(`J^!d)f_J8";
        objectArray[56] = "\u001d_";
        objectArray[57] = "^7\u0014PQ\u0011@?\u000e\u001f\u001c\u000bZ5\u0017C\r\u0001Z\"LP\u000b\u000bY?\u0001\u001f>\u0010[;\u000bR=\u000b[:\u0007P\u0011";
        objectArray[58] = "8\u0002in\u001c|M\"ba\r30:qf\u0004zX";
        objectArray[59] = "a\u0011\u0018\u0012\u001d#a\u0011\u000fN\u0011,{Z\u000fP\u00119|+_\r@";
        objectArray[60] = "XNx\u001e7\u0005XNoB;\nB\u0005o\\;\u001fEt;\u0004l";
        objectArray[61] = "bpm\u00032m~jo_(yni$N/jh,o[%vy,~T0}#G|H.lNcdN%tachA%";
        objectArray[62] = "fcBj^0xkX%8$\u007fjgn\u0004";
        objectArray[63] = "'iJS*b;sH\u000f0v+p\u0003\u001e4~-uYS9g!5H\u000b=y<h\u0003\u001e4~-uYS;\u007f)o\u00038.r&on\u00159c\u000bt@\u00109y,";
        objectArray[64] = "d60\t\u001f\nd6'U\u0013\u0005~}'K\u0013\u0010y\fr\u0014F";
        objectArray[65] = "Z\u001fQ/)\u001bF\u0005Ss3\u000fV\u0006\u0018b7\u0007P\u0003B/:\u001e\\Cqm4\fT\u0001E";
        objectArray[66] = "G/\u001b\u0004(XY'\u0001K|D]`$\u000b`AL:\b\u0017OC];\u00196r_H/\u0000";
        objectArray[67] = "wX";
        objectArray[68] = "XT";
        objectArray[69] = "'cx\u001c<z;yz@&n+z1Q\"f-\u007fk\u001c/\u007f!?zD+a<b1Q\"f-\u007fk\u001c-g)e1w8j&e\\Z/{\u0005tlA/h-";
        objectArray[70] = "<1\u0003G-f<1\u0014\u001b!i&z\u0014\u0005!|!\u000bB[u?";
        objectArray[71] = "\u0016*\u0019W5H\n0\u001b\u000b/\\\u001a3P\u001a+T\u001c6\nW&M\u0010v\u001b\u000f\"S\r+P\u001a+T\u001c6\nW$U\u0018,P<1X\u0017,?\u001d#~\u00119\n";
        objectArray[72] = "cN\u0019WA6cN\u000e\u000bM9y\u0005\u000e\u0015M,~t_L\u001an";
        objectArray[73] = "PW9<A3%w23P|Xo!4Y50";
        objectArray[74] = "3PB\n%L/J@V?X?I\u000bG;P9LQ\n6I5\fPP>U/\fJF=\\?VV\n\u0007U=[@V\u001a\\/QDC2";
        objectArray[75] = "H22[\u0000\u007fT(0\u0007\u001akD+{\u0016\u001ecB.![\u0013zNn3\u0010\u0013~R20[\u001feC59\u0010\\GH$ \u0019\u0017IF40\u0012\u001dx^";
        objectArray[76] = "v\u001dw5Zb_$k/X>E0{,\u0013/B#}iN)Y%q)Zb~4l3T\"Jj";
        objectArray[77] = "!Z\u0006nBG\bc\u001at@\u001b\u0012w\nw\u000b\n\u0015d\f2V\f\u000eb\u0000rBG)s\u001dhL\u0007\u001d-";
        objectArray[78] = "W.=<az\u0001d$oy\u0003\u0015x#\u0000ogVefm=d_r_mygVzbdc<\u0000\u0015";
        objectArray[79] = "]8[v\u001cq\r)Y\u0011Zb\n #(Ot\u001a#\u0012mCv\u00015#/E`\u0004aJ\u007fTbc";
        objectArray[80] = "nufX=^i\u007fk[TFccOK>tbshW2@t\u000f-V6Np6h[h@~\u000fyK0\u0017`2pQkA\u000f";
        objectArray[81] = "mbZbrQ#nZ;\u0015^\u007fyw=z^\u007f\u007f3*s@ldC3$\b,\u0005";
        objectArray[82] = "*|Vt!\u0018zoZq@\u0014.jm2$7.}W$-\u0001C(Nu\u007fB;hL%*{";
        objectArray[83] = "b'\u0006Q\u0004*4'\\\u0010a\u019d[s\u0006[\u0018o#4L\f\u0000.";
        objectArray[84] = "nn7'qY{tbv@\u000f{qj#)\u0003B\u007fj3-ewr6>y\b%q?)@";
        objectArray[85] = "ZR\u0002\u001e*\r\u0006U\u0003H[M\u001eQ\\Y[\n\u0001\n\u0006T`V\u0006\u000bP%j[\u0006\u000bSU`]XZ=\u001c5\u000b\u001f_\u0001\u001f7\u0006\bL=";
        objectArray[86] = "\u000f\u0012&=\u0012v\rFq&K\tL\u0016w6r0\\\u0017g!CuP\u0015|7r8[\u001b 4\u00022]EqZ";
        objectArray[87] = "dj-95<2jwxP\u0280];r=kvfgu<=\u0007a`*9!<=g+oP";
        objectArray[88] = "\nI8!\u0017g\u001fH~5g<\u0007\u0018zKV0\u0001Gh;\\6_\u0016\u0006'\u001e;\u0013Ez7\u0003<\u001cyku\u001d'\u0004\u0013j!\u0016=a\u0014{/_2\\\u001dat\t]";
        objectArray[89] = "\u001aCPu\u0018I\u000f\u000b\u00176)\u001ct\u0007\f3\u0012AO[\u000b2D0H\\T7X\u000b\u0014[Ua)";
        objectArray[90] = "z\u0014\fxVF&\u0013\r.'\u0006;\u0019H?]\u001c \u001c3rJ\u001dx\u001dCxLC)s\u000f$\u0018F7HS#\u0019\u0010F";
        objectArray[91] = "\u0018h ]{(Nhz\u001c\u001ez!j#\u001daj\u001ec\u007f\ra\u0013N>c\u0019g,Gbs\u0019\u001e";
        objectArray[92] = "'H\u007f0J\u001d2I9$:K+6 <SCLA+6C\\}\u0004'4XJLA+6C\\}\u0004'4XJL";
        objectArray[93] = "rJj$\u000e\t\u007fGrza\u0017nHqx6@7\u001a+\u0014\u001c\u0016p\u0015zd\u0011\u001bhK";
        objectArray[94] = "n8I^JLjl\u0018HN*({\u0016NL*nk\u001bKZ\u001b+g\u0019PL*:|\u0013\nN\u00173fH\\!";
        objectArray[95] = "{\u0019e6\f\u0019-\u0019?wiOBM7a\u0010Ys\b;c\u000bOBM7a\u0010Ys\b;c\u000bOB";
        objectArray[96] = "U\t!J:,\u0003\t{\u000b_~l]s\u001d&l]\u0018\u007f\u001f=zl]s\u001d&l]\u0018\u007f\u001f=zl";
        objectArray[97] = ".'=F]\u007fu\"1OVCx& `Q*k\u0000;NI$q&:W1zz$%N\f(h,'G1";
        objectArray[98] = "*Qgvj\u001e?K2'[\\1M#r\u001cLXB:'+\u001b5\u00109.<\"*Qgvj\u001e?K2'[";
        objectArray[99] = "O#Vp\u00178\u0002z\u0005,r\t.Pl ri\u0016r^l\u00113\u000e$G";
        objectArray[100] = "I\u000fh\"\u0003\u0014\u0015\bitrS\u000f\t2\u0019NHJS&\"\u0012OK\u0005W";
        objectArray[101] = "Rc\tht \u00027M$q[\u0010d\t\u0010% \u0010`\u001a8Hg\f6N$s;\u000b7\u0018U%&\u000f1\u001ah,<Tgu";
        objectArray[102] = "2\u0018f3\bTl\u000fa+U0n\u001ef!\u000e\\\\J\"qT\n\u000bJw.\u0010U6\u0018e&\u0012\\\u000bJq=\u001bQo\u0014f:\u0003\f\u000b";
        objectArray[103] = "x\u0000\u000fH\ri$\u0007\u000e\u001e|.##W\f\u0011(\u000f\u000eK\u001e|n#X\u000b\u0002G2$Y]s";
        objectArray[104] = "s\u001d\u0016$5 /\u001a\u0017rD\u007f\"\u001cFc$\u001b~\u0017I!*kt\u0011\u0017pD";
        objectArray[105] = "]b[_:{Hc\u001dKJ.[.$S1=_4\u000eXJ}Qm^Dq!Vl\b5!q\b8\u0015\u000f4pN,e";
        objectArray[106] = "ni}\u0015\u0016\u001fbbcP|\u0011ooz\u0003\u0011 n_a\u0015\u001d\u001af\u0004$\u0005\u0010\u0005r5a\t\u0012\u001ed\u0004!\bCGx?}\u000fB\u0011\t";
        objectArray[107] = "fY\u001bV9aaS\u000fMPe{\u000f\u000fB\u00071&YU\u0016Pw!\u0012\u0013G:p+\u0006\b";
        objectArray[108] = "]BTa=!\u0001EU7L{\u001ao\u000f3*yaN\u000fb<#\f\u001c\fk+\u001a";
        objectArray[109] = "h3\u0012@>Dn-\u001d\u0019NT\u0007w\u001b\u001du\t<+\u001c\u001c#x;,C\u0019?Cg+BON";
        objectArray[110] = "5\bA</*2\u0002U'F%$OQ#*\u0017p\u000b\u0000{y@4\\Nt)09QV*F<rCI-,;xWRD";
        objectArray[111] = "\u0004<\u000e6\u0006z\u0000h_ \u0002\u001cVaW!\u0000\u001cPxTb\u0002!Yb\u000f4m";
        objectArray[112] = "<U1(V\n`R0~'OiVs~`_\u0000Q4m\u001dJp@r.C1<U1(V\n`R0~'";
        objectArray[113] = "Bty\u000eSF\u0012gu\u000b2JFbBHVhMux^__+yrRHOHuyL\r%";
        objectArray[114] = "DFtYhLHMj\u001c\u0002PBWtD\u007fS{BxOcIL+sNbUIH\u007fE|\u0010#";
        objectArray[115] = "4\u0016+FarpH/\u001feJqK\u0000\fb'DV0\u0014oJ4F&\u0004e{qJ$\u001fsJ";
        objectArray[116] = "z<\u000eB\u00038!9\u0002K\b\u00048=\u0013d\u000fm?\u001b\bJ\u0017c%=\tSo=.?\u0016JRo<7\u0014Coi>4W@R`$o\u0001/";
        objectArray[117] = "\t\u0000#\u001d<\u0018_\u0000y\\Y\u03880\u001cy_&\\^]gB`";
        objectArray[118] = "#\u0016:*s\u0001q\u00042(z<\u007f\u0016)3qPMGno)\u0004\u001aG2l-M!\u001b5m{<#\u0010)!wX}\u0007.9*<";
        objectArray[119] = "\u0012\u001f\\~$k\\\u0013\\'Cq\u0000\u0017T=?f\u0017#X:?j\u000b\u0017NFzk\u000f\u0019J\u007f?fQ\u0017DF.v\t@Z{'lR\u00165";
        objectArray[120] = "!TaAd!q\u0000%\raZwSa95!cWr\u0011Xf\u007f\u0001&\rc:x\u0000p|";
        objectArray[121] = "E0|\u0005^Z\u00130&D;\u0498|d|\u000fB\u001f\u0004#6XZ^";
        objectArray[122] = "\u0007y\u001fw\bFQyE6m\u020a>-\u001c.Q\u0018G{V7\u0002\u0000";
        objectArray[123] = "K[\u0018\\\bG\t\u001b\u0005\\f@L_\u001a\u001af\u0011Q\u001aF\u0011]MV\u001b\u0010`\u0018UZO\u001d_\u001aWXY}\r\u001bI\u000eJ@\u0004\u0001\u0012X%";
        objectArray[124] = "\u0000<Blu\u0017\u0013rQf\u0014\u0004\u000e~lao\u0017\ndFj\u0014W\u0004=\u0016v/\u000b\u0003<@\u0007wU\fiL{d\u001b\u001fc-";
        objectArray[125] = "q$\u000fh\f\u001bspXsUd#)Pt\u0001d%0S7\u0003Y,*\bal";
        objectArray[126] = "]w;$z \u000bwae\u001f\u0540dp3`nr\u0018qncu\u001b";
        objectArray[127] = "\u0005\u001ca\u001e\u0002k\\D!\u0013>t\u000e\n$3On\u000e\u0001X@T~\u001a\u0001i\u0005X|\u0001\u0017X\u0014Cv[\u0015e\u001dY-\rz";
        objectArray[128] = "F-Q+TG\u0002sUrP\u007f\u0000mQlF\u007fF}\\iPN\u0003q^rF\u007fNzP.E\u000fD|\u000e\u007f+N\u0012w\u000e~[D\u0014)_\u0010F\u0002\u001b/_-O\u0018@y0";
        objectArray[129] = "\u00078\r7\u001bLQ8Wv~\u000f>iR3E\u0006\u00055U2\u0013w\u00022\n7\u000fL^5\u000ba~";
        objectArray[130] = "\u001azWC?7F}V\u0015Nw^y\t\u0004N0A\"S\tulF#\u0005xwb\u001bd\u0002Dt`\u0016s\u0011x";
        objectArray[131] = "8\u001dRF\\~n\u001d\b\u00079\u048d\u0001\u0016\fD^yxOT\u0004S";
        objectArray[132] = "5EA$x\\{BL2AK-GZ0\u0006[D\u0012J=\u007f[4\u0018Lc.55EA$x\\{BL2A";
        objectArray[133] = "G-~\u001epL@'s\u001d\u0019RK+R\u0019}@KWoJg\u0007]'~\f$Y&";
        objectArray[134] = "Qz\u0014y^k\u00070\r*F\u0012\u0007,\nEPvP1O(\u0002uY&v";
        objectArray[135] = "\u001bx)s|\u0002Ej.,\u000e\u001bCWv6o\bBg|\fh\u001b$:\u007f1|YOv)4eg\u0015gps`\u0017\u001fa.\"\u000e";
        objectArray[136] = "\u000ft<u\u001e\rSs=#oMNyx2\u0015WU|\u0003\u007f\u0002V\r}su\u0004\b\\\u00132#\u000f\b]c8%QY3/dqTG\bscp\u00026";
        objectArray[137] = "54\u001aJsac4@\u000b\u0016\u04b8\feEN-+79BO{Z0>\u001dJgal9\u001c\u001c\u0016";
        objectArray[138] = "6}n\t\u0013K`}4Hv\u00ac\u000f,1\rM\u00014p6\f\u001bpdtnBO\u001d6wgUv";
        objectArray[139] = "\u0010?]\t\u0018\u001fDkB\u001d\u0000pRlL&\r\u0016BlT\t\t\u001c)jTU\u0014ID8W\\\u0003pD|TU\u000bMMf\u000f\u0003d";
        objectArray[140] = "Z3*3?Z\nl,<.&(\u001c\u0007^O\u001f\f8\u007fr3OS>pc";
        objectArray[141] = "6<, 1;wlf%K\u001b\u0004[\r\u000b\u0004\u0013\u001eK\u0011\u0007\u000e\u0017\u000fL\rBra+g)>-2$~f";
        objectArray[142] = "\u0014?vSA\u0013Uo<V;\u000e\u0011bjM;J\f<7@\u0000\u0016\u000b=a1GM\u001b{e[@G\u000f`\f\\F\u0012Sl1U\\I\u0005\u0003";
        objectArray[143] = "LXB\\`W\u0005CI\u0004__w\u001d\u0015YdOLA\u0012X2>";
        objectArray[144] = "KWZxl,\u001bFX\u001f-8\t7\u001bu9<\u000e\u0006^y;'\u00187\u001c\u007f-\"L^Ln/E";
        objectArray[145] = "VW\u0010\rKA\u000f\u001b\u000f\r\f*\n\n\u0015\u000bSF8[TT\u000f\u0012o[\u000eT\u000f[T\u0007\tUY*\u0002\u001a\rS[\u0017\u000b\u0000V\u00054";
        objectArray[146] = "[^\u000bM\u000ecVS\u0013\u0013a}G\\\u0010\u00116*\u001e\u000fL}\u001c|Y\u0001\u001b\r\u0011qA_";
        objectArray[147] = "p}5eGe l7\u0002\u0011a2\u001dth\u0012u5,1d\u0010n#\u001dsb\u0006kwt#s\u0004\f";
        objectArray[148] = "\u0013q\u001c!)WOv\u001dwX\u0017S\u007fYf#3NjC\u001ad\u000b\u0010-R!8\f\u0011{#q<T_/N#?]H\u0016";
        objectArray[149] = "vLP\u0017'G\u007f\u0010@\u0017^\u0011u\u001bp\u0015&\u0000c\u001aP\u00133\u0014\u0019\u0018\u0010\u0013!\u0001&\u0011L\u0003!xt\nOP1E}\u0010\u0014\u0006^";
        objectArray[150] = "Bo\u0018S7(\u0012~\u001a4g;\u0006f\u001147+\u0010v\u001b\u0005r'\u0012m\r4";
        objectArray[151] = "L\u0017!\u0002\u000b|\u001e\u0005)\u0000\u0002A\u001a\u00172 \u0012;\u0014\u001c!{R&JA?@\u000e!K\u0017N";
        objectArray[152] = "\u0017Y\u0002m!fAYX,D\u01bd.\r\u0002g=#VJH0%b";
        objectArray[153] = "\u0004Ce'7jTRg@v~F#-/rq\u0004Haywh:\u001d}8i:SMl:\u000e";
        objectArray[154] = "wAp''\u00002Fi<3k \u001d}=.<wC*eBRs\r(\"-P-\u0001((";
        objectArray[155] = "~\u0015pda\u001d>\u0017 1X\t-\u0000*75e|\fr`)^ \u000bs6X\\*\u00074 i\u0019&\u0005/6X";
        objectArray[156] = "S<9vM3@r*|,#Qm;fPO\th:dW~Ld8\u007fAO\th:dW~Ld8\u007fAO";
        objectArray[157] = "K\u007f\"+\u001a5\u001bn LL1\t\u001fj#_.Kt&uZ7u";
        objectArray[158] = "!,90;#}+8fJwp7Lz6ufK;o&}a(awpd\u001drlg3c,7`e(u\u001d";
        objectArray[159] = "\u0018\u0005-[\u000b\fV\u0002 M2\u0004\u000f\u001f\u0015KV\u0018\u0004czOR[\u0007\u0013pI\f\ni";
        objectArray[160] = "\fR7L5\u0011\\C5+v\u0015W[.Mm\u001e]2~FlF\\Bt@2\u00172";
        objectArray[161] = "z\b$}t\t%[+d;u(P fb\u0014%LFy1\u000byL6hwH'7-~3\u0005zZ\u007f}:\u0012C";
        objectArray[162] = "7\u000b\u007fnEEc\u000fc(N>v\fu.I>2\u00020nU\u0005n\u000518$Uj]\u007flI\u0007iThU\u001dP~^n.ITb\u0018eU";
        objectArray[163] = "7yfq $ay<0E\u03f9\u000e(9u~n5t>t(\u001f2saq4$nt`'E";
        objectArray[164] = "(%p_+\u000bv2wGvot#pM-\u0003Ft3\u0013{U\u00113cRz\u0000a>nJ$o(%p_+\u000bv2wGvo";
        objectArray[165] = "\u00197Hi\u0007c\u0014:P7h}\u00055S5?*\\f\u000eY\u0015|\u001bhX)\u0018q\u00036";
        objectArray[166] = "z\u0016\u001f!\u0012v;FU$hIHr!\u0012?XBo \n._^*\\|\ntzV\u0003/\u0005m5";
        objectArray[167] = "\u0001\u001b\u0017\"\u0000d\u0006T\u0017i\u001c\u0006WI\u001b\u0018\u001ec]M\u0001?y:_\u001b\\\"BfX\u001a\nS";
        objectArray[168] = "\u0003r`}'\u001d\u0001,l}-rT.|!0%\u0001~-y\\K\n6w:7\u0012F)w}";
        objectArray[169] = "{;jZ=i-;0\u001bX\u0413B0h\b&n!<7[ ";
        objectArray[170] = "\u001dwORxGMfM5(JGp\\\\=C#&ZU\u007f@S,\\\u000b..\u001dwORxGMfM5";
        objectArray[171] = "]*`V(a\u000b*:\u0017M\u001ed~`\\4$\u001c9*\u000b,e";
        objectArray[172] = "~e`V2U\"ba\u0000C\u000f$n2\u001d\u0004\u0000B>8Rx\u001fyb?S.nso?S-\u001eyia\u0002C";
        objectArray[173] = "pye\rRhq7`^\u0013\u0010,#\u0004\u0004\u0013p7-oA\u0014i,9";
        Object[] objectArray2 = objectArray;
        objectArray[174] = "yG/6JAtJ7h%TiT0aIf9\u0013a\u0006\u0019V;\u0013!=EQ:EP:B\u000e?YkfE\u000fi(";
    }

    private static Class calcClass_939(long l, long l2) {
        Class<?> clazz = null;
        int n = GCMParameterSpecUtil.calcInt_1313(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            GCMParameterSpecUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2817(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2818(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2819(long l, long l2) {
        int n = GCMParameterSpecUtil.calcInt_1313(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = GCMParameterSpecUtil.calcClass_939(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GCMParameterSpecUtil.calcClass_939(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GCMParameterSpecUtil.calcField_2817(clazz3, string2, clazz2)) != null) {
                    GCMParameterSpecUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GCMParameterSpecUtil.calcField_2818(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GCMParameterSpecUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GCMParameterSpecUtil.calcClass_939(2039276745985881L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2817(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2818(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2819(long l, long l2) {
        int n = GCMParameterSpecUtil.calcInt_1313(l, l2);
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
                clazz3 = GCMParameterSpecUtil.calcClass_939(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GCMParameterSpecUtil.calcClass_939(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GCMParameterSpecUtil.calcMethod_2817(clazz, string, clazz2, n2, classArray2)) != null) {
                        GCMParameterSpecUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GCMParameterSpecUtil.calcClass_939(2039276745985881L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GCMParameterSpecUtil.calcMethod_2818(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GCMParameterSpecUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GCMParameterSpecUtil.calcClass_939(2039276745985881L, 0L);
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

    private static MethodHandle calcMethodHandle_939(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == '\u00d4' || c == '\u00fe' || c == '\u00e7') {
                field = GCMParameterSpecUtil.calcField_2819(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = GCMParameterSpecUtil.calcMethod_2819(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1317(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = GCMParameterSpecUtil.calcMethodHandle_939(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1506(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_1183(int n, long l) {
        CallSite callSite = siteCS_1183;
        if (callSite == null) {
            callSite = siteCS_1183 = GCMParameterSpecUtil.calcCallSite_1504(MethodHandles.lookup(), "x", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GCMParameterSpecUtil.class, "calcObject_1316", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GCMParameterSpecUtil.class, "calcInt_1312", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(GCMParameterSpecUtil.class, "calcObject_1317", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

