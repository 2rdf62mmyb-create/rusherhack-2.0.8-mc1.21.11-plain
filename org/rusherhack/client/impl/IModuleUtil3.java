/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ConfigsWindow;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public final class IModuleUtil3
extends PopupWindow {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private /* synthetic */ void lambda$new$0(TextFieldComponent object, CheckBoxComponent checkBoxComponent) {
        block8: {
            IModuleUtil3 iModuleUtil3;
            block9: {
                Iterator<IModule> iterator;
                long l = longValue ^ 0x695B27687799L;
                iModuleUtil3 = iterator;
                long cfr_ignored_0 = 0x61EC8324F808A04L ^ l;
                object = ((TextFieldComponent)object).getValue().replace(".json", "");
                boolean bl = ResizeableWindowUtil2.isEnabled_1680();
                for (File object2 : JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getList()) {
                    long cfr_ignored_1 = 0x525695AE2229F7BDL ^ l;
                    if (!object2.getName().replace(".json", "").equalsIgnoreCase((String)object)) continue;
                    return;
                }
                JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().doString_4((String)object, (4 ^ 5) != 0);
                if (!bl) break block8;
                if (checkBoxComponent.getValue()) break block9;
                iterator = JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getList_2().iterator();
                block1: while (true) {
                    Iterator<IModule> iterator2 = iterator;
                    while (iterator2.hasNext()) {
                        IModule iModule;
                        block11: {
                            boolean bl2;
                            IModule iModule2;
                            block10: {
                                iModule2 = iterator.next();
                                bl2 = iModule2.getCategory().equals(ModuleCategory.CLIENT);
                                if (bl) {
                                    if (bl2) {
                                        iterator2 = iterator;
                                        continue;
                                    }
                                    IModule iModule3 = iModule2;
                                    iModule3.reset();
                                    bl2 = iModule3.getCategory().equals(ModuleCategory.CLIENT);
                                }
                                if (!bl) break block10;
                                if (bl2) continue block1;
                                iModule = iModule2;
                                if (!bl) break block11;
                                bl2 = iModule instanceof ToggleableModule;
                            }
                            if (!bl2) continue block1;
                            iModule = iModule2;
                        }
                        ((ToggleableModule)iModule).setToggled(3 >> 2);
                        if (!bl) break block1;
                        continue block1;
                    }
                    break;
                }
            }
            iModuleUtil3.onClose();
        }
    }

    public IModuleUtil3(ConfigsWindow window) {
        WindowContent windowContent;
        IScrollable iScrollable;
        long l;
        block3: {
            WindowView windowView;
            block2: {
                l = longValue ^ 0xBCAF9CEF4E3L;
                boolean bl = ResizeableWindowUtil2.isEnabled_1681();
                IModuleUtil3 iModuleUtil3 = iScrollable;
                iScrollable = window;
                Window window2 = window = iModuleUtil3;
                long cfr_ignored_0 = 0x514513D3448F00FFL ^ l;
                super("Create Profile", (Window)iScrollable, 130.0, 80.0);
                windowView = windowContent = ((PopupWindow)window2).rootView;
                if (bl) break block2;
                if (!(windowView instanceof SimpleView)) break block3;
                windowView = windowContent;
            }
            iScrollable = (SimpleView)windowView;
            ((SimpleView)iScrollable).setContentPadding(10.0);
        }
        iScrollable = new ComboContent(window);
        windowContent = new TextFieldComponent(window, 100.0);
        IScrollable iScrollable2 = iScrollable;
        IScrollable iScrollable3 = iScrollable;
        long cfr_ignored_1 = 0x523E22F1A8044E8L ^ l;
        ((ComboContent)iScrollable2).addContent(new TextComponent(window, "Name: "));
        ((ComboContent)iScrollable2).addContent(windowContent);
        ((PopupWindow)window).addContent((WindowContent)iScrollable);
        Window window3 = window;
        long cfr_ignored_2 = 0x4297112FB584342BL ^ l;
        iScrollable = new CheckBoxComponent(window3, "Copy Current", 3 >> 1);
        ((PopupWindow)window3).addContent((WindowContent)iScrollable);
        long cfr_ignored_3 = 0x798A6FE7C34885FBL ^ l;
        Window window4 = window;
        iScrollable = new ButtonComponent(window4, "Create", () -> ((IModuleUtil3)window4).lambda$new$0((TextFieldComponent)windowContent, (CheckBoxComponent)iScrollable));
        ((PopupWindow)window).addContent((WindowContent)iScrollable);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                IModuleUtil3.longValue = VectorUtil.calcUtil3_2(-7628065465694439192L, -1324462246289937194L, MethodHandles.lookup().lookupClass()).calcLong_10(131997624434464L);
                IModuleUtil3.listOfObject = new Object[54];
                IModuleUtil3.listOfString_2 = new String[54];
                IModuleUtil3.doVoid_933();
                IModuleUtil3.map = new HashMap<K, V>(13);
                var0 = IModuleUtil3.longValue ^ 54327019746353L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[6];
                var7_4 = 0;
                var6_5 = "\u00dfm\u001f\u000f]\u00dd\u001f\u00d3<|\u00a8\u00f9,\u00a4F`\u0018`U\u00a0^w\u00ca\u00aa\u00ef\u0006pf\u0088\u0016\u00dd\u00e8Pp\u0012\u0089\u00cb\u009f\u007f\u00d7$\u0010\u001e3\\\u0011{\u0007\u008d\u008bR\u00da\u00ec\u00de.q\u008bE\u0010['&\u00a3\u00c7\u0017\u00fcK\u00f5PxAh\u00e2\u0015\u00b2";
                var8_6 = "\u00dfm\u001f\u000f]\u00dd\u001f\u00d3<|\u00a8\u00f9,\u00a4F`\u0018`U\u00a0^w\u00ca\u00aa\u00ef\u0006pf\u0088\u0016\u00dd\u00e8Pp\u0012\u0089\u00cb\u009f\u007f\u00d7$\u0010\u001e3\\\u0011{\u0007\u008d\u008bR\u00da\u00ec\u00de.q\u008bE\u0010['&\u00a3\u00c7\u0017\u00fcK\u00f5PxAh\u00e2\u0015\u00b2".length();
                var5_7 = 16;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = IModuleUtil3.calcString_935(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0016\u00e8\r\u00ca)u\u00e9\u0003\u00c9\u001c\u00c3\u00a2\u00ca\u00da\u00e3J7za\u00e5\u001eS\u00e3\u00d2\u0084\u00d3\"\u0088\u00d0\u00d3\u00e9\u0011\u0010F\u008aq\u0003\u009dS\u00c0\u00d6\u0088N\u008er\u0086^\u00b9\u001a";
                    var8_6 = "\u0016\u00e8\r\u00ca)u\u00e9\u0003\u00c9\u001c\u00c3\u00a2\u00ca\u00da\u00e3J7za\u00e5\u001eS\u00e3\u00d2\u0084\u00d3\"\u0088\u00d0\u00d3\u00e9\u0011\u0010F\u008aq\u0003\u009dS\u00c0\u00d6\u0088N\u008er\u0086^\u00b9\u001a".length();
                    var5_7 = 32;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = IModuleUtil3.calcString_935(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl54:
                // 1 sources

                ** continue;
            }
        }
        IModuleUtil3.listOfString = var9_3;
        IModuleUtil3.listOfString_1 = new String[6];
        IModuleUtil3.listOfString[1] = "7\u00ee:J\u00b1\u00d7@^+|\u00e5]\t\u00e3\u00c9(";
        IModuleUtil3.listOfString[2] = "\u0094\u00bd\u00d4\u00cfhvU\u00ed";
        IModuleUtil3.listOfString_2[2] = "java/lang/Void";
        IModuleUtil3.listOfString_2[6] = "java/lang/Double";
        IModuleUtil3.listOfString_2[12] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_442(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_935(byte[] byArray) {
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

    private static String calcString_936(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4D42;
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
            IModuleUtil3.listOfString_1[n2] = IModuleUtil3.calcString_935(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1164(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IModuleUtil3.calcString_936(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1326(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1155(long l, long l2) {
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
            case 0 -> 54;
            case 1 -> 61;
            case 2 -> 21;
            case 3 -> 59;
            case 4 -> 14;
            case 5 -> 18;
            case 6 -> 58;
            case 7 -> 35;
            case 8 -> 27;
            case 9 -> 11;
            case 10 -> 12;
            case 11 -> 30;
            case 12 -> 43;
            case 13 -> 19;
            case 14 -> 40;
            case 15 -> 52;
            case 16 -> 42;
            case 17 -> 47;
            case 18 -> 16;
            case 19 -> 57;
            case 20 -> 34;
            case 21 -> 2;
            case 22 -> 32;
            case 23 -> 49;
            case 24 -> 48;
            case 25 -> 62;
            case 26 -> 15;
            case 27 -> 13;
            case 28 -> 55;
            case 29 -> 53;
            case 30 -> 46;
            case 31 -> 51;
            case 32 -> 56;
            case 33 -> 5;
            case 34 -> 6;
            case 35 -> 39;
            case 36 -> 31;
            case 37 -> 29;
            case 38 -> 10;
            case 39 -> 38;
            case 40 -> 33;
            case 41 -> 41;
            case 42 -> 4;
            case 43 -> 44;
            case 44 -> 23;
            case 45 -> 22;
            case 46 -> 20;
            case 47 -> 28;
            case 48 -> 36;
            case 49 -> 9;
            case 50 -> 45;
            case 51 -> 7;
            case 52 -> 1;
            case 53 -> 8;
            case 54 -> 0;
            case 55 -> 25;
            case 56 -> 37;
            case 57 -> 26;
            case 58 -> 3;
            case 59 -> 24;
            case 60 -> 50;
            case 61 -> 60;
            case 62 -> 63;
            default -> 17;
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
        IModuleUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_933() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "0\u0014dqts,\u000ef-ng<\r-<jo:\bwqgv6Hv6(q6\bg0q(<\tm+ch+H@0kd0%l1rc1\u0012";
        objectArray[1] = "#\u0003\u001f6S\u007f?\u0019\u001djIk/\u001aV{Mc)\u001f\f6@z%_\rq\u000f}%\u001f\u001cwV$/\u001e\u0016lDd8_/qOn#\u0006;wO~)\u001f\f";
        objectArray[2] = Void.TYPE;
        IModuleUtil3.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "Z)\u0012M\u0005dF3\u0010\u0011\u001fpV0[\u0000\u001bxP5\u0001M\u0016a\\u\u0007\u0006\u0019uP)[1\u0012\u007fQ>\u0007 \u0018\u007fA>\r\u0017";
        objectArray[4] = "nu@\u000fH8ezQ@5 v}X\t";
        objectArray[5] = "\u001d\u001e?*Y*\u0001\u0004=vC>\u0011\u0007vgG6\u0017\u0002,*J/\u001bB-m\u0005(\u001b\u0002<k\\q\u0004\u0005=s\u0005\f\u001b\u0001(hN\t\u001b\t/";
        objectArray[6] = Double.TYPE;
        IModuleUtil3.listOfString_2[6] = "java/lang/Double";
        objectArray[7] = "\u0006)*k\u001d\\\u001a3(7\u0007H\n0c&\u0003@\f59k\u000eY\u0000u+ \u000e]\u001c)(k\u0018@\u0007?\"2Ay\u0006+858@\u0007?\"2";
        objectArray[8] = "\u0000|G\u0006Dn\u001cfEZ^z\fe\u000eKZr\n`T\u0006Wk\u0006 UA\u0018l\u0006`DGA5\u0019gE_\u0018L\u0006`DGAM\u0006kW";
        objectArray[9] = "&gi:(\n:}kf2\u001e*~ w6\u0016,{z:3\u00129y \u049f";
        objectArray[10] = ">>f(3w>>qt?x$uqj?m#\u0004#3o";
        objectArray[11] = "\"\u001b*J)\u0017>\u0001(\u00163\u0003.\u0002c\u00077\u000b(\u00079J2\u000f=\u0005c\u03b7";
        objectArray[12] = Boolean.TYPE;
        IModuleUtil3.listOfString_2[12] = "java/lang/Boolean";
        objectArray[13] = "H\u00028)+\u0016T\u0018:u1\u0002D\u001bqd5\nB\u001e+)8\u0013N^9b8\u0017R\u0002:):\fJ\u001d>i=MF\u00028)\t\u000fF\t:u\u000b\u0006A\u0015-b7\u0000B";
        objectArray[14] = "]\u0012T:\u001c]A\bVf\u0006IQ\u000b\u001dw\u0002AW\u000eG:\u000fX[NUq\u000f\\G\u0012V:\u0003GV\u0015_q@|]\u0007Tx\u000bIP\fVY\u0001LG\fV";
        objectArray[15] = "f&\u0014e1(z<\u00169+<j?](/4l:\u0007e\"-`z\u0006\"m*`:\u0017$4sj;\u001d?&3}z\u0010$.-f:\u0016%7s]1\u000b?\u00054l8\u0017\b,0y;\u001d.-)";
        objectArray[16] = ">%y\rzQ\"?{Q`E2<0@dM49j\riT8yxFiP$%{\reK5\"rF&i>3kOmg0#{DgV(";
        objectArray[17] = "\u0012\u001frp`\u000e\u0017PBx\"\u0002";
        objectArray[18] = "\u0017|bl\u00135\u000bf`0\t!\u001be+!\r)\u001d`ql\b-\bb+\u02c3";
        objectArray[19] = "oVDweNq^^8\u0007RvC";
        objectArray[20] = "Yfj6e\tGnpy\u0002\bVu}#$\u000e";
        objectArray[21] = "\u001c\u0016\u0010xl/\u0017\u0019\u00017\r!\u001c\u0012\u0005m";
        objectArray[22] = "J\u0005!\f/{A\n0CB\u007fA\u0016\u0004\bpbE\n4\b";
        objectArray[23] = "A\t}A\u0016\u0004]\u0013\u007f\u001d\f\u0010M\u00104\f\b\u0018K\u0015nA\u0005\u0001GUo\u0006J\u0006G\u0015~\u0000\u0013_M\u0014t\u001b\u0001\u001fZUy\u0000\t\u0001A\u0015\u007f\u0001\u0010_m\u0013\u007f\f\u000f3A\u0003Y\u0000\t\u0001A\u0015\u007f\u0001\u0010";
        objectArray[24] = "Vc\u0019pKsJy\u001b,QgZzP=Vt\\?\u0018;XrLc\u001bpp@\\p\n+Kcz~\u00108PaLc\u001f<Uc";
        objectArray[25] = "d2\u0006=H\bx(\u0004aR\u001ch+OpV\u0014n.\u0015=[\rbn\u0007v[\t~2\u0004=W\u0012o5\rv\u00144F/\u0005fV\u0018";
        objectArray[26] = "\u001ej\u001b0gW\u0002p\u0019l}C\u0012sR}yK\u0014v\b0\u044a";
        objectArray[27] = "\u001a)\u0005!f\u001d\u0011w\u00127X\u000f\u001eo>47\u001b\u0017~\u000eSh\t\t,\u0007je\u001b\u0018sbj#\u0005\ta_-;\u0015\f\u0013";
        objectArray[28] = "?B\u0006\u007f>}+F\u0019<_+;]9o;9;!\\9<t/K\u000e\u007f\"tV";
        objectArray[29] = "\"\u007f*U46)(-ele\u007fR1\u0003ydueV\\iwv}*\u001b<i\"\u0019o\u001etsa$(\u0006dv\u0013";
        objectArray[30] = "\"biFP\r\u007fhpD2O\u0018<-A\u0002\u001arnk_\u0002c#8q\u0012K\tq~o\u00122";
        objectArray[31] = "Lb\u001a\u0014Ek\u0019\u007f\u000b\u00199|Kn6\u001f\\~&)O\u0015\tjL{\t\u000b\t\u0013";
        objectArray[32] = "\u0011\u0019dg\u000fcC_zgvdS[n3\rHE@`-\u001bBC]jWM6I\u0016~=\u001fpW\u0016\u0007g\u000bs\u0015C>j\u0019bJ&";
        objectArray[33] = "JH\u0002\b6\u0015\u0011\u0011\u0001Q\u000f\u00b4!G@\u0002b\u0004\u001a\u0016Y\u00026g";
        objectArray[34] = "rD<;_lfR&46urY9R[wcWuhVidHE";
        objectArray[35] = "&\tH$\u0018xa\u0015D&h\u03bc\u0019@G>Wr MU/\b\u0017";
        objectArray[36] = "Rf>ZEh\u0000  Z<x\u0004!9\u0003Woi7:\u0011Ec\u0006)'\u0013\u0007\u0002\u0007>&\u0013]m\u0019#$Q<9V:m\u0013Vk\u0010$mj";
        objectArray[37] = "f?w}\u001b77&w)xmv*gy\u0004kpGp}\u0001ec8dk\u001bj\n";
        objectArray[38] = "_r6.|\u0018\u0000rmr@\u0016]n\f}$\u0004]\u0012bi:FU+o{+\u00190";
        objectArray[39] = "\u0002C$Wl1D\u0002(Q\u0005#<\u0001|Qo!A\u0007wPbJ\u0003\u000f6@n7\u0005\u00047M\u0005";
        objectArray[40] = "C<>\b:~W*$\u0007SaG*\u0001\f#}.a:\u001bld\u0017l(\n3\u0001";
        objectArray[41] = "1\u0004g7\u001br\"\u0011x:zT\u001f\"N\u001a&\u001f1\u0004g7\u001br\"\u0011x:";
        objectArray[42] = "6\u0012o[\"\u001as\fj@OX`\u0012@A)_`\bw~&Oa\u000fmIO\u001fbP{\\(HkR4&vX|\u0014y\u001b1@l\u0011\u000b";
        objectArray[43] = "J\u0012YS\u000bfL\u001eY\u0002yq\u0011\u0005F=\u0018f\tb\u0004^\u001fq\u0016\u0010C\f\tu";
        objectArray[44] = "\u001cq}9*pG(~`\u0013\u04b7w~?3~aL/&3*\u0002";
        objectArray[45] = "\u0000'\fu=:\u0006+\f$O>P;$\")+Q1\u0013Ev;B2\u000b91n\\fo|4&F%R;,6CW";
        objectArray[46] = ",W\u0018|Trw\u000e\u001b%m\u01feG\u000f\u001d\u007f]y-][a]\u0000wIX#\b9z[I|m9<EXnP~$U]\u001c";
        objectArray[47] = "~\u0010X|\u001cr)\u0013\u000e0-p|\u0015^p-:l\u0014\fi\u00147~\u0005S\f";
        objectArray[48] = "^n\u0014PMDG4I\u0017-\u0014Sp=EQ\u0016Qk\f]-\u0011Yh\u001dM@\u0002Lw\u0010,";
        objectArray[49] = "N \u007f[q\u0005\u0015;,X\n\u010e/*%\u0003jU]q|\u00003l";
        objectArray[50] = "\u0017\u0004: \u001f~L\u001fi#d\u03dfv\u0004b{\u0006l\u001f_y(\u0005";
        objectArray[51] = "B\u0011\u0019*F|\u0005\r\u0015(6\u0102}X\u00160\tvDU\u0004!V\u0013";
        objectArray[52] = "\u0011d1$\u0003j@km'b' >4xRrJlrfR\u000b\u001b:h+\u001baI|v+b";
        Object[] objectArray2 = objectArray;
        objectArray[53] = ";E\u001aO{4=I\u001a\u001e\t>a~\u001d\u0018r4\u0007\f\u0002\u000es+:K\u001a\u001evY";
    }

    private static Class calcClass_835(long l, long l2) {
        Class<?> clazz = null;
        int n = IModuleUtil3.calcInt_1155(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IModuleUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2505(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2506(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2507(long l, long l2) {
        int n = IModuleUtil3.calcInt_1155(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = IModuleUtil3.calcClass_835(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IModuleUtil3.calcClass_835(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IModuleUtil3.calcField_2505(clazz3, string2, clazz2)) != null) {
                    IModuleUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IModuleUtil3.calcField_2506(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IModuleUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IModuleUtil3.calcClass_835(1483423230343410L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2505(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2506(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2507(long l, long l2) {
        int n = IModuleUtil3.calcInt_1155(l, l2);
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
                clazz3 = IModuleUtil3.calcClass_835(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IModuleUtil3.calcClass_835(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IModuleUtil3.calcMethod_2505(clazz, string, clazz2, n2, classArray2)) != null) {
                        IModuleUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IModuleUtil3.calcClass_835(1483423230343410L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IModuleUtil3.calcMethod_2506(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IModuleUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IModuleUtil3.calcClass_835(1483423230343410L, 0L);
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

    private static MethodHandle calcMethodHandle_835(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ec' || c == '\u00f0' || c == '\u00e6' || c == '\u00a3') {
                field = IModuleUtil3.calcField_2507(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IModuleUtil3.calcMethod_2507(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1165(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IModuleUtil3.calcMethodHandle_835(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1327(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IModuleUtil3.class, "calcObject_1164", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IModuleUtil3.class, "calcObject_1165", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

