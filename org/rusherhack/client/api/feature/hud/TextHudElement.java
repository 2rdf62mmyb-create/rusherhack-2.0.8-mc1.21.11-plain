/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import java.awt.Color;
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
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement$1;
import org.rusherhack.client.api.feature.hud.TextHudElement$2;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class TextHudElement
extends HudElement {
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final ColorSetting colorSetting_1;
    public static final double PADDING = 1.0;
    private double doubleValue;
    private final boolean boolValue;
    private static boolean boolValue_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public double getHeight() {
        long l = longValue ^ 0x71893A606AFAL;
        return this.getFontRenderer().getFontHeight() + 2.0;
    }

    public TextHudElement(String string, boolean bl) {
        block4: {
            block3: {
                TextHudElement textHudElement;
                TextHudElement textHudElement2;
                block2: {
                    long l = longValue ^ 0x7A91990325E1L;
                    boolean bl2 = bl;
                    textHudElement2 = this;
                    super(string);
                    textHudElement2.doubleValue = 0.0;
                    TextHudElement textHudElement3 = textHudElement2;
                    long cfr_ignored_0 = 0x1F345E76841EC9CCL ^ l;
                    long cfr_ignored_1 = 0x1B563EE86D28D922L ^ l;
                    long cfr_ignored_2 = 0x6CC5BE2B39AFDB28L ^ l;
                    textHudElement2.colorSetting = ((ColorSetting)new TextHudElement$1(textHudElement2, "Color", new Color(255, 255, 255)).setVisibility(() -> {
                        long l = longValue ^ 0x6964D4A9B64FL;
                        int[] nArray = HudElement.getIntArray_7();
                        boolean bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                        if (nArray == null) {
                            if (!bl) {
                                return (3 & 5) != 0;
                            }
                            bl = false;
                        }
                        return bl;
                    })).setAlphaAllowed((3 & 4) != 0);
                    TextHudElement textHudElement4 = textHudElement2;
                    long cfr_ignored_3 = 0x305465CA031EEE8FL ^ l;
                    textHudElement4.booleanSetting_1 = new BooleanSetting("Label", (3 & 5) != 0);
                    TextHudElement textHudElement5 = textHudElement2;
                    long cfr_ignored_4 = 0x2B61AF75EE18B63DL ^ l;
                    long cfr_ignored_5 = 0x2146020822CF45B9L ^ l;
                    long cfr_ignored_6 = 0x6CC5BE2B39AFDB28L ^ l;
                    textHudElement4.colorSetting_1 = ((ColorSetting)new TextHudElement$2(textHudElement2, "Color", new Color(5 >> 3, 100, 255)).setVisibility(() -> {
                        long l = longValue ^ 0x1611B9DEDAD7L;
                        int[] nArray = HudElement.getIntArray_7();
                        boolean bl = RusherHackAPI.getHudManager().isThemeColorSynced();
                        if (nArray == null) {
                            if (!bl) {
                                return 5 >> 2;
                            }
                            bl = false;
                        }
                        return bl;
                    })).setAlphaAllowed((3 & 4) != 0);
                    int[] nArray = HudElement.getIntArray_7();
                    TextHudElement textHudElement6 = textHudElement2;
                    long cfr_ignored_7 = 0x4FDF4C8EE4F79039L ^ l;
                    textHudElement6.booleanSetting = new BooleanSetting("Colon", 3 >> 1);
                    textHudElement2.boolValue = bl2;
                    Setting[] settingArray = new Setting[5 >> 2];
                    settingArray[2 & 5] = textHudElement2.colorSetting;
                    textHudElement2.registerSettings(settingArray);
                    textHudElement = textHudElement2;
                    if (nArray != null) break block2;
                    if (!textHudElement.boolValue) break block3;
                    Setting[] settingArray2 = new Setting[2];
                    settingArray2[3 & 4] = textHudElement2.colorSetting_1;
                    settingArray2[2 ^ 3] = textHudElement2.booleanSetting;
                    textHudElement2.booleanSetting_1.addSubSettings(settingArray2);
                    textHudElement = textHudElement2;
                }
                Setting[] settingArray = new Setting[5 >> 2];
                settingArray[2 & 5] = textHudElement2.booleanSetting_1;
                textHudElement.registerSettings(settingArray);
            }
            if (!Setting.isEnabled_2549()) break block4;
            HudElement.setIntArray_7(new int[3]);
        }
    }

    public abstract String getText();

    public String getLabel() {
        long l = longValue ^ 0x6C9B44D0324CL;
        return this.getName();
    }

    public TextHudElement(String object) {
        TextHudElement textHudElement = object2;
        Object object2 = object;
        object = textHudElement;
        ((TextHudElement)object)((String)object2, 3 >> 1);
    }

    @Override
    public boolean shouldUpdateAlignment() {
        return (4 ^ 5) != 0;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void renderContent(RenderContext var1_1, double var2_2, double var4_3) {
        block8: {
            block9: {
                var6_4 = TextHudElement.longValue ^ 34883093138495L;
                v0 = this;
                this = var1_1;
                var1_1 = v0;
                var9_5 = 1.0;
                var8_6 = HudElement.getIntArray_7();
                v1 = var1_1;
                if (var8_6 != null) break block8;
                if (!v1.boolValue) break block9;
                v1 = var1_1;
                if (var8_6 != null) break block8;
                if (((Boolean)v1.booleanSetting_1.getValue()).booleanValue()) {
                    v2 = var1_1.getFontRenderer();
                    v3 = var1_1.getLabel();
                    if (((Boolean)var1_1.booleanSetting.getValue()).booleanValue()) {
                        7982970838852636644L ^ var6_4;
                        v4 = ": ";
                    } else {
                        v4 = " ";
                    }
                    var9_5 = v2.drawString(v3 + v4, var9_5, 1.0, var1_1.colorSetting_1.getValueRGB());
                }
            }
            v1 = var1_1;
        }
        this = v1.getText();
        v5 = v1.getFontRenderer();
        v6 = this;
        if (var8_6 != null) ** GOTO lbl38
        if (v6 != null) {
            v6 = this;
            v7 = var9_5;
        } else {
            5498382555049345174L ^ var6_4;
            v6 = "null";
lbl38:
            // 2 sources

            v7 = var9_5;
        }
        v1.doubleValue = v5.drawString((String)v6, v7, 1.0, var1_1.colorSetting.getValueRGB()) + 1.0;
    }

    @Override
    public double getWidth() {
        block4: {
            block3: {
                Minecraft class_3102;
                block2: {
                    long l = longValue ^ 0x6FC7463CDF10L;
                    int[] nArray = HudElement.getIntArray_7();
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    if (nArray != null) break block2;
                    Minecraft SaveAllCommand = MonsterRoomFeature;
                    if (SaveAllCommand.player == null) break block3;
                    MonsterRoomFeature = class_3102 = Globals.Minecraft;
                }
                if (class_3102.level != null) break block4;
            }
            return this.getFontRenderer().getStringWidth(this.getDisplayName());
        }
        return this.doubleValue;
    }

    public static void setBool_1(boolean bl) {
        boolValue_1 = bl;
    }

    public static boolean isEnabled_72() {
        return boolValue_1;
    }

    public static boolean isEnabled_73() {
        boolean bl = TextHudElement.isEnabled_72();
        return !bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        TextHudElement.longValue = VectorUtil.calcUtil3_2(-8607744140068629122L, -1161035410119527255L, MethodHandles.lookup().lookupClass()).calcLong_10(76400868732080L);
                        var20 = TextHudElement.longValue ^ 139326086091529L;
                        TextHudElement.listOfObject = new Object[62];
                        TextHudElement.listOfString_2 = new String[62];
                        TextHudElement.doVoid_85();
                        TextHudElement.map = new HashMap<K, V>(13);
                        TextHudElement.setBool_1(true);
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
                        var18_3 = new String[6];
                        var16_4 = 0;
                        var15_5 = "\u00e7r\u00db\u0088@\u00e8\u00d0\u00ff,\u00a0P\u0092oX\u0097\u00ec\u0010}|x\u00b3G\u009c\u0085\u00ce\u00a9Q\u009f\u0015#.4\"\u0010<\u00d0\u00a9\u00c0\u00d8\u00ecX\u0080\u00a5p\u00c1A\u0092\u00d8\b\t\u0010\u00d6H\u0018\u00e1\u001b\u001f\u00d7S\u008e\u00b0\u00cf\u0019\u00abw\u00d2\u009e";
                        var17_6 = "\u00e7r\u00db\u0088@\u00e8\u00d0\u00ff,\u00a0P\u0092oX\u0097\u00ec\u0010}|x\u00b3G\u009c\u0085\u00ce\u00a9Q\u009f\u0015#.4\"\u0010<\u00d0\u00a9\u00c0\u00d8\u00ecX\u0080\u00a5p\u00c1A\u0092\u00d8\b\t\u0010\u00d6H\u0018\u00e1\u001b\u001f\u00d7S\u008e\u00b0\u00cf\u0019\u00abw\u00d2\u009e".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = TextHudElement.calcString_36(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0083~a\u008d\u00db\u00c0\u00ef\u00f59_\u009d\u00fc\u0000\u00eb\u00a4\u00d9\u0010X\u001aFGC\u00ddSR\u00dd&\u00a7p\u00bcH\u00c2\u00e4";
                            var17_6 = "\u0083~a\u008d\u00db\u00c0\u00ef\u00f59_\u009d\u00fc\u0000\u00eb\u00a4\u00d9\u0010X\u001aFGC\u00ddSR\u00dd&\u00a7p\u00bcH\u00c2\u00e4".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl38:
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
lbl43:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = TextHudElement.calcString_36(var19_9).intern();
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
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                TextHudElement.listOfString = var18_3;
                TextHudElement.listOfString_1 = new String[6];
                TextHudElement.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "|\u0019O\u00cbz\u008a\u00b7\u00ff\u00f0s\u00ad\u00ab`\u00e5\u008f\u00bcxm\u008c\u00b82T\u000f\u00b1";
                var5_15 = "|\u0019O\u00cbz\u008a\u00b7\u00ff\u00f0s\u00ad\u00ab`\u00e5\u008f\u00bcxm\u008c\u00b82T\u000f\u00b1".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl77:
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
        TextHudElement.listOfLong = var6_12;
        TextHudElement.listOfInteger = new Integer[3];
        TextHudElement.listOfString[0] = "\u00c1W5\u0083>\u00a1F\u00f2";
        TextHudElement.listOfString[2] = "zR>\u0099\u00de\u00a4I\u0086";
        TextHudElement.listOfString[3] = "'jM\u00c6Co\u00a4\u0097";
        TextHudElement.listOfString_2[1] = "java/lang/Boolean";
        TextHudElement.listOfString_2[5] = "java/lang/Void";
        TextHudElement.listOfString_2[11] = "java/lang/Double";
        TextHudElement.listOfString_2[21] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_34(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_36(byte[] byArray) {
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

    private static String calcString_37(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x777F;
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
            TextHudElement.listOfString_1[n2] = TextHudElement.calcString_36(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_96(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElement.calcString_37(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_98(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_89(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6032;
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
            TextHudElement.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_90(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = TextHudElement.calcInt_89(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_99(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_91(long l, long l2) {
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
            case 0 -> 15;
            case 1 -> 17;
            case 2 -> 7;
            case 3 -> 13;
            case 4 -> 63;
            case 5 -> 38;
            case 6 -> 11;
            case 7 -> 9;
            case 8 -> 0;
            case 9 -> 23;
            case 10 -> 37;
            case 11 -> 56;
            case 12 -> 39;
            case 13 -> 55;
            case 14 -> 45;
            case 15 -> 21;
            case 16 -> 62;
            case 17 -> 27;
            case 18 -> 36;
            case 19 -> 60;
            case 20 -> 8;
            case 21 -> 34;
            case 22 -> 61;
            case 23 -> 10;
            case 24 -> 2;
            case 25 -> 12;
            case 26 -> 49;
            case 27 -> 32;
            case 28 -> 4;
            case 29 -> 14;
            case 30 -> 44;
            case 31 -> 28;
            case 32 -> 30;
            case 33 -> 48;
            case 34 -> 16;
            case 35 -> 33;
            case 36 -> 26;
            case 37 -> 47;
            case 38 -> 42;
            case 39 -> 3;
            case 40 -> 50;
            case 41 -> 41;
            case 42 -> 57;
            case 43 -> 59;
            case 44 -> 54;
            case 45 -> 20;
            case 46 -> 29;
            case 47 -> 43;
            case 48 -> 22;
            case 49 -> 51;
            case 50 -> 58;
            case 51 -> 31;
            case 52 -> 24;
            case 53 -> 18;
            case 54 -> 40;
            case 55 -> 6;
            case 56 -> 1;
            case 57 -> 52;
            case 58 -> 19;
            case 59 -> 25;
            case 60 -> 46;
            case 61 -> 35;
            case 62 -> 53;
            default -> 5;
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
        TextHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_85() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "kxj_\"]wbh\u00038Iga#\u0012?Za$~\u0014$\\mdj_\u0003Mp~d\u001f7";
        objectArray[1] = Boolean.TYPE;
        TextHudElement.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "\u001c7D\u001cNV\u0000-F@TB\u0010.\rQPJ\u0016+W\u001c]S\u001akEW]W\u00067F\u001cTV\u0017kwWDW;0GwPF\u001e MF";
        objectArray[3] = "!\u0015:Hu\u0002!\u0015-\u0014y\r;^-\ny\u0018</\u007fS)";
        objectArray[4] = "cUH o\u0015JlT:mIPxD9&XWkB|{^LmN<o\u0015k|S&aU_\"";
        objectArray[5] = Void.TYPE;
        TextHudElement.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "4\nR0)\u000e(\u0010Pl3\u001a8\u0013\u001b}7\u0012>\u0016A02\u0016+\u0014\u001b\u0396";
        objectArray[7] = "0Iyy#|;Fh6^d(Aa\u007f";
        objectArray[8] = "X{[\u0000E1DaY\\_%Tb\u0012MX6R'OKC0^g[\u0000u+XeYOY\u0017R}HGY#";
        objectArray[9] = "\bf=E?(\u0014|?\u0019%<\u0004\u007ft\b!4\u0002z.E,-\u000e:)\u000e9)\u000ez=E\u000e2\u000b{(8()\u0013}4\f";
        objectArray[10] = "\u0014\u0004tb49\u001f\u000be-X:\u0011\tgbt";
        objectArray[11] = Double.TYPE;
        TextHudElement.listOfString_2[11] = "java/lang/Double";
        objectArray[12] = "WY\u0010\u00101LKC\u0012L+X[@Y]/P]E\u0003\u0010\"IQ\u0005\u0011[\"MMY\u0012\u0010+L\\\u0005?K'|TN\u001a[-M";
        objectArray[13] = "qF";
        objectArray[14] = "e\bP\u00170Z{\u0000JXxZa\nR\u001fqA!+I\u0019rJn\u0007u\u0003n_c\u0000C\u0004";
        objectArray[15] = "un";
        objectArray[16] = "wk? KKkq=|Q_{rvmVL}7;aTSyw< \\F{|(zPQvjvJPMhx,mQ{`z=~MWww";
        objectArray[17] = "!\u0004(v4L=\u001e**.X-\u001da;)K+X)='M;\u0004*v\u000f\u007f+\u0017;-4\\\r\u0019!>/^;\u0004.:*\\";
        objectArray[18] = "=~\u0013)Y\u000b\u0014G\u000f3[W\u000eS\u001f0\u0010F\t@\u0019uM@\u0012F\u00155Y\u000b5W\b/WK\u0001\t";
        objectArray[19] = "{sc\u001e\u0013\u0018giaB\t\fwj*S\r\u0004qop\u001e\u0000\u001d}/vU\u000f\tqs*V\u000e\u0003`/Mv\u000e\u0003`Sa^\u0005\bfdv";
        objectArray[20] = "\u0000\u001dSH@\f\u000b\u0012B\u0007!\u0002\u0000\u0019F]";
        objectArray[21] = Integer.TYPE;
        TextHudElement.listOfString_2[21] = "java/lang/Integer";
        objectArray[22] = "\r\u000b2Ne\r\u0011\u00110\u0012\u007f\u0019\u0001\u0012{\u0003{\u0011\u0007\u0017!Nv\b\u000bW\u0007\u0015d\u0010\u0007\u000b\u001d\u0001t\u0013#)\u001c";
        objectArray[23] = "'U,\u0014x\u001e;O.Hb\n+LeYf\u0002-I?\u0014k\u001b!\t8Cy\u001f-JesB\u001e,j*Tk\f-U";
        objectArray[24] = "\u0016;\u0017D/\u001d\u0016;\u0000\u0018#\u0012\fp\u0000\u0006#\u0007\u000b\u0001P[r";
        objectArray[25] = "G+\u001b\u001a\u0003TG+\fF\u000f[]`\fX\u000fNZ\u0011X\u0000X";
        objectArray[26] = "DX\"(`\u0015DX5tl\u001a^\u00135jl\u000fYb`55";
        objectArray[27] = "!H5\u0013--=R7O79-Q|^31+T&\u0013>('\u0014\u0015Q0:/V!";
        objectArray[28] = "?\u001d\u0003=H\u0000e\u0016\u0006*uY\u0006B\u0004-L\u000ea\u001b[%\u00040<DVzKWe\u001b^2u";
        objectArray[29] = "2Bq,,w5\u0013'Iz|e(0#H}u\u000f,/|k\t\u0018,5w(dK0 \u007f\u00102\u0014*9#sd\u001cwp\u0013";
        objectArray[30] = "2\u001b\u001dK'\f|\u0002\u0005[\u001dI\u000eA\u0014Y%O3\u0005\u0004@&13\u0016\u001c\u0003c\fw\u0006\u0005\u0000\u001d";
        objectArray[31] = "?\u001d\u000e*D\u0019e\u0016\u000b=y\u0353\u0006F\u000fnAO8FPk\u0006";
        objectArray[32] = "e_[\u001cy\u0011hES\u0018\u0001\u0002fD|\u0005m(b^U\u0017l\u0017\u000bW\u0004\u0005z\u00015HQ\u001cam";
        objectArray[33] = "QaB\u0003\u001fVV0\u0014fO\\\u0016\u000e\u0017\u0002]\\j<\u0001\rA^R-\u0006\u0017F1";
        objectArray[34] = "9;y\u0006chi\"k\u000f\f<7,pZ[ki{(6l>$\"q_f)l.";
        objectArray[35] = "\u0016[:\u0018uoN\u000f*\u0013\u000fxE\u0017\u0002LwcA\"/Lh|E\u0007K\u0011d3M\u0002)Swz\u0010ku\u0018~3R\u0007-Ln8(";
        objectArray[36] = "n$P/X\u0000;&W-9\u022c^4G(Y\u0014\"2F3Wke:]:\t\b32\u0000s9";
        objectArray[37] = "\t\u001b\\YN^QOLR4IZWs\bOS]JI\bHC7B\u001c\u0016EC\u0007R\u0012\u000fR2\t\u001b\\YN^QOLR4";
        objectArray[38] = "2l!:)cde(<Hn3{\u0002,2`8h\u00061$}>\u0007d:*9 : *3:^8&*-j>u`?6\u0001";
        objectArray[39] = "N\rU\u0003~[\u001b\u000fR\u0001\u001f\u016f~\u001dB\u0004\u007fO\u0002\u001bC\u001fq0";
        objectArray[40] = "x`\u001c$\u0010?r|Sqj/\u00123\bzR}/w\u0018cQ\u0003/d\u0000 \u0014>kt\u0019#j";
        objectArray[41] = "@\fCRO|\u0018XSY5\u007f\u0013@l\u000bQm\u0013f}(5~FYW\u001eR}\u0014W[b";
        objectArray[42] = "\f'\\p'$\\>NyHp\u00020U,\u001f']m\u000e@)}\rbR~w\u007f\u00124";
        objectArray[43] = "'8\u001a \u001bIr:\u001d\"zMz=6,\u001fO\u0017|\u001a'B\\*8\n>A\"";
        objectArray[44] = "5u\u0006\u001a\u001dOo~\u0003\r \u0515\f)VTE\u0016nkE\u001d\u0018\u007f7wZ\u0014\u0010\u001ca\u007f\u0007] ";
        objectArray[45] = "Si0\u0001VP\u000by&Y'\u0004\u000ba/VN\b2o/FJnUm{^N\f\u0017~2\u0003'";
        objectArray[46] = "2i\u0005s_4hb\u0000db\u0401\u000b2\u000e|R~gjZlY";
        objectArray[47] = "\u0018+l\u001b+zB i\f\u0016\u0481!pg\u0014&0M(3\u0004-";
        objectArray[48] = "3t\u000202:i\u007f\u0007'\u000fegme#\u007fv\n,S,7t7hC54\n";
        objectArray[49] = "n\b\u0014\u0004\n/}\u0011\u0004F7jh\u000e\u0017AK}\u007f:\u001bFKqc\u000e\r:\\qy\u0005NW\u000fml\rv\u0001PwuQ\u0015WX*<a";
        objectArray[50] = "Qy]-7dN,D6[;E\u001d@;>7u&D1!\u0001O'K;7Z\u0007*\u0010328E9Yn[";
        objectArray[51] = "\u001egUFYlKeRD8hCbsBC\u007fJwNeQbC\u001e\u0002IZ?P#FYC<.";
        objectArray[52] = "\n;}Bk8\\2tD\n6\u001c9zsv \u00076j(70\u0004h{\u0015s \u001dk\u0005\u0017u \u0003;eZ35\u0018P:Wp?\r0w\u0011e$f>=Mo&\u0001=oCcZY/\u007fMa:\u0014ijV\n";
        objectArray[53] = "^(30;(YyeU\u0505O\\r?0m-\u001eavm\u0004";
        objectArray[54] = "O:C_2\\\u001a8D]SX\u0012?g]5K%.OV>M\u00129)V8O\u0015\"K\u00001F\u0013C";
        objectArray[55] = "w\u0005y}C\u001b/\u0015o%2[!\u000e\u007f*uKHSiwWL*\u0011z>\n%w\u0005y}C\u001b/\u0015o%2";
        objectArray[56] = "at8GW\u0018;\u007f=Pj\u0495X.|C\u000fC8c:V\u0014";
        objectArray[57] = "z?\u0001W+\\ 4\u0004@\u0016\u041bCd\u0000\u0013.\n}d_\u0016i";
        objectArray[58] = "\u001b/\u007f2f[A$z%[\u0004O6\u0000%1\u0006FJy&9S\\w=6 P\"";
        objectArray[59] = "4J\u001c~a\u0015nA\u0019i\\\u0486\r\u0016L09LoT_yd";
        objectArray[60] = "\u001fYD\u0013&X\u0001\u0018J\u0004\\Y\u0015&Z\u00111\f\u0011\u001c\n\b#\u0005";
        Object[] objectArray2 = objectArray;
        objectArray[61] = "J:n\u0004;.\u001c3g\u0002Z#K-X\t<0f<w\u0001:0&ni\u0014?'F#/\u0001$L";
    }

    private static Class calcClass_85(long l, long l2) {
        Class<?> clazz = null;
        int n = TextHudElement.calcInt_91(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TextHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_255(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_256(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_257(long l, long l2) {
        int n = TextHudElement.calcInt_91(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElement.calcClass_85(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElement.calcClass_85(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElement.calcField_255(clazz3, string2, clazz2)) != null) {
                    TextHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElement.calcField_256(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElement.calcClass_85(1411535474671343L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_255(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_256(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_257(long l, long l2) {
        int n = TextHudElement.calcInt_91(l, l2);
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
                clazz3 = TextHudElement.calcClass_85(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElement.calcClass_85(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElement.calcMethod_255(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElement.calcClass_85(1411535474671343L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElement.calcMethod_256(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElement.calcClass_85(1411535474671343L, 0L);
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

    private static MethodHandle calcMethodHandle_85(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == '\u00d2' || c == 'C' || c == '\u00c1') {
                field = TextHudElement.calcField_257(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'C' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TextHudElement.calcMethod_257(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_97(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextHudElement.calcMethodHandle_85(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_100(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElement.class, "calcObject_96", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElement.class, "calcInt_90", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(TextHudElement.class, "calcObject_97", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

