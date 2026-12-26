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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.ListView$ListItemView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.IFeatureUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WindowUtil3;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class ListViewUtil2
extends WindowContentHandlerBase {
    private final WindowUtil3 windowUtil3;
    public final /* synthetic */ WindowUtil3 windowUtil3_1;
    private static final long longValue = VectorUtil.calcUtil3_2(1886900348212175432L, -5932482528435632430L, MethodHandles.lookup().lookupClass()).calcLong_10(281270001333165L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void renderTextField(TextFieldComponent object, double d, double d2, WindowView windowView) {
        long l = longValue ^ 0x730E8D9DDAC9L;
        ListViewUtil2 listViewUtil2 = object2;
        Object object2 = object;
        object = listViewUtil2;
        int n = IFeatureUtil.getInt_91();
        WindowView windowView2 = windowView;
        IRenderer2D iRenderer2D = windowView2.getRenderer();
        windowView2.getFontRenderer();
        int n2 = n;
        Object object3 = object2;
        Object object4 = object3;
        Object object5 = object2;
        ((WindowContent)object5).isHovered(d, d2);
        Color color = ((ListViewUtil2)object).windowUtil3.getWindowColor(((WindowContent)object2).getWindow());
        double d3 = ((WindowContent)object3).getX();
        double d4 = ((WindowContent)object5).getY();
        double d5 = ((TextFieldComponent)object3).getWidth();
        double d6 = ((TextFieldComponent)object3).getHeight();
        iRenderer2D.drawRectangle(d3, d4, d5, d6, ColorUtils.transparency(Color.LIGHT_GRAY.getRGB(), 0.1f));
        if (n2 != 0) {
            if (((TextFieldComponent)object4).isFocused()) {
                iRenderer2D.drawRectangleOutline(d3, d4, d5, d6, 1.0f, color.getRGB());
            }
            object4 = object2;
        }
        ((TextFieldComponent)object4).renderContent(d, d2, windowView);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void renderButton(ButtonComponent var1_1, double var2_2, double var4_3, WindowView var6_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public void renderListItem(ListItemContent listItemContent, double d, double d2, WindowView object) {
        Iterator<ListView$Column> iterator;
        Object object2;
        double d3;
        double d4;
        double d5;
        double d6;
        Object object3;
        int n;
        IFontRenderer iFontRenderer;
        ListView listView;
        Object object4;
        long l;
        block10: {
            boolean bl;
            block9: {
                l = longValue ^ 0x69A8CC4635A5L;
                ListViewUtil2 listViewUtil2 = object4;
                object4 = object;
                object = listViewUtil2;
                Object object5 = object4;
                listView = ((WindowContent)object5).getRenderer();
                iFontRenderer = ((WindowContent)object5).getFontRenderer();
                n = IFeatureUtil.getInt_91();
                ListItemContent listItemContent2 = listItemContent;
                ListItemContent listItemContent3 = listItemContent;
                boolean bl2 = listItemContent3.isSelected();
                object3 = ((ListViewUtil2)object).windowUtil3.getWindowColor(listItemContent.getWindow());
                d6 = listItemContent2.getX();
                d5 = listItemContent3.getY();
                d4 = listItemContent2.getWidth();
                d3 = listItemContent2.getHeight();
                bl = bl2;
                if (n == 0) break block9;
                if (bl) {
                    listView.drawRectangle(d6, d5, d4, d3, ((Color)object3).getRGB());
                }
                object2 = object4;
                if (n == 0) break block10;
                bl = object2 instanceof ListView$ListItemView;
            }
            if (bl) {
                object2 = object4;
            } else {
                return;
            }
        }
        listView = (ListView$ListItemView)object2;
        listView = ((ListView$ListItemView)((Object)listView)).getListView();
        d6 += 2.0;
        Iterator<ListView$Column> iterator2 = iterator = listView.getColumns().iterator();
        while (iterator2.hasNext()) {
            object3 = iterator.next();
            object4 = listItemContent.getAsString((ListView$Column)object3);
            d4 = listView.getColumnWidth((ListView$Column)object3);
            double d7 = iFontRenderer.getStringWidth((String)object4);
            double d8 = d4 - 10.0;
            if (n != 0) {
                if (d7 > d8) {
                    IFontRenderer iFontRenderer2 = iFontRenderer;
                    long cfr_ignored_0 = 0x4ED5C7A607C73BBFL ^ l;
                    d3 = iFontRenderer2.getStringWidth("...");
                    long cfr_ignored_1 = 0x4BA3D084BBA741BFL ^ l;
                    object4 = iFontRenderer2.trimStringToWidth((String)object4, d4 - d3 - 6.0) + "...";
                }
                d7 = iFontRenderer.drawString((String)object4, d6, d5 + 1.0, -1);
                d8 = d6 + d4;
            }
            d6 = d8;
            iterator2 = iterator;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean handleMouseClicked(WindowContent var1_1, double var2_2, double var4_3, int var6_4, WindowView var7_5) {
        block5: {
            block6: {
                block8: {
                    block7: {
                        var8_6 = ListViewUtil2.longValue ^ 2466277759174L;
                        var10_7 = IFeatureUtil.getInt_91();
                        var11_8 = this;
                        v0 = var1_1 instanceof ComboBoxComponent;
                        if (var10_7 == 0) break block5;
                        if (!v0) break block6;
                        this = (ComboBoxComponent)var1_1;
                        if (!var7_5.getWindow().isFocused()) break block7;
                        v1 = var11_8.windowUtil3_1.comboBoxComponent_1;
                        if (var10_7 == 0) break block8;
                        if (v1 != null) {
                            v1 = var11_8.windowUtil3_1.comboBoxComponent_1;
                            if (var10_7 != 0) {
                                if (v1 == this) {
                                    v2 = this;
                                    v3 = v2.isOpen();
                                    if (var10_7 != 0) {
                                        v3 = v3 == 0 ? 3 >> 1 : 0;
                                    }
                                    v2.setOpen((boolean)v3);
                                    v4 = var11_8.windowUtil3_1;
                                    v5 = this;
                                    if (var10_7 != 0) {
                                        v5 = v5.isOpen() != false ? this : null;
                                    }
                                    v4.comboBoxComponent = v5;
                                    return 3 >> 1;
                                } else {
                                    ** GOTO lbl30
                                }
                            } else {
                                ** GOTO lbl29
                            }
                        }
                        break block7;
lbl29:
                        // 2 sources

                        break block8;
                    }
                    v1 = this;
                }
                v1.setOpen(5 >> 3);
            }
            v0 = super.handleMouseClicked(var1_1, var2_2, var4_3, var6_4, var7_5);
        }
        return v0;
    }

    public ListViewUtil2(WindowUtil3 windowUtil3, WindowUtil3 object) {
        ListViewUtil2 listViewUtil2 = object2;
        Object object2 = object;
        object = listViewUtil2;
        ((ListViewUtil2)object).windowUtil3_1 = windowUtil3;
        ((WindowContentHandlerBase)object)();
        ((ListViewUtil2)object).windowUtil3 = object2;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void renderComboBox(ComboBoxComponent var1_2, double var2_3, double var4_5, WindowView var6_6) {
        block11: {
            var7_7 = ListViewUtil2.longValue ^ 46652966649835L;
            var20_8 = this;
            v0 = var6_6;
            var6_6 = v0.getRenderer();
            var10_9 = v0.getFontRenderer();
            var11_10 = var20_8.windowUtil3.getWindowColor(var1_2.getWindow());
            var9_11 = IFeatureUtil.getInt_90();
            v1 = var1_2;
            v1.setHeight(var10_9.getFontHeight() + 2.0);
            var12_12 = v1.getX();
            var14_13 = v1.getY();
            var16_14 = v1.getWidth() + 12.0 + 2.0;
            var18_15 = v1.getHeight();
            v2 = var2_3 == var12_12 ? 0 : (var2_3 > var12_12 ? 1 : -1);
            if (var9_11 != 0) break block11;
            if (v2 < 0) ** GOTO lbl-1000
            cfr_temp_0 = var2_3 - (var12_12 + var16_14);
            v2 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
            if (var9_11 != 0) break block11;
            if (v2 > 0) ** GOTO lbl-1000
            v2 = var4_5 == var14_13 ? 0 : (var4_5 > var14_13 ? 1 : -1);
            if (var9_11 == 0) {
                if (v2 >= 0) {
                    cfr_temp_1 = var4_5 - (var14_13 + var18_15);
                    v2 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                    if (var9_11 == 0) {
                        ** if (v2 > 0) goto lbl-1000
lbl-1000:
                        // 1 sources

                        {
                            v2 = (double)(3 & 5);
                            ** GOTO lbl38
                        }
                    } else {
                        ** GOTO lbl34
                    }
                } else {
                    ** GOTO lbl33
                }
            }
            break block11;
lbl33:
            // 2 sources

            ** GOTO lbl-1000
lbl34:
            // 2 sources

            break block11;
lbl-1000:
            // 4 sources

            {
                v2 = (double)false;
            }
        }
        v3 = var0_1 = v2;
        if (var9_11 == 0) {
            if (v3 != false) {
                var20_8.windowUtil3_1.comboBoxComponent_1 = var1_2;
            }
            v3 = (double)var1_2.isOpen();
        }
        var2_4 = v3;
        v4 = var0_1;
        if (var9_11 != 0) ** GOTO lbl56
        if (v4 != false) {
            v4 = -1;
            v5 = var0_1;
        } else {
            v4 = (double)false;
lbl56:
            // 2 sources

            v5 = var0_1;
        }
        var6_6.drawOutlinedRectangle(var12_12, var14_13, var16_14, var18_15, 1.0f, ColorUtils.transparency((int)v4, v5 != false ? 0.1f : 0.35f), var11_10.getRGB());
        v6 = var14_13;
        v7 = var18_15;
        v8 = 2.0;
        if (var9_11 != 0) ** GOTO lbl69
        v6 = v6 + v7 / v8;
        v7 = 6.0;
        if (var2_4 != false) {
            v8 = 180.0;
            v9 = var11_10;
        } else {
            v8 = 0.0;
lbl69:
            // 2 sources

            v9 = var11_10;
        }
        var6_6.drawTriangle(var12_12 + var16_14 - 6.0, v6, v7, v8, v9.getRGB());
        var10_9.drawString(var1_2.getSelectedOption(), var12_12 + 2.0, var14_13 + 2.0, -1);
    }

    @Override
    public void renderCheckBox(CheckBoxComponent object, double d, double d2, WindowView object2) {
        block4: {
            long l = longValue ^ 0x58F9E35D169DL;
            ListViewUtil2 listViewUtil2 = object3;
            Object object3 = object;
            object = listViewUtil2;
            WindowView windowView = object2;
            object2 = windowView.getRenderer();
            IFontRenderer iFontRenderer = windowView.getFontRenderer();
            Object object4 = object3;
            Object object5 = object3;
            boolean bl = ((WindowContent)object5).isHovered(d, d2);
            Color color = ((ListViewUtil2)object).windowUtil3.getWindowColor(((WindowContent)object3).getWindow());
            d = ((WindowContent)object4).getX();
            d2 = ((WindowContent)object5).getY();
            double d3 = ((CheckBoxComponent)object4).getSize();
            int n = IFeatureUtil.getInt_90();
            boolean bl2 = bl;
            if (n == 0) {
                if (bl2) {
                    double d4 = d3;
                    object2.drawRectangle(d, d2, d4, d4, ColorUtils.transparency(-1, 0.1f));
                }
                double d5 = d3;
                object2.drawRectangleOutline(d, d2, d5, d5, 1.0f, color.getRGB());
                bl2 = ((CheckBoxComponent)object3).getValue();
            }
            if (n == 0) {
                if (bl2) {
                    Object object6 = object2;
                    object6.drawLine(d + d3 / 4.0 - 0.5, d2 + d3 / 2.0, d + d3 / 2.0 - 0.5, d2 + d3 - 2.0, 2.0f, color.getRGB());
                    object6.drawLine(d + d3 / 2.0 - 0.5, d2 + d3 - 2.0, d + d3 - 2.0 - 0.5, d2 + 2.0, 2.0f, color.getRGB());
                }
                bl2 = ((CheckBoxComponent)object3).getLabel().isBlank();
            }
            if (bl2) break block4;
            iFontRenderer.drawString(((CheckBoxComponent)object3).getLabel(), d + d3 + 2.0, d2 + d3 / 2.0 - iFontRenderer.getFontHeight() / 2.0, -1);
        }
    }

    @Override
    public void handleRenderContent(WindowContent windowContent, double d, double d2, WindowView object) {
        ListViewUtil2 listViewUtil2 = object2;
        Object object2 = object;
        object = listViewUtil2;
        super.handleRenderContent(windowContent, d, d2, (WindowView)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[94];
        listOfString_2 = new String[94];
        ListViewUtil2.doVoid_450();
        map = new HashMap(13);
        long l = longValue ^ 0x3A148AFD28EFL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00c9z<\u00b7e\u00bal\u00f0\u00dd\u00e9\u0003\u00fe\u00f1W\u0095\u00fc\u0010!\u008d<\u00ff\u00a7\u0081\u008e\u00d0\u00db0O\u00ab\u009bP]\u0081";
        int n2 = "\u00c9z<\u00b7e\u00bal\u00f0\u00dd\u00e9\u0003\u00fe\u00f1W\u0095\u00fc\u0010!\u008d<\u00ff\u00a7\u0081\u008e\u00d0\u00db0O\u00ab\u009bP]\u0081".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ListViewUtil2.calcString_319(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                ListViewUtil2.listOfString_2[1] = "java/lang/Double";
                ListViewUtil2.listOfString_2[7] = "java/lang/Integer";
                ListViewUtil2.listOfString_2[9] = "java/lang/Void";
                ListViewUtil2.listOfString_2[10] = "java/lang/Boolean";
                ListViewUtil2.listOfString_2[13] = "java/lang/Float";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_212(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_319(byte[] byArray) {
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

    private static String calcString_320(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x78B7;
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
            ListViewUtil2.listOfString_1[n2] = ListViewUtil2.calcString_319(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_507(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListViewUtil2.calcString_320(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_556(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_495(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 26;
            case 2 -> 48;
            case 3 -> 56;
            case 4 -> 14;
            case 5 -> 10;
            case 6 -> 58;
            case 7 -> 34;
            case 8 -> 21;
            case 9 -> 37;
            case 10 -> 23;
            case 11 -> 15;
            case 12 -> 43;
            case 13 -> 25;
            case 14 -> 40;
            case 15 -> 31;
            case 16 -> 39;
            case 17 -> 44;
            case 18 -> 19;
            case 19 -> 13;
            case 20 -> 45;
            case 21 -> 6;
            case 22 -> 9;
            case 23 -> 32;
            case 24 -> 50;
            case 25 -> 42;
            case 26 -> 20;
            case 27 -> 24;
            case 28 -> 1;
            case 29 -> 2;
            case 30 -> 3;
            case 31 -> 29;
            case 32 -> 49;
            case 33 -> 46;
            case 34 -> 7;
            case 35 -> 35;
            case 36 -> 28;
            case 37 -> 22;
            case 38 -> 8;
            case 39 -> 51;
            case 40 -> 36;
            case 41 -> 17;
            case 42 -> 4;
            case 43 -> 53;
            case 44 -> 47;
            case 45 -> 5;
            case 46 -> 41;
            case 47 -> 16;
            case 48 -> 0;
            case 49 -> 30;
            case 50 -> 62;
            case 51 -> 38;
            case 52 -> 11;
            case 53 -> 18;
            case 54 -> 33;
            case 55 -> 61;
            case 56 -> 52;
            case 57 -> 57;
            case 58 -> 27;
            case 59 -> 60;
            case 60 -> 59;
            case 61 -> 54;
            case 62 -> 12;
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
        ListViewUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_450() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "N_bc\r)RE`?\u0017=BF+.\u00135DCqc\u001e,H\u0003p$Q+HCa\"\brBBk9\u001a2U\u0003R$\u00118NZF\"\u0011(DCq";
        objectArray[1] = Double.TYPE;
        ListViewUtil2.listOfString_2[1] = "java/lang/Double";
        objectArray[2] = "S\u001b_q?6O\u0001]-%\"_\u0002\u0016<!*Y\u0007Lq,3UGM6c4U\u0007\\0:mk\u0000V;\"4t\bV;!&N+Y,(";
        objectArray[3] = "\r}\u000f=F\u0019\u0011g\ra\\\r\u0001dFpX\u0005\u0007a\u001c=U\u001c\u000b!\u000evU\u0018\u0017}\r=C\u0005\fk\u0007d\u001a;\u000ba\f|C";
        objectArray[4] = "\t}0O\u0013e\u0014hhmRh\fn";
        objectArray[5] = "iT{r~]uNy.dIeM2?`AcHhreEvJ2\u0167";
        objectArray[6] = "6\u0016^iaT6\u0016I5m[,]I+mN+,\u001br=";
        objectArray[7] = Integer.TYPE;
        ListViewUtil2.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = "PFB\t4\u001eL\\@U.\n\\_\u000bD*\u0002ZZQ\t'\u001bV\u001aWB(\u000fZF\u000bn\u0014\u000eQP@U#\u0019\rp";
        objectArray[9] = Void.TYPE;
        ListViewUtil2.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = Boolean.TYPE;
        ListViewUtil2.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "&p\f\u000fR?:j\u000eSH+*iEBL#,l\u001f\u000fI'9nE\u0569";
        objectArray[12] = "rsi~F+nik\"\\?~j 3X7xoz~U.t/{9\u001a)toj?Cp~n`$Q0i/m?Y.rok>@p^ik3_\u001cryM?Y.rok>@";
        objectArray[13] = Float.TYPE;
        ListViewUtil2.listOfString_2[13] = "java/lang/Float";
        objectArray[14] = "\f%u\u0016\r/\u0010?wJ\u0017;\u0000<<[\u00133\u00069f\u0016\u001e*\ny`]\u0011>\u0006%<^\u00104\u0017y[~\u00104\u0017\u0005wV\u001b?\u00112`";
        objectArray[15] = "\u0012E$G#6\u0019J5\b^.\nM<A";
        objectArray[16] = ".g\u000bF\bg2}\t\u001a\u0012s\"~B\u000b\u0016{${\u0018F\u0013\u007f1yB\u04e2";
        objectArray[17] = "\u001fk\\\u000f^4\u0003q^SD \u0013r\u0015BC3\u00157NUE-\u00037xN@.\u0002LOH@2";
        objectArray[18] = "__y\u0004y\u001eCE{Xc\nSF0Ig\u0002UCj\u0004j\u001bY\u0003kC%\u001cYCzE|ESBp^n\u0005D\u0003}Ef\u001b_C{D\u007fEsBsHd)_U]Ef\u001b_C{D\u007f";
        objectArray[19] = "\u001awU\u0017lD\u0004\u007fOX\u000bE\u0015dB\u0002-C";
        objectArray[20] = "\u001e5wP\u0011\u0013\u0015:f\u001fp\u001d\u001e1bE";
        objectArray[21] = "\u000e!0\u007fe\u001f\u0010)*0\u0007\u0003\u00174";
        objectArray[22] = "#\u0012\rfy8?\b\u000f:c,/\u000bD+g$)\u000e\u001efj=%N\u001f!%:%\u000e\u000e'|c/\u000f\u0004<n#8N&!x9\u0005\u0014\u000f%H\"\"\u0014\u000f&\u007f";
        objectArray[23] = "#*_@:6?0]\u001c \"/3\u0016\r$*)6L@)3%vM\u0007f4%6\\\u0001?m:1]\u0019f\u000f%+L8!&;|{\u0001$6!6";
        objectArray[24] = "Vaw7N\u0014J{ukT\u0000Zx>zP\b\\}d7]\u0011P=ep\u0012\u0016P}tvKOOzun\u0012-P`dOU\u0004N7\\pO\u0015pgutj\b\\d";
        objectArray[25] = "XE\\\u0017H=D_^KR)T\\\u0015ZV!RYO\u0017[8^\u0019NP\u0014?^Y_VMfA^^N\u0014\u0004^DOoS-@";
        objectArray[26] = "z(dR Qf2f\u000e:Ev1-\u001f>Mp4wR3T|tv\u0015|ay?n\u0019<PW;p\u0019";
        objectArray[27] = "\u0015xx\u0002\u001f#\tbz^\u00057\u0019a1O\u0001?\u001fdk\u0002\f&\u0013$jEC!\u0013d{C\u001ax\u0019eqX\b8\u000e$|C\u0000&\u0015dzB\u0019x.ogX+?\u001ff{o\u0002;\neqI\u0003\"";
        objectArray[28] = "4i1\u0014\\I(s3HF]8pxYBU>u\"\u0014OL25#S\u0000K2u2UY\u0012-r3M\u0000k2u2UYj2~!";
        objectArray[29] = "\u0003(pk[m\u001f2r7Ay\u000f19&Eq\t4ckHh\u0005tb,\u0007o\u00054s*^6\u000f5y1Lv\u0018tt*Dh\u00034r+]6./c1Fv/5z5Fv\t4c";
        objectArray[30] = "D%Ns]AX?L/GUH<\u0007>@FNyZ8[@B9Ns|Q_#@3H";
        objectArray[31] = "U\u0001u(4O\u000f\u0002~P?\u0019\u0019:\u0013i`\u000b\u000e\u000eu6mM\u001bk";
        objectArray[32] = "Y80H\u0001\u0010Zn1\u0017zCW\u007f\u0012A\u001fA:j1\u0012\u0000\u0017[g%IF,";
        objectArray[33] = "\u0015\u0001F6\\C\u0016WGi'\u0010\u001bF}7K\u0003\u0016:\u001bfX\u0014\u0013\\Dk\u001e\u0001v";
        objectArray[34] = "zp\u0010\u001cBc?+\u001f]\"8;\\\u0006L_\"-~a\u0018Ba.p\u000f[K:9\u0012";
        objectArray[35] = "T,u8ECWztg>\u0004ZkI\"S\u0004Lz}X\u0001\u001f\u000fys6B\u0016Tn\u0011fT\u001eO&.8TB\u000b\u0017";
        objectArray[36] = ";r`s8qz*$!^d\u0007w!r;1>$+t/\u000e;1a-a7h;g9^";
        objectArray[37] = "^\u0010LS\u0015\u0002\u0004\u0013G+\u001eT\u0012**\u0012AF\u0005\u001fLML\u0000\u0010z";
        objectArray[38] = "a]nATxlCnB&{=Q\r\u0000\\u6B\t\u001dJh0-?\u0019\u001cnkL2\rG(P\u0014f\u0003Mq6KkEX\u0014";
        objectArray[39] = "{F'|*]x\u0010&#Q\u0000c%9q*\u001au\u0011C#1Yv\u001f-`8\u0002a}";
        objectArray[40] = "\t\u0012vy=)BPtsYzHNa\u007f%}H/5\"!vV\u0016~`#|2";
        objectArray[41] = "'80\u0015\u0005=u\u007fq\u001du`5ju\u000e\tf3\u0007cV\u0010<*>o\u0018\u0010gI";
        objectArray[42] = "9\u0005\u0012\\o\u0018l\u0018\u0005^\u0014\u0016?\u0007.Xu\u00162\u0007n\f$\u00069\u001e\bS)@,{";
        objectArray[43] = "$j%\u00156*-/uIUu'n\u0007V\u000ef0s(BUuqirF>'zkw-<\u007fphuL1k+.N";
        objectArray[44] = "\u0019\f~M\t4\u0010I.\u0011jk\u001a\bU\u0018\u000bk\u0017\b\u0015LZ{\u001c\u0011s\u0013W=\tt";
        objectArray[45] = "hZ-\u0000\u0007Q7W5\u0015m\u01d1\f\f(]\u0003WbO!\u0006\u001452Y)\u001d\\\nlYuYm";
        objectArray[46] = "]=Cq25P#Cr@5\u0016$\u0004\u0017<#\r+\u0014L)<V7@-$(\rq{up&\u0007(\u001d*}`\u0012MB|?2\t+\u001dqy'lp\u0015vyh\u001dw\u0007(yYU}\u0004'%?\npB2@";
        objectArray[47] = "\r\u00038\u0002\bF\u0001B1\u001clNP\u0005\u001e\u0011\u0006LYy3\u001dV[\u0006\u0018>\t\r\u001d=";
        objectArray[48] = ";\u0010*<VF3\u000b96lM7\u0012\u000f/\u0000^:ni~\u0013I?\b6sU\\Z";
        objectArray[49] = "F.\b\bG#\u001c-\u0003pLu\n\n\t\u0016_B\u001b\"\u0002\u001dYu\fD_\u0000\u001b%\u0004(R\u001e\u001b&v";
        objectArray[50] = "j}\u0016(6@c8FtU\u001fiy\"q9\fd\u0005D *\u001bac\u001b-l\u000e\u0004";
        objectArray[51] = "D+\u001e<J\u000f\u001b&\u0006) \u056a }\u001baN\tN>\u0012:Yk";
        objectArray[52] = "v[*M.2fN'VU0{_\nL1\"sE:+;`)Q1\u0017i'hYA";
        objectArray[53] = "NJES\te\u0005\bGYm0\u001c\r^X\u0017\\NJES\te\u0005\bGYm";
        objectArray[54] = "\u0011pCTjr\u0017oX\u0011\u0014\u0122.g[\u0011}`O2F\u0006\u007f";
        objectArray[55] = "\u000eq\u00019Hl\u000fr\u0000&9fJ&\u001b\u0012TaL&\u0002']g0vT7RoV)YqG\n\t\u007f\u001b#\\lVr]693\u00000\u000f-_l\rv\u001aH\u0000:O$\u0001._7\t1duW0\t~\u0015rEn\tOZ\"Xr\u0001p\u0004\"\u000460";
        objectArray[56] = "\u0003\u0007oe'U\u000b\u001c|o\u001dK\u000f\u001fyzgz\u0005\u001fiz{Mb@%hvT\u0004\u001f(.c1[Ij|xW\u0004D,i\u001dS\u0019\u0016tqzW\u001e\u001fq\u0017#[\u0003\u0001$(}[_E\u0015";
        objectArray[57] = "r9?k\u0017pz\",a-uh\t\"rPo~+E&M,}%+eDwjG";
        objectArray[58] = "B\u00115pM=\u0003Iq\"+\u021d~\u0017r-\u0012<\u0017\u0011m6W";
        objectArray[59] = "\u0017I51s\u0013\\\u000b7;\u0017nm;\r\u000b@ev=\u001cW,\u0017T\u0012)ngUV\u0018";
        objectArray[60] = "Oy3\u001a\u0017MNz2\u0005fG\u000b.),\u001bW\u0015&0\u0006\nq\u001c,*\u0002\u0000D\u0015*VRVT\u001a\"0\r[\u0012\u000fGo[\u0019@\u0014!0V_Uq~f\u0014\rN\u0017!kR\u0018+Hw)\u0000\u0003M\u0017zo\u0015f\u001aI&n\u0006\u0007L\u00166.k[EK~g\u001a\\W\u0015~VV\b\u0011Hv'Q\u001aOHGh\u0001\u0007S@x6\u0001[\u0017q";
        objectArray[61] = "/p\"V2Y.s#ICSk'8}.Tm'!H'RV3;C\"Y|N~\u0017<Tt(!\u001azA\u0011wwX(Zw(z\u001e=?(~8L&Yws~YC\u0006!1,B%Y,w9'r\u0007pv*F$X`6G\u001a-\u0005(\u007f6\u001d?[(NyM\"G q'M~\u0003\u0011";
        objectArray[62] = "\u000fS\u0011}@@\u000eP\u0010b1JK\u0004\u000bHP@\\mM<NMT\u000b\u00121\bX1TDsZCW\u000bI5O&\b]\u000bgT@WPMr1\u001f\u0001\u0012\u001fiW@\fT\n\f\u0000\u001ePU\u0019mVA@\u0015t1_\u001c\b\\\u00056MB\bmJfP^\u0000R\u0014f\f\u001a1";
        objectArray[63] = "\u0001\u001e=\u0011\u0015%\f\nfW.%\u00131c\u0002H'hDgS@&\u0006\u0007n\bWD";
        objectArray[64] = "Zs`;2\u001a\u000fnw9I\u0014\\qG?-\u0016Zqq>\u000e\u0003Ml{4I\u0012T7fi(\u001f@l R";
        objectArray[65] = "\u0000h I\u0004\r\u0000a Hh^an+\t\u0012I\u0000c?RTr\bbtIS\u0013\u0005v/\u000fh";
        objectArray[66] = " ML\r6sv@D\b\fe1J\u001b\ftp1N\u001b\u001c}\u0019vMGN=hq_\u0019N\f(sBE\u001am~,R\u0005w1wq\u001aL\u00066e/\u001a}";
        objectArray[67] = "hAV7H#k\u0017Wh3pf\u0006r:Rpk\u00062n\u0003``\u001fT1\u000e&uz";
        objectArray[68] = "hb'#!Ce|' SS#szE/U8tpB4p8~c~SF<(e%2K(s#\u001ej\u001f&yzx5\u0012`l\u001fw6\u0015#)~z\"Ne\u0012";
        objectArray[69] = ";\b>N#Yn\u0015)LXC=\n\u0005_5^PI\"\u001f6Z>\n+D!8n\u001c#_i\u00070\u001c\u007f\u001bX";
        objectArray[70] = "ME\u0003kMQ\u0017F\b\u0013F\u0007\u0001u\buE\u0007\u0007B\u001f\u0013\u0017T\u0018^\u0014u\u0016W\u0019Ae";
        objectArray[71] = "nC\u0018i\f1fX\u000bc6:bA\"vW:oAb\"\u0006*dX\u0004}\u000blq=";
        objectArray[72] = "\\bV\u0002p\u001eZ}MG\u000e\u053bcuNGg\f\u0002 SPe";
        objectArray[73] = "<?t\u0004M\u0000}g0V+\u0390\u000093Y\u0012\u0001i?,BW";
        objectArray[74] = "\u001c?|K\u0012,\u0010q|\u0010qs\u001d~ev\u001dk\u001dd)\tH)M4\u0019";
        objectArray[75] = "Wd\u0012'\bm[%\u001b9le\nb.4\bw\n\u001eO=Td\u0005p\f4\u000fsg";
        objectArray[76] = "G]j>.\bN\u0018:bMYR~lb SUHm\u0006rX\u0011Kch1QJ\\\u0001";
        objectArray[77] = "\u000e\u0004iq\u00142\u0004\u0003%~%0\f\u0006\u001c}^#?\u001b5c%?\u0019\u0011>gH/\f\u001c%\u001c";
        objectArray[78] = "\u000eBD\u000b#T\u0002\fDP@\r\u000b\bg[0\u0011bLA\u000e.\u000f\f\u000fHU9m";
        objectArray[79] = "\r=\u000bnE\u0017\u0001|\u0002p!\u001fP;2uS\u001d=~YkJ\u0015[!T-_p";
        objectArray[80] = "o|ge\u0002\u0013c{l{`\u044b\u0005;o9YDt<}gYu";
        objectArray[81] = "pd+pIBqg*o8H431]BE'<!eU$wj1j]B(gw\u007f8\u001d~%%d^Bsc0\u0001\u0001\u001411+g^\u0019w$N8\b[%?(g\u0005\u001d0Zso\u0002\u001d\u007f+t}\\\u001dNd$`@\u0015q:$<\u0004$";
        objectArray[82] = "BI\u001cd\\\u001e\u0017T\u000bf'\u0004DK `F\u0010IK`4\u0017\u0000BR\u0006k\u001aFW7^gF\u0007\u0018\b\u0000g\u001aC)";
        objectArray[83] = "GA:.\u001d%WT75f'JE\u001a/\u00025B_\u000e)\n4G9>s\u001dtLRlx\u001fq'\u0000a7\r-A_lq\u0018H";
        objectArray[84] = "zhJ\u0013\"I{uJ\u000eM\u0017.{l\u0017+\u0014$xx\u0011)\u001f9\u0007\t\u0014<C#=LO3\u0002C<\u000e\u000e+\u001czwL\f!x";
        objectArray[85] = "iN\u0003lM^eI\br/\u01d6\u0003\t\u000b0\u0016\tr\u000e\u0019n\u00168";
        objectArray[86] = "'i\u000b@NWl+\tJ*\u0001q()i`n!:I\u001f\u001b\u001f&(\u0017\u001f*";
        objectArray[87] = "vqI=hF#l^?\u0013FfHM9u'\"o\r:qIafV-\u0013";
        objectArray[88] = "\tN\u0002\u0005\u001eESM\t}\u001b\u0005yC\u001a\u0010\u0000\u0013U$]M\u0005\u0015\\B\u0002@C\u00009\u001dT\u0002\u0011\u001b_BYD\u0004~\u0006D\\\u0013\u0018\u0010EM\u0007\u0004z";
        objectArray[89] = "N^\t.&4\u0005\u001c\u000b$BA<92\u001f\rW<2qs\u007fu\u0013\u0007H8=w\u0019";
        objectArray[90] = "<]\r:'4i@\u001a8\\::_.20)7#Hc#>2E\u0017ne+W";
        objectArray[91] = "~^:\u0019V%$]1a]s2k=\u0007^y14f\u0003C%.\u000e#XLdN";
        objectArray[92] = "s\\\u0003m\u0018;~B\u0003nj8/Pu7\f+\u0002AZ?\n+B\u0015\u000b/\u00012$J\u0006i\u0014W";
        Object[] objectArray2 = objectArray;
        objectArray[93] = "&!5okG%w40\u0010\u001a>W7fz\u001f(vQ0pC+x?sy\u0018<\u001a";
    }

    private static Class calcClass_397(long l, long l2) {
        Class<?> clazz = null;
        int n = ListViewUtil2.calcInt_495(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListViewUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1191(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1192(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1193(long l, long l2) {
        int n = ListViewUtil2.calcInt_495(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ListViewUtil2.calcClass_397(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListViewUtil2.calcClass_397(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListViewUtil2.calcField_1191(clazz3, string2, clazz2)) != null) {
                    ListViewUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListViewUtil2.calcField_1192(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListViewUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListViewUtil2.calcClass_397(1408855424252726L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1191(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1192(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1193(long l, long l2) {
        int n = ListViewUtil2.calcInt_495(l, l2);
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
                clazz3 = ListViewUtil2.calcClass_397(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListViewUtil2.calcClass_397(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListViewUtil2.calcMethod_1191(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListViewUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListViewUtil2.calcClass_397(1408855424252726L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListViewUtil2.calcMethod_1192(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListViewUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListViewUtil2.calcClass_397(1408855424252726L, 0L);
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

    private static MethodHandle calcMethodHandle_397(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'A' || c == '\u00c0' || c == 'U') {
                field = ListViewUtil2.calcField_1193(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListViewUtil2.calcMethod_1193(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'h' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_508(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListViewUtil2.calcMethodHandle_397(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_557(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListViewUtil2.class, "calcObject_507", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListViewUtil2.class, "calcObject_508", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

