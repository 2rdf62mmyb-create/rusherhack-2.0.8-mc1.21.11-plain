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
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.network.protocol.game.ClientboundTabListPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.EntitylistHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class PingHudElement
extends TextHudElement {
    private static int intValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public static int getInt_16() {
        int n;
        block9: {
            int n2;
            block10: {
                String[] stringArray;
                block8: {
                    net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider;
                    block7: {
                        long l = longValue ^ 0x4E7C9E20E10AL;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                        UUID uUID = ((Entity)ChatTypeDecoration).method_5667();
                        ClientPacketListener TrapezoidHeight = class_7462.connection;
                        net.minecraft.client.multiplayer.PlayerInfo class_6403 = TrapezoidHeight.method_2871(uUID);
                        stringArray = EntitylistHudElement.getStringArray_21();
                        n2 = 3 & 4;
                        ServerMetricsSamplersProvider = class_6403;
                        if (stringArray != null) break block7;
                        if (ServerMetricsSamplersProvider == null) break block8;
                        ServerMetricsSamplersProvider = class_6403;
                    }
                    n2 = ServerMetricsSamplersProvider.method_2959();
                }
                n = n2;
                if (stringArray != null) break block9;
                if (n != 0) break block10;
                n = intValue;
                if (stringArray != null) break block9;
                if (n != -1) {
                    n2 = intValue;
                }
            }
            n = n2;
        }
        return n;
    }

    public PingHudElement() {
        long l = longValue ^ 0x6282AFA9D17L;
        long cfr_ignored_0 = 0x4412E53A1CA48B24L ^ l;
        PingHudElement pingHudElement = this;
        long cfr_ignored_1 = 0x2727123951C43104L ^ l;
        super("Ping");
        pingHudElement.setDescription(CommandProcessingSink.calcString_1201("%!\u0014i\u001d(\u0005,\u001f*\bi\u0013,\u0005>\u0014,\u001fi\b&\u0004;Q.\u0010$\u0014i\u0005&Q=\u0019,Q:\u0014;\u0007,\u0003"));
    }

    @Subscribe
    private void setEventLoadWorld(EventLoadWorld object) {
        long l = longValue ^ 0x66C0125B985FL;
        PingHudElement pingHudElement = object2;
        Object object2 = object;
        object = pingHudElement;
        intValue = -1;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                PingHudElement.longValue = VectorUtil.calcUtil3_2(-5346639348069493956L, 2139109487271529712L, MethodHandles.lookup().lookupClass()).calcLong_10(66303045689060L);
                var9 = PingHudElement.longValue ^ 138958971596881L;
                PingHudElement.listOfObject = new Object[44];
                PingHudElement.listOfString_2 = new String[44];
                PingHudElement.doVoid_198();
                PingHudElement.map = new HashMap<K, V>(13);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[4];
                var5_4 = 0;
                var4_5 = "!4t\u00b6W\u0084\u00f4\\\u000e,\"\u00e9\u00c6f\u00c3\u00a8H\u00d6\u0004U.<\u0000g\u00f6s1\u0084+:\u0005\u00bf\u00c5\u00c7\u00d1\u001e\u00dfZ{\u00d1\u00b8\u00ef\u00dc$\u00d2V\u001a\u00f9a\u001f\u00b7\u00fe4\u00f8|_\u0088VI\u0002D\u00c7\u009f\u00b6\u00a6C\u00a5\u0096UO\u00e3(5;X\u00f1\u007f\"\u00a0\u00a6A\u00d5vV\u00faW\u00da\u00b9E";
                var6_6 = "!4t\u00b6W\u0084\u00f4\\\u000e,\"\u00e9\u00c6f\u00c3\u00a8H\u00d6\u0004U.<\u0000g\u00f6s1\u0084+:\u0005\u00bf\u00c5\u00c7\u00d1\u001e\u00dfZ{\u00d1\u00b8\u00ef\u00dc$\u00d2V\u001a\u00f9a\u001f\u00b7\u00fe4\u00f8|_\u0088VI\u0002D\u00c7\u009f\u00b6\u00a6C\u00a5\u0096UO\u00e3(5;X\u00f1\u007f\"\u00a0\u00a6A\u00d5vV\u00faW\u00da\u00b9E".length();
                var3_7 = 16;
                var2_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = PingHudElement.calcString_128(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "_\u00cd~\u00bb\u00cf(\u00f2#2*\u00eb\u00d6\u00c6S\rj\u0010\u00d4\u001dB\n\u0095\u00b9\u00be\u0007\u00f9\u0013\u00bb\u00db*o\u00df\u00ad";
                    var6_6 = "_\u00cd~\u00bb\u00cf(\u00f2#2*\u00eb\u00d6\u00c6S\rj\u0010\u00d4\u001dB\n\u0095\u00b9\u00be\u0007\u00f9\u0013\u00bb\u00db*o\u00df\u00ad".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = PingHudElement.calcString_128(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        PingHudElement.listOfString = var7_3;
        PingHudElement.listOfString_1 = new String[4];
        PingHudElement.intValue = -1;
        PingHudElement.listOfString[0] = "fSq~\u00e6M\u00ba\u00d2";
        PingHudElement.listOfString_2[1] = "java/lang/Integer";
        PingHudElement.listOfString_2[15] = "java/lang/Void";
    }

    @Override
    public String getText() {
        long l = longValue ^ 0x35790C1C8185L;
        return String.valueOf(PingHudElement.getInt_16());
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive var1_3) {
        block8: {
            block9: {
                var2_4 = PingHudElement.longValue ^ 126957717517483L;
                var4_5 = EntitylistHudElement.getStringArray_21();
                v0 = this;
                this = var1_3;
                var1_3 = v0;
                var5_6 = this.getPacket();
                v1 /* !! */  = var5_6;
                if (var4_5 == null) {
                    if (v1 /* !! */  instanceof ClientboundTabListPacket) {
                        v1 /* !! */  = var5_6;
                    } else {
                        return;
                    }
                }
                this = (ClientboundTabListPacket)v1 /* !! */ ;
                var5_6 = ChatUtils.stripFormatting(this.footer().getString());
                1961501179950425073L ^ var2_4;
                var0_1 = var5_6.lastIndexOf("\u2014 ");
                6884179700434745844L ^ var2_4;
                var6_7 = var5_6.lastIndexOf(" ping");
                v2 = var0_1;
                v3 = -1;
                if (var4_5 != null) break block8;
                if (v2 == v3) break block9;
                v2 = var6_7;
                v3 = -1;
                if (var4_5 != null) break block8;
                if (v2 != v3) {
                    v2 = var6_7;
                    v3 = var0_1;
                    if (var4_5 == null) {
                        if (v2 > v3) {
                            var0_2 = var5_6.substring(var0_1 + 2, var6_7);
                            try {
                                PingHudElement.intValue = Integer.parseInt(var0_2);
                                return;
                            }
                            catch (NumberFormatException v4) {
                                PingHudElement.intValue = -1;
                                return;
                            }
                        } else {
                            ** GOTO lbl52
                        }
                    } else {
                        ** GOTO lbl51
                    }
                }
                break block9;
lbl51:
                // 2 sources

                break block8;
            }
            v2 = -1;
            v3 = 1;
        }
        PingHudElement.intValue = v2;
    }

    private static NumberFormatException calcNumberFormatException_1(NumberFormatException numberFormatException) {
        return numberFormatException;
    }

    private static String calcString_128(byte[] byArray) {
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

    private static String calcString_129(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x175B;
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
            PingHudElement.listOfString_1[n2] = PingHudElement.calcString_128(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_240(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PingHudElement.calcString_129(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_249(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_218(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 53;
            case 2 -> 33;
            case 3 -> 19;
            case 4 -> 8;
            case 5 -> 56;
            case 6 -> 47;
            case 7 -> 35;
            case 8 -> 30;
            case 9 -> 17;
            case 10 -> 58;
            case 11 -> 5;
            case 12 -> 55;
            case 13 -> 40;
            case 14 -> 41;
            case 15 -> 45;
            case 16 -> 23;
            case 17 -> 52;
            case 18 -> 21;
            case 19 -> 0;
            case 20 -> 11;
            case 21 -> 43;
            case 22 -> 6;
            case 23 -> 49;
            case 24 -> 18;
            case 25 -> 62;
            case 26 -> 48;
            case 27 -> 57;
            case 28 -> 39;
            case 29 -> 31;
            case 30 -> 2;
            case 31 -> 10;
            case 32 -> 50;
            case 33 -> 13;
            case 34 -> 34;
            case 35 -> 3;
            case 36 -> 22;
            case 37 -> 28;
            case 38 -> 15;
            case 39 -> 63;
            case 40 -> 44;
            case 41 -> 20;
            case 42 -> 36;
            case 43 -> 7;
            case 44 -> 12;
            case 45 -> 24;
            case 46 -> 25;
            case 47 -> 61;
            case 48 -> 16;
            case 49 -> 60;
            case 50 -> 27;
            case 51 -> 54;
            case 52 -> 59;
            case 53 -> 29;
            case 54 -> 14;
            case 55 -> 1;
            case 56 -> 37;
            case 57 -> 38;
            case 58 -> 51;
            case 59 -> 26;
            case 60 -> 32;
            case 61 -> 46;
            case 62 -> 42;
            default -> 4;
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
        PingHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_198() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "/f'\u0019@\u000e3|%EZ\u001a#\u007fnT^\u0012%z4\u0019[\u00160xnr";
        objectArray[1] = Integer.TYPE;
        PingHudElement.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "{\u0001p\b%\u001b{\u0001gT)\u0014aJgJ)\u0001f;6\u0011\u007f@";
        objectArray[3] = "i\n!8]Oi\n6dQ@sA6zQUt0g#\u0006\u0017";
        objectArray[4] = "0ZE\u0000,\u0005,@G\\6\u0011<C\fM2\u0019:FV\u0000?\u00006\u0006GX;\u001e+[\f@;\u0004(GPEp5)MLZ\u000e\u0011<CGZ";
        objectArray[5] = "\n@gqvl\n@p-zc\u0010\u000bp3zv\u0017z!j\"3";
        objectArray[6] = "Dj?X)\u001cOe.\u0017T\u0004\\b'^";
        objectArray[7] = "$\u00068z\u001ac8\u001c:&\u0000w(\u001fq7\u0004\u007f.\u001a+z\u0001{;\u0018q\u048a";
        objectArray[8] = "\u001bR#Q[%nr(^Jj\u0013j;YC#{";
        objectArray[9] = "^VhxS$UYy74&@Ry|\u000f";
        objectArray[10] = "\u00132`h]0\u000f(b4G$\u001f+)%C,\u0019.shN5\u0015nr2F)\u000fnD.N1)4n*\\";
        objectArray[11] = "\u0018dx1\u00155\u0013ki~u,\u001fgk\"}6\u0000ho$~!\u0011`~$R6\u001c";
        objectArray[12] = "1\u0006\u0007+o6-\u001c\u0005wu\"=\u001fNfr1;Z\u0003jp.?\u001a\u0004+m11\u0017\u0005vn*0\u0013NFr.3\u0015\u000eaM11\u0017\u0005vn*0\u00133ls(";
        objectArray[13] = "Ql\u0003^b\u007fMv\u0001\u0002xk]uJ\u0013\u007fx[0\u0011\u0004yfM00\u0019}oL";
        objectArray[14] = "Qh@m}]MrB1gI]q\t cA[tSmnXW4A&n\\KhBmg]Z4o6kmR\u007fJ&a\\";
        objectArray[15] = Void.TYPE;
        PingHudElement.listOfString_2[15] = "java/lang/Void";
        objectArray[16] = "A#?!ySA#(}u\\[h(cuI\\\u0019}< ";
        objectArray[17] = "PFrp\u0001PNNh?zpsc";
        objectArray[18] = "7\rx\u0002t47\ro^x;-Fo@x.*7:\u0018)";
        objectArray[19] = "R/\u0010N\u001a!R/\u0007\u0012\u0016.Hd\u0007\f\u0016;O\u0015WQG";
        objectArray[20] = "_c(K$Q_c?\u0017(^E(?\t(KBYkQ\u007f";
        objectArray[21] = "l~\u000ePe\bpd\f\f\u007f\u001c`gG\u001d{\u0014fb\u001dPv\rj\".\u0012x\u001fb`\u001a";
        objectArray[22] = "Hc6tW\tCl';6\u0007Hg#a";
        objectArray[23] = "\u0017?XHZ\u0013_<Z\u00127\u0000I \u001d\u007f\rQ\u001e~e\u0012\\\u0004G*\u0006M\u000f\u0000\u0012E";
        objectArray[24] = "eo\bS=fm$\u000e/\u02fc_mdUUe?0#\u0007\u0016\\";
        objectArray[25] = ",oV+n&yo\u000b6\u0005iyhK4By\u00105\fd\u007f.phK6<\u0017,oV+n&yo\u000b6\u0005";
        objectArray[26] = "Yaa\r\tpM`'\u0015u(^v<\u0013\u0019\u001a\t:cMu&Yz'K\u000b5Qp3t\u001e4\fg$M\u0017#Uf\\";
        objectArray[27] = "\u0018WOmT\u0012\u0015\u0017Lb5A\u0015\nZ>b\u0016K]\u0002RY^\u0006\u001d\u000e2GUJ\u0007";
        objectArray[28] = "ik|Y[Hw`0CkMhfnD\u0007\u007f8$0\u001ckCoju\u001c\u0015Pg`a#";
        objectArray[29] = ".7PYS%' \tX+y(2\u000fSGK\u007f\u007fR\u0005+%\u007fs\u0015\rKx8!V4";
        objectArray[30] = "\u0000FBR\r\u0006_\u0006\u0014Kl\u0011\\@iF\u0017\u0001K]]W\r\rW<\u0019H\f\u0018Z\rLHQ\u00051V\u001cE\u001e\u0005Z\u0005YR\u0017j";
        objectArray[31] = "`ld\u001e0\"e9h\u0005O 6{\u0000\u000b$,6{XY0,fl)\u0013!)j\u0007";
        objectArray[32] = "!\fE)\u0016|?\u0007\t3&r,\u0010S?q'|A\u000bSLwp\u0004KnXv6\u001c";
        objectArray[33] = "Fh!k=?\u0013h|vVj\u0013p=X0b\u0017{\u0006wV2\u0019k3rgg\u00196.\u0019o4Gqxy2s\u00152A";
        objectArray[34] = "B\n\u001dwkn\u0017\n@j\u0000$\u0003\u0003\u0006yz>\u0018\u0006}<:b\u0004P\u001da}0GiD?=%G\t\u0019xof~U\u001eer4O\u0000\u001e8o_";
        objectArray[35] = "$jJ;\u0004\u001e,!LG\u03d8',a\u0017=\\Gq&E~";
        objectArray[36] = "!{X\u001c\u001b[gcQ@x\u039c\u001d9\u0018B\u001a\u0011x{VM\u0018c";
        objectArray[37] = "\\\\\f6.nR]\u0013!Rz\u000bY\u0012)\u0013d\u001e#U'2p\t\u0012\u0000'omb\u001aSy(;\u0002G\u0014+k\u0002";
        objectArray[38] = "\u0005\u0016hg$,C\u0010nv^)FWom\u00105@Hgi\"3\\B\u000e)=2HF?|=oU-2v> Q\u001cgvc=:";
        objectArray[39] = "\n\u000b(?\u007f8\u000e\u001aw1C8\fz\">2b\u0006G/~1m";
        objectArray[40] = "JF\u001e':F\u0015\u0015\u001arUJ\u001dQ*2/D\u0016Bqr6E\u0002F@'6\u0018\u001f-";
        objectArray[41] = "^'AC<eVlG?4\\_,OU 8\u0002(]X]lUxKB91QjF?";
        objectArray[42] = "2\u0018 3^Jm\u001c&;`\u0018\u0002];<\u0012_3\b;a\u000f4>\u00028.\u000b\u0005k\u0002e3`";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "o\u0006VE!&e\u0003V\u001b[d^\u0003_\u001f)#oV_B4Hb\\\\\r0y7\\\u0001\u0010[";
    }

    private static Class calcClass_198(long l, long l2) {
        Class<?> clazz = null;
        int n = PingHudElement.calcInt_218(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PingHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_594(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_595(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_596(long l, long l2) {
        int n = PingHudElement.calcInt_218(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PingHudElement.calcClass_198(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PingHudElement.calcClass_198(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PingHudElement.calcField_594(clazz3, string2, clazz2)) != null) {
                    PingHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PingHudElement.calcField_595(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PingHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PingHudElement.calcClass_198(1602473396028145L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_594(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_595(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_596(long l, long l2) {
        int n = PingHudElement.calcInt_218(l, l2);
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
                clazz3 = PingHudElement.calcClass_198(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PingHudElement.calcClass_198(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PingHudElement.calcMethod_594(clazz, string, clazz2, n2, classArray2)) != null) {
                        PingHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PingHudElement.calcClass_198(1602473396028145L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PingHudElement.calcMethod_595(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PingHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PingHudElement.calcClass_198(1602473396028145L, 0L);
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

    private static MethodHandle calcMethodHandle_198(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == '\u00e6' || c == '\u00ee' || c == '\u00cc') {
                field = PingHudElement.calcField_596(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PingHudElement.calcMethod_596(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_241(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PingHudElement.calcMethodHandle_198(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_250(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PingHudElement.class, "calcObject_240", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PingHudElement.class, "calcObject_241", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

