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
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.AbstractSliderButtonUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.client.impl.events.game.EventServerAddressServerData;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class AutoReconnect
extends ToggleableModule {
    private final NumberSetting<Double> numberSetting;
    private long longValue;
    private static ServerData ServerData;
    private Button Button;
    public static AutoReconnect autoReconnect;
    private final DecimalFormat decimalFormat;
    private Button class_4185_1;
    private AbstractSliderButton AbstractSliderButton;
    private final BooleanSetting booleanSetting;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        AutoReconnect.longValue_1 = VectorUtil.calcUtil3_2(-3063881923733483877L, -6064897219284302217L, MethodHandles.lookup().lookupClass()).calcLong_10(4404858324051L);
                        var20 = AutoReconnect.longValue_1 ^ 44039876410361L;
                        AutoReconnect.listOfObject = new Object[112];
                        AutoReconnect.listOfString_2 = new String[112];
                        AutoReconnect.doVoid_445();
                        AutoReconnect.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[11];
                        var16_4 = 0;
                        var15_5 = "\u00e4\u001c\u00c3\u00d9>3O<#\u0080\u00fd\u00d7\u00b6\u00c4\u00e1=\u0010.\u00a5n\u00f9\u00dc\\\u00f8\u00f8q\u0094j\u00dd\u00b1\u00bb\u0085L 3y\u00d0\u00af\u00bc\u00f1g\u00a1i^S\u00f5\u0006m\u001f\u0090\u000fxet\u0084\u00f7v\u00a6\u00da\u0004#&\u0018L*D \u009b\u008d\u00fc\u00cf\u0005\u00a6\u0015\u00f1\u00a2\u00cf\u0092\"\u0087`P&\u00bf\u00dcb\u00a0\u00d4DL\u00a5\u00fc3\u00ad\u0085\u0094_\u008e]@\u00b4-'\u00ed\u00c1\f8V\u001d2\u0099\u00ed\u00a8\u0082\u00f7\u0006\u00f0\u008b\u0002\u00fe\u009e\u00b0\u00c9?!g?)\u0007\u00b9S\u000e!/\u00b4\u00f5\u00a4\u001a\u00a4\u00ff)k\u00cc\fo\u0096\u00a1\"\u00c7\u00b8T\u00e5l\b\u00f0>\\\u00bf\u008dV\u00afb\u0011\u0092 \u0094\u00056\u00ba\u0005\u00e9IJ\u0099\u00e0I\u009e\u0012=\u00fdF\u000ba\u00dd\u00e8\u00cc\u00c6\u00feL\u00d8\u00e2\u001d!uX\u0096\u00d2\u0010\u0081e\u008a\u009e\u00d9\u00eaZ\u0090Vy!^\u00e2\u00ea\u00a3\u0083\u0010\u00b8D\u00a6\u000fx6G\u00cd\u00e6\u000f\u0097\u00d7\u00cf\u0011\u00c3:\u0010:\u00c6b5\u00b6\u00a3\u0004J\u00ab\\\u00c2\u000e\u00f8\u00dd\u00afC";
                        var17_6 = "\u00e4\u001c\u00c3\u00d9>3O<#\u0080\u00fd\u00d7\u00b6\u00c4\u00e1=\u0010.\u00a5n\u00f9\u00dc\\\u00f8\u00f8q\u0094j\u00dd\u00b1\u00bb\u0085L 3y\u00d0\u00af\u00bc\u00f1g\u00a1i^S\u00f5\u0006m\u001f\u0090\u000fxet\u0084\u00f7v\u00a6\u00da\u0004#&\u0018L*D \u009b\u008d\u00fc\u00cf\u0005\u00a6\u0015\u00f1\u00a2\u00cf\u0092\"\u0087`P&\u00bf\u00dcb\u00a0\u00d4DL\u00a5\u00fc3\u00ad\u0085\u0094_\u008e]@\u00b4-'\u00ed\u00c1\f8V\u001d2\u0099\u00ed\u00a8\u0082\u00f7\u0006\u00f0\u008b\u0002\u00fe\u009e\u00b0\u00c9?!g?)\u0007\u00b9S\u000e!/\u00b4\u00f5\u00a4\u001a\u00a4\u00ff)k\u00cc\fo\u0096\u00a1\"\u00c7\u00b8T\u00e5l\b\u00f0>\\\u00bf\u008dV\u00afb\u0011\u0092 \u0094\u00056\u00ba\u0005\u00e9IJ\u0099\u00e0I\u009e\u0012=\u00fdF\u000ba\u00dd\u00e8\u00cc\u00c6\u00feL\u00d8\u00e2\u001d!uX\u0096\u00d2\u0010\u0081e\u008a\u009e\u00d9\u00eaZ\u0090Vy!^\u00e2\u00ea\u00a3\u0083\u0010\u00b8D\u00a6\u000fx6G\u00cd\u00e6\u000f\u0097\u00d7\u00cf\u0011\u00c3:\u0010:\u00c6b5\u00b6\u00a3\u0004J\u00ab\\\u00c2\u000e\u00f8\u00dd\u00afC".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AutoReconnect.calcString_310(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00b4,\u0006\u0082'\u00f6\u00ef\u0014\u00d4\u00d8\u0080\u00d9hv\u00a6\u00b5K\u0091\u0012\u0090\u008f\u0089\u0001o\u0007\u0080\u00eb\rv\u00ba\u00df\u0090\u0010\u00a6\u00c1\u0003\u008c\u00a8\u007f\b\u0013\u0016|\u00cb\u0098\u0095\u00e4\u00163";
                            var17_6 = "\u00b4,\u0006\u0082'\u00f6\u00ef\u0014\u00d4\u00d8\u0080\u00d9hv\u00a6\u00b5K\u0091\u0012\u0090\u008f\u0089\u0001o\u0007\u0080\u00eb\rv\u00ba\u00df\u0090\u0010\u00a6\u00c1\u0003\u008c\u00a8\u007f\b\u0013\u0016|\u00cb\u0098\u0095\u00e4\u00163".length();
                            var14_7 = 32;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = AutoReconnect.calcString_310(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                AutoReconnect.listOfString = var18_3;
                AutoReconnect.listOfString_1 = new String[11];
                AutoReconnect.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u00b6\u0002\u000b{\u0089\u000f>a\\\u00e1\u00fb\u00df\u009f\u00da;E=\u0001\u000fhyR\u00d3@";
                var5_15 = "\u00b6\u0002\u000b{\u0089\u000f>a\\\u00e1\u00fb\u00df\u009f\u00da;E=\u0001\u000fhyR\u00d3@".length();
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
                    var4_14 = "\u00be\u001c\u00b3\u00f82\u00d66\u0093]\u00d1\u00ae\u00ee\u0098j\u00dc\u00f1";
                    var5_15 = "\u00be\u001c\u00b3\u00f82\u00d66\u0093]\u00d1\u00ae\u00ee\u0098j\u00dc\u00f1".length();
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
        AutoReconnect.listOfLong = var6_12;
        AutoReconnect.listOfInteger = new Integer[5];
        AutoReconnect.ServerData = null;
        AutoReconnect.listOfString[2] = "&\u00c8fA\u00af\u00db\u00e7\u00f4\u00856\u00c6\u008e\u009ab}e";
        AutoReconnect.listOfString[6] = "G\u0091\u00f5[\u00a3\u009b\u00cb\u00e2";
        AutoReconnect.listOfString[8] = "\u00dd\u00fcA\u00d1\u00ef\u00c5\u008f\u008a";
        AutoReconnect.listOfString[10] = "\u0090.7FM\u00dd\u00b6\u00a0";
        AutoReconnect.listOfString_2[1] = "java/lang/Long";
        AutoReconnect.listOfString_2[3] = "java/lang/Integer";
        AutoReconnect.listOfString_2[14] = "java/lang/Void";
        AutoReconnect.listOfString_2[25] = "java/lang/Double";
        AutoReconnect.listOfString_2[26] = "java/lang/Boolean";
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ON)
    private void setEventRenderScreen(EventRenderScreen var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private void doVoid_444() {
        long l = longValue_1 ^ 0x4856C3995F8FL;
        RusherHackAPI.schedule(() -> {
            long l = longValue_1 ^ 0x171915CA5018L;
            if (ServerData == null) {
                Globals.Minecraft.method_1507((Screen)new SelectWorldScreen((Screen)new TitleScreen()));
                return;
            }
            ConnectScreen.method_36877((Screen)new JoinMultiplayerScreen((Screen)new TitleScreen()), (Minecraft)Globals.Minecraft, (ServerAddress)ServerAddress.method_2950((String)AutoReconnect.ServerData.ip), (ServerData)ServerData, (boolean)(5 >> 3), null);
        });
    }

    @Override
    public void onEnable() {
        long l = longValue_1 ^ 0x404AD8EE7F13L;
        this.longValue = System.currentTimeMillis();
    }

    public AutoReconnect() {
        long l = longValue_1 ^ 0x542C3E8CCD0BL;
        AutoReconnect autoReconnect = this;
        AutoReconnect autoReconnect2 = this;
        AutoReconnect autoReconnect3 = this;
        long cfr_ignored_0 = 0x7D8E7AABF580375L ^ l;
        long cfr_ignored_1 = 0x618B06FCECAB11E6L ^ l;
        super("AutoReconnect", "Automatically reconnect to servers", ModuleCategory.MISC);
        AutoReconnect autoReconnect4 = this;
        long cfr_ignored_2 = 0x14B6D27CEB7E224BL ^ l;
        autoReconnect3.numberSetting = new NumberSetting<Double>("Delay", 5.0, 1.0, 60.0).incremental(0.1);
        AutoReconnect autoReconnect5 = this;
        long cfr_ignored_3 = 0x7D322212D3BAA293L ^ l;
        autoReconnect3.booleanSetting = new BooleanSetting("Hide", 3 >> 2);
        autoReconnect3.class_4185_1 = null;
        autoReconnect2.Button = null;
        autoReconnect2.AbstractSliderButton = null;
        AutoReconnect autoReconnect6 = this;
        long cfr_ignored_4 = 0x35469598D184FAB1L ^ l;
        autoReconnect.decimalFormat = new DecimalFormat("0.#");
        AutoReconnect.autoReconnect = autoReconnect;
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.numberSetting;
        settingArray[5 >> 2] = this.booleanSetting;
        autoReconnect.registerSettings(settingArray);
    }

    @Override
    public boolean isListening() {
        long l = longValue_1 ^ 0x430ED4C10178L;
        int n = VoidUtil8.getInt_79();
        boolean bl = (Boolean)this.booleanSetting.getValue();
        if (n != 0) {
            if (!bl) {
                return 3 >> 1;
            }
            bl = false;
        }
        return bl;
    }

    @Subscribe
    private void setEventServerAddressServerData(EventServerAddressServerData object) {
        long l = longValue_1 ^ 0x36CC567B80E6L;
        AutoReconnect autoReconnect = object2;
        Object object2 = object;
        object = autoReconnect;
        ServerData = ((EventServerAddressServerData)object2).getclass_642();
    }

    @Subscribe
    private void setEventScreenBuildButtons(EventScreen$BuildButtons object2) {
        Screen class_4372;
        long l = longValue_1 ^ 0x7EECF8A903D1L;
        int n = VoidUtil8.getInt_79();
        AutoReconnect autoReconnect = iterator;
        Iterator<Renderable> iterator = object2;
        object2 = autoReconnect;
        Screen class_4373 = class_4372 = ((EventScreen)((Object)iterator)).getScreen();
        if (n != 0) {
            if (class_4373 instanceof DisconnectedScreen) {
                class_4373 = class_4372;
            } else {
                return;
            }
        }
        DisconnectedScreen class_4192 = (DisconnectedScreen)class_4373;
        ((EventScreen$BuildButtons)((Object)iterator)).getElements().remove(((AutoReconnect)object2).class_4185_1);
        ((EventScreen$BuildButtons)((Object)iterator)).getElements().remove(((AutoReconnect)object2).Button);
        ((EventScreen$BuildButtons)((Object)iterator)).getElements().remove(((AutoReconnect)object2).AbstractSliderButton);
        class_4372 = Globals.Minecraft.method_22683();
        int n2 = class_4372.method_4486();
        Renderable class_40682 = null;
        iterator = ((EventScreen$BuildButtons)((Object)iterator)).getElements().iterator();
        block0: while (true) {
            Iterator<Renderable> iterator2 = iterator;
            while (iterator2.hasNext()) {
                int n3;
                Renderable class_40683;
                block21: {
                    int n4;
                    block20: {
                        Renderable class_40684;
                        block18: {
                            block19: {
                                block17: {
                                    int n5;
                                    int n6;
                                    block16: {
                                        Renderable class_40685 = iterator.next();
                                        if (n != 0) {
                                            if (!(class_40685 instanceof Button)) continue block0;
                                            class_40685 = class_40683;
                                        }
                                        class_40683 = (Button)class_40685;
                                        n6 = class_40683.method_46426();
                                        long cfr_ignored_0 = 0x38A0DB1AF8D4BE3CL ^ l;
                                        n5 = n2 / 2 - 101;
                                        if (n == 0) break block16;
                                        if (n6 < n5) continue block0;
                                        class_40684 = class_40683;
                                        if (n == 0) break block17;
                                        n6 = class_40684.method_46426();
                                        long cfr_ignored_1 = 0x3E64267AE7A0E798L ^ l;
                                        n5 = n2 / 2 + 101;
                                    }
                                    if (n6 > n5) {
                                        iterator2 = iterator;
                                        continue;
                                    }
                                    class_40684 = class_40682;
                                }
                                if (n == 0) break block18;
                                if (class_40684 == null) break block19;
                                n3 = class_40683.method_46427();
                                n4 = class_40682.method_46427();
                                if (n != 0) {
                                    if (n3 <= n4) continue block0;
                                }
                                break block20;
                            }
                            class_40684 = class_40683;
                        }
                        n3 = class_40684.method_25368();
                        if (n == 0) break block21;
                        long cfr_ignored_2 = 0x46FBBFC6FA2458EDL ^ l;
                        n4 = 150;
                    }
                    if (n3 != n4) continue block0;
                    long cfr_ignored_3 = 0x4F398B658B7862CCL ^ l;
                    n3 = 200;
                }
                Renderable class_40686 = class_40683;
                long cfr_ignored_4 = 0xFDBD6B214509AFL ^ l;
                class_40686.method_46421(class_40686.method_46426() - 25);
                class_40686.method_25358(n3);
                if (n == 0) break block0;
                continue block0;
            }
            break;
        }
        long cfr_ignored_5 = 0x648516C1CEE5A21AL ^ l;
        ((AutoReconnect)object2).class_4185_1 = net.minecraft.client.gui.components.Button.method_46430((Component)Component.method_43470((String)"Reconnect"), object -> {
            long l = longValue_1 ^ 0x562C646AD8B3L;
            AutoReconnect autoReconnect = autoReconnect2;
            AutoReconnect autoReconnect2 = object;
            object = autoReconnect;
            super.doVoid_444();
        }).method_46437(class_40682.method_25368(), class_40682.method_25364()).method_46433(class_40682.method_46426(), class_40682.method_46427() + class_40682.method_25364() + 2).method_46431();
        long cfr_ignored_6 = 0x4561D2C7D8257F14L ^ l;
        ((AutoReconnect)object2).Button = net.minecraft.client.gui.components.Button.method_46430((Component)Component.method_43470((String)"AutoReconnect"), object -> {
            long l = longValue_1 ^ 0x601D373C5602L;
            AutoReconnect autoReconnect = autoReconnect2;
            AutoReconnect autoReconnect2 = object;
            object = autoReconnect;
            ((ToggleableModule)object).toggle();
        }).method_46437(((AutoReconnect)object2).class_4185_1.method_25368(), ((AutoReconnect)object2).class_4185_1.method_25364()).method_46433(((AutoReconnect)object2).class_4185_1.method_46426(), ((AutoReconnect)object2).class_4185_1.method_46427() + ((AutoReconnect)object2).class_4185_1.method_25364() + 2).method_46431();
        Object object3 = object2;
        Object object4 = object2;
        long cfr_ignored_7 = 0x39C15EACD3670D2DL ^ l;
        ((AutoReconnect)object2).AbstractSliderButton = new AbstractSliderButtonUtil((AutoReconnect)object2, ((AutoReconnect)object2).Button.method_46426(), ((AutoReconnect)object2).Button.method_46427() + ((AutoReconnect)object2).Button.method_25364() + 2, ((AutoReconnect)object2).Button.method_25368(), ((AutoReconnect)object2).Button.method_25364(), (Component)Component.method_43470((String)("Delay: " + ((AutoReconnect)object4).decimalFormat.format(((AutoReconnect)object4).numberSetting.getValue()) + "s")), (Double)((AutoReconnect)object2).numberSetting.getValue() / ((AutoReconnect)object2).numberSetting.getMaximum());
        ((IMixinScreen)class_4192).invokeAddRenderableWidget(((AutoReconnect)object2).class_4185_1);
        ((IMixinScreen)class_4192).invokeAddRenderableWidget(((AutoReconnect)object2).Button);
        ((IMixinScreen)class_4192).invokeAddRenderableWidget(((AutoReconnect)object2).AbstractSliderButton);
    }

    @Subscribe
    private void setEventScreenInitialize(EventScreen$Initialize object) {
        long l = longValue_1 ^ 0x745EBDBA9CF7L;
        int n = VoidUtil8.getInt_78();
        AutoReconnect autoReconnect = object2;
        Object object2 = object;
        object = autoReconnect;
        if (n == 0) {
            if (!(((EventScreen)object2).getScreen() instanceof DisconnectedScreen)) {
                return;
            }
            ((AutoReconnect)object).longValue = System.currentTimeMillis();
        }
    }

    private static IdentifierException calcclass_151_207(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_310(byte[] byArray) {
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

    private static String calcString_311(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3C07;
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
            AutoReconnect.listOfString_1[n2] = AutoReconnect.calcString_310(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_499(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AutoReconnect.calcString_311(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_546(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_486(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x25FD;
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
            AutoReconnect.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_487(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = AutoReconnect.calcInt_486(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_547(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_488(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 57;
            case 2 -> 60;
            case 3 -> 22;
            case 4 -> 52;
            case 5 -> 0;
            case 6 -> 43;
            case 7 -> 23;
            case 8 -> 24;
            case 9 -> 63;
            case 10 -> 21;
            case 11 -> 27;
            case 12 -> 18;
            case 13 -> 38;
            case 14 -> 16;
            case 15 -> 4;
            case 16 -> 20;
            case 17 -> 5;
            case 18 -> 47;
            case 19 -> 3;
            case 20 -> 53;
            case 21 -> 41;
            case 22 -> 54;
            case 23 -> 15;
            case 24 -> 59;
            case 25 -> 36;
            case 26 -> 31;
            case 27 -> 14;
            case 28 -> 1;
            case 29 -> 55;
            case 30 -> 61;
            case 31 -> 28;
            case 32 -> 8;
            case 33 -> 51;
            case 34 -> 9;
            case 35 -> 37;
            case 36 -> 11;
            case 37 -> 35;
            case 38 -> 40;
            case 39 -> 32;
            case 40 -> 42;
            case 41 -> 19;
            case 42 -> 25;
            case 43 -> 48;
            case 44 -> 7;
            case 45 -> 2;
            case 46 -> 33;
            case 47 -> 50;
            case 48 -> 34;
            case 49 -> 13;
            case 50 -> 56;
            case 51 -> 12;
            case 52 -> 10;
            case 53 -> 44;
            case 54 -> 62;
            case 55 -> 49;
            case 56 -> 29;
            case 57 -> 26;
            case 58 -> 39;
            case 59 -> 30;
            case 60 -> 45;
            case 61 -> 46;
            case 62 -> 6;
            default -> 58;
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
        AutoReconnect.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_445() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0016\u0001LH\u0001*\u001d\u000e]\u0007|?\u000f\u0014_D";
        objectArray[1] = Long.TYPE;
        AutoReconnect.listOfString_2[1] = "java/lang/Long";
        objectArray[2] = "i#+\u0000dku9)\\~\u007fe:bMzwc?8\u0000\u007fsv=b\u0352";
        objectArray[3] = Integer.TYPE;
        AutoReconnect.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "dpZI-\u0018xjX\u00157\fhi\u0013\u00043\u0004nlII>\u001db,X\u0011:\u0003\u007fq\u0013\u00043\u0004nlII,\u000eygX\tq(}gS\u0013\f\u000eygX\t";
        objectArray[5] = "f.s?\u0007Uf.dc\u000bZ|ed}\u000bO{\u00143\"]";
        objectArray[6] = "C(&qRe_2$-HqO1o<LyI45qI}\\6o\u016a";
        objectArray[7] = "\u0014@k\b<X\u0014@|T0W\u000e\u000b|J0B\tz.\u0013`";
        objectArray[8] = "61C]X-61T\u0001T\",zT\u001fT7+\u000b\u0001G\u0007";
        objectArray[9] = "m\u0000\u0007Wj\fq\u001a\u0005\u000bp\u0018a\u0019N\u001at\u0010g\u001c\u0014Wq\u0014r\u001eN\u001cn\u001cl\u0006\u0013W\u007f\u0018o\u0017N\u039b";
        objectArray[10] = "Z[\u007f6.6Z[hj\"9@\u0010ht\",Ga?){j";
        objectArray[11] = "aW`2N\u001faWwnB\u0010{\u001cwpB\u0005|m&)\u0015G";
        objectArray[12] = "`=\u0010Jj<`=\u0007\u0016f3zv\u0007\bf&}\u0007PU?`*;\b\u0005t&QlVP6";
        objectArray[13] = "1KAU\u000fo1KV\t\u0003`+\u0000V\u0017\u0003u,q\u0001JZ3{MY\u001a\u0011u\u0000\u0019\rOR";
        objectArray[14] = Void.TYPE;
        AutoReconnect.listOfString_2[14] = "java/lang/Void";
        objectArray[15] = "p\ro\u0018\u0012Wl\u0017mD\bC|\u0014&U\u000fPzQ{S\u0014Vv\u0011o\u00183Gk\u000baX\u0007";
        objectArray[16] = ")\u001b)s|\u0002\"\u00148<\u001d\f)\u001f<f";
        objectArray[17] = "*\u0017O\b.\u001b6\rMT4\u000f&\u000e\u0006E0\u0007 \u000b\\\b=\u001e,K]R5\u00026KGD6\u000b&\u0011[\b\f\u0002$\u001cMT\u0015\u00005\u0010\\";
        objectArray[18] = "L1Ej\\kG>T%!sT9]l";
        objectArray[19] = "l\u0010\u007fX\u0014\u001fl\u0010h\u0004\u0018\u0010v[h\u001a\u0018\u0005q*:FMG";
        objectArray[20] = "u=n\u001e\u001emi'lB\u0004yy$'S\u0000q\u007f!}\u001e\rhsa|D\u0005tiafR\u0006}y;z\u001e<t{6lB!}i<hW\t";
        objectArray[21] = "\u0010D\n\u001abf\u000eL\u0010U\u0005g\u001fW\u001d\u000f#a";
        objectArray[22] = "qhe9K\rqhreG\u0002k#r{G\u0017lR$%\u0013T";
        objectArray[23] = "N7|cd#P?f,\u0006?W\"";
        objectArray[24] = "\u0013J\u001c*]\u0017\u0018E\re7\u0014\fI\u0006.";
        objectArray[25] = Double.TYPE;
        AutoReconnect.listOfString_2[25] = "java/lang/Double";
        objectArray[26] = Boolean.TYPE;
        AutoReconnect.listOfString_2[26] = "java/lang/Boolean";
        objectArray[27] = "\t(]1\n-\u00061_~`<\u0000 F1H\u001f\f;F1P";
        objectArray[28] = "59+\\k^)#)\u0000qJ9 b\u0011uB?%8\\x[3e)\u0004|E.8b\u0011uB?%8\\jH(.)\u001c7n,.\"\u0006JH(.)\u001c=i/\" \u0016[^.?#\u001cj";
        objectArray[29] = "]\u0003w\\FlA\u0019u\u0000\\xQ\u001a>\u0011[kW_c\u0017@m[\u001fw\\zl_\u0013u\u0000g|F\u0005y\u001cS";
        objectArray[30] = "\u0012\u001cQJ)t\u0019\u0013@\u0005Im\u0015\u001fBY";
        objectArray[31] = "p\u00016\bQ\u001dl\u001b4TK\t|\u0018\u007fEO\u0001z\u001d%\bB\u0018v]0E@\rl\u0000>TPFx\u00068\bj%v\u000b8Hp\u000bm\u00164H";
        objectArray[32] = "L4,E,?L4;\u0019 0V\u007f;\u0007 %Q\u000ek]u";
        objectArray[33] = "\u001b|\u0012\f.V\u001b|\u0005P\"Y\u00017\u0005N\"L\u0006FU\u0013s";
        objectArray[34] = "\u0012yaG\u000f5\u0012yv\u001b\u0003:\b2v\u0005\u0003/\u000fC&\\U";
        objectArray[35] = " ^?t\"'<D=(83,Gv9<;*B,t1\"&\u0002\u001f6?0.@+";
        objectArray[36] = "k\boZ\u000b\u0015w\u0012m\u0006\u0011\u0001g\u0011&\u0017\u0016\u0012aT{\u0011\r\u0014m\u0014oZ;\u000fk\u0016m\u0015\u00173a\u000e|\u001d\u0017\u0007";
        objectArray[37] = "\u0005D\u001e.\u0002\u000f\u000eK\u000fan\f\u0000I\r.B";
        objectArray[38] = "\u0015>,s\fz\t$./\u0016n\u0019'e>\u0012f\u001f\"?s\u001f\u007f\u0013b-8\u001f{\u000f>.s\u0013`\u001e9'8PB\u0015(>1\u001bL\u001b8.:\u0011}\u0003";
        objectArray[39] = "\u0004O-OM@\u0018U/\u0013WT\bVd\u0002S\\\u000eS>O^E\u0002\u0013,\u0004^A\u001eO/ORZ\u000fH&\u0004\u0011x\u0004Y?\rZ";
        objectArray[40] = "\u0015D\u007f^\u001e\\<}cD\u001c\u0000&isGW\u0011!zu\u0002\n\u0017:|yB\u001e\\\u001dmdX\u0010\u001c)3";
        objectArray[41] = "\u001a\u007fl\u0001`\u0004\u0006en]z\u0010\u0016f%L~\u0018\u0010c\u007f\u0001{\u001c\u0005a%\u03b5";
        objectArray[42] = "\u001f#[\u001er5\u001f#LB~:\u0005hL\\~/\u0002\u0019\u001e\u0002+";
        objectArray[43] = "Yuha1\u000fEoj=+\u001bUl!,/\u0013Si{a\"\n_)j9&\u0014Bt!=&\u0014Rb}a\u0006\fSi{\u001d&\u0014Rb}\u001c \bSba";
        objectArray[44] = "UMbk[*IW`7A>YT+&E6_QqkH/S\u0011c H+OM`kD0^Ji \u0007\u000bUXb)L>XS`\bF;OS`";
        objectArray[45] = "_;O\u001fK^_;XCGQEpX]GDB\u0001\u000f\u0000\u0014";
        objectArray[46] = "\\'u=\u0004\u0001\\'ba\b\u000eFlb\u007f\b\u001bA\u001d7 P";
        objectArray[47] = "\u0010S)xa}\u0010S>$mr\n\u0018>:mg\ridg=&";
        objectArray[48] = "\u000f\n[b\u0001\u007f\u0013\u0010Y>\u001bk\u0003\u0013\u0012/\u001fc\u0005\u0016Hb\u0012z\tVn9\u0000b\u0005\nt-\u0010a!(u";
        objectArray[49] = "\u0014\u00119WR\u0003\u001f\u001e(\u0018.\u001a\u0010\u001e.T\u0010\n";
        objectArray[50] = "Uv\rX\u0004J\u0015.\r\u0011c\u0105itZ@\u0012U\u00114\u0002@[";
        objectArray[51] = "L6\u001a:Yl\u001c4\u001a{gs\u001e!\u0011m\u000bAI`J4[\u0016I:\nw\u0006'\u0018c\u0015ig";
        objectArray[52] = "Y\u0010j\u0010?|_N{\u000f\\\u04ac\"\u0014v\t?fNKp\u00016\u001c";
        objectArray[53] = "7)][m0,zE\u0010\u0012q>rILUaWvQYxv&&[\u001bt\u000f7)][m0,zE\u0010\u0012";
        objectArray[54] = "fK\u0007/C\u0015$EX$:\u0015uVZ:V'#\u0014\nb\u0005p$\u0011V#\u0003\u000f'UT!:\u0016#@\u00031[H`F\u0006]E\u0011)\u0016V3@\n$\u001b:`D\f\u007f\u0013]\"X\u001ev*[<Y\u0013bF\u0004:Q\u001a\u0018UG2\u0000\u000f%L\u0002a\u0000p)Q\u0004>\u0005@(KT::";
        objectArray[55] = "3\u0002\u0013[x!c\u0000\u0013\u001aF>a\u0015\u0018\f*\f0WDP~[3\u0010\u0014\u0005vep\f\u001c\u0012Fkq\u0007\u0019\u001a8k~\u000b\u0012kw`5\u0013\u001e\r|$a\u000bx";
        objectArray[56] = "!By;*O>\u00031~KD0O\u0018l1F0UC;pG#\n<84E!3";
        objectArray[57] = ":kKk\u0016\n)=\\ql\u0002=-pg\b\u0010=QD>\u0011\u001f1iAsUUP";
        objectArray[58] = "H\"\r(\n3O8\tvxx#$Sw\u0000&St\rm\u0017TOs\u000fh\n$\u001f-\u0015\u007fx";
        objectArray[59] = "\u0003\u0014=\u001dBt\n@8Osw\u0002V1\u0010\u001fES\u0016aIs(\bQ,\u0016ByQN2w";
        objectArray[60] = "kzk}Ny,a36<RSEE\rEswn|c\u0002h/%";
        objectArray[61] = "DohhF\n\u0014mh)x\u0015\u0016xc?\u0014'A98eEpD}o6HN\u0007ag!xA\u0000:`gH@\u001ajdX";
        objectArray[62] = "y]vT(~k\u0006i\u0014Fo\u0014\u000b?K>1d[aQ)Cx\\cT43(\u0002yCF";
        objectArray[63] = "Ik7q6jB/ciPi\u0015,nl<[Dn20k\fB7uv1=\u0013njhP6\u001f+sjagF4m\u000ba7A*hmjs\u00152\u000e";
        objectArray[64] = "+*\u0018{\u000316t\u0010k\u007f$4(\rx\u0016(\r&\rh\u0012N2.\nv\u0005\"m(\u0002\u007f\u007f";
        objectArray[65] = "\u007fC8i%!u\u0010niIxlM{{5~j lo4us\\fx*h\u0010";
        objectArray[66] = "\u001a\u0002\u0002aR\u001fKYI=*\u0236$\u000f\u0006pMICM\u001abDp";
        objectArray[67] = "ai{o\"1j-/wD2=.\"r(\u0000ll~.}Wo9)%z-?;)dD";
        objectArray[68] = "\r\"2\u0015i\u0007\u0016q*^\u0016T\n`1\u000b{f\u0004y&\u0002\u0016X\be1\u0016g\b\u0002'=o";
        objectArray[69] = "^xWLy\u0019\u001e W\u0005\u001e\u054ebyUV._\u0018)WVo";
        objectArray[70] = "\u0005\rFmH\u001eEUF$/\u017f9\nC|\u0012\u0005_NK{R";
        objectArray[71] = "OMH# DJVE.LO]P\u0019x }\n\u001dD'LF\u000bK\u0001m<\u0016UQ\u0016\u001f3K\u0001\u0010\u0015q6P\f\u001dy";
        objectArray[72] = "?L9%\u001b1oN9d%.m[2rI\u001c<\u0019n/\u001bK:@)hDzk\u00196v%";
        objectArray[73] = "r\u0006\u0000\u0002,!0\u001a\u0012\u000b\u0015(.\u0015\u0018\tB}pFEey}(\u0000\u000e\u0015)#2\u0017";
        objectArray[74] = "@jTE6~_0NDT+E!@K(EHkXP5}M&\u001c\u001aT)\u0019<]P$yG&J\"";
        objectArray[75] = "qgU.\u0015E-#\u001btiZ\u007f!i+\u0004P\u007f;X4iZqd_#QP\"2_O";
        objectArray[76] = "Gf6\f\u0005XZ8>\u001cyYVg:\u000f>I?b&\u0001\u001a]S= \t\u0013'Gf6\f\u0005XZ8>\u001cy";
        objectArray[77] = "E\u001d& d\u0018\u0005E&i\u0003\u02f6y\u00124o`_I\u0013.?d`";
        objectArray[78] = "\u0011\n^\u0017y\u0018\u0012QR\u0015\u0006\r\u0012\u0017L\u001dj?FS\u001cG<h@\u0012@\u00146V\u0003\u000eH\u0003\u0006\u0006\u001e\u0019A\u0005v\u0005E\u0015Cz";
        objectArray[79] = "\\h3yxGO=3l\nWYj4do[Y}'m\nVZy$p{\u0006P;(\ti_Bq<xz\nBdN";
        objectArray[80] = "{+!K!\rs-*J\u0018\by1(Nu s#\u0015@~\u0005r5&G|\u0004@.#Bu\u0015\u001f*/QqX$0.Btiz/3D)R`. A\u0018";
        objectArray[81] = "g4\u001bPbIa`\u0017\u0019\u0019\\zd\u0019\u0007N\u000b#7Eke\u000f}2\u0006\u0010c[q{";
        objectArray[82] = "&\u000f\u001a=7\u0006-KN%Q\u0005zHC =7+\n\u001f|n`-SX:0Q|\nG$QZpO^&`\u000b)P@G`[.NE!k\u001fzV#";
        objectArray[83] = ">j\t\u0005*N9q\u0015\u0018SL$d\b\u001f>0rpY\u0018l\u0000sj\t\u001cS";
        objectArray[84] = "\u0015\n k\f>KI&n`:\u001eM*5\f\bI\u000btb[_\u001f\u000f&8Q9\u0016[#j`";
        objectArray[85] = "<K\u000b\u0014kA|\u0013\u000b]\f\u03aa\u0000\u0013\u0007U4]=\u000f\bZ~";
        objectArray[86] = "I0T\fR\u0013\u0017sR\t>\u0017Bw^RR%\u00166\u0006\n>N\u0014g@\fAMPeB5\u000f\t\u0011h\u0001\u0005\u000e\u0013Al>";
        objectArray[87] = "\u007fU?\u0006|4/W?GB+-B4Q.\u0019z\u0003o\brNzY/K#\u007f+\u00000UB";
        objectArray[88] = "\u0016g&~L\u0017\u001c4p~ U\u0014ax{M/\u00134bwA\u0017\u0016y&= N\u0018g|\u007fL\u0011\u001eou\u0005";
        objectArray[89] = "%\u001b\u0011\u0017\u000evu\u0019\u0011V0iw\f\u001a@\\[&NF\u001d\t\f \u0017\u0001ZQ=qN\u001eD0=aN\u0019\u0018\u0000<{\u001e\u001d'";
        objectArray[90] = "=\fQ^aJ?[\u0005\r\u001b\u01f6\u0007\u000e\t\u0018fG6_P\u0007x&";
        objectArray[91] = "^\u0011%f){T\u0006;{Ja^\u001c$\n 7N\u001e92%z\nTX";
        objectArray[92] = "55P|fgv)XkV<g0\\u:\u000e6w\u0000-nYfw[j$)6)A}V7k>Qm&402S\u0012";
        objectArray[93] = "iB_|b#bSYl_3~B[l#$ivWk#(uBA\u0017$pl\u0016Qz$yr\u0014:&$wp\u0012\n'>'t-";
        objectArray[94] = "\u0005zM^Er\u000fmSC&n\u0001|v_VrhfQQEt\u00049WYL\u000e";
        objectArray[95] = "W,=rj|\u0017t=;\r\u01dekperjfPo?hk";
        objectArray[96] = "\u000fNLGHN_LL\u0006vQ]YG\u0010\u001ac\n\u0018\u001cJF4\nB\\\n\u0017\u0005[\u001bC\u0014v\u0005K\u001bDHF\u0004QK@w";
        objectArray[97] = "7Ala@\u0019w\u0019l('\u0273\u000b\u0007in\u0018^l\u001ffk\u001a";
        objectArray[98] = "<>\u0011t*\u0019?e\u001dvU\f?#\u0003~9>h`](oi.b\u0005\".\u0012(6\tkU\u00073-\u000ef%\u0004h!\f\u0019";
        objectArray[99] = "\u0018\u00195\t\u0014r\u001aNaZn\u04d3\"\u001bmO\u0013\u007f\u0013J4P\r\u001e";
        objectArray[100] = "L'\u0015#[bJs\u0019j wQw\u0017tw \b$J\u0018\\$V!\bcZpZh";
        objectArray[101] = "\u0013J\u0014\u0013\u0005L\u001dX\raU\u0000WL\u001d\u0007B!LS\u001d$_\u0019IW\u000ba\u0007\u0011M\u000b\u0013\u0007C\u0019JKp";
        objectArray[102] = "y;C1\u0007,)9Cp93+,HfU\u0001zn\u0014;\u0006V|7S|Xg-nLb9";
        objectArray[103] = "T9G\u000b[\u000eGlG\u001e)\u0010Z,\u007f\u0012Y\u001eR-_{J\u0001Y-\u0001BGOF(:";
        objectArray[104] = "\u000bloiW\u0001K4o 0\u01707oxdW@P-dv^";
        objectArray[105] = "o\u0010|8$@.\u0012e:_]t\u001ejl\"Br~vc$LfCnk!I\u001fO|><\u0019/Nfn8&";
        objectArray[106] = "N\u007fI\u0000r+D&P\u0014\u001dx\u0018:i\u0004gz\u0018 2S&{\u000b\u007fMPby\tF";
        objectArray[107] = "\u0019lR\u000fNQY4RF)\u0133%1R\u0003Y[T\"\u0007\u0003L";
        objectArray[108] = "|l/\tzV{w3\u0014\u0003IzQ&\u0018lLlaA\u0016bKbw-IdCk\r";
        objectArray[109] = "nW\u001aN)R.\u000f\u001a\u0007NCRT\u001cQ)\u0011,\b\u0002Cu*o\u0006\u001dXuT3\u0018\u000f\u0004N";
        objectArray[110] = "\u001aw0xn;Z/01\t2&v2b9}\\&0bx";
        Object[] objectArray2 = objectArray;
        objectArray[111] = "v<gsQna1p3`7zA}0\nk} #s\fn";
    }

    private static Class calcClass_392(long l, long l2) {
        Class<?> clazz = null;
        int n = AutoReconnect.calcInt_488(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AutoReconnect.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1176(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1177(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1178(long l, long l2) {
        int n = AutoReconnect.calcInt_488(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AutoReconnect.calcClass_392(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AutoReconnect.calcClass_392(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AutoReconnect.calcField_1176(clazz3, string2, clazz2)) != null) {
                    AutoReconnect.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AutoReconnect.calcField_1177(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AutoReconnect.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AutoReconnect.calcClass_392(1142156604093444L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1176(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1177(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1178(long l, long l2) {
        int n = AutoReconnect.calcInt_488(l, l2);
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
                clazz3 = AutoReconnect.calcClass_392(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AutoReconnect.calcClass_392(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AutoReconnect.calcMethod_1176(clazz, string, clazz2, n2, classArray2)) != null) {
                        AutoReconnect.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AutoReconnect.calcClass_392(1142156604093444L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AutoReconnect.calcMethod_1177(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AutoReconnect.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AutoReconnect.calcClass_392(1142156604093444L, 0L);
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

    private static MethodHandle calcMethodHandle_392(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == 'u' || c == 'y' || c == '\u00e5') {
                field = AutoReconnect.calcField_1178(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AutoReconnect.calcMethod_1178(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_500(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AutoReconnect.calcMethodHandle_392(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_548(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AutoReconnect.class, "calcObject_499", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AutoReconnect.class, "calcInt_487", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(AutoReconnect.class, "calcObject_500", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

