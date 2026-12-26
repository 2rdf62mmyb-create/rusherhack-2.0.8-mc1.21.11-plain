/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.options.controls.KeyBindsScreen;
import net.minecraft.client.gui.screens.GenericWaitingScreen;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.client.impl.ConfigurationManager;
import org.rusherhack.client.impl.NullSetting2;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.Windows;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class TitleScreenUtil
extends Module {
    public final StringSetting stringSetting;
    private final BooleanSetting booleanSetting;
    public final StringSetting stringSetting_1;
    public static TitleScreenUtil titleScreenUtil;
    public final StringSetting stringSetting_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe(stage=Stage.PRE)
    private void setEventKeybindPress(EventKeybindPress eventKeybindPress) {
        Setting[] settingArray;
        block12: {
            boolean bl;
            block24: {
                block23: {
                    block22: {
                        block21: {
                            block20: {
                                block19: {
                                    block18: {
                                        block17: {
                                            block16: {
                                                block14: {
                                                    block15: {
                                                        block13: {
                                                            block11: {
                                                                long l = longValue ^ 0x327AC32457DL;
                                                                settingArray = SettingUtil.getSettingArray_22();
                                                                Object2ObjectMap<IBindable, IKey> object2ObjectMap = object2ObjectMap;
                                                                bl = (Boolean)object2ObjectMap.booleanSetting.getValue();
                                                                if (settingArray != null) {
                                                                    if (!bl) {
                                                                        return;
                                                                    }
                                                                    bl = Globals.Minecraft.screen instanceof TitleScreen;
                                                                }
                                                                if (settingArray == null) break block11;
                                                                if (bl) break block12;
                                                                bl = Globals.Minecraft.screen instanceof OptionsScreen;
                                                            }
                                                            if (settingArray == null) break block13;
                                                            if (bl) break block12;
                                                            bl = Globals.Minecraft.screen instanceof OptionsSubScreen;
                                                        }
                                                        if (settingArray == null) break block14;
                                                        if (!bl) break block15;
                                                        bl = Globals.Minecraft.screen instanceof KeyBindsScreen;
                                                        if (settingArray == null) break block14;
                                                        if (!bl) break block12;
                                                    }
                                                    bl = Globals.Minecraft.screen instanceof PauseScreen;
                                                }
                                                if (settingArray == null) break block16;
                                                if (bl) break block12;
                                                bl = Globals.Minecraft.screen instanceof ProgressScreen;
                                            }
                                            if (settingArray == null) break block17;
                                            if (bl) break block12;
                                            bl = Globals.Minecraft.screen instanceof LevelLoadingScreen;
                                        }
                                        if (settingArray == null) break block18;
                                        if (bl) break block12;
                                        bl = Globals.Minecraft.screen instanceof GenericWaitingScreen;
                                    }
                                    if (settingArray == null) break block19;
                                    if (bl) break block12;
                                    bl = Globals.Minecraft.screen instanceof GenericMessageScreen;
                                }
                                if (settingArray == null) break block20;
                                if (bl) break block12;
                                bl = Globals.Minecraft.screen instanceof DisconnectedScreen;
                            }
                            if (settingArray == null) break block21;
                            if (bl) break block12;
                            bl = Globals.Minecraft.screen instanceof DeathScreen;
                        }
                        if (settingArray == null) break block22;
                        if (bl) break block12;
                        bl = Globals.Minecraft.screen instanceof ConnectScreen;
                    }
                    if (settingArray == null) break block23;
                    if (bl) break block12;
                    bl = Globals.Minecraft.screen instanceof SelectWorldScreen;
                }
                if (settingArray == null) break block24;
                if (bl) break block12;
                bl = Globals.Minecraft.screen instanceof JoinMultiplayerScreen;
            }
            if (!bl) {
                return;
            }
        }
        Object2ObjectMap<IBindable, IKey> object2ObjectMap = JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().getBindRegistry();
        boolean bl = eventKeybindPress.doesMatch((IKey)object2ObjectMap.get((Object)ClickGUI.clickGUI));
        if (settingArray != null) {
            if (bl) {
                ClickGUI.clickGUI.onKeybindEvent();
                return;
            }
            bl = eventKeybindPress.doesMatch((IKey)object2ObjectMap.get((Object)Windows.windows));
        }
        if (bl) {
            Windows.windows.onKeybindEvent();
            return;
        }
        for (Window window : JsonConfigurationUtil.jsonConfigurationUtil.getLinkedHashSetManager().getFeatures()) {
            while (eventKeybindPress.doesMatch((IKey)object2ObjectMap.get((Object)window))) {
                Windows.windows.onKeybindEvent();
                window.onKeybindEvent();
                if (settingArray == null) continue;
                return;
            }
        }
    }

    @Subscribe(priority=10)
    private void setEventRusherHackPostInit(EventRusherHack$PostInit object) {
        long l = longValue ^ 0x36DF92655978L;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        TitleScreenUtil titleScreenUtil = this;
        Object object2 = object = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getSet().iterator();
        block0: while (object2.hasNext()) {
            JsonSerializable jsonSerializable = (ITheme)object.next();
            if (settingArray != null) {
                if (jsonSerializable.getClickGuiHandler() != null) {
                    String[] stringArray = new String[3 & 5];
                    stringArray[2 & 5] = this.getName();
                    titleScreenUtil.stringSetting_2.addOptions(stringArray);
                }
                jsonSerializable = this;
            }
            if (settingArray != null) {
                if (jsonSerializable.getHudHandler() != null) {
                    String[] stringArray = new String[3 & 5];
                    stringArray[3 ^ 3] = this.getName();
                    titleScreenUtil.stringSetting.addOptions(stringArray);
                }
                jsonSerializable = this;
            }
            if (jsonSerializable.getWindowHandler() != null) {
                String[] stringArray = new String[3 & 5];
                stringArray[3 ^ 3] = this.getName();
                titleScreenUtil.stringSetting_1.addOptions(stringArray);
            }
            NullSetting2 nullSetting2 = new NullSetting2(titleScreenUtil, this.getName());
            Iterator<Setting<?>> iterator = this.getSettings().iterator();
            while (iterator.hasNext()) {
                Iterator<Setting<?>> iterator2;
                Setting<?> setting = iterator2.next();
                Setting[] settingArray2 = new Setting[3 & 5];
                settingArray2[5 >> 3] = setting;
                nullSetting2.addSubSettings(settingArray2);
                object2 = iterator2;
                if (settingArray == null) continue block0;
            }
            Setting[] settingArray3 = new Setting[3 >> 1];
            settingArray3[2 & 5] = nullSetting2;
            titleScreenUtil.registerSettings(settingArray3);
            object2 = object;
            this.initialize();
        }
    }

    public TitleScreenUtil() {
        long l = longValue ^ 0xDBD0E3A5B94L;
        long cfr_ignored_0 = 0x6E48BCDBE6598AB6L ^ l;
        long cfr_ignored_1 = 0x5E33A164C1206B08L ^ l;
        super("Theme", "Control the look and feel of RusherHack", ModuleCategory.CLIENT);
        TitleScreenUtil titleScreenUtil = this;
        long cfr_ignored_2 = 0x5AB356F9F8602436L ^ l;
        long cfr_ignored_3 = 0x1C490B9FC6976DA6L ^ l;
        titleScreenUtil.stringSetting_2 = new StringSetting("ClickGui", "Classic").onChange(object -> {
            long l = longValue ^ 0x1A0C39F8F451L;
            String string = object;
            ConfigurationManager configurationManager = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager();
            object = configurationManager.getSet().iterator();
            Setting[] settingArray = SettingUtil.getSettingArray_22();
            while (object.hasNext()) {
                ITheme iTheme;
                Object object2 = object.next();
                while ((iTheme = (ITheme)object2).getName().equalsIgnoreCase(string)) {
                    object2 = configurationManager;
                    if (settingArray == null) continue;
                    ((ConfigurationManager)object2).setITheme_3(iTheme);
                    return;
                }
            }
        });
        TitleScreenUtil titleScreenUtil2 = this;
        long cfr_ignored_4 = 0x227A4482ECFE56CL ^ l;
        long cfr_ignored_5 = 0x32499635681C3C1CL ^ l;
        titleScreenUtil2.stringSetting = new StringSetting("Hud", "Classic").onChange(object -> {
            long l = longValue ^ 0x7FCB2F6024A7L;
            String string = object;
            ConfigurationManager configurationManager = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager();
            object = configurationManager.getSet().iterator();
            Setting[] settingArray = SettingUtil.getSettingArray_22();
            while (object.hasNext()) {
                ITheme iTheme;
                Object object2 = object.next();
                while ((iTheme = (ITheme)object2).getName().equalsIgnoreCase(string)) {
                    object2 = configurationManager;
                    if (settingArray == null) continue;
                    ((ConfigurationManager)object2).setITheme(iTheme);
                    return;
                }
            }
        });
        TitleScreenUtil titleScreenUtil3 = this;
        long cfr_ignored_6 = 0xB6698B7E0DA23C0L ^ l;
        long cfr_ignored_7 = 0x32499635681C3C1CL ^ l;
        titleScreenUtil3.stringSetting_1 = new StringSetting("Windows", "Classic").onChange(object -> {
            long l = longValue ^ 0x58EB4256A774L;
            String string = object;
            ConfigurationManager configurationManager = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager();
            object = configurationManager.getSet().iterator();
            Setting[] settingArray = SettingUtil.getSettingArray_22();
            while (object.hasNext()) {
                ITheme iTheme;
                Object object2 = object.next();
                while ((iTheme = (ITheme)object2).getName().equalsIgnoreCase(string)) {
                    object2 = configurationManager;
                    if (settingArray == null) continue;
                    ((ConfigurationManager)object2).setITheme_2(iTheme);
                    return;
                }
            }
        });
        TitleScreenUtil titleScreenUtil4 = this;
        TitleScreenUtil titleScreenUtil5 = this;
        long cfr_ignored_8 = 0x18047391D0E0A03EL ^ l;
        long cfr_ignored_9 = 0x725032F273667180L ^ l;
        titleScreenUtil4.booleanSetting = new BooleanSetting("OpenAnywhere", "Adds the ability to open theme GUIs from any screen. Even the main menu!", 3 >> 1);
        TitleScreenUtil.titleScreenUtil = titleScreenUtil4;
        Setting[] settingArray = new Setting[4];
        settingArray[3 >> 2] = this.stringSetting_2;
        settingArray[3 & 5] = this.stringSetting;
        settingArray[2] = this.stringSetting_1;
        settingArray[3] = this.booleanSetting;
        titleScreenUtil4.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                TitleScreenUtil.longValue = VectorUtil.calcUtil3_2(3355312459378544864L, 5759545168933231336L, MethodHandles.lookup().lookupClass()).calcLong_10(280887253985483L);
                TitleScreenUtil.listOfObject = new Object[92];
                TitleScreenUtil.listOfString_2 = new String[92];
                TitleScreenUtil.doVoid_558();
                TitleScreenUtil.map = new HashMap<K, V>(13);
                var0 = TitleScreenUtil.longValue ^ 32070352106228L;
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
                var9_3 = new String[9];
                var7_4 = 0;
                var6_5 = "T\u00b3\u00fd\u0096Z\u00e3\u008f88\u00a6\u00c8l\u00b5\u0099\u00be\u00d7\u0010!\u00fe\u00e4\u008a\u009d>$\u0014\u00ee\u00f2\u00e3\u0091\u00cdA\u00e0\u00fd\u0010\u001c\u0004\u00f2\u00b2\u00da\u0099\u00c0*\"\u00f5{S\u00e6\u001c\u0095\u008e d\u00f1\u00f0{U\u00c5\u00d8\u0001(\u00d2\u0091;\u0000\u00f7$\u00ee\u0017\u00c7\u0013\u00e4w:\u00d1#H[[\u0006\u00a8q0\u00ca@ k\u00f1\u0084\u00f3\u0086Q\u0019\u0019\u0083\u00ac0l\u00caz\bGvO:\u0012\u00f9\u0001\nJ(usa\u009b\u00cd6\u00c9A\u0093\u00d9u/\u00b43\u00d6\u0002W]\u0092S@\u001dnX\u00e7\u00e0v\u0095\f\u00cd\u0000\u00cd\u00e1\u0087\u00b9=p\u00b3\u00181\u0098\u00f5n\u00a3.gm}R\u00b1\u00190\u00e2\u00e92\u00ec\u00f9\u00a0\u0014\u00ffn\u00a0\u0012\u0010\u0005\u00df0j\u00fcr\u00cc[\u0092c\u00f8\u00ca\u0004\u00ea\u00a1\u00e0";
                var8_6 = "T\u00b3\u00fd\u0096Z\u00e3\u008f88\u00a6\u00c8l\u00b5\u0099\u00be\u00d7\u0010!\u00fe\u00e4\u008a\u009d>$\u0014\u00ee\u00f2\u00e3\u0091\u00cdA\u00e0\u00fd\u0010\u001c\u0004\u00f2\u00b2\u00da\u0099\u00c0*\"\u00f5{S\u00e6\u001c\u0095\u008e d\u00f1\u00f0{U\u00c5\u00d8\u0001(\u00d2\u0091;\u0000\u00f7$\u00ee\u0017\u00c7\u0013\u00e4w:\u00d1#H[[\u0006\u00a8q0\u00ca@ k\u00f1\u0084\u00f3\u0086Q\u0019\u0019\u0083\u00ac0l\u00caz\bGvO:\u0012\u00f9\u0001\nJ(usa\u009b\u00cd6\u00c9A\u0093\u00d9u/\u00b43\u00d6\u0002W]\u0092S@\u001dnX\u00e7\u00e0v\u0095\f\u00cd\u0000\u00cd\u00e1\u0087\u00b9=p\u00b3\u00181\u0098\u00f5n\u00a3.gm}R\u00b1\u00190\u00e2\u00e92\u00ec\u00f9\u00a0\u0014\u00ffn\u00a0\u0012\u0010\u0005\u00df0j\u00fcr\u00cc[\u0092c\u00f8\u00ca\u0004\u00ea\u00a1\u00e0".length();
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
                    var9_3[var7_4++] = TitleScreenUtil.calcString_442(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0017I\u0013\u00b7\u00del\u00df\u0099\u0083\u00b6\u00db\u0004\u0014UH\u009fWrq\u001d\u008b\u00c9\u00a7YK\u009e~\u00a3\u00ed)5<\u001b>vI-\u00dcY\u0084\\@T_\u00fc\u0089\u0093\u00a9\u008f\u00b7\u00ca\u00fc\u009e0&\u00db@\u00a7\u0098\u00ca\u00b1\u00ac\u00b7\u0091Dy\u00f9\u00ebI\u007fZf\u0000~=\u00ee\u00c9_\u00bd\u0006\u0093\u0004\u00b5\u00ac\u0003E\u00ff:\u00cco\u00b8\u00b5\u00ec\u00f2` m:/s\u00f9\u0082\u00e3\u001d\u008d\\Asm:\u0018i\u0084\u009f\u00b5fyo6\u00a6\u00c9'\u00e8[[i\u0005\u00e5\u00100\u0011\u00b2V\u00eai!\u00d7[\u00f5)\u00a7u\u0086\u0081\u001a";
                    var8_6 = "\u0017I\u0013\u00b7\u00del\u00df\u0099\u0083\u00b6\u00db\u0004\u0014UH\u009fWrq\u001d\u008b\u00c9\u00a7YK\u009e~\u00a3\u00ed)5<\u001b>vI-\u00dcY\u0084\\@T_\u00fc\u0089\u0093\u00a9\u008f\u00b7\u00ca\u00fc\u009e0&\u00db@\u00a7\u0098\u00ca\u00b1\u00ac\u00b7\u0091Dy\u00f9\u00ebI\u007fZf\u0000~=\u00ee\u00c9_\u00bd\u0006\u0093\u0004\u00b5\u00ac\u0003E\u00ff:\u00cco\u00b8\u00b5\u00ec\u00f2` m:/s\u00f9\u0082\u00e3\u001d\u008d\\Asm:\u0018i\u0084\u009f\u00b5fyo6\u00a6\u00c9'\u00e8[[i\u0005\u00e5\u00100\u0011\u00b2V\u00eai!\u00d7[\u00f5)\u00a7u\u0086\u0081\u001a".length();
                    var5_7 = 128;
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
                    var9_3[var7_4++] = TitleScreenUtil.calcString_442(var10_9).intern();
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
        TitleScreenUtil.listOfString = var9_3;
        TitleScreenUtil.listOfString_1 = new String[9];
        TitleScreenUtil.listOfString[2] = "\u00ac\u009b\u00bf\u0088s\u00b1\u00b1>";
        TitleScreenUtil.listOfString[8] = "/\u00ee\u00dd@X\u00dc\u00e2\u00bd";
        TitleScreenUtil.listOfString_2[16] = "java/lang/Boolean";
        TitleScreenUtil.listOfString_2[19] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_258(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_442(byte[] byArray) {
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

    private static String calcString_443(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1441;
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
            TitleScreenUtil.listOfString_1[n2] = TitleScreenUtil.calcString_442(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_648(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TitleScreenUtil.calcString_443(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_727(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_653(long l, long l2) {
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
            case 0 -> 16;
            case 1 -> 32;
            case 2 -> 1;
            case 3 -> 13;
            case 4 -> 23;
            case 5 -> 43;
            case 6 -> 56;
            case 7 -> 52;
            case 8 -> 51;
            case 9 -> 26;
            case 10 -> 30;
            case 11 -> 49;
            case 12 -> 59;
            case 13 -> 40;
            case 14 -> 29;
            case 15 -> 48;
            case 16 -> 28;
            case 17 -> 10;
            case 18 -> 41;
            case 19 -> 33;
            case 20 -> 53;
            case 21 -> 63;
            case 22 -> 60;
            case 23 -> 35;
            case 24 -> 19;
            case 25 -> 8;
            case 26 -> 22;
            case 27 -> 6;
            case 28 -> 24;
            case 29 -> 45;
            case 30 -> 36;
            case 31 -> 62;
            case 32 -> 57;
            case 33 -> 0;
            case 34 -> 61;
            case 35 -> 21;
            case 36 -> 20;
            case 37 -> 25;
            case 38 -> 18;
            case 39 -> 34;
            case 40 -> 4;
            case 41 -> 44;
            case 42 -> 2;
            case 43 -> 17;
            case 44 -> 5;
            case 45 -> 27;
            case 46 -> 58;
            case 47 -> 3;
            case 48 -> 55;
            case 49 -> 14;
            case 50 -> 11;
            case 51 -> 15;
            case 52 -> 31;
            case 53 -> 39;
            case 54 -> 46;
            case 55 -> 42;
            case 56 -> 7;
            case 57 -> 9;
            case 58 -> 12;
            case 59 -> 37;
            case 60 -> 38;
            case 61 -> 47;
            case 62 -> 54;
            default -> 50;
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
        TitleScreenUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_558() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "LDN\u0007\u0011+P^L[\u000b?@]\u0007J\u000f7FX]\u0007\n3SZ\u0007\u0471";
        objectArray[1] = " hq~]|<rs\"Gh,q83@{*4t9AmaX\u007f>KD.tw7J{\r{e5";
        objectArray[2] = "?gD\u000343;zD\u0012)3xu\u000b\u0005./\"z\u0006X58<v\t\u0002)t\u0019q\u0000\u00139.d\\\b\u001c?9\"^\u000b\u0006";
        objectArray[3] = "b!&@\b\u0002~;$\u001c\u0012\u0016n8o\r\u0015\u0005h}2\u000b\u000e\u0003d=&@)\u0012y'(\u0000\u001d";
        objectArray[4] = "\u0015!f\u007fX$\u001e.w09*\u0015%sj";
        objectArray[5] = "y}ZSv6egX\u000fl\"ud\u0013\u001eh*saISm.fc\u0013\u01fd";
        objectArray[6] = "e\u0014\u0000MG1y\u000e\u0002\u0011]%i\rI\u0000Y-o\b\u0013M\\)z\nI\u023a";
        objectArray[7] = "?#n\u000b\"z\u0016\u001ar\u0011 &\f\u000eb\u0012k7\u000b\u001ddW61\u0010\u001bh\u0017\"z7\nu\r,:\u0003T";
        objectArray[8] = "\u000f(u\r_o\u0011 oB8n\u0000;b\u0018\u001eh";
        objectArray[9] = "An\u0005@\b0]t\u0007\u001c\u0012$MwL\r\u0016,Kr\u0016@\u0013(^pL\u019f";
        objectArray[10] = "Z-^\tC8Q\"OF$ U>I\n\u00011";
        objectArray[11] = "5\u0000\"]f\u0000)\u001a \u0001|\u00149\u0019k\u0010x\u001c?\u001c1]\u044b";
        objectArray[12] = "\u0003Z\u001a?F7\u001f@\u0018c\\#\u000fCSrX+\tF\t?]/\u001cDS\u01d7";
        objectArray[13] = "\u0003*$'}=\u0003*3{q2\u0019a3eq'\u001e\u0010a<!";
        objectArray[14] = "\u0004\u0013V\tQ\u0018\u0018\tTUK\f\b\n\u001fDO\u0004\u000e\u000fE\tB\u001d\u0002OTQF\u0003\u001f\u0012\u001fNM\u0019\u000e\u0013_FOC.\u0017TIW&\u000e\u0018SNM\t;\u0013TTP";
        objectArray[15] = "\u001b>Pu&\u0001\u0007$R)<\u0015\u0017'\u00198;\u0006\u0011bU2:\u0010Z'R\"z=?)N";
        objectArray[16] = Boolean.TYPE;
        TitleScreenUtil.listOfString_2[16] = "java/lang/Boolean";
        objectArray[17] = "<X\u0000AAM B\u0002\u001d[Y0AI\f\\J6\u0004\u0014\nGL:D\u0000AqW<F\u0002\u000e]k6^\u0013\u0006]_";
        objectArray[18] = "52-KV!)(/\u0017L59+d\u0006H=?.>KE$3n,\u0000E /2/KI;>5&\u0000\n\u00005'-\tA58,/(K0/,/";
        objectArray[19] = Void.TYPE;
        TitleScreenUtil.listOfString_2[19] = "java/lang/Void";
        objectArray[20] = "V\u0011-!+a]\u001e<nGbS\u001c>!k";
        objectArray[21] = "_]\u0019\u0006l\u000fCG\u001bZv\u001bSDPKr\u0013UA\n\u0006w\u0017@CP\u0128";
        objectArray[22] = "*\u0007\u0015/\u001aM*\u0007\u0002s\u0016B0L\u0002m\u0016W7=R0G";
        objectArray[23] = "E\u000f\u0005zADE\u000f\u0012&MK_D\u00128M^X5Eg\u001b";
        objectArray[24] = "@z\u000f\u0000Zq\\`\r\\@eLcFMDmJf\u001c\u0000ItF&\u000eKIpZz\r\u0000_mAl\u0007Y\u0006SFf\fA_";
        objectArray[25] = "K\u0000H\u001cH\u0012W\u001aJ@R\u0006G\u0019\u0001QV\u000eA\u001c[\u001c[\u0017M\\h^U\u0005E\u001e\\";
        objectArray[26] = "\u001fI.\u0016\u0002\u0013\u0003S,J\u0018\u0007\u0013Pg[\u001f\u0014\u0015\u0015:]\u0004\u0012\u0019U.\u0016#\u0012\u0002R'_#\u0003\u0004O V\u0017";
        objectArray[27] = "\\TP\u0005\u0018))t[\n\tfTlH\r\u0000/<";
        objectArray[28] = "$Se\u0005\u0010|\rjy\u001f\u0012 \u0017~i\u001cY1\u0010moY\u00047\u000bkc\u0019\u0010|,z~\u0003\u001e<\u0018$";
        objectArray[29] = "Ix<-\u0012{Ub>q\boEau`\fgCd/-\tcVfu\u04a3";
        objectArray[30] = "S@U\u000ek\u0011OZWRq\u0005_Y\u001cCu\rY\\F\u000ex\u0014U\u001cGI7\u0010TW_E7-hZWM|";
        objectArray[31] = "A\\Ik\u0010\u0014]FK7\n\u0000ME\u0000&\u000e\bK@Zk\u0003\u0011G\u0000[,L\u0011O@K)L1O@K)*\u0000@JB \u0010#O]K";
        objectArray[32] = "]\u0005+z\u0013lA\u001f)&\txQ\u001cb7\u000ekWY%:\u0015|@\u0011-7\u0004j\u001c>\u00025\f|V";
        objectArray[33] = "\u007f/\"\u00162\u0001t 3YO\u0019g':\u0010";
        objectArray[34] = "DI\u001f\u0007+\u0012XS\u001d[1\u0006HPVJ5\u000eNU\f\u00078\u0017B\u0015\r@w\u000f^_Va,\u0003cZ\u0016M5\u0002Yy\u0019Z<";
        objectArray[35] = "\n\u0016Xl\u0016r\u0014\u001eB#tn\u0013\u0003";
        objectArray[36] = "\u001aH\u001dK4N\u0006R\u001f\u0017.Z\u0016QT\u0006*R\u0010T\u000eK'K\u001c\u0014\u000f\fhL\u001cT\u001e\n1\u0015\"S\u0014\u0001)L=[\u0014\u0001*^\u0007x\u001b\u0016#";
        objectArray[37] = "xa@fN\u000fd{B:T\u001btx\t+P\u0013r}Sf]\n~=A-]\u000ebaBfQ\u0015sfK-\u00127xwR$Y";
        objectArray[38] = "?\"\u000f)}Q\u0016\u001b\u00133\u007f\r\f\u000f\u000304\u001c\u000b\u001c\u0005ui\u001a\u0010\u001a\t5}Q7\u000b\u0014/s\u0011\u0003U";
        objectArray[39] = "4\u001d|{N:(\u0007~'T.8\u000456S=>A}0];.\u001d~{u\t>\u000eo N*\u0018\u0000u3U(.\u001dz7P*";
        objectArray[40] = "Gm5oK\"Ye/ 62Y";
        objectArray[41] = "\\)Bp2\\@3@,(HP0\u000b=,@V5Qp!YZuC;!]F)@p-FW.I;nd\\?P2%jR/@9/[J";
        objectArray[42] = ">{5\u0007s\u0018\"a7[i\f2b|Jm\u00044g&\u0007h\u0000!e|\u03a1";
        objectArray[43] = "qd\u000f\u0001B*m~\r]X>}}FL\\6{x\u001c\u0001Y2nzF\u00ee";
        objectArray[44] = "\u0007yx8LZ\u0019qbw\u0004Z\u0003{z0\rAC[a7\u0011Z\u0000}|";
        objectArray[45] = "0\u0012y\u0010z>-\u001cc\u0003\u00073=\u001eF\u0001{;6\u0014zyea)\u001dm\u0001gfkC\u0001\u0015hko\u001b~\u001cn>>r";
        objectArray[46] = "#Y|*e\u001a~\u0011e.\u001c\u000euMGnv<t]`rz\bb!eva\b!Kr\u007fd\u000b\u0019Ms\"\"\u000efDuwsg";
        objectArray[47] = "\u0010o.? UJki;M\u0503 2;6}_F1h(!<";
        objectArray[48] = "MVO%WyK\n\u0018;-;1RI;B1_L\u0018+DCW\f\u00114_-I]\u00012-";
        objectArray[49] = "?&W[=y%0\u0001< }9\b\u0006Z#J(-\u0006G3j4B^C&t\u007f,\u0006B&rE";
        objectArray[50] = "5]`biEh\u0015yf\u0010WbY^2tEb%;1/\u0007tLjf+\u0007\u000f";
        objectArray[51] = "z\u0018'p*\u001bs\u0016r`\u0015\u02d2J\u001d{i|\f.\u0000uso";
        objectArray[52] = ",ia/a\u001ffm: \u001a\u0424\u0017)p;d\u001flct`k";
        objectArray[53] = "9ig`IS'8wf;P&,nk@|07`uVv6*j\u000f]\u0005?>uaCT/8\u0007eTFa><v_L0Q";
        objectArray[54] = "jt\u000b}~Zg$\t:\u0018\u02e9Vd\u0017?wR<s\u001e:tj";
        objectArray[55] = "\u0012pAt\u0004\u0017\u0016.\u0002,~\u0003A8OJE\u000f\u0013wH#\u0014X\u0017w3";
        objectArray[56] = "w\u0015P@\u0004htFXEu|$\nsG\u001co4\fPQu,v\u0012EN\u001cy(\u001bP*";
        objectArray[57] = "\u000b\u001e?t\u000b_Q\u001axpf\u0127;\u001e&r\fG@\u001duz\t6";
        objectArray[58] = "\u001cs\u0017d_-I-\u001eq;%_!\tuG#YLM$IzY>Iz\n\"#";
        objectArray[59] = "DV3H|\u0019\u0010\u0000:\u0014\r\u001dN/9^g\u001bN\u0000\u0019Q`\u001cTl8@<DA\u00131Fi\u0015(";
        objectArray[60] = "\u0019\f\n\u007f\u0000u\u0014JEmn.\u0013P\u001e{\u0007\"*^\u001ek\u0003D\u001eX\u0001(\u0001\u007f\rS\u000byn";
        objectArray[61] = "{OO!(\u0003b[\r;N\u0006`[\u0005-2\u0000f6A|<YfDE\"\u007f\u0001\u001c";
        objectArray[62] = "!\u000e\u0013DW#f\n\u001eC8\u04be\\\u0006EGW:2\u0018\u0014WQH:X\u001dHJ&$\t\rN8";
        objectArray[63] = "\u001b@U|&\n\u0012N\u0000l\u0019\u03d6+\u0014\r!x_A\u001d\u0003th";
        objectArray[64] = "`\u00067`((u\r!2Iiu\u001b)t5~b/%s5r~\u001b3\u000f0ve\u001bpe'\u007f`\u0018Hc&\"&\u001d7j wwt";
        objectArray[65] = "\u007f~[p\\q{ \u0018(&c(=o#V\u007fA,F5\u0018lz?M?I\u0003";
        objectArray[66] = "\u0002CJ\u00000\u0003XG\r\u0004]\u04832\u0010J\u0002<\u0004\u000e\u001b]\u000f'j";
        objectArray[67] = "J.-'m\\I}3{\u000eb);>r>SV$sx4:";
        objectArray[68] = "c!~W!/|lt]H1e=a\u000e47cP%_:nc\"!\u0001y6\u0019";
        objectArray[69] = ";c?\u0002W{li:X9l4n#Pn;j>z<Wp$}~\\\u0004o8q";
        objectArray[70] = "ws\u0016y1\u0016j}\fjL\u0015pX\u000ey*\u001d{\u0013\u0013v+\nsj\u0007l2\u001d\u0016r\u000eh%\u000fro\u0000r6r";
        objectArray[71] = "\u0016\u007f6:_K\u001fqc*`\u0178&zj#\t\\Bgd9\u001a";
        objectArray[72] = ";t$z\u0006\u007f2zqj9\u0562\u000bqxcPholvyC";
        objectArray[73] = "X\u0001@;W^\u001cK@<ii`x1\u001f5\"X\u0001@;W^\u001cK@<";
        objectArray[74] = "\u0016P\u00132\u001c\u000b\u0015\u0003\rn\u007f\u03b5u[NgB\u0010\u001fR\u001b8\u0018m\u0019P@<\u0016\u0012\u0010V\u0015m\u007f";
        objectArray[75] = "d\"x7Z$%(xG\u0199\u001dd\"x7Z$%(x";
        objectArray[76] = "ljM#_co9S\u007f<\u012c\u000fa\u0010v\u0001xehE)[\u0005cj\u001e-UzjlK|<";
        objectArray[77] = "\u0011G\u0018\u0003_\n\u001c\u0001W\u00111E\u0015\u0018\u0015\u0007vU|\u0016\u0007\u0011\u000fTG\u0005\f\u001b^;\u0011G\u0018\u0003_\n\u001c\u0001W\u00111";
        objectArray[78] = "%\u001d91Y^,Hfk$[,^\u0017hE_\"m!md]'N8a^4$\u001a.t\u0019E/\u0013>f$";
        objectArray[79] = "%4Wb\u0010\u0003}6Ta*\u0003-/syO\u0001@5\rpE\u001e.+\\`Cl";
        objectArray[80] = "\u001d+#]q_\u0014%vMN\\-~v\u0000\"V\u0010uvP55\u001c&#P-\b\u0017&sGN";
        objectArray[81] = "uh28\u001civj!c\u007fz{i8E\u0016jwdCjGvd|;y\u0016ry\u0004)o\u0004(s?:d\u000ey\u001c";
        objectArray[82] = "iF\u0001\u00053\u0019`\u0013^_N\u0012k\u0018\u0018Y'\u0017l\u000b\t8\"\u001c<G\rG+\u001ai\u0016d";
        objectArray[83] = "w\u0018'a'p~\u0016rq\u0018\u01dcG\u0016dgu|-\u0005$i)";
        objectArray[84] = "_t\t\u0007\u0000lV!V]}iV7,G\u0011FR-\u0000^\u0010|;-\u0014X\u0005x\u0001{\u0010JM\u0006";
        objectArray[85] = "[$\u0016\be\bRqIR\u0018\rRg,T~\u000eXd3\\~\u000e[v\t5`SR%L\f$\u0012\u0005}s";
        objectArray[86] = "\u0006\n\u0015\f*P^\u000b\u0015\n\u0010QR\t|Sz\u0001\u0000\u000e\u0015\u0002-\u0005\u0000uG\u0002/\u0001D\u001c\u0016U+\u0001?";
        objectArray[87] = ",2\u0004%Hoh~Tix8;say\u0004+7iUox0/?_r\u001c);}E\u0014";
        objectArray[88] = "=d\u0007#Wj>7\u0019\u007f4\u01dc^oZv\tq4f\u000f)S\f2dT-]s;b\u0001|4";
        objectArray[89] = ">eCCq'ha\u0019\u0003\u0018x7^\u0010\rr~7q0\u0002uy-\u001d\u0011\u0013)!8b\u0018\u0015|pQ";
        objectArray[90] = ",3aO9\u0000#;.\u000fB_'Iq^:\u0004\"0&T?^";
        Object[] objectArray2 = objectArray;
        objectArray[91] = "\u0011,\u0017/\u001a\u0004K(P+w\u03a5!\"S>\u001c\u0000HxWy\u0018";
    }

    private static Class calcClass_493(long l, long l2) {
        Class<?> clazz = null;
        int n = TitleScreenUtil.calcInt_653(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TitleScreenUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1479(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1480(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1481(long l, long l2) {
        int n = TitleScreenUtil.calcInt_653(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = TitleScreenUtil.calcClass_493(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TitleScreenUtil.calcClass_493(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TitleScreenUtil.calcField_1479(clazz3, string2, clazz2)) != null) {
                    TitleScreenUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TitleScreenUtil.calcField_1480(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TitleScreenUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TitleScreenUtil.calcClass_493(336277575981187L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1479(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1480(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1481(long l, long l2) {
        int n = TitleScreenUtil.calcInt_653(l, l2);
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
                clazz3 = TitleScreenUtil.calcClass_493(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TitleScreenUtil.calcClass_493(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TitleScreenUtil.calcMethod_1479(clazz, string, clazz2, n2, classArray2)) != null) {
                        TitleScreenUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TitleScreenUtil.calcClass_493(336277575981187L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TitleScreenUtil.calcMethod_1480(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TitleScreenUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TitleScreenUtil.calcClass_493(336277575981187L, 0L);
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

    private static MethodHandle calcMethodHandle_493(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == 'I' || c == 'U' || c == '\u00c3') {
                field = TitleScreenUtil.calcField_1481(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TitleScreenUtil.calcMethod_1481(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_649(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TitleScreenUtil.calcMethodHandle_493(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_728(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TitleScreenUtil.class, "calcObject_648", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TitleScreenUtil.class, "calcObject_649", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

