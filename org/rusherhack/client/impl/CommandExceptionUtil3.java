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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandExceptionUtil3
extends ToggleableModule {
    public final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    public final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting_4;
    public final ColorSetting colorSetting_1;
    public final ColorSetting colorSetting_2;
    public final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    public final BooleanSetting booleanSetting_7;
    private final ColorSetting colorSetting_3;
    public final ColorSetting colorSetting_4;
    private final ColorSetting colorSetting_5;
    public static CommandExceptionUtil3 commandExceptionUtil3;
    public final ColorSetting colorSetting_6;
    public final BooleanSetting booleanSetting_8;
    public final BooleanSetting booleanSetting_9;
    public final ColorSetting colorSetting_7;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public CommandExceptionUtil3() {
        long l = longValue ^ 0x2F8E60B54782L;
        CommandExceptionUtil3 commandExceptionUtil3 = this;
        long cfr_ignored_0 = 0x5B3A816D6E66C39AL ^ l;
        long cfr_ignored_1 = 0x3840EDDA97364A23L ^ l;
        super("Environment", "Modifies the environment", ModuleCategory.WORLD);
        CommandExceptionUtil3 commandExceptionUtil32 = this;
        long cfr_ignored_2 = 0x1D8C86C8C96D8C11L ^ l;
        long cfr_ignored_3 = 0x367876EC164A61E6L ^ l;
        commandExceptionUtil3.booleanSetting = new BooleanSetting("World", "Changes the color of the world", (3 & 4) != 0);
        CommandExceptionUtil3 commandExceptionUtil33 = this;
        long cfr_ignored_4 = 0x123CCC7B87FDB39L ^ l;
        commandExceptionUtil32.colorSetting_4 = new ColorSetting("Color", Color.CYAN).setAlphaAllowed((3 ^ 3) != 0);
        CommandExceptionUtil3 commandExceptionUtil34 = this;
        long cfr_ignored_5 = 0x4449C4DF0142C25DL ^ l;
        commandExceptionUtil3.booleanSetting_3 = new BooleanSetting("Fog", (3 ^ 3) != 0);
        CommandExceptionUtil3 commandExceptionUtil35 = this;
        long cfr_ignored_6 = 0x34154DD4D03CCA00L ^ l;
        commandExceptionUtil3.booleanSetting_4 = new BooleanSetting("Overworld", (3 & 5) != 0);
        CommandExceptionUtil3 commandExceptionUtil36 = this;
        long cfr_ignored_7 = 0x323CB0BE9A702C7BL ^ l;
        commandExceptionUtil3.colorSetting_3 = new ColorSetting("Color", Color.CYAN);
        CommandExceptionUtil3 commandExceptionUtil37 = this;
        long cfr_ignored_8 = 0x5F817319221CD57L ^ l;
        commandExceptionUtil3.booleanSetting_1 = new BooleanSetting("Nether", (4 ^ 5) != 0);
        CommandExceptionUtil3 commandExceptionUtil38 = this;
        long cfr_ignored_9 = 0x20AD3D3372E005BL ^ l;
        commandExceptionUtil3.colorSetting = new ColorSetting("Color", Color.CYAN);
        CommandExceptionUtil3 commandExceptionUtil39 = this;
        long cfr_ignored_10 = 0x621BDEB79E8AC9CFL ^ l;
        commandExceptionUtil3.booleanSetting_6 = new BooleanSetting("End", (4 ^ 5) != 0);
        CommandExceptionUtil3 commandExceptionUtil310 = this;
        long cfr_ignored_11 = 0x20AD3D3372E005BL ^ l;
        commandExceptionUtil3.colorSetting_5 = new ColorSetting("Color", Color.CYAN);
        CommandExceptionUtil3 commandExceptionUtil311 = this;
        long cfr_ignored_12 = 0x780D4FAEEDB26374L ^ l;
        long cfr_ignored_13 = 0x2DD97EFF8A0C7A9EL ^ l;
        commandExceptionUtil3.booleanSetting_9 = new BooleanSetting("Sky", "Changes the color of the sky", (3 ^ 3) != 0);
        CommandExceptionUtil3 commandExceptionUtil312 = this;
        long cfr_ignored_14 = 0x12E71138E040BBD6L ^ l;
        commandExceptionUtil3.booleanSetting_5 = new BooleanSetting("Overworld", (4 ^ 5) != 0);
        CommandExceptionUtil3 commandExceptionUtil313 = this;
        long cfr_ignored_15 = 0x20AD3D3372E005BL ^ l;
        commandExceptionUtil3.colorSetting_1 = new ColorSetting("Color", Color.CYAN).setAlphaAllowed((2 & 5) != 0);
        CommandExceptionUtil3 commandExceptionUtil314 = this;
        long cfr_ignored_16 = 0x42C92DACADEE6218L ^ l;
        commandExceptionUtil3.booleanSetting_8 = new BooleanSetting("Nether", (4 ^ 5) != 0);
        CommandExceptionUtil3 commandExceptionUtil315 = this;
        long cfr_ignored_17 = 0x20AD3D3372E005BL ^ l;
        commandExceptionUtil3.colorSetting_2 = new ColorSetting("Color", Color.CYAN).setAlphaAllowed(5 >> 3);
        CommandExceptionUtil3 commandExceptionUtil316 = this;
        long cfr_ignored_18 = 0x652E585740DDAC5BL ^ l;
        commandExceptionUtil3.booleanSetting_2 = new BooleanSetting("End", (2 ^ 3) != 0);
        CommandExceptionUtil3 commandExceptionUtil317 = this;
        long cfr_ignored_19 = 0x20AD3D3372E005BL ^ l;
        commandExceptionUtil3.colorSetting_7 = new ColorSetting("Color", Color.CYAN).setAlphaAllowed((3 ^ 3) != 0);
        CommandExceptionUtil3 commandExceptionUtil318 = this;
        long cfr_ignored_20 = 0x4FB09124B0CC6A20L ^ l;
        long cfr_ignored_21 = 0x1BF97D8EAF9A410FL ^ l;
        commandExceptionUtil3.booleanSetting_7 = new BooleanSetting("Cloud", "Changes the color of clouds", (2 & 5) != 0);
        CommandExceptionUtil3 commandExceptionUtil319 = this;
        long cfr_ignored_22 = 0x67841679D1A79B28L ^ l;
        commandExceptionUtil3.colorSetting_6 = new ColorSetting("Color", Color.CYAN).setAlphaAllowed((3 ^ 3) != 0);
        CommandExceptionUtil3.commandExceptionUtil3 = commandExceptionUtil3;
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[2 & 5] = this.colorSetting_4;
        commandExceptionUtil3.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        settingArray2[3 >> 2] = this.booleanSetting_4;
        settingArray2[5 >> 2] = this.booleanSetting_1;
        settingArray2[2] = this.booleanSetting_6;
        this.booleanSetting_3.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5 >> 2];
        settingArray3[2 & 5] = this.colorSetting_3;
        this.booleanSetting_4.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[2 & 5] = this.colorSetting;
        this.booleanSetting_1.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[2 ^ 3];
        settingArray5[2 & 5] = this.colorSetting_5;
        this.booleanSetting_6.addSubSettings(settingArray5);
        Setting[] settingArray6 = new Setting[3];
        settingArray6[2 & 5] = this.booleanSetting_5;
        settingArray6[3 & 5] = this.booleanSetting_8;
        settingArray6[2] = this.booleanSetting_2;
        this.booleanSetting_9.addSubSettings(settingArray6);
        Setting[] settingArray7 = new Setting[3 >> 1];
        settingArray7[3 & 4] = this.colorSetting_1;
        this.booleanSetting_5.addSubSettings(settingArray7);
        Setting[] settingArray8 = new Setting[3 >> 1];
        settingArray8[3 >> 2] = this.colorSetting_2;
        this.booleanSetting_8.addSubSettings(settingArray8);
        Setting[] settingArray9 = new Setting[5 >> 2];
        settingArray9[2 & 5] = this.colorSetting_7;
        this.booleanSetting_2.addSubSettings(settingArray9);
        Setting[] settingArray10 = new Setting[3 >> 1];
        settingArray10[3 & 4] = this.colorSetting_6;
        this.booleanSetting_7.addSubSettings(settingArray10);
        Setting[] settingArray11 = new Setting[3];
        settingArray11[3 & 4] = this.booleanSetting;
        settingArray11[3 & 5] = this.booleanSetting_9;
        settingArray11[2] = this.booleanSetting_7;
        this.registerSettings(settingArray11);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                CommandExceptionUtil3.longValue = VectorUtil.calcUtil3_2(6770883166183451078L, -7398272121112446535L, MethodHandles.lookup().lookupClass()).calcLong_10(152126318723844L);
                CommandExceptionUtil3.listOfObject = new Object[43];
                CommandExceptionUtil3.listOfString_2 = new String[43];
                CommandExceptionUtil3.doVoid_930();
                CommandExceptionUtil3.map = new HashMap<K, V>(13);
                var0 = CommandExceptionUtil3.longValue ^ 94872902378494L;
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
                var9_3 = new String[19];
                var7_4 = 0;
                var6_5 = "\u009e\u0015\u00d9\u00ea\u007f\u00ec\u009f\u00d2\\\u00a8\u00fe\u009d\u0000Gp\u0093\u0010IZ\u00b5Y\u0016;\u00db\u00dc\u00cf\u00bfw\u008c4Um\u00f9\u0018\u00cb\u00e5\u00d4E+\u0087\u00cc\u000fXN\f\u00ff\u00ba\u00e6\u00c2B\u00ea\u00e0\u00d6\u00f1\u0005'h\u00b1 \u00a7m0\u00ee\u00ec\u0016\b\u00d5\u008b\u0010;\u0080Lf\u00e6\u0015\b\nG\u00c4\u00bd\u0093\u00d1\u00bb\u00b0\u00ca\u0019\u00d6\u00a5\u00d5h\u00100\u00ee\u00a8\u00c1\u00ec\u00e6\u00d2\u00c4\u00ccl\u00ec\u00b5**\u0090\u00d6\u00b9 \u00ab\u00af\u00ec\u009f\u00bf\u00858i\u00a1\u001d\u007f@\u00b4\u00ea\u00ca\u000fqs\u00e3\u0087\u00f1\u00be\u008c\u00a6\u00a9\u001b\u00a0wM\u008c58\u00d9\u00ef=\u00de\u00a7\u00e30\u000f+\u008e\u00fbD\u0090\u00ca\u00e0?\u00f8G\u00ae7\u0094\u0006\u00052\u00b6\u00ea\u00cc\u00eco\u00ce\u00a7ZL\"\u00a7\u00db\u00d0.\u0012\u0087\u0084t|\u0092\u00ef\u00dd4(\u00a4\u0018\u0098Z\u00e5\u0089*\u00a2\u0010\u001e\u00c4\u009f\u00c7\u00b0q\u000b\u00f2\u0002\u00d2P\u001e\u00c2\u00ac\\\u0084\u0010\u00a93n;~\u00f9\u001e~m\u00dbd\\Db\u0086@\u0010\u008a\u00a9e\u00f4^\u00ce\u00b36\u00b5\u00e5x\u00c3\u00ed\u00fbn\u00c3\u0010b\u00e1\u00ab\u00fd\u00e8]\u0080\u00e3\u00fb\u00c6\u00f5\u00fd\u00c9]\u007f}\u0010L;\u00e6\b,8\u008ej\u00e0p$hF\u001e\u009b\u00e10w\\3\u00aa\u0001\u000f\u00c0^\u000b\u008d\tt%~\u00e1\u00f5M`\u0004\u00cb\u00b5w\u00bah\u0099;$U\u00b3\u00aam\u00a8b\u00cd@\u00e9,G\u0085\u00aaL\u00e0y#\u0097]\u0089\u00e0\u0010\u00b1\u00d5k\u00fc\u00a3|!\u00c1U\u00e2\u000ba\u00814\u009d\u0012\u0010y\u008f\u00ef\u00ea\u00f6\u00ac^\u00bd\u0019\u00d7\u0084\u00c5\u0098-?\u0089\u0010Hi\u0094\u00ea\u00e7\u00d1\u00eb\u001e\u00c4'\u00de&q\u00f6\u0094\u00190\u00a26\u0081~\\\u00dc6$\u00a8\u0085L\u00b3\u00d6\u0082\u0012\u0003`\u0006\u00c6r\u0016Cd\u0091?\u0015%\u00c5@\u0082f\u0003A,\u0004,\u00b3^\u00eb\n\u00c3\u000b\u00db\u00ae\u00df\u001a\u00dc\u0080\u0010k\u0097\u00de\u00d4\u00a3\u009aOv\u00ab?\u00a7\u00df\u00f6q\u00d9\u00b6";
                var8_6 = "\u009e\u0015\u00d9\u00ea\u007f\u00ec\u009f\u00d2\\\u00a8\u00fe\u009d\u0000Gp\u0093\u0010IZ\u00b5Y\u0016;\u00db\u00dc\u00cf\u00bfw\u008c4Um\u00f9\u0018\u00cb\u00e5\u00d4E+\u0087\u00cc\u000fXN\f\u00ff\u00ba\u00e6\u00c2B\u00ea\u00e0\u00d6\u00f1\u0005'h\u00b1 \u00a7m0\u00ee\u00ec\u0016\b\u00d5\u008b\u0010;\u0080Lf\u00e6\u0015\b\nG\u00c4\u00bd\u0093\u00d1\u00bb\u00b0\u00ca\u0019\u00d6\u00a5\u00d5h\u00100\u00ee\u00a8\u00c1\u00ec\u00e6\u00d2\u00c4\u00ccl\u00ec\u00b5**\u0090\u00d6\u00b9 \u00ab\u00af\u00ec\u009f\u00bf\u00858i\u00a1\u001d\u007f@\u00b4\u00ea\u00ca\u000fqs\u00e3\u0087\u00f1\u00be\u008c\u00a6\u00a9\u001b\u00a0wM\u008c58\u00d9\u00ef=\u00de\u00a7\u00e30\u000f+\u008e\u00fbD\u0090\u00ca\u00e0?\u00f8G\u00ae7\u0094\u0006\u00052\u00b6\u00ea\u00cc\u00eco\u00ce\u00a7ZL\"\u00a7\u00db\u00d0.\u0012\u0087\u0084t|\u0092\u00ef\u00dd4(\u00a4\u0018\u0098Z\u00e5\u0089*\u00a2\u0010\u001e\u00c4\u009f\u00c7\u00b0q\u000b\u00f2\u0002\u00d2P\u001e\u00c2\u00ac\\\u0084\u0010\u00a93n;~\u00f9\u001e~m\u00dbd\\Db\u0086@\u0010\u008a\u00a9e\u00f4^\u00ce\u00b36\u00b5\u00e5x\u00c3\u00ed\u00fbn\u00c3\u0010b\u00e1\u00ab\u00fd\u00e8]\u0080\u00e3\u00fb\u00c6\u00f5\u00fd\u00c9]\u007f}\u0010L;\u00e6\b,8\u008ej\u00e0p$hF\u001e\u009b\u00e10w\\3\u00aa\u0001\u000f\u00c0^\u000b\u008d\tt%~\u00e1\u00f5M`\u0004\u00cb\u00b5w\u00bah\u0099;$U\u00b3\u00aam\u00a8b\u00cd@\u00e9,G\u0085\u00aaL\u00e0y#\u0097]\u0089\u00e0\u0010\u00b1\u00d5k\u00fc\u00a3|!\u00c1U\u00e2\u000ba\u00814\u009d\u0012\u0010y\u008f\u00ef\u00ea\u00f6\u00ac^\u00bd\u0019\u00d7\u0084\u00c5\u0098-?\u0089\u0010Hi\u0094\u00ea\u00e7\u00d1\u00eb\u001e\u00c4'\u00de&q\u00f6\u0094\u00190\u00a26\u0081~\\\u00dc6$\u00a8\u0085L\u00b3\u00d6\u0082\u0012\u0003`\u0006\u00c6r\u0016Cd\u0091?\u0015%\u00c5@\u0082f\u0003A,\u0004,\u00b3^\u00eb\n\u00c3\u000b\u00db\u00ae\u00df\u001a\u00dc\u0080\u0010k\u0097\u00de\u00d4\u00a3\u009aOv\u00ab?\u00a7\u00df\u00f6q\u00d9\u00b6".length();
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
                    var9_3[var7_4++] = CommandExceptionUtil3.calcString_931(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00be\u00dd\u001e\u00fe \u00135\u000bb\u00b2r\u00f8\u00ec\u00b5\u00c1mA4\u00b6i\u009a\u0010\t{VDAr\u00d6e\u00e2(\u0010o\r\u0094\u008c\u00c8\u007f\u0016\u001b\u008d+\u00daq\u00a3V\u0012=";
                    var8_6 = "\u00be\u00dd\u001e\u00fe \u00135\u000bb\u00b2r\u00f8\u00ec\u00b5\u00c1mA4\u00b6i\u009a\u0010\t{VDAr\u00d6e\u00e2(\u0010o\r\u0094\u008c\u00c8\u007f\u0016\u001b\u008d+\u00daq\u00a3V\u0012=".length();
                    var5_7 = 32;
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
                    var9_3[var7_4++] = CommandExceptionUtil3.calcString_931(var10_9).intern();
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
        CommandExceptionUtil3.listOfString = var9_3;
        CommandExceptionUtil3.listOfString_1 = new String[19];
        CommandExceptionUtil3.listOfString[1] = ";\u0082\u00cb1\u00b7\u00e4.\r";
        CommandExceptionUtil3.listOfString[8] = "\r1w\u00f4\u00a0\u00a0\u00f7\u00a2";
        CommandExceptionUtil3.listOfString[9] = "\u00d0\u00a5\u00e5\u00b0oM\u00ed\u00fb";
        CommandExceptionUtil3.listOfString[17] = "R\u00d0\u00d32\u00ba\u0094\u00a9i\u00d2@'\u0093S\u00d4\u00e4\u00f9";
        CommandExceptionUtil3.listOfString[18] = "\u00d2\u00bd;p\u00b1\n\u00fc\u00f4";
        CommandExceptionUtil3.listOfString_2[5] = "java/lang/Void";
        CommandExceptionUtil3.listOfString_2[6] = "java/lang/Boolean";
    }

    private static String calcString_931(byte[] byArray) {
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

    private static String calcString_932(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x39B5;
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
            CommandExceptionUtil3.listOfString_1[n2] = CommandExceptionUtil3.calcString_931(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1159(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandExceptionUtil3.calcString_932(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1320(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1150(long l, long l2) {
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
            case 0 -> 20;
            case 1 -> 58;
            case 2 -> 55;
            case 3 -> 5;
            case 4 -> 22;
            case 5 -> 28;
            case 6 -> 26;
            case 7 -> 56;
            case 8 -> 37;
            case 9 -> 18;
            case 10 -> 33;
            case 11 -> 40;
            case 12 -> 53;
            case 13 -> 44;
            case 14 -> 62;
            case 15 -> 4;
            case 16 -> 59;
            case 17 -> 14;
            case 18 -> 29;
            case 19 -> 57;
            case 20 -> 15;
            case 21 -> 31;
            case 22 -> 13;
            case 23 -> 12;
            case 24 -> 16;
            case 25 -> 39;
            case 26 -> 36;
            case 27 -> 38;
            case 28 -> 35;
            case 29 -> 45;
            case 30 -> 27;
            case 31 -> 41;
            case 32 -> 49;
            case 33 -> 2;
            case 34 -> 9;
            case 35 -> 52;
            case 36 -> 51;
            case 37 -> 61;
            case 38 -> 47;
            case 39 -> 50;
            case 40 -> 24;
            case 41 -> 43;
            case 42 -> 48;
            case 43 -> 21;
            case 44 -> 3;
            case 45 -> 7;
            case 46 -> 10;
            case 47 -> 60;
            case 48 -> 1;
            case 49 -> 42;
            case 50 -> 6;
            case 51 -> 30;
            case 52 -> 19;
            case 53 -> 23;
            case 54 -> 25;
            case 55 -> 11;
            case 56 -> 46;
            case 57 -> 8;
            case 58 -> 17;
            case 59 -> 63;
            case 60 -> 54;
            case 61 -> 0;
            case 62 -> 34;
            default -> 32;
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
        CommandExceptionUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_930() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u000fp\u0012\u001af\u000b\u0012eJ8'\u0006\nc";
        objectArray[1] = "D\u001f9\u0002.ZX\u0005;^4NH\u0006pO0FN\u0003*\u00025B[\u0001p\u04ac";
        objectArray[2] = ">0q%yM\"*sycY2)8hgQ4,b%jH8len\u007fL8,q%HW=-dXnL%+xl";
        objectArray[3] = "\u000f8\\@\u001d\u0012\u0013\"^\u001c\u0007\u0006\u0003!\u0015\r\u0000\u0015\u0005dH\u000b\u001b\u0013\t$\\@<\u0002\u0014>R\u0000\b";
        objectArray[4] = "T{*xnN}B6bl\u0012gV&a'\u0003`E $z\u0005{C,dnN\\R1~`\u000eh\f";
        objectArray[5] = Void.TYPE;
        CommandExceptionUtil3.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = Boolean.TYPE;
        CommandExceptionUtil3.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "U@7:]\u0011IZ5fG\u0005YY~w@\u0016_\u001c#q[\u0010S\\7:m\u000bU^5uA7_F$}A\u0003";
        objectArray[8] = "4p\"g8~(j ;\"j8ik*%y>,' $ou@,'.F:l$./y\u0019c6,";
        objectArray[9] = "u51V(U~: \u0019UMm=)P";
        objectArray[10] = "\u000eb\b\u0019_\u0014\u0012x\nEE\u0000\u0002{ATA\b\u0004~\u001b\u0019L\u0011\b>\tRL\u0015\u0014b\n\u0019@\u000e\u0005e\u0003R\u0003,\u000et\u001a[H";
        objectArray[11] = "\u0005\u001bJ>ep,\"V$g,66F',=1%@bq;*#L\"ep\r2Q8k09l";
        objectArray[12] = "Jv*<ETAy;s)WO{9<\u0005";
        objectArray[13] = "%F7v\u0005e9\\5*\u001fq)_~;\u001by/Z$v\u0016`#\u001a6=\u0016d?F5v\u001a\u007f.A<=Y]%P%4\u0012S+@5?\u0018b3";
        objectArray[14] = "\u0004\u001b^u~\u0002\u0018\u0001\\)d\u0016\b\u0002\u00178c\u0005\u000eGZ4a\u001a\n\u0007]ui\u000f\b\fI/e\u0018\u0005\u001a\u0017\u0018c\u001a\u0006\bW?I\u000f\b\fI/e\u0018\u0005";
        objectArray[15] = "W]q\u001fXP\\R`P9^WYd\n";
        objectArray[16] = "e'Mf+Ea,_\u000f\u000fs\u0011\u0010=25R19Z6>@";
        objectArray[17] = "&\u0018%0\u0013j+\u0004 ^\u012f\u0006b\t?a\t7g\t.>";
        objectArray[18] = "MF\u000b\u0014\u001f:\u001eLV\u001b/n\u001bD0\u0006E\\\u001aT\u0017\u001aIh\f(T\u0002V<\u001cIQ\u0018\u0013dw\u0013\f\u0007^d\u0012\u0019\u000e\u0016\u0011\u0007";
        objectArray[19] = "h\u0014,7Y_e\b)Y\u02513,\u00056fC\u0002)\u0005'9";
        objectArray[20] = ",<;up\b)<**\tBx,\u0002.qY|\u0019/.nFx<Kve[z5{6j[*Pr&y\u0006law&hY\u0015";
        objectArray[21] = "-\u001e\u0010H*Q \u0002\u0015&\u0451=mX\u0017\u0018(_?\\EH";
        objectArray[22] = "\u001bef\r\u001c-\u0016ycc\u03b9A_t|\\\u0006pZtm\u0003";
        objectArray[23] = "XD23@=UX7]\u029aQ\u0018\u00025cB3J\u0006g3";
        objectArray[24] = "9<n=*_4 kS\u01a43yzim(Q+~;=";
        objectArray[25] = "\t|E3/y[9G%\u0015i7z[(o(I/\u0002%uE\t#C-x;\\zN7\u0015";
        objectArray[26] = "b \u001bq\u0016M95\u0018tnI1?\u001cv\u0012^&\u000b\u0010q\u0012R:?\u0006\rQJ%k\u0016lTP`3}6\tO-3\u0018<\u000b^bP";
        objectArray[27] = "20Yk~0?,\\\u0005\u01b5\\rv^;|> r\fk";
        objectArray[28] = "G\u0014(XQ\u0017J\b-6\u04fe{\u0007R/\bS\u0019UV}X";
        objectArray[29] = "d!;})\u000bi=>\u0013\u04bdg 0!,3V%00s";
        objectArray[30] = "Z#\u0001G?@W?\u0004)\u02f5,\u001e2\u001b\u0016%\u001d\u001b2\nI";
        objectArray[31] = "iB\u0000I(\nd^\u0005'\u03e8f)\u0004\u0007\u0019*\u0004{\u0000UI";
        objectArray[32] = "lz\u0003'\u0019baf\u0006I\u04ae\u000elz\u0003'\u0019baf\u0006";
        objectArray[33] = "&W/GJ{j\\+T6<\u007fB;Tq,\u0016\u001a*[Y'&Z%[\tB&W/GJ{j\\+T6";
        objectArray[34] = "I\u001a\u001a4\u00184D\u0006\u001fZ\u045aX\t\\\u001dd\u001a:[XO4";
        objectArray[35] = "&\u0018xC\u001f2+\u0004}-\u01c1^b\tb\u0012\u0005og\tsM";
        objectArray[36] = "_t+wox\u000e12eSE)\u0014\u0010XS+T17(1z\u0011(%";
        objectArray[37] = "jDG\u0018m\u001fgXBv\u0423s*\u0002@Ho\u0011x\u0006\u0012\u0018";
        objectArray[38] = "d%?`FZi9:\u000e\u04316 4%1\\\u0007%44n";
        objectArray[39] = "\u000e\u001fpI3j\u0003\u0003u'4\u0006J\u000ej\u0018)7O\u000e{G";
        objectArray[40] = "1\u0006h7_(?\rn\"b{XT5/\u0018:&\u0001l\"\u0002Wf\r-*\u000f)3T 0b";
        objectArray[41] = "\u0014<k\u001fY^\u0019 nq\u041f2TzlO[P\u0006~>\u001f";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "\u0000\u0004sJgi\r\u0018v$\u04a9\u0005@Bt\u001aeg\u0012F&J";
    }

    private static Class calcClass_832(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandExceptionUtil3.calcInt_1150(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandExceptionUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2496(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2497(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2498(long l, long l2) {
        int n = CommandExceptionUtil3.calcInt_1150(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandExceptionUtil3.calcClass_832(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandExceptionUtil3.calcClass_832(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandExceptionUtil3.calcField_2496(clazz3, string2, clazz2)) != null) {
                    CommandExceptionUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandExceptionUtil3.calcField_2497(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandExceptionUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandExceptionUtil3.calcClass_832(1108203447212795L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2496(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2497(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2498(long l, long l2) {
        int n = CommandExceptionUtil3.calcInt_1150(l, l2);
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
                clazz3 = CommandExceptionUtil3.calcClass_832(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandExceptionUtil3.calcClass_832(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandExceptionUtil3.calcMethod_2496(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandExceptionUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandExceptionUtil3.calcClass_832(1108203447212795L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandExceptionUtil3.calcMethod_2497(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandExceptionUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandExceptionUtil3.calcClass_832(1108203447212795L, 0L);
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

    private static MethodHandle calcMethodHandle_832(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'P' || c == '\u00a2' || c == 'T' || c == 'v') {
                field = CommandExceptionUtil3.calcField_2498(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandExceptionUtil3.calcMethod_2498(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1160(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandExceptionUtil3.calcMethodHandle_832(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1321(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandExceptionUtil3.class, "calcObject_1159", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandExceptionUtil3.class, "calcObject_1160", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

