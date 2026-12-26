/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.BindSetting;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.IToggleableUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class CipherUtil34<T extends Setting<?>>
extends IToggleableUtil {
    private double doubleValue;
    private long longValue;
    private int intValue;
    public final T setting;
    private boolean boolValue;
    private static final long longValue_1;
    private static final long[] listOfLong;
    private static final Long[] listOfLong_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public T getSetting() {
        long l = longValue_1 ^ 0x1CCA3598C279L;
        return this.setting;
    }

    @Override
    public void method(double d, double d2) {
        int n;
        block27: {
            CipherUtil34 cipherUtil34;
            block25: {
                CipherUtil34 cipherUtil342;
                block24: {
                    double d3;
                    block35: {
                        double d4;
                        block33: {
                            long l;
                            block34: {
                                block28: {
                                    block29: {
                                        double d5;
                                        block32: {
                                            block30: {
                                                block31: {
                                                    block26: {
                                                        double d6;
                                                        block23: {
                                                            IFontRenderer iFontRenderer;
                                                            l = longValue_1 ^ 0x1ED885DC895EL;
                                                            n = BindSetting.getInt_84();
                                                            CipherUtil34 cipherUtil343 = cipherUtil34 = iFontRenderer2;
                                                            IFontRenderer iFontRenderer2 = cipherUtil343.getPanel().getFontRenderer();
                                                            String string = cipherUtil343.getString_2();
                                                            if (!string.isBlank()) {
                                                                double d7 = 2.0 + iFontRenderer2.getStringWidth(cipherUtil34.getString_0());
                                                                double d8 = cipherUtil34.getWidth() - iFontRenderer2.getStringWidth(string) - 2.0;
                                                                double d9 = d7;
                                                                double d10 = d8 - 2.0;
                                                                if (n != 0) {
                                                                    if (d9 > d10) {
                                                                        double d11 = d8;
                                                                        d8 = d11 + (d7 - d11);
                                                                        d8 += 2.0;
                                                                    }
                                                                    d9 = d8;
                                                                    d10 = iFontRenderer2.getStringWidth(string);
                                                                }
                                                                d4 = d9 + d10;
                                                                Object object = iFontRenderer2;
                                                                iFontRenderer = object;
                                                                object.drawString(string, d8 - cipherUtil34.doubleValue, 2.0, Color.LIGHT_GRAY.getRGB());
                                                            } else {
                                                                d4 = 2.0 + iFontRenderer2.getStringWidth(cipherUtil34.getString_0());
                                                                iFontRenderer = iFontRenderer2;
                                                            }
                                                            iFontRenderer.drawString(cipherUtil34.getString_0(), 2.0 - cipherUtil34.doubleValue, 2.0, -1);
                                                            double d12 = d4 - cipherUtil34.getWidth();
                                                            d6 = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                                                            if (n == 0) break block23;
                                                            if (d6 <= 0) break block24;
                                                            cipherUtil342 = cipherUtil34;
                                                            if (n == 0) break block25;
                                                            d6 = (double)cipherUtil342.isHovered(d, d2);
                                                        }
                                                        if (d6 == false) break block24;
                                                        CipherUtil34 cipherUtil344 = cipherUtil34;
                                                        cipherUtil344.intValue += 4 ^ 5;
                                                        double d13 = (double)cipherUtil344.intValue - (double)Minecraft.method_1551().method_47599() / 1.5;
                                                        d3 = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
                                                        if (n == 0) break block26;
                                                        if (d3 <= 0) break block27;
                                                        d3 = (double)cipherUtil34.boolValue;
                                                    }
                                                    if (n == 0) break block28;
                                                    if (d3 == false) break block29;
                                                    double d14 = d4 - cipherUtil34.doubleValue - d4;
                                                    d5 = d14 == 0.0 ? 0 : (d14 > 0.0 ? 1 : -1);
                                                    if (n == 0) break block30;
                                                    if (d5 < 0) break block31;
                                                    long cfr_ignored_10 = 0x5485AC1FF504F597L ^ l;
                                                    long l2 = System.currentTimeMillis() - cipherUtil34.longValue - 1000L;
                                                    d5 = l2 == 0L ? 0 : (l2 < 0L ? -1 : 1);
                                                    if (n == 0) break block30;
                                                    if (d5 > 0) {
                                                        cipherUtil34.boolValue = 3 >> 2;
                                                    }
                                                }
                                                long cfr_ignored_11 = 0x6670371C409D9F26L ^ l;
                                                long l3 = System.currentTimeMillis() - cipherUtil34.longValue - 28L;
                                                d5 = l3 == 0L ? 0 : (l3 < 0L ? -1 : 1);
                                            }
                                            if (n == 0) break block32;
                                            if (d5 <= 0) break block27;
                                            double d15 = d4 - cipherUtil34.doubleValue - d4;
                                            d5 = d15 == 0.0 ? 0 : (d15 < 0.0 ? -1 : 1);
                                        }
                                        if (d5 < 0) {
                                            cipherUtil34.longValue = System.currentTimeMillis();
                                            cipherUtil34.doubleValue -= 1.0;
                                            return;
                                        }
                                        break block27;
                                    }
                                    double d16 = d4 + 4.0 - cipherUtil34.doubleValue - cipherUtil34.getWidth();
                                    d3 = d16 == 0.0 ? 0 : (d16 < 0.0 ? -1 : 1);
                                }
                                if (n == 0) break block33;
                                if (d3 > 0) break block34;
                                long cfr_ignored_12 = 0x39914D6DE543F34DL ^ l;
                                long l4 = System.currentTimeMillis() - cipherUtil34.longValue - 1000L;
                                d3 = l4 == 0L ? 0 : (l4 < 0L ? -1 : 1);
                                if (n == 0) break block33;
                                if (d3 > 0) {
                                    cipherUtil34.boolValue = 3 & 5;
                                }
                            }
                            long cfr_ignored_13 = 0x380F6D7276BC2AC8L ^ l;
                            long l5 = System.currentTimeMillis() - cipherUtil34.longValue - 28L;
                            d3 = l5 == 0L ? 0 : (l5 < 0L ? -1 : 1);
                        }
                        if (n == 0) break block35;
                        if (d3 <= 0) break block27;
                        double d17 = d4 - cipherUtil34.doubleValue + 4.0 - cipherUtil34.getWidth();
                        d3 = d17 == 0.0 ? 0 : (d17 > 0.0 ? 1 : -1);
                    }
                    if (d3 > 0) {
                        cipherUtil34.longValue = System.currentTimeMillis();
                        cipherUtil34.doubleValue += 1.0;
                        return;
                    }
                    break block27;
                }
                cipherUtil342 = cipherUtil34;
            }
            CipherUtil34 cipherUtil345 = cipherUtil34;
            cipherUtil345.intValue = 3 >> 2;
            cipherUtil345.doubleValue = 0.0;
            cipherUtil342.boolValue = 3 ^ 3;
        }
        if (n == 0) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public String getString_2() {
        return "";
    }

    public CipherUtil34(PanelBase<?> panelBase, IPanelItemUtil iPanelItemUtil, T object) {
        block0: {
            long l = longValue_1 ^ 0x2ED72D6FE8A7L;
            CipherUtil34 cipherUtil34 = cipherUtil342;
            CipherUtil34<T> cipherUtil342 = object;
            object = cipherUtil34;
            int n = BindSetting.getInt_84();
            Object object2 = object;
            super(panelBase, iPanelItemUtil, (IFeature)((Object)cipherUtil342));
            ((CipherUtil34)object2).intValue = 2 & 5;
            ((CipherUtil34)object2).doubleValue = 0.0;
            ((CipherUtil34)object2).longValue = System.currentTimeMillis();
            ((CipherUtil34)object).setting = cipherUtil342;
            ((IToggleableUtil)object).setList(((Setting)((Object)cipherUtil342)).getSubSettings());
            int n2 = n;
            if (!Setting.isEnabled_2549()) break block0;
            BindSetting.setInt_30(++n2);
        }
    }

    @Override
    public boolean isEnabled() {
        return 3 >> 1;
    }

    @Override
    public String getString_0() {
        long l = longValue_1 ^ 0x90D2779319BL;
        return ((Setting)this.setting).getDisplayName();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block9: {
            block8: {
                CipherUtil34.longValue_1 = VectorUtil.calcUtil3_2(51975410806595139L, 417963094578090779L, MethodHandles.lookup().lookupClass()).calcLong_10(103128208510977L);
                CipherUtil34.listOfObject = new Object[49];
                CipherUtil34.listOfString = new String[49];
                CipherUtil34.doVoid_1010();
                CipherUtil34.map = new HashMap<K, V>(13);
                var0 = CipherUtil34.longValue_1 ^ 73534392449698L;
                var2_1 = Cipher.getInstance("DES/CBC/NoPadding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var8_3 = new long[4];
                var5_4 = 0;
                var6_5 = "\u00aezl\u00f3c\u00df\u00f5\u0013L]\u001e\u00a6\u00d7\\\u00ee\u0097";
                var7_6 = "\u00aezl\u00f3c\u00df\u00f5\u0013L]\u001e\u00a6\u00d7\\\u00ee\u0097".length();
                var4_7 = 0;
                while (true) {
                    var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                    v3 = var8_3;
                    v4 = var5_4++;
                    v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                    v6 = -1;
                    break block8;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    var6_5 = "\u00a8\u00bd\u0098S\u0015mC\u00e4\u00d1\u00a1\u0005g(\u00c3\u00fe\u008f";
                    var7_6 = "\u00a8\u00bd\u0098S\u0015mC\u00e4\u00d1\u00a1\u0005g(\u00c3\u00fe\u008f".length();
                    var4_7 = 0;
                    while (true) {
                        var9_8 = var6_5.substring(var4_7, var4_7 += 8).getBytes("ISO-8859-1");
                        v3 = var8_3;
                        v4 = var5_4++;
                        v5 = ((long)var9_8[0] & 255L) << 56 | ((long)var9_8[1] & 255L) << 48 | ((long)var9_8[2] & 255L) << 40 | ((long)var9_8[3] & 255L) << 32 | ((long)var9_8[4] & 255L) << 24 | ((long)var9_8[5] & 255L) << 16 | ((long)var9_8[6] & 255L) << 8 | (long)var9_8[7] & 255L;
                        v6 = 0;
                        break block8;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    v3[v4] = v7;
                    if (var4_7 < var7_6) ** continue;
                    break block9;
                    break;
                }
            }
            var10_9 = v5;
            var12_10 = var2_1.doFinal(new byte[]{(byte)(var10_9 >>> 56), (byte)(var10_9 >>> 48), (byte)(var10_9 >>> 40), (byte)(var10_9 >>> 32), (byte)(var10_9 >>> 24), (byte)(var10_9 >>> 16), (byte)(var10_9 >>> 8), (byte)var10_9});
            v7 = ((long)var12_10[0] & 255L) << 56 | ((long)var12_10[1] & 255L) << 48 | ((long)var12_10[2] & 255L) << 40 | ((long)var12_10[3] & 255L) << 32 | ((long)var12_10[4] & 255L) << 24 | ((long)var12_10[5] & 255L) << 16 | ((long)var12_10[6] & 255L) << 8 | (long)var12_10[7] & 255L;
            switch (v6) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        CipherUtil34.listOfLong = var8_3;
        CipherUtil34.listOfLong_1 = new Long[4];
        CipherUtil34.listOfString[1] = "java/lang/Boolean";
        CipherUtil34.listOfString[3] = "java/lang/Long";
        CipherUtil34.listOfString[6] = "java/lang/Integer";
        CipherUtil34.listOfString[8] = "java/lang/Void";
        CipherUtil34.listOfString[10] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_481(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static long calcLong_44(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x934;
        if (listOfLong_1[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            long l4 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            CipherUtil34.listOfLong_1[n2] = l4;
        }
        return listOfLong_1[n2];
    }

    private static long calcLong_45(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = CipherUtil34.calcLong_44(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite calcCallSite_1446(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1260(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 6;
            case 1 -> 5;
            case 2 -> 49;
            case 3 -> 41;
            case 4 -> 11;
            case 5 -> 53;
            case 6 -> 48;
            case 7 -> 28;
            case 8 -> 23;
            case 9 -> 61;
            case 10 -> 42;
            case 11 -> 45;
            case 12 -> 2;
            case 13 -> 29;
            case 14 -> 0;
            case 15 -> 7;
            case 16 -> 52;
            case 17 -> 17;
            case 18 -> 55;
            case 19 -> 34;
            case 20 -> 51;
            case 21 -> 18;
            case 22 -> 12;
            case 23 -> 38;
            case 24 -> 20;
            case 25 -> 44;
            case 26 -> 25;
            case 27 -> 24;
            case 28 -> 62;
            case 29 -> 43;
            case 30 -> 8;
            case 31 -> 32;
            case 32 -> 37;
            case 33 -> 40;
            case 34 -> 19;
            case 35 -> 57;
            case 36 -> 4;
            case 37 -> 58;
            case 38 -> 36;
            case 39 -> 26;
            case 40 -> 21;
            case 41 -> 59;
            case 42 -> 27;
            case 43 -> 22;
            case 44 -> 63;
            case 45 -> 31;
            case 46 -> 14;
            case 47 -> 3;
            case 48 -> 54;
            case 49 -> 16;
            case 50 -> 9;
            case 51 -> 33;
            case 52 -> 35;
            case 53 -> 50;
            case 54 -> 15;
            case 55 -> 1;
            case 56 -> 30;
            case 57 -> 39;
            case 58 -> 10;
            case 59 -> 47;
            case 60 -> 46;
            case 61 -> 60;
            case 62 -> 56;
            default -> 13;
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
        CipherUtil34.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1010() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "$t7s\u0004X8n5/\u001eL(m~>\u0019_.(#8\u0002Y\"h7s%H?r93\u0011";
        objectArray[1] = Boolean.TYPE;
        CipherUtil34.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "p%G\u0018\u0016J{*VWk_i0T\u0014";
        objectArray[3] = Long.TYPE;
        CipherUtil34.listOfString[3] = "java/lang/Long";
        objectArray[4] = "[VH\u001b\u0010RE^RTrNBC";
        objectArray[5] = "q<PoRrm&R3Hf}%\u0019\"Ln{ CoIjn\"\u0019\u0450";
        objectArray[6] = Integer.TYPE;
        CipherUtil34.listOfString[6] = "java/lang/Integer";
        objectArray[7] = "7/xj|,+5z6f8;61'b0=3kjg4(11\u0551";
        objectArray[8] = Void.TYPE;
        CipherUtil34.listOfString[8] = "java/lang/Void";
        objectArray[9] = "z\"\u001a;\tdf8\u0018g\u0013pv;Sv\u0017xp>\t;\u0012|e<S\u0514";
        objectArray[10] = Double.TYPE;
        CipherUtil34.listOfString[10] = "java/lang/Double";
        objectArray[11] = "I\b^a\u0004uI\bI=\bzSCI#\boT2\u001bzX";
        objectArray[12] = "hq@T=\u0019c~Q\u001b@\u0001pyXR";
        objectArray[13] = "])2f',A30:=8Q0{+90W5!f4)[u !{)S50${\tS50$\u001c-W6\u0017)&<";
        objectArray[14] = "S\u0012\u0010z7\u0011O\b\u0012&-\u0005_\u000bY7)\rY\u000e\u0003z$\u0014UN\u0002=k\u0014]\u000e\u00128k4]\u000e\u00128\u0007\u0005O\u0005";
        objectArray[15] = ",/k\u00199k1:3;xf)<";
        objectArray[16] = "\f2\u000355q\u0010(\u0001i/e\u0000+Jx+m\u0006.\u00105&t\nn\u0016~)`\u00062J}(j\u0017n-](j\u0017\u0012\u0001u#a\u0011%\u0016";
        objectArray[17] = "\u0003\u001dW,%o\u0003\u001d@p)`\u0019V@n)u\u001e'\u00103x";
        objectArray[18] = "9i\u0019JK!%s\u001b\u0016Q55pP\u0007U=3u\nJP9&wP\u0139";
        objectArray[19] = "n7\u0005!@}r-\u0007}Zib.Ll^ad+\u0016!Sxhk\u0017f\u001cx`+\u0007c\u001cAQ$\fj^Au \u000f";
        objectArray[20] = "=z]6\u0003Y6uLybW=~H#";
        objectArray[21] = "\u0001a\u000byMt\u001b%]y6\u007f\u0006#?uLq\r0;hZl\u000b_Tt\faPd\u001adPjk`\u0005m\u000e}Q<\u0016r_\u0010";
        objectArray[22] = "zl9;\u001b\u00038a*%f\u03a5D52%^P~i!:\u000f";
        objectArray[23] = "\t99\u0001B7\u001a>wJ3;\u000f~g\u001d_\t^=:K\u0002^^l\u007f\u0014\\&R}n\u00153";
        objectArray[24] = "^c\u001a\u007fME\u001cn\ta0\u0015`:\u0016dS\u0005\u001bw@zQ{_c\u0011fN\u0000\u00125\u000fd0";
        objectArray[25] = "\u0012]14%\u0010\u000b\u001ev\n\u01b8rK^*p>\t\u0013\n26\\LIYxl0O\u0000Z-\n";
        objectArray[26] = "^\u001eHKvOM\u0019\u0006\u0000\u0007CXY\u0016Wkq\f\u0018K\t\u0007M\u000e\u001b\rAn^\tUF0";
        objectArray[27] = "V\u001c[FF\u007fLX\rF=wFKKmAa]D[6\rf\u0006S\u000f\rCvZX4\t\\\u007f\u0004O\u000eUO`U\"\u000bWY#Q\u0018WDFr<\u001eZNStD\u0012K_R\u001b\u0003CP\u000eP!_PO_=";
        objectArray[28] = ",\u0010h\u000f'\u0018+\u000bv\u0003F\u0265\u0017Ub\u001d(NoYs\f)!)R0T M*\u001b3\u0001F";
        objectArray[29] = "wh.W*\u000fn+ii\u0552m.k5\u00131\u0016v?-US";
        objectArray[30] = "i\u007f9Nge+r*P\u001a\u0479W).\u000ek`lg>R`[";
        objectArray[31] = "\u001b,\u001c\u0012\u0013'Y!\u000f\fn\u0191%*N\u0010P`G3\rW";
        objectArray[32] = "d\\\u0011m%\u001e;\u001a\u0011>\u0019\u000f8\u001f0k\u007f\r1cYsvY9\u0019\bnf\rU";
        objectArray[33] = "_\u0012iD#i\u0016\u000bd[M;\u001b\u0010}Y+,:\u000bbY\b1\u0002\u000efOMj\u0005P=Q)!\u0017\th4";
        objectArray[34] = "<5\bfQZ%vOXGU V\r2sU q\u0011>GC\\6\u001dgA\u0007e=\u0015eJ8";
        objectArray[35] = "9bWXtr !\u0010f\u03d6\u0010`aL\u001cok85TZ\r";
        objectArray[36] = "t\u0019\u0018\fg\tmZ_2q\u0006hm\u0001If\u000f}P&[{\u0006\u0014\u0011\u001d\boP/_\rTdk";
        objectArray[37] = "HQfC0COJxOQ\u0272s\u0014lQ?\u0015\u000b\u0018}@>z";
        objectArray[38] = "B\f!\u007fr\u0019YM,8\u000f\u0019F\b\u000bLEv\u0017\u001a)m`\u000e\u001b\u000b8l\u000f";
        objectArray[39] = "M\u0005\u001aU\u001e<LV\u0005B|\u0444p\u0006\r\f\u00158I\r\u0005\u000e\u001e\u0007N\u0006\\\u0002\u001akMO_W|";
        objectArray[40] = "iO\u0004\u001dy\tr\u000e\tZ\u0004\"Ax4=S)Z~%am\u001epK\t\u000ev_}\f";
        objectArray[41] = "<lgkx4~atu\u0005\u0435\u00020n+?of{|rj";
        objectArray[42] = "\u0002{\u001cOybSf\f\u001b\u0015w^v=\u0011sdig\u0015\u001axb^ps\u001c+wCq\u0017\u0006o!C\n";
        objectArray[43] = "1\u000b\t\u001d>)dWOBE40KoB)'=7\u000fB!c0\rSQ>2]";
        objectArray[44] = "\u0011gItBTSjZj?\u0273/=MvQ\u0005W1\\gP";
        objectArray[45] = "\f-+\u001a~1\f'#D\u0006<\u001b\u0007u^k'\r+\u0012\u001fg9X*(Ct&\tG-Abe\r}qR}4`~)C|?\u001b&}[:]";
        objectArray[46] = "cE\u0017zL\u0006!H\u0004d1I]\u001aFcKZ&B\u0012{\r";
        objectArray[47] = "g\f\u0004\u0015)-)\u001cX\u001e\u0012w,;Z\rtuWH\u0005\u0007ht,\u0010Q\u001f.\u0016";
        Object[] objectArray2 = objectArray;
        objectArray[48] = "o2\u0018) \u0003-?\u000b7]\u04afQd\u000fi,\u0006j*\u001f5'=";
    }

    private static Class calcClass_905(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil34.calcInt_1260(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil34.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2715(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2716(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2717(long l, long l2) {
        int n = CipherUtil34.calcInt_1260(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil34.calcClass_905(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil34.calcClass_905(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil34.calcField_2715(clazz3, string2, clazz2)) != null) {
                    CipherUtil34.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil34.calcField_2716(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil34.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil34.calcClass_905(1447668337685874L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2715(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2716(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2717(long l, long l2) {
        int n = CipherUtil34.calcInt_1260(l, l2);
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
                String string2 = listOfString[n];
                int n3 = string2.indexOf(8);
                clazz3 = CipherUtil34.calcClass_905(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil34.calcClass_905(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil34.calcMethod_2715(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil34.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil34.calcClass_905(1447668337685874L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil34.calcMethod_2716(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil34.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil34.calcClass_905(1447668337685874L, 0L);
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

    private static MethodHandle calcMethodHandle_905(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cb' || c == '\u00aa' || c == '\u00f4' || c == '\u00cf') {
                field = CipherUtil34.calcField_2717(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00aa' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil34.calcMethod_2717(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1267(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil34.calcMethodHandle_905(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1447(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil34.class, "calcLong_45", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil34.class, "calcObject_1267", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

