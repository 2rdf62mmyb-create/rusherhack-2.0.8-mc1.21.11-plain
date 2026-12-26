/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.Writer;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.CipherUtil10;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.AnimationUtil;
import org.rusherhack.client.impl.PacketLogger;
import org.rusherhack.client.impl.ScreenUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.testCommand;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.IOUtils;
import org.rusherhack.local.LocalAccess;

public final class debugdumpCommand
extends Command {
    private static final File CONST_3787;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1760;
    private static /* synthetic */ CallSite siteCS_1763;

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                debugdumpCommand.longValue = VectorUtil.calcUtil3_2(6788900324343190066L, -5643209086537726465L, MethodHandles.lookup().lookupClass()).calcLong_10(232138733581564L);
                var9 = debugdumpCommand.longValue ^ 62016960939412L;
                debugdumpCommand.listOfObject = new Object[176];
                debugdumpCommand.listOfString_2 = new String[176];
                debugdumpCommand.doVoid_1023();
                debugdumpCommand.map = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[41];
                var5_4 = 0;
                var4_5 = "\u00ca\n\u00b0K@\u009a\u00fc]\u00e3\u0014\"\u00fb\u00c0La\u0092\u0010\u0012\u00e5\u008ay\u0099\u0011\u00b4\u0017+\u008a\u00e5\u00c1Z\u00ab<\u0099\u0010c(\u001e\u00de\u009e\u00e6\u008c\u00a0\u0091\u00dc\u00ebY\u0001\u00d4v$ \u00df\u00f5\u00b4\u00baao\u00ec6,\u00e5\u0011s:\u00e4=\u0014\u00e3\u0014\u00fc\u001d\u00ef5\u00ea\u000e\u0010.\u0004\u00f6;\u001bu\u009a\u0010\u000f\u00bc\u001a\u0002\u0000\u0087\u00e2\u00ad\u00cf\"\u00f9'\u008ez\u00a4\u00ba\u0010\u00b7\u000f\u00e6\u0089\u00ce\u00e1\n\t\u0019\u0015\f\u0010\u001cWM38bg`\u00e9\u00f7~\u00f2\u00aaH\u00ab\u00e1\u00d0\u00fbG!>\r\u00e1kA\u001d{\u001dMBOdq\u00cf\u001d \u009dG\u00ed]\u0000\r\tn\t\u00fe|i\u0005@K\u00b8\u00ba@\u00cd\u00bd\u008co\u008b\u0012G w.\u00da\u001a{\u00cc1@\u007f\u00d86\u00f8\u00c9\u00f1\u0013\u0019\u00ef\u00ee\u0007\u001a,\u0010\u0081\u0007\u0084#\u0080\u00af\u0017R\u0081< \u009b\u0095\u00ec%O\u00b3\u001cOh\u00e7Zh\u00bc\u00c0Z\u0013v\u00f1\u009d[\u00ac8\u00ba@C<A\u0090\u00b6 u\u00e1\u0018u\u0007\u00bab\u007f\u00a15t\u0090\u00dd\u00bc\u00a0\u00c1J6cVe\u0089W\u00c3\u00af~\u0014 \u0082\u00c2\u00e2\u00a2O)\u0088\u00d4:\u00bf\u00d3\u0015jXo\u00c19\u00c85\u00e8Q\u00d6\u009a\u001d\u00dd\u00ae\u00f0s\u00d6\n\u00b2\u00a5\u0010\u009axj\u00ea7\u0091\u00ca\u009bH\u0012\u00e0\u0011\u000ee^\u00d9\u0010\u008dR\u0090\u009e\u00e3\u001b\u00fd\u001f\u00cc%\u009e\u00b4\u00b2\u00ac\u001e\u00f4(\u00f8m=C\u0010\u00a1r\u00c2\\\u00bby\u00c8\u001b\u00d8T\u0085\u008c[\u0005u\u00a7k\u0003\u00b4W\u0094\u0006\u0096m\u00dd\u00cb\u0011\u00bdN/X'zY<\u0018@\u0093\u008e\u001b\u000b2\u0000\u00f2\u00e2\u009f7vv\u00dc\u001d\u00aa\u00aayZt\u00f0\u0016\u0011\u00fa\u0010\u008d\u00a7\u0096\u0007\u009e\u009f\u00ecA\u009el#P;)/} !yBH\nV$\u009a\u00b6\u0014\u00cd2[\u0005\u00d1\u00bdV\u00a6\u00c5\u00af\u0001\u00f0\u0018Z\u00eb\u001e\"\u008d,\u00e6\u0086\u009e \u00c9\u00a2q\u00a5XG\u00a88\u0096p\u008d\u00ba&K\u00d8l\u009d\u00fe\u00ae\u00cd\u00a1\u00e5\u0013\u000f\u00d1\u00eb\u0015\u00f9;ao\u00a3\u0010O\u000b\u00f6\"\u0003\u0019\u00a6\u00c5\u009c6\u00b4\u0004\u009e\u0096\u00aeP\u0010\u0002\u00ad\u00bf\u00c4\u0000\u00f1)\u0094(\u00ddC4J\u00f9\u0018| \\T\u00b86\u00a7\u00a6\u00bc\u009e\u0080\u0006\u00a2\u00d0\u00c9\u00fe\u00ee\u00c7\u00deA\u00c4\u008f2\u0088Y\u00ed\u00c3\u00c6*\u00b6\u00c2#\u00b7U\u0010\tO[\u00d0R\t\u00e2!\u0087\u0083\u00f3\u001eP\u00ca\u00f5(\u0010\u008d\u00a2\u00d0f8\u00e9\u00f9/\u000f\u00ef\u00d2h\u00e6\u008f\u00004\u0010d\u0081y+\u0082\u00f9e\u00a10\u0001V\u00da\u00b5\u00e8p\u0097 o\u0088\u00baowk0k\u00fda\u00c0\u0011x\u00ee\u00ca\u0006$\u00cc*\u00ccwR\u00c4\u0010i\u00e3\u00d6\u0013T\"\\\u0095\u0010\u00c4b\f\u00b2$\u001c\u001b\u00d7Te\u0018\u00bd\u00b6,\u0006/ \u007f\u00a3#\u00ef\u00dcm\u0083\u00f8\rey\u0004\u00fc\u0087\u0082\u00ceP\u00d8\u00b8z\u00f5\u00b7\u00f7Kj\u0089\u00ccQ\u00c4Gi\u00c0(\u0091\u0012\u008d\u00d4\u00c6\u00c2\u0092\u00c4\u00cch\u0006\u0084O\u00f8F\u00de\u008b\u00f0\u00f3\u00e3\u008e\u00f9eiM\u0016\u0012\u00c3\u00cb\u00d8]3\u0018\u00e0\u00c2&-\u0014Y\u00fe \u008c\b\u007f\u00beT\u00aa\u00de\u0090C\u00b0\u0099U\u00ee\f\fj+\u00cf\\O?\"\u00e8\u0085p\u0083\u0007\u00d5\u0098\u00d1q\u00a5 \u0099\u00fac=\u009e\u0005\u00bab\u001e\u001bE;^\u00fc\u00fb\u00b24b\u000b$x:\u00b1\u0007]<0\u0017\u00b6\u00cd\u0016\u001e\u0018^\u00ec\u0081q\u0014\u00d3\u00d63\u00ffk\u00c4\u0010\u0011g\u0007\u00e6\u0002\u00eb6\u00d6\u0080%q\u00ab {\u0014\u0081kUC\u00caQ1\u00cf\u00aceU\u00a9\u0006P\u00eb\u00d1\u00bbx\u000e\u00a3\u0090f\u0081\u008ccp\u0089\u00f0\u0010\u00d2 ~\u0089\u0007\u00ffKY\u00c6qv[\tb\u00f8}\u0082\u00f24X*x\u00141\u00f9QI\u00be\u00d4\u00aaV\u0095\u000f~\u0018\u008b\b\u00c8\u00e6\u00b1\u0010\u0012\u001d\u00b2\u0016\u00e2\u00f4\u00ca~\u00ad%\u00b9\u00baI\u0097\u0007\u00f6\u0012\u00d3 \u00f9g \tC`\u00d1pO\u00d3\u00b5\u0091\u0000\u00a1\u008e\u00fdV\u00f6\u00a9\u00f5\u00cd\u0084\u00e5\u00bdhi\u00f6\u00ca\u00af'\u00f6\u0093\u0010@W^m\u0010\u0082\u00aaO\u009c8\u008a\u00c9l2\u0097= \u008e\u00c9\u00f5\u00cc\u00d7\u001f\u0086\u00f0\u00e8\u00f6\u0010\u00b9\u00df'\u00d6Qp#\u00e6/\u00d0\u00a4_/\u008f\u00ab\u00d3D\u0002\u00f8\u0006\u0010 ~\u00ea\u009b\u0096\u000e\t\u00d3\u00cb6\u00ff\u00a7-S\u00cb\u00bav\u00d3h\u00cfj9\u008b~`\u00971\u0094k\u00e7\u0006\u00b8z )*\u001f\u00e06\u00e9\u00b2\u00e78\u00d7&cC\u0015'\u00d2\u00e5\u0081\u00e3\u00beR\u00b6\u00d0|\u00a5\u00be=-\u0094{\u00e2\u00b8";
                var6_6 = "\u00ca\n\u00b0K@\u009a\u00fc]\u00e3\u0014\"\u00fb\u00c0La\u0092\u0010\u0012\u00e5\u008ay\u0099\u0011\u00b4\u0017+\u008a\u00e5\u00c1Z\u00ab<\u0099\u0010c(\u001e\u00de\u009e\u00e6\u008c\u00a0\u0091\u00dc\u00ebY\u0001\u00d4v$ \u00df\u00f5\u00b4\u00baao\u00ec6,\u00e5\u0011s:\u00e4=\u0014\u00e3\u0014\u00fc\u001d\u00ef5\u00ea\u000e\u0010.\u0004\u00f6;\u001bu\u009a\u0010\u000f\u00bc\u001a\u0002\u0000\u0087\u00e2\u00ad\u00cf\"\u00f9'\u008ez\u00a4\u00ba\u0010\u00b7\u000f\u00e6\u0089\u00ce\u00e1\n\t\u0019\u0015\f\u0010\u001cWM38bg`\u00e9\u00f7~\u00f2\u00aaH\u00ab\u00e1\u00d0\u00fbG!>\r\u00e1kA\u001d{\u001dMBOdq\u00cf\u001d \u009dG\u00ed]\u0000\r\tn\t\u00fe|i\u0005@K\u00b8\u00ba@\u00cd\u00bd\u008co\u008b\u0012G w.\u00da\u001a{\u00cc1@\u007f\u00d86\u00f8\u00c9\u00f1\u0013\u0019\u00ef\u00ee\u0007\u001a,\u0010\u0081\u0007\u0084#\u0080\u00af\u0017R\u0081< \u009b\u0095\u00ec%O\u00b3\u001cOh\u00e7Zh\u00bc\u00c0Z\u0013v\u00f1\u009d[\u00ac8\u00ba@C<A\u0090\u00b6 u\u00e1\u0018u\u0007\u00bab\u007f\u00a15t\u0090\u00dd\u00bc\u00a0\u00c1J6cVe\u0089W\u00c3\u00af~\u0014 \u0082\u00c2\u00e2\u00a2O)\u0088\u00d4:\u00bf\u00d3\u0015jXo\u00c19\u00c85\u00e8Q\u00d6\u009a\u001d\u00dd\u00ae\u00f0s\u00d6\n\u00b2\u00a5\u0010\u009axj\u00ea7\u0091\u00ca\u009bH\u0012\u00e0\u0011\u000ee^\u00d9\u0010\u008dR\u0090\u009e\u00e3\u001b\u00fd\u001f\u00cc%\u009e\u00b4\u00b2\u00ac\u001e\u00f4(\u00f8m=C\u0010\u00a1r\u00c2\\\u00bby\u00c8\u001b\u00d8T\u0085\u008c[\u0005u\u00a7k\u0003\u00b4W\u0094\u0006\u0096m\u00dd\u00cb\u0011\u00bdN/X'zY<\u0018@\u0093\u008e\u001b\u000b2\u0000\u00f2\u00e2\u009f7vv\u00dc\u001d\u00aa\u00aayZt\u00f0\u0016\u0011\u00fa\u0010\u008d\u00a7\u0096\u0007\u009e\u009f\u00ecA\u009el#P;)/} !yBH\nV$\u009a\u00b6\u0014\u00cd2[\u0005\u00d1\u00bdV\u00a6\u00c5\u00af\u0001\u00f0\u0018Z\u00eb\u001e\"\u008d,\u00e6\u0086\u009e \u00c9\u00a2q\u00a5XG\u00a88\u0096p\u008d\u00ba&K\u00d8l\u009d\u00fe\u00ae\u00cd\u00a1\u00e5\u0013\u000f\u00d1\u00eb\u0015\u00f9;ao\u00a3\u0010O\u000b\u00f6\"\u0003\u0019\u00a6\u00c5\u009c6\u00b4\u0004\u009e\u0096\u00aeP\u0010\u0002\u00ad\u00bf\u00c4\u0000\u00f1)\u0094(\u00ddC4J\u00f9\u0018| \\T\u00b86\u00a7\u00a6\u00bc\u009e\u0080\u0006\u00a2\u00d0\u00c9\u00fe\u00ee\u00c7\u00deA\u00c4\u008f2\u0088Y\u00ed\u00c3\u00c6*\u00b6\u00c2#\u00b7U\u0010\tO[\u00d0R\t\u00e2!\u0087\u0083\u00f3\u001eP\u00ca\u00f5(\u0010\u008d\u00a2\u00d0f8\u00e9\u00f9/\u000f\u00ef\u00d2h\u00e6\u008f\u00004\u0010d\u0081y+\u0082\u00f9e\u00a10\u0001V\u00da\u00b5\u00e8p\u0097 o\u0088\u00baowk0k\u00fda\u00c0\u0011x\u00ee\u00ca\u0006$\u00cc*\u00ccwR\u00c4\u0010i\u00e3\u00d6\u0013T\"\\\u0095\u0010\u00c4b\f\u00b2$\u001c\u001b\u00d7Te\u0018\u00bd\u00b6,\u0006/ \u007f\u00a3#\u00ef\u00dcm\u0083\u00f8\rey\u0004\u00fc\u0087\u0082\u00ceP\u00d8\u00b8z\u00f5\u00b7\u00f7Kj\u0089\u00ccQ\u00c4Gi\u00c0(\u0091\u0012\u008d\u00d4\u00c6\u00c2\u0092\u00c4\u00cch\u0006\u0084O\u00f8F\u00de\u008b\u00f0\u00f3\u00e3\u008e\u00f9eiM\u0016\u0012\u00c3\u00cb\u00d8]3\u0018\u00e0\u00c2&-\u0014Y\u00fe \u008c\b\u007f\u00beT\u00aa\u00de\u0090C\u00b0\u0099U\u00ee\f\fj+\u00cf\\O?\"\u00e8\u0085p\u0083\u0007\u00d5\u0098\u00d1q\u00a5 \u0099\u00fac=\u009e\u0005\u00bab\u001e\u001bE;^\u00fc\u00fb\u00b24b\u000b$x:\u00b1\u0007]<0\u0017\u00b6\u00cd\u0016\u001e\u0018^\u00ec\u0081q\u0014\u00d3\u00d63\u00ffk\u00c4\u0010\u0011g\u0007\u00e6\u0002\u00eb6\u00d6\u0080%q\u00ab {\u0014\u0081kUC\u00caQ1\u00cf\u00aceU\u00a9\u0006P\u00eb\u00d1\u00bbx\u000e\u00a3\u0090f\u0081\u008ccp\u0089\u00f0\u0010\u00d2 ~\u0089\u0007\u00ffKY\u00c6qv[\tb\u00f8}\u0082\u00f24X*x\u00141\u00f9QI\u00be\u00d4\u00aaV\u0095\u000f~\u0018\u008b\b\u00c8\u00e6\u00b1\u0010\u0012\u001d\u00b2\u0016\u00e2\u00f4\u00ca~\u00ad%\u00b9\u00baI\u0097\u0007\u00f6\u0012\u00d3 \u00f9g \tC`\u00d1pO\u00d3\u00b5\u0091\u0000\u00a1\u008e\u00fdV\u00f6\u00a9\u00f5\u00cd\u0084\u00e5\u00bdhi\u00f6\u00ca\u00af'\u00f6\u0093\u0010@W^m\u0010\u0082\u00aaO\u009c8\u008a\u00c9l2\u0097= \u008e\u00c9\u00f5\u00cc\u00d7\u001f\u0086\u00f0\u00e8\u00f6\u0010\u00b9\u00df'\u00d6Qp#\u00e6/\u00d0\u00a4_/\u008f\u00ab\u00d3D\u0002\u00f8\u0006\u0010 ~\u00ea\u009b\u0096\u000e\t\u00d3\u00cb6\u00ff\u00a7-S\u00cb\u00bav\u00d3h\u00cfj9\u008b~`\u00971\u0094k\u00e7\u0006\u00b8z )*\u001f\u00e06\u00e9\u00b2\u00e78\u00d7&cC\u0015'\u00d2\u00e5\u0081\u00e3\u00beR\u00b6\u00d0|\u00a5\u00be=-\u0094{\u00e2\u00b8".length();
                var3_7 = 16;
                var2_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = debugdumpCommand.calcString_1034(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u008c>\u00d9zHb\u00f8\u00bdB\u00c9\u00e2\u0086r\u0010g\u0089\u000b\u00a19\u0000\u00e7 \u0016\\\\8D\u00b15\u008al@ \u0019\u00b7T\u00a8\u0017\u00c3e\u00bd\u00d55B\u00b4j\u00feb\u00cc\u00cc0\u00b1\u008e\u00d0\u0010!C\u00deJ-\"\u0017\u008f\u00f7\u00cc";
                    var6_6 = "\u008c>\u00d9zHb\u00f8\u00bdB\u00c9\u00e2\u0086r\u0010g\u0089\u000b\u00a19\u0000\u00e7 \u0016\\\\8D\u00b15\u008al@ \u0019\u00b7T\u00a8\u0017\u00c3e\u00bd\u00d55B\u00b4j\u00feb\u00cc\u00cc0\u00b1\u008e\u00d0\u0010!C\u00deJ-\"\u0017\u008f\u00f7\u00cc".length();
                    var3_7 = 32;
                    var2_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = debugdumpCommand.calcString_1034(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        debugdumpCommand.listOfString = var7_3;
        debugdumpCommand.listOfString_1 = new String[41];
        5175574411894379860L ^ var9;
        debugdumpCommand.CONST_3787 = new File(JsonConfigurationUtil.CONST_4224, "client.json");
        debugdumpCommand.listOfString[0] = "\t\u00d5\u009ch\u00e5\u00c5\u0083\u00f4";
        debugdumpCommand.listOfString[1] = "\u00b0\u00c83\u00b3>D]\u0098";
        debugdumpCommand.listOfString[2] = "Q\u0088\u00bag\u00b6\u00e9\u00bf\u00b6";
        debugdumpCommand.listOfString[16] = "t,\u00c0\u00ba77\u00a7\u00c3\\\u00f5W\u00a4\u00e3\u00b0F'";
        debugdumpCommand.listOfString[23] = "\t\u00bc:\u00a9\u00f6?\r\u00f1";
        debugdumpCommand.listOfString[24] = ":\u0095\u00db.\u00fc`>\u00c4\u0081\u00e9\u00c4\u00e6\u0094\u00f3\u00bep";
        debugdumpCommand.listOfString[33] = "i\u00e0\u00c0TK\u00f6n\u008fcTx@G_\u00c5\u00de";
        debugdumpCommand.listOfString[35] = "`8\u00a6D\u00c2#\u009c\u00ed";
        debugdumpCommand.listOfString[36] = "\u00c5\u00b9?\u00fbr\u0098&\u00c2a\u00ed%^\u00e7|\u009a\u0085";
        debugdumpCommand.listOfString[38] = "B\u0097\u00dbp\u00d9\u009c\u00b7\u00e2\u009d@\u0083\u00958y\u009ae";
        debugdumpCommand.listOfString[40] = "\u00ff+\u00bc\u00ba'\u0093y\u00faA\u00a89\u00d5\u00cc\u009ba*";
        debugdumpCommand.listOfString_2[5] = "java/lang/Boolean";
        debugdumpCommand.listOfString_2[11] = "java/lang/Void";
    }

    private String calcString_1033(INamed iNamed) {
        long l = longValue ^ 0x1FAF4C32F1E1L;
        Setting[] settingArray = testCommand.getSettingArray_19();
        debugdumpCommand debugdumpCommand2 = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = debugdumpCommand2;
        INamed iNamed3 = iNamed2;
        if (settingArray != null) {
            if (iNamed3 instanceof IReferenceable) {
                return ((IReferenceable)((Object)iNamed2)).getReferenceKey();
            }
            iNamed3 = iNamed2;
        }
        return iNamed3.getName().toLowerCase().replace(" ", "_");
    }

    @CommandExecutor
    private void doVoid_1021() {
        Object object;
        Object object2;
        Object object3;
        CopyOnWriteArrayList<HudElement> copyOnWriteArrayList;
        IModule iModule;
        AbstractCommand abstractCommand;
        long l = longValue ^ 0x24CFBEEBDFCFL;
        debugdumpCommand debugdumpCommand2 = abstractCommand;
        JsonObject jsonObject = new JsonObject();
        Setting[] settingArray = testCommand.getSettingArray_19();
        long cfr_ignored_0 = 0x64610EB491667142L ^ l;
        JsonObject jsonObject2 = jsonObject;
        long cfr_ignored_1 = 0x74ACC297C2773F0DL ^ l;
        jsonObject2.addProperty("version", CipherUtil10.CONST_4198);
        jsonObject2.addProperty(ElementBase.calcString_82("!u1q"), Date.from(Instant.now()).toGMTString());
        Iterator<Setting<?>> iterator = JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getList_2();
        Setting[] settingArray2 = settingArray;
        Object object4 = new JsonObject();
        iterator = iterator.iterator();
        block2: while (true) {
            Iterator<Setting<?>> iterator2 = iterator;
            block3: while (iterator2.hasNext()) {
                Object object5;
                Object object6 = iterator.next();
                do {
                    if (!((iModule = (IModule)object6) instanceof Module)) continue block2;
                    copyOnWriteArrayList = (Module)iModule;
                    abstractCommand = new JsonObject();
                    debugdumpCommand debugdumpCommand3 = abstractCommand;
                    debugdumpCommand.plainSite_1760(6226, 0x74AF0BAC0E59F67DL ^ l);
                    long cfr_ignored_3 = 0x62D8101EE1ADE7A5L ^ l;
                    cfr_ignored_3 = 0x2E2D4AC9B2965446L ^ l;
                    abstractCommand.addProperty("name", ((Module)((Object)copyOnWriteArrayList)).getDisplayName());
                    debugdumpCommand3.addProperty("+u(q", ((Module)((Object)copyOnWriteArrayList)).getDescription());
                    debugdumpCommand3.addProperty("name", ((Module)((Object)copyOnWriteArrayList)).getCategory().getName());
                    object3 = new JsonArray();
                    object6 = ((Module)((Object)copyOnWriteArrayList)).getSettings().iterator();
                } while (settingArray2 == null);
                Object object7 = object2 = object6;
                while (object7.hasNext()) {
                    object = (Setting)object2.next();
                    object5 = new JsonObject();
                    iterator2 = object2;
                    JsonObject jsonObject3 = object5;
                    debugdumpCommand2.doSetting((Setting<?>)object, jsonObject3);
                    object3.add((JsonElement)jsonObject3);
                    if (settingArray2 == null) continue block3;
                }
                long cfr_ignored_4 = 0x296C98CA03A3ADBL ^ l;
                abstractCommand.add("settings", (JsonElement)object3);
                object2 = JsonConfigurationUtil.jsonConfigurationUtil.getSettingUtil3().getCommandData(((Module)((Object)copyOnWriteArrayList)).getName());
                if (object2 != null) {
                    object = new JsonArray();
                    boolean bl = 2 ^ 3;
                    object5 = CommandUtils.generateSyntaxList((CommandData)object2, bl, bl);
                    object5.forEach(arg_0 -> ((JsonArray)object).add(arg_0));
                    long cfr_ignored_5 = 0x1DCD460B8079CC09L ^ l;
                    abstractCommand.add("commands", (JsonElement)object);
                }
                object4.add(((Module)((Object)copyOnWriteArrayList)).getName(), (JsonElement)abstractCommand);
                iterator2 = iterator;
            }
            break;
        }
        long cfr_ignored_6 = 0x6F0B17F45294967FL ^ l;
        jsonObject.add("modules", (JsonElement)object4);
        iterator = JsonConfigurationUtil.jsonConfigurationUtil.getSettingUtil3().getFeatures();
        iModule = new JsonObject();
        copyOnWriteArrayList = iterator.iterator();
        block6: while (true) {
            block16: {
                CopyOnWriteArrayList<HudElement> copyOnWriteArrayList2 = copyOnWriteArrayList;
                block7: while (true) {
                    int n = copyOnWriteArrayList2.hasNext();
                    block8: while (n != 0) {
                        abstractCommand = (AbstractCommand)copyOnWriteArrayList.next();
                        if (abstractCommand.equals(debugdumpCommand2)) continue block6;
                        n = abstractCommand instanceof FeatureCommand;
                        if (settingArray2 == null) continue;
                        if (n != 0) {
                            copyOnWriteArrayList2 = copyOnWriteArrayList;
                            continue block7;
                        }
                        object3 = new JsonObject();
                        long cfr_ignored_7 = 0x2E2D4AC9B2965446L ^ l;
                        object3.addProperty("name", abstractCommand.getDisplayName());
                        object2 = new JsonArray();
                        object = abstractCommand.getAliases();
                        int n2 = ((String[])object).length;
                        int n3 = 3 & 4;
                        while (n3 < n2) {
                            int n4;
                            object4 = object[n4];
                            object2.add((String)object4);
                            n = ++n4;
                            if (settingArray2 == null) continue block8;
                        }
                        long cfr_ignored_9 = 0x62D8101EE1ADE7A5L ^ l;
                        cfr_ignored_9 = 0x7FB18F4BE2E43BDBL ^ l;
                        object3.add("aliases", (JsonElement)object2);
                        object3.addProperty(ElementBase.calcString_82("p g&f,d1}*z"), abstractCommand.getDescription());
                        object = JsonConfigurationUtil.jsonConfigurationUtil.getSettingUtil3().getCommandData(abstractCommand);
                        if (object != null) {
                            JsonArray jsonArray = new JsonArray();
                            boolean bl = 2 ^ 3;
                            List<String> list = CommandUtils.generateSyntaxList((CommandData)object, bl, bl);
                            list.forEach(arg_0 -> ((JsonArray)jsonArray).add(arg_0));
                            long cfr_ignored_10 = 0x6EFB6AE4EC310FA0L ^ l;
                            object3.add("syntax", (JsonElement)jsonArray);
                        }
                        iModule.add(abstractCommand.getName(), (JsonElement)object3);
                        copyOnWriteArrayList2 = copyOnWriteArrayList;
                        continue block7;
                    }
                    break;
                }
                long cfr_ignored_11 = 0xEA170F82F82340BL ^ l;
                jsonObject.add("commands", (JsonElement)iModule);
                copyOnWriteArrayList = JsonConfigurationUtil.jsonConfigurationUtil.getJsonElementManager().getCopyOnWriteArrayList();
                abstractCommand = new JsonObject();
                object3 = copyOnWriteArrayList.iterator();
                Iterator<JsonSerializable> iterator3 = object3;
                block10: while (iterator3.hasNext()) {
                    object2 = (IHudElement)object3.next();
                    object = new JsonObject();
                    debugdumpCommand.plainSite_1763(2481, 0x62D8101EE1ADE7A5L ^ l);
                    long cfr_ignored_12 = 0x2E2D4AC9B2965446L ^ l;
                    object.addProperty("name", object2.getDisplayName());
                    object.addProperty("+u(q", object2.getDescription());
                    JsonArray jsonArray = new JsonArray();
                    if (settingArray2 != null) {
                        Iterator<Setting<?>> iterator4 = object2.getSettings().iterator();
                        while (iterator4.hasNext()) {
                            object4 = iterator.next();
                            iModule = new JsonObject();
                            iterator3 = iterator;
                            IModule iModule2 = iModule;
                            debugdumpCommand2.doSetting((Setting<?>)object4, (JsonObject)iModule2);
                            jsonArray.add((JsonElement)iModule2);
                            if (settingArray2 == null) continue block10;
                        }
                        long cfr_ignored_13 = 0x363034A574F019AFL ^ l;
                        object.add("settings", (JsonElement)jsonArray);
                        iterator3 = object3;
                        abstractCommand.add(object2.getName(), (JsonElement)object);
                        continue;
                    }
                    break block16;
                }
                long cfr_ignored_14 = 0x255F5E5BFF43FE76L ^ l;
                jsonObject.add("hudElements", (JsonElement)abstractCommand);
            }
            try {
                object3 = JsonConfiguration.GSON.newJsonWriter((Writer)new FileWriter(CONST_3787));
                JsonConfiguration.GSON.toJson((JsonElement)jsonObject, (JsonWriter)object3);
                object3.close();
                return;
            }
            catch (Exception exception) {
                long cfr_ignored_15 = 0x60D3015D84682FF7L ^ l;
                Object[] objectArray = new Object[4 ^ 5];
                objectArray[5 >> 3] = exception;
                JsonConfigurationUtil.CONST_4230.error("Failed to dump client data", objectArray);
                return;
            }
            break;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void doSetting(Setting<?> var1_1, JsonObject var2_2) {
        block13: {
            block12: {
                var3_3 = debugdumpCommand.longValue ^ 120664583086285L;
                var5_4 = testCommand.getSettingArray_19();
                var6_5 = this;
                this = new JsonObject();
                6884659691488986171L ^ var3_3;
                v0 = var1_1;
                v1 /* !! */  = v0;
                this.addProperty("name", v0.getDisplayName());
                var7_6 = v0.getDescription();
                if (var5_4 == null) ** GOTO lbl61
                if (v1 /* !! */  instanceof EnumSetting) {
                    var8_7 = (EnumSetting)var1_1;
                    963178675079223212L ^ var3_3;
                    var7_6 = "(Enum) " + (String)var7_6;
                    var9_8 = new JsonObject();
                    var10_9 /* !! */  = new JsonArray();
                    var11_10 = var8_7.getOptions((boolean)(3 & 5));
                    var12_11 = ((String[])var11_10).length;
                    v2 = var13_12 = 5 >> 3;
                    while (v2 < var12_11) {
                        var14_13 = var11_10[var13_12];
                        var15_14 = new JsonObject();
                        3327319790214785860L ^ var3_3;
                        v3 = var14_13;
                        var15_14.addProperty("name", v3);
                        var9_8.add(v3, (JsonElement)var15_14);
                        v4 = ++var13_12;
                        if (var5_4 != null) {
                            continue;
                        }
                        break block12;
                    }
                    var10_9 /* !! */ .add((JsonElement)var9_8);
                    5995649148755961623L ^ var3_3;
                    v5 = this;
                    3198134512858326299L ^ var3_3;
                    8278550322795251267L ^ var3_3;
                    3414541268497679675L ^ var3_3;
                    this.addProperty("type", "Enum");
                    v5.add(ElementBase.calcString_82("q+a([5`,{+g"), (JsonElement)var10_9 /* !! */ );
                    v5.addProperty(ElementBase.calcString_82("!q#u0x1B$x0q"), ((Enum)var8_7.getDefaultValue()).name());
                    v6 = var1_1;
                } else {
                    v1 /* !! */  = var1_1.getValue();
lbl61:
                    // 2 sources

                    if (v1 /* !! */  != null) {
                        2016039496233245972L ^ var3_3;
                        this.addProperty("type", var1_1.getValue().getClass().getSimpleName());
                    }
                    v6 = var1_1;
                }
                v4 = v6 instanceof NumberSetting;
            }
            if (var5_4 == null) ** GOTO lbl90
            v7 = var1_1;
            if (v4 != 0) {
                var8_7 = (NumberSetting)v7;
                2627615866051661533L ^ var3_3;
                this.addProperty("defaultValue", (Number)var8_7.getDefaultValue());
                5071644972532713645L ^ var3_3;
                v8 = this;
                v9 = v8;
                5067735180393510732L ^ var3_3;
                v8.addProperty("min", (Number)var8_7.getMinimum());
                v8.addProperty("y,z", (Number)var8_7.getMaximum());
            } else {
                v4 = v7 instanceof BooleanSetting;
lbl90:
                // 2 sources

                if (v4 != 0) {
                    var9_8 = (BooleanSetting)var1_1;
                    2627615866051661533L ^ var3_3;
                    this.addProperty("defaultValue", (Boolean)var9_8.getDefaultValue());
                }
                v9 = this;
            }
            5538686520746565300L ^ var3_3;
            v9.addProperty("description", (String)var7_6);
            v10 = this;
            8514773072109921501L ^ var3_3;
            v11 = "hidden";
            if (var5_4 != null) {
                v12 = var1_1;
                v10.addProperty(v11, v12.isHiddenByDefault());
                if (!v12.getSubSettings().isEmpty()) {
                    var8_7 = new JsonArray();
                    v13 = var9_8 = var1_1.getSubSettings().iterator();
                    while (v13.hasNext()) {
                        var10_9 /* !! */  = (Setting)var9_8.next();
                        var11_10 = new JsonObject();
                        if (var5_4 != null) {
                            v13 = var9_8;
                            v14 = var11_10;
                            var6_5.doSetting((Setting<?>)var10_9 /* !! */ , v14);
                            var8_7.add((JsonElement)v14);
                            continue;
                        }
                        break block13;
                    }
                    455987383211461219L ^ var3_3;
                    this.add("subSettings", (JsonElement)var8_7);
                }
                v10 = var2_2;
                v11 = var1_1.getName();
            }
            v10.add(v11, (JsonElement)this);
        }
    }

    public debugdumpCommand() {
        block0: {
            long l = longValue ^ 0x39A9C61A06B4L;
            Setting[] settingArray = testCommand.getSettingArray_19();
            long cfr_ignored_0 = 0x6A37E681ABE61016L ^ l;
            long cfr_ignored_1 = 0x62D80D78995C3EDEL ^ l;
            super("debugdump", "description");
            Setting[] settingArray2 = settingArray;
            if (!Setting.isEnabled_2549()) break block0;
            testCommand.setSettingArray_19(new Setting[4]);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @CommandExecutor(subCommand={"language"})
    private void doVoid_1022() {
        block33: {
            block31: {
                var1_1 = debugdumpCommand.longValue ^ 138813086277057L;
                var6_2 = this;
                v0 = testCommand.getSettingArray_19();
                8086783536175153662L ^ var1_1;
                var8_3 = new File(JsonConfigurationUtil.CONST_4224, "en-US.lang");
                IOUtils.createFile(var8_3);
                var7_4 = new HashMap<String, ArrayList<E>>();
                this = new StringJoiner("\n");
                5273361696809349802L ^ var1_1;
                this.add("# categories");
                var5_5 = ModuleCategory.getCategories().iterator();
                var3_6 = v0;
                v1 /* !! */  = var5_5;
                while (v1 /* !! */ .hasNext()) {
                    var4_7 = var5_5.next();
                    3193004544218177566L ^ var1_1;
                    v2 = new Object[2];
                    v2[3 ^ 3] = var6_2.calcString_1033((INamed)var4_7);
                    v2[3 & 5] = var4_7.getDisplayName();
                    this.add(String.format("%s.name=%s", v2));
                    v1 /* !! */  = var5_5;
                    if (var3_6 != null) {
                        continue;
                    }
                    ** GOTO lbl56
                }
                this.add("");
                this.add("");
                this.add("");
                4523825148350298655L ^ var1_1;
                this.add("# panels");
                var5_5 = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getClickGuiHandler().getElements().iterator();
                while (true) lbl-1000:
                // 3 sources

                {
                    block34: {
                        v1 /* !! */  = var5_5;
lbl56:
                        // 2 sources

                        if (!v1 /* !! */ .hasNext()) break;
                        v3 = (ElementBase)var5_5.next();
                        if (var3_6 == null) break block34;
                        v4 = v3 instanceof PanelBase;
                        if (var3_6 == null) ** GOTO lbl87
                        if (!v4) continue;
                        v3 = var4_7;
                    }
                    var9_8 = (PanelBase)v3;
                    4822487589618911801L ^ var1_1;
                    v5 = new Object[2];
                    v5[2 & 5] = var9_8.getReferenceKey();
                    v5[3 >> 1] = var9_8.getDisplayName();
                    this.add(String.format("%s.name=%s", v5));
                    if (var3_6 == null) break;
                    ** while (true)
                    break;
                }
                var5_5 = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getHudHandler().getElements().iterator();
                while (true) lbl-1000:
                // 3 sources

                {
                    block35: {
                        v4 = var5_5.hasNext();
lbl87:
                        // 2 sources

                        if (!v4) break;
                        v6 = (ElementBase)var5_5.next();
                        if (var3_6 == null) break block35;
                        v7 = v6 instanceof PanelBase;
                        if (var3_6 == null) ** GOTO lbl130
                        if (!v7) continue;
                        v6 = var4_7;
                    }
                    var9_8 = (PanelBase)v6;
                    4822487589618911801L ^ var1_1;
                    v8 = new Object[2];
                    v8[3 & 4] = var9_8.getReferenceKey();
                    v8[5 >> 2] = var9_8.getDisplayName();
                    this.add(String.format("%s.name=%s", v8));
                    if (var3_6 == null) break;
                    ** while (true)
                    break;
                }
                this.add("");
                this.add("");
                this.add("");
                1851042856530784639L ^ var1_1;
                this.add("# screens");
                var5_5 = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getList().iterator();
                v9 = var5_5;
                while (true) {
                    v7 = v9.hasNext();
lbl130:
                    // 2 sources

                    if (!v7) break;
                    var4_7 = (ScreenUtil)var5_5.next();
                    4822487589618911801L ^ var1_1;
                    v10 = new Object[2];
                    v10[2 & 5] = var4_7.getReferenceKey();
                    v10[3 & 5] = var4_7.getDisplayName();
                    this.add(String.format("%s.name=%s", v10));
                    v9 = var5_5;
                    if (var3_6 != null) {
                        continue;
                    }
                    break block31;
                    break;
                }
                this.add("");
                this.add("");
                this.add("");
                4259109044251724320L ^ var1_1;
                this.add("# modules");
                var5_5 = JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getList_2().iterator();
                v9 = var5_5;
            }
            while (v9.hasNext()) {
                block32: {
                    block36: {
                        var4_7 = (IModule)var5_5.next();
                        v11 = var4_7.getName();
                        if (var3_6 == null) break block36;
                        7077870968230314467L ^ var1_1;
                        v12 = v11.equalsIgnoreCase("debug");
                        if (var3_6 == null) ** GOTO lbl325
                        if (v12) {
                            v9 = var5_5;
                            continue;
                        }
                        v11 = var6_2.calcString_1033((INamed)var4_7);
                    }
                    var9_8 = v11;
                    4822487589618911801L ^ var1_1;
                    v13 = new Object[2];
                    v13[3 >> 2] = var9_8;
                    v13[2 ^ 3] = var4_7.getDisplayName();
                    this.add(String.format("%s.name=%s", v13));
                    4895229603228715270L ^ var1_1;
                    v14 = new Object[2];
                    v14[3 ^ 3] = var9_8;
                    v14[3 >> 1] = var4_7.getDescription();
                    this.add(String.format("%s.description=%s", v14));
                    var7_4.putIfAbsent(var4_7.getDisplayName(), new ArrayList<E>());
                    ((List)var7_4.get(var4_7.getDisplayName())).add(var4_7);
                    var10_9 = var4_7.getSettings().iterator();
                    block5: while (true) {
                        v15 = var10_9.hasNext();
                        block6: while (v15) {
                            var11_10 = var10_9.next();
                            var12_11 = var6_2.calcString_1033(var11_10);
                            4822487589618911801L ^ var1_1;
                            v16 = new Object[2];
                            v16[5 >> 3] = var12_11;
                            v16[4 ^ 5] = var11_10.getDisplayName();
                            this.add(String.format("%s.name=%s", v16));
                            6840082378881123800L ^ var1_1;
                            v17 = new Object[2];
                            v17[5 >> 3] = var12_11;
                            v17[4 ^ 5] = var11_10.getDescription();
                            this.add(String.format("%s.description=%s", v17));
                            var13_12 = var11_10.getAllSubSettings().iterator();
                            if (var3_6 != null) {
                                v18 = var13_12;
                                while (true) {
                                    if (!v18.hasNext()) continue block5;
                                    var14_13 = var13_12.next();
                                    v15 = var4_7.deserialize(AnimationUtil.animationUtil);
                                    if (var3_6 == null) continue block6;
                                    if (var3_6 != null) {
                                        if (v15) continue block5;
                                        v19 = var4_7.deserialize(PacketLogger.packetLogger);
                                    }
                                    if (!v19 || var3_6 == null) ** break;
                                    continue block5;
                                    var15_14 = var6_2.calcString_1033(var14_13);
                                    4822487589618911801L ^ var1_1;
                                    v20 = new Object[2];
                                    v20[3 & 4] = var15_14;
                                    v20[2 ^ 3] = var14_13.getDisplayName();
                                    this.add(String.format("%s.name=%s", v20));
                                    6840082378881123800L ^ var1_1;
                                    v21 = new Object[2];
                                    v21[3 & 4] = var15_14;
                                    v21[3 >> 1] = var14_13.getDescription();
                                    this.add(String.format("%s.description=%s", v21));
                                    v18 = var13_12;
                                }
                            }
                            break block32;
                        }
                        break;
                    }
                    this.add("");
                }
                v9 = var5_5;
            }
            this.add("");
            this.add("");
            this.add("");
            3627926228804542463L ^ var1_1;
            this.add("# hud elements");
            var5_5 = JsonConfigurationUtil.jsonConfigurationUtil.getJsonElementManager().getCopyOnWriteArrayList().iterator();
            v22 = var5_5;
            while (true) {
                v12 = v22.hasNext();
lbl325:
                // 2 sources

                if (!v12) break;
                var4_7 = (HudElement)var5_5.next();
                var9_8 = var6_2.calcString_1033((INamed)var4_7);
                4822487589618911801L ^ var1_1;
                v23 = new Object[2];
                v23[5 >> 3] = var9_8;
                v23[3 >> 1] = var4_7.getDisplayName();
                this.add(String.format("%s.name=%s", v23));
                6840082378881123800L ^ var1_1;
                v24 = new Object[2];
                v24[3 & 4] = var9_8;
                v24[2 ^ 3] = var4_7.getDescription();
                v25 = this.add(String.format("%s.description=%s", v24));
                var10_9 = var4_7.getSettings().iterator();
                if (var3_6 != null) {
                    block9: while (true) {
                        v26 = var10_9;
                        block10: while (v26.hasNext()) {
                            v27 = var10_9.next();
                            block11: while (true) {
                                var11_10 = v27;
                                var12_11 = var6_2.calcString_1033(var11_10);
                                4822487589618911801L ^ var1_1;
                                v28 = new Object[2];
                                v28[5 >> 3] = var12_11;
                                v28[3 & 5] = var11_10.getDisplayName();
                                this.add(String.format("%s.name=%s", v28));
                                6840082378881123800L ^ var1_1;
                                v29 = new Object[2];
                                v29[3 >> 2] = var12_11;
                                v29[2 ^ 3] = var11_10.getDescription();
                                this.add(String.format("%s.description=%s", v29));
                                var13_12 = var11_10.getAllSubSettings().iterator();
                                v30 = var13_12;
                                while (true) {
                                    if (!v30.hasNext()) continue block9;
                                    var14_13 = var13_12.next();
                                    var15_14 = var6_2.calcString_1033(var14_13);
                                    4822487589618911801L ^ var1_1;
                                    v31 = new Object[2];
                                    v31[3 ^ 3] = var15_14;
                                    v31[2 ^ 3] = var14_13.getDisplayName();
                                    this.add(String.format("%s.name=%s", v31));
                                    6840082378881123800L ^ var1_1;
                                    v32 = new Object[2];
                                    v32[5 >> 3] = var15_14;
                                    v32[5 >> 2] = var14_13.getDescription();
                                    this.add(String.format("%s.description=%s", v32));
                                    v27 = var13_12;
                                    if (var3_6 == null) continue block11;
                                    if (var3_6 == null) continue block10;
                                }
                                break;
                            }
                        }
                        break;
                    }
                    this.add("");
                    v22 = var5_5;
                    continue;
                }
                break block33;
                break;
            }
            v25 = this.add("");
        }
        this.add("");
        this.add("");
        442921076165346958L ^ var1_1;
        this.add("# windows");
        var5_5 = JsonConfigurationUtil.jsonConfigurationUtil.getLinkedHashSetManager().getFeatures().iterator();
        v33 = var5_5;
        while (v33.hasNext()) {
            var4_7 = (Window)var5_5.next();
            var9_8 = var6_2.calcString_1033((INamed)var4_7);
            4822487589618911801L ^ var1_1;
            v34 = new Object[2];
            v34[5 >> 3] = var9_8;
            v34[5 >> 2] = var4_7.getDisplayName();
            this.add(String.format("%s.name=%s", v34));
            6840082378881123800L ^ var1_1;
            v35 = new Object[2];
            v35[3 ^ 3] = var9_8;
            v35[2 ^ 3] = var4_7.getDescription();
            this.add(String.format("%s.description=%s", v35));
            var10_9 = var4_7.getSettings().iterator();
            block14: while (true) {
                v36 = var10_9;
                block15: while (v36.hasNext()) {
                    v37 = var10_9.next();
                    block16: while (true) {
                        var11_10 = v37;
                        var12_11 = var6_2.calcString_1033(var11_10);
                        4822487589618911801L ^ var1_1;
                        v38 = new Object[2];
                        v38[2 & 5] = var12_11;
                        v38[2 ^ 3] = var11_10.getDisplayName();
                        this.add(String.format("%s.name=%s", v38));
                        6840082378881123800L ^ var1_1;
                        v39 = new Object[2];
                        v39[5 >> 3] = var12_11;
                        v39[2 ^ 3] = var11_10.getDescription();
                        this.add(String.format("%s.description=%s", v39));
                        var13_12 = var11_10.getAllSubSettings().iterator();
                        v40 = var13_12;
                        while (true) {
                            if (!v40.hasNext()) continue block14;
                            var14_13 = var13_12.next();
                            var15_14 = var6_2.calcString_1033(var14_13);
                            4822487589618911801L ^ var1_1;
                            v41 = new Object[2];
                            v41[3 >> 2] = var15_14;
                            v41[5 >> 2] = var14_13.getDisplayName();
                            this.add(String.format("%s.name=%s", v41));
                            6840082378881123800L ^ var1_1;
                            v42 = new Object[2];
                            v42[2 & 5] = var15_14;
                            v42[3 >> 1] = var14_13.getDescription();
                            this.add(String.format("%s.description=%s", v42));
                            v37 = var13_12;
                            if (var3_6 == null) continue block16;
                            if (var3_6 == null) continue block15;
                        }
                        break;
                    }
                }
                break;
            }
            this.add("");
            v33 = var5_5;
        }
        var5_5 = new FileWriter(var8_3, (boolean)(3 ^ 3));
        var5_5.write(this.toString());
        var5_5.close();
    }

    private static Throwable calcThrowable_38(Throwable throwable) {
        return throwable;
    }

    private static String calcString_1034(byte[] byArray) {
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

    private static String calcString_1035(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4616;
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
            debugdumpCommand.listOfString_1[n2] = debugdumpCommand.calcString_1034(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1279(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = debugdumpCommand.calcString_1035(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1461(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1275(long l, long l2) {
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
            case 0 -> 52;
            case 1 -> 51;
            case 2 -> 47;
            case 3 -> 44;
            case 4 -> 13;
            case 5 -> 23;
            case 6 -> 32;
            case 7 -> 21;
            case 8 -> 54;
            case 9 -> 42;
            case 10 -> 11;
            case 11 -> 22;
            case 12 -> 24;
            case 13 -> 63;
            case 14 -> 17;
            case 15 -> 25;
            case 16 -> 46;
            case 17 -> 0;
            case 18 -> 16;
            case 19 -> 59;
            case 20 -> 56;
            case 21 -> 20;
            case 22 -> 41;
            case 23 -> 10;
            case 24 -> 61;
            case 25 -> 57;
            case 26 -> 34;
            case 27 -> 45;
            case 28 -> 49;
            case 29 -> 40;
            case 30 -> 5;
            case 31 -> 3;
            case 32 -> 2;
            case 33 -> 37;
            case 34 -> 27;
            case 35 -> 19;
            case 36 -> 50;
            case 37 -> 33;
            case 38 -> 55;
            case 39 -> 38;
            case 40 -> 12;
            case 41 -> 18;
            case 42 -> 6;
            case 43 -> 58;
            case 44 -> 62;
            case 45 -> 48;
            case 46 -> 4;
            case 47 -> 31;
            case 48 -> 43;
            case 49 -> 36;
            case 50 -> 60;
            case 51 -> 35;
            case 52 -> 9;
            case 53 -> 15;
            case 54 -> 26;
            case 55 -> 53;
            case 56 -> 7;
            case 57 -> 39;
            case 58 -> 14;
            case 59 -> 8;
            case 60 -> 30;
            case 61 -> 1;
            case 62 -> 28;
            default -> 29;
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
        debugdumpCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1023() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001dZ\u001ax\u0012s\u0001@\u0018$\bg\u0011CS5\fo\u0017F\tx\u043f";
        objectArray[1] = "<\u0006rw:A9IB\u007fxM";
        objectArray[2] = "x\u00187c\"\td\u00025?8\u001dt\u0001~.<\u0015r\u0004$c1\f~D%$~9{\u000f=(>\bU\u000b#(";
        objectArray[3] = "Q&\u0017\u001a^\rZ)\u0006U#\u0015I.\u000f\u001c";
        objectArray[4] = "#\u0014\u0015(\f7?\u000e\u0017t\u0016#/\r\\e\u00110)H\u0001c\n6%\b\u0015(-'8\u0012\u001bh\u0019";
        objectArray[5] = Boolean.TYPE;
        debugdumpCommand.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "RYi(\u0003\u0019NCkt\u0019\r^@ e\u001d\u0005XEz(\u0018\u0001MG \u018f";
        objectArray[7] = "W\u001fu\u0015m]~&i\u000fo\u0001d2y\f$\u0010c!\u007fIy\u0016x's\tm]_6n\u0013c\u001dkh";
        objectArray[8] = "TkJ\u0004sIHqHXi]Xr\u0003ImU^wY\u0004hQKu\u0003\u0525";
        objectArray[9] = ";/\u001e\\\u000ea0 \u000f\u0013te#!\u001f\\Ba4";
        objectArray[10] = "\u0017UrJ_0>lnP]l$x~S\u0016}#kx\u0016K{8mtV_0\u001f|iLQp+\"";
        objectArray[11] = Void.TYPE;
        debugdumpCommand.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "8Dzdl~$^x8vj4]3)qy2\u0018n/j\u007f>XzdP~:Tx8Mn#Bt$y";
        objectArray[13] = "'\u0000U\u0002\u0011T,\u000fDMqM \u0003F\u0011";
        objectArray[14] = "\u000bV\u0015\u0015z[\u0007^\u0014^3S\u001bV\u0016\u0015WG\u0007W7YwQ\u000bM";
        objectArray[15] = "\u0018%G$\u00061\u0014-FoO9\b%D$+-\u0014$kx\u0013?\u0002";
        objectArray[16] = "9X3cI[5P2(\u0000S)X0cdG5Y\u001b!KY?Y*";
        objectArray[17] = "s3l\u0006bix<}I\u0003gs7y\u0013";
        objectArray[18] = ".\u0007 \u0011|Q0\u000f:^\u001bP!\u00147\u0004=V";
        objectArray[19] = "mu\u0015E\u0003;s}\u000f\na't`";
        objectArray[20] = "Jz9\u001dR'V`;AH3FcpPO @&-VT&Lf9\u001de<Pe\rVT&Lf9";
        objectArray[21] = "zqV\u0011y\u0002\u000fQ]\u001ehMrIN\u0019a\u0004\u001a";
        objectArray[22] = "4s+-jI?|:b\u0007I?a.";
        objectArray[23] = "2p! \bw9\u007f0odt7}2 H";
        objectArray[24] = "H\u0011\u001bk\u0013*C\u001e\n$x(W\u001d";
        objectArray[25] = "_1[7\u0017YC+Yk\rMS(\u0012z\n^UmUw\u0011IB%]z\u0000_\u001e\nrx\bIT";
        objectArray[26] = "8%\u001e-Tz3*\u000fb9~36;)\u000bc7*\u000b)";
        objectArray[27] = "EvGL8}YlE\u0010\"iIo\u000e\u0001%zO*I\f>mXbA\u0001/{\u0004Mr\u0007,mXaN\u0001/iHhE";
        objectArray[28] = "\t\u0002\r48l\fM=<z`4\u0011\u0012!sw";
        objectArray[29] = "Gd8@,/[~:\u001c6;K}q\r23Mx+@77Xzq\u0549";
        objectArray[30] = "\u001d3\u00009A\u0017\u0003;\u001av\f\r\u00191\u0003*\u001d\u0007\u0019&X\u001b\u0000\u0012\u000e\u001d\u0018\u000f\u001d\u000b\u000377*\u001d\u0003\u000e\u001e\u001f+\u001b";
        objectArray[31] = "O*N\u0018$.S0LD>:C3\u0007U:2E6]\u0018?6P4\u0007\u0496";
        objectArray[32] = "\u0016'\u000fAIM\b/\u0015\u000e4L\u000e/\u0017G-W\u0015(\u001cR";
        objectArray[33] = ";`F\u00072@'zD[(T7y\u000fJ,\\1|U\u0007!E=<GL!A!`D\u00077\\:vN^nb=|EF7";
        objectArray[34] = "b\u0017u\u0006\u007fO~\rwZe[n\u000e<KaSh\u000bf\u0006dW}\t<\u01d9";
        objectArray[35] = "\u0018h)o\u0014q\u0013g8 si\u0017{>lVx";
        objectArray[36] = "\nw\u0018\tOz\u0016m\u001aUUn\u0006nQDQf\u0000k\u000b\tTb\u0015iQ\u0485";
        objectArray[37] = "\u001dn8<(C\u0001t:`2W\u0011wqq6_\u0017r+<;F\u001b2*{tF\u0013r:~tf\u0013r:~\u0018W\u0001y";
        objectArray[38] = "g*w~=T{0u\"'@k3>3#Hm6d~&Lx4>#";
        objectArray[39] = "\u0004!~:G7\u001a)du!#\u001d(E:\u0019";
        objectArray[40] = "\u001b3s;f\u000e\u0007)qg|\u001a\u0017*:vx\u0012\u0011/`;u\u000b\u001doa|:\u000b\u0015/qy:+\u0015/qy\\\u001a\u001a%xpf9\u00152q";
        objectArray[41] = "~D\u001aM\u0012*b^\u0018\u0011\b>r]S\u0000\f6tX\tM\u0001/x\u0018\u001b\u0006\u0001+dD\u0018M\r0uC\u0011\u0006N\u0012~R\b\u000f\u0005\u001cpB\u0018\u0004\u000f-h";
        objectArray[42] = "I+\u0007[\btU1\u0005\u0007\u0012`E2N\u0016\u0016hC7\u0014[\u0013lV5N\u02f4";
        objectArray[43] = ".bsO&\u0002[Bx@7M:LsK3\u0017N";
        objectArray[44] = "P\u0014I4z'L\u000eKh`3\\\r\u0000yd;Z\bZ4i\"VH[s&:J\u0002\u0000R}6w\u0007@~d7M$Oim";
        objectArray[45] = "\u0018p\u001agl-\u0004j\u0018;v9\u0014iS*r1\u0012l\tg\u007f(\u001e,\u001b,\u007f,\u0002p\u0018gv-\u0013,5<z\u001d\u001bg\u0010,p,";
        objectArray[46] = "J\\#lffVF!0|rFEj!xz@@0l}~UBj\u0151";
        objectArray[47] = "'\u000b?CvX;\u0011=\u001flL+\u0012v\u000ek_-W-\u0019mA;W\u0011\"QY!\u0015+";
        objectArray[48] = "R&V]\u0016\u0014N<T\u0001\f\u0000^?\u001f\u0010\u000b\u0013XzW\u0016\u0005\u0015H&T]-'X5E\u0006\u0016\u0004~;_\u0015\r\u0006H&P\u0011\b\u0004";
        objectArray[49] = "/_ G$G3E\"\u001b>S#Fi\n9@%\u0003!\f7F5_\"G\u001ft%L3\u001c$W";
        objectArray[50] = "'QAcS\u001d;KC?I\t+H\b.M\u0001-MRc@\u0018!\r@(@\u001c=QCcL\u0007,VJ(\u000f%'GS!D";
        objectArray[51] = "\\\u001fZYC}@\u0005X\u0005YiP\u0006\u0013\u0014]aV\u0003IYXeC\u0001\u0013\u048f";
        objectArray[52] = "\u0002ji>\u0012\u0013\u001epkb\b\u0007\u000es s\f\u000f\bvz>\u0001\u0016\u00046m\u007f\u000e\u0000\u0004\u007f Z\u0013\t\u0003[a~\u0006\u000f\nm|q\u0014\u000f\u0002v";
        objectArray[53] = "su\u001bbJl\u007f}\u001a)\u0003dcu\u0018bjp\u007ft";
        objectArray[54] = "0S\u0000Y18,I\u0002\u0005+,<JI\u0014,?:\u000f\u0004\u0018. >O\u0003Y\u0000\"2L\u0006\u0019'\u0000>O\u0006\u0010&?";
        objectArray[55] = "unJ\u0001p\ritH]j\u0019yw\u0003Lm\n\u007f2N@o\u0015{rI\u0001C\u001aih_Na\fYs@Bc\u0016~";
        objectArray[56] = "FO-^t=3o&QerNw5Vl;&";
        objectArray[57] = "==\u0014\u001cg4#5\u000eS/49?\u0016\u0014&/y\u001f\r\u0013:4:9\u0010";
        objectArray[58] = "l\n?b\u0010zp\u0010=>\nn`\u0013v/\r}fV;#\u000fbb\u0016<b!`n\u00159\"\u0006Kb\f9";
        objectArray[59] = "&\u0019<\u001b8|:\u0003>G\"h*\u0000uV%{,E8Z'd(\u0005?\u001b\tf$\u0006:[.\\=\u00027F";
        objectArray[60] = "\u000bMX\u001dD}\u0015EBR.i\u0015I";
        objectArray[61] = "q\u001fdC$Mr\u0013w\fCWh\nsL~";
        objectArray[62] = "Cf\u0006m]T]n\u001c\"<CCb\u0013x\u0000";
        objectArray[63] = "d\u0012\u001fu1Kh\u001a\u001e>xCt\u0012\u001cu%Pu\u0018\u00136xnt\u0012\u001c\f$Ms\u0018\u0000";
        objectArray[64] = "\u00156{\u0001og\t,y]us\u0019/2Lr`\u001fjp@zu\u0013*{\u0001Q}\u001d#y]";
        objectArray[65] = "[\u000593[)G\u001f;oA=W\u001cp~E5Q\u0019*3\u0470";
        objectArray[66] = "FT\u0005\u001c3lZN\u0007@)xJMLQ.kL\b\u000e]&~@H\u0005\u001c\bUFA";
        objectArray[67] = "x1V\u0004_\u0014\r\u0011]\u000bN[l\u001fV\u0000J\u0001\u0018";
        objectArray[68] = "0\u0018\u0003{Fp5W\"h\u0001m?\u000b";
        objectArray[69] = "\u000bRQNIw\u000fET\u0011w8\u0013V\u0014\u001dw}\u0005\u0007Y@\u0007z\u0005P\u0002pGz\u000eMW\u001c\u0015~VYh";
        objectArray[70] = "{8P\u0019\u000b&i?\u0001\u0013qvg;-\u0016\nan.\u00101\u0018|gG[\u001bA(:7\\\u001b\u0016s\n";
        objectArray[71] = ".\u000e*t,d\u007fAk\u0015\u052e\u0000 G.+*8}\u001b+q\u0011";
        objectArray[72] = "d\u0001fMeBm\u0014f\t\u001b\u0015i\u0002ZP`\u0002`\u0017gwr\u001fi~,]+K4\u000e+]|\u0010\u0004";
        objectArray[73] = "\u001bJ,t\"0\tM}~X`\u0007I[s=bj\u000fq*i?\u001a\bq}2\u000f";
        objectArray[74] = "\u0018\u000fE*<0D\r\u001az\u0004#\u0013O6*\u007f'\u0004R\u0002;e+\u00183@+4}NCG+c&~";
        objectArray[75] = "#\u001f/\n/~rPnk\u0103\u001a.\u0016o\u0017jyt\u00004\u001b\u0012";
        objectArray[76] = "Vj==`hAx*#\f\u00a5.{.5~>\u0014l<\"`";
        objectArray[77] = "l7\u001b2k\u001a3p\u0015?$h:c\u0015\u0011x\u0001)s\u00132nh9e\u0005e)T,l\u0019d\u0015";
        objectArray[78] = "V:>\u0005\u0017}\u0011z \u0007'\u00b1/9!\u0004Cr\u0010~a\u001aA";
        objectArray[79] = "\u001c\u000b<G\u0007XG\b Zb\u0499!\u0012%F\u001e\u001d\u0019\u001b0FZc\u001b\u001ej\u0007R\u0013\u001c\u001e=\\b";
        objectArray[80] = "b~\u001b7XUb$H$Ld4)\b\u0004N\u00052?\u00196*]`*D&\u0015Z9<\u0015)*";
        objectArray[81] = "0\u0006 wQJ%\u000f<vm\u0018;\u0017\u0001$\u0006\u0016\\Tpq\u0014\u000f&\\,+\u0015\u0017\\]q*\u0017I0\u000fur\u0003v";
        objectArray[82] = "W\u0002\u0001b\u000f|\n\u0006\u0010}7\u0501mD\u0002{Q\u007fS\u001d\u001fv\n\u0000";
        objectArray[83] = "K^@A\f|\u0014\u0019NLC\u000e\u001d\nNg\u0015k\u0017\u000eT@>g\u000e\u000e2\u0015Ha\b\u0015\u0003\u0015\u00122\u001b\u00012\u0015Nb\u0017YM\u0011\u001f4\n\u001b2";
        objectArray[84] = "N/R7\u000b\u0002\u0010;\u0005<0\u0535r|^bH\u000eM|]d[n";
        objectArray[85] = "\tbt8pnY,6/\t;T~\u0010-n*Uh4&\thT\"ygyoTu\"W83Gs1mm8Q~Hg45B-$50mV\u0012";
        objectArray[86] = "\u001ej_o\u00191\u0017>]hr \u00186Y:50qiY5\u0014!O0D8O^\u001ej_o\u00191\u0017>]hr";
        objectArray[87] = ";\u0002\f@+\n;X_S?;mU\u001fv8@z\\\nK\u001fRgUc\u00005\u000b3\b\u0013\u00075\\h8";
        objectArray[88] = "aE9J}.1\u000b{]\u0004{<Y]_cj=OyT\u0004(<\u00054\u0015t/<Ro%>~`\u00045U9~7_\u0005\u00159u*\niG=->5";
        objectArray[89] = "h\\)-\u0019\u007fo\\~v)s5t~cDu\u0019Ybq)5>\u0000(,Y2>Ws\u001c";
        objectArray[90] = "\b820\u0012k\n{'o\u007f<\u0019~\u0013<\u0003>\u001be\"4\u0012(tn39EoH{:%DS";
        objectArray[91] = "tW@$%@sW\u0017\u007f\u0015^)A\u0015|i0tW@$%@sW\u0017\u007f\u0015\t'D\u000f|+Z VAm\u0015\n\"\u000bA%e\r\"\\\u001a\u0015";
        objectArray[92] = "a\u001e\nf\u0018'0QK\u0007\u03edCa\u001e\nf\u0018'0QK";
        objectArray[93] = "qt\u0003F\u000eJcsRLt\u001amwyA\b\u0018olHYt\t:aWEL\u000byt\b(";
        objectArray[94] = "W\u0003\u001d_c%\n\u001bEN\u001b3nFI\u001f*/\u001eAIHq\u001fT\u0010\u0015\u001e+oS\u0010BE\u001b";
        objectArray[95] = "j3\u001aO_\f7s\u001aQ\u001b0=t\u0001X'\tmd\tXI\noj\u001cA'\tnr\u0014E\u001bT.r\n\u0001'";
        objectArray[96] = ":H\u001c\u0010\u0012CaK\u0000\rw\u04dc\u0007\u000b\u0007\u001f\f@{V\u0003\u000e\u0013x6AF\u000e\u000eDf\u000f\u0004\u0019wH:V\u0000^\u001b\u001a>\u000e\u0014a";
        objectArray[97] = "Z\u0015 \b3[^\u0002%W\r\u0000\\\u0017b[\r[\u0005\u0017c\ta\t\u0001Ow6";
        objectArray[98] = "[rS%4>\u0001(\u0014>T6]`SB?<\f(];0;Lh/";
        objectArray[99] = "C\u000b?l\n\u0012E\u0018>ksMX\u0005+8\u000fK^h:3\u000fKD\u0006`iHP$";
        objectArray[100] = "\u000f{El)B^4\u0004\r\u0538&]:S|m\u001c\u001ec[`y";
        objectArray[101] = "B0/\u0002Lq\u0013\u007fnc\u0299\u0015\u0010-<\\\u001deK9c\u0005";
        objectArray[102] = "\u000b{BCh\u001f\f{\u0015\u0018X\u0015\\o\u0016\u001b3\u00021v\u0014\u001f(\u0003_oL\u001b9oPq\u001f\u00024\u0001I)\u001b\u0013XU]'CB(R]p\u0018r";
        objectArray[103] = "\u001a+\u0000,|5\u001c&\u0014m\u000e7\u001a<>-r9\u0010&\u0002U5%\u0015&\u0006kl8\u0018}yl56G+Fkl \u0016$y";
        objectArray[104] = "1T4<SSk\u000es'3]3M\u000e6CAZ\r59UBdT(4\u000e=";
        objectArray[105] = "\u0005\u00195]\u00191\u0001\u0018\"\u0018#\"\u0016\u000f\u0003\u0003X5\u001f\u001a>$J(\u0016su\u000e\u0013|K\u0003r\u000eD'{";
        objectArray[106] = "V\u0005/Lh\\\n\u0007p\u001cPO]E\\@+XTPag9E]9*M`\u0011\u0000I-M7J0";
        objectArray[107] = "(yX\u001e*,$8T\f\u0010?\"(X\u0012}\u001a9!\\n)86z]\u001er,i#1Um6>:\u000f\fp;eE";
        objectArray[108] = "\u001byVy\u001aG\u001d~\u000f wH\u000eyk(\u0019J\u0019hW.\u001ad\u000et1\u007f\u001b\u0017R5Ax\u001b@\t\u0005";
        objectArray[109] = "##7R%)!`\"\rH~2e\u001b^-|_#1\u0007y!/$1P\"\u0011";
        objectArray[110] = "Npz\u0006\u001cD\\}|QmS\\e\u001cP\u0003QKt V\u0000\u007f\\hF\u0007\u0001\f\u0000)6\u0000\u0001[[\u0019";
        objectArray[111] = "\\\u001d\n\u0012{\u001e\n\u0006\u0004\r#\"\b\u000e\u001a\u00139\"_\u0018PEsRX\u0018\u0007\u001eC\u001b\f\u000b\u001f\u001d}H\u000b\u0019Q\fC\u0012X\u0013\u001aK/@\\K\u000et";
        objectArray[112] = "R\tc\u000b\u0014\u001eG\u0000\u007f\n(KR\u000e\u000fZD\u001e\u0006\u0010vUC^Fb4LJDA\\mQG\u001f>";
        objectArray[113] = "7w\u0018C?\u007f4:P\u001b-\u001ee,\u000f\u0007=\u001e>u\u000f\u0006orlqW\u0012P";
        objectArray[114] = "\u001dmx9:\u0006ZfcaQ\u04cdafbikD]skujx";
        objectArray[115] = "c66EENcleVQ\u007f5a%sZ\u00041v8GK\u001e=jY\u0005[Ok<)\u0002[\u00180\f";
        objectArray[116] = "\u0017M\u001fl+5H\u0019\u0013kjOH\u0018\u001cO.(H*\u0019l)\"TuZg?)VE_<+&CuZ2%pA\u0014Y\u007fm(Su";
        objectArray[117] = ";o>%\u0016\u0000*h~fh\u000f&u[q\u0014\u001c*oogh\f e: T\u0019)y;\u001c";
        objectArray[118] = "m(0\"'a0,!=\u001fr:)\u00024dv-46%~z1Ut5/,g%s5xwW";
        objectArray[119] = "9\rR\b\"/gNI\u000fK/?\u0017C1q%fC\u001eAv%1\u0018.";
        objectArray[120] = "\bs\u0012t\u0014\r\u000b&@\u007fzX\u0014dn`\u0001\\\u0003yZq\u001bP\u001f\u0018\u0018aJ\u0006Ih\u001fa\u001d]y";
        objectArray[121] = "uo}=\u001e|qnjx$ofyKo_kqd\u007f~Egm\u0005=n\u00141;u:nCj\u000b";
        objectArray[122] = ">Ay\u0001Y\u0005d_=\u0018h\u0011cR\u0005\u0007\u000e\u001fkS%fY\u001fqO9\\\f\u0014gB@";
        objectArray[123] = "\u0013Q\u0004CpP\u0015\f\u001aF\u0010-pTX\u0014v\u0013\bAQ\u000b/n";
        objectArray[124] = "R`/YO\u0012U{:\u0012q\u001cWl_B\u0017J\n{%I\u0011\u001eP\u0000o\u0015\u0016\u000f\u0004l=\u0011N\u001b;";
        objectArray[125] = "\u0000\u00115wpu\u000eN6n\u0015n\u0002{4ntt\n rx%#UPuxrxe";
        objectArray[126] = "z;jP\fd'?{O4w-:JBPe-F\u007fG\b 2?p@H`@";
        objectArray[127] = "\u0005\u00036DjrTLw%\u00a3\u0016\u001c\u001ezY6{\u0015\u0012.OW";
        objectArray[128] = "\u0012U.I\u0010UOQ?V(FET\u001c_F@UL,lAMUEPYD\u0015\u0010Z)VCUP(";
        objectArray[129] = "!R\u0015F#\u0012{DNJ[\u001e*VfW2\r:PEA[\u0016$D\u0015Ce\u00107E\u0012:";
        objectArray[130] = "3*\u0017_t\u0019gh\u0018\u000b~dEI;!\u0018]2n\u001d\u0019b\u0002fb\u001aX";
        objectArray[131] = "%\u001el\u0002x4#\u00195[\u0015;0\u001eG_n,9\u000bzx|10b1R%em\u00126Rr>]";
        objectArray[132] = "wspq\u0010Z'=2fi\u000f*oL$\u0005Vw3<#\u0005\u0001,\u0003&xVW=y-~\u0002\rF3qy\u0013Y*au!\u0007f";
        objectArray[133] = "!_.\u001bmZ4V2\u001aQ\u00071Y8H-\u000174)C-\u0001-Zs\u0019j\u001aM";
        objectArray[134] = "\u0000#\u001c\u0019JBQl]x\u00a3&\b3\u0005B\u0017\u0018\u000en\u001bGw";
        objectArray[135] = "/\u0002s\u0001\u0012yt\u0001o\u001cw+\u0012Ev\u0011\u000bz+Jr\u001f\u0011B,\u0018t\fO{#\u001cz\u0016w";
        objectArray[136] = "0tT\u0011 Tm(QK\u001b\u0102U FC!Pi5O_ l";
        objectArray[137] = "]#\u0012k\u0002PBr\u0007.>PZb+<wB\\s\f.>CK\"R GLLb\u0012RUD\u001b&\u0018+ZC[fj9R\u0014\u001fl\u00136UT_\u001e";
        objectArray[138] = "j\u0010\u0016\fa>4\u0004A\u0007Z\u023dVC\u001aY\"2iC\u0019_1RfA@\u001ce>4E\u0018\bZ";
        objectArray[139] = "))wtT\u001b< h-)\u00021|`{U\u00047\u0011qpU\u0004-\u007f+*\u0012\u001fM";
        objectArray[140] = "sy\u001f\u001a\u0003,o;\u000e\u0013b}dw9\u0019\u000fwdm\b\u0006b~bgNA^kk{O}";
        objectArray[141] = "0H\"Pt\u000emL3OL\u001dgI\u0007V&)gI J*\u001dq50@ H6\t%I<I\n";
        objectArray[142] = "Z\u001c$T\u0018c\u000fC5X\u0001\f\fL-D\u001ae\u001fL\u0010X\u0006p\nQ\u000fH\u001bpc\u0018wE\u00052\u001c\u001c&\u0013\u0018pc\u001a6K\u0006s]C+F]\fX\\)O\u001f2\u0001A$\u0014``\bMq\u0015\\u\u0001Qp)";
        objectArray[143] = "4\u000f\\@CZ+^I\u0005\u007fM#N$\u0012\u0013\u001ev@]\u001d\u0014^62O\u0015C\u001a<K@\u0012\u0003ZN";
        objectArray[144] = "/x>\ti8(c+BW6*tNB;ow(>E;8,\u0018~E0%yt,Ah1F";
        objectArray[145] = "\b;H\u0005WJ\u0001.HA)\u001d\u00058~\u0010L\u001fh~TI\u0018B\u0018yT\u001eCr";
        objectArray[146] = "|d{K%lnc*A_<`g\u0011H#/l}%^_?fwp\u0019c*okq%";
        objectArray[147] = "\u001f,R!\nONc\u0013@\u0155+\b:^|\\UO1E$7";
        objectArray[148] = "\u0018\u0000;qz[E\\>+A\f\u0010D\t+ \b\u001ew?.\u0001\n\u001bT&\";c\u0007J)( ]\u001b\b8!A";
        objectArray[149] = "x;\u001f.(\u001ew?\u00114\u0010N*4%/h_<5\u0005)}KFf\u001d3l\u001f\u007fi\u0019=v've\u0019(/K$aA<\u0010";
        objectArray[150] = "]\u0011#{\u001a(\u0001\u0013|+\";VQG{^(ZKsm\"8PA&*\u001e-Y]'\u0016";
        objectArray[151] = "#?\u0014B(%?aE\u0007\u0017s0x3^zy0b\u0002A\u0017p6hD\u0006+e?tE:";
        objectArray[152] = "\u0006\u007f?d-\u0007\u0001|djl=E-%g4GR\u0006;|\u0013@[$\\q9\u0001\u00072%~>AG@7vi\u0005M98q)E?";
        objectArray[153] = "LmN\ba\u0013\u00139B\u000f i\t2p\u0012x\u000fu?TV.\u0012\u000f4R\u0002tiLjBVp\bO'\n\u000ebiEhU\u0013 \u0005\u0017l\r\u0007\u001f";
        objectArray[154] = "=, m\u0016K:,w6&V~=y8]zh&w&Kpn;}\\\u001cW7q ,\u001bW`*\u0010g[Ya?.>FT:@";
        objectArray[155] = "fJ`\u001c?\u0011tM1\u0016EAzI\u001d\u001f>EmT)\u000e$Iq5k\u001eu\u001f'El\u001e\"D\u0017";
        objectArray[156] = "m:\u0001$\u0003\u0017n8\u000f1\u001ay2c\u0014K_G>k\u000e%\\E0~\u0017K";
        objectArray[157] = "\u001c?\u001126lG<\r/S\u0119!\u007f\u001b-l;Q$\u000fr5";
        objectArray[158] = "\fm$\u0013\u000b0\u0019d8\u00127m\u001bK-QK}`=5KQs^d(F\n\f";
        objectArray[159] = "I\u000b\u007fQn1M\nh\u0014T\"Z\u001d^\u0003(1V\u0007j\u0015T!\\\r?Rh4U\u0011>n";
        objectArray[160] = "06c&\u0000\u007fcai&ey?vY9\u000b{(ge?\bU?{\u0003n\t&c:si\tq8\n";
        objectArray[161] = "|@VQ/-nMP\u0006^:nU&\u000b%-g@\u001b,70n)P\u0006nd3YW\u00069?\u0003";
        objectArray[162] = "I@(Di\u0000\u0014\u0000(Z-<\f\u001a\u001bsMg\f\u00075P~<J\u0011d\u0007!LM\u00113\\\u0011";
        objectArray[163] = "\bK\u0003V\u0006MX\u0014WHYw\u00c7z\u0002XYF\u0001\n\u0005X\u000e\u001d";
        objectArray[164] = "+Ji`9\"vNx\u007f\u00011|K^\u007fe\u0005l]Lv}\"pQx`\u00012z[-'='sG,\u001b";
        objectArray[165] = "o\u0000=\u0002\u000elmC(]c;~F\u001b\u0006\u0018,wS&!\n1~:m\u000bSe#Jj\u000b\u0004>\u0013";
        objectArray[166] = "3W\u0005gVAn\u000b\u0000=m\u0016;\u0013<$\u00019?\t\u0010=\u0000\u0003V\u0011G3\u0015Fo\r\u0019bPy";
        objectArray[167] = "\u0005\u000fk*\u001aAX\u000bz5\"\\D2t=NPY8d\u001dOSV\u000fq-\"\u0006B\u0010s.\u001c__\u001d(Q";
        objectArray[168] = "0G\u0017O5\tb@\u0014NN\u00053E7\u0012+\u0012:T*\u001a+\u0007^\u0003\u0000C\u007fZ.\u0004\u0000\u0014$j";
        objectArray[169] = "\\h^#\u0016\u0000\\2\r0\u00021\n?M\u001f\rT\bR\u000b5T\u0000U\"\f5\u0003[e";
        objectArray[170] = "!1&m\u001f3|57r' v0\u0014w\\7\u007f%)PN*vLbz\u0017~+<ez@%\u001b";
        objectArray[171] = "9+'EJ6d/6Zr%n*\u001fW\u0017'\u0003l5\u000eCzsk5Y\u0018J";
        objectArray[172] = "=r\u0005z*yglAc\u001bm`aytkch`Y\u001d*cr|E'\u007fhdq<";
        objectArray[173] = "LF]\u000e\u0007)\u0013\u0001S\u0003H[\u001a\u0012S(\u001e>\u0010\u0016I\u000f52\t\u0016/Y\u0015kDO_^\u0015<\u001f\u007f\u0016_\u0015>K\u0000\u0012\u000eC#\t\u007f";
        objectArray[174] = "LD\u001aKB=B\u001b\u0019R'3E\u0019gIA7Y\u0019\tP\u00193Hu\u0002\u0019Z9L\u0012\fFY )";
        Object[] objectArray2 = objectArray;
        objectArray[175] = "\u001bI\u000bq&\u0007K\u0007If_RFUod8CGCKo_\u0001F\t\u0006./\u0006F^]\u001e0\u0003Q\u0001\\q9WS\u00067.b\\P\u0006[|f\u0004D9";
    }

    private static Class calcClass_916(long l, long l2) {
        Class<?> clazz = null;
        int n = debugdumpCommand.calcInt_1275(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            debugdumpCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2748(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2749(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2750(long l, long l2) {
        int n = debugdumpCommand.calcInt_1275(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = debugdumpCommand.calcClass_916(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = debugdumpCommand.calcClass_916(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = debugdumpCommand.calcField_2748(clazz3, string2, clazz2)) != null) {
                    debugdumpCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = debugdumpCommand.calcField_2749(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        debugdumpCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = debugdumpCommand.calcClass_916(1255709526456877L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2748(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2749(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2750(long l, long l2) {
        int n = debugdumpCommand.calcInt_1275(l, l2);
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
                clazz3 = debugdumpCommand.calcClass_916(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = debugdumpCommand.calcClass_916(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = debugdumpCommand.calcMethod_2748(clazz, string, clazz2, n2, classArray2)) != null) {
                        debugdumpCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = debugdumpCommand.calcClass_916(1255709526456877L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = debugdumpCommand.calcMethod_2749(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        debugdumpCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = debugdumpCommand.calcClass_916(1255709526456877L, 0L);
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

    private static MethodHandle calcMethodHandle_916(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cc' || c == 'S' || c == 'Q' || c == 'y') {
                field = debugdumpCommand.calcField_2750(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'S' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = debugdumpCommand.calcMethod_2750(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1280(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = debugdumpCommand.calcMethodHandle_916(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1462(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_1760(int n, long l) {
        CallSite callSite = siteCS_1760;
        if (callSite == null) {
            callSite = siteCS_1760 = debugdumpCommand.calcCallSite_1461(MethodHandles.lookup(), "h", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_1763(int n, long l) {
        CallSite callSite = siteCS_1763;
        if (callSite == null) {
            callSite = siteCS_1763 = debugdumpCommand.calcCallSite_1461(MethodHandles.lookup(), "h", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(debugdumpCommand.class, "calcObject_1279", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(debugdumpCommand.class, "calcObject_1280", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

