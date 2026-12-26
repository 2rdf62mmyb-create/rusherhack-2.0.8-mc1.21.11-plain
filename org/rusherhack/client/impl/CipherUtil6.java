/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import baritone.api.IBaritoneProvider;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalStrictDirection;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.SettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil6 {
    private static int intValue;
    private static int intValue_1;
    private static String[] listOfString;
    private static final long longValue;
    private static final String[] listOfString_1;
    private static final String[] listOfString_2;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_3;
    private static /* synthetic */ CallSite siteCS_854;
    private static /* synthetic */ CallSite siteCS_855;
    private static /* synthetic */ CallSite siteCS_856;
    private static /* synthetic */ CallSite siteCS_858;

    public static void doVoid_428() {
        block0: {
            long l = longValue ^ 0x5EE187FB1FDBL;
            intValue = 3 >> 2;
            String[] stringArray = CipherUtil6.getStringArray_10();
            intValue_1 = 5 >> 3;
            if (!Setting.isEnabled_2549()) break block0;
            CipherUtil6.setStringArray_10(new String[4]);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-6150861985405035019L, 3665146911261745738L, MethodHandles.lookup().lookupClass()).calcLong_10(100250986674813L);
        long l = longValue ^ 0x1DC183372588L;
        listOfObject = new Object[46];
        listOfString_3 = new String[46];
        CipherUtil6.doVoid_430();
        map = new HashMap(13);
        CipherUtil6.setStringArray_10(null);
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00ff\u00bfa\u0091A\u009cu\u0098\u00dc\u0084\u00eb\u00e0x(j\u0019\u0010\u0013&F\u00c2\u00d4\u00c9\u00e8\u00efI\u00ac0z\u0017\u00b5T2";
        int n2 = "\u00ff\u00bfa\u0091A\u009cu\u0098\u00dc\u0084\u00eb\u00e0x(j\u0019\u0010\u0013&F\u00c2\u00d4\u00c9\u00e8\u00efI\u00ac0z\u0017\u00b5T2".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CipherUtil6.calcString_294(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString_1 = stringArray;
                listOfString_2 = new String[2];
                intValue = 3 ^ 3;
                intValue_1 = 2 & 5;
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static void doVoid_429() {
        long l = longValue ^ 0x36C9171AF1A8L;
        CipherUtil6.plainSite_854(-6720448385308257911L, l).getPrimaryBaritone().getCustomGoalProcess().setGoal(null);
    }

    /*
     * Unable to fully structure code
     */
    public static void doInt_5(int var0, int var1_2) {
        block20: {
            block18: {
                block19: {
                    block17: {
                        block12: {
                            block13: {
                                block14: {
                                    block16: {
                                        block15: {
                                            block10: {
                                                block11: {
                                                    var2_3 = CipherUtil6.longValue ^ 68291337723593L;
                                                    var4_4 = CipherUtil6.getStringArray_10();
                                                    v0 = var0;
                                                    var0 = var1_2;
                                                    v1 = var1_2 = v0;
                                                    if (var4_4 != null) break block10;
                                                    if (v1 != 2) break block11;
                                                    v2 = var0;
                                                    if (var4_4 != null) break block12;
                                                    if (v2 == 3 >> 1) break block13;
                                                }
                                                v1 = (int)CipherUtil6.plainSite_855(5610679303364509416L, var2_3).getPrimaryBaritone().getBuilderProcess().isActive();
                                            }
                                            if (var4_4 != null) break block14;
                                            if (v1 == 0) break block15;
                                            v1 = var0;
                                            v3 = CipherUtil6.intValue_1;
                                            if (var4_4 != null) break block16;
                                            if (v1 == v3) {
                                                v1 = var1_2;
                                                v3 = CipherUtil6.intValue;
                                                if (var4_4 == null) {
                                                    if (v1 == v3) {
                                                        return;
                                                    } else {
                                                        ** GOTO lbl31
                                                    }
                                                } else {
                                                    ** GOTO lbl30
                                                }
                                            }
                                            break block15;
lbl30:
                                            // 2 sources

                                            break block16;
                                        }
                                        9135618232289607223L ^ var2_3;
                                        9062617236028692499L ^ var2_3;
                                        v1 = (int)CipherUtil6.plainSite_856(5610679303364509416L, var2_3).getPrimaryBaritone().getCommandManager().execute("tunnel " + var1_2 + " " + var0 + " 100");
                                        CipherUtil6.intValue = var1_2;
                                        v3 = var0;
                                    }
                                    CipherUtil6.intValue_1 = v3;
                                }
                                return;
                            }
                            v2 = (int)SettingUtil2.util9.isEnabled_15();
                        }
                        if (var4_4 != null) break block17;
                        if (v2 == 0) break block18;
                        v2 = CipherUtil6.intValue_1;
                    }
                    v4 = 3 >> 1;
                    if (var4_4 != null) break block19;
                    if (v2 != v4) break block18;
                    v2 = CipherUtil6.intValue;
                    v4 = 2;
                }
                if (v2 == v4) break block20;
            }
            var5_5 = Globals.Minecraft;
            var8_6 = var5_5.player;
            var11_7 = Globals.Minecraft;
            var14_8 = var11_7.player;
            var0_1 = new GoalStrictDirection(((Entity)var8_6).method_24515(), ((Entity)var14_8).method_5735());
            CipherUtil6.plainSite_858(5610679303364509416L, var2_3).getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath((Goal)var0_1);
            CipherUtil6.intValue = 2;
            CipherUtil6.intValue_1 = 3 & 5;
        }
        if (var4_4 != null) {
            Setting.setBool_49(Setting.isEnabled_2549() == false);
        }
    }

    public static void setStringArray_10(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_10() {
        return listOfString;
    }

    private static IdentifierException calcclass_151_200(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_294(byte[] byArray) {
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

    private static String calcString_295(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5E62;
        if (listOfString_2[n2] == null) {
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
            byte[] byArray2 = listOfString_1[n2].getBytes("ISO-8859-1");
            CipherUtil6.listOfString_2[n2] = CipherUtil6.calcString_294(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_2[n2];
    }

    private static Object calcObject_480(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil6.calcString_295(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_523(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_466(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_3[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 13;
            case 1 -> 29;
            case 2 -> 4;
            case 3 -> 58;
            case 4 -> 20;
            case 5 -> 40;
            case 6 -> 59;
            case 7 -> 0;
            case 8 -> 31;
            case 9 -> 55;
            case 10 -> 25;
            case 11 -> 36;
            case 12 -> 48;
            case 13 -> 23;
            case 14 -> 60;
            case 15 -> 44;
            case 16 -> 28;
            case 17 -> 63;
            case 18 -> 54;
            case 19 -> 38;
            case 20 -> 43;
            case 21 -> 16;
            case 22 -> 18;
            case 23 -> 32;
            case 24 -> 51;
            case 25 -> 35;
            case 26 -> 62;
            case 27 -> 24;
            case 28 -> 39;
            case 29 -> 37;
            case 30 -> 46;
            case 31 -> 61;
            case 32 -> 2;
            case 33 -> 30;
            case 34 -> 34;
            case 35 -> 1;
            case 36 -> 42;
            case 37 -> 7;
            case 38 -> 21;
            case 39 -> 22;
            case 40 -> 12;
            case 41 -> 8;
            case 42 -> 11;
            case 43 -> 47;
            case 44 -> 14;
            case 45 -> 5;
            case 46 -> 9;
            case 47 -> 56;
            case 48 -> 50;
            case 49 -> 19;
            case 50 -> 26;
            case 51 -> 3;
            case 52 -> 33;
            case 53 -> 10;
            case 54 -> 27;
            case 55 -> 45;
            case 56 -> 15;
            case 57 -> 6;
            case 58 -> 49;
            case 59 -> 17;
            case 60 -> 41;
            case 61 -> 57;
            case 62 -> 52;
            default -> 53;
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
        CipherUtil6.listOfString_3[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_430() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ";P\u0010\u001aEz'J\u0012F_n7IYWX}1\f\u0004QC{=L\u0010\u001adj V\u001eZP";
        objectArray[1] = Boolean.TYPE;
        CipherUtil6.listOfString_3[1] = "java/lang/Boolean";
        objectArray[2] = "h[5Rxwd_iZ|q$x&IeleT\"z\\Q";
        objectArray[3] = "Oj'\u0014 \u0013Cn{\u001c$\u0015\u0003B\u0017\u001c&\u0015Yd;\u0018\u0004\u000eB}<\u00191\u000e";
        objectArray[4] = "+<C\u0012t=+<TNx21wTPx'6\u0006\u0000\b/";
        objectArray[5] = "\u007fnA\u0017C+\u007fnVKO$e%VUO1bT\u0007\n\u001dz";
        objectArray[6] = "\u0001o_|h\u0013\rk\u0003tl\u0015MGotn\u0015\u0017aCp";
        objectArray[7] = "JMe!APFI9)EV\u0006\\e'VZ[_9\u0001wJA@s-GoZCt-FL";
        objectArray[8] = "@\u0006;%,s\\\u001c9y6gL\u001frh2oJ\u001a(%7k_\u0018r\u01f8";
        objectArray[9] = "\r1PcC\u000e\r1G?O\u0001\u0017zG!O\u0014\u0010\u000b\u0016~\u001bW";
        objectArray[10] = "\u00101T\u000e\u007ff\u00101CRsi\nzCLs|\r\u000b\u0013\u0011\"";
        objectArray[11] = "KJ8L>mGNdD:k\u0007[8J)gZXdl\twZ_%H\rmHG\u001aW%aLX9";
        objectArray[12] = ";ooJ#q7k3B'ww~|W?w7i3D8\u007f5}3d8\u007f5";
        objectArray[13] = Void.TYPE;
        CipherUtil6.listOfString_3[13] = "java/lang/Void";
        objectArray[14] = "Sg\u0000^,\u001eO}\u0002\u00026\n_~I\u00132\u0002Y{\u0013^7\u0006LyI\u016b";
        objectArray[15] = Integer.TYPE;
        CipherUtil6.listOfString_3[15] = "java/lang/Integer";
        objectArray[16] = ".\u0011P\u0013HM\"\u0015\f\u001bLKb\u0013M\u0017QC\"\u0014\f\u0017]L-\u0017G\b\u0012k\u000f\u001fO\u0017]L(=C\u0014]E)\u0002";
        objectArray[17] = "]>^T8e]>I\b4jGuI\u00164\u007f@\u0004\u001bOd";
        objectArray[18] = "Jb\u0000\u0014<\"?B\u000b\u001b-mBZ\u0018\u001c$$*";
        objectArray[19] = "<\u0019&v\u000497\u001679y!$\u0011>p";
        objectArray[20] = "\u0013Rn`\u0010X\u000fHl<\nL\u001fK'-\u000eD\u0019N}`\u0003]\u0015\u000eN\"\rO\u001dLz";
        objectArray[21] = "\u007fx\u001d#\u0007\\cb\u001f\u007f\u001dHsaTn\u0019@ud\u000e#\u001cD`fT\u03c8";
        objectArray[22] = "nU\u0002G~Q\u001bu\tHo\u001efm\u001aOfW\u000e";
        objectArray[23] = "g]\u0004\u0015)PlR\u0015ZH^gY\u0011\u0000";
        objectArray[24] = "\tBf\u001cD5Q\u0019=c\u0575\\\u0001I|\f\n`SJ>\u0006t";
        objectArray[25] = ";`\u001d+x,}z\u0007$F|om.:!mc}\u001b:F)x|\u0007~%)8|\u000e@";
        objectArray[26] = "\u0010H\u00148U|\u0012K\u001fmngF\u000b\u001e1\u0002U\u0011KCoS\u0002\u0017N\u0018?\u0015|Q\bGmn";
        objectArray[27] = "V\u000fW\u0013\u0018\u0001VRC\u000b`\u0017\u0007\u001ed\u001c\u0001\u001c\u0006\u000fT9\u001a\u001f\u0001\u000fU\u001a`E\b^T^\u0005\u0015\r\u0002Aa";
        objectArray[28] = "ln,|=|l.,u\u0003p;h\u0019wbz?n0Gje7h&kn\u001fjy8\u007f{fj$,g\u0003";
        objectArray[29] = "\u0013yvRrn\\xvG\u001b.N9\tRr1#u+_}(\u001c4/I$U\u0012\u007f/Vt0\u0018=,Y\u001b";
        objectArray[30] = "+PfgMBmV6gu\u0292\u0016\u0011ns\u001aB*Cm1\u0010<";
        objectArray[31] = "\u0004;\u001c`L)\u00068\u00175w2Rx\u0016i\u001b\u0000\u0002;M3wiZ`\b\u007f\u00187\u00064\u000f\u000e";
        objectArray[32] = "j\u001edE4J?J\"X\u000f\u001e4\u001d<UXIjJd94O?\u001ecG6L4K";
        objectArray[33] = "DL\\kuM\u000bM\\~\u001c\r\u0019\f#ku\u0012=\u0016\u0000Tu\n\u0014p\\av\u0010\tO\u001de`ItAVe\u007f\u0019\u0011K\u0014fpv";
        objectArray[34] = "ak,S%\u0003o~>\u0013U5Pz1S'T*/m\f>ia.=\b:\fkl>\u0007U";
        objectArray[35] = "O\u0014\rxVGA\u0001\u001f8&\u010b~\u0002\u000f,\u001dA\u0013\u0017\u0007\u007fM";
        objectArray[36] = "9G\u0013{@\u001c9\u001a\u0007c8\nhV!n]\u0000lL\u0006LQ\u0003lE\u0007s8\u000fbI\thH\u000ejZ\u000e\t";
        objectArray[37] = "|f'\u001ci3rs5\\\u00190Mrb^(:q`bZ{Y&$%\u0015ze4$!F\u0019";
        objectArray[38] = "\u0001(ha_NYs3\u001e\u018b'\t#rq\u0011\u001b[ 0{o\u0016\n#nq\n\u001cH a\u001e";
        objectArray[39] = ".U'R1\u0010 @5\u0012A\u01d7\u001fD:R3Ge\u0011f\r*z";
        objectArray[40] = "\u0013z\u001a\u001c^\u0005\u0013'\u000e\u0004&\u0013Bk(\u0013]\u0000Hr,\tO\u0018wm\u0004\u0005K\u0007T\u0017SR\u0016\u001bF,\u001cS\u0016\u000e/";
        objectArray[41] = "\u0019\u001a#:\bNI\u001f\u007f/7J_1t<VUIx&)HDZDt*\nN$";
        objectArray[42] = "H\u00023\u001bryI\n \u001c\u0013dR\b;\u0005od\"\t4\u001cl0NX*\u0007v\t\u001b\f/\u0017m5I\u000fm\u001d\u0013";
        objectArray[43] = "\u0005k\u0007\u0003J5Sk\u0014Y$;\u0003\nBW\u0018\"S0\u0017\u0003^?";
        objectArray[44] = "K;=+Z\u001dE./k*\u0123z-?\u007f\u0011\u001b\u001787,A";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "\u0011\u0011\nE|\u0010\u0019\u0005P\b\u001a\u02a8|\\IUqY\u0002\u001aO\u0005q";
    }

    private static Class calcClass_379(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil6.calcInt_466(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil6.listOfObject[n] = clazz = RenameBridge.forName(listOfString_3[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1137(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1138(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1139(long l, long l2) {
        int n = CipherUtil6.calcInt_466(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_3[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil6.calcClass_379(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil6.calcClass_379(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil6.calcField_1137(clazz3, string2, clazz2)) != null) {
                    CipherUtil6.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil6.calcField_1138(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil6.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil6.calcClass_379(1646267166085463L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1137(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1138(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1139(long l, long l2) {
        int n = CipherUtil6.calcInt_466(l, l2);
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
                String string2 = listOfString_3[n];
                int n3 = string2.indexOf(8);
                clazz3 = CipherUtil6.calcClass_379(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil6.calcClass_379(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil6.calcMethod_1137(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil6.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil6.calcClass_379(1646267166085463L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil6.calcMethod_1138(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil6.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil6.calcClass_379(1646267166085463L, 0L);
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

    private static MethodHandle calcMethodHandle_379(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'l' || c == 'r' || c == 'e' || c == '\u00ef') {
                field = CipherUtil6.calcField_1139(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil6.calcMethod_1139(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_481(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil6.calcMethodHandle_379(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_524(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ IBaritoneProvider plainSite_854(long l, long l2) {
        CallSite callSite = siteCS_854;
        if (callSite == null) {
            callSite = siteCS_854 = CipherUtil6.calcCallSite_524(MethodHandles.lookup(), "\u00eb", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_855(long l, long l2) {
        CallSite callSite = siteCS_855;
        if (callSite == null) {
            callSite = siteCS_855 = CipherUtil6.calcCallSite_524(MethodHandles.lookup(), "\u00eb", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_856(long l, long l2) {
        CallSite callSite = siteCS_856;
        if (callSite == null) {
            callSite = siteCS_856 = CipherUtil6.calcCallSite_524(MethodHandles.lookup(), "\u00eb", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_858(long l, long l2) {
        CallSite callSite = siteCS_858;
        if (callSite == null) {
            callSite = siteCS_858 = CipherUtil6.calcCallSite_524(MethodHandles.lookup(), "\u00eb", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil6.class, "calcObject_480", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil6.class, "calcObject_481", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

