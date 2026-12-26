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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.ColorUtil2;
import org.rusherhack.client.impl.HORIZONTALVERTICALMode;
import org.rusherhack.client.impl.SettingUtil4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public abstract class IPanelItemUtil
extends PanelItemBase<IPanelItemUtil> {
    private final Animation animation;
    public static final Color CONST_1509;
    public static final int intValue;
    private double doubleValue;
    private double doubleValue_1;
    private boolean boolValue;
    public static final Color CONST_1513;
    private static int intValue_1;
    private static final long longValue;
    private static final String string;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public void render(RenderContext object, double d, double d2) {
        block3: {
            Object object2;
            block4: {
                block5: {
                    boolean bl;
                    String[] stringArray;
                    block2: {
                        long l = longValue ^ 0x50767BFCCD5BL;
                        stringArray = ColorUtil2.getStringArray_9();
                        IPanelItemUtil iPanelItemUtil = object3;
                        Object object3 = object;
                        object = iPanelItemUtil;
                        bl = ((IPanelItemUtil)object).isEnabled_895();
                        if (stringArray == null) break block2;
                        if (!bl) break block3;
                        Object object4 = object;
                        object2 = object4;
                        ((IPanelItemUtil)object4).setIFontRenderer(((PanelItemBase)object4).getPanel().getFontRenderer());
                        if (stringArray == null) break block4;
                        bl = ((IPanelItemUtil)object2).boolValue;
                    }
                    if (bl) break block5;
                    object2 = object;
                    if (stringArray == null) break block4;
                    if (!((IPanelItemUtil)object2).animation.isPlaying()) break block3;
                }
                object2 = object;
            }
            ((IPanelItemUtil)object2).doRenderContext((RenderContext)object3, d, d2);
        }
    }

    @Override
    public double getHeight(boolean bl) {
        double d;
        block6: {
            Iterator<IPanelItemUtil> iterator;
            IPanelItemUtil iPanelItemUtil;
            String[] stringArray;
            IPanelItemUtil iPanelItemUtil2;
            block10: {
                boolean bl2;
                block8: {
                    block9: {
                        block7: {
                            long l = longValue ^ 0x391500551F58L;
                            boolean bl3 = bl;
                            iPanelItemUtil2 = this;
                            d = 0.0;
                            stringArray = ColorUtil2.getStringArray_9();
                            bl2 = bl3;
                            if (stringArray == null) break block7;
                            if (!bl2) break block6;
                            bl2 = iPanelItemUtil2.boolValue;
                        }
                        if (stringArray == null) break block8;
                        if (bl2) break block9;
                        bl2 = iPanelItemUtil2.animation.isPlaying();
                        if (stringArray == null) break block8;
                        if (!bl2) break block6;
                    }
                    iPanelItemUtil = iPanelItemUtil2;
                    if (stringArray == null) break block10;
                    bl2 = iPanelItemUtil.isEnabled_895();
                }
                if (!bl2) break block6;
                d += 1.0;
                iPanelItemUtil = iPanelItemUtil2;
            }
            Iterator<IPanelItemUtil> iterator2 = iterator = iPanelItemUtil.getList().iterator();
            while (iterator2.hasNext()) {
                IPanelItem iPanelItem = iterator.next();
                d += iPanelItem.getHeight((2 ^ 3) != 0) + 1.0;
                if (stringArray != null) {
                    iterator2 = iterator;
                    continue;
                }
                break block6;
            }
            if (iPanelItemUtil2.animation.isPlaying()) {
                d *= iPanelItemUtil2.animation.get();
            }
        }
        return 12.0 + d;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block15: {
            block13: {
                block12: {
                    block14: {
                        IPanelItemUtil.longValue = VectorUtil.calcUtil3_2(1618049533541554573L, -6860267703566765714L, MethodHandles.lookup().lookupClass()).calcLong_10(135177787600970L);
                        var19 = IPanelItemUtil.longValue ^ 7857936509186L;
                        IPanelItemUtil.listOfObject = new Object[99];
                        IPanelItemUtil.listOfString = new String[99];
                        IPanelItemUtil.doVoid_474();
                        var16_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var19 >>> 56);
                        for (var17_2 = 1; var17_2 < 8; ++var17_2) {
                            v2 = v2;
                            v2[var17_2] = (byte)(var19 << var17_2 * 8 >>> 56);
                        }
                        break block14;
lbl16:
                        // 1 sources

                        while (true) {
                            continue;
                            break;
                        }
                    }
                    var16_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var18_3 = var16_1.doFinal("d\u0098\u00c2K\u00cb\u009eW\u001f".getBytes("ISO-8859-1"));
                    ** while (true)
                    IPanelItemUtil.string = IPanelItemUtil.calcString_346(var18_3).intern();
                    IPanelItemUtil.map = new HashMap<K, V>(13);
                    var5_4 = Cipher.getInstance("DES/CBC/NoPadding");
                    v3 = SecretKeyFactory.getInstance("DES");
                    v4 = new byte[8];
                    v5 = v4;
                    v4[0] = (byte)(var19 >>> 56);
                    for (var6_5 = 1; var6_5 < 8; ++var6_5) {
                        v5 = v5;
                        v5[var6_5] = (byte)(var19 << var6_5 * 8 >>> 56);
                    }
                    var5_4.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                    var11_6 = new long[4];
                    var8_7 = 0;
                    var9_8 = "\u00fe[b\u00fd\u0080T\u000b\u00a8\u00db\u0001\u00f4\u00d0\u00fc/ob";
                    var10_9 = "\u00fe[b\u00fd\u0080T\u000b\u00a8\u00db\u0001\u00f4\u00d0\u00fc/ob".length();
                    var7_10 = 0;
                    while (true) {
                        var12_11 = var9_8.substring(var7_10, var7_10 += 8).getBytes("ISO-8859-1");
                        v6 = var11_6;
                        v7 = var8_7++;
                        v8 = ((long)var12_11[0] & 255L) << 56 | ((long)var12_11[1] & 255L) << 48 | ((long)var12_11[2] & 255L) << 40 | ((long)var12_11[3] & 255L) << 32 | ((long)var12_11[4] & 255L) << 24 | ((long)var12_11[5] & 255L) << 16 | ((long)var12_11[6] & 255L) << 8 | (long)var12_11[7] & 255L;
                        v9 = -1;
                        break block12;
                        break;
                    }
lbl47:
                    // 1 sources

                    while (true) {
                        v6[v7] = v10;
                        if (var7_10 < var10_9) ** continue;
                        var9_8 = "\u00112\u00fc7\u00a3\u00f4;\u00e3\u00a7,\u00fb\u0019\u00d4L\u0016\u00f0";
                        var10_9 = "\u00112\u00fc7\u00a3\u00f4;\u00e3\u00a7,\u00fb\u0019\u00d4L\u0016\u00f0".length();
                        var7_10 = 0;
                        while (true) {
                            var12_11 = var9_8.substring(var7_10, var7_10 += 8).getBytes("ISO-8859-1");
                            v6 = var11_6;
                            v7 = var8_7++;
                            v8 = ((long)var12_11[0] & 255L) << 56 | ((long)var12_11[1] & 255L) << 48 | ((long)var12_11[2] & 255L) << 40 | ((long)var12_11[3] & 255L) << 32 | ((long)var12_11[4] & 255L) << 24 | ((long)var12_11[5] & 255L) << 16 | ((long)var12_11[6] & 255L) << 8 | (long)var12_11[7] & 255L;
                            v9 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl60:
                    // 1 sources

                    while (true) {
                        v6[v7] = v10;
                        if (var7_10 < var10_9) ** continue;
                        break block13;
                        break;
                    }
                }
                var13_12 = v8;
                var15_13 = var5_4.doFinal(new byte[]{(byte)(var13_12 >>> 56), (byte)(var13_12 >>> 48), (byte)(var13_12 >>> 40), (byte)(var13_12 >>> 32), (byte)(var13_12 >>> 24), (byte)(var13_12 >>> 16), (byte)(var13_12 >>> 8), (byte)var13_12});
                v10 = ((long)var15_13[0] & 255L) << 56 | ((long)var15_13[1] & 255L) << 48 | ((long)var15_13[2] & 255L) << 40 | ((long)var15_13[3] & 255L) << 32 | ((long)var15_13[4] & 255L) << 24 | ((long)var15_13[5] & 255L) << 16 | ((long)var15_13[6] & 255L) << 8 | (long)var15_13[7] & 255L;
                switch (v9) {
                    default: {
                        ** continue;
                    }
                    ** case 0:
lbl73:
                    // 1 sources

                    ** continue;
                }
            }
            IPanelItemUtil.listOfLong = var11_6;
            IPanelItemUtil.listOfInteger = new Integer[4];
            var19 ^ 4953058820068994984L;
            IPanelItemUtil.intValue = 12;
            var0_14 = Cipher.getInstance("DES/CBC/NoPadding");
            v11 = SecretKeyFactory.getInstance("DES");
            v12 = new byte[8];
            v13 = v12;
            v12[0] = (byte)(var19 >>> 56);
            for (var1_15 = 1; var1_15 < 8; ++var1_15) {
                v13 = v13;
                v13[var1_15] = (byte)(var19 << var1_15 * 8 >>> 56);
            }
            break block15;
lbl91:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_14.init(2, (Key)v11.generateSecret(new DESKeySpec(v13)), new IvParameterSpec(new byte[8]));
        var2_16 = 653011538450241636L;
        var4_17 = var0_14.doFinal(new byte[]{(byte)(var2_16 >>> 56), (byte)(var2_16 >>> 48), (byte)(var2_16 >>> 40), (byte)(var2_16 >>> 32), (byte)(var2_16 >>> 24), (byte)(var2_16 >>> 16), (byte)(var2_16 >>> 8), (byte)var2_16});
        ** while (true)
        IPanelItemUtil.longValue_1 = ((long)var4_17[0] & 255L) << 56 | ((long)var4_17[1] & 255L) << 48 | ((long)var4_17[2] & 255L) << 40 | ((long)var4_17[3] & 255L) << 32 | ((long)var4_17[4] & 255L) << 24 | ((long)var4_17[5] & 255L) << 16 | ((long)var4_17[6] & 255L) << 8 | (long)var4_17[7] & 255L;
        7656262968643717274L ^ var19;
        IPanelItemUtil.CONST_1513 = ColorUtils.transparency(Color.BLACK, 50);
        2378675594668815723L ^ var19;
        IPanelItemUtil.CONST_1509 = new Color(0x64000000, (boolean)(4 ^ 5));
        IPanelItemUtil.listOfString[1] = "java/lang/Double";
        IPanelItemUtil.listOfString[7] = "java/lang/Boolean";
        IPanelItemUtil.listOfString[11] = "java/lang/Integer";
        IPanelItemUtil.listOfString[12] = "java/lang/Void";
        IPanelItemUtil.listOfString[18] = "java/lang/Float";
        IPanelItemUtil.listOfString[34] = "java/lang/Character";
    }

    public double getDouble_30() {
        long l = longValue ^ 0x35244AD805CFL;
        return this.doubleValue_1;
    }

    public void doRenderContext(RenderContext renderContext, double d, double d2) {
        block8: {
            long l = longValue ^ 0x61752FE0F6CCL;
            IPanelItemUtil iPanelItemUtil = this;
            Matrix3x2fStack matrix3x2fStack = renderContext.pose();
            String[] stringArray = ColorUtil2.getStringArray_9();
            IPanelItemUtil iPanelItemUtil2 = iPanelItemUtil;
            IRenderer2D iRenderer2D = iPanelItemUtil2.getPanel().getRenderer();
            float f = 13.0f;
            double d3 = iPanelItemUtil2.doubleValue + 2.0;
            double d4 = iPanelItemUtil2.doubleValue_1 + (double)f;
            double d5 = iPanelItemUtil2.getHeight((3 & 5) != 0) - (double)f + 1.0;
            IRenderer2D iRenderer2D2 = iRenderer2D;
            iRenderer2D2.scissorBox(0.0, f - 1.0f, iPanelItemUtil.getWidth(), d5);
            long cfr_ignored_2 = 0x4818CC34CE5877D2L ^ l;
            iRenderer2D2.drawRectangle(0.0, f - 1.0f, iPanelItemUtil.getWidth(), d5, 0x33000000);
            matrix3x2fStack.pushMatrix();
            matrix3x2fStack.translate(2.0f, f);
            Iterator<IPanelItemUtil> iterator = iPanelItemUtil.getList().iterator();
            String[] stringArray2 = stringArray;
            Iterator<IPanelItemUtil> iterator2 = iterator;
            while (iterator2.hasNext()) {
                block10: {
                    double d6;
                    IPanelItemUtil iPanelItemUtil3;
                    block9: {
                        iPanelItemUtil3 = iterator.next();
                        int n = 2 & 5;
                        if (stringArray2 == null) break block8;
                        double d7 = d4 + iPanelItemUtil3.getHeight((3 & 5) != 0) - (iPanelItemUtil.getPanel().getY() + (double)f);
                        d6 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                        if (stringArray2 != null) {
                            double d8;
                            if (d6 < 0) {
                                n = 4 ^ 5;
                            }
                            d6 = (d8 = d4 - (iPanelItemUtil.getPanel().getY() + iPanelItemUtil.getPanel().getHeight() + (double)f)) == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                        }
                        if (stringArray2 == null) break block9;
                        if (d6 > 0) {
                            n = 5 >> 2;
                        }
                        iPanelItemUtil3.doDouble_3(d3, d4);
                        if (stringArray2 == null) break block10;
                        d6 = n;
                    }
                    if (d6 == false) {
                        iPanelItemUtil3.render(renderContext, d, d2);
                    }
                    matrix3x2fStack.translate(0.0f, (float)(iPanelItemUtil3.getHeight(3 >> 1) + 1.0));
                    d4 += iPanelItemUtil3.getHeight((2 ^ 3) != 0) + 1.0;
                }
                iterator2 = iterator;
            }
            matrix3x2fStack.popMatrix();
            iRenderer2D.popScissorBox();
        }
    }

    public List<IPanelItemUtil> getList() {
        long l = longValue ^ 0x58CDC2E2543L;
        IPanelItemUtil iPanelItemUtil2 = arrayList;
        ArrayList arrayList = new ArrayList(iPanelItemUtil2.getSubItemList());
        arrayList.removeIf(iPanelItemUtil -> {
            long l = longValue ^ 0x2E459520115DL;
            String[] stringArray = ColorUtil2.getStringArray_9();
            boolean bl = iPanelItemUtil.isVisible();
            if (stringArray != null) {
                if (!bl) {
                    return (3 & 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        return arrayList;
    }

    @Override
    public double getWidth() {
        long l = longValue ^ 0x65C19B7B80FCL;
        String[] stringArray = ColorUtil2.getStringArray_9();
        IPanelItemUtil iPanelItemUtil = this;
        IPanelItemUtil iPanelItemUtil2 = this = (IPanelItemUtil)iPanelItemUtil.getParent();
        if (stringArray != null) {
            if (iPanelItemUtil2 != null) {
                IPanelItemUtil iPanelItemUtil3 = this;
                if (stringArray != null) {
                    if (iPanelItemUtil3.getParent() != null) {
                        return this.getWidth() - 2.0;
                    }
                    iPanelItemUtil3 = this;
                }
                return iPanelItemUtil3.getWidth() - 3.0;
            }
            iPanelItemUtil2 = iPanelItemUtil;
        }
        return iPanelItemUtil2.getPanel().getWidth() - 4.0;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        block2: {
            long l = longValue ^ 0x616F77E8551DL;
            String[] stringArray = ColorUtil2.getStringArray_9();
            IPanelItemUtil iPanelItemUtil = this;
            Object object = this = iPanelItemUtil.getList().iterator();
            while (object.hasNext()) {
                ((IPanelItemUtil)this.next()).mouseReleased(d, d2, n);
                if (stringArray != null) {
                    object = this;
                    continue;
                }
                break block2;
            }
            super.mouseReleased(d, d2, n);
        }
    }

    public boolean isEnabled_892() {
        double d;
        block4: {
            block5: {
                double d2;
                block2: {
                    block3: {
                        long l = longValue ^ 0xF26D4F3E4EEL;
                        String[] stringArray = ColorUtil2.getStringArray_9();
                        double d3 = this.getDouble_30() + this.getHeight((3 & 5) != 0) - this.getPanel().getY();
                        d2 = d3 == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                        if (stringArray == null) break block2;
                        if (d2 < 0) break block3;
                        double d4 = this.getDouble_30() - (this.getPanel().getY() + this.getPanel().getHeight());
                        d = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                        if (stringArray == null) break block4;
                        if (d <= 0) break block5;
                    }
                    d2 = 1.0;
                }
                return (boolean)d2;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    public void setBool_25(boolean n) {
        IPanelItemUtil iPanelItemUtil;
        long l = longValue ^ 0x5CDDDC7BF597L;
        String[] stringArray = ColorUtil2.getStringArray_9();
        int n2 = n;
        IPanelItemUtil iPanelItemUtil2 = iPanelItemUtil = this;
        if (stringArray != null) {
            if (iPanelItemUtil2.boolValue == n2) {
                return;
            }
            iPanelItemUtil2 = iPanelItemUtil;
            iPanelItemUtil.boolValue = n2;
        }
        Animation animation = iPanelItemUtil2.animation;
        int n3 = n2;
        if (stringArray != null) {
            n3 = n3 == 0 ? 5 >> 2 : 0;
        }
        animation.setDirection(n3 != 0).play();
    }

    public boolean calcBool_49(double d, double d2) {
        long l = longValue ^ 0x2B659D0C5C62L;
        return this.isHovered(d, d2, (3 & 4) != 0);
    }

    public boolean isEnabled_895() {
        long l = longValue ^ 0x68FC0F20D5FAL;
        String[] stringArray = ColorUtil2.getStringArray_9();
        boolean bl = this.getList().isEmpty();
        if (stringArray != null) {
            if (!bl) {
                return (2 ^ 3) != 0;
            }
            bl = false;
        }
        return bl;
    }

    public boolean isEnabled_896() {
        long l = longValue ^ 0x50DCF9A55221L;
        return this.boolValue;
    }

    public void doDouble_3(double d, double d2) {
        long l = longValue ^ 0xD823B6B99C6L;
        IPanelItemUtil iPanelItemUtil = this;
        iPanelItemUtil.doubleValue = d;
        iPanelItemUtil.doubleValue_1 = d2;
    }

    public IPanelItemUtil(PanelBase<?> panelBase, IPanelItemUtil iPanelItemUtil) {
        long l = longValue ^ 0x5182A669650DL;
        IPanelItemUtil iPanelItemUtil2 = iPanelItemUtil3;
        IPanelItemUtil iPanelItemUtil3 = iPanelItemUtil;
        iPanelItemUtil = iPanelItemUtil2;
        super(panelBase, iPanelItemUtil3);
        IPanelItemUtil iPanelItemUtil4 = iPanelItemUtil;
        iPanelItemUtil.animation = new Animation(Easing.BEZIER_CURVE, longValue_1);
        iPanelItemUtil.boolValue = 3 ^ 3;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public boolean mouseClicked(double var1_1, double var3_2, int var5_3) {
        block10: {
            block11: {
                block8: {
                    block9: {
                        var6_4 = IPanelItemUtil.longValue ^ 115529476914537L;
                        var8_5 = ColorUtil2.getStringArray_9();
                        var9_6 = this;
                        v0 = var5_3;
                        if (var8_5 == null) break block8;
                        if (v0 == (2 ^ 3)) break block9;
                        v0 = var5_3;
                        if (var8_5 == null) break block10;
                        if (v0 != 2) break block11;
                    }
                    v0 = (int)var9_6.isEnabled_895();
                }
                if (var8_5 == null) break block10;
                if (v0 != 0) {
                    v0 = (int)var9_6.calcBool_49(var1_1, var3_2);
                    if (var8_5 != null) {
                        if (v0 != 0) {
                            v1 = var9_6;
                            v2 = v1.boolValue;
                            if (var8_5 != null) {
                                v2 = v2 == 0 ? 3 >> 1 : 0;
                            }
                            v1.setBool_25((boolean)v2);
                            return (boolean)(4 ^ 5);
                        } else {
                            ** GOTO lbl32
                        }
                    } else {
                        ** GOTO lbl31
                    }
                }
                break block11;
lbl31:
                // 2 sources

                break block10;
            }
            v0 = (int)var9_6.boolValue;
        }
        if (var8_5 != null) {
            if (v0 != 0) {
                this = var9_6.getList().iterator();
                while (this.hasNext()) {
                    v3 = ((IPanelItemUtil)this.next()).mouseClicked(var1_1, var3_2, var5_3);
                    while (v3) {
                        v3 = 3 & 5;
                        if (var8_5 == null) continue;
                        return v3;
                    }
                }
            }
            v0 = 0;
        }
        return (boolean)v0;
    }

    public IPanelItemUtil calcIPanelItemUtil_1(double d, double d2) {
        block5: {
            IPanelItemUtil iPanelItemUtil;
            block6: {
                IPanelItemUtil iPanelItemUtil2;
                IPanelItemUtil iPanelItemUtil3;
                String[] stringArray;
                block4: {
                    long l = longValue ^ 0x3DCE147B1C74L;
                    stringArray = ColorUtil2.getStringArray_9();
                    iPanelItemUtil2 = iPanelItemUtil3 = iterator;
                    if (stringArray == null) break block4;
                    if (!iPanelItemUtil2.isHovered(d, d2, 5 >> 2)) break block5;
                    iPanelItemUtil2 = iPanelItemUtil3;
                }
                Iterator<IPanelItemUtil> iterator = iPanelItemUtil2.getList().iterator();
                while (iterator.hasNext()) {
                    IPanelItemUtil iPanelItemUtil4 = ((IPanelItemUtil)iterator.next()).calcIPanelItemUtil_1(d, d2);
                    while (iPanelItemUtil4 != null) {
                        IPanelItemUtil iPanelItemUtil5;
                        iPanelItemUtil4 = iPanelItemUtil5;
                        if (stringArray == null) continue;
                        return iPanelItemUtil4;
                    }
                }
                iPanelItemUtil = iPanelItemUtil3;
                if (stringArray == null) break block6;
                if (!iPanelItemUtil.calcBool_49(d, d2)) break block5;
                iPanelItemUtil = iPanelItemUtil3;
            }
            return iPanelItemUtil;
        }
        return null;
    }

    @Override
    public boolean charTyped(char c) {
        Iterator<IPanelItemUtil> iterator;
        long l = longValue ^ 0x6CD9BF80677EL;
        IPanelItemUtil iPanelItemUtil = iterator;
        iterator = iPanelItemUtil.getList().iterator();
        String[] stringArray = ColorUtil2.getStringArray_9();
        while (iterator.hasNext()) {
            boolean bl = ((IPanelItemUtil)iterator.next()).charTyped(c);
            while (bl) {
                bl = 5 >> 2;
                if (stringArray == null) continue;
                return bl;
            }
        }
        return false;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        Iterator<IPanelItemUtil> iterator;
        long l = longValue ^ 0x34E4F7C94F3CL;
        IPanelItemUtil iPanelItemUtil = iterator;
        iterator = iPanelItemUtil.getList().iterator();
        String[] stringArray = ColorUtil2.getStringArray_9();
        while (iterator.hasNext()) {
            boolean bl = ((IPanelItemUtil)iterator.next()).keyTyped(n, n2, n3);
            while (bl) {
                bl = 3 >> 1;
                if (stringArray == null) continue;
                return bl;
            }
        }
        return false;
    }

    public double getDouble_31() {
        long l = longValue ^ 0x65A44E36C222L;
        return this.doubleValue;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void setIFontRenderer(IFontRenderer iFontRenderer) {
        long l = longValue ^ 0x196C686C96F0L;
        String[] stringArray = ColorUtil2.getStringArray_9();
        IPanelItemUtil iPanelItemUtil = string;
        boolean bl = ((HORIZONTALVERTICALMode)((Object)SettingUtil4.CONST_3937.getValue())).equals((Object)HORIZONTALVERTICALMode.VERTICAL);
        if (stringArray != null) {
            if (bl) {
                int n;
                int n2 = n = 3 >> 2;
                while (true) {
                    int n3;
                    if (iPanelItemUtil.boolValue) {
                        n3 = 2 ^ 3;
                        if (stringArray != null) {
                            // empty if block
                        }
                    } else {
                        n3 = 3;
                    }
                    if (n2 >= n3) return;
                    double d = 3 - 3 * n;
                    int n4 = 5 >> 2;
                    iFontRenderer.drawString(".", iPanelItemUtil.getWidth() - 5.0, d, -1);
                    n2 = ++n;
                }
            }
            bl = iPanelItemUtil.boolValue;
        }
        String string = bl ? "." : Version.calcString_1252(IPanelItemUtil.string);
        IFontRenderer iFontRenderer2 = iFontRenderer;
        double d = iFontRenderer2.getStringWidth(string);
        iFontRenderer2.drawString(string, iPanelItemUtil.getWidth() - d - 1.0, 2.0, -1);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isHovered(double d, double d2, boolean bl) {
        long l = longValue ^ 0x5007C036BF22L;
        String[] stringArray = ColorUtil2.getStringArray_9();
        boolean bl2 = bl;
        IPanelItemUtil iPanelItemUtil = this;
        int n = iPanelItemUtil.getPanel().isHovered(d, d2);
        if (stringArray == null) return n != 0;
        if (n == 0) return 0 != 0;
        double d3 = d - iPanelItemUtil.doubleValue;
        n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
        if (stringArray == null) return n != 0;
        if (n < 0) return 0 != 0;
        double d4 = d - (iPanelItemUtil.doubleValue + iPanelItemUtil.getWidth());
        n = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
        if (stringArray == null) return n != 0;
        if (n > 0) return 0 != 0;
        double d5 = d2 - iPanelItemUtil.doubleValue_1;
        n = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
        if (stringArray == null) return n != 0;
        if (n < 0) return 0 != 0;
        double d6 = d2 - (iPanelItemUtil.doubleValue_1 + iPanelItemUtil.getHeight(bl2) + 0.5);
        n = d6 == 0.0 ? 0 : (d6 < 0.0 ? -1 : 1);
        if (stringArray == null) return n != 0;
        if (n > 0) return 0 != 0;
        return 3 >> 1;
    }

    public static void setInt_21(int n) {
        intValue_1 = n;
    }

    public static int getInt_62() {
        return intValue_1;
    }

    public static int getInt_63() {
        boolean bl = false;
        return 24;
    }

    private static IdentifierException calcclass_151_223(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_346(byte[] byArray) {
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

    private static int calcInt_529(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x71C9;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            IPanelItemUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_530(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = IPanelItemUtil.calcInt_529(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_594(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_531(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 17;
            case 1 -> 28;
            case 2 -> 26;
            case 3 -> 35;
            case 4 -> 0;
            case 5 -> 52;
            case 6 -> 56;
            case 7 -> 18;
            case 8 -> 13;
            case 9 -> 33;
            case 10 -> 20;
            case 11 -> 53;
            case 12 -> 46;
            case 13 -> 63;
            case 14 -> 48;
            case 15 -> 40;
            case 16 -> 42;
            case 17 -> 50;
            case 18 -> 9;
            case 19 -> 31;
            case 20 -> 58;
            case 21 -> 6;
            case 22 -> 38;
            case 23 -> 30;
            case 24 -> 60;
            case 25 -> 3;
            case 26 -> 7;
            case 27 -> 16;
            case 28 -> 51;
            case 29 -> 29;
            case 30 -> 24;
            case 31 -> 1;
            case 32 -> 8;
            case 33 -> 39;
            case 34 -> 23;
            case 35 -> 22;
            case 36 -> 15;
            case 37 -> 59;
            case 38 -> 47;
            case 39 -> 54;
            case 40 -> 37;
            case 41 -> 44;
            case 42 -> 62;
            case 43 -> 36;
            case 44 -> 25;
            case 45 -> 57;
            case 46 -> 34;
            case 47 -> 27;
            case 48 -> 43;
            case 49 -> 45;
            case 50 -> 61;
            case 51 -> 41;
            case 52 -> 49;
            case 53 -> 14;
            case 54 -> 12;
            case 55 -> 2;
            case 56 -> 4;
            case 57 -> 55;
            case 58 -> 11;
            case 59 -> 10;
            case 60 -> 19;
            case 61 -> 21;
            case 62 -> 32;
            default -> 5;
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
        IPanelItemUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_474() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "dTw\u0000nzxNu\\tnhM>MpfnHd\u0000ub{J>\u0173";
        objectArray[1] = Double.TYPE;
        IPanelItemUtil.listOfString[1] = "java/lang/Double";
        objectArray[2] = "`12\u0018wp|+0Dmdl({Uilj-!\u0018dufm _+un-0Z+Un-0ZLqj.\u0017Wv`";
        objectArray[3] = "{pSB\nJgjQ\u001e\u0010^wi\u001a\u000f\u0014Vql@B\u0019O},A\u0005VOulQ\u0000VoulQ\u0000:^gg";
        objectArray[4] = "\u007f\\\u0017'KDcF\u0015{QPsE^jUXu@\u0004'P\\`B^\u00f9";
        objectArray[5] = "\u0014\u0016m~\u001f2a6fq\u000e}\u001c.uv\u00074t";
        objectArray[6] = "*n\t\u0015:?6t\u000bI +&w@X$# r\u001a\u0015):,2\u001bRf\u000f)y\u0003^&>\u0007}\u001d^";
        objectArray[7] = Boolean.TYPE;
        IPanelItemUtil.listOfString[7] = "java/lang/Boolean";
        objectArray[8] = "THU{)cTHB'%lN\u0003B9%yIr\u0010`u";
        objectArray[9] = "\u0019\u001cM)\u0010]\u001b\u0002\u0004J\u001bF\u0004\u0007R4\u0002\u0000\u0010=^f\u0019Y";
        objectArray[10] = "zM`K]ifWb\u0017G}vT)\u0006CupQsKNl|\u0011u\u0000AxpM),}y{[b\u0017Jn'{";
        objectArray[11] = Integer.TYPE;
        IPanelItemUtil.listOfString[11] = "java/lang/Integer";
        objectArray[12] = Void.TYPE;
        IPanelItemUtil.listOfString[12] = "java/lang/Void";
        objectArray[13] = "sSR\u0017mwoIPKwc\u007fJ\u001bZskyOA\u0017~ru\u000fG\\qfyS\u001bkzlxDGzplhDMM";
        objectArray[14] = "!7Ss8(??I<_).$Dfy/";
        objectArray[15] = "I\u0000ywL'B\u000fh8-)I\u0004lb";
        objectArray[16] = "?\u0019++\u0018v#\u0003)w\u0002b3\u0000bf\u0006j5\u00058+\u000bs9E>`\u0004g5\u0019bL9`9\u0018?j\u0018b2\u0007)";
        objectArray[17] = "I\u0003W\u0011\u0006/W\u000bM^d3P\u0016";
        objectArray[18] = Float.TYPE;
        IPanelItemUtil.listOfString[18] = "java/lang/Float";
        objectArray[19] = ";\u0005\u0006S@P9\u001bO0KK&\u001e\u0019NR\r2";
        objectArray[20] = "Gn[LM3[tY\u0010W'Kw\u0012\u0001P4M2U\fK#Zz]\u0001Z5\u0006Ut\rI#Z}^\u000eZ";
        objectArray[21] = "`$o\u0011*\f}173k\u0001e7";
        objectArray[22] = "\u001c\u0012\u00195Z\u0016\u0000\b\u001bi@\u0002\u0010\u000bPxG\u0011\u0016N\u000boA\u000f\u0000N=tD\f\u00015\nrD\u0010";
        objectArray[23] = "-\u0019p\u0017K}1\u0003rKQi!\u00009ZVz'EvWPe#\u001f~VW&\u0003\u0005~TX|+\u0004y";
        objectArray[24] = ")vhR\u0003\u007f5lj\u000e\u0019k%o!\u001f\u001dc#j{R\u0010z/*}\u0019\u001fn#v!\u001a\u001ed2*F:\u001ed2Vj\u0012\u0015o4a}";
        objectArray[25] = "\u000e-?$\\B\u00127=xFV\u00024viB^\u00041,$OG\bq-c\u0000G\u00001=f\u0000~1>6oB~\u0015:5";
        objectArray[26] = "\u000ft\u0010;\u0016L\u0013n\u0012g\fX\u0003mYv\bP\u0005h\u0003;\rT\u0010jY\u0551";
        objectArray[27] = "\u0014Ex\u000e&\u0004\b_zR<\u0010\u0018\\1C;\u0003\u001e\u0019lE \u0005\u0012Yx\u000e\u0011\u001f\u000eZLE \u0005\u0012Yx";
        objectArray[28] = "J4Z{\u0004]V.X'\u001eIF-\u00136\u0019Z@hN0\u0002\\L(Z{%MQ2T;\u0011";
        objectArray[29] = "-r>8\u0018<&}/we$5z&>";
        objectArray[30] = "?a3&\rL#{1z\u0017X3xzk\u0013P5} &\u0016T \u007fz\u03c6";
        objectArray[31] = "\b\u0007\u000fl\u001by\u0014\u001d\r0\u0001m\u0004\u001eF!\u0006~\u0002[\u001d6\u0000`\u0014[>'\u001b\u007f\u000e\u001a\u0006";
        objectArray[32] = "dF]\b;\nx\\_T!\u001eh_\u0014E%\u0016nZN\b \u0012{X\u0014\u015a";
        objectArray[33] = "\u0018z\u0012i9d\u0004`\u00105#p\u0014c[$$c\u0012&\u0014)\"|\u0016|\u001c(%?2i\u0006.%v";
        objectArray[34] = Character.TYPE;
        IPanelItemUtil.listOfString[34] = "java/lang/Character";
        objectArray[35] = "\u000bS[\u001f[`\u0015[AP\u0013`\u000fQY\u0017\u001a{Ob_\u001b\u0011|\u0002SY\u001b";
        objectArray[36] = "\\D\u0014\u00116\u0002B_^\u000bL\u0516=L^\u0005t\u001eS\u001dE\u0011*";
        objectArray[37] = "\u0007Pd\u0007P:\u0005Se=\u01caGYVg_\u0003{\bGi\u00033wY[tYV%TWw=";
        objectArray[38] = "\u0001o}\u000f\u000e`\nt`\u0013j4\u000ea\\\u0000\u000e&\u000e\u001dk\u0011\u000b)\u0006qaQPfc";
        objectArray[39] = "uo(\u00136\u0004wl))\u019byvl-M0\u001c/;|VU";
        objectArray[40] = "\u0004>?*dXU/1vT\u000b\t(\b4.\u0005\u0002;\f)8\u0018\u0004T0/)\u001e\u00180m,k\u0014d.6#9\\\u0001=m8T";
        objectArray[41] = "\u001bP\u0000\b\\X\u0019S\u00012T%ON\u0002L_H\u001a@TU?";
        objectArray[42] = "bS;YC\u0012c\u0013l\u0003,\u0007`\u0012\u001cSV\u0011f\u00121UJ|0\u0001:VI\u0019iVkM,\u00130\u0005;]B\u0012pRa2";
        objectArray[43] = "/\u0014\u0011k\u000e(-\u0017\u0010Q\u02d7U.\u0004@`\u001c,r\u0003\u001e1meq\u001f\u00015\b7|\u0013\u0002Q";
        objectArray[44] = "@\f\u0017dD8AL@>+7Ti\u0018fZ7I^|2D<KT\u0019k\u0013mP1";
        objectArray[45] = "\u0001\u0015f\u000e`aT\u001b0\u0017\u0000m\u0017\nq\u0019|k\u0011g:\u000b>0\u0012\u0002pA{0k";
        objectArray[46] = "<Q&j6\u0018a_-rD\u0019!\u001cut?t1\u0019}b!\u0018;Y&-DI7\u000bxu!\u0010`Zc\u0010";
        objectArray[47] = "\\|\r2kH\rm\u0003n[\u0018F\u007f\u001e\u000b'\u000e]p\u000eP8\u0013Al\u001d4e\u0010\u0003fa*>\u001fQ.\u00049e\u0004<l\u0004;6LY\u007f_ [K@(P!\"\u0017Gv\u0001P!\u0011W{Y52JL\u0016";
        objectArray[48] = "\u0003EuE/=\u0001Ft\u007f\u04ee@\fEf\u001e-$CBt\u000eL:XBwG))\u0003Y\u001a\u0005)+P\u0011\u007f\u0016r0=\u0019z\u00183$XKw\u00140@";
        objectArray[49] = "o3\u0019_8Hm0\u0018e>R,$\u001b.?T:<\u001b\t[O44\u001b]>\\o/v\u001f>^<g\u0013\feEQ`\n[jD(<\r\u0005;5l0\u001c\u0001>P5gM\u001a[";
        objectArray[50] = "u4F\u0001!Uw7G;\u0158(1=BVzM\"fY";
        objectArray[51] = "d4\u0012\u0004-)etE^B?o`\bo-z`b\u0016\u0001,:78y";
        objectArray[52] = "}~S\u0013wc(p\u0005\n\u0017tziY\u0013zOy\fY\u000b||(bYR{>\u00171Q\u0007skrh\u0006Vh\u000e";
        objectArray[53] = "j$\u001e\u0004\u000fv3$B]l`/tZ<\u0001g)tC\t\baUg@\r\u000140t\u001b\u0016lv0vH^\tekm%\u001c\tg8%@\u000fR|Ug@\r\u000140t\u001b\u0016l3)#\u0014\u0017\u0015o.}Ef\\l2bA\u0003\u000ea>a%";
        objectArray[54] = ".\u007fmd\\okxc ?\u0202\u0015{o\"\u000f6*z,1BW";
        objectArray[55] = "i\u0002]\u0005{0&\u0005O\u0015\u001a,?\u0015Ld$$3S\u001e\u001ea-#\u001c!";
        objectArray[56] = "\u000f^B\u0015d\u000f\u001b\u001d\u0000@\u001b>&o1l\u001b\u0019\u001a\u001e@P`\rY\\\u0015";
        objectArray[57] = "pMkK\u0015hzKaAe9\u0014L6\r\u001fip\u00115O\u0015\u0015wH,\n\u0019q*Kn\u0000e";
        objectArray[58] = "LN~\u0004&\\NM\u007f>\u01b2!\bGzS}D\u001b\u001ca>?D\u0019O)[,\u001f\u0002\"/R*\u001b\u0011_-Q+!";
        objectArray[59] = "6}Vj\u0012To>\u000bw)N-^\u000brHE2mj4FE2e\u000fm\u0011\u0014)\u0000";
        objectArray[60] = "K6ZQX,I5[kZ*5=K\u0006A<\u0019ZO\u000eP<M?\\UKQ\u000f?^\u0006\u00034\u001cdEk\u0006>\u001f>P\u000e_iN%5VT;\u0011?P\u000f\u0003j\nZ";
        objectArray[61] = "+gW\\\u001c])dVf\u001aGhpU<\u0012DxbC\u000b\u0013 onS\u000bGE|5Hf\u0005E~f\u0000\u0003\u0016\u001ee\u000b\u0007\u001aA\u0011dr[\u001d\u001f@\u0015;X\u0001\u0000DpiU\r\u0003 ";
        objectArray[62] = "=3\u001ajZ\\x:\n%eZy*\u0017,\u0001O\u007f.q<\u0018\u001eb#\u00124\u001c\u0018>C\u001a*]Gc \u0012.[\u001b\u0003/\u0012l\u0007J{z\u0016+\u0014&";
        objectArray[63] = "FC\u007foe9EAbyZi\u0011^Js<z&Obx7|\u0011X\u0004t0j\u001e\u00128%!dB\"";
        objectArray[64] = "a'\u00180\u0007[b%\u0005&8\u000b6:9&^\b6<\u000e18[b}\u0001(B\u0002b!XK";
        objectArray[65] = "5\u001b=<\u0012/7\u0018<\u0006\u0465RdJ9m\u001e<e\nn7";
        objectArray[66] = "@:\u0001\u0012`\b\u00053\u0011]_\n\u00031\nj6\u000e\u0004+\u001a/a\u0002\u0015wUU$\u000b\u00058j";
        objectArray[67] = "\u0007\r\u001fr\u001a(\u0005\u000e\u001eH\u00a7U\u0006\u001dNy\b,Z\u001a\u0010(y";
        objectArray[68] = "U\t5XhC\u0011VkS\u0014\u0017\u0004\u0012QWx\u0004\tntS\u007f\u0015Q\u000bg\bdx";
        objectArray[69] = "z)(\u000e@Dx*)4\u00d79> ,Y\u001b\\-{74";
        objectArray[70] = "\u007f\u001e\u0013ox-}\u001d\u0012Up0(\b $c=-r\u001bjc)3\u001e\u001f;'1AO\u0013?\u007f5$\u0016DndP";
        objectArray[71] = "8NH\u0016\u0006\u000e}GXY9\faFfBE\u000egN#\u0015I\u001f;\u0001YP@\u000ft>";
        objectArray[72] = "2\u0012$`/1=M|<V;$k'|; 2G@x312\u0013%kh*_Q%i;b:B~rVg0A$g3>g\u0010?\u0002";
        objectArray[73] = "#'CNe]!$Bt\u0379 g.G\u0019>Etu\\t|Ev&\u0014\u0011o\u001emK\u0011\u001blDx.HL=_\u001d";
        objectArray[74] = "!~\n\u007fj\u0015k4O\u007f\u0013\u0016}uHCz\bqwQ/pH*84";
        objectArray[75] = "\u00147G{bXI9Lc\u0010j=]!@[}4\u0007\u00191*N\u0002kD?!V";
        objectArray[76] = "!\u001cL\u0018J\u0006/\\A@sA,[v\u001a\u0012B0DW;\u0014IK\u0013M\u0016\f].A@\u001a\u000f9";
        objectArray[77] = "?9\u0001\u001a\u0006`=:\u0000 \u0208\u001d{0\u0005M]xhk\u001e";
        objectArray[78] = "\u000ey;i`\u0016\fz:Sy\u0006Vy9)\u0003Z\\i52g\u0015[{%Sy\u000e[xl6jU@\u0015.6h\u0006\bp=msk\u0000u3,g\u000eRx?/\u0003";
        objectArray[79] = "\"D\u001cI/SwJJPO_3{\u0014O3OH\u000b\u001e]+[-RI\f0>";
        objectArray[80] = "%2IM4r'1Hw4bj\u0002W\u000f:c\u001baZIf~b=]\u00177\u000f$\"\u0018F&vx%F\u0017W0g`\u0017\u0006.l`>Fwj`q:C\u001237 !&";
        objectArray[81] = "1' s87{mesA2i'X\"1.\u0000aq%%7e8&t>R";
        objectArray[82] = "\u0016\\!f\u007foF\u001a!l\u0003mB]\u0014\u007fyoI]Lv~>L\u001a7/=cQ!";
        objectArray[83] = "+mIA[A)nH{WQiAK\u001aW\\i\u0001\u001b\u0014RXpdBC\u0003C\u0015{C\u0010U\u0004ph\u0018\u000b8";
        objectArray[84] = "{\u000bEXa]uKH\u0000X\u0019zU_J?\u0018[ST1\"\u0007zY\u001cT1\\a4^T3\u000f)QM\u000f(bkQO\\`\u0007x\nT1\"\u0007zY\u001cT1\\a4\u0014Q?\u001duQF\\3\u001e\u0011";
        objectArray[85] = "&<wjU.bc)a)zw'\fiHzz'L~L~wc)m\u0017e\u001a";
        objectArray[86] = "\u001e\u0014\u0000V\u001c[\u001c\u0017\u0001l\u0010&\u001eBUP\u0018B^\u0017\u001d\u000e\u007f\u0018\u001aBS\u000b\u001bXO\n\rl";
        objectArray[87] = "\u0018K\u0018D\u0012\u000eH\r\u0018Nn\fLJ-]\b\u000eE6OU\u0015\u0018\u001e\tLW\b\u000e!";
        objectArray[88] = "}|\u001a\ro>\u007f\u007f\u001b7\u0162C~\u007f\u001fSi&'(NH\fs#w\nSi!.{\t7";
        objectArray[89] = "agp\u0018P$`''B?%c&\u001b\tZ!cb~\u001a\u0001:\u000e";
        objectArray[90] = "\u0017N,?\u000b\u0005\u001dU-(a*<|P\u001d;7:sK\u000e,`\u0017N,?\u000b\u0005\u001dU-(";
        objectArray[91] = "X}l\u007f\u0019\u001fZ~mE\u0523b[~i!\u001f\u0007\u0002)8:";
        objectArray[92] = "_.\u000f+dx\u000fh\u000f!\u0018z\u000b/9&rT\u001a>\u0007\u001fyn\u001aS\b)uk\u0006>]'#rf";
        objectArray[93] = "X\u00198j\u000f\u0016\u001cFfasB\t\u0002R\u0004\tH\u000f\u0013;a\u001a\u0013\u0014~";
        objectArray[94] = "S\u0011vSw\u0001Q\u0012wi{\u0011\u0011\"x\u0005h\u001cm\u0007|\u0002yD\b\u0014'\u0019\u0014";
        objectArray[95] = "k\u0005'\u0011[M5]hP)]\u007f\u000f\u007f[QH\u007f\u000b\u007fKX!h\u001e!\u001aVZ|]cO)\u001eyX(QPB~\u0006y DY=\\f[P\u001a\u007f\t\u0019";
        objectArray[96] = "/!0,{R.;asE\u0115J'il?@.zj.5<)#sk9Xt 1aE";
        objectArray[97] = ")@q\u0017Xs+Cp-\u05b1\u000emIu@\u0003k~\u0012n-Ak|A&HR0g,.M\\qsI|@Pr\u0017";
        Object[] objectArray2 = objectArray;
        objectArray[98] = "sVl\u007fB\u001b*\u00151by\u000f~W\u0010q\u0018\u000fsWP!\u0016\nwN5xA[l+*y\u0012\r+N9\"\t`";
    }

    private static Class calcClass_420(long l, long l2) {
        Class<?> clazz = null;
        int n = IPanelItemUtil.calcInt_531(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IPanelItemUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1260(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1261(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1262(long l, long l2) {
        int n = IPanelItemUtil.calcInt_531(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IPanelItemUtil.calcClass_420(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IPanelItemUtil.calcClass_420(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IPanelItemUtil.calcField_1260(clazz3, string2, clazz2)) != null) {
                    IPanelItemUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IPanelItemUtil.calcField_1261(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IPanelItemUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IPanelItemUtil.calcClass_420(1087615409730125L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1260(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1261(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1262(long l, long l2) {
        int n = IPanelItemUtil.calcInt_531(l, l2);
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
                String string2 = listOfString[n];
                int n3 = string2.indexOf(8);
                clazz3 = IPanelItemUtil.calcClass_420(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IPanelItemUtil.calcClass_420(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IPanelItemUtil.calcMethod_1260(clazz, string, clazz2, n2, classArray2)) != null) {
                        IPanelItemUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IPanelItemUtil.calcClass_420(1087615409730125L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IPanelItemUtil.calcMethod_1261(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IPanelItemUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IPanelItemUtil.calcClass_420(1087615409730125L, 0L);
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

    private static MethodHandle calcMethodHandle_420(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d1' || c == '\u00e8' || c == 'l' || c == 'p') {
                field = IPanelItemUtil.calcField_1262(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IPanelItemUtil.calcMethod_1262(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_540(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IPanelItemUtil.calcMethodHandle_420(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_595(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IPanelItemUtil.class, "calcInt_530", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(IPanelItemUtil.class, "calcObject_540", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

