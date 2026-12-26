/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.utils;

import java.awt.Color;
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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ColorUtils {
    public static final HashMap<String[], Color> COLOR_MAP;
    private static String[] listOfString;
    private static final long longValue;
    private static final String[] listOfString_1;
    private static final String[] listOfString_2;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_3;

    public static int getRainbowRGB(long l, float f, float f2, float f3) {
        long l2 = longValue ^ 0x6902761FA804L;
        float f4 = f;
        f = f3;
        f3 = f4;
        long l3 = System.currentTimeMillis() + l;
        f3 = Math.max(360.0f / (0.05f * f3), 1.0f);
        return Color.HSBtoRGB((float)(l3 % (long)((int)f3)) / f3, f2, f);
    }

    public static Color transparency(Color color, int n) {
        long l = longValue ^ 0x609F042D19D7L;
        int n2 = n;
        Color color2 = color;
        return new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), n2);
    }

    public static Color getRainbow(long l, float f, float f2, float f3) {
        long l2 = longValue ^ 0x3656CA1F10D3L;
        float f4 = f;
        f = f3;
        f3 = f4;
        return new Color(ColorUtils.getRainbowRGB(l, f3, f2, f));
    }

    public static int getHex(int n, int n2, int n3, int n4) {
        long l = longValue ^ 0x1A3C83A23802L;
        int n5 = n;
        n = n4;
        n4 = n5;
        long cfr_ignored_0 = 0x256B5D022C5F8018L ^ l;
        long cfr_ignored_1 = 0x27BEAA49117B7936L ^ l;
        long cfr_ignored_2 = 0x6EECDE801274A73EL ^ l;
        return n << 24 | n4 << 16 | n2 << 8 | n3;
    }

    public static int getGradientRGB(Color[] colorArray, long l, float f) {
        int n;
        block2: {
            int n2;
            long l2 = longValue ^ 0x7FC30B84E2FDL;
            Color[] colorArray2 = colorArray;
            int[] nArray = new int[colorArray2.length];
            int n3 = Timer.getInt_110();
            n = n2 = 3 & 4;
            while (n < colorArray2.length) {
                int n4 = n2++;
                nArray[n4] = colorArray2[n4].getRGB();
                n = n2;
                if (n3 == 0) {
                    continue;
                }
                break block2;
            }
            n = ColorUtils.getGradientRGB(nArray, l, f);
        }
        return n;
    }

    public static int transparency(int n, int n2) {
        long l = longValue ^ 0x14FD2EFC650CL;
        int n3 = n;
        n = n2;
        n2 = n3;
        long cfr_ignored_0 = 0x810F62898E5BC45L ^ l;
        long cfr_ignored_1 = 0x27BEA488BC252438L ^ l;
        long cfr_ignored_2 = 0x36BCAC41E4D1C479L ^ l;
        long cfr_ignored_3 = 0x27BEA488BC252438L ^ l;
        long cfr_ignored_4 = 0x6EECD041BF2AFA30L ^ l;
        long cfr_ignored_5 = 0x36BCAC41E4D1C479L ^ l;
        long cfr_ignored_6 = 0x6EECD041BF2AFA30L ^ l;
        long cfr_ignored_7 = 0x36BCAC41E4D1C479L ^ l;
        return n << 24 | (n2 >> 16 & 0xFF) << 16 | (n2 >> 8 & 0xFF) << 8 | n2 & 0xFF;
    }

    public static int interpolateColor(int n, int n2, double d) {
        long l = longValue ^ 0xD92FAADBCECL;
        int n3 = n;
        float[] fArray = ColorUtils.getRGBA(n3);
        float[] fArray2 = ColorUtils.getRGBA(n2);
        double d2 = (double)fArray[2 & 5] + d * (double)(fArray2[3 ^ 3] - fArray[2 & 5]);
        double d3 = (double)fArray[5 >> 2] + d * (double)(fArray2[4 ^ 5] - fArray[2 ^ 3]);
        double d4 = (double)fArray[2] + d * (double)(fArray2[2] - fArray[2]);
        d = (double)fArray[3] + d * (double)(fArray2[3] - fArray[3]);
        int n4 = Timer.getInt_110();
        d2 *= 255.0;
        d3 *= 255.0;
        d4 *= 255.0;
        d *= 255.0;
        long cfr_ignored_0 = 0x810EF474CB465A5L ^ l;
        long cfr_ignored_1 = 0x27BEBDE76874FDD8L ^ l;
        long cfr_ignored_2 = 0x6EECC92E6B7B23D0L ^ l;
        int n5 = (int)(Math.round(d) << 24 | Math.round(d2) << 16 | Math.round(d3) << 8 | Math.round(d4));
        if (n4 != 0) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
        return n5;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ColorUtils.longValue = VectorUtil.calcUtil3_2(-7154702661168894220L, 5573406869172920709L, MethodHandles.lookup().lookupClass()).calcLong_10(213868979896973L);
                        var20 = ColorUtils.longValue ^ 117607617472611L;
                        ColorUtils.listOfObject = new Object[74];
                        ColorUtils.listOfString_3 = new String[74];
                        ColorUtils.doVoid_1207();
                        ColorUtils.map = new HashMap<K, V>(13);
                        ColorUtils.setStringArray_29(null);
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
                        var18_3 = new String[17];
                        var16_4 = 0;
                        var15_5 = "W\u0002\u008f\u0016>\u0083\u00f7\u00c7}0H\u00c6\u00e2\u00dbT\u00d0\u0012O\u00c3\u0018>\u00b2#\u00df8\u00c0\u0017C\u0092\u009c\u00f1\u0016\u0010\u00ff\u00c5\u00ac\u00f0\u0014\u00a5.\u00aa\u001b\u0017\u00e2z~\u0081_\u00bf \u00d4\u00b8L\u00e2\u00cc\u001d\u00e94\u00c0\u00bf\u00fb\u00b7Xuq?\u00c6\u000e6\u00a8GP\u00c16\u0087g\u00c3\u0013+\u00c4'\u00ba\u0010\u00a3u\u0015\u00b0\r\u009d\u00aa+\\\u00dd\u0096\u008d\u0099\u00fd\u00ba\u008e\u0010\u00ed\u00ca\u00ce\u0014BNz\u00ad\u00e2\u00a1p\u00f9\u00b3\u0097\u00d4\u0081\u0010\u00bd\u0006/\u0019\u00aa\f\u00c3\u001f\u0093\u00e5\u00fc\u00b8\u0084{z\f\u0010\u0089\u009c\u00e3\u00a4\u00b4\u007f\u00cd=\u0080rS\u00f2.=\u00eb\u00e8\u0010\u00c0\u00c8\u00b9\u00da\u008eck\u00dd\u00fesc\u00fe\u00db6\u0016\t\u0010\u00bf\n\b\u00ed\u0081^\u008ac\u0006@Cn3\u00a5\u00b0\u0010\u0010\u00fd\u0004\u00a4\u0015i\u00a3\u00b6\u00f5\u00b6\u00b2H\u00b3\u00a8m\u00e0@\u0010|\u00de\u0084t\u00a7\t\u000f\u00b1\u00a7\u00e3\u008e$\u0001X\u00b0\u00b4\u0010\u00fe\u0084s\u0014\u00afmf6\u00dfE8\u00e2\u00b6\u00e7\u00cb\u00e0\u0010{\u0080\u00ce\u0011\u0004\u00fa)a\u00d5\u00a4\u001f\u001d\u0084\u00ae\u008f\u000f\u00101\u00eb\u00ec\u00db\u0087\u00d6\u00d3\u001f\u0094\u0013\u00dd\u00e8\u0007\u0089\u008e\u00c8 \n\f \u00ea$\u00ed\u00b8\u00fe\u0081Dn|\u00c4d\u00e1\u00c4z5`\u0015\u008a\u00b0\u00d2:+\u00cc\t!\u00ab\u000bV\u00dc";
                        var17_6 = "W\u0002\u008f\u0016>\u0083\u00f7\u00c7}0H\u00c6\u00e2\u00dbT\u00d0\u0012O\u00c3\u0018>\u00b2#\u00df8\u00c0\u0017C\u0092\u009c\u00f1\u0016\u0010\u00ff\u00c5\u00ac\u00f0\u0014\u00a5.\u00aa\u001b\u0017\u00e2z~\u0081_\u00bf \u00d4\u00b8L\u00e2\u00cc\u001d\u00e94\u00c0\u00bf\u00fb\u00b7Xuq?\u00c6\u000e6\u00a8GP\u00c16\u0087g\u00c3\u0013+\u00c4'\u00ba\u0010\u00a3u\u0015\u00b0\r\u009d\u00aa+\\\u00dd\u0096\u008d\u0099\u00fd\u00ba\u008e\u0010\u00ed\u00ca\u00ce\u0014BNz\u00ad\u00e2\u00a1p\u00f9\u00b3\u0097\u00d4\u0081\u0010\u00bd\u0006/\u0019\u00aa\f\u00c3\u001f\u0093\u00e5\u00fc\u00b8\u0084{z\f\u0010\u0089\u009c\u00e3\u00a4\u00b4\u007f\u00cd=\u0080rS\u00f2.=\u00eb\u00e8\u0010\u00c0\u00c8\u00b9\u00da\u008eck\u00dd\u00fesc\u00fe\u00db6\u0016\t\u0010\u00bf\n\b\u00ed\u0081^\u008ac\u0006@Cn3\u00a5\u00b0\u0010\u0010\u00fd\u0004\u00a4\u0015i\u00a3\u00b6\u00f5\u00b6\u00b2H\u00b3\u00a8m\u00e0@\u0010|\u00de\u0084t\u00a7\t\u000f\u00b1\u00a7\u00e3\u008e$\u0001X\u00b0\u00b4\u0010\u00fe\u0084s\u0014\u00afmf6\u00dfE8\u00e2\u00b6\u00e7\u00cb\u00e0\u0010{\u0080\u00ce\u0011\u0004\u00fa)a\u00d5\u00a4\u001f\u001d\u0084\u00ae\u008f\u000f\u00101\u00eb\u00ec\u00db\u0087\u00d6\u00d3\u001f\u0094\u0013\u00dd\u00e8\u0007\u0089\u008e\u00c8 \n\f \u00ea$\u00ed\u00b8\u00fe\u0081Dn|\u00c4d\u00e1\u00c4z5`\u0015\u008a\u00b0\u00d2:+\u00cc\t!\u00ab\u000bV\u00dc".length();
                        var14_7 = 32;
                        var13_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ColorUtils.calcString_1245(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "d\u00e7\u00ee\nBAo\u001e\u00a6k\u0092\u00e2/\u00c5\u0000\u001f\u0010\u00ddX\u00ef{\u00efFKIr\u000f\u0081\u0094\t\u009d\u00e4\u001c";
                            var17_6 = "d\u00e7\u00ee\nBAo\u001e\u00a6k\u0092\u00e2/\u00c5\u0000\u001f\u0010\u00ddX\u00ef{\u00efFKIr\u000f\u0081\u0094\t\u009d\u00e4\u001c".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl38:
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
lbl43:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ColorUtils.calcString_1245(var19_9).intern();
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
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                ColorUtils.listOfString_1 = var18_3;
                ColorUtils.listOfString_2 = new String[17];
                ColorUtils.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = "\u0089\b\u0082\u00ba\u0087\u00dd#\u00b1\u00f4\u0088\u00a2\u0013W\u00c90\u008e\u00a6$\u0098u\u0016\u00ef\u00eb\u00a5\u00dd\u00f8\u00dc\u00f4\u0010&\u00f4*\u000b[\u00ee\u00b6\u0011K<a2\u0096\u0093\u00d6\u00cc\u00f7\u00b6\u00c4\u00cd\r\u0085f\u00d5\u000b\u00d0\u00e3\u0083\u00f2>Y\u00bd\"\u00ce ";
                var5_15 = "\u0089\b\u0082\u00ba\u0087\u00dd#\u00b1\u00f4\u0088\u00a2\u0013W\u00c90\u008e\u00a6$\u0098u\u0016\u00ef\u00eb\u00a5\u00dd\u00f8\u00dc\u00f4\u0010&\u00f4*\u000b[\u00ee\u00b6\u0011K<a2\u0096\u0093\u00d6\u00cc\u00f7\u00b6\u00c4\u00cd\r\u0085f\u00d5\u000b\u00d0\u00e3\u0083\u00f2>Y\u00bd\"\u00ce ".length();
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
lbl82:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00a4!P!.eC1<@\u0000\u00c1\u00e5\u00ff\u0007G";
                    var5_15 = "\u00a4!P!.eC1<@\u0000\u00c1\u00e5\u00ff\u0007G".length();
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
lbl95:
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
lbl108:
                // 1 sources

                ** continue;
            }
        }
        ColorUtils.listOfLong = var6_12;
        ColorUtils.listOfInteger = new Integer[10];
        ColorUtils.COLOR_MAP = new HashMap<K, V>();
        v15 = new String[3 & 5];
        6856781899623138857L ^ var20;
        v15[3 >> 2] = "black";
        ColorUtils.COLOR_MAP.put(v15, Color.BLACK);
        v16 = new String[5 >> 2];
        5184997224972840159L ^ var20;
        v16[3 >> 2] = "blue";
        ColorUtils.COLOR_MAP.put(v16, Color.BLUE);
        v17 = new String[3 & 5];
        47369586751641263L ^ var20;
        v17[5 >> 3] = "cyan";
        ColorUtils.COLOR_MAP.put(v17, Color.CYAN);
        v18 = new String[2];
        852526965998288948L ^ var20;
        v18[2 & 5] = "darkgray";
        175268814315737141L ^ var20;
        v18[3 >> 1] = "darkgrey";
        ColorUtils.COLOR_MAP.put(v18, Color.DARK_GRAY);
        v19 = new String[2];
        2999522699024863014L ^ var20;
        v19[3 ^ 3] = "gray";
        2050291756737422364L ^ var20;
        v19[3 >> 1] = "grey";
        ColorUtils.COLOR_MAP.put(v19, Color.GRAY);
        v20 = new String[3 >> 1];
        3914644268160400836L ^ var20;
        v20[2 & 5] = "green";
        ColorUtils.COLOR_MAP.put(v20, Color.GREEN);
        v21 = new String[3 >> 1];
        2131274298450850528L ^ var20;
        v21[3 >> 2] = "yellow";
        ColorUtils.COLOR_MAP.put(v21, Color.YELLOW);
        v22 = new String[3 >> 1];
        5375679306967687613L ^ var20;
        v22[5 >> 3] = "lightgray";
        ColorUtils.COLOR_MAP.put(v22, Color.LIGHT_GRAY);
        v23 = new String[5 >> 2];
        990641698680244245L ^ var20;
        v23[3 & 4] = "magenta";
        ColorUtils.COLOR_MAP.put(v23, Color.MAGENTA);
        v24 = new String[4 ^ 5];
        5094876651063654696L ^ var20;
        v24[2 & 5] = "purple";
        1626107105417877493L ^ var20;
        ColorUtils.COLOR_MAP.put(v24, new Color(0x7F00FF));
        v25 = new String[5 >> 2];
        4501935629617683591L ^ var20;
        v25[3 ^ 3] = "orange";
        ColorUtils.COLOR_MAP.put(v25, Color.ORANGE);
        v26 = new String[4 ^ 5];
        6481835017791653771L ^ var20;
        v26[3 & 4] = "pink";
        ColorUtils.COLOR_MAP.put(v26, Color.PINK);
        v27 = new String[2 ^ 3];
        7411926843245580605L ^ var20;
        v27[2 & 5] = "red";
        ColorUtils.COLOR_MAP.put(v27, Color.RED);
        v28 = new String[5 >> 2];
        5268371339368175835L ^ var20;
        v28[3 >> 2] = "white";
        ColorUtils.COLOR_MAP.put(v28, Color.WHITE);
        ColorUtils.listOfString_1[3] = "\u0099:\u0096\u00c9%\u00dc\u00c1)";
        ColorUtils.listOfString_1[6] = "\u00a1\u00db^\u00e7\u00f6\u00cdA&";
        ColorUtils.listOfString_1[8] = "N\u0087\u00f2\u0093\u00d7RH\u00b4";
        ColorUtils.listOfString_1[9] = "\u0088#\u00a6\u00dbz\u00ef\u0080\u00cf";
        ColorUtils.listOfString_1[10] = "2\u00f4Mji\u00ab\u00fb\u0089";
        ColorUtils.listOfString_1[12] = "\u00ee\u00c9\u008as\u00fb\u00ee\u0089a";
        ColorUtils.listOfString_3[1] = "java/lang/Long";
        ColorUtils.listOfString_3[3] = "java/lang/Integer";
        ColorUtils.listOfString_3[4] = "java/lang/Double";
        ColorUtils.listOfString_3[6] = "java/lang/Float";
        ColorUtils.listOfString_3[12] = "java/lang/Boolean";
        ColorUtils.listOfString_3[13] = "java/lang/Void";
    }

    /*
     * Unable to fully structure code
     */
    public static Color parseColor(String var0) {
        block12: {
            block13: {
                block16: {
                    block18: {
                        block17: {
                            block14: {
                                block15: {
                                    block11: {
                                        var1_2 = ColorUtils.longValue ^ 65359232833364L;
                                        var5_3 = var0;
                                        var4_4 = null;
                                        var0 = ColorUtils.COLOR_MAP.keySet().iterator();
                                        var3_5 = Timer.getInt_110();
                                        block2: while (true) {
                                            v0 = var0.hasNext();
                                            block3: while (v0) {
                                                var7_8 = var6_6 = (String[])var0.next();
                                                var8_9 = var7_8.length;
                                                v1 = 3 & 4;
                                                v2 = v1;
                                                v3 = v1;
                                                if (var3_5 == 0) {
                                                    var9_10 = v2;
                                                    while (true) {
                                                        if (v3 >= var8_9) continue block2;
                                                        v0 = var7_8[var9_10].equalsIgnoreCase(var5_3);
                                                        if (var3_5 != 0) continue block3;
                                                        if (var3_5 != 0) continue;
                                                        if (v0) {
                                                            var4_4 = ColorUtils.COLOR_MAP.get(var6_6);
                                                            if (var3_5 != 0) ** break;
                                                            continue block2;
                                                        }
                                                        v3 = ++var9_10;
                                                    }
                                                }
                                                break block11;
                                            }
                                            break;
                                        }
                                        v4 = var4_4;
                                        if (var3_5 != 0) break block12;
                                        if (v4 != null) break block13;
                                        v5 = 3 >> 1;
                                        v2 = v5;
                                        v3 = v5;
                                    }
                                    var0_1 = v3;
                                    v6 = var5_3.startsWith("#");
                                    if (var3_5 != 0) break block14;
                                    if (v6 == 0) break block15;
                                    v6 = var5_3.length();
                                    if (var3_5 != 0) break block14;
                                    5878428200680726173L ^ var1_2;
                                    if (v6 != 7) break block15;
                                    var0_1 = 3 ^ 3;
                                    if (var3_5 == 0) break block16;
                                }
                                2348323030791028970L ^ var1_2;
                                v6 = (int)var5_3.toLowerCase().startsWith("0x");
                            }
                            if (var3_5 != 0) break block17;
                            if (v6 == 0) break block16;
                            v6 = var5_3.length();
                        }
                        7993044695415359592L ^ var1_2;
                        v7 = 8;
                        if (var3_5 != 0) break block18;
                        if (v6 != v7) break block16;
                        v6 = 3 >> 2;
                        v7 = 1;
                    }
                    var0_1 = v6;
                }
                try {
                    var4_4 = new Color(Long.decode(var5_3).intValue(), (boolean)var0_1);
                    return var4_4;
                }
                catch (NumberFormatException var6_7) {
                    // empty catch block
                }
            }
            v4 = var4_4;
        }
        return v4;
    }

    public static float[] getRGBA(int n) {
        long l = longValue ^ 0x1A9FEAB6FB64L;
        int n2 = n;
        long cfr_ignored_0 = 0x810F84A5CAF222DL ^ l;
        long cfr_ignored_1 = 0x36BCA223209B5A11L ^ l;
        float f = (float)(n2 >> 24 & 0xFF) / 255.0f;
        long cfr_ignored_2 = 0x27BEAAEA786FBA50L ^ l;
        long cfr_ignored_3 = 0x36BCA223209B5A11L ^ l;
        float f2 = (float)(n2 >> 16 & 0xFF) / 255.0f;
        long cfr_ignored_4 = 0x6EECDE237B606458L ^ l;
        long cfr_ignored_5 = 0x36BCA223209B5A11L ^ l;
        float f3 = (float)(n2 >> 8 & 0xFF) / 255.0f;
        long cfr_ignored_6 = 0x36BCA223209B5A11L ^ l;
        float f4 = (float)(n2 & 0xFF) / 255.0f;
        float[] fArray = new float[4];
        fArray[3 & 4] = f2;
        fArray[5 >> 2] = f3;
        fArray[2] = f4;
        fArray[3] = f;
        return fArray;
    }

    public static int transparency(int n, float f) {
        long l = longValue ^ 0x78600BB8E741L;
        float f2 = f;
        int n2 = n;
        return ColorUtils.transparency(n2, (int)(f2 * 255.0f));
    }

    public static Color transparency(Color color, float f) {
        long l = longValue ^ 0x48738E301084L;
        float f2 = f;
        Color color2 = color;
        return new Color(color2.getRed(), color2.getGreen(), color2.getBlue(), (int)(f2 * 255.0f));
    }

    public static int getGradientRGB(int[] nArray, long l, float f) {
        long l2 = longValue ^ 0x463839B51C72L;
        float f2 = f;
        int[] nArray2 = nArray;
        l = System.currentTimeMillis() + l;
        f2 = Math.max(360.0f / (0.05f * f2), 1.0f);
        f2 = (float)(l % (long)((int)f2)) / f2 * (float)nArray2.length;
        int n = (int)f2;
        int n2 = nArray2[n];
        int n3 = nArray2[(n + (3 >> 1)) % nArray2.length];
        return ColorUtils.interpolateColor(n2, n3, f2 -= (float)n);
    }

    public static int blendColors(int[] nArray, float f) {
        long l = longValue ^ 0x3CF6DC39F5D7L;
        int[] nArray2 = nArray;
        int n = (int)(f *= (float)nArray2.length);
        f -= (float)n;
        int n2 = nArray2[Math.min(n, nArray2.length - (3 & 5))];
        n = nArray2[(n + (3 & 5)) % nArray2.length];
        return ColorUtils.interpolateColor(n2, n, f);
    }

    public static int brightness(int n, float f) {
        long l = longValue ^ 0x5D6E3CA36021L;
        int n2 = n;
        long cfr_ignored_0 = 0x3B62F46B5926B184L ^ l;
        long cfr_ignored_1 = 0x622612D2619DE69CL ^ l;
        long cfr_ignored_2 = 0x3AAA251AEE879C0L ^ l;
        long cfr_ignored_3 = 0x36BCE5D2F68EC154L ^ l;
        long cfr_ignored_4 = 0x36BCE5D2F68EC154L ^ l;
        float[] fArray = Color.RGBtoHSB(n2 >> 16 & 0xFF, n2 >> 8 & 0xFF, n2 & 0xFF, null);
        return Color.HSBtoRGB(fArray[2 & 5], fArray[4 ^ 5], fArray[2] * f);
    }

    public static Color getGradient(Color[] colorArray, long l, float f) {
        int n;
        long l2 = longValue ^ 0x231F1E77A5C0L;
        Color[] colorArray2 = colorArray;
        int[] nArray = new int[colorArray2.length];
        int n2 = n = 5 >> 3;
        while (n2 < colorArray2.length) {
            int n3 = n++;
            nArray[n3] = colorArray2[n3].getRGB();
            n2 = n;
        }
        return new Color(ColorUtils.getGradientRGB(nArray, l, f));
    }

    public static void setStringArray_29(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_28() {
        return listOfString;
    }

    private static NumberFormatException calcNumberFormatException_2(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String calcString_1245(byte[] byArray) {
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

    private static String calcString_1246(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6FC8;
        if (listOfString_2[n2] == null) {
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
            byte[] byArray2 = listOfString_1[n2].getBytes("ISO-8859-1");
            ColorUtils.listOfString_2[n2] = ColorUtils.calcString_1245(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_2[n2];
    }

    private static Object calcObject_1518(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ColorUtils.calcString_1246(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1724(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1498(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6497;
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
            ColorUtils.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1499(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ColorUtils.calcInt_1498(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1725(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1500(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_3[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 39;
            case 1 -> 40;
            case 2 -> 45;
            case 3 -> 1;
            case 4 -> 54;
            case 5 -> 10;
            case 6 -> 48;
            case 7 -> 63;
            case 8 -> 57;
            case 9 -> 44;
            case 10 -> 3;
            case 11 -> 23;
            case 12 -> 8;
            case 13 -> 43;
            case 14 -> 49;
            case 15 -> 61;
            case 16 -> 34;
            case 17 -> 24;
            case 18 -> 36;
            case 19 -> 56;
            case 20 -> 11;
            case 21 -> 35;
            case 22 -> 52;
            case 23 -> 15;
            case 24 -> 33;
            case 25 -> 16;
            case 26 -> 21;
            case 27 -> 26;
            case 28 -> 30;
            case 29 -> 37;
            case 30 -> 62;
            case 31 -> 59;
            case 32 -> 41;
            case 33 -> 32;
            case 34 -> 60;
            case 35 -> 27;
            case 36 -> 4;
            case 37 -> 20;
            case 38 -> 12;
            case 39 -> 7;
            case 40 -> 46;
            case 41 -> 55;
            case 42 -> 6;
            case 43 -> 2;
            case 44 -> 29;
            case 45 -> 47;
            case 46 -> 50;
            case 47 -> 5;
            case 48 -> 14;
            case 49 -> 25;
            case 50 -> 0;
            case 51 -> 28;
            case 52 -> 9;
            case 53 -> 38;
            case 54 -> 31;
            case 55 -> 13;
            case 56 -> 19;
            case 57 -> 58;
            case 58 -> 17;
            case 59 -> 22;
            case 60 -> 18;
            case 61 -> 51;
            case 62 -> 42;
            default -> 53;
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
        ColorUtils.listOfString_3[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1207() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001c\u0017d\u0017~_\u0017\u0018uX\u0003J\u0005\u0002w\u001b";
        objectArray[1] = Long.TYPE;
        ColorUtils.listOfString_3[1] = "java/lang/Long";
        objectArray[2] = "R4j3\u00112N.ho\u000b&^-#~\f5Xhxi\n+NhNr\u000f(O\u0013yt\u000f4";
        objectArray[3] = Integer.TYPE;
        ColorUtils.listOfString_3[3] = "java/lang/Integer";
        objectArray[4] = Double.TYPE;
        ColorUtils.listOfString_3[4] = "java/lang/Double";
        objectArray[5] = "i\b\r:NMb\u0007\u001cu-@w\u0001";
        objectArray[6] = Float.TYPE;
        ColorUtils.listOfString_3[6] = "java/lang/Float";
        objectArray[7] = "Q\u001e\u0013&H|L\u000bK\u0004\tqT\r";
        objectArray[8] = "h@o*F'tZmv\\3dY&g[ b\u001c}p]>t\u001c\\mY7u";
        objectArray[9] = "}T\u001aL:\bv[\u000b\u0003Z\u0011zW\t_R\u000beX\rYQ\u001ctP\u001cY}\u000by";
        objectArray[10] = "Ms";
        objectArray[11] = "\u0005kW,iT\u0019qUps@\tr\u001eatS\u000f7CgoU\u0003wW,HD\u001emYl|";
        objectArray[12] = Boolean.TYPE;
        ColorUtils.listOfString_3[12] = "java/lang/Boolean";
        objectArray[13] = Void.TYPE;
        ColorUtils.listOfString_3[13] = "java/lang/Void";
        objectArray[14] = "q\u001a";
        objectArray[15] = "to";
        objectArray[16] = "a<";
        objectArray[17] = "W!\u0016%75I)\fjQ!N(-%i";
        objectArray[18] = "`\u0018_;/7\u00158T4>xh G371\u0000";
        objectArray[19] = "HT od TN\"3~4DMi\"z<BH3ow%N\b2(8\"NH#.a{pO)%y\"qO\"6^4IB+$d\u0017FU\"";
        objectArray[20] = "@y\u001fW\u0000:Kv\u000e\u0018}\"Xq\u0007Q";
        objectArray[21] = "0 \u0007\u001bkh,:\u0005Gq|<9NVvo:|\u0002\\wyq\u0010\t[}P><\u0001R|o\u001d3\u0013P";
        objectArray[22] = "8{\u000b3\u001c93t\u001a|}78\u007f\u001e&";
        objectArray[23] = "Q6u$udO>ok\u0012e^%b14c";
        objectArray[24] = "DGf\\+\u0013OHw\u0013I\u0010@A";
        objectArray[25] = "\u0003E5tx}\u001dM/;\u0005m\u001d";
        objectArray[26] = "bJ06\u0007\u001do\u0019%cy1\u00049+m#>\u0015sk5\u0018\n>Ko{\u0001\u001b_Ohk\u0002\u0010gK&r\u0013qcL6q\u0018Ig\u0002/`yKa\u001a:e\u0015\u0018&\u0016k\n";
        objectArray[27] = "t\u001azJ\u0016FyIo\u001fha\u0018j[vU\u0013.\u001fc\u001aX@;J";
        objectArray[28] = "\u0015A%y\u0019m\u0018\u00120,gYi>\u0001EZ8OD<)WkZ\u0011";
        objectArray[29] = "?\u0007N._\u0014hBYn'\u0015k\u0001swF\u001cl\u001aVDh0\u0006DEtM@hD\u0014~\u0017z:BHeFB>\fQt'F9\u001cR\u007f\u001fBw\u0005C\u001e\u001bEg\u0006H&\u001f\u000b~\u0017)$\u0019\u0013k\u0012Ew^\u001f:}";
        objectArray[30] = "B<*#3\n\u0015y=cK\u0142{-+a4U\u0019:6b*dJ,3s/\u001e\u0002}slK";
        objectArray[31] = "7%<$\u0006\r:v)qx\u000eg`\u0001u\u0014a0\"2u\u0017\rce>$x";
        objectArray[32] = "\u0016\u0011\u0013#\u0011:\u0017\r\u0013ar\u01f7+QNs\u001f;G\u0002\t\u007fNT";
        objectArray[33] = "M-t*\u0000JJh2)z\u000f!;01\u0004\u0013\u001d1a>\u0007#Lkg%J\u001fF:h&z";
        objectArray[34] = "`*J!\u0003\u0006j{E\"3WtjI;H{bqG%^qdlM_^\u0007gi\u0010cTVhj o]]1m\u001b-\u000f\\i\u0017";
        objectArray[35] = "\tf\u0011\u000e\u0011<\u0005i\u001bXl4\u000b'\f5\u0002/\u0000l\u0016\\\r6V1p";
        objectArray[36] = ")BnSJ`9\u001al\u0010z&G\u0017/D\u0004:{\u001d~K\u0007\n*GxPJ6 \u0016wSz";
        objectArray[37] = ",7?l6_!d*9HtKG\u001e\u001f\u00053,7?l6_!d*9";
        objectArray[38] = "#\n,:Y=y\u00009>?\u01a7\u001cK; \u00039'\ti![C-\u0011+'[9e@k8?";
        objectArray[39] = " $VLm%waA\f\u00157c7W\u0007m\"c3W\u0017dK#`X\u0011z'p'T@\u0015q'7\\\u0013y\"`;\r|/up3^\u0010|2|b1";
        objectArray[40] = "Mrji\u0007]@!\u007f<y~*\u0006@\u0013y\fI,1+\u0015\u0001\u001a9d";
        objectArray[41] = "8`*ht\u00024o >\t\f>*\r>y\u0010Wa%45\u0016l#w5ml";
        objectArray[42] = "(/\u0018F>;'p\u0000HP!4$\u0013_,'2I\u0006\u00071{5'\n\b;-H";
        objectArray[43] = "r\u001dn\u0005%^\u007fN{P[x\u000byD9f\u000b(\u0018wUkX=M";
        objectArray[44] = "\u001ct&7\u0001;H,, a#\u001alL0\u001d@\u0017{f-\u000f;\u0018$~#a";
        objectArray[45] = "j&0'4}=c'gL|> \rX\u0006ZSfi~!|?5.rp\u00139;3u7o6&;,L";
        objectArray[46] = "I?\u001fnGnDl\n;9S9B<\u0015f\u0002I?\u001fnGnDl\n;";
        objectArray[47] = "\u007fz$J\u00156uzf\u0007(*%e]\f\u0016&)l1_Q*x\u0003g\bA\"+o4OMsD9c_E (j$S\u0014O";
        objectArray[48] = "\u007fb\b'Byr1\u001dr<z/'%\u007fAxBaQrQz.2\u0016~\u0000\u0015";
        objectArray[49] = "G =\u0000\u0016\u001aJs(Uh,7UZ\u0001Q\u0011Fg6\f\u0002\u0004\u0013";
        objectArray[50] = "\u0004?\u007f`\u0007=Szh \u007f\u0018z\u0001_\n(\u0016t\u001d\u0018;\u0016bW%coNh@";
        objectArray[51] = "\u0005cD`\u0005\u0017\u0006zZ\u0003P\u0014\u001apXeG5\u0001oXFZ\r\u0004kN\u0003\u0002\u0005\n`\u000fm\u0002T\u0000:5";
        objectArray[52] = "yW\u0002@k+#]\u0017D\r\u038eF\u0016\u0015Z1/}TG[iU";
        objectArray[53] = ">\u00131Xfy3@$\r\u0018JCk\n)\u0018(:Mj\u001at%iX?";
        objectArray[54] = "\u0002:\u000e#\u001a]\u000fi\u001bvd^R\u007f3P.1\u0005=\u0000r\u000b]Vz\f#d";
        objectArray[55] = "9 (G\u0015h4s=\u0012k^KS3\u001c+_N\u0019uE\u0002iku&\u0002\u000e8\u0004#q\u0012\u0006khp6\u001eW\u0004>'&\u0016\u0004hm`*Gknc}-\u0000\u0017a~ut{\u0001c`{4\u0007\u000e~h\"O";
        objectArray[56] = "ga\u0001afwj2\u00144\u0018Q\u001e\u0011-\u001e\u0018&c?Z#t+0*\u000f";
        objectArray[57] = "H\n\u0000tl\\\u001cR\nc\fHN\u001f1pqA\u0018\u0005X\u007fh\u0017Ec_cj\u001cE\nPz<A#";
        objectArray[58] = "=2jHH?7ceKx\u007f7KgI\u0015y\u001bf{[xnme~\u0006Dd<j}6";
        objectArray[59] = ":I'4*7m\f0tR8eO-~*>gZ<i\u0019>gT:\u0004hgj^/h; f\u000f@>l0n\\,m+<?3{:-bnM0e0'\u0003\t~m?6oZ9anY";
        objectArray[60] = "\u007fym\u0017O;uy/Zr'-p\u0014WM#?a,S\u0003:.\u0000(T\u00139%8,\u001a\n(D<+\n\t#|8e\u0013\u0018B";
        objectArray[61] = "A\u0010\u0013ZT/LC\u0006\u000f*\u0007=f4:}\f&`%f\u0017z\u001b\u0015\n\n\u001a)\u000e@";
        objectArray[62] = "\u001e\u00016ct%\u0014\u0001t.I&B\u0005)sIg\u001b\u0007tr7,D\u001a1\u001fp0O\u0012uqpaEHO";
        objectArray[63] = "!q\u001a{c1,\"\u000f.\u001d\u0011U\u0012>\u0010R\u0007U\u0019}z$: 6\u0011ww/u";
        objectArray[64] = "ZFs'\b\u007f\\\u0015%ug'\\\n\u0015q\u0003;Wvq&\u000e+U\u001a\"a\u0002z:";
        objectArray[65] = ";~\ncL\u00006-\u001f62\u0003k;\"%_\u0001`GWa[\u0001i+\u0004&WP\u0006";
        objectArray[66] = "\u0019i\u0011V\u001e?\u0014:\u0004\u0003`\u0016m\u001f;,<\u001a$mO\r\\-H`\u001c\u0018\t";
        objectArray[67] = "\\\u0001FnvZVPImF\u0002\\ZCl&f\u000b\u0002E})\nXEI,F";
        objectArray[68] = "\u000f~@7PpX;Ww(w6:EyHoY5\u001fl\u0013\u001e\bfYgYq\u0007<L<(";
        objectArray[69] = "W }5@c]qr6p$Ftm7\u000b\u0000[awK\u001dbPc'w\u00173_`\u0017{\u001e8\u0006g,9L9^\u001d";
        objectArray[70] = "H*`n\u000bw\u001fow.sv\u001c,H$\u001au\u0010=a\")V;P82\u001fw\u000b4nn\u000f#qik4\u0019#\u001fi:>C\u0019Mof%\u0012!I!\u007f4s#O9j1\u001fp\b5;^";
        objectArray[71] = "(Pi*\u0005?%\u0003|\u007f{\u001cO _\u0016FjrUpzK9g\u0000";
        objectArray[72] = "\u0007P2s\u001d~\u0001\u0003d!r+\n\u000bm \u001fG\n]`2B{\u0000\fo1r'WX5#K!\u0004\u000egL";
        Object[] objectArray2 = objectArray;
        objectArray[73] = ">*UW\u0004\u0007jr_@d\u0004(?dS\u0019\u001an%\r\\\u0000L3C\n@\u0002G3*\u0005YT\u001aU-\u0019[_\u001a<\"\u0000\r\u0002|";
    }

    private static Class calcClass_1088(long l, long l2) {
        Class<?> clazz = null;
        int n = ColorUtils.calcInt_1500(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ColorUtils.listOfObject[n] = clazz = RenameBridge.forName(listOfString_3[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3264(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3265(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3266(long l, long l2) {
        int n = ColorUtils.calcInt_1500(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_3[n];
            int n2 = string.indexOf(8);
            Class clazz = ColorUtils.calcClass_1088(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ColorUtils.calcClass_1088(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ColorUtils.calcField_3264(clazz3, string2, clazz2)) != null) {
                    ColorUtils.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ColorUtils.calcField_3265(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ColorUtils.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ColorUtils.calcClass_1088(1609842961756679L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3264(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3265(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3266(long l, long l2) {
        int n = ColorUtils.calcInt_1500(l, l2);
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
                String string2 = listOfString_3[n];
                int n3 = string2.indexOf(8);
                clazz3 = ColorUtils.calcClass_1088(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ColorUtils.calcClass_1088(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ColorUtils.calcMethod_3264(clazz, string, clazz2, n2, classArray2)) != null) {
                        ColorUtils.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ColorUtils.calcClass_1088(1609842961756679L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ColorUtils.calcMethod_3265(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ColorUtils.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ColorUtils.calcClass_1088(1609842961756679L, 0L);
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

    private static MethodHandle calcMethodHandle_1088(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'W' || c == '\u00c5' || c == '\u00e1' || c == 'O') {
                field = ColorUtils.calcField_3266(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ColorUtils.calcMethod_3266(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1519(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ColorUtils.calcMethodHandle_1088(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1726(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ColorUtils.class, "calcObject_1518", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ColorUtils.class, "calcInt_1499", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ColorUtils.class, "calcObject_1519", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

