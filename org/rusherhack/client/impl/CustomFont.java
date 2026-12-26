/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.NameFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ModeSetting;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.impl.BigIntegerUtil;
import org.rusherhack.client.impl.ModuleCommandUtil5;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.FontPathData;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil2;
import org.rusherhack.client.impl.render.LinkOptionUtil;
import org.rusherhack.client.impl.render.StringData;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CustomFont
extends ToggleableModule
implements Fonts {
    public static final NumberSetting<Integer> CONST_1194;
    public final BooleanSetting booleanSetting;
    public final BooleanSetting booleanSetting_1;
    private final NumberSetting<Integer> numberSetting;
    public static CustomFont customFont;
    public final BooleanSetting booleanSetting_2;
    public final BooleanSetting booleanSetting_3;
    public final BooleanSetting booleanSetting_4;
    private static final boolean CONST_1201;
    public static final NumberSetting<Float> CONST_1202;
    private final BooleanSetting booleanSetting_5;
    private final NullSetting nullSetting;
    public final BooleanSetting booleanSetting_6;
    private final BooleanSetting booleanSetting_7;
    private final ModeSetting<StringData> modeSetting;
    public static final NumberSetting<Integer> CONST_1208;
    public static final NumberSetting<Float> CONST_1209;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private static boolean calcBool_37(String string) {
        boolean bl;
        long l = longValue ^ 0x557860BC0AB9L;
        try {
            Class.forName(NameFix.fix(BigIntegerUtil.calcString_158(string)), (3 & 4) != 0, CustomFont.class.getClassLoader());
            bl = true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return (2 & 5) != 0;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        CustomFont.longValue = VectorUtil.calcUtil3_2(-4084474772537317715L, -2418916474434407941L, MethodHandles.lookup().lookupClass()).calcLong_10(864272168678L);
                        var20 = CustomFont.longValue ^ 4761054162057L;
                        CustomFont.listOfObject = new Object[125];
                        CustomFont.listOfString_2 = new String[125];
                        CustomFont.doVoid_400();
                        CustomFont.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[24];
                        var16_4 = 0;
                        var15_5 = "\u00f2\u00b0\u0090\u000e#H\u0003&9\u00df\u00b2\u00931[\u00e2\u00ec\u0010\u0002\u00d3iT\u0011\u00b5\u00e3\u00ba\u00f9WB\u00ee\u0018\u00bb\u00ef\u00cb\u0010D\u000fX\nhs\u00b5\\\u00d2\u0003\u0006\u00a1\u00958GqH\u00a8Ol\u008cpH\u0094\u0016\u00a9\u00b3\u00e9s\u00b1\u00c8-\u00c5\u00a3e&+sd\u00d0P\u0011\u00a2\u00a1\u0012m\u00fd\u0001\u00cc\u00a8\u00a4\u00d7:F\u00f6\u00acV\u008d\u00ef\b|\u00af\u00a5T\u00e6v-\u0015\u0091\u00c2\u00c7\u0091^\u00c98sn|G\u00d7C\u00efg\u00aa\u00d6\u0099\u00cd\u00d4\u00d5\u0010m\u009a\u0013V\u009dS\u00e7i{Gi\u00b1.kJ:($\u00fbmc\u00a6\u0090\u00b4P\u00e8\u00d7\u0092\u0083\u0097q\u00be\u00afr\u00b8\u0084\u00ac\u00ef\u0005\u008f\u00f10\u0016^zA,\u0081\u00e9qy\u00d3Nk\u00b4\u00c0\u00fe\u0018\u00d6\u007f\u0006\u00f2A]h\u0013,~\u0092\u008d\u0003\u009e\u0013\u00c8\u00e7\u00b7\u00cc\u0000\u000f/t\u00fc\u0010\u0002>\u00e52\u00d1\u00e0ZD\u00f3\u009c\u00f9\u00e5\u00c8q\u00fd.\u0010_\u00deOWS\u00caHcf\u00d5\u00ea.\u00d9\u0007\u0098\u00f3H\u00f4+\u00e0I\u00004Y A\u0084\u00e3r\u00a6\u0007\u00f1\u00fbL\u001e\u00c7\u00eb\u00c7\u00cax\u0082\u009a\u0087U\u00e9\u00b7\u00a6-\u00cc\u0003\u00b4/\u00cd\u00c9%\u00a1-\u00a2=\u0011laQ\u0080X\u00bc\u00e4)q\u001b\u0019\u00b1\u00e2{\u0019\u00fa\u00de\u00fd\u001d\u00af\u00e1mF\u00a1&?\u0006\u00daS(\u00fbq\u0014\u00df\u00c7\u001d\u0010\u008c\u00c1\u00c5\u00b0\u00c9-+\u0010j[f\u00c7\u009b\u00a4k\u00ff\u00e2\u00bb>\u0011t\u00abLLD\u00ee\u00d7\u00d2\u00bb\u00a6>\u00cf\u00f9P\u00d73\u00fc\u00a6\u000bo#j\u00f2\u00ca\u00d5\u00ca*\u00e29uXV\u001d\u00f6\u0016\u00f7\n\u00e3=d{\u009b\u001c\u00cf\u008f\u00d2\t\u00ae\u00ed\u00d2\u00c5\u00a5]{\u00a1\u00ae\u00d9\u000bE\u00d5\u00f5\u0014\u00ac\u0084\u00f8k\u00ed\u0004\u007f\u00e2\u00d9\u00cc\u0017\u0089\u00c66\u00cdaP\u00a6\u0084\u00d0f\u008er\u009d\u00bdV\u00034\u0098V~aP\u001c\u0096\u00f0$\u0088\u00ce\u00fb\u0082\u000f\u00b6\u00b6T\u00f1v\u009e\u00fbUrYG\nc\u0086\u009d\u00bfz\u00af|\u009e\u00b9\u0014J&\u0081\u00fc\u0003\u00b6I&\u00bc!K^\u009f\u0003T\\\u00b6#\u00af\u0016\u00a3+\u0015z\nf\u0089\u0099\u0099J\u0081A\u007f\u00ab\u008b\u00f5\u0096\u00f6oe\u00b0S\u0000Z\u009f4\u00bfU\u00b1\u0018\u000b\u00c6\u008a\u0016\u00bcJ\u0018\u00bf\u00ce\u00a4\u00adZB\u0015N\u008e$\u001cu\u00c4\u008eP\u007f`@?\u00d7\u0011\u00cd\u009c]\u00f9\u00a4g\u00bc\u00cbq\u000b\u00cd:[\u00e6+\u00cb\u00b3u}q\u00b7\n\u0096\u00f4\u0084\u00d2\u00c0\u00cc\u0082\u00be!\u00c5RM5Q\u00f3\u001bo\u00eb`\u00b6\u000b\u008d\u0089\u0001D\u008e=aCF`\u0000\u0001j\u00e8\u009c]A\u001a\u0010c\u0095\u00b1X\u00bb\n\u001c\u0001D\u0003\u001c\u0005n[A\u00ec\u0018\u00af\u00b3\u0092\u00cdc\u00a7\u0098Q\u008fK\u00e9\u00a1\u00da\u0015(p\u0082;\u00e3\u0006r$Cg\u0010\u0010\u0094\u00fd\u001b\u0019\u00fe\u008e\u00930\u00ba(\u00f6\u008e\u00005\u00e2(^\u00ca\u001e\u00ed`\u001f\u001c\u007f\u00b6%B\u00b9\u007fo$:\u00db\u00b8u\u00ab!\u00a2\u0094\u00b7\u00a7bW\u00ce\u00e3\u00ff\r\u00b4\u00e1\u008b&'\u00e6S\r\u00a3\u0010\u00ee\u0018^\u00caz{S\u00bf\u00c7'D\u00fa\u0083\u00ed)4\u0010a\u00a3[\u000f\u008b\"\u0003\u0006\u00de\u0017\u0096\u00d5\u00fd\u007f>\u00be\u0018\u00c0[\u00dc\u00ab\u00c1\u00b7\u0003\u0084\u0094\u0017[\u001c>z&\u00f1A\u00a5Q\u00ccVZF\u00db";
                        var17_6 = "\u00f2\u00b0\u0090\u000e#H\u0003&9\u00df\u00b2\u00931[\u00e2\u00ec\u0010\u0002\u00d3iT\u0011\u00b5\u00e3\u00ba\u00f9WB\u00ee\u0018\u00bb\u00ef\u00cb\u0010D\u000fX\nhs\u00b5\\\u00d2\u0003\u0006\u00a1\u00958GqH\u00a8Ol\u008cpH\u0094\u0016\u00a9\u00b3\u00e9s\u00b1\u00c8-\u00c5\u00a3e&+sd\u00d0P\u0011\u00a2\u00a1\u0012m\u00fd\u0001\u00cc\u00a8\u00a4\u00d7:F\u00f6\u00acV\u008d\u00ef\b|\u00af\u00a5T\u00e6v-\u0015\u0091\u00c2\u00c7\u0091^\u00c98sn|G\u00d7C\u00efg\u00aa\u00d6\u0099\u00cd\u00d4\u00d5\u0010m\u009a\u0013V\u009dS\u00e7i{Gi\u00b1.kJ:($\u00fbmc\u00a6\u0090\u00b4P\u00e8\u00d7\u0092\u0083\u0097q\u00be\u00afr\u00b8\u0084\u00ac\u00ef\u0005\u008f\u00f10\u0016^zA,\u0081\u00e9qy\u00d3Nk\u00b4\u00c0\u00fe\u0018\u00d6\u007f\u0006\u00f2A]h\u0013,~\u0092\u008d\u0003\u009e\u0013\u00c8\u00e7\u00b7\u00cc\u0000\u000f/t\u00fc\u0010\u0002>\u00e52\u00d1\u00e0ZD\u00f3\u009c\u00f9\u00e5\u00c8q\u00fd.\u0010_\u00deOWS\u00caHcf\u00d5\u00ea.\u00d9\u0007\u0098\u00f3H\u00f4+\u00e0I\u00004Y A\u0084\u00e3r\u00a6\u0007\u00f1\u00fbL\u001e\u00c7\u00eb\u00c7\u00cax\u0082\u009a\u0087U\u00e9\u00b7\u00a6-\u00cc\u0003\u00b4/\u00cd\u00c9%\u00a1-\u00a2=\u0011laQ\u0080X\u00bc\u00e4)q\u001b\u0019\u00b1\u00e2{\u0019\u00fa\u00de\u00fd\u001d\u00af\u00e1mF\u00a1&?\u0006\u00daS(\u00fbq\u0014\u00df\u00c7\u001d\u0010\u008c\u00c1\u00c5\u00b0\u00c9-+\u0010j[f\u00c7\u009b\u00a4k\u00ff\u00e2\u00bb>\u0011t\u00abLLD\u00ee\u00d7\u00d2\u00bb\u00a6>\u00cf\u00f9P\u00d73\u00fc\u00a6\u000bo#j\u00f2\u00ca\u00d5\u00ca*\u00e29uXV\u001d\u00f6\u0016\u00f7\n\u00e3=d{\u009b\u001c\u00cf\u008f\u00d2\t\u00ae\u00ed\u00d2\u00c5\u00a5]{\u00a1\u00ae\u00d9\u000bE\u00d5\u00f5\u0014\u00ac\u0084\u00f8k\u00ed\u0004\u007f\u00e2\u00d9\u00cc\u0017\u0089\u00c66\u00cdaP\u00a6\u0084\u00d0f\u008er\u009d\u00bdV\u00034\u0098V~aP\u001c\u0096\u00f0$\u0088\u00ce\u00fb\u0082\u000f\u00b6\u00b6T\u00f1v\u009e\u00fbUrYG\nc\u0086\u009d\u00bfz\u00af|\u009e\u00b9\u0014J&\u0081\u00fc\u0003\u00b6I&\u00bc!K^\u009f\u0003T\\\u00b6#\u00af\u0016\u00a3+\u0015z\nf\u0089\u0099\u0099J\u0081A\u007f\u00ab\u008b\u00f5\u0096\u00f6oe\u00b0S\u0000Z\u009f4\u00bfU\u00b1\u0018\u000b\u00c6\u008a\u0016\u00bcJ\u0018\u00bf\u00ce\u00a4\u00adZB\u0015N\u008e$\u001cu\u00c4\u008eP\u007f`@?\u00d7\u0011\u00cd\u009c]\u00f9\u00a4g\u00bc\u00cbq\u000b\u00cd:[\u00e6+\u00cb\u00b3u}q\u00b7\n\u0096\u00f4\u0084\u00d2\u00c0\u00cc\u0082\u00be!\u00c5RM5Q\u00f3\u001bo\u00eb`\u00b6\u000b\u008d\u0089\u0001D\u008e=aCF`\u0000\u0001j\u00e8\u009c]A\u001a\u0010c\u0095\u00b1X\u00bb\n\u001c\u0001D\u0003\u001c\u0005n[A\u00ec\u0018\u00af\u00b3\u0092\u00cdc\u00a7\u0098Q\u008fK\u00e9\u00a1\u00da\u0015(p\u0082;\u00e3\u0006r$Cg\u0010\u0010\u0094\u00fd\u001b\u0019\u00fe\u008e\u00930\u00ba(\u00f6\u008e\u00005\u00e2(^\u00ca\u001e\u00ed`\u001f\u001c\u007f\u00b6%B\u00b9\u007fo$:\u00db\u00b8u\u00ab!\u00a2\u0094\u00b7\u00a7bW\u00ce\u00e3\u00ff\r\u00b4\u00e1\u008b&'\u00e6S\r\u00a3\u0010\u00ee\u0018^\u00caz{S\u00bf\u00c7'D\u00fa\u0083\u00ed)4\u0010a\u00a3[\u000f\u008b\"\u0003\u0006\u00de\u0017\u0096\u00d5\u00fd\u007f>\u00be\u0018\u00c0[\u00dc\u00ab\u00c1\u00b7\u0003\u0084\u0094\u0017[\u001c>z&\u00f1A\u00a5Q\u00ccVZF\u00db".length();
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
                            var18_3[var16_4++] = CustomFont.calcString_264(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u009fY\u00a8ib{\u001c\u00eb\u00c7e2\u0013Y\u0092y*\u0010\u00f0\bs\u00ca\u00e0IS}\u0014\u00fb\u00a1\\h\u00ea\u00a5i";
                            var17_6 = "\u009fY\u00a8ib{\u001c\u00eb\u00c7e2\u0013Y\u0092y*\u0010\u00f0\bs\u00ca\u00e0IS}\u0014\u00fb\u00a1\\h\u00ea\u00a5i".length();
                            var14_7 = 16;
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
                            var18_3[var16_4++] = CustomFont.calcString_264(var19_9).intern();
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
                CustomFont.listOfString = var18_3;
                CustomFont.listOfString_1 = new String[24];
                CustomFont.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[9];
                var3_13 = 0;
                var4_14 = "\u00a6\u00197S\u00c8\u001at\u008f5\u00b5\u00cb!\u0014\u00a8\u008c\u00b6&K63HL\u009d\u00fd\u00b7\u00f71\\\u0081\u007f\u00bbbB\u00a3\u0082N\r\u00d2\\p\u009cP\u00b2\u009e%\u0006\u00cc\u0099f\u0087\u00b6\u00ae_tW\u00c9";
                var5_15 = "\u00a6\u00197S\u00c8\u001at\u008f5\u00b5\u00cb!\u0014\u00a8\u008c\u00b6&K63HL\u009d\u00fd\u00b7\u00f71\\\u0081\u007f\u00bbbB\u00a3\u0082N\r\u00d2\\p\u009cP\u00b2\u009e%\u0006\u00cc\u0099f\u0087\u00b6\u00ae_tW\u00c9".length();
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
                    var4_14 = "x;\r\u0005\u00a4\u00bc~`9\u00c3$\u00d9\u0010\u00cc]\u00fc";
                    var5_15 = "x;\r\u0005\u00a4\u00bc~`9\u00c3$\u00d9\u0010\u00cc]\u00fc".length();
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
        CustomFont.listOfLong = var6_12;
        CustomFont.listOfInteger = new Integer[9];
        4440162687900940054L ^ var20;
        CustomFont.CONST_1201 = CustomFont.calcBool_37("xyz.flirora.caxton.render.CaxtonTextRenderer");
        3060923352492481103L ^ var20;
        CustomFont.CONST_1202 = new NumberSetting<Float>("Blur", Float.valueOf(0.5f), Float.valueOf(0.0f), Float.valueOf(1.0f));
        7779360411801925024L ^ var20;
        4570980474276960172L ^ var20;
        8300133969673284209L ^ var20;
        CustomFont.CONST_1194 = new NumberSetting<Integer>("Direction", 45, 3 >> 2, 360).incremental(5.0);
        5240501660320661887L ^ var20;
        CustomFont.CONST_1209 = new NumberSetting<Float>("Distance", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(1.0f)).incremental(0.1);
        3486735329080374343L ^ var20;
        1356903541252558658L ^ var20;
        5590496191438650183L ^ var20;
        CustomFont.CONST_1208 = new NumberSetting<Integer>("Alpha", 255, 5 >> 3, 255);
        CustomFont.listOfString[0] = "\u0087j4\u00bf<<f\u00af";
        CustomFont.listOfString[1] = "\u0089\u00d1\u00bf\u0099\u00a0|7\u00a2";
        CustomFont.listOfString[2] = "\u00cf\u0095%\u00b5\u0082\u00cd\u00fb\u00ea";
        CustomFont.listOfString[4] = "B\u009c/x\u00f2\u00e8\u00e3U";
        CustomFont.listOfString[8] = "\u00cb\u00f5\u0097\u00ee\u00feN\u00ba\\";
        CustomFont.listOfString[20] = "g\u00c4X.\u00f3\u00a6\u00cc\u00a7";
        CustomFont.listOfString_2[3] = "java/lang/Boolean";
        CustomFont.listOfString_2[17] = "java/lang/Void";
        CustomFont.listOfString_2[24] = "java/lang/Integer";
        CustomFont.listOfString_2[34] = "java/lang/Float";
        CustomFont.listOfString_2[35] = "java/lang/Double";
    }

    @Override
    public void onEnable() {
        block3: {
            CustomFont customFont;
            long l;
            block2: {
                l = longValue ^ 0x54E2543D3BE5L;
                Setting[] settingArray = SettingUtil.getSettingArray_22();
                customFont = this;
                if (settingArray == null) break block2;
                super.onEnable();
                if (!CONST_1201) break block3;
                customFont = this;
            }
            long cfr_ignored_0 = 0x265CD5E2B75A6DF4L ^ l;
            customFont.sendNotification(NotificationType.WARNING, "CustomFont is disabled while Caxton is loaded");
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean isEnabled_739() {
        long l = longValue ^ 0x187DD98C7E7CL;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        boolean bl = this.isToggled();
        if (settingArray == null) return bl;
        if (!bl) return false;
        bl = CONST_1201;
        if (settingArray == null) return bl;
        if (bl) return false;
        return 5 >> 2;
    }

    private void doVoid_399() {
        long l = longValue ^ 0x7F1855976E2FL;
        CustomFont customFont = this;
        try {
            customFont.setBool_19(3 >> 1);
            JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getHudHandler().shouldResortLists = 4 ^ 5;
            return;
        }
        catch (Exception exception) {
            CustomFont customFont2 = customFont;
            long cfr_ignored_0 = 0x3A6FE4EED59679FCL ^ l;
            customFont2.sendNotification(NotificationType.ERROR, "Failed to set font: " + customFont2.modeSetting.getName(), customFont.modeSetting.hashCode());
            long cfr_ignored_1 = 0x31779CD70ABB456FL ^ l;
            Object[] objectArray = new Object[2];
            objectArray[3 >> 2] = customFont.modeSetting.getName();
            objectArray[3 >> 1] = exception;
            customFont.getLogger().error("Failed to set font: {0}", objectArray);
            return;
        }
    }

    @Override
    public IFontRenderer getCustomFontRenderer() {
        long l = longValue ^ 0x336B42505859L;
        return IllegalStateExceptionUtil2.CONST_860;
    }

    public FontPathData getFontPathData() {
        FontPathData fontPathData;
        FontPathData fontPathData2;
        block8: {
            block15: {
                FontPathData fontPathData3;
                block14: {
                    Setting[] settingArray;
                    block13: {
                        block12: {
                            boolean bl;
                            block9: {
                                FontPathData fontPathData4;
                                block11: {
                                    CustomFont customFont;
                                    block10: {
                                        block5: {
                                            Object object;
                                            block7: {
                                                block6: {
                                                    long l = longValue ^ 0x67E8D438B9E1L;
                                                    settingArray = SettingUtil.getSettingArray_22();
                                                    customFont = iNamed;
                                                    INamed iNamed = (StringData)customFont.modeSetting.getValue();
                                                    if (iNamed == null) {
                                                        return null;
                                                    }
                                                    fontPathData2 = null;
                                                    bl = (Boolean)customFont.booleanSetting_5.getValue();
                                                    if (settingArray == null) break block5;
                                                    if (!bl) break block6;
                                                    bl = (Boolean)customFont.booleanSetting_7.getValue();
                                                    if (settingArray == null) break block5;
                                                    if (!bl) break block6;
                                                    object = ((StringData)iNamed).getFontPathData_5();
                                                    if (settingArray == null) break block7;
                                                    if (object == null) break block6;
                                                    fontPathData = fontPathData2 = ((StringData)iNamed).getFontPathData_5();
                                                    break block8;
                                                }
                                                object = customFont.booleanSetting_5.getValue();
                                            }
                                            bl = (Boolean)object;
                                        }
                                        if (settingArray == null) break block9;
                                        if (!bl) break block10;
                                        fontPathData4 = ((StringData)iNamed).getFontPathData_3();
                                        if (settingArray == null) break block11;
                                        if (fontPathData4 == null) break block10;
                                        fontPathData = fontPathData2 = ((StringData)iNamed).getFontPathData_3();
                                        break block8;
                                    }
                                    fontPathData4 = customFont.booleanSetting_7.getValue();
                                }
                                bl = (Boolean)((Object)fontPathData4);
                            }
                            if (!bl) break block12;
                            fontPathData3 = ((StringData)iNamed).getFontPathData_2();
                            if (settingArray == null) break block13;
                            if (fontPathData3 == null) break block12;
                            fontPathData = fontPathData2 = ((StringData)iNamed).getFontPathData_2();
                            break block8;
                        }
                        fontPathData3 = ((StringData)iNamed).getFontPathData_4();
                    }
                    if (settingArray == null) break block14;
                    if (fontPathData3 == null) break block15;
                    fontPathData3 = ((StringData)iNamed).getFontPathData_4();
                }
                fontPathData2 = fontPathData3;
            }
            fontPathData = fontPathData2;
        }
        if (fontPathData == null) {
            fontPathData2 = ((StringData)iNamed).getFontPathData();
        }
        return fontPathData2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public CustomFont() {
        long l = longValue ^ 0x5D97689E12E6L;
        CustomFont customFont = this;
        long cfr_ignored_0 = 0x389307A814789098L ^ l;
        long cfr_ignored_1 = 0x6863133E69A9BCF0L ^ l;
        super("CustomFont", "Change RusherHack's font settings", ModuleCategory.CLIENT);
        CustomFont customFont2 = customFont;
        long cfr_ignored_2 = 0x6FEB94E3211E566L ^ l;
        long cfr_ignored_3 = 0x2A3765E66C1D49A5L ^ l;
        customFont2.modeSetting = new ModeSetting("Font", (INamed)LinkOptionUtil.calcStringData("Verdana"), (INamed[])new StringData[5 >> 3]).onChange(customFont::doVoid_399);
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        CustomFont customFont3 = customFont;
        long cfr_ignored_4 = 0x3906F8FDC368F135L ^ l;
        customFont.booleanSetting_5 = ((BooleanSetting)new BooleanSetting("Bold", 3 >> 2).setVisibility(() -> {
            block3: {
                boolean bl;
                block5: {
                    FontPathData fontPathData;
                    Setting[] settingArray;
                    block4: {
                        Object t;
                        block2: {
                            long l = longValue ^ 0x2E84A160DA46L;
                            settingArray = SettingUtil.getSettingArray_22();
                            t = this.modeSetting.getValue();
                            if (settingArray == null) break block2;
                            if (t == null) break block3;
                            t = this.modeSetting.getValue();
                        }
                        fontPathData = ((StringData)t).getFontPathData_3();
                        if (settingArray == null) break block4;
                        if (fontPathData == null) break block3;
                        fontPathData = this.booleanSetting_7.getValue();
                    }
                    bl = (Boolean)((Object)fontPathData);
                    if (settingArray == null) break block5;
                    if (bl && ((StringData)this.modeSetting.getValue()).getFontPathData_5() == null) break block3;
                    bl = true;
                }
                return bl;
            }
            return false;
        })).onChange(customFont::doVoid_399);
        CustomFont customFont4 = customFont;
        long cfr_ignored_5 = 0x4BE3D77F1008B984L ^ l;
        customFont.booleanSetting_7 = ((BooleanSetting)new BooleanSetting("Italic", 3 >> 2).setVisibility(() -> {
            block3: {
                boolean bl;
                block5: {
                    FontPathData fontPathData;
                    Setting[] settingArray;
                    block4: {
                        Object t;
                        block2: {
                            long l = longValue ^ 0x4DE354C2EF3EL;
                            settingArray = SettingUtil.getSettingArray_22();
                            t = this.modeSetting.getValue();
                            if (settingArray == null) break block2;
                            if (t == null) break block3;
                            t = this.modeSetting.getValue();
                        }
                        fontPathData = ((StringData)t).getFontPathData_2();
                        if (settingArray == null) break block4;
                        if (fontPathData == null) break block3;
                        fontPathData = this.booleanSetting_5.getValue();
                    }
                    bl = (Boolean)((Object)fontPathData);
                    if (settingArray == null) break block5;
                    if (bl && ((StringData)this.modeSetting.getValue()).getFontPathData_5() == null) break block3;
                    bl = true;
                }
                return bl;
            }
            return false;
        })).onChange(customFont::doVoid_399);
        CustomFont customFont5 = customFont;
        long cfr_ignored_6 = 0x3ABC2764B09E430BL ^ l;
        long cfr_ignored_7 = 0xBA88AD1CDD6A8ABL ^ l;
        long cfr_ignored_8 = 0x67A9C72DCB13A34CL ^ l;
        customFont.numberSetting = new NumberSetting<Integer>("Size", 18, 5 >> 2, 30).onChange(customFont::doVoid_399);
        CustomFont customFont6 = customFont;
        CustomFont customFont7 = customFont;
        long cfr_ignored_9 = 0x54A82936B88C1B46L ^ l;
        customFont7.nullSetting = new NullSetting("Shadow Settings");
        CustomFont customFont8 = customFont;
        long cfr_ignored_10 = 0x59723937696988FEL ^ l;
        customFont6.booleanSetting_4 = new BooleanSetting("ClickGui", (2 ^ 3) != 0);
        CustomFont customFont9 = customFont;
        long cfr_ignored_11 = 0x3DD2C52FB9FC4E1DL ^ l;
        customFont8.booleanSetting_3 = new BooleanSetting("Shadow", 3 >> 1);
        CustomFont customFont10 = customFont;
        long cfr_ignored_12 = 0x107202EB295E6FC1L ^ l;
        customFont6.booleanSetting = new BooleanSetting("HUD", (4 ^ 5) != 0);
        CustomFont customFont11 = customFont;
        long cfr_ignored_13 = 0x73E78BD972F7689DL ^ l;
        customFont6.booleanSetting_2 = new BooleanSetting("Shadow", (4 ^ 5) != 0);
        CustomFont customFont12 = customFont;
        long cfr_ignored_14 = 0x249A80DE5EED2823L ^ l;
        customFont.booleanSetting_1 = new BooleanSetting("Windows", (4 ^ 5) != 0);
        CustomFont customFont13 = customFont;
        long cfr_ignored_15 = 0x73E78BD972F7689DL ^ l;
        customFont.booleanSetting_6 = new BooleanSetting("Shadow", (3 & 4) != 0);
        String[] stringArray = new String[3 >> 1];
        long cfr_ignored_16 = 0x3187201BBEA67C29L ^ l;
        stringArray[5 >> 3] = "Font";
        customFont.addAliases(stringArray);
        CustomFont.customFont = customFont;
        Setting[] settingArray2 = settingArray;
        Object object = this = LinkOptionUtil.getIterable().iterator();
        while (object.hasNext()) {
            StringData stringData = (StringData)this.next();
            if (settingArray2 == null) return;
            object = this;
            customFont.modeSetting.addOption(stringData);
        }
        customFont.modeSetting.sort(Comparator.comparing(StringData::getName));
        Setting[] settingArray3 = new Setting[4];
        settingArray3[3 >> 2] = CONST_1202;
        settingArray3[4 ^ 5] = CONST_1194;
        settingArray3[2] = CONST_1209;
        settingArray3[3] = CONST_1208;
        customFont.nullSetting.addSubSettings(settingArray3);
        Setting[] settingArray4 = new Setting[4 ^ 5];
        settingArray4[5 >> 3] = customFont.booleanSetting_3;
        customFont.booleanSetting_4.addSubSettings(settingArray4);
        Setting[] settingArray5 = new Setting[4 ^ 5];
        settingArray5[5 >> 3] = customFont.booleanSetting_2;
        customFont.booleanSetting.addSubSettings(settingArray5);
        Setting[] settingArray6 = new Setting[3 & 5];
        settingArray6[5 >> 3] = customFont.booleanSetting_6;
        customFont.booleanSetting_1.addSubSettings(settingArray6);
        long cfr_ignored_17 = 0x6A65D4D219E56411L ^ l;
        Setting[] settingArray7 = new Setting[8];
        settingArray7[5 >> 3] = customFont.modeSetting;
        settingArray7[5 >> 2] = customFont.booleanSetting_5;
        settingArray7[2] = customFont.booleanSetting_7;
        settingArray7[3] = customFont.numberSetting;
        settingArray7[4] = customFont.nullSetting;
        settingArray7[5] = customFont.booleanSetting_4;
        long cfr_ignored_18 = 0x477E429E98959E8EL ^ l;
        settingArray7[6] = customFont.booleanSetting;
        long cfr_ignored_19 = 0x691BDD7AF648EC28L ^ l;
        settingArray7[7] = customFont.booleanSetting_1;
        customFont.registerSettings(settingArray7);
        try {
            customFont.setBool_19(3 >> 2);
            return;
        }
        catch (IOException iOException) {
            long cfr_ignored_20 = 0x3881784D186A0709L ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 & 4] = iOException;
            customFont.getLogger().error("Failed to initialize custom font renderer", objectArray);
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public IFontRenderer getClickGuiFontRenderer() {
        long l = longValue ^ 0x152E2D3B2143L;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        CustomFont customFont = this;
        if (settingArray == null) return customFont.getVanillaFontRenderer();
        if (customFont.isEnabled_739()) {
            customFont = this;
            if (settingArray == null) return customFont.getVanillaFontRenderer();
            if (((Boolean)customFont.booleanSetting_4.getValue()).booleanValue()) {
                return this.getCustomFontRenderer();
            }
        }
        customFont = this;
        return customFont.getVanillaFontRenderer();
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = longValue ^ 0x51D3E5A88FECL;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        CustomFont customFont = this;
        if (settingArray != null) {
            if (customFont.isEnabled_739()) {
                return this.getCustomFontRenderer();
            }
            customFont = this;
        }
        return customFont.getVanillaFontRenderer();
    }

    private void setBool_19(boolean bl) {
        long l = longValue ^ 0x51805E09643BL;
        CustomFont customFont = iNamed;
        if (CONST_1201) {
            return;
        }
        INamed iNamed = customFont.getFontPathData();
        if (iNamed == null) {
            if (!bl) {
                return;
            }
            long cfr_ignored_0 = 0x69E9BEFEDDD3E9F3L ^ l;
            throw new IllegalStateException("Failed to find correct font for requested type");
        }
        int n = (Integer)customFont.numberSetting.getValue();
        INamed iNamed2 = iNamed;
        IllegalStateExceptionUtil illegalStateExceptionUtil = IllegalStateExceptionUtil.CONST_808;
        illegalStateExceptionUtil.doFontPathData((FontPathData)iNamed2, n);
        IllegalStateExceptionUtil2.CONST_860.doFontPathData_1((FontPathData)iNamed, (Integer)customFont.numberSetting.getValue());
    }

    public ModuleCommand getModuleCommand() {
        CustomFont customFont = this;
        return new ModuleCommandUtil5(customFont, customFont);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public IFontRenderer getWindowFontRenderer() {
        long l = longValue ^ 0x30F21FB40AA1L;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        CustomFont customFont = this;
        if (settingArray == null) return customFont.getVanillaFontRenderer();
        if (customFont.isEnabled_739()) {
            customFont = this;
            if (settingArray == null) return customFont.getVanillaFontRenderer();
            if (((Boolean)customFont.booleanSetting_1.getValue()).booleanValue()) {
                return this.getCustomFontRenderer();
            }
        }
        customFont = this;
        return customFont.getVanillaFontRenderer();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public IFontRenderer getHudFontRenderer() {
        long l = longValue ^ 0x1267BD173267L;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        CustomFont customFont = this;
        if (settingArray == null) return customFont.getVanillaFontRenderer();
        if (customFont.isEnabled_739()) {
            customFont = this;
            if (settingArray == null) return customFont.getVanillaFontRenderer();
            if (((Boolean)customFont.booleanSetting.getValue()).booleanValue()) {
                return this.getCustomFontRenderer();
            }
        }
        customFont = this;
        return customFont.getVanillaFontRenderer();
    }

    @Override
    public IFontRenderer getVanillaFontRenderer() {
        long l = longValue ^ 0x14DE475DEE88L;
        return IllegalStateExceptionUtil.CONST_817;
    }

    private static Exception calcException_2(Exception exception) {
        return exception;
    }

    private static String calcString_264(byte[] byArray) {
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

    private static String calcString_265(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x597A;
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
            CustomFont.listOfString_1[n2] = CustomFont.calcString_264(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_447(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CustomFont.calcString_265(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_481(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_427(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6B05;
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
            CustomFont.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_428(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CustomFont.calcInt_427(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_482(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_429(long l, long l2) {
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
            case 0 -> 43;
            case 1 -> 42;
            case 2 -> 28;
            case 3 -> 26;
            case 4 -> 4;
            case 5 -> 20;
            case 6 -> 29;
            case 7 -> 46;
            case 8 -> 13;
            case 9 -> 39;
            case 10 -> 37;
            case 11 -> 2;
            case 12 -> 12;
            case 13 -> 45;
            case 14 -> 24;
            case 15 -> 3;
            case 16 -> 30;
            case 17 -> 34;
            case 18 -> 22;
            case 19 -> 63;
            case 20 -> 31;
            case 21 -> 44;
            case 22 -> 18;
            case 23 -> 38;
            case 24 -> 14;
            case 25 -> 11;
            case 26 -> 57;
            case 27 -> 52;
            case 28 -> 21;
            case 29 -> 10;
            case 30 -> 61;
            case 31 -> 53;
            case 32 -> 47;
            case 33 -> 8;
            case 34 -> 23;
            case 35 -> 27;
            case 36 -> 60;
            case 37 -> 55;
            case 38 -> 49;
            case 39 -> 58;
            case 40 -> 15;
            case 41 -> 16;
            case 42 -> 62;
            case 43 -> 56;
            case 44 -> 1;
            case 45 -> 40;
            case 46 -> 25;
            case 47 -> 33;
            case 48 -> 7;
            case 49 -> 0;
            case 50 -> 32;
            case 51 -> 41;
            case 52 -> 35;
            case 53 -> 54;
            case 54 -> 51;
            case 55 -> 17;
            case 56 -> 36;
            case 57 -> 50;
            case 58 -> 9;
            case 59 -> 59;
            case 60 -> 5;
            case 61 -> 19;
            case 62 -> 6;
            default -> 48;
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
        CustomFont.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_400() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0013\u0005\u0002\u00152\u000e\u000f\u001f\u0000I(\u001a\u001f\u001cKX/\t\u0019Y\u0016^4\u000f\u0015\u0019\u0002\u0015\u0013\u001e\b\u0003\fU'";
        objectArray[1] = "`zW2z\u001ekuF}\u001b\u0010`~B'";
        objectArray[2] = "a1AXRb}+C\u0004Hvm(\b\u0015L~k-RXIz~/\b\u008c";
        objectArray[3] = Boolean.TYPE;
        CustomFont.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "\u0001KP\u001f&p\u001dQRC<d\rR\u0019R;w\u000b\u0017DT q\u0007WP\u001f\u0016j\u0001URP:V\u000bMCX:b";
        objectArray[5] = "Wa\u0004|T]K{\u0006 NI[xM1JA]}\u0017|OEH\u007fM\u020b";
        objectArray[6] = "\u000e3\u0018(\u001b|'\n\u00042\u0019 =\u001e\u00141R1:\r\u0012t\u000f7!\u000b\u001e4\u001b|\u0006\u001a\u0003.\u0015<2D";
        objectArray[7] = "QS[jP(MIY6J<]J\u0012'N4[OHjC-W\u000fN!L9[S\u0012\"M3J\u000fu\u0002M3JsY*F8LDN";
        objectArray[8] = "I\u0018/-\u0017LB\u0017>b|X@\u001c)8POM";
        objectArray[9] = "zF\u0012zu\u000eqI\u00035\u0019\r\u007fK\u0001z5";
        objectArray[10] = "@nE[3m\\tG\u0007)yLw\f\u0016-qJrV[(u_p\f\u0007$vKyP[\u0553";
        objectArray[11] = "\u007fc\u0003(\u001ddcy\u0001t\u0007pszJe\u0003xu\u007f\u0010(\u0006|`}Jt\n\u007ftt\u0016(\u017c";
        objectArray[12] = "\"\b5SfM>\u00127\u000f|Y.\u0011|\u001exQ(\u0014&SuH$T!\u0018`L$\u00145SYW)\u001f\u0001\u0018`L$\u00145";
        objectArray[13] = ">|C\u001b{\u0018\"fAGa\f2e\nVf\u001f4 JZ}\u00047gGT}\u0004>`\n{f\u00198hMVh\u00198aJap\u001d4";
        objectArray[14] = "<:xH$l  z\u0014>x0#1\u00059k6fs\t1~:&xH\u001fU</";
        objectArray[15] = "\u007fx\u001e*O/tw\u000fe27gp\u0006,";
        objectArray[16] = "\u000f0=\u0006\u0013wz\u00106\t\u00028\u001b\u001e=\u0002\u0006bo";
        objectArray[17] = Void.TYPE;
        CustomFont.listOfString_2[17] = "java/lang/Void";
        objectArray[18] = "W'{Y\u0012\u0003K=y\u0005\b\u0017[>2\u0014\f\u001f];hY\u0001\u0006Q{i\u001eN\u001eM12?\u0015\u0012p4r\u0013\f\u0013J\u0017}\u0004\u0005";
        objectArray[19] = "\u0006hPY\u0000U\u001arR\u0005\u001aA\nq\u0019\u0014\u001eI\ftCY\u042d";
        objectArray[20] = "{N3K:(gT1\u0017 <wWz\u0006$4qR K!0dPz\u04c5";
        objectArray[21] = "LG\u001f6u}P]\u001djoi@^V{kaF[\f6fxJ\u001b\rlndP\u001b\u0017zmm@A\u000b6WdBL\u001djJmPF\u0019\u007fb";
        objectArray[22] = "!O+\u0001~}=U)]di-VbL`a+S8\u0001mx'\u0013*Jm|;O)\u0001ag*H J\"E!Y9Ci";
        objectArray[23] = "r`&6G\u007fnz$j]k~yo{Zxx<-wRmt|&6|Fru&}G";
        objectArray[24] = Integer.TYPE;
        CustomFont.listOfString_2[24] = "java/lang/Integer";
        objectArray[25] = "\u001cyzY!:\u0000cx\u0005;.\u0010`3\u0014?&\u0016eiY:\"\u0003g3\u00056!\u0017noY\u0249";
        objectArray[26] = "F@o\u0019\u0015 ZZmE\u000f4JY&T\b'L\u001c{R\u0013!@\\o\u0019) DPmE40]FaY\u0000";
        objectArray[27] = "dq._\u0012Io~?\u0010uKzu?[N";
        objectArray[28] = "\u000buk6Rb\u0017oijHv\u0007l\"{L~\u0001ix6Ag\r)j}Ac\u0011ui6Cx\tjmvD9\u0005uk6ic\u0001j^}Fr\u0016bb{E";
        objectArray[29] = "VtbA\u0007\u0018Jn`\u001d\u001d\fZm+\f\u0019\u0004\\hqA\u001c\u0000Ij+\u001d\u0010\u0003]cwA\u0104";
        objectArray[30] = "Etjz+]Ynh&1IIm#75AOhyz8XC(k18\\_thz:GGkl:=\u0006gii!5Mii`98FN";
        objectArray[31] = "\u0013Y+?X\\\u0018V:p5\\\u0018K.";
        objectArray[32] = "DY{l,IOVj#AIOK~AmDJ]\u007f";
        objectArray[33] = "\u0001A$Z\u001aJ\nN5\u0015rJ\u0004A&";
        objectArray[34] = Float.TYPE;
        CustomFont.listOfString_2[34] = "java/lang/Float";
        objectArray[35] = Double.TYPE;
        CustomFont.listOfString_2[35] = "java/lang/Double";
        objectArray[36] = "A;9\u001b\u0004#h\u0002%\u0001\u0006\u007fr\u00165\u0002Mnu\u00053G\u0010hn\u0003?\u0007\u0004#I\u0012\"\u001d\nc}L";
        objectArray[37] = "+A\u001f<\u001aE5I\u0005s}D$R\b)[B";
        objectArray[38] = "S\u001f\u001f\\\u0001cO\u0005\u001d\u0000\u001bw_\u0006V\u0011\u001cdYC\u000b\u0017\u0007bU\u0003\u001f\\=cP\u0001+\u0017\u0007bU\u0003\u001f";
        objectArray[39] = "\u00067\u0017\u007f{Y\r8\u00060\u001cA\t$\u0000|9P";
        objectArray[40] = "1\u0010+\u0019~7-\n)Ed#=\tbT`+;\f8\u0019e/.\u000ebEi,:\u0007>\u0019\u01a0";
        objectArray[41] = "r fe\u000fJl(|*GJv\"dmNQ6\u0003\u007fkMZy/CqQOt(uv";
        objectArray[42] = "\u000e`B,Hn'Y^6J2=MN5\u0001#:^Hp\\%!XD0Hn\u0006IY*F.2\u0017";
        objectArray[43] = "\u001bW=\u001cM4\u0007M?@W \u0017NtQP3\u0011\u000b)WK5\u001dK=\u001cp1\u0000L5\\l$\u0000Q3\\X";
        objectArray[44] = "'_B\u007fg09WX0\n* NUl(1\"L";
        objectArray[45] = "/+^]\bd$$O\u0012t}+$I^Jm";
        objectArray[46] = "\u0002mf\u00149$\u001ewdH#0\u000et/Y'8\bqu\u0014*!\u00041g_*%\u0018md\u0014&>\tjm_e\u001c\u0002{tV.\u0012\fkd]$#\u0014";
        objectArray[47] = "-_\ft!\u001cX\u007f\u0007{0S%g\u0014|9\u001aM";
        objectArray[48] = "\u000f|/Y\u0010W\u0011t5\u0016XW\u000b~-QQLK[,V]V\fr7";
        objectArray[49] = "RRft^\rNHd(D\u0019^K/9@\u0011XNutM\bT\u000eg?M\fHRdtA\u0017YUm?\u0002,RGf6I\u0019_Ld\u0017C\u001cHLd";
        objectArray[50] = "J4\u0010K\t\u0015Ad\u001fr\u0005\u000b\u001d\u0002\u0010\u00187\n\r%\f\u0014\u0003\u001cq%\u000f\u001d\u0014\u0005M \u000bJ\u0001g\u001a4\u0006\n\u0012\\\u000f'\u0015\u0000l";
        objectArray[51] = "}R_@k\u0012gCQ^Z\u0014uK^R\u001d\u0004\u001cO\u001c\u00016\u0016w\u0010N]9j}R_@k\u0012gCQ^Z";
        objectArray[52] = "U\tp,1&P\u001c&0[\u05659\u0018w!*jY\u0016'8:Z";
        objectArray[53] = "&\b&\u000eK\u0010-X)7A\u000fa;2SS\u000f\u001d\u001fbSOX\"Z7X.";
        objectArray[54] = "hE\u001e\u0003qn#J\u000eT\u001b\u04a1Q\u0001^\nwk(B\u0000Ku";
        objectArray[55] = "\u0007WH\nNXTZSN1\u0013jX]JSF\u0011\u000eA\u001f\u0001?\u0003A\u0013\u0016HDU]FD1";
        objectArray[56] = "\u000b4t?>c\u0005-g~\u000ff\b.@)`f\b(\u0004 }lU<gppm\u0000R";
        objectArray[57] = "D)e*>\b\u000f&u}T\u0007\u0010*@s2\t\u00192wT3\u000e\u0001\fs|8\u0005\u0007;d\u001ai\u0005A-!j8TL+\u001e";
        objectArray[58] = "1fi\u0003}D x6\u0013E\u0179Jp2\u0005z\u001b1g?\u0011<u";
        objectArray[59] = "#\"$0\u0018:h-4gr\u0214\u001afd9\u001e?c%:x\u001c";
        objectArray[60] = "9KThtSuY\u000fu\u0015W`O\ng|[YA\nwx==\u0018\u000e6n\u0001fK\u0014r\u0015";
        objectArray[61] = "\u0000\\AVf*\n\u001d\u0007\r\u0016;\u0003\\:_s8dO\f\bt,\u001f\u0019\u0010]&U^\u0016\u001c\nmi\u0005E\u0006N\u00160\u001eE\f\n'5\rJ\u00016r/YF\fIxn\u001f\u001d|";
        objectArray[62] = "eW1\u001cz\u0017k\u00199_\n\u0002b ?\u000el\nik!\r4\u0018aZ=\nv\u0007\u0004\nc\tq\u0015v\u0004-\u00012e";
        objectArray[63] = "\u0005\u007fsw#BQ%hr\u0019\u00dd:qz~e\tJzspe8";
        objectArray[64] = "\u0006\u001chY\u0013:\u001b\u0015pUt\u056aeUdF\bp\u0015^mH\bA\u0005Z3H\b*Z\boGt*\b\u000euZO?\u001b\u001d\u007f$";
        objectArray[65] = "M\u000bu9Gn\u0006\u0004en-\u0476t\u00152gV~\u0006\u001b|o\u0015";
        objectArray[66] = "argP 7|{\u007f\\G\u043c\u0002h{H:+yurP6";
        objectArray[67] = "$1=Ytzo>-\u000e\u001e\u021a\u001dtv\t\"a!/%\u0013f";
        objectArray[68] = "QQM>_p\u001a^]i5\u03b4h\u0015\r7Yu\u0011VSv[";
        objectArray[69] = "K`jc\u0007;\u0000oz4m\u0482r~-=\u0016+\u0000pc5U";
        objectArray[70] = "\u00125\f\u0003\u0017qRt\u0006\u000e-SyT{2-/\u0018>WRBoY4Z";
        objectArray[71] = "\u001b0Zn??\n.\u0005~\u0007\u03b0`5\u0012)ew\u001bc\u000e|7\u000e_b\u0002|=t\u000b8\u0019y\u0007";
        objectArray[72] = "X\fU$\u001d\u0006\u0013\u0003Esw#aH\u0015-\u001b\u0003\u0018\u000bKl\u0019";
        objectArray[73] = "L/\u001d'bW\u0018u\u0006\"X\u01fes!\u0014.$\u001c\u0003*\u001d $-";
        objectArray[74] = "f\u0018tvDo-\u0017d!.\u0541_\u0003c%Sd.\u001a}(\u0012\u000f";
        objectArray[75] = "\u000fD?NxaDK/\u0019\u0012\u02596\u0001t\u001e.z\nZ'\u0004j\u0001";
        objectArray[76] = "3\u0016g0\u0012p\u007f\u0004<-s`d\u0011 ?4p\rOm2Oe1\u0014>(\u000b\u001e3\u0016g0\u0012p\u007f\u0004<-s";
        objectArray[77] = "NQE\u0006v\u001e@HVGG\u000fMQY1 \bAYT\u001c.\bAPSwvO\u0010\\\u000f\u00186\u000e\u001aQ5\u001e7JBNNH+\u001f\u00107^\u001a,\f^\fK\t?\u0006 ";
        objectArray[78] = "AZk5KQ\nU{b!\u04eax\u0015yg]\u0000\b\u001epi]1";
        objectArray[79] = ",\u0015`\u0006\u0015^g\u001apQ\u007f\u0283\u0015\u000b'X\u0004Ng\u0005iPG";
        objectArray[80] = "#\u0017\u0010RAph\u0018\u0000\u0005+\u051a\u001aSP[Guc\u0010\u000e\u001aE";
        objectArray[81] = "\u0010\u0010\u001b)d_[\u001f\u000b~\u000eV)QZepP\u0012\u0013Pui?\u0017U\u001cga\u0004U_\f~\u000e";
        objectArray[82] = "2?%Q\u0011c<q-\u0012ap5h1G\u0004|5\u007f\"Navb|*J^m#i7*\u0000-=x;X\u000ec5;K";
        objectArray[83] = "\u0001_-7<5\u0000\u0004=6];Ws2b;3\\8,ac!T\t0f!>1\b5ta=X\tnd`\\";
        objectArray[84] = "+c\u0007m\u0004E;b\fmkUIn\u00079\t\u000028\u001bl[y wIe\u0012\u0002vk\u001c7k";
        objectArray[85] = "?\u00160\u0000'\u001ft\u0019 WM\u03bb\u0006\bw^6\u000ft\u00069Vu";
        objectArray[86] = "?\u0014\"t6\u0001t\u001b2#\\\u02db\u0006[>;`\u0000oZe+a";
        objectArray[87] = "\u0010{zj\u0004D\u0015n,vn\u03f0|k= \u001fR\u0000n(v\u0003";
        objectArray[88] = "Kc-yE\n\u001f96|\u007f\u024ftm$p\u0003A\u0004f-~\u0003p";
        objectArray[89] = "\u0006!6~\u001e\u0015R{-{$\u01709/?wX^I$6yXo";
        objectArray[90] = "\f\u000fo&\u0000\u001a\f\u000ff 8\u022dl[>.DW\u001cP7 Df\fTi D\rS\u00065/8\r\u0001\u0000/2\u0003\u0018\u0012\u0013%L";
        objectArray[91] = "\rMwgu,FBg0\u001f\u02ec4S09d<F]~1'";
        objectArray[92] = "\nOL&\u000e\u0001A@\\qd\u05013\tHmT\u000bSBG}\u0003";
        objectArray[93] = "\u0001=+_\u001dV\\&2\u001d#\u02b3:1.O[R\u00064*\u0018N0";
        objectArray[94] = "LW\u0000+H\u007fI\u0018V2/xX\u0019\u001bBU'Q\b]}\u0010rZi";
        objectArray[95] = "o{ZWmO$tJ\u0000\u0007\u0523V}C\u0004:Fgm\u001d\u001cv";
        objectArray[96] = "g2\u001fc\rzp?\u000b%c`a<\u001a5\u001ffgQ\u0019b\u0004hz0\u001c-Rq\u001d";
        objectArray[97] = "A$~5\u0013u[5p+\"lF%\\#FpMYbu\u001ca\\2='@n ";
        objectArray[98] = "7YS=5\ft\u0007\u0012?P\u000ea\u001e40+\u0014f\u0003\u000e0,\u0004\f\u0019\u000e5)\u0005e\u0005\r2=u7YS=5\ft\u0007\u0012?P";
        objectArray[99] = "Z\u0014f?\"\bT\ru~\u0013\u0018Y\u001dw5o\u000fN){2o\u0003R\u001dmNo\u0000[\ntrj\u0004\f\u001f\u0016%~\tL\f-0m\u001aFr";
        objectArray[100] = "^^[PJ^\u0015QK\u0007 \u02b6g\u001a\u001bYL[\u001eYE\u0018N";
        objectArray[101] = "h95Wk4#6%\u0000\u0001\u0269Q}u^m1(>+\u001fo";
        objectArray[102] = "S\\D3$6V\u0013\u0012*C7C\u0019e73+*X\u0013:\u007f,\u0016\u0003@ ;W";
        objectArray[103] = "\u0018g6\u0010\u0011b\r\";T!d\u0003c;(\\m\u0001i>\u0012Lm\u0000kGCLt\u001cg|V_g\u0016\u0019";
        objectArray[104] = "\u001c\u0014`\u0005BdW\u001bpR(kH\u0017PHSxB\u000eURNx\u007f\u0006}YE~H\u0011\u001b\bE8^TkY\u00145Xk";
        objectArray[105] = "\u0003gbZKo\u0003gk\\s\u036ccc>\b\u0019+\u001fc>\u0001\u001f";
        objectArray[106] = "\u0018\u0014^1eA\u0016DG!UN\u0018Tb=9a\u001cNN$8[uD\u001a-e[\u0018S\u001d?j!";
        objectArray[107] = "\u001bx3)qP\u0006q+%\u0016\u0352xb/1kL\u0003\u007f&)g";
        objectArray[108] = "~\u0019O.&\u0001sGCwJ0EioV\u0016{~\u0019O.&\u0001sGCw";
        objectArray[109] = "dV\u00139/IgZ\u000b#DFk^\u0013,\u0003V\u0002\\\u0013q|I?\\\u0002<\u007f8dV\u00139/IgZ\u000b#D";
        objectArray[110] = "\u000ba92\u0004\u0014@!6'c\u0001@cn6c\u0005J'k5\u0018SVr9L\t\u0007\u0007e5+\u0011\f@t\t'\u000e\u0007Bg22\u001d\u0014H\u0019";
        objectArray[111] = "yGwB\u00154n@eMo\"u\u0018g\u0016\u0003\u0003x\u0004}\b\u0013\u001dt\u0004f\toc%\u001f&\tS8v\u0005b";
        objectArray[112] = "p\u0018_\b\u0007F;\u0017O_m\u01b5I]\u0014XQ]u\u0006GB\u0015&\"\nO@\u0013\u001d7\u0019\\Jm";
        objectArray[113] = "\u0013\u001a5^)'X\u0015%\tC\u039d*\f>P!>QZ\"\u0005sG\u0010U.R8{K\u00064\u0016C";
        objectArray[114] = "f\u00059H(PmU6q\"O!.-\u0014 \"4\u0018z\u00134Yb\u0004/AM";
        objectArray[115] = "\u000b1\t#\u001d=\u0005(\u001ab,>\t;06M>\u001e:\u0002R\\gZ;\u0019/\\2\u001e+y9A<\u001d)B,R/\u0017W";
        objectArray[116] = "\\PLZI\u0011\b\nW_s\u025fc^ES\u000fZ\u0013UL]\u000fk";
        objectArray[117] = "kV\t^~GeO\u001a\u001fOVhV\u0015i(Qd^\u0018D&QdW\u001f/~\u00165[C@>W?VyF?\u0013gI\u0002\u0010#F50\u0019\u0010qAy[FB-N\u0005[\u0014D7S>N\u0007W=-";
        objectArray[118] = "[n%Bl^Q/c\u0019\u001cNRhSFuZDP\u007fKpLE\u0014}X\u007fQ\u0003%xKp\\?";
        objectArray[119] = "\u001f\u0019\t\u000es\u000e\\GH\f\u0016\u0010BiP\u000bp\u0018I\"N\b(\nA\u0013R\u000fj\u0015$\u0019\u000b[z\u0012]ZU\u001axw";
        objectArray[120] = "mHP\u0010\u001e5&\u0004@I`hff\\\u0018\u000fmpV;MPi!A\u0007\u0016\u0003se:";
        objectArray[121] = "p&oM7`0ge@\rP\bG\u0019gK@A,d\u0016f5.l%\u001ck";
        objectArray[122] = "85F\b+((5G\nRy\"\"[\u0011(s#(#\b4rz%G\u0019i\u007f5G^\n7b<}N\n6`E";
        objectArray[123] = "6\u0011\b\u007f\u007f~#T\u0005;Oj&\u0003>?3b-\ty=vg+UFx#lJ\u0013\u00076w37\u0006B;3\u0003";
        Object[] objectArray2 = objectArray;
        objectArray[124] = "7HI\t\"9|GY^H\u0133\u000e\f\t\u0000$<wOWA&";
    }

    private static Class calcClass_356(long l, long l2) {
        Class<?> clazz = null;
        int n = CustomFont.calcInt_429(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CustomFont.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1068(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1069(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1070(long l, long l2) {
        int n = CustomFont.calcInt_429(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CustomFont.calcClass_356(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CustomFont.calcClass_356(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CustomFont.calcField_1068(clazz3, string2, clazz2)) != null) {
                    CustomFont.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CustomFont.calcField_1069(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CustomFont.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CustomFont.calcClass_356(76295136181012L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1068(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1069(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1070(long l, long l2) {
        int n = CustomFont.calcInt_429(l, l2);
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
                clazz3 = CustomFont.calcClass_356(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CustomFont.calcClass_356(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CustomFont.calcMethod_1068(clazz, string, clazz2, n2, classArray2)) != null) {
                        CustomFont.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CustomFont.calcClass_356(76295136181012L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CustomFont.calcMethod_1069(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CustomFont.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CustomFont.calcClass_356(76295136181012L, 0L);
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

    private static MethodHandle calcMethodHandle_356(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00aa' || c == '\u00f8' || c == '\u00ff' || c == '\u00da') {
                field = CustomFont.calcField_1070(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CustomFont.calcMethod_1070(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_448(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CustomFont.calcMethodHandle_356(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_483(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CustomFont.class, "calcObject_447", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CustomFont.class, "calcInt_428", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CustomFont.class, "calcObject_448", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

