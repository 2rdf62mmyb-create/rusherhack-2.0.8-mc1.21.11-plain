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
import java.util.HashMap;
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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.impl.ResizeableWindowUtil;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.local.LocalAccess;

public final class NotificationUtil
extends PopupWindow {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private /* synthetic */ void lambda$new$0(boolean bl, TextFieldComponent iScrollable) {
        IScrollable iScrollable2;
        block6: {
            block8: {
                boolean bl2;
                block7: {
                    boolean bl3;
                    block4: {
                        block5: {
                            long l = longValue ^ 0x203B8245FC6DL;
                            bl3 = ResizeableWindowUtil2.isEnabled_1681();
                            NotificationUtil notificationUtil = iScrollable3;
                            IScrollable iScrollable3 = iScrollable;
                            iScrollable = notificationUtil;
                            bl2 = bl;
                            if (bl3) break block4;
                            if (!bl2) break block5;
                            bl2 = RusherHackAPI.getRelationManager().isFriend(((TextFieldComponent)iScrollable3).getValue());
                            if (bl3) break block4;
                            if (bl2) break block5;
                            JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().addFriend(((TextFieldComponent)iScrollable3).getValue());
                            iScrollable2 = iScrollable;
                            break block6;
                        }
                        bl2 = bl;
                    }
                    if (bl3) break block7;
                    if (bl2) break block8;
                    bl2 = RusherHackAPI.getRelationManager().isEnemy(((TextFieldComponent)iScrollable3).getValue());
                }
                if (!bl2) {
                    JsonConfigurationUtil.jsonConfigurationUtil.getPlayerRelationManager().addEnemy(((TextFieldComponent)iScrollable3).getValue());
                }
            }
            iScrollable2 = iScrollable;
        }
        ((PopupWindow)iScrollable2).onClose();
    }

    private static /* synthetic */ boolean lambda$new$1(TextFieldComponent windowContent, ButtonComponent windowContent2) {
        long l = longValue ^ 0x77449EB69437L;
        boolean bl = ResizeableWindowUtil2.isEnabled_1681();
        TextFieldComponent textFieldComponent = windowContent;
        windowContent = windowContent2;
        windowContent2 = textFieldComponent;
        boolean bl2 = ((TextFieldComponent)windowContent2).getValue().isEmpty();
        if (!bl) {
            if (!bl2) {
                return 3 >> 1;
            }
            bl2 = false;
        }
        return bl2;
    }

    public NotificationUtil(ResizeableWindowUtil iScrollable, boolean bl) {
        ComboContent comboContent;
        IScrollable iScrollable2;
        NotificationUtil notificationUtil;
        long l;
        block6: {
            IScrollable iScrollable3;
            block5: {
                String string;
                l = longValue ^ 0x7C89377DA63FL;
                boolean bl2 = ResizeableWindowUtil2.isEnabled_1680();
                notificationUtil = iScrollable2;
                long cfr_ignored_0 = 0x40B0E020B56AAE9FL ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                if (bl) {
                    long cfr_ignored_1 = 0x7361A290A9161F06L ^ l;
                    string = "Friend";
                } else {
                    long cfr_ignored_2 = 0x17D4FF3E39381ACFL ^ l;
                    string = "Enemy";
                }
                objectArray[3 ^ 3] = string;
                super(String.format("New %s", objectArray), (Window)iScrollable, 130.0, 50.0);
                iScrollable2 = notificationUtil.rootView;
                iScrollable3 = iScrollable2;
                if (!bl2) break block5;
                if (!(iScrollable3 instanceof SimpleView)) break block6;
                iScrollable3 = iScrollable2;
            }
            iScrollable = (SimpleView)iScrollable3;
            ((SimpleView)iScrollable).setContentPadding(5.0);
        }
        long cfr_ignored_3 = 0x3FC368EFB67F84A8L ^ l;
        iScrollable = new TextComponent(notificationUtil, "Username:");
        iScrollable2 = new TextFieldComponent(notificationUtil, "", 100.0, (3 ^ 3) != 0);
        ComboContent comboContent2 = comboContent = new ComboContent(notificationUtil);
        comboContent2.addContent((WindowContent)iScrollable);
        comboContent2.addContent((WindowContent)iScrollable2, ComboContent$AnchorSide.RIGHT);
        long cfr_ignored_4 = 0x80321968D6E2FB2L ^ l;
        NotificationUtil notificationUtil2 = notificationUtil;
        iScrollable = new ButtonComponent(notificationUtil2, "Add", () -> notificationUtil2.lambda$new$0(bl, (TextFieldComponent)iScrollable2));
        ((ButtonComponent)iScrollable).setPredicate(arg_0 -> NotificationUtil.lambda$new$1((TextFieldComponent)iScrollable2, arg_0));
        NotificationUtil notificationUtil3 = notificationUtil;
        notificationUtil3.addContent(comboContent);
        notificationUtil3.addContent((WindowContent)iScrollable);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                NotificationUtil.longValue = VectorUtil.calcUtil3_2(-5924445000251053313L, 8497898512652069693L, MethodHandles.lookup().lookupClass()).calcLong_10(228214495487126L);
                NotificationUtil.listOfObject = new Object[45];
                NotificationUtil.listOfString_2 = new String[45];
                NotificationUtil.doVoid_455();
                NotificationUtil.map = new HashMap<K, V>(13);
                var0 = NotificationUtil.longValue ^ 85749029130335L;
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
                var9_3 = new String[5];
                var7_4 = 0;
                var6_5 = "\u009d\u0099\u009a\u00c0\u00ffzi\u00da\u00bad'\u00d4\u00c1ii\u00b3\u0084\u00f0\u00c8\t\u0003D\u0080:\u00e6\u00ccL\u00ea\u0093\u0016\u00808\u0010\u008c+\u00e7\u00e8\u001fK\u0089\u00a3\fo\u0088srd\u000b/\u0010\u00f2\u00b3\u00d2Q\u00db\u00c0X9\u0012\u00d8\u0086'\u00ed\u00e7 \u00d5";
                var8_6 = "\u009d\u0099\u009a\u00c0\u00ffzi\u00da\u00bad'\u00d4\u00c1ii\u00b3\u0084\u00f0\u00c8\t\u0003D\u0080:\u00e6\u00ccL\u00ea\u0093\u0016\u00808\u0010\u008c+\u00e7\u00e8\u001fK\u0089\u00a3\fo\u0088srd\u000b/\u0010\u00f2\u00b3\u00d2Q\u00db\u00c0X9\u0012\u00d8\u0086'\u00ed\u00e7 \u00d5".length();
                var5_7 = 32;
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
                    var9_3[var7_4++] = NotificationUtil.calcString_325(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "l$\u00ac\u00cf=\u00b2.;\u00c0\u0089\u00d4i\u00c5\u00f3A.\u0010\u009an\u00fdsM\u00f2Q\u00ca\u007f\u009b2\u00f2\u0002\u00c7\u0007\u00d0";
                    var8_6 = "l$\u00ac\u00cf=\u00b2.;\u00c0\u0089\u00d4i\u00c5\u00f3A.\u0010\u009an\u00fdsM\u00f2Q\u00ca\u007f\u009b2\u00f2\u0002\u00c7\u0007\u00d0".length();
                    var5_7 = 16;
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
                    var9_3[var7_4++] = NotificationUtil.calcString_325(var10_9).intern();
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
        NotificationUtil.listOfString = var9_3;
        NotificationUtil.listOfString_1 = new String[5];
        NotificationUtil.listOfString_2[2] = "java/lang/Void";
        NotificationUtil.listOfString_2[5] = "java/lang/Double";
        NotificationUtil.listOfString_2[13] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_215(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_325(byte[] byArray) {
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

    private static String calcString_326(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xB4C;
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
            NotificationUtil.listOfString_1[n2] = NotificationUtil.calcString_325(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_515(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = NotificationUtil.calcString_326(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_565(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_502(long l, long l2) {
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
            case 0 -> 37;
            case 1 -> 35;
            case 2 -> 3;
            case 3 -> 43;
            case 4 -> 50;
            case 5 -> 17;
            case 6 -> 31;
            case 7 -> 9;
            case 8 -> 24;
            case 9 -> 52;
            case 10 -> 4;
            case 11 -> 33;
            case 12 -> 20;
            case 13 -> 8;
            case 14 -> 6;
            case 15 -> 39;
            case 16 -> 29;
            case 17 -> 57;
            case 18 -> 26;
            case 19 -> 38;
            case 20 -> 34;
            case 21 -> 32;
            case 22 -> 7;
            case 23 -> 16;
            case 24 -> 59;
            case 25 -> 12;
            case 26 -> 42;
            case 27 -> 56;
            case 28 -> 36;
            case 29 -> 40;
            case 30 -> 49;
            case 31 -> 22;
            case 32 -> 11;
            case 33 -> 51;
            case 34 -> 53;
            case 35 -> 1;
            case 36 -> 10;
            case 37 -> 45;
            case 38 -> 62;
            case 39 -> 18;
            case 40 -> 48;
            case 41 -> 47;
            case 42 -> 23;
            case 43 -> 0;
            case 44 -> 13;
            case 45 -> 30;
            case 46 -> 46;
            case 47 -> 15;
            case 48 -> 25;
            case 49 -> 28;
            case 50 -> 27;
            case 51 -> 14;
            case 52 -> 60;
            case 53 -> 61;
            case 54 -> 44;
            case 55 -> 54;
            case 56 -> 5;
            case 57 -> 21;
            case 58 -> 55;
            case 59 -> 41;
            case 60 -> 63;
            case 61 -> 2;
            case 62 -> 19;
            default -> 58;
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
        NotificationUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_455() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "_\u0000)GO6C\u001a+\u001bU\"S\u0019`\nQ*U\u001c:G\\3Y\\;\u0000\u00134Y\u001c*\u0006JmS\u001d \u001dX-D\\\r\u0006P!_1!\u0007I&^\u0006";
        objectArray[1] = "\u0016Md\u0010\u000f_\nWfL\u0015K\u001aT-]\u0011C\u001cQw\u0010\u001cZ\u0010\u0011vWS]\u0010QgQ\n\u0004\u001aPmJ\u0018D\r\u0011TW\u0013N\u0016H@Q\u0013^\u001cQw";
        objectArray[2] = Void.TYPE;
        NotificationUtil.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = ";\r\f\u0004bv'\u0017\u000eXxb7\u0014EI|j1\u0011\u001f\u0004qs=Q\u001eC>t=\u0011\u000fEg-7\u0010\u0005^um Q(E}a;<\u0004Ddf:\u000bOk~`<\u0010\u0019yyg1";
        objectArray[4] = "\u0007Wd'O9\u001bMf{U-\u000bN-jQ%\rKw'\\<\u0001\u000bv`\u0013;\u0001KgfJb\u001eLf~\u0013\u001f\u0001HseX\u001a\u0001@t";
        objectArray[5] = Double.TYPE;
        NotificationUtil.listOfString_2[5] = "java/lang/Double";
        objectArray[6] = ".v\u0012?Di2l\u0010c^}\"o[rZu$j\u0001?Wl(*\u0013tWh4v\u0010?Au/`\u001af\u0018L.t\u0000aau/`\u001af";
        objectArray[7] = "Xg-/\u000f~D}/s\u0015jT~db\u0011bR{>/\u001c{^;?hS|^{.n\n%A|/vS\\^{.n\n]^p=";
        objectArray[8] = "r~[i}qndY5ge~g\u0012$cmxbHifim`\u0012\u0105";
        objectArray[9] = "}A~}\u000bF}Ai!\u0007Ig\ni?\u0007\\`{;fW";
        objectArray[10] = "\u0013\u0011y\u000e\u0006\u0015\u000f\u000b{R\u001c\u0001\u001f\b0C\u0018\t\u0019\rj\u000e\u0015\u0010\u0015MkT\u001d\f\u000fMWN\u0004\u0015\b!kI\u0018\u0004\u0019\u0011";
        objectArray[11] = "c?h5\u0001=h0yz|%{7p3";
        objectArray[12] = "ev\u0013K\fVyl\u0011\u0017\u0016BioZ\u0006\u0012Joj\u0000K\u0017NzhZ\u03b6";
        objectArray[13] = Boolean.TYPE;
        NotificationUtil.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = "?*,:<l#0.f&x33ew!k5v%{:p61(u:p?6e`7i5v\u0005{:p61(u:p?6";
        objectArray[15] = "f_;&|~zE9zfjjFrkbblC(&o{`\u0003)a |`C8gy%jB2|ke}\u0003?gc{fC9fz%KX(|aeJB1xaelC(";
        objectArray[16] = "\u0005\u0000}7\u0016|\u001b\bgx^|\u0001\u0002\u007f?WgA1y3\\`\f\u0000\u007f3";
        objectArray[17] = "v\u0010d^\u0017\u0003j\nf\u0002\r\u0017z\t-\u0013\t\u001f|\fw^\u0004\u0006pLv\u0019K\u0001p\fg\u001f\u0012Xz\rm\u0004\u0000\u0018mL`\u001f\b\u0006v\ff\u001e\u0011XM\u0007{\u0004#\u001f|\u000eg3\n\u001bi\rm\u0015\u000b\u0002";
        objectArray[18] = "JF7w0OV\\5+*[F_~:.S@Z$w#JL\u001a\u0002,1R@F\u00188!Qdd\u0019";
        objectArray[19] = "\")\u0010\u0003Q&>3\u0012_K2.0YNO:(5\u0003\u0003B#$u\u0004TP'(6Ydq6!:\u0003DL=\u0000:\u0019LD6?";
        objectArray[20] = "@E2={~\\_0aajL\\{pebJY!=`f_[{\u01af";
        objectArray[21] = "x]\u001aUq\u0019dG\u0018\tk\rtDS\u0018o\u0005rA\tU\u045c";
        objectArray[22] = "BS?MY=I\\.\u000283BW*X";
        objectArray[23] = "\u0018iXLRO\u0019i]\n(^\u001ex|\\LL\u001e\u0004\u001dG\u0011\fLdFELPs";
        objectArray[24] = "C\u0004)lA7O\u0001\u007f\u0001Ea\u00124\"gP`\u0018\u0003E8Fd\u001e\u0002;zRs\u0010\u007f|yC3\u0012\u0003,bNp~";
        objectArray[25] = "7w\u001ckd\u0014;rJ\u0006`BfG\u0017`uClpp?cGjq\u000e}wPd\fJ78Ke~Jf5P\n5\bi7Bve\u0013dt.";
        objectArray[26] = "\u001a\u0003Ex\u0010S[\u0014\u0019noRL\u0013cf\tUL\tTY\u0006EM\u000eNno\u0012F\u0017Cd^U_\u0015X\u0001VQNQD}\u0006JC\u0012(";
        objectArray[27] = "do4\u0018O\u00139`j\u001dq\u0003?g+&\u0010\u0014'\u0000jG\rG9{0\bIA";
        objectArray[28] = "67.b\\ce3rx7<04MuS:!)p~r:;!xuMS1'm)Sl4v/f7";
        objectArray[29] = "\u001dZ\u0014;f(ILO0\u001e: \u0018\b)w6YW\u000bs|S\u001e_\u0012#{*Q\\H(\u001e";
        objectArray[30] = "@U`i;{\u0004\u001fd=R3\u007fQt`o \u001f\nv=3\u001f@\u001c?dm\u007f\u001b\u001eb8R";
        objectArray[31] = ".\nw(@(s\u0005)-~+~\t_/\u0018>\u007f\u0003hHG({\u0005i6\u0005<l\u000b\u0014q\u0006-,\th!\u001d oe";
        objectArray[32] = "Cy3FLn\u001d'wC/\u03a7s,gARq\tca_F\f";
        objectArray[33] = "p\u0012s'e5uC1h\u0001kg0o{d{\u001cB{/<5|\u0019yr`\n-\u0017nk|pb\u0011p\u007f\u0001";
        objectArray[34] = "\u0006#\u0013@; \u0006r\u001e[T\b}]byTh\r#GJ&h\\.\\";
        objectArray[35] = "VdlOw']*`BLuVxOU!yK\u0014=Au!\u0005tfC(}:-z\\rpF}aQ1\u001c";
        objectArray[36] = "I?R?+ \u0012=\u000fc\u0014!\r\u0000\u000ezh1v|\u0001ei=\f3\u0007{}@";
        objectArray[37] = "j{X\u000f`d:)\u001fR\u001f3\u0003xQ[\" c#S\u0006~\u001f<5\u001a_ \u007fg7G\u0003\u001f";
        objectArray[38] = "gS\u0016zo0l\u0016Ex\u0003(`\u0017${n?l\u0000\u0015}nSgZ\u0005bimn\bBs\u0003ju\u0004Bm\u007f:n\t\u0001\u0001";
        objectArray[39] = "](\u001aR)^XyX\u001dM\u0000J\t\u001a\u0002 \u0007]G_\u0011t\\\u000e'\u0004\u0013)\u00001v\n\u00040\u001cK9\f\u001a$a";
        objectArray[40] = "{\u001f_T\b^uT^\u0013t\u04fc\u0015H\u001e\u0002\b\u0019.CP\u000e\u0005\"";
        objectArray[41] = "J$_\r\u00177Do^Jk\u0383$qU\u0004S7X\u007f\u001e\u0005\u0014";
        objectArray[42] = "\u0013-\u0018+\u0003YMs\\.`\u012a#xL,\u001dFY7J2\t;";
        objectArray[43] = ",k Fs\u0016'%,KHD,w\u0000@)@&wN\u0005:\u0014}$.^8I!\u001bwB'\u0013,g'Y*P@";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "!J\u001a$JN|ED!tC{n\u001d#\u000fI\u001d\u001c\u0001+JHaL\u001a&\t$";
    }

    private static Class calcClass_402(long l, long l2) {
        Class<?> clazz = null;
        int n = NotificationUtil.calcInt_502(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            NotificationUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1206(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1207(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1208(long l, long l2) {
        int n = NotificationUtil.calcInt_502(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = NotificationUtil.calcClass_402(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NotificationUtil.calcClass_402(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NotificationUtil.calcField_1206(clazz3, string2, clazz2)) != null) {
                    NotificationUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NotificationUtil.calcField_1207(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NotificationUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NotificationUtil.calcClass_402(1560131835287046L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1206(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1207(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1208(long l, long l2) {
        int n = NotificationUtil.calcInt_502(l, l2);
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
                clazz3 = NotificationUtil.calcClass_402(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NotificationUtil.calcClass_402(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NotificationUtil.calcMethod_1206(clazz, string, clazz2, n2, classArray2)) != null) {
                        NotificationUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NotificationUtil.calcClass_402(1560131835287046L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NotificationUtil.calcMethod_1207(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NotificationUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NotificationUtil.calcClass_402(1560131835287046L, 0L);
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

    private static MethodHandle calcMethodHandle_402(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'M' || c == 'v' || c == '\u00e5' || c == '\u00d0') {
                field = NotificationUtil.calcField_1208(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'v' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = NotificationUtil.calcMethod_1208(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_516(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NotificationUtil.calcMethodHandle_402(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_566(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(NotificationUtil.class, "calcObject_515", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(NotificationUtil.class, "calcObject_516", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

