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
import java.util.ArrayList;
import java.util.HashMap;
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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.IModuleUtil3;
import org.rusherhack.client.impl.ListItemContentUtil4;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.TextComponentUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public final class ConfigsWindow
extends ResizeableWindow {
    private final TabbedView tabbedView;
    private final ArrayList<ListItemContentUtil4> arrayList;
    private final ListView<ListItemContentUtil4> listView;
    private final ListView$Column listViewColumn;
    public static ConfigsWindow configsWindow;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public WindowView getRootView() {
        long l = longValue ^ 0x757EC9CEB8C6L;
        return this.tabbedView;
    }

    public void doVoid_886() {
        block2: {
            long l = longValue ^ 0x1334C1DD3DE6L;
            ConfigsWindow configsWindow = this;
            boolean bl = ResizeableWindowUtil2.isEnabled_1680();
            configsWindow.arrayList.clear();
            boolean bl2 = bl;
            Object object = this = JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getList().iterator();
            while (object.hasNext()) {
                File file = (File)this.next();
                if (bl2) {
                    object = this;
                    ConfigsWindow configsWindow2 = configsWindow;
                    configsWindow.arrayList.add(new ListItemContentUtil4(configsWindow2, configsWindow2, file));
                    continue;
                }
                break block2;
            }
            configsWindow.listView.resort();
        }
    }

    @Subscribe
    private void setEventRusherHackPostInit(EventRusherHack$PostInit object) {
        long l = longValue ^ 0x3D7FD92FE281L;
        ConfigsWindow configsWindow = object2;
        Object object2 = object;
        object = configsWindow;
        ((ConfigsWindow)object).doVoid_886();
    }

    public ConfigsWindow() {
        ComboContent comboContent;
        ConfigsWindow configsWindow;
        long l = longValue ^ 0x3062716942B6L;
        ConfigsWindow configsWindow2 = iScrollable2;
        long cfr_ignored_0 = 0x4340F63654000A3CL ^ l;
        super("Configs", 150.0, 310.0, 140.0, 100.0);
        configsWindow2.arrayList = new ArrayList();
        ConfigsWindow.configsWindow = configsWindow2;
        try {
            long cfr_ignored_1 = 0x1F763E8520B6379BL ^ l;
            long cfr_ignored_2 = 0x487C8F604ECCE390L ^ l;
            long cfr_ignored_3 = 0x40595350C13E42C9L ^ l;
            configsWindow2.setIcon(new VectorGraphic("rusherhack/graphics/windows/configs_window.svg", 64, 64));
            configsWindow = configsWindow2;
        }
        catch (Exception exception) {
            long cfr_ignored_4 = 0x5E357B2E4CA4A05AL ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[2 & 5] = exception;
            JsonConfigurationUtil.CONST_4230.error("Failed to load icon for Configs window", objectArray);
            configsWindow = configsWindow2;
        }
        configsWindow.setMinHeight(100.0);
        ConfigsWindow configsWindow3 = configsWindow2;
        configsWindow3.setMinWidth(100.0);
        configsWindow3.setHidden(5 >> 2);
        long cfr_ignored_5 = 0x63A222D0DD50EC98L ^ l;
        ConfigsWindow configsWindow4 = configsWindow2;
        configsWindow3.listView = new ListView<ListItemContentUtil4>("Profiles", (Window)configsWindow4, (List<ListItemContentUtil4>)configsWindow4.arrayList);
        long cfr_ignored_6 = 0x2D1F64E41EE8F607L ^ l;
        configsWindow2.listView.getContextMenu().add(new ContextAction("New", () -> {
            long l = longValue ^ 0x4A2E84164D55L;
            RusherHackAPI.getWindowManager().popupWindow(new IModuleUtil3(this));
        }));
        configsWindow2.listView.setDeleteCallback(iScrollable -> {
            long l = longValue ^ 0x326A059D03B2L;
            boolean bl = ResizeableWindowUtil2.isEnabled_1681();
            ConfigsWindow configsWindow = iScrollable2;
            IScrollable iScrollable2 = iScrollable;
            iScrollable = configsWindow;
            boolean bl2 = ((ListItemContentUtil4)iScrollable2).isEnabled_1943();
            if (!bl && !bl2) {
                bl2 = ((ListItemContentUtil4)iScrollable2).file.delete();
                ((ConfigsWindow)iScrollable).doVoid_886();
            }
        });
        long cfr_ignored_7 = 0x2F2A5802B7372406L ^ l;
        configsWindow2.listViewColumn = configsWindow2.listView.addColumn("Name");
        ConfigsWindow configsWindow5 = configsWindow2;
        IScrollable iScrollable2 = new TextComponentUtil(configsWindow5, configsWindow5);
        long cfr_ignored_8 = 0x763C0DE1CEF4AA6BL ^ l;
        ConfigsWindow configsWindow6 = configsWindow2;
        ButtonComponent buttonComponent = new ButtonComponent(configsWindow6, "Create", () -> {
            long l = longValue ^ 0x1F135A26A9F5L;
            RusherHackAPI.getWindowManager().popupWindow(new IModuleUtil3(this));
        });
        long cfr_ignored_9 = 0x21E9FE87F6214ADL ^ l;
        ConfigsWindow configsWindow7 = configsWindow2;
        ButtonComponent buttonComponent2 = new ButtonComponent(configsWindow7, "Load", () -> {
            block0: {
                long l = longValue ^ 0x19B906C9FB89L;
                ConfigsWindow configsWindow = iScrollable;
                IScrollable iScrollable = configsWindow.listView.getSelectedItem();
                if (iScrollable == null) break block0;
                JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().doString_4(((ListItemContentUtil4)iScrollable).getString(), 5 >> 2);
            }
        });
        buttonComponent2.setPredicate(iScrollable -> {
            void var1_2;
            long l = longValue ^ 0x398CC304682AL;
            boolean bl = ResizeableWindowUtil2.isEnabled_1680();
            void var0_1 = var1_2;
            ConfigsWindow configsWindow = this;
            ListItemContentUtil4 listItemContentUtil4 = configsWindow.listView.getSelectedItem();
            if (bl) {
                if (listItemContentUtil4 == null) return false;
                listItemContentUtil4 = configsWindow.listView.getSelectedItem();
            }
            boolean bl2 = listItemContentUtil4.isEnabled_1943();
            if (!bl) return bl2;
            if (bl2) return false;
            return 3 >> 1;
        });
        ComboContent comboContent2 = comboContent = new ComboContent(configsWindow2);
        comboContent2.addContent(buttonComponent2, ComboContent$AnchorSide.RIGHT);
        comboContent2.addContent(buttonComponent, ComboContent$AnchorSide.RIGHT);
        ConfigsWindow configsWindow8 = configsWindow2;
        configsWindow2.tabbedView = new TabbedView((Window)configsWindow2, List.of(configsWindow2.listView, iScrollable2, comboContent));
        JsonConfigurationUtil.CONST_4221.subscribe(configsWindow2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ConfigsWindow.longValue = VectorUtil.calcUtil3_2(8571339199154456355L, -5619571141429326528L, MethodHandles.lookup().lookupClass()).calcLong_10(20931191817276L);
                        ConfigsWindow.listOfObject = new Object[79];
                        ConfigsWindow.listOfString_2 = new String[79];
                        ConfigsWindow.doVoid_887();
                        ConfigsWindow.map = new HashMap<K, V>(13);
                        var11 = ConfigsWindow.longValue ^ 108857644465877L;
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
                        var20_3 = new String[8];
                        var18_4 = 0;
                        var17_5 = "\u00f0_\u00ae(\u0088\u00e2R\u00d6)\u0099h\u001c\u00c0\bp\u0084\u00e5\u00b1(1\u0084\u00e0\u00ae\u00dc\u00bd&\u00ef\u00c2/\u008c\u00f9\u00cc\u0010\u001d<\u00ae\u0088\u00c7\u00bcS-V\u00fcf\u00f1\u0003\u00143+\u0010\u00a5\u008dm\u00e38|\u0019\u00e2\u000f\u00c8v\u0019\u00cfij\u00f2@\u0095fD\u009c\u0011\u0091f\u0085\t\u0014\u0012\u0088$\u00dd\u0088#\u008e\u0086\u00cf\u00fa\u00a3\u0018\u00ba\u00cdb\u0088\u00dc\u00df\u00c5\u0004'\u0091\u00b1\u0018\u0080F3\b\u00c7\u0087r\u00cf\u00ca\u008e\u00ff\u0002!\u00cb\u00fcNo\u0083b3\u00ec\u0000,\u00a0\u0000\u00e7Q\u00a5\u00bd@\u0010K\u001b\u0097VH\u0082\u0088\u00eb\u00f9\u00eee\u009d\u00b8\u00bc\u00cc\u008a\u0010\u00bePEq\u00b6\u00b2\u0099|\u0099\u00c0q\u00e8\u00bd\u0010\u00cag";
                        var19_6 = "\u00f0_\u00ae(\u0088\u00e2R\u00d6)\u0099h\u001c\u00c0\bp\u0084\u00e5\u00b1(1\u0084\u00e0\u00ae\u00dc\u00bd&\u00ef\u00c2/\u008c\u00f9\u00cc\u0010\u001d<\u00ae\u0088\u00c7\u00bcS-V\u00fcf\u00f1\u0003\u00143+\u0010\u00a5\u008dm\u00e38|\u0019\u00e2\u000f\u00c8v\u0019\u00cfij\u00f2@\u0095fD\u009c\u0011\u0091f\u0085\t\u0014\u0012\u0088$\u00dd\u0088#\u008e\u0086\u00cf\u00fa\u00a3\u0018\u00ba\u00cdb\u0088\u00dc\u00df\u00c5\u0004'\u0091\u00b1\u0018\u0080F3\b\u00c7\u0087r\u00cf\u00ca\u008e\u00ff\u0002!\u00cb\u00fcNo\u0083b3\u00ec\u0000,\u00a0\u0000\u00e7Q\u00a5\u00bd@\u0010K\u001b\u0097VH\u0082\u0088\u00eb\u00f9\u00eee\u009d\u00b8\u00bc\u00cc\u008a\u0010\u00bePEq\u00b6\u00b2\u0099|\u0099\u00c0q\u00e8\u00bd\u0010\u00cag".length();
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
                            var20_3[var18_4++] = ConfigsWindow.calcString_873(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u00d2\u00b1\u00b6\u00e1\u00eb\u00d9\u0005\u00f3\u0097H\u001d\u0019\u0086xu\u0096P1\u00ffz\u00b4?\u000eT\u00d5z\u00cc\u00ba\u0080xm\u001c\u0006\u00d3iB\u00fe\u008dc\u00a5\u0090\u0091D \u00b0)~@\u00da\u00ca\u0097\nD\u0006\u009d\u00be'\u00ff\u00cb\u00bd\f\u00e0\u00d4LPW\u00f3\u00be\u0094\u00efs\u00e1t38\u0097\u00a7\u0089S\u0091\u008c\u001a`(c\u00ebsy\u0014\u0095(\u00bf\u000b\u0007_0\u009c";
                            var19_6 = "\u00d2\u00b1\u00b6\u00e1\u00eb\u00d9\u0005\u00f3\u0097H\u001d\u0019\u0086xu\u0096P1\u00ffz\u00b4?\u000eT\u00d5z\u00cc\u00ba\u0080xm\u001c\u0006\u00d3iB\u00fe\u008dc\u00a5\u0090\u0091D \u00b0)~@\u00da\u00ca\u0097\nD\u0006\u009d\u00be'\u00ff\u00cb\u00bd\f\u00e0\u00d4LPW\u00f3\u00be\u0094\u00efs\u00e1t38\u0097\u00a7\u0089S\u0091\u008c\u001a`(c\u00ebsy\u0014\u0095(\u00bf\u000b\u0007_0\u009c".length();
                            var16_7 = 16;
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
                            var20_3[var18_4++] = ConfigsWindow.calcString_873(var21_9).intern();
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
                ConfigsWindow.listOfString = var20_3;
                ConfigsWindow.listOfString_1 = new String[8];
                ConfigsWindow.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "\u008d\u00fc\u0086b\u00c3\u00e0\u0085\\U\u00ff\u00b96\u0093n\u001b\u00cd";
                var5_15 = "\u008d\u00fc\u0086b\u00c3\u00e0\u0085\\U\u00ff\u00b96\u0093n\u001b\u00cd".length();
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
        ConfigsWindow.listOfLong = var6_12;
        ConfigsWindow.listOfInteger = new Integer[2];
        ConfigsWindow.listOfString[1] = "\u00e8\u0082\u00d8\u00d2B\u00ab\u00d98";
        ConfigsWindow.listOfString[2] = "\u00d4V\u008f\u00ee?\u008f\u00eb\u00e0";
        ConfigsWindow.listOfString_2[1] = "java/lang/Void";
        ConfigsWindow.listOfString_2[6] = "java/lang/Boolean";
        ConfigsWindow.listOfString_2[27] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_416(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_873(byte[] byArray) {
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

    private static String calcString_874(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x610E;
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
            ConfigsWindow.listOfString_1[n2] = ConfigsWindow.calcString_873(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1096(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ConfigsWindow.calcString_874(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1248(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1089(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5947;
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
            ConfigsWindow.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1090(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ConfigsWindow.calcInt_1089(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1249(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1091(long l, long l2) {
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
            case 0 -> 5;
            case 1 -> 26;
            case 2 -> 53;
            case 3 -> 54;
            case 4 -> 57;
            case 5 -> 29;
            case 6 -> 30;
            case 7 -> 2;
            case 8 -> 46;
            case 9 -> 37;
            case 10 -> 49;
            case 11 -> 59;
            case 12 -> 41;
            case 13 -> 62;
            case 14 -> 13;
            case 15 -> 25;
            case 16 -> 44;
            case 17 -> 18;
            case 18 -> 31;
            case 19 -> 58;
            case 20 -> 8;
            case 21 -> 1;
            case 22 -> 38;
            case 23 -> 32;
            case 24 -> 22;
            case 25 -> 9;
            case 26 -> 60;
            case 27 -> 33;
            case 28 -> 42;
            case 29 -> 21;
            case 30 -> 35;
            case 31 -> 15;
            case 32 -> 10;
            case 33 -> 3;
            case 34 -> 23;
            case 35 -> 11;
            case 36 -> 16;
            case 37 -> 36;
            case 38 -> 27;
            case 39 -> 48;
            case 40 -> 24;
            case 41 -> 45;
            case 42 -> 4;
            case 43 -> 50;
            case 44 -> 34;
            case 45 -> 7;
            case 46 -> 40;
            case 47 -> 51;
            case 48 -> 28;
            case 49 -> 19;
            case 50 -> 39;
            case 51 -> 63;
            case 52 -> 20;
            case 53 -> 56;
            case 54 -> 55;
            case 55 -> 61;
            case 56 -> 14;
            case 57 -> 12;
            case 58 -> 47;
            case 59 -> 52;
            case 60 -> 17;
            case 61 -> 0;
            case 62 -> 6;
            default -> 43;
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
        ConfigsWindow.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_887() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001a\t4V\u001e3\u0006\u00136\n\u0004'\u0016\u0010}\u001b\u0000/\u0010\u0015'V\r6\u001cU&\u0011B1\u001c\u00157\u0017\u001bh\u0003\u00126\u000fB\n\u001c\b'.\u0005#\u0002";
        objectArray[1] = Void.TYPE;
        ConfigsWindow.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = " BfO~5<Xd\u0013d!,[/\u0002`)*^uOe-?\\/\u0424";
        objectArray[3] = "\u001a\u0014\u0001PDL\u001a\u0014\u0016\fHC\u0000_\u0016\u0012HV\u0007.DK\u0018";
        objectArray[4] = "%\r\u000b\u0007/o;\u0005\u0011H@h=\r\u0004*hi;";
        objectArray[5] = "g9\u001c\u0001p&l6\rN\u0011(g=\t\u0014";
        objectArray[6] = Boolean.TYPE;
        ConfigsWindow.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "|)|^\u001fA`3~\u0002\u0005Up05\u0013\u0001]v5o^\u0004Yc75\u02f1";
        objectArray[8] = "FXbgjVXPx(\bJ_M";
        objectArray[9] = "].#,\u0002MC&9ceLR=49CJ";
        objectArray[10] = "\u001c\"\u0012\u001c\u0016\u0012\u00008\u0010@\f\u0006\u0010;[Q\b\u000e\u0016>\u0001\u001c\r\n\u0003<[\u03e1";
        objectArray[11] = "F}d>\u0012$Zgfb\b0Jd-s\f8Law>\u043f";
        objectArray[12] = "\u0005~CzFT\u0019dA&\\@\tg\n7XH\u000fbPzUQ\u0003\"Q=\u001aV\u0003b@;C\u000f\u001ceA#\u001au\u000bnF1Pw\u0003iS";
        objectArray[13] = "wt\u0005~(1kn\u0007\"2%{mL36-}h\u0016~;4q(\u0011))0}kL\u0019\r-vb\r'\u0017%vg\u00055(";
        objectArray[14] = "iwO\u001d\u0010(umMA\n<en\u0006P\u000e4ck\\\u001d\u0003-o+NV\u0003)swM\u001d\u00154haGDL\nokL\\\u0015";
        objectArray[15] = "dUc/1[xOas+OhL*b/GnIp/\"^b\tVt0FnUL` EJwM";
        objectArray[16] = "y\u0018&6Z?r\u00177y''a\u0010>0";
        objectArray[17] = "1~PcUp-dR?Od=g\u0019.Kl;bCcFu7\"B$\tr7bS\"P+=cY9Bk*\"{$Tq\u0017xR dj0xR#S";
        objectArray[18] = ")Qr|\u001a{5Kp \u0000o%H;1\u0004g#Ma|\u0001c6O;\u04de";
        objectArray[19] = "\\A\tu\u0006\u0003@[\u000b)\u001c\u0017PX@8\u001b\u0004V\u001d\u00024\u0013\u0011Z]\tu=:\\T";
        objectArray[20] = "F\u0002}R\u0006o3\"v]\u0017 R,}V\u0013z&";
        objectArray[21] = "\u0011[ms2d\rAo/(p\u001dB$>,x\u001bG~s!a\u0017\u0007\u007f4nf\u0017Gn27?\u001dFd)%\u007f\n\u0007I2-s\u0011je34t\u0010]";
        objectArray[22] = "8\u0004^o\u0012\u0018$\u001e\\3\b\f4\u001d\u0017\"\f\u00042\u0018Mo\u0001\u001d>XL(N\u001a>\u0018].\u0017C4\u0019W5\u0005\u0003#Xn(\u000e\t8\u0001z.\u000e\u00192\u0018M";
        objectArray[23] = "P\u0015<\u0004TnL\u000f>XNz\\\fuIJrZ\t/\u0004GkVI.C\blV\t?EQ5\\\b5^CuKI\u0018EKyP$4DR~Q\u0013\u007fkHxW\b)yO\u007fZ";
        objectArray[24] = "O\u001fDC\u0017;S\u0005F\u001f\r/C\u0006\r\u000e\n<ECF\u001b\u0000 TCf\u001b\u0000 T/V\u001e";
        objectArray[25] = "\u007fK`\u001f3+cQbC)?sR)R-7uWs\u001f .y\u0017rXo)yWc^6pfPbFo\u0012yJsg(;g\u001dD^-+}W";
        objectArray[26] = "Z3:Jf8F)8\u0016|,V*s\u0007x$P/)Ju=\\o;\u0001u9@38Jc$[%2\u0013:\u001fP24\u001eq,W-83}#Q.*";
        objectArray[27] = Double.TYPE;
        ConfigsWindow.listOfString_2[27] = "java/lang/Double";
        objectArray[28] = "R\bULzfN\u0012W\u0010`r^\u0011\u001c\u0001gaXT^\rotT\u0014ULD|Z\u001dW\u0010";
        objectArray[29] = "3\tFz,//\u0013D&6;?\u0010\u000f7239\u0015Uz?*5UG1?.)\tDz=51\u0016@::t=\tFz\u0017.9\u0016s18?.\u001eO7;";
        objectArray[30] = "\r\u001dcJXw\u0011\u0007a\u0016Bc\u0001\u0004*\u0007Fk\u0007\u0001pJKr\u000bAv\u0001Df\u0007\u001d*\u0003Xc\u0012\u0007m\u0007\u0004K%\u001de\u0014Bk\u0001";
        objectArray[31] = "Z3\u001f\\5\u001aF)\u001d\u0000/\u000eV*V\u0011+\u0006P/\f\\&\u001f\\o\r\u001bi\u0018\\/\u001c\u001d0AV.\u0016\u0006\"\u0001Ao\u001b\u001d*\u001fZ/\u001d\u001c3Aw4\f\u0006(\u0001v.\u0015\u0002(\u0001P/\f";
        objectArray[32] = "epk?^={xqp\u0016=ari7\u001f&!Ao;\u0014!lpi;";
        objectArray[33] = "B\u0018Co\"\u0011\\\u0010Y j\u0011F\u001aAgc\n\u0006:Z`\u007f\u0011E\u001cG";
        objectArray[34] = "\fe\u000eI}n\u0010\u007f\f\u0015gz\u0000|G\u0004cr\u0006y\u001dInk\n9\u001c\u000e!^\u000fr\u0004\u0002ao!v\u001a\u0002";
        objectArray[35] = "-\u001aL)ms(U|!/\u007f";
        objectArray[36] = "\u001d\n\n8A~\u0001N\u0002RQj\u0004W\n.+x\u0013\u0001\u0017.Gw\u0003^p";
        objectArray[37] = "KDrn&!\u0015\u0005\".F/r\u0007wyy!\nEy(<BHSr-%:\n]#hF";
        objectArray[38] = ".o8P\u0003B%.=Sz\u04bdE.7W\u001c@(j7\\C$";
        objectArray[39] = "\u0015\u001f`\u0000H$NIe\u00043'BL\f\u0004HpSPhB\u0003.\u0010 0TJ(JMtTAw.";
        objectArray[40] = "izFd'*2,C`\\+6(C!\\?>tM'00.+*";
        objectArray[41] = "b ]xo)t.\f?\u0017q`sz#qdayMDyzvq[9){jo1+,h6bX>wum\u001fN(&\u007fpsA8y\u0018";
        objectArray[42] = "j\nd,/A6Q*sKYw[/z1C`\\T*0\u001cwA0l{B41+}zEv]$m%\"";
        objectArray[43] = "6)\u0017:\u001c=u?\u0017e}\u00df\u000bx\u000b)\r=6,\u000el\u001a\f";
        objectArray[44] = "2BA8L\u00022\u0019J;4\u0015aSO^\u000f\b2^C:ICl\u001d3";
        objectArray[45] = "\u00144v\u0010\u0002J\u001bi>\u001ci\u0386+6l\u0018\u000fIFrl\u0013P-";
        objectArray[46] = "\u0013\fHurV\u001c\u001d\u001c~\u0016\u051e,\u0011\u001e2j\u000fA\u0014\u001ati";
        objectArray[47] = "o\u0019`E$_zB}\u001eYlAmP#YY;R*\u00020L`Oq";
        objectArray[48] = ">\u001d\b/IMj\u0018M8x\u0011\u007f\u0016\u000f6\u0004\u0017y{K>\n\u0016{\nKe\u0001\u0015\u0003";
        objectArray[49] = ".J{F\u001aevNhF\u007fa\"UT\u0018\u0019E.Em\u0019\u007f{2Bt@\u0000b2U,y\u0000v~Nm\u0015\u000ff!)";
        objectArray[50] = "Tv4gV7T-?d.&\u0003l\u0000l^:j+-xH\"\u0007o-s\u0017F";
        objectArray[51] = "\u000e9YC\f\n\u0015yH\u0017k\u0011\u00079bU\u0006\u0006\u000b.SS\u0006j\u000f(X\u0013\u0019\u0003\u0018zX\u001ek\u0015\u0006t]S\u0007\u001a\u0016+:";
        objectArray[52] = "_\u001eUy\r;CZ]\u0013\b/A\u007fBw\n)AICR\u001b/X$D/\u00078[IVp\u000b\"=";
        objectArray[53] = "fN\u001f;'\u000f`H\f8G\flE\u001e)*`=J\n3#\ryJ\u0001lG";
        objectArray[54] = "\fy:U9/\u0010=2?(;\u0012\u000f-[>*\u0003\b)[7<\u0007(#?5m\u0001z1\u0002#;\u001e3@@?g\t?,O/8n";
        objectArray[55] = "&0%\u0014c@)!q\u001f\u0007\u0562\u0019.r\u001e:@zr)Pe";
        objectArray[56] = "9}\u007f\u007f\t\u0015g</?i\u0431\u0000=mh\u0015\u0016cc,8U";
        objectArray[57] = "\n+\u0006\u0003\u0006`\u0001j\u0003\u0000\u007f\u0510a<Y\u0010\u001f\u007fQ2[\u0002O\u0006";
        objectArray[58] = "o\u0006mw0&<JgzH:kF]&$-k\\\u001d{#8`^p?#3?:b+y&zVm;&A";
        objectArray[59] = ";;8<c\u0001/=7yZU-.;\u007fZRl9<|j\\n+l\u00056I%1&=kS<6\\z6\t0(0u&VW";
        objectArray[60] = "zByVk\"f\u0006q<h7t3dX|>~xi\u0007l;aHg\u0005~k\u0018\u0018{Lb9g\u001d2Sg[";
        objectArray[61] = "\u001bd;@\u000eGE%k\u0000n\u0478\"b<\r\tXNm,Rn";
        objectArray[62] = "\r1\u0001S\u0001NY4DD0\u001a\\;|\u0018KMM'\u0018^\u0000\u0013\u000eW@HI\u0015T:\u0004HBJ0";
        objectArray[63] = " B\u000f\u007fa^~\u0003_?\u0001\u047f\u0019\u0000[o>Fs[\rj:";
        objectArray[64] = "!22mup\u007fsb-\u0015\u0489\u0018{6||(w&'`k";
        objectArray[65] = "8\r;'^Kl\b~0o\u0011kk},Q\u000bu\u000f;g\u000fH\u0005P=i\u0012\u0006a\u0016v7Qv>\u0010x*\u001f\u0012x[&ioKc\u00166fR\u001ffS!W";
        objectArray[66] = "\u0001?E0\u0000\\Y;V0eX\r jn\u0003c\r=@o\u0019#\u0001!Dj\\\\\u0018!S2e\\\fmHs\tS\u001c2/";
        objectArray[67] = "\"4>)\u00058xji6t}tux5+duab2tl/}55\u0013?cw8M\u000bi\"jy!\u0004y}\r";
        objectArray[68] = "2C\r\u00079$.VD\f\u0007uQPO\rg a^M\u001f7Y;\u0001\u0019\u0000~i5\u0003\u000bP\u0007";
        objectArray[69] = "\b|W\u0002=GKjW]\\\u01885z\u0016\u0001<\u000f\u0005t\u0014\u0013lv\t{T\n8\u001bM{_U\\\tY!J\u00100\u0006I~-";
        objectArray[70] = "\u0014-,,\u007fSGa&!\u0007O\u0010m\u001dw`R}u6&i\b\u0004u<\u007f;4\u0002}m{{X\rm2\u001c";
        objectArray[71] = "9V\u0000!z\riW\u001c?\u0010\u001f:H1(v\f:D\u0006\n}\u0016*4G)m\u0000f\t\u0013,(\u0017W";
        objectArray[72] = "\\lq;]\rS}%09\u010bc/q{W\bRlg{\bi";
        objectArray[73] = "d$\u000e/F=o=\fp7,`!!)Q/j\";!Q*b0\u0004H\u0006z69\u000fu\\$a&~";
        objectArray[74] = "r/\u001d9H\u0006}>I2,\u03aaMn\u000fo\u0016\u0006)a\u001e;\u001d";
        objectArray[75] = "\n\u001b(R45\u0001Z-QM\u008ea\u0001#@#3\u000e\u0007%S ";
        objectArray[76] = "+S/\u0005\u00134u\u0012\u007fEs\u0420\u0012H~\u0003\u0019=kT:\u000b";
        objectArray[77] = "\r?\u001f\u0017Y_\u0002bW\u001b2\u01292=\u0005\u001fT\\_y\u0005\u0014\u000b8";
        Object[] objectArray2 = objectArray;
        objectArray[78] = "\u007f\u0013\u0017L\u0013N}\u001a\\_)\u000b\u0018A\\@I^(O^R\u0019'r\u0010\nMP\u0017|\u0012\u0018\u001d)";
    }

    private static Class calcClass_789(long l, long l2) {
        Class<?> clazz = null;
        int n = ConfigsWindow.calcInt_1091(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ConfigsWindow.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2367(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2368(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2369(long l, long l2) {
        int n = ConfigsWindow.calcInt_1091(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ConfigsWindow.calcClass_789(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ConfigsWindow.calcClass_789(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ConfigsWindow.calcField_2367(clazz3, string2, clazz2)) != null) {
                    ConfigsWindow.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ConfigsWindow.calcField_2368(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ConfigsWindow.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ConfigsWindow.calcClass_789(384208467935082L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2367(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2368(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2369(long l, long l2) {
        int n = ConfigsWindow.calcInt_1091(l, l2);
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
                clazz3 = ConfigsWindow.calcClass_789(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ConfigsWindow.calcClass_789(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ConfigsWindow.calcMethod_2367(clazz, string, clazz2, n2, classArray2)) != null) {
                        ConfigsWindow.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ConfigsWindow.calcClass_789(384208467935082L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ConfigsWindow.calcMethod_2368(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ConfigsWindow.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ConfigsWindow.calcClass_789(384208467935082L, 0L);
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

    private static MethodHandle calcMethodHandle_789(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == 'L' || c == '$' || c == '\u00fe') {
                field = ConfigsWindow.calcField_2369(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '$' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ConfigsWindow.calcMethod_2369(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1097(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ConfigsWindow.calcMethodHandle_789(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1250(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ConfigsWindow.class, "calcObject_1096", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ConfigsWindow.class, "calcInt_1090", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ConfigsWindow.class, "calcObject_1097", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

