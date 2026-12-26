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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.CipherUtil34;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.ListSettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class BindSettingUtil
extends CipherUtil34<BindSetting> {
    private boolean boolValue;
    private final Animation animation;
    private static final long longValue = VectorUtil.calcUtil3_2(1429241151626921011L, 3575328245782273764L, MethodHandles.lookup().lookupClass()).calcLong_10(256467617251322L);
    private static final String string;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        long l = longValue ^ 0x2004EA0499FEL;
        boolean bl = ListSettingUtil2.isEnabled_1252();
        int n4 = n;
        BindSettingUtil bindSettingUtil = this;
        boolean bl2 = bindSettingUtil.boolValue;
        if (!bl) {
            if (bl2) {
                switch (n4) {
                    case 256: 
                    case 259: 
                    case 261: {
                        ((BindSetting)bindSettingUtil.setting).setValue(NullKey.INSTANCE);
                        BindSettingUtil bindSettingUtil2 = bindSettingUtil;
                        break;
                    }
                    default: {
                        ((BindSetting)bindSettingUtil.setting).setValue(new KeyboardKey(n4));
                        BindSettingUtil bindSettingUtil2 = bindSettingUtil;
                    }
                }
                bindSettingUtil2.boolValue = false;
                return (4 ^ 5) != 0;
            }
            bl2 = super.keyTyped(n4, n2, n3);
        }
        return bl2;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public String getString_0() {
        block2: {
            block3: {
                block6: {
                    block4: {
                        block5: {
                            var1_1 = BindSettingUtil.longValue ^ 92098861084153L;
                            var3_2 = ListSettingUtil2.isEnabled_1253();
                            v0 = var4_3 = this;
                            if (!var3_2) break block2;
                            if (!v0.boolValue) break block3;
                            var5_4 = var4_3.animation.get();
                            cfr_temp_0 = var5_4 - 0.25;
                            v1 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                            if (!var3_2) break block4;
                            if (v1 >= 0) break block5;
                            this = "/";
                            break block6;
                        }
                        cfr_temp_1 = var5_4 - 0.5;
                        v1 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                    }
                    if (!var3_2) ** GOTO lbl23
                    if (v1 < 0) {
                        this = "-";
                    } else {
                        cfr_temp_2 = var5_4 - 0.75;
                        v1 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
lbl23:
                        // 2 sources

                        this = v1 < 0 ? "\\" : "|";
                    }
                }
                v2 = new Object[3 >> 1];
                v2[5 >> 3] = this;
                return String.format(BindManagerBase.calcString_1178(BindSettingUtil.string), v2);
            }
            v0 = var4_3;
        }
        return super.getString_0();
    }

    @Subscribe
    private void setEventMouseKey(EventMouse$Key object) {
        block3: {
            Object object2;
            block4: {
                int n;
                block2: {
                    long l = longValue ^ 0x70E17C947A1AL;
                    boolean bl = ListSettingUtil2.isEnabled_1252();
                    BindSettingUtil bindSettingUtil = object3;
                    Object object3 = object;
                    object = bindSettingUtil;
                    n = ((EventMouse$Key)object3).getAction();
                    if (bl) break block2;
                    if (n != (3 & 5)) break block3;
                    object2 = object;
                    if (bl) break block4;
                    n = ((BindSettingUtil)object2).boolValue ? 1 : 0;
                }
                if (n == 0) break block3;
                object2 = object;
            }
            ((BindSetting)((CipherUtil34)object2).setting).setValue(new MouseKey(((EventMouse$Key)object3).getButton()));
            ((BindSettingUtil)object).boolValue = 3 ^ 3;
            ((EventCancellable)object3).setCancelled((3 & 5) != 0);
        }
    }

    @Override
    public boolean isEnabled() {
        return (3 ^ 3) != 0;
    }

    @Override
    public String getString_2() {
        long l = longValue ^ 0x216A8053EF14L;
        boolean bl = ListSettingUtil2.isEnabled_1252();
        BindSettingUtil bindSettingUtil = this;
        if (!bl) {
            if (bindSettingUtil.boolValue) {
                return "";
            }
            bindSettingUtil = this;
        }
        return ((BindSetting)bindSettingUtil.setting).getDisplayValue();
    }

    public BindSettingUtil(PanelBase<?> panelBase, IPanelItemUtil iPanelItemUtil, BindSetting cipherUtil34) {
        long l = longValue ^ 0x6D982F48558L;
        BindSettingUtil bindSettingUtil = cipherUtil342;
        CipherUtil34<Object> cipherUtil342 = cipherUtil34;
        cipherUtil34 = bindSettingUtil;
        cipherUtil34(panelBase, iPanelItemUtil, cipherUtil342);
        ((BindSettingUtil)cipherUtil34).boolValue = 3 & 4;
        CipherUtil34<Object> cipherUtil343 = cipherUtil34;
        ((BindSettingUtil)cipherUtil34).animation = new Animation(Easing.LINEAR, longValue_1).setLoop((2 ^ 3) != 0).play();
        JsonConfigurationUtil.CONST_4221.subscribe(cipherUtil34);
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        BindSettingUtil bindSettingUtil;
        int n2;
        block4: {
            BindSettingUtil bindSettingUtil2;
            block6: {
                int n3;
                block5: {
                    boolean bl;
                    block2: {
                        block3: {
                            long l = longValue ^ 0x7DF2D0A36BABL;
                            bl = ListSettingUtil2.isEnabled_1253();
                            n2 = n;
                            bindSettingUtil2 = this;
                            n3 = bindSettingUtil2.calcBool_49(d, d2);
                            if (!bl) break block2;
                            if (n3 == 0) break block3;
                            n3 = n2;
                            if (!bl) break block2;
                            if (n3 != 0) break block3;
                            n3 = bindSettingUtil2.boolValue ? 1 : 0;
                            if (!bl) break block2;
                            if (n3 != 0) break block3;
                            bindSettingUtil = bindSettingUtil2;
                            bindSettingUtil2.boolValue = 4 ^ 5;
                            break block4;
                        }
                        n3 = bindSettingUtil2.boolValue ? 1 : 0;
                    }
                    if (!bl) break block5;
                    if (n3 == 0) break block6;
                    ((BindSetting)bindSettingUtil2.setting).setValue(new MouseKey(n2));
                    n3 = 3 >> 1;
                    bindSettingUtil2.boolValue = 3 >> 2;
                }
                return n3 != 0;
            }
            bindSettingUtil = bindSettingUtil2;
        }
        return super.mouseClicked(d, d2, n2);
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        long l = longValue ^ 0x449666311B99L;
        BindSettingUtil bindSettingUtil = object2;
        Object object2 = object;
        Object object3 = object = bindSettingUtil;
        ((PanelItemBase)object3).getPanel().getRenderer();
        ((PanelItemBase)object3).getPanel().getFontRenderer();
        super.render((RenderContext)object2, d, d2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[52];
        listOfString = new String[52];
        BindSettingUtil.doVoid_786();
        long l = longValue ^ 0x410521B7E311L;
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
        byte[] byArray3 = cipher.doFinal("\b\u0094\u00b4:_\u00f2\u00b8\u00ec\u00dd\u00cd0\u0093G8\u0011>".getBytes("ISO-8859-1"));
        string = BindSettingUtil.calcString_740(byArray3).intern();
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = 7369715333976588010L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                BindSettingUtil.listOfString[1] = "java/lang/Boolean";
                BindSettingUtil.listOfString[7] = "java/lang/Double";
                BindSettingUtil.listOfString[12] = "java/lang/Void";
                BindSettingUtil.listOfString[20] = "java/lang/Integer";
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_371(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_740(byte[] byArray) {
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

    private static int calcInt_955(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 34;
            case 2 -> 31;
            case 3 -> 29;
            case 4 -> 11;
            case 5 -> 62;
            case 6 -> 32;
            case 7 -> 48;
            case 8 -> 13;
            case 9 -> 39;
            case 10 -> 61;
            case 11 -> 7;
            case 12 -> 9;
            case 13 -> 25;
            case 14 -> 35;
            case 15 -> 41;
            case 16 -> 38;
            case 17 -> 47;
            case 18 -> 58;
            case 19 -> 49;
            case 20 -> 27;
            case 21 -> 22;
            case 22 -> 52;
            case 23 -> 5;
            case 24 -> 18;
            case 25 -> 28;
            case 26 -> 54;
            case 27 -> 43;
            case 28 -> 6;
            case 29 -> 19;
            case 30 -> 17;
            case 31 -> 45;
            case 32 -> 57;
            case 33 -> 60;
            case 34 -> 8;
            case 35 -> 0;
            case 36 -> 55;
            case 37 -> 24;
            case 38 -> 36;
            case 39 -> 63;
            case 40 -> 23;
            case 41 -> 53;
            case 42 -> 42;
            case 43 -> 15;
            case 44 -> 46;
            case 45 -> 30;
            case 46 -> 59;
            case 47 -> 14;
            case 48 -> 21;
            case 49 -> 16;
            case 50 -> 40;
            case 51 -> 1;
            case 52 -> 2;
            case 53 -> 44;
            case 54 -> 50;
            case 55 -> 56;
            case 56 -> 20;
            case 57 -> 10;
            case 58 -> 12;
            case 59 -> 3;
            case 60 -> 26;
            case 61 -> 51;
            case 62 -> 33;
            default -> 37;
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
        BindSettingUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_786() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "cj\u0004XTj\u007fp\u0006\u0004N~osM\u0015Jviv\u0017XOr|tM\u0255";
        objectArray[1] = Boolean.TYPE;
        BindSettingUtil.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "j*\\CLxv0^\u001fVlf3\u0015\u000eRd`6OCW`u4\u0015\u03da";
        objectArray[3] = "\u0013XH!la\u0013X_}`n\t\u0013_c`{\u000eb\r:0";
        objectArray[4] = "{\u001ffq\tng\u0005d-\u0013zw\u0006/<\u0017rq\u0003uq\u0012vd\u0001/\u03d7";
        objectArray[5] = "hV\u0011j\u001dVcY\u0000%`Np^\tl";
        objectArray[6] = "[S$^[\fGI&\u0002A\u0018WJm\u0013F\u000bQ\u000f\"\u001e@\u0014UU*\u001fGWuO*\u001dH\r]N-";
        objectArray[7] = Double.TYPE;
        BindSettingUtil.listOfString[7] = "java/lang/Double";
        objectArray[8] = "\u0014@;/1<\bZ9s+(\u0018Yrb,;\u001e\u001c>h--Up5o'\u0004\u001a\\=f&;9S/d";
        objectArray[9] = "!\u0010w\u007f/1T0|p>~5>w{:$A";
        objectArray[10] = "\u0017V1\u001e]\u0013\u000bL3BG\u0007\u001bOxS@\u0014\u001d\n3FJ\b\f\n\u0013FJ\b\ff#C";
        objectArray[11] = "f'a^Cem(p\u0011\"kf#tK";
        objectArray[12] = Void.TYPE;
        BindSettingUtil.listOfString[12] = "java/lang/Void";
        objectArray[13] = "(,Bkvh46@7l|$5\u000b&ko\"pD+mp&*L*j3\u0002?V,jz";
        objectArray[14] = "J0t?\u001f_V*vc\u0005KF)=r\u0001C@,g?\u0432";
        objectArray[15] = "@_C_.m\\EA\u00034yLF\n\u00120qJCP_5u_A\n\u0570";
        objectArray[16] = "L'\u0002\u0002\b\u007fP=\u0000^\u0012k@>KO\u0015xF{\u0016I\u000e~J;\u0002\u0002)oW!\fB\u001d";
        objectArray[17] = "\u0003Pu!vE\u001fJw}lQ\u000fI<lhY\tLf!e@\u0005\fajpD\u0005Lu!FY\u0002FAjpD\u0005Lu";
        objectArray[18] = "] 6\rl$A:4Qv0Q9\u007f@r8W<%\rw<B>\u007f\u017e";
        objectArray[19] = "{R\u0006X\u0010'gH\u0004\u0004\n3wKO\u0015\u000e;qN\u0015X\u0003\"}\u000e\u0004\u0000\u0007<`SO\u0015\u000e;qN\u0015X\u000b<dU\u0015X'$qN\u0015;\r'gEE=\u0007+";
        objectArray[20] = Integer.TYPE;
        BindSettingUtil.listOfString[20] = "java/lang/Integer";
        objectArray[21] = "J\u000blCA\u0018V\u0011n\u001f[\fF\u0012%\u000e\\\u001f@Wn\u001bV\u0003QW\u007f\u0014C\b\u000b<}\b]\u0019f\u0018e\u000eV\u0001I\u0018i\u0001V";
        objectArray[22] = "w@lH{1kZn\u0014a%{Y%\u0005e-}\\\u007fHh4q\u001c~\u000f'4y\\n\n'\u0014y\\n\n@0}_I\u0007z!";
        objectArray[23] = "g\u0014\u0014_)\u0004{\u000e\u0016\u00033\u0010k\r]\u00127\u0018m\b\u0007_:\u0001aH\u0006\u0018u\u0001i\b\u0016\u001du!i\b\u0016\u001d\u0019\u0010{\u0003";
        objectArray[24] = "|O~m\t^`U|1\u0013JpV7 \u0017BvSmm\u001a[z\u0013k&\u0015OvO7%\u0014Eg\u0013P\u0005\u0014Ego|-\u001fNaXk";
        objectArray[25] = "iG\u0013:\u0019\u0019u]\u0011f\u0003\re^Zw\u0007\u0005c[\u0000:\n\u001co\u001b\u0006q\u0005\bcGZ]9\thQ\u0011f\u000e\u001e4q";
        objectArray[26] = "\u0017\u0004\u000fS-2\u000b\u001e\r\u000f7&\u001b\u001dF\u001e05\u001dX\n\u00141#V\u001d\r\u0004q\t\r\u001a\u00046:>";
        objectArray[27] = "\u001aUl),\t\u0015V1S\u0451g\u000eO+\")[\u0018\u00179S";
        objectArray[28] = "=$u\"4P|uz$JB\u0004~*\u007f!@i='`!+>%)v!F}(6vJ";
        objectArray[29] = "&T\"\t@\u0018q\f%\f,\f'N\u0007ZP\u0002-TN]S\u001dv[7QU\u001ft2";
        objectArray[30] = "W\n_X\u000f\f\u000fJ\u0013\u0000b\u001a\u0015\\\u0015\u000f\u0018\u0000\u0002[n[\u0018^\u001aM\u0004_\u000f\u0001V6^\u0019\u001b\f\u0005[\u0001X\u001f\u000eh";
        objectArray[31] = "Pky%VK\u0012'90+\u000bj 0g\u0013\u0011V ?f@sQkxgIOQdy4+";
        objectArray[32] = "ruw'HWp'dx5\u034e\u001ep5uJ\t{-2nP1#qba\rT~vy{5N\u007f0xz\tX'\"\t";
        objectArray[33] = "VW0u#\u000f\u0017\u0006?s]\u0099oHo7,\u0010S^7%";
        objectArray[34] = "\u00007\u007f\u000fy\tWox\n\u0015\u001d\u0001-YJi\u000e\u000b7\u0013[j\fP8jWl\u000eRQ";
        objectArray[35] = "W+oA\tqZ<,\u0000h;jmm\u0005PuVmb\u0004\u0003\u0017Q&%\u0005\n+Q)$Vh";
        objectArray[36] = "\u0012lw{w\rF0(nO\u0019\u0014.\u0002j4\u000e\u001d;?U&\u0012\u0004?N0?NA0r00O\u0012R";
        objectArray[37] = "\u0002\"\rzWXQt\u000b\u007f1Z\u0001f'tWJ\u0001~\bp]!\u0013{\u0011lU\u001d\u0005#\u0003\u001d\u0001\\\u0015w\u0001p^\u001d\u0011ul";
        objectArray[38] = "\u0012@8\u000b&u\u001dCeq\u017f\u001b\u0006Z\u007f\u0000#'\u0010\u0002mq";
        objectArray[39] = "Pa\u001e\";\u0014_ \u0019*F\u0520a#I~z\u000b\f{\t2\"";
        objectArray[40] = "\u0001)?^A_\t:#\u000e3\u01a7h!a\u0001XR\u00179<\u000f]";
        objectArray[41] = "\u0005\u001d\u0002W>/DB\u000e\u0007G%]\u0017\u0001f{>KO\t\u0014:aG\u001fp";
        objectArray[42] = "\u00180L&={\u00176\u000f1V\u007f\u001b-i70}\u0012Q^24iH3\u000e0g!v";
        objectArray[43] = "3\u000f<&Fj+R2#;n4C\u0001$_h4?`7\u0004g\"Ud [+Y\u000f\"4Vx4Pc0T\u0015";
        objectArray[44] = "\u001d\u0001v\u001br\u000b\\^zK\u000b\u0016L\u001e\u0004\u00177\u0012^ZaJ0\tDb";
        objectArray[45] = "\u0005\u0000{?\u001bOQ\u000ffm\u007f5u*KN%q\u0005\u0000{?\u001bOQ\u000ffm";
        objectArray[46] = "\u0010b~\u0000IuQ=rP0|A}HVW\u007f,~mLAc\u0010h5^0;Os=HBz\u0010\u007fm1";
        objectArray[47] = "q\u0012\u0014\u0005]00C\u001b\u0003#\u0161HNIH\u00122:\u000f\u0016DB";
        objectArray[48] = ".S\f\u0012e\u000e~Q_Z[\u0003,C \f=\u0010\u001bR\b\u00076\u0016,En\u0004$\t8\u0005\u0004\u0001$\u0017;?";
        objectArray[49] = "L*>\u0007\"/\u001c(mO\u001c\"N:\u0006\u0013z!N<1\u0004\u001c-F a\u0002-/\\$a~";
        objectArray[50] = "q$\u0004-\u0003\u0011q+\u0005~aC-.Y|\u001d-q$\u0004-\u0003\u0011q+\u0005~a\u0013z*G-\u0001O3+Y\u0015Z]rl^)ZRs?<";
        Object[] objectArray2 = objectArray;
        objectArray[51] = "V\u007f<\u001bv#Gz3J\nSqK\u00022LYz\u0010?\u0014hrK!.\u0011g#";
    }

    private static Class calcClass_697(long l, long l2) {
        Class<?> clazz = null;
        int n = BindSettingUtil.calcInt_955(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BindSettingUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2091(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2092(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2093(long l, long l2) {
        int n = BindSettingUtil.calcInt_955(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BindSettingUtil.calcClass_697(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BindSettingUtil.calcClass_697(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BindSettingUtil.calcField_2091(clazz3, string2, clazz2)) != null) {
                    BindSettingUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BindSettingUtil.calcField_2092(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BindSettingUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BindSettingUtil.calcClass_697(787716112398090L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2091(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2092(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2093(long l, long l2) {
        int n = BindSettingUtil.calcInt_955(l, l2);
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
                clazz3 = BindSettingUtil.calcClass_697(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BindSettingUtil.calcClass_697(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BindSettingUtil.calcMethod_2091(clazz, string, clazz2, n2, classArray2)) != null) {
                        BindSettingUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BindSettingUtil.calcClass_697(787716112398090L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BindSettingUtil.calcMethod_2092(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BindSettingUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BindSettingUtil.calcClass_697(787716112398090L, 0L);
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

    private static MethodHandle calcMethodHandle_697(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'J' || c == 'd' || c == '\u00ea' || c == '\u00e4') {
                field = BindSettingUtil.calcField_2093(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BindSettingUtil.calcMethod_2093(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_957(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BindSettingUtil.calcMethodHandle_697(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1085(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BindSettingUtil.class, "calcObject_957", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

