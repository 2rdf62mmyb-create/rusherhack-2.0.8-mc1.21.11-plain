/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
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
import org.rusherhack.client.CipherUtil8;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.impl.KeyboardKeyManager;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class JsonArrayUtil
implements JsonSerializable {
    public final /* synthetic */ KeyboardKeyManager keyboardKeyManager;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public JsonElement getJsonElement() {
        JsonArray jsonArray;
        block2: {
            long l = longValue ^ 0x5A06CE9EDE1CL;
            JsonArrayUtil jsonArrayUtil = jsonArrayUtil2;
            jsonArray = new JsonArray();
            Setting[] settingArray = KeyboardKeyManager.getSettingArray_17();
            JsonArrayUtil jsonArrayUtil2 = jsonArrayUtil.keyboardKeyManager.getBindRegistry().object2ObjectEntrySet().iterator();
            Object object = jsonArrayUtil2;
            while (object.hasNext()) {
                Object2ObjectMap.Entry entry = (Object2ObjectMap.Entry)jsonArrayUtil2.next();
                IBindable iBindable = (IBindable)entry.getKey();
                String string = iBindable.getBindReference();
                if (!jsonArrayUtil.method(string)) {
                    object = jsonArrayUtil2;
                    continue;
                }
                JsonObject jsonObject = new JsonObject();
                long cfr_ignored_0 = 0x21CEC764D2904A2FL ^ l;
                JsonObject jsonObject2 = jsonObject;
                long cfr_ignored_1 = 0xBCF1665A20789F9L ^ l;
                jsonObject2.addProperty("bindable", string);
                jsonObject2.addProperty(CipherUtil8.calcString_1168("vPd"), ((IKey)entry.getValue()).getLabel((4 ^ 5) != 0));
                object = jsonArrayUtil2;
                JsonObject jsonObject3 = jsonObject;
                jsonArrayUtil.method(iBindable, jsonObject3);
                jsonArray.add((JsonElement)jsonObject3);
            }
            if (Setting.isEnabled_2550()) break block2;
            KeyboardKeyManager.setSettingArray_17(new Setting[1]);
        }
        return jsonArray;
    }

    public void method(IBindable iBindable, JsonObject object) {
        JsonArrayUtil jsonArrayUtil = jsonArrayUtil2;
        JsonArrayUtil jsonArrayUtil2 = object;
        object = jsonArrayUtil;
    }

    public boolean method(JsonElement object) {
        long l = longValue ^ 0x3756ACAA7032L;
        JsonArrayUtil jsonArrayUtil = object2;
        Object object2 = object;
        object = jsonArrayUtil;
        Object object3 = object2 = object2.getAsJsonArray().iterator();
        while (object3.hasNext()) {
            JsonObject jsonObject = ((JsonElement)object2.next()).getAsJsonObject();
            long cfr_ignored_0 = 0x893D954CD80F1FL ^ l;
            String string = jsonObject.get("bindable").getAsString();
            long cfr_ignored_1 = 0xF491FAB6681548DL ^ l;
            IKey iKey = GLFWConstants.fromLabel(jsonObject.get("key").getAsString());
            object3 = object2;
            object.keyboardKeyManager.setBind(string, iKey);
        }
        return true;
    }

    public JsonArrayUtil(KeyboardKeyManager object) {
        JsonArrayUtil jsonArrayUtil = object2;
        Object object2 = object;
        object = jsonArrayUtil;
        ((JsonArrayUtil)object).keyboardKeyManager = object2;
        object();
    }

    public abstract boolean method(String var1);

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                JsonArrayUtil.longValue = VectorUtil.calcUtil3_2(581200948364189948L, 7085200025884757750L, MethodHandles.lookup().lookupClass()).calcLong_10(80928966431675L);
                JsonArrayUtil.listOfObject = new Object[53];
                JsonArrayUtil.listOfString_2 = new String[53];
                JsonArrayUtil.doVoid_523();
                JsonArrayUtil.map = new HashMap<K, V>(13);
                var0 = JsonArrayUtil.longValue ^ 120245227114015L;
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
                var6_5 = "\u00b1:\t\u00c6\u00f8\u001c\u00ba\u009f7\u008a\u00ff\u00fa\u00cae3\u001eI]ldh\u00a4\u00ca\u001b\u009e\u00aa\u00d4\u00ea_7a\u0005\u0010\u00a6\u00a76\u00c5T\u00f8\u00fc\u00d3\u0096D\u009e\u0001\u00dc<V\u0095";
                var8_6 = "\u00b1:\t\u00c6\u00f8\u001c\u00ba\u009f7\u008a\u00ff\u00fa\u00cae3\u001eI]ldh\u00a4\u00ca\u001b\u009e\u00aa\u00d4\u00ea_7a\u0005\u0010\u00a6\u00a76\u00c5T\u00f8\u00fc\u00d3\u0096D\u009e\u0001\u00dc<V\u0095".length();
                var5_7 = 32;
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
                    var9_3[var7_4++] = JsonArrayUtil.calcString_405(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00e2\u00ec%\u001bl\u00d5\u00dd\u00b3K\u00e2\u0084S\u00b6\u009el\u0002 O\u0002\u00ea\u00115V`3L\u00ebIV\u00d1\u00e8gI\u00e5\u00b4\u00b3\u00f11\u00fd\u00b5C\u00fb;\u0082c\u00fc\u009f\u00ecq";
                    var8_6 = "\u00e2\u00ec%\u001bl\u00d5\u00dd\u00b3K\u00e2\u0084S\u00b6\u009el\u0002 O\u0002\u00ea\u00115V`3L\u00ebIV\u00d1\u00e8gI\u00e5\u00b4\u00b3\u00f11\u00fd\u00b5C\u00fb;\u0082c\u00fc\u009f\u00ecq".length();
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
                    var9_3[var7_4++] = JsonArrayUtil.calcString_405(var10_9).intern();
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
        JsonArrayUtil.listOfString = var9_3;
        JsonArrayUtil.listOfString_1 = new String[4];
        JsonArrayUtil.listOfString[1] = "3;\u00dd\u00d1'\u00d2\u00e7\u00b4";
        JsonArrayUtil.listOfString_2[10] = "java/lang/Boolean";
        JsonArrayUtil.listOfString_2[14] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_243(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_405(byte[] byArray) {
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

    private static String calcString_406(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4D9;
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
            JsonArrayUtil.listOfString_1[n2] = JsonArrayUtil.calcString_405(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_601(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonArrayUtil.calcString_406(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_670(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_599(long l, long l2) {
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
            case 0 -> 59;
            case 1 -> 1;
            case 2 -> 54;
            case 3 -> 20;
            case 4 -> 17;
            case 5 -> 12;
            case 6 -> 50;
            case 7 -> 21;
            case 8 -> 36;
            case 9 -> 29;
            case 10 -> 49;
            case 11 -> 22;
            case 12 -> 23;
            case 13 -> 56;
            case 14 -> 26;
            case 15 -> 43;
            case 16 -> 27;
            case 17 -> 62;
            case 18 -> 10;
            case 19 -> 16;
            case 20 -> 30;
            case 21 -> 5;
            case 22 -> 39;
            case 23 -> 55;
            case 24 -> 38;
            case 25 -> 52;
            case 26 -> 53;
            case 27 -> 51;
            case 28 -> 37;
            case 29 -> 48;
            case 30 -> 45;
            case 31 -> 4;
            case 32 -> 40;
            case 33 -> 47;
            case 34 -> 28;
            case 35 -> 13;
            case 36 -> 24;
            case 37 -> 31;
            case 38 -> 18;
            case 39 -> 2;
            case 40 -> 0;
            case 41 -> 60;
            case 42 -> 58;
            case 43 -> 63;
            case 44 -> 11;
            case 45 -> 7;
            case 46 -> 15;
            case 47 -> 61;
            case 48 -> 9;
            case 49 -> 46;
            case 50 -> 32;
            case 51 -> 44;
            case 52 -> 57;
            case 53 -> 41;
            case 54 -> 33;
            case 55 -> 35;
            case 56 -> 8;
            case 57 -> 25;
            case 58 -> 6;
            case 59 -> 34;
            case 60 -> 42;
            case 61 -> 3;
            case 62 -> 14;
            default -> 19;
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
        JsonArrayUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_523() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = " }!)\u0016],u b_U0}\");A,|\tk\u0014_&|8";
        objectArray[1] = "O\\m=X/DS|r%7WTu;";
        objectArray[2] = "@uet\u001f;\\og(\u0005/Ll,9\u0001'Jivt\f>F)`3\u0003*\u0001lg#C\tcAU\u0019\u0002 \\sc4\u0019=";
        objectArray[3] = "^mx%_fBwzyErRt1hBaT1}bCw\u001ftzr\u0003Zzzf";
        objectArray[4] = "$`O1\u001b\u00158zMm\u0001\u0001(y\u0006|\u0005\t.|\\1\u0000\r;~\u0006\u0190";
        objectArray[5] = "\u0012TJ\u0019hs\u000eNHErg\u001eM\u0003Tvo\u0018HY\u0019sk\rJ\u0003\u0137";
        objectArray[6] = "L^\u0000\u000e\u0005\u000eRV\u001aAb\u000fCM\u0017\u001bD\t";
        objectArray[7] = "!_q\u001a\b<*P`Ui2![d\u000f";
        objectArray[8] = "\f9U\u001b\fe\u00001TPEm\u001c9V\u001b!y\u00008yG\u0019k\u0016";
        objectArray[9] = "f=yMd<j5x\u0006-4v=zMI j<[\u0001i6f&";
        objectArray[10] = Boolean.TYPE;
        JsonArrayUtil.listOfString_2[10] = "java/lang/Boolean";
        objectArray[11] = "\u007f\u0007=0M5c\u001d?lW!s\u001et}S)u\u001b.0\u03fb";
        objectArray[12] = "\u0010\u0016\u001f<N,\f\f\u001d`T8\u001c\u000fVqP0\u001a\n\f<])\u0016J\r{\u0012.\u0016\n\u001c}Kw(\r\u0016vS.<\u000b\u0016fY7\u000b,\u0019|X5\u001a\u0016:sO<";
        objectArray[13] = "Fk\u0012\u007foWZq\u0010#uCJr[2rPL7\u00178sF\u0007[\u001c?yoHw\u00146xPkx\u00064";
        objectArray[14] = Void.TYPE;
        JsonArrayUtil.listOfString_2[14] = "java/lang/Void";
        objectArray[15] = ";f\u0000I^\u000e;f\u0017\u0015R\u0001!-\u0017\u000bR\u0014&\\ER\u0002";
        objectArray[16] = "fq$6\u000b3bl$'\u00163!ck0\u0011/{lfm\n8e`i7\u0016t@g`&\u0006.=Jh)\u00009{Hk3A\u001faqx:";
        objectArray[17] = "\nW\b\u0004\u001aY#n\u0014\u001e\u0018\u00059z\u0004\u001dS\u0014>i\u0002X\u000e\u0012%o\u000e\u0018\u001aY\u0002~\u0013\u0002\u0014\u00196 ";
        objectArray[18] = "6\u0012\u000e\"\r`2\u000f\u000e3\u0010`q\u0000A$\u0017|+\u000fLy\fk5\u0003C#\u0010'\u0010\u0004J2\u0000}m)B=\u0006j++A'";
        objectArray[19] = "\u0000\rmoBC\u001c\u0017o3XW\f\u0014$\"_D\nQy$DB\u0006\u0011mocS\u001b\u000bc/W";
        objectArray[20] = "\u0012mdK:;\u0016pdZ';U\u007f+M '\u000fp&\u0010;0\u0011|)J'|4{ [7&(|>";
        objectArray[21] = "d\u0016^q\rJ`\u000b^`\u0010J#\u0004\u0011w\u0017Vy\u000b\u001c*\fAg\u0007\u0013p\u0010\rB\u0000\u001aa\u0000WD\u0016\u0015v\u0002Wb\u0010";
        objectArray[22] = " \u0012]hh^\t+Arj\u0002\u0013?Qq!\u0013\u0014,W4|\u0015\u000f*[th^(;Fnf\u001e\u001ce";
        objectArray[23] = "\u0002m\u0004?d\u0012\u001ew\u0006c~\u0006\u000etMry\u0015\b1\u0001xx\u0003CV!xx\u0003\f}\u000ft";
        objectArray[24] = "{G4F7D&\u0005,\u0006\u000b\u001fAT;]q\u000b\"]w_vu(O)Gu\u0016!\u0003+@\u000b";
        objectArray[25] = "&Tg\u0018Y\u0007t\b1[\"\r!M\u0015\u000fSbq\u0001m\u000fR\u0006.Q?\u001d\"";
        objectArray[26] = "mz$:Pil(.\\\u0003op\u0003>\u0007\u0010xm,*\\Uk=u96\r9|4E";
        objectArray[27] = "Ge\\O8=\u001bd\rZY2\u0004zTa06\u0013y1\u001c0mAa[Db,\u0000\u001d\u000bJad\u0001b\fU$>~";
        objectArray[28] = "=\n\f\u0012|obZY[Fyo\\gBvqe\f\fC${\u0003\u0001\u001cO6soY\u0002^%\u0010";
        objectArray[29] = "\u00061s]}q]=j^\u001daZ}\\]{bmly]frMp\u0016P!vN;gGapN\u0001";
        objectArray[30] = "J(~\"v\u0014]%3)\u0012\u0017[t;{n\u0011]\u0019,mm\fEf<\"cO'";
        objectArray[31] = "\u0003\u0012\u001csl*C\u001c\u001b\u007f\t#RS\u0004\u00194u\u0004N\b}k%V\\x";
        objectArray[32] = "\u0001,]w\u0015\n^|\b>/\u0014C{L/S\u0012E\u0016\nwK\u001fZyJyL\u0013?";
        objectArray[33] = "(n~I:mlr`JS\u0459\u0013qpCm`l'`Tm\u0007";
        objectArray[34] = "\u0003O)y N\u0002\u001d#\u001fsH\u001e63]gB\u00048\"}qN\u001e\u007fv/c\u0018\\\u00034fv\u001fb";
        objectArray[35] = "ro\u0002K\"+ 3T\bY!uvmX=3u\n\u000e\u0001b#hnQQ01\u0018";
        objectArray[36] = "ug6JTm5i1F1b -\u0014MA~Ii;DA2r;9DR\u0002";
        objectArray[37] = "\r]\u001e\u0015ziP\u001f\u0006UF\u05387FS\u000f d\\G\u0001\u0005Fg^C\u0013^}5\\C\u0000n";
        objectArray[38] = "\u000e+s\r(SB7%\n\u0014N>op\u0003+\u001eT7\"Bjb\u0007?(\rh\b_miL\u0014";
        objectArray[39] = "73Jw\u00069l?Stf=k\u007few\u0000*\u0006:F'Y:lb\u0014f\u0018F<l\u0017.\u00199;sRtfw}o_u\n/c~L\u0016";
        objectArray[40] = "\"\u0013~\\_Af\u000f`_6\u022a\u0019\fpV\bLfZ`A\b+(\u0019}OUGp\u0007l\\6";
        objectArray[41] = "pIit6X-\u000bq4\n\u03fcJ\be`i\u0000 Ly~j";
        objectArray[42] = "f\u0016y(:\u00043\r`1\n\u03bd\nBv+zV1\u0010t+if";
        objectArray[43] = "\u0019\b\")w<DJ:iK\u03b2#\u0013o3-1H\u0012=9K";
        objectArray[44] = "rGg\u0006\r90\u000er\u00013, \u001b@AT=!\rdJ3|%F'GY$w\u0007f;\n,}HdQR~<\t\u0018\nH)<\u0014tRV8/w";
        objectArray[45] = "\u001fc\u0006\u0005\u001d8]*\u0013\u0002#+L/y\u0001Ju\u001e/\u0013Y\u00184_S\u0018\bB\"\u001d8\u0019ZHD";
        objectArray[46] = "e#h\u001c<fdqbzo`xZr8{jbZs\u0000i|\u0004-3\u001117{rcDx\r";
        objectArray[47] = "gJ\u001dwRZp\n\u001bwhLa\u0014\be\u0014\u0011L\u001c\u0007c\u0003WF\u0010\u0019t\u0019pf\necY\u0014;\u0012\u0007tTY0v";
        objectArray[48] = "U\u0004#Uu\u0017[\r%\u0014H\u001aW\u0012\rN.\u0019`\u0003)B2\u0018\\\u0005*/q\u001c\u000bQ;E)NJ\u0010G";
        objectArray[49] = ")S>3Cst\u0011&s\u007f\u0336\u0013F),\u0005\u007fqH *DB-\u0019<uA>oP)r\u007fshE3+\u0013+vT H";
        objectArray[50] = "\u0017bd4Cl\u0010}!n<|@q\u0018eV~I\rceXc\u001d61gXp-45=\u0003oGlg|B\u0013";
        objectArray[51] = "4\u001f\ba\bv{\u001bGby\u02a4\u0004\u0018\u001ehF4n@L)\u0007H=HFf\u0005\"e\u001a\u0007'y";
        Object[] objectArray2 = objectArray;
        objectArray[52] = "x ,C9.%b4\u0003\u0005\u01c1Bc8\t:c(;jH{\u001f}35H5$/15[\u0005";
    }

    private static Class calcClass_459(long l, long l2) {
        Class<?> clazz = null;
        int n = JsonArrayUtil.calcInt_599(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            JsonArrayUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1377(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1378(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1379(long l, long l2) {
        int n = JsonArrayUtil.calcInt_599(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonArrayUtil.calcClass_459(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonArrayUtil.calcClass_459(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonArrayUtil.calcField_1377(clazz3, string2, clazz2)) != null) {
                    JsonArrayUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonArrayUtil.calcField_1378(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonArrayUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonArrayUtil.calcClass_459(530636261611352L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1377(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1378(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1379(long l, long l2) {
        int n = JsonArrayUtil.calcInt_599(l, l2);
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
                clazz3 = JsonArrayUtil.calcClass_459(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonArrayUtil.calcClass_459(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonArrayUtil.calcMethod_1377(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonArrayUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonArrayUtil.calcClass_459(530636261611352L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonArrayUtil.calcMethod_1378(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonArrayUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonArrayUtil.calcClass_459(530636261611352L, 0L);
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

    private static MethodHandle calcMethodHandle_459(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'T' || c == '\u00dc' || c == '\u00e2' || c == '\u00c9') {
                field = JsonArrayUtil.calcField_1379(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'T' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = JsonArrayUtil.calcMethod_1379(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_602(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JsonArrayUtil.calcMethodHandle_459(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_671(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonArrayUtil.class, "calcObject_601", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonArrayUtil.class, "calcObject_602", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

