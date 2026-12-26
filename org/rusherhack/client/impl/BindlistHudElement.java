/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.FeaturelistHudElement;
import org.rusherhack.client.impl.IKeyUtil4;
import org.rusherhack.client.impl.Mode29_2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BindlistHudElement
extends ListHudElement {
    private final ColorSetting colorSetting;
    private final ColorSetting colorSetting_1;
    private final EnumSetting<Mode29_2> enumSetting;
    private final BooleanSetting booleanSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    @Override
    public void tick() {
        var1_1 = BindlistHudElement.longValue ^ 96052785452688L;
        var5_2 = this;
        super.tick();
        var4_3 = new ArrayList<ToggleableModule>();
        var3_4 = FeaturelistHudElement.isEnabled_790();
        this = JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().getBindRegistry().entrySet().iterator();
        block0: while (true) {
            v0 = this;
            block1: while (true) {
                v1 = v0.hasNext();
                while (v1) {
                    var6_5 = (Map.Entry)this.next();
                    var7_6 = (IBindable)var6_5.getKey();
                    v2 = var7_6 instanceof ToggleableModule;
                    if (var3_4) {
                        if (!v2) continue block0;
                        var8_7 = (ToggleableModule)var7_6;
                        v1 = var5_2.calcBool_146(var8_7);
                        if (!var3_4) continue;
                        if (var3_4) {
                            if (!v1) {
                                v0 = this;
                                continue block1;
                            }
                            var4_3.add(var8_7);
                        }
                        v0 = this;
                        continue block1;
                    }
                    ** GOTO lbl33
                }
                break;
            }
            this = var5_2.getMembers().iterator();
            while (true) lbl-1000:
            // 3 sources

            {
                block11: {
                    v2 = this.hasNext();
lbl33:
                    // 2 sources

                    if (!v2) break;
                    v3 = (ListHudElement$ListItem)this.next();
                    if (!var3_4) break block11;
                    v4 = v3 instanceof IKeyUtil4;
                    if (!var3_4) ** GOTO lbl50
                    if (!v4) continue;
                    v3 = var6_5;
                }
                var7_6 = (IKeyUtil4)v3;
                var4_3.remove(var7_6.toggleableModule);
                if (!var3_4) break;
                ** while (true)
                break;
            }
            v5 = this = var4_3.iterator();
            while (true) {
                v4 = v5.hasNext();
lbl50:
                // 2 sources

                if (!v4) break;
                var6_5 = (ToggleableModule)this.next();
                v5 = this;
                v6 = var5_2;
                v7 = var5_2;
                v7.add(new IKeyUtil4(v7, var5_2, (ToggleableModule)var6_5));
            }
            return;
        }
    }

    public BindlistHudElement() {
        long l = longValue ^ 0x8504FDEA2ACL;
        boolean bl = FeaturelistHudElement.isEnabled_790();
        BindlistHudElement bindlistHudElement = this;
        long cfr_ignored_0 = 0xA93EA8F26CB47BBL ^ l;
        long cfr_ignored_1 = 0x4FC4CF9C2FB65E71L ^ l;
        super("BindList");
        BindlistHudElement bindlistHudElement2 = this;
        long cfr_ignored_2 = 0x3A33EB136923135EL ^ l;
        this.colorSetting = new ColorSetting("Enabled", Color.GREEN);
        BindlistHudElement bindlistHudElement3 = this;
        long cfr_ignored_3 = 0x7FF63A69A8EFD2EAL ^ l;
        bindlistHudElement2.colorSetting_1 = new ColorSetting("Disabled", Color.RED);
        BindlistHudElement bindlistHudElement4 = this;
        long cfr_ignored_4 = 0x144A0DD9EC114BF9L ^ l;
        this.booleanSetting = new BooleanSetting("ShowHidden", (4 ^ 5) != 0);
        BindlistHudElement bindlistHudElement5 = this;
        long cfr_ignored_5 = 0x56FA76977FA521CCL ^ l;
        this.enumSetting = new EnumSetting<Mode29_2>("Filter", Mode29_2.NONE);
        bindlistHudElement.setDescription(BindManagerBase.calcString_1178("\u000e\u00121\u000f1[#\u0017.[-\u001db\u000f*\u001eb\t'\u001c+\b6\u001e0\u001e&[)\u001e;\u0019+\u0015&\b"));
        bindlistHudElement.color.setHidden((2 ^ 3) != 0);
        this.colorMode.setHidden(5 >> 2);
        Setting[] settingArray = new Setting[4];
        settingArray[3 ^ 3] = this.colorSetting;
        settingArray[4 ^ 5] = this.colorSetting_1;
        settingArray[2] = this.booleanSetting;
        settingArray[3] = this.enumSetting;
        bindlistHudElement.registerSettings(settingArray);
        boolean bl2 = bl;
        if (!bl2) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private boolean calcBool_146(ToggleableModule var1_1) {
        block24: {
            block25: {
                block23: {
                    block22: {
                        block21: {
                            block20: {
                                var2_2 = BindlistHudElement.longValue ^ 42114565644428L;
                                var4_3 = FeaturelistHudElement.isEnabled_789();
                                v0 = this;
                                this = var1_1 /* !! */ ;
                                var1_1 /* !! */  = v0;
                                v1 = this.getCategory().equals(ModuleCategory.CLIENT);
                                if (var4_3) break block20;
                                if (v1) {
                                    return 3 >> 2;
                                }
                                v2 = this;
                                if (var4_3) break block21;
                                v1 = v2.isDrawn();
                            }
                            if (!v1) {
                                v2 = (Boolean)var1_1 /* !! */ .booleanSetting.getValue();
                                if (!var4_3) {
                                    if (!v2.booleanValue()) {
                                        return (boolean)(3 ^ 3);
                                    } else {
                                        ** GOTO lbl-1000
                                    }
                                }
                            } else lbl-1000:
                            // 3 sources

                            {
                                v2 = JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().getBindRegistry().get((Object)this);
                            }
                        }
                        v3 = var5_4 = (IKey)v2;
                        if (var4_3) break block22;
                        if (v3 == null) break block23;
                        v3 = var5_4;
                    }
                    v4 = v3 instanceof NullKey;
                    if (var4_3) break block24;
                    if (v4 == 0) break block25;
                }
                return false;
            }
            v4 = ((Mode29_2)var1_1 /* !! */ .enumSetting.getValue()).ordinal();
        }
        switch (v4 ? 1 : 0) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                return this.isToggled();
            }
            case 2: {
                v5 = this.isToggled();
                if (!var4_3) {
                    if (!v5) {
                        return 3 >> 1;
                    }
                    v5 = false;
                }
                return v5;
            }
            case 0: 
        }
        while (false) {
        }
        return true;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                BindlistHudElement.longValue = VectorUtil.calcUtil3_2(5164258893301375516L, 310863713321252728L, MethodHandles.lookup().lookupClass()).calcLong_10(171262979870978L);
                BindlistHudElement.listOfObject = new Object[78];
                BindlistHudElement.listOfString_2 = new String[78];
                BindlistHudElement.doVoid_996();
                BindlistHudElement.map = new HashMap<K, V>(13);
                var0 = BindlistHudElement.longValue ^ 7422122812365L;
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
                var6_5 = "u\u0091\u00d5)\u00ea\u00af\u00db\u00e1\u0001\u00e0\u009a\u00d6T\u0012\u00b6P@R\u00aa.\u008a\u00c5\u00da\u008cvI\u0016\u0014\u00f6\u00ef\u00d4\u00c0\tC\u0019\u00ecj\u0083W#\u0016Z\u00d2\u00ec\u00d3\u00a9\u00ce\fe\u0085D;\u00a4\u00d7\u00fd\u00e7\u0012\u008c\u00ad\u00d6o\u001b\u00b2wT\u0019%\u000fE\u0010\u00b6\u00d5m\u0006\u00b6\u00dd:\f\u00det\u0084\u0018=}\u00d8J[\u0093#%G\u00d2ub\f\u007fci7\u00c5\u00be\u00a3?\u008e\u00b0\u00be \u009f/\u00abj\u00fdR\u00bfqe\u0018\u00d4Z\u00a4d\u0005@\u0011^\u00fe\f\u00ca}\u008c\u001a\u0098\u00a1\u001e\u00aa+S\u00a3(";
                var8_6 = "u\u0091\u00d5)\u00ea\u00af\u00db\u00e1\u0001\u00e0\u009a\u00d6T\u0012\u00b6P@R\u00aa.\u008a\u00c5\u00da\u008cvI\u0016\u0014\u00f6\u00ef\u00d4\u00c0\tC\u0019\u00ecj\u0083W#\u0016Z\u00d2\u00ec\u00d3\u00a9\u00ce\fe\u0085D;\u00a4\u00d7\u00fd\u00e7\u0012\u008c\u00ad\u00d6o\u001b\u00b2wT\u0019%\u000fE\u0010\u00b6\u00d5m\u0006\u00b6\u00dd:\f\u00det\u0084\u0018=}\u00d8J[\u0093#%G\u00d2ub\f\u007fci7\u00c5\u00be\u00a3?\u008e\u00b0\u00be \u009f/\u00abj\u00fdR\u00bfqe\u0018\u00d4Z\u00a4d\u0005@\u0011^\u00fe\f\u00ca}\u008c\u001a\u0098\u00a1\u001e\u00aa+S\u00a3(".length();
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
                    var9_3[var7_4++] = BindlistHudElement.calcString_1011(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00b9\u00c8$\u00bdC>O\u00ca\u0000$tV\u00c0L\u0096}\u00d9%\u00f4\"\u00ae\u00b9\u0018m\u0010\u00c1\u00ee\u00f0\u00bbW\u000e\u00ad5\u00cd\u001c \u00f1\u0014\u008e\u00b1I";
                    var8_6 = "\u00b9\u00c8$\u00bdC>O\u00ca\u0000$tV\u00c0L\u0096}\u00d9%\u00f4\"\u00ae\u00b9\u0018m\u0010\u00c1\u00ee\u00f0\u00bbW\u000e\u00ad5\u00cd\u001c \u00f1\u0014\u008e\u00b1I".length();
                    var5_7 = 24;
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
                    var9_3[var7_4++] = BindlistHudElement.calcString_1011(var10_9).intern();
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
        BindlistHudElement.listOfString = var9_3;
        BindlistHudElement.listOfString_1 = new String[6];
        BindlistHudElement.listOfString[0] = "y\u00af\u00a6c\u00c0\u0082\u00c1,";
        BindlistHudElement.listOfString[3] = "\u0097\u00b2\u00ccO\u00c5\u00de\\\u00ac\u00ebD2d\u00f3\u00e4\u00dd\u00a4";
        BindlistHudElement.listOfString[4] = "|\u00c6lh\u00a5\u00ed\t\u00f1TQf\u0084;\u00b4Gw";
        BindlistHudElement.listOfString_2[2] = "java/lang/Void";
        BindlistHudElement.listOfString_2[9] = "java/lang/Boolean";
        BindlistHudElement.listOfString_2[26] = "java/lang/Integer";
    }

    private static MatchException calcMatchException_15(MatchException matchException) {
        return matchException;
    }

    private static String calcString_1011(byte[] byArray) {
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

    private static String calcString_1012(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x63CA;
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
            BindlistHudElement.listOfString_1[n2] = BindlistHudElement.calcString_1011(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1249(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BindlistHudElement.calcString_1012(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1425(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1240(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 24;
            case 2 -> 7;
            case 3 -> 2;
            case 4 -> 15;
            case 5 -> 5;
            case 6 -> 43;
            case 7 -> 8;
            case 8 -> 30;
            case 9 -> 45;
            case 10 -> 12;
            case 11 -> 39;
            case 12 -> 31;
            case 13 -> 60;
            case 14 -> 49;
            case 15 -> 35;
            case 16 -> 62;
            case 17 -> 38;
            case 18 -> 42;
            case 19 -> 27;
            case 20 -> 22;
            case 21 -> 21;
            case 22 -> 18;
            case 23 -> 37;
            case 24 -> 56;
            case 25 -> 59;
            case 26 -> 41;
            case 27 -> 63;
            case 28 -> 10;
            case 29 -> 58;
            case 30 -> 34;
            case 31 -> 32;
            case 32 -> 11;
            case 33 -> 20;
            case 34 -> 3;
            case 35 -> 14;
            case 36 -> 0;
            case 37 -> 29;
            case 38 -> 23;
            case 39 -> 13;
            case 40 -> 33;
            case 41 -> 55;
            case 42 -> 54;
            case 43 -> 6;
            case 44 -> 1;
            case 45 -> 40;
            case 46 -> 51;
            case 47 -> 53;
            case 48 -> 50;
            case 49 -> 17;
            case 50 -> 19;
            case 51 -> 28;
            case 52 -> 48;
            case 53 -> 26;
            case 54 -> 61;
            case 55 -> 46;
            case 56 -> 57;
            case 57 -> 44;
            case 58 -> 25;
            case 59 -> 47;
            case 60 -> 52;
            case 61 -> 36;
            case 62 -> 9;
            default -> 16;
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
        BindlistHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_996() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "M\u000f_n)PQ\u0015]23DA\u0016\u0016#7LG\u0013Ln:UKS^%:QW\u000f]n3PFSt)(Qj\b\\\u00057@O\u0018V4";
        objectArray[1] = "Nbt@*5Rxv\u001c0!B{=\r4)D~g@90H>u\u000b94Tbv@05E>_\u0007+4iew+4%Lu}\u001a|\fHcg',%L";
        objectArray[2] = Void.TYPE;
        BindlistHudElement.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u007f\u001b\u001d\u0002\u007fcc\u0001\u001f^ews\u0002TOa\u007fu\u0007\u000e\u0002d{`\u0005T\u04dc";
        objectArray[4] = "_-G\u000f\u0010DT\"V@sIA/Y+FKP<E\u0007QF";
        objectArray[5] = "n\u0017FIq\u0017r\rD\u0015k\u0003b\u000e\u000f\u0004o\u000bd\u000bUIj\u000fq\t\u000f\u045a";
        objectArray[6] = "J\nbb]1V\u0010`>G%F\u0013+/C-@\u0016qbN4LVc)N0P\n`bB+A\ri)\u0001\u0010J\u001fb J%G\u0014`\u0001@ P\u0014`";
        objectArray[7] = "\u000f&\u001cA/L\u0011.\u0006\u000eMP\u00163";
        objectArray[8] = "x\u0010\u0007zW[s\u001f\u001656Ux\u0014\u0012o";
        objectArray[9] = Boolean.TYPE;
        BindlistHudElement.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "\u0013Sr~\u007fL\u000fIp\"eX\u001fJ;3bK\u0019\u000fw9c]Rc|>it\u001dOt7hK>@f5";
        objectArray[11] = "\u007fTj9Q>{Ij(L>8F%?K\"bI(bP5|E'8LyYB.)\\#$o&&Z4bm%<";
        objectArray[12] = "2\u0013o/\"g6\u000eo>?gu\u0001 )8{/\u000e-t#l1\u0002\".? \u0014\u0005+?/z\b\u00025";
        objectArray[13] = "\u0001=Fvvt\u0005 FgktF/\tplh\u001c \u0004-w\u007f\u0002,\u000bwk3'+\u0002f{i!=\rqyi\u0007;";
        objectArray[14] = "%i\u000e\u0015Zg;a\u0014Z=f*z\u0019\u0000\u001b`";
        objectArray[15] = "MD\u0001w\u001exQ^\u0003+\u0004lA]H:\u0000dGX\u0012w\u0005`RZH\u0157";
        objectArray[16] = "RqN\u0007`|LyTH\u0003hH4}\b:{A";
        objectArray[17] = "M_`\u0006A:QEbZ[.AF)K_&GCs\u0006\u046c";
        objectArray[18] = "\\>1*\u0015e@$3v\u000fqP'xg\u000byV\"\"*\u000e}C x\u0104";
        objectArray[19] = ")H\u0018\bHm5R\u001aTRy%QQEVq#T\u000b\b[h/\u0014\u0019C[l3H\u001a\bWw\"O\u0013C\u0014U)^\nJ_['N\u001aAUj?";
        objectArray[20] = "\u0007AEeuA\u001b[G9oU\u000bX\f(hF\r\u001dQ.s@\u0001]EeE[\u0007_G*ig\rGV\"iS";
        objectArray[21] = "\u0016\u0015\u0001\u00059G\n\u000f\u0003Y#S\u001a\fHH$@\u001cI\u0015N?F\u0010\t\u0001\u0005\u0018W\r\u0013\u000fE,";
        objectArray[22] = "\u000e\u000bmsvr\u0012\u0011o/lf\u0002\u0012$>hn\u0004\u0017~sew\bWl8es\u0014\u000bosih\u0005\ff8*J\u000e\u001d\u007f1a";
        objectArray[23] = "1B\u0002\rWF:M\u0013B;E4O\u0011\r\u0017";
        objectArray[24] = "\u00171RnO*\u000b+P2U>\u001b(\u001b#R-\u001dmF%I+\u0011-Rnx1\r.f%I+\u0011-R";
        objectArray[25] = "{\u0019`Pq\tg\u0003b\fk\u001dw\u0000)\u001do\u0015q\u0005sPj\u0011d\u0007)\u0399";
        objectArray[26] = Integer.TYPE;
        BindlistHudElement.listOfString_2[26] = "java/lang/Integer";
        objectArray[27] = "\u00184.\nLb\u0004.,VVv\u0014-gGR~\u0012(=\n_g\u001eh:AJc\u001e(.\n}x\u001b);w[c\u0003/'C";
        objectArray[28] = "lQqOJ\u0010pKs\u0013P\u0004`H8\u0002T\ffMbOY\u0015j\rp\u0004Y\u0011vQsOP\u0010g\r^\u0014\\ oF{\u0004V\u0011";
        objectArray[29] = ">,{\u000b*\u00135#jDW\u000b&$c\r";
        objectArray[30] = "\u0006C\f\u0010\u0004Z\u001aY\u000eL\u001eN\nZE]\u0019]\f\u001f\r[\u0017[\u001cC\u000e\u0010?i\fP\u001fK\u0004J*^\u0005X\u001fH\u001cC\n\\\u001aJ";
        objectArray[31] = "UcNvC\u0013|ZRlAOfNBo\n^a]D*WXz[HjC\u0013]JUpMSi\u0014";
        objectArray[32] = "W|\u001e<O_JiF\u001e\u000eRRo";
        objectArray[33] = "ghDP\u000e;{rF\f\u0014/kq\r\u001d\u0013<m4F\b\u0019 |4P\u000b\u001e=khJ\u001c\u0019`[oA\r\u001f<axF\f>/{\u007f";
        objectArray[34] = "E;)\u000fO9V*q]%{I=TSIlI'\u0014\fXcV*oJOz\u0019AuH\u0018=NxfY@o$";
        objectArray[35] = "%*;\u000f\u0016\\`!mBzO\u001f{=\u0014FG{=fN\u0018&$zmB\u001bBb!7\u001cz";
        objectArray[36] = "e\u0012@\\B\u000e$A\u0000Rr\u03c8Y\u0014HS\u001b\u00072TAU\u0015";
        objectArray[37] = "{\n`iL\u0013.J6v.E)L\u001amHF\u001e]?mUV>AP3H\u001b&\u0000j<GF 0";
        objectArray[38] = "4\f\u0018)l\u000b0YC`V]7O'p2O73G#+I3SFp$[Z";
        objectArray[39] = "\u000bnLk,\u0010^t\u0003lHJG{\u0007z4LA\u0016L#qLFn\u0004,qU;";
        objectArray[40] = "R8F2/TW`S2EIVtD\u0002{\u0015F\u007fQbzFIm8";
        objectArray[41] = "lp\u001a&\tW=8I%u\u0224\u0006tZ&\u0007_}2M?H4";
        objectArray[42] = "je\u001dStE{m@V\u0005}MRj+eJ0lVUtBmi";
        objectArray[43] = "}B\u0001S\u0001j,\nRP}\u051f\u0017FAS\u000fbl\u0000VJ@\t";
        objectArray[44] = "JIQD!b\u0015LYDA1B\u0010EF(={\u001eEV,[\u001b\nBY* ]\u001d[\u0016A";
        objectArray[45] = "\u0000P*\u0015*#U\u0010|\nH6?\t!\u0014s*G\u0001tAy\u001a\\Q~KxbT\u0004+AH";
        objectArray[46] = "q|\u000eM\u0001\f0}M@x\u000f0{\r@\u0004\t6\u0016\u001e\u0015\u0006^&m\u001bM\u0013^L";
        objectArray[47] = "rs\u000fe/M'\"SdJ\u0012ufs9;}& M/#\u001d'sB=J";
        objectArray[48] = "\u001eIK2R\u0016\u001a\u001c\u0010{h\u01cbpHWa\u001aD\u000b\u000e@xU/I\u0017\u001b`\u0014CK\u001cW>h";
        objectArray[49] = "IL)\u0015\u001c=\u0012Nn\u001d}:@\u001d1\u000b\u0001-W)=\f\u0001!K\u001d+p\u0019\"\u0012K9\tL\"\u0017\u0017PI\u001cqO\u000e<K\u0017=\u0011r";
        objectArray[50] = "}s\u0019\u00031D\"y\u001fye\u001e{uY<i\u0015r\u0012L\u000bcHg)@\u001e5\u0019";
        objectArray[51] = "ETWB9\u0015@\fBBS\u000eE\u0013o\u001f#\u0012,VT\u0011!\u0005W\u0010C\bnn";
        objectArray[52] = "/8\"Q_2uhvJ\"\u04b7Dn<_Z?!4x\u0003\u001b^";
        objectArray[53] = "er-mue}~irJUZ\u000f\u001bMJ\u007f09045g<}/";
        objectArray[54] = ">e4\u0011\u001cU2pb@d\u0015<k\u0019A\b\u0002<qY\u001e\u0019\r#|\"X\u000e\u0014l\u00176R\t_),:G_\u000eQ";
        objectArray[55] = "hN%\u0015\u001eTpBa\n!q@2^\u0016\u0011PkA!\u000e\u001d\u0014t";
        objectArray[56] = "\b\u0007v\u000eUbM\f C9\u05932\f0B\u0004r\u000b\u001f!\u001aV";
        objectArray[57] = "q[L)Cou\u000e\u0017`y\u0557\u001fZPz\u000b=d\u001cGcDV";
        objectArray[58] = "w!>)\u000fy(+8SY(y@=9Tti<y=Bz\u0015yebR8y{n.\fD";
        objectArray[59] = "`!FP\u0015F3b\\\tucH\u001br/)(`!FP\u0015F3b\\\t";
        objectArray[60] = "{[-M?'>P{\u0000S\u0524APk\u0001n7xCzY<";
        objectArray[61] = "\u0012@frL0WK0? \u050e(G1<F6ENa`Z";
        objectArray[62] = "xy=D>\u00029x~IG\t)\u007fD\u001e}\u001d>z$\u001f.\u0012,\u0013z]$\u0012.h<J=]E";
        objectArray[63] = "/ \u0015\u0003b\\p*\u0013y6\u0006)&Uy<\u001bp|E@/\n(.";
        objectArray[64] = "KZ\u001ez\u0013\u0010\u0014_\u0016zsWM\u0000\u0013x4G$Z\u0013v\u0001B_\u001c\u0004oN)KZ\u001ez\u0013\u0010\u0014_\u0016zs";
        objectArray[65] = "P\u0011-\u0003JAY\u001f$\u001e/\u0003_\u001f\u000e\u0017T\u0013H\u0002:\u0006N\u001fTc!AKC\u0002\u001b)\u0014\u001eI2Z#KM\u0004^X(\u0007\u0013x";
        objectArray[66] = "]o[?)EAbZ#\u0018IHJ\u001b/gN38\u001c%jCH~\u000b<%(";
        objectArray[67] = "1+,+:pt zfV\u03db\u000b}i$?q`=`\"1\n5<s(=qs+jgV";
        objectArray[68] = "c~(\u000fM\u0017&u~B!\u019bY{f\u0013\u0010\u0015bwsEA";
        objectArray[69] = "c4\fgUSl;Qae\u00061.=;_\u0014';]:\f\u001b5R\u0003?\u0018\u001252\u0002l\u0017\u0000\\";
        objectArray[70] = "d.\u000470O$'\u00029KE#\u000b\u001d1$@5;z`6G*<\u0001&!^eW";
        objectArray[71] = "p\u0013#)M|\u007f\u001c~/}+)\th:&+3u\"3L>+Nw)\u00039O";
        objectArray[72] = "\u0011Z<8<-P[\u007f5E5AU\"\"(O\u0012\n8',/\u0013Y75EqQS77>7FJx\\";
        objectArray[73] = "\u0011)\u00120z_KyF+\u0007\u03fbz\u007fJ<nN\u0016%\u001ahu";
        objectArray[74] = "iu\u00180\u001a.ux\u0019,+,j`i W.h{X8+/|e\u001b)E|?\u007fBI";
        objectArray[75] = "Gj.gj\u007fVbsb\u001bf]wuyre'z*.tj\u001c`t~|\u0001";
        objectArray[76] = "w'+h`1~/8d\u0005o\u0011.z~>si&/+4Crv%!5;z#p+\u0005";
        Object[] objectArray2 = objectArray;
        objectArray[77] = "n\u0016\u001cI\u007f(1\u001c\u001a3/xp2KV*xv\f&\u000e*lh\u000eDO+/ew";
    }

    private static Class calcClass_893(long l, long l2) {
        Class<?> clazz = null;
        int n = BindlistHudElement.calcInt_1240(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BindlistHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2679(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2680(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2681(long l, long l2) {
        int n = BindlistHudElement.calcInt_1240(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BindlistHudElement.calcClass_893(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BindlistHudElement.calcClass_893(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BindlistHudElement.calcField_2679(clazz3, string2, clazz2)) != null) {
                    BindlistHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BindlistHudElement.calcField_2680(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BindlistHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BindlistHudElement.calcClass_893(617414468209750L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2679(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2680(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2681(long l, long l2) {
        int n = BindlistHudElement.calcInt_1240(l, l2);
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
                clazz3 = BindlistHudElement.calcClass_893(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BindlistHudElement.calcClass_893(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BindlistHudElement.calcMethod_2679(clazz, string, clazz2, n2, classArray2)) != null) {
                        BindlistHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BindlistHudElement.calcClass_893(617414468209750L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BindlistHudElement.calcMethod_2680(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BindlistHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BindlistHudElement.calcClass_893(617414468209750L, 0L);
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

    private static MethodHandle calcMethodHandle_893(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == '\u00cd' || c == '\u00a5' || c == 'b') {
                field = BindlistHudElement.calcField_2681(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BindlistHudElement.calcMethod_2681(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'r' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1250(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BindlistHudElement.calcMethodHandle_893(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1426(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BindlistHudElement.class, "calcObject_1249", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BindlistHudElement.class, "calcObject_1250", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

