/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.local.LocalAccess;

public abstract class ListHudElement$ListItem {
    private double doubleValue;
    private final Animation animation;
    private boolean boolValue;
    public final /* synthetic */ ListHudElement this$0;
    private Component Component;
    private final ListHudElement listHudElement;
    private static final long longValue = VectorUtil.calcUtil3_2(-2233178449561626364L, -4773065021595298899L, MethodHandles.lookup().lookupClass()).calcLong_10(6600463947915L);
    private static final long longValue_1;
    private static final long longValue_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public void tick() {
        block11: {
            block15: {
                ListHudElement$ListItem listHudElement$ListItem;
                block14: {
                    Animation animation;
                    block13: {
                        boolean bl;
                        int[] nArray;
                        block12: {
                            block6: {
                                double d;
                                block7: {
                                    block10: {
                                        Animation animation2;
                                        block9: {
                                            double d2;
                                            block8: {
                                                long l = longValue ^ 0x3516AE8B7B01L;
                                                nArray = HudElement.getIntArray_7();
                                                ListHudElement$ListItem listHudElement$ListItem2 = this;
                                                listHudElement$ListItem2.Component = listHudElement$ListItem2.getText();
                                                d = listHudElement$ListItem2.animation.get();
                                                bl = listHudElement$ListItem2.shouldRemove();
                                                if (nArray != null) break block6;
                                                if (!bl) break block7;
                                                this.boolValue = 3 & 5;
                                                double d2 = d - 1.0;
                                                d2 = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                                                if (nArray != null) break block8;
                                                if (d2 == false) break block9;
                                                animation2 = this.animation;
                                                if (nArray != null) break block10;
                                                d2 = (double)animation2.isPlaying();
                                            }
                                            if (d2 == false) break block11;
                                        }
                                        animation2 = this.animation.setDirection((4 ^ 5) != 0).play();
                                    }
                                    return;
                                }
                                double d4 = d - 0.0;
                                bl = d4 == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                            }
                            if (nArray != null) break block12;
                            if (!bl) break block13;
                            animation = this.animation;
                            if (nArray != null) break block14;
                            bl = animation.isReversed();
                        }
                        if (bl) break block13;
                        listHudElement$ListItem = this;
                        if (nArray != null) break block15;
                        if (!listHudElement$ListItem.animation.isPlaying()) break block14;
                    }
                    animation = this.animation.setDirection((3 & 4) != 0).play();
                }
                listHudElement$ListItem = this;
            }
            listHudElement$ListItem.boolValue = 3 & 4;
        }
    }

    public abstract boolean shouldRemove();

    private Component getclass_2561() {
        long l = longValue ^ 0x503562643287L;
        int[] nArray = HudElement.getIntArray_7();
        Component class_25612 = this.Component;
        if (nArray == null) {
            if (class_25612 == null) {
                this.Component = this.getText();
            }
            class_25612 = this.Component;
        }
        return class_25612;
    }

    public double getWidth() {
        long l = longValue ^ 0x5316C2DFA8E9L;
        int[] nArray = HudElement.getIntArray_7();
        double d = this.doubleValue;
        if (nArray == null) {
            if (d != -1.0) {
                return this.doubleValue;
            }
            d = this.getFontRenderer().getStringWidth(this.getclass_2561().getString());
        }
        return d;
    }

    public int getColor(int n) {
        int n2;
        block4: {
            ListHudElement$ListItem listHudElement$ListItem;
            int n3;
            block5: {
                int n4;
                block2: {
                    block3: {
                        long l = longValue ^ 0x59E3D5CE259BL;
                        int[] nArray = HudElement.getIntArray_7();
                        n3 = n;
                        listHudElement$ListItem = this;
                        n4 = ((ListHudElement$ColorMode)((Object)listHudElement$ListItem.this$0.colorMode.getValue())).equals((Object)ListHudElement$ColorMode.STATIC);
                        if (nArray != null) break block2;
                        if (n4 != 0) break block3;
                        n2 = listHudElement$ListItem.this$0.color.isRainbow();
                        if (nArray != null) break block4;
                        if (n2 != 0) break block5;
                    }
                    n4 = listHudElement$ListItem.this$0.color.getValueRGB();
                }
                return n4;
            }
            n2 = listHudElement$ListItem.this$0.color.getRainbowWithOffset(n3 * (int)longValue_1);
        }
        return n2;
    }

    public ListHudElement getParent() {
        long l = longValue ^ 0x49D2B2043FFL;
        return this.listHudElement;
    }

