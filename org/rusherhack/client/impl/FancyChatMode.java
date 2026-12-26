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

public final class FancyChatMode
extends Enum<FancyChatMode> {
    public static final /* enum */ FancyChatMode MD5;
    public static final /* enum */ FancyChatMode DERP;
    public static final /* enum */ FancyChatMode MORSE_CODE;
    private static final /* synthetic */ FancyChatMode[] listOfFancyChatMode;
    public static final /* enum */ FancyChatMode NHACK;
    public static final /* enum */ FancyChatMode REVERSE;
    public static final /* enum */ FancyChatMode CLASSIC;
    public static final /* enum */ FancyChatMode L33T;
    public static final /* enum */ FancyChatMode UWU;
    public static final /* enum */ FancyChatMode BRAILLE;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private FancyChatMode() {
        int n2 = n;
        FancyChatMode fancyChatMode = this;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        FancyChatMode.longValue = VectorUtil.calcUtil3_2(5773715715307391191L, 6294189285552937986L, MethodHandles.lookup().lookupClass()).calcLong_10(21744262721702L);
                        var20 = FancyChatMode.longValue ^ 65743261156968L;
                        FancyChatMode.listOfObject = new Object[23];
                        FancyChatMode.listOfString = new String[23];
                        FancyChatMode.doVoid_485();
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
                        var11_3 = new String[9];
                        var17_4 = 0;
                        var16_5 = "\u007f\u0089\u00c3XxR\u009f<\b\u00b0zy\u00b1\u00fb\u0002\u009c\u008e\b\u00c9\u009c\u00be\u00f76\"\u0001E\b\u0004Z\u001e\u0091m\u00d4\u00cb\u0090\b[|k;%\u001bNi\b\u00bb5\u00da\u0081\u00ee\u0088\u0018\u0080\b\u00af.Q\u00c1\u0007>A\u00a8";
                        var18_6 = "\u007f\u0089\u00c3XxR\u009f<\b\u00b0zy\u00b1\u00fb\u0002\u009c\u008e\b\u00c9\u009c\u00be\u00f76\"\u0001E\b\u0004Z\u001e\u0091m\u00d4\u00cb\u0090\b[|k;%\u001bNi\b\u00bb5\u00da\u0081\u00ee\u0088\u0018\u0080\b\u00af.Q\u00c1\u0007>A\u00a8".length();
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
                            var11_3[var17_4++] = FancyChatMode.calcString_355(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "&L\u00e1\u0005)\u0081A\u00bb'\u00f1BA\u00f6y\u0000\u00c4\b3Az\u00d0\u0005\u00c1\u0001\f";
                            var18_6 = "&L\u00e1\u0005)\u0081A\u00bb'\u00f1BA\u00f6y\u0000\u00c4\b3Az\u00d0\u0005\u00c1\u0001\f".length();
                            var15_7 = 16;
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
                            var11_3[var17_4++] = FancyChatMode.calcString_355(var19_9).intern();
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
                FancyChatMode.map = new HashMap<K, V>(13);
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
                var6_12 = new long[7];
                var3_13 = 0;
                var4_14 = "\u00f9\u0014\u0003q\u00dbX.p)r(\u00fa\u0080\u00aa\u009f\u00b7\u00d2\u00f7\u00fc\u00df\u008eK$\u00c1\u00c3[\u0019\u00ca\u00b9\u00e6~\u00ecu\u0094\u0007\u0081\u000b\u0015\u00f9\u0082";
                var5_15 = "\u00f9\u0014\u0003q\u00dbX.p)r(\u00fa\u0080\u00aa\u009f\u00b7\u00d2\u00f7\u00fc\u00df\u008eK$\u00c1\u00c3[\u0019\u00ca\u00b9\u00e6~\u00ecu\u0094\u0007\u0081\u000b\u0015\u00f9\u0082".length();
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
                    var4_14 = "!\u00f1}\u00c5&B\u0014\u0091\u00b8\u0011\u009a\u00e7\u00d9\u0004\u00dd\u001c";
                    var5_15 = "!\u00f1}\u00c5&B\u0014\u0091\u00b8\u0011\u009a\u00e7\u00d9\u0004\u00dd\u001c".length();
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
        FancyChatMode.listOfLong = var6_12;
        FancyChatMode.listOfInteger = new Integer[7];
        FancyChatMode.NHACK = new FancyChatMode();
        FancyChatMode.CLASSIC = new FancyChatMode();
        FancyChatMode.DERP = new FancyChatMode();
        FancyChatMode.BRAILLE = new FancyChatMode();
        FancyChatMode.MORSE_CODE = new FancyChatMode();
        FancyChatMode.L33T = new FancyChatMode();
        8397479977774338197L ^ var20;
        FancyChatMode.REVERSE = new FancyChatMode();
        1831841906176784754L ^ var20;
        FancyChatMode.MD5 = new FancyChatMode();
        5202395770752487467L ^ var20;
        FancyChatMode.UWU = new FancyChatMode();
        FancyChatMode.listOfFancyChatMode = FancyChatMode.getFancyChatModeArray();
    }

    private static /* synthetic */ FancyChatMode[] getFancyChatModeArray() {
        long l = longValue ^ 0xB8DB835E5E4L;
        long cfr_ignored_0 = 0x6C3112CE8D027AD0L ^ l;
        FancyChatMode[] fancyChatModeArray = new FancyChatMode[9];
        fancyChatModeArray[2 & 5] = NHACK;
        fancyChatModeArray[3 & 5] = CLASSIC;
        fancyChatModeArray[2] = DERP;
        fancyChatModeArray[3] = BRAILLE;
        fancyChatModeArray[4] = MORSE_CODE;
        fancyChatModeArray[5] = L33T;
        long cfr_ignored_1 = 0x159443CE76668F84L ^ l;
        fancyChatModeArray[6] = REVERSE;
        long cfr_ignored_2 = 0x6C5B45DA54087A34L ^ l;
        fancyChatModeArray[7] = MD5;
        long cfr_ignored_3 = 0xA3EFF92A4875634L ^ l;
        fancyChatModeArray[8] = UWU;
        return fancyChatModeArray;
    }

    public static FancyChatMode valueOf(String string) {
        long l = longValue ^ 0x7C18DDD87F73L;
        return Enum.valueOf(FancyChatMode.class, string);
    }

    public static FancyChatMode[] values() {
        long l = longValue ^ 0x6FFDA8A1C755L;
        return (FancyChatMode[])listOfFancyChatMode.clone();
    }

    private static String calcString_355(byte[] byArray) {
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

    private static int calcInt_547(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x127C;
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
            FancyChatMode.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_548(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = FancyChatMode.calcInt_547(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_611(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_549(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 43;
            case 2 -> 21;
            case 3 -> 20;
            case 4 -> 13;
            case 5 -> 1;
            case 6 -> 2;
            case 7 -> 56;
            case 8 -> 0;
            case 9 -> 8;
            case 10 -> 55;
            case 11 -> 16;
            case 12 -> 45;
            case 13 -> 41;
            case 14 -> 40;
            case 15 -> 33;
            case 16 -> 4;
            case 17 -> 26;
            case 18 -> 3;
            case 19 -> 47;
            case 20 -> 5;
            case 21 -> 24;
            case 22 -> 17;
            case 23 -> 63;
            case 24 -> 52;
            case 25 -> 18;
            case 26 -> 49;
            case 27 -> 36;
            case 28 -> 39;
            case 29 -> 50;
            case 30 -> 10;
            case 31 -> 25;
            case 32 -> 58;
            case 33 -> 28;
            case 34 -> 35;
            case 35 -> 46;
            case 36 -> 61;
            case 37 -> 22;
            case 38 -> 53;
            case 39 -> 37;
            case 40 -> 44;
            case 41 -> 59;
            case 42 -> 38;
            case 43 -> 14;
            case 44 -> 48;
            case 45 -> 11;
            case 46 -> 62;
            case 47 -> 32;
            case 48 -> 23;
            case 49 -> 19;
            case 50 -> 57;
            case 51 -> 51;
            case 52 -> 29;
            case 53 -> 9;
            case 54 -> 12;
            case 55 -> 60;
            case 56 -> 7;
            case 57 -> 15;
            case 58 -> 27;
            case 59 -> 54;
            case 60 -> 6;
            case 61 -> 42;
            case 62 -> 31;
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
        FancyChatMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_485() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "X\fS'\u00171D\u0016Q{\r%T\u0015\u001aj\t-R\u0010@'\u00044^PFl\u000b R\f\u001a[\u0000*S\u001bFJ\n*C\u001bL}";
        objectArray[1] = "r+{N\u0001_y$j\u0001|Gj#cH";
        objectArray[2] = "\u0015`Ej\u001c/\tzG6\u0006;\u0019y\f'\u00023\u001f|Vj\u00077\n~\f\u03cc";
        objectArray[3] = "na`d9\u001cr{b8#\bbx))'\u0000d}sd\"\u0004q\u007f)\u012d";
        objectArray[4] = "l\u0004d[sDE=xAq\u0018_)hB:\t[!nG`D^%{E:\u010d\f";
        objectArray[5] = "B3;5nPk\n'/l\fq\u001e7,'\u001du\u00161)}Pp\u0012$+'\u0119\"";
        objectArray[6] = "\u0003\u001f\u001ai7t\b\u0010\u000b&\\v\u001c\u0013";
        objectArray[7] = "|4DwOMw;U8\"Mw&A";
        objectArray[8] = "N2m\b\b\u001cE=|Gi\u0012N6x\u001d";
        objectArray[9] = ",a\u0017He\u0005.i\r\u0013\u001b)I]m\u0011z\u000eu~\u001c\u0013r\u0014.";
        objectArray[10] = "NO~{\u000e\u0018\u001eK<\u001b\u001dt\f\\/x\u000f\u001d\r_$\u001bI\u001d\u0015VprH\u001e\u001e5";
        objectArray[11] = "h\fsl?lj\u0004i7AQ\u001f7Q\u000f{|(\u000ew~yt2U";
        objectArray[12] = "Q$j\u0011}\u0010\u000bpu\n\u0002Ukdn\u0010a\u0013\u0002em\u001b\u0002U\u0002}dOkT\u0001v\u0007";
        objectArray[13] = "w\u001ds%omu\u0015i~\u0011W\t5R\u001dPWMFh<rb<D`&)";
        objectArray[14] = "R\u000ev\u001a\ttP\u0006lAwC(&G:w?\t\u0015o\u0007\u0006=\u0001\u000f4";
        objectArray[15] = "\u000b\u00019\u0010M6\t\t#K3\u0003\n[\u001fs\t&K\u0003=\u0002\u000b.QX";
        objectArray[16] = "z>MGz\u0019x6W\u001c\u0004-\fb7\u001ee\u0012#!F\u001cm\bx";
        objectArray[17] = "E\u001bRuJAG\u0013H.4\\\u007fAX)L\u000b\u000f\u0005Hx\u000f";
        objectArray[18] = "u%\u0002$w+w-\u0018\u007f\t\u03baO\u007f\bxqa?;\u0018)2Z";
        objectArray[19] = "\n]pNF\u0012K\tc\u0006}S_VtR:C6\u000exX\u0004A\\We[\u0018-N[h\\CDOXc?ABOC2\u0000\u0000\u0016\\\u000b\t";
        objectArray[20] = "WXE\u0005\u0011oUP_^oD gr<4Sm\u0003^\u001c\f`\u001c\u0001V\u0006W";
        objectArray[21] = "oa@\u000f\u0018fmiZTfR\u0012Za!1\\\u0012Lwl\\v/cD\u001d^~58";
        Object[] objectArray2 = objectArray;
        objectArray[22] = "@z0\u001c\u0010LBr*Gnw R\u000b;*pz!+\u0005\rC\u000b##\u001fV";
    }

    private static Class calcClass_427(long l, long l2) {
        Class<?> clazz = null;
        int n = FancyChatMode.calcInt_549(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FancyChatMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1281(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1282(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1283(long l, long l2) {
        int n = FancyChatMode.calcInt_549(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = FancyChatMode.calcClass_427(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FancyChatMode.calcClass_427(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FancyChatMode.calcField_1281(clazz3, string2, clazz2)) != null) {
                    FancyChatMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FancyChatMode.calcField_1282(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FancyChatMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FancyChatMode.calcClass_427(604068703393656L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1281(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1282(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1283(long l, long l2) {
        int n = FancyChatMode.calcInt_549(l, l2);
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
                clazz3 = FancyChatMode.calcClass_427(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FancyChatMode.calcClass_427(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FancyChatMode.calcMethod_1281(clazz, string, clazz2, n2, classArray2)) != null) {
                        FancyChatMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FancyChatMode.calcClass_427(604068703393656L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FancyChatMode.calcMethod_1282(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FancyChatMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FancyChatMode.calcClass_427(604068703393656L, 0L);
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

    private static MethodHandle calcMethodHandle_427(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c4' || c == '\u00a3' || c == 'S' || c == '\u00a2') {
                field = FancyChatMode.calcField_1283(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'S' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FancyChatMode.calcMethod_1283(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_551(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FancyChatMode.calcMethodHandle_427(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_612(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FancyChatMode.class, "calcInt_548", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(FancyChatMode.class, "calcObject_551", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

