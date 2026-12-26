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
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.SimpleView$Alignment;
import org.rusherhack.client.api.ui.window.view.SimpleView$VerticalAlignment;
import org.rusherhack.client.api.ui.window.view.SplitView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ListItemContentUtil2;
import org.rusherhack.client.impl.ListSettingUtil3;
import org.rusherhack.client.impl.ListSettingUtil4;
import org.rusherhack.client.impl.ListViewUtil;
import org.rusherhack.client.impl.ListViewUtil4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ListSettingUtil2
extends ResizeableWindow {
    private final List<ListSettingUtil4> list;
    private final ListViewUtil listViewUtil;
    private final List<ListItemContentUtil2> list_1;
    private final ListViewUtil4 listViewUtil4;
    private static final int CONST_2238;
    private final WindowView windowView;
    public final /* synthetic */ ListSettingUtil3 listSettingUtil3;
    private boolean boolValue;
    private static final int CONST_2242;
    private final TextFieldComponent textFieldComponent;
    private static boolean boolValue_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void onClose() {
        long l = longValue ^ 0x42474BDD6BB1L;
        RusherHackAPI.getWindowManager().closePopup(this);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void tick() {
        block16: {
            block17: {
                block15: {
                    var1_1 = ListSettingUtil2.longValue ^ 1802733291159L;
                    var3_2 = ListSettingUtil2.isEnabled_1253();
                    v0 = var4_3 = this;
                    if (!var3_2) break block16;
                    if (!v0.boolValue) break block17;
                    v1 = var4_3;
                    v1.list.clear();
                    v1.list_1.clear();
                    var7_4 = v1.textFieldComponent.getValue();
                    var5_5 = ((ListSetting)v1.listSettingUtil3.getSetting()).getPossibleElements().iterator();
                    block0: while (true) {
                        v2 = var5_5;
                        while (v2.hasNext()) {
                            block19: {
                                block18: {
                                    var8_7 = var5_5.next();
                                    v3 = var4_3;
                                    this = new ListSettingUtil4(v3, var8_7, v3.listViewUtil4);
                                    v4 = ((ListSetting)var4_3.listSettingUtil3.getSetting()).contains(var8_7);
                                    if (!var3_2) ** GOTO lbl45
                                    if (var3_2) {
                                        if (v4) {
                                            v2 = var5_5;
                                            continue;
                                        }
                                        v5 = var7_4.isBlank();
                                    }
                                    if (!var3_2) break block18;
                                    if (!v5) break block19;
                                    v5 = var4_3.list.add((ListSettingUtil4)this);
                                }
                                if (var3_2) continue block0;
                            }
                            var6_6 = var4_3.listViewUtil4.getColumns().iterator();
                            block2: while (true) {
                                if (!var6_6.hasNext()) continue block0;
                                var9_8 = var6_6.next();
                                do {
                                    if (!this.getAsString(var9_8).toLowerCase().contains(var7_4.toLowerCase())) continue block2;
                                    var4_3.list.add((ListSettingUtil4)this);
                                } while (!var3_2);
                                break;
                            }
                            if (!var3_2) break block0;
                            continue block0;
                        }
                        break;
                    }
                    var5_5 = ((ListSetting)var4_3.listSettingUtil3.getSetting()).iterator();
                    block4: while (true) {
                        v4 = var5_5.hasNext();
lbl45:
                        // 2 sources

                        if (!v4) break;
                        var8_7 = var5_5.next();
                        v6 = var4_3;
                        this = new ListItemContentUtil2(v6, var8_7, v6.listViewUtil);
                        v7 = var7_4.isBlank();
                        if (!var3_2) continue;
                        v8 = (int)v7;
                        v9 = var4_3;
                        if (var3_2) {
                            if (v8 != 0) {
                                v7 = v9.list_1.add((ListItemContentUtil2)this);
                                continue;
                            }
                            var6_6 = v9.listViewUtil.getColumns().iterator();
                            block5: while (true) {
                                if (!var6_6.hasNext()) continue block4;
                                var9_8 = var6_6.next();
                                do {
                                    if (!this.getAsString(var9_8).toLowerCase().contains(var7_4.toLowerCase())) continue block5;
                                    var4_3.list_1.add((ListItemContentUtil2)this);
                                } while (!var3_2);
                                break;
                            }
                            if (!var3_2) break;
                            continue;
                        }
                        break block15;
                        break;
                    }
                    v9 = var4_3;
                    v8 = 3 >> 2;
                    v10 = var4_3;
                    v10.listViewUtil4.resort();
                    v10.listViewUtil.resort();
                }
                v9.boolValue = v8;
            }
            v0 = var4_3;
        }
        super.tick();
    }

    public ListSettingUtil2(ListSettingUtil3 iClickable) {
        long l = longValue ^ 0x717F6AA7BCF0L;
        ListSettingUtil2 listSettingUtil2 = iScrollable2;
        boolean bl = ListSettingUtil2.isEnabled_1252();
        listSettingUtil2.listSettingUtil3 = iClickable;
        super(((ListSetting)ListSettingUtil3.calcSetting_1(iClickable)).getDisplayString(), (float)Globals.Minecraft.method_22683().method_4486() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0f - 275.0f, (float)Globals.Minecraft.method_22683().method_4502() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0f - 200.0f, 550.0, 400.0);
        boolean bl2 = bl;
        listSettingUtil2.boolValue = 3 >> 1;
        ListSettingUtil2 listSettingUtil22 = listSettingUtil2;
        listSettingUtil2.list = Collections.synchronizedList(new ArrayList());
        ListSettingUtil2 listSettingUtil23 = listSettingUtil2;
        listSettingUtil22.list_1 = Collections.synchronizedList(new ArrayList());
        ListSettingUtil2 listSettingUtil24 = listSettingUtil2;
        long cfr_ignored_0 = 0x38DC8B7F2C7F2CA2L ^ l;
        ListSettingUtil2 listSettingUtil25 = listSettingUtil2;
        listSettingUtil2.listViewUtil4 = new ListViewUtil4(listSettingUtil25, "Possible Elements", listSettingUtil25, listSettingUtil25.list);
        ListSettingUtil2 listSettingUtil26 = listSettingUtil2;
        long cfr_ignored_1 = 0x1B0F1643BAC44DA7L ^ l;
        ListSettingUtil2 listSettingUtil27 = listSettingUtil2;
        listSettingUtil2.listViewUtil = new ListViewUtil(listSettingUtil27, "Elements", listSettingUtil27, listSettingUtil27.list_1);
        ListSettingUtil2 listSettingUtil28 = listSettingUtil2;
        long cfr_ignored_2 = 0x4B29719E827BDFB3L ^ l;
        listSettingUtil2.textFieldComponent = new TextFieldComponent(listSettingUtil2, "Search", 100.0);
        listSettingUtil2.textFieldComponent.getTextField().setConsumer(object -> {
            long l = longValue ^ 0x6DE5D8F6B5BBL;
            ListSettingUtil2 listSettingUtil2 = object2;
            Object object2 = object;
            object = listSettingUtil2;
            ((ListSettingUtil2)object).boolValue = 3 >> 1;
        });
        iClickable = new ComboContent(listSettingUtil2);
        ((ComboContent)iClickable).addContent(listSettingUtil2.textFieldComponent);
        SimpleView simpleView = new SimpleView(listSettingUtil2, new ArrayList());
        simpleView.setAlignment(SimpleView$Alignment.CENTER);
        simpleView.setVerticalAlignment(SimpleView$VerticalAlignment.CENTER);
        ListSettingUtil2 listSettingUtil29 = listSettingUtil2;
        IScrollable iScrollable2 = new ButtonComponent(listSettingUtil29, ">", () -> {
            long l = longValue ^ 0x2100E2265300L;
            ((ListSettingUtil4)this.listViewUtil4.getSelectedItem()).onDoubleClick();
        });
        ((ButtonComponent)iScrollable2).setPredicate(iScrollable -> {
            long l = longValue ^ 0x53461388F044L;
            ListSettingUtil2 listSettingUtil2 = iScrollable2;
            IScrollable iScrollable2 = iScrollable;
            iScrollable = listSettingUtil2;
            if (((ListSettingUtil2)iScrollable).listViewUtil4.getSelectedItem() != null) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ListSettingUtil2 listSettingUtil210 = listSettingUtil2;
        ButtonComponent buttonComponent = new ButtonComponent(listSettingUtil210, "<", () -> {
            long l = longValue ^ 0x5E84A4A81ACCL;
            ((ListItemContentUtil2)this.listViewUtil.getSelectedItem()).onDoubleClick();
        });
        buttonComponent.setPredicate(iScrollable -> {
            long l = longValue ^ 0x45C9A4AF8BCL;
            ListSettingUtil2 listSettingUtil2 = iScrollable2;
            IScrollable iScrollable2 = iScrollable;
            iScrollable = listSettingUtil2;
            if (((ListSettingUtil2)iScrollable).listViewUtil.getSelectedItem() != null) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        SimpleView simpleView2 = simpleView;
        simpleView2.add((WindowContent)iScrollable2);
        simpleView2.add(buttonComponent);
        iScrollable2 = new SimpleView(listSettingUtil2, new ArrayList());
        long cfr_ignored_3 = 0x78113A427A4ED342L ^ l;
        ListSettingUtil2 listSettingUtil211 = listSettingUtil2;
        SplitView splitView = new SplitView("split", listSettingUtil211, listSettingUtil211.listViewUtil4, simpleView, 20.0, listSettingUtil2.listViewUtil);
        IScrollable iScrollable3 = iScrollable2;
        ((WindowView)iScrollable3).add((WindowContent)iClickable);
        ((WindowView)iScrollable3).add(splitView);
        ComboContent comboContent = new ComboContent(listSettingUtil2);
        ListSettingUtil2 listSettingUtil212 = listSettingUtil2;
        comboContent.addContent(listSettingUtil212.listViewUtil4, ComboContent$AnchorSide.LEFT);
        comboContent.addContent(listSettingUtil212.listViewUtil, ComboContent$AnchorSide.RIGHT);
        ListSettingUtil2 listSettingUtil213 = listSettingUtil2;
        listSettingUtil2.windowView = new TabbedView((Window)listSettingUtil2, (List<WindowContent>)List.of(iScrollable2));
        if (bl2) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    @Override
    public WindowView getRootView() {
        long l = longValue ^ 0x61AFFE383716L;
        return this.windowView;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        boolean bl2 = bl;
        ListSettingUtil2 listSettingUtil2 = this;
        return (3 ^ 3) != 0;
    }

    public static void setBool_29(boolean bl) {
        boolValue_1 = bl;
    }

    public static boolean isEnabled_1252() {
        return boolValue_1;
    }

    public static boolean isEnabled_1253() {
        boolean bl = ListSettingUtil2.isEnabled_1252();
        return !bl;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        ListSettingUtil2.longValue = VectorUtil.calcUtil3_2(2106517604692780876L, 940912310090050279L, MethodHandles.lookup().lookupClass()).calcLong_10(59192365782178L);
                        var20 = ListSettingUtil2.longValue ^ 32830420096738L;
                        ListSettingUtil2.listOfObject = new Object[93];
                        ListSettingUtil2.listOfString_2 = new String[93];
                        ListSettingUtil2.doVoid_620();
                        ListSettingUtil2.map = new HashMap<K, V>(13);
                        ListSettingUtil2.setBool_29(false);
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
                        var15_5 = "\u00a0\u0001\u0000\u00ea~)\u00be\u00e1[bx\u00ac\u0091\u00f7Y\"c8\u00b8\u008d>\u00e0/\u00f7D\fDo\u00f1.4^_\u00b2\u00f7u9\u00ae\u00f9M b\u00ea\u00f0I\u00e3\u00a5\u00ed\u00a4\u00abVu#\u00f0\u00c7\u0010U\u00f7MOm\u00e7t\u00eb\u00a8\u00bf\u009f1?\u00a0sh\u00e6";
                        var17_6 = "\u00a0\u0001\u0000\u00ea~)\u00be\u00e1[bx\u00ac\u0091\u00f7Y\"c8\u00b8\u008d>\u00e0/\u00f7D\fDo\u00f1.4^_\u00b2\u00f7u9\u00ae\u00f9M b\u00ea\u00f0I\u00e3\u00a5\u00ed\u00a4\u00abVu#\u00f0\u00c7\u0010U\u00f7MOm\u00e7t\u00eb\u00a8\u00bf\u009f1?\u00a0sh\u00e6".length();
                        var14_7 = 40;
                        var13_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ListSettingUtil2.calcString_524(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00c5\u0011\u008b\u00c2k\u00d9+\u00fdi\u0013\u0098R\u0010\u00fa$\u009b\u0010\u007f\u00f6Cq4\u00f8{\u00bb|\u009f\u0088r!I\u00840";
                            var17_6 = "\u00c5\u0011\u008b\u00c2k\u00d9+\u00fdi\u0013\u0098R\u0010\u00fa$\u009b\u0010\u007f\u00f6Cq4\u00f8{\u00bb|\u009f\u0088r!I\u00840".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl38:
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
lbl43:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = ListSettingUtil2.calcString_524(var19_9).intern();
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
lbl55:
                        // 1 sources

                        ** continue;
                    }
                }
                ListSettingUtil2.listOfString = var18_3;
                ListSettingUtil2.listOfString_1 = new String[4];
                var1_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var2_11 = 1; var2_11 < 8; ++var2_11) {
                    v9 = v9;
                    v9[var2_11] = (byte)(var20 << var2_11 * 8 >>> 56);
                }
                var1_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var0_12 = new long[2];
                var4_13 = 0;
                var5_14 = "t\u00e2\u0014'\u00b0R\u0015Uz9\u00bdN\u008f\u000f\u000e<";
                var6_15 = "t\u00e2\u0014'\u00b0R\u0015Uz9\u00bdN\u008f\u000f\u000e<".length();
                var3_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var0_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var3_16 < var6_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var5_14.substring(var3_16, var3_16 += 8).getBytes("ISO-8859-1");
            v10 = var4_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var1_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        ListSettingUtil2.CONST_2242 = (int)var0_12[0];
        ListSettingUtil2.CONST_2238 = (int)var0_12[1];
        ListSettingUtil2.listOfString[0] = "\u00d4wn|\u00b9\u00fc=\u0083^\u00c15\u00f9\u0091\u00ae\u00b9\u0097iD\u0099\u00a6\u00d7&\u0092\u00f7";
        ListSettingUtil2.listOfString[1] = "\u00a0.\u00b3\u00fc>\u00ccmy\u00e3y\u00e8\u00997Y\u00c1\u00e5";
        ListSettingUtil2.listOfString[2] = "\u00a6o\u00c6\u0081Wfr\u00df";
        ListSettingUtil2.listOfString_2[1] = "java/lang/Boolean";
        ListSettingUtil2.listOfString_2[8] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_286(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_524(byte[] byArray) {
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

    private static String calcString_525(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7919;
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
            ListSettingUtil2.listOfString_1[n2] = ListSettingUtil2.calcString_524(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_732(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListSettingUtil2.calcString_525(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_824(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_737(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 35;
            case 2 -> 1;
            case 3 -> 45;
            case 4 -> 13;
            case 5 -> 22;
            case 6 -> 48;
            case 7 -> 56;
            case 8 -> 8;
            case 9 -> 15;
            case 10 -> 20;
            case 11 -> 63;
            case 12 -> 4;
            case 13 -> 24;
            case 14 -> 11;
            case 15 -> 33;
            case 16 -> 6;
            case 17 -> 36;
            case 18 -> 40;
            case 19 -> 38;
            case 20 -> 41;
            case 21 -> 61;
            case 22 -> 7;
            case 23 -> 62;
            case 24 -> 29;
            case 25 -> 16;
            case 26 -> 0;
            case 27 -> 12;
            case 28 -> 34;
            case 29 -> 55;
            case 30 -> 32;
            case 31 -> 9;
            case 32 -> 19;
            case 33 -> 5;
            case 34 -> 21;
            case 35 -> 58;
            case 36 -> 46;
            case 37 -> 26;
            case 38 -> 52;
            case 39 -> 50;
            case 40 -> 57;
            case 41 -> 49;
            case 42 -> 39;
            case 43 -> 60;
            case 44 -> 14;
            case 45 -> 23;
            case 46 -> 54;
            case 47 -> 53;
            case 48 -> 18;
            case 49 -> 30;
            case 50 -> 10;
            case 51 -> 47;
            case 52 -> 25;
            case 53 -> 2;
            case 54 -> 51;
            case 55 -> 44;
            case 56 -> 3;
            case 57 -> 42;
            case 58 -> 27;
            case 59 -> 43;
            case 60 -> 37;
            case 61 -> 59;
            case 62 -> 17;
            default -> 28;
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
        ListSettingUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_620() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "7p|u&\u0004+j~)<\u0010;i588\u0018=lou=\u001c(n5\u0278";
        objectArray[1] = Boolean.TYPE;
        ListSettingUtil2.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "Ho_VA\"HoH\nM-R$H\u0014M8UU\u001aM\u001d";
        objectArray[3] = "\u0013\rY\u001a\u0012y\u000f\u0017[F\bm\u001f\u0014\u0010W\fe\u0019\u0011J\u001a\u0001|\u0015QK]N{\u0015\u0011Z[\u0017\"\n\u0016[CN@\u0015\fJb\ti\u000b";
        objectArray[4] = "Y\n\u001c6vdE\u0010\u001ejlpU\u0013U{hxS\u0016\u000f6ea_V\u000eq*f_\u0016\u001fws?U\u0017\u0015la\u007fBV7qwe\u007f\f\u001euG~X\f\u001evp";
        objectArray[5] = "\\Hl\u001f\u0000c@RnC\u001awPQ%R\u001e\u007fVT\u007f\u001f\u001b{CV%K";
        objectArray[6] = "a\u001dz9g|}\u0007xe}hm\u00043ty`k\u0001i9|d~\u00033\u03a5";
        objectArray[7] = "\u000f?R=Z\u001a\u0013%Pa@\u000e\u0003&\u001bpD\u0006\u0005#A=A\u0002\u0010!\u001b\u02a6";
        objectArray[8] = Void.TYPE;
        ListSettingUtil2.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "\u0010B#^\u0015\u0018\fX!\u0002\u000f\f\u001c[j\u0013\u000b\u0004\u001a^0^\u0006\u001d\u0016\u001e7\t\u0014\u0019\u001a]j90\u0004\u0011T+\u0007*\f\u0011Q#\u0015\u0015";
        objectArray[10] = "ZxK\nc\u0011FbIVy\u0005Va\u0002G}\rPdX\np\u0014\\$JAp\u0010@xI\nf\r[nCS?3\\dHKf";
        objectArray[11] = "vs+\u001dm;ji)Aw/zjbPs'|o8\u001d~>p/\u001eFl&|s\u0004R|%XQ\u0005";
        objectArray[12] = "+Q\u0019\fda7K\u001bP~u'HPAz}!M\n\f\u007fy4OP\u04b4";
        objectArray[13] = "whRs\u001a9i`H<x%n}";
        objectArray[14] = "\t\u0007_z4\r\u0015\u001d]&.\u0019\u0005\u001e\u00167*\u0011\u0003\u001bLz'\b\u000f[M=h\u000f\u000f\u001b\\;1V\u0005\u001aV #\u0016\u0012[[;+\b\t\u001b]:2V2\u0010@ \u0000\u0011\u0003\u0019\\\u0017)\u0015\u0016\u001aV1(\f";
        objectArray[15] = "\u0003{\u0018Xn\u007f\bt\t\u0017\u0013g\u001bs\u0000^";
        objectArray[16] = "o|\u001c\rZBqt\u0006B=C`o\u000b\u0018\u001bE";
        objectArray[17] = "E\u0012\u0019lsSN\u001d\b#\u0012]E\u0016\fy";
        objectArray[18] = "k>!C\u0015iw$#\u001f\u000f}g'h\u000e\u000bua\"2C\u000eqt h\u056c";
        objectArray[19] = "{#{SX\bg9y\u000fB\u001cw:2\u001eE\u000fq\u007fo\u0018^\t}?{Sy\u0018`%u\u0013M";
        objectArray[20] = "\u0004fw\n\u0004w\u001anmEim\u0002kd\b^k\u0001i";
        objectArray[21] = "V_IH\u001ajJEK\u0014\u0000~ZF\u0000\u0005\u0007m\\\u0003]\u0003\u001ckPCIH$vJY}\u0003\u001ckPCI";
        objectArray[22] = "bN(h\u00188~T*4\u0002,nWa%\u0006$hR;h\u000b=d\u0012:/D:dR+)\u001dc{U*1D\u0001dO;\u0010\u0003(z\u0018\f)\u00068`R";
        objectArray[23] = "+\u000b|s\u0011\u00137\u0011~/\u000b\u0007'\u00125>\u000f\u000f!\u0017os\n\u000b4\u00155\u0432";
        objectArray[24] = "(C\f8M\u0004#L\u001dw \u0000#P)<\u0012\u001d'L\u0019<";
        objectArray[25] = "X\u0010\u0002nnQD\n\u00002tET\tK#pMR\f\u0011n}T^L\u00104uHDL\n\"vAT\u0016\u0016nHAO\u0016#)yHS";
        objectArray[26] = "w\u001bO2^/i\u0013U}\u0016/s\u0019M:\u001f439V=\u0003/p\u001fK";
        objectArray[27] = "8:=\f\u007f9$ ?Pe-4#tAa%2&.\fl<>f/K#;>&>Mzb!!?U#\u001f>%*Nh\u001a>--";
        objectArray[28] = "A\u0005Q^GE]\u001fS\u0002]QM\u001c\u0018\u0013YYK\u0019B^T@GYC\u0019\u001bGG\u0019R\u001fB\u001eX\u001eS\u0007\u001bcG\u001aF\u001cPfG\u0012ATcU\\\u0003_\u0013T\\o\u001b_\u0017[]K\u0019B";
        objectArray[29] = "gm_?UpyeEp8ja`L=\u000flbbZ";
        objectArray[30] = "s\u0013\u0010\u0014\u0011Ao\t\u0012H\u000bU\u007f\nYY\u000f]y\u000f\u0003\u0014\u0002DuO\u0002SMCu\u000f\u0013U\u0014\u001a\u007f\u000e\u0019N\u0006ZhO4U\u000eVs\"\u0018T\u0017Qr\u0015";
        objectArray[31] = "gT\u0000G\u000e\u0011{N\u0002\u001b\u0014\u0005kMI\n\u0010\rmH\u0013G\u001d\u0014a\b\u0012\u0000R\u0013aH\u0003\u0006\u000bJkI\t\u001d\u0019\n|\b0\u0000\u0012\u0000gQ$\u0006\u0012\u0010mH\u0013";
        objectArray[32] = "\u0010\"\u001e}UQ\f8\u001c!OE\u001c;W0KM\u001a>\r}FT\u0016~\f:\tS\u0016>\u001d<P\n\u001c?\u0017'BJ\u000b~:<JF\u0010\u0013\u0016=SA\u0011$]\u0012IG\u0017?\u000b\u0000N@\u001a";
        objectArray[33] = "j3S\u00148nv)QH\"zf*\u001aY&r`/@\u0014+kloASdll/PU=5s(QMdLl/PU=Ml$C";
        objectArray[34] = "\u0000{G\u0003l2\u001caE_v&\fb\u000eNr.\ngT\u0003\u007f7\u0006'UD00\u0006gDBii\ffNY{)\u001b'CBs7\u0000gECji-|TYq),fM]q)\ngT";
        objectArray[35] = "w\u001c!V=ai\u0014;\u0019uas\u001e#^|z3-%Rw}~\u001c#R";
        objectArray[36] = "aeH<c3}\u007fJ`y'm|\u0001q}/ky[<x+~{\u0001`t(jr]<\u027c";
        objectArray[37] = "\f@M\u001c\\'\u0010ZO@F3\u0000Y\u0004QB;\u0006\\^\u001cO\"\n\u001c_[\u0000%\n\\N]Y|\u0015[OE\u0000\u0001\n_Z^K\u0004\nW]\u0016o>\nUD_K<\u0017";
        objectArray[38] = "\bEl\u001fh\\\u0014_nCrH\u0004\\%Rv@\u0002Y\u007f\u001f{Y\u000e\u0019L]uK\u0006[x";
        objectArray[39] = "%d+\u0016\n[%d<J\u0006T?/<T\u0006A8^l\tW";
        objectArray[40] = "tGpSl?tDrTV9.C6G\u000e52Y5*h 2N \u00120j3\u001dM\u0017371NsW06%$";
        objectArray[41] = "?|gN\u0017yz\u007fcXg~hazH\u001b\u00048\u007fxI\r:x|y]g";
        objectArray[42] = "{w~\u000eHa#?z\u0005'~'{\u0018VCl'\u0007/^@z8m$R\u001cqJ";
        objectArray[43] = "J}Z6$_M6MaYXE0|5#_I'K<\u0010GI#D=4ETL@7(S\u0010)F$`](qG=\"I\u00161D<6#";
        objectArray[44] = " \u0001t\u000b,{+Ws\nQ\u007f*\u0004\u000f\b#/}\u0005n\t l4h2\t4m,Vr\n5yF";
        objectArray[45] = ">7g\\\u000eHf\u007fcWaWb;\u0003\u0000\u0011DA&2\t\r8o=\"\u001c\u0003Jb*b\u0002a";
        objectArray[46] = "Z9\r1\u000eg\\*E?6Iu\u0010 \fl\u0002Z9\r1\u000eg\\*E?";
        objectArray[47] = "j#&M*^x#|3vo=:|Zk\u0010b*4\u000e\u001bVtz%Cd\td2q3";
        objectArray[48] = "'z\u001e\u0011DI*)GG-\\q]\u001b\u0005G_zZ\u0018\u0019FX\u0017,\u0019\u001dVQ)l\u001a\u001cB;";
        objectArray[49] = "7uaE\u0010`;scB-jztt\u0012Ql|\u0019dF\u0010e>#p\u0016\u001dr\u0006";
        objectArray[50] = "RZ`%\u0012K\u0003RxbnRCFc4\u0012TE+s`S]\u0007\u0011g0^J?";
        objectArray[51] = "\u000eL\u0011KM0\u0003\u001fH\u001d$-S[:Y\u007f>DF\u0015M$,WE\u0017D_&CW\u001e\"M#YL\u0001HF/\u0005Gs";
        objectArray[52] = "\u0017c\u0016?\u0006\u0015\u0002{S~z\u0190{&T-K\u0012\u0019.\u0002\"\ntFz\f<\u0010J\u0006y\r(z";
        objectArray[53] = "tt>\u0005\\Ip.9\u001f-S~7\u0019\u0002@Dr (\u0004@(t+~\u001dKUb*\u007f\u0005-\u0015v.:\u0012\u0013Uu/.x";
        objectArray[54] = "<v!\u00068wyu%\u0010Hekl\u0000\u0017,gml6\u0016\tvku[At3;-`\u000b$4v\u0010";
        objectArray[55] = "\\\u0016\u0004gmI\r\u001e\u001c \u0011ZV\u0001\u0001vpWJg\u0016!l\u0000\u000b\u0007Bzs\n1^@u WSV\u0016za1";
        objectArray[56] = "ZI`ifOHI:\u0017\u01b6~[O5w<\u0013]]h*";
        objectArray[57] = "=\u001bQ_\u0014o(\u0003\u0014\u001eh\u050fQ^\u0013MYh3VEB\u0018\u000e";
        objectArray[58] = "ez\u0006\u0006F\u0014 y\u0002\u00106\u00062`7\u001dR\u0014:z\u0007z\u0007\u00050\"A\u0011\u000b\u00032%|";
        objectArray[59] = "2>Uv:~&\u007fF#U\u0262JlX\u007f>5 gT#5G#d^s'-(h\u0002xU";
        objectArray[60] = "%\u001d5V?\u001f`\u001b3AQ\n~;*A;\tu<)]:\u000e\u0018J(Y*\u0007&\n+X>m";
        objectArray[61] = "?\fc\u000fIM-\f9q\u0564|hXc@\u001e\u001e`\u000el\u0001";
        objectArray[62] = "\u001bn:\u00006S\u0010bf\u000bDE\u0015K:\u0014)C9f&\u0006DP\u0013h6\u0019.[\u001f4=k";
        objectArray[63] = "|z[sFtnz\u0001\r\u0156E.\u007f@5\u0018uhs\fs";
        objectArray[64] = "kY=]~5`UaV\f>yr>_j<\u0002\u0001g\\=9`\t1S|_";
        objectArray[65] = "|\u000f\u00159\u0005Nn\u000fOG\u0428\u007f+[\u0015vR\u001d#\r\u001a74";
        objectArray[66] = "DS_D`(VS\u0005:\u01cc\u0019\u001bVZ\u0004lr\u0017PX\u0003";
        objectArray[67] = "?h\u0006{y\u00122\u007fFe\u001b\u001b2n0m}\u001b\"w\u0016p\u001b\u0001n*Br+]\"}\u0018\n&\u0005:i\u00114f\u0006;}{";
        objectArray[68] = "dL\u0012lt\"vLH\u0012\u019d\u0013;I\u0017,xx7O\u0015+";
        objectArray[69] = "7UV\u000e0\u0015,[\t^\u0001T%\u0003ZT{H2\u0004CYmk5\u001eM40C;[\f_<E9\\1\u0005m@jXZ\tkBme";
        objectArray[70] = "\u0013\u001fe\u0017+~\u0006@k\u0018\u001al\u001bO\u0010A|y\u001aE'&~wN\u00186G\u007ft\rQ[\u001b\u007f`\fIe[|a\u0018#";
        objectArray[71] = "Y\u00058\u000ep\fLZ6\u0001A\u001eQUMX'\u000bP_z?%\u0005\u0004\u0002k^$\u0006GK\u0006Zp\u001dY[<]zN]9;Z$\fW\u0007{Y%\u0018=";
        objectArray[72] = "\u001995Tm%\u000b9o*\u0539\u0014F g\u001b3d\u001ehc\u0010";
        objectArray[73] = "8\u0005S:|\n,U^-DV?H\u0012T/\u000e/\tT4{U0\u0003n";
        objectArray[74] = "^\u0010Eq2\rY\u001a\u0016uPmznoIPR\nKKwjU\u0000\u0018O";
        objectArray[75] = "h}Bxyn>rF6\u001a\u050a\u0003a\u0005vb/bt\u001d3#S";
        objectArray[76] = "\u0002U:`3.\u0000T{u\u000f \u0013U1ys&\u00158!-2/W\u00025}?8o";
        objectArray[77] = "[Ako\u000fiIA1\u0011\u0112X\f\u0015k X:\u0004Cda>ePMz{\u0000%SLn\u0011";
        objectArray[78] = ":y,8bS.)!/Z\t9?W;*\u0015P},<k\u000f2uz3*i";
        objectArray[79] = "vR\f\u0019\n$zT\u000e\u001e7$#S\n]7r\"[\u0018M\t2!Z\f'";
        objectArray[80] = "\"F)[.\"0Fs%\u0127\u0013u\u0012)\u0014yq}D&U\u001f";
        objectArray[81] = "TVAezoAFDh\u001fJajeJE\u0001TVAezoAFDh";
        objectArray[82] = "|V\u0019K(lpP\u001bL\u0015n!Vv\u001e+z|\u0000\u0016Jpev:OH\u007f6+XG\u001epwM";
        objectArray[83] = "fIOk]EaC\u001co?;N6y\u000fZNi\u001cG5]D:\u0018";
        objectArray[84] = "\b9Qm-s\u0004?Sj\u0010\u007fWUUmm)\u00035\u00016r#9dR<.%RhT>)\u0018";
        objectArray[85] = "BB\u0003L}&PBY2\u01d2\u0017JB\u0012U1zA\u0014\u0015T";
        objectArray[86] = "99h\"a@254)\u0013A7>s rL+Xopt\u0011>?a9/LPa2#\"L2id,c*";
        objectArray[87] = "z|\u001cs\u001f$.;\u001e(\"6'=>rD5->$zD0%,\u001b\u0013\u001c:w8[~\u001c9u?a";
        objectArray[88] = "<l&F:\fyj QT\u0011lz\u0017W\u000f\u0002{g8CT\u0010hd:J/\u001a|v3,=\u001ffm,F6\u0013:f^";
        objectArray[89] = "],jrKL\f$r57[]!KmLOQ7wgzP]8~lKO00~{G\b_2\u007f:R4";
        objectArray[90] = "j\u001e\u001ax\u001e\u007f.\u001c\u0004v`uxs\u0019x\u001et+\rRu\u0005~";
        objectArray[91] = "\u00061\bC3\"\u0001z\u001f\u0014N%\t|9I/1\u0002e\u001dK2^\u001cz\bO+0\tj\rBNc\u0001e\u000bGp#\u0002d\u001f-";
        Object[] objectArray2 = objectArray;
        objectArray[92] = "Te\\\u0000.dFe\u0006~\u00efU\u0001p\u000e\u0019t0GjVF";
    }

    private static Class calcClass_548(long l, long l2) {
        Class<?> clazz = null;
        int n = ListSettingUtil2.calcInt_737(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListSettingUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1644(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1645(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1646(long l, long l2) {
        int n = ListSettingUtil2.calcInt_737(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ListSettingUtil2.calcClass_548(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListSettingUtil2.calcClass_548(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListSettingUtil2.calcField_1644(clazz3, string2, clazz2)) != null) {
                    ListSettingUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListSettingUtil2.calcField_1645(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListSettingUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListSettingUtil2.calcClass_548(1238016805271247L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1644(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1645(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1646(long l, long l2) {
        int n = ListSettingUtil2.calcInt_737(l, l2);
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
                clazz3 = ListSettingUtil2.calcClass_548(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListSettingUtil2.calcClass_548(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListSettingUtil2.calcMethod_1644(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListSettingUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListSettingUtil2.calcClass_548(1238016805271247L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListSettingUtil2.calcMethod_1645(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListSettingUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListSettingUtil2.calcClass_548(1238016805271247L, 0L);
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

    private static MethodHandle calcMethodHandle_548(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cf' || c == '\u00db' || c == 's' || c == '\u00c5') {
                field = ListSettingUtil2.calcField_1646(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00db' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 's' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListSettingUtil2.calcMethod_1646(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'E' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_733(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListSettingUtil2.calcMethodHandle_548(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_825(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListSettingUtil2.class, "calcObject_732", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListSettingUtil2.class, "calcObject_733", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

