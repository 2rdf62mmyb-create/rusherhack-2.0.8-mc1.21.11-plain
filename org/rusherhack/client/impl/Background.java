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
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.client.impl.CipherUtil21;
import org.rusherhack.client.impl.ColorSettingUtil;
import org.rusherhack.client.impl.ItemUtilsUtil;
import org.rusherhack.client.impl.ModuleCommandUtil2;
import org.rusherhack.client.impl.MouseButtonEventUtil;
import org.rusherhack.client.impl.MouseButtonEventUtil2;
import org.rusherhack.client.impl.NumberSettingUtil2;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Background
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final ItemUtilsUtil itemUtilsUtil;
    private final BooleanSetting booleanSetting_5;
    private final NullSetting nullSetting;
    private final NumberSettingUtil2 numberSettingUtil2;
    private final BooleanSetting booleanSetting_6;
    private final ColorSettingUtil colorSettingUtil;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ModuleCommand getModuleCommand() {
        Background background = this;
        return new ModuleCommandUtil2(background, background);
    }

    @Subscribe(priority=1000)
    private void setEventRender2D(EventRender2D eventRender2D) {
        block18: {
            int n;
            Background background;
            IRenderer2D iRenderer2D;
            block19: {
                Setting[] settingArray;
                block17: {
                    block13: {
                        block14: {
                            Background background2;
                            block15: {
                                block16: {
                                    block11: {
                                        block12: {
                                            long l = longValue ^ 0x2420130090CFL;
                                            settingArray = SettingUtil.getSettingArray_22();
                                            background = iRenderer2D;
                                            Minecraft class_3102 = Globals.Minecraft;
                                            if (class_3102.level == null) {
                                                return;
                                            }
                                            iRenderer2D = RusherHackAPI.getRenderer2D();
                                            n = ((Boolean)background.colorSettingUtil.getValue()).booleanValue();
                                            if (settingArray == null) break block11;
                                            if (n == 0) break block12;
                                            n = background.calcBool_52(Globals.Minecraft.screen);
                                            if (settingArray == null) break block11;
                                            if (n != 0) {
                                                background.colorSettingUtil.method(3 ^ 3, 3 >> 2, eventRender2D.getRenderContext(), iRenderer2D);
                                            }
                                        }
                                        n = ((Boolean)background.numberSettingUtil2.getValue()).booleanValue();
                                    }
                                    if (settingArray == null) break block13;
                                    if (n == 0) break block14;
                                    background2 = background;
                                    if (settingArray == null) break block15;
                                    if (((Boolean)background2.booleanSetting_1.getValue()).booleanValue()) break block16;
                                    n = background.calcBool_52(Globals.Minecraft.screen) ? 1 : 0;
                                    if (settingArray == null) break block13;
                                    if (n == 0) break block14;
                                }
                                background2 = background;
                            }
                            background2.numberSettingUtil2.method(3 ^ 3, 3 >> 2, eventRender2D.getRenderContext(), iRenderer2D);
                        }
                        n = ((Boolean)background.itemUtilsUtil.getValue()).booleanValue();
                    }
                    if (settingArray == null) break block17;
                    if (n == 0) break block18;
                    n = background.calcBool_52(Globals.Minecraft.screen);
                }
                if (settingArray == null) break block19;
                if (n == 0) break block18;
                Globals.Minecraft.method_22683();
                n = (int)InputUtils.getMouseX();
            }
            int n2 = n;
            int n3 = (int)InputUtils.getMouseY();
            background.itemUtilsUtil.method(n2, n3, eventRender2D.getRenderContext(), iRenderer2D);
        }
    }

    @Subscribe(stage=Stage.ON)
    private void setEventRenderScreen(EventRenderScreen object) {
        block15: {
            ItemUtilsUtil itemUtilsUtil;
            RenderContext renderContext;
            IRenderer2D iRenderer2D;
            block14: {
                boolean bl;
                block13: {
                    Setting[] settingArray;
                    block12: {
                        block10: {
                            boolean bl2;
                            block11: {
                                Minecraft class_3102;
                                block9: {
                                    long l = longValue ^ 0x57DDA093EBAAL;
                                    settingArray = SettingUtil.getSettingArray_22();
                                    Background background = object2;
                                    Object object2 = object;
                                    object = background;
                                    class_3102 = Globals.Minecraft;
                                    if (settingArray == null) break block9;
                                    Minecraft MonsterRoomFeature = class_3102;
                                    if (MonsterRoomFeature.level != null) break block10;
                                    class_3102 = Globals.Minecraft;
                                }
                                if (class_3102.screen == null) break block10;
                                bl2 = super.calcBool_52(((EventRenderScreen)object2).getScreen());
                                if (settingArray == null) break block11;
                                if (!bl2) break block10;
                                bl2 = Globals.Minecraft.screen.equals(((EventRenderScreen)object2).getScreen());
                            }
                            if (bl2) break block12;
                        }
                        return;
                    }
                    iRenderer2D = RusherHackAPI.getRenderer2D();
                    renderContext = new RenderContext(((EventRenderScreen)object2).getGraphics(), ((EventRenderScreen)object2).getPartialTick());
                    bl = (Boolean)((Background)object).colorSettingUtil.getValue();
                    if (settingArray != null) {
                        if (bl) {
                            ((Background)object).colorSettingUtil.method(2 & 5, 5 >> 3, renderContext, iRenderer2D);
                        }
                        bl = (Boolean)((Background)object).numberSettingUtil2.getValue();
                    }
                    if (settingArray == null) break block13;
                    if (bl) {
                        ((Background)object).numberSettingUtil2.method(3 >> 2, 3 & 4, renderContext, iRenderer2D);
                    }
                    itemUtilsUtil = ((Background)object).itemUtilsUtil;
                    if (settingArray == null) break block14;
                    bl = (Boolean)itemUtilsUtil.getValue();
                }
                if (!bl) break block15;
                itemUtilsUtil = ((Background)object).itemUtilsUtil;
            }
            itemUtilsUtil.method(((EventRenderScreen)object2).getMouseX(), ((EventRenderScreen)object2).getMouseY(), renderContext, iRenderer2D);
        }
    }

    public Background() {
        long l = longValue ^ 0x1821831F7FB9L;
        Background background = this;
        long cfr_ignored_0 = 0x247F7ECCEBD4BEF5L ^ l;
        long cfr_ignored_1 = 0x44AA8A92697C792AL ^ l;
        super("Background", "Cool additions to the background of GUIs", ModuleCategory.CLIENT);
        Background background2 = this;
        background.itemUtilsUtil = new ItemUtilsUtil();
        Background background3 = this;
        background2.numberSettingUtil2 = new NumberSettingUtil2();
        Background background4 = this;
        long cfr_ignored_2 = 0x30F6479A38DD296FL ^ l;
        background.booleanSetting_1 = new BooleanSetting("AlwaysOn", (3 ^ 3) != 0);
        Background background5 = this;
        background.colorSettingUtil = new ColorSettingUtil();
        Background background6 = this;
        long cfr_ignored_3 = 0x4F758BB3625208F5L ^ l;
        background.nullSetting = new NullSetting("Visibility");
        Background background7 = this;
        long cfr_ignored_4 = 0x47DC7E5F597FC6B3L ^ l;
        background.booleanSetting_2 = new BooleanSetting("ClickGui", 5 >> 2);
        Background background8 = this;
        long cfr_ignored_5 = 0x4B45BC0304BE0591L ^ l;
        background.booleanSetting_3 = new BooleanSetting("HudEditor", 3 >> 1);
        Background background9 = this;
        long cfr_ignored_6 = 0x632B6F0000656489L ^ l;
        background.booleanSetting_6 = new BooleanSetting("Windows", (4 ^ 5) != 0);
        Background background10 = this;
        long cfr_ignored_7 = 0x5F9BE7E9B9A0A5CAL ^ l;
        background.booleanSetting = new BooleanSetting("Chat", (4 ^ 5) != 0);
        Background background11 = this;
        long cfr_ignored_8 = 0x5898B580A9FB280DL ^ l;
        background.booleanSetting_5 = new BooleanSetting("MainMenu", 3 >> 1);
        Background background12 = this;
        long cfr_ignored_9 = 0x518A3AE718339CB8L ^ l;
        background.booleanSetting_4 = new BooleanSetting("Others", (4 ^ 5) != 0);
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[5 >> 3] = this.booleanSetting_1;
        background.numberSettingUtil2.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[(int)longValue_1];
        settingArray2[3 ^ 3] = this.booleanSetting_2;
        settingArray2[2 ^ 3] = this.booleanSetting_3;
        settingArray2[2] = this.booleanSetting_6;
        settingArray2[3] = this.booleanSetting;
        settingArray2[4] = this.booleanSetting_5;
        settingArray2[5] = this.booleanSetting_4;
        this.nullSetting.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[4];
        settingArray3[3 ^ 3] = this.itemUtilsUtil;
        settingArray3[5 >> 2] = this.numberSettingUtil2;
        settingArray3[2] = this.colorSettingUtil;
        settingArray3[3] = this.nullSetting;
        this.registerSettings(settingArray3);
    }

    private boolean calcBool_52(Screen object) {
        long l = longValue ^ 0x577D83138FBBL;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        Background background = background2;
        Background background2 = object;
        object = background;
        Background background3 = background2;
        if (settingArray != null) {
            if (background3 == null) {
                return (2 & 5) != 0;
            }
            background3 = background2;
        }
        boolean bl = background3 instanceof MouseButtonEventUtil2;
        if (settingArray != null) {
            if (bl) {
                return (Boolean)object.booleanSetting_2.getValue();
            }
            bl = background2 instanceof MouseButtonEventUtil;
        }
        if (settingArray != null) {
            if (bl) {
                return (Boolean)object.booleanSetting_3.getValue();
            }
            bl = background2 instanceof CipherUtil21;
        }
        if (settingArray != null) {
            if (bl) {
                return (Boolean)object.booleanSetting_6.getValue();
            }
            bl = background2 instanceof ChatScreen;
        }
        if (settingArray != null) {
            if (bl) {
                return (Boolean)object.booleanSetting.getValue();
            }
            bl = background2 instanceof TitleScreen;
        }
        if (settingArray != null) {
            if (bl) {
                return (Boolean)object.booleanSetting_5.getValue();
            }
            bl = (Boolean)object.booleanSetting_4.getValue();
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    Background.longValue = VectorUtil.calcUtil3_2(2474600233524926064L, -2458248083070873655L, MethodHandles.lookup().lookupClass()).calcLong_10(38034280132356L);
                    Background.listOfObject = new Object[76];
                    Background.listOfString_2 = new String[76];
                    Background.doVoid_490();
                    Background.map = new HashMap<K, V>(13);
                    var5 = Background.longValue ^ 138265902121347L;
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
                    var14_3 = new String[10];
                    var12_4 = 0;
                    var11_5 = "\u00cd\u0016>\u008b~Sj\u00dd\u001d\u00dfGuh\u00b3\u00da\u0083\u00c8*!\u00bc\u009a\u00ea\u0001\u0000F\r\u0087i\u009d\u00e1p7i\u0083t\u009c\u00c3\u00ff\u00ea\u009ay\u00afV\u00eaY\u00ee\u00b4\u00a7\\\u008cG\u00d7\u00db\u009f\u00abx\u00b7\u00ec\u00ad6\u00be`\u00ecYb\u001d\u00a8$\u0011\u00c4\u00bfK\u0010\u00f5\u00aal\u00ef$\u00cf\u00bcl\u00a9\u00cb\u0083\r{\u0010\u00df\f\u0018d\u00f3\u00c6\u0083\u00a6\u0080\u0097\b\u0083\u008cD4\u00f5\u00a78\u0080\u0010\u00b5b\u00e2CC\u00f8\u00b8\u0018V\u00d0=\u0002\u00d1\rx\u00caW\u0085\u00e9s\u00e1B\u0017G\u00ba\u00f3uf~\u009f\u008az ?\u007f\u000f\u00de\u00e8N\u00be\u001d\u001d\u0012rX\u0016\u0014[9\t\u0084^\u00ba\u0011<BP\u00ba\u00922+\u00cc\u00d7F\u009c\u0010)g\u001c\u00af\u00f1H\u00a0C\u00e4\u008e\f\u00a0h)<g 7\u00a9\u008e\u00a7\u00d5\u0090\u00d4\u0013\u0094\u0000\u00bdw\u00b85\u00d2\u000e\u00d5\u0094\u008d\u00b0\u0098\u00aa\u00ea\\\u00d3\u00c7jZ\u00e87\u007fj\u0018l\u00bd\u00cb\u008e\b\u00fd\u0084G+\u0015\u00ae\u0086\u00ba+\u0080\u00bc\u0010c\u00ed\u00f3S\u00a7Yn";
                    var13_6 = "\u00cd\u0016>\u008b~Sj\u00dd\u001d\u00dfGuh\u00b3\u00da\u0083\u00c8*!\u00bc\u009a\u00ea\u0001\u0000F\r\u0087i\u009d\u00e1p7i\u0083t\u009c\u00c3\u00ff\u00ea\u009ay\u00afV\u00eaY\u00ee\u00b4\u00a7\\\u008cG\u00d7\u00db\u009f\u00abx\u00b7\u00ec\u00ad6\u00be`\u00ecYb\u001d\u00a8$\u0011\u00c4\u00bfK\u0010\u00f5\u00aal\u00ef$\u00cf\u00bcl\u00a9\u00cb\u0083\r{\u0010\u00df\f\u0018d\u00f3\u00c6\u0083\u00a6\u0080\u0097\b\u0083\u008cD4\u00f5\u00a78\u0080\u0010\u00b5b\u00e2CC\u00f8\u00b8\u0018V\u00d0=\u0002\u00d1\rx\u00caW\u0085\u00e9s\u00e1B\u0017G\u00ba\u00f3uf~\u009f\u008az ?\u007f\u000f\u00de\u00e8N\u00be\u001d\u001d\u0012rX\u0016\u0014[9\t\u0084^\u00ba\u0011<BP\u00ba\u00922+\u00cc\u00d7F\u009c\u0010)g\u001c\u00af\u00f1H\u00a0C\u00e4\u008e\f\u00a0h)<g 7\u00a9\u008e\u00a7\u00d5\u0090\u00d4\u0013\u0094\u0000\u00bdw\u00b85\u00d2\u000e\u00d5\u0094\u008d\u00b0\u0098\u00aa\u00ea\\\u00d3\u00c7jZ\u00e87\u007fj\u0018l\u00bd\u00cb\u008e\b\u00fd\u0084G+\u0015\u00ae\u0086\u00ba+\u0080\u00bc\u0010c\u00ed\u00f3S\u00a7Yn".length();
                    var10_7 = 72;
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
                        var14_3[var12_4++] = Background.calcString_361(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "-9p\r\u008fC\u00daMY\u0096\u0089\u00a7\u00de&\u00fb\u008f ^\u00ca\u0088\u00a4\u00c7\u00ad\u009e\u00ec\u00dc\u008f\u001cS\u00a2\u0097H\u00b1/d\u00cb\u0085\u0086N\u00c0\u0005\u00aa\u0082\u00ea\u0012\u00b6\u00cdb5";
                        var13_6 = "-9p\r\u008fC\u00daMY\u0096\u0089\u00a7\u00de&\u00fb\u008f ^\u00ca\u0088\u00a4\u00c7\u00ad\u009e\u00ec\u00dc\u008f\u001cS\u00a2\u0097H\u00b1/d\u00cb\u0085\u0086N\u00c0\u0005\u00aa\u0082\u00ea\u0012\u00b6\u00cdb5".length();
                        var10_7 = 16;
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
                        var14_3[var12_4++] = Background.calcString_361(var15_9).intern();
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
            Background.listOfString = var14_3;
            Background.listOfString_1 = new String[10];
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
        var2_12 = -7765761824110812398L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        Background.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        Background.listOfString[1] = "\u0099\u00df6B\u00c3\t3V";
        Background.listOfString[8] = "\u00c5K\u00f4*^8\u0081v";
        Background.listOfString_2[5] = "java/lang/Void";
        Background.listOfString_2[8] = "java/lang/Boolean";
        Background.listOfString_2[22] = "java/lang/Float";
        Background.listOfString_2[24] = "java/lang/Integer";
        Background.listOfString_2[34] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_231(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_361(byte[] byArray) {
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

    private static String calcString_362(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xF1D;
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
            Background.listOfString_1[n2] = Background.calcString_361(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_557(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Background.calcString_362(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_620(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_558(long l, long l2) {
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
            case 1 -> 21;
            case 2 -> 48;
            case 3 -> 8;
            case 4 -> 3;
            case 5 -> 15;
            case 6 -> 59;
            case 7 -> 25;
            case 8 -> 32;
            case 9 -> 57;
            case 10 -> 4;
            case 11 -> 44;
            case 12 -> 27;
            case 13 -> 60;
            case 14 -> 16;
            case 15 -> 47;
            case 16 -> 6;
            case 17 -> 29;
            case 18 -> 26;
            case 19 -> 24;
            case 20 -> 31;
            case 21 -> 42;
            case 22 -> 18;
            case 23 -> 28;
            case 24 -> 36;
            case 25 -> 13;
            case 26 -> 2;
            case 27 -> 49;
            case 28 -> 46;
            case 29 -> 33;
            case 30 -> 17;
            case 31 -> 40;
            case 32 -> 63;
            case 33 -> 56;
            case 34 -> 19;
            case 35 -> 10;
            case 36 -> 30;
            case 37 -> 12;
            case 38 -> 53;
            case 39 -> 0;
            case 40 -> 51;
            case 41 -> 14;
            case 42 -> 23;
            case 43 -> 9;
            case 44 -> 11;
            case 45 -> 55;
            case 46 -> 54;
            case 47 -> 61;
            case 48 -> 52;
            case 49 -> 62;
            case 50 -> 50;
            case 51 -> 45;
            case 52 -> 5;
            case 53 -> 7;
            case 54 -> 58;
            case 55 -> 38;
            case 56 -> 43;
            case 57 -> 39;
            case 58 -> 35;
            case 59 -> 41;
            case 60 -> 22;
            case 61 -> 34;
            case 62 -> 20;
            default -> 37;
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
        Background.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_490() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Bn7()6^t5t3\"Nw~e7*Hr$(:3D26c:7Xn5(6,Ii<cu\u000eBx%j>\u0000Lh5a41T";
        objectArray[1] = "\u001f\u0005T~K\u001f\u0003\u001fV\"Q\u000b\u0013\u001c\u001d3U\u0003\u0015\u0019G~P\u0007\u0000\u001b\u001d\u013e";
        objectArray[2] = "\u0004}%/Kn\u0018g'sQz\bdlbVi\u000e!1dMo\u0002a%/{t\u0004c'`WH\u000e{6hW|";
        objectArray[3] = "n>\u001d\u001c#:r$\u001f@9.b'TQ>=db\tW%;h\"\u001d\u001c\u0002*u8\u0013\\6";
        objectArray[4] = "h]/U]\u0012Ad3O_N[p#L\u0014_\\c%\tIYGe)I]\u0012`t4SSRT*";
        objectArray[5] = Void.TYPE;
        Background.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "\u007fu8t-oco:(7{slq93sui+t6w`kq\u044a";
        objectArray[7] = "GH\u000et:\u0003LG\u001f;V\u0000BE\u001dtz";
        objectArray[8] = Boolean.TYPE;
        Background.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "0Ca\u001cF\b,Yc@\\\u001c<Z(QX\u0014:_r\u001cU\r6\u001fs[\u001a\n6_b]CS\bXhV[\n\tXcE|\u001c1UjWF?>Bc";
        objectArray[10] = "dUrh|ioZc'\u0001q|]jn";
        objectArray[11] = "\u0004+=\u0003J\u001d\u00181?_P\t\b2tNT\u0001\u000e7.\u0003Q\u0005\u001b5t\u00e7";
        objectArray[12] = "E }B\u0017yY:\u007f\u001e\rmI94\u000f\teO<nB\faZ>4\u03f4";
        objectArray[13] = " 4Q\u0000T\u001a<.S\\N\u000e,-\u0018MJ\u0006*(B\u0000G\u001f&hPKG\u001b:4S\u0000K\u0000+3ZK\b\" \"CBC";
        objectArray[14] = "9Z7*\u000fc\u0010c+0\r?\nw;3F.\rd=v\u001b(\u0016b16\u000fc1s,,\u0001#\u0005-";
        objectArray[15] = "c[\tD@A\u007fA\u000b\u0018ZUoB@\t]Fi\u0007\u001d\u000fF@eG\tD|A`E=\u000fF@eG\t";
        objectArray[16] = "?{$\u0003fZ#a&_|N3bmNxF5g7\u0003u_9'6D:j<l.Hz[\u0012h0H";
        objectArray[17] = "+\u0013R12? \u001cC~S1+\u0017G$";
        objectArray[18] = "u5@\u0003$Vi/B_>By,\tN:J\u007f)S\u0003?Nj+\t\u0274";
        objectArray[19] = "\u000b%\u001e\u0006l\t\"\u001c\u0002\u001cnU8\b\u0012\u001f%D?\u001b\u0014ZxB$\u001d\u0018\u001al\t\u0003\f\u0005\u0000bI7R";
        objectArray[20] = "\u000b\u007f,dUC\u000b\u007f;8YL\u00114;&YY\u0016Ei\u007f\t";
        objectArray[21] = "W\u000eR#{jK\u0014P\u007fa~[\u0017\u001bnev]\u0012A#hoQRP{lqL\u000f\u001b\u007flq\\\u0019G#Li]\u0012A_lq\\\u0019G^jm]\u0019[";
        objectArray[22] = Float.TYPE;
        Background.listOfString_2[22] = "java/lang/Float";
        objectArray[23] = "mal[Kpma{\u0007G\u007fw*{\u0019Gjp[,F\u0011";
        objectArray[24] = Integer.TYPE;
        Background.listOfString_2[24] = "java/lang/Integer";
        objectArray[25] = "3qT4p5/kVhj!?h\u001dyn)9mG4c05-A\u007fl$9q\u001dHg.8fAYm.(fKn";
        objectArray[26] = "\u0010A&::D\f[$f P\u001cXow$X\u001a]5:)A\u0016\u001d3q&U\u001aAo]\u001aT\u0011W$f-CMw";
        objectArray[27] = "Y %A6FY 2\u001d:ICk2\u0003:\\D\u001ab^k";
        objectArray[28] = "iM$f\u0015,iM3:\u0019#s\u00063$\u00196twf{@";
        objectArray[29] = "f\u001dF\u0010\r/z\u0007DL\u0017;j\u0004\u000f]\u00133l\u0001U\u0010\u001e*`AsK\f2l\u001di_\u001c1H?h";
        objectArray[30] = "Z\r\u001d(QWZ\r\nt]X@F\nj]MG7Z5\u000e";
        objectArray[31] = "\u0019S\u0011B`D\u0005I\u0013\u001ezP\u0015JX\u000f~X\u0013O\u0002BsA\u001f\u000f1\u0000}S\u0017M\u0005";
        objectArray[32] = "F&Ki=\u0006Z<I5'\u0012J?\u0002$#\u001aL:Xi.\u0003@zI1*\u001d]'\u00025*\u001dM1^i\n\u0005L:X\u0015*\u001dM1^u\u000b";
        objectArray[33] = "@7w#w\u0012\\-u\u007fm\u0006L.>ni\u000eJ+d#d\u0017Fkeyl\u000b\\kYcu\u0012[\u0010ddi\u0014";
        objectArray[34] = Double.TYPE;
        Background.listOfString_2[34] = "java/lang/Double";
        objectArray[35] = "\u001bolE=\u007f\u001bo{\u00191p\u0001${\u00071e\u0006U)[d'";
        objectArray[36] = "F\u0013#\u00106FZ\t!L,RJ\nj](ZL\u000f0\u0010%C@O\"[%G\\\u0013!\u0010'\\D\f%P \u001dd\u000e K(Vj\u000e)S%]M";
        objectArray[37] = "'2\u0001\u001a\u0012]38\u001d&\u0244!g+\u0010\u0016\u0017Y>+\u0005A";
        objectArray[38] = "q\u000e\t\u0006t\"r\u0006\u000fKD{'\u0006.\u0007.I&\u0016\t\u001b\"}0j\u0019G6{4Q\u000b\u00179)KQ\u000f\u001c>`7SH\b&\u0012";
        objectArray[39] = "\u001f3\u0006v&W\u001en\b9Y\u0003\u0017/,+?\u0000\u0017)=!?\u0010\u0017#\nF9\n\u000b.\u000799\\\u0005(v";
        objectArray[40] = "ID*KalWN{\u000b\u001f3J\u0002BRe F\u0017~g~7D~tCo<N\u0012~\u0005d>'";
        objectArray[41] = "s\u0001rJ%um\u000b#\n[*pG\u0019Q!(p]BU:+tW<\u0001 x\";";
        objectArray[42] = "\u0011if\u001f9\u0004\u0012a`R\t[FqD\nmIF\rp\u0018y\rP6}\u0003f\u0005+";
        objectArray[43] = "~\u000b\u000e\u0019\rJj\u0001\u0012%\u05416>\u0012\u001f\u0015\bNg\u0012\nB";
        objectArray[44] = "V0/1uaB:3\r\u04ae\u001d\u0016)>=peO)+j";
        objectArray[45] = "I6x*`G\u0012631\u0007\rwd1>xHG?336!I(><n\u0011\u0012*3r\u0007";
        objectArray[46] = "\u001eqtv4z\u000bhia\u000b\u029eu`$bbbNrtm0\u001d";
        objectArray[47] = "fT\u001cn<1}K\u001f:Q#nZdl,7nv!m)%~_Ju.<j&";
        objectArray[48] = "\bAy^|\u001d\u0014\bv\u0002G\n\u000b\u0015\u007f\u0002\u0010]TH$n$^\n@{P)\u000e\u0015D";
        objectArray[49] = "s1%d9\u001b%p$(\t\u000e)n-y`\u0002\u0010`-iddp5 ,g\u0016vo*n\t";
        objectArray[50] = "\"\u007fS::46uO\u0006\u0228HkwOjw(ad\u001ca";
        objectArray[51] = "B]j\u0018\u0006(\bS4Nol\u001e_6\u000e\u0013{\tk:\t\u0013w\u0015_,u\u0003+\u0001Y(N\u0011{\u000e\u000bWN\u0015p\tB+LRd\u00110";
        objectArray[52] = "z\u001bi\u001fXWfRfCc@yOoC4\u0017'\u001f6/\fOvKgQXU%\u001d";
        objectArray[53] = "0W\u000bY[[$]\u0017e\u0411'pN\u001aU^_)N\u000f\u0002";
        objectArray[54] = "\u001a\t\b;~\b\u000e\u0003\u0014\u0007\u00eet\n\u0015\u001fviI\u0018UKm";
        objectArray[55] = "H\u0005\u0014\u000e]2\u001e\u001d\u001aTg\u0388w\u0014\f\u0006\u001aqO\u001fJ\u000f\u0003\t\u0018\u0000\u001a\u0016\u001f1\u0013F\u0013\u000fgi\u0011\n\n\u001a\u0018iG\u0004\fk\u00064\u001d\u0001\fZ\u0019rJDwP\u001do\r\t\u000bRZ{\u0015{";
        objectArray[56] = "\u0012mgP1E\fg6\u0010O\u001a\u0011+\u0012G2\u000e\u0011\u0006WO4\u0018\u0001/oDr\u0011\u0018W";
        objectArray[57] = "j1jJoQq.i\u001e\u0002Cb?\u0012H\u007fWb\u0012WIzEr:<Q}\\fC";
        objectArray[58] = "\u0019m,:\u000f3\u0012?\"E$\r<B\u001a\u0019o-\u001f\u007f#%\u0015&Mq";
        objectArray[59] = "bo\tH\u0000@ve\u0015t\u01aa<\"v\u0018D\u0005D{v\r\u0013";
        objectArray[60] = "t\u0001\u0007\u0013\u0017z`\u000b\u001b/\u04aa\u0006b\u0006\u0017F\u0007x6\u001cD\u0010k81\u000eAA\u0019>k\u0004\u0003/";
        objectArray[61] = "\u007f)Vs\u001c}k#JO\u039c\u0001:&N)\u0005xw.L ";
        objectArray[62] = "\u0005`\u0001a#yS!\u0000-\u0013xQ<\u0010|Th8fQx+hJ`\u000bri\u0006\u0005`\u0001a#yS!\u0000-\u0013";
        objectArray[63] = "\u0003szVME\u0017yfjX9\u0017t8\u000e\u0000[\u001c~9T1T\u001b)`[S_\u0011(:j";
        objectArray[64] = "f\u0001wi8.l\u0012$b\t\u03cfV\u0000nht6n\u000b(amN9\u0014xxqv2Rqa\t.0\u001ehtv.f\u0010n\u0005hs<\u0015n4w5kP\u0015>s(,\u001di<4<4o";
        objectArray[65] = "|+P#@Eh!L\u001f\u05269}\"\u0013z_\u0007xrIq<";
        objectArray[66] = "R8\u0019\u0001\u0018s\t;\t\bfc\\+/\u001c\u0000`\\-\u0018\u000b\\@16H\u001b\u001cw\u0000)\u000eLY\f";
        objectArray[67] = "\f;\u0014\u001eQ'\u00181\b\"\u03fe[J#\tG\u0017`\u001c;\u0007\u001d";
        objectArray[68] = "\u0000\u0019,\u0002%~\u001e\u0013}B[!\u0003_S\b26\u000eBw\t[-\u001cAx\u001d+7\u0013N r";
        objectArray[69] = "r:m ^!l0<` ~q|\u00187]jqP]?[|axe4\u001dux\u0000";
        objectArray[70] = "B6\u0016orI^\u007f\u00193IUMs\u00148%g\u001a5Jor0GlE\",Q\u001e\u007f\u0004oI";
        objectArray[71] = "RU0kTMF_,W\u041d1\u0012L!gQIKL40";
        objectArray[72] = "a\u001b\n~!Lu\u0011\u0016B\u04810!\u0002\u001br$Hx\u0002\u000e%";
        objectArray[73] = "Y`:\u001f\u000bZ\u0001|:\u001fvNV\u0011#O\u0014\u001b\u0006h?\u0006\u001bG";
        objectArray[74] = "0r&>-vbi|%_fZ*5& #jq7+nJdf:$6z?d7j_";
        Object[] objectArray2 = objectArray;
        objectArray[75] = "y5lm>e4=nd[\u039dE3qf&d}87o?\u001c*'gv#$!ano[|#-wz$|u#q\u000b:!/&q:%gxc\n0!z?.v2fn'\\";
    }

    private static Class calcClass_431(long l, long l2) {
        Class<?> clazz = null;
        int n = Background.calcInt_558(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Background.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1293(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1294(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1295(long l, long l2) {
        int n = Background.calcInt_558(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Background.calcClass_431(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Background.calcClass_431(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Background.calcField_1293(clazz3, string2, clazz2)) != null) {
                    Background.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Background.calcField_1294(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Background.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Background.calcClass_431(1198740494192985L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1293(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1294(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1295(long l, long l2) {
        int n = Background.calcInt_558(l, l2);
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
                clazz3 = Background.calcClass_431(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Background.calcClass_431(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Background.calcMethod_1293(clazz, string, clazz2, n2, classArray2)) != null) {
                        Background.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Background.calcClass_431(1198740494192985L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Background.calcMethod_1294(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Background.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Background.calcClass_431(1198740494192985L, 0L);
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

    private static MethodHandle calcMethodHandle_431(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == '\u00e2' || c == '\u00cb' || c == '\u00ec') {
                field = Background.calcField_1295(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Background.calcMethod_1295(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_558(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Background.calcMethodHandle_431(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_621(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Background.class, "calcObject_557", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Background.class, "calcObject_558", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

