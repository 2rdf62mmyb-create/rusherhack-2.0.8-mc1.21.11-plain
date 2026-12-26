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
import java.util.List;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.ListArgParser6;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ObjectArgParser6
implements IArg<IFeature> {
    private static final long longValue = VectorUtil.calcUtil3_2(7048058272892309954L, -947791743923955215L, MethodHandles.lookup().lookupClass()).calcLong_10(27845748693704L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Unable to fully structure code
     */
    @Override
    public List<String> getSuggestions(CommandProcessingSink var1_4, CommandData$ArgumentData var2_5, String var3_6) {
        var4_7 = ObjectArgParser6.longValue ^ 6070278541715L;
        var9_8 = this;
        var1_4 = new ArrayList<E>();
        var6_9 = ListArgParser6.isEnabled_1988();
        var2_5 = RusherHackAPI.getModuleManager().getFeatures().iterator();
        block0: while (true) {
            v0 = var2_5.hasNext();
            block1: while (v0) {
                var7_10 = ((IModule)var2_5.next()).getAliases();
                var8_11 = var7_10.length;
                v1 = 3 >> 2;
                v2 = v1;
                v3 = v1;
                if (!var6_9) {
                    var0_1 = v2;
                    while (true) {
                        if (v3 >= var8_11) continue block0;
                        var10_12 = var7_10[var0_1];
                        v0 = var10_12.toLowerCase().contains(var3_6.toLowerCase());
                        if (var6_9) continue block1;
                        if (var6_9) continue;
                        if (v0) {
                            var1_4.add(var10_12);
                            if (var6_9) ** break;
                            continue block0;
                        }
                        v3 = ++var0_1;
                    }
                }
                ** GOTO lbl73
            }
            break;
        }
        var2_5 = RusherHackAPI.getHudManager().getFeatures().iterator();
        block3: while (true) {
            v4 = var2_5.hasNext();
            block4: while (v4) {
                var7_10 = ((IHudElement)var2_5.next()).getAliases();
                var8_11 = var7_10.length;
                v5 = 3 >> 2;
                v2 = v5;
                v3 = v5;
                if (!var6_9) {
                    var0_2 = v2;
                    while (true) {
                        if (v3 >= var8_11) continue block3;
                        var10_12 = var7_10[var0_2];
                        v4 = var10_12.toLowerCase().contains(var3_6.toLowerCase());
                        if (var6_9) continue block4;
                        if (var6_9) continue;
                        if (v4) {
                            var1_4.add(var10_12);
                            if (var6_9) ** break;
                            continue block3;
                        }
                        v6 = ++var0_2;
                    }
                }
                ** GOTO lbl73
            }
            break;
        }
        var2_5 = RusherHackAPI.getWindowManager().getFeatures().iterator();
        block6: while (true) {
            v7 = var2_5.hasNext();
            block7: while (v7) {
                var7_10 = ((IFeature)var2_5.next()).getAliases();
                var8_11 = var7_10.length;
                v8 = 3 & 4;
                v2 = v8;
                v3 = v8;
lbl73:
                // 3 sources

                var0_3 = v2;
                while (true) {
                    if (v3 >= var8_11) continue block6;
                    var10_12 = var7_10[var0_3];
                    v7 = var10_12.toLowerCase().contains(var3_6.toLowerCase());
                    if (var6_9) continue block7;
                    if (var6_9) continue;
                    if (v7) {
                        var1_4.add(var10_12);
                        if (var6_9) ** break;
                        continue block6;
                    }
                    v3 = ++var0_3;
                }
            }
            break;
        }
        if (Setting.isEnabled_2549()) {
            ListArgParser6.setBool_36(var6_9 == false);
        }
        return var1_4;
    }

    public IFeature calcIFeature_1(CommandProcessingSink object, String string) {
        block10: {
            Optional<IModule> optional;
            block9: {
                boolean bl;
                block8: {
                    long l = longValue ^ 0x1A544D13072DL;
                    boolean bl2 = ListArgParser6.isEnabled_1988();
                    ObjectArgParser6 objectArgParser6 = optional2;
                    Optional<IModule> optional2 = object;
                    object = objectArgParser6;
                    optional2 = RusherHackAPI.getModuleManager().getFeature(string);
                    bl = optional2.isPresent();
                    if (!bl2) {
                        if (bl) {
                            return optional2.get();
                        }
                        optional2 = RusherHackAPI.getHudManager().getFeature(string);
                        bl = optional2.isPresent();
                    }
                    if (!bl2) {
                        if (bl) {
                            return optional2.get();
                        }
                        optional2 = RusherHackAPI.getWindowManager().getFeature(string);
                        bl = optional2.isPresent();
                    }
                    if (bl2) break block8;
                    if (bl) {
                        return optional2.get();
                    }
                    optional = optional2 = RusherHackAPI.getCommandManager().getFeature(string);
                    if (bl2) break block9;
                    bl = optional.isPresent();
                }
                if (!bl) break block10;
                optional = optional2.get();
            }
            return (IFeature)((Object)optional);
        }
        Object[] objectArray = new Object[3 >> 1];
        objectArray[3 ^ 3] = string;
        throw new ArgumentException(String.format(BindManagerBase.calcString_1178(ObjectArgParser6.string), objectArray));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[46];
        listOfString = new String[46];
        ObjectArgParser6.doVoid_788();
        long l = longValue ^ 0xA3DF8C049F1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\"S\u0090O\u0012e\u009f\u00fa\u00abM\u00f0\u00abb\u00e3 )\u0013\u00c7<\u00ab,\u009a1R".getBytes("ISO-8859-1"));
                string = ObjectArgParser6.calcString_742(byArray3).intern();
                ObjectArgParser6.listOfString[1] = "java/lang/Boolean";
                ObjectArgParser6.listOfString[17] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_372(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_742(byte[] byArray) {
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

    private static int calcInt_957(long l, long l2) {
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
            case 1 -> 37;
            case 2 -> 14;
            case 3 -> 21;
            case 4 -> 8;
            case 5 -> 30;
            case 6 -> 59;
            case 7 -> 11;
            case 8 -> 1;
            case 9 -> 57;
            case 10 -> 7;
            case 11 -> 23;
            case 12 -> 56;
            case 13 -> 26;
            case 14 -> 18;
            case 15 -> 22;
            case 16 -> 9;
            case 17 -> 20;
            case 18 -> 48;
            case 19 -> 3;
            case 20 -> 53;
            case 21 -> 28;
            case 22 -> 15;
            case 23 -> 25;
            case 24 -> 51;
            case 25 -> 62;
            case 26 -> 19;
            case 27 -> 63;
            case 28 -> 41;
            case 29 -> 33;
            case 30 -> 55;
            case 31 -> 4;
            case 32 -> 45;
            case 33 -> 36;
            case 34 -> 38;
            case 35 -> 42;
            case 36 -> 31;
            case 37 -> 43;
            case 38 -> 61;
            case 39 -> 32;
            case 40 -> 12;
            case 41 -> 44;
            case 42 -> 60;
            case 43 -> 29;
            case 44 -> 58;
            case 45 -> 47;
            case 46 -> 40;
            case 47 -> 27;
            case 48 -> 46;
            case 49 -> 50;
            case 50 -> 39;
            case 51 -> 5;
            case 52 -> 49;
            case 53 -> 13;
            case 54 -> 0;
            case 55 -> 35;
            case 56 -> 17;
            case 57 -> 52;
            case 58 -> 2;
            case 59 -> 16;
            case 60 -> 24;
            case 61 -> 54;
            case 62 -> 6;
            default -> 34;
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
        ObjectArgParser6.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_788() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0004U5JS0\u0018O7\u0016I$\bL|\u0007N7\u000e\t!\u0001U1\u0002I5Jr \u001fS;\nF";
        objectArray[1] = Boolean.TYPE;
        ObjectArgParser6.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "=mxk!A#eb$C]$x";
        objectArray[3] = "-cJca:&l[,\u00004-g_v";
        objectArray[4] = "bG\u0000l\u001c\\~]\u00020\u0006Hn^I!\u0002@h[\u0013l\u000fYd\u001b57\u001dAhG/#\rBLe.";
        objectArray[5] = "`\u001c/AH\b|\u0006-\u001dR\u001cl\u0005f\fV\u0014j\u0000<A[\rf@;\u0016I\tj\u0003f&r\bk#)\u0001[\u001aj\u001c";
        objectArray[6] = "=\u0006a'^S#\u000e{h9R2\u0015v2\u001fT";
        objectArray[7] = "RjFd tYeW+]lJb^b";
        objectArray[8] = "^\u001b\u001ftY3U\u0014\u000e;>+Q\b\bw\u001b:";
        objectArray[9] = "p@1\r\u0017RlZ3Q\rF|Yx@\nUz\u001c0F\u0004Sj@3\r,azS\"V\u0017BRS8B\u0002Bm";
        objectArray[10] = "/\u000f\f~\f03\u0015\u000e\"\u0016$#\u0016E3\u00117%S\u0002>\n 2\u001b\n3\u001b6n4%1\u0013 $";
        objectArray[11] = "\u0011{xWacd[sXp,\u0019C`_yeq";
        objectArray[12] = "-^J(\u0005T1DHt\u001f@!G\u0003e\u001bH'BY(\u001eL2@\u0003\u03bf";
        objectArray[13] = "(F{Pek(Fl\fid2\rl\u0012iq5|>K9";
        objectArray[14] = "(\"+\u0001}7#-:N\u00103#1\u000e\u0005\".'->\u0005";
        objectArray[15] = "[R\u0015\u001csxGH\u0017@ilWK\\QmdQN\u0006\u001c`}]\u000e\u0001KryQM\\{VdZD\u001dELlZA\u0015Ws";
        objectArray[16] = "+-*/*]77(s0I'4cb4A!19/1E43c\u04a5";
        objectArray[17] = Void.TYPE;
        ObjectArgParser6.listOfString[17] = "java/lang/Void";
        objectArray[18] = ",\u0013\u0012\u0002\n\b0\t\u0010^\u0010\u001c \n[O\u0017\u000f&O\u0016C\u0015\u0010\"\u000f\u0011\u0002\b\u000f,\u0002\u0010_\u000b\u0014-\u0006[o\u0017\u0010.\u0000\u001bH(\u000f,\u0002\u0010_\u000b\u0014-\u0006&E\u0016\u0016";
        objectArray[19] = "B\u0002G\fgc^\u0018EP}wN\u001b\u000eAzdH^FGtbX\u0002E\f\\PH\u0011TWgs";
        objectArray[20] = "~\u001e^HWn`\u0016D\u00076k`\u0016GG\u0018w";
        objectArray[21] = "k\u0003I)(cw\u0019Ku2wg\u001a\u0000d5da_Mh7{e\u001fJ)\u0013Uk\u001cCf4rI\u0010@f=sv";
        objectArray[22] = "\fxr-:\u001c\u0010bpq \b\u0000a;`'\u001b\u0006$wj&\rMH|m,$\u0002dtd-\u001b!kff";
        objectArray[23] = "(9'4/\u0002]\u0019,;>M<\u0017'0:\u0017H";
        objectArray[24] = "MOc*p|\u000f\\4J\u054d\u0004M\u0005rq7=\nLc*L";
        objectArray[25] = "VHhb\u0010eZC-n-\u0214fR/0A!\u0004HnbF\u001fZG+tP\"\u000b^o}-sY\u00009fMx\\In\f";
        objectArray[26] = ".eVIDf/o\u001e\u0019/i})jDFzm/I)\u0013xm-Y\u0014Ba)$$D\u0010bun\u0015JB{,U";
        objectArray[27] = "$M\r\u0004>'s\\M\u001c\u0002?q[|]c: \u000e\u000e\u001d97|7EW~mf\u000e\u0002\u001eo6\u001d";
        objectArray[28] = "\u0013,F\u0014D!\u0014>V[\"%E:l\u001bN\u000fA E\tO0(}R\u0001\\(A'@\u001c\\J";
        objectArray[29] = "ns_-U;l-\u000fvn:?aHHT=>,\r:\u0014g3p4";
        objectArray[30] = "mmh^m[j\u007fx\u0011\u000b_;{IKnU?anibV?hoV\u000b]*jmIiYl83,";
        objectArray[31] = "ukP/E>$r\u0014&8\u007f.QJ(Uy\u0002|V:8?7hU*\u0005n.,\\W";
        objectArray[32] = "7.\u000e\rt({h\t^\u0018uuz\u0011^dss\u0017WUsq2pU\u000b#*\t";
        objectArray[33] = "\r\u0018;D6v\u0003J\"\u001d\r&\u001b\u007f%Lv*\u0006[_\u0018=;[\\f_t*\u0000'";
        objectArray[34] = "\\\u0015g/G2[\u0007w`!6\n\u0003H:M$\u0003\u0012H4G0\b\u0012w]\u001fi\u0015\u001ff=\u001ec]O\r";
        objectArray[35] = "WKea0'W@\" N4\u0005^Q</2\u0013OcXq)\u0019^q>) YL\u0018";
        objectArray[36] = ")\u001e\u0012\u0006?=y\u0011I\u001fQ-GLT\u0005)|z\u001dMA \u0001{\u000eW\u0000,<*\u0017\u0013\tQ";
        objectArray[37] = "?\u0017@PA\u000e1EY\tzP?T$\u000f\u001bSo\u0011VOA^3(";
        objectArray[38] = "\u0006}PUlh\nv\u0015YQ{6=W\u000b<oTk\u001e\u0000?\u0012\u00075^V,pQ|UUQ";
        objectArray[39] = "/GfT0S~^\"]M\u0005t_gE,\bh9*Rr\tm\u0001p\u0010+_\u0013\u0000+Pv\u0015*GbA-n";
        objectArray[40] = "B3\u001f}.\n@mO&\u0015\r\u0017*2ue\u0011~hDd.\u0016G/\ruum";
        objectArray[41] = "U4\u0013= 8R&\u0003rF<\u0003\"&. ?\t!<& :\u00013\u0003O/)\u0001/\u000b/!5\u0004/y";
        objectArray[42] = "oL/LgO>UkE\u001a\u001c4H7]froL/LgO>UkE\u001a\u001d:\u0002iY}LbRj4&\f.J/\tw\u0015jCR";
        objectArray[43] = "\u0017Y\t|\u0013WALF8}\u0110}\t\bxFODNAi\u001d4";
        objectArray[44] = "o\u007frf&i9j=\"H\u051d\u0005/sbsq<h:s(\nok%zqiyv9dH";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "1\u000b\u0000\u00183 0\u0001HHX/bG<\u00151<rA\u001f\u0003X~6^H\u0014d2pY\u001bx";
    }

    private static Class calcClass_699(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectArgParser6.calcInt_957(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectArgParser6.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2097(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2098(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2099(long l, long l2) {
        int n = ObjectArgParser6.calcInt_957(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectArgParser6.calcClass_699(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectArgParser6.calcClass_699(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectArgParser6.calcField_2097(clazz3, string2, clazz2)) != null) {
                    ObjectArgParser6.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectArgParser6.calcField_2098(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectArgParser6.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectArgParser6.calcClass_699(254929630232970L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2097(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2098(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2099(long l, long l2) {
        int n = ObjectArgParser6.calcInt_957(l, l2);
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
                clazz3 = ObjectArgParser6.calcClass_699(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectArgParser6.calcClass_699(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectArgParser6.calcMethod_2097(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectArgParser6.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectArgParser6.calcClass_699(254929630232970L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectArgParser6.calcMethod_2098(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectArgParser6.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectArgParser6.calcClass_699(254929630232970L, 0L);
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

    private static MethodHandle calcMethodHandle_699(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c7' || c == 'S' || c == '\u00c4' || c == 'a') {
                field = ObjectArgParser6.calcField_2099(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c7' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'S' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectArgParser6.calcMethod_2099(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_959(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectArgParser6.calcMethodHandle_699(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1087(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectArgParser6.class, "calcObject_959", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

