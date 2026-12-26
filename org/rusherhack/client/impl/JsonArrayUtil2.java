/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.io.File;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.impl.ISerializableManager;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public abstract class JsonArrayUtil2<T extends JsonSerializable>
extends JsonConfiguration
implements JsonSerializable {
    private final List<T> list;
    private static int[] listOfInt;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public JsonElement getJsonElement() {
        long l = longValue ^ 0x3A6BD469458EL;
        JsonArrayUtil2 jsonArrayUtil2 = jsonSerializable;
        JsonArray jsonArray = new JsonArray();
        boolean bl = ISerializableManager.isEnabled_749();
        JsonArrayUtil2 jsonArrayUtil22 = jsonArrayUtil2;
        Iterator<T> iterator = jsonArrayUtil22.list.iterator();
        block2: while (true) {
            Iterator<T> iterator2 = iterator;
            while (iterator2.hasNext()) {
                iterator2 = iterator;
                if (bl) continue;
                JsonSerializable jsonSerializable = (JsonSerializable)iterator2.next();
                if (jsonSerializable == null) continue block2;
                try {
                    jsonArray.add((JsonElement)jsonSerializable.serialize());
                    continue block2;
                }
                catch (Exception exception) {
                    long cfr_ignored_0 = 0x794E7B0191B7234DL ^ l;
                    Object[] objectArray = new Object[3 & 5];
                    objectArray[3 >> 2] = exception;
                    JsonConfigurationUtil.CONST_4230.error("Failed to serialize list item: " + String.valueOf(jsonSerializable), objectArray);
                    if (bl) break block2;
                    continue block2;
                }
            }
            break;
        }
        return jsonArray;
    }

    public List<T> getList() {
        long l = longValue ^ 0x6D574BDF42C1L;
        JsonArrayUtil2 jsonArrayUtil2 = this;
        return jsonArrayUtil2.list;
    }

    public JsonArrayUtil2(String object) {
        long l = longValue ^ 0x7A38E1F2DD07L;
        JsonArrayUtil2 jsonArrayUtil2 = object2;
        Object object2 = object;
        object = jsonArrayUtil2;
        long cfr_ignored_0 = 0x868A7ADF1FF34CDL ^ l;
        ((JsonConfiguration)object)(RusherHackAPI.getConfigPath().resolve((String)object2 + ".json").toFile());
        Object object3 = object;
        ((JsonArrayUtil2)object3).list = new ArrayList<T>();
    }

    public JsonArrayUtil2(File object) {
        JsonArrayUtil2 jsonArrayUtil2 = object2;
        Object object2 = object;
        object = jsonArrayUtil2;
        ((JsonConfiguration)object)((File)object2);
        Object object3 = object;
        ((JsonArrayUtil2)object3).list = new ArrayList<T>();
    }

    public void setJsonSerializable(T object) {
        long l = longValue ^ 0x254C438958C3L;
        JsonArrayUtil2 jsonArrayUtil2 = jsonArrayUtil22;
        JsonArrayUtil2<T> jsonArrayUtil22 = object;
        Object object2 = object = jsonArrayUtil2;
        ((JsonArrayUtil2)object2).list.add(jsonArrayUtil22);
    }

    public JsonArrayUtil2(String string, String object) {
        long l = longValue ^ 0x7E5EAD2AA670L;
        JsonArrayUtil2 jsonArrayUtil2 = object2;
        Object object2 = object;
        object = jsonArrayUtil2;
        long cfr_ignored_0 = 0x521C848C9EF49BECL ^ l;
        ((JsonConfiguration)object)(string + "/" + (String)object2, RusherHackAPI.getConfigPath().resolve(string).resolve((String)object2 + ".json").toFile());
        Object object3 = object;
        ((JsonArrayUtil2)object3).list = new ArrayList<T>();
    }

    public boolean calcBool_92(JsonElement object) {
        boolean bl;
        block4: {
            long l = longValue ^ 0x9B787B61795L;
            JsonArrayUtil2 jsonArrayUtil2 = object2;
            Object object2 = object;
            object = jsonArrayUtil2;
            boolean bl2 = ISerializableManager.isEnabled_750();
            Object object3 = object;
            ((JsonArrayUtil2)object3).list.clear();
            object2 = object2.getAsJsonArray().iterator();
            boolean bl3 = bl2;
            while (object2.hasNext()) {
                JsonElement jsonElement = (JsonElement)object2.next();
                try {
                    Object object4 = object;
                    bl = ((JsonArrayUtil2)object4).list.add(((JsonArrayUtil2)object).method(jsonElement));
                    if (bl3) {
                        continue;
                    }
                    break block4;
                }
                catch (Exception exception) {
                    long cfr_ignored_0 = 0x7AED7E68A722B954L ^ l;
                    Object[] objectArray = new Object[3 & 5];
                    objectArray[3 & 4] = exception;
                    JsonConfigurationUtil.CONST_4230.error("Failed to deserialize list item: " + String.valueOf(jsonElement), objectArray);
                    return 3 >> 2;
                }
            }
            bl = true;
        }
        return bl;
    }

    public abstract T method(JsonElement var1);

    public JsonArrayUtil2(String string, File object) {
        JsonArrayUtil2 jsonArrayUtil2 = object2;
        Object object2 = object;
        object = jsonArrayUtil2;
        ((JsonConfiguration)object)(string, (File)object2);
        Object object3 = object;
        ((JsonArrayUtil2)object3).list = new ArrayList<T>();
    }

    public static void setIntArray_21(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_21() {
        return listOfInt;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                JsonArrayUtil2.longValue = VectorUtil.calcUtil3_2(-2455378822751066504L, 5843778108026377247L, MethodHandles.lookup().lookupClass()).calcLong_10(76031576981448L);
                var9 = JsonArrayUtil2.longValue ^ 31697674049483L;
                JsonArrayUtil2.listOfObject = new Object[36];
                JsonArrayUtil2.listOfString_2 = new String[36];
                JsonArrayUtil2.doVoid_694();
                JsonArrayUtil2.map = new HashMap<K, V>(13);
                JsonArrayUtil2.setIntArray_21(new int[2]);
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
                var7_3 = new String[4];
                var5_4 = 0;
                var4_5 = "\u0081j\u00ea\u00d9\u00f7\u00b8\\\u00ed+d\u00e5\u00b3\u0080\u00b0\u00c08\u00c4\u00f1\u00e3n}\u00e4p\u00ed\u00a6\u0095\u00f8\u0006(q\u0015RP|<R\u00a1x\u008e\u00a2\u0010\u0099;\u00be\u0093\u00de\u00da\u001aUhR\u00da \f\u0092?g\f\u00f6h\u00e2\u00ed\nB\u0010\u00a2)\u0007 \u00e2\u00f3]\n.\u00f9\u00a9$mm\f(";
                var6_6 = "\u0081j\u00ea\u00d9\u00f7\u00b8\\\u00ed+d\u00e5\u00b3\u0080\u00b0\u00c08\u00c4\u00f1\u00e3n}\u00e4p\u00ed\u00a6\u0095\u00f8\u0006(q\u0015RP|<R\u00a1x\u008e\u00a2\u0010\u0099;\u00be\u0093\u00de\u00da\u001aUhR\u00da \f\u0092?g\f\u00f6h\u00e2\u00ed\nB\u0010\u00a2)\u0007 \u00e2\u00f3]\n.\u00f9\u00a9$mm\f(".length();
                var3_7 = 64;
                var2_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = JsonArrayUtil2.calcString_627(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "x7\u00de\u00cf\u00ca\u0094\u00db\u00a4\u00d2\u00d8\u00a5\u00f1U\u00e5\u00bc\u00ff\u009b\u00eeQ$\u00b0\u0095$@r\u00b1E\u00ae\u00b9\u00ad\u00b3\u00df0u\u00f72M\u00da\u00c1\u008e\u00b0\u00e5\u0096\u00ee\u00fdn\u00ba$\u009e1\u00a1\u00d6\u00ba\u00d6IM\u0010\u0004\u00d0(\u00d1.6|C\u00bb\u00acp\u0080y\u00dd\u00de\u00f8";
                    var6_6 = "x7\u00de\u00cf\u00ca\u0094\u00db\u00a4\u00d2\u00d8\u00a5\u00f1U\u00e5\u00bc\u00ff\u009b\u00eeQ$\u00b0\u0095$@r\u00b1E\u00ae\u00b9\u00ad\u00b3\u00df0u\u00f72M\u00da\u00c1\u008e\u00b0\u00e5\u0096\u00ee\u00fdn\u00ba$\u009e1\u00a1\u00d6\u00ba\u00d6IM\u0010\u0004\u00d0(\u00d1.6|C\u00bb\u00acp\u0080y\u00dd\u00de\u00f8".length();
                    var3_7 = 56;
                    var2_8 = -1;
lbl38:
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
lbl43:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = JsonArrayUtil2.calcString_627(var8_9).intern();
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
lbl55:
                // 1 sources

                ** continue;
            }
        }
        JsonArrayUtil2.listOfString = var7_3;
        JsonArrayUtil2.listOfString_1 = new String[4];
        JsonArrayUtil2.listOfString[1] = "\u00d8*\u00a7y\u00b6\u00e7\u0083E";
        JsonArrayUtil2.listOfString_2[4] = "java/lang/Void";
        JsonArrayUtil2.listOfString_2[6] = "java/lang/Boolean";
    }

    private static String calcString_627(byte[] byArray) {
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

    private static String calcString_628(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1BA6;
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
            JsonArrayUtil2.listOfString_1[n2] = JsonArrayUtil2.calcString_627(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_832(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonArrayUtil2.calcString_628(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_941(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_835(long l, long l2) {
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
            case 0 -> 50;
            case 1 -> 21;
            case 2 -> 27;
            case 3 -> 23;
            case 4 -> 58;
            case 5 -> 0;
            case 6 -> 62;
            case 7 -> 44;
            case 8 -> 28;
            case 9 -> 39;
            case 10 -> 51;
            case 11 -> 43;
            case 12 -> 12;
            case 13 -> 47;
            case 14 -> 26;
            case 15 -> 55;
            case 16 -> 16;
            case 17 -> 10;
            case 18 -> 32;
            case 19 -> 33;
            case 20 -> 24;
            case 21 -> 9;
            case 22 -> 34;
            case 23 -> 1;
            case 24 -> 38;
            case 25 -> 49;
            case 26 -> 29;
            case 27 -> 57;
            case 28 -> 8;
            case 29 -> 2;
            case 30 -> 56;
            case 31 -> 46;
            case 32 -> 20;
            case 33 -> 42;
            case 34 -> 13;
            case 35 -> 35;
            case 36 -> 5;
            case 37 -> 52;
            case 38 -> 7;
            case 39 -> 53;
            case 40 -> 37;
            case 41 -> 45;
            case 42 -> 11;
            case 43 -> 6;
            case 44 -> 63;
            case 45 -> 59;
            case 46 -> 18;
            case 47 -> 40;
            case 48 -> 17;
            case 49 -> 31;
            case 50 -> 19;
            case 51 -> 4;
            case 52 -> 41;
            case 53 -> 3;
            case 54 -> 15;
            case 55 -> 54;
            case 56 -> 61;
            case 57 -> 48;
            case 58 -> 25;
            case 59 -> 22;
            case 60 -> 36;
            case 61 -> 60;
            case 62 -> 30;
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
        JsonArrayUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_694() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001b_CCP=\u0010PR\f-%\u0003W[E";
        objectArray[1] = "ER?\u000fopN].@\u000e~EV*\u001a";
        objectArray[2] = "-oO\u0000:q1uM\\ e!v\u0006M'v'3DA/c+sO\u0000\u0001H-z";
        objectArray[3] = "d!\u001dYl/\u0011\u0001\u0016V}`p\u000f\u001d]y:\u0004";
        objectArray[4] = Void.TYPE;
        JsonArrayUtil2.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "\u001dEV8=.\u0003MLw_2\u0004P";
        objectArray[6] = Boolean.TYPE;
        JsonArrayUtil2.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = ",7F.&42?\\aA5#$Q;g3";
        objectArray[8] = "\u001f\u0014j\u0004t\n\u0013\u001ckO=\u0002\u000f\u0014i\u0004Y\u0016\u0013\u0015FXa\u0004\u0005";
        objectArray[9] = "a&vz1,}<t&+8m??7/0k:ez*4~8?\u02d4";
        objectArray[10] = "\u0011\u00119\\\\{\r\u000b;\u0000Fo\u001d\bp\u0011Bg\u001b\r*\\\u0471";
        objectArray[11] = "\u000b;j\u0019,3\u0017!hE6'\u0007\"#T14\u0001gaX9!\r'j\u0019\u0012)\u0003.hE";
        objectArray[12] = "\u0007\u007f/|v@\u000bw.7?H\u0017\u007f,|[\\\u000b~\u0007>tB\u0001~6";
        objectArray[13] = "(Yr73C4Cpk)W$@;z.D\"\u0005f|3_&G|c$\u0018\rXzw\u0012S5Btu(L&Iy|";
        objectArray[14] = "\u001fXIb2}\u0003BK>(i\u0013A\u0000/,a\u0015DZb)e\u0000F\u0000\u00b7";
        objectArray[15] = "Q1]\u001e# M+_B94](\u0014S>'[mIU#<_/SJ4{w\u0010_B84R*@Q39[";
        objectArray[16] = "\u0015_";
        objectArray[17] = "\u001f\u001312\u001ee\u001f\u0013sI\u0002i\u001b\u000e.\u000e\u0012\u0000FB?y\u001a}B\u0019\u007f4|`\u001f\u00018+\u0019`\u001fCC";
        objectArray[18] = "WIu6\u0012=\u0010Gh+`.\u0014Sc=`#\u000e[\u007f%\u0005#\u000e\u0019\u0004}\u000e}Q\u0013f5\u001b<R)?(_s\b\u0015u6[sn";
        objectArray[19] = "YE'\u001cyJ\u0017L!H\u0019\u043bgE(KcS\u000b\u0010hG(4";
        objectArray[20] = "=\u001ekoh\u007f;\u0016k=\u0011wj\u0014Vj b6\u001e+n{\"{xjmr};\u0012?kaw\u0006";
        objectArray[21] = "\u000f\u0015qr\u00016UJ1%{`]@O)\nnKK#|Jb\u0000,tvD9W\u0010>h@91";
        objectArray[22] = "|sZ&zM2z\\r\u001a\u0256BsUq`T.&\u0015}+3~}Gu'Y+{T\u007f\u001a";
        objectArray[23] = ">(OP\n\u0001~8\u0014Xr\u0001o&T9KV~fNDO\r>+(";
        objectArray[24] = "4TOzj n\u000b\u000f-\u0010~v\u0000\u000bxlxpmMowvr\u000b\r\u007f,~\n";
        objectArray[25] = "[&C*/+\u000b2IuOl_.Rx+v@93(~k\u00022N,%+OT";
        objectArray[26] = "~\"n4?B0+h`_\u0437@)v9cE!/~91";
        objectArray[27] = "\u0002!A$a\u001dX$W/\u001d\u050b=,Vsa\u0017\u0002&Y)~";
        objectArray[28] = "73K[z<y:M\u000f\u001a\u046c\ti_\u0016t-2?E\u001b}B2l\n[|~xr\u000e[\u001a";
        objectArray[29] = "A'\"\u0005\u0005\u001d\u0014g.Nb\u001e\u001c*\f\u0004 \n\u00160\f\u0005\u0018\u0018\u0000V{F\\\u001a\u000bi!\u0019\u001cMq";
        objectArray[30] = "[\fW$C,]\u0004Wv:,\u001c\u0007\u0010qF*\u001ajVf]$\u0018\f\u0016v\u0006,`";
        objectArray[31] = "{f^NFF5oX\u001a&\u01b0EfQ\u0019\\_)3\u0011\u0015\u00178t=\u001aAKQ*l\u001f\u0004&";
        objectArray[32] = "6\u001e<@N\u0013v\u000egH6\u0015c\u001b\u001dDF\t\n\\eJUH`\tcY_u";
        objectArray[33] = "{Pd67\u0011&\u001et'W\u00e8J\u001c5?4\u0016 I3,>+";
        objectArray[34] = "\"PCW\u000b_\u007f\u001eSFk\u0422\u0013\u001c\u0012^\bXyI\u0014M\u0002e";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "kU\u000f_\u0012\u001dm]\u000f\rk\u00174^[\u0019kG?\f\u0002\u0005W\r!\b\u0002c";
    }

    private static Class calcClass_613(long l, long l2) {
        Class<?> clazz = null;
        int n = JsonArrayUtil2.calcInt_835(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            JsonArrayUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1839(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1840(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1841(long l, long l2) {
        int n = JsonArrayUtil2.calcInt_835(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonArrayUtil2.calcClass_613(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonArrayUtil2.calcClass_613(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonArrayUtil2.calcField_1839(clazz3, string2, clazz2)) != null) {
                    JsonArrayUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonArrayUtil2.calcField_1840(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonArrayUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonArrayUtil2.calcClass_613(129241362211230L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1839(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1840(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1841(long l, long l2) {
        int n = JsonArrayUtil2.calcInt_835(l, l2);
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
                clazz3 = JsonArrayUtil2.calcClass_613(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonArrayUtil2.calcClass_613(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonArrayUtil2.calcMethod_1839(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonArrayUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonArrayUtil2.calcClass_613(129241362211230L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonArrayUtil2.calcMethod_1840(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonArrayUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonArrayUtil2.calcClass_613(129241362211230L, 0L);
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

    private static MethodHandle calcMethodHandle_613(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'n' || c == '\u00d0' || c == 't' || c == 'G') {
                field = JsonArrayUtil2.calcField_1841(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'n' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = JsonArrayUtil2.calcMethod_1841(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'P' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_833(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JsonArrayUtil2.calcMethodHandle_613(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_942(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonArrayUtil2.class, "calcObject_832", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonArrayUtil2.class, "calcObject_833", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

