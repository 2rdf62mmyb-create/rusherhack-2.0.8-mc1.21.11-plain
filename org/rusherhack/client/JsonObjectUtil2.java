/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpResponse;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.CipherUtil2;
import org.rusherhack.client.CipherUtil6;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class JsonObjectUtil2 {
    private static final HashMap<String, String> CONST_4181;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public static String calcString_1165(String string) {
        long l = longValue ^ 0x127D82A6257FL;
        int[] nArray = CipherUtil6.getIntArray_27();
        HashMap<String, String> hashMap = CONST_4181;
        String string2 = string;
        if (nArray != null) {
            if (hashMap.containsKey(string2)) {
                return CONST_4181.get(string);
            }
            hashMap = CONST_4181;
            string2 = string;
        }
        long cfr_ignored_0 = 0x5192EB99FAFD18C9L ^ l;
        hashMap.put(string2, "Trying to resolve username");
        CipherUtil2.calcFuture_1(() -> {
            long l = longValue ^ 0x507052462BACL;
            String string = string;
            try {
                long cfr_ignored_0 = 0x1CD7C55216DCE58BL ^ l;
                Class<JsonObject> clazz = JsonObject.class;
                HttpResponse.BodyHandler<JsonObject> bodyHandler = WebUtils.ofJson(clazz);
                URI uRI = URI.create("https://sessionserver.mojang.com/session/minecraft/profile/" + string);
                string = WebUtils.sendGetRequest(uRI, bodyHandler);
                long cfr_ignored_1 = 0x366A1226B2B693F7L ^ l;
                String string2 = string.body().get("name").getAsString();
                CONST_4181.put(string, string2);
                return;
            }
            catch (Exception exception) {
                String string3 = string;
                CONST_4181.put(string3, string3);
                long cfr_ignored_2 = 0x36F52EB711EEA907L ^ l;
                Object[] objectArray = new Object[4 ^ 5];
                objectArray[5 >> 3] = exception;
                JsonConfigurationUtil.CONST_4230.warn("Failed to resolve username for " + string, objectArray);
                return;
            }
        });
        return string;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                JsonObjectUtil2.longValue = VectorUtil.calcUtil3_2(-2753715873831860802L, -7566112536540722222L, MethodHandles.lookup().lookupClass()).calcLong_10(38561662231055L);
                JsonObjectUtil2.listOfObject = new Object[42];
                JsonObjectUtil2.listOfString_2 = new String[42];
                JsonObjectUtil2.doVoid_1121();
                JsonObjectUtil2.map = new HashMap<K, V>(13);
                var0 = JsonObjectUtil2.longValue ^ 93829170984425L;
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
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u0017g;\u00c7\u00f4^'d\u00d0\u00d1\u00efI\u0093;\u0095\u00c5\u00aa\u00fdx^t%\u00d1\u0014\u0087\u00f3\u00ab\u000e\u00d0\u00dfL\u0013$\u001aM\u008d\u0099D>\u00c0\u0095i\u00a1S\u00f7\u00bf\u00b3F\u00bdm\u00d6U[\u00ad\u00ac\u0092\u00ac9\u000b$\u00ae\u00b9\u001f\u0088\u00d1\u001eb\u00b7\u001b\u0085\u0080PC\u009dNW\u00d1\u00dd\u00a7\u00d8}\u00d1}\f7P\u0090I\u001d\u00c3\u00bf\u00dbR\u00c7\u00e3\u00a9\u000b\u00afq\u00da\u009f\u0093\u0099c8\u0007\u0089>I\u00d7,\u001cv\u001c\u00e2\u00f8{\u00e6PP\u00af\u00c4\u00fax\u00c2\u00d2\u00a6\u0014\u00ed\u00e1X}\u00fb\u007f\u00af\u00ca-#K\u001d\u0089\u00b0\u00dfh\u00a2\u009cnn\u00d9\u001fk=N9o\u001ac6;|\u0081";
                var8_6 = "\u0017g;\u00c7\u00f4^'d\u00d0\u00d1\u00efI\u0093;\u0095\u00c5\u00aa\u00fdx^t%\u00d1\u0014\u0087\u00f3\u00ab\u000e\u00d0\u00dfL\u0013$\u001aM\u008d\u0099D>\u00c0\u0095i\u00a1S\u00f7\u00bf\u00b3F\u00bdm\u00d6U[\u00ad\u00ac\u0092\u00ac9\u000b$\u00ae\u00b9\u001f\u0088\u00d1\u001eb\u00b7\u001b\u0085\u0080PC\u009dNW\u00d1\u00dd\u00a7\u00d8}\u00d1}\f7P\u0090I\u001d\u00c3\u00bf\u00dbR\u00c7\u00e3\u00a9\u000b\u00afq\u00da\u009f\u0093\u0099c8\u0007\u0089>I\u00d7,\u001cv\u001c\u00e2\u00f8{\u00e6PP\u00af\u00c4\u00fax\u00c2\u00d2\u00a6\u0014\u00ed\u00e1X}\u00fb\u007f\u00af\u00ca-#K\u001d\u0089\u00b0\u00dfh\u00a2\u009cnn\u00d9\u001fk=N9o\u001ac6;|\u0081".length();
                var5_7 = 104;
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
                    var9_3[var7_4++] = JsonObjectUtil2.calcString_1166(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0090\u00aa\u00ae&zl\u00d1$\u001e\u00bf\f>xn==8\u00ec\u00ee'\u00b0]p\u0087\u0014Xx\u00c5?\u00dc\u00c3\u00d4\u0017\u0087\u0094\u00cfl\u0015C\u00d2\u009c|1.ot\u0000E\u00bf\u00b3\u00e5\u001c\u00c0\u00e1R\u00a3\u00cc\t\u00a7\u00ed\u0086\u00e3\u0003S\u0007\t\u00be\u0013\u00ab\u00ec\u0084\u00ea\u0094";
                    var8_6 = "\u0090\u00aa\u00ae&zl\u00d1$\u001e\u00bf\f>xn==8\u00ec\u00ee'\u00b0]p\u0087\u0014Xx\u00c5?\u00dc\u00c3\u00d4\u0017\u0087\u0094\u00cfl\u0015C\u00d2\u009c|1.ot\u0000E\u00bf\u00b3\u00e5\u001c\u00c0\u00e1R\u00a3\u00cc\t\u00a7\u00ed\u0086\u00e3\u0003S\u0007\t\u00be\u0013\u00ab\u00ec\u0084\u00ea\u0094".length();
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
                    var9_3[var7_4++] = JsonObjectUtil2.calcString_1166(var10_9).intern();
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
        JsonObjectUtil2.listOfString = var9_3;
        JsonObjectUtil2.listOfString_1 = new String[4];
        JsonObjectUtil2.CONST_4181 = new HashMap<K, V>();
        JsonObjectUtil2.listOfString_2[15] = "java/lang/Void";
        JsonObjectUtil2.listOfString_2[20] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_537(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1166(byte[] byArray) {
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

    private static String calcString_1167(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6B17;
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
            JsonObjectUtil2.listOfString_1[n2] = JsonObjectUtil2.calcString_1166(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1416(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonObjectUtil2.calcString_1167(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1617(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1406(long l, long l2) {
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
            case 0 -> 60;
            case 1 -> 57;
            case 2 -> 21;
            case 3 -> 59;
            case 4 -> 16;
            case 5 -> 49;
            case 6 -> 28;
            case 7 -> 20;
            case 8 -> 18;
            case 9 -> 17;
            case 10 -> 22;
            case 11 -> 32;
            case 12 -> 15;
            case 13 -> 3;
            case 14 -> 24;
            case 15 -> 47;
            case 16 -> 27;
            case 17 -> 2;
            case 18 -> 12;
            case 19 -> 9;
            case 20 -> 56;
            case 21 -> 25;
            case 22 -> 33;
            case 23 -> 19;
            case 24 -> 42;
            case 25 -> 8;
            case 26 -> 37;
            case 27 -> 10;
            case 28 -> 6;
            case 29 -> 31;
            case 30 -> 13;
            case 31 -> 4;
            case 32 -> 46;
            case 33 -> 62;
            case 34 -> 35;
            case 35 -> 23;
            case 36 -> 45;
            case 37 -> 43;
            case 38 -> 7;
            case 39 -> 0;
            case 40 -> 50;
            case 41 -> 5;
            case 42 -> 14;
            case 43 -> 11;
            case 44 -> 54;
            case 45 -> 30;
            case 46 -> 44;
            case 47 -> 51;
            case 48 -> 53;
            case 49 -> 38;
            case 50 -> 52;
            case 51 -> 34;
            case 52 -> 26;
            case 53 -> 41;
            case 54 -> 39;
            case 55 -> 29;
            case 56 -> 58;
            case 57 -> 63;
            case 58 -> 48;
            case 59 -> 36;
            case 60 -> 61;
            case 61 -> 1;
            case 62 -> 40;
            default -> 55;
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
        JsonObjectUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1121() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "m\u001d\u0007hdNb\b_\\\u0018i";
        objectArray[1] = "^^W4\n\u0014UQF{w\fFVO2";
        objectArray[2] = "gU\u0019'z\nk]\u0018l3\u0002wU\u001a'W\u0016kT1ex\baT\u0000";
        objectArray[3] = ".\u0010\nD\u0016D2\n\b\u0018\fP\"\tC\t\bX$\f\u0019D\u031f";
        objectArray[4] = "\f,2Me\"\u0012$(\u0002\u00036\u0015%\tM;";
        objectArray[5] = "\u0017A\u0005\u001d\b\u0000\u001bI\u0004VA\b\u0007A\u0006\u001d%\u001c\u001b@'Q\u0005\n\u0017Z";
        objectArray[6] = "\fq\u0004=\u0017Y\u0010k\u0006a\rM\u0000hMp\tE\u0006m\u0017=\u043a";
        objectArray[7] = ".Ry\u0017(H2H{K2\\\"K0Z5O$\u000erV=Z(Ny\u0017\u0016R&G{K";
        objectArray[8] = "\u0011\u0019\u0007py\u000f\r\u0003\u0005,c\u001b\u001d\u0000N=g\u0013\u001b\u0005\u0014pj\n\u0017E\u0015*b\u0016\rE7;i/\n\u0002\f-";
        objectArray[9] = ".\u001f\fYiP!\nTP3J4P2L3N\u0016\u001b\tH(P7\u001b^z(Z=6\u001bV#R!\f";
        objectArray[10] = "\f\u0003A9v\n\u0003\u0016\u00190,\u0010\u0016L\u007f,,\u00144\u0007D(7\n\u0015\u0007";
        objectArray[11] = "s\u0003n\u0006Nfx\f\u007fI#fx\u0011k";
        objectArray[12] = "\u0015\u000b(i\u001eh\u001e\u00049&\u007ff\u0015\u000f=|";
        objectArray[13] = "\u0014oe(PN\bugtJZ\u0018v,eMI\u001e3niE\\\u0012se(kw\u0014z";
        objectArray[14] = "!Y9L\u007fRTy2Cn\u001d5w9HjGA";
        objectArray[15] = Void.TYPE;
        JsonObjectUtil2.listOfString_2[15] = "java/lang/Void";
        objectArray[16] = "\u00121\u001e\u0002\t'\u000e+\u001c^\u00133\u001e(WO\u0017;\u0018-\r\u0002\u001a\"\u0014m\u000bI\u00156\u00181Wh\t3\n\u000e\u0016H\u001e";
        objectArray[17] = "\u001a?'\u0012\u0001=\u0006%%N\u001b)\u0016&n_\u001f!\u0010#4\u0012\u0127";
        objectArray[18] = "\u0007N\tAiD\fA\u0018\u000e\u0015]\u0003A\u001eB+M";
        objectArray[19] = "Z\u001b\u000ex<]D\u0013\u00147qG^\u0019\rk`M^\u000eV_g\\E\b\u001d";
        objectArray[20] = Boolean.TYPE;
        JsonObjectUtil2.listOfString_2[20] = "java/lang/Boolean";
        objectArray[21] = "2~Fi\nD.dD5\u0010P>g\u000f$\u0014X8bUi\u0263";
        objectArray[22] = "c:";
        objectArray[23] = "x\u007f\u0004\u00196Dx\u007f\u0013E:Kb4\u0013[:^eEA\u0002j";
        objectArray[24] = ",\u0002Fz$ 0\u0018D&>4 \u001b\u000f79'&^B;;8\"\u001eEz&',\u0013D'%<-\u0017\u000f\u001798.\u0011O0\u0006',\u0013D'%<-\u0017r=8>";
        objectArray[25] = "l\u0005)5^H/\u001crJG\u000f<\f5',\r.\u0015r)@\u001b>\u0017IwL\u0015.\u0017t4UNQ";
        objectArray[26] = "hP\u000eL}no\u0016\u000b\\Ll<P?]\u0017\u007f+M\u0010IL{.\\ME m>^v";
        objectArray[27] = "C:%\u0012\u0019v\u001e40Qg\u0289ynj\u0016Wy\u0019,6V\u0005";
        objectArray[28] = "\u0006ll~S^D0,,.QP!T~K^Tgm\"\u0012F^]d+NW\u0007d8rV]=";
        objectArray[29] = "m.3\u0015g\u0014h3e\u001f\t\u0002; ^\u000bv\u001dm?2\u001df\u001fVe\"\u000bc\\;bd\u000esm";
        objectArray[30] = "cqR.^\u0018 jB54\u054b_.QpQ\u001c:x\u0019,\u0005";
        objectArray[31] = "ll===8u53&G\u017e\u00078#?v(7m:~|Hk+(:?5nl\"xG";
        objectArray[32] = "Z\u00028?_(\u0005\u001an2:+\n\u0018k\u0000W,=\u0013~2W+\u001b~:/Z/\u0015Cy6\u0001PY\u001174Qk\u0002\u0012m6:o\u000eAn!SkZ\u001afO";
        objectArray[33] = "\u0018T\n\u00047\u007fZ\bJVJtD\u0003N]+yX&_EJ/F\u0005[\u000ess\u001f\u001dQ4'tYZ\\\b)\u007fB\u00172";
        objectArray[34] = "b@Gj4\u0004=X\u0011gQ\u001b1~\u0003}7|o\u0002Dhj\u0005gAFtQB0\f\u0003qj\u00193V\u0001\u001a";
        objectArray[35] = "A[\u007fr\u0006~E\u000f$zh}\u0019^1\u001bXr\u001e[z\"\u0004+\u0006Q@";
        objectArray[36] = "!i\u000b8q(w(\u000b2\u001d\u0213O:\u00024ptve\u0004er\u0012";
        objectArray[37] = "N\\s\u0019\u0002\u001eEZ}\b`\u001f\u0016\u001agg\u0018\u001f\u000f[b\u000b\u000e\u000f\r`hY\u000eQD\u0010>\\\u000f\r\u007f\tb\u0000\t\n\u001a\u00129\u001b\u001c`";
        objectArray[38] = "j-Sg\u0019\u0004x9Sk~G\u00003@{E\bl%Py~\u0013\u007f;\u0004h\u0012\u0005o9?";
        objectArray[39] = "Kh\u001bH\u000bq\u0016f\u000e\u000bujqh\u0000MJs\u001b9\u001cEM\u0003\u001eb\\K\u0005iO~TLu";
        objectArray[40] = "Wo\u001f\u000eIUYrZJ(B8n\u001dC\u0013\rTx\rA(\u0016GfYPD\u0000Wdb";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "to\u0017knM63W9\u0013U2\"/kvM&d\u00167/U,^\u001f>sDugCgkNOnJ;z\u0017v2\u0013#p-";
    }

    private static Class calcClass_1005(long l, long l2) {
        Class<?> clazz = null;
        int n = JsonObjectUtil2.calcInt_1406(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            JsonObjectUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3015(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3016(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3017(long l, long l2) {
        int n = JsonObjectUtil2.calcInt_1406(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonObjectUtil2.calcClass_1005(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonObjectUtil2.calcClass_1005(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonObjectUtil2.calcField_3015(clazz3, string2, clazz2)) != null) {
                    JsonObjectUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonObjectUtil2.calcField_3016(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonObjectUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonObjectUtil2.calcClass_1005(875898153148952L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3015(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3016(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3017(long l, long l2) {
        int n = JsonObjectUtil2.calcInt_1406(l, l2);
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
                clazz3 = JsonObjectUtil2.calcClass_1005(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonObjectUtil2.calcClass_1005(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonObjectUtil2.calcMethod_3015(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonObjectUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonObjectUtil2.calcClass_1005(875898153148952L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonObjectUtil2.calcMethod_3016(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonObjectUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonObjectUtil2.calcClass_1005(875898153148952L, 0L);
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

    private static MethodHandle calcMethodHandle_1005(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fd' || c == '\u00df' || c == '\u00c5' || c == 'd') {
                field = JsonObjectUtil2.calcField_3017(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = JsonObjectUtil2.calcMethod_3017(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1417(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JsonObjectUtil2.calcMethodHandle_1005(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1618(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonObjectUtil2.class, "calcObject_1416", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonObjectUtil2.class, "calcObject_1417", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

