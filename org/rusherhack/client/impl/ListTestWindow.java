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
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.ListItemContentUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ListTestWindow
extends ResizeableWindow {
    private final ListView<ListItemContentUtil> listView;
    private final TabbedView tabbedView;
    private final ListView$Column listViewColumn;
    public final List<ListItemContentUtil> list;
    private final ListView$Column listViewColumn_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public WindowView getRootView() {
        long l = longValue ^ 0x7D7388AB0F93L;
        return this.tabbedView;
    }

    public ListTestWindow() {
        int n;
        ListTestWindow listTestWindow;
        long l = longValue ^ 0x5ACE8BB66138L;
        ListTestWindow listTestWindow2 = listTestWindow = this;
        long cfr_ignored_0 = 0x71EB6F962E7706A5L ^ l;
        super("ListTest", 300.0, 300.0, 300.0, 200.0);
        ListTestWindow listTestWindow3 = listTestWindow;
        listTestWindow2.list = new ArrayList<ListItemContentUtil>();
        ListTestWindow listTestWindow4 = listTestWindow;
        long cfr_ignored_1 = 0x4B808E361C231659L ^ l;
        ListTestWindow listTestWindow5 = listTestWindow;
        listTestWindow3.listView = new ListView<ListItemContentUtil>("ExampleList", (Window)listTestWindow5, listTestWindow5.list);
        long cfr_ignored_2 = 0xD86606765BD23CAL ^ l;
        listTestWindow2.listViewColumn = listTestWindow2.listView.addColumn("Name");
        long cfr_ignored_3 = 0x20212F21A41FD0DL ^ l;
        listTestWindow2.listViewColumn_1 = listTestWindow2.listView.addColumn("Year", Comparator.comparingInt(listItemContentUtil -> {
            long l = longValue ^ 0x6FEEA14D7B73L;
            return listItemContentUtil.intValue;
        }), 0.4);
        int n2 = n = 3 ^ 3;
        while (true) {
            if (n2 >= (int)longValue_1) break;
            ListTestWindow listTestWindow6 = listTestWindow;
            ListItemContentUtil listItemContentUtil2 = new ListItemContentUtil(listTestWindow6, listTestWindow6, listTestWindow6.listView);
            long cfr_ignored_4 = 0x2320509527A29AE7L ^ l;
            new ListItemContentUtil(listTestWindow6, listTestWindow6, listTestWindow6.listView).string = "Example " + n;
            listTestWindow.list.add(listItemContentUtil2);
            n2 = ++n;
        }
        ArrayList<WindowContent> arrayList = new ArrayList<WindowContent>();
        arrayList.add(listTestWindow.listView);
        long cfr_ignored_5 = 0x75FE8FF157193A32L ^ l;
        arrayList.add(new ParagraphComponent(listTestWindow, "This is some persistent content that is rendered below the listview"));
        ListTestWindow listTestWindow7 = listTestWindow;
        listTestWindow.tabbedView = new TabbedView((Window)listTestWindow, (List<WindowContent>)arrayList);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ListTestWindow.longValue = VectorUtil.calcUtil3_2(1865190173397703208L, -5104804233605738286L, MethodHandles.lookup().lookupClass()).calcLong_10(260645126261134L);
                    ListTestWindow.listOfObject = new Object[26];
                    ListTestWindow.listOfString_2 = new String[26];
                    ListTestWindow.doVoid_622();
                    ListTestWindow.map = new HashMap<K, V>(13);
                    var5 = ListTestWindow.longValue ^ 55727092242097L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[6];
                    var12_4 = 0;
                    var11_5 = "y\fL\u0014*\u00d5\u00d53nz\u00a0\u00c0\u00a0cp!\u0002\u00aaZ\u0094\\P\u0000\u00ad s,\u009a\u0092\u00a6BM\u00beo2\u00d7\u0097\u00c6\u0093\u00e0\u0087w\u00f8\u0087c\u0000&\u00f4\u00bd\u00fc\u00d0\u00d3\u0017\u00d1\u00e7U\u00ef\u0010\u00db]\u00beB\u00af\u00bd\u0002\u0017\u00b1a\u00acM\u0002\u0093\u00cd+ !\u001b\u00e8\u00e6\u0098\u00d0Ns\b\u0084\u00d0#[\u0017\u00d2/\u00b9u\u0010oo\u00a26\u0083\u001c\u0019\u00a1\u00d0\u00bd\u00f1\u00aes";
                    var13_6 = "y\fL\u0014*\u00d5\u00d53nz\u00a0\u00c0\u00a0cp!\u0002\u00aaZ\u0094\\P\u0000\u00ad s,\u009a\u0092\u00a6BM\u00beo2\u00d7\u0097\u00c6\u0093\u00e0\u0087w\u00f8\u0087c\u0000&\u00f4\u00bd\u00fc\u00d0\u00d3\u0017\u00d1\u00e7U\u00ef\u0010\u00db]\u00beB\u00af\u00bd\u0002\u0017\u00b1a\u00acM\u0002\u0093\u00cd+ !\u001b\u00e8\u00e6\u0098\u00d0Ns\b\u0084\u00d0#[\u0017\u00d2/\u00b9u\u0010oo\u00a26\u0083\u001c\u0019\u00a1\u00d0\u00bd\u00f1\u00aes".length();
                    var10_7 = 24;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ListTestWindow.calcString_527(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "f\u00fcP1\u00dem\u00fd\u00fe\u0092\u00d8\u000b\u00e2G\u00a1.=\u0089\u00f1\u00d1\u00e0\u00bf\u008cR\u00b8\u00c4\u0082\u00b9\u00fd\u00ae\u00b4F\u00c2\u00ba6J\u00d1\u0010\u0010\u00dd\u0011X'E\"]\u008f\u00ee$\u00d2\u00b4\u00e59p\u00a69\u00f8@\u00a7C\n,\u00a8\u0099\u001bv\u00e9=\b\u00ec\u00b8$\u008fP+\u0002'\u0080\u00d3\u00b3L~\u00e6\"\u00ef\u0004\u00e0\u009d\u00c5\u009d?m\u0010\u00d2\u0005it\u00d3\u000e\u0010\ni'\u00ef\u00e4\u008b\u0018\u009d\u001b\u00a9@^\u009a\u0010z\u0097\b4\u0019w\u00b4\u00e0'\u00c6\u00b1\u00a3\u0090\u0095GP";
                        var13_6 = "f\u00fcP1\u00dem\u00fd\u00fe\u0092\u00d8\u000b\u00e2G\u00a1.=\u0089\u00f1\u00d1\u00e0\u00bf\u008cR\u00b8\u00c4\u0082\u00b9\u00fd\u00ae\u00b4F\u00c2\u00ba6J\u00d1\u0010\u0010\u00dd\u0011X'E\"]\u008f\u00ee$\u00d2\u00b4\u00e59p\u00a69\u00f8@\u00a7C\n,\u00a8\u0099\u001bv\u00e9=\b\u00ec\u00b8$\u008fP+\u0002'\u0080\u00d3\u00b3L~\u00e6\"\u00ef\u0004\u00e0\u009d\u00c5\u009d?m\u0010\u00d2\u0005it\u00d3\u000e\u0010\ni'\u00ef\u00e4\u008b\u0018\u009d\u001b\u00a9@^\u009a\u0010z\u0097\b4\u0019w\u00b4\u00e0'\u00c6\u00b1\u00a3\u0090\u0095GP".length();
                        var10_7 = 112;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ListTestWindow.calcString_527(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            ListTestWindow.listOfString = var14_3;
            ListTestWindow.listOfString_1 = new String[6];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -2504745754918038933L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ListTestWindow.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ListTestWindow.listOfString[0] = "c\u00ca\u00a2r(k\u00e4f8\u0080\u00fcAG\u0080\u00ba!";
        ListTestWindow.listOfString[2] = "\u00dbd\u007f\u00a1|!y\u00c3";
        ListTestWindow.listOfString[3] = "\u00c8\u00d6\u008d\u00fa\u0090k\u00d5N\u008c:\u00ae%\u00a3\u00f8\u008e/";
        ListTestWindow.listOfString_2[1] = "java/lang/Integer";
        ListTestWindow.listOfString_2[8] = "java/lang/Boolean";
        ListTestWindow.listOfString_2[10] = "java/lang/Double";
    }

    private static String calcString_527(byte[] byArray) {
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

    private static String calcString_528(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7872;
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
            ListTestWindow.listOfString_1[n2] = ListTestWindow.calcString_527(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_735(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListTestWindow.calcString_528(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_827(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_739(long l, long l2) {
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
            case 0 -> 28;
            case 1 -> 39;
            case 2 -> 24;
            case 3 -> 30;
            case 4 -> 19;
            case 5 -> 18;
            case 6 -> 54;
            case 7 -> 51;
            case 8 -> 11;
            case 9 -> 27;
            case 10 -> 46;
            case 11 -> 6;
            case 12 -> 3;
            case 13 -> 17;
            case 14 -> 32;
            case 15 -> 48;
            case 16 -> 26;
            case 17 -> 59;
            case 18 -> 12;
            case 19 -> 37;
            case 20 -> 53;
            case 21 -> 41;
            case 22 -> 0;
            case 23 -> 60;
            case 24 -> 22;
            case 25 -> 23;
            case 26 -> 29;
            case 27 -> 52;
            case 28 -> 16;
            case 29 -> 20;
            case 30 -> 45;
            case 31 -> 38;
            case 32 -> 55;
            case 33 -> 49;
            case 34 -> 1;
            case 35 -> 9;
            case 36 -> 40;
            case 37 -> 14;
            case 38 -> 42;
            case 39 -> 7;
            case 40 -> 34;
            case 41 -> 5;
            case 42 -> 8;
            case 43 -> 44;
            case 44 -> 33;
            case 45 -> 10;
            case 46 -> 56;
            case 47 -> 35;
            case 48 -> 13;
            case 49 -> 4;
            case 50 -> 25;
            case 51 -> 21;
            case 52 -> 50;
            case 53 -> 36;
            case 54 -> 61;
            case 55 -> 31;
            case 56 -> 63;
            case 57 -> 58;
            case 58 -> 47;
            case 59 -> 57;
            case 60 -> 62;
            case 61 -> 43;
            case 62 -> 2;
            default -> 15;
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
        ListTestWindow.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_622() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0001A\u0003\r T\u001d[\u0001Q:@\rXJ@>H\u000b]\u0010\r;L\u001e_J\u012b";
        objectArray[1] = Integer.TYPE;
        ListTestWindow.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "\u0010\u0011\u0014u!\u0012\f\u000b\u0016);\u0006\u001c\b]8?\u000e\u001a\r\u0007u:\n\u000f\u000f]\u027c";
        objectArray[3] = "-8\u001a&m31\"\u0018zw'!!Sks/'$\t&~6+d\ba11+$\u0019ghh4#\u0018\u007f1\n+9\t^v#5";
        objectArray[4] = "Ne0)BYEj!f?AVm(/";
        objectArray[5] = "I\u001d\u000fyp[U\u0007\r%jOE\u0004F4nGC\u0001\u001cyc^OA\u001d>,YO\u0001\f8u\u0000P\u0006\r ,bO\u001c\u001c\u0001kKQK+8n[K\u0001";
        objectArray[6] = "\u0010TG(K.\u000e\\]g)2\tA";
        objectArray[7] = "@wO/E.Kx^`$ @sZ:";
        objectArray[8] = Boolean.TYPE;
        ListTestWindow.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "D'Z;eOZ/@t\bUC6M(*NA4";
        objectArray[10] = Double.TYPE;
        ListTestWindow.listOfString_2[10] = "java/lang/Double";
        objectArray[11] = "\u000fdH4-p\u0013~Jh7d\u0003}\u0001y3l\u0005x[4>u\t8Zn6i\u00138@x5`\u0003b\\4\u000fi\u0001oJh\u0012`\u0013eN}:";
        objectArray[12] = "\u001dU\u0007H-\u001c\u0001O\u0005\u00147\b\u0011LN\u00050\u001b\u0017\t\u000e\t+\u0000\u0014N\u0003\u0007+\u0000\u001dIN\u0012&\u0019\u0017\t.\t+\u0000\u0014N\u0003\u0007+\u0000\u001dI";
        objectArray[13] = "\u0017-5B(p\t%/\r`p\u0013/7JikS\u0018,jhq;9-@rl\u0012\"";
        objectArray[14] = "]^L%1\u0011ADNy+\u0005QG\u0005h/\rWB_%\"\u0014[\u0002^bm\u0013[BOd4JDEN|m0SNIn'2[I\\";
        objectArray[15] = "X.5fg*Om2\u000f\u03f6\u0012\u0007h<pn.]k'5";
        objectArray[16] = "L\fS;5RH\u000b\r}K\u0437v\u000f^=._LS\fzu";
        objectArray[17] = ":\bG F\u0005fZ\u0000{!Vl\u000er\"EBe\u00049\u007fZ\\:XB:K\u0003`b\u0002;AFm\u001f_#@S\u0000";
        objectArray[18] = "Vc\u00175\u001dtRdIsc\u048blfN|\u0004z\u0002b\u0014p\u000e";
        objectArray[19] = "N{{#\u0006uJ!w)br\u001e)JyZ\"\u0002>0-\u0001q\u0018Ew\"\u0004tC\"7|\u0005#r";
        objectArray[20] = "IA$-^JFSt}0Yy\u000b3/\nO\u0002N\"pPuCJ+v\n\u000e\u0006[t,0";
        objectArray[21] = "3\\W\u0014Xm$\u001fP}\u0519Uo]_G\u000e.*L\u0000\u001d";
        objectArray[22] = "\u0003AfU={\u0007F8\u0013C\u046b9\u0011>L,lP\u001aeR{";
        objectArray[23] = "H\u0011!\u0007JL\u0014Cf\\-\u001f\u001e\u0017\u0014\u0005I\u000b\u0017\u001d_XV\u0015HA$\u001dGJ\u0012{a\u0018\\\u000eN\u0017c[O\u001brDo\rA\u0007\r\u0016bY\u0015vI\u0005?\u001b@\u000b\u0014\u001d>\u000e-";
        objectArray[24] = "\u001dS)P$FH\u001b.\u0010B\r\"\u0011oJx\u001bYT~\u0015\"!\u0018Pw\u0013xZ]A(IB";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "?\u000fg\u000bh3=Lt\u001eT4f\u0010n\u001a.>g\u001aW\u0015(_0\u0010sM43z\u001f{\u001aTa{\u0004nO8c8\u0017{s";
    }

    private static Class calcClass_550(long l, long l2) {
        Class<?> clazz = null;
        int n = ListTestWindow.calcInt_739(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListTestWindow.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1650(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1651(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1652(long l, long l2) {
        int n = ListTestWindow.calcInt_739(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ListTestWindow.calcClass_550(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListTestWindow.calcClass_550(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListTestWindow.calcField_1650(clazz3, string2, clazz2)) != null) {
                    ListTestWindow.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListTestWindow.calcField_1651(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListTestWindow.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListTestWindow.calcClass_550(507951720218711L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1650(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1651(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1652(long l, long l2) {
        int n = ListTestWindow.calcInt_739(l, l2);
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
                clazz3 = ListTestWindow.calcClass_550(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListTestWindow.calcClass_550(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListTestWindow.calcMethod_1650(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListTestWindow.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListTestWindow.calcClass_550(507951720218711L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListTestWindow.calcMethod_1651(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListTestWindow.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListTestWindow.calcClass_550(507951720218711L, 0L);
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

    private static MethodHandle calcMethodHandle_550(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00b5' || c == '\u00f0' || c == '\u00f8' || c == '\u00cd') {
                field = ListTestWindow.calcField_1652(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f0' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListTestWindow.calcMethod_1652(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'G' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_736(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListTestWindow.calcMethodHandle_550(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_828(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListTestWindow.class, "calcObject_735", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListTestWindow.class, "calcObject_736", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

