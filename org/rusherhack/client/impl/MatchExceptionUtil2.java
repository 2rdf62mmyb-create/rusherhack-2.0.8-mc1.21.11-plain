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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.util.Mth;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.AntiAimMode;
import org.rusherhack.client.impl.AntiAimMode2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class MatchExceptionUtil2
extends ToggleableModule {
    private float floatValue;
    private final NumberSetting<Float> numberSetting;
    private final BooleanSetting booleanSetting;
    private final NumberSetting<Float> numberSetting_1;
    private final EnumSetting<AntiAimMode2> enumSetting;
    private float floatValue_1;
    private final NumberSetting<Float> numberSetting_2;
    private final EnumSetting<AntiAimMode> enumSetting_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe(priority=50)
    public void setEventUpdate(EventUpdate var1_1) {
        block34: {
            block32: {
                block33: {
                    block31: {
                        block30: {
                            var2_2 = MatchExceptionUtil2.longValue ^ 138170449285318L;
                            var4_3 = VoidUtil8.getInt_78();
                            v0 = this;
                            this = var1_1;
                            var1_1 = v0;
                            v1 = Globals.Minecraft.options.keyAttack.method_1434();
                            if (var4_3 != 0) break block30;
                            if (v1) break block31;
                            v2 /* !! */  = Globals.Minecraft.options.keyUse;
                            if (var4_3 != 0) break block32;
                            v1 = v2 /* !! */ .method_1434();
                        }
                        if (!v1) break block33;
                    }
                    return;
                }
                v3 = var1_1;
                if (var4_3 != 0) break block34;
                v2 /* !! */  = v3.enumSetting.getValue();
            }
            if (v2 /* !! */  == AntiAimMode2.OFF) {
                v3 = var1_1;
                if (var4_3 == 0) {
                    if (v3.enumSetting_1.getValue() == AntiAimMode.OFF) {
                        return;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v3 = var1_1;
            }
        }
        switch (((AntiAimMode2)v3.enumSetting.getValue()).ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                v4 = ((Float)var1_1.numberSetting.getValue()).floatValue();
                break;
            }
            case 0: {
                var5_4 = Globals.Minecraft;
                var8_5 = var5_4.player;
                v4 = ((Entity)var8_5).method_36454() + 180.0f;
                break;
            }
            case 2: {
                v5 = var1_1;
                v4 = v5.floatValue + ((Float)v5.numberSetting_2.getValue()).floatValue();
                break;
            }
            case 3: {
                v4 = var1_1.floatValue + 180.0f;
                break;
            }
            case 4: {
                var11_6 = Globals.Minecraft;
                var14_7 = var11_6.player;
                v4 = ((Entity)var14_7).method_36454() - 90.0f;
                break;
            }
            case 5: {
                var17_8 = Globals.Minecraft;
                var20_9 = var17_8.player;
                v4 = ((Entity)var20_9).method_36454();
            }
        }
        v3.floatValue = v4;
        switch (((AntiAimMode)var1_1.enumSetting_1.getValue()).ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                v6 = ((Float)var1_1.numberSetting_1.getValue()).floatValue();
                break;
            }
            case 1: {
                var23_10 = Globals.Minecraft;
                var26_11 = var23_10.player;
                v6 = ((Entity)var26_11).method_36455() + 180.0f;
                break;
            }
            case 2: {
                v6 = 90.0f;
                break;
            }
            case 3: {
                v6 = -90.0f;
                break;
            }
            case 4: {
                var29_12 = Globals.Minecraft;
                var32_13 = var29_12.player;
                if (((Entity)var32_13).tickCount % 2 == 0) {
                    v6 = 90.0f;
                    break;
                }
                v6 = -45.0f;
                break;
            }
            case 5: {
                var35_14 = Globals.Minecraft;
                var38_15 = var35_14.player;
                v6 = var1_1.floatValue_1 = ((Entity)var38_15).method_36455();
            }
        }
        if (var4_3 == 0) {
            if (((Boolean)var1_1.booleanSetting.getValue()).booleanValue()) {
                var1_1.floatValue_1 = Mth.method_15363((float)var1_1.floatValue_1, (float)-90.0f, (float)90.0f);
            }
            v7 = var1_1;
            RusherHackAPI.getRotationManager().updateRotation(v7.floatValue, v7.floatValue_1);
        }
    }

    public MatchExceptionUtil2() {
        long l = longValue ^ 0x3AC81D79829CL;
        long cfr_ignored_0 = 0x59D3C31F62F18895L ^ l;
        long cfr_ignored_1 = 0x2B3F28582A88BDCL ^ l;
        super("AntiAim", "Makes you look crazy", ModuleCategory.MISC);
        MatchExceptionUtil2 matchExceptionUtil2 = this;
        long cfr_ignored_2 = 0x76CF07646031441AL ^ l;
        this.enumSetting = new EnumSetting<AntiAimMode2>("Yaw", AntiAimMode2.JITTER);
        MatchExceptionUtil2 matchExceptionUtil22 = this;
        long cfr_ignored_3 = 0x69FDBA166E59D3ECL ^ l;
        matchExceptionUtil2.enumSetting_1 = new EnumSetting<AntiAimMode>("Pitch", AntiAimMode.DOWN);
        MatchExceptionUtil2 matchExceptionUtil23 = this;
        long cfr_ignored_4 = 0x205F6F62CBE3E888L ^ l;
        this.numberSetting_2 = new NumberSetting<Float>("SpinSpeed", Float.valueOf(5.0f), Float.valueOf(-30.0f), Float.valueOf(30.0f)).setVisibility(() -> {
            long l = longValue ^ 0x7D37B1C40B0CL;
            if (this.enumSetting.getValue() == AntiAimMode2.SPIN) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        MatchExceptionUtil2 matchExceptionUtil24 = this;
        long cfr_ignored_5 = 0x5B52370F765DEBBL ^ l;
        this.numberSetting = new NumberSetting<Float>("CustomYaw", Float.valueOf(180.0f), Float.valueOf(0.0f), Float.valueOf(360.0f)).setVisibility(() -> {
            long l = longValue ^ 0xFFD540291D8L;
            if (this.enumSetting.getValue() == AntiAimMode2.CUSTOM) {
                return (3 & 5) != 0;
            }
            return false;
        });
        MatchExceptionUtil2 matchExceptionUtil25 = this;
        long cfr_ignored_6 = 0x54CD022B52712246L ^ l;
        this.numberSetting_1 = new NumberSetting<Float>("CustomPitch", Float.valueOf(-90.0f), Float.valueOf(0.0f), Float.valueOf(90.0f)).setVisibility(() -> {
            long l = longValue ^ 0x64813491D405L;
            if (this.enumSetting_1.getValue() == AntiAimMode.CUSTOM) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        MatchExceptionUtil2 matchExceptionUtil26 = this;
        long cfr_ignored_7 = 0x45AA3AB3CDB6589CL ^ l;
        this.booleanSetting = new BooleanSetting("2b2t", 3 >> 1).setVisibility(() -> {
            long l = longValue ^ 0x3E1193A0D4C5L;
            if (this.enumSetting_1.getValue() != AntiAimMode.OFF) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        Setting[] settingArray = new Setting[(int)longValue_1];
        settingArray[5 >> 3] = this.enumSetting;
        settingArray[3 & 5] = this.enumSetting_1;
        settingArray[2] = this.numberSetting_2;
        settingArray[3] = this.numberSetting;
        settingArray[4] = this.numberSetting_1;
        settingArray[5] = this.booleanSetting;
        this.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    MatchExceptionUtil2.longValue = VectorUtil.calcUtil3_2(-322545056546847034L, -1494015907635136224L, MethodHandles.lookup().lookupClass()).calcLong_10(145504814203378L);
                    MatchExceptionUtil2.listOfObject = new Object[73];
                    MatchExceptionUtil2.listOfString_2 = new String[73];
                    MatchExceptionUtil2.doVoid_657();
                    MatchExceptionUtil2.map = new HashMap<K, V>(13);
                    var5 = MatchExceptionUtil2.longValue ^ 63787376224501L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[8];
                    var12_4 = 0;
                    var11_5 = "\u001d\u00acb\u008d\u00bd\u00ac\u00e5\u0081\u00acrq\u00b1\u00aar\u0012k\u0010\u0094B\u00a4\u00c5\u001ac\u00b5\u00e1\u00f3E8S\rj=\u00f3\u0018\u00fc\u0097\u00d2n\u008bjuo\u00b1u\u00ceg\u00df\u00f7\u00b7Y\u00f5U\u008f\u00cd%\u00dd$!\u0010\u00fb0i3S\u0019\u00d4\u00a6\u008f\u00e0\u00ba\u00e1@\u00ba9>(v<\u00f8@\u0097\u00b1*B(\u00cc\u0013\u00cb+\u00d2\u00faT8\u00eb\u00f1\u00ec\u00fc<\u00ee+\u00f5\u00d6\u00df\u00aa\u00d9\t1\u00ea\u0088\u00a2Q\u00fbz\u000b:= RS<_\u00f7\u00a8\u0003J\u00f8\u0093\u00a9\u008ff\u00c8\u00b8u\u00be\u0090\u0003\u000bbh\u00de\u00f5a6\u00f2JJ)7%";
                    var13_6 = "\u001d\u00acb\u008d\u00bd\u00ac\u00e5\u0081\u00acrq\u00b1\u00aar\u0012k\u0010\u0094B\u00a4\u00c5\u001ac\u00b5\u00e1\u00f3E8S\rj=\u00f3\u0018\u00fc\u0097\u00d2n\u008bjuo\u00b1u\u00ceg\u00df\u00f7\u00b7Y\u00f5U\u008f\u00cd%\u00dd$!\u0010\u00fb0i3S\u0019\u00d4\u00a6\u008f\u00e0\u00ba\u00e1@\u00ba9>(v<\u00f8@\u0097\u00b1*B(\u00cc\u0013\u00cb+\u00d2\u00faT8\u00eb\u00f1\u00ec\u00fc<\u00ee+\u00f5\u00d6\u00df\u00aa\u00d9\t1\u00ea\u0088\u00a2Q\u00fbz\u000b:= RS<_\u00f7\u00a8\u0003J\u00f8\u0093\u00a9\u008ff\u00c8\u00b8u\u00be\u0090\u0003\u000bbh\u00de\u00f5a6\u00f2JJ)7%".length();
                    var10_7 = 16;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = MatchExceptionUtil2.calcString_575(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "2kS\u0089\u0007\u0080]\u00cai%}\u008e\u0081\u00d4\u00b2\t\u00fd\u00fb $\u00ba\u00aa\u0082M/\u0017\u00af\u00d5'\u00df7l\u0010\u00fd\u00bf\u00ef,\u00818\u00f02\u0095k\u008b\u00b6#\u000e\u0095\u00f0";
                        var13_6 = "2kS\u0089\u0007\u0080]\u00cai%}\u008e\u0081\u00d4\u00b2\t\u00fd\u00fb $\u00ba\u00aa\u0082M/\u0017\u00af\u00d5'\u00df7l\u0010\u00fd\u00bf\u00ef,\u00818\u00f02\u0095k\u008b\u00b6#\u000e\u0095\u00f0".length();
                        var10_7 = 32;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = MatchExceptionUtil2.calcString_575(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            MatchExceptionUtil2.listOfString = var14_3;
            MatchExceptionUtil2.listOfString_1 = new String[8];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -259219396295663668L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        MatchExceptionUtil2.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        MatchExceptionUtil2.listOfString[0] = "\u00db\u00a2\u00e3al(\u00abA";
        MatchExceptionUtil2.listOfString[1] = "B\u00e97*\u00e8H\u00f9\u00bd";
        MatchExceptionUtil2.listOfString[3] = "\u00bb\u00f3#b\u00d7\u00f9V\u0084";
        MatchExceptionUtil2.listOfString[4] = "\u00b6\u0097\u00ce\u00d8\u00c7Pp\u00dfq\u00a8\u00ee\u00df\u00f4\u00cbA3\u00ff_\u00d7?d\u0097\tV";
        MatchExceptionUtil2.listOfString_2[10] = "java/lang/Float";
        MatchExceptionUtil2.listOfString_2[13] = "java/lang/Boolean";
        MatchExceptionUtil2.listOfString_2[20] = "java/lang/Void";
        MatchExceptionUtil2.listOfString_2[22] = "java/lang/Integer";
    }

    private static MatchException calcMatchException_10(MatchException matchException) {
        return matchException;
    }

    private static String calcString_575(byte[] byArray) {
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

    private static String calcString_576(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4D9B;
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
            MatchExceptionUtil2.listOfString_1[n2] = MatchExceptionUtil2.calcString_575(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_781(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = MatchExceptionUtil2.calcString_576(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_880(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_784(long l, long l2) {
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
            case 1 -> 19;
            case 2 -> 39;
            case 3 -> 8;
            case 4 -> 14;
            case 5 -> 9;
            case 6 -> 21;
            case 7 -> 17;
            case 8 -> 37;
            case 9 -> 48;
            case 10 -> 49;
            case 11 -> 51;
            case 12 -> 52;
            case 13 -> 32;
            case 14 -> 63;
            case 15 -> 45;
            case 16 -> 12;
            case 17 -> 4;
            case 18 -> 34;
            case 19 -> 25;
            case 20 -> 60;
            case 21 -> 42;
            case 22 -> 1;
            case 23 -> 62;
            case 24 -> 29;
            case 25 -> 2;
            case 26 -> 50;
            case 27 -> 10;
            case 28 -> 13;
            case 29 -> 56;
            case 30 -> 33;
            case 31 -> 61;
            case 32 -> 15;
            case 33 -> 54;
            case 34 -> 31;
            case 35 -> 36;
            case 36 -> 23;
            case 37 -> 7;
            case 38 -> 57;
            case 39 -> 22;
            case 40 -> 26;
            case 41 -> 5;
            case 42 -> 47;
            case 43 -> 35;
            case 44 -> 46;
            case 45 -> 11;
            case 46 -> 20;
            case 47 -> 18;
            case 48 -> 3;
            case 49 -> 40;
            case 50 -> 28;
            case 51 -> 16;
            case 52 -> 41;
            case 53 -> 58;
            case 54 -> 53;
            case 55 -> 0;
            case 56 -> 27;
            case 57 -> 30;
            case 58 -> 6;
            case 59 -> 59;
            case 60 -> 55;
            case 61 -> 24;
            case 62 -> 43;
            default -> 38;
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
        MatchExceptionUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_657() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "~C\u001f\u0011GlbY\u001dM]xrZV\\Zkt\u001f\u000bZAmx_\u001f\u0011f|eE\u0011QR";
        objectArray[1] = "T5\u001a,j\b_:\u000bc\u000b\u0006T1\u000f9";
        objectArray[2] = "&^\u001b\u000e@x:D\u0019RZl*GRC^d,B\b\u000e[`9@R\u0273";
        objectArray[3] = ":ngv*V1av9I[$lyR|Y5\u007fe~kT";
        objectArray[4] = "C\u001b(rE\u001b_\u0001*._\u000fO\u0002a?X\u001cIG<9C\u001aE\u0007(rr\u0000Y\u0004\u001c9C\u001aE\u0007(";
        objectArray[5] = "d+\u001f%\t#x1\u001dy\u00137h2Vh\u0017?n7\f%\u0012;{5V\u02bb";
        objectArray[6] = "P\b>_:\u0004L\u0012<\u0003 \u0010\\\u0011w\u0012'\u0003ZT*\u0014<\u0005V\u0014>_\u0006\u0004R\u0018<\u0003\u001b\u0014K\u000e0\u001f/";
        objectArray[7] = "W\u0013/3\u001b\u0007K\t-o\u0001\u0013[\nf~\u0005\u001b]\u000f<3\u0000\u001fH\rfo\f\u001c\\\u0004:3\u0204";
        objectArray[8] = "vR:\u0003{7}]+L\u0006/nZ\"\u0005";
        objectArray[9] = "\u0003\u001aS%nU\b\u0015Bj\u0006U\u0006\u001aQ";
        objectArray[10] = Float.TYPE;
        MatchExceptionUtil2.listOfString_2[10] = "java/lang/Float";
        objectArray[11] = "v\u0012\u0015)[Jj\b\u0017uA^z\u000b\\dEV|\u000e\u0006)@Ri\f\\\u0231";
        objectArray[12] = "\u0001'g`\u0011z\n(v/}y\u0004*t`Q";
        objectArray[13] = Boolean.TYPE;
        MatchExceptionUtil2.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = "\u0007[[3p\u0010\u001bAYoj\u0004\u000bB\u0012~n\f\rGH3c\u0015\u0001\u0007Zxc\u0011\u001d[Y3o\n\f\\Px,(\u0007MIqg&\t]Yzm\u0017\u0011";
        objectArray[15] = "b\u001b\u00026\u0004R~\u0001\u0000j\u001eFn\u0002K{\u001aNh\u0007\u00116\u001fJ}\u0005K\u03b1";
        objectArray[16] = "m\u0004+r<2q\u001e).&&a\u001db?!5gX?9:3k\u0018+r\f(m\u001a)= \u0014g\u000285  ";
        objectArray[17] = "t}\u0014$\tEju\u000ekAEp\u007f\u0016,H^0^\r*KU\u007fr10W@ru\u00077";
        objectArray[18] = "lfcy\u001bgp|a%\u0001s`\u007f*4\u0005{fzpy\bbj:b2\bfvfay\u0004}gah2G_lpq;\f";
        objectArray[19] = "Y(Xo\u001f\u0014p\u0011Du\u001dHj\u0005TvVYm\u0016R3\u000b_v\u0010^s\u001f\u0014Q\u0001Ci\u0011Te_";
        objectArray[20] = Void.TYPE;
        MatchExceptionUtil2.listOfString_2[20] = "java/lang/Void";
        objectArray[21] = "h*t/h2t0vsr&d3=bv.b6g/{7nv`xi3b5=HH(s9ghu)J9}`}\"u";
        objectArray[22] = Integer.TYPE;
        MatchExceptionUtil2.listOfString_2[22] = "java/lang/Integer";
        objectArray[23] = "^\u0011\u0006&\u0014(^\u0011\u0011z\u0018'DZ\u0011d\u00182C+A9I";
        objectArray[24] = "O!\u0003[g8O!\u0014\u0007k7Uj\u0014\u0019k\"R\u001b@A<";
        objectArray[25] = "h\u0002W5h)t\u0018Uir=d\u001b\u001exv5b\u001eD5s1w\u001c\u001e\u0367";
        objectArray[26] = "\u0004U7\u0000n\u001e\u0018O5\\t\n\bL~Mp\u0002\u000eI$\u0000}\u001b\u0002\t\u0002[o\u0003\u000eU\u0018O\u007f\u0000*w\u0019";
        objectArray[27] = "=JNl\u0019B=JY0\u0015M'\u0001Y.\u0015X p\tr@";
        objectArray[28] = "\fh\u001d\r}6\fh\nQq9\u0016#\nOq,\u0011RZ\u0016#m";
        objectArray[29] = "a\u0016\"\u0006NYa\u00165ZBV{]5DBC|,e\u0019\u0016";
        objectArray[30] = "S\u000b\n[4\\O\u0011\b\u0007.H_\u0012C\u0016*@Y\u0017\u0019['YUW*\u0019)K]\u0015\u001e";
        objectArray[31] = "\u001c7{&.oL4b\u007fN|\t?s<#[\u0016/s</f\u0017S%!)zOnep4eql{'5?L,*:*\u0001\u001c9#>3n\u000b5d2N";
        objectArray[32] = ";K3\u007f\u0002\u0005\u007f\u000b2z:!]i_\u0006\u007fj;K3\u007f\u0002\u0005\u007f\u000b2z";
        objectArray[33] = "+\u0018@\u0010=yoXA\u0015\u0005qj\r\u0011Hlr\u0010\u000f\u0000@fgz\n\u001e\\t\u0016";
        objectArray[34] = "{p%C\u001d\u0001?0$F%,\u0001UI0\u007fn{p%C\u001d\u0001?0$F";
        objectArray[35] = "VS\u000f2\u0006\u001b\u000b\u0018\u0007'f\u0397lU\u0006)\b\fS\u0016\u001e=\u001d";
        objectArray[36] = "'[\u007fEr)c\u001b~@J\u0001RlO@3v\"\u001a \u0004sw'";
        objectArray[37] = "k\ryRl`h\u000ez,j1}9bHx1\u0001^a\\\u007fd}\u0016d\u00148\\";
        objectArray[38] = "\u0001\u0006@\u001cLKSE\u001aC<yy&a{\u0003JY\u001eW\u0005Q\t\u0003A";
        objectArray[39] = "G\nv\u0019kkH\n0\u0017\u000fkI\u0006o\u0017X<\u0017Q7{o>\u0018\u00141\u001a`{I\u0002";
        objectArray[40] = "\u000fi\u0003/>I\u0000xYaUn'Y*P<@\u0004}\n23Q^3";
        objectArray[41] = "\"wrJ\u0006;\u007f<z_f*\u0018wg\b\u001c$&=&M\u0016C\"4#O\u0001}hufEf";
        objectArray[42] = "P\u0003\r\u0007w*\rH\u0005\u0012\u0017\u0568j\u0005\u0004\u001cy=UF\u001c\bl";
        objectArray[43] = "-,\u001eiz_\"{\\+F\u01ebM(\u0013>%J'-\r\"7;";
        objectArray[44] = "\u0011\"\u0001zdS\u0010:_=\u000e^F&\u0002ogR\u007f(\u0002\u007fc4\u0010y\rdm]Y0Zi\u000e";
        objectArray[45] = "RNz)\u001e-^G`?r,UY]%\t6RDg%\u000e&8N=+\bnB\u001ea&\u0017WRNz)\u001e-^G`?r";
        objectArray[46] = "Nf\u00012t\u0005K.\u0002h\u0010\u0004Hx\u0004.l\u0013_L\b)l\u001fCx\u001eU|\u0017X,\u0015%y\u0005Are8zG[j\n/v\u0000W\u0017";
        objectArray[47] = "-\"\"\u0010g5%9~\u0012V7!<\u001a\u0005*10!'\u0004\u00131*)/\u000f,X!$!\u000466q'8]V";
        objectArray[48] = ">BmNW:c\te[7\u0167\u0004G`VL|9\u00071KS";
        objectArray[49] = "\u00029\u007f\"\\HPz%},qs\b\u0018zSQZ6f(\u0010\u000b\u0005";
        objectArray[50] = "!_}+nm|\u0014u>\u000e\u0475\u001b^)d2l#\bi45";
        objectArray[51] = "\u0006_\\\u0019;/[\u0014T\f[\u0480<YU\u000258\u0003\u001aM\u0016 ";
        objectArray[52] = " B7\\fUr\u0001m\u0003\u0016LeQ1]\u007fO\u001fS UuZuV>Ig+";
        objectArray[53] = "<iVE_\u0001}jD\u0019:\u0256\u0001oJB\u0006\u0011yh\u0010^Hs<5J\u0019X\u000b;oVW:";
        objectArray[54] = "emWEK!>r\n\u001e{:2g\u0014N<*[<\bD\u0000zf|YY\u001fDemWEK!>r\n\u001e{";
        objectArray[55] = "\"8\u0002hQr\u007fs\n}1\u0243\u0018=\u000fpJ4%}^mU";
        objectArray[56] = "Ww9j?=G,1}D#X24h(\u0011\fro3Dw\r%2l->Dr?\u000f";
        objectArray[57] = "xf*Lury~t\u000b\u001fk!a0YX{H4u_yv!}<\bt\u0015xf*Lury~t\u000b\u001f";
        objectArray[58] = "\taByvE\u0006$\u0013oLA\u0004&\u0012a sRdN;q$V;\u0015}r\u0019\u0016j\bbL";
        objectArray[59] = ">\"-\nLJ;g'\b0iT',\u0012\fV, v\u000eB4i},IRLn'0\u00070";
        objectArray[60] = "\u001c3-?k\u0004Ax%*\u000b\u040d&c*9f\u0010\\o##p";
        objectArray[61] = "\u001aKeo\u000f?\b@?he7\u0015Lbe\t\u0005A\r9<^RGQey[o\u0007\u0000xfem\u0019Wy<X-HJf\u0002Z3\u001fK<?\u001ab\u0002T\u0002=\u00045\u0003\u000e?}U(\u001c0";
        objectArray[62] = ">%\u0006P\u000f<1%@^k<0)\u001f^<kouC2\b;0<@\u0002\u00199/+";
        objectArray[63] = "=\\e*\u000be2\u00194<1a0\u001b52]SfYih\r\u0004b\u00062.\u000f9\"W/11";
        objectArray[64] = "\u0005po\u000b\u007f^\u0014rp\u001cD\u0000\u0007tj\u001f\u0013WW!2s&W\u000b|u\b6\f\u0003k";
        objectArray[65] = "\u000b@\u001d!SHY\u0003G~#}id&\u0001f6\u000b@\u001d!SHY\u0003G~";
        objectArray[66] = "c?7A/|lzfW\u0015sbicRB#;==>{mmgvT~squ";
        objectArray[67] = "lZ\u0013\u0016A$1\u0011\u001b\u0003!\u0527V[GY\u001d%n\r\u0007\t\u001a";
        objectArray[68] = "\t\",-\u0015O\u0018 3:.\u0011\u000b&)9yFZ{sULF\u0007.6.\\\u001d\u000f9";
        objectArray[69] = "_v\u0012Oxa\u0004iO\u0014Hj\u0005\u007fEU\u0016m\u0005eA)we\u0006c\u0012\u001474\u001b|,";
        objectArray[70] = "!EMN\u0000Ue\u0005LK8aB};p\u0003C*\u0002E\u001fG\u0003+\u0007";
        objectArray[71] = "d\u007f:\u001e\u0005?'g.\u000bj{5f\u0000\u0011\u0011a2{:\u0011\u0016qXq`\u001f\u00109\"!<\u0012\u000f\u0000d\u007f:\u001e\u0005?'g.\u000bj";
        Object[] objectArray2 = objectArray;
        objectArray[72] = "_\u0004\u0014<B\u0010V\u000f\u001b6=\u0012P5D0@\u0015_[K0\u0006\u001b";
    }

    private static Class calcClass_581(long l, long l2) {
        Class<?> clazz = null;
        int n = MatchExceptionUtil2.calcInt_784(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MatchExceptionUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1743(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1744(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1745(long l, long l2) {
        int n = MatchExceptionUtil2.calcInt_784(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = MatchExceptionUtil2.calcClass_581(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MatchExceptionUtil2.calcClass_581(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MatchExceptionUtil2.calcField_1743(clazz3, string2, clazz2)) != null) {
                    MatchExceptionUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MatchExceptionUtil2.calcField_1744(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MatchExceptionUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MatchExceptionUtil2.calcClass_581(135237006504581L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1743(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1744(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1745(long l, long l2) {
        int n = MatchExceptionUtil2.calcInt_784(l, l2);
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
                clazz3 = MatchExceptionUtil2.calcClass_581(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MatchExceptionUtil2.calcClass_581(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MatchExceptionUtil2.calcMethod_1743(clazz, string, clazz2, n2, classArray2)) != null) {
                        MatchExceptionUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MatchExceptionUtil2.calcClass_581(135237006504581L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MatchExceptionUtil2.calcMethod_1744(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MatchExceptionUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MatchExceptionUtil2.calcClass_581(135237006504581L, 0L);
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

    private static MethodHandle calcMethodHandle_581(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c4' || c == 'O' || c == 'm' || c == '\u00fb') {
                field = MatchExceptionUtil2.calcField_1745(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MatchExceptionUtil2.calcMethod_1745(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_782(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MatchExceptionUtil2.calcMethodHandle_581(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_881(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MatchExceptionUtil2.class, "calcObject_781", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MatchExceptionUtil2.class, "calcObject_782", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

