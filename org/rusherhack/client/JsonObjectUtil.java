/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.SharedConstants;
import org.rusherhack.client.CipherUtil10;
import org.rusherhack.client.CipherUtil8;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3class_2350sData;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class JsonObjectUtil
implements JsonSerializable {
    private boolean boolValue;
    private String string;
    private String string_1;
    private String string_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public JsonElement getJsonElement() {
        long l = longValue ^ 0x7AB7FAD0BF69L;
        JsonObjectUtil jsonObjectUtil = jsonObjectUtil2;
        JsonObjectUtil jsonObjectUtil2 = new JsonObject();
        long cfr_ignored_0 = 0x35848D20256EF130L ^ l;
        JsonObjectUtil jsonObjectUtil3 = jsonObjectUtil2;
        long cfr_ignored_1 = 0x637478E5E9B3CF45L ^ l;
        long cfr_ignored_2 = 0x17E8616ADC2918E2L ^ l;
        jsonObjectUtil2.addProperty("lastVersion", CipherUtil10.CONST_4198);
        jsonObjectUtil3.addProperty(DrawMode.calcString_50("ketpJgQauwnki"), SharedConstants.method_16673().name());
        jsonObjectUtil3.addProperty(Vec3class_2350sData.calcString_188("u\u001a|\u0000t\u0010H\u0007w\u0013q\u0019}"), jsonObjectUtil.string_2);
        return jsonObjectUtil3;
    }

    public boolean calcBool_175(JsonElement object) {
        long l = longValue ^ 0x1B84CC255F1DL;
        int[] nArray = CipherUtil8.getIntArray_28();
        JsonObjectUtil jsonObjectUtil = jsonObjectUtil2;
        JsonObjectUtil jsonObjectUtil2 = object;
        object = jsonObjectUtil;
        boolean bl = jsonObjectUtil2.isJsonObject();
        if (nArray == null) {
            if (bl) {
                jsonObjectUtil2 = jsonObjectUtil2.getAsJsonObject();
                long cfr_ignored_0 = 0x58755B33B9EC0F28L ^ l;
                boolean bl2 = jsonObjectUtil2.has("lastVersion");
                if (nArray == null) {
                    if (bl2) {
                        long cfr_ignored_1 = 0x68BE9BD8C50A6BF1L ^ l;
                        object.string_1 = jsonObjectUtil2.get("lastVersion").getAsString();
                        int n = object.string_1.equals(CipherUtil10.CONST_4198);
                        if (nArray == null) {
                            n = n == 0 ? 3 & 5 : 0;
                        }
                        object.boolValue = n;
                    }
                    long cfr_ignored_2 = 0x7EBA707B2A807CC0L ^ l;
                    bl2 = jsonObjectUtil2.has("lastMcVersion");
                }
                if (nArray == null) {
                    if (bl2) {
                        long cfr_ignored_3 = 0x405EAE00950D8287L ^ l;
                        object.string = jsonObjectUtil2.get("lastMcVersion").getAsString();
                    }
                    long cfr_ignored_4 = 0x7328B5B9A2B9A63L ^ l;
                    bl2 = jsonObjectUtil2.has("moduleProfile");
                }
                if (nArray == null) {
                    if (bl2) {
                        long cfr_ignored_5 = 0x5AB8520343D7B29L ^ l;
                        object.string_2 = jsonObjectUtil2.get("moduleProfile").getAsString();
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    public JsonObjectUtil() {
        long l = longValue ^ 0x4D4DF73D2A4L;
        JsonObjectUtil jsonObjectUtil = this;
        long cfr_ignored_0 = 0x44A2E94E64E7E6B9L ^ l;
        this.string_1 = CipherUtil10.CONST_4198;
        this.string = SharedConstants.method_16673().name();
        jsonObjectUtil.string_2 = "construct";
        jsonObjectUtil.boolValue = 2 & 5;
    }

    public void setString(String object) {
        long l = longValue ^ 0x6877BA42917BL;
        JsonObjectUtil jsonObjectUtil = object2;
        Object object2 = object;
        object = jsonObjectUtil;
        ((JsonObjectUtil)object).string_2 = object2;
    }

    public String getString() {
        long l = longValue ^ 0x44FBE16E6B4EL;
        return this.string_2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                JsonObjectUtil.longValue = VectorUtil.calcUtil3_2(7648657422176636004L, -3864867309149506188L, MethodHandles.lookup().lookupClass()).calcLong_10(80670783260999L);
                JsonObjectUtil.listOfObject = new Object[35];
                JsonObjectUtil.listOfString_2 = new String[35];
                JsonObjectUtil.doVoid_1120();
                JsonObjectUtil.map = new HashMap<K, V>(13);
                var0 = JsonObjectUtil.longValue ^ 13152954248321L;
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
                var9_3 = new String[10];
                var7_4 = 0;
                var6_5 = "\u00d0\u009cU\u008dg'Y*t\u001e^\u00daP\u0018\u00120\u00f0\u000f\u009a\u00f00:Oh\u0018\u0012\u008a\u00eb\u00dc+0\u0000\u0090\u008f\u00c1\u0091^\u00df(Gq\u00dc\u00f3\u00c6\u00d6\u008d\u0097V' \u00c1\u00de\u008c\u00e1m(a\u00dfG\u00ab\u0010)4\u0002\u00d7\b\u00fa?\u0083\u00b7\u00b6\u00aai\u00bc\u00cb\u00d0\u0093\u008d\u00bf\u00d7\u00c8\u0018\u0018\u000fU\u0000\u00ea\u00b8\u00f5*\u000b\u0016\u0081\u0001!\u0087\u00ed88\u00fa\u008e\u00b4\"\u00a6)i\u009b \u00b5\u00d9\u008b\u008ft\u00d3Zn'Bdn\u0080\u0096\u00afu\u00e5\u0001\u00d9+\u00ea\u00e0w\u0091%\u00fb\u0014\u00b06\u00d0K\u008a \u00d3\u008b\u0018&\u00b8\u000e\\MA\u00ea\u00ba\u00faZ\u00b0\u00ae2\u00d5*\u0004\u00cb=Q \u00d1\u00a6J\u00d9\u007f\u009f\u00fc\u00d1\u00ff \u009b\u00e3\u00fe\u007fx\u0090~\u0090O\u0012\u00b2\u00f7\u00f5\u00fa$\u0090\u0007\u00a0\u009b\u00e8\u0092\u0012P\u00e9z\u00d8u]~\u00a2\u00ab\u0089\u0018\u00a2\u0098\u00d1\u00c1\u0085\u00e2(\u001dNR2\u00a7\u00d2U\u00dc\u0085t\u00e8\u0018L\u001e\u009d\u0003\u00d8";
                var8_6 = "\u00d0\u009cU\u008dg'Y*t\u001e^\u00daP\u0018\u00120\u00f0\u000f\u009a\u00f00:Oh\u0018\u0012\u008a\u00eb\u00dc+0\u0000\u0090\u008f\u00c1\u0091^\u00df(Gq\u00dc\u00f3\u00c6\u00d6\u008d\u0097V' \u00c1\u00de\u008c\u00e1m(a\u00dfG\u00ab\u0010)4\u0002\u00d7\b\u00fa?\u0083\u00b7\u00b6\u00aai\u00bc\u00cb\u00d0\u0093\u008d\u00bf\u00d7\u00c8\u0018\u0018\u000fU\u0000\u00ea\u00b8\u00f5*\u000b\u0016\u0081\u0001!\u0087\u00ed88\u00fa\u008e\u00b4\"\u00a6)i\u009b \u00b5\u00d9\u008b\u008ft\u00d3Zn'Bdn\u0080\u0096\u00afu\u00e5\u0001\u00d9+\u00ea\u00e0w\u0091%\u00fb\u0014\u00b06\u00d0K\u008a \u00d3\u008b\u0018&\u00b8\u000e\\MA\u00ea\u00ba\u00faZ\u00b0\u00ae2\u00d5*\u0004\u00cb=Q \u00d1\u00a6J\u00d9\u007f\u009f\u00fc\u00d1\u00ff \u009b\u00e3\u00fe\u007fx\u0090~\u0090O\u0012\u00b2\u00f7\u00f5\u00fa$\u0090\u0007\u00a0\u009b\u00e8\u0092\u0012P\u00e9z\u00d8u]~\u00a2\u00ab\u0089\u0018\u00a2\u0098\u00d1\u00c1\u0085\u00e2(\u001dNR2\u00a7\u00d2U\u00dc\u0085t\u00e8\u0018L\u001e\u009d\u0003\u00d8".length();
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
                    var9_3[var7_4++] = JsonObjectUtil.calcString_1163(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u009b\u00a6g-\u000e\u00f0\u00fc(\u00bf\u00fc\u0097\u0096X^\u008c\nc\u00b8\u00e2\u00c9\u0081_\u00bc\u00b5\u0018b\u00f2$\u008f.\u008bG\u00f4^P\u00e2a\u00fe\u00aa\u00c5\u00b4\u00d9\u008fD\u00f8\u00caC\u0087i";
                    var8_6 = "\u009b\u00a6g-\u000e\u00f0\u00fc(\u00bf\u00fc\u0097\u0096X^\u008c\nc\u00b8\u00e2\u00c9\u0081_\u00bc\u00b5\u0018b\u00f2$\u008f.\u008bG\u00f4^P\u00e2a\u00fe\u00aa\u00c5\u00b4\u00d9\u008fD\u00f8\u00caC\u0087i".length();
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
                    var9_3[var7_4++] = JsonObjectUtil.calcString_1163(var10_9).intern();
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
        JsonObjectUtil.listOfString = var9_3;
        JsonObjectUtil.listOfString_1 = new String[10];
        JsonObjectUtil.listOfString[5] = "K\u00ba\u00ba8\u00d8H\u00fa!dHA\u0095\u00c6\n\u0084\u00ce";
        JsonObjectUtil.listOfString[6] = "\u00a3F\u00af\u00b5m%(\u00f7\u00c7\u00d9\u00ab_\u00b2\u00d9\u0081L";
        JsonObjectUtil.listOfString_2[4] = "java/lang/Boolean";
        JsonObjectUtil.listOfString_2[14] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_536(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1163(byte[] byArray) {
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

    private static String calcString_1164(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4A35;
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
            JsonObjectUtil.listOfString_1[n2] = JsonObjectUtil.calcString_1163(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1414(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonObjectUtil.calcString_1164(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1615(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1405(long l, long l2) {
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
            case 0 -> 49;
            case 1 -> 33;
            case 2 -> 16;
            case 3 -> 52;
            case 4 -> 59;
            case 5 -> 8;
            case 6 -> 13;
            case 7 -> 19;
            case 8 -> 42;
            case 9 -> 45;
            case 10 -> 9;
            case 11 -> 58;
            case 12 -> 63;
            case 13 -> 57;
            case 14 -> 11;
            case 15 -> 1;
            case 16 -> 38;
            case 17 -> 2;
            case 18 -> 50;
            case 19 -> 60;
            case 20 -> 55;
            case 21 -> 51;
            case 22 -> 46;
            case 23 -> 15;
            case 24 -> 27;
            case 25 -> 37;
            case 26 -> 7;
            case 27 -> 21;
            case 28 -> 23;
            case 29 -> 62;
            case 30 -> 53;
            case 31 -> 6;
            case 32 -> 14;
            case 33 -> 31;
            case 34 -> 4;
            case 35 -> 24;
            case 36 -> 61;
            case 37 -> 32;
            case 38 -> 43;
            case 39 -> 18;
            case 40 -> 44;
            case 41 -> 30;
            case 42 -> 54;
            case 43 -> 48;
            case 44 -> 28;
            case 45 -> 39;
            case 46 -> 47;
            case 47 -> 3;
            case 48 -> 34;
            case 49 -> 25;
            case 50 -> 40;
            case 51 -> 26;
            case 52 -> 5;
            case 53 -> 56;
            case 54 -> 12;
            case 55 -> 41;
            case 56 -> 35;
            case 57 -> 36;
            case 58 -> 22;
            case 59 -> 17;
            case 60 -> 20;
            case 61 -> 29;
            case 62 -> 0;
            default -> 10;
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
        JsonObjectUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1120() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "t\u000eNs]Oh\u0014L/G[x\u0017\u0007>CS~\u0012]s\u02cb";
        objectArray[1] = "32\u000f\u0004\\B8=\u001eK!Z+:\u0017\u0002";
        objectArray[2] = "\u0000\bY6+\u0004\u0000\bNj'\u000b\u001aCNt'\u001e\u001d2\u001c-s";
        objectArray[3] = "RPA\u001b*bRPVG&mH\u001bVY&xOj\u0003\u0001\u007f2";
        objectArray[4] = Boolean.TYPE;
        JsonObjectUtil.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "u9u\u0007\u0017(i#w[\r<y <J\t4\u007f%f\u0007\u043c";
        objectArray[6] = "UGv\u0006\f\u001dYOwME\u0015EGu\u0006!\u0001YF^D\u000e\u001fSFo";
        objectArray[7] = "#N7jF\u000b?T56\\\u001f/W~'X\u0017)R$j]\u0013<P~6Q\u0010(Y\"j\u012d";
        objectArray[8] = "=w\rZ-K1\u007f\f\u0011dC-w\u000eZ\u0000W1v/\u0016 A=l";
        objectArray[9] = "N\u0019 H\u0016-R\u0003\"\u0014\f9B\u0000i\u0005\b1D\u00053H\u03a0";
        objectArray[10] = "\\^";
        objectArray[11] = "\r\u00110\u001f)%\u0006\u001e!PH+\r\u0015%\n";
        objectArray[12] = "G\u00111TdDG\u0011&\bhK]Z&\u0016h^Z+tO8";
        objectArray[13] = "\u001cX;&\u0015w\u0000B9z\u000fc\u0010Ark\u000bk\u0016D(&\u0006r\u001a\u0004.m\tf\u0016XrL\u0015c\u0004g3l\u0002";
        objectArray[14] = Void.TYPE;
        JsonObjectUtil.listOfString_2[14] = "java/lang/Void";
        objectArray[15] = "%DE!!#;A\t\u0011\u049bN8\u0004]t:s/\u0013\u0003";
        objectArray[16] = "\u000f8/Tf}\u000fo(PVk^(\f\u0014\rxI5#\u0000VxM0 \u001ekoZnE";
        objectArray[17] = "H\u007f)31O\u0015+~n[\u0496u984>\u0002H./j[\u000f\u000b!#!f\u0018\u001c\u007fF";
        objectArray[18] = "r=\u00139EK\" \u001bkzJ& \u001e=\u0016xrb@eA/q1\f6\u0007\u0010:3\u00071z";
        objectArray[19] = "\u0003a\u0003\u0005&\u001c\u00036\u0004\u0001\u0016\u0004DO\u0012Yp\"Uo\u0004Uje\u00040\u0018F|\u001cB3WN\u0016";
        objectArray[20] = "t~\u0006a\u001b|j{JQ\u04e9\u0011),\u0010jAh){\u0017nq";
        objectArray[21] = "*))]jOy=e\f\u0010M{;\fMw\\z-(F\u0010Xi31F-O~mTKn@r&i\\y\u001e\u0017>?H*\u0018+nmH\u007f$";
        objectArray[22] = "xWpS\u0000\u001efR<c\u0085se\u0017h\u0006\u001bNr\u00006";
        objectArray[23] = "Z)jd%_D,&T\u03a92\u0000*g,%KF)($";
        objectArray[24] = "N.}tYh\u001d:1%#l\u001e,\u0000b]g\u0016!=uJ9sllt\u00183\nl;s\u001c\u0003";
        objectArray[25] = "\u001eoi\u0016\u007fF\u001e8n\u0012OPO\u007fJV\rDEeDG-RI\u007f\u0003\u00101BHyhC%\u000e\u0019\u0003";
        objectArray[26] = "d2\u0006$\u0016dz7J\u0014\u0243\t9`\u0010/Lp97\u0017+|28}\u0002~\u0005t;2\n\u0014";
        objectArray[27] = "Vp\u000b\n\u0014C\fgQ\u000es\u0231h\"\u000bBC\u001cVw\u0006\tK!";
        objectArray[28] = "YA_h0BNV\u0001\r,\u0006XV_vAO\u0019M]k-GWQV\rzBTGQt<A\u001bO;";
        objectArray[29] = "JJ\u0012vorTO^F\u0471\u001fW\n\n#t\"@\u001dT";
        objectArray[30] = "\u0014x7?~,Gl{n\u0004'@}J)z#Lww>m})=w$|-P{tktG";
        objectArray[31] = "X\u00164bU)^]6&?\u00e1c\u001b%;Zf^\f2e";
        objectArray[32] = "8\u001fQ\u0016gH&\u001a\u001d&d%iS\u001dLcJ4DBK\r\u0015+\u0011GHbH<N@&";
        objectArray[33] = "\u0010\u001bxei\u001bKBze\u0013G!\u000e?=v\u001a\u001c\u0019(c\u0013\u0017_\u0016$(.\u0000HHA";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "\u001b\u0014:/%~P\u00161(X*F\u001c0\u0014dy\u001bDH?&%D\bu(1{!";
    }

    private static Class calcClass_1004(long l, long l2) {
        Class<?> clazz = null;
        int n = JsonObjectUtil.calcInt_1405(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            JsonObjectUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3012(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3013(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3014(long l, long l2) {
        int n = JsonObjectUtil.calcInt_1405(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonObjectUtil.calcClass_1004(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonObjectUtil.calcClass_1004(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonObjectUtil.calcField_3012(clazz3, string2, clazz2)) != null) {
                    JsonObjectUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonObjectUtil.calcField_3013(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonObjectUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonObjectUtil.calcClass_1004(826558317317210L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3012(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3013(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3014(long l, long l2) {
        int n = JsonObjectUtil.calcInt_1405(l, l2);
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
                clazz3 = JsonObjectUtil.calcClass_1004(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonObjectUtil.calcClass_1004(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonObjectUtil.calcMethod_3012(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonObjectUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonObjectUtil.calcClass_1004(826558317317210L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonObjectUtil.calcMethod_3013(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonObjectUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonObjectUtil.calcClass_1004(826558317317210L, 0L);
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

    private static MethodHandle calcMethodHandle_1004(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ed' || c == 'H' || c == 'M' || c == '\u00cc') {
                field = JsonObjectUtil.calcField_3014(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ed' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'M' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = JsonObjectUtil.calcMethod_3014(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1415(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JsonObjectUtil.calcMethodHandle_1004(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1616(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonObjectUtil.class, "calcObject_1414", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonObjectUtil.class, "calcObject_1415", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

