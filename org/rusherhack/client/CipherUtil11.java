/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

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
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.CipherUtil6;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil11 {
    public static final File CONST_4236;
    public static final File CONST_4237;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public static File getFile() {
        block6: {
            File file;
            block5: {
                boolean bl;
                File file2;
                block4: {
                    long l = longValue ^ 0x77299AF95A5AL;
                    int[] nArray = CipherUtil6.getIntArray_27();
                    long cfr_ignored_0 = 0x54FEB0B8680DA77AL ^ l;
                    file2 = new File(CONST_4236, "password");
                    bl = file2.exists();
                    if (nArray == null) break block4;
                    if (bl) {
                        return file2;
                    }
                    long cfr_ignored_1 = 0x226E2E9D270BBF67L ^ l;
                    file = file2 = new File(CONST_4237, "password");
                    if (nArray == null) break block5;
                    bl = file.exists();
                }
                if (!bl) break block6;
                file = file2;
            }
            return file;
        }
        return null;
    }

    public static File getFile_2() {
        block6: {
            File file;
            block5: {
                boolean bl;
                File file2;
                block4: {
                    long l = longValue ^ 0x62B537AE219AL;
                    int[] nArray = CipherUtil6.getIntArray_27();
                    long cfr_ignored_0 = 0x4697B4A38DF67AD7L ^ l;
                    file2 = new File(CONST_4236, "username");
                    bl = file2.exists();
                    if (nArray == null) break block4;
                    if (bl) {
                        return file2;
                    }
                    long cfr_ignored_1 = 0x94E8BBD81BDBD12L ^ l;
                    file = file2 = new File(CONST_4237, "username");
                    if (nArray == null) break block5;
                    bl = file.exists();
                }
                if (!bl) break block6;
                file = file2;
            }
            return file;
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block17: {
            block16: {
                CipherUtil11.longValue = VectorUtil.calcUtil3_2(2310739753788400853L, 8618801130721388650L, MethodHandles.lookup().lookupClass()).calcLong_10(199008739471145L);
                var9 = CipherUtil11.longValue ^ 79767852109711L;
                CipherUtil11.listOfObject = new Object[26];
                CipherUtil11.listOfString_2 = new String[26];
                CipherUtil11.doVoid_1137();
                CipherUtil11.map = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[22];
                var5_4 = 0;
                var4_5 = "\u00d2/\u00ff\fU\u001d\u009b\u00b7K\u00ff\u009bbU\u0003D\u00d6\u0010\u00ae\u00dfR~c\u009c\u000e0/\u0002\u00e5>\u00c3\u009b\u0003\u00c0 \u008c\u0088\u00a6\u000f\u00f9\u001a\u00d2\u00de\ty~\u00a1\u00ef\u00e9\u00fez\u00b2y\u00ed\r\u00ed\\\u00fb\u0080\u000e\u00d1/4>L\u00be\u0093\u0010Q[*\u00e1\u0085lm~\u00b4)\u001a\"6E8C \u00d3\u0018!\u00e9F\u00d5!0\u00bb\u008cY\u00b7\u00ecf\u0012\tQ/4c\u00c6\u000f\u0015q<\u00c1\u00aaS\u00c4\u00e3\u0012\u00b7\u0010rGS\u00da\u0015\u00ec\u000e)9\u0002\u0088\u0010\u00acW\u001e\u0018\u0010r\u00a1\u00f8\u0080\u001aA\u00c0\u0084\u0083\u00a2\u00fe\u00ef\u00b8\\8= \u00f7Sa\u00161\u00db\u0015\u0010C\u0007#\u00b9\u00b0\u0082\u00cc-\u00cd\u00a5\u00cez\u008e7SN\u00cc\u0002\u00e3\u00c5#K\u00d4\u00ea \u00ada7\u0015\u00dd*\u000f*x\u009b\u00a0\u008a#\u00e2,\u000b\u00ce\u00a3\u0095B\u00f0\u009d_\u00b5\u0096\u00fev\u00be\u00a3\u00e2\u00db\u009a\u0010\u0099\u00d8b\u00852\u00c1\u009b8\u00b6Bjf\u00c1`m\u00e6 J\u0087\tZ\u009e\\\u00be\u00c0a\u001dm\u00e9fn\u00dcn\u000fLc\u00feU\u00d3\u00f9\u00e1\u0096o_\u00a8Q\u00fa\u0001\u0014(\u00f6\u009d8Qg\u00bd\u00fa^$z\u008fs=\u00901\u00dc\u0096_i\u00f1o?\u00fb)$ce\u00a5\u00023\u00dd\u00dcs`\u00ea\u0086d@V\u00c2 \u00ca\u00c4!.\u00cb\u00ca\u00c5\u00c6\u00d2JE\u00b6i\u00ee\u007f\u00fc\u008b}(\u00ef\u00d5\u001c\u00c2{\u0017e\"\u0080\n\u00dc\u0085R\u0010\u0017\u00f3u\u0003-b \u00d8\u0095\u00dd\u00e4.\u00b4^\u00d1\u008b \u00ea\u00c3\u00c6\u0006\u009b\u00a6\u001c\u00c8\u00deY\u00a1P\u008f\u0016\u00b0\u0082\u0007B\u00e3\u00ed\u00f6'v])\u0016\u00c2#\u00bf)\u00ef\u00d2\u0018\u001fv\u00e5\u0091\u0016kP\u0016I\u00d2^N)\u00d2o\u0093\u008a\u0003=@\u00f3\u00b0\u00fe\u00e8\u0018(9\u00e9\u0094\u00c7D\u00adN\u0006\u0088g1\u00ccZ\u00f8\u000eqBw~f\u0091\u00c6u\u0018\u00a9w\u00fc\u00b7\u00b1\u00cc\u0092\u00cd\u000e\t(\u00e5~\u000f\u00ae\u00e7\u00a8,\u0087KCV\u00b0\u009a \u000e\u0086O\u008f`=@'t\u00ee\u00e4\b|\u00fd\u0010\u00ce\u000f\u00e6\u0016\"}D\u00ce\u00ad\u00a3\u00c8\u00cb\u00cfD{A\u00b3\u0010\u0088TD\u0090t\u00ce~\u009a\u0014\u008f\u000bW\u00fbL\u00b0\u0094";
                var6_6 = "\u00d2/\u00ff\fU\u001d\u009b\u00b7K\u00ff\u009bbU\u0003D\u00d6\u0010\u00ae\u00dfR~c\u009c\u000e0/\u0002\u00e5>\u00c3\u009b\u0003\u00c0 \u008c\u0088\u00a6\u000f\u00f9\u001a\u00d2\u00de\ty~\u00a1\u00ef\u00e9\u00fez\u00b2y\u00ed\r\u00ed\\\u00fb\u0080\u000e\u00d1/4>L\u00be\u0093\u0010Q[*\u00e1\u0085lm~\u00b4)\u001a\"6E8C \u00d3\u0018!\u00e9F\u00d5!0\u00bb\u008cY\u00b7\u00ecf\u0012\tQ/4c\u00c6\u000f\u0015q<\u00c1\u00aaS\u00c4\u00e3\u0012\u00b7\u0010rGS\u00da\u0015\u00ec\u000e)9\u0002\u0088\u0010\u00acW\u001e\u0018\u0010r\u00a1\u00f8\u0080\u001aA\u00c0\u0084\u0083\u00a2\u00fe\u00ef\u00b8\\8= \u00f7Sa\u00161\u00db\u0015\u0010C\u0007#\u00b9\u00b0\u0082\u00cc-\u00cd\u00a5\u00cez\u008e7SN\u00cc\u0002\u00e3\u00c5#K\u00d4\u00ea \u00ada7\u0015\u00dd*\u000f*x\u009b\u00a0\u008a#\u00e2,\u000b\u00ce\u00a3\u0095B\u00f0\u009d_\u00b5\u0096\u00fev\u00be\u00a3\u00e2\u00db\u009a\u0010\u0099\u00d8b\u00852\u00c1\u009b8\u00b6Bjf\u00c1`m\u00e6 J\u0087\tZ\u009e\\\u00be\u00c0a\u001dm\u00e9fn\u00dcn\u000fLc\u00feU\u00d3\u00f9\u00e1\u0096o_\u00a8Q\u00fa\u0001\u0014(\u00f6\u009d8Qg\u00bd\u00fa^$z\u008fs=\u00901\u00dc\u0096_i\u00f1o?\u00fb)$ce\u00a5\u00023\u00dd\u00dcs`\u00ea\u0086d@V\u00c2 \u00ca\u00c4!.\u00cb\u00ca\u00c5\u00c6\u00d2JE\u00b6i\u00ee\u007f\u00fc\u008b}(\u00ef\u00d5\u001c\u00c2{\u0017e\"\u0080\n\u00dc\u0085R\u0010\u0017\u00f3u\u0003-b \u00d8\u0095\u00dd\u00e4.\u00b4^\u00d1\u008b \u00ea\u00c3\u00c6\u0006\u009b\u00a6\u001c\u00c8\u00deY\u00a1P\u008f\u0016\u00b0\u0082\u0007B\u00e3\u00ed\u00f6'v])\u0016\u00c2#\u00bf)\u00ef\u00d2\u0018\u001fv\u00e5\u0091\u0016kP\u0016I\u00d2^N)\u00d2o\u0093\u008a\u0003=@\u00f3\u00b0\u00fe\u00e8\u0018(9\u00e9\u0094\u00c7D\u00adN\u0006\u0088g1\u00ccZ\u00f8\u000eqBw~f\u0091\u00c6u\u0018\u00a9w\u00fc\u00b7\u00b1\u00cc\u0092\u00cd\u000e\t(\u00e5~\u000f\u00ae\u00e7\u00a8,\u0087KCV\u00b0\u009a \u000e\u0086O\u008f`=@'t\u00ee\u00e4\b|\u00fd\u0010\u00ce\u000f\u00e6\u0016\"}D\u00ce\u00ad\u00a3\u00c8\u00cb\u00cfD{A\u00b3\u0010\u0088TD\u0090t\u00ce~\u009a\u0014\u008f\u000bW\u00fbL\u00b0\u0094".length();
                var3_7 = 16;
                var2_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block16;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = CipherUtil11.calcString_1174(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00f6YcW\u0092\u00066\u0092x\u00ba\u00f5w\u00b0\u008b\u00a1\u00f4V\u00df\u00b7\u009f\u0013\u00b2-k_b2\u00a0\u00f9;\u00bd\u00d8\u0010\u00f2\u0089\u00fd\u001c\u00cf\u00c9A\u00ba\u0005\u008e\u00b4\nT\u00d6\u00ee\u001d";
                    var6_6 = "\u00f6YcW\u0092\u00066\u0092x\u00ba\u00f5w\u00b0\u008b\u00a1\u00f4V\u00df\u00b7\u009f\u0013\u00b2-k_b2\u00a0\u00f9;\u00bd\u00d8\u0010\u00f2\u0089\u00fd\u001c\u00cf\u00c9A\u00ba\u0005\u008e\u00b4\nT\u00d6\u00ee\u001d".length();
                    var3_7 = 32;
                    var2_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block16;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = CipherUtil11.calcString_1174(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block17;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        CipherUtil11.listOfString = var7_3;
        CipherUtil11.listOfString_1 = new String[22];
        13446776197996433L ^ var9;
        7174647813922706928L ^ var9;
        CipherUtil11.CONST_4237 = new File("/home/user", ".rusherhack");
        2212373586139815199L ^ var9;
        var11_10 = "Linux".toLowerCase(Locale.ROOT);
        var12_11 = CipherUtil11.CONST_4237;
        3437761173581790233L ^ var9;
        if (var11_10.contains("win")) {
            7815097300271770113L ^ var9;
            2400506813139834225L ^ var9;
            6939236186205109567L ^ var9;
            var13_12 = "/home/user" + File.separator + "AppData" + File.separator + "Local";
            6833600793824751462L ^ var9;
            v7 = var12_11 = new File(var13_12, "rusherhack");
        } else {
            2584245663674025677L ^ var9;
            if (var11_10.contains("linux")) {
                7793575387593507602L ^ var9;
                var13_13 = System.getenv("XDG_DATA_HOME");
                if (var13_13 == null) {
                    79398943179175704L ^ var9;
                    2309260023609268129L ^ var9;
                    9142030082706491139L ^ var9;
                    var13_13 = "/home/user" + File.separator + ".local" + File.separator + "share";
                }
                3376443555800497795L ^ var9;
                v7 = var12_11 = new File((String)var13_13, "rusherhack");
            } else {
                8263121716800498287L ^ var9;
                if (var11_10.contains("mac")) {
                    754144825179695782L ^ var9;
                    5378437184604870141L ^ var9;
                    4720024474069852146L ^ var9;
                    var13_14 = "/home/user" + File.separator + "Library" + File.separator + "Application Support";
                    3376443555800497795L ^ var9;
                    var12_11 = new File(var13_14, "rusherhack");
                }
                v7 = var12_11;
            }
        }
        CipherUtil11.CONST_4236 = v7;
        CipherUtil11.listOfString[0] = "\u008d\u00c2\u0084\u008c\u0097\u00dcK\u00d6";
        CipherUtil11.listOfString[1] = "\u00aa\u00aff\u00c4;\u00e2XS";
        CipherUtil11.listOfString[3] = "U\u0096+\u00d5\u00a7\u00b1g\u00ed";
        CipherUtil11.listOfString[6] = "\u00c0hc\u00bdL\u0081\u00fe[";
        CipherUtil11.listOfString[19] = "\u00a2\u00c8\"\u0080\u00b2\u009f\u008f\u00ac";
        CipherUtil11.listOfString_2[7] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_543(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1174(byte[] byArray) {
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

    private static String calcString_1175(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x72EC;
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
            CipherUtil11.listOfString_1[n2] = CipherUtil11.calcString_1174(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1431(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil11.calcString_1175(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1634(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1424(long l, long l2) {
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
            case 0 -> 51;
            case 1 -> 32;
            case 2 -> 27;
            case 3 -> 47;
            case 4 -> 58;
            case 5 -> 53;
            case 6 -> 48;
            case 7 -> 45;
            case 8 -> 25;
            case 9 -> 52;
            case 10 -> 42;
            case 11 -> 17;
            case 12 -> 5;
            case 13 -> 40;
            case 14 -> 19;
            case 15 -> 41;
            case 16 -> 30;
            case 17 -> 8;
            case 18 -> 50;
            case 19 -> 36;
            case 20 -> 28;
            case 21 -> 60;
            case 22 -> 14;
            case 23 -> 63;
            case 24 -> 0;
            case 25 -> 46;
            case 26 -> 22;
            case 27 -> 15;
            case 28 -> 10;
            case 29 -> 29;
            case 30 -> 59;
            case 31 -> 62;
            case 32 -> 7;
            case 33 -> 26;
            case 34 -> 31;
            case 35 -> 61;
            case 36 -> 37;
            case 37 -> 9;
            case 38 -> 35;
            case 39 -> 11;
            case 40 -> 43;
            case 41 -> 49;
            case 42 -> 38;
            case 43 -> 4;
            case 44 -> 20;
            case 45 -> 23;
            case 46 -> 13;
            case 47 -> 21;
            case 48 -> 55;
            case 49 -> 34;
            case 50 -> 18;
            case 51 -> 6;
            case 52 -> 33;
            case 53 -> 39;
            case 54 -> 1;
            case 55 -> 12;
            case 56 -> 16;
            case 57 -> 56;
            case 58 -> 54;
            case 59 -> 44;
            case 60 -> 2;
            case 61 -> 24;
            case 62 -> 57;
            default -> 3;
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
        CipherUtil11.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1137() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "XzA!v\u000eD`C}l\u001aTc\blh\u0012RfR!m\u0016Gd\b}a\u0015SmT!\u011d";
        objectArray[1] = "\u0019y\u0016\u0018QD\u0012v\u0007W,\\\u0001q\u000e\u001e";
        objectArray[2] = ")D\u0012\u0005S\u001e7L\bJ1\u0004 D\b\u0001";
        objectArray[3] = " (Q\u001fPI%ga\u0017\u0012E";
        objectArray[4] = "\u0012V*Q\fO\u000eL(\r\u0016[\u001eOc\u001c\u0012S\u0018J9Q\u001fJ\u0014\n8\u000b\u0017V\u000e\n\u0004\u0011\u000eO\tf8\u0016\u0012^\u0018V";
        objectArray[5] = "M\u000bH\u007f\neF\u0004Y0wpT\u001e[s";
        objectArray[6] = "\u0015\u0010l7][\u001e\u001f}x0_\u001e\u0003I3\u0002B\u001a\u001fy3";
        objectArray[7] = Boolean.TYPE;
        CipherUtil11.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = "marG[\\q{p\u001bAHax;\nE@g}aG\u050a";
        objectArray[9] = "\u001c\u0006-C9S\u0000\u001c/\u001f#G\u0010\u001fd\u000e'O\u0016\u001a>C\u0250";
        objectArray[10] = "|\u0019";
        objectArray[11] = "F\u000e/he0F\u000e84i?\\E8*i*[4js9";
        objectArray[12] = "\u0002;gd2\u0018\t4v+S\u0016\u0002?rq";
        objectArray[13] = "\u001bjHE9F[z\u0014V\u0001\u04f1&)\u0019XdM\u001ayK\bd";
        objectArray[14] = "k\bT/zN:\bVC\u04f91>VT/~Vl\u0018\u0013*\u001c\b6Y\u0006!{Zx\u001e\u0003C";
        objectArray[15] = "P'GA\u00076\u0002i\u0000De-\u000eR\u001eR\b+\"\u007f\u0002@eh\u0015}FB\u001e;\u0000o\u001a-\\`Wz\u001bJ\u000e.\u0010\u007fy";
        objectArray[16] = "OO\\a9(\u001f\u001d\fa@o\u0018\u0007U~)h\u0012\u0005<=q*\u0019\u001d[o?m\u001c";
        objectArray[17] = "eZM_aQ'D\u0013Q\fE_\u001dB\u001f`\u000b8O\fXeif\u0015MMn\u000e4[\nH\f";
        objectArray[18] = "\\\u0004\u0003E#:\fVSEZk\u0016U\u0018\\!\u0006[_\u0002Yga\u000bP\r_Z";
        objectArray[19] = "\u0007R@\u001fwcV\n\u0001D\u0019jV\u0015a\u0002~}V\u0013E\t\u0019<\nWU\u001a~nD\u0010Px 4\u0005\u0005[\u001frzB\u00009";
        objectArray[20] = "e)&!\\\u00037ga$>\u000f;~d$_\u0002'\u0018$(C\u001b6|%)\u000e\u000e\\%s,GY;u|#Ad";
        objectArray[21] = "\"mY\u0006r\u000bf+_\u0016\u0013\u0261\u001c)O\u0017~\rajC\u0017/`";
        objectArray[22] = "TH \u000f[,\u0005\u0010aT5%\u0005\u000f4\u000eKJQBg\u0004W-\u0003\f \u00015sYM5\nR!\u0017\n0h";
        objectArray[23] = "nyM'\u001eJ=l_{qk\u0010Bz\u0018HM<:Ic\u001bX.f";
        objectArray[24] = "qH\u0013\u007fY\u00171XOla\u02c2L\u000bBb\u0004\u001cp[\u00102\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "G b\u0010&Z\u00070>\u0003\u001eAzfzReE\u0015):\u0000l(E <\u0016sG\n`n\u001f\u001e";
    }

    private static Class calcClass_1018(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil11.calcInt_1424(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil11.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3054(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3055(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3056(long l, long l2) {
        int n = CipherUtil11.calcInt_1424(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil11.calcClass_1018(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil11.calcClass_1018(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil11.calcField_3054(clazz3, string2, clazz2)) != null) {
                    CipherUtil11.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil11.calcField_3055(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil11.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil11.calcClass_1018(849130707050004L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3054(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3055(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3056(long l, long l2) {
        int n = CipherUtil11.calcInt_1424(l, l2);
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
                clazz3 = CipherUtil11.calcClass_1018(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil11.calcClass_1018(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil11.calcMethod_3054(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil11.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil11.calcClass_1018(849130707050004L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil11.calcMethod_3055(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil11.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil11.calcClass_1018(849130707050004L, 0L);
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

    private static MethodHandle calcMethodHandle_1018(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == '\u00f1' || c == '\u00e4' || c == '\u00fe') {
                field = CipherUtil11.calcField_3056(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil11.calcMethod_3056(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1432(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil11.calcMethodHandle_1018(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1635(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil11.class, "calcObject_1431", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil11.class, "calcObject_1432", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

