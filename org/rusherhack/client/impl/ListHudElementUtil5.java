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
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.impl.FeaturelistHudElement;
import org.rusherhack.client.impl.JsonElementUtil;
import org.rusherhack.client.impl.MacrolistHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.local.LocalAccess;

public final class ListHudElementUtil5
extends ListHudElement$ListItem {
    public final /* synthetic */ MacrolistHudElement macrolistHudElement;
    private final JsonElementUtil jsonElementUtil;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public double getHeight() {
        double d;
        block3: {
            ListHudElementUtil5 listHudElementUtil5;
            ListHudElementUtil5 listHudElementUtil52;
            block2: {
                long l = longValue ^ 0x70C0259AA56FL;
                boolean bl = FeaturelistHudElement.isEnabled_789();
                ListHudElementUtil5 listHudElementUtil53 = listHudElementUtil52 = iFontRenderer;
                listHudElementUtil5 = listHudElementUtil53;
                d = super.getHeight();
                if (bl) break block2;
                if (!((Boolean)listHudElementUtil5.macrolistHudElement.booleanSetting.getValue()).booleanValue()) break block3;
                listHudElementUtil5 = listHudElementUtil52;
            }
            IFontRenderer iFontRenderer = listHudElementUtil5.getFontRenderer();
            d += (iFontRenderer.getFontHeight() + 1.0) * (double)listHudElementUtil52.jsonElementUtil.getList().size();
        }
        return d;
    }

    @Override
    public void render(RenderContext object, int n) {
        block4: {
            int n2;
            ListHudElementUtil5 listHudElementUtil5;
            ListHudElementUtil5 listHudElementUtil52;
            long l;
            block3: {
                l = longValue ^ 0x68581EC0824AL;
                boolean bl = FeaturelistHudElement.isEnabled_789();
                ListHudElementUtil5 listHudElementUtil53 = listHudElementUtil52 = object2;
                listHudElementUtil5 = listHudElementUtil53;
                super.render((RenderContext)object, n);
                if (bl) break block3;
                if (!((Boolean)listHudElementUtil5.macrolistHudElement.booleanSetting.getValue()).booleanValue()) break block4;
                listHudElementUtil5 = listHudElementUtil52;
            }
            object = listHudElementUtil5.getFontRenderer();
            double d = object.getFontHeight() + 1.0;
            int n3 = n2 = 2 & 5;
            while (n3 < listHudElementUtil52.jsonElementUtil.getList().size()) {
                Object object2 = listHudElementUtil52.jsonElementUtil.getList().get(n2);
                long cfr_ignored_0 = 0x42E6C1B8197D7594L ^ l;
                object2 = Component.method_43470((String)(n2 + (2 ^ 3) + ". " + (String)object2));
                object.drawString((FormattedText)object2, 10.0, d, listHudElementUtil52.getColor(n));
                d += object.getFontHeight() + 1.0;
                n3 = ++n2;
            }
        }
    }

    @Override
    public boolean shouldRemove() {
        long l = longValue ^ 0x3B57EFED90DFL;
        boolean bl = FeaturelistHudElement.isEnabled_789();
        ListHudElementUtil5 listHudElementUtil5 = this;
        JsonElementUtil jsonElementUtil = listHudElementUtil5.jsonElementUtil;
        MacrolistHudElement macrolistHudElement = listHudElementUtil5.macrolistHudElement;
        boolean bl2 = macrolistHudElement.calcBool_97(jsonElementUtil);
        if (!bl) {
            if (!bl2) {
                return 3 >> 1;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public Component getText() {
        var1_1 = ListHudElementUtil5.longValue ^ 95319130650425L;
        var3_2 = FeaturelistHudElement.isEnabled_789();
        var5_3 = this;
        v0 = var4_4 = JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().getBind(var5_3.jsonElementUtil);
        if (var3_2) ** GOTO lbl13
        if (v0 instanceof NullKey) {
            4753007218305731994L ^ var1_1;
            v1 = "unbound";
        } else {
            v0 = var4_4;
lbl13:
            // 2 sources

            v2 = v0 instanceof KeyboardKey;
            if (!var3_2) {
                v2 = v2 == 0 ? 2 ^ 3 : 0;
            }
            v1 = v0.getLabel((boolean)v2);
        }
        this = v1;
        6719251303272621411L ^ var1_1;
        return Component.method_43470((String)(var5_3.jsonElementUtil.getName() + " - " + (String)this));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public double getWidth() {
        double d;
        double d2;
        block6: {
            int n;
            ListHudElementUtil5 listHudElementUtil5;
            ListHudElementUtil5 listHudElementUtil52;
            boolean bl;
            long l;
            block5: {
                l = longValue ^ 0x3F4AFA4E97BFL;
                bl = FeaturelistHudElement.isEnabled_790();
                ListHudElementUtil5 listHudElementUtil53 = listHudElementUtil52 = this;
                listHudElementUtil5 = listHudElementUtil53;
                d2 = super.getWidth();
                if (!bl) break block5;
                if (!((Boolean)listHudElementUtil5.macrolistHudElement.booleanSetting.getValue()).booleanValue()) break block6;
                listHudElementUtil5 = listHudElementUtil52;
            }
            IFontRenderer iFontRenderer = listHudElementUtil5.getFontRenderer();
            int n2 = n = 2 & 5;
            while (n2 < listHudElementUtil52.jsonElementUtil.getList().size()) {
                Object object = listHudElementUtil52.jsonElementUtil.getList().get(n);
                long cfr_ignored_1 = 0xF3B426503520BF5L ^ l;
                object = n + (3 & 5) + ". " + (String)object;
                d = iFontRenderer.getStringWidth((String)object) + 10.0;
                if (!bl) return d;
                double d3 = d - d2;
                n2 = d3 == 0.0 ? 0 : (d3 > 0.0 ? 1 : -1);
                if (!bl) continue;
                if (n2 > 0) {
                    double d4;
                    d2 = d4;
                }
                n2 = ++n;
            }
        }
        d = d2;
        return d;
    }

    public ListHudElementUtil5(MacrolistHudElement macrolistHudElement, ListHudElement listHudElement, JsonElementUtil object) {
        ListHudElementUtil5 listHudElementUtil5 = object2;
        Object object2 = object;
        object = listHudElementUtil5;
        ((ListHudElementUtil5)object).macrolistHudElement = macrolistHudElement;
        ((ListHudElement$ListItem)object)(((ListHudElementUtil5)object).macrolistHudElement, listHudElement);
        ((ListHudElementUtil5)object).jsonElementUtil = object2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ListHudElementUtil5.longValue = VectorUtil.calcUtil3_2(5143905139419055581L, 2807803286724878785L, MethodHandles.lookup().lookupClass()).calcLong_10(102931961137965L);
                ListHudElementUtil5.listOfObject = new Object[49];
                ListHudElementUtil5.listOfString_2 = new String[49];
                ListHudElementUtil5.doVoid_1084();
                ListHudElementUtil5.map = new HashMap<K, V>(13);
                var0 = ListHudElementUtil5.longValue ^ 90007687593426L;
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
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u00c05'\u00df\u00d25_\u008b\u0017\u00ab\u00d8\u00b1PJUJ\u0010W\u00fc\u0000D\u00dc\u009d\u00ff\u00fc\u00c0\u00b6\u00ce\u00d8\u00fa\u00a1\u008a\u0087";
                var8_6 = "\u00c05'\u00df\u00d25_\u008b\u0017\u00ab\u00d8\u00b1PJUJ\u0010W\u00fc\u0000D\u00dc\u009d\u00ff\u00fc\u00c0\u00b6\u00ce\u00d8\u00fa\u00a1\u008a\u0087".length();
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
                    var9_3[var7_4++] = ListHudElementUtil5.calcString_1122(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0006\u00b207y\u00aa\u00e0yx\u0096\u0089\u00d4\u00a3\u00bc\u00b2\u0005\u0010\u00d0\u00f8\u001d\u00ab\u00b5n3\u00f3\u001e\u00ad\u008e*\u00b5\u0001\u00ebv";
                    var8_6 = "\u0006\u00b207y\u00aa\u00e0yx\u0096\u0089\u00d4\u00a3\u00bc\u00b2\u0005\u0010\u00d0\u00f8\u001d\u00ab\u00b5n3\u00f3\u001e\u00ad\u008e*\u00b5\u0001\u00ebv".length();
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
                    var9_3[var7_4++] = ListHudElementUtil5.calcString_1122(var10_9).intern();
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
        ListHudElementUtil5.listOfString = var9_3;
        ListHudElementUtil5.listOfString_1 = new String[4];
        ListHudElementUtil5.listOfString[0] = "\u00f2\u00c3\u00f3\u00d8\u00f2B33";
        ListHudElementUtil5.listOfString[2] = "\u00b7\u008c+\u00ba\u009c\u00c2)\u00a3";
        ListHudElementUtil5.listOfString[3] = "'\u00b5\u008e\nJPt\u00a4";
        ListHudElementUtil5.listOfString_2[10] = "java/lang/Double";
        ListHudElementUtil5.listOfString_2[11] = "java/lang/Integer";
        ListHudElementUtil5.listOfString_2[14] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_518(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1122(byte[] byArray) {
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

    private static String calcString_1123(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x15EE;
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
            ListHudElementUtil5.listOfString_1[n2] = ListHudElementUtil5.calcString_1122(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1366(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListHudElementUtil5.calcString_1123(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1561(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1355(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 22;
            case 2 -> 44;
            case 3 -> 20;
            case 4 -> 21;
            case 5 -> 57;
            case 6 -> 56;
            case 7 -> 12;
            case 8 -> 11;
            case 9 -> 37;
            case 10 -> 31;
            case 11 -> 41;
            case 12 -> 29;
            case 13 -> 39;
            case 14 -> 62;
            case 15 -> 16;
            case 16 -> 15;
            case 17 -> 32;
            case 18 -> 33;
            case 19 -> 18;
            case 20 -> 53;
            case 21 -> 42;
            case 22 -> 1;
            case 23 -> 35;
            case 24 -> 13;
            case 25 -> 27;
            case 26 -> 55;
            case 27 -> 24;
            case 28 -> 28;
            case 29 -> 58;
            case 30 -> 2;
            case 31 -> 38;
            case 32 -> 40;
            case 33 -> 59;
            case 34 -> 0;
            case 35 -> 9;
            case 36 -> 17;
            case 37 -> 47;
            case 38 -> 36;
            case 39 -> 51;
            case 40 -> 14;
            case 41 -> 43;
            case 42 -> 61;
            case 43 -> 52;
            case 44 -> 8;
            case 45 -> 48;
            case 46 -> 30;
            case 47 -> 23;
            case 48 -> 10;
            case 49 -> 5;
            case 50 -> 45;
            case 51 -> 3;
            case 52 -> 4;
            case 53 -> 60;
            case 54 -> 50;
            case 55 -> 25;
            case 56 -> 6;
            case 57 -> 7;
            case 58 -> 63;
            case 59 -> 26;
            case 60 -> 46;
            case 61 -> 49;
            case 62 -> 54;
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
        ListHudElementUtil5.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1084() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0014Nwdw\u000b\bTu8m\u001f\u0018W>)i\u0017\u001eRddl\u0013\u000bP>\u0533";
        objectArray[1] = "Pb)YVeLx+\u0005Lq\\{`\u0014HyZ~:YM}O|`\u018c";
        objectArray[2] = "W\u0007I`\u001eRK\u001dK<\u0004F[\u001e\u0000-\u0000N]\u001bZ`\u0005JH\u0019\u0000\u02e8";
        objectArray[3] = "\u0002)\u000e\u0001(O\u001e3\f]2[\u000e0GL5H\bu\u001aJ.N\u00045\u000e\u0001\u0018U\u00027\fN4i\b/\u001dF4]";
        objectArray[4] = "\u0005];\u001b^P\u0019G9GDD\tDrV@L\u000fA(\u001bMU\u0003\u0001:PMQ\u001f]9\u001bDP\u000e\u0001\u0010\\_Q\"Z8p@@\u0007J2A\bi\u0003\\(|X@\u0007";
        objectArray[5] = "B/Ts\u0002\u0004^5V/\u0018\u0010N6\u001d>\u001c\u0018H3Gs\u0011\u0001DsA8\u001e\u0015H/\u001d;\u001f\u001fYsz\u001b\u001f\u001fY\u000fV3\u0014\u0014_8A";
        objectArray[6] = "z`[)\u0005\ndhAfg\u0016cu";
        objectArray[7] = "y7^\u0010}Ae-\\LgUu.\u0017]`FskJ[{@\u007f+^\u0010\\Qb1PPh";
        objectArray[8] = "\u0004^+K`\u0014\u000fQ:\u0004\u0001\u001a\u0004Z>^";
        objectArray[9] = "R:W,@/Y5Fc=7J2O*";
        objectArray[10] = Double.TYPE;
        ListHudElementUtil5.listOfString_2[10] = "java/lang/Double";
        objectArray[11] = Integer.TYPE;
        ListHudElementUtil5.listOfString_2[11] = "java/lang/Integer";
        objectArray[12] = "qMb\u0002\u0004fqMu^\bik\u0006u@\b|lw'\u0019X";
        objectArray[13] = "3HLADb/RN\u001d^v?Q\u0005\fZ~9T_A_z,V\u0005\u0161";
        objectArray[14] = Boolean.TYPE;
        ListHudElementUtil5.listOfString_2[14] = "java/lang/Boolean";
        objectArray[15] = ",fa\u007f2\f'ip0^\u000f)kr\u007fr";
        objectArray[16] = "qezjEem\u007fx6_q}|3'Xb{9\u007f-Yt0Ut*S]\u007fy|#Rb\\vn!";
        objectArray[17] = "\u0001;_j$Q\u001d!]6>E\r\"\u0016'9V\u000bgZ-8@@\u0000z-8@\u000f+T!";
        objectArray[18] = "JXH\n:MVBJV YFA\u0001G'J@\u0004MM&\\\u000bAJ]fqnOV";
        objectArray[19] = "\u0017ku\f=E\u0017kbP1J\r bN1_\nQ3\u0017f\u001d";
        objectArray[20] = "\u0004&NG-\u0002\u0004&Y\u001b!\r\u001emY\u0005!\u0018\u0019\u001c\u000f[u[";
        objectArray[21] = "\u0007UV\u001a[V\u001bOTFAB\u000bL\u001fWEJ\rIE\u001a\u0476";
        objectArray[22] = "|p+^O\u007f`j)\u0002Ukpib\u0013Qcvl8^Tgcnb\u0170";
        objectArray[23] = "&/\u0004d\u0013x:5\u00068\tl*6M)\rd,3\u0017d\u0000} s\u0005/\u0000y</\u0006d\u0002b$0\u0002$\u0005#(/\u0004d$c*5\u0002$\u0015_,;\u00068\u0004c*8";
        objectArray[24] = ";}\u001atk\n;}\r(g\u0005!6\r6g\u0010&G[i2[";
        objectArray[25] = "t~uE\nKz\u007fo%\u01c1.}*bIJ\u001f}{vY";
        objectArray[26] = "\u0007D\u0019]v0^\u000e\u001f\n\t\u0178=F\bP`eV\u001d\u0012Xr";
        objectArray[27] = "^w\u000e\u0019].\u0005(\u000e\u001c,;\b4 \u0014J(?%\b\u001fA.\b2nHKi\t1Q\u0012Sd[H";
        objectArray[28] = "\n~aR!+\u0004\u007f{2\u00f4N\u0000(g\\guYba\u000b";
        objectArray[29] = "9Au$5b9\u0010a4L\u04e4\u0000G{wucg\u001bqwtS";
        objectArray[30] = "\re! \n^W?<+m\\]y\u0013x\tN]\u0005pa\f\tY5v{\u0000I0";
        objectArray[31] = "\u0015\u001c9\u0014g LV?C\u0018\u0196/\u001dy\u0011tb\u001e\u001d(\u0005d\u001b\u001e_{\u0002irNN\"\u0005\u0018";
        objectArray[32] = "_P6#}C\u0005H;q\u0004\u0013\tKP3~\u001d\u0002XT.h\u0000\u000475+x\u0017^G5+v\u001fd\be1hE\u0002I0\u007fy|";
        objectArray[33] = "n\u0013\r\n% 2\u0019\r\u000b\u0015<3\u0004_3*=(\u0013O^ey1\u00062";
        objectArray[34] = "\u0004p\u0011$+T\u0004?\te\u001a\u023e5\u007f\u0012mb_\\/\u00034e.";
        objectArray[35] = "'v\u0010z\u007f5{|\u0010{O=vo/|5(~nB3q1k\u0013\u00123.hr#\u0014)\"(\u001b";
        objectArray[36] = "a$N\bteadB\u0006\u0015;fiu\u000bs8\u000b~Q\rtd1wM\u0017dT`o\u000f\no(hw\u0006Z\u0015";
        objectArray[37] = "deV3-djdLS}\u0001dzC2*kml\u00153\u00141%bKm~834JS";
        objectArray[38] = "j+P \u0007\u0019jdHa6\u0575[$SiN\u00122tB0Ic";
        objectArray[39] = "\u0014\u0000$P\u0012;\u0006\u001exMm3\u001a\u0006'P\u0004?#\b'@\u0000YL\u001a{E\u001c0\u001c\u000b\"Bm";
        objectArray[40] = "[.V2}7JxS=\u0006<Z4\\dj\u000e\u000bs\u0000<>Y\t,@h<)\t,N`\u00064\r.CnybF0G\u0003";
        objectArray[41] = ">\u000e\u001d\f0@>_\t\u001cI\u001ejH0\t,\u001c\u0007\n\u0012\u001c\"Kw\n\u0012\u0012*q";
        objectArray[42] = "8[(yKoc\u0004(|:zn\u0018\u0003t^rydwi@p~\t8-Ye\u0003[2i_hn\u0014vpJ\u0015";
        objectArray[43] = ".<KA\u001e(.\"UZn\u04a3C/VIU/:0WAWJ";
        objectArray[44] = "\u0013g\u0019o%V\u001b\u007f\u0010?_E\u0015amf5G\u001c\u001d\u0018tgR\ttHe>Ux#Ms4\u0010\b#M}<*";
        objectArray[45] = "\bj\bz|=Rr\u0005(\u0005nIdJMyxRkZ\u0016e8\r1\u000exuhLj5)k|_4Sh>2N\r\nx{n\nkK-5\u007f32Ol`\u007f^}\u000buu\u0002\fcKz<dM6\u0005k\u0005";
        objectArray[46] = "8vaM\b;bnl\u001fqknm\u0012F\u0017xC|=N\u0011x\u0003.2_\u001d=eog\u0011\f\u0004";
        objectArray[47] = "+5\u001aPe+++\u0004K\u0015\u0381F%\u0019D\u007f9$%\u0007Zd";
        Object[] objectArray2 = objectArray;
        objectArray[48] = "V<j(\f'C3m.oj93r7\u0004|I3r9\fF\u0007ij U6\u0007id(o";
    }

    private static Class calcClass_971(long l, long l2) {
        Class<?> clazz = null;
        int n = ListHudElementUtil5.calcInt_1355(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListHudElementUtil5.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2913(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2914(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2915(long l, long l2) {
        int n = ListHudElementUtil5.calcInt_1355(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElementUtil5.calcClass_971(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElementUtil5.calcClass_971(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElementUtil5.calcField_2913(clazz3, string2, clazz2)) != null) {
                    ListHudElementUtil5.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElementUtil5.calcField_2914(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElementUtil5.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElementUtil5.calcClass_971(602311937059971L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2913(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2914(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2915(long l, long l2) {
        int n = ListHudElementUtil5.calcInt_1355(l, l2);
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
                clazz3 = ListHudElementUtil5.calcClass_971(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElementUtil5.calcClass_971(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElementUtil5.calcMethod_2913(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElementUtil5.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElementUtil5.calcClass_971(602311937059971L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElementUtil5.calcMethod_2914(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElementUtil5.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElementUtil5.calcClass_971(602311937059971L, 0L);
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

    private static MethodHandle calcMethodHandle_971(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f4' || c == '\u00d3' || c == '\u00fe' || c == '\u00d2') {
                field = ListHudElementUtil5.calcField_2915(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListHudElementUtil5.calcMethod_2915(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1367(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHudElementUtil5.calcMethodHandle_971(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1562(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElementUtil5.class, "calcObject_1366", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListHudElementUtil5.class, "calcObject_1367", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

