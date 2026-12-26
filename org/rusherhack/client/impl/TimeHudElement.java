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
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.level.Level;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.EntitylistHudElement;
import org.rusherhack.client.impl.GMode;
import org.rusherhack.client.impl.Mode44;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class TimeHudElement
extends TextHudElement {
    private final StringSetting stringSetting;
    private final EnumSetting<Mode44> enumSetting;
    private final BooleanSetting booleanSetting;
    private final EnumSetting<GMode> enumSetting_1;
    private final BooleanSetting booleanSetting_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Long[] listOfLong_1;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public TimeHudElement() {
        long l = longValue ^ 0x476F3413411L;
        long cfr_ignored_0 = 0x1A1E079D83D218DDL ^ l;
        super("Time");
        TimeHudElement timeHudElement = this;
        long cfr_ignored_1 = 0x6E4BE7C208B662B1L ^ l;
        this.enumSetting = new EnumSetting<Mode44>("Mode", Mode44.REAL_LIFE);
        TimeHudElement timeHudElement2 = this;
        long cfr_ignored_2 = 0x41895C7B74B14900L ^ l;
        timeHudElement.enumSetting_1 = new EnumSetting<GMode>("Format", GMode.TWELVE);
        TimeHudElement timeHudElement3 = this;
        long cfr_ignored_3 = 0x7900AF51DA510999L ^ l;
        long cfr_ignored_4 = 0x1D8C439ECD41721L ^ l;
        this.stringSetting = new StringSetting("Custom", "h:mm:ss a").setNameVisible((2 & 5) != 0).setVisibility(() -> {
            long l = longValue ^ 0x32AD7235604BL;
            return ((GMode)((Object)((Object)this.enumSetting_1.getValue()))).equals((Object)GMode.CUSTOM);
        });
        TimeHudElement timeHudElement4 = this;
        long cfr_ignored_5 = 0x5698ECC84AF3F7B6L ^ l;
        this.booleanSetting = new BooleanSetting("Seconds", (4 ^ 5) != 0).setVisibility(() -> {
            long l = longValue ^ 0x314A1BBA5C9BL;
            String[] stringArray = EntitylistHudElement.getStringArray_21();
            boolean bl = ((GMode)((Object)((Object)this.enumSetting_1.getValue()))).equals((Object)GMode.CUSTOM);
            if (stringArray == null) {
                if (!bl) {
                    return (2 ^ 3) != 0;
                }
                bl = false;
            }
            return bl;
        });
        TimeHudElement timeHudElement5 = this;
        long cfr_ignored_6 = 0x62A903615250C0EEL ^ l;
        this.booleanSetting_1 = new BooleanSetting("AM/PM", 3 >> 1).setVisibility(() -> {
            long l = longValue ^ 0x62E887F4E6B1L;
            String[] stringArray = EntitylistHudElement.getStringArray_21();
            boolean bl = ((GMode)((Object)((Object)this.enumSetting_1.getValue()))).equals((Object)GMode.CUSTOM);
            if (stringArray != null) return bl;
            if (bl) return false;
            bl = ((GMode)((Object)((Object)this.enumSetting_1.getValue()))).equals((Object)GMode.TWELVE);
            if (stringArray != null) return bl;
            if (!bl) return false;
            return (4 ^ 5) != 0;
        });
        TimeHudElement timeHudElement6 = this;
        long cfr_ignored_7 = 0x7E5C48237BD2B9C9L ^ l;
        timeHudElement6.setDescription("Shows the time; in-game or IRL");
        Setting[] settingArray = new Setting[5];
        settingArray[2 & 5] = this.enumSetting;
        settingArray[3 >> 1] = this.enumSetting_1;
        settingArray[2] = this.stringSetting;
        settingArray[3] = this.booleanSetting;
        settingArray[4] = this.booleanSetting_1;
        timeHudElement6.registerSettings(settingArray);
    }

    @Override
    public String getText() {
        LocalTime localTime;
        Object object;
        long l;
        block14: {
            TimeHudElement timeHudElement;
            block15: {
                boolean bl;
                Object object2;
                String[] stringArray;
                block16: {
                    String string;
                    block13: {
                        GMode gMode;
                        block12: {
                            l = longValue ^ 0x3AE6F5263E8FL;
                            stringArray = EntitylistHudElement.getStringArray_21();
                            timeHudElement = object2;
                            gMode = (GMode)((Object)timeHudElement.enumSetting_1.getValue());
                            if (stringArray != null) break block12;
                            switch (gMode.ordinal()) {
                                default: {
                                    throw new MatchException(null, null);
                                }
                                case 0: {
                                    long cfr_ignored_0 = 0x4C3B47264952D4DAL ^ l;
                                    string = StringCapture.calcString_1186("'u\"\"");
                                    break block13;
                                }
                                case 1: {
                                    long cfr_ignored_1 = 0x7E2718553A052821L ^ l;
                                    string = "H:mm";
                                    break block13;
                                }
                                case 2: {
                                    gMode = timeHudElement.stringSetting.getValue();
                                }
                            }
                        }
                        string = (String)((Object)gMode);
                    }
                    object2 = string;
                    object = (GMode)((Object)timeHudElement.enumSetting_1.getValue());
                    if (stringArray != null) break block14;
                    if (((Enum)object).equals((Object)GMode.CUSTOM)) break block15;
                    bl = (Boolean)timeHudElement.booleanSetting.getValue();
                    if (stringArray != null) break block16;
                    if (bl) {
                        long cfr_ignored_2 = 0xA835E7FD4B1EA91L ^ l;
                        object2 = (String)object2 + ":ss";
                    }
                    object = (Boolean)timeHudElement.booleanSetting_1.getValue();
                    if (stringArray != null) break block14;
                    bl = (Boolean)object;
                }
                if (!bl) break block15;
                object = (GMode)((Object)timeHudElement.enumSetting_1.getValue());
                if (stringArray != null) break block14;
                if (((Enum)object).equals((Object)GMode.TWELVE)) {
                    long cfr_ignored_3 = 0x6A3E54F21C0587EEL ^ l;
                    object2 = (String)object2 + " a";
                }
            }
            object = timeHudElement.enumSetting.getValue();
        }
        if (object == Mode44.REAL_LIFE) {
            localTime = LocalTime.now();
        } else {
            Minecraft class_3102 = Globals.Minecraft;
            ClientLevel NarrationElementOutput = class_3102.level;
            long cfr_ignored_4 = 0x38F8E3FDD38B3586L ^ l;
            long cfr_ignored_5 = 0x2AD9684A9A83FC43L ^ l;
            long cfr_ignored_6 = 0xC69000F04330338L ^ l;
            long cfr_ignored_7 = 0x4C78C31B5CBADF70L ^ l;
            long cfr_ignored_8 = 0x61708BB5C046708L ^ l;
            long cfr_ignored_9 = 0x6338018797F66A9L ^ l;
            localTime = LocalTime.ofNanoOfDay(MathUtils.clamp((((Level)NarrationElementOutput).method_8532() + 6000L) % 24000L * 60L * 60L * 1000000L, 0L, 86399999999999L));
        }
        return localTime.format(DateTimeFormatter.ofPattern((String)object2));
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        TimeHudElement.longValue = VectorUtil.calcUtil3_2(-9192465109085968384L, 5732445006190186147L, MethodHandles.lookup().lookupClass()).calcLong_10(63156479431131L);
                        TimeHudElement.listOfObject = new Object[59];
                        TimeHudElement.listOfString_2 = new String[59];
                        TimeHudElement.doVoid_200();
                        TimeHudElement.map = new HashMap<K, V>(13);
                        var11 = TimeHudElement.longValue ^ 85523628096731L;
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
                        var20_3 = new String[12];
                        var18_4 = 0;
                        var17_5 = "Y\u00f0\u00d2\r\u00a7\u00fa\u009e\u0097x\u0003\u00f6=\u00d1I@T0\u00a8\u00f6\u00e1n\u008bm\u00b1'X\u00d2\u00d3\u009d\u0003\u0002\u00e0\u00cb\u00a7_J\u00abt\u00ec\u00c4\u0093\u00d8\u007f\u0006\u008a]\u00e9\u0092\u0080\u0088n&~\u00e9\u00d4\u00e0 G\u00d8\u00d4\u00df\u00b5\u00e2\u00f4\u00f2\u0010N\u00e7\u0014\u00e4\u00e9qMC\u00f3\u0018\u0089H\u00a8%\u00b1\u001b \u0019\u001b\u00da\u0091c\u00d2_6\u000b\u00e2\u00f8\u00d3jKV\u00fc$\u00b5\u00e9rvT;\u00bf!i\u00f1\u0018s\u00f2\u00b7\u00f8\u0010\u00cfq3\u00ca\u00af]\u00cdq\u00b4\u00d9\u00d3T\u00d9q\u0011\u00f7\u0010\u0093\u00e4\u00a4~p\u00ee\u00ae\u00c4\u00a6\u0086\u009c7Ns\u00e2\b\u0010\u00f1\u007f\u00a9\u00f5\u00e6\u0086;mE\u00e2NP\u0082\u00cc\u00f4\u00c1\u0010\u00ca\u00de\u00c1\u00d41\u00dc\u00aeQD\u0013\u009a\u00c1K'k\u0010\u0010\u0090:\u00a9\u00b3\u00ee\u00e9\u007f\u0099G\u00f5\u000b{m\u001c\u00ae4\u0010\u00dd\u00e0\u0005n\u00fa\u00c8\u00cegj(^t\u00bd\u00de\u001f\u0092";
                        var19_6 = "Y\u00f0\u00d2\r\u00a7\u00fa\u009e\u0097x\u0003\u00f6=\u00d1I@T0\u00a8\u00f6\u00e1n\u008bm\u00b1'X\u00d2\u00d3\u009d\u0003\u0002\u00e0\u00cb\u00a7_J\u00abt\u00ec\u00c4\u0093\u00d8\u007f\u0006\u008a]\u00e9\u0092\u0080\u0088n&~\u00e9\u00d4\u00e0 G\u00d8\u00d4\u00df\u00b5\u00e2\u00f4\u00f2\u0010N\u00e7\u0014\u00e4\u00e9qMC\u00f3\u0018\u0089H\u00a8%\u00b1\u001b \u0019\u001b\u00da\u0091c\u00d2_6\u000b\u00e2\u00f8\u00d3jKV\u00fc$\u00b5\u00e9rvT;\u00bf!i\u00f1\u0018s\u00f2\u00b7\u00f8\u0010\u00cfq3\u00ca\u00af]\u00cdq\u00b4\u00d9\u00d3T\u00d9q\u0011\u00f7\u0010\u0093\u00e4\u00a4~p\u00ee\u00ae\u00c4\u00a6\u0086\u009c7Ns\u00e2\b\u0010\u00f1\u007f\u00a9\u00f5\u00e6\u0086;mE\u00e2NP\u0082\u00cc\u00f4\u00c1\u0010\u00ca\u00de\u00c1\u00d41\u00dc\u00aeQD\u0013\u009a\u00c1K'k\u0010\u0010\u0090:\u00a9\u00b3\u00ee\u00e9\u007f\u0099G\u00f5\u000b{m\u001c\u00ae4\u0010\u00dd\u00e0\u0005n\u00fa\u00c8\u00cegj(^t\u00bd\u00de\u001f\u0092".length();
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
                            var20_3[var18_4++] = TimeHudElement.calcString_132(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\b\u00f0b\u0016It\u0080\u009e)\u0006\rL\u001e2\u00c6\u000f\u0010o\u009d\u009d\u0017X\u009e3=<#\"2\u00d9\u00dc\u00dd0";
                            var19_6 = "\b\u00f0b\u0016It\u0080\u009e)\u0006\rL\u001e2\u00c6\u000f\u0010o\u009d\u009d\u0017X\u009e3=<#\"2\u00d9\u00dc\u00dd0".length();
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
                            var20_3[var18_4++] = TimeHudElement.calcString_132(var21_9).intern();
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
                TimeHudElement.listOfString = var20_3;
                TimeHudElement.listOfString_1 = new String[12];
                TimeHudElement.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "\u00bc\u00cc_\u00b3\u00af\u00e8\u008d\u00c5\u00f6Ek\n2\u00f4\u00ccg\u0094S\u00fe!zX\u00feO\u00b4\u00f2\u00c7yP\u0080\u0083\u00bd";
                var5_15 = "\u00bc\u00cc_\u00b3\u00af\u00e8\u008d\u00c5\u00f6Ek\n2\u00f4\u00ccg\u0094S\u00fe!zX\u00feO\u00b4\u00f2\u00c7yP\u0080\u0083\u00bd".length();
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
                    var4_14 = ",\u00a9\n\u00a2\u0014\u00f1|\u00e0\u00a2\u0082L\u0087\u00c0\u00f9\\\u008d";
                    var5_15 = ",\u00a9\n\u00a2\u0014\u00f1|\u00e0\u00a2\u0082L\u0087\u00c0\u00f9\\\u008d".length();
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
        TimeHudElement.listOfLong = var6_12;
        TimeHudElement.listOfLong_1 = new Long[6];
        TimeHudElement.listOfString[4] = "!\u00da\u00cd\u00c5.\u00d9\u0084F";
        TimeHudElement.listOfString[7] = "\u009b\u00f4L\u008a\u009d\u009e&N";
        TimeHudElement.listOfString[11] = "V[v\u00a0y';\u00d8";
        TimeHudElement.listOfString_2[4] = "java/lang/Boolean";
        TimeHudElement.listOfString_2[9] = "java/lang/Void";
        TimeHudElement.listOfString_2[22] = "java/lang/Long";
        TimeHudElement.listOfString_2[25] = "java/lang/Integer";
    }

    private static MatchException calcMatchException_3(MatchException matchException) {
        return matchException;
    }

    private static String calcString_132(byte[] byArray) {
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

    private static String calcString_133(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x31AF;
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
            TimeHudElement.listOfString_1[n2] = TimeHudElement.calcString_132(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_244(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TimeHudElement.calcString_133(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_253(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_2(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3513;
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
            TimeHudElement.listOfLong_1[n2] = l4;
        }
        return listOfLong_1[n2];
    }

    private static long calcLong_3(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = TimeHudElement.calcLong_2(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_254(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_220(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 55;
            case 2 -> 13;
            case 3 -> 28;
            case 4 -> 47;
            case 5 -> 24;
            case 6 -> 21;
            case 7 -> 33;
            case 8 -> 26;
            case 9 -> 43;
            case 10 -> 58;
            case 11 -> 51;
            case 12 -> 63;
            case 13 -> 3;
            case 14 -> 17;
            case 15 -> 11;
            case 16 -> 52;
            case 17 -> 0;
            case 18 -> 54;
            case 19 -> 56;
            case 20 -> 50;
            case 21 -> 35;
            case 22 -> 60;
            case 23 -> 18;
            case 24 -> 2;
            case 25 -> 25;
            case 26 -> 6;
            case 27 -> 57;
            case 28 -> 1;
            case 29 -> 34;
            case 30 -> 53;
            case 31 -> 49;
            case 32 -> 9;
            case 33 -> 36;
            case 34 -> 10;
            case 35 -> 61;
            case 36 -> 16;
            case 37 -> 45;
            case 38 -> 41;
            case 39 -> 32;
            case 40 -> 37;
            case 41 -> 7;
            case 42 -> 15;
            case 43 -> 22;
            case 44 -> 40;
            case 45 -> 12;
            case 46 -> 14;
            case 47 -> 48;
            case 48 -> 27;
            case 49 -> 46;
            case 50 -> 44;
            case 51 -> 38;
            case 52 -> 20;
            case 53 -> 42;
            case 54 -> 31;
            case 55 -> 30;
            case 56 -> 23;
            case 57 -> 29;
            case 58 -> 59;
            case 59 -> 5;
            case 60 -> 39;
            case 61 -> 62;
            case 62 -> 4;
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
        TimeHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_200() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0014\u001dA\\Vq\b\u0007C\u0000Le\u0018\u0004\b\u0011Hm\u001e\u0001R\\Mi\u000b\u0003\b\u04c0";
        objectArray[1] = "\u0012\u0015\u00112^b\u000e\u000f\u0013nDv\u001e\fX\u007f@~\u0018\t\u00022Ez\r\u000bX[";
        objectArray[2] = "\u0012>{6Fb\u000e$yj\\v\u001e'2{[e\u0018bo}@c\u0014\"{6qy\b!O}@c\u0014\"{";
        objectArray[3] = "\u001fDH5z@\u0014KYz\u0016C\u001aI[5:";
        objectArray[4] = Boolean.TYPE;
        TimeHudElement.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "\u0006@\u0019bI\u000b\u001aZ\u001b>S\u001f\nYP/T\f\f\u001c\r)O\n\u0000\\\u0019bh\n\u001b[\u0010+h\u001b\u001dF\u0017\"\\";
        objectArray[6] = "\u0015\u00153\ni\u001e\t\u000f1Vs\n\u0019\fzGw\u0002\u001f\t \nr\u0006\n\u000bz\u0529";
        objectArray[7] = "F\u0000#\u0006\u0004\u0006Z\u001a!Z\u001e\u0012J\u0019jK\u001a\u001aL\u001c0\u0006\u0017\u0003@\\\"M\u0017\u0007\\\u0000!\u0006\u001e\u0006M\\\f]\u00126E\u0017)M\u0018\u0007";
        objectArray[8] = "\u001aL\u0010\\0\u007f\u0011C\u0001\u0013Mg\u0002D\bZ";
        objectArray[9] = Void.TYPE;
        TimeHudElement.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "X0~a\u0012UD*|=\bAT)7,\u000fRRlj*\u0014T^,~a\"OX.|.\u000esR6m&\u000eG";
        objectArray[11] = "KFf\u001c0\u001dUN|Sx\u001dODd\u0014q\u0006\u000fe\u007f\u0012r\r@IC\bn\u0018MNu\u000f";
        objectArray[12] = "\u001ep~\u001b:\u001d\u0002j|G \t\u0012i7V$\u0001\u0014lm\u001b)\u0018\u0018,\u007fP)\u001c\u0004p|\u001b+\u0007\u001cox[,F\u0010p~\u001b\u0001\u001c\u0014oKP.\r\u0003gwV-";
        objectArray[13] = "xD\tj=Ld^\u000b6'Xt]@' Kr\u0018\b!.MbD\u000bj\u0006\u007frW\u001a1=\\TY\u0000\"&^bD\u000f&#\\";
        objectArray[14] = "5\u0017KZ5(\u001c.W@7t\u0006:GC|e\u0001)A\u0006!c\u001a/MF5(=>P\\;h\t`";
        objectArray[15] = "\u001d8x\u0011\u0017G\u0001\"zM\rS\u0011!1\\\n@\u0017d|P\b_\u0013${\u0011\u0004@\u0015?rZ\u000bF\\\u0019kM\f\\\u0015\t~O\u0011G\u0000/";
        objectArray[16] = "\u0016K}<:A\nQ\u007f` U\u001aR4q'F\u001c\u0017iw<@\u0010W}<\u001bQ\rMs|/";
        objectArray[17] = "6\u001f\fw20=\u0010\u001d8S>6\u001b\u0019b";
        objectArray[18] = "\u0016\u0010.YY]\n\n,\u0005CI\u001a\tg\u0014GA\u001c\f=YBE\t\u000eg\u04a9";
        objectArray[19] = "v\u001e:r\u0005e\u0003>1}\u0014*~&\"z\u001dc\u0016";
        objectArray[20] = "\u001cD'WQa\u0017K6\u00182l\u0002F9s\u0007n\u0013U%_\u0010c";
        objectArray[21] = "Yt\u0012\u001blMZx\u0001T\u000eVPt\b.+TV";
        objectArray[22] = Long.TYPE;
        TimeHudElement.listOfString_2[22] = "java/lang/Long";
        objectArray[23] = "(O|0?\u0004(Okl3\u000b2\u0004kr3\u001e5u>-j";
        objectArray[24] = "}\u0017+o\u000f#~\u001b8 G8e\u001b<z\u000f\u0013v\u00028ZH:r02|L6c\u00028|";
        objectArray[25] = Integer.TYPE;
        TimeHudElement.listOfString_2[25] = "java/lang/Integer";
        objectArray[26] = "@\u007fy\"\\f@\u007fn~PiZ4n`P|]E>=\u0001";
        objectArray[27] = "G}k;zJ[gig`^Kd\"vdVMax;iOA!Kyg]Ic\u007f";
        objectArray[28] = "\u0016\u001f\u000eF#z\n\u0005\f\u001a9n\u001a\u0006G\u000b>}\u001cC\u001c\u001c8c\nC$\t%g,\u0019\u0000\u0004\"";
        objectArray[29] = "9\u007fqT\u001d\br?j\u001a\"\u01dd\u0000zhY\u0019C1\"}N\u001c";
        objectArray[30] = "\rn\rue]\u0018bA<TS\n/b'0A\nSV?;U\u0017j\u0005t>Mg";
        objectArray[31] = "sS](\u0010j?\u00144/\t*$\nOB\u001a&\"\u0007D{Im'\u001f4yK(}\u0015^>\u0013k!n";
        objectArray[32] = "fQ?\u0001>N*\u0016V\f$\u001f9\n?\u000f^\u0013#Uo\u0006c\u0001<\u001clk";
        objectArray[33] = ")`W\u001b$\fru\b\u0004\\[)iR\u001a\u000b\fv4\tv3\u00045mZ\ngW4;";
        objectArray[34] = "b\u0003/\u001bjV)C4UU\u047f[\u0000r\u000b7]+](Yd";
        objectArray[35] = "y=e.;Yq!r,\u0002Ds=\u0015;}Rl{n3aEnB";
        objectArray[36] = "\u001aBLQ\u0003n\u001aEO\u0018bgLCi\u000b\u0019}K^S\u000b\u001em!\u000f\fQ\u0006#\u0019SV\u0017\b\u001c\u001aBLQ\u0003n\u001aEO\u0018b";
        objectArray[37] = "f8w\u0010@\u0011%9iF=\n;9jBT\u0006\u00027jRP`geq\u001fF\n =2C=";
        objectArray[38] = "D4\u0005FNI\u0019nW\u0015>B\u0016v4EEX\u0011k\u000eEBH{:Q\u001fZ\u0006Cf\u000bYT9D4\u0005FNI\u0019nW\u0015>";
        objectArray[39] = "/+LO/[%1BPHQs%@Z4Fd\u0011L]4Jx%Z!!\u0015t8^P8Uyw!\u001f+PwvEEr[\u007fJ";
        objectArray[40] = "muzFj\bxqfZ\u0014E\u00041a^~Q>gb\u0001mi9ngP,Som8C\u0014";
        objectArray[41] = "w>\u0019ZW\u001d<~\u0002\u0014h\u02f8N;\u0000WSV\u007fc\u0015@V";
        objectArray[42] = "l\u001c\u000f=\u0018e'\\\u0014s'wUL\u001e8XxjYS2C\u001e9R\u0016=A!,\u001f\u001c&'";
        objectArray[43] = "I8\t*\u0006o\u0019,HcemH\u001a\u0011m\u0019g\\$x,\u0007nLzBz\u00041_B\u0017k\u00141E'G\u007fUx&";
        objectArray[44] = "\"\u000e_|W.nI6Jh^Xm{\u0016\t.uYV+Ei";
        objectArray[45] = "6SV)\ba>OA+1}5jO7V]5`O 1t=G])\u000bj2U^Q\\e+T\u001f*Ty<V&";
        objectArray[46] = "\u0015dVrg?VeH$\u001a0FfR ] /9\u00142*5E~LqvN\u0015dVrg?VeH$\u001a";
        objectArray[47] = "\b}W\r!X\bzTD@Q^|j_%GmaWW*N^\u0000\u0017\r?\u001aHjPU|F3;QM{KA;VN2*";
        objectArray[48] = "(XsIA\u0015,\\c\b>qY\u007fYozjZ{\u001d\u0004PEeI#\u0000TU$";
        objectArray[49] = "\u0001{I\u001bY4U(HM5-\u00036T\u0015Y\u001f^w\u000fH5&\b!O\n\u000f8\u00073Lr";
        objectArray[50] = "\u0019\u0010}Eot\u001b\u001byW\u0006~I\u0007[Q}n^\u001ao@gbB{*^bo\u001cA|]=|$EtGo9@\u001f-Lg\u0005";
        objectArray[51] = "2(b.\u0003O:4u,:Z8-w?F40-cmYQ`9\"$:\t=3xn\u0000_>lkV";
        objectArray[52] = ".%7U\u0004Yee,\u001b;\u040f\u0017&jEYRg{0\u0017\n";
        objectArray[53] = "!+~l3UspoaA\u0007\u0011ssi+\u0013+%p68+,,ugy\u0011z/*tA";
        objectArray[54] = ";`KS\u0011o,i\u001fJt\u03f3P}GWL}*zPC\u0010\f";
        objectArray[55] = "\u0013|i\t\u0005$X<rG:\u0236*{w\r\u0001>X{p\u000eH";
        objectArray[56] = "\u001dPr<T\t\u001eT= ?Q\u0014i#(^Y\u0007Px=\u0001F";
        objectArray[57] = "N\u0005|MV0\u0002B\u0015lkV,\u007fP'\b0\u0019Ru\u001aDw";
        Object[] objectArray2 = objectArray;
        objectArray[58] = "9<\u0010{\u0002=;?\u0019yzl?3\u00049zi=1\u001a9@w2#\u0019A\u0014a0!\u0019{\nn\"\"a/\u001cl \"[1\u0013~#Z\u000f'\u0011|#`\u0011(\u0003\u007f[";
    }

    private static Class calcClass_200(long l, long l2) {
        Class<?> clazz = null;
        int n = TimeHudElement.calcInt_220(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TimeHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_600(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_601(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_602(long l, long l2) {
        int n = TimeHudElement.calcInt_220(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = TimeHudElement.calcClass_200(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TimeHudElement.calcClass_200(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TimeHudElement.calcField_600(clazz3, string2, clazz2)) != null) {
                    TimeHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TimeHudElement.calcField_601(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TimeHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TimeHudElement.calcClass_200(1214354851768078L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_600(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_601(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_602(long l, long l2) {
        int n = TimeHudElement.calcInt_220(l, l2);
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
                clazz3 = TimeHudElement.calcClass_200(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TimeHudElement.calcClass_200(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TimeHudElement.calcMethod_600(clazz, string, clazz2, n2, classArray2)) != null) {
                        TimeHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TimeHudElement.calcClass_200(1214354851768078L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TimeHudElement.calcMethod_601(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TimeHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TimeHudElement.calcClass_200(1214354851768078L, 0L);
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

    private static MethodHandle calcMethodHandle_200(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ec' || c == '\u00cd' || c == 'O' || c == '\u00d2') {
                field = TimeHudElement.calcField_602(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TimeHudElement.calcMethod_602(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_245(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TimeHudElement.calcMethodHandle_200(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_255(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TimeHudElement.class, "calcObject_244", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TimeHudElement.class, "calcLong_3", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(TimeHudElement.class, "calcObject_245", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

