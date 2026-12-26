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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class LaggerMode
extends Enum<LaggerMode> {
    public static final /* enum */ LaggerMode PAYLOAD;
    public static final /* enum */ LaggerMode ELYTRA;
    public static final /* enum */ LaggerMode TEST;
    public static final /* enum */ LaggerMode HAND;
    public static final /* enum */ LaggerMode BREAK;
    public static final /* enum */ LaggerMode USE;
    public static final /* enum */ LaggerMode SWITCH;
    public static final /* enum */ LaggerMode SWAP;
    public static final /* enum */ LaggerMode BOAT;
    private static final /* synthetic */ LaggerMode[] CONST_2582;
    public static final /* enum */ LaggerMode ARMOR;
    public static final /* enum */ LaggerMode SPRINT;
    public static final /* enum */ LaggerMode SIGN;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static LaggerMode[] values() {
        long l = longValue ^ 0x78155529669DL;
        return (LaggerMode[])CONST_2582.clone();
    }

    public static LaggerMode valueOf(String string) {
        long l = longValue ^ 0x2DC8660DC51BL;
        return Enum.valueOf(LaggerMode.class, string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        LaggerMode.longValue = VectorUtil.calcUtil3_2(8216711641165542296L, -1322002193175302814L, MethodHandles.lookup().lookupClass()).calcLong_10(213529734352197L);
                        var20 = LaggerMode.longValue ^ 42375128976416L;
                        LaggerMode.listOfObject = new Object[26];
                        LaggerMode.listOfString = new String[26];
                        LaggerMode.doVoid_710();
                        var12_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var13_2 = 1; var13_2 < 8; ++var13_2) {
                            v2 = v2;
                            v2[var13_2] = (byte)(var20 << var13_2 * 8 >>> 56);
                        }
                        var12_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var11_3 = new String[12];
                        var17_4 = 0;
                        var16_5 = "\u00d4\u00ba3\u00c9KF\u00aeb\bx\u0099\u00d8\u00f6\b[\u0019\u00d3\bR\u0099\u0001\u0090\u001c\u0090\u00ca\\\b\u0017wE<\u00b5\u00b0\u0003\u0089\bG\u0002\u00be~\u00c6(\u00ack\b9#\u009d\u00d9\u0095\u00c3n\u00d6\b\u00de\u0000N\u00a2\u00fd\u008c'\u00ec\b\u00a7\u00c9\u00a2\u00d2V? \u00e8\bt,\u00df\u00e9\u008d`\u00d9\u00a1\b\r\u0089D\u00e9\u00e9\u00d6\u0086l";
                        var18_6 = "\u00d4\u00ba3\u00c9KF\u00aeb\bx\u0099\u00d8\u00f6\b[\u0019\u00d3\bR\u0099\u0001\u0090\u001c\u0090\u00ca\\\b\u0017wE<\u00b5\u00b0\u0003\u0089\bG\u0002\u00be~\u00c6(\u00ack\b9#\u009d\u00d9\u0095\u00c3n\u00d6\b\u00de\u0000N\u00a2\u00fd\u008c'\u00ec\b\u00a7\u00c9\u00a2\u00d2V? \u00e8\bt,\u00df\u00e9\u008d`\u00d9\u00a1\b\r\u0089D\u00e9\u00e9\u00d6\u0086l".length();
                        var15_7 = 8;
                        var14_8 = -1;
lbl22:
                        // 2 sources

                        while (true) {
                            v3 = ++var14_8;
                            v4 = var16_5.substring(v3, v3 + var15_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl27:
                        // 1 sources

                        while (true) {
                            var11_3[var17_4++] = LaggerMode.calcString_639(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "\u00f3Xm\u00e4?\u00ca\u00bat\bQ\u0099PM/[\u00b4\r";
                            var18_6 = "\u00f3Xm\u00e4?\u00ca\u00bat\bQ\u0099PM/[\u00b4\r".length();
                            var15_7 = 8;
                            var14_8 = -1;
lbl36:
                            // 2 sources

                            while (true) {
                                v6 = ++var14_8;
                                v4 = var16_5.substring(v6, v6 + var15_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl41:
                        // 1 sources

                        while (true) {
                            var11_3[var17_4++] = LaggerMode.calcString_639(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var12_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl53:
                        // 1 sources

                        ** continue;
                    }
                }
                LaggerMode.map = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[13];
                var3_13 = 0;
                var4_14 = "-W\u00bc\u009ftdG1aX\u0015<N\u00efjy\u008a\u0091\u000bL\u00b4D\u00d5\u0014\u00b6\u0018[\u00f6\u00f0\u00ac\u00e3\u00b3\u00f1\u00a4\u0004S\u0091G\u00a9\u00c8,v\u0017\u0096h\u00b064\u00a0\u009e\u00e7\b\u0001k\u00cf\u00ea(\u0088C\u009f\u00153\u00ee\u008c\u009dW\u00be\u00f3^\u00e5\"\u009fy\u00fd\u0091\u00df\u008b\"\u00d0\u00150\u0086\u00ed`\u00bdu\u00d2;";
                var5_15 = "-W\u00bc\u009ftdG1aX\u0015<N\u00efjy\u008a\u0091\u000bL\u00b4D\u00d5\u0014\u00b6\u0018[\u00f6\u00f0\u00ac\u00e3\u00b3\u00f1\u00a4\u0004S\u0091G\u00a9\u00c8,v\u0017\u0096h\u00b064\u00a0\u009e\u00e7\b\u0001k\u00cf\u00ea(\u0088C\u009f\u00153\u00ee\u008c\u009dW\u00be\u00f3^\u00e5\"\u009fy\u00fd\u0091\u00df\u008b\"\u00d0\u00150\u0086\u00ed`\u00bdu\u00d2;".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl78:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u0010\u00cfF\u0087\f\u0094j\u009b\u009c\u00b1\u00c0\u00d8\u00ed\u0011\u001c\u00f9";
                    var5_15 = "\u0010\u00cfF\u0087\f\u0094j\u009b\u009c\u00b1\u00c0\u00d8\u00ed\u0011\u001c\u00f9".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl91:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl104:
                // 1 sources

                ** continue;
            }
        }
        LaggerMode.listOfLong = var6_12;
        LaggerMode.listOfInteger = new Integer[13];
        LaggerMode.SWAP = new LaggerMode();
        LaggerMode.TEST = new LaggerMode();
        LaggerMode.HAND = new LaggerMode();
        LaggerMode.ARMOR = new LaggerMode();
        LaggerMode.SIGN = new LaggerMode();
        LaggerMode.SWITCH = new LaggerMode();
        7930769532766459336L ^ var20;
        LaggerMode.PAYLOAD = new LaggerMode();
        1570957667563099750L ^ var20;
        LaggerMode.USE = new LaggerMode();
        8251942801393992767L ^ var20;
        LaggerMode.SPRINT = new LaggerMode();
        1538235670631942936L ^ var20;
        LaggerMode.BREAK = new LaggerMode();
        7901645704385917980L ^ var20;
        LaggerMode.ELYTRA = new LaggerMode();
        7203797439921323654L ^ var20;
        LaggerMode.BOAT = new LaggerMode();
        LaggerMode.CONST_2582 = LaggerMode.getLaggerModeArray();
    }

    private static /* synthetic */ LaggerMode[] getLaggerModeArray() {
        long l = longValue ^ 0x3B55F06A8009L;
        long cfr_ignored_0 = 0x56B70669083676EAL ^ l;
        LaggerMode[] laggerModeArray = new LaggerMode[12];
        laggerModeArray[2 & 5] = SWAP;
        laggerModeArray[3 >> 1] = TEST;
        laggerModeArray[2] = HAND;
        laggerModeArray[3] = ARMOR;
        laggerModeArray[4] = SIGN;
        laggerModeArray[5] = SWITCH;
        long cfr_ignored_1 = 0x5BA2694E16C53AB6L ^ l;
        laggerModeArray[6] = PAYLOAD;
        long cfr_ignored_2 = 0x51B9B774D15D2732L ^ l;
        laggerModeArray[7] = USE;
        long cfr_ignored_3 = 0x5796CFE0472D4271L ^ l;
        laggerModeArray[8] = SPRINT;
        long cfr_ignored_4 = 0x63F6C835C6DA7471L ^ l;
        laggerModeArray[9] = BREAK;
        long cfr_ignored_5 = 0x4F265F07EC6F5AC2L ^ l;
        laggerModeArray[10] = ELYTRA;
        long cfr_ignored_6 = 0x186E9307AC7FFB8DL ^ l;
        laggerModeArray[11] = BOAT;
        return laggerModeArray;
    }

    private LaggerMode() {
        int n2 = n;
        LaggerMode laggerMode = this;
    }

    private static String calcString_639(byte[] byArray) {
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

    private static int calcInt_849(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x358;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            LaggerMode.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_850(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = LaggerMode.calcInt_849(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_958(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_851(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 52;
            case 2 -> 35;
            case 3 -> 8;
            case 4 -> 37;
            case 5 -> 20;
            case 6 -> 42;
            case 7 -> 62;
            case 8 -> 6;
            case 9 -> 0;
            case 10 -> 10;
            case 11 -> 61;
            case 12 -> 29;
            case 13 -> 56;
            case 14 -> 13;
            case 15 -> 4;
            case 16 -> 22;
            case 17 -> 57;
            case 18 -> 47;
            case 19 -> 58;
            case 20 -> 17;
            case 21 -> 63;
            case 22 -> 32;
            case 23 -> 3;
            case 24 -> 60;
            case 25 -> 27;
            case 26 -> 45;
            case 27 -> 34;
            case 28 -> 2;
            case 29 -> 23;
            case 30 -> 5;
            case 31 -> 38;
            case 32 -> 19;
            case 33 -> 15;
            case 34 -> 25;
            case 35 -> 36;
            case 36 -> 24;
            case 37 -> 12;
            case 38 -> 33;
            case 39 -> 55;
            case 40 -> 59;
            case 41 -> 40;
            case 42 -> 30;
            case 43 -> 11;
            case 44 -> 54;
            case 45 -> 26;
            case 46 -> 44;
            case 47 -> 1;
            case 48 -> 28;
            case 49 -> 18;
            case 50 -> 48;
            case 51 -> 43;
            case 52 -> 50;
            case 53 -> 16;
            case 54 -> 46;
            case 55 -> 53;
            case 56 -> 51;
            case 57 -> 39;
            case 58 -> 7;
            case 59 -> 9;
            case 60 -> 41;
            case 61 -> 31;
            case 62 -> 49;
            default -> 14;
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
        LaggerMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_710() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0011\u0012i\u0007_X\r\bk[EL\u001d\u000b JAD\u001b\u000ez\u0007D@\u000e\f [HC\u001a\u0005|\u0007\u0134";
        objectArray[1] = "$\u001d\",\u00010/\u00123c|(<\u0015:*";
        objectArray[2] = "/P\u0000(WD3J\u0002tMP#IIeIX%L\u0013(L\\0NI\u0295";
        objectArray[3] = "r\u0007\r6\\\u0005[>\u0011,^YA*\u0001/\u0015HE\"\u0007*O\u0005@&\u0012(\u0015\u02b8\u0012";
        objectArray[4] = "S\u001f62:\u0011O\u00054n \u0005_\u0006\u007f\u007f'\u0016YC$h!\bOC\u0005u%\u0001N";
        objectArray[5] = "\u0003'\"\u001a\u00064\b(3Um6\u001c+";
        objectArray[6] = "F0\f99\rM?\u001dvT\rM\"\t";
        objectArray[7] = "5c\t\nt \u001cZ\u0015\u0010v|\u0006N\u0005\u0013=m\u0002F\u0003\u0016g \u0007B\u0016\u0014=\u029dU";
        objectArray[8] = "C\r\u001cCH>H\u0002\r\f)0C\t\tV";
        objectArray[9] = "H@V\ts$C\u0005Ql\u04e8\u001dA@T\u0017dfI\u001cK\u001e\r$@\u0005R\u0005v,\u001c\u001a[l";
        objectArray[10] = "@ih\u00149!\u00191(HS\b>BOyj \u0002fy\u001a3xB:";
        objectArray[11] = "GI]\f\u0006;\u001e\u0011\u001dPl\u0486~\u0017Y_Qh\fDL\u001aTX";
        objectArray[12] = ";K0w:\u0010b\u0013p+P9Xd\u0002YPJ`R&p3\u00138\u0012z";
        objectArray[13] = "x\u0001|-)#!Y<qC\u001b\u001e\"[\u000b\u0003@x\u0001|-)#!Y<q";
        objectArray[14] = "\u0011D\"\u00044,H\u001cbX^\u0013e}\u0005ig-SK3\n>u\u0013\u0017";
        objectArray[15] = "b\u0003\u007f\u0011\u0017~;[?M}F\u001a.B|D\u007f \fn\u001f\u001d'`P";
        objectArray[16] = "O\u007fc\u001a9\"\u0016'#FS\u043fv!gInq\u0004rr\fk";
        objectArray[17] = "\fm\u0005tJ\u0014U5E( 7|I2\u0019\u0019\u0015Nb\u0014z@M\u000e>";
        objectArray[18] = "wFzI$j.\u001e:\u0015N@\u0014aF~N0,_lN-it\u001f0";
        objectArray[19] = "+`L\u0002YIr8\f^3r[Ss(zf\u0012;U\u0014^@qb\rT\u0002";
        objectArray[20] = "\u0010kD?Y&Uw\u0002-:fBnA8}v+6D6SaYmP,D\u0018\u00122A.Sc\u001an^':#JrV6\u0004fV4DU";
        objectArray[21] = ":(o7_\u0007cp/k5?[\u0010U\u001cid:(o7_\u0007cp/k";
        objectArray[22] = "\u0003{\b?S\u0010Z#Hc9>~H/\bps\u0003{\b?S\u0010Z#Hc";
        objectArray[23] = "v4\\\u001fo2/l\u001cC\u0005\f\u0014\u001b'Kg*\"<D\u0012?j~";
        objectArray[24] = "\n\u001dG\u00078\u001b\f\u001dS\u0016@F0_\u0005\u0017;\u0003KWY\b2j\t^@\u0011)\u0011\u0001\u0002_\u0018@";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "pbQx~`):\u0011$\u0014X\u0016Ir\u0015-a2m@vt9r1";
    }

    private static Class calcClass_627(long l, long l2) {
        Class<?> clazz = null;
        int n = LaggerMode.calcInt_851(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LaggerMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1881(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1882(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1883(long l, long l2) {
        int n = LaggerMode.calcInt_851(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = LaggerMode.calcClass_627(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LaggerMode.calcClass_627(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LaggerMode.calcField_1881(clazz3, string2, clazz2)) != null) {
                    LaggerMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LaggerMode.calcField_1882(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LaggerMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LaggerMode.calcClass_627(608714684577884L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1881(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1882(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1883(long l, long l2) {
        int n = LaggerMode.calcInt_851(l, l2);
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
                clazz3 = LaggerMode.calcClass_627(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LaggerMode.calcClass_627(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LaggerMode.calcMethod_1881(clazz, string, clazz2, n2, classArray2)) != null) {
                        LaggerMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LaggerMode.calcClass_627(608714684577884L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LaggerMode.calcMethod_1882(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LaggerMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LaggerMode.calcClass_627(608714684577884L, 0L);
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

    private static MethodHandle calcMethodHandle_627(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f5' || c == '\u00ea' || c == 'Z' || c == '\u00a2') {
                field = LaggerMode.calcField_1883(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Z' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LaggerMode.calcMethod_1883(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_849(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LaggerMode.calcMethodHandle_627(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_959(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LaggerMode.class, "calcInt_850", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(LaggerMode.class, "calcObject_849", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