    public String toString() {
        long l = longValue ^ 0x19D0BF01578CL;
        return ChatUtils.stripFormatting(this.getclass_2561().getString());
    }

    public void render(RenderContext renderContext, int n) {
        long l = longValue ^ 0x4042651BD1CL;
        int n2 = n;
        ListHudElement$ListItem listHudElement$ListItem = this;
        listHudElement$ListItem.doubleValue = listHudElement$ListItem.getFontRenderer().drawString((FormattedText)listHudElement$ListItem.getclass_2561(), 0.0, 0.0, listHudElement$ListItem.getColor(n2));
    }

    public abstract Component getText();

    public IRenderer2D getRenderer() {
        long l = longValue ^ 0x22AC448DDB76L;
        return this.listHudElement.getRenderer();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        long l = longValue ^ 0x1A4DF4BD063BL;
        int[] nArray = HudElement.getIntArray_7();
        ListHudElement$ListItem listHudElement$ListItem = object2;
        Object object2 = object;
        object = listHudElement$ListItem;
        boolean bl = object2 instanceof ListHudElement$ListItem;
        if (nArray != null) return bl;
        if (!bl) return false;
        object2 = (ListHudElement$ListItem)object2;
        bl = ((ListHudElement$ListItem)object).getText().equals((Object)((ListHudElement$ListItem)object2).getText());
        if (nArray != null) return bl;
        if (!bl) return false;
        return 5 >> 2;
    }

    public Animation getAnimation() {
        long l = longValue ^ 0x6AEF7CBD6C5EL;
        return this.animation;
    }

    public double getHeight() {
        long l = longValue ^ 0x1C9C1D0B9A39L;
        return this.getFontRenderer().getFontHeight();
    }

    public IFontRenderer getFontRenderer() {
        long l = longValue ^ 0x11D479A4B76EL;
        return this.listHudElement.getFontRenderer();
    }

    public ListHudElement$ListItem(ListHudElement listHudElement, ListHudElement object) {
        long l = longValue ^ 0x4CDD33AC419AL;
        ListHudElement$ListItem listHudElement$ListItem = object2;
        Object object2 = object;
        object = listHudElement$ListItem;
        ((ListHudElement$ListItem)object).this$0 = listHudElement;
        object();
        Object object3 = object;
        ((ListHudElement$ListItem)object3).animation = new Animation(Easing.LINEAR, (Boolean)((ListHudElement$ListItem)object).this$0.animations.getValue() != false ? longValue_2 : 1L);
        Object object4 = object;
        ((ListHudElement$ListItem)object4).boolValue = 3 & 4;
        ((ListHudElement$ListItem)object4).Component = null;
        ((ListHudElement$ListItem)object).doubleValue = -1.0;
        ((ListHudElement$ListItem)object).listHudElement = object2;
        ((ListHudElement$ListItem)object).animation.play();
    }

