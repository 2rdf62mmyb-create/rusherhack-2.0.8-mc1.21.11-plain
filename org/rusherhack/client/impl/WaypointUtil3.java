/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import net.minecraft.world.phys.Vec3;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.JsonArrayUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.WaypointManager;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class WaypointUtil3
extends JsonArrayUtil2<Waypoint> {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public Waypoint calcWaypoint_1(JsonElement var1_1) {
        block5: {
            block3: {
                block4: {
                    var2_2 = WaypointUtil3.longValue ^ 17580231086745L;
                    var5_3 = this /* !! */ ;
                    v0 = var1_1 /* !! */ .getAsJsonObject();
                    4181322874697211477L ^ var2_2;
                    var1_1 /* !! */  = v0.get("name").getAsString();
                    5395712897349820409L ^ var2_2;
                    var14_4 = v0.get("server").getAsString();
                    var6_5 = v0.get("x").getAsDouble();
                    var8_6 = v0.get("y").getAsDouble();
                    var10_7 = v0.get("z").getAsDouble();
                    6311007854443968299L ^ var2_2;
                    var12_8 = v0.get("dimension").getAsString().toLowerCase();
                    5122739511550075802L ^ var2_2;
                    var13_9 = v0.get("enabled").getAsBoolean();
                    this /* !! */  = null;
                    var4_10 = WaypointManager.getString();
                    3276337003662758704L ^ var2_2;
                    v1 = var12_8.contains("overworld");
                    if (var4_10 != null) break block3;
                    if (!v1) break block4;
                    this /* !! */  = Dimension.OVERWORLD;
                    break block5;
                }
                4591367970517909253L ^ var2_2;
                v1 = var12_8.contains("nether");
            }
            if (var4_10 != null) ** GOTO lbl47
            if (v1) {
                this /* !! */  = Dimension.NETHER;
            } else {
                7257909013673252083L ^ var2_2;
                v1 = var12_8.contains("end");
lbl47:
                // 2 sources

                this /* !! */  = v1 != false ? Dimension.END : Dimension.OVERWORLD;
            }
        }
        v2 = new Waypoint((String)var1_1 /* !! */ , var14_4, new Vec3(var6_5, var8_6, var10_7), (Dimension)this /* !! */ );
        v2.setEnabled(var13_9);
        if (var4_10 != null) {
            Setting.setBool_49(Setting.isEnabled_2550() == false);
        }
        return v2;
    }

    public void setWaypoint(Waypoint jsonSerializable) {
        long l = longValue ^ 0x7A842862881DL;
        WaypointUtil3 waypointUtil3 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = waypointUtil3;
        super.setJsonSerializable(jsonSerializable2);
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().saveConfig((Configuration)((Object)jsonSerializable));
    }

    public WaypointUtil3() {
        long l = longValue ^ 0x6C409EA69B2EL;
        long cfr_ignored_0 = 0x2B2D979C0A66C73BL ^ l;
        super("waypoints");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                WaypointUtil3.longValue = VectorUtil.calcUtil3_2(8022923563654694724L, 6029703576603586890L, MethodHandles.lookup().lookupClass()).calcLong_10(153573462894738L);
                WaypointUtil3.listOfObject = new Object[41];
                WaypointUtil3.listOfString_2 = new String[41];
                WaypointUtil3.doVoid_979();
                WaypointUtil3.map = new HashMap<K, V>(13);
                var0 = WaypointUtil3.longValue ^ 57724964414202L;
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
                var6_5 = "\u00a6\u00f9\u00e5\u00a5^\u00a7\u00a2\u00b9\u00e4\u00b2]\u008c\u00bf\u00fe\u00855\u00de\u009c0\u00e3\u008am,n\u0085\u00f1[,\u00fa\u00d1?\"\u0018SH`\u0016\u0096\u00b1e\u00b7\u00ee\u001b'\u00c0N\u00ff\u00c9\u0006\u00d4\u0001\u00e5\u00b8@R+\u0091 \u00d1\u00947\u00fc\u00ab\u00dd\u00db\u0014\u00a6\"\u0014\u0005x\u0089>U\u009a7'L!\u00f6\u008918\u0002\u0014y,L\u00b8\u00ef\u0010\u00e9\u00e9hJE\u00bb\u00cfU\u0017z\u0002\u00df\u000eC(\u00ba\u0010\u0088t\u000e\u00f1\u008e[]\u00cb\u008d\u0005\u00a7n=F\u00e3r\u0010\u00a5\u00f9tR \u0017N\u0090?X\u00c2\u00c3\u00836\b\u0017";
                var8_6 = "\u00a6\u00f9\u00e5\u00a5^\u00a7\u00a2\u00b9\u00e4\u00b2]\u008c\u00bf\u00fe\u00855\u00de\u009c0\u00e3\u008am,n\u0085\u00f1[,\u00fa\u00d1?\"\u0018SH`\u0016\u0096\u00b1e\u00b7\u00ee\u001b'\u00c0N\u00ff\u00c9\u0006\u00d4\u0001\u00e5\u00b8@R+\u0091 \u00d1\u00947\u00fc\u00ab\u00dd\u00db\u0014\u00a6\"\u0014\u0005x\u0089>U\u009a7'L!\u00f6\u008918\u0002\u0014y,L\u00b8\u00ef\u0010\u00e9\u00e9hJE\u00bb\u00cfU\u0017z\u0002\u00df\u000eC(\u00ba\u0010\u0088t\u000e\u00f1\u008e[]\u00cb\u008d\u0005\u00a7n=F\u00e3r\u0010\u00a5\u00f9tR \u0017N\u0090?X\u00c2\u00c3\u00836\b\u0017".length();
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
                    var9_3[var7_4++] = WaypointUtil3.calcString_989(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "[\u0089\u0005\u00f3\u00fd\u00a9\u0081\u00c5\u00c5|\u00ecnaj%\u0011\u0010PbVy\u0094\u00b9\u0012VzB\u00e2^[\u00a4}%";
                    var8_6 = "[\u0089\u0005\u00f3\u00fd\u00a9\u0081\u00c5\u00c5|\u00ecnaj%\u0011\u0010PbVy\u0094\u00b9\u0012VzB\u00e2^[\u00a4}%".length();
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
                    var9_3[var7_4++] = WaypointUtil3.calcString_989(var10_9).intern();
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
        WaypointUtil3.listOfString = var9_3;
        WaypointUtil3.listOfString_1 = new String[8];
        WaypointUtil3.listOfString[7] = "zY\u00ad8\u00f2\u009a|k";
        WaypointUtil3.listOfString_2[2] = "java/lang/Double";
        WaypointUtil3.listOfString_2[5] = "java/lang/Boolean";
        WaypointUtil3.listOfString_2[10] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_466(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_989(byte[] byArray) {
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

    private static String calcString_990(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6FF7;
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
            WaypointUtil3.listOfString_1[n2] = WaypointUtil3.calcString_989(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1225(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WaypointUtil3.calcString_990(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1397(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1219(long l, long l2) {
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
            case 0 -> 63;
            case 1 -> 5;
            case 2 -> 44;
            case 3 -> 31;
            case 4 -> 6;
            case 5 -> 28;
            case 6 -> 39;
            case 7 -> 43;
            case 8 -> 37;
            case 9 -> 60;
            case 10 -> 62;
            case 11 -> 19;
            case 12 -> 10;
            case 13 -> 13;
            case 14 -> 0;
            case 15 -> 25;
            case 16 -> 24;
            case 17 -> 53;
            case 18 -> 41;
            case 19 -> 58;
            case 20 -> 18;
            case 21 -> 34;
            case 22 -> 15;
            case 23 -> 47;
            case 24 -> 23;
            case 25 -> 55;
            case 26 -> 42;
            case 27 -> 8;
            case 28 -> 27;
            case 29 -> 29;
            case 30 -> 17;
            case 31 -> 32;
            case 32 -> 57;
            case 33 -> 11;
            case 34 -> 2;
            case 35 -> 4;
            case 36 -> 59;
            case 37 -> 48;
            case 38 -> 49;
            case 39 -> 61;
            case 40 -> 22;
            case 41 -> 46;
            case 42 -> 40;
            case 43 -> 56;
            case 44 -> 36;
            case 45 -> 51;
            case 46 -> 14;
            case 47 -> 52;
            case 48 -> 12;
            case 49 -> 9;
            case 50 -> 3;
            case 51 -> 33;
            case 52 -> 50;
            case 53 -> 26;
            case 54 -> 16;
            case 55 -> 1;
            case 56 -> 7;
            case 57 -> 20;
            case 58 -> 30;
            case 59 -> 38;
            case 60 -> 45;
            case 61 -> 54;
            case 62 -> 35;
            default -> 21;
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
        WaypointUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_979() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "m6sxS2q,q$I&a/:5M.g*`x@7kja\"H+qj{4K\"a0gxe.o!z%H(l";
        objectArray[1] = "\u0012xX\u0013\t\u001e\u001epYX@\u0016\u0002x[\u0013$\u0002\u001eypQ\u000b\u001c\u0014yA";
        objectArray[2] = Double.TYPE;
        WaypointUtil3.listOfString_2[2] = "java/lang/Double";
        objectArray[3] = "\u0019>DKQS\u00121U\u0004,K\u00016\\M";
        objectArray[4] = "\u0011-B[\tN\r7@\u0007\u0013Z\u001d4\u000b\u0016\u0014I\u001bqV\u0010\u000fO\u00171B[(^\n+L\u001b\u001c";
        objectArray[5] = Boolean.TYPE;
        WaypointUtil3.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "\u0015\u000fp[F\u0017\t\u0015r\u0007\\\u0003\u0019\u00169\u0016X\u000b\u001f\u0013c[U\u0012\u0013Sb\u001c\u001a\u0015\u0013\u0013s\u001aCL-\u0014y\u0011[\u0015,\u0014r\u0002|\u0003\u0014\u0019{\u0010F \u001b\u000er";
        objectArray[7] = "\ny6\u0010\"6\u0006q7[k>\u001ay5\u0010\u000f*\u0006x\u0014\\/<\nb";
        objectArray[8] = ";\u0002Z\u0003e+'\u0018X_\u007f?7\u001b\u0013N{71\u001eI\u0003~3$\u001c\u0013\u051a";
        objectArray[9] = "I\":CkfB-+\f\u0006bB1\u001fG4\u007fF-/G";
        objectArray[10] = Void.TYPE;
        WaypointUtil3.listOfString_2[10] = "java/lang/Void";
        objectArray[11] = "<UU'\u0019\b OW{\u0003\u001c0L\u001cj\u0007\u00146IF'\n\r:\tAp\u0018\t6J\u001c~\n\u0004#H[g\u001fS\u0004FKy\u0004\u0014=S";
        objectArray[12] = "i5\u0003\u001bf7u/\u0001G|#e,JVx+c)\u0010\u001b}/v+J\u04ef";
        objectArray[13] = "k\"\"\u000er\fk\"5R~\u0003qi5L~\u0016v\u0018g\u0015.";
        objectArray[14] = "Jin\u001f\\}VslCFiFp'RAz@5|EGdV5]XCmW";
        objectArray[15] = "\u001dqUCTO\u0001kW\u001fN[\u0011h\u001c\u000eJS\u0017mFCOW\u0002o\u001c\u0096";
        objectArray[16] = "zb\u0003MkCfx\u0001\u0011qWv{J\u0000u_p~\u0010MxF|>\u0007\fwP|wJ vXsy\u0003\u0016kWay\u000b\r";
        objectArray[17] = "gp/w|c{j-+fwkif:b\u007fml<w\u0451";
        objectArray[18] = "]~Y\u001a2EVqHUSK]zL\u000f";
        objectArray[19] = " c B\u001cJ/f$&3c\\]+\u0018EAr2$\u001dA";
        objectArray[20] = "B\u001fTUbZXT\u000e+|\u000fFl\u0015gt\u001fPA\u0003+*\u001bAT\u000b\u0011q\u0000\u0004Fn";
        objectArray[21] = "T}\u007fjAiN6%\u0014_<P\u000e>OL+M!*\u0014\n7H$)vT3\u0017?E";
        objectArray[22] = "\u001d2\\\u000e\u0010_D(\u0017\u0003*\u03ca-1\u001d]TN\u0015+V\u0007*\u0000R8\u001f\u0002Z]Sw\u001ag";
        objectArray[23] = "ol01D/<ob=8lorb\u001c_qhm`WRo8mp-\tzga\u000fk\u0000|kbm0Vkc\f";
        objectArray[24] = "#\u000ekM*S$B1\u001b\u0013\u03f6\u0018\u0003n\u001d~CzX8\nv-";
        objectArray[25] = "]\u001fqk\u0017M\u000b\u0001(azPaF)j\u0019\u0010\u0003\u0018-5\u0002|[\u001a+m\u0016\u001e\u0005\u001etvz";
        objectArray[26] = "+(@<6&u,\u001f'Z8v\nC 7>Z'_2Z~w*G38 su\\_";
        objectArray[27] = "=\u000bfgH m\u0010&'9(m\u001e[ _#c\u000e9~[|xb# \u00039qZ9kYG";
        objectArray[28] = "{,ND^nag\u0014:@;\u007f_\u000fxT1eQ\u001eXB=\u007f\u0016IS\u0012+rq\u0019HRk\u0003";
        objectArray[29] = "\u0016vsj,\u0013\u001b=zj\\\u02de|nw::\u0006D=th6z";
        objectArray[30] = "\u000e\u0013M8M\nUVQg(\u044f3PT`K^Q\u000eP?P2";
        objectArray[31] = "\u0018\fU]BiF\b\nF.`E\fMWOmYj\u000fD_r\u001f\u0001A\u0005L:\"V\tUCe@\r_BK\u000b";
        objectArray[32] = "?[Q\fPs8\u0017\u000bZi\u01e9\u0004VT\\\u0004cf\r\u0002K\f\r:\u0018\rU\u00066<\u000bRTi";
        objectArray[33] = "\u00147m\u0019\r\u001e\u000e|7g\u0013K\u0010D,-\u001bA\b`>\u0001|\u001aTf:\t\u001eA\u0002q2g";
        objectArray[34] = "<\u00116T{\u00013\u001420^0AuRwC*@/=\u000e\"\nn@2\u000b&";
        objectArray[35] = "!\u0018=49n.\u001d9P\u001dLMfK\n[1/\u001db24>*\u0019";
        objectArray[36] = "<~\"O\b 15+Ox\u0381Ve7D\u00179?h|M\u0017";
        objectArray[37] = "xl2\be\f!vy\u0005_\u0313H(6\u0010g\t8u7_blve(\u00030Wpvw\u0002_";
        objectArray[38] = "{\u001aB[7h&\u001b\r^Rc)\u0019~\u0005;r \b_cn /\b]\u00015v8\u00003] y&\n\b[3&'e";
        objectArray[39] = "5\u0013\u0005Ozml\tNB@d\u0005YOX.`w\t\u001f\u001b?\r4Y\u0000H-\u007fd\tCY@";
        Object[] objectArray2 = objectArray;
        objectArray[40] = "V?B&\u001b)\u001b&Pyybg|Hy\u001a\"\u0005\"L&\u0001N] J~\u0015,\u0003$\u0015ey";
    }

    private static Class calcClass_878(long l, long l2) {
        Class<?> clazz = null;
        int n = WaypointUtil3.calcInt_1219(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WaypointUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2634(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2635(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2636(long l, long l2) {
        int n = WaypointUtil3.calcInt_1219(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WaypointUtil3.calcClass_878(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WaypointUtil3.calcClass_878(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WaypointUtil3.calcField_2634(clazz3, string2, clazz2)) != null) {
                    WaypointUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WaypointUtil3.calcField_2635(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WaypointUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WaypointUtil3.calcClass_878(1313901277405777L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2634(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2635(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2636(long l, long l2) {
        int n = WaypointUtil3.calcInt_1219(l, l2);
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
                clazz3 = WaypointUtil3.calcClass_878(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WaypointUtil3.calcClass_878(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WaypointUtil3.calcMethod_2634(clazz, string, clazz2, n2, classArray2)) != null) {
                        WaypointUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WaypointUtil3.calcClass_878(1313901277405777L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WaypointUtil3.calcMethod_2635(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WaypointUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WaypointUtil3.calcClass_878(1313901277405777L, 0L);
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

    private static MethodHandle calcMethodHandle_878(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'M' || c == '\u00f9' || c == '\u00cc' || c == '\u00d6') {
                field = WaypointUtil3.calcField_2636(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WaypointUtil3.calcMethod_2636(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1226(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WaypointUtil3.calcMethodHandle_878(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1398(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WaypointUtil3.class, "calcObject_1225", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WaypointUtil3.class, "calcObject_1226", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

