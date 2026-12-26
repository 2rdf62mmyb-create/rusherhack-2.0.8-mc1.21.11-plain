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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.GuiGraphics;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.ScreenUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil21
extends ScreenUtil {
    public static IGraphic iGraphic;
    public static IGraphic iGraphic_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        CipherUtil21.longValue = VectorUtil.calcUtil3_2(-2639786874432115005L, -8178354746086365634L, MethodHandles.lookup().lookupClass()).calcLong_10(131037799122782L);
                        var20 = CipherUtil21.longValue ^ 20549052872288L;
                        CipherUtil21.listOfObject = new Object[69];
                        CipherUtil21.listOfString_2 = new String[69];
                        CipherUtil21.doVoid_751();
                        CipherUtil21.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[4];
                        var16_4 = 0;
                        var15_5 = "\u00a3\u00c5)\u00feR`\r\r\u009b\u0094\u000e\u00cb\u009b\u000e\u00daei\u00ad]\u00c0Z\u0012VY\u00eb\u00feH^*\u00c0\u000e\u00bb\u0006\u00c5\u0087\u0016\u00ff!\u00d3\u0011\u0094c\u00d5\u009d\t;\u00d2\u000fj\u009d\u00ee\u00af\u00aa\u00f1DbHK\u00c1A\r\u00ecc)<Qk\u00a3Dz2\u0095\u00a1\u00a5\u00d7g\u00f5}\u00aa\u00ff\u00c5\u00fc\u00deB\u00baEO\u0002\u00cfCK\u00c0fDv\u009b!\u0080kn\u00b9b\u00eet^\u00eb\u00db\u0087\u00f7p:\u009b\u00f3\u00a5\fZ@m\u0096\u001e\u008fq\u00c3\u00b7\u00b3\u00dd\u00b5\u00e6\b";
                        var17_6 = "\u00a3\u00c5)\u00feR`\r\r\u009b\u0094\u000e\u00cb\u009b\u000e\u00daei\u00ad]\u00c0Z\u0012VY\u00eb\u00feH^*\u00c0\u000e\u00bb\u0006\u00c5\u0087\u0016\u00ff!\u00d3\u0011\u0094c\u00d5\u009d\t;\u00d2\u000fj\u009d\u00ee\u00af\u00aa\u00f1DbHK\u00c1A\r\u00ecc)<Qk\u00a3Dz2\u0095\u00a1\u00a5\u00d7g\u00f5}\u00aa\u00ff\u00c5\u00fc\u00deB\u00baEO\u0002\u00cfCK\u00c0fDv\u009b!\u0080kn\u00b9b\u00eet^\u00eb\u00db\u0087\u00f7p:\u009b\u00f3\u00a5\fZ@m\u0096\u001e\u008fq\u00c3\u00b7\u00b3\u00dd\u00b5\u00e6\b".length();
                        var14_7 = 56;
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
                            var18_3[var16_4++] = CipherUtil21.calcString_700(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0098\u00cd\u007f\u00e7\u00b6O\u00ad\u0013\u008d\u00ff5\u009b~\u00b9yv\u009c\u0097\u0005\u008df\u00fa\u00d8\u001an\u0092\u00a5\u00136\u00f5rW\u00ebD\u00a2\u0005q\u00c8tD\u0099*\u0001\u0097\u00d5\u00b9\u0089\u009cB\u00cd\u00a4[\u00bc(\u0005\u008b1@\u0093\tp]]E\u00104\u00d7\u009b\u00a2\u00e7\\\u001e\"\u0092\u00aa\u00a8y\u0013:v\u00a7";
                            var17_6 = "\u0098\u00cd\u007f\u00e7\u00b6O\u00ad\u0013\u008d\u00ff5\u009b~\u00b9yv\u009c\u0097\u0005\u008df\u00fa\u00d8\u001an\u0092\u00a5\u00136\u00f5rW\u00ebD\u00a2\u0005q\u00c8tD\u0099*\u0001\u0097\u00d5\u00b9\u0089\u009cB\u00cd\u00a4[\u00bc(\u0005\u008b1@\u0093\tp]]E\u00104\u00d7\u009b\u00a2\u00e7\\\u001e\"\u0092\u00aa\u00a8y\u0013:v\u00a7".length();
                            var14_7 = 64;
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
                            var18_3[var16_4++] = CipherUtil21.calcString_700(var19_9).intern();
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
                CipherUtil21.listOfString = var18_3;
                CipherUtil21.listOfString_1 = new String[4];
                CipherUtil21.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u0084\u00f5M\u00f8?=\"\u008eze'\u00e0j\u0001O\u00d8";
                var5_15 = "\u0084\u00f5M\u00f8?=\"\u008eze'\u00e0j\u0001O\u00d8".length();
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
                    var4_14 = "{\u00e8\u008f;\u00ae\u00b6\u00ce\u0096I\u00de\u00e8E~\u00e9$w";
                    var5_15 = "{\u00e8\u008f;\u00ae\u00b6\u00ce\u0096I\u00de\u00e8E~\u00e9$w".length();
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
        CipherUtil21.listOfLong = var6_12;
        CipherUtil21.listOfInteger = new Integer[4];
        CipherUtil21.iGraphic_1 = null;
        CipherUtil21.iGraphic = null;
        CipherUtil21.listOfString_2[5] = "java/lang/Double";
        CipherUtil21.listOfString_2[6] = "java/lang/Void";
        CipherUtil21.listOfString_2[8] = "java/lang/Integer";
        CipherUtil21.listOfString_2[9] = "java/lang/Float";
        CipherUtil21.listOfString_2[18] = "java/lang/Boolean";
        CipherUtil21.listOfString_2[21] = "java/lang/Character";
    }

    @Override
    public boolean method_25421() {
        return (2 & 5) != 0;
    }

    public void method_16014(double d, double d2) {
        long l = longValue ^ 0x79D01F70460AL;
        super.method_16014(d, d2);
        JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowHandler().mouseMoved(d, d2);
    }

    @Override
    public void method_25426() {
        super.method_25426();
    }

    @Override
    public void method_25419() {
        block2: {
            long l = longValue ^ 0x1C18CB63C077L;
            CipherUtil21 cipherUtil21 = this;
            int n = ScreenUtil.getInt_58();
            super.method_25419();
            int n2 = n;
            Object object = this = JsonConfigurationUtil.jsonConfigurationUtil.getLinkedHashSetManager().getVisibleWindows().iterator();
            while (object.hasNext()) {
                ((Window)this.next()).getRootView().unfocus();
                if (n2 != 0) {
                    object = this;
                    continue;
                }
                break block2;
            }
            cipherUtil21.method_25406(new MouseButtonEvent(0.0, 0.0, new MouseButtonInfo(3 >> 2, 5 >> 3)));
        }
    }

    @Override
    public boolean method_25402(MouseButtonEvent class_119092, boolean bl) {
        Iterator<Window> iterator;
        long l = longValue ^ 0xAA603D740DL;
        boolean bl2 = bl;
        CipherUtil21 cipherUtil21 = this;
        MouseButtonEvent class_119093 = class_119092;
        double d = class_119093.x();
        double d2 = class_119093.y();
        int n = class_119093.method_74245();
        boolean bl3 = super.method_25402(class_119092, bl2);
        if (!bl3) {
            WindowHandlerBase windowHandlerBase = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowHandler();
            windowHandlerBase.mouseClicked(d, d2, n);
            return bl3;
        }
        Iterator<Window> iterator2 = iterator = JsonConfigurationUtil.jsonConfigurationUtil.getLinkedHashSetManager().getVisibleWindows().iterator();
        while (iterator2.hasNext()) {
            iterator.next().setFocused((2 & 5) != 0);
            iterator2 = iterator;
        }
        return bl3;
    }

    public boolean method_25400(CharacterEvent class_119052) {
        long l = longValue ^ 0x76630E520C7BL;
        CipherUtil21 cipherUtil21 = this;
        CharacterEvent class_119053 = class_119052;
        int n = class_119053.codepoint();
        class_119053.modifiers();
        JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowHandler().charTyped((char)n);
        return super.method_25400(class_119052);
    }

    @Override
    public void method_25394(GuiGraphics object, int n, int n2, float f) {
        long l = longValue ^ 0x3BB603A23AF3L;
        CipherUtil21 cipherUtil21 = object2;
        Object object2 = object;
        object = cipherUtil21;
        super.method_25394((GuiGraphics)object2, n, n2, f);
        WindowHandlerBase windowHandlerBase = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowHandler();
        object2 = new RenderContext((GuiGraphics)object2, f);
        windowHandlerBase.render((RenderContext)object2, n, n2);
    }

    @Override
    public void method_25393() {
        long l = longValue ^ 0xF49A207E4DFL;
        JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowHandler().tick();
        super.method_25393();
    }

    public CipherUtil21() {
        long l = longValue ^ 0x72C4ED2AC4A2L;
        CipherUtil21 cipherUtil21 = this;
        long cfr_ignored_0 = 0x4613F41606295C96L ^ l;
        super("Windows");
        try {
            long cfr_ignored_1 = 0x1A32C38691B42374L ^ l;
            long cfr_ignored_2 = 0x2E6EB87B2D2FC8C9L ^ l;
            long cfr_ignored_3 = 0x4D0C9139CB83B283L ^ l;
            iGraphic_1 = new VectorGraphic("rusherhack/graphics/screens/windows.svg", 128, 128);
            cipherUtil21.setIGraphic(iGraphic_1);
            long cfr_ignored_4 = 0xC5F860B0DC49E4BL ^ l;
            long cfr_ignored_5 = 0x2D52E1D648F6DF45L ^ l;
            long cfr_ignored_6 = 0x418AA6D83CC09BD4L ^ l;
            iGraphic = new VectorGraphic("rusherhack/graphics/windows/default_icon.svg", 32, 32);
            return;
        }
        catch (Throwable throwable) {
            long cfr_ignored_7 = 0x2AD3C135ED08ED57L ^ l;
            Object[] objectArray = new Object[3 & 5];
            objectArray[5 >> 3] = throwable;
            JsonConfigurationUtil.CONST_4230.error("Failed to load window icons: ", objectArray);
            return;
        }
    }

    public boolean method_25401(double d, double d2, double d3, double d4) {
        long l = longValue ^ 0x3EB19232445CL;
        boolean bl = super.method_25401(d, d2, d3, d4);
        int n = ScreenUtil.getInt_58();
        boolean bl2 = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowHandler().mouseScrolled(d, d2, d4);
        if (n != 0) {
            if (bl2) {
                return (4 ^ 5) != 0;
            }
            bl2 = bl;
        }
        return bl2;
    }

    @Override
    public boolean method_25406(MouseButtonEvent class_119092) {
        long l = longValue ^ 0x2651A1EA159L;
        CipherUtil21 cipherUtil21 = this;
        MouseButtonEvent class_119093 = class_119092;
        double d = class_119093.x();
        double d2 = class_119093.y();
        int n = class_119093.method_74245();
        super.method_25406(class_119092);
        JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowHandler().mouseReleased(d, d2, n);
        return (3 & 5) != 0;
    }

    public boolean method_25404(KeyEvent class_119082) {
        long l = longValue ^ 0x6CB5B83A7BEFL;
        CipherUtil21 cipherUtil21 = this;
        KeyEvent class_119083 = class_119082;
        int n = class_119083.key();
        int n2 = class_119083.scancode();
        int n3 = class_119083.modifiers();
        int n4 = ScreenUtil.getInt_57();
        boolean bl = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowHandler().keyTyped(n, n2, n3);
        if (n4 == 0) {
            if (bl) {
                return (3 & 5) != 0;
            }
            bl = super.method_25404(class_119082);
        }
        return bl;
    }

    @Override
    public float getFloat_26() {
        long l = longValue ^ 0x23A1CA6E1A96L;
        return JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getWindowHandler().getScale();
    }

    @Override
    public boolean method_25403(MouseButtonEvent object, double d, double d2) {
        CipherUtil21 cipherUtil21 = cipherUtil212;
        CipherUtil21 cipherUtil212 = object;
        object = cipherUtil21;
        return super.method_25403((MouseButtonEvent)cipherUtil212, d, d2);
    }

    private static IdentifierException calcclass_151_355(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_700(byte[] byArray) {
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

    private static String calcString_701(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xFBD;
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
            CipherUtil21.listOfString_1[n2] = CipherUtil21.calcString_700(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_912(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil21.calcString_701(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1032(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_910(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2F27;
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
            CipherUtil21.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_911(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CipherUtil21.calcInt_910(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1033(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_912(long l, long l2) {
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
            case 0 -> 10;
            case 1 -> 54;
            case 2 -> 53;
            case 3 -> 8;
            case 4 -> 4;
            case 5 -> 37;
            case 6 -> 9;
            case 7 -> 57;
            case 8 -> 39;
            case 9 -> 28;
            case 10 -> 58;
            case 11 -> 46;
            case 12 -> 60;
            case 13 -> 18;
            case 14 -> 12;
            case 15 -> 26;
            case 16 -> 43;
            case 17 -> 27;
            case 18 -> 22;
            case 19 -> 48;
            case 20 -> 14;
            case 21 -> 15;
            case 22 -> 63;
            case 23 -> 1;
            case 24 -> 50;
            case 25 -> 11;
            case 26 -> 13;
            case 27 -> 34;
            case 28 -> 49;
            case 29 -> 30;
            case 30 -> 25;
            case 31 -> 55;
            case 32 -> 19;
            case 33 -> 38;
            case 34 -> 24;
            case 35 -> 21;
            case 36 -> 32;
            case 37 -> 23;
            case 38 -> 7;
            case 39 -> 6;
            case 40 -> 45;
            case 41 -> 52;
            case 42 -> 20;
            case 43 -> 41;
            case 44 -> 40;
            case 45 -> 59;
            case 46 -> 35;
            case 47 -> 31;
            case 48 -> 42;
            case 49 -> 62;
            case 50 -> 33;
            case 51 -> 56;
            case 52 -> 5;
            case 53 -> 29;
            case 54 -> 44;
            case 55 -> 0;
            case 56 -> 16;
            case 57 -> 2;
            case 58 -> 17;
            case 59 -> 36;
            case 60 -> 3;
            case 61 -> 47;
            case 62 -> 61;
            default -> 51;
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
        CipherUtil21.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_751() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "C\u001f/2\u0002k_\u0005-n\u0018\u007fO\u0006f\u007f\u001cwI\u0003<2\u042f";
        objectArray[1] = "\bCL(Xm\u0014YNtBy\u0004Z\u0005eFq\u0002__(Cu\u0017]\u0005\u04a6";
        objectArray[2] = "@>'\u001by\u0018\\$%Gc\fL'nVg\u0004J\"4\u001bj\u001dFb5\\%\u001aF\"$Z|Cx%.Qd\u001ag-.Qg\b]\u000e!Fn";
        objectArray[3] = "TB>4{(HX<ha<X[wye4^^-4h-R\u001e,s'\u0018WU4\u007fg)sQ7~e8Ir8il";
        objectArray[4] = "6\u001c#M\u0014f*\u0006!\u0011\u000er:\u0005j\u0000\nz<\u00000M\u0007c0@6\u0006\bw<\u001cj1\u0003}=\u000b6 \t}-\u000b<\u0017";
        objectArray[5] = Double.TYPE;
        CipherUtil21.listOfString_2[5] = "java/lang/Double";
        objectArray[6] = Void.TYPE;
        CipherUtil21.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "Tm/\u000b\u0014\u0013Tm8W\u0018\u001cN&8I\u0018\tIWj\u0014@J\u0003";
        objectArray[8] = Integer.TYPE;
        CipherUtil21.listOfString_2[8] = "java/lang/Integer";
        objectArray[9] = Float.TYPE;
        CipherUtil21.listOfString_2[9] = "java/lang/Float";
        objectArray[10] = "j/Wi\bnv5U5\u0012zf6\u001e$\u0016r`3Di\u0013vu1\u001e\u01b6";
        objectArray[11] = "c[N>q\u0014}STq\u0013\bzN";
        objectArray[12] = "[\u0007:\u001fnaG\u001d8CtuW\u001esRp}Q\u001b)\u001f}d][(X2c]\u001b9^k:B\u001c8F2C]\u001b9^kB]\u0010*";
        objectArray[13] = "OHkqBFQ@q>%G@[|d\u0003A";
        objectArray[14] = "P%3\u001e\t\u0019[*\"Qh\u0017P!&\u000b";
        objectArray[15] = "5aG\u0005'q){EY=e9x\u000eH9m?}T\u00054t3=FN4p/aE\u0005\"m4wO\\{S3}DD\"";
        objectArray[16] = "E<2\u0015y<Y&0Ic(I%{Xg O !\u0015b$Z\"{\u0341";
        objectArray[17] = "_R(f~u_R?:rzE\u0019?$roBhm}\"";
        objectArray[18] = Boolean.TYPE;
        CipherUtil21.listOfString_2[18] = "java/lang/Boolean";
        objectArray[19] = "SwQ\u0017g%OmSK}1_n\u0018Zy9YkB\u0017|=Li\u0018\u012a";
        objectArray[20] = "J#<G:\bJ#+\u001b6\u0007Ph+\u00056\u0012W\u0019yXnQ\u0011";
        objectArray[21] = Character.TYPE;
        CipherUtil21.listOfString_2[21] = "java/lang/Character";
        objectArray[22] = ".T#\u001a&0.T4F*?4\u001f4X**3nf\u0005rix";
        objectArray[23] = "q\u0019|76nm\u0003~k,z}\u00005z(r{\u0005o7%kwEi|*\u007f{\u00195~6zn\u0003rzjRY\u0019zi,r}";
        objectArray[24] = "\b\u0016F\f[K\u0014\fDPA_\u0004\u000f\u000fAFL\u0002JMMNY\u000e\nF\f`r\b\u0003";
        objectArray[25] = "I\u000fg\r/9B\u0000vBR!Q\u0007\u007f\u000b";
        objectArray[26] = ":ZmsZ\u007fOzf|K0.tmwOjZ";
        objectArray[27] = "\u000f\u0011%<o\u0000\u0013\u000b'`u\u0014\u0003\blqr\u0007\u0005M.}z\u0012\t\r%<Q\u001a\u0007\u0004'`";
        objectArray[28] = "]\u0007|};qA\u001d~!!eQ\u001e50%mW\u001bo} iB\u00195\u012f";
        objectArray[29] = "s\u000b2/V`o\u00110sLt\u007f\u0012{bH|y\u0017!/EeuW h\nPp\u001c8dJa^\u0018&d";
        objectArray[30] = "\u000bH{F\u001f\nYQ{V/\u0011\u0002Sxj\u0013ET\t\u0000\u0000I\u0017\u001a\f1@U\n\u00056";
        objectArray[31] = "}hj~R\u0018'kjG\u0515&h+ .IGsm<G";
        objectArray[32] = "\u0011\\O&\u0002e\u001fV]=atGVF.\u001cr!\u0004Nx\u0011sQJP'Z\t";
        objectArray[33] = "TB`P~c\u0015\u001c*A\u0013;\b\u000e'!\"'\u0014@2^rl^\u0000[";
        objectArray[34] = "\u007f@x\fi\u0007qO`\f\u0000\u0124\u0015O4K}\rkNu\u00198";
        objectArray[35] = "jU@\u001dI\u00170V@$\u0120)1\bA^VM~\u0016MA1";
        objectArray[36] = "]59\u0010xFFs%ytJP\u0010\"\u001fw@S\u000f*\u001fwCA5CC#^\u0014s)\u0006tCWO";
        objectArray[37] = "&\u001bH\u0016<C)\u0013\u0004HW\u0015\"\u001dbL0\u0006\u0011\u0000UTWJ+\u000f[H;D!\u001d@+";
        objectArray[38] = "\u001f\u001f\u0011\u0000\u0016u\u001a\n\u0003\u0004(\u0010s\u001b^_U%\r\u001a\u001f\r\u0010JO\u001b]\u0010R:\u0001\u0005\u0002[(";
        objectArray[39] = "Dn\u0001|9_\u001em\u0001E\u056daA/U#*YK=\u000f#";
        objectArray[40] = "#W\u0013\u001cU,aW\u000b\u001am?yP\u0001-Qk/\u0005yA\t7e\n\u0013APh{5";
        objectArray[41] = "vcC\u0015A\u0006xl[\u0015(\n\u001ciCTV[}sJ\fYcvq\b\u0013\u0010\u0002lxP\u001c(";
        objectArray[42] = "FpxfE>\u0010$|y*`\u001b<~mob\u0002,i\u0000\u0011a\u001f::j\u00118@$\u0005;Nf\u0007~o;\u00179\u0019A9o\u0017u\u00061wqH>|";
        objectArray[43] = "mVH{MYm\u0007Mxp\u0003!\u0004Y-\f\u0005'i\u0012xK\u00130WS&\u0001\u0002]";
        objectArray[44] = "PwO3~+\u0006#K,\u0011j\u0007 ^8k\u0010P:S-ro\u000e&@9\u0011+\u000e%Ij{+WzWU*t\t=\r?*-V#2i~-\u001a<B'`rQF";
        objectArray[45] = ",g./Q'm9d><yt S3Le\u001d0i3Mfp'vf[\u0019";
        objectArray[46] = "r=$GVc|2<G?cu!6XSQ\"`j\u0007\u0001\u0006%?<Y\u0007~g?$_?md0'@Rz{e1?";
        objectArray[47] = "*L+!%w%Dg\u007fN5.J\u0015{%38[7\u001c%2.G$q2-{Q[ !s3L+n?,x6";
        objectArray[48] = "j4\u0013#I9/c\u000e`u/1g\t\u001bI<m|\u0010k\u0007\"27j";
        objectArray[49] = "jZ\u0006<PQ%D\n#7Z8Bi'LT?ZZ\u0019VS9YH=7\u0005jU\b{\f\u0005;P\u000bF";
        objectArray[50] = "pg3]CX\"~3MsCy|0qO\u0017/$H\u001b\u0015Ea#y[\tX~\u0019";
        objectArray[51] = "J\u0006\u0002q3dTL\bzHy_\u000e\fdHtN\u0016\b!/~A\u0017\u0014\u001e)*^\u0018R{)nA\rk\"')U\u000e\u001bl9v\u001et";
        objectArray[52] = "FU\nW>\u0006\u0004U\u0012Q\u0006\u0015\u001cR\u0018f:AJ\u0006`\nb\u001d\u0000\b\n\n;B\u001e7";
        objectArray[53] = "ZD\u001c8F\u0006\f\u0010\u0018')R\r\t:5@Y\ru_7H^XO\u000b#QE`";
        objectArray[54] = "<%v\u0002z\u0006/8d\f\u0004\u001f6-w'8K`t\u000fMb\u0019.r>\r~\u00041H";
        objectArray[55] = "P\u0015Q|>x\u0006AUcQ&\rYWw\u001a'\u000bOOw=CQ@Oan)Q\u0019\u0010\u007fQx\u000eGW%;xW\u0018I\u001al%\u0007[\u0016+,9\u001aD,q-.\u001b[Af2{\r$";
        objectArray[56] = "%xyL]\u0006+waL4\u0251Ow5\u000bI\f1vtY\f";
        objectArray[57] = "DqWZqk\u0012%SE\u001e5\u0019=QQE;\u0004'NXs<~{N_eo\u0014{\u0017\u0000{PE$IG!:E}\u0016Y\u001ek\u001a#Q\u0003tkC|O<u,\u00131UQb3F'*";
        objectArray[58] = "AmS\u0001iEDxA\u0005W\u04e0-;D\f(@\u001c{X\u00117z";
        objectArray[59] = "Z<73\u0011]I!%=oDP46\u0016S\u0010\u0006jN|\tBHk\u007f<\u0015_WQ";
        objectArray[60] = "XqV 9{\u001d&Kc\u0005z\u0002 UDti\u000f%/uu-]/\u0012ic~\u0001IDdh`\u001d$S{=vb";
        objectArray[61] = "n\flE\u0017kw\u000b\u007f\u0012l\u012f\rV~J\u000f9j\\qK\u0013\u0006m]wKSagRvWl";
        objectArray[62] = "\u007f<v\"a\u000fz)d&_\u03cd\u0013ja/ \n\"*}2?0";
        objectArray[63] = "!vs\u0000[%w\"w\u001f4{|:u\u000bns\u007f*g\u001dYr\u001b|j\u0005O!q|3ZQ\u001e #m\u001d\u000bt z2\u00034#}*q\\\u0005ca7nf\bq&7t\u0016Foy|\u000e";
        objectArray[64] = "A\u0014]V^s\u0013\r]FnhH\u000f^zR<\u001eT&\u0010\bnPP\u0017P\u0014sOj";
        objectArray[65] = "P<\u0011\u0002a\u0016\n?\u0011;\u03d1(P<\u0011\u0002a\u0016\n?\u0011";
        objectArray[66] = "/Z$Fk:mZ<@S'\u007fD.G?\u0015-\u0004t\u001cnB/^#_isoB>@S";
        objectArray[67] = "M%/\u0005\u000fP\br2F3Y\u001al\nLKW\u001b\u001dk[^EM,+GCZw 0PL\u0000F`,MS:J{;B\t\u000b\ng&]3Q\u000bp'B^F\u0014%1=";
        Object[] objectArray2 = objectArray;
        objectArray[68] = "\u007f\u0011\u0012\u001bXIx\u001f\u0010Y=\u0004\u001c\u001d\u0005\u000b^\u0017{\u0017\n\nB(|\u0016\f\n\u0002Ov\u0019\r\u0016=";
    }

    private static Class calcClass_666(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil21.calcInt_912(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil21.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1998(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1999(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2000(long l, long l2) {
        int n = CipherUtil21.calcInt_912(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil21.calcClass_666(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil21.calcClass_666(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil21.calcField_1998(clazz3, string2, clazz2)) != null) {
                    CipherUtil21.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil21.calcField_1999(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil21.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil21.calcClass_666(992887679051419L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1998(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1999(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2000(long l, long l2) {
        int n = CipherUtil21.calcInt_912(l, l2);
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
                clazz3 = CipherUtil21.calcClass_666(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil21.calcClass_666(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil21.calcMethod_1998(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil21.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil21.calcClass_666(992887679051419L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil21.calcMethod_1999(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil21.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil21.calcClass_666(992887679051419L, 0L);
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

    private static MethodHandle calcMethodHandle_666(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f3' || c == '\u00da' || c == '\u00ff' || c == '\u00a3') {
                field = CipherUtil21.calcField_2000(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00da' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil21.calcMethod_2000(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_913(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil21.calcMethodHandle_666(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1034(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil21.class, "calcObject_912", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil21.class, "calcInt_911", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil21.class, "calcObject_913", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

