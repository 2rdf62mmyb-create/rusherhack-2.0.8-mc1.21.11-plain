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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.Mode38;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Timestamps
extends ToggleableModule {
    private final ColorSetting colorSetting;
    private final ColorSetting colorSetting_1;
    private final BooleanSetting booleanSetting;
    private final EnumSetting<Mode38> enumSetting;
    public static Timestamps timestamps;
    private final BooleanSetting booleanSetting_1;
    private final StringSetting stringSetting;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe(priority=-999)
    private void setEventAddChat(EventAddChat object) {
        long l = longValue ^ 0x6AC659CA53D8L;
        String string = PlayerInfoUtil.getString_4();
        Timestamps timestamps = object2;
        Object object2 = object;
        object = timestamps;
        if (string == null) {
            long cfr_ignored_0 = 0x5F7CB828161D0C3DL ^ l;
            if (((EventAddChat)object2).getChatComponent().getString().startsWith("[rusherhack]")) {
                return;
            }
            Object object3 = object2;
            ((EventAddChat)object3).setChatComponent((Component)((Timestamps)object).getclass_5250().method_10852(((EventAddChat)object3).getChatComponent()));
        }
    }

    public MutableComponent getclass_5250() {
        long l = longValue ^ 0x5AF048B47CA6L;
        Timestamps timestamps = timestamps2;
        Timestamps timestamps2 = Component.method_43473();
        MutableComponent class_52502 = Component.method_43470((String)timestamps.getSimpleDateFormat().format(new Date())).method_10862(Style.EMPTY.method_36139(timestamps.colorSetting.getValueRGB()));
        Style class_25832 = Style.EMPTY.method_36139(timestamps.colorSetting_1.getValueRGB());
        timestamps2.method_10852((Component)Component.method_43470((String)((Mode38)((Object)timestamps.enumSetting.getValue())).string_1).method_10862(class_25832));
        timestamps2.method_10852((Component)class_52502);
        timestamps2.method_10852((Component)Component.method_43470((String)(((Mode38)((Object)timestamps.enumSetting.getValue())).string + ((Boolean)timestamps.booleanSetting_3.getValue() != false ? " " : ""))).method_10862(class_25832));
        return timestamps2;
    }

    public SimpleDateFormat getSimpleDateFormat() {
        block13: {
            boolean bl;
            Object object;
            long l;
            block12: {
                String string;
                l = longValue ^ 0x3C89E9C11DBCL;
                String string2 = PlayerInfoUtil.getString_4();
                Timestamps timestamps = object;
                boolean bl2 = (Boolean)timestamps.booleanSetting_5.getValue();
                if (string2 == null) {
                    if (bl2) {
                        return new SimpleDateFormat((String)timestamps.stringSetting.getValue());
                    }
                    bl2 = (Boolean)timestamps.booleanSetting_1.getValue();
                }
                if (bl2) {
                    long cfr_ignored_0 = 0x4E2560B819772FB7L ^ l;
                    string = "H:mm";
                } else {
                    long cfr_ignored_1 = 0x53F9E77F91E2DD53L ^ l;
                    string = "h:mm";
                }
                object = string;
                bl = (Boolean)timestamps.booleanSetting.getValue();
                if (string2 == null) {
                    if (bl) {
                        long cfr_ignored_2 = 0x1073B88C4CD74A45L ^ l;
                        object = (String)object + ":ss";
                    }
                    bl = (Boolean)timestamps.booleanSetting_2.getValue();
                }
                if (string2 == null) {
                    if (bl) {
                        long cfr_ignored_3 = 0x6BD9B14DFC8C9375L ^ l;
                        object = (String)object + ".SSS";
                    }
                    bl = (Boolean)timestamps.booleanSetting_4.getValue();
                }
                if (string2 != null) break block12;
                if (!bl) break block13;
                bl = (Boolean)timestamps.booleanSetting_1.getValue();
            }
            if (!bl) {
                long cfr_ignored_4 = 0xB03B9C01D0034A3L ^ l;
                object = (String)object + " a";
            }
        }
        return new SimpleDateFormat((String)object);
    }

    public Timestamps() {
        long l = longValue ^ 0x194E5110A487L;
        long cfr_ignored_0 = 0x25A5CCC43FCF4514L ^ l;
        long cfr_ignored_1 = 0x3AC7A9ECD557C535L ^ l;
        super("Timestamps", "Adds time stamps to chat messages", ModuleCategory.CHAT);
        Timestamps timestamps = this;
        long cfr_ignored_2 = 0x6FA15F1021C5BE02L ^ l;
        this.colorSetting = new ColorSetting("Time Color", new Color(ChatFormatting.GRAY.method_532(), (3 & 4) != 0)).setAlphaAllowed((3 ^ 3) != 0);
        Timestamps timestamps2 = this;
        long cfr_ignored_3 = 0x7F28E93D9F819776L ^ l;
        timestamps.booleanSetting_5 = new BooleanSetting("Advanced", 3 >> 2);
        Timestamps timestamps3 = this;
        long cfr_ignored_4 = 0x2407A26D141E940BL ^ l;
        long cfr_ignored_5 = 0x442BD71E17D4391AL ^ l;
        this.stringSetting = new StringSetting("Format", "HH:mm:ss").setNameVisible((3 ^ 3) != 0);
        Timestamps timestamps4 = this;
        long cfr_ignored_6 = 0x5DB62877D29436B2L ^ l;
        this.booleanSetting_1 = new BooleanSetting("24hr", (2 & 5) != 0).setVisibility(() -> {
            long l = longValue ^ 0xAD37A83C1C4L;
            String string = PlayerInfoUtil.getString_4();
            boolean bl = (Boolean)this.booleanSetting_5.getValue();
            if (string == null) {
                if (!bl) {
                    return 3 >> 1;
                }
                bl = false;
            }
            return bl;
        });
        Timestamps timestamps5 = this;
        long cfr_ignored_7 = 0x418F3D6F4877BD32L ^ l;
        this.booleanSetting = new BooleanSetting("Seconds", 5 >> 2).setVisibility(() -> {
            long l = longValue ^ 0x98CFA7BAD4FL;
            String string = PlayerInfoUtil.getString_4();
            boolean bl = (Boolean)this.booleanSetting_5.getValue();
            if (string == null) {
                if (!bl) {
                    return 3 >> 1;
                }
                bl = false;
            }
            return bl;
        });
        Timestamps timestamps6 = this;
        long cfr_ignored_8 = 0x51D876F09471397EL ^ l;
        this.booleanSetting_2 = new BooleanSetting("Milliseconds", (3 & 4) != 0).setVisibility(() -> {
            long l = longValue ^ 0x7D712D20C0CL;
            String string = PlayerInfoUtil.getString_4();
            boolean bl = (Boolean)this.booleanSetting_5.getValue();
            if (string == null) {
                if (!bl) {
                    return (2 ^ 3) != 0;
                }
                bl = false;
            }
            return bl;
        });
        Timestamps timestamps7 = this;
        long cfr_ignored_9 = 0x3E05F24FB6624F22L ^ l;
        this.booleanSetting_4 = new BooleanSetting("AM/PM", (2 ^ 3) != 0).setVisibility(() -> {
            long l = longValue ^ 0x3CC364711FA1L;
            String string = PlayerInfoUtil.getString_4();
            boolean bl = (Boolean)this.booleanSetting_1.getValue();
            if (string != null) return bl;
            if (bl) return false;
            bl = (Boolean)this.booleanSetting_5.getValue();
            if (string != null) return bl;
            if (bl) return false;
            return 3 >> 1;
        });
        Timestamps timestamps8 = this;
        long cfr_ignored_10 = 0x66CBB42FC29EC208L ^ l;
        timestamps8.enumSetting = new EnumSetting<Mode38>("Punctuation", Mode38.ARROW);
        Timestamps timestamps9 = this;
        long cfr_ignored_11 = 0x8403C4124B952BAL ^ l;
        this.colorSetting_1 = new ColorSetting("Punctuation Color", new Color(ChatFormatting.DARK_GRAY.method_532(), (3 & 4) != 0)).setAlphaAllowed(3 >> 2);
        Timestamps timestamps10 = this;
        long cfr_ignored_12 = 0x48AD95C47F723A02L ^ l;
        timestamps9.booleanSetting_3 = new BooleanSetting("Space", (2 ^ 3) != 0);
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[5 >> 3] = this.stringSetting;
        this.booleanSetting_5.addSubSettings(settingArray);
        long cfr_ignored_13 = 0x1FACCEE3C73CEFE3L ^ l;
        Setting[] settingArray2 = new Setting[9];
        settingArray2[3 & 4] = this.colorSetting;
        settingArray2[5 >> 2] = this.booleanSetting_5;
        settingArray2[2] = this.booleanSetting_1;
        settingArray2[3] = this.booleanSetting;
        settingArray2[4] = this.booleanSetting_2;
        settingArray2[5] = this.booleanSetting_4;
        long cfr_ignored_14 = 0x5AD1694DD2A716DAL ^ l;
        settingArray2[6] = this.enumSetting;
        long cfr_ignored_15 = 0x41CAA4AC79FD1C62L ^ l;
        settingArray2[7] = this.colorSetting_1;
        long cfr_ignored_16 = 0x35BA0E4A6A60F6E1L ^ l;
        settingArray2[8] = this.booleanSetting_3;
        this.registerSettings(settingArray2);
        Timestamps.timestamps = this;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Timestamps.longValue = VectorUtil.calcUtil3_2(8548071036395539303L, -2670430247959141279L, MethodHandles.lookup().lookupClass()).calcLong_10(97793036955802L);
                        Timestamps.listOfObject = new Object[75];
                        Timestamps.listOfString_2 = new String[75];
                        Timestamps.doVoid_898();
                        Timestamps.map = new HashMap<K, V>(13);
                        var11 = Timestamps.longValue ^ 92961684945891L;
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
                        var20_3 = new String[19];
                        var18_4 = 0;
                        var17_5 = "E\r\u00f3=\u00a4\u0000:2\u00ec\u00af\u00ad\u00de\u00ed\u008e\u007fv\u0018\u000e_\u001e88\u00e5\u0086\n8\u0092d\u00c4\u00e4\\\u0013\u00d5\u00ce_\u00d6o\u008aa\u00a5m\u0018\u0096lU\u00a5\u00c9\u0082\u0081;Rd\u00fb\u0007<\u00e8^\u00e8\u00a6~\u00c3\u0084\u0087\u0004Zf\u0018\u00a8\u00e7\u00bad\f\u00c7~\u008b`>j+s\u00c0 \u008f{\u00bb\u00a4\u00c3\u00e6\u00ae\u0096\u00a7\u0010\u00c27a\u009a\u0005\u00b4@\u00c5<\u0011|\u000b\u0002\u001d\u00b3t\u0010+\u0001\u00e8\u00ed*qg)`\u008e\u00b7\u0000\u0011K\u008b2\u0018\u00a3\u008aW\u00a4l\u008a5z\u00c6:\u00eb?}\u0002\u0003g2Q\u00e1G^\u0099\u009a\u0085\u0018\"2=\u00a1!x\u00abf\u00deh\u00e8\u00a5\u00b9\u00dd\u00b4\u00b7\u0093O\u00b1\u009b\u00eczi\u00fc\u0010\u0086F@O\t\u0080G\u00a2_\u00c0^b\u00d8Y?TH\u0000\u00f3\u001b)\u001eR9{\u00e7j?\u000eR.\u00a8\u00b3\u0090\u00e0\u0094\t\u0018\u00b8\u00c0\n\u00c2\u00f9\n,\u00b8\u00a9r\u009a7N\bE\u00db)\u00d155\u00f4\u00ce\u00fe\u0082\u00cd\u0084Xl5\u00f9\u0087\u00e0U\u009d\u00e2\u00b5u\u00c6:\u00a1\u00d1\u00c5\u009a\u00b4^X\u00fe\u00bf\u0089w\u0096\u0018o\u008c+\u0092\u00ee$\u00ec}\u0013\u0085\u00a6\u00018\u00f5:\u0000B\u00ab\u00f9\u0082L\n\r\u0014\u0010\u0083\u00d5\u00b8\u00c9\u00e2\u00c3[\u0097\u00c01=\u00c7\u00c4\u00a3\u009a\u009b\u0010_n\u0012}7\b3\u009d=\u00a2*\u00d7\u00bc\u009fX\u0012\u0010\u0017j\u00b9\u0006o\u00d0UJ\u00a4\u00c9k\nK\u00e7,*\u0010\"\u00ae4\u00cd\u00ae\u0087O\u00ed,\u00833\u00e9\u00fa-c\u00ba\u0010\u00b7\u00f6\u00c1\u00a7\u009f\u008d3\u00a6:'\u00c9\u00d6\u00c0\u0001*\u00f3\u0018s\u0084\u00c5\u00a8\u00e1\u00f6/c\u00d4\u00fd\u00f9\r\u00c2\u00e5\u00a3\u00ca\u00ff\u00d7\u00db\u00c7\u00e7s\u00e0\u00cd";
                        var19_6 = "E\r\u00f3=\u00a4\u0000:2\u00ec\u00af\u00ad\u00de\u00ed\u008e\u007fv\u0018\u000e_\u001e88\u00e5\u0086\n8\u0092d\u00c4\u00e4\\\u0013\u00d5\u00ce_\u00d6o\u008aa\u00a5m\u0018\u0096lU\u00a5\u00c9\u0082\u0081;Rd\u00fb\u0007<\u00e8^\u00e8\u00a6~\u00c3\u0084\u0087\u0004Zf\u0018\u00a8\u00e7\u00bad\f\u00c7~\u008b`>j+s\u00c0 \u008f{\u00bb\u00a4\u00c3\u00e6\u00ae\u0096\u00a7\u0010\u00c27a\u009a\u0005\u00b4@\u00c5<\u0011|\u000b\u0002\u001d\u00b3t\u0010+\u0001\u00e8\u00ed*qg)`\u008e\u00b7\u0000\u0011K\u008b2\u0018\u00a3\u008aW\u00a4l\u008a5z\u00c6:\u00eb?}\u0002\u0003g2Q\u00e1G^\u0099\u009a\u0085\u0018\"2=\u00a1!x\u00abf\u00deh\u00e8\u00a5\u00b9\u00dd\u00b4\u00b7\u0093O\u00b1\u009b\u00eczi\u00fc\u0010\u0086F@O\t\u0080G\u00a2_\u00c0^b\u00d8Y?TH\u0000\u00f3\u001b)\u001eR9{\u00e7j?\u000eR.\u00a8\u00b3\u0090\u00e0\u0094\t\u0018\u00b8\u00c0\n\u00c2\u00f9\n,\u00b8\u00a9r\u009a7N\bE\u00db)\u00d155\u00f4\u00ce\u00fe\u0082\u00cd\u0084Xl5\u00f9\u0087\u00e0U\u009d\u00e2\u00b5u\u00c6:\u00a1\u00d1\u00c5\u009a\u00b4^X\u00fe\u00bf\u0089w\u0096\u0018o\u008c+\u0092\u00ee$\u00ec}\u0013\u0085\u00a6\u00018\u00f5:\u0000B\u00ab\u00f9\u0082L\n\r\u0014\u0010\u0083\u00d5\u00b8\u00c9\u00e2\u00c3[\u0097\u00c01=\u00c7\u00c4\u00a3\u009a\u009b\u0010_n\u0012}7\b3\u009d=\u00a2*\u00d7\u00bc\u009fX\u0012\u0010\u0017j\u00b9\u0006o\u00d0UJ\u00a4\u00c9k\nK\u00e7,*\u0010\"\u00ae4\u00cd\u00ae\u0087O\u00ed,\u00833\u00e9\u00fa-c\u00ba\u0010\u00b7\u00f6\u00c1\u00a7\u009f\u008d3\u00a6:'\u00c9\u00d6\u00c0\u0001*\u00f3\u0018s\u0084\u00c5\u00a8\u00e1\u00f6/c\u00d4\u00fd\u00f9\r\u00c2\u00e5\u00a3\u00ca\u00ff\u00d7\u00db\u00c7\u00e7s\u00e0\u00cd".length();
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
                            var20_3[var18_4++] = Timestamps.calcString_889(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00bai\u0095\u0097\u00d0[3X\u00e1\u00f0\u00e2\u00af\u00d3B\u0019 \u00ae\u00a0\u00d4\u00ea\u00b8\u00bb#%\u00bc\u0098\u0086g\u00de/R\u00ac(\u00f9IV\u00d7b\u00bfW\u00a7K\u00ea\u00cagZ\u00bb\u001e\u00d2\u00b2i\u0088\u008b\u00f3[X\u00ab\u009b\u00d1\u00da\u00d6\u0002\u00001\u0004jx;-\b\u00d7`\u00f9";
                            var19_6 = "\u00bai\u0095\u0097\u00d0[3X\u00e1\u00f0\u00e2\u00af\u00d3B\u0019 \u00ae\u00a0\u00d4\u00ea\u00b8\u00bb#%\u00bc\u0098\u0086g\u00de/R\u00ac(\u00f9IV\u00d7b\u00bfW\u00a7K\u00ea\u00cagZ\u00bb\u001e\u00d2\u00b2i\u0088\u008b\u00f3[X\u00ab\u009b\u00d1\u00da\u00d6\u0002\u00001\u0004jx;-\b\u00d7`\u00f9".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = Timestamps.calcString_889(var21_9).intern();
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
                Timestamps.listOfString = var20_3;
                Timestamps.listOfString_1 = new String[19];
                Timestamps.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u0016\u00a71S\u00b2\\\u00ea\u00c9\u00c3\u00e2\u00b2\u00bb\u00890\u00be\u00b8";
                var5_15 = "\u0016\u00a71S\u00b2\\\u00ea\u00c9\u00c3\u00e2\u00b2\u00bb\u00890\u00be\u00b8".length();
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
                    var4_14 = "M\u008cV\u00fa\u00a8J\u0091{\u00c4\u00a4\u00b2\u00cbp\u00856j";
                    var5_15 = "M\u008cV\u00fa\u00a8J\u0091{\u00c4\u00a4\u00b2\u00cbp\u00856j".length();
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
        Timestamps.listOfLong = var6_12;
        Timestamps.listOfInteger = new Integer[4];
        Timestamps.listOfString[0] = "\u00d8z\u00ce]\u00ae\u00fc\u00e3\u0095";
        Timestamps.listOfString[4] = "[\u0088\u00980\u00dde^\u00c2";
        Timestamps.listOfString[6] = "\u00ae\u00b7\u0084\u0087\u0098\u00b6\u00a7\u0082";
        Timestamps.listOfString[12] = "\u00ceib\u00f1N\u0092\u00bd`";
        Timestamps.listOfString[13] = "R\u00cb\u00c53f\u00b1`d";
        Timestamps.listOfString[14] = "\u00c2J\u0083\u00e5\u00b6\u00dexz";
        Timestamps.listOfString_2[8] = "java/lang/Boolean";
        Timestamps.listOfString_2[15] = "java/lang/Void";
        Timestamps.listOfString_2[21] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_421(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_889(byte[] byArray) {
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

    private static String calcString_890(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x512A;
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
            Timestamps.listOfString_1[n2] = Timestamps.calcString_889(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1113(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Timestamps.calcString_890(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1268(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1106(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1A3B;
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
            Timestamps.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1107(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Timestamps.calcInt_1106(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1269(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1108(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 42;
            case 2 -> 28;
            case 3 -> 51;
            case 4 -> 34;
            case 5 -> 43;
            case 6 -> 55;
            case 7 -> 12;
            case 8 -> 22;
            case 9 -> 24;
            case 10 -> 53;
            case 11 -> 54;
            case 12 -> 33;
            case 13 -> 57;
            case 14 -> 56;
            case 15 -> 17;
            case 16 -> 49;
            case 17 -> 7;
            case 18 -> 60;
            case 19 -> 0;
            case 20 -> 38;
            case 21 -> 1;
            case 22 -> 10;
            case 23 -> 19;
            case 24 -> 59;
            case 25 -> 36;
            case 26 -> 23;
            case 27 -> 21;
            case 28 -> 35;
            case 29 -> 16;
            case 30 -> 37;
            case 31 -> 50;
            case 32 -> 27;
            case 33 -> 31;
            case 34 -> 30;
            case 35 -> 6;
            case 36 -> 18;
            case 37 -> 58;
            case 38 -> 46;
            case 39 -> 62;
            case 40 -> 20;
            case 41 -> 26;
            case 42 -> 32;
            case 43 -> 47;
            case 44 -> 41;
            case 45 -> 4;
            case 46 -> 40;
            case 47 -> 15;
            case 48 -> 44;
            case 49 -> 5;
            case 50 -> 63;
            case 51 -> 25;
            case 52 -> 29;
            case 53 -> 52;
            case 54 -> 61;
            case 55 -> 48;
            case 56 -> 14;
            case 57 -> 13;
            case 58 -> 11;
            case 59 -> 3;
            case 60 -> 8;
            case 61 -> 2;
            case 62 -> 45;
            default -> 39;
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
        Timestamps.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_898() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "V)Ur2)J3W.(=Z0\u001c?,5\\5Fr)1I7\u001c\u040f";
        objectArray[1] = "\u0014\u0001N-Kh\b\u001bLqQ|\u0018\u0018\u0007`Vo\u001e]ZfMi\u0012\u001dN-{r\u0014\u001fLbWN\u001e\u0007]jWz";
        objectArray[2] = "!Q[\u0002\u001c+=KY^\u0006?-H\u0012O\u0001,+\rOI\u001a*'M[\u0002=;:WUB\t";
        objectArray[3] = "4dq(co?k`g\u0002a4`d=";
        objectArray[4] = "bn(\u000bnk~t*Wt\u007fnwaFpwhr;\u000bus}pa\u020c";
        objectArray[5] = "\"%0y\u0011\u001b)*!6l\u0003:-(\u007f";
        objectArray[6] = "*C$~[s*C3\"W|0\b3<Wi7yae\u0007";
        objectArray[7] = "L\u0017\u001d q~G\u0018\fo\u001d}I\u001a\u000e 1";
        objectArray[8] = Boolean.TYPE;
        Timestamps.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "3[o\u001a^6/AmFD\"?B&WC19\u0007}@E//\u0007[@^*2N]@E//";
        objectArray[10] = "S+#,\u0000eO1!p\u001aq_2ja\u001dbYw7g\u0006dU7#,!dN0*e!uH--l\u0015";
        objectArray[11] = "'<?eF\u001b;&=9\\\u000f+%v(X\u0007- ,eU\u001e!`>.U\u001a=<=eW\u0001%#9%P@)<?ed\u0002)7=9f\u000b.+*.Z\r-";
        objectArray[12] = ").DdlX).S8`W3eS&`B4\u0014\u0005x4\u0001";
        objectArray[13] = "\u0001\u001d\u001b\fO\u0002\u001d\u0007\u0019PU\u0016\r\u0004RAQ\u001e\u000b\u0001\b\f\\\u0007\u0007A\u0019TX\u0019\u001a\u001cRAQ\u001e\u000b\u0001\b\f^\u001f\u000f\u001bRgK\u0012\u0000\u001b=FY4\u0006\u000e\b";
        objectArray[14] = "3jrAW\f3je\u001d[\u0003)!e\u0003[\u0016.P4Z\fT";
        objectArray[15] = Void.TYPE;
        Timestamps.listOfString_2[15] = "java/lang/Void";
        objectArray[16] = "Cqg5\u000f\u001cjH{/\r@p\\k,FQwOmi\u001bWlIa)\u000f\u001cKX|3\u0001\\\u007f\u0006";
        objectArray[17] = "\u0005H;oN^\u0019R93TJ\tQr\"SY\u000f\u0014/$H_\u0003T;oyE\u001fW\u000f$H_\u0003T;";
        objectArray[18] = "vIf vOjSd|l[zP/mhS|Uu eJp\u0015rkpNpUf GUuTs]aNmRoi";
        objectArray[19] = "dc8\u0017#|dc/K/s~(/U/fyY}\u000bz";
        objectArray[20] = "\u001bn3#\u000f\u0010\u0010a\"lh\u0012\u0005j\"'S";
        objectArray[21] = Integer.TYPE;
        Timestamps.listOfString_2[21] = "java/lang/Integer";
        objectArray[22] = "k\tgk\u007feu\u0001}$7eo\u000bec>~/*~e=u`\u0006B\u007f!`m\u0001tx";
        objectArray[23] = "F{+C\u0014JZa)\u001f\u000e^Jbb\u000e\nVLg8C\u0007O@'*\b\u0007K\\{)C\u000bPM| \bHrFm9\u0001\u0003";
        objectArray[24] = "XK*y\u000fkqr6c\r7kf&`F&lu %\u001b ws,e\u000fkPb1\u007f\u0001+d<";
        objectArray[25] = "\u0015|p\u00118I\tfrM\"]\u0019e9\\&U\u001f`c\u0011+L\u0013 qZ+H\u000f|r\u0011'S\u001e{{Zdq\u0015jbS/\u007f\u001bzrX%N\u0003";
        objectArray[26] = "hV)T\u0002\u001atL+\b\u0018\u000edO`\u0019\u001c\u0006bJ:T\u0019\u0002wH`\u0501";
        objectArray[27] = ".\u0006Ey\u007fn!\u001fG6\u0002s)\u0017_}\u0015{0\u0002uw#w%\u0013";
        objectArray[28] = "\u0010i%\u0001e\n\u0010i2]i\u0005\n\"2Ci\u0010\rSc\u001a0P";
        objectArray[29] = "2A$<#',I>sI3,E";
        objectArray[30] = "X\u00143c#FIVxeS\u03b19\u0010qp+\\IY{eo";
        objectArray[31] = "\u0000Q&\u0016=\u0004RQ.h\u0322>\r@=\u000e/NCX0XW";
        objectArray[32] = "cj\u0001\u0005bD4tSC_\u00116|9C5#7l\u001e_9\u0017!\u0010\u0002\u0004/\u0011\"n\u0013X;\u001dZy\u0002@g\u0000c XC2x";
        objectArray[33] = "LbO\u0004\\a\u001ebGz\u03b7[\u001a,GF\b$\u0000+\f\u001b";
        objectArray[34] = "z4mRgs-*?\u0014Z .2P\u0000>2.N4\u000e!*86\u007f\u0011jwC";
        objectArray[35] = "\t\u007fx0wb\u0014#&f\u0014&\b;Pdl=\f\u000e}ds\"\b+\u0019>*$\u0002ydlh$\nGu8um\u0006xhd+;e";
        objectArray[36] = "\u001a\u007fjcemH\u007fb\u001d\u0135WV<{gw:\u0019ca";
        objectArray[37] = "\u0019\u0018s\u0016(m\u0004D-@K=\u0018\\LO//\u0018z]lK<K\u001aoH$1D\u001bh&";
        objectArray[38] = "COh Xm\r\u001c9=$r\u001f^B'Mu9El?Co\u001fDuG\u0015wILx-I0L\u0019\t.DwJZ0w\u001et\u001f\"";
        objectArray[39] = "T\u0019&>#%DH61_vYE2\"\b!\u0000\u0018nN3)HX*s#xXW";
        objectArray[40] = "(\u0000{p$'z\u0000s\u000e\u01ac\u001dyJ`>-\"d\u0016>h";
        objectArray[41] = "H |,d!\u001bsf(_pM`h&#\u001eIv}w0zRwt,_%Rwu4/lXb1O";
        objectArray[42] = "b]z4L61^5k67iHT?R+b4dh\f+a[ig\r,\u000f";
        objectArray[43] = "PWupiO\u0017Rub\u000f[\n[ \u007ffW3U ob1S\u0002=u1L\u0001@=}\u000f";
        objectArray[44] = "i*\\\u001auu5mYO\u0004z5(\u0007\u0013hHdo[K<\u001fc,\n\f\u007fo*&\u001fH\u0004/;5\u0001\fta#8Wt";
        objectArray[45] = "_2\u0004L2%\u0010m\u001e61%R]\u000eM+\"Og\u000eJ;H@h^\t8&Tf\u0010[J9\u001fh\u0015N'v@ro";
        objectArray[46] = "d5[Is\u0019v!\u000e\u0019\u001a^f?\u0000\\fIq\u000b\f[fEm?\u001a'z\u001e{9\u0019YkBo5aNzZ3(X\u0017 YfP";
        objectArray[47] = "f`Ch3\u001a4`K\u0016\u0529 *#Rl!Me|H";
        objectArray[48] = "\u0012r\t)O(@r\u0001Wl\u0012\u0012r\t)O(@r\u0001";
        objectArray[49] = "\"\u001894\u000ftp\u00181J\u0432NsR\"z\u0006qn\u000e|,";
        objectArray[50] = "\u0014\u00122l\u0007\u001eZ\n?:\u007f\u000bI\r3m\u00139\u001dIc4EnF\u0016=g@PO@!w\u007f^G\u00105r\u000f\u0010_\u001dc\n";
        objectArray[51] = "\u0006bnn(2]t{|SB&PB\u00043r\u0016se?hd\u0003a";
        objectArray[52] = "Xn%jxh\nn-\u0014\u0281R\u0007&.w)mTu4s\u0012";
        objectArray[53] = "w[KW\u0003v~\rWG<-x@E]P\u001f.\u0002\u001c\u0001\rH{\u0002\u001fGR'v\r\u001e@<*rRH\u0005\u0002#$NX:";
        objectArray[54] = "^8\u001ai^dNi\nf\"7Sd\u000euu`\n7Q\u0019NhBy\u0016$^9Rv";
        objectArray[55] = "7s_5]&esWK\u049b\u001c{0N1Oq4oT";
        objectArray[56] = "8\u0000dV\u0001kvS5K}`d\u0011NQ\u0014sB\n`I\u001aid\u000by1Lq2\u0003t[\u001067V\u0005";
        objectArray[57] = "\u000bT,d\u001fELQ,vyE_[`k>U6\u0001#\u007f\u001e\u0005KSa\u007f\u0016;\u000bT,d\u001fELQ,vy";
        objectArray[58] = "\u000b\u0013vvT\u0003^\u000f=roX1X>\u007f\u0017BA\u00114jS9";
        objectArray[59] = "C5\u0015.+S\u00115\u001dP\u022di\u000fv\u0004*9\u0004@)\u001e";
        objectArray[60] = "\u001c-\u0010\u0010|=\u0012#K\u0004\u00158Nal\bp.}|Q\u0000\u007f'N\u001d\u0014_l$\u001d`F\u001dl,#\"\u001a[d*],\u0014\u0000pC";
        objectArray[61] = ",\u001fEs)=~\u001fM\r\u02ff\u0007`\\Tw;j/\u0003N";
        objectArray[62] = "C\u0001np{!\u0011\u0001f\u000ex\u001bBBf?c{\u001b\u000f*a\u0011'O\u0001%|q~\u0002M{\u000e";
        objectArray[63] = "Ws\u001c\u0010`-\u0019k\u0011F\u00188\nl\u001d\u0011t\n^(MK\"]VnF\u0018i7\n)CM\u0018m\u0004q\u001b\u000eh#\u001c|Mv";
        objectArray[64] = "\u0002n,^f\u0012Pn$ \u0434(N-=ZtE\u0001r'";
        objectArray[65] = "5t\u0003\u001a3\u0003ge\u000b\u0014\u000fM\u000b2\u0010Iw\u001a{{\u001a\\3a0q\u0005\\t\u0011y{\u0010\u0018\u000f";
        objectArray[66] = "H.6O0^X\u007f&@L\u0006Ic&X 4\u0019$|?!\nT}<_r\t\u001b\"F";
        objectArray[67] = "\u0004\u001aM!QjM\u0010Xe*aC\u000bZ%QE^\u001e@Y\u0011bR\u001a[)XhG^ g\u0014cX\\]5VcPb";
        objectArray[68] = "$5=\u0003\u001a\u000ev55}\u057e4&w}\f\u0019J(y&\u0018";
        objectArray[69] = "RK\\E\u0007yC\t\u0017CwQi.!dwy\fN\u0018K\u0016hN\u0005\u001e";
        objectArray[70] = "S0\u0006\u000bmXZf\u001a\u001bR\bP:\f\n\u0005\\\rlV^R\u0004V9\u0005Yl\r\u0000%\u0015";
        objectArray[71] = "+Htuijw\u000fq \u0018owJ\u0014gba|YO `mbM?ijx&6";
        objectArray[72] = "M5/\r\u0002T\u0011r*Xs[\u00117t\u0004\u001fi@p(\\H>L(u\u0005\u000bN\u00020xSs";
        objectArray[73] = "'~\u000e\u0014G0xk\u0004\n>,\u0018>F\tF{hwL\u001c\u0002\u0000#}S\u001cEpjwFX>";
        Object[] objectArray2 = objectArray;
        objectArray[74] = "F(\u0013\u0004_^WjX\u0002/\u017a',Q\u0017WDWe[\u0002\u0013";
    }

    private static Class calcClass_800(long l, long l2) {
        Class<?> clazz = null;
        int n = Timestamps.calcInt_1108(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Timestamps.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2400(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2401(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2402(long l, long l2) {
        int n = Timestamps.calcInt_1108(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Timestamps.calcClass_800(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Timestamps.calcClass_800(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Timestamps.calcField_2400(clazz3, string2, clazz2)) != null) {
                    Timestamps.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Timestamps.calcField_2401(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Timestamps.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Timestamps.calcClass_800(273070373584176L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2400(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2401(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2402(long l, long l2) {
        int n = Timestamps.calcInt_1108(l, l2);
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
                clazz3 = Timestamps.calcClass_800(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Timestamps.calcClass_800(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Timestamps.calcMethod_2400(clazz, string, clazz2, n2, classArray2)) != null) {
                        Timestamps.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Timestamps.calcClass_800(273070373584176L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Timestamps.calcMethod_2401(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Timestamps.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Timestamps.calcClass_800(273070373584176L, 0L);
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

    private static MethodHandle calcMethodHandle_800(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'U' || c == 'h' || c == '\u00c0' || c == 'I') {
                field = Timestamps.calcField_2402(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'h' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Timestamps.calcMethod_2402(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1114(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Timestamps.calcMethodHandle_800(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1270(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Timestamps.class, "calcObject_1113", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Timestamps.class, "calcInt_1107", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Timestamps.class, "calcObject_1114", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

