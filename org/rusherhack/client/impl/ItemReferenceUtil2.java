/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.graphic.TextureGraphic;
import org.rusherhack.client.impl.NullSetting;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ItemReferenceUtil2
extends ToggleableModule {
    private final NumberSetting<Float> numberSetting;
    private final NumberSetting<Float> numberSetting_1;
    private final NumberSetting<Integer> numberSetting_2;
    private int intValue;
    private final NullSetting nullSetting;
    private final BooleanSetting booleanSetting;
    private static final File CONST_3553;
    private TextureGraphic textureGraphic;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ItemReferenceUtil2() {
        long l = longValue ^ 0x61DB823B6358L;
        ItemReferenceUtil2 itemReferenceUtil2 = this;
        long cfr_ignored_0 = 0x4204483456286F00L ^ l;
        long cfr_ignored_1 = 0x4503E441DD1634BL ^ l;
        super("Hitmarkers", "Hitmarkers from Call of Duty", ModuleCategory.RENDER);
        ItemReferenceUtil2 itemReferenceUtil22 = this;
        long cfr_ignored_2 = 0x9D1E27BA4DF798DL ^ l;
        long cfr_ignored_3 = 0x108B5D06B1C1F388L ^ l;
        long cfr_ignored_4 = 0x696F06DDF3D4596L ^ l;
        this.numberSetting_2 = new NumberSetting<Integer>("Time", 15, 3 >> 1, 20);
        ItemReferenceUtil2 itemReferenceUtil23 = this;
        long cfr_ignored_5 = 0x14D7FDAC2E076756L ^ l;
        itemReferenceUtil22.numberSetting_1 = new NumberSetting<Float>("Scale", Float.valueOf(1.0f), Float.valueOf(0.5f), Float.valueOf(5.0f));
        ItemReferenceUtil2 itemReferenceUtil24 = this;
        long cfr_ignored_6 = 0xE24F29B3FF6C8AL ^ l;
        this.booleanSetting = new BooleanSetting("Sound", (4 ^ 5) != 0);
        ItemReferenceUtil2 itemReferenceUtil25 = this;
        long cfr_ignored_7 = 0x41C3299E4C99A03CL ^ l;
        this.numberSetting = new NumberSetting<Float>("Volume", Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(1.0f));
        ItemReferenceUtil2 itemReferenceUtil26 = this;
        itemReferenceUtil2.nullSetting = new NullSetting().calcNullSetting_1(3 >> 2, (3 & 5) != 0);
        Object var4_2 = null;
        ItemReferenceUtil2 itemReferenceUtil27 = itemReferenceUtil2;
        itemReferenceUtil27.textureGraphic = var4_2;
        ItemReferenceUtil2 itemReferenceUtil28 = itemReferenceUtil2;
        Setting[] settingArray = new Setting[4 ^ 5];
        ItemReferenceUtil2 itemReferenceUtil29 = this;
        settingArray[3 >> 2] = itemReferenceUtil29.numberSetting;
        itemReferenceUtil28.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[3];
        ItemReferenceUtil2 itemReferenceUtil210 = this;
        settingArray2[3 ^ 3] = itemReferenceUtil210.numberSetting_2;
        ItemReferenceUtil2 itemReferenceUtil211 = this;
        settingArray2[2 ^ 3] = itemReferenceUtil211.numberSetting_1;
        ItemReferenceUtil2 itemReferenceUtil212 = this;
        settingArray2[2] = itemReferenceUtil212.nullSetting;
        this.registerSettings(settingArray2);
        try {
            long cfr_ignored_8 = 0x282E9E1D792361F5L ^ l;
            long cfr_ignored_9 = 0x63CDA15FB6B29205L ^ l;
            long cfr_ignored_10 = 0x1916D6E2D0D4562EL ^ l;
            TextureGraphic textureGraphic = new TextureGraphic("rusherhack/graphics/misc/hitmarker.png", 32, 32);
            ItemReferenceUtil2 itemReferenceUtil213 = this;
            itemReferenceUtil213.textureGraphic = textureGraphic;
            return;
        }
        catch (Throwable throwable) {
            long cfr_ignored_11 = 0x775ED1C49F0A2A80L ^ l;
            this.getLogger().error("Failed to load hitmarker graphic");
            return;
        }
    }

    @Override
    public void onEnable() {
        long l = longValue ^ 0x20C12E8D0017L;
        int n = 5 >> 3;
        ItemReferenceUtil2 itemReferenceUtil2 = this;
        itemReferenceUtil2.intValue = n;
    }

    @Subscribe(priority=-420)
    private void setEventRender2D(EventRender2D object) {
        int n;
        block4: {
            block5: {
                block3: {
                    Object object2;
                    String string;
                    block2: {
                        long l = longValue ^ 0x151C4122D34CL;
                        string = Search.getString();
                        ItemReferenceUtil2 itemReferenceUtil2 = object3;
                        Object object3 = object;
                        object2 = object = itemReferenceUtil2;
                        if (string == null) break block2;
                        Object object4 = object2;
                        if (((ItemReferenceUtil2)object4).textureGraphic == null) break block3;
                        object2 = object;
                    }
                    Object object5 = object2;
                    n = ((ItemReferenceUtil2)object5).intValue;
                    if (string == null) break block4;
                    if (n > 0) break block5;
                }
                return;
            }
            Object object6 = object;
            int n2 = ((ItemReferenceUtil2)object6).intValue - (4 ^ 5);
            Object object7 = object6;
            ((ItemReferenceUtil2)object7).intValue = n2;
            Object object8 = object3;
            ((EventRender2D)object3).getMatrixStack().pushMatrix();
            RusherHackAPI.getRenderer2D().begin(((EventRender2D)object8).getGraphics());
            Object object9 = object;
            Object object10 = object;
            ((EventRender2D)object8).getMatrixStack().scale(((Float)((ItemReferenceUtil2)object9).numberSetting_1.getValue()).floatValue(), ((Float)((ItemReferenceUtil2)object10).numberSetting_1.getValue()).floatValue());
            n = ((EventRender2D)object3).getGraphics().method_51421();
        }
        Object object11 = object;
        Object object12 = object;
        double d = (double)(((float)n / 2.0f - 8.0f * ((Float)((ItemReferenceUtil2)object11).numberSetting_1.getValue()).floatValue()) * (1.0f / ((Float)((ItemReferenceUtil2)object12).numberSetting_1.getValue()).floatValue())) - 0.5;
        Object object13 = object;
        Object object14 = object;
        double d2 = (double)(((float)((EventRender2D)object3).getGraphics().method_51443() / 2.0f - 8.0f * ((Float)((ItemReferenceUtil2)object13).numberSetting_1.getValue()).floatValue()) * (1.0f / ((Float)((ItemReferenceUtil2)object14).numberSetting_1.getValue()).floatValue())) - 0.5;
        Object object15 = object;
        RusherHackAPI.getRenderer2D().drawGraphicRectangle(((ItemReferenceUtil2)object15).textureGraphic, d, d2, 16.0, 16.0);
        RusherHackAPI.getRenderer2D().end();
        ((EventRender2D)object3).getMatrixStack().popMatrix();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ItemReferenceUtil2.longValue = VectorUtil.calcUtil3_2(-1814389539304803666L, 3998153050439306776L, MethodHandles.lookup().lookupClass()).calcLong_10(212697530247452L);
                        var20 = ItemReferenceUtil2.longValue ^ 41289985403345L;
                        ItemReferenceUtil2.listOfObject = new Object[79];
                        ItemReferenceUtil2.listOfString_2 = new String[79];
                        ItemReferenceUtil2.doVoid_965();
                        ItemReferenceUtil2.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[9];
                        var16_4 = 0;
                        var15_5 = "\u001d\u0096\u0091a\u009b{\u00cew-Y\u00c3\u00a5[N\n\u00b9\u00a1o\u00c3hF\u0002f\u007f\u00f31\u00e9:\u00aati\n\u00e8_\u00e7k\u00f5\b\u00e6\u008b\u0095F\u00f7\u0015d\u00f6)\u008dZ\u00ff\u00b5\u00a1\u00bb.\u00a5\u00a2U\u00a4\u001d\u00aa\u00fcJ\u00c2\u009cH\u00ca\u00a1\u0097e\\\u00c4\u00f7f\u00a8M\\\u00d1\u00bf\u00bc\u0015t\u00db\u00c1\u008f[\u001a\u00fd$\u0013\u00f5\u00b1\u00c4\u00f8\u00fc\u00a5\u00c6\u00caM\u00f0/\u00b7D\u00f7r\u00b7\u00a6v\u001fQ\u00ad!o\u00b7\u00ab\u001as\u00b1\u00bb\u0092\u0093\u0096\u00e5\u00a6\u009a\u0002i2\u00c8\n\u00cds>cU\u0087OJ\u0018}[p\u0013\u00b2\u00b1h\b=\u0092\u00e8\u00a9\u0011\u001du\u00c5\u00f3\u00a6\u00b9\u00d8\u008e\u0082\u00c1\u00ac\u0010\u009b\u00ffk\u00bb\u00b1\u00bcG\u001a\u00b1\u008d\u0099BQ\u0089\u00e0\u00e10\u00d8p\u00cd~\u00d8\u0082\u00ea\u00dd)!\u00f2\u00e9\u0017\\ed\u0012\u0005\u00ad\u009c\u0005\u0083\to\u00a9v\u00ed=\u001a\u00feo\u00f3\u00e1\u00da\u00fa\u001a\u001e\u007fJ\u00f3#F\u00f6\u00e5\u00a2\u00fa\u0011\r \t\u0095wr?S\u0085\u0002\u00a7\u00b9\u00a2LX\u00f2\u0001\u00fc\u009c\u0016\\\u008c\u00e4\u00f5g\u008a\f\u008d \u00fd\u0080-\u008c\u00c9\u0010;N^\u00e5\u00e0<nZ(\u009aX\u0093!\u0080\u009aD";
                        var17_6 = "\u001d\u0096\u0091a\u009b{\u00cew-Y\u00c3\u00a5[N\n\u00b9\u00a1o\u00c3hF\u0002f\u007f\u00f31\u00e9:\u00aati\n\u00e8_\u00e7k\u00f5\b\u00e6\u008b\u0095F\u00f7\u0015d\u00f6)\u008dZ\u00ff\u00b5\u00a1\u00bb.\u00a5\u00a2U\u00a4\u001d\u00aa\u00fcJ\u00c2\u009cH\u00ca\u00a1\u0097e\\\u00c4\u00f7f\u00a8M\\\u00d1\u00bf\u00bc\u0015t\u00db\u00c1\u008f[\u001a\u00fd$\u0013\u00f5\u00b1\u00c4\u00f8\u00fc\u00a5\u00c6\u00caM\u00f0/\u00b7D\u00f7r\u00b7\u00a6v\u001fQ\u00ad!o\u00b7\u00ab\u001as\u00b1\u00bb\u0092\u0093\u0096\u00e5\u00a6\u009a\u0002i2\u00c8\n\u00cds>cU\u0087OJ\u0018}[p\u0013\u00b2\u00b1h\b=\u0092\u00e8\u00a9\u0011\u001du\u00c5\u00f3\u00a6\u00b9\u00d8\u008e\u0082\u00c1\u00ac\u0010\u009b\u00ffk\u00bb\u00b1\u00bcG\u001a\u00b1\u008d\u0099BQ\u0089\u00e0\u00e10\u00d8p\u00cd~\u00d8\u0082\u00ea\u00dd)!\u00f2\u00e9\u0017\\ed\u0012\u0005\u00ad\u009c\u0005\u0083\to\u00a9v\u00ed=\u001a\u00feo\u00f3\u00e1\u00da\u00fa\u001a\u001e\u007fJ\u00f3#F\u00f6\u00e5\u00a2\u00fa\u0011\r \t\u0095wr?S\u0085\u0002\u00a7\u00b9\u00a2LX\u00f2\u0001\u00fc\u009c\u0016\\\u008c\u00e4\u00f5g\u008a\f\u008d \u00fd\u0080-\u008c\u00c9\u0010;N^\u00e5\u00e0<nZ(\u009aX\u0093!\u0080\u009aD".length();
                        var14_7 = 64;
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
                            var18_3[var16_4++] = ItemReferenceUtil2.calcString_970(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0017\u00dcz`\u008d\u00fd\u009e\u00c8Z\u00c6\u0092\u00ec>\u00d4\u009c\u00c9\u0010Y\u00bam\u00f9\u00e8,\u001d9\u00e8\u0013\u00b9\u0087V\u00f28\u00b2";
                            var17_6 = "\u0017\u00dcz`\u008d\u00fd\u009e\u00c8Z\u00c6\u0092\u00ec>\u00d4\u009c\u00c9\u0010Y\u00bam\u00f9\u00e8,\u001d9\u00e8\u0013\u00b9\u0087V\u00f28\u00b2".length();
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
                            var18_3[var16_4++] = ItemReferenceUtil2.calcString_970(var19_9).intern();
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
                ItemReferenceUtil2.listOfString = var18_3;
                ItemReferenceUtil2.listOfString_1 = new String[9];
                ItemReferenceUtil2.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "Zot\u0015,\u0081$\u00cb\\z\u00ac\u0007\u009f\u00a1}*";
                var5_15 = "Zot\u0015,\u0081$\u00cb\\z\u00ac\u0007\u009f\u00a1}*".length();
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
                    var4_14 = "\u0088\u001d\u00bc\u00ccO\u008ea;\u00aa\u00a7\u00aa\u00fa\u00b3\u0092\u001d\u00d3";
                    var5_15 = "\u0088\u001d\u00bc\u00ccO\u008ea;\u00aa\u00a7\u00aa\u00fa\u00b3\u0092\u001d\u00d3".length();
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
        ItemReferenceUtil2.listOfLong = var6_12;
        ItemReferenceUtil2.listOfInteger = new Integer[4];
        3173193290534991483L ^ var20;
        ItemReferenceUtil2.CONST_3553 = new File(RusherHackAPI.getConfigPath().toFile(), "Hitmarkers");
        ItemReferenceUtil2.listOfString_2[1] = "java/lang/Integer";
        ItemReferenceUtil2.listOfString_2[4] = "java/lang/Float";
        ItemReferenceUtil2.listOfString_2[7] = "java/lang/Boolean";
        ItemReferenceUtil2.listOfString_2[10] = "java/lang/Void";
        ItemReferenceUtil2.listOfString_2[37] = "java/lang/Double";
    }

    @Subscribe
    public void setEventInteract(EventInteract object) {
        block4: {
            boolean bl;
            block5: {
                long l = longValue ^ 0x64FD146FC977L;
                String string = Search.getString();
                ItemReferenceUtil2 itemReferenceUtil2 = object2;
                Object object2 = object;
                object = itemReferenceUtil2;
                if (((EventInteract)object2).getAction() != EventInteract$Action.ATTACK) break block4;
                Object object3 = object;
                Object object4 = object2;
                Entity class_12972 = ((EventInteract)object4).getTargetEntity();
                NullSetting nullSetting = ((ItemReferenceUtil2)object3).nullSetting;
                bl = nullSetting.calcBool_43(class_12972);
                if (string == null) break block5;
                if (!bl) break block4;
                Object object5 = object;
                bl = (Boolean)((ItemReferenceUtil2)object5).booleanSetting.getValue();
            }
            if (bl) {
                // empty if block
            }
            Object object6 = object;
            int n = (Integer)((ItemReferenceUtil2)object6).numberSetting_2.getValue();
            Object object7 = object6;
            ((ItemReferenceUtil2)object7).intValue = n;
        }
    }

    private static IdentifierException calcclass_151_459(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_970(byte[] byArray) {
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

    private static String calcString_971(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x133C;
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
            ItemReferenceUtil2.listOfString_1[n2] = ItemReferenceUtil2.calcString_970(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1205(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ItemReferenceUtil2.calcString_971(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1373(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1198(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x9F8;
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
            ItemReferenceUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1199(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ItemReferenceUtil2.calcInt_1198(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1374(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1200(long l, long l2) {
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
            case 1 -> 6;
            case 2 -> 9;
            case 3 -> 39;
            case 4 -> 48;
            case 5 -> 21;
            case 6 -> 14;
            case 7 -> 53;
            case 8 -> 3;
            case 9 -> 11;
            case 10 -> 8;
            case 11 -> 52;
            case 12 -> 2;
            case 13 -> 56;
            case 14 -> 5;
            case 15 -> 30;
            case 16 -> 33;
            case 17 -> 59;
            case 18 -> 22;
            case 19 -> 27;
            case 20 -> 60;
            case 21 -> 37;
            case 22 -> 57;
            case 23 -> 15;
            case 24 -> 24;
            case 25 -> 45;
            case 26 -> 25;
            case 27 -> 29;
            case 28 -> 31;
            case 29 -> 50;
            case 30 -> 10;
            case 31 -> 36;
            case 32 -> 13;
            case 33 -> 54;
            case 34 -> 62;
            case 35 -> 17;
            case 36 -> 51;
            case 37 -> 35;
            case 38 -> 41;
            case 39 -> 1;
            case 40 -> 4;
            case 41 -> 34;
            case 42 -> 32;
            case 43 -> 38;
            case 44 -> 18;
            case 45 -> 28;
            case 46 -> 46;
            case 47 -> 40;
            case 48 -> 44;
            case 49 -> 58;
            case 50 -> 55;
            case 51 -> 26;
            case 52 -> 0;
            case 53 -> 12;
            case 54 -> 19;
            case 55 -> 7;
            case 56 -> 47;
            case 57 -> 20;
            case 58 -> 49;
            case 59 -> 16;
            case 60 -> 43;
            case 61 -> 61;
            case 62 -> 42;
            default -> 63;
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
        ItemReferenceUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_965() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "#R^Jl\u001c?H\\\u0016v\b/K\u0017\u0007r\u0000)NMJw\u0004<L\u0017\u04a5";
        objectArray[1] = Integer.TYPE;
        ItemReferenceUtil2.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "p\u0013+2D\u0014l\t)n^\u0000|\nb\u007fZ\bz\u000f82W\u0011vO*yW\u0015j\u0013)2[\u000e{\u0014 y\u0018,p\u00059pS\"~\u0015){Y\u0013f";
        objectArray[3] = "`duGT\u0000kkd\b<\u0000edw";
        objectArray[4] = Float.TYPE;
        ItemReferenceUtil2.listOfString_2[4] = "java/lang/Float";
        objectArray[5] = "\u0010T\u000e`*\u0011\fN\f<0\u0005\u001cMG-7\u0016\u001a\b\u001a+,\u0010\u0016H\u000e`\u0016\u0011\u0012D\f<\u000b\u0001\u000bR\u0000 ?";
        objectArray[6] = "\u001d0;\u000fv#\u0001*9Sl7\u0011)rBh?\u0017,(\u000fm;\u0002.r\u0226";
        objectArray[7] = Boolean.TYPE;
        ItemReferenceUtil2.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = "uQ\u0000\u0007-tiK\u0002[7`yHIJ0s\u007f\r\u0014L+usM\u0000\u0007\fdnW\u000eG8";
        objectArray[9] = "@,\u0006S\u001e^i\u0015\u001aI\u001c\u0002s\u0001\nJW\u0013t\u0012\f\u000f\n\u0015o\u0014\u0000O\u001e^H\u0005\u001dU\u0010\u001e|[";
        objectArray[10] = Void.TYPE;
        ItemReferenceUtil2.listOfString_2[10] = "java/lang/Void";
        objectArray[11] = "\u0017$hG}b\u001c+y\b\u001a`\t yC!";
        objectArray[12] = "\u001dx;\np\u000b\u0001b9Vj\u001f\u0011arGm\f\u0017$0Ke\u0019\u001bd;\nK2\u001dm";
        objectArray[13] = "\u0015Du\u0011\u000b\u0018\u001eKd^v\u0000\rLm\u0017";
        objectArray[14] = "\t2Kw_9\u0002=Z83:\f?Xw\u001f";
        objectArray[15] = "a\u001f#6^/}\u0005!jD;m\u0006j{@3k\u000306M*gC6}B>k\u001fj\u007f^;~\u0005-{\u0002\u000ek\u00150m^?I\u001f%hD3m";
        objectArray[16] = "4\\\rU\u0018%(F\u000f\t\u000218ED\u0018\u00069>@\u001eU\u000b 2\u0000\u001f\u000f\u0003<(\u0000\u0005\u0019\u000058Z\u0019U:<:W\u000f\t'5(]\u000b\u001c\u000f";
        objectArray[17] = "jC>&\u0018&vY<z\u00022fZwk\u0006:`_-&\u000b#l\u001f?m\u000b'pC<&\u0007<aD5mD\u001ejU,d\u000f";
        objectArray[18] = "~\u0014ot>1b\u000em($%r\r&9#6tHd5+#x\bot\u0005\b~\u0001o?>";
        objectArray[19] = "H\u0007\u00152\u000f\u000fT\u001d\u0017n\u0015\u001bD\u001e\\\u007f\u0012\bB[\u0001y\t\u000eN\u001b\u00152?\u0015H\u0019\u0017}\u0013)B\u0001\u0006u\u0013\u001d";
        objectArray[20] = "\u007f%}\u000eVkV\u001ca\u0014T7L\bq\u0017\u001f&K\u001bwRB P\u001d{\u0012Vkw\ff\bX+CR";
        objectArray[21] = "29v\u0013(T.#tO2@> ?^6H8%e\u0013;Q4ewX;U(9t\u00139N0&pS>\u000f<9v\u0013\u0013U8&CX<D/.\u007f^?";
        objectArray[22] = "a_\u0014\u0015v{}E\u0016IlomF]XhgkC\u0007\u0015e~g\u0003\u0016Ma`z^]KhowH\u0001\u0015AxkC\u0007rjzk_\u0012Xp*ON\u0007Rk`";
        objectArray[23] = "F\u0018{\u0004\u0011ZZ\u0002yX\u000bNJ\u00012I\u000fFL\u0004h\u0004\u0002_@Dy\\\u0006A]\u00192Z\u000fNP\u000fn\u0004&YL\u0004hc\r[L\u0018}I\u0017";
        objectArray[24] = "\u001bi!(&m\u001bi6t*b\u0001\"6j*w\u0006Sd4r3";
        objectArray[25] = "\u00052\u0007A\\?\u00052\u0010\u001dP0\u001fy\u0010\u0003P%\u0018\bBZ\u0000";
        objectArray[26] = "!S_4U<*\\N{42!WJ!";
        objectArray[27] = "tb\\\\TFhx^\u0000NRx{\u0015\u0011JZ~~O\\O^k|\u0015\u0302";
        objectArray[28] = ")S;w\u001c_5I9+\u0006K%Jr:\u0002C#O(w\u000fZ/\u000f\u000e,\u001dB#S\u00148\rA\u0007q\u0015";
        objectArray[29] = "q;\u0018Jf&r5@M!$~t>J< ";
        objectArray[30] = "\u0014:#\t\t|\u0011u\u0013\u0001Kp";
        objectArray[31] = "\u0014.TNiK\u00160\u001d-bP\t5KS{\u0016\u001d\u000fG\u0001`O";
        objectArray[32] = "E\u001f@7\n\u007fE\u001fWk\u0006p_TWu\u0006eX%\u0007*U";
        objectArray[33] = "m-\u0018\u000f!zq7\u001aS;na4QB?fg1\u000b\u000f2\u007fkq\rD=kg-Qh\u0001jl;\u001aS6}0\u001b";
        objectArray[34] = "%\u0014$Bc\u000b'\nm!h\u00108\u000f;_qV,";
        objectArray[35] = "cd-I{=\u007f~/\u0015a)o}d\u0004e!ix>Ih8e8/\u0011l&xed\u0015l&hs8IL>ix>5l&hs8UM";
        objectArray[36] = "LqD,\fGPkFp\u0016S@h\ra\u0012[FmW,\u001fBJ-Qg\u0010VFq\re\fSSkJaP{dqBr\u0016[@";
        objectArray[37] = Double.TYPE;
        ItemReferenceUtil2.listOfString_2[37] = "java/lang/Double";
        objectArray[38] = "\u0014\u0007  8T\u0014J%\u0011\u01de4J\u0005%s5I\u001e\u0000/(";
        objectArray[39] = "\u001a\\irh0\u0018\bbe\u0002=\u0018KU~x=\u0018KDq~3\tF\tx}k\u001a\tgjo7\f7";
        objectArray[40] = "\fD')-8IP4rU+]R\fj?\u0019\\B+v3-J>:()<P_j|(-1\u0001op-)O\u000f<h0B";
        objectArray[41] = "y\u007f\u0019K\u000bGf-\u001a\u001b6\u000fzd.IJ\r|lkDU\u0005v![[\u0007\u0006&\u001c";
        objectArray[42] = ";`s)@\u0002{%=(#\u0016mz~=d\u0006\u0004ei;I\u0016myc;#Wznz3I\u0017? {P";
        objectArray[43] = "L\u007f+QV+L2.`\u01efK\u0015m,\u001aMsHg;\u001a";
        objectArray[44] = "\u001eM2\u001dsl\u001e\u00007,x\f\u001bNaI\u007f1\u0006X>\u0010\u0011l\u0004\u000e;B,q\u0012Qb,";
        objectArray[45] = "O1~RxW\n%m\t\u0000B\u001f7P\u0005dP\u001fKoUe\u0014\nr2\nlUr";
        objectArray[46] = "ui|Vz-u$yg\u00feMywz\u0007i7oxzW";
        objectArray[47] = "(\u0002K9F\f%\u001bNhyL,6Hg\u00140(\b\u0017lENq\u001a\u0012jy";
        objectArray[48] = ",\n\u0004wpY5Z\nz@B'\u0004\u0017r@Mz\u0000\u0011t8J%\u0007F\u0014\u007f\u0010-\u0013\u001djqC5\u000ev";
        objectArray[49] = "j}n\u0013^limbUb)\u00006xPXkf~n\u000f^\u00051`$Q\fcyv{Wb";
        objectArray[50] = "mk\u0006\r?\u000emfGQX\nk}}S7\nk{9_$\u001c?1\u0002K6Te\u0001";
        objectArray[51] = "M\u0005x\u0011?3\u0010\u000fo\u0011Feq\u0004lR)5\u001f\u0016~\u000e?\u000bM\u0019+\u00154nARq\u0013F";
        objectArray[52] = "\u0010hy\t\u0014\u001bP-7\bw\u0010IjW\u0019\u0013\fB\u0016r\u001a\u001c\u001bQ\u007fn\u0010\u001cq";
        objectArray[53] = "\r5-A,k\rx(p\u050c\u000b\u0004w1\u0001\"6\u0017,<\u001d";
        objectArray[54] = "ky/%DD>!}/4\u0014e/ 0]\u0018\\!  Y~>:|#F\u001b2q&%4";
        objectArray[55] = "Ct<j\u000bzCy}6lkEqb(\u0010|REn/\u0010pNqxS\u0001.T`b2QzUq\u0003lTvPu}b\u0007nM\u001e";
        objectArray[56] = "D\u001b\u001aRc)]K\u0014_S5D\u0016h\u000ek?Z\u0011\u0016\u00008'Gz";
        objectArray[57] = "/a7\u0001\u001d8y\u007fw\u001cf\u0010[Y\u0005/<J/a7\u0001\u001d8y\u007fw\u001c";
        objectArray[58] = "+-\u0005\u0017yz#%\u0013N\u0010\f\u0019\u001d0>SE+-\u0005\u0017yz#%\u0013N";
        objectArray[59] = "&TU\u0018.Hb\u000fE\u0002HUuSA\f\u000fE\u001c\f\u0000\u0003qAp\\\u0001\u00015+&TU\u0018.Hb\u000fE\u0002H";
        objectArray[60] = "MZh\u000e0\t\u0010P\u007f\u000eI\u043dq\bqL7C\u0014\u0004:\u001611MF;\n;TA\ra\fI\r\u001f_y\rqP\u0015Hyt";
        objectArray[61] = "yl\u001db)U2/DtG\\3nEjG\u0000./\u0018~!H8p\u001e\u0010x\t.lInvZ6q\"";
        objectArray[62] = "geqz\u0015Ac:n/z\u0014hzTy\u001c\u0015diGw\u0006\u001b\u0005ee|@D9h|y\u0011{";
        objectArray[63] = "\u0000\u0015*\u00167PUMx\u001cG\u0014\u0000@<\u0003\u0000\u0004i\u00183V9\u0018\f\u0014x\f?j\u0000\u0015*\u00167PUMx\u001cG";
        objectArray[64] = "t\u0003\u001d\u001civvW\u0016\u000b\u0003{v\u00144\u0012\u007fu|\u000e}\u0017ohy\u0001B\u001fg~ h";
        objectArray[65] = "7\u001e\u000e>\u001b\u00040A\ti{\u0019?R\u0005>\u0017+o\u0017Ye@|)D\u000e3\u0005\u00155N\u000eY";
        objectArray[66] = "k\\6iHF3Rb`y\u0536\t\u0006l?C\u0017oNz`Ey";
        objectArray[67] = "72UP},3mJ\u0005\u0012y8-aYtz8+VN(ZU7ZFq&$.\nH|\u0016";
        objectArray[68] = "P\u001adL%jOHg\u001c\u0018!_\u0010rJ\u0018a\b\u001b/Mt1\t\u0019k'#fV@|KsgT\u0004\u0016Ah;W\u0010)]s:\by";
        objectArray[69] = "[<jmh;\u000f&l~Ut6jf;o6P\"pdiX\u0007<::;>O*e<U";
        objectArray[70] = "\u000bp3Y\u000f\u000f\u0002>9\u0007q\u0005\u0001r\u0017T\r\u0010\r~\tA\u0018\u0001\u000f\u000e6^\u0003\u0001Q>)\f\u0000Ql";
        objectArray[71] = "\u0019G|rI|\u0006\u0015\u007f\"t4\u0000_n\\\u001d0\u0007E~\u0019\u0010/\u000fO3)\u000f}\f\u001f\u000e";
        objectArray[72] = "\u0012U4)&\rV\u000e$3@\u0000LQ4,\u001e\u0007LK0P{RJ\u000f7<+SHK]";
        objectArray[73] = "R\u001ce1?fKLk<\u000f{N\u0014h\u001du~L\u001dv9Uz_\u0001~4`sY}oimhF\u001ah>}k4\u0004+7f)U\u0018zb?\u0017MAr;1vQ\u0010'b\u000fn\b\u0018~lnrYM'Rv+Q\u0014)3jz\u0004M\u0017m7pL\u0016icdhQ}";
        objectArray[74] = "aVj\u001f\u001ayh\u0018`AdskTD\u0001\rdfI`\u0000dy6Cl\u001b\u001c~iD;{";
        objectArray[75] = "BZi{W3E\u0005n,7.J\u0016b{[\u001c\u001aS>&\u000eK\\\u0000ivI\"@\ni\u001c";
        objectArray[76] = "%?\u000b;dp%r\u000e\n\u0537\u0010;)\f`xy'#\f";
        objectArray[77] = "sP^_iBs\u001d[n\u048f\"-R[\fd_yWQW";
        Object[] objectArray2 = objectArray;
        objectArray[78] = "\u0006fu\u0016%f\u0006+p'\u041f\u0006XdpE({\faz\u001e";
    }

    private static Class calcClass_865(long l, long l2) {
        Class<?> clazz = null;
        int n = ItemReferenceUtil2.calcInt_1200(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ItemReferenceUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2595(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2596(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2597(long l, long l2) {
        int n = ItemReferenceUtil2.calcInt_1200(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ItemReferenceUtil2.calcClass_865(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ItemReferenceUtil2.calcClass_865(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ItemReferenceUtil2.calcField_2595(clazz3, string2, clazz2)) != null) {
                    ItemReferenceUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ItemReferenceUtil2.calcField_2596(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ItemReferenceUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ItemReferenceUtil2.calcClass_865(1832628031882333L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2595(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2596(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2597(long l, long l2) {
        int n = ItemReferenceUtil2.calcInt_1200(l, l2);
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
                clazz3 = ItemReferenceUtil2.calcClass_865(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ItemReferenceUtil2.calcClass_865(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ItemReferenceUtil2.calcMethod_2595(clazz, string, clazz2, n2, classArray2)) != null) {
                        ItemReferenceUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ItemReferenceUtil2.calcClass_865(1832628031882333L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ItemReferenceUtil2.calcMethod_2596(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ItemReferenceUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ItemReferenceUtil2.calcClass_865(1832628031882333L, 0L);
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

    private static MethodHandle calcMethodHandle_865(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == '\u00ee' || c == 'i' || c == '\u00c3') {
                field = ItemReferenceUtil2.calcField_2597(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ItemReferenceUtil2.calcMethod_2597(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1206(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ItemReferenceUtil2.calcMethodHandle_865(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1375(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ItemReferenceUtil2.class, "calcObject_1205", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ItemReferenceUtil2.class, "calcInt_1199", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ItemReferenceUtil2.class, "calcObject_1206", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

