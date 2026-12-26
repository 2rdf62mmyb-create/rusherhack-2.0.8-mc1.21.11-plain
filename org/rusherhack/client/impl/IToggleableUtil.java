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
import java.util.List;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.BindSetting;
import org.rusherhack.client.impl.BindSettingUtil;
import org.rusherhack.client.impl.BooleanSettingUtil;
import org.rusherhack.client.impl.CipherUtil34;
import org.rusherhack.client.impl.ColorSettingUtil2;
import org.rusherhack.client.impl.ColorUtil;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.ListSettingUtil3;
import org.rusherhack.client.impl.NumberSettingUtil;
import org.rusherhack.client.impl.StringSettingUtil;
import org.rusherhack.client.impl.StringSettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public abstract class IToggleableUtil
extends ColorUtil {
    private final IFeature iFeature;
    private static int intValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x7E7862E69692L;
        int n2 = BindSetting.getInt_85();
        IToggleableUtil iToggleableUtil = iFeature;
        int n3 = iToggleableUtil.calcBool_49(d, d2);
        if (n2 != 0) return n3 != 0;
        if (n3 != 0) {
            n3 = n;
            if (n2 != 0) return n3 != 0;
            if (n3 == 0) {
                IFeature iFeature = iToggleableUtil.getIFeature();
                n3 = iFeature instanceof IToggleable;
                if (n2 != 0) return n3 != 0;
                if (n3 != 0) {
                    ((IToggleable)((Object)iFeature)).toggle();
                    return (3 & 5) != 0;
                }
            }
        }
        n3 = super.mouseClicked(d, d2, n) ? 1 : 0;
        return n3 != 0;
    }

    @Override
    public boolean isEnabled() {
        long l = longValue ^ 0x3939AC1EBB06L;
        int n = BindSetting.getInt_84();
        IToggleableUtil iToggleableUtil = iFeature;
        IFeature iFeature = iToggleableUtil.iFeature;
        boolean bl = iFeature instanceof IToggleable;
        if (n != 0) {
            if (bl) {
                return ((IToggleable)((Object)iFeature)).isToggled();
            }
            bl = true;
        }
        return bl;
    }

    public IToggleableUtil(PanelBase<?> iClickable, IPanelItemUtil iPanelItemUtil, IFeature iFeature) {
        block3: {
            IFeature iFeature2;
            Object object;
            block2: {
                long l = longValue ^ 0x5891E17D361CL;
                int n = BindSetting.getInt_85();
                IToggleableUtil iToggleableUtil = object;
                object = iClickable;
                iClickable = iToggleableUtil;
                IFeature iFeature3 = iFeature;
                iFeature2 = iFeature3;
                super((PanelBase<?>)object, iPanelItemUtil);
                ((IToggleableUtil)iClickable).iFeature = iFeature3;
                if (n != 0) break block2;
                if (!(iFeature2 instanceof IFeatureConfigurable)) break block3;
                iFeature2 = iFeature;
            }
            object = (IFeatureConfigurable)iFeature2;
            ((IToggleableUtil)iClickable).setList(object.getSettings());
        }
    }

    @Override
    public boolean isVisible() {
        boolean bl;
        block4: {
            block5: {
                boolean bl2;
                block2: {
                    block3: {
                        long l = longValue ^ 0x5EEEC8B09115L;
                        int n = BindSetting.getInt_84();
                        IToggleableUtil iToggleableUtil = iFeature;
                        IFeature iFeature = iToggleableUtil.iFeature;
                        bl2 = iFeature instanceof IHideable;
                        if (n == 0) break block2;
                        if (!bl2) break block3;
                        bl = ((IHideable)((Object)iFeature)).isHidden();
                        if (n == 0) break block4;
                        if (bl) break block5;
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public IToggleableUtil(PanelBase<?> panelBase, IFeature object) {
        IToggleableUtil iToggleableUtil = object2;
        Object object2 = object;
        object = iToggleableUtil;
        ((IToggleableUtil)object)(panelBase, null, (IFeature)object2);
    }

    public IFeature getIFeature() {
        long l = longValue ^ 0x2DD4A92792B6L;
        return this.iFeature;
    }

    @Override
    public String getString_0() {
        long l = longValue ^ 0x5049DDA3D0C0L;
        return this.iFeature.getDisplayName();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void setList(List<Setting<?>> var1_1) {
        var2_2 = IToggleableUtil.longValue ^ 99056420889668L;
        var6_3 = this;
        var5_4 = var6_3.getPanel();
        var4_5 = BindSetting.getInt_84();
        var1_1 = var1_1.iterator();
        while (var1_1.hasNext()) {
            block33: {
                block32: {
                    block31: {
                        block30: {
                            block25: {
                                block28: {
                                    block29: {
                                        block26: {
                                            block27: {
                                                block23: {
                                                    block24: {
                                                        this = (Setting)var1_1.next();
                                                        v0 = this instanceof BooleanSetting;
                                                        if (var4_5 == 0) break block23;
                                                        if (!v0) break block24;
                                                        var7_6 /* !! */  = (BooleanSetting)this;
                                                        v1 = this;
                                                        var6_3.addSubItem(new BooleanSettingUtil(var5_4, (IPanelItemUtil)var6_3, var7_6 /* !! */ ));
                                                        break block25;
                                                    }
                                                    v0 = this instanceof NumberSetting;
                                                }
                                                if (var4_5 == 0) break block26;
                                                if (!v0) break block27;
                                                var8_7 /* !! */  = (NumberSetting)this;
                                                v1 = this;
                                                var6_3.addSubItem(new NumberSettingUtil(var5_4, (IPanelItemUtil)var6_3, var8_7 /* !! */ ));
                                                break block25;
                                            }
                                            v0 = this instanceof EnumSetting;
                                        }
                                        if (var4_5 == 0) break block28;
                                        v1 = this;
                                        if (!v0) break block29;
                                        var9_8 /* !! */  = (EnumSetting)v1;
                                        v1 = this;
                                        var6_3.addSubItem(new StringSettingUtil2(var5_4, (IPanelItemUtil)var6_3, var9_8 /* !! */ ));
                                        if (var4_5 != 0) break block25;
                                    }
                                    v0 = v1 instanceof StringSetting;
                                }
                                if (!v0) ** GOTO lbl55
                                v1 = (StringSetting)this;
                                if (var4_5 == 0) break block25;
                                v2 = var6_3;
                                if (!v1.getOptions().isEmpty()) {
                                    v3 = var6_3;
                                    v2.addSubItem(new StringSettingUtil2(var5_4, (IPanelItemUtil)var6_3, var10_9 /* !! */ ));
                                    v1 = this;
                                } else {
                                    v2.addSubItem(new StringSettingUtil(var5_4, (IPanelItemUtil)var6_3, var10_9 /* !! */ ));
lbl55:
                                    // 2 sources

                                    v1 = this;
                                }
                            }
                            v4 = v1 instanceof OptionSetting;
                            v5 = this;
                            if (var4_5 != 0) {
                                if (v4) {
                                    var7_6 /* !! */  = (OptionSetting)v5;
                                    var6_3.addSubItem(new StringSettingUtil2(var5_4, (IPanelItemUtil)var6_3, (OptionSetting)var7_6 /* !! */ ));
                                    continue;
                                }
                                v4 = v5 instanceof ColorSetting;
                                v5 = this;
                            }
                            if (var4_5 == 0) break block30;
                            if (v4) {
                                var8_7 /* !! */  = (ColorSetting)v5;
                                var6_3.addSubItem(new ColorSettingUtil2(var5_4, (IPanelItemUtil)var6_3, (ColorSetting)var8_7 /* !! */ ));
                                continue;
                            }
                            v6 = v5 instanceof org.rusherhack.client.api.setting.BindSetting;
                            if (var4_5 == 0) break block31;
                            v4 = v6;
                            v5 = this;
                        }
                        if (v4) {
                            var9_8 /* !! */  = (org.rusherhack.client.api.setting.BindSetting)v5;
                            var6_3.addSubItem(new BindSettingUtil(var5_4, (IPanelItemUtil)var6_3, (org.rusherhack.client.api.setting.BindSetting)var9_8 /* !! */ ));
                            continue;
                        }
                        v6 = v5 instanceof ListSetting;
                    }
                    if (var4_5 == 0) break block32;
                    if (v6) {
                        v7 = (ListSetting)this;
                        if (var4_5 != 0) {
                            if (v7.getPossibleElements() != null) {
                                var6_3.addSubItem(new ListSettingUtil3<T>(var5_4, (IPanelItemUtil)var6_3, var10_9 /* !! */ ));
                                if (var4_5 != 0) continue;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 4 sources

                    {
                        v7 = this;
                    }
                    if (var4_5 == 0) break block33;
                    v6 = v7 instanceof NullSetting;
                }
                if (!v6) continue;
                v7 = this;
            }
            this = (NullSetting)v7;
            var6_3.addSubItem(new CipherUtil34<Object>(var5_4, (IPanelItemUtil)var6_3, this));
            if (var4_5 != 0) continue;
        }
    }

    public static void setInt_34(int n) {
        intValue = n;
    }

    public static int getInt_92() {
        return intValue;
    }

    public static int getInt_93() {
        int n = 97;
        return 0;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(3713968355883768702L, 725590100513427263L, MethodHandles.lookup().lookupClass()).calcLong_10(55285015780994L);
        long l = longValue ^ 0x6CE1AB0D8270L;
        listOfObject = new Object[46];
        listOfString = new String[46];
        IToggleableUtil.doVoid_1027();
    }

    private static IdentifierException calcclass_151_489(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1280(long l, long l2) {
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
            case 1 -> 57;
            case 2 -> 23;
            case 3 -> 49;
            case 4 -> 47;
            case 5 -> 60;
            case 6 -> 48;
            case 7 -> 19;
            case 8 -> 15;
            case 9 -> 41;
            case 10 -> 34;
            case 11 -> 45;
            case 12 -> 52;
            case 13 -> 2;
            case 14 -> 22;
            case 15 -> 11;
            case 16 -> 3;
            case 17 -> 24;
            case 18 -> 4;
            case 19 -> 50;
            case 20 -> 59;
            case 21 -> 5;
            case 22 -> 42;
            case 23 -> 56;
            case 24 -> 39;
            case 25 -> 28;
            case 26 -> 12;
            case 27 -> 30;
            case 28 -> 35;
            case 29 -> 18;
            case 30 -> 44;
            case 31 -> 33;
            case 32 -> 51;
            case 33 -> 61;
            case 34 -> 1;
            case 35 -> 10;
            case 36 -> 9;
            case 37 -> 7;
            case 38 -> 62;
            case 39 -> 43;
            case 40 -> 55;
            case 41 -> 14;
            case 42 -> 53;
            case 43 -> 40;
            case 44 -> 0;
            case 45 -> 54;
            case 46 -> 16;
            case 47 -> 29;
            case 48 -> 26;
            case 49 -> 36;
            case 50 -> 21;
            case 51 -> 25;
            case 52 -> 37;
            case 53 -> 27;
            case 54 -> 20;
            case 55 -> 38;
            case 56 -> 13;
            case 57 -> 31;
            case 58 -> 63;
            case 59 -> 46;
            case 60 -> 58;
            case 61 -> 32;
            case 62 -> 8;
            default -> 6;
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
        IToggleableUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1027() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "n\nAcQqr\u0010C?Keb\u0013\b.Omd\u0016RcJiq\u0014\b\u0558";
        objectArray[1] = "\u0014`{gkf\u0014`l;gi\u000e+l%g|\tZ>|7";
        objectArray[2] = ";l\"k/M'v 75Y7uk&2J10,+)]&x$&8KzW\r,9]5|) ";
        objectArray[3] = Boolean.TYPE;
        IToggleableUtil.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = "m\u000fh\u0010\u00151q\u0015jL\u000f%a\u0016!]\u000b-g\u0013{\u0010\u000e)r\u0011!\u042f";
        objectArray[5] = Integer.TYPE;
        IToggleableUtil.listOfString[5] = "java/lang/Integer";
        objectArray[6] = "G/K\u001e\u000bf[5IB\u0011rK6\u0002S\u0016aMsJU\u0018g]/I\u001e0UM<XE\u000bv";
        objectArray[7] = "GVH\u007f S[LJ#:GKO\u00012=TM\nF?&CZBN27U\u0006m{>5ADAN3>C";
        objectArray[8] = "\r{sRF<\u0013si\u001d$ \u0014n";
        objectArray[9] = Void.TYPE;
        IToggleableUtil.listOfString[9] = "java/lang/Void";
        objectArray[10] = "vz8B.\u001cj`:\u001e4\bzcq\u000f3\u001b|&9\t=\u001dlz:B\u0015/|i+\u0019.\fZg1\n5\u000elz>\u000e0\f";
        objectArray[11] = "4iPh}((sR4g<8p\u0019%c4>uChf0+w\u0019\u011b";
        objectArray[12] = Double.TYPE;
        IToggleableUtil.listOfString[12] = "java/lang/Double";
        objectArray[13] = "F= \u0017zSZ'\"K`GJ$iZdOL!3\u0017iV@a2P&VH!\"U&vH!\"UARL\"\u0005X{C";
        objectArray[14] = "bBn 9;~Xl|#/n['m''h^} *>d\u001e|ge>l^lbe\u0007]Qgk'\u0007yUd";
        objectArray[15] = "\u001aBy\\D\u0005\u0006X{\u0000^\u0011\u0016[0\u0011Z\u0019\u0010^j\\W\u0000\u001c\u001ek\u001b\u0018\u0000\u0014^{\u001e\u0018 \u0014^{\u001et\u0011\u0006U";
        objectArray[16] = "y\u00077[\u000f\u0007g\u000f-\u0014h\u0006v\u0014 NN\u0000";
        objectArray[17] = "g@\u000f\b8ylO\u001eGYwgD\u001a\u001d";
        objectArray[18] = "2Rj!~!,Zpn\u001c=6Xy$\u00185+[O%$";
        objectArray[19] = "=:\u0010|s^! \u0012 iJ1#Y1nY7f\u00047u_;&\u0010|MB!<$7u_;&\u0010";
        objectArray[20] = "Xd2xi\u001eFl(7\u0004\u0004^i!z3\u0002]k";
        objectArray[21] = "r|Zy\u0007?nfX%\u001d+~e\u00134\u001a8x N2\u0001>t`Zy&>ogS0&/izT9\u0012";
        objectArray[22] = "K8<_[\u0005W\">\u0003A\u0011G!u\u0012F\u0002Ad2\u001f]\u0015V,:\u0012L\u0003\n\u0003\u0015\u0010D\u0015@";
        objectArray[23] = "_rl$CvT}}k>nGzt\"";
        objectArray[24] = ".BYHX\u007f N\u0005uX\u001e}AR\u0004Bs\"AS\u00112'z\u0013O\u0005_xz\u0012Zu";
        objectArray[25] = "\u007f~\u0006:]\u001cqrZ\u0007\u03b9}.=\u0019j\rFv-\u001fi7Cs=\u0010uEC,1Q\u0007";
        objectArray[26] = "xl\u001bz&uy-\u001c=\u001aw%8<8p_59\u0002Es.s$\u001f p}\")g{|`8&\u0015{#lyT";
        objectArray[27] = "\u0010TPAZr\u0011\u0015W\u0006fvL\u0010t\u0017\u0000tElE\u0013\rt\u0010\u0016CA\ft!";
        objectArray[28] = "WoZ\u0017\u0019QCr[\u0017dOT~.H\u001fX]k\u0013o\rET\u0002\fX\u0003\u001c[z\u0002PY_9";
        objectArray[29] = "Y}g@T#\u001e6u\u0002*?\u001bLo\u0013F3\u0006\f4DK7\u0004`s\u0015\u001bb`";
        objectArray[30] = "\u001a<-\u00123AOv|\u0006U\u030e*=;\u000b+M\u0011m*\t6q\u001av)\u001ciJJg+\u0001UK\u0011l)\u00069\f@<|b";
        objectArray[31] = "=p>A\u0015yeko\u0002i\u024a\u00075\u007f\u0004\u0004x<mo\u0002\u0007B";
        objectArray[32] = "!cU*KD|m\u001f+3\\z|\u0001.^ #u\u0010;AR#*\u001cz3";
        objectArray[33] = "W\"(2r{L`$\u007f\u0019pP+)Bsd\u0000%(3ksM0U";
        objectArray[34] = "fwk4^]h{7\t\u0477<1-3gZMaw3j4\u0002j4}{F\u000258<\t";
        objectArray[35] = "UR\u001a\u001aQC\u0005\b\u001a\u0017?S\u0014X_\u001dCU\u00125O\rBB\u0003XTON\u000fh";
        objectArray[36] = "m_x\u00019\u000bnZ5P_\\?OQ\u0007#O3Ue\u0011_\u000e5\fd\u0004.^o\fij";
        objectArray[37] = "\u0014\u0006S%oy\u000fD_h\u0004t\u0017\u0004h8th~E\u00154mp\u0012\u0002Dd8\u0014";
        objectArray[38] = "I\u00183|mP\u0011\u0003b?\u0011\u02d1s]r9|QH\u0005b?\u007fk";
        objectArray[39] = "\u0017dn|xJJj$}\u0000OPH2soJFxU&;OBp9aj\u001f\u0017\u0014";
        objectArray[40] = "Nt?\"w\u0005@xc\u001f\u013ad\u001f7 r'_G'&q\u001d";
        objectArray[41] = "bB\u00034,K2[K*I[rp\u001f65K\t\u0007A/ ^e@\u0010\u007fu:";
        objectArray[42] = "9\u00057\u0004gz5\u0011pF]{8\u0017U\\&o4\u0001iV\u0010p8\u000e`]!oU\u00061\u0003=p5[mD;\u0014";
        objectArray[43] = "--,b ,#!p_\u048fM{ $52<-u{0";
        objectArray[44] = "\u0015u\u0018\u0016w\\Fa]\u0001\n\u0002\u0015lg\u0010v\f\u001fv[ha\u0012\u0001jE\u00191\u000bIt ";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "V\u001dE&vJX\u0011\u0019\u001bM+\u0000\u0010MqdZVE\u0012t\u001c";
    }

    private static Class calcClass_919(long l, long l2) {
        Class<?> clazz = null;
        int n = IToggleableUtil.calcInt_1280(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IToggleableUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2757(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2758(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2759(long l, long l2) {
        int n = IToggleableUtil.calcInt_1280(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IToggleableUtil.calcClass_919(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IToggleableUtil.calcClass_919(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IToggleableUtil.calcField_2757(clazz3, string2, clazz2)) != null) {
                    IToggleableUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IToggleableUtil.calcField_2758(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IToggleableUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IToggleableUtil.calcClass_919(1216359543941328L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2757(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2758(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2759(long l, long l2) {
        int n = IToggleableUtil.calcInt_1280(l, l2);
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
                clazz3 = IToggleableUtil.calcClass_919(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IToggleableUtil.calcClass_919(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IToggleableUtil.calcMethod_2757(clazz, string, clazz2, n2, classArray2)) != null) {
                        IToggleableUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IToggleableUtil.calcClass_919(1216359543941328L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IToggleableUtil.calcMethod_2758(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IToggleableUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IToggleableUtil.calcClass_919(1216359543941328L, 0L);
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

    private static MethodHandle calcMethodHandle_919(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == 'e' || c == '\u00de' || c == 'f') {
                field = IToggleableUtil.calcField_2759(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00de' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IToggleableUtil.calcMethod_2759(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1284(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IToggleableUtil.calcMethodHandle_919(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1467(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IToggleableUtil.class, "calcObject_1284", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

