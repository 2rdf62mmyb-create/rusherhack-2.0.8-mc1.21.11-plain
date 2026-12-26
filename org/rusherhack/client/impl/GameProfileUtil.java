/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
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
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.api.utils.WebUtils$FormBuilder;
import org.rusherhack.client.impl.CipherUtil18;
import org.rusherhack.client.impl.CipherUtil2;
import org.rusherhack.client.impl.CipherUtil30;
import org.rusherhack.client.impl.JsonElementUtil2;
import org.rusherhack.client.impl.StringBufferUtil3;
import org.rusherhack.client.impl.Util;
import org.rusherhack.client.impl.Util10;
import org.rusherhack.client.impl.Util11;
import org.rusherhack.client.impl.Util4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VersionUtil2;
import org.rusherhack.local.LocalAccess;

public final class GameProfileUtil {
    private static final URI CONST_724;
    private JsonElementUtil2 jsonElementUtil2;
    private static final URI CONST_725;
    private static final URI CONST_726;
    private String string;
    private String string_1;
    private static final URI CONST_729;
    public static final String CONST_730;
    private String string_2;
    private static final URI CONST_731;
    private GameProfile gameProfile;
    private static final URI CONST_733;
    private static final URI CONST_734;
    private static final URI CONST_735;
    private static boolean boolValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final long[] listOfLong;
    private static final Long[] listOfLong_1;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private void doVoid_276() {
        long l = longValue ^ 0x81520E61656L;
        GameProfileUtil gameProfileUtil = util4;
        URI uRI = CONST_729;
        long cfr_ignored_0 = 0x6D338662D88E54E3L ^ l;
        long cfr_ignored_1 = 0x5A87A7634B974B54L ^ l;
        Class<Util4> clazz = Util4.class;
        HttpResponse.BodyHandler<Util4> bodyHandler = WebUtils.ofJson(clazz);
        HttpRequest httpRequest = WebUtils.newRequestBuilder(uRI).header("Authorization", "Bearer " + gameProfileUtil.string_2).build();
        Util4 util4 = WebUtils.sendRequest(httpRequest, bodyHandler).body();
        GameProfileUtil gameProfileUtil2 = gameProfileUtil;
        Util4 util42 = util4;
        gameProfileUtil.gameProfile = new GameProfile(util42.uUID, util42.string);
        gameProfileUtil.setString_2(util4.string);
    }

    public void setUtil(Util object) {
        block3: {
            long l;
            block2: {
                l = longValue ^ 0x1332EB8D5210L;
                boolean bl = GameProfileUtil.isEnabled_408();
                GameProfileUtil gameProfileUtil = object2;
                Object object2 = object;
                Object object3 = object = gameProfileUtil;
                ((GameProfileUtil)object3).string_2 = ((Util)object2).string_1;
                super.doVoid_276();
                JsonElementUtil2 jsonElementUtil2 = ((GameProfileUtil)object3).jsonElementUtil2;
                if (bl) break block2;
                if (jsonElementUtil2 == null) break block3;
                Object object4 = object;
                ((GameProfileUtil)object4).jsonElementUtil2.string_1 = ((GameProfileUtil)object4).jsonElementUtil2.string_2 = ((GameProfileUtil)object).getString();
                jsonElementUtil2 = ((GameProfileUtil)object).jsonElementUtil2;
            }
            long cfr_ignored_0 = 0x3F6654583A175158L ^ l;
            jsonElementUtil2.string = "refresh_token:" + ((Util)object2).string;
        }
    }

    public GameProfileUtil() {
        long l = longValue ^ 0x6B077A95A7C7L;
        GameProfileUtil gameProfileUtil = this;
        gameProfileUtil.string_2 = "";
        gameProfileUtil.jsonElementUtil2 = null;
    }

