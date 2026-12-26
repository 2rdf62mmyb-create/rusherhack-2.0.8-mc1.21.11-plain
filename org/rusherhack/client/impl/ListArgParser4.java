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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.impl.ListArgParser6;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ListArgParser4
implements IArg<IKey> {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public IKey calcIKey(CommandProcessingSink object, String object2) {
        long l = longValue ^ 0x32DF7C52E351L;
        boolean bl = ListArgParser6.isEnabled_1988();
        ListArgParser4 listArgParser4 = object3;
        Object object3 = object2;
        object2 = listArgParser4;
        Object object4 = object3;
        if (!bl) {
            long cfr_ignored_0 = 0x45C6773664370A46L ^ l;
            if (((String)object4).equalsIgnoreCase("NONE")) {
                return NullKey.INSTANCE;
            }
            object4 = object3;
        }
        Object object5 = object = GLFWConstants.fromLabel((String)object4);
        if (!bl) {
            if (object5 instanceof NullKey) {
                long cfr_ignored_1 = 0x2AED869151F5A7FBL ^ l;
                throw new ArgumentException("Unknown key: " + (String)object3);
            }
            object5 = object;
        }
        return object5;
    }

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData commandData$ArgumentData, String string) {
        String string3;
        int n;
        int n2;
        String[] stringArray;
        boolean bl;
        long l;
        block11: {
            block10: {
                l = longValue ^ 0x37933CE053B6L;
                ListArgParser4 listArgParser4 = arrayList;
                ArrayList<String> arrayList = object;
                object = listArgParser4;
                arrayList = new ArrayList<String>();
                bl = ListArgParser6.isEnabled_1988();
                boolean bl2 = string.isBlank();
                if (bl) break block10;
                if (!bl2) break block11;
                long cfr_ignored_0 = 0x65E3A44C0EE6BBDL ^ l;
                bl2 = arrayList.add("KEY");
            }
            ArrayList<String> arrayList = arrayList;
            long cfr_ignored_1 = 0x746E1ED3D81E58F9L ^ l;
            arrayList.add("MOUSE");
            return arrayList;
        }
        commandData$ArgumentData = GLFWConstants.KEYBOARD_MAP.values().iterator();
        block0: while (true) {
            boolean bl3 = commandData$ArgumentData.hasNext();
            block1: while (bl3) {
                String[] cfr_ignored_2 = (String[])commandData$ArgumentData.next();
                n2 = stringArray.length;
                int n3 = 2 & 5;
                block2: while (true) {
                    int n4 = n = n3;
                    while (true) {
                        if (n4 >= n2) continue block0;
                        string3 = stringArray[n];
                        long cfr_ignored_3 = 0x14BA75C2C658E882L ^ l;
                        arrayList.add("KEY_" + string3);
                        n3 = ++n;
                        if (bl) continue block2;
                        if (bl) continue block1;
                    }
                    break;
                }
            }
            break;
        }
        commandData$ArgumentData = GLFWConstants.MOUSE_MAP.values().iterator();
        block4: while (true) {
            boolean bl4 = commandData$ArgumentData.hasNext();
            block5: while (bl4) {
                String[] cfr_ignored_4 = (String[])commandData$ArgumentData.next();
                n2 = stringArray.length;
                int n5 = 2 & 5;
                block6: while (true) {
                    int n6 = n = n5;
                    while (true) {
                        if (n6 >= n2) continue block4;
                        string3 = stringArray[n];
                        long cfr_ignored_5 = 0x3D311929DF3B1B26L ^ l;
                        arrayList.add("MOUSE_" + string3);
                        n5 = ++n;
                        if (bl) continue block6;
                        if (bl) continue block5;
                    }
                    break;
                }
            }
            break;
        }
        arrayList.removeIf(string2 -> {
            long l = longValue ^ 0x189C56816AD3L;
            boolean bl = ListArgParser6.isEnabled_1989();
            String string3 = string;
            string = string2;
            string2 = string3;
            boolean bl2 = string.replace("_", "").toLowerCase().contains(string2.replace("_", "").toLowerCase());
            if (bl) {
                if (!bl2) {
                    return (2 ^ 3) != 0;
                }
                bl2 = false;
            }
            return bl2;
        });
        return arrayList;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ListArgParser4.longValue = VectorUtil.calcUtil3_2(-6183695635761423178L, -8601230465575947504L, MethodHandles.lookup().lookupClass()).calcLong_10(39480412011257L);
                ListArgParser4.listOfObject = new Object[40];
                ListArgParser4.listOfString_2 = new String[40];
                ListArgParser4.doVoid_811();
                ListArgParser4.map = new HashMap<K, V>(13);
                var0 = ListArgParser4.longValue ^ 135278190469247L;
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
                var9_3 = new String[6];
                var7_4 = 0;
                var6_5 = "{\u0096\u00ca\u009d\u00df\u00b8\u00d8Z\u00b2s\u0019L\u00b2\u0084\u009a\u00c6\u00db\u00ea\u00a7W\u00f7\u0010\u001a\u00fd\u0010\u00e2R\u0092\u0018\u0086\u00fe\u00d9\u00bd\u001e\u00a3\u00f8\u008cpf\u001f\u0007\u0010)\u00fe2\u00cd\u00b0\u00ea\u0083\u00e4C+\u00ec\u00ee\fD\u0082;\u0010^\u0084\u009d\u00fb\u00db\u00d9\u00ea7\u00a6\u001c\u00ea@\u00fcQq?";
                var8_6 = "{\u0096\u00ca\u009d\u00df\u00b8\u00d8Z\u00b2s\u0019L\u00b2\u0084\u009a\u00c6\u00db\u00ea\u00a7W\u00f7\u0010\u001a\u00fd\u0010\u00e2R\u0092\u0018\u0086\u00fe\u00d9\u00bd\u001e\u00a3\u00f8\u008cpf\u001f\u0007\u0010)\u00fe2\u00cd\u00b0\u00ea\u0083\u00e4C+\u00ec\u00ee\fD\u0082;\u0010^\u0084\u009d\u00fb\u00db\u00d9\u00ea7\u00a6\u001c\u00ea@\u00fcQq?".length();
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
                    var9_3[var7_4++] = ListArgParser4.calcString_777(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0088\u00c1\u0090\u00b7\u00bb\u001bf{\u009d\t\u00b2\u000e\u00fe\u00fd\u00de\u00e7\u0010\u00cf\u0083\u00d0b\u00bem~,\u0019jU=\u00daS\u00dc\u00a9";
                    var8_6 = "\u0088\u00c1\u0090\u00b7\u00bb\u001bf{\u009d\t\u00b2\u000e\u00fe\u00fd\u00de\u00e7\u0010\u00cf\u0083\u00d0b\u00bem~,\u0019jU=\u00daS\u00dc\u00a9".length();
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
                    var9_3[var7_4++] = ListArgParser4.calcString_777(var10_9).intern();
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
        ListArgParser4.listOfString = var9_3;
        ListArgParser4.listOfString_1 = new String[6];
        ListArgParser4.listOfString[1] = "ANv%h\u00a0\u007f\u00b7";
        ListArgParser4.listOfString[5] = "\u0087\u00b7\u00a5w\u00dc\u00f5qk";
        ListArgParser4.listOfString_2[4] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_383(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_777(byte[] byArray) {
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

    private static String calcString_778(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1889;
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
            ListArgParser4.listOfString_1[n2] = ListArgParser4.calcString_777(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_994(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListArgParser4.calcString_778(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1129(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_990(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 24;
            case 2 -> 2;
            case 3 -> 52;
            case 4 -> 13;
            case 5 -> 60;
            case 6 -> 39;
            case 7 -> 57;
            case 8 -> 47;
            case 9 -> 19;
            case 10 -> 53;
            case 11 -> 26;
            case 12 -> 3;
            case 13 -> 14;
            case 14 -> 9;
            case 15 -> 30;
            case 16 -> 0;
            case 17 -> 10;
            case 18 -> 41;
            case 19 -> 43;
            case 20 -> 48;
            case 21 -> 62;
            case 22 -> 1;
            case 23 -> 18;
            case 24 -> 59;
            case 25 -> 44;
            case 26 -> 31;
            case 27 -> 23;
            case 28 -> 15;
            case 29 -> 54;
            case 30 -> 20;
            case 31 -> 49;
            case 32 -> 46;
            case 33 -> 11;
            case 34 -> 34;
            case 35 -> 38;
            case 36 -> 58;
            case 37 -> 21;
            case 38 -> 29;
            case 39 -> 61;
            case 40 -> 42;
            case 41 -> 17;
            case 42 -> 12;
            case 43 -> 36;
            case 44 -> 55;
            case 45 -> 56;
            case 46 -> 8;
            case 47 -> 4;
            case 48 -> 33;
            case 49 -> 7;
            case 50 -> 37;
            case 51 -> 35;
            case 52 -> 45;
            case 53 -> 40;
            case 54 -> 63;
            case 55 -> 51;
            case 56 -> 32;
            case 57 -> 16;
            case 58 -> 22;
            case 59 -> 50;
            case 60 -> 6;
            case 61 -> 25;
            case 62 -> 5;
            default -> 28;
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
        ListArgParser4.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_811() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0015K\u0003]\u001d\r\tQ\u0001\u0001\u0007\u0019\u0019RJ\u0010\u0003\u0011\u001fW\u0010]\u000e\b\u0013\u0017\u0006\u001a\u0001\u001cTR\u0001\nA?6\u007f30\u0000\u0016\tM\u0005\u001d\u001b\u000b";
        objectArray[1] = "\u001c}\u00155g-\u0018`\u0015$z-[oZ3}1\u0001`Wn`*\u0001z\u0015\tg0GFY*l'\u0001DZ0";
        objectArray[2] = "%n?Soc;f%\u001c\r\u007f<{";
        objectArray[3] = "\u0010n`(?4\u000efzgw4\u0014lb ~/T_d,u(\u0019nb,";
        objectArray[4] = Boolean.TYPE;
        ListArgParser4.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "\u0001\u000bOY\u001fM\u0005\u0016OH\u0002MF\u0019\u0000_\u0005Q\u001c\u0016\r\u0002\u001eF\u0002\u001a\u0002X\u0002\n'\u001d\u000bI\u0012P+\u0010\r@\u0014G\u001c\u0016\u000eB";
        objectArray[6] = "\u0006\u0014n7\u0015y\u0002\tn&\byA\u0006!1\u000fe\u001b\t,l\u0014r\u0005\u0005#6\b> \u0002*'\u0018d&\u0014%0\u001ad\u0000\u0012";
        objectArray[7] = "i4\u001dbM'b;\f-,)i0\bw";
        objectArray[8] = "bqF/t\u0011|y\\`\u0013\u0010mbQ:5\u0016";
        objectArray[9] = "\u001bh\t\b~=\u0007r\u000bTd)\u0017q@E`!\u0011t\u001a\be%\u0004v@\u03fb";
        objectArray[10] = "\u000f\u0012.6Z_\u000f\u00129jVP\u0015Y9tVE\u0012(k-\u0006";
        objectArray[11] = "e\fXqy&n\u0003I>\u0004>}\u0004@w";
        objectArray[12] = "\u000bk!+A.\u0017q#w[:\u0007rhf_2\u0001w2+Z6\u0014uh\u04a1";
        objectArray[13] = "XAJ&2HD[Hz(\\TX\u0003k/OR\u001dLf)PVGDg.\u0013v]De!I^\\C";
        objectArray[14] = "JE0\u0000\u007f_V_2\\eKF\\yMbX@\u0019\"ZdFV\u0019\u001aOyBpC>B~";
        objectArray[15] = "a\u0007'qUfj\b6>8bj\u0014\u0002u\n\u007fn\b2u";
        objectArray[16] = "%R\f\u001a\u0019|9H\u000eF\u0003h)KEW\u0004{/\u000e\t]\u0005mdK\u000eME@\u0001E\u0012";
        objectArray[17] = "3V[Bb\b/LY\u001ex\u001c?O\u0012\u000f\u007f\u000f9\n^\u0005~\u0019rOY\u0015>3)HP'u\u0004";
        objectArray[18] = "[30jHqG)26ReW*y'UvQo4+WiU/3jJv[\"27ImZ&y\u0007UiY 9 jv[\"27ImZ&\u0004-To";
        objectArray[19] = "\u001bB^W\b>\u000fSR7,\u0003!zs~5\u0002'u}oowAIR\u0007U \u000eVY";
        objectArray[20] = "^4x[~}\u0005p8\u001a@6\tieZ-\r\n\f8Ny)\u00070<\u001a20d7m\u001e'=^2;^|L";
        objectArray[21] = "&q\u007f\u0015F\u0013*c$\u001a:\u0007\u0017/\"\u0010\\\u0014&du\u0007\u0006+'#t\u001c\u0005\u001altcF:";
        objectArray[22] = "5\u0010T\u001584!\u0001Xu1>9\u0007z\u001c5):b\u000eI5\"aSE\u001e\"x^\bZ\u001a/#?[\u0004L!D";
        objectArray[23] = "\u0000;\u001c=J|YaO?+a@o\r/WgF\u0002K*Jd^\u007f\u0011=\u0017d<";
        objectArray[24] = "Hv%UNY\u00132e\u0014p\u0001\u001e\"_\u0016\u0001W\u0000<.X\u0011TJNdEJ\u000f\u0003ta\u0013\nTr";
        objectArray[25] = "\u000e(@:N[E\u007fW`q\u0007GiC8\n+QrM&\u001c!WoG\\AVTr\u0015m\n\u0001C(*g\u001ePYe\u0010bH\u0010\u0002\u0014";
        objectArray[26] = "hRY\bk};O^Z\u000b}8[\u001ck7jjY\u0012\u001ayzi\u0013`";
        objectArray[27] = "/L\u001b\u000f\u0003~gG\u0019\u00063>\u001e\u000eK\u0006U-/E\u001c\u0011\u000f\u0012.\u0002\u001d\n\f#eU\nP3";
        objectArray[28] = "`[P&8c+\fG|\u0007.7#]?j(\u001b\u000eA-\u0007bl\r\\\u007f6);\u001a\u0006@";
        objectArray[29] = "_2;\u0007Xy\u0014e,]g2\u0002v5\b\f%og)\u001d\u001fs\u000bk;\u0013\u0017H\u0006v-\u0019\\,\nd#\u0011gxSd7^V3\u0004sma";
        objectArray[30] = "6 L}Vol'Dwf\u00b8\u0006yB#\u0001$<|\u0014cZU";
        objectArray[31] = "\n8\u000fUl(\b\"\u0004@\u001684e\u0002Ro.\f*\u0017K(Q\u000b7\u0004@iiD\"\u001d\u0007\u0016";
        objectArray[32] = "l\u000be-#u'\\rw\u001c/;Qs\"}\"'7f3`<gSj!n4\\\f`q{5f\t61 D";
        objectArray[33] = "\u0017S\u0013hZ>@\u001c\fcjzG\u0006\u0017c\u0011\u0004\u0012[\u0001u\u000bxK\u0001Rwj";
        objectArray[34] = "\u0007\u0001\u0012^\u0005*T\u001c\u0015\fe,S\u0003mP\u00150:CD\u0007\u0002=\u0000F\u0012GYL";
        objectArray[35] = "~?2\u0001\u001cEw>!\u001arzR\u0019\u0013)4pYB%\u001d\u000fZz<,\u001c\u001cA";
        objectArray[36] = "\u00121@m\rgYfW727YGNbT5\"6E1U'\u00183\u0013q\u000eV";
        objectArray[37] = "B=rER \u0018:zOb\u013erd|\u001b\u0005kHa*[^\u001a";
        objectArray[38] = "7`l\u0007Co5zg\u00129\u044d\tin\u0001Yws:w\u0000G\u00169>f\r\u0006'riqW9|mm|\fX/3;rk";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "\u001bC_N\u0013E\u000fRS.1r-jxy1|(1\f\u001f\rS@\u000b[P\u0012X";
    }

    private static Class calcClass_720(long l, long l2) {
        Class<?> clazz = null;
        int n = ListArgParser4.calcInt_990(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListArgParser4.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2160(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2161(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2162(long l, long l2) {
        int n = ListArgParser4.calcInt_990(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ListArgParser4.calcClass_720(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListArgParser4.calcClass_720(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListArgParser4.calcField_2160(clazz3, string2, clazz2)) != null) {
                    ListArgParser4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListArgParser4.calcField_2161(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListArgParser4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListArgParser4.calcClass_720(502784475137136L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2160(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2161(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2162(long l, long l2) {
        int n = ListArgParser4.calcInt_990(l, l2);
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
                clazz3 = ListArgParser4.calcClass_720(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListArgParser4.calcClass_720(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListArgParser4.calcMethod_2160(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListArgParser4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListArgParser4.calcClass_720(502784475137136L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListArgParser4.calcMethod_2161(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListArgParser4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListArgParser4.calcClass_720(502784475137136L, 0L);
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

    private static MethodHandle calcMethodHandle_720(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == 'B' || c == '\u00d1' || c == 'A') {
                field = ListArgParser4.calcField_2162(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListArgParser4.calcMethod_2162(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00aa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00db' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_995(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListArgParser4.calcMethodHandle_720(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1130(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListArgParser4.class, "calcObject_994", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListArgParser4.class, "calcObject_995", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

