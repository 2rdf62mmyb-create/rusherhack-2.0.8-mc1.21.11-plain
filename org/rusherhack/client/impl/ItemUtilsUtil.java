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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.util.Mth;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.BooleanSetting8;
import org.rusherhack.client.impl.CipherUtil39;
import org.rusherhack.client.impl.Mode35;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil9;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ItemUtilsUtil
extends BooleanSetting8 {
    public final BooleanSetting booleanSetting;
    public final NumberSetting<Integer> numberSetting;
    public final NumberSetting<Float> numberSetting_1;
    public long longValue;
    public final EnumSetting<Mode35> enumSetting;
    private final List<VoidUtil9> list;
    public final NumberSetting<Float> numberSetting_2;
    public final NumberSetting<Float> numberSetting_3;
    public final NumberSetting<Float> numberSetting_4;
    public final NumberSetting<Float> numberSetting_5;
    public final ColorSetting colorSetting;
    public final NumberSetting<Float> numberSetting_6;
    public final NumberSetting<Float> numberSetting_7;
    public final NumberSetting<Float> numberSetting_8;
    private static final long longValue_1;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public CipherUtil39 calcCipherUtil39(CipherUtil39 cipherUtil39) {
        long l = longValue_1 ^ 0x6286835169DEL;
        ItemUtilsUtil itemUtilsUtil = itemUtilsUtil2;
        ItemUtilsUtil itemUtilsUtil2 = Globals.Minecraft.method_22683();
        cipherUtil39 = new CipherUtil39(cipherUtil39.doubleValue_1 % 1000.0, cipherUtil39.doubleValue % 1000.0);
        return cipherUtil39.calcCipherUtil39_3(1000.0).calcCipherUtil39_1(new CipherUtil39(itemUtilsUtil2.method_4486(), itemUtilsUtil2.method_4502()));
    }

    @Override
    public void method(int n, int n2, RenderContext renderContext, IRenderer2D iRenderer2D) {
        block22: {
            ItemUtilsUtil itemUtilsUtil;
            ItemUtilsUtil itemUtilsUtil2;
            Object object;
            Setting[] settingArray;
            ItemUtilsUtil itemUtilsUtil3;
            block27: {
                block28: {
                    int n3;
                    block20: {
                        int n4;
                        Object object2;
                        long l = longValue_1 ^ 0x405795D4E253L;
                        itemUtilsUtil3 = object2;
                        float f = 1.0f / ((Float)itemUtilsUtil3.numberSetting_2.getValue()).floatValue();
                        settingArray = SettingUtil.getSettingArray_22();
                        iRenderer2D.begin(renderContext.graphics());
                        int n5 = n4 = 5 >> 3;
                        while (n5 < (Integer)itemUtilsUtil3.numberSetting.getValue()) {
                            block25: {
                                float f2;
                                float f3;
                                block26: {
                                    float f4;
                                    block21: {
                                        int n6;
                                        n3 = n4;
                                        if (settingArray == null) break block20;
                                        int n7 = n6 = n3;
                                        while (n7 < (Integer)itemUtilsUtil3.numberSetting.getValue()) {
                                            block24: {
                                                float f5;
                                                float f6;
                                                CipherUtil39 cipherUtil39;
                                                CipherUtil39 cipherUtil392;
                                                block23: {
                                                    float f7;
                                                    object = itemUtilsUtil3.list.get(n4);
                                                    object2 = itemUtilsUtil3.list.get(n6);
                                                    ItemUtilsUtil itemUtilsUtil4 = itemUtilsUtil3;
                                                    cipherUtil392 = itemUtilsUtil4.calcCipherUtil39(((VoidUtil9)object).cipherUtil39);
                                                    cipherUtil39 = itemUtilsUtil4.calcCipherUtil39(((VoidUtil9)object2).cipherUtil39);
                                                    float f5 = (float)cipherUtil392.calcDouble_15(cipherUtil39);
                                                    f5 = ((Float)itemUtilsUtil3.numberSetting_2.getValue()).floatValue();
                                                    if (settingArray == null) break block23;
                                                    float f8 = f6 - f5;
                                                    n5 = f8 == 0.0f ? 0 : (f8 > 0.0f ? 1 : -1);
                                                    if (settingArray == null) break block21;
                                                    if (n5 >= 0 && settingArray != null) break block24;
                                                    float f5 = 1.0f;
                                                    f5 = f7 * f;
                                                }
                                                float f9 = f6 - f5;
                                                int n8 = ColorUtils.transparency((Color)itemUtilsUtil3.colorSetting.getValue(), (int)(f9 * 255.0f)).getRGB();
                                                iRenderer2D.drawLine(cipherUtil392.doubleValue_1, cipherUtil392.doubleValue, cipherUtil39.doubleValue_1, cipherUtil39.doubleValue, ((Float)itemUtilsUtil3.numberSetting_3.getValue()).floatValue(), n8);
                                            }
                                            n7 = ++n6;
                                        }
                                        n5 = ((Mode35)((Object)itemUtilsUtil3.enumSetting.getValue())).equals((Object)Mode35.GRAB) ? 1 : 0;
                                    }
                                    if (settingArray == null) continue;
                                    if (n5 == 0) break block25;
                                    VoidUtil9 voidUtil9 = itemUtilsUtil3.list.get(n4);
                                    object = itemUtilsUtil3.calcCipherUtil39(voidUtil9.cipherUtil39);
                                    object2 = new CipherUtil39(n, n2);
                                    float f2 = (float)((CipherUtil39)object).calcDouble_15((CipherUtil39)object2);
                                    f2 = ((Float)itemUtilsUtil3.numberSetting_2.getValue()).floatValue() + 100.0f;
                                    if (settingArray == null) break block26;
                                    if (f3 >= f2 && settingArray != null) break block25;
                                    float f2 = 1.0f;
                                    f2 = f4 / (((Float)itemUtilsUtil3.numberSetting_2.getValue()).floatValue() + 100.0f);
                                }
                                float f10 = f3 - f2;
                                int n9 = ColorUtils.transparency((Color)itemUtilsUtil3.colorSetting.getValue(), (int)(f10 * 255.0f)).getRGB();
                                iRenderer2D.drawLine(((CipherUtil39)object).doubleValue_1, ((CipherUtil39)object).doubleValue, ((CipherUtil39)object2).doubleValue_1, ((CipherUtil39)object2).doubleValue, ((Float)itemUtilsUtil3.numberSetting_3.getValue()).floatValue(), n9);
                            }
                            n5 = ++n4;
                        }
                        itemUtilsUtil2 = itemUtilsUtil3;
                        if (settingArray == null) break block27;
                        n3 = ((Mode35)((Object)itemUtilsUtil2.enumSetting.getValue())).equals((Object)Mode35.GRAB) ? 1 : 0;
                    }
                    if (n3 == 0) break block28;
                    itemUtilsUtil2 = itemUtilsUtil3;
                    if (settingArray == null) break block27;
                    if (((Boolean)itemUtilsUtil2.booleanSetting.getValue()).booleanValue()) {
                        iRenderer2D.drawCircle(n, n2, ((Float)itemUtilsUtil3.numberSetting_8.getValue()).floatValue(), ((Color)itemUtilsUtil3.colorSetting.getValue()).getRGB());
                    }
                }
                itemUtilsUtil2 = itemUtilsUtil3;
            }
            for (VoidUtil9 voidUtil9 : itemUtilsUtil2.list) {
                VoidUtil9 voidUtil92;
                block30: {
                    int n8;
                    block29: {
                        ItemUtilsUtil itemUtilsUtil5 = itemUtilsUtil3;
                        object = itemUtilsUtil5.calcCipherUtil39(voidUtil9.cipherUtil39);
                        float f = ((Float)itemUtilsUtil5.numberSetting_8.getValue()).floatValue();
                        itemUtilsUtil = itemUtilsUtil3;
                        if (settingArray == null) break block22;
                        int n9 = ((Mode35)((Object)itemUtilsUtil.enumSetting.getValue())).equals((Object)Mode35.BUBBLE);
                        if (settingArray != null) {
                            if (n9 != 0) {
                                double d = new CipherUtil39(n, n2).calcDouble_15((CipherUtil39)object);
                                double d2 = Math.pow(1.0 - d / 1000.0, ((Float)itemUtilsUtil3.numberSetting_7.getValue()).floatValue()) * (double)((Float)itemUtilsUtil3.numberSetting_6.getValue()).floatValue();
                                f *= (float)Mth.method_15350((double)d2, (double)((Float)itemUtilsUtil3.numberSetting_8.getValue()).floatValue(), (double)d2);
                            }
                            n9 = ((Boolean)itemUtilsUtil3.booleanSetting.getValue()).booleanValue();
                        }
                        if (settingArray != null) {
                            if (n9 != 0) {
                                iRenderer2D.drawCircle(((CipherUtil39)object).doubleValue_1, ((CipherUtil39)object).doubleValue, f, ((Color)itemUtilsUtil3.colorSetting.getValue()).getRGB());
                            }
                            n9 = ((Mode35)((Object)itemUtilsUtil3.enumSetting.getValue())).equals((Object)Mode35.REPEL);
                        }
                        n8 = n9;
                        voidUtil92 = voidUtil9;
                        if (settingArray == null) break block29;
                        if (n8 == 0) break block30;
                        n8 = n;
                    }
                    voidUtil92.doInt_11(n8, n2, renderContext.partialTicks());
                    continue;
                }
                voidUtil92.doLong(itemUtilsUtil3.longValue, renderContext.partialTicks());
                if (settingArray != null) continue;
            }
            iRenderer2D.end();
            itemUtilsUtil = itemUtilsUtil3;
        }
        itemUtilsUtil.longValue = System.currentTimeMillis();
    }

    private void doVoid_366() {
        Object object;
        int n;
        int n2;
        Setting[] settingArray;
        ItemUtilsUtil itemUtilsUtil;
        long l;
        block5: {
            l = longValue_1 ^ 0x1B7BDD5376CFL;
            itemUtilsUtil = iterator;
            Setting[] settingArray2 = SettingUtil.getSettingArray_22();
            itemUtilsUtil.list.clear();
            settingArray = settingArray2;
            Random random = new Random(System.nanoTime());
            n = n2 = 3 ^ 3;
            while (n < (Integer)itemUtilsUtil.numberSetting.getValue()) {
                ItemUtilsUtil itemUtilsUtil2 = itemUtilsUtil;
                Iterator<VoidUtil9> iterator = itemUtilsUtil2.calcCipherUtil39(new CipherUtil39(random.nextFloat() * 1000.0f, random.nextFloat() * 1000.0f));
                object = new CipherUtil39(random.nextFloat() * 2.0f - 1.0f, random.nextFloat() * 2.0f - 1.0f);
                itemUtilsUtil2.list.add(new VoidUtil9(itemUtilsUtil, (CipherUtil39)((Object)iterator)).calcVoidUtil9_1((CipherUtil39)object).calcVoidUtil9(((Float)itemUtilsUtil.numberSetting_1.getValue()).floatValue()));
                n = ++n2;
                if (settingArray != null) {
                    continue;
                }
                break block5;
            }
            n = 0;
        }
        int n3 = n2 = n;
        while (true) {
            long cfr_ignored_0 = 0x69DAC158AD74A3F3L ^ l;
            if (n3 >= 100) break;
            Iterator<VoidUtil9> iterator = itemUtilsUtil.list.iterator();
            block2: while (true) {
                Iterator<VoidUtil9> iterator2 = iterator = iterator;
                while (iterator2.hasNext()) {
                    object = iterator.next();
                    iterator = iterator;
                    ((VoidUtil9)object).doLong(0L, 0.0f);
                    if (settingArray == null) continue block2;
                }
                break;
            }
            n3 = ++n2;
        }
    }

    public ItemUtilsUtil() {
        long l = longValue_1 ^ 0x47F7D9105586L;
        long cfr_ignored_0 = 0x93E1327C086A012L ^ l;
        super("Particles");
        ItemUtilsUtil itemUtilsUtil = this;
        long cfr_ignored_1 = 0x4856F4E47721BEC7L ^ l;
        this.enumSetting = new EnumSetting<Mode35>("Mode", Mode35.REPEL);
        ItemUtilsUtil itemUtilsUtil2 = this;
        long cfr_ignored_2 = 0x20447A9D235B6F2L ^ l;
        itemUtilsUtil.booleanSetting = new BooleanSetting("Circles", (3 & 5) != 0);
        ItemUtilsUtil itemUtilsUtil3 = this;
        long cfr_ignored_3 = 0x76B772086BE53418L ^ l;
        long cfr_ignored_4 = 0x71D3B73959068653L ^ l;
        long cfr_ignored_5 = 0x462FB4CFC4A4A9F1L ^ l;
        this.numberSetting = new NumberSetting<Integer>("Particles", 30, 4 ^ 5, 250).onChange(object -> {
            long l = longValue_1 ^ 0x5CB55DE919B2L;
            ItemUtilsUtil itemUtilsUtil = object2;
            Object object2 = object;
            object = itemUtilsUtil;
            super.doVoid_366();
        });
        ItemUtilsUtil itemUtilsUtil4 = this;
        long cfr_ignored_6 = 0x50C2A18F75029950L ^ l;
        itemUtilsUtil4.numberSetting_8 = new NumberSetting<Float>("Radius", Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(5.0f)).incremental(0.1);
        ItemUtilsUtil itemUtilsUtil5 = this;
        long cfr_ignored_7 = 0x11BAF8A48D26D336L ^ l;
        itemUtilsUtil4.numberSetting_1 = new NumberSetting<Float>("Velocity", Float.valueOf(8.0f), Float.valueOf(1.0f), Float.valueOf(20.0f)).incremental(0.1).onChange(object -> {
            long l = longValue_1 ^ 0x63B2312F8D66L;
            ItemUtilsUtil itemUtilsUtil = object2;
            Object object2 = object;
            object = itemUtilsUtil;
            super.doVoid_366();
        });
        ItemUtilsUtil itemUtilsUtil6 = this;
        long cfr_ignored_8 = 0x3395425163592EF1L ^ l;
        itemUtilsUtil6.numberSetting_3 = new NumberSetting<Float>("Thickness", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(3.0f)).incremental(0.1);
        ItemUtilsUtil itemUtilsUtil7 = this;
        long cfr_ignored_9 = 0x56BF404C24F134EDL ^ l;
        itemUtilsUtil6.numberSetting_2 = new NumberSetting<Float>("MaxLineDist", Float.valueOf(150.0f), Float.valueOf(10.0f), Float.valueOf(300.0f)).incremental(0.1);
        ItemUtilsUtil itemUtilsUtil8 = this;
        long cfr_ignored_10 = 0x76562E66A278D8B7L ^ l;
        itemUtilsUtil7.numberSetting_5 = new NumberSetting<Float>("RepelRadius", Float.valueOf(100.0f), Float.valueOf(10.0f), Float.valueOf(300.0f)).incremental(0.1).setVisibility(() -> {
            long l = longValue_1 ^ 0x866DDE5043FL;
            return ((Mode35)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode35.REPEL);
        });
        ItemUtilsUtil itemUtilsUtil9 = this;
        long cfr_ignored_11 = 0x18D5D5930BE05692L ^ l;
        this.numberSetting_4 = new NumberSetting<Float>("RepelForce", Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(5.0f)).incremental(0.1).setVisibility(() -> {
            long l = longValue_1 ^ 0x12D636958BA1L;
            return ((Mode35)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode35.REPEL);
        });
        ItemUtilsUtil itemUtilsUtil10 = this;
        long cfr_ignored_12 = 0x45B8E68CB2AD2E8FL ^ l;
        this.numberSetting_6 = new NumberSetting<Float>("BubbleExpansionFactor", Float.valueOf(15.0f), Float.valueOf(0.0f), Float.valueOf(30.0f)).incremental(0.1).setVisibility(() -> {
            long l = longValue_1 ^ 0x211C481E3615L;
            return ((Mode35)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode35.BUBBLE);
        });
        ItemUtilsUtil itemUtilsUtil11 = this;
        long cfr_ignored_13 = 0x4D3641FDDB90FA08L ^ l;
        this.numberSetting_7 = new NumberSetting<Float>("BubbleDistanceExponent", Float.valueOf(7.0f), Float.valueOf(0.0f), Float.valueOf(30.0f)).incremental(0.1).setVisibility(() -> {
            long l = longValue_1 ^ 0x5BC688FCDAD8L;
            return ((Mode35)((Object)((Object)this.enumSetting.getValue()))).equals((Object)Mode35.BUBBLE);
        });
        long cfr_ignored_14 = 0x26088EBEB9CB12B8L ^ l;
        ItemUtilsUtil itemUtilsUtil12 = this;
        long cfr_ignored_15 = 0x5E2219BDCEB6BF6BL ^ l;
        itemUtilsUtil12.colorSetting = new ColorSetting("Color", Color.WHITE).setAlphaAllowed(5 >> 3);
        this.longValue = System.currentTimeMillis();
        ItemUtilsUtil itemUtilsUtil13 = this;
        this.list = new ArrayList<VoidUtil9>();
        Setting[] settingArray = new Setting[12];
        settingArray[3 ^ 3] = this.enumSetting;
        settingArray[3 & 5] = this.booleanSetting;
        settingArray[2] = this.numberSetting;
        settingArray[3] = this.numberSetting_8;
        settingArray[4] = this.numberSetting_1;
        settingArray[5] = this.numberSetting_3;
        long cfr_ignored_16 = 0x4E9C4C19C9C606FCL ^ l;
        settingArray[6] = this.numberSetting_2;
        long cfr_ignored_17 = 0x7ADA997525A8CEFCL ^ l;
        settingArray[7] = this.numberSetting_5;
        long cfr_ignored_18 = 0x1604215938DE1239L ^ l;
        settingArray[8] = this.numberSetting_4;
        long cfr_ignored_19 = 0x1D75A05046CDA3CAL ^ l;
        settingArray[9] = this.numberSetting_6;
        long cfr_ignored_20 = 0x28EDB1A0CDA00D5FL ^ l;
        settingArray[10] = this.numberSetting_7;
        long cfr_ignored_21 = 0x7F669C554BE46916L ^ l;
        settingArray[11] = this.colorSetting;
        this.setSettingArray_26(settingArray);
        this.doVoid_366();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ItemUtilsUtil.longValue_1 = VectorUtil.calcUtil3_2(6663703989654516776L, 554310541954792481L, MethodHandles.lookup().lookupClass()).calcLong_10(249209364466858L);
                        ItemUtilsUtil.listOfObject = new Object[114];
                        ItemUtilsUtil.listOfString_2 = new String[114];
                        ItemUtilsUtil.doVoid_367();
                        ItemUtilsUtil.map = new HashMap<K, V>(13);
                        var11 = ItemUtilsUtil.longValue_1 ^ 1067822049595L;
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
                        var20_3 = new String[13];
                        var18_4 = 0;
                        var17_5 = "B\u00d9\u00a8c\u008d\\\u00a5x2\u00f8\fg\u0011\u00d8|\t\u001ar\u00b5\u00db>\u00d8Eu\u00c9\\)\u008aI\u0015\u009b_W\u000b\u00d7\u00f0\u00ae\u0083GA\u0018\u0081\u00d3\u00a1L\u00f5\u00c4\u00d2D\u00b0\u00eea\u0081\u00c16\u00d6\u0014\u0084\u00b9\u00be\u00c3\u00e9\u00d9P_\u0010\u0017\u00d2u\u00b8\u00dc\u00day\u0094\u00c7\u00a0\u00fb@\u00d3K\u00e9\u00e1 6\u00ba!f\u00a6J\u0018\u009e^\u00ec\u009b\u00022w\u00ea\u00fb7\u00f0!\u00beX;CNv?oycd\u00f8\u001e\u0010\u00e1\u008b\u009d\u00c2iay\u00e7k\u0005CbE\u0089\u00e2d\u0018\u00e7\\cB\u00e8\u001d!\u0086\u00c3\u00c8\u009c\u0010\"1&\u00a6.\u0083e\u0083\u009a\u00b0\u00fcy\u0018\u00b3R\u00e5_y\u00e2\u00f6\u001dB\u008f\r\u00b7\u00b3\u00f2\u00f1\u00db~y\u0004\u0095\u007f\u00d4\u0019E\u0010#\u008e\u00fc\u00bd\u00f6\u0088GT\u008b\u00ed\u009f{H\u00f1/Y \u0007\u00f1x\u00aeP\u00eb4\u0015\u0096Vq\u00af\u00ec7\u00f0\u00dd{\u0014!\u0006V\u0093\u0000\u00d4I\u00b09\u001d\u00af\u0002\u009b\u0090 Z\u00c70\u00b0\u000b,C\u00beE3M\u0097\u00a0\u009aK\u00fb-\u00fck\u00ae\u00e8\u0000\u00db\u009a\u00dc\u0090\u001d(\u00b5\"\u0001d(\u001c\u00c1\u0017?#e\u0095\u00ea)\u0005\u0019\u0013\u00c6\u00af\u000e\u00faT\u00ff\u00ae\u00e8^\u00e7\u00b65\u0089\u0007~U!q\u009c\u009c\\U*l\u0005\u0004r0";
                        var19_6 = "B\u00d9\u00a8c\u008d\\\u00a5x2\u00f8\fg\u0011\u00d8|\t\u001ar\u00b5\u00db>\u00d8Eu\u00c9\\)\u008aI\u0015\u009b_W\u000b\u00d7\u00f0\u00ae\u0083GA\u0018\u0081\u00d3\u00a1L\u00f5\u00c4\u00d2D\u00b0\u00eea\u0081\u00c16\u00d6\u0014\u0084\u00b9\u00be\u00c3\u00e9\u00d9P_\u0010\u0017\u00d2u\u00b8\u00dc\u00day\u0094\u00c7\u00a0\u00fb@\u00d3K\u00e9\u00e1 6\u00ba!f\u00a6J\u0018\u009e^\u00ec\u009b\u00022w\u00ea\u00fb7\u00f0!\u00beX;CNv?oycd\u00f8\u001e\u0010\u00e1\u008b\u009d\u00c2iay\u00e7k\u0005CbE\u0089\u00e2d\u0018\u00e7\\cB\u00e8\u001d!\u0086\u00c3\u00c8\u009c\u0010\"1&\u00a6.\u0083e\u0083\u009a\u00b0\u00fcy\u0018\u00b3R\u00e5_y\u00e2\u00f6\u001dB\u008f\r\u00b7\u00b3\u00f2\u00f1\u00db~y\u0004\u0095\u007f\u00d4\u0019E\u0010#\u008e\u00fc\u00bd\u00f6\u0088GT\u008b\u00ed\u009f{H\u00f1/Y \u0007\u00f1x\u00aeP\u00eb4\u0015\u0096Vq\u00af\u00ec7\u00f0\u00dd{\u0014!\u0006V\u0093\u0000\u00d4I\u00b09\u001d\u00af\u0002\u009b\u0090 Z\u00c70\u00b0\u000b,C\u00beE3M\u0097\u00a0\u009aK\u00fb-\u00fck\u00ae\u00e8\u0000\u00db\u009a\u00dc\u0090\u001d(\u00b5\"\u0001d(\u001c\u00c1\u0017?#e\u0095\u00ea)\u0005\u0019\u0013\u00c6\u00af\u000e\u00faT\u00ff\u00ae\u00e8^\u00e7\u00b65\u0089\u0007~U!q\u009c\u009c\\U*l\u0005\u0004r0".length();
                        var16_7 = 40;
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
                            var20_3[var18_4++] = ItemUtilsUtil.calcString_233(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00d4l\u0017or\u00e7\u00af\u00c4\u00c1\u00bf\u00cdY\u0089$\u009a\u00d3\u00cdX\u00d9\u0098PZ\u00a7\u00d4\u009c7-\u00b2\u00b3\\\u00d7\u00bd >\u009bs(\u00a7\u00c9\u00d6\u0087\u00cb\u00a5\u00caL\u00ea\u00faz\u00e1\u00bf\f\u00fd\u00f0\u00c8\u0082\u008e\u0003\u00ed\u00b7c\u0011c\u0086\u0083Z";
                            var19_6 = "\u00d4l\u0017or\u00e7\u00af\u00c4\u00c1\u00bf\u00cdY\u0089$\u009a\u00d3\u00cdX\u00d9\u0098PZ\u00a7\u00d4\u009c7-\u00b2\u00b3\\\u00d7\u00bd >\u009bs(\u00a7\u00c9\u00d6\u0087\u00cb\u00a5\u00caL\u00ea\u00faz\u00e1\u00bf\f\u00fd\u00f0\u00c8\u0082\u008e\u0003\u00ed\u00b7c\u0011c\u0086\u0083Z".length();
                            var16_7 = 32;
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
                            var20_3[var18_4++] = ItemUtilsUtil.calcString_233(var21_9).intern();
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
                ItemUtilsUtil.listOfString = var20_3;
                ItemUtilsUtil.listOfString_1 = new String[13];
                ItemUtilsUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[10];
                var3_13 = 0;
                var4_14 = " \u00c2\u00bf\u00c1\u00ea\n\u0017\u0082\u00c7\u008d\u00b07\u009e\u00e2A\u00958\u00c4+\u00a0Zh\u0094l+\u0005\u00a7\u001a\u00fb\u00b0\u00fc\u008d\u00e4\u0005\u00d5?\u00f8\u00d8\u00e6\u00b9p\u00e7\u0003\u0088_\u00bd\u00ecY\u00ec\u00ad\u0019\u00af\u0083I70\b\u001bm\u008cg0\u00ecs";
                var5_15 = " \u00c2\u00bf\u00c1\u00ea\n\u0017\u0082\u00c7\u008d\u00b07\u009e\u00e2A\u00958\u00c4+\u00a0Zh\u0094l+\u0005\u00a7\u001a\u00fb\u00b0\u00fc\u008d\u00e4\u0005\u00d5?\u00f8\u00d8\u00e6\u00b9p\u00e7\u0003\u0088_\u00bd\u00ecY\u00ec\u00ad\u0019\u00af\u0083I70\b\u001bm\u008cg0\u00ecs".length();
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
                    var4_14 = "p&\u008e-*%g\u0015l\u00b1`\u00b9P\u0013{\f";
                    var5_15 = "p&\u008e-*%g\u0015l\u00b1`\u00b9P\u0013{\f".length();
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
        ItemUtilsUtil.listOfLong = var6_12;
        ItemUtilsUtil.listOfInteger = new Integer[10];
        ItemUtilsUtil.listOfString[2] = "\u00ffO\u00c7U\u0090>\u00e52";
        ItemUtilsUtil.listOfString[8] = "\u009e\u00fa\u00be}\u00fc\u00bc\u00f7\u00c5\u00ef\u00cdP\u00d9\u0081\u00a7^c";
        ItemUtilsUtil.listOfString[9] = "\u00ac\u00f8h\u00f8\u00b2,\u008b[|NEP\u00af\u00e9\u00e5Q";
        ItemUtilsUtil.listOfString_2[1] = "java/lang/Void";
        ItemUtilsUtil.listOfString_2[6] = "java/lang/Boolean";
        ItemUtilsUtil.listOfString_2[8] = "java/lang/Double";
        ItemUtilsUtil.listOfString_2[10] = "java/lang/Integer";
        ItemUtilsUtil.listOfString_2[15] = "java/lang/Long";
        ItemUtilsUtil.listOfString_2[22] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_169(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_233(byte[] byArray) {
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

    private static String calcString_234(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7FD0;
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
            ItemUtilsUtil.listOfString_1[n2] = ItemUtilsUtil.calcString_233(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_405(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemUtilsUtil.calcString_234(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_431(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_379(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4FA2;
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
            ItemUtilsUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_380(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ItemUtilsUtil.calcInt_379(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_432(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_381(long l, long l2) {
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
            case 0 -> 24;
            case 1 -> 62;
            case 2 -> 58;
            case 3 -> 52;
            case 4 -> 28;
            case 5 -> 34;
            case 6 -> 53;
            case 7 -> 59;
            case 8 -> 7;
            case 9 -> 38;
            case 10 -> 6;
            case 11 -> 36;
            case 12 -> 35;
            case 13 -> 11;
            case 14 -> 23;
            case 15 -> 2;
            case 16 -> 56;
            case 17 -> 15;
            case 18 -> 40;
            case 19 -> 43;
            case 20 -> 31;
            case 21 -> 9;
            case 22 -> 61;
            case 23 -> 47;
            case 24 -> 60;
            case 25 -> 12;
            case 26 -> 14;
            case 27 -> 17;
            case 28 -> 18;
            case 29 -> 54;
            case 30 -> 44;
            case 31 -> 37;
            case 32 -> 33;
            case 33 -> 8;
            case 34 -> 51;
            case 35 -> 5;
            case 36 -> 42;
            case 37 -> 10;
            case 38 -> 30;
            case 39 -> 55;
            case 40 -> 63;
            case 41 -> 27;
            case 42 -> 4;
            case 43 -> 57;
            case 44 -> 45;
            case 45 -> 41;
            case 46 -> 20;
            case 47 -> 19;
            case 48 -> 21;
            case 49 -> 48;
            case 50 -> 46;
            case 51 -> 16;
            case 52 -> 39;
            case 53 -> 25;
            case 54 -> 13;
            case 55 -> 26;
            case 56 -> 0;
            case 57 -> 50;
            case 58 -> 29;
            case 59 -> 1;
            case 60 -> 32;
            case 61 -> 49;
            case 62 -> 3;
            default -> 22;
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
        ItemUtilsUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_367() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u000f|bU5\u0016\u0013f`\t/\u0002\u0003e+\u0018+\n\u0005`qU.\u000e\u0010b+\u00b1";
        objectArray[1] = Void.TYPE;
        ItemUtilsUtil.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = " 0~A\u001c0<*|\u001d\u0006$,)7\f\u00017*lj\n\u001a1&,~A++:/J\n\u001a1&,~";
        objectArray[3] = "H\u0015x\u001d\u0019\nT\u000fzA\u0003\u001eD\f1P\u0007\u0016B\tk\u001d\u0002\u0012W\u000b1\u0412";
        objectArray[4] = "\u000e\u0011Lo 7\u0012\u000bN3:#\u0002\b\u0005\"=0\u0004MX$&6\b\rLo\u0001'\u0015\u0017B/5";
        objectArray[5] = "\b9$\u0006Pt\u000365I1z\b=1\u0013";
        objectArray[6] = Boolean.TYPE;
        ItemUtilsUtil.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "*\u0005MFF(6\u001fO\u001a\\<&\u001c\u0004\u000bX4 \u0019^F]05\u001b\u0004\u050c";
        objectArray[8] = Double.TYPE;
        ItemUtilsUtil.listOfString_2[8] = "java/lang/Double";
        objectArray[9] = "=\u0001\u0005E\u001ds=\u0001\u0012\u0019\u0011|'J\u0012\u0007\u0011i ;@[D+";
        objectArray[10] = Integer.TYPE;
        ItemUtilsUtil.listOfString_2[10] = "java/lang/Integer";
        objectArray[11] = "\u0012z?22f\u0012z(n>i\b1(p>|\u000f@x-o";
        objectArray[12] = "j/4\u0015\u007f<v56Ie(f6}Xa `3'\u0015l9ls\u0014Wb+d1 ";
        objectArray[13] = "d%]L_Zx?_\u0010ENh<\u0014\u0001B]nyI\u0007Y[b9]LcZf5_\u0010~J\u007f#S\fJ";
        objectArray[14] = "S%$8\u001dfX*5wzdM!5<A";
        objectArray[15] = Long.TYPE;
        ItemUtilsUtil.listOfString_2[15] = "java/lang/Long";
        objectArray[16] = "6I\"#\u0016\u007f*S \u007f\fk:Pkn\bc<U1#\u0005z0\u00150y\rf*\u0015\fy\u0001g\fO,a\u0017";
        objectArray[17] = "w\u0015\\tEi|\u001aM;8qo\u001dDr";
        objectArray[18] = "q\u007f\u00168t'me\u0014dn3}f_uj;{c\u00058g\"w#\u0002sr&wc\u00168E=rb\u0003Ec&jd\u001fq";
        objectArray[19] = "47KR-\u0016*?Q\u001de\u001605IZl\rp\u0015R]p\u001633O";
        objectArray[20] = "\u000bV\u00074j\u0018\u0017L\u0005hp\f\u0007ONyt\u0004\u0001J\u00144y\u001d\r\n\u0015s6\u001a\rJ\u0004uoC3M\u000e~w\u001a2M\u0005mP\f\n@\f\u007fj/\u0005W\u0005";
        objectArray[21] = "/L~YZ9$Co\u001629*L|";
        objectArray[22] = Float.TYPE;
        ItemUtilsUtil.listOfString_2[22] = "java/lang/Float";
        objectArray[23] = "ci5&Zxhf$i'mz|&*";
        objectArray[24] = "X3\u0015>D\u0003E&M\u001c\u0005\u000e] ";
        objectArray[25] = ",0\"\u000b2\u0006'?3D^\u0005)=1\u000br";
        objectArray[26] = "E\u0002\u000b\u00130#Y\u0018\tO*7I\u001bB^-$O^\u001fX6\"C\u001e\u000b\u0013\u00009E\u001c\t\\,\u0005O\u0004\u0018T,1";
        objectArray[27] = "U&Rs\u000e{I<P/\u0014oY?\u001b>\u0010g_:As\u0015cJ8\u001b\u0419";
        objectArray[28] = ">\u0002\u0016v-|\u0017;\nl/ \r/\u001aod1\n<\u001c*97\u0011:\u0010j-|6+\rp#<\u0002u";
        objectArray[29] = "\u000eKJ\u0015\u0010z\u0010CPZXz\nIH\u001dQaJhS\u001bRj\u0005Do\u0001N\u007f\bCY\u0006";
        objectArray[30] = "e^*~[\u001dyD(\"A\tiGc3E\u0001oB9~@\u0005z@c\u03c7";
        objectArray[31] = "B~\u0007\u0018\u0019V^d\u0005D\u0003BNgNU\u0007JHb\u0014\u0018\nSD\"\u0012S\u0005GH~Nd\u000eMIi\u0012u\u0004MYi\u0018B";
        objectArray[32] = "\u0011,]3\u0019p\u0011,Jo\u0015\u007f\u000bgJq\u0015j\f\u0016\u001a.F";
        objectArray[33] = "aC%/\u007f=}Y'se)mZlba!k_6/l8g\u001f0dc,kClH_-`U'sh:<u";
        objectArray[34] = "\u000eM@\u007f[\u0002\u0012WB#A\u0016\u0002T\t2E\u001e\u0004QS\u007f@\u001a\u0011S\t\u0208";
        objectArray[35] = "7j\u0018\u0002*}\u001eS\u0004\u0018(!\u0004G\u0014\u001bc0\u0003T\u0012^>6\u0018R\u001e\u001e*}?C\u0003\u0004$=\u000b\u001d";
        objectArray[36] = "\u000eE\u0016'1m\u0010M\fhVl\u0001V\u00012pj";
        objectArray[37] = "\u0019lyU\t+\u0007dc\u001ak7\u0000y";
        objectArray[38] = "\u001ee\u0017F+=\u0015j\u0006\tH0\u0000l";
        objectArray[39] = "A\u001dw4!RA\u001d`h-][V`v-H\\'2/}";
        objectArray[40] = "sw>-%>sw)q)1i<)o)$nMy6{e";
        objectArray[41] = "\u000f\u0005|o4?\u0013\u001f~3.+\u0003\u001c5\")8\u0005Yn5/&\u0013YX.*%\u0012\"o(*9";
        objectArray[42] = "7$Kn=\r),Q!A\u00193!Rb";
        objectArray[43] = "\u001ckI}t\u0003H:FB\u00f0j\u0016?\u000b\"h\u0000\u001fz\u0006?";
        objectArray[44] = "nvjz\u0013R<th\u007f*OhwPrN]h\u000baa\u0010Q<;?e\u0014C\u0005";
        objectArray[45] = "#X\u001b\u00129Fw\t\u0014-\u010a/)\fYM%E ITP";
        objectArray[46] = "4)(1\u000e\u007f2< !n84$2>)(]\u007f-)\u001c+>,67RF4)(1\u000e\u007f2< !n";
        objectArray[47] = "K\u0011}IW6SWv\u001ff~!F&[\u001a8\u001c@r\\\rRJ\u0016cY\foLBdNf";
        objectArray[48] = "{5+/7\u0004.7wwR\u0013-rLz6\u0001-\u000e./mC*bva/\u0018@";
        objectArray[49] = "jP\u0003\u00179\u0007h@\fGX\u00039L\rJ41h\f]\u0013XY6J\u001f@;\n-TQ-";
        objectArray[50] = "\r7:QrgYf5n\u017e\u000e\u0007cx\u000end\u000e&u\u0013";
        objectArray[51] = "kpG~P\u001b9rE{i\u0012mqj{\u0011\tiDG{\u000e\u0016ma##\u000e\u0011oi\u0013rV\tx\rHb\r\b9\u007f\u001a`\u000f\r\u0000";
        objectArray[52] = "\r\u0006\u0002r,tXO\u0017tJb\u0012W\u0005r+f\u0013>\u0018n.hUU\u0007p$ch";
        objectArray[53] = "4\u0011\to\td`@\u0006P\u01bc\r6\u0016\u0012k\u001ban\u001c\u000baj";
        objectArray[54] = "Hzke[l[!-:b+%zly\u001em\u0018|8~\t\u0007N*){\b:H~.lb";
        objectArray[55] = "yM^\u0011kwx\b\u001d\u0003\u0014\u0126\u001d\u0018\b\u0010uks\u0000\u000fQ*\u0019s\u000e\u0001\u001dx# \u0015W\u0017\u0014 t\u0015]\u001cxx~\fWm";
        objectArray[56] = "i4\u000fstq95Sq\u000f n1Qpf,W?Q`bJ51MrkzdiUe\u000f";
        objectArray[57] = "6mr*a6*pzv\u001d>2gi{a84\nkpy2vmy\u007ft%N";
        objectArray[58] = "m.\u0019>\u0016k9\u007f\u0016\u0001\u051e\u0002.'\u00079\tk2:\u000fe";
        objectArray[59] = "jVN\u0014f~>\u0007A+\u00d8\u0017:EUJ<ehGWO";
        objectArray[60] = "t\u0001\u0016\u0010ECm\u001cIW5\u0006j\u0002u\u0013E\u00034F\u001cJH\u001d4}H^HG6\u0014\u0011SVG\r@\u0005S\fEd\u0019\bM\f~";
        objectArray[61] = "qMH&^ypT\u0003+$X\u0006ut^$8+\\\u0005`_92\u0017\b";
        objectArray[62] = "\f1G8hfX`H\u0007`\u000fM>Z`orR/D`\u000buV=_cvjG#_\u0007";
        objectArray[63] = "\b,|h=\u0017\u000bmjp\\\u0018\by\f35\u0011Ud`k?\b_\u0015";
        objectArray[64] = "\u0004\"&\u0015)5Ps)*\u03f9\\\u000evdJ56\u00073iW";
        objectArray[65] = "\u0017A>QV\tC\u00101n\u0538`\u001d\u0015|\u000eJ\n\u0014Pq\u0013";
        objectArray[66] = "XP\b5\u0006_\f\u0001\u0007\n\u03ba6ZG\u00150\u0006I\nNIq";
        objectArray[67] = "?J)n%|!B7lD\u007f.W5[ ~*[I{;~3Ks( (9'";
        objectArray[68] = "\u0007-Y\u0003N}\u0004lO\u001b/s\u001b}V*Ne\npDa\u0012o\u001c-\u0012\bKb\u0002-)\\_bX/@\u0005R|X\u0014\u0014\u0011R&Z}M\u001cL&a+K\u001b]r\u0002xP\u0005\u0013\u001fX}MZ^s\u0000wTP/";
        objectArray[69] = "jG.B.\u001e>\u0016!}\u02f5w`\u0013l\u001d2\u001diVa\u0000";
        objectArray[70] = "\u007fP9\u0011zUr\u001f2\u0006\u0006\u04acC\u001d-\u0007?\u0001*D \u0019?";
        objectArray[71] = "3\u0012U\u0002\u0010=c\u0013\t\u0000kx:\u0014\u0012\u0001,hSL\b\u0014\u0004bc\u001dP\f\u0013\u00063\u0012U\u0002\u0010=c\u0013\t\u0000k";
        objectArray[72] = "dEt}}/`\u0014nj\u001d9b\u001cyZ|:fzwh`>y\u0014oo!a\u000b";
        objectArray[73] = "q\b ,\u0000<m\u0015(p|:d\u0013A+\u001e/{\u0002\"x\u000515o}(Cjc\u0003%f\u00011\t";
        objectArray[74] = "/\u0015<fkm&P1{\u0014fxD{kqjxShb\u0014:nR8=}ccL8\u0006%=#O~l,x.R\u0001";
        objectArray[75] = "u\b?\u001c2mp\u0015<\u0012V\u0222\u0014\u001e,\u0006'z\u007f\u001e'\t<\u0002-\u00102C'nu\u001a+IV";
        objectArray[76] = "(U\f1i8/EZl\u0019 zPT2u\u0012-\u0016\ne\"E)LZox$+\\U?\u0019";
        objectArray[77] = "@T98]\u0002C\u0015/ <\f\\\u00046\u001e]\u0006Kmt*AY\u001d\u0004-'_Y&P9'\u0005[O\t49\u0005`\u001b\u001d4c\u0007\tB\u0010*c<]V\u0010paU\u0004[\u000epZR\u001fA\u001d%`\u0001\u0004\u0017\u0017Ie^\u001aT\u0000*6E\u0004\u001amp3X[W\u0001(9AQ&";
        objectArray[78] = "C'4h\u0016\u0017Nh?\u007fj\u0538\u007fk g\u0001\u0004\u0010fol\u0016xB'-:Q\u0011\u001b*3:j";
        objectArray[79] = "W,#U\rx\u0003},j%\u0011]xa\n\u0011{T=l\u0017";
        objectArray[80] = "t{\u0012\u0003wN *\u001d<\u00e4'~/P\\kMwj]A";
        objectArray[81] = "\u0011H<?l8G\u001270\u0006/\u001b\u00141sX(\u001b\u000e5\u000fh>\u0018\u000345;%N\tX";
        objectArray[82] = "\rf<;\u001fu\u0004#1&`dQ _:\u001b~V=e:\u001cn<?`!\u0003 _c<c\n\u001f\rf<;\u001fu\u0004#1&`";
        objectArray[83] = ",$!^59-abLJ\u02f2H$iF!+')&M6W,$!^59-abLJ";
        objectArray[84] = "^V\fY8p_OGTBA9|7!\u000f\u000b^V\fY8p_OGT";
        objectArray[85] = "}\u0018\u001d3\u0011\u001bpW\u0016$m\u020aAU\t%TO(\f\u0004;T";
        objectArray[86] = "l4.6&`a{%!Z\u0565Px:91s?uu2&\u000fl4.6&`a{%!Z";
        objectArray[87] = "};A1 \u0002)jN\u000e\u057dk/;Co1\u00057<\u00020";
        objectArray[88] = "\r\t8\u001e\u0001\u0004\fL{\f~\u0555i\nb\u0018\f\u0007\nYy\u0006BjVWz\u0010\u0013\t\u0005Ld^~\u0004\u0016Rp\u000eDW\r\u0004zbG\u0003\r\u000eq\u000e\u001f\t\u0014\u0004\u0000";
        objectArray[89] = "*\u001f\u0007S\u000fB+\u0006L^uvJ6<oOYaC\f\u0014N@*N";
        objectArray[90] = "\u001bJLpb2\u0012\u000fAm\u001d?L;\u0011y{7Gp\u001d/{!G\u0015\f~a6*AK-}'@H\u000e `X";
        objectArray[91] = "\u000bht52/\b)b-S'\u0000>e1S(\u00115aj87\u000f?jWj$\tju;2.\u0010`\u0004";
        objectArray[92] = "\u001aP\u007f\u0014{z\u0001T`\u0004@\u02c5|Ru\u00041>\u0017R~\u000b*F";
        objectArray[93] = "BJEh?NPEH\u007f\u0007OWX]\u0005;\u0015\u0005\u0017Kic[GL!";
        objectArray[94] = "P\u0012\n\t$YV\u0007\u0002\u0019D\u0001_\u00073\u0002 \u001dT{R\t>\u0012T\u0018\u0001\u0012 \\9";
        objectArray[95] = "CCq`\bKB\u00062rw\u02ba'C9x\u001cYHNvs\u000b";
        objectArray[96] = "\u0016}f2nHB,i\r\u057a!\u001c)$mrK\u0015l)p";
        objectArray[97] = "S(}\"hgA'p5P`B1_\" |+v~7?d\u001b'&/(\u0000";
        objectArray[98] = "X[\u00026\u000eiDF\njrkDQ\ntr9IXX\u007f\u001eaCAR\u000e";
        objectArray[99] = "\u0016+R=k\u0013\u00031CwR\b\u0001._j>:Uo\u00040jmQ\"B4i\u0004\b/\\4RP\u001c/\u00066;\t\u00111\u0006\ro\u001d\u0011k\u0004d6\u0010\u000fk?0\"\u0010UiVi/\u000eUR";
        objectArray[100] = "\u000b'q@6\u0000]}zO\\\u0007\fxh\u001d\u001b\u0017erj\u0017,\u0015_!qA&y\u000b'q@6\u0000]}zO\\";
        objectArray[101] = "2\u00122\u0007)P6C(\u0010IK W\"\u0011/\\\u0001L=\u0011\fA9I9\u0007II3P9\u000e'Q4\u0011f|";
        objectArray[102] = "q dhd+m=l4\u0018+e+\u0005l$}6-i4j?mG97`-mwhox:\t";
        objectArray[103] = "d_G1*::[C#\u0013UKd!\r\u0013eq\u001f\fy#;u\u001b\u001e";
        objectArray[104] = "-\u0010M\rdNs\u0014I\u001f]\u0011/\u0016-3\u0017~}\b\r\u000e0\u001d.\u0013\u0013@]";
        objectArray[105] = "\u0007)-svT\u0006lna\t\u048dc(er0\u0001\nqhl0:\u0007)-svT\u0006lna\t";
        objectArray[106] = "P\u0004<p\t_]K7gu\u02adlI(fL\u000b\u0005\u0010%xL0P\u0004<p\t_]K7gu";
        objectArray[107] = "Yy}\u0001rY\r(r>\u059e0\u0003s~Ti\\\u001b,d\\";
        objectArray[108] = "gO1\u0011\u0003z2\u0006$\u0017e{k\r2\u0010\fg^\u0016%\u0012\u001e\u0003l\b)\u0001\t9?\u0013\u007f\u000be";
        objectArray[109] = "\u000bw.}5x\tg!-T|Xk  8N\t*x}T&Wm2*7uLs|G";
        objectArray[110] = "<*Tbws#;S3\u000fs=;Iuwf=?Ie~\u000f((\u0015\u007f6?v,\u0011m\u000f0%(]clc>6\u0013\u000e`u}#\u0016>>qy1/";
        objectArray[111] = "VryWp\u001cW{<@\u0014\u0019\r\n8K,\u0018\u0016w?[zE";
        objectArray[112] = "/5gF \u0013{dhy\u0110z(+|\u0012?\u0015%dw\u0005CFd?s\u0005,K+4dy";
        Object[] objectArray2 = objectArray;
        objectArray[113] = "xP p|kyIk}\u0006};M8(}\u0010~\fnsl|&B,(\u0006,%H>(6}}P)L";
    }

    private static Class calcClass_325(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemUtilsUtil.calcInt_381(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemUtilsUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_975(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_976(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_977(long l, long l2) {
        int n = ItemUtilsUtil.calcInt_381(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemUtilsUtil.calcClass_325(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemUtilsUtil.calcClass_325(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemUtilsUtil.calcField_975(clazz3, string2, clazz2)) != null) {
                    ItemUtilsUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemUtilsUtil.calcField_976(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemUtilsUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemUtilsUtil.calcClass_325(418088740917693L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_975(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_976(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_977(long l, long l2) {
        int n = ItemUtilsUtil.calcInt_381(l, l2);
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
                clazz3 = ItemUtilsUtil.calcClass_325(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemUtilsUtil.calcClass_325(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemUtilsUtil.calcMethod_975(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemUtilsUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemUtilsUtil.calcClass_325(418088740917693L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemUtilsUtil.calcMethod_976(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemUtilsUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemUtilsUtil.calcClass_325(418088740917693L, 0L);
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

    private static MethodHandle calcMethodHandle_325(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'g' || c == '\u00ca' || c == '\u00e6' || c == '\u00f2') {
                field = ItemUtilsUtil.calcField_977(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'g' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ca' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemUtilsUtil.calcMethod_977(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_406(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemUtilsUtil.calcMethodHandle_325(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_433(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemUtilsUtil.class, "calcObject_405", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemUtilsUtil.class, "calcInt_380", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ItemUtilsUtil.class, "calcObject_406", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

