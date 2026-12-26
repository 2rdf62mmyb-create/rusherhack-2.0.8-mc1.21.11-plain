/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content.component;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.TextField;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public class TextFieldComponent
extends WindowContent {
    private Consumer<String> consumer;
    private final Timer timer;
    public final TextField textField;
    public boolean focused;
    private boolean boolValue;
    private final boolean boolValue_1;
    private final double doubleValue;
    private final Timer timer_1;
    private String string;
    private double doubleValue_1;
    private static final long longValue = VectorUtil.calcUtil3_2(-1517464225840796370L, -4307911653203309957L, MethodHandles.lookup().lookupClass()).calcLong_10(100656743958812L);
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public TextField getTextField() {
        long l = longValue ^ 0x7CB6272DEA60L;
        return this.textField;
    }

    @Override
    public double getHeight() {
        long l = longValue ^ 0x3382D6620609L;
        return this.getFontRenderer().getFontHeight() * this.doubleValue;
    }

    public void setWidth(double d) {
        long l = longValue ^ 0x27D03218CF79L;
        this.doubleValue_1 = d;
    }

    public String getLabel() {
        long l = longValue ^ 0x18AC37F52244L;
        return this.string;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean keyTyped(int var1_2, int var2_4, int var3_5) {
        var4_6 = TextFieldComponent.longValue ^ 38430992291128L;
        var6_7 = TextComponent.getIntArray_11();
        var0_1 = var1_2;
        var1_3 = this;
        v0 = var1_3.isFocused();
        if (var6_7 == null) {
            if (v0) {
                v0 = var1_3.timer_1.passed(200.0);
                if (var6_7 == null) {
                    if (v0) {
                        v1 = var0_1;
                        if (var6_7 == null) {
                            if (v1 == (int)TextFieldComponent.longValue_1) {
                                v2 = var1_3;
                                if (var6_7 == null) {
                                    if (v2.consumer != null) {
                                        var1_3.consumer.accept(var1_3.getValue());
                                        return (boolean)(2 ^ 3);
                                    } else {
                                        ** GOTO lbl-1000
                                    }
                                }
                            } else lbl-1000:
                            // 3 sources

                            {
                                v2 = var1_3;
                            }
                            v1 = (int)v2.textField.keyTyped(var0_1, var2_4, var3_5);
                        }
                        return (boolean)v1;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v0 = false;
            }
        }
        return v0;
    }

    @Override
    public double getWidth() {
        long l = longValue ^ 0x6EE338678E1BL;
        return this.doubleValue_1;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void renderContent(double var1_1, double var3_3, WindowView var5_5) {
        block15: {
            block14: {
                block12: {
                    block13: {
                        block10: {
                            block11: {
                                var6_6 = TextFieldComponent.longValue ^ 123894456364945L;
                                v0 = this /* !! */ ;
                                this /* !! */  = var5_5;
                                v1 = var5_5 = v0;
                                var1_2 = v1.getRenderer();
                                var2_7 = v1.getFontRenderer();
                                var9_8 = v1.doubleValue_1 + 2.0;
                                var11_9 = v1.doubleValue + 0.5 + var2_7.getFontHeight() * (var5_5.doubleValue - 1.0) / 2.0;
                                var3_4 = v1.getDisplayValue();
                                var8_10 = TextComponent.getIntArray_11();
                                var13_11 = var9_8 - 1.0;
                                var1_2.scissorBox(var5_5.doubleValue_1, var5_5.doubleValue, var5_5.getWidth(), var5_5.getHeight());
                                v2 = var3_4.isEmpty();
                                if (var8_10 != null) break block10;
                                if (!v2) break block11;
                                v3 = var5_5;
                                v4 = v3;
                                var2_7.drawString(v3.string, var9_8, var11_9, Color.GRAY.getRGB());
                                break block12;
                            }
                            v2 = var5_5.isFocused();
                        }
                        if (var8_10 != null) break block13;
                        if (!v2) ** GOTO lbl-1000
                        v5 = var5_5;
                        if (var8_10 != null) ** GOTO lbl34
                        v2 = v5.textField.getHighlighted().isEmpty();
                    }
                    if (!v2) {
                        v5 = var5_5;
lbl34:
                        // 2 sources

                        var15_12 = v5.getDisplayValue().substring(3 >> 2, var5_5.textField.getHighlightStartPos());
                        v6 = var5_5;
                        var16_14 = v5.getDisplayValue().substring(var5_5.textField.getHighlightStartPos(), v6.textField.getHighlightEndPos());
                        var17_15 = v6.getDisplayValue().substring(var5_5.textField.getHighlightEndPos());
                        var18_17 = var13_11 + var2_7.getStringWidth(var15_12);
                        var20_18 = var11_9;
                        v7 = var2_7;
                        v8 = var2_7;
                        var22_19 = var2_7.getStringWidth(var16_14);
                        var24_20 = v8.getFontHeight();
                        var1_2.drawRectangle(var18_17, var20_18, var22_19, var24_20, -1);
                        var9_8 = v8.drawString(var15_12, var9_8, var11_9, -1);
                        var9_8 = v7.drawString(var16_14, var9_8, var11_9, 2 & 5);
                        v7.drawString(var17_15, var9_8, var11_9, -1);
                        v9 = var13_11;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var2_7.drawString(var3_4, var9_8, var11_9, -1);
                        v9 = var13_11;
                    }
                    var13_11 = v9 + var2_7.getStringWidth(var3_4.substring(5 >> 3, var5_5.textField.getCursorPosition()));
                    v4 = var5_5;
                }
                v10 = v4.timer.passed(500.0);
                if (var8_10 == null) {
                    if (v10) {
                        v11 = var5_5.boolValue;
                        if (var8_10 == null) {
                            v11 = v11 == 0 ? 3 >> 1 : 0;
                        }
                        var5_5.boolValue = v11;
                        var5_5.timer.reset();
                    }
                    v10 = var5_5.focused;
                }
                if (var8_10 != null) break block14;
                if (!v10) break block15;
                v10 = var5_5.boolValue;
            }
            if (v10) {
                var15_13 = 1.0;
                var17_16 = var2_7.getFontHeight();
                var1_2.drawRectangle(var13_11, var11_9, 1.0, var17_16, -1);
            }
        }
        var1_2.popScissorBox();
        if (var8_10 != null) {
            Setting.setBool_49(Setting.isEnabled_2550() == false);
        }
    }

    public void setFocused(boolean bl) {
        block3: {
            TextFieldComponent textFieldComponent;
            block2: {
                TextFieldComponent textFieldComponent2;
                long l = longValue ^ 0x35205C34F97AL;
                int[] nArray = TextComponent.getIntArray_11();
                boolean bl2 = bl;
                textFieldComponent = textFieldComponent2 = this;
                if (nArray != null) break block2;
                textFieldComponent.focused = bl2;
                if (!textFieldComponent.focused) break block3;
                textFieldComponent = textFieldComponent2;
            }
            textFieldComponent.timer_1.reset();
        }
    }

    public void setValue(String object) {
        long l = longValue ^ 0x1701A639DDA3L;
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        Object object3 = object = textFieldComponent;
        ((TextFieldComponent)object3).textField.reset();
        ((TextFieldComponent)object3).textField.insertText((String)object2);
    }

    public TextFieldComponent(Window window, String object, double d) {
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        object = textFieldComponent;
        ((TextFieldComponent)object)(window, (String)object2, d, 3 >> 2);
    }

    public TextFieldComponent(Window window, String string, double d, boolean bl) {
        block0: {
            long l = longValue ^ 0xB2B935F3DACL;
            boolean bl2 = bl;
            TextFieldComponent textFieldComponent = this;
            int[] nArray = TextComponent.getIntArray_11();
            TextFieldComponent textFieldComponent2 = textFieldComponent;
            TextFieldComponent textFieldComponent3 = textFieldComponent;
            super(window);
            TextFieldComponent textFieldComponent4 = textFieldComponent;
            textFieldComponent3.textField = new TextField();
            textFieldComponent3.focused = 3 >> 2;
            TextFieldComponent textFieldComponent5 = textFieldComponent;
            textFieldComponent3.timer_1 = new Timer();
            TextFieldComponent textFieldComponent6 = textFieldComponent;
            textFieldComponent.timer = new Timer();
            textFieldComponent2.boolValue = 3 >> 2;
            textFieldComponent2.consumer = object -> {
                long l = longValue ^ 0x23ABA5354455L;
                TextFieldComponent textFieldComponent = object2;
                Object object2 = object;
                object = textFieldComponent;
                ((TextFieldComponent)object).focused = 3 ^ 3;
            };
            int[] nArray2 = nArray;
            TextFieldComponent textFieldComponent7 = textFieldComponent;
            TextFieldComponent textFieldComponent8 = textFieldComponent;
            textFieldComponent8.string = string;
            textFieldComponent8.doubleValue_1 = d;
            textFieldComponent7.doubleValue = 1.25;
            textFieldComponent7.boolValue_1 = bl2;
            if (!Setting.isEnabled_2549()) break block0;
            TextComponent.setIntArray_11(new int[1]);
        }
    }

    public String getValue() {
        long l = longValue ^ 0x53C6434B7578L;
        return this.textField.getDisplayText();
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x7F05D303276DL;
        int[] nArray = TextComponent.getIntArray_11();
        int n2 = n;
        TextFieldComponent textFieldComponent = this;
        char n3 = textFieldComponent.isHovered(d, d2);
        if (nArray == null) {
            if (n3 != '\u0000') {
                boolean bl = 3 & 5;
                textFieldComponent.setFocused(bl);
                return bl;
            }
            textFieldComponent.setFocused((2 & 5) != '\u0000');
            n3 = 5 >> 3;
        }
        return n3 != '\u0000';
    }

    public void setCharacterFilter(Predicate<Character> object) {
        long l = longValue ^ 0x11E2CB9B0048L;
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        object = textFieldComponent;
        ((TextFieldComponent)object).textField.setCharacterFilter((Predicate<Character>)object2);
    }

    @Override
    public void unfocus() {
        long l = longValue ^ 0x442BD9E5F785L;
        this.focused = 5 >> 3;
    }

    public void setLabel(String object) {
        long l = longValue ^ 0x31F4F2164C94L;
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        object = textFieldComponent;
        ((TextFieldComponent)object).string = object2;
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        return (2 & 5) != '\u0000';
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean charTyped(char c) {
        long l = longValue ^ 0x7ACEA1EDFD7AL;
        int[] nArray = TextComponent.getIntArray_11();
        char c2 = c;
        TextFieldComponent textFieldComponent = this;
        boolean bl = textFieldComponent.isFocused();
        if (nArray != null) return bl;
        if (!bl) return false;
        bl = textFieldComponent.timer_1.passed(200.0);
        if (nArray != null) return bl;
        if (!bl) return false;
        char c3 = textFieldComponent.textField.charTyped(c2);
        char c4 = c3;
        c2 = c3;
        if (nArray != null) return c4 != '\u0000';
        if (c4 != '\u0000') {
            textFieldComponent.timer.reset();
            textFieldComponent.boolValue = 5 >> 3;
        }
        c4 = c2;
        return c4 != '\u0000';
    }

    public boolean isFocused() {
        long l = longValue ^ 0x163380C7A912L;
        return this.focused;
    }

    public void setReturnCallback(Consumer<String> object) {
        long l = longValue ^ 0x7CA67F9F9C39L;
        TextFieldComponent textFieldComponent = object2;
        Object object2 = object;
        object = textFieldComponent;
        ((TextFieldComponent)object).consumer = object2;
    }

    public String getDisplayValue() {
        long l = longValue ^ 0x7E4BE62E431L;
        int[] nArray = TextComponent.getIntArray_11();
        TextFieldComponent textFieldComponent = this;
        if (nArray == null) {
            if (textFieldComponent.boolValue_1) {
                return this.textField.getDisplayText().replaceAll(".", "*");
            }
            textFieldComponent = this;
        }
        return textFieldComponent.textField.getDisplayText();
    }

    public TextFieldComponent(Window iScrollable, double d) {
        TextFieldComponent textFieldComponent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = textFieldComponent;
        super((Window)iScrollable2, "", d);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[76];
        listOfString = new String[76];
        TextFieldComponent.doVoid_156();
        long l = longValue ^ 0x29496DB77A5CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 2518272946341153315L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                TextFieldComponent.listOfString[7] = "java/lang/Character";
                TextFieldComponent.listOfString[8] = "java/lang/Boolean";
                TextFieldComponent.listOfString[9] = "java/lang/Double";
                TextFieldComponent.listOfString[10] = "java/lang/Void";
                TextFieldComponent.listOfString[15] = "java/lang/Integer";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_83(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_164(long l, long l2) {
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
            case 0 -> 10;
            case 1 -> 9;
            case 2 -> 40;
            case 3 -> 33;
            case 4 -> 63;
            case 5 -> 27;
            case 6 -> 4;
            case 7 -> 22;
            case 8 -> 2;
            case 9 -> 18;
            case 10 -> 12;
            case 11 -> 59;
            case 12 -> 60;
            case 13 -> 26;
            case 14 -> 3;
            case 15 -> 21;
            case 16 -> 45;
            case 17 -> 35;
            case 18 -> 43;
            case 19 -> 31;
            case 20 -> 11;
            case 21 -> 15;
            case 22 -> 37;
            case 23 -> 56;
            case 24 -> 1;
            case 25 -> 41;
            case 26 -> 32;
            case 27 -> 42;
            case 28 -> 6;
            case 29 -> 39;
            case 30 -> 29;
            case 31 -> 50;
            case 32 -> 25;
            case 33 -> 16;
            case 34 -> 46;
            case 35 -> 34;
            case 36 -> 54;
            case 37 -> 5;
            case 38 -> 30;
            case 39 -> 7;
            case 40 -> 17;
            case 41 -> 36;
            case 42 -> 23;
            case 43 -> 57;
            case 44 -> 14;
            case 45 -> 61;
            case 46 -> 49;
            case 47 -> 28;
            case 48 -> 24;
            case 49 -> 13;
            case 50 -> 48;
            case 51 -> 8;
            case 52 -> 58;
            case 53 -> 38;
            case 54 -> 52;
            case 55 -> 47;
            case 56 -> 53;
            case 57 -> 19;
            case 58 -> 44;
            case 59 -> 0;
            case 60 -> 51;
            case 61 -> 62;
            case 62 -> 20;
            default -> 55;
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
        TextFieldComponent.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_156() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0016N\u001c\u0018q@\nT\u001eDkT\u001aWUUo\\\u001cR\u000f\u0018bE\u0010\u0012\u000e_-B\u0010R\u001fYt\u001b\u001aS\u0015Bf[\r\u0012\u0018YnE\u0016R\u001eXw\u001b-Y\u0003BE\\\u001cP\u001fulX\tS\u0015SmA";
        objectArray[1] = "\u000f/]>\u001f[\u0004 LqbC\u0017'E8";
        objectArray[2] = "?>\u001eDd{#$\u001c\u0018~o3'W\ty|5b\f\u001e\u007fb#b-\u0003{k\"";
        objectArray[3] = "*\bj8g\u00006\u0012hd}\u0014&\u0011#uy\u001c \u0014y8t\u0005,Tx\u007f;\u0002,\u0014iyb[&\u0015cbp\u001b1Tnyx\u0005*\u0014hxa[\u0011\u001fubV\u001a(\nbxp\u001b1";
        objectArray[4] = "-H";
        objectArray[5] = "w]\u0013PkEkG\u0011\fqQ{DZ\u001duY}A\u0000Px@q\u0001\u0001\np\\k\u0001\u001b\u001csU{[\u0007PMU`[2\u0017|\\|";
        objectArray[6] = "4\u0013\u0019mj\r4\u0013\u000e1f\u0002.X\u000e/f\u0017))\\v6";
        objectArray[7] = Character.TYPE;
        TextFieldComponent.listOfString[7] = "java/lang/Character";
        objectArray[8] = Boolean.TYPE;
        TextFieldComponent.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = Double.TYPE;
        TextFieldComponent.listOfString[9] = "java/lang/Double";
        objectArray[10] = Void.TYPE;
        TextFieldComponent.listOfString[10] = "java/lang/Void";
        objectArray[11] = "v\u0016e\u001bk\u0019j\fgGq\rz\u000f,Vv\u001e|JqPm\u0018p\ne\u001bJ\tm\u0010k[~";
        objectArray[12] = "\u0018\r";
        objectArray[13] = "\u000e\u0001\u001e!\u001c$\u0010\t\u0004nT$\n\u0003\u001c)]?J#\u0007.A$\t\u0005\u001a";
        objectArray[14] = "}@\u0013Fb\u001baZ\u0011\u001ax\u000fqYZ\u000b|\u0007w\\\u0000Fy\u0003b^Z\u001au\u0000vW\u0006F\u027d";
        objectArray[15] = Integer.TYPE;
        TextFieldComponent.listOfString[15] = "java/lang/Integer";
        objectArray[16] = "H9/\u000bo C6>D\u000e.H=:\u001e";
        objectArray[17] = "\u001a}9DQ\u001c\u0006g;\u0018K\b\u0016dp\tO\u0000\u0010a*DB\u0019\u001c!+\u0003\r\u001e\u001ca:\u0005TG\u0016`0\u001eF\u0007\u0001!\t\u0003M\r\u001ax\u001d\u0005M\u001d\u0010a*";
        objectArray[18] = "=P.kZ4#X4$\u001249R,c\u001b/ya*o\u0010(4P,o";
        objectArray[19] = "PpkJ1\u0010Lji\u0016+\u0004\\i\"\u0007/\fZlxJ\"\u0015V,~\u0001-\u0001Zp\"\u0002,\u000bK,E\",\u000bKPi\n'\u0000Mg~";
        objectArray[20] = "ab!\u0002\u0019\u0006}x#^\u0003\u0012m{hO\u0007\u001ak~2\u0002\n\u0003g>4I\u0005\u0017kbhe9\u0016`t#^\u000e\u0001<T";
        objectArray[21] = "\u0017_E%m/\u000bEGyw;\u001bF\fhs3\u001dCV%~*\u0011\u0003Pnq>\u001d_\fBL9\u0011^Qdm;\u001aAG";
        objectArray[22] = "DI#HjNY\\{j+CAZ";
        objectArray[23] = "\u0018Rb\u001bN{\u0014[>zJm\u0002o:\u001eXm~\bc\u000bCbNN6@A\u0000";
        objectArray[24] = "\t82!\u001b<V''4$fT$- X[_/<Z\u001d7C9\"j[b\b;@e\u001df[;{%Yg[_";
        objectArray[25] = ":/7\u0012T:6&ks\u0262Ab2;LR/2+\u007fC";
        objectArray[26] = "\u0012tE\\v\u001a\u001ejS\u001bHK\u0013mbZ2E\u0018~fG$X\u001e\u0011\u0000\u00169B\u001c!FCr@~/G\u001bwI\u0010\u007f^_x$";
        objectArray[27] = "{?!'\u001c}$ 42#)-$\u0013=L&$9<<_\u000b&4\u000b;XF)?bcL*<:o1#";
        objectArray[28] = "p[\u0012q\\\u00013\u0019\u0013*d\u001d#\u001a\r}\bet\u001fK/\t\u000b$\u0006\u000f d[p\u001e\u001d~\u0000\u00070\u0019H\u0010";
        objectArray[29] = "dQ9gV]\"\u0004re4\u0016 \u000b3}N\f;\u000eHhS\\b\u000e$}VQ0a!f\u0005R2\r4c\b\u0000]XxpR\u000fm\u001e-;Pm";
        objectArray[30] = " \u001b\rq\u0002\u000b\u007f\u0004\u0018d=_v\u0000?kRP\u007f\u001d\u0010jA]w|F:LVyL\u0000o\u0007T\u001b";
        objectArray[31] = "\u001fS)\u001a7d\u001e\u001c,\tP\u01b0/Rk\u0007;:K\u000e+\u0000nT\u0010U0\u00114oP\u00111\u0011P";
        objectArray[32] = "2\u0017V=\u0003Um\bC(<\u0001d\fh'G\u0016m\u0019U\u001aQ\u001eup\u001dvM\bk@[#\u0006\n\t";
        objectArray[33] = "\"MhdGB.S~#y\u00104AkE\u0005\u0006/N{\u001e@L?Nv.\u0006\u0019tL\u0014 \u0007AqEzp\u001e\u0005~(*`DC#Fzy\u0000LNAs/F\u0013\"Tv\"\u0014|pV)!\u0014\u0012 Om.y";
        objectArray[34] = ")JJ2F1mV^g=\u048f\u0013\u0000S?\u0004m(\tJc[\\,\tR2YglMS2=";
        objectArray[35] = "\u0002z-r\u000bP]e8g4\u0010Ta\u0014i]\u0011Pv#dN%Xy#dNkRm/7H\u0015I!ef4T\u0000|6m\u000f\u0014D}6\t";
        objectArray[36] = "8t7\u007f\u0003Y4}k\u001e\u0007O\"Hgr\u0014B^)x#WO0yagX\"";
        objectArray[37] = "\u00003\u001b}srW'Y4\u00152kfU2*.\u00056Lv%";
        objectArray[38] = "vf\b\u0011\u0006@!rJX`\u001epqv\u0004\u0006\rG`^\u000f\r\u000bpw8\u000f\u0005\rg3\u0006\u0003\u001b\u001b \r";
        objectArray[39] = "A4,#Q|\u0007ag!37\u0005n&9I-\u001ek],T}Gk19Qp\u0015\u0004duB*\u001a4\" \t(x";
        objectArray[40] = "\u0011\u001ao\u001c\"LN\u0005z\t\u001d\rG\u0006p\u001b\u001dH\u0013\u001ct\u0003&\bW\u001dtg";
        objectArray[41] = "\ta'UE{\b.\"F\"\u054a9`eHI%]<%O\u001cK";
        objectArray[42] = "P\f\u0012,> \bDP.R\u0234aM[%4sQ\u000b\u000en6\u0011XD\u001a20!\u001e\u0011Q0R";
        objectArray[43] = "\u0002}@]_U\u000et\u001c<].X.\u0010S\u000b\u0015Y\u007f\u0010W4\u0012T\u007f\u001e\u0003\u000f\u0013\u0005\u007f\u001a<";
        objectArray[44] = " J2(\t\u0013!\u00057;n\u03f8\u0010Kp5\u0005Mt\u001702P#";
        objectArray[45] = "\bIb|N<\u0004@>\u001d\u00f8GT\u00107|\u001d#\u0017R6'";
        objectArray[46] = "l4cE6I`=?$\u011024)o\u001b0\\d0+\u0014";
        objectArray[47] = "&A,\u0019\u0015m0\u0010'Z(z1\u0016c|E}7\u0016zIL{KAb\u001b\u0017{%\u0011{_\u0018\u0016u\u0001!\u0019Ex%\u0018e\u0016((5B#KFx,\u0006,&\u0016hv@qHFq2O\u001cOO't\u0010pZJ*&\u007f#\u001fI\u007f/Dc[H\u007fK";
        objectArray[48] = "\u0019aT\u0003`7\u0015h\bbj71e\u000e\u001fp!\u0013\u0002[Xt'\u0011f\u0007\u0018sr\u007f";
        objectArray[49] = "^\u0013U\r>_\u0018F\u001e\u000f\\\u0015\n[@\u00027\u0002.G@ke_\u0016EF[#\n]G$Rl\u001e\u0001A\u0014\u00149U\u0003#\u001d[-\t\u0005\u0013[\u000ef\u000bg";
        objectArray[50] = "\u0014n\u001a\u001c~+\u0018gF}\u027aPL7T\u0016{4\u0010wSC";
        objectArray[51] = "sb>_0O\u007fkb>4YiMnE#P|pQW?Ix\u00016\u000e*Rw1p[aP\u0015";
        objectArray[52] = "i7K(\t\u001a/b\u0000*kK+J_6\u0017[P9\u00001\u0000D4e@6U*";
        objectArray[53] = "u\u007fb/\\\u0006yv>NL\u0010oR4%J\u0006~pSp\r\u0002xr7,M\u0005-\u001clwV\u0014w',3W\u0014\u0013";
        objectArray[54] = "`Iz3O\nl@&R\u0213q8\u001049J\u0015dP3l";
        objectArray[55] = "\u001a,CC|\u000fK1SV\u00050.\u0003i$k\u0019\u000f-AT:\u0004\u001f8";
        objectArray[56] = "x-\bO*\u001at$T./\u0006u3BC-a tFE/\u0005|4A\u0010";
        objectArray[57] = "Yg\u0014\u0017uA\u0006x\u0001\u0002J\u0015\u000f|&\r%\u001a\u0006a\t\f6!\u001ei\u001c\u0010\u0012\u001d\u0019\u0000\u000f\u000b{E\rl\u001a\u000ev\u0017b";
        objectArray[58] = "-I5#U(rV 6j|{R\f%\u0010hqT\u001f?\u0011rjO >jzq\u001fx7\u0006ot\u0012*X";
        objectArray[59] = "\u00029*\u0006lkU-hO\n*ildI57\u0007<}\r:";
        objectArray[60] = ")w\u00038d\u0019%~_Y\u022abv$C?mR0q\b=";
        objectArray[61] = "k\t.)]jg\u0000rHY|q*r)Yqqj!6\u000b.`\u0004q/O!\r";
        objectArray[62] = "1@\u0016Y\u0002rfTT\u0010d,7W|F\u0002/7QKQd.d\u001b\u0019\u0016\u001f85\u0010Z+";
        objectArray[63] = "uU\u001d6VoaA@?<+\u007fK*4](cT\u000b\u0015[#\u0018\fH>U7#L\f?US";
        objectArray[64] = "\b\b9X\u0015F\u001c\u001cdQ\u007f\u0001\u000e\u000f.J\u0018\u0000/\t%1A\u0004XQ8_\u0011\u001d\u001c^U\u000f\u0001GZ\u0003;_\u0018\u0003UnkOBE\b\u0000;V\u0006JeP+\f@\u0017\u000b\u00002HOzZW4X\u001bA\u001a\u00135X\u007f";
        objectArray[65] = "K%\tibXCf\u0000`\u0007^\u0011\u007f\u0004({7\u0010$\r(9I\u001cpS4\u0007\bCu\u00004<H\u0007t\u0000P";
        objectArray[66] = "\u000brSDO7H0R\u001fw)\\3ZYwl\b)^AL,L(^%";
        objectArray[67] = "$C\u00030:\\(J_Q\u01c0'x\u001aV0iC;XWk";
        objectArray[68] = "izT\u001a\u0000M-f@O{\u00ceS0M\u0017B\u0011h9TK\u001d ";
        objectArray[69] = "\u0004\u0010-\ngo\b\u0019qkpy\u0012\u000fR\nap\u000es'\f~o]Hx\u0013kz";
        objectArray[70] = "9\u001a`~\u00001f\u0005uk?ab\u0014hYNro\u0011\u00128\u0005w:Ly5Mh:},?@al\u0019p\u007fG4\u0002";
        objectArray[71] = ":{(uiUkf8`\u0010J9a\t]Z%=zb-\u007fI(\u007fo\u007f\u0010";
        objectArray[72] = "Y\u0018N\u0015%\u0018\u000e\f\f\\CHI3\u0019\u0019.S_\u001f~Y=\u0014\r\u001e\u0010\t$P\u0002s@\u0019~\u0016_\u001d\u0010\u0000:\u00192MD\u0018(GV\u0011\u0004\u001f})";
        objectArray[73] = "Fni@(_\u0019q|U\u0017\u0007\u0010xGJo\t\u0011\tr\\&[\u0012egY+\t}`|\n(\u000b\u0011uy\u0007zd\u0014n*\u0004x\b\u0001k'V\u0017ZGvpUs\u0006\u0007q%;";
        objectArray[74] = "Yo%>,sUq3y\u0012\"Xv\u0017#t1ug8+r154'y- [d>=\"M";
        Object[] objectArray2 = objectArray;
        objectArray[75] = "w\u0012}mb!{\u001b!\f\u0272Z @,5l5(\u0003%<";
    }

    private static Class calcClass_156(long l, long l2) {
        Class<?> clazz = null;
        int n = TextFieldComponent.calcInt_164(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TextFieldComponent.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_468(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_469(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_470(long l, long l2) {
        int n = TextFieldComponent.calcInt_164(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = TextFieldComponent.calcClass_156(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextFieldComponent.calcClass_156(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextFieldComponent.calcField_468(clazz3, string2, clazz2)) != null) {
                    TextFieldComponent.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextFieldComponent.calcField_469(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextFieldComponent.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextFieldComponent.calcClass_156(1141428885582189L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_468(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_469(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_470(long l, long l2) {
        int n = TextFieldComponent.calcInt_164(l, l2);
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
                clazz3 = TextFieldComponent.calcClass_156(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextFieldComponent.calcClass_156(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextFieldComponent.calcMethod_468(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextFieldComponent.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextFieldComponent.calcClass_156(1141428885582189L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextFieldComponent.calcMethod_469(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextFieldComponent.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextFieldComponent.calcClass_156(1141428885582189L, 0L);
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

    private static MethodHandle calcMethodHandle_156(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == '\u00d8' || c == 'x' || c == '\u00ea') {
                field = TextFieldComponent.calcField_470(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TextFieldComponent.calcMethod_470(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_189(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextFieldComponent.calcMethodHandle_156(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_193(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TextFieldComponent.class, "calcObject_189", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