    private boolean isEnabled_68() {
        boolean bl;
        block2: {
            block3: {
                boolean bl2;
                block4: {
                    block5: {
                        long l = longValue ^ 0x6042DBBE107DL;
                        int[] nArray = HudElement.getIntArray_7();
                        bl = this.boolValue;
                        if (nArray != null) break block2;
                        if (!bl) break block3;
                        bl2 = (Boolean)this.this$0.animations.getValue();
                        if (nArray != null) break block4;
                        if (!bl2) break block5;
                        bl = this.animation.isPlaying();
                        if (nArray != null) break block2;
                        if (bl) break block3;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[60];
        listOfString = new String[60];
        ListHudElement$ListItem.doVoid_78();
        long l = longValue ^ 0x2793D9DE2610L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l2 = 6149343208673314156L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
        longValue_1 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l3 = 5134723967622287858L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l3 >>> 56), (byte)(l3 >>> 48), (byte)(l3 >>> 40), (byte)(l3 >>> 32), (byte)(l3 >>> 24), (byte)(l3 >>> 16), (byte)(l3 >>> 8), (byte)l3});
                longValue_2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                ListHudElement$ListItem.listOfString[5] = "java/lang/Boolean";
                ListHudElement$ListItem.listOfString[8] = "java/lang/Integer";
                ListHudElement$ListItem.listOfString[15] = "java/lang/Double";
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_31(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_80(long l, long l2) {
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
            case 0 -> 60;
            case 1 -> 55;
            case 2 -> 5;
            case 3 -> 16;
            case 4 -> 15;
            case 5 -> 56;
            case 6 -> 9;
            case 7 -> 40;
            case 8 -> 46;
            case 9 -> 24;
            case 10 -> 10;
            case 11 -> 52;
            case 12 -> 31;
            case 13 -> 42;
            case 14 -> 36;
            case 15 -> 35;
            case 16 -> 53;
            case 17 -> 62;
            case 18 -> 28;
            case 19 -> 38;
            case 20 -> 51;
            case 21 -> 1;
            case 22 -> 63;
            case 23 -> 50;
            case 24 -> 3;
            case 25 -> 8;
            case 26 -> 30;
            case 27 -> 32;
            case 28 -> 37;
            case 29 -> 6;
            case 30 -> 58;
            case 31 -> 34;
            case 32 -> 29;
            case 33 -> 7;
            case 34 -> 4;
            case 35 -> 44;
            case 36 -> 45;
            case 37 -> 18;
            case 38 -> 47;
            case 39 -> 23;
            case 40 -> 54;
            case 41 -> 12;
            case 42 -> 21;
            case 43 -> 11;
            case 44 -> 14;
            case 45 -> 61;
            case 46 -> 49;
            case 47 -> 43;
            case 48 -> 25;
            case 49 -> 26;
            case 50 -> 22;
            case 51 -> 48;
            case 52 -> 59;
            case 53 -> 27;
            case 54 -> 20;
            case 55 -> 0;
            case 56 -> 2;
            case 57 -> 57;
            case 58 -> 13;
            case 59 -> 19;
            case 60 -> 17;
            case 61 -> 39;
            case 62 -> 41;
            default -> 33;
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
        ListHudElement$ListItem.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_78() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "@vSO5G\\lQ\u0013/SLo\u001a\u0002(@J*G\u00043FFjSO\u0014W[p]\u000f ";
        objectArray[1] = "Bt_rsvI{N=\u0012xBpJg";
        objectArray[2] = "s\u0013z7Jao\txkPu\u007f\n3zT}y\u000fi7YduO{|Y`i\u0013x7PaxOQpK`T\u0014y\\Tqq\u0004sm";
        objectArray[3] = "#=4&Xg?'6zBs/$}kF{)!'&Kb%a m^f%!4&i}  ![Of8&=o";
        objectArray[4] = "Z*\u000e\u007f\u001e7F0\f#\u0004#V3G2\u0000+P6\u001d\u007f\r2\\v\u000f4\r6@*\f\u007f\u00047Qv%8\u001f6}-\r\u0014\u0000'X=\u0007%H\u0001Z4\u0006#!-Q=";
        objectArray[5] = Boolean.TYPE;
        ListHudElement$ListItem.listOfString[5] = "java/lang/Boolean";
        objectArray[6] = "N/l\u001d\u000brR5nA\u0011fB6%P\u0015nD3\u007f\u001d\u0018wHsmV\u0018sT/n\u001d\u0011rEsCF\u001dBM8fV\u0017s";
        objectArray[7] = "\fh";
        objectArray[8] = Integer.TYPE;
        ListHudElement$ListItem.listOfString[8] = "java/lang/Integer";
        objectArray[9] = "0c^Q8n,y\\\r\"z<z\u0017\u001c&r:\u007fMQ+k6?_\u001a+o*c\\Q\"n;?u\u00169o\u0017d]:&~2tW\u000bnW6bM6>~2";
        objectArray[10] = "O\u001c\u0006\\[\u001fO\u001c\u0011\u0000W\u0010UW\u0011\u001eW\u0005R&CG\u0007";
        objectArray[11] = "/2!V\u0010'3(#\n\n3#+h\u001b\r %n5\u001d\u0016&).!V'<5-\u0015\u001d\u0016&).!";
        objectArray[12] = "EtSeX`YnQ9BtIm\u001a(EgO(U%CxKr]$D;kh]&KaCiZ";
        objectArray[13] = "m=fk?Bq'd7%Va$/&!^g!uk,Gkas #Sg=/#\"YvaH\u0003\"Yv\u001dd+)Rp*s";
        objectArray[14] = "\u000fh9\u0016dB\u000fh.JhM\u0015#.ThX\u0012R\u007f\r?\u001a";
        objectArray[15] = Double.TYPE;
        ListHudElement$ListItem.listOfString[15] = "java/lang/Double";
        objectArray[16] = "2t*EX+2t=\u0019T$(?=\u0007T1/NkX\u0001z";
        objectArray[17] = "RNF|\u0005=YAW3x%JF^z";
        objectArray[18] = "}\u007f\u0016DuGae\u0014\u0018oSqf_\tk[wc\u0005DfB{#\u0003\u000fiVw\u007f_#UW|i\u0014\u0018fP~hC.";
        objectArray[19] = "RdfX*DN~d\u00040P^}/\u00154XXxuX9AT8s\u00136UXd/?\nTSrd\u0004=C\u000fR";
        objectArray[20] = "\u0002N\u0017\u0003;\u0015\u001eT\u0015_!\u0001\u000eW^N&\u0012\b\u0012\u0011C \r\fH\u0019B'N(]\u0003D'\u0007";
        objectArray[21] = "KKsHk7WQq\u0014q#GR:\u0005v0A\u0017g\u0003m6MWsH[-KUq\u0007w\u0011AM`\u000fw%";
        objectArray[22] = "!It+w\u001a*Fed\u001b\u0019$Dg+7";
        objectArray[23] = "Sh\u007f\u000b\u0010XOr}W\nL_q6F\u000eDYtl\u000b\u0003]U4mQ\u000bAO4[M\u0003YinqI\u0011";
        objectArray[24] = "t/\u001e:Ko6r\\43\u055bJuA$\ts+rQ>A";
        objectArray[25] = "MFv_&|\u001d\u0003sJGhL\u0001II!kL\u0007~^Gk\u001f\u000fyJ8eM\u0000)$";
        objectArray[26] = "W\"$LoN\u0015\u007ffB\u0017S\u0004?UTq@3.}_zF\u00049\u001b\u0002p\u0007\u000f~w\u0003eEPC";
        objectArray[27] = "UQ\u0017&\u0016?\u0017\fU(n\u0260k\tP7\r1\u0005OI0\u001c";
        objectArray[28] = "\u0017n=\tZQJuvfIC\n[%\u0002[Cv< VICHkw\u0017\u001a.";
        objectArray[29] = "HPI$\u0000R\n\r\u000b*x\u0277vX\u00167@GKM\u00199\u001e";
        objectArray[30] = "\u0012\u000f8Hu/\u0017\u001e\u007fI\u0007#Q\u000elL|N\u0011\u001f5GjpFHt\u0014\u0007uH\u0012?FfrX\bw(";
        objectArray[31] = "Xdv\u0010\u007f\u0007\u0003a/A\u0013\r\u0019Z\"@u\u0006\u0005\u007fK\u001as\rXn*\u001dc\u0017\u0010\u0000";
        objectArray[32] = ";E\f8z%:PNgG&g^l\"=(lMh?+5j\"\\`:75\u001e\n>8x\nKW2\u007f.7^X<!I";
        objectArray[33] = "U\u007f\u0011q)x\n\u007fRf\u0010\u015ci\"L.l9\u000fbYi/\u0003";
        objectArray[34] = "e(:3.=>-cbB920Yk&+2\u0016HHBk'sb?&f0-a\u0002";
        objectArray[35] = "lR+,Hd.\u000fi\"0m2Ti7\\L?Vs-]\u0016iSui^wnCo!0";
        objectArray[36] = "?!\u001cgX\u0007y8\u001bv$\u0000`8\u0017mX\ba?\t\u0004JQ9$\u0003`H\u00028i";
        objectArray[37] = "c\u00059j\u0002Jn\u001c#ybI>\u001e\u000bf\u0018_8\u001e&`\u00042h\u0002&=\fSo\u0012<ub\u00024\u001c*g\u001a\u000f-\u00069\u0007";
        objectArray[38] = "c}V@7\bndLSW\u0011(BLD&\u00115u(\u00167\u0011itI\u0011'\u000b!\u001a";
        objectArray[39] = "\u000bI<\u000eQH_\u0016:\u0010;D\u0002N?\u0012RH;@?\u0002V.^I:EUOYY \r;";
        objectArray[40] = "M\u001dy\fN\u001e\u000f@;\u00026\u04fdsL!\r[\f\u000bA8\u0017H";
        objectArray[41] = "rB@&\u0012\u00130\u001f\u0002(j\u000bL\u001c\u001e$\u0012\u00076DB>QasB\u0002!\f\u001b+\u001e\u0018bj";
        objectArray[42] = "\u001ckdvqvZrcg\rsBwmoH\u007fI~\n*u!FjtihzZ";
        objectArray[43] = "yfDC)Lk~\n\u0018E\u0007j~\u001bX\u000b\u001bla\u0013\\9\u001dpkzK{\u0001h;F\u001d%\u0003'\u0004\u0011\u001e8\u0002)8G@:M\u0016";
        objectArray[44] = "G\u001ctDWj\u0005A6J/w\u0014\u0001\u0017V_dy\u0014t\\Ch\u001eG$\u0006\u0015\u0018";
        objectArray[45] = "\u0017\u001ecpaAUC!~\u0019OI\u001e'#!3\u0010\u00072le]V\u001e5}";
        objectArray[46] = "36WDu(l6\u0014SL<b*(E*/U;\u0000N!)b,f\u0013+hik\n\u0012>*6V";
        objectArray[47] = "\\d?\u0011eIQ}%\u0002\u0005P\u0017Y,\u0002hK\u0017n-|>Q\r9/\u001d9A\u0017qA";
        objectArray[48] = "zHN\u0014\u0011l8\u0015\f\u001ai\u01bbD@N\f\u0005n#\u0013\u001eVS\u001e";
        objectArray[49] = "\u001e.)DA/\u001373W!/J &)\u00110P$7Q\u001c)J7W";
        objectArray[50] = "U\u0018&u~\u001f\u0013\u0001!d\u0002\u001a\u000b\u0004/l\u0002K\b]yzi\u0010\r\u0004(";
        objectArray[51] = "\u0016\u0015CNwg\u001b\fY]\u0017pK\u000e=Jws\u001e\u0015\u0000_x}@r";
        objectArray[52] = "GyWBn#W)]\u001e\u001e^k\u0002}7D\u001aGyWBn#W)]\u001e";
        objectArray[53] = "wE\u0015\u00142\u00145\u0018W\u001aJ\u015bIM\u0015\f&\u0016.\u001eEVp";
        objectArray[54] = "dp@jw\u0013?u\u0019;\u001b\u00173h'2z\u001e4s\u0002\u0004z\u0004>S\u00135`\u0015\"\u0014@#$\u001dcpM4z\u001e^)\u0005d~E:$\u0012:}x";
        objectArray[55] = "1\u0003wz$8s^5t\\%b\u001e\u0003b8-ubu}c/2\u0006xj=,\u000f_0:9wkR'd:J";
        objectArray[56] = "IU`f/~H@\"9\u0012~\u0002[$[nh\u0019T4\u0000xt\u0016C+;*hAU[ir~@Uf|}p\u001e22`~*\u001f\u000f'optx\u000f#?w/\u001c\u00024at\u0012\u0011R78u/\u0004]9f\u0012";
        objectArray[57] = "\u001am9N\u0014N\u001bx{\u0011)MFvLOO^kgcGI^+cbD\u0011E\u0016vmJO\"";
        objectArray[58] = "Jr5\u000fMc\u0019\"oY=kN1\t\u001fGeE\"R\b\u0003y]rn^]{\u0012M";
        Object[] objectArray2 = objectArray;
        objectArray[59] = "X2\u0014\u0019*2]#S\u0018X\b>\u0007u8\u0013SX2\u0014\u0019*2]#S\u0018";
    }

    private static Class calcClass_78(long l, long l2) {
        Class<?> clazz = null;
        int n = ListHudElement$ListItem.calcInt_80(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListHudElement$ListItem.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_234(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_235(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_236(long l, long l2) {
        int n = ListHudElement$ListItem.calcInt_80(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElement$ListItem.calcClass_78(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElement$ListItem.calcClass_78(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElement$ListItem.calcField_234(clazz3, string2, clazz2)) != null) {
                    ListHudElement$ListItem.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElement$ListItem.calcField_235(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElement$ListItem.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElement$ListItem.calcClass_78(138896984604604L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_234(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_235(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_236(long l, long l2) {
        int n = ListHudElement$ListItem.calcInt_80(l, l2);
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
                clazz3 = ListHudElement$ListItem.calcClass_78(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElement$ListItem.calcClass_78(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElement$ListItem.calcMethod_234(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElement$ListItem.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElement$ListItem.calcClass_78(138896984604604L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElement$ListItem.calcMethod_235(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElement$ListItem.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElement$ListItem.calcClass_78(138896984604604L, 0L);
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

    private static MethodHandle calcMethodHandle_78(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d2' || c == 'j' || c == 'Q' || c == 'C') {
                field = ListHudElement$ListItem.calcField_236(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListHudElement$ListItem.calcMethod_236(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'a' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_87(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHudElement$ListItem.calcMethodHandle_78(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_88(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElement$ListItem.class, "calcObject_87", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