    /*
     * Exception decompiling
     */
    public void doVoid_277() {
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

    private Util calcUtil(String object) {
        long l = longValue ^ 0xEC398A02D52L;
        GameProfileUtil gameProfileUtil = util10;
        long cfr_ignored_0 = 0x7F44BDBAC14CEE4AL ^ l;
        long cfr_ignored_1 = 0x4D57ECB4E02B9F86L ^ l;
        long cfr_ignored_2 = 0x103BA6B6CF9EB4A5L ^ l;
        long cfr_ignored_3 = 0x47A8FA9745DCDB5FL ^ l;
        long cfr_ignored_4 = 0x4B6D9438A57AAD26L ^ l;
        WebUtils$FormBuilder webUtils$FormBuilder = WebUtils$FormBuilder.create().add("client_id", "29868cb5-1806-403e-b176-d3dcd76f3abb").add("refresh_token", (String)object).add("grant_type", "refresh_token");
        URI uRI = CONST_726;
        object = WebUtils.newFormPostRequest(uRI, webUtils$FormBuilder).build();
        Class<Util10> clazz = Util10.class;
        HttpResponse.BodyHandler<Util10> bodyHandler = WebUtils.ofJson(clazz);
        HttpRequest httpRequest = object;
        Util10 util10 = WebUtils.sendRequest(httpRequest, bodyHandler).body();
        if (util10.isEnabled_731()) {
            long cfr_ignored_5 = 0x52DE140944D26B92L ^ l;
            Object[] objectArray = new Object[2];
            objectArray[3 & 4] = ((StringBufferUtil3)util10).string;
            objectArray[4 ^ 5] = ((StringBufferUtil3)util10).string_1;
            throw new Exception(String.format("Error %s: %s", objectArray));
        }
        long cfr_ignored_6 = 0x3CD0ED45EF433CE7L ^ l;
        return gameProfileUtil.calcUtil_2("d=" + util10.string, util10.string_1);
    }

    public String getString() {
        long l = longValue ^ 0x14CE06350619L;
        return this.string;
    }

    public void setString(String object) {
        long l = longValue ^ 0x6C6B770E6872L;
        GameProfileUtil gameProfileUtil = object2;
        Object object2 = object;
        object = gameProfileUtil;
        ((GameProfileUtil)object).string_1 = object2;
    }

    public void setJsonElementUtil2(JsonElementUtil2 object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue ^ 0x78E64B42BC3L;
                boolean bl = GameProfileUtil.isEnabled_407();
                GameProfileUtil gameProfileUtil = object3;
                Object object3 = object;
                Object object4 = object = gameProfileUtil;
                object2 = object3;
                if (!bl) break block2;
                ((GameProfileUtil)object).jsonElementUtil2 = object3;
                ((GameProfileUtil)object).setString_2(((JsonElementUtil2)object3).string_1);
                ((GameProfileUtil)object4).setString(((JsonElementUtil2)object2).string);
                if (!((JsonElementUtil2)object2).isEnabled_1925()) break block3;
                object4 = object;
                object2 = object3;
            }
            ((GameProfileUtil)object4).string_2 = ((JsonElementUtil2)object2).getString_5();
        }
    }

    public String getString_2() {
        long l = longValue ^ 0x6CB20E12EFC7L;
        return this.string_2;
    }

    public String getString_3() {
        long l = longValue ^ 0x126C50B70013L;
        return this.string_1;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block23: {
            block22: {
                block24: {
                    block21: {
                        block20: {
                            GameProfileUtil.longValue = VectorUtil.calcUtil3_2(-7647646364965780203L, 9093778514435941499L, MethodHandles.lookup().lookupClass()).calcLong_10(21053905343674L);
                            var25 = GameProfileUtil.longValue ^ 139139875349644L;
                            GameProfileUtil.listOfObject = new Object[108];
                            GameProfileUtil.listOfString_2 = new String[108];
                            GameProfileUtil.doVoid_278();
                            GameProfileUtil.map = new HashMap<K, V>(13);
                            GameProfileUtil.setBool_15(true);
                            var16_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                            v0 = SecretKeyFactory.getInstance("DES");
                            v1 = new byte[8];
                            v2 = v1;
                            v1[0] = (byte)(var25 >>> 56);
                            for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                                v2 = v2;
                                v2[var17_2] = (byte)(var25 << var17_2 * 8 >>> 56);
                            }
                            var16_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                            var23_3 = new String[52];
                            var21_4 = 0;
                            var20_5 = "\u00d3\u00ab;\u0012\u00e35\u009f\u00b9\u00d5\u0084\u00c5\u00d5\u00d0DB \u00fa\u00d3\u0085\u00af\u00afPS\u00ea(\u00f6\u0002\u00cb\u0006\u00d0\u0086\u00b3-\u008ev\u00b3Q\u0098\u0018#\u00d1\u0081^\u00d6Z6\b\u00cf\u00fe,Z\u00d9\u00cb\u00efN0\u0016\u00ad\u00c9y#\u00b2m\u00f6\u00dc@U\u00f9\u00b1X\u0096\u00b5\u00fb\u0099\u00da\u001d\u008e\u00b5\u008eS\u00e7\u0080l}\u0007.\u00fe\u0015\u0084\u00b3\u008f\u00e5\u00be\u00c1\u0001]z\u00d3B\u0092\u00c1*\u0005\u0018\u00a0w\u007fcCq\u00d8\u008b\u0080\u00afpjA\na\u0084'\u0000\u00aa\u008b)\u009a\u00ca\u00bcS\u008b\u00a8&PM\u00f6\u0091!-#\u00fd\u00c2\u00fb\u00ba\\&\u009a\u0092\u0006om\u00a4T3n\u0088\u008f\u00ed\u00f5:H@;:[\u00e6\u0086m\u00d3\u00f2|\u00a0\u00e0\u0016~\u00da\u008a\u00db\u00c2@T\u0012I\u00bb+\u00d5\u00be\u00d0\u00a7o\u00c8n\u0005\u0017\u00f8\u001f\u00fer(\u00ff\u00fa\u0007K\\\bOxa\u00d3,\u0083\u0097\u00d5\u0087t\u00e55\u00c8W}\u00fa\u00d4<:/5\u00f7\u00a1\u00fb\u00ee\u0014\u00f4(\u00e2\u00ee/\u00b3\u00bb\u00fe\u00c8\u00c2_\f\u0092/'a\u00c4:\u0000W\u0095\u00a2<1q\u00ae\\G?\u0006#X3\u00efl\u00eew\u0018\u00ab\u00b9\u00aa\u00c6\u00b5\u008d\b`7\u0005\u0084l\u0016\u00ba\u00c6\u0090\u0084\u00fa\u0015k\u00d4\u00de6t\u00f0b+\u00dc\u00b12\u00ce\u0010\u00e7eV\u00c4y\u00e3\u00e4\u00a6\u00f4gwa*\u008c\u00c5\u00b4\u0010\\I;\u0083\u00f1X\u00fbC\u00bdXO\u00a5d\u0090\u0016b@\u0017\u001e:\u00f0\u001d\u00a0\u0091\u00ab\u0018\u00d2\u00d6^:y\u00f35^~KT{\u00c5[\u0086\u00ac\u00ed\u00b5n\u0003\u00f8\u00fc\u00f1\u00f9\u00d4hh\u00c9\u00f9\b\u00f2\u00ac\u00cc\u0090\u0019{\u00ce\u00c5\u00a6\u001f\u00a6\u00c5p=\u0019\u00e4\u008e\u00ad\u0088\u00e6\u00e7\u00c3\u0091\u00ce\u001eP\u00e1\u00c6)+\u0019\u00d7R\u00f1)\u0084\u00fdE\u0017'\u00df\u00f3\u008d\u00ef\u0098\u00e1h\u0081\u007f\u00bf\u009c\u00c4\u008a\u00cfJ\u00e3\u00d3\u0010:\u00a8\u00fb\u00f4\u00e85V\u001e\u0003\u00aa\u00bf\u0015\u009b\u00f4\u0012e\u0002B9\u0091\u00c7t\u00155s\u0012@\r2\u00e7\u000f7ib\u00fd\u0096m\u0092\u00e0\u00e5\u0019A\u0083\u00ecC8!0hz``3\u00ba\u00aam\u00f7\u001cJ\u0007\u00c9_\u00a7\u00f3\u00a5Z\u00e5d\tOF\u00fdl1\u00b0j\u0001X5\u00fe\u00bf\u00f1S~B\u00a1\u0097ASP^;r\u00a0.\u00cc\u00b6\u00e2\u009dI>\u00e7\u00e6\u00b9\u00f0\u00ac:\u00d0\u008ak\u0013k\u00b6wgZ\u0014\"\u0016\u00e7\u008c\u00bd\u0006\u001e\u00a4\u00b8\u001e\u00d0T\u00ad\u00cb\u000fl\u00b9\u00eb\u00d5\u0016\u0005\u00f9\u000f!\u00f4\u00bf\u00aa<\u009f\u0093\u0016/\n^'K\u0010\u0095\u00f9-DW\u0098F\t\u00ca/,\u00b6\u00e6^\u00e8\u0012 0{\u0017\u00aaG*a\u009aZ\u00fa\u0005+\u009b\u00cc]\u00b0\u00d6Q\u00a2\u00a4\u00ba:\u00de\u008c\u0005\u001c\u00c5\u00ae\u00d8^\u00c7Z8q-\n\u00d3\u00e5\u00e3cax\u001b\u00af\u00b1y\u009e\u0097\u00b1\u00c3W\u00953\u00ee\u00fd\u0093\u00ce\u00e3V\u00be\u00f5\u0091\u009et\u00e62v\u00df\u0005\u00c2\u009f\r\u00995\u00d8|\u009b\r\u00fd\u001co\u0002\u0083\u00e2>?\u00f9\u00be#0`\u00few\u0006a\u0094k\u0098>\u00db+\u00fa\u00cf\u009c4\u00ceNF\u001e\u00d7\u0003~'@\u0003\u0085\u001c6\u007f\u00c8\u00f7*\u009f\u0011\u00f5E-\u00e3s\u0013-\u0013\u00b5\u00d4\u00ce\u00faa\"\u0080f\u0092{\u00c4B\u00fd\u00fc\u00d8o\u00ad\u0014\u0010|g\u00fdj\u0002\u0098\u00ec6@E0\u009e\u00c3N\u008c\u0081\u00e1\u0095*\u008d\u00f7\u00c7TB\u0098K\u00ffr\u00af\u00f0_\u00ecxL\u00ef\u00e8c\u0004T\u00ec\u0093\u001f\u00a3\u00cc\u00e5X\u00e3k\u00aa:\u009d\u0090\u0087L\u00c8&\u00ecS&#\u000eh\u00bb\u001f\u0016\u00d5 \u00ebb\u0087M\u00cd\u00b1\u00bc;\u00de\u0006\u0001$\u0093~/;\u000f\u00cbC\u00c7s/sV6\u0006!\u00b9]L]\u00c4K\u00da\u00e2\u0019l\u00d5\u000b\u00b1\u0003\u0003\u000f\u00cb\u000e\u00cbzx\u00e9XO +\u0087\u0010%t\u0082\u008a\u00c1\u00a4|`4\u00d4k\u00ca\u00f2\u00b7]\u00f0\u000e@{\u00e4\f\u00df\u000b'\u00cdF\u00fe}\u00e1\u00a6\u00e0s\u00ab?\u00e58\u0000\u00d2\\\u00bbt\u00866~\u0081E\u0094\u00bc\u00a2!R\u00fa\u00bf\u00d7\u00b4\u007f*\u00e0\u0014\u0000'I\u00dbY\u00ff\u00dd*7\nP\u009dRy\u00db\u00a5\u00d9\u0016\u00b7\u00e2'\u001f\u0017\u0088 \t\u00df<D\u00ee\u00faN\u0087\u00eb\u00ab\u00cd\u00d5\u0019\u00f4\u00a6\u00bc\u00a9\u000b\u0082\u001e\u00c5\\5\u00aaq\u00fcwbC4\u009c48\u00fe\u00e2\u00b9\u0080\u00bb\u00b3\u0010\u008coi\u0094\u009c\u001e\u00bcoX\u0096\u00a2\u001a\u00e9L#\u00cf\u001c\u00ca\u009dw\u00e4\u0092\u00c5\"\u0097\u00e8!~\fz\u00d9\u0010\u00f2\u0003\u00f1\u00ec\u00cf\u00d4\u00f6\u00ef\u00e2\u00d3\u00a5\u0017\u00d4\u00a5\u00ad\u00f3\u00c1 H\u00d2\u001e\u0005\u00c2\u00cf\u00cd\\h\u009c\u0003\u0093\u0092\u00b1\u00d5gGf\u0088\u00fe\u00fd\u00b7\u00e1\u00a2T\u00d1l\u00dcj)\u000e\u009a@F\u00c2\u00cbA\u00ee\u008a\u0082S\u00e6E\u00efgR\u00107[\u00d1\u00a9\u009c\u00f2\u0011EH\u00b0\u00fal\u00cc\u0098\u0083\u0001|\u00ec\u00bb\u00d2\u0005n\u0004\u000f\u00e1\u008d\u009b\u0016,\u00ca\u00ec\u0091\u0097m(\u00c4~\u00f3I\u00ec\fb\u001f\u00c2\u0017'4Uav\u0018][\u00ec4\u00ab0\u00fd\u00e7\u00d8\u00caO\u00efx\u00f6\u00e1\u008eJv\u00a9\u0005\u00fbpH\u00d9\u0018A\u00d9\\\u008f\u001e\u00b5\u00fd\u00a2\u00e2:r\u00f8 $\u009a\u0017\u00e8\u00a2\u0096+|\u009c\u00f1\u0087\u0010\u0018\u0097\u00d6{\u00c8,<\u00de\u009a\u00c2K\u0086\u00b7)\r\u00ca(\u001fT\u000b|=l\u00c8\u00c7ALE\u00cc\u001f\u00c2e\u0018\u00f0Ajk\u008d]N\u008a9\u00b3a\u008a\u009b{5b\u00fdw\u00c9\u0007\u00eca\u00e8T L\"\u00c5\u00e0\u00985\u00d3h\u0015\u00c3\b\u00cbA\u000e@\u0083\u0084\u00df\u00c1!\u00ad\u00e3\u00c3q\u0016\u0000\u00b2\u00b4rZ\u00f1\u00ec\u0010a9\u00ce\u00e2\u00daV\u00e9;w_\u0018\u0016]`\u00c8\u00c3 \u0097\u0090sP\u00f8\u00cd\u0018\u00f6\u0092D\u00cc=\u0093\u00ec\u00b5\u001ck\u00bcj)\u00c2 \u00b2\u0006\u0092\u00b0:|\f:\u00c6j@m)\t\u001e\u00ac\u00e3\u00fbu\u0090.\u008bT\u00fbr\u00b3\u00fdWy7\u00c3\"\u0099+r@\u00cd\u0090;\u001d\u00112\u00dec\u00e7\u00f8\u00f9\u001e\u00ba %\u00dd\u00c1pf8\u009a\u0011m\u00cd\u00d3]\u0091\u00f9#-\u00a3)#\u0014WP\u00f8\u0085k \b\u00ad\u00c9\u00a3^9y\u00ae\u00c2\u0099$\u00ac\u0002\u00fdV\u00bc'\u008b\u00b0\u00e0\u00ac\u00c6v\u00f8\u0098\u00a3\u00a6\u00f4\u00ff\u009a\u00d9\r([1Xg\u00acAR\u00ef{\u00f5\u00a0\u000b\u00f8\u00a0\u009f\u00bd{\u001a\u00e6r7\u00f1\u00f2\u0013\u00e7\u0017&\u0091yOPM\u009f\u00e1\u00e4z\u00f0>\u00c1\u008c@`/1\u0083\u00fbK\u00b4\u00f1\u00adPv\u00d7\u00ea\u00fc:6\u00a0\u00d7M7\u00d8\u00cc\u00c6\u009a\u00deb\u0091\u001e-\u00b7H\u0018\u00e1\u00af\u0003/\u008ah/\u0014\u00f1@\u0000BZ\u0096\u00dd\u0081\u00a9\u009b\u00f6;\u00c2\u000f\u001e\u00c4z7\u00ae\u00ae\u00df\u00102oPm\u00a6t\u00e6\n\u001a\u0090\u0087|\u00ff\u00e0\u00a6\u00d57\b\u0005\u00e9K\u00d4\u0015\u00d0\u00c4M\u00a4\u00ff\u00bd\u00a4\u00f0\u00aed\u009d~r\u00b1(P\u00b3,\u00e3\u009f\u00d6\u00b3'w;\u0091\u00c0*\u009d\\\u009ae\u00ac\u0084\u0010E\u0081\u00e4\u008c\u00f2\u00853\"g\\\"s7\\\u0080\u009d\u0081\u0007r\u00feDi\u00d3\u009a1 f\u008eQ*\u008b\u00f2\u00b6\u0090vJr\u00d8\u000b\u008f\u0016\u00aa\u0019K%9\u00e7\u00dd\u00d7m\tT\u0003\u0082\u0005\u008f\u00d01 *4b\u00a2e_\nBN<\u00b2\n\u0083\u00b4\u008e\u00fd0\u00bcs]x\u00cc\u008b\u00a5\u00944\u00d0\u00d7\u001e\u009f\u0096\u00bdP\u00b4\\\u0089\f\u0010t/\u00d2\u00cc\u00d4\u00a6\u00d5\u00b7\u00b4/\u0083\u00f3p\u0098T\u00a0\u0005&\u000eH=1\u00fd\u00fdF\u00e8\u0088\u0093\u00beP\u00b6\u0018\u00fc{l/\u009a\u00fc\u00e4J\u0080i\u0019Y\u00f4Fq\u00f5\u00e7qP\u008cZAa{\u00a0\b\u0092\u007f0\u00b6\u00b4O\u0018),\u00d5,\u00d7\u008b\u008f\u00edT\u001a\u00181M\u0007\u00156\u00b0o\u00c0\u0088\u00c4te\u00ad\u008a\u00e1\u00a8\u00ecx\u0000\u00deL\u0096(\u00d5PG\u00d9\u00f9\u00df x,\u0000\u00d3\u00cf\u00ea\u00a5\"(`w\u00f2E;\u00a2\u00acuY\u00d0\u001c\u00f3\u00d8\u0007\u0010\u00b8D\u0002-r\u00dd\u00b8u3bzNnP\u008c\u00ad\u00b7X\u00b2\u0093:nr\u0086Q\u009d\u00da(|Z\u0007\u00afK\u0010Z\u00b1\u0005\u00ff\u00f8\u00a4\u0003v,\u0099\u00e7\u001e\u00cd\u00fc\u00bfJ\u0083\u0010\u00d6h\u00eb\u0099\u001a[\u00c5\\\u00f0\u00c7E\u001d\u0019\u00dbQH@HG\u00e0\u0019\u00a7'*\u0003\u00cap\u008c\"\u001f\f\u0099\u00df\u00d1f\u000b\u0011\u001b\u00c0\u00ed\u00e4*u9(,\u00cb\u00cd@\u00f4\u0082\u00f5\u009a\u00f0>\u00b4\u00a5\u00a5\u00f5u:F\u0080\u00ea\u00c4\u00ecq\u009a\u00a3w\u0091\u00f0\u00cc\u00b2\u0011gk(]\u00b2\u0001\u00101\u0094\u00ff\u0013\u00aa\u0093\u00f0\u00b2d'\u00e8\u0005\u009d\u00c5H\u0005\u0010\u0001\u009f0e)u\u00e2\u0097\u00e8\u00a7\u00a8\u00d0\u00d91\u00f52\u0010Pd\u0090n\u00f9v\u0090\u0090\u00b0\u0085\u00c6\u000b\u00b5w\t\u009b(b\u0013\u0014es}\u0012Em\u00f7L\u00b3\u00e7z\u00f0~V\u00b9\u00a2\u0013$\u00e9\u00a3\u0094T\u00c0q4\u00f5\u00ac\u0099\u0013\u00b0\u00ca\u000e\u00bb\u009d\u001b\u00e1bp\u00ac\u0083\u00aa*\u00d1u\u001b\u00f8j\u0019\u00ad\u009f`s1\u00e6f`\u009d4\u00ba{b\n4\u00e8)ia'*1\u001d!\u00b1\u0006\u00ab\u0091O\u0091\u00808\u00c4N\u00b7]\u00d4\u0092\u00f6Ig\u0094S\u0011\u00c9`\u00c1\u00d1\u00a3\u00d9:\u00ad\u00e3Y\u008d\u00f4\u0012\u0018\u00f3\u0004\u00cd\u0011\u00dc|\u00e2\u00d4\u0010\u001f\u00b5\u00d46\u00f5\u00f3\u00e2\u00f3\u009e\u0013\u008f1<9`\u00d5\u00829\u00c8\u0083\u00e1\u0094\u00fa\u008e'\u00f2\u00af\u00ce\u00cd\u00de\u00d2:7^\u00d6(\u0098\b\u00f2\u00cdO\u00c51\u0096\u00f9oe\u00fa`\u00ad\u00d3\u00b8\u0015\u0088F\u001c(\u0004\u00c1\u0018\u00bfm\u00d2\u00b7//\u0017\u00eb\r\u00dbh\u00c0\u00e8\u0089\u00ae\f ::\u0082\u0006@Z\u0087/_^\u008a-\u00d9\u0019\u00c1\u0092\f\u0088\u00a47(\u00ee;\u00c2\u0087P\u00e1\u0099\u00aaD\u0093;`\u001f\u00da\u00a9\u00e8\u001a\rJ\u00efI}\u0096\u00cf\u00a2<\u00be|\u008eW\u00dbJ\u00b5\u0010\u00bd\u00f2\u0016\u009a\u00f4\u00ab\u00c2A\u0016@rF\u00df\u001c\u00c9_t\n\u0012\u00d3\u00f1\u0088\u001f\u00ac\u008d/\u0010t\u00e8X\u00e8\u0089UW+\u008cU\u001e\u00f1\u00db6D|6\u00b7@\u00c9\u0089\u00dd\u00fe\u00f8D\u0098\u00f1M\u00af\u00e1>\u00cc9\u00ad(\u00b2w\u00a3H\u00fb\u00c0\u00af'\u0001y\u0080\u00f0H&\u00f2\u00c0\u00f2\u0086\u0001\u00fd\u00bf\u00e7\u0099\u0099\u00f4\u00c0POX\u0005\u009f\u00922\t\u00dc\u00e6\u00c9\u00ac\u00aa@\u00d1Q\u00fbD\u001dvoR\u00887\u00c0\u00eb&s\u0094\u00b3N/\u0014K\u009ac\u00c6\u00c7O\u0095=\u00b4*!\u0080\u00f9\u00dfn\u0083\u0002\u00f5\u0087\u00a3\u00a9^\u0092r}\u00938M)7\u00a4w%\u00c4\u00a6\u00e9\u0083\u0017\u0016\u00c7lK\u00d5\u0083d.E\u0085\u00df\u00ab\u0018g.\u00f0\u00cf\u0080\u00a6\u00be\u00d2\u00a5\u00ec\u00858\u00f2\u0081d\u00a9\u0006\u00a0*QU\u00f5H\u00ca\u0004\u0082A:\u0096\u00ec\u00bdS\u0018\u00a1\u00a7\u00e4\u00e6\u00111\u00bf\u00e77\u009d\u00b6\u00b9`\u0000%\u0081\u00127[=L%\u00e1}`\u00cd\u00e3\t(\u00a0Y\u00e6\u0096\u00a8\u00e4+?7(\u00f3\u00d4\u00c3\u00a5n\u00f3\u00db\u009b\u00a7x\u00af\u00ce[\u00f1\u00df\u00db\u000fG\u00b3\u008b\u008fQ\u00ac\u0095\u00e1O\u008aH\t\u0086\u00c8q\u00aa6\u009e/\u00fb[\u00f7\u0098\u00ff\u0015\u00fa\u0093\u00d4\u0094\u0091@\u00fa\u0089#&\u00b3)\u00e8=\u00db\u00dd\u0096\u0085\u0001\u00eb\u00cf:\u0019\u00e3\u00ff+H\u0096\u0084\u00bd\u00e3\u00dd<\u0095\u0001nb\u00ef\u00f3\u00d5";
                            var22_6 = "\u00d3\u00ab;\u0012\u00e35\u009f\u00b9\u00d5\u0084\u00c5\u00d5\u00d0DB \u00fa\u00d3\u0085\u00af\u00afPS\u00ea(\u00f6\u0002\u00cb\u0006\u00d0\u0086\u00b3-\u008ev\u00b3Q\u0098\u0018#\u00d1\u0081^\u00d6Z6\b\u00cf\u00fe,Z\u00d9\u00cb\u00efN0\u0016\u00ad\u00c9y#\u00b2m\u00f6\u00dc@U\u00f9\u00b1X\u0096\u00b5\u00fb\u0099\u00da\u001d\u008e\u00b5\u008eS\u00e7\u0080l}\u0007.\u00fe\u0015\u0084\u00b3\u008f\u00e5\u00be\u00c1\u0001]z\u00d3B\u0092\u00c1*\u0005\u0018\u00a0w\u007fcCq\u00d8\u008b\u0080\u00afpjA\na\u0084'\u0000\u00aa\u008b)\u009a\u00ca\u00bcS\u008b\u00a8&PM\u00f6\u0091!-#\u00fd\u00c2\u00fb\u00ba\\&\u009a\u0092\u0006om\u00a4T3n\u0088\u008f\u00ed\u00f5:H@;:[\u00e6\u0086m\u00d3\u00f2|\u00a0\u00e0\u0016~\u00da\u008a\u00db\u00c2@T\u0012I\u00bb+\u00d5\u00be\u00d0\u00a7o\u00c8n\u0005\u0017\u00f8\u001f\u00fer(\u00ff\u00fa\u0007K\\\bOxa\u00d3,\u0083\u0097\u00d5\u0087t\u00e55\u00c8W}\u00fa\u00d4<:/5\u00f7\u00a1\u00fb\u00ee\u0014\u00f4(\u00e2\u00ee/\u00b3\u00bb\u00fe\u00c8\u00c2_\f\u0092/'a\u00c4:\u0000W\u0095\u00a2<1q\u00ae\\G?\u0006#X3\u00efl\u00eew\u0018\u00ab\u00b9\u00aa\u00c6\u00b5\u008d\b`7\u0005\u0084l\u0016\u00ba\u00c6\u0090\u0084\u00fa\u0015k\u00d4\u00de6t\u00f0b+\u00dc\u00b12\u00ce\u0010\u00e7eV\u00c4y\u00e3\u00e4\u00a6\u00f4gwa*\u008c\u00c5\u00b4\u0010\\I;\u0083\u00f1X\u00fbC\u00bdXO\u00a5d\u0090\u0016b@\u0017\u001e:\u00f0\u001d\u00a0\u0091\u00ab\u0018\u00d2\u00d6^:y\u00f35^~KT{\u00c5[\u0086\u00ac\u00ed\u00b5n\u0003\u00f8\u00fc\u00f1\u00f9\u00d4hh\u00c9\u00f9\b\u00f2\u00ac\u00cc\u0090\u0019{\u00ce\u00c5\u00a6\u001f\u00a6\u00c5p=\u0019\u00e4\u008e\u00ad\u0088\u00e6\u00e7\u00c3\u0091\u00ce\u001eP\u00e1\u00c6)+\u0019\u00d7R\u00f1)\u0084\u00fdE\u0017'\u00df\u00f3\u008d\u00ef\u0098\u00e1h\u0081\u007f\u00bf\u009c\u00c4\u008a\u00cfJ\u00e3\u00d3\u0010:\u00a8\u00fb\u00f4\u00e85V\u001e\u0003\u00aa\u00bf\u0015\u009b\u00f4\u0012e\u0002B9\u0091\u00c7t\u00155s\u0012@\r2\u00e7\u000f7ib\u00fd\u0096m\u0092\u00e0\u00e5\u0019A\u0083\u00ecC8!0hz``3\u00ba\u00aam\u00f7\u001cJ\u0007\u00c9_\u00a7\u00f3\u00a5Z\u00e5d\tOF\u00fdl1\u00b0j\u0001X5\u00fe\u00bf\u00f1S~B\u00a1\u0097ASP^;r\u00a0.\u00cc\u00b6\u00e2\u009dI>\u00e7\u00e6\u00b9\u00f0\u00ac:\u00d0\u008ak\u0013k\u00b6wgZ\u0014\"\u0016\u00e7\u008c\u00bd\u0006\u001e\u00a4\u00b8\u001e\u00d0T\u00ad\u00cb\u000fl\u00b9\u00eb\u00d5\u0016\u0005\u00f9\u000f!\u00f4\u00bf\u00aa<\u009f\u0093\u0016/\n^'K\u0010\u0095\u00f9-DW\u0098F\t\u00ca/,\u00b6\u00e6^\u00e8\u0012 0{\u0017\u00aaG*a\u009aZ\u00fa\u0005+\u009b\u00cc]\u00b0\u00d6Q\u00a2\u00a4\u00ba:\u00de\u008c\u0005\u001c\u00c5\u00ae\u00d8^\u00c7Z8q-\n\u00d3\u00e5\u00e3cax\u001b\u00af\u00b1y\u009e\u0097\u00b1\u00c3W\u00953\u00ee\u00fd\u0093\u00ce\u00e3V\u00be\u00f5\u0091\u009et\u00e62v\u00df\u0005\u00c2\u009f\r\u00995\u00d8|\u009b\r\u00fd\u001co\u0002\u0083\u00e2>?\u00f9\u00be#0`\u00few\u0006a\u0094k\u0098>\u00db+\u00fa\u00cf\u009c4\u00ceNF\u001e\u00d7\u0003~'@\u0003\u0085\u001c6\u007f\u00c8\u00f7*\u009f\u0011\u00f5E-\u00e3s\u0013-\u0013\u00b5\u00d4\u00ce\u00faa\"\u0080f\u0092{\u00c4B\u00fd\u00fc\u00d8o\u00ad\u0014\u0010|g\u00fdj\u0002\u0098\u00ec6@E0\u009e\u00c3N\u008c\u0081\u00e1\u0095*\u008d\u00f7\u00c7TB\u0098K\u00ffr\u00af\u00f0_\u00ecxL\u00ef\u00e8c\u0004T\u00ec\u0093\u001f\u00a3\u00cc\u00e5X\u00e3k\u00aa:\u009d\u0090\u0087L\u00c8&\u00ecS&#\u000eh\u00bb\u001f\u0016\u00d5 \u00ebb\u0087M\u00cd\u00b1\u00bc;\u00de\u0006\u0001$\u0093~/;\u000f\u00cbC\u00c7s/sV6\u0006!\u00b9]L]\u00c4K\u00da\u00e2\u0019l\u00d5\u000b\u00b1\u0003\u0003\u000f\u00cb\u000e\u00cbzx\u00e9XO +\u0087\u0010%t\u0082\u008a\u00c1\u00a4|`4\u00d4k\u00ca\u00f2\u00b7]\u00f0\u000e@{\u00e4\f\u00df\u000b'\u00cdF\u00fe}\u00e1\u00a6\u00e0s\u00ab?\u00e58\u0000\u00d2\\\u00bbt\u00866~\u0081E\u0094\u00bc\u00a2!R\u00fa\u00bf\u00d7\u00b4\u007f*\u00e0\u0014\u0000'I\u00dbY\u00ff\u00dd*7\nP\u009dRy\u00db\u00a5\u00d9\u0016\u00b7\u00e2'\u001f\u0017\u0088 \t\u00df<D\u00ee\u00faN\u0087\u00eb\u00ab\u00cd\u00d5\u0019\u00f4\u00a6\u00bc\u00a9\u000b\u0082\u001e\u00c5\\5\u00aaq\u00fcwbC4\u009c48\u00fe\u00e2\u00b9\u0080\u00bb\u00b3\u0010\u008coi\u0094\u009c\u001e\u00bcoX\u0096\u00a2\u001a\u00e9L#\u00cf\u001c\u00ca\u009dw\u00e4\u0092\u00c5\"\u0097\u00e8!~\fz\u00d9\u0010\u00f2\u0003\u00f1\u00ec\u00cf\u00d4\u00f6\u00ef\u00e2\u00d3\u00a5\u0017\u00d4\u00a5\u00ad\u00f3\u00c1 H\u00d2\u001e\u0005\u00c2\u00cf\u00cd\\h\u009c\u0003\u0093\u0092\u00b1\u00d5gGf\u0088\u00fe\u00fd\u00b7\u00e1\u00a2T\u00d1l\u00dcj)\u000e\u009a@F\u00c2\u00cbA\u00ee\u008a\u0082S\u00e6E\u00efgR\u00107[\u00d1\u00a9\u009c\u00f2\u0011EH\u00b0\u00fal\u00cc\u0098\u0083\u0001|\u00ec\u00bb\u00d2\u0005n\u0004\u000f\u00e1\u008d\u009b\u0016,\u00ca\u00ec\u0091\u0097m(\u00c4~\u00f3I\u00ec\fb\u001f\u00c2\u0017'4Uav\u0018][\u00ec4\u00ab0\u00fd\u00e7\u00d8\u00caO\u00efx\u00f6\u00e1\u008eJv\u00a9\u0005\u00fbpH\u00d9\u0018A\u00d9\\\u008f\u001e\u00b5\u00fd\u00a2\u00e2:r\u00f8 $\u009a\u0017\u00e8\u00a2\u0096+|\u009c\u00f1\u0087\u0010\u0018\u0097\u00d6{\u00c8,<\u00de\u009a\u00c2K\u0086\u00b7)\r\u00ca(\u001fT\u000b|=l\u00c8\u00c7ALE\u00cc\u001f\u00c2e\u0018\u00f0Ajk\u008d]N\u008a9\u00b3a\u008a\u009b{5b\u00fdw\u00c9\u0007\u00eca\u00e8T L\"\u00c5\u00e0\u00985\u00d3h\u0015\u00c3\b\u00cbA\u000e@\u0083\u0084\u00df\u00c1!\u00ad\u00e3\u00c3q\u0016\u0000\u00b2\u00b4rZ\u00f1\u00ec\u0010a9\u00ce\u00e2\u00daV\u00e9;w_\u0018\u0016]`\u00c8\u00c3 \u0097\u0090sP\u00f8\u00cd\u0018\u00f6\u0092D\u00cc=\u0093\u00ec\u00b5\u001ck\u00bcj)\u00c2 \u00b2\u0006\u0092\u00b0:|\f:\u00c6j@m)\t\u001e\u00ac\u00e3\u00fbu\u0090.\u008bT\u00fbr\u00b3\u00fdWy7\u00c3\"\u0099+r@\u00cd\u0090;\u001d\u00112\u00dec\u00e7\u00f8\u00f9\u001e\u00ba %\u00dd\u00c1pf8\u009a\u0011m\u00cd\u00d3]\u0091\u00f9#-\u00a3)#\u0014WP\u00f8\u0085k \b\u00ad\u00c9\u00a3^9y\u00ae\u00c2\u0099$\u00ac\u0002\u00fdV\u00bc'\u008b\u00b0\u00e0\u00ac\u00c6v\u00f8\u0098\u00a3\u00a6\u00f4\u00ff\u009a\u00d9\r([1Xg\u00acAR\u00ef{\u00f5\u00a0\u000b\u00f8\u00a0\u009f\u00bd{\u001a\u00e6r7\u00f1\u00f2\u0013\u00e7\u0017&\u0091yOPM\u009f\u00e1\u00e4z\u00f0>\u00c1\u008c@`/1\u0083\u00fbK\u00b4\u00f1\u00adPv\u00d7\u00ea\u00fc:6\u00a0\u00d7M7\u00d8\u00cc\u00c6\u009a\u00deb\u0091\u001e-\u00b7H\u0018\u00e1\u00af\u0003/\u008ah/\u0014\u00f1@\u0000BZ\u0096\u00dd\u0081\u00a9\u009b\u00f6;\u00c2\u000f\u001e\u00c4z7\u00ae\u00ae\u00df\u00102oPm\u00a6t\u00e6\n\u001a\u0090\u0087|\u00ff\u00e0\u00a6\u00d57\b\u0005\u00e9K\u00d4\u0015\u00d0\u00c4M\u00a4\u00ff\u00bd\u00a4\u00f0\u00aed\u009d~r\u00b1(P\u00b3,\u00e3\u009f\u00d6\u00b3'w;\u0091\u00c0*\u009d\\\u009ae\u00ac\u0084\u0010E\u0081\u00e4\u008c\u00f2\u00853\"g\\\"s7\\\u0080\u009d\u0081\u0007r\u00feDi\u00d3\u009a1 f\u008eQ*\u008b\u00f2\u00b6\u0090vJr\u00d8\u000b\u008f\u0016\u00aa\u0019K%9\u00e7\u00dd\u00d7m\tT\u0003\u0082\u0005\u008f\u00d01 *4b\u00a2e_\nBN<\u00b2\n\u0083\u00b4\u008e\u00fd0\u00bcs]x\u00cc\u008b\u00a5\u00944\u00d0\u00d7\u001e\u009f\u0096\u00bdP\u00b4\\\u0089\f\u0010t/\u00d2\u00cc\u00d4\u00a6\u00d5\u00b7\u00b4/\u0083\u00f3p\u0098T\u00a0\u0005&\u000eH=1\u00fd\u00fdF\u00e8\u0088\u0093\u00beP\u00b6\u0018\u00fc{l/\u009a\u00fc\u00e4J\u0080i\u0019Y\u00f4Fq\u00f5\u00e7qP\u008cZAa{\u00a0\b\u0092\u007f0\u00b6\u00b4O\u0018),\u00d5,\u00d7\u008b\u008f\u00edT\u001a\u00181M\u0007\u00156\u00b0o\u00c0\u0088\u00c4te\u00ad\u008a\u00e1\u00a8\u00ecx\u0000\u00deL\u0096(\u00d5PG\u00d9\u00f9\u00df x,\u0000\u00d3\u00cf\u00ea\u00a5\"(`w\u00f2E;\u00a2\u00acuY\u00d0\u001c\u00f3\u00d8\u0007\u0010\u00b8D\u0002-r\u00dd\u00b8u3bzNnP\u008c\u00ad\u00b7X\u00b2\u0093:nr\u0086Q\u009d\u00da(|Z\u0007\u00afK\u0010Z\u00b1\u0005\u00ff\u00f8\u00a4\u0003v,\u0099\u00e7\u001e\u00cd\u00fc\u00bfJ\u0083\u0010\u00d6h\u00eb\u0099\u001a[\u00c5\\\u00f0\u00c7E\u001d\u0019\u00dbQH@HG\u00e0\u0019\u00a7'*\u0003\u00cap\u008c\"\u001f\f\u0099\u00df\u00d1f\u000b\u0011\u001b\u00c0\u00ed\u00e4*u9(,\u00cb\u00cd@\u00f4\u0082\u00f5\u009a\u00f0>\u00b4\u00a5\u00a5\u00f5u:F\u0080\u00ea\u00c4\u00ecq\u009a\u00a3w\u0091\u00f0\u00cc\u00b2\u0011gk(]\u00b2\u0001\u00101\u0094\u00ff\u0013\u00aa\u0093\u00f0\u00b2d'\u00e8\u0005\u009d\u00c5H\u0005\u0010\u0001\u009f0e)u\u00e2\u0097\u00e8\u00a7\u00a8\u00d0\u00d91\u00f52\u0010Pd\u0090n\u00f9v\u0090\u0090\u00b0\u0085\u00c6\u000b\u00b5w\t\u009b(b\u0013\u0014es}\u0012Em\u00f7L\u00b3\u00e7z\u00f0~V\u00b9\u00a2\u0013$\u00e9\u00a3\u0094T\u00c0q4\u00f5\u00ac\u0099\u0013\u00b0\u00ca\u000e\u00bb\u009d\u001b\u00e1bp\u00ac\u0083\u00aa*\u00d1u\u001b\u00f8j\u0019\u00ad\u009f`s1\u00e6f`\u009d4\u00ba{b\n4\u00e8)ia'*1\u001d!\u00b1\u0006\u00ab\u0091O\u0091\u00808\u00c4N\u00b7]\u00d4\u0092\u00f6Ig\u0094S\u0011\u00c9`\u00c1\u00d1\u00a3\u00d9:\u00ad\u00e3Y\u008d\u00f4\u0012\u0018\u00f3\u0004\u00cd\u0011\u00dc|\u00e2\u00d4\u0010\u001f\u00b5\u00d46\u00f5\u00f3\u00e2\u00f3\u009e\u0013\u008f1<9`\u00d5\u00829\u00c8\u0083\u00e1\u0094\u00fa\u008e'\u00f2\u00af\u00ce\u00cd\u00de\u00d2:7^\u00d6(\u0098\b\u00f2\u00cdO\u00c51\u0096\u00f9oe\u00fa`\u00ad\u00d3\u00b8\u0015\u0088F\u001c(\u0004\u00c1\u0018\u00bfm\u00d2\u00b7//\u0017\u00eb\r\u00dbh\u00c0\u00e8\u0089\u00ae\f ::\u0082\u0006@Z\u0087/_^\u008a-\u00d9\u0019\u00c1\u0092\f\u0088\u00a47(\u00ee;\u00c2\u0087P\u00e1\u0099\u00aaD\u0093;`\u001f\u00da\u00a9\u00e8\u001a\rJ\u00efI}\u0096\u00cf\u00a2<\u00be|\u008eW\u00dbJ\u00b5\u0010\u00bd\u00f2\u0016\u009a\u00f4\u00ab\u00c2A\u0016@rF\u00df\u001c\u00c9_t\n\u0012\u00d3\u00f1\u0088\u001f\u00ac\u008d/\u0010t\u00e8X\u00e8\u0089UW+\u008cU\u001e\u00f1\u00db6D|6\u00b7@\u00c9\u0089\u00dd\u00fe\u00f8D\u0098\u00f1M\u00af\u00e1>\u00cc9\u00ad(\u00b2w\u00a3H\u00fb\u00c0\u00af'\u0001y\u0080\u00f0H&\u00f2\u00c0\u00f2\u0086\u0001\u00fd\u00bf\u00e7\u0099\u0099\u00f4\u00c0POX\u0005\u009f\u00922\t\u00dc\u00e6\u00c9\u00ac\u00aa@\u00d1Q\u00fbD\u001dvoR\u00887\u00c0\u00eb&s\u0094\u00b3N/\u0014K\u009ac\u00c6\u00c7O\u0095=\u00b4*!\u0080\u00f9\u00dfn\u0083\u0002\u00f5\u0087\u00a3\u00a9^\u0092r}\u00938M)7\u00a4w%\u00c4\u00a6\u00e9\u0083\u0017\u0016\u00c7lK\u00d5\u0083d.E\u0085\u00df\u00ab\u0018g.\u00f0\u00cf\u0080\u00a6\u00be\u00d2\u00a5\u00ec\u00858\u00f2\u0081d\u00a9\u0006\u00a0*QU\u00f5H\u00ca\u0004\u0082A:\u0096\u00ec\u00bdS\u0018\u00a1\u00a7\u00e4\u00e6\u00111\u00bf\u00e77\u009d\u00b6\u00b9`\u0000%\u0081\u00127[=L%\u00e1}`\u00cd\u00e3\t(\u00a0Y\u00e6\u0096\u00a8\u00e4+?7(\u00f3\u00d4\u00c3\u00a5n\u00f3\u00db\u009b\u00a7x\u00af\u00ce[\u00f1\u00df\u00db\u000fG\u00b3\u008b\u008fQ\u00ac\u0095\u00e1O\u008aH\t\u0086\u00c8q\u00aa6\u009e/\u00fb[\u00f7\u0098\u00ff\u0015\u00fa\u0093\u00d4\u0094\u0091@\u00fa\u0089#&\u00b3)\u00e8=\u00db\u00dd\u0096\u0085\u0001\u00eb\u00cf:\u0019\u00e3\u00ff+H\u0096\u0084\u00bd\u00e3\u00dd<\u0095\u0001nb\u00ef\u00f3\u00d5".length();
                            var19_7 = 24;
                            var18_8 = -1;
lbl24:
                            // 2 sources

                            while (true) {
                                v3 = ++var18_8;
                                v4 = var20_5.substring(v3, v3 + var19_7);
                                v5 = -1;
                                break block20;
                                break;
                            }
lbl29:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = GameProfileUtil.calcString_179(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                var20_5 = "\u009am\u00f3\u00ac\u00f9\u0004M\u0010q\u00eb\u007f8\u001b\u009a\u00c8\u00cf1.\u009c\u00c6\u00a4\u009dh\u00db\u001b\u0002\u00b1\u00db\u00d1\u00d9+4\u0099d>\u00e7\u00b6\u00f8;c\u00f7\u00ca\u00fa\u00d1A\u00fe\u001cc\u00b0\u00dfE\u00c8\u00fb\u00d4\u00e2\u001d4]\f\u00d1\u00f6\u00eb\u001d\u00b2``{r\u00e8(\u00e1\u0080p\u00f6\u0014&j\u00eer\u00f9Jz\u00c5Hu\u00af\u00e3zy\u00cc\u00c7\u00c2\u008e%\u000f8E\u00b8\u00f2\u00169\u0087\u0082\u00ae\u00d1\u00e4\u00fb\u00d3\u00e7\u0082\u00ab\u000f&\u001f\u00e1\u00aa\u00fc\u00a0\n0qY1\u0090\u00c9-\u00fc\u0099\u00e5\u00fb`\u00ddp;\u00ad\u00e8\u00b3\u00f5\u0095E\u00c5&\u001fB.\u0082\u00c3\u00f0\u00ce\u00cb\u00e0\u0080\u000f5\u0007\u00f4\u00b7\u00b0\u00a3\u0085\u0010bS\u0017\u000eB2\u00ba\u008e\u0091\u00c3\u008co[\u0005\u0010r:\u0004\u00eeM\u00ebA\u0015<";
                                var22_6 = "\u009am\u00f3\u00ac\u00f9\u0004M\u0010q\u00eb\u007f8\u001b\u009a\u00c8\u00cf1.\u009c\u00c6\u00a4\u009dh\u00db\u001b\u0002\u00b1\u00db\u00d1\u00d9+4\u0099d>\u00e7\u00b6\u00f8;c\u00f7\u00ca\u00fa\u00d1A\u00fe\u001cc\u00b0\u00dfE\u00c8\u00fb\u00d4\u00e2\u001d4]\f\u00d1\u00f6\u00eb\u001d\u00b2``{r\u00e8(\u00e1\u0080p\u00f6\u0014&j\u00eer\u00f9Jz\u00c5Hu\u00af\u00e3zy\u00cc\u00c7\u00c2\u008e%\u000f8E\u00b8\u00f2\u00169\u0087\u0082\u00ae\u00d1\u00e4\u00fb\u00d3\u00e7\u0082\u00ab\u000f&\u001f\u00e1\u00aa\u00fc\u00a0\n0qY1\u0090\u00c9-\u00fc\u0099\u00e5\u00fb`\u00ddp;\u00ad\u00e8\u00b3\u00f5\u0095E\u00c5&\u001fB.\u0082\u00c3\u00f0\u00ce\u00cb\u00e0\u0080\u000f5\u0007\u00f4\u00b7\u00b0\u00a3\u0085\u0010bS\u0017\u000eB2\u00ba\u008e\u0091\u00c3\u008co[\u0005\u0010r:\u0004\u00eeM\u00ebA\u0015<".length();
                                var19_7 = 72;
                                var18_8 = -1;
lbl38:
                                // 2 sources

                                while (true) {
                                    v6 = ++var18_8;
                                    v4 = var20_5.substring(v6, v6 + var19_7);
                                    v5 = 0;
                                    break block20;
                                    break;
                                }
                                break;
                            }
lbl43:
                            // 1 sources

                            while (true) {
                                var23_3[var21_4++] = GameProfileUtil.calcString_179(var24_9).intern();
                                if ((var18_8 += var19_7) < var22_6) {
                                    var19_7 = var20_5.charAt(var18_8);
                                    ** continue;
                                }
                                break block21;
                                break;
                            }
                        }
                        var24_9 = var16_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                    GameProfileUtil.listOfString = var23_3;
                    GameProfileUtil.listOfString_1 = new String[52];
                    624218544224576592L ^ var25;
                    GameProfileUtil.CONST_730 = "29868cb5-1806-403e-b176-d3dcd76f3abb";
                    var11_10 = Cipher.getInstance("DES/CBC/NoPadding");
                    v7 = SecretKeyFactory.getInstance("DES");
                    v8 = new byte[8];
                    v9 = v8;
                    v8[0] = (byte)(var25 >>> 56);
                    for (var12_11 = 1; var12_11 < 8; ++var12_11) {
                        v9 = v9;
                        v9[var12_11] = (byte)(var25 << var12_11 * 8 >>> 56);
                    }
                    break block24;
lbl73:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var13_12 = -305235519655835383L;
                var15_13 = var11_10.doFinal(new byte[]{(byte)(var13_12 >>> 56), (byte)(var13_12 >>> 48), (byte)(var13_12 >>> 40), (byte)(var13_12 >>> 32), (byte)(var13_12 >>> 24), (byte)(var13_12 >>> 16), (byte)(var13_12 >>> 8), (byte)var13_12});
                ** while (true)
                GameProfileUtil.longValue_1 = ((long)var15_13[0] & 255L) << 56 | ((long)var15_13[1] & 255L) << 48 | ((long)var15_13[2] & 255L) << 40 | ((long)var15_13[3] & 255L) << 32 | ((long)var15_13[4] & 255L) << 24 | ((long)var15_13[5] & 255L) << 16 | ((long)var15_13[6] & 255L) << 8 | (long)var15_13[7] & 255L;
                GameProfileUtil.map_1 = new HashMap<K, V>(13);
                var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
                v10 = SecretKeyFactory.getInstance("DES");
                v11 = new byte[8];
                v12 = v11;
                v11[0] = (byte)(var25 >>> 56);
                for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                    v12 = v12;
                    v12[var1_15] = (byte)(var25 << var1_15 * 8 >>> 56);
                }
                var0_14.init(2, (Key)v10.generateSecret(new DESKeySpec(v12)), new IvParameterSpec(new byte[8]));
                var6_16 = new long[7];
                var3_17 = 0;
                var4_18 = "tB\u00f6\u008d\u00b6\u00baG\\7H\u0018:\u009e\u00e2\u00a6\u001d%L\u00ae\u00e14y\u00fc\u00e4)%\u0090\u00a9'\u00d2\u0087tp\u00bd\u00b5\u00e2\u001e\u00f2\u00a1=";
                var5_19 = "tB\u00f6\u008d\u00b6\u00baG\\7H\u0018:\u009e\u00e2\u00a6\u001d%L\u00ae\u00e14y\u00fc\u00e4)%\u0090\u00a9'\u00d2\u0087tp\u00bd\u00b5\u00e2\u001e\u00f2\u00a1=".length();
                var2_20 = 0;
                while (true) {
                    var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                    v13 = var6_16;
                    v14 = var3_17++;
                    v15 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[2] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                    v16 = -1;
                    break block22;
                    break;
                }
lbl107:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_20 < var5_19) ** continue;
                    var4_18 = "\u00bc.\u00f8\u00cb\u00cd\u00b2\t8\u007f\u0089\u0087\u00f9ScQ]";
                    var5_19 = "\u00bc.\u00f8\u00cb\u00cd\u00b2\t8\u007f\u0089\u0087\u00f9ScQ]".length();
                    var2_20 = 0;
                    while (true) {
                        var7_21 = var4_18.substring(var2_20, var2_20 += 8).getBytes("ISO-8859-1");
                        v13 = var6_16;
                        v14 = var3_17++;
                        v15 = ((long)var7_21[0] & 255L) << 56 | ((long)var7_21[1] & 255L) << 48 | ((long)var7_21[2] & 255L) << 40 | ((long)var7_21[3] & 255L) << 32 | ((long)var7_21[4] & 255L) << 24 | ((long)var7_21[5] & 255L) << 16 | ((long)var7_21[6] & 255L) << 8 | (long)var7_21[7] & 255L;
                        v16 = 0;
                        break block22;
                        break;
                    }
                    break;
                }
lbl120:
                // 1 sources

                while (true) {
                    v13[v14] = v17;
                    if (var2_20 < var5_19) ** continue;
                    break block23;
                    break;
                }
            }
            var8_22 = v15;
            var10_23 = var0_14.doFinal(new byte[]{(byte)(var8_22 >>> 56), (byte)(var8_22 >>> 48), (byte)(var8_22 >>> 40), (byte)(var8_22 >>> 32), (byte)(var8_22 >>> 24), (byte)(var8_22 >>> 16), (byte)(var8_22 >>> 8), (byte)var8_22});
            v17 = ((long)var10_23[0] & 255L) << 56 | ((long)var10_23[1] & 255L) << 48 | ((long)var10_23[2] & 255L) << 40 | ((long)var10_23[3] & 255L) << 32 | ((long)var10_23[4] & 255L) << 24 | ((long)var10_23[5] & 255L) << 16 | ((long)var10_23[6] & 255L) << 8 | (long)var10_23[7] & 255L;
            switch (v16) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl133:
                // 1 sources

                ** continue;
            }
        }
        GameProfileUtil.listOfLong = var6_16;
        GameProfileUtil.listOfLong_1 = new Long[7];
        3693028456340126781L ^ var25;
        GameProfileUtil.CONST_731 = URI.create("https://login.microsoftonline.com/consumers/oauth2/v2.0/devicecode");
        5409706036883772532L ^ var25;
        GameProfileUtil.CONST_735 = URI.create("https://login.microsoftonline.com/consumers/oauth2/v2.0/token");
        8521785167301228862L ^ var25;
        GameProfileUtil.CONST_726 = URI.create("https://login.live.com/oauth20_token.srf");
        7800283870831249550L ^ var25;
        GameProfileUtil.CONST_725 = URI.create("https://user.auth.xboxlive.com/user/authenticate");
        8761916913758004859L ^ var25;
        GameProfileUtil.CONST_733 = URI.create("https://xsts.auth.xboxlive.com/xsts/authorize");
        920056298701814896L ^ var25;
        GameProfileUtil.CONST_724 = URI.create("https://api.minecraftservices.com/authentication/login_with_xbox");
        1576544411597630244L ^ var25;
        GameProfileUtil.CONST_729 = URI.create("https://api.minecraftservices.com/minecraft/profile");
        1517872250648040616L ^ var25;
        GameProfileUtil.CONST_734 = URI.create("https://api.minecraftservices.com/entitlements/mcstore");
        GameProfileUtil.listOfString[15] = "\u00c6\u00f7ae\u008f\u00a8\u0080hL\u0088\u00a1\u00a6\u00bc\u00f7\u00ac\u00c7";
        GameProfileUtil.listOfString[17] = "\u00ff&.\u009f\r\u0089\u0082\u00d1R\u00e3ajM\u00a6\u00f8\u00fb";
        GameProfileUtil.listOfString[24] = "rbG\u00aa\n\u009c\u00cdN";
        GameProfileUtil.listOfString[34] = "3TO%\u00f1\u00dc!\u009c5\u00feS\u0094\nF3x";
        GameProfileUtil.listOfString[36] = "\u00d6@p\u00eaB\u00e2Y\u00d9";
        GameProfileUtil.listOfString[38] = "37]\u00fb)\u0081\u00e6e";
        GameProfileUtil.listOfString[39] = "j\u00fdL3\u00a4\u009e\u009eG";
        GameProfileUtil.listOfString_2[3] = "java/lang/Void";
        GameProfileUtil.listOfString_2[8] = "java/lang/Boolean";
        GameProfileUtil.listOfString_2[28] = "java/lang/Long";
        GameProfileUtil.listOfString_2[37] = "java/lang/Integer";
    }

    public Util11 getUtil11() {
        long l = longValue ^ 0x161C344E8B80L;
        boolean bl = GameProfileUtil.isEnabled_407();
        GameProfileUtil gameProfileUtil = this;
        long cfr_ignored_0 = 0x7F6D8C38BF6B42F3L ^ l;
        long cfr_ignored_1 = 0x25B91DD75C806C2DL ^ l;
        long cfr_ignored_2 = 0x31000DBD23BA356BL ^ l;
        long cfr_ignored_3 = 0x26ED655D1D11E4B5L ^ l;
        WebUtils$FormBuilder webUtils$FormBuilder = WebUtils$FormBuilder.create().add("client_id", "29868cb5-1806-403e-b176-d3dcd76f3abb").add("scope", "XboxLive.signin offline_access");
        URI uRI = CONST_731;
        Class<Util11> clazz = Util11.class;
        HttpResponse.BodyHandler<Util11> bodyHandler = WebUtils.ofJson(clazz);
        HttpRequest httpRequest = WebUtils.newFormPostRequest(uRI, webUtils$FormBuilder).build();
        Object object = this = WebUtils.sendRequest(httpRequest, bodyHandler);
        if (bl) {
            if (object.statusCode() != (int)longValue_1) {
                long cfr_ignored_4 = 0x743CBCDFB566117BL ^ l;
                throw new Exception("Unexpected response from " + String.valueOf(CONST_731));
            }
            object = this.body();
        }
        return (Util11)object;
    }

    public Util calcUtil_1(String object) {
        long l;
        block8: {
            block7: {
                String string;
                block6: {
                    l = longValue ^ 0x5A1A64BE1859L;
                    boolean bl = GameProfileUtil.isEnabled_407();
                    GameProfileUtil gameProfileUtil = object2;
                    Object object2 = object;
                    object = gameProfileUtil;
                    long cfr_ignored_0 = 0x3F8AFD274CEBD1E5L ^ l;
                    long cfr_ignored_1 = 0x25B951D10C70FFF4L ^ l;
                    long cfr_ignored_2 = 0x483ADFE52673F41CL ^ l;
                    long cfr_ignored_3 = 0x3DE26AAEB4AA24F7L ^ l;
                    long cfr_ignored_4 = 0x169EE91D34FDA5FAL ^ l;
                    WebUtils$FormBuilder webUtils$FormBuilder = WebUtils$FormBuilder.create().add("client_id", "29868cb5-1806-403e-b176-d3dcd76f3abb").add("grant_type", "urn:ietf:params:oauth:grant-type:device_code").add("device_code", (String)object2);
                    URI uRI = CONST_735;
                    Class<Util10> clazz = Util10.class;
                    HttpResponse.BodyHandler<Util10> bodyHandler = WebUtils.ofJson(clazz);
                    HttpRequest httpRequest = WebUtils.newFormPostRequest(uRI, webUtils$FormBuilder).build();
                    Object object3 = object2 = WebUtils.sendRequest(httpRequest, bodyHandler).body();
                    if (bl) {
                        if (((StringBufferUtil3)object3).isEnabled_731()) {
                            long cfr_ignored_5 = 0x5767EAC0E4393049L ^ l;
                            if (((StringBufferUtil3)object2).string.equalsIgnoreCase("authorization_pending")) {
                                return null;
                            }
                            long cfr_ignored_6 = 0x6BB7CA0550CEEEEBL ^ l;
                            Object[] objectArray = new Object[2];
                            objectArray[3 & 4] = ((StringBufferUtil3)object2).string;
                            objectArray[3 >> 1] = ((StringBufferUtil3)object2).string_1;
                            throw new AuthenticationException(String.format("Error %s: %s", objectArray));
                        }
                        object3 = object2;
                    }
                    string = ((Util10)object3).string;
                    if (!bl) break block6;
                    if (string == null) break block7;
                    string = ((Util10)object2).string_1;
                }
                if (string != null) break block8;
            }
            long cfr_ignored_7 = 0xFD812F95A27E83BL ^ l;
            throw new AuthenticationException("Unexpected response error.");
        }
        long cfr_ignored_8 = 0x66768AD9A0EEA25DL ^ l;
        return super.calcUtil_2("d=" + ((Util10)object2).string, ((Util10)object2).string_1);
    }

    private Util calcUtil_2(String object, String string) {
        block21: {
            long l;
            block20: {
                Object object2;
                block19: {
                    Object object3;
                    boolean bl;
                    block13: {
                        block14: {
                            long l2;
                            block17: {
                                block18: {
                                    block16: {
                                        block15: {
                                            l = longValue ^ 0x23942A83E3E1L;
                                            GameProfileUtil gameProfileUtil = object4;
                                            String string2 = WebUtils.GSON.toJson((Object)new VersionUtil2((String)object));
                                            URI uRI = CONST_725;
                                            long cfr_ignored_6 = 0x2477571A3F21FE3FL ^ l;
                                            long cfr_ignored_7 = 0x799378438AB4A23CL ^ l;
                                            Class<CipherUtil2> clazz = CipherUtil2.class;
                                            HttpResponse.BodyHandler<CipherUtil2> bodyHandler = WebUtils.ofJson(clazz);
                                            HttpRequest httpRequest = WebUtils.newJsonPostRequest(uRI, string2).header("Accept", "application/json").build();
                                            object = WebUtils.sendRequest(httpRequest, bodyHandler).body();
                                            bl = GameProfileUtil.isEnabled_407();
                                            String string3 = WebUtils.GSON.toJson((Object)new CipherUtil30(((CipherUtil2)object).string));
                                            URI uRI2 = CONST_733;
                                            long cfr_ignored_8 = 0x372617B4B18BEE35L ^ l;
                                            long cfr_ignored_9 = 0x11FA81854509C93FL ^ l;
                                            Class<CipherUtil2> clazz2 = CipherUtil2.class;
                                            HttpResponse.BodyHandler<CipherUtil2> bodyHandler2 = WebUtils.ofJson(clazz2);
                                            HttpRequest httpRequest2 = WebUtils.newJsonPostRequest(uRI2, string3).header("Accept", "application/json").build();
                                            object3 = object4 = WebUtils.sendRequest(httpRequest2, bodyHandler2).body();
                                            if (!bl) break block13;
                                            long cfr_ignored_10 = 0x620930F0852EF1C9L ^ l;
                                            if (((CipherUtil2)object3).longValue == -1L) break block14;
                                            long cfr_ignored_11 = 0x19B63E0A736179ABL ^ l;
                                            long l3 = ((CipherUtil2)object4).longValue - 2148916227L;
                                            l2 = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                                            if (bl) {
                                                if (l2 == false) {
                                                    long cfr_ignored_12 = 0x5F89DE2D5049EDE6L ^ l;
                                                    throw new AuthenticationException("The account is banned from Xbox.");
                                                }
                                                long cfr_ignored_13 = 0x1FB79105492D887FL ^ l;
                                                long l4 = ((CipherUtil2)object4).longValue - 2148916233L;
                                                l2 = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
                                            }
                                            if (bl) {
                                                if (l2 == false) {
                                                    long cfr_ignored_14 = 0x5A39BDD3CDF266D9L ^ l;
                                                    throw new AuthenticationException("No Xbox account found, please login through minecraft.net to create one.");
                                                }
                                                long cfr_ignored_15 = 0x53277702D8D7849AL ^ l;
                                                long l5 = ((CipherUtil2)object4).longValue - 2148916235L;
                                                l2 = l5 == 0L ? 0 : (l5 < 0L ? -1 : 1);
                                            }
                                            if (bl) {
                                                if (l2 == false) {
                                                    long cfr_ignored_16 = 0x361FE46D9BD9CB24L ^ l;
                                                    throw new AuthenticationException("The account is from a country where Xbox Live is not available.");
                                                }
                                                long cfr_ignored_17 = 0x3B67894D11DD755FL ^ l;
                                                long l6 = ((CipherUtil2)object4).longValue - 2148916236L;
                                                l2 = l6 == 0L ? 0 : (l6 < 0L ? -1 : 1);
                                            }
                                            if (!bl) break block15;
                                            if (l2 == false) break block16;
                                            long cfr_ignored_18 = 0x5BF1F59869F37630L ^ l;
                                            long l7 = ((CipherUtil2)object4).longValue - 2148916237L;
                                            l2 = l7 == 0L ? 0 : (l7 < 0L ? -1 : 1);
                                        }
                                        if (!bl) break block17;
                                        if (l2 != false) break block18;
                                    }
                                    long cfr_ignored_19 = 0x26E06F7DC56DA598L ^ l;
                                    throw new AuthenticationException("The account needs adult verification.");
                                }
                                long cfr_ignored_20 = 0x2379C77BD32DC2D5L ^ l;
                                long l8 = ((CipherUtil2)object4).longValue - 2148916238L;
                                l2 = l8 == 0L ? 0 : (l8 < 0L ? -1 : 1);
                            }
                            if (l2 == false) {
                                long cfr_ignored_21 = 0x1A750C61A6919B4BL ^ l;
                                throw new AuthenticationException("The account is a child (under 18) and cannot proceed unless the account is added to a Family by an adult.");
                            }
                            long cfr_ignored_22 = 0x5B74D77C1BDF5FFDL ^ l;
                            throw new AuthenticationException("XSTS Error: " + ((CipherUtil2)object4).longValue);
                        }
                        String string4 = WebUtils.GSON.toJson((Object)new CipherUtil18(((CipherUtil2)object).util8.listOfUtil6[3 ^ 3].string, ((CipherUtil2)object4).string));
                        URI uRI = CONST_724;
                        long cfr_ignored_23 = 0x7DDEC01649CB921AL ^ l;
                        long cfr_ignored_24 = 0x10F71EADF9E76AB8L ^ l;
                        Class<Util> clazz = Util.class;
                        HttpResponse.BodyHandler<Util> bodyHandler = WebUtils.ofJson(clazz);
                        HttpRequest httpRequest = WebUtils.newJsonPostRequest(uRI, string4).header("Accept", "application/json").build();
                        object3 = WebUtils.sendRequest(httpRequest, bodyHandler).body();
                    }
                    object = (Util)object3;
                    URI uRI = CONST_734;
                    long cfr_ignored_25 = 0x21AFAC9F4C431471L ^ l;
                    long cfr_ignored_26 = 0xC4D387F1E1259C9L ^ l;
                    Class<JsonObject> clazz = JsonObject.class;
                    HttpResponse.BodyHandler<JsonObject> bodyHandler = WebUtils.ofJson(clazz);
                    HttpRequest httpRequest = WebUtils.newRequestBuilder(uRI).header("Authorization", "Bearer " + ((Util)object).string_1).build();
                    long cfr_ignored_27 = 0x72225CA80D600587L ^ l;
                    Object object4 = WebUtils.sendRequest(httpRequest, bodyHandler).body().getAsJsonArray("items");
                    object2 = object4;
                    if (!bl) break block19;
                    if (object2 == null) break block20;
                    object2 = object4;
                }
                if (!object2.isEmpty()) break block21;
            }
            long cfr_ignored_28 = 0x79E009E47C6C12D2L ^ l;
            throw new AuthenticationException("The account does not own Minecraft!");
        }
        ((Util)object).string = string;
        return object;
    }

    public void setString_2(String object) {
        long l = longValue ^ 0x627B598C2415L;
        GameProfileUtil gameProfileUtil = object2;
        Object object2 = object;
        object = gameProfileUtil;
        ((GameProfileUtil)object).string = object2;
    }

    public GameProfile getGameProfile() {
        long l = longValue ^ 0x63AD18A68FCAL;
        return this.gameProfile;
    }

    public static void setBool_15(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_407() {
        return boolValue;
    }

    public static boolean isEnabled_408() {
        boolean bl = GameProfileUtil.isEnabled_407();
        return !bl;
    }

    private static Throwable calcThrowable_8(Throwable throwable) {
        return throwable;
    }

    private static String calcString_179(byte[] byArray) {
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

    private static String calcString_180(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x43BF;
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
            GameProfileUtil.listOfString_1[n2] = GameProfileUtil.calcString_179(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_323(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = GameProfileUtil.calcString_180(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_341(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static long calcLong_8(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3D8B;
        if (listOfLong_1[n2] == null) {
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
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            GameProfileUtil.listOfLong_1[n2] = l4;
        }
        return listOfLong_1[n2];
    }

    private static long calcLong_9(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = GameProfileUtil.calcLong_8(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_342(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_302(long l, long l2) {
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
            case 0 -> 63;
            case 1 -> 58;
            case 2 -> 32;
            case 3 -> 47;
            case 4 -> 31;
            case 5 -> 60;
            case 6 -> 35;
            case 7 -> 6;
            case 8 -> 20;
            case 9 -> 8;
            case 10 -> 26;
            case 11 -> 0;
            case 12 -> 39;
            case 13 -> 3;
            case 14 -> 49;
            case 15 -> 48;
            case 16 -> 11;
            case 17 -> 59;
            case 18 -> 22;
            case 19 -> 52;
            case 20 -> 2;
            case 21 -> 54;
            case 22 -> 41;
            case 23 -> 44;
            case 24 -> 55;
            case 25 -> 13;
            case 26 -> 17;
            case 27 -> 33;
            case 28 -> 24;
            case 29 -> 7;
            case 30 -> 37;
            case 31 -> 15;
            case 32 -> 50;
            case 33 -> 12;
            case 34 -> 45;
            case 35 -> 16;
            case 36 -> 43;
            case 37 -> 14;
            case 38 -> 27;
            case 39 -> 30;
            case 40 -> 10;
            case 41 -> 53;
            case 42 -> 18;
            case 43 -> 56;
            case 44 -> 21;
            case 45 -> 34;
            case 46 -> 1;
            case 47 -> 42;
            case 48 -> 5;
            case 49 -> 29;
            case 50 -> 9;
            case 51 -> 4;
            case 52 -> 62;
            case 53 -> 38;
            case 54 -> 61;
            case 55 -> 28;
            case 56 -> 23;
            case 57 -> 25;
            case 58 -> 51;
            case 59 -> 46;
            case 60 -> 57;
            case 61 -> 40;
            case 62 -> 19;
            default -> 36;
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
        GameProfileUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_278() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0010\u0019\u0000\u000e\n\u001a\f\u0003\u0002R\u0010\u000e\u001c\u0000IC\u0017\u001d\u001aE\u000bO\u001f\b\u0016\u0005\u0000\u000e1#\u0010\f";
        objectArray[1] = "\"\u001d;D\nW)\u0012*\u000bwO:\u0015#B";
        objectArray[2] = "|\u001a\u0018\u0013\u0017\u001c\t:\u0013\u001c\u0006Sh4\u0018\u0017\u0002\t\u001c";
        objectArray[3] = Void.TYPE;
        GameProfileUtil.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "\u001f;\u0013O\\i\u0003!\u0011\u0013F}\u0013\"Z\u0002Bu\u0015'\u0000OGq\u0000%Z\n";
        objectArray[5] = "9\u001b*\u0017\u0019\b%\u0001(K\u0003\u001c5\u0002cZ\u0007\u00143\u00079\u0017\u0002\u0010&\u0005cK\u000e\u00132\f?\u0017\u054a";
        objectArray[6] = "~Bj\u0012McbXhNWwr[#_S\u007ft^y\u0012\u0460";
        objectArray[7] = "*\b8`\u0016Y6\u0012:<\fM&\u0011q-\u000b^ T3!\u0003K,\u00148`(C\"\u001d:<";
        objectArray[8] = Boolean.TYPE;
        GameProfileUtil.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "t\u001b\u0011I#=h\u0001\u0013\u00159)x\u0002X\u0004=!~\u0007\u0002I8%k\u0005X1";
        objectArray[10] = "\u0002|\u000e;W=\ts\u001ft-9\u001ar\u000f;\u001b=\r";
        objectArray[11] = "s\u000e<Yg=o\u0014>\u0005})\u007f\u0017u\u0014y!y\u0012/Y|%l\u0010u\u010b";
        objectArray[12] = "\u0013M>p\u0018\u001b\u001aC=9[\u0015\u0005V;2\u001c\u0016^G+=\u0010\u0004\u0004K<0\u0006Z1W'6\u0010\u001a\u0004K0?\u0001\u001d\u001fL\u0016&\u0016\u0011\u0000V:1\u001b";
        objectArray[13] = "4uv9T\"(oteN68l?tJ>>ie9O:+k?\u01de";
        objectArray[14] = "1\u0003zsd\u0006-\u0019x/~\u0012=\u001a3>z\u001a;\u001fis\u007f\u001e.\u001d3,";
        objectArray[15] = "@Ku\f\u001aG\\QwP\u0000SLR<A\u0004[JWf\f\u0001__U<\u01f8";
        objectArray[16] = "u\n\u0001\fhai\u0010\u0003Pruy\u0013HAv}\u007f\u0016\u0012\f{dsV\u0013VsxiV1GxAn\u0011\nQ";
        objectArray[17] = "{\u0015+wr\fw\u001d*<;\u0004k\u0015(wR\u0010w\u0014";
        objectArray[18] = "W\u001b\u0010Jp\nX\u000eH~\f-";
        objectArray[19] = "\u0014\u0016FZ\u000e\u001c\u001f\u0019W\u0015c\u001c\u001f\u0004C";
        objectArray[20] = "\u000e\u001dUGx\u001b\u0001\b\rN\"\u0001\u0014RkR\"\u00056\u0019PV9\u001b\u0017\u0019\u0007d9\u0011\u001d4BH2\u0019\u0001\u000e";
        objectArray[21] = "%\u0010-_\u001d\u0015*\u0005uVG\u000f?_\u0013JG\u000b\u001d\u0014(N\\\u0015<\u0014";
        objectArray[22] = ">-Tr9\u001c5\"E=X\u0012>)Ag";
        objectArray[23] = "a|\u0018\u0018V\u001fHE\u0004\u0002TCRQ\u0014\u0001\u001fRVY\u0012\u0004E\u001fS]\u0007\u0006\u001f\u01f8\u0001";
        objectArray[24] = "7XWw\f88M\u000f~V\"-\u0017ibV&\u000f\\PcG%)\u001dccK:9\\S";
        objectArray[25] = "l2c\u0013\u0010?c';\u001aJ%v}]\u0006J!T6d\u0007[\"r";
        objectArray[26] = "bt/A\u001dcn|.\nTkrt,A0\u007fnu\u0003\u001d\bmx";
        objectArray[27] = "w\u0004\u0012#+3{\f\u0013hb;g\u0004\u0011#\u0006/{\u00050o&9w\u001f";
        objectArray[28] = Long.TYPE;
        GameProfileUtil.listOfString_2[28] = "java/lang/Long";
        objectArray[29] = "6ql\u0000+\u0005*kn\\1\u0011:h%M5\u0019<m\u007f\u00000\u001d)o%\u0452";
        objectArray[30] = ")5])E\u001e5/_u_\n%,\u0014d[\u0002#)N)^\u00066+\u0014\u00f3";
        objectArray[31] = "z<\r\u001f\u001b\rf&\u000fC\u0001\u0019v%DR\u0005\u0011p \u001e\u001f\b\b|`\u001fE\u0000\u0014f`=T\u000b-a'\u0006BM>z<\u0007s\u001c\u0011y*\u000fC";
        objectArray[32] = "\u0001\u0019-\u0004>+\u001d\u0003/X$?\r\u0000dI 7\u000b\u0005>\u0004%3\u001e\u0007d\u03ff";
        objectArray[33] = ",Fi\b\tnYfb\u0007\u0018!8hi\f\u001c{L";
        objectArray[34] = "\u001dW-\u0004g0\u0014Y.M$>\u000bL(Fc=P\u007f!Go\u000f\fW&Cf:";
        objectArray[35] = "tB<+YWhX>wCCx[ufGK~^/+BOk\\u\u0136";
        objectArray[36] = "Gw,<V\nY\u007f6s-*dR";
        objectArray[37] = Integer.TYPE;
        GameProfileUtil.listOfString_2[37] = "java/lang/Integer";
        objectArray[38] = "Nkqz&X\u0003m`k_\u0462\u007f\u007f;i3\u0004\u0006nz;";
        objectArray[39] = "z3F%3\u0004a?\u0017/W\u0415\u0013kT63\u0001v}\u001c>m";
        objectArray[40] = "\u0002^,\u0001\bl\u0004G>\u001fr?\u0013Q+\u0018\u001fT\u0016\u0007)\b\u001e-\u0007F{d\u00196\u0007Y8\\\u001f/\u0015GB";
        objectArray[41] = "j])s!\u0001;\u001ci?\u001f\u018dQ\u001a)ds\r(\u000bh6\u001f[3\u001ab6s\u0006(X,\u000f";
        objectArray[42] = "dUy\u0012$5dPw\u0016\u0015\u01a6_J=\u0002y&&[|P\u00155d^j\u0005l$%\f\u0006";
        objectArray[43] = "z5G\b%2+t\u0007D\u001b\u0516ArG\u001fw>8c\u0006M";
        objectArray[44] = "J\u0005Z\u0017\f6P\u001b_L6\u03e7-\u0007Q\u0011\u00079\u001dD\u0000\u001eN";
        objectArray[45] = "D9$)B]Gsb,{\u01f9'v ,\u0017Z^ga~";
        objectArray[46] = "t#/\u0014n\u0002%boXP\u046aO&d\u0016a\u0010vk)\f`b";
        objectArray[47] = "\u001fp1S\u0007\u0003N1q\u001f9\u0007$71DU\u000f]&p\u0016";
        objectArray[48] = "mD\u0016+Vrj\u0002\br3Q\\= BX.;\u0000X?\b$;F";
        objectArray[49] = "Yu\\WJv\b4\u001c\u001bt\u0412b2\\@\u0018z\u001b#\u001d\u0012t(\u00181\u0004Z\f|\\p\f+";
        objectArray[50] = "\t\u0015\u0006b\"5XTF.\u001c<2\u0012\u0005sao\u0002H\r !U\r\u0015Pc&eW\u001d\u0003#\u001c";
        objectArray[51] = "T-\nF\u001f\u0015Sk\u0014\u001fz\u001ePQ\u0001H\u001cyR.\b\u0011\u0007G\u0007x\u0016_z\u0015@z\u000b_\u0015\u001aT~\u0011/";
        objectArray[52] = "&t\u0012SH\u001cr0S[9\u0510\u0018qU[U\ba`\u0014\t";
        objectArray[53] = "s;9.0m\"zyb\u000e\u0574H>r,?\u007fqs?6>\r";
        objectArray[54] = "R+\u0005(B\"\u0003jEd|\u0163i.N*M0Pc\u00030LBSqA$E.\u000ej\u0003j|";
        objectArray[55] = "y=\u001d\u0013\u00105q2\u0005\u0002l\u0504\u001c)B\u0011\u0000\"e8\u0003C";
        objectArray[56] = "h$/G-H~l'\u0019T\u03ea\u000130F,\u0017se?\u001d/";
        objectArray[57] = "'\u0002wCKivC7\u000fu\u01c8\u001cQ.Q\u0010s$W7C\u000e";
        objectArray[58] = "\u001b\t\u001d^J\\\u000e\u0005G\u0001&\u0129\u007fZU\u0010\u0017NF\u0017\u0018\n\u0016<";
        objectArray[59] = "\np_C\u0003\u000b\u001f|\u0005\u001co\u0081na\\\u0018\u0003\u0007\u0017p\u001dJ";
        objectArray[60] = "M\f:;\u0003\\JJ$bfVJM\u0010?\u001fMJI6\u0018\u001bQC^'(f[E\\/(^]\\N1R\u0006\tXBv+\u001dA\u001eKJ";
        objectArray[61] = "QsGI\b\u001d\u00002\u0007\u00056\u04cej \u001e[S\u0007R&\u0007IM";
        objectArray[62] = "lnHq%\u0018kdHlB\u001d`hdw\u0000\tjrdv8\u001b|\u0014R7)\u001eamCv{rlvLn(Jul\u0010pB";
        objectArray[63] = "_\u000bD\tK4\u000eJ\u0004Eu\u0440dLD\u001e\u00198\u001d]\u0005Lu";
        objectArray[64] = "a\bEE\u0011gp\r\u001b\f+{sYZAPKh\\K<S}eQKROgqA&";
        objectArray[65] = "\u001fm>pb\u001fN,~<\\\u022a$*>g0\u0013];\u007f5";
        objectArray[66] = "DX+R\u001a\u0003C\u001e5\u000b\u007f\tC\u0019\u0019@\u0018\tv\u0001 G%\u0002W\u001b6@\u0003oE\u00045^\u0005WC\u001d'@\u007f\u0010\u0015\r7W\u0006\u0001T_[[F\u0010^Z\"@\u000eVWf";
        objectArray[67] = "\u0018V\b(j\u001a\u001f\u0010\u0016q\u000f\r\u001f\u000e\u0014\u001bb\u000f\u000f\u0005\u0003=\u000f\u0016\n\u0016A\"?\u0007K\u0015\u001dAc\b\u001b\u0019\b.l\u001c\u001f\u0003x/7\u0015\u000bR\u001f>2KBh";
        objectArray[68] = "\r@g21u\\\u0001'~\u000f\u059a6\u0013> jo\u000e\u0015'2t";
        objectArray[69] = "0!\u001cL-Ga`\\\u0000\u0013\u039c\u000b#EOc\u001eg~^\r-'";
        objectArray[70] = "7k\u000f\u0000H\u0005&*]lE\u0007\u00055\u001c\u0010U|u \u001a]VE8m\u0000\\$";
        objectArray[71] = "\u001c#z<{\u000fMb:pE\u04f5'p#. \u0015\u001fv:<>";
        objectArray[72] = "6HRQYs'\t\u0000=[m3\u0016PA5ur\u0018UQLd3J9[\u00045;\u001eEQ\u000bc*sF\u0006^f%\nWG\f\n";
        objectArray[73] = "\u0002\u000f\n\u0000P\u0004X\u0007Y@j[PK\"\u0010\u0011OTX\n}\u0015\u000fV[\u000b\u0004\u0004N\u00047";
        objectArray[74] = ":\u001aQ\u001fb*+[\u0003sp:!\\W4`S+Q]\r604Q\u0005\u001e\u000e,~JV\u001fw=?\u0018:";
        objectArray[75] = ")X/`3\u0015*\u0012ie\n\u0469J\u0017+ef\u00123\u0006j7";
        objectArray[76] = "^A\bM.bO\u0000Z!/b\\\u0013\u0007Z\u0003tG\u001d\u0019L\trZ\u0017c^ypM\u0016\u001aO8\"!G\u0013_si\u0018\n^Er\u001b";
        objectArray[77] = "\r\u0013,\u000f>L\\RlC\u0000\u02896@u\u001deV\u000eFl\u000f{";
        objectArray[78] = "\u001d\ni>y(LK)rG9&Qb})qMR(;,";
        objectArray[79] = "_}~#\u0007\u0007Ys!gl\u0541c\u007fp \u0014W\u0018)s&Q";
        objectArray[80] = "]v$VZU\f7d\u001ad\u0164f%}D\u0001O^#dV\u001f";
        objectArray[81] = "wgQa0\u0013fb\u000f(\n\u001e~3C\u0018d\u0004~!\n{{\u0004&22";
        objectArray[82] = "e\u0000&-Lz>\u001d|,6{8\u001e\u0005>Mo<\r-SI/>\u000e,*Xnlb";
        objectArray[83] = "].EOGEG0@\u0014}\u04c9:+DC\u0011TC:\u0005\u0011";
        objectArray[84] = "\u0002,=Lb2\u0017 g\u0013\u000e\u042ef=>\u0017b>\u001f,\u007fE";
        objectArray[85] = "P\u0016V{r>\u0001W\u00167L\u0572kQVl 2\u0012@\u0017>L!PE\u0001k50\u0011\u0017m96\"\b_\u0015mrc\u0000.";
        objectArray[86] = "~kED\t2/*\u0005\b7\u0546E8\u001cVR(}>\u0005DL";
        objectArray[87] = "wZ2c*\u001d`\u001c0\u00008\u001bcBw\u0000*ZrIay;\u001b %k1j\u0013tYa><\u0002\u0019\u001fo\u007f%XuBt=ka";
        objectArray[88] = "B\u001c\fnKmF\u001aYw${\\\u0013\u000bsI\u0010B\u001c\fnKmF\u001aYw$";
        objectArray[89] = "=\u001bxDF$lZ8\bx\u026b\u0006H!V\u001d>>N8D\u0003";
        objectArray[90] = "7^B2gD,\u0016\u0004;[W*\u0006Y.[]/\u0019\u0004!kLn\u001aXB";
        objectArray[91] = "\fI}s\u0013k\u000f\u0003;v*\u0238oD2c\u001brV\t\u007fy\u001a\u0000";
        objectArray[92] = "Y,<>\u0017\u0003\bm|r)\u01c5bk<)E\u000f\u001bz}{)";
        objectArray[93] = "zle\u0017{@*feQEAv\u001e\"\n#=\u007f,>\u0013}^`,f\u0000EB*75\u0001<SkeY";
        objectArray[94] = ":5x\u000eb*!9)\u0004\u0006\u052fS{)\u0004j:*jhV";
        objectArray[95] = "\u001c\u000bsU}YMJ3\u0019C\u02d0'LsB/U^]2\u0010C\u0003EL8\u0010/^^\u000ev)";
        objectArray[96] = "\u0019O8\u007f\u001b\u001dH\u000ex3%\u056a\"\u0011ezJ\u0018Y\u001ey9F";
        objectArray[97] = "\u000e_N4\u001c_\t\u0019PmyU\t\u001ep:\u0003V<\u0006E!#^\u001d\u001cS&\u00053\u000f\u0003P8\u0003\u000b\t\u001aB&yW\u0006\u000f_2\u0004S\u0000ZF]\u0019\n\u001b\u0011\u0002$\u0002B]\u0018>";
        objectArray[98] = "P\n\r!rZI\u0010Q?\u0018\u0003J%\t;d\u00131U\u001c=)\u0010\b\u0018Q'(b";
        objectArray[99] = "A\u0016h9\u0007\u0015E\u0010= h\u0001I\u0018\u0006'S\u0003I\u0018\u007f6\u0012Q%\u000b=3\u0004\u0004\\\u001a|ah\fG\u001ag7\u0015\bAO~X";
        objectArray[100] = "tl\u0015IPRo`DC4\u0194\u001d?\u0002RNV~&CD^";
        objectArray[101] = "\u0018XJ\u000e9\u0018\u001b\u0012\f\u000b\u0000\f{\u0017N\u000bl\u001f\u0002\u0006\u000fY\u0000";
        objectArray[102] = "znwQU\u0012zhc\u00000\u0101Et7\u0007\\D<evU0W~``\u0000IF?2\f";
        objectArray[103] = "=7;\u007fBx>}}z{\u044e^x?z\u0017\u007f'i~(";
        objectArray[104] = "\u000ejA\u001d8\u0012\u0006eY\fD\u025bk~\u001e\u001f(\u0005\u0012o_M";
        objectArray[105] = "_%g\u001dQ\u001a\u000ed'Qo\u0504d#&\u001d\f\u000b\u001cwb\\\u0004z^\u007f#\u0011V\u0016\u0003da_o";
        objectArray[106] = "!j{\u0004>\tu.:\fO3\u001fo<\f#\u001df~}^";
        Object[] objectArray2 = objectArray;
        objectArray[107] = "ndl}\u0015Bu,*t)[c4\u007f`S;qfxaEB`'*\rV\u0000e1\u007ftGA7]s4VK2$h|\u0010B\u000e";
    }

    private static Class calcClass_266(long l, long l2) {
        Class<?> clazz = null;
        int n = GameProfileUtil.calcInt_302(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            GameProfileUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_798(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_799(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_800(long l, long l2) {
        int n = GameProfileUtil.calcInt_302(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = GameProfileUtil.calcClass_266(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GameProfileUtil.calcClass_266(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GameProfileUtil.calcField_798(clazz3, string2, clazz2)) != null) {
                    GameProfileUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GameProfileUtil.calcField_799(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GameProfileUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GameProfileUtil.calcClass_266(1618444232384666L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_798(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_799(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_800(long l, long l2) {
        int n = GameProfileUtil.calcInt_302(l, l2);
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
                clazz3 = GameProfileUtil.calcClass_266(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GameProfileUtil.calcClass_266(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GameProfileUtil.calcMethod_798(clazz, string, clazz2, n2, classArray2)) != null) {
                        GameProfileUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GameProfileUtil.calcClass_266(1618444232384666L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GameProfileUtil.calcMethod_799(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GameProfileUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GameProfileUtil.calcClass_266(1618444232384666L, 0L);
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

    private static MethodHandle calcMethodHandle_266(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'W' || c == 'b' || c == '\u00eb' || c == '\u00d6') {
                field = GameProfileUtil.calcField_800(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00eb' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = GameProfileUtil.calcMethod_800(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'p' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_324(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = GameProfileUtil.calcMethodHandle_266(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_343(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GameProfileUtil.class, "calcObject_323", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GameProfileUtil.class, "calcLong_9", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(GameProfileUtil.class, "calcObject_324", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

