/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.CipherUtil7;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.GameProfileUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class JsonElementUtil2
implements JsonSerializable {
    public Date date;
    public String string;
    public static final SimpleDateFormat CONST_3375;
    public String string_1;
    public boolean boolValue;
    public String string_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                JsonElementUtil2.longValue = VectorUtil.calcUtil3_2(5732555925982637581L, -2852580310552562018L, MethodHandles.lookup().lookupClass()).calcLong_10(47835851098039L);
                var9 = JsonElementUtil2.longValue ^ 35070807088747L;
                JsonElementUtil2.listOfObject = new Object[47];
                JsonElementUtil2.listOfString_2 = new String[47];
                JsonElementUtil2.doVoid_928();
                JsonElementUtil2.map = new HashMap<K, V>(13);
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
                var7_3 = new String[13];
                var5_4 = 0;
                var4_5 = "\u0092\u00fe\u00fe\u001b\u00f2V\u00fbRX\u0012\u0084\u00f0\u00b8\u00afx\u001a\u00cc\u00e4\u0010hhy\u00ff\u00ff\u00bd\u00c5k[\u00f4.\u00ec>\u0018\u00cb\u0010\u00b0\u00f5\bY~\u008a\u0098\u008bqj\u0093\u00da\u0011\u0092\u00f16\u0000V\u00e4H\u001b\u0088\u0018S\u001a\u00f2E!U\u00f1\u001e\u008f\u0098\u00c9^0\u0099\u00b8sv\u00de\u008f?y\u0013\u0019k \u0083G;\u00db\u00b6K\u00bc\u0098\u00ea\u0086\u00f6\u00b9qv\u00df\u00daV\u0085\u00c0m\u00ec$\u00b1\u00d79\u00a1B\u00dd\r\\\u00ca\u00e1\u0010n\u00c5\"\u00e6\u0014Y\t\tql[\u0018\\\u00fb\u00ee\u0017\u0010\u0087\u00bd\u009a\u0013y\u0081\u00cbY\u001b\u00fe\u00b3=\u0012E\u0010\u00b3 7\u00b4u\u00ec[\u00e4\u009aI\u0090]&\u00c3oo\u00feC\u00f3\u00a8\u0000\u00ba\u00e4\u00a1\u00da1\u0096\u00ad\u00db\u00adEkL\u0019\u0018\u00b2\"\u00ba\u0084bK\u00fb7pD\u00b7\u001e\u001f]<NV\u0014\u00f3\u00fe\\2PA(\u00d3\u00fa\u008f j\u00a3\u001e\u00ed\u00e3\u00dftF9\u00dc\u009a\u0088\u00eb\u007f\u0088\u00f1\u0084\u009a\u009b\u00b1~\u00e5\u00f9\u009b\u00a5:V\u00af\u00d1\u00e6\u00a6R\u00cc\u00ea\u0012\u0092 \u00c6E\u0006\u009aD\u00eeU\u001fI\u008f\u00ab\u00b3\fe\u0088\u00c2xd\u00d6\\3\u00e4\u00bb\u008e}N>|9\u0094\u00ee\u00b7\u0018\u00ab\u00c5&\u00c3x\u00deNk7b\u0007\u0095\u0099\u00f0\\1zE3\u001f\u00ba0\u00b0B";
                var6_6 = "\u0092\u00fe\u00fe\u001b\u00f2V\u00fbRX\u0012\u0084\u00f0\u00b8\u00afx\u001a\u00cc\u00e4\u0010hhy\u00ff\u00ff\u00bd\u00c5k[\u00f4.\u00ec>\u0018\u00cb\u0010\u00b0\u00f5\bY~\u008a\u0098\u008bqj\u0093\u00da\u0011\u0092\u00f16\u0000V\u00e4H\u001b\u0088\u0018S\u001a\u00f2E!U\u00f1\u001e\u008f\u0098\u00c9^0\u0099\u00b8sv\u00de\u008f?y\u0013\u0019k \u0083G;\u00db\u00b6K\u00bc\u0098\u00ea\u0086\u00f6\u00b9qv\u00df\u00daV\u0085\u00c0m\u00ec$\u00b1\u00d79\u00a1B\u00dd\r\\\u00ca\u00e1\u0010n\u00c5\"\u00e6\u0014Y\t\tql[\u0018\\\u00fb\u00ee\u0017\u0010\u0087\u00bd\u009a\u0013y\u0081\u00cbY\u001b\u00fe\u00b3=\u0012E\u0010\u00b3 7\u00b4u\u00ec[\u00e4\u009aI\u0090]&\u00c3oo\u00feC\u00f3\u00a8\u0000\u00ba\u00e4\u00a1\u00da1\u0096\u00ad\u00db\u00adEkL\u0019\u0018\u00b2\"\u00ba\u0084bK\u00fb7pD\u00b7\u001e\u001f]<NV\u0014\u00f3\u00fe\\2PA(\u00d3\u00fa\u008f j\u00a3\u001e\u00ed\u00e3\u00dftF9\u00dc\u009a\u0088\u00eb\u007f\u0088\u00f1\u0084\u009a\u009b\u00b1~\u00e5\u00f9\u009b\u00a5:V\u00af\u00d1\u00e6\u00a6R\u00cc\u00ea\u0012\u0092 \u00c6E\u0006\u009aD\u00eeU\u001fI\u008f\u00ab\u00b3\fe\u0088\u00c2xd\u00d6\\3\u00e4\u00bb\u008e}N>|9\u0094\u00ee\u00b7\u0018\u00ab\u00c5&\u00c3x\u00deNk7b\u0007\u0095\u0099\u00f0\\1zE3\u001f\u00ba0\u00b0B".length();
                var3_7 = 32;
                var2_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = JsonElementUtil2.calcString_927(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00ad8\u0001\u00ff+\u009dN\u00bd\u00d9)\u00a5e\u00e1W\u009d\u00db\u00ab\u00f8\u00ad\u00ef\u00b3\u0002\u00d8\u00b7\u00e6p\u0011\u00cd\u007fP|\u00f3 \u009dp\u0098\u00e0=M\u00dd\u00b0L\u00ec;\u00a7\u00d0\u00cc\u009f\u00f1\u0099@\u00da\u0006\u00d1_v\u00f8\u00c2\u00ed\u009d\u009d\u0017\u00be\u00d0\u00b8";
                    var6_6 = "\u00ad8\u0001\u00ff+\u009dN\u00bd\u00d9)\u00a5e\u00e1W\u009d\u00db\u00ab\u00f8\u00ad\u00ef\u00b3\u0002\u00d8\u00b7\u00e6p\u0011\u00cd\u007fP|\u00f3 \u009dp\u0098\u00e0=M\u00dd\u00b0L\u00ec;\u00a7\u00d0\u00cc\u009f\u00f1\u0099@\u00da\u0006\u00d1_v\u00f8\u00c2\u00ed\u009d\u009d\u0017\u00be\u00d0\u00b8".length();
                    var3_7 = 32;
                    var2_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = JsonElementUtil2.calcString_927(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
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
        JsonElementUtil2.listOfString = var7_3;
        JsonElementUtil2.listOfString_1 = new String[13];
        3046448170439338814L ^ var9;
        JsonElementUtil2.CONST_3375 = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        JsonElementUtil2.listOfString[1] = "t\u00aeM]\u0080\u00c1F\u00d1f\u00dd\"\u00927\u009ccr";
        JsonElementUtil2.listOfString[5] = "\u00dfA\u00bc6\u00a8\u00eaj\u0088";
        JsonElementUtil2.listOfString_2[3] = "java/lang/Boolean";
        JsonElementUtil2.listOfString_2[11] = "java/lang/Void";
        JsonElementUtil2.listOfString_2[15] = "java/lang/Integer";
    }

    public JsonElementUtil2(String string, String object) {
        long l = longValue ^ 0x714800D166B3L;
        JsonElementUtil2 jsonElementUtil2 = object2;
        Object object2 = object;
        Object object3 = object = jsonElementUtil2;
        object();
        ((JsonElementUtil2)object3).boolValue = 2 & 5;
        ((JsonElementUtil2)object3).string_2 = ((JsonElementUtil2)object3).string_1 = string;
        ((JsonElementUtil2)object).string = object2;
        Object object4 = object;
        ((JsonElementUtil2)object4).date = new Date();
    }

    public JsonElementUtil2(JsonObject object) {
        long l = longValue ^ 0x7DA5490BA87FL;
        JsonElementUtil2 jsonElementUtil2 = jsonElementUtil22;
        JsonElementUtil2 jsonElementUtil22 = object;
        object = jsonElementUtil2;
        ((JsonElementUtil2)object).boolValue = 3 ^ 3;
        ((JsonElementUtil2)object).calcBool_131((JsonElement)jsonElementUtil22);
    }

    public boolean calcBool_131(JsonElement object) {
        long l = longValue ^ 0x2F2E6B43999FL;
        boolean bl = GameProfileUtil.isEnabled_408();
        JsonElementUtil2 jsonElementUtil2 = jsonElementUtil22;
        JsonElementUtil2 jsonElementUtil22 = object;
        object = jsonElementUtil2;
        boolean bl2 = jsonElementUtil22.isJsonObject();
        if (!bl) {
            if (bl2) {
                jsonElementUtil22 = jsonElementUtil22.getAsJsonObject();
                long cfr_ignored_0 = 0x78F2B10D2AC6CBDEL ^ l;
                Object object2 = object;
                long cfr_ignored_1 = 0x107551826A8AD000L ^ l;
                JsonElementUtil2 jsonElementUtil23 = jsonElementUtil22;
                long cfr_ignored_2 = 0x6BA7AAE88D1ACAC2L ^ l;
                long cfr_ignored_3 = 0xAD950FFA1F1C1A3L ^ l;
                object.string_2 = jsonElementUtil22.get("alias").getAsString();
                object.string_1 = jsonElementUtil23.get(BlockReference.calcString_20("\"\u001d2\u001c9\u000f:\u000b")).getAsString();
                object2.string = CipherUtil7.calcString_1158(jsonElementUtil23.get(StringCapture.calcString_1186("?.<<8 =+")).getAsString());
                object2.boolValue = jsonElementUtil22.get(BlockReference.calcString_20("1\u000f!\u0001%\u0007#\u000b")).getAsBoolean();
                try {
                    long cfr_ignored_4 = 0x7CB5FB2FA07C0A49L ^ l;
                    object.date = CONST_3375.parse(jsonElementUtil22.get("last-used").getAsString());
                }
                catch (Exception exception) {
                    Object object3 = object;
                    object3.date = new Date();
                }
                return true;
            }
            bl2 = false;
        }
        return bl2;
    }

    public boolean isEnabled_1925() {
        long l = longValue ^ 0x14902A87AE00L;
        long cfr_ignored_0 = 0x398F6D647B58F134L ^ l;
        return this.string.startsWith("refresh_token:");
    }

    public JsonElementUtil2(String string, String string2, String string3, Date object) {
        long l = longValue ^ 0x671EA322ED0DL;
        JsonElementUtil2 jsonElementUtil2 = object2;
        Object object2 = object;
        Object object3 = object = jsonElementUtil2;
        Object object4 = object;
        object();
        ((JsonElementUtil2)object).boolValue = 3 & 4;
        ((JsonElementUtil2)object4).string_2 = string3;
        ((JsonElementUtil2)object4).string_1 = string;
        ((JsonElementUtil2)object3).string = string2;
        ((JsonElementUtil2)object3).date = object2;
    }

    public JsonElement getJsonElement() {
        long l = longValue ^ 0x1D7645065E3CL;
        JsonElementUtil2 jsonElementUtil2 = jsonElementUtil22;
        JsonElementUtil2 jsonElementUtil22 = new JsonObject();
        boolean bl = GameProfileUtil.isEnabled_407();
        long cfr_ignored_0 = 0x6AFEF7EC9C5DD883L ^ l;
        JsonElementUtil2 jsonElementUtil23 = jsonElementUtil22;
        long cfr_ignored_1 = 0x691300E6F5AE5A0CL ^ l;
        long cfr_ignored_2 = 0x61B27C5839D1BBD6L ^ l;
        JsonElementUtil2 jsonElementUtil24 = jsonElementUtil22;
        long cfr_ignored_3 = 0xAAAE608D5996517L ^ l;
        long cfr_ignored_4 = 0x62FBCD51F70A36DDL ^ l;
        jsonElementUtil22.addProperty("alias", jsonElementUtil2.string_2);
        jsonElementUtil24.addProperty(StringCapture.calcString_1186(":<*=!.\"*"), jsonElementUtil2.string_1);
        jsonElementUtil24.addProperty(BlockReference.calcString_20("'\u000f$\u001d \u0001%\n"), CipherUtil7.calcString_1159(jsonElementUtil2.string));
        jsonElementUtil23.addProperty(StringCapture.calcString_1186(").9 =&;*"), jsonElementUtil2.boolValue);
        jsonElementUtil23.addProperty(BlockReference.calcString_20("\u00026\u001d#C\"\u001d2\n"), CONST_3375.format(jsonElementUtil2.date));
        if (!Setting.isEnabled_2550()) {
            GameProfileUtil.setBool_15(!bl);
        }
        return jsonElementUtil23;
    }

    public String getString_5() {
        long l = longValue ^ 0x4E1FB3C60411L;
        long cfr_ignored_0 = 0x75E24A37C6ABC9D6L ^ l;
        return this.string.substring("refresh_token:".length());
    }

    private static Exception calcException_11(Exception exception) {
        return exception;
    }

    private static String calcString_927(byte[] byArray) {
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

    private static String calcString_928(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x495C;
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
            JsonElementUtil2.listOfString_1[n2] = JsonElementUtil2.calcString_927(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1155(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonElementUtil2.calcString_928(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1316(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1148(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 38;
            case 2 -> 17;
            case 3 -> 13;
            case 4 -> 0;
            case 5 -> 40;
            case 6 -> 63;
            case 7 -> 45;
            case 8 -> 34;
            case 9 -> 61;
            case 10 -> 50;
            case 11 -> 37;
            case 12 -> 24;
            case 13 -> 49;
            case 14 -> 43;
            case 15 -> 54;
            case 16 -> 9;
            case 17 -> 28;
            case 18 -> 1;
            case 19 -> 10;
            case 20 -> 32;
            case 21 -> 18;
            case 22 -> 48;
            case 23 -> 2;
            case 24 -> 36;
            case 25 -> 57;
            case 26 -> 55;
            case 27 -> 41;
            case 28 -> 27;
            case 29 -> 44;
            case 30 -> 52;
            case 31 -> 7;
            case 32 -> 31;
            case 33 -> 51;
            case 34 -> 16;
            case 35 -> 8;
            case 36 -> 22;
            case 37 -> 35;
            case 38 -> 59;
            case 39 -> 19;
            case 40 -> 46;
            case 41 -> 26;
            case 42 -> 3;
            case 43 -> 14;
            case 44 -> 20;
            case 45 -> 30;
            case 46 -> 4;
            case 47 -> 12;
            case 48 -> 60;
            case 49 -> 33;
            case 50 -> 29;
            case 51 -> 15;
            case 52 -> 5;
            case 53 -> 21;
            case 54 -> 62;
            case 55 -> 56;
            case 56 -> 39;
            case 57 -> 6;
            case 58 -> 23;
            case 59 -> 42;
            case 60 -> 53;
            case 61 -> 11;
            case 62 -> 25;
            default -> 58;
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
        JsonElementUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_928() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "]\u0002>BX\u0015A\u0018<\u001eB\u0001Q\u001bw\u000fF\tW\u001e-BC\rB\u001cw\u0410";
        objectArray[1] = "b.\u0011\\$\u0016|&\u000b\u0013N\u0002|*";
        objectArray[2] = "\u0017;Wk\"\u001e\u001c4F$_\u0006\u000f3Om";
        objectArray[3] = Boolean.TYPE;
        JsonElementUtil2.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "z|\u0004y\u001e\u001eff\u0006%\u0004\nveM4\u0003\u0019p \u00102\u0018\u001f|`\u0004y?\u000eaz\n9\u000b";
        objectArray[5] = "UK\nb`WIQ\b>zCYRC/~K_W\u0019b\u0258";
        objectArray[6] = "1* \u00120M:%1]\\N4'3\u0012p";
        objectArray[7] = "O\nY!a<D\u0005Hn\n(F\u000e_4&?K";
        objectArray[8] = "(#KO\u001cN49I\u0013\u0006Z$:\u0002\u0002\u0002R\"?XO\u000fK.\u007fJ\u0004\u000fO2#IO\rT*<M\u000f\n\u0015&#KO,W(2G3\u000b]\"#I\u000f\r^";
        objectArray[9] = "sIaJ_\u001b|Pc\u0005\"\u0006tX{N5\u000emMQD\u0003\u0002x\\";
        objectArray[10] = "\u000e\u0001f\u001bo\u0013\u0002\tgP&\u001b\u001e\u0001e\u001bB\u000f\u0002\u0000DWb\u0019\u000e\u001a";
        objectArray[11] = Void.TYPE;
        JsonElementUtil2.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "p\"$Nk.l8&\u0012q:|;m\u0003u2z>7Np6o<m\u000b";
        objectArray[13] = "Wo]O|'Ku_\u0013f3[v\u0014\u0002a ]3Y\u000ec?Ys^Oo _hW\u0004`&\u0016NN\u0013g<_^[\u0011z'Jx";
        objectArray[14] = "i)y~\u0001[e!x5HSy)z~,Ge(Q<\u0003Yo(`";
        objectArray[15] = Integer.TYPE;
        JsonElementUtil2.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "b'8\nN\u001ei()E/\u0010b#-\u001f";
        objectArray[17] = "_q\u0000=\"\u001f\u0006o\n\f\u040de[qW1}\u001a\u0001%\th";
        objectArray[18] = "\u000eU:o*eWK0^\u0555\u001f\u0002A2<{'Y\u0000*n\u0012";
        objectArray[19] = ":\nkTAHaKs\u0006(\u001ff\rDMs\fq\u0010kY(IdH0QW\u00130\u0016i6";
        objectArray[20] = "H@\u000b}JV\u0017\u0010\bp2\u0013\u001fU\f}2R\u0019\u0016JwM\bMH\u0013\u0010\u000b\u0001\u0017\u0017\u0016sR\u001b\u001dIw";
        objectArray[21] = "u\u0003\u001b\u001as\nu\u001e\f\u0005\u0011\u0444N@\u0018M,P1\u001aL\u0013u7w\u0016NIvH-B\u0010\u0010\u0011";
        objectArray[22] = "\u001b\u0004R0\u0013\u0005\u001b\u0019E/qi GQgL__\u001d\u00059\u00158\u0019\u0011\u0007c\u0016GCEY:q";
        objectArray[23] = "jGU\u0013RM=W@A(\rW\u000eP\u0014\u0015F(T\u0004JL!nX\u0006\u0010O^4\fXI(";
        objectArray[24] = "[\u001c'\u0018\\\u007f\u0002\u0002-)\u0447\u0005X\u001c5D\u001c8\u0007L6I";
        objectArray[25] = "\u001dNg3ovDPm\u0002\u0198\f\u0019N0?0sC\u001anf";
        objectArray[26] = "h;-\u0003u\u001d3z5Q\u001cJ4<\u0002\u001a^^>&\f\u000b~H2<K^|Xg+/\u000bvO$@";
        objectArray[27] = "u^\u0013R\u0004**\u000e\u0010_|y,K\nV\u0000\u0017r[\u000e\u0007\u001dt+A\u0004Y|.$\bRX\u0003tpV\u000b?";
        objectArray[28] = "\u0007T\u001b,ggKK_3\u0000\u045e7\n\u0007*ff\r\t\u00150rV";
        objectArray[29] = "5f'\u0012/}\u007f4;\u0018\u0010 \u000467\u001b-k{lcEt\f=`a\u001fwsg4?F\u0010";
        objectArray[30] = "$i#^.yhvgAI\u0531\u00147?X/x.4-B;H";
        objectArray[31] = "p\u000b{8%\u000e<\u0014?'B\u011e@Ug>$\u000fzVu$0?p\u0006c.~Z*\rj0B";
        objectArray[32] = "\u0017!^\u0017\tCMu\u0000NnGS$\u001cV\u0014]H!gC\u001c^J$\r[PN\u0016N^EW\u0001I1\u0004\u0011\tX.";
        objectArray[33] = "lPy\rq\u00195Ns<\u04dbchUv\u0004(\u00001O|Z";
        objectArray[34] = "Cn\u000ec]x\u001ap\u0004R\u015b\u0002Da\u00004U8Gs\u001a ";
        objectArray[35] = "`,@}QL#(R0=\u03f4[*P [\u001fa)B:O/";
        objectArray[36] = ";\u0013c\u001ecb\u007f\u000b#\u001c[-n\u0013\"\u0017\u001c=\u0007M?\u001a=c=N-\u0000)S;\u0013c\u001ecb\u007f\u000b#\u001c[";
        objectArray[37] = "$YMy^o}GGH\u000f\u0015%GAp\u000bxwZ\u001duf)hT\u001b%\u000b{u\b\u001eH";
        objectArray[38] = "B4,VJ;\u0017>;\u0015!6\u00118\t\u0012F'\u0010.-\u0019!f\u0012ml\u000f^<F35h\u00180Di6\u0017Bd\u001a0QXH;\rh4\u0002C2\u0013T";
        objectArray[39] = "6h\u0013n\u001c4m)\u000b<um|Q\u000ek\u0013Kmq\u0018g\t\f=s\u0015jE6>a\u000f~u";
        objectArray[40] = "?%\u0017ohpj/\u0000,\u0003{m9jhl-=\"\u001528sdE[*evi}\u0000k}$\u0000";
        objectArray[41] = "\u0011\u000e72\u0011IKZikvRE\u0007as\u00166A\u0013lk\u001c\\Y_|7v";
        objectArray[42] = "\u0004$] \t\u0014_eEr`CX#r9*KR;V+\u0006,\u000f?[$P\u0016\f-A0`";
        objectArray[43] = "\u001f\u00189X\u0014iELg\u0001smZ\u001ez\u0019\bIG\u000b`eJy\u001fJg\u001a\u0010-A\u0013\u0000_\u0013v@G:\\\u0001lTw";
        objectArray[44] = "\u007fb+z\u0002\\&|!K\u0467&{b|v]Y!6\"/";
        objectArray[45] = "{#LIB8\"=Fx\u051aBw7D\u001a\u0013z,v\\Hzx&,DH@{46Px";
        Object[] objectArray2 = objectArray;
        objectArray[46] = "T&b\u0015t\u001c\u0001,uV\u001f\u0011\u0007*GQx\u0000\u0006<cZ\u001fA\u0004\u007f\"L`\u001bP!{+#\u001cW\"'\u001ag\u0004\u0017 \u001f\u001bv\u001c\u001bzzA}\u0015\u0005F";
    }

    private static Class calcClass_830(long l, long l2) {
        Class<?> clazz = null;
        int n = JsonElementUtil2.calcInt_1148(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            JsonElementUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2490(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2491(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2492(long l, long l2) {
        int n = JsonElementUtil2.calcInt_1148(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonElementUtil2.calcClass_830(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonElementUtil2.calcClass_830(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonElementUtil2.calcField_2490(clazz3, string2, clazz2)) != null) {
                    JsonElementUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonElementUtil2.calcField_2491(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonElementUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonElementUtil2.calcClass_830(1127821361973153L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2490(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2491(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2492(long l, long l2) {
        int n = JsonElementUtil2.calcInt_1148(l, l2);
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
                clazz3 = JsonElementUtil2.calcClass_830(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonElementUtil2.calcClass_830(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonElementUtil2.calcMethod_2490(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonElementUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonElementUtil2.calcClass_830(1127821361973153L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonElementUtil2.calcMethod_2491(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonElementUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonElementUtil2.calcClass_830(1127821361973153L, 0L);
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

    private static MethodHandle calcMethodHandle_830(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == '\u00ec' || c == '\u00fe' || c == '\u00a5') {
                field = JsonElementUtil2.calcField_2492(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ec' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = JsonElementUtil2.calcMethod_2492(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1156(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JsonElementUtil2.calcMethodHandle_830(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1317(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonElementUtil2.class, "calcObject_1155", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonElementUtil2.class, "calcObject_1156", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

