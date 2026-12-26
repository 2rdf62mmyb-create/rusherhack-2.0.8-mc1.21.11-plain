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
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WaypointUtil;
import org.rusherhack.client.impl.WaypointsWindow;
import org.rusherhack.local.LocalAccess;

public final class ContextActionUtil3
extends ListItemContent {
    private final Waypoint waypoint;
    public final /* synthetic */ WaypointsWindow waypointsWindow;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getAsString(ListView$Column object) {
        long l = longValue ^ 0x491A4DE3DC7FL;
        boolean bl = ResizeableWindowUtil2.isEnabled_1681();
        ContextActionUtil3 contextActionUtil3 = object2;
        Object object2 = object;
        object = contextActionUtil3;
        Object object3 = object2;
        ListView$Column listView$Column = ((ContextActionUtil3)object).waypointsWindow.listViewColumn_1;
        if (!bl) {
            if (object3 == listView$Column) {
                return ((ContextActionUtil3)object).waypoint.getName();
            }
            object3 = object2;
            listView$Column = ((ContextActionUtil3)object).waypointsWindow.listViewColumn;
        }
        if (!bl) {
            if (object3 == listView$Column) {
                return ((ContextActionUtil3)object).waypoint.getServer();
            }
            object3 = object2;
            listView$Column = ((ContextActionUtil3)object).waypointsWindow.listViewColumn_2;
        }
        if (object3 == listView$Column) {
            if (((ContextActionUtil3)object).waypoint.isEnabled()) {
                long cfr_ignored_0 = 0x7FDD7F670BB5CA2FL ^ l;
                return "Enabled";
            }
            long cfr_ignored_1 = 0x47EB5343C7842765L ^ l;
            return "Disabled";
        }
        long cfr_ignored_2 = 0x16ABAD6D03E0A556L ^ l;
        return "null";
    }

    @Override
    @Nullable
    public List<ContextAction> getContextMenu() {
        long l = longValue ^ 0x314F4E24F1A5L;
        ContextActionUtil3 contextActionUtil3 = arrayList;
        long cfr_ignored_0 = 0x326B32357884F0E8L ^ l;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ContextAction("Edit", () -> {
            long l = longValue ^ 0xD169BDAA96FL;
            ContextActionUtil3 contextActionUtil3 = this;
            RusherHackAPI.getWindowManager().popupWindow(new WaypointUtil(contextActionUtil3.waypointsWindow, contextActionUtil3.waypoint));
        }));
        long cfr_ignored_1 = 0x1CBF61959ADC6A16L ^ l;
        arrayList.add(new ContextAction("Toggle", () -> {
            long l = longValue ^ 0x28BB93FCDA97L;
            boolean bl = ResizeableWindowUtil2.isEnabled_1680();
            ContextActionUtil3 contextActionUtil3 = this;
            int n = contextActionUtil3.waypoint.isEnabled();
            if (bl) {
                n = n == 0 ? 3 & 5 : 0;
            }
            contextActionUtil3.waypoint.setEnabled(n != 0);
            JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().doVoid_1048();
        }));
        long cfr_ignored_2 = 0x3387582C137FEECL ^ l;
        arrayList.add(new ContextAction("Delete", () -> {
            long l = longValue ^ 0x50E76F780E95L;
            JsonConfigurationUtil.jsonConfigurationUtil.getWaypointManager().removeWaypoint(this.waypoint);
        }));
        return arrayList;
    }

    public ContextActionUtil3(WaypointsWindow waypointsWindow, Window window, Waypoint object) {
        long l = longValue ^ 0x44F60616F407L;
        ContextActionUtil3 contextActionUtil3 = object2;
        Object object2 = object;
        object = contextActionUtil3;
        ((ContextActionUtil3)object).waypointsWindow = waypointsWindow;
        ((ListItemContent)object)(window, ((ContextActionUtil3)object).waypointsWindow.listView);
        ((ContextActionUtil3)object).waypoint = object2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ContextActionUtil3.longValue = VectorUtil.calcUtil3_2(4706555990079403L, 8390803316224063666L, MethodHandles.lookup().lookupClass()).calcLong_10(140210694916831L);
                ContextActionUtil3.listOfObject = new Object[41];
                ContextActionUtil3.listOfString_2 = new String[41];
                ContextActionUtil3.doVoid_962();
                ContextActionUtil3.map = new HashMap<K, V>(13);
                var0 = ContextActionUtil3.longValue ^ 41743903131806L;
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
                var6_5 = "\u0097\u00f5\"\u00dd\u00aaJ\u000f\u00de>M\u00bb/\u00f3O\u009dd\u0010tn\u00d2zZ\u000b\u0010\u0086\u009bg\u008e3J;\u0094\u00d6\u0010)&\u00d5i<_*#6\u00d4p\u009aF\u00ec\u00f0%\u0010\u00b0\u00a4v\u000bM\u009f\u00a6\u00a9\u00e9\u00abMfQ\u00b1\u00d0L";
                var8_6 = "\u0097\u00f5\"\u00dd\u00aaJ\u000f\u00de>M\u00bb/\u00f3O\u009dd\u0010tn\u00d2zZ\u000b\u0010\u0086\u009bg\u008e3J;\u0094\u00d6\u0010)&\u00d5i<_*#6\u00d4p\u009aF\u00ec\u00f0%\u0010\u00b0\u00a4v\u000bM\u009f\u00a6\u00a9\u00e9\u00abMfQ\u00b1\u00d0L".length();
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
                    var9_3[var7_4++] = ContextActionUtil3.calcString_967(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "l\u0080\u0003\u00b5cF\u0098\u00a7\u00f9L\u00f9\u00e9r\u00d0\u00d1l\u008f\u00a1\u008d\u00d6\u001e\u00dc\u0014\u0015\u0018/\t\u00fbKF[\u00b1\u0010Me\u00c9\u008c\u00be9T\u0016\u00b4Z\u00f9\u00d9\u00de\u00b37\u0013";
                    var8_6 = "l\u0080\u0003\u00b5cF\u0098\u00a7\u00f9L\u00f9\u00e9r\u00d0\u00d1l\u008f\u00a1\u008d\u00d6\u001e\u00dc\u0014\u0015\u0018/\t\u00fbKF[\u00b1\u0010Me\u00c9\u008c\u00be9T\u0016\u00b4Z\u00f9\u00d9\u00de\u00b37\u0013".length();
                    var5_7 = 32;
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
                    var9_3[var7_4++] = ContextActionUtil3.calcString_967(var10_9).intern();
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
        ContextActionUtil3.listOfString = var9_3;
        ContextActionUtil3.listOfString_1 = new String[6];
        ContextActionUtil3.listOfString[5] = "\u00c2?Q\u00f1\u009f\u009c\u00d7\u00f6";
        ContextActionUtil3.listOfString_2[4] = "java/lang/Void";
        ContextActionUtil3.listOfString_2[13] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_457(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_967(byte[] byArray) {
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

    private static String calcString_968(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2A12;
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
            ContextActionUtil3.listOfString_1[n2] = ContextActionUtil3.calcString_967(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1201(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ContextActionUtil3.calcString_968(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1369(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1195(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 29;
            case 2 -> 8;
            case 3 -> 34;
            case 4 -> 5;
            case 5 -> 16;
            case 6 -> 30;
            case 7 -> 56;
            case 8 -> 43;
            case 9 -> 14;
            case 10 -> 42;
            case 11 -> 40;
            case 12 -> 1;
            case 13 -> 25;
            case 14 -> 57;
            case 15 -> 51;
            case 16 -> 0;
            case 17 -> 4;
            case 18 -> 35;
            case 19 -> 41;
            case 20 -> 26;
            case 21 -> 10;
            case 22 -> 12;
            case 23 -> 54;
            case 24 -> 19;
            case 25 -> 60;
            case 26 -> 44;
            case 27 -> 31;
            case 28 -> 17;
            case 29 -> 24;
            case 30 -> 9;
            case 31 -> 39;
            case 32 -> 63;
            case 33 -> 50;
            case 34 -> 23;
            case 35 -> 20;
            case 36 -> 22;
            case 37 -> 7;
            case 38 -> 38;
            case 39 -> 28;
            case 40 -> 37;
            case 41 -> 45;
            case 42 -> 47;
            case 43 -> 36;
            case 44 -> 61;
            case 45 -> 53;
            case 46 -> 33;
            case 47 -> 49;
            case 48 -> 62;
            case 49 -> 21;
            case 50 -> 3;
            case 51 -> 6;
            case 52 -> 52;
            case 53 -> 13;
            case 54 -> 2;
            case 55 -> 46;
            case 56 -> 11;
            case 57 -> 15;
            case 58 -> 58;
            case 59 -> 59;
            case 60 -> 48;
            case 61 -> 18;
            case 62 -> 32;
            default -> 27;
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
        ContextActionUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_962() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u007fI\u000f4*!cS\rh05sPFy4=uU\u001c419`WF\u04a7";
        objectArray[1] = "[S\u001c$\"CGI\u001ex8WWJUi<_QO\u000f$9[DMU\u0519";
        objectArray[2] = "OY;=R\u007fSC9aHkC@rpLcEE(=AzI\u0005/jS~EFrZwcNO3dmkNJ;vR";
        objectArray[3] = ">*]4I`\"0_hSt23\u0014yW|46N4Ze8v\\\u007fZa$*_4L|?<Um\u0015B86^uL";
        objectArray[4] = Void.TYPE;
        ContextActionUtil3.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "Mn$\u001bxlQt&GbxAwmVfpGr7\u001bkiK2\u0011@yqGn\u000bTircL\n";
        objectArray[6] = "^;\u0012M2IB!\u0010\u0011(]R\"[\u0000,UT'\u0001M!LXg\u0006\u001a3HT$[\u0014!EA&\u001c\r4\u0012f(\f\u0013/U_=";
        objectArray[7] = "\b-\u0003\u007fGS\u00147\u0001#]G\u00044J2YO\u00021\u0010\u007fTV\u000eq\u00118\u001bQ\u000e1\u0000>B\b\u00116\u0001&\u001bj\u000e,\u0010\u0007\\C\u0010{'>YS\n1";
        objectArray[8] = "ti\u000b\u001f\u00149\u007ff\u001aPi!la\u0013\u0019";
        objectArray[9] = "l,R\u0007Xvl,E[TyvgEETlq\u0016\u0017\u001c\u0004";
        objectArray[10] = "-\u0016'H791\f%\u0014--!\u000fn\u0005)%'\n4H,!2\bn\u03cf";
        objectArray[11] = "'N\u001b:vK;T\u0019fl_+WRwhW-R\b:eN!\u0012\t`mR;\u0012\u0013vn[+H\u000f:TR)E\u0019fI[;O\u001dsa";
        objectArray[12] = "`L&Q9r|V$\r#flUo\u001c'njP5Q\"j\u007fRo\u03ac";
        objectArray[13] = Boolean.TYPE;
        ContextActionUtil3.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = "}\u0011Ta\u0019^a\u000bV=\u0003Jq\b\u001d,\u0007Bw\rGa\u0002Fb\u000f\u001d\u0578";
        objectArray[15] = "~1jBD6b+h\u001e^\"r(#\u000fZ*t-yB\u0469";
        objectArray[16] = "{\f]\u000eoxg\u0016_Rulw\u0015\u0014Cqdq\u0010N\u000e|}}POI3z}\u0010^Oj#b\u0017_W3A}\rNvthc";
        objectArray[17] = "vxKD\n=hpQ\u000bh!om";
        objectArray[18] = ":W@Wu+1XQ\u0018\u0014%:SUB";
        objectArray[19] = "\u000bj@$0tK%Z\u001c\u020bEM&\u0003a-?\f7\u0001l";
        objectArray[20] = "{sIyb~;<SA\u012fOkp\u0003qc*`rW0";
        objectArray[21] = "u\u001aX<2V'\u0019\u001c;U\u0004$\u0000~-/\u0015$\u0006%}/\u0014,\u0002A!7\u0012%|";
        objectArray[22] = ",\u000eL&& w\u0014\u0006 \u001e9*\u001c<)ol?\t]|}m|p\r#~98NZz%7F";
        objectArray[23] = "{\u0019ox\u0003xj\u001c)|l~\u007fC0`\u0001[{W/y\rbn&kx\u0011xu\u001b9{U\u007f\u0012\u001c&n\u0005bvXhs]\u0004";
        objectArray[24] = "Ue3\u0003\u000e\tSxw{Um\u000ea`\u0018P\u0011Jl`\u001c?SMsl\u0014C\u0017@sh{";
        objectArray[25] = "p`\u001f<\u0004\u0004&6\u001e3=$O7X<X\u0007+k@:Qyrp]&C\u001d.h[/=";
        objectArray[26] = "\u001a\\lk)\u0014\u001eL;jD\t%\u001c*d![A@2b(%\u0018[/~:ADC)wD";
        objectArray[27] = "&'_:g\\}!\u0004z\r\u03ca\u0016i\u0005ad\u001f(>\\:ja";
        objectArray[28] = "p$H\fzO\"'\f\u000b\u001d\u001d!>s\u0019x\u001fL\u007fO\u000fx\f(#W\tqr";
        objectArray[29] = "T8MXrjR%\t \u0472\u000eK\u007f\n\u0018!?\u000b0\u0010";
        objectArray[30] = "Ile^v8Jj$\n\u001b\u007f\u0017n'IDf\u0016z=N\u001b=\u001ama[th\u0019\u007f#1!v\u0000\u007f<Ue8\u001d'Z";
        objectArray[31] = "RwMt\u001c\tCr\u000bps\u03bc;r\u0004b\u001a\u0013_6J\u007fBu";
        objectArray[32] = "\u0005\tEJ\u0012\u000eEF_r\u001b?CE\u0006\u000f\u000fE\u0002T\u0004\u0002";
        objectArray[33] = "\u0006v/J\u001cdF95r\u0503U@:l\u000f\u0001/\u0001+n\u0002";
        objectArray[34] = "D.HQm\u0005B9_\u001e\u0015\u0016\u0012.j\u0000s\u0015\u0018-p\bs\u0010\u0010?Oa,\u0003@=X^/\u0005\u0001i5";
        objectArray[35] = "!xSB4\u000689\u001e\u0015O\u03a3HiVQ!\u0010%p\u0017\u001cv";
        objectArray[36] = "Z'z4<m\\:>L\u04ce\t\u00038;0j4Q;\u007f7";
        objectArray[37] = "D:\u0006!P'\u001f<]a:\u010btt\\zSdJ#\u0005!]\u001a";
        objectArray[38] = "k@m8Y\u001ar\u0001 o\"\u0181\u0002Q/nD\u0018~@*(@w";
        objectArray[39] = "dM\u0002\u0011}U6NF\u0016\u001a\u00135W2\u000bs\u0002<F\u0013m+\t8B\u0001S|PcL\u007fWk\u00181M\u001b\u0013%\u0005i+";
        Object[] objectArray2 = objectArray;
        objectArray[40] = ":\f\u0006$\roh\u000fB#j3}'\u001d1\u00006k\u0006{i\u000b2o\u0014E>Riaj";
    }

    private static Class calcClass_862(long l, long l2) {
        Class<?> clazz = null;
        int n = ContextActionUtil3.calcInt_1195(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ContextActionUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2586(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2587(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2588(long l, long l2) {
        int n = ContextActionUtil3.calcInt_1195(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ContextActionUtil3.calcClass_862(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ContextActionUtil3.calcClass_862(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ContextActionUtil3.calcField_2586(clazz3, string2, clazz2)) != null) {
                    ContextActionUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ContextActionUtil3.calcField_2587(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ContextActionUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ContextActionUtil3.calcClass_862(1315008872531318L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2586(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2587(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2588(long l, long l2) {
        int n = ContextActionUtil3.calcInt_1195(l, l2);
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
                clazz3 = ContextActionUtil3.calcClass_862(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ContextActionUtil3.calcClass_862(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ContextActionUtil3.calcMethod_2586(clazz, string, clazz2, n2, classArray2)) != null) {
                        ContextActionUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ContextActionUtil3.calcClass_862(1315008872531318L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ContextActionUtil3.calcMethod_2587(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ContextActionUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ContextActionUtil3.calcClass_862(1315008872531318L, 0L);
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

    private static MethodHandle calcMethodHandle_862(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f8' || c == 'O' || c == '\u00f1' || c == '\u00d1') {
                field = ContextActionUtil3.calcField_2588(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ContextActionUtil3.calcMethod_2588(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1202(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ContextActionUtil3.calcMethodHandle_862(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1370(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ContextActionUtil3.class, "calcObject_1201", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ContextActionUtil3.class, "calcObject_1202", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

