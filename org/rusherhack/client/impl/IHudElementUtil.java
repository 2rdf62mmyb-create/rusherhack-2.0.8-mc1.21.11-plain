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
import com.mojang.blaze3d.platform.Window;
import net.minecraft.IdentifierException;
import org.rusherhack.client.CipherUtil8;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.ColorUtil2;
import org.rusherhack.client.impl.IFeatureUtil;
import org.rusherhack.client.impl.ListHudElementUtil4;
import org.rusherhack.client.impl.SettingUtil4;
import org.rusherhack.client.impl.StringBufferUtil24;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class IHudElementUtil
extends IFeatureUtil {
    public final /* synthetic */ ListHudElementUtil4 listHudElementUtil4;
    private final ColorUtil2 colorUtil2;
    private static final long longValue = VectorUtil.calcUtil3_2(6317167304483721668L, 858982954071187868L, MethodHandles.lookup().lookupClass()).calcLong_10(26718344082589L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public void renderElements(RenderContext object, double d, double d2) {
        IHudElementUtil iHudElementUtil = object2;
        Object object2 = object;
        object = iHudElementUtil;
        super.renderElements((RenderContext)object2, d, d2);
    }

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        IHudElementUtil iHudElementUtil;
        int n;
        block8: {
            ColorUtil2 colorUtil2;
            block7: {
                double d3;
                block6: {
                    long l = longValue ^ 0x20667AF855C4L;
                    n = IFeatureUtil.getInt_90();
                    iHudElementUtil = this;
                    double d4 = iHudElementUtil.colorUtil2.getX() - 0.0;
                    d3 = d4 == 0.0 ? 0 : (d4 < 0.0 ? -1 : 1);
                    if (n != 0) break block6;
                    if (d3 < 0) {
                        iHudElementUtil.colorUtil2.setX(0.0);
                    }
                    colorUtil2 = iHudElementUtil.colorUtil2;
                    if (n != 0) break block7;
                    double d5 = colorUtil2.getY() - 0.0;
                    d3 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                }
                if (d3 >= 0) break block8;
                colorUtil2 = iHudElementUtil.colorUtil2;
            }
            colorUtil2.setY(0.0);
        }
        Window net.minecraft.client.data.models.model.package-info = Globals.Minecraft.method_22683();
        IHudElementUtil iHudElementUtil2 = iHudElementUtil;
        IHudElementUtil iHudElementUtil3 = iHudElementUtil2;
        float f = iHudElementUtil2.getScale();
        double d6 = iHudElementUtil2.colorUtil2.getScaledWidth();
        if (n == 0) {
            if (iHudElementUtil3.colorUtil2.getX() * (double)f + d6 > (double)net.minecraft.client.data.models.model.package-info.method_4486()) {
                iHudElementUtil.colorUtil2.setX(((double)net.minecraft.client.data.models.model.package-info.method_4486() - d6) / (double)f);
            }
            iHudElementUtil3 = iHudElementUtil;
        }
        super.render(renderContext, d, d2);
    }

    @Override
    public void initialize() {
        block2: {
            long l = longValue ^ 0x28A1365B2972L;
            IHudElementUtil iHudElementUtil = this;
            int n = IFeatureUtil.getInt_90();
            IHudElementUtil iHudElementUtil2 = iHudElementUtil;
            iHudElementUtil2.addPanel(iHudElementUtil2.colorUtil2);
            int n2 = n;
            IHudElementUtil iHudElementUtil3 = iHudElementUtil;
            RusherHackAPI.getRegistry().register(iHudElementUtil3.colorUtil2);
            iHudElementUtil3.colorUtil2.getItemList().clear();
            Object object = this = JsonConfigurationUtil.jsonConfigurationUtil.getJsonElementManager().getCopyOnWriteArrayList().iterator();
            while (object.hasNext()) {
                IHudElement iHudElement = (IHudElement)this.next();
                if (n2 == 0) {
                    object = this;
                    iHudElementUtil.colorUtil2.addItem(iHudElement);
                    continue;
                }
                break block2;
            }
            iHudElementUtil.colorUtil2.sort();
        }
    }

    @Override
    public void setDefaultPositions() {
        long l = longValue ^ 0x28163801BF8DL;
        IHudElementUtil iHudElementUtil = this;
        iHudElementUtil.colorUtil2.setX(200.0);
        iHudElementUtil.colorUtil2.setY(50.0);
    }

    public IHudElementUtil(ListHudElementUtil4 listHudElementUtil4, SettingUtil4 jsonSerializable) {
        long l = longValue ^ 0x44F1B7CE4D19L;
        IHudElementUtil iHudElementUtil = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = iHudElementUtil;
        ((IHudElementUtil)jsonSerializable).listHudElementUtil4 = listHudElementUtil4;
        super((SettingUtil4)jsonSerializable2);
        JsonSerializable jsonSerializable3 = jsonSerializable;
        JsonSerializable jsonSerializable4 = jsonSerializable;
        ((IHudElementUtil)jsonSerializable).colorUtil2 = new StringBufferUtil24((IHudElementUtil)jsonSerializable4, (PanelHandlerBase)jsonSerializable4, CipherUtil8.calcString_1168(string));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[55];
        listOfString = new String[55];
        IHudElementUtil.doVoid_924();
        long l = longValue ^ 0x29B9BCAA6C6AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("2\u00b5\u001bTJ\u00ce\u00ff\u000e\u00d9\u00c6\u00a6\u00cb\u00a8&\u00ac\b".getBytes("ISO-8859-1"));
                string = IHudElementUtil.calcString_923(byArray3).intern();
                IHudElementUtil.listOfString[7] = "java/lang/Void";
                IHudElementUtil.listOfString[14] = "java/lang/Boolean";
                IHudElementUtil.listOfString[18] = "java/lang/Integer";
                IHudElementUtil.listOfString[21] = "java/lang/Double";
                IHudElementUtil.listOfString[25] = "java/lang/Float";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_437(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_923(byte[] byArray) {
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

    private static int calcInt_1144(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 18;
            case 2 -> 30;
            case 3 -> 11;
            case 4 -> 44;
            case 5 -> 31;
            case 6 -> 29;
            case 7 -> 38;
            case 8 -> 33;
            case 9 -> 63;
            case 10 -> 2;
            case 11 -> 20;
            case 12 -> 49;
            case 13 -> 0;
            case 14 -> 39;
            case 15 -> 59;
            case 16 -> 55;
            case 17 -> 37;
            case 18 -> 60;
            case 19 -> 12;
            case 20 -> 57;
            case 21 -> 14;
            case 22 -> 9;
            case 23 -> 34;
            case 24 -> 28;
            case 25 -> 61;
            case 26 -> 58;
            case 27 -> 42;
            case 28 -> 26;
            case 29 -> 13;
            case 30 -> 52;
            case 31 -> 1;
            case 32 -> 17;
            case 33 -> 21;
            case 34 -> 27;
            case 35 -> 10;
            case 36 -> 36;
            case 37 -> 43;
            case 38 -> 5;
            case 39 -> 47;
            case 40 -> 16;
            case 41 -> 4;
            case 42 -> 3;
            case 43 -> 46;
            case 44 -> 62;
            case 45 -> 48;
            case 46 -> 19;
            case 47 -> 35;
            case 48 -> 8;
            case 49 -> 23;
            case 50 -> 6;
            case 51 -> 54;
            case 52 -> 15;
            case 53 -> 32;
            case 54 -> 40;
            case 55 -> 24;
            case 56 -> 53;
            case 57 -> 56;
            case 58 -> 50;
            case 59 -> 22;
            case 60 -> 51;
            case 61 -> 45;
            case 62 -> 41;
            default -> 25;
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
        IHudElementUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_924() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "3,\u00124u\u000e/6\u0010ho\u001a?5[yk\u001290\u00014n\u0016,2[\u046c";
        objectArray[1] = "_(\u000b\u007f\u00066C2\t#\u001c\"S1B2\u0018*U4\u0018\u007f\u001d.@6B\u00a1";
        objectArray[2] = "O\u0015>t-\fQ\u001d$;`\u0016K\u0017=gq\u001cK\u0000fVl\t\\;&Bq\u0010Q\u0011\tgq\u0018\\8!fw";
        objectArray[3] = "H\u0006zep\u001eV\u000e`*\u0017\u001fG\u0015mp1\u0019";
        objectArray[4] = "* ?20h6:=n*|&9v\u007f.t <,2+p5>v\u053b";
        objectArray[5] = ">acT1g\"{a\b+s2x*\u0019/{4}pT\"b8=w\u00030f4~*3\u0011g\"{a\b\u000bs2xV\u001f${\"gv\u0003";
        objectArray[6] = "\u0018|yYFi\u0004f{\u0005\\}\u0014e0\u0014[n\u0012 w\u0019@y\u0005h\u007f\u0014QoYGL\u0012Ry\u0005kp\u0014Q}\u0015b{";
        objectArray[7] = Void.TYPE;
        IHudElementUtil.listOfString[7] = "java/lang/Void";
        objectArray[8] = "[\u001e[s(\u0013G\u0004Y/2\u0007W\u0007\u0012>6\u000fQ\u0002Hs;\u0016]Bn()\u000eQ\u001et<9\ru<u";
        objectArray[9] = "\u001e\u000eiE\t\u0003\u0015\u0001x\nh\r\u001e\n|P";
        objectArray[10] = "\u001e\u0000\u000f\u00139O\u001e\u0000\u0018O5@\u0004K\u0018Q5U\u0003:J\be";
        objectArray[11] = "t<pJX\u0001h&r\u0016B\u0015x%9\u0007F\u001d~ cJK\u0004r`b\r\u0004\u0004z r\b\u0004$z r\bb\u0015u*{\u0001X6z=r";
        objectArray[12] = "#\nR\u0014j2?\u0010PHp&/\u0013\u001bYt.)\u0016A\u0014y7%V@S6\u0002 \u001dX_v3\u000e\u0019F_";
        objectArray[13] = "\u0002(Q?5f\u001e2Sc/r\u000e1\u0018r+z\b4B?\u0418";
        objectArray[14] = Boolean.TYPE;
        IHudElementUtil.listOfString[14] = "java/lang/Boolean";
        objectArray[15] = ";(wA\u0014\\'2u\u001d\u000eH71>\f\n@14dA\u0007Y=te\u0006HY54u\u0003Hy54u\u0003$H'?";
        objectArray[16] = "5v>(,\u000f+~$gN\u0013,c";
        objectArray[17] = "`y4~\u001cn|c6\"\u0006zl`}3\u0002rje'~\u0007v\u007fg}\u04da";
        objectArray[18] = Integer.TYPE;
        IHudElementUtil.listOfString[18] = "java/lang/Integer";
        objectArray[19] = "q\u00055\u000f,\nm\u001f7S6\u001e}\u001c|B1\r{Y4D?\u000bk\u00057\u000f\u00179{\u0016&T,\u001a";
        objectArray[20] = "\u001d\u0010:\u0014%\u0019\u0001\n8H?\r\u0011\tsY;\u0005\u0017\f)\u00146\u001c\u001bL(Sy\u001c\u0013\f8Vy%\"\u00033_;%\u0006\u00070";
        objectArray[21] = Double.TYPE;
        IHudElementUtil.listOfString[21] = "java/lang/Double";
        objectArray[22] = "fU\u001d\u001aJKfU\nFFD|\u001e\nXFQ{oX\u0004\u0013\u0013";
        objectArray[23] = "72\u0014\u0010l472\u0003L`;-y\u0003R`.*\bS\u000f1";
        objectArray[24] = "\u0006\u001bD?}$\u001a\u0001Fcg0\n\u0002\rrc8\f\u0007W?n!\u0000GVx!\u0002\n\bOtk\u0014\u0005\fNta%+\bPt";
        objectArray[25] = Float.TYPE;
        IHudElementUtil.listOfString[25] = "java/lang/Float";
        objectArray[26] = "lta55\rpnci/\u0019`m(x+\u0011fhr5&\bj(Aw(\u001abju";
        objectArray[27] = "KP0\u000f'\u000bWJ2S=\u001fGIyB9\u0017AL#\u000f\u0391";
        objectArray[28] = "pO\u0005f\u001b){@\u0014)f1hG\u001d`";
        objectArray[29] = "JsWO\u0011g\u00110\u0000&\u0244V\u00122Y]\u001f<\u0015u\u0019\u001f";
        objectArray[30] = ":LKTA\u0005d\u001fYC})\u0001O[\u001eC\b|\nKG\u001dj";
        objectArray[31] = "Fj\u007fV}\u0005\u0019zyB\u0007XEmuNkj\u0014-%\u0017\u0007VP)tO}LB~t)";
        objectArray[32] = "|$Ur_Z2rSd-M/alxBC9aLd-\u0019$'DnBO\" \t\u0015";
        objectArray[33] = ",\u0006j\u0001E\u0002h\u000e!^}\u0019{\u0011,1C\u0005z\r!S\u001e\u0002*\u0019P";
        objectArray[34] = "g\u001f/[%!<\\x2<\u00109\u0000$_%ljY'WU/gZrB)|>Yz2";
        objectArray[35] = "\u001d\r\u0017:46\u0017\u0015\u0016%W9A\b\"41=IdJ?o.S\u0015A2k\"-Y\u0017e,j\\YD%kP";
        objectArray[36] = "\u0000L 8k-\bZto\n\u009e1\u000f\"jxv^QqxoJ";
        objectArray[37] = "0Y\u0001\r\u0002!;T\u0005\u0001|+mGis\u0011\"\u007fCGJ\u001b-lT9N\u0011h{\u0001HNB(<;";
        objectArray[38] = "K\u0013\u0013G p\u000f\u001bX\u0018\u0018m\u0018\u000fo\u001ahqq\u001d\u0013Lui\u000f\u0012E\u000b%\r";
        objectArray[39] = "\u001c\u0002MQ)4\u000b\u0004H\u0007R#\u001e\u0002+\u0000;(\u001e\u0012/\n>0\u0013~\u001d\u0019-4\rG\u0017\u0016>#s";
        objectArray[40] = "_\u0013\u001d\u0005GG\u000b\u001b\u000b\u0017&H[\u000e-\u0015KBr\u0013\u0017\u0015&M]\u001c\bSA]U\u0013\fi";
        objectArray[41] = "I*\"l\u00101\u0019\u007f-~nnO8\u001cj\u0007eOD'`VhBx*=^s\"";
        objectArray[42] = "n\t+EdR~\u0001$A^^`\u000f,[^\biZ>\u001b/\b:\u001ay!";
        objectArray[43] = "%Q\u000eU*du\u0004\u0001GT\u046aNT\u0013\u0000524N\u0001W5T";
        objectArray[44] = "LMb*F\u0010\u0018Et8'\u0019I@R:J\u0015%@#zZ\u0002C\u0010m,^pHCq-K\u001cJA+-'";
        objectArray[45] = "B-#l%HEjc.[Y\u001cha\u0017fOCi'ff\u001c\u0003.\u001d";
        objectArray[46] = "\t~u$\u0005QLn,zgMLi7s\u001bKJ\u0004w}]\u001c\by3u\u0016C0";
        objectArray[47] = "DHQ\u001dPU\u0012NVP+@\u0012A\n\u0014WW\u0005.W\u0015N\u0003\u0005\\\b\u0016PD\u007f\u0013\u0006WP\u0000\u000e\u0013U\u0017\u0017:";
        objectArray[48] = "Us\u001797k^~\u00135Ia\bm~G$h\u001aiQ~.g\t~/z$\"\u001e+^zwbY\u0011";
        objectArray[49] = "euN~s\rnxJr\r\u00138k'\u0000`\u000e*o\b9j\u00019xv";
        objectArray[50] = "<\u000f\u001dGjV3Y\u000e\u0007\u0017^>\u001c\u001e\u001b{liZ@L,;=\u001b\u0014\u0003m\u0003b\u000b\u0012\u0017\u0017";
        objectArray[51] = "anK2F6jcO>8(<p#LU5.t\ru_:=cs";
        objectArray[52] = "\u00038#'\n#\u000b.wpk\u038c2qc'S%Uyus\u0004";
        objectArray[53] = "$M \" ;4@vs@%..v\"#{8Cyt0;";
        Object[] objectArray2 = objectArray;
        objectArray[54] = "&D\u001aC/\b K\u0010P\u001e\u0283GT\u0007Nw\u0015(\u000f\u0006C o%Q\u000fHd\u0000~P\u0002\u001f\u001e";
    }

    private static Class calcClass_826(long l, long l2) {
        Class<?> clazz = null;
        int n = IHudElementUtil.calcInt_1144(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IHudElementUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2478(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2479(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2480(long l, long l2) {
        int n = IHudElementUtil.calcInt_1144(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IHudElementUtil.calcClass_826(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IHudElementUtil.calcClass_826(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IHudElementUtil.calcField_2478(clazz3, string2, clazz2)) != null) {
                    IHudElementUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IHudElementUtil.calcField_2479(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IHudElementUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IHudElementUtil.calcClass_826(686578828550281L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2478(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2479(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2480(long l, long l2) {
        int n = IHudElementUtil.calcInt_1144(l, l2);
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
                clazz3 = IHudElementUtil.calcClass_826(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IHudElementUtil.calcClass_826(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IHudElementUtil.calcMethod_2478(clazz, string, clazz2, n2, classArray2)) != null) {
                        IHudElementUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IHudElementUtil.calcClass_826(686578828550281L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IHudElementUtil.calcMethod_2479(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IHudElementUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IHudElementUtil.calcClass_826(686578828550281L, 0L);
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

    private static MethodHandle calcMethodHandle_826(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'X' || c == 'j' || c == '\u00dd' || c == '\u00e9') {
                field = IHudElementUtil.calcField_2480(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'j' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IHudElementUtil.calcMethod_2480(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1150(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IHudElementUtil.calcMethodHandle_826(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1311(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IHudElementUtil.class, "calcObject_1150", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

