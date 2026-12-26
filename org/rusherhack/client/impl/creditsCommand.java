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
import java.net.URI;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class creditsCommand
extends Command {
    private final Component[] listOfclass_2561;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public creditsCommand() {
        long l = longValue ^ 0x554A92DF5E00L;
        String string = MobEffectInstanceUtil.getString();
        long cfr_ignored_0 = 0xF6CAB3D7273439FL ^ l;
        long cfr_ignored_1 = 0x22A8BE14A1C5841CL ^ l;
        long cfr_ignored_2 = 0x11AEA1B138846103L ^ l;
        super("credits", "Get a list of contributors and their contributions");
        Component[] class_2561Array = new Component[9];
        long cfr_ignored_3 = 0x63B1EB8EE2E1C2F5L ^ l;
        long cfr_ignored_4 = 0x15A89ED7D3B4FC9CL ^ l;
        long cfr_ignored_5 = 0x7EA3565B5E438571L ^ l;
        ClickEvent.class_10608 class_106082 = new ClickEvent.class_10608(URI.create("https://github.com/John200410"));
        Style class_25832 = Style.EMPTY.method_36139(65535);
        class_2561Array[2 & 5] = Component.method_43470((String)"John200410 - Founder / CEO / Developer").method_27696(class_25832.method_10958((ClickEvent)class_106082));
        long cfr_ignored_6 = 0x509A97863EEB012AL ^ l;
        long cfr_ignored_7 = 0x6BA511A964966D8BL ^ l;
        ClickEvent.class_10608 class_106083 = new ClickEvent.class_10608(URI.create("https://github.com/FluorideHistorian"));
        Style class_25833 = Style.EMPTY;
        class_2561Array[3 & 5] = Component.method_43470((String)"historian - Contributor").method_27696(class_25833.method_10958((ClickEvent)class_106083));
        long cfr_ignored_8 = 0x6D7E3CBB1185A34EL ^ l;
        long cfr_ignored_9 = 0x7D7750D74DBD7CC4L ^ l;
        ClickEvent.class_10608 class_106084 = new ClickEvent.class_10608(URI.create("https://github.com/charlie353535"));
        Style class_25834 = Style.EMPTY;
        class_2561Array[2] = Component.method_43470((String)"charlie353535 - Background Particles").method_27696(class_25834.method_10958((ClickEvent)class_106084));
        long cfr_ignored_10 = 0x27BED4107F6899B3L ^ l;
        long cfr_ignored_11 = 0x5F23BAB0102FC0FCL ^ l;
        ClickEvent.class_10608 class_106085 = new ClickEvent.class_10608(URI.create("https://github.com/jagrosh/DiscordIPC"));
        Style class_25835 = Style.EMPTY;
        class_2561Array[3] = Component.method_43470((String)"jagrosh - DiscordIPC").method_27696(class_25835.method_10958((ClickEvent)class_106085));
        long cfr_ignored_12 = 0x17DCE29A27945819L ^ l;
        long cfr_ignored_13 = 0x247CC11A53324BE8L ^ l;
        ClickEvent.class_10608 class_106086 = new ClickEvent.class_10608(URI.create("https://github.com/Experience-Monks/glsl-fast-gaussian-blur"));
        Style class_25836 = Style.EMPTY;
        class_2561Array[4] = Component.method_43470((String)"Experience.Monks - Gaussian Blur GLSL shader").method_27696(class_25836.method_10958((ClickEvent)class_106086));
        long cfr_ignored_14 = 0x26F74E00A01B2023L ^ l;
        long cfr_ignored_15 = 0x59D3C9802A787418L ^ l;
        ClickEvent.class_10608 class_106087 = new ClickEvent.class_10608(URI.create("https://github.com/h1tm4nqq"));
        Style class_25837 = Style.EMPTY;
        class_2561Array[5] = Component.method_43470((String)"Shadow_Fiend - 3d Line shader").method_27696(class_25837.method_10958((ClickEvent)class_106087));
        long cfr_ignored_16 = 0x7CF12BBC80BB64ABL ^ l;
        long cfr_ignored_17 = 0x2DFA23A815887F27L ^ l;
        long cfr_ignored_18 = 0x4FAD70FBB8CAE403L ^ l;
        ClickEvent.class_10608 class_106088 = new ClickEvent.class_10608(URI.create("https://github.com/etianl"));
        Style class_25838 = Style.EMPTY;
        class_2561Array[6] = Component.method_43470((String)"etianl - Discovery of NewChunks Palette mode").method_27696(class_25838.method_10958((ClickEvent)class_106088));
        long cfr_ignored_19 = 0x1D183EA15F3B869EL ^ l;
        long cfr_ignored_20 = 0x49BD4AADDFF66B2FL ^ l;
        long cfr_ignored_21 = 0x345933E5108C8764L ^ l;
        ClickEvent.class_10608 class_106089 = new ClickEvent.class_10608(URI.create("https://github.com/rfresh2/"));
        Style class_25839 = Style.EMPTY;
        class_2561Array[7] = Component.method_43470((String)"rfresh - Help with NewChunks Palette mode").method_27696(class_25839.method_10958((ClickEvent)class_106089));
        long cfr_ignored_22 = 0x613885D5D3CA745EL ^ l;
        long cfr_ignored_23 = 0x1909998F76A44F04L ^ l;
        long cfr_ignored_24 = 0x6C619E4A9B4B1ABL ^ l;
        ClickEvent.class_10608 class_1060810 = new ClickEvent.class_10608(URI.create("https://github.com/weisJ/jsvg"));
        Style class_258310 = Style.EMPTY;
        class_2561Array[8] = Component.method_43470((String)"weisJ - JSVG SVG rasterizer").method_27696(class_258310.method_10958((ClickEvent)class_1060810));
        this.listOfclass_2561 = class_2561Array;
        long cfr_ignored_25 = 0x34AFDA8B9D30FA11L ^ l;
        String[] stringArray = new String[6];
        long cfr_ignored_26 = 0x250708008F5E4435L ^ l;
        stringArray[3 >> 2] = "contributors";
        long cfr_ignored_27 = 0x556E267DDADFB368L ^ l;
        stringArray[2 ^ 3] = "contributions";
        long cfr_ignored_28 = 0x30C380AC7A84FFFFL ^ l;
        stringArray[2] = "author";
        long cfr_ignored_29 = 0x1986DE9B38425CF0L ^ l;
        stringArray[3] = "authors";
        long cfr_ignored_30 = 0x56BDD8EE4298CEF8L ^ l;
        stringArray[4] = "credit";
        long cfr_ignored_31 = 0x17652286BBC1FAD3L ^ l;
        stringArray[5] = "cred";
        this.addAliases(stringArray);
        String string2 = string;
        if (string2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    @CommandExecutor
    public Component getclass_2561() {
        creditsCommand creditsCommand2;
        long l;
        block2: {
            MutableComponent class_52502;
            int n;
            l = longValue ^ 0x5F9B9135BA6CL;
            creditsCommand creditsCommand3 = creditsCommand4;
            long cfr_ignored_0 = 0x7FC279C288714E15L ^ l;
            creditsCommand creditsCommand4 = Component.method_43470((String)"Credits: ");
            String string = MobEffectInstanceUtil.getString();
            Component[] class_2561Array = creditsCommand3.listOfclass_2561;
            int n2 = creditsCommand3.listOfclass_2561.length;
            int n3 = n = 5 >> 3;
            while (n3 < n2) {
                Component class_25612 = class_2561Array[n];
                long cfr_ignored_1 = 0x28ABB1EFA2F4E0CCL ^ l;
                creditsCommand2 = creditsCommand4.method_27693("\n  ");
                ++n;
                class_52502 = creditsCommand4.method_10852(class_25612);
                if (string != null) {
                    n3 = n;
                    continue;
                }
                break block2;
            }
            creditsCommand creditsCommand5 = creditsCommand4;
            creditsCommand2 = creditsCommand5;
            long cfr_ignored_2 = 0x115727B006A9897BL ^ l;
            class_52502 = creditsCommand5.method_27693("\n\n");
        }
        long cfr_ignored_3 = 0x31DB5E53622FD6BAL ^ l;
        creditsCommand4.method_27693("Special thanks to the support team for their incredible customer service");
        return creditsCommand2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        creditsCommand.longValue = VectorUtil.calcUtil3_2(2738829442306028367L, -4424690621075609198L, MethodHandles.lookup().lookupClass()).calcLong_10(90363468714462L);
                        creditsCommand.listOfObject = new Object[35];
                        creditsCommand.listOfString_2 = new String[35];
                        creditsCommand.doVoid_971();
                        creditsCommand.map = new HashMap<K, V>(13);
                        var11 = creditsCommand.longValue ^ 47281128428283L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[30];
                        var18_4 = 0;
                        var17_5 = "\u008d^T\u0004>\u00dd\u00be_\u00c9\u00d9\u00c8rE\u00f8\u0005f\u00f6\b\u00ea\u00a3\u0012\u00c8e\u0097\u00a9\u00c1E\u00b5H\u00c1\u0004\u009e\u00b27'H4\u001d?\u00ec\u00e6\u00f4\u0007}vS\u0082b\u001c\u008f\u00ab\u009d \u00c8\u0088\u00a3\u00ec$@mN\u0096@\u00fe\u001bjj\u0083\u00e8;\u0015\u00980\u0094\u00db\u00ac\bHe_\\\u00aa9\u008c[;\u00d5Z\u00d4\u00f2P\u0085\u008cs8|\u00b8\u00a3\u00d0~[\u00ae\u0091\u00ee\u0089G\u0007v\u00b4H\u001c&I&J\u00cc\u000fMU8o@\u00c1\u00afr\u001f]Az\t6\u00c5\r\n\u008b\u00e0\u0011Kj\u00fb!pF\u00dd2\u00aa\u00e2\"#\u0000\u00fe\u009e\u0000n\u00ba@\u0092#i\u0012Gz\u0001(\u00f6\u00c1yj\u00048\u0093\u00fbB\u009e\u00f5\u009f\u0084\u00dbN\u00d1!\u00fd\u00a8J>\u00d4 +\u00fc\u0001\u00df\b\u0084\u00b2\u009d\u009d\u00f4\b\u0011\u00922\u00d8\u00e9\u00b3\u0093M\u00d8\u00f1\u00ba\u0096B=F\u0093\u00a1\u00d6\u00d0\u000f\u00f0\u00102\u00c7\u008e\u0013\u00f5\u00a3twq\u00b6\u008a\u00e5\u00be\u00e1\u009e[\u0010\u00daw\u000e\u00ab\u001b\u0080X\u0014i\u0018c\u00b6/\u00bb?80z-\bNG[]\u00d6s2%3\u00ed\u00c0\u0012\u00d6\u0006Ww\u00f5\u00e2\u00a0\u00c1T\fY\u0089\u00db\u00d8\u00dc\u00d3\u00d4\u00a6hSlzL$\u00adM\u00b1Cc\u00b3q\u00e1j(\u009b-SD<l\u00ce\u00d7S\u0005\u00f3\u00a0\u00d6\u00fabh\u0081l\u00db\u009f\u00cb\u00a3\u001c\u00e1a\u0000a8n\u00c1mnD*\u00d7\u0080\u0087\u00df\u0099\u0092P<\u0099\u00c1\u0017\u008a\u00a4:\u00e3\u009a\u00e0\u00a4U\u0012O\u001e\u00065\nG\u00a0x\u00b7\u00a33\u00ff~\u009e\u0086\u00cf\u00a5O=\u00f9\u00a96,\u00ab\u00e6\u00ee\u00b5\u00d9x\u00e3et\u00f3\u0003\u00df\u00c0\u00b8\u008e\u00c5s\u008b\u0091=\u00a7\u00fd\u009e\u009fQf\u00cd\u00c8\u00c8\u0093;\u00b1\u008a+\u0000\u00c4\u0005A\u00eb\u00da\u00f2\u00a1zG X\u00dd\u00ad\u0002x\u0005\u00b1\u0095\b\u00e1\u00cc2p\u00d11\u009cP[}\u00fe\u00fbHF\u00aaS\u0096)\u008c\u00ed\u00da\u00d3\u0012P\u00c7\u00a8%\u00931(\u007f k\f\u009f\u00aa7?\u0016\u00f4\u00f7\u00fe!\u00f4\u00eaA\u009f,P\u00b1\u0085\u00ebL\u00e79\u009b\u00d9\u001d\u00d7\u0081Dy\u00de\u00bc\u00bd\u0080\u00f8\u0083\u00f8\u00bd\u00b4\u00ee\u00f7\u0082\u00e2\u008f\u00b2X[4\u0004\u00b8y\u0089\u00e4\u00b2\u0092J\u00ba\u00a5$eM\u00f3\u001a\u0086\u009dS)\u0097C\u0000\u00b3\u0007 \u0083\u0016\u0098\u00cd\u009f\u009b+R:\\i\u00b6\u00b9\u0087\u001f/%\u0016\u00f6#\u00d5__\u009e\u0084*\u00bb].\u00e1?{P:\u00c0I\u00b8@\u00b5\u00e3\u008cB\u00b6\u00f2\u00ae\n#\u00d4&2\u00cb\u0001 \u00d7\u00b6^\u00a4\u00b5\u0087\u00d6\u00e6\u00a0\u00df|\u007f\u00d7=\u0096ttEt\u00d1\u00df\u008b\u001f\u0015\u0097\u00cf>_\u009a\u00aa\u0088z\u0080\u00f5\u00ff\u00d1\u009c+@\u00b1\u00f9\u0010\\im\u0092~@\u00e2Z\u00d1i\u00a705\u0087[\u0099\u008d\u00da\u0010\u0085\u00fa\u0002\u00d2\u00ae\u00d4@\u0098\u00ea\u00d0\u00fb3m\u00f5\u0087\u00a0\u0010\u00d5&\u00cc|\u0015\u00c6\u008e\r\u0082\u00b5\u00cd\u001d_\u0000\u0006Q\u0010\u00fbLT`11\u008a\u0014g\u00c6e\u0093\u001a\u0080\u00fb\u0019H|\u00004\u00bci\u00b9\u00c8\b[[\u008cZm\"\u00f8\u0096\u00f9\u00a4\u00dc\u00ad\u00b6\u0010_\u0087\u009b\u007fh\u008a\u00bb$|\u0012\u008d8\u0006\u000e\u00c4\\c\u0080\u0098\u00ddf\u00fda-\u00b6\u00ccB\u0092\u00ca\u00b0\u00b9?\u00b2\u00c6\f\u0007\u00a1\u0012\u0095#\f3\u008ax\u00be\u0003d\u00b7\u00d3\u0098H\u0094\u00eds\u001f\u0002.Z\u0003\u0006\u00afw\u00b2.\u00dd\u008eJu\u00d2\u00d7\u00c8\u00d1\u00ee%\u00bc\u00f5\u0005\u00c9\u00fd\u009a2uE\u0001\u0012\u00ceA%\u000e\u008cIk\u009e\u00c7n\n\u00d2\u00f1ktq}\u0098\u009b\u00c7@w\u001a<\u008f\u00e2#\u00f7l\u0002_\u00da\u00fe\u00c6\u00b8\u00a7\u00f7-`\u00fc\u00c7f\u00e8d\u00c4\u00c0Sk\u0003Zn\u000be\u0083\u0090\u00a95\u00dcs\u0094\u00b7\u0082\u00a8\"Y\u00a6{\u00fb\u0018\u0019\u00027\u00d3\u0002|\u0082\u009f\u0001\u00ab\u00e1g\b\t\u00e0\u0097\u00d4\u00f7\u00c9xO\u00d8\u001f\u0099\u000e\u00df\r\u009e\u0086\u008d\"l\u000b\u00a56\u00e4\u0011^W\u0004<\u00e7\u00ecF\u00bbs!\u00dbus<=)\u008f\u009b\u0089\u00ee1\u00ef\u0080G\\\u00b4@\u008f\u00ce\u0080\u00bd(\u001b1Eh\u00ee\u0003+\u00de\u00d5O\u0017\u0017\u008a\u00f8\r-o]\u0092Oy[\u0013\u009e\"s\u00ff\u0005lEGU\u00c4\u00cb\u00ab\u0090\u00f4I[Uf\u009f\u009f\u00d0\u008f\u00064\u00e7\u0013\u008a^\u00e4\u0097\u00cc\u00a8\u0099o\u00ca\u00861\u008a\u00ead\u00b1\u0005.\u00eb\u009c\u0014\u0005]\u00d7Tx\u00c4E\u0001\u009c\u0011X\u00d4\u00a8\u00d6d;m\u00ceh\u008b\u00a7\u0099y}\u00ba0d\u00f8\u00aa(Q\u00a1\u00db\u00c3VHYr\u00c7\u00168\u00eet\u00bc:\u00cb\u0090P\u001e@h\u000b\u00fe\u00c1.;\u001f8S\u000b%3\u00a3zv\u00e3\u001d\u001e\u00fc\f\u00b5Y\u00b8\u00eb\u00ce\u00a5Q\u00ce\u00c9\u0019\u00ee\u0003\u00f4\u0085\u0096s\u009e\u008b|\u00d1\u00d2\u00a7\u009e?y\b\u0013h\u0093\u00a6\u0097\u00ab\u00ba\u00d46]\u00b1\u0018j?\u00dc\u00e7\u008a\u00be\u0018\u00c3\u008d\u00e2\u0012\u00dcl\u00a1\u0001\u00ad\u00f4\u00f4\u00d1u\u00c0\u007f\u0013\u00dbY\u0097\u00a6\u001c\u009d\u00dd\u00e6H\u0088I\u00c1'\u00ba\u00e5\t\u00cb\u00dfc=\u00fb\u0083ja\u00d7\u00c1y\u00efZ\u00c5\\&\u0089\u0012U\u001d\u0082\u00124\u00a3\u00ec+\u00a0:\u0001\u0088M:\u00bd\u00e8\u00c2\u00ebdj7HQ\u00da\u00f0\u00b4z\u00d2\u0082S\u00ab2\u00aee\u0096\u00f9\u00c4\u008c\u0018Bm\u0081\u0018X\u0085JB8\u007fj\u0007n\u00e4i\u008a\u00e2\u00b10;\u00d0f\"{eu\u001b%!yeV\u00bf2/\u0093@\u00b6n\u00da\u00ae\u00ee\u001f\u00c2\u009d\u00c6\u00ef\u00ca.0#mV&\u00e2m\u0011\u0097\u00f5ay\u001eQN\u0017@\u00b7Uj\u0096\u00d4*\u0013\u0011\u00c4aQ\u0015\u00a8\u00fd3\u008f\u00a8\u00c8\u00e0\u00c5g)R\u00d9P\u0004NL$\u0083\u008e\u00b6o\u00cc\u00a11\u0091XAn\u00b4H%N|\u00bb)BP\u00df\u0093\u00a3\u0094v\u00b3)n\u00b8!~\u0017s\u00d1\u00170j\u0085\u00fap\u00b9\u00124\u00f7:\u009c\u00a2\u008aM\u0095\u001b\u00b8\u001e\u0013\u0013\u0087\b\u0006\u00c1\u008e\u0016t5\u00f0\u00c9\u00a1\u008d\u0086,\u0094\u009a\u0011\u008d@+4\u008f\u0085 K\u0085r}\u0084\u0010J9\u0017\u00d9\r\u00d3\u00cbDJ\u00afIj\u00df\\b\u00f38\u00b1\u000bi\u00af\b\u00a9\u00ef\u00f7\u0011[?5Y\u00a4\u00d7s\u00a4\u00b0\u001e\u0007x\u00b1\u0015\u00af\u0084\u0004\u00a7\u00d4\u00aep:\u00dcmf\u008c\u00ef\u00a29\u007f\u00f90\u00f6\u00b3D\u00aedK\u00d6J\u0086BS\u00a8\u00d2\u00b2\u00e1";
                        var19_6 = "\u008d^T\u0004>\u00dd\u00be_\u00c9\u00d9\u00c8rE\u00f8\u0005f\u00f6\b\u00ea\u00a3\u0012\u00c8e\u0097\u00a9\u00c1E\u00b5H\u00c1\u0004\u009e\u00b27'H4\u001d?\u00ec\u00e6\u00f4\u0007}vS\u0082b\u001c\u008f\u00ab\u009d \u00c8\u0088\u00a3\u00ec$@mN\u0096@\u00fe\u001bjj\u0083\u00e8;\u0015\u00980\u0094\u00db\u00ac\bHe_\\\u00aa9\u008c[;\u00d5Z\u00d4\u00f2P\u0085\u008cs8|\u00b8\u00a3\u00d0~[\u00ae\u0091\u00ee\u0089G\u0007v\u00b4H\u001c&I&J\u00cc\u000fMU8o@\u00c1\u00afr\u001f]Az\t6\u00c5\r\n\u008b\u00e0\u0011Kj\u00fb!pF\u00dd2\u00aa\u00e2\"#\u0000\u00fe\u009e\u0000n\u00ba@\u0092#i\u0012Gz\u0001(\u00f6\u00c1yj\u00048\u0093\u00fbB\u009e\u00f5\u009f\u0084\u00dbN\u00d1!\u00fd\u00a8J>\u00d4 +\u00fc\u0001\u00df\b\u0084\u00b2\u009d\u009d\u00f4\b\u0011\u00922\u00d8\u00e9\u00b3\u0093M\u00d8\u00f1\u00ba\u0096B=F\u0093\u00a1\u00d6\u00d0\u000f\u00f0\u00102\u00c7\u008e\u0013\u00f5\u00a3twq\u00b6\u008a\u00e5\u00be\u00e1\u009e[\u0010\u00daw\u000e\u00ab\u001b\u0080X\u0014i\u0018c\u00b6/\u00bb?80z-\bNG[]\u00d6s2%3\u00ed\u00c0\u0012\u00d6\u0006Ww\u00f5\u00e2\u00a0\u00c1T\fY\u0089\u00db\u00d8\u00dc\u00d3\u00d4\u00a6hSlzL$\u00adM\u00b1Cc\u00b3q\u00e1j(\u009b-SD<l\u00ce\u00d7S\u0005\u00f3\u00a0\u00d6\u00fabh\u0081l\u00db\u009f\u00cb\u00a3\u001c\u00e1a\u0000a8n\u00c1mnD*\u00d7\u0080\u0087\u00df\u0099\u0092P<\u0099\u00c1\u0017\u008a\u00a4:\u00e3\u009a\u00e0\u00a4U\u0012O\u001e\u00065\nG\u00a0x\u00b7\u00a33\u00ff~\u009e\u0086\u00cf\u00a5O=\u00f9\u00a96,\u00ab\u00e6\u00ee\u00b5\u00d9x\u00e3et\u00f3\u0003\u00df\u00c0\u00b8\u008e\u00c5s\u008b\u0091=\u00a7\u00fd\u009e\u009fQf\u00cd\u00c8\u00c8\u0093;\u00b1\u008a+\u0000\u00c4\u0005A\u00eb\u00da\u00f2\u00a1zG X\u00dd\u00ad\u0002x\u0005\u00b1\u0095\b\u00e1\u00cc2p\u00d11\u009cP[}\u00fe\u00fbHF\u00aaS\u0096)\u008c\u00ed\u00da\u00d3\u0012P\u00c7\u00a8%\u00931(\u007f k\f\u009f\u00aa7?\u0016\u00f4\u00f7\u00fe!\u00f4\u00eaA\u009f,P\u00b1\u0085\u00ebL\u00e79\u009b\u00d9\u001d\u00d7\u0081Dy\u00de\u00bc\u00bd\u0080\u00f8\u0083\u00f8\u00bd\u00b4\u00ee\u00f7\u0082\u00e2\u008f\u00b2X[4\u0004\u00b8y\u0089\u00e4\u00b2\u0092J\u00ba\u00a5$eM\u00f3\u001a\u0086\u009dS)\u0097C\u0000\u00b3\u0007 \u0083\u0016\u0098\u00cd\u009f\u009b+R:\\i\u00b6\u00b9\u0087\u001f/%\u0016\u00f6#\u00d5__\u009e\u0084*\u00bb].\u00e1?{P:\u00c0I\u00b8@\u00b5\u00e3\u008cB\u00b6\u00f2\u00ae\n#\u00d4&2\u00cb\u0001 \u00d7\u00b6^\u00a4\u00b5\u0087\u00d6\u00e6\u00a0\u00df|\u007f\u00d7=\u0096ttEt\u00d1\u00df\u008b\u001f\u0015\u0097\u00cf>_\u009a\u00aa\u0088z\u0080\u00f5\u00ff\u00d1\u009c+@\u00b1\u00f9\u0010\\im\u0092~@\u00e2Z\u00d1i\u00a705\u0087[\u0099\u008d\u00da\u0010\u0085\u00fa\u0002\u00d2\u00ae\u00d4@\u0098\u00ea\u00d0\u00fb3m\u00f5\u0087\u00a0\u0010\u00d5&\u00cc|\u0015\u00c6\u008e\r\u0082\u00b5\u00cd\u001d_\u0000\u0006Q\u0010\u00fbLT`11\u008a\u0014g\u00c6e\u0093\u001a\u0080\u00fb\u0019H|\u00004\u00bci\u00b9\u00c8\b[[\u008cZm\"\u00f8\u0096\u00f9\u00a4\u00dc\u00ad\u00b6\u0010_\u0087\u009b\u007fh\u008a\u00bb$|\u0012\u008d8\u0006\u000e\u00c4\\c\u0080\u0098\u00ddf\u00fda-\u00b6\u00ccB\u0092\u00ca\u00b0\u00b9?\u00b2\u00c6\f\u0007\u00a1\u0012\u0095#\f3\u008ax\u00be\u0003d\u00b7\u00d3\u0098H\u0094\u00eds\u001f\u0002.Z\u0003\u0006\u00afw\u00b2.\u00dd\u008eJu\u00d2\u00d7\u00c8\u00d1\u00ee%\u00bc\u00f5\u0005\u00c9\u00fd\u009a2uE\u0001\u0012\u00ceA%\u000e\u008cIk\u009e\u00c7n\n\u00d2\u00f1ktq}\u0098\u009b\u00c7@w\u001a<\u008f\u00e2#\u00f7l\u0002_\u00da\u00fe\u00c6\u00b8\u00a7\u00f7-`\u00fc\u00c7f\u00e8d\u00c4\u00c0Sk\u0003Zn\u000be\u0083\u0090\u00a95\u00dcs\u0094\u00b7\u0082\u00a8\"Y\u00a6{\u00fb\u0018\u0019\u00027\u00d3\u0002|\u0082\u009f\u0001\u00ab\u00e1g\b\t\u00e0\u0097\u00d4\u00f7\u00c9xO\u00d8\u001f\u0099\u000e\u00df\r\u009e\u0086\u008d\"l\u000b\u00a56\u00e4\u0011^W\u0004<\u00e7\u00ecF\u00bbs!\u00dbus<=)\u008f\u009b\u0089\u00ee1\u00ef\u0080G\\\u00b4@\u008f\u00ce\u0080\u00bd(\u001b1Eh\u00ee\u0003+\u00de\u00d5O\u0017\u0017\u008a\u00f8\r-o]\u0092Oy[\u0013\u009e\"s\u00ff\u0005lEGU\u00c4\u00cb\u00ab\u0090\u00f4I[Uf\u009f\u009f\u00d0\u008f\u00064\u00e7\u0013\u008a^\u00e4\u0097\u00cc\u00a8\u0099o\u00ca\u00861\u008a\u00ead\u00b1\u0005.\u00eb\u009c\u0014\u0005]\u00d7Tx\u00c4E\u0001\u009c\u0011X\u00d4\u00a8\u00d6d;m\u00ceh\u008b\u00a7\u0099y}\u00ba0d\u00f8\u00aa(Q\u00a1\u00db\u00c3VHYr\u00c7\u00168\u00eet\u00bc:\u00cb\u0090P\u001e@h\u000b\u00fe\u00c1.;\u001f8S\u000b%3\u00a3zv\u00e3\u001d\u001e\u00fc\f\u00b5Y\u00b8\u00eb\u00ce\u00a5Q\u00ce\u00c9\u0019\u00ee\u0003\u00f4\u0085\u0096s\u009e\u008b|\u00d1\u00d2\u00a7\u009e?y\b\u0013h\u0093\u00a6\u0097\u00ab\u00ba\u00d46]\u00b1\u0018j?\u00dc\u00e7\u008a\u00be\u0018\u00c3\u008d\u00e2\u0012\u00dcl\u00a1\u0001\u00ad\u00f4\u00f4\u00d1u\u00c0\u007f\u0013\u00dbY\u0097\u00a6\u001c\u009d\u00dd\u00e6H\u0088I\u00c1'\u00ba\u00e5\t\u00cb\u00dfc=\u00fb\u0083ja\u00d7\u00c1y\u00efZ\u00c5\\&\u0089\u0012U\u001d\u0082\u00124\u00a3\u00ec+\u00a0:\u0001\u0088M:\u00bd\u00e8\u00c2\u00ebdj7HQ\u00da\u00f0\u00b4z\u00d2\u0082S\u00ab2\u00aee\u0096\u00f9\u00c4\u008c\u0018Bm\u0081\u0018X\u0085JB8\u007fj\u0007n\u00e4i\u008a\u00e2\u00b10;\u00d0f\"{eu\u001b%!yeV\u00bf2/\u0093@\u00b6n\u00da\u00ae\u00ee\u001f\u00c2\u009d\u00c6\u00ef\u00ca.0#mV&\u00e2m\u0011\u0097\u00f5ay\u001eQN\u0017@\u00b7Uj\u0096\u00d4*\u0013\u0011\u00c4aQ\u0015\u00a8\u00fd3\u008f\u00a8\u00c8\u00e0\u00c5g)R\u00d9P\u0004NL$\u0083\u008e\u00b6o\u00cc\u00a11\u0091XAn\u00b4H%N|\u00bb)BP\u00df\u0093\u00a3\u0094v\u00b3)n\u00b8!~\u0017s\u00d1\u00170j\u0085\u00fap\u00b9\u00124\u00f7:\u009c\u00a2\u008aM\u0095\u001b\u00b8\u001e\u0013\u0013\u0087\b\u0006\u00c1\u008e\u0016t5\u00f0\u00c9\u00a1\u008d\u0086,\u0094\u009a\u0011\u008d@+4\u008f\u0085 K\u0085r}\u0084\u0010J9\u0017\u00d9\r\u00d3\u00cbDJ\u00afIj\u00df\\b\u00f38\u00b1\u000bi\u00af\b\u00a9\u00ef\u00f7\u0011[?5Y\u00a4\u00d7s\u00a4\u00b0\u001e\u0007x\u00b1\u0015\u00af\u0084\u0004\u00a7\u00d4\u00aep:\u00dcmf\u008c\u00ef\u00a29\u007f\u00f90\u00f6\u00b3D\u00aedK\u00d6J\u0086BS\u00a8\u00d2\u00b2\u00e1".length();
                        var16_7 = 72;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = creditsCommand.calcString_981(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00c9\u00c3t\u0094\u009d'\b\u00fc\u00a0\u00cf\u00e4Y\u00a1\u00d7Db\u00f2\u00c2\u00d2\u00ee06z\u00f7\u00a3@I m>\u00davo\u00c3|\u00b0X\u00cf\u00e6\u009dZ\u00c6\u00ee\u0088\u00a3\u00dc\u009f0\u00a7{K\u00b4\u0099\u00e3\u00ebM8\u00e9\u001c\u00f8\u00d5X\u001eOD.3`@\u00e5}`\u00a2c\nOb\u00b8\u0093\u0097\u00d9;\u00c3\u0086T\u00bea\u00cfD$H\u000e\u0084Y\u0014\u00c8e\u00d7\u0094\u00a5\u0019\u009b\u00ce\u00dc\u00cb\u00f921j\u00d26o\u0083";
                            var19_6 = "\u00c9\u00c3t\u0094\u009d'\b\u00fc\u00a0\u00cf\u00e4Y\u00a1\u00d7Db\u00f2\u00c2\u00d2\u00ee06z\u00f7\u00a3@I m>\u00davo\u00c3|\u00b0X\u00cf\u00e6\u009dZ\u00c6\u00ee\u0088\u00a3\u00dc\u009f0\u00a7{K\u00b4\u0099\u00e3\u00ebM8\u00e9\u001c\u00f8\u00d5X\u001eOD.3`@\u00e5}`\u00a2c\nOb\u00b8\u0093\u0097\u00d9;\u00c3\u0086T\u00bea\u00cfD$H\u000e\u0084Y\u0014\u00c8e\u00d7\u0094\u00a5\u0019\u009b\u00ce\u00dc\u00cb\u00f921j\u00d26o\u0083".length();
                            var16_7 = 56;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = creditsCommand.calcString_981(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                creditsCommand.listOfString = var20_3;
                creditsCommand.listOfString_1 = new String[30];
                creditsCommand.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[6];
                var3_13 = 0;
                var4_14 = "\u00cf\u00e8\u00bd\u007f\u00ee\u00c6\u0080ia\u001eQ}Y\u0001L\u00f102G3\u00f9\u0082'\u00db\u0085\u00fb\u0015\u00f1\u00e6I\u00a6(";
                var5_15 = "\u00cf\u00e8\u00bd\u007f\u00ee\u00c6\u0080ia\u001eQ}Y\u0001L\u00f102G3\u00f9\u0082'\u00db\u0085\u00fb\u0015\u00f1\u00e6I\u00a6(".length();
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
                    var4_14 = "*\b\u00f5\u00a6f\u001dkM\u000e\u00e7\u0085s_[X\u008f";
                    var5_15 = "*\b\u00f5\u00a6f\u001dkM\u000e\u00e7\u0085s_[X\u008f".length();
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
        creditsCommand.listOfLong = var6_12;
        creditsCommand.listOfInteger = new Integer[6];
        creditsCommand.listOfString[4] = "?\u00ac\u00d9\u00ee\u00e6W\u00a0\u00d8";
        creditsCommand.listOfString[7] = "\u00ae\u00a5P:\u00bb\u0097MuMu\u0085p\r`7\u00bf&\u00f1\u00e9\u00ea't\u00c5K";
        creditsCommand.listOfString[13] = "\u00dcs\u00dcN\u00c7\u009c\u00d2|";
        creditsCommand.listOfString[16] = "Z\u00f9\u00db\u0097S\u00a1\u00e1$\u00f1\u008d\u00b0\u0094\"\u00a0b{L\u00f2Ib#\u009e\u00d7(\u00bcoM\u00b0\u00d7\u00c4\r\u00b4\u00ba\u0096\u00ef\u00faq\u00c6\u00e7}";
        creditsCommand.listOfString[26] = "\u00fe\u00b4i\u00c7\u0097,mo";
        creditsCommand.listOfString_2[1] = "java/lang/Boolean";
        creditsCommand.listOfString_2[3] = "java/lang/Integer";
        creditsCommand.listOfString_2[9] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_463(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_981(byte[] byArray) {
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

    private static String calcString_982(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2520;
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
            creditsCommand.listOfString_1[n2] = creditsCommand.calcString_981(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1215(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = creditsCommand.calcString_982(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1385(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1208(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4F57;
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
            creditsCommand.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1209(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = creditsCommand.calcInt_1208(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1386(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1210(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 41;
            case 2 -> 3;
            case 3 -> 42;
            case 4 -> 37;
            case 5 -> 9;
            case 6 -> 7;
            case 7 -> 22;
            case 8 -> 11;
            case 9 -> 59;
            case 10 -> 5;
            case 11 -> 40;
            case 12 -> 0;
            case 13 -> 15;
            case 14 -> 8;
            case 15 -> 26;
            case 16 -> 25;
            case 17 -> 52;
            case 18 -> 17;
            case 19 -> 53;
            case 20 -> 46;
            case 21 -> 35;
            case 22 -> 47;
            case 23 -> 44;
            case 24 -> 49;
            case 25 -> 14;
            case 26 -> 16;
            case 27 -> 18;
            case 28 -> 6;
            case 29 -> 39;
            case 30 -> 36;
            case 31 -> 24;
            case 32 -> 1;
            case 33 -> 2;
            case 34 -> 43;
            case 35 -> 19;
            case 36 -> 57;
            case 37 -> 34;
            case 38 -> 54;
            case 39 -> 33;
            case 40 -> 48;
            case 41 -> 12;
            case 42 -> 61;
            case 43 -> 63;
            case 44 -> 13;
            case 45 -> 50;
            case 46 -> 45;
            case 47 -> 10;
            case 48 -> 56;
            case 49 -> 21;
            case 50 -> 29;
            case 51 -> 62;
            case 52 -> 28;
            case 53 -> 58;
            case 54 -> 23;
            case 55 -> 27;
            case 56 -> 51;
            case 57 -> 60;
            case 58 -> 30;
            case 59 -> 55;
            case 60 -> 20;
            case 61 -> 32;
            case 62 -> 38;
            default -> 31;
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
        creditsCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_971() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "t/PKiZh5R\u0017sNx6\u0019\u0006t]~sD\u0000o[r3PKHJo)^\u000b|";
        objectArray[1] = Boolean.TYPE;
        creditsCommand.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "Y\"$YLhY\"3\u0005@gCi3\u001b@rD\u0018bB\u00192";
        objectArray[3] = Integer.TYPE;
        creditsCommand.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "aD\f@?\u0013nQTtC4";
        objectArray[5] = "\u0015mI?:6\u001ebXpG.\reQ9";
        objectArray[6] = "mPU+\u0007MqJWw\u001dYaI\u001cf\u0019QgLF+\u001cUrN\u001c\u00bf";
        objectArray[7] = "Zd%x\u0002[F~'$\u0018OV}l5\u001f\\P8!9\u001dCTx&x1LFb07\u0013Zvy/;\u0011@Q";
        objectArray[8] = "@S\u0003i4\u00145s\bf%[Hk\u001ba,\u0012 ";
        objectArray[9] = Void.TYPE;
        creditsCommand.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = "\u0016_|s9\u0003\u0016_k/5\f\f\u0014k15\u0019\u000be:haR";
        objectArray[11] = "\"P!dx/>J#8b;.Ih)f3(L2dk*$\f3#$-$L\"%}t\u001aK(.e-\u001bK#=B;#F*/x\u0018,Q#";
        objectArray[12] = "j\u0014|A.\u0011j\u0014k\u001d\"\u001ep_k\u0003\"\u000bw.=]vH";
        objectArray[13] = "gc?\u0014dOgc(Hh@}((VhUzYy\u000f?\u0017";
        objectArray[14] = "&K/FDT:Q-\u001a^@*Rf\u000bZH,W<F_L9Uf\u00a9";
        objectArray[15] = "3W/m\u0003&/M-1\u00192?Nf \u001d:9K<m\u0018>,If\u0493";
        objectArray[16] = "W6=D]\bW6*\u0018Q\u0007M}*\u0006Q\u0012J\fx_\u0001";
        objectArray[17] = "\u00076\u001c\u00159|1\u0013\u001c\u0015. =\u001c\u0006^.>=\t\u0001/\u007fgjKI";
        objectArray[18] = "$26O\u000e;/='\u0000o5$6#Z";
        objectArray[19] = "@\\\u000bD[B\u0011V\r+\u053e<\u0017^E\u0016BG\u0015\u0000\u0019T?";
        objectArray[20] = "p% \u0016{{&&$V\u0014g$>#\u000exUr|zR%\u0002ssz\u0017vb8+*R\u0014;.!<\u0006mm-%|i";
        objectArray[21] = "\\=R{\u001ai\u0002nI(qb\u001d9^m\u001c\t\\2VxKt\u001e4Wrq2\u000e1]z\u0011l]*\u000e\u0011";
        objectArray[22] = "y\u0004cjXv2\n3j'.$\u001ajaK\u001csY47\u001cKr\u0000ko\u001d60\u0006je'{+\u000ffy\u001a0%_f\u0006";
        objectArray[23] = "p\u000e<bQ\u0014\"\u000f8p0\u023bLN`mY_1\fflSe";
        objectArray[24] = "\u0010>?\u000bSBM=\"\u001b\"\u0011@,\u0006\u0012C\u0011W-4v\u001f\u001a\\ #\n\u001f\nA OHGAU->\u0015D\u001e\u0011@";
        objectArray[25] = "\u0001!^Py\u0014W\"Z\u0010\u0016\bU:]Hz:\u0001~\f\u0012&m\u0007$D\u0017xTH*E\u0014\u0016T_%B@o\u0002\\!\u0002/";
        objectArray[26] = "_AUn1Z\r\u001c\u0014i]\u03e46K\u001326\u0001KZV*/";
        objectArray[27] = "\u001f\u0002b7=&]\u0019g,E` A8',v]\u0003>&&L\u001b\u001c?/\u007f1Y\u001a>%E";
        objectArray[28] = "CJn\u0014c3\bD>\u0014\u001ck\u001eTg\u001fpYI\u00179I\"\u000eJOd\u0007sw\u001cL`G\u001c>\u0011Ak\u0007!u\u001f\u0011kx";
        objectArray[29] = "\u0017Z\u0019\u0012'\u001e\\TI\u0012XFJD\u0010\u00194t\u001e\u0000@Cb#\u0016]\u0016NcOBD\u0019\u001fX\u0013EQ\u001c\u0001eXK\u0001\u001c~";
        objectArray[30] = "\u0004[\u0013<{OPB\u001cm@FXB\u0015k,t\t\u0005I3x#\u000eX\u0014ez^L^\u0015o@\u0013WW\u0019s}XY\u0007\u0019\f";
        objectArray[31] = "\u0003B,Q\u0016\r\u001a\u0007 Md\u04c4jE4M\r\b\u0017\u00072L\u00072Q\u00183E^O\u0013\u001e2Od";
        objectArray[32] = "j\u0003&+\u0005H8^g,iJ\u0003\b8~\u0014L:\u001c`b\u0015#i\u00062m\u0006\u001a}^.li";
        objectArray[33] = "RO\u001a\u007fE\u000f\u0003E\u001c\u0010\u01c5q\u0005MT-\\\n\u0007\u0013\bo!OYL\u001c}P\u0012Z\u0013X\u0010";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "ilY#h/?o]c\u000781f^0Pll0\u0004d\u0007o7hE3~94l\u0005";
    }

    private static Class calcClass_871(long l, long l2) {
        Class<?> clazz = null;
        int n = creditsCommand.calcInt_1210(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            creditsCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2613(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2614(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2615(long l, long l2) {
        int n = creditsCommand.calcInt_1210(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = creditsCommand.calcClass_871(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = creditsCommand.calcClass_871(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = creditsCommand.calcField_2613(clazz3, string2, clazz2)) != null) {
                    creditsCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = creditsCommand.calcField_2614(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        creditsCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = creditsCommand.calcClass_871(1269374500196568L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2613(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2614(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2615(long l, long l2) {
        int n = creditsCommand.calcInt_1210(l, l2);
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
                clazz3 = creditsCommand.calcClass_871(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = creditsCommand.calcClass_871(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = creditsCommand.calcMethod_2613(clazz, string, clazz2, n2, classArray2)) != null) {
                        creditsCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = creditsCommand.calcClass_871(1269374500196568L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = creditsCommand.calcMethod_2614(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        creditsCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = creditsCommand.calcClass_871(1269374500196568L, 0L);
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

    private static MethodHandle calcMethodHandle_871(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'J' || c == 'h' || c == '\u00d2' || c == '\u00a3') {
                field = creditsCommand.calcField_2615(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'h' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = creditsCommand.calcMethod_2615(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1216(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = creditsCommand.calcMethodHandle_871(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1387(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(creditsCommand.class, "calcObject_1215", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(creditsCommand.class, "calcInt_1209", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(creditsCommand.class, "calcObject_1216", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

