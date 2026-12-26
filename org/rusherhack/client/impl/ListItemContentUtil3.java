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
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.AltManagerWindow;
import org.rusherhack.client.impl.JsonElementUtil2;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ListItemContentUtil3
extends ListItemContent {
    private final JsonElementUtil2 jsonElementUtil2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public String getAsString(ListView$Column object) {
        int n;
        boolean bl;
        long l;
        block12: {
            l = longValue ^ 0x308EAC8AD28FL;
            ListItemContentUtil3 listItemContentUtil3 = object2;
            Object object2 = object;
            object = listItemContentUtil3;
            object2 = ((ListView$Column)object2).getName().toLowerCase();
            bl = ResizeableWindowUtil2.isEnabled_1680();
            int n2 = -1;
            switch (((String)object2).hashCode()) {
                case 3373707: {
                    long cfr_ignored_0 = 0x319077CD7A3C6582L ^ l;
                    n = ((String)object2).equals("name") ? 1 : 0;
                    if (bl) {
                        if (n == 0) break;
                        n = n2 = 3 >> 2;
                    }
                    break block12;
                }
                case 1955165959: {
                    long cfr_ignored_1 = 0x4B3011C770B7806DL ^ l;
                    int n3 = ((String)object2).equals("last used");
                    if (bl) {
                        if (n3 == 0) break;
                        n3 = 3 >> 1;
                    }
                    n2 = n3;
                }
            }
            n = n2;
        }
        switch (n) {
            case 0: {
                String string = ((ListItemContentUtil3)object).jsonElementUtil2.string_2;
                if (bl) {
                    if (string.contains("@")) {
                        long cfr_ignored_2 = 0x4B96D3EA3DF6A4E5L ^ l;
                        return "*email redacted*";
                    }
                    string = ((ListItemContentUtil3)object).jsonElementUtil2.string_2;
                }
                return string;
            }
            case 1: {
                return JsonElementUtil2.CONST_3375.format(((ListItemContentUtil3)object).jsonElementUtil2.date);
            }
        }
        long cfr_ignored_3 = 0x7DFD10A2CA2E8BDCL ^ l;
        return "null";
    }

    public ListItemContentUtil3(JsonElementUtil2 object, ListView<ListItemContentUtil3> listView) {
        Object object2;
        String string;
        long l = longValue ^ 0x695E2803AD7DL;
        ListItemContentUtil3 listItemContentUtil3 = arrayList;
        ArrayList<ContextAction> arrayList = object;
        object = listItemContentUtil3;
        ((ListItemContent)object)(AltManagerWindow.altManagerWindow, listView);
        ((ListItemContentUtil3)object).jsonElementUtil2 = arrayList;
        long cfr_ignored_0 = 0x7EC440321B514EDDL ^ l;
        arrayList = new ArrayList<ContextAction>();
        arrayList.add(new ContextAction("Login", () -> {
            long l = longValue ^ 0x6DE08B3482FAL;
            JsonConfigurationUtil.jsonConfigurationUtil.getUserUtil().calcFuture(this.jsonElementUtil2);
        }));
        long cfr_ignored_1 = 0x44551626B14429A7L ^ l;
        arrayList.add(new ContextAction("Delete", () -> {
            long l = longValue ^ 0x35D2E5F6CCCFL;
            JsonConfigurationUtil.jsonConfigurationUtil.getUserUtil().setJsonElementUtil2(this.jsonElementUtil2);
        }));
        if (((ListItemContentUtil3)object).jsonElementUtil2.boolValue) {
            long cfr_ignored_2 = 0xEBE7C2FDD03634BL ^ l;
            string = "Remove from favorites";
            object2 = object;
        } else {
            long cfr_ignored_3 = 0x7A5897F5170B57F9L ^ l;
            string = "Add to favorites";
            object2 = object;
        }
        arrayList.add(new ContextAction(string, () -> {
            long l = longValue ^ 0x6CA6B24DBDFAL;
            boolean bl = ResizeableWindowUtil2.isEnabled_1681();
            int n = this.jsonElementUtil2.boolValue;
            if (!bl) {
                n = n == 0 ? 5 >> 2 : 0;
            }
            this.jsonElementUtil2.boolValue = n;
            AltManagerWindow.altManagerWindow.doVoid_472();
        }));
        ((WindowContent)object).setContextMenu(arrayList);
    }

    @Override
    public void onDoubleClick() {
        long l = longValue ^ 0x6B850B9C8663L;
        JsonConfigurationUtil.jsonConfigurationUtil.getUserUtil().calcFuture(this.jsonElementUtil2);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ListItemContentUtil3.longValue = VectorUtil.calcUtil3_2(5657070092778093863L, -597526859723783688L, MethodHandles.lookup().lookupClass()).calcLong_10(269766247376624L);
                ListItemContentUtil3.listOfObject = new Object[45];
                ListItemContentUtil3.listOfString_2 = new String[45];
                ListItemContentUtil3.doVoid_740();
                ListItemContentUtil3.map = new HashMap<K, V>(13);
                var0 = ListItemContentUtil3.longValue ^ 84827579269919L;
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
                var6_5 = "ih\u00b0?\u00fb-U\u00d5\u00067\u00cf\u0094\u00f78\u00ae\u00d1(\u00e4\u00e7\u0080<\u00cc\u0017\u00c6\u00c6\u0017\u00bdD\u00b2\u0082\u00f7\u00ab\u008a\u0093pPx\u00f31#\u00db\u00163\u001fp\u00da\u0007\u00e7\u0003\u00edU\u00e6\u00f61\u009bm\u0092\u0010_$\u001e\u009aA\u00be\u0094\u009e\u00b3\u00f1i\u00a4\u00dc\u009eD\u0000(]\u00ef\u00f4\u001b\u00ff1\u00c7\u0089\u00a6\u00acj\u00cc\u0005\u00b3\u00cf3/7\u009d\u00e4\u00d1?d\u00ec9\u000e\u0094aS\u00f2\u0014\u00e8\u0011\u001a\u0088\u00b0\u00da\r`\u00eb\u0010\u0090\u00db\u00ca\f\u00bf\u00bc\u00d7g\u00de\u00ef\u00ef\u00e6$\u00e7-\u0083\u0010\u00eb%\u00a0\u00e0g\u00ffR\u00df\u00ec\u00cai\u00fe\u00f0\u0013\u00edm";
                var8_6 = "ih\u00b0?\u00fb-U\u00d5\u00067\u00cf\u0094\u00f78\u00ae\u00d1(\u00e4\u00e7\u0080<\u00cc\u0017\u00c6\u00c6\u0017\u00bdD\u00b2\u0082\u00f7\u00ab\u008a\u0093pPx\u00f31#\u00db\u00163\u001fp\u00da\u0007\u00e7\u0003\u00edU\u00e6\u00f61\u009bm\u0092\u0010_$\u001e\u009aA\u00be\u0094\u009e\u00b3\u00f1i\u00a4\u00dc\u009eD\u0000(]\u00ef\u00f4\u001b\u00ff1\u00c7\u0089\u00a6\u00acj\u00cc\u0005\u00b3\u00cf3/7\u009d\u00e4\u00d1?d\u00ec9\u000e\u0094aS\u00f2\u0014\u00e8\u0011\u001a\u0088\u00b0\u00da\r`\u00eb\u0010\u0090\u00db\u00ca\f\u00bf\u00bc\u00d7g\u00de\u00ef\u00ef\u00e6$\u00e7-\u0083\u0010\u00eb%\u00a0\u00e0g\u00ffR\u00df\u00ec\u00cai\u00fe\u00f0\u0013\u00edm".length();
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
                    var9_3[var7_4++] = ListItemContentUtil3.calcString_680(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00a6)\u0095\u0011\u00b7\u0007\u00c1\u0001\u007f\u00b2\u0093Ume\u009a\u00cf\u00d4\u00c9\u00f9L<o\u00ce\u0083\u0094U.\u00ea\u00df\u00f0\u00c4u\u00b8\u001d=\u0096\u0098s\u0083\u008a \u00a5\u008bvW\u00fd\u00da:\u00f8\u00a6b\u0080\u00c3\u0003\u00a6\u00f5l\u00aa\u0002c\u0087C\u0096\u00de\u0019\u00cfA\u00b8#\u00f6\u00db\u00af\u00b5";
                    var8_6 = "\u00a6)\u0095\u0011\u00b7\u0007\u00c1\u0001\u007f\u00b2\u0093Ume\u009a\u00cf\u00d4\u00c9\u00f9L<o\u00ce\u0083\u0094U.\u00ea\u00df\u00f0\u00c4u\u00b8\u001d=\u0096\u0098s\u0083\u008a \u00a5\u008bvW\u00fd\u00da:\u00f8\u00a6b\u0080\u00c3\u0003\u00a6\u00f5l\u00aa\u0002c\u0087C\u0096\u00de\u0019\u00cfA\u00b8#\u00f6\u00db\u00af\u00b5".length();
                    var5_7 = 40;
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
                    var9_3[var7_4++] = ListItemContentUtil3.calcString_680(var10_9).intern();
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
        ListItemContentUtil3.listOfString = var9_3;
        ListItemContentUtil3.listOfString_1 = new String[8];
        ListItemContentUtil3.listOfString[2] = "*\u00e0\u0083`\u00fee\u008d\u00e5";
        ListItemContentUtil3.listOfString_2[5] = "java/lang/Void";
        ListItemContentUtil3.listOfString_2[12] = "java/lang/Boolean";
        ListItemContentUtil3.listOfString_2[15] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_345(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_680(byte[] byArray) {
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

    private static String calcString_681(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7B52;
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
            ListItemContentUtil3.listOfString_1[n2] = ListItemContentUtil3.calcString_680(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_893(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListItemContentUtil3.calcString_681(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1009(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_891(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 26;
            case 2 -> 23;
            case 3 -> 34;
            case 4 -> 48;
            case 5 -> 18;
            case 6 -> 15;
            case 7 -> 61;
            case 8 -> 5;
            case 9 -> 22;
            case 10 -> 21;
            case 11 -> 10;
            case 12 -> 8;
            case 13 -> 39;
            case 14 -> 45;
            case 15 -> 57;
            case 16 -> 25;
            case 17 -> 46;
            case 18 -> 50;
            case 19 -> 55;
            case 20 -> 32;
            case 21 -> 27;
            case 22 -> 56;
            case 23 -> 11;
            case 24 -> 29;
            case 25 -> 37;
            case 26 -> 54;
            case 27 -> 52;
            case 28 -> 4;
            case 29 -> 40;
            case 30 -> 51;
            case 31 -> 28;
            case 32 -> 60;
            case 33 -> 58;
            case 34 -> 49;
            case 35 -> 30;
            case 36 -> 14;
            case 37 -> 20;
            case 38 -> 31;
            case 39 -> 24;
            case 40 -> 12;
            case 41 -> 9;
            case 42 -> 17;
            case 43 -> 47;
            case 44 -> 63;
            case 45 -> 16;
            case 46 -> 6;
            case 47 -> 38;
            case 48 -> 2;
            case 49 -> 1;
            case 50 -> 13;
            case 51 -> 44;
            case 52 -> 62;
            case 53 -> 3;
            case 54 -> 42;
            case 55 -> 43;
            case 56 -> 41;
            case 57 -> 7;
            case 58 -> 35;
            case 59 -> 59;
            case 60 -> 33;
            case 61 -> 53;
            case 62 -> 0;
            default -> 36;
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
        ListItemContentUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_740() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "#o851Y?u:i+M/vqx/E)s+5\u041c";
        objectArray[1] = "{cD\u001b\u001a\u0017gyFG\u0000\u0003wz\rV\u0004\u000bq\u007fW\u001b\u0001\u000fd}\r\u01ed";
        objectArray[2] = "y4ZrPFe.X.JRu-\u0013?NZs(IrK^f*\u0013\u02e4";
        objectArray[3] = "+Nf\u0012p\u00147TdNj\u0000'W/_n\b!Ru\u0012k\f4P/\u0440";
        objectArray[4] = "1\u000eE\u0014\tG/\u0006_[D]5\fF\u0007UW5\u001b\u001d3RF.\u001dV";
        objectArray[5] = Void.TYPE;
        ListItemContentUtil3.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "c_k\t0B}WqFZV}[";
        objectArray[7] = "a8~\u001a<\u000ej7oUA\u0016y0f\u001c";
        objectArray[8] = "s\u0013,R#1s\u0013;\u000e/>iX;\u0010/+n)iI\u007f";
        objectArray[9] = ".\u0003i\bn\u001e2\u0019kTt\n\"\u001a Ep\u0002$\u001fz\bu\u00061\u001d Ty\u0005%\u0014|\b\u053d";
        objectArray[10] = "$\f\u0007FXs+\u0015\u0005\t%n#\u001d\u001dB2f:\b7H\u0004j/\u0019";
        objectArray[11] = "\u0017K'59j\u000bQ%i#~\u001bRnx'v\u001dW45\"r\bUn\u03c8";
        objectArray[12] = Boolean.TYPE;
        ListItemContentUtil3.listOfString_2[12] = "java/lang/Boolean";
        objectArray[13] = ",wU<kj'xDs\nd,s@)";
        objectArray[14] = "BC9\u001a7\u0001IL(UZ\u0005IP\u001c\u001eh\u0018ML,\u001e";
        objectArray[15] = Integer.TYPE;
        ListItemContentUtil3.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "\u0001\u0015\u007f/ln\u001d\u000f}svz\r\f6bqi\u000bI{nsv\u000f\t|/ni\u0001\u0004}rmr\u0000\u00006Bqv\u0003\u0006veNi\u0001\u0004}rmr\u0000\u0000Khpp";
        objectArray[17] = "?:Q3k0# Soq$3#\u0018~u,5&B3x59fCt729&Rrnk&!Sj7\t9;BKp 'luru0=&";
        objectArray[18] = ":\u0007d$\u001fY&\u001dfx\u0005M6\u001e-i\u0001E0\u001bw$\u0004A%\u0019-\u0150";
        objectArray[19] = "8?)T9O&73\u001b[S!*";
        objectArray[20] = "!\u0004<\u0014\u0001J=\u001e>H\u001b^-\u001duY\u001fV+\u0018/\u0014\u0012O'X.S]H'\u0018?U\u0004\u0011-\u00195N\u0016Q:X\fS\u001d[!\u0001\u0018U\u001dK+\u0018/";
        objectArray[21] = "%pP\"`|s{[!\f\u04d2\u001f#\u0007{r>s&Pf4";
        objectArray[22] = "\f\u0001\u0017HypNBL*\u020b\u0016I\u0011\u001a\u0012agP\u001dH*";
        objectArray[23] = ":3([\u0019[l8#Xu\u0470\u0000`?Z\n\u0015mg<\u000fJ";
        objectArray[24] = "\\\u0004Z5\u000f\u000e\n\u000fQ6c\u010cf[Ab\u0007T[WVw\u001d";
        objectArray[25] = "/6]!\u0013\u0000?r\u0006|\u007f\u02c4Dq\u000ey\u001a\u0000~p\u0012.N}";
        objectArray[26] = "h7t\u001c}J6'k\u0001\u001e\u0019Qy/\r$H!|+\u001cnsoyx^%\u0003j}i\u0014\u001e";
        objectArray[27] = "\tk\u00185!n\u001ac\b?O?\tbhv!2\u0018k\u000bz/,\u000b\u000eX:!2\u00033T-4(e";
        objectArray[28] = "abyFl<?rf[\u000fLX(sX6id~xS5";
        objectArray[29] = "v\u001f_\u0017 -)L\t\u0015\u001a\u01b9HO\u0016Me'%H\u0015\u0018%Ut\u0002_\nh8s\u0001\nJ\u001a";
        objectArray[30] = "v\u007f\u000f$-\u0000 t\u0004'A\u041fL/Uf0F.zSa1";
        objectArray[31] = "'\u0017,_\u0001{sE\u007f\u0001b\u03eb\u0017Nm\r\u0006&*Bz\u0018\u001c@";
        objectArray[32] = "P\nU\u0010r\u0018@N\u000eM\u001e\u01e5;\u001d\u0019\u001e \tF\r]E}";
        objectArray[33] = "\u001a3B+5B\u001d0\u0017kGSA\u0006\u001d+*Um+\u00019G\u0013Wz\u0005&*\u0014T/ET";
        objectArray[34] = "\u0003B9/G6VD>.=:[\u0004'7AT\u0000O\" C8\u0005\u0018?f=hMF=,PoN\u0013}^";
        objectArray[35] = "\f\u000bF\u000f\u0002\u007f\u000b\b\u0013Op\u007fI\u0007\u0017\u0014\u000b\u0012\u0001\u0014\u001a\r\u0015q\r\u001a\u0004\u001ep\"M\u0014\u001a\u0016M.Z\u0001\u0000p";
        objectArray[36] = "\u000b\fXH{c\u0012\u0000\np\u0126\u0012K\t\u000fIj.\u001d\u0002\u0004J\u0006(\f\u001c\u0002@~)\u0013\u0017\np";
        objectArray[37] = "*\u0001\u0017Wa[3\rEo\u047f*j\u0004@Vp\u0016<\u000fKU\u001c\u00113\rC\u0012&\u0010/Z\u0017o";
        objectArray[38] = "\u0005\u0001s1\u001fI\u0002\u0002&qmO^\u00167'\fBBp\"q\u0003HX\rq%\u001cG9@6 \tB\u0004L!5\u0013$";
        objectArray[39] = "#l\u001b\\>|$oN\u001cLqvfCh+}r\u001dJ_7{d\u007fQEv{\u001f";
        objectArray[40] = "{\u0001]6rp9B\u0006T\u03df\u0016{\u0001]6rp9B\u0006";
        objectArray[41] = "_c6\u001a\"E\u000b1eDA\u016fo:wH%\u0018R6`]?~";
        objectArray[42] = "vN'$\u001dRvG3wsCv_\nz\u0015DvS=X\u001e^f#-x\u0003Ju\u001b>p\u0013@\u001b\u0018\"{\u0016E!\u0019>,B8";
        objectArray[43] = "\u0015ggGW-Ek:\u0005,}\u007f='CS#\u0012:$\u0016\u0013QCpn\u0004^<Ds;D,";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "N,RvX\u0013\u001d+\u000bq>\u0010Hi)s[\u0012%)\u001e\"A\rH.\u001dw\u0001\u007f";
    }

    private static Class calcClass_656(long l, long l2) {
        Class<?> clazz = null;
        int n = ListItemContentUtil3.calcInt_891(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListItemContentUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1968(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1969(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1970(long l, long l2) {
        int n = ListItemContentUtil3.calcInt_891(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContentUtil3.calcClass_656(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContentUtil3.calcClass_656(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContentUtil3.calcField_1968(clazz3, string2, clazz2)) != null) {
                    ListItemContentUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContentUtil3.calcField_1969(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContentUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContentUtil3.calcClass_656(958068573648171L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1968(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1969(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1970(long l, long l2) {
        int n = ListItemContentUtil3.calcInt_891(l, l2);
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
                clazz3 = ListItemContentUtil3.calcClass_656(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContentUtil3.calcClass_656(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContentUtil3.calcMethod_1968(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContentUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContentUtil3.calcClass_656(958068573648171L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContentUtil3.calcMethod_1969(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContentUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContentUtil3.calcClass_656(958068573648171L, 0L);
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

    private static MethodHandle calcMethodHandle_656(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e9' || c == 'r' || c == 'h' || c == 'u') {
                field = ListItemContentUtil3.calcField_1970(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'h' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListItemContentUtil3.calcMethod_1970(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00b5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_894(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListItemContentUtil3.calcMethodHandle_656(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1010(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContentUtil3.class, "calcObject_893", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListItemContentUtil3.class, "calcObject_894", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

