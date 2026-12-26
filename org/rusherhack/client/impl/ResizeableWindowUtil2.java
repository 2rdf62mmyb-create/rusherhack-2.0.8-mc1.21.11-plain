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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.internal.EventCommand;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.RichTextViewUtil;
import org.rusherhack.client.impl.TextFieldComponentUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindowUtil2
extends ResizeableWindow {
    private final RichTextViewUtil richTextViewUtil;
    private final TextFieldComponentUtil textFieldComponentUtil;
    private int intValue;
    private final BooleanSetting booleanSetting;
    private final List<String> list;
    public static ResizeableWindowUtil2 resizeableWindowUtil2;
    private final TabbedView tabbedView;
    public boolean boolValue;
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

    @Subscribe(stage=Stage.ALL)
    private void setEventCommand(EventCommand object) {
        block4: {
            Object object2;
            block3: {
                Stage stage;
                Stage stage2;
                block2: {
                    long l = longValue ^ 0x1C8C7D0102FFL;
                    boolean bl = ResizeableWindowUtil2.isEnabled_1681();
                    ResizeableWindowUtil2 resizeableWindowUtil2 = object3;
                    Object object3 = object;
                    object = resizeableWindowUtil2;
                    stage2 = ((EventCommand)object3).getStage();
                    stage = Stage.ON;
                    if (bl) break block2;
                    if (stage2 == stage) {
                        long cfr_ignored_0 = 0x1F8AA09A4007BF7AL ^ l;
                        ((ResizeableWindowUtil2)object).richTextViewUtil.add("> " + ((EventCommand)object3).getInput(), Color.WHITE.getRGB());
                        ((ResizeableWindowUtil2)object).list.add(((EventCommand)object3).getInput());
                        ((ResizeableWindowUtil2)object).intValue = ((ResizeableWindowUtil2)object).list.size();
                        return;
                    }
                    object2 = object3;
                    if (bl) break block3;
                    stage2 = ((EventCommand)object2).getStage();
                    stage = Stage.POST;
                }
                if (stage2 != stage) break block4;
                object2 = object3;
            }
            if (((EventCommand)object2).getOutputAsComponent() != null) {
                ((ResizeableWindowUtil2)object).richTextViewUtil.add(((EventCommand)object3).getOutputAsComponent(), Color.LIGHT_GRAY.getRGB());
            }
        }
    }

    public ResizeableWindowUtil2() {
        long l = longValue ^ 0x3E6F6494C540L;
        ResizeableWindowUtil2 resizeableWindowUtil2 = iScrollable;
        long cfr_ignored_0 = 0x153C084B193D2D8BL ^ l;
        super("Console", 150.0, 100.0, 300.0, 200.0);
        resizeableWindowUtil2.boolValue = 2 & 5;
        ResizeableWindowUtil2 resizeableWindowUtil22 = resizeableWindowUtil2;
        resizeableWindowUtil2.list = new ArrayList<String>();
        resizeableWindowUtil2.intValue = resizeableWindowUtil2.boolValue;
        ResizeableWindowUtil2 resizeableWindowUtil23 = resizeableWindowUtil2;
        long cfr_ignored_1 = 0x27379534B47676CDL ^ l;
        resizeableWindowUtil2.booleanSetting = new BooleanSetting("Timestamps", 3 >> 1);
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[5 >> 3] = resizeableWindowUtil2.booleanSetting;
        resizeableWindowUtil2.registerSettings(settingArray);
        ResizeableWindowUtil2 resizeableWindowUtil24 = resizeableWindowUtil2;
        long cfr_ignored_2 = 0x5603063D4E367FF7L ^ l;
        resizeableWindowUtil2.richTextViewUtil = new RichTextViewUtil(resizeableWindowUtil2, "Log", resizeableWindowUtil2);
        boolean bl = ResizeableWindowUtil2.isEnabled_1681();
        ResizeableWindowUtil2 resizeableWindowUtil25 = ResizeableWindowUtil2.resizeableWindowUtil2;
        if (!bl) {
            if (resizeableWindowUtil25 != null) {
                resizeableWindowUtil2.richTextViewUtil.getContent().addAll(ResizeableWindowUtil2.resizeableWindowUtil2.richTextViewUtil.getContent());
            }
            ResizeableWindowUtil2.resizeableWindowUtil2 = resizeableWindowUtil2;
            try {
                long cfr_ignored_3 = 0x3B2F7FFFF537C807L ^ l;
                long cfr_ignored_4 = 0x6142716A37CC4CEFL ^ l;
                long cfr_ignored_5 = 0x1A5864D7DF271F4BL ^ l;
                resizeableWindowUtil2.setIcon(new VectorGraphic("rusherhack/graphics/windows/console_window.svg", 64, 64));
                resizeableWindowUtil25 = resizeableWindowUtil2;
            }
            catch (Exception exception) {
                long cfr_ignored_6 = 0x55D94D04C85CDF1AL ^ l;
                Object[] objectArray = new Object[3 & 5];
                objectArray[3 & 4] = exception;
                JsonConfigurationUtil.CONST_4230.error("Failed to load console window icon", objectArray);
                resizeableWindowUtil25 = resizeableWindowUtil2;
            }
        }
        resizeableWindowUtil25.setMinWidth(100.0);
        resizeableWindowUtil2.setMinHeight(100.0);
        IScrollable iScrollable = new ComboContent(resizeableWindowUtil2);
        ResizeableWindowUtil2 resizeableWindowUtil26 = resizeableWindowUtil2;
        ResizeableWindowUtil2 resizeableWindowUtil27 = resizeableWindowUtil2;
        long cfr_ignored_7 = 0x59A906BE828E04D3L ^ l;
        resizeableWindowUtil2.textFieldComponentUtil = new TextFieldComponentUtil(resizeableWindowUtil27, resizeableWindowUtil27, "Command Input", 100.0);
        long cfr_ignored_8 = 0x74AA672C52DFC9D9L ^ l;
        ResizeableWindowUtil2 resizeableWindowUtil28 = resizeableWindowUtil2;
        ButtonComponent buttonComponent = new ButtonComponent(resizeableWindowUtil28, "Submit", () -> {
            long l = longValue ^ 0x16BF4BAF02F6L;
            ResizeableWindowUtil2 resizeableWindowUtil2 = object;
            Object object = resizeableWindowUtil2.textFieldComponentUtil.getValue();
            if (((String)object).isEmpty()) {
                return;
            }
            object = JsonConfigurationUtil.jsonConfigurationUtil.getSettingUtil3().calcEventCommand((String)object, 5 >> 3);
            if (((EventCommand)object).getOutputAsComponent() != null) {
                ResizeableWindowUtil2 resizeableWindowUtil22 = resizeableWindowUtil2;
                resizeableWindowUtil22.boolValue = 3 >> 1;
                JsonConfigurationUtil.CONST_4230.info(((EventCommand)object).getOutputAsComponent().getString());
                resizeableWindowUtil22.boolValue = 5 >> 3;
            }
            resizeableWindowUtil2.textFieldComponentUtil.setValue("");
        });
        resizeableWindowUtil2.textFieldComponentUtil.setReturnCallback(object2 -> {
            long l = longValue ^ 0x2AF62B49FB1EL;
            ButtonComponent buttonComponent = buttonComponent;
            buttonComponent = object2;
            object2 = buttonComponent;
            ((ButtonComponent)object2).onClick();
        });
        IScrollable iScrollable2 = iScrollable;
        ((ComboContent)iScrollable2).addContent(resizeableWindowUtil2.textFieldComponentUtil, ComboContent$AnchorSide.LEFT);
        ((ComboContent)iScrollable2).addContent(buttonComponent, ComboContent$AnchorSide.RIGHT);
        ResizeableWindowUtil2 resizeableWindowUtil29 = resizeableWindowUtil2;
        resizeableWindowUtil2.tabbedView = new TabbedView((Window)resizeableWindowUtil2, (List<WindowContent>)List.of(resizeableWindowUtil2.richTextViewUtil, iScrollable));
        JsonConfigurationUtil.CONST_4221.subscribe(resizeableWindowUtil2);
    }

    @Override
    public void onKeybindEvent() {
        long l = longValue ^ 0x5582B19B2A03L;
        ResizeableWindowUtil2 resizeableWindowUtil2 = this;
        super.onKeybindEvent();
        resizeableWindowUtil2.textFieldComponentUtil.setFocused(3 >> 1);
    }

    public RichTextView getRichTextView() {
        long l = longValue ^ 0x4F7E19C95500L;
        return this.richTextViewUtil;
    }

    @Override
    public void setFocused(boolean bl) {
        block3: {
            ResizeableWindowUtil2 resizeableWindowUtil2;
            block2: {
                ResizeableWindowUtil2 resizeableWindowUtil22;
                long l = longValue ^ 0x68A538CD737AL;
                boolean bl2 = ResizeableWindowUtil2.isEnabled_1681();
                boolean bl3 = bl;
                resizeableWindowUtil2 = resizeableWindowUtil22 = this;
                if (bl2) break block2;
                boolean bl4 = bl3;
                super.setFocused(bl4);
                if (!bl4) break block3;
                resizeableWindowUtil2 = resizeableWindowUtil22;
            }
            resizeableWindowUtil2.textFieldComponentUtil.setFocused((4 ^ 5) != 0);
        }
    }

    @Override
    public WindowView getRootView() {
        long l = longValue ^ 0x7E0D00E341A9L;
        return this.tabbedView;
    }

    public static void setBool_34(boolean bl) {
        boolValue_1 = bl;
    }

    public static boolean isEnabled_1680() {
        return boolValue_1;
    }

    public static boolean isEnabled_1681() {
        boolean bl = ResizeableWindowUtil2.isEnabled_1680();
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
                        ResizeableWindowUtil2.longValue = VectorUtil.calcUtil3_2(-951244681361931458L, -8094019780813770556L, MethodHandles.lookup().lookupClass()).calcLong_10(263723849815539L);
                        var20 = ResizeableWindowUtil2.longValue ^ 89936210143924L;
                        ResizeableWindowUtil2.listOfObject = new Object[90];
                        ResizeableWindowUtil2.listOfString_2 = new String[90];
                        ResizeableWindowUtil2.doVoid_807();
                        ResizeableWindowUtil2.map = new HashMap<K, V>(13);
                        ResizeableWindowUtil2.setBool_34(true);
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
                        var18_3 = new String[8];
                        var16_4 = 0;
                        var15_5 = "s\u00dd\u000eow~\u00d9tf\u0099*\u00aa\u00f0/\tF\u0010\u00f9\u0001\tX\u00d2m\u008e\u0012\u00dap\u00af_\u00ef\u0086\u00d0u\u0010\u0099\u00be\u00ce\u001f\u00f0T,\u0094\u0005\u000e\u00b6?\u00a6\u009f\u0001H\u0018\u0083\u00f0\u00bb\u00f6\u00bdB\u00970\u00be\u00b5\u0081=\u0097o\u00d7\u0090\u00e5\u00ed&IwG3\u00e5@\u00e1A'\u00c1\u00e8w\u00feb1\u000f:\u00d5\u0093\u009a\u008e6\u0018\u00e4\u00b2\u00eaD\u009b8rx\u00d6\u0087\u00bev\u00a4\u00f2\u00bb\f~.p\u00aawr\u00b8\u0091\u00b1\u0006\u00d7\u0003!\bW\u0099\u0094\u008e\u001a\u009ai\u00b7\u0098WS\u00a9\r\u00dc\u00f6n,\u0010Ky\u00bf\u0084e\u00e3\u00ff\u00dda \u008d\u0093\u00b3\u0003\u009d\u0086";
                        var17_6 = "s\u00dd\u000eow~\u00d9tf\u0099*\u00aa\u00f0/\tF\u0010\u00f9\u0001\tX\u00d2m\u008e\u0012\u00dap\u00af_\u00ef\u0086\u00d0u\u0010\u0099\u00be\u00ce\u001f\u00f0T,\u0094\u0005\u000e\u00b6?\u00a6\u009f\u0001H\u0018\u0083\u00f0\u00bb\u00f6\u00bdB\u00970\u00be\u00b5\u0081=\u0097o\u00d7\u0090\u00e5\u00ed&IwG3\u00e5@\u00e1A'\u00c1\u00e8w\u00feb1\u000f:\u00d5\u0093\u009a\u008e6\u0018\u00e4\u00b2\u00eaD\u009b8rx\u00d6\u0087\u00bev\u00a4\u00f2\u00bb\f~.p\u00aawr\u00b8\u0091\u00b1\u0006\u00d7\u0003!\bW\u0099\u0094\u008e\u001a\u009ai\u00b7\u0098WS\u00a9\r\u00dc\u00f6n,\u0010Ky\u00bf\u0084e\u00e3\u00ff\u00dda \u008d\u0093\u00b3\u0003\u009d\u0086".length();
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
                            var18_3[var16_4++] = ResizeableWindowUtil2.calcString_771(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00ad\u00ce\u00b8M\u00af\u00f3\u00eb\u00e1\u00ecq\u00d0\u00af\u00f9\u00ec=\b6P\u00a0Ys\u0091B7\u0004\u00bb\u00cc\u00c1c\u00e8\u000e\u00a2H@\\EQ\u0017K\u00d5\u0092\u00f5\u000b\u008e~\u00feS\u00ed2\u00d6\u00f9aW}aB\u00bds\u00fc\u00d9\u00a7\u001a\u00ad\u00ceZ\u008f\u00d3u\u00a3\u0085R \u0012\u00a8\u0096[\u00c5\u009e-NauN\u0091Df\u0089\u00b7\b\u00f2\u00fd\u00e1]]\u00d6A\u008c\u00ed2\u0097\u0010S\u00da\u00e7{";
                            var17_6 = "\u00ad\u00ce\u00b8M\u00af\u00f3\u00eb\u00e1\u00ecq\u00d0\u00af\u00f9\u00ec=\b6P\u00a0Ys\u0091B7\u0004\u00bb\u00cc\u00c1c\u00e8\u000e\u00a2H@\\EQ\u0017K\u00d5\u0092\u00f5\u000b\u008e~\u00feS\u00ed2\u00d6\u00f9aW}aB\u00bds\u00fc\u00d9\u00a7\u001a\u00ad\u00ceZ\u008f\u00d3u\u00a3\u0085R \u0012\u00a8\u0096[\u00c5\u009e-NauN\u0091Df\u0089\u00b7\b\u00f2\u00fd\u00e1]]\u00d6A\u008c\u00ed2\u0097\u0010S\u00da\u00e7{".length();
                            var14_7 = 32;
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
                            var18_3[var16_4++] = ResizeableWindowUtil2.calcString_771(var19_9).intern();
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
                ResizeableWindowUtil2.listOfString = var18_3;
                ResizeableWindowUtil2.listOfString_1 = new String[8];
                ResizeableWindowUtil2.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "\u0086\u00d40\u009c9\u00bd\u0095\u00d2:\u0089#\u00cb\u00e2\u00ff\u00c0\u009a";
                var5_15 = "\u0086\u00d40\u009c9\u00bd\u0095\u00d2:\u0089#\u00cb\u00e2\u00ff\u00c0\u009a".length();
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
        ResizeableWindowUtil2.listOfLong = var6_12;
        ResizeableWindowUtil2.listOfInteger = new Integer[2];
        ResizeableWindowUtil2.listOfString[0] = "\u00fbH\u00ffB\u00c5\u00ef1*";
        ResizeableWindowUtil2.listOfString[5] = "\u00c0\u00een\u00d9\u00b9^\u00b8I";
        ResizeableWindowUtil2.listOfString_2[1] = "java/lang/Boolean";
        ResizeableWindowUtil2.listOfString_2[2] = "java/lang/Void";
        ResizeableWindowUtil2.listOfString_2[21] = "java/lang/Integer";
        ResizeableWindowUtil2.listOfString_2[24] = "java/lang/Double";
    }

    private static Exception calcException_9(Exception exception) {
        return exception;
    }

    private static String calcString_771(byte[] byArray) {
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

    private static String calcString_772(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1762;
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
            ResizeableWindowUtil2.listOfString_1[n2] = ResizeableWindowUtil2.calcString_771(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_988(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindowUtil2.calcString_772(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1120(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_982(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6719;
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
            ResizeableWindowUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_983(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableWindowUtil2.calcInt_982(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1121(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_984(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 56;
            case 2 -> 40;
            case 3 -> 29;
            case 4 -> 11;
            case 5 -> 53;
            case 6 -> 9;
            case 7 -> 20;
            case 8 -> 0;
            case 9 -> 22;
            case 10 -> 25;
            case 11 -> 23;
            case 12 -> 16;
            case 13 -> 31;
            case 14 -> 58;
            case 15 -> 59;
            case 16 -> 62;
            case 17 -> 48;
            case 18 -> 57;
            case 19 -> 32;
            case 20 -> 5;
            case 21 -> 3;
            case 22 -> 6;
            case 23 -> 33;
            case 24 -> 63;
            case 25 -> 13;
            case 26 -> 30;
            case 27 -> 50;
            case 28 -> 60;
            case 29 -> 7;
            case 30 -> 61;
            case 31 -> 4;
            case 32 -> 8;
            case 33 -> 52;
            case 34 -> 10;
            case 35 -> 19;
            case 36 -> 54;
            case 37 -> 18;
            case 38 -> 45;
            case 39 -> 51;
            case 40 -> 38;
            case 41 -> 15;
            case 42 -> 35;
            case 43 -> 55;
            case 44 -> 44;
            case 45 -> 42;
            case 46 -> 34;
            case 47 -> 41;
            case 48 -> 17;
            case 49 -> 37;
            case 50 -> 49;
            case 51 -> 43;
            case 52 -> 26;
            case 53 -> 28;
            case 54 -> 2;
            case 55 -> 46;
            case 56 -> 24;
            case 57 -> 1;
            case 58 -> 21;
            case 59 -> 39;
            case 60 -> 14;
            case 61 -> 47;
            case 62 -> 36;
            default -> 12;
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
        ResizeableWindowUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_807() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "*\u0010\fFa&6\n\u000e\u001a{2&\tE\u000b\u007f: \f\u001fFr#,L\u001e\u0001=$,\f\u000f\u0007d}&\r\u0005\u001cv=1L\b\u0007~#*\f\u000e\u0006g}\u0011\u0007\u0013\u001cU: \u000e\u000f+|>5\r\u0005\r}'";
        objectArray[1] = Boolean.TYPE;
        ResizeableWindowUtil2.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        ResizeableWindowUtil2.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u0003(\u0014k6v\u001f2\u00167,b\u000f1]&(j\t4\u0007k-n\u001c6]\u0396";
        objectArray[4] = "\u0016#\nQBI\n9\b\rX]\u001a:C\u001c\\U\u001c?\u0019QYQ\t=C\u04e1";
        objectArray[5] = "0\u0000L5H\u0012;\u000f]z#\u00069\u0004J \u000f\u00114";
        objectArray[6] = "\u001aJzK5Q\u0006Px\u0017/E\u0016S3\u0006+M\u0010ViK&T\u001c\u0016h\fiS\u001cVy\n0\n\u0016Ws\u0011\"J\u0001\u0016~\n*T\u001aVx\u000b3\n7Mi\u0011(J6Wp\u0015(J\u0010Vi";
        objectArray[7] = "=\u00122K\u0001t6\u001d#\u0004|l%\u001a*M";
        objectArray[8] = "\u007f@$\"]>cZ&~G*sYmoC\"u\\7\"\u0470";
        objectArray[9] = "~8u}>ab\"w!$ur!<0 }t$f}%ya&<\u04ab";
        objectArray[10] = "\t1L>*`\u0015+Nb0t\u0005(\u0005s7g\u0003mG\u007f?r\u000f-L>\u0014z\u0001$Nb";
        objectArray[11] = "\b\f*\u001f\u001bk\u0014\u0016(C\u0001\u007f\u0004\u0015cR\u0005w\u0002\u00109\u001f\bn\u000eP(G\fp\u0013\rcX\u0007j\u0002\f#P\u00050\"\b(_\u001d]\b\u0013 P\u0007z";
        objectArray[12] = "7b\f\u00019\u001b7b\u001b]5\u0014-)\u001bC5\u0001*XJ\u001abC";
        objectArray[13] = "\u0016\u000fH_4<\n\u0015J\u0003.(\u001a\u0016\u0001\u0012* \u001c\u0013[_/$\t\u0011\u0001\u0499";
        objectArray[14] = ".< -h\u001a2&\"qr\u000e\"%i`v\u0006$ 3-{\u001f(`2j4\u0018( #lmA7'\"t4; ,%f~9(+0";
        objectArray[15] = "\u0013x\u001cNx2\rp\u0006\u0001\u001a.\nm";
        objectArray[16] = "I#yu\u0016PB,h:w^I'l`";
        objectArray[17] = "YS#_l!EI!\u0003v5UJj\u0012r=SO0_\u007f$_\u000f1\u00180#_O \u001eizUN*\u0005{:B\u000f\u0007\u001es6Yb+\u001fj1XU";
        objectArray[18] = "\f\r5\u001c\u001e\u0010\u0010\u00177@\u0004\u0004\u0000\u0014|Q\u0000\f\u0006\u0011&\u001c\r\u0015\nQ'[B\u0012\n\u00116]\u001bK\u0000\u0010<F\t\u000b\u0017Q\u0005[\u0002\u0001\f\b\u0011]\u0002\u0011\u0006\u0011&";
        objectArray[19] = "\u001f&9\u00117?\u0003<;M-+\u0013?p\\)#\u0015:*\u0011$:\u0019z+Vk=\u0019::P2d\u0013;0K $\u0004z\u001dP((\u001f\u00171Q1/\u001e z~+)\u0018;,l,.\u0015";
        objectArray[20] = "v\u0014\u0018\u000b\u0017\u0000j\u000e\u001aW\r\u0014z\rQF\n\u0007|H\u001aS\u0000\u001bmH:S\u0000\u001bm$\nV";
        objectArray[21] = Integer.TYPE;
        ResizeableWindowUtil2.listOfString_2[21] = "java/lang/Integer";
        objectArray[22] = "^zH`\u001e]B`J<\u0004IRc\u0001-\u0000ATf[`\u0005EAd\u0001\u008f";
        objectArray[23] = "j\u000ejI{!v\u0014h\u0015a5f\u0017#\u0004e=`\u0012yIh$lRk\u0002h p\u000ehI~=k\u0018b\u0010'\u0006`\u000fd\u001dl5g\u0010h0`:a\u0013z";
        objectArray[24] = Double.TYPE;
        ResizeableWindowUtil2.listOfString_2[24] = "java/lang/Double";
        objectArray[25] = "\u0018XTX;#\u0006PN\u0017V9\u001eUGZa?\u001dW";
        objectArray[26] = "U\f^\u0014a.I\u0016\\H{:Y\u0015\u0017Y|)_P__r/O\f\\\u0014Z\u001d_\u001fMOa>y\u0011W\\z<O\fXX\u007f>";
        objectArray[27] = "8\u001e2m(1\u0011'.w*m\u000b3>ta|\f 81<z\u0017&4q(107)k&q\u0004i";
        objectArray[28] = "\u0006\u001f\u001fL,T\u001a\u0005\u001d\u00106@\n\u0006V\u00011S\fC\u0014\r9F\u0000\u0003\u001fL\u0017m\u0006\n";
        objectArray[29] = "?77p-$J\u0017<\u007f<k+\u00197t81_";
        objectArray[30] = "f\u0005wfp\u0001m\nf)\u001c\u0002c\bdf0";
        objectArray[31] = "/\u001b\u000b\n%\u00163\u0001\tV?\u0002#\u0002BG;\n%\u0007\u0018\n>\u000e0\u0005B\u038d";
        objectArray[32] = "]\u0017dG@#A\rf\u001bZ7Q\u000e-\n]$WKp\fF\"[\u000bdGp9]\tf\b\\\u0005W\u0011w\u0000\\1";
        objectArray[33] = "#{\u0012h\f\u0016?a\u00104\u0016\u0002/b[%\u0012\n)g\u0001h\u001f\u0013%'\u0000/P\u0014%g\u0011)\tM:`\u00101P4%g\u0011)\t5%l\u0002";
        objectArray[34] = "~|a[\u0007\nbfc\u0007\u001d\u001ere(\u0016\u0019\u0016t`r[\u0014\u000fx `\u0010\u0014\u000bd|c[\u0002\u0016\u007fji\u0002[(x`b\u001a\u0002";
        objectArray[35] = "\u0000um\u0017Mq\u001cooKWe\fl$ZSm\ni~\u0017^t\u0006)x\\Q`\nu$^Me\u001focZ\u0011M(ukIWm\f";
        objectArray[36] = "\u000bP$B\u0010_\u0015X>\rX_\u000fR&JQDOr=MM_\fT ";
        objectArray[37] = "\u0005ZC\u0013\nh\u0019@AO\u0010|\tC\n^\u0017o\u000f\u0006AK\u001ds\u001e\u0006WI\u0019z\u000f\u0006wI\u0019z\u000f";
        objectArray[38] = "A3MOok\\&\u0015m.fD ";
        objectArray[39] = "{\r]z%YdQPJpRa?U.bR\u001d]L-s_!\u0003\f..?";
        objectArray[40] = "K[\u001f6~i\u001b\u0004N3A/[\u0000\u0004>;5L\u0007\u007f?z*\u001f\u0004\u001a3,d@jF2?=J\u0003\u00049<=&";
        objectArray[41] = "`r\u0004q5T2?\u0014iS\u009f]1\u0017m\"\u0004'd\u0015j8k";
        objectArray[42] = "\u000bp\u000b\u0000sY\\x\u0012BC\u03ba1cV\b~\u0019Tu\u001c\u001d#";
        objectArray[43] = "@`)H\u0004\u0011\u0011u \bu\u0004Hm5x\u001bFWu;\b\u0005\u000e[~X";
        objectArray[44] = "\u001cR8$\u0005|KZ!f5\u01f5&\u0019'c\\8^R80Q";
        objectArray[45] = "\t5\u007f2!\u000f\u0002kk#[\t\u000buP3=-\u0007ei2[\u001d\u00012vof\u001cV5tRb\u0015\u0018`y; \u001e\u001b`\u0015";
        objectArray[46] = "Vqrjg\b\u0007d{*\u0016\u000fSbJ>rf_\u007f;bvXM2;8\u0016_Upajx\u0003\\4sZ";
        objectArray[47] = "a\u0015jnScmA<6\"amJ6-^vz~:*^zfJ,V@%zI=$^}aHWoEeiI>-Nfi%";
        objectArray[48] = "\u0001+Y|\u001cBSfIdz\u053b<;\u0017z\u0019B\u0001kH+\u001c";
        objectArray[49] = "\u0012Q\u0016IPXEY\u000f\u000b`\u009f(\u0012\u001bN\u0002\u0012FN\u0012\n\u0010";
        objectArray[50] = "ZzJnNe\u0011e\u0019cpt\u0007nt7\f`T\u007fLaA$\u000f\u0002\u001a>\u000ew\br\u0004v\u0002|k;\u0013y\u0019q\u0002y\u0018z\u0019\u001d";
        objectArray[51] = ":m\u0012nFz`{X{(a7e_loq^8H\u007fJ/0dA;X\u001f:m\u0012nFz`{X{(";
        objectArray[52] = "\u0013\u0017yzZ\b[\u0012|74\u007f-mypLH\u0005]1uI\u0005";
        objectArray[53] = "GG(OygWKh]\u0002Q\u007fn\u0017aUZdh\u0006={sAS,Ok\u007f\u0001A";
        objectArray[54] = "W-\u00037!\u007f\u0000%\u001au\u0011\u0403m2\bpvw\u0006n\u0001~a";
        objectArray[55] = "5r\u0014GgD>,\u0000V\u001dB72;F{y7/\u0011Ga95)ED \u00044~BF\u001d\u0000=0\u0017KtB63\u0017'";
        objectArray[56] = "1#)WT(%`<Ue&:d\u001d[\u00035:~*<\f6&('R]#/hV";
        objectArray[57] = "\u0013F\tWmx\f\u001a\u0004g,s\tt\u0001\u0003*su\u0016\u0018\u0000;~IHX\u0003f\u001eLM\u0016\u000e;w\u000eF\u0015\u000eW";
        objectArray[58] = "\r/\u000fTGzSo\f\t''J\u0012\r@[71f\u0002FEv_:\u000b\u0002WF";
        objectArray[59] = "`-J>R\u0002\u007fqG\u000e\u0013\tz\u000fLe\u0015\u001fk-+7\u0002\u001adqEk\u000b^vA\u0012i\u0016\rj(Pb\u0015\r\u0006";
        objectArray[60] = "\u0001X\u0004\u000by:^N\bI\u0019:\nB'^~'gY\u0005\\`=_P\u001a['A^Y\u0018\\u(\u001cR\u001b\\\u0019";
        objectArray[61] = "8?\nOde'c\u0007\u007f%n\"\t\u0006\u0003#y8\u0018\u0002\u001b:i78\b\u007f&><k\u0000\u00153ln7kF9}7?\u0002\u00042~7S";
        objectArray[62] = "s_,<We!\u0012<$1\u0392N\u001f.%W<qMc5O";
        objectArray[63] = "\u001e`.y\u0010)Ih7; \u0091$!x<D!J+r1^";
        objectArray[64] = "AvLM_r\tsI\u00001\u001a~Wh=I8A|Z\r\u0001=D1";
        objectArray[65] = "Ym\u0002qfT\u000f F*\u001b\u0003\u0004m$2a\r\u000f~\u007frk\u000b\u0005qC,+\bX\u0011";
        objectArray[66] = "+\u001au5o0z\u000f|u\u001e9,en>`g,\u0000bh.8B\u000f?{'0'\u0003i5x^+\u001au5o0z\u000f|u\u001e";
        objectArray[67] = "=3<\u0017?K)>*S\u0003A;/\r\feT:%:ko\u00146:xZfP>&F\u0007eD=~{\u0006eA/C\u007f\f}A;*=\u0007~AW";
        objectArray[68] = "=2\rC&hnl\u001d@Hy`v;Q!y`\n\u0018W0fc:PR5+\r";
        objectArray[69] = "\tsT(,P^{Mj\u001c\u04df3g\n/vICyB#}";
        objectArray[70] = "\u0000H]p\u001c\u0001ZE[\"z\u001aYIV\u001fF\u000bXKQ#\u0018K[\u00161&\u001d\u0005VKXd\u0016\u0006V'";
        objectArray[71] = "\u0002\u0012ea8]W\u0010b{W\u019b<Bow;G\u0000\u001c/tf'\u0005\u0014argIY\u001d%`W\u0017\u0004\u0013q~)DZ\u0003r\u0010";
        objectArray[72] = "(FZcs8z\u000bJ{\u0015\u052b\u0015\u0004Jizao^Go(";
        objectArray[73] = "\u0012[e~\u0007\\\u0013[`l:;?rIH:\r\u0018Qc)\u0007\f\u0018Tq";
        objectArray[74] = "b\\5\f5v|HhU\u000f\u04bc\f\rt\rc*0S4\u000e>J0Ac\u0006ovn\u0001`[\u000f";
        objectArray[75] = "\u00008[3}uW0BqM\u01be:xF-4?@/N4v";
        objectArray[76] = "\u001aPjl\u001e\rI\u000ezop\u001cG\u0014Fd\b\u000eVh;r\u0017\u001fJTe2\u0014B*";
        objectArray[77] = "(\u0013r6K8\u007f\u001bkt{\u01a5\u0012P\u007f1\u0019r|\fvu\u000bB+\u000ek&\u0017+i\u0005h&{";
        objectArray[78] = "v\u0010\n\u0014yU7J\t\u000e\u0000Q,dP\bkUJ\u0016S\u0017iZ#TX\u0014i6";
        objectArray[79] = "0y/\u0010Upgq6Rec\n88\u0012X2ue:Y\u000e\n1s3T]ulqx\u0002e";
        objectArray[80] = ")ba7~F&k`0\u0015E1`8'\u0015\u0014;}3=)J{~n]vK0p6:kQ!p_drV\"v6&yU\"\u001a";
        objectArray[81] = "u-a?\u0018V$8h\u007fiQp>\u0010eRF%<ui\u0004\bzR)e\u0017Z,<ulSH\u001c";
        objectArray[82] = "\u0001\u00077u&S\u0011\u000bwg]~8 \u0014J]X\u001e\u001e:|/H\u0012^(";
        objectArray[83] = "\u000bY]&\u001as@F\u000e+$bVMcsTlVA_-\u0014o\u000b!\rvZaYQ\u0013>Vj:\u0018\u00041MgSZ\u000f2M\u000b";
        objectArray[84] = "\u00167#5\f)A?:w<\u0207,$;=\f\"Bu.4L";
        objectArray[85] = "hVWJt/xZ\u0017X\u000f2|LrwE]\u007f\tVRl-aAZY\u000f";
        objectArray[86] = "\u0004\u001c\u0006Inb\u0005\u001c\u0003[S\u001b%46#?9\u0004\u0010W\u001e>9\u0001\u0002";
        objectArray[87] = "x{\u000bXhH{'JXPe\u001c$B\\<X z\u0002_a8 hUW0\u0004~(V\nP";
        objectArray[88] = "q=K\u001bD\u000f\"c[\u0018*\u001e,ya\bV\t<yo\u000ea\u0016$}A\u0013G\u0017=\u0005\u0016\tWN<=@D\u0013\u0015A";
        Object[] objectArray2 = objectArray;
        objectArray[89] = "v\bg\u0005\f\u001e!\u0000~G<\u0175LKj\u0002^T\"\u0017cFLd";
    }

    private static Class calcClass_716(long l, long l2) {
        Class<?> clazz = null;
        int n = ResizeableWindowUtil2.calcInt_984(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ResizeableWindowUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2148(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2149(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2150(long l, long l2) {
        int n = ResizeableWindowUtil2.calcInt_984(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindowUtil2.calcClass_716(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindowUtil2.calcClass_716(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindowUtil2.calcField_2148(clazz3, string2, clazz2)) != null) {
                    ResizeableWindowUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindowUtil2.calcField_2149(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindowUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindowUtil2.calcClass_716(1128055263979991L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2148(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2149(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2150(long l, long l2) {
        int n = ResizeableWindowUtil2.calcInt_984(l, l2);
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
                clazz3 = ResizeableWindowUtil2.calcClass_716(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindowUtil2.calcClass_716(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindowUtil2.calcMethod_2148(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindowUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindowUtil2.calcClass_716(1128055263979991L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindowUtil2.calcMethod_2149(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindowUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindowUtil2.calcClass_716(1128055263979991L, 0L);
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

    private static MethodHandle calcMethodHandle_716(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'S' || c == '\u00cf' || c == 'r' || c == '\u00ee') {
                field = ResizeableWindowUtil2.calcField_2150(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cf' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ResizeableWindowUtil2.calcMethod_2150(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_989(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableWindowUtil2.calcMethodHandle_716(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1122(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindowUtil2.class, "calcObject_988", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowUtil2.class, "calcInt_983", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowUtil2.class, "calcObject_989", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

