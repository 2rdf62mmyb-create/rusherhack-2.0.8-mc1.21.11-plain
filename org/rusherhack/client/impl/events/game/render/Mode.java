/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game.render;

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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.EventPayload;
import org.rusherhack.local.LocalAccess;

public final class Mode
extends Enum<Mode> {
    public static final /* enum */ Mode BOSS_HEALTH;
    public static final /* enum */ Mode PORTAL;
    public static final /* enum */ Mode POTION_EFFECTS_INVENTORY;
    public static final /* enum */ Mode SCREEN_EFFECT;
    public static final /* enum */ Mode TEXTURE;
    public static final /* enum */ Mode CROSSHAIR;
    public static final /* enum */ Mode SCOREBOARD;
    public static final /* enum */ Mode TOAST_NOTIFICATION;
    private static final /* synthetic */ Mode[] listOfMode;
    private final int intValue;
    public static final /* enum */ Mode POTION_EFFECTS;
    private static final long longValue;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static Mode calcMode(int n) {
        long l = longValue ^ 0x2DBCBF23DACDL;
        int n2 = n;
        Mode[] modeArray = Mode.values();
        int n3 = modeArray.length;
        String[] stringArray = EventPayload.getStringArray_5();
        int n4 = n = 3 >> 2;
        while (n4 < n3) {
            Mode mode = modeArray[n];
            n4 = mode.intValue;
            if (stringArray == null) continue;
            if (n4 == n2) {
                return mode;
            }
            n4 = ++n;
        }
        return null;
    }

    private Mode(int n2) {
        int n3 = n2;
        Mode mode = this;
        mode.intValue = n3;
    }

    private static /* synthetic */ Mode[] getModeArray_1() {
        long l = longValue ^ 0x3A6292E04306L;
        long cfr_ignored_0 = 0x675C5ECE963F724L ^ l;
        Mode[] modeArray = new Mode[9];
        modeArray[3 ^ 3] = TEXTURE;
        modeArray[3 >> 1] = PORTAL;
        modeArray[2] = SCREEN_EFFECT;
        modeArray[3] = POTION_EFFECTS;
        modeArray[4] = SCOREBOARD;
        modeArray[5] = CROSSHAIR;
        long cfr_ignored_1 = 0x79A47D469ABB1EE7L ^ l;
        modeArray[6] = BOSS_HEALTH;
        long cfr_ignored_2 = 0x70E29941C3115B82L ^ l;
        modeArray[7] = TOAST_NOTIFICATION;
        long cfr_ignored_3 = 0x2795ED585D63BF2AL ^ l;
        modeArray[8] = POTION_EFFECTS_INVENTORY;
        return modeArray;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        Mode.longValue = VectorUtil.calcUtil3_2(6050162033673990663L, -3181030839821672737L, MethodHandles.lookup().lookupClass()).calcLong_10(85976812085921L);
                        var20 = Mode.longValue ^ 54953533818149L;
                        Mode.listOfObject = new Object[32];
                        Mode.listOfString = new String[32];
                        Mode.doVoid_244();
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
                        var16_5 = "6&\u0080E\u00e9a\u000e=R\u009b&F\u0000Z\u00c0\u00e0\b%\u00dc\u00f3\u00e0)`-\u001f\u0010\u00f3\u00f0\u001bC\u00b7\u0007\u0014\u00c6\"\";\u0096\u00a2,\u0096\u000e\u0018P\u00df%\u00b8/n\u00eci\u00195\u009f\u00c5\u0002E$\u0017\u0006\u00eey\u00d2\u00d9\u00ab\u001fO\u0010\u00c1\u00e7\u0089\u008f#\u0014\u00e70\u00ff\u009e\u00cc(\u0083\u00b8\t\u00e5\b\u0098\u00b4R)4^\u009c_\u0010\u00c6X\u00eb\u00bf\u00c0\u0087b\u0005\u00f03C\u0016d\r4\u00e3";
                        var18_6 = "6&\u0080E\u00e9a\u000e=R\u009b&F\u0000Z\u00c0\u00e0\b%\u00dc\u00f3\u00e0)`-\u001f\u0010\u00f3\u00f0\u001bC\u00b7\u0007\u0014\u00c6\"\";\u0096\u00a2,\u0096\u000e\u0018P\u00df%\u00b8/n\u00eci\u00195\u009f\u00c5\u0002E$\u0017\u0006\u00eey\u00d2\u00d9\u00ab\u001fO\u0010\u00c1\u00e7\u0089\u008f#\u0014\u00e70\u00ff\u009e\u00cc(\u0083\u00b8\t\u00e5\b\u0098\u00b4R)4^\u009c_\u0010\u00c6X\u00eb\u00bf\u00c0\u0087b\u0005\u00f03C\u0016d\r4\u00e3".length();
                        var15_7 = 16;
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
                            var11_3[var17_4++] = Mode.calcString_168(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "\u000ba\u0090\u00b7\u0084\u00ae\u000b1 9V\u001eW'2\u00bf Fi-J\u001b%\u00c2\u00dc\u00c7I\u008c\u00fb)\u009c\u0006\u0011\u00e2t\u0014\u00b3\u00a2\u00ec\u00f2\u00f07\u00cfl\u00f0\u00ef2\u00d2h";
                            var18_6 = "\u000ba\u0090\u00b7\u0084\u00ae\u000b1 9V\u001eW'2\u00bf Fi-J\u001b%\u00c2\u00dc\u00c7I\u008c\u00fb)\u009c\u0006\u0011\u00e2t\u0014\u00b3\u00a2\u00ec\u00f2\u00f07\u00cfl\u00f0\u00ef2\u00d2h".length();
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
                            var11_3[var17_4++] = Mode.calcString_168(var19_9).intern();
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
                Mode.map = new HashMap<K, V>(13);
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
                var4_14 = "[\u00ee1%\u0099\u00b0\u00cb\u008aA&3xv2\u00d8\u00a7\u00f5\u00fe\u00ec\u00aa\u001f\u0015n\u009c\u00b8L\u00e2J5\u00012\u00ca\u00bb1\u0011\u00a33\"\u00f4`";
                var5_15 = "[\u00ee1%\u0099\u00b0\u00cb\u008aA&3xv2\u00d8\u00a7\u00f5\u00fe\u00ec\u00aa\u001f\u0015n\u009c\u00b8L\u00e2J5\u00012\u00ca\u00bb1\u0011\u00a33\"\u00f4`".length();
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
                    var4_14 = "\u00b9#\u00d5\u00b6<\u00cf\u00deh\u00e82\u0092:\u008e\u00e2\u0006\u00af";
                    var5_15 = "\u00b9#\u00d5\u00b6<\u00cf\u00deh\u00e82\u0092:\u008e\u00e2\u0006\u00af".length();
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
        Mode.listOfLong = var6_12;
        Mode.listOfInteger = new Integer[7];
        Mode.TEXTURE = new Mode(3 & 4);
        v15 = 2 ^ 3;
        Mode.PORTAL = new Mode(v15);
        Mode.SCREEN_EFFECT = new Mode(2);
        Mode.POTION_EFFECTS = new Mode(3);
        Mode.SCOREBOARD = new Mode(4);
        Mode.CROSSHAIR = new Mode(5);
        5692356573033930470L ^ var20;
        8765261474207078596L ^ var20;
        Mode.BOSS_HEALTH = new Mode(6);
        6292649125205176601L ^ var20;
        8134225340041911713L ^ var20;
        Mode.TOAST_NOTIFICATION = new Mode(7);
        6712454732187442110L ^ var20;
        2852439651625416969L ^ var20;
        Mode.POTION_EFFECTS_INVENTORY = new Mode(8);
        Mode.listOfMode = Mode.getModeArray_1();
        Mode.listOfString[8] = "java/lang/Integer";
    }

    public static Mode valueOf(String string) {
        long l = longValue ^ 0x1CB46C9DE19FL;
        return Enum.valueOf(Mode.class, string);
    }

    public static Mode[] values() {
        long l = longValue ^ 0x503C736B1E36L;
        return (Mode[])listOfMode.clone();
    }

    private static IdentifierException calcclass_151_129(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_168(byte[] byArray) {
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

    private static int calcInt_263(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x468;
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
            Mode.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_264(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Mode.calcInt_263(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_304(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_265(long l, long l2) {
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
            case 0 -> 26;
            case 1 -> 11;
            case 2 -> 49;
            case 3 -> 63;
            case 4 -> 20;
            case 5 -> 42;
            case 6 -> 59;
            case 7 -> 37;
            case 8 -> 60;
            case 9 -> 19;
            case 10 -> 21;
            case 11 -> 39;
            case 12 -> 1;
            case 13 -> 46;
            case 14 -> 18;
            case 15 -> 13;
            case 16 -> 36;
            case 17 -> 15;
            case 18 -> 54;
            case 19 -> 38;
            case 20 -> 53;
            case 21 -> 62;
            case 22 -> 35;
            case 23 -> 23;
            case 24 -> 3;
            case 25 -> 32;
            case 26 -> 6;
            case 27 -> 33;
            case 28 -> 48;
            case 29 -> 24;
            case 30 -> 30;
            case 31 -> 17;
            case 32 -> 25;
            case 33 -> 12;
            case 34 -> 43;
            case 35 -> 45;
            case 36 -> 2;
            case 37 -> 4;
            case 38 -> 9;
            case 39 -> 34;
            case 40 -> 5;
            case 41 -> 10;
            case 42 -> 7;
            case 43 -> 22;
            case 44 -> 57;
            case 45 -> 55;
            case 46 -> 47;
            case 47 -> 41;
            case 48 -> 27;
            case 49 -> 0;
            case 50 -> 44;
            case 51 -> 50;
            case 52 -> 51;
            case 53 -> 40;
            case 54 -> 56;
            case 55 -> 58;
            case 56 -> 8;
            case 57 -> 16;
            case 58 -> 52;
            case 59 -> 28;
            case 60 -> 61;
            case 61 -> 29;
            case 62 -> 31;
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
        Mode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_244() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ":Wn5+Q&Mli1E6N'x5M0K}50I%I'~/A;Qz5>E8@'i<J1@{5\u051a";
        objectArray[1] = "{\u0011\u0006\tCQR(\u001a\u0013A\rH<\n\u0010\n\u001cL4\f\u0015PQI0\u0019\u0017\n\u001aV8\u0007\u000fWQG<\u0004\u001e\n\rE3\r\u001eVQ\u0563f";
        objectArray[2] = "*g!L\\n6}#\u0010Fz&~h\u0001Br {2LOk,; \u0007Oo0g#LMt(x'\fJ5$g!Lgo x\u0014\u0007H~7p(\u0001K";
        objectArray[3] = "&r~#\u0019:-}old\">zf%";
        objectArray[4] = "+8hH:\b7\"j\u0014 \u001c'!!\u0005'\u000f!dl\t%\u0010%$kH-\u0005'/\u007f\u0012!\u0012*9!%'\u0010)+a\u0002\r\u0005'/\u007f\u0012!\u0012*";
        objectArray[5] = ",\u0005QF+m'\n@\t@o3\t";
        objectArray[6] = "\u0006Ug7KJ\rZvx&J\rGb";
        objectArray[7] = "M\u000eq\t&'d7m\u0013${~#}\u0010ojz+{\u00155'\u007f/n\u0017ol`'p\u000f2'q#s\u001eo{s,z\u001e3'\u0555y";
        objectArray[8] = Integer.TYPE;
        Mode.listOfString[8] = "java/lang/Integer";
        objectArray[9] = "Xc}3\u000b:Xcjo\u00075B(jq\u0007 EY8(W";
        objectArray[10] = "=-}Tob\u0014\u0014aNm>\u000e\u0000qM&/\n\bwH|b\u000f\fbJ&)\u0010\u0004|R{b\u0001\u0000\u007fC&>\u0003\u000fvCzb\u0525Z";
        objectArray[11] = "\r{ \u001f\u001d,\u0011a\"C\u00078\u0001biR\u00030\u0007g3\u001f\u00064\u0012eiT\u0019<\f}4\u001f\b8\u000fliC\n7\u0006l5\u001f\u0219";
        objectArray[12] = "d9\u0012\u0012Sr\u0011\u0019\u0019\u001dB=l\u0001\n\u001aKt\u0004";
        objectArray[13] = "r\"-h{\ry-<'\u001a\u0003r&8}";
        objectArray[14] = "\u00074Ixy\u0017\u0006r\u001bHV4{P,\bT/f\u000bLw#^XrM1q";
        objectArray[15] = "zP\u001f\u0011;o{\u0016M!\u0003[\u00113|{\u0012\u0016zP\u001f\u0011;o{\u0016M";
        objectArray[16] = "SC/L\u001c\u000bR\u0005}|#921\\:/?&2\\7$rSC/L\u001c\u000bR\u0005}";
        objectArray[17] = "o(+\u000bO*nny;\u0226Sj-v\\Kc,hl[";
        objectArray[18] = " (|\u000ev\u0005!n.>J;AK\u000bz\u0012G$)rZkFb{";
        objectArray[19] = "E\u0004Sl\u0007]DB\u0001\\8o9a \u0016$m$wmg\\\u001aN_\u0014f\u001aH";
        objectArray[20] = "\u0010|\u0010\u0018|J\u0011:B(^3\u0014(SA{\u0002\u001azJI";
        objectArray[21] = "\u0019\u0013<{E\u0012\u0018UnKHk\u001cHd2QSBP{6!UFJ{;\u0019\u000b^U\u007fK";
        objectArray[22] = "LR9\u001a\u001d9M\u0014k*\u02ed@H\u0006zC\u001aqFTcKy";
        objectArray[23] = "\ng'2G/\u000b!u\u0002\u007f\u0011x\u0003EUe\u0011m\u0019WCh\u001fm\u0019^D#m\u000ef)fZlH4";
        objectArray[24] = "\u0004\u0002!\u001bq7\u0006\u00180\u0017\u0017`=Yr\u0017e4Y\u0004?KzL\u0007\\ \bo(Z\u0011|\u0017\u0017";
        objectArray[25] = "\u001f5\u001a\u0018Y\u001cEn\t\u001be\u0006M4\u001f\u0010\"\u0016$lSG\u0005\u0016\u001d7\u0001E\u0005x\u001eo\u000f\u000f\u001d\u001cC\"S\u0010eCA(\u0007A\u0001\u0019\u001a;\u0004}";
        objectArray[26] = "HV^ om\u001c\u0015P`\u00160r\u0011\b=dd\u0016LEa{\u001cH\u0014Z\"nx\u0015Y\u0006=\u0016";
        objectArray[27] = "\u000fjc9Lt\u000e,1\tpJh\u0014\u001aO\u007f@z\u001b\u0010BtVc\u0014\u001bWeKh\u0012\u0007X(6\u000bkmmQ7M9";
        objectArray[28] = "DEJ.K\u0015E\u0003\u0018\u001eQ\u0005\u001b\u0007\u0019e/S\u0014\u0007\u001d}\u001e]F\u001e\u0015\u001e";
        objectArray[29] = "4\u0005C 0G5C\u0011\u0010\u001eyTa*P\u0019wKf=\u0010o\u00011\n\u0019inGc";
        objectArray[30] = "!\u0018\nX6O ^Xh\nqFfs.\u0005{Tiy#\u000em\u001a\u001c\u000bVbRc\u001dM\u0004";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "hZLz)H9\u0019\u001fkU\u00a7XW\no)\tg\u0005\u0017&0s";
    }

    private static Class calcClass_234(long l, long l2) {
        Class<?> clazz = null;
        int n = Mode.calcInt_265(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Mode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_702(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_703(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_704(long l, long l2) {
        int n = Mode.calcInt_265(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Mode.calcClass_234(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Mode.calcClass_234(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Mode.calcField_702(clazz3, string2, clazz2)) != null) {
                    Mode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Mode.calcField_703(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Mode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Mode.calcClass_234(956327072004737L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_702(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_703(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_704(long l, long l2) {
        int n = Mode.calcInt_265(l, l2);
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
                clazz3 = Mode.calcClass_234(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Mode.calcClass_234(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Mode.calcMethod_702(clazz, string, clazz2, n2, classArray2)) != null) {
                        Mode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Mode.calcClass_234(956327072004737L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Mode.calcMethod_703(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Mode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Mode.calcClass_234(956327072004737L, 0L);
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

    private static MethodHandle calcMethodHandle_234(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f0' || c == 'i' || c == '\u00de' || c == '\u00f1') {
                field = Mode.calcField_704(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'i' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00de' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Mode.calcMethod_704(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'E' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_289(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Mode.calcMethodHandle_234(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_305(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Mode.class, "calcInt_264", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Mode.class, "calcObject_289", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

