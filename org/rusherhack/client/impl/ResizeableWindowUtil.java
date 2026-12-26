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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.impl.ListItemContentUtil5;
import org.rusherhack.client.impl.ListViewUtil5;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindowUtil
extends ResizeableWindow {
    private final ListViewUtil5 listViewUtil5;
    private final List<ListItemContentUtil5> list;
    private final ListViewUtil5 listViewUtil5_1;
    private final TabbedView tabbedView;
    private final List<ListItemContentUtil5> list_1;
    public static ResizeableWindowUtil resizeableWindowUtil;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ResizeableWindowUtil() {
        ResizeableWindowUtil resizeableWindowUtil;
        ResizeableWindowUtil resizeableWindowUtil2;
        long l = longValue ^ 0x214E39C2E35L;
        ResizeableWindowUtil resizeableWindowUtil3 = resizeableWindowUtil2 = this;
        long cfr_ignored_0 = 0x677704625A110071L ^ l;
        super("Relations", 300.0, 310.0, 150.0, 100.0);
        ResizeableWindowUtil resizeableWindowUtil4 = resizeableWindowUtil2;
        resizeableWindowUtil3.list_1 = new ArrayList<ListItemContentUtil5>();
        ResizeableWindowUtil resizeableWindowUtil5 = resizeableWindowUtil2;
        resizeableWindowUtil4.list = new ArrayList<ListItemContentUtil5>();
        ResizeableWindowUtil.resizeableWindowUtil = resizeableWindowUtil3;
        try {
            long cfr_ignored_1 = 0x3B389EC35DDA5378L ^ l;
            long cfr_ignored_2 = 0x42EE3A8C46CCD566L ^ l;
            long cfr_ignored_3 = 0x178094F0C57E3684L ^ l;
            resizeableWindowUtil2.setIcon(new VectorGraphic("rusherhack/graphics/windows/relations_window.svg", 64, 64));
            resizeableWindowUtil = resizeableWindowUtil2;
        }
        catch (Exception exception) {
            long cfr_ignored_4 = 0x174D2C5BA223A9BCL ^ l;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[3 & 4] = exception;
            JsonConfigurationUtil.CONST_4230.error("Failed to load icon for Relations window", objectArray);
            resizeableWindowUtil = resizeableWindowUtil2;
        }
        resizeableWindowUtil.setMinWidth(100.0);
        resizeableWindowUtil2.setMinHeight(100.0);
        ResizeableWindowUtil resizeableWindowUtil6 = resizeableWindowUtil2;
        long cfr_ignored_5 = 0x49808953A96B095AL ^ l;
        ResizeableWindowUtil resizeableWindowUtil7 = resizeableWindowUtil2;
        resizeableWindowUtil2.listViewUtil5 = new ListViewUtil5(resizeableWindowUtil7, "Friends", resizeableWindowUtil7, resizeableWindowUtil7.list_1);
        ResizeableWindowUtil resizeableWindowUtil8 = resizeableWindowUtil2;
        long cfr_ignored_6 = 0x465AC65A2D3881CBL ^ l;
        ResizeableWindowUtil resizeableWindowUtil9 = resizeableWindowUtil2;
        resizeableWindowUtil6.listViewUtil5_1 = new ListViewUtil5(resizeableWindowUtil9, "Enemies", resizeableWindowUtil9, resizeableWindowUtil9.list);
        ResizeableWindowUtil resizeableWindowUtil10 = resizeableWindowUtil2;
        ResizeableWindowUtil resizeableWindowUtil11 = resizeableWindowUtil2;
        resizeableWindowUtil2.tabbedView = new TabbedView((Window)resizeableWindowUtil11, List.of(resizeableWindowUtil2.listViewUtil5, resizeableWindowUtil11.listViewUtil5_1));
        JsonConfigurationUtil.CONST_4221.subscribe(resizeableWindowUtil2);
    }

    @Override
    public WindowView getRootView() {
        long l = longValue ^ 0x4D17CB71B227L;
        return this.tabbedView;
    }

    @Subscribe
    private void setEventRusherHackPostInit(EventRusherHack$PostInit object) {
        long l = longValue ^ 0x5D6108DE6EB5L;
        ResizeableWindowUtil resizeableWindowUtil = object2;
        Object object2 = object;
        object = resizeableWindowUtil;
        ((ResizeableWindowUtil)object).doVoid_744();
    }

    public void doVoid_744() {
        block5: {
            PlayerRelation playerRelation;
            Iterator<PlayerRelation> iterator;
            boolean bl;
            ResizeableWindowUtil resizeableWindowUtil;
            block4: {
                long l = longValue ^ 0x1D1F1AAA4D33L;
                resizeableWindowUtil = this;
                boolean bl2 = ResizeableWindowUtil2.isEnabled_1681();
                resizeableWindowUtil.list_1.clear();
                bl = bl2;
                iterator = this = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().getFriends().iterator();
                while (iterator.hasNext()) {
                    playerRelation = (PlayerRelation)this.next();
                    iterator = this;
                    ResizeableWindowUtil resizeableWindowUtil2 = resizeableWindowUtil;
                    resizeableWindowUtil.list_1.add(new ListItemContentUtil5(resizeableWindowUtil2, playerRelation, resizeableWindowUtil2.listViewUtil5));
                    if (!bl) {
                        continue;
                    }
                    break block4;
                }
                ResizeableWindowUtil resizeableWindowUtil3 = resizeableWindowUtil;
                resizeableWindowUtil3.listViewUtil5.resort();
                resizeableWindowUtil3.list.clear();
                iterator = JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().getEnemies().iterator();
            }
            Iterator<PlayerRelation> iterator2 = this = iterator;
            while (iterator2.hasNext()) {
                playerRelation = this.next();
                if (!bl) {
                    iterator2 = this;
                    ResizeableWindowUtil resizeableWindowUtil4 = resizeableWindowUtil;
                    resizeableWindowUtil.list.add(new ListItemContentUtil5(resizeableWindowUtil4, playerRelation, resizeableWindowUtil4.listViewUtil5_1));
                    continue;
                }
                break block5;
            }
            resizeableWindowUtil.listViewUtil5_1.resort();
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ResizeableWindowUtil.longValue = VectorUtil.calcUtil3_2(8870229020269179550L, -6481507096875264452L, MethodHandles.lookup().lookupClass()).calcLong_10(243966670390184L);
                        ResizeableWindowUtil.listOfObject = new Object[53];
                        ResizeableWindowUtil.listOfString_2 = new String[53];
                        ResizeableWindowUtil.doVoid_745();
                        ResizeableWindowUtil.map = new HashMap<K, V>(13);
                        var11 = ResizeableWindowUtil.longValue ^ 32873423219596L;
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
                        var20_3 = new String[5];
                        var18_4 = 0;
                        var17_5 = "\u0017\b\u00e9\u0011\u00cdeR\u00e5\u00bd\u00f7{g\u00bc\u0011|3\u00c3\u0001z\u0085`K<vk\u00ba\u000e/\"B+z\u0010\u00f1\u0019Bd\u00c8\u0090\u00a65\u00c1\u00b32\u00c2\u0087'\u00bcFP]3\f \u0015\u00dbv&~^I*l\u0015\u0092\u00f4\u00c5[]\u0094\u00b1(5X\u00a7\u009b$\u00fa\u0096\u00fb\u00ab`Zf\u00d2\u0081\u00dci\u00e5B\u0080Q\u00fe\u00b5\u000e\u00fe\u00d2D\u00a6\u00b7\u00a2D\u0091lR#\u009b\u0018\u009c'= \u00f2\u00c7\u00dc\u00a3-w\u00ecp\u00d9-\u0011\u0096\u0011U\u008c\u00ff\u00dbK";
                        var19_6 = "\u0017\b\u00e9\u0011\u00cdeR\u00e5\u00bd\u00f7{g\u00bc\u0011|3\u00c3\u0001z\u0085`K<vk\u00ba\u000e/\"B+z\u0010\u00f1\u0019Bd\u00c8\u0090\u00a65\u00c1\u00b32\u00c2\u0087'\u00bcFP]3\f \u0015\u00dbv&~^I*l\u0015\u0092\u00f4\u00c5[]\u0094\u00b1(5X\u00a7\u009b$\u00fa\u0096\u00fb\u00ab`Zf\u00d2\u0081\u00dci\u00e5B\u0080Q\u00fe\u00b5\u000e\u00fe\u00d2D\u00a6\u00b7\u00a2D\u0091lR#\u009b\u0018\u009c'= \u00f2\u00c7\u00dc\u00a3-w\u00ecp\u00d9-\u0011\u0096\u0011U\u008c\u00ff\u00dbK".length();
                        var16_7 = 32;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ResizeableWindowUtil.calcString_686(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00da\u00b9G\u00d0\u0098{Mm@\u008cl\u0091\u00a2-4\u0099\u009bA\u0004q\u00a2\u00c2uX\u00e1\u00d8\u00fc\u00f3E~*Z\u00f0of%\u0093n)\u008a\u00fd\u00cbg\u00f2\u008a\u007f\r\u008e<xjp\u00c6\u0013x\u00ab\u00ca\u00a8\tGX\u00d5rXf\u00cc\u00dd\u0007\u00d4D\u00fe\u009aB\u00a1\u0017#\u00d8\tN\u00e3N\u009c_\u0013z\u00fd\u00f7\u00ad\u0010\u00f1\"_p\u001b\u00ec\u000b\bZ\u00ad\u0003\u00d1\u009b\u00ac\u00f3\u00b1";
                            var19_6 = "\u00da\u00b9G\u00d0\u0098{Mm@\u008cl\u0091\u00a2-4\u0099\u009bA\u0004q\u00a2\u00c2uX\u00e1\u00d8\u00fc\u00f3E~*Z\u00f0of%\u0093n)\u008a\u00fd\u00cbg\u00f2\u008a\u007f\r\u008e<xjp\u00c6\u0013x\u00ab\u00ca\u00a8\tGX\u00d5rXf\u00cc\u00dd\u0007\u00d4D\u00fe\u009aB\u00a1\u0017#\u00d8\tN\u00e3N\u009c_\u0013z\u00fd\u00f7\u00ad\u0010\u00f1\"_p\u001b\u00ec\u000b\bZ\u00ad\u0003\u00d1\u009b\u00ac\u00f3\u00b1".length();
                            var16_7 = 88;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = ResizeableWindowUtil.calcString_686(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block14;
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
                ResizeableWindowUtil.listOfString = var20_3;
                ResizeableWindowUtil.listOfString_1 = new String[5];
                ResizeableWindowUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "Q\u008f\u000by\u00e4\u0015\u0088E\u00d1\u008f\u0016\u00e9\u00e9,Lb";
                var5_15 = "Q\u008f\u000by\u00e4\u0015\u0088E\u00d1\u008f\u0016\u00e9\u00e9,Lb".length();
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
        ResizeableWindowUtil.listOfLong = var6_12;
        ResizeableWindowUtil.listOfInteger = new Integer[2];
        ResizeableWindowUtil.listOfString[0] = "\u00d3rp\u00feY\u009eE;\u00b5\u00cc\u00b75\u0096$\u0083\u00de";
        ResizeableWindowUtil.listOfString[4] = "\u00cb\u00ad\u00d9\u00ad*\u009d%\u00be";
        ResizeableWindowUtil.listOfString_2[1] = "java/lang/Void";
        ResizeableWindowUtil.listOfString_2[5] = "java/lang/Boolean";
        ResizeableWindowUtil.listOfString_2[20] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_349(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_686(byte[] byArray) {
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

    private static String calcString_687(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2603;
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
            ResizeableWindowUtil.listOfString_1[n2] = ResizeableWindowUtil.calcString_686(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_900(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindowUtil.calcString_687(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1017(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_897(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x23F4;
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
            ResizeableWindowUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_898(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableWindowUtil.calcInt_897(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1018(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_899(long l, long l2) {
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
            case 0 -> 11;
            case 1 -> 63;
            case 2 -> 22;
            case 3 -> 12;
            case 4 -> 40;
            case 5 -> 39;
            case 6 -> 36;
            case 7 -> 17;
            case 8 -> 59;
            case 9 -> 34;
            case 10 -> 37;
            case 11 -> 45;
            case 12 -> 13;
            case 13 -> 14;
            case 14 -> 2;
            case 15 -> 25;
            case 16 -> 56;
            case 17 -> 0;
            case 18 -> 60;
            case 19 -> 31;
            case 20 -> 20;
            case 21 -> 18;
            case 22 -> 44;
            case 23 -> 55;
            case 24 -> 3;
            case 25 -> 50;
            case 26 -> 42;
            case 27 -> 35;
            case 28 -> 54;
            case 29 -> 33;
            case 30 -> 57;
            case 31 -> 5;
            case 32 -> 15;
            case 33 -> 61;
            case 34 -> 16;
            case 35 -> 8;
            case 36 -> 7;
            case 37 -> 58;
            case 38 -> 41;
            case 39 -> 26;
            case 40 -> 62;
            case 41 -> 48;
            case 42 -> 30;
            case 43 -> 47;
            case 44 -> 23;
            case 45 -> 53;
            case 46 -> 21;
            case 47 -> 6;
            case 48 -> 1;
            case 49 -> 4;
            case 50 -> 43;
            case 51 -> 28;
            case 52 -> 19;
            case 53 -> 27;
            case 54 -> 24;
            case 55 -> 52;
            case 56 -> 51;
            case 57 -> 38;
            case 58 -> 46;
            case 59 -> 9;
            case 60 -> 10;
            case 61 -> 49;
            case 62 -> 29;
            default -> 32;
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
        ResizeableWindowUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_745() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "koB\rd<wu@Q~(gv\u000b@z asQ\rw9m3PJ8>msALagrt@T8\u0005mnQu\u007f,s";
        objectArray[1] = Void.TYPE;
        ResizeableWindowUtil.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = "IKs@\"8UQq\u001c8,ER:\r<$CW`@9 VU:\u01d2";
        objectArray[3] = "~\u0005[\u0006F'`\rAI$;g\u0010";
        objectArray[4] = "T^>G%\u001b_Q/\bD\u0015TZ+R";
        objectArray[5] = Boolean.TYPE;
        ResizeableWindowUtil.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "\u001aCs[Uo\u0004Ki\u00142n\u0015PdN\u0014h";
        objectArray[7] = "Rq'c\u0017pNk%?\rd^hn.\tlXm4c\fhMon\u02ae";
        objectArray[8] = "8\u007f!Q\u0001\b8\u007f6\r\r\u0007\"46\u0013\r\u0012%EdJ]";
        objectArray[9] = "SF-\u0006D5O\\/Z^!__dKZ)YZ>\u0006_-LXd\u0446";
        objectArray[10] = "AG\u001eT\u0017z]]\u001c\b\rnM^W\u0019\tfK[\rT\u043a";
        objectArray[11] = "\b6Zdm\u007f\u0014,X8wk\u0004/\u0013)sc\u0002*Idvg\u0017(\u0013\u0399";
        objectArray[12] = "\u001aJ4K\u001ad\u0006P6\u0017\u0000p\u0016S}\u0006\u0004x\u0010V'K\ta\u001c\u0016&\fFf\u001cV7\n\u001f?\u0003Q6\u0012FE\u0014Z1\u0000\fG\u001c]$";
        objectArray[13] = "y\u0007<=\u000eKe\u001d>a\u0014_u\u001eup\u0013Ls[7|\u001bY\u007f\u001b<=5ry\u0012";
        objectArray[14] = "A\ftW\u001eGJ\u0003e\u0018c_Y\u0004lQ";
        objectArray[15] = "}\u0017\u0017\u0001`.\b7\u001c\u000eqai9\u0017\u0005u;\u001d";
        objectArray[16] = "~\u000f''bMb\u0015%{xYr\u0016nj\u007fJtS%\u007fuVeS\u0005\u007fuVe?5z";
        objectArray[17] = "1ABT/y-[@\b5m=X\u000b\u00191e;]QT4a._\u000b\u03f2";
        objectArray[18] = "x'iW\u0012Yd=k\u000b\bMt> \u001a\u000f^r{m\u0016\rAv;jW\u0005Tt0~\r\tCy& =\t_g4z\u001a\bio6k\t\u0014Ex;";
        objectArray[19] = "\r&=2 G\u0011<?n:S\u0001?t\u007f>[\u0007:.23B\u000bz<y3F\u0017&?2%[\f05k|`\u0007'3f7S\u00008?K;\\\u0006;-";
        objectArray[20] = Double.TYPE;
        ResizeableWindowUtil.listOfString_2[20] = "java/lang/Double";
        objectArray[21] = "Yip0\r2Esrl\u0017&Up9}\u00105S5{q\u0018 _up03(Q|rl";
        objectArray[22] = "t\u001bv%[\\h\u0001tyAHx\u0002?hE@~\u0007e%HYrGwnH]n\u001bt%^@u\r~|\u0007~r\u0007ud^";
        objectArray[23] = "&\u0005\u001a4#<:\u001f\u0018h9(*\u001cSy= ,\u0019\t409 Y\u000f\u007f?-,\u0005S}#(9\u001f\u0014y\u007f\u0000\u000e\u0005\u001cj9 *";
        objectArray[24] = ",H6V3{w\u0012!:$mgE4F^z O7B:9z\\N";
        objectArray[25] = "\u0010vx\u0014q@C}(\u001b\u0017ND\u001c|\u0018'\u0017Hf5\u0015/V*'(G)KPn%Oh)\u0010vx\u0014q@C}(\u001b\u0017";
        objectArray[26] = "Y\u0011\u000e\u0006E}H\u0018QS vN\u0017N\bZlY\u00105XO=\r\u001fO\u0011B5L}O_MtK\u0019\f\u0005^\r";
        objectArray[27] = "\u000b\u001eJ3\u0004,YN\u0005%y5`NI7\u0001'Z\u001d\u0016`\u0013M\t\u001b\u001e$\u0013wZDI6y";
        objectArray[28] = ";%Fw\u0014y>>Ih+$j,V\u0006\u0010-7bH|Y ?#*";
        objectArray[29] = "<\u000f\u0000:Nq0C\u001a067PZE:Nqj\t\u001am\\\u001b9\u000f\u0012)\\!jPE;6";
        objectArray[30] = "'6f,[Z{m8}0\u051a\u0018;bf\u000fK&41{\f";
        objectArray[31] = "]J\u00194=\f\u000eAI;[\u0004\u001bM\\>'\u0002\u001d \u001a.7\u0014X\u001b\u001f58\u000bg";
        objectArray[32] = "`\u000f+l\u0001b0\u0015/j1xa\u0018SbW\\m\bjc1n1\u0005)>\bq1\u000ei\u0003K?a\u001dng\berd";
        objectArray[33] = "?_[S1bqALPO\u027f\u0003\u001bZ\u001e,ujHQN#";
        objectArray[34] = "\u0003x\u0010D\u001b]\u0006c\u001f[$\u0006Vz:XT\u001a?:\f\u000eG\u001eEo\u0017\u0004\u0014f";
        objectArray[35] = "\u0013P-Lx<@[}C\u001e>MW{U\u001e/\u0015WkWzlOD\u0012";
        objectArray[36] = "EI\u007fnGZ\u000bWhm9\u0212y\tt,BL\u0004U*,X";
        objectArray[37] = "j Z(|&$>M+\u0002\u041cV`Qjy0+<\u000fjc";
        objectArray[38] = "uaDL}N1+X\t\f\u001a\"%dMm\u0018)5Q76\u001fp:L^e\u0014 5*";
        objectArray[39] = "]'P\u0015?N\u0001|\u000eDT\u0564b.\u0007\u00141G\u0012?\u000eKd";
        objectArray[40] = "\u001b\u0001SXs5_KO\u001d\u0002aLEpEok@TF#8d\u001eZ[JkoNU=";
        objectArray[41] = " 4s^JEn*d]4\u03a7\u001czrFJH#&vE\b";
        objectArray[42] = "S$?7h(Z 8iP}\u0018?dwPy^.{gj*\u0001yi\r:(\u001e\u007fxr<`\b*\u0003wl}\u001b=g46nb";
        objectArray[43] = "cmC>\u001bk-sT=e\u0567_i\u0014!\u001cb;*N2e";
        objectArray[44] = "&!\"g\u00063u*rh`3p'\u001d?\u000fj\")gv\u0002bcK&t[9d1soQj\u001c";
        objectArray[45] = "N\u001ebI\u000e=\u0000\u0000uJp!r^4\u0002\u001b7O\f6B\u0016LL]0P\u000bq\u001e_p]p";
        objectArray[46] = "Y(pPsm\t2tVCwX?\b^%LX\"\"_?\fX~,\u0000~5G~'@Cv\t.4G'5S=M";
        objectArray[47] = "\u001f\u001fZ\u0013XrQ\u0001M\u0010&\u04ab#]O\nT}R\u0013Q\u001dW";
        objectArray[48] = "\u0007\u001f\r\u0007\u0013\u0007I\u0001\u001a\u0004m\u0452;[\fJ\u000e\u0010R\b\u0007\u001a\u0001";
        objectArray[49] = "\u0006\u0011^j_\u0005U@Vuo\u0003\u0005\fos\b\u001eh\u001f\u0013\"PD\u0016\u001f\u0015!_x\u0012LCa\u0017\u001cQ\u0016P\u0018";
        objectArray[50] = "GivX\u001ft\u001b2(\tt\u04c6x0u\f\u000fiCt?\u0010J\u0018";
        objectArray[51] = "\u0011h7\u000eL\u0000M3i_'\u03a4.4o\u000f\u001d\u0007Bh4QL";
        Object[] objectArray2 = objectArray;
        objectArray[52] = "&y>\u0002v&h4e\u001c\u0013\u0145\u00192+Bp,cg0H#T";
    }

    private static Class calcClass_660(long l, long l2) {
        Class<?> clazz = null;
        int n = ResizeableWindowUtil.calcInt_899(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ResizeableWindowUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1980(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1981(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1982(long l, long l2) {
        int n = ResizeableWindowUtil.calcInt_899(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindowUtil.calcClass_660(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindowUtil.calcClass_660(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindowUtil.calcField_1980(clazz3, string2, clazz2)) != null) {
                    ResizeableWindowUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindowUtil.calcField_1981(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindowUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindowUtil.calcClass_660(350458798395920L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1980(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1981(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1982(long l, long l2) {
        int n = ResizeableWindowUtil.calcInt_899(l, l2);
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
                clazz3 = ResizeableWindowUtil.calcClass_660(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindowUtil.calcClass_660(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindowUtil.calcMethod_1980(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindowUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindowUtil.calcClass_660(350458798395920L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindowUtil.calcMethod_1981(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindowUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindowUtil.calcClass_660(350458798395920L, 0L);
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

    private static MethodHandle calcMethodHandle_660(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00aa' || c == 'p' || c == '\u00f0' || c == 'G') {
                field = ResizeableWindowUtil.calcField_1982(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ResizeableWindowUtil.calcMethod_1982(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_901(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableWindowUtil.calcMethodHandle_660(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1019(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindowUtil.class, "calcObject_900", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowUtil.class, "calcInt_898", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowUtil.class, "calcObject_901", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

