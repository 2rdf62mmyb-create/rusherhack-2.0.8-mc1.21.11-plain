/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.HUD;
import org.rusherhack.client.impl.IBindableUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class JsonElementUtil
implements JsonSerializable,
IBindable,
INamed {
    private final List<String> list;
    private String string;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public JsonElementUtil() {
        long l = longValue ^ 0x6C486B7F873BL;
        long cfr_ignored_0 = 0x502B880D6F81971FL ^ l;
        this.string = "unnamed";
        JsonElementUtil jsonElementUtil = this;
        this.list = new ArrayList<String>();
    }

    @Override
    public String getBindReference() {
        long l = longValue ^ 0x3A94F4123736L;
        long cfr_ignored_0 = 0x691C612F5945ED84L ^ l;
        return "macro_" + this.string;
    }

    public boolean calcBool_72(JsonElement object2) {
        long l = longValue ^ 0x33E0B630EA3EL;
        Setting[] settingArray = IBindableUtil.getSettingArray_23();
        JsonElementUtil jsonElementUtil = jsonElementUtil2;
        JsonElementUtil jsonElementUtil2 = object2;
        object2 = jsonElementUtil;
        JsonElementUtil jsonElementUtil3 = jsonElementUtil2;
        if (settingArray != null) {
            if (!jsonElementUtil3.isJsonObject()) {
                return 5 >> 3;
            }
            jsonElementUtil3 = jsonElementUtil2;
        }
        jsonElementUtil2 = jsonElementUtil3.getAsJsonObject();
        long cfr_ignored_0 = 0x13EB288702D87BE1L ^ l;
        boolean bl = jsonElementUtil2.has("name");
        if (settingArray != null) {
            if (!bl) {
                return (3 ^ 3) != 0;
            }
            long cfr_ignored_1 = 0x55EDF86EFB98E139L ^ l;
            object2.string = jsonElementUtil2.get("name").getAsString();
            long cfr_ignored_2 = 0x416C761CC57A5A00L ^ l;
            bl = jsonElementUtil2.has("commands");
        }
        if (settingArray != null) {
            if (bl) {
                long cfr_ignored_3 = 0x43E70CB8C397E831L ^ l;
                jsonElementUtil2.get("commands").getAsJsonArray().forEach(object -> {
                    long l = longValue ^ 0x4A0C7A1BD435L;
                    JsonElementUtil jsonElementUtil = jsonElementUtil2;
                    JsonElementUtil jsonElementUtil2 = object;
                    object = jsonElementUtil;
                    object.list.add(jsonElementUtil2.getAsString());
                });
            }
            bl = true;
        }
        return bl;
    }

    public List<String> getList() {
        long l = longValue ^ 0x217C78325C49L;
        return this.list;
    }

    public int hashCode() {
        long l = longValue ^ 0x5AE1BED386E1L;
        return this.string.hashCode();
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x1658617642B7L;
        return this.string;
    }

    public boolean equals(Object object) {
        long l = longValue ^ 0x3A09F5FDA4E7L;
        Setting[] settingArray = IBindableUtil.getSettingArray_23();
        JsonElementUtil jsonElementUtil = object2;
        Object object2 = object;
        object = jsonElementUtil;
        boolean bl = object2 instanceof JsonElementUtil;
        if (settingArray != null) {
            if (bl) {
                return ((JsonElementUtil)object2).string.equals(((JsonElementUtil)object).string);
            }
            bl = false;
        }
        return bl;
    }

    public JsonElement getJsonElement() {
        long l = longValue ^ 0x4F2EFA046DC1L;
        JsonElementUtil jsonElementUtil = jsonElementUtil2;
        JsonObject jsonObject = new JsonObject();
        long cfr_ignored_0 = 0x244240463BA6E778L ^ l;
        jsonObject.addProperty("name", jsonElementUtil.string);
        Setting[] settingArray = IBindableUtil.getSettingArray_23();
        JsonElementUtil jsonElementUtil2 = new JsonArray();
        jsonElementUtil.list.forEach(arg_0 -> ((JsonArray)jsonElementUtil2).add(arg_0));
        Setting[] settingArray2 = settingArray;
        JsonObject jsonObject2 = jsonObject;
        long cfr_ignored_1 = 0x7969FFE31A8F1033L ^ l;
        jsonObject2.add("commands", (JsonElement)jsonElementUtil2);
        if (settingArray2 == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
        return jsonObject2;
    }

    @Override
    public void onKeybindEvent() {
        long l = longValue ^ 0x6DFD33338552L;
        JsonElementUtil jsonElementUtil = this;
        try {
            for (String string : jsonElementUtil.list) {
                JsonConfigurationUtil.jsonConfigurationUtil.getSettingUtil3().calcEventCommand(string, (Boolean)HUD.CONST_3748.getValue());
            }
        }
        catch (Exception exception) {
            long cfr_ignored_0 = 0x76E32E36004AC1BCL ^ l;
            Object[] objectArray = new Object[2];
            objectArray[2 & 5] = jsonElementUtil.string;
            objectArray[5 >> 2] = exception;
            JsonConfigurationUtil.CONST_4230.error("Error whilst executing macro {0}", objectArray);
        }
    }

    public void setString(String object) {
        long l = longValue ^ 0x475862B3282DL;
        JsonElementUtil jsonElementUtil = object2;
        Object object2 = object;
        object = jsonElementUtil;
        ((JsonElementUtil)object).string = object2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                JsonElementUtil.longValue = VectorUtil.calcUtil3_2(7108768804439165381L, 3780611187704828403L, MethodHandles.lookup().lookupClass()).calcLong_10(214178001291226L);
                JsonElementUtil.listOfObject = new Object[63];
                JsonElementUtil.listOfString_2 = new String[63];
                JsonElementUtil.doVoid_596();
                JsonElementUtil.map = new HashMap<K, V>(13);
                var0 = JsonElementUtil.longValue ^ 105533868866024L;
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
                var6_5 = "\u00f7k`\u0018\u00e6\u008c'\u00b4\u00a5\u00ae'\u00db:vh5 W\u008e\u00ba\u000f3O\u00a4\u00d9w\u001b\u00e1\u009bj\u00d7\u00f9[\u009fB\u00d8 \u00f4\u00d1k\u0013\u00de3\u00af\u0080\\ ?\u00e5\u0010^E\u0019,\u0099\u00abs%E+\u00d5b`\u00f54\u009a\u0010\u00ae\u00a1\tJ3\u00ab\u00cc\u0016R\u008b\u00f7\u0014\\\u00f6\u001a| \u00d2\u00daa`\u00ac\u00ca\u0094O>\u001c/\u00e8\u00e0d\u00ecgL\u00f96\u00c7K\u00b8\u000fc.\u00ae\u009b\"\u008c3\u0019|@xy\u00d0\u00c8aW\u0011\u0083\u000ba\u00b2\u00e7\u00d6\u00aa0\u00bb\u00ec\u00da\u00f5\u001e\u00df @\u00b7R\u00a1\u0087n\u001ag\u0005\u00b5y'\u00de\u00eeL/sO~W\u00c4k\u000f\u00ae\u0085.\u00ca=+\u00d1\u00d7\u00d2\u00df\u00a3\u0091?\u00a8\u00fd(\u009c\u00fc\u00c0\u0010\u0088~\u00ef\u00c7\u00d6N\u0019z\u0015\u00dc\u008a\u00fd\u00f2y\u00d3}";
                var8_6 = "\u00f7k`\u0018\u00e6\u008c'\u00b4\u00a5\u00ae'\u00db:vh5 W\u008e\u00ba\u000f3O\u00a4\u00d9w\u001b\u00e1\u009bj\u00d7\u00f9[\u009fB\u00d8 \u00f4\u00d1k\u0013\u00de3\u00af\u0080\\ ?\u00e5\u0010^E\u0019,\u0099\u00abs%E+\u00d5b`\u00f54\u009a\u0010\u00ae\u00a1\tJ3\u00ab\u00cc\u0016R\u008b\u00f7\u0014\\\u00f6\u001a| \u00d2\u00daa`\u00ac\u00ca\u0094O>\u001c/\u00e8\u00e0d\u00ecgL\u00f96\u00c7K\u00b8\u000fc.\u00ae\u009b\"\u008c3\u0019|@xy\u00d0\u00c8aW\u0011\u0083\u000ba\u00b2\u00e7\u00d6\u00aa0\u00bb\u00ec\u00da\u00f5\u001e\u00df @\u00b7R\u00a1\u0087n\u001ag\u0005\u00b5y'\u00de\u00eeL/sO~W\u00c4k\u000f\u00ae\u0085.\u00ca=+\u00d1\u00d7\u00d2\u00df\u00a3\u0091?\u00a8\u00fd(\u009c\u00fc\u00c0\u0010\u0088~\u00ef\u00c7\u00d6N\u0019z\u0015\u00dc\u008a\u00fd\u00f2y\u00d3}".length();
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
                    var9_3[var7_4++] = JsonElementUtil.calcString_491(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00e4\"\u00c4\u0099V\u009c\u0084!\u00e3A\u00ea\u00b0\u00b0\u00e9a\u00dd\u00bf\u00db\u0080\u00a5\u000eH\u0000\u00e0\u0010X~\u00bb\u00d8c\u00cfm]\u00b14\u00cb\u0013\u00e0\u0096bK";
                    var8_6 = "\u00e4\"\u00c4\u0099V\u009c\u0084!\u00e3A\u00ea\u00b0\u00b0\u00e9a\u00dd\u00bf\u00db\u0080\u00a5\u000eH\u0000\u00e0\u0010X~\u00bb\u00d8c\u00cfm]\u00b14\u00cb\u0013\u00e0\u0096bK".length();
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
                    var9_3[var7_4++] = JsonElementUtil.calcString_491(var10_9).intern();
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
        JsonElementUtil.listOfString = var9_3;
        JsonElementUtil.listOfString_1 = new String[9];
        JsonElementUtil.listOfString[1] = "\u0084.\u008c\u00ffw\u00cb\u00e8\u0083N\u00b4\u00f9\u00a9\u00feF\u00e8 ";
        JsonElementUtil.listOfString[2] = "\u00b0\u00ca\u0083\u00d0xd \u00f3";
        JsonElementUtil.listOfString[4] = "|Y\u009a\u00f2X@\u009b\u00e0\u00be\u00bb\u00bc\u0093\u0099z:v";
        JsonElementUtil.listOfString_2[1] = "java/lang/Boolean";
        JsonElementUtil.listOfString_2[12] = "java/lang/Void";
        JsonElementUtil.listOfString_2[16] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_273(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_491(byte[] byArray) {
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

    private static String calcString_492(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x52AB;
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
            JsonElementUtil.listOfString_1[n2] = JsonElementUtil.calcString_491(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_698(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonElementUtil.calcString_492(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_786(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_705(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 18;
            case 2 -> 4;
            case 3 -> 36;
            case 4 -> 43;
            case 5 -> 35;
            case 6 -> 41;
            case 7 -> 40;
            case 8 -> 14;
            case 9 -> 8;
            case 10 -> 31;
            case 11 -> 62;
            case 12 -> 6;
            case 13 -> 25;
            case 14 -> 61;
            case 15 -> 39;
            case 16 -> 32;
            case 17 -> 37;
            case 18 -> 50;
            case 19 -> 28;
            case 20 -> 16;
            case 21 -> 54;
            case 22 -> 13;
            case 23 -> 47;
            case 24 -> 34;
            case 25 -> 21;
            case 26 -> 15;
            case 27 -> 10;
            case 28 -> 60;
            case 29 -> 56;
            case 30 -> 45;
            case 31 -> 46;
            case 32 -> 27;
            case 33 -> 0;
            case 34 -> 52;
            case 35 -> 63;
            case 36 -> 33;
            case 37 -> 38;
            case 38 -> 17;
            case 39 -> 9;
            case 40 -> 48;
            case 41 -> 55;
            case 42 -> 49;
            case 43 -> 23;
            case 44 -> 44;
            case 45 -> 5;
            case 46 -> 57;
            case 47 -> 22;
            case 48 -> 30;
            case 49 -> 2;
            case 50 -> 42;
            case 51 -> 59;
            case 52 -> 12;
            case 53 -> 20;
            case 54 -> 51;
            case 55 -> 7;
            case 56 -> 53;
            case 57 -> 29;
            case 58 -> 58;
            case 59 -> 11;
            case 60 -> 26;
            case 61 -> 19;
            case 62 -> 1;
            default -> 24;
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
        JsonElementUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_596() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0006\"c\"P\u0016\u001a8a~J\u0002\n;*oM\u0011\f~wiV\u0017\u0000>c\"q\u0006\u001d$mbE";
        objectArray[1] = Boolean.TYPE;
        JsonElementUtil.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "\u0006ff\fe\u001e\u001a|dP\u007f\n\n\u007f/A{\u0002\fzu\f~\u0006\u0019x/\u01d9";
        objectArray[3] = "j\u0015e&Inj\u0015rzEap^rdEtw/ =\u0015";
        objectArray[4] = "/\u000f]]<G1\u0007G\u0012]P/\u000bHHa";
        objectArray[5] = "w\u000b#\\)\u0018|\u00042\u0013H\u0016w\u000f6I";
        objectArray[6] = "\fYc3I^\u0010CaoSJ\u0000@*~WB\u0006Ep3Z[\n\u0005qiRG\u0010\u0005Mi^F6_mqH";
        objectArray[7] = "co8]<`h`)\u0012Ax{g [";
        objectArray[8] = "#*0\u0011-#?02M77/3y\\3?)6#\u00116;<4y\u0396";
        objectArray[9] = "\u00126\u0010jxb;\u000f\fpz>!\u001b\u001cs1/&\b\u001a6l)=\u000e\u0016vxb\u001a\u001f\u000blv\".A";
        objectArray[10] = "}\u001c\u0013rd4a\u0006\u0011.~ q\u0005Z?z(w\u0000\u0000r\u007f,b\u0002Z.s/v\u000b\u0006r\u0537";
        objectArray[11] = "\u0017zXH'\u0010\u001brY\u0003n\u0018\u0007z[H\n\f\u001b{z\u0004*\u001a\u0017a";
        objectArray[12] = Void.TYPE;
        JsonElementUtil.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "2\u001b$\\YP>\u0013%\u0017\u0010X\"\u001b'\\tL>\u001a\f\u001e[R4\u001a=";
        objectArray[14] = "N=,\u0011awP56^\u0003kW(";
        objectArray[15] = "\u0012\u000bD\u0017Ik\f\u0003^X\u0001k\u0016\tF\u001f\bpV)]\u0018\u0014k\u0015\u000f@";
        objectArray[16] = Integer.TYPE;
        JsonElementUtil.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "\\cc\u001fs~@yaCijPz*RnyV?h^flZ\u007fc\u001fHG\\v";
        objectArray[18] = "\u0012U-\u0015~*gu&\u001aoe\u0006{-\u0011k?r";
        objectArray[19] = "^R\u00051}PBH\u0007mgDRKL|cLTN\u00161fHALL\u04e0";
        objectArray[20] = "\"}\u000bLGQ>g\t\u0010]E.dB\u0001ZV(!\u001f\u0007AP$a\u000bLwK\"c\t\u0003[w({\u0018\u000b[C";
        objectArray[21] = "dU\"^|_xO \u0002fKhLk\u0013bCnI1^\u0451";
        objectArray[22] = "w\b:pK|k\u00128,Qh{\u0011s=U`}\u0014)pPdh\u0016s\u04a6";
        objectArray[23] = "o\u0002%kA\u0002q\n?$&\u0003`\u00112~\u0000\u0005";
        objectArray[24] = "w\u0012\u0000EpUk\b\u0002\u0019jA{\u000bI\bnI}\u000e\u0013EcPqN\u0002\u001dgNl\u0013I\u0002lT}\u0012\t\nn\u000e]\u0016\u0002\u0005vcw\r\n\nlD";
        objectArray[25] = "_[6M\u0019%CA4\u0011\u00031SB\u007f\u0000\u0004\"U\u0007=\f\f7YG6M'?WN4\u0011";
        objectArray[26] = "0\u0018]1\u001ab;\u0017L~va5\u0015N1Z";
        objectArray[27] = "{@dd>JwHe/wBk@gd\u0013VwAH8+Da";
        objectArray[28] = "\u0003[\u007f,\r\f@Itur\f:\u0003%!\u0010\u000fTY$)\re\u0000Ytr\u0018\u000bZX|or";
        objectArray[29] = "Z\u0013uWHuQ\u0018q\u0015uj\f\u00066O\u000f}'\u0018-h\bt\u0005\u007fpQ\bk\u0007\u00015I\u0005naD4S\u000ev\u001f\u0001,^\u000b\u0010";
        objectArray[30] = " rG$:\u0000n2\u001c~\\P|7ho\u0007Ck*G{\\\u0002}2[ylMv'@\u0014";
        objectArray[31] = "u\u0015\u0016;\u0016AvJ\u00046{\u045a\u0019\u001e\u0000qFF)\u0013WhD";
        objectArray[32] = "`7V\u0004.C10\u0019X^\u0014\\jEB$Ul%NW?8a;PA3\b.0EZ^";
        objectArray[33] = "S\u0006\u001d:\r3\r\u001dOBYb\u001e<M&KbbY[?Mi\u001c\u001cC2H\u000f";
        objectArray[34] = "K\fyfm/T\rk)\u0007\u00ba&\u001cntk0FO}h|N";
        objectArray[35] = "(K|L\u000bVdRiXy\u01d1\u0016\u0006bZ\u0003P&IiO\u0018=+WwY\u0014\rd\\bBy";
        objectArray[36] = "b|[o\u0015\u00113%\u001br%H`3^\u0017\u001eQp8Di[I}=\"";
        objectArray[37] = "k\bS\r\u0019\r8\u001bO\u001ag\u01d1\u0005L_\u0018\u001d\u00005\u0003T\r\u0006m<\u001a\u0002\u0007\u0018\u001fw\u0003^\u0010g\u0002`\u0003S\f\u001b\u0013a\u001b\fa";
        objectArray[38] = "tB*Un.7P!\f\u0011\u0103M\u0011)\u000f!!r_iT{G";
        objectArray[39] = "bF)\u0011a\u0007,\u0006rK\u0007W>\u0003\u0006ZEC4\u0019\bKeU8\u0003O\u001eb\\*\r2\u0010zJ3\u007f";
        objectArray[40] = "\u000feT\u00126)\u0010dF]\\\u0564b{Y\u0005,3\u0018f][%";
        objectArray[41] = "\\j3K`MRr%R\u0012Y\u000fcW\u000f~I\u0019bg@u\\\u0002\u000ff\u000bt\u0000\u00050(K/Zc?&Wo\r\r0o\u000e(0";
        objectArray[42] = "E{8Ht\u000fN+sP\u001f\u001eC,m_v\u0012z\"mOrt\u001d 8T`\u0006V9dC\u001f";
        objectArray[43] = "09\u0015\u000fhP!c\u0011CQ\u000f%?QX-\t#RD\u000e(\u0016im\u0015Wh\u000bY";
        objectArray[44] = ">tK\u0000\r\u001a`o\u0019x\u01d2&6{C\u001eIT}b\u001f\t6\u0016~u\u000fEX\u00197,Hx";
        objectArray[45] = "V/H;MG\u0015=Cb2\u02abop\u001e~HC_?\u0015kS";
        objectArray[46] = "-srrD\u001e|*2otA+7Mg\u0004]Bu`;\u0012^0>yg\u0005!";
        objectArray[47] = "@\u007fA~\u000b(Q%E22xNn2)Yv)~F/JrDv\u0002'L\u0016\u0019e\u001a=\u000fx\u0016,Cz2";
        objectArray[48] = "\u00102<H\u0005pN)n0\u053fL\u0018=4VA>S$hA>";
        objectArray[49] = "*`O!]C3&Ku9T;#\u001469\u0004- \t!\tK&5\u0012LU\u0000}9\u000f5W]?3s|H\\<d\u001ds\u0001\u0005{Y";
        objectArray[50] = "\\(S'x\u0011MrWkAFY/m\">RN%\u0013g&_KCTrpIJ1\u001fk,^5";
        objectArray[51] = "1g,\u001c\u001dT6+-\\p\u051b\f(2_\u0001_|v'X\u000bo";
        objectArray[52] = "a9gO\u001fmo!qVmy20[L\nh3&\u007fGm-2%y[]b90b6P|'&n\u0006\u001fw2=\u0003\u0006\u001cu#am\tU,d\\";
        objectArray[53] = "\u00190\u000b+\u0010;Z\"\u0000ro\u0160 c\bq_4\u001f-H*\u0005R\u00199\u0000q\u0010 R \\fo";
        objectArray[54] = "N}|v,V\u0000=',J\b\u0004\u0006a!,.\u0015&w-6iF/+ 5\u001b\r6w7J";
        objectArray[55] = "E\u0015\u0002JHpK\r\u0014S:b\u0017\ff\u000eVt\u0000\u001dVA]a\u001bpW\n\\=\u001cO\u0019J\u0007gz";
        objectArray[56] = "=\u0003N\b(=r\b[\u0013E`y\u0012^\u0016>\r;\u0010J\t#s~\bG\fE4k^Q\r7\u007fr\u0002Fr";
        objectArray[57] = "P~i=D*\u001e>2g\"z\f;Fv`n\u0006!FwX|\u0010Gnt\u001f(\u0006\"w}B{a";
        objectArray[58] = "kP\"\u0005nNeH4\u001c\u001cS=NFApJ.Xv\u000e{_55\u007f\u0017-U+G4\u000eqBT";
        objectArray[59] = "\u0003\u0004\bi=\r\u001a\rU:Z\u0006\u0005\u0007x=1\bb\u0017\f;\"\f\u000f\u001fH3$hR\fP)g\u0006]E\tnZ";
        objectArray[60] = "v\u0019k\u0001tQ5\u000b`X\u000b\u0130O\u0012:\u00035\u0001q\u0003`\u0007y";
        objectArray[61] = "\u007f\u0001\u0002$\u0004\"0\n\u0017?ir+\u0016\u001b\u0015\u000e~/m\u00112\u0017/9\u0011\u001a<\u0014hB";
        Object[] objectArray2 = objectArray;
        objectArray[62] = "`\tZ\u0004%~\u007f\bHKO\u03d7\r\u001aJ\u0018=ul\u0005K\nr";
    }

    private static Class calcClass_525(long l, long l2) {
        Class<?> clazz = null;
        int n = JsonElementUtil.calcInt_705(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            JsonElementUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1575(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1576(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1577(long l, long l2) {
        int n = JsonElementUtil.calcInt_705(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonElementUtil.calcClass_525(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonElementUtil.calcClass_525(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonElementUtil.calcField_1575(clazz3, string2, clazz2)) != null) {
                    JsonElementUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonElementUtil.calcField_1576(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonElementUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonElementUtil.calcClass_525(397368706140931L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1575(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1576(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1577(long l, long l2) {
        int n = JsonElementUtil.calcInt_705(l, l2);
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
                clazz3 = JsonElementUtil.calcClass_525(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonElementUtil.calcClass_525(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonElementUtil.calcMethod_1575(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonElementUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonElementUtil.calcClass_525(397368706140931L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonElementUtil.calcMethod_1576(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonElementUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonElementUtil.calcClass_525(397368706140931L, 0L);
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

    private static MethodHandle calcMethodHandle_525(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d8' || c == '\u00e7' || c == 'u' || c == 'N') {
                field = JsonElementUtil.calcField_1577(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = JsonElementUtil.calcMethod_1577(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_699(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JsonElementUtil.calcMethodHandle_525(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_787(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonElementUtil.class, "calcObject_698", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonElementUtil.class, "calcObject_699", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

