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
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.Scaffold;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.StringBufferUtil3;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class WindowViewHandlerBaseUtil2
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setStringBufferUtil3(StringBufferUtil3 var1_2) {
        block16: {
            block15: {
                block13: {
                    block14: {
                        var2_3 = WindowViewHandlerBaseUtil2.longValue ^ 28291258490665L;
                        var4_4 = FastBreak.getStringArray_12();
                        var5_5 = this;
                        var6_6 = var1_2;
                        this = var6_6.getclass_2680();
                        v0 /* !! */  = this;
                        if (var4_4 != null) {
                            var9_7 = v0 /* !! */ ;
                            var16_8 = Globals.Minecraft;
                            var20_9 = var1_2.getclass_2338();
                            var19_10 = var16_8.level;
                            var12_11 = ((Level)var19_10).method_8320(var20_9);
                            if (((BlockBehaviour.class_4971)var9_7).method_26204() == ((BlockBehaviour.class_4971)var12_11).method_26204()) {
                                return;
                            }
                            v0 /* !! */  = this;
                        }
                        var15_12 = v0 /* !! */ ;
                        v1 = var0_1 = ((BlockBehaviour.class_4971)var15_12).method_26215();
                        if (var4_4 != null) {
                            if (v1 != 0) {
                                v1 = ((Boolean)var5_5.booleanSetting.getValue()).booleanValue();
                                if (var4_4 != null) {
                                    if (v1 == 0) {
                                        return;
                                    } else {
                                        ** GOTO lbl-1000
                                    }
                                }
                            } else lbl-1000:
                            // 3 sources

                            {
                                v1 = var0_1;
                            }
                        }
                        if (var4_4 == null) break block13;
                        if (v1 != 0) break block14;
                        v1 = (int)((Boolean)var5_5.booleanSetting_1.getValue()).booleanValue();
                        if (var4_4 != null) {
                            if (v1 == 0) {
                                return;
                            } else {
                                ** GOTO lbl33
                            }
                        }
                        break block13;
                    }
                    v2 = var1_2;
                    if (var4_4 == null) break block15;
                    v1 = v2.getInt_33();
                }
                if (v1 != (int)WindowViewHandlerBaseUtil2.longValue_1) break block16;
                v2 = var1_2;
            }
            v2.setCancelled(5 >> 2);
        }
    }

    public WindowViewHandlerBaseUtil2() {
        long l = longValue ^ 0x44ED6075461EL;
        long cfr_ignored_0 = 0x4AB3714D440974FAL ^ l;
        long cfr_ignored_1 = 0x14C5EE31CA8E324AL ^ l;
        super("NoGlitchBlocks", "Prevents client-side ghost blocks", ModuleCategory.WORLD);
        WindowViewHandlerBaseUtil2 windowViewHandlerBaseUtil2 = this;
        long cfr_ignored_2 = 0x2E5DE3E249E3C90L ^ l;
        this.booleanSetting_1 = new BooleanSetting("Place", (3 & 5) != 0);
        WindowViewHandlerBaseUtil2 windowViewHandlerBaseUtil22 = this;
        long cfr_ignored_3 = 0x50676B48D891B644L ^ l;
        this.booleanSetting = new BooleanSetting("Break", (4 ^ 5) != 0);
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.booleanSetting_1;
        settingArray[3 >> 1] = this.booleanSetting;
        this.registerSettings(settingArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isListening() {
        long l = longValue ^ 0x7E48286774EDL;
        String[] stringArray = FastBreak.getStringArray_12();
        boolean bl = super.isListening();
        if (stringArray == null) return bl;
        if (!bl) return false;
        bl = Globals.Minecraft.method_1542();
        if (stringArray == null) return bl;
        if (bl) return false;
        bl = Scaffold.scaffold.isToggled();
        if (stringArray == null) return bl;
        if (bl) return false;
        return (2 ^ 3) != 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    WindowViewHandlerBaseUtil2.longValue = VectorUtil.calcUtil3_2(-581564579451157706L, -5487635282987608830L, MethodHandles.lookup().lookupClass()).calcLong_10(196731789896778L);
                    WindowViewHandlerBaseUtil2.listOfObject = new Object[51];
                    WindowViewHandlerBaseUtil2.listOfString_2 = new String[51];
                    WindowViewHandlerBaseUtil2.doVoid_847();
                    WindowViewHandlerBaseUtil2.map = new HashMap<K, V>(13);
                    var5 = WindowViewHandlerBaseUtil2.longValue ^ 127447131216500L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[4];
                    var12_4 = 0;
                    var11_5 = "\u00bd\u0093x\u0091\u00adENZ\u00d3Tx\u00cf\u00f8\u00ed{r\u00d4\u00c3\u0085H\u00a0]\u0015\u00ba\u00f7\u007f\u00bah\t\u00b6\u0013\u0090@$\u007f\u00b7\u00f1H\u00fbm\u00f0z\u00c9\u001b\u00f6\u00c0\u00e6\n\u00f9h\u00de\u009d.\u00e9\u0016\u001f\u0085\u00d1\u00b8\u00e5S\u009d\u00da\u00ea#\u00b62*\u00f0\u00c1\u00cd\u00dd7q\u0005\u00c3\u00e4\u00b4\u00f6\u00e0\u0088\u009b|\u00d4T\u0093\u000e\u000b\u00dfYo8\u00ea\u0097SEd";
                    var13_6 = "\u00bd\u0093x\u0091\u00adENZ\u00d3Tx\u00cf\u00f8\u00ed{r\u00d4\u00c3\u0085H\u00a0]\u0015\u00ba\u00f7\u007f\u00bah\t\u00b6\u0013\u0090@$\u007f\u00b7\u00f1H\u00fbm\u00f0z\u00c9\u001b\u00f6\u00c0\u00e6\n\u00f9h\u00de\u009d.\u00e9\u0016\u001f\u0085\u00d1\u00b8\u00e5S\u009d\u00da\u00ea#\u00b62*\u00f0\u00c1\u00cd\u00dd7q\u0005\u00c3\u00e4\u00b4\u00f6\u00e0\u0088\u009b|\u00d4T\u0093\u000e\u000b\u00dfYo8\u00ea\u0097SEd".length();
                    var10_7 = 32;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = WindowViewHandlerBaseUtil2.calcString_822(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u00e2\u0006\u00b0\u00b5\u0094\b\u0017\u0013\u00f7\u0001\u00a2\u00e1\u00c1\u0010\u00fd\u0090\u0010\u00e9G-=\u00e8\u00e5\u000f,\u00f5\u0086r\u0014\u00f2\u00a9r\u00d8";
                        var13_6 = "\u00e2\u0006\u00b0\u00b5\u0094\b\u0017\u0013\u00f7\u0001\u00a2\u00e1\u00c1\u0010\u00fd\u0090\u0010\u00e9G-=\u00e8\u00e5\u000f,\u00f5\u0086r\u0014\u00f2\u00a9r\u00d8".length();
                        var10_7 = 16;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = WindowViewHandlerBaseUtil2.calcString_822(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            WindowViewHandlerBaseUtil2.listOfString = var14_3;
            WindowViewHandlerBaseUtil2.listOfString_1 = new String[4];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -1644407735158568499L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        WindowViewHandlerBaseUtil2.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        WindowViewHandlerBaseUtil2.listOfString[2] = "\u00fd\u0086\u00be2yl\u00ad\u00ad";
        WindowViewHandlerBaseUtil2.listOfString_2[6] = "java/lang/Boolean";
        WindowViewHandlerBaseUtil2.listOfString_2[14] = "java/lang/Integer";
        WindowViewHandlerBaseUtil2.listOfString_2[21] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_398(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_822(byte[] byArray) {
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

    private static String calcString_823(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6EEE;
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
            WindowViewHandlerBaseUtil2.listOfString_1[n2] = WindowViewHandlerBaseUtil2.calcString_822(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1042(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WindowViewHandlerBaseUtil2.calcString_823(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1184(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1034(long l, long l2) {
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
            case 1 -> 5;
            case 2 -> 52;
            case 3 -> 45;
            case 4 -> 17;
            case 5 -> 0;
            case 6 -> 44;
            case 7 -> 3;
            case 8 -> 32;
            case 9 -> 48;
            case 10 -> 34;
            case 11 -> 30;
            case 12 -> 33;
            case 13 -> 36;
            case 14 -> 11;
            case 15 -> 38;
            case 16 -> 2;
            case 17 -> 6;
            case 18 -> 28;
            case 19 -> 56;
            case 20 -> 63;
            case 21 -> 25;
            case 22 -> 27;
            case 23 -> 57;
            case 24 -> 8;
            case 25 -> 23;
            case 26 -> 53;
            case 27 -> 10;
            case 28 -> 50;
            case 29 -> 9;
            case 30 -> 31;
            case 31 -> 51;
            case 32 -> 20;
            case 33 -> 61;
            case 34 -> 18;
            case 35 -> 47;
            case 36 -> 60;
            case 37 -> 41;
            case 38 -> 21;
            case 39 -> 26;
            case 40 -> 46;
            case 41 -> 40;
            case 42 -> 12;
            case 43 -> 16;
            case 44 -> 54;
            case 45 -> 4;
            case 46 -> 22;
            case 47 -> 29;
            case 48 -> 62;
            case 49 -> 15;
            case 50 -> 39;
            case 51 -> 13;
            case 52 -> 58;
            case 53 -> 1;
            case 54 -> 35;
            case 55 -> 7;
            case 56 -> 14;
            case 57 -> 43;
            case 58 -> 55;
            case 59 -> 59;
            case 60 -> 37;
            case 61 -> 24;
            case 62 -> 42;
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
        WindowViewHandlerBaseUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_847() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "s:\u0001_[_o \u0003\u0003AK\u007f#H\u0012ECy&\u0012_@Gl$H\u01e1";
        objectArray[1] = "~\r\u001a\u0000@\u0011\u000b-\u0011\u000fQ^v5\u0002\bX\u0017\u001e";
        objectArray[2] = ")\b\\?8&5\u0012^c\"2%\u0011\u0015r&:#\u0014O?#>6\u0016\u0015\u04e2";
        objectArray[3] = "M\b'\u001cWAQ\u0012%@MUA\u0011nQI]G\u00144\u001cLYR\u0016n\u043c";
        objectArray[4] = "#\bh=o\u0019#\b\u007fac\u00169C\u007f\u007fc\u0003>2-&3";
        objectArray[5] = "S\"\bJ+>O8\n\u00161*_;A\u00075\"Y>\u001bJ8;U~\t\u00018?I\"\nJ4$X%\u0003\u0001w\u001fS7\b\b<*^<\n)6/I<\n";
        objectArray[6] = Boolean.TYPE;
        WindowViewHandlerBaseUtil2.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "l\rcy\b-l\rt%\u0004\"vFt;\u00047q7$fU";
        objectArray[8] = "\u0003GPX\u000bt\u001f]R\u0004\u0011`\u000f^\u0019\u0015\u0015h\t[CX\u0018q\u0005\u001bp\u001a\u0016c\rYD";
        objectArray[9] = "SI\u001fU\\SSI\b\tP\\I\u0002\b\u0017PINs]H\t";
        objectArray[10] = "ur:73\u0012ur-k?\u001do9-u?\bhH|*mC";
        objectArray[11] = "\u0005I^\u0019gY\u0005IIEkV\u001f\u0002I[kC\u0018s\u0018\u00012\u0000";
        objectArray[12] = "yO^?}1eU\\cg%uV\u0017r`6s\u0013Jt{0\u007fS^?M+yQ\\pa\u0017sIMxa#";
        objectArray[13] = "CU\u0011|.\u0011_O\u0013 4\u0005OLX10\rII\u0002|5\t\\KX7*\u0001BS\u0005|;\u0005ABX\u0526";
        objectArray[14] = Integer.TYPE;
        WindowViewHandlerBaseUtil2.listOfString_2[14] = "java/lang/Integer";
        objectArray[15] = "-\u000bn`@O1\u0011l<Z[!\u0012'-]H'Wz+FN+\u0017n`a_6\r` U";
        objectArray[16] = "\u0007\u0016,9G(\f\u0019=v&&\u0007\u00129,";
        objectArray[17] = "T\u001a_5e{T\u001aHiitNQHwiaI \u0019)<*";
        objectArray[18] = "\u0000A\b_\u000e4\u001c[\n\u0003\u0014 \fXA\u0012\u0010(\n]\u001b_\u0015,\u001f_A\u0014\n$\u0001G\u001c_\u001b \u0002VA\u009d";
        objectArray[19] = ">Y4zf%5V%5\n&;T'z&";
        objectArray[20] = "<5@/OY /BsUM0,\tbR^6iBwXB'iSxMI}\u0002QdSX\u0010&IbX@?&EmX";
        objectArray[21] = Void.TYPE;
        WindowViewHandlerBaseUtil2.listOfString_2[21] = "java/lang/Void";
        objectArray[22] = "M\u0001}R[tQ\u001b\u007f\u000eA`A\u00184\u001fEhG\u001dnRHqK]o\u0015\u0007vK\u001d~\u0013^/u\u001at\u0018Fvt\u001a\u007f\u000ba`L\u0017v\u0019[CC\u0000\u007f";
        objectArray[23] = "@J:\u0014\u001a>KE+[g&XB\"\u0012";
        objectArray[24] = "\u000f\u001c6@1B\u0013\u00064\u001c+V\u0003\u0005\u007f\r/^\u0005\u0000%@\"G\t@7\u000b\"C\u0015\u001c4@.X\u0004\u001b=\u000bmz\u000f\n$\u0002&t\u0001\u001a4\t,E\u0019";
        objectArray[25] = "0:\"V4s,  \n.g<#k\u001b*o:&1V'v6f#\u001d'r*: V+i;=)\u001dhK0,0\u0014#";
        objectArray[26] = "_\u0015\u0018.wuv,\u00044u)l8\u00147>8k+\u0012rc>p-\u001e2wuW<\u0003(y5cb";
        objectArray[27] = "]\u00036M\n=A\u00194\u0011\u0010)Q\u001a\u007f\u0000\u0014!W\u001f%M\u0011%B\u001d\u007f\u011f";
        objectArray[28] = "\u0017\u0017\u0007b3iH\u0016YmRsD\u0010\u0004:>A\u0019W^eR)GP],-zBS\n]mj\u0013\u0015\u0015`.gR\u0015d";
        objectArray[29] = "\u0000V\u0014rV=\u001b\u001bJ\f\u0295B^\u0005DwS{\u001d\u0002G3-";
        objectArray[30] = "`~=\u0012.\u001f;\u007f-\u0003S\u0558Z.4\u0002n\u0006'p(\b\"";
        objectArray[31] = "V\u0003lW\u0006#\r\u0002|F{\u0108lSeGF:\u0011\ryM\n";
        objectArray[32] = "@YO\u0010&L\t\u0004[\u0014B\u0297q\u0004S\u000f+\u0003\u0011^E\n}<";
        objectArray[33] = "w,$\u001bL3\"2xF}es,\u001b\u0016\u0019wsP/\u0006\u0005vwm8\u0004\u0017w\u001e";
        objectArray[34] = "2M\u0010,`Zq@Q,\u0011\u0002`MJ2}07\u000f\u0010m-gf\\[>aYn\u0001V)\u0011";
        objectArray[35] = "7[[ix\u007f*S\twAc2TMd\u0006s[\f\u0000j>}?@[t-\u001d7[[ix\u007f*S\twA";
        objectArray[36] = "\u001d\niBt\rTW}F\u0010\u01c4,Yy\u001bi\f\u0011\u001atZi}";
        objectArray[37] = "UqDW\r'@d\u001b\u00023`;bE\u0002JpJtE\u000e\bLTmI\u0017\u000f=BmEU3";
        objectArray[38] = ",L-5mUoAl5\u001c\r~Lw+p?)\u000e-u!h/\u0000t3|\fc[j \u001c";
        objectArray[39] = "\u0003e\u0016$$\u000f\u0014\"G.I\u034ch$\u0011jpF\u0017w\u0014i'7";
        objectArray[40] = "]ri\u0004F}\u0003ky\u0011x(\u0000`a\u0013/\u007f_=:\u007fF=\u00022d\u0000\u0019<\\=";
        objectArray[41] = "Q-\u0016\u000fFvU%\u0014\u000f|XvO,!|g\tk\nW\rc\u0001i\n";
        objectArray[42] = "\u0019\u001e>[c\u001c\u0004\u0016lEZ\u0014\u0012\u00121V3\u0018+\u001c1F7~IE6D:\u001a\u0005\u001e(WZ";
        objectArray[43] = "\u000b\u001f\tm$>P\u0011\u0002a@\u049e2H\u0007n#:R\u0013\te/";
        objectArray[44] = "\u001e/[?D=E.K.9&$t\u0018!\\1Bp[2\u0005O\u001fwA%G)\u001b4R|9";
        objectArray[45] = "}wP~ozxpBoT{p`[}(lgTWz(`{`A\u00065:mn\u0007}>{fc:k1=rtWih>,\u000f";
        objectArray[46] = ")u;u^?\u007f/,r= n\u0011&yR%x!A*\r\"j-%fV<yM";
        objectArray[47] = "\u0016P\u001a^\u001czHI\nK\"$GS\u0016BN\u0016\u0013\u0012J\u001f\"}\u001aL\tEF1AR\u001a%";
        objectArray[48] = "oUT\u0016|bz\u0005QIBco\u0012x\u0018$so\nW\u001c.\u0018>^P\u000e\"|r\u0005N\u001dBugR\\\n/w>Q\u0002q";
        objectArray[49] = "\u000f\u001c{Ra\u0019\u0017\b:W\u000e\u0140n\nf^wU\u001f\u001cfR5i\u0001\u0005jK2\u0018\u0017\u0005f\t\u000e";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "YyqN\n8\u00008a@s!\fC#\u0001\u001f?Yx}\u0018\u000f*";
    }

    private static Class calcClass_752(long l, long l2) {
        Class<?> clazz = null;
        int n = WindowViewHandlerBaseUtil2.calcInt_1034(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WindowViewHandlerBaseUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2256(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2257(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2258(long l, long l2) {
        int n = WindowViewHandlerBaseUtil2.calcInt_1034(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowViewHandlerBaseUtil2.calcClass_752(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowViewHandlerBaseUtil2.calcClass_752(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowViewHandlerBaseUtil2.calcField_2256(clazz3, string2, clazz2)) != null) {
                    WindowViewHandlerBaseUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowViewHandlerBaseUtil2.calcField_2257(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowViewHandlerBaseUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowViewHandlerBaseUtil2.calcClass_752(1192531226232810L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2256(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2257(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2258(long l, long l2) {
        int n = WindowViewHandlerBaseUtil2.calcInt_1034(l, l2);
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
                clazz3 = WindowViewHandlerBaseUtil2.calcClass_752(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowViewHandlerBaseUtil2.calcClass_752(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowViewHandlerBaseUtil2.calcMethod_2256(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowViewHandlerBaseUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowViewHandlerBaseUtil2.calcClass_752(1192531226232810L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowViewHandlerBaseUtil2.calcMethod_2257(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowViewHandlerBaseUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowViewHandlerBaseUtil2.calcClass_752(1192531226232810L, 0L);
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

    private static MethodHandle calcMethodHandle_752(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'O' || c == '\u00ba' || c == '\u00ed' || c == 'g') {
                field = WindowViewHandlerBaseUtil2.calcField_2258(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ba' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ed' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WindowViewHandlerBaseUtil2.calcMethod_2258(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1043(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WindowViewHandlerBaseUtil2.calcMethodHandle_752(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1185(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WindowViewHandlerBaseUtil2.class, "calcObject_1042", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WindowViewHandlerBaseUtil2.class, "calcObject_1043", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

