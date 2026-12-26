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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ListItemContentUtil;
import org.rusherhack.client.impl.POPUPWindow;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ResizeableWindowUtil3
extends ResizeableWindow {
    private final List<WindowContent> list;
    private final ScrollableView scrollableView;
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
        long l = longValue ^ 0x72001454851AL;
        return this.scrollableView;
    }

    public ResizeableWindowUtil3(String object, double d, double d2) {
        long l = longValue ^ 0x61EE4AC4B373L;
        ResizeableWindowUtil3 resizeableWindowUtil3 = arrayList;
        ArrayList<ContextAction> arrayList = object;
        Object object2 = object = resizeableWindowUtil3;
        ((ResizeableWindow)object2)((String)((Object)arrayList), d, d2);
        Object object3 = object;
        ((ResizeableWindowUtil3)object2).list = new ArrayList<WindowContent>();
        Object object4 = object;
        Object object5 = object;
        ((ResizeableWindowUtil3)object3).scrollableView = new ScrollableView((Window)object5, ((ResizeableWindowUtil3)object5).list);
        long cfr_ignored_0 = 0x70B5BF8F91201FCL ^ l;
        long cfr_ignored_1 = 0x2977CAFBD8201830L ^ l;
        ((ResizeableWindowUtil3)object2).scrollableView.setContextMenu(List.of(new ContextAction("Scroll Up", () -> {
            long l = longValue ^ 0xADAF52680C2L;
            this.scrollableView.getScrollbar().setScrollOffset(0.0);
        }), new ContextAction("Scroll Down", () -> {
            long l = longValue ^ 0x60187676DA88L;
            this.scrollableView.getScrollbar().scroll(100.0, 3 >> 2);
        })));
        long cfr_ignored_2 = 0x37BA39C895B31A66L ^ l;
        arrayList = new ArrayList<ContextAction>();
        arrayList.add(new ContextAction("Test1", () -> {
            long l = longValue ^ 0x12226F80670BL;
            long cfr_ignored_0 = 0x4DC0B370BC0C3F74L ^ l;
            System.out.println("Test");
        }));
        boolean bl = ListItemContentUtil.getBool_3();
        long cfr_ignored_3 = 0x506CA8A9D7F8EC7DL ^ l;
        arrayList.add(new ContextAction("Test2", () -> {
            long l = longValue ^ 0x1F052EBC4301L;
            long cfr_ignored_0 = 0x21C13BB3A7EB1A76L ^ l;
            System.out.println("Test");
        }));
        long cfr_ignored_4 = 0x66821E5D4692D8B2L ^ l;
        ((ResizeableWindowUtil3)object).list.add(new ButtonComponent((Window)object, "Test", 100.0, 20.0, () -> {
            long l = longValue ^ 0x335C81A11EB3L;
            long cfr_ignored_0 = 0x59783E0481881704L ^ l;
            System.out.println("Test is a cool test");
        }));
        long cfr_ignored_5 = 0x3AADA3D52E774CCCL ^ l;
        ((ResizeableWindowUtil3)object).list.add(new CheckBoxComponent((Window)object, "Checkbox", (2 & 5) != 0));
        long cfr_ignored_6 = 0x160951E3BB2329F8L ^ l;
        String[] stringArray = new String[8];
        long cfr_ignored_7 = 0x17E6CDF3E80E8E3L ^ l;
        stringArray[5 >> 3] = "Test1";
        long cfr_ignored_8 = 0x65A1C3CF082C680FL ^ l;
        stringArray[3 & 5] = "Test2";
        long cfr_ignored_9 = 0x5A5D5F05FE534706L ^ l;
        stringArray[2] = "Test3";
        long cfr_ignored_10 = 0x53440F7F0730DB4DL ^ l;
        stringArray[3] = "Test4";
        long cfr_ignored_11 = 0x146F16D743D1100EL ^ l;
        stringArray[4] = "Test5";
        long cfr_ignored_12 = 0x74E2178B781E5285L ^ l;
        stringArray[5] = "Test6";
        long cfr_ignored_13 = 0x3FD82283398C2153L ^ l;
        long cfr_ignored_14 = 0x27EB350205930F61L ^ l;
        stringArray[6] = "Test7";
        long cfr_ignored_15 = 0x220127D515D9442L ^ l;
        long cfr_ignored_16 = 0x2DD309CC662CD39DL ^ l;
        stringArray[7] = "Test8";
        ((ResizeableWindowUtil3)object).list.add(new ComboBoxComponent((Window)object, stringArray, System.out::println));
        long cfr_ignored_17 = 0x477527C242CF19F1L ^ l;
        ((ResizeableWindowUtil3)object).list.add(new TextFieldComponent((Window)object, "Username", 100.0, (3 ^ 3) != 0));
        ComboContent comboContent = new ComboContent((Window)object);
        long cfr_ignored_18 = 0x31FCFECE91EA1521L ^ l;
        TextFieldComponent textFieldComponent = new TextFieldComponent((Window)object, "Password", 100.0, (3 & 5) != 0);
        long cfr_ignored_19 = 0x7A232EAD633AA3F2L ^ l;
        ButtonComponent buttonComponent = new ButtonComponent((Window)object, "Login", () -> {
            long l = longValue ^ 0x31AA62E71DF2L;
            RusherHackAPI.getWindowManager().popupWindow(new POPUPWindow());
        });
        ComboContent comboContent2 = comboContent;
        comboContent2.addContent(textFieldComponent);
        comboContent2.addContent(buttonComponent, ComboContent$AnchorSide.RIGHT);
        ((ResizeableWindowUtil3)object).list.add(comboContent);
        int n = 3 ^ 3;
        boolean bl2 = bl;
        int n2 = n;
        while (true) {
            TextComponent textComponent;
            long cfr_ignored_20 = 0x6FB83DBCD28B871DL ^ l;
            if (n2 >= 25) break;
            TextComponent textComponent2 = textComponent = new TextComponent((Window)object);
            textComponent2.setContextMenu(arrayList);
            long cfr_ignored_21 = 0x27FBDCD6CA4F16A9L ^ l;
            textComponent2.setText("Hello window! " + n);
            ((ResizeableWindowUtil3)object).list.add(textComponent);
            n2 = ++n;
        }
        if (!bl2) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        ResizeableWindowUtil3.longValue = VectorUtil.calcUtil3_2(8535101306526850649L, 4330623350408916420L, MethodHandles.lookup().lookupClass()).calcLong_10(228501395619887L);
                        ResizeableWindowUtil3.listOfObject = new Object[47];
                        ResizeableWindowUtil3.listOfString_2 = new String[47];
                        ResizeableWindowUtil3.doVoid_860();
                        ResizeableWindowUtil3.map = new HashMap<K, V>(13);
                        var11 = ResizeableWindowUtil3.longValue ^ 120324552688968L;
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
                        var20_3 = new String[21];
                        var18_4 = 0;
                        var17_5 = "\f\u00a8\u0011U\u000b0W\u00c6\u000b?\u00c8g.E\u00c4\u00a0\u0010\u001c\u00da\u00acU\u0007\u00e2\u00dc\u00d6q`&\u00da\u0005\u0012\u00bc\u009a \u00f2}\u00cb\u00a6TW\u00c4q\u00f2\u008b\u00a8\u0013.\u00cf\u00c8\"\u001d\u00fa^#p\u00d8\u0006\u0085\u001e/:lD4\u00ebh\u0010\u00b7\u0082\u00b3\u0091#8\u0099X&\u00be\u00a8\u0092\u0015r@k\u0010d\u00ec\u00f5\u00fc\u00dd;\"{\u0083?\u00c5'QLh\u00cd\u0010<-\u0090\u00a1gM\u0083\u00c1\u00acb\u0016N\u001b)\u0080@(\u00ec(\u0080\u001c\u001267'\u00ef-\u00938i\u00ab\u009a8]\u00b8\u00e4(_u\u00ca&\u00b8\u009b\u001f\u0080]\u00aa\u00e8\u0083\u00fa#8\u007fbw\u0088\u00df\u0018\u001c\u00a9-\u00a9\u00b5(\u0011\u00e5\u0014\u00fc\u0082M\u00fb\"a`\u00aac\u00e6\u00ca~l\u00f6\u00e4\u0018\u00c3\u00d5\u00fd`\u00be\u0010\u00aa\u00da\u00de\u0003\u00e0\u00e1mdp\u009b\u00fe\u0090\u00b4\u00e5\u00e7\\\u0004\u00af \u000b\u001aF\u00ed\b\u00f5\u009f\u00a9OY`+S\u00a7K\u00f9O\u00e83\u00dd\u00f3\u00f6UN\u0095M\u0093i?\u0098\u0013z\u0010\u0096\u008a\u00de7\u007f\u00e4\u009a\u00f0\u0018T\u00ded\u00b1\"\u008a\u0012\u0010\u00d5\u00a7\u00dcP\u000f\u00fb\u00b0\u00ca\u00bc;as\u0090\n\u00d0Z\u0018\u00fe\u009c\u00bc\u007fQ\u00fe|u\u00f5N\u001e\u00f0F\u00a8\u0082\u0088\u001d\u00b3\u00e0\u00d2f\u00ea\u00ca\u00cf\u0010d8G\u00dc\u00e5[Cph|\u00abg\u00c4\u00f3\u00e3!\u0010\u009c\u00edb4\u0090\u001a\u00952\u00c0\b\u00ba\u0017<\u00ba\u00a4H\u0010\u009a\u00e7\u00d4\u0011\u00b0*O\u008a\u00a6\u0014Y%\u008f\u00c1\"Z\u0010\u00ee\u00c3\u0018b\u00d5\u00d6T\u00e1v\u0084Y\u008ec0\u00d4\u00f7\u0010\u00ee\u00d7\u00d3\u00ae\u0004\u00a7\u00f5yo\u00ad\u00fa\u0091\u00f7\u00d8\u00fb*\u0010\ba\"7;++\u009b\u0094\u0018=q\u00e2\u0013\u00b7b";
                        var19_6 = "\f\u00a8\u0011U\u000b0W\u00c6\u000b?\u00c8g.E\u00c4\u00a0\u0010\u001c\u00da\u00acU\u0007\u00e2\u00dc\u00d6q`&\u00da\u0005\u0012\u00bc\u009a \u00f2}\u00cb\u00a6TW\u00c4q\u00f2\u008b\u00a8\u0013.\u00cf\u00c8\"\u001d\u00fa^#p\u00d8\u0006\u0085\u001e/:lD4\u00ebh\u0010\u00b7\u0082\u00b3\u0091#8\u0099X&\u00be\u00a8\u0092\u0015r@k\u0010d\u00ec\u00f5\u00fc\u00dd;\"{\u0083?\u00c5'QLh\u00cd\u0010<-\u0090\u00a1gM\u0083\u00c1\u00acb\u0016N\u001b)\u0080@(\u00ec(\u0080\u001c\u001267'\u00ef-\u00938i\u00ab\u009a8]\u00b8\u00e4(_u\u00ca&\u00b8\u009b\u001f\u0080]\u00aa\u00e8\u0083\u00fa#8\u007fbw\u0088\u00df\u0018\u001c\u00a9-\u00a9\u00b5(\u0011\u00e5\u0014\u00fc\u0082M\u00fb\"a`\u00aac\u00e6\u00ca~l\u00f6\u00e4\u0018\u00c3\u00d5\u00fd`\u00be\u0010\u00aa\u00da\u00de\u0003\u00e0\u00e1mdp\u009b\u00fe\u0090\u00b4\u00e5\u00e7\\\u0004\u00af \u000b\u001aF\u00ed\b\u00f5\u009f\u00a9OY`+S\u00a7K\u00f9O\u00e83\u00dd\u00f3\u00f6UN\u0095M\u0093i?\u0098\u0013z\u0010\u0096\u008a\u00de7\u007f\u00e4\u009a\u00f0\u0018T\u00ded\u00b1\"\u008a\u0012\u0010\u00d5\u00a7\u00dcP\u000f\u00fb\u00b0\u00ca\u00bc;as\u0090\n\u00d0Z\u0018\u00fe\u009c\u00bc\u007fQ\u00fe|u\u00f5N\u001e\u00f0F\u00a8\u0082\u0088\u001d\u00b3\u00e0\u00d2f\u00ea\u00ca\u00cf\u0010d8G\u00dc\u00e5[Cph|\u00abg\u00c4\u00f3\u00e3!\u0010\u009c\u00edb4\u0090\u001a\u00952\u00c0\b\u00ba\u0017<\u00ba\u00a4H\u0010\u009a\u00e7\u00d4\u0011\u00b0*O\u008a\u00a6\u0014Y%\u008f\u00c1\"Z\u0010\u00ee\u00c3\u0018b\u00d5\u00d6T\u00e1v\u0084Y\u008ec0\u00d4\u00f7\u0010\u00ee\u00d7\u00d3\u00ae\u0004\u00a7\u00f5yo\u00ad\u00fa\u0091\u00f7\u00d8\u00fb*\u0010\ba\"7;++\u009b\u0094\u0018=q\u00e2\u0013\u00b7b".length();
                        var16_7 = 16;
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
                            var20_3[var18_4++] = ResizeableWindowUtil3.calcString_842(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "\u0096\u00f7\u00ea\u00d9\u00d0U\u00b6F\u008f\u00ab\u00d8\u00e5\u007fH\u001ai\t)\u00bfw\u00a6\u00b8{\u00c5./\u00950L\u0093u\u00e4\u0018\u0083\u008b\u0002\u0096F\u0017y\u0001%\u00af&\f\u00ef\u00dc\u00f5\u001bO*0\u0019\u00b4\u00c3=N";
                            var19_6 = "\u0096\u00f7\u00ea\u00d9\u00d0U\u00b6F\u008f\u00ab\u00d8\u00e5\u007fH\u001ai\t)\u00bfw\u00a6\u00b8{\u00c5./\u00950L\u0093u\u00e4\u0018\u0083\u008b\u0002\u0096F\u0017y\u0001%\u00af&\f\u00ef\u00dc\u00f5\u001bO*0\u0019\u00b4\u00c3=N".length();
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
                            var20_3[var18_4++] = ResizeableWindowUtil3.calcString_842(var21_9).intern();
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
                ResizeableWindowUtil3.listOfString = var20_3;
                ResizeableWindowUtil3.listOfString_1 = new String[21];
                ResizeableWindowUtil3.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[4];
                var3_13 = 0;
                var4_14 = "\u00c6\u00cdu\u00157A\u009c\u00c1lN\u00c73$g\u00cbO";
                var5_15 = "\u00c6\u00cdu\u00157A\u009c\u00c1lN\u00c73$g\u00cbO".length();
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
                    var4_14 = "6\u0095\u001c\u00b4:P\u00ff*\u0087J\u00b2.]W\u0016;";
                    var5_15 = "6\u0095\u001c\u00b4:P\u00ff*\u0087J\u00b2.]W\u0016;".length();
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
        ResizeableWindowUtil3.listOfLong = var6_12;
        ResizeableWindowUtil3.listOfInteger = new Integer[4];
        ResizeableWindowUtil3.listOfString[0] = "\u00c3\u00a9\u009aP\u00b8jh8";
        ResizeableWindowUtil3.listOfString[2] = "\u00a1%4:e\u00e7b\u00bc\u0097.\u008c\u00fe<h\u00df\u00ff";
        ResizeableWindowUtil3.listOfString[4] = "\u00e3\u00d3\u00e9\u00b8\u00abT\u009c\u00bf";
        ResizeableWindowUtil3.listOfString[8] = "\u008b\u00ad\u00eb\u00aa\u008c\u00bc\u00f2\u0095";
        ResizeableWindowUtil3.listOfString[13] = ":N\u008b/(\u008axI";
        ResizeableWindowUtil3.listOfString[15] = "\u00f8v\u00b0\u00fa\u00fc~\u00fa\u00b9";
        ResizeableWindowUtil3.listOfString_2[3] = "java/lang/Void";
        ResizeableWindowUtil3.listOfString_2[6] = "java/lang/Double";
        ResizeableWindowUtil3.listOfString_2[9] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_404(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_842(byte[] byArray) {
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

    private static String calcString_843(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2467;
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
            ResizeableWindowUtil3.listOfString_1[n2] = ResizeableWindowUtil3.calcString_842(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1062(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindowUtil3.calcString_843(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1207(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1052(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1C53;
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
            ResizeableWindowUtil3.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1053(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ResizeableWindowUtil3.calcInt_1052(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1208(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1054(long l, long l2) {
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
            case 0 -> 59;
            case 1 -> 16;
            case 2 -> 40;
            case 3 -> 44;
            case 4 -> 3;
            case 5 -> 58;
            case 6 -> 7;
            case 7 -> 14;
            case 8 -> 11;
            case 9 -> 1;
            case 10 -> 48;
            case 11 -> 15;
            case 12 -> 0;
            case 13 -> 26;
            case 14 -> 47;
            case 15 -> 45;
            case 16 -> 37;
            case 17 -> 8;
            case 18 -> 46;
            case 19 -> 32;
            case 20 -> 60;
            case 21 -> 22;
            case 22 -> 36;
            case 23 -> 43;
            case 24 -> 63;
            case 25 -> 2;
            case 26 -> 33;
            case 27 -> 39;
            case 28 -> 13;
            case 29 -> 17;
            case 30 -> 28;
            case 31 -> 55;
            case 32 -> 61;
            case 33 -> 5;
            case 34 -> 53;
            case 35 -> 42;
            case 36 -> 62;
            case 37 -> 38;
            case 38 -> 50;
            case 39 -> 25;
            case 40 -> 51;
            case 41 -> 18;
            case 42 -> 27;
            case 43 -> 29;
            case 44 -> 24;
            case 45 -> 30;
            case 46 -> 19;
            case 47 -> 31;
            case 48 -> 20;
            case 49 -> 34;
            case 50 -> 41;
            case 51 -> 4;
            case 52 -> 6;
            case 53 -> 57;
            case 54 -> 52;
            case 55 -> 9;
            case 56 -> 35;
            case 57 -> 56;
            case 58 -> 21;
            case 59 -> 54;
            case 60 -> 10;
            case 61 -> 12;
            case 62 -> 49;
            default -> 23;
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
        ResizeableWindowUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_860() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "~<)Z_rb&+\u0006Efr%`\u0017Ant :ZLwx`;\u0000Dkb`\u0007\u0000HjD:'\u0018^";
        objectArray[1] = ":g\u0011\u0002D\u00041h\u0000M9\u001c\"o\t\u0004";
        objectArray[2] = "\u000e37\u0013\u0004D\u000b|\u0011\u0000CC\u0010\u00015\u0000OL\t";
        objectArray[3] = Void.TYPE;
        ResizeableWindowUtil3.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "IR{E+\u001aB]j\nV\u000fPGhI";
        objectArray[5] = "\u0001PV\\[p\u001dJT\u0000Ad\rI\u001f\u0011El\u000bLE\\Hu\u0007\fD\u0006@i\u001d\f^\u0010C`\rVB\\zf\u001cM]\u001eKd\u001c";
        objectArray[6] = Double.TYPE;
        ResizeableWindowUtil3.listOfString_2[6] = "java/lang/Double";
        objectArray[7] = "xu=M#Ydo?\u00119Mtlt\u0000=Eri.M8Agkt\u0441";
        objectArray[8] = "uO\u0017\u000e\u0001>iU\u0015R\u001b*yV^C\u001f\"\u007fS\u0004\u000e\u0012;s\u0013\u0005I]<sS\u0014O\u0004elT\u0015W]\u0018yO\u001fL\u001f*xQ\u0015v\u001a.m";
        objectArray[9] = Boolean.TYPE;
        ResizeableWindowUtil3.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "j\nzM\u0002Mj\nm\u0011\u000eBpAm\u000f\u000eWw0?V^";
        objectArray[11] = "6\u001fd\u001dwq*\u0005fAme:\u0006-Pim<\u0003w\u001dli)\u0001-\u013b";
        objectArray[12] = "\u0000d@}\u007fD\u001elZ2\u001eS\u0000`Uh\"";
        objectArray[13] = "p]y\u0012Qx{Rh]0vpYl\u0007";
        objectArray[14] = "n\t:k3\u0013r\u001387)\u0007b\u0010s&-\u000fd\u0015)k \u0016hU(,o\u0011h\u00159*6Hb\u001431$\buU\u001e*,\u0004n82+5\u0003o\u000f";
        objectArray[15] = "E.|\u0007'LY4~[=XI75J9PO2o\u00074ICrn@{NC2\u007fF\"\u0017I3u]0W^rL@;]E+XF;MO2o";
        objectArray[16] = "z\u0003\f;\u000e!d\u000b\u0016tl=c\u0016";
        objectArray[17] = "h.B^qit4@\u0002k}d7\u000b\u0013oub2Q^blnrP\u0019-kn2A\u001ft2d3K\u0004frsrf\u001fn~h\u001fJ\u001ewyi(\u00011m\u007fo3W#jxb";
        objectArray[18] = ")Q~^\u0004\u000f5K|\u0002\u001e\u001b%H7\u0013\u001a\u0013#Mm^\u0017\n/\rl\u0004\u001f\u00165\rv\u0012\u001c\u001f%Wj^&\u0016'Z|\u0002?\u00146Vm";
        objectArray[19] = "(\u0019m\u001bE\u007f4\u0003oG_k$\u0000$VXx\"EyPC~.\u0005m\u001bdo3\u001fc[P";
        objectArray[20] = "\u0007?hPc\u0003\u001b%j\fy\u0017\u000b&!\u001d}\u001f\r#{Pp\u0006\u0001cz\u0017?\u0001\u0001#k\u0011fX\u000b\"a\nt\u0018\u001ccl\u0011|\u0006\u0007#j\u0010eX<(w\nR\u0019\u0005=`\u0010t\u0018\u001c";
        objectArray[21] = "u FV!\\i:D\n;Hy9\u000f\u001b?@\u007f<UV2Ys|R\u0001 ]\u007f?\u000f1\u0004@t6N\u000f\u001eHt3F\u001d!";
        objectArray[22] = "9QQj\u0005\u0018%KS6\u001f\f5H\u0018'\u001b\u00043MBj\u0016\u001d?\rP!\u0016\u0019#QSj\u0000\u00048GY3Y:?MR+\u0000";
        objectArray[23] = "2\u0019_\"\r\u001c.\u0003]~\u0017\b>\u0000\u0016o\u0013\u00008\u0005L\"\u001e\u00194Ejy\f\u00018\u0019pm\u001c\u0002\u001c;q";
        objectArray[24] = "qW} \u001d^-\u0005)fqZLY$#\r] \u0016u1\u00187s[`&\u001b[<\nr3q";
        objectArray[25] = "\u0010N\u000b[\u001eSMI\u0007\u001apW K\u001f_\u0013O@\u0007X\u0014\u00142";
        objectArray[26] = "p\u000fg\u0013<X<\\|[\u0007\u0013-\u001b|\u0003}\u0004\u0006\u0005g$z\r$b0\u0000h\u0006q\bl\u0003xP@Sc\rhX*\u000f`\u001d>i";
        objectArray[27] = "TY/W\u000f[GT(\u0017}[Q_\r\f\u001bNPU:k\u0014B\\\r7\u0000\u0012RV\bFQ\u0017\\\f\u000e+V\u0000\u000eM3";
        objectArray[28] = "LE\u001c\u000eb_I\u000b\n^\t_H{R\u0000fW\u0017\u0011\u000e\u0003v\u0001&J\u0001\rf\tL\u0016\u0002\u001d08LE\u001c\u000eb_I\u000b\n^\t";
        objectArray[29] = "Ap?#rTR}8c\u0000TDv\u001dxfAE|*\u001fiMI$'to]C!Vu|FJff/yFK\u001alun\f\u0015wkb<M(";
        objectArray[30] = "\u0015a(p\u001ar\n u@D\u000eM(|0\u000bn\u0019)z:h7Mzg#\bcL|m@";
        objectArray[31] = "W\u0006\u0000 \u0011\u0001RH\u0016pz\u000fQT\u007f}\u0018\tR\t\u0015!\u001b\u0019\u00048A2C\u0005@X\ru\b\u0002=";
        objectArray[32] = "\\\u001da\b\u001c\u0014\n\u0005 U#E7Xb\\S\nW\fcZYi\u000eX0G@\tZY6M#";
        objectArray[33] = "\u000fiHdr~\u001eo\t8\u000e\u03c5c;Ocmc\u0003w\b(j\u001e";
        objectArray[34] = "i0o\u0014l(3'r\u0015Q-*(oQ53Pp0F!60$1@+Uj#g\u001cl8m45]Q";
        objectArray[35] = "\u0012e(\fr/\u0014ea\u0010\u0017,De\n\u0018m0M}\u0016\u001dy,DeQOxjQd3\u000bunO\u0019k\u0019yf\u0014tl\u000e+')";
        objectArray[36] = "Us<9e#\u000fv<8\u0019I~@\u0007\u0007\u0019yCt%')#Ft$";
        objectArray[37] = "#\u000b))#\b?\u0007+\"[\u0002)\r7!\u0004\u001b(\u0019-&[\u0014\"\u001b8&0E3K4Ya\u0010 Dw4f\u0007r\u0005J";
        objectArray[38] = "CK(%x\t\u001f\u0019|c\u0014\u0312~G3?$]N\u0017v4*";
        objectArray[39] = "\u0003\u0007W/cv\u0012\u0001\u0016s\u001f\u01f2oUP(|k\u000f\u0019\u0017c{\u0016U\u0001@ \"{R\u0016\u0012a\u001f";
        objectArray[40] = "\u0005b\u001a}-3XyJ+S,Bnt{*-\u0006/\t!=0\u0007";
        objectArray[41] = "EP\u0007V\t\r\u0013Z[C5\u000eG\u0017;RS\rM\u0014!ZS\bE\u0006\u001e3X\u001fI\u001b\u001cAD\u0013K\u0010d";
        objectArray[42] = "\u0017D0\u0005\u0012\u0007G@=\u000fu\u0015\u0017\u0002\u0002S\u0005\u0012zGgU\u0005\r\u001a\u0013fS\u000fn@\u00140\u000fH\u0003G\u0003bNu";
        objectArray[43] = "\u001a;\t\u0005\u0003!J~\u0002\u000b>~J82^DvC \u0003\\D\u0011\u001c8\u0010J[i\u001a8YV>";
        objectArray[44] = "ZWv@:\u001a\\W?\\_\u0019\nQh[;b]D2G\"\u0000\u0019I6Y_\\\u001f\u0012lB?\u0010XYk?e\b\u000f\u001a2Rb\u001f][\u000f";
        objectArray[45] = "Q\u000bbDW:W\u001bhA&*U\u0007H\u001d@-U\u000b\u007f?K7E{iDY=S\u001cl\nOm8Ai\u0014\u0017lUF~FVQ";
        Object[] objectArray2 = objectArray;
        objectArray[46] = "^O9()E\u0002\u001dmnE\u0164c\u0014c-)G\u0004\u0011-;y";
    }

    private static Class calcClass_764(long l, long l2) {
        Class<?> clazz = null;
        int n = ResizeableWindowUtil3.calcInt_1054(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ResizeableWindowUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2292(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2293(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2294(long l, long l2) {
        int n = ResizeableWindowUtil3.calcInt_1054(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindowUtil3.calcClass_764(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindowUtil3.calcClass_764(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindowUtil3.calcField_2292(clazz3, string2, clazz2)) != null) {
                    ResizeableWindowUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindowUtil3.calcField_2293(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindowUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindowUtil3.calcClass_764(968929916749345L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2292(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2293(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2294(long l, long l2) {
        int n = ResizeableWindowUtil3.calcInt_1054(l, l2);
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
                clazz3 = ResizeableWindowUtil3.calcClass_764(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindowUtil3.calcClass_764(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindowUtil3.calcMethod_2292(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindowUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindowUtil3.calcClass_764(968929916749345L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindowUtil3.calcMethod_2293(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindowUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindowUtil3.calcClass_764(968929916749345L, 0L);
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

    private static MethodHandle calcMethodHandle_764(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ef' || c == '\u00d8' || c == '\u00f9' || c == 's') {
                field = ResizeableWindowUtil3.calcField_2294(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ef' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ResizeableWindowUtil3.calcMethod_2294(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1063(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableWindowUtil3.calcMethodHandle_764(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1209(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindowUtil3.class, "calcObject_1062", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowUtil3.class, "calcInt_1053", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindowUtil3.class, "calcObject_1063", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

