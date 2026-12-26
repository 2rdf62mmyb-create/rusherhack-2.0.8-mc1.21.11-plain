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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.namemcCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class connectCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @CommandExecutor
    @CommandExecutor.Argument(value={"server"})
    public String calcString_972(String object) {
        long l = longValue ^ 0x4443614924F1L;
        int n = namemcCommand.getInt_87();
        connectCommand connectCommand2 = object2;
        Object object2 = object;
        object = connectCommand2;
        if (n == 0) {
            Minecraft class_3102 = Globals.Minecraft;
            if (class_3102.level != null) {
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                Component class_25612 = ClientLevel.DEFAULT_QUIT_MESSAGE;
                ClientLevel NarrationElementOutput = MonsterRoomFeature.level;
                NarrationElementOutput.method_8525(class_25612);
            }
            RusherHackAPI.schedule(() -> connectCommand.lambda$execute$0((String)object2));
        }
        long cfr_ignored_0 = 0x3AE39D2DF65204E3L ^ l;
        Object[] objectArray = new Object[4 ^ 5];
        objectArray[3 >> 2] = object2;
        return String.format("Attempting to connect to %s", objectArray);
    }

    private static /* synthetic */ void lambda$execute$0(String string) {
        long l = longValue ^ 0x2FC11BBCADECL;
        long cfr_ignored_0 = 0x70E7E7ABB0253853L ^ l;
        ConnectScreen.method_36877((Screen)Globals.Minecraft.screen, (Minecraft)Globals.Minecraft, (ServerAddress)ServerAddress.method_2950((String)string), (ServerData)new ServerData("server", string, ServerData.class_8678.OTHER), (boolean)(5 >> 3), null);
    }

    public connectCommand() {
        long l = longValue ^ 0x591E750CBB3DL;
        connectCommand connectCommand2 = this;
        long cfr_ignored_0 = 0x58B534C1693B7268L ^ l;
        long cfr_ignored_1 = 0x30AFC382ECBE2824L ^ l;
        super("connect", "Connect to servers");
        String[] stringArray = new String[2];
        long cfr_ignored_2 = 0x6C26E3C5F9C47241L ^ l;
        stringArray[5 >> 3] = "join";
        long cfr_ignored_3 = 0x4CA5C0B42A4AAD9AL ^ l;
        stringArray[3 & 5] = "server";
        connectCommand2.addAliases(stringArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                connectCommand.longValue = VectorUtil.calcUtil3_2(4478517581917162245L, 617355123724949228L, MethodHandles.lookup().lookupClass()).calcLong_10(142260485838148L);
                connectCommand.listOfObject = new Object[40];
                connectCommand.listOfString_2 = new String[40];
                connectCommand.doVoid_966();
                connectCommand.map = new HashMap<K, V>(13);
                var0 = connectCommand.longValue ^ 104413653493549L;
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
                var6_5 = "\u0084\u00d4\u00f4\u0088\u008b\u0088\u00c0\u00e1\u00e9#\u00a5\u00ad\u00d7\u00d7\u0097\u00e2:q\u00c8\u0087$h\u00d5\u00a4\u00a7\u008f\u008ek\u00f9\u00c9T\u00fc#0?Vse6\u00b5\u0010\u008a\u00b3\u00beeJ%\u00a4j!\u00b7\u00b9\u009b\u0014\u00ae\b\u00ea\u0010\u0095\u00ac\u0001\u00e0\u00c9\u001c\u0013f\u00b8{\u00f9\u00d43\u00a9\u001b\u00d9\u0010gY\u00ef&\nm\u00a0s\u0015\u00b8\u00902\u00e6\u00ca\u00c3H";
                var8_6 = "\u0084\u00d4\u00f4\u0088\u008b\u0088\u00c0\u00e1\u00e9#\u00a5\u00ad\u00d7\u00d7\u0097\u00e2:q\u00c8\u0087$h\u00d5\u00a4\u00a7\u008f\u008ek\u00f9\u00c9T\u00fc#0?Vse6\u00b5\u0010\u008a\u00b3\u00beeJ%\u00a4j!\u00b7\u00b9\u009b\u0014\u00ae\b\u00ea\u0010\u0095\u00ac\u0001\u00e0\u00c9\u001c\u0013f\u00b8{\u00f9\u00d43\u00a9\u001b\u00d9\u0010gY\u00ef&\nm\u00a0s\u0015\u00b8\u00902\u00e6\u00ca\u00c3H".length();
                var5_7 = 40;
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
                    var9_3[var7_4++] = connectCommand.calcString_973(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00d1_JRf_=\u0097\u00ef\u00dcu\u0085x\u00b1\u00c5\u007f8\u001c|f\u009d\"\u00f3\u00ac5}g\u00fbl\u00e90\u000b3\u00af\u001a6LZ\u009d\u001d;\n<\u00da\u0001\u0092\u0090j\u00e4#\b\u0015\u00c6:\u009c\u00c1?\u0005^\u00e9\u0081\u007fc\u00f5\u00e3\u00ac\n\u00e4\u00db\n\u00e2\f\u00b7";
                    var8_6 = "\u00d1_JRf_=\u0097\u00ef\u00dcu\u0085x\u00b1\u00c5\u007f8\u001c|f\u009d\"\u00f3\u00ac5}g\u00fbl\u00e90\u000b3\u00af\u001a6LZ\u009d\u001d;\n<\u00da\u0001\u0092\u0090j\u00e4#\b\u0015\u00c6:\u009c\u00c1?\u0005^\u00e9\u0081\u007fc\u00f5\u00e3\u00ac\n\u00e4\u00db\n\u00e2\f\u00b7".length();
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
                    var9_3[var7_4++] = connectCommand.calcString_973(var10_9).intern();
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
        connectCommand.listOfString = var9_3;
        connectCommand.listOfString_1 = new String[6];
        connectCommand.listOfString[1] = "x\u0098\u00a2\u00c6\u00fcG\u00f35";
        connectCommand.listOfString[3] = "\u0088\u00c3\u00fe\u0087\u00c3\u00b0[\u00cd";
        connectCommand.listOfString_2[4] = "java/lang/Void";
        connectCommand.listOfString_2[11] = "java/lang/Boolean";
        connectCommand.listOfString_2[20] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_460(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_973(byte[] byArray) {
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

    private static String calcString_974(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x49E0;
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
            connectCommand.listOfString_1[n2] = connectCommand.calcString_973(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1207(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = connectCommand.calcString_974(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1376(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1201(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 1;
            case 2 -> 63;
            case 3 -> 38;
            case 4 -> 16;
            case 5 -> 31;
            case 6 -> 13;
            case 7 -> 12;
            case 8 -> 8;
            case 9 -> 14;
            case 10 -> 44;
            case 11 -> 62;
            case 12 -> 2;
            case 13 -> 36;
            case 14 -> 33;
            case 15 -> 45;
            case 16 -> 27;
            case 17 -> 17;
            case 18 -> 26;
            case 19 -> 59;
            case 20 -> 56;
            case 21 -> 28;
            case 22 -> 6;
            case 23 -> 46;
            case 24 -> 47;
            case 25 -> 29;
            case 26 -> 35;
            case 27 -> 25;
            case 28 -> 61;
            case 29 -> 20;
            case 30 -> 54;
            case 31 -> 34;
            case 32 -> 9;
            case 33 -> 23;
            case 34 -> 37;
            case 35 -> 48;
            case 36 -> 40;
            case 37 -> 55;
            case 38 -> 57;
            case 39 -> 39;
            case 40 -> 11;
            case 41 -> 15;
            case 42 -> 10;
            case 43 -> 19;
            case 44 -> 41;
            case 45 -> 49;
            case 46 -> 0;
            case 47 -> 3;
            case 48 -> 21;
            case 49 -> 50;
            case 50 -> 18;
            case 51 -> 22;
            case 52 -> 42;
            case 53 -> 60;
            case 54 -> 52;
            case 55 -> 53;
            case 56 -> 4;
            case 57 -> 51;
            case 58 -> 7;
            case 59 -> 58;
            case 60 -> 5;
            case 61 -> 43;
            case 62 -> 32;
            default -> 24;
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
        connectCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_966() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "'1Hb\u0007\u0012;+J>\u001d\u0006+(\u0001/\u001a\u0015-mN\"\u001c\n)7F#\u001bI\t-F!\u0014\u0013!,A";
        objectArray[1] = ">\r7P E5\u0002&\u001f]]&\u0005/V";
        objectArray[2] = "|KVWw\u0013`QT\u000bm\u0007pR\u001f\u001aj\u0014v\u0017R\u0016h\u000brWUWD\u0004`MC\u0018f\u0012PV\\\u0014d\bw";
        objectArray[3] = ".<\fn;\r[\u001c\u0007a*B&\u0004\u0014f#\u000bN";
        objectArray[4] = Void.TYPE;
        connectCommand.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "Y\u0018wB\u00011E\u0002u\u001e\u001b%U\u0001>\u000f\u001f-S\u0004dB\u00124_De\u0005]\u0001Z\u000f}\t\u001d0t\u000bc\t";
        objectArray[6] = "\u0012\u0011Op\u001a0\u0012\u0011X,\u0016?\bZX2\u0016*\u000f+\u000foE";
        objectArray[7] = "b9w-h\"b9`qd-xr`od8\u007f\u0003702";
        objectArray[8] = "G~\u00028\u0016\u000fG~\u0015d\u001a\u0000]5\u0015z\u001a\u0015ZDE'K";
        objectArray[9] = "{pY$t\u001d{pNxx\u0012a;Nfx\u0007fJ\u001b9 ";
        objectArray[10] = "T>xL\u001amT>o\u0010\u0016bNuo\u000e\u0016wI\u0004:VE";
        objectArray[11] = Boolean.TYPE;
        connectCommand.listOfString_2[11] = "java/lang/Boolean";
        objectArray[12] = " CEv\u0003\u0018 CR*\u000f\u0017:\bR4\u000f\u0002=y\bi_C";
        objectArray[13] = "y0<ef\fy0+9j\u0003c{+'j\u0016d\n~\u007f9At9)8x:/c\u007fs";
        objectArray[14] = "hn\u001aFL\u0013tt\u0018\u001aV\u0007dwS\u000bR\u000fbr\tF_\u0016n2:\u0004Q\u0004fp\u000e";
        objectArray[15] = " 3.Pse 39\f\u007fj:x9\u0012\u007f\u007f=\tlM&";
        objectArray[16] = "6\u0018w\b\u0005M6\u0018`T\tB,S`J\tW+\"1\u0013^\u0015";
        objectArray[17] = "\u0019\u0002\u000fhk\u0007\u0005\u0018\r4q\u0013\u0015\u001bF%u\u001b\u0013\u001e\u001chx\u0002\u001f^:3j\u001a\u0013\u0002 'z\u00197 !";
        objectArray[18] = "\b\u0004F\u000eI`\u0003\u000bWA5y\f\u000bQ\r\u000bi";
        objectArray[19] = "V\u001aau|yJ\u0000c)fmZ\u0003(8be\\\u0006rugaI\u0004(\u0430";
        objectArray[20] = Integer.TYPE;
        connectCommand.listOfString_2[20] = "java/lang/Integer";
        objectArray[21] = "\f6r/^iy\u0016y O&\u0018\u0018r+K|l";
        objectArray[22] = "\u0011^&\u0017#%\rD$K91\u001dGoZ=9\u001bB5\u00178=\u000e@o\u04fa";
        objectArray[23] = "e;2Tw\u0019e;%\b{\u0016\u007fp%\u0016{\u0003x\u0001wO+";
        objectArray[24] = "H{UY\u001dkCtD\u0016|eH\u007f@L";
        objectArray[25] = "7$\u0014[:l.w\u0016k+\u001d' \u001aS<f2w\u0006k~t9qF\u0010k#%I";
        objectArray[26] = "dtcfK<33&xw\"55zn\u001b\u0010cw*6HGd6j4\u0015#1'!ywyd3qhN=)#g\tI9h-de\r;=s\u001a6N?=q%n\u00065$I%{M&2)$9\u001d8Xx\"6\u000f;3\"uc\u0016Gb7z2\b(%0tow";
        objectArray[27] = "\u000fn1[q#S.=W\u000e'_9?RYu\u0003jb\u0007\u000ex\u0004>>Ad$D22";
        objectArray[28] = "\n|\u0000@ ;T~FAMl_p1\u001e,lHq\u0003zwfP$\u0001\u0015 y\u0002}x@3e\bc\u0017\u00074kU\u001c";
        objectArray[29] = "$\u000f+#x; R~,\u0014/#J!4x\u001d~\u000b{n\u0014 rT-c)8\"]{S.4.\r><i3 PA";
        objectArray[30] = "%\u001d$\u001c\r{+XoOvc%G9H\u000b|#'?Y\r~t\u001anAOzN\u001d*DMg!Z-J\u0010\u0018";
        objectArray[31] = "h0\u0002\u0014\u0004r,}\u0012\u0002e%7a\u001c\u00132rh<G\u007f\u000fr<|\u0014\u000e\u000b/is";
        objectArray[32] = "02w.}04o\"!\u0011/;fy2F\u007fc3'g\u0011+fiqn,36`'";
        objectArray[33] = "\u001f\n\u0003;\"v\u000b\n\u0004a\u001c\u040ds\u0002\u001b9\"\u007f\u001a\u0003T9g\u0019";
        objectArray[34] = "'\u0007%WV&cJ5A7qxV;P`&&\u0006b<\u000b`i\u0006=X^q\"K";
        objectArray[35] = "xkys}?<i,-\u00036+i)po\u0004|$t/\u0003*/rq,x?xnI)}c\"k%m\u007f6|\u0015";
        objectArray[36] = "~i\u0002\u001a\u0003ik>\u001e\"Vu}e\f^8kng]\u0019C~9{eL\u0005~vn\bRWcd\u0000\u001cK_*<{\t\u001cC\u0012";
        objectArray[37] = "\u0018YT(\u001bz\u001dY\u00128x%\u001a2\u0012d\u0002+\u0010\u000bV)\u0012=";
        objectArray[38] = "\t\u007f\u00032\nU\u0001n@31\fgp\u0003-K\u000eY`Z!^e\b @+Z[\u0018yL>1";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "\r(%Q#\u0002]~;U\u0019\u00111h3]!\u0006J}dA\u0019DXvb\u0001bQ\u000fjZ";
    }

    private static Class calcClass_866(long l, long l2) {
        Class<?> clazz = null;
        int n = connectCommand.calcInt_1201(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            connectCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2598(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2599(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2600(long l, long l2) {
        int n = connectCommand.calcInt_1201(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = connectCommand.calcClass_866(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = connectCommand.calcClass_866(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = connectCommand.calcField_2598(clazz3, string2, clazz2)) != null) {
                    connectCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = connectCommand.calcField_2599(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        connectCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = connectCommand.calcClass_866(1752740595657256L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2598(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2599(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2600(long l, long l2) {
        int n = connectCommand.calcInt_1201(l, l2);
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
                clazz3 = connectCommand.calcClass_866(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = connectCommand.calcClass_866(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = connectCommand.calcMethod_2598(clazz, string, clazz2, n2, classArray2)) != null) {
                        connectCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = connectCommand.calcClass_866(1752740595657256L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = connectCommand.calcMethod_2599(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        connectCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = connectCommand.calcClass_866(1752740595657256L, 0L);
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

    private static MethodHandle calcMethodHandle_866(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f1' || c == '\u00c8' || c == 'z' || c == '\u00b5') {
                field = connectCommand.calcField_2600(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = connectCommand.calcMethod_2600(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'M' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1208(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = connectCommand.calcMethodHandle_866(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1377(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(connectCommand.class, "calcObject_1207", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(connectCommand.class, "calcObject_1208", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

