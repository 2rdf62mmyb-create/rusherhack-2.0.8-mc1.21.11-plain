/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.jar.JarFile;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.NameFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.client.impl.BigIntegerUtil;
import org.rusherhack.client.impl.JsonObjectUtil;
import org.rusherhack.client.impl.URLStreamHandlerUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class IPluginUtil
extends URLClassLoader {
    private final HashMap<String, byte[]> hashMap;
    private final File file;
    private static final boolean CONST_1718;
    private final HashMap<String, byte[]> hashMap_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public IPlugin calcIPlugin(JsonObjectUtil object) {
        long l = longValue ^ 0x56748F3F8251L;
        IPluginUtil iPluginUtil = object2;
        Object object2 = object;
        object = iPluginUtil;
        object2 = ((JsonObjectUtil)object2).getString_3();
        return (IPlugin)((IPluginUtil)object).loadClass(NameFix.fix(BigIntegerUtil.calcString_158((String)object2))).getDeclaredConstructor(new Class[3 ^ 3]).newInstance(new Object[2 & 5]);
    }

    public IPluginUtil(File object) {
        long l = longValue ^ 0x361DA68A1F53L;
        IPluginUtil iPluginUtil = object2;
        Object object2 = object;
        object = iPluginUtil;
        long cfr_ignored_0 = 0x1BF8A8C8F52CB03BL ^ l;
        ((URLClassLoader)object)("RusherHack-Plugin/" + ((File)object2).getName(), new URL[5 >> 3], JsonConfigurationUtil.class.getClassLoader());
        Object object3 = object;
        ((IPluginUtil)object3).hashMap = new HashMap();
        Object object4 = object;
        ((IPluginUtil)object).hashMap_1 = new HashMap();
        ((IPluginUtil)object).file = object2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void doVoid_503() {
        var1_1 = IPluginUtil.longValue ^ 121399718887405L;
        var3_2 = JsonObjectUtil.getInt_81();
        var6_3 = this;
        var7_4 = new JarFile(var6_3.file);
        var5_6 = var7_4.entries();
lbl7:
        // 4 sources

        while (true) {
            v0 = var5_6;
lbl9:
            // 2 sources

            while (v0.hasMoreElements()) {
                if (var3_2 != 0) ** GOTO lbl104
                ** GOTO lbl-1000
            }
            ** GOTO lbl103
            break;
        }
        {
            block19: {
                block18: {
                    catch (Exception var7_5) {
                        292421419565835800L ^ var1_1;
                        v1 = new Object[2];
                        v1[3 >> 2] = var6_3.file.getName();
                        v1[3 & 5] = var7_5;
                        JsonConfigurationUtil.CONST_4230.error("Error loading assets for plugin {0}", v1);
                        return;
                    }
lbl-1000:
                    // 1 sources

                    {
                        this = var5_6.nextElement();
                        if (!this.isDirectory()) break block18;
                        v0 = var5_6;
                        ** GOTO lbl9
                    }
                }
                var4_7 = var7_4.getInputStream(this);
                try {
                    var8_9 = var4_7.readAllBytes();
                    v2 = this.getName();
                    if (var3_2 == 0) {
                        3265909698928359466L ^ var1_1;
                        if (v2.contains(".class")) {
                            8960126928469338115L ^ var1_1;
                            8455441193587337778L ^ var1_1;
                            8321403803332090675L ^ var1_1;
                            var9_11 = this.getName().substring(2 & 5, this.getName().length() - 6).replace('/', '.');
                            v3 = var4_7;
                            var6_3.hashMap.put((String)var9_11, var8_9);
                            break block19;
                        }
                        v2 = var6_3.hashMap_1.put(this.getName(), var8_9);
                    }
                    v3 = var4_7;
                }
                catch (Throwable var8_10) {}
                v4 = var4_7;
                if (var3_2 != 0) ** GOTO lbl74
                if (v4 == null) ** GOTO lbl79
                {
                    try {
                        block20: {
                            v4 = var4_7;
lbl74:
                            // 2 sources

                            v4.close();
                            v5 = var8_10;
                            if (var3_2 == 0) break block20;
                            var9_11 = v5;
                            var8_10.addSuppressed((Throwable)var9_11);
lbl79:
                            // 2 sources

                            v5 = var8_10;
                        }
                        throw v5;
                    }
                    catch (Throwable var4_8) {
                        8869056478748861606L ^ var1_1;
                        v6 = new Object[3];
                        v6[5 >> 3] = this.getName();
                        v6[2 ^ 3] = var6_3.file.getName();
                        v6[2] = var4_8;
                        JsonConfigurationUtil.CONST_4230.error("Error loading file {0} in plugin {1}", v6);
                        if (var3_2 != 0) ** break;
                        ** continue;
                    }
lbl103:
                    // 2 sources

                    var7_4.close();
lbl104:
                    // 2 sources

                    return;
                }
            }
            if (v3 == null) ** GOTO lbl7
            var4_7.close();
            ** GOTO lbl7
        }
    }

    @Override
    public InputStream getResourceAsStream(String object) {
        block0: {
            long l = longValue ^ 0xB54CDD462FEL;
            IPluginUtil iPluginUtil = object2;
            Object object2 = object;
            object = iPluginUtil;
            if (!CONST_1718) break block0;
            long cfr_ignored_0 = 0x47F2DD5ACDE58873L ^ l;
            JsonConfigurationUtil.CONST_4230.info("PluginClassLoader getResourceAsStream: " + (String)object2);
        }
        return super.getResourceAsStream((String)object2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        IPluginUtil.longValue = VectorUtil.calcUtil3_2(5746426112009406905L, 5064615799713962954L, MethodHandles.lookup().lookupClass()).calcLong_10(186083259619774L);
                        var20 = IPluginUtil.longValue ^ 106745921972942L;
                        IPluginUtil.listOfObject = new Object[69];
                        IPluginUtil.listOfString_2 = new String[69];
                        IPluginUtil.doVoid_504();
                        IPluginUtil.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[13];
                        var16_4 = 0;
                        var15_5 = "\u00ae\u009eo\u00b6;\u00fb\u00ee9\u0018\u00ec\u00be\u00f6\u009f\u00dcgS\u009b\u00a6p\u00bd\u0018\u0000\u00fd\u0080(\u00cf\u0084\u00b2\u00c5\u00f3\u0013q(\u00ac h\u000e\u00c7dD\u00ea\u00c6\u0095\u008a\u00can\b\u00ac\u0010\u00b6.@\u00e6\u0087U\u0092\u00ee\u0017\u00bc>.PSIiHw5\u00c1\u00f6\u00fd\u00cad\u00f5\u00bd\u00de | \u0088\u0082\u00dfg\u00beG\u00bbL\u00ae\u0093n\r\u009c9\u00c1W$\th\u0005\u0099\u0016\u0084.\\\u00f7\u0016T\u00c8\u001d>\u001d]\u00f8\th\u00d0hP \u00a3b\u008c\u0097\\\u001e\u00c0s\u009dmF\u00ac\u00ef\u00daM\u00c2u\u00b5D\u0010n?yd\u00ba\u00a2\u00a89\u00e5\u00fb9S\u000f\u0014\"\u00f4@\u001aJ\u00d4X)VN\u00e2\u00a8\u0004h\u00c2+\u00e3\u001f1\u00f6EK\u00fc\u0097K\u001c\u0000\u00a6\u008e2\u00a1\u00c7\u00d8\u00f7!\u00ecj\u0098\u009ed\u000e\u0086\u00f0\u0012\u00d2\u00e7j\u0014\u00c9\u000bF\u00a4\u00b2^\u008a\u008a\u0012\u00a5%E\u00f3\u00c9I\u00ca\u0084x\u0081\u0010\u00b9\u00a2Z\u00da\u00c5\u00f5o\u00a6\u00aa<\u00bb\u00bc\"c\u001f\u0018(\u00b2}\u00a9\u00aaD\u00f6\u00a0Una\u00a1\u0016\u001b$\rvH\u00efr\u00c8\u00a3F\u0095\u0004\u00de1\u00e7\u00d5\u00f4.\u00e7alY:'n=x\u00128\u00d0w:@QR\u00a6\u00d3+{\u0005qT\u00c7\u000b\u0011nT\u00fb\u00a9\u00de\u00c9\u00ef\u00act\u00aa\u00a6\u0080\u00cb\u00a62C\u00ae\u00d3\u00f6.\u00db\u00f5\u0003C\u0093\u00b6\u00a3\u0017#.\u00a7\u00d3\u0004\u000e\u00a6\u0089\u00ed\u0011\u00adf(\u007f\u00b5L\b\"\u0098\u0001<|U\u008a7I\u009fG\u00a4\u009f\u009bQ\u00ce\u00f98zSX.\u009dO\u00d0\u00ac.\u0011\u0087\u00ac\u0007\u009b$c\u00f9u8\u007f\n\b\u00d4w\u0004\u00be\u00c3\u00cb\u0083d\u008e\u00b1mc\"?M\u00a5\u00e7e\u0017\u0083\u00c6\u0002\u0092-\u00a1\u00b7\t2\u00c0\u00e2\u00daZx^\u00eecEy\u0012\u00b5\u00dc}M\u0085\t\u00c1*\u00c8\u00aa\u008f\u00b2\u00e3%@_F\u00f73\u00d4\u0081u=\u00fb\u00bf\u00d1\u00ac!8D\u0018\u00a2\u0097\u00c3$Q\u00ec\f\u00f1\u001f\u00fe\u00f1jV\u00d2s\u00fd\u00ab\u00b1\u00cb\u00cc\r\u00ef\u00b15(\u00bc\u009e\u0002u\u00b2\u00ed\u00c8\u0090}\u0091sE_i\u00a6\u00f9\u00d0\u00ef\u00ef\u001c\u00db\u00c2\u00f3";
                        var17_6 = "\u00ae\u009eo\u00b6;\u00fb\u00ee9\u0018\u00ec\u00be\u00f6\u009f\u00dcgS\u009b\u00a6p\u00bd\u0018\u0000\u00fd\u0080(\u00cf\u0084\u00b2\u00c5\u00f3\u0013q(\u00ac h\u000e\u00c7dD\u00ea\u00c6\u0095\u008a\u00can\b\u00ac\u0010\u00b6.@\u00e6\u0087U\u0092\u00ee\u0017\u00bc>.PSIiHw5\u00c1\u00f6\u00fd\u00cad\u00f5\u00bd\u00de | \u0088\u0082\u00dfg\u00beG\u00bbL\u00ae\u0093n\r\u009c9\u00c1W$\th\u0005\u0099\u0016\u0084.\\\u00f7\u0016T\u00c8\u001d>\u001d]\u00f8\th\u00d0hP \u00a3b\u008c\u0097\\\u001e\u00c0s\u009dmF\u00ac\u00ef\u00daM\u00c2u\u00b5D\u0010n?yd\u00ba\u00a2\u00a89\u00e5\u00fb9S\u000f\u0014\"\u00f4@\u001aJ\u00d4X)VN\u00e2\u00a8\u0004h\u00c2+\u00e3\u001f1\u00f6EK\u00fc\u0097K\u001c\u0000\u00a6\u008e2\u00a1\u00c7\u00d8\u00f7!\u00ecj\u0098\u009ed\u000e\u0086\u00f0\u0012\u00d2\u00e7j\u0014\u00c9\u000bF\u00a4\u00b2^\u008a\u008a\u0012\u00a5%E\u00f3\u00c9I\u00ca\u0084x\u0081\u0010\u00b9\u00a2Z\u00da\u00c5\u00f5o\u00a6\u00aa<\u00bb\u00bc\"c\u001f\u0018(\u00b2}\u00a9\u00aaD\u00f6\u00a0Una\u00a1\u0016\u001b$\rvH\u00efr\u00c8\u00a3F\u0095\u0004\u00de1\u00e7\u00d5\u00f4.\u00e7alY:'n=x\u00128\u00d0w:@QR\u00a6\u00d3+{\u0005qT\u00c7\u000b\u0011nT\u00fb\u00a9\u00de\u00c9\u00ef\u00act\u00aa\u00a6\u0080\u00cb\u00a62C\u00ae\u00d3\u00f6.\u00db\u00f5\u0003C\u0093\u00b6\u00a3\u0017#.\u00a7\u00d3\u0004\u000e\u00a6\u0089\u00ed\u0011\u00adf(\u007f\u00b5L\b\"\u0098\u0001<|U\u008a7I\u009fG\u00a4\u009f\u009bQ\u00ce\u00f98zSX.\u009dO\u00d0\u00ac.\u0011\u0087\u00ac\u0007\u009b$c\u00f9u8\u007f\n\b\u00d4w\u0004\u00be\u00c3\u00cb\u0083d\u008e\u00b1mc\"?M\u00a5\u00e7e\u0017\u0083\u00c6\u0002\u0092-\u00a1\u00b7\t2\u00c0\u00e2\u00daZx^\u00eecEy\u0012\u00b5\u00dc}M\u0085\t\u00c1*\u00c8\u00aa\u008f\u00b2\u00e3%@_F\u00f73\u00d4\u0081u=\u00fb\u00bf\u00d1\u00ac!8D\u0018\u00a2\u0097\u00c3$Q\u00ec\f\u00f1\u001f\u00fe\u00f1jV\u00d2s\u00fd\u00ab\u00b1\u00cb\u00cc\r\u00ef\u00b15(\u00bc\u009e\u0002u\u00b2\u00ed\u00c8\u0090}\u0091sE_i\u00a6\u00f9\u00d0\u00ef\u00ef\u001c\u00db\u00c2\u00f3".length();
                        var14_7 = 48;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = IPluginUtil.calcString_375(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "dX\u00ac\u0016\u00c4U\u00c7\u0086\u00bbh\u00c5\u00b2\u009d\u00d9\u00d2\u0004^\u001a\u0002\u00abD\u009a;#I\u00b1\u00f0'n\u00af\u0006z\u0010\u008a\u00cd\u009fcQc\u00e4\u001c\u00cb\u0014\u00ec\u0088\u00cdH\u0082\u0011)\u00f5fM\u00a7d\u00c2\u00de\u008aq\u0097\u009d\u0003\tr81l\u00eb\u0090\u00b1\u0019\u009a.\u0081M\u00af\u00a4\u0004|/laE\u00d7\u00bc\u000e[\u000e\u00fa\"U\u00d6\u00aa[ \u00ad>\u00f0\u00e0)\u00edp\u0083\u000b\u00c3XB\u00b9\u0096\u00ecl\u0095\u00e5X\u00de4\u00d0`\u00f5e\u00b8";
                            var17_6 = "dX\u00ac\u0016\u00c4U\u00c7\u0086\u00bbh\u00c5\u00b2\u009d\u00d9\u00d2\u0004^\u001a\u0002\u00abD\u009a;#I\u00b1\u00f0'n\u00af\u0006z\u0010\u008a\u00cd\u009fcQc\u00e4\u001c\u00cb\u0014\u00ec\u0088\u00cdH\u0082\u0011)\u00f5fM\u00a7d\u00c2\u00de\u008aq\u0097\u009d\u0003\tr81l\u00eb\u0090\u00b1\u0019\u009a.\u0081M\u00af\u00a4\u0004|/laE\u00d7\u00bc\u000e[\u000e\u00fa\"U\u00d6\u00aa[ \u00ad>\u00f0\u00e0)\u00edp\u0083\u000b\u00c3XB\u00b9\u0096\u00ecl\u0095\u00e5X\u00de4\u00d0`\u00f5e\u00b8".length();
                            var14_7 = 64;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = IPluginUtil.calcString_375(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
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
                IPluginUtil.listOfString = var18_3;
                IPluginUtil.listOfString_1 = new String[13];
                IPluginUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u00d2c\u0088\u0001i\u00b2\u00a8\u0011\u00fe\u00b6\f\u009a\u009a\u00c4Y\f\u0010-K\u00ec\u00e7b\u00f12";
                var5_15 = "\u00d2c\u0088\u0001i\u00b2\u00a8\u0011\u00fe\u00b6\f\u009a\u009a\u00c4Y\f\u0010-K\u00ec\u00e7b\u00f12".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        IPluginUtil.listOfLong = var6_12;
        IPluginUtil.listOfInteger = new Integer[3];
        4142652074858117132L ^ var20;
        6460165516953641715L ^ var20;
        7141652351509814395L ^ var20;
        IPluginUtil.CONST_1718 = System.getProperty("rusherhack.pluginDebug", "false").equals("true");
        IPluginUtil.listOfString[3] = "\u00c7\u0092\n\u00cf\u00ad]2a";
        IPluginUtil.listOfString[5] = "jL<B#\u00d1\n^";
        IPluginUtil.listOfString_2[4] = "java/lang/Boolean";
        IPluginUtil.listOfString_2[7] = "java/lang/Void";
        IPluginUtil.listOfString_2[9] = "java/lang/Integer";
        IPluginUtil.listOfString_2[15] = "java/lang/Character";
    }

    @Override
    public URL findResource(String object) {
        Object object2;
        block8: {
            boolean bl;
            long l;
            block7: {
                l = longValue ^ 0x6956502C30B5L;
                int n = JsonObjectUtil.getInt_80();
                IPluginUtil iPluginUtil = object3;
                Object object3 = object;
                object = iPluginUtil;
                bl = CONST_1718;
                if (n == 0) break block7;
                if (bl) {
                    long cfr_ignored_0 = 0x1D78B3348128F69FL ^ l;
                    JsonConfigurationUtil.CONST_4230.info("PluginClassLoader findResource: " + (String)object3);
                }
                object2 = object;
                if (n == 0) break block8;
                bl = ((IPluginUtil)object2).hashMap_1.containsKey(object3);
            }
            if (bl) {
                try {
                    long cfr_ignored_1 = 0x53734C82424BDDCEL ^ l;
                    return new URL("rusherhack_plugin_resource", null, -1, (String)object3, new URLStreamHandlerUtil((IPluginUtil)object));
                }
                catch (MalformedURLException malformedURLException) {
                    malformedURLException.printStackTrace();
                }
            }
            object2 = object;
        }
        return super.findResource((String)object3);
    }

    @Override
    @Nullable
    public URL getResource(String object) {
        block0: {
            long l = longValue ^ 0x588861EFD511L;
            IPluginUtil iPluginUtil = object2;
            Object object2 = object;
            object = iPluginUtil;
            if (!CONST_1718) break block0;
            long cfr_ignored_0 = 0x6901EB4DC8858C32L ^ l;
            JsonConfigurationUtil.CONST_4230.info("PluginClassLoader getResource: " + (String)object2);
        }
        return super.getResource((String)object2);
    }

    @Override
    public Class<?> loadClass(String object) {
        long l = longValue ^ 0x7EBAF284636BL;
        IPluginUtil iPluginUtil = object2;
        Object object2 = object;
        object = iPluginUtil;
        if (CONST_1718) {
            long cfr_ignored_0 = 0x52C78A38DFA4CFACL ^ l;
            JsonConfigurationUtil.CONST_4230.info("PluginClassLoader loadClass: " + (String)object2);
        }
        return super.loadClass(NameFix.fix(BigIntegerUtil.calcString_158((String)object2)), 3 >> 2);
    }

    @Override
    public void close() {
        super.close();
    }

    @Override
    public Class<?> findClass(String object) {
        Object object2;
        block6: {
            boolean bl;
            block5: {
                long l = longValue ^ 0x15982AC6ED84L;
                int n = JsonObjectUtil.getInt_80();
                IPluginUtil iPluginUtil = object3;
                Object object3 = object;
                object = iPluginUtil;
                bl = CONST_1718;
                if (n == 0) break block5;
                if (bl) {
                    long cfr_ignored_0 = 0x176B7904E216DBBEL ^ l;
                    JsonConfigurationUtil.CONST_4230.info("PluginClassLoader findClass: " + (String)object3);
                }
                object2 = object;
                if (n == 0) break block6;
                bl = ((IPluginUtil)object2).hashMap.containsKey(object3);
            }
            if (bl) {
                byte[] byArray = ((IPluginUtil)object).hashMap.get(object3);
                return ((ClassLoader)object).defineClass((String)object3, byArray, 3 ^ 3, byArray.length);
            }
            object2 = object;
        }
        return super.findClass((String)object3);
    }

    private static Throwable calcThrowable_17(Throwable throwable) {
        return throwable;
    }

    private static String calcString_375(byte[] byArray) {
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

    private static String calcString_376(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x45BF;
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
            IPluginUtil.listOfString_1[n2] = IPluginUtil.calcString_375(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_572(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IPluginUtil.calcString_376(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_636(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_570(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1FBB;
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
            IPluginUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_571(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = IPluginUtil.calcInt_570(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_637(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_572(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 45;
            case 2 -> 38;
            case 3 -> 63;
            case 4 -> 56;
            case 5 -> 1;
            case 6 -> 21;
            case 7 -> 7;
            case 8 -> 53;
            case 9 -> 46;
            case 10 -> 43;
            case 11 -> 6;
            case 12 -> 50;
            case 13 -> 48;
            case 14 -> 9;
            case 15 -> 13;
            case 16 -> 44;
            case 17 -> 33;
            case 18 -> 17;
            case 19 -> 8;
            case 20 -> 29;
            case 21 -> 57;
            case 22 -> 52;
            case 23 -> 32;
            case 24 -> 49;
            case 25 -> 61;
            case 26 -> 41;
            case 27 -> 39;
            case 28 -> 35;
            case 29 -> 30;
            case 30 -> 58;
            case 31 -> 36;
            case 32 -> 24;
            case 33 -> 31;
            case 34 -> 0;
            case 35 -> 18;
            case 36 -> 14;
            case 37 -> 19;
            case 38 -> 5;
            case 39 -> 22;
            case 40 -> 15;
            case 41 -> 28;
            case 42 -> 26;
            case 43 -> 54;
            case 44 -> 37;
            case 45 -> 3;
            case 46 -> 55;
            case 47 -> 27;
            case 48 -> 4;
            case 49 -> 10;
            case 50 -> 2;
            case 51 -> 40;
            case 52 -> 25;
            case 53 -> 12;
            case 54 -> 62;
            case 55 -> 60;
            case 56 -> 16;
            case 57 -> 59;
            case 58 -> 42;
            case 59 -> 47;
            case 60 -> 34;
            case 61 -> 20;
            case 62 -> 51;
            default -> 11;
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
        IPluginUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_504() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ";\u0005K XK0\nZo%^\"\u0010X,";
        objectArray[1] = "\b~\u0003:)\u001d\u0003q\u0012uT\u0005\u0010v\u001b<";
        objectArray[2] = "!>\u0014AM3=$\u0016\u001dW'-']\fP4+b\u0010\u0000R+/\"\u0017A|)#!\u0012\u0001[\u0013:%\u001f\u001c";
        objectArray[3] = "\b\u0015D\"\u001a\u0000\u0003\u001aUm{\u000e\b\u0011Q7";
        objectArray[4] = Boolean.TYPE;
        IPluginUtil.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "\\\u0004\u001cn\r\u0001@\u001e\u001e2\u0017\u0015P\u001dU#\u0013\u001dV\u0018\u000fn\u001e\u0004ZX\u001d%\u001e\u0000F\u0004\u001en\u001c\u001b^\u001b\u001a.\u001bZR\u0004\u001cn:\u001aP\u001e\u001a.\u000b&V\u0010\u001e2\u001a\u001aP\u0013";
        objectArray[6] = "k\u000eX){\u0016d\u001b\u0000\u00054\u0014g\u0000\\%0\u001cT=b\r-\u001bd\u001fZ!:\u0016";
        objectArray[7] = Void.TYPE;
        IPluginUtil.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "\u0017\u0016R@6\n\u000b\fP\u001c,\u001e\u001b\u000f\u001b\r(\u0016\u001d\nA@-\u0012\b\b\u001b\u03e6";
        objectArray[9] = Integer.TYPE;
        IPluginUtil.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = "3JY;\u007f-/P[ge9?S\u0010vb*9\u0016Rzj?5VY;A7;_[g";
        objectArray[11] = "B:rc>^^ p?$JN#;. BH&ac%F]$;\u0135";
        objectArray[12] = "S1(\u001e\u007f\u001dM92Q\u0019\tJ8\u0013\u001e!";
        objectArray[13] = "'Y\u001b\\0M;C\u0019\u0000*Y+@R\u0011.Q-E\b\\\u041d";
        objectArray[14] = "NzX}\")EuI2X-VtY}n)A";
        objectArray[15] = Character.TYPE;
        IPluginUtil.listOfString_2[15] = "java/lang/Character";
        objectArray[16] = "\u001bw\n\u0004\u0002n\u001e8:\f@b";
        objectArray[17] = "\u00054\u000b'D'\u001b<\u0011h\u0010;\u001f{'/\u001a\u0017\u0001!\u000f?";
        objectArray[18] = "?Kq|d_!Ck3 K'\u0004M|8l<Fb";
        objectArray[19] = ";\r\u0015C1/>B*Lo3%?\u0017Pz'<";
        objectArray[20] = "Q\f";
        objectArray[21] = "\rj?,p/\u0011p=pj;\u0001svam(\u000764me=\u000bv?,K\u0016\r\u007f";
        objectArray[22] = "\u00189|uOsm\u0019wz^<\f\u0017|qZfx";
        objectArray[23] = "ZjW0*_DbM\u007fADEfD#e^YdO";
        objectArray[24] = "=25\u0017s\n6=$X\u001e\u000e6!\u0010\u0013,\u00132= \u0013";
        objectArray[25] = "_8*=;_T7;rV_T*/";
        objectArray[26] = "h\u0012\u0005#R\b\u001d2\u000e,CGp2\u000e1WR";
        objectArray[27] = "`S#LV^k\\2\u0003\nWl^0N\f\u001cI];^\f@\u007fQ!B\n";
        objectArray[28] = "(OtR_\u0004]o\u007f]NK<atVJ\u0011H";
        objectArray[29] = "Bv";
        objectArray[30] = "DX*'x6\u001e\u0019m)\u0016\u0433y\u001aj&t(H^o uJ";
        objectArray[31] = "o\u007f-UU\u0004gp-^:\u000e;l$[Q\u0019V}2\u0002K\u0011:.{\f@t?fpC_\u0018l/~H:M=y']JE2y,2";
        objectArray[32] = ")\u000bQ+E\u0015)\u0004Z8%\u0007.\u0011m?@\u0005CT@;B\u00073\\O;Ih";
        objectArray[33] = "\u001aV5D\u0016\u0018TB4GjICRm9SCH[eI[LHP\n\u0005\u0014WF\u0002zY\u000fO[<";
        objectArray[34] = "\"E\u0018\u000b\u00197%R\u0018\u0007r\u0004\u001d\u0010\n\n\u0015-e\u0010\u001bZ\u0018";
        objectArray[35] = "$!J:Sl6sC7>:\"0`b[8OuMfY:?}BfRU";
        objectArray[36] = "\b1\u0012\"O:\u001ac\u001b/\"b\u0018\u0010\u001fiOh\u001f;\u0004b\"8\u000e \u0014,M;Y`\u0007\u0013";
        objectArray[37] = "{;Z\u0005@Z gB\u0007.\u0511JeJJSAz+^KP";
        objectArray[38] = "H1%}C%Zg*<,v@l4l,!Zt,?\\}Al1\u0001";
        objectArray[39] = "v&Jss\u0014~)Jx\u001c\u001f2'\\hf\u0005)\"'*f\u0000-/\u0016nc\u0006,M\u0019nx\u0006-|]k~\u0007OtLy{\u000b?|Cypd";
        objectArray[40] = "Va\u0017p@0\f P~.\u03d3k#WqL.ZgRwML";
        objectArray[41] = "f5\u0001Xqbjl[A\u0014fgl\topx@t\u0019Ko\u001cin[\u001dlae{\u001aZ\u0014";
        objectArray[42] = "./\u001a)\u001cg!)_j\u007f>\"+\"0\u0004$&2\b;\u007f;v.\t3\u0003h0oYVEe7(\u0006&\u0002e%-c";
        objectArray[43] = "\u0019F$@z|W\u00042\u0004\u0015\"%F=\u0014raUN2\u0014y\u000e\u001c\u0014;\u001ez~\u0014\u001b;\u0015\u0015";
        objectArray[44] = "?\u0018\n\u0016\u001cb`\u0017_\u0005dyy\u0012W\u0000?}j\u0018R \u001ehh\u001e1@\u001a~`MA\u001c\u0001f}s";
        objectArray[45] = "8WcJB#'\u0014dW{+/_fW{\u007f>HfB\u000bw1Hm-\u0018\u007f/OdQK9n\u001f\u0001\u0011\u000596\u001bqM\u001e!+%";
        objectArray[46] = "LI\u000eW\rk\u0011[\roSySxH\bDyU\\Co\u0005\u007fBG]\u001f\rpBL2VWyHOB^XyC \u000b\u0004Qs@P\u0003\u000bQx/";
        objectArray[47] = "G}L\u00177\u0016K$\u0016\u000eR\u0003O*S\u0004RTU2KW\"\bN*Vi";
        objectArray[48] = "Vsg92yQdg5Y\u0203i&u8>c\u0011&dh3";
        objectArray[49] = "\tt$\u001b\u0016h\tet\u0016m\u007fThKFPhEq;\u0001Pz@\u0014qA\u0015l\\d6A\u0007i9";
        objectArray[50] = "7P\u001b\u0015\u0014H%\u0006\u0014T{\u001d=\u0016\u000b\b\u0016\u000b[\u0005\u0012\u0010\u001c\u001f2[AV\u000bp";
        objectArray[51] = "fHgn\u0001m/\b> `-_\b4q\u0007n/\u0000;q\f\u0001fZ2{\u000fqnU2p`";
        objectArray[52] = "\u007fs.k\r\u0012xd.gf\u0017'\u007f0N\u0002\u001a;m\\<\r\u001e'y,4\u0002\u001e,\u0016==\\\u0010%d`f\u001e\u0011@";
        objectArray[53] = "<W{R\u001d\u0012;@{^v\u001fn\\hZ\u001b8g[rGvJh_nS\u0006Bg_e<\u0015\u0018=\tqA\u0019\r|N\t\u0002\f\u0017aP8F\t\u0011`27F\u0012\u0011a\u0003sC\u0014\u0010\u0003S1\u0006\u0015\u0016q\u000ejD\u0014s";
        objectArray[54] = "|\u0011\u0001\u0001C't\u001e\u0001\n,:<\u0007\u0005\u0002WW\u007fG\u0014\u001aI'8G\u0006\u001f,l(\u0006\u0006YCo\u007fF\u0015f";
        objectArray[55] = ":n\u000ehb/`/If\f\u0220\u0007+_`k<w#P``S";
        objectArray[56] = "X,\u001b!n\u000bX=K,\u0015\u0018\u000f*\b/t\u0015\u0013\u000f\u00197\u0015IU4\b#e\u000eU&\rF.\u001e\u0014&K)-IT5t";
        objectArray[57] = "\u0002:\u0010\u0012\u000b\u0016\n5\u0010\u0019d\u0002V7\u0012\t\u0004f\u0005+\u0019\u0017\u0006WA.\u001f\u0016d";
        objectArray[58] = "v\u0012A}\u001a\f+I\u0003|\u007f\u0011zV7s\u0014\u001a~P\u0016r4\u0019qQ\u0007d\u0002\u0015kM\u0001\u001e\u001e\u0012kH\u001d~\u0010BgI{\u007f\u0004\u0007hIDp\u0002B+*";
        objectArray[59] = "Qo\u0018\u0013qqVx\u0018\u001f\u001a\u021bn6\u0014\u0002y.\u001ej\u000f\u001ad\u0010";
        objectArray[60] = "xC[\u0011!D\u007fT[\u001dJLGO\u0013\u0015q\u001e#FVCv%.\u001cCDqA'Y\u0015CJ";
        objectArray[61] = "}$(C!+u+(HN0#)9M/=?O*Z/ '\u007f:\u001fw9Dt(X$d+w\u007f\u00187[";
        objectArray[62] = "n~Tw\u0018D|([6w\u0013o8\u007fm\u000f\u0001~\u001fBq\u001a\u0015gDUf\u001bMo}G4\u0012@\u0002(\u000eo\t\u0019|$W5\u0010|";
        objectArray[63] = "sD\u0006k\u0004etS\u0006go\u04e9L\u001a\u0019y\u0005;#\u0019N9\u0016";
        objectArray[64] = ";\u000eFC\u0019ge]\u0000Tvh9\u001dCi\u0012c1\u0000YXv4i\u0015CA\u0006si\u0007F$";
        objectArray[65] = ">\u0002wd+O7G!c\u0010B;TF\"hS-Uf$}GWQ'5+\u00103Xbc,+kFb<.[7]z!\u0010";
        objectArray[66] = "4CH2@,3TH>+\u017b\u000bL\\&V-vLS-E";
        objectArray[67] = "m\u000e~\u0006\u0002\u00143]8\u0011m\u001dk\u0016B\u0006\u0017\u0010O\tj\u0004\u0000\u001b~\u0016\u0007Z\u0000\u0001hRhYWA{m";
        Object[] objectArray2 = objectArray;
        objectArray[68] = "p\u0010'G\u001e0p\u0001wJe0=\fH\u001aX0<\u00158]X\"9pr\u001d\u001d4%\u00005\u001d\u000f1@JuX\u0019-0\ruJ\u001cH";
    }

    private static Class calcClass_441(long l, long l2) {
        Class<?> clazz = null;
        int n = IPluginUtil.calcInt_572(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IPluginUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1323(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1324(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1325(long l, long l2) {
        int n = IPluginUtil.calcInt_572(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = IPluginUtil.calcClass_441(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IPluginUtil.calcClass_441(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IPluginUtil.calcField_1323(clazz3, string2, clazz2)) != null) {
                    IPluginUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IPluginUtil.calcField_1324(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IPluginUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IPluginUtil.calcClass_441(219249080754038L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1323(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1324(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1325(long l, long l2) {
        int n = IPluginUtil.calcInt_572(l, l2);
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
                clazz3 = IPluginUtil.calcClass_441(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IPluginUtil.calcClass_441(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IPluginUtil.calcMethod_1323(clazz, string, clazz2, n2, classArray2)) != null) {
                        IPluginUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IPluginUtil.calcClass_441(219249080754038L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IPluginUtil.calcMethod_1324(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IPluginUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IPluginUtil.calcClass_441(219249080754038L, 0L);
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

    private static MethodHandle calcMethodHandle_441(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == '\u00db' || c == '\u00d2' || c == '\u00c0') {
                field = IPluginUtil.calcField_1325(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00db' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IPluginUtil.calcMethod_1325(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_573(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IPluginUtil.calcMethodHandle_441(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_638(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IPluginUtil.class, "calcObject_572", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IPluginUtil.class, "calcInt_571", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(IPluginUtil.class, "calcObject_573", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

