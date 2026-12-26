/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content;

import it.unimi.dsi.fastutil.Pair;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ComboContent
extends WindowContent {
    private final List<Pair<WindowContent, ComboContent$AnchorSide>> list;
    private WindowView windowView;
    private static final long longValue = VectorUtil.calcUtil3_2(909728456914695029L, -6599589638041853837L, MethodHandles.lookup().lookupClass()).calcLong_10(271332839779158L);
    private static final Object[] listOfObject = new Object[61];
    private static final String[] listOfString = new String[61];

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = longValue ^ 0x1F94E70DD00BL;
        ComboContent comboContent = this;
        Object object = this = comboContent.list.iterator();
        while (object.hasNext()) {
            ((WindowContent)((Pair)this.next()).left()).mouseReleased(d, d2, n);
            object = this;
        }
    }

    @Override
    public boolean mouseScrolled(double d, double d2, double d3) {
        Iterator<Pair<WindowContent, ComboContent$AnchorSide>> iterator;
        long l = longValue ^ 0x471378B2860L;
        ComboContent comboContent = iterator;
        iterator = comboContent.list.iterator();
        int[] nArray = WindowContent.getIntArray_10();
        while (iterator.hasNext()) {
            boolean bl = ((WindowContent)((Pair)iterator.next()).left()).mouseScrolled(d, d2, d3);
            while (bl) {
                bl = 4 ^ 5;
                if (nArray != null) continue;
                return bl;
            }
        }
        return false;
    }

    @Override
    public double getWidth() {
        block3: {
            WindowView windowView;
            block2: {
                long l = longValue ^ 0x60FB6EF9109L;
                int[] nArray = WindowContent.getIntArray_10();
                windowView = this.windowView;
                if (nArray != null) break block2;
                if (windowView == null) break block3;
                windowView = this.windowView;
            }
            return windowView.getViewWidth() - 1.0;
        }
        return 0.0;
    }

    @Override
    public boolean charTyped(char c) {
        Iterator<Pair<WindowContent, ComboContent$AnchorSide>> iterator;
        long l = longValue ^ 0x12222F65E268L;
        ComboContent comboContent = iterator;
        iterator = comboContent.list.iterator();
        int[] nArray = WindowContent.getIntArray_10();
        while (iterator.hasNext()) {
            boolean bl = ((WindowContent)((Pair)iterator.next()).left()).charTyped(c);
            while (bl) {
                bl = 3 >> 1;
                if (nArray != null) continue;
                return bl;
            }
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void renderContent(double var1_3, double var3_4, WindowView var5_5) {
        var6_6 = ComboContent.longValue ^ 26675564228739L;
        v0 = var9_7 = this;
        var9_7.windowView = var5_5;
        var11_8 = 0.0;
        var13_9 = 0.0;
        var15_10 = var9_7.getWidth();
        var17_11 = v0.getWidth();
        var0_1 = 5 >> 3;
        var10_12 = v0.list.iterator();
        var8_13 = WindowContent.getIntArray_10();
        while (var10_12.hasNext()) {
            var19_14 = var10_12.next();
            v1 = var19_14.left() instanceof TextFieldComponent;
            if (var8_13 == null) {
                if (!v1) {
                    var17_11 -= ((WindowContent)var19_14.left()).getWidth() + 2.0;
                    if (var8_13 == null) continue;
                    Setting.setBool_49(Setting.isEnabled_2549() == false);
                }
                ++var0_1;
                if (var8_13 == null) continue;
            }
            ** GOTO lbl30
        }
        var17_11 /= (double)var0_1;
        var10_12 = var9_7.list.iterator();
        v2 = var10_12;
        while (true) {
            v1 = v2.hasNext();
lbl30:
            // 2 sources

            if (!v1) break;
            var19_14 = var10_12.next();
            var0_2 = (WindowContent)var19_14.left();
            var20_15 = (ComboContent$AnchorSide)var19_14.right();
            v3 = var0_2;
            if (var8_13 == null) {
                if (v3 instanceof TextFieldComponent) {
                    var21_17 = (TextFieldComponent)var0_2;
                    var21_17.setWidth(var17_11);
                }
                v3 = var0_2;
            }
            var21_16 = v3.getWidth();
            var23_18 = v3.getHeight();
            if (var20_15 == ComboContent$AnchorSide.LEFT) {
                v4 = var0_2;
                v5 = v4;
                v4.setX(var9_7.doubleValue_1 + var11_8);
                var11_8 += var21_16 + 2.0;
            } else {
                v6 = var0_2;
                v5 = v6;
                v6.setX(var9_7.doubleValue_1 + var9_7.getWidth() - var13_9 - var21_16);
                var13_9 += var21_16 + 2.0;
            }
            v5.setY(var9_7.doubleValue + var9_7.getHeight() / 2.0 - var23_18 / 2.0);
            var15_10 -= var21_16 + 2.0;
            RusherHackAPI.getWindowManager().getWindowHandler().getContentHandler().handleRenderContent(var0_2, var1_3, var3_4, var5_5);
            v2 = var10_12;
        }
    }

    @Override
    public double getHeight() {
        double d;
        block4: {
            int n;
            block3: {
                long l = longValue ^ 0x5B6E58EA191BL;
                ComboContent comboContent = this;
                int n2 = 5 >> 3;
                Iterator<Pair<WindowContent, ComboContent$AnchorSide>> iterator = comboContent.list.iterator();
                int[] nArray = WindowContent.getIntArray_10();
                while (iterator.hasNext()) {
                    double d2 = ((WindowContent)iterator.next().left()).getHeight();
                    double d3 = d2 - (double)n2;
                    n = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                    if (nArray == null) {
                        if (nArray == null) {
                            if (n <= 0) continue;
                            int n3 = n2 = (int)d2;
                        }
                        if (nArray == null) continue;
                    }
                    break block3;
                }
                n = n2;
            }
            d = n;
            if (!Setting.isEnabled_2549()) break block4;
            WindowContent.setIntArray_10(new int[4]);
        }
        return d;
    }

    public void addContent(WindowContent windowContent, ComboContent$AnchorSide object) {
        long l = longValue ^ 0x4384944F181FL;
        ComboContent comboContent = object2;
        Object object2 = object;
        object = comboContent;
        ((ComboContent)object).list.add((Pair<WindowContent, ComboContent$AnchorSide>)Pair.of((Object)windowContent, (Object)object2));
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        Iterator<Pair<WindowContent, ComboContent$AnchorSide>> iterator;
        long l = longValue ^ 0x17E95D8B387FL;
        ComboContent comboContent = iterator;
        iterator = comboContent.list.iterator();
        int[] nArray = WindowContent.getIntArray_10();
        while (iterator.hasNext()) {
            Pair pair = (Pair)iterator.next();
            boolean bl = RusherHackAPI.getWindowManager().getWindowHandler().getContentHandler().handleMouseClicked((WindowContent)pair.left(), d, d2, n, comboContent.windowView);
            while (bl) {
                bl = 4 ^ 5;
                if (nArray != null) continue;
                return bl;
            }
        }
        return false;
    }

    public ComboContent(Window iScrollable) {
        ComboContent comboContent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = comboContent;
        super((Window)iScrollable2);
        IScrollable iScrollable3 = iScrollable;
        ((ComboContent)iScrollable3).list = new ArrayList<Pair<WindowContent, ComboContent$AnchorSide>>();
    }

    public void addContent(WindowContent windowContent) {
        long l = longValue ^ 0xD05D03B22EEL;
        ComboContent comboContent = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = comboContent;
        ((ComboContent)windowContent).addContent(windowContent2, ComboContent$AnchorSide.LEFT);
    }

    public List<Pair<WindowContent, ComboContent$AnchorSide>> getContents() {
        long l = longValue ^ 0x75DDE2332C9L;
        return this.list;
    }

    @Override
    public void unfocus() {
        long l = longValue ^ 0x2CC7576DE897L;
        ComboContent comboContent = this;
        Object object = this = comboContent.list.iterator();
        while (object.hasNext()) {
            ((WindowContent)((Pair)this.next()).left()).unfocus();
            object = this;
        }
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        Iterator<Pair<WindowContent, ComboContent$AnchorSide>> iterator;
        long l = longValue ^ 0x4A1F672CCA2AL;
        ComboContent comboContent = iterator;
        iterator = comboContent.list.iterator();
        int[] nArray = WindowContent.getIntArray_10();
        while (iterator.hasNext()) {
            boolean bl = ((WindowContent)((Pair)iterator.next()).left()).keyTyped(n, n2, n3);
            while (bl) {
                bl = 5 >> 2;
                if (nArray != null) continue;
                return bl;
            }
        }
        return false;
    }

    static {
        ComboContent.doVoid_146();
    }

    private static IdentifierException calcclass_151_76(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_154(long l, long l2) {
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
            case 0 -> 61;
            case 1 -> 58;
            case 2 -> 53;
            case 3 -> 52;
            case 4 -> 44;
            case 5 -> 12;
            case 6 -> 24;
            case 7 -> 10;
            case 8 -> 16;
            case 9 -> 9;
            case 10 -> 40;
            case 11 -> 42;
            case 12 -> 21;
            case 13 -> 60;
            case 14 -> 55;
            case 15 -> 26;
            case 16 -> 22;
            case 17 -> 36;
            case 18 -> 25;
            case 19 -> 63;
            case 20 -> 48;
            case 21 -> 7;
            case 22 -> 50;
            case 23 -> 43;
            case 24 -> 17;
            case 25 -> 8;
            case 26 -> 1;
            case 27 -> 59;
            case 28 -> 14;
            case 29 -> 46;
            case 30 -> 13;
            case 31 -> 5;
            case 32 -> 57;
            case 33 -> 37;
            case 34 -> 47;
            case 35 -> 41;
            case 36 -> 18;
            case 37 -> 3;
            case 38 -> 2;
            case 39 -> 15;
            case 40 -> 54;
            case 41 -> 45;
            case 42 -> 20;
            case 43 -> 38;
            case 44 -> 51;
            case 45 -> 19;
            case 46 -> 34;
            case 47 -> 11;
            case 48 -> 30;
            case 49 -> 35;
            case 50 -> 27;
            case 51 -> 23;
            case 52 -> 56;
            case 53 -> 31;
            case 54 -> 6;
            case 55 -> 29;
            case 56 -> 39;
            case 57 -> 4;
            case 58 -> 62;
            case 59 -> 32;
            case 60 -> 28;
            case 61 -> 0;
            case 62 -> 33;
            default -> 49;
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
        ComboContent.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_146() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0012i\u0003l\u0016?\u000es\u00010\f+\u001epJ!\b#\u0018u\u0010l\u0005:\u00145\u0011+J=\u0014u\u0000-\u0013d\u001et\n6\u0001$\t53+\n.\u0012l'-\n>\u0018u\u0010";
        objectArray[1] = "aQ";
        objectArray[2] = "\u001fpW6XF\u0003jUjBR\u0013i\u001e{FZ\u0015lD6KC\u0019,Eq\u0004D\u0019lTw]\u001d\u0013m^lO]\u0004,swGQ\u001fA_v^V\u001ev";
        objectArray[3] = "X\u001dWcJ?D\u0007U?P+T\u0004\u001e.T#R\u0001DcY:^AE$\u0016=^\u0001T\"OdA\u0006U:\u0016\u001d^\u0001T\"O\u001c^\nG";
        objectArray[4] = "3^{!X\u001d3^l}T\u0012)\u0015lcT\u0007.d>:\u0004";
        objectArray[5] = Double.TYPE;
        ComboContent.listOfString[5] = "java/lang/Double";
        objectArray[6] = "\u0012h9Yl)\u0016u9Hq)Uzv_v5\u000fu{\u0002R!\u0012n";
        objectArray[7] = "g~nj|\u0000lq\u007f%\u001d\u000egz{\u007f";
        objectArray[8] = "\bK$w\u0007\u0013\u0016C>8`\u0012\u0007X3bF\u0014";
        objectArray[9] = "I\\M\u0015\u0002PUFOI\u0018DEE\u0004X\u001cLC@^\u0015\u0011UO\u0000_R^RO@NT\u0007\u000bqGD_\u001fRnOD_\u001c@TlKH\u0015";
        objectArray[10] = "\u000ec\u000e1^'\u0012y\fmD3\u0002zG|@;\u0004\u007f\u001d1M\"\b?\u001cv\u0002%\b\u007f\rp[|6x\u0007{C%\"~\u0007kI<\u0015Y\bqH>\u0004c+~_7";
        objectArray[11] = Integer.TYPE;
        ComboContent.listOfString[11] = "java/lang/Integer";
        objectArray[12] = Boolean.TYPE;
        ComboContent.listOfString[12] = "java/lang/Boolean";
        objectArray[13] = "wnkM^zifq\u0002<fn{";
        objectArray[14] = "NTrj\n\u0003RNp6\u0010\u0017BM;'\u0014\u001fDHaj\u0019\u0006H\bf=\u000b\u0002DK;\r/\u001fOBz35\u0017OGr!\n";
        objectArray[15] = "2h:\u0011\tO.r8M\u0013[>qs\\\u0017S8t)\u0011\u001aJ44\u000fJ\bR8h\u0015^\u0018Q\u001cJ\u0014";
        objectArray[16] = "W\u0004U\u0005c1K\u001eWYy%[\u001d\u001cH~6]X[Ee!J\u0010SHt7\u0016?fRa!Y\u0014^N";
        objectArray[17] = Character.TYPE;
        ComboContent.listOfString[17] = "java/lang/Character";
        objectArray[18] = Void.TYPE;
        ComboContent.listOfString[18] = "java/lang/Void";
        objectArray[19] = "@m\rI%)\\w\u000f\u0015?=LtD\u00048.J1\u0003\t#9]y\u000b\u00042/\u0001V)\u000b>?D~\b\u000b2";
        objectArray[20] = "T\u0019\u000bT3mH\u0003\t\b)yX\u0000B\u0019.j^E\u0005\u00145}I\r\r\u0019$k\u0015\"?\u00193wW\u0007\r\u0018-}";
        objectArray[21] = "\n\u0019\u0018n;d\u0016\u0003\u001a2!p\u0006\u0000Q#%x\u0000\u0005\u000bn(a\fE\n)gf\f\u0005\u001b/>?\u0006\u0004\u00114,\u007f\u0011E</$s\n(\u0010.=t\u000b\u001f[\u0001'r\r\u0004\r\u0013 u\u0000";
        objectArray[22] = "\u001bk |\u0015r\u0007q\" \u000ff\u0017ri1\u000bn\u0011w3|\u0006w\u001d72;Ip\u001dw#=\u0010)\u0017v)&\u0002i\u00007$=\nw\u001bw\"<\u0013) |?&!n\u0011u#\u0011\bj\u0004v)7\ts";
        objectArray[23] = "\u0017\u0015\u0011'jL\u000b\u000f\u0013{pX\u001b\fXjwK\u001dI\u0005llM\u0011\t\u0011'K\\\f\u0013\u001fg\u007f";
        objectArray[24] = "\u0013w";
        objectArray[25] = "*\u000e^&/C/\u000fJT'$*\u0017[&;Z~\u000eBn";
        objectArray[26] = "#\f\u007fm*e*@!|Ilv\u0011\nz/yw\u001b=\u001dr|t\u000f9zw}`},d#;|A1|.<\u001a\u00163txj+\u0012:\u007f-\u0005";
        objectArray[27] = "+;K1Tf+zH!jk!(Q\u0000\u001bx,-+7Ur:<Q1Ti.A\u001b$\b>|0P<\u0011pA";
        objectArray[28] = "T\u000eM6\u0005E\u0002\u0004\f`o\u000fW\bch\u0003\bZt\u0007i\u0004\u0006V\nSp\u001dN:\u001fN`^\u001b\u000b\u001bGk\u000bt";
        objectArray[29] = "5 \u000e9i\u000er)\u0004>\u0017\u0000d\u007f\u001b@*\u0005s*\u001c,*\u00071mg";
        objectArray[30] = "\u001b#uc!IZ=d=Q\u001eK-r^l\u0019\\fu2l\u001b\u001e!\u000e";
        objectArray[31] = "mu&\\\f\u0012ht2.\u000f\u0018*]H\u0015\u0014\u001e$`6A\r\u0007l\fsN\u001f\u0007:r'W\u0006OV";
        objectArray[32] = "u\u0011K~&Mp\u0010_\f\u01bb*.P\u001a1e\u001a+\u0017\u001fh^";
        objectArray[33] = "LY7GS\\\\K.Y/_GV'TtQZL8]BV \u0010<R]V^D%K\u0015:\u001bK7KCDOR.\u0003/\u0001@@.UQUYYf9\u001fBB\u0015aHTZ[[\\";
        objectArray[34] = "A8E%Q3\u0015fB=4#\fi\u0006+H%\n\u0004A<O\u007f\u00005\u0000\"^!p";
        objectArray[35] = "\b0P?>\u0003\u0018zJ Z\u01deg:K%d\u0007\u0016qS<*:\fxZv5\u000b\bqQ#Z";
        objectArray[36] = ":[\u0010Ao\u0011{E\u0001\u001f\u001f@n^-\u0011o\\\u0007\u0015\u0013\u001e!\u001dv^\u000b\u0007o ";
        objectArray[37] = "\bc\f!A\u0012\rb\u0018SHu\bz\t!U\u000b\\c\u0010i";
        objectArray[38] = "=\fq6wv8\reD\u03b8\u0011fM y4!c\n% \u000fzt\u001c.+>~}\u0017{D";
        objectArray[39] = "qRa_~\u0014x\u001e?N\u001d\u010fH\u0012c\u0016z\u00119F=\u0011b";
        objectArray[40] = "n\u0010\u000b(*\f;\u0000\bwW\u00138\u001fXt:)<\u001fX}-86\u001fH}1\u000fQBM~%\u000b6GLjWH1\u0012F|)\u001c(\u000b\u000e\u0010l\u0013:\u000bXn8\n#C4*-\u00131@\fuk\u0016#y_b>B>H[k5\u0017Q";
        objectArray[41] = "\u001d\u0002WP\t\u0002\rHMOm\u053ar\bLJS\u0006\u0003CTS\u001d;";
        objectArray[42] = "01#\u0015Ag0p \u0005\u007fb7:\u001f\t\u0007l6Ks\u0011\u0014}g.}\u0006NjZ{*\u0013\u0003<?u=I\u0014\u0001j\"(\u0004Bdd5r\u0013\u007f1\")}E\u000ez:03x";
        objectArray[43] = "w]mR`\u0000#\u0003jJ\u0005\u0018*\rT\bd\u000b}\u001a8\bfI:adMgO{\u0010/U~\u0001F";
        objectArray[44] = "?S1\f\u001fN:R%~\bDxu>\u0012\u001bI\u0004\u0011?\u0015\u0015EzE&\f])";
        objectArray[45] = "^RV?/\u000f\u0019[\\8Q\u0002\fc\u0002'+^\u0019\u000f\u0002%i\u0019b^^<j\u001e\u000e^\\~-e^RV?/\u000f\u0019[\\8Q";
        objectArray[46] = "c]\u0013\fD!~E\u001e\u000b\"YCj%2Odd\u001a\u001f\u000eR|i\u001d";
        objectArray[47] = "'A\u0013/3\u0017`H\u0019(M\u0007z\u001f\u001a*M@z\nA-!@xH\u0006V";
        objectArray[48] = " T1\bYF%U%zNLgm2\u001bNAg-d\u001aJSwS0\u0003S\u001b\u001b";
        objectArray[49] = "\rKY8Q=\nPA{h-^Ste\u000e>^ICB\u0001$_KRxh}Z\u0010\u0007\u007f\u0017(J\u0013X\u0002";
        objectArray[50] = "GC>\u0014\u0012y\u0012S=Kof\u0011LmH\u0002C\u001fWzA$b\u0019AbA\u0003\u0006CSo^\u0017aFR{,Tf\u0013XmR\u0000\u007f\n\u0010\u0001\u0017\u000fm\nF\u007fC\u0016tB*1E\u0004zEO?R^mx\u0010{L\u000f?@O=I\u001d\u0006HRc\u0012Rw\u0003Jz\\o";
        objectArray[51] = "\u0001i\n\u00198v\u001dd\u001d@\u0000#\nz\u0001\u0017Z+\tj\u0013\u0001m*m<\u001a\u0011r*\u0013h\u0003\b:FVg\u0011\bl8\u0002~\b@\u0000v\u0004l\u0006Gex\u00136\u0011zk4\u00046\u0015Ko=\u000fcz";
        objectArray[52] = "\u0000k\u0003(!+\t']9B$Tf}5#$Yf=c\" KvC7;9\u0003\u001a";
        objectArray[53] = "}U\u007ftX$t\u0019!e;\u0457D\u001e;d[}|A}aI";
        objectArray[54] = "Nv\u0010\u001d\u0004\f\u0006w\r\u0018f\b\u0012w4\u001b\u0000\u000b\u0018t+\u0013\u0000\u000b\u001bf\u0011zX\u0003\u00191R\u0005_\u0018\u0001rk";
        objectArray[55] = "dt\u0007\u0006PIau\u0013tSC#]iOHE-a\u0017\u001bQ\\e\rR\u0014C\\3s\u0006\rZ\u0014_";
        objectArray[56] = "gF\u0003\u0003\u000ft\u007f@\u0006D4+`\u0003$\u001eR(j\u0000>\u0016R-b\u0012\u0001\u007f\u00059v\u0018\u0019\u0014M8k\u001d{";
        objectArray[57] = "8H1^\u0016\u001b1\u0004oOu\u0014lEPO\u0019\u0007a94N\u001e\tmG`W\u0007A\u0001";
        objectArray[58] = ".z\u00117z='6O&\u00194\u00171S\"y&lkD7p]-wJ'b&w`_.\u0019";
        objectArray[59] = "\u00120uiZ8Mvp{coE6Kh\u000e\u007fw+yu\u0003\u0000\u0013*~{\u000f~G3g3c";
        Object[] objectArray2 = objectArray;
        objectArray[60] = "\u001f![\u0019\r?\u001a Ok\b>J?^\u0016\u000eXO*\\Z\u001aiK#W\u000fu";
    }

    private static Class calcClass_146(long l, long l2) {
        Class<?> clazz = null;
        int n = ComboContent.calcInt_154(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ComboContent.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_438(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_439(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_440(long l, long l2) {
        int n = ComboContent.calcInt_154(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ComboContent.calcClass_146(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ComboContent.calcClass_146(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ComboContent.calcField_438(clazz3, string2, clazz2)) != null) {
                    ComboContent.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ComboContent.calcField_439(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ComboContent.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ComboContent.calcClass_146(560703839601053L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_438(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_439(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_440(long l, long l2) {
        int n = ComboContent.calcInt_154(l, l2);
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
                clazz3 = ComboContent.calcClass_146(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ComboContent.calcClass_146(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ComboContent.calcMethod_438(clazz, string, clazz2, n2, classArray2)) != null) {
                        ComboContent.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ComboContent.calcClass_146(560703839601053L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ComboContent.calcMethod_439(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ComboContent.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ComboContent.calcClass_146(560703839601053L, 0L);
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

    private static MethodHandle calcMethodHandle_146(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f5' || c == 't' || c == '\u00d2' || c == 'q') {
                field = ComboContent.calcField_440(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ComboContent.calcMethod_440(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'R' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_179(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ComboContent.calcMethodHandle_146(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_183(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ComboContent.class, "calcObject_179", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

