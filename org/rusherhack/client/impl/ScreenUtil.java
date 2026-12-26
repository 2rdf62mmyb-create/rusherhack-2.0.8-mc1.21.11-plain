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
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.SettingUtil4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil10;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil3;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.local.LocalAccess;

public abstract class ScreenUtil
extends Screen
implements Globals,
INamed,
IReferenceable {
    private Screen Screen;
    private IGraphic iGraphic;
    private final String string;
    private String string_1;
    private static int intValue;
    private static final long longValue;
    private static final String string_2;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public void doVoid_418() {
        block2: {
            boolean bl;
            block1: {
                long l = longValue ^ 0x33FD9D0AD24BL;
                int n = ScreenUtil.getInt_58();
                bl = (Boolean)SettingUtil4.CONST_3938.getValue();
                if (n == 0) break block1;
                if (!bl) break block2;
                bl = (Boolean)SettingUtil4.CONST_3920.getValue();
            }
            if (bl) {
                IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doVoid_319();
                IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doFloat(0.0f, 0.0f, Globals.Minecraft.method_22683().method_4486(), Globals.Minecraft.method_22683().method_4502());
                IllegalStateExceptionUtil3.illegalStateExceptionUtil3.doVoid_320();
                IllegalStateExceptionUtil3.illegalStateExceptionUtil3.setInt_16((Integer)SettingUtil4.CONST_3939.getValue());
            }
        }
    }

    public void method_25426() {
        long l = longValue ^ 0x3E1899D94A4L;
        JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getVoidUtil10().setBool_33(3 >> 1);
        super.method_25426();
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x1B46A69A28D9L;
        return this.string;
    }

    public void method(GuiGraphics class_3322, int n, int n2, float f) {
        long l = longValue ^ 0x4EF44112B7A4L;
        float f2 = f;
        ScreenUtil screenUtil = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getVoidUtil10().render(new RenderContext(class_3322, f2), n, n2);
    }

    public void setString(String object) {
        long l = longValue ^ 0x5D17A881FB6L;
        ScreenUtil screenUtil = object2;
        Object object2 = object;
        object = screenUtil;
        ((ScreenUtil)object).string_1 = object2;
    }

    public void setIGraphic(IGraphic object) {
        long l = longValue ^ 0x644E1705B69BL;
        ScreenUtil screenUtil = object2;
        Object object2 = object;
        object = screenUtil;
        ((ScreenUtil)object).iGraphic = object2;
    }

    public ScreenUtil(String object, IGraphic iGraphic) {
        long l = longValue ^ 0x2B0EC66D415EL;
        ScreenUtil screenUtil = object2;
        Object object2 = object;
        Object object3 = object = screenUtil;
        Object object4 = object;
        Object object5 = object2;
        object((Component)Component.method_43470((String)object5));
        ((ScreenUtil)object4).string = ((String)object5).replace(Scrollbar.calcString_118("\u001c"), "_").toLowerCase();
        ((ScreenUtil)object4).string_1 = object2;
        ((ScreenUtil)object3).iGraphic = iGraphic;
        ((ScreenUtil)object3).Screen = null;
    }

    @Override
    public String getDisplayName() {
        long l = longValue ^ 0x67C8B2804E99L;
        return this.string_1;
    }

    @Override
    public String getReferenceKey() {
        long l = longValue ^ 0x688B294B3935L;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[5 >> 3] = this.getName();
        return String.format(Scrollbar.calcString_118(string_2), objectArray);
    }

    public float getFloat_26() {
        return 1.0f;
    }

    public void method_25419() {
        long l = longValue ^ 0x94050BD6B53L;
        JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getVoidUtil10().setBool_33(3 >> 2);
        Globals.Minecraft.method_1507(this.Screen);
        this.Screen = null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean method_25402(MouseButtonEvent class_119092, boolean bl) {
        long l = longValue ^ 0x2E905CBD9B56L;
        ScreenUtil screenUtil = voidUtil10;
        MouseButtonEvent class_119093 = class_119092;
        double d = class_119093.x();
        double d2 = class_119093.y();
        int n = class_119093.method_74245();
        int n2 = ScreenUtil.getInt_57();
        VoidUtil10 voidUtil10 = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getVoidUtil10();
        boolean bl2 = voidUtil10.isHovered(d, d2);
        if (n2 != 0) return bl2;
        if (bl2) {
            bl2 = voidUtil10.mouseClicked(d, d2, n);
            if (n2 != 0) return bl2;
            if (bl2) {
                return (4 ^ 5) != 0;
            }
        }
        bl2 = super.method_25402(class_119092, bl);
        return bl2;
    }

    public boolean method_25421() {
        block3: {
            Screen class_4372;
            block2: {
                long l = longValue ^ 0x617981C6B0BBL;
                int n = ScreenUtil.getInt_57();
                class_4372 = this.Screen;
                if (n != 0) break block2;
                if (class_4372 == null) break block3;
                class_4372 = this.Screen;
            }
            return class_4372.method_25421();
        }
        return false;
    }

    public void method_25410(int n, int n2) {
        ScreenUtil screenUtil;
        long l = longValue ^ 0x5305E57F708CL;
        int n3 = ScreenUtil.getInt_57();
        int n4 = n2;
        ScreenUtil screenUtil2 = screenUtil = this;
        if (n3 == 0) {
            if (screenUtil2.Screen != null) {
                screenUtil.Screen.method_25410(n, n4);
            }
            screenUtil2 = screenUtil;
        }
        super.method_25410(n, n4);
    }

    public void method_25394(GuiGraphics class_3322, int n, int n2, float f) {
        ScreenUtil screenUtil;
        long l = longValue ^ 0x209EA905EF92L;
        int n3 = ScreenUtil.getInt_58();
        float f2 = f;
        ScreenUtil screenUtil2 = screenUtil = this;
        if (n3 != 0) {
            if (screenUtil2.Screen != null) {
                ScreenUtil screenUtil3 = screenUtil;
                screenUtil3.Screen.method_25420(class_3322, n, n2, f2);
                screenUtil3.Screen.method_25394(class_3322, -1, -1, f2);
            }
            screenUtil2 = screenUtil;
        }
        GuiGraphics class_3323 = class_3322;
        screenUtil.doVoid_418();
        super.method_25394(class_3323, n, n2, f2);
        screenUtil2.method(class_3323, n, n2, f2);
    }

    public void setclass_437(Screen class_4372) {
        long l = longValue ^ 0x55AA632DE1EEL;
        int n = ScreenUtil.getInt_57();
        ScreenUtil screenUtil = screenUtil2;
        ScreenUtil screenUtil2 = class_4372;
        class_4372 = screenUtil;
        if (n == 0) {
            if (screenUtil2 instanceof ScreenUtil) {
                screenUtil2 = screenUtil2.Screen;
            }
            class_4372.Screen = screenUtil2;
        }
    }

    public ScreenUtil(String object) {
        ScreenUtil screenUtil = object2;
        Object object2 = object;
        object = screenUtil;
        ((ScreenUtil)object)((String)object2, null);
    }

    public void method_25393() {
        long l = longValue ^ 0x572385C8F394L;
        int n = ScreenUtil.getInt_58();
        ScreenUtil screenUtil = this;
        if (n != 0) {
            if (screenUtil.Screen != null) {
                this.Screen.method_25393();
            }
            screenUtil = this;
        }
        super.method_25393();
    }

    public boolean method_25403(MouseButtonEvent object, double d, double d2) {
        ScreenUtil screenUtil = screenUtil2;
        ScreenUtil screenUtil2 = object;
        object = screenUtil;
        return super.method_25403((MouseButtonEvent)screenUtil2, d, d2);
    }

    public IGraphic getIGraphic() {
        long l = longValue ^ 0x4ACDBA3E046L;
        return this.iGraphic;
    }

    public void method_25420(GuiGraphics class_3322, int n, int n2, float f) {
        float f2 = f;
        ScreenUtil screenUtil = this;
    }

    public boolean method_25406(MouseButtonEvent object) {
        ScreenUtil screenUtil = screenUtil2;
        ScreenUtil screenUtil2 = object;
        object = screenUtil;
        return super.method_25406((MouseButtonEvent)screenUtil2);
    }

    public static void setInt_19(int n) {
        intValue = n;
    }

    public static int getInt_57() {
        return intValue;
    }

    public static int getInt_58() {
        int n = ScreenUtil.getInt_57();
        if (n == 0) {
            return 66;
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(438583497805910358L, 6537268866829234352L, MethodHandles.lookup().lookupClass()).calcLong_10(94674147574387L);
        long l = longValue ^ 0x6E8D90846FB7L;
        listOfObject = new Object[80];
        listOfString = new String[80];
        ScreenUtil.doVoid_422();
        if (ScreenUtil.getInt_58() == 0) {
            ScreenUtil.setInt_19(59);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0090\u00b5\u00a4\u001c\u008d?\u00e8\u0089\u00ac\u000b\u0011Uzp\u0005M".getBytes("ISO-8859-1"));
                string_2 = ScreenUtil.calcString_284(byArray3).intern();
                ScreenUtil.listOfString[1] = "java/lang/Double";
                ScreenUtil.listOfString[2] = "java/lang/Boolean";
                ScreenUtil.listOfString[8] = "java/lang/Integer";
                ScreenUtil.listOfString[11] = "java/lang/Void";
                ScreenUtil.listOfString[27] = "java/lang/Float";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_196(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_284(byte[] byArray) {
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

    private static int calcInt_460(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 8;
            case 2 -> 10;
            case 3 -> 12;
            case 4 -> 16;
            case 5 -> 45;
            case 6 -> 29;
            case 7 -> 42;
            case 8 -> 33;
            case 9 -> 37;
            case 10 -> 60;
            case 11 -> 58;
            case 12 -> 4;
            case 13 -> 62;
            case 14 -> 24;
            case 15 -> 11;
            case 16 -> 50;
            case 17 -> 59;
            case 18 -> 36;
            case 19 -> 15;
            case 20 -> 52;
            case 21 -> 44;
            case 22 -> 9;
            case 23 -> 17;
            case 24 -> 19;
            case 25 -> 56;
            case 26 -> 25;
            case 27 -> 5;
            case 28 -> 3;
            case 29 -> 47;
            case 30 -> 40;
            case 31 -> 6;
            case 32 -> 14;
            case 33 -> 7;
            case 34 -> 38;
            case 35 -> 13;
            case 36 -> 35;
            case 37 -> 27;
            case 38 -> 61;
            case 39 -> 43;
            case 40 -> 23;
            case 41 -> 39;
            case 42 -> 49;
            case 43 -> 57;
            case 44 -> 54;
            case 45 -> 48;
            case 46 -> 22;
            case 47 -> 41;
            case 48 -> 26;
            case 49 -> 2;
            case 50 -> 53;
            case 51 -> 18;
            case 52 -> 34;
            case 53 -> 1;
            case 54 -> 0;
            case 55 -> 32;
            case 56 -> 21;
            case 57 -> 28;
            case 58 -> 51;
            case 59 -> 55;
            case 60 -> 31;
            case 61 -> 46;
            case 62 -> 63;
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
        ScreenUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_422() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0016Fd\u0018nn\n\\fDtz\u001a_-Upr\u001cZw\u0018uv\tX-\u04c4";
        objectArray[1] = Double.TYPE;
        ScreenUtil.listOfString[1] = "java/lang/Double";
        objectArray[2] = Boolean.TYPE;
        ScreenUtil.listOfString[2] = "java/lang/Boolean";
        objectArray[3] = "Ct5[\u0015\u001fCt\"\u0007\u0019\u0010Y?\"\u0019\u0019\u0005^NpDAF\u0014";
        objectArray[4] = "\t, <\u0003d\u00156\"`\u0019p\u00055iq\u001dx\u000303<\u042e";
        objectArray[5] = "s9Tf{/o#V:a;\u007f \u001d+e3y%Gf`7l'\u001d\u04e8";
        objectArray[6] = "_)po04C3r3* S09\".(U5co+,@79\u0429";
        objectArray[7] = "&d\u001bl\u0002\u0002:~\u00190\u0018\u0016*}R!\u001c\u001e,x\bl\u0019\u001a9zR\u0151";
        objectArray[8] = Integer.TYPE;
        ScreenUtil.listOfString[8] = "java/lang/Integer";
        objectArray[9] = "\u0011PRD\rJ\u0011PE\u0018\u0001E\u000b\u001bE\u0006\u0001P\fj\u0017_Q";
        objectArray[10] = "R\u0017l\u007fQ\u000eN\rn#K\u001a^\u000e%2O\u0012X\u000b\u007f\u007fJ\u0016M\t%\u04ee";
        objectArray[11] = Void.TYPE;
        ScreenUtil.listOfString[11] = "java/lang/Void";
        objectArray[12] = "mLx\u0003\u000bUmLo_\u0007Zw\u0007oA\u0007Opv8\u001eQ";
        objectArray[13] = "KPCGVnKPT\u001bZaQ\u001bT\u0005ZtVj\u0004X\u000b";
        objectArray[14] = "c:l\f\u001cX\u007f nP\u0006Lo#%A\u0002Di&\u007f\f\u000f]efLN\u0001Om$x";
        objectArray[15] = "vHDI\u007f%jRF\u0015e1zQ\r\u0004a9|TWIl p\u0014Q\u0002c4|H\r\u0000\u007f1iRJ\u0004#\u0019^HB\u0017e9z";
        objectArray[16] = "k\u000fKzlIw\u0015I&v]g\u0016\u00027rUa\u0013Xz\u007fLmSY wPwSC6tYg\t_zNPe\u0004I&WRt\bX";
        objectArray[17] = "?[\u0000\u0016'24T\u0011YZ*'S\u0018\u0010";
        objectArray[18] = ",Qiq\u000eI'^x>cM'BLuQP#^|u";
        objectArray[19] = "s\u0014A\tYqo\u000eCUCe\u007f\r\bDGmy\bR\tJtuHSSBhoHIEAa\u007f\u0012U\txgn\tJKIen";
        objectArray[20] = "U87\u0001~$I\"5]d0Y!~L`8_$$\u0001e<J&~\u056b";
        objectArray[21] = "\u0005l|'O\b\u0019v~{U\u001c\tu5jR\u000f\u000f0hlI\t\u0003p|'\u007f\u0012\u0005r~hS.\u000fjo`S\u001a";
        objectArray[22] = "\u0002\u0007\u00035S<\u001e\u001d\u0001iI(\u000e\u001eJxM \b\u001b\u00105H$\u001d\u0019JiD'\t\u0010\u00165\u024c";
        objectArray[23] = "\u0004JzE)J\u0018Px\u00193^\bS3\b4M\u000e\u0016n\u000e/K\u0002VzE\bZ\u001fLt\u0005<";
        objectArray[24] = "1xQUu\u0018:w@\u001a\u0014\u00161|D@";
        objectArray[25] = "Y<ZK&XY<M\u0017*WCwM\t*BD\u0006\u001fU\u007f\u0000";
        objectArray[26] = "tv\u0013-?2hl\u0011q%&xoZ`\"5~*\u0007f93rj\u0013-\u00032vf\u0011q\u001e\"op\u001dm*";
        objectArray[27] = Float.TYPE;
        ScreenUtil.listOfString[27] = "java/lang/Float";
        objectArray[28] = "\t\u001e!<$-\u0002\u00110sC/\u0017\u001a08x";
        objectArray[29] = "F\f4#\u0011eM\u0003%l}fC\u0001'#Q";
        objectArray[30] = ")GV\u0011\u001aT)GAM\u0016[3\fAS\u0016N4}\u0011\fE";
        objectArray[31] = "\u0010\u0003[\f)He#P\u00038\u0007\u0004-[\b<]p";
        objectArray[32] = "U\u001a\u0018$k6I\u0000\u001axq\"Y\u0003Qiu*_\u0006\u000b$x3SF\row'_\u001aQX|-^\r\rIv-N\r\u0007~";
        objectArray[33] = "\u0010^]K2e\u001f\u000fCvh$:RA\u001bs2\u00165\u0006Om#\u0019HO\tvez\f\u0006\u0012u<\u0007E@\t3_CVY\u0007x8\u0001S\u0007\r\t";
        objectArray[34] = "(:z-[Q41p9$\u051bE8c(CK'5z,A";
        objectArray[35] = "}qH*G=!\u007f\u000f5~\u015fAjNj\u0015'(gI+\f";
        objectArray[36] = "\"\u001fP'YA>\u0014Z3&\u04c1O\u001dI\"A[-\u0010P&C";
        objectArray[37] = ".&Q\u0012\u0003SzfG\u0017~\u0550\u0015 C\u0005C\u0005u S^Co";
        objectArray[38] = "P+8xLLP;cx&Fku85\u001b\u0012\u0011 !|I,";
        objectArray[39] = "\u0018x`\u0012e}Is9\u0014Y\u0444v}7\u0017`/\u0018,<Nf";
        objectArray[40] = "\u0018uA00b\u0011kD|SprqEr8?\u001b|B3!\\\u0019&F&05\u0014!\u0007?S";
        objectArray[41] = "E;6l\u001aU\u00125qia\u0003G-\u0014~\u0005\u0011GQ*/\u0004\u0011U*2~\u0004\u0010*";
        objectArray[42] = "1RTz\u0005so\u0006Hfx/<JMp\u0014\u001dm\n\u001d)xw7]O/\u0013q4Q]\u0017";
        objectArray[43] = "Mw\f3\u0011\u0002\u001c|U5-\u0550#!VaOTH'Um]l\u001c{NvM\u000eM%[m-";
        objectArray[44] = "\u0011\u00105^K2\u001b\u0015?\r3aL\u001577\u000f5\u001a@OY\nnW\u00132\u0010Lu\u0011p";
        objectArray[45] = "$\u0004)\u0012,,u\u000fp\u0014\u0010\u02e7J\r-T\u007f|.\u0001(VnB(WjD.&$RhU\u0010 r\u0010z\u0015t,w\u0012k+rz5\u0000+O~\u007f7\u0011\u0015\u0014w<6\u000fwE))-o";
        objectArray[46] = "\u0007\u001a\u0013K\u0017\\T\\\u0007\u000bzC\u0003\u001f<\u001b\u001e_\bc_\u0014\u0011@]\bY\u0017\u001dRe";
        objectArray[47] = "\u001e'\u0000\u0007/P\u0013 A\u001eLC\u0018c[\u0005'Tuw\u0005\u0014qRD&N\u0017q9\u0019!GQ'\bHjDQLRI$T\u000f%_NeMl";
        objectArray[48] = "\u001aT\u0016Tz\u001cK_ORF\u04abt\u0000M\u0013:\u0012\u0016Q\u0013\u0006!r";
        objectArray[49] = ":\u0011,\u0015>a\"S,\u0012Xm>F2\u00041a\u0007H2\u00145\u0007`B0\u0018)`\"Gn\u0012X";
        objectArray[50] = "yd2kZ4\u007fi+mga!) <,`'?8<\u000b\u0004\u007fm?-\u0004y6+$kg=\u007f0'2\u001at9+aQZb-6c:\\a!$[h\u0004b7%<*\u0001<=T";
        objectArray[51] = ":Pr!\n)s@b-77gLi![\u00050\r2w\fR5Ww:W0d\tb!7";
        objectArray[52] = "z\u001b\u00024\u001c\u007f&\u0015E+%\u03a6FV^ G>-P],U\u0006y\fF7Ed(RS,%";
        objectArray[53] = "eE\u007f%\u001bs9K8:\"e4I\u00033GgY^yeIi0S~$P\n";
        objectArray[54] = "\u001fv\u00065PmO~\u001aj90s~\\6R\u007f\u001as[wK\u001c\u0018)_bZu\u0015.\u001e{9";
        objectArray[55] = "wk.eJ$+eizs\u0246K\u007fz+\u000f;7|+dL]v}\u007fxK6p~sjs`-pv\"\u0018f.|d\u001a\u0011e4t*~\u001d`6e\u0014%\u0014#7{vtJ6,\u001b";
        objectArray[56] = "GK&N*\u0007\u0016@\u007fH\u0016\u011a)\u001f}\tj\tKN#\u001cqi";
        objectArray[57] = "\u007fJ6\u001a\u000f\"uO<Iwq\"O4sK%t\u001bL\u001dN~9I1T\be\u007f*";
        objectArray[58] = "\u001f/ZO%bC!\u001dP\u001c\u0124#6\u0002\\%`M9\u000bN\"";
        objectArray[59] = "\u0017QF\u0003U^^AV\u000fh@JM]\u0003\u0004r\u001d\f\u0001^Q%\u001eR[\u0015\u0019B\\W\u0005\u001fh";
        objectArray[60] = "@6\"\u0006\u00063Og<;\u04d6\t\u0013>&JLnQ;x@=6M#<[_g\u00136';";
        objectArray[61] = "x\u0017R\u001d;d$\u0019\u0015\u0002\u0002\u021cDX\u000f\u001c~}&\tQ\te\u001d";
        objectArray[62] = "%\u001e\u0001\u000ec0y\u0010F\u0011Z\u0251\u0019^[\n=tb\u0017K\u001a1";
        objectArray[63] = "\u001b\u001f;`\\\u001e\u0016\u0018zy?\u000b\u0017gctR\r;J\u007ff?\u001cL\u001cohV\u0011K]v\u000b";
        objectArray[64] = "s\u000fG\u000e~5:\u001fW\u0002C+.\u0013\\\u000e/\u0019yR\u0007X\u007fN'\u0001\r\u0015%2$PBVCs%\u0004^Q(u&\bLi~((\r\u0004\u0002x+$\u001f<\u000b{1,QX\u0007~3=o\u0003\u000e=2#\rRP()C";
        objectArray[65] = "\u0012\u00195\u00010\fN\u0017r\u001e\t\u04ef.Ti\u0015kMERj\u0019yu";
        objectArray[66] = "J\u0006\\ahIV\rVu\u0017\u0479'\bX>eFE\u0014\byl";
        objectArray[67] = "!9~\u0017\u007f\u001f}79\bF\f\u001dw<\u0010\u007f\u001e}%5R~f#1<Q>\u0006q8~PF";
        objectArray[68] = "DMyquSK\u001cgL4\u0004HJv6N\fH\u0016&>!\u0016\u0012DyLwPJZx1>\u0016Q\u001c\u001buw\rREf<1\u0016\u0014&$+0\u0015NDuu%\u000e.";
        objectArray[69] = "0$i\f\"Znpu\u0010_\u0006=<p\u000634l}([_^6+rY4X5'`a";
        objectArray[70] = "\u0010MrdKNBAu4.DL\r{=Bv\u001bK%j\u0015!A\u0015b7S\u0018\u001fA~+.";
        objectArray[71] = "TRM\rDv\u0006^J]!|\b\u0012DTMN\\S\u001c\f!)\u0005\u0015C\u000eZ`\u0015\u0005O3\u001e~\u001b\u0012DQO \u000e\t$";
        objectArray[72] = "ug\f7}#<w\u001c;@=({\u00177,\u000f\u007f:KjxX!iF,&$\"8\to@e#l\u0015h+c `\u0007P}>.eO;{=\"ww2x'*9\u0013>}%;\u0007H7>$%e\u0019i+?E";
        objectArray[73] = "%N@b>Il^Pn\u0003WxR[boe/\u0013\u0007<;2(HPg;Y.K\\u\u0003\u000fsEY=h\tpIK\u0005<UkR[gm\u000b~I;";
        objectArray[74] = "/\u0005\u00129uAs\u000bU&L\u03c5\u0013HN-.\u0000xNM!<8";
        objectArray[75] = "\u0000]rez\u001a\rZ3|\u0019\u001d\f\u001b(ges\u0000]rez\u001a\rZ3|\u0019\u0017\u0016\u001e,ud\u0013\u0019\\4\u000erOT\n.g\u007fH\u0015\u0013M";
        objectArray[76] = "<E\bXG^6@\u0002\u000b?\u0003kY\u0012\u0001S19\u0019HZ\u0002f;C\u0019\u0004\u0007\r=@\u0015\u0016?";
        objectArray[77] = "5\u0015-H\u0007saU;Mz\u0387\u000e\u0013`D\u000622G R\u0003";
        objectArray[78] = "-\u0012U?\u0015Fc\u0017Pmz\\wh\\i\u0013\u0007y\u0007\u000ee\u0014W";
        Object[] objectArray2 = objectArray;
        objectArray[79] = "\u0015+h5I]I%/*p\u01e2)0nu\u001bG@=i4\u0002";
    }

    private static Class calcClass_373(long l, long l2) {
        Class<?> clazz = null;
        int n = ScreenUtil.calcInt_460(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ScreenUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1119(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1120(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1121(long l, long l2) {
        int n = ScreenUtil.calcInt_460(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ScreenUtil.calcClass_373(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ScreenUtil.calcClass_373(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ScreenUtil.calcField_1119(clazz3, string2, clazz2)) != null) {
                    ScreenUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ScreenUtil.calcField_1120(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ScreenUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ScreenUtil.calcClass_373(1728310561570325L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1119(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1120(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1121(long l, long l2) {
        int n = ScreenUtil.calcInt_460(l, l2);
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
                clazz3 = ScreenUtil.calcClass_373(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ScreenUtil.calcClass_373(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ScreenUtil.calcMethod_1119(clazz, string, clazz2, n2, classArray2)) != null) {
                        ScreenUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ScreenUtil.calcClass_373(1728310561570325L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ScreenUtil.calcMethod_1120(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ScreenUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ScreenUtil.calcClass_373(1728310561570325L, 0L);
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

    private static MethodHandle calcMethodHandle_373(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == 'W' || c == '\u00e8' || c == 'R') {
                field = ScreenUtil.calcField_1121(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'W' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ScreenUtil.calcMethod_1121(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_472(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ScreenUtil.calcMethodHandle_373(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_515(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ScreenUtil.class, "calcObject_472", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

