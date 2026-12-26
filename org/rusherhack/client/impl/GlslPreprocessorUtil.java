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
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import com.mojang.blaze3d.preprocessor.GlslPreprocessor;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.RenderPipelineUtil;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class GlslPreprocessorUtil
extends GlslPreprocessor {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public GlslPreprocessorUtil(RenderPipelineUtil object) {
        GlslPreprocessorUtil glslPreprocessorUtil = object2;
        Object object2 = object;
        object = glslPreprocessorUtil;
    }

    public List<String> method_34229(String object) {
        block4: {
            long l = longValue ^ 0x5BADCB7650EL;
            Setting[] settingArray = SettingUtil.getSettingArray_22();
            GlslPreprocessorUtil glslPreprocessorUtil = object2;
            Object object2 = object;
            object = glslPreprocessorUtil;
            object2 = super.method_34229((String)object2);
            int n = object2.size();
            int n2 = 3 & 5;
            if (settingArray != null) {
                if (n == n2) {
                    object2 = new ArrayList<String>(((String)object2.getFirst()).lines().toList());
                }
                n2 = 0;
                n = 0;
            }
            int n3 = n2;
            while (n < object2.size()) {
                long cfr_ignored_0 = 0x6E3D0BBFD1B0C9BBL ^ l;
                String string = ((String)object2.get(n3)).replaceAll("\\s+", " ");
                long cfr_ignored_1 = 0x1ED7788E3706F17CL ^ l;
                long cfr_ignored_2 = 0x28EB19E5F3EF6B59L ^ l;
                long cfr_ignored_3 = 0x22D2E2242CF869BEL ^ l;
                object2.set(n3++, string.replace("uniform float time;", "").replace("uniform vec2 resolution;", "").replace("uniform vec2 mouse;", ""));
                if (settingArray != null) {
                    n = n3;
                    continue;
                }
                break block4;
            }
            Object object3 = object2;
            Object object4 = object2;
            long cfr_ignored_4 = 0x660DF06EC2896E53L ^ l;
            object4.add(4 ^ 5, "layout(std140) uniform MainMenuUniforms {");
            long cfr_ignored_5 = 0x36C75909D28CC2E4L ^ l;
            object4.add(2, "    float time;");
            long cfr_ignored_6 = 0x4585C00BD3AB0038L ^ l;
            object3.add(3, "    vec2 resolution;");
            long cfr_ignored_7 = 0x3AFA4B0B489C17B2L ^ l;
            object3.add(4, "    vec2 mouse;");
            long cfr_ignored_8 = 0x195DD37F5D110135L ^ l;
            object2.add(5, "};");
        }
        return Collections.singletonList(String.join((CharSequence)"\n", (Iterable<? extends CharSequence>)object2));
    }

    public String method_34233(boolean bl, String object) {
        GlslPreprocessorUtil glslPreprocessorUtil = object2;
        Object object2 = object;
        object = glslPreprocessorUtil;
        return "";
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                GlslPreprocessorUtil.longValue = VectorUtil.calcUtil3_2(-4858620478966992393L, -2597955363863155932L, MethodHandles.lookup().lookupClass()).calcLong_10(152036277582414L);
                GlslPreprocessorUtil.listOfObject = new Object[28];
                GlslPreprocessorUtil.listOfString_2 = new String[28];
                GlslPreprocessorUtil.doVoid_733();
                GlslPreprocessorUtil.map = new HashMap<K, V>(13);
                var0 = GlslPreprocessorUtil.longValue ^ 59377607060730L;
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
                var9_3 = new String[9];
                var7_4 = 0;
                var6_5 = "\u00a0\u0092\u00bc\u0099\u00d1!>\u00af+\t)J\u001b\u001ch\u00ab\u0010\u00f2\u00b5\u00f0k\u00912\u00ac\u00b8H]B\u00b2\u00a5\f\u00b5\u0089(T}J{\u00e3?GZ:\u0081\u009d\u00f2nxN\u008d\u00a8[\u00ee$3\u001c\u00df \u00c9\u0098\u00b7\u00f8\u00ef\u008d\u00cf\u0095\u00df\u0087C\u00d8\u00dc\u0006\u009a$H\u00a5\u0003\u001b\u00d9\u00f0O\u00c3\u00e7\u00df\u008a\u0081(*\u00d0<v\u0016f*\u00de\u000b\u00e7[\u001c\u00eb+\u00cd\u00ae\u00ce\u00b0%\u009f\u00ba\u00a1o\u0012\u00ae\u00fdr\u00d5`\u00d5\u00bb\u00b8\u0007`C07\u00e6 \u00f3\u00bf\u0089[\u00efQ\u00b0|0\u0012>U\u00c2Wa\u009c\u0000\u001e \u00e2%8\u00e1J>\u000b:\u0011^:LGI\u0006\u00a7\u009c*\u0019\u00e2\u000f\u009e\u0082\u0013\u00f74\u0085\u00c6h\u0013B\u0082\u00d98\u0014p\u00d5l\u00f9{\u008d\u00ff\u00c9\u0000\u00f3\u00c7\u00a3\u0001\u00b2\u00b0S\u00be\u00df\u0016\u00df8/\u00ff\u008d \u00f6\u00d6\u0017\u00bb\u00ba#\u0010\u009b\u00e2FK\u00cd\u00b1[S\u00ec\u00b0\u008f3\u0016\u00bc\u009d>\u0088\u0000{\u0018\u008e\u000b+8W(\u00dcy\u0098\u000b\u00c9G\u00dd%\u000br\u009500\u00c5A\u009aRc\u008dd/\u00fc\u00f3H\u00ab\u001b\u00db\u00d2\u008a\u0097\u00cb\u00cah\u00e9\u00bd\u009dV\u00c7*\u0001";
                var8_6 = "\u00a0\u0092\u00bc\u0099\u00d1!>\u00af+\t)J\u001b\u001ch\u00ab\u0010\u00f2\u00b5\u00f0k\u00912\u00ac\u00b8H]B\u00b2\u00a5\f\u00b5\u0089(T}J{\u00e3?GZ:\u0081\u009d\u00f2nxN\u008d\u00a8[\u00ee$3\u001c\u00df \u00c9\u0098\u00b7\u00f8\u00ef\u008d\u00cf\u0095\u00df\u0087C\u00d8\u00dc\u0006\u009a$H\u00a5\u0003\u001b\u00d9\u00f0O\u00c3\u00e7\u00df\u008a\u0081(*\u00d0<v\u0016f*\u00de\u000b\u00e7[\u001c\u00eb+\u00cd\u00ae\u00ce\u00b0%\u009f\u00ba\u00a1o\u0012\u00ae\u00fdr\u00d5`\u00d5\u00bb\u00b8\u0007`C07\u00e6 \u00f3\u00bf\u0089[\u00efQ\u00b0|0\u0012>U\u00c2Wa\u009c\u0000\u001e \u00e2%8\u00e1J>\u000b:\u0011^:LGI\u0006\u00a7\u009c*\u0019\u00e2\u000f\u009e\u0082\u0013\u00f74\u0085\u00c6h\u0013B\u0082\u00d98\u0014p\u00d5l\u00f9{\u008d\u00ff\u00c9\u0000\u00f3\u00c7\u00a3\u0001\u00b2\u00b0S\u00be\u00df\u0016\u00df8/\u00ff\u008d \u00f6\u00d6\u0017\u00bb\u00ba#\u0010\u009b\u00e2FK\u00cd\u00b1[S\u00ec\u00b0\u008f3\u0016\u00bc\u009d>\u0088\u0000{\u0018\u008e\u000b+8W(\u00dcy\u0098\u000b\u00c9G\u00dd%\u000br\u009500\u00c5A\u009aRc\u008dd/\u00fc\u00f3H\u00ab\u001b\u00db\u00d2\u008a\u0097\u00cb\u00cah\u00e9\u00bd\u009dV\u00c7*\u0001".length();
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
                    var9_3[var7_4++] = GlslPreprocessorUtil.calcString_673(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00dd\u0015DL\u00b6\u0096\u0004q\u0094\u00ba\u00a3\u00cf\u00df\u00b9\u00e5\u0013\u00c0\u00f5\u0080\u0007\u00ba\u0090\u0087C\u00d6\u00b02K\u008ej\u0086\u00f6\u0001e#s\u0017q\u00ff\u00c9\u0007\u00a2K0v\u00da\t9\u0018asr\u00a2C\u00d3\u00fc\u00f1\u00a4\u00a5ldN^6KKW;\u00cbdJ\u007fc";
                    var8_6 = "\u00dd\u0015DL\u00b6\u0096\u0004q\u0094\u00ba\u00a3\u00cf\u00df\u00b9\u00e5\u0013\u00c0\u00f5\u0080\u0007\u00ba\u0090\u0087C\u00d6\u00b02K\u008ej\u0086\u00f6\u0001e#s\u0017q\u00ff\u00c9\u0007\u00a2K0v\u00da\t9\u0018asr\u00a2C\u00d3\u00fc\u00f1\u00a4\u00a5ldN^6KKW;\u00cbdJ\u007fc".length();
                    var5_7 = 48;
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
                    var9_3[var7_4++] = GlslPreprocessorUtil.calcString_673(var10_9).intern();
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
        GlslPreprocessorUtil.listOfString = var9_3;
        GlslPreprocessorUtil.listOfString_1 = new String[9];
        GlslPreprocessorUtil.listOfString[0] = "\u00a4\u00e9\u00ca\u00cf\u00c4:\u00d7y";
        GlslPreprocessorUtil.listOfString[5] = "6\u00e1\u00df\u00c3\u009eB ?&\u00c3\u00ca\u00bfSao\u00c4";
        GlslPreprocessorUtil.listOfString_2[3] = "java/lang/Integer";
        GlslPreprocessorUtil.listOfString_2[5] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_341(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_673(byte[] byArray) {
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

    private static String calcString_674(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xEBF;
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
            GlslPreprocessorUtil.listOfString_1[n2] = GlslPreprocessorUtil.calcString_673(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_885(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = GlslPreprocessorUtil.calcString_674(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1001(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_885(long l, long l2) {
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
            case 1 -> 44;
            case 2 -> 53;
            case 3 -> 10;
            case 4 -> 2;
            case 5 -> 21;
            case 6 -> 51;
            case 7 -> 16;
            case 8 -> 18;
            case 9 -> 31;
            case 10 -> 50;
            case 11 -> 46;
            case 12 -> 7;
            case 13 -> 48;
            case 14 -> 54;
            case 15 -> 22;
            case 16 -> 14;
            case 17 -> 19;
            case 18 -> 17;
            case 19 -> 35;
            case 20 -> 38;
            case 21 -> 8;
            case 22 -> 26;
            case 23 -> 12;
            case 24 -> 36;
            case 25 -> 58;
            case 26 -> 25;
            case 27 -> 11;
            case 28 -> 34;
            case 29 -> 55;
            case 30 -> 28;
            case 31 -> 29;
            case 32 -> 60;
            case 33 -> 39;
            case 34 -> 40;
            case 35 -> 20;
            case 36 -> 27;
            case 37 -> 3;
            case 38 -> 56;
            case 39 -> 32;
            case 40 -> 45;
            case 41 -> 9;
            case 42 -> 0;
            case 43 -> 30;
            case 44 -> 62;
            case 45 -> 61;
            case 46 -> 52;
            case 47 -> 41;
            case 48 -> 13;
            case 49 -> 42;
            case 50 -> 4;
            case 51 -> 1;
            case 52 -> 23;
            case 53 -> 63;
            case 54 -> 43;
            case 55 -> 57;
            case 56 -> 6;
            case 57 -> 5;
            case 58 -> 47;
            case 59 -> 15;
            case 60 -> 49;
            case 61 -> 33;
            case 62 -> 24;
            default -> 59;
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
        GlslPreprocessorUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_733() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0006`*TlL\u001az(\bvX\nyc\u0019qK\f<8\u000ewU\u001a<\u001d\u001bwK";
        objectArray[1] = ".Gp6Y\u0011%Hay$\t6Oh0";
        objectArray[2] = "\\LplWSBDj#5OEY";
        objectArray[3] = Integer.TYPE;
        GlslPreprocessorUtil.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "\\J}AN)WEl\u000e/'\\NhT";
        objectArray[5] = Void.TYPE;
        GlslPreprocessorUtil.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "a\u0001v;XK}\u001btgB_m\u0018?vFWk\u001de;CS~\u001f?\u02bb";
        objectArray[7] = "KF\u0010sbLKF\u0007/nCQ\r\u00071nVV|Uh>";
        objectArray[8] = "`1,\u001fs}~96P.|x5;\u0013s[~\"?\u001f0";
        objectArray[9] = "Ks`2$zWibn>nGj)\u007f:fAos2?bTm)\u0245";
        objectArray[10] = "<\u0013l8\u0005>\u0015*p\"\u0007b\u000f>`!Ls\b-fd\u0011u\u0013+j$\u0005>4:w>\u000b~\u0000d";
        objectArray[11] = "3'(\u0006\u0006\r-/2Ik\u00175*;\u0004\\\u00116(-";
        objectArray[12] = "1Y6@\u0003d:V'\u000fn`:J\u0013D\\}>V#D";
        objectArray[13] = "&q\n=D\u0014-~\u001br#\f)b\u001d>\u0006\u001d";
        objectArray[14] = "@RaEd+I\u001c9zu\u0011\u001eHwB;|ME7\u001eY(MS>\u00184{@\u0013bz";
        objectArray[15] = "3/X\r\u0007#m.K\u001ev2f;%M\u000efd&_F\u001b*eW\u001f\f\ta6+Y\u0006\t2\nk\u001c\u0014N*r1E\u000f\u0015[";
        objectArray[16] = "d.Cr|\u001c8#I3\u0018\u0004X{Gqf\u001c`)Z+amd9\u00060iU6$\\7\u0018";
        objectArray[17] = "\u0015yR\u001b&mFt\u0012GDdMuNXD=J}E@ ;I}\u001a#";
        objectArray[18] = "TPQ&-u\nQB5\\v\fZA\\fuPF]&m`\u001cG,";
        objectArray[19] = "ls\u0016T9@?~V\b[W8a\u0003\u00050@\u001c}\u0003lbG$!\u0005\u00011Jd}gU1\\m{\n\u0006<\u001c1\u0019^\u0006*\u00157t\r\u000bjIU";
        objectArray[20] = "\u001a_\u001bPX{ER\u000eJg\u029c$\u0001\u0014W\u000e!I\u0003\u0001MV\u001f";
        objectArray[21] = "%j$K\u0006b{k7Xwuqn\u0017P\ra`\u0012cJ\b  n%@\bs\u001c";
        objectArray[22] = "6t<]?)hu/NN>bpA\u001d6la};\u0016# `\f{\\1k3p=V18\u000f";
        objectArray[23] = "hVgB\r\u00006WtQ|\u0003<R\u001a\u0002\u0004E?_`\t\u0011\t>. C\u0003BmRfI\u0003\u0011Q\u0014aGFD-RkG\u0015x";
        objectArray[24] = "`-l~IW2hzp1G>7q~\\@87Z{J@_kee\u000b\u0000#-oeX<f)c`@D8(ps1";
        objectArray[25] = "\u0010mo\b;\u0013C`/TY\u0004D\u007fzY2\u0013)7tZ+FW?tP!~\u0019mtBa\u0000\u0011m~HYGCv&R4\u0014N6z0";
        objectArray[26] = "\u0011ITk?jBD\u00147]eOBCSmmBQ\u001d-emH[%b0<W\u001cB6dxC#\u001c9,?JNO4lc(";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "gk \u0019\u001a\u0017ah Fy\u000f=I/\u0004\u0005scu3\u0005\b\u000b=t \u0016y";
    }

    private static Class calcClass_650(long l, long l2) {
        Class<?> clazz = null;
        int n = GlslPreprocessorUtil.calcInt_885(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            GlslPreprocessorUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1950(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1951(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1952(long l, long l2) {
        int n = GlslPreprocessorUtil.calcInt_885(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = GlslPreprocessorUtil.calcClass_650(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlslPreprocessorUtil.calcClass_650(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlslPreprocessorUtil.calcField_1950(clazz3, string2, clazz2)) != null) {
                    GlslPreprocessorUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlslPreprocessorUtil.calcField_1951(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlslPreprocessorUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlslPreprocessorUtil.calcClass_650(284623289533162L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1950(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1951(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1952(long l, long l2) {
        int n = GlslPreprocessorUtil.calcInt_885(l, l2);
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
                clazz3 = GlslPreprocessorUtil.calcClass_650(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlslPreprocessorUtil.calcClass_650(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlslPreprocessorUtil.calcMethod_1950(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlslPreprocessorUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlslPreprocessorUtil.calcClass_650(284623289533162L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlslPreprocessorUtil.calcMethod_1951(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlslPreprocessorUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlslPreprocessorUtil.calcClass_650(284623289533162L, 0L);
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

    private static MethodHandle calcMethodHandle_650(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'A' || c == 'U' || c == '\u00c4' || c == 'C') {
                field = GlslPreprocessorUtil.calcField_1952(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = GlslPreprocessorUtil.calcMethod_1952(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_886(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = GlslPreprocessorUtil.calcMethodHandle_650(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1002(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GlslPreprocessorUtil.class, "calcObject_885", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GlslPreprocessorUtil.class, "calcObject_886", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

