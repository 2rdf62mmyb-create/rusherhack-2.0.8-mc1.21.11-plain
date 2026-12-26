/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ComponentContents;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.AntiSpamMode;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil7;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class ClientboundSystemChatPacketUtil2
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final BooleanSetting booleanSetting_2;
    private final EnumSetting<AntiSpamMode> enumSetting;
    private final BooleanSetting booleanSetting_3;
    private final NumberSetting<Long> numberSetting;
    private final TextConfiguration textConfiguration;
    private final TextConfiguration textConfiguration_1;
    private final BooleanSetting booleanSetting_4;
    private final HashMap<String, Integer> hashMap;
    private final TextConfiguration textConfiguration_2;
    private final StringSetting stringSetting;
    private final BooleanSetting booleanSetting_5;
    private final VoidUtil7 voidUtil7;
    private final VoidUtil7 voidUtil7_1;
    private final NumberSetting<Integer> numberSetting_1;
    private final NumberSetting<Integer> numberSetting_2;
    private final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final VoidUtil7 voidUtil7_2;
    private final BooleanSetting booleanSetting_8;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final long[] listOfLong_1;
    private static final Long[] listOfLong_2;
    private static final Map map_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private void setBool_26(boolean bl) {
        long l = longValue ^ 0x51F9A4F439A9L;
        String string = PlayerInfoUtil.getString_4();
        boolean bl2 = bl;
        ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil2 = this;
        if (string == null) {
            if (bl2) {
                ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil22 = clientboundSystemChatPacketUtil2;
                ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil23 = clientboundSystemChatPacketUtil2;
                VoidUtil7 voidUtil7 = clientboundSystemChatPacketUtil23.voidUtil7_1;
                TextConfiguration textConfiguration = clientboundSystemChatPacketUtil22.textConfiguration_2;
                textConfiguration.write(voidUtil7);
                ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil24 = clientboundSystemChatPacketUtil22;
                VoidUtil7 voidUtil72 = clientboundSystemChatPacketUtil2.voidUtil7;
                TextConfiguration textConfiguration2 = clientboundSystemChatPacketUtil24.textConfiguration_1;
                textConfiguration2.write(voidUtil72);
                ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil25 = clientboundSystemChatPacketUtil23;
                VoidUtil7 voidUtil73 = clientboundSystemChatPacketUtil2.voidUtil7_2;
                TextConfiguration textConfiguration3 = clientboundSystemChatPacketUtil25.textConfiguration;
                textConfiguration3.write(voidUtil73);
            }
            ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil26 = clientboundSystemChatPacketUtil2;
            ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil27 = clientboundSystemChatPacketUtil2;
            VoidUtil7 voidUtil7 = clientboundSystemChatPacketUtil27.voidUtil7_1;
            TextConfiguration textConfiguration = clientboundSystemChatPacketUtil26.textConfiguration_2;
            textConfiguration.read(voidUtil7);
            ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil28 = clientboundSystemChatPacketUtil27;
            VoidUtil7 voidUtil74 = clientboundSystemChatPacketUtil2.voidUtil7;
            TextConfiguration textConfiguration4 = clientboundSystemChatPacketUtil28.textConfiguration_1;
            textConfiguration4.read(voidUtil74);
            ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil29 = clientboundSystemChatPacketUtil26;
            VoidUtil7 voidUtil75 = clientboundSystemChatPacketUtil2.voidUtil7_2;
            TextConfiguration textConfiguration5 = clientboundSystemChatPacketUtil29.textConfiguration;
            textConfiguration5.read(voidUtil75);
        }
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x1C5AA662E70EL;
        return this.enumSetting.getDisplayValue();
    }

    private /* synthetic */ boolean lambda$new$0() {
        long l = longValue ^ 0xAE9248C638BL;
        return ((AntiSpamMode)((Object)this.enumSetting.getValue())).equals((Object)AntiSpamMode.IGNORE);
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x144A4D8B041DL;
        this.setBool_26((3 ^ 3) != 0);
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive var1_5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[DOLOOP], 6[UNCONDITIONALDOLOOP]], but top level block is 7[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    private /* synthetic */ void lambda$onChatReceive$2(String object3) {
        long l = longValue ^ 0x7FC142BED3F5L;
        ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil2 = object4;
        Object object4 = object3;
        Object object5 = object3 = clientboundSystemChatPacketUtil2;
        long cfr_ignored_0 = 0x3E32356C9B719D68L ^ l;
        super.setString("lowered frequency");
        ((ClientboundSystemChatPacketUtil2)object5).hashMap.computeIfPresent((String)object4, (object, object2) -> {
            long l = longValue ^ 0x6629A1D09AE8L;
            String string = object;
            object = object2;
            object2 = string;
            return Math.max((Integer)object - (3 >> 1), 3 >> 2);
        });
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventAddChat(EventAddChat var1_1) {
        var2_2 = ClientboundSystemChatPacketUtil2.longValue ^ 132567426338933L;
        var4_3 = PlayerInfoUtil.getString_4();
        var5_4 = this;
        if (!((Boolean)var5_4.booleanSetting_3.getValue()).booleanValue()) {
            return;
        }
        var14_5 = var1_1.getChatComponent();
        var13_6 = ChatUtils.stripFormatting(var14_5.getString().toLowerCase());
        var7_7 = (IMixinChatComponent)Globals.Minecraft.gui.method_1743();
        var8_8 = var7_7.getAllMessages();
        v0 = var9_9 = 3 ^ 3;
        while (v0 < var8_8.size() && var9_9 < (Integer)var5_4.numberSetting_2.getValue()) {
            block9: {
                block12: {
                    block14: {
                        block13: {
                            block11: {
                                v1 = var8_8.get(var9_9).content();
                                var10_11 = v1.method_10855();
                                var11_12 = ChatUtils.stripFormatting(v1.getString().toLowerCase());
                                5 >> 2;
                                v2 /* !! */  = var10_11;
                                if (var4_3 != null) break block11;
                                if (v2 /* !! */ .isEmpty()) break block12;
                                v3 = var10_11;
                                v2 /* !! */  = v3.get(v3.size() - (3 & 5));
                            }
                            var6_10 = (Component)v2 /* !! */ ;
                            v4 = ChatUtils.stripFormatting(var6_10.getString().toLowerCase());
                            if (var4_3 != null) break block13;
                            if (v4 == null) break block12;
                            v4 = this;
                        }
                        522487179956283065L ^ var2_2;
                        v5 = v4.startsWith(" [x");
                        if (var4_3 != null) break block14;
                        if (v5 == 0) break block12;
                        v5 = this.endsWith("]");
                    }
                    if (var4_3 != null) ** GOTO lbl53
                    if (v5 == 0) break block12;
                    try {
                        var12_13 = Integer.parseInt(this.substring(3, this.length() - (3 & 5)));
                        v5 = 5 >> 3;
lbl53:
                        // 2 sources

                        v6 = var11_12;
                        v7 = var11_12 = v6.substring(v5, v6.length() - this.length());
                        break block9;
                    }
                    catch (NumberFormatException var15_14) {
                        8465701576276570293L ^ var2_2;
                        v8 = new Object[3 >> 1];
                        v8[3 & 4] = var15_14;
                        var5_4.logger.error("Failed to parse counter: " + this, v8);
                    }
                }
                v7 = var11_12;
            }
            if (v7.equalsIgnoreCase(var13_6) || var4_3 != null) {
                block10: {
                    ++var12_13;
                    var6_10 = MutableComponent.method_43477((net.minecraft.network.chat.ComponentContents)var14_5.method_10851());
                    var6_10.method_10862(var14_5.method_10866());
                    this = var14_5.method_10855().iterator();
                    v9 = this;
                    while (v9.hasNext()) {
                        var15_15 = (Component)this.next();
                        if (var4_3 == null) {
                            v9 = this;
                            var6_10.method_10852(var15_15);
                            continue;
                        }
                        break block10;
                    }
                    7898268565821995036L ^ var2_2;
                    v10 = new Object[2];
                    v10[3 ^ 3] = ChatFormatting.GRAY;
                    v10[5 >> 2] = var12_13;
                    var6_10.method_27693(String.format(" %s[x%s]", v10));
                    var1_1.setChatComponent(var6_10);
                    var8_8.remove(var9_9);
                    RusherHackAPI.schedule((Runnable)LambdaMetafactory.metafactory(null, null, null, ()V, invokeRefreshTrimmedMessage(), ()V)((IMixinChatComponent)var7_7));
                }
                return;
            }
            v0 = ++var9_9;
        }
    }

    private void setString(String object) {
        block0: {
            long l = longValue ^ 0x650BDE7959FBL;
            ClientboundSystemChatPacketUtil2 clientboundSystemChatPacketUtil2 = object2;
            Object object2 = object;
            object = clientboundSystemChatPacketUtil2;
            if (!((Boolean)((ClientboundSystemChatPacketUtil2)object).booleanSetting_2.getValue()).booleanValue()) break block0;
            ChatUtils.print((String)object2);
        }
    }

    /*
     * Unable to fully structure code
     */
    public ClientboundSystemChatPacketUtil2() {
        block4: {
            var1_1 = ClientboundSystemChatPacketUtil2.longValue ^ 79589884106777L;
            414792123323624458L ^ var1_1;
            73384027913963059L ^ var1_1;
            super("AntiSpam", "Remove spam from chat", ModuleCategory.CHAT);
            v0 = this;
            6214177796352779483L ^ var1_1;
            this.enumSetting = new EnumSetting<AntiSpamMode>("Mode", AntiSpamMode.HIDE);
            v1 = this;
            2356835461958184191L ^ var1_1;
            v0.booleanSetting_2 = new BooleanSetting("Debug", 3 >> 2).setHidden((boolean)(4 ^ 5));
            v2 = this;
            7736853831324073078L ^ var1_1;
            6355717228907675074L ^ var1_1;
            this.stringSetting = new StringSetting("Command", "ignore").setVisibility((BooleanSupplier)LambdaMetafactory.metafactory(null, null, null, ()Z, lambda$new$0(), ()Z)((ClientboundSystemChatPacketUtil2)this));
            8288613503328375775L ^ var1_1;
            2512052493742267728L ^ var1_1;
            v3 = this;
            v4 = this;
            v5 = this;
            1532465007508647798L ^ var1_1;
            v5.booleanSetting = new BooleanSetting("Exclusions", (boolean)(3 & 5));
            v6 = this;
            6700959626311796797L ^ var1_1;
            v4.booleanSetting_5 = new BooleanSetting("Friends", (boolean)(3 & 5));
            v7 = this;
            4739058548794053018L ^ var1_1;
            v6.booleanSetting_6 = new BooleanSetting("Whispers", (boolean)(4 ^ 5));
            v8 = this;
            5832051234640424867L ^ var1_1;
            v4.booleanSetting_3 = new BooleanSetting("Combine", (boolean)(4 ^ 5));
            v9 = this;
            2933090804831478921L ^ var1_1;
            4838413529821706864L ^ var1_1;
            906075176496605770L ^ var1_1;
            v4.numberSetting_2 = new NumberSetting<Integer>("Depth", 50, 5 >> 2, 100);
            v10 = this;
            6991333145478209393L ^ var1_1;
            v4.booleanSetting_7 = new BooleanSetting("Frequency", 3 >> 2);
            v11 = this;
            5597797493735774423L ^ var1_1;
            5868607528435437288L ^ var1_1;
            v4.numberSetting_1 = new NumberSetting<Integer>("Messages", 5, 3 >> 1, 20);
            v12 = this;
            4885619946910820879L ^ var1_1;
            1694847459856202950L ^ var1_1;
            7779573116055738264L ^ var1_1;
            v4.numberSetting = new NumberSetting<Long>("Time", 10L, 1L, 60L);
            v13 = this;
            8088386807160674278L ^ var1_1;
            v4.booleanSetting_4 = new BooleanSetting("Blacklist", (boolean)(2 & 5));
            v14 = this;
            1793355446401491392L ^ var1_1;
            v4.booleanSetting_1 = new BooleanSetting("Words", (boolean)(4 ^ 5));
            v15 = this;
            7659833276882768127L ^ var1_1;
            v4.booleanSetting_8 = new BooleanSetting("Regex", 5 >> 2);
            v16 = this;
            v4.hashMap = new HashMap<K, V>();
            v17 = this;
            v4.voidUtil7_1 = new VoidUtil7();
            v18 = this;
            v3.voidUtil7 = new VoidUtil7();
            v19 = this;
            v3.voidUtil7_2 = new VoidUtil7();
            3860405308158360461L ^ var1_1;
            var4_2 = TextConfiguration.createConfiguration(BlockReference.calcString_20("6\u0000#\u0007$\u001e6\u0003"), "exclusions");
            v3.textConfiguration_2 = var4_2.allowNewLines();
            7933359036181993230L ^ var1_1;
            var7_3 = TextConfiguration.createConfiguration(BlockReference.calcString_20("6\u0000#\u0007$\u001e6\u0003"), "wordblacklist");
            this.textConfiguration_1 = var7_3.allowNewLines();
            2466584080226724844L ^ var1_1;
            var10_4 = TextConfiguration.createConfiguration(BlockReference.calcString_20("6\u0000#\u0007$\u001e6\u0003"), "regexblacklist");
            this.textConfiguration = var10_4.allowNewLines();
            v20 = new Setting[5 >> 2];
            v20[3 >> 2] = this.booleanSetting_5;
            this.booleanSetting.addSubSettings(v20);
            v21 = new Setting[2];
            v21[3 >> 2] = this.numberSetting_1;
            v21[5 >> 2] = this.numberSetting;
            this.booleanSetting_7.addSubSettings(v21);
            v22 = new Setting[2];
            v22[3 >> 2] = this.booleanSetting_1;
            v22[3 >> 1] = this.booleanSetting_8;
            this.booleanSetting_4.addSubSettings(v22);
            v23 = PlayerInfoUtil.getString_4();
            v24 = new Setting[3 >> 1];
            v24[2 & 5] = this.numberSetting_2;
            this.booleanSetting_3.addSubSettings(v24);
            var3_5 = v23;
            7508153910397225464L ^ var1_1;
            v25 = new Setting[8];
            v25[3 >> 2] = this.enumSetting;
            v25[2 ^ 3] = this.booleanSetting_2;
            v25[2] = this.stringSetting;
            v25[3] = this.booleanSetting;
            v25[4] = this.booleanSetting_6;
            v25[5] = this.booleanSetting_3;
            6909457274060924311L ^ var1_1;
            v25[6] = this.booleanSetting_7;
            7032613716293379629L ^ var1_1;
            v25[7] = this.booleanSetting_4;
            this.registerSettings(v25);
            v26 = new String[4];
            5769619679737516880L ^ var1_1;
            v26[3 ^ 3] = "John200410";
            6604584227470326153L ^ var1_1;
            v26[3 >> 1] = "RusherB0T";
            7769127750962746685L ^ var1_1;
            v26[2] = "LolRiTTeRBot";
            302098842036266981L ^ var1_1;
            v26[3] = "ux1";
            this.voidUtil7_1.list.addAll(Arrays.asList(v26));
            var13_6 = this;
            var16_7 = var13_6.textConfiguration_2;
            v27 = ((Configuration)var16_7).getFile().exists();
            if (var3_5 != null) break block4;
            if (!v27) ** GOTO lbl-1000
            var19_8 = this;
            var22_9 = var19_8.textConfiguration_1;
            v27 = ((Configuration)var22_9).getFile().exists();
            if (var3_5 != null) break block4;
            if (v27) {
                var25_10 = this;
                var28_11 = var25_10.textConfiguration;
                v27 = ((Configuration)var28_11).getFile().exists();
                if (var3_5 == null) {
                    ** if (v27) goto lbl-1000
                } else {
                    ** GOTO lbl326
                }
            }
            ** GOTO lbl-1000
lbl326:
            // 2 sources

            break block4;
lbl-1000:
            // 3 sources

            {
                v27 = true;
                ** GOTO lbl334
            }
lbl-1000:
            // 1 sources

            {
                v27 = false;
            }
        }
        var13_6.setBool_26(v27);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block26: {
            block25: {
                block24: {
                    block23: {
                        block22: {
                            block21: {
                                ClientboundSystemChatPacketUtil2.longValue = VectorUtil.calcUtil3_2(-1850790046862077247L, 18528094640717343L, MethodHandles.lookup().lookupClass()).calcLong_10(219892774059049L);
                                ClientboundSystemChatPacketUtil2.listOfObject = new Object[200];
                                ClientboundSystemChatPacketUtil2.listOfString_2 = new String[200];
                                ClientboundSystemChatPacketUtil2.doVoid_548();
                                ClientboundSystemChatPacketUtil2.map = new HashMap<K, V>(13);
                                var22 = ClientboundSystemChatPacketUtil2.longValue ^ 68320478378144L;
                                var24_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                                v0 = SecretKeyFactory.getInstance("DES");
                                v1 = new byte[8];
                                v2 = v1;
                                v1[0] = (byte)(var22 >>> 56);
                                for (var25_2 = 1; var25_2 < 8; ++var25_2) {
                                    v2 = v2;
                                    v2[var25_2] = (byte)(var22 << var25_2 * 8 >>> 56);
                                }
                                var24_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                                var31_3 = new String[41];
                                var29_4 = 0;
                                var28_5 = "[\u00d7\u0092$2\u0095\u00ce\u00bb\u00a6\\<\u0015\u0081\u000b'A\u0010\u00dc\u00e8\u00f5\u00b9zj\u0004\u0010\u00e3Y\u00ec;\u00e7`\u001eH4\u00c4O\u00a5\u007f7\u0013z@\u00c0\u00e7\u00156%\u00e4\u00b2O\u001a\u0014\u0017\u0017\u00ed\u008e\u00ab-\u001c\u0004\u00aaZ\u007f\u00ab^\u00ef\u00a1\u00aa\u00a7D\u00121\u000b\u001d\u00c1\u00bcCyA\u0087_\u00e2\u00c2\u0087\u00bes\u0085d\u00ae\u00bc\u00a2\u008f\u00b8\u0002\u00da-\u00e3\u00e8t$\u00ae\u00e1\u00f46\u00bf\u0018(\u00edOi1(\r\u00a0ZFO\u00d5\u0001\u00fd\u00f2L\u00d8\u009d\u00dcD\u0089\u00e0\u0007}\u00af\u00e4u(p\u00e0!\u00b5\u0005\u00f0\u0088q?\u00a7\u0092\u00f2F\u0010\u00e4\u0013u\u008d \u00deI\u00e7+\u00f1\fD84\u00f4\u00af\u0010V\u00e22\u00e9\u00ba^\u00ee\u00e03\u0015xt\u0018\u0006^\u0095 \u00eag2\u0093\u009eM\u008ch\u00faB\u0096\u00cf6\u00b5f\u00fd/\u00a3\u00f5>\u00886K,+?\u00e9\u00c7N\u009f_\u00de\u0018\u00f7\u009d\u00c4\u0015l\u0017\u00b2y\u008a2u\u00e7\u00d4\u00b1\u0088\u00d92\u0095\u0012\u00e2\u00f9w8\u00c4\u0018\u0093\u00a0\u0090w\u00e7z\u00b3\u0005#\u0007\u00b9\u00b9\u009bRe\u00aa)\u00b7H\u00ba\u0000z\u0095E\u0010\u00f5|\u0084\u0081\u008f\u00f2\u00a8=m2\u00b0\u0014\u0084\u009d\u00ce\u0007 \u0086IiL \u0012\u00aeQ\u00ae\u00cc\u00d1\u00064\u00db\u00c2\u00d5\u00c6\u0081e ?UCM\u00ed\u00d1x@\u00be4\u00d9\u00dc(\u00e1\f\u00954\u00fe\u00fd\u00a0\u0082\u00d0\f\u00d4]\u0013\u0093\u000b\u0018\u00ff\u00f1\u00d3\fn\u00e9\u001d\u0087\u00e7\u00b9\u0084\u00f8c\u008dF\u009f\u00df\u00172\u00ee\u00ef'L\u00d7 \u001d\u009f\u001d\u0081~w~\u00ecgp5<\u0003s\u00af\u0082\u0003\u0014\u0095\u00a0\u00b2\u0086\u00e2\u0084\u0099\u001e\u00dc\u0014\u00fc+\u008eu\u0010PGA|\u00dc\u0099\u0000/S\u0088\u001cO\u00a38<\u0083\u0010\u0017/GM\u0012\u00f83\u00f0]\u00ce*\u00c6\u00de\u00e4\u00adK\u0010\u00d4\u00f7\u00d0\u00da\u00c6~\u00df\u001a\u00f9\u00f8\u00fe\u000f\u00e4t]\u00a2 2!\u0098p\u008aI\u00b3\u00c9\u00cbMR\u0015\u0019\u00f9\u00b1\r\u0081=Z\u0090x#\u00fcL\u00ab\u0081 19\u00ea\r\u00b5\u0010su\u00a7\u0099\u00c5O\u00f5x\u000e\u00af\u00cf\u00fe\u00b9\u00ab\u00d8m 7\u00bf2J\u00dc\u008e\u00dd\u00a9`,5\u00ae\u00c6e\u00bddpdr\u0092\u00a6\u00ae\u00a0\u0016\u00ef>\u00c4A\u0089\"\u00b7l0\u00b7fF\u00a8\u0084\u00f7E\u00ad\fai\u00b1\u00af\u00d2\u00e5\u007f\u0015GA\u009a!\u00bd\u00a4\u00c9\u00f9\fi\u00a5\u00e9acQ+\u00b3\u00d7\u00aeB\u00dc`\u00d7\u0012\u009f3\u0085bz\u00c7\u00a3\u0010p(5\u00bc\u00f2\u00fd|/\u00f3\u00a9\u0015u\u00ef\u0094S\u00e9\u0018\u00b5`Y.\u001b\u0081\u00fbo1L\u00107B\u00b5\u00bb\u0086.R\u00b0U\u00ee\u00e8\u0080m(\u00a4\u00de\u00bf\u00b2\u00d4_x\u00bc%\u00e5\u00bel\u008d\u00e2\u00f7\u00fc\u00ca\u0094\t\u00b1\u001a{Ps\u0015\u00cb\u00e54\u00b9\u00f3d\u0099\u0007g\u00a7\u00e6\u00ed~\u0003\u00f2\u0010\u00b9\u0085n2\u00e5Eb\u00a1\"\u00e9\u00bf@g\u008c\u008d\u00ad\u0018!\u008bf\u0000z)nL\u0018\u0093-\\L\u0082\u0010SA\u0090\u00f3tl%\f\u00d9 7\u00d3A\u00d9\b\u00a1\u00a0\u0007\u001f\u00cc84\u0016\u0015\u00c4\u0086\u0099\u00d2\u009e\u00ab\u00a8\u00d0&\u0080\u00c8\u009d\u0005O\u008e\u00e87\u0019\u0010`\u00a15\u00c1\u00a1-Ab\u00fe\u0081\u00ac:h\u001d\u00d6\u00cd\u0018\u00c6m?4,\u009d\u00d2\t\u00f9\u00e5\u0014\u00bf\f\u0010Gq\u000f\u00dc\u00a2U\u0080\u001f\u00b6\u00ec\u0018\u0015U=\u0014\u001ab\u00f7\u00ca\u00b1\u0019!\u00ac\u00ca\u0012[\u009d\u00d9\u00c7\u00e4\u0016O\u00fe(\u007f L\u0093gt?\u000f\u008e\bo)f\u001dh\u00ab\u00cc\u000bwyq\u0007$\u00cbd\u00d2P\u00df\"\u009cvh\u0080\u00ce(\u0099\r\u00e0\u00cd+\u00c0}p]\u00f8\u0086m\u00b1\u0006\u00d2g\u00f4\u0006D\u008fv\u001b\u00a8p0C\t[5/T\u00f0\u00fe}\u00c9\u00eb\"|\u00c5U\u0010o\u009f\u00c0\n\u00e3\u0006\u00c6h\u0091\u00d9\u0088\u00b4\u00ea '\u00b8@\u0004`\u0081\u00d8\u00eej\u00ed\u00ac\u001e\u00bej)\u008b\u00174Q\u00c4\u00cb\u00f3g\u00e7\u00c6\u00da\b\u008cl\u00c4\u00d2%v\u0016\u009fT\u0012\u008a\u009an\\\u0090\u0007\u00d0\u00efQRo5]xK\u00f2\u00d2]\u00f0\u00aa)j\u00db) \u00a3\u00b0]\u008e\u009b8\u00ec\u0010\u00d2\"\u00b5'\u009bT\u00807\u00c5\u0087\u0080o\u00e8t\u00c5\u00bf6tY\u0095l%*/W\u00d1,N\u0005\u00d4\u0084\u00f4`o\u0001\u00f7\"q\u00fa\u00d8R\u008c\u00d3\u00e4\u00d8\u00ed\u00c1\u0004p\u00b3\u0081\u0088\u0098\u001a\u0010\u00fbYY;\u00f0O\u00c3\u00f4\u0086Y\u0086\u00ad\u00c4\u000b\u0002\u0002\u0010\u00d6\u00bd{P.\u00c13\u00f0\u0001H6\u00f1jq\u00c1\u009b \u0084\u0012\u00ede\u00fa\u00c5\u0019\u00e5\u0011W\u0000\u00da.G\u0004\u00c9\u00af\b\u0015\u0006\u00f6\u009c\u00b9\u0005F\u009ak\u0096jb\u00d9G \u00dd\u0091\u00d0T\u00e8\u0083\u00e0z\u0081\u0019\u00b4\u00fd\u00fa{x\u00e4\u009f\u008a\u0017\u00eeE\u00f4]\u009e'`Q3\u00f1\u00c7\u0098\u00ae \u008f\u0013E3l\u00bdf\u00d1\u00e6\r\u00d4\u00aa\u00d6\u0080Gf7\n\u008a\u00a3z`\u0084\u00822\u00d8\u0082\u00ef\u0099\u00b0x\u0006";
                                var30_6 = "[\u00d7\u0092$2\u0095\u00ce\u00bb\u00a6\\<\u0015\u0081\u000b'A\u0010\u00dc\u00e8\u00f5\u00b9zj\u0004\u0010\u00e3Y\u00ec;\u00e7`\u001eH4\u00c4O\u00a5\u007f7\u0013z@\u00c0\u00e7\u00156%\u00e4\u00b2O\u001a\u0014\u0017\u0017\u00ed\u008e\u00ab-\u001c\u0004\u00aaZ\u007f\u00ab^\u00ef\u00a1\u00aa\u00a7D\u00121\u000b\u001d\u00c1\u00bcCyA\u0087_\u00e2\u00c2\u0087\u00bes\u0085d\u00ae\u00bc\u00a2\u008f\u00b8\u0002\u00da-\u00e3\u00e8t$\u00ae\u00e1\u00f46\u00bf\u0018(\u00edOi1(\r\u00a0ZFO\u00d5\u0001\u00fd\u00f2L\u00d8\u009d\u00dcD\u0089\u00e0\u0007}\u00af\u00e4u(p\u00e0!\u00b5\u0005\u00f0\u0088q?\u00a7\u0092\u00f2F\u0010\u00e4\u0013u\u008d \u00deI\u00e7+\u00f1\fD84\u00f4\u00af\u0010V\u00e22\u00e9\u00ba^\u00ee\u00e03\u0015xt\u0018\u0006^\u0095 \u00eag2\u0093\u009eM\u008ch\u00faB\u0096\u00cf6\u00b5f\u00fd/\u00a3\u00f5>\u00886K,+?\u00e9\u00c7N\u009f_\u00de\u0018\u00f7\u009d\u00c4\u0015l\u0017\u00b2y\u008a2u\u00e7\u00d4\u00b1\u0088\u00d92\u0095\u0012\u00e2\u00f9w8\u00c4\u0018\u0093\u00a0\u0090w\u00e7z\u00b3\u0005#\u0007\u00b9\u00b9\u009bRe\u00aa)\u00b7H\u00ba\u0000z\u0095E\u0010\u00f5|\u0084\u0081\u008f\u00f2\u00a8=m2\u00b0\u0014\u0084\u009d\u00ce\u0007 \u0086IiL \u0012\u00aeQ\u00ae\u00cc\u00d1\u00064\u00db\u00c2\u00d5\u00c6\u0081e ?UCM\u00ed\u00d1x@\u00be4\u00d9\u00dc(\u00e1\f\u00954\u00fe\u00fd\u00a0\u0082\u00d0\f\u00d4]\u0013\u0093\u000b\u0018\u00ff\u00f1\u00d3\fn\u00e9\u001d\u0087\u00e7\u00b9\u0084\u00f8c\u008dF\u009f\u00df\u00172\u00ee\u00ef'L\u00d7 \u001d\u009f\u001d\u0081~w~\u00ecgp5<\u0003s\u00af\u0082\u0003\u0014\u0095\u00a0\u00b2\u0086\u00e2\u0084\u0099\u001e\u00dc\u0014\u00fc+\u008eu\u0010PGA|\u00dc\u0099\u0000/S\u0088\u001cO\u00a38<\u0083\u0010\u0017/GM\u0012\u00f83\u00f0]\u00ce*\u00c6\u00de\u00e4\u00adK\u0010\u00d4\u00f7\u00d0\u00da\u00c6~\u00df\u001a\u00f9\u00f8\u00fe\u000f\u00e4t]\u00a2 2!\u0098p\u008aI\u00b3\u00c9\u00cbMR\u0015\u0019\u00f9\u00b1\r\u0081=Z\u0090x#\u00fcL\u00ab\u0081 19\u00ea\r\u00b5\u0010su\u00a7\u0099\u00c5O\u00f5x\u000e\u00af\u00cf\u00fe\u00b9\u00ab\u00d8m 7\u00bf2J\u00dc\u008e\u00dd\u00a9`,5\u00ae\u00c6e\u00bddpdr\u0092\u00a6\u00ae\u00a0\u0016\u00ef>\u00c4A\u0089\"\u00b7l0\u00b7fF\u00a8\u0084\u00f7E\u00ad\fai\u00b1\u00af\u00d2\u00e5\u007f\u0015GA\u009a!\u00bd\u00a4\u00c9\u00f9\fi\u00a5\u00e9acQ+\u00b3\u00d7\u00aeB\u00dc`\u00d7\u0012\u009f3\u0085bz\u00c7\u00a3\u0010p(5\u00bc\u00f2\u00fd|/\u00f3\u00a9\u0015u\u00ef\u0094S\u00e9\u0018\u00b5`Y.\u001b\u0081\u00fbo1L\u00107B\u00b5\u00bb\u0086.R\u00b0U\u00ee\u00e8\u0080m(\u00a4\u00de\u00bf\u00b2\u00d4_x\u00bc%\u00e5\u00bel\u008d\u00e2\u00f7\u00fc\u00ca\u0094\t\u00b1\u001a{Ps\u0015\u00cb\u00e54\u00b9\u00f3d\u0099\u0007g\u00a7\u00e6\u00ed~\u0003\u00f2\u0010\u00b9\u0085n2\u00e5Eb\u00a1\"\u00e9\u00bf@g\u008c\u008d\u00ad\u0018!\u008bf\u0000z)nL\u0018\u0093-\\L\u0082\u0010SA\u0090\u00f3tl%\f\u00d9 7\u00d3A\u00d9\b\u00a1\u00a0\u0007\u001f\u00cc84\u0016\u0015\u00c4\u0086\u0099\u00d2\u009e\u00ab\u00a8\u00d0&\u0080\u00c8\u009d\u0005O\u008e\u00e87\u0019\u0010`\u00a15\u00c1\u00a1-Ab\u00fe\u0081\u00ac:h\u001d\u00d6\u00cd\u0018\u00c6m?4,\u009d\u00d2\t\u00f9\u00e5\u0014\u00bf\f\u0010Gq\u000f\u00dc\u00a2U\u0080\u001f\u00b6\u00ec\u0018\u0015U=\u0014\u001ab\u00f7\u00ca\u00b1\u0019!\u00ac\u00ca\u0012[\u009d\u00d9\u00c7\u00e4\u0016O\u00fe(\u007f L\u0093gt?\u000f\u008e\bo)f\u001dh\u00ab\u00cc\u000bwyq\u0007$\u00cbd\u00d2P\u00df\"\u009cvh\u0080\u00ce(\u0099\r\u00e0\u00cd+\u00c0}p]\u00f8\u0086m\u00b1\u0006\u00d2g\u00f4\u0006D\u008fv\u001b\u00a8p0C\t[5/T\u00f0\u00fe}\u00c9\u00eb\"|\u00c5U\u0010o\u009f\u00c0\n\u00e3\u0006\u00c6h\u0091\u00d9\u0088\u00b4\u00ea '\u00b8@\u0004`\u0081\u00d8\u00eej\u00ed\u00ac\u001e\u00bej)\u008b\u00174Q\u00c4\u00cb\u00f3g\u00e7\u00c6\u00da\b\u008cl\u00c4\u00d2%v\u0016\u009fT\u0012\u008a\u009an\\\u0090\u0007\u00d0\u00efQRo5]xK\u00f2\u00d2]\u00f0\u00aa)j\u00db) \u00a3\u00b0]\u008e\u009b8\u00ec\u0010\u00d2\"\u00b5'\u009bT\u00807\u00c5\u0087\u0080o\u00e8t\u00c5\u00bf6tY\u0095l%*/W\u00d1,N\u0005\u00d4\u0084\u00f4`o\u0001\u00f7\"q\u00fa\u00d8R\u008c\u00d3\u00e4\u00d8\u00ed\u00c1\u0004p\u00b3\u0081\u0088\u0098\u001a\u0010\u00fbYY;\u00f0O\u00c3\u00f4\u0086Y\u0086\u00ad\u00c4\u000b\u0002\u0002\u0010\u00d6\u00bd{P.\u00c13\u00f0\u0001H6\u00f1jq\u00c1\u009b \u0084\u0012\u00ede\u00fa\u00c5\u0019\u00e5\u0011W\u0000\u00da.G\u0004\u00c9\u00af\b\u0015\u0006\u00f6\u009c\u00b9\u0005F\u009ak\u0096jb\u00d9G \u00dd\u0091\u00d0T\u00e8\u0083\u00e0z\u0081\u0019\u00b4\u00fd\u00fa{x\u00e4\u009f\u008a\u0017\u00eeE\u00f4]\u009e'`Q3\u00f1\u00c7\u0098\u00ae \u008f\u0013E3l\u00bdf\u00d1\u00e6\r\u00d4\u00aa\u00d6\u0080Gf7\n\u008a\u00a3z`\u0084\u00822\u00d8\u0082\u00ef\u0099\u00b0x\u0006".length();
                                var27_7 = 24;
                                var26_8 = -1;
lbl23:
                                // 2 sources

                                while (true) {
                                    v3 = ++var26_8;
                                    v4 = var28_5.substring(v3, v3 + var27_7);
                                    v5 = -1;
                                    break block21;
                                    break;
                                }
lbl28:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = ClientboundSystemChatPacketUtil2.calcString_434(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    var28_5 = "\u00e3-\u00fa&A\u00dd\u00c3\u001a\u00fcB[F.\r,P\u00c9~A\u000f\u00fa\u00066\u00d6\u00ad\u00dc\u00db{\u00c6,\u00bc\u00b2\u0010\u00b9\u00c2\u009f\u00ea\u0087&!\u0003F8ig\u00a6\u00b2H!";
                                    var30_6 = "\u00e3-\u00fa&A\u00dd\u00c3\u001a\u00fcB[F.\r,P\u00c9~A\u000f\u00fa\u00066\u00d6\u00ad\u00dc\u00db{\u00c6,\u00bc\u00b2\u0010\u00b9\u00c2\u009f\u00ea\u0087&!\u0003F8ig\u00a6\u00b2H!".length();
                                    var27_7 = 32;
                                    var26_8 = -1;
lbl37:
                                    // 2 sources

                                    while (true) {
                                        v6 = ++var26_8;
                                        v4 = var28_5.substring(v6, v6 + var27_7);
                                        v5 = 0;
                                        break block21;
                                        break;
                                    }
                                    break;
                                }
lbl42:
                                // 1 sources

                                while (true) {
                                    var31_3[var29_4++] = ClientboundSystemChatPacketUtil2.calcString_434(var32_9).intern();
                                    if ((var26_8 += var27_7) < var30_6) {
                                        var27_7 = var28_5.charAt(var26_8);
                                        ** continue;
                                    }
                                    break block22;
                                    break;
                                }
                            }
                            var32_9 = var24_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                        ClientboundSystemChatPacketUtil2.listOfString = var31_3;
                        ClientboundSystemChatPacketUtil2.listOfString_1 = new String[41];
                        ClientboundSystemChatPacketUtil2.map_1 = new HashMap<K, V>(13);
                        var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                        v7 = SecretKeyFactory.getInstance("DES");
                        v8 = new byte[8];
                        v9 = v8;
                        v8[0] = (byte)(var22 >>> 56);
                        for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                            v9 = v9;
                            v9[var12_11] = (byte)(var22 << var12_11 * 8 >>> 56);
                        }
                        var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                        var17_12 = new long[6];
                        var14_13 = 0;
                        var15_14 = "\u00f5\u0000\u008c\u00dc\u000f\u00f1A\u00d5\u00bb\u00be\u009e\u00d71\u00c6\u00ecL(\u008bC\u0087\u00c3\u009eRy\u009fw\u00ed\u009d\u00ba\\:\u0082";
                        var16_15 = "\u00f5\u0000\u008c\u00dc\u000f\u00f1A\u00d5\u00bb\u00be\u009e\u00d71\u00c6\u00ecL(\u008bC\u0087\u00c3\u009eRy\u009fw\u00ed\u009d\u00ba\\:\u0082".length();
                        var13_16 = 0;
                        while (true) {
                            var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                            v10 = var17_12;
                            v11 = var14_13++;
                            v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                            v13 = -1;
                            break block23;
                            break;
                        }
lbl81:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            var15_14 = "\u00a1\u00b8$;\u00c6\u00c1\u00ee&c\u00e96\u00b6\u000b}\u00a1\u00ff";
                            var16_15 = "\u00a1\u00b8$;\u00c6\u00c1\u00ee&c\u00e96\u00b6\u000b}\u00a1\u00ff".length();
                            var13_16 = 0;
                            while (true) {
                                var18_17 = var15_14.substring(var13_16, var13_16 += 8).getBytes("ISO-8859-1");
                                v10 = var17_12;
                                v11 = var14_13++;
                                v12 = ((long)var18_17[0] & 255L) << 56 | ((long)var18_17[1] & 255L) << 48 | ((long)var18_17[2] & 255L) << 40 | ((long)var18_17[3] & 255L) << 32 | ((long)var18_17[4] & 255L) << 24 | ((long)var18_17[5] & 255L) << 16 | ((long)var18_17[6] & 255L) << 8 | (long)var18_17[7] & 255L;
                                v13 = 0;
                                break block23;
                                break;
                            }
                            break;
                        }
lbl94:
                        // 1 sources

                        while (true) {
                            v10[v11] = v14;
                            if (var13_16 < var16_15) ** continue;
                            break block24;
                            break;
                        }
                    }
                    var19_18 = v12;
                    var21_19 = var11_10.doFinal(new byte[]{(byte)(var19_18 >>> 56), (byte)(var19_18 >>> 48), (byte)(var19_18 >>> 40), (byte)(var19_18 >>> 32), (byte)(var19_18 >>> 24), (byte)(var19_18 >>> 16), (byte)(var19_18 >>> 8), (byte)var19_18});
                    v14 = ((long)var21_19[0] & 255L) << 56 | ((long)var21_19[1] & 255L) << 48 | ((long)var21_19[2] & 255L) << 40 | ((long)var21_19[3] & 255L) << 32 | ((long)var21_19[4] & 255L) << 24 | ((long)var21_19[5] & 255L) << 16 | ((long)var21_19[6] & 255L) << 8 | (long)var21_19[7] & 255L;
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
                ClientboundSystemChatPacketUtil2.listOfLong = var17_12;
                ClientboundSystemChatPacketUtil2.listOfInteger = new Integer[6];
                ClientboundSystemChatPacketUtil2.map_2 = new HashMap<K, V>(13);
                var0_20 = Cipher.getInstance("DES/CBC/NoPadding");
                v15 = SecretKeyFactory.getInstance("DES");
                v16 = new byte[8];
                v17 = v16;
                v16[0] = (byte)(var22 >>> 56);
                for (var1_21 = 1; var1_21 < 8; ++var1_21) {
                    v17 = v17;
                    v17[var1_21] = (byte)(var22 << var1_21 * 8 >>> 56);
                }
                var0_20.init(2, (Key)v15.generateSecret(new DESKeySpec(v17)), new IvParameterSpec(new byte[8]));
                var6_22 = new long[2];
                var3_23 = 0;
                var4_24 = "<\u0012\u00a9\u0096\u00acSVe\u00034\u0013\u00df9k\u000eU";
                var5_25 = "<\u0012\u00a9\u0096\u00acSVe\u00034\u0013\u00df9k\u000eU".length();
                var2_26 = 0;
                while (true) {
                    break block25;
                    break;
                }
lbl129:
                // 1 sources

                while (true) {
                    var6_22[v18] = ((long)var10_29[0] & 255L) << 56 | ((long)var10_29[1] & 255L) << 48 | ((long)var10_29[2] & 255L) << 40 | ((long)var10_29[3] & 255L) << 32 | ((long)var10_29[4] & 255L) << 24 | ((long)var10_29[5] & 255L) << 16 | ((long)var10_29[6] & 255L) << 8 | (long)var10_29[7] & 255L;
                    if (var2_26 < var5_25) ** continue;
                    break block26;
                    break;
                }
            }
            var7_27 = var4_24.substring(var2_26, var2_26 += 8).getBytes("ISO-8859-1");
            v18 = var3_23++;
            var8_28 = ((long)var7_27[0] & 255L) << 56 | ((long)var7_27[1] & 255L) << 48 | ((long)var7_27[2] & 255L) << 40 | ((long)var7_27[3] & 255L) << 32 | ((long)var7_27[4] & 255L) << 24 | ((long)var7_27[5] & 255L) << 16 | ((long)var7_27[6] & 255L) << 8 | (long)var7_27[7] & 255L;
            var10_29 = var0_20.doFinal(new byte[]{(byte)(var8_28 >>> 56), (byte)(var8_28 >>> 48), (byte)(var8_28 >>> 40), (byte)(var8_28 >>> 32), (byte)(var8_28 >>> 24), (byte)(var8_28 >>> 16), (byte)(var8_28 >>> 8), (byte)var8_28});
            ** while (true)
        }
        ClientboundSystemChatPacketUtil2.listOfLong_1 = var6_22;
        ClientboundSystemChatPacketUtil2.listOfLong_2 = new Long[2];
        ClientboundSystemChatPacketUtil2.listOfString[10] = "(\u00a4{9\u00cf\u0087tS^\u00b77K\u00e5\u00f5\u00b3\u00d1";
        ClientboundSystemChatPacketUtil2.listOfString[13] = "\u008c\u00b4V%w?\u00d6y";
        ClientboundSystemChatPacketUtil2.listOfString[14] = "\u00fb\u00a6\u00a2\u00d0\u0096\u00bd#>";
        ClientboundSystemChatPacketUtil2.listOfString[15] = ")\u00e0h\u00c5\u00e0\u00e0\u00fa0";
        ClientboundSystemChatPacketUtil2.listOfString[23] = "\u00f5n[\u00be\u00a5\u00ab\u00df/";
        ClientboundSystemChatPacketUtil2.listOfString[26] = "7\u008f\u00d3R\u00ee\u00a3r\u00f1";
        ClientboundSystemChatPacketUtil2.listOfString[31] = "\u00b3k&\u00b90\t[t";
        ClientboundSystemChatPacketUtil2.listOfString[37] = "7\u00e0\u00ec\u00bcf>|$,\u00ca\u0099<\u00bc\u00e37\u008b";
        ClientboundSystemChatPacketUtil2.listOfString_2[1] = "java/lang/Integer";
        ClientboundSystemChatPacketUtil2.listOfString_2[9] = "java/lang/Boolean";
        ClientboundSystemChatPacketUtil2.listOfString_2[14] = "java/lang/Void";
        ClientboundSystemChatPacketUtil2.listOfString_2[31] = "java/lang/Long";
    }

    private static Exception calcException_6(Exception exception) {
        return exception;
    }

    private static String calcString_434(byte[] byArray) {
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

    private static String calcString_435(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5518;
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
            ClientboundSystemChatPacketUtil2.listOfString_1[n2] = ClientboundSystemChatPacketUtil2.calcString_434(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_635(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ClientboundSystemChatPacketUtil2.calcString_435(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_711(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_639(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x656F;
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
            ClientboundSystemChatPacketUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_640(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ClientboundSystemChatPacketUtil2.calcInt_639(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_712(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_28(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x409B;
        if (listOfLong_2[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong_1[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_2.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_2.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            ClientboundSystemChatPacketUtil2.listOfLong_2[n2] = l4;
        }
        return listOfLong_2[n2];
    }

    private static long calcLong_29(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = ClientboundSystemChatPacketUtil2.calcLong_28(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_713(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_641(long l, long l2) {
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
            case 0 -> 28;
            case 1 -> 56;
            case 2 -> 31;
            case 3 -> 19;
            case 4 -> 4;
            case 5 -> 18;
            case 6 -> 40;
            case 7 -> 55;
            case 8 -> 41;
            case 9 -> 62;
            case 10 -> 38;
            case 11 -> 9;
            case 12 -> 37;
            case 13 -> 8;
            case 14 -> 54;
            case 15 -> 35;
            case 16 -> 57;
            case 17 -> 7;
            case 18 -> 14;
            case 19 -> 46;
            case 20 -> 60;
            case 21 -> 0;
            case 22 -> 42;
            case 23 -> 21;
            case 24 -> 2;
            case 25 -> 51;
            case 26 -> 47;
            case 27 -> 34;
            case 28 -> 3;
            case 29 -> 29;
            case 30 -> 58;
            case 31 -> 48;
            case 32 -> 59;
            case 33 -> 26;
            case 34 -> 11;
            case 35 -> 43;
            case 36 -> 27;
            case 37 -> 24;
            case 38 -> 49;
            case 39 -> 12;
            case 40 -> 13;
            case 41 -> 15;
            case 42 -> 53;
            case 43 -> 17;
            case 44 -> 16;
            case 45 -> 36;
            case 46 -> 45;
            case 47 -> 20;
            case 48 -> 23;
            case 49 -> 1;
            case 50 -> 6;
            case 51 -> 52;
            case 52 -> 63;
            case 53 -> 61;
            case 54 -> 25;
            case 55 -> 44;
            case 56 -> 39;
            case 57 -> 50;
            case 58 -> 22;
            case 59 -> 30;
            case 60 -> 33;
            case 61 -> 10;
            case 62 -> 5;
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
        ClientboundSystemChatPacketUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_548() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00005\u0007\u0013P\r\u000b:\u0016\\7\u000f\u001e1\u0016\u0017\f";
        objectArray[1] = Integer.TYPE;
        ClientboundSystemChatPacketUtil2.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "\u001e\u0015J\u007fhW\u0015\u001a[0\u000bZ\u0000\u001c";
        objectArray[3] = "\u001alW\u0010zJ\u0006vUL`^\u0016u\u001e]gM\u00100C[|K\u001cpW\u0010MQ\u0000sc[|K\u001cpW";
        objectArray[4] = "\u0002f\u007f\u000bhN\tinD\u0015V\u001ang\r";
        objectArray[5] = "\u0019\bQ;l\u0015\u0005\u0012Sgv\u0001\u0015\u0011\u0018vr\t\u0013\u0014B;w\r\u0006\u0016\u0018\u01a3";
        objectArray[6] = "x\u0002\u0014\u0014DId\u0018\u0016H^]t\u001b]YYNr^\u0000_BH~\u001e\u0014\u0014eYc\u0004\u001aTQ";
        objectArray[7] = "w\u0004c|\u0017@|\u000br3vNw\u0000vi";
        objectArray[8] = "\u0017|O/_o\u000bfMsE{\u001be\u0006bAs\u001d`\\/Dw\bb\u0006\u0579";
        objectArray[9] = Boolean.TYPE;
        ClientboundSystemChatPacketUtil2.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "e|Om\t\u0010yfM1\u0013\u0004ie\u0006 \u0017\fo`\\m\u0012\bzb\u0006\u02e1";
        objectArray[11] = "\u0011b\u0017d<7\u000fj\r+^+\bw";
        objectArray[12] = "1fK$U\u0006-|IxO\u0012=\u007f\u0002iH\u0001;:_oS\u00077zK$e\u001c1xIkI ;`XcI\u0014";
        objectArray[13] = "QnFB\u0003\u000fxWZX\u0001SbCJ[JBePL\u001e\u0017D~V@^\u0003\u000fYG]D\rOm\u0019";
        objectArray[14] = Void.TYPE;
        ClientboundSystemChatPacketUtil2.listOfString_2[14] = "java/lang/Void";
        objectArray[15] = "\rs*8\u007fd\u0011i(dep\u0001jcubc\u0007/>sye\u000bo*8Cd\u000fc(d^t\u0016u$xj";
        objectArray[16] = "c\u000bl\u001f\u0002\u0013\u007f\u0011nC\u0018\u0007o\u0012%R\u001c\u000fi\u0017\u007f\u001f\u0011\u0016eWmT\u0011\u0012y\u000bn\u001f\u0013\ta\u0014j_\u0014Hm\u000bl\u001f2\nc\u001a`c\u0015\u0000i\u000bn_\u0013\u0003";
        objectArray[17] = "FZ\u0016ZmpZ@\u0014\u0006wdJC_\u0017slLF\u0005Z~u@\u0006\u0012\u001bqc@O_ z}]k\u001e\u001aylN]\u0003\u0015klFF";
        objectArray[18] = "\u001a'( g,\u0006=*|}8\u0016>amz+\u0010{<ka-\u001c;( F-\u0007<!iF<\u0001!&`r";
        objectArray[19] = "W\u000eP-\u000e=I\u0006JbF=S\fR%O&\u0013-I#L-\\\u0001u9P8Q\u0006C>";
        objectArray[20] = "E>\u0004N)WY$\u0006\u00123CI'M\u00037KO\"\u0017N:RCb\u0005\u0005:V_>\u0006N6MN9\u000f\u0005uoE(\u0016\f>";
        objectArray[21] = "\u00062<1-3/\u000b +/o5\u001f0(d~2\f6m9x)\n:--3\u000e\u001b'7#s:E";
        objectArray[22] = "-7\u0000Qx~3?\u001a\u001e\u0015d+:\u0013S\"b(8";
        objectArray[23] = "tIJNa\u001bhSH\u0012{\u000fxP\u0003\u0003\u007f\u0007~UYNr\u001er\u0015K\u0005r\u001anIHN~\u0001\u007fNA\u0005=#t_X\fv-zOH\u0007|\u001cb";
        objectArray[24] = "~u1q%Pbo3-?Drlx<;Lti\"q6Ux)509Cx`x\u001c8Kwn1*%Den91";
        objectArray[25] = "\u0000.Cv\u0001}\u0005as~Cq";
        objectArray[26] = "\u0007Xt\u0011\u0002Y\fWe^nZ\u0002Ug\u0011B";
        objectArray[27] = "\u001c'M<<]\u0000=O`&I\u0010>\u0004q\"A\u0016;^<'E\u00039\u0004\u023b";
        objectArray[28] = "f\u001b*\bpJx\u00130G\u001fM~\u001b%\u001a";
        objectArray[29] = "\u00125\u0000\u000bjug\u0015\u000b\u0004{:\u0006\u001b\u0000\u000f\u007f`r";
        objectArray[30] = "\b.\bnny\u0003!\u0019!\fz\f(";
        objectArray[31] = Long.TYPE;
        ClientboundSystemChatPacketUtil2.listOfString_2[31] = "java/lang/Long";
        objectArray[32] = "'A=Slx,N,\u001c\u0007l.E;F+{#";
        objectArray[33] = "z?Vb=Mf%T>'Yv&\u001f/ JpcT:*VacB9-Kv?X.*\u0016F8S?,J|/T>\rYf(";
        objectArray[34] = ") ^~7;5:\\\"-/%9\u00173)'#<M~$>/|X3&+5!V\"6`!'P~\f\u0003/*P>\u0006&'&z?(>)<\\>1";
        objectArray[35] = "1\u0014\u0014O$z/\u001c\u000e\u0000Em1\u0010\u0001Zy";
        objectArray[36] = "#a\"tVr#a5(Z}9*56Zh>[ch\u000e+";
        objectArray[37] = "Zs3kN\"Zs$7B-@8$)B8GIup\u0015z";
        objectArray[38] = "^.\u0000RO`^.\u0017\u000eCoDe\u0017\u0010CzC\u0014CH\u0013>";
        objectArray[39] = "6tN\u001a#)6tYF/&,?YX/3+N\b\u0001vs";
        objectArray[40] = "3\f\u0000u?A-\u0004\u001a:X@<\u001f\u0017`~F";
        objectArray[41] = "?\u0019`\u0007\u0018\u001f?\u0019w[\u0014\u0010%RwE\u0014\u0005\"#%\u001bA";
        objectArray[42] = "c\u0005\u0006B2z\u007f\u001f\u0004\u001e(no\u001cO\u000f,fi\u0019\u0015B!\u007feY\u0004\u001a%ax\u0004O\u000f,fi\u0019\u0015B#gm\u0003O)6jb\u0003 \b$Ld\u0016\u0015";
        objectArray[43] = "#\u001b\t\u0007mg?\u0001\u000b[ws/\u0002@Js{)\u0007\u001a\u0007~b%G\u001b]v~?G-A~f\u0019\u001d\u0007El";
        objectArray[44] = "\u001c\\\u000bl1\u001f\u001c\\\u001c0=\u0010\u0006\u0017\u001c.=\u0005\u0001fLro";
        objectArray[45] = "3\u0012L:\u00044/\bNf\u001e ?\u000b\u0005w\u001939NG{\u0011&5\u000eL:?\r3\u0007";
        objectArray[46] = "m-DsR6\u0018\rO|Cyy\u0003DwG#\r";
        objectArray[47] = "\n+0\u0004\\G\n+'XPH\u0010`'FP]\u0017\u0011w\u001b\u0001";
        objectArray[48] = "/k+\u0012\u000f+/k<N\u0003$5 <P\u000312Ql\u000e[";
        objectArray[49] = "\u0019\u001a\u001bwXF\u0005\u0000\u0019+BR\u0015\u0003R:EA\u0013F\u00106MT\u001f\u0006\u001bwc\u007f\u0019\u000f\u001b<X";
        objectArray[50] = ";/H\u0002w\u0000'5J^m\u001476\u0001Oi\u001c13[\u0002d\u0005=s}Yv\u001d1/gMf\u001e\u0015\rf";
        objectArray[51] = "sR\u0017\u001607x]\u0006YL.w]\u0000\u0015r>";
        objectArray[52] = "\u007fsyP|l\nSr_m#k]yTiy\u001f";
        objectArray[53] = ")\u007f'o\u0003?5e%3\u0019+%fn\"\u001d##c4o\u0010:/#\u0007-\u001e('a3";
        objectArray[54] = "VmUGn\u0015VmB\u001bb\u001aL&B\u0005b\u000fKW\u0012Z;";
        objectArray[55] = "\u0002\u0012X&X\u0001w2S)IN\n*@.@\u0007b";
        objectArray[56] = "9\u0003\u0011i\u0018\u000b'\u000b\u000b&~\u001f \n*iF";
        objectArray[57] = "\u0010\u0000Nti:\f\u001aL(s.\u001c\u0019\u00079w&\u001a\u001c]tz?\u0016\\\\.r#\f\\F8q*\u001c\u0006ZtK#\u001e\u000bL(V*\f\u0001H=~";
        objectArray[58] = "\u0014M.H\u00179\nE4\u0007Z#\u0010O-[K)\u0010XvzZ$\u001bH-E\\(*D*LX(.C7E|4\u001bO-]V>";
        objectArray[59] = "KN4l\u000bvUF.#FlOL7\u007fWfO[lYLnDz,dQ";
        objectArray[60] = "\u0013LBHiU\rDX\u0007$O\u0017NA[5E\u0017Y\u001az$H\u001cIAE\"D?X@\\5E";
        objectArray[61] = "jROKb^vHM\u0017xJfK\u0006\u0006|B`N\\Kq[l\u000eM\u0013uEqS\u0006\u000bu_rOZ\u000e>nsEF\u0011@JfKM\u0011";
        objectArray[62] = "oN\u001b\u000b7]oN\fW;Ru\u0005\fI;Grt]\u0010c\u0002";
        objectArray[63] = "=\u001b\u001d\u007f\u0006\u001f!\u0001\u001f#\u001c\u000b1\u0002T2\u001b\u00187G\u001f'\u0011\u0004&G\u000e(\u0004\u000f|,\f4\u001a\u001e\u0011\b\u00142\u0011\u0006>\b\u0018=\u0011";
        objectArray[64] = "o\u0006e\u0010\u0017/q\u000e\u007f_J.w\u0002r\u001c\u0017\tq\u0015v\u0010T";
        objectArray[65] = "\u0002>-WU\u0019\u0002>:\u000bY\u0016\u0018u:\u0015Y\u0003\u001f\u0004nM\u000bH";
        objectArray[66] = "[J`-\u001ef[Jwq\u0012iA\u0001wo\u0012|Fp\"0G";
        objectArray[67] = "Qug\u0012j0QupNf?K>pPf*LO$\b4`";
        objectArray[68] = "\u000e*'o\u0000\u0003\u00120%3\u001a\u0017\u00023n\"\u001e\u001f\u000464o\u0126";
        objectArray[69] = "t-\u007f3j5t-hof:nfhqf/i\u0017<)1";
        objectArray[70] = "\\F\u001b8n`\\F\fdboF\r\fzbzA|X.1>";
        objectArray[71] = "\u001d\u000e$1 G\u0003\u0006>~|W\u0010\n*~^S\u0003\u001b7\"`";
        objectArray[72] = "q\u0017D'\u0002vo\u001f^h^f|\u0013Jhabo\u0015Z#^";
        objectArray[73] = "\u0012lT\u0016F\u0000\u0019cEY+\u0004\u0019\u007fq\u0012\u0019\u0019\u001dcA\u0012";
        objectArray[74] = "1\u001b@\u001f\\?-\u0001BCF+=\u0002\tRB#;\u0007S\u001fO:7GTH]>;\u0004\tx|/2\bSXA$\u0013\bIPI/,";
        objectArray[75] = "dIZe\u0016rxSX9\ffhP\u0013(\bnnUIe\u0005wb\u0015H?\rkx\u0015R)\u000ebhONe4kjBX9)bxH\\,\u0001#\\ST8\u0014by";
        objectArray[76] = ".\u0001o\n  0\tuEh *\u0003m\u0002a;j&l\u0005m!-\u000fw";
        objectArray[77] = "'`\u001ec9\u001e9h\u0004,q\u001e#b\u001ckx\u0005cC\u0001Db\u0005.u\u0001my";
        objectArray[78] = "-\u001ddX_h1\u0007f\u0004E|!\u0004-\u0015Bo'Ap\u0013_t#\u0003j\fH3\u000b<f\u0004D|.\u0006y\u0017Oq'";
        objectArray[79] = "\u0016~ $\u0015l\u0010\u007fuw{\u056c)}d&\u0016}\u0017rb!\u0000";
        objectArray[80] = "\t6\u001axDfVfM'}\u01792f\u000e$\u001b Ll\u0014!\u0006";
        objectArray[81] = "<{\u0016bx-y&A2\u0012zlrs~xHmbTbt|{\u001eExh,|tSn+k\u0000/Xecwzr\u0018c,\u0013";
        objectArray[82] = "lM28Y\u00113\u001deg`;W\u001d&d\u0006W)\u0017<a\u001b";
        objectArray[83] = "w7\u001b\u0006z~(gLYC\u0504Lg\u000fZ%82m\u0015_8";
        objectArray[84] = "n6W2\u0013w(;Lil~2'^\u0007\ro4K\u001f%\u001ey+/Y(\u0005\"TuBb\u000e)5:N(\u001c\u0013";
        objectArray[85] = ":2m\fdH*06_\\W ?c\u0002\u000b\u0000yb?n'Y+0?\u001f7[pc";
        objectArray[86] = "w,k\u0013q\u0007`}\"\u0012O\u001cq1L\u00114\u0006v,v\u00113\u0016\u001c!p\u0015$\u0019puo\u00145gw,k\u0013q\u0007`}\"\u0012O";
        objectArray[87] = "7\u0001z;*9*\u001a~8\u0017i1\u0005d-~e\b\u000bd=z\u0003h\u0005:\"-b'\tp0\u0017";
        objectArray[88] = "d&V\u0005[\b;v\u0001Zb\u0172_vBY\u0004N!|X\\\u0019";
        objectArray[89] = "o3\u0001\tv$6kcL|5/f\"RiOnv\u0011^j+({\n\u0005\u00152:z\u0006J(u+ac";
        objectArray[90] = "\u00191L&|NFa\u001byE\u017c\"aXz#\b\\kB\u007f>";
        objectArray[91] = ";L\u0005\u00143\u0017d\u001cRK\n\u03ac\u0000\u0012\u000bHhWa]\u0007\u0002zm1\\\n\u0003n\u0017l\u001c\fL\n";
        objectArray[92] = "7\u001bPmz8$\nP-\u0004h-\u0006\u0017\u000742qc\u0017 j8-\u0011\u00151<gJ";
        objectArray[93] = "gi02\u001b:89gm\"\u04dd\\c')\u0018y04%3P";
        objectArray[94] = "=\u0002O\u00164c$\u0013E\u0019O7,\u0017o\u0018&$\n\fA\u0000(>,\rXx7(/PC\n59y\u000f$";
        objectArray[95] = ".*i(S<qz>wj\u0106\u0015p}<\u00009q6p'[F$:f?\u000e<yz`pj";
        objectArray[96] = "\u00140LfZk\t+Heg/\u001c7Kp ?umQ'\u0005k\u0014\"]m\u0017Q\u00140LfZk\t+Heg";
        objectArray[97] = "\u0017g;\u001a\u0004K\u0001lh[8]\u001d88HB9\u000b69E\tT\u001c8,\u001b";
        objectArray[98] = "{b+\u0006z-=qn\nE0n\u007fq\u0002)\u0002:;!X\u007fU{s\u007f^\"'yb)\u0001E-b9rZ=kq|~e";
        objectArray[99] = "q(\u0014\u001a5j7%\u000fAJr,\u0011\u0001\u000f't\u0000<\u001d\u001dJ46'\f\u000f.r;<Wp";
        objectArray[100] = "8\u0013s\u0010\nVgC$O3\u017b\u0003J \u000bQAy\t%\u0019TI";
        objectArray[101] = "\u0000P\fi-J\u000fV\u000b\u007fA\u001fXN\u0011m \u0012D(Qu|\u000e\u000fI\u0013`+\u0011?\u0016\n>#N^Y\u0006t1t";
        objectArray[102] = "\r=6\u0002U>Rma]l\u009a6bcX\u000f*Kdb\r\\";
        objectArray[103] = "yc.R\u0007`?n5\tx`.x3D\u0018\u0004>p-]\u00069ya68";
        objectArray[104] = "\u0013Ef3\u001anUH}hedNBq0\u0019\n\u0013Ef3\u001anUH}he3\u0011Xw8\u0006hH\u0007$+e0TJ~&\u0001vYQ%Y";
        objectArray[105] = "w<\u0001$>]v/Z Q\u0003\u0011kA<;Pu-L'`/+,N$.Km!U\u007fQ";
        objectArray[106] = "\u0010_\u0016v\u0007BO\u000fA)>s+\u0005Bl@BB\u0003@\u007fQ";
        objectArray[107] = "o\u000f\b-$O,\n\u001a(,5.H\tOuDkOE.7Q<Pus8\b,\u0005\u00141-_35I>tOfT\u000b+#PV";
        objectArray[108] = "FP_34d\u001dRSo^`L\u0017k5:JL\u0010Y81bZk\u001d)?bMU\u0012/8t!";
        objectArray[109] = "\u001eG%0r~\u001c_ 6e\u001e\u0159-sv|nMSt'bz\u0018";
        objectArray[110] = "\u0019A,\u000b?\u000bZD>\u000e7qK\u001c4\u0011/\rM:?1(\u001c[\u00167\u0015RMQF+Y3\u000fD\u00114ik\u0011A\u0006aT2\u001aR\u0012hin\u0000\u001d\u0001a\b,\u0015J\u001eQ";
        objectArray[111] = "O\u0007H\u0013\u0010EI\u0005[\u0002jC\u0018Fx\f\u0011T\u0011SE3\u0003H\bW4W\u0017^\u001fEP\u0011\u001aED:";
        objectArray[112] = "P\u0016q_\u0007\u0005\b\f`U\f;\f\u0010`\u0005ZW>@ Z\u0002;\u0011\rr^ZI\u0013\u001c$\u0001=";
        objectArray[113] = "\u000eSi%8\u0019X\b!|hwl\"R\u0004\u001e;lo \u007f(\u0011W\u0001v$`H\u0007";
        objectArray[114] = "\u0018sd)jx\u001ab2v\ro\r\u007fjua]Y;:,3\n\u001a3wchg\u000fb4/\r";
        objectArray[115] = "TmKV]\u0015_{HA<HBw\b:\u0000_\u0012}D[BJEbt";
        objectArray[116] = "\u0007OK]\u0002d\u001e^ARy$\u0016ZkS\u0010#0AEK\u001e9\u0016@\\3\u0001/\u0015\u001dGA\u0003>CB \u0002\t9\nBZ_I?E&";
        objectArray[117] = "\u001e\u0018\"M\u0014rF\u00164K{tN\tS\b\u0015`B\u0007nO\u0004{'\u0004=\u0004\u001eo\u001aC,\u001f{lI\b6\u000bF+X\u0013S";
        objectArray[118] = "G^\u0007(Z\nF_EqY;\u0015U[3n\u0002F\u0003\u0001KAK\u0010\tY9CZFV>";
        objectArray[119] = "cr;UBJ<\"l\n{\u01beX\"/\t\u001d\f&(5\f\u0000";
        objectArray[120] = "' $8tK1+wyHC'\u007f)|4T0K%{4X,\u007f3\u0007%B0/4m3TshH68_;t2kxYt\u0010";
        objectArray[121] = "v[2(M_)\u000bewt\u00d9M\u000b&t\u0012\u00193\u0001<q\u000f";
        objectArray[122] = "\u001eZx\u0005`s\u0015L{\u0012\u0001(\fK\u0001\u0004q4e\u000e Scr\u0004A,\u0019qH";
        objectArray[123] = "cQ\u0005cK1&[Amr\t\u0012,>V?HcQ\u0005cK1&[Am";
        objectArray[124] = "NXz#Hg\u0011\b-|q\u013fuRm8K$\u0019\u0005o\"\u0003";
        objectArray[125] = "`60o\u0019`&%uc&}u+jkJO!o:2\u001c\u0018bgw}Cuw641&`ymi3^&j(e\f";
        objectArray[126] = "Va\u0004d''\u0012o\u000e2s\u001d\u0001m\u00013\u001e#\b6\u0005e\u007fl\u0004|\u0017_";
        objectArray[127] = "=GF\u0018\u0012r=\u001a\u0018Bxc9^\u001aRx4>V\u0017W\u001cr3ML(A6#G\u001cK\u001ao|\u0014\u000f(I~%U\u0019R\u0014>#\u001a}";
        objectArray[128] = "jT.-N!\"[#3BD6Q0;\u0013))8u=\t>=St9\u001c%,8u=\u0010\u007fj\u000213\u001a)>8";
        objectArray[129] = "\\\u0013\u00000P \\PV.lt@\u001dk#\brQ\u0000V()rK\b^#\u0016\u001b\u0014\u000fIqQk_\u000eHw\b\u001b";
        objectArray[130] = "\u001c*iE3xK(s\r\n}\u00120s\u0000Ly\t\u0010u\u0019gov>j\u00020-\u001aih\u0018x\u0014";
        objectArray[131] = "\r)\txioH#MvPVr^8\u0017n-O}Ln+'\u000bs";
        objectArray[132] = "\u0018xCN7y\u001ao\u0010Ob\tNz\u0007t7b@o\u001aC<u!-\u0006\\0vEk\u000bGk\t";
        objectArray[133] = "x<T\u007fu\u0000p}_gD\u001buaMv\u0003\u000b\u001caQ{6\bld\\y*ex<T\u007fu\u0000p}_gD";
        objectArray[134] = "\u001e)`gT,Ay78m\u043f%v5=\u000e8Xp4h]";
        objectArray[135] = "Z\u0004\u0002j!\u0017\u001fY\u000e,d~\u0006]\u0017\u0012$\u001e\t\rT/o\u0017\u001eDP\u0012$N\u000eLS{a\u0013\u0002\n\u0016\u0012";
        objectArray[136] = "F6\u00128)G\u0019fEg\u0010\u01bc}f\u0006dv\u0001\u0003l\u001cak";
        objectArray[137] = "(TlVs\u0005?U1J\u001f\u000f5T<Cs=a\u0017`\u001f\u001fSaK!H`\u000e<\u0016g^\u001f";
        objectArray[138] = "vW\u0006_o\u001f0Z\u001d\u0004\u0010\u00004N\u0015I\u0010A1X\u001eJt\u0007<CE5)A-\u0010\u0019\ttC!V\t5";
        objectArray[139] = "^>Os\u001b`\u001d;]v\u0013\u001a\biNV\fV\nj[l\u0012fg8C,\f*\u0006zV{\u0013\u001a[u\u000fkF{\u0019`Xtv&\u00169H!\u0017d\u0003nW\u0011";
        objectArray[140] = "b%t4,h)uw?$R4ss\u001ey47suE./)tp!h\"2/\u000f";
        objectArray[141] = "J\u0012{A'F\u0013J\u0019\u0002-I\fG^\u0012DP\u001f[|\u0002y\u0017\u000e@\u0019G|OLIr\u001e$-";
        objectArray[142] = "\u001f P3\u0000\rH\"J{9\u001b\u00187A\t\u0000\u0000\u001bgV9E\u0013\t?L\t\b\u0011\u0013/IsUQ\u0015`-";
        objectArray[143] = "\u0002gex}_Dt tBB\u0017z?|.p@9a*y'@{-q=C\u0006v6*B_\u001b<<$:\u0019\by0\u001b";
        objectArray[144] = "Z9F>]1]hX*\bO\u0018nE#[2\u0007h%<L&\u0006<O/\n%\u0007\u0005A/W=\u000euD\"U!c<\u0019>Q/\rjBv\b\u007fc<\u00183[5\bw\u001f-S,c";
        objectArray[145] = "K*V7mn\u000ew\u0001g\u0007?\u001a36?c-\u001aOT':*G.\u00162m5w";
        objectArray[146] = "\u007f0D\u001a9\" `\u0013E\u0000\u0139D9SC`\"-6@\u000ez";
        objectArray[147] = ">K%:\u0001\u001f<Zsef\b+G+f\n:\u007f\u0003{<_m?E x\u0016\u0012vC40f";
        objectArray[148] = "/k\b&H\t m\u000f0$Lqa\u0004KYYav\u0017v\u001eHz\u0013";
        objectArray[149] = "m\u0015M*xV3RV>;<;FQ\u001c,W7FQD|\u0003mQRu.W(Y\u0016D";
        objectArray[150] = "bqM\u0004mmmwJ\u0012\u0001)0lK\u0017lS g]\f\u007fngvFi=\"`s\u001c\b\u007f77l,";
        objectArray[151] = "\u0007ewRj5Pgm\u001aS2\u0017vc\u0014>\u0012\n}d\t<$\u0017rv\t4?m!w\u001a9&\tgz\u0001bYWfx\u0002,=\u0011kcYS3\u0013f0Q?d\u0011|xh";
        objectArray[152] = "\u0014\u0005w8{#R\blc\u0004<S\u0012~.~&H\u0017\u0005/j6K\u00068h{-.\u0005k#a9\u0013Bz8\u0004}S\no-`;^\u00114R";
        objectArray[153] = "\u00016FX:*\u000e0ANVuB#]\\*sDN\\_ix_uWIjo>";
        objectArray[154] = "\u007f\u000b;s+jp\r<eG=,\u001f\u0013z#T.\u000b$&~31\u000f:uGj'I8$&%+\u0003*\u001e";
        objectArray[155] = " =\u0000AOj\"gK\u00161}!{\u0010P\u007fa'd\u0018TMg;nq\u0012Lt7~\u0015TAol\u0001KUCl\"e\rXX7]";
        objectArray[156] = "\f4>j\r\u0013Nk6?\u0005pNi{LU\u0016^iccQ\u001c5:`=^JTulwLp\u0004tavX\nY4g9<";
        objectArray[157] = "&\u001e%&\u000e\u0013mN&-\u0006)pH\"\u0012[RdL1:6\u0013bW4(RUoLoW";
        objectArray[158] = "q\u0019o\u000eIHs\b9Q._d\u0015aRBm0Q1\b\u0013:6\u0011`XB\u00049\u0017gN.";
        objectArray[159] = "MR\u0000(i\u0013\b\u000f\fn,z\b\u0005)1.\u0006t]\u001518\u0016JR\u00136.z";
        objectArray[160] = "\u0019\rSi=}MQ^qg\u0005K[\u000b`U<\u0019\u0004U\u0018zuN\u0007\tjxd\u0018Xn";
        objectArray[161] = "\u000ffGmz/\u0002o\u0005d@\u0006 Kg\u0001/)\u001cn\u0001c\" ^g";
        objectArray[162] = ";9|rVOdi+-o\u028a\u0000ih.\t\t~cr+\u0014";
        objectArray[163] = "t(CMk)|iHUZ(wwHw3(m|'M;,b|WH6.~\u0011";
        objectArray[164] = "?+9\u0016\r&cuf\fgv]!*\u001a\rh9g'\u0001V\u0017";
        objectArray[165] = "yKC\u0000SPiCI\u0010,\u0007iKQ\u0013Wj'M\u0010\r\u0016\u000bhAZ\u001f,";
        objectArray[166] = "?IKn!X|LYk)\"i\u001eJ\fpS;\t\u0006m2Fl\u001660=\u001f|CWr(Hcs";
        objectArray[167] = "4\u007f\"8\u000frc}8p6a$`#o6'?ofy\u0006b,}>c6/.g.fLrnaa\u0002";
        objectArray[168] = "]\u0006(<JqR\u0000/*& \u000f\u0002I,H>\u0007\u0000tkY%bB8l\\\u007f\u0003\u0000-;CO";
        objectArray[169] = "hB#\u0006g\u0017-Hg\b^\u0003/\u00046\r%nj\bb\u0013n\u000f(\u001d5\f^P1C=S?\u001f=\t/i";
        objectArray[170] = "z\u0014g8\b\u0012$\u0004|yn@c,m3\u0012)!Pl+\u000fJz\t3x\u001c)'\u0010m%\u0002\u0017(\u0016j3n";
        objectArray[171] = "rF;==\u0012$\u00136.jt.Bw41\u0018\u001c\u00136kmLK\u0015v&<\u000b/S{=gtz_m%2\u000e'\u001fkjV";
        objectArray[172] = "]:_:\u0003oR<X,o*\u001e8S>\nQ[rS/S8\u001e/_i\u0016Q";
        objectArray[173] = ",D\u0015Lm.jI\u000e\u0017\u00121jP\u001dZi\u0015wE\u0007&(7dS\u0018Bn:\u007f\bg\u0018upt\u0003\u0006Wy:f9";
        objectArray[174] = "2\u0010U1/\u0001m@\u0002n\u0016\u039f\t\u0019Bhv\u0001`\u0016Q%l";
        objectArray[175] = "5TQ|t\u001f?NTaH\u001ahU+{$\rhOk$/[g\u0013\nk#\u0011u)[gr\u00079WQ}w\u001a\u0005";
        objectArray[176] = "PJL\bIfR[\u001aW.{EFyOTuNU\"\tSfBEFO^}\u0019:";
        objectArray[177] = "7VDs0\u0010!\u0016^h\t\n=_Fos\u001d\u0016A]Ht\u00144&\u0007\u007f4\n`GEjc\u0015P\u001aJ3s@1X_dlp";
        objectArray[178] = "\u0006\u001a_\u000frGO\b\u0000\u0001|\u007fT\u0017\u0003\tB@\u0001Kf\te\u0011\u0004\u0017\u0014\u000btG[p";
        objectArray[179] = "cV|H\u007fAxJ'G\u0013@}CrFD\u0017#\u0014***Eq\u0014,\u0014r_`\u001e'";
        objectArray[180] = "0E{H}pfA\u007fWC6ZBf\\)e>\u0004kGr\u001a`\u0005iD<~&\br\u001fC";
        objectArray[181] = "+&\u007f[\u0005\u0002m+d\u0000z\u000bh&dU\u0001'~=jK\u0017-x `1@\u001bc1rU\u0006\u0016xj\r\u000f\u001d\\sal@\u0011\u0016a[";
        objectArray[182] = "_M\n\u001c+K\u0006\u0015h@.\\:\u001c\f\\% \u0019\u001b\u0019D6\u001d^\n\u0002!";
        objectArray[183] = "\u001c\u0011'\rU\u0011CApRl\u041e'\u001b0\u0016VRKL2\f\u001e";
        objectArray[184] = "4\u0004\u0014\u001fYq;\u0002\u0013\t5.p1\u0010\nI>\u000bB\u0012HWuj\r\u001e\u0002EO";
        objectArray[185] = "/v\u0001:\u0010Y)wTi~\u024a\u0010uE8\u0013H.zC?\u0005$";
        objectArray[186] = "\\v\u001fjZ\b\u0014y\u0012tVm\u000e}\u0018o\u0006\t\b\u001aGj\u0015\u0007\u001a~\u0001g\u000e\\e#\u0011u\u001aP\u0000k\u001ex\u0004\\e";
        objectArray[187] = "fg98y! t|4F<szc<*\u000e\"=?dyYgxh\"6&.~|jF!\u007f<`d>glyl[";
        objectArray[188] = "g*2V\u001c(8ze\t%\u05d9\\!:IFl<6k\u0000G";
        objectArray[189] = "D\u001fMkFB\u001bO\u001a4\u007f\u04de\u007f\u0016Z2\u001fB\u0016\u0019I\u007f\u0005";
        objectArray[190] = "HJ.YSX\u0003\u001a-R[b\t\u0018/S\u0006bK\f'B\u0014\u0006\r\u0001<\u0019k\\\u0016K7\u0012\n\u0013\u001a\u0001%(RY\n\u0000m\u0012\u0019\t\t\u000be(";
        objectArray[191] = "\"rz-0l:sx#\u000b8/4K0o:B(d8d(x8l2tW";
        objectArray[192] = "\u0011e2Stm\nyi\\\u0018l\u000fp<]O;Q%e1h~^o4^\u007f\u007f\u0003s";
        objectArray[193] = "M\u0001aR$,MB7L\u0018lW\u0013=@esQs\"Wqr\u0005\u00191\u0011rs<B JisF\u001f`L&\u0017";
        objectArray[194] = "\u000fR`9mEP\u00027fT\u04634\r5c7QI\u000b46d";
        objectArray[195] = "<;}kT d!la_\u001ek1}5\u0002I>a,mn'l`y:\bq9mjm";
        objectArray[196] = "`x\u0010ezqb\"[2\u0004eg%\u0007p\u0004'`6\u000bs`am-P\f5m{5\u0005vh-}za";
        objectArray[197] = "VkN\u0005\\G\u0003?G\u0016\u0000,\n9#\u0007\u0015F\r>L\u001c\t\u001d\u0002";
        objectArray[198] = ">ws\u00110\u0017uvr\u0017igfbETl\nau\u000b\u0014p\u0015mfoR}\u000e6\u00195I7\u0005=xzE}\u0017\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[199] = "H\tp}\u00196\u0017Y'\" %s\fviK=\u001eXpe\u0018L\u0016\u0006kpQ!B\u0000g# ";
    }

    private static Class calcClass_483(long l, long l2) {
        Class<?> clazz = null;
        int n = ClientboundSystemChatPacketUtil2.calcInt_641(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ClientboundSystemChatPacketUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1449(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1450(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1451(long l, long l2) {
        int n = ClientboundSystemChatPacketUtil2.calcInt_641(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ClientboundSystemChatPacketUtil2.calcClass_483(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ClientboundSystemChatPacketUtil2.calcClass_483(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ClientboundSystemChatPacketUtil2.calcField_1449(clazz3, string2, clazz2)) != null) {
                    ClientboundSystemChatPacketUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ClientboundSystemChatPacketUtil2.calcField_1450(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ClientboundSystemChatPacketUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ClientboundSystemChatPacketUtil2.calcClass_483(502608672907186L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1449(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1450(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1451(long l, long l2) {
        int n = ClientboundSystemChatPacketUtil2.calcInt_641(l, l2);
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
                clazz3 = ClientboundSystemChatPacketUtil2.calcClass_483(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ClientboundSystemChatPacketUtil2.calcClass_483(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ClientboundSystemChatPacketUtil2.calcMethod_1449(clazz, string, clazz2, n2, classArray2)) != null) {
                        ClientboundSystemChatPacketUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ClientboundSystemChatPacketUtil2.calcClass_483(502608672907186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ClientboundSystemChatPacketUtil2.calcMethod_1450(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ClientboundSystemChatPacketUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ClientboundSystemChatPacketUtil2.calcClass_483(502608672907186L, 0L);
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

    private static MethodHandle calcMethodHandle_483(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == '\u00ce' || c == '\u00fe' || c == '\u00f1') {
                field = ClientboundSystemChatPacketUtil2.calcField_1451(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ce' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ClientboundSystemChatPacketUtil2.calcMethod_1451(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_636(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ClientboundSystemChatPacketUtil2.calcMethodHandle_483(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_714(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_3().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ClientboundSystemChatPacketUtil2.class, "calcObject_635", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ClientboundSystemChatPacketUtil2.class, "calcInt_640", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ClientboundSystemChatPacketUtil2.class, "calcLong_29", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_3() {
        try {
            return MethodHandles.lookup().findStatic(ClientboundSystemChatPacketUtil2.class, "calcObject_636", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

