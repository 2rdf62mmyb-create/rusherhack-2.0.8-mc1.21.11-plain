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
import java.util.LinkedList;
import java.util.Map;
import java.util.OptionalDouble;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.Mode32_2;
import org.rusherhack.client.impl.PlayerviewHudElement;
import org.rusherhack.client.impl.Timer;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class SpeedHudElement
extends TextHudElement {
    private double doubleValue;
    private final EnumSetting<Mode32_2> enumSetting;
    private final LinkedList<Double> linkedList;
    private final NumberSetting<Double> numberSetting;
    private final BooleanSetting booleanSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getText() {
        long l = longValue ^ 0x798F558EBACCL;
        SpeedHudElement speedHudElement = string2;
        long cfr_ignored_0 = 0x5C300D79947AC790L ^ l;
        String string = MathUtils.round(speedHudElement.doubleValue, 2) + " b/s";
        long cfr_ignored_1 = 0x77663D89EF326906L ^ l;
        String string2 = MathUtils.round(speedHudElement.doubleValue * 3.6, 4 ^ 5) + " km/h";
        switch (((Mode32_2)((Object)speedHudElement.enumSetting.getValue())).ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                return string;
            }
            case 1: {
                return string2;
            }
            case 2: 
        }
        long cfr_ignored_2 = 0x2E656C5774E0616DL ^ l;
        return (String)string2 + " (" + string + ")";
    }

    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        double d;
        block8: {
            Object object2;
            block9: {
                Object object3;
                Setting[] settingArray;
                Object object4;
                block7: {
                    long l = longValue ^ 0x37ED5D87E92AL;
                    SpeedHudElement speedHudElement = object4;
                    object4 = object;
                    object = speedHudElement;
                    d = PlayerUtils.getCurrentSpeed() * (double)Timer.floatValue * 20.0;
                    settingArray = PlayerviewHudElement.getSettingArray_25();
                    Object object5 = object;
                    object3 = object5;
                    ((SpeedHudElement)object5).linkedList.add(d);
                    while ((double)((SpeedHudElement)object3).linkedList.size() > (Double)((SpeedHudElement)object).numberSetting.getValue() * 20.0) {
                        Object object6 = object;
                        object3 = object6;
                        ((SpeedHudElement)object6).linkedList.removeFirst();
                        if (settingArray == null) {
                            continue;
                        }
                        break block7;
                    }
                    object2 = object;
                    if (settingArray != null) break block8;
                    object3 = ((SpeedHudElement)object2).booleanSetting.getValue();
                }
                if (!((Boolean)object3).booleanValue()) break block9;
                object2 = object;
                if (settingArray != null) break block8;
                object4 = ((SpeedHudElement)object2).linkedList.stream().mapToDouble(Number::doubleValue).average();
                if (((OptionalDouble)object4).isPresent()) {
                    d = ((OptionalDouble)object4).getAsDouble();
                }
            }
            object2 = object;
        }
        ((SpeedHudElement)object2).doubleValue = d;
    }

    public SpeedHudElement() {
        long l = longValue ^ 0x4921A9A32FB5L;
        long cfr_ignored_0 = 0x3BF1B6F19409D1BBL ^ l;
        SpeedHudElement speedHudElement = this;
        long cfr_ignored_1 = 0x5CBFF1C6CA314F9EL ^ l;
        super("Speed");
        SpeedHudElement speedHudElement2 = this;
        long cfr_ignored_2 = 0x4903ED4C7A08702EL ^ l;
        this.enumSetting = new EnumSetting<Mode32_2>("Measurement", Mode32_2.BPS);
        SpeedHudElement speedHudElement3 = this;
        long cfr_ignored_3 = 0x6830FA2E79C89847L ^ l;
        speedHudElement2.booleanSetting = new BooleanSetting("Average", (2 & 5) != 0);
        SpeedHudElement speedHudElement4 = this;
        long cfr_ignored_4 = 0x75098C729F5202B7L ^ l;
        this.numberSetting = new NumberSetting<Double>("Time", 2.0, 0.5, 10.0);
        SpeedHudElement speedHudElement5 = this;
        this.linkedList = new LinkedList();
        speedHudElement.doubleValue = 0.0;
        speedHudElement.setDescription(Pair.calcString_1249("\u001cA-\t8E)P-[oZhJ=[:L&]hZ8L-M"));
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[5 >> 3] = this.numberSetting;
        speedHudElement.booleanSetting.addSubSettings(settingArray);
        Setting[] settingArray2 = new Setting[2];
        settingArray2[2 & 5] = this.enumSetting;
        settingArray2[5 >> 2] = this.booleanSetting;
        this.registerSettings(settingArray2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                SpeedHudElement.longValue = VectorUtil.calcUtil3_2(3403876052908016333L, -5140213111381931480L, MethodHandles.lookup().lookupClass()).calcLong_10(252452947656254L);
                SpeedHudElement.listOfObject = new Object[62];
                SpeedHudElement.listOfString_2 = new String[62];
                SpeedHudElement.doVoid_975();
                SpeedHudElement.map = new HashMap<K, V>(13);
                var0 = SpeedHudElement.longValue ^ 113477560900242L;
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
                var9_3 = new String[8];
                var7_4 = 0;
                var6_5 = "\u000b\u00e8\u00d4\u0002\u00bd\u008c\u00abz\u008fq>\u00e5\u001aO\u00c0E\u0018G\u00ff(L\u00fb\u00ecB\u00aa&\u0090\u0099\u001ds\u0094\u0005:i\u00e8\u00aa*\u00fb\u00dd\u00a9.8q\u00b8\u0016\u00e2\u00da\u0080\u00d4\u0005\u00d7\u00e1\u00ce{H\u009c/}|\u00dbI\u0086x\u0084\u00b1F\u001c\u00f7\u009d\u00d3\u00e4\u00c5\"\u001e\u00c2\u00a6\u00c7jgR\u0086\u00adA\u009f\u0001\u00a0\u00b5\u00f3\u00b7\u00db\"\u0012>\u00bf\u00b1\u00fc\u00b9\u00e0\u0010\u00c8\u00da\u00b0:\nK\u00c4\u00f0\u00dast`k7\u0085\u00e8\u0010\u00ff\u00f7\u0095\u0095\u0084G\r`\u00afA\u00de\u001c\u0085-\u00a1w\u0010\u00e0\u00db\u0016k\u00ad8\u00d1\u001dO\u0088BC\u0013|Q\u008f";
                var8_6 = "\u000b\u00e8\u00d4\u0002\u00bd\u008c\u00abz\u008fq>\u00e5\u001aO\u00c0E\u0018G\u00ff(L\u00fb\u00ecB\u00aa&\u0090\u0099\u001ds\u0094\u0005:i\u00e8\u00aa*\u00fb\u00dd\u00a9.8q\u00b8\u0016\u00e2\u00da\u0080\u00d4\u0005\u00d7\u00e1\u00ce{H\u009c/}|\u00dbI\u0086x\u0084\u00b1F\u001c\u00f7\u009d\u00d3\u00e4\u00c5\"\u001e\u00c2\u00a6\u00c7jgR\u0086\u00adA\u009f\u0001\u00a0\u00b5\u00f3\u00b7\u00db\"\u0012>\u00bf\u00b1\u00fc\u00b9\u00e0\u0010\u00c8\u00da\u00b0:\nK\u00c4\u00f0\u00dast`k7\u0085\u00e8\u0010\u00ff\u00f7\u0095\u0095\u0084G\r`\u00afA\u00de\u001c\u0085-\u00a1w\u0010\u00e0\u00db\u0016k\u00ad8\u00d1\u001dO\u0088BC\u0013|Q\u008f".length();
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
                    var9_3[var7_4++] = SpeedHudElement.calcString_984(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "L\u00a7\u0006r\u00fa\u00fe\u0084\u00f5T\u0080\u00d0\u0089Z\u0012\u00da\u0013k\u00a9C\u00f0\u00c0\u00ec\u00cc\u00b9\u00fc\u0006\u001dJUJ\u00b1\u00a0\u0010\u00ab)+u\u00fa\u00cc\u00a0\u00ba\u00c0X\u00db,\u00daxc\u009a";
                    var8_6 = "L\u00a7\u0006r\u00fa\u00fe\u0084\u00f5T\u0080\u00d0\u0089Z\u0012\u00da\u0013k\u00a9C\u00f0\u00c0\u00ec\u00cc\u00b9\u00fc\u0006\u001dJUJ\u00b1\u00a0\u0010\u00ab)+u\u00fa\u00cc\u00a0\u00ba\u00c0X\u00db,\u00daxc\u009a".length();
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
                    var9_3[var7_4++] = SpeedHudElement.calcString_984(var10_9).intern();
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
        SpeedHudElement.listOfString = var9_3;
        SpeedHudElement.listOfString_1 = new String[8];
        SpeedHudElement.listOfString[0] = "\u00e4|?\u0093\u00e2\u00bf\u0083\u00bd";
        SpeedHudElement.listOfString[1] = "\u0095\u00ce\u00eb\u00af\u008f\u00e9\u00ce\u00bb";
        SpeedHudElement.listOfString[5] = "\u0088\u00ee\u00bbx\u00ad\u00cb\u0096\u008d";
        SpeedHudElement.listOfString_2[1] = "java/lang/Double";
        SpeedHudElement.listOfString_2[7] = "java/lang/Boolean";
        SpeedHudElement.listOfString_2[8] = "java/lang/Integer";
        SpeedHudElement.listOfString_2[10] = "java/lang/Float";
        SpeedHudElement.listOfString_2[27] = "java/lang/Void";
    }

    private static MatchException calcMatchException_13(MatchException matchException) {
        return matchException;
    }

    private static String calcString_984(byte[] byArray) {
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

    private static String calcString_985(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x8FB;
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
            SpeedHudElement.listOfString_1[n2] = SpeedHudElement.calcString_984(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1220(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = SpeedHudElement.calcString_985(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1391(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1214(long l, long l2) {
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
            case 0 -> 28;
            case 1 -> 52;
            case 2 -> 17;
            case 3 -> 36;
            case 4 -> 53;
            case 5 -> 29;
            case 6 -> 49;
            case 7 -> 25;
            case 8 -> 31;
            case 9 -> 62;
            case 10 -> 60;
            case 11 -> 33;
            case 12 -> 59;
            case 13 -> 11;
            case 14 -> 6;
            case 15 -> 2;
            case 16 -> 12;
            case 17 -> 15;
            case 18 -> 38;
            case 19 -> 20;
            case 20 -> 56;
            case 21 -> 0;
            case 22 -> 19;
            case 23 -> 30;
            case 24 -> 50;
            case 25 -> 63;
            case 26 -> 37;
            case 27 -> 26;
            case 28 -> 22;
            case 29 -> 7;
            case 30 -> 34;
            case 31 -> 5;
            case 32 -> 55;
            case 33 -> 48;
            case 34 -> 32;
            case 35 -> 10;
            case 36 -> 3;
            case 37 -> 44;
            case 38 -> 8;
            case 39 -> 21;
            case 40 -> 46;
            case 41 -> 4;
            case 42 -> 43;
            case 43 -> 27;
            case 44 -> 58;
            case 45 -> 13;
            case 46 -> 40;
            case 47 -> 39;
            case 48 -> 45;
            case 49 -> 61;
            case 50 -> 47;
            case 51 -> 41;
            case 52 -> 57;
            case 53 -> 24;
            case 54 -> 1;
            case 55 -> 42;
            case 56 -> 14;
            case 57 -> 54;
            case 58 -> 9;
            case 59 -> 18;
            case 60 -> 35;
            case 61 -> 16;
            case 62 -> 51;
            default -> 23;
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
        SpeedHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_975() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ".)J\u0019\u0013{%&[Vyx1*P\u001d";
        objectArray[1] = Double.TYPE;
        SpeedHudElement.listOfString_2[1] = "java/lang/Double";
        objectArray[2] = "V\u0001_0\u0010+J\u001b]l\n?Z\u0018\u0016}\u000e7\\\u001dL0\u000b3I\u001f\u0016\u04cb";
        objectArray[3] = "we9_\u001d3im#\u0010\u007f/so*Z\u007f/np";
        objectArray[4] = "\u000f6&zh`\u0004975\tn\u000f23o";
        objectArray[5] = "b#GN\u0013'|+]\u0001r\"|+^A\\>L-DMQ7";
        objectArray[6] = "\u0017|\u0005*\u0001t\u000bf\u0007v\u001b`\u001beLg\u001cs\u001d \u0011a\u0007u\u0011`\u0005* d\fz\u000bj\u0014";
        objectArray[7] = Boolean.TYPE;
        SpeedHudElement.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = Integer.TYPE;
        SpeedHudElement.listOfString_2[8] = "java/lang/Integer";
        objectArray[9] = "Q[\u007f>PNMA}bJZ]B6sNR[Gl>KVNE6\u0561";
        objectArray[10] = Float.TYPE;
        SpeedHudElement.listOfString_2[10] = "java/lang/Float";
        objectArray[11] = "\u0013m(u\u00049\u0018b9:g4\ro6QR6\u001c|*}E;";
        objectArray[12] = "\u0016>uW8e\b6o\u0018ed\u000e:b[8C\b-fW{";
        objectArray[13] = "\f\u0007\u00048kn\u0010\u001d\u0006dqz\u0000\u001eMuvi\u0006[\u0010smo\n\u001b\u00048[t\f\u0019\u0006wwH\u0006\u0001\u0017\u007fw|";
        objectArray[14] = "]zu\"9\u0016Cromq\u0016Yxw*x\r\u0019Ol\u0007x\u0016Uwf\u0005b\rToj,y";
        objectArray[15] = "5u\u001b^\u001a~+}\u0001\u0011G\u007f-q\fR\u001aO0a\u000fSQX+f\b^Y";
        objectArray[16] = "W\u00069Cz\u007f\\\t(\f\u0016|R\u000b*C:";
        objectArray[17] = "GyG\u001cl\f[cE@v\u0018K`\u000eQq\u000bM%SWj\rAeG\u001cP\fEiE@M\u001c\\\u007fI\\y";
        objectArray[18] = "\u001fUfP\u0004\u000e\u0003Od\f\u001e\u001a\u0013L/\u001d\u001a\u0012\u0015IuP\u0017\u000b\u0019\tt\n\u001f\u0017\u0003\tQ\u0012\u0017\u0002\u0015UT\n\u001f\u0017\u0003";
        objectArray[19] = "t0!K,\u0004h*#\u00176\u0010x)h\u00062\u0018~,2K7\u001ck.h\u0440";
        objectArray[20] = "B\u000f_\u001b-Zk6C\u0001/\u0006q\"S\u0002d\u0017v1UG9\u0011m7Y\u0007-ZJ&D\u001d#\u001a~x";
        objectArray[21] = "z\u0017ph<jf\rr4&~v\u000e9%!mpKd#:k|\u000bph\u000bq`\bD#:k|\u000bp";
        objectArray[22] = ";gO2)L'}Mn3X7~\u0006\u007f4K1;]h2U';e}/Q\u0001aAp(";
        objectArray[23] = "yy;\u001dTeec9ANqu`rPJyse(\u001dO}fgr\u0409";
        objectArray[24] = "Bd8r6J^~:.,^N}q?+MH8*(-S^8\u000f=-M";
        objectArray[25] = "\u0015\u000e6\nlp\u001e\u0001'E\u0011h\r\u0006.\f";
        objectArray[26] = "u\u001d\u0001\u000142\\$\u001d\u001b6nF0\r\u0018}\u007fA#\u000b] yZ%\u0007\u001d42}4\u001a\u0007:rIj";
        objectArray[27] = Void.TYPE;
        SpeedHudElement.listOfString_2[27] = "java/lang/Void";
        objectArray[28] = "O2\u0000+U\u0019S(\u0002wO\rC+IfK\u0005E.\u0013+F\u001cIn\u0001`F\u0018U2\u0002+O\u0019Dn/pC)L%\n`I\u0018";
        objectArray[29] = "p_\u001f\u0011}<lE\u001dMg(|FV\\`;z\u0003\u001eZn=j_\u001d\u0011F\u000fzL\fJ},\\B\u0016Yf.j_\u0019]c,";
        objectArray[30] = "K2!j\\Ub\u000b=p^\tx\u001f-s\u0015\u0018\u007f\f+6H\u001ed\n'v\\UC\u001b:lR\u0015wE";
        objectArray[31] = "7\"n\tw`+8lUmt;;'Di|=>}\tde1~|Sly+~fEop;$z\tVv*?eKgt*";
        objectArray[32] = "&v*<'T;%0#^\bF( :,Fvt+ =$&'/(<\u0014z,59^";
        objectArray[33] = "35\u007f;_\u001f6j79b\u0016c7\u001c \b$b';<\u0004\u0010t[$ \u0004\u001f4jwcXD\u000f9wcZ\u0003}c.0\u0018\u007f";
        objectArray[34] = "[\u00079|7.@\rb\u0017/~\\KjP?\u0017EJhfn(^\u000e{\u00172&\u0006]a.),]6";
        objectArray[35] = "e2C\u001f\u000b\u0017`m\u000b\u001d6\u00184 %\u0010R\n4\\@E\\Nb0\u0006\u001dL\u0019Y";
        objectArray[36] = "87X`b+g(@&\u001b\u0435\u0006qN|a5d/A~d";
        objectArray[37] = "\u0003\bGA43\n\u0015V\u001dU\u04ad:\u0018C\u001ao)F\u0015\u0002\u00018";
        objectArray[38] = "0!I\u0014)\b9<XHH\u0005\tc@X4\u00176g\nO*l6-AT3S2gVJH";
        objectArray[39] = "C\u007f/\u0002\f>\u0016{&Pa0\u001acC[-2\u000eq{Qa<M#&U\u000b8\u001fkf<\u000bo\u0001rf^\u0018j\u0003v\u001f";
        objectArray[40] = "\u000771aJt\u0001f,:wg\n`$l\u001ek3n$|\u001a\rQy':Mc\u0006{=|w";
        objectArray[41] = "vX`\u0001J%`[>N{/\u007fJeR{(dXr\u0001D3 K\u0003\u0003\u00054%\u000bm[\u0007+h7~B\u0014$'\be\u0006\u0007U";
        objectArray[42] = "\f_+x0G\u0005B:$Q\u038a5_/+ \u001c\nDk8";
        objectArray[43] = "56_n_\u000b.<\u0004\u0005UU+m\u0005hg[2z\f\u0005DN9v^:_\n*\u0007";
        objectArray[44] = "\u001dC9\\\"\\B\u001f+\u0019X@\u0013I!\u001c$W\u0004}-\u001b$[\u0018I;g;G\u0018F{Vh\u0004D\u001d@\u0005h\u0004FZ2_1W\u0004&";
        objectArray[45] = "0\u0013I}~G9\u000eX!\u001f\u01d3\t\u0005\u00003oM3\u0014X# ";
        objectArray[46] = "{h}1Trsmx+:t}kX(@a}qo\u000eBv}{\u0013(Fta(,3\u0002g\u0010";
        objectArray[47] = "Z\u00055\u001cMW\\BaC$\t>\u001eeMVG\u000eBnWG%^\u0011j_F\u0015\u0002\u001apN$";
        objectArray[48] = "w:FtlF~'W(\r\u0090N}X.gN46O&t";
        objectArray[49] = "7:Z=5q|-R.Yq`9[)4El&G+Y016\u0005l5vi&RW";
        objectArray[50] = "\u0017\u0014}\u001b\u007f\"I\u0006`\u001b\u0010rA\u001aO\u001b\\zQ\fb\r\u0010`P\tw_/{\u0014\u001a\u0006";
        objectArray[51] = "/BN\u001e!ndUF\rM}yH(Oq~,\u001fD\t)n{$\u0014\n*//JC\b0i\u0015";
        objectArray[52] = "t\u0002M7\u001a\u0006?\u0015E$v\u0007/\u0016F]K\u0002/Y\u00173\u0013\u00000\u0014+";
        objectArray[53] = "-&\u0013tH\u0013+w\u000e/u\u0014.r\u001fy2\u0004G*\u001csNP)}\u001ei\bj-&\u0013tH\u0013+w\u000e/u";
        objectArray[54] = "\b ,q;\u0016\u000b\"-pIS\u0007 \u0004l2C\u0010=0}(O\f\\(n)Z\blte3Kj>x?qT\u0018d!l3(";
        objectArray[55] = "f4b\u0017q\u001c-#j\u0004\u001d\u001d (i\u0014xfl64Cp\r92=\u0011\u001d";
        objectArray[56] = "\u0005.O\u0013\u0000g\f3^Oa\u0110<b\tRZ|A<^S\u001f";
        objectArray[57] = "\u0000<\u0002\u0004\u001e,\u00139\u0000\u0000g'\u0014k\n\u0004\b#j=\u0002\u0016\u001c!Uc\u0010\u000b\u001cN";
        objectArray[58] = "F\u00118I\u0014nOL&O(Xqs_\u001f\u0011u\u0010\u0014#\u0016Lk\u0016";
        objectArray[59] = "'cIdEF.>Wby]26O;\u0010^HgP<D\u0006&?R#\t:";
        objectArray[60] = ")n=\u001b\u0018Mw| \u001bw\u0013iD<\r\f\u001ft`F\\\t\u0015)&(\u000b\u000b\u000fo\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[61] = "\"\u000fxBvo+\fw\u001fM\u0295N\u0006j\u001c-,\u007fU)@v\u0017";
    }

    private static Class calcClass_875(long l, long l2) {
        Class<?> clazz = null;
        int n = SpeedHudElement.calcInt_1214(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SpeedHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2625(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2626(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2627(long l, long l2) {
        int n = SpeedHudElement.calcInt_1214(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = SpeedHudElement.calcClass_875(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SpeedHudElement.calcClass_875(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SpeedHudElement.calcField_2625(clazz3, string2, clazz2)) != null) {
                    SpeedHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SpeedHudElement.calcField_2626(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SpeedHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SpeedHudElement.calcClass_875(316828696883883L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2625(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2626(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2627(long l, long l2) {
        int n = SpeedHudElement.calcInt_1214(l, l2);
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
                clazz3 = SpeedHudElement.calcClass_875(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SpeedHudElement.calcClass_875(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SpeedHudElement.calcMethod_2625(clazz, string, clazz2, n2, classArray2)) != null) {
                        SpeedHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SpeedHudElement.calcClass_875(316828696883883L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SpeedHudElement.calcMethod_2626(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SpeedHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SpeedHudElement.calcClass_875(316828696883883L, 0L);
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

    private static MethodHandle calcMethodHandle_875(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e7' || c == '\u00c9' || c == 'x' || c == 'q') {
                field = SpeedHudElement.calcField_2627(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e7' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SpeedHudElement.calcMethod_2627(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1221(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SpeedHudElement.calcMethodHandle_875(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1392(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SpeedHudElement.class, "calcObject_1220", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(SpeedHudElement.class, "calcObject_1221", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

