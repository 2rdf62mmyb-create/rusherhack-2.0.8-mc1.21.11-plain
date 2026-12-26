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
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ClientboundSystemChatPacketUtil
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final StringSetting stringSetting;
    private final BooleanSetting booleanSetting_1;
    private final StringSetting stringSetting_1;
    private final Timer timer;
    private final BooleanSetting booleanSetting_2;
    private final StringSetting stringSetting_2;
    private final BooleanSetting booleanSetting_3;
    private final StringSetting stringSetting_3;
    private final BooleanSetting booleanSetting_4;
    private final NumberSetting<Float> numberSetting;
    private final StringSetting stringSetting_4;
    private final BooleanSetting booleanSetting_5;
    private final BooleanSetting booleanSetting_6;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive var1_1) {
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

    public ClientboundSystemChatPacketUtil() {
        long l = longValue ^ 0xFECA0B1FA5DL;
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil = this;
        long cfr_ignored_0 = 0x44BFCC50D1E14E18L ^ l;
        long cfr_ignored_1 = 0x2726E50BA5459075L ^ l;
        super("AutoReply", "Automatically reply to messages", ModuleCategory.CHAT);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil2 = this;
        long cfr_ignored_2 = 0x780E3BC0C4A75BF3L ^ l;
        long cfr_ignored_3 = 0x110D919E2854F660L ^ l;
        clientboundSystemChatPacketUtil.booleanSetting_3 = new BooleanSetting("GlobalChat", "Trigger reply for global chat messages", 5 >> 3);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil3 = this;
        long cfr_ignored_4 = 0x32E85E428C31348FL ^ l;
        long cfr_ignored_5 = 0x7DD103CFCB5721B7L ^ l;
        clientboundSystemChatPacketUtil2.booleanSetting_5 = new BooleanSetting("Mentions", "Trigger response on mention of the player's name", 3 >> 1);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil4 = this;
        long cfr_ignored_6 = 0x4DFB3F0C2BB60DCBL ^ l;
        long cfr_ignored_7 = 0x58AD4C2429EB7A8BL ^ l;
        clientboundSystemChatPacketUtil.stringSetting = new StringSetting("TriggerText", "Text that must be in the message to trigger a reply", "");
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil5 = this;
        long cfr_ignored_8 = 0x2A7D6E97803CA17AL ^ l;
        long cfr_ignored_9 = 0x392DA48F6E0BE6EL ^ l;
        long cfr_ignored_10 = 0x87BC6777D03FEABL ^ l;
        clientboundSystemChatPacketUtil.stringSetting_4 = new StringSetting("Reply", "The response for global chat messages", "Hello [name]");
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil6 = this;
        long cfr_ignored_11 = 0x14BC76584AE3AFFEL ^ l;
        long cfr_ignored_12 = 0x31AD4B1E9B29B95AL ^ l;
        clientboundSystemChatPacketUtil.booleanSetting_1 = new BooleanSetting("Whispers", "Trigger reply for whispers", (2 ^ 3) != 0);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil7 = this;
        long cfr_ignored_13 = 0x908993074DA832CL ^ l;
        long cfr_ignored_14 = 0x4FBDAD1E44784621L ^ l;
        clientboundSystemChatPacketUtil.booleanSetting_2 = new BooleanSetting("Friends", "Reply to friends", 3 >> 1);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil8 = this;
        long cfr_ignored_15 = 0x5AB581C5EFB57B33L ^ l;
        long cfr_ignored_16 = 0x3C274836A1D41B55L ^ l;
        long cfr_ignored_17 = 0x496404AD1E40F13BL ^ l;
        clientboundSystemChatPacketUtil.stringSetting_1 = new StringSetting("Reply", "The response for friends", "/msg [name] I am AFK right now, please message me later").setNameVisible((2 & 5) != 0);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil9 = this;
        long cfr_ignored_18 = 0x4659321D55016DBL ^ l;
        long cfr_ignored_19 = 0x31A08BE710BF7FE1L ^ l;
        clientboundSystemChatPacketUtil.booleanSetting_6 = new BooleanSetting("Enemies", "Reply to enemies", (2 ^ 3) != 0);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil10 = this;
        long cfr_ignored_20 = 0x6BE3A89714AFDBDEL ^ l;
        long cfr_ignored_21 = 0x663BFA2EA975BA12L ^ l;
        long cfr_ignored_22 = 0x231C4A71265E694BL ^ l;
        clientboundSystemChatPacketUtil.stringSetting_2 = new StringSetting("Reply", "The response for enemies", "/msg [name] kys").setNameVisible((2 & 5) != 0);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil11 = this;
        long cfr_ignored_23 = 0x792B7F2FC9D51B36L ^ l;
        long cfr_ignored_24 = 0x1E84BD9DA84B200L ^ l;
        clientboundSystemChatPacketUtil.booleanSetting_4 = new BooleanSetting("Randoms", "Reply to randoms", 5 >> 2);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil12 = this;
        long cfr_ignored_25 = 0x17B7EB88601BF932L ^ l;
        long cfr_ignored_26 = 0x2C7F4DC57E671E5L ^ l;
        long cfr_ignored_27 = 0x7CEDFEF55EBD8962L ^ l;
        clientboundSystemChatPacketUtil.stringSetting_3 = new StringSetting("Reply", "The response for random players", "/msg [name] Who are you? Are you relevant enough to be telling me such things?").setNameVisible(5 >> 3);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil13 = this;
        long cfr_ignored_28 = 0x5F873837F8F36004L ^ l;
        long cfr_ignored_29 = 0x38403F20902CCBC1L ^ l;
        clientboundSystemChatPacketUtil.booleanSetting = new BooleanSetting("FocusCheck", "Only trigger while not actively tabbed into the game", (3 & 4) != 0);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil14 = this;
        long cfr_ignored_30 = 0x2A0F1CB3F3D6A845L ^ l;
        long cfr_ignored_31 = 0x6E3D6B3A44995765L ^ l;
        clientboundSystemChatPacketUtil.numberSetting = new NumberSetting<Float>("TriggerDelay", "The time to wait in seconds before being able to reply to another message", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(5.0f)).incremental(0.1);
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil15 = this;
        clientboundSystemChatPacketUtil.timer = new Timer();
        Setting[] settingArray = new Setting[3];
        settingArray[5 >> 3] = this.booleanSetting_5;
        settingArray[5 >> 2] = this.stringSetting;
        settingArray[2] = this.stringSetting_4;
        clientboundSystemChatPacketUtil.booleanSetting_3.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 & 4] = this.stringSetting_1;
        this.booleanSetting_2.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2 ^ 3];
        settingArray3[3 & 4] = this.stringSetting_2;
        this.booleanSetting_6.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[2 ^ 3];
        settingArray4[3 >> 2] = this.stringSetting_3;
        this.booleanSetting_4.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[3];
        settingArray5[3 >> 2] = this.booleanSetting_2;
        settingArray5[2 ^ 3] = this.booleanSetting_6;
        settingArray5[2] = this.booleanSetting_4;
        this.booleanSetting_1.addSubSettings(settingArray5);
        Setting[] settingArray6 = new Setting[4];
        settingArray6[3 >> 2] = this.booleanSetting_3;
        settingArray6[5 >> 2] = this.booleanSetting_1;
        settingArray6[2] = this.booleanSetting;
        settingArray6[3] = this.numberSetting;
        this.registerSettings(settingArray6);
    }

    private void setString(String object) {
        Object object2;
        long l = longValue ^ 0x22D4CF6050E0L;
        String string = PlayerInfoUtil.getString_4();
        ClientboundSystemChatPacketUtil clientboundSystemChatPacketUtil = object3;
        Object object3 = object;
        object = clientboundSystemChatPacketUtil;
        boolean bl = ((String)object3).isBlank();
        if (string == null) {
            if (bl) {
                return;
            }
            bl = ((String)object3).startsWith("/");
        }
        if (bl) {
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            String string2 = ((String)object3).substring(4 ^ 5);
            ClientPacketListener TrapezoidHeight = class_7462.connection;
            TrapezoidHeight.method_45730(string2);
            object2 = object;
        } else {
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            Object object4 = object3;
            ClientPacketListener VeryBiasedToBottomHeight = ChatTypeDecoration.connection;
            VeryBiasedToBottomHeight.method_45729((String)object4);
            object2 = object;
        }
        ((ClientboundSystemChatPacketUtil)object2).timer.reset();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ClientboundSystemChatPacketUtil.longValue = VectorUtil.calcUtil3_2(1915408979491991525L, 7516345775535696797L, MethodHandles.lookup().lookupClass()).calcLong_10(4390086293356L);
                ClientboundSystemChatPacketUtil.listOfObject = new Object[95];
                ClientboundSystemChatPacketUtil.listOfString_2 = new String[95];
                ClientboundSystemChatPacketUtil.doVoid_199();
                ClientboundSystemChatPacketUtil.map = new HashMap<K, V>(13);
                var0 = ClientboundSystemChatPacketUtil.longValue ^ 12063050274171L;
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
                var9_3 = new String[36];
                var7_4 = 0;
                var6_5 = "\u00af\u00ce_\u00b7\u00ef\u00f3y%<\u0002\u00ad\u00b9\u00af\u00f9\u0004\u001dmi\u0005\u00d1??\u00c7\u001e(\u00cb\rz\u0013\u00ff\u00f3\u00b7\u0016I\u00f7\u0016\u0082\u00ae];\u009d\u00bd#\u00d44\"\u0019\u00f0\u00ff`I\u00bfVN\u00f6E\u0012'G2\b\u0098\u00d8\u0016Y0~YY\u00e1\u00ae:o\u008a\u00a9=]M\u00b1\u001b\u008d\u00c4J\u00eaHN ;\u00b4\u00d9\u0080'%\u000f\u00be5\u0097\u0001\u0010\u00d0\u00ee \t\b\u0086\u00be\u0090\"\u0093\u00a4<\u00e2\u00cb\u00fd0H0\u009f\u001b\u001b\u00db\u00c5\u00e0,]9\u00d7\u0014\u00dc\u00dc\u00a1\u0007\u00beB\u00e0\u0017\u008e_T\u001a\u0099\u0080\u00ba\u00a6C\u0083\b\u0081)`\u009e\u00bc\u00a7vRUFQ\u00e7\u00d2o8\u00c2 S\u001c\u00cb\u008e\u00e5\u00a7_\u0002\u001e\u00f6\u008bX\u001dc\fTZ\u00e5\u00e3\u00c5\u0016\u00bd*\u009b'\u0083\u0000.\u00b48\u00d7\u00040\u00e1n\u009c l\u00ff\u00ea\u00fb\u00f2\u001eYb\u00f0\u0007>K\u0094J(\u0086\u00e6\u0015\u0088F\u00f7e\u00bcPJQ\u0000\u0087^C\u008a\u00d2d\u0086@\u00bc\u0003\u00a5\u00feO?\t\u00ff(\u0010\u00c7\u00b9\u0012G\u009d\u00a1\u0080\u00c8\u00d1\u00f3pl\u00f7\u00c0v\b\u0018\u00ce\u0092\u00fb#\u0016,\u0096\u0010\u00ef12\u0014\u00c2(\u00d7\u001b\u00dc\u00dc\u00b6\u00e5\u0001\u00aaq`\u0010\u00a4c\u00b7\u00be9\u0082\u00bb\u008e*rT\u00f5\u00c2>e-8\u00f0\u00fc\u00ee\u001f\u00bdQE\u00e4_\u00ba\u0081oH\u00da-\u0002\u00a9\u0010`\u0081o%\u00a7\f\u000fS\u00f3<\u00ba\u0097,\u0092?\u0018\u0096\u00b8\u00e9u\u00ba7\u0004\u009b\u00e1jy\u00be\u00ca\u00e8\u0098Z\u00feWpa\u00c3\u00a8\u0010\u00a5\u00bc\u0085\u0081W\u00e0\u00a4k<\u00b8\u00d8\u0096\u0010'y\u00e28\f37\u00c9\u00d8\u00af\u00eb\u0006\u00ee\u00ff\u00ef\u00d1\u0014\u00a2H-\u00ed\u00fco\u00e4\u00a3NR\u00fa&\u00cc\u0096\u00e2\u0004V\u0099\u00aa\u00d1h\u009aU\u00e2\u009b,\u00ab\u00b7\u00d2o|\u008e*d\u00bb\u00d8\u00e4.\u008a\u001ec\u00a3\u0097 \u00a5\u00cf>\u00fe\u00af98K\u00d4\u009f\u00a4*bh\u00a0\u00f2e\u00b1@\u008b\u0014D\u00a3\u00d3U\u001f\u00e7\u00c1\u001a&\u00de\u00fe\u0010\u00c0\u0001\u0092\u00f8\u008e\u00d5)V]\u00b5C\u00e2\u001fK\u0080JP<\u007f]\u00f2J\t\u00f0\u00a1\u0014\u0081\u00db\u00b9*\u0098\u00994\u00bf\u0098\u00b45\u0085I\u0081\u00d4yF\"\u00d2\u0082*j\u0099\u00b5\u00bfiu\u0007\u00ed\u00c7]+\u00f4\u00f0\u00b1\u0088R\u00e3\u000b\u0088\u00b7\u00f9\n\u00f9\u0085\u0092)\u009e9\u0085F\u00e3\u00b8K\u0002\u00dbG\u000f\u00b7\u00bb[\u009b\u00b6\u00f3d\u00bd\u00b4\u0094w\u00e0X0m*\u00b6\u00ad1|\u00bb}\u0000~\u001er\u00afVq\u0087C\u00b9\u00c3\u00e5\u00ac\u00eamU\u00c4\u00a3\u001c\u00a9r#\u00f0\u00ae\u00f9\u00bd\u00b4\u00cbS\u00c1e\u0007r}\u009b\u00e4\u0015M\u0011}\u0010\u00e4\u0015E\u00cbt\u00b1!\u00a3q\u00de\u00cb\u00eb\u00f1\u0016\u0004\t\u0010\u00cc\\\u0096?\u00de\u00d6\u00ca\u00ca\u00c4;N\u00c5<\u00eb\u0092A\u0010dW\u00d7\u00a2z\u00bf8\u00b4\u0089>c\u0098\u00fai!I\u0010\u0096%\u00d8\u009cuP+\u00ba\u00c4\u00ae\u007f\u00ee\u0003*\u001d\u001f\u0080\u00f5\u00f4\u0000T\u00d9\u00e9'\u00f9wz\u0094)\u00f22e\u00b6\u0081\u00dd\u009e\u0019\u0010\u0081 0\u0084\u00e3\u00a9}\u00c3_\u0092\u00d9=j\u00b8\u000f\u00a2\u001e\u0012\u00ccj\u0000%Oc\u0015\u009e\u0018\u00b6\u00bc\u00e3\u00e25\u008b\u0013\u00bf\u00d6\u00db\u00f6\u00f7$\u00fdR\u00c8G(q(b\u00dc%\u00a6\u0084T\u00a7\u00aaT\u0087\u00d9=Y[\u0006\u0016IH\u008a\u00cb\u009b\u00f0\u0093\u008f\u00cb\u00b7\u00df\u0011\u0084\u007f\u00d0e\u0095\u0093ku\u00d6\u00cf\u00c53\u00e8X}.\r\u00d1a\u0016\u008cfA\u0087\u00ca\u00115n\f\u008b\u00c4\u00cd\u0010H\u00ad&\u0080+m\u00d1E\u00c4F\r)\u0098\u00ea\u00e7\u0000 \u0012\u0088\u00e6\u0085\u00c3w\u0001\u00d8f\u0011\u0080\u0004\u00e3.\u00ecW\u00f3\u00f7\u00df\u00ac\u00ad\u00e2\u009e\u0089\u00f6\u0099QU\u001b\u00af8\u00eb(7\u00a8+\u00e6\u00b5\u00ba\u009f\u0083l\u00ee\u00de$\u00f5\u00f7\u00ae%\u0005\u0010y\u00da\u0086\u00fc\u00a6\u00fd\r\u00ac\u007f!+1t\u00a0\u00ce\u00f7\u0081\u00ack\u000f\u0088x\u0010z\u00f8\u00ae\u0099D\u00cc*a\u00a8\f.0\u000f\u00f8\u0094P \u0096\u00df\u00d4k\u00187\u0006\u0007\u00dbT\u00ef\u0091\"\u00c4\u00b2V\u00f1\u0089\u00c6\u0081\u008b\u00c3\u00cft\u009c\u00ddI\u009e\u009b\u001d$\u00e7\u0018\u009eE?\u008d?\u0011\u00bc'=\u00d9\u00d4-\u007fY\u00f5\u00a1\u00d3:\u001du\u001b\u00df^SX\u00f8;\u0083\u00ecw\u00d0\u00aaa}@\u0093\u00b3\u00c1\u00f9+\u00b4\u00d8JH\u00c7\u00ae[\u000f1\u00fe\rz\u00d6\u00dfW\b\u00dd1j\u0016\u00d5\u00836\u0092\u00b7\n\u00b5(H\u00a5\u00140\u008b\u00bf\u0099V\u00ce\u00f5\u00b5\u00ff\u00cd\u00a6S\u00c3_$'\u00c1\u00a9*'a\u00bei@\u0089\u00e8\f%[$)\u0083zM\n9\u00ab\u00ad=\u00a7q\u0017\u0018\u00e2\u0014G\u008c\u0081\u00f6\u0013\u00fb\u0087:W\u0081\u0081\u009b\u008a\u001c\u001fN\u00cbM\u00e6\u00c7_g\u0080)\u00970\u0019\u00e3\u009f\"\u0011f\u00fd`\u001d\u00b9\u00d7{\u0014M\u00abdA%\u0085:\\\u001aR\u00a7o\u0011\u00f3UNv\u00b5E\f\u00d0~A\u008eL\u0091i7\u008fu\u00e2Z\u0088\"%\u00dd\u00d1\u000b\u0001\u00de.\u0010\u00a6\u0012d\u00b5\\Z8\u00adP\u000e\u00ba\u00a9\u00f2\u0012\u00bc\u00de\u00c8\u0001vy*\u00ccZ\u00f1\u00dc\u00ce\u00fa\u00c8\u00b7B\u0015\u0013\t\u00f4\f\u001fKmA\u009d\u0094e\u00a9j\u00cf\u00d6\u00ea\u00a5o\u0000\u00aa\u00f8\u00f8\u00bf\u00b3\u0015t\u00daW_-\u00aa\u00fecf\u00c0\u009a\u00e2\u0016\u00ba@\b\u0086\u001d2D\u00023md\u0092\u00dc\u00b5W2\u009ef\u00aa\u00d2\u0084\"7\u0088\u00b25\u009fa\bN\u00f5 c\u00d8\u00f3\u00167;\u0090\u00eeb\b4\u0094\u0002\u00a3\u00fc\u00acX+B\u00c3%\u00f9'\u00ac\u0098\u00b1b@n\u00fe\u00c6\u0010\u0016\u0081X\u00f0\u00f4Y\u008bB\u00f5\u00a5\u00cbW\u00c2\u00e0+gY\u00ce\u00f8e\u00a5\u00a5\u00d8\u00de\u009f\u00b9Vnv/\u00b1V\u001a\u00e9&\u00b4\u0088\\\u0082C>\u00a5\u00b42w\u00d9K\tY\u0005\u00fdV\u00baI\u0011\u00b2\u00a4m\u00ca1%c\u00fd\u00f6\u00b2\u00f9\u0095\u00be\u00a2\u0011D\u009f<\u00af\u00cdp\u00e2Ru\u000b\u00a2\u008b\u00a8R8|\u00cdsl\u00a9\u008b`X\u00073\u0095\u0014\u0088@u\u009b\u00f3\u00d1\u0091R\u009b\"\u00ea\u0093N\u00e5`\u0018s\u0090\u00b4\u00b1\u00baM\u00acj%q\u00e5\u00e6\u00e7\u009c\u00e0\u00eba\u00da\u00c1:\u0089\\\u0089\u0082\r\u00dc\u00b1R\u00e6hZ1\u008d\u009a\u0081\u00073\u00d3f\u009d\u008f\u0011B\u00f5\u00ee\u0089Q4\u000e\u00efI\u009e*\u00bc\u00a9/:\u00bdm!\u0086\u00c7\u00c8d\u001f\u00b7\u001c\u00b7\u00fc\u00d4\u00b9\u00fb\u00a5_\u00aa@T\u00f9\u00ca\u00ef\u00eb\u00bf\":\u0095\u00cc\u00e9r\u001b\u00df1^\u009a\u00b1\u0091\u00e7\u0003I\u00c3\u00bcM\u00afz\u00e4\u0093\u00d4\u00f2\u0080\u00e3$\u0005\u00f6UZ\u00b5\u0011\u009eW\u000bH\u00aab\b\u0002j\u00cb|\u00fc*\u00e3\u00a4]~\u0095\u00f5\u00e2\u00adxd{";
                var8_6 = "\u00af\u00ce_\u00b7\u00ef\u00f3y%<\u0002\u00ad\u00b9\u00af\u00f9\u0004\u001dmi\u0005\u00d1??\u00c7\u001e(\u00cb\rz\u0013\u00ff\u00f3\u00b7\u0016I\u00f7\u0016\u0082\u00ae];\u009d\u00bd#\u00d44\"\u0019\u00f0\u00ff`I\u00bfVN\u00f6E\u0012'G2\b\u0098\u00d8\u0016Y0~YY\u00e1\u00ae:o\u008a\u00a9=]M\u00b1\u001b\u008d\u00c4J\u00eaHN ;\u00b4\u00d9\u0080'%\u000f\u00be5\u0097\u0001\u0010\u00d0\u00ee \t\b\u0086\u00be\u0090\"\u0093\u00a4<\u00e2\u00cb\u00fd0H0\u009f\u001b\u001b\u00db\u00c5\u00e0,]9\u00d7\u0014\u00dc\u00dc\u00a1\u0007\u00beB\u00e0\u0017\u008e_T\u001a\u0099\u0080\u00ba\u00a6C\u0083\b\u0081)`\u009e\u00bc\u00a7vRUFQ\u00e7\u00d2o8\u00c2 S\u001c\u00cb\u008e\u00e5\u00a7_\u0002\u001e\u00f6\u008bX\u001dc\fTZ\u00e5\u00e3\u00c5\u0016\u00bd*\u009b'\u0083\u0000.\u00b48\u00d7\u00040\u00e1n\u009c l\u00ff\u00ea\u00fb\u00f2\u001eYb\u00f0\u0007>K\u0094J(\u0086\u00e6\u0015\u0088F\u00f7e\u00bcPJQ\u0000\u0087^C\u008a\u00d2d\u0086@\u00bc\u0003\u00a5\u00feO?\t\u00ff(\u0010\u00c7\u00b9\u0012G\u009d\u00a1\u0080\u00c8\u00d1\u00f3pl\u00f7\u00c0v\b\u0018\u00ce\u0092\u00fb#\u0016,\u0096\u0010\u00ef12\u0014\u00c2(\u00d7\u001b\u00dc\u00dc\u00b6\u00e5\u0001\u00aaq`\u0010\u00a4c\u00b7\u00be9\u0082\u00bb\u008e*rT\u00f5\u00c2>e-8\u00f0\u00fc\u00ee\u001f\u00bdQE\u00e4_\u00ba\u0081oH\u00da-\u0002\u00a9\u0010`\u0081o%\u00a7\f\u000fS\u00f3<\u00ba\u0097,\u0092?\u0018\u0096\u00b8\u00e9u\u00ba7\u0004\u009b\u00e1jy\u00be\u00ca\u00e8\u0098Z\u00feWpa\u00c3\u00a8\u0010\u00a5\u00bc\u0085\u0081W\u00e0\u00a4k<\u00b8\u00d8\u0096\u0010'y\u00e28\f37\u00c9\u00d8\u00af\u00eb\u0006\u00ee\u00ff\u00ef\u00d1\u0014\u00a2H-\u00ed\u00fco\u00e4\u00a3NR\u00fa&\u00cc\u0096\u00e2\u0004V\u0099\u00aa\u00d1h\u009aU\u00e2\u009b,\u00ab\u00b7\u00d2o|\u008e*d\u00bb\u00d8\u00e4.\u008a\u001ec\u00a3\u0097 \u00a5\u00cf>\u00fe\u00af98K\u00d4\u009f\u00a4*bh\u00a0\u00f2e\u00b1@\u008b\u0014D\u00a3\u00d3U\u001f\u00e7\u00c1\u001a&\u00de\u00fe\u0010\u00c0\u0001\u0092\u00f8\u008e\u00d5)V]\u00b5C\u00e2\u001fK\u0080JP<\u007f]\u00f2J\t\u00f0\u00a1\u0014\u0081\u00db\u00b9*\u0098\u00994\u00bf\u0098\u00b45\u0085I\u0081\u00d4yF\"\u00d2\u0082*j\u0099\u00b5\u00bfiu\u0007\u00ed\u00c7]+\u00f4\u00f0\u00b1\u0088R\u00e3\u000b\u0088\u00b7\u00f9\n\u00f9\u0085\u0092)\u009e9\u0085F\u00e3\u00b8K\u0002\u00dbG\u000f\u00b7\u00bb[\u009b\u00b6\u00f3d\u00bd\u00b4\u0094w\u00e0X0m*\u00b6\u00ad1|\u00bb}\u0000~\u001er\u00afVq\u0087C\u00b9\u00c3\u00e5\u00ac\u00eamU\u00c4\u00a3\u001c\u00a9r#\u00f0\u00ae\u00f9\u00bd\u00b4\u00cbS\u00c1e\u0007r}\u009b\u00e4\u0015M\u0011}\u0010\u00e4\u0015E\u00cbt\u00b1!\u00a3q\u00de\u00cb\u00eb\u00f1\u0016\u0004\t\u0010\u00cc\\\u0096?\u00de\u00d6\u00ca\u00ca\u00c4;N\u00c5<\u00eb\u0092A\u0010dW\u00d7\u00a2z\u00bf8\u00b4\u0089>c\u0098\u00fai!I\u0010\u0096%\u00d8\u009cuP+\u00ba\u00c4\u00ae\u007f\u00ee\u0003*\u001d\u001f\u0080\u00f5\u00f4\u0000T\u00d9\u00e9'\u00f9wz\u0094)\u00f22e\u00b6\u0081\u00dd\u009e\u0019\u0010\u0081 0\u0084\u00e3\u00a9}\u00c3_\u0092\u00d9=j\u00b8\u000f\u00a2\u001e\u0012\u00ccj\u0000%Oc\u0015\u009e\u0018\u00b6\u00bc\u00e3\u00e25\u008b\u0013\u00bf\u00d6\u00db\u00f6\u00f7$\u00fdR\u00c8G(q(b\u00dc%\u00a6\u0084T\u00a7\u00aaT\u0087\u00d9=Y[\u0006\u0016IH\u008a\u00cb\u009b\u00f0\u0093\u008f\u00cb\u00b7\u00df\u0011\u0084\u007f\u00d0e\u0095\u0093ku\u00d6\u00cf\u00c53\u00e8X}.\r\u00d1a\u0016\u008cfA\u0087\u00ca\u00115n\f\u008b\u00c4\u00cd\u0010H\u00ad&\u0080+m\u00d1E\u00c4F\r)\u0098\u00ea\u00e7\u0000 \u0012\u0088\u00e6\u0085\u00c3w\u0001\u00d8f\u0011\u0080\u0004\u00e3.\u00ecW\u00f3\u00f7\u00df\u00ac\u00ad\u00e2\u009e\u0089\u00f6\u0099QU\u001b\u00af8\u00eb(7\u00a8+\u00e6\u00b5\u00ba\u009f\u0083l\u00ee\u00de$\u00f5\u00f7\u00ae%\u0005\u0010y\u00da\u0086\u00fc\u00a6\u00fd\r\u00ac\u007f!+1t\u00a0\u00ce\u00f7\u0081\u00ack\u000f\u0088x\u0010z\u00f8\u00ae\u0099D\u00cc*a\u00a8\f.0\u000f\u00f8\u0094P \u0096\u00df\u00d4k\u00187\u0006\u0007\u00dbT\u00ef\u0091\"\u00c4\u00b2V\u00f1\u0089\u00c6\u0081\u008b\u00c3\u00cft\u009c\u00ddI\u009e\u009b\u001d$\u00e7\u0018\u009eE?\u008d?\u0011\u00bc'=\u00d9\u00d4-\u007fY\u00f5\u00a1\u00d3:\u001du\u001b\u00df^SX\u00f8;\u0083\u00ecw\u00d0\u00aaa}@\u0093\u00b3\u00c1\u00f9+\u00b4\u00d8JH\u00c7\u00ae[\u000f1\u00fe\rz\u00d6\u00dfW\b\u00dd1j\u0016\u00d5\u00836\u0092\u00b7\n\u00b5(H\u00a5\u00140\u008b\u00bf\u0099V\u00ce\u00f5\u00b5\u00ff\u00cd\u00a6S\u00c3_$'\u00c1\u00a9*'a\u00bei@\u0089\u00e8\f%[$)\u0083zM\n9\u00ab\u00ad=\u00a7q\u0017\u0018\u00e2\u0014G\u008c\u0081\u00f6\u0013\u00fb\u0087:W\u0081\u0081\u009b\u008a\u001c\u001fN\u00cbM\u00e6\u00c7_g\u0080)\u00970\u0019\u00e3\u009f\"\u0011f\u00fd`\u001d\u00b9\u00d7{\u0014M\u00abdA%\u0085:\\\u001aR\u00a7o\u0011\u00f3UNv\u00b5E\f\u00d0~A\u008eL\u0091i7\u008fu\u00e2Z\u0088\"%\u00dd\u00d1\u000b\u0001\u00de.\u0010\u00a6\u0012d\u00b5\\Z8\u00adP\u000e\u00ba\u00a9\u00f2\u0012\u00bc\u00de\u00c8\u0001vy*\u00ccZ\u00f1\u00dc\u00ce\u00fa\u00c8\u00b7B\u0015\u0013\t\u00f4\f\u001fKmA\u009d\u0094e\u00a9j\u00cf\u00d6\u00ea\u00a5o\u0000\u00aa\u00f8\u00f8\u00bf\u00b3\u0015t\u00daW_-\u00aa\u00fecf\u00c0\u009a\u00e2\u0016\u00ba@\b\u0086\u001d2D\u00023md\u0092\u00dc\u00b5W2\u009ef\u00aa\u00d2\u0084\"7\u0088\u00b25\u009fa\bN\u00f5 c\u00d8\u00f3\u00167;\u0090\u00eeb\b4\u0094\u0002\u00a3\u00fc\u00acX+B\u00c3%\u00f9'\u00ac\u0098\u00b1b@n\u00fe\u00c6\u0010\u0016\u0081X\u00f0\u00f4Y\u008bB\u00f5\u00a5\u00cbW\u00c2\u00e0+gY\u00ce\u00f8e\u00a5\u00a5\u00d8\u00de\u009f\u00b9Vnv/\u00b1V\u001a\u00e9&\u00b4\u0088\\\u0082C>\u00a5\u00b42w\u00d9K\tY\u0005\u00fdV\u00baI\u0011\u00b2\u00a4m\u00ca1%c\u00fd\u00f6\u00b2\u00f9\u0095\u00be\u00a2\u0011D\u009f<\u00af\u00cdp\u00e2Ru\u000b\u00a2\u008b\u00a8R8|\u00cdsl\u00a9\u008b`X\u00073\u0095\u0014\u0088@u\u009b\u00f3\u00d1\u0091R\u009b\"\u00ea\u0093N\u00e5`\u0018s\u0090\u00b4\u00b1\u00baM\u00acj%q\u00e5\u00e6\u00e7\u009c\u00e0\u00eba\u00da\u00c1:\u0089\\\u0089\u0082\r\u00dc\u00b1R\u00e6hZ1\u008d\u009a\u0081\u00073\u00d3f\u009d\u008f\u0011B\u00f5\u00ee\u0089Q4\u000e\u00efI\u009e*\u00bc\u00a9/:\u00bdm!\u0086\u00c7\u00c8d\u001f\u00b7\u001c\u00b7\u00fc\u00d4\u00b9\u00fb\u00a5_\u00aa@T\u00f9\u00ca\u00ef\u00eb\u00bf\":\u0095\u00cc\u00e9r\u001b\u00df1^\u009a\u00b1\u0091\u00e7\u0003I\u00c3\u00bcM\u00afz\u00e4\u0093\u00d4\u00f2\u0080\u00e3$\u0005\u00f6UZ\u00b5\u0011\u009eW\u000bH\u00aab\b\u0002j\u00cb|\u00fc*\u00e3\u00a4]~\u0095\u00f5\u00e2\u00adxd{".length();
                var5_7 = 24;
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
                    var9_3[var7_4++] = ClientboundSystemChatPacketUtil.calcString_130(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00c7*\\\u001c\u00b3\u008c\u00e0A\u00e6\u00b9h\u001ev\u00d2\u00e3\u00a3\u0018\u00c6\u0007\u0017A\u00aa'\u00c2'\u00ca\u001d\u00fc\u00fb\u00d4\u0097_\u00d4\u00c8\u00d1\u0084\u000f\u0014\u0088S_";
                    var8_6 = "\u00c7*\\\u001c\u00b3\u008c\u00e0A\u00e6\u00b9h\u001ev\u00d2\u00e3\u00a3\u0018\u00c6\u0007\u0017A\u00aa'\u00c2'\u00ca\u001d\u00fc\u00fb\u00d4\u0097_\u00d4\u00c8\u00d1\u0084\u000f\u0014\u0088S_".length();
                    var5_7 = 16;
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
                    var9_3[var7_4++] = ClientboundSystemChatPacketUtil.calcString_130(var10_9).intern();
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
        ClientboundSystemChatPacketUtil.listOfString = var9_3;
        ClientboundSystemChatPacketUtil.listOfString_1 = new String[36];
        ClientboundSystemChatPacketUtil.listOfString[8] = "\u0080\u0082\u00f8\u00d9\u0081\u00fbpH";
        ClientboundSystemChatPacketUtil.listOfString[13] = "\u00d8B\"hz\u00a0\u00bd\u009e";
        ClientboundSystemChatPacketUtil.listOfString[18] = "\u00e0PUd%\u00a4\u00e8 ";
        ClientboundSystemChatPacketUtil.listOfString[21] = "\u00b7\u00c7\u00a7L2\u0097\u00e8\u00c3";
        ClientboundSystemChatPacketUtil.listOfString[22] = "\u00f8{\u00c2%h\t2p\u00b2\u00e5_-\u00db\u0088\u0083\u00e1";
        ClientboundSystemChatPacketUtil.listOfString[24] = "\u00f7q\u00c78EE4\u009f";
        ClientboundSystemChatPacketUtil.listOfString[34] = "\u00ee0\u00fc\u00ad\u00a29\u00a7\u00c6";
        ClientboundSystemChatPacketUtil.listOfString_2[7] = "java/lang/Void";
        ClientboundSystemChatPacketUtil.listOfString_2[9] = "java/lang/Boolean";
        ClientboundSystemChatPacketUtil.listOfString_2[12] = "java/lang/Integer";
        ClientboundSystemChatPacketUtil.listOfString_2[24] = "java/lang/Double";
        ClientboundSystemChatPacketUtil.listOfString_2[33] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_115(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_130(byte[] byArray) {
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

    private static String calcString_131(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1DD7;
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
            ClientboundSystemChatPacketUtil.listOfString_1[n2] = ClientboundSystemChatPacketUtil.calcString_130(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_242(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ClientboundSystemChatPacketUtil.calcString_131(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_251(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_219(long l, long l2) {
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
            case 0 -> 38;
            case 1 -> 22;
            case 2 -> 46;
            case 3 -> 29;
            case 4 -> 14;
            case 5 -> 54;
            case 6 -> 16;
            case 7 -> 5;
            case 8 -> 27;
            case 9 -> 3;
            case 10 -> 0;
            case 11 -> 13;
            case 12 -> 39;
            case 13 -> 31;
            case 14 -> 44;
            case 15 -> 51;
            case 16 -> 17;
            case 17 -> 48;
            case 18 -> 12;
            case 19 -> 47;
            case 20 -> 8;
            case 21 -> 41;
            case 22 -> 4;
            case 23 -> 61;
            case 24 -> 55;
            case 25 -> 10;
            case 26 -> 56;
            case 27 -> 59;
            case 28 -> 33;
            case 29 -> 2;
            case 30 -> 25;
            case 31 -> 32;
            case 32 -> 15;
            case 33 -> 28;
            case 34 -> 53;
            case 35 -> 63;
            case 36 -> 1;
            case 37 -> 57;
            case 38 -> 60;
            case 39 -> 24;
            case 40 -> 34;
            case 41 -> 30;
            case 42 -> 19;
            case 43 -> 49;
            case 44 -> 18;
            case 45 -> 20;
            case 46 -> 7;
            case 47 -> 26;
            case 48 -> 35;
            case 49 -> 43;
            case 50 -> 40;
            case 51 -> 23;
            case 52 -> 6;
            case 53 -> 9;
            case 54 -> 58;
            case 55 -> 21;
            case 56 -> 62;
            case 57 -> 36;
            case 58 -> 50;
            case 59 -> 52;
            case 60 -> 45;
            case 61 -> 42;
            case 62 -> 11;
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
        ClientboundSystemChatPacketUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_199() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001b&<AN\u0018\u001b&+\u001dB\u0017\u0001m+\u0003B\u0002\u0006\u001c{^\u0013";
        objectArray[1] = "\u000e\u0016Dh\f[\u000e\u0016S4\u0000T\u0014]S*\u0000A\u0013,\u0007rW";
        objectArray[2] = "(b\u007fC#d4x}\u001f9p${6\u000e=x\"~lC8|7|6\u0244";
        objectArray[3] = "@es$\r Kjbkp8Xmk\"";
        objectArray[4] = "\u0001\u001c\r\u0010\u0018 \u001d\u0006\u000fL\u00024\r\u0005D]\u0006<\u000b\u0000\u001e\u0010\u00038\u001e\u0002Dx";
        objectArray[5] = "q]o\u0019VMmGmELY}D&TKJ{\u0001}CMTm\u0001\\^I]l";
        objectArray[6] = "1~\u0019\u0002e*1~\u000e^i%+5\u000e@i0,D[\u001f<";
        objectArray[7] = Void.TYPE;
        ClientboundSystemChatPacketUtil.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "$\u0014?j[\u0019$\u0014(6W\u0016>_((W\u00039.zq\u0007";
        objectArray[9] = Boolean.TYPE;
        ClientboundSystemChatPacketUtil.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "OR9@ahSH;\u001c{|CKp\r|oE\u000e=\u0001~pAN:@veCE.\u001azrNSp-|pMA0\nVeCE.\u001azrN";
        objectArray[11] = "\u0001]%dA-\u001dG'8[9\rDl)_1\u000bA6dR(\u0007\u0001\u0005&\\:\u000fC1";
        objectArray[12] = Integer.TYPE;
        ClientboundSystemChatPacketUtil.listOfString_2[12] = "java/lang/Integer";
        objectArray[13] = "\u0011`\u0000$KL\rz\u0002xQX\u001dyIiVK\u001b<\u0014oMM\u0017|\u0000${V\u0011~\u0002kWj\u001bf\u0013cW^";
        objectArray[14] = "K\u000e\u0012G5MW\u0014\u0010\u001b/YG\u0017[\n+QA\u0012\u0001G&HMR\u0000\u001d.TWR\u001a\u000b-]G\b\u0006G\u0017TE\u0005\u0010\u001b\n]W\u000f\u0014\u000e\"";
        objectArray[15] = ".F\u001d!\"..F\n}.!4\r\nc.43|^;|~";
        objectArray[16] = "f\\\"\u0006LFf\\5Z@I|\u00175D@\\{fd\u001d\u0017\u001e";
        objectArray[17] = "HAHd\u0010\u0010T[J8\n\u0004DX\u0001)\r\u0017B\u001d\\/\u0016\u0011N]Hd1\u0000SGF$\u0005";
        objectArray[18] = "c\u001a'jW\u000fh\u00156%6\u0001c\u001e2\u007f";
        objectArray[19] = "\u0014aM41E\b{Oh+Q\u0018x\u0004y,B\u001e=Y\u007f7D\u0012}M4\rE\u0016qOh\u0010U\u000fgCt$";
        objectArray[20] = "e:d\t\u0000Jy fU\u001a^i#-D\u001dMofpB\u0006Kc&d\t!Kx!m@!Z~<jI\u0015";
        objectArray[21] = "\u000f\u0012\\;#H\u0013\b^g9\\\u0003\u000b\u0015v=T\u0005\u000eO;0M\tNHl\"I\u0005\r\u0015\\\u0003X\f\u0001O|>S-\u0001Ut6X\u0012";
        objectArray[22] = "N2^TdAR(\\\b~UB+\u0017\u0019z]D.MTwDHn\\\fsZU3\u0017\u0014s@V/K\u00118qW%W\u000eFUB+\\\u000e";
        objectArray[23] = "V:]q-SV:J-!\\LqJ3!IK\u0000\u001bjy\f";
        objectArray[24] = Double.TYPE;
        ClientboundSystemChatPacketUtil.listOfString_2[24] = "java/lang/Double";
        objectArray[25] = "lz!0W lz6l[/v16r[:q@b&\b~";
        objectArray[26] = ",\u001dKub\"'\u0012Z:\u000e!)\u0010Xu\"";
        objectArray[27] = "rn<-\u0010Fya-b}By}\u0019)O_}a))";
        objectArray[28] = "S;T{k*O!V'q>_\"\u001d6u6Y'G{x/UgF!p3Ogp=x+i=Z9j";
        objectArray[29] = "Tn}Q\u0002\u001cTnj\r\u000e\u0013N%j\u0013\u000e\u0006IT>K\\M";
        objectArray[30] = "2\u001eRr7p.\u0004P.-d>\u0007\u001b?)l8\u0002Ar$u4Bg)6m8\u001e}=&n\u001c<|";
        objectArray[31] = "\b%?>{m\u0014?=bay\u0004<vsfj\u0002y6\u007f}q\u0001>;q}q\b9vdph\u0002y\u0016\u007f}q\u0001>;q}q\b9";
        objectArray[32] = "h\td@\u0018qc\u0006u\u000fpqm\tf";
        objectArray[33] = Float.TYPE;
        ClientboundSystemChatPacketUtil.listOfString_2[33] = "java/lang/Float";
        objectArray[34] = "L\u001e\u0014\bWnP\u0004\u0016TMz@\u0007]EIrF\u0002\u0007\bDkJB\u0015CDoV\u001e\u0016\bHtG\u0019\u001fC\u000bVL\b\u0006J@XB\u0018\u0016AJiZ";
        objectArray[35] = "u!8aH \\\u0018${J|F\f4x\u0001mA\u001f2=\\kZ\u0019>}H }\b#gF`IV";
        objectArray[36] = "\u001fOXw\u001a#\u0003UZ+\u00007\u0013V\u0011:\u0004?\u0015SKw\t&\u0019\u0013Y<\t\"\u0005OZw\u00059\u0014HS<F\u001b\u001fYJ5\r";
        objectArray[37] = "E\u007f8~iJlF$dk\u0016vR4g \u0007qA2\"}\u0001jG>biJMV#xg\ny\b";
        objectArray[38] = "FT\u007fK\u0017s^\u001a&QpfB\u0018G]\u0016eB\u001e\u001c\n\n7M\u000bbT\u001c3Wd";
        objectArray[39] = "\t\u0012pr3d\u0004\u001dt}Pu\u000e\u0017F0:G\u000f\u0007a,6s\u0019{e15uSC 0j bF$t-q\u0010A%u(\u001c";
        objectArray[40] = "$\u0001\u0002A:a/\u001bT9!r3\u0006\u000fU\u0013&rXY9z/>\u000b\u0007A=~=\u0005h";
        objectArray[41] = ")i\"kV7$f&d5 /|\u0011=Q2/\u0000$(G!y16-UvB";
        objectArray[42] = "S+\u0007\u0004&*\fzZ\u0011W\u0520h}\u0000T8n\u0003u\u0019\\'";
        objectArray[43] = "\u00021\b-\u001f\u001c]`U8n\u01da90\u000f-\tBYp\u001f=\u000e";
        objectArray[44] = "dk!K\"\u007f;:|^S\u0103_=8M..d6x\u001db";
        objectArray[45] = "p$u.ii/u(;\u0018\u01b3K/\u007f*si5aq.b";
        objectArray[46] = "AuG\u0017m\u0015\u001e$\u001a\u0002\u001c\u0512z#^\u0011aDA(\u001eA-";
        objectArray[47] = "GZ\u001a\u0016SLXV@\u0007/_DF$\u0002DSDF|\u0004DMR[AVIZX:";
        objectArray[48] = "_2Fc5R\u001f\"VdVJ\r)Ti:2\u0004;_imN\u000ek\u0017aV\fT#Bk.K\u0005 L\u0004";
        objectArray[49] = "{g\u000f\u0006Uyyz\u000b\u0003/s}f\u0002\u0012F\u007fDh\u0002\u0002B\u0019$1\u0017\u0012@ac`\u0014\u001c/";
        objectArray[50] = "ic</A04%$(?7wc,1q+q|$5C-mvMsEriv3-Svs\u0019w3\u0001.dg)%\u00054\u000b";
        objectArray[51] = "\u0011\u0017.Q)T\tYwKNA\u0015[\bG5U\u0011H *tTFE\"T*BB_M";
        objectArray[52] = ",C:\u0019|hrU>\u0003\u0013mkS\u007f\u0007iwpV\u0004Kcg/\u0007z\u0011m+{9>\u0001-tyG`\u0017)n\u0016";
        objectArray[53] = "is~\u0010{M{,8M\u0001Xmp8 8\n2.@\u001d1\u0003d\u007f=\ro\u000fa\u0015";
        objectArray[54] = "e{\n2\u001d^=oX3wdCW;I\u0011Jne\r8I^<d";
        objectArray[55] = "/~0Z(\u001dp/mOY\u00ec\u0014~-\r;Oj ;\t! )}nN4R.|oKY";
        objectArray[56] = "YgI\u0014c\u001f[zM\u0011\u0019\u0001Qe]\u0000^\u00118?\u0010\u001ct\u0010@xA\u001fz\u007fYgI\u0014c\u001f[zM\u0011\u0019";
        objectArray[57] = "=|J\u0006\u0013>8g\u001dSy'\u0004 Y\t\u001b)z~O\r\u0001F";
        objectArray[58] = "\u0013NI\u0015t7MXM\u000f\u001b5Np\u0010\bv3b]\f\u001a\u001bsS\n\u0015\u0018e-E\u000e\u000fw";
        objectArray[59] = ";:;\u0019|\u0000dkf\f\r\u00dd\u000011\u001df\u0000~\u007f?\u0019w";
        objectArray[60] = "\u0005Xr,d\u0012\rAz3\u001d\u0018\u000fS1.x\u0014\u000fD\"'\u001d\u0019\u0000H&xa\u0013P\u0000.Cq\u0019PW2(y\u0000XHK";
        objectArray[61] = "x\u001b\u0003;s<?\u0007S`\u001d\")\u0006Zeq\u0010xG\u00059%G~\u0000\u0004`r9 \u0016\u0000z\u001dz}CGoo}|BB\u0002";
        objectArray[62] = "Vq\u001eUa\u0017\bg\u001aO\u000e\u0012\u0010bZKu6\rw@74\u0013RiOIj\u0005Vs \t>\u0018\u0001dXNo\u001b\u000f\u000b";
        objectArray[63] = "edCI} 9i\u0006\u0006\u0010'd3\u0010\bN d)\u0014tv)?+\u0001Et%\u007f&y";
        objectArray[64] = "G\\N%\f\u0002\u0019JJ?c\u001d\u0006l\u0014.\u0005\u001f}\u0018@6\u000e\u0013\u0005_\u00115\u0000|";
        objectArray[65] = "\u0010[r\u0004\u0015\u0014\u0000\u0005~\u0001\u007f\u0006\u0017\u0017\u0019\u0016\u0005\b\u001c\u0004BP\u0005W\u0018\u0004<\u000e\u0013S\u0002k";
        objectArray[66] = "DJ\u001fJh~\u001b\u001bB_\u0019\u04db\u007fA\u0015Nr~\u0001\u000f\u001bJc";
        objectArray[67] = "#\u001d]\u001d\u0015\u0019|L\u0000\bd\u039e\u0018\u0016W\u0019\u000f\u0019fXY\u001d\u001e";
        objectArray[68] = "V\u0013)\u0013te\u0005\t#\bIbX\u0012a;v7\u0004ws\\ygU\nc\u0002ub?";
        objectArray[69] = "\u0013,FR7M\u00186\u0010*'R\u0015/@}p\fBw,\u0013u\u0002\n*@O*^D";
        objectArray[70] = "C'q\u001at3\u001fx-T\u0015:\u0017g \u000fy\bG'\u007fW\u00155J+.\u0002h%\u0014'+h";
        objectArray[71] = "[4PJlo\u0005\"TP\u0003|\u00183\u0007LxP\u000e(\tRnZ\b5\u0003(9k_,\u0001Vg}[6n\u00163`\f!\u0016Qbc\u0002N";
        objectArray[72] = "lR\r9B,:\f\u00018x=y W0\u001d-\u0002WKc\u001a3|\t]g\u0000\\<]@0\u0017${\fC>x";
        objectArray[73] = "N3,u&\u0005\\3$sBSI2lX{\u0000\u001fh\u0014er\b@=iu,\u0004EW";
        objectArray[74] = "~\u001c\u000erU\u0004!MSg$\u0227E\u0017\u0004vO\u0004;Y\nr^";
        objectArray[75] = "\u0016N\t\u00010!I\u001fT\u0014A\u04e7-E\u0003\u0005*!S\u000b\r\u0001;";
        objectArray[76] = "sJb\u001c\u001a<-\\f\u0006u8$H8\u0017\u001e/IRc\u001dI!2W:\u001d\bB+\u000f?B\u00169.V?\u0003ux3\u000e>\u0011\u000b&%\n$~";
        objectArray[77] = "\u0013\u00117\u001d>\n\u0016\u0014r\u001f\u000f\u0001\u0006\u001a-\u0004s\u0016\u0011.!\u0003s\u001a\r\u001a7\u007fw\u0007\u000e\u001c}G2\u0006QILB6B\u0016\u0018>E7C\u0013u";
        objectArray[78] = "vySd*E)(\u000eq[\u05f1MrY`0E3<Wd!";
        objectArray[79] = "lUXy7n,EH~Tt:N\\bT3n\fLs&4o\rI\u001e";
        objectArray[80] = "\fgd\u000e;>\u0014)=\u0014\\<\f-|\u0018\\~\u001fie\u001a\" \tm\u007fubt\u0014:h\r%%\u00174\u0007\u001cl'\u001e0}\u0004\"~\u0004W";
        objectArray[81] = "mR\u0001B\u0012\u001e2\u0003\\WcSV\u0004\u0018D\u001eOm\u000fX\u0014R";
        objectArray[82] = "\u00027k\u0011\u001f?^:.^r(\u000ec,A58ga1\u0013\r.Vc=S\u0000V\u00027k\u0011\u001f?^:.^r";
        objectArray[83] = "peW0o6/4\n%\u001e\u044bK3N6cgp8\u000ef/";
        objectArray[84] = "!\\\u0010\nfs4\u0013E\u001d\u0005m(\u001e \u001aak9\u0003\u001d\u0011@k#\u000b\u0015\u001a\u007f\u0002+]F\u0013?r}\u0003J\u0012\u0005";
        objectArray[85] = "~m\r\u0013>\u0018u-]_RX\u007fo$\u00077NLr\u0019\u000f8G\u007f\u0013\\^#N}k\u001b\u000f @\u0012\u007f\u001c\u0001/O)t\\Qc#";
        objectArray[86] = "*oWrW\u0004ms\u0007)9\u001a{r\u000e,U(*3Qq\b\u007f,tP)V\u0001rbT39B/7\u0013&KE.6\u0016K";
        objectArray[87] = "IO}v\u0003z\u0015\u0010!8bx\u0011\u001e(h5-AOp\u0004^wIJ\"\u007f\u0019k\u0019\u0011";
        objectArray[88] = "YB3,\u0011Q\u0006\u0013n9`\u0217b\u0014**\u001d\u0000Y\u001fjzQ";
        objectArray[89] = "\u0017Q\t8\\|H\u0000T--(,V\u0017/D\u007f\u001c\u0019\b7LA\u0011\u0012\u00108\u0013q^\r\b0-";
        objectArray[90] = "^8*fzu\u0000..|\u0015`\u0003$hmtm\u001fBv;v7\u00079sbvvd|$uxd\u001c;uvv\u000b";
        objectArray[91] = "ZY^\u0011;\u001a]OP\u0011UK>\u0005D\u00147\b@[R\u0010-g\u0004E\u0000H:\u0019ZS\u0004RU";
        objectArray[92] = "a\u000ba*\u001c,4\u001e:!v|_@#t\u0014?!\u001e5p\u000ePe\u0000g(\u0019.;\u0016c2v";
        objectArray[93] = "\u00168+\u0012\u001a^Mc'E#\u0005M\u0002,\u001cI\u0018X|'\u0006\u001f";
        Object[] objectArray2 = objectArray;
        objectArray[94] = "$\u0015\u00164.IrK\u001a5\u0014X1dP1y_&*\u0010**[%TN<.AJ\u0014\u001a!yV2SK\"w9";
    }

    private static Class calcClass_199(long l, long l2) {
        Class<?> clazz = null;
        int n = ClientboundSystemChatPacketUtil.calcInt_219(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ClientboundSystemChatPacketUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_597(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_598(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_599(long l, long l2) {
        int n = ClientboundSystemChatPacketUtil.calcInt_219(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ClientboundSystemChatPacketUtil.calcClass_199(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ClientboundSystemChatPacketUtil.calcClass_199(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ClientboundSystemChatPacketUtil.calcField_597(clazz3, string2, clazz2)) != null) {
                    ClientboundSystemChatPacketUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ClientboundSystemChatPacketUtil.calcField_598(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ClientboundSystemChatPacketUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ClientboundSystemChatPacketUtil.calcClass_199(1303307262578053L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_597(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_598(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_599(long l, long l2) {
        int n = ClientboundSystemChatPacketUtil.calcInt_219(l, l2);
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
                clazz3 = ClientboundSystemChatPacketUtil.calcClass_199(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ClientboundSystemChatPacketUtil.calcClass_199(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ClientboundSystemChatPacketUtil.calcMethod_597(clazz, string, clazz2, n2, classArray2)) != null) {
                        ClientboundSystemChatPacketUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ClientboundSystemChatPacketUtil.calcClass_199(1303307262578053L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ClientboundSystemChatPacketUtil.calcMethod_598(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ClientboundSystemChatPacketUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ClientboundSystemChatPacketUtil.calcClass_199(1303307262578053L, 0L);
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

    private static MethodHandle calcMethodHandle_199(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'e' || c == 'w' || c == '\u00e2' || c == 'Y') {
                field = ClientboundSystemChatPacketUtil.calcField_599(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'e' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'w' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ClientboundSystemChatPacketUtil.calcMethod_599(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_243(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ClientboundSystemChatPacketUtil.calcMethodHandle_199(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_252(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ClientboundSystemChatPacketUtil.class, "calcObject_242", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ClientboundSystemChatPacketUtil.class, "calcObject_243", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

