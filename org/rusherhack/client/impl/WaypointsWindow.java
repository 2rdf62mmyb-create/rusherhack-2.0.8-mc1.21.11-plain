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
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ContextActionUtil3;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WaypointUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public final class WaypointsWindow
extends ResizeableWindow {
    private final ListView$Column listViewColumn;
    private final ListView<ContextActionUtil3> listView;
    public static WaypointsWindow waypointsWindow;
    private final ListView$Column listViewColumn_1;
    private final ListView$Column listViewColumn_2;
    private final TabbedView tabbedView;
    private final ArrayList<ContextActionUtil3> arrayList;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public WaypointsWindow() {
        WaypointsWindow waypointsWindow;
        long l = longValue ^ 0x5BAAEB2292CCL;
        WaypointsWindow waypointsWindow2 = iScrollable;
        long cfr_ignored_0 = 0x17B9A6420281BDAAL ^ l;
        super("Waypoints", 460.0, 310.0, 250.0, 100.0);
        waypointsWindow2.arrayList = new ArrayList();
        WaypointsWindow.waypointsWindow = waypointsWindow2;
        try {
            long cfr_ignored_1 = 0x4BAAC5F4813061ADL ^ l;
            long cfr_ignored_2 = 0x4AC34A7B5A390FL ^ l;
            long cfr_ignored_3 = 0x5A5DC5B45AD506F4L ^ l;
            waypointsWindow2.setIcon(new VectorGraphic("rusherhack/graphics/windows/waypoints_window.svg", 64, 64));
            waypointsWindow = waypointsWindow2;
        }
        catch (Exception exception) {
            long cfr_ignored_4 = 0x466AD935FBE894DFL ^ l;
            Object[] objectArray = new Object[3 & 5];
            objectArray[3 ^ 3] = exception;
            JsonConfigurationUtil.CONST_4230.error("Failed to load waypoints window icon", objectArray);
            waypointsWindow = waypointsWindow2;
        }
        waypointsWindow.setMinWidth(200.0);
        waypointsWindow2.setMinHeight(100.0);
        long cfr_ignored_5 = 0x29A5165D483452B0L ^ l;
        WaypointsWindow waypointsWindow3 = waypointsWindow2;
        waypointsWindow2.listView = new ListView<ContextActionUtil3>("Waypoints", (Window)waypointsWindow3, (List<ContextActionUtil3>)waypointsWindow3.arrayList);
        long cfr_ignored_6 = 0x5622A72380EED02AL ^ l;
        waypointsWindow2.listView.getContextMenu().add(new ContextAction("New", () -> {
            long l = longValue ^ 0x754CDF312D86L;
            RusherHackAPI.getWindowManager().popupWindow(new WaypointUtil(this, null));
        }));
        waypointsWindow2.listView.setDeleteCallback(contextActionUtil3 -> {
            long l = longValue ^ 0x24EBCA7329CL;
            JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().removeWaypoint(contextActionUtil3.waypoint);
        });
        WaypointsWindow waypointsWindow4 = waypointsWindow2;
        long cfr_ignored_7 = 0x1FA94AA0029DCCDDL ^ l;
        waypointsWindow4.listViewColumn_1 = waypointsWindow4.listView.addColumn("Name");
        long cfr_ignored_8 = 0x164610BBD937FEA4L ^ l;
        waypointsWindow4.listViewColumn = waypointsWindow4.listView.addColumn("Server");
        long cfr_ignored_9 = 0x6DCB77CE57614422L ^ l;
        waypointsWindow4.listViewColumn_2 = waypointsWindow4.listView.addColumn("Toggled", 0.75);
        long cfr_ignored_10 = 0x38981F7765FC7CB8L ^ l;
        WaypointsWindow waypointsWindow5 = waypointsWindow2;
        IScrollable iScrollable = new ButtonComponent(waypointsWindow5, "Add", () -> {
            long l = longValue ^ 0x2575D5A34AFL;
            RusherHackAPI.getWindowManager().popupWindow(new WaypointUtil(this, null));
        });
        ComboContent comboContent = new ComboContent(waypointsWindow2);
        comboContent.addContent((WindowContent)iScrollable, ComboContent$AnchorSide.RIGHT);
        WaypointsWindow waypointsWindow6 = waypointsWindow2;
        waypointsWindow2.tabbedView = new TabbedView((Window)waypointsWindow2, List.of(waypointsWindow2.listView, comboContent));
        JsonConfigurationUtil.CONST_4221.subscribe(waypointsWindow2);
    }

    @Subscribe
    private void setEventRusherHackPostInit(EventRusherHack$PostInit object) {
        long l = longValue ^ 0x5970FD9B4C68L;
        WaypointsWindow waypointsWindow = object2;
        Object object2 = object;
        object = waypointsWindow;
        ((WaypointsWindow)object).doVoid_1024();
    }

    public void doVoid_1024() {
        block2: {
            long l = longValue ^ 0x7B5168964FDBL;
            WaypointsWindow waypointsWindow = this;
            boolean bl = ResizeableWindowUtil2.isEnabled_1681();
            waypointsWindow.arrayList.clear();
            boolean bl2 = bl;
            Object object = this = JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().getWaypoints().iterator();
            while (object.hasNext()) {
                Waypoint waypoint = (Waypoint)this.next();
                if (!bl2) {
                    object = this;
                    WaypointsWindow waypointsWindow2 = waypointsWindow;
                    waypointsWindow.arrayList.add(new ContextActionUtil3(waypointsWindow2, waypointsWindow2, waypoint));
                    continue;
                }
                break block2;
            }
            waypointsWindow.listView.resort();
        }
    }

    @Override
    public WindowView getRootView() {
        long l = longValue ^ 0x451526D055FBL;
        return this.tabbedView;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        WaypointsWindow.longValue = VectorUtil.calcUtil3_2(-2874964091434525737L, -1042114944889976844L, MethodHandles.lookup().lookupClass()).calcLong_10(17628827755764L);
                        WaypointsWindow.listOfObject = new Object[70];
                        WaypointsWindow.listOfString_2 = new String[70];
                        WaypointsWindow.doVoid_1025();
                        WaypointsWindow.map = new HashMap<K, V>(13);
                        var11 = WaypointsWindow.longValue ^ 106067898081562L;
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
                        var20_3 = new String[9];
                        var18_4 = 0;
                        var17_5 = "_\u0089U^L\u0088\u0080\u008dN\u0019\u00d5\u00edE\b\u00ec\u0090\u00d6\u00f7\u00a1\u00a3@&o  F\u0011]\u00df\u0091\u00b6\u00a7@\u001b\u0081\u0005\u00ecwh\u00e9k!\u00e6\u0091D\\\u00d9\u008eF~!\u0014\u008f\u0089\u00dfl\u00c3C\u00d5\u0010\u0096_\u008a\u00c7\u008e\u00f5l\u0006\u00cc\r\u00e5\u001cd\u00ff\u008f\u00d8\u00a9@+\u0088\u0010h\u008fl\u00a7\u0013\u00f0\\~\u008ci\u0005\u00a1\u001d\u0090;\u0017@\r\u0018\u00b6.\u0005\u00fc2\u0099\u00d6 \u00d9\u001e(J\u0002\u00f8\u00f5\u0019\u00f5\u00d7\u0081\u0099\u00b8F\u00d2\u00a7\u00d7\u00b1\u0013Y\u0001Ho\u00c5=\u00f5>\u0086]\u00ac\u00d7\u00dbB\u00b7v-\u0097\u00fc\t\u0014&\u0080\nS\u00d3\u001e\u00c1\u001a1\u00af\u00ccd\u00ecG\u0010f\u0083\u00f8\u00a3\u0085\u00fb\u00f6\u00b8\u00f36\u00ff\u0006GB\u00a8\u0092 \u00c4\u00a2\u00c3\u00cd\u00a7\u00ad\u00af\u00961A_=l3\u00a0Xas&\u00dd\u00d9\u00c2\u008e\\\u0017\u00e7\u0014\u008c\rlp\u00cd \u00fb\u0011\u00c09\u00ff3\u001a\u009cU\u00bbc\u00f8\u00a6I^\u0001\u00bb\u00fe\u00d4\u00d9\u00d5\u0014g\u00fc?\u00e9-\u00c0\u0002W\u00be\u00c6\u0010\u00ebgv \t*\u00bau\u00ab\u00fd\u00ed^\u00a8\u00a6\u00e2\u00aa";
                        var19_6 = "_\u0089U^L\u0088\u0080\u008dN\u0019\u00d5\u00edE\b\u00ec\u0090\u00d6\u00f7\u00a1\u00a3@&o  F\u0011]\u00df\u0091\u00b6\u00a7@\u001b\u0081\u0005\u00ecwh\u00e9k!\u00e6\u0091D\\\u00d9\u008eF~!\u0014\u008f\u0089\u00dfl\u00c3C\u00d5\u0010\u0096_\u008a\u00c7\u008e\u00f5l\u0006\u00cc\r\u00e5\u001cd\u00ff\u008f\u00d8\u00a9@+\u0088\u0010h\u008fl\u00a7\u0013\u00f0\\~\u008ci\u0005\u00a1\u001d\u0090;\u0017@\r\u0018\u00b6.\u0005\u00fc2\u0099\u00d6 \u00d9\u001e(J\u0002\u00f8\u00f5\u0019\u00f5\u00d7\u0081\u0099\u00b8F\u00d2\u00a7\u00d7\u00b1\u0013Y\u0001Ho\u00c5=\u00f5>\u0086]\u00ac\u00d7\u00dbB\u00b7v-\u0097\u00fc\t\u0014&\u0080\nS\u00d3\u001e\u00c1\u001a1\u00af\u00ccd\u00ecG\u0010f\u0083\u00f8\u00a3\u0085\u00fb\u00f6\u00b8\u00f36\u00ff\u0006GB\u00a8\u0092 \u00c4\u00a2\u00c3\u00cd\u00a7\u00ad\u00af\u00961A_=l3\u00a0Xas&\u00dd\u00d9\u00c2\u008e\\\u0017\u00e7\u0014\u008c\rlp\u00cd \u00fb\u0011\u00c09\u00ff3\u001a\u009cU\u00bbc\u00f8\u00a6I^\u0001\u00bb\u00fe\u00d4\u00d9\u00d5\u0014g\u00fc?\u00e9-\u00c0\u0002W\u00be\u00c6\u0010\u00ebgv \t*\u00bau\u00ab\u00fd\u00ed^\u00a8\u00a6\u00e2\u00aa".length();
                        var16_7 = 80;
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
                            var20_3[var18_4++] = WaypointsWindow.calcString_1036(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "B\u00a5\u00f2\u00927\u00d8\u00cd\u00a1s\t\u0011\u0013m\u00d4K@\u0010\u00be\t\u001c\u00d1\u00baM\u00f9j\"\u008b\u0081\u00ed\n\u001e\u0097D";
                            var19_6 = "B\u00a5\u00f2\u00927\u00d8\u00cd\u00a1s\t\u0011\u0013m\u00d4K@\u0010\u00be\t\u001c\u00d1\u00baM\u00f9j\"\u008b\u0081\u00ed\n\u001e\u0097D".length();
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
                            var20_3[var18_4++] = WaypointsWindow.calcString_1036(var21_9).intern();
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
                WaypointsWindow.listOfString = var20_3;
                WaypointsWindow.listOfString_1 = new String[9];
                WaypointsWindow.map_1 = new HashMap<K, V>(13);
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
                var4_14 = "9)\u00de\u00e54\u00cf!\u00ed\u00e0\u00b2\u00d6\u0018T\u0086G\u0091";
                var5_15 = "9)\u00de\u00e54\u00cf!\u00ed\u00e0\u00b2\u00d6\u0018T\u0086G\u0091".length();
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
        WaypointsWindow.listOfLong = var6_12;
        WaypointsWindow.listOfInteger = new Integer[2];
        WaypointsWindow.listOfString[1] = "^\u00da\u00cb\u00bc\u0080i\u00fdx";
        WaypointsWindow.listOfString[3] = "B!Sg\r]\u00b05";
        WaypointsWindow.listOfString_2[1] = "java/lang/Void";
        WaypointsWindow.listOfString_2[4] = "java/lang/Boolean";
        WaypointsWindow.listOfString_2[22] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_487(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1036(byte[] byArray) {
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

    private static String calcString_1037(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xCF;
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
            WaypointsWindow.listOfString_1[n2] = WaypointsWindow.calcString_1036(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1281(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WaypointsWindow.calcString_1037(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1463(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1276(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7A0;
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
            WaypointsWindow.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1277(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = WaypointsWindow.calcInt_1276(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1464(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1278(long l, long l2) {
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
            case 0 -> 63;
            case 1 -> 11;
            case 2 -> 24;
            case 3 -> 39;
            case 4 -> 54;
            case 5 -> 31;
            case 6 -> 53;
            case 7 -> 12;
            case 8 -> 38;
            case 9 -> 1;
            case 10 -> 56;
            case 11 -> 41;
            case 12 -> 37;
            case 13 -> 10;
            case 14 -> 43;
            case 15 -> 40;
            case 16 -> 22;
            case 17 -> 52;
            case 18 -> 26;
            case 19 -> 49;
            case 20 -> 4;
            case 21 -> 15;
            case 22 -> 47;
            case 23 -> 57;
            case 24 -> 36;
            case 25 -> 42;
            case 26 -> 44;
            case 27 -> 14;
            case 28 -> 7;
            case 29 -> 6;
            case 30 -> 35;
            case 31 -> 28;
            case 32 -> 34;
            case 33 -> 17;
            case 34 -> 27;
            case 35 -> 48;
            case 36 -> 29;
            case 37 -> 51;
            case 38 -> 19;
            case 39 -> 2;
            case 40 -> 25;
            case 41 -> 61;
            case 42 -> 21;
            case 43 -> 18;
            case 44 -> 58;
            case 45 -> 8;
            case 46 -> 46;
            case 47 -> 23;
            case 48 -> 13;
            case 49 -> 55;
            case 50 -> 50;
            case 51 -> 62;
            case 52 -> 5;
            case 53 -> 45;
            case 54 -> 30;
            case 55 -> 59;
            case 56 -> 60;
            case 57 -> 32;
            case 58 -> 33;
            case 59 -> 16;
            case 60 -> 3;
            case 61 -> 9;
            case 62 -> 0;
            default -> 20;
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
        WaypointsWindow.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1025() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00011\u0012\u0015(#\u001d+\u0010I27\r([X6?\u000b-\u0001\u0015;&\u0007m\u0000Rt!\u0007-\u0011T-x\u0018*\u0010Lt\u001a\u00070\u0001m33\u0019";
        objectArray[1] = Void.TYPE;
        WaypointsWindow.listOfString_2[1] = "java/lang/Void";
        objectArray[2] = "Y*rU%RG\"h\u001aJUA*}xbTG";
        objectArray[3] = "\u0003'\u0005$@G\b(\u0014k!I\u0003#\u00101";
        objectArray[4] = Boolean.TYPE;
        WaypointsWindow.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "\"&pO\u0002J><r\u0013\u0018^.?9\u0002\u001cV(:cO\u0019R=89\u0572";
        objectArray[6] = ">\u001a?I,a \u0012%\u0006K`1\t(\\mf";
        objectArray[7] = "\u0013S\u0016F\u0004%\r[\f\tf9\nF";
        objectArray[8] = "eVT{\u001d\u0004yLV'\u0007\u0010iO\u001d6\u0003\u0018oJG{\u0006\u001czH\u001d\u0562";
        objectArray[9] = "k\u001e2NTxw\u00040\u0012Nlg\u0007{\u0003Jda\u0002!N\u0479";
        objectArray[10] = "\u00026H\u00017P\u001e,J]-D\u000e/\u0001L)L\b*[\u0001,H\u001d(\u0001\u03fc";
        objectArray[11] = "\u0013>\b1O@\u0013>\u001fmCO\tu\u001fsCZ\u000e\u0004M*\u0013";
        objectArray[12] = "ub\\oQWix^3KCy{\u0015\"OK\u007f~OoBRs>H8PV\u007f}\u0015\btKttT6nCtq\\$Q";
        objectArray[13] = "s!d{' o;f'=4\u007f8-69<y=w{4%u}e04!i!f{\"<r7l\"{\u0002u=g:\"";
        objectArray[14] = "\u000bA\u0010`|[\u0017[\u0012<fO\u0007XY-bG\u0001]\u0003`o^\r\u001d%;}F\u0001A?/mE%c>";
        objectArray[15] = "O\u0015\n\u0002jmS\u000f\b^pyC\fCOwjEI\u0001C\u007f\u007fI\t\n\u0002QTO\u0000";
        objectArray[16] = "\b<s\u0013\u0012t\u00033b\\ol\u00104k\u0015";
        objectArray[17] = "\fi[\u0017IYyIP\u0018X\u0016\u0018G[\u0013\\Ll";
        objectArray[18] = "JlhUZ\u0012Vvj\t@\u0006Fu!\u0018D\u000e@p{UI\u0017L0z\u0012\u0006\u0010Lpk\u0014_IFqa\u000fM\tQ0L\u0014E\u0005J]`\u0015\\\u0002Kj";
        objectArray[19] = "#iIkmJ?sK7w^/p\u0000&sV)uZk~O%5[,1H%uJ*h\u0011/t@1zQ85y,q[#lm*qK)uZ";
        objectArray[20] = "4\u0010V-AK(\nTq[_8\t\u001f`_W>\fE-RN2LDj\u001dI2\fUlD\u00108\r_wVP/Lrl^\\4!^mG[5\u0016\u0015B]]3\rCPZZ>";
        objectArray[21] = "*\u0011\u007f0F;6\u000b}l\\/&\b6}[< M}hQ 1M]hQ 1!mm";
        objectArray[22] = Double.TYPE;
        WaypointsWindow.listOfString_2[22] = "java/lang/Double";
        objectArray[23] = "W<X~A\\K&Z\"[H[%\u00113_@] K~RYQ`J9\u001d^Q [?D\u0007N'Z'\u001deQ=K\u0006ZLOj|?_\\U ";
        objectArray[24] = "\u001b\u001f6W_%\u0007\u00054\u000bE1\u0017\u0006\u007f\u001aA9\u0011\u0003%WL \u001dC7\u001cL$\u0001\u001f4WZ9\u001a\t>\u000e\u0003\u0002\u0011\u001e8\u0003H1\u0016\u00014.D>\u0010\u0002&";
        objectArray[25] = "j\u0007w=:qv\u001dua ef\u001e>p'v`[||/cl\u001bw=\u0004kb\u0012ua";
        objectArray[26] = "\u0015\r\u0007g*%\t\u0017\u0005;01\u0019\u0014N*49\u001f\u0011\u0014g9 \u0013Q\u0012,64\u001f\rN.*1\n\u0017\t*v\u0019=\r\u0001909\u0019";
        objectArray[27] = "l\f#y\"rp\u0016!%8f`\u0015j4?ufP'8=jb\u0010 y1ud\u000b)2>s--0%9id=%'$rq\u001b";
        objectArray[28] = ")C\u0006\u007fN67K\u001c0\u00066-A\u0004w\u000f-ma\u001fp\u00136.G\u0002";
        objectArray[29] = "\b\u00134f*7\u0014\t6:0#\u0004\n}+4+\u0002\u000f'f92\u000eO!-6&\u0002\u0013}\f*#\u0010,<,=";
        objectArray[30] = " ush\u00169<oq4\f-,l:%\b%*i`h\u0005<&)g?\u00178*j:1\u00055?h}(\u0010b\u0018fm6\u000b%!s";
        objectArray[31] = "mJ{&;0qPyz!$aS2k%,gVh& (rT2\u04b5";
        objectArray[32] = "H9}`F#T#\u007f<\\7D 4-X?B%n`U&Neo'\u001a!N%~!CxQ\"\u007f9\u001a\u0002F)x+P\u0000N.m";
        objectArray[33] = "-\u0016t)~OsB7U4ZmN0)N\u000e+\u0015/3.\u0007tN8U";
        objectArray[34] = "\u000f5P\"X\u001e\r,G<2\u0013Z'.f\r\b[!\u0013#YFNK\u0015g\b\nGz\u0015?]\u00116";
        objectArray[35] = "\u0011[ !\u0005\u0007\u0013B7?o\bLH7%oZ\u0015\u0019;9\u000fSJB,_";
        objectArray[36] = "+\u0007Hd\u001f\u0007tFNf.\u0003yz\u0015=\\\t}GPi\u0012\u001c\u0017@\u0010pC\u000e*\u0005D>Vd+\u0007Hd\u001f\u0007tFNf.";
        objectArray[37] = "Vj\u001a88wQi[wEdV?*/#qW5\u001dH)j\u0005:\u0001q}h]=a$;3J4\b!'0BSXuyh\\3Q*\"\u007f:";
        objectArray[38] = "\u0003\u0018Cff4\u0003\u000eY>\u0006&\u0013\nHn|<\u0004\r3?9/\u0003\n\u000ezma\u0016`\n8:8\b\u0000\u0003ga/n";
        objectArray[39] = "@#ZbL\u000f\u001ew\u0019\u001e\u0015\u001b\u0017W\u0003z\u0001\u0012\u001d\u001c\u000ew\fO\u0018\"\u0016oA\u0005{r\b#\u0004\u0013\u0007}\u0014o\u0012w\u0014|Xo\u001d\n\u0016}\u0005\"|";
        objectArray[40] = "le0\\\u000fb`t5^}\u007f<\u007f2\u001b\u0010Z8k-\u0002\u001cc-\u001a1]Ay5e>\u0004\u0011oQ#hY\u0018c1*7\u0002\u000f\u0005";
        objectArray[41] = "QO4)\r\u001c\\Ml-|\u000b\u0000PySFR\u001fMon\u0003\u0006QX\u0005";
        objectArray[42] = "VZ(3\u0017XP\n),u\u050ah[=8N]\tY\u007f*E";
        objectArray[43] = "n07=~Vk,45\u0019eC\u0001I\u0011\u0019S|py*pV`sq";
        objectArray[44] = "._Ar\u0014>~[U.x\u051b\u0015\u001c_)E*mL[=\u0019";
        objectArray[45] = "U\u0000\u000b\u000eg \u0005\u0004\u001fR\u000b\u03a7n\u001d\u0015N:i\u001e\u0016\u001dVi";
        objectArray[46] = "\u0003r<eX@\\3:giBCb!j\u0015DE\u000fglXYN~jn\u0000]?";
        objectArray[47] = "|\u007f%\f\u0014Tme3TfN~y\u0006\u000e\u0000jri?\u000ff[\u007f8;\u000b\u001aTct-o_\b/`%\u000fVWtwC";
        objectArray[48] = "\u0003[r#x%\u000fJw!\n-SXHs{:YEqfqB\u0002Yp|;!]\u0018v~\n";
        objectArray[49] = "\u0004W \b,v\u001e\f7\u001dP?fW\"\u001fhpXO:R\"\u0013\fT;W3-\u0014Lv\u001dP";
        objectArray[50] = "\u0019aa*ts\u0014c9.\u0005bLu\u0016=u~%5kjus\u001453?n\u0002";
        objectArray[51] = "J\u001c\u001a\u0017WH\u0014HYk\u001c]\roI\u000f\nL\u001chM\u000f\u0003Z\u0018HGk\u0005V\u001cQYSV\u0001\u001cZ$RZ\f\u0014ED[\u0005W\u0003#";
        objectArray[52] = "e_\u001avd2}_D}\u0005\u0480\u0001YC.y'~V\u001a~o";
        objectArray[53] = "x%\u001dV>\u001c~u\u001cI\\\u0524F)\nV?\u0002/)\u001cLg";
        objectArray[54] = "&\u001c\u0015o\u00121\u007f\u0004\u0001a(<5\u0017\u0002w(;&\u001d]n\u0016#>P\u0017\rCot\u0007\u001fdP3/\u0000e4\u0015m*\u000b\u0005=J6=m";
        objectArray[55] = "ZwR~nE\nsF\"\u0002\u0112a4\u000b}~\r\u0019j_>";
        objectArray[56] = "T\u007f^\u0019\u000e<\u0004{JEb\u0155o>\u0005\u0018\u0007\"\u000f7ZC\u0010D";
        objectArray[57] = "M[x'lr\u0013\u000f;[5f\u001a/!?!o\u0010d,2,2\u0015Z4*axv\u000b&g-k\u000b\t':`\n";
        objectArray[58] = "\u0019d~L2ZF%xN\u0003PIu\u0019\u0010<KHs$Uh\u0005]\u0019\"\u00119IT(\"IlR%";
        objectArray[59] = "\u0010VC36\u001a\u0001LUkD\u0000\u0012P`1\";\u0012MJ08{\u0011@\u0018( \u0007\u001e\\T>DBB\u0010@6$K\u001dKWP";
        objectArray[60] = "rB\u0016\u001czUsP\u001b\u0011GC%Q\u0006\u0015\u0018Z$E\u001c\u0012G\n~\u0010\u000bQ)W!I\u0011m~\u0006~L\u001d\rwY%[{";
        objectArray[61] = "iEg\u00100`9AsL\\\u012eR\u0004\u007fS\"r6\u0006fD<";
        objectArray[62] = "\u0005#K\u0001\u000f\u0002X|\u0012\u001b3\u0017Yc3\u001aT\n4~\u001eAU\u0005_sI\u000fOl\r\"N\u0014U\f\u0004}\u0015\u00033";
        objectArray[63] = "\u0003\b\u0000\u00063uW\nX\u0001S#\u0002\u0013t\b50\u0002\u001fC*>*\u0012o\u0003\u00124*^\f\\S2(o";
        objectArray[64] = "\u0005\u001a(x\u0002k\u0001A#k9d\u0001_\u001bu_g\u000b\\\u0001}_b\u0003N>\u0014\t`\u0001Ryz\br\f_D";
        objectArray[65] = "vqQtRNp!Pk0\u03f8H._k@R6(\u000fj_";
        objectArray[66] = "(-B\u0004=K.}C\u001b_\u01c3\u0016qR\u0011fGq}C\u0014d5";
        objectArray[67] = ")7\u0003\t!qp|CG\u001f\u015a\u00167CCo:'7\u001b\u0016tK";
        objectArray[68] = "4Ehs0A/\u0015}gR\\WDsgj\u0013i\\k* p=Gj/1N%_'eR";
        Object[] objectArray2 = objectArray;
        objectArray[69] = "Z1wpW\u0002\n5c,;\u0017avt,UD\u0005)i!Zz^,p#\u0005\u001e\u00011},;";
    }

    private static Class calcClass_917(long l, long l2) {
        Class<?> clazz = null;
        int n = WaypointsWindow.calcInt_1278(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WaypointsWindow.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2751(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2752(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2753(long l, long l2) {
        int n = WaypointsWindow.calcInt_1278(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WaypointsWindow.calcClass_917(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WaypointsWindow.calcClass_917(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WaypointsWindow.calcField_2751(clazz3, string2, clazz2)) != null) {
                    WaypointsWindow.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WaypointsWindow.calcField_2752(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WaypointsWindow.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WaypointsWindow.calcClass_917(225641578419817L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2751(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2752(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2753(long l, long l2) {
        int n = WaypointsWindow.calcInt_1278(l, l2);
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
                clazz3 = WaypointsWindow.calcClass_917(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WaypointsWindow.calcClass_917(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WaypointsWindow.calcMethod_2751(clazz, string, clazz2, n2, classArray2)) != null) {
                        WaypointsWindow.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WaypointsWindow.calcClass_917(225641578419817L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WaypointsWindow.calcMethod_2752(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WaypointsWindow.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WaypointsWindow.calcClass_917(225641578419817L, 0L);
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

    private static MethodHandle calcMethodHandle_917(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'Z' || c == '\u00e2' || c == 'X' || c == 'v') {
                field = WaypointsWindow.calcField_2753(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'Z' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'X' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WaypointsWindow.calcMethod_2753(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1282(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WaypointsWindow.calcMethodHandle_917(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1465(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WaypointsWindow.class, "calcObject_1281", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WaypointsWindow.class, "calcInt_1277", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(WaypointsWindow.class, "calcObject_1282", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

