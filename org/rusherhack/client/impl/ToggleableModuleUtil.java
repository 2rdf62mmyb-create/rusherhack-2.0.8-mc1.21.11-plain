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
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ToggleableModuleUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private boolean boolValue;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Float> numberSetting;
    private final DecimalFormat decimalFormat;
    private final BooleanSetting booleanSetting_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isListening() {
        long l = longValue ^ 0xB22A7918928L;
        String string = PlayerInfoUtil.getString_4();
        boolean bl = super.isListening();
        if (string != null) return bl;
        if (!bl) return false;
        bl = Globals.Minecraft.method_1542();
        if (string != null) return bl;
        if (bl) return false;
        return 5 >> 2;
    }

    @Subscribe
    private void setEventRender2D(EventRender2D eventRender2D) {
        float f;
        long l;
        ToggleableModuleUtil toggleableModuleUtil;
        long l2;
        block13: {
            block14: {
                String string;
                block9: {
                    block10: {
                        block11: {
                            ToggleableModuleUtil toggleableModuleUtil2;
                            block12: {
                                l2 = longValue ^ 0x6B7CE16A23C4L;
                                string = PlayerInfoUtil.getString_4();
                                toggleableModuleUtil = iFontRenderer;
                                l = System.currentTimeMillis() - LinkedListUtil.CONST_2329.getLastUpdate();
                                float f2 = (float)l - ((Float)toggleableModuleUtil.numberSetting.getValue()).floatValue() * 1000.0f;
                                f = f2 == 0.0f ? 0 : (f2 < 0.0f ? -1 : 1);
                                if (string != null) break block9;
                                if (f >= 0) break block10;
                                toggleableModuleUtil2 = toggleableModuleUtil;
                                if (string != null) break block11;
                                if (!((Boolean)toggleableModuleUtil2.booleanSetting_1.getValue()).booleanValue()) break block12;
                                toggleableModuleUtil2 = toggleableModuleUtil;
                                if (string != null) break block11;
                                if (toggleableModuleUtil2.boolValue) {
                                    long cfr_ignored_1 = 0x414263F31A3EB6BDL ^ l2;
                                    toggleableModuleUtil.doBool((3 & 4) != 0, "Server is no longer lagging");
                                }
                            }
                            toggleableModuleUtil2 = toggleableModuleUtil;
                        }
                        toggleableModuleUtil2.boolValue = 3 ^ 3;
                        return;
                    }
                    f = (float)((Boolean)toggleableModuleUtil.booleanSetting_1.getValue()).booleanValue();
                }
                if (string != null) break block13;
                if (f == false) break block14;
                f = (float)toggleableModuleUtil.boolValue;
                if (string != null) break block13;
                if (f == false) {
                    long cfr_ignored_2 = 0x2B6D64FDCFC97E88L ^ l2;
                    toggleableModuleUtil.doBool((3 & 5) != 0, "Server has started lagging");
                }
            }
            toggleableModuleUtil.boolValue = 3 >> 1;
            f = (float)((Boolean)toggleableModuleUtil.booleanSetting.getValue()).booleanValue();
        }
        if (f == false) {
            return;
        }
        IFontRenderer iFontRenderer = RusherHackAPI.fonts().getHudFontRenderer();
        long cfr_ignored_3 = 0x3B8E7CEA05C2A435L ^ l2;
        long cfr_ignored_4 = 0x57F4C735F52A4EEFL ^ l2;
        String string = "Server has been lagging for " + toggleableModuleUtil.decimalFormat.format((double)l / 1000.0) + " seconds";
        double d = (double)Math.min((float)l - ((Float)toggleableModuleUtil.numberSetting.getValue()).floatValue() * 1000.0f, 500.0f) / 500.0 * 10.0;
        Object object = iFontRenderer;
        object.begin(eventRender2D.getGraphics());
        object.drawString(string, (double)((float)((double)((float)eventRender2D.getGraphics().method_51421() / 2.0f) - iFontRenderer.getStringWidth(string) / 2.0)), d, toggleableModuleUtil.colorSetting.getValueRGB());
        iFontRenderer.end();
    }

    private void doBool(boolean bl, String object) {
        long l = longValue ^ 0x37F025282BCEL;
        String string = PlayerInfoUtil.getString_4();
        ToggleableModuleUtil toggleableModuleUtil = object2;
        Object object2 = object;
        object = toggleableModuleUtil;
        if (string == null) {
            if (((Boolean)((ToggleableModuleUtil)object).booleanSetting_2.getValue()).booleanValue()) {
                Object object3;
                NotificationType notificationType;
                if (bl) {
                    notificationType = NotificationType.WARNING;
                    object3 = object2;
                } else {
                    notificationType = NotificationType.INFO;
                    object3 = object2;
                }
                ((Module)object).sendNotification(notificationType, (String)object3, ((ToggleableModuleUtil)object).booleanSetting_1.hashCode());
                return;
            }
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            Object object4 = object2;
            ClientPacketListener TrapezoidHeight = class_7462.connection;
            TrapezoidHeight.method_45729((String)object4);
        }
    }

    public ToggleableModuleUtil() {
        long l = longValue ^ 0x355B723B785CL;
        long cfr_ignored_0 = 0x2A6D4BB939673C3FL ^ l;
        long cfr_ignored_1 = 0x36A1CD4D88B7928DL ^ l;
        super("LagDetector", "Prints a message in chat/on screen when the server is lagging", ModuleCategory.CHAT);
        ToggleableModuleUtil toggleableModuleUtil = this;
        long cfr_ignored_2 = 0x2EE57F07F40E554FL ^ l;
        this.numberSetting = new NumberSetting<Float>("Delay", Float.valueOf(1.5f), Float.valueOf(0.0f), Float.valueOf(5.0f));
        ToggleableModuleUtil toggleableModuleUtil2 = this;
        long cfr_ignored_3 = 0x3AF653E33379CB6L ^ l;
        long cfr_ignored_4 = 0x71BB7E44323A656FL ^ l;
        toggleableModuleUtil.booleanSetting = new BooleanSetting("Render", "Draws text on your screen when the server is lagging", (3 & 5) != 0);
        ToggleableModuleUtil toggleableModuleUtil3 = this;
        long cfr_ignored_5 = 0x1D9BE7AB165BFC58L ^ l;
        this.colorSetting = new ColorSetting("Color", Color.WHITE);
        ToggleableModuleUtil toggleableModuleUtil4 = this;
        long cfr_ignored_6 = 0x6E72AFD9C2DC799AL ^ l;
        this.booleanSetting_1 = new BooleanSetting("Notification", 5 >> 3);
        ToggleableModuleUtil toggleableModuleUtil5 = this;
        long cfr_ignored_7 = 0x1685FF2F4C7A1A20L ^ l;
        this.booleanSetting_2 = new BooleanSetting("Clientside", 5 >> 2);
        ToggleableModuleUtil toggleableModuleUtil6 = this;
        long cfr_ignored_8 = 0x6C89C74D90D75580L ^ l;
        this.decimalFormat = new DecimalFormat("#.#");
        this.boolValue = 2 & 5;
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[5 >> 3] = this.colorSetting;
        this.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[4];
        settingArray2[5 >> 3] = this.numberSetting;
        settingArray2[4 ^ 5] = this.booleanSetting;
        settingArray2[2] = this.booleanSetting_1;
        settingArray2[3] = this.booleanSetting_2;
        this.registerSettings(settingArray2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ToggleableModuleUtil.longValue = VectorUtil.calcUtil3_2(8661731825610803193L, -7952453485291287475L, MethodHandles.lookup().lookupClass()).calcLong_10(77879560156499L);
                ToggleableModuleUtil.listOfObject = new Object[81];
                ToggleableModuleUtil.listOfString_2 = new String[81];
                ToggleableModuleUtil.doVoid_388();
                ToggleableModuleUtil.map = new HashMap<K, V>(13);
                var0 = ToggleableModuleUtil.longValue ^ 60715357810727L;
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
                var9_3 = new String[13];
                var7_4 = 0;
                var6_5 = "\u00f9\u00f4C6;\u00b5\u0090'\u0004\u0093\u0091K\u008e\\\u00ebFX\r\u00fd\u0011\u009b\u00ab\u00d4\u001f\u0087\u00cf\u00f0\u0091#e\u0095g\u00d7^\u0095jQY\u00c5 \u00e4\u00f4\u00f3\u0086\u00a9\u00ab\u008cU\u0018\u00b2\u00b3w|\u0001\u0019\u009f\u00e0=\u00d7\u00c1!\u00b1K\u00ed\n\u0015\f.\u00b7\u000f\u0092{Fh\u008e\u00c5NJe\u00a7\u00f9\r\u00d4\u00f2=\u0014\u00be\u0087\u0089:\u00f6\u00bf#\u0014\u0086\u00bf=\u00db\u00a1\u00ab\u00c1%\t\rUz\u0011\u0096\u00a9j\u00a1&4\u00c5_U\u0090I\u00b3\u0015Y\n\u00a7\u0088\u0000\u00ae\u0010W\u00c9\u00e8w\\g\u00eb\u0010\u0000z\u00c8\u0093\u00db\u00ed\u00ed\u00efi\u00ed\u0010\u00e7\u0001\u00d0\u0098A\u0017P=\u0095\u00a5\u0089\u008e\u00e8\u0086\u0011\u008c\u00c7J>\u00ff\u009f\b\u00b8\u00e2IW\u00bb\u009dL\u001b\u001d\u00c5\u0010\b\u00e7c\u0001\u00a5A\u00e0\u0001`X\u009e\u00ce:\u00e5\u00fa-\u0010\u00b3\u0014w\u00c1KI\u0096R\u009d\u00d4P\u00f5\u00ba\u0094\u00d2\u00fd\u0010e!\u00de\u0013\u008b\u0019\u00cf\u008cZ\u00daVZ\u0083\u00f6\u00ce- \u00aeA\u00b9\u00b0\u00d6\u0000\u00ab\u0086\"*\u00b3\u00db\u000ff\u00ea/\u00a0/\u0095\u00dfI\u00e5\u00ac\u00a9\u0081\u00ed\u00dcQe\u00a8\"\u00d2X\u0001*\u00c9L\u00dc\u0096\u001cRo\u00a8\u00ff\u00b8s\u0017\u00e1\u00b2\u00bf\u00f9G\u001d\u00d8\u009f\u007f|\u00bfK0\u0093\u009ebd?t\u00ce\"\u00f8[\u0084c\f\u00bf\u0007\u0004\u00b1\u00c9/\n;\u0011+\u00b9\tAw\u009a\u00f9o\u00fc\u0089%\u00f3\u00eei\u00f7h$\u00ed\u0012\u009f1'\u00e0\u00ec\u0013hz\u00fd\u00daN\u00ed\u0017\u00a3\u00faj\u00af\u00e1\u0086i8|\u00ee\u0087w@\u008a\u0092\u00ab\u00bf>\u00ff0:Z\u0016\u00bf\u00d1\u00d7\u008d\\\u00eb\u0090\u00d5\u00dd\u009ed+\u00e39\u001b\u00cc\u00bd\u00c0H0\u0085.\u0012fO6P\u00d2X\u00d6\u0089\u00cd\u00e7\u0096\u0007\u0092G\u00a1\u00ec\u0082\u000f\u001852]*\u00fa\u009d\"j\u00fb\"\u001d\u00a6\u00a6M\u00bbb\u00dcflT\u00d8i\u0007\u008a\u0010\u00f6\u00eb\u00af>\u009cd\u0095l\u00cc\u00da2\u00a4t5\u00bfV";
                var8_6 = "\u00f9\u00f4C6;\u00b5\u0090'\u0004\u0093\u0091K\u008e\\\u00ebFX\r\u00fd\u0011\u009b\u00ab\u00d4\u001f\u0087\u00cf\u00f0\u0091#e\u0095g\u00d7^\u0095jQY\u00c5 \u00e4\u00f4\u00f3\u0086\u00a9\u00ab\u008cU\u0018\u00b2\u00b3w|\u0001\u0019\u009f\u00e0=\u00d7\u00c1!\u00b1K\u00ed\n\u0015\f.\u00b7\u000f\u0092{Fh\u008e\u00c5NJe\u00a7\u00f9\r\u00d4\u00f2=\u0014\u00be\u0087\u0089:\u00f6\u00bf#\u0014\u0086\u00bf=\u00db\u00a1\u00ab\u00c1%\t\rUz\u0011\u0096\u00a9j\u00a1&4\u00c5_U\u0090I\u00b3\u0015Y\n\u00a7\u0088\u0000\u00ae\u0010W\u00c9\u00e8w\\g\u00eb\u0010\u0000z\u00c8\u0093\u00db\u00ed\u00ed\u00efi\u00ed\u0010\u00e7\u0001\u00d0\u0098A\u0017P=\u0095\u00a5\u0089\u008e\u00e8\u0086\u0011\u008c\u00c7J>\u00ff\u009f\b\u00b8\u00e2IW\u00bb\u009dL\u001b\u001d\u00c5\u0010\b\u00e7c\u0001\u00a5A\u00e0\u0001`X\u009e\u00ce:\u00e5\u00fa-\u0010\u00b3\u0014w\u00c1KI\u0096R\u009d\u00d4P\u00f5\u00ba\u0094\u00d2\u00fd\u0010e!\u00de\u0013\u008b\u0019\u00cf\u008cZ\u00daVZ\u0083\u00f6\u00ce- \u00aeA\u00b9\u00b0\u00d6\u0000\u00ab\u0086\"*\u00b3\u00db\u000ff\u00ea/\u00a0/\u0095\u00dfI\u00e5\u00ac\u00a9\u0081\u00ed\u00dcQe\u00a8\"\u00d2X\u0001*\u00c9L\u00dc\u0096\u001cRo\u00a8\u00ff\u00b8s\u0017\u00e1\u00b2\u00bf\u00f9G\u001d\u00d8\u009f\u007f|\u00bfK0\u0093\u009ebd?t\u00ce\"\u00f8[\u0084c\f\u00bf\u0007\u0004\u00b1\u00c9/\n;\u0011+\u00b9\tAw\u009a\u00f9o\u00fc\u0089%\u00f3\u00eei\u00f7h$\u00ed\u0012\u009f1'\u00e0\u00ec\u0013hz\u00fd\u00daN\u00ed\u0017\u00a3\u00faj\u00af\u00e1\u0086i8|\u00ee\u0087w@\u008a\u0092\u00ab\u00bf>\u00ff0:Z\u0016\u00bf\u00d1\u00d7\u008d\\\u00eb\u0090\u00d5\u00dd\u009ed+\u00e39\u001b\u00cc\u00bd\u00c0H0\u0085.\u0012fO6P\u00d2X\u00d6\u0089\u00cd\u00e7\u0096\u0007\u0092G\u00a1\u00ec\u0082\u000f\u001852]*\u00fa\u009d\"j\u00fb\"\u001d\u00a6\u00a6M\u00bbb\u00dcflT\u00d8i\u0007\u008a\u0010\u00f6\u00eb\u00af>\u009cd\u0095l\u00cc\u00da2\u00a4t5\u00bfV".length();
                var5_7 = 48;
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
                    var9_3[var7_4++] = ToggleableModuleUtil.calcString_250(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0096\u00bf\u0001Y\u009d=\u00b7b\u007f,#\u00ff\u00d0\u00a5\u00b8\u00cd\u00a0\u00e85\u0096]y\u0012\u00b50\u008a0f\u00b7\u00cc-\u0083\u00bd$\u008a\r\u0082\u00a2+\u00c0:\u0016\u00f1\u00b3\u00b0\u008a\u009a\u00a8\u00a8\u000b\u00d1@%\u0090\u00a6\u00a3r\u00d8\u00c60L\u00b01\u001a\u00fb\u009b\u0097\tT[\u0081\u00f5\u0089";
                    var8_6 = "\u0096\u00bf\u0001Y\u009d=\u00b7b\u007f,#\u00ff\u00d0\u00a5\u00b8\u00cd\u00a0\u00e85\u0096]y\u0012\u00b50\u008a0f\u00b7\u00cc-\u0083\u00bd$\u008a\r\u0082\u00a2+\u00c0:\u0016\u00f1\u00b3\u00b0\u008a\u009a\u00a8\u00a8\u000b\u00d1@%\u0090\u00a6\u00a3r\u00d8\u00c60L\u00b01\u001a\u00fb\u009b\u0097\tT[\u0081\u00f5\u0089".length();
                    var5_7 = 24;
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
                    var9_3[var7_4++] = ToggleableModuleUtil.calcString_250(var10_9).intern();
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
        ToggleableModuleUtil.listOfString = var9_3;
        ToggleableModuleUtil.listOfString_1 = new String[13];
        ToggleableModuleUtil.listOfString_2[6] = "java/lang/Boolean";
        ToggleableModuleUtil.listOfString_2[8] = "java/lang/Void";
        ToggleableModuleUtil.listOfString_2[9] = "java/lang/Double";
        ToggleableModuleUtil.listOfString_2[11] = "java/lang/Integer";
        ToggleableModuleUtil.listOfString_2[13] = "java/lang/Long";
        ToggleableModuleUtil.listOfString_2[15] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_180(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_250(byte[] byArray) {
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

    private static String calcString_251(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x237E;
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
            ToggleableModuleUtil.listOfString_1[n2] = ToggleableModuleUtil.calcString_250(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_430(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableModuleUtil.calcString_251(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_460(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_412(long l, long l2) {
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
            case 0 -> 13;
            case 1 -> 33;
            case 2 -> 44;
            case 3 -> 53;
            case 4 -> 21;
            case 5 -> 18;
            case 6 -> 63;
            case 7 -> 25;
            case 8 -> 36;
            case 9 -> 62;
            case 10 -> 37;
            case 11 -> 5;
            case 12 -> 1;
            case 13 -> 7;
            case 14 -> 32;
            case 15 -> 41;
            case 16 -> 58;
            case 17 -> 16;
            case 18 -> 3;
            case 19 -> 28;
            case 20 -> 22;
            case 21 -> 10;
            case 22 -> 17;
            case 23 -> 46;
            case 24 -> 39;
            case 25 -> 40;
            case 26 -> 31;
            case 27 -> 9;
            case 28 -> 12;
            case 29 -> 29;
            case 30 -> 61;
            case 31 -> 45;
            case 32 -> 0;
            case 33 -> 23;
            case 34 -> 56;
            case 35 -> 47;
            case 36 -> 60;
            case 37 -> 27;
            case 38 -> 19;
            case 39 -> 49;
            case 40 -> 14;
            case 41 -> 11;
            case 42 -> 20;
            case 43 -> 48;
            case 44 -> 34;
            case 45 -> 54;
            case 46 -> 42;
            case 47 -> 43;
            case 48 -> 24;
            case 49 -> 15;
            case 50 -> 57;
            case 51 -> 30;
            case 52 -> 35;
            case 53 -> 51;
            case 54 -> 26;
            case 55 -> 2;
            case 56 -> 55;
            case 57 -> 4;
            case 58 -> 38;
            case 59 -> 8;
            case 60 -> 59;
            case 61 -> 50;
            case 62 -> 6;
            default -> 52;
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
        ToggleableModuleUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_388() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00117\u0016\u0018\u007f\u0013\r-\u0014De\u0007\u001d._Ua\u000f\u001b+\u0005\u0018d\u000b\u000e)_\u00dd";
        objectArray[1] = "\u0016\u000b(d\u0013'\n\u0011*8\t3\u001a\u0012a)\u000e \u001cW</\u0015&\u0010\u0017(d#=\u0016\u0015*+\u000f\u0001\u001c\r;#\u000f5";
        objectArray[2] = "hx\u0002M04tb\u0000\u0011* daK\u0000.(bd\u0011M#1n$\u0016\u001a15bgK%-/sy";
        objectArray[3] = "hP IpitJ\"\u0015j}dIi\u0004nubL3Icln\f5\u0002lxbPi\u0001mrs\f\u000e!mrsp\"\tfyuG5";
        objectArray[4] = "\u000b|\u0019}Qh\u0017f\u001b!K|\u0007eP0Lo\u0001 \r6Wi\r`\u0019}px\u0010z\u0017=D";
        objectArray[5] = "~DH\u00078$uKYHY*~@]\u0012";
        objectArray[6] = Boolean.TYPE;
        ToggleableModuleUtil.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "\u0015=\bf`\u001d\u001e2\u0019)\u001d\u0005\r5\u0010`";
        objectArray[8] = Void.TYPE;
        ToggleableModuleUtil.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = Double.TYPE;
        ToggleableModuleUtil.listOfString_2[9] = "java/lang/Double";
        objectArray[10] = "\u001b$qq\u0017M\u0007>s-\rY\u0017=8<\tQ\u00118bq\u0004H\u001dxe:\u0011L\u001d8qq&W\u00189d\f\u0000L\u0000?x8";
        objectArray[11] = Integer.TYPE;
        ToggleableModuleUtil.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = "\u001e5N6)F\u0002/Lj3R\u0012,\u0007{7Z\u0014)]62^\u0001+\u0007\u0227";
        objectArray[13] = Long.TYPE;
        ToggleableModuleUtil.listOfString_2[13] = "java/lang/Long";
        objectArray[14] = "sQ\u0017u\u0013:x^\u0006:p7mX";
        objectArray[15] = Float.TYPE;
        ToggleableModuleUtil.listOfString_2[15] = "java/lang/Float";
        objectArray[16] = "\u0003\u0012&l4\u000f\b\u001d7#X\f\u0006\u001f5lt";
        objectArray[17] = "N\u001av\u000e2DN\u001aaR>KTQaL>^S 1\u0013m";
        objectArray[18] = "bK<\r#H~Q>Q9\\nRu@>Oh\u0017(F%IdW<\r\u001fH`[>Q\u0002XyM2M6";
        objectArray[19] = "hBNyL\u0006tXL%V\u0012d[\u00074R\u001ab^]y_\u0003n\u001e\\#W\u001ft\u001eF5T\u0016dDZym\u0010u_E;\\\u0012u";
        objectArray[20] = "S\u000e@^\u000fHX\u0001Q\u0011r]J\u001bSR";
        objectArray[21] = "\u001cg%\u0007r\u001d\u001cg2[~\u0012\u0006,2E~\u0007\u0001]`\u001c.";
        objectArray[22] = "\u001db\u0011x\u0013\"\u0001x\u0013$\t6\u0011{X5\r>\u0017~\u0002x\b:\u0002|X\u027f";
        objectArray[23] = "\u0014gR\u000f\u0017\u0014\u001b~P@}\u0005\u001doI\u000fU&\u0011tI\u000fM";
        objectArray[24] = "Xi\u0015b\u001bTSf\u0004-sT]i\u0017";
        objectArray[25] = "%z1(\u0003\u00199`3t\u0019\r)cxe\u001d\u0005/f\"(\u0010\u001c#&3p\u0014\u0002>{xt\u0014\u0002.m$(4\u001a/f\"T\u0014\u0002.m$45";
        objectArray[26] = "&p\u0002\u0016/\u0018:j\u0000J5\f*iK[1\u0004,l\u0011\u0016<\u001d ,7M.\u0005,p-Y>\u0006\bR,";
        objectArray[27] = "8\u0002d\u0007a($\u0018f[{<4\u001b-J\u007f42\u001ew\u0007r->^qL}92\u0002-ma< =lMv";
        objectArray[28] = ">(|9Tr>(keX}$ck{Xh#\u0012;&\t";
        objectArray[29] = "s\nE\u0001\u000fSs\nR]\u0003\\iARC\u0003In0\u0006\u001bT";
        objectArray[30] = "zoZwZqzoM+V~`$M5VkgU\u0018j\u0003";
        objectArray[31] = "scYLWdoy[\u0010Mp\u007fz\u0010\u0001Ixy\u007fJLDau?X\u0007Deic[LH~xdR\u0007\u000b\\suK\u000e@";
        objectArray[32] = "\u000eCH$Y\u001a\u0012YJxC\u000e\u0002Z\u0001iD\u001d\u0004\u001fAe_\u0006\u0007XLk_\u0006\u000e_\u0001DD\u001b\bWFiJ\u001b\b^A^R\u001f\u0004";
        objectArray[33] = ".o5?Ve2u7cLq\"v|rHy$s&?E`(3\u0015}Kr q!";
        objectArray[34] = "{Wy[F?gM{\u0007\\+wN0\u0016X#qKj[U:}\u000bx\u0010U>aW{[Y%pPr\u0010\u001a\u0007{Ak\u0019Q\tuQ{\u0012[8m";
        objectArray[35] = "U`$a4C|Y8{6\u001ffM(x}\u000ea^.= \bzX\"}4C]I?g:\u0003i\u0017";
        objectArray[36] = "#.%y\u0004K>;}[EF&=";
        objectArray[37] = "X\u00132M\u007f5q*.W}ik>>T6xl-8\u0011k~w+4Q\u007f5P:)Kqudd";
        objectArray[38] = "q=\u001ec\u0018+w-\u0006\u001b\u0261Q.)\u001axG +-Le";
        objectArray[39] = "*%q`\u0016^m%w{.L}%A}D~|5faHJjIbz\\O!.&`KK\u0011w z\u0013T!\"#k\u0011%";
        objectArray[40] = ":O\u0006-,6{\u0006\u0002)UinC}29HdYA\u00158`oRG\"/\u00069\u0003[22|8[\u0001%U";
        objectArray[41] = "Ns\tdfU\ts\u000f\u007f^A\u0018c<m:S\u0018\u001fYz>L\u001e`\u0019aaMu";
        objectArray[42] = "\u0013`\u0017Ta\u0018\b2EAP\u0013\u0010oNB\u0007DN8\u0016.3\u0013N:\u001a_:L\r>";
        objectArray[43] = "TrAVQ$RbY.\u00ce^\u000evQ\\\b8\f}A\u00134cXqHGQ<QeK.\ndH1Z\u001e_gY3+";
        objectArray[44] = "\u001c\u0004Ty\u00115\u001d\\\u000env KDix\f.@Wme\u001a3F8\u000fn\u000b,O]Pg\u001f/&\u0006W~\r\"XYK\u007f\nO";
        objectArray[45] = "T@7\u0000H9\u0015@,\u001c-&\u0006\u0002\u0017\u0017I4\u0006$\u00064-v\u0019\u000f,E@5\u0010\u0013w~";
        objectArray[46] = "d0\u0015(Tr$/\u00198%e94!-^v\t0\t-YgTy\u001dzHp3w\u0004{E\n";
        objectArray[47] = "G)j,\u001d9Rqw/b9Ot\r\"\u0019.Dcd*\u001c7\u0016\u0012d0\u00106_{l5\td.{v9\b-Gss Z\\";
        objectArray[48] = "\u001d11hii\u001b!)\u0010\u054e\u0013Dq%nic\u0005q>r";
        objectArray[49] = "V\f\\7=/\u0001\f^.\r7[\u000f\\8d;b\u0001\\(`]\u0000\u0012B'1;\u0002\u0019Rh\r";
        objectArray[50] = "\u0016a~KQ?V~r[ \u042c&)vWL6^ii[\\";
        objectArray[51] = "\u0017\n#L\u0012$\u0016Ry[u4@Y$Wu5\u0016I<\u000b\u00107]P+1KdW\u000b4\u0001\u001egF\tE";
        objectArray[52] = "\u0019\u0018^\u001e\u0006]\u001f\bFf\u03a5'\u0014\u001dR\u0018\u0012C\u0012\u0007_\u001b";
        objectArray[53] = "O]7-:B[\u00168pKBFHg07UQ|k77YMH}K3BYM6,wXNI\u0006uqB\u0016V6 rS\u0014'";
        objectArray[54] = "YF?Q? _V')\u040eZ\u0003B/[f<\u0001I?\u0014";
        objectArray[55] = "wg#S\"\u0018l5qF\u0013\u0018xy~N\u007f*,8\"\u0013\u0013Ao\u007fl\u0015uCdo#)";
        objectArray[56] = "0t\u000fqh.1,Uf\u000f8p!\u0016Ws.k.\u0006\f2>w+\u0000im7c(i2j.q%\u0017mv/vHWiu/g6\but(\nw\u001b}jog4\u0012a1T4-\u0013wb*k1\u0012p\u000f";
        objectArray[57] = "xSdp)K-Th&Ro[w\u001e\u001e7D W\"{bC,\u0001";
        objectArray[58] = "\u0018\u001arLBy\u0004\u00189N-?tHi_Nz\u0011\u0017`KM\u0013I\u001f~ADv\u0016\u0016jB-";
        objectArray[59] = "i$;\u0014ZOvy'\u0017bmNS\u0000+\u0005\u0018i%dB\u001aEu&";
        objectArray[60] = ">m_A\u001878:\r\u001egu7c\u001f\u0013 e^n\u0019\f\rz7f\u001c\u0015_\u000b>m_A\u001878:\r\u001eg";
        objectArray[61] = "v:#6Esp*;N\u0358\t).'-\u001ax,*q0";
        objectArray[62] = "P\u0019b%o RVx'\u0003/A\u001da*e8`\u0006~*F%X\u0003z<\u0003uDYv=d{]X{G";
        objectArray[63] = "\u001dd;\u0007,\f\u001bt#\u007f v\u0015%2\r5G\u0015`3BI\u0018Dy#\u0003x\u0018\u0001xl\u007f";
        objectArray[64] = "*};\u0005\u0014Qvtf\t}a\rN_:}Y?7q\u001e\u0012\u00056j}";
        objectArray[65] = ",8JzU{{8Hcew/8Su\"gF`Tb\u00175 b_rX\t,8JzU{{8Hce";
        objectArray[66] = "\u0005\u0014\u001f~z\u0004UMXy\u0018\u0007k@Hn{\u000f\u000e\u001fAzxf";
        objectArray[67] = "_Iq*u2G\u000b63\u0014(V\u000bi2x\u001a\u0007J6o%M\u0006\u001dt6}(Y\u0014`5\u0014s\u0001\r4$$&\u0002\u001c6U";
        objectArray[68] = "\u0010B=\u0007xK\u0019\u001d~\u0003HT\u0012AfS\u001f\u0001B\u0010>?,\u0004\u000bSc@4FLJ";
        objectArray[69] = "\u000e:\u0019/\u00056\u001aq\u0016rt7\u0007&D\u000f\u00130\u000b.I\"\u001d0\u000b'NI\u0011&W.S,D![x(t\u001e1\t)M+\u0017%\n@\u0017;\u0005)Q-T2\u0019rj~\u00123I=Z+\u0011\"KL";
        objectArray[70] = "]\u000e}Ez\u0015[\u001ee=\u00e6oTIwBb\u0003JN'E";
        objectArray[71] = "\u0017B>a\u0010\u0014BE27k.;rEN->rMi2\u0005\n\u0017\u0018n>S";
        objectArray[72] = "~\u0001T2(DxV\u0006mW\u0016z\f\u0000q\t\u0011z\u0016\u0004\r>\u0003l\u0001\u0018d6\u0006uSi";
        objectArray[73] = "\u001eD$Om\u0004\u0019\u0010+OV\b\u0013t8Sk\u0017I\u0011#\u00019\u0002";
        objectArray[74] = "\u000e\u001eM\u001bK&\u000fF\u0017\f,1RN+X\u0016&\tS\u001b\r\u00157\u000b\"";
        objectArray[75] = ":z~l#\r\"|g8\u001e\u001c7lW'w\u000b:qs&\u001e\u0018aoag{\u001a*vv]";
        objectArray[76] = "\u0016t46>\u0002\bsd1C\u0000\u001e71 ?nG(.2.\u0010\u00184/5CS\u001307 &\f\u001a$4I";
        objectArray[77] = "f7n\u000e5Zd|w\u0019\u000fZ`pq\u0010ch05-M6?2~`\u00124Rqw|I\u000f";
        objectArray[78] = "\u000b!3-\n\u0004\u0014q27xS\r'~<x\u0004\u001az`>HES~dG";
        objectArray[79] = "9\u0016\f\u0007dbj\u0017\u0019\u0007\u0015-[\u0015\u0002\u0010vh>J\u000b\u0004u\u0001fB\u0015\u000e|d9K\u0001\r\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[80] = "\u001bh\u0002\u001dkN\u001dx\u001ae\u01484D|\u0006\u00064EAxP\u001b";
    }

    private static Class calcClass_345(long l, long l2) {
        Class<?> clazz = null;
        int n = ToggleableModuleUtil.calcInt_412(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ToggleableModuleUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1035(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1036(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1037(long l, long l2) {
        int n = ToggleableModuleUtil.calcInt_412(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableModuleUtil.calcClass_345(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableModuleUtil.calcClass_345(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableModuleUtil.calcField_1035(clazz3, string2, clazz2)) != null) {
                    ToggleableModuleUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableModuleUtil.calcField_1036(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableModuleUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableModuleUtil.calcClass_345(393508607467376L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1035(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1036(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1037(long l, long l2) {
        int n = ToggleableModuleUtil.calcInt_412(l, l2);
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
                clazz3 = ToggleableModuleUtil.calcClass_345(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableModuleUtil.calcClass_345(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableModuleUtil.calcMethod_1035(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableModuleUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableModuleUtil.calcClass_345(393508607467376L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableModuleUtil.calcMethod_1036(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableModuleUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableModuleUtil.calcClass_345(393508607467376L, 0L);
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

    private static MethodHandle calcMethodHandle_345(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00db' || c == '\u00f3' || c == 'b' || c == '\u00f4') {
                field = ToggleableModuleUtil.calcField_1037(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ToggleableModuleUtil.calcMethod_1037(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_431(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ToggleableModuleUtil.calcMethodHandle_345(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_461(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil.class, "calcObject_430", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil.class, "calcObject_431", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

