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
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.THREEMode2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class TestHudElement
extends TextHudElement {
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private final NumberSetting<Double> numberSetting;
    private final ColorSetting colorSetting;
    private final BooleanSetting booleanSetting_2;
    private final EnumSetting<THREEMode2> enumSetting;
    private final BooleanSetting booleanSetting_3;
    private final StringSetting stringSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public double getScale() {
        long l = longValue ^ 0x228A68BF9CAAL;
        return super.getScale() * (Double)this.numberSetting.getValue();
    }

    public TestHudElement() {
        long l = longValue ^ 0x4A2838F4997EL;
        boolean bl = THREEMode2.isEnabled_2250();
        TestHudElement testHudElement = this;
        long cfr_ignored_0 = 0x39F7CD5230700950L ^ l;
        super("Test");
        TestHudElement testHudElement2 = this;
        long cfr_ignored_1 = 0x9776DFE49CBBAD5L ^ l;
        testHudElement.numberSetting = new NumberSetting<Double>("Scale", 1.0, 0.5, 2.0);
        TestHudElement testHudElement3 = this;
        long cfr_ignored_2 = 0x4506D016D6285AE0L ^ l;
        testHudElement2.enumSetting = new EnumSetting<THREEMode2>("TestEnum", THREEMode2.ONE);
        TestHudElement testHudElement4 = this;
        long cfr_ignored_3 = 0x48ABDD69F25F9296L ^ l;
        testHudElement.booleanSetting_1 = new BooleanSetting("Test1", (3 & 5) != 0);
        TestHudElement testHudElement5 = this;
        long cfr_ignored_4 = 0xEB0CDBF6C60D51AL ^ l;
        testHudElement.booleanSetting_2 = new BooleanSetting("Test2 but sub setting", 3 >> 1);
        TestHudElement testHudElement6 = this;
        long cfr_ignored_5 = 0x4D6F2D357847E61BL ^ l;
        testHudElement.booleanSetting_3 = new BooleanSetting("ANOTHER ONE LOL", 3 >> 1);
        TestHudElement testHudElement7 = this;
        long cfr_ignored_6 = 0x4762CF8A90865F27L ^ l;
        testHudElement.booleanSetting = new BooleanSetting("idk anymore", (3 & 5) != 0);
        TestHudElement testHudElement8 = this;
        long cfr_ignored_7 = 0x7649D2C819D43591L ^ l;
        testHudElement.colorSetting = new ColorSetting("test color", Color.CYAN);
        TestHudElement testHudElement9 = this;
        long cfr_ignored_8 = 0x5D053E5BE83146B0L ^ l;
        long cfr_ignored_9 = 0x17466DD84F7E285AL ^ l;
        testHudElement.stringSetting = new StringSetting("test string", "test");
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[3 >> 2] = this.booleanSetting_3;
        testHudElement.booleanSetting_2.addSubSettings(settingArray);
        boolean bl2 = bl;
        Setting[] settingArray2 = new Setting[2];
        settingArray2[2 & 5] = this.booleanSetting_2;
        settingArray2[3 & 5] = this.booleanSetting;
        this.booleanSetting_1.addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[5];
        settingArray3[5 >> 3] = this.numberSetting;
        settingArray3[5 >> 2] = this.enumSetting;
        settingArray3[2] = this.booleanSetting_1;
        settingArray3[3] = this.colorSetting;
        settingArray3[4] = this.stringSetting;
        this.registerSettings(settingArray3);
        this.setToggled((2 ^ 3) != 0);
        if (!bl2) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    @Override
    public String getText() {
        long l = longValue ^ 0x154AA5E2E8D0L;
        long cfr_ignored_0 = 0x5944AB4EB600BE18L ^ l;
        return "this is an epic test";
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                TestHudElement.longValue = VectorUtil.calcUtil3_2(-847192162492504042L, 1302418227897480063L, MethodHandles.lookup().lookupClass()).calcLong_10(189854778559705L);
                TestHudElement.listOfObject = new Object[46];
                TestHudElement.listOfString_2 = new String[46];
                TestHudElement.doVoid_1076();
                TestHudElement.map = new HashMap<K, V>(13);
                var0 = TestHudElement.longValue ^ 116086368630544L;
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
                var9_3 = new String[11];
                var7_4 = 0;
                var6_5 = "7\u00da\b\u00f7[\t\u00aa\u00d6\u00c7\u007f\u009a\u00f3\u0081]}\u0013\u0018\u00f0i\u00abT\f6\u00eb0o\u00ac \u00d3\u001a\b\u0092\u00ba|ZMS\u009e*]i\u00a5;a\u00a6\u00a1\u00f7\u00f8\u00a81\u0018\u00a9\u00cc\u00a8\u00fa\u0098\u00dc\u00e6\u00fe\u00b3F\u00c2\u00ad\u00a3\u0005\u00c3h\u00ba\u0002\u00a9\u00a6!\u0093\u0010\u00d4W\u00ec\u00db`L]\u0006c>\u00f0zW\u00b8T:\u0018\u00d3\u00ceM2\u009e\u00c6~*&nl\u0000\b<\u001a\u0096\u00cb\u00d0G\u00001\u0088 \u00a8 \u00e3;\u00bc\u00c0y^\u00ed\u00d8f\u00d7A#\u00b1u\u00fe\u0006\u00a6P,:59\u00f9\u0091\u0019>\u008b\u00bd6G\u00ed\u0089\u0010\u00d9&\u0019\u00040\u00af4\u00ac\u00a1\u00cay\u000b\u00e3\u00f8'\u00a0 \u001b\u00a8c\u00b9~\"\u00f4w\u007f\u00e8\u0095N\u008c\u000f,\u001c\u00b1x\u0093\u00bfn\u000e:1\u00e5\u00a1_\u001d\u00e1\u00d6\u000e=\u0018\u0091\u0094\u0019_C\u0003\u001cI\u00d5\u00c2$&\u00e0\u00b5C\u0085\u0093\u001f4\u00c4\u00bbF\u0007\u00f5(\u00df\u001a\u0099N\u0093\u00df()P\n*\n\u0013\u001f\u0012\u0012u\u00eb%%\u00de\u0082\u00fa\u00c3\u0001XqL\u00e1-\u00e7\u00cd\u00a9}\u00df\u0011\u00ed\u00d7Q\u00c3";
                var8_6 = "7\u00da\b\u00f7[\t\u00aa\u00d6\u00c7\u007f\u009a\u00f3\u0081]}\u0013\u0018\u00f0i\u00abT\f6\u00eb0o\u00ac \u00d3\u001a\b\u0092\u00ba|ZMS\u009e*]i\u00a5;a\u00a6\u00a1\u00f7\u00f8\u00a81\u0018\u00a9\u00cc\u00a8\u00fa\u0098\u00dc\u00e6\u00fe\u00b3F\u00c2\u00ad\u00a3\u0005\u00c3h\u00ba\u0002\u00a9\u00a6!\u0093\u0010\u00d4W\u00ec\u00db`L]\u0006c>\u00f0zW\u00b8T:\u0018\u00d3\u00ceM2\u009e\u00c6~*&nl\u0000\b<\u001a\u0096\u00cb\u00d0G\u00001\u0088 \u00a8 \u00e3;\u00bc\u00c0y^\u00ed\u00d8f\u00d7A#\u00b1u\u00fe\u0006\u00a6P,:59\u00f9\u0091\u0019>\u008b\u00bd6G\u00ed\u0089\u0010\u00d9&\u0019\u00040\u00af4\u00ac\u00a1\u00cay\u000b\u00e3\u00f8'\u00a0 \u001b\u00a8c\u00b9~\"\u00f4w\u007f\u00e8\u0095N\u008c\u000f,\u001c\u00b1x\u0093\u00bfn\u000e:1\u00e5\u00a1_\u001d\u00e1\u00d6\u000e=\u0018\u0091\u0094\u0019_C\u0003\u001cI\u00d5\u00c2$&\u00e0\u00b5C\u0085\u0093\u001f4\u00c4\u00bbF\u0007\u00f5(\u00df\u001a\u0099N\u0093\u00df()P\n*\n\u0013\u001f\u0012\u0012u\u00eb%%\u00de\u0082\u00fa\u00c3\u0001XqL\u00e1-\u00e7\u00cd\u00a9}\u00df\u0011\u00ed\u00d7Q\u00c3".length();
                var5_7 = 24;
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
                    var9_3[var7_4++] = TestHudElement.calcString_1110(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "!\u009cZ\u00c7\u001c\u0018k\u0087\u00d8{=\u0017\u0019-\u00ca\u00f1\u0010x1\u00ed\u0086jg11>E\u00bd\u00c8\u00d1\u00eb\u00e61";
                    var8_6 = "!\u009cZ\u00c7\u001c\u0018k\u0087\u00d8{=\u0017\u0019-\u00ca\u00f1\u0010x1\u00ed\u0086jg11>E\u00bd\u00c8\u00d1\u00eb\u00e61".length();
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
                    var9_3[var7_4++] = TestHudElement.calcString_1110(var10_9).intern();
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
        TestHudElement.listOfString = var9_3;
        TestHudElement.listOfString_1 = new String[11];
        TestHudElement.listOfString[2] = "9\u0087K`Jnc ";
        TestHudElement.listOfString[9] = "\u00b2j\u00d0\u00e71\u009c\u00d0\u00d6";
        TestHudElement.listOfString_2[5] = "java/lang/Double";
        TestHudElement.listOfString_2[8] = "java/lang/Boolean";
        TestHudElement.listOfString_2[12] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_512(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1110(byte[] byArray) {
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

    private static String calcString_1111(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x144A;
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
            TestHudElement.listOfString_1[n2] = TestHudElement.calcString_1110(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1353(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TestHudElement.calcString_1111(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1546(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1343(long l, long l2) {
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
            case 0 -> 34;
            case 1 -> 40;
            case 2 -> 19;
            case 3 -> 25;
            case 4 -> 57;
            case 5 -> 5;
            case 6 -> 7;
            case 7 -> 0;
            case 8 -> 6;
            case 9 -> 13;
            case 10 -> 9;
            case 11 -> 54;
            case 12 -> 14;
            case 13 -> 46;
            case 14 -> 36;
            case 15 -> 17;
            case 16 -> 44;
            case 17 -> 11;
            case 18 -> 10;
            case 19 -> 12;
            case 20 -> 62;
            case 21 -> 1;
            case 22 -> 41;
            case 23 -> 24;
            case 24 -> 28;
            case 25 -> 49;
            case 26 -> 20;
            case 27 -> 23;
            case 28 -> 30;
            case 29 -> 55;
            case 30 -> 8;
            case 31 -> 21;
            case 32 -> 56;
            case 33 -> 39;
            case 34 -> 16;
            case 35 -> 58;
            case 36 -> 22;
            case 37 -> 53;
            case 38 -> 42;
            case 39 -> 3;
            case 40 -> 33;
            case 41 -> 50;
            case 42 -> 27;
            case 43 -> 37;
            case 44 -> 60;
            case 45 -> 4;
            case 46 -> 29;
            case 47 -> 26;
            case 48 -> 61;
            case 49 -> 35;
            case 50 -> 38;
            case 51 -> 15;
            case 52 -> 59;
            case 53 -> 52;
            case 54 -> 63;
            case 55 -> 45;
            case 56 -> 31;
            case 57 -> 51;
            case 58 -> 2;
            case 59 -> 48;
            case 60 -> 47;
            case 61 -> 18;
            case 62 -> 43;
            default -> 32;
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
        TestHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1076() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00059?~yT\u0019#=\"c@\t v3dS\u000fe+5\u007fU\u0003%?~XD\u001e?1>l";
        objectArray[1] = "&%G5\u007fk-*Vz\u001ee&!R ";
        objectArray[2] = "}\tYdk\u0005a\u0013[8q\u0011q\u0010\u0010)u\u0019w\u0015Jdp\u001db\u0017\u0010\u0523";
        objectArray[3] = "\nw<1\u00106\u0016m>m\n\"\u0006nu|\r1\u0000+(z\u00167\fk<1,6\bg>m1&\u0011q2q\u0005";
        objectArray[4] = "\b8PjTM\u00037A%>N\u0017;Jn";
        objectArray[5] = Double.TYPE;
        TestHudElement.listOfString_2[5] = "java/lang/Double";
        objectArray[6] = "#/LH\u000e\u001c?5N\u0014\u0014\b/6\u0005\u0005\u0013\u001b)sH\t\u0011\u0004-3OH\u0019\u0011/8[\u0012\u0015\u0006\".\u0005%\u0013\u0004!<E\u00029\u0011/8[\u0012\u0015\u0006\"";
        objectArray[7] = ">\u0016\u0013\u0019\u0003\u00065\u0019\u0002V~\u001e&\u001e\u000b\u001f";
        objectArray[8] = Boolean.TYPE;
        TestHudElement.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "g\u0016\"\rNpz\u0003z/\u000f}b\u0005";
        objectArray[10] = "}3`\u000f\u0007qa)bS\u001deq*)B\u0019mw/s\u000f\u001cib-)S\u0010jv$u\u000f\u0218";
        objectArray[11] = "0e;\u001e\u001aM\u0019\\'\u0004\u0018\u0011\u0003H7\u0007S\u0000\u0004[1B\u000e\u0006\u001f]=\u0002\u001aM8L \u0018\u0014\r\f\u0012";
        objectArray[12] = Void.TYPE;
        TestHudElement.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "\u0018tET#\u0010\u0004nG\b9\u0004\u0014m\f\u0019=\f\u0012hVT8\b\u0007j\f\u053d";
        objectArray[14] = "kA\u000fkKUw[\r7QAgXF&VRa\u001d\u001b MTm]\u000fk{Ok_\r$WsaG\u001c,WG";
        objectArray[15] = "\u007fI\"o\u0011tcS 3\u000b`sPk\"\u000fhuU1o\u0002qy\u0015#$\u0002ueI o\u000btt\u0015\r4\u0007D|^($\ru";
        objectArray[16] = "?i\u000f\u001f#q4f\u001ePOr:d\u001c\u001fc";
        objectArray[17] = ">HF\u0011/W\"RDM5C2Q\u000f\\1K4TU\u0011<R8\u0014RZ)V8TF\u0011\u001eM=USl8V%SOX";
        objectArray[18] = "t)gH\u0019\u0016t)p\u0014\u0015\u0019nbp\n\u0015\fi\u0013\"SE";
        objectArray[19] = "\"L-9W\t>V/eM\u001d.UdtJ\u000e(\u0010,rD\b8L/9l:(_>bW\u0019\u000eQ$qL\u001b8L+uI\u0019";
        objectArray[20] = "Y\u0016++khp/71i4j;'2\"%m(!w\u007f#v.-7khQ?0-e(ea";
        objectArray[21] = "Q2*?k\u0014M((cq\u0000]+crv\u0013[n>tm\u0015W.*?\\\u000fK-\u001etm\u0015W.*";
        objectArray[22] = "Z\u0012iwLMF\bk+VYV\u000b :QJPN}<JL\\\u000eiwmLG\t`>m]A\u0014g7Y";
        objectArray[23] = "^\u000e\u001f\u0001wY\u0004U\u0012\u007f\u05100\u0006I\u0010\u000ft@\u0004W]\u001d\u0011";
        objectArray[24] = "<\u0015\f\u0018)8=\n\u0018C\u0019\u0002S&3%'3{RET&,o\t";
        objectArray[25] = "\u00013A\n+\"\u0007y\u0003\u000b\u0010\u027a>6\u0003Wyc\u0007j\u000bH!_\u0003;S^,f_3L\u0006\u0010";
        objectArray[26] = "l!)\u0015MF6z$kBCeBd\u0001pBuex\rDT\tuf\u001bZR5!r\u0001Z/9ciVS@o~}\u001b+";
        objectArray[27] = "Qp\u0010\u0006\nN\u001bv\u0017\u0005xv&T(U\u0011\t\u0002kW\u001f\u0017\u000e\u0001";
        objectArray[28] = "c)w;\u001dxht7rrj1r4n5zX*u=\u0017icj$b\u001f\u0014c)w;\u001dxht7rr";
        objectArray[29] = "M:O5\\PO~Kh!\u03a7tpNn\\\u0001OzPuJ";
        objectArray[30] = "h\niccI2Qd\u001djMql0yxM\r\u000bdeaBjV=\"k ";
        objectArray[31] = "v\\\u001dM+{\"O\\@G|r\\0U(h{M\u00002zx P\tBxfmBl\u0002=w\"X\u0003T co ";
        objectArray[32] = "\u0004l\u0001c\u0010l\u001ee\u0002z`,\u0007d\u001fh'<n=\u001d:\u00107\u001e?\u0003w\u0002R\u0004l\u0001c\u0010l\u001ee\u0002z`";
        objectArray[33] = "d#i\u001e0?fgmCM\u00c4]b#Vr~b*w\u001b ";
        objectArray[34] = "\u001e32\u0019qf\u001cw6D\f\u0483'#r^6 G,qL7";
        objectArray[35] = "\fW4=:\u007f\u000e\u00130`G\u03d05\u001d5f:.\u000e\u0017+},";
        objectArray[36] = "enE{`8/hBx\u0012\u03f4T:\u0002&b\"$8\u001ckpG";
        objectArray[37] = "uq\u000b$V:w5\u000fy+\u015eL;\n\u007fVkw1\u0014d@";
        objectArray[38] = "\u0002\"\"/GU\u0000f&r:\u0004;2%)B\u0001\u0005>&|\u0002nP$foUP\\'3/:";
        objectArray[39] = "h,\u0002$\u0016\ncqBmy\n4nVx\u00148:wAqyZo-YaB\u001a>rQ\u001c";
        objectArray[40] = ":\u0015t\u0010g}`Nyn\u01e5\u0014bR{\u001edd`L6\f\u0001$%]y\u0016nr8I4n";
        objectArray[41] = "xQ!\u001e\t )QwD6+y_+[J<nk'\\J0r_1 Z.dA7\u001c\u000e:~AJ\u0010L!)H%FQ5d0";
        objectArray[42] = "IH\\G(\u0014\u0012@\u001aWHIu\u0012R^!YLNZAyeH\u001f\u0002Wt\\\u0014\u0017\u001d\u000fH";
        objectArray[43] = "!\u007fC`\f #;G=q\u0242\u00185B;\fq#?\\ \u001a";
        objectArray[44] = "\u0005T.{`!\u0007\u0010*&\u001dt<B//`cL\u0016:-x";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "Ku1n\u0013NI153n\u0505r`3=U\u001f\u0003t+nU";
    }

    private static Class calcClass_963(long l, long l2) {
        Class<?> clazz = null;
        int n = TestHudElement.calcInt_1343(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TestHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2889(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2890(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2891(long l, long l2) {
        int n = TestHudElement.calcInt_1343(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = TestHudElement.calcClass_963(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TestHudElement.calcClass_963(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TestHudElement.calcField_2889(clazz3, string2, clazz2)) != null) {
                    TestHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TestHudElement.calcField_2890(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TestHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TestHudElement.calcClass_963(117671512912539L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2889(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2890(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2891(long l, long l2) {
        int n = TestHudElement.calcInt_1343(l, l2);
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
                clazz3 = TestHudElement.calcClass_963(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TestHudElement.calcClass_963(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TestHudElement.calcMethod_2889(clazz, string, clazz2, n2, classArray2)) != null) {
                        TestHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TestHudElement.calcClass_963(117671512912539L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TestHudElement.calcMethod_2890(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TestHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TestHudElement.calcClass_963(117671512912539L, 0L);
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

    private static MethodHandle calcMethodHandle_963(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'y' || c == 'o' || c == 'Z' || c == '\u00ca') {
                field = TestHudElement.calcField_2891(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'y' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Z' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TestHudElement.calcMethod_2891(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'U' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1354(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TestHudElement.calcMethodHandle_963(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1547(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TestHudElement.class, "calcObject_1353", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TestHudElement.class, "calcObject_1354", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

