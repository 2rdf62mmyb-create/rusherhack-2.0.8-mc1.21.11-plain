/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.objects;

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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerMessage$Whisper;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public class PlayerMessage {
    private final String string;
    private final String string_1;
    private static boolean boolValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public PlayerMessage(String string, String object) {
        PlayerMessage playerMessage = object2;
        Object object2 = object;
        Object object3 = object = playerMessage;
        object();
        ((PlayerMessage)object3).string_1 = string;
        ((PlayerMessage)object3).string = object2;
    }

    public String getSender() {
        long l = longValue ^ 0x2ED18DAC207EL;
        return this.string_1;
    }

    public static String calcString_112(String string) {
        long l = longValue ^ 0x324CBA1D21A3L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 & 5);
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 4 << (2 ^ 3);
        int cfr_ignored_0 = 2 ^ 5;
        int n4 = n2;
        int n5 = 4 << 4 ^ 3 & 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    /*
     * Unable to fully structure code
     */
    public static PlayerMessage parse(String var0, boolean var1_1) {
        block40: {
            block27: {
                block28: {
                    var2_2 = PlayerMessage.longValue ^ 29408897061702L;
                    var4_3 = PlayerInput.getString();
                    v0 = var5_4 = var0;
                    if (var4_3 == null) {
                        if (v0 == null) {
                            return new PlayerMessage(null, "");
                        }
                        v0 = var5_4;
                    }
                    var10_5 = v0.split(" ");
                    var6_6 = null;
                    var7_7 = 3 ^ 3;
                    var8_8 = 3 >> 2;
                    v1 = var9_9 = 3 ^ 3;
                    while (true) {
                        block36: {
                            block33: {
                                block39: {
                                    block37: {
                                        block38: {
                                            block34: {
                                                block35: {
                                                    block32: {
                                                        block29: {
                                                            block31: {
                                                                block30: {
                                                                    if (v1 >= Math.min(var10_5.length, 5)) break;
                                                                    var0 = var10_5[var9_9];
                                                                    v2 = var5_4;
                                                                    var11_11 = v2.substring(v2.indexOf(var0) + var0.length()).trim();
                                                                    v3 = var6_6;
                                                                    if (var4_3 != null) break block27;
                                                                    if (var4_3 != null) break block30;
                                                                    if (v3 != null) break block31;
                                                                    v4 = var0;
                                                                }
                                                                v5 = v4.startsWith("<");
                                                                if (var4_3 == null) {
                                                                    if (v5) {
                                                                        v5 = var0.endsWith(">");
                                                                        if (var4_3 == null) {
                                                                            if (v5) {
                                                                                v6 = var0;
                                                                                var6_6 = v6.substring(2 ^ 3, v6.length() - (3 & 5));
                                                                                var5_4 = var11_11;
                                                                                v7 = var8_8;
                                                                                break block28;
                                                                            } else {
                                                                                ** GOTO lbl-1000
                                                                            }
                                                                        }
                                                                    } else lbl-1000:
                                                                    // 3 sources

                                                                    {
                                                                        v5 = var1_1;
                                                                    }
                                                                }
                                                                if (!v5) {
                                                                    var14_14 = Globals.Minecraft;
                                                                    if (var14_14.player != null) {
                                                                        var12_12 = var0.replace(":", "");
                                                                        var13_13 = RusherHackAPI.getServerState().getOnlinePlayers().iterator();
                                                                        while (var13_13.hasNext()) {
                                                                            v8 = var13_13.next().method_2966().name();
                                                                            while (v8.equalsIgnoreCase(var12_12)) {
                                                                                var6_6 = var12_12;
                                                                                v8 = var5_4;
                                                                                if (var4_3 != null) continue;
                                                                                break block29;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            v8 = var5_4;
                                                        }
                                                        v9 = v8.contains(":");
                                                        if (var4_3 != null) break block32;
                                                        if (v9 == 0) break block33;
                                                        v9 = var9_9;
                                                    }
                                                    if (var4_3 != null) break block34;
                                                    if (v9 <= 0) break block35;
                                                    4889710747149295054L ^ var2_2;
                                                    v9 = (int)var0.equalsIgnoreCase("whispers:");
                                                    if (var4_3 != null) break block34;
                                                    if (v9 == 0) break block35;
                                                    var12_12 = var10_5[var9_9 - (3 >> 1)];
                                                    2 ^ 3;
                                                    var6_6 = var12_12;
                                                    v10 = var0;
                                                    break block36;
                                                }
                                                3554958280253074913L ^ var2_2;
                                                v9 = (int)var0.toLowerCase().contains("whisper");
                                            }
                                            if (var4_3 != null) break block37;
                                            if (v9 == 0) break block38;
                                            v9 = (int)var0.replace(":", "").equalsIgnoreCase(var6_6);
                                            if (var4_3 != null) break block37;
                                            if (v9 != 0) break block38;
                                            5 >> 2;
                                            v10 = var0;
                                            break block36;
                                        }
                                        v11 = var0;
                                        if (var4_3 != null) break block39;
                                        2658966914040439918L ^ var2_2;
                                        v9 = (int)v11.equalsIgnoreCase("to");
                                    }
                                    if (v9 == 0) break block33;
                                    v11 = var6_6;
                                }
                                if (v11 == null) {
                                    3 & 5;
                                }
                            }
                            v10 = var0;
                        }
                        v1 = (int)v10.endsWith(":");
                        if (var4_3 != null) continue;
                        if (v1 != 0) {
                            var5_4 = var11_11;
                            v7 = var8_8;
                            break block28;
                        }
                        v1 = ++var9_9;
                    }
                    v7 = var8_8;
                }
                if (v7 == 0) break block40;
                v3 = Globals.Minecraft.method_1548().method_1676();
            }
            var9_10 = v3;
            return new PlayerMessage$Whisper(var9_10, var6_6, var5_4);
        }
        if (var7_7 != 0) {
            return new PlayerMessage$Whisper(var6_6, Globals.Minecraft.method_1548().method_1676(), var5_4);
        }
        return new PlayerMessage(var6_6, var5_4);
    }

    public String getMessage() {
        long l = longValue ^ 0x13E4E3D37159L;
        return this.string;
    }

    public static void setBool_8(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_160() {
        return boolValue;
    }

    public static boolean isEnabled_161() {
        boolean bl = PlayerMessage.isEnabled_160();
        return !bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-3530293496479644782L, 3090689460467392659L, MethodHandles.lookup().lookupClass()).calcLong_10(254810179841494L);
        long l = longValue ^ 0xDE91ED7DC1EL;
        listOfObject = new Object[56];
        listOfString_2 = new String[56];
        PlayerMessage.doVoid_188();
        map = new HashMap(13);
        PlayerMessage.setBool_8(true);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00b7X\u00ceB\u00fcPB1\u009aVT\u00b0U\u00bf\u00bc\u0013\u0018+\u00c8\u009c\u0083t\u00c9\u00fc\u009d\u00baO\u00cf\u00fe\u001c/\u001ds\u001e@\u0095u\u00c7\u009a\u00e4\u00b1\u0010\u0018\u00e8\u00bc\u00e0\u00e2>\u00bc\u00f5\u00ad\u0081p\u00f2\\\u00e1\u0017:";
        int n2 = "\u00b7X\u00ceB\u00fcPB1\u009aVT\u00b0U\u00bf\u00bc\u0013\u0018+\u00c8\u009c\u0083t\u00c9\u00fc\u009d\u00baO\u00cf\u00fe\u001c/\u001ds\u001e@\u0095u\u00c7\u009a\u00e4\u00b1\u0010\u0018\u00e8\u00bc\u00e0\u00e2>\u00bc\u00f5\u00ad\u0081p\u00f2\\\u00e1\u0017:".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PlayerMessage.calcString_113(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                PlayerMessage.listOfString_2[1] = "java/lang/Integer";
                PlayerMessage.listOfString_2[2] = "java/lang/Character";
                PlayerMessage.listOfString_2[5] = "java/lang/Boolean";
                PlayerMessage.listOfString_2[6] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_108(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_113(byte[] byArray) {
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

    private static String calcString_114(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x739E;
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
            PlayerMessage.listOfString_1[n2] = PlayerMessage.calcString_113(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_224(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerMessage.calcString_114(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_231(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_200(long l, long l2) {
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
            case 1 -> 0;
            case 2 -> 6;
            case 3 -> 15;
            case 4 -> 41;
            case 5 -> 38;
            case 6 -> 16;
            case 7 -> 7;
            case 8 -> 35;
            case 9 -> 43;
            case 10 -> 31;
            case 11 -> 1;
            case 12 -> 22;
            case 13 -> 9;
            case 14 -> 21;
            case 15 -> 39;
            case 16 -> 46;
            case 17 -> 13;
            case 18 -> 17;
            case 19 -> 51;
            case 20 -> 53;
            case 21 -> 28;
            case 22 -> 59;
            case 23 -> 23;
            case 24 -> 54;
            case 25 -> 61;
            case 26 -> 33;
            case 27 -> 60;
            case 28 -> 63;
            case 29 -> 44;
            case 30 -> 8;
            case 31 -> 50;
            case 32 -> 37;
            case 33 -> 29;
            case 34 -> 57;
            case 35 -> 62;
            case 36 -> 32;
            case 37 -> 25;
            case 38 -> 24;
            case 39 -> 26;
            case 40 -> 36;
            case 41 -> 18;
            case 42 -> 58;
            case 43 -> 2;
            case 44 -> 30;
            case 45 -> 11;
            case 46 -> 20;
            case 47 -> 42;
            case 48 -> 27;
            case 49 -> 5;
            case 50 -> 56;
            case 51 -> 47;
            case 52 -> 48;
            case 53 -> 40;
            case 54 -> 45;
            case 55 -> 10;
            case 56 -> 49;
            case 57 -> 34;
            case 58 -> 3;
            case 59 -> 52;
            case 60 -> 12;
            case 61 -> 14;
            case 62 -> 4;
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
        PlayerMessage.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_188() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Xu)\u0004\u0002\u0010Sz8K\u007f\b@}1\u0002";
        objectArray[1] = Integer.TYPE;
        PlayerMessage.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = Character.TYPE;
        PlayerMessage.listOfString_2[2] = "java/lang/Character";
        objectArray[3] = "i]\u0005Ai9uG\u0007\u001ds-eDL\fw%cA\u0016Az<o\u0001\u0017\u001br u\u0001\r\rq)e[\u0011AK gV\u0007\u001dV)u\\\u0003\b~";
        objectArray[4] = "\u000bi<N?K\u000bi+\u00123D\u0011\"+\f3Q\u0016SyUc";
        objectArray[5] = Boolean.TYPE;
        PlayerMessage.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = Void.TYPE;
        PlayerMessage.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "\u000b\bWp=\u001e~(\\\u007f,Q\u00030Ox%\u0018k";
        objectArray[8] = "sZ5^8-sZ\"\u00024\"i\u0011\"\u001c47n`rAe";
        objectArray[9] = "\u0004).aWW\u0004)9=[X\u001eb9#[M\u0019\u0013i}\n";
        objectArray[10] = "_d\n\u0019*\u0014_d\u001dE&\u001bE/\u001d[&\u000eB^I\u0003q";
        objectArray[11] = "t)#TA\u001bj!9\u001b&\u001a{:4A\u0000\u001c";
        objectArray[12] = "UP\u0006K\n.^_\u0017\u0004k UT\u0013^";
        objectArray[13] = "4\u0007[J\u0004%=\tX\u0003G+\"\u001c^\b\u0000(y/W\t\f\u001a%\u0007P\r\u0005/";
        objectArray[14] = "\u0007\u001aZX\\`\f\u0015K\u00171d\f\t\u007f\\\u0003y\b\u0015O\\";
        objectArray[15] = "9wkK\u0010A'\u007fq\u0004}[?zxIJ]<x";
        objectArray[16] = "\u0006nL\u0016\u001a\u0019\ra]Yy\u0014\u0018g";
        objectArray[17] = "\b\u000bt j2\u0014\u0011v|p&\u0004\u0012=mt.\u0002\u0017g y7\u000eWfzq+\u0014W|lr\"\u0004\r` H+\u0006\u0000v|Q)\u0017\fg";
        objectArray[18] = "\u001ck\u0017JPD\u0000q\u0015\u0016JP\u0010r^\u0007MC\u00167\u0013\u000bO\\\u0012w\u0014Ja^\u001et\u0011\nFd\u0007p\u001c\u0017";
        objectArray[19] = "Z\fR4^DF\u0016PhDPV\u0015\u001by@XP\u0010A4MA\\PFc_EP\u0013\u001bS\u007fTG\bPh\u007fET\nP";
        objectArray[20] = "\u0016wPf\n`\nmR:\u0010t\u001an\u0019+\u0014|\u001ckCf\u0019e\u0010+p$\u0017w\u0018iD";
        objectArray[21] = "==\u0015\u0006|<==\u0002Zp3'v\u0002Dp& \u0007W\u001c!";
        objectArray[22] = "hW\t&4\u001etM\u000bz.\ndN@k*\u0002bK\u001a&'\u001bn\u000b\u001cm(\u000fbW@L4\nph\u0001l#";
        objectArray[23] = "d>T\u0017Y+x$VKC?h'\u001dZG7n\"G\u0017J.bbaLX6n>{XH5J\u001cz";
        objectArray[24] = "o\u00183|\u0016\u0014o\u001es8-\u04f7U\u00165iA\u0002+B&}";
        objectArray[25] = "u\u000e(\u0016HH!\u001d<zUN!\u00119z\u001eH(\u001c#\u0004J[<py\nRDu\u001fz\u0005U\tE";
        objectArray[26] = "\taW+O\u001bTm\u0003:uGZ!^%\u0019u\u000e`\u0002ru\u001c]<U\"IX[mDB";
        objectArray[27] = "\u001f8+\n%?K+?f(!F<\u000f\u001aCxCy{\u001b;;]|=fz!\u001e|'\\)-TwF";
        objectArray[28] = "k\\4\u0002 j6P`\u0013\u001a=4\r9\u0007MjjZak%o3\u001c-\u0014di,\u0004";
        objectArray[29] = "\u0002C\u0018\u0015\u0010hVP\fy\u001boOT\u0011\u00027yTZ\u000f\u0014=\u007fIPuI\b{^[\u000b\u001d\u001bo2\u0006\u0012\u0010I\u007fXB\u001f\u0006\u0017\u0016";
        objectArray[30] = "WB.\u00052 \u0003Q:i98\u000bG\u001c\b(>g\f=\u000488\u0019X.\u0010Te\u0000U|\u0000>!\rC\"i";
        objectArray[31] = "\u000f\u0001&?f(\f\u0012!)\u0019~]\u0003&G)aV\u0011%8x!_\u000fZ";
        objectArray[32] = "*1s\u000fXSv;%\t5\treqh\u0005\u0011vlz\u0016Q\u0002b\u0000";
        objectArray[33] = ",[+*d\u0006xH?Fy\u0005v^:<c\u001es%\u007f*=Ea]<48\u0003\u001c\u001c*y?\u0005d_4|yx,[+*d\u0006xH?F";
        objectArray[34] = "z\u0005\u0017\u0000\u001es.\u0016\u0003l\u0002`2\u001f\u0013\u0007\u0015\r#F\u0013W\t2{\u0000KVxdw\u0012A\u001dG<1J@lHs'\u0017\u001c\u0012\u001c`3{";
        objectArray[35] = "uKnxC\t~M`.;\u0017`@{{G\u0011f->`G\u000ec\u001d=s@\u0018\u001c";
        objectArray[36] = "\u0012:DOC\n\u0011)CY<ZD3~ZLF-s_^\u0003SG7RH]:";
        objectArray[37] = "rq:yTv\"f;6>lyyW?R6%b/|L3c\u001fnj\u00014eg-t\u0004r\u0018&;9\u0003t`e%<E\t";
        objectArray[38] = "\u0014@+-MQ@S?APRNE:;JIK>\u007f-\u0014\u0012YF<3\u0011T$\u000e8,GIZZ+8+";
        objectArray[39] = "v_\u0007L@2vR\u0013^!\u051e\u001c\u0010\u001cLM%bD\u000fX!";
        objectArray[40] = "T sqm\u0011T&35V\u046dn.ud:\u0007\u0010zfp";
        objectArray[41] = "}\u000fn\u0000 >)\u001czl::,\u0014\u0003\\8-!\u0017}\b+9M";
        objectArray[42] = "Fjd|z\u001fTyx9\u0007S-;cjk\u0019Sop~\u0007OSfqay\u001b@r\u001d";
        objectArray[43] = "$xn+aHpkzG{QPa|*}}}}nG7Hyje9c[m\u0006";
        objectArray[44] = "\u0016\u007f;q\u0003iFpzbib\u0017~Bg\rl\u001co]e\u0000|\u0017x~\u0001\u0000k\u0015h}~\u000bm\u001b>\u0005";
        objectArray[45] = "\u001c.\u000f+!d\u001c(Oo\u001a\u0166&+\u0010:%}Lo\u001d,{\u0014\u001al\u0014.$h\u001c-Fm\u001a";
        objectArray[46] = "H\u001a\u0012o`%\u001c\t\u0006\u0003b6\u001e\u000b\u0003c\u0006b\u0014[B~~!\n^\u0004\u0003";
        objectArray[47] = "oC\u001c%Z,;P\bIW59A\u0018(Z)_TL \u0007#`\f\nx\u0006RdZ\u0018vU8 W\u000e(<";
        objectArray[48] = "F`#r!-\u0002frcAt\u0015v\"~-FA4}'A!\u0006g.\u007f?u\u0015sB";
        objectArray[49] = "_QWY.\u0002\u000bBC53\u0000\u0006UFN\u0017\u001d\u0013O:\u00056\u0011\u0003IDQ%\u0005o\u0014]\\w\u0015\u0005PPJ)|";
        objectArray[50] = "\u0005m\u000bLaxQ~\u001f f`Y~\u0016gi\u0006\u0005m\u000bLaxQ~\u001f >j\n.\u001bX}t\u000fhf";
        objectArray[51] = "p&\u00112\f\u0001\")\n53\u0001wTIbZ\r&m\u0014n\u000e\u001c";
        objectArray[52] = "1\u001b\u001f6Q~1\u001d_rjg\u000b\u001e\t$T3d\u001d\u001ap\n\u000e0K\rpWa3XY.j";
        objectArray[53] = "/PGi\u0018\u0010)\u0016\u0005~\u007f\n/U\u001a`\u00138x\u0018D9\u007f^sF\u001djC\u0002y\u0010\u001b\u0007";
        objectArray[54] = "_%?f\u0013X\u000e4=}k\n1v{t\u0007@O\"h`k\u0016O+i\u007f\u0015B\\?\u0005";
        Object[] objectArray2 = objectArray;
        objectArray[55] = "HOM]LQL\u000fH\u0000 FJ\u000fq\fZWJ\tq\u001dIUJsF\u001c\u001eYM\u0017\u0016\u0013_J'";
    }

    private static Class calcClass_188(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerMessage.calcInt_200(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerMessage.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_564(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_565(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_566(long l, long l2) {
        int n = PlayerMessage.calcInt_200(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerMessage.calcClass_188(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerMessage.calcClass_188(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerMessage.calcField_564(clazz3, string2, clazz2)) != null) {
                    PlayerMessage.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerMessage.calcField_565(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerMessage.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerMessage.calcClass_188(887674235086829L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_564(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_565(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_566(long l, long l2) {
        int n = PlayerMessage.calcInt_200(l, l2);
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
                clazz3 = PlayerMessage.calcClass_188(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerMessage.calcClass_188(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerMessage.calcMethod_564(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerMessage.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerMessage.calcClass_188(887674235086829L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerMessage.calcMethod_565(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerMessage.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerMessage.calcClass_188(887674235086829L, 0L);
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

    private static MethodHandle calcMethodHandle_188(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'q' || c == 'L' || c == '\u00ee' || c == 'W') {
                field = PlayerMessage.calcField_566(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'q' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerMessage.calcMethod_566(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'H' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_225(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerMessage.calcMethodHandle_188(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_232(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerMessage.class, "calcObject_224", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerMessage.class, "calcObject_225", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

