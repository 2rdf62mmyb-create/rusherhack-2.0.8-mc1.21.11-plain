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
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class PairUtil
extends ToggleableModule {
    private final StringSetting stringSetting;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final StringSetting stringSetting_1;
    private final String string;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public PairUtil() {
        long l = longValue ^ 0x5C766BADE29DL;
        long cfr_ignored_0 = 0xBAC8BD19D1DE305L ^ l;
        long cfr_ignored_1 = 0x46DA800B7ED99B8FL ^ l;
        super("ChatAppend", "Automatically adds text to your chat messages", ModuleCategory.CHAT);
        PairUtil pairUtil = this;
        long cfr_ignored_2 = 0x679173A8DD70D406L ^ l;
        long cfr_ignored_3 = 0x70D440D350AE58C0L ^ l;
        this.booleanSetting_4 = new BooleanSetting("Custom", "Enable the ability to use custom text", (3 & 4) != 0);
        PairUtil pairUtil2 = this;
        long cfr_ignored_4 = 0x78DE3DD720FC3258L ^ l;
        long cfr_ignored_5 = 0x4F5042135141F32L ^ l;
        pairUtil.stringSetting_1 = new StringSetting("Text", "rusherhack");
        PairUtil pairUtil3 = this;
        long cfr_ignored_6 = 0x627700337C1640EDL ^ l;
        long cfr_ignored_7 = 0x7A92A7B4A8613312L ^ l;
        this.booleanSetting_5 = new BooleanSetting("Random", "Append a random number at the end of your message", (3 & 4) != 0);
        PairUtil pairUtil4 = this;
        long cfr_ignored_8 = 0x61FEFE9F3FF07E4BL ^ l;
        this.booleanSetting_1 = new BooleanSetting("Prefix", 5 >> 3);
        PairUtil pairUtil5 = this;
        long cfr_ignored_9 = 0x7EA4C1D670B2C3BCL ^ l;
        this.booleanSetting_3 = new BooleanSetting("Suffix", (4 ^ 5) != 0);
        PairUtil pairUtil6 = this;
        long cfr_ignored_10 = 0x33404B43F340EC5L ^ l;
        this.booleanSetting = new BooleanSetting("Between", (3 ^ 3) != 0);
        PairUtil pairUtil7 = this;
        long cfr_ignored_11 = 0x5A18261B2470C500L ^ l;
        this.booleanSetting_2 = new BooleanSetting("Separator", (3 & 5) != 0);
        PairUtil pairUtil8 = this;
        long cfr_ignored_12 = 0x2B3FE0B791DA272BL ^ l;
        this.stringSetting = new StringSetting("Separator text", "|").setVisibility(this.booleanSetting_2::getValue);
        long cfr_ignored_13 = 0x6EA42665C20D0E14L ^ l;
        this.string = "\u02b3\u1d58\u02e2\u02b0\u1d49\u02b3\u02b0\u1d43\u1d9c\u1d4f";
        Setting[] settingArray = new Setting[3 >> 1];
        settingArray[2 & 5] = this.stringSetting_1;
        this.booleanSetting_4.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[5 >> 3] = this.stringSetting;
        this.booleanSetting_2.addSubSettings(settingArray2);
        long cfr_ignored_14 = 0x18EE45BB33C46E4CL ^ l;
        Setting[] settingArray3 = new Setting[6];
        settingArray3[3 >> 2] = this.booleanSetting_4;
        settingArray3[3 >> 1] = this.booleanSetting_5;
        settingArray3[2] = this.booleanSetting_1;
        settingArray3[3] = this.booleanSetting_3;
        settingArray3[4] = this.booleanSetting;
        settingArray3[5] = this.booleanSetting_2;
        this.registerSettings(settingArray3);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private String getString() {
        var1_1 = PairUtil.longValue ^ 119104529163217L;
        var3_2 = PlayerInfoUtil.getString_4();
        v0 = (Boolean)this.booleanSetting_4.getValue();
        if (var3_2 != null) ** GOTO lbl10
        if (v0.booleanValue()) {
            v1 = (String)this.stringSetting_1.getValue();
            v2 = this;
        } else {
            v0 = Objects.requireNonNull(this);
lbl10:
            // 2 sources

            5458600306693604380L ^ var1_1;
            v1 = "\u02b3\u1d58\u02e2\u02b0\u1d49\u02b3\u02b0\u1d43\u1d9c\u1d4f";
            v2 = this;
        }
        v3 = ((Boolean)v2.booleanSetting_5.getValue()).booleanValue();
        if (var3_2 != null) ** GOTO lbl24
        if (v3 != 0) {
            8878090225205548525L ^ var1_1;
            v3 = new Random().nextInt(10000);
lbl24:
            // 2 sources

            v4 = " " + v3;
        } else {
            v4 = "";
        }
        return v1 + (String)v4;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventChatMessage(EventChatMessage var1_1) {
        var2_2 = PairUtil.longValue ^ 17683225974108L;
        var4_3 = PlayerInfoUtil.getString_4();
        var5_4 = this;
        v0 = var1_1.getMessage();
        if (var4_3 == null) {
            if (v0.startsWith("#")) {
                return;
            }
            v0 = var1_1.getMessage();
        }
        this = v0;
        v1 /* !! */  = (Boolean)var5_4.booleanSetting_2.getValue();
        if (var4_3 != null) ** GOTO lbl14
        if (v1 /* !! */ .booleanValue()) {
            v1 /* !! */  = var5_4.stringSetting.getValue();
lbl14:
            // 2 sources

            v2 = " " + ((String)v1 /* !! */ ).trim() + " ";
        } else {
            v2 = " ";
        }
        var6_5 = v2;
        v3 = (Boolean)var5_4.booleanSetting.getValue();
        if (var4_3 == null) {
            if (v3) {
                v4 = var6_5;
                this = this.replace(" ", (String)v4 + var5_4.getString() + (String)v4);
            }
            v3 = (Boolean)var5_4.booleanSetting_1.getValue();
        }
        if (var4_3 == null) {
            if (v3) {
                this = var5_4.getString() + (String)var6_5 + (String)this;
            }
            v3 = (Boolean)var5_4.booleanSetting_3.getValue();
        }
        if (v3) {
            this = (String)this + (String)var6_5 + var5_4.getString();
        }
        var1_1.setMessage((String)this);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        PairUtil.longValue = VectorUtil.calcUtil3_2(-2847178893936546279L, 6031838765031498584L, MethodHandles.lookup().lookupClass()).calcLong_10(235487828315261L);
                        PairUtil.listOfObject = new Object[50];
                        PairUtil.listOfString_2 = new String[50];
                        PairUtil.doVoid_477();
                        PairUtil.map = new HashMap<K, V>(13);
                        var11 = PairUtil.longValue ^ 128214539931731L;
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
                        var20_3 = new String[15];
                        var18_4 = 0;
                        var17_5 = "a\u00d9\u00fa\u0012\u0093%u\u00ec\u00d7\u001a\u00aaq\u0093%0^ f\u00fd=IF\u001c7\u0081\u00a8\u00dd\u000f\u000b$\u00c0\u00c4=\u00dd\u0085X\u00ca\u00ebq \u00d9\u0095\u00f1T\u008c\u0015\u0081\u009f\u0087\u0010\u00ee\u0095\u00ed\u00aaJ\u00a4\u00ae\u0011\u0081\u00b5\u00f0\u00b0xN\u0080~\u0010k\u00ab\u001d\u0091\u0016\u00e2o\u0080\u0091\u00c2]\u009a\u00d6\u00a1r\f \u00f3=j\u00aa\u00ac\u00c1\u00d8\u00b1\u00d7\u00f3\u00e1|\u00df\u0094\u00a7\u00eb\u00e3/\u00d0p\u0005\u0014tX\u00d3\u00e7\u00c1\u00b9\u0012\u00fd8\u00aa\u0010\u0000\u00dc\nyP0J\u00f5@U\u0090T\u001f\u0010\u00a4\u00df8\u00ae&\u009e\u00eaT\u00e0\u000ey[\u00b8\u00c8V\u0001\u0001\u00fe\u00e2X\u00e8\u00a7\u00ac\u00b4LS\u0001\u0083\u00d9\u00cf\u00df\u00ec8:\u00aa\u0002\u00cbg\u00db\u00d1\u00a2d\u0012\u00cf\u00ad5u\u00c61\u00a7\u00b2\u00df\u00fb\u00c3\u00afj_\u00b6?8\u009c\\\u00bf\u0084\u00f8Qm\u00e7L\u00a8\u00b0\u00c2\u00bd\u001a\u001a@\u00c3\u00ce\u0088\u00fc\u00d2xJ\u00bbH\u0097\u00ed\u009b\u0015\u00ca\u00efqvA\u00df\u009a\u0094\nx6\u00b1\u00b3HVO\u001f\u00c0\u00a13w\u000f'\u001a\u0084\u00cd>\u0010\u00c7\u00ec'\u00eeC\u00c6\u00f4S\u00ed\u0011\u00ed\u0095\u0092\u00d6SvP\u001aS\u0013\u00c3~\u00b3\u00a7\u0005\u0017>j\u0094\"\u009cr\u001f\u00ed\u0088\u00b4\u00ca3\u007f\u00f4\u00a3\u00df`S\u00ee!F\u00f4\u00fe\u00a3\u00f1P\u00b5\u00b5\u0018\u00be.\u00e0/q\u000es\u008aK\u009e\u00171\u0011\u00d70c\u00b6\u00dcc\u00db\u00f0\u00dd\u00c0\u00e1\u00df8\u00bej\u00bf\u00d2\u00ecp\u000f2!\"M\u0006q\u00dc), @\u0086\u00c5\u00b9.@\u00d8\u000f\u0001\u00e2\u00e4:\u0003\u007fv\u00f3\u00fezT{\u0085\u00b9\u00815\r\u00bel\u00f4\u00f1\u00c1\u00fe\u008a \u00acr!\u0018\u00e6[E\u00d2&\r~\b\u0095\u00f8$\tTRX\u00a1*\u0011\u009e\u00ac'\u00d8\u00daE\u00a5\u00a5.\u00beX~\u00f8\u0094\u00b4E\u00dcdT\u0093K!\u0099\u0098\u00b2\u0083\u0011X\u001bV\u00bdAz\u0007n\u008dO\u00e5\u009dF\u0011<v\u009c\u001b\u00c3\u00fai\u00c5\u00ccU\u00be?w\u00b4\u00f5\u00b4XI\u000f\u009c\u00ebA\u00a7?\u009f\u00d0\u00dc<\u001b[yY\u0082\u00a6\u00a7\u0099\u000f\u00f7\u00e8uN\u00b9v\u009d\u009d\u00ef\u00e1\u00fe&\u00fdm\u00d9q\u0004\u008fg\u00e1\u0017";
                        var19_6 = "a\u00d9\u00fa\u0012\u0093%u\u00ec\u00d7\u001a\u00aaq\u0093%0^ f\u00fd=IF\u001c7\u0081\u00a8\u00dd\u000f\u000b$\u00c0\u00c4=\u00dd\u0085X\u00ca\u00ebq \u00d9\u0095\u00f1T\u008c\u0015\u0081\u009f\u0087\u0010\u00ee\u0095\u00ed\u00aaJ\u00a4\u00ae\u0011\u0081\u00b5\u00f0\u00b0xN\u0080~\u0010k\u00ab\u001d\u0091\u0016\u00e2o\u0080\u0091\u00c2]\u009a\u00d6\u00a1r\f \u00f3=j\u00aa\u00ac\u00c1\u00d8\u00b1\u00d7\u00f3\u00e1|\u00df\u0094\u00a7\u00eb\u00e3/\u00d0p\u0005\u0014tX\u00d3\u00e7\u00c1\u00b9\u0012\u00fd8\u00aa\u0010\u0000\u00dc\nyP0J\u00f5@U\u0090T\u001f\u0010\u00a4\u00df8\u00ae&\u009e\u00eaT\u00e0\u000ey[\u00b8\u00c8V\u0001\u0001\u00fe\u00e2X\u00e8\u00a7\u00ac\u00b4LS\u0001\u0083\u00d9\u00cf\u00df\u00ec8:\u00aa\u0002\u00cbg\u00db\u00d1\u00a2d\u0012\u00cf\u00ad5u\u00c61\u00a7\u00b2\u00df\u00fb\u00c3\u00afj_\u00b6?8\u009c\\\u00bf\u0084\u00f8Qm\u00e7L\u00a8\u00b0\u00c2\u00bd\u001a\u001a@\u00c3\u00ce\u0088\u00fc\u00d2xJ\u00bbH\u0097\u00ed\u009b\u0015\u00ca\u00efqvA\u00df\u009a\u0094\nx6\u00b1\u00b3HVO\u001f\u00c0\u00a13w\u000f'\u001a\u0084\u00cd>\u0010\u00c7\u00ec'\u00eeC\u00c6\u00f4S\u00ed\u0011\u00ed\u0095\u0092\u00d6SvP\u001aS\u0013\u00c3~\u00b3\u00a7\u0005\u0017>j\u0094\"\u009cr\u001f\u00ed\u0088\u00b4\u00ca3\u007f\u00f4\u00a3\u00df`S\u00ee!F\u00f4\u00fe\u00a3\u00f1P\u00b5\u00b5\u0018\u00be.\u00e0/q\u000es\u008aK\u009e\u00171\u0011\u00d70c\u00b6\u00dcc\u00db\u00f0\u00dd\u00c0\u00e1\u00df8\u00bej\u00bf\u00d2\u00ecp\u000f2!\"M\u0006q\u00dc), @\u0086\u00c5\u00b9.@\u00d8\u000f\u0001\u00e2\u00e4:\u0003\u007fv\u00f3\u00fezT{\u0085\u00b9\u00815\r\u00bel\u00f4\u00f1\u00c1\u00fe\u008a \u00acr!\u0018\u00e6[E\u00d2&\r~\b\u0095\u00f8$\tTRX\u00a1*\u0011\u009e\u00ac'\u00d8\u00daE\u00a5\u00a5.\u00beX~\u00f8\u0094\u00b4E\u00dcdT\u0093K!\u0099\u0098\u00b2\u0083\u0011X\u001bV\u00bdAz\u0007n\u008dO\u00e5\u009dF\u0011<v\u009c\u001b\u00c3\u00fai\u00c5\u00ccU\u00be?w\u00b4\u00f5\u00b4XI\u000f\u009c\u00ebA\u00a7?\u009f\u00d0\u00dc<\u001b[yY\u0082\u00a6\u00a7\u0099\u000f\u00f7\u00e8uN\u00b9v\u009d\u009d\u00ef\u00e1\u00fe&\u00fdm\u00d9q\u0004\u008fg\u00e1\u0017".length();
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
                            var20_3[var18_4++] = PairUtil.calcString_349(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0006fC`\u00b5\\O\u00fb\u00e50N\u001d0\u0001\u00a428\u0091/8\u00a1Zzi/=\u00a5\u009a\f\u008cq?\u00f8^=?Oz\u00f76k\u00da\u00bd\u00a2]\u0084\u008b\u0001\u00d5\u00fc\u0099!t\u00c7\u00bf&\u00eb\u00c6\u008b\u00cea\u000b+\u00ad\u008c)\u00de\u001f\u00c8f\u00c4\u00f5#";
                            var19_6 = "\u0006fC`\u00b5\\O\u00fb\u00e50N\u001d0\u0001\u00a428\u0091/8\u00a1Zzi/=\u00a5\u009a\f\u008cq?\u00f8^=?Oz\u00f76k\u00da\u00bd\u00a2]\u0084\u008b\u0001\u00d5\u00fc\u0099!t\u00c7\u00bf&\u00eb\u00c6\u008b\u00cea\u000b+\u00ad\u008c)\u00de\u001f\u00c8f\u00c4\u00f5#".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = PairUtil.calcString_349(var21_9).intern();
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
                PairUtil.listOfString = var20_3;
                PairUtil.listOfString_1 = new String[15];
                PairUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "K!\u00aav\u0000\u00f47\u00b9\u0093\u0016 \u0005\u0095\u00d7GM";
                var5_15 = "K!\u00aav\u0000\u00f47\u00b9\u0093\u0016 \u0005\u0095\u00d7GM".length();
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
        PairUtil.listOfLong = var6_12;
        PairUtil.listOfInteger = new Integer[2];
        PairUtil.listOfString[3] = "\u00c9\u00faX\u00e3\u00f8d\u00d6\u008a";
        PairUtil.listOfString[4] = "\u00f6\u00dc\u00d9.\u00c7\u00e8\u00e3\u00baT\u00ce\u00daH\u00bcRX\u00d3";
        PairUtil.listOfString[5] = "\u00bb\u00b9lY\u00f5\u00db-`";
        PairUtil.listOfString[10] = "s\u00d6\u00d0\u009a\u00b0-EY\u00ae\u00d0Hx\u00ca*b\u00d4";
        PairUtil.listOfString_2[5] = "java/lang/Void";
        PairUtil.listOfString_2[11] = "java/lang/Boolean";
        PairUtil.listOfString_2[20] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_225(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_349(byte[] byArray) {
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

    private static String calcString_350(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x137B;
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
            PairUtil.listOfString_1[n2] = PairUtil.calcString_349(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_543(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PairUtil.calcString_350(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_600(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_536(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x249D;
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
            PairUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_537(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = PairUtil.calcInt_536(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_601(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_538(long l, long l2) {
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
            case 0 -> 6;
            case 1 -> 13;
            case 2 -> 34;
            case 3 -> 47;
            case 4 -> 41;
            case 5 -> 21;
            case 6 -> 40;
            case 7 -> 11;
            case 8 -> 32;
            case 9 -> 20;
            case 10 -> 1;
            case 11 -> 19;
            case 12 -> 3;
            case 13 -> 61;
            case 14 -> 23;
            case 15 -> 2;
            case 16 -> 54;
            case 17 -> 52;
            case 18 -> 0;
            case 19 -> 59;
            case 20 -> 62;
            case 21 -> 39;
            case 22 -> 43;
            case 23 -> 16;
            case 24 -> 63;
            case 25 -> 35;
            case 26 -> 45;
            case 27 -> 60;
            case 28 -> 33;
            case 29 -> 25;
            case 30 -> 58;
            case 31 -> 12;
            case 32 -> 30;
            case 33 -> 14;
            case 34 -> 28;
            case 35 -> 15;
            case 36 -> 38;
            case 37 -> 42;
            case 38 -> 57;
            case 39 -> 5;
            case 40 -> 7;
            case 41 -> 46;
            case 42 -> 36;
            case 43 -> 18;
            case 44 -> 44;
            case 45 -> 22;
            case 46 -> 56;
            case 47 -> 31;
            case 48 -> 17;
            case 49 -> 37;
            case 50 -> 9;
            case 51 -> 53;
            case 52 -> 8;
            case 53 -> 27;
            case 54 -> 50;
            case 55 -> 4;
            case 56 -> 48;
            case 57 -> 29;
            case 58 -> 55;
            case 59 -> 10;
            case 60 -> 26;
            case 61 -> 24;
            case 62 -> 51;
            default -> 49;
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
        PairUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_477() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\tM;' 9\u0015W9{:-\u0005Trj=>\u0003\u0011)}; \u0015\u0011\fh;>";
        objectArray[1] = "|\u000e\u0011yKSw\u0001\u000066Kd\u0006\t\u007f";
        objectArray[2] = "zli\u001b\u001e9fvkG\u0004-vu V\u0000%ppz\u001b\r<|0hP\r8`lk\u001b\u0001#qkbPB\u0001zz{Y\t\u000ftjkR\u0003>l";
        objectArray[3] = "y`` =4ezb|' uy)m 3s<tk;5\u007f|` \u001c$bfn`(";
        objectArray[4] = "F\u000b\u001cN>`o2\u0000T<<u&\u0010Ww-r5\u0016\u0012*+i3\u001aR>`N\"\u0007H0 z|";
        objectArray[5] = Void.TYPE;
        PairUtil.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "\u001b,P=zs\u0005$Jr\u001bd\u001b(E('";
        objectArray[7] = "E\u000e5\n3.N\u0001$ER E\n \u001f";
        objectArray[8] = " \\\u001e\tRb<F\u001cUHv,EWDL~*@\r\tIz?BW\u0178";
        objectArray[9] = "+l4D_\u00077v6\u0018E\u0013'u}\tB\u0000!0 \u000fY\u0006-p4Do\u001d+r6\u000bC!!j'\u0003C\u0015";
        objectArray[10] = "&lMS\"t-c\\\u001cNw#a^Sb";
        objectArray[11] = Boolean.TYPE;
        PairUtil.listOfString_2[11] = "java/lang/Boolean";
        objectArray[12] = "L\\\u00168\u001a&PF\u0014d\u00002@E_u\u0007!F\u0000\u0002s\u001c'J@\u00168;'QG\u001fq;6WZ\u0018x\u000f";
        objectArray[13] = "H]oCZgVUu\f\u0012gL_mK\u001b|\f~vM\u0018wCRJW\u0004bNU|P";
        objectArray[14] = "5\u0018?P\u0012s)\u0002=\f\bg9\u0001v\u001d\fo?\u0004,P\u0001v3D>\u001b\u0001r/\u0018=P\ri>\u001f4\u001bNK5\u000e-\u0012\u0005";
        objectArray[15] = "k5d,\u0007&B\fx6\u0005zX\u0018h5Nk_\u000bnp\u0013mD\rb0\u0007&c\u001c\u007f*\tfWB";
        objectArray[16] = "\u0005N^B)Y\u0019T\\\u001e3M\tW\u0017\u000f4^\u000f\u0012Z\u00036A\u000bR]B>T\tYI\u00182C\u0004O\u0017/4A\u0007]W\b\u001eT\tYI\u00182C\u0004";
        objectArray[17] = "&Z^\u0017Ws:@\\KMg*C\u0017ZIo,FM\u0017Lk9D\u0017\u0210";
        objectArray[18] = "('\u001d/.x('\ns\"w2l\nm\"b5\u001dX4r";
        objectArray[19] = "3C(wC6-K28?\"7F1{";
        objectArray[20] = Integer.TYPE;
        PairUtil.listOfString_2[20] = "java/lang/Integer";
        objectArray[21] = ";\\\u0004p\b\u0014'F\u0006,\u0012\u00007EM=\u0016\b1@\u0017p\u001b\u0011=\u0000\u0006(\u001f\u000f ]M=\u0016\b1@\u0017p\u0019\t5ZM\u001b\f\u0004:Z 6\u001b\u0015\u0019K\u0010-\u001b\u00061";
        objectArray[22] = "<RdJ\u000bv7]u\u0005fr7AANTo3]qN";
        objectArray[23] = "n\t\u0005M`r0\t\u0005$6\u0010fQZHg,'\f\bM\u001a)e\u0004YY&h8V\\$";
        objectArray[24] = "\u000ejDm\n>_4M q%X=u,\u001b\u0017Y-R0\u0017#OQG4\u000fpI0L5\u0010&4m\u0015 \u0013)[(N1LL";
        objectArray[25] = "\rx+\u001f\u0002RP9aF~\u0017\\1'B\u0004\u0000w/<e\u0003\tUHgAC\u0010Uu'\u0018\u0007\u00171u8\u001e\u0003\t\f5aZ\u0004m";
        objectArray[26] = "Y\u001dEh)h\u0000L\u0005uBKg\u0018\fk8k\u001e@\u0019z0";
        objectArray[27] = "\u0019\u0004#9C!HZ*t8<NC\u0017l\\.N?tg\u0005.G\u00024>A)#";
        objectArray[28] = "KJX\u007f&$\u001cJCx_&\u0016S}`$<\u0011NG`#,{\u001eAz$$@\u0013\\q1]KJX\u007f&$\u001cJCx_";
        objectArray[29] = "i=L\u0017\u0016!1=\u001e\u0006{w18B\u0014\u0012{\b6B\u0004\u0016\u001di.Z\u0004\u0010%05WG{";
        objectArray[30] = "'Q\u000bB\u0003\u0015f\fYG~Ss\u0013\u0000G\u0015D\u001e\u0005\u001cS\u0012To\u0019_\u0013\u0007)p\u0013\u0019B\u0003XlPYW~\u0010$\u0004\bSBQyV\r.";
        objectArray[31] = "B\u001cTV#6\u001bM\u0014KH\u0276|\u001e_U$5@_\u0002\u0007!H";
        objectArray[32] = "G|SrS\\V(\u0015gk\u001bCzOc\u0017\fTNCd\u0017\u0000HzU\u0018\u0002\u0004P)Sy\t\u0005O\u007f.$P\u0010LpAa\u000b\u0001\u0013\u0015";
        objectArray[33] = "u\u0006k\u0002\u0007i\u007f\b \u0010mmu\u0004_\u0005\u0016yq\u0017whT8w\u0014gT\u0015e%\u0011\u001a";
        objectArray[34] = "i):A}70xz\\\u0016\u0229W,sBl4.tfSd";
        objectArray[35] = "\u0012&U\u00104WKw\u0015\r_\u024f,-\u0001\u0007!PUz\u0001\u001c&";
        objectArray[36] = "\u001bZw5-.B\u000b7(F\u0212%_>6<-\\\u0007+'4";
        objectArray[37] = "L\u0007(e\u001f]L\u001c}o&{5,LT\u001fRMT)9\u001fI\u0018^";
        objectArray[38] = " #v\"v\u000ex#$3\u001bLv%a!\\\\\u001f~m0fY''v=%2 #v\"v\u000ex#$3\u001b";
        objectArray[39] = "l\u001b2FK\u00145Jr[ \u0218R\u0010fQ^\u0013+GfJY";
        objectArray[40] = "\u0011? <{2\u0017od5@jz:#7,vF{~e)\u000b";
        objectArray[41] = "uMV'\u0005 4\u0010\u0004\"x`6\u0016\\KA&#\u001bDw\u0000{q\u001e9";
        objectArray[42] = "^d\u0003qo\u0019TjHc\u0005\t^f7v~\tZu\u001f\u001b<H\\v\u000f'}\u0015\u000esr'>\u0003Q\u007f\u001dbe\u0012\u000e\u001a";
        objectArray[43] = "kw\u0017X*d2&WEA\u01c7Ur^[;g,*KJ3";
        objectArray[44] = "hI~6rs1\u0018>+\u0019\u04fcVL75cp/\u0014\"$k";
        objectArray[45] = "\u001ag?\u001di\u001c[:m\u0018\u0014[_4*\ro\u007fB!0q-\u001aL1-MlG\u001e4PNe\\^6h\u0017~Q\u001d]";
        objectArray[46] = ">yLJ3P+}JAB\u0010T$\fT.AheQ\u0006+<m'YW?\u0000,z\u000bRB";
        objectArray[47] = "$W'[xg}\u0006gF\u0013p\u001a\u0000*\\m&b\roG.\u0019vP}I,a{\u0015f\n\u0013";
        objectArray[48] = "g\u0005\u0013zNt>TSg%PY\u0000Zy_w XOhW";
        Object[] objectArray2 = objectArray;
        objectArray[49] = "[@Xr]D[O\\*'\u001cZ^JZA\u00067CXg\\KN\u001e\u0006dAzZ@J`\u0016\u0003\u0007\u001eI}'";
    }

    private static Class calcClass_422(long l, long l2) {
        Class<?> clazz = null;
        int n = PairUtil.calcInt_538(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PairUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1266(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1267(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1268(long l, long l2) {
        int n = PairUtil.calcInt_538(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PairUtil.calcClass_422(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PairUtil.calcClass_422(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PairUtil.calcField_1266(clazz3, string2, clazz2)) != null) {
                    PairUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PairUtil.calcField_1267(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PairUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PairUtil.calcClass_422(561859275466611L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1266(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1267(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1268(long l, long l2) {
        int n = PairUtil.calcInt_538(l, l2);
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
                clazz3 = PairUtil.calcClass_422(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PairUtil.calcClass_422(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PairUtil.calcMethod_1266(clazz, string, clazz2, n2, classArray2)) != null) {
                        PairUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PairUtil.calcClass_422(561859275466611L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PairUtil.calcMethod_1267(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PairUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PairUtil.calcClass_422(561859275466611L, 0L);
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

    private static MethodHandle calcMethodHandle_422(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fc' || c == '\u00d8' || c == '\u00dc' || c == '\u00a4') {
                field = PairUtil.calcField_1268(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PairUtil.calcMethod_1268(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_544(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PairUtil.calcMethodHandle_422(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_602(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PairUtil.class, "calcObject_543", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PairUtil.class, "calcInt_537", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(PairUtil.class, "calcObject_544", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

