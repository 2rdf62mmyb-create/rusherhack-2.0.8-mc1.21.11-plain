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
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ListItemContentUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class fPofAWindow
extends ResizeableWindow {
    private final List<WindowContent> list;
    private final TabbedView tabbedView;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public fPofAWindow() {
        ArrayList<ContextAction> arrayList;
        WindowContent windowContent;
        Object object;
        boolean bl;
        ArrayList<ContextAction> arrayList2;
        fPofAWindow fPofAWindow2;
        long l;
        block3: {
            l = longValue ^ 0x12F2FBF5E4B8L;
            fPofAWindow2 = arrayList2;
            boolean bl2 = ListItemContentUtil.isEnabled_764();
            long cfr_ignored_0 = 0x420763F696084D81L ^ l;
            super("Tab Test", 200.0, 100.0, 200.0, 150.0);
            fPofAWindow fPofAWindow3 = fPofAWindow2;
            fPofAWindow2.list = new ArrayList<WindowContent>();
            fPofAWindow fPofAWindow4 = fPofAWindow2;
            fPofAWindow fPofAWindow5 = fPofAWindow2;
            fPofAWindow3.tabbedView = new TabbedView((Window)fPofAWindow5, fPofAWindow5.list);
            arrayList2 = new ArrayList();
            bl = bl2;
            long cfr_ignored_1 = 0x73FCA26634FF1327L ^ l;
            arrayList2.add(new ContextAction("Inner Text", () -> {
                long l = longValue ^ 0x2F29922FFFD9L;
                long cfr_ignored_0 = 0x4F02A440316C697FL ^ l;
                System.out.println("Test");
            }));
            object = new ArrayList();
            int n = 2 & 5;
            int n2 = n;
            while (true) {
                if (n2 >= (int)longValue_1) break;
                long cfr_ignored_2 = 0x3FF65B8192F3DFD5L ^ l;
                windowContent = new TextComponent(fPofAWindow2, "Hello world! " + n);
                arrayList = object;
                if (!bl) {
                    TextComponent textComponent = windowContent;
                    textComponent.setContextMenu((List<ContextAction>)arrayList2);
                    arrayList.add((ContextAction)((Object)textComponent));
                    n2 = ++n;
                    continue;
                }
                break block3;
                break;
            }
            arrayList = new ArrayList<ContextAction>();
        }
        long cfr_ignored_3 = 0x2E8F5F396B957A0DL ^ l;
        ArrayList<ContextAction> arrayList3 = arrayList;
        arrayList3.add(new ContextAction("ScrollC", () -> {
            long l = longValue ^ 0x191FD41A77B8L;
            long cfr_ignored_0 = 0x69C6ABA232A692FDL ^ l;
            System.out.println("Test");
        }));
        long cfr_ignored_4 = 0x40EFA319A6F0402L ^ l;
        windowContent = new ScrollableView("Scrollable Text", fPofAWindow2, (List<? extends WindowContent>)object);
        long cfr_ignored_5 = 0x546B57A7B8DBDEBBL ^ l;
        fPofAWindow fPofAWindow6 = fPofAWindow2;
        fPofAWindow fPofAWindow7 = fPofAWindow2;
        long cfr_ignored_6 = 0x602A36F4503A7BE6L ^ l;
        arrayList2 = new SimpleView("Simple view", fPofAWindow7, List.of(new TextComponent(fPofAWindow7, "this is a different tab")));
        windowContent.setContextMenu(arrayList3);
        fPofAWindow2.list.add(windowContent);
        fPofAWindow2.list.add((WindowContent)((Object)arrayList2));
        arrayList2 = new ArrayList<ContextAction>();
        long cfr_ignored_7 = 0x4620B8E529243F10L ^ l;
        arrayList2.add(new ContextAction("TextC", () -> {
            long l = longValue ^ 0x1B9CD788B14L;
            long cfr_ignored_0 = 0x29AA2FF0C1AEBA57L ^ l;
            System.out.println("Test");
        }));
        long cfr_ignored_8 = 0x57FCF236CD77B214L ^ l;
        object = new ParagraphComponent(fPofAWindow2, "this is an example of persistent content");
        ((WindowContent)object).setContextMenu(arrayList2);
        fPofAWindow2.list.add((WindowContent)object);
        long cfr_ignored_9 = 0x539A2AAD40BF07BL ^ l;
        fPofAWindow2.list.add(new ParagraphComponent(fPofAWindow2, "it will always be rendered no matter the tab"));
        if (Setting.isEnabled_2549()) {
            ListItemContentUtil.setBool_22(!bl);
        }
    }

    @Override
    public WindowView getRootView() {
        long l = longValue ^ 0x9B2D5FF223EL;
        return this.tabbedView;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    fPofAWindow.longValue = VectorUtil.calcUtil3_2(7531236224605930460L, 7379168136380410660L, MethodHandles.lookup().lookupClass()).calcLong_10(225371228279906L);
                    fPofAWindow.listOfObject = new Object[28];
                    fPofAWindow.listOfString_2 = new String[28];
                    fPofAWindow.doVoid_665();
                    fPofAWindow.map = new HashMap<K, V>(13);
                    var5 = fPofAWindow.longValue ^ 137818941113092L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[13];
                    var12_4 = 0;
                    var11_5 = "y\u0013\u0007b\"\u00e6wG:\u00e9\u00c9[w\u001e\u00bcy KJ]\u00b5\u009b\u00ced<zi\u00dfO\u00eb\u00f5e\u007f\u0014\u00a2g\u00b6\u007f\u009d\u00c8\u00bfU\r\u0012\u007fQ\\\u0081!X\u00cb\u0013\u0082\u00f5\u00fd}\u000f`\u00c9\u00ef\u0007\u00f4\u00f17\u0093\u0097\u00dap\u00e6\u00b5\u00cc\u00fb\u00c0\n\u008a\u0086a'\u00f0\u00dc\u00bcU1\u00f93\u008f\u00bf\u00aeE\u00d2u~\u0096\u009c5\u00adEx\u00dewJ\u0098p$\u0015<\u00dc\u00fe\u0000Q]\u00ec.\u00ff3\u001c\u0016\u0003\u00b6\u00b5\u0007\u00ed\u00fe\u00cbO\r\u00b9\u00c6\u00f5\u00a9\u00cf\u009aMek\u00ecF\u0019 1\u00fca9\u0005\u008e=\u00af(,s\u00e8~\u00b96\u00d1\u00a5\u0094C[0\u0005C\u00a7\u00f2\u00e1\u00acP\u009b]\u0094f \u00b0\n\u0014\u0007\u00fa\u0085\u00f0Yd\u00fa9\u008c3^\u00c8ml\u00b2+\u00c3B\u00c7>\u00dc\u00cb\u00a4PX7\u0092\u0092:\u0010Zd\u00a4'F@\u009cq\u009f\u00d4SU\u0001\u00bb\u0089\u00eb vM\u001d\u001862\u008e\u0081\u0002m\u0082`aF\u00eb7\u00d3\u00afT|\u00daB_4 gg\u00efnH\u00eb%(\u00e9@LR\u00dc\u00eb\u000e\u0089\u00f16\u0003\u000e\u00b2\u001eux\u00dbT\u00a1{dE%\u0001`\u0011No\u00f9\u00c7\u00ce\u000e\u00f1\u009a\u00e5\u00f2\u00eb;E\u00ceHBQ\u009a\u00bd\u00a3\u00fe\u00a8B5\u00cd\u00b6\u00c1F\u0099\u0096\u00ed\u0010\u00e7\u00d5-(\u0081\u00bd\u00f4\f\u00bdl\u008c$6\u0003\u007f\u00c7\f'\u001aWZc\u00c7\u000fM]\u00fb\u0097\u00b2\u00f8\u00b4\u00df/\u00dd\u00dd\u00dff\u0002\u001e\u00b9\u00dd\u0018\u00cf\u00fbEY:\u00f9U7\u00b3\u00a5\u0098s\u00f6\u0010\u0090G\u00b4,u\u00aa\u0013\u00d3\u007f,\u008c\t\u0084\u00ba\u0004\\\u0010\u00c4\u00d2SZ\u001e\u0091\u00012\u001c?\u00a0\u0095\u00cb\u0017\u00d8\u00bd";
                    var13_6 = "y\u0013\u0007b\"\u00e6wG:\u00e9\u00c9[w\u001e\u00bcy KJ]\u00b5\u009b\u00ced<zi\u00dfO\u00eb\u00f5e\u007f\u0014\u00a2g\u00b6\u007f\u009d\u00c8\u00bfU\r\u0012\u007fQ\\\u0081!X\u00cb\u0013\u0082\u00f5\u00fd}\u000f`\u00c9\u00ef\u0007\u00f4\u00f17\u0093\u0097\u00dap\u00e6\u00b5\u00cc\u00fb\u00c0\n\u008a\u0086a'\u00f0\u00dc\u00bcU1\u00f93\u008f\u00bf\u00aeE\u00d2u~\u0096\u009c5\u00adEx\u00dewJ\u0098p$\u0015<\u00dc\u00fe\u0000Q]\u00ec.\u00ff3\u001c\u0016\u0003\u00b6\u00b5\u0007\u00ed\u00fe\u00cbO\r\u00b9\u00c6\u00f5\u00a9\u00cf\u009aMek\u00ecF\u0019 1\u00fca9\u0005\u008e=\u00af(,s\u00e8~\u00b96\u00d1\u00a5\u0094C[0\u0005C\u00a7\u00f2\u00e1\u00acP\u009b]\u0094f \u00b0\n\u0014\u0007\u00fa\u0085\u00f0Yd\u00fa9\u008c3^\u00c8ml\u00b2+\u00c3B\u00c7>\u00dc\u00cb\u00a4PX7\u0092\u0092:\u0010Zd\u00a4'F@\u009cq\u009f\u00d4SU\u0001\u00bb\u0089\u00eb vM\u001d\u001862\u008e\u0081\u0002m\u0082`aF\u00eb7\u00d3\u00afT|\u00daB_4 gg\u00efnH\u00eb%(\u00e9@LR\u00dc\u00eb\u000e\u0089\u00f16\u0003\u000e\u00b2\u001eux\u00dbT\u00a1{dE%\u0001`\u0011No\u00f9\u00c7\u00ce\u000e\u00f1\u009a\u00e5\u00f2\u00eb;E\u00ceHBQ\u009a\u00bd\u00a3\u00fe\u00a8B5\u00cd\u00b6\u00c1F\u0099\u0096\u00ed\u0010\u00e7\u00d5-(\u0081\u00bd\u00f4\f\u00bdl\u008c$6\u0003\u007f\u00c7\f'\u001aWZc\u00c7\u000fM]\u00fb\u0097\u00b2\u00f8\u00b4\u00df/\u00dd\u00dd\u00dff\u0002\u001e\u00b9\u00dd\u0018\u00cf\u00fbEY:\u00f9U7\u00b3\u00a5\u0098s\u00f6\u0010\u0090G\u00b4,u\u00aa\u0013\u00d3\u007f,\u008c\t\u0084\u00ba\u0004\\\u0010\u00c4\u00d2SZ\u001e\u0091\u00012\u001c?\u00a0\u0095\u00cb\u0017\u00d8\u00bd".length();
                    var10_7 = 16;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = fPofAWindow.calcString_591(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "@\u0089\u00af(\u00fe\n\u0094'u\u00e4\u001b\u00c8\u00c0S\u00bdX(\u008c\u007f0[=\u001d\u009d\u0097O^]\u001ck\u00d1\u001b\u0094\u00d5p~\u0005\u00fc\u00f0C-|\u0083eh\u00fa$\u001dG\u00ce,5\u00eaZ\u00b92\u00a2";
                        var13_6 = "@\u0089\u00af(\u00fe\n\u0094'u\u00e4\u001b\u00c8\u00c0S\u00bdX(\u008c\u007f0[=\u001d\u009d\u0097O^]\u001ck\u00d1\u001b\u0094\u00d5p~\u0005\u00fc\u00f0C-|\u0083eh\u00fa$\u001dG\u00ce,5\u00eaZ\u00b92\u00a2".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = fPofAWindow.calcString_591(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            fPofAWindow.listOfString = var14_3;
            fPofAWindow.listOfString_1 = new String[13];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -4182419092009992359L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        fPofAWindow.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        fPofAWindow.listOfString[0] = "\u00ea+\u00a0q\u00abZX\u00e4";
        fPofAWindow.listOfString[1] = "\u009dON\u00e3\u00dfnq\u00f3g,&\u00ae\u00f6n\u00ff\u0094";
        fPofAWindow.listOfString_2[2] = "java/lang/Void";
        fPofAWindow.listOfString_2[9] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_306(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_591(byte[] byArray) {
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

    private static String calcString_592(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7854;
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
            fPofAWindow.listOfString_1[n2] = fPofAWindow.calcString_591(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_793(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = fPofAWindow.calcString_592(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_893(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_794(long l, long l2) {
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
            case 0 -> 14;
            case 1 -> 57;
            case 2 -> 15;
            case 3 -> 3;
            case 4 -> 63;
            case 5 -> 37;
            case 6 -> 48;
            case 7 -> 11;
            case 8 -> 60;
            case 9 -> 25;
            case 10 -> 17;
            case 11 -> 29;
            case 12 -> 50;
            case 13 -> 56;
            case 14 -> 52;
            case 15 -> 47;
            case 16 -> 5;
            case 17 -> 35;
            case 18 -> 0;
            case 19 -> 1;
            case 20 -> 28;
            case 21 -> 30;
            case 22 -> 59;
            case 23 -> 34;
            case 24 -> 6;
            case 25 -> 8;
            case 26 -> 62;
            case 27 -> 7;
            case 28 -> 24;
            case 29 -> 55;
            case 30 -> 13;
            case 31 -> 21;
            case 32 -> 23;
            case 33 -> 40;
            case 34 -> 32;
            case 35 -> 51;
            case 36 -> 10;
            case 37 -> 45;
            case 38 -> 31;
            case 39 -> 16;
            case 40 -> 20;
            case 41 -> 41;
            case 42 -> 18;
            case 43 -> 58;
            case 44 -> 2;
            case 45 -> 19;
            case 46 -> 4;
            case 47 -> 53;
            case 48 -> 61;
            case 49 -> 43;
            case 50 -> 49;
            case 51 -> 9;
            case 52 -> 22;
            case 53 -> 26;
            case 54 -> 42;
            case 55 -> 44;
            case 56 -> 33;
            case 57 -> 12;
            case 58 -> 46;
            case 59 -> 27;
            case 60 -> 54;
            case 61 -> 38;
            case 62 -> 39;
            default -> 36;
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
        fPofAWindow.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_665() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "i9\u0016sKVlv0`\fQw\u000b\u0014`\u0000^n";
        objectArray[1] = ";I+\u001b7b0F:TJz#A3\u001d";
        objectArray[2] = Void.TYPE;
        fPofAWindow.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "rgcPL{n}a\fVo~~*\u001dRgx{pPWcmy*\u00bf";
        objectArray[4] = "\u0012`NU}|\u0019o_\u001a\u0000i\u000bu]Y";
        objectArray[5] = "y\u0005HRI\ne\u001fJ\u000eS\u001eu\u001c\u0001\u001fT\rsYZ\bR\u0013eYy\u0019I\f\u007f\u0018A";
        objectArray[6] = "\r~yL|5\u0011d{\u0010f!\u0001g0\u0001b)\u0007bjLg-\u0012`0\u023c";
        objectArray[7] = "\u0011\u000bbBv\u0005\r\u0011`\u001el\u0011\u001d\u0012+\u000fh\u0019\u001b\u0017qBe\u0000\u0017Wp\u0005*\u0007\u0017\u0017a\u0003s^\b\u0010`\u001b*$\u001f\u001bg\t`&\u0017\u001cr";
        objectArray[8] = "J\u0005F\u0000;LV\u001fD\\!XF\u001c\u000fM&K@YRK=ML\u0019F\u0000\u001a\\Q\u0003H@.";
        objectArray[9] = Boolean.TYPE;
        fPofAWindow.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "\u0010&h\u000ey\u001b\u000e.rA\u001b\u0007\t3";
        objectArray[11] = "_\u001dbC%uT\u0012s\fD{_\u0019wV";
        objectArray[12] = "\u00121\u0013y\u0001x\u000e+\u0011%\u001bl\u001e(Z4\u001fd\u0018-\u0000y\u001a`\r/Z\u015f";
        objectArray[13] = "UdW[\u0002\u0017Ud@\u0007\u000e\u0018O/@\u0019\u000e\rH^\u0012@^";
        objectArray[14] = "t+\u0007^eJh1\u0005\u0002\u007f^x2N\u0013{V~7\u0014^vOrw\u0015\u00199Hr7\u0004\u001f`\u0011x6\u000e\u0004rQow7\u0019y[t.#\u001fyK~7\u0014";
        objectArray[15] = ")\u0018BC{(/F\u0014\u0003\u0006\u0515\u0014C\u001c\u000fo)l\u0010\u001f\u0002c\u0014";
        objectArray[16] = "\u001ae\u0007\u0002<\u0011Kq\u0002\rW\u050d&1S\u001d=U_c\u0018\u00170";
        objectArray[17] = "\u0000a!\t}T\u000fz9^\u001fXSm_\\fHC9#[p\u000b\u0005\u0001a\fbX\u0002y2\u000foT?";
        objectArray[18] = " ]u<X?lPy>`\u03e8\u0010\u001e\u007f|\tfhM|q\u0005[)P/~\u0001j~Qz}`";
        objectArray[19] = "i&\nle7%+\u0006n]\u04b3Ye\u0000,4n!6\u0003!8S";
        objectArray[20] = "\u00067-d2=\u0003?0\t(#\u000ba6m6YS7:q30\u0016>7tP`\u001a85ha7\u001bm6\t";
        objectArray[21] = "\u001aejO}\u0000@o&X\u0003B&f+O{\rO#\"B~n\u001fokG`\u0007ZffB\u0003";
        objectArray[22] = "f%)T\u0007Ii>1\u0003eK7EhG\u001cPa9oQ_\u0016Yz7@\u000fN<u,XX,";
        objectArray[23] = "0Si?tvxVf>\u0018\u04ea\n\b2~`\u007fcM;se\u001c3\u0001rv{uv\b\u007fs\u0018";
        objectArray[24] = ";>\u0018F\u000b\u0018{3\u0010\u000bz\u001d},}XJ\u001dm2\u0019]B\u0000";
        objectArray[25] = "G\u0017\u0007\u0005+{\u0016\u0003\u0002\n@\u0157{A\u0003\u001e*g\u001eN\u0018\u0006}";
        objectArray[26] = "5\r\f\u0004?Ad\u0019\t\u000bTR\tU\u0004\u0003hDl\u0018\u0013\b/?8\b\n]/Zu\u001f\u0001\u001aT";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "P:D,^\u001e]iE!a\u0000Tyb\"\u0007\u0007TuU\u0000\f\u001dD\u0005\u0016%\u001f\u0011[`\u0019>\u0007F9<Yz\u001e\u001a\bkX/\u001d{";
    }

    private static Class calcClass_589(long l, long l2) {
        Class<?> clazz = null;
        int n = fPofAWindow.calcInt_794(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            fPofAWindow.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1767(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1768(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1769(long l, long l2) {
        int n = fPofAWindow.calcInt_794(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = fPofAWindow.calcClass_589(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = fPofAWindow.calcClass_589(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = fPofAWindow.calcField_1767(clazz3, string2, clazz2)) != null) {
                    fPofAWindow.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = fPofAWindow.calcField_1768(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        fPofAWindow.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = fPofAWindow.calcClass_589(786369197956682L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1767(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1768(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1769(long l, long l2) {
        int n = fPofAWindow.calcInt_794(l, l2);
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
                clazz3 = fPofAWindow.calcClass_589(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = fPofAWindow.calcClass_589(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = fPofAWindow.calcMethod_1767(clazz, string, clazz2, n2, classArray2)) != null) {
                        fPofAWindow.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = fPofAWindow.calcClass_589(786369197956682L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = fPofAWindow.calcMethod_1768(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        fPofAWindow.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = fPofAWindow.calcClass_589(786369197956682L, 0L);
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

    private static MethodHandle calcMethodHandle_589(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'i' || c == 'V' || c == 'R' || c == 'O') {
                field = fPofAWindow.calcField_1769(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'V' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'R' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = fPofAWindow.calcMethod_1769(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_794(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = fPofAWindow.calcMethodHandle_589(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_894(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(fPofAWindow.class, "calcObject_793", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(fPofAWindow.class, "calcObject_794", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

