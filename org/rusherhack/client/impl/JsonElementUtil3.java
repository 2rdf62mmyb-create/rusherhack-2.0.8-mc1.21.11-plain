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
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.impl.JsonArrayUtil;
import org.rusherhack.client.impl.JsonElementUtil;
import org.rusherhack.client.impl.KeyboardKeyManager;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3class_2350sData;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class JsonElementUtil3
extends JsonArrayUtil {
    public final /* synthetic */ KeyboardKeyManager keyboardKeyManager;
    private static final String CONST_4104;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public boolean method(String object) {
        long l = longValue ^ 0x75EED7D736DEL;
        JsonElementUtil3 jsonElementUtil3 = object2;
        Object object2 = object;
        object = jsonElementUtil3;
        long cfr_ignored_0 = 0x79F42CBD02CD56DAL ^ l;
        return ((String)object2).toLowerCase().startsWith("macro_");
    }

    public JsonElementUtil3(KeyboardKeyManager object) {
        JsonElementUtil3 jsonElementUtil3 = object2;
        Object object2 = object;
        object = jsonElementUtil3;
        ((JsonElementUtil3)object).keyboardKeyManager = object2;
        ((JsonArrayUtil)object)((KeyboardKeyManager)object2);
    }

    @Override
    public boolean method(JsonElement object) {
        boolean bl;
        block4: {
            long l = longValue ^ 0x4338F1A8E2EBL;
            Setting[] settingArray = KeyboardKeyManager.getSettingArray_17();
            JsonElementUtil3 jsonElementUtil3 = object2;
            object = object.getAsJsonArray().iterator();
            Iterator iterator = object;
            while (iterator.hasNext()) {
                JsonObject jsonObject = ((JsonElement)object.next()).getAsJsonObject();
                long cfr_ignored_0 = 0x516CD0079C424714L ^ l;
                Object object2 = jsonObject.get("bindable").getAsString();
                long cfr_ignored_1 = 0x6A01D7D096DD2959L ^ l;
                IKey iKey = GLFWConstants.fromLabel(jsonObject.get("key").getAsString());
                Object object3 = object2;
                long cfr_ignored_2 = 0x2F06F588FADAE87AL ^ l;
                String string = "macro_";
                if (settingArray != null) {
                    bl = ((String)object3).startsWith(string);
                    if (settingArray == null) break block4;
                    if (!bl) {
                        iterator = object;
                        continue;
                    }
                    object3 = object2;
                    long cfr_ignored_3 = 0x79F41A6B24B282EFL ^ l;
                    string = "macro_";
                }
                object2 = ((String)object3).substring(string.length());
                JsonElementUtil jsonElementUtil = new JsonElementUtil();
                iterator = object;
                long cfr_ignored_4 = 0x7A9DBFEE318F29F0L ^ l;
                jsonElementUtil.setString((String)object2);
                jsonElementUtil3.keyboardKeyManager.register(jsonElementUtil, iKey);
                jsonElementUtil.calcBool_72(jsonObject.get(Vec3class_2350sData.calcString_188("u\u0014{\u0007w")));
            }
            bl = true;
        }
        return bl;
    }

    @Override
    public void method(IBindable iBindable, JsonObject jsonObject) {
        long l = longValue ^ 0x4516394D4952L;
        Setting[] settingArray = KeyboardKeyManager.getSettingArray_17();
        JsonElementUtil3 jsonElementUtil3 = jsonSerializable;
        IBindable iBindable2 = iBindable;
        if (settingArray != null) {
            if (iBindable2 instanceof JsonElementUtil) {
                iBindable2 = iBindable;
            } else {
                return;
            }
        }
        JsonSerializable jsonSerializable = (JsonElementUtil)iBindable2;
        long cfr_ignored_0 = 0x26C96FEFF6D09529L ^ l;
        jsonObject.add("macro", ((JsonElementUtil)jsonSerializable).getJsonElement());
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                JsonElementUtil3.longValue = VectorUtil.calcUtil3_2(7532788808400719126L, -2411170104952530573L, MethodHandles.lookup().lookupClass()).calcLong_10(16933842658785L);
                JsonElementUtil3.listOfObject = new Object[43];
                JsonElementUtil3.listOfString_2 = new String[43];
                JsonElementUtil3.doVoid_1087();
                JsonElementUtil3.map = new HashMap<K, V>(13);
                var0 = JsonElementUtil3.longValue ^ 87854127616135L;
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
                var9_3 = new String[7];
                var7_4 = 0;
                var6_5 = "1&\u00d2F\u00d7\u00c7\u008cHv\u00edh\u00f1\u00bd\u00acKj\u0010H\u00fe\u0012:\u00e7u4J\r\u008f\u0010\u00a0\u0097\u009e\u00d2\u0004\u0010}K\u00f2\u00ca9\u0083\u00b4nRGn\u0087u\u00d0\u00a7\u001c\u0010\u0019g\u00a2\u00fd\u00b4\u00ce\u00de'\u00cfWs\u0016C\u00ca\u00f4! \u00ffD\u00b2\u00ce[\u00dd\n_\u00cd(\u0081\u00d7\b\u00c3\u0019\u00e7\u00c9p\u0081U`\u00b5\u009c\u0085p\u00a9A\u00cd\u00e5\u00a6\u00c7\u001d";
                var8_6 = "1&\u00d2F\u00d7\u00c7\u008cHv\u00edh\u00f1\u00bd\u00acKj\u0010H\u00fe\u0012:\u00e7u4J\r\u008f\u0010\u00a0\u0097\u009e\u00d2\u0004\u0010}K\u00f2\u00ca9\u0083\u00b4nRGn\u0087u\u00d0\u00a7\u001c\u0010\u0019g\u00a2\u00fd\u00b4\u00ce\u00de'\u00cfWs\u0016C\u00ca\u00f4! \u00ffD\u00b2\u00ce[\u00dd\n_\u00cd(\u0081\u00d7\b\u00c3\u0019\u00e7\u00c9p\u0081U`\u00b5\u009c\u0085p\u00a9A\u00cd\u00e5\u00a6\u00c7\u001d".length();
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
                    var9_3[var7_4++] = JsonElementUtil3.calcString_1127(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0098\u00e1\u00167\u00ad\u00b5B\u00e9hF&\u0096L\u00ce\u00ac\u00ec\u0010\u00cb#H\u00bb >\u00cf\u009a\u001b\u00ed\u00d4\u00f6\u00e9%\u00da\u00dc";
                    var8_6 = "\u0098\u00e1\u00167\u00ad\u00b5B\u00e9hF&\u0096L\u00ce\u00ac\u00ec\u0010\u00cb#H\u00bb >\u00cf\u009a\u001b\u00ed\u00d4\u00f6\u00e9%\u00da\u00dc".length();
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
                    var9_3[var7_4++] = JsonElementUtil3.calcString_1127(var10_9).intern();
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
        JsonElementUtil3.listOfString = var9_3;
        JsonElementUtil3.listOfString_1 = new String[7];
        6548328591785516468L ^ var0;
        JsonElementUtil3.CONST_4104 = "macro_";
        JsonElementUtil3.listOfString[0] = "\u00bf\u00ca\u00fdoQ=\u0092\u00c9";
        JsonElementUtil3.listOfString[2] = "@\u00a6U\u00bdSK->";
        JsonElementUtil3.listOfString_2[7] = "java/lang/Void";
        JsonElementUtil3.listOfString_2[16] = "java/lang/Boolean";
        JsonElementUtil3.listOfString_2[18] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_520(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1127(byte[] byArray) {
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

    private static String calcString_1128(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xAC4;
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
            JsonElementUtil3.listOfString_1[n2] = JsonElementUtil3.calcString_1127(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1371(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonElementUtil3.calcString_1128(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1567(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1360(long l, long l2) {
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
            case 0 -> 20;
            case 1 -> 35;
            case 2 -> 16;
            case 3 -> 36;
            case 4 -> 17;
            case 5 -> 27;
            case 6 -> 40;
            case 7 -> 26;
            case 8 -> 23;
            case 9 -> 3;
            case 10 -> 52;
            case 11 -> 62;
            case 12 -> 9;
            case 13 -> 56;
            case 14 -> 10;
            case 15 -> 60;
            case 16 -> 18;
            case 17 -> 58;
            case 18 -> 11;
            case 19 -> 41;
            case 20 -> 31;
            case 21 -> 4;
            case 22 -> 48;
            case 23 -> 50;
            case 24 -> 15;
            case 25 -> 5;
            case 26 -> 47;
            case 27 -> 25;
            case 28 -> 14;
            case 29 -> 55;
            case 30 -> 33;
            case 31 -> 43;
            case 32 -> 29;
            case 33 -> 30;
            case 34 -> 32;
            case 35 -> 46;
            case 36 -> 2;
            case 37 -> 63;
            case 38 -> 34;
            case 39 -> 49;
            case 40 -> 24;
            case 41 -> 1;
            case 42 -> 22;
            case 43 -> 51;
            case 44 -> 13;
            case 45 -> 19;
            case 46 -> 59;
            case 47 -> 7;
            case 48 -> 21;
            case 49 -> 45;
            case 50 -> 6;
            case 51 -> 0;
            case 52 -> 53;
            case 53 -> 37;
            case 54 -> 38;
            case 55 -> 61;
            case 56 -> 54;
            case 57 -> 44;
            case 58 -> 12;
            case 59 -> 39;
            case 60 -> 42;
            case 61 -> 8;
            case 62 -> 28;
            default -> 57;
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
        JsonElementUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1087() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "'J.9iC+B/r K7J-9D_+K\u0006{kA!K7";
        objectArray[1] = "py^\u0010\u0011P{vO_lHhqF\u0016";
        objectArray[2] = "\u0003?ME\u000f\u0011\u001f%O\u0019\u0015\u0005\u000f&\u0004\b\u0011\r\t#^E\u0014\t\u001c!\u0004\u0019\u0018\n\b(XE\u0164";
        objectArray[3] = "G^9E(x[D;\u00192lKGp\b6dMB*E;}A\u0002<\u00024i\u0006G;\u0012tJdj\t(5c[X?\u0005.~";
        objectArray[4] = "iKQm5;uQS1//eR\u0018 (<c\u0017T*)*(RS:i\u0007M\\O";
        objectArray[5] = "D<F\u001aV1X&DFL%H%\u000fWK6N`C]J \u0005\fHZ@\tJ @SA6i/RQ";
        objectArray[6] = ">\u001a\u001e6&\u0013\"\u0000\u001cj<\u00072\u0003W{;\u00144F\u001bq:\u0002\u007f!;q:\u00020\n\u0015}";
        objectArray[7] = Void.TYPE;
        JsonElementUtil3.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "O(b*\u0018\u0019S2`v\u0002\rC1+g\u0006\u0005E4q*\u0003\u0001P6+v\u000f\u0002D?w*\u054b";
        objectArray[9] = "rNh%$wnTjy>c~W!h:kxR{%?omP!\u0577";
        objectArray[10] = "\u0007(.6\u001b.\u001b2,j\u0001:\u000b1g{\u00052\r4=6\u00006\u00186g\u0118";
        objectArray[11] = "_\f\u00015q\u0017A\u0004\u001bz\u0016\u0016P\u001f\u0016 0\u0010";
        objectArray[12] = "\u0001ikC3\b\nfz\fR\u0006\u0001m~V";
        objectArray[13] = "vGu~)PzOt5`XfGv~\u0004LzFY\"<^l";
        objectArray[14] = ":,Np\rZ\u0013\u0015Rj\u000f\u0006\t\u0001BiD\u0017\u000e\u0012D,\u0019\u0011\u0015\u0014Hl\rZ2\u0005Uv\u0003\u001a\u0006[";
        objectArray[15] = "C\u0014{N\u0002X_\u000ey\u0012\u0018LO\r2\u0003\u001cDI\bhN\u0019@\\\n2\u019b";
        objectArray[16] = Boolean.TYPE;
        JsonElementUtil3.listOfString_2[16] = "java/lang/Boolean";
        objectArray[17] = "JmB:\u0013\u0001FeCqZ\tZmA:>\u001dFl`v\u001e\u000bJv";
        objectArray[18] = Integer.TYPE;
        JsonElementUtil3.listOfString_2[18] = "java/lang/Integer";
        objectArray[19] = "ri>=\u0006_ri)a\nPh\")\u007f\nEoS{&Z";
        objectArray[20] = "\rM\u0002\u007f;:\u0011\r\u0003\u001b9-\u0011>D@*:\f\u0011P\u001bo,S\u001eN{68\u0015\u0015?";
        objectArray[21] = "`\b\"\u007fsF;As=L\u04d3Y@t:%G9\u0019`|.6`\u0015&m=V9\u0001`fL";
        objectArray[22] = "\u0003Mx(1\"B\u001f0'\r4CGo\u0002d0TD\n\u007fadPQj&u\"[ 09|(\\]6 m'9";
        objectArray[23] = "\u001e\b_}h;\u001f\u0017^.\u001a{H\u001f\u0005mfl_pX\u007f'g\u0014\u000e\u000esyd%J\u001bghdXL\u0002vg\u0001\u0018H\u0002thg\u001f\u000f\u001cs\u001a";
        objectArray[24] = "I\u0005vF&*\u0016WvH\u001a\u0527wTv\u001e~*\rH6\u001f\u001a-\u001b\t#_|$F\n%#";
        objectArray[25] = "\rTRi\u0010\u000fJPRv/\u01d33TC9FNS\rW\u007fM?\n\u0001\u0011n^_S\u0015We/";
        objectArray[26] = "\u0017h)\u0017\u0019\u0007H:)\u0019%\u014f)f~\u0011F\fW((BU";
        objectArray[27] = "0?]F\\-re\u001cWf'm%\u001a9V/p*\u001bP\u001b'r2f";
        objectArray[28] = "5p;@]&b&:Bg6xt.Y\u001b0~\u0019dZ\\(>u&\u0000\u001d9\u0004";
        objectArray[29] = "\u0001-\u0006!?hO{U2Y\u0448>)Ts>zY0\n{%\u0016";
        objectArray[30] = "(+~e\u0004S,&e\">\u015aA;;$Z\u0005;'{%>\u0002-fneX\u000bpeh\u0019";
        objectArray[31] = "\u001a\u00185}A\u0006C\fsv0\u001aD0lk]\u001ch\u001dpy0_OJbeP\u0006[\fi\u0014";
        objectArray[32] = "{!+[[d\u007f,0\u001ca\u011b\u00121n\u001a\u00052h-.\u001ba";
        objectArray[33] = "y]r74\\k\u000ecw\u000b\u000e\u007f\u0010\u0000qg_{\u001d`(s\u0019pl`r6\u0005\u007f\u0016|27a";
        objectArray[34] = "B\u0010R[zO^PS?xX^c\u0014}lRDm\u0005]z^^*\u0004\u000eeJ\u001d\u0017\u0016]t\n\"";
        objectArray[35] = "V/)^hWR\"2\u0019R\u0455?f:\u001c;\u001d_?.Z0l\u0002g0@ \n\u0005 .GR";
        objectArray[36] = "O.\u0006\u0005*\u007fSn\u0007a(hS]@#<bI]A\u001b.t/%R\u000e7?^r\u0004\u000f5\u0005";
        objectArray[37] = "8`\n1EJ*3\u001bqz\u001e?=xw\u0016I: \u0018.\u0002\u000f1Q\u0018tG\u0013>+\u00044Fwni\u001e,\b\u0011i.\u0000+z";
        objectArray[38] = "tx]\u0002\u0014=-l\u001b\te9 r\f\u0017\u0005]&s\u0007\u000b\u0002=wz\u001a\u0002e";
        objectArray[39] = "HxVYE}\u0011l\u0010R4f\r}\u0012LOB\u0010h\b0\rqO}\u0019PTe\tvhZX \u001eh\u000eS\u0005#\u0018\u0014";
        objectArray[40] = "A|\u007f|0x\u0003&>m\nt\u0018m\u0002nzhq|(>eh\u0017uu=c\u0014";
        objectArray[41] = "\f\u0004F\"\u00127U\u0010\u0000)c,H\u0002\u00037\u00196S\u0007x \u00043U\u000f\u0018q\r.\\hA']>D\b\u00183\u001b55";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "s7!i\"4,e!g\u001e0Mj{|za<z|utY!fkh&(1abf\u001e";
    }

    private static Class calcClass_974(long l, long l2) {
        Class<?> clazz = null;
        int n = JsonElementUtil3.calcInt_1360(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            JsonElementUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2922(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2923(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2924(long l, long l2) {
        int n = JsonElementUtil3.calcInt_1360(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonElementUtil3.calcClass_974(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonElementUtil3.calcClass_974(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonElementUtil3.calcField_2922(clazz3, string2, clazz2)) != null) {
                    JsonElementUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonElementUtil3.calcField_2923(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonElementUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonElementUtil3.calcClass_974(857453808621300L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2922(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2923(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2924(long l, long l2) {
        int n = JsonElementUtil3.calcInt_1360(l, l2);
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
                clazz3 = JsonElementUtil3.calcClass_974(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonElementUtil3.calcClass_974(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonElementUtil3.calcMethod_2922(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonElementUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonElementUtil3.calcClass_974(857453808621300L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonElementUtil3.calcMethod_2923(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonElementUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonElementUtil3.calcClass_974(857453808621300L, 0L);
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

    private static MethodHandle calcMethodHandle_974(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fd' || c == '\u00f6' || c == '\u00aa' || c == 'p') {
                field = JsonElementUtil3.calcField_2924(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00aa' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = JsonElementUtil3.calcMethod_2924(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1372(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JsonElementUtil3.calcMethodHandle_974(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1568(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonElementUtil3.class, "calcObject_1371", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonElementUtil3.class, "calcObject_1372", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

